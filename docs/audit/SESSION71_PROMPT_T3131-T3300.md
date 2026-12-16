# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 71 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9

**Structural-SM Gate S1–S11; Selection-Free Symmetry-Breaking Chain; One Higgs Doublet; Three Families; Local Gauge Fields; P1 Structural Obstacles**

Repository: https://github.com/rakovpublic/algebraphysicsflows  
Branch: `ccdr-derivation-audit`  
Previous session: Session 70 (T2961–T3130), commit `b91db42` (parent `ad2461c`)  
Previous task pointer: T3131  
Session 71 task allocation: T3131–T3300, exactly 170 tasks  
Paths in scope: P1 (CDT–DA/O), P7 (CDT–EJP), P8 (CST–EJP), P9 (CFS–EJP). P2–P6 are frozen.

---

## 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and mathematical-derivation session, not a planning session.

Investigate the branch first and reconcile Session 70 with the external audit (§1.2). Execute the 170 tasks in the priority order of §0.11. Give every unresolved task an exact status and reason. A task that is not attempted must say why it ranked below the tasks that were done.

Block C of Session 70 was skipped two sessions running. Session 71 must remove the cause in Block A (T3141–T3142) before any P1 Dirac-stack task is deferred.

### 0.1 Scientific status

The Standard Model remains `NOT_DERIVED`, with 0/54 N-gates passed, unless actual Level-A/Level-B gate evidence changes. A structural SM result (§0.8) is a separate tier. It never promotes N1–N6 automatically.

A result does not become a derivation merely because:

- a Lie algebra, representation or charge table matches the SM;
- a known structure embeds after a choice;
- an extension makes the result go through;
- a selection is made because it yields the SM;
- a stationary orbit exists without a native mechanism selecting it over competing orbits.

Jordan rank is not spatial dimension (§0.6).

Task-record labels form a closed enum:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

`NO_GO` always carries a sub-label (`UNDERDETERMINED` or `NO_GO_SCOPED`) and a scope. `CONDITIONAL` always carries `CONDITIONAL_ON[...]` with adoption states and scenario. `UNKNOWN` is not allowed.

### 0.2 Framework architecture

The pipeline remains **Algebra → concrete builder / registered operations → MathTool → typed flow**. Extend the existing code:

- `ExceptionalJordanPairAlgebra`;
- `mathematics/jordan/*`, including `Session70ExceptionalAlgebra` and `Session70CausalEJP`;
- `CCDRFinitePathAlgebra` with its Session 68–70 operations;
- `DAOModuleFlow`.

Audit D10: the nine-path typed graph is currently a Python generator. Session 71 implements the graph extension and the structural gate as registered Java operations (extend `Session68TypedGraph` or its successor). The Python script then serves as an independent cross-check, not as the source of truth.

No parallel engine, second Jordan engine, wrapper framework or detached pipeline is allowed.

Every new result needs:

- a source operation;
- a registered operation (`CCDRFinitePath.*-71` or `ExceptionalJordanPair(Q(i)).ejp-*-71`);
- a typed flow;
- a focused test;
- a task record;
- an independent Python check (or an exact reason why none is possible).

No hardcoded SM data. SM representation content may appear only in the single comparator file `docs/audit/TASK3131_PLUS_SM_COMPARATOR.json`, whose provenance is the standard definitions. It is read only by gate evaluation, never by a computation, selector, minimiser, orbit finder or symmetry-breaking mechanism. Any code path from the comparator into a computation is a defect.

### 0.3 Path independence

| Path | Name | Session 71 |
|---|---|---|
| P1 | CDT–DA/O | active (structural obstacles) |
| P2–P6 | — | frozen (statuses carried) |
| P7 | CDT–EJP | active |
| P8 | CST–EJP | active |
| P9 | CFS–EJP | active |

Results in the shared Jordan-pair algebra (`SHARED`) are path-neutral. They enter a path only through that path's carrier and a proved map.

P1 ↔ P7 interact only through `MAP.CDT_dynamics→P7`.

P1's internal content (`A_F`, `D0`, `Y`, Majorana blocks) and the EJP content (`W`, `A0`) are never identified without a proved map. Their agreement is a coincidence node with no evidential weight.

### 0.4 CCDR hard core

The hard core is local asynchronous dimensional reduction, one dimension at a time, with \(\chi_D^{sat}\to1\). Time crystals, oscillating crystallisation and global simultaneous collapse are excluded. No extension may modify the hard core.

### 0.5 Geometric hypotheses

Hypersphere, compactification and the parent dimension are hypotheses or symbolic. 3→2 is a conjectural target. A 2D horizon cross-section does not imply a 2D bulk.

### 0.6 SpatialDimensionBridge contract (binding)

A 3→2 claim needs all three of:

1. an independent spatial carrier;
2. a proved structure-preserving map to the Jordan data;
3. naturality under the path's dynamics and refinement.

Otherwise the bridge is `NO_GO[UNDERDETERMINED]`. Jordan rank 3→2 remains an algebraic statement only.

### 0.7 Extension register (v6)

Author state, unchanged:

- X1a `PROVISIONAL`, X3 `PROVISIONAL` (α > 7/12), X4 `ADOPTED`;
- X1b, X2 (scenario matrix `{M0, M1, G1}`), X5–X9, H1, H2, Y1, X10.P7/P8/P9, X12.P7/P8/P9 and X13: `NONE`;
- X11: `NATIVE_RESOLUTION` (Session 70, T3044). This is a **resolution field**, not an `adoption_state` value. Its `adoption_state` remains `NONE` unless the author explicitly changes it. `adoption_state` is restricted to `{NONE, PROVISIONAL, ADOPTED}`.

New candidate extensions from this session (adoption state `NONE`; attack them natively first):

| ID | Candidate | Paths |
|---|---|---|
| X14 | U(5) → SM selection (choice of the 6-dimensional colinear subtriple, i.e. the 3+2 split, including the determinant-phase condition) | SHARED → P7–P9 |
| X15 | Real structure on the Peirce-0 Higgs sector | SHARED → P7–P9 |
| X16 | Family mechanism (whatever construction yields three generations) | per path |

Binding rules:

- `ADOPTED` and `PROVISIONAL` mean `CONDITIONAL`, never `DERIVED`.
- The session never changes adoption states.
- Derive, don't select: no tripotent, subtriple, real structure, flux, sign or normalisation may be chosen because it gives the SM.
- Record coefficient and selection provenance as `native`, `orbit`, `adopted` or `free`.
- `NATIVE_RESOLUTION` is evidence metadata and must not be inserted into `adoption_state`.

### 0.8 Structural-SM gate (new, binding)

Add a third gate tier, `STRUCT`, next to Level A and Level B. Implement it as a typed-graph query per path (P1, P7, P8, P9; frozen paths evaluated from carried nodes). It has eleven components:

| Component | Requirement (comparator-checked, derived natively) |
|---|---|
| S1 | Gauge algebra \(\mathfrak{su}(3)\oplus\mathfrak{su}(2)\oplus\mathfrak u(1)\) as an algebra produced by the path. |
| S2 | Global form \((SU(3)\times SU(2)\times U(1))/\mathbb Z_6\), acting faithfully on the full matter carrier. Compute the kernel from the actual representations; do not infer it from a Lie-algebra match. |
| S3 | Chiral fermion representation of one generation (\(\nu^c\) allowed and typed), as a complex representation. |
| S4 | Hypercharge normalisation from a primitive weight/charge lattice, not a convention. |
| S5 | Perturbative gauge, mixed-gravitational and Witten anomalies cancel on the actual chiral matter carrier. |
| S6 | Exactly three generations, with a family multiplicity space commuting with the gauge action. |
| S7 | Exactly one complex Higgs doublet \((1,2)_{1/2}\); every additional scalar is typed and its fate stated. A real-structure choice cannot be silently inserted. |
| S8 | Yukawa structure: classify all gauge-invariant couplings, including \(QHu^c\), \(Q\widetilde H d^c\), \(L\widetilde H e^c\), \(LH\nu^c\), and every triplet coupling. Distinguish gauge-allowed terms from terms forbidden by an independently derived native symmetry. |
| S9 | EWSB pattern: for a derived nonzero Higgs vacuum, the full stabiliser is \(\mathfrak{su}(3)_c\oplus\mathfrak u(1)_{em}\); its electroweak part is \(\mathfrak u(1)_{em}\) generated by \(Q=T_3+Y\). Derive the vacuum selection separately; calculating the stabiliser of an assumed vev does not prove that the vev is selected. |
| S10 | Local gauge fields of \(\mathfrak g_{SM}\) on the path's carrier, arising from the path's structure, not imposed as independent link variables or global symmetries. |
| S11 | Exotic accounting: every non-SM state or generator is listed with its fate (broken, massive by a native mechanism, or unexplained). All additional gauge-allowed interactions involving exotics are included. |

Component statuses. Each component gets one of:

`NATIVE`; `ORBIT_INVARIANT`; `CONDITIONAL_ON[...]`; `NO_GO[...]`; `OPEN`.

For `NO_GO`, retain the closed task-record convention: the graph component may display `NO_GO[NO_GO_SCOPED]` or `NO_GO[UNDERDETERMINED]`, with the scope and witnesses in its evidence.

Gate outcomes:

- `STRUCTURAL_SM_DERIVED(Pk)` only when all S1–S11 are `NATIVE` or `ORBIT_INVARIANT`, S9 includes the full colour-preserving stabiliser, S8 has a complete allowed/forbidden-coupling inventory, S10 is path-native, and S11 has no unexplained entries.
- `STRUCTURAL_SM_CONDITIONAL(Pk)` when the only defects are conditional with explicitly typed extensions.
- Otherwise list every blocking component and its exact blocker.

A structural gate outcome does not imply physical `SM_DERIVED` or N-gate passage.

### 0.9 Orbit invariance, stationarity and selection-free symmetry breaking (binding)

Do not conflate three logically different conclusions:

1. **`MICHEL_CRITICAL` (stationarity certificate only).** A compact-group orbit is critical for every invariant smooth function when it is isolated in its isotropy stratum (or when the applicable Michel criterion is independently proved). This establishes stationarity, not that the orbit is a minimum, stable vacuum, unique orbit, or selected by the model. It does not by itself satisfy the selection requirement.
2. **`ORBIT_INVARIANT` (structural equivalence on one orbit).** This status is allowed only when all three conditions hold:
   - the candidate set is proved, by exact orbit decomposition rather than sampling, to be a single orbit of a specified native symmetry group G;
   - every structural invariant used by S1–S11 (stabiliser algebra and global group, sector table, charges, anomaly traces, Yukawa space, scalar content and exotic inventory) is G-equivariant, hence constant up to isomorphism over that orbit;
   - the orbit type is independently established as the relevant candidate stratum. This condition alone still does not assert that the model dynamically chooses it over competing orbit types.
3. **`NATIVELY_SELECTED` (selection certificate).** To claim selection-free symmetry breaking, prove that a native path/algebraic mechanism chooses this orbit type over all competing types without reference to the SM. Acceptable evidence may include a native action with a rigorously established global minimum and a comparison against every competing orbit type; a constraint/rank/Peirce theorem that uniquely forces the orbit type; or another exact native variational/dynamical theorem. A Michel critical orbit can support the proof but cannot replace the global comparison or uniqueness/selection argument.

