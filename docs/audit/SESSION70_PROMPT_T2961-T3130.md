# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 70 — 170-TASK DERIVATION CAMPAIGN ON P1, P7, P8, P9
## P1 Positivity/Criticality Dictionary and Unattempted Session 68 Core; Exceptional Jordan-Pair Global Forms, Higgs Sector and Structure-Preserving Causal Maps; Nine-Path Typed Graph

**Repository:** `https://github.com/rakovpublic/algebraphysicsflows`
**Branch:** `ccdr-derivation-audit`
**Previous sessions:** Session 68 (T2621–T2790, P1–P6, commit `df5d735`) and Session 69 (T2791–T2960, P7–P9, commit `ad2461c`)
**Input HEAD:** `ad2461c` (parent `df5d735`, message "upd")
**Previous task pointer:** T2961
**Session 70 task allocation:** **T2961–T3130, exactly 170 tasks**
**Paths in scope:** **P1 (CDT–DA/O), P7 (CDT–EJP), P8 (CST–EJP), P9 (CFS–EJP).** P2–P6 are **frozen**: carry their statuses unchanged and add no tasks for them, except graph integration.

**Primary objective:** push the derivation on four paths.
- **P1:**
  - decide the M-2 positivity/criticality question from an exact coupling dictionary;
  - execute the core Session 68 tasks that were never attempted (species, first order, real structure, product spectral action, families, vacuum).
- **P7–P9:**
  - remove the algebraic blockers of Session 69 (global group form, convention-free Z₆, Higgs-carrier analysis of the Peirce-0 sector);
  - replace the failed causal maps with structure-preserving ones;
  - attack the tripotent-selection and 3→2 bridge problems path-natively.
- **Integration:** put P7–P9 into the typed graph and the extension register.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and mathematical-derivation session, not a planning session.

Before implementing anything, investigate the current branch and reconcile Sessions 68 and 69, **including the external audit (§1.3)**. Do not assume the branch, commit, task pointer, source or test environment is unchanged.

The 170 numbered tasks are a work programme. Execute them in the priority order of §0.10 and complete every task the available resources allow. Every unresolved task gets an honest, exact status and reason.

**Session 68 left 63 of 170 tasks "not attempted".** Session 70 must attempt every task it records. If a task is not attempted, its record must say why it ranked below the tasks that were done.

## 0.1 Scientific status

The Standard Model remains **NOT_DERIVED**, 0 gates passed, unless actual gate evidence changes.

Do not promote a result to physical derivation merely because:
- a finite matrix has the correct dimension;
- a Lie algebra or representation has the SM content at the Lie-algebra level;
- a numerical value resembles a physical value;
- a known representation embeds after a field extension;
- an extension (adopted, provisional or candidate) makes the result go through;
- a Jordan rank, Peirce dimension or operator rank changes from 3 to 2. **Jordan rank is not spatial dimension** unless a proved structure-preserving bridge (§0.6) exists.

Distinguish: exact theorem; exact finite computer-assisted certificate; independent computer verification; numerical evidence; conditional result; falsification; proven underdetermination; scoped no-go; unresolved obstruction.

Task-record labels form a **closed enum**; `UNKNOWN` is not allowed:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- Every `NO_GO` carries a sub-label, **`UNDERDETERMINED`** or **`NO_GO_SCOPED`**, plus a scope string.
- `NO_GO_SCOPED` and `UNDERDETERMINED` are **never** top-level labels. Session 69 used them that way in 15 records; normalise them in Block A.
- Every `CONDITIONAL` carries `CONDITIONAL_ON[...]` with each extension's adoption state and scenario.

## 0.2 Framework architecture

The mandatory pipeline remains:

**`Algebra` → concrete builder / registered operations → `MathTool` → typed flow.**

Extend the existing builders and flows:
- `CCDRFinitePathAlgebra`, `CCDRFinitePathSession68Operations` and `CCDRFinitePathSession69Operations`;
- `ExceptionalJordanPairAlgebra` (`ExceptionalJordanPair(Q(i))`) and the `mathematics/jordan` package;
- `DAOModuleFlow`;
- `Session68TypedGraph`.

No parallel engine, registry, wrapper framework, duplicate algebra, second Jordan engine or detached result pipeline.

Every new production result needs:
1. a source operation;
2. a registered operation (`CCDRFinitePath.*-70` or `ExceptionalJordanPair(Q(i)).ejp-*-70`);
3. a typed flow;
4. a focused test that exercises the typed flow;
5. a task record;
6. an **independent Python verifier** check, or a precise reason why one is unavailable.

No hardcoded Standard Model matrices, charges, multiplicities, coupling constants, masses, mixing angles, Higgs selections, Yukawa textures, fluxes, thresholds, phase points, charge-lattice normalisations or compactification dimensions. Parameters and extension flags may appear only as explicit inputs.

Prefer exact arithmetic over Q and Q(i). Use sparse tensors and memoisation. Session 69's runtimes are about 12 s for the Albert TKK, 7 s for inn and 40 s for the rank certificate.

Use Maven. Do not use manual `javac` probes.

## 0.3 Nine independent derivation paths

| Path | Name | Session 70 |
|---|---|---|
| P1 | CDT–DA/O | **active** |
| P2 | CST–DA/O | frozen |
| P3 | CFS–DA/O | frozen |
| P4 | CDT–Two-Tier | frozen |
| P5 | CST–Two-Tier | frozen |
| P6 | CFS–Two-Tier | frozen |
| P7 | CDT–Exceptional Jordan Pair (Albert / bi-Cayley) | **active** |
| P8 | CST–Exceptional Jordan Pair | **active** |
| P9 | CFS–Exceptional Jordan Pair | **active** |

- The shared Jordan-pair library is mathematical infrastructure. It gives **no** permission to transfer physical or causal conclusions between paths.
- No result transfers between any two paths without a typed MAP node that carries a proved preservation theorem and its own evidence.
- In particular:
  - **P1 ↔ P7** (both CDT) share the CDT carrier only through an explicit MAP node.
  - **P1's internal content (D0, Y, Majorana blocks) and P7's (W, Peirce sectors) must not be identified** without a proved map.
  - Agreement of representation content between P1 and P7–P9 is recorded as a coincidence node, not as evidence for either path.

## 0.4 CCDR hard core

The hard core remains local asynchronous dimensional reduction, one dimension at a time, with the saturation limit \(\chi_D^{sat}\to1\).

Do NOT replace it with oscillating crystallisation, time crystals, periodic ordering, a preferred oscillation mechanism or a global simultaneous collapse. No extension may modify the hard core.

## 0.5 Geometric and compactification hypotheses

A slightly closed / hyperspherical geometry is a **hypothesis**. Test it against flat and open alternatives.

The highest parent dimension and the number of compact dimensions remain symbolic or explicitly enumerated.

Black-hole horizon cross-sections are 2D surfaces, but that does **not** establish that the bulk becomes 2D. **3→2** is a conjectural target, not a premise.

## 0.6 SpatialDimensionBridge contract (from Session 69, binding)

A 3→2 claim in P7, P8 or P9 needs all three of:
1. an independently defined spatial carrier;
2. a proved structure-preserving map from it to the Jordan rank / Peirce sectors;
3. naturality of that map under the path's local dynamics and refinement.

Without all three, the bridge returns `NO_GO[UNDERDETERMINED]`. Session 69 showed, for example, that CDT slice dimensions 1, 2 and 3 all give fibre Jordan rank 3.

## 0.7 Extension register (binding; v5)

**Author decisions carried from Session 68** (they apply to CDT dynamics):

| ID | adoption_state | Scope |
|---|---|---|
| X1a | PROVISIONAL | Count/Regge baseline. Hinge-local and non-local terms are kept as alternatives. |
| X3 | PROVISIONAL | α → −α, α > 7/12 only. |
| X4 | ADOPTED | One symbolic scale. |
| X1b, X2, X5–X9, H1, H2, Y1 | NONE | X2 is the scenario matrix {M0, M1, G1}. |

- These decisions apply to **P1**.
- They apply to **P7** only through an explicit MAP node, `MAP.CDT_dynamics→P7`, which carries the adoption tags.
- They do not apply to P8 or P9.

**New candidate extensions from Session 69** (register them, adoption state NONE, attack them natively first):

| ID | Candidate | Paths | Session 69 evidence |
|---|---|---|---|
| X10 | Tripotent / flag selection (which minimal tripotent or frame is singled out) | P7, P8, P9 (separately: X10.P7, X10.P8, X10.P9) | T2894 NO_GO_SCOPED (symmetric invariants); T2939, T2953 UNDERDETERMINED |
| X11 | Charge-lattice normalisation fixing the U(1) and the Z₆ kernel | P7–P9 (shared algebra) | T2879, T2889 CONDITIONAL |
| X12 | Spatial-carrier → Jordan-rank bridge (§0.6) | P7, P8, P9 separately | T2858, T2925, T2941, T2957 UNDERDETERMINED |
| X13 | Embedding unit eₖ for H₃(C) → H₃(O) | P9 | T2949 UNDERDETERMINED (S⁶ of choices) |

