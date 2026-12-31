# SESSION 127 — 16-HOUR AUTONOMOUS NATIVE-MECHANISM BREAKTHROUGH AND STRUCTURAL STANDARD MODEL DERIVATION RUN

**Repository:** `rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Latest public branch HEAD observed while preparing this prompt:** `788492a7068c3acce73da4ad17f8e780d1afda90` (2026-12-30 18:12:03 UTC; commit message `upd`; parent `20a825d34bba0eeab2c820c366f29a7a0ec689dd`).  
**Latest published implementation/research package:** Session 125 (`docs/audit/session125/`).  
**Last fully implemented Session 125 task:** `T15739`.  
**Next exact continuation task:** `T15740`.  
**Required execution duration:** at least 16 hours of active implementation/research time, and at least 16 hours of wall-clock elapsed time, from the actual launch of this Session 127 run. Any mount/tool outage extends the wall-clock run until the full active-work requirement is met.  
**Central objective:** discover, implement and verify a native CCDR transition mechanism that closes the source-state → local event/reset → labelled spinor/source → selected jet/pairing/operator chain, and use it to complete as much of the structural/algebraic Standard Model derivation as the evidence permits. This is an implementation/research assignment, not a request for another plan.

---

# 0. NON-NEGOTIABLE EXECUTION ORDER — 16 ACTIVE HOURS, MOUNT-RESILIENT, NO VOLUNTARY STOP

You are required to execute this assignment for **at least 16 hours of cumulative active implementation/research work**. This is a mandatory, non-negotiable user constraint. It is not an estimate, a target to approach, an optional upper bound, or a task-count suggestion. Start measuring only when this Session 127 assignment is actually launched. Do not backdate the start time to prompt preparation.

## 0.1 Two-clock execution contract

At launch, initialize and persist all of the following exactly once:

- `run_started_at_utc` — immutable UTC launch time;
- `run_deadline_at_utc` — launch time + 16 hours (minimum wall-clock boundary);
- `active_work_required_seconds = 57600`;
- `active_work_completed_seconds = 0`;
- `wall_clock_elapsed_seconds`;
- `resource_wait_seconds` and a timestamped `resource_wait_log`;
- a monotonic clock reference, where supported.

The run may be declared complete **only when both** (a) wall-clock elapsed time is at least 16 hours and (b) cumulative active implementation/research time is at least 57,600 seconds. If a mount failure or any other resource outage prevents work for 20 minutes, wait/retry for those 20 minutes and then continue until the 16 hours of actual active work have also been accumulated. Therefore, resource outages can make the wall-clock run longer than 16 hours. **They can never shorten the required active-work duration.** Do not count sleeping/waiting as implementation time. Do count source investigation, mathematical derivation, coding, debugging, tests, independent verification, review, queue reconciliation, and writing substantive evidence/decisions as active work. Do not count idle polling or empty status messages as active work.

Maintain a live counter and checkpoint it at least every 60 seconds. Prefer monotonic time for intervals and UTC wall-clock for auditable timestamps. If the runtime does not expose a monotonic clock, use the best supported process/runtime clock and document the limitation; never fabricate precision.

## 0.2 A failed mount is a WAIT state, never a STOP condition

**A failed repository/workspace/volume mount is not a reason to stop, terminate the assignment, declare failure, return a final answer, or abandon the 16-hour requirement. It is a resource-wait condition. Wait until the mount is available again, then resume the exact task.** This rule is mandatory.

Implement the following persistent recovery loop:

```text
while active_work_completed_seconds < 57600 OR wall_clock_elapsed_seconds < 57600:
    inspect persisted RUN_STATE and immutable launch time/deadline
    test repository/workspace mount and required source availability
    if mount is healthy:
        verify repo path, branch, HEAD, worktree, and last checkpoint
        resume first unverified substep of in-progress task
        perform active implementation/research and increment active-work counter
        checkpoint at least every 10 minutes and after every completed task
    else:
        write WAITING_FOR_MOUNT checkpoint with exact error, path, time, and task position
        do all genuinely independent work that does not require the missing mount
        keep the run/session/supervisor alive
        retry the documented mount readiness check with bounded exponential backoff:
            15s, 30s, 60s, 120s, then 300s maximum interval; repeat indefinitely
        use only the environment's approved mount/reconnect mechanism
        do not set a maximum retry count and do not convert repeated failures into STOP
        when mount returns, revalidate branch/HEAD/worktree and resume; do not reset or reclone over user data
```

The loop above is a control contract, not a request to print pseudocode and stop. Implement it using the actual supported runtime/process/orchestration facilities. If the environment supports a persistent process, supervisor, task runner, automation, or terminal session, use it so mount checks and retries survive context compaction. If the environment can reconnect a mounted workspace, invoke the documented reconnect operation; do not invent an unavailable API. A retry must not run destructive remount, reset, clone, clean, or overwrite operations against a potentially live worktree.

While the mount is unavailable, continue any independent mathematical work, literature/decision research, analysis of already materialized immutable files, task-priority preparation, and recovery diagnostics that genuinely do not require the missing source tree. Clearly distinguish those activities from source-tree implementation. If no useful independent work is possible, remain in the resource-wait loop and retry; do not claim the wait itself as active work.

After every successful remount, verify the exact working directory, repository identity, branch, HEAD, tracked/untracked modifications, and checkpoint hashes before resuming. If the mount returns with a changed source epoch, inspect the diff and reconcile; never overwrite, discard, or silently reset changes.

A mount failure does not authorize changing the research task, shrinking the queue, or replacing actual implementation with a speculative write-up. A persistent outage may delay progress, but the run remains open and must resume when the source becomes accessible.

## 0.3 No voluntary early stop, including the five-hour boundary

1. Do not voluntarily stop after 4, 5, 6, 8, 12, or 15 hours; do not stop after one task batch, milestone, theorem, build, context window, handoff, or report. The user has observed five-hour runs in this environment. **There is no five-hour cap.**
2. Continue active work until the 16-hour active-work counter is met and the 16-hour wall-clock minimum is met. The active-work target may require running longer than 16 elapsed hours after any mount outage or other idle gap.
3. A normal context compaction is not completion and does not reset either clock. Reload the complete immutable master prompt and the precise last implemented task using §9, then resume.
4. If the model context ends while the persistent process survives, the same process must reload and continue. If the platform terminates the process, persist a checkpoint first where possible and resume through the available durable orchestration/continuation mechanism with the same original clocks. Never reset the 16-hour counters on restart.
5. Keep at least 90% of available non-outage active time devoted to task execution, proof, implementation, tests, debugging, or evidence. Do not pad the run with idle polling or progress narration.
6. Do not ask the user to choose ordinary technical approaches. Make defensible decisions autonomously and record them. Preserve genuinely author-reserved physical premises as conditional.
7. A blocked scientific task is not a reason to stop. Record its blocker, then investigate the producer, search an alternate native path, close ready dependencies, or derive a scoped obstruction. Continue to the next ready item.
8. The only normal completion condition is satisfaction of both clocks, followed by final verification and checkpoint. If the environment makes a genuine external termination unavoidable, report it truthfully and resume the same run when execution is again possible; do not represent a terminated short run as 16 hours.

**This assignment is not “up to 16 hours.” It is a minimum of 16 active work hours. A failed mount means WAIT → RETRY → VERIFY → RESUME, and the active-work clock remains incomplete until the full 57,600 seconds of implementation/research have actually been accumulated.**
---

# 1. LIVE REPOSITORY STATE — VERIFIED PREPARATION SNAPSHOT

The following was checked against the live public branch during prompt preparation. Reconfirm at runtime; do not blindly trust this snapshot if the branch has advanced.

- Repository: `https://github.com/rakovpublic/algebraphysicsflows`
- Branch: `ccdr-derivation-audit`
- Latest observed public HEAD: `788492a7068c3acce73da4ad17f8e780d1afda90`
- Latest observed parent: `20a825d34bba0eeab2c820c366f29a7a0ec689dd`
- Latest observed commit time: `2026-12-30T18:12:03Z` (2026-12-30 20:12:03 Europe/Kyiv)
- The branch was reported as unprotected; the linked repository permissions included push. Reconfirm actual permissions and remote state before pushing. Never force-push or rewrite history.