If a candidate orbit is structurally orbit-invariant but multiple inequivalent orbit types remain possible, record `ORBIT_INVARIANT` for the within-orbit equivalence and `NO_GO[UNDERDETERMINED]` for selection between orbit types. If the minimiser set contains several orbits (e.g. constant versus domain configurations), selection between them must itself be native or remains underdetermined. An `ORBIT_INVARIANT` label cannot be used to hide a multi-orbit ambiguity.

If a native criterion selects a unique orbit type, still prove equivariance of the structural data. A selection justified by “it yields the SM” is a defect and must be recorded as circular selection.

### 0.10 Resource-limited verification

Execution budget:

- one incremental offline compile: `mvn -o -q -f groupimp/pom.xml -DskipTests test-compile`;
- one focused Maven invocation, `Session71CriticalDerivationTest` plus the touched Jordan classes, under 10 minutes;
- one separately budgeted P1 Dirac-stack tool run (Block A, T3142), up to 30 minutes, launched as a standalone tool with cached artefacts and not inside surefire;
- one independent verifier, `tools/session71/verify_session71.py`;
- catalogue, coverage and `git diff --check`.

**T3133 must not launch a second compile, focused Maven run or independent verifier.** It records the external audit's existing Session 70 reproduction (compile EXIT 0; `verify_session70.py --quick` 22/23, only check 0 fails because `pax_global_header` is tracked) and inspects the committed Session 70 logs/evidence. Session 71's single incremental compile, single focused invocation and single independent verifier occur in §0.10 / Block I. The one verifier must check the baseline and the fixed pax condition, as well as all Session 71 items. The one focused invocation must include the touched Session 69/70 Jordan regression tests and catalogue-registration test where feasible. Do not rerun the entire Session 70 test suite separately.

Full suites: `NOT_RUN_RESOURCE_LIMIT`. CI: `CI_NOT_RUN — Co-Scientist cannot launch CI in this session`. Never fabricate results. Log every attempt, including failures, and do not hide a failed first attempt.

### 0.11 Priority order

1. Block A, including the T3141–T3142 stack fix.
2. Block B (selection chain) and Block C (Higgs sector).
3. Block D (families) and Block E (P1 structural).
4. Blocks F, G and H (P7, P8 and P9 structural realisation).
5. Block I (structural gates, records, verification, commit). This must be done in every case.

---

## 1. BASELINE — RECONCILE BEFORE WORK

### 1.1 Session 70 (b91db42)

Records and verification:

- 170 records: `PROVEN_COMPUTER_ASSISTED` 46; `PROVEN_AND_IMPLEMENTED` 31; `PARTIALLY_PROVEN` 12; `CONDITIONAL` 4; `NUMERICAL` 4; `FALSIFIED` 1; `NO_GO` 16; `OPEN` 56.
- By path: P1 67 (47 OPEN), SHARED 28, P7 20, P8 15, P9 15, ALL 25.
- Compile exit 0; focused Maven 33/33 (5:30); `verify_session70.py` 23/23; catalogue 4131/144.
- Typed graph 322 nodes / 417 edges; gates 0/54.

P1:

- Coupling dictionary: \(W=(zu)^{-20}Q(I+u^{-3}A)Q\), with \(x=e^{\kappa_0/2-6\kappa_4}\), \(u=e^{-\kappa_4}\), Jacobian 1/2.
- M-2 is compatible at finite m ≤ 5; m = 6, 7 are `NUMERICAL` (u* = 1.966898, 2.214534).
- F70-1: the S68 restatement of T2649 is falsified.
- \(\mu\in[10000/5189,256/27]\).
- Neither parity nor Δ can remove the negative mode (`NO_GO_SCOPED`).
- Product KO = 2 mod 8 (`PARTIALLY_PROVEN`).
- Uniform commutant flux is anomalous for every λ ≠ 0 (`NO_GO_SCOPED`).
- T3001–T3025 not executed (the S63 stack exceeds the test budget).

SHARED:

- \(K_0=(\operatorname{Spin}(10)\times U(1))/\mathbb Z_4\), Cartan D5, centre Z4 (T3041–T3043).
- Native Z6 from the weight lattice (X11 resolved).
- The 6-dimensional colinear subtriple is \(M_{3,2}(\mathbb C)\) (by classification).
- \(27=16_1+10_{-2}+1_4\).
- Peirce-0 of E22 = H + H̃ + T + T̄.
- κ commutes only with a 9-dimensional subalgebra of g″ and with so(9) ⊂ k, so the real doublet count is `UNDERDETERMINED` (T3048).
- \(\operatorname{Hom}_{g''}(A_0,A_0)=4\) and \(\operatorname{Hom}_{L}(A_0,A_0)=1\), so doublet–triplet splitting is OPEN (T3049).
- W is chiral (Hom_g″(W,W*) = 1) and anomaly-free.
- Invariant trilinears W×W×A0: 9 under g″, 1 under so(10), 0 under k.
- Families `NO_GO_SCOPED` (span 24, overlaps 8).
- The Freudenthal 56 (T3054) is OPEN.

P7:

- Structure-group link transport is exact on [3,2]; holonomy is covariant; κ = time reversal; transported refinement has 0 defects; the asynchronous rule is order-independent.
- Selector minimisers: 3 at β = −1 (constant), 108 at β = +1 of 729; S3-invariant.

P8:

- Per-link transport is exact; summed operators at ≥ 2 past links fail.
- Interval restriction is a morphism; averaging and the Green operator are not.
- The BD selector is degenerate (6/12/27).

P9:

- \(U_e f=\tau e\); the CFS Lagrangian \(\tau^2/2\) is F4-invariant; the EL residual is 0.
- Minimiser frames at N = 3, 4 attain the bound.
- Frames are F4-conjugate; the unit is not fixed (G2 transitive on S6).

Treat all these as Session 70 reported results requiring source/evidence inspection. Do not silently upgrade any `PARTIAL`, `NUMERICAL`, `OPEN` or scoped no-go item.

### 1.2 External audit of Session 70 (binding inputs)

Reproduction: compile EXIT 0 (19.6 s); `verify_session70.py --quick` 22/23. The only failure is check 0, because `pax_global_header` is tracked.

- **D1:** `pax_global_header` is tracked at b91db42 (10th recurrence). The upload re-adds it, so check 0 fails on the pushed tip. Untrack it again, keep check 0, and state in the handoff that the upload must delete the file before `git add -A`.
- **D2:** Block C has been skipped two sessions running because of the test budget. It is fixed by T3141–T3142.
- **D3:** C4 is resolved; M-2 is finite-compatible.
- **D4:** the shared structural core stands as Session 70 evidence: global form, Z6, chirality, anomalies, Peirce-0 Higgs quantum numbers and the unique so(10) Yukawa. Re-verify only what Session 71 uses; do not treat this summary as a proof for a new path.
- **D5:** “X10 UNDERDETERMINED” is mis-framed if the candidate degeneracy is a symmetry orbit. Apply §0.9: decompose into orbits, distinguish within-orbit structural invariance from actual native selection. The P7 β=+1 set of 108 must be decomposed into orbits.
- **D6:** the proposed selection chain has three steps: E22 → so(10)⊕u(1) (46); minimal bi-Cayley tripotent → g′ = u(5) (25); colinear subtriple \(M_{3,2}(\mathbb C)\) → g″ = s(u(3)⊕u(2)) (12). Only the frame step was attacked. The g′ → g″ step (X14) has no native mechanism yet. Test Michel criticality, but do not mistake stationarity for selection. Also test the determinant-phase condition that reduces u(3)⊕u(2) to s(u(3)⊕u(2)).
- **D7:** X13 (the unit eₖ) is the colour-selection candidate, since G2/SU(3) = S6. Reframe it as an orbit choice and apply all conditions in §0.9; transitivity alone does not prove that the full P9 dynamics selects the corresponding orbit or flag.
- **D8:** the real form decides S7. A compact so(10)-compatible real structure on A0 could give a real (2,2) sector, corresponding to one complex doublet plus one complex triplet. The open question is whether such a structure is native, e.g. from the hermitian-triple involution V⁺→V⁻. Do not infer a compact real form from the Session 69 Cartan-decomposition pairs (52,26) and (79,54); these are dimension pairs for noncompact real forms and must be labelled correctly.
- **D9:** families. Untested candidates are e8 ⊃ e6⊕su(3) with (27,3), via the Freudenthal 56 and its 5-grading; Spin(8) triality; and P7 slice-topology zero modes. Any e8 route must test the hypotheses and scope of the Distler–Garibaldi obstruction and separately calculate mirror content.
- **D10:** the typed graph is a Python generator, not a Java operation.
- **D11:** doublets can be distinguished natively as the colour-singlet part \(h_2(\mathbb C)\otimes\mathbb C\) of \(h_2(\mathbb O_\mathbb C)\), relative to SU(3) fixing the unit. Verify the embedding and identify the object type (subalgebra, Peirce space or subtriple); do not infer the real doublet count or doublet–triplet splitting from the complex dimension alone.

### 1.3 Files to re-read

- `SESSION70_REPORT_T2961_PLUS.md`, `SESSION70_HANDOFF.md`, `TASK2961_PLUS_TASK_RECORDS.json`.
- `docs/audit/TASK2961_PLUS_*` (typed graph, register v5, gap register, scenario matrix).
- `docs/audit/evidence/session70/albert_sector_table.json`.
- `Session70ExceptionalAlgebra.java`, `Session70CausalEJP.java`, `Session70Derivation.java`, `CCDRFinitePathSession70Operations.java`.
- `tools/session70/*`.
- Session 63 spinor-transport sources and their tests.
- Session 67/68 P1 product-triple derivations (`Session68Derivation*.java`).
- Baez–Bokor–Boyle, arXiv:2607.10833, for definitions only.
- External audit `Session70_audit.md` if present in the checkout or delivery materials. If it is absent, record that fact and use the audit findings reproduced in §1.2 as supplied inputs; do not claim to have read a missing file.

### 1.4 Block map (170 tasks)

| Block | Tasks | Count | Content |
|---|---:|---:|---|
| A | T3131–T3145 | 15 | Preflight, STRUCT gate, SM comparator, P1 stack fix, exact u*(6), u*(7) (ALL) |
| B | T3146–T3175 | 30 | Selection-free chain E6 → SO(10)×U(1) → U(5) → SM; orbit invariance; Michel critical orbits and actual selection (SHARED) |
| C | T3176–T3200 | 25 | Higgs: real form / one doublet, doublet–triplet, Yukawa monomials, EWSB, Goldstones (SHARED) |
| D | T3201–T3225 | 25 | Three generations: Freudenthal 56 → e8 ⊃ e6⊕su(3), triality, tensor, path routes (SHARED + paths) |
| E | T3226–T3250 | 25 | P1 structural: X5 route (b), relaxed/twisted first order, J, H1, X7b, S1–S11 row |
| F | T3251–T3265 | 15 | P7 structural: reduced g″ links (S10), Goldstones, matter/Higgs sections, κ-chirality |
| G | T3266–T3275 | 10 | P8 structural: multi-link repair, reduced links, selector orbits |
| H | T3276–T3285 | 10 | P9 structural: X13 = colour selection (G2/SU(3)), CFS frames → chain, residual symmetry |
| I | T3286–T3300 | 15 | STRUCT + 54 N-gates, records, verification, commit |