Binding rules:
1. ADOPTED and PROVISIONAL do not mean derived. Every dependent node is `CONDITIONAL_ON[...]` with adoption tags.
2. The session never changes an adoption state. Only the author does.
3. An S-type extension is attacked natively before it may be listed as needing a decision.
4. **Derive, don't select.** No weight, moment, flux, sign, radius, tripotent, unit, charge normalisation or real form may be chosen *because* it produces the desired outcome. Record the provenance of every coefficient (native / adopted / free).
5. M-1 to M-4 stay `OPEN` until they are proved. Extensions do not close open mathematics.

## 0.8 Typed dependency graph, nine paths, 54 gates (binding)

- Extend `Session68TypedGraph` (203 nodes at Session 68) with P7–P9 nodes generated from the Session 69 records and `docs/derivations/{CDT,CST,CFS}_EJP/PATH_STATUS.md`, plus the MAP and coincidence nodes.
- Node fields as in Session 68 (path, layer, carrier, regime, status, scope, preconditions, AND/OR dependencies, evidence, acceptance level, adoption_state, scenario).
- Status is propagated, never declared. A finite node never discharges a continuum precondition.
- **Gates:** N1–N6 × P1–P9 = **54 typed-graph queries**, evaluated at Level A and Level B, in the author state and in the all-extensions counterfactual.
- **Level A** comprises the gauge group and global form, chiral representation, hypercharges, three families, one Higgs doublet, anomaly freedom and local gauge fields. **Level B** comprises couplings, masses, mixings, G, Λ and falsifiable predictions.

## 0.9 Resource-limited verification

Execution budget:
- one incremental offline Maven compile;
- one focused Maven invocation (`Session70CriticalDerivationTest` plus the Session 69 Jordan tests that the changes touch);
- one independent Python verifier, `tools/session70/verify_session70.py`, which also covers the key Session 69 certificates (Session 69 had none);
- registration, catalogue and coverage checks;
- `git diff --check`.

Avoid full suites. Record unrun suites as `NOT_RUN_RESOURCE_LIMIT`. Record CI as:

`CI_NOT_RUN — Co-Scientist cannot launch CI in this session.`

Do not fabricate logs, test passes, CI results or independent verification. Keep the focused test under 10 minutes.

## 0.10 Priority order

1. Block A (preflight, integration, register v5, verifier for Session 69).
2. **Block B** (P1 coupling dictionary and the M-2 decision) and **Block E** (EJP global form and Peirce-0 Higgs).
3. **Block C** (the P1 Session 68 core that was never attempted: species, first order, J, product spectral action).
4. Blocks F, G and H (P7, P8 and P9 structure-preserving maps and selectors).
5. Block D (P1 families and vacuum carry-over).
6. Block I (gates, records, verification, commit). This must be done in every case.

---

# 1. BASELINE — RECONCILE BEFORE WORK

## 1.1 Session 68 (`df5d735`, P1–P6)

**Scope and verification**
- 170 tasks: PAI 47, PCA 21, PARTIAL 20, NO_GO 13, COND 1, NUM 4, BLOCKED 1, **OPEN 63** (not attempted).
- 11 operations (catalogue 4082 → 4093).
- Focused tests 12/12 (422.1 s). Verifier 12/12 (178.1 s).

**Typed graph:** 203 nodes, 259 edges, monotone over 2¹⁴ extension sets.
- Author state: DER 37, COND 6, NUM 6, NOGO 22, UNDET 7, BLK 75, OPEN 50.
- Gates: 36/36 BLOCKED in the author state; 9 CONDITIONAL under all extensions.
- P1 minimum repair set: {M-1, M-2, critical point, EWSB}.
- Single-extension changes: [0,0,4,2,1,1,2,1,0,1,1,1,1,1].

**Continuum**
- Whitney k-form mass matrices are PD on every nondegenerate Euclidean simplex (theorem). d∘d = 0. Betti numbers (1,1,0,1,1) for CDT and (1,4,6,4,1) for Kuhn T⁴.
- Kuhn T⁴: order 2.02, Richardson 4π² to 3.2·10⁻⁶.
- Freudenthal refinement is foliated but not equilateral. Bey sphere projection: λ₁V^{2/3} 21.086 → 22.105 against 21.9116, with the minimum angle falling to 24.8°.
- CDT λ₁ (α = 3/4): T = 3 gives Whitney 11.0009 / lumped 6.4784 / graph 7.4257, which **disagrees with S66** (3.899 / 4.194).

**Trajectories and positivity**
- Stacked counts: 2, 3, 6, 13, 43, 174, 969 for m = 1..7 (per n₀ at m = 7: 1, 1, 1, 3, 7, 30, 131, 795). Slot-tree bound μ ≤ 256/27 (injection argued, not certified).
- u*(6) = 1.967, u*(7) ≈ 2.215. The link-RP threshold equals u*(m) for m ≤ 5.
- Sandwich: Σx^{2Tn₀} ≤ Z ≤ (1+c⁻³)^T Σx^{2Tn₀} (m ≤ 4, T ≤ 6).
- Transfer at c = 2, x = 1/2, m = 6: ξ = 1/ln 4, so the gap is set by x, not by m.

**Higgs**
- Ω¹ = Y = 16: four doublets (blocks 4, 4, 4, 4).
- weak+T3R gives algebra 6, Y 4 (one doublet = H1).
- J is central; order-zero failures for the opposite action are 96/576; unimodularity is automatic.
- The orbit of D0 gives 8 exact moduli. Witness Φ_w = D0(P_l + 2P_q): the spectral minima depend on the cutoff.

**Families**
- The commutant is C⁶ (12/6/2).
- F = (1,…,1) has a uniform index with correct chirality, but SU(2)²F = 4 and Y²F = −8, so it is anomalous.
- 64 sign patterns: 4 are D0-compatible and 2 are chirality-uniform (±F).
- Magnetised T², genus g and T²/Z₂ all need a free integer.

**Local gauge fields:** theorem B3 (1⊗A_F fluctuations are base-independent): NO_GO_SCOPED. The Leibniz defect is O(1) (18.46, 12.17, 15.26, 14.37 for L = 3..6). Links are exactly covariant, but they are a construction.

**Vacuum:** cutoff moments, the σ-mass sign (threshold 40/3) and the S¹ Casimir sign (+16 periodic, −46 antiperiodic) are all FREE_INPUT, so X7b and X9 are UNDERDETERMINED.

**Other paths:** structural-Z₂ trace theorem; P3 iff 8 | n; P6 Hom 512 / 128 / – / 32.

## 1.2 Session 69 (`ad2461c`, P7–P9)

**Scope and verification**
- 170 tasks: PAI 40, PCA 72, PARTIAL 23, COND 2, FALS 2, NO_GO_SCOPED 6, BLOCKED 2, UNDERDETERMINED 9, OPEN 14.
- Builder `ExceptionalJordanPair(Q(i))` with 21 operations; path operations `CCDRFinitePath.{cdt,cst,cfs}-exceptional-jordan-69`; 16 flow entry points. Catalogue 4093 → 4117, 144 builders.
- Focused Maven run 37/37 (105 s). **No independent verifier.**

**Algebra**
- Albert pair 27/27 (pair identity on 14,348,907 basis tuples per sign, 0 failures). Bi-Cayley pair 16/16 (1,048,576 tuples per sign).
- Literal formulas FALSIFIED: T2844 (matrix display not Hermitian-valued on 1512/10206 triples) and T2863 (literal parenthesisation: 245,952 failures).
- Peirce dimensions: E00 gives 1/16/10. The bi-Cayley minimal tripotent gives 1/10/5. Flag 27 → 16 → 10 → 6.
- Bi-Cayley → Albert is a hermitian-triple homomorphism with image W_{1/2}(E22).
- Lie algebras:
  - inn(bi-Cayley) = so(10)⊕u(1) (46);
  - f₄ = Der(Albert) (52);
  - str(Albert) = e₆⊕C (79);
  - TKK(bi-Cayley) = e₆ (78);
  - TKK(Albert) = e₇ (133, Jacobi on 383,306 triples).
  - Compact forms (52,26) and (79,54).
