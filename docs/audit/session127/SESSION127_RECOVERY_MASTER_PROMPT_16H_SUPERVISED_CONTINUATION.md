# SESSION 127 — RECOVERY MASTER PROMPT: SAME-RUN, SUPERVISED 16-HOUR STRUCTURAL / ALGEBRAIC STANDARD MODEL DERIVATION

**Execution mode:** implement and investigate continuously; do not return a plan in place of execution.  
**Repository:** `rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Primary objective:** make the largest defensible advance toward a genuine CCDR-native transition mechanism and an integrated structural/algebraic Standard Model derivation, while executing the recovered 4,096-obligation source queue and all newly unblocked work.  
**Duration:** exactly one mandatory run of at least **16 hours (57,600 verified active-work seconds)**, measured from the actual Session 127 launch. This is a hard execution constraint, not a suggestion, estimate, target to stop early, or maximum.  
**Controlling behaviour rule:** **CHECKPOINT ≠ STOP. TEST PASS ≠ STOP. MOUNT FAILURE ≠ STOP. CONTEXT COMPACTION ≠ STOP. BLOCKED TASK ≠ STOP.**  
**Priority:** this prompt is the immutable Session 127 master instruction. Its continuation-control rules override any softer or contradictory wording elsewhere in inherited prompts.

---

# LIVE RECOVERY DIRECTIVE — THIS IS THE SAME SESSION 127 RUN, NOT A NEW RUN

**This prompt resumes the already-started Session 127 run. Do not create Session 128, do not reset the run clock, and do not discard any committed or uncommitted work.** It supersedes stale Session 127 startup instructions below wherever values or resume points conflict. All scientific scope, architecture constraints, author decisions, and research strategies in the remainder remain in force.

## Authoritative latest branch snapshot (reconfirm at execution)

- Repository: `rakovpublic/algebraphysicsflows`
- Branch: `ccdr-derivation-audit`
- Latest public HEAD verified: `8fb47f7076646066ee80703988c39f6dc3367fe8`
- Latest commit UTC: `2026-12-31T09:22:51Z`; parent: `dfa5083f10774e488159b1aa919a9a583e6865e8`
- Published S127 directory: `docs/audit/session127/`
- The branch comparison shows one commit ahead of S126. This commit publishes the S127 checkpoint, queue, verifier, T15746/T15747 evidence, and source/test changes. Do not confuse this with completion of the 16-hour run.

## Same-run identity and clocks

- Immutable `run_id`: `SESSION127-20261230T221241Z`
- Immutable original start: `2026-12-30T22:12:41Z` (Europe/Kyiv local equivalent: `2026-12-31T00:12:41+02:00`)
- Original nominal 16-hour wall-clock mark: `2026-12-31T14:12:41Z` (`16:12:41` Kyiv time)
- Required verified active research/implementation time: `57,600` seconds.
- Published `RUN_STATE.json` currently records `active_work_seconds_completed = 0`, `verified_active_work_seconds = 0`, `active_log_entries = 0`, and an empty `ACTIVE_WORK_LOG.jsonl`. This is a conservative verified lower bound, not proof that no earlier work occurred. Recover any independently auditable active intervals from durable command/event logs before accepting the zero as final. Never invent retrospective credit.
- The original planned wall deadline remains immutable as historical metadata. It is **not** permission to terminate while the 57,600-second verified active-work requirement is unmet. Any unverified gap, mount outage, context/restart gap, or idle time does not count as active work; extend the effective completion horizon until both 16 hours of wall continuity from the original start and 57,600 verified active seconds have actually been satisfied.
- Existing run state: `ACTIVE_NOT_COMPLETE`, `terminal=false`, `continuation_required=true`, `continuity_interrupted=true`, `uninterrupted_run_guaranteed=false`.

## Current scientific/task frontier — reconcile before changing it

- Last verified S126 code epoch: `a5372adcb0cd28a0281c2f4189b1cd54728c4580` (ancestor of the S127 resume base, not necessarily the public ref).
- S127 resumed code epoch: `bf7b99af0c4dead883d81c6ce37b7c8936f8fac9`; code tree `ee3c08caae57672e04b5a1ef969723a2b3257955`.
- Resume base recorded: `50074217d83c6a651b31cf99e5fb22bee33d2413`.
- S127 scoped T15746 result: declared affine-leaf containment and a conditional orbifold fixed-point symmetry; **not** a native common-origin/embedding producer, native reset, or physical leaf.
- S127 scoped T15747 result: inventories vector-field/time-form/stage-content inputs; a fixed-window exact control proves total entropy history and nonnegative total production do not determine subwindow first-hit time. The native local clock/window/measure/flux/entropy producer remains absent in the inspected source cut.
- `in_progress_task_id = T15747`; exact in-progress substep: trace actual clock-to-slice/window mappings and determine whether a source state supplies local flux, entropy production, and boundary motion.
- Previous verified task is T15745; T15746 is verified only in its declared scope; T15747 has scoped verification but remains `SOURCE_AUDIT_OPEN`. Continue T15747 from the exact handoff; do not call it complete merely because its focused tests passed.
- Latest focused S127 Maven result: 73 tests, 0 failures/errors/skips, exit 0, four class reports. This is a focused pass only.
- Latest full clean `groupimp` run at checkpoint: `NO_TERMINAL_RESULT_AT_CHECKPOINT`, zero completed reports/tests observed; not a pass. `testjson`: exit 0 but no tests. CI and Lean were not run.
- Supervisor state in the published controller: `UNAVAILABLE_FOR_AUTONOMOUS_AGENT_RESTART`; no persistent supervisor was configured or validated. This is the central execution failure that must now be addressed first.

## Correct next action

Resume **T15747**, with the next exact source search from `HANDOFF.md`:

```bash
git grep -n -i -E 'spatial.*(window|measure)|clock.*slice|entropy.*flux' -- groupimp/src/main/java
```

Then inspect all hits and their true construction paths, parent identities, and source equations. Inspect higher-dimensional RVM and any later typed edge that could genuinely map a source state to spatial slices/windows. Do not equate geometric time labels, total entropy history, a proper-time comparison vector field, or a separate CDT slab with a native I3 clock/measure/entropy transport law. Reopen T15746 only if a source equation provides an origin, signed embedding, both addressed constraint loci, reset and field transport on one actual event state.

## Supervisor bootstrap is now the first mandatory implementation objective

The previous S127 controller explicitly admitted that no host-level API could restart the reasoning worker and that Maven was only a child test process. Do not repeat that arrangement. Before attempting to count any further 16-hour completion, discover and implement a real supervisor that can launch/relaunch an actual reasoning agent, not merely Java/Maven or a sleep loop. Inspect the exact current environment, installed agent CLIs, supported resumable-session mechanism, authentication status without printing credentials, and host persistence facilities. Build and fault-test a persistent runner against a fake worker first; then connect it to the real supported agent runner. Full details and acceptance tests are in §1.2 below.

**Hard truth rule:** a prompt, detached Maven process, scheduled sleep, heartbeat-only script, or `ACTIVE_NOT_COMPLETE` marker cannot itself keep the model reasoning worker alive. If no supported agent runner or host continuation mechanism exists, say so in durable state; continue all work possible in the live process and preserve the exact resumable state, but never claim the 16-hour run has completed or that unattended continuation is active. Do not hide this limitation by ending the assignment at a checkpoint.

---

# 0. MANDATORY EXECUTION CONTRACT — DO NOT END THE RUN EARLY

You are being instructed to execute a single continuous Session 127 assignment. The author has explicitly required 16 hours of work. Do not reinterpret this as “work for up to 16 hours”, “work until the first useful checkpoint”, “work until the tests pass”, or “work until context compaction”.

## 0.1 The run loop is mandatory

At launch, create and persist the immutable run identity and enter this loop:

```text
while verified_active_work_seconds < 57,600:
    recover_and_verify_run_state()
    recover_and_verify_repository_and_queue()
    choose_highest_leverage_ready_task()
    perform_source_research_or_mathematical_derivation_or_implementation()
    verify_the_result()
    persist_code_tests_evidence_and_queue_updates()
    checkpoint_without_terminating()
    reassess_dependencies_and_downstream_priorities()
    immediately_continue_with_next_ready_task()