---

## 2. BLOCK A — TASKS T3131–T3145 — PREFLIGHT, STRUCTURAL GATE, COMPARATOR, P1 STACK FIX

**T3131.** Inspect the live repository: branch, HEAD (expected b91db42, parent ad2461c), cleanliness, author and committer metadata, tree and current task pointer. Record the true values, including the placeholder author metadata on b91db42 if still present. Confirm that the next pointer is T3131 and that T3131–T3300 are unused.

**T3132.** AUDIT D1 — untrack `pax_global_header` with `git rm --cached -- pax_global_header` (and remove the working copy where appropriate); keep the `.gitignore` entry and verifier check 0. Write the upload instruction into README and handoff: delete the file before `git add -A`; never use `git add -f`; inspect the index before committing. Verify the committed tree using `git ls-tree`, verify a fresh clone or equivalent clean checkout, and inspect the actual `git archive` packaging path. A local untracked state is insufficient.

**T3133.** Reconcile the Session 70 baseline using existing evidence only: inspect its report, handoff, verifier source/output, focused-test log, compile log and commit tree. Record the external audit reproduction exactly: compile EXIT 0 (19.6 s), `verify_session70.py --quick` 22/23 with only check 0 failing because `pax_global_header` is tracked. Inspect the Session 70 focused-test evidence (reported 33/33 in 5:30). Do not rerun a compile, focused Maven test or verifier here; the single Session 71 executions are reserved by §0.10 and Block I. If a required log is absent, record it as unavailable rather than inventing it.

**T3134.** Write `docs/audit/TASK3131_PLUS_SM_COMPARATOR.json`: one generation with left-handed Weyl fields and exact standard charges:

- \(Q=(3,2)_{1/6}\);
- \(u^c=(\bar3,1)_{-2/3}\);
- \(d^c=(\bar3,1)_{1/3}\);
- \(L=(1,2)_{-1/2}\);
- \(e^c=(1,1)_{1}\);
- \(\nu^c=(1,1)_0\).

Also record one complex Higgs doublet \(H=(1,2)_{1/2}\), its conjugate representation, the gauge algebra, the global-form comparator \((SU(3)\times SU(2)\times U(1))/\mathbb Z_6\), three generations, and the allowed Yukawa monomials. State the charge convention and the left-handed Weyl convention. The comparator is a reference definition only. Add a static check that no computation, selector, minimiser, orbit classifier or derivation operation imports or reads it; only the STRUCT gate evaluator may read it.

**T3135.** Implement the STRUCT gate (§0.8, S1–S11) as a registered Java typed-graph operation with statuses `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO[...]`, `OPEN`. Its evaluator must distinguish `MICHEL_CRITICAL`, within-orbit invariance and actual native orbit selection (§0.9). Evaluate all nine paths from current nodes as the Session 71 starting row. Frozen P2–P6 are carried without upgrading their statuses.

**T3136.** AUDIT D10 — move the nine-path typed-graph extension from `write_session70.py` into the Java typed-graph operation. Keep Python as an independent cross-check. Verify exact equality of node and edge sets, identifiers, path ownership, dependency edges, adoption/scenario tags and propagated statuses. Java is source of truth; Python must independently reconstruct the result and fail on any mismatch.

**T3137.** Implement the §0.9 orbit checker as a registered operation. Input: a finite carrier/minimiser set, an explicit generating set of a native group action, exact action matrices/permutations and a list of structural invariants. Output: exact orbit decomposition, stabiliser/isotropy data where feasible, an equivariance certificate for each invariant, `MICHEL_CRITICAL` evidence where the theorem's hypotheses are met, and a separate verdict for `ORBIT_INVARIANT`, `MULTI_ORBIT`, `NATIVELY_SELECTED` or `FAIL`. The checker must never infer global minimisation or native selection from Michel stationarity. Use exact arithmetic; sampling is not an orbit proof.

**T3138.** Extension register v6: add X14 (U(5)→SM selection, including the possible determinant-phase/volume-form condition), X15 (Peirce-0 real structure) and X16.P1/P7/P8/P9 (family mechanism), each with `adoption_state: NONE`. Record X11 as `resolution: NATIVE_RESOLUTION`, not as an adoption state. Reframe X13 per audit D7 as a candidate `ORBIT_INVARIANT` mechanism to be proved in Block H; keep its adoption state `NONE`.

**T3139.** Re-express every Session 70 SHARED result as STRUCT component evidence: S1 (g″), S2 (Z6 on W), S3 (chirality), S4 (weight lattice), S5 (anomaly traces), S7 (Peirce-0), S8 (Yukawa spaces), and S6 (the scoped family obstruction). Each item carries an explicit `selection_chain` dependency until Block B. Scope S6 carefully: Session 70's no-go applies to the tested Peirce-frame construction, not to every possible family mechanism. Do not carry an old no-go into a broader claim.

**T3140.** Write the Session 71 starting STRUCT table per active path (P1, P7, P8, P9), with every component's status, witness, evidence source and blocking node. Also show P2–P6 carried statuses separately. This is the baseline against which the session is judged.

**T3141.** AUDIT D2 (part 1) — profile the S63 Q(√5, √13) spinor-transport stack and the S67/S68 product-triple fluctuation stack on T = 3, m = 1: memory, time, tensor sizes, sparsity, rational-field arithmetic hotspots, serialization cost and which tensors dominate. Record why they did not fit in Session 70. Design the cache interface and exact cache-coverage manifest before computing.

**T3142.** AUDIT D2 (part 2) — make the P1 Dirac stack runnable: precompute and cache its exact artefacts (sparse, serialized, content-addressed, with checksums and provenance) through a standalone tool under `tools/session71/`. Run it once, within 30 minutes, outside surefire. The manifest must map every artifact to its producing inputs, source revision, field, basis ordering, dimensions, tensor convention, checksum and consuming task(s) T3226–T3246. Include a completeness check proving that every required Block E input is covered or explicitly marked unavailable. Add focused tests that only load and validate the cache; they must not rebuild the heavy stack. The cache is a computational artifact, not mathematical evidence by itself.

**T3143.** Exact u*(6) and u*(7) (S70 T2980 `NUMERICAL`): modular or interval LDL certification of λ_max(A₆) and λ_max(A₇) to rigorous rational intervals. Record the matrix conventions and threshold relation. Promote T2980 only if the interval proves the threshold to the required precision; otherwise record the exact obstruction and keep it `NUMERICAL`/`OPEN`. No floating-point decimal alone is a certificate.

**T3144.** Write `docs/audit/TASK3131_PLUS_BASELINE.json`: tips, Session 70 counts and evidence provenance, audit D1–D11, starting STRUCT table, extension register v6, P1 stack profile/cache manifest and all deviations.

**T3145.** Author Decision Packet v4 (`docs/audit/TASK3131_PLUS_AUTHOR_DECISION_PACKET.md`): for X14, X15, X16 and every `NONE` extension, name the native attack task(s), STRUCT components affected, current evidence, alternatives and exact condition for considering the extension necessary. Do not alter author adoption states.

---

## 3. BLOCK B — TASKS T3146–T3175 — SELECTION-FREE SYMMETRY-BREAKING CHAIN E6 → SO(10)×U(1) → U(5) → SM (SHARED)

**T3146.** Make the proposed chain explicit as typed operations with exact action data: Albert / `Str(Albert)` (dimension 79 at Lie-algebra level; derived algebra e6 dimension 78) → stabiliser of E22 → candidate so(10)⊕u(1) (dimension 46) → stabiliser of a minimal bi-Cayley tripotent → candidate g′ (dimension 25) → stabiliser of a 6-dimensional colinear subtriple → candidate g″ (dimension 12). For every arrow, specify the acting group or Lie algebra, its real form, representation, exact object fixed (nonzero vector, projective line, idempotent, tripotent, subspace, frame or flag), and whether the stabiliser is full, connected, reductive, parabolic or only a Levi factor. Do not label a 46-dimensional reductive algebra as the full E6 stabiliser unless the exact action and object make that statement true. For complex E6 on a projective highest-weight line, explicitly separate the parabolic stabiliser (including nilpotent radical) from its Spin(10)-type Levi factor. Reproduce every dimension and root identification.

**T3147.** Identify the candidate g′ = u(5) at root level: roots of g′ inside D5, Levi type, centre and derived algebra. Compute the Peirce 1/10/5 decomposition of W as a u(5) representation and test the proposed \(1\oplus\Lambda^2 5\oplus\bar5\) (Georgi–Glashow) content with exact charges. Distinguish a stabiliser of a nonzero pure-spinor vector from the stabiliser of its projective line: for Spin(10), phase-fixed vector and projective line can have different isotropy groups (SU(5)-type versus U(5)-type). Include the external U(1) in K0 and calculate the diagonal phase compensation. Do not assume u(5) without deriving the exact stabiliser of the actual K0 action.

**T3148.** Identify candidate g″ = s(u(3)⊕u(2)) at root level: roots, centre and derived algebra 8+3. Prove directly that g″ is the inner derivation algebra of the 6-dimensional colinear subtriple \(M_{3,2}(\mathbb C)\), or report the exact discrepancy. Distinguish it from u(3)⊕u(2), which has dimension 13. Identify the one-dimensional determinant/trace condition needed for s(u(3)⊕u(2)) and prove whether the native construction supplies it.

**T3149.** Construct the explicit Jordan-triple isomorphism between the 6-dimensional colinear subtriple and \(M_{3,2}(\mathbb C)\) (S70 established it by classification only), and test it on all basis triples, both signs if the pair is used, the hermitian involution and the relevant trace/pairing. State whether the map is complex-linear, conjugate-linear or real-linear.

**T3150.** Group level: compute the full automorphism group of the triple \(M_{3,2}(\mathbb C)\) from its defining product, including whether the action is \(X\mapsto AXB^{-1}\) and its exact kernel. Analyse \((U(3)\times U(2))/U(1)_{diag}\) without assuming it is globally identical to S(U(3)×U(2)). Compute separately: (i) the abstract automorphism group; (ii) its faithful image on the 6-dimensional triple; (iii) the subgroup obtained by imposing the determinant-one condition; (iv) the lifted group acting on W; and (v) the kernel of that lifted action. In particular, verify the central \(\mathbb Z_5\) kernel \((zI_3,zI_2)\), z⁵=1, for the standard rectangular action where it applies, and do not silently quotient it out of the action on W. Reconcile the resulting faithful group on W with the native Z6 calculation of T3044. Distinguish the Z5 kernel on the subtriple from the Z6 kernel in the full matter representation; prove whether either survives in the full flag stabiliser.

