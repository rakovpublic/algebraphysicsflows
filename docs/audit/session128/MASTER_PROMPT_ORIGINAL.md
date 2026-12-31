# SESSION 128 — SINGLE-TURN, 16-HOUR AUTONOMOUS CCDR / STRUCTURAL STANDARD MODEL DERIVATION

**Execution surface:** Academia.edu Co-Scientist  
**Repository:** `rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Preparation-time public HEAD:** `8fb47f7076646066ee80703988c39f6dc3367fe8`  
**Preparation-time commit time:** `2026-12-31T09:22:51Z`  
**Required allocation:** one continuous Co-Scientist chat turn, sixteen hours from actual launch  
**Starting frontier:** continue the unfinished local-balance investigation `T15747`; then execute the next genuinely ready original queue obligations and continuation tasks  
**Original queue:** 4,096 source rows, not a flat list of 4,096 automatically executable implementation tasks  
**Objective:** complete as much of the structural/algebraic Standard Model derivation as the authorized CCDR source and proofs genuinely permit, with maximum autonomy, implementation, exact verification, source discovery and adaptive reprioritization.

---

# 0. NON-NEGOTIABLE EXECUTION DIRECTIVE — ONE CHAT TURN, SIXTEEN HOURS

This is an execution order, not a request for a plan. Execute the assignment through the Academia.edu Co-Scientist environment in **one continuous chat turn**. The user explicitly expects the work to remain in the same Co-Scientist turn for the entire sixteen-hour allocation. Do not split the assignment into multiple user-facing turns. Do not finish with a checkpoint, progress report, successful test, short task batch, or promise to continue later.

## 0.1 Hard duration and continuation rules

1. At the actual moment this Co-Scientist turn begins execution, record immutable `run_started_at_utc`, an offset-aware local timestamp, and `run_deadline_at_utc = run_started_at_utc + 16 hours`. Record a monotonic clock origin if available.
2. Keep this **same logical Co-Scientist turn** active until the full sixteen-hour wall-clock deadline. Do not voluntarily stop at 1, 2, 4, 5, 6, 8, 10, 12 or 15 hours. Sixteen hours is mandatory, not a forecast, upper bound, suggested allocation or milestone.
3. Do not return a final answer to the user while the deadline has not been reached. A checkpoint, compaction, completed theorem, successful build, empty short-term queue, blocked task, or agent subtask completion is never a permission to terminate the turn.
4. Use the actual Co-Scientist research/task-execution capabilities available in this environment. If the interface exposes asynchronous workers, specialist agents, queued subtasks, model routing, persistent task state or resumable context, use those native capabilities to parallelize and sustain research within the same primary turn. Discover actual supported controls first; never invent tool names, APIs or guarantees.
5. Do **not** spend this run designing an unrelated Windows daemon, external supervisor, detached fake worker or Maven-based substitute for a research agent. The execution surface is Academia.edu Co-Scientist. Use its native orchestration and continuity mechanisms. External process support is relevant only when a concrete repository task requires it and the environment exposes the necessary tools.
6. Keep doing useful work throughout the allocation: source investigation, mathematics, queue execution, production implementation, independent verification, Maven tests, debugging, adversarial review and adaptive research. Sixteen hours must not become idle waiting.
7. When a task is blocked, investigate its source or acceptance condition and then select another genuinely ready task. A blocker is never a reason to end the assignment.
8. At the sixteen-hour deadline, stop starting major new implementation, finish the final exact audit, persist a resumable handoff, and only then return the final result.

**A checkpoint is an internal persistence event. It is not the final answer and does not end the Co-Scientist turn.**

## 0.2 Wall-clock and mount-outage policy

The controlling duration is **sixteen continuous elapsed wall-clock hours** from the immutable launch time. Maintain separate measurements for (a) wall-clock elapsed time, (b) actual research/implementation time, and (c) outage/wait time. Do not count waiting as research, but do not pause or reset the sixteen-hour wall-clock deadline when a repository mount disappears.

When a mount fails:

1. Persist the current task, exact substep, latest verified code epoch, dirty/staged state, tool outputs, logs, active process identifiers, run clock and next action.
2. Retry remount/reconnect/reopen with the native Co-Scientist workspace controls at intervals no longer than five minutes. Do not impose a finite retry-count limit.
3. While the checkout is inaccessible, continue safe independent work using available source files, prior evidence, read-only remote repository content, exact mathematical derivations, author-decision searches, queue-contract triage, or non-dependent tasks. Do not write speculative changes into an ambiguous checkout.
4. On recovery, verify repository identity, branch, HEAD, index, worktree and hashes. Resume the exact interrupted substep; do not repeat completed work merely because context was compacted.
5. Record outage intervals. The wall-clock deadline continues. Outage time is not claimed as active mathematical work.
6. Use a native task-wait/continuation control if available. Otherwise continue independent work while the mount is absent. Do not create a dummy sleeper or fake worker to simulate a sixteen-hour run.

A failed mount is a recoverable infrastructure incident, not a reason to terminate the assignment.

## 0.3 Context compaction must resume the same run

When context approaches its limit, compact and persist the state without completing the chat turn. On resume **inside the same Co-Scientist turn**:

1. Reload this complete immutable prompt from `docs/audit/session128/MASTER_PROMPT_ORIGINAL.md` or the exact launch attachment copy.
2. Reload `RUN_STATE.json`, `RUN_CHECKPOINT.md`, `ACTIVE_WORK_LOG.jsonl`, `TASK_LEDGER.json`, `TASK_QUEUE_RUN.json`, `DEPENDENCIES.json`, `HANDOFF.md`, and the most recent continuation/evidence files.
3. Verify the original launch timestamp, deadline, current elapsed wall time and same run ID. Never reset the clock.
4. Verify master-prompt SHA-256 and `START_CONTEXT_MANIFEST.json`. A short context summary is not a substitute for the full prompt.
5. Recover last fully implemented task, last fully verified task, in-progress task, exact in-progress substep, modified files, uncommitted diff, latest code epoch and next exact action.
6. Reopen the relevant source/code lines, reproduce only checks required to establish the resume point, then immediately continue in the same turn.
7. Preserve mathematical definitions, hypotheses, exact equations, source quotations and hashes, actual parent identities, provenance labels, acceptance conditions, counterexamples, failed approaches, test commands, output digests and reasons routes were rejected.
8. Do not tell the user that the assignment is complete because a checkpoint was written.

The immutable launch time and task cursor are durable state, not conversational recollection.

## 0.4 Every checkpoint must trigger more work

Each checkpoint must record: `run_id`; immutable start/deadline; wall time elapsed; research/implementation time; outage/wait time; `run_status=ACTIVE_NOT_COMPLETE`; repository HEAD and tree; last verified code epoch; last fully implemented/verified task IDs; active task and exact substep; next command/action; queue readiness frontier; dirty/staged changes; running build/test state; blockers and alternative ready tasks; prompt and source-manifest digests.

After writing the checkpoint, continue the next task immediately. Do not send a final response. Do not stop to ask the user whether to proceed.

## 0.5 Honest platform boundary

The user has specified Academia.edu Co-Scientist, not an ordinary short ChatGPT response. Use the actual long-horizon research/task capabilities exposed by that environment. The platform may support asynchronous task execution and persistent research context; inspect the available controls and use them. Do not assume undocumented details.

A prompt cannot override a hard service-level execution timeout or host termination. Do not fabricate uninterrupted execution if the platform truly kills the turn. But do not voluntarily end early, do not replace this with a second user-facing turn, and do not spend the research allocation on an unrelated external supervisor. If a hard platform stop occurs, preserve the exact resumable state and report the actual interruption truthfully. A normal checkpoint or context compaction is not a hard stop.

---

# 1. CURRENT BRANCH AND SESSION 127 STATE — REVALIDATE BEFORE WRITING

Preparation-time public state:

- Repository: `https://github.com/rakovpublic/algebraphysicsflows`
- Branch: `ccdr-derivation-audit`
- Public HEAD: `8fb47f7076646066ee80703988c39f6dc3367fe8`
- Parent: `dfa5083f10774e488159b1aa919a9a583e6865e8`
- Commit timestamp: `2026-12-31T09:22:51Z`
- Commit message: `upd`; inspect the actual tree/diff, not the message.
- Latest published research directory: `docs/audit/session127/`.

