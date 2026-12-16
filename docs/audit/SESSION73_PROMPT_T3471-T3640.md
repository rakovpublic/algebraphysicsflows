# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 73 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9
## P1 First (Gated); Selector Pairs from Path Data (Peirce Relation, Statistics); Finite Dirac Operator on Jordan-Pair Data and Its Spectral Action; Native Doublet–Triplet Splitting; e8 and the Vector-Likeness Criterion; Native Local Gauge Fields

**Repository:** `https://github.com/rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Previous session:** Session 72 (T3301–T3470), commit `c563872` (parent `7706b2e`)  
**Previous task pointer:** T3471  
**Session 73 task allocation:** **T3471–T3640, exactly 170 tasks**  
**Paths in scope:** P1, P7, P8, P9 (P2–P6 frozen)

**Primary objective — the author's request:** an **algebraic (structural) SM derivation.**

Session 72 established three things:
- a single selector cannot produce g″, so the selection is a **relation between two tripotents**: colinear (Peirce-1, giving g″) or orthogonal (Peirce-0, giving u(4));
- the sign of the P1 Higgs quartic is native;
- the remaining verdicts are UNDERDETERMINED only because the session used **generic potentials with free coefficients**.

The decisive computations were never made:
- the selection relation induced by each path's own data and action;
- the Jordan-pair spectral action;
- a native doublet–triplet mechanism built from the selectors themselves.

Session 73 makes them. It runs P1 first, because the P1 ★ items have been skipped four sessions running.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and derivation session.

- Reconcile Session 72 with the external audit (§1.2).
- **Block B (P1) is gated.** Every ★ task must reach a status other than OPEN before any code for Blocks C–G is written. A ★ task may end BLOCKED_WITH_EXACT_REASON or NO_GO, but it must be attempted.
- Then follow the §0.12 priority order.
- Every unresolved task gets an exact status and reason.

## 0.1 Scientific status

The SM remains **NOT_DERIVED**: STRUCT BLOCKED on all paths, N-gates 0/54, until actual evidence changes. STRUCT never promotes N-gates.

Task-record labels form a **closed enum**:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- `NO_GO` carries a sub-label (`UNDERDETERMINED` / `NO_GO_SCOPED`) and a scope.
- `CONDITIONAL` carries `CONDITIONAL_ON[...]`.
- `UNKNOWN` is not allowed.

**A verdict of UNDERDETERMINED is valid only if the coefficient is shown to be free *after* the path's own action or structure has been applied.** A generic potential with free coefficients does not establish underdetermination. Record such results as OPEN.

## 0.2 Framework architecture

The pipeline is **`Algebra` → builder / registered operations → `MathTool` → typed flow**.

Extend the existing code:
- `Session72Selection`, `Session72Witness`, `Session72P1`, `Session72StructGate`, `Session72TypedGraph`;
- the Session 70–71 Jordan classes;
- `ExceptionalJordanPairAlgebra`;
- `CCDRFinitePathAlgebra`;
- `DAOModuleFlow`.

No parallel engine. Every result needs:
- a registered `*-73` operation;
- a typed flow;
- a focused test;
- a record;
- an independent Python check.

**No hardcoded SM data.** The comparator `docs/audit/TASK3131_PLUS_SM_COMPARATOR.json` is read only by the gate's comparator method. Witnesses are computed natively (`Session72Witness`), and the gate mutation tests are kept.

## 0.3 Path independence

- P1 ↔ P7 interact only via `MAP.CDT_dynamics→P7`.
- SHARED results enter a path only via `MAP.SHARED→Pk`.
- P1 and EJP content are identified only through the proved Block B bridge.

**Path differentiation (audit F10):**
- P7, P8 and P9 count as distinct structural evidence only where their own data (selector carrier, selector-pair relation, statistics, links) enters the gate inputs.
- Identical rows must be reported as one SHARED derivation.

## 0.4 CCDR hard core

The hard core is local asynchronous dimensional reduction, one dimension at a time, with \(\chi_D^{sat}\to1\). No time crystals, oscillating crystallisation or global collapse. No extension modifies it.

## 0.5 Geometric hypotheses

- Hypersphere, compactification and the parent dimension are hypotheses or symbolic.
- 3→2 is a conjectural target.
- The SpatialDimensionBridge contract is binding. It applies to the Block F spatial-dimension family route.

## 0.6 Extension register (v8)

**Author state, unchanged:**
- X1a PROVISIONAL, X3 PROVISIONAL (α > 7/12), X4 ADOPTED.
- NONE: X1b, X2, X5–X9, H1, H2, Y1, X10.*, X12.*, X13, X14, X16.*, X17, X18.*.
- NATIVE_RESOLUTION: X11, X15, X19.

**New candidate entries** (NONE; attack them natively first):
- **X20:** a bosonic W-valued selector carrier, per path.
- **X21:** the Peirce relation of the second selector (V₁ colinear vs V₀ orthogonal), per path.

**Rules:**
- ADOPTED and PROVISIONAL mean CONDITIONAL. The session never changes adoption states.
- **Derive, don't select.**

## 0.7 STRUCT gate (unchanged definition, binding)

- S1–S11 as in Session 71/72, with natively computed witnesses.
- Statuses: NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON / NO_GO / OPEN.
- Gate-definition questions (S9a/S9b; S11 variants; path independence) are author items, evaluated only as labelled scenarios.

## 0.8 Pre-registration: two-commit protocol (binding; audit F2)

1. **Commit 1 (`prereg: …`)** contains only the principle files under `docs/audit/evidence/session73/preregistration/` (inlined in the evidence bundle) and the ledger entries. Each file gives:
   - the functional;
   - the carrier;
   - the coefficient provenance, with the derivation for any native coefficient;
   - the relation data;
   - the tie-break rule;
   - the exact computation.
2. **Commit 2** contains the operations and results. Each selection result cites a ledger hash introduced in a **strict ancestor** commit.
3. **Do not write exploratory probes of the selection outcome before commit 1.** Infrastructure (carriers, invariants) may precede it, but evaluating the competing configurations may not.
4. A principle is never edited after its result is known. Revisions are new entries, and both results are reported.
5. The verifier checks the ancestry, the hashes and the immutability.

## 0.9 Signs, relations, not magnitudes (binding)

- Structural claims may rest on **signs** and **algebraic relations** (Peirce relations, idempotent conditions, orbit types), never on magnitudes.
- A sign is native if it follows from native positivity (fₖ > 0 for f ≥ 0, positivity of the CFS Lagrangian, trace inequalities) or native structure.
- A sign proved only within an approximation's validity domain (e.g. Λ ≫ ‖D_F‖) is recorded as **native, domain-scoped**, with the domain stated exactly.
- A sign that depends on a free ratio after the path action is applied is UNDERDETERMINED, with the exact boundary.

## 0.10 Orbit invariance and Michel (binding)

ORBIT_INVARIANT requires three things:
1. a single orbit;
2. equivariant invariants;
3. a native orbit-type or relation selection.

MICHEL_CRITICAL, ORBIT_INVARIANT and NATIVELY_SELECTED are recorded separately.

## 0.11 Resource-limited verification and delivery (audit F1)

**Budget:**
- **Compile:** one **clean** offline compile, `mvn -o -q -f groupimp/pom.xml clean test-compile`, recorded.
- **Focused Maven run:** one invocation (S73 + S72 + S71 critical tests + catalogue; `AlbertJordanPairExactTest` excluded), under 10 minutes. No source edits between the compile and this run.
- **P1 stack tool:** one standalone run, up to 30 minutes (Block A).
- **Verifier:** one run of `tools/session73/verify_session73.py`.

**Delivery:**
- **ZIP only** (`git archive --format=zip`), never a tar, because that is the source of `pax_global_header` (12 recurrences).
- All verifier inputs are inlined in **`docs/audit/TASK3471_PLUS_EVIDENCE_BUNDLE.json`**, because evidence directories were lost twice.
- The verifier reads the bundle first and the directories second. A missing input is a FAIL, never a crash.

Full suites: `NOT_RUN_RESOURCE_LIMIT`. CI: `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.` Never fabricate results.

## 0.12 Priority order

1. Block A.
2. **Block B (P1, gated).** The ★ tasks:
   - T3486: face Clifford normalisation;
   - T3487: route (b);
   - T3489: relaxed first order;
   - T3490: twisted spectral triple;
   - T3494: P1 ↔ EJP bridge;
   - T3496: trace inequality for the sign of μ².
3. **Block C** (selector pairs from path data) and **Block D** (Jordan-pair Dirac operator and spectral action).
4. **Block E** (doublet–triplet splitting).
5. **Block F** (families; within it, e₈ T3586 first) and **Block G** (S10).
6. Block H (must be done in every case).

---

# 1. BASELINE — RECONCILE BEFORE WORK

## 1.1 Session 72 (`c563872`)

**Overall**
- Records: PAI 55, PCA 6, PARTIAL 20, NO_GO 11, BLOCKED 7, OPEN 71.
- STRUCT BLOCKED on all paths, in both states. N-gates: author 0/0/54, all extensions 0/18/36.
- Typed graph 589 nodes. Catalogue 4160 operations / 144 builders.
- **The P7, P8 and P9 rows are identical** (T3452).

**Gate**
- Witnesses are computed natively. The comparator is used only in `comparator()`. Mutation tests: a tampered witness gives code 2; an empty comparator gives code 3.
- S1–S5, S7 and S9 witnesses match.

**Selection**
- Single field: bounded iff c > −6b; rank 1 for c < 0, rank 2 for c > 0.
- r(e₁) = 1/6, r(e₁+f) = 1/12.
- **No single-field orbit has isotropy g″** (stabilisers 24/21/15 in so(10)).
- Two-field invariants I1–I4: only I3 separates (e₁, e₂) from (e₁, f), with a free coefficient.
- **These are generic potentials, not path actions.**

**P1 spectral action**
- λ = b f₀/2 > 0 (native).
- μ² = e f₀ − 2a f₂Λ² changes sign at Λ² = e f₀/(2a f₂).

**Doublet–triplet**
- (B−L)² is 0 on doublets and 4 on triplets, but it is an operator with no native vev.
- The so(10) portal vanishes on the J0-real carrier and is free on the complex carrier.
- No native triplet mass: S11 NO_GO_SCOPED.

**Real structure:** J0 = κ∘r_u: one complex doublet and one complex triplet.

**Families**
- The 56 is irreducible: no e₇ chiral projector.
- Triality is vector-like.
- Slab index χ = 0.
- e₈ not built.

**S10**
- Bergman links are non-flat but not locally covariant.
- The finite CFS model is locally unitary-invariant, but its spin spaces do not carry the EJP fibre.

**P1**
- The slab spin lift is unique (X19 NATIVE_RESOLUTION).
- Route (b) is blocked on the face Clifford normalisation.
- **Relaxed, twisted and bridge not executed (fourth time).**
- Exact u*(8) ∈ [2.395246, 2.395249]; m = 9 runs out of memory at 6 GB.

**Verification as reported:** compile 2.2 s (up to date); focused 13/13, 49.3 s; stack 11 OK, 172 s; verifier 15/15.

## 1.2 External audit of Session 72 (binding inputs)

**Reproduction:** compile EXIT 0 (20.6 s). Focused Maven **13/13, 49.4 s**. `verify_session72.py` **11/15**. The failures are 0 (pax tracked), 1 (evidence directories absent), 3 (pre-registration files absent) and 11 (P1 stack evidence absent). Every mathematics check passes.

- **F1:** pax tracked (12th time) and evidence lost for the second session running; neither path is ignored. Cause: tar delivery and the upload dropping new directories. Fixed by ZIP delivery and an evidence bundle.
- **F2:** pre-registration happened after exploratory probes, with identical timestamps and the files missing. Fixed by the two-commit protocol.
- **F3:** PR-P7-1, PR-P8-1 and PR-P9-1 were not done, and PR-SH-1 is blocked (no Jordan-pair Dirac operator). The UNDERDETERMINED verdicts come from generic polynomials (§0.1 rule).
- **F4:** the selection is a relation between two tripotents. Under u(5), W = 1 ⊕ 10 ⊕ 5̄. A second selector in V₁ = 10 gives g″; one in V₀ = 5̄ gives u(4). The path data must decide which (P7 edges, P8 causal pairs, P9 kernel).
- **F5:** Spin(10)·U(1) acts on S³¹ with cohomogeneity one, so the frame phase diagram is global.
- **F6:** the selectors lie in the fermionic matter carrier W. A native bosonic W-valued carrier is needed per path (X20).
- **F7:** native doublet–triplet routes:
  - the selector moment map μ(e₁, e₂) ∈ span(Y, B−L, X), with a doublet zero iff μ ∝ B−L;
  - the trilinear with ⟨e₂⟩ pairs the triplet with the (3̄,1) of W, while no state in the 10 pairs with the doublet (missing partner);
  - check Higgs–lepton mixing through 10·5̄·5̄.
- **F8:** the P1 sign of μ² is negative throughout the expansion domain Λ ≫ ‖D_F‖, via e ≤ C‖D_F‖²a.
- **F9:** P1 ★ items skipped four times. Route (b) is blocked only by the normalisation.
- **F10:** the P7, P8 and P9 rows are identical: one SHARED derivation counted three times.
- **F11:** path tags are wrong (T3399, T3400, T3407, T3408, T3441, T3442, Block D routes). The compile was up to date, not clean.
- **F12:** a vector-likeness criterion is within reach. Families need three pair copies or e₈, which is still unbuilt.

## 1.3 Files to re-read

- `SESSION72_REPORT_T3301_PLUS.md`, `SESSION72_HANDOFF.md`, `TASK3301_PLUS_TASK_RECORDS.json`
- `docs/audit/TASK3301_PLUS_{STRUCTURAL_SM_REPORT,MATHEMATICAL_RESULTS,GAP_REGISTER,EXTENSION_REGISTER,AUTHOR_DECISION_PACKET,PREREGISTRATION_LEDGER}`
- `Session72Selection.java`, `Session72Witness.java`, `Session72P1.java`, `Session72StructGate.java`
- `tools/session72/*`
- the Session 63 spinor-transport and Session 67/68 product-triple sources
- External audit `Session72_audit.md`

---

## 1.4 Block map (170 tasks)

| Block | Tasks | Count | Content |
|---|---|---|---|
| A | T3471–T3485 | 15 | Preflight, ZIP delivery + evidence bundle, two-commit pre-registration, record repair (ALL) |
| B | T3486–T3510 | 25 | P1 FIRST (gated, mandatory): route (b), relaxed/twisted, J, H1, P1-EJP bridge, native mu^2 sign in the expansion domain |
| C | T3511–T3540 | 30 | Selector pairs: Peirce relation from path data (P7 edges, P8 causal pairs, P9 kernel), statistics separation, pre-registered principles |
| D | T3541–T3565 | 25 | Finite Dirac operator on Jordan-pair data and its spectral action: signs of I3, c, mu^2; vacuum orientation |
| E | T3566–T3585 | 20 | Doublet-triplet splitting: selector moment map, native trilinear mass matrix, Higgs-lepton mixing, exotic fates |
| F | T3586–T3610 | 25 | Families: e8 + Distler-Garibaldi, vector-likeness criterion, P7 W-valued Kaehler-Dirac tastes, spatial-dimension route |
| G | T3611–T3630 | 20 | S10 local gauge fields: Regge holonomy, reduction-residual links, CFS spin spaces with EJP fibre, X17 item |
| H | T3631–T3640 | 10 | STRUCT + 54 N-gates, records, verification, commit |

---

# 2. BLOCK A — TASKS T3471–T3485 — PREFLIGHT, DELIVERY REPAIR, EVIDENCE BUNDLE, TWO-COMMIT PRE-REGISTRATION
**T3471.** Inspect the live repository: HEAD (expected `c563872`, parent `7706b2e`), cleanliness, author metadata. Record the pointer T3471 and confirm that T3471–T3640 are unused.
**T3472.** AUDIT F1 (pax, 12th) — untrack `pax_global_header`. **Deliver the session as a ZIP (`git archive --format=zip`), never a tar**, because tar archives from `git archive` carry the pax header. Record the delivery command in the handoff and make `check_tree.py` part of the verifier.
**T3473.** AUDIT F1 (evidence, 2nd loss) — create a single top-level evidence bundle `docs/audit/TASK3471_PLUS_EVIDENCE_BUNDLE.json`. It inlines (base64 or text) the compile, focused and stack logs, the P1 stack-cache manifest with SHA-256, the pre-registration files and the isolation grep. Make verifiers read the bundle first and the directories second. Regenerate the lost Session 71/72 evidence into the bundle.
**T3474.** AUDIT F2 — two-commit pre-registration protocol. Commit 1 (`prereg: …`) contains only the principle files and ledger entries. Commit 2 contains the operations and results. The verifier checks that every selection result cites a ledger hash introduced in a **strict ancestor commit**, and that no principle file changed afterwards.
**T3475.** Reproduce the baseline once: compile; `verify_session72.py` (audit: 11/15, with failures 0, 1, 3, 11 all packaging); focused S72 + S71 + catalogue (audit: 13/13 in 49.4 s).
**T3476.** AUDIT F11 — repair the path tags in the Session 72 records and gap register (T3399, T3400 → P7; T3407, T3408 → P7; T3441, T3442 → P9; Block D path routes → their paths). Add a verifier check that the path tag matches the task's path keyword.
**T3477.** Register v8: carry the states unchanged. Add **X20** (bosonic W-valued selector carrier per path, NONE) and **X21** (Peirce relation of the second selector, NONE). Attack both natively first.
**T3478.** Author Decision Packet v6: carry the S9a/S9b and S11 items and X17 forward. Add an item on **whether the EJP paths count as three independent paths** while their STRUCT rows are identical (audit F10).
**T3479.** Run the P1 stack tool once, standalone (≤ 30 min), with the new Block B entries: face Clifford normalisation, relaxed fluctuations, twist, doubled J and the bridge map candidates. Store the results in the evidence bundle.
**T3480.** `Session73CriticalDerivationTest`: fast exact checks only (< 3 min); `AlbertJordanPairExactTest` excluded. Do a **clean** offline compile (`clean test-compile`, recorded) once at the end, not an up-to-date incremental one (audit F11).
**T3481.** Write `docs/audit/TASK3471_PLUS_BASELINE.json`: tips, Session 72 counts, audit F1–F12, the starting STRUCT table and the reproduction.
**T3482.** Starting STRUCT table for P1, P7, P8 and P9, with blockers. Mark explicitly that the P7, P8 and P9 rows are identical and list the gate inputs that are path-independent.
**T3483.** Sign and relation inventory v2: the signs (I3, c, μ², portal) plus the new relation data (the Peirce relation of the selector pair, the statistics carrier), with provenance.
**T3484.** Verifier scaffold `tools/session73/verify_session73.py`: delivery format, evidence bundle, the two-commit pre-registration, comparator isolation, the record enum and path tags. Missing evidence gives a FAIL, never a crash.
**T3485.** Write the Block A summary.

---

# 3. BLOCK B — TASKS T3486–T3510 — P1 FIRST — GATED MANDATORY BLOCK (★ = must reach a non-OPEN status before any code for Blocks C–G is written)
**T3486.** ★ Face Clifford/K-spinor normalisation (the T3417 blocker): implement the explicit normalisation of the face spin transport on the slab, using the unique lift (X19 NATIVE_RESOLUTION, T3416). Exact operation, typed flow and test.
**T3487.** ★ Route (b): the irreducible K-spinor face transport on S_K ⊗ H. Compute the commutant on e₊H and the **taste multiplicity** exactly, and verify independence on two gauge-equivalent lifts.
**T3488.** If one taste: polarisation, KO-6, order zero and first order on the product (X5 natively resolved). If two: NO_GO_SCOPED with its class.
**T3489.** ★ Relaxed first order: count the inner fluctuations ω + JωJ⁻¹ + ω⁽²⁾ on C(V)⊗A_F (local vector components per edge, scalar content per vertex), T = 3, m = 1. This feeds P1 S10.
**T3490.** ★ Twisted spectral triple: an explicit twist ρ compatible with the Kähler–Dirac grading, and twisted first order for C(V)⊗A_F; the resulting local gauge content.
**T3491.** Lattice J on a doubled carrier: order zero, J², the JΓ signs and the KO dimension; reconcile with product KO = 2 mod 8.
**T3492.** Taste–doublet decomposition of Y (16) under M₂(Q(i)), with the H1 ⇔ X5 implication.
**T3493.** H1: the doublet multiplicity on e₊H ⊕ Je₊H under the X5 verdict.
**T3494.** ★ P1 ↔ EJP bridge: search for a structure-preserving map from P1's internal data (A_F, Y = 16, D0, the Majorana blocks, the residual algebra) into W ⊕ A0 with g″, preserving representation, Yukawa and real structure (J0). Construct it or prove the obstruction. Record a MAP node either way.
**T3495.** Bridge consequences: if the bridge exists, transfer only what the MAP proves (which P1 STRUCT components become MAP-supported). If it fails, record the exact invariant that obstructs it.
**T3496.** ★ AUDIT F8 — trace inequality: prove natively that e ≤ C·‖D_F‖²·a (exact C) for the P1 D0 data, where a, e are the Yukawa traces in μ² = e f₀ − 2a f₂Λ².
**T3497.** P1 μ² sign in the expansion domain: pre-register PR-P1-2 (commit 1), then prove that μ² < 0 for all Λ² ≥ (C f₀ / 2f₂)·‖D_F‖², i.e. throughout the heat-kernel validity domain Λ ≫ ‖D_F‖, for any fixed f ≥ 0. Record the sign as native, scoped to the expansion. State exactly what remains outside it.
**T3498.** Spectral-action kinetic signs: the gauge-kinetic and Higgs-kinetic coefficients (positive from f₀ and the traces) for the P1 product. Exact formulae.
**T3499.** EWSB stabiliser of the D0-vacuum direction in the residual algebra (u(1)_em check), given μ² < 0 in the domain.
**T3500.** P1 vacuum orientation: for μ² < 0 and λ > 0 (native), prove that the minimum lies on the doublet orbit (no colour or charge breaking) under each H1 scenario.
**T3501.** X7b structural: a native sign or criterion fixing σ ≠ 0 (pre-registered).
**T3502.** P1 hypercharge lattice (S4): derived, or conventional under X7b.
**T3503.** P1 anomaly traces from the action matrices on the P1 matter carrier under the residual algebra (S5), exactly.
**T3504.** P1 exotic inventory (16 Majorana blocks, 2 Y₊-neutral states, extra doublets, taste partners) with fates.
**T3505.** Domain-wall / taste chirality on the slab (index 0 known): a boundary or wall construction with non-zero index, or a scoped no-go.
**T3506.** Interactions X5–X7a and X6–X7a.
**T3507.** λ₁ final decision: reconstruct the S66 N = 450 configuration, or close the provenance gap permanently as BLOCKED with no further carry-over (third and last time).
**T3508.** Independent Python cross-check: normalisation, route (b) multiplicity on two lifts, relaxed counts, twist checks, J signs, the trace inequality, the μ² domain proof and the bridge map.
**T3509.** P1 STRUCT row S1–S11 with witnesses; decision-packet entries for X5, X6, X7a, X7b, H1, X16.P1, X17, X18.P1.
**T3510.** Block B summary, with per-task timing. A ★ task left OPEN is a session defect and must be reported first in the session report.

---

# 4. BLOCK C — TASKS T3511–T3540 — SELECTOR PAIRS FROM PATH DATA: PEIRCE RELATION, STATISTICS, PRE-REGISTERED SELECTION
**T3511.** AUDIT F5 — prove that Spin(10)·U(1) acts on the unit sphere of W with cohomogeneity one: the orbit space is the interval between the e₁ orbit (stabiliser 25 in k) and the e₁+f orbit (22), with generic stabiliser 16. Conclude that r = F/|x|⁴ ∈ [1/12, 1/6] globally and that the Session 72 frame phase diagram is complete (closes T3333 for a single field).
**T3512.** Peirce decomposition of W relative to a rank-1 tripotent e₁ under g′ = u(5): W = V₂(e₁) ⊕ V₁(e₁) ⊕ V₀(e₁) = 1 ⊕ 10 ⊕ 5̄. Exact construction with the native Jordan triple product.
**T3513.** Two-selector classification: the orbits of g′ (and of the stabiliser group) on the second selector in V₁(e₁) and in V₀(e₁). Prove that stab(e₁, e₂) is g″ = s(u(3)⊕u(2)) for a rank-1 e₂ ∈ V₁ (decomposable in Λ²C⁵) and u(4) for f ∈ V₀. Count all orbit types (by rank in Λ²C⁵), with isotropies.
**T3514.** Two-field invariant ring: give an exact basis of K₀-invariants on W × W up to degree 4, including I1–I4 from Session 72. Prove which invariants separate the V₁ relation from the V₀ relation (Session 72: only I3).
**T3515.** Jordan-pair idempotent route (X21): for idempotent pairs (e⁺, e⁻) ∈ V⁺ × V⁻ and pairs of compatible idempotents, compute the stabilisers in the structure algebra. Decide whether g″ arises from a configuration fixed by **algebraic Jordan-pair relations** (no free coefficient), and which relation (colinear vs orthogonal) it forces.
**T3516.** AUDIT F6 — statistics separation: prove whether each path has a native **bosonic** W-valued carrier for the selectors, separate from the fermionic W-valued matter: P7 vertex data on CDT (geometric), P8 element data on the causal set, P9 frame data in the CFS. Give an exact definition per path, or record X20 as needed.
**T3517.** Fermionic matter carrier per path: the W-valued Kähler–Dirac field on CDT (P7; it shares the operator with Block F), the W-valued causal-set field (P8) and the CFS spin space carrying W (P9, shared with Block G). Typed MAPs between the bosonic and fermionic carriers.
**T3518.** P7 selector pairs from edges: for neighbouring vertex data (xᵢ, xⱼ) with rank-1 xᵢ, compute the Peirce component of xⱼ relative to xᵢ (V₂/V₁/V₀ parts) as an edge observable. The colinear relation is the V₀ part vanishing; the orthogonal relation is the V₁ part vanishing.
**T3519.** P7 CDT edge action: from the native CDT/f₄ selector term (Session 70–71) evaluated on edge pairs, derive the coefficient multiplying the V₁ and V₀ Peirce norms with its sign. Pre-register PR-P7-2 (commit 1) before evaluation.
**T3520.** Compute PR-P7-2 on [3,2], [3,3] and [4,3]: the edge-relation minimiser (colinear / orthogonal / mixed), the orbit count and the stabiliser of the selected configuration. Verdict for X21 on P7 and the P7 S1 input.
**T3521.** P8 selector pairs from causal pairs: the Peirce relation for causally related element data. Derive the BD-weighted action on the V₁ and V₀ norms with native BD coefficients. Pre-register PR-P8-2.
**T3522.** Compute PR-P8-2 on chain4, diamond, antichain3, chain5, 2+2 and one larger poset: the minimiser relation and orbit count. Verdict for X21 on P8.
**T3523.** P9 selector pairs from the kernel: in the finite CFS model, the relation between the frame data at x and y induced by the kernel P(x, y). The CFS Lagrangian evaluated on colinear vs orthogonal pairs, using its native positivity. Pre-register PR-P9-2.
**T3524.** Compute PR-P9-2: the minimising relation on finite CFS configurations (N = 2, 3, 4). Verdict for X21 on P9.
**T3525.** Sequential-selection principle (CCDR hard core, pre-registered PR-SEQ): local asynchronous reduction, one step at a time; after e₁ is selected, the next selection acts on the **interface** of the selected sector. Formalise 'interface' natively (candidate: V₁(e₁), the only Peirce space coupling V₂ and V₀ in the triple product), pre-register, then compute which relation it forces.
**T3526.** Competing principle (pre-registered PR-MIN): minimal symmetry reduction per step (u(5) → u(4) removes 9 generators; → g″ removes 13). Compute it. **Report both PR-SEQ and PR-MIN regardless of which yields the SM.**
**T3527.** Pati–Salam branch: construct the so(6)⊕so(4)-type configuration and evaluate every pre-registered principle on it.
**T3528.** Complete enumeration of the isotropy types reachable from pairs (and triples) of W selectors; include every type in every principle's comparison.
**T3529.** Second-order stability: the Hessian on the normal space at each selected pair configuration (true minimum versus saddle).
**T3530.** Michel versus minimum for all Michel-critical pair orbits.
**T3531.** Hierarchy of steps: whether the principles order E₆ → SO(10)×U(1) → U(5) → SM by relation data alone.
**T3532.** Path differentiation (audit F10): show exactly which gate inputs now depend on P7, P8 or P9 data (selector carrier, relation source, statistics). If none, record it as the reason the rows stay identical.
**T3533.** Falsification watch: a pre-registered principle selecting u(4), Pati–Salam or a colour-breaking configuration is reported prominently as a structural falsification for that path.
**T3534.** Independent Python cross-check: cohomogeneity one, the Peirce decomposition, two-selector orbits and isotropies, the invariant ring, the idempotent stabilisers and the path pair actions.
**T3535.** Coincidence table: agreement or disagreement between PR-P7-2, PR-P8-2, PR-P9-2, PR-SEQ and PR-MIN; no averaging.
**T3536.** X20 and X21 verdicts per path.
**T3537.** STRUCT S1–S5, S7 and S8 re-evaluation per path.
**T3538.** Typed-graph update: selector-carrier, statistics and relation nodes per path; MAP.SHARED→Pk requirements.
**T3539.** Author-decision consequences if X21 stays UNDERDETERMINED on some path.
**T3540.** Block C summary.

---

# 5. BLOCK D — TASKS T3541–T3565 — FINITE DIRAC OPERATOR ON JORDAN-PAIR DATA AND ITS SPECTRAL ACTION (UNBLOCK PR-SH-1)
**T3541.** Construct a finite Dirac-type operator D_EJP natively: on H_F = W ⊕ W* (plus the A0-carrier where required), with off-diagonal blocks given by the native trilinear W × W × A0 (the unique so(10) Yukawa) evaluated on the Higgs h ∈ A0 and the selector data. Exact matrices over Q(i).
**T3542.** Axioms: self-adjointness; grading from the pair (V⁺/V⁻); a real structure from J0 and the pair involution; the KO-dimension signs; order zero and first order with respect to the native algebra. Exact verification or a scoped failure.
**T3543.** Inner fluctuations of D_EJP: identify which fluctuation fields are A0-valued (Higgs) and which are selector-valued. Typed MAP to the Session 71/72 carriers.
**T3544.** Pre-register PR-SH-1 (commit 1): the spectral action Tr f(D²/Λ²) with f ≥ 0, expanded to fourth order; coefficients f₀, f₂, f₄ > 0 natively; magnitudes free.
**T3545.** Compute Tr D², Tr D⁴ exactly as polynomials in (h, e₁, e₂). Extract the induced coefficients of I1–I4 (two-selector), of c (single-field quartic), of μ² and λ (Higgs), and of the mixed terms.
**T3546.** Sign of the induced I3 coefficient: native (fixed by f₄ > 0 and trace positivity), or UNDERDETERMINED with its exact ratio boundary. Verdict for X21 on the SHARED carrier (entering the paths via MAP).
**T3547.** Sign of the induced c: native, or UNDERDETERMINED with its boundary. Verdict for X14 on the SHARED carrier.
**T3548.** Induced μ² for the A0 Higgs: sign in the expansion domain (the F8 method with the EJP traces). Verdict for S9 existence on the SHARED carrier.
**T3549.** Vacuum orientation: for the induced potential, prove that the A0 minimum lies on the doublet orbit (stabiliser su(3)⊕u(1)_em) and not on a triplet or mixed direction, from the exact invariant values.
**T3550.** Joint minimisation over (h, e₁, e₂) of the induced potential: an exact stationary-point classification; can electroweak and chain breaking coexist?
**T3551.** Hessians at the joint minimum: true minimum versus saddle; Goldstone count against the broken generators (21, 13, 3).
**T3552.** Uniqueness of D_EJP: classify all native D satisfying the axioms (dimension of the moduli). If there is more than one, run the sign analysis over the whole moduli and record UNDERDETERMINED regions.
**T3553.** Comparison with P1: the structure of the P1 and EJP Higgs coefficients (coincidence only, unless the Block B bridge exists).
**T3554.** Higher orders: whether the f₆ term can change any fourth-order sign within the expansion domain (exact bound).
**T3555.** Independent Python cross-check: D_EJP matrices, the axioms, Tr D² and Tr D⁴ polynomials, the induced coefficients, the signs and the stationary points.
**T3556.** Typed-graph update: PR-SH-1 nodes, the induced signs feeding X14, X21 (SHARED) and S9.
**T3557.** Falsification watch: an induced potential selecting u(4) or a colour-breaking vacuum is reported prominently.
**T3558.** STRUCT S1, S2 and S9 re-evaluation (SHARED inputs per path).
**T3559.** Decision consequences for X18 per path if signs remain UNDERDETERMINED.
**T3560.** Statistics consistency: D_EJP acts on the fermionic carrier while the selector and Higgs enter as bosonic fluctuations. Check consistency with the Block C statistics separation.
**T3561.** Order-one obstruction analysis: if first order fails, give the exact violating terms and test the relaxed or twisted variants (shared method with Block B).
**T3562.** Real-structure compatibility: J0 on A0 versus the induced J on H_F; prove compatibility or record a scoped obstruction.
**T3563.** Literature anchors as labels only (Chamseddine–Connes–Marcolli; Boyle–Farnsworth for Jordan geometries), with exact correspondence to what was implemented.
**T3564.** Author-facing summary table: which signs are native, which are domain-scoped and which are free.
**T3565.** Block D summary.

---

# 6. BLOCK E — TASKS T3566–T3585 — DOUBLET–TRIPLET SPLITTING FROM NATIVE SELECTOR COUPLINGS, EXOTIC FATES
**T3566.** Moment map: compute μ(e₁), μ(e₂) and μ(e₁, e₂) ∈ so(10) ⊕ u(1) for the selected pair natively. Prove that they lie in the centraliser of g″, i.e. span(Y, B−L, X), and give the exact coefficients as functions of |e₁| and |e₂|.
**T3567.** Quadratic portal A0†μ(s)²A0: exact eigenvalues on H, H̃, T and T̄. Find the condition for doublet masslessness (μ ∝ B−L). Decide whether it is native (forced by a relation from Block C or D) or a tuning (ratio condition). Pre-register PR-DT-2.
**T3568.** Native trilinear mass matrix: with ⟨e₁⟩ and ⟨e₂⟩ inserted into W × W × A0, compute the exact bilinear mixing between the A0 components and the W components under g″. Prove whether the triplet pairs with the (3̄,1) of W while no state pairs with the doublet (missing-partner pattern).
**T3569.** Higgs–lepton mixing check: under ⟨e₂⟩ ∈ (1,1), compute the 10·5̄·5̄-type mixing between the A0 doublet and L. If present, record its consequences (statistics: a bosonic Higgs mixing with fermionic L requires separate carriers, cf. Block C) and whether the Block C statistics separation removes it.
**T3570.** Combined A0 mass matrix (portal plus trilinear) with the Block D induced signs: the structural triplet fate (massive / massless / tuned) and the doublet fate. Verdict for S11 triplet fate per path.
**T3571.** Proton (S11): given the triplet fate, re-evaluate the B-violating couplings QQT and QLT̄ structurally; list any dimension-4 B or L violation from the Higgs–lepton mixing.
**T3572.** Broken-generator table: the g″ quantum numbers of the 21, 13 and 3 broken generators and their fates (eaten; Goldstone count matches).
**T3573.** A0 charges: electric charges of all A0 components from the native isotropy.
**T3574.** Yukawa Clebsch–Gordan: decompose the unique so(10) Yukawa into the 9 g″ monomials. Derive the structural relations at the so(10) point and how breaking relaxes them.
**T3575.** Triplet Yukawas: the ratios of QQT and QLT̄ to the doublet Yukawas from the same invariant.
**T3576.** M_{3,2}(C) explicit basis isomorphism on all basis triples, and the group-level automorphism group of the triple (Z₅ / Z₆ reconciliation).
**T3577.** Group-level stabiliser of the selected flag: its component group and faithful image on W ⊕ A0. Certify (SU(3)×SU(2)×U(1))/Z₆ at group level (S2).
**T3578.** Variety of 6-dim colinear subtriples: dimension, U(5)-orbit structure and relation to X21.
**T3579.** e₆ and e₇ under g′ with exact centre: every su(5)-adjoint component and every potential extra selector carrier.
**T3580.** Neutral-singlet Majorana: which native selector coupling supplies the ν^c Majorana term (structural, with sign).
**T3581.** Remaining real forms: the hermitian-triple involution V⁺ → V⁻ on A0 and the h₂(O) restriction; consistency with J0.
**T3582.** Exotic inventory (S11), complete: every non-SM state with its fate (eaten / native mass with sign / tuned / unexplained).
**T3583.** Independent Python cross-check: moment maps, portal eigenvalues, the trilinear mass matrix, the Higgs–lepton mixing, the broken-generator table, the Yukawa CG decomposition and the flag group.
**T3584.** STRUCT S2, S8 and S11 evidence per path; typed-graph update.
**T3585.** Block E summary.

---

# 7. BLOCK F — TASKS T3586–T3610 — THREE GENERATIONS: e8, VECTOR-LIKENESS CRITERION, PATH TASTE AND DIMENSION ROUTES
**T3586.** Build the 5-graded algebra g = C ⊕ 56 ⊕ (e₇⊕C) ⊕ 56 ⊕ C from the native Freudenthal triple (Session 71/72). Verify dim 248 and the Jacobi identity (exact sparse; sampled, then exhaustive where feasible). **This task has been deferred twice and has priority within Block F.**
**T3587.** Killing form and real form of the constructed e₈ (compact or split, natively).
**T3588.** Centraliser of the native e₆ in e₈: prove it is su(3), and give the decomposition (78,1) ⊕ (1,8) ⊕ (27,3) ⊕ (27̄,3̄).
**T3589.** Family content on e₈: restrict to so(10)⊕u(1) and g″. Count W-copies and conjugate copies exactly.
**T3590.** Distler–Garibaldi test, computed: for the native e₈, decide whether any embedding of g″ ⊕ (a Lorentz-type sl(2,C) from native data) gives chiral three-family content. Report the computed obstruction.
**T3591.** Chirality rescue via path gradings: whether the e₈ grading degree, P7's κ or P8's causal order projects out the 27̄ copies on the finite carriers.
**T3592.** AUDIT F12 — vector-likeness criterion: prove that if a native antilinear involution on a carrier commutes with the gauge algebra, the content is vector-like. Apply it to every Session 70–73 carrier, and prove that chirality comes only from the pair grading V⁺ ≠ V⁻.
**T3593.** Consequence: three families require three **pair copies** (three independent V⁺ carriers related by a native family symmetry) or e₈. Formalise the requirement as a typed criterion.
**T3594.** P7 W-valued Kähler–Dirac operator (deferred twice): implement the CDT-transported Kähler–Dirac operator on W-valued Whitney cochains, as an operation (shared with Block C's fermionic carrier).
**T3595.** P7 tastes: the zero modes and taste structure of the W-valued Kähler–Dirac operator on CDT slabs (S³ × I) and on T³ × I. The taste count in 4D (4) and on 3D slices; whether a 3 + 1 split arises from the spatial/temporal split of 1-forms.
**T3596.** P7 spatial-dimension route (hypothesis-scoped, SpatialDimensionBridge contract): test whether the three spatial 1-form components of a W-valued field form three g″-isomorphic W copies with an S₃ / SO(3) family symmetry, exact on [3,2]. Record the consequence of the CCDR 3→2 reduction for the family count (structural only).
**T3597.** P8 order-native multiplicity: exact tests on small posets for W-copy multiplicity.
**T3598.** P9 N = 3 CFS minimiser route: three-frame configurations on OP² and their W-copies with S₃ symmetry.
**T3599.** Trinification route: su(3)³ ⊂ e₆ from the frame natively; 27 = (3,3̄,1) ⊕ (1,3,3̄) ⊕ (3̄,1,3); test for family structure.
**T3600.** Rank-3 route: prove or refute that the Albert rank 3 yields three independent g″-isomorphic W copies in any native representation.
**T3601.** DVT gauge subalgebra: the subalgebra of f₄ and e₆ preserving the colour splitting, compared with g″ and su(3)_c ⊕ su(3)_family.
**T3602.** Order-3 outer triality automorphism implemented (Session 72 had only the local triples); its action on the three off-diagonal sectors.
**T3603.** Family-number integrality: for every route, the family number as a native invariant. Is 3 forced, or an input?
**T3604.** Anomalies for every candidate three-family content, including extra states.
**T3605.** Mirror and vector-like accounting per route, with native pairing masses where they exist.
**T3606.** Family symmetry and the Yukawa space for every surviving route; generation mixing (structural).
**T3607.** Independent Python cross-check: e₈ Jacobi sample, centraliser, (27,3) restriction, the vector-likeness criterion on all carriers, P7 Kähler–Dirac zero modes and taste counts, and the trinification decomposition.
**T3608.** X16 verdicts per path, with scope.
**T3609.** STRUCT S6 per path; typed-graph update.
**T3610.** Block F summary: the best family candidate and its exact obstruction.

---

# 8. BLOCK G — TASKS T3611–T3630 — NATIVE LOCAL GAUGE FIELDS (S10)
**T3611.** P7 Regge spin-connection holonomy: compute the native parallel transport (Spin(4) / SO(4)) around hinges from the CDT edge data on [3,2] and [3,3]. Prove it is non-flat (deficit angles) and locally covariant.
**T3612.** P7 graviweak map: decide whether a native homomorphism so(4) = su(2)⊕su(2) → so(10) (the so(4) of so(6)⊕so(4)), compatible with the chain, exists from EJP data. If so, the Regge holonomy induces su(2)_L ⊕ su(2)_R links. Give the construction or obstruction.
**T3613.** P7 colour and u(1) from geometry: expected obstruction (the frame group is only so(4)). Compute it.
**T3614.** P7 reduction-residual links (CCDR-native): define the local asynchronous one-dimension reduction on a CDT vertex star. The edges along the reduced direction leave holonomies on the reduced complex. Construct the map explicitly and test independence from vertex data and non-flatness.
**T3615.** P7 gauge algebra of reduction-residual links: the structure group, compared exactly with g″.
**T3616.** P7 edge-frame transport (follow-up to the T3409 Bergman no-go): replace the vertex-built Bergman links by transports between the selector frames at the two ends of an edge (built from the Block C pair data). Test local covariance under the stabiliser by construction, and non-flatness.
**T3617.** P9 CFS spin spaces carrying the EJP fibre (unblocks T3404): build finite CFS models whose spin spaces S_x carry W (plus A0 data), with the local unitary freedom. Prove invariance of the CFS action under the local group.
**T3618.** P9 polar-decomposition connection: the kernel-induced transport S_x → S_y from the closed chain. Test non-flatness and identify the local algebra after restricting to the selected flag stabiliser (via MAP to g″).
**T3619.** P8 kernel or Green-operator induced transport on causal sets with W-fibres: non-flatness and covariance on small posets.
**T3620.** P8 covariant finite-difference operator with independent transport: pair-morphism or derivation properties.
**T3621.** P7 plaquette action for each native non-flat candidate: a gauge-invariant holonomy action with symbolic coefficients.
**T3622.** P7 link Higgs mechanism: broken-generator link components absorbed by the selector fields (count).
**T3623.** Kaluza–Klein isometry route (symbolic compact candidates, hypothesis-scoped): the isometry algebra and the chirality obstruction (index on the internal space).
**T3624.** Independence ranks: for every candidate, the rank of the map from native data to link holonomies, compared with the X17 count.
**T3625.** P1 local gauge fields from the Block B relaxed and twisted results.
**T3626.** X17 decision item updated with all native attempts; minimal form unchanged unless a native route succeeds.
**T3627.** Independent Python cross-check: Regge holonomies, the graviweak map, reduction-residual rank, edge-frame covariance, CFS local invariance with the EJP fibre, polar connection non-flatness and independence ranks.
**T3628.** STRUCT S10 per path.
**T3629.** Typed-graph update for all S10 nodes.
**T3630.** Block G summary.

---

# 9. BLOCK H — TASKS T3631–T3640 — STRUCT AND N-GATES, RECORDS, VERIFICATION, COMMIT
**T3631.** Evaluate STRUCT (unchanged definition) for all nine paths in the author state and the all-extensions counterfactual, plus the labelled gate-definition scenarios. N-gates unchanged in method.
**T3632.** Minimum STRUCT repair sets per path. Explicit statement of whether the P7, P8 and P9 rows now differ, and why.
**T3633.** Regenerate the typed graph from Java (`docs/audit/TASK3471_PLUS_TYPED_GRAPH.json` + schema + `.md`), the nine PATH_STATUS files and the proof dependencies. Python re-propagation must be identical.
**T3634.** Finalise register v8 and Decision Packet v6 (X17, X18, X20, X21, the path-independence item), with adoption states unchanged.
**T3635.** Write `docs/audit/TASK3471_PLUS_STRUCTURAL_SM_REPORT.md` (main deliverable), `…_MATHEMATICAL_RESULTS.md`, `…_GAP_REGISTER.md`, `…_SCENARIO_MATRIX.json`, `…_PREREGISTRATION_LEDGER.json` and `…_EVIDENCE_BUNDLE.json`.
**T3636.** Write `TASK3471_PLUS_TASK_RECORDS.json` (T3471–T3640 exactly once, closed enum, correct path tags, STRUCT tags, pre-registration hash and ancestor commit), `…_BLOCKER_REGISTER.json` and `…_FALSIFICATIONS.json`.
**T3637.** One **clean** offline compile, recorded. Then one focused Maven run (`Session73CriticalDerivationTest` + `Session72CriticalDerivationTest` + `Session71CriticalDerivationTest` + catalogue; Albert exhaustive excluded), under 10 minutes. No source edits in between.
**T3638.** One run of `tools/session73/verify_session73.py` (delivery, evidence bundle, two-commit pre-registration, path tags, all cross-checks, STRUCT recomputation). Registration, catalogue and coverage checks. Write `…_VERIFICATION_SUMMARY.json` and `…_SOURCE_MANIFEST.json` (CI_NOT_RUN — Co-Scientist cannot launch CI in this session.).
**T3639.** Edit in place the master checkpoint, README, SM progress/status and catalogue. Write `SESSION73_REPORT_T3471_PLUS.md` and `SESSION73_HANDOFF.md`: the Block B ★ outcomes first, then the STRUCT table, the selector-relation verdicts, the D_EJP signs, the triplet fate, families and S10.
**T3640.** `git diff --check`. Make the pre-registration commit(s) and the result commit. **Deliver as a ZIP** containing the evidence bundle; confirm that `pax_global_header` is absent. Next pointer T3641, with the exact next task.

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

- `Session73CriticalDerivationTest` exercises every new operation through registered typed flows and finishes in under 3 minutes.
- `tools/session73/verify_session73.py` is independent of the Java outputs. It checks:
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

Every task T3641–T3640 appears exactly once. Each record carries:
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
- `SESSION73_REPORT_T3301_PLUS.md` and `SESSION73_HANDOFF.md`;
- `TASK3471_PLUS_TASK_RECORDS.json`, `TASK3471_PLUS_BLOCKER_REGISTER.json` and `TASK3471_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK3471_PLUS_STRUCTURAL_SM_REPORT.md` (**main deliverable**);
- `docs/audit/TASK3471_PLUS_PREREGISTRATION_LEDGER.json` plus `docs/audit/evidence/session73/preregistration/*.md`;
- `docs/audit/TASK3471_PLUS_{BASELINE,TYPED_GRAPH(+schema,.md),EXTENSION_REGISTER,AUTHOR_DECISION_PACKET,MATHEMATICAL_RESULTS,GAP_REGISTER,SCENARIO_MATRIX,PROOF_DEPENDENCIES,VERIFICATION_SUMMARY,SOURCE_MANIFEST}`;
- **`docs/audit/evidence/session71/` (restored) and `docs/audit/evidence/session73/`**, including the P1 stack cache with its SHA-256 manifest;
- the nine `PATH_STATUS.md` files;
- the `Session73*` sources, the `*-73` operations, `Session73CriticalDerivationTest.java`, `tools/session73/*` and `tools/hooks/pre-commit`;
- the master checkpoint, README, SM progress/status and catalogue, edited in place.

`pax_global_header` must be untracked. The upload must include every evidence directory.

## 10.7 Completion criteria

Session 73 succeeds scientifically if it delivers as many of the following as the mathematics permits:

1. Pre-registered, native-sign verdicts for X14, X10.P7/P8/P9 and S9 vacuum existence, from at least the P9 CFS, P7 CDT and EJP spectral actions, with exact boundaries where a sign is not native.
2. A decided triplet fate: a native Dimopoulos–Wilczek-type mass, or an exact obstruction.
3. A decided S10 status per path: a native non-flat link route, or a minimal X17 decision item.
4. The e₈ family route decided with a computed chirality test, plus at least one of the triality / DVT / trinification routes decided.
5. The P1 ★ minimum executed: spin-lift H¹, the route (b) taste count, relaxed and twisted first order, and the P1 ↔ EJP bridge verdict.
6. Updated STRUCT rows for P1, P7, P8 and P9, with the minimum repair sets.

**STRUCTURAL_SM_DERIVED(Pk) is claimed only when S1–S11 are all NATIVE or ORBIT_INVARIANT for that path, with every selection pre-registered and no unexplained exotics. The physical SM stays NOT_DERIVED until the N-gates pass.**

The report names the highest-impact structural bottleneck per active path and the exact next task, T3641.
