# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 76 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9

**Focus:** Native P7 bosonic dynamics (action provenance, purity/admissibility vacuum conditions, kinetic terms, \(\kappa\), \(\mu^2\), orientation and Hessians); transporter-torsor geometry and the separate derivation of gauge links (S10); the exact anti-splitting test and alternative carriers for S11 scenario A; deferred Yukawa, global-group and family-route work.

- **Repository:** https://github.com/rakovpublic/algebraphysicsflows
- **Branch:** `ccdr-derivation-audit`
- **Expected input HEAD:** `ef086728a1b34a1ec28bb0b7097f4746e57461f7` (short SHA `ef08672`), parent `55cbaaf`
- **Previous session:** Session 75, tasks T3811–T3980
- **Previous task pointer:** T3981
- **Session 76 allocation:** T3981–T4150, exactly 170 tasks
- **Paths in scope:** P1, P7, P8, P9; P2–P6 remain frozen
- **Strategy context:** session 3 of 5. The original S76 emphasis was S10 + gauge dynamics. The session is widened to the P7 bosonic action because Session 75 left \(\kappa\), \(\mu^2\), vacuum orientation, Hessians and kinetic signs blocked by the absence of a native selector–\(\phi\) action.
- **Primary objective:** a rigorous algebraic / structural Standard Model derivation, with assumptions, dependencies, falsifications and unresolved gaps explicit.

---

## 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and derivation session, not a documentation-only session. Preserve mathematical honesty even when the result is negative.

The sequence is binding:

1. Reconcile Session 75, recover the missing audit evidence and history if available, and commit the exact Session 76 prompt, author decisions and pre-registration package before evaluating any new action, carrier or selection principle.
2. Complete Block B. **Every Block B ★ task T3996–T4005 must reach a status other than OPEN before writing implementation code for Blocks C–G.** A scoped no-go or exact blocker is a valid non-OPEN outcome; silently omitting a ★ task is a session defect.
3. Complete Block C by distinguishing native transporter-torsor geometry from the additional choices needed for link sections, a connection, curvature and gauge dynamics.
4. Complete Block D using the full operator class and coefficient domain. Do not assume the anti-splitting claim; attempt to falsify it.
5. Complete the deferred S8/S2 and family tasks, reconciling existing earlier results before repeating searches.
6. Complete Block H regardless of how much of the physics succeeds.

A successful STRUCT result never promotes an N-gate. A result matching the comparator is not, by itself, a derivation.

### 0.1 Scientific status and verdict vocabulary

The baseline remains **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths; N-gates 0/54**, unless new evidence actually changes those results.

Task-record verdicts form this closed enum:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- `NO_GO` must include `UNDERDETERMINED` or `NO_GO_SCOPED` and its exact scope.
- `CONDITIONAL` must include `CONDITIONAL_ON[...]` with named dependencies.
- `FALSIFIED` must name the exact principle / functional, domain, configuration family and scope tested. Falsifying one principle does not falsify an entire path.
- `UNDERDETERMINED` is valid only after the path's own action or structure has been applied over the stated domain and the remaining non-uniqueness is demonstrated. Missing implementation, missing artifacts or lack of budget is not underdetermination.
- `BLOCKED_WITH_EXACT_REASON` is for a missing input, unavailable artifact, unimplemented prerequisite or resource limit. State the exact missing item and next dependency.
- `OPEN` means not resolved and not adequately tested. A ★ task may not be left OPEN without declaring a session defect.
- Never use `UNKNOWN`.

Keep three status systems separate:

1. **Task verdicts:** the enum above.
2. **STRUCT component statuses:** `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO`, `OPEN`.
3. **Adoption states:** extension-register values controlled only by the author.

Do not put `NATIVE` or `ORBIT_INVARIANT` into the task-verdict enum. Computation does not change an adoption state; only an explicit author decision may do so.

### 0.2 Framework architecture and evidence

The required pipeline is:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

Extend the existing implementation; do not create a parallel engine, duplicate framework or wrapper-only result. Reuse and extend, as applicable:

- `Session75BlockB`, `Session75S11`, `Session75Families`, `Session75Whitney`, `Session75StructGate`, `Session75TypedGraph`;
- Session 73–74 classes and the Session 63/68 Whitney-cochain machinery;
- Session 70–72 Jordan classes;
- `ExceptionalJordanPairAlgebra`;
- `CCDRFinitePathAlgebra`;
- `DAOModuleFlow`.

Use `Session76*` classes and registered `*-76` operations for new work. Do not rewrite historical `Session75*` evidence to make it agree with a later interpretation.

Every **new executable mathematical result** must have a registered `*-76` operation, typed flow, focused test, task record and independent Python check. Administrative / provenance tasks instead require a reproducible artifact or check and a task record; do not create dummy mathematical operations to satisfy a checklist.

No hardcoded Standard Model matrices, charges, representations, masses, mixing angles or target group dimensions. The comparator is read only by the STRUCT gate's comparator method. Witnesses are computed from native inputs and mutation tests must remain active.

### 0.3 Path independence and attribution

- P1 ↔ P7 interact only via `MAP.CDT_dynamics→P7`.
- SHARED results enter a path only via `MAP.SHARED→Pk`.
- P1 and EJP content are identified only through a proved bridge (Block G).
- P7, P8 and P9 count as distinct evidence only where their own data enters the gate inputs: cone constraint, interpolation, bosonic action, fermionic carrier and/or link data.
- A result established in a conditional torsor / link model must not be inserted into the P7 native baseline without the required MAP and dependency tags.

### 0.4 CCDR hard core

The hard core is local asynchronous dimensional reduction, one dimension at a time, with \(\chi_D^{sat}\to1\). No time crystals, oscillating crystallisation or global collapse. No extension modifies this hard core.

Session 75 explicitly found that the repository's saturation quantity does **not** imply rank-one purity. Session 76 may derive a new dynamical purity condition from an action, but must not retrospectively redefine saturation or claim that the old implication was proved.

### 0.5 Geometric hypotheses

- Hypersphere, compactification and parent dimension remain hypotheses or symbolic.
- 3→2 is a conjectural target.
- The `SpatialDimensionBridge` contract binds the "three lines" family route.
- Local star stabilisers in Session 75 glue as a conjugacy class / groupoid, not automatically as one global fixed copy of \(g''\).

### 0.6 Extension register v11

Carry the Session 75 adoption state without silent changes:

- `X1a PROVISIONAL`, `X3 PROVISIONAL` (\(\alpha>7/12\)), `X4 ADOPTED`.
- `X23a.P7 AUTHOR_DEFINITION` (AD-2).
- `NATIVE_RESOLUTION: X11, X15, X19`.
- `NONE`: all other extensions, including `X22.Pk`, `X23b.Pk`, `X24.P1`, `X25`, `X10-SEL` and new `X26.P7`.

`X26.P7` records every sign / nonzero / zero choice that the native P7 bosonic construction fails to determine (including purity coefficient \(\gamma\), edge-admissibility coefficient, portal coefficient \(\kappa\), \(\mu^2\), orientation and any independent mixed-coupling signs). X26 is not a license to select a convenient sign: it is a register of unresolved data.

Carry AD-7 consolidation:

- X13 is a representative convention within the transitive \(G_2\) orbit.
- X10 is a representative convention only; X10-SEL (native frame selection) stays open.
- X8 is a historical alias / topological-index subproblem under X16.P1.
- X9 and Y1 are frozen for the current scope, but remain requirements for compactification consistency and physical N5 analysis.
- X1b is symbolic; no phase / critical trajectory is selected.
- X7b is physical B−L breaking, not a convention; it remains NONE.
- X2 is not adopted; M0/M1/G1 are symbolic alternatives only.

Only the author changes adoption states. Derive, do not select. Implication edges are structural facts, not adoptions.

### 0.7 STRUCT gate (unchanged definition, binding)

S1–S11 are exactly as defined in Sessions 71–73, with native witnesses. Component statuses are `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO`, `OPEN`. Gate-definition questions remain labelled author scenarios and cannot be smuggled into native evidence.

`ORBIT_INVARIANT` requires: (i) a single orbit; (ii) equivariant invariants; and (iii) a native orbit-type / relation selection. Record `MICHEL_CRITICAL`, `ORBIT_INVARIANT` and `NATIVELY_SELECTED` separately.

### 0.8 Pre-registration, ancestry and delivery

Use a strict two-commit protocol on top of the exact input HEAD `ef08672`. The order is important:

**Before Commit 1:** inspect and recover prior artifacts; perform repository hygiene (remove tracked pax metadata, restore `.gitattributes` and executable modes); prepare the prompt, author-decision JSON, principle files and ledger. These are setup / provenance operations, not Session 76 mathematical evaluations. Do not write implementation code or evaluate Session 76 candidates.

**Commit 1 — preregistration (strict ancestor of all result code and computations):** create this only after T3982–T3987 have prepared the package. It contains the verbatim prompt at `docs/prompts/SESSION76_PROMPT_T3981-T4150.md`, canonical `docs/audit/AUTHOR_DECISIONS_S76.json`, the principle definitions / hypotheses for PR-ACT-1 and PR-DT-7 (and candidate PR-DT-8a / PR-DT-8b alternatives), the immutable pre-registration ledger, and the limited hygiene / metadata repair required to make a clean archive. It contains no evaluated Session 76 results, computed minima, selected signs, vacuum results, carrier verdicts or result-dependent implementation code. The prompt and decision JSON are administrative parts of this prereg commit; the principle files and ledger are its scientific pre-registration contents. T3987 is the commit-creation checkpoint.

**Commit 2 — results:** all Session 76 implementation, calculations, tests, errata, reports and evidence. Every selection / sign / vacuum verdict cites the exact hash of its pre-registration input and the strict-ancestor prereg commit.

Do not evaluate competing configurations, minima, regulator choices, portal signs, carrier decompositions or alternative link sections before Commit 1. Existing Session 75 evidence may be inspected to define tests and reproduce the baseline, but not to preselect a new Session 76 result.

Delivery:

- `git status --porcelain` must be empty before bundling; every new deliverable must be committed, including all of `docs/audit/` and evidence.
- Primary bundle: `git bundle create session76.bundle ef08672..HEAD` with the Session 74/75 provenance refs reachable. Verify it with `git bundle verify` and `git bundle list-heads`.
- Fallback: ZIP of all files plus `docs/audit/UPLOAD_CHECKLIST.md` and the upload manifest. State clearly that a source ZIP does not preserve Git ancestry.
- The author imports with `git fetch session76.bundle HEAD:session76` (or the exact ref named by `git bundle list-heads`); provide the precise command that matches the created bundle.
- Session 74 and Session 75 uploads have previously lost audit files and history. Do not assume the bundle or sandbox exists. T3982 must establish whether it is actually available. If unavailable, regenerate only what can be reproduced and label it `REGENERATED_S76`; do not fabricate missing commit ancestry.
- The verifier checks ancestry in the bundle; after a squash it reports `ANCESTRY_UNVERIFIABLE_AFTER_SQUASH`. It also checks every report-named file and exact task-title fidelity against the committed prompt.

### 0.9 Signs, relations, constraints and action provenance

Structural claims may rest on signs, algebraic relations and incidence / cone constraints, never on fitted magnitudes.

A list of invariant functionals is not automatically a native action. Distinguish:

1. **Invariant availability:** the path's algebra admits / defines the term.
2. **Action provenance:** the path's definitions or a proved native variational / dynamical principle actually selects that term or action family.
3. **Coefficient determination:** the path fixes the coefficient, its sign, zero/nonzero status or a bounded allowed region.
4. **Vacuum consequence:** the complete action, on its actual field domain and with all constraints, has the claimed minimiser set and stability properties.

Do not promote level 1 to levels 2–4. If only a general invariant action with arbitrary coefficients is available, report a parametrised candidate family, not a uniquely native dynamical action. Positivity or boundedness may restrict coefficients without fixing them uniquely.

A constraint is native only if the path's own definitions imply it. X23a remains an author definition; X22 and X23b were not implied by the earlier CCDR saturation. A new positive action term may dynamically favour rank-one / admissible configurations, but this must be proved for the **full** action, not just for an isolated nonnegative summand.

Pre-register target-informed principles. This applies to PR-SEQ, line-in-cone, PR-ACT-1, PR-DT-7 and the portal hypotheses. Record provenance and the exact alternative outcomes before computation.

### 0.10 Statistics (binding)

Every carrier has a statistics tag: bosonic (selectors, Higgs fields, links) or fermionic (matter). A finite Dirac operator acts only on fermionic \(H_F\). A Higgs may arise from a genuine inner fluctuation if the relevant triple supports it, or be an independent bosonic field; do not conflate those cases. Session 75 had native \(D_F=0\) and no native Higgs fluctuation, so \(\phi\in A_0\) remains X25 NONE until a native bosonic field-space construction is proved.

Boson–fermion bilinears are couplings, never bosonic mass terms by themselves. A result that violates this is at most `SCOPED[statistics-inconsistent]` and does not feed STRUCT.

### 0.11 Native transporter geometry vs gauge dynamics

A transporter torsor, a chosen edge section, a connection and a Yang–Mills action are four different objects:

- a **torsor** is the set of equivariant identifications between two decorated stars, when they lie in the same group orbit;
- a **section** chooses one transporter on each edge;
- a **connection** requires compatible link data and transformation / composition laws on the star groupoid or a derived principal bundle;
- **gauge dynamics** requires an action / curvature functional whose coefficients and admissible configurations are selected by the path.

A nonempty torsor does not itself select a section. A conjugacy-class gluing groupoid does not automatically become one global fixed \(g''\) bundle. Arbitrarily chosen link elements can demonstrate possible holonomies but not native dynamical gauge fields. Keep all four levels separate in S10.

### 0.12 Resource-limited verification and priority

Budget and sequence:

- Use Session 75's recorded telemetry as the baseline. Do **not** rerun a full baseline compile / Maven run in T3985 and then repeat it at delivery.
- One final clean offline compile, recorded.
- One focused Maven invocation covering Session76 critical tests + Session75–Session71 critical tests + catalogue, under 10 minutes. Make no source edits between the clean compile and this focused run, and no source edits after the focused run before final verifier unless the verifier fails; if a fix is unavoidable, disclose that the single-run budget was exceeded and do not claim the original run validates the modified tree.
- One consolidated independent Python check invocation (`tools/session76/check_independent76.py`) after the Java computations are complete. It aggregates exact cross-checks from Blocks B–G; do not run a succession of untracked ad hoc Python scripts and report only the successes.
- One run of `tools/session76/verify_session76.py` against the final committed tree and bundle.
- P1 stack tool only if a P1 entry actually changes.
- Full suites: `NOT_RUN_RESOURCE_LIMIT`. CI: `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.` Never fabricate results.

Priority:

1. Block A: provenance, recovery, prompt / decision preregistration, delivery repair.
2. Block B ★ T3996–T4005: native P7 action and its actual provenance, coefficient constraints, full vacuum conditions and portal sign status. This is the critical path.
3. Block C ★ T4026–T4031: transporter torsors, orbit condition, groupoid composition and the separate status of sections / gauge fields.
4. Block D ★ T4051–T4056: exact anti-splitting test and the pre-registered alternative-carrier criteria.
5. Block E ★ T4076–T4079: Yukawa CG and group-level stabiliser.
6. Block F ★ T4096–T4099: E8/Lorentz reconciliation, trinification, triality and mirror pairing.
7. Remaining tasks in B–G, then Block H (always).

Path budget: at least 60% of task records are P7-attributed; at most 15% P8/P9 combined; at most 10% P1. Shared / cross-path records must be explicitly counted and may not be used to conceal path over-allocation. With 170 tasks, the absolute limits are P8+P9 ≤25 and P1 ≤17; P7 ≥102. Do not invent tasks. Every task keeps its exact ID and a verbatim title in the record. A ★ task left OPEN is a defect. A task deferred for the third time or more is a defect unless it is closed with an exact blocker / scoped no-go and a concrete reason why this session cannot resolve it.

### 0.13 Author Decision Inputs — binding

Commit this canonical table verbatim as `docs/audit/AUTHOR_DECISIONS_S76.json`. Each dependent task records the branch it executes.

Carried from Session 75:

- **AD-1:** Do not assume CCDR saturation implies pointwise purity; Session 75 found a saturated rank-2 fixed point.
- **AD-2:** X23a is the intended P7 definition (author-defined affine Whitney extension); it is not retroactively native to the pre-Session-74 implementation.
- **AD-3:** S11 scenario A is the binding STRUCT target; a native symmetry-protected light doublet is required. Scenario B is intermediate only.
- **AD-4:** X25 NONE initially; attempt a native A0-valued bosonic field construction first.
- **AD-5:** X17 is not adopted in the native baseline; any X17-min link model is labelled conditional separately.
- **AD-6:** continue the native family search; do not adopt a three-copy P7 construction.
- **AD-7:** consolidation exactly as §0.6.

New binding answers (defaults adopted for Session 76):

| ID | Question | Binding answer |
|---|---|---|
| AD-8 | Do links drawn from native transporter torsors count as native for S10? | **NO** for native S10. Native transporter-torsor geometry may be reported as native geometry. Choosing edge sections, independent link variables, a connection and gauge dynamics remains `CONDITIONAL_ON[X17-min]` unless the path itself derives those choices and dynamics. |
| AD-9 | Should signs left free by the native action remain open or be declared? | **Keep open as X26.P7.** Every sign not uniquely fixed by a native theorem remains unresolved, including zero/nonzero status and any bounded coefficient region. Do not select a convenient sign. |
| AD-10 | Does an action induced from the native fermionic sector count as native? | **YES, only if every ingredient is native**: fermionic carrier, Dirac/Kähler–Dirac operator, Yukawa intertwiner, bosonic field, fermion measure, regulator/cutoff and continuation convention. The sign must be regulator-independent over the declared admissible regulator class. If it depends on a regulator choice, counterterm or non-native ingredient, it is conditional / blocked and the residual sign remains in X26.P7. |

---

## 1. BASELINE — RECONCILE BEFORE WORK

### 1.1 Session 75 baseline (input `ef08672`)

Overall, as recorded in Session 75:

- Records: PAI 51, PCA 40, OPEN 22, BLOCKED 18, PARTIAL 17, NO_GO 16, CONDITIONAL 6.
- STRUCT BLOCKED on all nine paths. N-gates 0/54.
- Catalogue: 4225 operations; typed graph: 862 nodes / 1646 edges.

Block B:

- X23a.P7 = AUTHOR_DEFINITION. No pre-Session-74 code interpolates the P7 rank-one labels.
- Affine and orbit interpolation differ on non-colinear edges.
- Saturation does not imply purity; a saturated rank-2 fixed point exists.
- X23b holds only on admissible edges.
- Every-edge theorem proved under X22 + X23a + X23b (0 exceptions up to [4,3]; \(\Lambda(\mathbb R^5)\) check 196/196).
- Triangles: 8 degenerate, 90 colinear, 24 cone planes. Stabilisers 24 / 12 / 8.
- Star stabiliser is \(g''\) iff exactly one line occurs in that star. Stars glue only as a conjugacy class / groupoid; no global fixed \(g''\).
- Cone-plane stars are not refinement-invariant; no native one-edge selection.
- \(q(e_1,e_2)=0\). \(\dim(L_{e_1}\cap L_{e_2})=3\) for the tested colinear pair; the tested identical / orthogonal cases give 5 / 1.
- Selection depends on PL structure.

Block C:

- \(L_1\cap L_2\) is the 6Y = +2 triplet in repository convention; the −2 triplet lies in neither maximal isotropic space.
- \((P_1-P_2)^2=1/4\) on both doublets and 0 on both triplets. \([P_1,P_2]=0\).
- \(\kappa\) BLOCKED: no native selector–\(\phi\) action.
- Conditional ordering theorem for the Session 75 convention \(M^2=\mu^2I-\kappa(P_1-P_2)^2\): \(\kappa>0\) makes doublets lighter than triplets, absent other terms.
- Scenario B requires codimension-one tuning; scenario A unmet.
- PR-DT-6 pseudo-Goldstone route NO_GO_SCOPED: tangent image is in the +2 triplet, not the doublets; no relevant moduli.
- Missing-partner route fails with the tested sign / representation content.

Block D:

- No native A0-valued bosonic Higgs field (X25 NONE).
- PR-SH-3 traces are sector-uniform (8/9, 4/81, 2/729); doublet / real-triplet orientation tie persists.
- Doublet vacuum stabiliser dimension 9 in the tested \(g''\) action.