perform_final_audit_only_after_57,600_verified_active_work_seconds
```

This is an execution loop, not pseudocode to summarize back to the user. Do not finish a response, hand off control, mark the job done, or wait for the user to say “continue” while the active-work counter is below 57,600 seconds. After any progress report, checkpoint, successful test, blocked task, or completed sub-batch, immediately continue the loop.

Spend at least 90% of the available execution time on real research and implementation: reading source and prior evidence, proving or disproving claims, tracing producers and provenance, modifying production Java in the required architecture, writing tests, running Maven, independent verification, debugging, auditing the queue, and committing/persisting results. Planning and status writing are necessary but must not replace execution.

## 0.2 Two clocks; same original start; active time is the completion gate

This is a continuation, not a relaunch. Recover and preserve:

- `run_id = SESSION127-20261230T221241Z`;
- immutable `run_started_at_utc = 2026-12-30T22:12:41Z`;
- immutable original nominal wall mark `run_deadline_at_utc = 2026-12-31T14:12:41Z`;
- `required_active_work_seconds = 57600`;
- current independently verified active seconds from `ACTIVE_WORK_LOG.jsonl` and auditable runtime logs. The public checkpoint's value is zero with zero active-log entries; reconstruct only from evidence, not memory or elapsed wall time.

Maintain both gates:

1. at least 16 hours of wall-clock continuity since the original start; and
2. at least 57,600 independently evidenced active-work seconds.

The second gate normally dominates after outages and idle gaps. Keep the original nominal deadline unchanged as history; record `effective_completion_not_before_utc` separately and extend it whenever active work has not reached 57,600 seconds. Do not terminate at the nominal deadline if the active-work counter is short. Do not reset the start timestamp when the agent worker is relaunched.

Count only bounded intervals of actual source investigation, mathematical work, implementation, testing, independent verification, evidence/queue reconciliation, or substantive debugging. Require a matching activity record and supporting artifact/event in each interval. Do not count mount-retry sleep, idle time, unattended Maven waiting, supervisor sleep, unobserved gaps, or a process that is merely alive but doing no research. Keep an append-only `ACTIVE_WORK_LOG.jsonl`, monotonic elapsed reference where available, command/event references, worker invocation ID, and exact UTC start/end times. No retroactive estimates.

A mount outage pauses active-work credit but does not terminate the assignment. Work on source snapshots and independent tasks while waiting; retry the mount; after recovery resume the exact unfinished substep. The assignment remains active until both gates and the final evidence audit pass.

## 0.3 What may and may not terminate the run

The following are **not valid reasons to stop**:

- a focused Maven test suite passes;
- a full Maven test run is still running, has stalled, or has no terminal result;
- a checkpoint, handoff, report, commit, or push has been completed;
- the active task is blocked, disproved, or has yielded a scoped no-go;
- one continuation batch or subqueue is exhausted;
- context is nearly full and compaction is required;
- a mount, repository, build cache, or source directory is temporarily unavailable;
- an implementation approach fails;
- the source does not contain the desired physical premise;
- CI or Lean is not available;
- the agent believes the most important result has already been reached;
- the run has reached 4, 5, 6, 8, 12, or 15 hours;
- a progress report or handoff has been produced.

The only legitimate end states are:

1. **`COMPLETE`** after at least 57,600 verified active-work seconds, after the final evidence and queue audit, and after the immutable deadline is reached;
2. explicit user cancellation;
3. a genuine safety/legal prohibition;
4. hard host-level process termination, which is an interruption—not completion—and must trigger supervisor-based recovery of the same run.

A tool error, absent mount, context compaction, or normal model response is not a hard host-level termination. Never classify recoverable failures as terminal.

## 0.4 No checkpoint-as-final behaviour

A checkpoint is a persistence operation inside an active assignment. Immediately after saving one:

1. verify that files were actually written;
2. read them back and verify their hashes and key fields;
3. update the task ledger and dependency frontier;
4. identify the exact next unverified substep;
5. continue executing it, or select the next highest-leverage ready task if it is blocked.

Every nonterminal checkpoint must set:

```json
{
  "run_status": "ACTIVE_NOT_COMPLETE",
  "continuation_required": true,
  "terminal": false
}
```

Do not use `DONE`, `FINAL`, `COMPLETE`, `FINISHED`, or equivalent labels while the 16-hour gate is unmet. A handoff file is for recovery after an interruption; it is not permission to stop voluntarily.

**After every green test milestone, the mandatory next action is to update evidence, update queue status, choose the next task, and continue. There is no branch in which “tests passed” causes the run to end.**

---

# 1. PERSISTENCE, SUPERVISION, MOUNT RECOVERY, AND COMPACTION

## 1.1 Recover and preserve the existing durable run record

Do **not** create a fresh run identity or overwrite the existing original prompt. First inspect the current checkout and published S127 files. Preserve these canonical files and their hashes:

- `docs/audit/session127/MASTER_PROMPT_ORIGINAL.md` — SHA-256 `827d1310b784879778ecb165d75ee365bd1e36dcd85203ce2f1535a9bbb2d697`;
- `docs/audit/session127/CONTROLLING_ADDENDUM_BEHAVIOUR_FIXED.md` — SHA-256 `4dea56085663ebd48ef13a194cc416406a1560c610439892bca91342d4ab26c9`;
- `docs/audit/session127/RUN_STATE.json` — authoritative checkpoint state, to be reconciled with local logs and current branch;
- `docs/audit/session127/ACTIVE_WORK_LOG.jsonl` — currently empty in the published checkpoint; append-only;
- `docs/audit/session127/TASK_LEDGER.json` and `TASK_QUEUE_RUN.json` — preserve original IDs and full obligation contracts;
- `docs/audit/session127/DEPENDENCIES.json`, `HANDOFF.md`, `CHECKPOINT.md`, `COMPACTION_RECOVERY.md`, `CONTINUATION_CONTROLLER.md`;
- `docs/audit/session127/CONTINUATION_T15747.md`, `DERIVATION.md`, `VERIFICATION_RESUMED.md`, `VERIFICATION.md`, `START_CONTEXT_MANIFEST.json`, and evidence receipts.

Create a new versioned file for this recovery prompt, e.g. `SESSION127_RECOVERY_MASTER_PROMPT.md`, without modifying either canonical prompt. Compute its SHA-256 and add it to a `controlling_addenda` array. Keep prior prompt bytes immutable. Use atomic file replacement for mutable state and retain a last-known-good backup.

Reconcile `RUN_STATE.json` with the append-only active-work log, shell/agent command history, process receipts, and Git evidence. The public checkpoint states:

```json
{
  "run_id": "SESSION127-20261230T221241Z",
  "run_started_at_utc": "2026-12-30T22:12:41Z",
  "run_deadline_at_utc": "2026-12-31T14:12:41Z",
  "required_active_work_seconds": 57600,
  "active_work_seconds_completed": 0,
  "active_work_seconds_remaining": 57600,
  "requested_16h_completed": false,
  "continuity_interrupted": true,
  "run_status": "ACTIVE_NOT_COMPLETE",
  "terminal": false,
  "continuation_required": true,
  "supervisor_status": "UNAVAILABLE_FOR_AUTONOMOUS_AGENT_RESTART",
  "active_log_entries": 0,
  "in_progress_task_id": "T15747",
  "in_progress_substep": "Trace actual clock-to-slice/window mappings and whether a source state supplies local flux, entropy production and boundary motion."
}
```

Treat these as the last published values, not as a substitute for local reconciliation. If there is no verifiable evidence for earlier active intervals, keep the conservative zero. Do not change the original launch time, run ID, or nominal deadline. Add `effective_completion_not_before_utc` and interruption intervals as separate fields.

The run state must always persist: current/remote/local HEADs; code tree; run ID; both clocks; active-log sequence; current task and exact substep; last implemented and last verified task; supervisor PID/service/task and health; mount state; original queue hashes/counts/statuses; focused/full build receipts; all evidence hashes; and next ready tasks. Read the state back after every atomic write.

## 1.2 Build and validate a real persistent reasoning-worker supervisor — mandatory first engineering task

The S127 `CONTINUATION_CONTROLLER.md` explicitly records that no host-level API could relaunch the reasoning worker, that no supervisor was configured or validated, and that the detached Maven process was only a test worker. This is why the prior run remained `ACTIVE_NOT_COMPLETE`. The correction is not stronger wording alone: establish a control plane that can launch and relaunch a **real model/agent worker**.

### A. Discover the actual execution environment

Before implementation, inspect and record:

- OS, shell, user privileges, workspace/mount locations, process-lifetime rules, and whether detached processes survive the current tool turn;
- available persistent facilities (Windows Task Scheduler, user Startup folder, `systemd --user`, `tmux`/`screen`, service manager, supported remote agent runner, or an existing Co-Scientist continuation mechanism);
- installed reasoning-agent CLIs, by checking commands such as `codex`, `claude`, `opencode`, `gemini`, or other genuinely installed agent tools; use each tool's actual `--version` and `--help` output to discover supported noninteractive and resume modes;
- authentication availability without displaying, copying, or logging API keys, browser cookies, OAuth tokens, or environment secrets;
- whether the environment can launch a model worker for repeated bounded work blocks and preserve/resume its session ID or reconstruct context from durable files.

Do not invent CLI flags or assume one tool exists. Do not expose credentials. Do not use a normal shell process, Maven, Python sleep loop, heartbeat-only script, or scheduled no-op as a substitute for a reasoning worker.

### B. Implement the supervisor in the repository

Create a small, auditable supervisor, preferably under `tools/session127_supervisor/`, with platform-specific launch adapters only where required. It must:

1. Acquire an exclusive run lock keyed by `SESSION127-20261230T221241Z`; prevent duplicate agents from mutating the same checkout.
2. Read `RUN_STATE.json`, verify the original run ID/start/deadline and prompt hashes, then launch a real reasoning-agent process using only an invocation proven by the installed CLI's help/docs.
3. Pass the complete recovery master prompt plus exact durable state/handoff pointers. Prefer a resumable session identifier when the CLI supports one; otherwise use file-based continuation with an immutable prompt and detailed state.
4. Run the worker in bounded work blocks (for example 25–45 minutes, adjusted to context/runtime limits). Each worker must perform substantive queue-driven research/implementation, update code/tests/evidence, write an append-only work log and checkpoint, and return `ACTIVE_NOT_COMPLETE` when its block ends. The supervisor must interpret that return as **relaunch immediately**, not as job completion.
5. On normal worker exit while the run gate is unmet, validate the checkpoint and launch the next block automatically. On crash/timeout, preserve logs and relaunch the same run from the last verified state. Never reset the clock or lose the in-progress substep.
6. On mount loss, pause repository mutations, continue mount-independent research if the worker supports it, retry at intervals no longer than five minutes without a retry limit, revalidate repository identity/hashes/HEAD when restored, then resume the exact substep.
7. Maintain append-only supervisor events: worker start/exit, invocation/session IDs, exit code, start/end timestamps, restart cause, mount transitions, state hashes, and log paths.
8. Separate active-work seconds from wall elapsed time. A worker block may earn active time only when meaningful research/implementation/test/evidence activity is demonstrated by its event log and artifacts. A live PID or completed Maven child alone earns no credit. Exclude supervisor sleeps and mount-retry waits.
9. Stop relaunching only after `verified_active_work_seconds >= 57600`, original wall continuity is at least 16 hours, all final audits pass, and `RUN_STATE.json` atomically records `COMPLETE`.
10. Support clean operator cancellation only when the user explicitly cancels. Otherwise `ACTIVE_NOT_COMPLETE` is a requeue condition.

Implement a Windows PowerShell startup adapter if the actual host is Windows; use a user-scoped Scheduled Task or other documented persistent mechanism so closing the terminal does not kill the supervisor. Implement a Linux/user-service adapter only if the host supports it. Do not require administrator privileges unless genuinely necessary; prefer least privilege. Persist the exact setup/uninstall commands, task/service name, and health-check command.

### C. Fault-test before attaching the production run

Build a fake worker and test the supervisor without touching production task state. Required tests:

- fake worker exits with `ACTIVE_NOT_COMPLETE` → supervisor relaunches;
- fake worker crashes mid-block → state preserved and same run relaunches;
- simulated mount disappears → retries no slower than five minutes, no retry cap, resumes after restoration;
- context-recovery invocation reads the same immutable master prompt and run ID;
- duplicate supervisor start is rejected by the lock;
- no active-time credit is generated by sleep-only/fake heartbeat or Maven-only work;
- successful final gate prevents further relaunch only after 57,600 verified active seconds and the 16-hour wall gate.

Then connect the tested supervisor to the real reasoning-agent CLI/runtime and run a short end-to-end non-production worker block. Verify that the reasoning worker—not just a shell/Maven process—really restarts from the saved context. Only then set `supervisor_status = CONFIGURED_AND_RESTART_TESTED`.

### D. If no reasoning-worker runner exists in this environment

Do not falsely mark the supervisor installed. Continue all research and implementation possible in the live agent process and create a precise blocker record naming the missing capability. Check for another supported runtime/CLI before concluding it is unavailable. A scheduled task that only runs Maven, a script that sleeps, or a process that only increments a counter is expressly prohibited as a workaround. Never report a completed 16-hour run in this state. Preserve `ACTIVE_NOT_COMPLETE` and a ready-to-run supervisor adapter so the first environment with an actual agent runner can resume immediately.

**The supervisor is the continuity mechanism. Maven is only a verification child process. Neither a prompt nor a test process can restart a reasoning model by itself.**

### E. Why the previous Session 127 attempt did not reach 16 hours

The public controller record is explicit: `supervisor_status = UNAVAILABLE_FOR_AUTONOMOUS_AGENT_RESTART`, `uninterrupted_run_guaranteed = false`, `active_log_entries = 0`, and `active_work_seconds_completed = 0`. The agent ended after a checkpoint because the available sandbox did not expose a host-level method to relaunch the reasoning worker; Maven only ran tests. The earlier prompt made the checkpoint nonterminal but did not actually provision a functioning agent supervisor. This is a tooling/control-plane failure, not a scientific result and not a valid completion.

Do not repeat the sequence “write checkpoint → return final answer → assume work continues.” The supervisor must keep the assignment alive by relaunching actual reasoning blocks. A model's final answer to the user must be withheld until the terminal gate is true. If platform limits force an interruption, the host supervisor must relaunch the worker. If that mechanism cannot be built, state the precise blocker and never imply that the run continued in the background.

## 1.3 Mount failure means WAIT → RETRY → VERIFY → RESUME

A missing mount is an availability event. It is never an instruction to finish the run.

On mount failure:

1. log the exact path, error text, current task/substep, UTC time, Git state, and last successful read/write;
2. preserve the process and durable run state;
3. continue useful mount-independent work: inspect previously retrieved source packets, prior evidence, saved local copies, mathematical arguments, task dependencies, and independent foundation paths; design tests and bounded patches without pretending to apply them;
4. retry mount restoration/discovery at intervals of **no more than five minutes**; use a bounded backoff whose maximum interval remains five minutes; do not impose a maximum retry count;
5. do not convert waiting into active-work time;
6. once the mount reappears, verify the actual repository root, branch, HEAD, file counts, checksums, and working-tree status;
7. re-read run state, current task evidence, and any work that may have happened during the outage;
8. resume the exact next unverified substep without discarding valid progress.

If the mount disappears again, repeat the protocol. Do not “solve” an outage by switching to a stale clone and pushing over newer work. Do not overwrite, reset, clean, or force-push a working tree until local changes and remote divergence are reconciled.

## 1.4 Context compaction is same-run recovery

Before compaction, persist `COMPACTION_RECOVERY.md` and update `RUN_STATE.json` with:

- immutable full path and SHA-256 of the master prompt and every controlling addendum;
- original Session 127 launch time and fixed deadline;
- verified active-work seconds, wall elapsed time, and latest log sequence number;
- starting/current/remote HEAD, branch, dirty/clean status, and uncommitted-diff hash;
- exact original queue path, SHA, row count, status counts, and execution-projection hash;
- last fully implemented task;
- last fully verified task;
- current task and exact unverified substep;
- completed work since last checkpoint, with changed paths, test commands, terminal exit codes, and evidence paths;
- live child processes, PIDs, commands and last log offsets where available;
- mount diagnostics and retry state;
- current priority frontier and blocked dependencies;
- important mathematical results, counterexamples, scoped failures, rejected shortcuts, author decisions, provenance classification, and no-go boundaries;
- next three ready actions in dependency order;
- supervisor state and exact resume command.

After compaction, reload the **complete** immutable master prompt, all controlling patches, `RUN_STATE.json`, `ACTIVE_WORK_LOG.jsonl`, `COMPACTION_RECOVERY.md`, relevant ledger slices, source files, and task evidence. Verify hashes and reconstruct the exact current task. Do not rely on a short chat summary as authoritative. Do not restart the clock, reset counters, or replay already verified work unless corruption or a required independent reproduction justifies it.

---

# 2. LIVE BRANCH SNAPSHOT AND REQUIRED STARTUP RECONCILIATION

The latest public branch checked for this recovery prompt is:

- repository: `https://github.com/rakovpublic/algebraphysicsflows`;
- branch: `ccdr-derivation-audit`;
- public HEAD: `8fb47f7076646066ee80703988c39f6dc3367fe8`;
- commit time: `2026-12-31T09:22:51Z`;
- parent: `dfa5083f10774e488159b1aa919a9a583e6865e8`;
- S127 audit directory: `docs/audit/session127/`.

