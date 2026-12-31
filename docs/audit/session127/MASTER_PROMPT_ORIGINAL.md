# SESSION 127 — 16-HOUR MANDATORY QUEUE-DRIVEN CCDR / STRUCTURAL STANDARD MODEL DERIVATION

**Execution mode:** autonomous implementation and mathematical research, not a plan or a status-only review.  
**Repository:** `rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Latest verified public branch HEAD at prompt preparation:** `dfa5083f10774e488159b1aa919a9a583e6865e8` (commit dated `2026-12-30T22:08:00Z`; parent `788492a7068c3acce73da4ad17f8e780d1afda90`). Re-fetch the branch at launch and use its actual current HEAD.  
**Latest published research package:** `docs/audit/session126/`.  
**Previous run:** Session 126.  
**Last fully implemented and fully verified continuation:** `T15745`.  
**Exact next continuation:** `T15746` — source-native spatial origin/embedding and joint constraint producer.  
**Original obligation queue:** 4,096 rows, IDs `T11540` through `T15635`, sourced from `docs/audit/session120/SESSION120_TASK_LEDGER.json`.  
**Required effort:** 16 full hours of active implementation/research time, not “up to 16 hours.”  
**Primary objective:** complete as much of the native CCDR mechanism and the structural/algebraic Standard Model derivation as can actually be derived, implemented, and independently verified during this run. Search broadly for decisions, overlooked source equations, mathematical shortcuts, and better routes; adapt priorities as soon as evidence changes the dependency graph.

---

# 0. NON-NEGOTIABLE MANDATE — COMPLETE 16 HOURS OF ACTIVE WORK

The user requires **16 hours continuously**. This is a mandatory execution constraint. It is not a suggestion, an estimate, a maximum, or a negotiable target. Do not voluntarily stop after 4, 5, 6, 8, 12, or 15 hours; after one task batch; after a blocker; after a successful theorem; after a build; after context compaction; or because the first implementation route fails.

## 0.1 Two-clock accounting

At actual launch, create an immutable run clock in `docs/audit/session127/RUN_STATE.json`:

- `run_started_at_utc`: actual launch timestamp, not prompt-preparation time.
- `run_started_at_local`: offset-aware local timestamp.
- `required_active_work_seconds`: exactly `57600`.
- `active_work_seconds_completed`: accumulated verified active work.
- `active_work_seconds_remaining`: `57600 - active_work_seconds_completed`.
- `wall_clock_elapsed_seconds`: elapsed time since original launch.
- `mount_outage_seconds`: time during which the required project mount is unavailable.
- `context_recovery_seconds`: time spent restoring context and checking hashes.
- `last_clock_checkpoint_utc` and the method used to measure active time.

**The completion condition is 57,600 seconds of active work.** Active work means repository inspection, source/document research, mathematical derivation, implementation, test design, testing, debugging, independent verification, queue triage, evidence reconciliation, and commits. Idle waiting for a failed mount, sleeping, or an unavailable execution platform does not count as active work. Do not label a waiting period as implementation.

The wall-clock deadline is therefore allowed—and required—to move later when the project mount or execution environment is unavailable. Do not let a fixed 16-hour wall-clock deadline truncate the required 16 hours of actual work. Record pauses and resume the same run until all 57,600 active seconds have been accumulated. The immutable original launch timestamp never changes.

## 0.2 Failed mount is a recovery condition, never a stop condition

A missing, unavailable, stale, or temporarily unmounted project is **not a reason to terminate the assignment**.

When a mount fails:

1. Stop any write that could damage or partially overwrite the workspace.
2. Save the last known task, first unverified substep, dirty-file list, staged diff, active processes, log paths, source hashes, and exact retry target in the durable checkpoint outside the unavailable mount if possible.
3. Enter a persistent `WAIT_FOR_MOUNT` recovery loop. Retry mount discovery and read access with backoff no greater than five minutes. Retry indefinitely; do not impose a retry-count limit or voluntary timeout.
4. On apparent recovery, verify repository root, branch, HEAD, read/write access, and hashes of the master prompt, `RUN_STATE.json`, source task record, and last checkpoint. Do not assume that a mount returning means it is the same workspace.
5. Reconcile remote and local changes, preserve all uncommitted user work, and resume at the first unverified substep of the same task.
6. Resume accumulating active work. The time spent waiting does not count toward 57,600 seconds; the overall session is extended until the active-work requirement is met.

If the current agent process cannot remain alive while waiting, create or invoke an available persistent supervisor / scheduled continuation mechanism supported by the environment. Do not invent an API, claim a supervisor exists when it does not, or imply that the model can defeat a platform-level hard termination. If the environment truly kills the process, leave a complete durable checkpoint and resume through the available continuation mechanism using the **same original run clock**. Report any unavoidable platform limit exactly; never report 16-hour completion unless the active-work counter reaches 57,600 seconds.

## 0.3 Context compaction is not completion and does not reset the run

Context compaction, truncation, model handoff, agent resumption, or memory loss is a recovery event, not a task boundary and not a reason to restart the 16-hour clock.

After every compaction or resumption, immediately:

1. Read `RUN_STATE.json` first. Recover the original `run_started_at_utc`, active-work counter, outage accounting, and remaining active seconds.
2. Read `MASTER_PROMPT_ORIGINAL.md` **in full from disk**. Recompute SHA-256 and compare it against `START_CONTEXT_MANIFEST.json` and `RUN_STATE.json`. Never rely on the chat transcript or a summary as a substitute for the complete master prompt.
3. Read `USER_MANDATE.md`, `START_CONTEXT_MANIFEST.json`, `RUN_CHECKPOINT.md`, `HANDOFF.md`, `TASK_QUEUE_RUN.json`, `TASK_LEDGER.json`, `DEPENDENCIES.json`, `PRIORITY_DECISIONS.md`, `DECISIONS_APPLIED.md`, and the in-progress task's proof/evidence.
4. Recover `last_fully_implemented_task_id`, `last_fully_verified_task_id`, `in_progress_task_id`, the exact first unverified substep, the last verified code epoch, and active process/log identifiers.
5. Re-check the actual branch, HEAD, remotes, worktree, index, untracked files, uncommitted diffs, and mounted project identity.
6. Reconcile remote/local divergence without discarding changes. Re-open the actual source files and tests for the in-progress item. Resume at the first incomplete operation, not at the beginning of the whole task.
7. Run the smallest decisive verifier if process continuity, logs, or evidence freshness is uncertain.
8. Continue until the remaining **active** work reaches zero. Never create a new start timestamp or silently reset accumulated work.

Checkpoint often enough that a compaction can never cost an entire derivation, proof, implementation, or uncommitted patch. A checkpoint must make a different agent able to continue without asking the user what happened.

---

# 1. LIVE REPOSITORY SNAPSHOT — RECONFIRM AT LAUNCH

The following state was observed while preparing this prompt. It is a starting reference, not permission to ignore a newer branch state.

- Public repository: `https://github.com/rakovpublic/algebraphysicsflows`
- Branch: `ccdr-derivation-audit`
- Public HEAD: `dfa5083f10774e488159b1aa919a9a583e6865e8`
- Parent: `788492a7068c3acce73da4ad17f8e780d1afda90`
- Latest public commit date: `2026-12-30T22:08:00Z`
- Session 126 directory: `docs/audit/session126/`
- Session 126 final verified code epoch: `a5372adcb0cd28a0281c2f4189b1cd54728c4580`
- Latest recorded focused Maven gate: exit 0, 47 tests, zero failures/errors/skips, at that verified code epoch.
- Latest post-T15745 full clean `groupimp` run: **no terminal result**; at the last checkpoint there were zero completed class reports and zero observed tests. It is not a pass.
- An earlier clean full run at a different code epoch was incomplete (14 class reports / 67 observed tests, no terminal result). Do not transfer that result to the later source snapshot.
- `testjson`: Maven exit 0, Surefire reported “No tests to run.” This is not meaningful test coverage.
- CI and Lean were not run in S126. Report `CI_NOT_RUN` and `LEAN_NOT_RUN` unless actually executed in this run.
- Physical Standard Model status: `NOT_DERIVED`.