- W is the half-spin 16. The joint stabiliser g″ (dim 12) gives su(3)⊕su(2)⊕u(1).
- Six sectors (triality, doublet, 6Y): (0,1,−3), (2,0,2), (2,0,−4), (1,1,1), (0,0,6), (0,0,0). That is one generation plus ν^c, at Lie-algebra level.
- The Z₆ kernel is CONDITIONAL on the charge lattice. **Z₄ is BLOCKED** (T2880, T2881: no Cartan weights or Spin(10) central elements).
- The 6-dim colinear subtriple ≅ M_{3,2}(C) is OPEN (T2887).
- T2894 NO_GO_SCOPED: there are three equivalent diagonal tripotents, but no invariant distinguishes them, so there is no family selection.

**P7 (CDT)**
- Albert fibre per vertex.
- Forward incidence is not a pair homomorphism (24 defects) or a derivation (32).
- Time reversal is an automorphism, but it is not κ.
- Averaging transfer fails on 32/32 triples.
- Asynchronous local E_kk forms a section tripotent with Peirce 5/80/77.
- The f₄-invariant action density is certified.
- Refinement pullback has 0 defects; midpoint averaging has defect 16.
- Slice dimensions 1, 2, 3 all give fibre rank 3 (UNDERDETERMINED).

**P8 (CST)**
- The link operator is a homomorphism only when each element has at most one past link (diamond: 6 defects). The causal matrix never is.
- Order automorphisms act as pair automorphisms.
- Two Aut-invariant selections exist (UNDERDETERMINED).
- Ordering fractions are unrelated to rank.

**P9 (CFS)**
- H₃(C) → H₃(O) embeddings exist but depend on the unit eₖ (S⁶ of choices).
- The characteristic-polynomial invariants agree.
- Σ|λ| is not a polynomial invariant.
- The pair functional is degenerate on idempotents.
- Only inner derivations arise.

**Blockers:** S69-B1 (global group form), S69-B2 (spatial carrier → Jordan rank), S69-B3 (path-native tripotent selection).

## 1.3 External audit of Sessions 68–69 (independent reproduction, binding inputs)

At `ad2461c`: offline compile exit 0; `verify_session68.py` 12/12; Session 69 Jordan tests 26/26. The bi-Cayley charges and the F-flux anomalies were re-derived by hand and agree. Findings:

- **C1:** `pax_global_header` is tracked again (9th recurrence) despite `.gitignore`. Fix it in the upload process. The session verifier must fail if the file is tracked.
- **C2:** 63 Session 68 tasks were never attempted, about 55 of them on P1. These include the core of Block E (relaxed and twisted first order, lattice J, **X5 route (b)**, overlap, product KO, product spectral action) and most of Block F.
- **C3:** verifier check "6b X5 route (b)" computes the T⁴ Kähler–Dirac zero modes (16), not the Q(√5,√13) transport. It is mislabelled; T2724 is OPEN.
- **C4 (key):**
  - S67 J1: one-step positivity ⇔ κ₄ < −ln u*(m), i.e. u = e^{−κ₄} > u*(m).
  - T2649: convergence needs κ₄ > ln μ, μ ≥ 1.
  - If both conditions refer to the same coupling, they are **incompatible for every m ≥ 4** (u*(4) = 1.228 > 1).
  - The S68 sandwich bounds Z by the vertex fugacity x, which suggests u and x are distinct couplings.
  - **The exact dictionary between (y, z, u, x) and (κ₀, κ₄, Δ) decides M-2,** and T2649 left it open.
- **C5:** the S66 vs S68 λ₁ discrepancy at N = 450 is unreconciled.
- **C6:** 15 Session 69 records use NO_GO_SCOPED / UNDERDETERMINED as top-level labels.
- **C7:** P7–P9 are absent from the typed graph (0 nodes). The gates are still 36.
- **C8:** Session 69 has no independent verifier.
- **C9:** the Session 69 choices (tripotent selection, charge lattice, embedding unit, spatial bridge) are not registered as extensions (now X10–X13).
- **C10 (opportunity):**
  - The Peirce-0 sector of E22 in h₃(O_C) has complex dimension 10.
  - Under so(10) it should be the vector 10 ⊃ (1,2)_{+1/2} ⊕ (1,2)_{−1/2} ⊕ (3,1) ⊕ (3̄,1).
  - If κ selects a real form, this is exactly one complex Higgs doublet plus colour triplets: the EJP analogue of P1's H1 problem. It is undecomposed.
- **C11:** the Session 69 statement that the paper's eq. (70) (Z₄) and eq. (73) (Z₂) are inconsistent must be checked against verbatim text from arXiv:2607.10833. (Spin(10)×U(1))/Z₄ ⊂ E₆ is the standard maximal subgroup.

## 1.4 Files to re-read (actual files, not this summary)

- `SESSION68_REPORT_T2621_PLUS.md`, `SESSION68_HANDOFF.md`, `TASK2621_PLUS_*`, `docs/audit/TASK2621_PLUS_*` (typed graph, register v4, scenario matrix, decision packet, blocker register)
- `SESSION69_REPORT_T2791_T2960.md`, `SESSION69_HANDOFF.md`, `TASK2791_PLUS_*`, `docs/audit/TASK2791_PLUS_*`, `docs/derivations/{CDT,CST,CFS}_EJP/PATH_STATUS.md`
- `Session68Derivation.java`, `Session68Part2Derivation.java`, `Session68TypedGraph.java`, `mathematics/jordan/*`, `ExceptionalJordanPairAlgebra.java`, `CCDRFinitePathSession69Operations.java`
- `tools/session68/verify_session68.py`, `tools/session65/s65lib.py`
- J. C. Baez, E. Bokor, L. Boyle, *Jordan Pair Quantum Theory and the Standard Model*, arXiv:2607.10833 (a reference for definitions only; reconstruct and test, never cite as proof)
- External audit: `Session68-69_audit.md` (supplied with this prompt).

---

## 1.5 Block map (170 tasks)

| Block | Tasks | Count | Content |
|---|---|---|---|
| A | T2961–T2975 | 15 | Preflight, nine-path graph, register v5, S69 verifier (all) |
| B | T2976–T3000 | 25 | P1 coupling dictionary and M-2 decision |
| C | T3001–T3025 | 25 | P1 S68 core never attempted: species, first order, J, product action |
| D | T3026–T3040 | 15 | P1 families and vacuum carry-over |
| E | T3041–T3065 | 25 | EJP algebra: global form, Z6, Peirce-0 Higgs, chirality, families (shared) |
| F | T3066–T3085 | 20 | P7 CDT–EJP |
| G | T3086–T3100 | 15 | P8 CST–EJP |
| H | T3101–T3115 | 15 | P9 CFS–EJP |
| I | T3116–T3130 | 15 | Gates (54), records, verification, commit |

---

# 2. BLOCK A — TASKS T2961–T2975 — PREFLIGHT, NINE-PATH INTEGRATION, REGISTER v5, VERIFIER FOR SESSION 69
**T2961.** Inspect the live repository: branch, HEAD, parents, tree, author metadata, cleanliness. Expected tip `ad2461c` (parent `df5d735`, grandparent `1f01d25`). Record the true task pointer (T2961) and confirm that T2961–T3130 are unused.
**T2962.** AUDIT C1 — `pax_global_header` is tracked again (9th recurrence) despite `.gitignore`. Run `git rm --cached` and keep the ignore entry. Add a verifier check that fails if the file is tracked. Document in the README that the upload must not use `git add -f` or a committed index.
**T2963.** Reproduce the baseline once: offline compile, `verify_session68.py` (audit: 12/12), and the Session 69 Jordan test selection (audit: 26/26 for the five Jordan classes; Session 69 reported 37/37 with catalogue and baseline tests). Record the commands and timings.
**T2964.** AUDIT C6 — normalise the 15 Session 69 records that use `NO_GO_SCOPED` / `UNDERDETERMINED` as top-level labels to `NO_GO` + sub-label + scope. Extend the record-enum check of `verify_session68.py` (check 11) to `TASK2791_PLUS_TASK_RECORDS.json`.
**T2965.** AUDIT C3 — rename verifier check 6b of `verify_session68.py` to what it computes (T⁴ Kähler–Dirac zero modes = 16). Confirm that T2724 (X5 route (b)) stays OPEN until Block C executes it.
**T2966.** AUDIT C5 — reconcile the CDT λ₁ discrepancy at N = 450. S66: 3.899 (FEM) / 4.194 (graph); S68: Whitney 11.0009, lumped 6.4784, graph 7.4257. Identify the differences in configuration, normalisation, metric (α) or Laplacian convention. Give one corrected table with exact provenance, and record a falsification if either session was wrong.
**T2967.** AUDIT C7 — extend `Session68TypedGraph` with P7, P8 and P9 nodes generated from the Session 69 records and `docs/derivations/*_EJP/PATH_STATUS.md`. Add the MAP node `MAP.CDT_dynamics→P7` (carrying the X1a/X3/X4 adoption tags) and coincidence nodes for P1/P7–P9 representation agreement. Re-propagate and report the delta from 203 nodes / 259 edges.
**T2968.** Extend the gate query to **54 gates** (N1–N6 × P1–P9) at Level A and Level B, in the author state and the all-extensions counterfactual. Report the P7–P9 gate statuses with their blocking nodes.
**T2969.** AUDIT C9 — extension register v5 (`docs/audit/TASK2961_PLUS_EXTENSION_REGISTER.json`). Carry X1a PROVISIONAL, X3 PROVISIONAL, X4 ADOPTED and all NONE entries unchanged. Add X10.P7/X10.P8/X10.P9 (tripotent/flag selection), X11 (charge-lattice normalisation), X12.P7/P8/P9 (spatial bridge) and X13 (P9 embedding unit), each with state NONE, necessity, evidence and a native-attack pointer.
**T2970.** Recompute single-extension changes, synergies and the P1/P7/P8/P9 minimum repair sets with the new extension nodes. Prove monotonicity over all extension subsets (S68: 2¹⁴; now 2²⁰ or a certified reduction).
**T2971.** AUDIT C8 — create `tools/session70/verify_session70.py` with an independent Python reconstruction of the key Session 69 certificates, written without the Java tensors:
  - a sampled Albert and bi-Cayley pair identity (≥ 10⁵ random Gaussian-rational 5-tuples per sign);
  - outer symmetry;
  - the Peirce dimensions 1/16/10 and 1/10/5;
  - dim inn = 46 and 79;
  - Der(Albert) = 52;
  - TKK dimensions 78 and 133 with the Killing-form rank;
  - the six bi-Cayley sector charges with ΣY = ΣY³ = 0.