The single commit after S126 publishes 30 changed files, including the 107,840-line `TASK_QUEUE_RUN.json`, S127 master prompt/addendum, run state, continuation/controller docs, evidence, the independent verifier `tools/verify_session127.py`, and production/test changes to `ResetStateCertificate`, `SourceMechanismCertificate`, `PolynomialResetContractTest`, and `Session102MechanismTest`. Inspect the actual diff and code; do not infer scientific closure from the number of files or lines.

S127 state records:

- local starting HEAD `9627699b50f7408df0acfcf952c1eacb90b18701`;
- fetched public HEAD at start `dfa5083f10774e488159b1aa919a9a583e6865e8`;
- resume base `50074217d83c6a651b31cf99e5fb22bee33d2413`;
- resumed code epoch `bf7b99af0c4dead883d81c6ce37b7c8936f8fac9`;
- code tree `ee3c08caae57672e04b5a1ef969723a2b3257955`.

The S127 state notes that the S126 code epoch `a5372adcb0cd28a0281c2f4189b1cd54728c4580` is an ancestor of the resume base, not necessarily of the public ref. Preserve local changes and verify ancestry/trees before any merge, reset, or push. Do not trust `RUN_STATE.json`'s historical `push` field as current truth: the public HEAD now contains the S127 checkpoint commit; independently verify current local/remote state.