Blocks E–G:

- Z6 kernel tested on W ⊕ A0; the full group-level point-plus-line stabiliser and its components are not computed.
- Taste decomposition 2 + 2 under spatial so(3); index 0.
- Rank-3 family route NO_GO_SCOPED.
- E8 Lorentz search, trinification, triality and mirror mass were not executed in Session 75 (deferred).
- Chain convention correction: \(so(10):45\to24\to12\to9\); \(k:46\to25\to13\to10\). Historical Session 75 entries using the mixed chain must be preserved and annotated, not silently rewritten.
- X17-min remains a conditional model only.
- P9 kernel minimisers mixed through N=7.

Verification as reported by Session 75: clean compile 20.9 s; focused Maven 32/32, 300.3 s; independent Python 16/16; verifier 12/12 on its second run. Full suites NOT_RUN_RESOURCE_LIMIT; CI_NOT_RUN.

**Provenance warning:** The current branch upload previously lost Session 75 `docs/audit/` files and pre-registration history. Session 75's report names preregistration commit `082c1cb`, but the active uploaded branch at `ef08672` is not, by itself, proof that this commit and all audit artifacts remain reachable. Treat the ancestry and missing artifacts as an explicit T3982 recovery task, not as verified facts.

### 1.2 External audit of Session 75 (binding inputs)

The Session 75 audit conclusions supplied for this session are:

- **J1:** the upload dropped new `docs/audit/` files and history; `pax_global_header` was re-tracked for the fifteenth time.
- **J2:** the principal bottleneck is the missing native P7 bosonic action.
- **J3:** \(|q(x)|^2\) and \(|q(x_i,x_j)|^2\) are native positive invariants whose zero sets are the pure cone and admissible edge relations. Their coefficients and their role in a complete action are not thereby fixed.
- **J4:** \(\kappa\) may arise from a covariant edge difference, but its sign must be computed in the fixed Session 75 convention; it may imply anti-splitting.
- **J5:** test the systematic anti-splitting claim. Session 75's \((P_1+P_2)^2\) spectrum already shows that a universal claim about the intersection triplet needs precise qualification: it is 1 on the +2 intersection triplet, 0 on the −2 triplet and 1/4 on both doublets. This may lift one triplet relative to doublets but does not by itself lift both triplets.
- **J6:** local-star gluing as a conjugacy class / groupoid may define native transporter torsor spaces. It does not by itself select edge sections or a gauge connection.
- **J7:** deferred items are prioritised, but resource limits and prior work must be reconciled honestly.
- **J8:** Session 75's mathematics is useful; preserve its evidence and do not rewrite it to match Session 76 hypotheses.

### 1.3 Files to re-read

At minimum:

- `SESSION75_REPORT_T3811_PLUS.md`, `SESSION75_HANDOFF.md`, `TASK3811_PLUS_TASK_RECORDS.json`;
- restored `docs/audit/TASK3811_PLUS_*`, where actually available;
- `Session75BlockB.java`, `Session75S11.java`, `Session75Families.java`, `Session75Whitney.java`, `Session75StructGate.java`, `Session75TypedGraph.java`;
- Session 63/68 Whitney / Hodge sources;
- `tools/session75/*`;
- external `Session75_audit.md`, if present in the workspace / bundle.

### 1.4 Block map — 170 tasks

| Block | Tasks | Count | Content |
|---|---:|---:|---|
| A | T3981–T3995 | 15 | Preflight, recovery, upload manifest, hygiene, AD-8..AD-10, register v11 |
| B | T3996–T4025 | 30 | GATED native P7 bosonic action: invariant basis, action provenance, positivity, boundedness, purity/admissibility vacuum conditions, \(\kappa\), \(\mu^2\), orientation and Hessian |
| C | T4026–T4050 | 25 | GATED S10: transporter torsor geometry, groupoid, edge sections, connection and Wilson action kept separate |
| D | T4051–T4075 | 25 | GATED S11 scenario A: full anti-splitting test, protected-kernel criterion and alternative carriers |
| E | T4076–T4095 | 20 | GATED deferred S8/S2: Yukawa CG, global stabiliser, Majorana and exotics |
| F | T4096–T4115 | 20 | GATED deferred families: E8/Lorentz reconciliation, trinification, triality, mirror masses |
| G | T4116–T4135 | 20 | Integration: P7 typed flow, P8/P9 rows, P1 MAP only |
| H | T4136–T4150 | 15 | STRUCT + 54 N-gates, records, verification and delivery |

---

## 2. BLOCK A — TASKS T3981–T3995 — PREFLIGHT, DELIVERY RESTORE, HYGIENE, AUTHOR INPUTS, REGISTER v11

**T3981. Inspect the live repository and establish the Session 76 input state.** Inspect HEAD, parent, cleanliness, author metadata and task-pointer collisions. Expected input is `ef08672` with parent `55cbaaf`; if different, stop and reconcile rather than silently rebasing the prompt. Confirm T3981–T4150 are unused. Prepare the exact prompt path and pre-registration package, but do not create Commit 1 until T3987. Do not write implementation code or evaluate Session 76 candidates before the prereg commit.

**T3982. AUDIT J1 — recover the Session 75 deliverables and verify ancestry.** Look for `session75.bundle`, the Session 75 sandbox and any exact uploaded archive. Recover `docs/audit/TASK3811_PLUS_*`, `AUTHOR_DECISIONS_S75.json`, ledger, evidence, typed graph and Session 75 preregistration history if present. Verify the bundle before importing it. Make the Session 75 commits reachable from the Session 76 result bundle if the actual objects are available. If no exact bundle / objects are available, regenerate only deterministic artifacts from the repository and Session 75 source; label them `REGENERATED_S76`, preserve their hashes and state that historical ancestry is unavailable. Do not invent commit `082c1cb` or claim it is an ancestor unless Git proves it.

**T3983. Diagnose upload loss and implement an upload manifest.** Produce `docs/audit/UPLOAD_CHECKLIST.md` with per-directory file counts, largest files, missing paths, bundle verification commands and ZIP extraction checks. Implement `tools/session76/upload_manifest.py` to compare a manifest generated from the committed result tree with the post-upload tree and list every missing / hash-mismatched path. Include the exact command for the author to run after upload.

**T3984. Repository hygiene and archive integrity before preregistration.** Remove `pax_global_header` from index and tree; restore `.gitattributes`, executable modes (`100755`) and hook configuration. Do not use `git rm --cached` without confirming the resulting tree. Include only this hygiene / metadata repair in Commit 1 if needed to ensure the prereg ancestor is clean; do not bundle until the final tree is clean. Verify the final bundle itself contains no pax header.

**T3985. Reconcile the Session 75 baseline without duplicating the final verification budget.** Use the report and retained logs as baseline telemetry. Do not run another baseline compile / focused Maven cycle. Confirm that reported 32/32, Python 16/16 and verifier 12/12 correspond to retained logs where available. If a log is missing, state `BASELINE_LOG_UNAVAILABLE`; do not rerun the test and count it as the single final Session 76 run.

**T3986. Commit the canonical author decisions.** Store §0.13 verbatim as `docs/audit/AUTHOR_DECISIONS_S76.json`. Carried AD-1..AD-7 and binding AD-8..AD-10 must be represented exactly. Every dependent task records the branch it executes.

**T3987. Finalise register v11 and create preregistration Commit 1.** Carry all Session 75 adoption states. Keep X25 NONE, X10-SEL open, X23a.P7 AUTHOR_DEFINITION and X17 not adopted. Add X26.P7 with separate entries for each undetermined coefficient / sign / zero status / allowed region in the P7 action; do not adopt any of them. Finalise PR-ACT-1, PR-DT-7 and PR-DT-8a / PR-DT-8b principle files and the immutable ledger. Commit the prompt, canonical AD JSON, these principle files, ledger and permitted hygiene changes as Commit 1. Record its full SHA and verify it is a strict ancestor of every later result commit. No Session 76 calculations or implementation code may be included.

**T3988. Decision Packet v9.** Record AD-8..AD-10 and their consequences; X22/X23b dynamical status; action provenance; each sign \(\gamma\), edge coefficient, \(\kappa\), \(\mu^2\), orientation; X17 vs torsor geometry; the scenario A anti-splitting / carrier verdict; deferred S8/S2 and family work. Distinguish native, author-defined, conditional and unresolved results.

**T3989. Session76CriticalDerivationTest scaffold.** Add fast exact checks for new registered operation plumbing and immutable invariants. Do not execute the final Maven verification yet. The complete critical test must finish in under 3 minutes when run as part of the one final focused invocation.

**T3990. Write `docs/audit/TASK3981_PLUS_BASELINE.json`.** Include input HEAD / parent, Session 75 telemetry and exactness of retained evidence, audit J1–J8, restored vs regenerated files, starting STRUCT table, pre-registration hash and upload state.

**T3991. Create verifier scaffold `tools/session76/verify_session76.py`.** It must check bundle ancestry, uploaded-file manifest, no pax header, report-named files, task-title fidelity, evidence references, prereg hashes / immutability, comparator isolation, statistics / path tags, adoption immutability, graph re-propagation, operation registration, mutation tests and STRUCT statuses. Missing inputs produce structured FAIL with exact reason, never a crash or a pass.

**T3992. Enforce task-attribution budget.** Provide a machine-readable per-task path attribution. Require P7 ≥102, P8+P9 ≤25 and P1 ≤17. Cross-path tasks must be explicitly labelled and may not conceal a path-budget violation.

**T3993. Add a chain-convention erratum without rewriting Session 75 history.** Correct current live documentation and graph conventions to `so(10): 45 → 24 → 12 → 9` and `k: 46 → 25 → 13 → 10`. Preserve the original Session 75 task records and reports byte-for-byte; add a separately dated erratum / supersession note identifying every historical table that used the mixed chain. Explain which dimensions are Lie-algebra stabilisers, which are central directions and which, if any, could be eaten only in a genuinely gauged model. Do not infer an eaten-Goldstone count from the dimension chain alone. If the erratum is prepared before the Session 76 results commit, do not include it in Commit 1; it is a result-side documentation correction.

**T3994. Rebuild the starting STRUCT table.** Recompute P1, P7, P8 and P9 rows from the recovered Session 75 graph. Keep native baseline, author-defined branch, X17-min / torsor model and all-extensions counterfactual separate. State any missing input.