**T2972.** Reproduce the two Session 69 falsifications (T2844: 1512/10206; T2863: 245,952 / 100,800 failures) independently in Python, and keep them as regression tests.
**T2973.** AUDIT C11 — obtain the exact text of eqs. (70) and (73) of arXiv:2607.10833. Decide whether the 'Z₄ vs Z₂ inconsistency' of T2881 is a real inconsistency in the paper, a convention difference or a Session 69 misreading. Quote verbatim. Do not record a claim about the paper without the quote.
**T2974.** Write `docs/audit/TASK2961_PLUS_BASELINE.json`: tips, file inventory, Session 68/69 counts, audit findings C1–C11, adoption states, the new candidate extensions and the timing budget.
**T2975.** Create `docs/audit/TASK2961_PLUS_AUTHOR_DECISION_PACKET.md` (v3). For every NONE extension, including X10–X13, name the Session 70 task(s) that attack it natively.

---

# 3. BLOCK B — TASKS T2976–T3000 — P1 COUPLING DICTIONARY AND THE M-2 POSITIVITY / CRITICALITY DECISION
**T2976.** AUDIT C4 — derive the **exact coupling dictionary** expressing the transfer fugacities (y, z, u) of M1(y,z,u) and the vertex fugacity x of the S68 sandwich in terms of (κ₀, κ₄, Δ). Use the S67 action map (k₀,k₄₁,k₃₂) = (−κ₀−6Δ, κ₄+Δ, κ₄) and the layer counts (ΔN per layer as functions of n₀, n₃ and min n₃). Give a symbolic proof and an exact check on every stacked configuration for m ≤ 4, T ≤ 4.
**T2977.** State exactly which combination of couplings controls one-step positivity (u-type) and which controls convergence of Z (x-type, entropy μ). Prove whether they are **independent** or **identical** couplings.
**T2978.** Compatibility decision. If positivity and convergence constrain the same coupling: prove the scoped no-go 'no stacked-M1 trajectory is positive and convergent for m ≥ 4', with the exact scope (one-step transfer, stacked sector, M1). If they are independent: construct an explicit uniform trajectory (κ₀(m), κ₄(m), Δ(m)) satisfying both, with certificates for m ≤ 7.
**T2979.** Re-examine S67 Theorem J1 ('positivity requires κ₄ < −ln u*(m)') against the dictionary. If J1 used u = e^{−κ₄} incorrectly, record a falsification and correct J1. If correct, state its exact form.
**T2980.** Certify u*(7) (S68 ≈ 2.215) as an algebraic number (minimal polynomial and isolating interval). Compute u*(8) if feasible within budget; otherwise give a certified lower bound from the path-stacked sphere bound λ_max ≥ √(3m+2)/2.
**T2981.** Machine-certify the slot-tree injection (stacked 4-ball dual trees → slot trees F = z(1+F)⁴) for all m, or give a counterexample. S68 argued but did not certify it (μ ≤ 256/27).
**T2982.** Sharpen the entropy lower bound: S68's degree ≤ 5 tree counts are 1,1,1,2,3,6,10,21. Give an exact lower growth rate μ_low with proof. The interval [μ_low, 256/27] fixes the entropic critical coupling window.
**T2983.** T2652 (S68 OPEN) — decompose the stacked M1 transfer into Aut-even and Aut-odd sectors for m ≤ 5. Decide whether the negative eigenvectors (S67, m = 4: weight 0.500 and 0.451 on n₀ = 8, 9) lie in a sector that a physical-Hilbert-space quotient removes. Exact.
**T2984.** T2653 (S68 OPEN) — flip sector. Using Δ (identifiable only with flips; affine rank 3 → 4), decide whether any (Δ, u) restores a positive all-layer window at m = 2, 3. Give an exact certificate or a proof of impossibility.
**T2985.** Correlation length versus m: S68 found ξ = 1/ln 4 set by x at c = 2, x = 1/2, m = 6. Using the dictionary, compute λ₀, λ₁ and ξ along trajectories whose x approaches the entropic boundary, for m ≤ 6. Decide whether ξ can grow with m (NUMERICAL, with exact spectra where possible).
**T2986.** T2654 (S68 OPEN) — critical-surface search: susceptibilities χ(N₀) and χ(N₄₁) as functions of κ₀ along dictionary-consistent trajectories, for every X2 cell (FINITE_ENSEMBLE, NUMERICAL). Record crossovers only.
**T2987.** T2655 (S68 OPEN) — exact finite-branch order parameters (OP₂ from neighbouring slice volumes, N₀/N₄) for T ≤ 5, m ≤ 4, per X2 cell.
**T2988.** T2658 (S68 OPEN) — M-4 finite-size-scaling framework: from the exact ξ(m) and χ(m), state the FSS ansatz with uncertainties and exactly what data would establish a second-order point. NUMERICAL.
**T2989.** T2657 (S68 OPEN) — M-3 on CDT: Whitney Kähler–Dirac on T = 3, m = 1 and on one explicit refinement. Report the low spectrum, chirality structure and taste counting, compared with the Kuhn T⁴ result (16 zero modes = sum of the Betti numbers).
**T2990.** T2644 (S68 OPEN) — Regge-curvature consistency on refined S³ slices: deficit-angle sum versus ∫R. Relation to ρ* = 5.698666…
**T2991.** T2645 (S68 OPEN) — exact spectral moments Tr Δ^k (k ≤ 4) of the Whitney Laplacian on the CDT complexes, and window-free heat-kernel coefficients a₀, a₁ (S67 window fit was unstable: 0.910 vs 0.947).
**T2992.** T2646 (S68 OPEN) — spectral dimension from the Whitney return probability versus the graph random walk on the same configurations (NUMERICAL). Literature values are labels only.
**T2993.** T2659 (S68 OPEN) — hypersphere hypothesis test: finite-branch ⟨n₃(t)⟩ (T = 4, 5) along a dictionary-consistent trajectory versus de Sitter cos³, flat and open profiles, with no fitted shape parameters.
**T2994.** T2660 (S68 OPEN) — G(κ₀) and Λ(κ₄) at leading order from the Regge coefficients (α = 1: k₀ = 5.441399, k₄₁ = k₃₂ = −0.266212, V = 0.0232924), `CONDITIONAL_ON[X1a:PROVISIONAL, X3:PROVISIONAL, X4:ADOPTED]`.
**T2995.** T2661 (S68 OPEN) — minisuperspace reduction of the finite branch to an effective slice-volume action. Compare its kinetic coefficient with the S66 radion value n(n+2)/4.
**T2996.** Trajectory observables: ⟨N₀⟩, ⟨N₄⟩ and slice-volume profiles along the dictionary-consistent trajectories (S68 T2647 computed Z bounds only), for m ≤ 5, T ≤ 4, in every X2 cell.
**T2997.** Scenario-invariance report for Block B: statements robust across X2 cells and under X1a:ALT_HINGE, separated from those that are not.
**T2998.** Independent Python cross-check: the coupling dictionary on all stacked configurations, u*(7) (and u*(8) if computed), the slot-tree injection on m ≤ 7, the Aut-sector decomposition and the trajectory spectra.
**T2999.** Update the typed graph: M-2 status (PROVEN / NO_GO_SCOPED / OPEN with its exact form), the M-1, M-3 and M-4 nodes, and the P1 minimum repair set.
**T3000.** Block B summary: the M-2 verdict and the exact next continuum obligation.