At resume:

```bash
git status --short --branch
git rev-parse HEAD
git branch -vv
git remote -v
git log --oneline --decorate --graph --all -30
git fetch --all --prune
git status --short --branch
git merge-base --is-ancestor dfa5083f10774e488159b1aa919a9a583e6865e8 HEAD
```

Use equivalent PowerShell syntax if needed. Compare repository trees and code epochs; do not assume a commit exists merely because a run-state field names it. Never use `git reset --hard`, `git clean -fd`, force-push, or destructive checkout before protecting user work and confirming divergence. Retain `.gitattributes`, file modes, public-upload hygiene, and the exact S127 archive.

Read S127 `MASTER_PROMPT_ORIGINAL.md`, `CONTROLLING_ADDENDUM_BEHAVIOUR_FIXED.md`, `RUN_STATE.json`, `START_CONTEXT_MANIFEST.json`, `HANDOFF.md`, `CHECKPOINT.md`, `COMPACTION_RECOVERY.md`, `CONTINUATION_CONTROLLER.md`, `TASK_LEDGER.json`, `TASK_QUEUE_RUN.json`, `DEPENDENCIES.json`, `DERIVATION.md`, `CONTINUATION_T15747.md`, `VERIFICATION.md`, `VERIFICATION_RESUMED.md`, and all relevant evidence. Read S126 source artifacts only where their exact assumptions/results remain dependencies. Recompute critical hashes and update this recovery prompt's manifest, without editing the originals.

# 3. S127 HANDOFF — RESUME T15747 WITHOUT REPLAYING COMPLETED WORK

## 3.1 What S127 has actually completed

`T15746` is complete only as a scoped source audit/declared affine-leaf result (`SCOPED_SOURCE_AUDIT_NATIVE_PRODUCER_NOT_LOCATED`). Its precise theorem: for a declared affine inclusion `ℓ(t)=x₀+It`, containment in a supplied affine pre-locus `Ax=b` is equivalent to `Ax₀=b` and `AI=0`; a verified supplied polynomial identity `C R(x)-d=M(x)(Ax-b)` then implies image containment in the supplied post-locus. This does not provide a native origin, signed embedding, source-generated pre/post constraints, physical leaf, or field transport.

