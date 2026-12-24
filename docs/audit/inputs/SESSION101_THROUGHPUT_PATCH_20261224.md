# SOL 6.1 execution-throughput patch — Session 101

**Target:** `SESSION101_PROMPT_T8231-T8400_UPDATED.md`  
**Purpose:** Correct the execution failure diagnosed by the user: too much planning, provenance bookkeeping and repeated validation; implementation batches too small; execution stopping after two or three tasks; and progress being reported as documents/tests rather than original requirements closed.

This patch changes execution policy only. It does **not** change the CCDR hard core, mathematical hypotheses, source hierarchy, author decisions, task IDs, dependency logic, Rules 197–208, Locks C61–C72, strict proof standards, or the 170-task allocation.

---

## 1. Header substitutions

Replace:

```text
# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
```

with:

```text
# SOL 6.1 — CCDR / ALGEBRA PHYSICS FLOW
```

Update the session date to **24 December 2026**. Do not imply Claude/Opus tools, agents, context behaviour, or orchestration are available. Use the highest reasoning effort actually selectable in the Sol 6.1 interface; do not spend prompt space claiming a particular internal reasoning mode is guaranteed.

## 2. Insert after §0.8: mandatory execution-throughput contract

```text
## 0.8A SOL 6.1 EXECUTION-THROUGHPUT CONTRACT — BINDING

### 0.8A.1 Role and objective

Act as the implementation operator and mathematical investigator, not as a planning-only reviewer.
The task is to close original S101 requirements through code, exact mathematics or a precise terminal obstruction. Do not substitute a plan, audit document, test count, line count, or progress narrative for implementation or proof.

The 170 task IDs are the audit ledger, not 170 separate conversation turns. Execute dependency-linked groups in larger coherent batches. Do not stop after two or three tasks merely because a small local patch or checkpoint is complete.

### 0.8A.2 Batch size and continuation rule

- Build each work batch from the existing dependency graph. Target approximately 8–15 original task IDs per batch when dependencies and available inputs permit. A batch may include more when tasks share one implementation vertical slice.
- The target is a throughput guide, not permission to mark unfinished work complete. Never pad a batch or claim success to hit a count.
- If only 1–3 tasks in the current batch are blocked, immediately proceed to the next independent ready tasks or workstream. A blocker in one branch does not suspend P7, software architecture, mathematical counterexamples, or other independent work.
- Do not end a work cycle after a small patch while ready, dependency-satisfied work remains. Continue until the next genuine hard boundary: missing required user decision, unavailable source/input, tool failure that cannot be recovered, resource cap, or actual context/session limit.
- Do not ask the user to say “continue” when there is remaining in-scope work and the environment permits continuation.
- At the end of a cycle, state the exact closed task range, the next ready batch, and the one actual blocker (if any). Do not write a long status essay.

### 0.8A.3 Requirement closure — what counts as progress

A task is CLOSED only when its original requirement has one of these outcomes:

1. `IMPLEMENTED`: production implementation exists in the mandatory architecture and is committed; evidence identifies the concrete classes, operations and graph path.
2. `PROVED`: exact mathematical result with hypotheses, proof/certificate and independent falsifier or counterexample check.
3. `TERMINAL_ABSENT`: the required source/input was searched with a bounded, reproducible scope and is genuinely absent; dependent native claims are blocked, but independent work continues.
4. `SCOPED_OBSTRUCTION`: a verified mathematical/software obstruction with exact scope and certificate.
5. `RESOURCE_LIMIT`: exact cap/frontier and reproducible partial state are recorded.
6. `BLOCKED_DEPENDENCY`: the precise upstream task and absent artifact are named; continue every independent task.

`INSPECTED`, `PLANNED`, `DOCUMENTED`, `TEST_WRITTEN`, `TEST_COUNTED`, `AUDITED` and `PARTIALLY_PATCHED` are not closure statuses. They may be progress notes only.

For every task, the ledger must show: requirement; actual deliverable; changed production files or proof artifact; commit; evidence/provenance; dependencies; and terminal status. A task may be terminally absent/blocked only after the specified investigation is complete, not merely because it is inconvenient.

Track two separate metrics:
- `requirements_closed`: number of original S101 tasks with a genuine terminal outcome;
- `positive_implementation_or_proof`: number of tasks with an implemented or proved positive result.

Never inflate either metric by counting tests, documents, assertions, commits, subtasks or repeated checks as extra S101 tasks.

### 0.8A.4 Implementation-first batching

For each ready dependency cluster:
1. Read the relevant existing code once and identify the real extension point.
2. Map the cluster's task IDs to concrete production operations/classes and their typed inputs/outputs.
3. Implement the complete coherent vertical slice across all necessary files in one batch; do not split a naturally connected implementation into tiny patches.
4. Add the minimum provenance/evidence required directly to typed results and the task ledger while implementing.
5. Review the diff for architecture compliance and unintended scope.
6. Commit the coherent implementation batch.
7. Proceed to the next ready batch without waiting for the final test phase.

Do not produce a new implementation plan when the existing task/dependency plan already gives the next action. Do not repeatedly rediscover the architecture. The T8239 inventory is the baseline; update only entries changed by implementation.

### 0.8A.5 Bound planning, audit and provenance overhead

- Planning, inventory and release archaeology must be bounded to the evidence actually required by the current tasks. The preregistration is a concise mathematical lock, not a second research report.
- Do not create extra audit documents, duplicate ledgers, explanatory reports, diagrams or summaries unless an S101 task explicitly requires them.
- Do not repeat a repository-wide scan, source search, hash pass or architecture inventory when the underlying tree/source has not changed. Reuse verified outputs and record their exact commit/hash.
- Record evidence alongside the implementation: result certificate, source-quote ID, producer operation ID, run ID, input/output hash and task assertion ID. Do not postpone all provenance until a separate paperwork phase, but do not let provenance formatting delay the implementation.
- As a default, keep planning/audit/reporting below 10% of execution effort, excluding source research and exact proof work that is itself an original requirement. If the task genuinely requires more, state why.
- Never use a missing scientific premise to defer implementable software tasks. A native derivation may be `SOURCE_INPUT_MISSING`; the type, absence propagation, graph rejection, comparator boundary and independent tests around that absence may still be implemented.

### 0.8A.6 Testing policy — all broad execution at the final gate

- Do not run full Maven suites, regression chunks, independent checkers, verifier suites or the mutation campaign during implementation batches.
- Write or update the required tests/checkers as part of implementation, but defer execution to Block H / T8386–T8390.
- Do only static diff review and necessary non-test repository operations during implementation. If a command is a test, compile, verifier or regression run, defer it unless the user explicitly overrides this rule.
- In particular, the finished source-binding implementation is to be committed without further tests. Record `TESTS_DEFERRED_TO_FINAL_GATE` and do not imply it has been tested.
- At the final gate, run the complete required verification in the prescribed order, capture exact commands/tree hashes/exit codes, and classify every failure. A failed final test does not erase the implementation; it changes its acceptance status and creates a concrete repair task.
- Until final verification succeeds, use `IMPLEMENTED_UNVERIFIED` (or `COMMITTED_UNVERIFIED`) rather than `TESTED`, `VERIFIED` or `ACCEPTED`.

### 0.8A.7 Commits and clean checkpoints

- Commit completed coherent production batches; do not wait for the entire session to finish before committing valuable implementation.
- The immediate first action is to inspect the current worktree and identify the finished source-binding implementation. If its implementation is complete and in scope, commit it now without running more tests. Do not rewrite it solely to create activity.
- Use a descriptive commit message naming the actual feature/task range. Record full commit and tree hashes in the task ledger.
- Do not commit half-written files or claim a commit when no repository write occurred.
- A checkpoint is a recovery boundary, not a reason to stop. After committing, continue to the next ready work batch.

### 0.8A.8 Parallelism and tool discipline

- Parallelize independent read-only investigations only when supported by the actual environment.
- Keep production writes serialized by dependency cluster. Do not create concurrent conflicting edits to shared files.
- If subagents are unavailable, execute directly and sequentially; never pretend that parallel agents ran.
- Batch related repository inspection and commands. Avoid repeated status calls, repeated test runs, and repeated full-tree scans without a changed input.
- If a tool call fails, attempt a bounded recovery and continue unrelated work. A tool failure is not a reason to return a plan instead of doing available work.

### 0.8A.9 Hard-stop rules

Stop only when no ready task can proceed without a missing user decision/source/input, a verified resource limit has been reached, the necessary tool is unavailable after recovery, or the actual session/context limit is reached. Before stopping, commit all complete work, persist the task ledger and next pointer, and list the next ready tasks. Never stop merely because a two- or three-task mini-batch has ended.
```