---

# 4. BLOCK C — TASKS T3001–T3025 — P1 CORE LEFT UNATTEMPTED IN SESSION 68: SPECIES, FIRST ORDER, REAL STRUCTURE, PRODUCT SPECTRAL ACTION
**T3001.** T2724 (S68 OPEN) — **X5 route (b):** build the irreducible Q(√5, √13) spinor transport of S63 on the product carrier. Compute the commutant on e₊H and the taste multiplicity (1 or 2), exactly.
**T3002.** T2725 (S68 BLOCKED on T2724) — if route (b) gives one taste, verify polarisation, KO-6, order zero and first order with the product, and mark X5 natively resolved. If it gives two, record NO_GO_SCOPED with its class.
**T3003.** T2718 (S68 OPEN) — relaxed first order: inner fluctuations ω + JωJ⁻¹ + ω⁽²⁾ on C(V)⊗A_F with the product D. Count the local vector components per edge and the scalar content per vertex on T = 3, m = 1.
**T3004.** T2719 (S68 OPEN) — twisted spectral triple: an explicit twist ρ (action on C(V), A_F and the grading) compatible with the KD grading. Decide whether twisted first order holds for C(V)⊗A_F, exactly on T = 3, m = 1.
**T3005.** Local gauge-field verdict: using relaxed, twisted and link constructions, decide whether local gauge fields with the native gauge algebra arise as fluctuations (not as an imposed construction). Update `P1.L3.local_gauge_fields` (S68: NO_GO_SCOPED for 1⊗A_F).
**T3006.** T2722 (S68 OPEN) — real structure on the lattice carrier: construct J on a symmetrised or doubled carrier with both front and back actions (S67: no unitary front/back J, rank mismatch at 14 vertices). Verify order zero, J², JΓ signs and KO dimension.
**T3007.** T2723 (S68 OPEN) — orientability / Hochschild-cycle condition for the finite product (finite Poincaré-duality and orientation axioms). Exact.
**T3008.** T2726 (S68 OPEN) — Wilson-type doubler-lifting term in D_KD: compatibility with KO-6 and first order. State the chirality violation exactly (Nielsen–Ninomiya scope).
**T3009.** T2727 (S68 OPEN) — Ginsparg–Wilson / overlap KD factor on T = 3, m = 1: the explicit Wilson-kernel mass, Γ̂, the index and the taste count.
**T3010.** T2728 (S68 OPEN) — interaction X5–X7a: does each candidate species projector commute with the 16 Majorana blocks? Count the survivors (S67: 16, 2 Y₊-neutral).
**T3011.** T2729 (S68 OPEN) — interaction X6–X7a: order zero, first order (or its stated modification) and KO-6 for D = D_KD⊗1 + Γ_KD⊗(D0 + A_M) under each X6 alternative.
**T3012.** T2730 (S68 OPEN) — product KO dimension: the sign triple (ε, ε′, ε″) of the full product from the KD signs and internal KO-6, by the even-product rules, verified on the T = 3 factor.
**T3013.** T2731 (S68 OPEN) — product spectral action: extend the S67 F2 identities (Tr P², Tr P⁴) to the fluctuated operator, and extract the gauge-kinetic, Higgs-kinetic and potential coefficients exactly for each X6 alternative that yields local fields.
**T3014.** T2732 (S68 OPEN) — gauge-coupling ratios from the traces (Level B, `CONDITIONAL_ON[X6 scenario, X7b scenario]`). The NCG relation is a label only.
**T3015.** T2733 (S68 OPEN) — index and invertibility of the full product with Majorana blocks on T = 3 and T = 4 KD factors.
**T3016.** T2739 (S68 OPEN) — residual gauge algebra of each X6 alternative under the X7b scenario, compared with S67 F3 (dim 12).
**T3017.** T2672 (S68 OPEN) — taste–doublet relation: decompose Y (16) under the taste algebra M₂(Q(i)). Prove or refute that the doublet multiplicity 4 factors through the tastes. If it does, record H1 ⇒ X5 (or X5 ⇒ H1) in the register.
**T3018.** T2671 (S68 OPEN) — restrict the fluctuation module to e₊H and Je₊H: dimension and gauge decomposition.
**T3019.** T2670 (S68 OPEN) — under the X7a scenario, the commutant of {D0, A_M} in End_g(Y) = M₄(C), and the resulting doublet multiplicity.
**T3020.** T2668 (S68 OPEN) — fluctuations without first order on A_F: the scalar content of ω⁽²⁾ (extra doublets and singlets).
**T3021.** T2680 (S68 OPEN) — enumerate the D0 deformations satisfying order zero, first order, the J/Γ signs and gauge covariance (16-dim, 4 classes), and the eigenvalue patterns per class.
**T3022.** T2684 (S68 OPEN) — EWSB check: does the vacuum at D0 leave a single unbroken U(1) ray, Q = T3L + Y/2 in S67 normalisation, `CONDITIONAL_ON[X7b]`? Exact.
**T3023.** T2683 and T2685 (S68 OPEN) — σ–Higgs cross terms under the X7b scenario (symbolic scalar mass matrix), and the tree-level ρ-parameter (Level B, CONDITIONAL).
**T3024.** Independent Python cross-check: the route (b) taste multiplicity, the relaxed-fluctuation counts, the lattice J signs, the product KO signs, the Y decomposition under taste and polarisation, and the product trace identities.
**T3025.** Block C summary: the status of species (X5), local gauge fields (X6), the Higgs multiplicity (H1) and the product spectral action. Update the decision-packet entries for X5, X6, X7a and H1.

---

# 5. BLOCK D — TASKS T3026–T3040 — P1 FAMILIES AND VACUUM CARRY-OVER
**T3026.** Anomaly-free uniform flux: S68 found that only ±F gives a uniform index on the commutant C⁶, and F is anomalous. Prove that no combination of commutant U(1)s is both uniform in index and anomaly-free (or exhibit one). With this, the scope of the commutant-flux no-go is final.
**T3027.** T2695 (S68 OPEN) — non-abelian flux: the index of the product Dirac operator twisted by U(N) bundles on S² and T². Classify, by representation theory and c₁, the commutant bundles that give a uniform, anomaly-free index.
**T3028.** T2697 (S68 OPEN) — orbifolds with Wilson lines and flux: multiplicity formulas. Decide whether native data, rather than an input integer, fix the multiplicity.
**T3029.** T2700 (S68 OPEN) — APS index on the CDT slab, using the exact S66 η values (F3 orientation flag, F4 levels) for the boundary slices present. Decide whether a non-zero, block-uniform index arises natively.
**T3030.** T2701 (S68 OPEN) — domain-wall fermions on the CDT slab: localised chiral zero modes as a function of the number of walls (native or input).
**T3031.** T2702 (S68 OPEN) — taste chirality: can the 2 residual tastes carry a chiral index? Exact.
**T3032.** T2704 (S68 OPEN) — lattice verification: Wilson–Dirac index in an SU(2) background and on a T²/Z₂ orbifold lattice (exact index; NUMERICAL gap).
**T3033.** T2711 and T2713 (S68 OPEN) — taste–family bookkeeping (total species with 2 tastes and with hypothetical X5), and the hypercharge inheritance of the family zero modes under the X7b scenario.
**T3034.** T2742 and T2745 (S68 OPEN) — locate the S66 RVM operation (ν_eff = 1 − F − cF′) and express its term through the product spectrum. Compute the one-loop curvature of the σ potential at σ = 0 on T = 3, m = 1 per X2 cell.
**T3035.** T2747 (S68 OPEN) — verify the radion kinetic term n(n+2)/4 on the Whitney discretisation for the internal candidates.
**T3036.** T2750 and T2753 (S68 OPEN) — the flux term C implied by each family mechanism (shared geometry), r = ΛC/B² against the window (n+2)²/(4n(n+4)), and the shared-geometry compatibility table (families / radion / σ).
**T3037.** T2751 and T2752 (S68 OPEN) — the sign of Λ from the finite branch along dictionary-consistent trajectories (Block B), and the classification of stationary points (AdS / Minkowski / dS / none) using only derived terms, with every tuning codimension.
**T3038.** T2754, T2756 and T2757 (S68 OPEN) — joint σ–radion Hessian at every stationary point found; closed / flat / open external slices; and the vacuum energy at the minimum in X4 units (Level B, symbolic).
**T3039.** Selection audit for Block D: a machine-readable provenance trail (native / adopted / free) for every coefficient used in the family and vacuum results.
**T3040.** Block D summary, plus updated decision-packet entries for X7b, X8, X9 and Y1.