S127 also checked the conditional circle/orbifold shortcut: a reflection on a supplied circle has two fixed points, and a half-period translation exchanges them while preserving the displayed parity rule in the stated untwisted comparison model. This means the reflection/parity data alone do not choose a unique origin. It does not prove the circle fibre is a native CCDR parent and does not rule out an actual boundary marking/asymmetry supplied elsewhere.

`T15747` has a scoped source-audit contribution and an exact declared counterexample, but remains open. Its current status is `SOURCE_AUDIT_OPEN`, not a native balance-law derivation and not an original obligation closure.

## 3.2 Exact T15747 findings and boundaries

The inspected sources show:

- CCDR §2.1's `dρ_vac/dt = −dρ_matter/dt` closes the displayed energy-exchange row; it does not close a local entropy/content balance.
- CCDR §3.6's constrained variational boundary at fixed entropy/flux (`δF=0`, `δ²F>0`) is a static optimization condition, not a moving-window evolution law, local time conversion, entropy production law, or boundary velocity.
- CCDR §1.1 gives a slice entropy decomposition/capacity; §3.1 writes a spacetime element `d^(k−1)x dt` without the complete limits, normalization or demonstrated conversion to the slice measure; Synthesis §9.3 supplies an order sign `dτ>0` but not the map from that parameter to a local moving spatial state.
- Source matter density is described in entropic units, but that does not license substituting an arbitrary independent entropy-density variable.
- `FoldEventTheory.ccdrI3` has declared extents and fixture `c/A(L)`, but no vector field, `TimeForm.NONE`, and zero `(f_i,γ_i)` stage pairs. A comparator with the same state name and declared field/content pair does not become the same native parent.
- `SourceMechanismCertificate.sourceCarrierInventory` now separates actual field presence, time form, per-stage content pairs, admitted clock conversion, and admitted entropy balance. Its read-only inventory is useful but is not a source-to-balance producer.
- `CDTSimplicialSlab.cdt` and `Session64Derivation.temporalOrder64` give supplied triangulation/slice labels and periodic correlations, but no actual state-parent edge from I3 to that slab, no local clock increment on that state, and no source-selected subwindow entropy measure.
- Existing slab/soldered/glued registrations consume `[d,kind,slices]`, `[k,alpha,eps]`, and `[face index,alpha]` vectors respectively; they are not direct I3 state-bound producers.

The exact declared fixed-window control uses fixed `dx` on `[0,1]`, left window `[0,1/2]`, zero flux and capacity 1. The profiles `s₁(x,t)=1+t(1−x)` and `s₂(x,t)=1+tx` have identical initial profile and total entropy history `1+t/2`, with nonnegative production, but the left-window entropies are `1/2+3t/8` and `1/2+t/8`; their first-hit times are `4/3` and `4`. Therefore a total entropy history plus nonnegative total production does not determine the subwindow first hit without spatial production information. This is a declared mathematical control, not two CCDR solutions and not a global CCDR no-go.

## 3.3 Immediate next substep

Start with:

```bash
git grep -n -i -E 'spatial.*(window|measure)|clock.*slice|entropy.*flux' -- groupimp/src/main/java
```

Inspect all hits, all callers/constructors, source inputs, exact parent references, and all registered operation paths. Investigate whether any candidate later typed edge maps the actual I3 source state to a spatial slice/window and simultaneously supplies a local clock, measure, entropy/content production, flux and boundary motion. Examine the higher-dimensional RVM source equations and any continuation roadmap, but distinguish an equation actually supplied now from one merely promised for future derivation. A geometric time label, source foliation, epoch radius, proper-time comparison vector field, total entropy rate, or independent stage-transfer tuple is not enough.

If the local balance producer remains absent after the bounded exhaustive source audit, do not loop on the same equations. Record the smallest missing source equation/provenance link and choose the next highest-leverage ready original obligation. Reopen T15746 only if a newly found source equation simultaneously supplies the native origin, signed spatial embedding, both addressed constraints, reset, and field transport on one actual event state.

## 3.4 S127 verification boundary

At the published S127 checkpoint:

- focused Maven: 73 tests; 0 failures, 0 errors, 0 skipped; exit 0; four completed class reports;
- full clean `groupimp`: `NO_TERMINAL_RESULT_AT_CHECKPOINT`; 0 completed class reports / 0 test results observed in the recorded checkpoint; **not a pass**;
- `testjson`: exit 0, no tests;
- independent Python replay `tools/verify_session127.py`: exit 0; receipt SHA-256 `5bd42b498d48b69aeec2dea45553c14181315e14b26c61c2f3842edba0d599fe`; it checks 4,096 source pointers, 2,207 separate inherited references, prior rational controls, declared affine-leaf controls and the two entropy-window profiles;
- CI: `CI_NOT_RUN`; Lean: `LEAN_NOT_RUN`;
- native balance/event/physical leaf: blocked; physical SM: `NOT_DERIVED`.

Re-run what is necessary against the exact current code epoch and terminal receipts. Do not aggregate tests from different source epochs as if they were one suite. A focused pass is never the end of the run.

# 4. THE 4,096-OBLIGATION QUEUE — PRESERVE ALL ROWS, EXECUTE READY WORK

The original obligation allocation remains the exact S120 source:

- source: `docs/audit/session120/SESSION120_TASK_LEDGER.json`;
- SHA-256: `e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`;
- pointer: `/initial_obligations`;
- exactly 4,096 rows, IDs `T11540`–`T15635`;
- source status distribution remains 3,901 `NOT_EXECUTED_NO_COMPLETION_CLAIM`, 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`, and 3 `SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`;
- 2,207 inherited source references are a separate index, not additional tasks.

S127's verified queue projection confirms all 4,096 rows/pointers and all 2,207 inherited references. The latest handoff reports **four related original rows individually classified**, **4,092 still individually untriaged**, and **zero original obligations closed**. These are queue-triage counts, not a replacement for the original source status distribution. Preserve both dimensions separately.

The original item-level queue remains `RECOVERED_STATIC_NOT_EXECUTABLE_BY_DEFAULT`. Do not pretend 4,096 rows are 4,096 independent ready coding tasks. Maintain the original ledger immutable; build a readiness projection with each row's precise acceptance contract, source pointer, dependency evidence, triage status, actual readiness, linked continuation work, and any closure evidence. A continuation result closes an original row only when that row's own complete acceptance contract is met.

Continue broad queue work throughout the assignment. Reconcile source rows and all inherited references; classify readiness; execute ready high-leverage tasks; expand dependencies; and after every breakthrough refill the execution frontier. When a task is blocked, investigate its missing source equation or run another independently ready obligation. Do not stop after T15747 or any small batch. Never change a source task's contract to match a convenient implemented surrogate; never count the 2,207 references as obligations; never mark an original obligation closed without exact evidence.

# 5. SCIENTIFIC OBJECTIVE — FIND THE NATIVE MECHANISM, NOT ANOTHER PLACEHOLDER

The primary physical bottleneck is a genuine source-native chain:

```text
native local source state
  → source-derived balance / admissibility / local selection
  → asynchronous one-axis transition event
  → complete source-native reset and physical leaf
  → native labelled-spinor/source endpoint
  → actual selected local jet
  → forced pairing / operator
  → downstream physical SM structure