**T3151.** Orbit structure, step 1: classify the E6 (or `Str(Albert)`) orbits on the Albert space V⁺ by rank (0, 1, 2, 3), specifying whether the action is by the full complex group, a chosen real form or the compact group. Compute the isotropy algebra/group for each orbit type. For the rank-1 orbit, distinguish vector stabiliser from projective-line stabiliser and compute the reductive Levi part and any nilpotent radical. Show precisely where a Spin(10)⊕u(1)-type algebra occurs; do not transfer a stabiliser statement between different actions or objects.

**T3152.** Michel criterion, step 1: test whether the rank-1 orbit (including the projectivised Cayley plane / complexification where relevant) is isolated in its isotropy stratum for the exact group action chosen in T3151. Give an exact stratum/tangent-normal representation calculation. Record `MICHEL_CRITICAL` if justified. Separately determine whether a native functional or constraint selects this orbit type against all competing rank strata. Michel stationarity alone is not a selection certificate.

**T3153.** Orbit structure, step 2: classify the orbits of K0 = (Spin(10)×U(1))/Z4 on W (16) and on tripotents of the bi-Cayley pair. Compute vector and projective stabilisers separately, including phase compensation by the external U(1). Determine whether the candidate u(5) stabiliser belongs to a pure-spinor vector, pure-spinor line, tripotent, or another precisely identified object. Prove this with exact equations/weights and group kernels.

**T3154.** Michel criterion, step 2: decide whether the orbit whose isotropy is candidate u(5) is critical for the K0 action on projectivised W or on the relevant tripotent variety. Give an exact stratum computation. Then separately test whether a native action/constraint selects this orbit type over all competing K0-orbits. A critical orbit without selection remains only stationary.

**T3155.** Orbit structure, step 3 (X14): classify the orbits of the actually derived group g′ (whether U(5), a central quotient or a different group as determined above) on candidate carriers of the 3+2 split: Peirce-5 sector, Peirce-10 sector (Λ²5 if verified), and the space/variety of 6-dimensional colinear subtriples. Compute isotropy algebras and exact central kernels. Identify every orbit with isotropy s(u(3)⊕u(2)); also list alternatives such as s(u(4)⊕u(1)), su(5) and other maximal-rank isotropies. Do not force determinant-one isotropy by assumption.

**T3156.** Michel criterion, step 3: decide whether an orbit with isotropy s(u(3)⊕u(2)) is critical for a native U(5)-type carrier. The adjoint 24 of SU(5) is a known candidate with this isotropy type; determine whether a native Jordan-pair carrier actually contains such an adjoint-type sector (e.g. inside TKK e6/e7 gradings) and compute it exactly. Establish the complete isotropy stratum and all competing orbit types. Record Michel stationarity separately from an action minimum, uniqueness and native selection.

**T3157.** Native adjoint-type carriers: decompose e6 (TKK of bi-Cayley) and e7 (TKK of Albert) under the derived g′ algebra/group, with its exact centre and quotient. Locate every 24 (adjoint of su(5)) component and its native origin (grade-0 part, Peirce part or another graded component). If no 24 occurs, provide an exact decomposition/counterexample, not a guessed branching.

**T3158.** X14 verdict: is the g′→g″ step (i) `NATIVELY_SELECTED`; (ii) `ORBIT_INVARIANT` within a single orbit but not selected between orbit types; (iii) `MICHEL_CRITICAL` only; (iv) `CONDITIONAL_ON[X14]`; or (v) `NO_GO[UNDERDETERMINED]` with the exact family of alternatives (including possible 4+1 split giving s(u(4)⊕u(1)))? The STRUCT gate may count this step only under §0.9. A Michel result alone cannot close X14.

**T3159.** Alternative isotropy types: enumerate every maximal-rank isotropy subalgebra reachable along the native chain (e.g. s(u(4)⊕u(1)), su(5), so(6)⊕so(4), and alternatives found by calculation). For each, record a native criterion that excludes it, or state that no such criterion has been found. This makes SM selection a comparison, not a choice.

**T3160.** Pati–Salam branch: decide whether the chain through so(6)⊕so(4) (with su(2)R) is also critical or selected. Compute whether the competing routes give conjugate or inequivalent residual algebras and representations on W, including global group and centre. Do not dismiss a competing orbit because it is not the SM.

**T3161.** Orbit-invariance certificate (§0.9) for the whole chain: show that every structural invariant (S1–S5, S7, S8, S9, S11 data) is equivariant along each candidate orbit, so conjugate selections give isomorphic sector tables. Use the Block A checker. Return separate fields for within-orbit invariance, Michel stationarity, and actual native selection. Include the determinant-phase/central character in the equivariance check.

**T3162.** P7 selector re-analysis (audit D5): decompose the 108 minimisers at β=+1 and the 3 at β=−1 on [3,2] into orbits of the full native symmetry group (S3 × complex automorphisms, with the exact group/action specified). Decide whether constant and domain configurations are distinct orbits, calculate stabilisers, and determine whether any native tie-break selects one orbit type. S3-invariance by itself proves neither a single orbit nor selection.

**T3163.** P8 selector re-analysis: orbit decomposition of BD minimiser sets (chain4 6, diamond 12, antichain3 27) under S3 × Aut(poset). Compute exact orbits and stabilisers. Distinguish within-orbit structural invariance from selection among distinct orbit types.

**T3164.** P9 selector re-analysis: prove F4-transitivity on frames and on minimal idempotents exactly, with the corresponding orbit and stabiliser (Spin(9)/Spin(8), if the exact action/object gives these). Verify the group action and connected/global forms. Verdict for X10.P9 under §0.9; do not infer selection merely from transitivity.

**T3165.** Spontaneous-choice typing: for each of X10.P7, X10.P8 and X10.P9, record separately `MICHEL_CRITICAL`, `ORBIT_INVARIANT`, `NATIVELY_SELECTED`, `MULTI_ORBIT`, `CONDITIONAL` or `NO_GO[UNDERDETERMINED]` as applicable. Update the register without changing adoption states. A multi-orbit selector cannot be labelled simply `ORBIT_INVARIANT`.

**T3166.** Native potentials: build the lowest-degree invariant polynomials of e6/F4 on V⁺ (trace, quadratic, cubic norm N) and of so(10) on W (pure-spinor quadric). Compute stationary orbits exactly and compare with Michel results. Also compare values on all competing orbit types where the action is available. Stationarity, local stability and global minimisation must be reported separately.

**T3167.** Cubic norm and rank: prove or refute that the rank-1 locus \(\{x\ne0:x^\sharp=0\}\) is the set of stationary points of a native invariant functional (e.g. N restricted to a trace-normalised sphere) within the explicitly specified compact real form. Calculate the Hessian/normal directions if claiming a minimum. Exact.

**T3168.** Pure-spinor locus: prove or refute that the candidate u(5)-isotropy orbit in W is the pure-spinor cone (Cartan quadric), with the correct vector-versus-line stabiliser. Determine whether it is cut out by native Jordan-pair identities (e.g. Qx-rank conditions). Compare all components of the variety and its projectivisation.

**T3169.** Colinear-subtriple locus: characterise the 6-dimensional colinear subtriples by native rank/Peirce equations, and compute the variety of all such subtriples with its g′ orbits, stabilisers and determinant character. Identify whether the 3+2 split is unique, one orbit among several, or not even available without an extra choice.

**T3170.** Global form along the chain: compute the subgroup of K0 stabilising the full selected flag (E22, tripotent, subtriple), its component group, centre, determinant character and faithful image on W. Test whether it is exactly \((SU(3)\times SU(2)\times U(1))/\mathbb Z_6\), with no extra discrete factors. Explicitly reconcile the Z5 kernel that may occur on the 6-dimensional rectangular subtriple with the Z6 kernel on W. Do not assert the target global group unless the full matter action has precisely that kernel.

**T3171.** Electric-charge quantisation on W: derive charges from the faithful group's primitive weight lattice and prove the fractional/integer pattern correlated with colour. Calculate the kernel of the product-group action directly. Comparator check only at the end; no charge is normalised because it matches the SM table.

**T3172.** Broken-generator accounting (STRUCT S11, part): list the candidate 78−12, 46−12 and 25−12 broken generators with their g″ quantum numbers, including X/Y-type leptoquark sectors where present. Do not conflate dimensions from different stages: identify the parent algebra and stabiliser for each difference, and remove overlaps/double counting. Determine which generators are actually broken at each stage, which remain unbroken, and which are gauge redundancies.

**T3173.** Independent Python cross-check: root identifications of g′ and g″, the M(3,2)(C) isomorphism, vector and line stabilisers, orbit classifications/isotropy, Michel stratum computations, determinant-phase condition, faithful group/kernel on W, and orbit decompositions of P7/P8 minimiser sets. It must reconstruct independently, not read Java-generated answers.

**T3174.** Update STRUCT S1, S2, S4 and S11 evidence and the `selection_chain` condition on every SHARED node, per step (`NATIVE` / `ORBIT_INVARIANT` / `CONDITIONAL_ON[X14]` / `NO_GO` / `OPEN`). Include the full group action and faithful matter kernel.

**T3175.** Block B summary: which steps of E6 → SO(10)×U(1) → U(5) → SM are natively established, which are only Michel-critical, which are orbit-invariant but not selected, and the exact remaining gap. Do not state “selection-free” unless §0.9 condition 3 is satisfied at every step.

---

## 4. BLOCK C — TASKS T3176–T3200 — HIGGS SECTOR: ONE DOUBLET, REAL FORM, DOUBLET–TRIPLET, YUKAWA STRUCTURE, EWSB (SHARED)

**T3176.** Classify all g″-invariant antilinear involutions (real structures) on \(A_0=H\oplus\widetilde H\oplus T\oplus\bar T\) exactly: parameter space and quotient by g″-automorphisms, with the actual group/global form from Block B. For each class, compute the fixed-point real subspace and its g″ decomposition (number of complex doublets and triplets). Distinguish an antilinear involution on a complex representation from a real form compatible with a larger so(10) action.

**T3177.** Classify so(10)⊕u(1)-compatible real structures on A0. Verify explicitly how the u(1) charge −2 acts on A0 and whether it obstructs a real structure commuting with the full group; do not state an obstruction from the charge sign without calculating the antilinear intertwining condition. Determine exactly which subgroup may admit a real structure and what this means for H ↔ H̃ conjugation and hypercharge.

**T3178.** Native candidate 1: re-audit the real forms and Cartan involutions from Session 69. The recorded pairs (52,26) and (79,54) are **not compact real forms**; they are dimensions of maximal compact subalgebras and noncompact complements for candidate real forms E6(−26) and E7(−25), respectively. A compact simple real form has definite Killing form (dimensions 78 and 133 for compact E6 and E7). Compute the actual Killing-form signature and Cartan involution of each real algebra present in the source, identify its maximal compact subalgebra, and induce its antilinear map on A0. Test g″-compatibility and count doublets/triplets for each induced real form. Do not call (52,26)/(79,54) compactness certificates.

**T3179.** Native candidate 2: the hermitian-triple involution V⁺→V⁻ of the bi-Cayley/Albert pair, composed with the pairing. Restrict it to A0⁺⊕A0⁻ and compute the real scalar field it defines, its square and its compatibility with g″, the determinant character and the full matter action. Count the resulting complex doublets. A pair exchange is not automatically a real structure on A0 alone; state the carrier on which the involution acts.