---

# 6. BLOCK E — TASKS T3041–T3065 — EJP ALGEBRA: GLOBAL FORM, CONVENTION-FREE Z6, PEIRCE-0 HIGGS SECTOR, CHIRALITY AND FAMILIES (SHARED BY P7–P9)
**T3041.** S69-B1 — construct an explicit Cartan subalgebra of so(10)⊕u(1) = inn(bi-Cayley) over Q(i) (rank 6). Compute the exact weights of W (16) and of V⁻ under it, and identify the highest weight. This certifies the half-spin identification at the weight level (T2877 used irreducibility and dimension).
**T3042.** Construct explicit Spin(10) central elements acting on W (the element −1 and the order-4 centre generator acting by ±i on the half-spin), or prove from the weights how the centre acts.
**T3043.** T2880/T2881 — decide the global form of the group generated on W⊕V⁻ by inn(bi-Cayley): certify or refute (Spin(10)×U(1))/Z₄, with the exact kernel. This removes the BLOCKED status.
**T3044.** Convention-free Z₆ (X11): using the Cartan weights, derive the U(1) normalisation from the weight lattice of the exponentiated action rather than from the primitive-charge convention. Decide whether the SM kernel is Z₆ unconditionally. If a choice remains, X11 stays UNDERDETERMINED with an explicit witness.
**T3045.** T2887 — construct the explicit triple isomorphism between the 6-dim colinear subtriple W_{1/2}(e₁) ∩ W_{1/2}(e₂) and M_{3,2}(C), or prove that none exists.
**T3046.** T2888 — compute inn of the 6-dim subtriple directly and compare it with g″ (dim 12: su(3)⊕su(2)⊕u(1)).
**T3047.** AUDIT C10 — **Peirce-0 Higgs test:** decompose the Peirce-0 sector of E22 in h₃(O_C) (complex dim 10) under so(10)⊕u(1) and under g″. Report the exact SM quantum numbers (triality, doublet, 6Y). Decide whether it is the vector 10 with (1,2)_{±1/2} ⊕ (3,1) ⊕ (3̄,1).
**T3048.** Real-form question for the Peirce-0 sector: determine whether κ (or the compact involution) restricts to a real structure on it. If so, count the complex Higgs doublets in the real form (expected one if the real 10 is selected). This is the EJP analogue of P1's H1 problem; record whether the doublet count is native or depends on a choice.
**T3049.** Colour-triplet partners: identify the (3,1) ⊕ (3̄,1) components accompanying any Higgs doublet found. Record whether anything native separates the doublet from the triplets (doublet–triplet splitting), or whether this is OPEN.
**T3050.** Decompose the full Albert 27 under so(10)⊕u(1) (expected 16 ⊕ 10 ⊕ 1) and under g″, with exact charges per sector. Export the sector table as data.
**T3051.** Chirality: decide whether W is a complex (non-self-conjugate) representation of g″, i.e. chiral, by computing the action of κ and of all invariant real/quaternionic structures on W (T2909 OPEN). Exact.
**T3052.** Representation traces and anomalies on W (T2910 OPEN): Tr Y, Tr Y³, SU(3)²Y, SU(2)²Y, grav²Y and the Witten SU(2) parity, computed from the explicit action matrices, not from a hand table.
**T3053.** T2905 — structure-group covariance of the cubic norm and adjoint on the Albert pair: verify N(gx) = χ(g)N(x) and the adjoint transformation for the generators of str(Albert) (79).
**T3054.** T2904 — the quartic invariant on the 56 (Freudenthal triple system over the Albert pair), invariance under e₇ (133), and its relation to the TKK grading.
**T3055.** T2821 — reverse construction hermitian triple → pair (W, conj W) as an operation, with round-trip tests on the matrix control, bi-Cayley and Albert.
**T3056.** T2828 — tripotent partial order (e ≤ f iff f − e is a tripotent orthogonal to e), implemented and tested; classify the minimal, rank-2 and maximal tripotents of the bi-Cayley pair.
**T3057.** T2882/T2893 — orbit classification of tripotents under the compact group (or its Lie algebra): construct an explicit automorphism permuting E00, E11 and E22, and one relating the four bi-Cayley minimal tripotents.
**T3058.** Families in the EJP algebra: decide exactly whether any native structure gives three copies of W, e.g. the three off-diagonal (Peirce-1/2-type) sectors of the frame E00, E11, E22 in h₃(O_C), the three E_kk-centred bi-Cayley embeddings, or triality. Compute their g″ content and mutual relations. State whether 3 arises natively or the T2894 no-go extends.
**T3059.** End(W) and the 10 ⊗ 10 decomposition (T2907): the exact decomposition of End(W) under so(10) (1 ⊕ 45 ⊕ 210 ⊕ … per Weyl dimensions), to locate the Yukawa-type invariants W ⊗ W ⊗ 10.
**T3060.** Yukawa-type invariant: compute the space of g″-invariant (and so(10)-invariant) trilinear maps W × W × (Peirce-0 sector) → C. Decide whether it is one-dimensional, i.e. a unique Yukawa structure per generation.
**T3061.** Compact-form positivity: verify that every Session 70 operator used for P7–P9 dynamics (traces, norms, quartic) is compatible with the compact real forms (52,26) and (79,54) certified in S69.
**T3062.** Independent Python cross-check: Cartan weights of W and V⁻, the centre action, the Peirce-0 decomposition, the anomaly traces on W, the Yukawa invariant dimension and the tripotent automorphisms.
**T3063.** Update the shared-algebra nodes in the typed graph: global form, X11 status, Higgs-carrier node, chirality node and families node. Every shared-algebra node is **path-neutral**: it gives a path status only through that path's own carrier and map.
**T3064.** Record coincidence nodes comparing the EJP sector table with the P1 content (S67/S68: Y₊ = T3R + (B−L) under X7b; 4 doublets in Ω¹). These nodes carry **no** evidential weight for either path (§0.3).
**T3065.** Block E summary: the global group, the X11 status, the Higgs-sector verdict, chirality, anomalies and families in the EJP algebra.

---

# 7. BLOCK F — TASKS T3066–T3085 — P7 CDT–EJP: STRUCTURE-PRESERVING TRANSPORT, CDT-DERIVED SELECTOR AND SATURATION
**T3066.** Restate the P7 Session 69 nodes as typed graph nodes: Albert fibre per vertex; forward incidence not a morphism (24/32 defects); time reversal an automorphism but not κ; averaging fails 32/32; asynchronous section tripotent (Peirce 5/80/77); f₄-invariant action density; refinement pullback 0 defects, midpoint defect 16; slice → rank UNDERDETERMINED.
**T3067.** Structure-group link transport: replace the failed incidence and averaging maps with transport by **structure-group elements on CDT edges** (g_ℓ ∈ Str(Albert) or its compact form, acting on fibres). Prove that the transported product is a pair homomorphism edge by edge, exactly, on [3,2].
**T3068.** Gauge covariance: show that the link transport is covariant under vertex-wise structure-group transformations, and that the f₄-invariant (or e₆-invariant) action density built from link holonomies is gauge invariant. Exact on [3,2] and [3,3].
**T3069.** Holonomy action: define a lattice action from plaquette holonomies of the structure-group links, with symbolic coefficients. Decide whether it reduces to a Yang–Mills-type action for the e₆ (or f₄) connection in the naive continuum (CONDITIONAL; no continuum claim).
**T3070.** MAP.CDT_dynamics→P7: define the map importing the CDT configuration ensemble (with the X1a/X3/X4 tags) into P7. Prove what it preserves (foliation, slice structure, automorphisms), and record exactly what it does not import (no D0, Y or Majorana data from P1).
**T3071.** Time reversal versus κ: search for an antilinear CDT-native involution (time reversal composed with complex conjugation of the fibre coordinates) that realises κ on sections. Prove or refute that it preserves the section products.
**T3072.** T2921 (S69 OPEN) — a CDT-derived χ_D^sat candidate: define the saturation functional from native CDT data (slice-volume ratios, coordination saturation or Whitney spectral data) at each vertex. Prove its range and its local, asynchronous character.
**T3073.** T2922 (S69 OPEN) — variational tripotent selector from the CDT action: minimise the f₄-invariant action density plus the link action over local tripotent choices on [3,2]. Decide whether the minimiser selects a tripotent (breaking the E00/E11/E22 symmetry) or stays degenerate (X10.P7 UNDERDETERMINED).
**T3074.** Saturation-triggered Peirce transition: define the local rule 'χ_D^sat(v) → 1 ⇒ select a minimal tripotent at v and pass to its Peirce-0 corner' as a typed operation. Verify that it is local and asynchronous and preserves the section-pair structure.
**T3075.** Spontaneous versus explicit selection: if the selector is degenerate, compute the residual symmetry and the orbit of minimisers. Decide whether the ensemble average restores the symmetry (no selection) or a boundary condition selects (explicit input, X10.P7).
**T3076.** T2927 — interface: test the per-vertex W_{1/2} (bi-Cayley) sector against boundary incidence on CDT slabs with boundary. Decide whether the interface sector is preserved by the link transport.
**T3077.** X12.P7 — spatial bridge attempt: define the spatial carrier as the slice simplicial complex with its Whitney cohomology (S68). Test candidate maps to the Peirce data (e.g. harmonic-form rank ↔ Jordan rank) for naturality under refinement and the link transport, at slice dimensions 1, 2, 3. Verdict per §0.6.
**T3078.** Refinement: extend pullback and averaging to the structure-group transport. Quantify the defect of link-transported refinement (S69 midpoint defect 16) and decide whether it vanishes for transport-compatible refinement.
**T3079.** Asynchronous dynamics: simulate exactly (small complexes) the local selection rule applied in a causal order on [3,2], [3,3]. Verify that the end state does not depend on the asynchronous order, or quantify the dependence.
**T3080.** Rank-3 → rank-2 dynamics: under the saturation rule, compute the section Jordan rank, the Peirce dimensions and the residual symmetry as functions of the set of saturated vertices. This is an algebraic statement; no spatial claim without X12.P7.
**T3081.** P7 matter content: at a selected vertex, the Peirce-1/2 sector is the bi-Cayley W. Through the link transport, decide whether the gauge-covariant matter content per vertex is W with g″ quantum numbers, i.e. whether the S69 sector table holds P7-natively.
**T3082.** P7 Higgs carrier: at a selected vertex, the Peirce-0 corner (dim 10). Decide whether the transport makes it a gauge-covariant scalar field with the Block E quantum numbers.
**T3083.** Independent Python cross-check: link-transport homomorphism, gauge covariance of the holonomy action, the selector minimisation on [3,2] and order independence of the asynchronous rule.
**T3084.** Update the P7 typed-graph rows and gate queries, and the X10.P7 and X12.P7 entries of the decision packet.
**T3085.** Block P7 summary: what is P7-native (with exact scope), what needs X10.P7 / X12.P7 / X11, and the next obligation.

