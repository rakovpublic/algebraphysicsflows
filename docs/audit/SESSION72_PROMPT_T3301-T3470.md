# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 72 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9
## Native Coefficient Signs (X14, X10, S9); Doublet–Triplet Splitting; Native Local Gauge Fields; Three Families; P1 Route (b) via Spin-Lift Cohomology; Pre-Registered Selection

**Repository:** `https://github.com/rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Previous session:** Session 71 (T3131–T3300), commit `7706b2e` (parent `b91db42`)  
**Previous task pointer:** T3301  
**Session 72 task allocation:** **T3301–T3470, exactly 170 tasks**  
**Paths in scope:** P1, P7, P8, P9 (P2–P6 frozen)

**Primary objective — the author's request:** an **algebraic (structural) SM derivation.**

Session 71 reduced the selection problem of the EJP paths (P7–P9) to a few **signs of native coefficients**:
- the sign of c (X14: colinear vs orthogonal second tripotent);
- the sign of β (X10.P7);
- the sign of μ² (S9: vacuum existence).

Beyond these signs, four problems remain:
- the triplet fate (S11);
- local gauge fields (S10);
- three families (S6);
- in P1, the never-executed Dirac-stack work.

Session 72 must attack exactly these. A structural claim needs only signs and orbit types, never magnitudes.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and derivation session.

- Reconcile Session 71 with the external audit (§1.2) first.
- Execute the tasks in the §0.12 priority order.
- Every unresolved task gets an exact status and reason. A task that is not attempted states why it ranked lower.
- **P1 structural work has been skipped three sessions running.** Session 72 runs the P1 stack tool **inside Block A** (T3305–T3306), and the minimum P1 set (§0.12) is mandatory.

## 0.1 Scientific status

The SM remains **NOT_DERIVED**: STRUCT BLOCKED on all paths, N-gates 0/54, until actual evidence changes. A STRUCT result is not a physical derivation and never promotes N-gates.

Task-record labels form a **closed enum**:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- `NO_GO` carries a sub-label (`UNDERDETERMINED` / `NO_GO_SCOPED`) and a scope.
- `CONDITIONAL` carries `CONDITIONAL_ON[...]`.
- `UNKNOWN` is not allowed.

## 0.2 Framework architecture

The pipeline is **`Algebra` → builder / registered operations → `MathTool` → typed flow**.

Extend the existing code:
- the `mathematics/jordan/Session70*` and `Session71*` classes;
- `Session71TypedGraph`;
- `Session71StructGate`;
- `ExceptionalJordanPairAlgebra`;
- `CCDRFinitePathAlgebra` with its Session 68–71 operations;
- `DAOModuleFlow`.

No parallel engine. Every result needs:
- a source operation;
- a registered `*-72` operation;
- a typed flow;
- a focused test;
- a record;
- an independent Python check.

**No hardcoded SM data.** `docs/audit/TASK3131_PLUS_SM_COMPARATOR.json` stays the only SM reference, read only by `Session71StructGate`. Verifier check 1 must pass.

## 0.3 Path independence

- P1 ↔ P7 interact only via `MAP.CDT_dynamics→P7`.
- SHARED (Jordan-pair) results enter a path only via `MAP.SHARED→Pk`.
- P1 and EJP content are identified only through a proved map (Block F bridging test). Otherwise they are coincidence nodes with no evidential weight.

## 0.4 CCDR hard core

The hard core is local asynchronous dimensional reduction, one dimension at a time, with \(\chi_D^{sat}\to1\). No time crystals, oscillating crystallisation or global collapse. No extension modifies it.

## 0.5 Geometric hypotheses

- Hypersphere, compactification and the parent dimension are hypotheses or symbolic.
- 3→2 is a conjectural target.
- The SpatialDimensionBridge contract (independent spatial carrier, proved map, naturality) is binding for any 3→2 claim.

## 0.6 Extension register (v7)

**Author state, unchanged:**
- X1a PROVISIONAL, X3 PROVISIONAL (α > 7/12), X4 ADOPTED.
- NONE: X1b, X2 (scenario matrix), X5–X9, H1, H2, Y1, X10.P7/P8/P9, X12.*, X13, X14, X16.P1/P7/P8/P9, X17.
- NATIVE_RESOLUTION (outside adoption): X11, X15.
- X13 within-orbit: ORBIT_INVARIANT.

**New candidate entries** (NONE; attack them natively first):
- **X18:** sign data of the effective potential, per path (sign c, sign β, sign μ², sign of the triplet-mass operator), when a path action does not fix them.
- **X19:** spin-lift / spin-structure class for the P1 face transport, only if H¹(M; Z₂) ≠ 0 on the tested complex.

**Rules:**
- ADOPTED and PROVISIONAL mean CONDITIONAL, never DERIVED.
- The session never changes adoption states.
- **Derive, don't select.**

## 0.7 STRUCT gate (unchanged definition, binding)

S1–S11 exactly as in Session 71 (`Session71StructGate`), with statuses NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON / NO_GO / OPEN. **Do not change the gate definition in this session.**

Gate-definition questions go into the decision packet as **author items**, evaluated both ways but never applied, for example:
- splitting S9 into S9a (breaking pattern) and S9b (vacuum existence);
- whether S11 requires proton protection, or only a native triplet fate.

## 0.8 Pre-registration of selection principles (new, binding)

Before computing which orbit type, sign or configuration a principle selects:
1. Write the principle to `docs/audit/evidence/session72/preregistration/<id>.md`:
   - the functional (formula);
   - the carrier;
   - the coefficient provenance (native / adopted / free), and for a native coefficient, its derivation;
   - the tie-break rule;
   - the exact computation to be run.
2. Record its SHA-256 in the task record **before** running the computation. The result file must quote that hash.
3. A principle may not be edited after its result is known. A revised principle is a new pre-registration, and both results are reported.
4. The verifier checks that every selection-type result cites an existing pre-registration whose hash matches.

## 0.9 Signs, not magnitudes (binding)

- A structural claim may depend on the **sign** of a coefficient. That sign is native if it follows from a native positivity or structure (for example, fₖ = ∫f·u^{k−1}du > 0 for f ≥ 0; positivity of the CFS Lagrangian; the sign fixed by X3:PROVISIONAL in the CDT action, which is then CONDITIONAL_ON[X3]).
- Magnitudes are Level B and never enter STRUCT.
- A sign that depends on a free magnitude ratio is `NO_GO[UNDERDETERMINED]`. Give the exact boundary (e.g. c changes sign at f₂f₆/f₄² = r₀).

## 0.10 Orbit invariance and Michel (binding, from Session 71)

ORBIT_INVARIANT requires three things:
1. a single orbit (by exact decomposition);
2. equivariance of every STRUCT invariant;
3. a native orbit-type selection.

MICHEL_CRITICAL, ORBIT_INVARIANT and NATIVELY_SELECTED are recorded separately. Michel criticality alone never selects.

## 0.11 Resource-limited verification (lessons from audit E2, E3)

**Budget:**
- **Compile:** one incremental offline compile, `mvn -o -q -f groupimp/pom.xml -DskipTests test-compile`. **Do not edit sources after the compile and before the focused run.**
- **Focused Maven run:** one invocation of `Session72CriticalDerivationTest`, the `Session71CriticalDerivationTest` regression and the catalogue test. **Exclude `AlbertJordanPairExactTest`** (385 s; record it as `NOT_RUN_RESOURCE_LIMIT`). The run must finish under 10 minutes; Session 71's equivalent ran in 67 s.
- **P1 stack tool:** one standalone run, up to 30 minutes, outside surefire (Block A).
- **Verifier:** one run of `tools/session72/verify_session72.py`.
- **Checks:** catalogue, coverage and `git diff --check`.

**Commit everything the verifier reads.** That includes `docs/audit/evidence/session72/`, and the restored `evidence/session71/` (audit E2). The verifier must fail, not crash, when an evidence file is missing.

Full suites: `NOT_RUN_RESOURCE_LIMIT`. CI: `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.` Never fabricate results.

## 0.12 Priority order and mandatory minimum

**Priority order:**
1. Block A (including the P1 stack run).
2. **Block B** (native signs) and **Block C** (doublet–triplet and exotics).
3. **Block F minimum set:**
   - T3416: spin-lift cohomology;
   - T3417: route (b);
   - T3419: relaxed first order;
   - T3420: twisted spectral triple;
   - T3434: P1 ↔ EJP bridging test.
4. **Block E** (S10) and **Block D** (families).
5. Remaining Block F and Block G.
6. Block H (must be done in every case).

---

# 1. BASELINE — RECONCILE BEFORE WORK

## 1.1 Session 71 (`7706b2e`)

**Overall**
- Records: PAI 54, PCA 34, PARTIAL 14, CONDITIONAL 8, NO_GO 9, BLOCKED 4, OPEN 47.
- STRUCT BLOCKED on all nine paths, in both states. N-gates: author 0/0/54, all extensions 0/18/36.
- 493 nodes / 739 edges; the typed graph is now Java.
- Catalogue 4147 operations / 144 builders.

**Chain (SHARED)**
- g′ = Stab_so(10)(line e₁), dim 25, A4.
- g″ = Stab(vector e₁) ∩ Stab(line e₂), dim 12, A2+A1.
- The rank-1 Albert orbit (Cayley plane) and the pure-spinor orbit of e₁ (projective dim 10) are Michel-isolated. Rank-1 points are saddles of N on the sphere (inertia 1, 9, 16).
- **X14:** colinear e₂ gives g″ (12); orthogonal f gives a u(4)-type algebra (16). Both are Michel-critical. For V = a|x|² + b|x|⁴ + cF, F/|x|⁴ = 1/6 at e₁ and 1/12 at e₁+f, so **the type depends on sign c**: NO_GO[UNDERDETERMINED].
- The slot swap gives orbit invariance within a type.

**Higgs**
- X15 NATIVE_RESOLUTION: J₀ is unique up to phase, giving **one complex doublet**, with H̃ = J₀H.
- No so(10)⊕u(1)-compatible real structure exists.
- 64 native compositions with κ: none compatible.
- The colour-singlet part of A0 is h₂(C)_C.
- EWSB orbit: unique, with stabiliser su(3)⊕u(1)_em. **Vacuum existence is OPEN.**

**Yukawa and exotics**
- Yukawa: 9 g″-invariants (4 doublet-type, 5 triplet-type). Native B−L charges (3,1,1,−1,−3,−3).
- QQT and QLT̄ are allowed. Proton protection: NO_GO_SCOPED.
- ν^cν^c is allowed after breaking to g″.
- Goldstones: 21, 13, 3.

**Families**
- Freudenthal 56: ω-invariant, 133-dim algebra; quartic invariant (Krutelevich check).
- e₇ route vector-like (27 + 27̄ + 1 + 1): NO_GO_SCOPED.
- e₈, triality, tensor routes: not built.

**Local gauge fields (S10)**
- Vertex-built links are flat on P7 and P8.
- The P9 frame action has only global symmetry.
- P1 product fluctuations give none.
- X17 (independent links) added.

**Path selectors**
- P7: β = −1 gives one orbit; β = +1 gives 108 minimisers in 3 orbits. On [3,3] with β = +1: 6 minimisers in one orbit.
- P8: chain4 1 orbit; diamond 2; antichain3 3; chain5 1; 2+2 5.
- P9: F₄ transitive on minimal idempotents; X13 within-orbit invariant.

**P1**
- u*(6) and u*(7) certified exactly.
- Stack profiled: 105 s, 1.25 GB, 6/7 cached. `combinedCarrier63` failed on an argument bug; fixed, not re-run.
- T3226 (route b) BLOCKED: "per-face spin-lift sign choices".
- 15 P1 tasks OPEN.

## 1.2 External audit of Session 71 (binding inputs)

**Reproduction:** compile EXIT 0. Focused Maven (`Session71CriticalDerivationTest` + catalogue) **7/7 PASS in 67 s**. `verify_session71.py`: 0a FAIL (pax); 0b–11c PASS; then a **crash** on the missing `docs/audit/evidence/session71/p1_stack_cache/manifest.tsv`.

- **E1:** `pax_global_header` is tracked (11th recurrence).
- **E2:** `docs/audit/evidence/session71/` was not uploaded: the P1 cache, the manifest and the isolation grep are lost.
- **E3:** the official focused run timed out because of `AlbertJordanPairExactTest` (385 s) and a post-compile edit.
- **E4:** P1 structural work has been skipped three times.
- **E5:** T3226's blocker is probably not real. Spin lifts are fixed up to a Z₂ coboundary gauge and H¹(M; Z₂). On S³ × I, H¹ = 0, so any cocycle-consistent lift is valid, and gauge-invariant outputs (the commutant, the taste count) cannot depend on it.
- **E6:** the selection problem has collapsed to native coefficient signs: sign c (X14), sign β (X10.P7), sign μ² (S9). Signs can be native even when magnitudes are free (positivity of spectral moments, of the CFS Lagrangian, X3).
- **E7:** a native doublet–triplet candidate. B−L vanishes on the A0 doublets and is ∓2 on T and T̄, so (B−L)², or the Peirce operators of the selected e₁ and e₂, split triplets from doublets: the Dimopoulos–Wilczek pattern. T3185 tested only representation separation.
- **E8:** untested native S10 candidates:
  - Regge spin-connection holonomy (deficit angles), plus a map to the internal algebra;
  - reduction-residual links from CCDR's one-dimension-at-a-time reduction (Kaluza–Klein type);
  - CFS local unitary freedom of spin spaces (the native gauge freedom of CFS).
  If none works, X17 becomes an author decision.
- **E9:** families. Not built: the e₈ 5-grading, triality, the Dubois-Violette–Todorov off-diagonal route and trinification su(3)³ ⊂ e₆. P7 T3211 needs a W-valued Kähler–Dirac operator, which can be implemented.
- **E10:** S1–S5 are blocked in the author state only by the X14/X10 bits.
- **E11:** there is no guard against post-hoc selection. Fixed here by pre-registration (§0.8).

## 1.3 Files to re-read

- `SESSION71_REPORT_T3131_PLUS.md`, `SESSION71_HANDOFF.md`, `TASK3131_PLUS_TASK_RECORDS.json`
- `docs/audit/TASK3131_PLUS_{STRUCTURAL_SM_REPORT,MATHEMATICAL_RESULTS,GAP_REGISTER,EXTENSION_REGISTER,AUTHOR_DECISION_PACKET}`
- the `Session71*` sources, `tools/session71/*` and `run_p1_stack.sh`
- the S63 spinor-transport sources
- the S67/S68 product-triple sources
- the S68 spectral-action moment code
- Baez–Bokor–Boyle, arXiv:2607.10833, for definitions only
- External audit `Session71_audit.md`

---

## 1.4 Block map (170 tasks)

| Block | Tasks | Count | Content |
|---|---|---|---|
| A | T3301–T3315 | 15 | Preflight, pax/evidence repair, P1 stack run, pre-registration, sign inventory (ALL) |
| B | T3316–T3345 | 30 | Native coefficient signs from path actions: X14 (c), X10 (beta), S9 (mu^2), pre-registered (SHARED + paths) |
| C | T3346–T3365 | 20 | Doublet-triplet splitting (B-L)^2 / Peirce operators, exotic fates, open SHARED structure |
| D | T3366–T3395 | 30 | Three generations: e8 5-grading + Distler-Garibaldi, triality, DVT, trinification, P7 W-valued KD (SHARED + paths) |
| E | T3396–T3415 | 20 | Native local gauge fields S10: Regge holonomy, reduction-residual links, CFS local unitary freedom, X17 item |
| F | T3416–T3440 | 25 | P1 structural (mandatory minimum): spin-lift H^1, route (b), relaxed/twisted, J, H1, P1-EJP bridge |
| G | T3441–T3455 | 15 | P7/P8/P9 path integration and STRUCT rows |
| H | T3456–T3470 | 15 | STRUCT + 54 N-gates, records, verification, commit |

---

# 2. BLOCK A — TASKS T3301–T3315 — PREFLIGHT, PACKAGING REPAIR, P1 STACK RUN, PRE-REGISTRATION INFRASTRUCTURE
**T3301.** Inspect the live repository: HEAD (expected `7706b2e`, parent `b91db42`), cleanliness, author metadata. Record the pointer T3301 and confirm that T3301–T3470 are unused.
**T3302.** AUDIT E1 — untrack `pax_global_header` (11th recurrence) and keep check 0a. Add a pre-commit hook script (`tools/hooks/pre-commit`) that rejects the file, plus README and handoff instructions for the upload.
**T3303.** AUDIT E2 — restore `docs/audit/evidence/session71/` (P1 stack cache, manifest, isolation grep) by regenerating it from the Session 71 tools. Make `verify_session71.py` and `verify_session72.py` report a FAIL, not crash, when an evidence file is missing.
**T3304.** Reproduce the baseline once: compile; `verify_session71.py` (audit: 0a FAIL, 0b–11c PASS, then crash on the missing cache); focused `Session71CriticalDerivationTest` + catalogue (audit: 7/7 in 67 s).
**T3305.** AUDIT E4 (part 1) — run the P1 stack tool once, standalone (≤ 30 min), including the fixed `combinedCarrier63` entry [face, α] = [5, 3/4]. Cache all 7 entries with SHA-256 and **commit the cache**.
**T3306.** AUDIT E4 (part 2) — extend the stack tool with the entries Block F needs: relaxed-fluctuation operators, the twist candidates, the doubled-carrier J and the spin-lift cocycle data. Run them in the same budgeted tool run where feasible. Record per-entry timing.
**T3307.** Implement the pre-registration protocol (§0.8) as an operation: write the principle file, compute its SHA-256, register it in a ledger (`docs/audit/evidence/session72/preregistration/LEDGER.json`) and enforce hash citation in results. Add a verifier check.
**T3308.** Register v7: add X18.P1/P7/P8/P9 (sign data, NONE) and X19 (spin-structure class, NONE, conditional on H¹ ≠ 0). Carry all other states unchanged.
**T3309.** Author Decision Packet v5: add gate-definition author items (S9a/S9b split; the S11 proton-protection requirement versus triplet fate). Evaluate each both ways as a scenario, never applied. Add an X17 decision item with the native-attempt status.
**T3310.** Focused-test hygiene (audit E3): create `Session72CriticalDerivationTest` using only fast exact checks (< 3 min total). Document the exact Maven selection excluding `AlbertJordanPairExactTest`.
**T3311.** Write `docs/audit/TASK3301_PLUS_BASELINE.json`: tips, Session 71 counts, audit E1–E11, the restored evidence, the P1 stack timings and the starting STRUCT table.
**T3312.** Starting STRUCT table for P1, P7, P8 and P9 (from `Session71StructGate`, unchanged definition), with the exact blocker list per component.
**T3313.** Sign inventory: list every coefficient whose sign decides a STRUCT component (c for X14, β for X10.P7, BD weights for X10.P8, μ² for S9, triplet-mass coefficients for S11, the P9 frame-action sign) with its current provenance. This is the Block B work list.
**T3314.** Verifier scaffold `tools/session72/verify_session72.py`: pax, evidence presence, comparator isolation, pre-registration hashes and record enum. Session 71 checks are imported, not copied.
**T3315.** Write the Block A summary, and record the exact P1 stack state that Block F will use.

---

# 3. BLOCK B — TASKS T3316–T3345 — NATIVE COEFFICIENT SIGNS: X14, X10, S9 FROM PATH ACTIONS (PRE-REGISTERED)
**T3316.** Invariant basis on the selector/Higgs space: the ring of K₀-invariant (and g′-, g″-invariant) polynomials up to degree 4 on W ⊕ A0 ⊕ (second-tripotent data): |w|², |w|⁴, F(w) (pure-spinor quartic), |h|², |h|⁴, the mixed terms |w|²|h|², the W–A0 couplings (e.g. q(w)·h via the vector bilinear), and the (B−L)-type terms. Give an exact basis with dimensions.
**T3317.** Evaluate every basis invariant exactly on the competing orbit types: e₁; e₁+e₂ (colinear, g″); e₁+f (orthogonal, u(4)-type); the Pati–Salam-type point (if constructed); and the Higgs direction h ∈ D⁺. Produce the exact table of values (Session 71: F/|x|⁴ = 1/6, 1/12).
**T3318.** Orbit-type phase diagram: in the coefficient space (a, b, c, …), compute the exact regions where each orbit type is the global minimum on the relevant sphere. State the boundaries as sign or ratio conditions.
**T3319.** Pre-register (§0.8) principle PR-P9-1: the P9 CFS action (τ²/2 Lagrangian, Session 70) extended to configurations carrying W- and A0-data via the Jordan pair. Derive the induced coefficients of the Block B basis and their signs from the CFS structure (positivity of the Lagrangian; the boundedness constraint).
**T3320.** Compute PR-P9-1: the induced signs and which orbit type (colinear or orthogonal) minimises. The result cites the hash. Verdict for X14 in P9: NATIVE / CONDITIONAL / NO_GO[UNDERDETERMINED] with the ratio boundary.
**T3321.** Pre-register PR-P7-1: the P7 f₄-invariant action density plus the CDT selector term (Session 70/71), with β's sign derived from the CDT action (Regge sign conventions, CONDITIONAL_ON[X3] where it enters). State the derivation of β's sign before computing.
**T3322.** Compute PR-P7-1: sign β, the resulting orbit structure on [3,2], [3,3] and [4,3] (one size beyond), and the induced coefficient c for the second tripotent. Verdicts for X10.P7 and X14 in P7.
**T3323.** Pre-register PR-P8-1: the BD-type action with the BD coefficients fixed by the causal-set d'Alembertian (native numbers, not chosen). Record the induced selector potential.
**T3324.** Compute PR-P8-1: minimiser orbits on chain4, diamond, antichain3, chain5, 2+2 and one larger poset. Verdict for X10.P8 (ORBIT_INVARIANT if one orbit; MULTI_ORBIT otherwise).
**T3325.** Pre-register PR-P1-1: the P1 spectral action with moments fₖ for an arbitrary non-negative cutoff f ≥ 0 (signs native, magnitudes free). The induced sign of the Higgs quadratic term μ² and of the quartic, from the product trace identities (Session 67 F2).
**T3326.** Compute PR-P1-1: the sign of μ² and of λ, as functions of the moment signs only. Verdict for S9 vacuum existence in P1: NATIVE sign, or UNDERDETERMINED with the exact ratio boundary (e.g. f₂f₆/f₄² = r₀).
**T3327.** Pre-register PR-SH-1: an EJP spectral action. Build a Dirac-type operator on W ⊕ A0 ⊕ W* from the Jordan-pair data (Yukawa trilinear plus the selector couplings), take the spectral action with f ≥ 0, and derive the signs of μ² and c.
**T3328.** Compute PR-SH-1: the signs of μ² (Higgs) and c (X14) from the EJP spectral action. Verdict for S9 vacuum existence and X14 on the SHARED carrier, entering the paths only via MAP.SHARED→Pk.
**T3329.** Cross-check: compare the X14 verdicts from PR-P9-1, PR-P7-1 and PR-SH-1. Report agreement or disagreement exactly; no averaging, no choice among them.
**T3330.** Pati–Salam branch: construct the so(6)⊕so(4)-type selection point (Session 71 T3160 did not) and evaluate the Block B invariants on it. Include it in every phase diagram.
**T3331.** Enumerate every maximal-rank isotropy type reachable from W ⊕ A0 data (complete T3159). Each must appear in the phase diagrams, so the SM branch is compared against all alternatives.
**T3332.** Sign robustness: for each native sign derived, prove that it holds for **every** admissible coefficient magnitude, i.e. it depends only on positivity data. Otherwise give the exact counter-region.
**T3333.** Second-order stability: at each selected minimum, compute the Hessian on the orbit's normal space and verify a true minimum, not a saddle (Session 71: rank-1 points are saddles of N).
**T3334.** Michel versus minimum: for every Michel-critical orbit of Session 71, record whether it is a minimum, a saddle or a maximum of each pre-registered action.
**T3335.** Higgs vacuum orientation: given μ² < 0 natively, prove that the minimum lies on the doublet orbit (stabiliser su(3)⊕u(1)_em) and not on a triplet or mixed direction (colour-breaking check), using the exact invariant values.
**T3336.** Colour-breaking check, P1: the same statement for the P1 scalar content (4 doublets plus singlets), under each H1 scenario.
**T3337.** Combined vacuum: joint minimisation of the selector and Higgs invariants (the full Block B basis) for each pre-registered action. Exact stationary-point classification, including whether electroweak and chain breaking can coexist.
**T3338.** Hierarchy of steps (structural): decide whether the pre-registered actions order the chain steps (E₆ → SO(10)×U(1) → U(5) → SM before EWSB) by the signs alone. Ordering by magnitudes is out of scope.
**T3339.** Typed-graph update: the X14, X10.P7/P8/P9 and S9 nodes take pre-registered native-sign evidence, with CONDITIONAL_ON[X3] where the CDT sign enters.
**T3340.** Independent Python cross-check: the invariant basis, the invariant values on all orbit types, the phase-diagram boundaries, the induced signs for every pre-registered principle and the Hessians.
**T3341.** Falsification watch: if any pre-registered action selects the orthogonal (u(4)-type) branch or a colour-breaking vacuum, record it prominently as a structural falsification for that path.
**T3342.** Author-decision consequence table: for each path, what X18 adoption would be needed if a sign stays UNDERDETERMINED, and what each sign choice implies.
**T3343.** STRUCT re-evaluation after Block B (S1–S5, S7–S9) for P1, P7, P8 and P9.
**T3344.** Coincidence check: compare the P1 and EJP sign results (no transfer).
**T3345.** Block B summary: native signs found, the X14/X10/S9 verdicts, and any falsification.

---

# 4. BLOCK C — TASKS T3346–T3365 — DOUBLET–TRIPLET SPLITTING, EXOTIC FATES, OPEN SHARED STRUCTURE
**T3346.** Native mass operators on A0: enumerate the g″-invariant Hermitian operators built natively from the selected data. These include (B−L)² from the native B−L (T3192), the Peirce projections P_k(e₁), P_k(e₂) restricted to A0, the quadratic operators Q_{e_i} and the Casimirs of the chain algebras. Give their exact eigenvalues on H, H̃, T and T̄.
**T3347.** Dimopoulos–Wilczek test (audit E7): prove that (B−L)² (or the Peirce operator that equals it) vanishes on the doublets and is non-zero on the triplets. Derive whether it arises from a pre-registered action's coupling between A0 and the selector fields, with native sign. Pre-register first (PR-DT-1).
**T3348.** Compute PR-DT-1: the triplet mass sign and the doublet masslessness at the structural level. Verdict on the S11 triplet fate: 'massive by native mechanism', CONDITIONAL, or OPEN.
**T3349.** Stability of the doublet zero: show that no other native invariant (from the Block B basis) lifts the doublet zero, or give the exact lifting term. Structural 'missing-partner' statement.
**T3350.** Proton (S11): with heavy triplets natively, re-evaluate the Session 71 NO_GO_SCOPED as 'triplet-mediated B violation suppressed by the native mass' (structural). Record whether any dimension-4 B-violating coupling not involving T survives.
**T3351.** Broken-generator table (complete T3172): the g″ quantum numbers of the 21, 13 and 3 broken generators (leptoquark X/Y types, Z′-type). Fate of each (eaten: Goldstone count matches).
**T3352.** A0 charges (complete T3187): electric charge on each A0 component from the native isotropy.
**T3353.** Yukawa Clebsch–Gordan (complete T3191): decompose the unique so(10) Yukawa into the 9 g″ monomials. Derive the structural relations (Y_u = Y_d = Y_e = Y_ν at the so(10) point) as CONDITIONAL structural predictions, and record how breaking relaxes them.
**T3354.** Triplet Yukawas: the coefficients of QQT and QLT̄ relative to the doublet Yukawas from the same so(10) invariant (structural ratios).
**T3355.** M_{3,2}(C) explicit basis isomorphism (T3149) on all basis triples, and the group-level automorphism group of the triple (T3150) with the Z₅ / Z₆ reconciliation.
**T3356.** Group-level stabiliser of the full selected flag (T3170): its component group and faithful image on W ⊕ A0. Certify (SU(3)×SU(2)×U(1))/Z₆ at group level (S2).
**T3357.** Variety of 6-dim colinear subtriples (T3169): dimension, U(5)-orbit structure and the relation to the X14 orbit types.
**T3358.** Remaining real forms (T3179, T3180): the hermitian-triple involution V⁺ → V⁻ on A0, and the real Albert h₂(O) (so(9,1)) restriction. Check consistency with X15 (J₀).
**T3359.** e₆ and e₇ under g′ with exact centre (T3157): locate every su(5)-adjoint component and every potential extra selector carrier.
**T3360.** Neutral-singlet Majorana: the ν^c Majorana term (allowed after g″, T3196). Determine natively which selector field supplies it, with sign at the structural level.
**T3361.** Exotic inventory (S11), complete: every non-SM state (scalar, fermion, gauge) on the SHARED carrier with its fate (eaten / native mass with sign / unexplained), exactly.
**T3362.** Independent Python cross-check: mass-operator eigenvalues, the DW test, the broken-generator table, the Yukawa Clebsch–Gordan decomposition, the flag stabiliser group and the M_{3,2}(C) isomorphism.
**T3363.** STRUCT S2, S8 and S11 evidence updates (SHARED, entering paths via MAP).
**T3364.** Typed-graph update for all Block C nodes.
**T3365.** Block C summary: the triplet-fate verdict and the remaining exotics.

---

# 5. BLOCK D — TASKS T3366–T3395 — THREE GENERATIONS: e8, TRIALITY, DUBOIS-VIOLETTE–TODOROV, TRINIFICATION, PATH ROUTES
**T3366.** T3203 — build the 5-graded Lie algebra g = C ⊕ 56 ⊕ (e₇⊕C) ⊕ 56 ⊕ C from the Freudenthal triple (Session 71 T3202) natively. Verify dim 248 and the Jacobi identity (exact sparse; sampled, then exhaustive where feasible).
**T3367.** Killing form and real form of the constructed e₈. Identify the compact or split type natively.
**T3368.** T3204 — the centraliser of the native e₆ in e₈: prove it is su(3), and give the exact decomposition (78,1) ⊕ (1,8) ⊕ (27,3) ⊕ (27̄,3̄).
**T3369.** Family content on e₈: restrict (27,3) ⊕ (27̄,3̄) to so(10)⊕u(1) and to g″. Count W-copies and conjugate copies exactly.
**T3370.** T3206 — Distler–Garibaldi test, computed: for the native e₈, decide whether any embedding of g″ ⊕ (Lorentz-type sl(2,C) from native data) gives a chiral three-family content. Report the computed obstruction, not a citation.
**T3371.** T3207 — chirality rescue via path gradings: test whether the e₈ grading degree, P7's time orientation (κ) or P8's causal order projects out the 27̄ copies on the finite carriers. Exact typed hypothesis test.
**T3372.** T3208 — frame stabiliser so(8): decompose h₃(O_C) = 3 ⊕ 8_v ⊕ 8_s ⊕ 8_c and W under so(8) ∩ g″.
**T3373.** T3209 — native triality automorphism: construct it from the octonion multiplication and verify its order 3 and its action on the three off-diagonal sectors.
**T3374.** Dubois-Violette–Todorov route: under the colour su(3) ⊂ g₂ (X13 orbit), decompose each off-diagonal octonion sector as 1 ⊕ 1 ⊕ 3 ⊕ 3̄. Test whether the three off-diagonals form three copies of a generation-like sector with a native family symmetry, and where the electroweak su(2) acts.
**T3375.** DVT gauge subalgebra: compute the subalgebra of f₄ (and of e₆) preserving the colour splitting, and compare it with g″ and with su(3)_c ⊕ su(3)_family candidates.
**T3376.** Trinification route (rank-3): construct su(3)³ ⊂ e₆ from the frame E00, E11, E22 natively, and decompose 27 = (3,3̄,1) ⊕ (1,3,3̄) ⊕ (3̄,1,3). Test for any family structure.
**T3377.** Rank-3 route (T3215): prove or refute that the Albert rank 3 yields three independent g″-isomorphic W copies in any native representation (V⁺ ⊗ V⁻, Sym² V⁺, the 56, e₈).
**T3378.** Tensor routes (T3210): h₃(C) ⊗ W, M₃(C) ⊗ bi-Cayley and Albert ⊗ C³. Identify native tensor factors per path (none assumed).
**T3379.** P7 W-valued Kähler–Dirac operator (unblock T3211): implement the CDT-transported KD operator on W-valued Whitney cochains, as an operation.
**T3380.** P7 taste and family route: compute the zero modes of the W-valued KD operator on CDT slices (S³ and T³ topologies) and the taste count in 3D versus 4D. Decide whether a family number 3 arises natively, or a topology input is needed.
**T3381.** P7 dimension route (T3212): the hypothesis test of 3 spatial directions → an S₃/SO(3) family structure on W-valued 1-forms, exact on [3,2].
**T3382.** P8 order-native multiplicity (T3213): exact tests on small posets.
**T3383.** P9 N = 3 CFS minimiser route (T3214): three-frame configurations on OP² and their W-copies with S₃ symmetry.
**T3384.** Family-number integrality (T3216): for every route, the family number as a native invariant. Is 3 forced, or an input?
**T3385.** Mirror and vector-like accounting per route, with native pairing masses where they exist.
**T3386.** Anomalies for every candidate three-family content, including extra states.
**T3387.** Family symmetry and the Yukawa space (T3219) for every surviving route.
**T3388.** Generation-mixing structural check: whether the family symmetry of a surviving route forbids or allows inter-family Yukawas (structural only).
**T3389.** Literature anchors as labels (DVT, Boyle, Furey–Hughes, Manogue–Dray–Wilson, Distler–Garibaldi), each with an exact correspondence to the native routes tested.
**T3390.** Independent Python cross-check: e₈ Jacobi sample, centraliser dimension, (27,3) restriction, triality order and action, DVT decomposition, trinification decomposition and the P7 KD zero-mode counts.
**T3391.** X16 verdicts per path (P1, P7, P8, P9), with scope.
**T3392.** STRUCT S6 evidence per path, plus S11 entries for mirrors and vector-like states.
**T3393.** Typed-graph update: family nodes, the e₈ / triality / DVT / trinification SHARED nodes and MAP requirements.
**T3394.** Falsification watch: any route that yields exactly three chiral, anomaly-free W copies natively must be re-checked one size beyond and independently, before any S6 promotion.
**T3395.** Block D summary: the best family candidate and its exact obstruction.

---

# 6. BLOCK E — TASKS T3396–T3415 — NATIVE LOCAL GAUGE FIELDS (S10)
**T3396.** Regge spin-connection holonomy on CDT: compute the native parallel transport (SO(4) or Spin(4)) around hinges from the edge lengths (the α-dependent Lorentzian/Euclidean data) on [3,2] and [3,3]. Prove that it is non-flat (deficit angles) and gauge-covariant.
**T3397.** Graviweak map test: decide whether a native homomorphism so(4) = su(2)⊕su(2) → so(10) (the so(4) factor of so(6)⊕so(4)) exists from the EJP data, compatible with the chain. If so, the spin-connection holonomy induces a non-flat su(2)_L ⊕ su(2)_R link field. Exact construction or obstruction; CONDITIONAL on the MAP.
**T3398.** Colour and U(1) from geometry: decide whether any native CDT holonomy can supply su(3) or u(1) links. Expected obstruction: the frame group is only so(4). Compute it.
**T3399.** Reduction-residual links (CCDR-native): define the local asynchronous one-dimension reduction on a CDT vertex star; the edges along the reduced direction leave holonomies on the reduced complex (Kaluza–Klein type). Construct this map explicitly and test whether the resulting link variables are independent of vertex data (non-flat).
**T3400.** Gauge algebra of reduction-residual links: compute the structure group of the residual links (u(1) per reduced circle direction? a larger group for a reduced higher-dimensional fibre?). Compare with g″ exactly.
**T3401.** Kaluza–Klein isometry route (symbolic compact candidates, X-hypothesis): for internal candidates with isometry containing g″ (e.g. CP² × S² × S¹, dimension 7), compute the isometry algebra and the fermion chirality obstruction (Witten-type index on the internal space). Record a hypothesis-scoped result.
**T3402.** P9 CFS local unitary freedom: build a finite CFS model whose spin spaces S_x carry the EJP fibre (W ⊕ A0 data), with the CFS gauge freedom (local unitary transformations of S_x). Prove whether the CFS action is invariant under the local group and identify the local gauge algebra.
**T3403.** P9 emergent connection: in the finite CFS model, construct the kernel-induced transport between spin spaces S_x → S_y (from the polar decomposition of the closed-chain operator) and test non-flatness on finite configurations.
**T3404.** P9 gauge algebra reduction: restrict the local unitary group to the stabiliser of the selected flag and identify the local algebra with g″ (via MAP.SHARED→P9).
**T3405.** P8 analogue: kernel or Green-operator induced transport on causal sets with W-fibres. Test non-flatness and covariance on small posets.
**T3406.** P8 covariant finite-difference operator (complete T3266) with independent transport; test pair-morphism or derivation properties.
**T3407.** P7 plaquette action (T3253) for each native non-flat candidate (Regge-induced, reduction-residual): gauge-invariant holonomy action with symbolic coefficients.
**T3408.** P7 link Higgs mechanism (T3252): broken-generator link components absorbed by the vertex selector fields, given a native non-flat link field. Exact count.
**T3409.** Independence test: for every candidate, compute the rank of the map from native data to link holonomies (the number of independent link degrees of freedom), compared with the X17 count.
**T3410.** X17 decision item: if no candidate gives independent g″-valued links natively, state the minimal form of X17 (independent g″-valued links as the gauge principle) for the author decision, with consequences per path.
**T3411.** P1 local gauge fields: relaxed and twisted results from Block F fed into S10 for P1.
**T3412.** Independent Python cross-check: Regge holonomies and deficits, the graviweak map, reduction-residual link rank, CFS local invariance, kernel-induced transport non-flatness and independence ranks.
**T3413.** STRUCT S10 per path: NATIVE / CONDITIONAL_ON[X17 or MAP] / NO_GO.
**T3414.** Typed-graph update for all S10 nodes.
**T3415.** Block E summary: the best native S10 route per path.

---

# 7. BLOCK F — TASKS T3416–T3440 — P1 STRUCTURAL (MANDATORY MINIMUM MARKED ★)
**T3416.** ★ AUDIT E5 — spin-lift cohomology: formalise the per-face spin-lift sign choices as a Z₂ 1-cochain. Prove that the cocycle condition is the w₂-type obstruction, that coboundaries are gauge, and that the inequivalent choices form an H¹(M; Z₂)-torsor. Compute H¹(·; Z₂) for the tested CDT complexes (S³ × I: 0).
**T3417.** ★ T3226 — route (b): construct the irreducible K-spinor face transport on S_K ⊗ H with any cocycle-consistent lift. Compute the commutant on e₊H and the taste multiplicity exactly, then verify independence of the lift choice on two different gauge-equivalent lifts.
**T3418.** T3227 — if one taste: polarisation, KO-6, order zero and first order on the product, marking X5 natively resolved. If two: NO_GO_SCOPED with its class.
**T3419.** ★ T3228 — relaxed first order: count the inner fluctuations ω + JωJ⁻¹ + ω⁽²⁾ on C(V)⊗A_F (local vector components per edge, scalar content per vertex), T = 3, m = 1.
**T3420.** ★ T3229 — twisted spectral triple: an explicit twist ρ compatible with the KD grading, and twisted first order for C(V)⊗A_F.
**T3421.** T3231 — lattice J on a doubled carrier: order zero, J², the JΓ signs and the KO dimension; reconcile with product KO = 2 mod 8.
**T3422.** T3232 — taste–doublet decomposition of Y (16) under M₂(Q(i)), with the H1 ⇔ X5 implication.
**T3423.** T3233 — H1: the doublet multiplicity on e₊H ⊕ Je₊H under the X5 verdict.
**T3424.** T3234 — X7b structural: a native sign or criterion fixing σ ≠ 0 (pre-registered; Block B sign methods).
**T3425.** T3239 — P1 EWSB stabiliser of the D0-vacuum direction in the residual algebra (u(1)_em check).
**T3426.** T3240 — P1 family index: non-abelian commutant flux and the APS index on the CDT slab.
**T3427.** T3241 — domain-wall / taste chirality.
**T3428.** T3242 — P1 exotic inventory (16 Majorana blocks, 2 Y₊-neutral states, extra doublets, taste partners) with fates.
**T3429.** T3243 — P1 product spectral action: gauge-kinetic, Higgs-kinetic and potential operator content, with **signs** from positive moments (links to PR-P1-1).
**T3430.** T3244 — interactions X5–X7a and X6–X7a.
**T3431.** T3245 — λ₁: reconstruct the S66 N = 450 configuration from the S66 generator, or record the provenance gap permanently with a FALSIFIED / BLOCKED decision. No further carry-over.
**T3432.** P1 anomaly traces from the action matrices on the P1 matter carrier under the residual algebra (S5), exactly.
**T3433.** P1 hypercharge lattice (S4): derived or conventional under X7b.
**T3434.** ★ P1 ↔ EJP bridging test: search for a structure-preserving map from P1's internal data (A_F, Y = 16, D0, the Majorana blocks, the residual algebra) into the bi-Cayley W ⊕ A0 with g″. If it exists, prove which P1 structures it preserves (representation, Yukawa, real structure) and record a MAP node. Otherwise prove the obstruction. Either outcome decides whether P1 can serve as the dynamics of the EJP content.
**T3435.** If the bridge exists: transfer only what the MAP proves. Record the P1 STRUCT components that become MAP-supported, and what remains P1-specific.
**T3436.** Independent Python cross-check: spin-lift H¹, route (b) multiplicity on two lifts, relaxed counts, twist checks, J signs, taste–doublet decomposition and the bridge map.
**T3437.** P1 STRUCT row S1–S11 with witnesses.
**T3438.** Update the P1 typed-graph nodes and the decision-packet entries for X5, X6, X7a, X7b, H1, X16.P1, X17, X18.P1 and X19.
**T3439.** Report the P1 stack-cache usage per task, so that no P1 task is deferred for budget reasons without a timing record.
**T3440.** Block F summary: whether P1 moved structurally, the bridge verdict and the exact P1 bottleneck.

---

# 8. BLOCK G — TASKS T3441–T3455 — P7, P8, P9 PATH INTEGRATION
**T3441.** P9 frame + unit → selected flag (T3278): construct the E22 / tripotent / subtriple flag from a CFS minimiser frame plus the unit, or identify the missing native datum.
**T3442.** P9 CFS minimisers N = 5, 6 (T3282): exact values and orbit types (one size beyond).
**T3443.** P9 STRUCT row with Block B–E inputs.
**T3444.** P7 κ as time reversal (T3257): chirality of W relative to the time-oriented structure, including κ.
**T3445.** P7 asynchronous reduction compatibility (T3258): local saturation-triggered selection commutes with the chain reduction and the S10 link reduction.
**T3446.** P7 exotics (T3261) with fates.
**T3447.** P7 matter, Higgs and link fields assembled on [3,2] and [3,3]: the full structural field content per vertex and edge, through MAPs.
**T3448.** P7 STRUCT row.
**T3449.** P8 sprinkling stability (T3270): orbit type and covariance on 2D sprinklings, N ≤ 200, ≥ 20 seeds (NUMERICAL plus exact per instance). Run only if the budget allows; otherwise record exact timing.
**T3450.** P8 exotics (T3272) with fates.
**T3451.** P8 STRUCT row.
**T3452.** Cross-path comparison: P7, P8 and P9 STRUCT rows side by side. Every difference is traced to path-specific nodes.
**T3453.** Independent Python cross-check for Block G computations.
**T3454.** Typed-graph update for P7, P8 and P9.
**T3455.** Block G summary.

---

# 9. BLOCK H — TASKS T3456–T3470 — STRUCT AND N-GATES, RECORDS, VERIFICATION, COMMIT
**T3456.** Evaluate STRUCT (unchanged definition) for all nine paths in the author state and the all-extensions counterfactual. Also evaluate the gate-definition author scenarios (S9a/S9b; S11 variants) as clearly labelled scenarios, never as the result.
**T3457.** Evaluate the 54 N-gates unchanged in method.
**T3458.** Minimum STRUCT repair sets per path after Session 72.
**T3459.** Regenerate the typed graph from Java (`docs/audit/TASK3301_PLUS_TYPED_GRAPH.json` + schema + `.md`), the nine PATH_STATUS files and the proof dependencies. Confirm the Python cross-check is identical.
**T3460.** Finalise register v7 and Decision Packet v5 (X17, X18, X19, the gate-definition items), with adoption states unchanged.
**T3461.** Write `docs/audit/TASK3301_PLUS_STRUCTURAL_SM_REPORT.md` (main deliverable): the STRUCT table per path, the sign verdicts with pre-registration hashes, the triplet fate, the S10 routes, the family routes and the P1 bridge.
**T3462.** Write `docs/audit/TASK3301_PLUS_MATHEMATICAL_RESULTS.md`, `…_GAP_REGISTER.md`, `…_SCENARIO_MATRIX.json` and `…_PREREGISTRATION_LEDGER.json`.
**T3463.** Write `TASK3301_PLUS_TASK_RECORDS.json` (T3301–T3470 exactly once, closed enum, path, STRUCT tags, pre-registration hash where applicable), `…_BLOCKER_REGISTER.json` and `…_FALSIFICATIONS.json`.
**T3464.** One incremental offline compile. No source edits after it.
**T3465.** One focused Maven run (`Session72CriticalDerivationTest` + `Session71CriticalDerivationTest` + catalogue; Albert exhaustive excluded), under 10 minutes.
**T3466.** One run of `tools/session72/verify_session72.py`: pax, evidence presence, comparator isolation, pre-registration hashes, all Block B–G cross-checks and STRUCT recomputation.
**T3467.** Registration, catalogue and coverage checks. Write `…_VERIFICATION_SUMMARY.json` and `…_SOURCE_MANIFEST.json` (CI_NOT_RUN — Co-Scientist cannot launch CI in this session.).
**T3468.** Edit in place the master checkpoint, README, SM progress/status and catalogue. **Verify that `docs/audit/evidence/session71/` and `session72/` are committed** and that `pax_global_header` is untracked.
**T3469.** Write `SESSION72_REPORT_T3301_PLUS.md` and `SESSION72_HANDOFF.md`: the STRUCT table first, then the sign verdicts, the triplet fate, S10, families and P1, with the highest-impact bottleneck per path.
**T3470.** `git diff --check`. Commit with the range, the compile / focused / verifier results and the operation count. Next pointer T3471, with the exact next task.

---

---

# 10. IMPLEMENTATION RULES FOR ALL 170 TASKS

## 10.1 Deliver actual mathematics

For every task, aim for one of:
- a proof;
- an exact certificate;
- an independent verification;
- a counterexample;
- a proven underdetermination (with witnesses and the exact boundary);
- a scoped no-go;
- a precise conditional statement.

**Extend every finite test one size beyond the last positive case.** Orbit and selection statements need exact decompositions.

## 10.2 Structural discipline

- Every record carries its path and the STRUCT components it affects.
- SHARED results enter paths only via MAP nodes.
- The comparator is read only by `Session71StructGate`.
- **Every selection-type result cites a pre-registration hash (§0.8).** A result without a hash is a defect.
- Signs may be native; magnitudes never enter STRUCT (§0.9).
- MICHEL_CRITICAL, ORBIT_INVARIANT and NATIVELY_SELECTED are kept separate.
- The STRUCT gate definition is unchanged. Gate-definition alternatives are evaluated only as labelled author scenarios.

## 10.3 Mandatory directions

Each of the following must yield an implementation, exact result, counterexample or explicit blocker:
- **Block A:** the evidence restore, the P1 stack run with all 7 entries plus the new ones, and the pre-registration protocol;
- **Block B:** the invariant basis and orbit-type phase diagrams; the pre-registered signs from the P9 CFS, P7 CDT, P8 BD, P1 spectral and EJP spectral actions; the verdicts for X14, X10.* and S9;
- **Block C:** the Dimopoulos–Wilczek-type triplet mass from native B−L / Peirce operators; the Yukawa Clebsch–Gordan decomposition; the flag stabiliser at group level;
- **Block D:** the e₈ construction with a computed Distler–Garibaldi test; triality; DVT; trinification; the P7 W-valued Kähler–Dirac operator;
- **Block E:** Regge holonomy plus the graviweak map; reduction-residual links; CFS local unitary freedom; the X17 decision item;
- **Block F:** the ★ minimum (spin-lift H¹, route (b), relaxed and twisted first order, the P1 ↔ EJP bridge).

## 10.4 Verification

- `Session72CriticalDerivationTest` exercises every new operation through registered typed flows and finishes in under 3 minutes.
- `tools/session72/verify_session72.py` is independent of the Java outputs. It checks:
  - pax;
  - evidence presence (FAIL, not crash);
  - comparator isolation;
  - pre-registration hashes;
  - the Block B invariant values, phase boundaries and induced signs;
  - the DW eigenvalues;
  - the e₈ Jacobi sample and the centraliser;
  - triality;
  - the Regge holonomy;
  - the CFS local invariance;
  - the spin-lift H¹;
  - the route (b) multiplicity on two lifts;
  - the bridge map;
  - STRUCT recomputation from the graph JSON.
- Fix the source, not the expectation.

## 10.5 Task records

Every task T3301–T3470 appears exactly once. Each record carries:
- ID, title, path and STRUCT components;
- the closed-enum label, NO_GO sub-label and scope, and `CONDITIONAL_ON[...]`;
- the pre-registration hash (for selection results);
- the exact statement, assumptions and domain;
- the source operation, typed flow and test evidence;
- the independent check;
- the graph nodes affected;
- the provenance of every coefficient and sign (native / orbit / adopted / free);
- the limitation and next dependency.

A task that was not attempted states why it ranked lower. A P1 task needs a timing record if budget is the reason.

## 10.6 Final deliverables

Commit at least:
- `SESSION72_REPORT_T3301_PLUS.md` and `SESSION72_HANDOFF.md`;
- `TASK3301_PLUS_TASK_RECORDS.json`, `TASK3301_PLUS_BLOCKER_REGISTER.json` and `TASK3301_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK3301_PLUS_STRUCTURAL_SM_REPORT.md` (**main deliverable**);
- `docs/audit/TASK3301_PLUS_PREREGISTRATION_LEDGER.json` plus `docs/audit/evidence/session72/preregistration/*.md`;
- `docs/audit/TASK3301_PLUS_{BASELINE,TYPED_GRAPH(+schema,.md),EXTENSION_REGISTER,AUTHOR_DECISION_PACKET,MATHEMATICAL_RESULTS,GAP_REGISTER,SCENARIO_MATRIX,PROOF_DEPENDENCIES,VERIFICATION_SUMMARY,SOURCE_MANIFEST}`;
- **`docs/audit/evidence/session71/` (restored) and `docs/audit/evidence/session72/`**, including the P1 stack cache with its SHA-256 manifest;
- the nine `PATH_STATUS.md` files;
- the `Session72*` sources, the `*-72` operations, `Session72CriticalDerivationTest.java`, `tools/session72/*` and `tools/hooks/pre-commit`;
- the master checkpoint, README, SM progress/status and catalogue, edited in place.

`pax_global_header` must be untracked. The upload must include every evidence directory.

## 10.7 Completion criteria

Session 72 succeeds scientifically if it delivers as many of the following as the mathematics permits:

1. Pre-registered, native-sign verdicts for X14, X10.P7/P8/P9 and S9 vacuum existence, from at least the P9 CFS, P7 CDT and EJP spectral actions, with exact boundaries where a sign is not native.
2. A decided triplet fate: a native Dimopoulos–Wilczek-type mass, or an exact obstruction.
3. A decided S10 status per path: a native non-flat link route, or a minimal X17 decision item.
4. The e₈ family route decided with a computed chirality test, plus at least one of the triality / DVT / trinification routes decided.
5. The P1 ★ minimum executed: spin-lift H¹, the route (b) taste count, relaxed and twisted first order, and the P1 ↔ EJP bridge verdict.
6. Updated STRUCT rows for P1, P7, P8 and P9, with the minimum repair sets.

**STRUCTURAL_SM_DERIVED(Pk) is claimed only when S1–S11 are all NATIVE or ORBIT_INVARIANT for that path, with every selection pre-registered and no unexplained exotics. The physical SM stays NOT_DERIVED until the N-gates pass.**

The report names the highest-impact structural bottleneck per active path and the exact next task, T3471.
