# SESSION 127 — 16-HOUR MANDATORY, QUEUE-DRIVEN, AUTONOMOUS STRUCTURAL / ALGEBRAIC STANDARD MODEL DERIVATION

**Execution mode:** implement and investigate continuously; do not return a plan in place of execution.  
**Repository:** `rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Primary objective:** make the largest defensible advance toward a genuine CCDR-native transition mechanism and an integrated structural/algebraic Standard Model derivation, while executing the recovered 4,096-obligation source queue and all newly unblocked work.  
**Duration:** exactly one mandatory run of at least **16 hours (57,600 verified active-work seconds)**, measured from the actual Session 127 launch. This is a hard execution constraint, not a suggestion, estimate, target to stop early, or maximum.  
**Controlling behaviour rule:** **CHECKPOINT ≠ STOP. TEST PASS ≠ STOP. MOUNT FAILURE ≠ STOP. CONTEXT COMPACTION ≠ STOP. BLOCKED TASK ≠ STOP.**  
**Priority:** this prompt is the immutable Session 127 master instruction. Its continuation-control rules override any softer or contradictory wording elsewhere in inherited prompts.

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

## 0.2 Two clocks; no false duration accounting

At actual launch, record:

- `run_started_at_utc` — immutable wall-clock launch timestamp;
- `run_deadline_at_utc = run_started_at_utc + 16 hours` — immutable original deadline;
- `required_active_work_seconds = 57600`;
- `verified_active_work_seconds = 0` or the independently verified amount if resuming an already-launched Session 127;
- `wall_elapsed_seconds`;
- a monotonic clock reference, if the runtime exposes one;
- timezone/offset-aware local timestamp;
- immutable prompt SHA-256 and run ID.

Track active work separately from wall time. Count only actual research, implementation, testing, verification, and evidence/queue work. Do not count idle waiting, a dead process, unattended tool execution without useful parallel work, or mount retry sleep as active work. A mount failure does not erase work already done and does not cancel the task; it can extend wall time until the full active-work requirement is met. Do not fabricate, infer, or retroactively inflate active-work intervals.

The fixed original launch timestamp is never reset by a process restart, context compaction, model switch, tool failure, mount outage, or new chat turn. If Session 127 is resumed after interruption, recover its existing launch time and counter from durable state; do not start a new Session 127 clock.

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

## 1.1 Establish a persistent run record before implementation

Create `docs/audit/session127/` and immediately save:

- `MASTER_PROMPT_ORIGINAL.md` — exact immutable copy of this prompt;
- `RUN_STATE.json` — machine-readable authoritative state;
- `USER_MANDATE.md` — concise transcription of the 16-hour, queue, compaction, and mount requirements;
- `ACTIVE_WORK_LOG.jsonl` — append-only verified work intervals;
- `TASK_QUEUE_RUN.json` — execution projection over the preserved original ledger;
- `DEPENDENCIES.json` — current evidence-based critical path;
- `HANDOFF.md` — current recovery instructions, never a terminal report;
- `CHECKPOINT.md` — human-readable latest checkpoint;
- `COMPACTION_RECOVERY.md` — exact reload procedure;
- `CONTINUATION_CONTROLLER.md` — how the live process/supervisor recognizes and resumes `ACTIVE_NOT_COMPLETE`.

Compute and store the master prompt SHA-256. Never edit the immutable copy in place. Put amendments, discoveries, and decisions in separate versioned files and keep a clear list of controlling addenda.

`RUN_STATE.json` must at least contain:

```json
{
  "session": 127,
  "run_id": "SESSION127-<immutable-launch-id>",
  "repository": "rakovpublic/algebraphysicsflows",
  "branch": "ccdr-derivation-audit",
  "run_started_at_utc": "SET_AT_ACTUAL_LAUNCH",
  "run_deadline_at_utc": "START_PLUS_16_HOURS",
  "required_active_work_seconds": 57600,
  "verified_active_work_seconds": 0,
  "wall_elapsed_seconds": 0,
  "master_prompt_path": "docs/audit/session127/MASTER_PROMPT_ORIGINAL.md",
  "master_prompt_sha256": "COMPUTE_AT_LAUNCH",
  "starting_head": "VERIFY_AT_LAUNCH",
  "current_head": "VERIFY_AT_LAUNCH",
  "last_fully_implemented_task_id": "RECOVER_FROM_EVIDENCE",
  "last_fully_verified_task_id": "RECOVER_FROM_EVIDENCE",
  "in_progress_task_id": "RECOVER_AND_RECONCILE_T15746",
  "in_progress_substep": "EXACT_NEXT_UNVERIFIED_SUBSTEP",
  "run_status": "ACTIVE_NOT_COMPLETE",
  "continuation_required": true,
  "terminal": false,
  "requested_16h_completed": false,
  "mount_status": "UNKNOWN",
  "supervisor_status": "UNKNOWN"
}
```

Use atomic file replacement or an equivalent safe persistence pattern. Preserve backups of the previous valid state. If a state write fails, do not assume success; repair persistence and continue with the last verified state.

## 1.2 Host-level persistence is a required engineering workstream

A prompt cannot keep a process alive after the host kills that process. Therefore, do not rely on wording alone. At launch, determine what execution environment is actually available and establish or verify a persistent supervisor wherever supported: a long-lived local process, agent runtime controller, Windows scheduled task/service, or equivalent orchestrator.

The supervisor must:

- own the immutable run ID, original launch time, deadline, active-work log, and state-file path;
- distinguish `ACTIVE_NOT_COMPLETE` from `COMPLETE`;
- treat a normal model response, checkpoint, test result, or handoff as nonterminal while the run gate is unmet;
- detect unexpected process exit, lost browser/runtime session, and workspace/mount disappearance;
- preserve the original run clock and active-work total;
- relaunch/resume the same assignment from the latest valid durable state, not create a fresh run;
- prevent duplicate concurrent workers from corrupting the same working tree;
- record every interruption and recovery with UTC timestamps;
- keep retrying until the run is truly complete or explicitly cancelled by the user.

If a restart is possible, start it automatically. Do not ask the user to say “continue” after every interruption. If the current platform has no persistent supervisor capability, investigate and implement the strongest available local supervisor (PowerShell/service/scheduled task or the actual supported runtime). Never claim that unattended 16-hour continuity is secured until a real supervisor has been configured and its restart path has been tested. In the absence of that capability, continue the live assignment for as long as the runtime permits, preserve a precise recovery package, and report the infrastructure limitation honestly—do not call it a completed 16-hour run.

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

The latest public-branch snapshot verified while preparing this prompt is:

- repository: `rakovpublic/algebraphysicsflows`;
- branch: `ccdr-derivation-audit`;
- public HEAD: `dfa5083f10774e488159b1aa919a9a583e6865e8`;
- public commit time: `2026-12-30T22:08:00Z`;
- public commit parent: `788492a7068c3acce73da4ad17f8e780d1afda90`;
- S126 audit directory is published under `docs/audit/session126/`.

**Important reconciliation issue:** S126 `RUN_STATE.json` records `current_head = a5372adcb0cd28a0281c2f4189b1cd54728c4580` as the last verified code epoch, while the published documentation commit `dfa5083...` has parent `788492a...`. Do not assume that the S126 code epoch is present in the currently published branch merely because the run-state file mentions it. Verify whether `a5372ad...` exists as a reachable commit, on another ref, in the local checkout, or only as a recorded code epoch. Compare the exact production tree and tests. Preserve any newer local/unpushed code and never discard it merely to match public HEAD.

At startup:

1. inspect the real active project location; run `git status --short --branch`, `git rev-parse HEAD`, `git branch -vv`, `git remote -v`, and `git log --oneline --decorate -15`;
2. inspect local-vs-remote divergence without destructive commands;
3. fetch remote refs if network is available, but never force-push or rewrite public history;
4. compare the local code epoch, S126 evidence, public commit, and remote branch tree;
5. inspect S126 `MASTER_PROMPT_ORIGINAL.md`, `RUN_STATE.json`, `HANDOFF.md`, `TASK_LEDGER.json`, `TASK_QUEUE_RUN.json`, `DEPENDENCIES.json`, `DERIVATION.md`, `VERIFICATION.md`, all `CONTINUATION_T15740`–`CONTINUATION_T15745` records, and evidence files;
6. inspect `docs/audit/session120/SESSION120_SOURCE_PACKET.md` and the original 4,096-obligation ledger;
7. verify the current task against code, tests, commit history, and receipts—not a single summary field;
8. only then create Session 127's immutable launch timestamp and start its clock.

Useful startup commands (adapt paths only after checking the actual checkout):

```bash
git status --short --branch
git rev-parse HEAD
git branch -vv
git remote -v
git log --oneline --decorate -20
git fetch --all --prune
git status --short --branch
git log --oneline --decorate --graph --all -30
```

Do not run `git reset --hard`, `git clean -fd`, force-push, or overwrite user changes as a shortcut. Do not claim the remote branch contains code that exists only in an unpushed local tree.

---

# 3. S126 HANDOFF — RESUME THE EXACT VERIFIED FRONTIER

S126 records the following authoritative published status (recheck at runtime):

- original S126 start: `2026-12-30T18:18:37Z`;
- requested S126 deadline: `2026-12-31T10:18:37Z`;
- recorded elapsed time at checkpoint: `7,319` seconds;
- S126 16-hour request: `false` / not completed;
- continuity interrupted: `true`;
- last fully implemented task: `T15745`;
- last fully verified task: `T15745`;
- in-progress task: `T15746`;
- in-progress status: `SOURCE_AUDIT_OPEN`;
- next exact action: trace source-native spatial origin/embedding and an actual pre/post constraint producer;
- published handoff explicitly says **T15746**;
- original 4,096 obligations: 3,901 not executed, 192 partial, 3 scientific/original targets unproved;
- inherited references: 2,207, separate from the 4,096 obligations;
- new full original physical closures in S126: zero;
- physical Standard Model status: `NOT_DERIVED`.

S126 task outcomes, all scoped and not physical-SM closures:

| Task | Result to preserve |
|---|---|
| T15740 | Exact counterexample: arbitrarily many but finitely many saturation jets at an initial point do not determine whether a finite first-hit event occurs in the declared reduced scalar model. Do not generalize this to a no-go theorem for CCDR. |
| T15741 | Identified source/legacy mismatch: source matter-density occupancy integrand differs from legacy entropy-density rendering. Do not assume matter density equals entropy density. |
| T15742 | Established axis-selection ambiguity for the specified family of equal-centre, equal-mass windows. Window summaries alone do not select the physical direction. |
| T15743 | Replaced a dense rational commutator calculation with an existing exact sparse solver; this is an engineering/performance improvement, not a physical derivation. |
| T15744 | Derived a conditional oriented-quotient sign; the metric projector alone does not determine it. |
| T15745 | Added an exact polynomial-witness check for field preservation on a declared constraint locus. This is conditional evidence, not native field transport or a complete physical reset. |

Recorded verification boundary:

- focused S126 Maven epochs include 90 tests for T15740, 7 tests for T15742–T15743, and a final focused clean run of 47 tests for T15744–T15745; preserve each command/receipt and confirm the source epoch;
- final full clean `groupimp` Maven attempt: no terminal result; latest checkpoint had zero completed class reports and zero observed tests. It is **not** a full-build pass;
- CI not run; Lean not run;
- `testjson` produced no tests to run where applicable.

## 3.1 T15746 is the mandatory first reconciliation target

The published S126 `HANDOFF.md` gives this next task:

```bash
git grep -n -E 'SpatialTangentEmbedding|EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT|SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS' -- groupimp/src/main/java
```

Trace the source-native spatial origin/embedding and the joint constraint producer. Investigate at minimum:

- `SpatialTangentEmbedding`;
- `Session124EventBridgeAudit`;
- `TriggerCascadeAdmission`;
- their actual source parents, construction sites, operation registrations, and test fixtures;
- whether one genuine source parent produces both the pre/post constraint transport and the spatial embedding required by the complete leaf.

Require parent identity and actual producer lineage. Coordinate equality, matching names, matching dimensions, declared provenance strings, or a comparator object are not enough.

## 3.2 Resolve T15746 versus T15747 without skipping work

A later user-facing explanation referred to T15747, but the published S126 `RUN_STATE.json` and `HANDOFF.md` record T15746 as `SOURCE_AUDIT_OPEN`. Therefore:

- inspect local source, branch refs, uncommitted changes, T15746 receipts, task continuation records, and test results;
- if T15746 has a complete implementation **and** terminal verification evidence in the actual current tree, document the precise closure and resume at the earliest unverified T15747 substep;
- otherwise resume T15746 exactly where its last verified substep ends;
- if T15746 is partially complete, do not restart completed parts; finish the remaining proof/implementation/test obligations;
- never silently skip T15746 because a prose summary says T15747;
- never mark T15746 complete merely because the source audit was read or a likely producer was named.

S126's current handoff says that T15744/T15745 are complete only in their conditional scopes; a supplied sign or declared field witness does not fill missing state-to-native-leaf provenance. The source still lacks a verified native window/admissibility law and actual complete reset; no event-selected labelled endpoint or operator was derived.

---

# 4. THE 4,096-OBLIGATION QUEUE — AUTHORITATIVE PRESERVATION AND ACTIVE EXECUTION

The authoritative original allocation is:

- source: `docs/audit/session120/SESSION120_TASK_LEDGER.json`;
- expected SHA-256: `e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`;
- pointer: `/initial_obligations`;
- original rows: exactly 4,096, IDs `T11540` through `T15635`;
- status counts recorded by S125/S126: 3,901 `NOT_EXECUTED_NO_COMPLETION_CLAIM`; 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`; 3 `SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`;
- the 2,207 inherited source references are a separately validated reference index, not extra obligations;
- continuation records from S122–S126 are separate from the original 4,096 rows.