**T3995. Publish Block A summary.** Include restored / regenerated files, ancestry verdict, upload-manifest location, exact prereg hash, immutable decision table, path budget and starting blockers.

---

## 3. BLOCK B — TASKS T3996–T4025 — GATED: NATIVE P7 BOSONIC ACTION

★ tasks T3996–T4005 must all reach a non-OPEN task verdict before any implementation code for Blocks C–G is written. This block must distinguish an invariant catalogue from an actually selected native action.

**T3996. ★ Classify the complete candidate invariant algebra for the P7 bosonic fields.** First establish the actual native field domains, reality structures, charges and statistics of the selector 0-cochain \(x\in W\) (and its conjugate, if defined) and the candidate Higgs \(\phi\in A_0\). X25 is NONE: do not assume \(\phi\) is a field merely because \(A_0\) is a representation space. Attempt a native field-space construction. Then classify all independent \(so(10)\oplus u(1)\)-invariant / k-invariant local functionals through quartic order using native \(\delta\), Hodge star, Whitney products, invariant forms \(B,q\), Peirce projectors, Jordan-pair products and representation theory. Include pure-field, mixed-field, edge, derivative and mixed derivative terms where allowed. Demonstrate completeness by character / tensor-product decomposition and quotient by algebraic identities, not by listing examples only. If \(\phi\) is not native, put all \(\phi\)-terms in a clearly marked conditional candidate sector.

**T3997. ★ Pre-register PR-ACT-1 and define action provenance.** In Commit 1, register: (i) the complete candidate invariant basis from T3996; (ii) the hypothesis that the native P7 action, if one is defined by existing P7 structure, lies in this basis; (iii) competing outcomes: no native action principle, a parametrised family with free coefficients, a uniquely induced action, or a uniquely native action. A general linear combination with arbitrary coefficients is **not** automatically a native action. Define exactly what repository object / variational principle selects the action. No minima, vacuum, portal sign or coefficient selection may be computed before the prereg commit. Record each hypothesis hash.

**T3998. ★ Kinetic positivity and continuation.** Derive the sign of native kinetic forms such as \(\langle\delta x,\star\delta x\rangle\) and, only if \(\phi\) is natively constructed, \(\langle\delta\phi,\star\delta\phi\rangle\). State Lorentzian signature, inner-product convention, boundary conditions and the X3-dependent Wick / continuation assumptions. Distinguish positivity of the Euclidean quadratic form from Lorentzian energy positivity. Determine the actual edge terms generated by the discrete Dirichlet form; derive the cross-term sign, do not infer it from a schematic \(\sum|x_i-x_j|^2\) without specifying the Hermitian form.

**T3999. ★ Necessary and sufficient boundedness conditions.** Derive boundedness below for the **complete** quartic potential found in T3996, including mixed \(W\)–\(A_0\) terms if \(\phi\) is available, edge quartics and all algebraically independent contractions. Include field-domain constraints, reality conditions and any fixed-norm constraints. Give exact coefficient inequalities / semialgebraic conditions or prove that a complete classification is blocked. Do not call a term bounded simply because one invariant factor is nonnegative; a negative coefficient may make the full potential unbounded or create runaway directions.

**T4000. ★ Purity as a full-action vacuum condition.** Test \(V_\gamma=\gamma|q(x)|^2\) only as one candidate summand. Determine the actual admissible field domain and amplitude / normalisation constraint first. For \(\gamma>0\), establish the zero set of this summand, then determine whether it is a global minimum of the **full** action after kinetic, norm, other potential and boundary terms are included. Explicitly handle \(x=0\) if not excluded by a native constraint. For \(\gamma<0\), test boundedness and classify minima; do not assume a unique maximally impure orbit. Decide whether \(\gamma\)'s sign / nonzero status is native, restricted only, or X26.P7.

**T4001. ★ Edge admissibility as a full-action vacuum condition.** For \(|q(x_i,x_j)|^2\) or the precise native polarised invariant, compute its zero locus on the actual edge-field domain. Distinguish identical, colinear-decomposable, orthogonal and other allowed relations. Derive the sign restrictions from boundedness and the native action provenance. A positive coefficient penalising non-admissible edges does not prove the full action's vacuum is admissible; include the Dirichlet competition and possible zero-field / constant-field minima. Record whether X23b becomes `DYNAMICAL_NATIVE`, conditional on X26, or NO_GO_SCOPED.

**T4002. ★ Solve the competition between edge potential and Dirichlet term.** For [3,2], [3,3] and [4,3], compute the complete vacuum / stationary-point sets of the action with all coefficients in the allowed region from T3999. Classify configurations as minima, saddles or excluded; test constant, colinear-line, orthogonal and other admissible configurations. Use exact enumeration where feasible and certified bounds otherwise. Determine whether the action selects a one-line-per-star g″ stabiliser, a constant configuration with larger stabiliser (e.g. the tested u(5) type), or another orbit. Extend one size beyond the last positive finite case. If coefficients remain free, report the phase diagram / conditional regions, not one selected vacuum.

**T4003. ★ Portal and \(\kappa\): separate no-link and transporter-dependent constructions.** Fix the Session 75 convention once and for all:
\[
M^2_{\rm portal}=\mu^2 I-\kappa S+M^2_{\rm other},\qquad S=(P_1-P_2)^2,
\]
where \(S=1/4\) on both doublets and 0 on both triplets. The portal's contribution alone is therefore
\[
\Delta m_D^2-\Delta m_T^2=-\kappa/4.
\]
Positive \(\kappa\) lowers doublets; negative \(\kappa\) raises them. First derive every portal that can be formed from existing native P7 data **without** transporter sections. Only after Block C, evaluate any portal requiring link sections / a covariant edge difference, and label it conditional if those sections or link dynamics are not native. Pre-register PR-DT-8a (no-link native portal) and PR-DT-8b (transporter-dependent portal) as distinct hypotheses. Do not assume a positive kinetic square gives positive \(\kappa\); expand it in the fixed convention and calculate the sign, including all other independent quadratic operators.

**T4004. ★ Determine \(\mu^2\) and its status.** Derive the quadratic coefficient in the actual native action or an action induced under AD-10, in the valid expansion domain. State field normalisation, continuation, regulator / cutoff, boundary assumptions and whether the sign is invariant over the admissible regulator class. If \(\phi\) or a Yukawa intertwiner is not native, return an exact blocker rather than importing one.

**T4005. ★ Vacuum orientation and doublet/triplet degeneracy.** Compute the full quadratic and quartic operators in the selector background, then determine whether the doublet / real-triplet orientation tie from Session 75 is broken. Give exact sector eigenvalues and signs in the domain of validity, including all terms in T3996, not one chosen term. If the orientation depends on a free coefficient, state the phase regions and keep the sign in X26.P7.

**T4006. Selector Hessian on the actual vacuum.** Compute the full Hessian around every relevant vacuum family, its kernel, negative modes and positive modes. Report Goldstone directions only after proving the relevant symmetry is spontaneously broken. Do not use dimension differences alone to declare modes eaten. Use the corrected stabiliser chains from T3993 and identify the algebra / group action for each orbit direction.

**T4007. Accidental symmetries of the candidate potential.** For generic coefficients in the complete T3996 basis, compute the exact symmetry group; separately classify enhanced-symmetry loci in coefficient space. Determine pseudo-Goldstone multiplets and their g″ / groupoid representations for each relevant vacuum. Do not assume U(16), U(2) or any flavour enlargement without deriving it from the invariant algebra.

**T4008. Induced action under AD-10.** Formulate the fermion-induced / spectral contribution only when the fermionic carrier, Dirac/Kähler–Dirac operator, native Yukawa intertwiner, bosonic \(\phi\), measure and regulator are available. The CG/Yukawa analysis is in Block E; before it is completed, record the exact symbolic expression and `BLOCKED_WITH_EXACT_REASON` for any sign that needs it. After Block E, perform the induced-action check if the single-session budget permits without violating the final verification budget. Test regulator independence over a preregistered admissible class and identify counterterm dependence. State exactly which X26 entries are fixed; never call a regulator-selected sign native.

**T4009. Joint vacuum alignment.** Determine whether selector and \(\phi\) minima coexist, whether the line configuration is stable, and whether the joint minimum selects a doublet direction. If \(\phi\) is conditional on X25 or the action is a coefficient family, report the exact conditional alignment regions.

**T4010. X22.P7 and X23b.P7 dynamical verdicts.** For each separately record `DYNAMICAL_NATIVE`, `CONDITIONAL_ON[X26.P7...]`, `NO_GO_SCOPED` or `BLOCKED_WITH_EXACT_REASON`. A dynamical vacuum condition does not make the old CCDR saturation implication true and does not erase X23a's author-definition provenance.

**T4011. P7 S1 status after the action.** Promote only if a native action and its selected vacuum yield the necessary one-line-per-star geometry, groupoid/gluing conditions, native bosonic carrier and all remaining S1 requirements. Otherwise list exact conditional / blocked dependencies. Do not infer a globally fixed g″ from local conjugate stabilisers.

**T4012. X26.P7 complete list.** Enumerate every coefficient / sign / zero-nonzero / bounded-region choice not uniquely fixed by native structure, including \(\gamma\), edge term, \(\kappa\), \(\mu^2\), orientation, mixed terms and regulator-dependent contributions. State the STRUCT consequence and exact proof / blocker for each.

**T4013. Statistics audit of the action.** Verify every bosonic action term acts on bosonic fields and every fermion-induced term enters through a valid fermion determinant / spectral expression with a native Yukawa coupling. Disallow boson–fermion bilinears as scalar mass terms.

**T4014. Independent Python cross-check package.** Implement independent exact checks for invariant-basis dimensions, boundedness conditions, purity / admissibility zero sets, strip vacua, Hessian spectra, \(\kappa\), \(\mu^2\), orientation and accidental symmetries. Execute these in the consolidated final Python check; preserve separate code / certificates per claim.

**T4015. Refinement behaviour.** Test the action under barycentric subdivision: field maps, cochain pullbacks, Hodge scaling and coefficient transformation. Distinguish exact refinement invariance from a continuum / renormalisation hypothesis. Include the Session 75 cone-plane star caveat.

**T4016. Symbolic continuum limit.** Derive the continuum functional only from the discrete P7 action and native CDT metric / Hodge data. If it resembles a gauged nonlinear sigma model, state the hypothesis and do not treat a gauge field as present unless Block C supplies it.