## 3. Replace §0.8 priority text with this throughput-aware version

Keep the existing A–H scientific priority ordering and exact P7 resource caps. Add the following at the end of §0.8:

```text
The priorities are dependency-aware, not a serial permission gate. Once the one-pass preflight has established enough information to work safely, begin implementation. A missing S100 bundle/source artifact blocks only tasks that rely on that artifact; it does not block independent P7 work, implementation of typed absence handling, or architecture work whose contracts are already established. Do not spend the session re-auditing the same baseline.

Work is scheduled in coherent dependency-linked batches, not one task per turn. The batch should close original requirements, not merely touch them. Target 8–15 task IDs where feasible; continue to the next ready batch if fewer than that number can be closed because one branch is blocked.
```

## 4. Targeted task edits

Apply these replacements to the existing task list; preserve all task IDs and their order.

### T8235 — replace

```text
**T8235 — ★ S100 reproduction baseline.** Inspect the stored S100 independent-checker, verifier, mutation, Maven and regression artifacts and verify their provenance/tree hashes. Do not rerun broad tests during preflight. Record each prior result as verified-from-artifact, stale, missing or unverified. Defer all new S101 checker/verifier/mutation/Maven/regression execution to T8386–T8390. The baseline audit must not block independent implementation batches. CI is `CI_NOT_RUN` unless an observed CI job/log exists.
```