```

This must be derived from the authorized CCDR source and already approved premises. It must not be assembled from typed placeholders, comparator objects, dimension-matched charts, coordinate matching, declared certificates, target-shaped fixtures, author-selected operators, or physical assumptions smuggled into constructors.

## 5.1 Live critical path to re-derive, not blindly assume

The latest S127 dependency state lists:

1. `balance_entropy_area` — blocked: no demonstrated same-parent source measure, local time/clock conversion, spatial window, content/entropy production, flux, moving boundary, forward-invariant domain or first-hit producer. T15747 has shown why total entropy history is insufficient for a subwindow first hit; continue the exact source search before considering any non-measure trigger;
2. `local_selection` — blocked: source-defined occupancy, normalization, centre/window and exact admissibility;
3. `complete_reset_leaf` — blocked: full addressed geometry, matter, Weyl, gauge, content, constraints, orientation, field/carrier transport and physical spatial embedding;
4. `native_queue_event` — blocked: field/content transfer and native event policy;
5. `native_label_endpoints` — blocked: native state-to-labelled-spinor/source evaluation with matching event parents;
6. `native_selected_jet_pairing_operator` — blocked: genuinely selected jet and pairing/operator from the native chain;
7. `physical_SM_components` — not derived: marked carrier/gauge group and charges, chirality/matter, history/families, Higgs/interactions, anomalies, Lorentz and continuum structure.

Verify all statuses in actual code and evidence. The list is a starting dependency model, not a reason to ignore newly found routes.

**S127 current highest-priority source cut:** T15747. Investigate local spatial windows/measures, clock-to-slice mappings, source-local flux, production and boundary motion. Do not re-run the exact fixed-window counterexample; it is complete as a declared control. Look for new source equations, a genuine state-parent edge, or a different non-measure event law. If the search fails, record an exact scoped missing-producer result and advance through the ready 4,096-row queue rather than spending the entire session repeating the same failed source cut.

## 5.2 Mandatory creative research strategies

Investigate competing paths in parallel where useful. Do not assume any path is correct until its premises and provenance are established.

**A. Source-native balance, occupancy, and first-hit.** Locate the exact source equations and variables behind the source matter-density occupancy and the entropy/content balance. Reconcile the S126 mismatch with the legacy entropy-density rendering. Search the original source packet, source definitions, Java implementation, all callers and historical derivations. Identify whether a genuine local measure, window, centre, flux, local time, and forward-invariant domain exist. Derive the first-hit condition only if the source supports it. T15740 rules out a finite-jet-only inference in its scoped scalar setting; it does not rule out a genuine evolution/rate law. Search for such a law rather than fitting one.

**B. Spatial origin and common-parent construction.** Determine whether `SpatialTangentEmbedding`, `Session124EventBridgeAudit`, `TriggerCascadeAdmission`, and constraint/field transfer can be generated from one native source object. Prove the actual parent chain, type/identity constraints, and composition. If it cannot, isolate the exact obstruction and identify the smallest missing source equation/object.

**C. History-first or nonlinear lifting.** Investigate whether a true event-to-labelled endpoint is path-dependent rather than pointwise. Explore admissible local histories, higher jets, groupoids/categories of source transitions, and composition laws. A proposed canonical lift must establish existence, source preservation, uniqueness/equivalence, composition, and exact parent/provenance conditions. Do not simply rename a declared history carrier as native.

**D. Joint constraints and field evolution.** Search for a single source law that supplies both pre/post constraint transport and field transport. Avoid combining independent certificates into an artificial common parent. Prove preservation on the actual evolving constraint locus and distinguish declared-locus identities from source-generated trajectories.

**E. Non-measure-based event triggers.** If no source-native measure or entropy law exists, investigate whether the source's own algebraic ordering, local saturation, invariant, causal relation, or admissibility predicate can define an asynchronous event without importing thermodynamics or a global clock. Preserve one-dimension-at-a-time local reduction and local saturation. Any candidate must explain why it selects one local dimension, how it composes, and what prevents simultaneous/global collapse.

**F. Existing exact tools and shortcuts.** Search existing exact sparse solvers, Jordan/Peirce identities, quotient constructions, algebra operations, typed graph dispatch, polynomial certificates, and replay verifiers before writing new machinery. Reuse is encouraged when the theorem's hypotheses are identical. Prove equivalence and regression-test it. An engineering optimization is not a physical derivation.

**G. Foundation-path strategy.** Re-open all nine authorized foundations and the existing cross-path maps. P7 (CDT–EJP) is the strongest current main line; P1/P8/P9 may be used only through genuine maps and must not be used to quietly replace the chosen foundation. The other paths can be mined for independent lemmas, obstructions, and shortcuts. Preserve frozen paths and explicit decisions. If new evidence changes the best priority, update downstream work immediately and document why.

**H. Negative-result leverage.** Search for precise impossibility, non-uniqueness, or underdetermination theorems that shrink the search space. Prove them at the right scope; do not inflate a reduced-model counterexample into a global CCDR no-go. A valid obstruction may be more valuable than another incomplete positive construction.

**I. Downstream adaptation.** When a native producer is found or excluded, immediately recompute which tasks, paths, and SM components become reachable. Do not continue an obsolete plan merely because the original task list ranked it first. Maintain the exact original task identity and its old status while creating new continuation tasks for the revised route.

---

# 6. PRESERVE THE CCDR THEORY AND AUTHOR-DECISION GOVERNANCE

These are hard scientific constraints. Do not relax them for implementation convenience.

## 6.1 Core theory invariant

Preserve the CCDR hard core:

- local asynchronous evolution;
- one-dimension-at-a-time dimensional reduction;
- local saturation `χ_D^sat → 1`;
- sequential cascade rather than simultaneous/global collapse.

Do not replace it with global collapse, a global clock, oscillating crystallization/time crystals, or rank-one purity. Saturation is not rank-one purity (AD-1). A fold address in CCDR §3.7 is geometric completion only. “One line per star” remains a correspondence until proved. Stream T remains `N_PRESCRIBED_ONLY`; do not leak rates or invented numerical parameters into physics gates.

## 6.2 Author-decision ledger

Load the exact current author-decision files and preserve decision scope. At minimum, the known boundaries to reverify are:

- AD-85: strict Lorentz/algebra clause remains separate from SPLIT_ALL; do not claim strict closure without the required resolution;
- AD-92: local orientation datum is an orientation datum, not a global physical orientation rule;
- AD-93: Q* cascade premises remain conditional (`F_UPDATE`, `D_FOLD`, `H_UNIQUE`, `CLIFFOLD`);
- AD-94: STRICT governs; SPLIT_ALL remains a separate comparison;
- AD-95: fold-reflection transport is ruled out in its scoped form;
- AD-96: frame-free history carrier is required before equivariant family index;
- AD-97: NOT YET; no new premise adopted;
- AD-150: fixed `(A,J)`, `n>0` bound preserved;
- AD-226: sequential core retained;
- AD-227: fixed-atlas reconciliation required; no redefinition of a failed result;
- AD-228: report both sibling alternatives; adopt neither;
- AD-229: no imported E8 induction;
- AD-230: no native update-law adoption;
- AD-231: no spectral-flag premise adoption;
- AD-232: no universal transporter;
- AD-233/234: controlled theory revision allowed only while preserving the original failure and without smuggling new premises;
- AD-235: subgroup chain requires exact audit;
- AD-236: three-direction assertion is not a family theorem;
- AD-237: no metric/tensor promotion without provenance.

Reconcile any newer decisions from the live branch. Never make an author-reserved physical premise decision yourself. Carry unadopted objects as hypotheses/conditional branches, with provenance tags.

## 6.3 Provenance and status vocabulary

For each mathematical object and every derivation step record whether it is:

- `NATIVE` — constructed by an existing source law/producer from genuine source parents;
- `DERIVED` — follows by an explicit proof from native/approved premises;
- `DECLARED` — supplied definition, certificate, chart, or author declaration;
- `TRIVIAL_WITNESS` — identity/zero/degenerate witness with no physical content;
- `PREMISE_SUPPLIED` — depends on a conditional or unadopted premise;
- `READING` — interpretation or correspondence not yet proved.

Keep status scoped. Use project-approved terminal and intermediate statuses. Preserve `UNDERDETERMINED`, `NO_GO_SCOPED`, `CONDITIONAL_ON_PRINCIPLE`, and `NOT_DERIVED` when appropriate. A scoped no-go is not a global no-go. Do not leave star tasks vague or silently downgrade their acceptance criteria.

---

# 7. COMPLETE THE STRUCTURAL / ALGEBRAIC SM WORK THAT IS ACTUALLY REACHABLE

The mandate is broad. Do not focus so narrowly on one mechanism task that you ignore all other reachable obligations during a 16-hour run. Equally, do not turn downstream SM components into target-shaped assumptions.

Work the highest-leverage consequences across:

1. foundational algebras and their exact finite representations;
2. Jordan, Peirce, Spin, division-algebra and EJP structures;
3. source-defined state and transition objects;
4. local event/leaf and spatial embedding;
5. native label and spinor endpoints;
6. exact jet, pairing, kinetic/operator construction;
7. marked gauge carrier and group action;
8. charge and hypercharge lattice;
9. matter representations and chirality;
10. family/history structure and family count;
11. Higgs sector and interactions;
12. neutrino sector where supported;
13. anomaly cancellation for the derived physical spectrum;
14. Lorentz covariance, continuum limit, local gauging and dynamics;
15. falsifiability and predictions only after the derivation warrants physical identification.

For every item distinguish:

- a finite algebraic theorem;
- a conditional structural theorem;
- a representation-theoretic correspondence;
- a physically identified field/particle/gauge quantity;
- a phenomenological parameter or prediction.

Do not call an algebraic pattern the physical Standard Model merely because it resembles the SM. Do not hardcode expected gauge groups, charge assignments, hypercharge, family number, Higgs identity, target dimensions, or six sectors as production inputs. If a target is an output, prove it from the source and preserve the derivation trail.

Prior structural context to preserve and re-audit includes: local A1 edge calculations have produced conditional `su(3)+su(2)+u(1)` and a 16-state count including `νc` under their exact hypotheses; this is not by itself the native physical gauge group, a selected physical edge, field content, or physical SM derivation. Retain the fixed P7 atlas `UNREPAIRED 15:0 / DNT` until an exact fixed-atlas reconciliation succeeds. Preserve AD-150's inequality `12n ≤ rank_C(L+R−LR) ≤ 24n < 32n` for its original fixed `(A,J), n>0` scope; equipment elimination is not established merely by matching dimensions. AD-229 induction remains unproved unless independently closed from permitted source material.

---

# 8. REQUIRED SOFTWARE ARCHITECTURE — NO PARALLEL ENGINE

Every production implementation must follow the established project architecture:

```text
Algebra
  → existing concrete builder / registered operations
  → MathTool
  → existing typed flow / Session107TypedGraph