**T4017. Typed-graph update.** Add action provenance, candidate invariant, coefficient, vacuum, sign and dynamical X22/X23b nodes with correct MAP edges and conditional branches.

**T4018. Reconcile with Sessions 73–74 PR-MIN / τ / CFS energy results.** Explain exactly which functionals differ, compare their minimisers under identical domains and constraints, and prove any positive-overlap lemma used. Do not claim the new action is native merely because it differs from an earlier target-shaped energy.

**T4019. Falsification watch.** Report prominently any native vacuum that is constant, orthogonal, mixed, zero or otherwise inconsistent with one-line-per-star selection. State the exact functional and scope falsified.

**T4020. P8/P9 action status.** Give one evidence-based row each. State whether an analogous action is derivable from each path's own data; no new broad search unless it fits the budget.

**T4021. X18.P7 consequence.** Separate the subset of signs / operators fixed by the native action from those remaining X26.P7. Do not silently merge X18 and X26.

**T4022. Decision Packet entries for AD-9 and X26.P7.** Record unresolved signs with source, allowed region, conditionality and exact STRUCT consequences.

**T4023. Re-evaluate P7 S1, S7 and S9.** Keep S7 (Higgs content) and S9 (vacuum / EWSB) separate. An invariant action family does not establish either component without a selected field space, action and vacuum.

**T4024. Timing record for every ★ task.** Include implementation time, exact computation time, unavailable prerequisites and any resource limit.

**T4025. Block B summary.** Put the ★ verdicts first. A ★ task left OPEN is a session defect. State whether a native action was found, whether it was uniquely selected, whether coefficients / vacuum are determined, and which Block C/D computations must remain conditional.

---

## 4. BLOCK C — TASKS T4026–T4050 — GATED S10: TRANSPORTER TORSORS, GROUPOID, EDGE SECTIONS AND GAUGE DYNAMICS

★ tasks T4026–T4031 must reach a non-OPEN verdict before proceeding to non-★ tasks in this block. Keep torsor geometry, edge-section choice, connection and action distinct.

**T4026. ★ Define and test the native transporter sets.** For decorated stars \(p_i=(e_i,\ell_i,\text{star data})\), define \(T_{ij}=\{k\in K:k\cdot p_i=p_j\}\). First prove whether \(p_i,p_j\) lie in the same K-orbit on every claimed admissible edge. Conjugacy of stabilisers alone is insufficient. If nonempty, prove that \(T_{ij}\) is a left torsor under \(\mathrm{Stab}(p_j)\) and a right torsor under \(\mathrm{Stab}(p_i)\), and compute dimensions from the actual orbit-stabiliser data. Do not assume dimensions 12 (so(10)) / 13 (k) unless independently verified for the decorated stars. If the stars are only conjugate as local data but not related by K, record the exact obstruction and a groupoid formulation.

**T4027. ★ Groupoid composition and gauge transformation law.** Define objects as decorated stars and arrows as their transporter sets. Prove identity, inverse and composition where defined. Derive the left/right gauge action \(U_{ij}\mapsto g_jU_{ij}g_i^{-1}\) with \(g_i\in\mathrm{Aut}(p_i)\); do not force all local automorphism groups to be one fixed global g″. Prove loop holonomies lie in the appropriate vertex automorphism group by the groupoid composition law. State the conditions under which this groupoid is equivalent to a principal bundle with one structure group.

**T4028. ★ Wilson-type functionals and native status.** Construct candidate class functions / traces in the actual representations on W and A0. Prove gauge invariance under the groupoid transformations. Derive the small-field expansion only after a local trivialisation / section is specified. Distinguish (i) existence of a gauge-invariant functional on chosen arrows, (ii) a functional defined by native P7 data, and (iii) an action whose coefficients and dynamics are selected natively. A formally writable Wilson trace is not automatically a native Wilson action.

**T4029. ★ Non-flatness and section dependence.** Exhibit exact examples of nontrivial holonomy on [3,3] / [4,3] if possible. For every example state whether the edge arrows are forced by P7 data or freely chosen from nonempty torsors. Show how holonomy changes under different section choices. An arbitrary non-flat assignment demonstrates possibility, not native selection. If the path forces only flat / trivial transport, report it.

**T4030. ★ AD-8 verdict.** Apply binding AD-8: torsor spaces and derived local automorphism groups may be native geometry, but selected edge sections, independent link variables, a connection and gauge dynamics are NOT native S10 unless derived from the path. Baseline S10 remains `CONDITIONAL_ON[X17-min]` unless the stronger derivation is proved. State exactly which layer is native and which is assumed. Do not promote S10 based solely on torsor existence.

**T4031. ★ Covariant differences and portal feedback.** Define covariant differences for selector x, \(\phi\) (if present) and the W-valued Kähler–Dirac field only on a verified groupoid / bundle model with compatible sections. Prove gauge covariance. First report the geometry-only / freely chosen section branch; then label it conditional where sections are extra. Recompute the transporter-dependent selector–\(\phi\) portal as a separate PR-DT-8b branch. It may update the conditional Block B analysis, but may not retroactively make the no-link Block B result native.

**T4032. Link Higgs and Goldstone count.** Compute mass matrices and broken directions only for the declared link model. Use corrected chains `so(10):45→24→12→9`, `k:46→25→13→10`; identify the exact gauged group and representation. Count eaten modes as the dimension of gauge-orbit directions removed by a genuine dynamical gauge field, not as a bare difference of stabiliser dimensions. Separate physical global Goldstones from eaten modes, and exclude central directions unless actually gauged and broken.

**T4033. Groupoid cocycle and descent.** Test composition / transition cocycles on native complexes, derive the obstruction class and determine whether a global principal bundle exists. A local conjugacy-class gluing is not a proof of global bundle triviality or a single global g″.

**T4034. Refinement of transporter structures.** Test barycentric subdivision and compare object / arrow groupoids, torsor fibres and any cocycle class. Preserve the Session 75 cone-plane star refinement caveat; identify exactly which star types are refinement-stable.

**T4035. Relation to Session 74 transport constructions.** Give exact maps / obstructions between transporter torsors, edge-frame transport, reduction residuals and Regge holonomy. Do not call them equivalent without an intertwining / composition proof.

**T4036. Spin connection.** Combine the Session 74 SO(1,1) / Spin(1,1) lift (including its actual coefficient field, reported as Q(√2) where applicable) with internal torsor arrows only if a product / semidirect representation and compatibility law are proved. Otherwise keep the spin and internal structures separate.

**T4037. Independent Python cross-check.** Check orbit conditions, torsor dimensions, left/right actions, groupoid closure, holonomy stabilisers, Wilson gauge invariance / expansion and section-dependence on exact examples.

**T4038. Continuum g″ gauge structure.** Derive a symbolic continuum limit only for the conditional link model or a genuinely native connection, clearly labelled. State coupling relations and the assumptions needed for a Yang–Mills term.

**T4039. Statistics audit.** Links are bosonic; matter is fermionic. Verify covariant Kähler–Dirac coupling acts on fermionic W and does not generate an illicit boson–fermion mass term.

**T4040. X17 / AD-8 Decision Packet entry.** Record the minimal independent link assumptions, the derived group / groupoid data, and why the model remains conditional under binding AD-8 unless sections and dynamics are native.

**T4041. STRUCT S10 per path.** Report native baseline, native torsor geometry, conditional torsor-section model and X17-min separately for P1/P7/P8/P9. Do not collapse them into one S10 status.

**T4042. P8/P9 transporter status.** State whether each path supplies its own decorated-star orbit and transporter groupoid. One line each unless a cheap exact calculation is available.

**T4043. Typed-graph update.** Add groupoid objects, torsor arrows, section choices, connection, Wilson action and native / conditional MAP dependencies.

**T4044. Falsification watch.** Report empty torsors, non-composable arrows, failed gauge covariance or holonomies outside the expected automorphism groups on an admissible configuration. Name the exact scope.

**T4045. Gauge fixing and residual symmetry.** Derive gauge-fixing conditions only for a real section / connection model. State residual local and global automorphisms; do not confuse coordinate choice with dynamical selection.

**T4046. Anomaly check for the gauged W content.** Recompute perturbative and global anomalies only for the actual group / global form and representation obtained from Block E. Until then, report the anomaly computation as conditional on that representation; do not use the anomaly-free comparator representation as input.

**T4047. Link-mode mass matrix.** Compute around each declared vacuum for which a link action exists. Separate section-choice redundancy, genuine gauge modes, physical global modes and massive modes. If there is no native link action, return `BLOCKED_WITH_EXACT_REASON` for native masses.

**T4048. Timing record for every ★ task.** Record exact time, attempted orbit sizes, test complexity and unavailable prerequisites.

**T4049. Decision against strategy target E76.1.** State whether S10 is native, native only at the torsor-geometry level, conditional on X17-min, or blocked. The binding AD-8 distinction must be visible.

**T4050. Block C summary.** State exactly what was derived: torsor spaces, groupoid, chosen sections, connection, holonomy and action. Do not conflate these achievements.

---

## 5. BLOCK D — TASKS T4051–T4075 — GATED S11 SCENARIO A: ANTI-SPLITTING TEST AND ALTERNATIVE CARRIERS

★ tasks T4051–T4056 must reach a non-OPEN verdict. PR-DT-7 candidate classes and tests were preregistered in Commit 1; do not change them after inspecting results.

**T4051. ★ Test the anti-splitting claim against the complete selector-built quadratic operator space.** Build the exact algebra of g″-equivariant / path-native quadratic operators on A0 generated by \(P_1,P_2\), \(P_1\pm P_2\), \(q(x,\cdot)\), moment maps and their allowed polynomials. Include at minimum \((P_1-P_2)^2\), \((P_1+P_2)^2\), \(P_1P_2\), \(P_1\), \(P_2\) and every independent invariant contraction. Compute exact eigenvalues on all four sectors H, H̃, T(6Y=−2), T̃=L1∩L2 (6Y=+2). Session 75 found \((P_1+P_2)^2=(1/4,1/4,0,1)\) in this sector order: it lifts the +2 intersection triplet relative to doublets, while leaving the −2 triplet at zero. This already requires the universal anti-splitting statement to be precisely scoped. Determine the full coefficient cone allowed by T3999 and native sign constraints.