Fetch the branch at runtime. It may have advanced. Compare local and remote ancestry before touching files. Preserve all local S127 work, staged changes and uncommitted changes. Never force-push, hard reset or overwrite work whose provenance is unknown.

## 1.1 S127 completion status — do not misstate it

S127 `RUN_STATE.json` records:

- run ID: `SESSION127-20261230T221241Z`
- original start: `2026-12-30T22:12:41Z`
- original deadline: `2026-12-31T14:12:41Z`
- required duration: 57,600 elapsed seconds
- active seconds credited at checkpoint: `0` (a conservative lower bound because active intervals were not independently segmented; not proof that no work occurred)
- wall-clock elapsed at checkpoint: 5,603 seconds
- `requested_16h_completed=false`
- `continuity_interrupted=true`
- `run_status=ACTIVE_NOT_COMPLETE`
- `terminal=false`
- `continuation_required=true`
- `supervisor_status=UNAVAILABLE_FOR_AUTONOMOUS_AGENT_RESTART`
- `in_progress_task_id=T15747`
- last fully verified implementation task: T15746
- T15747 is scoped-verified only for the limited inventory and declared entropy-window control; its native producer task remains open
- physical Standard Model: `NOT_DERIVED`

S127 did not complete the sixteen-hour requirement. Do not retroactively credit time after its checkpoint. Do not relabel it complete. Session 128 starts a fresh immutable sixteen-hour allocation, while inheriting all S127 source findings, code, tests, receipts and unfinished work.

## 1.2 S127 files to read in full

Read at minimum:

- `docs/audit/session127/MASTER_PROMPT_ORIGINAL.md`
- `PREEXISTING_MASTER_PROMPT.md`
- `CONTROLLING_ADDENDUM_BEHAVIOUR_FIXED.md`
- `RUN_STATE.json`
- `START_CONTEXT_MANIFEST.json`
- `RUN_CHECKPOINT.md`
- `COMPACTION_RECOVERY.md`
- `CONTINUATION_CONTROLLER.md`
- `HANDOFF.md`
- `TASK_LEDGER.json`
- `TASK_QUEUE_RUN.json`
- `DEPENDENCIES.json`
- `PRIORITY_DECISIONS.md`
- `DECISIONS_APPLIED.md`
- `DERIVATION.md`
- `CONTINUATION_T15747.md`
- `VERIFICATION.md`
- `VERIFICATION_RESUMED.md`
- relevant `evidence/` files.