**T3180.** Native candidate 3: the real Albert algebra h₃(O) ⊂ h₃(O_C). Its Peirce-0 is h₂(O), with Lorentzian structure group so(9,1). Compute which compact subalgebra of g″ survives, and the doublet structure (including the proposed absence of a (2,2) bidoublet). Verify exactly and distinguish the real Jordan form from a compact real form.

**T3181.** Native candidate 4: κ composed with Peirce reflections or Weyl-group elements of D5 (finite/exhaustive search over native compositions). Search exactly for g″-compatibility, including central characters and determinant phases. Any success is recorded with native provenance; a hand-picked conjugation is a choice unless a native rule determines it.

**T3182.** X15 verdict: is exactly one complex Higgs doublet NATIVE (a native g″-compatible real structure exists and gives one doublet), ORBIT_INVARIANT plus NATIVELY_SELECTED under §0.9, CONDITIONAL_ON[X15], or `NO_GO[UNDERDETERMINED]` with an explicit pair of native alternatives giving different doublet counts? A single real form existing abstractly is not proof that it is selected.

**T3183.** If the scalar must be complex: verify that one complex field \(H=(1,2)_{1/2}\), together with its conjugate representation, supplies both H and H̃ for the Yukawa terms. Distinguish the conjugate field \(H^c=i\sigma_2 H^*\) (not an independent doublet) from a second independent complex doublet. Decide whether A0's H and H̃ are identified by a native antilinear structure or remain independent scalar multiplets. Count physical independent doublets, not symbols in a decomposition.

**T3184.** Doublet–triplet structure (audit D11): prove that, relative to the SU(3) ⊂ G2 fixing the unit, the colour-singlet part of \(A_0=h_2(O_C)\) is \(h_2(C)\otimes C\) (complex dimension 4) and equals H⊕H̃. Determine whether this is a Jordan subalgebra, Peirce space, subtriple or another precisely defined invariant subspace. Compute the complementary triplet representation and its conjugate. Establish the embedding and stabiliser, not just the dimension count.

**T3185.** Doublet–triplet splitting (T3049): search for a native g″-invariant operator on A0 separating H⊕H̃ from T⊕T̄ with different eigenvalues, e.g. restricted Jordan multiplication by the selected tripotent, quadratic operator of the colinear subtriple or Casimirs of the chain. Prove commutation with the full derived group/global form and exact eigenvalues. Record whether the splitting is native, requires a free coefficient, is only a decomposition without a mass gap, or is impossible at linear level.

**T3186.** Higgs-vacuum orbit (STRUCT S9): classify g″ (with its actual group S(U(3)×U(2)) or the group derived in Block B) orbits on the doublet space \((1,2)_{1/2}\). For a nonzero doublet vev, prove that the full unbroken algebra is \(\mathfrak{su}(3)_c\oplus\mathfrak u(1)_{em}\); the electroweak stabiliser is \(\mathfrak u(1)_{em}\), generated by Q=T3+Y. Compute the stabiliser group and all central quotients. Do not state that the full stabiliser is only u(1)em, because colour remains unbroken. This is a conditional stabiliser calculation for an assumed nonzero vev; separately test whether a native mechanism selects that vev rather than the origin or another orbit.

**T3187.** Electric charges: compute Q on every component of W and A0 from the native isotropy. Comparator check only after deriving the generator and its normalisation: expected left-handed charges (2/3, −1/3, 0, −1) and conjugates, with νc neutral. Include colour-triplet Higgs charges and any extra multiplets. State the convention for T3 and Y explicitly.

**T3188.** Critical-orbit check for EWSB: determine whether the nonzero doublet orbit is isolated in its isotropy stratum and therefore Michel-critical for the appropriate compact group action. Separately compute the native potential/constraint, compare its value on zero and nonzero vevs and on all competing orbit types, and prove whether a nonzero vev is selected and stable. A unique nonzero orbit type on a fixed-radius sphere does not select a nonzero radius or prove EWSB.

**T3189.** Yukawa structure (STRUCT S8): decompose the 9-dimensional space of g″-invariant symmetric trilinears W×W×A0 into monomials \(QHu^c\), \(Q\widetilde H d^c\), \(L\widetilde H e^c\), \(LH\nu^c\), and every trilinear involving T or T̄. Report an exact basis, multiplicities and coefficient provenance. Distinguish gauge-invariant structures from those additionally forbidden by native symmetries.

**T3190.** Forbidden/allowed couplings: list every g″-invariant trilinear involving T,T̄ (including all colour contractions and hypercharge assignments), such as QQT, QLT̄, u^c e^c T, u^c d^c T̄ only when the actual representations make the contraction invariant. Do not label a term “forbidden” merely because it is phenomenologically undesirable. Determine whether B−L, a Peirce grading, a derived ZN or another native symmetry forbids it. Produce three lists: gauge-allowed; forbidden by a proved native symmetry; and still allowed/unprotected. Record potentially baryon/lepton-violating structures in S11.

**T3191.** Unique so(10) Yukawa: decompose the unique so(10)-invariant trilinear into g″ monomials. Derive the native Clebsch–Gordan coefficients and relations among Yukawa structures. Do not assume literal \(Y_u=Y_d=Y_e=Y_\nu\) without fixing conventions, normalisations and the family-space tensor. State exactly which equalities/unifications follow structurally (e.g. one common SO(10) family tensor with calculable Clebsch factors) and which require additional Higgs representations or coefficients. Record results conditional on the full 10 being the scalar carrier.

**T3192.** Native B−L and Peirce gradings: identify B−L (or a combination) in g′ or so(10)⊕u(1) natively, with exact generator and charges. Derive the relation between B−L and Y. Under the conventional normalisation, test \(Y=T_{3R}+(B-L)/2\); if the repository uses a rescaled B−L generator, state the rescaling and derive its coefficient from the primitive lattice. Decide whether the Peirce grading yields a native discrete/continuous symmetry acting on triplet couplings.

**T3193.** Proton-decay-type structural check: under the native symmetries found, determine whether T-mediated baryon-violating operators are allowed at trilinear level and at the lowest relevant higher order available in the finite algebra. Do not claim phenomenological proton stability without masses/scales; this is a structural selection-rule result only.

**T3194.** Additional scalars inventory (STRUCT S11, part): list every scalar component in A0 and every other native scalar carrier (selector fields of Block B, Peirce-1 and Peirce-0 parts of V⁺) with g″ quantum numbers. Mark each as Higgs doublet, colour triplet, singlet, broken-direction Goldstone, or other exotic. State whether it is independent, conjugate, eaten, or unexplained.

**T3195.** Goldstone accounting: for each symmetry-breaking step in Block B and the electroweak step, compute the orbit dimension from the exact stabiliser and compare it with the number of broken generators. Identify the actual scalar directions supplying the Goldstone modes. Do not infer that every broken generator has a scalar Goldstone unless a suitable group action and scalar carrier are present. Avoid double counting across nested stages.

**T3196.** νc sector: determine whether a native singlet (1₄ of the 27, or Peirce-1 E22 component) can couple to νcνc invariantly. Compute the exact representation contraction and any Peirce/charge selection rule. Structural only; do not infer a numerical Majorana mass.

**T3197.** Independent Python cross-check: real-structure classification, doublet count per candidate, the h₂(C)⊗C characterisation, Yukawa monomial basis, triplet couplings, B−L normalisation, EWSB isotropy including unbroken colour, and Goldstone counts. Reconstruct independently.

**T3198.** STRUCT S7, S8 and S9 evidence: assign `NATIVE` / `ORBIT_INVARIANT` / `CONDITIONAL_ON[X15]` / `NO_GO[...]` / `OPEN` with exact witnesses. S9 must include unbroken SU(3)c; do not count a conditional isotropy computation as proof that EWSB is selected.

**T3199.** Coincidence nodes: compare Block C structure with P1's Higgs (four doublets in Ω¹; weak+T3R gives one, H1). No evidential transfer. State exactly which representation-theoretic properties coincide and which are not connected by a proved map.

**T3200.** Block C summary: doublet-count verdict, real-structure origin, doublet–triplet status, complete Yukawa and triplet-coupling inventory, B−L normalisation, EWSB isotropy and whether a nonzero vacuum is actually natively selected.

---

## 5. BLOCK D — TASKS T3201–T3225 — THREE GENERATIONS (SHARED CONSTRUCTIONS, PATH-SPECIFIC REALISATIONS)

**T3201.** Specify family criteria: three g″-isomorphic, mutually independent copies of W (+νc); chiral (no mirror copies); anomaly-free; arising from a native structure without an input integer; compatible with Higgs and Yukawa structure of Block C. Implement as a typed check. “Three modes” or a three-dimensional vector index is not sufficient: prove a family multiplicity space commuting with the gauge action.

**T3202.** T3054 (S70 OPEN) — build the Freudenthal triple system on 56 from the Albert pair and cubic norm. Use the standard carrier \(\mathbb C\oplus J\oplus J^*\oplus\mathbb C\), where J is the Albert algebra and J* its dual. If identifying J* with J via the trace pairing, construct and verify that nondegenerate pairing and state the convention; do not silently replace the dual by a second copy of J. Verify symplectic form, quartic invariant, triple product and e7 invariance (dimension 133) exactly.

**T3203.** Build the 5-graded Lie algebra from the Freudenthal triple: \(\mathfrak g=\mathbf1\oplus\mathbf{56}\oplus(\mathfrak e_7\oplus\mathbb C)\oplus\mathbf{56}\oplus\mathbf1\). Verify grading-compatible brackets, Jacobi identity and dimension 248 (e8), using sparse exact tensors. Exhaustive basis triples where feasible; otherwise provide a deterministic, independently checkable certificate and explicitly label the unverified scope. A sampled Jacobi test is not an exhaustive proof.

**T3204.** Decompose this e8 under the natively available e6 (from str(Albert)) and its centraliser. Identify the centraliser as su(3), exactly, and locate \((27,3)\oplus(\overline{27},\overline3)\oplus(78,1)\oplus(1,8)\). Verify dimensions, brackets and reality structure. Comparator-free.

**T3205.** Family test on the e8 route: restrict the three 27s to so(10)⊕u(1) and g″. Determine whether they contain three copies of W with consistent chirality. Compute the full mirror/vectorlike content: the \((\overline{27},\overline3)\) sector and any other conjugates. Count chiral multiplicity using an explicit grading/projector rather than reading only the positive-chirality summand.

**T3206.** Distler–Garibaldi check: state and test the precise hypotheses of the Distler–Garibaldi obstruction (including the relevant E8 construction, Lorentz \(SL(2,\mathbb C)\), compact connected centraliser, restrictions on higher-spin representations and chirality assumptions). Determine which hypotheses are satisfied by the present finite internal construction and which are absent. Compute the mirror content of the adjoint branching independently. Do not cite the theorem as a blanket prohibition on every E8 construction or on every possible path projection. Any no-go must state its exact scope; any proposed escape must identify which hypothesis is changed and prove that the change is native.