**T4052. ★ Prove, refute or refine the anti-splitting theorem.** State the exact operator class and coefficient domain. Test whether every allowed operator leaves the intersection triplet no heavier / at least as protected as the doublets, and separately whether it can lift **both** triplets above doublets. A single counterexample refutes only the corresponding universal claim, not every anti-splitting tendency. If the theorem holds only on a restricted coefficient cone, prove that cone is native; otherwise label it conditional on X26.P7.

**T4053. ★ Protected-kernel criterion and PR-DT-7.** Use the preregistered principle: a light doublet is protected only if it lies in the kernel of all native mass operators for a native symmetry reason (gauge, accidental or shift symmetry), and the symmetry forbids a mass term to all relevant orders in the declared domain. Compute exact symmetry representation and kernel. Distinguish a zero at quadratic order from all-order protection. If the PR-DT-7 principle file was not in the strict-ancestor Commit 1, mark the selection analysis invalid / conditional; do not register it retroactively.

**T4054. ★ Accidental-symmetry pseudo-Goldstones.** Using T4007's actual accidental symmetry groups, compute the vacuum orbit / stabiliser quotient and pseudo-Goldstone representations. Determine whether a doublet appears without either triplet and whether the protecting symmetry survives all allowed native perturbations. A U(16) or U(2) symmetry not derived from the complete invariant potential cannot be used.

**T4055. ★ Gauge–Higgs carrier.** On the Block C torsor model, compute the broken link / holonomy directions and their g″ decomposition. Determine whether an A0-independent doublet has a shift symmetry (Hosotani-type protection) and whether it is physical rather than gauge-eaten. This route is `CONDITIONAL_ON[X17-min]` unless links, sections and dynamics are native under AD-8.

**T4056. ★ E6 27 carrier.** Derive, rather than assume, an E6 action / embedding and the decomposition of \(27\) into the relevant g″ modules (candidate \(A_0\oplus W\oplus1\) only if exact). Determine whether an E6-built operator in a carrier outside A0 protects a doublet. If the E6 embedding / field carrier is not native or is only a representation hypothesis, label the route conditional; no target-shaped E6 structure may be inserted.

**T4057. Selector-fluctuation carrier.** Compute the tangent representation of W-valued selector fluctuations around each native vacuum, with the correct real / complex dimensions. Check whether any doublet is massless by symmetry, not only because of a Hessian zero. Reconcile the Session 75 tangent dimension 19 and its image lying in the +2 triplet.

**T4058. Two-star carrier.** Test \(\phi\) on neighbouring stars with different conjugate g″ stabilisers. Determine whether the groupoid edge structure yields a protected doublet. This is conditional on X25 and, where needed, AD-8 / X17-min; distinguish an introduced two-star field from native P7 field data.

**T4059. Compare carrier mass operators.** For each carrier, compute doublet and both triplet spectra from the actual Block B action / Block C conditional action. State all remaining signs and coefficient assumptions.

**T4060. Scenario A verdict per carrier.** Use `PROTECTED`, `UNPROTECTED`, `CONDITIONAL`, `NO_GO_SCOPED` or `BLOCKED_WITH_EXACT_REASON` as the mathematical result, mapped to the closed task enum. Identify the symmetry and its exact domain.

**T4061. Scenario B intermediate result.** Report the doublet-below-triplet ordering and gap under native / conditional \(\kappa\), including the Session 75 mass convention and additional operator terms. Scenario B never satisfies binding scenario A by itself.

**T4062. Proton protection.** Given the actual triplet spectrum / fates, derive the dimension-6 B-violating operator structure and coefficient dependence. Do not claim suppression if a triplet remains light or its mass is conditional.

**T4063. Dimension-4 B/L violation.** Check all bosonic–fermionic interactions with statistics-consistent carrier assignments. If the relevant Yukawa or group representation is unresolved, state exact conditionality.

**T4064. Exotic scalar inventory.** Compute all scalar multiplets from the native / conditional action, their representations and Hessian signs. Do not call a state heavy / eaten without an actual gauge sector and mass term.

**T4065. Independent Python cross-check.** Check the complete operator algebra, four-sector spectra, coefficient cones, anti-splitting theorem / counterexamples and carrier decompositions using an independent implementation.

**T4066. Literature labels only.** Compare exact structures with SO(10)/SU(6) pseudo-Goldstone Higgs and gauge–Higgs unification. State correspondence / difference; literature does not count as derivation evidence.

**T4067. S11 STRUCT per path.** Apply binding scenario A. Report scenario B separately. Include native baseline, each conditional carrier route and exact blockers.

**T4068. H2 consequence.** State whether a non-spectral term would be required to rescue scenario A, identify the exact term / symmetry it would need and keep it unadopted unless natively derived.

**T4069. Decision Packet entry.** State what scenario A still needs, what carrier survives, and whether any surviving protection is native or conditional.

**T4070. Typed-graph update.** Add anti-splitting, coefficient-cone, protected-kernel and carrier nodes with provenance and MAP edges.

**T4071. Statistics audit.** Verify every carrier, mass operator, Yukawa and link fluctuation uses the right bosonic / fermionic space.

**T4072. Falsification watch.** Report any native operator that lifts both triplets above a protected doublet, refuting the relevant anti-splitting claim; also report any purported protection broken by an allowed native perturbation.

**T4073. Timing record for every ★ task.** Include symbolic operator count, exact diagonalisation sizes, carrier search time and missing inputs.

**T4074. Strategy assessment.** State whether S11 scenario A remains reachable under AD-3 and which exact non-target-shaped mechanism / next task could close it.

**T4075. Block D summary.** Put the anti-splitting verdict and scenario A carrier outcome first.

---

## 6. BLOCK E — TASKS T4076–T4095 — GATED DEFERRED S8 / S2: YUKAWA, GROUP-LEVEL STABILISER, MAJORANA AND EXOTICS

★ tasks T4076–T4079 are hard-prioritised after repeated deferral. They must be attempted and closed with proof, counterexample, scoped no-go or exact blocker.

**T4076. ★ Yukawa Clebsch–Gordan decomposition (fifth deferral).** Independently reconstruct the nine \((W_a,W_b,A_{0,r})\) blocks, derive the g″ monomial decomposition and restrict it to each surviving doublet carrier from Block D. Verify the intertwiner and its domain/codomain exactly. If the bosonic field is X25 conditional, keep all Yukawa-derived scalar action terms conditional on that carrier.

**T4077. ★ Structural Yukawa relations at the so(10) point.** Derive relations (e.g. down-type / charged-lepton type) from the native invariant tensor and actual representation decomposition. Comparator-free. State whether relations survive the reduced g″ carrier and whether any coefficient universality is merely assumed.

**T4078. ★ Group-level stabiliser of point + line (S2).** Compute the full group stabiliser, identity component, disconnected components, centre, topology / global form and faithful action on W ⊕ A0. Prove or refute \((SU(3)\times SU(2)\times U(1))/Z_6\) from the kernel of the actual representation. Session 75 computed a Lie-algebra stabiliser and a Z6 kernel indication, not the full component group. Do not infer the global group from Lie algebra dimensions or a connected stabiliser alone.

**T4079. ★ Triplet Yukawas.** Derive QQT and QL T̃ couplings relative to doublet Yukawas from the same invariant. Use the actual carrier and representation; state whether each is native, absent, or conditional.

**T4080. νᶜ Majorana.** Determine which bosonic carrier can supply a Majorana operator, if any, with statistics-consistent bilinear and representation. Distinguish selector bilinear, independent scalar and absent invariant.

**T4081. B−L status.** Determine whether B−L is gauged, global, broken or unresolved in the derived group, consistent with X7b remaining a physical NONE item. Do not label \(\sigma\ne0\) a convention.

**T4082. Fermionic exotic inventory.** List all fermionic representations, conjugates, mirrors and their permitted masses / pairings. No state is removed by a hand-assumed mass.

**T4083. Real-form and J0 consistency.** Derive the \(V^+\to V^-\) involution on A0, the real structure and KO compatibility on the actual carrier and group representation.

**T4084. Explicit \(M_{3,2}(\mathbb C)\) isomorphism.** Carry the Session 75 result forward and verify it on every basis triple / generator required by the group action; distinguish a vector-space isomorphism from an equivariant algebra isomorphism.

**T4085. Six-dimensional colinear subtriple variety.** Complete the correspondence between 6-dimensional colinear subtriples and the lines, building on Session 75's partial result. Prove injectivity, surjectivity and stabiliser equivariance, or state exact exceptions.

**T4086. Independent Python cross-check.** Reconstruct the group-level stabiliser / kernel, Yukawa blocks and Majorana invariant independently.

**T4087. STRUCT S2 and S8 per path.** Keep Lie-algebra stabiliser, global group form, faithful quotient, Yukawa content and exotics as separate proof dependencies.

**T4088. H1 status.** Reconcile X15's one-complex-doublet result with the Block D carrier: prove one surviving complex doublet, or record multiple / no doublets. A four-sector doublet count is not by itself the one-Higgs result.

**T4089. Comparator isolation.** Ensure all Block E computations use native matrices / representations and that the comparator is touched only in the gate comparator method.

**T4090. Typed-graph update.** Add group, kernel, centre, global-form, Yukawa and exotic nodes.

**T4091. Statistics audit of Block E.** Audit every fermion bilinear, scalar coupling, Majorana term and mass operator.

**T4092. Structural relation ledger.** Record each claimed relation, proof object, source operation, domain and status.

**T4093. Y1 Decision Packet entry.** Y1 remains frozen for this structural scope and retained as a physical N5 requirement. State what remains for non-universal Yukawas / flavour.

**T4094. Timing record for every ★ task.** Include exact decomposition sizes, group search complexity and blockers.

**T4095. Block E summary.** Put the four ★ results first; no global-form promotion without T4078.

---

## 7. BLOCK F — TASKS T4096–T4115 — GATED DEFERRED FAMILY ROUTES: E8, TRINIFICATION, TRIALITY AND MIRROR MASSES

★ tasks T4096–T4099 are mandatory and must reconcile prior work before launching a new search.