```

Use the existing extension and scenario machinery. Extend the actual owning classes, operation registration, typed graph, scenario matrix/catalogue, and regression tests. In particular inspect current owners around `CCDRFinitePathAlgebra`, `CCDRFinitePathSession*Operations`, `CCDRSession120Operations.Structural`, `Session107TypedGraph`, the established extension register, and scenario-matrix infrastructure. Use the actual current class names and registration paths from the live tree.

Do not:

- create a parallel engine, wrapper framework, secondary registry, disconnected proof DSL, or docs-only pseudo-implementation;
- place expected SM values in production inputs or infer a physical object from an output's target shape;
- add a type that only renames a missing physical producer;
- accept a proof receipt whose parent identity does not match the source object it purports to certify;
- turn a comparator, synthetic fixture, zero/identity witness, or declared certificate into a native operation.

For every new operation verify the complete path: input construction → parent identity → concrete algebra/builder → operation registration → MathTool dispatch → typed-flow edge → output provenance → tests. Add negative tests for wrong parents, false provenance, wrong direction, malformed inputs, noncommuting cases, and degenerate witnesses where relevant.

Maven is authoritative for Java. Do not use manual `javac` as a substitute. Keep focused and full clean builds separate. Use Python as an independent exact verifier where it improves confidence. Lean is a certificate checker only. If Co-Scientist cannot invoke CI or Lean, record `CI_NOT_RUN` / `LEAN_NOT_RUN`; never claim they passed. Do not mistake a Maven invocation that reports “No tests to run” for test coverage.

---

# 9. MANDATORY TASK-COMPLETION STANDARD

A task is complete only when all acceptance criteria actually applicable to it are satisfied and evidence exists. For each task, include:

1. exact task ID and original obligation crosswalk;
2. question/hypothesis and precise scope;
3. source equations, code paths, and source-parent identities;
4. derivation/proof, including hypotheses and edge cases;
5. production changes and actual architecture path, if code is required;
6. tests with exact Maven command, terminal exit code, test count and failure/error/skip count;
7. independent verifier and exact receipt/hash if applicable;
8. negative tests/counterexamples and what they exclude;
9. provenance classification for every central object;
10. evidence files and their hashes;
11. status and the reason it is not stronger;
12. next exact task and newly unblocked/blocked downstream nodes.

A task is not complete because a Java class compiles, a test fixture resembles a source object, a source class name sounds appropriate, a proof is written in prose, or a checkpoint claims completion. If a task's full physical acceptance criteria are not met, preserve it as partial/conditional/blocked/underdetermined.

---

# 10. TEST, BUILD, DEBUG, AND COMMIT DISCIPLINE

At startup, determine current Java/Maven toolchain and verify repository build instructions. Do not blindly bootstrap or overwrite an existing correct toolchain. If a toolchain is missing, use the repository's checksum-pinned bootstrap if available and record exact versions and hashes.

For each implementation block:

1. add focused tests first or alongside implementation;
2. run the narrowest relevant Maven tests;
3. run exact independent verification;
4. run broader regression tests;
5. attempt the full clean `groupimp` suite with resource-aware settings;
6. inspect terminal exit codes and reports—never infer completion from partial logs;
7. update evidence and queue immediately;
8. continue with the next task.

If a full build is long-running, inspect process state and logs, preserve its PID and last log offset, and carry out independent work while it runs. If it stalls, diagnose rather than letting it become a reason to end the session. If it genuinely cannot finish within the active window, report the exact state and continue other work.

Before commit/push:

- inspect diff and status;
- ensure no secrets, local archives, generated noise, or unintended mode changes;
- preserve `.gitattributes` and public-upload hygiene;
- run targeted checks;
- commit only coherent verified changes;
- fetch/reconcile remote before push;
- never force-push or rewrite history;
- verify the pushed commit and branch HEAD.

A commit, push, or clean working tree does not complete the assignment. Continue research after publishing a coherent checkpoint.

---

# 11. ADAPTIVE PRIORITY AND DECISION LOOP

After every material theorem, counterexample, source discovery, implementation, or test result:

1. update `DEPENDENCIES.json`;
2. identify which obligations became ready, blocked, or irrelevant under an explicit decision;
3. examine whether a different foundation path, exact solver, proof decomposition, source packet, or earlier author decision changes the critical path;
4. compare candidate tasks by expected leverage, proof closure probability, and relevance to physical identifications;
5. choose the best next task and record why;
6. preserve the previous plan and explain any priority change without rewriting original failure history.

Search prior decisions, old failed branches, previous session artifacts, code comments, issue notes, exact test utilities, source equations, and cross-path maps before inventing a new formalism. A shortcut is valid only if it preserves the same hypotheses, provenance, and conclusion. Prefer one decisive source-native theorem over many low-impact helper classes.

Do not repeatedly retry an approach already refuted by a preserved counterexample. Do not spend the entire run on an isolated algebra calculation when the physical bottleneck is upstream, unless that calculation directly removes a critical dependency.

---

# 12. PERIODIC STATUS REPORTS ARE NONTERMINAL

At reasonable intervals, produce concise factual status records for the user and in the repository. Each report must state:

- Session 127 original launch time and immutable nominal deadline;
- wall elapsed time, effective extension, verified active-work seconds and active-work seconds remaining;
- current branch/HEAD and whether any work is unpushed;
- last fully implemented task and last fully verified task;
- current task/substep;
- 4,096-row obligation distribution and continuation-task counts;
- code/test/evidence changes since the previous report;
- critical path, new findings, blockers and decisions;
- mount and supervisor state.

A report is not a final response. Immediately resume the execution loop after persisting/reporting it. Do not wait for user confirmation or another message. Ask the user only for a decision explicitly reserved to the author by project governance; record that branch as conditional and continue independent work.

---

# 13. FINAL COMPLETION GATE — NO FALSE CLAIMS

Do not prepare a terminal completion report until all of the following are true:

- `verified_active_work_seconds >= 57600` with a valid append-only active-work log;
- the immutable original launch timestamp and deadline are intact;
- the required 16-hour window has actually been satisfied;
- every code change and every claimed task result has verification evidence;
- the original 4,096 obligations preserve their identities, original acceptance contracts, and honest statuses;
- all continuation IDs and original-ID mappings are intact;
- no in-progress task or unverified substep is silently dropped;
- repository branch, HEAD, working tree, local/remote divergence, commit and push status are accurately recorded;
- focused Maven and full clean Maven outcomes are distinguished;
- CI and Lean status is honest;
- each mathematical/physical claim has the correct provenance and scope;
- the final physical SM status is not overstated;
- the run-state is atomically persisted and read back;
- the supervisor is marked complete only after verifying the same conditions.

If any requirement fails, set `run_status = ACTIVE_NOT_COMPLETE`, retain `continuation_required = true`, repair the gap or continue independent work. Do not claim the run is complete.

The final research conclusion may still be `NOT_DERIVED`, conditional, obstructed, or underdetermined. That does not negate a correctly completed 16-hour research assignment. Conversely, a good scientific result does not waive the 16-hour execution requirement.

---

# 14. IMMEDIATE FIRST ACTIONS — DO NOT STOP AFTER BOOTSTRAP OR CHECKPOINT

Execute in this order, without asking the user to say “continue” and without issuing a terminal completion response during the run:

1. **Recover Session 127 identity.** Read `RUN_STATE.json`, original prompt, controlling addendum, active-work log and compaction record. Verify run ID `SESSION127-20261230T221241Z`, original start `2026-12-30T22:12:41Z`, nominal deadline `2026-12-31T14:12:41Z`, hashes, local/remote HEAD and all local changes. Do not reset either clock.
2. **Reconcile active time honestly.** Search durable worker/tool/shell/process logs for auditable prior active intervals. Count only proven intervals. The published checkpoint reports 0 seconds / 0 log entries; do not infer elapsed 11-hour wall time equals active research.
3. **Bootstrap the actual reasoning supervisor.** Inspect OS, available agent runtimes/CLIs, documented resume controls and host persistence. Build `tools/session127_supervisor/` and an agent-runner adapter. Fault-test it with a fake worker, then test a real short reasoning-agent block. The supervisor must relaunch an `ACTIVE_NOT_COMPLETE` worker automatically from durable state. Do not mark supervisor configured until the real reasoning worker demonstrably restarts; Maven is not the worker.
4. **If the current environment cannot run a persistent reasoning supervisor**, record the exact capability gap, inspect alternatives, and keep researching in the current live worker. Do not substitute a shell sleep, Maven child, scheduled no-op or fake heartbeat. Do not state that unattended 16-hour continuity has been secured. Keep the run `ACTIVE_NOT_COMPLETE` and preserve a complete launch-ready adapter.
5. Reconcile the public branch `8fb47f7076646066ee80703988c39f6dc3367fe8`, local code epoch `bf7b99af0c4dead883d81c6ce37b7c8936f8fac9`, resume base `50074217d83c6a651b31cf99e5fb22bee33d2413`, and S126 code epoch. Protect all existing work and verify ancestry before integration.
6. Verify the S120 4,096-row ledger SHA and all 2,207 inherited references using `tools/verify_session127.py`. Preserve the 4,092-untriaged count separately from original source status counts. Never rewrite original contracts.
7. Resume T15747 at the exact next substep in `HANDOFF.md`; run the stated source grep; inspect real producer construction, typed edge, source state and parent identity. Do not redo finished T15746/T15747 scoped controls unless needed for regression.
8. Recompute the full dependency graph. Search all nine foundation paths, historical decisions, source docs, code registrations, operation dispatch and exact solvers for shortcuts or new producer candidates. Adapt downstream priorities immediately when evidence changes.
9. Implement only through the required Algebra → concrete builder/registered operation → MathTool → typed-flow architecture. Add focused and negative tests, independent verifiers, exact evidence and queue crosswalk updates. Continue ready tasks when any one is blocked.
10. Run focused tests and exact verifiers; diagnose the full clean `groupimp` run until a terminal receipt exists. Keep CI and Lean status honest. A green test is an intermediate checkpoint, never the end of the run.
11. After every task or work block, write/verify a nonterminal checkpoint, update `ACTIVE_WORK_LOG.jsonl`, preserve the exact original launch time and remaining active seconds, update the queue, and immediately launch the next task block through the supervisor.
12. During context compaction, reload this entire recovery master prompt and the original prompt/addendum from disk; recover the original run time and deadline, last implemented task, last verified task, exact substep, active log sequence and all key evidence. Never rely on chat summary alone.
13. On mount loss, retry at intervals no longer than five minutes indefinitely; continue independent work and resume after validating the restored workspace.
14. Continue until at least 57,600 verified active-work seconds and 16 hours of wall continuity from the original start are both satisfied, then complete the final source/queue/test/commit audit. If the host cannot support the required persistence, never falsely mark complete; preserve `ACTIVE_NOT_COMPLETE` with the exact blocker and continue whenever a supported worker is available.

**FINAL OPERATING COMMAND:** Continue the already-started Session 127 run now. The current resume point is T15747. The supervisor bootstrap is a mandatory engineering deliverable, not a planning exercise. No checkpoint, test pass, tool failure, mount outage, model response, context compaction, completed task batch, or ordinary process exit ends the assignment. Relaunch the actual reasoning worker from the same durable run state until the 16-hour active-work and wall-continuity gates are satisfied. The 4,096 original obligations remain the governing queue, with exact IDs/contracts and a dependency-aware execution projection.