---

# 8. BLOCK G — TASKS T3086–T3100 — P8 CST–EJP: CAUSAL-SET MAPS, INTERVALS, SELECTOR AND STABILITY
**T3086.** Restate the P8 Session 69 nodes as typed: the link operator is a morphism iff each element has at most one past link; the causal matrix never is; order automorphisms act as pair automorphisms; induced-subposet restriction is a morphism; two Aut-invariant selections (UNDERDETERMINED); ordering fractions vs rank UNDERDETERMINED.
**T3087.** Structure-group transport on causal links: assign g_ℓ ∈ Str(Albert) to each link of the Hasse diagram. Prove the transported link operator is a pair homomorphism on posets with multiple past links (diamond: S69 had 6 defects).
**T3088.** Covariance and invariants: vertex-wise structure-group covariance and gauge-invariant interval holonomies (chains of links). Exact on chain4, diamond, antichain3 and the diamonds D_r, r ≤ 3.
**T3089.** T2932 — Alexandrov-interval operators: define restriction and averaging over intervals I(x,y) as operations. Decide which are pair morphisms (with and without link transport).
**T3090.** T2934 — retarded Green operator on sections built from the causal matrix with transport. Exact; record whether it is a derivation, a homomorphism or neither.
**T3091.** T2938 — CST saturation functional from order-native data (interval cardinalities, chain lengths, ordering fraction). Range, locality and asynchronous character.
**T3092.** T2940 — overlapping-interval asynchronous selection: apply local selection on overlapping intervals in a natural order. Decide consistency on the overlaps and order independence.
**T3093.** Selector from a CST action: define a Benincasa–Dowker-type action on sections (BD coefficients applied to the f₄-invariant density) and minimise it over tripotent choices on small posets. Decide whether X10.P8 is resolved or stays UNDERDETERMINED.
**T3094.** T2942 — CST interface from the Peirce-1/2 sector: construct and test it under the transport.
**T3095.** T2943 — sprinkling and refinement stability: for 2D sprinklings (N ≤ 200, ≥ 20 seeds), test whether the selector and the transported products are stable as N grows (NUMERICAL, with exact per-instance results).
**T3096.** X12.P8 — spatial bridge attempt: use antichain (spatial-slice) data, e.g. thickened antichains and their nerve or homology, as the spatial carrier. Test naturality of any map to the Peirce data. Verdict per §0.6.
**T3097.** T2944 — CST ↔ CDT: only as an explicit MAP node with a proved preservation theorem. Otherwise record NO_GO[UNDERDETERMINED] and keep P7 and P8 separate.
**T3098.** Independent Python cross-check: transported link-operator homomorphism on the diamond, interval-operator morphism checks, the BD-type selector minimisation and the sprinkling-stability statistics.
**T3099.** Update the P8 typed-graph rows, gate queries and decision-packet entries for X10.P8 and X12.P8.
**T3100.** Block P8 summary.

---

# 9. BLOCK H — TASKS T3101–T3115 — P9 CFS–EJP: SPECTRAL ACTION ON H3(O), MINIMISERS, EMBEDDING UNIT AND SATURATION
**T3101.** Restate the P9 Session 69 nodes as typed: H₃(C) → H₃(O) embeddings depend on the unit (S⁶, X13); characteristic-polynomial invariants agree; Σ|λ| is not polynomial (scope 3×3); the pair functional is degenerate on idempotents; only inner derivations arise.
**T3102.** T2946 — audit the existing CFS carriers (P3/P6 code) for reuse as the P9 input type, and define the P9 carrier without importing P3/P6 conclusions.
**T3103.** Spectral invariance: although Σ|λ| is not a polynomial Jordan invariant, prove that every spectral function of the eigenvalues of x ∈ H₃(O) (via the characteristic polynomial) is F₄-invariant. Implement the exact eigenvalue data (roots as algebraic numbers) for the test elements.
**T3104.** CFS-type action on H₃(O): define L(x, y) from the spectrum of the Jordan product (or of U_x y) in the CFS form (Σ|λ_i|² − (1/2N)(Σ|λ_i|)²-type), with the exact formula recorded. Prove F₄-invariance.
**T3105.** T2952 — first variation of the action on the Cayley-plane orbit (rank-1 idempotents ≅ OP²). Derive the Euler–Lagrange condition exactly.
**T3106.** Minimisers on OP²: compute the action between pairs of rank-1 idempotents as a function of their Jordan inner product. Find the minimising configurations of N points on OP² for N ≤ 6, with exact values. Compare with the S68 P3 spin-dimension results only through a MAP node.
**T3107.** T2954 — compatibility of the minimisers with positivity and the compact algebra (52,26).
**T3108.** Selector from the minimisers (X10.P9): decide whether the minimising configurations single out a frame or tripotent up to F₄, or stay degenerate (S69: S(E00,E11) = S(E00,E22) = 0).
**T3109.** X13 — embedding unit: decide whether the CFS action or its minimisers fix the unit eₖ of H₃(C) → H₃(O) (S⁶ of choices), or whether X13 remains UNDERDETERMINED. Exact.
**T3110.** T2956 — CFS-native saturation functional from the spectral data (rank of the local correlation operator, saturation of the boundedness constraint). Range and locality.
**T3111.** X12.P9 — spatial bridge attempt: the CFS spacetime support (the set of minimising operators) as the spatial carrier. Test naturality of any map to the Jordan rank / Peirce data. Verdict per §0.6.
**T3112.** T2958 — represent a 2D boundary observable or a 2D bulk carrier in the finite CFS model, or prove that the finite model cannot represent either.
**T3113.** Independent Python cross-check: eigenvalue invariance under random f₄ elements, the action values on OP² pairs, the minimiser configurations for N ≤ 6 and the X13 verdict.
**T3114.** Update the P9 typed-graph rows, gate queries and decision-packet entries for X10.P9, X12.P9 and X13.
**T3115.** Block P9 summary.

---