**T4096. ★ E8 real form and Lorentz embedding — reconcile Session 73 first.** Session 73 already reports an E8(−24) Freudenthal construction with an \((27,3)+(\overline{27},\overline3)\) vector-like family pattern. Reproduce the exact prior algebra / embedding and identify what was actually proved. Then test the E6 ⊕ su(3) embedding with the Lorentz factor, real form, compact/noncompact generators and carrier action. Do not call this a first E8 search or infer a physical Lorentz embedding from an abstract Lie-algebra inclusion.

**T4097. ★ Trinification \(su(3)^3\subset e_6\).** Derive the embedding from the existing frame / E6 structure, implement the three factors and branch the 27 exactly. Determine whether the family structure is chiral or vector-like after the Lorentz and real-structure constraints. If the frame or E6 action is only an assumed extension, label it conditional.

**T4098. ★ Order-3 triality automorphism on W.** Implement the automorphism natively, prove order three, compute its action on all off-diagonal sectors and determine whether it produces family multiplicity or only an internal permutation. Do not infer three physical families from order three alone.

**T4099. ★ E8 mirror pairing.** Determine whether a native invariant pairing / mass exists for the \(\overline{27}\) mirror copies using the actual carrier, Lorentz embedding, statistics and Block B action where applicable. Prove representation covariance and whether the mass removes mirrors without removing the desired chiral families. Otherwise record the exact obstruction.

**T4100. E8 family branching with Lorentz factor.** Complete branching and the Distler–Garibaldi scope check; state the exact theorem assumptions and whether the embedding satisfies them.

**T4101. E8 Jacobi.** Run exhaustive Jacobi or a certified sparse scheme only if budget allows. Otherwise give exact generator coverage and timing, and mark the unresolved checks BLOCKED rather than OPEN if not attempted for resources.

**T4102. Taste route closure.** Carry the Session 75 2+2 decomposition under spatial so(3). Test whether any other native residual symmetry of CDT data yields 3+1. Do not assume it; prove or refute on the actual residual group.

**T4103. Same-line multiplicity.** With one line per star and the native action, test whether points along a projective line create independent copies. Prove a module decomposition or show they are gauge / scalar redundancy, not family multiplicity.

**T4104. Torsor-link family route.** Determine whether groupoid holonomies / transporter representations create a multiplicity commuting with g″. Keep conditional if links or sections are extra under AD-8. A loop label is not automatically a family index.

**T4105. Family-number integrality.** For each surviving route, compute exact copy count, chirality and index; no three-family adoption.

**T4106. Anomalies.** Compute perturbative and global anomalies for each candidate chiral family content using the full global group established in Block E. A vector-like pair may cancel anomalies but does not establish a chiral SM family.

**T4107. Family symmetry and Yukawa space.** Compute the family group, allowed Yukawa tensors and rank / degeneracy of mass matrices for each surviving route.

**T4108. Pre-registered family principle.** Apply the already-declared rule: multiplicity must be chiral and commute with g″; the value 3 enters only as the labelled hypothesis X12. X8 remains the topological-index subproblem of X16.P1. Do not select a route because it yields three.

**T4109. Independent Python cross-check.** Reproduce E8 branching, trinification, triality order/action, mirror pairings and family index.

**T4110. X16.P7 verdict per route.** AD-6: native search continues; no three-copy construction is adopted. Give separate native / conditional / no-go results per route.

**T4111. X16.P8 / X16.P9.** One evidence-based line each; state why their data does / does not supply a chiral multiplicity.

**T4112. STRUCT S6 per path.** Evaluate family source, chirality, index, anomaly and Yukawa compatibility separately.

**T4113. Typed-graph update.** Add route, multiplicity, chirality, index, mirror and anomaly nodes.

**T4114. Timing record for every ★ task.** Include prior search reconciliation and exact budget-limited computations.

**T4115. Block F summary.** State whether any native chiral three-family route has actually survived.

---

## 8. BLOCK G — TASKS T4116–T4135 — INTEGRATION: P7 END-TO-END FLOW, P8/P9 ROWS, P1 MAP

**T4116. P7 end-to-end typed flow.** Assemble S1–S11 on [3,3] and [4,3] with the P7 action, native / conditional transporter data and declared vacuum. Every node must be present; every conditional node must list its exact premise. Do not connect a conditional Block C link to the native Block B action without the declared branch.

**T4117. Refinement robustness.** Test one barycentric subdivision of the end-to-end flow, including action, star groupoid, field carrier and gate statuses. Preserve the known cone-plane star non-invariance.

**T4118. P7 minimum repair set.** Give the exact remaining dependencies under AD-3, AD-8 and AD-9, with no target-shaped extension in the native set.

**T4119. D1 strategy assessment.** For each S1–S11, list NATIVE, ORBIT_INVARIANT, conditional on non-target-shaped items, NO_GO or OPEN. State why D1 is or is not reachable.

**T4120. P7 exotic fates.** Consolidate bosonic and fermionic exotics and their actual mass / stability status. No assumed decoupling.

**T4121. P7 \(\kappa\)-as-time-reversal / chirality item.** Carry the prompt item forward: derive the chirality of the W-valued Kähler–Dirac field relative to time orientation and the internal action. Clarify that this \(\kappa\) symbol, if it denotes a discrete time-reversal / chirality operation in earlier code, is distinct from the portal coefficient \(\kappa\) in T4003; rename one in new code to avoid collision. Prove compatibility or record exact obstruction.

**T4122. Asynchronous reduction compatibility.** Verify that the native P7 action and any transporter-groupoid data respect local asynchronous one-dimension-at-a-time reduction. Do not infer a unique edge per vertex; Session 75 found no such native one-edge selection.

**T4123. P8 row.** S1/S2 remain `NO_GO_SCOPED` for the missing native interpolation unless new path-native evidence changes them. State which SHARED blocks can enter through MAP and which cannot.

**T4124. P8 order-native action test.** Perform at most one preregistered small test if an order-native action is derivable from P8 data in one task. Otherwise skip with an exact reason; do not transfer P7's action by assumption.

**T4125. P8 STRUCT row.** Recompute honestly; include S1/S2 blockers and any SHARED components.

**T4126. P9 row and extension beyond N=7.** Session 75 found mixed CFS kernel minimisers through N=7. Pre-register one kernel-based purity candidate and its competing outcomes before computing. Test N=3,4 for reproducibility and at least N=8 as the beyond-range case. Determine whether any CFS-native invariant has zero set equal to the required line / purity relation. Do not declare a principle from the desired answer.

**T4127. P9 frame + unit → point + line.** Carry Session 72/previous T3278 result forward, reproduce the map and distinguish a frame construction from a dynamical selector.

**T4128. P9 STRUCT row.** Recompute with the new N=8 check and exact dependencies.

**T4129. P1 MAP only.** State the P1 `MAP.CDT_dynamics→P7` data used by the action: foliation, signature, Hodge star, Wick continuation X3 and any critical point. Do not expand P1 beyond this mapping unless a P1 STRUCT entry actually changes.

**T4130. Cross-path table.** Trace every P7/P8/P9 difference to path-native data; identify every shared theorem and the MAP through which it enters.

**T4131. Typed-graph integration update.** Add end-to-end nodes and ensure dependencies are acyclic / valid.

**T4132. Statistics audit of the integrated flow.** Verify all bosonic / fermionic carrier tags and mass / coupling assignments.

**T4133. Independent Python re-propagation.** Recompute the final STRUCT statuses from the graph JSON and compare exactly with Java. Include path attribution and all-extensions counterfactual.

**T4134. Strategy targets E76.1 / E76.2.** Assess S10 and the native bosonic sector in one typed flow. State whether each target was met, partially met or blocked.

**T4135. Block G summary.** Put the highest-impact remaining blocker and exact next task first.

---

## 9. BLOCK H — TASKS T4136–T4150 — STRUCT, N-GATES, RECORDS, VERIFICATION AND DELIVERY

**T4136. Evaluate STRUCT for all nine paths.** Use the unchanged S1–S11 definition and repaired graph. Report author state, all-extensions counterfactual, scenario B, torsor model and X17-min separately. N-gates are unchanged and must not be promoted by STRUCT.

**T4137. Minimum STRUCT repair sets.** Give minimum repair sets for each path; the P7 set must not use target-shaped assumptions. Separate action provenance, S10, S11 and family requirements.

**T4138. Regenerate typed graph and path statuses.** Generate from Java: `docs/audit/TASK3981_PLUS_TYPED_GRAPH.json`, schema and Markdown; all nine `PATH_STATUS.md` files; proof dependencies. Python re-propagation must exactly match Java.

**T4139. Finalise register v11 and Decision Packet v9.** Adoption states change only according to binding author decisions; no task result silently changes them.

**T4140. Write the main structural report.** `docs/audit/TASK3981_PLUS_STRUCTURAL_SM_REPORT.md`, led by native-action provenance, full-action vacuum results, \(\gamma\)/edge/\(\kappa\)/\(\mu^2\)/orientation status, S10 torsor vs connection distinction, anti-splitting and scenario A carrier outcomes.

**T4141. Write mathematical and evidence artifacts.** At minimum: `TASK3981_PLUS_MATHEMATICAL_RESULTS.md`, `GAP_REGISTER.md`, `SCENARIO_MATRIX.json`, `PREREGISTRATION_LEDGER.json`, `EVIDENCE_BUNDLE.json`, `PROOF_DEPENDENCIES.json` and all logs / hashes. Include restored or regenerated Session 75 evidence and explicit ancestry status.

**T4142. Write task, blocker and falsification records.** `TASK3981_PLUS_TASK_RECORDS.json`, `TASK3981_PLUS_BLOCKER_REGISTER.json` and `TASK3981_PLUS_FALSIFICATIONS.json`. T3981–T4150 must appear exactly once; titles must match the first sentence of each task in the committed prompt verbatim. Include path / STRUCT / statistics tags, closed enum, scope, AD branch, proof / operation / flow / test, independent Python check and exact next dependency.

**T4143. One final clean offline compile.** Run once on the final implementation before the focused Maven invocation; record exact command, environment, exit code and duration.

**T4144. One final focused Maven invocation.** Run `Session76CriticalDerivationTest` + critical Session75–Session71 tests + catalogue, under 10 minutes. No source edits between T4143 and T4144. Record exact tests executed, passed, failed, skipped and not reached. Do not call this a full suite.