Verify the source hash and every row/pointer at startup. Preserve original wording, ID, scope, acceptance contract, and status history. Do not rewrite an unsuccessful task into an easier surrogate. Do not claim all 4,096 are a flat immediately executable task list: the recovered source says `RECOVERED_STATIC_NOT_EXECUTABLE_BY_DEFAULT`.

Build and maintain a dependency/readiness projection that identifies:

- executable now;
- executable after a named prerequisite;
- blocked by a specific absent source object/premise;
- already fully closed by evidence under the original acceptance contract;
- partial only;
- scientifically unproved or underdetermined;
- superseded only by an explicit, traceable decision (never by silent deletion).

After every material discovery, reclassify the frontier. Select work by dependency leverage and scientific critical-path value, not merely ascending task ID. Preserve an original-ID ↔ continuation-ID crosswalk with reasons. A continuation theorem closes an original task only if its original acceptance contract is actually satisfied. Never count the 2,207 references as extra tasks. Never stop when a small batch or chosen frontier is exhausted: refill the frontier from the original ledger, dependencies, and newly discovered necessary tasks.

A blocked task triggers source inspection, counterexample/underdetermination proof, or independent ready work. It never ends the assignment.

---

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

The S126 dependency state lists:

1. `balance_entropy_area` — blocked: source-derived measure, content/entropy evolution, flux/window, local time, forward-invariant domain and first-hit premises;
2. `local_selection` — blocked: source-defined occupancy, normalization, centre/window and exact admissibility;
3. `complete_reset_leaf` — blocked: full addressed geometry, matter, Weyl, gauge, content, constraints, orientation, field/carrier transport and physical spatial embedding;
4. `native_queue_event` — blocked: field/content transfer and native event policy;
5. `native_label_endpoints` — blocked: native state-to-labelled-spinor/source evaluation with matching event parents;
6. `native_selected_jet_pairing_operator` — blocked: genuinely selected jet and pairing/operator from the native chain;
7. `physical_SM_components` — not derived: marked carrier/gauge group and charges, chirality/matter, history/families, Higgs/interactions, anomalies, Lorentz and continuum structure.