**T3207.** Chirality rescue via path structure: decide whether a path-native grading (5-grading degree, time orientation κ in P7, causal order in P8) can project out conjugate 27s, as a typed hypothesis with an exact test on the finite carrier. Prove the projector is invariant under the residual gauge group, compatible with brackets and dynamics, and does not remove needed states. Otherwise record the mirror no-go for this construction.

**T3208.** Spin(8) triality route: decompose h₃(O_C) under the frame stabiliser so(8) (3 + 8v + 8s + 8c). Compute how W (16) and partners decompose under so(8)∩g″ and whether triality permutes three g″-isomorphic copies of anything SM-like. A triality permutation is not a family multiplicity unless it produces three independent copies commuting with the full gauge group.

**T3209.** Triality and the bi-Cayley pair: construct the triality automorphism of so(8) natively from octonion multiplication and test whether it acts on the three Ekk-centred bi-Cayley embeddings so that a 48-dimensional span arises (S70: span 24 with overlaps 8 — establish exactly why). Compute direct-sum intersections, not only dimensions of the sum.

**T3210.** Tensor routes: test native tensor structures h₃(C)⊗W, M₃(C)⊗bi-Cayley and Albert⊗C³ for three independent W copies with a family symmetry. Identify which tensor factor is native in each path (none is assumed). Determine whether the family factor is independent of the gauge representation and whether it introduces mirror states.

**T3211.** P7 slice-topology route: on CDT slices with Whitney cohomology, compute zero modes of the transported Dirac/Kähler–Dirac operator coupled to fibre W and their count as a function of slice topology (S³: b₁=0; T³: b₁=3). Distinguish harmonic 1-form modes from the full de Rham/Kähler–Dirac kernel, whose dimension involves all Betti degrees (and any spinor/twist multiplicities). Compute the index/chirality of the coupled operator, not merely b₁. Three harmonic 1-forms do not automatically imply three chiral W generations. Decide whether the result is a native family multiplicity or an explicit topology/input choice (X16.P7).

**T3212.** P7 dimension route (hypothesis test only): decide whether the three spatial directions of a 3D slice yield an SO(3)/S3 family structure on W-valued 1-forms. Exact test on [3,2]. Prove that the proposed multiplicity is a family-space multiplicity commuting with the full gauge algebra and has the correct chirality; distinguish it from a spacetime/vector index. No claim without a proved map (§0.3, §0.6).

**T3213.** P8 route: order-native multiplicity, e.g. antichain width or number of maximal chains through an interval, as family label. Exact finite tests; record `UNDERDETERMINED` unless a native invariant fixed at 3 emerges and yields three gauge-isomorphic chiral copies with no mirrors. Width=3 alone is not a family derivation.

**T3214.** P9 route: CFS minimisers with N=3 frames attain the bound (S70). Decide whether an N=3 minimiser configuration on OP² supplies three g″-isomorphic W copies with a native S3 family symmetry. Compute orbit types, family commutant, chirality and mirror content exactly. N=3 as a chosen configuration size is not a derivation of three families.

**T3215.** Rank-3 route: prove or refute that rank 3 of the Albert algebra (three primitive idempotents) yields three independent W copies in any native representation, e.g. V⁺⊗V⁻ or e7 56, beyond the S70 Peirce-½ span. Compute intersections and gauge-equivariant projectors exactly.

**T3216.** Family-number integrality: for each route, express family number as a native invariant (index, rank, centraliser dimension or an explicitly defined multiplicity). Prove whether it equals 3 necessarily, or depends on input. Verify that the multiplicity space commutes with g″ and remains chiral.

**T3217.** Mirror and vector-like accounting (STRUCT S11, part): for each route list conjugate and vector-like states (e.g. 10 and 1 of the 27 when interpreted as fermions) and decide whether removable natively by pairing masses from native invariants. Do not remove fields merely because they are exotics; provide an explicit invariant pairing and the relevant symmetry/charge compatibility.

**T3218.** Anomalies with families: verify perturbative and Witten anomaly cancellation for each candidate three-family content, including extra states and any mirror sector. Compute anomaly traces from the actual chiral representation after projection, not from the comparator.

**T3219.** Family symmetry and Yukawas: for each surviving route compute family-symmetry action on the Yukawa space of Block C. Decide whether family-universal Yukawas are forced, allowed or excluded. Structural only; Level B mixing is out of scope.

**T3220.** Literature anchors (labels only, never proof): Dubois-Violette–Todorov, Boyle, Furey–Hughes and Manogue–Dray–Wilson three-generation proposals. For each, one-line exact correspondence/non-correspondence with native routes tested. Literature is not evidence for a task status.

**T3221.** Independent Python cross-check: Freudenthal quartic invariance, symplectic pairing, an e8 Jacobi sample (label sampled scope), e6⊕su(3) centraliser dimension, 27 decomposition under g″, triality span/intersections and P9 N=3 configuration. Independently verify any claimed exhaustive certificates.

**T3222.** X16 verdicts per path (P1, P7, P8, P9): `NATIVE` / `ORBIT_INVARIANT` with actual native selection / `CONDITIONAL` / `NO_GO` with scope. Distinguish within-orbit invariance, Michel stationarity, and selection. Do not change adoption states.

**T3223.** STRUCT S6 evidence per path and exotic entries for S11. A family claim requires exactly three independent chiral gauge copies and a separately verified family multiplicity space.

**T3224.** Update typed graph: family nodes per path; e8/Freudenthal nodes (`SHARED`); explicit MAP requirements; mirror states; and path-specific projection edges. No cross-path inheritance without a proved map.

**T3225.** Block D summary: best family candidate, exact chirality/mirror result, exact obstruction and next decisive computation. State explicitly if no route derives three families.

---

## 6. BLOCK E — TASKS T3226–T3250 — P1 STRUCTURAL OBSTACLES (USING THE CACHED DIRAC STACK FROM T3142)

**T3226.** T3001 (S70 not executed) — X5 route (b): Q(√5, √13) spinor transport of S63 on the product carrier. Compute the commutant on e₊H and taste multiplicity (1 or 2) exactly from the T3142 cache. Verify cache provenance and checksums before using it.

**T3227.** If route (b) gives one taste, verify polarisation, KO-6, order zero and first order with the product, and mark X5 natively resolved only if every condition is satisfied. If it gives two tastes, record `NO_GO[NO_GO_SCOPED]` for the specific claim that this X5 route natively produces one taste, with its exact class. Do not extend that scoped no-go to all possible P1 taste-reduction mechanisms.

**T3228.** Relaxed first order (S68/S70 OPEN): inner fluctuations \(\omega+J\omega J^{-1}+\omega^{(2)}\) on C(V)⊗A_F with the product D. Count local vector components per edge and scalar content per vertex on T=3, m=1. Record which algebra elements generate each field and prove locality/covariance.

**T3229.** Twisted spectral triple: define an explicit twist ρ (action on C(V), A_F, D and grading), including invertibility, *-compatibility and the precise ρ-twisted commutator \([D,a]_\rho=Da-\rho(a)D\). State the twisted first-order condition and any twisted real/commutant conditions precisely. Test them exactly for C(V)⊗A_F on T=3, m=1. “Twisted first order” without a formula and hypotheses is not a certificate.

**T3230.** STRUCT S10 for P1: decide whether local gauge fields of the residual algebra arise as fluctuations under the relaxed/twisted constructions. Reconcile with S68 theorem B3 (1⊗A_F gives base-independent fluctuations). Distinguish native local fields from fields introduced by enlarging the algebra, adding independent edge links or choosing a twist as an extra input. A covariant construction is not automatically native.

**T3231.** Lattice real structure J on a symmetrised/doubled carrier: verify order zero, J², JΓ signs and KO dimension. Reconcile with S70 product KO=2 mod 8 (T3012) from exact factor conventions. Do not assert a lattice J if it only exists after adding an unadopted doubling.

**T3232.** Taste–doublet relation: decompose Y (16) under taste algebra M₂(Q(i)). Prove/refute whether four doublets factor as tastes × another multiplicity. Record any H1 ⇔ X5 implication only after proving the relevant projectors commute.

**T3233.** H1 (one doublet in P1): under X5 verdict and X7a scenario, compute doublet multiplicity in fluctuation module restricted to e₊H⊕Je₊H. Verdict `NATIVE` / `CONDITIONAL` / `NO_GO` / `OPEN`; distinguish independent complex doublets from conjugate doublets.

**T3234.** X7b structural: S67 showed weight ≥3 gives σ≠0 and the hypercharge ray via a relation involving T3R and B−L. Determine the exact generator normalisation. Under conventional B−L normalisation test \(Y=T_{3R}+(B-L)/2\); if the code uses a rescaled B−L, derive and state the coefficient. Decide whether any native spectral/structural criterion (not a numerical potential) fixes σ≠0, e.g. a critical-orbit criterion on the Majorana-block space. Michel stationarity alone is insufficient; compare all competing orbits and the origin.

**T3235.** P1 gauge algebra and global form (S1, S2): from residual algebra (S67 F3, dim 12) under X7b, compute the group and faithful image on the P1 matter carrier (Z6 check), exactly. Compute all central kernels on each sector and on the full direct sum. Do not infer a global form from Lie algebra alone.

**T3236.** P1 chirality and anomalies (S3, S5): chirality of P1 matter carrier under residual algebra, plus perturbative, mixed-gravitational and Witten anomalies, computed from action matrices. Include all taste/mirror/exotic sectors.

**T3237.** P1 hypercharge normalisation (S4): lattice-derived or conventional? Derive the primitive charge lattice, generator normalisation, and relation to B−L/T3R; do not use a target charge table as input.

**T3238.** P1 Yukawa structure (S8): decompose D0 Yukawa blocks into SM monomials under residual algebra. Distinguish gauge-allowed couplings from terms forbidden by a native symmetry. Compare universal S67 structure with native family structure; no comparator imports.

**T3239.** P1 EWSB (S9): stabiliser of D0-vacuum direction in residual algebra (S68 T2684 OPEN). Compute the full unbroken algebra, including SU(3)c if it remains; identify u(1)em and Q=T3+Y exactly. Separately prove whether a native mechanism selects a nonzero vacuum.

**T3240.** P1 families (S6): non-abelian commutant flux (U(N) bundles on S², T²) with a uniform, anomaly-free index (S68 T2695 OPEN), and APS index on CDT slab from exact η values (T2700). Compute chiral index, multiplicity-space commutant and mirror modes. Do not infer generation count from the flux rank alone.

**T3241.** P1 domain-wall/taste chirality: whether two residual tastes can carry a chiral index (T2702). Exact. Determine whether any domain-wall projector is native, gauge-invariant and compatible with order zero/first order.

**T3242.** P1 exotics (S11): the 16 Majorana blocks, two Y₊-neutral states, extra doublets and taste partners, each with representation, charges, conjugates and fate. Mark unexplained states honestly.

**T3243.** Product spectral action (structural only): gauge-kinetic and Higgs-kinetic operator content from fluctuated product trace identities (S67 F2 extended), without numerical coefficients. State which fields are native and which arise from extensions.

**T3244.** Interaction X5–X7a and X6–X7a (S68 T2728–T2729): commutation of species projector with Majorana blocks, and order zero/first order under each X6 alternative. Preserve separate scenario/adoption tags and do not silently combine incompatible extensions.