**T4145. One final verifier invocation.** Run `tools/session76/verify_session76.py` against the final committed tree and `session76.bundle`. It must check ancestry, bundle refs, no pax, upload manifest, every report-named file, exact task-title fidelity, prereg hashes / immutability, operation registration, independent evidence, comparator isolation, path / statistics tags, adoption immutability, graph re-propagation, mutation tests and certificates. One missing required input is FAIL, not a warning.

**T4146. Registration, catalogue and coverage checks.** Verify catalogue operation count / builder count, coverage manifest, typed-flow registration, evidence references and source manifest. Write `VERIFICATION_SUMMARY.json` and `SOURCE_MANIFEST.json`. State `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.`

**T4147. Update project documentation in place.** Update master checkpoint, README, SM derivation progress / status and operation catalogue. Preserve historical reports and add errata rather than silently editing past scientific claims.

**T4148. Write Session 76 report and handoff.** `SESSION76_REPORT_T3981_PLUS.md` and `SESSION76_HANDOFF.md`: ★ action verdicts first; then transporter torsor vs section / connection / dynamics; anti-splitting and scenario A; Yukawa / group / E8; integration and highest-impact blocker.

**T4149. Final commits, diff and delivery.** Run `git diff --check`; make the preregistration commit and result commit as prescribed; require `git status --porcelain` empty. Create and verify `session76.bundle` with Session 74/75 refs reachable where actually available, plus ZIP fallback and upload manifest. Provide exact import / post-upload-check commands.

**T4150. Confirm archive hygiene and next pointer.** Confirm `pax_global_header` is absent from tree, index, worktree and bundle. Next pointer T4151, with the exact next task and the strongest remaining blocker.

---

## 10. IMPLEMENTATION RULES FOR ALL 170 TASKS

### 10.1 Deliver actual mathematics

For every task, aim for one of:

- a proof;
- an exact certificate;
- an independent verification;
- a counterexample;
- a proven underdetermination (only after the path's own action / structure has been applied);
- a scoped no-go;
- a precise conditional statement;
- an exact blocker with missing input and next dependency.

Extend every finite test one size beyond the last positive case where computationally feasible. If not feasible, state the exact complexity / budget reason.

### 10.2 Structural discipline

- Every record carries correct path tags and STRUCT components.
- SHARED results enter paths only via MAP nodes.
- The comparator is read only by the gate comparator method.
- Every selection / sign / vacuum verdict cites a pre-registration hash from strict ancestor Commit 1.
- Signs and algebraic relations may be native; fitted magnitudes never enter STRUCT.
- A candidate invariant basis does not prove action provenance. A general coefficient family does not determine coefficient signs. A positive summand does not prove the full action's vacuum. Keep these steps separate.
- Statistics: selector / Higgs vev lives on a bosonic carrier; matter on a fermionic carrier. Any mixed-carrier misuse is at most `CONDITIONAL_ON[X20]` and does not feed STRUCT.
- The STRUCT gate definition is unchanged.
- Native transporter torsors do not imply native selected edge sections, connections or gauge dynamics.
- Native Lie-algebra stabiliser dimensions do not alone determine the global group, global quotient or eaten-Goldstone count.

### 10.3 Mandatory directions

Each direction must yield an implementation, exact result, counterexample or explicit blocker:

- **Block A:** recover / regenerate Session 75 artifacts honestly; upload manifest; hygiene; preregistration; AD-8..AD-10; register v11; chain erratum.
- **Block B ★:** complete candidate P7 invariant algebra; action provenance; kinetic sign and boundedness; purity / admissibility as full-action vacuum conditions; competition with Dirichlet energy; portal with fixed sign convention and no-link / link branches; \(\mu^2\); orientation; Hessian; accidental symmetry; X26.
- **Block C ★:** orbit condition for decorated stars; transporter torsors; groupoid; sections; connection; Wilson functional; holonomy and conditionality under AD-8.
- **Block D ★:** complete anti-splitting operator space, including \((P_1+P_2)^2\); protected-kernel PR-DT-7; accidental-symmetry, gauge–Higgs, E6, selector-fluctuation and two-star carriers.
- **Block E ★:** Yukawa CG (fifth deferral); global group stabiliser / faithful quotient; triplet Yukawa; Majorana; exotics.
- **Block F ★:** reconcile E8(-24) work; Lorentz embedding; trinification; triality; mirror masses.
- **Block G:** end-to-end P7 typed flow; P8/P9 honest rows with P9 N=8; P1 MAP only.
- **Block H:** full STRUCT / N-gate accounting, task records, one final compile, one focused Maven run, one consolidated Python check and one verifier run, delivery.

### 10.4 Verification

`Session76CriticalDerivationTest` exercises every new executable mathematical operation through registered typed flows and finishes in under 3 minutes within the single focused Maven invocation.

`tools/session76/check_independent76.py` is independent of Java outputs. It checks, from separately implemented mathematics / data:

- invariant algebra dimensions and identities;
- coefficient boundedness regions;
- full-action purity / admissibility minima and edge / strip vacua;
- kinetic sign, \(\kappa\), \(\mu^2\), orientation, Hessian and accidental symmetries;
- transporter orbit conditions, torsor dimensions, groupoid closure, holonomy and Wilson gauge invariance;
- four-sector operator algebra and anti-splitting / counterexample results;
- carrier decomposition / protected kernels;
- Yukawa blocks and full group-level stabiliser / global form;
- E8 / trinification / triality / mirror computations;
- P9 N=8 test;
- STRUCT recomputation from graph JSON.

Execute this as one consolidated independent Python run after all computations are complete. `tools/session76/verify_session76.py` checks:

- tree / bundle ancestry, no pax and upload manifest;
- immutable preregistration hashes and ancestor relation;
- every report-named file present and exact title fidelity (170 tasks once);
- statistics / path tags and adoption-state immutability;
- registered operations, typed flows, evidence references and comparator isolation;
- graph re-propagation and STRUCT table;
- mutation tests for title, ledger, adoption and witness tampering;
- one compile, one focused Maven, independent Python certificates and catalogue coverage.

A missing input is a FAIL, never a crash or automatic pass. Fix the source or record an exact blocker; never weaken the verifier expectation to hide a failure.

### 10.5 Task records

Every task T3981–T4150 appears exactly once. Each record contains:

- ID and verbatim task title;
- correct path and STRUCT components;
- closed-enum label, sub-label, scope and exact `CONDITIONAL_ON[...]` dependencies;
- preregistration hash and ancestor commit for every selected principle / sign / vacuum;
- exact mathematical statement and domain;
- source operation, typed flow and focused test for executable results;
- independent Python check / certificate;
- graph nodes and MAP dependencies;
- provenance of every sign, coefficient and relation;
- limitation, resource use and next dependency.

A ★ task not attempted is a session defect. A third-or-later deferral must be closed with an exact blocker / scoped no-go and a concrete reason; it may not be hidden as OPEN.

### 10.6 Final deliverables

Commit at least:

- `SESSION76_REPORT_T3981_PLUS.md` and `SESSION76_HANDOFF.md`;
- `TASK3981_PLUS_TASK_RECORDS.json`, `TASK3981_PLUS_BLOCKER_REGISTER.json`, `TASK3981_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK3981_PLUS_STRUCTURAL_SM_REPORT.md` (main report);
- `docs/audit/TASK3981_PLUS_EVIDENCE_BUNDLE.json` (logs, caches, prereg files, isolation grep, independent Python results, Session 75 restored / regenerated evidence and hashes);
- `docs/audit/TASK3981_PLUS_BASELINE.json`, `TYPED_GRAPH.json`, typed-graph schema and Markdown, `EXTENSION_REGISTER`, `AUTHOR_DECISION_PACKET`, `MATHEMATICAL_RESULTS`, `GAP_REGISTER`, `SCENARIO_MATRIX`, `PREREGISTRATION_LEDGER`, `PROOF_DEPENDENCIES`, `VERIFICATION_SUMMARY` and `SOURCE_MANIFEST`;
- `docs/audit/AUTHOR_DECISIONS_S76.json`, `docs/audit/UPLOAD_CHECKLIST.md` and upload manifest;
- all nine `PATH_STATUS.md` files;
- `docs/prompts/SESSION76_PROMPT_T3981-T4150.md` (verbatim);
- Session76 sources, `*-76` operations, `Session76CriticalDerivationTest.java` and `tools/session76/*`;
- master checkpoint, README, SM progress / status and catalogue, edited in place without rewriting historical evidence.

Deliver `session76.bundle` (primary) plus ZIP of all files and upload manifest (fallback). `git status --porcelain` must be empty before bundling; `pax_global_header` must be absent.

### 10.7 Completion criteria

Session 76 succeeds scientifically to the extent the mathematics allows if it delivers:

1. A complete candidate invariant algebra for P7 and a truthful verdict on whether an actual native action principle exists, whether coefficients are uniquely selected, and whether the full action selects purity / admissibility.
2. A complete coefficient / sign ledger: kinetic signs, boundedness region, \(\gamma\), edge coefficient, \(\kappa\), \(\mu^2\), orientation and regulator dependence; all unresolved signs remain in X26.P7.
3. A fixed-convention portal calculation using \(M^2=\mu^2I-\kappa(P_1-P_2)^2+M^2_{other}\), with no assumption that positive kinetic terms imply positive \(\kappa\).
4. A transporter-torsor / groupoid result which explicitly distinguishes native torsor geometry from additional link sections, connection and gauge dynamics under AD-8.
5. An exact anti-splitting verdict across the full selector-built quadratic operator space and a carrier-by-carrier scenario A verdict under PR-DT-7.
6. The Yukawa CG decomposition and full group-level stabiliser / faithful global form, or exact blockers.
7. E8/Lorentz reconciliation, trinification, triality and mirror-pairing results, distinguishing vector-like from chiral families.
8. End-to-end P7 typed flow; honest P8/P9 rows including P9 N=8; P1 kept to MAP only.
9. Verifiable delivery: bundle ancestry where available, post-upload manifest, every report-named file present, all 170 titles verbatim and no pax header.

`STRUCTURAL_SM_DERIVED(Pk)` may be claimed only when S1–S11 are all NATIVE or ORBIT_INVARIANT for that path, every selection is preregistered in a strict ancestor, statistics are separated, the global group / gauge structure is actually established where required, and no unexplained exotics remain. A native action candidate with free coefficients is not enough. The physical SM remains **NOT_DERIVED** until the 54 N-gates pass.

The report names the highest-impact structural bottleneck per active path and the exact next task, T4151.