The latest public commit publishes Session 125 and contains 41 changed files relative to its parent, including:

- `docs/audit/session125/MASTER_PROMPT_ORIGINAL.md`
- `docs/audit/session125/RUN_STATE.json`
- `docs/audit/session125/TASK_QUEUE_RUN.json`
- `docs/audit/session125/DEPENDENCIES.json`
- `docs/audit/session125/HANDOFF.md`
- `docs/audit/session125/DERIVATION.md`
- `docs/audit/session125/VERIFICATION.md`
- `docs/audit/session125/C5_TEST_MATRIX.md`
- `groupimp/src/main/java/mathematics/jordan/Session125ConstrainedJetSquare.java`
- `groupimp/src/test/java/mathematics/jordan/Session125ConstrainedJetSquareTest.java`
- modifications to `CCDRSession120Operations`, `Session107TypedGraph`, and related regression tests.

The latest commit message is only `upd`; inspect the actual commit and diff, not its message. The branch's latest published state supersedes the old S124-only snapshot and the earlier S125 prompt's stale starting assumptions.

## 1.1 Session 125 — what is complete and what is not

Read these files first:

- `docs/audit/session125/MASTER_PROMPT_ORIGINAL.md`
- `docs/audit/session125/RUN_STATE.json`
- `docs/audit/session125/RUN_CHECKPOINT.md`
- `docs/audit/session125/HANDOFF.md`
- `docs/audit/session125/TASK_QUEUE_RUN.json`
- `docs/audit/session125/DEPENDENCIES.json`
- `docs/audit/session125/DERIVATION.md`
- `docs/audit/session125/VERIFICATION.md`
- `docs/audit/session125/PRIORITY_DECISIONS.md`
- `docs/audit/session125/DECISIONS_APPLIED.md`
- `docs/audit/session125/C5_TEST_MATRIX.md`
- all relevant files in `docs/audit/session125/evidence/`.

Session 125's prior run metadata states:

- Original Session 125 start: `2026-12-30T16:46:29Z`.
- Its checkpoint: `2026-12-30T17:17:41Z`, only 31 minutes 12 seconds after that launch.
- Session 125 explicitly records `requested_16h_completed: false`.
- Its immutable original prompt SHA-256: `530197f00e7b97d99f6e387e8ba22227a337f42a553ba67ecc159b4e92eed081`.
- Session 125 implemented T15738 and T15739 at local tested code epoch `ef1baac174d52cf1afd6dfad29bf8c72352073e8`; the published branch's code must be revalidated against the current checked-out HEAD before treating that test epoch as identical to the current source epoch.

Do not continue the old Session 125 clock as the Session 127 clock. Session 127 is a fresh 16-hour assignment with its own fixed launch time and deadline. Session 125's actual work and evidence are preserved as prior history.

### T15738 — already implemented, scoped, verified

Production class:

`groupimp/src/main/java/mathematics/jordan/Session125ConstrainedJetSquare.java`

Test:

`groupimp/src/test/java/mathematics/jordan/Session125ConstrainedJetSquareTest.java`

Registered through:

- `CCDRSession120Operations.Structural`;
- MathTool / existing concrete operation registration;
- `Session107TypedGraph` as `constrained-jet-square-s125`.

Its scoped result is an exact tangent restriction for a verified **declared affine reset certificate**. For pre/post affine constraints and an actually verified affine generator identity, it constructs the tangent map `J_t = J|ker(A⁻): ker(A⁻) → ker(A⁺)`, exact kernel/image/cokernel data, and the obstruction to lifting a supplied coarse derivative through a source-label restriction. The square requires identical event/reset/chart parents. It does not derive a physical event, physical reset, source-to-spinor endpoint marking, physical derivative, update law, or kinetic operator.

Session 125 reports the focused post-repair Maven regression as **69 tests, 0 failures, 0 errors, 0 skipped** and 25/25 exact committed independent receipts reproduced byte-for-byte. Its independent tangent-minors verifier reports seven exact case vectors, 105 deletion-rank comparisons, and three corruption/discrimination controls.

**Do not redo T15738 as if it were unimplemented.** Review it for correctness and use its theorem where appropriate. Continue only if a current-source regression, a new counterexample, or a dependent native construction requires a targeted extension.

### T15739 — already implemented, scoped, verified

T15739 recovered S124c5 receipt replay and the integrated Java regression. `C5_TEST_MATRIX.md` is the authoritative concise map of what the integrated Java test asserts and what remains untested.

Do not claim exhaustive C5 branch coverage. Material residual gaps include positive exact representative branches not newly isolated in Java; full Java execution of all six-term sequence cases; broad wrong-direction and false-provenance mutations across all C5 operations; and no line/branch or mutation percentage. The integrated test is one large test method, not a test per assertion.

### Current full-build boundary

Session 125 records:

- focused post-repair Maven: 69/69 tests, no failures/errors/skips;
- independent exact receipts: 25/25 matched byte-for-byte;
- testjson: Maven exit 0 but **“No tests to run”**;
- clean full `groupimp`: **no terminal result**. At checkpoint it had 35 class reports and 178 tests with zero observed failures/errors/skips, but it was still running. This is not a full-suite pass;
- CI and Lean: `CI_NOT_RUN` / not run.

The new Session 127 run must re-establish the actual current HEAD's test epoch, rerun a clean full module gate with resource-aware settings, and maintain separate focused/full/testjson evidence. Do not silently promote the 178 partial tests into a completed suite.

---

# 2. THE ORIGINAL 4,096-ITEM OBLIGATION QUEUE — EXACT INTERPRETATION

Session 125 recovered the authoritative item-level allocation. Preserve this distinction exactly:

1. The original allocation contains **4,096 individually materialized original obligation rows**, source `docs/audit/session120/SESSION120_TASK_LEDGER.json`, SHA-256 `e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`, pointer `/initial_obligations`, IDs `T11540` through `T15635`.
2. Its mutually exclusive source status counts are:
   - 3,901 `NOT_EXECUTED_NO_COMPLETION_CLAIM`;
   - 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`;
   - 3 `SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`.
   These sum to 4,096. No new original full physical closure was credited by Session 125.
3. The separate **2,207 inherited source references** are not another 2,207 task rows and are not an additive count. They were resolved against the exact three inherited source hashes and their JSON pointers; `MATCHED=2207`.
4. Session 125 indexed 99 historical continuation records across S122–S124, from `T15639` through `T15737`. These are not the same as the 4,096 original obligation rows.
5. Session 125 completed `T15738` and `T15739` in scoped form. The new continuation frontier begins at **`T15740`**.
6. `original_item_level_queue.status` is `RECOVERED_STATIC_NOT_EXECUTABLE_BY_DEFAULT`. The 4,096 source rows are real and individually recoverable, but the status distribution and historical dependency-range references do not make all 4,096 items a flat list of independently executable tasks. The 3,901 unexecuted rows must be dependency/readiness classified; do not fabricate a DAG or mark them all ready.

At runtime:

- Recompute the source SHA and row count; verify every original ID and pointer against the exact S120 ledger.
- Preserve every original ID, obligation text, clause contract, status, and source pointer.
- Reconcile all 2,207 inherited references and preserve their source identities.
- Import all 99 historical continuation records, then add the Session 125 tasks and this run's new tasks without renumbering.
- Maintain an explicit original-ID ↔ continuation-ID crosswalk with a reason for every link.
- Do not count a continuation theorem as closing an original obligation unless the exact original clause is fully satisfied under its own acceptance contract.
- Do not call historical dependency ranges a verified directed execution graph. Derive and justify real prerequisites from the underlying task text, theorem dependencies, source objects, and implementation dependencies.

Build an execution projection in `docs/audit/session127/TASK_QUEUE_RUN.json`. It must preserve the 4,096 source rows and all historical continuation rows, show which are actually ready, identify missing producers, carry the evidence and code/test paths, and record every transition of status. The projection must never replace the source ledger.

---

# 3. CURRENT NEXT TASK AND REAL PHYSICAL CRITICAL PATH

## 3.1 Start with T15740 — do not loop back to T15738

Session 125 `HANDOFF.md` says:

> **Next task T15740:** reconcile the native balance/entropy-area cut in the actual source packet with the state fields before proposing another endpoint marking. From the existing clone run `git grep -n -E 'NATIVE_STATE_TO_BALANCE_PROJECTION|COMPLETE_NATIVE_RESET_AND_PHYSICAL_LEAF|SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS' -- groupimp/src/main/java` and open `docs/audit/session120/SESSION120_SOURCE_PACKET.md`. Identify a producer for measure/time/entropy evolution and a provenance-bound physical leaf, or record the precise missing source equations. A declared reset or a dimension-matched chart is not an alternative producer.

Execute this immediately. Do not answer with a future plan. Inspect the source packet, source classes, registered operation owners, all producer call sites, current state types, actual parent objects, source equations, and all historical failed approaches. Search the entire repository rather than only the file named in the handoff.

Required first investigation:

```bash
git grep -n -E 'NATIVE_STATE_TO_BALANCE_PROJECTION|COMPLETE_NATIVE_RESET_AND_PHYSICAL_LEAF|SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS' -- groupimp/src/main/java
git grep -n -E 'SourceMechanismCertificate|TriggerCascadeAdmission|ConstrainedEvolutionSystem|NativeLocalDynamics|NativeResetDifferential|CascadeHistory|CascadeState|TransitionState' -- groupimp/src/main/java
```

Open and reconcile:

- `docs/audit/session120/SESSION120_SOURCE_PACKET.md`
- `docs/audit/session125/DEPENDENCIES.json`
- `docs/audit/session125/DERIVATION.md`
- `groupimp/src/main/java/mathematics/jordan/Session124EventBridgeAudit.java`
- `groupimp/src/main/java/mathematics/jordan/Session125ConstrainedJetSquare.java`
- `groupimp/src/main/java/algebra/concrete/CCDRSession120Operations.java`
- `groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java`
- the actual source producer classes referenced from these files.

Do not rely on class names alone. Trace real input construction, parent identity, actual field values, operation registration, graph edges, MathTool dispatch, and test fixtures.

## 3.2 Precisely identified native producer gaps

Session 125 `DEPENDENCIES.json` gives the following critical path. Verify and update it from the live source:

| Stage | Current recorded state | Missing item to prove or construct |
|---|---|---|
| `balance_entropy_area` | `BLOCKED_DEPENDENCY` | Source-derived measure, entropy/content evolution, flux/window and local time; forward-invariant domain and first-hit premises. |
| `local_selection` | `BLOCKED_DEPENDENCY` | Source-defined occupancy/normalization and exact admissibility. |
| `complete_reset_leaf` | `BLOCKED_DEPENDENCY` | Full addressed geometry/matter/Weyl/gauge/content/constraint/orientation/field transport and physical spatial embedding. |
| `native_queue_event` | `BLOCKED_DEPENDENCY` | Field/content transfer and native event policy. |
| `native_label_endpoints` | `BLOCKED_DEPENDENCY` | State-to-labelled-spinor/source evaluation with matching event parents. |
| `native_selected_jet_pairing_operator` | `BLOCKED_DEPENDENCY` | A selected jet/pairing operator not supplied by T15738 or existing calibration. |
| `physical_SM_components` | `NOT_DERIVED` | Marked carrier/gauge group and charges, chirality/matter, history/families, Higgs/interactions, anomalies, Lorentz/continuum structure. |

Session 125 records these specific producer observations:

- `SourceMechanismCertificate.trigger` is bound to the actual `ConstrainedEvolutionSystem` parent and reports `NATIVE_STATE_TO_BALANCE_PROJECTION_AND_ENTROPY_AREA_EVOLUTION`, but the existing entropy derivative is only a conditional identity. Measure/window/flux, entropy production and time conversion are not supplied by that producer.
- The trigger chain lacks a verified forward-invariant domain and native first-hit premises.
- `SourceMechanismCertificate.reset` reports `COMPLETE_NATIVE_RESET_AND_PHYSICAL_LEAF`, but a projected metric component does not supply the complete geometry, matter, Weyl, gauge, content, constraint, orientation and carrier transport, nor the physical spatial embedding.
- `TriggerCascadeAdmission.source` returns `SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS` and does not construct a native step.
- A separate declared comparator can execute a queue/reset, but that is not a native event. `Session124EventBridgeAudit` continues to report `EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT` and `EVENT_AFFINE_LIFT_NOT_DERIVED`.
- `Session124SourceExtensions` consumes an actual labelled chart arrow; binding it to a comparison event does not create a native event-to-label functor.

Treat these as current verified blockers, not as a theorem that CCDR can never supply these objects. Look for a source-derived producer or prove the exact obstruction/underdetermination under the present axioms.

## 3.3 Mechanism breakthrough mandate

The project does not need a larger pile of finite algebra calculations unless they directly unlock the native mechanism. The primary objective is a **mechanism breakthrough**: identify a small number of source-native objects and laws that force the sequence

`native local source state → balance/selection criterion → asynchronous one-axis event → complete reset/physical leaf → native labelled spinor/source endpoint → actual local jet → forced pairing/operator`.

This chain must be a consequence of the CCDR source and approved premises, not a sequence of typed placeholders, comparator objects, target-shaped fixtures, or user-selected operators.

Explore the following research strategies as competing hypotheses, not assumptions:

**A. Native balance/first-hit mechanism.** Search for a source-native invariant, measure, content functional, entropy-like quantity, flux, local window, and local time already implicit in the source model. Derive a local balance law and a first-hit/admissibility condition from those objects. Determine whether the law is unique, whether it supports a forward-invariant region, and whether exactly one coordinate is removed at a time. Do not insert a thermodynamic entropy, area law, rate, time variable or flux that is not present in the source. If no native measure exists, prove the precise missing premise and investigate a non-measure-based trigger.

**B. History-first nonlinear lifting.** Investigate whether the missing map is intrinsically path-dependent rather than pointwise. Construct a category/groupoid/space of admissible local histories or higher jets from actual source transitions; determine whether second- and higher-order lift conditions constrain tangent ambiguity. A candidate canonical-lift theorem must establish existence, source-preserving equivalence/uniqueness, composition, and a frame-independent quotient/carrier. S124c5's curved-versus-straight finite radial examples show that identical tangent data can have different finite liftability in the stated finite setup; they motivate investigation but do not prove a physical history law. Do not adopt a universal transporter or a chosen `U0`, `U1`, or `Uλ`.

**C. Variational/action-first mechanism.** Search the source and extant code for an actual off-shell action, pairing, bilinear form, conserved quantity, adjointness principle, or naturality identity that forces the local differential and kinetic operator. Derive the operator by variation or a genuine universal property, including boundary terms, domains, degeneracy and gauge covariance. Do not start from a familiar Standard Model operator and fit it to the finite algebra.

**D. Universal-property / representability shortcut.** Test whether the local source-to-spinor data can be characterized as a universal object: a representing functor, initial/terminal object, universal quotient, associated module, induced representation, or categorical descent from the actual source incidence data. Prove the universal property and its hypotheses. A dimension match or abstract existence theorem without an actual source functor is insufficient.

**E. Constraint/quotient descent.** Use the S125 constrained-tangent theorem only where its actual affine reset and constraint identities are present. Investigate whether the missing source equations can be expressed as natural constraints on a native carrier and whether descent eliminates endpoint-calibration freedoms. Keep synthetic nonzero constraints explicitly synthetic.

**F. Route substitution or hybrid route.** Examine whether P1/P8/P9 or a genuine hybrid map can supply an actual source object that the present P7 route lacks. Search all nine route records, old decisions, and source manifests. A route substitution is justified only by an explicit source-preserving map carrying the necessary algebra, grading, orientation, action, state provenance, transition, field carrier and operator. P6 remains frozen unless an authoritative decision changes it.

**G. Minimal-premise theory revision.** If a proved obstruction reveals the current mathematical object is wrong or incomplete, use the controlled revision permission (AD-233/234): retain the original theorem and its failure, state the revised object, isolate the minimal changed premise, prove what follows and what does not, and keep the physical status conditional until the required authority adopts any new physical premise. A revised mathematical object is not an authorization to smuggle in new physics.

For every proposed breakthrough, write down:

1. the exact new object/law and source parents;
2. the minimal hypotheses and which are already native, derived, declared, synthetic, or missing;
3. the theorem it is intended to prove;
4. a counterexample or falsification test;
5. the production integration point and exact independent verifier;
6. downstream tasks unlocked if successful;
7. a strict stop/pivot condition if it fails.

Do not become attached to one hypothesis. After each decisive result, recompute the dependency graph and reprioritize downstream work. Avoid repeating the same obstruction in different finite encodings without reducing its hypotheses or exposing a new source producer.

---

# 4. WHOLE STANDARD MODEL DERIVATION — FULL SCOPE

The objective is the strongest possible complete structural/algebraic Standard Model derivation, not just a local event theorem. Work downstream as soon as genuine native prerequisites exist. Parallelize independent source audits and exact mathematical closure tasks, but never claim dependent physics before its parents are derived.

## 4.1 Native mechanism and transition structure

- Source-native state and its complete provenance.
- Local asynchronous triggering/selection and a derivation of local time or the exact absence of a derivable time variable.
- A local balance/entropy/content/area law only if source-derived.
- A native first-hit or event-admission criterion and proof of forward invariance.
- One-dimension-at-a-time reset with a complete physical leaf, including all field/carrier/constraint/orientation data.
- Actual event/state-to-labelled-spinor or source-module evaluation with exact parent identity.
- Event-selected local differential/jet and the update law derived from it.
- Forced pairing, real structure, adjointness and kinetic/operator law, including exact residual freedoms.
- Associative sequential composition and an appropriate frame-free history carrier, if derivable.

## 4.2 P7 and all nine foundational paths

Preserve the nine path definitions and the recorded priority:

- P1: CDT–DA/O.
- P2: CST–DA/O.
- P3: CFS–DA/O.
- P4: CDT–Two-Tier.
- P5: CST–Two-Tier.
- P6: CFS–Two-Tier (frozen unless formally unfrozen).
- P7: CDT–EJP (current strongest route, not assumed physically correct).
- P8: CST–EJP.
- P9: CFS–EJP.

DA/O is the octonionic division-algebra / Dixon-related route. Two-Tier is `(C⊗H⊗O)⋊Z2`. Do not confuse a path label with an implemented source map.

Keep P7 central until evidence makes another route superior. P1/P8/P9 can be investigated through actual maps and comparisons; do not spend time mechanically recomputing all nine paths if no source map can transfer the result. P6 is not an ordinary active alternative.

Reconcile independently and exactly:

1. fixed full P7 atlas: `UNREPAIRED 15:0 / DNT`;
2. original AD-150 fixed-`(A,J)`, `n>0` equipment bound: `12n ≤ rank_C(L+R−LR) ≤ 24n < 32n`;
3. native AD-229 induction: unproved;
4. completed-S-only equipment elimination: unproved.

Never modify the denominator or call a failed fixed atlas repaired by redefining its admitted set. Keep original and revised statements side by side if a genuine revision is proved.

## 4.3 Physical gauge structure and charges

Derive from the native marked carrier/action, not from the raw ray stabilizer or target matching:

- exact physical gauge group and its global form;
- marked action, kernel, quotient and discrete identifications;
- subgroup chain with exact group-theoretic audit;
- exact charge lattice and hypercharge normalization;
- colour/weak/abelian sectors only if forced by the derived object;
- local/continuum gauging and connection/bundle interpretation, where justified.

AD-235 requires exact subgroup-chain auditing. Do not infer physical gauge content from the raw ray stabilizer; S124 distinguishes the raw-ray and component-wise quotient stabilizers and marks neither as physical. AD-95's fold-reflection transport no-go remains. Do not pick fold, polar, sigma, pairing, or intertwiner transport without an actual proof.

## 4.4 Matter, chirality, families and anomalies

Derive rather than target-match:

- matter carrier and complete field presentation;
- complex/real/quaternionic structure and grading;
- physical chiral sectors and admissible representations;
- family/history carrier and any equivariant index;
- family multiplicity and the status of three generations;
- anomaly cancellation for the actual derived representations;
- neutrino and Majorana/Dirac options if determined.

AD-96 requires a frame-free history carrier before an equivariant family index. AD-236 says the three-direction claim is a source assertion, not a family theorem. Do not infer family count from an isolated stabilizer, an arbitrary history frame, or an imported E8 induction (AD-229).

## 4.5 Higgs, scalar, interactions and dynamics

Investigate:

- whether a physical scalar/Higgs carrier exists in the native field presentation;
- weak doublet and doublet–triplet distinction;
- gauge, Yukawa, scalar-potential and other interaction maps;
- mass/selection structure and neutrino channels;
- whether the action descends on the full physical field space, not just a kernel or projected subspace;
- whether couplings or scales are derived, remain free, or require new inputs.

Do not label a pure-spinor/Peirce tangent or a marked ray direction a Higgs field without a source-derived physical carrier and full action.

## 4.6 Lorentz, spacetime, continuum and phenomenology boundary

Investigate the Lorentz/spacetime signature, spin structure, continuum limit, operator domain, local gauging, boundary terms, causal/initial-value properties and physical observables. Keep STRICT and SPLIT_ALL interpretations distinct under AD-85/AD-94. Do not claim a Lorentz identification because the finite algebra has a compatible representation or a dimension match.

The original research program includes experimental falsifiability and possible collider/telescope observables, including the prior DES dark-matter channel and the existing prediction set. Treat every prediction as a separate derivation with explicit parameter dependence and empirical uncertainty. Do not import prescribed Stream T rates or numbers (`N_PRESCRIBED_ONLY`) as derived predictions. Empirical work is downstream of a defensible structural mechanism; do not prioritize phenomenological fitting over structural derivation.

---

# 5. NON-NEGOTIABLE CCDR INVARIANTS AND DECISION GOVERNANCE

## 5.1 Governing CCDR core

Preserve all of the following without substitution:

- local asynchronous evolution;
- one-dimension-at-a-time dimensional reduction;
- sequential cascade structure;
- local saturation `χ_D^sat → 1`.

Do not replace this with simultaneous/global collapse, a global clock, oscillating crystallization, time-crystal language, or rank-one purity. Saturation is not purity (AD-1). A fold address in CCDR §3.7 is geometric completion only. “One line per star” remains a correspondence unless proved as a theorem. Prescribed rates and values, especially Stream T `N_PRESCRIBED_ONLY`, must never leak into physical gates as derived data.

## 5.2 Author decisions to re-read at runtime

Read the complete latest author-decision register and extension register from the current branch, with exact hashes and supersession. The following are navigation constraints; verify their full source records rather than relying only on this summary:

- AD-85: STRICT algebra/Lorentz separation remains distinct from SPLIT_ALL; no Lorentz split under STRICT unless independently authorized/derived.
- AD-92: retain explicit local orientation; do not infer a global physical orientation rule.
- AD-93: `Q*={F_UPDATE,D_FOLD,H_UNIQUE,CLIFFOLD}` remains conditional.
- AD-94: STRICT governs; report SPLIT_ALL separately.
- AD-95: fold-reflection transport no-go remains.
- AD-96: frame-free history carrier before equivariant index.
- AD-97: NOT YET; no new physical premise adopted.
- AD-150: retain original fixed-`(A,J)`, `n>0` bound and scope.
- AD-224–226: sequential hard core retained; preserve scope of controlled P7 admission.
- AD-227: fixed atlas reconciliation required; no cosmetic repair.
- AD-228: report sibling alternatives without adopting either absent authority.
- AD-229: no imported E8 induction as native proof.
- AD-230: no native update-law adoption.
- AD-231: no spectral-flag premise adoption.
- AD-232: no universal transporter adoption.
- AD-233/234: controlled mathematical object/mechanism revision allowed after a proved obstruction, while preserving the original claim and failure.
- AD-235: subgroup chains require exact group-theoretic audit.
- AD-236: three-direction source assertion is not a family theorem.
- AD-237: no metric/tensor promotion without provenance.
- AD-238: unallocated unless a later decision supersedes it.

Current carried extension statuses include X1a and X3 PROVISIONAL, X4 ADOPTED, scoped native resolutions of X11/X15/X19, and X23a tied to its author definition with A1 a separate predicate. Do not infer adoption of `D_FOLD`, `H_UNIQUE`, `P_K_N_DEG`, `ISO_CARRIER`, S3, or any conditional mechanism. Re-read and hash exact records.

## 5.3 Proof and provenance vocabulary

Keep the repository's status discipline. Use the exact established status where appropriate; do not collapse different epistemic states into “done.” Typical distinctions include:

- `NATIVE` — actual source-defined object/law with traceable native parents;
- `DERIVED` — proof from explicit authorized premises;
- `DECLARED` / `PREMISE_SUPPLIED` — supplied by a definition or external premise, not derived;
- `SYNTHETIC_CONTROL` / `TRIVIAL_WITNESS` — test/control only;
- `VERIFIED_SCOPED` — verified within a stated finite or conditional scope;
- `CONDITIONAL_ON_PRINCIPLE` / `UNDERDETERMINED`;
- `NO_GO_SCOPED` / `FALSIFIED` — only within the precisely proved assumptions and object;
- `BLOCKED_DEPENDENCY` / `NOT_RECOVERED` / `NOT_RUN_RESOURCE_LIMIT` / `CI_NOT_RUN`.

Retain all failed and superseded attempts. A continuation task is not automatically an original-task closure. A mathematically true conditional theorem is not automatically a physical law. No result is “derived” merely because software returns a value.

---

# 6. CREATIVE RESEARCH AND PRIORITY-CHANGE RULES

You have a wide research and implementation mandate. Do not merely execute old task IDs in numeric order where the dependency graph shows a better route. You may:

- find a shortcut through an existing proved lemma or source producer;
- combine tasks that share one exact theorem or production dependency;
- split a task whose hidden assumptions are independent;
- abandon an unproductive strategy after an exact negative result;
- reorder downstream tasks when a newly derived object unlocks them;
- revise a mathematical construction when an obstruction proves the old object unsuitable;
- exploit a more general theorem or universal property if it genuinely reduces implementation and proof work;
- use a different P-path if a source-preserving map is proved;
- develop a decisive counterexample or minimal-premise no-go instead of accumulating repetitive finite samples.

For each priority change, record:

1. old priority and proposed new priority;
2. exact evidence (file, task, theorem, test, counterexample, or source equation);
3. which dependencies become ready or blocked;
4. whether any author decision is implicated;
5. what original task IDs are affected;
6. why the revised sequence is more likely to close a physical obligation.

Keep a live dependency graph with separate edges for mathematical implication, code prerequisite, source-parent identity, and evidence requirement. Do not mix them into one undocumented status field.

Use a practical priority score that rewards:

- direct progress on the native physical critical path;
- high downstream fan-out;
- resolving a source-producer gap;
- exposing a decisive obstruction or non-uniqueness;
- exact implementation/test defects;
- readiness and the probability of finishing a complete proof inside the remaining time.

Do not spend hours enlarging finite classifications whose result cannot affect any physical dependency. Every finite computation should identify which native producer, theorem, or downstream gate it supports. If it has no such connection, defer it.

---

# 7. REQUIRED PRODUCTION ARCHITECTURE — NO PARALLEL ENGINE

Follow the repository's existing architecture exactly:

`Algebra → existing concrete builder / registered operations → MathTool → typed flow / Session107TypedGraph`.

The relevant existing production owner is `CCDRSession120Operations.Structural`. Extend the established `CCDRFinitePathAlgebra` / concrete algebra and `CCDRFinitePathSession*Operations` patterns where appropriate, the current operation-input/result carriers, the existing MathTool route, `Session107TypedGraph`, extension register/scenario matrix/catalogue, and actual tests.

Mandatory rules:

1. No parallel algebra engine, wrapper engine, shadow registry, duplicate dispatcher, second event engine, or independent task framework pretending to be production.
2. No docs-only pseudo-implementation. Mathematical production operations must be wired to the real owner, registered, reachable through MathTool/typed flow, and tested.
3. No hardcoded Standard Model matrices, gauge groups, charge assignments, multiplicities, family count three, six-sector target, Higgs target, or desired dimensions in production.
4. No synthetic fixture promoted to a native object. Provenance must be typed and inspectable.
5. Parent identity is stronger than a digest or a matching value. Maintain exact object identity wherever the source contract requires it. A state hash is diagnostic metadata, not a parent reference.
6. Keep source, event, reset, field carrier, domain, frame, orientation, grading, metric, and provenance explicit in typed contracts.
7. Reuse exact arithmetic and repository engines (`Qi`, `RationalMatrix`, `RationalEchelon`, exact Lie algebra/Spin/isotropy facilities, and the existing single law evaluator) where applicable. Verify signs, basis orders, coefficient fields, and summation-order invariants.
8. Every new production operation must be registered and reflected in the operation catalogue, typed graph, scenario matrix, extension register, and coverage manifest, with deterministic regeneration and runtime-manifest tests.
9. Preserve serialization/round-trip compatibility, shared ancestry, repeated invocation and fixture isolation. Do not replace shared objects with digests or regenerate a subtly different parent graph after deserialization.
10. Do not use manual `javac`. Maven is the authoritative Java build/test path.
11. No floats, unseeded random fixtures, or approximations in proofs that are meant to be exact.
12. If an architecture change is essential, demonstrate why the current architecture cannot express the construction, record an explicit architecture decision, and add reconciliation/compatibility tests. Do not use architectural changes to evade a scientific blocker.

Before coding a new native transition engine, first prove that an existing native owner lacks the needed producer and identify the exact extension point. Prefer extending the actual source owner over adding a second implementation.

---

# 8. IMPLEMENTATION AND VERIFICATION PROGRAM

## 8.1 Mandatory first-hour actions, then immediate execution

The first hour is a ceiling for repository/queue reconciliation, not a planning phase. Finish these quickly and start implementing:

1. Record immutable launch time, 16-hour wall-clock minimum, 57,600-second active-work target, and initialize the mount-retry loop. A failed initial mount enters `WAITING_FOR_MOUNT`; it is not a reason to stop or return.
2. Inspect `git status --short --branch`, HEAD, branch, remotes, tracked diff, staged diff, and untracked files. Preserve user work.
3. Confirm current branch is `ccdr-derivation-audit`; if not, stop only destructive actions and use a non-destructive safe route. Never reset away user changes.
4. Reconfirm HEAD against live GitHub and record source/commit/parent/tree identity.
5. Re-read Session 125 handoff and state; reconcile code epoch `ef1baac...` against the live source tree. Re-run the current source test epoch rather than assuming equivalence.
6. Verify the exact 4,096-row source, 2,207 inherited references, and 99 historical continuations.
7. Set next exact work item to T15740 unless a more recent authoritative task record has superseded it.
8. Create Session 127 durable files and persist the immutable original prompt before any major implementation.
9. Read full current author-decision, extension, path-comparison, native-source, and S120 source-packet records.
10. Start source/producer tracing and implementation. Do not write an extended plan and then stop.

## 8.2 Exact-source / independent mathematical verification

For every nontrivial theorem:

- state hypotheses and all domains/codomains exactly;
- derive the result in a human-auditable proof;
- implement the operation through the production architecture;
- test positive, boundary, negative, and corrupted cases;
- build a genuinely independent verifier from raw source data, not from the Java success flag or a copied Java implementation;
- emit a receipt with input hashes, checker hash, source/code epoch, command, exit code, scope, exact counts, and corruption controls;
- compare expected receipts byte-for-byte when reproducibility is claimed;
- preserve older failed receipts and explain any changed expectation.

For native mechanism claims, require at least one independently constructed end-to-end example using actual native parents. Synthetic tests can establish algebraic correctness but never establish native physics.

## 8.3 C5/C6/C7/S125 verification carry-forward

Use Session 125 evidence and current test source. Do not blindly replay every old script unless needed. At minimum:

- verify the current HEAD's C5 integrated Java class and all operation registrations;
- identify actual remaining Java coverage gaps from `C5_TEST_MATRIX.md`;
- only add targeted missing tests with scientific value, not count inflation;
- preserve 25 exact receipt checks already evidenced but rerun the necessary independent checks whenever inputs/code change;
- preserve the S125 tangent-minors proof and add broader cases only when a real dependency needs them;
- verify shared ancestry serialization and registration-holder behavior after any code changes.

## 8.4 Maven / toolchain

At runtime, check Java and Maven. Session 125 provisioned Temurin JDK `17.0.21.1+2` and Maven `3.9.11` through the checked-in checksum-pinned bootstrap. The module targets Java 8 source/bytecode; do not claim that a Java 8 runtime was tested unless it was.

If the toolchain is absent, inspect the repo's approved bootstrap and use it under its documented checksum contract, e.g.:

```bash
bash tools/bootstrap-java.sh
source tools/java-env.sh
java -version
mvn -version
```

Use Maven only for Java builds/tests. Capture baseline affected tests when feasible, run focused tests after each task, run the broad regression after logical milestones, and run a fresh clean full `groupimp` suite at the strongest safe memory settings before concluding.

Session 125's last documented full-run reference was:

```bash
source tools/java-env.sh
MAVEN_OPTS=-Xmx700m mvn -B -f groupimp/pom.xml \
  -Ds101.build.directory=/tmp/session127-full-final \
  -DargLine=-Xmx2400m clean test