### T8237 — replace

```text
**T8237 — ★ Rules 197–208 and locks C61–C72.** Implement the rule/lock records and the positive/negative test cases in the existing verifier/graph-test architecture. Do not run the test suites during implementation; execution is deferred to T8388–T8390. Include the migration map in the existing rulebook rather than creating a duplicate audit document.
```

### T8240–T8242 — replace task descriptions

```text
**T8240 — ★ Typed schema and provenance contract.** Define only the exact fields needed by the implementation cluster: `UpdateLaw`, `TransitionState`, `SpectralFlag`, `OrientationLocalSystem`, `ResetMapResult`, reset differential/stratified results, `ConstraintTransportResult`, `EventQueuePolicy`, `CascadeState`, `CascadeHistory`, P7 variety/transport results, `FrameFreeCarrierResult` and `SST101Result`. Put contracts in production types or the existing schema source; no separate design report.

**T8241 — ★ Preregistration and limits.** Freeze the mathematical hypotheses, counterexamples, transporter axioms, P7 caps and no-go outcomes in one concise preregistration record (target ≤2 pages). Do not use this task to generate a broad plan or duplicate the task list.

**T8242 — ★ S101-PREREG commit.** Commit the concise preregistration and required input/source records before production FLOW changes. Immediately continue into the first implementation batch; this commit is not a session checkpoint that permits stopping.
```

### T8378 — replace

```text
**T8378 — ★ Architecture conformance audit.** Verify architecture conformance from the actual implementation diff, registrations and MathTool paths produced in T8239–T8377. Do not repeat a repository-wide inventory; identify only concrete deviations and fix them in the current implementation batch where possible.
```

### T8381 — replace

```text
**T8381 — ★ Architecture inventory final.** Generate the final inventory from the source tree and task ledger after implementation. Update only changed classes, operation IDs, registrations, graph edges and initialization order; do not recreate the T8239 inventory or write a parallel architecture report.
```

### T8386–T8390 — replace

```text
**T8386 — ★ Maven focused tests.** First full test-execution point for S101. Run Maven only from the correct module root and final implementation tree; record tree SHA, command, exit code and logs. Do not backfill earlier per-patch test runs.

**T8387 — ★ Maven regression chunks.** At the final gate, run the required S100, S99, S98, S97, S96, S95, S94 and earlier established chunks from the correct trees. Classify known failures and all NPEs; do not suppress.

**T8388 — ★ Independent checker.** Execute `check_independent101.py` only after the implementation batch is closed. It must use independently implemented exact mathematics and must not import Java-produced expected values.

**T8389 — ★ Session verifier.** Execute `verify_session101.py` only at the final gate. Verify Rules 197–208, Locks C61–C72, provenance, task evidence, schemas, graph, queue policies, reset ranks, P7 varieties and release hygiene. State exact check count/profile.

**T8390 — ★ Mutation suite.** Execute the ≥80 targeted mutants only at the final gate, after the implementation is frozen. Report every mutant result and any uncovered operation family.
```

### T8395 — replace

```text
**T8395 — ★ Documents.** Generate the required concise mathematical documents from completed proofs, certificates and committed code. Do not draft them before the corresponding result exists; do not duplicate the task ledger or use prose to substitute for a missing implementation/proof.
```

### T8397 — replace