Do not rely solely on this summary.

## 1.3 S127 production changes and scientific scope

S127 added:

**`ResetStateCertificate.java`** — read-only `DeclaredLeafStatus` and `declaredLeafTransport()` that checks an already-addressed affine leaf against its own pre/post constraint certificate. It distinguishes absent leaf/module, anchor off the pre-locus, tangent direction leaving the pre-locus, unverified transport identity, and verified declared transport. It accepts no external point/inclusion/module that could replace the original parents. It does not create a native reset.

For an affine leaf `ℓ(t)=x₀+It` to lie in `Ax=b`, the exact criterion is:

\[
Ax_0=b,\qquad AI=0.
\]

Together with a supplied reset constraint identity this yields containment in the post-locus. It is a theorem about a declared affine leaf only.

**`SourceMechanismCertificate.java`** — extended `sourceCarrierInventory()` with `state_vector_field_present`, `balance_clock_conversion_admitted=false`, `stage_content_transport_pair_count`, and `local_entropy_balance_admitted=false`. This distinguishes actual vector-field/time-form/content slots from an admitted local entropy law and clock conversion.

**Tests** — `PolynomialResetContractTest` covers whole-leaf transport, anchor/direction distinction, serialization parent identity, field-transfer parent identity and non-native statuses. `Session102MechanismTest` tests that a declared nonautonomous field plus stage content pair does not produce local balance and that total entropy rate does not identify subwindow rates.

**Independent checker** — `tools/verify_session127.py` verifies the 4,096 original queue pointers, 2,207 inherited references, 99 historical records, exact rational polynomial leaf controls, conditional circle-reflection symmetry and negative controls, and declared entropy-window profiles. It does not read Java success flags.

## 1.4 S127 verification — separate epochs

- Earlier focused S127 checkpoint: 93 tests, zero failures/errors/skips.
- Resumed focused S127 checkpoint: 73 tests, zero failures/errors/skips, exit 0.
- These are separate runs, not additive.
- Full clean `groupimp`: no terminal result at checkpoint; not a pass.
- `testjson`: exit 0, no tests to run.
- CI: `CI_NOT_RUN`.
- Lean: `LEAN_NOT_RUN`.
- Toolchain: Temurin 17.0.21.1+2 and Maven 3.9.11; `groupimp` targets Java 8. A Java 8 runtime/API compatibility gate was not run.

Revalidate current code and test epochs. Never copy old counts into a new verification claim.

---

# 2. START SESSION 128 — IMMUTABLE RUN ID, CLOCK AND ARTIFACTS

At actual launch:

1. Create `docs/audit/session128/`.
2. Copy this prompt byte-for-byte to `docs/audit/session128/MASTER_PROMPT_ORIGINAL.md` and calculate its SHA-256.
3. Record UTC start, local offset-aware start, exact +16h deadline, run ID and monotonic origin if available.
4. Record local/remote HEADs, merge base, source tree, worktree, index, staged and uncommitted changes.
5. Create `RUN_STATE.json`, `ACTIVE_WORK_LOG.jsonl`, `START_CONTEXT_MANIFEST.json`, `TASK_LEDGER.json`, `TASK_QUEUE_RUN.json`, `DEPENDENCIES.json`, `PRIORITY_DECISIONS.md`, `DECISIONS_APPLIED.md`, `DERIVATION.md`, `VERIFICATION.md`, `RUN_CHECKPOINT.md`, `HANDOFF.md`, and `COMPACTION_RECOVERY.md`.
6. Preserve S127 material unchanged as prior evidence.
7. Make a minimal first checkpoint, then execute the first task. Do not spend the opening hours on planning documents.

Use this schema as a guide and populate from actual evidence:

```json
{
  "session": 128,
  "run_id": "SESSION128-<launch-utc>",
  "repository": "rakovpublic/algebraphysicsflows",
  "branch": "ccdr-derivation-audit",
  "run_started_at_utc": "<immutable>",
  "run_started_at_local": "<offset-aware>",
  "run_deadline_at_utc": "<launch plus 16 hours>",
  "required_wall_clock_seconds": 57600,
  "wall_clock_elapsed_seconds": 0,
  "research_active_seconds": 0,
  "mount_outage_seconds": 0,
  "compaction_recovery_seconds": 0,
  "same_chat_turn_required": true,
  "turn_completed": false,
  "run_status": "ACTIVE_NOT_COMPLETE",
  "terminal": false,
  "continuation_required": true,
  "starting_remote_head": "<verified>",
  "starting_local_head": "<verified>",
  "last_fully_implemented_task_id": "T15746",
  "last_fully_verified_task_id": "T15746",
  "in_progress_task_id": "T15747",
  "in_progress_substep": "Resume the source-wide spatial-window/measure/clock-to-slice search from HANDOFF.md.",
  "physical_standard_model": "NOT_DERIVED"
}
```

Do not copy sample values if the actual checkout shows a newer state. A new Session 128 run gets its own clock. It does not reuse S127's failed clock.

---