```

Do not copy the heap parameters blindly; inspect available RAM and repository test behavior. Use a fresh build directory for each source epoch. Preserve complete logs and actual exit statuses. Run `testjson` separately and report “No tests to run” honestly if that remains true.

If the full suite is too resource-intensive, diagnose exact heavy classes, isolate and optimize their algorithms without changing mathematical outcomes, rerun affected tests, then rerun the complete clean suite. Do not turn a timeout, heap exhaustion, or incomplete process into a pass.

## 8.5 Other verification

- `git diff --check`, whitespace and conflict-marker checks.
- Full deterministic operation catalogue / typed graph / coverage manifest comparison.
- Source-to-production parent identity and serialization round-trips.
- Repeated invocation, fixture cleanup, deterministic construction, and exact basis-covariance tests.
- Corruption/mutation controls for wrong parent, wrong direction, wrong dimensions, false source provenance, missing constraints, incorrect equation, wrong event, invalid first-hit, scale ambiguity, and false physical labels.
- Record all surviving/unrun mutations. Never imply a comprehensive mutation score unless every required mutation class was actually exercised.
- Use CI only if actually available and authorized; otherwise `CI_NOT_RUN`.
- Lean is a certificate checker only; use it only for an actual supported proof obligation and report exactly what certificate passed. Do not claim a Lean derivation of the physics.

---

# 9. MANDATORY CONTEXT COMPACTION AND EXACT RESUMPTION

This protocol is critical. Durable files on disk—not the live conversation summary—are the source of truth. The original prompt, original run start time, immutable deadline, actual last implemented task, in-progress substep, equations, decisions, tests and uncommitted changes must survive every context compaction.

## 9.1 Create and maintain these Session 127 artifacts

Under `docs/audit/session127/`, create:

- `MASTER_PROMPT_ORIGINAL.md` — exact byte-for-byte copy of the entire Session 127 prompt, immutable after launch.
- `USER_MANDATE.md` — the user's exact mandate and delivery requirements.
- `START_CONTEXT_MANIFEST.json` — run start/deadline, starting HEAD/tree, branch/remotes, original prompt SHA-256, user mandate SHA-256, relevant source/decision/extension/queue SHA values, initial code/test epoch and toolchain.
- `RUN_STATE.json` — compact machine-readable live state.
- `TASK_QUEUE_RUN.json` — complete execution projection of the 4,096 original items, 2,207 references, historical continuations, Session 125 tasks and Session 127 continuations.
- `TASK_LEDGER.json` — Session 127 continuation records, preserving exact IDs.
- `DEPENDENCIES.json` — live mathematical/source/implementation/evidence dependency graph and native physical critical path.
- `PRIORITY_DECISIONS.md` — every priority/strategy revision and its evidence.
- `DECISIONS_APPLIED.md` — exact author decisions used, their sources/hashes/status, and forbidden inferences.
- `DERIVATION.md` — cumulative proofs, equations, hypotheses, counterexamples and physical scope.
- `VERIFICATION.md` — exact commands, source epochs, test counts, receipts, hashes, exit codes and failures.
- `RUN_CHECKPOINT.md` — human-readable resume state including precise equations and unfinished work.
- `HANDOFF.md` — next exact action, last completed task, current task and commands/paths to resume.
- `evidence/` — source snapshots, independent receipts, Maven logs, toolchain records, manifests and checksums.

Preserve Session 125 and all predecessor session artifacts. Never edit an old immutable master prompt or overwrite earlier receipts. Use versioned or continuation evidence files.

Also honor the existing user delivery folder recorded in Session 125 `USER_MANDATE.md`: save deliverables created for the user under `co-scientist-outputs/Ccdr derivation audit implementation/`, without deleting or overwriting existing user artifacts.

## 9.2 Checkpoint frequency and content

Write/flush a checkpoint:

- immediately after capturing the fixed launch time/deadline;
- at least every 10 minutes during long work;
- immediately after every completed task or logically complete proof substep;
- immediately after a major theorem, counterexample, source discovery, blocker, strategy pivot, or failed experiment;
- before and after every long-running Maven or independent-checker process;
- before any predicted context compaction, context truncation, model handoff, or agent restart;
- after commits/pushes;
- at the 16-hour wall-clock boundary and again at actual active-work completion.

Checkpoint detail must be sufficient for a fresh context to resume the exact work, including:

- exact start time and deadline (unchanged);
- current branch and HEAD, previous tested code epoch, and dirty-file inventory;
- last fully implemented task ID and last fully verified task ID;
- current in-progress task ID and precise unverified substep;
- last successful operation and exact next source file / method / line / command;
- complete theorem/equation state, domains/codomains, sign/basis conventions, and source object identities;
- hypotheses that are native, derived, declared, synthetic, or missing;
- exact failure and successful test evidence with source epoch;
- updated original-task crosswalk and pending original clauses;
- decisions and reasons for changed priorities;
- temporary files/processes/log paths and whether they remain valid;
- exact instruction for the next action.

## 9.3 Required RUN_STATE.json fields

At minimum maintain:

```json
{
  "session": 127,
  "repository": "rakovpublic/algebraphysicsflows",
  "branch": "ccdr-derivation-audit",
  "run_started_at_utc": "FIXED_AT_ACTUAL_LAUNCH",
  "run_deadline_at_utc": "FIXED_START_PLUS_16_HOURS_WALL_CLOCK_MINIMUM",
  "active_work_required_seconds": 57600,
  "active_work_completed_seconds": 0,
  "wall_clock_elapsed_seconds": 0,
  "resource_wait_seconds": 0,
  "resource_wait_log": [],
  "mount_state": "CHECK_ON_LAUNCH",
  "elapsed_seconds_at_checkpoint": 0,
  "starting_head": "ACTUAL_START_HEAD",
  "current_head": "LATEST_HEAD",
  "original_prompt_path": "docs/audit/session127/MASTER_PROMPT_ORIGINAL.md",
  "original_prompt_sha256": "...",
  "user_mandate_path": "docs/audit/session127/USER_MANDATE.md",
  "last_fully_implemented_task_id": "T15739",
  "last_fully_verified_task_id": "T15739",
  "in_progress_task_id": "T15740",
  "in_progress_task_status": "...",
  "last_checkpoint_at_utc": "...",
  "active_priority_frontier": ["T15740"],
  "blocked_tasks": [],
  "uncommitted_changes": [],
  "last_verified_code_epoch": "...",
  "last_focused_maven_result": "...",
  "last_full_maven_result": "...",
  "last_independent_receipts": [],
  "original_obligations": {
    "total": 4096,
    "not_executed": 3901,
    "partial": 192,
    "scientific_or_original_unproved": 3,
    "inherited_references": 2207,
    "new_full_original_physical_closures": 0
  },
  "next_exact_action": "...",
  "requested_16h_completed": false,
  "requested_16h_active_work_completed": false,
  "run_completion_condition": "ACTIVE_WORK_57600_SECONDS_AND_WALLCLOCK_57600_SECONDS",
  "resource_wait_reason": null
}
```

Use actual values once launched. Preserve historical source counts separately from session continuation task counts. Do not count `inherited_references` as additional original obligations. Track both `active_work_completed_seconds` and `wall_clock_elapsed_seconds`; resource waits are explicitly excluded from active time.

## 9.4 Exact procedure before and after compaction

**Before compaction or context handoff:**

1. Stop beginning a new high-risk change; complete or safely checkpoint the current edit.
2. Save all source changes, generated receipts, raw inputs and logs. Never throw away uncommitted work.
3. Update `RUN_STATE.json`, `RUN_CHECKPOINT.md`, `HANDOFF.md`, `TASK_QUEUE_RUN.json`, `TASK_LEDGER.json`, `DEPENDENCIES.json`, `DERIVATION.md`, and `VERIFICATION.md` as applicable.
4. Record the last fully implemented/verified task and the exact first unverified substep of the in-progress task.
5. Record hashes for the immutable master prompt, current checkpoint, relevant source/decision files, and key receipts.
6. Commit only logically complete safe units. Never include unrelated user changes or half-finished/unreviewed source edits just to make the tree clean.
7. Record original start time/deadline and elapsed time. Do not reset the clock.

**Immediately after compaction or agent resumption:**

1. Read `RUN_STATE.json` to recover the original fixed `run_started_at_utc` and `run_deadline_at_utc` before doing anything else.
2. Read `MASTER_PROMPT_ORIGINAL.md` **in full from disk**. Recompute SHA-256 and compare it with `START_CONTEXT_MANIFEST.json` and `RUN_STATE.json`. If the hash differs, locate the immutable copy and do not execute from a truncated or edited version.
3. Read `USER_MANDATE.md`, `START_CONTEXT_MANIFEST.json`, `RUN_CHECKPOINT.md`, `HANDOFF.md`, `TASK_QUEUE_RUN.json`, `TASK_LEDGER.json`, `DEPENDENCIES.json`, `PRIORITY_DECISIONS.md`, and `DECISIONS_APPLIED.md`.
4. Re-check the actual Git branch, HEAD, remotes, status, staged diff, untracked files and current process/log state. Do not assume the last checkpoint exactly matches the current tree.
5. Reconcile current branch changes since the last checkpoint. If the branch advanced, inspect the diff and preserve all work; do not blindly reset or overwrite.
6. Re-open the exact source files, theorem/derivation and evidence for the in-progress task. Resume from its first unverified step, not from the beginning and not from a vague summary.
7. Re-run the smallest decisive test/verifier if process state or evidence freshness is ambiguous.
8. Continue immediately against the **same original launch time and clocks**. No new 16-hour timer; no new session start time; no loss of the last implemented task. Recompute active work remaining from the persisted active-work counter. If the mount is absent, enter `WAITING_FOR_MOUNT`, retry indefinitely using §0.2, and resume when it returns.
9. When the wall-clock boundary is near, checkpoint safely but do not finalize unless the active-work counter also reaches 57,600 seconds. If wall-clock elapsed reaches 16 hours first, continue until the active-work target is met. At actual dual-clock completion, finalize.

The recovery procedure is mandatory after every compaction. Do not trust conversational memory over repository state. Do not confuse a context compaction with an actual process termination.

---

# 10. CONTINUOUS TASK EXECUTION LOOP — REPEAT TO THE 16-HOUR DEADLINE

Repeat the following loop until BOTH the wall-clock minimum and the 57,600-second active-work requirement are satisfied. A mount outage does not terminate this loop.

1. Read `RUN_STATE.json`; calculate remaining wall-clock minimum and remaining active-work seconds from the immutable counters. If the mount is unavailable, execute the §0.2 wait/retry/resume loop instead of stopping.
2. Inspect the current ready frontier in `TASK_QUEUE_RUN.json`; verify that its source task record and all prerequisites are real.
3. Prioritize the highest-value task that can change the physical critical path or close a known verification/correctness gap. Start with T15740.
4. Read the complete source task, current code, tests, predecessor proof, author decisions, and current dependency edges.
5. State a precise acceptance test before implementation: what theorem, source producer, operation or counterexample will be considered complete?
6. Implement the smallest complete native change through the required architecture. Do not stop at a design or pseudocode.
7. Write focused tests, negative/corruption controls and an independent exact verifier.
8. Run the affected Maven tests, independent verifier, registration/catalogue checks and serialization checks. Fix regressions without weakening scientific assertions.
9. Review the result for hidden target assumptions, incorrect object identity, synthetic/native confusion, dimension or rank matching, unproven update-law selection, scale calibration, sign errors, missing premises and accidental changes to the CCDR hard core.
10. Update the derivation, dependencies, original-task crosswalk, continuation queue, evidence, tests and priority rationale.
11. Commit a small coherent unit. Push to the same branch when current credentials and remote checks permit. Never force-push; preserve uncommitted user work. Record the commit and remote confirmation.
12. Recompute what became ready or blocked and continue immediately.

Do not create an arbitrary cap of 50, 170, 200, or any other number of tasks. The 16-hour active-work minimum is the execution target; outages extend wall-clock duration and must not reduce active work. Within that execution, implement as many complete high-value tasks as actual dependencies allow. Keep working even when the first native producer is blocked: investigate alternate native source routes, prove a minimal obstruction, close independent downstream prerequisites, and test all existing code paths.

A task can be terminal for a precisely scoped claim with `NO_GO_SCOPED`, `UNDERDETERMINED`, or `FALSIFIED`; retain its proof and assumptions. Then try a genuinely distinct route if it could still establish the physical theorem. Missing source equations are not a theorem of impossibility. Do not relabel a missing source object as falsification of CCDR as a whole.

---

# 11. END-OF-RUN DELIVERABLES AND SCIENTIFIC ACCEPTANCE

After both clocks are satisfied (and not merely at the wall-clock boundary), leave:

- all implemented source changes, tests and independent verifiers committed in the existing branch;
- updated, complete task/continuation ledgers and an exact 4,096-original-obligation crosswalk;
- the 2,207 inherited reference validation and evidence preserved;
- current native critical-path dependency graph;
- exact proofs, counterexamples, missing-equation records and controlled theory revisions;
- all current code registration, typed graph, catalogue and coverage-manifest evidence;
- focused and full Maven logs with exact source epochs, test counts, failures, errors, skips and exit codes;
- independent verifier receipts and hashes;
- the four P7 gates and all nine route statuses, including any evidence-backed reprioritization;
- complete physical SM component status: derived, conditional, declared, underdetermined, no-go-scoped, blocked, or not attempted;
- updated prompt, run state, checkpoint, handoff and evidence files;
- a final handoff whose first line names the next exact task and the exact command/file to resume.

## Final report must state separately

1. Actual fixed UTC run start, wall-clock boundary, actual end, total wall-clock duration, active-work seconds, resource-wait duration, number/duration of mount outages, and whether the full 57,600 active seconds and 16-hour wall-clock minimum were both completed.
2. Starting/final commit hashes, branch, push confirmation or exact push blocker, and final worktree status.
3. Original queue: 4,096 exact source rows, statuses 3,901/192/3, separate 2,207 matched references, historical continuation count, current continuation tasks, and exact original physical closures.
4. Tasks implemented during this run, task IDs, source/code epochs, proof/implementation/test evidence, and original-task crosswalk.
5. Any mechanism breakthrough: exact object/law, proof, hypotheses, source parents, uniqueness/freedom, composition, tests, independent checks, and the downstream consequences it actually unlocks.
6. Native balance/selection, complete reset/leaf, native queue event, labelled endpoints, local jet and pairing/operator status independently.
7. All nine route statuses and P7's four separate gates.
8. What, if anything, is genuinely derived for gauge group/charges, matter/chirality, families, Higgs/interactions, anomalies, Lorentz/continuum, and predictions.
9. Focused/full Maven runs separately, including any incomplete or timed-out run; Python exact checkers separately; `testjson` coverage accurately; CI/Lean actual status.
10. New discoveries, alternative strategies tested, shortcuts accepted/rejected, priority changes, and why.
11. Remaining blockers and the exact next task/command.
12. Exact artifact paths for prompt, checkpoint, handoff, derivation, tests, logs, receipts and queue.

**Scientific release rule:** the current starting label is `NOT_DERIVED`. Change it only if every required dependency and the full structural physical chain is actually derived and independently verified. If not, state `NOT_DERIVED` plainly, even if the session makes major mathematical/software progress. Do not claim a physical gauge group, charge assignment, family count, Higgs sector, anomaly-free spectrum, Lorentz theory, or complete Standard Model merely because a finite comparator or typed operation exists.

---

# 12. START IMMEDIATELY

Start both clocks now: immutable 16-hour wall-clock minimum and 57,600-second active-work target. Record them, protect the worktree, save this prompt byte-for-byte, and inspect the live branch. Implement the mount-wait/retry supervisor immediately if the runtime supports it; never stop on an initial or later mount failure. Treat `788492a7068c3acce73da4ad17f8e780d1afda90` as the latest known reference only; use the actual live HEAD at launch.

Read Session 125 state and evidence. Confirm `T15738` and `T15739` are already scoped/verified. Recover the exact 4,096 source rows and 2,207 inherited references. Set **T15740** as the first active task unless a newer authoritative continuation supersedes it.

Then trace the native balance/entropy-area and complete-reset/physical-leaf producers, derive or expose the first decisive mechanism result, implement through the existing Algebra → concrete registered operation → MathTool → typed graph architecture, verify, update priorities, and keep progressing through the entire connected Standard Model derivation.

**Do the implementation. Accumulate at least 16 full hours (57,600 seconds) of active work and at least 16 hours of wall-clock elapsed time. Mount failure means wait and retry until the mount returns, then continue; it does not end the assignment and its downtime does not count toward the active-work target. On every compaction, reload this exact master prompt, immutable launch-time clocks, active-work counter, resource-wait log, and exact last implemented task, then resume without losing details or restarting either clock.**