# 10. BLOCK I — TASKS T3116–T3130 — GATES, RECORDS, VERIFICATION AND COMMIT
**T3116.** Evaluate the 54 gates (N1–N6 × P1–P9) at Level A and Level B, in the author state and the all-extensions counterfactual. Report the P1, P7, P8 and P9 rows in full and the frozen P2–P6 rows unchanged.
**T3117.** Anomalies (perturbative, mixed gravitational, global) on every chiral carrier produced in Blocks C, D and E, with path attribution.
**T3118.** Recompute the minimum repair sets of the P1, P7, P8 and P9 Level-A sinks. Compare P1 with S68: {M-1, M-2, critical point, EWSB}.
**T3119.** Regenerate `docs/audit/TASK2961_PLUS_TYPED_GRAPH.json` (+ schema), the generated `.md`, `…_PROOF_DEPENDENCIES.json` and every `docs/derivations/*/PATH_STATUS.md` (all nine) from the typed graph.
**T3120.** Finalise extension register v5 and Author Decision Packet v3. Adoption states are unchanged; only computed consequences are added.
**T3121.** Write `docs/audit/TASK2961_PLUS_MATHEMATICAL_RESULTS.md`, `…_GAP_REGISTER.md`, `…_LEVEL_B_PREDICTIONS.*` (conditional, with provenance) and `…_SCENARIO_MATRIX.json`.
**T3122.** Write `TASK2961_PLUS_TASK_RECORDS.json` (each of T2961–T3130 exactly once, closed enum, NO_GO sub-labels, path attribution), `…_BLOCKER_REGISTER.json` and `…_FALSIFICATIONS.json`.
**T3123.** Run one incremental offline Maven compile and record the result.
**T3124.** Run the focused Maven invocation once (`Session70CriticalDerivationTest` plus the touched Session 69 Jordan tests; budget under 10 minutes). Record the result and timing.
**T3125.** Run `tools/session70/verify_session70.py` once, independently of Java outputs, including the Session 69 certificate checks of Block A. Re-run only after a documented fix.
**T3126.** Registration, catalogue and coverage checks for all new operations. Write `…_VERIFICATION_SUMMARY.json` and `…_SOURCE_MANIFEST.json`, with CI recorded as `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.`
**T3127.** Edit in place the master checkpoint, README, SM progress/status and operation catalogue. Confirm that `pax_global_header` is untracked and ignored.
**T3128.** Write `SESSION70_REPORT_T2961_PLUS.md` and `SESSION70_HANDOFF.md`. Per path: derived, conditional (with adoption tags), NO_GO (with scope), OPEN. Name the highest-impact bottleneck per active path.
**T3129.** `git diff --check`. Commit with a message stating the task range, the compile / focused-test / verifier results and the operation count.
**T3130.** Set the next pointer to T3131 and name the exact next task.

---

---

# 11. IMPLEMENTATION RULES FOR ALL 170 TASKS

## 11.1 Deliver actual mathematics

For every task, aim for one of:
- a proof;
- an exact finite certificate;
- an independent computational verification;
- a counterexample;
- a proven underdetermination (with witnesses) or a scoped no-go (with its scope);
- a precise conditional statement with every assumption, adoption state and scenario exposed.

Do not substitute a list of possible approaches for a result. **Extend every finite test one size beyond the last positive case** before stating a selection, convergence or uniqueness result.

## 11.2 Path discipline

- Every record names its path (P1, P7, P8, P9, or SHARED for the Jordan-pair algebra).
- SHARED results never change a path status on their own; they enter a path only through that path's carrier and a proved map.
- P1 ↔ P7 transfers go only through `MAP.CDT_dynamics→P7`.
- No conclusion about P1's internal content follows from the EJP algebra, or the reverse.
- Frozen P2–P6 rows are carried unchanged. A Session 70 change to them must be an integration correction, recorded as such.

## 11.3 Mandatory directions

Each of the following must yield an implementation, exact result, counterexample or explicit mathematical blocker:

- the exact coupling dictionary and the M-2 compatibility verdict (audit C4); the u*(7) certificate; the slot-tree injection; Aut-sector and flip-sector positivity;
- X5 route (b); relaxed and twisted first order; lattice J; product KO dimension and spectral action; the taste–doublet relation;
- the anomaly-free uniform-flux question; non-abelian flux; the APS index;
- the Cartan weights of W, the Spin(10) centre, the Z₄ global form and a convention-free Z₆;
- the Peirce-0 Higgs decomposition and its real-form doublet count; chirality and anomalies of W; the Yukawa invariant; families in the EJP algebra;
- structure-group link transport for P7 and P8; CDT-, CST- and CFS-derived selectors and saturation functionals; the three spatial-bridge attempts under §0.6;
- the CFS-type spectral action on H₃(O) and its minimisers on OP²; the X13 verdict;
- the nine-path typed graph with 54 gates; register v5; an independent verifier that covers Session 69.

## 11.4 Verification

Use one focused class, `Session70CriticalDerivationTest`, exercising every new operation through registered typed flows. Reuse memoised exact computations and the Session 69 caches.

The independent Python verifier must not use Java outputs as its source of truth. At minimum it reconstructs:
- the Session 69 certificates listed in Block A;
- the coupling dictionary and u*(7);
- the route (b) taste multiplicity;
- the Cartan weights and centre action on W;
- the Peirce-0 decomposition;
- the anomaly traces;
- the P7 and P8 link-transport homomorphisms;
- the P9 spectral invariance and minimisers;
- typed-graph propagation over nine paths from the exported JSON.

If the verifier finds a discrepancy, fix the mathematical or source defect, not the verifier's expectation. Keep failed logs.

## 11.5 Task records

Every task T2961–T3130 appears exactly once in the task records, completed or not. Each record states:
- task ID, title and **path**;
- closed-enum label, NO_GO sub-label and scope, and `CONDITIONAL_ON[...]` with adoption tags and scenario;
- regime and acceptance level;
- exact mathematical statement;
- assumptions and tested domain;
- source operation or method;
- typed flow and test evidence;
- independent verification;
- typed-graph nodes affected;
- coefficient provenance (native / adopted / free) where applicable;
- physical interpretation, if justified;
- exact limitation and next dependency.

For any task not attempted, the record says why it ranked below the tasks that were done.

## 11.6 Final deliverables

Commit at least:

- `SESSION70_REPORT_T2961_PLUS.md`, `SESSION70_HANDOFF.md`
- `TASK2961_PLUS_TASK_RECORDS.json`, `TASK2961_PLUS_BLOCKER_REGISTER.json`, `TASK2961_PLUS_FALSIFICATIONS.json`
- `docs/audit/TASK2961_PLUS_BASELINE.json`
- `docs/audit/TASK2961_PLUS_TYPED_GRAPH.json` (+ schema; nine paths, 54 gates) and the generated `.md`
- `docs/audit/TASK2961_PLUS_EXTENSION_REGISTER.json` (v5, with X10–X13)
- `docs/audit/TASK2961_PLUS_AUTHOR_DECISION_PACKET.md` (v3)
- `docs/audit/TASK2961_PLUS_SCENARIO_MATRIX.json`
- `docs/audit/TASK2961_PLUS_MATHEMATICAL_RESULTS.md`, `…_GAP_REGISTER.md`, `…_LEVEL_B_PREDICTIONS.*`, `…_PROOF_DEPENDENCIES.json`, `…_VERIFICATION_SUMMARY.json`, `…_SOURCE_MANIFEST.json`
- `docs/audit/evidence/session70/`
- all nine `docs/derivations/*/PATH_STATUS.md` files (generated)
- `Session70Derivation.java` (or the existing-pattern equivalent), the new `ejp-*-70` operations, `Session70CriticalDerivationTest.java`, `tools/session70/verify_session70.py`
- the updated master checkpoint, README, SM progress/status and operation catalogue, edited in place.

Do not create duplicate competing status files. `pax_global_header` must be untracked and ignored.

## 11.7 Completion criteria

Session 70 succeeds scientifically if it delivers as many of the following as the mathematics permits:

1. An exact coupling dictionary and a decided M-2 compatibility statement (a positive trajectory construction or a scoped no-go), with Theorem J1 confirmed or corrected.
2. Execution of the Session 68 P1 core that was never attempted: the X5 route (b) verdict, local gauge fields from relaxed or twisted first order (or a proof of an algebraic obstruction), a lattice real structure, the product KO dimension and the product spectral action.
3. The EJP global form certified (Z₄ decided), Z₆ decided without convention or X11 proven necessary, and the Peirce-0 Higgs sector decomposed with its native doublet count.
4. Structure-preserving causal transport for P7 and P8, and a path-native selector verdict for each of P7, P8 and P9 (X10 resolved or proven necessary per path).
5. Three spatial-bridge attempts with §0.6 verdicts (X12 per path).
6. A nine-path typed graph with 54 gates, register v5 and an independent verifier covering Sessions 69 and 70.

**Never promote the Standard Model to derived unless the actual gate evidence supports it. No gate passes on a conditional, provisional, numerical, shared-algebra-only or extension-dependent result alone.**

The final report must name the highest-impact remaining bottleneck per active path and the exact next task, T3131.