# 3. THE 4,096-ITEM OBLIGATION QUEUE — EXECUTE IT, DO NOT MERELY RECONCILE IT

The authoritative original allocation is `docs/audit/session120/SESSION120_TASK_LEDGER.json` with expected SHA-256:

`e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`

It contains 4,096 individually materialized original obligation rows, IDs T11540 through T15635, at `/initial_obligations/0` through `/initial_obligations/4095`.

The last checked source status distribution was:

- 3,901 `NOT_EXECUTED_NO_COMPLETION_CLAIM`
- 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`
- 3 `SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`

These sum to 4,096. S127 individually classified four related original rows, leaving 4,092 untriaged; zero original physical obligations were closed.

The separate inherited source-reference index contains 2,207 entries. It is not an additional 2,207 tasks. S127 reconciled 99 historical continuation records through T15737. Reverify all hashes, row IDs, pointers and counts at runtime.

## 3.1 Queue preservation rules

- Preserve source ledger bytes and source hash.
- Preserve original IDs, wording, clauses, targets, programs, residuals, source pointers, original statuses and acceptance contracts.
- Preserve the 2,207 inherited references separately, including their original source hashes and JSON pointers.
- Preserve historical continuation records; never renumber them.
- Maintain exact continuation-to-original crosswalks, with a reason for each link. A crosswalk is not closure.
- Close an original obligation only when its own acceptance contract is fully satisfied and independently verified.
- A lemma, comparator, conditional theorem, test, source inventory or certificate may support an original row without closing it.
- Do not convert historical dependency ranges into a DAG without deriving each edge.
- Do not mark all 4,096 rows independently executable. `RECOVERED_STATIC_NOT_EXECUTABLE_BY_DEFAULT` means the obligation rows are reconstructed; readiness must still be classified.
- The user requires task-queue execution for all sixteen hours. Keep selecting, implementing, verifying and reprioritizing ready obligations throughout the run. Do not stop when the first two continuation tasks are exhausted.

## 3.2 Required task loop

For each task:

1. Select the highest-value genuinely ready obligation based on the live dependency graph and scientific leverage, not numeric order alone.
2. Read its original row and full clause acceptance contract.
3. Search prior derivations, author decisions, existing code, certificates, failed approaches and source evidence.
4. Write the exact missing acceptance conditions.
5. Implement the smallest valid production increment using the canonical architecture, or produce a rigorous mathematical/source result where code is not justified.
6. Add positive, negative, boundary, mutation, provenance and adversarial controls.
7. Run independent exact verification.
8. Update continuation state and source crosswalk without overclaiming closure.
9. Recompute dependencies and priorities. New discoveries must alter downstream strategy when justified.
10. Commit a coherent verified increment where safe; immediately select the next ready task.

Every blocked task must produce a precise blocker with evidence and at least one alternative ready queue task. Keep moving.

## 3.3 T15747 and new IDs

T15747 remains open for native local-balance source discovery. Resume it first; do not skip or pretend complete. Its narrow inventory/counterexample scope is already recorded; do not repeat those exact tests without new reason.

Once T15747's current scoped source cut is recorded, allocate T15748 and upward for new continuation tasks. Continue T15747 only if a specific unresolved substep or new source evidence justifies it. If it remains source-audit-limited, preserve that status and execute another ready original obligation. Never renumber any older task.

---

# 4. CCDR INVARIANTS AND AUTHOR-DECISION GOVERNANCE

## 4.1 Hard core invariant

Preserve the authorized CCDR core:

- local asynchronous evolution;
- one-dimension-at-a-time dimensional reduction;
- local saturation `χ_D^sat → 1`;
- sequential local cascade;
- no simultaneous/global collapse as a substitute;
- no imported global clock for convenience;
- no oscillating crystallization/time-crystal replacement;
- saturation is not rank-one purity (AD-1).

The fold address in CCDR §3.7 is geometric completion only. “One line per star” remains correspondence until its actual map is proved. Stream T remains `N_PRESCRIBED_ONLY`; do not invent or leak rates/numbers into physics gates.

## 4.2 Nine foundations

Keep all paths visible:

- P1 — CDT–DA/O
- P2 — CST–DA/O
- P3 — CFS–DA/O
- P4 — CDT–Two-Tier
- P5 — CST–Two-Tier
- P6 — CFS–Two-Tier (frozen)
- P7 — CDT–EJP
- P8 — CST–EJP
- P9 — CFS–EJP

P7 is the strongest current structural route, not a license to ignore a cheaper valid P1/P8/P9 result. Cross-path transfer requires an actual verified map preserving algebra, grading, carrier, source provenance and physical meaning. Similar names or equal dimensions are not maps.

## 4.3 Author decisions — preserve distinctions

Load the live author-decision register and reconcile newer decisions. The following are the last recorded statuses:

- AD-85: strict algebra/Lorentz clause separate from SPLIT_ALL; STRICT must not be silently weakened.
- AD-92: local fold orientation datum, not a global physical orientation law.
- AD-93: Q* cascade premises remain conditional.
- AD-94: STRICT governs; SPLIT_ALL remains a separate comparator.
- AD-95: fold-reflection transport remains ruled out in its scoped setting.
- AD-96: frame-free history carrier is required before an equivariant family index.
- AD-97: NOT YET; no new premise adopted.
- AD-150: fixed `(A,J)`, `n>0` bound unchanged.
- AD-224: least occupancy remains governing; no shortest-axis replacement or matter-to-entropy substitution.
- AD-225/226: conditional KK scope and sequential cascade remain separate from a proved native reset rank.
- AD-227: fixed-atlas reconciliation required; do not repair by redefining the atlas.
- AD-228: report both sibling alternatives; adopt neither by convenience.
- AD-229: no imported E8 induction.
- AD-230: no native update-law adoption.
- AD-231: no spectral-flag premise adoption.
- AD-232: no universal transporter.
- AD-233/234: controlled theory revision may be explored only while preserving the original failure and not smuggling new premises.
- AD-235: subgroup chain requires exact audit.
- AD-236: a three-direction assertion is not a family theorem.
- AD-237: no metric/tensor promotion without provenance.

X1a and X3 remain provisional; X4 adopted; X11/X15/X19 scoped native resolutions; X23a.P7 is bound to the author definition with A1 separate. Do not adopt D_FOLD, H_UNIQUE, P_KN_DEG, ISO_CARRIER, S3 or any other unadopted physical premise without an explicit author decision.

## 4.4 P7 gates remain separate

- fixed full P7 atlas: `UNREPAIRED 15:0 / DNT`;
- AD-150:
  \[
  12n \leq \operatorname{rank}_{\mathbb C}(L+R-LR) \leq 24n < 32n;
  \]
  original fixed-`(A,J)`, `n>0` bound retained, equipment not eliminated;
- AD-229 induction unproved;
- completed-S-only equipment elimination unproved.

Do not combine these into one generic blocker or claim a different foundation path works without its exact map.

---

# 5. IMMEDIATE FRONTIER — T15747 LOCAL BALANCE, ENTROPY AND WINDOW PRODUCER

## 5.1 Execute the exact next search

S127 `HANDOFF.md` says the next action is:

```bash
git grep -n -i -E 'spatial.*(window|measure)|clock.*slice|entropy.*flux' -- groupimp/src/main/java
```

Run this first, then follow all relevant results into producer classes, registered operations, MathTool dispatch, typed-flow nodes, source parents and tests. Search the entire repository and source material—not only the first file returned by grep.

## 5.2 What has already been established; do not repeat without reason

S127 T15747 has established these scoped facts:

- CCDR §1.1 gives a slice entropy decomposition and capacity.
- CCDR §3.1 writes a spacetime integration element containing `dt`, but the inspected source does not specify integration limits, normalization or a proven conversion to the slice measure.
- Synthesis §9.3 gives ordering `dτ>0`, but no map from that variable to local time of a moving addressed spatial state.
- CCDR §2.1 gives `dρ_vac/dt = −dρ_matter/dt`, an energy-exchange row, not a local entropy/content balance.
- CCDR §3.6 gives constrained variational conditions at fixed entropy and flux, not moving-window evolution, local production, boundary velocity or local clock.
- Describing `ρ_matter` in entropic units does not justify substituting an independent `ρ_entropy` variable.
- `FoldEventTheory.ccdrI3` supplies declared extents and fixture `c/A(L)`, but the audited instance has no vector field, `TimeForm.NONE`, and no `(f_i,γ_i)` stage pairs.
- `SourceMechanismCertificate` exposes a conditional moving-domain/Reynolds identity, not the state-to-balance projection.
- `CDTSimplicialSlab` supplies integer slice labels/incidence for a supplied triangulation, but no proven source-parent map from I3 and no subwindow entropy budget.
- `temporal-order-64` provides temporal ordering/correlation, not clock-to-window entropy transport.
- Proper-time Kasner belongs to a separate comparison carrier, not a proven bridge into I3.

The exact declared rational counterexample uses fixed measure on `[0,1]`, stationary left-half window, zero flux and fixed capacity. The production profiles `σ₁(x)=1−x` and `σ₂(x)=x` have the same total rate and initial total history but left-window rates `3/8` and `1/8`, yielding first-hit times `4/3` and `4`. This proves a declared model's local-window non-identifiability when only the total production is known. It is not a pair of CCDR solutions and not a global CCDR no-go.

## 5.3 What must be found for a native mechanism

Locate one source-native construction on one addressed state/event parent that jointly provides:

1. a spatial slice/local domain;
2. spatial measure or volume form;
3. selected subwindow/admissible local region;
4. local clock parameter and conversion law;
5. source-defined entropy/content density;
6. spatially resolved production and flux;
7. moving-boundary velocity or a source-defined stationary-window rule;
8. capacity/threshold functional;
9. evolution/balance equation;
10. hypotheses for forward invariance and a well-defined first-hit event.

A list of separate declared fields is not a joint law. A declared clock plus content pairs is not a physical producer. The objects must share parent identity and compatible provenance.

Search all relevant CCDR/Synthesis equations, appendices, older drafts, source quotations, notebooks, RVM/bulk sections, local foliation, local reduction, boundary terms, covariant balances, source variational principles and historical rejected approaches. Search forgotten decisions and code paths that are not mentioned by the current handoff.

## 5.4 Competing research routes

Treat these as hypotheses to investigate, not assumptions:

**A. Local covariant balance.** Search for a native current, stress/entropy tensor, continuity equation, divergence law or source equation. Integrate over an addressed moving subdomain only when measure, flux, production and clock are actually supplied. Prove positivity, conservation, boundary flux, foliation dependence and normalization.

**B. State-derived spatial window.** Determine whether a window/section/domain is generated by the same source state. Test the least-occupancy rule while preserving AD-224. Separate geometry-selected and entropy-selected windows.

**C. Discrete foliation.** Determine whether CDT incidence/slices induce an actual state-bound local clock and subwindow measure, with a verified functor from the I3 carrier. Otherwise keep it as a separate comparator.

**D. Variational/Noether route.** Re-examine fixed-entropy/fixed-flux variational principles for a complete action, boundary terms, Euler–Lagrange or Noether identity. Do not infer time evolution from static stationarity alone.

**E. RVM/bulk-to-leaf route.** Search for a full higher-dimensional RVM equation of state or a source-native relation producing local time, measure and entropy on the same addressed region. An epoch-radius relation alone is insufficient.

**F. History-dependent event.** Investigate whether first hit is intrinsically path-dependent. Build a history carrier only from actual source transitions; establish existence, composition, source preservation and uniqueness without importing a global clock.

**G. Non-measure trigger.** If no native entropy measure exists, test whether another source-native local saturation observable forces an asynchronous one-axis event without importing rates or violating the CCDR core.

**H. Cross-foundation shortcut.** Explore P1/P8/P9 or other non-frozen paths for a source parent and exact map. P6 remains frozen. Cross-path reuse is allowed only after an exact structure-preserving map.

For every route, record source support, hypotheses, missing equations, code objects, proof obligations, potential leverage and falsifiers. Stop repeating a route once evidence makes it unproductive; preserve the reason and pivot.

## 5.5 Reopen T15746 only on genuine new source evidence

T15746 proves a declared affine-leaf transport criterion. The native common origin/embedding and joint addressed pre/post constraint/reset-field producer remain missing.

Reopen only if a new equation/object supplies on the same actual event state: origin, signed spatial embedding, pre/post constraints, reset map/differential, and transport of geometry, matter, Weyl, gauge, content, constraints, orientation and labelled fields. Equal points, hashes, region names, dimensions or declared certificate provenance do not suffice. Never promote `VERIFIED_DECLARED_TRANSPORT` to native reset.

---

# 6. COMPLETE THE DOWNSTREAM STRUCTURAL / ALGEBRAIC STANDARD MODEL WHERE EVIDENCE ALLOWS

The native mechanism is a critical path, not the only allowed workstream. Parallelize independent work through Co-Scientist's actual specialist/task features when available. The objective is to complete every derivation that authorized premises support and sharply delimit the rest.

## 6.1 Native event-to-operator chain

Attempt or rigorously delimit:

`native local source state → balance/selection → asynchronous one-axis event → complete addressed reset/physical leaf → native labelled spinor/source endpoint → selected local jet → forced pairing/operator`.

For every arrow prove actual source/target types, common parent identity, provenance, existence, uniqueness or exact ambiguity, composition, constraint/field preservation, and an independent test/certificate. Do not build downstream arrows from declared comparators if upstream native objects are absent. Continue independent queue tasks that do not depend on the blocked chain.

## 6.2 Structural algebra and gauge carrier

Re-audit and advance the exact algebraic chain: A1 local edge, Peirce/Jordan decomposition, Spin/Jordan source carriers, stabilizers, commutants, isotropic subspaces, extension maps, gauge structures and representation-theoretic classification.

Keep distinct: local tangent representations; stabilizers of marked physical carriers; raw-ray stabilizers; diagonal/global stabilizers; Lie algebra versus global group; declared representation versus source-derived physical action.

A local A1 edge with isotropic five-spaces intersecting in dimension three has supported scoped su(3)+su(2)+u(1)-type algebraic outputs and local 16-state bookkeeping including `νc`, Y lattice, chirality and algebraic anomaly checks. This is not yet proof of the physical gauge group, charges or physical Standard Model representation. Revalidate the exact S88–S127 code/proof state.

Do not hardcode expected SU(3), SU(2), U(1), hypercharges, family count, target dimensions or representation multiplicities into production inputs.

## 6.3 Hypercharge, matter, chirality and families

Derive charge quantization/hypercharge uniquely from source carriers and admissible representation maps; exclude alternatives under the same hypotheses. Derive matter field roles, chirality, conjugation, reality and grading from native source maps. Distinguish right-handed-neutrino bookkeeping from a proved physical field.

For families, honor AD-96: frame-free history carrier before equivariant index. Do not infer three families from three directions, basis choice, history multiplicity or degeneracy. Prove carrier, action and index first.

## 6.4 Higgs, interactions, neutrinos and dynamics

Investigate the actual origin of Higgs representation/doublet, scalar potential, symmetry breaking, Yukawas, neutrino Dirac/Majorana structure, gauge interactions, covariant derivatives, kinetic terms, normalization, couplings and bulk-to-leaf compactification. An isolated quotient-invariant Hermitian form is not a selected physical kinetic operator. A parameter family is not a unique action.

## 6.5 Anomalies, Lorentz and continuum

Separate algebraic anomaly identities from physical anomaly cancellation. Derive the complete physical chiral spectrum and multiplicities before physical anomaly claims. Investigate Lorentz signature, spin structure, locality, continuum limit, local gauge principle and field dynamics. Finite-dimensional covariance is not by itself continuum Lorentz invariance or physical spacetime.

## 6.6 Predictions and falsifiability

Only after a defined physical theory/dynamics exists, revisit collider/telescope predictions, neutrino channels, DES dark-matter channel and other falsifiable outputs. Preserve the requirement for dozens of independent predictions, but do not manufacture numerical predictions from unadopted rates or calibration parameters. Each prediction needs derivation, parameters, uncertainty, observable, discriminating alternative and test channel. Label upstream-conditional predictions as conditional.

---

# 7. CREATIVE SEARCH, SHORTCUTS AND ADAPTIVE REPRIORITIZATION

The user authorizes a broad, autonomous search for overlooked decisions, mathematical shortcuts and better strategies. Be creative without weakening proof standards.

## 7.1 Search the whole record

Search all `docs/audit/` history, all nine path directories, source packs, author-decision JSON/MD, extension registers, scenario matrices, algebra builders, concrete operations, MathTool dispatch, typed graphs, failed certificates, exact rational controls, old branches/commits if accessible, CCDR and Synthesis versions, quotations and hashes, notebooks and earlier agent outputs.

Look for a decision that already resolves a blocker, a source equation implemented but not wired, a registered operation under another name, an exact lemma discharging multiple original rows, or a genuinely structure-preserving cross-path map.

## 7.2 Exact mathematical shortcuts allowed

Use universal identities, rank-nullity, exact sequences, functoriality, invariant theory, orbit-stabilizer, commutant/centralizer arguments, exact rational linear algebra, sparse solvers, polynomial identity certificates with proved degree bounds, representation classification after source hypotheses, symmetry/equivariance reduction with a completeness proof, and rigorous obstructions that prune branches.

For every shortcut, prove equivalence to original acceptance conditions. Do not use dimension matching, target fitting or anticipated SM values as proof.

## 7.3 Dynamic strategy changes

After every meaningful result:

1. update dependencies;
2. identify newly ready/blocked obligations;
3. rank ready items by expected scientific leverage rather than coding convenience;
4. change workstream when evidence improves another route's prospects;
5. preserve the previous route's result and failure evidence;
6. document the exact downstream consequence.

Do not repeat failed searches. Do not leave easy ready ★ tasks idle. Do not replace precise statuses with generic “more research needed.”

## 7.4 Adversarial independent review

Use actual Co-Scientist specialist/review agents if exposed. Split roles when supported: source-provenance auditor; algebra/representation theorist; local dynamics/balance analyst; code architecture reviewer; independent exact verifier; counterexample hunter. Require negative-case and disagreement searches. Another agent repeating the same claim is not independent verification.

---

# 8. MANDATORY SOFTWARE ARCHITECTURE

Production architecture remains:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

Use existing `CCDRFinitePathAlgebra` and concrete builders; extend `CCDRSession120Operations.Structural` or the current owning operation registry; wire typed results through `Session107TypedGraph` or its current canonical successor; use MathTool dispatch and established typed operation/result contracts; extend existing scenario matrix, extension registers and tests in their canonical locations.

Do not create a parallel engine, wrapper-only pseudo implementation, docs-only fake, duplicate registry, duplicate MathTool, or unrelated task framework. Do not replace the local asynchronous one-axis CCDR mechanism. Do not insert hardcoded SM targets.

Build the smallest valid vertical slice from algebra through concrete registered operation to typed flow and tests. If the source does not derive the object, expose a scoped missing-producer status rather than fabricating it.

---

# 9. JAVA TOOLCHAIN, TESTING AND EXACT EVIDENCE

## 9.1 Maven is authoritative

Use the actual module POM and toolchain setup:

```bash
source tools/java-env.sh
mvn -B -ntp -f groupimp/pom.xml clean test
```

There is no root Maven reactor; do not select a nonexistent root reactor. Verify Java and Maven versions. The previously observed toolchain was Temurin 17.0.21.1+2 and Maven 3.9.11; `groupimp` targets Java 8. Do not use manual `javac` as a replacement for Maven. If resource constraints require focused tests first, run those and then attempt clean full `groupimp` with resource-aware settings. Report only terminal evidence.

Run `testjson` separately and state whether tests exist. Run Python exact verifiers independently. Lean is only a certificate checker, not an alternative implementation engine.

## 9.2 Evidence required for every task

Retain exact code/commit/tree, source hashes and pointers, equations and hypotheses, provenance and parent identities, original acceptance contract, positive/negative/boundary/mutation controls, focused and full Maven commands/results, independent verifier source/receipt hashes, reproducible failures, and exact scope/non-claims.

Use rational arithmetic where possible. Independent verification must not simply read Java success flags. Include corruption controls for wrong coefficients, parent, sign, dimension, direction, provenance, or boundary condition.

## 9.3 Full-suite truthfulness

Distinguish focused Maven pass; full clean module pass with terminal exit and reports; interrupted/no-terminal run; `testjson` with zero tests; CI not run; Lean not run. Do not aggregate counts from different code epochs or separate runs. A running Maven process at checkpoint is not a completed pass. Maven is a test runner, not a research agent.

---

# 10. SIXTEEN-HOUR WORK CADENCE — PHASES ARE NOT STOP CONDITIONS

Use the whole sixteen-hour same-turn allocation. This cadence guides priorities and does not create early stopping gates.

**Initial:** fetch/verify branch; inspect S127 run state and handoff; create S128 clock and artifacts; restore toolchain; replay S127 exact queue verifier; immediately resume T15747.

**Early:** execute source-wide search for spatial window/measure, clock-to-slice, entropy flux/production and source parent; inspect all relevant old drafts/decisions/code; compare covariant, discrete, variational, RVM, history-first and non-measure routes; derive new exact results; pivot to independent ready queue tasks if blocked.

**Middle:** execute high-leverage ready original obligations; advance structural algebra independently; inspect all nine paths and maps; implement supported production vertical slices; add exact tests and independent receipts; update dependencies after discoveries.

**Late:** attempt to join native state/balance/selection/reset/event/endpoint/operator chain if source evidence permits; pursue newly viable alternate paths; perform adversarial review; reconcile decisions; run clean Maven and independent checks; commit/push safe increments.

**At deadline only:** stop starting major new code; classify in-progress work; final verification; reconcile queue/dependency graph; write exact handoff; report start/deadline, wall/active/outage time, code epoch, outcomes and limitations. Set `COMPLETE` only if the sixteen-hour single-turn wall-clock requirement was actually met and final audit completed.

If one phase finishes early, continue to the next queue item. No phase boundary is a stopping point.

---

# 11. FINAL OUTPUTS AND FINAL REPORT

Persist:

- `MASTER_PROMPT_ORIGINAL.md` (immutable)
- `RUN_STATE.json`
- `ACTIVE_WORK_LOG.jsonl`
- `START_CONTEXT_MANIFEST.json`
- `TASK_LEDGER.json`
- `TASK_QUEUE_RUN.json`
- `DEPENDENCIES.json`
- `PRIORITY_DECISIONS.md`
- `DECISIONS_APPLIED.md`
- `DERIVATION.md`
- `VERIFICATION.md`
- `RUN_CHECKPOINT.md`
- `HANDOFF.md`
- `COMPACTION_RECOVERY.md`
- `evidence/` with exact receipts and independent checks
- all production code/tests/toolchain scripts changed in this session.

If Co-Scientist supports ZIP export, create a self-contained S128 result ZIP with session artifacts, code changes or a reproducible patch, verifier scripts, receipts, logs and build instructions. Do not claim export or push unless it succeeded and was verified. Exclude secrets and unnecessary caches.

Final report must state:

1. immutable start/deadline and whether one-turn 16-hour run completed;
2. wall-clock, research/implementation and outage time separately;
3. starting/ending HEAD and code tree;
4. tasks implemented and independently verified;
5. original queue rows triaged/closed with source evidence; inherited references separately;
6. mathematical results, assumptions and scope;
7. physical SM components derived versus conditional/not derived;
8. focused/full Maven, testjson, CI and Lean status;
9. author decisions adopted/not adopted and proposals requiring author decision;
10. remaining blockers and exact next task if physical SM remains incomplete;
11. artifact/ZIP location and verified push status.

Do not represent a scoped conditional result as a complete physical Standard Model.

---

# 12. SCIENTIFIC ACCEPTANCE BAR

A component counts as derived only if its source, definitions, assumptions, uniqueness, representation/field identification, dynamics where applicable, and independent verification are explicit.

Use statuses consistently:

- `DERIVED`: follows from authorized premises with all required maps/provenance and exact verification.
- `CONDITIONAL`: theorem follows only under named premises that remain conditional or unadopted.
- `SCOPED_OBSTRUCTION`: precise obstruction/underdetermination under stated assumptions.
- `UNDERDETERMINED`: source does not select a unique result; name the missing information.
- `NOT_DERIVED`: no valid derivation established.
- `NOT_RUN` / `NO_TERMINAL_RESULT`: evidence was not completed.
- `ADOPTED` / `NOT_ADOPTED`: only actual author decisions.

Software implementation status is not scientific derivation status. A test proves only its asserted contract. A certificate may verify a supplied declaration without deriving that input from CCDR. Optimize for correctness, not inflated closure count.

---

# 13. EXECUTE NOW — DO NOT RETURN A PLAN

Begin by checking the actual branch HEAD and workspace state. Read the entire S127 run state, handoff, compaction recovery, queue, dependency graph, derivation and verification files. Verify hashes and reproduce the exact queue checker. Confirm that S127 remains `ACTIVE_NOT_COMPLETE` and that its physical SM status is `NOT_DERIVED`.

Then immediately run:

```bash
git grep -n -i -E 'spatial.*(window|measure)|clock.*slice|entropy.*flux' -- groupimp/src/main/java
```

Trace every useful result through the actual source producer, registered operation, MathTool path, typed graph, parent identity and tests. Search the full repository and original source material for alternate mechanisms. Do not stop after finding a second reason why already-inspected equations are incomplete.

Continue the 4,096-row obligation queue throughout the entire sixteen-hour allocation. Use Academia.edu Co-Scientist's available native asynchronous/research orchestration and context recovery. Keep the same original clock, run ID and same logical chat turn through normal tool calls and compactions. A failed mount triggers retry and independent work, not assignment termination. A successful checkpoint triggers the next task, not a final answer.

**Do not answer with a plan. Execute the research and implementation. Do not end the Co-Scientist turn before the sixteen-hour deadline.**
