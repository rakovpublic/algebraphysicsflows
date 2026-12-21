# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 100 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION

**UPDATED MASTER PROMPT — mathematical corrections, source-interpretation safeguards, architecture corrections, and all prior recommendations applied.**

**Directional Occupancy Tensor and Selection Subspace (Which Direction, How Many); Capacity-Drop / Burst Theorem (When the Next Fold Fires); Native Partial Metric Reset from §3.7.1b; Mandatory `CompactificationCascadeAlgebra`; CEEA Operation Groups; P7 `EquivariantLocalCarrierDescentAlgebra` (Q Gluing, Path Independence, Global Descent), A3 Selector Theorem, Fermionic / Lorentz Realisation; E8 Kac-Grading Chirality Scan; KK Action Criterion (AD-217).**

---

## SESSION CONTROL

| Item | Value |
|---|---|
| Session | 100 |
| Allocation | T8061–T8230, exactly 170 tasks |
| Date | 21 December 2026 |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit` |
| Task pointer | T8061 |
| Mode | Structural / algebraic; implementation-first; theorem- and terminal-status-driven; numerology firewall |
| Governing policy | STRICT (AD-94); SPLIT_ALL recomputed separately; AD-85 pending |
| Main focus | Occupancy tensor; source-frame direction selection; spectral selection subspace; event rank; capacity drop and burst; `CompactificationCascadeAlgebra`; CEEA operation groups; P7 local-carrier descent, Q gluing and A3; fermionic / Lorentz realisation; E8 Kac gradings; KK action criterion |
| Hard core | Local, asynchronous reduction. §3.7.1: “the k → k−1 reduction removes one spatial direction” ⇒ `q_source = 1` (`HARD_CORE`, source assertion; never a derived result). Local saturation `χ_D → 1`. |
| Decisions | AD-1–211 as recorded; AD-212–218 answered by author (21 Dec 2026); AD-219–223 fail-closed defaults in §2; no new premise adopted; AD-97 = NOT YET |
| Rules | Rules 1–181 and locks C1–C39 carried; Rules 182–196 and locks C40–C52 added |
| Next pointer | T8231 |

## SST-100 objective

Resolve, from quoted CCDR source structure and mathematically explicit conditional hypotheses, the source-supported selection rule, its spectral interpretation, the consequences for one-event versus burst rank, and the capacity ratio governing whether the post-fold state is already at or above the next trigger. In parallel, advance P7 structural SM work independently of the compactification dynamics.

The source-level questions are deliberately kept separate:

1. **Which direction is selected?** §3.7.2 defines directional occupancy `U_a` using a directional extent weight identified with a component of a normalized content second-moment tensor, and states `n_k = e_{a*}`, `a* = argmin U_a`. S100 must derive what follows from that tensor and distinguish source-adapted-frame minimization from continuous spectral minimization.
2. **How many directions are selected?** Compute the spectral minimum multiplicity and the tie multiplicity in the source-adapted frame separately. Neither is automatically a full-state reset rank. `q_source = 1` remains the hard-core assertion.
3. **When does the next fold fire?** For a product region and the stated KK coupling relation, derive the capacity ratio and the symbolic condition `f_i ⋚ φ_i`. Do not invent an entropy-transfer or relaxation law.
4. **Can P7 be globally assembled?** Investigate native Q extension, overlap compatibility, path-groupoid holonomy, global descent, the A3 selector theorem, and the five separate fermionic/Lorentz certificates.

The compactification chain is a test programme, not a licence to fill missing arrows:

`native constrained state C_D → evolution Φ → scalar trigger χ_D → trigger surface Σ_D → occupancy tensor U_ab → source-frame minimisers / spectral E_min → source-quoted metric projection → full reset (ABSENT unless derived) → post-fold carrier → capacity ratio and χ⁺ → event/burst history → Q fibres and descent → A3 selector → finite spectral data → E8 graded pieces → native action / index / chirality / anomalies`.

The P7 chain is tested independently:

`P7 local atlas → native equivariant transport → path-groupoid consistency → Q extension and global descent → A3 selector theorem → gauge representation → fermionic state carrier → Lorentz compatibility → actual chirality → Dirac / real structure`.

Every arrow is a typed construction with exact hypotheses, provenance, a falsifier, and a terminal verdict. Missing arrows remain `ABSENT`, `NOT_DERIVED`, `UNDERDETERMINED`, `SOURCE_INPUT_MISSING`, or `NO_GO_SCOPED`.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission and source-order discipline

Use the following source order:

1. Live repository and actual live branch state.
2. `session99.bundle` and its actual refs; verify its hash and contents before relying on it.
3. Actual S99 release manifest. Do not assume `RELEASE_S99.json` exists under that name; locate and hash the real manifest. The public tree currently exposes `docs/audit/evidence/session99/RELEASE_PLAN_S99.json`; determine whether the release manifest is in the bundle or another verified location.
4. `docs/audit/inputs/Session99_audit.md` if present in the bundle or recoverable source. The path was absent from the inspected public tree; do not fabricate it.
5. This prompt.
6. `CCDR_v7_10_EN.docx`, especially §§1.1, 1.3, 3.6, 3.7.1–3.7.3, and relevant lines around 311, 729 and 1403.
7. Companion Synthesis §9.3.

Re-verify all S99 quote IDs and line hashes from the current authoritative source bytes. Do not copy hashes blindly from the previous quote pack. New quotes use `Q100-*` identifiers and include source SHA-256, extraction method, exact quote text, line/page location and line hash.

Mandatory source material:

- Q99-1.1a,b: scalar trigger and total-content integral.
- Q99-3.7.1a,b,c: adapted orthonormal frame, one-direction reduction, induced metric projection, KK tower / isometry statement.
- Q99-3.7.2s,a,w,t,c: least-occupancy selection statement, `U_a`, second-moment tensor, consistency remark and cascade ordering.
- Complete §3.7.2 bridging proposition, including `ℓ_a ≈ ℓ_0(1+c_g U_a/U_0)`, `c_g`, OP19 and `I_{k−1}`; cite as Q100-3.7.2b.
- §3.6 round residual-boundary statement.
- Q99-311 and Q99-1403.
- All source passages concerning fermions, Lorentz / spin, chirality, generations and field content.

A source quote can establish that the source *asserts* a statement. It does not automatically prove the assertion mathematically or supply the missing dynamical law.

## 0.2 Hard-core and rank vocabulary (binding)

The hard core stays fixed:

\[
q_{\rm source}=1
\]

per elementary native `k → k−1` event. This is `HARD_CORE[SOURCE_QUOTED]`, not a derived theorem. S100 tests consistency, generic support, tension and observability; it does not replace the hard core or pretend to derive it from itself.

Use the following distinct quantities:

| Quantity | Definition | S100 treatment |
|---|---|---|
| `q_source` | Source-prescribed number removed per elementary event | 1, `HARD_CORE`; not derived |
| `q_sel` | Spectral minimum multiplicity `dim E_min` for the covariant occupancy operator | Exact spectral invariant when U and spatial metric are defined; it is **not automatically** the number of source-frame axes tied at the minimum |
| `q_frame` | Number of source-admissible axes in the actual Q99-3.7.1a adapted frame attaining the smallest `U_a` | Source-frame selection tie count; compute only when the frame and its admissible axes are defined |
| `q_sat` | Multiplicity of genuinely source-defined directional saturation `χ_a` | `DIRECTIONAL_SATURATION_DATA_ABSENT` (AD-213); never derive from U |
| `q_metric` | Spatial kernel/fibre dimension of the source-quoted metric projection completion | May be computed for SINGLE / PROJECTOR metric-component readings; not the full-state event rank |
| `q_event^native` | Spatial fibre rank of a derived full-state native reset map | `NOT_COMPUTABLE` unless full state reset is derived (AD-214) |
| `q_event^cmp` | Spatial fibre rank of external comparator reset | `EXTERNAL_COMPARATOR` / `BY_CONSTRUCTION` only |
| `q_burst` | Number of elementary rank-one events in one zero-duration, same-region event-history subword | A count of events, never one rank-q event |
| `N_events` | Completed elementary events in a specified region/history | History-dependent |
| `q_eff` | Sum of actual reset fibre ranks across a specified history, `Σ_i q_i` | Native only if actual full resets are available; otherwise label prescribed / metric-only / comparator cumulative values separately |
| `q_shrink`, `q_mode` | Scale-factor contraction count and linear-mode count | Comparators; never identify with `q_source` or reset rank |

**Critical source-frame / spectral distinction:** the source states that the fold direction is one of the axes `e_a` in an adapted orthonormal frame and chooses `argmin_a U_a`. The Rayleigh minimum `E_min = ker(U^sharp − λ_min I)` is the minimising subspace over *all* unit spatial directions. These coincide as source selection objects only if the source's admissible directions are all unit vectors, or if the adapted frame is proved to be an eigenframe (with its axes spanning the minimum eigenspace). Otherwise retain both `q_sel` and `q_frame`; do not coerce one into the other.

The source-quoted one-direction fold remains distinct from the eigenspace dimension. Under a SINGLE completion one vector can be chosen from a degenerate minimum subspace, but that choice is not unique without a source tie-break rule. Under a PROJECTOR completion all of the minimum subspace is removed, which can conflict with `q_source=1` when `q_sel>1`.

A burst is a word of sequential rank-one events in one local region. It is not a simultaneous rank-q reset. Equal coordinate time in distinct regions does not merge the events into a single local event. Exact simultaneity is required whenever the prompt tests a genuinely simultaneous event (C38).

Selection data `U_ab` and saturation data `χ_a` are different types (Rule 182). A scalar `χ_D` is not directional saturation. `q_sel` is not `q_sat`.

## 0.3 S99 baseline to reproduce, not silently rewrite

Carry the S99 terminal ledger verbatim from the verified S99-FINAL source. The prompt's expected S99 state is:

- STRICT 0/10; SPLIT_ALL 1/10; FIXTURE 0/10.
- `COMMON_ORIGIN_NOT_DERIVED[fold→Q false, Q→A3 false, E8 chain false]`; SM terminal unchanged.
- Ledger: PROVEN 105, CONDITIONAL 30, NOT_DERIVED 30, PATH_DEPENDENT_OR_NO_GO 3, UNDERDETERMINED 2.
- CEEA carrier `ConstrainedEvolutionSystem`, 17 operations, 6 laws; I1 GR_BULK comparator and I3 CCDR with native ABSENT statuses.
- E1 on I1 was vacuous because its base point was placed on the trigger surface (E29); correct it to `BY_CONSTRUCTION[initial datum on Σ]` and seek a genuine off-surface first-hit instance.
- E2 remains source-conditional / fixture-scoped.
- E3 was incorrectly treated as absent even though §3.7.2 defines a directional occupancy tensor and selection rule. S100 investigates the tensor and spectral structure, but must not invent `χ_a` (AD-213).
- `q_source=1` HARD_CORE; full `q_event^native` NOT_COMPUTABLE; KK comparator rank 1 BY_CONSTRUCTION.
- Q: 16 complexes, 17 components, 13 shared fibres, 277 overlap candidates, 1 certified identity overlap, 276 LOCAL_DATA_ABSENT / unresolved; 15/17 components lack unique invariant 2-plane; global descent obstructed / absent at S99.
- A3_NOT_SELECTED; A3_FINITE_MAP_NOT_DERIVED; NATIVE_DEFORMATION_NOT_DEFINED.
- E8: 77 W(E8)-classes (72 types, 5 same-type non-conjugate pairs) from 921 generated; 87/87 carriers; existing 2A4 Z5 result is a CHIRAL_CANDIDATE only; embedding not derived (22/87 reach A2+A1).
- KK, spin, index and chirality results remain conditional or comparator-only as recorded in S99.

Reproduce the S99 ledger and all source IDs from the verified bundle. Any status change is a separate `RECLASSIFIED_S100[...]` record with new evidence; never edit the historical S99 verdict in place.

## 0.4 S99 audit findings binding on S100

Carry E29–E36 and SF1:

- **E29:** I1 first-hit result was vacuous; base point had `χ(base)=1`. Relabel the S99 I1 E1 as BY_CONSTRUCTION and add an off-surface initial-data instance or `TRIGGER_NOT_REACHED`.
- **E30:** directional occupancy tensor misclassified absent. Reclassify the tensor / selection analysis separately from `χ_a`, which stays absent.
- **E31:** `RETRIGGER_IMMEDIATE[61/31]` came from CD1 with `f=0`, `L_1=1`, box `(1,2,3,5)`, not from the fixture content law.
- **E32:** KK action criterion was not evaluated against Q99-3.7.1c.
- **E33:** extension scope incomplete; complete the listed E33 algebras or provide written negative proofs.
- **E34:** task evidence collapsed into shared status strings; require task-specific assertion IDs.
- **E35:** H1 table duplicated `n=3`; regenerate.
- **E36:** public-tree hygiene / missing paths, coverage regressions, tracked 24.7 MB monolith, pax header, modes and flattened history; reconcile against actual release inputs.
- **SF1:** §3.7.2 bridge `argmin U_a = argmin I_{k−1}(fold a)` fails for uniform box `(1,1,1,3)` under both exponent readings. Least occupancy and least residual isoperimetric ratio are distinct rules. Preserve exact witness and disagreement set.

S99 verifier reports must be distinguished by profile. Reproduce the claimed 218/218 bundle/pre-release profile and the 214/218 public-tree profile separately, with exact failed checks. Do not substitute one number for the other.

## 0.5 Mathematical corrections and hard locks

- Use the positive-definite **spatial** metric on the pre-event slice to convert the symmetric covariant tensor `U_ab` to the self-adjoint endomorphism `U^a_b = g^{ac} U_cb`. Do not diagonalize a covariant tensor as though its coordinate components were an invariant endomorphism. All spectral statements are on the spatial slice, not the Lorentzian spacetime metric.
- Where `tr M=0`, `M/tr M` is undefined. Record the support condition and type the zero-moment locus explicitly; do not divide by zero or assign a default tensor.
- Separate positive-measure and signed-measure branches. If `ρ_eff` can be signed, `U` can be indefinite. `λ_min` is mathematically defined, but “least matter occupancy” may not retain its physical meaning when negative Weyl-weighted contributions dominate. Type that case separately.
- A normalized trace identity requires the normalization `tr(Mhat)=1` on the integration support (or a source-proved equivalent). Prove this from the exact source definition / normalization; otherwise report SOURCE_INPUT_MISSING or a conditional identity.
- OT2's Rayleigh theorem is a mathematical statement. The source's axis-selection rule is only identified with it under an explicit admissible-frame hypothesis.
- OT3 matrix-space codimension does not automatically transfer to initial conditions at a trigger. Prove transversality of the first-hit occupancy map to the eigenvalue-multiplicity stratum; otherwise return `GENERICITY_NOT_TRANSFERRED`.
- Equal extents or equal exponents alone do not force the global minimum multiplicity. The tied block must also be shown to be the least-occupancy block against every other direction.
- Uniform-box second moments give `Mhat = diag(L_a²)/ΣL_b²` under the ordinary uniform central moment. Evenness of a kernel alone does not imply this formula. A kernel extension requires a scale-covariant kernel family and exact moment-normalization proof.
- A metric-only projection `h=PgP` has kernel dimension `rank Π`; it is not a full state reset. Keep `q_metric` separate from `q_event^native`.
- For an `m`-dimensional minimum eigenspace, unit-vector choices form `S^{m−1}`; unoriented axis choices form `RP^{m−1}`. Since the fold address includes orientation `ε_k`, do not identify these spaces without a declared equivalence relation between `(n,ε)` and `(-n,-ε)`.
- Product-boundary area formula assumes a genuine orthogonal product metric with constant fibre length. Warped/non-product corrections must be reported.
- Define `f_i` by the actual content ratio, e.g. `S_i^+ = (1−f_i) S_i^-`; it remains symbolic. RVM energy exchange is not automatically an entropy-transfer law.
- `f_i=φ_i` yields `χ^+=1`; whether the event queue immediately executes another event at equality requires an explicit event-boundary convention. Do not silently assign it.
- CD3 needs right-continuous/zero-time event semantics, same-region locality, every-stage product structure, KK premise, transport/homogeneity, and tie handling. If any is absent, type the theorem as conditional or not established.
- A finite graph may contain infinitely many walks when cycles are allowed. All-path independence must be certified through a spanning forest and a complete generating set of fundamental cycles / path-groupoid relations, not a finite list of sampled walks.
- Descent uniqueness is uniqueness of the descended object up to the stated equivalence unless a separate section-uniqueness theorem is proved. Do not state “unique descent ⇒ unique global section” without hypotheses.
- Čech `H¹` notation is used only after the cover, coefficient group/sheaf, and cocycle are defined. Otherwise report a groupoid cocycle / holonomy obstruction without assigning a cohomology group.
- `E_min` is a spatial subspace. It cannot feed an algebraic P7 star selector unless a native, typed, provenance-backed geometric-to-carrier map is established.
- For fermions, distinguish the spacetime spinor bundle from the internal finite carrier. A product realization such as `Γ(S_{1,3}) ⊗ H_F` may be investigated; do not demand an unexplained Spin(1,3) action on a purely internal finite carrier.
- E8 `SU(n)^3` tests alone do not establish complete anomaly freedom. Include applicable mixed, abelian and gravitational-abelian anomalies before using `ANOMALY_FREE`.

Correction locks C1–C52 remain binding, with the following additions C53–C60:

| Lock | Binding rule |
|---|---|
| C53 | `q_sel=dim E_min` is a spectral multiplicity; `q_frame` is the count of tied source-adapted axes. Do not identify them without the admissible-frame certificate. |
| C54 | Eigenanalysis uses the spatial metric endomorphism `U^sharp=g^{-1}U`; no raw-coordinate diagonalization. |
| C55 | OT3 initial-data genericity requires transversality of the first-hit occupancy map, not only trigger-surface transversality. |
| C56 | Kernel evenness alone does not imply `Mhat=diag(L²)/ΣL²`; use only the plain uniform moment or a proved scale-covariant kernel. |
| C57 | `q_metric` is metric-component kernel rank; full `q_event^native` remains absent under AD-214. |
| C58 | Zero-duration bursts are local same-region words of elementary events with explicit event-queue semantics. |
| C59 | Q path independence is certified on the complete path groupoid using a cycle basis / all defining relations, not sampled walks. |
| C60 | A3 may consume `E_min` only through an explicitly certified native geometric-to-P7-carrier map. |

## 0.6 Negative results are valid

Valid outcomes include:

`BURST_ENDPOINT_TENSION`; `HARD_CORE_TENSION[forced isotropy under PROJECTOR]`; `HARD_CORE_INDISTINGUISHABLE[burst]`; `HARD_CORE_UNTESTABLE[full reset absent]`; `SELECTION_RULES_DISTINCT`; `GENERICITY_NOT_TRANSFERRED`; `SOURCE_FRAME_INTERPRETATION_UNDERDETERMINED`; `Q_DESCENT_OBSTRUCTED`; `Q_DESCENT_MODULI[dim]`; `GLUING_ABSENT[exact reason]`; `A3 TARGET_SHAPED[failing condition]`; `BOSONIC_DIMENSION_MATCH_ONLY`; `LORENTZ_BLOCKED[reason]`; `SEARCH_INCOMPLETE[cap]`; `NATIVE_ACTION_CRITERION_NOT_MET`; `E8_KAC_SCAN_NO_CHIRAL_NATIVE`; `NOT_CREATED[no native action]`; and unchanged S99 terminals.

None of these is a session failure. A fabricated kernel, directional saturation functional, full-state reset, content law, relaxation map, non-root Q plane, transport, selector, fermionic carrier, action, spin structure, or family count is unacceptable.

## 0.7 Execution priority and resource discipline

Priority order if capacity binds:

A. Preflight, inputs, release hygiene and preregistration.
B. Occupancy tensor / source-frame and spectral selection / event-rank distinction.
C. Capacity drop / burst / mandatory cascade algebra.
E. P7 descent core, Q gluing and A3 selector theorem.
D. Metric reset and first-hit.
G core. Fermionic five-way record; it may not be skipped.
H core integration and release.
F. E8 Kac breadth scan.
G remainder: E33 extensions / spin and index breadth.

Publish a capacity ledger at every block boundary: completed, conditional, exact no-go, source-blocked, blocked-by-dependency, or resource-limited. All Block B/C core tasks, E-block descent core, A3 theorem tasks T8157–T8161, and fermionic five-way record T8188–T8194 may not be omitted. F/G breadth tasks may terminate `NOT_IMPLEMENTED_RESOURCE_LIMIT` with exact reason.

E8 budget: no more than 4,000 candidates; Kac vectors through order 16 are bounded at 3,285 including non-primitive coordinate vectors. Report primitive/non-primitive counts, deduplication and effective grading order.

## 0.8 Provenance and exactness

Exact rational algebra over Q (or Q(i) where required). Eigenvalue multiplicities are certified exactly by characteristic/minimal polynomial and gcd with derivative, or exact factorization over a declared number field. Floating-point eigensolvers may generate conjectures only; no numerical multiplicity is a proof.

Provenance classes: `NATIVE`, `DERIVED`, `SOURCE_DERIVED[quotes]`, `SOURCE_QUOTED`, `SOURCE_QUOTED_PARTIAL`, `SOURCE_CONDITIONAL[quote; extra premise]`, `EXTERNAL_THEOREM[citation; hypotheses checked]`, `DECLARED`, `TRIVIAL_WITNESS`, `BY_CONSTRUCTION`, `HARD_CORE`, `FIXTURE`, `PREMISE_SUPPLIED`, `CONDITIONAL`, `NUMERIC_WITNESS`, `EXTERNAL_COMPARATOR`.

`SOURCE_DERIVED` requires exact quote IDs plus a proof that no unquoted premise enters. A quoted formula is not itself a proof of its physical adequacy. Each result carries producing operation ID, run ID, input/result hashes, hypotheses, certificate, provenance and terminal status.

No target-shaped constants in production: no hardcoded `q=1`, `D−4`, burst length, 61/31, `(1,1,1,3)`, family count, SM subgroup, hypercharge, selected star, representation dimension, numeric `ν`, `f`, `c_W`, `c_g`, `γ`, `τ`, kernel width or tolerance. Witnesses are tests/checkers only.

---

# 1. INPUT STATE, PREFLIGHT AND QUOTE PACK

## 1.1 Live repository and S99 recovery

Inspect actual branch `ccdr-derivation-audit`, record full HEAD, tree, parent(s), commit timestamps, dirty state if locally available, and branch/default-branch divergence. The inspected live head at prompt preparation was `fa02f96dbed8b8ba5b47cec48f028b3b77ca87b8`, parent `bc3a78ded10a834bfa192e0b0dd038c289ed01b1`, root tree `0e70227809d62c525a5992431c31af1da66a864d`, and `groupimp` tree `0ac95497f8a148b792dddc74ab5848aa7a227d9a`. Refresh rather than assume these values.

The current public tree contains the S99 Java sources, S99 tests, `docs/audit/evidence/session99/`, `tools/session99/`, and `docs/prompts/SESSION99_PROMPT_T7891-T8060.md`. It also contains `mathematics-coverage.json` at 24,717,340 bytes and `pax_global_header`; these violate the public upload hygiene rules. The README currently still calls Session 82 current. The specified `docs/audit/inputs/Session99_audit.md` path returned 404 in the inspected public branch. The public tree has `docs/audit/evidence/session99/RELEASE_PLAN_S99.json`; the short S99-FINAL commit ID `e588deb5` did not resolve as a public full SHA. Recover true inputs from the bundle; do not infer missing artifacts.

## 1.2 Mandatory S99 reproduction

Verify `session99.bundle` SHA-256 `119da6fb…5255121` against the actual full hash. Verify refs, release manifest, S99-FINAL `e588deb5` and tree `974124fa…`, `groupimp` tree `0ac95497…`, PREREG ancestry and all source/evidence refs. The expected chain is `MERGE fde22ca4 → PREREG ac472477 → FLOW 80e597d8 → FLOW-FIX 63e3d4a3 → RESULTS 224260f9 → VERIFY 8f7dbe66 → FINAL e588deb5`; validate each ref from actual bundle data.

Re-run `check_independent99.py` (117/117), `verify_session99.py` (218/218 bundle/pre-release profile; 214/218 public-tree profile, with exact four failures from E36), its mutants (76/76 if verified), `reproduce99.sh`, and Maven S99 chunks from the S99-FINAL tree. Classify all1880 NPE; do not mask it. CI remains `CI_NOT_RUN` unless observed.

## 1.3 Quote pack

Re-verify Q99-1.1a,b; Q99-3.7.1a,b,c; Q99-3.7.2s,a,w,t,c; Q99-311; Q99-729; Q99-1403; Q99-1.3b and Q99-519. Add Q100-3.7.2b for the complete isoperimetric bridging proposition; Q100-3.6 for the round residual boundary; Q100-3.7.3 for orientation; and quotes for fermionic / Lorentz structures. Include exact text and hashes.

Record as source-missing unless proven otherwise: local nonlinear update law; occupancy averaging kernel family; admissible transformation law and normalization if not fully quoted; content redistribution / entropy transfer at fold; `f_i`; relaxation criterion; directional `χ_a`; full-state reset; non-root Q transport; native A3 selector; native group action for index; native fermionic carrier.

---

# 2. DECISION LEDGER — AD-212–223

## 2.1 Author answers (21 December 2026), binding

| AD | Answer | Consequence |
|---|---|---|
| AD-212 | YES — keep I3 ABSENT; do not invent nonlinear `V_k` law | Native E1/E2 and I3 vector field stay ABSENT. CD1–CD3 can compute post-fold algebraic quantities at `x⁺`; they do not supply a vector field. |
| AD-213 | NOT YET — no directional saturation input | `q_sat = DIRECTIONAL_SATURATION_DATA_ABSENT`. Occupancy `U_ab` is selection data, not `χ_a`. |
| AD-214 | NOT YET — no native full-state reset | `q_event^native = NOT_COMPUTABLE`. NR1 is `SOURCE_QUOTED_PARTIAL[metric]`; content/state reset absent. |
| AD-215 | INVESTIGATE ONLY; no non-root Q assignment | Test unique extension, overlap, cocycle, path groupoid, descent; no manufactured Q or transport rule. |
| AD-216 | YES, investigate-only E8 gradings; 4,000 cap | Scan Kac coordinate gradings through order 16, no family-count inference. |
| AD-217 | SOURCE_CONDITIONAL until source passage establishes circle isometry and role | Evaluate Q99-3.7.1c; criterion success only yields an action candidate. |
| AD-218 | Adopted architecture | CEEA orchestrates five operation groups; mandatory `CompactificationCascadeAlgebra`; new P7 `EquivariantLocalCarrierDescentAlgebra`; A3 ops extended in place; variational algebra conditional. |

AD-218 detail:

- `ConstrainedEvolutionEventAlgebra` remains the main CEEA concrete algebra. It orchestrates SpatialFibration, DirectionalSaturation / OccupancySelection, FirstHit/Transversality, ResetMap, and ConstraintPreservation operation groups backed by existing/general theory classes.
- `CompactificationCascadeAlgebra` is a new top-level concrete algebra for typed event histories, capacity ratio, timing, bursts, cumulative rank and endpoint checking.
- `ConstrainedVariationalStabilityAlgebra` is created only if T8131 finds a native action/kinetic form yielding a Hessian or stability operator.
- `EquivariantLocalCarrierDescentAlgebra` is a new P7 concrete algebra using QDescentTheory, TannakianReconstructionAlgebra and FiniteCategoryAlgebra; no Q assignment or hidden transport.
- Extend existing A3 selection operations; no second selector framework.

## 2.2 Fail-closed defaults, pending author adoption

| AD | Question | Default |
|---|---|---|
| AD-219 | SF1 proves least occupancy and lowest residual isoperimetric ratio differ. Which is primary? | Least occupancy is primary because it is the defining `argmin U_a` source rule; isoperimetric reading is comparator. Preserve disagreement set. |
| AD-220 | For `dim E_min=m>1`, how to complete single co-vector `n_k` covariantly? | Report both: SINGLE chooses one unit vector in E_min; PROJECTOR removes the entire E_min. Adopt neither. Unit-vector space S^(m−1); unoriented axes RP^(m−1); orientation-pair equivalence undecided. |
| AD-221 | KK relation `G_{k−1}=G_k/ℓ` in CD1 | SOURCE_CONDITIONAL[KK: Q99-3.7.1c]. Never native merely by using the premise. |
| AD-222 | If Q99-3.7.1c meets AD-217 criterion, admit KK U(1) native? | NOT YET. Label `SOURCE_QUOTED_ACTION_CANDIDATE`; K1 comparator no-go unchanged. |
| AD-223 | CD4 burst endpoint tension | Record `BURST_ENDPOINT_TENSION` and exact stop condition `f_{5→4} ≥ φ_{5→4}`. Add no premise. |

AD-97 = NOT YET; AD-85 pending (SPLIT_ALL separately). Carry all previous ADs; do not reopen answered decisions. Next AD-224 onward only.

---

# 3. MATHEMATICAL TARGETS AND THEOREMS

## 3.1 Architecture of S100 algebra work

CEEA operation groups (five groups; not five new top-level engines):

| Group | Operations | Backing theory |
|---|---|---|
| SpatialFibration | `spatial-fibration`, `product-region-decomposition`, `fibre-volume-area` | `SpatialFibrationTheory` |
| OccupancySelection / DirectionalSaturation | `occupancy-tensor`, `selection-subspace`, `selection-codimension`, `selection-rule-compare`; `directional-saturation-data` returns ABSENT under AD-213 | `SymmetricTensorSelection` plus `MatrixSpectralOperations` |
| FirstHit / Transversality | `event-transversality`, `first-hit`, `trigger-reached` | `ConstrainedEvolutionTheory` |
| ResetMap | `fold-reset-map`, `metric-projection-reset`, `post-fold-carrier` | `FoldEventTheory` |
| ConstraintPreservation | `constraint-preservation`, `reset-constraint-transport` | `PolynomialIdealCertificates` |

New `CompactificationCascadeAlgebra` uses a `CascadeHistory` carrier and typed operations: `compose-event`, `capacity-ratio`, `timing-branch`, `burst-decomposition`, `q-eff`, `endpoint-check`, `direct-vs-burst`, `compression-order`, `history-normal-form`. Laws: associative composition; additive q_eff; unique maximal burst decomposition; each event's q_i equals the fibre rank of its producing reset; every event references producing reset and capacity-ratio operation IDs.

New `EquivariantLocalCarrierDescentAlgebra` uses `LocalCarrierAtlas` and typed operations: `overlap-compare`, `invariant-plane-variety`, `q-extension`, `q-fibre-product`, `equivariant-transport`, `path-independence`, `cocycle`, `descent-existence`, `descent-uniqueness`, `obstruction-witness`, `edge-selector-compatibility`, `fermionic-carrier-descent`. Laws are stated only with explicit groupoid/cover hypotheses.

## 3.2 OT1 — occupancy tensor and trace

Define on the spatial slice, when the moment is defined:

\[
\widehat M_{ab}(x)=\frac{M_{ab}(x)}{\operatorname{tr}_g M(x)},\qquad
U_{ab}=\int_{V_k}\rho_{\rm eff}(x)\widehat M_{ab}(x)\,d^kx,
\]

with `ρ_eff = ρ_matter + (c_W/G_k) W_k`. The exact trace uses the source spatial metric and normalized moment. If the source convention is orthonormal-frame components, verify equivalence to the metric trace.

Under `tr_g M>0` almost everywhere on the relevant support and `tr_g Mhat=1`, prove:

1. `U_ab` is symmetric.
2. For a source-adapted orthonormal frame, `U_a = e_a^a U_ab e_a^b = e_a^T U e_a`.
3. `tr_g U = ∫ρ_eff = S_total`.
4. `χ_k = tr_g U / [A_{k−1}/(4G_k)]`.
5. If `ρ_eff≥0`, `U` is positive semidefinite. For signed `ρ_eff`, report exact inertia and do not infer positive occupancy semantics from `λ_min`.

At zero-moment points, use a typed excluded/undefined support condition or prove they have zero measure; no silent regularization. The trace identity is SOURCE_DERIVED only if the normalization is source-derived, not supplied by the implementation.

## 3.3 OT2 — source-frame rule versus spectral subspace

Let `g` be the positive-definite spatial metric and define `U^sharp = g^{-1}U`, a g-self-adjoint endomorphism. Let `λ_min` be its least eigenvalue and `E_min=ker(U^sharp−λ_min I)`. Then Rayleigh's principle gives:

\[
\min_{\|v\|_g=1} U(v,v)=\lambda_{\min}(U^\sharp),
\]

and equality holds exactly for unit vectors in `E_min`.

For any orthonormal frame `{e_a}`:

\[
\min_a U(e_a,e_a)\geq\lambda_{\min},
\]

with equality exactly when at least one frame axis lies in `E_min`.

**Do not infer** that Q99-3.7.1a's “frame adapted to the local cascade geometry” is an eigenframe. Produce three separate results:

- fixed source-adapted frame: source rule minimizes the frame-axis values;
- continuous all-unit-direction completion: spectral minimization selects `E_min`;
- eigenframe interpretation: frame axes diagonalize `U^sharp`, so source-axis minimizers lie in `E_min`.

Only identify source selection with `E_min` if the admissible-frame / directional domain is proven. `q_sel=dim E_min` is the spectral multiplicity; `q_frame` counts minimizing source-admissible axes. If the frame interpretation is underdetermined, preserve both and mark source-level q direction multiplicity underdetermined.

## 3.4 OT3 — exact eigenvalue multiplicity and genericity

For `Sym(n)` the stratum with minimum-eigenvalue multiplicity at least q has codimension:

\[
\frac{q(q+1)}2-1.
\]

In the diagonal sector it is `q−1`. Prove by dimension count and exact rational instances for n=3..10, q=1..n. Record isotropy `O(q)` where valid.

This is a matrix-space genericity result. Transfer to first-hit initial data only if the map from admissible initial conditions to the occupancy tensor at its first trigger is proven transverse to the multiplicity stratum. Trigger-surface transversality alone is not enough. If not proved, return `GENERICITY_NOT_TRANSFERRED`.

For I1 comparator, prove precisely which equal-exponent/equal-extent/equal-content strata are invariant. An equality block forces q_sel=m only if that block is globally least. For I3, native flow remains ABSENT by AD-212; the invariant-flow statement is UNDERDETERMINED. An isotropic m-plane of the occupancy tensor forces spectral multiplicity m, not a full-state simultaneous reset.

## 3.5 OT4 and SF1 — uniform content and distinct selection rules

For the ordinary uniform central second moment in a rectangular box:

\[
\widehat M=\frac{\operatorname{diag}(L_1^2,\ldots,L_n^2)}{\sum_b L_b^2},
\]

so least occupancy selects a shortest axis, subject to ties. Prove exact integral and normalization. A kernel extension is allowed only if the kernel family is explicitly scale-covariant and its second moment is proved proportional to `L_a²`; evenness alone is insufficient.

For non-uniform content, give exact counterexamples where `argmin U_a` differs from `argmin L_a`. Compare occupancy, capacity and isoperimetric rules independently.

SF1: exact witness box `(1,1,1,3)`, k=5; recompute both exponent readings of `I_{k−1}` and prove the selected axes differ. Report random-box rates only as NUMERIC_WITNESS. Prove slab-limit agreement without extrapolating it to all shapes. Verdict `SELECTION_RULES_DISTINCT[occupancy vs isoperimetric]`.

For uniform boxes, prove `φ_a=2V/(L_a A_pre)` and therefore `argmax φ_a=argmin L_a=argmin U_a`; this does not restore equivalence to the isoperimetric rule.

## 3.6 CD1 — capacity-drop identity

For an orthogonal product region with constant fibre length:

\[
V=V'\times I_\ell,\qquad
A_{\rm pre}=\ell A(\partial V')+2\operatorname{Vol}(V').
\]

Prove the general product-boundary identity and exact boxes n=2..10. Non-product / warped product geometries receive typed corrections or `NOT_APPLICABLE`.

Under AD-221's conditional KK relation `G_{k−1}=G_k/ℓ`, let:

\[
\phi=\frac{2\operatorname{Vol}(V')}{A_{\rm pre}},\qquad
\frac{C_{k-1}}{C_k}=1-\phi.
\]

If and only if the content transfer has `S^+=(1−f)S^-`, then:

\[
\chi^+=\chi^-\frac{1-f}{1-\phi}.
\]

At `χ^-=1`, derive the trichotomy:

- `f<φ`: `χ^+>1` (post-fold supersaturation);
- `f=φ`: `χ^+=1` (exactly on trigger boundary);
- `f>φ`: `χ^+<1` (no immediate scalar retrigger from the post-fold value).

The KK relation and product region remain `SOURCE_CONDITIONAL`, not native. Matter fibre integration preserves the matter integral under its stated hypotheses. The Weyl term is preserved only if its post-fold value is the fibre average with the correct coupling rescaling; otherwise the deviation is a component of symbolic `f_i`. The RVM energy-exchange equation is not a substitute for an entropy-transfer law.

Reproduce S99 box `(1,2,3,5)`, `f=0` giving `χ⁺=122/62=61/31`, through the production capacity-ratio op, not the old fixture law.

## 3.7 CD2 / CD3 / CD4 — event timing and burst

At `χ^-=1`, prove sign trichotomy as above. At equality, record that the state lies exactly on the trigger surface; whether a new event is executed at the same instant requires explicit event-queue/boundary semantics. Do not equate equality with a transversal crossing.

CD3 may claim a zero-duration burst only under all of the following:

- same local region throughout the subword;
- each stage satisfies the product-region and KK hypotheses;
- content transfer and each stage's `f_i<φ_i` are proved/typed;
- event engine has explicit right-continuous zero-time processing semantics;
- occupancy tensor is homogeneous in the precise H-hom sense required for compression, or the deviation is carried forward;
- each chosen direction is an eigenvector of the current occupancy operator, and the sequential restricted-spectrum rule is valid;
- ties are explicitly handled; no arbitrary eigenvector is silently selected;
- each event is an elementary one-direction source event (`q_source=1`), not one rank-(D−4) event.

Under these conditions, prove the sequential compression result by induction. If no ties and each step removes the current least eigenvector, the removed span is the span of the successively selected lowest eigenvectors; do not claim it is the initial `D−4` lowest eigenspace where degeneracy or changing content invalidates that statement. The retained 3-space is determined only when the spectral gap across the 3/4 cut is nonzero. Exact ties leave a residual moduli space.

Compare sequential burst carrier to direct `T^q` reduction only under S99's declared truncation and exact field-content assumptions. Carrier equivalence is `HARD_CORE_INDISTINGUISHABLE[burst]`, not proof that the event rank is q.

CD4: test the D→4 endpoint. If CD3 hypotheses also hold for 5→4, the burst continues unless a separately established stop condition applies. Record `BURST_ENDPOINT_TENSION[stop requires f_{5→4}≥φ_{5→4}]`; Q99-1403 is a structural observation, not a stop law.

Delayed branch (`f>φ`): post-fold flow/relaxation is absent natively (AD-212). I1 can be computed only as GR_BULK comparator. Native timing is UNDERDETERMINED.

## 3.8 NR1 — source-quoted partial metric reset

Q99-3.7.1b:

\[
h_{ab}=g_{ab}-\frac{(g\cdot n_k)_a(g\cdot n_k)_b}{|n_k|^2}.
\]

On a positive-definite spatial metric, define projector `Π` and `P=I−Π`, so `h=PgP`. Report kernel/fibre dimension `q_metric=rank Π` (equivalently dimension removed from the metric projection); do not call the rank of h the removed rank. Two completions are reported under AD-220:

- SINGLE: `Π=nn^T`, unit `n∈E_min`; `q_metric=1`;
- PROJECTOR: `Π=Π_{E_min}`; `q_metric=q_sel`.

These are interpretations/completions of a **metric component only**. Content, matter, Weyl, gauge and fermion reset components remain ABSENT. Therefore the full `q_event^native` remains `NOT_COMPUTABLE[content/full-state reset absent]` (AD-214). Under PROJECTOR, if `q_sel>1`, record `HARD_CORE_TENSION[metric projection vs q_source]`; under SINGLE, record non-uniqueness of the chosen vector and its moduli. No AD-220 completion is adopted.

Unit-vector choices in an m-dimensional eigenspace form `S^{m−1}`; unoriented axes form `RP^{m−1}`. Determine whether the source's orientation `ε_k` identifies `(n,ε)` with `(-n,-ε)`; if source doesn't say, report both spaces and no adopted quotient.

## 3.9 First-hit / E29 / RVM search

Use exact first positive root of `χ(Φ_t x)−1` for flows that exist, with Sturm isolation. Multi-direction simultaneity is exact equality of first-hit times or an invariant simultaneous stratum (C38); no numerical tolerance. Construct an I1 initial datum off Σ that reaches it, or classify `TRIGGER_NOT_REACHED`; S99 base-on-surface E1 becomes BY_CONSTRUCTION.

Search source for nonlinear `V_k` local update law; I3 remains ABSENT. Test RVM exchange plus GR_BULK only as `SOURCE_CONDITIONAL` comparator. Derive an entropy law only if equation of state / temperature, volume evolution, Weyl contribution and entropy functional are all supplied. Do not infer entropy transfer from energy exchange alone.

## 3.10 P7 local-carrier descent / Q gluing

Construct actual `LocalCarrierAtlas` from the native P7 local construction: 16 complexes, 17 components, 13 shared fibres; every Q plane, edge selector, fermionic carrier and transporter has provenance or ABSENT. No toy atlas for acceptance.

For each component, compute exact variety `Inv_2` of holonomy-invariant 2-planes via Plücker equations. For non-root vertices, output `DETERMINED`, `MODULI[dim]`, or `UNDERDETERMINED[missing datum]` only from native root/edge/transporter data.

Glue by exact fibre product/equaliser over the 13 shared fibres. Outcomes:

- a single point with certificate: Q determined by descent;
- positive-dimensional fibre product: `Q_DESCENT_MODULI[dim]`;
- empty fibre product: `Q_DESCENT_OBSTRUCTED`;
- missing transporter/variety: `GLUING_ABSENT[reason]`.

Path independence: build a spanning forest for each connected component of the finite graph; compute all independent fundamental-cycle transports and their defining relations, plus conjugacy/equivalence data. Prove that identity on the complete cycle generators implies identity on all paths. Do not enumerate a sampled set of paths or imply that a finite path list is all paths when cycles allow infinitely many walks.

Cocycle and descent: formulate transporter data as a functor from the path groupoid (or a stated cover groupoid). State coefficient group and action. Use Čech H¹ only when the cover and coefficient sheaf/group are defined; otherwise report exact groupoid holonomy/cocycle obstruction. Descent uniqueness is up to the declared isomorphism/equivalence. Global section uniqueness requires a separate proof.

Never assign the 276 missing Q values. An absent local datum stays absent (AD-215, Rule 196).

## 3.11 A3 selector theorem

Extend existing A3 selector operations only. Candidate selectors may use native P7 local geometry, edge data and descent output. `E_min` is a spatial object and may be consumed only if an explicit source-derived typed geometric-to-P7-carrier map is certified. Otherwise E_min is excluded from the candidate input and the dependency is recorded absent.

The theorem requires all four:

1. equivariance under the actual native symmetry group;
2. existence of selector output;
3. uniqueness of the star and local A1 edge;
4. compatibility with the actual P7 source structures.

An invariant that distinguishes a star is `INVARIANT_DISTINCTION_ONLY`, not a selector. `A3_SELECTED_NATIVE[candidate]` only if all four have certificates; else `A3 TARGET_SHAPED[failing condition]`. No star index or target-shaped construction.

## 3.12 P7 fermionic / Lorentz realisation

Issue five separate certificates:

1. gauge representation and provenance of existing gauge algebra / 16-Weyl charge table;
2. fermionic state carrier: Z2 grading, Clifford/CAR module and spin-statistics data;
3. Lorentz compatibility: explicit Spin(1,3) action on spacetime spinor factor commuting with internal gauge action, or a precise obstruction/absence;
4. chirality of the actual fermionic representation from its grading, not from the charge table;
5. Dirac / real-structure consistency: J, γ, D signs, first-order condition, KO-dimension.

Separate spacetime spinor bundle and internal finite carrier. Test product realization `Γ(S_{1,3}) ⊗ H_F` only with a certified group action; do not invent it. A bosonic carrier with matching dimensions is `BOSONIC_DIMENSION_MATCH_ONLY`. Global fermionic descent uses the actual local fermionic carriers from the atlas; absent carriers remain absent.

## 3.13 E8 Kac-grading scan

Enumerate nonnegative Kac coordinate vectors `(s_0,…,s_8)` satisfying `Σ a_i s_i=m`, marks `(1,2,3,4,5,6,4,2,3)`, for m=2..16. Expected raw count 3,285, with order counts `[3,5,10,15,27,39,63,90,135,187,270,364,505,670,902]`. Independent enumeration must verify these values. The expected gcd-primitive / non-primitive split is 3,080 / 205; recompute independently. Exclude the identity order-one vector unless explicitly included and labelled.

For each distinct grading class after declared Weyl/diagram equivalence:

- effective order and Kac vector; primitive flag;
- grade-zero subalgebra G0 (zero-labelled nodes plus torus);
- each graded root multiset and dimension, with sum 248;
- exact irreducible G0 constituents of g1, highest weights and multiplicities;
- self-conjugacy / conjugate pairing;
- anomaly tests for applicable simple and abelian factors: SU(n)^3, SU(n)^2U(1), U(1)^3 and mixed abelian terms, gravitational-U(1), and any other anomaly required by the representation; label inapplicable conditions.

`CHIRAL_CANDIDATE` is not an actual fermion construction. Anomaly status is not `ANOMALY_FREE` until the full applicable suite passes. Mark `NATIVE-INDUCED` only with a carrier-induction certificate from native data; otherwise `SCAN`. Multiplicities are structural multiplicities, never generation counts. Cap 4,000; a cap hit is `SEARCH_INCOMPLETE[cap]`, not a negative conclusion.

## 3.14 KK action criterion (AD-217 / AD-222)

Split Q99-3.7.1c into:

(a) compact circle-type direction with radius `r(n_k)`;
(b) KK tower `m_n~n/r`;
(c) claim that the isometry spent by fold is the one along `n_k`.

For each, test whether the exact quote establishes the existence of the circle isometry, its generator/Killing vector and its role in the source-defined fold / fields. A tower formula alone does not prove a globally defined isometry or a native 4D gauge action. Even if criterion is met, output `SOURCE_QUOTED_ACTION_CANDIDATE`; AD-222 remains NOT YET. KK truncation consistency, radion stabilization and massive-mode treatment remain separate. K1a/K1b remain comparator-only.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Scope |
|---|---:|---:|---|
| A | T8061–T8075 | 15 | Preflight, S99 reproduction, public hygiene, errata, ADs/rules, quotes, preregistration |
| B | T8076–T8105 | 30 | Occupancy tensor, spectral/source-frame distinction, codimensions, SF1, CEEA operation groups |
| C | T8106–T8130 | 25 | Capacity drop, timing, burst, endpoint, `CompactificationCascadeAlgebra` |
| D | T8131–T8142 | 12 | Metric reset, first hit, E29, nonlinear-law/RVM search, conditional variational algebra |
| E | T8143–T8167 | 25 | P7 descent, Q gluing, all-path groupoid, A3 selector theorem |
| F | T8168–T8185 | 18 | E8 Kac scan, chirality and full anomaly tests |
| G | T8186–T8205 | 20 | KK criterion, fermionic/Lorentz audit, E33 extensions |
| H | T8206–T8230 | 25 | SST integration, regressions, architecture, verification, release |

Every task below is ★ and must receive one terminal verdict, provenance, dependency and task-specific evidence pointer.

## Block A — Preflight, S99 reproduction, hygiene merge, errata and preregistration (T8061–T8075)

**T8061 — ★ Live repository preflight.** Fetch the actual branch and record full HEAD/tree/parents/timestamps, default-branch relation and available dirty state. Compare against expected `fa02f96d…`, parent `bc3a78d…`, root tree `0e702278…`, `groupimp` tree `0ac95497…`; refresh values. Record missing paths and root hygiene issues.

**T8062 — ★ S99 bundle and release verification.** Locate the real `session99.bundle`; verify full SHA-256 against `119da6fb…5255121`; list refs and verify S80–86, S88–99 and S97-wip. Validate PREREG/FLOW/FINAL ancestry and the actual S99 release manifest. Short refs are not sufficient proof; resolve full commits from bundle.

**T8063 — ★ Audit-input recovery.** Recover `Session99_audit.md`, S90–S99 prompts and inputs from verified bundle refs or source. Verify SHA-256. If unavailable, record SOURCE_INPUT_MISSING and do not reconstruct a supposed original audit file.

**T8064 — ★ S100-MERGE public reconciliation.** Two-parent merge S99-FINAL and live public head. Restore the 42 paths from the verified S98/S99 manifest; restore coverage shards and modified docs; remove tracked >20 MiB monolith and `pax_global_header`; restore `.gitignore`, `.gitattributes` and file modes. Do not invent deleted-path lists; derive exact list from comparison.

**T8065 — ★ S99 reproduction.** From fresh clone of verified bundle, run `check_independent99.py` 117 checks, `verify_session99.py` bundle/pre-release 218 checks, public-tree 214 checks with its exact four deltas, mutants and reproduce script. Run S99 Maven chunks on S99-FINAL tree; classify all1880 NPE.

**T8066 — ★ Correction register E29–E36 and SF1.** Write `CORRECTIONS_S100.md` with source/file/line, exact issue, repair task and regression for each; include SF1 exact witness.

**T8067 — ★ AD ledger.** Record AD-212–218 as ANSWERED_BY_AUTHOR; AD-219–223 as DEFAULT_PENDING_AUTHOR; carry AD-1–211; AD-97 NOT YET; AD-85 pending. Encode AD-218 architecture exactly. Emit `AUTHOR_DECISIONS_S100.json`.

**T8068 — ★ Rules and correction locks.** Encode Rules 182–196 and C40–C60 plus carried Rules 1–181 / C1–C39 in `RULEBOOK_S100.json`; one positive and one negative executable test per new rule/lock.

**T8069 — ★ Architecture inventory.** Regenerate inventory with existing algebra classes, ops, builders, `ConcreteMathematics` initialization order, CEEA operation groups, current P7 algebra, A3 selection operations, fermionic carrier and exact STRICT Lorentz restriction location. Include all six E33 targets.

**T8070 — ★ S100 quote pack.** Re-verify every Q99 quote and hash; add Q100-3.7.2b, Q100-3.6, Q100-3.7.3, fermion/Lorentz/generation quotes. Enumerate source-missing inputs explicitly.

**T8071 — ★ Typed schema plan.** Specify `OccupancyTensorResult`, `SelectionSubspaceResult`, `SourceFrameSelectionResult`, `SelectionCodimensionResult`, `SelectionRuleComparison`, `ProductRegionResult`, `CapacityRatioResult`, `TimingBranchResult`, `BurstResult`, `CascadeHistory`, `MetricResetResult`, `FirstHitResult`, `HardCoreTestResult`, `LocalCarrierAtlas`, `InvariantPlaneVariety`, `QExtensionResult`, `PathIndependenceResult`, `DescentResult`, `A3SelectorTheoremResult`, `FermionicRealizationResult`, `KacGradingResult`, `QuoteCriterionResult`, `SST100Inputs/Result`. Include `q_sel`, `q_frame`, `q_sat`, `q_metric`, `q_event^native`, `q_burst`, `N_events`, and provenance separately.

**T8072 — ★ SF1 / CD1 preregistration witnesses.** Freeze exact `(1,1,1,3)` SF1 witness under both exponent readings and `(1,2,3,5)`, `f=0`, 61/31 CD1 reproduction before production code.

**T8073 — ★ Capacity plan.** Publish priority and allowed resource-limited tasks; descent core, A3 theorem, fermionic five-way record and Block B/C core cannot be silently skipped.

**T8074 — ★ Preregistration.** Freeze predictions, hypotheses, exact counterexamples, source-frame readings, eigenvalue multiplicity checks, CD1–CD4 limits, SINGLE/PROJECTOR outcomes, P7 and E8 stopping rules.

**T8075 — ★ S100-PREREG commit.** Commit preregistration before every production FLOW commit; record SHA/tree and commands run before prereg.

## Block B — Occupancy, selection, multiplicity, SF1 and CEEA groups (T8076–T8105)

**T8076 — ★ `SymmetricTensorSelection` theory.** General mathematics only; spatial metric endomorphism, exact symmetric rational bilinear forms, characteristic/minimal polynomials, exact eigenvalue isolation and multiplicities. No CCDR constants.

**T8077 — ★ `occupancy-tensor` operation.** Consume typed content model, region and kernel status; compute U exactly or symbolically; branches POSITIVE_MEASURE / SIGNED / SOURCE_FAITHFUL; trace, support and provenance certificates.

**T8078 — ★ OT1 frame identity.** Prove `U_a=e_a^T U e_a` in every orthonormal source frame; test exact rational rotated frames and metric covariance.

**T8079 — ★ OT1 trace identity.** Prove `tr_g U=S_total` only under verified trace normalization and support condition; derive scalar χ relation. Record zero-moment and alternate-normalization cases.

**T8080 — ★ OT1 sign structure.** Positive measure implies PSD; signed measure reports exact inertia and negative-contribution witnesses; do not call negative minimum “sparsest” without a semantics certificate.

**T8081 — ★ Kernel-independence certificate.** Classify each OT claim as independent, dependent or source-unspecified over a precisely declared admissible kernel class. Evenness alone does not imply scale-law.

**T8082 — ★ Spectral selection subspace.** Compute `U^sharp=g^{-1}U`, `E_min`, `λ_min`, `q_sel=dim E_min`; exact characteristic/minimal polynomial multiplicity certificate.

**T8083 — ★ OT2 Rayleigh theorem.** Prove continuous minimization and frame-axis inequality/equality characterization; give a rotated non-eigenframe example where diagonal-axis minimum is not spectral minimum.

**T8084 — ★ Adapted-frame readings.** Test fixed source frame, all-unit-direction completion, and eigenframe interpretation. State exactly which is SOURCE_QUOTED, SOURCE_DERIVED or conditional; compute `q_frame`; do not identify it with `q_sel` absent certificate.

**T8085 — ★ OT3 codimension.** Prove general codimension `q(q+1)/2−1` and diagonal-sector `q−1`; exact dimension checks n=3..10, q=1..n, isotropy group.

**T8086 — ★ OT3 trigger genericity.** Prove transfer to initial conditions only when first-hit occupancy map is transverse to eigenvalue stratum. Otherwise `GENERICITY_NOT_TRANSFERRED`; trigger-surface transversality alone is explicitly rejected.

**T8087 — ★ I1 invariant isotropy strata.** Prove flow invariance only for actual equal-exponent/equal-extent/equal-content conditions. Show that tied block must be globally minimum to force q_sel=m; include tied non-minimum counterexample.

**T8088 — ★ I3 isotropy.** Symbolic CCDR content: isotropic m-plane gives spectral multiplicity m. Native flow invariance UNDERDETERMINED under AD-212; no fixture.

**T8089 — ★ OT4 uniform box.** Prove ordinary uniform central moment exactly; `argmin U_a=argmin L_a`. Kernel extension only for explicit scale-covariant family with proven moment proportionality.

**T8090 — ★ Non-uniform content witnesses.** Exact examples where least occupancy does not select shortest extent; include thin but matter-rich direction and signed-measure caveat.

**T8091 — ★ Selection-rule comparison.** Compare occupancy, capacity and isoperimetric rules on typed regions; distinct output sets and hypotheses.

**T8092 — ★ SF1 exact counterexample.** Prove `(1,1,1,3)` selects different axes under occupancy/capacity and isoperimetric criteria with both exponent readings; slab-limit proof; random rates only NUMERIC_WITNESS.

**T8093 — ★ Capacity and occupancy on uniform boxes.** Prove `φ_a=2V/(L_a A_pre)`, so `argmax φ=argmin L=argmin U` under uniform-box hypotheses; do not extend to all nonuniform content.

**T8094 — ★ Selection/reset interface.** Feed E_min to NR1 after T8133; report SINGLE and PROJECTOR as metric-only completions and preserve q_event native absent.

**T8095 — ★ Hard-core test.** Issue per-instance test distinguishing generic spectral multiplicity, source-frame tie, forced isotropy, metric PROJECTOR tension, burst indistinguishability and full-reset untestability.

**T8096 — ★ I1 vertical slice.** Uniform box through production CEEA / MathTool / typed flow: occupancy → source-frame result → spectral subspace → codimension → hard-core record.

**T8097 — ★ I3 vertical slice.** CCDR symbolic content with kernel SOURCE_FAITHFUL; symbolic E_min and q_sel; q_frame only when source frame data exists; q_sat and native flow stay ABSENT.

**T8098 — ★ E3 reclassification.** Reissue E3: tensor/selection conclusions SOURCE_DERIVED only to the justified level; preserve distinction from directional saturation and native reset. Historical changes additive.

**T8099 — ★ SpatialFibration operation group.** Product-region certificate and fibre-volume-area; reject non-product or warped regions without correction terms.

**T8100 — ★ Compactification amount table v2.** For D=5..11 and SINGLE/PROJECTOR, immediate/equality/delayed cases, report q_source, q_sel, q_frame, q_sat, q_metric, q_event^native, q_event^cmp, q_burst, N_events, q_eff with provenance; unknowns explicitly ABSENT/NOT_COMPUTABLE.

**T8101 — ★ Register selection family.** Register occupancy, selection-subspace, source-frame selection, codimension, rule comparison, hard-core, compactification amount v2 and product-region operations through existing registrar.

**T8102 — ★ Typed graph rejections (selection).** Reject non-eigenframe diagonal treated as spectral minimum, numeric multiplicity, q_sat from U, wrong kernel extension, nonuniform OT4, isoperimetric equivalence and full-reset inference from metric projection.

**T8103 — ★ Independent checker Block B.** Python independent exact proofs: trace/frame, spatial metric covariance, Rayleigh, codimensions, uniform integral, SF1 and capacity/occupancy box identity.

**T8104 — ★ Mutants Block B.** At least 14: raw-coordinate eigenvalues, non-eigenframe diagonal, numeric multiplicity, missing trace normalization, wrong codimension, OT4 nonuniform, even-kernel overclaim, q_sat:=q_sel, q_source derived from genericity, silent PROJECTOR, signed→PSD, no first-hit transversality, metric reset called full reset, q_frame=q_sel without proof.

**T8105 — ★ Block B regressions and ledger.** Reproduce S99 E1–E6, record E29/E30 repairs, list all Block B verdicts and capacity usage.

## Block C — Capacity drop, timing, burst and `CompactificationCascadeAlgebra` (T8106–T8130)

**T8106 — ★ `CompactificationCascadeAlgebra`.** ConcreteAlgebra<CascadeHistory>, real domain predicate, typed event word, ops/laws as §3.1; instantiate in `ConcreteMathematics` after CEEA; MathTool discovery and invalid-history rejection.

**T8107 — ★ Capacity-ratio operation.** Consume product-region certificate plus explicit KK premise AD-221; output `C_post/C_pre=1−φ` with exact hypotheses.

**T8108 — ★ Product-boundary identity.** Prove `A(∂(V'×Iℓ))=ℓA(∂V')+2Vol(V')` for orthogonal constant-length product; boxes n=2..10; nonproduct negative tests.

**T8109 — ★ S99 61/31 reproduction.** Production operation reproduces `(1,2,3,5)`, f=0, χ+=122/62=61/31; correct E31 provenance.

**T8110 — ★ Content transport.** Prove matter fibre-integral preservation under stated conditions; Weyl contribution only under fibre-average/coupling law; deviations remain symbolic f components.

**T8111 — ★ Timing trichotomy.** Prove χ+=(1−f)/(1−φ) at χ−=1; `f<φ`, `f=φ`, `f>φ` certificates. Equality is exactly on trigger surface; event execution requires explicit event-queue boundary semantics.

**T8112 — ★ Shortest axis / capacity.** Prove box `argmax φ=argmin L`; state general product-region conditions and counterexamples outside them.

**T8113 — ★ Compression-order lemma.** If n is an eigenvector, restriction spectrum is the remaining spectrum; prove exact under H-hom and calculate deviation otherwise. Tie handling explicit.

**T8114 — ★ Conditional burst theorem.** Prove sequential rank-one zero-time burst only under all §3.7 hypotheses, same local region, event queue semantics, product/KK premises, `f_i<φ_i`, H-hom and sequential eigenvector selection. Do not claim initial D−4 lowest eigenspace if degeneracy/content variation invalidates it.

**T8115 — ★ Burst versus direct T^q.** Under exact S99 truncation/field content, compare carriers; `HARD_CORE_INDISTINGUISHABLE[burst]` only at carrier level. Each event remains rank one.

**T8116 — ★ Retained-space ties.** Exact tie at spectral cut gives residual moduli / underdetermination; compute codimension under OT3 conditions and state when genericity transfer applies.

**T8117 — ★ Burst decomposition / q_eff.** Unique maximal zero-duration subwords per region; q_burst is count; q_eff additive only for histories with reset-rank certificates; distinguish metric-only/prescribed/comparator accumulations.

**T8118 — ★ Endpoint check CD4.** Evaluate 5→4 under burst hypotheses; record `BURST_ENDPOINT_TENSION[stop requires f_5→4≥φ_5→4]` or derive a source-supported stop. Q99-1403 observational statement only.

**T8119 — ★ Delayed branch.** On I1 GR_BULK comparator compute exact τ_retrigger or NO_RETRIGGER. I3 native flow and relaxation stay ABSENT; no native timing inference.

**T8120 — ★ Direct-vs-burst operation.** Same data, exact carrier equality only under declared truncation and all reset assumptions; separate event history and reset rank.

**T8121 — ★ I1 cascade.** Symbolic f_i and exact uniform-box selection/capacity through D=5..11; no fixture decides timing.

**T8122 — ★ I3 cascade.** Symbolic CCDR content with absent native flow/reset; verify fail-closed propagation and symbolic branch inequalities only.

**T8123 — ★ Hard-core from cascade.** Per branch decide consistency, tension, unobservability or burst-indistinguishability; no new premise.

**T8124 — ★ Register cascade family.** Register typed capacity/timing/burst/endpoint/direct-vs-burst/history operations through `CompactificationCascadeAlgebra`; legacy fold-avalanche delegates, not duplicate engine.

**T8125 — ★ Typed graph rejections cascade.** Reject fixture χ+, numeric f, burst-as-rank, missing reset/capacity op IDs, wrong product metric, compression without H-hom, multi-region burst merger and equality treated as strict crossing.

**T8126 — ★ AD-205 and S99 cascade regression.** Reproduce fold-cascade-dynamics and fold-avalanche hash b9518643… through new algebra; preserve identity regression.

**T8127 — ★ Independent checker Block C.** Exact area formula, 61/31, trichotomy, compression, event queue and endpoint conditions.

**T8128 — ★ Mutants Block C.** At least 12: fixture χ+, numeric f, dropped caps term, wrong ratio, compression without H-hom, burst as rank-q, relaxation consulted for immediate case, equality misclassified, endpoint stop asserted, nonproduct accepted, cross-region burst, nonadditive q_eff.

**T8129 — ★ Vertical slice cascade.** End-to-end I1 MathTool/typed flow: product box → occupancy → selection → metric projection → capacity ratio → timing → burst → endpoint, with honest metric-only reset qualification. I3 negative slice must preserve ABSENT.

**T8130 — ★ Block C ledger.** Record CD1–CD4 verdicts, all hypotheses and block capacity.

## Block D — Reset, first-hit, source search and variational algebra decision (T8131–T8142)

**T8131 — ★ Native action / kinetic search.** Scan quoted CCDR source for native action/kinetic/variational structure governing occupancy/extent. Quote or SOURCE_INPUT_MISSING; decide whether conditional `ConstrainedVariationalStabilityAlgebra` can be created.

**T8132 — ★ Conditional variational algebra or written non-creation proof.** If native quote exists, define carrier/domain/ops/laws and vertical slice. Otherwise `NOT_CREATED[no native action]`; GR_BULK Hessians remain comparator and cannot feed STRICT.

**T8133 — ★ Metric-projection-reset.** Implement h=PgP with SINGLE `Π=nnᵀ` and PROJECTOR `Π=Π_Emin`; source-quoted partial metric status; exact spatial kernel rank `q_metric`; content/full-state reset ABSENT.

**T8134 — ★ Metric rank and q_event status.** Prove kernel dimension equals rank Π; SINGLE q_metric=1; PROJECTOR q_metric=q_sel. Full q_event native stays NOT_COMPUTABLE. Tension only on PROJECTOR metric completion when q_sel>1; no full reset claim.

**T8135 — ★ Constraint transport.** Test projected metric constraint implications on I1 and compare with KK map; projection is not KK reduction. I3 full reset constraints absent.

**T8136 — ★ SINGLE completion moduli.** For m>1, unit vector choices S^(m−1), unoriented axes RP^(m−1); orientation-pair relation separately evaluated. Isometry under O(m) only if all input data share that isotropy; otherwise prove non-isometry or underdetermination.

**T8137 — ★ First-hit operation.** Exact least positive root for real flows; exact multi-direction coincidence; source-frame and spectral directions are not simultaneous unless first-hits exactly coincide or invariant simultaneous stratum certified.

**T8138 — ★ E29 repair and E1/E2 reissue.** Off-Σ I1 initial datum reaches Σ or TRIGGER_NOT_REACHED; S99 on-Σ E1 relabelled BY_CONSTRUCTION; reissue comparator/native statuses, I3 ABSENT.

**T8139 — ★ RVM conditional flow search.** Test RVM exchange plus GR_BULK; do not equate energy exchange with entropy transfer absent equation of state, temperature, volume evolution and Weyl entropy evolution.

**T8140 — ★ No-map theorem update.** Test whether occupancy selection resolves S99 axis nonuniqueness under source-frame and spectral readings; report per stratum and completion.

**T8141 — ★ Independent checker/mutants Block D.** Projection kernel rank, no full reset, S/R moduli, first-hit roots, E29; at least 8 mutants including Spin/orientation, silent completion, numeric root, fabricated entropy law.

**T8142 — ★ Registration and Block D ledger.** Register metric-reset, first-hit, trigger-reached and optional variational operation; typed graph and capacity ledger.

## Block E — P7 local-carrier descent, Q gluing, A3 selector (T8143–T8167)

**T8143 — ★ FiniteCategoryAlgebra initialization fix.** Fix `ConcreteMathematics` field initialization order; add invariant-plane / Q fibre category support; regression dependants.

**T8144 — ★ LocalCarrierAtlas.** Actual P7 atlas: 16 complexes, 17 components, 13 shared fibres; each local Q plane, edge selector, fermionic carrier and transporter has provenance or ABSENT; domain rejects unprovenanced data.

**T8145 — ★ EquivariantLocalCarrierDescentAlgebra.** ConcreteAlgebra<LocalCarrierAtlas>; implement overlap, invariant variety, q-extension/fibre-product, equivariant transport, path-groupoid, cocycle, descent, obstruction, edge compatibility and fermionic descent. Laws with exact assumptions; instantiate and MathTool discovery.

**T8146 — ★ Invariant-plane variety operation.** Exact Plücker equations for each holonomy-invariant 2-plane variety, irreducible components and dimension.

**T8147 — ★ Fifteen component varieties.** Compute all 15 missing-unique-plane component varieties exactly; rational points and moduli.

**T8148 — ★ Q non-root extension uniqueness.** For every non-root vertex, `DETERMINED`, `MODULI[dim]` or `UNDERDETERMINED[missing datum]`; no assignment.

**T8149 — ★ Full path-groupoid independence.** Spanning forest, fundamental cycle generators and all groupoid relations; exact transporter holonomy on every generator; prove equivalent to all-path independence. No sampled paths.

**T8150 — ★ Q fibre-product operation.** Exact equaliser/fibre product over 13 shared fibres, using native transport only.

**T8151 — ★ QD1.** Unique point / moduli / empty obstruction / absent input; fibre-product certificate required.

**T8152 — ★ Overlap recount.** Recount 277 candidates; classify all 276 LOCAL_DATA_ABSENT/unresolved entries individually by reason; no filling.

**T8153 — ★ Cocycle / obstruction.** Define path-groupoid functor, coefficient group and relations; compute holonomy obstruction. Use Čech H1 only if cover/sheaf hypotheses are provided; otherwise groupoid result.

**T8154 — ★ Global descent existence and uniqueness.** Prove existence and uniqueness up to specified isomorphism or give obstruction; global-section uniqueness is a separate condition. Tannakian object only if descent succeeds.

**T8155 — ★ Edge-selector compatibility.** Compare native local A1 edge data across all shared fibres; compatible / incompatible / underdetermined per overlap.

**T8156 — ★ No-assignment scan.** Static/runtime scan verifies Q, edge and fermion data enter only through provenance-backed atlas, invariant variety, extension or fibre-product operations.

**T8157 — ★ A3 selector theorem specification.** Extend existing A3 ops; require equivariance, existence, uniqueness and P7 compatibility with certificates. Add explicit prerequisite `GeometricToCarrierMap` if E_min is used.

**T8158 — ★ A3 candidates.** Candidate sources only native local geometry, edge data, descent data; E_min only after certified native geometric-to-carrier map. Invariants merely distinguishing star labelled INVARIANT_DISTINCTION_ONLY.

**T8159 — ★ A3 equivariance.** Exact group action and equivariance checks for each candidate.

**T8160 — ★ A3 existence / uniqueness.** Exact selector existence and uniqueness of star and local A1 edge; ties/empty output typed.

**T8161 — ★ A3 compatibility / verdict.** Native compatibility certificates; `A3_SELECTED_NATIVE` only if all four theorem conditions hold; otherwise TARGET_SHAPED with exact failing condition.

**T8162 — ★ Spectral constructor rerun.** Run finite spectral constructor only on actual selector/descent output; axioms and E33 FiniteDiracModuli operations; no target injection.

**T8163 — ★ Register descent/Q/A3 family.** Register atlas, path, Q variety, extension, fibre product, descent, A3 theorem; typed graph edges and dependencies.

**T8164 — ★ Graph rejections descent/A3.** Reject assigned plane, missing provenance, moduli called unique, sampled path test, invariant-as-selector, star index, E_min passed without geometric-to-carrier certificate.

**T8165 — ★ Independent checker Block E.** Independently verify varieties, path cycles, Q extension, fibre product, recount and all A3 conditions.

**T8166 — ★ Mutants Block E.** At least 10: assigned plane, skipped holonomy, fibre product without transport, false uniqueness, sampled path, wrong cohomology, invariant-as-selector, star index, default-fill absent, E_min type confusion.

**T8167 — ★ Block E ledger.** Full Q/descent/A3 terminal record and capacity.

## Block F — E8 Kac-grading scan and anomaly/chirality audit (T8168–T8185)

**T8168 — ★ RootSystemAlgebra Kac extension.** Add Kac coordinate enumeration and grading-by-labels. Verify 3,285 raw coordinate vectors, per-order counts, gcd primitive split and effective-order/dedup semantics.

**T8169 — ★ Grade-zero subalgebra.** Compute G0 from zero labels and torus; exact type and dimension.

**T8170 — ★ Graded root pieces.** Compute each g_j root multiset and exact dimensions; verify total 248.

**T8171 — ★ MatrixLieRepresentationAlgebra constituents.** Exact irreducible G0 constituents of g1, highest weights and multiplicities.

**T8172 — ★ Graded self-conjugacy.** Determine dual/conjugate pairing of g1 as G0 module; CHIRAL_CANDIDATE only under stated complex-representation test.

**T8173 — ★ Full applicable anomaly tests.** SU(n)^3 and applicable mixed/abelian/gravitational-abelian anomalies; distinguish subtest pass from anomaly-free result.

**T8174 — ★ Scan orders 2–10.** Complete bounded enumeration and per-grading table.

**T8175 — ★ Scan orders 11–16.** Complete if within cap; max 4,000; SEARCH_INCOMPLETE on cap.

**T8176 — ★ Native-induced classification.** Native-induced only with carrier induction certificate; otherwise SCAN. Re-derive existing 2A4 Z5 status.

**T8177 — ★ Multiplicity report.** Exact multiplicities for chiral candidates; firewall: not family count.

**T8178 — ★ Anomaly-qualified chiral candidates.** List candidates passing every applicable anomaly test; otherwise SU(n)^3_SUBTEST_PASS or PARTIAL only.

**T8179 — ★ E8→SM chain recompute.** Recompute only on NATIVE-INDUCED gradings; no embedding unless independently derived; no inserted SM data.

**T8180 — ★ Non-insertion scan.** Reject hardcoded hypercharge, SM subgroup, family count or representation dimension in production.

**T8181 — ★ LocalBRSTCohomologyAlgebra extension.** Anomaly descent on actual derived graded piece; otherwise typed NOT_APPLICABLE.

**T8182 — ★ KacGradingResult.** Typed result includes Kac vector, effective order, primitive flag, G0, all pieces, constituents, conjugacy, anomaly status and NATIVE-INDUCED/SCAN.

**T8183 — ★ Register E8 family.** Register Kac scan, constituents and anomaly operations; typed flow.

**T8184 — ★ Independent E8 checker.** Independently enumerate Kac vectors; verify counts, G0 dimensions, sum dimensions 248 and selected conjugacy cases.

**T8185 — ★ E8 budget and ledger.** Candidate count, time/memory, cap, coverage, complete/incomplete verdict.

## Block G — KK criterion, fermionic/Lorentz, E33 extensions (T8186–T8205)

**T8186 — ★ KA1 quote decomposition.** Exact quote hashes for circle/radius, KK tower and isometry-along-fold claims.

**T8187 — ★ KA1 criterion.** Test whether quote establishes circle isometry, generator/Killing vector and role in fold/fields. Result CRITERION_MET/PARTIAL/NOT_MET; even MET gives only SOURCE_QUOTED_ACTION_CANDIDATE; AD-222 remains NOT YET.

**T8188 — ★ Fermionic five-way record.** Typed record with independent certificates for gauge representation, fermionic state carrier, Lorentz compatibility, actual chirality, and J/γ/D consistency.

**T8189 — ★ Gauge representation provenance.** Audit P7 gauge algebra and 16-Weyl table construction/provenance; no promotion based on table alone.

**T8190 — ★ Fermionic state carrier.** Z2 grading, Clifford/CAR module and spin-statistics; classify bosonic dimension matches correctly.

**T8191 — ★ Lorentz compatibility.** Locate STRICT Lorentz restriction and premise. Test product spacetime spinor/internal carrier construction; explicit Spin(1,3) and gauge commuting actions or exact absence/obstruction.

**T8192 — ★ Chirality of actual representation.** Derive from certified fermionic grading and conjugate pairing; not from charge table.

**T8193 — ★ Dirac / real structure.** J, γ, D signs, first-order, KO dimension on certified carrier only.

**T8194 — ★ Fermionic carrier descent.** Descent of actual local fermionic carriers; global result or obstruction, absent remains absent.

**T8195 — ★ SpinGeometryAlgebra extension.** Fold-fibre spin lifts and lift cocycle for NR1 metric fibre; both structures retained.

**T8196 — ★ Equivariant Dirac on candidate action.** Only if KA1 meets criterion; otherwise NOT_APPLICABLE. Index/chirality claims remain bounded by action and spin data.

**T8197 — ★ Index transport along burst.** Compare sequential and direct torus index only under all valid action/spin/truncation hypotheses; odd-dimensional index caveat preserved.

**T8198 — ★ Anomalies on derived pieces.** Run only on NATIVE-INDUCED chiral or certified fermionic carrier; otherwise NOT_APPLICABLE.

**T8199 — ★ E33 completion audit.** FiniteCategory, RootSystem, MatrixLie, SpinGeometry, LocalBRST, FiniteDiracModuli; add ops/laws/CCDR vertical slice or written mathematical negative proof. Initialization order is not a negative proof.

**T8200 — ★ ExceptionalLie / EquivariantIndex consolidation.** Delegate to extended algebras where justified; avoid duplicate op path.

**T8201 — ★ Typed result v2.** ChiralSectorResult and FermionicRealizationResult with action, spin, Dirac, index, anomaly and component provenance.

**T8202 — ★ Registration / graph rejections chiral and fermion.** Register KK criterion, spin lift, burst index, fermionic realization and Lorentz compatibility; reject gauge table as fermionic carrier, chirality from gauge table and unsupported Lorentz assertion.

**T8203 — ★ Independent checker Block G.** Quote hashes, Kac branch evidence where relevant, spin lifts, grading, Clifford, Lorentz commutation and J/γ/D signs.

**T8204 — ★ Mutants Block G.** At least 10: quote changes adoption, action without quote, chirality from torus, silent spin structure, anomaly on underived rep, bosonic carrier accepted, gauge-table chirality, Lorentz restriction dropped, odd-dimensional index mislabeled, E8 multiplicity called family.

**T8205 — ★ Block G regression / ledger.** Reproduce S99 K1a/K1b and spin-lift evidence; exact Block G outcomes.

## Block H — Integration, gates, verification and release (T8206–T8230)

**T8206 — ★ SST100Inputs.** Same-run MathTool typed results only; each field has producing op ID, run ID, input/result/upstream hashes and provenance.

**T8207 — ★ Arrow certificates.** Certify each structural arrow independently: trigger; selection; mode→fold; fold→metric reset; reset→full carrier; capacity→retrigger; retrigger→cascade; fold→Q atlas; Q local→global; Q→A3; A3→finite; gauge→fermionic; finite→SM/E8; index/chirality. Missing arrows stay missing.

**T8208 — ★ STRICT gate.** Only NATIVE/DERIVED/SOURCE_DERIVED meeting kernel/content independence closes; SOURCE_CONDITIONAL/comparator cannot close.

**T8209 — ★ SPLIT_ALL gate.** Separate result; AD-85 pending, do not infer author adoption.

**T8210 — ★ FIXTURE gate.** Fixture never closes arrow; executable rejection test.

**T8211 — ★ Common origin.** Fold→Q, Q→A3, E8 chain; preserve COMMON_ORIGIN_NOT_DERIVED absent full typed evidence.

**T8212 — ★ Evidence granularity.** Every task has unique assertion ID and its own evidence; reject shared generic status as sole evidence.

**T8213 — ★ Regressions S93–S99.** Reproduce historical typed outputs; all S100 changes are additive RECLASSIFIED_S100 records.

**T8214 — ★ Architecture acceptance.** End-to-end test per family, five CEEA groups, both new algebras and every E33 extension through production ConcreteMathematics / MathTool / typed graph.

**T8215 — ★ Maven focused.** Offline from module root on S100-FINAL tree; record tree SHA; Maven only, no manual javac.

**T8216 — ★ Maven regression chunks.** S99, S98, S97, S96, S95, S94, S88_93, S80_86, S70_79 on FINAL; classify all1880 NPE.

**T8217 — ★ Independent checker.** `check_independent100.py`, no Java session imports and no Java-produced expected values; exact count.

**T8218 — ★ Verifier.** `verify_session100.py` ≥130 environment-independent checks plus architecture and rule scans; run bundle and public profiles; report each exact count / history-dependent check.

**T8219 — ★ Mutation suite.** ≥80 mutants across every operation family, source guard, q-rank distinction, P7, E8, fermion, release and provenance.

**T8220 — ★ Coverage.** Regenerate shards/index, concept count ≥ S99 baseline 5507, no tracked file ≥20 MiB, no monolith.

**T8221 — ★ Public-tree profile.** Check missing paths, deletions, modes, coverage hashes, `.gitattributes`, `.gitignore`, archive artifacts.

**T8222 — ★ Public delta and WEB_UPLOAD_FIXUP.** Generate against actual live head; per-path additions/deletions/modes/shards, upload route; do not include local monolith or stale shards.

**T8223 — ★ Bundle.** `session100.bundle` includes refs S80–86, S88–100, S97-wip and every cited ref.

**T8224 — ★ Release fixpoint.** Fresh clone from bundle; regenerate outputs; committed tree equals regenerated tree.

**T8225 — ★ Fold-event theorem document.** `FOLD_EVENT_THEOREM_S100.md`: OT1–OT4, source-frame distinction, SF1, NR1, E1–E6, hard-core tests and q table v2.

**T8226 — ★ Cascade and P7 documents.** `CASCADE_S100.md`, `P7_DESCENT_A3_S100.md`, `FERMIONIC_REALIZATION_S100.md`, E8 and KK documents with exact hypotheses and terminal status.

**T8227 — ★ Report / handoff / manifest.** `SESSION100_REPORT_T8061_PLUS.md`, `SESSION100_HANDOFF.md`, `RELEASE_S100.json`, full SHA-256s.

**T8228 — ★ Hash consistency.** FINAL, release JSON, bundle, delta, handoff and T8231 pointer mutually consistent.

**T8229 — ★ Author questions.** AD-224 onward only; do not reopen answered ADs; each question has conservative default.

**T8230 — ★ Terminal ledger.** All 170 tasks have one verdict, evidence, provenance and dependency; set next pointer T8231.

---

# 5. REQUIRED DEPENDENCY ORDER

Block A first. T8061–T8074 establish inputs, merge, reproduction, errata, ADs, rules, inventory, quote pack and preregistration. T8075 must precede every production FLOW commit.

Block B:

- T8076→T8077→T8078–T8081 (OT1).
- T8082→T8083→T8084 (spectral and frame distinction).
- T8085→T8086→T8087–T8088 (codimension and trigger genericity).
- T8089→T8090 (uniform and nonuniform content).
- T8091→T8092→T8093 (SF1 and capacity comparison).
- T8094 depends on T8133 and is finalized after Block D.
- T8095 depends on T8115–T8116.
- T8096–T8098 after core results; T8099→T8100; T8101–T8105 follow.

Block C requires T8082, T8099 and source/geometry certificates:

- T8106→T8107→T8108→T8109→T8110→T8111→T8112.
- T8113→T8114→T8115→T8116.
- T8117→T8118.
- T8119 is independent comparator branch.
- T8120–T8130 follow, with I3 absent propagation distinct from I1 comparator run.

Block D:

- T8131 decides T8132.
- T8133 requires T8082; then T8134→T8135→T8136.
- T8137→T8138.
- T8139 independent; T8140 needs T8083; T8141–T8142 follow.

Block E independent of B–D except:

- T8143→T8144→T8145.
- T8146→T8147.
- T8148→T8149→T8150→T8151→T8152→T8153→T8154→T8155→T8156.
- T8157→T8158→T8159→T8160→T8161; T8158 needs T8082 only through certified geometric-to-carrier bridge and T8154 descent output.
- T8162 after T8161; T8163–T8167 follow.

Block F:

- T8168→T8169→T8170→T8171→T8172→T8173.
- T8174→T8175→T8176→T8177→T8178→T8179; then T8180–T8185.

Block G:

- T8186→T8187.
- T8188→T8189→T8190→T8191→T8192→T8193→T8194; T8194 needs T8145/T8154.
- T8195 needs T8133; T8196 needs T8187; T8197 needs T8117; T8198 needs T8178 or T8192.
- T8199–T8205 then consolidate.

Block H after block terminals:

- T8206→T8207→T8208–T8211.
- T8212–T8221.
- T8222–T8223.
- T8224 fixpoint before T8225–T8230.

After T8075, E/F/G may run in parallel with B–D except stated dependencies. P7 must not wait for compactification results. A missing prerequisite yields `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`, never a hand-supplied object.

---

# 6. IMPLEMENTATION REQUIREMENTS — MANDATORY ARCHITECTURE

## 6.1 Non-negotiable pipeline

All production code follows:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

Direct builder calls are permitted only in unit tests and independent checkers. Production calculations that bypass MathTool/typed graph do not satisfy a task.

CEEA remains the main concrete algebra, with five operation groups. `directional-saturation-data` returns ABSENT under AD-213; the occupancy tensor and selection subspace are separate operations and types. Do not name occupancy as directional saturation.

## 6.2 Concrete algebra requirements

`CompactificationCascadeAlgebra extends ConcreteAlgebra<CascadeHistory>`; `CascadeHistory` is in `mathematics/topology/`. Real domain predicate verifies event sequence, region identity, producing reset/capacity op IDs, provenance, stage compatibility and event-rank certificates. Every event's q_i equals the fibre rank of its producing reset result. For absent native reset, no event is constructed; symbolic capacity analysis remains a non-event result.

`EquivariantLocalCarrierDescentAlgebra extends ConcreteAlgebra<LocalCarrierAtlas>`; atlas in `mathematics/topology/`. Reuse QDescentTheory, TannakianReconstructionAlgebra and FiniteCategoryAlgebra. Transport is a typed path-groupoid functor; absent inputs are preserved.

Conditional `ConstrainedVariationalStabilityAlgebra` only if T8131 source quote yields native action/kinetic form. Otherwise `NOT_CREATED[no native action]`; no invented functional.

## 6.3 Concrete mathematics / registrar order

Instantiate `compactificationCascades` after `constrainedEvolutionEvents`. Instantiate `localCarrierDescent` after `finiteCategories` and `tannakianReconstructions`, after fixing initialization order. Add S100 registrar after S99 registration in `CCDRFinitePathAlgebra`. Preserve prior operation IDs; extend results additively. No second path engine, hidden registry, shadow state or session-specific domain math class.

Every result is a typed class, never `Object`, `Map<String,Object>`, String boolean or status string alone. Include certificate, verified hypotheses, provenance, independence flags, op/run IDs, hashes and terminal status.

## 6.4 Existing algebra reuse / E33 extension

Reuse existing CEEA, ConstrainedEvolutionSystem/Theory, FoldEventTheory, EventResults, BianchiCosmology (GR comparator only), CascadeRecurrence (wrapper only), CompactificationRankTheory, KaluzaKleinReduction, MatrixSpectralOperations, OperatorEvolutionAlgebra, PolynomialIdealCertificates, QDescentTheory, TannakianReconstructionAlgebra, E8SubsystemClassification, ExceptionalLieRepresentationAlgebra, RootSystemAlgebra, MatrixLieRepresentationAlgebra, ChiralSectorTheory, EquivariantIndexAlgebra, SpinGeometryAlgebra, LocalBRSTCohomologyAlgebra, A3SpectralBridge, SpectralTripleDeformationAlgebra and FiniteDiracModuliAlgebra.

Complete E33 extensions in-place or issue written mathematical negative proof:

| Algebra | Required operations |
|---|---|
| FiniteCategoryAlgebra | invariant-plane-variety, q-fibre-product (or proven delegation adequacy) |
| RootSystemAlgebra | kac-coordinates, grading-by-labels |
| MatrixLieRepresentationAlgebra | graded-constituents |
| SpinGeometryAlgebra | fold-fibre-spin-lift |
| LocalBRSTCohomologyAlgebra | anomaly-descent |
| FiniteDiracModuliAlgebra | constructor input / JγD checks |

“Field initialization order” is not a negative proof; fix it or prove why the extension is mathematically inappropriate.

## 6.5 Registrar operations

Selection: `fold-occupancy-tensor`, `fold-selection-subspace`, `fold-source-frame-selection`, `fold-selection-codimension`, `fold-selection-rules`, `fold-hard-core-test`, `fold-compactification-amount-v2`, `fold-product-region`.

Cascade: `cascade-capacity-ratio`, `cascade-timing-branch`, `cascade-burst`, `cascade-endpoint`, `cascade-direct-vs-burst`, `cascade-history`.

Reset/first hit: `fold-metric-reset`, `fold-first-hit`, `fold-trigger-reached`, optional `fold-variational-stability`.

P7: `p7-local-atlas`, `p7-path-independence`, `p7-descent`, `q-invariant-plane-variety`, `q-extension`, `q-fibre-product`, `q-descent-determined`, `a3-selector-theorem`.

E8: `e8-kac-scan`, `e8-graded-constituents`, `e8-graded-anomaly`.

Fermion/chiral: `fold-kk-action-criterion`, `fold-fibre-spin-lift`, `fold-burst-index`, `p7-fermionic-realization`, `p7-lorentz-compatibility`.

Integration: `sst100-inputs`, `sst100-arrow-certificate`, `sst100-gate`, `sst100-fixture-gate`.

Each op has valid domain predicate, typed input/output, exact law, positive and negative tests, task-specific evidence, and MathTool discoverability.

## 6.6 Typed graph requirements / rejections

Wire all operation families. Graph rejects:

- raw-coordinate/non-eigenframe diagonal used as spectral minimum;
- q multiplicity supplied numerically;
- `q_sat` computed from U;
- q_sel equated to q_frame without frame certificate;
- OT4 applied to nonuniform content or unsupported kernel;
- isoperimetric rule labelled equivalent to occupancy;
- genericity transferred without first-hit occupancy-map transversality;
- χ+ computed from fixture content law or numeric f;
- equality `f=φ` treated as a strict crossing without event boundary semantics;
- burst stored as one rank-q event or events from different regions merged;
- event without producing reset and capacity-ratio IDs;
- compression without H-hom / selected eigenvector condition;
- metric projection used as full state reset;
- PROJECTOR silently chosen;
- Q plane not produced by variety/fibre-product operation;
- sampled path independence;
- Čech H1 without cover/coefficient group;
- invariant labelled as A3 selector;
- E_min used in A3 without geometric-to-carrier map;
- Kac grading labelled NATIVE without carrier induction;
- multiplicity labelled family count;
- SU(n)^3 subtest labelled full anomaly freedom;
- quote criterion alters AD adoption;
- comparator or fixture closes STRICT;
- gate input lacking operation ID, run ID and hash.

## 6.7 Architecture acceptance tests

At least one end-to-end production test per operation family, each of five CEEA op groups, `CompactificationCascadeAlgebra`, `EquivariantLocalCarrierDescentAlgebra`, and each E33 extension. Test must instantiate `ConcreteMathematics`, discover through MathTool, invoke through MathTool, traverse public typed graph, return typed result/provenance and match independent exact check; invalid input must fail closed. CEEA group slices use I1 comparator and I3 symbolic/ABSENT CCDR. Cascade slice uses I1; I3 must prove absence propagation. Descent slice uses actual P7 atlas, not toy input. No class skeleton / empty op / `law(...)` text without executable evidence.

---

# 7. VERIFICATION, GOVERNANCE AND RELEASE

## 7.1 Required verification

Maven focused tests and regression chunks run offline from module root on S100-FINAL tree with tree SHA. Maven only. Regression chunks: s99, s98, s97, s96, s95, s94, s88_93, s80_86, s70_79. Classify all1880 NPE. CI_NOT_RUN unless observed.

Independent `check_independent100.py` must not import Java session outputs or use generated expectations. It covers:

- OT1 trace/frame/spatial metric covariance/support/sign;
- OT2 Rayleigh/equality/frame distinction;
- OT3 codimensions and first-hit transversality transfer;
- OT4 ordinary uniform integral and supported kernels;
- SF1 exact witness and slab limit;
- product boundary, 61/31, trichotomy, event semantics, compression and endpoint;
- NR1 metric ranks, S/R moduli and no full reset;
- P7 varieties, Q extension, cycle groupoid, fibre products and A3 four tests;
- E8 Kac enumeration, G0, sum 248, full anomaly flags;
- KA1 quote hashes;
- fermionic Z2/Clifford, spacetime/internal product, Lorentz commuting action and J/γ/D signs;
- carried S99 assertions.

`verify_session100.py`: at least 130 environment-independent checks, all Rules 182–196 and C40–C60, architecture wiring, task evidence granularity, operation provenance, MathTool slices and resource budget. Run against bundle and public tree; list history-dependent checks separately.

Mutation suite: at least 80 mutants, covering every B/C/D/E/F/G list and architecture bypasses, trivial predicates, missing algebra/registrar, fixture production input, source/frame conflation, path sampling, q-event reset conflation, >20MiB artifacts and coverage regression.

## 7.2 Public tree and archive rules

No file ≥20 MiB. `mathematics-coverage.json` remains untracked; shards/index authoritative. Bundle refs S80–86, S88–100, S97-wip and all cited refs. Public delta must be generated against actual live head and reproduce final tree, including deletions, modes, directories and coverage shards. CONTENT and WEB_UPLOAD profiles check prompts S93–S100, audit inputs, evidence, gate docs, coverage shards, `.gitattributes`, `.gitignore`, absence of pax header and tracked monolith, modes. Git push primary. Web upload uses explicit per-path fixup and must not upload local monolith or stale coverage shards. Never claim push/upload success without observation.

## 7.3 Deliverables

Prompt/input: `docs/prompts/SESSION100_PROMPT_T8061-T8230_UPDATED.md`; recovered `docs/audit/inputs/Session99_audit.md` only if verified.

Release: `SESSION100_REPORT_T8061_PLUS.md`, `SESSION100_HANDOFF.md`, `RELEASE_S100.json`, `session100.bundle`, `PUBLIC_DELTA_S100.zip`, `WEB_UPLOAD_FIXUP_S100.md`.

Documents: `ARCHITECTURE_INVENTORY_S100.md`, `CORRECTIONS_S100.md`, `FOLD_EVENT_THEOREM_S100.md`, `CASCADE_S100.md`, `P7_DESCENT_A3_S100.md`, `FERMIONIC_REALIZATION_S100.md`, `E8_KAC_SCAN_S100.md`, `CHIRAL_SECTOR_S100.md`, `NEW_ALGEBRA_S100.md`, `SST100_GATES.md`.

Tools: `tools/session100/reproduce100.sh`, `verify_session100.py`, `check_independent100.py`, `check_public_tree100.py`, mutation report, Maven chunk reports.

Records: updated coverage shards/index, task ledger, dependency diagram, STRICT/SPLIT_ALL gates, provenance matrix.

## 7.4 Handoff first-line rule

Handoff first line states exact verified release state. Say `session100.bundle VERIFIED` only after bundle verification. Name actual public head, final commit, exact missing/upload-fixup paths, all verified ref SHAs. Never copy prior-session SHAs or claim push/upload succeeded without observed result.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

Exactly 170 tasks T8061–T8230, contiguous, one verdict each; every ★ terminal with status, provenance, dependencies and task-specific evidence.

S99 bundle and audit recovered/verified or exact missing-input status; reproduction outputs and public-profile delta recorded. S100 prereg precedes production flows. Budgets unchanged.

Occupancy: OT1 trace and frame results proved with normalization/support conditions; OT2 source-frame versus spectral distinction retained; q_sel/q_frame distinct unless certified; OT3 codimensions exact and initial-data genericity only with transversality of first-hit occupancy map; OT4 kernel restrictions correct; SF1 proved and distinct.

Compactification amount table v2 includes all quantities separately, including q_frame and q_metric, with full native reset absent under AD-214. `q_source=1` remains HARD_CORE. No inferred q_sat. No q_event native full-state claim.

Capacity/burst: CD1/CD2 proved under product+KK+content-ratio hypotheses; CD3 conditional proof respects H-hom, selected eigenvectors, exact local event queue and per-region burst; CD4 tension recorded or stop derived. Direct T^q only carrier comparison.

Reset: NR1 metric-only; E29 repaired; E1/E2 reissued; nonlinear law search and RVM energy/entropy distinction recorded.

P7: actual atlas; all independent cycle/path-groupoid conditions; all Q overlaps typed; Q descent unique/moduli/obstructed/absent with certificate; A3 four conditions; no E_min→P7 use without bridge; fermionic five-way record.

E8: Kac scan through order 16 under cap; effective order and primitive status; full applicable anomaly tests; no family-count inference.

KK: KA1 criterion result and adoption unchanged; AD-222 not adopted.

Architecture: CEEA five groups, `CompactificationCascadeAlgebra`, `EquivariantLocalCarrierDescentAlgebra`, conditional variational algebra decision, E33 extensions complete or justified negative proof; all MathTool typed slices.

Verification: Maven FINAL, independent checker, verifier on bundle/public, mutants, regression chunks, coverage, fixpoint, bundle and delta with exact outcomes. CI_NOT_RUN unless observed.

STRICT governs; SPLIT_ALL separate; no new premise; AD-97 NOT YET. Overall SM terminal remains unchanged unless all arrows are independently certified. Do not let compactification results close P7 or vice versa.

---

# 9. FINAL RESPONSE FORMAT

1. Preflight/S99: live head, tree, bundle, audit inputs, reproduction, hygiene merge, Maven and public-tree verifier profile differences.
2. AD/rules: AD-212–223, Rules 182–196, C40–C60.
3. Architecture: CEEA groups, cascade algebra, P7 descent algebra, conditional variational algebra, E33, registrar, typed graph, vertical slices.
4. Occupancy / selection: OT1–OT4, normalization/support, source-frame vs spectral results, q_sel and q_frame, kernel independence, E3 reclassification.
5. “How many at once”: q table v2; source per-event q_source; spectral q_sel; frame tie q_frame; q_sat absent; q_metric only; q_event native absent; q_burst sequential local events; N_events and q_eff only with valid history/reset data.
6. Timing: CD1–CD4, sign trichotomy, event-queue semantics, burst conditions, endpoint tension and delayed branch.
7. Reset/first hit: NR1, S/R moduli and orientation, E29, E1/E2, RVM search and no-map update.
8. P7: atlas, Q extension, complete path-groupoid checks, fibre product, descent/obstruction, A3 four conditions and geometric-to-carrier bridge.
9. E8 Kac: enumeration counts, primitive split, G0, graded pieces, conjugacy, full anomaly tests, multiplicity firewall.
10. Chiral/fermion: KA1, five-way carrier result, Lorentz, actual chirality, J/γ/D, descent, spin lifts/index/anomalies.
11. SST: arrows, STRICT/SPLIT_ALL, common origin, provenance and gates.
12. Code / verification / release: classes, registrar, Maven tree SHA, checker/verifier/mutants, CI, bundle, public delta, fixpoint and full hashes.
13. All 170 task verdicts with evidence IDs; AD-224 onward only; next pointer T8231.

**No false progress. No fabricated inputs. No hidden premise adoption. No status inflation.**

END OF UPDATED SESSION 100 PROMPT — T8061–T8230 (EXACTLY 170 TASKS).
