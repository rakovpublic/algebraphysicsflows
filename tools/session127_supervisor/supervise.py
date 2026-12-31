#!/usr/bin/env python3
"""Linux/Unix local supervisor. No provider, upload, or active-time accounting."""
import argparse
import contextlib
import datetime as dt
import fcntl
import hashlib
import json
import os
from pathlib import Path
import signal
import subprocess
import time
import uuid

RUN = 'SESSION127-20261230T221241Z'
START = '2026-12-30T22:12:41Z'
DEADLINE = '2026-12-31T14:12:41Z'
REQUIRED = 57600
AUDIT = Path('docs/audit/session127')
BASE = '8fb47f7076646066ee80703988c39f6dc3367fe8'
RECOVERY = 'SESSION127_RECOVERY_MASTER_PROMPT_16H_SUPERVISED_CONTINUATION.md'
IMMUTABLE = {
    'MASTER_PROMPT_ORIGINAL.md': '827d1310b784879778ecb165d75ee365bd1e36dcd85203ce2f1535a9bbb2d697',
    'CONTROLLING_ADDENDUM_BEHAVIOUR_FIXED.md': '4dea56085663ebd48ef13a194cc416406a1560c610439892bca91342d4ab26c9',
    RECOVERY: 'efe14cd9832b60b0935f758d79cf88d8a82bd470fe8d048b985695a8b503c449',
}


class Unavailable(Exception):
    pass


class Busy(Exception):
    pass


def now():
    return dt.datetime.now(dt.timezone.utc)


def sha(data):
    return hashlib.sha256(data).hexdigest()


