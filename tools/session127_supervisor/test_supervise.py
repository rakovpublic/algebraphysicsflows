import datetime as dt
import json
from pathlib import Path
import sys
import tempfile
import unittest
from unittest.mock import patch

import supervise as s


FAKE = '''
import hashlib, json, os, pathlib, sys, time
p = pathlib.Path(os.environ['CCDR_STATE'])
prompt = pathlib.Path(os.environ['CCDR_RECOVERY_PROMPT'])
s = json.loads(p.read_text())
assert os.environ['CCDR_STATE_SHA256'] == hashlib.sha256(p.read_bytes()).hexdigest()
assert prompt.read_text() == 'fixture ' + prompt.name
assert s['run_id'] == os.environ['CCDR_RUN_ID']
assert pathlib.Path(os.environ['CCDR_HANDOFF']).read_text() == 'fixture handoff'
print(s['in_progress_substep'], flush=True)
if sys.argv[1] == 'hang':
    time.sleep(10)
if sys.argv[1] == 'crash':
    sys.exit(19)
'''


class SupervisorTest(unittest.TestCase):
    def setUp(self):
        tmp = self.enterContext(tempfile.TemporaryDirectory())
        self.root = Path(tmp)
        self.repo, self.control = self.root / 'repo', self.root / 'control'
        audit = self.repo / s.AUDIT
        audit.mkdir(parents=True)
        (self.repo / '.git').mkdir()
        self.path = audit / 'RUN_STATE.json'
        (audit / 'HANDOFF.md').write_text('fixture handoff')
        self.active_log = audit / 'ACTIVE_WORK_LOG.jsonl'
        self.active_log.touch()
        self.state = dict(run_id=s.RUN, run_started_at_utc=s.START, run_deadline_at_utc=s.DEADLINE,
                          required_active_work_seconds=s.REQUIRED, run_status='ACTIVE_NOT_COMPLETE', terminal=False,
                          continuation_required=True, verified_active_work_seconds=0,
                          in_progress_substep='follow the exact parent')
        self.write_state()
        self.enterContext(patch.dict(s.IMMUTABLE, {name: s.sha(('fixture ' + name).encode()) for name in s.IMMUTABLE}))
        for name in s.IMMUTABLE:
            (audit / name).write_text('fixture ' + name)

    def write_state(self):
        self.path.write_text(json.dumps(self.state))

    def events(self, kind):
        path = self.control / 'events.jsonl'
        return [event for line in path.read_text().splitlines()
                if (event := json.loads(line))['event'] == kind] if path.exists() else []

    def run_supervisor(self, mode='ok', exits=2, **kwargs):
        defaults = dict(block=2, poll=.005, retry=.01, identity=lambda _: 'fixture-head',
                        cancelled=lambda: len(self.events('worker_exit')) >= exits)
        s.supervise(self.repo, self.control, [sys.executable, '-c', FAKE, mode], **(defaults | kwargs))

    def test_relaunch_and_recovery_context(self):
        self.run_supervisor()
        starts = self.events('worker_start')
        self.assertEqual(len(starts), 2)
        self.assertNotEqual(starts[0]['invocation'], starts[1]['invocation'])
        self.assertEqual(starts[0]['state_sha256'], starts[1]['state_sha256'])
        self.assertTrue(all(ev['cause'] == 'normal_exit' for ev in self.events('worker_exit')))
        for ev in starts:
            self.assertEqual((self.control / ev['log']).read_text().strip(), self.state['in_progress_substep'])
        self.assertEqual(self.active_log.read_bytes(), b'')
        self.assertEqual(json.loads(self.path.read_text())['verified_active_work_seconds'], 0)

    def test_crash_preserves_state(self):
        self.run_supervisor('crash')
        self.assertEqual([(x['cause'], x['exit_code']) for x in self.events('worker_exit')], [('crash', 19)] * 2)
        self.assertEqual((self.control / 'last_valid_state.json').read_bytes(), self.path.read_bytes())

    def test_timeout_without_credit(self):
        self.run_supervisor('hang', exits=1, block=.12)
        self.assertEqual(self.events('worker_exit')[0]['cause'], 'timeout')
        self.assertEqual(self.active_log.read_bytes(), b'')
        self.assertEqual(json.loads(self.path.read_text())['verified_active_work_seconds'], 0)

    def test_mount_absent_for_many_retries(self):
        import time
        away = self.repo.with_name('away')
        self.repo.rename(away)
        attempts = []

        def pause(seconds):
            if not self.events('mount_restored'):
                attempts.append(seconds)
                if len(attempts) == 12:
                    away.rename(self.repo)
            else:
                time.sleep(seconds)
        self.run_supervisor(exits=1, pause=pause)
        self.assertEqual(attempts, [.01] * 12)
        self.assertEqual(len(self.events('mount_unavailable')), 1)
        self.assertEqual(len(self.events('mount_restored')), 1)
        self.assertEqual(len(self.events('worker_start')), 1)

    def test_mount_disappears_during_worker(self):
        import time
        away = self.repo.with_name('away')
        phase = iter(('remove', 'restore'))

        def pause(seconds):
            stage = next(phase, 'steady')
            if stage == 'remove':
                self.repo.rename(away)
            elif stage == 'restore':
                away.rename(self.repo)
            else:
                time.sleep(seconds)
        self.run_supervisor('hang', block=.15, pause=pause)
        self.assertEqual([x['cause'] for x in self.events('worker_exit')], ['mount_changed', 'timeout'])
        self.assertEqual(len(self.events('mount_restored')), 1)

    def test_duplicate_lock_is_rejected(self):
        self.control.mkdir()
        with s.lock(self.control / f'{s.RUN}.lock'):
            with self.assertRaises(s.Busy):
                self.run_supervisor()

    def test_completion_needs_both_clocks_and_independent_verifier(self):
        self.state.update(run_status='COMPLETE', terminal=True, continuation_required=False,
                          requested_16h_completed=True, verified_active_work_seconds=s.REQUIRED - 1)
        self.write_state()
        after = lambda: dt.datetime(2026, 12, 31, 14, 13, tzinfo=dt.timezone.utc)
        before = lambda: dt.datetime(2026, 12, 31, 14, 12, tzinfo=dt.timezone.utc)
        ok = [sys.executable, '-c', 'raise SystemExit(0)']
        no = [sys.executable, '-c', 'raise SystemExit(1)']
        with self.assertRaises(ValueError):
            self.run_supervisor(clock=after, verifier_argv=ok)
        self.state['verified_active_work_seconds'] = s.REQUIRED
        self.write_state()
        for clock, verifier in [(before, ok), (after, no), (after, None)]:
            with self.assertRaises(ValueError):
                self.run_supervisor(clock=clock, verifier_argv=verifier)
        self.run_supervisor(clock=after, verifier_argv=ok)
        self.assertEqual(len(self.events('completed')), 1)
        self.assertEqual(self.events('worker_start'), [])

    def test_modified_prompt_fails_closed(self):
        (self.repo / s.AUDIT / s.RECOVERY).write_text('edited')
        with self.assertRaisesRegex(ValueError, 'hash mismatch'):
            self.run_supervisor()
        self.assertEqual(self.events('worker_start'), [])


if __name__ == '__main__':
    unittest.main()