At launch, use the actual remote and local HEAD, not this frozen snapshot. Fetch and inspect the branch tip and compare it with the current worktree. Never reset or force-push to make the worktree look like the snapshot. Protect any newer user or agent work.

## 1.1 Session 126 is interrupted, not a completed 16-hour run

The authoritative S126 `RUN_STATE.json` records:

- Original launch: `2026-12-30T18:18:37Z`.
- Recorded deadline: `2026-12-31T10:18:37Z`.
- Checkpoint: `2026-12-30T20:20:36Z`.
- Elapsed wall time at checkpoint: 7,319 seconds.
- `requested_16h_completed: false`.
- `continuity_interrupted: true`.
- Last fully implemented and verified task: `T15745`.
- In-progress task: `T15746`, status `SOURCE_AUDIT_OPEN`.

Do not revive S126's expired clock or pretend the prior run reached 16 hours. Session 127 starts a new immutable clock at its actual launch. Preserve S126 as predecessor evidence.

## 1.2 Required S126 evidence to load before implementation

Read the full files, not just their summaries:

- `docs/audit/session126/MASTER_PROMPT_ORIGINAL.md`
- `docs/audit/session126/RUN_STATE.json`
- `docs/audit/session126/START_CONTEXT_MANIFEST.json`
- `docs/audit/session126/HANDOFF.md`
- `docs/audit/session126/TASK_LEDGER.json`
- `docs/audit/session126/TASK_QUEUE_RUN.json`
- `docs/audit/session126/DEPENDENCIES.json`
- `docs/audit/session126/DERIVATION.md`
- `docs/audit/session126/VERIFICATION.md`
- `docs/audit/session126/PRIORITY_DECISIONS.md`
- `docs/audit/session126/DECISIONS_APPLIED.md`
- `docs/audit/session126/CONTINUATION_T15742.md`
- `docs/audit/session126/CONTINUATION_T15744.md`
- `docs/audit/session126/CONTINUATION_T15745.md`
- all receipts referenced by those records.

Check each file's hash against the manifest or its committed blob. If a newer branch contains a superseding file, inspect the diff and explain the supersession before adopting it.

---

# 2. THE 4,096-ROW ORIGINAL TASK QUEUE IS THE PRIMARY OBLIGATION SOURCE

The original obligation ledger contains **4,096 individually addressable rows**, IDs `T11540` through `T15635`:

- Canonical source: `docs/audit/session120/SESSION120_TASK_LEDGER.json`
- Canonical SHA-256 recorded in S126: `e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`
- Canonical reference convention: RFC 6901 JSON pointers into that exact source file.
- Recovered row counts at S126: 3,901 `NOT_EXECUTED_NO_COMPLETION_CLAIM`; 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`; 3 `SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`.
- Separate inherited-reference index: 2,207 references; all 2,207 were reported `MATCHED`. These are not additional obligation rows and must not be counted as completed tasks.
- S126 reports zero new full original physical closures.

The S126 `TASK_QUEUE_RUN.json` explicitly marks the original 4,096-row queue `RECOVERED_STATIC_NOT_EXECUTABLE_BY_DEFAULT`. This means the rows are recovered obligation specifications, not proof that all rows are ready, independent, or safe to execute in numeric order. **Do not misrepresent them as a flat list of 4,096 immediately runnable coding tasks.** Equally, do not ignore them and replace the programme with an invented queue of convenient new tasks.

## 2.1 Mandatory queue recovery and row-by-row triage

At the beginning of Session 127:

1. Recompute the source ledger SHA-256 and verify all 4,096 rows resolve through the documented pointers.
2. Recover the row schema and each row's exact task text, scope, residual, proof links, possible decisions, and clause/acceptance contract. Preserve the verbatim source record or immutable pointer; do not paraphrase away its acceptance condition.
3. Reconcile each row with the 2,207 inherited references and the S122–S126 continuation ledgers. Historical ranges are associations, not automatic directed dependencies.
4. Build or update `docs/audit/session127/TASK_QUEUE_RUN.json` as a **live triage and execution queue**. For every original row, record at least: `original_task_id`, exact source pointer, source hash, source status, exact target/residual, linked proofs/evidence, verified prerequisites, current triage status, next concrete action, dependency reason, and closure evidence when closed.
5. Triage every original row into an explicit state. Suitable states include `READY`, `READY_AFTER_PREREQUISITE`, `BLOCKED_MISSING_SOURCE_EQUATION`, `BLOCKED_DEPENDENCY`, `PARTIAL_REQUIRES_RESIDUAL`, `DUPLICATE_OR_SUBSUMED_WITH_EXPLICIT_MAP`, `CONDITIONAL_PREMISE_SUPPLIED`, `FALSIFIED_SCOPED`, `NO_GO_SCOPED`, `UNDERDETERMINED`, `VERIFIED_SCOPED`, and `NOT_YET_TRIAGED`. Keep exact distinctions; do not force every row into a false binary.
6. Create concrete execution work packets from rows whose prerequisites are met. Each packet must cite the original row(s), state a falsifiable acceptance condition, and link the implementation, proof, tests, and independent receipt. Continuation IDs such as T15746 are separate work-tracking identifiers and never substitute for original obligation IDs.
7. Maintain a live priority frontier driven by actual dependencies, expected information gain, source evidence, and feasibility. Do not execute by numeric ID alone. Do not infer prerequisite edges from historical range membership.
8. When a row is blocked, search its exact source references and dependency chain, document the precise missing producer/equation, and proceed to other ready high-value rows. Return to the blocked row when new evidence changes readiness.
9. Reconcile the 4,096 row statuses after every relevant result. A continuation theorem, software test, or scoped comparison does not close an original row unless it satisfies that row's exact clause and proof contract.
10. Never silently delete, merge, mark skipped, or reinterpret an original row. A duplicate/subsumed claim requires an exact equivalence/reduction map and the original status must remain traceable.

## 2.2 Work continuously from the queue for the full 16 active hours

The queue is not a reporting appendix. It is the primary research obligation pool. Spend the required 16 hours executing eligible queue work: inspect source rows, prove, implement, test, close, or document rigorous blockers. Continue to the next ready item whenever one is blocked. There is no arbitrary cap of 50, 100, 170, 200, or any other number of tasks. The actual number of completed packets depends on proof and code evidence, not on a preset batch count.

Use the physical critical path to select work, but continue parallel mathematical and software obligations when they can genuinely unlock downstream results or remove verification bottlenecks. Do not spend the entire run repeatedly polishing one already-understood obstruction while other source-backed queue items remain ready.

---

# 3. SESSION 126 SCIENTIFIC AND IMPLEMENTATION FRONTIER

The following facts are established in the S126 package. Recheck the code and source at launch before extending them.

## 3.1 Continuations completed in S126

- **T15740 — finite saturation jets and first-hit law.** At the reduced scalar relation `χ = 4GS/A`, arbitrarily high but finite initial jets do not determine whether/when a first hit occurs. Exact smooth nonattainment and finite-attainment histories were constructed with the same finite initial jet. This is a scoped counterexample to inference from finite jet data alone, not a theorem that the full CCDR source cannot supply a native rate inequality. The current `FoldEventTheory.ccdrI3` carrier has declared extents and fixture saturation but no native time evolution, directional data, content transport, or spatial reset Jacobian.
- **T15741 — occupancy-density provenance.** The tracked source quote `Q99-3.7.2a` uses matter density plus the Weyl contribution in occupancy; legacy `source_U` renders entropy density. No source equation establishing matter/entropy identification was recovered. Unit trace gives an integrated density identity only under the stated normalization and measure assumptions. No physical window, measure, centre, or centre-parented occupancy tensor is thereby produced. AD-224's least-occupancy rule remains; do not replace it with a shortest-axis or entropy surrogate.
- **T15742 — window ambiguity.** In the declared window family, positive widths can be permuted while keeping common centre, mass, trace, unordered covariance spectrum, and enclosing cube fixed; the minimum coordinate changes. This is a theorem about the declared family, not proof that every window is source-admissible or that the full source has no selector. The source-faithful operation still produces no native occupancy tensor.
- **T15743 — exact sparse commutant optimization.** An observed dense rational rank bottleneck was replaced by reuse of an existing exact sparse solver. This is a software/build-gate optimization only, with no physical implication. Do not claim a full-suite speedup without a terminal measurement.
- **T15744 — quotient orientation versus physical leaf.** A quotient sign can be calculated conditionally from supplied orientation and a signed normal; the metric projector alone does not determine an equivariant quotient orientation. A tangent quotient is not a physical embedding or complete leaf. AD-92 retains local orientation; no global sign premise was adopted.
- **T15745 — declared field preservation on a constraint locus.** A supplied polynomial ideal witness can prove a field identity and its tangent restriction on a declared pre-constraint locus. The witness is a sufficient verifier for supplied coefficients, not a native field-transport producer or complete physical reset. The native event gate remains blocked.

All six items are scoped results. They do not close the original 4,096 rows by similarity, and none derives a physical Standard Model component.

## 3.2 Exact next task T15746

`docs/audit/session126/HANDOFF.md` names:

```bash
git grep -n -E 'SpatialTangentEmbedding|EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT|SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS' -- groupimp/src/main/java
```

Trace the **source-native spatial origin/embedding and actual pre/post constraint producer**, especially through:

- `SpatialTangentEmbedding`
- `Session124EventBridgeAudit`
- `TriggerCascadeAdmission`
- `NativeResetDifferential`
- `ResetStateCertificate`
- `ResetFieldTransferCertificate`
- `SourceMechanismCertificate`
- the actual event, state, constraint, address, and field parent objects.

Do not stop at a symbol search. Follow the full production path, registered operations, callers, typed graph inputs, certificate payloads, source quotations, and tests. Determine whether the source supplies one **common source parent** for origin/embedding, pre/post constraint evolution, addressed fields, orientation, and the leaf. Distinguish true object identity and source provenance from a matching state-key digest, same point, same region, equal dimensions, matching coordinates, a declared provenance string, a chart choice, or two independently supplied certificates.

Acceptance for T15746:

- exact source quotation/equation/decision and code path identified, including hashes and parent identity;
- a precise map of what the source producer actually constructs and which native fields it does or does not transport;
- if a source-native origin/embedding and joint constraint producer exists, derive its contract and implement it through the existing registered architecture with negative controls;
- if not found, record the exact missing equation/producer and a scoped status, without converting absence in the current code into a theorem of impossibility for CCDR;
- test actual-parent requirements, point-matched false positives, mismatched parent rejection, and field/constraint/orientation transport boundaries;
- independent exact verification where applicable;
- update the dependency graph and immediately select the next task with the greatest genuine chance of advancing the physical chain.

T15746 is currently marked `READY_FOR_SOURCE_AUDIT_NOT_NATIVE_IMPLEMENTATION`. Do not invent an operation or physical premise before locating the source law. If the source cut remains blocked, do not stop the run: pivot to independently ready queue rows and parallel derivation routes.

## 3.3 Current native critical path (must be actively attacked)

S126 `DEPENDENCIES.json` records the following blocked chain:

1. `balance_entropy_area`: missing source-derived measure, entropy/content evolution, flux/window, local time, forward-invariant domain, and first-hit premises.
2. `local_selection`: depends on the balance/source measure and lacks source-defined occupancy, normalization, window/centre, and exact admissibility.
3. `complete_reset_leaf`: lacks full addressed geometry, matter, Weyl, gauge, content, constraint, orientation, field transport, and physical spatial embedding.
4. `native_queue_event`: depends on the preceding native balance/selection/reset and lacks field/content transfer plus event policy.
5. `native_label_endpoints`: lacks state-to-labelled-spinor/source evaluation with matching native event parents.
6. `native_selected_jet_pairing_operator`: no native selection from label endpoints.
7. `physical_SM_components`: marked carrier/gauge group and charges, chirality/matter, families/history, Higgs/interactions, anomaly structure, Lorentz and continuum theory remain not derived.

Treat these as distinct producer gates. A positive result at one gate does not silently open the later gates. At the same time, discover alternate source-derived routes that genuinely bypass a blocked stage without smuggling its missing premise. Any bypass must preserve the source and demonstrate the commuting map/implication needed for the bypass.

## 3.4 Separate P7 gates

Keep these independent and unchanged unless an exact proof justifies a scoped update:

- Fixed P7 atlas: `UNREPAIRED 15:0 / DNT`.
- AD-150: original fixed-`(A,J)`, `n>0` bound preserved: `12n ≤ rank_C(L+R−LR) ≤ 24n < 32n`.
- AD-229: `UNPROVED`.
- Completed-S-only equipment elimination: `UNPROVED`.

Do not cure an atlas failure by silently selecting a new atlas, redefining a failed case, using target-shaped fixtures, or treating equipment as eliminated without the exact theorem. Keep the original failure record even if a separately labelled revised theory is investigated.

---

# 4. WIDE, CREATIVE, ADAPTIVE RESEARCH MANDATE

You have a wide mandate to find the shortest rigorous path to the structural/algebraic Standard Model derivation. Do not merely continue the previous local audit in a narrow fashion. Search the repository, historical decisions, all mathematical results, source equations, and alternative foundation paths. Be creative, but never trade derivation for a resemblance or a convenient assumption.

## 4.1 Search decisions, old proofs, and overlooked source mechanisms first

Search and reconcile:

- every prior `HANDOFF.md`, `RUN_STATE.json`, `DEPENDENCIES.json`, `PRIORITY_DECISIONS.md`, `DECISIONS_APPLIED.md`, `DERIVATION.md`, `VERIFICATION.md`, continuation file, and task ledger in S88–S126 and any later sessions discovered at launch;
- the original S120 4,096-row task ledger and source pointers;
- author decision JSON and the exact source quotation records (especially the S99 preregistration and S102 source pack);
- existing operation registries, hidden alternative constructors, typed graph paths, test fixtures, serializer contracts, proof checkers, and code paths not used by the current P7 implementation;
- previous no-go/underdetermined decisions and their exact hypotheses. Reuse settled work; do not repeat a rejected approach unless new evidence or a changed premise gives a specific reason.

Search for mathematical shortcuts that can replace long brute-force work with a theorem: exact representation-theoretic stabilizers, Jordan/Peirce decompositions, Spin/Clifford structure, division-algebra identities, invariant subspaces, centralizers/commutants, exact rank bounds, Grassmannian selection, cohomological obstructions, extension/restriction sequences, spectral/filtration theorems, index arguments, and finite classification results. Use only the result actually proved under the CCDR assumptions. Record the source/reference and prove the required hypotheses.

## 4.2 Adapt priorities as soon as evidence changes

At every significant result, recalculate:

- which native producer has become available or has been ruled out only in a scoped model;
- which queue rows became ready, blocked, redundant, or closable;
- whether P7 is still the best route;
- whether P1, P8, or P9 has a shorter source-supported path;
- which mathematical theorem or implementation bottleneck is now dominant;
- whether the remaining work should be split into parallel independent proof/implementation tracks.

Record each priority change in `PRIORITY_DECISIONS.md` with the evidence and rationale. Do not remain committed to a stale strategy because it was the previous session's focus. Conversely, do not switch routes merely because one route produced a scoped negative result; require an exact map or a distinct source-derived foundation.

## 4.3 Search all nine foundation paths without conflating them

Keep the path matrix current:

- P1: CDT–DA/O
- P2: CST–DA/O
- P3: CFS–DA/O
- P4: CDT–Two-Tier
- P5: CST–Two-Tier
- P6: CFS–Two-Tier (**frozen**)
- P7: CDT–EJP
- P8: CST–EJP
- P9: CFS–EJP

DA/O refers to the octonionic division-algebra / Dixon-related path. Two-Tier refers to `(C⊗H⊗O)⋊Z2`. Respect each path's own assumptions and construction. P7 has the strongest existing scoped work, but it is not privileged against new proof. P1/P8/P9 may only inherit a result through a proved map; do not silently copy a P7 theorem into a sibling foundation. P6 remains frozen unless an explicit author decision supersedes that status.

For each route, track the exact derived algebra, stabilizer, marked carrier, representation, quotient, physical identification, unresolved hypotheses, and known obstruction. Prefer a decisive theorem that closes multiple rows/routes, but do not manufacture universality from a shared dimension or notation.

---

# 5. SCIENTIFIC INVARIANTS AND AUTHOR-RESERVED DECISIONS

These constraints govern all implementation and interpretation.

## 5.1 CCDR hard core — preserve it

The central invariant is **local asynchronous evolution, one dimension at a time, with local saturation `χ_D^sat → 1`**. Preserve a sequential local cascade and its actual parent/state semantics. Do not replace this with:

- simultaneous global collapse;
- a universal external/global clock;
- oscillating crystallization, time crystals, or cyclic replacement dynamics;
- rank-one purity as the meaning of saturation;
- an unexplained rate or fitted transition law;
- a dimension/rank-matched reset selected because it yields the desired SM result.

Saturation is not rank-one purity (AD-1). The fold address in CCDR §3.7 is geometric completion only. “One line per star” remains correspondence unless the derivation proves the required map. Stream T remains `N_PRESCRIBED_ONLY`; do not leak rates or numerical values from Stream T into physical gates.

## 5.2 Decisions to re-read from source and preserve

Re-open the authoritative decision records at launch. The following status crosswalk is a warning against accidental promotion, not a replacement for the current JSON source:

- AD-85: strict algebra/Lorentz separation remains reserved; do not infer STRICT closure from SPLIT_ALL.
- AD-92: local orientation datum is retained; it is not a global physical orientation rule.
- AD-93: Q* cascade remains conditional (`F_UPDATE`, `D_FOLD`, `H_UNIQUE`, `CLIFFOLD`).
- AD-94: STRICT is governing; SPLIT_ALL is a separate comparison.
- AD-95: fold-reflection transport remains ruled out in its scoped result.
- AD-96: frame-free history carrier precedes an equivariant family index.
- AD-97: `NOT YET`; no new premise adopted.
- AD-150: preserve the fixed `(A,J)`, `n>0` inequality and its hypotheses.
- AD-224: retain least occupancy; do not replace it with shortest-axis geometry or assert matter density equals entropy density without an equation.
- AD-225–226: preserve the one-direction assertion and sequential cascade; do not claim native reset rank has been proved.
- AD-227: fixed-atlas reconciliation required; do not redefine a failure.
- AD-228: report both sibling alternatives; adopt neither by convenience.
- AD-229: no imported E8 induction.
- AD-230: no native update-law adoption.
- AD-231: no spectral-flag premise adoption.
- AD-232: no universal transporter.
- AD-233/234: controlled theory revision is allowed only with the original failure retained and no smuggled premises.
- AD-235: subgroup chain requires exact audit.
- AD-236: three-direction assertion is not a family theorem.
- AD-237: do not promote a metric/tensor without provenance.

Existing extension statuses: X1a and X3 provisional; X4 adopted; X11/X15/X19 scoped native resolutions; X23a tied to the author's definition with A1 separate. No new `D_FOLD`, `H_UNIQUE`, `P_K_N_DEG`, `ISO_CARRIER`, or S3 physical premise is adopted. Do not infer an author decision from a convenient implementation.

A change in a reserved premise is permitted only if the current author decision explicitly authorizes it or a new decision is requested and recorded by the author. Research conditional branches without promoting them to the governing theory.

---

# 6. REQUIRED IMPLEMENTATION ARCHITECTURE — NO PARALLEL ENGINE

All production work must follow the existing Algebra Physics Flow architecture:

`Algebra → concrete builder / registered operations → MathTool → typed flow / graph`.

Inspect the current code before assuming class names or package layout have not changed. The known relevant production surfaces include `CCDRFinitePathAlgebra`, registered `CCDRFinitePathSession*Operations`, `CCDRSession120Operations.Structural`, `Session107TypedGraph` and later typed graphs, the existing runtime registration/catalogue, and the source-specific paths named in S126. Preserve the existing flow and extend it where appropriate.

Mandatory constraints:

1. A new mathematical capability must have a concrete algebra operation and actual builder/producer, correct registered operation metadata, MathTool exposure, typed-flow path, serialization behavior, and tests. A helper class not reachable through the production path does not count as implemented.
2. Do not create a parallel engine, duplicate wrapper, shadow registry, separate scenario framework, disconnected proof executor, or docs-only pseudo-implementation.
3. Do not hardcode the expected Standard Model gauge group, charge/hypercharge assignments, multiplicities, number of families, Higgs doublet, six sector types, or target dimensions into production inputs, fixtures used as evidence, or selection logic.
4. Treat all user- or source-provided values as inputs with explicit provenance. Separate `NATIVE`, `DERIVED`, `DECLARED`, `TRIVIAL_WITNESS`, `PREMISE_SUPPLIED`, and interpretation/provenance labels accurately.
5. Preserve object identity / parent binding. A digest, equal coordinates, equal region name, same dimensions, or caller-supplied provenance string is not an actual common source parent.
6. Preserve old operation IDs and persisted payloads unless a migration is proven necessary, versioned, tested, and compatible. Do not change historical receipts to make new code appear to have been present earlier.
7. Update operation catalogue, runtime registration manifest, scenario matrix, typed-graph wiring, tests, and docs together. A test that calls a private helper directly is not sufficient.
8. Use existing exact arithmetic and sparse operations where correct. Optimize verified hotspots rather than replacing exact algebra with floats.
9. Keep comparators and synthetic fixtures explicitly marked. A comparator may test an algebraic contract; it must not be promoted to a native source producer.
10. Any theory revision must preserve the original derivation failure/obstruction, create a clearly separate branch/label, identify changed assumptions, and compare predictions/outputs.

## 6.1 Build and verification rules

- Maven is the authoritative Java build/test system. Do not use manual `javac` as a substitute.
- Check or restore the repository's declared toolchain. S126 last recorded Temurin `17.0.21.1+2`, Maven `3.9.11`, bytecode target `1.8`; verify rather than blindly assuming it.
- Use `tools/java-env.sh` when available and project-supported. Keep build artifacts outside the tracked source tree if the project conventions require it.
- Run the smallest affected focused tests first, plus independent exact verifiers and registration/serialization checks. Then run a clean full `groupimp` gate when practical. Capture process exit code and terminal result; a process that has emitted tests but has not exited is incomplete.
- Do not stop a valid long Maven gate merely because it is slow. Diagnose real stalls with supported JVM tools, preserve logs, and optimize only when justified.
- Python scripts are independent mathematical verifiers, not production implementations. They must reconstruct the theorem/evidence without reading Java success flags. Use exact rationals/symbolic checks where possible and add corruption controls.
- Lean is a certificate checker only (AD-55); it is not a replacement proof-development engine or substitute for Maven.
- If a tool run is not performed, record `NOT_RUN`. If the platform prevented it, record `NOT_RUN_RESOURCE_LIMIT` or the exact blocker. If CI is not available/run, record `CI_NOT_RUN`. Never write `PASS` when the process did not terminate successfully.
- Preserve the distinction among focused Maven, full clean Maven, testjson, independent Python verification, CI, and Lean.

---

# 7. EXECUTION STRATEGY — REPEATING RESEARCH / IMPLEMENTATION CYCLE

Spend the 16 active hours on actual work. Planning is limited to the minimum required to choose the next step. Continue the loop below until the active-work counter reaches 57,600 seconds.

## 7.1 Launch and protect the workspace

1. Verify repository root, branch, remote URL, live HEAD, git status, staged/untracked changes, and whether another process is writing to the tree.
2. Preserve the user's uncommitted work. Never use `git reset --hard`, blind checkout, force push, or broad clean commands.
3. Fetch current branch state. Compare it with the S126 public head and local base. Reconcile changes carefully; do not overwrite a newer implementation with an older copy.
4. Load S126 state and the 4,096-row original ledger. Verify source hashes.
5. Save this prompt byte-for-byte as `docs/audit/session127/MASTER_PROMPT_ORIGINAL.md`; compute SHA-256. Save the exact launch mandate and manifest. Record the immutable clock before substantial work.
6. Verify the Java/Maven toolchain and project build commands.
7. Build the Session 127 continuation ledger with T15746 at its head, but keep original obligation rows as the canonical obligation pool.

## 7.2 For each selected task packet

1. Resolve its exact source row(s), RFC 6901 pointer(s), hashes, proof/quotation links, and clause contract.
2. Read the full source material and inspect its actual producers, not just the handoff's summary.
3. Write a concise acceptance condition before implementing: exact theorem or code producer, hypotheses, parent identity, expected invariants, negative controls, and downstream gate affected.
4. Search for an existing registered operation or theorem that already implements part of the result. Extend it; do not duplicate it.
5. Search for shorter exact mathematical approaches and source-backed shortcuts. Compare each shortcut's hypotheses with the source and author decisions.
6. Implement production changes through the required architecture. Keep the unit small enough to test and review.
7. Add positive tests, negative/corruption controls, parent-identity controls, boundary/degenerate cases, and serialization/registration checks as appropriate.
8. Add an independent exact verifier/receipt if the claim is mathematical. Verify the verifier from raw inputs and do not read Java flags as evidence.
9. Run focused Maven tests and exact checks. Capture command, source epoch, output path, exit code, counts, failures, errors, and skips.
10. Review for target-shaped assumptions, hidden declarations, fake native provenance, rank/dimension matching, accidental premise adoption, and weakened historical assertions.
11. Update `DERIVATION.md`, `DEPENDENCIES.json`, `TASK_LEDGER.json`, `TASK_QUEUE_RUN.json`, `VERIFICATION.md`, `RUN_STATE.json`, and `HANDOFF.md` as appropriate.
12. Update route statuses and the priority rationale based on the result.
13. Commit a coherent verified unit. Push to the same branch when possible; no force-push. Record the exact remote confirmation or failure.
14. Select the next highest-value ready packet and continue immediately.

## 7.3 Do not stop at a blocked task

A blocked task is an informative result, not a stop signal. When a task cannot close:

- determine whether it is blocked by missing source equations, missing producer implementation, a real mathematical obstruction, a declared-premise gap, or an execution/resource limit;
- prove the strongest scoped result possible;
- preserve the original target and failure status;
- investigate independent tasks and alternative paths;
- return to the blocked task only when new evidence changes readiness.

Do not manufacture an impossible theorem from “the code currently does not implement it.” Absence in a source packet is evidence about that packet and its tracked scope; it is not automatically a global no-go for CCDR.

---

# 8. HIGH-PRIORITY MATHEMATICAL AND PHYSICAL TARGETS

Work across these targets in parallel when dependencies permit. The first few may form a native chain, but do not ignore independent algebraic derivations.

## 8.1 Native local dynamics and balance

Recover or derive from source:

- the physical local state and its native time/evolution parameter;
- the content/entropy measure and its evolution law;
- area/volume and flux terms, source/sink terms, and units;
- the local saturation variable and its monotonicity/first-hit conditions;
- the forward-invariant admissible domain and regularity hypotheses;
- the local event/queue policy and whether the first hit is finite and unique.

Do not infer a trajectory, rate, or first hit from finite jets alone. A sufficient theorem may use a source-derived differential inequality, compactness, a Lyapunov function, or another exact argument, but every premise must be identified in source and tested. Do not equate energy balance with entropy/content balance without the missing source equation.

## 8.2 Occupancy and least-direction selection

Trace the exact source definition of occupancy, matter density, Weyl term, measure, window, centre, normalization, trace convention, and admissible zero-moment cases. Resolve the `ρ_matter` versus legacy `ρ_entropy` discrepancy from source rather than choosing whichever aligns with existing code.

Determine whether the source defines the physical window and frame on the same event parent. Prove existence/uniqueness or prove only the correct scoped ambiguity. Keep the least-occupancy rule; do not replace it with an attractive geometric heuristic. Do not accept a declared window as a native window.

## 8.3 Complete reset, leaf, and embedding

Trace the entire reset map on one common source parent. It must account for all required addressed fields and their pre/post constraints, including geometry, matter, Weyl, gauge, content, orientation, and carrier/label data. The local quotient/tangent projector is not a complete physical embedding. Determine the origin, signed normal, physical spatial leaf, transport of constraints and field addresses, and regularity/uniqueness of the reset from the source equations.

A field-identity witness on a declared affine/polynomial locus is not a producer of that locus. A metric kernel is not an orientation source. A declared orientation string is not an orientation law. A pointwise equality does not imply transport on the admissible locus. Keep those distinctions explicit.

## 8.4 Native queue event and labelled endpoints

Show how a source state triggers a local event and how that exact event creates the next state. Then show how it creates labelled source/spinor endpoints on the same parents. No endpoint can be marked native by matching region IDs or state digests if the event producer does not own those endpoints.

## 8.5 Selected jet, pairing, and operator

Derive the selected jet/pairing/operator from native event and labelled endpoints. Do not choose a pairing because it yields a familiar representation. Keep the original fixed-`(A,J)` bound and exact hypotheses. Search for a natural construction from the existing algebra/Spin/Jordan carrier, but prove that it is selected by the source rather than merely compatible.

## 8.6 Structural Standard Model components

For each route independently, derive or classify:

- the marked physical carrier and its automorphism/stabilizer group;
- the compact gauge group and global form/quotient, not just the Lie algebra;
- hypercharge and all charge normalizations from source data;
- chiral matter representations and particle/antiparticle structure;
- family multiplicity and why it is selected;
- Higgs representation and interaction/Yukawa structure;
- neutrino sector, if implied;
- local and global anomaly cancellation on the actual spectrum;
- Lorentz/spacetime signature and continuum/local-gauging limit;
- derived predictions and independent falsifiability targets.

A finite algebraic isomorphism, a stabilizer of an unmarked object, a representation that resembles an SM one, or anomaly cancellation on a selected spectrum is not enough to establish the physical identification. Every item must name its native parent, exact theorem, required assumptions, and status.

---

# 9. STRATEGIC SHORTCUTS TO INVESTIGATE (NOT TO ASSUME)

Actively test these categories where relevant. They are candidate routes, not adopted premises.

1. **Source equation triangulation:** compare the same object across the synthesis, source quotations, author-decision files, preregistrations, implementation, tests, and older sessions. A missing implementation may already have a source equation elsewhere; a remembered equation may only be a proposed bridge.
2. **Producer reuse:** search all registered operations for an existing parent-bound producer that can be extended by a small certificate or composition law, instead of writing a new mechanism.
3. **Composition shortcut:** determine whether already-derived local certificates compose functorially on the same parent and whether a single source invariant forces several gates at once. Prove composition and identity; do not infer it from matching types.
4. **Exact rank/centralizer reduction:** exploit existing sparse rational solvers, block decompositions, invariant subspaces, commutants, and representation-theoretic classification to avoid dense brute force. Benchmark only with completed measurements.
5. **Jordan/Peirce/Spin route:** examine whether a canonical idempotent, Peirce decomposition, spin factor, or Clifford module derives the required marked carrier and selection without hardcoded target dimensions. Prove canonicality under the source automorphism group.
6. **Extension and quotient route:** use exact sequences, stabilizer quotients, and obstruction groups to identify the minimal missing datum. Keep local tangent, quotient, embedding, and physical leaf as distinct objects.
7. **Cohomological/topological route:** test orientation, family-history, anomaly, and global quotient questions using appropriate cohomology/index tools, but never promote a chosen frame or sign to a natural source datum.
8. **No-go as a shortcut:** a small exact counterexample can efficiently eliminate an invalid inference. State the class of models and assumptions for which it applies and immediately test alternate source-supported premises.
9. **Cross-path maps:** if a sibling path appears simpler, derive the map from its source assumptions to the target path. A common dimension, notation, or algebra factor is not a map.
10. **Minimal missing-premise analysis:** when a physical gate is blocked, find the weakest source equation that would unlock it, check if it is already present, and state whether the remaining theorem is purely mathematical once that equation is supplied. Do not adopt the missing premise.

For each shortcut record: source, exact hypotheses, what it replaces, proof/test, counterexample controls, downstream tasks affected, and whether it is adopted as a derivation method or rejected. Avoid re-running prior failed campaigns without a changed theorem or concrete new evidence.

---

# 10. RUN ARTIFACTS, STATE, AND PROVENANCE

Create and maintain the following under `docs/audit/session127/` (or follow a newer repository convention discovered at launch):

- `MASTER_PROMPT_ORIGINAL.md` — immutable byte-for-byte copy of this prompt.
- `USER_MANDATE.md` — exact user mandate relevant to this session.
- `START_CONTEXT_MANIFEST.json` — prompt and source hashes, starting branch/HEAD/tree, toolchain, relevant decision and source hashes.
- `RUN_STATE.json` — immutable start time, active-time counter, outage time, last task IDs, worktree/commit state, current blockers, test state, physical SM status.
- `RUN_CHECKPOINT.md` — human-readable continuation snapshot.
- `HANDOFF.md` — first line gives exact next task and exact first command/action.
- `TASK_QUEUE_RUN.json` — full 4,096-row original obligation triage/execution state plus the continuation frontier, with source hashes and pointers.
- `TASK_LEDGER.json` — continuation task ledger with exact statuses and evidence.
- `DEPENDENCIES.json` — native and physical dependency graph, actual parent identities, and gate statuses.
- `PRIORITY_DECISIONS.md` — strategy changes and rationale.
- `DECISIONS_APPLIED.md` — decision crosswalk and no-premise-adoption statement.
- `DERIVATION.md` — complete mathematical derivations and exact scopes.
- `VERIFICATION.md` — Maven/Python/CI/Lean results, commands, epochs, logs, limitations.
- `evidence/` — raw receipts, source digests, verifier outputs, counterexample controls, and hashes.
- `logs/` — full build/test/diagnostic logs, preferably outside tracked build output when large.

Every implemented continuation must record:

- task ID and original task row(s);
- exact source/author decision and hash;
- input and parent identities;
- theorem/contract and hypotheses;
- production classes, operation IDs, graph node(s), tests, verifiers;
- source/code epoch and commit;
- exact test command and terminal result;
- independent receipt path and hash;
- downstream gates opened or not opened;
- remaining residual and next task.

Do not mutate historical session reports to make them match later outcomes. Add a new continuation or correction with a dated explanation.

---

# 11. GIT, COMMIT, AND DELIVERY HYGIENE

- Work only on `ccdr-derivation-audit` unless the repository now contains an explicit newer authorized branch policy.
- Fetch before committing and before pushing. Reconcile upstream progress without overwriting local user work.
- Commit coherent completed units; do not bundle unrelated edits merely to create one large commit.
- No force-push. Do not rewrite public history. Never delete `.gitattributes` or change file modes accidentally. Check `git diff --check`, tracked files, and public-upload hygiene before pushing.
- Keep transient logs, build outputs, local environment files, and secrets out of commits. Do not publish credentials, personal data, or private environment information.
- Push after each safe coherent milestone when permitted, then verify the remote branch contains the commit. A local commit is not a pushed commit.
- If push fails due to credentials/network, preserve the local commit, record exact stderr and next safe push command, and continue working; push failure is not a reason to end the 16-hour run.
- Preserve the complete local ZIP/outputs bundle if the environment requires handoff packaging. Verify the archive opens and contains the source, task ledger, proof, evidence, tests, and checkpoint. Do not include build caches or secrets.

---

# 12. FINAL 16-HOUR COMPLETION RULE AND REPORT

Stop creating new work only after `active_work_seconds_completed >= 57600`. In the final minutes, stop starting work packets that cannot be safely checkpointed, but continue verifying, reconciling, and documenting the current unit until the required active work is complete. Do not use the final-report phase to claim unimplemented work.

The final report must separately state:

1. Actual UTC and local launch time, actual finish time, active seconds completed, wall-clock duration, mount outage duration, context recoveries, and whether all 57,600 active seconds were completed.
2. Starting and final branch/HEAD, commits, push confirmation or exact blocker, and final worktree status.
3. Original queue integrity: exact ledger SHA, 4,096 row count and ID range, triage totals, remaining untriaged rows, source status counts, 2,207 inherited references, any verified crosswalk updates, and exact number of original obligations genuinely closed.
4. Continuation tasks completed, partial, blocked, and next exact task, with source/code epochs and evidence.
5. What happened to T15746: source-native origin/embedding findings, common parent proof or missing producer, tests and independent receipt.
6. Each native chain gate separately: balance/entropy/area; occupancy/window/selection; complete reset/leaf; native queue event; labelled endpoints; selected jet/pairing/operator.
7. Every one of P1–P9 with independent route statuses, explicit map evidence, and no false transfer. P6 frozen unless author status changed.
8. P7's four separate gates: fixed atlas; AD-150; AD-229; completed-S-only elimination.
9. Each physical SM component separately: marked carrier/gauge group/global quotient, charges/hypercharge, chiral matter, family count, Higgs/interactions, neutrino sector, anomaly cancellation, Lorentz/continuum, and predictions. Label each `DERIVED`, `CONDITIONAL`, `DECLARED`, `UNDERDETERMINED`, `NO_GO_SCOPED`, `BLOCKED_DEPENDENCY`, `NOT_ATTEMPTED`, or `NOT_DERIVED` as justified.
10. Focused Maven and full clean Maven results separately, including all terminal statuses; independent Python checks; testjson; CI; Lean. Never merge counts from separate epochs.
11. Shortcuts and alternate routes discovered/tested/rejected/adopted, why, and the downstream priority changes caused by them.
12. Remaining blockers, weakest missing source equations, exact resume command, next task, and file hashes.

**Scientific release rule:** the current status begins `NOT_DERIVED`. Change it only if the full native source chain and all required Standard Model structural/physical identifications have been derived and independently checked. Do not claim complete Standard Model derivation from a finite algebraic comparator, a typed graph node, a selected fixture, or a collection of disconnected scoped theorems.

---

# 13. IMMEDIATE START INSTRUCTIONS

Execute now; do not answer with a plan.

1. Inspect the actual live branch and repository. Reconfirm or supersede the public HEAD snapshot `dfa5083f10774e488159b1aa919a9a583e6865e8`.
2. Load the full S126 master prompt, state, task queue, task ledger, dependencies, decisions, derivation, verification, and receipts. Verify hashes.
3. Recover the canonical 4,096 original obligation rows and 2,207 inherited references. Build the Session 127 live queue state without modifying the canonical source ledger.
4. Save this prompt byte-for-byte in `docs/audit/session127/MASTER_PROMPT_ORIGINAL.md`, calculate its hash, record the actual launch clock, and initialize the 57,600-second active-work counter.
5. Verify the build environment, current worktree safety, and any process/mount supervisor needed for uninterrupted execution.
6. Start with the exact T15746 source trace unless a newer authoritative handoff or newly discovered ready task has a demonstrably higher expected value. Record why any reprioritization is better.
7. Continue through the original obligation queue and the native/physical critical path. Implement, test, independently verify, update priorities, commit, and proceed to the next ready task.
8. On every context compaction, reload this entire immutable prompt, the original run clock, the live queue, and the exact last implemented/verified task. Continue the same run.
9. On every mount failure, wait and retry indefinitely with persistent recovery, preserve task state, and resume until 16 full active hours have been accumulated. Do not treat the outage as task completion and do not voluntarily terminate.

**Mandatory outcome:** execute 16 full hours of active, queue-driven implementation and mathematical research. No early stop. No reset on compaction. No abandonment on mount failure. No invented scientific completion. Continue until the 57,600-second active-work requirement is actually satisfied, then leave the repository and the next run fully resumable.