```text
**T8397 — ★ Report and handoff.** Generate one report and one handoff directly from the final task ledger and committed evidence. Avoid duplicate status narratives. Include one row per task and every unresolved blocker.
```

## 5. Amend dependency order §5

Append:

```text
Execution batching rule: task dependencies define the order inside a batch; they do not require a new assistant turn per task. Complete every ready task in the same dependency cluster before reporting a checkpoint. If one task is blocked, mark its precise blocker and continue all other ready tasks. The T8235 baseline reproduction is no longer a precondition for production work; saved baseline evidence is inspected in preflight and broad reruns occur at T8386–T8390. Source-law absence blocks native physical claims, not implementation of typed absence handling, graph rejection, comparators or independent P7 work.
```

## 6. Amend §6.7 architecture acceptance tests

Retain all seven acceptance conditions, but append:

```text
Implement the vertical slice during the relevant production batch. Do not create a separate test-and-audit turn after every operation. Test code is authored alongside implementation; its execution is deferred to the final gate T8386–T8390. A vertical slice may be `IMPLEMENTED_UNVERIFIED` until that gate. Never claim it passed before actual execution.
```

## 7. Amend §7.1 verification timing

Prepend:

```text
Verification timing is binding: no full Maven, regression, checker, verifier or mutation-suite execution before Block H. During Blocks A–G, write required test/checker code and perform static diff review only. Run all verification once, against the final implementation tree, in T8386–T8390. Any explicitly user-requested exception must be recorded with scope and must not trigger repeated broad testing.
```

Retain the existing suite contents and coverage requirements.

## 8. Amend §8 terminal acceptance criteria

Append:

```text
Execution-throughput acceptance:
- Report `requirements_closed` and `positive_implementation_or_proof` separately.
- Report the number of tasks merely inspected/planned/documented as zero contribution to closure.
- Identify each coherent implementation batch, its original task IDs, production files, commit and deferred-test status.
- No batch may be called complete solely because its tests were written or its documentation exists.
- Source-binding implementation must be committed without further tests and explicitly marked `COMMITTED_UNVERIFIED / TESTS_DEFERRED_TO_FINAL_GATE` until T8386–T8390.
- A session stop after only 2–3 tasks is unacceptable when additional dependency-satisfied work remained available. If the actual environment forced the stop, state the specific hard limit and list the exact ready tasks left untouched.
```

## 9. Amend §9 final response format

Add these as the first two items (renumber the existing items):

```text
1. **Throughput and commits:** original task IDs closed; `requirements_closed`; `positive_implementation_or_proof`; coherent batches; production files changed; full commit/tree hashes; source-binding commit; deferred tests.
2. **Work not counted as completion:** tasks only inspected/planned/documented/test-written; explain why they remain open.
```

Keep the full 170-task ledger and all scientific result sections. Do not replace a detailed ledger with aggregate counts.

---

## Patch rationale / expected behavioural change

The current prompt already has extensive scientific safeguards, but the workflow leaves too much room for the model to treat each small task as a stopping point. It also front-loads the S100 rerun and repeatedly asks for inventory, audit and evidence work before implementation. This patch makes the following changes:

- One-pass preflight; no repeated baseline archaeology.
- Task IDs are grouped into implementation batches, not separate turns.
- Ready work continues when one task is blocked.
- Implementation and evidence are produced together.
- Audit/provenance is bounded and does not replace code.
- Tests are written during implementation but executed once at the final gate.
- Finished source-binding implementation is committed now, without further tests, and truthfully marked unverified until the final test gate.
- Progress is measured by original requirements closed, not by documents, test counts or small patches.

The patch is a throughput correction, not a relaxation of the proof burden. No scientific result may be promoted because the execution target is larger.

### T8383–T8385 — clarify implementation versus execution

```text
**T8383 — ★ Production vertical slices.** Implement the complete MathTool-discoverable and typed-flow-invocable production path for each new/extended operation family, including native-absent and comparator branches. Author the acceptance harness during implementation; defer actual discovery/invocation runs to T8386.

**T8384 — ★ Domain predicates and fail-closed behavior.** Implement explicit input types, domain predicates, output types, hypotheses and exact laws for every operation; author invalid-input test cases. Do not execute them before T8386.

**T8385 — ★ Typed graph rejection suite.** Implement rejection test cases for fabricated update law, queue without policy, CascadeState without post-state, metric-as-full reset, full-nullity-as-spatial rank, missing post-fold transport, arbitrary spectral flag at tie, sampled path test and unproven A3. Defer execution to T8386–T8389.
```