**T3245.** λ₁ reconciliation (T2966 OPEN): re-run the S66 configuration (stored or reconstructed) next to S68 Whitney/lumped/graph values at N=450. Exact provenance and common mesh/configuration, normalisation, metric α and Laplacian convention; either reconcile or falsify one result. This task may use only the separately budgeted P1 stack run if it fits within the T3142 30-minute allocation. Otherwise mark OPEN with the precise missing artefact/runtime reason; do not launch an unbudgeted second heavy run.

**T3246.** Independent Python cross-check: route (b) taste multiplicity, relaxed-fluctuation counts, J signs, Y decomposition under taste, P1 anomaly traces, residual-algebra global group and kernel, and λ₁ data where available. Do not read Java outputs as truth.

**T3247.** STRUCT row P1: S1–S11 statuses with witnesses and conditions. Distinguish the P1 product fluctuation theorem from any extended/twisted construction.

**T3248.** Coincidence node: compare P1 and EJP structural content, with no transfer. State what has a proved map and what is representation-level resemblance only.

**T3249.** Update P1 typed-graph nodes and Decision Packet entries for X5, X6, X7a, X7b, H1 and X16.P1. Adoption states unchanged.

**T3250.** Block E summary: which P1 structural components moved and the exact P1 bottleneck.

---

## 7. BLOCK F — TASKS T3251–T3265 — P7 CDT–EJP STRUCTURAL REALISATION

**T3251.** Local gauge fields (STRUCT S10): investigate Str-valued transport on CDT edges. First derive the link variable and its transformation law from native CDT causal/incidence/fibre data. Then construct the reduced link field in the stabiliser of the selected section tripotent and subtriple (Block B chain). Prove gauge covariance exactly on [3,2] and [3,3]. If an independent Str-valued link is simply added as a new variable, label the result as an imposed connection/extension, not native S10.

**T3252.** Higgs-type mechanism on links: show that components of links along broken generators are absorbed by vertex selector fields (unitary-gauge statement), i.e. native counterpart of Block C Goldstone count. Verify the scalar orbit, gauge redundancy and degrees of freedom exactly. Do not identify a formal gauge fixing with a derived mass mechanism.

**T3253.** Plaquette action restricted to g″-valued links: derive a gauge-invariant holonomy action with symbolic coefficients. Decompose coefficients into su(3), su(2), u(1) parts natively. State whether the link/action is generated by CDT data or introduced independently. Structural relations only; no fitted couplings.

**T3254.** Matter fields: W-valued vertex sections with g″-covariant transport. Verify covariance and exactly the Block B sector table per vertex. Prove that the section carrier and its transport descend from P7 data.

**T3255.** Higgs field: A0-valued vertex sections with Block C real structure, if native. Verify gauge covariance and doublet count per vertex. If the real structure is conditional or chosen, carry the condition into S7/S8.

**T3256.** Selector field dynamics: rerun CDT-native selector of Block B with full symmetry. Compute minimiser orbit type and actual selection status (`ORBIT_INVARIANT`, `MICHEL_CRITICAL`, `NATIVELY_SELECTED`, `MULTI_ORBIT`) on [3,2], [3,3] and [4,3] (one size beyond). Compare all competing orbit types.

**T3257.** κ = time reversal (S70): construct the precise anti-linear/time-reversal operation on the carrier and its action on Peirce data. Do not call it CPT unless charge conjugation, parity and time reversal are each independently defined and their combined action is tested. Decide whether W remains chiral relative to the time-oriented structure, as a complex representation under full native symmetry including κ.

**T3258.** Asynchronous reduction compatibility: verify local saturation-triggered selection (hard core) commutes with g″ reduction of links and sections; prove order of local selections does not change residual structure. No global simultaneous collapse is allowed.

**T3259.** `MAP.CDT_dynamics→P7` check: X1a/X3/X4 tags propagate only into P7 nodes that use CDT dynamics. Structural nodes S1–S9 must not carry those tags unless a dependency proof shows they actually depend on dynamics. Coincidence is not dependency.

**T3260.** P7 families: outcome of T3211/T3212 realised on P7 carriers, with X16.P7 verdict; require a gauge-commuting family multiplicity and exact chirality.

**T3261.** P7 exotics: broken link components, colour-triplet scalars and extra fermion states, each with representation and fate. A broken link component is not automatically massive; exhibit the native Higgs/Stueckelberg mechanism or mark unexplained.

**T3262.** Independent Python cross-check: origin and covariance of link reduction, Goldstone/link degree count, selector orbit decomposition and κ/time-reversal chirality test.

**T3263.** STRUCT row P7: S1–S11 with witnesses. Shared results enter only via P7 carrier and a proved map. S10 is NATIVE only if the connection originates in the CDT path data.

**T3264.** Update P7 typed-graph rows and Decision Packet entries (X10.P7, X12.P7, X15, X16.P7). Adoption states unchanged.

**T3265.** Block F summary: whether P7 reaches `STRUCTURAL_SM_DERIVED` / `STRUCTURAL_SM_CONDITIONAL` / blocked, and exact P7 bottleneck.

---

## 8. BLOCK G — TASKS T3266–T3275 — P8 CST–EJP STRUCTURAL REALISATION

**T3266.** Multi-link repair: replace summed link operators (which fail at ≥2 past links) with path-ordered transport along chains and a covariant finite-difference operator on the Hasse diagram. Prove exactly which composite operators are pair morphisms/derivations on chain4, diamond, D2 and D3. Distinguish an operator built from existing order data from independently assigned link variables.

**T3267.** Local gauge fields on causal sets (S10): derive whether structure-group-valued link fields can be constructed from the CST order/carrier data, then reduce them to g″ via Block B. Prove gauge covariance and interval-holonomy properties on small posets. Open-chain transport is gauge-covariant, not gauge-invariant; loop holonomy transforms by conjugation, and trace/character is invariant. A path-ordered transport added as an independent variable is an imposed connection, not native S10.

**T3268.** Matter/Higgs fields: W- and A0-valued element sections with transport. Verify covariance and sector table per element. Prove that fields descend from the causal-set carrier, not from comparator content.

**T3269.** BD-type selector orbit analysis with full symmetry (S3 × Aut(poset)), extended one size beyond Session 70 posets. Exact orbit and stabiliser calculations; distinguish stationarity, invariance and native selection.

**T3270.** Sprinkling stability of structural data: on 2D sprinklings (N≤200, at least 20 seeds), specify region, sprinkling density, order relation, boundary conditions, seed-generation algorithm and saved seeds/configuration files. Record whether selector orbit type and reduced-link covariance persist. Label as `NUMERICAL` plus exact certificate per finite instance; do not infer a theorem from 20 seeds.

**T3271.** P8 families: X16.P8 verdict from T3213, requiring three gauge-isomorphic chiral copies and a family multiplicity space.

**T3272.** P8 exotics and broken components, each with representation and fate. Separate globally imposed order symmetries from local gauge transformations.

**T3273.** Independent Python cross-check: composite-operator morphism tests, reduced-link covariance, open/closed holonomy transformation laws and selector orbits.

**T3274.** STRUCT row P8: S1–S11 with witnesses. S10 is NATIVE only if the local connection is induced from CST order/carrier structure, not merely added to the Hasse diagram.

**T3275.** Block G summary and P8 bottleneck.

---

## 9. BLOCK H — TASKS T3276–T3285 — P9 CFS–EJP STRUCTURAL REALISATION

**T3276.** X13 as colour selection (audit D7): prove exactly that G2 acts transitively on the unit sphere S6 of imaginary octonions with stabiliser SU(3), and that embedding H3(C)→H3(O) determined by a unit has stabiliser containing su(3). Verify that this su(3) coincides with the colour su(3) of g″ from Block B, including the actual group embedding, centre and faithful action. Transitivity of G2 on S6 proves equivalent choices, not that CFS dynamics selects the unit orbit or full SM flag.

**T3277.** X13 orbit invariance: show via §0.9 that all structural invariants are G2-equivariant along S6. Record `ORBIT_INVARIANT` for within-orbit equivalence if proved. Separately prove whether P9's native action selects this orbit/type and the needed compatible flag. If the action leaves inequivalent flags or units, selection remains `NO_GO[UNDERDETERMINED]`.

**T3278.** CFS frames → chain: show whether a CFS minimiser frame (F4-orbit, Session 70) plus a unit determines the E22/tripotent/subtriple flag of Block B, or determine exactly what additional native datum is needed. Compute stabilisers and orbit types; do not infer the full flag from frame transitivity alone.

**T3279.** CFS local gauge fields (S10): identify the CFS-native notion of gauge transformations from the universal measure and minimiser carrier. Distinguish global measure-preserving unitaries from independent transformations at each spacetime/path point. Compute the residual local symmetry algebra on finite N≤6 configurations. S10 is NATIVE only if independently local gauge transformations and their connection/parallel transport arise from P9 structure; a global F4 symmetry or global measure-preserving unitary does not suffice.

**T3280.** CFS matter and Higgs content: restrict spectral/minimiser data to W and A0. Produce sector tables through P9 carrier and verify the real structure/doublet count; no cross-path inheritance without MAP.

**T3281.** P9 families: N=3 minimiser route (T3214), with X16.P9 verdict, exact family commutant, chirality and mirror content.

**T3282.** CFS action minimisers one size beyond (N=5,6) on OP²: exact values and orbit types, finite configuration provenance and all competing minimisers. Separate orbit invariance from global selection.

**T3283.** Independent Python cross-check: G2 transitivity/stabiliser, su(3) identification, minimiser orbit structure and residual symmetry algebra; independently verify whether any local structure exists.

**T3284.** STRUCT row P9: S1–S11 with witnesses. S10 is NATIVE only if local gauge fields arise from path-native structure, not from the existence of a global symmetry group.

**T3285.** Block H summary and P9 bottleneck.

---

## 10. BLOCK I — TASKS T3286–T3300 — STRUCTURAL GATES, RECORDS, VERIFICATION AND COMMIT

**T3286.** Evaluate STRUCT gate (S1–S11) for P1, P7, P8 and P9 in author state and all-extensions counterfactual, plus frozen P2–P6 rows. Report `STRUCTURAL_SM_DERIVED` / `CONDITIONAL` / blocked per path with blocking components. Ensure S9 includes SU(3)c⊕U(1)em, S8 distinguishes allowed/forbidden terms, S10 tests native local gauge origin and S11 inventories all exotics.

**T3287.** Evaluate 54 N-gates (Level A and Level B) unchanged in method. STRUCT results never promote N-gates without their own preconditions. Record STRUCT and N-gates separately.

**T3288.** Minimum STRUCT repair sets per path: smallest set of components/extensions whose resolution would give `STRUCTURAL_SM_DERIVED`. Respect graph dependencies and distinguish a necessary extension from a candidate extension.

**T3289.** Regenerate typed graph from Java operation (`docs/audit/TASK3131_PLUS_TYPED_GRAPH.json` + schema + .md), nine PATH_STATUS files and `..._PROOF_DEPENDENCIES.json`. Confirm Python cross-check identical. Graph contains STRUCT tier, 54 N-gates and explicit Michel/orbit/selection distinctions.