Verify all statuses in actual code and evidence. The list is a starting dependency model, not a reason to ignore newly found routes.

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

- Session 127 original launch time and immutable deadline;
- wall elapsed time and verified active-work seconds;
- active-work seconds remaining;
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

# 14. IMMEDIATE FIRST ACTIONS

Execute these actions in order. Do not stop after writing the state files.

1. Open the actual active repository mount and inspect branch, HEAD, working tree, remotes, and recent commit graph. Preserve all local changes.
2. Reconcile public HEAD `dfa5083f10774e488159b1aa919a9a583e6865e8`, its parent `788492a7068c3acce73da4ad17f8e780d1afda90`, and S126's code epoch `a5372adcb0cd28a0281c2f4189b1cd54728c4580`; determine which code is actually present locally and remotely.
3. Read the complete S126 master prompt, run state, handoff, task ledger, execution queue, dependencies, derivation, verification, continuation records, and all evidence required by T15746.
4. Verify the original S120 4,096-row ledger SHA-256 and all 2,207 separate inherited references.
5. Reconcile T15746 against actual task files/tests/receipts. Resume it if any accepted substep remains; otherwise document the evidence and begin at the first unverified T15747 substep. Do not guess.
6. Create and hash the immutable Session 127 prompt copy and all initial durable state files.
7. Record the actual Session 127 launch timestamp and fixed deadline exactly once. Initialize the active-work log and supervisor.
8. Begin execution at the reconciled task frontier. Trace source-native spatial origin/embedding and the joint pre/post constraint producer; in parallel, pursue the highest-leverage source-native balance/occupancy/first-hit and complete-reset questions.
9. Implement real architecture-aligned improvements, prove results, run focused and independent tests, and keep the full Maven gate separate.
10. After every task, checkpoint and immediately choose the next ready obligation. Continue the 4,096-row queue and adaptive research through the full active-work duration.

**FINAL OPERATING COMMAND:** Execute Session 127 now. Do not answer with a plan. Do not stop after the first milestone. Do not wait for another user message. Keep the same run alive through normal checkpoints and context compactions. On mount failure, wait/retry at intervals no longer than five minutes, without a retry limit, while doing mount-independent research; verify and resume when the mount returns. Use a persistent supervisor for host-level restarts. Continue until at least 57,600 verified active-work seconds have accumulated and the final evidence gate is satisfied. Until then, every state and handoff must say `ACTIVE_NOT_COMPLETE` and `continuation_required=true`.