@contextlib.contextmanager
def lock(path):
    with path.open('a') as handle:
        try:
            fcntl.flock(handle, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError as exc:
            raise Busy(str(path)) from exc
        yield


def git_check(repo):
    def run(*args):
        return subprocess.run(['git', '-C', str(repo), *args], check=True, timeout=20,
                              stdout=subprocess.PIPE, stderr=subprocess.DEVNULL, text=True).stdout.strip()
    if Path(run('rev-parse', '--show-toplevel')).resolve() != repo:
        raise ValueError('unexpected Git root')
    if run('symbolic-ref', '--short', 'HEAD') != 'ccdr-derivation-audit':
        raise ValueError('unexpected branch')
    run('merge-base', '--is-ancestor', BASE, 'HEAD')
    return run('rev-parse', 'HEAD')


def checkpoint(repo):
    try:
        prompts = {name: sha((repo / AUDIT / name).read_bytes()) for name in IMMUTABLE}
        raw = (repo / AUDIT / 'RUN_STATE.json').read_bytes()
        handoff = repo / AUDIT / 'HANDOFF.md'
        if not handoff.read_bytes():
            raise ValueError('empty handoff')
        (repo / AUDIT / 'ACTIVE_WORK_LOG.jsonl').stat()
    except OSError as exc:
        raise Unavailable(str(exc)) from exc
    if prompts != IMMUTABLE:
        raise ValueError('immutable prompt hash mismatch')
    state = json.loads(raw)
    for key, expected in dict(run_id=RUN, run_started_at_utc=START, run_deadline_at_utc=DEADLINE,
                              required_active_work_seconds=REQUIRED).items():
        if state.get(key) != expected:
            raise ValueError(f'unexpected {key}')
    if state.get('run_status') == 'ACTIVE_NOT_COMPLETE':
        if state.get('terminal') is not False or state.get('continuation_required') is not True:
            raise ValueError('invalid nonterminal flags')
    elif state.get('run_status') != 'COMPLETE':
        raise ValueError('unknown checkpoint status')
    return state, raw


def completion_candidate(state, observed):
    seconds = state.get('verified_active_work_seconds')
    return (state.get('run_status') == 'COMPLETE' and state.get('terminal') is True
            and state.get('continuation_required') is False and state.get('requested_16h_completed') is True
            and type(seconds) is int and seconds >= REQUIRED
            and observed >= dt.datetime.fromisoformat(DEADLINE.replace('Z', '+00:00')))


def event(control, kind, **fields):
    with (control / 'events.jsonl').open('a', encoding='utf-8') as handle:
        handle.write(json.dumps(dict(timestamp_utc=now().isoformat(), run_id=RUN, event=kind, **fields)) + '\n')
        handle.flush()
        os.fsync(handle.fileno())


def backup(control, raw):
    temp = control / 'state.new'
    with temp.open('wb') as handle:
        handle.write(raw)
        handle.flush()
        os.fsync(handle.fileno())
    temp.replace(control / 'last_valid_state.json')


def repo_stamp(repo):
    """Detect disappearance or replacement; full identity is checked between invocations."""
    try:
        root = repo.stat()
        dotgit = (repo / '.git').stat()
        audit = (repo / AUDIT).stat()
        return tuple((s.st_dev, s.st_ino) for s in (root, dotgit, audit))
    except OSError as exc:
        raise Unavailable(str(exc)) from exc


def stop_group(worker):
    for sig, grace in ((signal.SIGTERM, 2), (signal.SIGKILL, 2)):
        try:
            os.killpg(worker.pid, sig)
        except ProcessLookupError:
            break
        try:
            worker.wait(timeout=grace)
        except subprocess.TimeoutExpired:
            continue
        if sig == signal.SIGTERM:
            continue  # Also terminate stray descendants after the leader exits.
    worker.wait(timeout=2)


def supervise(repo, control, worker_argv, verifier_argv=None, block=1800, retry=10, poll=1,
              pause=time.sleep, clock=now, cancelled=lambda: False, identity=git_check):
    if not 0 < retry <= 300 or not 0 < poll <= min(300, retry) or block <= 0:
        raise ValueError('invalid retry/poll/block interval')
    if control == repo or repo in control.parents:
        raise ValueError('control directory must be outside checkout')
    if not worker_argv or not Path(worker_argv[0]).is_absolute():
        raise ValueError('worker adapter argv[0] must be an absolute executable path')
    control.mkdir(parents=True, exist_ok=True, mode=0o700)
    with lock(control / f'{RUN}.lock'):
        missing = False
        launch_delay = poll
        while not cancelled():
            try:
                stamp = repo_stamp(repo)
                head = identity(repo)
                state, raw = checkpoint(repo)
            except Unavailable as exc:
                if not missing:
                    event(control, 'mount_unavailable', reason=str(exc))
                missing = True
                pause(retry)
                continue
            except (subprocess.CalledProcessError, subprocess.TimeoutExpired, ValueError) as exc:
                # Fail closed on an available but wrong repository or malformed checkpoint.
                if _changed(repo, locals().get('stamp')):
                    if not missing:
                        event(control, 'mount_unavailable', reason='repository path changed during inspection')
                    missing = True
                    pause(retry)
                    continue
                event(control, 'invalid_checkpoint_or_repository', reason=str(exc))
                raise
            if missing:
                event(control, 'mount_restored', head=head, state_sha256=sha(raw))
                missing = False
            backup(control, raw)
            env = dict(os.environ, CCDR_RUN_ID=RUN, CCDR_REPO=str(repo), CCDR_STATE=str(repo / AUDIT / 'RUN_STATE.json'),
                       CCDR_HANDOFF=str(repo / AUDIT / 'HANDOFF.md'), CCDR_RECOVERY_PROMPT=str(repo / AUDIT / RECOVERY),
                       CCDR_STATE_SHA256=sha(raw))
            if state.get('run_status') == 'COMPLETE':
                if completion_candidate(state, clock()) and verifier_argv:
                    verified = subprocess.run(verifier_argv, cwd=repo, env=env, timeout=block).returncode == 0
                    if verified and checkpoint(repo)[1] == raw:
                        event(control, 'completed', head=head, state_sha256=sha(raw))
                        return
                event(control, 'completion_rejected', state_sha256=sha(raw))
                raise ValueError('COMPLETE requires both clocks and an independent final verifier')
            invocation = uuid.uuid4().hex
            env['CCDR_INVOCATION_ID'] = invocation
            logfile = control / f'worker-{invocation}.log'
            try:
                with logfile.open('xb') as output:
                    worker = subprocess.Popen(worker_argv, cwd=repo, env=env, stdin=subprocess.DEVNULL,
                                              stdout=output, stderr=subprocess.STDOUT, start_new_session=True)
                    launch_delay = poll
                    try:
                        event(control, 'worker_start', invocation=invocation, pid=worker.pid, head=head,
                              state_sha256=sha(raw), log=logfile.name)
                        limit = time.monotonic() + block
                        while worker.poll() is None and not cancelled() and not _changed(repo, stamp):
                            remaining = limit - time.monotonic()
                            if remaining <= 0:
                                break
                            pause(min(poll, remaining))
                        if cancelled():
                            cause = 'operator_stop'
                        elif _changed(repo, stamp):
                            cause = 'mount_changed'
                        elif worker.poll() is None:
                            cause = 'timeout'
                        else:
                            cause = 'normal_exit' if worker.returncode == 0 else 'crash'
                    finally:
                        stop_group(worker)
                event(control, 'worker_exit', invocation=invocation, cause=cause, exit_code=worker.returncode,
                      log=logfile.name)
                if cause == 'mount_changed':
                    event(control, 'mount_unavailable', reason='repository path changed during worker block')
                    missing = True
                    pause(retry)
                elif cause in ('crash', 'timeout'):
                    pause(poll)
            except OSError as exc:
                event(control, 'worker_launch_or_io_error', invocation=invocation, reason=str(exc))
                pause(launch_delay)
                launch_delay = min(300, launch_delay * 2)
        event(control, 'supervisor_stopped_by_operator')


def _changed(repo, stamp):
    try:
        return stamp is not None and repo_stamp(repo) != stamp
    except Unavailable:
        return True


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--repo', type=Path, required=True)
    parser.add_argument('--control', type=Path, required=True, help='persistent directory outside checkout; reuse it')
    parser.add_argument('--worker-argv', type=Path, required=True, help='operator-approved JSON array of argv strings')
    parser.add_argument('--verifier-argv', type=Path, help='independent final-audit verifier in same argv format')
    parser.add_argument('--block', type=float, default=1800)
    parser.add_argument('--retry', type=float, default=10)
    args = parser.parse_args()

    def argv(path):
        if path is None:
            return None
        value = json.loads(path.read_text())
        if not isinstance(value, list) or not value or not all(isinstance(s, str) and s for s in value):
            parser.error('argv file must contain a nonempty JSON array of nonempty strings')
        return value

    stopping = False

    def cancel(_sig, _frame):
        nonlocal stopping
        stopping = True

    for sig in (signal.SIGINT, signal.SIGTERM):
        signal.signal(sig, cancel)
    try:
        supervise(args.repo.resolve(), args.control.resolve(), argv(args.worker_argv), argv(args.verifier_argv),
                  block=args.block, retry=args.retry, poll=min(1, args.retry), cancelled=lambda: stopping)
    except (Busy, ValueError, OSError, subprocess.SubprocessError) as exc:
        parser.exit(2, f'supervisor stopped: {exc}\n')


if __name__ == '__main__':
    main()