**T3290.** Finalise register v6 (X14–X16 added, X11 native resolution field, X13 orbit framing per Block H) and Decision Packet v4, adoption states unchanged. Keep `adoption_state` in `{NONE, PROVISIONAL, ADOPTED}` only.

**T3291.** Write `docs/audit/TASK3131_PLUS_STRUCTURAL_SM_REPORT.md`: one table per path (S1–S11, status, witness, conditions), selection-chain verdicts, separate stationarity/orbit-invariance/selection findings, Higgs/family verdicts and exotic inventory.

**T3292.** Write `docs/audit/TASK3131_PLUS_MATHEMATICAL_RESULTS.md`, `..._GAP_REGISTER.md` and `..._SCENARIO_MATRIX.json`.

**T3293.** Write `TASK3131_PLUS_TASK_RECORDS.json` (T3131–T3300 exactly once, closed enum, path, STRUCT component tags), `..._BLOCKER_REGISTER.json` and `..._FALSIFICATIONS.json`.

**T3294.** Run the one incremental offline compile specified in §0.10. Record exact command, environment, exit code, time and full log path. No second compile unless the first exposed and a documented fix was made and budget explicitly permits it (normally it does not).

**T3295.** Run the single focused Maven invocation once (`Session71CriticalDerivationTest` plus touched Jordan classes, under 10 minutes). Include the catalogue-registration test if possible. Heavy P1 stack artefacts load from the T3142 cache; tests must not rebuild them. Record every test count and skipped test. Do not claim Session70 baseline tests were rerun unless they were included.

**T3296.** Run `tools/session71/verify_session71.py` once, independently of Java outputs. It must include baseline and pax check, comparator-isolation check, and all listed mathematical checks in §11.4. Re-run only after a documented source/verifier fix and only if budget remains; preserve logs for every attempt.

**T3297.** Registration, catalogue and coverage checks. Write `..._VERIFICATION_SUMMARY.json` and `..._SOURCE_MANIFEST.json`, with CI recorded as `CI_NOT_RUN — Co-Scientist cannot launch CI in this session` where applicable.

**T3298.** Edit in place master checkpoint, README, SM progress/status and operation catalogue. Confirm `pax_global_header` is untracked and ignored, absent from the committed tree, and excluded from the package. Include explicit upload instruction: remove it before `git add -A`; never force-add.

**T3299.** Write `SESSION71_REPORT_T3131_PLUS.md` and `SESSION71_HANDOFF.md`: STRUCT table per path first, then derived / conditional / NO_GO / OPEN, and highest-impact structural bottleneck per active path. Include deviations, failed attempts, evidence provenance, commit identity, and exact next pointer T3301.

**T3300.** `git diff --check`. Commit with a message stating task range, compile/focused/verifier results and operation count. Confirm next pointer T3301 and name the exact next task. Record actual author/committer metadata; do not leave a false attribution. Do not claim success if the commit fails or if verification is incomplete.

---

## 11. IMPLEMENTATION RULES FOR ALL 170 TASKS

### 11.1 Deliver actual mathematics

For every task, aim for one of:

- a proof;
- an exact finite certificate;
- an independent verification;
- a counterexample;
- a proven underdetermination (with witnesses) or scoped no-go;
- a precise conditional statement.

Extend every finite test one size beyond the last positive case before stating a selection, orbit or uniqueness result. Orbit statements need exact orbit decompositions, not sampling. Where exhaustive extension is mathematically/resource infeasible, explicitly mark finite scope and do not extrapolate.

### 11.2 Structural discipline

Every record carries STRUCT component(s) it affects (S1–S11) and its path (P1 / P7 / P8 / P9 / SHARED / ALL).

SHARED results change a path's STRUCT row only through that path's carrier node and a proved map.

The SM comparator is read only by gate evaluation (static check in verifier). A comparator import or comparator-derived coefficient in any computation, selector, minimiser, orbit classification or source operation is a defect.

`ORBIT_INVARIANT` requires all conditions in §0.9 for within-orbit structural equivalence. It does not imply native selection among orbit types. `MICHEL_CRITICAL` means stationarity only. `NATIVELY_SELECTED` requires an exact native selection proof. MULTI_ORBIT minimiser sets remain `NO_GO[UNDERDETERMINED]` for selection unless a native criterion distinguishes the relevant orbit types.

A selection justified by “it yields the SM” is a defect. Record it as circular selection.

Local gauge covariance is not sufficient for S10: a connection must arise from the path's own structure, not merely be assigned as an independent link variable. Global symmetries are not local gauge symmetries.

### 11.3 Mandatory directions

Each of the following must yield an implementation, exact result, counterexample or explicit mathematical blocker:

- STRUCT gate and comparator isolation; Java typed-graph migration; orbit checker; P1 stack cache; exact u*(6), u*(7).
- Full selection chain with exact action/object definitions, root identifications, vector-versus-line stabilisers, determinant-phase condition, Z5 and Z6 kernel calculations, orbit classifications and Michel stratum computations at all three steps, plus separate X14 selection verdict.
- Classification of real structures on A0 and X15 verdict; corrected real-form signatures; doublet–triplet splitting; complete Yukawa and triplet-coupling inventory; EWSB isotropy including unbroken colour; Goldstone accounting.
- Freudenthal 56 with J/J* convention; e8 5-grading and e6⊕su(3) family test with computed chirality/mirror verdict; correctly scoped Distler–Garibaldi test; triality; tensor and path family routes; X16 per path.
- P1: X5 route (b), relaxed/twisted first order, lattice J, H1, X7b, correct B−L normalisation and P1 STRUCT row.
- P7/P8/P9: native-origin test for reduced local gauge fields, matter/Higgs sections, selector orbit types, X13 reframing and three STRUCT rows.

### 11.4 Verification

Use one focused class, `Session71CriticalDerivationTest`, exercising every new operation through registered typed flows. Heavy P1 stack artefacts load from the T3142 cache.

The independent verifier `tools/session71/verify_session71.py` must not use Java outputs as truth. At minimum it independently reconstructs:

- selection-chain dimensions and roots;
- full group-action stabilisers, including vector-versus-line distinction and determinant character;
- M(3,2)(C) isomorphism and its Z5 kernel where applicable;
- faithful lifted group and central kernel on W, including Z6 test;
- orbit/isotropy computations and a valid Michel-stratum check;
- separate stationarity, orbit invariance and native-selection classifications;
- real-structure doublet counts with correct real-form signatures;
- Yukawa monomial basis and all triplet couplings/selection rules;
- EWSB stabiliser and charges, including unbroken SU(3)c;
- Freudenthal quartic and an e8 Jacobi sample (with sampled scope labelled);
- X5 taste multiplicity from cache inputs/checksums;
- P1 anomaly traces and residual group;
- G2 transitivity/stabiliser;
- STRUCT evaluation from exported graph JSON and the exact S1–S11 definitions;
- comparator isolation (only gate evaluator reads it);
- pax check: not tracked, ignored, absent from committed tree/package.

If a discrepancy appears, fix the source defect, not the expectation. Independent verification must rebuild from definitions and raw finite inputs, not parse Java certificate outputs as truth. If exact arithmetic is unavailable for a check, label the check and its scope accurately.

### 11.5 Task records

Every task T3131–T3300 appears exactly once. Each record states:

- ID, title, path and STRUCT component(s);
- closed-enum label, NO_GO sub-label and scope, and `CONDITIONAL_ON[...]` where applicable;
- regime and acceptance level;
- exact mathematical statement, assumptions and tested domain;
- source operation, typed flow and test evidence;
- independent verification;
- typed-graph nodes affected;
- coefficient and selection provenance (`native` / `orbit` / `adopted` / `free`);
- separate Michel, orbit-invariance and selection evidence where relevant;
- exact limitation and next dependency.

Tasks not attempted must say why they ranked lower. Do not fill missing results with expected values or use a proof label for an unverified assertion.

### 11.6 Final deliverables

Commit at least:

- `SESSION71_REPORT_T3131_PLUS.md`, `SESSION71_HANDOFF.md`;
- `TASK3131_PLUS_TASK_RECORDS.json`, `TASK3131_PLUS_BLOCKER_REGISTER.json`, `TASK3131_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK3131_PLUS_STRUCTURAL_SM_REPORT.md` (main deliverable);
- `docs/audit/TASK3131_PLUS_SM_COMPARATOR.json`;
- `docs/audit/TASK3131_PLUS_BASELINE.json`;
- `docs/audit/TASK3131_PLUS_TYPED_GRAPH.json` (+ schema; nine paths; STRUCT tier and 54 N-gates; Java-generated) and generated `.md`;
- `docs/audit/TASK3131_PLUS_EXTENSION_REGISTER.json` (v6) and `docs/audit/TASK3131_PLUS_AUTHOR_DECISION_PACKET.md` (v4);
- `docs/audit/TASK3131_PLUS_MATHEMATICAL_RESULTS.md`, `..._GAP_REGISTER.md`, `..._SCENARIO_MATRIX.json`, `..._PROOF_DEPENDENCIES.json`, `..._VERIFICATION_SUMMARY.json`, `..._SOURCE_MANIFEST.json`;
- `docs/audit/evidence/session71/`, including P1 stack cache manifest and checksums;
- nine `PATH_STATUS.md` files;
- Session71* sources, `ejp-*-71` and `CCDRFinitePath.*-71` operations, `Session71CriticalDerivationTest.java`, `tools/session71/*`;
- master checkpoint, README, SM progress/status and catalogue, edited in place.

`pax_global_header` must be untracked and ignored, absent from the committed tree and excluded from any delivered archive. The upload workflow must delete it before staging.

### 11.7 Completion criteria

Session 71 succeeds scientifically if it delivers as many of the following as mathematics permits:

1. A STRUCT row (S1–S11) for each of P1, P7, P8 and P9, with exact witnesses and comparator isolation.
2. A verdict for each step of E6 → SO(10)×U(1) → U(5) → SM: native, orbit-invariant, Michel-critical only, or X14/other extension proven necessary. The group action, stabilisers and central kernels must be explicit.
3. A decided Higgs count (X15 native, orbit-invariant with actual selection, conditional or proven necessary), plus Yukawa/triplet-coupling basis and full EWSB isotropy.
4. A decided family question on at least the e8/Freudenthal route and one path-native route, with chirality and mirrors computed.
5. P1 X5 route (b) executed and P1 structural obstacles updated.
6. Local gauge fields of g″ realised or obstructed in P7, P8 and P9, with native origin distinguished from imposed links.

`STRUCTURAL_SM_DERIVED(Pk)` is claimed only when S1–S11 are all NATIVE or ORBIT_INVARIANT for that path under the full §0.9 rules, the required orbit type is natively selected where a choice exists, S9 leaves exactly SU(3)c×U(1)em unbroken, S8 has a complete allowed/forbidden interaction inventory, S10 has path-native local gauge fields, and S11 has no unexplained exotics.

Even if a structural gate passes, the physical SM remains `NOT_DERIVED` until the N-gates pass. The final report names the highest-impact structural bottleneck per active path and the exact next task, T3301.

---

**END OF SESSION 71 PROMPT — T3131–T3300 (170 tasks).**
