# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 74 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9
## Line-in-Cone Selection (Pure-Spinor Cone, Decomposable Lines, Point + Line = g″, PL Interpolation); Gated Deferred Items (P7 W-Valued Kähler–Dirac, S10); Statistics-Consistent Spectral Triple; Doublet–Triplet with Correct Statistics; P1 Bridge over a Field Extension

**Repository:** `https://github.com/rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Previous session:** Session 73 (T3471–T3640), commit `f2a210e` (parent `c563872`)  
**Previous task pointer:** T3641  
**Session 74 task allocation:** **T3641–T3810, exactly 170 tasks**  
**Paths in scope:** P1, P7, P8, P9 (P2–P6 frozen)

**Primary objective — the author's request:** an **algebraic (structural) SM derivation.**

Session 73 showed that **every energy-type principle selects the orthogonal relation, u(4)**, and that only the posited interface rule PR-SEQ gives g″. The external audit locates the reasons:
- **Positive overlap functionals cannot select an intermediate relation** (a general lemma).
- **Two Session 73 results used a statistics-inconsistent operator:** the D_EJP spectral-action result put the Higgs carrier A0 inside the fermion space, and the trilinear "masses" are boson–fermion Yukawa couplings.

The audit also supplies a coefficient-free candidate (classical, Cartan):
- for a pure spinor e₁, **e₁ + t·y stays in the rank-1 cone for all t iff y ∈ V₁(e₁) is decomposable**;
- **the stabiliser of such a point + line is exactly g″**;
- the configuration is a single orbit, since U(5) is transitive on Gr(2,5);
- on **P7**, rank-1 vertex data with **Whitney (piecewise-linear) interpolation** force this relation on every edge.

**Session 74 tests this on P7, P8 and P9 with pre-registration.** It also forces the three-times-deferred P7 W-valued Kähler–Dirac operator and the twice-deferred S10 constructions through a gate, repairs the statistics, and tests the P1 bridge over a field extension.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and derivation session.

- Reconcile Session 73 with the external audit (§1.2), including the re-scoping of the Session 73 results listed in Block A.
- **Block B is gated.** Every ★ task must reach a status other than OPEN before any code for Blocks C–G is written. This is the mechanism that worked for P1 in Session 73.
- Then follow the §0.12 priority order.
- Every unresolved task gets an exact status and reason.

## 0.1 Scientific status

The SM remains **NOT_DERIVED**: STRUCT BLOCKED on all paths, N-gates 0/54, until actual evidence changes. STRUCT never promotes N-gates.

Task-record labels form a **closed enum**:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- `NO_GO` carries a sub-label (`UNDERDETERMINED` / `NO_GO_SCOPED`) and a scope.
- `CONDITIONAL` carries `CONDITIONAL_ON[...]`.
- `UNKNOWN` is not allowed.

**Rules on verdicts:**
- `FALSIFIED` always carries the exact functional and scope tested. A falsification of one principle is never a falsification of the path.
- UNDERDETERMINED is valid only after the path's own action or structure has been applied.

## 0.2 Framework architecture

The pipeline is **`Algebra` → builder / registered operations → `MathTool` → typed flow**.

Extend the existing code:
- `Session73Selection`, `Session73Pairs`, `Session73E8`, `Session73P1`, `Session73StructGate`, `Session73TypedGraph`;
- the Session 70–72 Jordan classes;
- `ExceptionalJordanPairAlgebra`;
- `CCDRFinitePathAlgebra`;
- `DAOModuleFlow`.

No parallel engine. Every result needs:
- a registered `*-74` operation;
- a typed flow;
- a focused test;
- a record;
- an independent Python check.

**No hardcoded SM data.** The comparator is read only by the gate's comparator method. Witnesses are native, and the mutation tests are kept.

## 0.3 Path independence and differentiation

- P1 ↔ P7 interact only via `MAP.CDT_dynamics→P7`.
- SHARED results enter a path only via `MAP.SHARED→Pk`.
- P1 and EJP content are identified only through a proved bridge (Block G).
- P7, P8 and P9 count as distinct evidence only where their own data enters the gate inputs: the cone constraint, interpolation, the fermionic carrier and the links.

## 0.4 CCDR hard core

The hard core is local asynchronous dimensional reduction, one dimension at a time, with \(\chi_D^{sat}\to1\). No time crystals, oscillating crystallisation or global collapse. No extension modifies it.

## 0.5 Geometric hypotheses

- Hypersphere, compactification and the parent dimension are hypotheses or symbolic.
- 3→2 is a conjectural target.
- The SpatialDimensionBridge contract binds the "three lines" family route.

## 0.6 Extension register (v9)

**Author state, unchanged:**
- X1a PROVISIONAL, X3 PROVISIONAL (α > 7/12), X4 ADOPTED.
- NONE: X1b, X2, X5–X9, H1, H2, Y1, X10.*, X12.*, X13, X14, X16.*, X17, X18.*, X20.*, X21.*.
- NATIVE_RESOLUTION: X11, X15, X19.

**New candidate entries** (NONE; attack them natively first):
- **X22.Pk:** a rank-1 cone constraint on the bosonic W-valued data.
- **X23.Pk:** an interpolation rule along edges/pairs.
- **X24:** a field extension for the P1 bridge.

**Rules:**
- The session never changes adoption states.
- **Derive, don't select.**

## 0.7 STRUCT gate (unchanged definition, binding)

- S1–S11 as in Sessions 71–73, with native witnesses.
- Statuses: NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON / NO_GO / OPEN.
- Gate-definition questions are labelled author scenarios only.

## 0.8 Pre-registration and delivery (binding; audit G2)

**Pre-registration:**
- Use the two-commit protocol of Session 73. Commit 1, `prereg: …`, contains only the principle files and ledger entries. Commit 2 contains the results, which cite hashes from a strict ancestor.
- **Do not evaluate any competing configuration before commit 1.**

**Delivery:**
- **`git bundle create session74.bundle f2a210e..HEAD`** (primary). The bundle preserves the ancestry and contains no pax header.
- A ZIP is the fallback.
- The author imports with `git fetch session74.bundle HEAD:session74`.

**Verification:** the verifier checks ancestry in the bundle. After a squash it reports `ANCESTRY_UNVERIFIABLE_AFTER_SQUASH`.

## 0.9 Signs, relations, constraints — not magnitudes (binding)

- Structural claims may rest on signs, algebraic relations and **incidence/cone constraints**, never on magnitudes.
- A constraint is native only if the path's own definitions imply it (e.g. rank-1 labels by definition, Whitney interpolation as the path's field extension). Otherwise it is an X22/X23 candidate.
- **A principle proposed with knowledge of the target relation carries weight only if derived from path structure.** This applies to PR-SEQ and the line-in-cone principle alike: record the provenance in the pre-registration.

## 0.10 Statistics (new, binding; audit G3/G4)

- Every carrier carries a statistics tag: **bosonic** (selectors, Higgs, links) or **fermionic** (matter).
- A finite Dirac operator acts only on fermionic H_F. The Higgs arises as a fluctuation or a bosonic parameter.
- Boson–fermion bilinears are couplings, never masses.
- A result that violates this is at most `SCOPED[statistics-inconsistent]` and does not feed STRUCT.

## 0.11 Orbit invariance and Michel (binding)

ORBIT_INVARIANT requires three things:
1. a single orbit;
2. equivariant invariants;
3. a native orbit-type or relation selection.

MICHEL_CRITICAL, ORBIT_INVARIANT and NATIVELY_SELECTED are recorded separately.

## 0.12 Resource-limited verification and priority

**Budget:**
- **Compile:** one clean offline compile, recorded.
- **Focused Maven run:** one invocation (S74, S73, S72 and S71 critical tests + catalogue; `AlbertJordanPairExactTest` excluded), under 10 minutes. No edits between the compile and this run.
- **P1 stack tool:** one standalone run (≤ 30 min).
- **Verifier:** one run of `tools/session74/verify_session74.py`.

Full suites: `NOT_RUN_RESOURCE_LIMIT`. CI: `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.` Never fabricate results.

**Priority:**
1. Block A (including the re-scoping).
2. **Block B, gated.** The ★ tasks:
   - T3656, T3657: the P7 W-valued Kähler–Dirac operator and its properties;
   - T3660: Regge holonomy;
   - T3662: reduction-residual links;
   - T3664: edge-frame transport;
   - T3666: CFS spin spaces carrying W.
3. **Block C** (line-in-cone; core tasks T3681–T3688 first).
4. **Block D** (statistics-consistent spectral triple) and **Block E** (doublet–triplet).
5. **Block F** (families) and **Block G** (P1 consolidation, P7/P8/P9 rows).
6. Block H (must be done in every case).

---

# 1. BASELINE — RECONCILE BEFORE WORK

## 1.1 Session 73 (`f2a210e`)

**Overall**
- Records: PAI 51, PCA 35, PARTIAL 16, NO_GO 15, BLOCKED 8, FALSIFIED 6, CONDITIONAL 3, OPEN 36.
- STRUCT BLOCKED on all paths. N-gates 0/54.
- Typed graph 691 nodes / 1200 edges. Catalogue 4180 operations / 144 builders.

**P1**
- Face normalisation: 45/45 faces, 40/40 hinges.
- **Route (b): two tastes**, so X5 is not native.
- Relaxed first order: 150 edge one-forms. The twist fails on 165 entries.
- J: KO 6, reconciled with product KO 2.
- Y has one complex doublet.
- **Bridge obstructed: square class −3 vs −1.**
- **μ² < 0 throughout the heat-kernel domain (C_Y = 6).**
- Kinetic signs positive.
- EWSB stabiliser su(3) + u(1)_em + u(1)_{B−L}.
- Vacuum on the doublet orbit.
- X7b: no native sign.
- Anomalies vanish.
- λ₁ closed as BLOCKED.

**Selection**
- Cohomogeneity one.
- Peirce (1, 10, 5).
- Pair isotropies 12 / 16 / 11 / 7.
- Nine invariants; only I3 separates.
- Both the idempotent configurations are coefficient-free.
- Pati–Salam is unreachable from W.
- **Energy principles select orthogonal:** PR-MIN; PR-P8-3 (σ₈ = +1); PR-P9-3 (N = 2; mixtures at N = 3, 4); PR-SH-1.
- **P7 UNDERDETERMINED:** frustrated strips give mixed minimisers.
- **PR-SEQ gives g″.**

**D_EJP**
- dim 52, with H_F = W ⊕ W* ⊕ A0 (+ conjugates).
- I3 → orthogonal; c → rank 2; μ² < 0 in the domain; orientation tie (doublet vs real triplet).
- **Statistics-inconsistent (audit G3).**

**Doublet–triplet**
- The moment-map portal anti-splits (T massless, doublets massive).
- The trilinear "masses" are boson–fermion couplings (G4).

**Families**
- e₈ = E8(−24) from the FTS, with (27,3) ⊕ (27̄,3̄): vector-like.
- Vector-likeness lemma proved.
- **P7 W-valued Kähler–Dirac not built (third deferral).**

**S10:** **Block G not attempted (second time).**

**Verification as reported:** clean compile 20.3 s; focused 20/20, 240 s; P1 stack 18 OK, 414 s; verifier 11/11.

## 1.2 External audit of Session 73 (binding inputs)

**Reproduction:** clean compile EXIT 0 (62.7 s). Focused Maven **20/20, 112 s**. `verify_session73.py` **9/11**: check 0 fails (pax, 13th) and check 3 fails (the prereg commit was lost in the upload squash). The evidence bundle, restored evidence, cache hashes and path tags all pass.

- **G1:** pax tracked (13th).
- **G2:** the upload squash destroys the pre-registration ancestry. Fixed by `git bundle` delivery.
- **G3:** D_EJP puts A0 in H_F. A bosonic W-selector cannot enter a W ⊕ W* Dirac operator linearly, because 16³ has no invariant. PR-SH-1, the c → rank-2 sign and the orientation tie are re-scoped.
- **G4:** the trilinear mass matrix and Higgs–lepton mixing are boson–fermion couplings, not masses.
- **G5:** positive overlap functionals select orthogonal (β > 0) or identical (β < 0), never colinear: a general lemma. P9's FALSIFIED rests on N = 2 only.
- **G6:** PR-SEQ was proposed knowing V₁ ↔ g″. It carries weight only if derived.
- **G7 (key):** the line-in-cone theorem. For pure e₁, e₁ + t·y is pure for all t iff y ∈ V₁(e₁) is decomposable (lines through a point of OG(5,10) ↔ Gr(2,5)); orthogonal y gives rank 2. The stabiliser of the point + line is g″, and U(5) is transitive on Gr(2,5). On P7, rank-1 vertex data with PL interpolation force colinear-decomposable edges. Smooth gradients do not (generic rank 4), so the PL structure selects.
- **G8:** P1 bridge: square classes −3 vs −1. Test over Q(i, √3).
- **G9:** the P7 W-valued Kähler–Dirac operator (three deferrals) and S10 (two) need gating.
- **G10:** the Session 73 P1 gate worked.

## 1.3 Files to re-read

- `SESSION73_REPORT_T3471_PLUS.md`, `SESSION73_HANDOFF.md`, `TASK3471_PLUS_TASK_RECORDS.json`
- `docs/audit/TASK3471_PLUS_{STRUCTURAL_SM_REPORT,MATHEMATICAL_RESULTS,GAP_REGISTER,EXTENSION_REGISTER,AUTHOR_DECISION_PACKET,PREREGISTRATION_LEDGER,EVIDENCE_BUNDLE}`
- `docs/audit/evidence/session73/preregistration/*`
- `Session73Selection.java`, `Session73Pairs.java`, `Session73E8.java`, `Session73P1.java`
- the Session 63/68 Whitney-cochain sources
- `tools/session73/*`
- External audit `Session73_audit.md`

---

## 1.4 Block map (170 tasks)

| Block | Tasks | Count | Content |
|---|---|---|---|
| A | T3641–T3655 | 15 | Preflight, git-bundle delivery (history + no pax), register v9, falsification re-scoping (ALL) |
| B | T3656–T3680 | 25 | GATED deferred items: P7 W-valued Kaehler-Dirac operator (3rd deferral), S10 core constructions (2nd deferral) |
| C | T3681–T3710 | 30 | Line-in-cone selection: pure-spinor cone, lines <-> decomposable V1, point+line stabiliser = g'', PL interpolation on P7, kernel analogue on P9 |
| D | T3711–T3730 | 20 | Statistics-consistent spectral triple: fermionic H_F, order-zero algebra, Higgs as fluctuation, re-scoped PR-SH-1 |
| E | T3731–T3750 | 20 | Doublet-triplet with statistics: scalar-only mass operators, joint Peirce carrier of A0, Yukawa CG, proton, exotics |
| F | T3751–T3770 | 20 | Families: P7 tastes, three lines in the cone (spatial-dimension route), e8 Lorentz search, trinification |
| G | T3771–T3795 | 25 | P1 consolidation (field-extension bridge, two tastes, relaxed first order item) + P7/P8/P9 rows and scoping |
| H | T3796–T3810 | 15 | STRUCT + 54 N-gates, records, verification, commit |

---

# 2. BLOCK A — TASKS T3641–T3655 — PREFLIGHT, HISTORY-PRESERVING DELIVERY, REGISTER v9, FALSIFICATION RE-SCOPING
**T3641.** Inspect the live repository: HEAD (expected `f2a210e`, parent `c563872`), cleanliness, author metadata. Record the pointer T3641 and confirm that T3641–T3810 are unused.
**T3642.** AUDIT G1/G2 — delivery: produce **`git bundle create session74.bundle f2a210e..HEAD`**, which preserves the pre-registration commits and contains no pax header, plus a ZIP as fallback. Write the author's import command (`git fetch session74.bundle HEAD:session74 && git merge --ff-only session74`) into the handoff. Untrack `pax_global_header` (13th).
**T3643.** Make verifier check 3 bundle-aware: verify the prereg → result ancestry inside the bundle. If only the squashed upload is present, report `ANCESTRY_UNVERIFIABLE_AFTER_SQUASH` (a FAIL with a reason) instead of a bare FAIL.
**T3644.** Reproduce the baseline once: clean compile; `verify_session73.py` (audit: 9/11, with checks 0 and 3 failing); focused S73 + S72 + S71 + catalogue (audit: 20/20, 112 s).
**T3645.** AUDIT G3/G4 — re-scope the Session 73 Block D/E results produced on the statistics-inconsistent H_F (A0 inside the fermion space): T3546 (I3 → orthogonal), T3547 (c → rank 2), T3549 (orientation tie), T3557, T3568 and T3569 become `SCOPED[H_F ∋ A0]`. Keep the records, add the scope, and recompute the gate inputs that depended on them.
**T3646.** AUDIT G5 — re-scope T3524 (P9 FALSIFIED) to N = 2, recording that N = 3 and 4 give forced mixtures. Re-scope T3522 (P8) to link/BD functionals with σ₈ = +1. A FALSIFIED label applies only to the exact functional and scope tested.
**T3647.** Register v9: carry the states unchanged. Add **X22.Pk** (the rank-1 cone constraint on bosonic W-valued vertex/element/frame data), **X23.Pk** (an interpolation rule along edges/pairs), and **X24** (a field extension for the P1 bridge). All NONE; attack them natively first.
**T3648.** Author Decision Packet v7: carry the S9a/S9b, S11, X17 and path-independence items forward. Add (i) the relaxed first-order condition on P1 (dropping first order is an author-level choice, T3625); (ii) the provenance of PR-SEQ (proposed by the audit knowing V₁ ↔ g″; weight only if derived, Block C).
**T3649.** Run the P1 stack tool once (≤ 30 min) with the Block G entries (field-extension bridge, domain-wall candidates). Store the results in the evidence bundle.
**T3650.** `Session74CriticalDerivationTest`: fast exact checks only (< 3 min). Plan the clean compile and the single focused run (Block H).
**T3651.** Write `docs/audit/TASK3641_PLUS_BASELINE.json`: tips, Session 73 counts, audit G1–G10, the re-scoped records and the starting STRUCT table.
**T3652.** Starting STRUCT table for P1, P7, P8 and P9 after the re-scoping, with blockers.
**T3653.** Inventory v3: every sign, relation and constraint entering S1–S11, with provenance and statistics status (bosonic / fermionic / mixed-invalid).
**T3654.** Verifier scaffold `tools/session74/verify_session74.py`: delivery (bundle / ZIP, no pax), evidence bundle, ancestry, comparator isolation, the record enum, path tags, and statistics tags on every carrier.
**T3655.** Write the Block A summary.

---

# 3. BLOCK B — TASKS T3656–T3680 — GATED DEFERRED ITEMS (★ = must reach a non-OPEN status before any code for Blocks C–G is written)
**T3656.** ★ P7 W-valued Kähler–Dirac operator (third deferral): implement the CDT-transported Kähler–Dirac operator on W-valued Whitney cochains as a registered operation with a typed flow; exact matrices on [3,2] and the S³ × I slab.
**T3657.** ★ Properties: self-adjointness, the Kähler–Dirac grading, the fermionic statistics tag and the action of the native so(10)⊕u(1) on the W factor. This is the fermionic W-carrier for P7 (Block C/D statistics).
**T3658.** P7 Kähler–Dirac zero modes and taste structure on S³ × I and T³ × I: the taste count in 4D and on 3D slices; whether a 3 + 1 split arises from the spatial/temporal split of 1-forms.
**T3659.** P7 Kähler–Dirac with background W-valued selector field (bosonic, Block C configuration): the induced fermion spectrum's dependence on the edge relation (colinear vs orthogonal), exact on [3,2].
**T3660.** ★ P7 Regge spin-connection holonomy: native parallel transport (Spin(4) / SO(4)) around hinges from the CDT edge data on [3,2] and [3,3]; non-flatness (deficit angles) and local covariance.
**T3661.** P7 graviweak map: a native homomorphism so(4) → so(10) compatible with the chain (the so(4) of so(6)⊕so(4)), or an exact obstruction. Note: Session 73 T3527 showed Pati–Salam is unreachable by W selectors. Record the consequence for this map.
**T3662.** ★ P7 reduction-residual links: define the local asynchronous one-dimension reduction on a CDT vertex star. The edges along the reduced direction leave holonomies on the reduced complex. Construct the map, and test independence from vertex data and non-flatness.
**T3663.** P7 reduction-residual structure group, compared exactly with g″.
**T3664.** ★ P7 edge-frame transport: transports between the selector data at the two ends of each edge, built from the Block C line-in-cone configuration (the line span{xᵢ, xⱼ} defines a native identification). Test local covariance under the stabiliser by construction, and non-flatness around triangles.
**T3665.** Gauge algebra of the edge-frame transport: identify its holonomy algebra with g″ (or not) on [3,2] and [3,3].
**T3666.** ★ P9 CFS spin spaces carrying W: finite CFS models whose spin spaces carry the W fibre (fermionic), with local unitary freedom; invariance of the CFS action under the local group.
**T3667.** P9 polar-decomposition connection from the kernel: non-flatness and the local algebra after restriction to the selected stabiliser (MAP to g″).
**T3668.** P8 kernel- or Green-operator-induced transport on causal sets with W-fibres: non-flatness and covariance on small posets.
**T3669.** P7 plaquette action for each non-flat native candidate (gauge-invariant holonomy action, symbolic coefficients).
**T3670.** P7 link Higgs mechanism: broken-generator link components absorbed by the selector fields (count; Goldstones 21, 13, 3).
**T3671.** Independence ranks for every S10 candidate versus the X17 count.
**T3672.** X17 item updated with every native attempt.
**T3673.** Kaluza–Klein isometry route (symbolic, hypothesis-scoped): isometry algebra and chirality index for candidate internal spaces.
**T3674.** P1 local gauge content: the relaxed first-order one-forms (T3489) as an author item; no further P1 S10 work unless an item is adopted.
**T3675.** Independent Python cross-check: the P7 Kähler–Dirac matrices and zero modes, Regge holonomies, reduction-residual rank, edge-frame covariance, CFS fibre invariance and independence ranks.
**T3676.** STRUCT S10 per path.
**T3677.** Families input: export the P7 taste data to Block F.
**T3678.** Typed-graph update: fermionic-carrier nodes (P7, P9) and S10 nodes.
**T3679.** Timing record per ★ task.
**T3680.** Block B summary: every ★ task outcome. A ★ task left OPEN is a session defect, reported first.

---

# 4. BLOCK C — TASKS T3681–T3710 — LINE-IN-CONE SELECTION: PURE-SPINOR CONE, DECOMPOSABLE V₁ LINES, POINT + LINE = g″ (CORE)
**T3681.** Prove natively that the rank-1 cone of W (the bi-Cayley triple) is the pure-spinor cone: the image of Cartan's map ψ = exp(ω)·|0⟩ (with ω ∈ Λ²C⁵) and its closure; its dimension (11) and quadratic equations (the 10 vector bilinears q(ψ) = 0). Give exact equations in the native basis.
**T3682.** Lines through a point: prove that for pure e₁, e₁ + t·y is pure for all t iff y ∈ V₂(e₁) ⊕ V₁(e₁) with the V₁ part **decomposable** (rank 2 in Λ²C⁵), and that orthogonal y ∈ V₀(e₁) gives a rank-2 element (the e₁+f orbit). Exact proof and a computer-assisted check on the quadrangle labels and random rational samples.
**T3683.** The variety of lines through e₁ is Gr(2,5) (dim 6). Prove U(5) transitivity on it, so the point + line configuration is a **single orbit**.
**T3684.** Stabiliser of the point + line (e₁, [e₂]) with e₂ ∈ V₁ decomposable: prove it equals g″ = s(u(3)⊕u(2)) (dim 12) in k, at algebra and group level (with the Z₆).
**T3685.** Linear subspaces of the pure-spinor cone: classify the projective planes and 3-spaces and the maximal P⁴s (two families) through e₁; give their stabilisers. Determine which configurations a triangle (2-simplex) of Whitney-interpolated rank-1 data must span.
**T3686.** Stabilisers of the plane configurations (e₁; plane in the cone) and of the flags (point ⊂ line ⊂ plane). Compare every isotropy with g″ (11, 7, … from Session 73 T3513).
**T3687.** Pre-register (commit 1) **PR-P7-LIN**. Principle: P7 vertex data are rank-1 (X22.P7) and the W-valued field is Whitney (piecewise-linearly) interpolated (X23.P7), with the rank-1 constraint required along every edge (and, as variant B, every triangle). Coefficient-free. Selection: the set of admissible edge relations and the stabiliser of the local configuration.
**T3688.** Compute PR-P7-LIN (commit 2): the admissible edge relations (identical / colinear-decomposable / excluded: orthogonal, rank-4 colinear). Verdict on X21.P7, with the stabiliser of the configuration.
**T3689.** Variant B (triangles): with rank-1 required on whole 2-simplices, compute the admissible triangle configurations (planes in the cone) and the local stabiliser at a vertex. Does it equal g″, or something smaller?
**T3690.** Nativeness of X22.P7: prove or refute that P7's vertex data are rank-1 by the path's own definition (Session 70 rank-one idempotent labels, CDT selector). If not native, state the minimal constraint needed.
**T3691.** Nativeness of X23.P7: prove or refute that Whitney interpolation is P7's native field extension (Session 63/68 Whitney cochains; the W-valued Kähler–Dirac operator of Block B uses it). Compare with geodesic interpolation on the cone, which would allow every relation, and give the exact consequence.
**T3692.** CCDR one-dimension-at-a-time: at each vertex, the active reduction direction selects one edge. Formalise 'the local configuration = vertex value + the line along the active edge', and prove whether this yields g″ per vertex (orbit-invariant).
**T3693.** Global consistency on strips: on [3,2], [3,3] and [4,3], enumerate rank-1 vertex assignments from a finite rational sample of the cone, satisfying PR-P7-LIN on every edge (exact). Count the configurations and orbits, and the stabiliser of the whole configuration versus the per-vertex stabiliser.
**T3694.** Smooth-limit contrast: prove that the gradient of a smooth rank-1 field is an arbitrary tangent vector in V₁ (generic rank 4, isotropy 11 or 7), so **the PL structure is what forces decomposability**. Record the dependence on discreteness explicitly.
**T3695.** Pre-register **PR-P9-LIN**: the CFS analogue. Frames are rank-1 (minimal idempotents). The kernel P(x, y) induces the relation; require the 'kernel line' (the span of the two frame data, or the image of the closed chain) to stay in the cone. State the exact operator before computing.
**T3696.** Compute PR-P9-LIN for N = 2, 3, 4. Verdict on X21.P9 under this principle, alongside the Session 73 energy result (scoped to N = 2).
**T3697.** Pre-register **PR-P8-LIN**: causal sets have no interpolation. State whether any order-native interpolation exists (e.g. along chains / intervals). If none, the expected verdict is 'no line principle', and P8 stays under its energy result.
**T3698.** Compute PR-P8-LIN on the Session 73 posets. Verdict on X21.P8.
**T3699.** Derive PR-SEQ (audit G6): prove that V₁(e₁) is the tangent space to the rank-1 orbit at e₁ (V₁ plus the phase), and that the 'interface' rule follows from line-in-cone. Record whether PR-SEQ is now **derived** (on which path) or still a posited principle.
**T3700.** Positive-overlap lemma (audit G5): prove in general that a functional Σ w·τ(xᵢ, xⱼ) with τ ≥ 0, w > 0, and τ = 0 exactly on orthogonal pairs (τ maximal on identical pairs) is minimised by orthogonal relations where the graph allows, and by identical values for w < 0. Hence **no positive overlap functional selects colinear**. Apply it to PR-MIN, P7 τ_A/τ_B, P8 BD and P9 L_A/L_B.
**T3701.** Frustration theorem: the bi-Cayley pair has rank 2, so no three mutually orthogonal rank-1 tripotents exist. Prove that triangulated complexes therefore frustrate all-orthogonal configurations, and identify the Session 73 'mixed' minimisers as frustration-forced. Compare with PR-P7-LIN, which is frustration-free if colinear triangles exist (verify).
**T3702.** Michel and orbit status of the point + line configuration: Michel-critical, ORBIT_INVARIANT (single orbit) and NATIVELY_SELECTED (if PR-P7-LIN is native). Record each separately.
**T3703.** Isotropy of the full chain under line-in-cone: e₆ → so(10)⊕u(1) (rank-1 point in the Albert/OP² carrier) → u(5) (pure-spinor point) → g″ (point + line). Prove each step is a cone/incidence condition, with no coefficient.
**T3704.** Falsification watch: if PR-P7-LIN admits orthogonal or rank-4 relations, or its local stabiliser is not g″, record it prominently. The same applies to PR-P9-LIN.
**T3705.** Independent Python cross-check (Fock model Λ^even C⁵): pure-spinor equations, the line criterion, Gr(2,5) transitivity, point + line stabiliser, plane classification, strip enumerations and the positive-overlap lemma instances.
**T3706.** Verdicts X21.Pk, X22.Pk and X23.Pk per path, with the statistics tag (bosonic carrier) and the dependence on the Block B fermionic carrier.
**T3707.** STRUCT S1–S5, S7 and S8 re-evaluation per path. P7 can now differ from P8 and P9 (audit F10).
**T3708.** Typed-graph update: cone, line, interpolation and PL-dependence nodes; MAP.SHARED→Pk.
**T3709.** Author-decision consequences: if X22 or X23 is not native on P7, state the minimal adoption and what it buys (S1–S5 ORBIT_INVARIANT?).
**T3710.** Block C summary.

---

# 5. BLOCK D — TASKS T3711–T3730 — STATISTICS-CONSISTENT FINITE SPECTRAL TRIPLE ON JORDAN-PAIR DATA (REPAIR OF PR-SH-1)
**T3711.** Fermionic H_F: define H_F from fermionic carriers only (W ⊕ W* with the pair grading, plus any native fermionic singlets). Prove that A0 is not in H_F. Statistics tags on every block.
**T3712.** Native algebra A_F acting on H_F: construct it from the Jordan-pair structure (e.g. the associative envelope of the stabiliser data, or the algebra generated by the Peirce projectors of the selected configuration). Prove the order-zero condition [a, Jb*J⁻¹] = 0 (closes T3542/T3543).
**T3713.** Real structure J on H_F from the pair involution and J0; the KO-dimension signs.
**T3714.** D_F from the native Yukawa: the unique so(10) trilinear W × W × A0, evaluated on a **bosonic** Higgs h ∈ A0, as the off-diagonal block. First-order condition with respect to A_F (exact, or the violating terms).
**T3715.** Selector coupling theorem: prove that 16 ⊗ 16 ⊗ 16 has no so(10) invariant, so a bosonic W-valued selector cannot enter a W ⊕ W* Dirac operator linearly. Classify the lowest-order native couplings of the selectors to fermion bilinears (e.g. through 16 ⊗ 16̄ ⊗ adjoint after breaking) and conclude where the selector potential must come from (path geometry, Block C).
**T3716.** Inner fluctuations: compute Σ a[D_F, b] (+ J-conjugate). Identify the Higgs as a fluctuation and its carrier (A0, or a subspace). Typed MAP to the Session 71–73 A0 carrier.
**T3717.** Pre-register **PR-SH-2** (commit 1): Tr f(D_A²/Λ²), f ≥ 0, fourth order, for the fluctuated D_A on the fermionic H_F.
**T3718.** Compute PR-SH-2: the Higgs μ² (sign in the expansion domain, F8 method) and λ; the vacuum orientation (doublet vs triplet), exact.
**T3719.** Orientation: decide whether the Session 73 doublet/real-triplet tie survives in the statistics-consistent triple. If it does, compute the sixth-order (f₆) term and the J0-reality constraint as tie-breakers, with native signs.
**T3720.** Hessian and Goldstone check at the Higgs minimum (3 eaten).
**T3721.** Uniqueness: the moduli of native (A_F, H_F, D_F, J) satisfying the axioms. Run the sign analysis over the whole moduli.
**T3722.** Comparison with the re-scoped Session 73 D_EJP results: state exactly which conclusions change.
**T3723.** Higher-order bound: f₆ cannot flip the fourth-order signs inside the domain (exact).
**T3724.** Independent Python cross-check: the H_F blocks, order zero, first order, fluctuation content, Tr D² and Tr D⁴ polynomials, signs and orientation.
**T3725.** Typed-graph update: SHARED.spectral_triple74 nodes feeding S7, S8 and S9 via MAP.
**T3726.** STRUCT S7, S8 and S9 re-evaluation per path.
**T3727.** Literature anchors as labels only (Chamseddine–Connes–Marcolli; Boyle–Farnsworth), with exact correspondence.
**T3728.** Falsification watch: a colour-breaking vacuum in the statistics-consistent triple is reported prominently.
**T3729.** X18 consequences per path after the repair.
**T3730.** Block D summary.

---

# 6. BLOCK E — TASKS T3731–T3750 — DOUBLET–TRIPLET SPLITTING WITH CORRECT STATISTICS; S11
**T3731.** Reclassify the Session 73 Block E results: the trilinear 'mass matrix' (T3568) and the Higgs–lepton 'mixing' (T3569) are boson–fermion Yukawa-type couplings, not masses (audit G4). Record the corrected S11 inputs.
**T3732.** Scalar-only mass operators on A0 for the line-in-cone configuration (e₁, [e₂]): enumerate every native bosonic quadratic operator (moment-map portal, Casimirs of the chain algebras, Peirce operators of e₁ and e₂ acting on A0 through the Albert embedding). Exact eigenvalues on H, H̃, T and T̄.
**T3733.** Joint Peirce decomposition of A0 relative to the selected point + line (and to E22): pre-register **PR-DT-3** (commit 1). Principle: the Higgs carrier is the joint Peirce component of A0 compatible with the selected configuration. Compute whether the doublet is an entire joint Peirce space, with the triplet in a different one: a native carrier selection that removes the triplets without masses.
**T3734.** If PR-DT-3 succeeds: prove that the selection is orbit-invariant and statistics-consistent, and record the S11 triplet fate as 'not in the Higgs carrier'. If it fails, give the exact joint Peirce dimensions.
**T3735.** Moment-map portal on the point + line configuration (re-run of T3567 with the line-in-cone configuration): whether the anti-splitting persists.
**T3736.** Combined scalar mass operator (portal + Casimirs + Peirce), with signs from PR-SH-2 where available: the triplet fate verdict per path.
**T3737.** Yukawa Clebsch–Gordan decomposition (deferred three times): decompose the unique so(10) Yukawa into the 9 g″ monomials; the structural relations at the so(10) point.
**T3738.** Triplet Yukawas: QQT and QLT̄ ratios to the doublet Yukawas from the same invariant.
**T3739.** Proton (S11): structural B-violation from the triplet couplings given the triplet fate; dimension-4 B or L violation from the corrected boson–fermion couplings.
**T3740.** Group-level stabiliser of the selected point + line: its component group and faithful image on W ⊕ A0. Certify (SU(3)×SU(2)×U(1))/Z₆ (S2).
**T3741.** M_{3,2}(C) explicit isomorphism on all basis triples, and the triple's automorphism group (Z₅ / Z₆).
**T3742.** Variety of 6-dim colinear subtriples: relation to the lines in the cone (Gr(2,5)).
**T3743.** Neutral-singlet Majorana: which native bosonic selector coupling supplies the ν^c Majorana term (statistics-consistent).
**T3744.** e₆ and e₇ under g′ with exact centre: every potential extra selector carrier.
**T3745.** Remaining real forms: the V⁺ → V⁻ involution on A0 and the h₂(O) restriction; consistency with J0.
**T3746.** Exotic inventory (S11), complete, with statistics tags and fates.
**T3747.** Independent Python cross-check: scalar operators, joint Peirce dimensions, the portal on point + line, Yukawa CG, the flag group and M_{3,2}(C).
**T3748.** STRUCT S2, S8 and S11 per path.
**T3749.** Typed-graph update for all Block E nodes.
**T3750.** Block E summary.

---

# 7. BLOCK F — TASKS T3751–T3770 — THREE GENERATIONS: P7 TASTES, THREE LINES IN THE CONE, e8 COMPLETION
**T3751.** P7 taste route (input from Block B): whether the W-valued Kähler–Dirac tastes yield three g″-isomorphic chiral W copies on any native slab topology; the exact taste count and its chirality.
**T3752.** Three lines in the cone (spatial-dimension route, hypothesis-scoped, SpatialDimensionBridge contract): at a vertex with three spatial edge directions, PR-P7-LIN gives three decomposable lines through e₁. Classify the triples of lines (spanning a plane in the cone, or not) and their stabilisers. Test whether an S₃ / SO(3) family symmetry acts natively.
**T3753.** Family content on three lines: whether the three line directions define three W-copies (or three copies of the 10 ⊂ W) with a native family symmetry. Count chirality with the vector-likeness lemma.
**T3754.** CCDR 3 → 2 consequence (structural, hypothesis-scoped): how the line count changes under the reduction.
**T3755.** P8 order-native multiplicity: exact tests on small posets.
**T3756.** P9 N = 3 CFS minimiser route under PR-P9-LIN: three frames with S₃ symmetry and their W-copies.
**T3757.** e₈ Distler–Garibaldi completion: run the sl(2,C) Lorentz-embedding search natively for E8(−24) with the native e₆ ⊕ su(3), and report the computed obstruction (Session 73 had only the H-balance).
**T3758.** e₈ exhaustive Jacobi on a basis (or a certified sparse scheme) if the budget allows; otherwise record the timing.
**T3759.** e₈ mirror pairing: native pairing masses for the 27̄ copies (structural).
**T3760.** Trinification su(3)³ ⊂ e₆ from the frame; the 27 decomposition and any family structure.
**T3761.** Rank-3 route: three independent g″-isomorphic W copies from Albert rank 3 in any native representation (prove or refute).
**T3762.** DVT gauge subalgebra of f₄ and e₆ preserving the colour splitting.
**T3763.** Order-3 outer triality automorphism implemented; its action on the off-diagonal sectors.
**T3764.** Family-number integrality per route.
**T3765.** Anomalies for every candidate three-family content, including extra states.
**T3766.** Family symmetry and the Yukawa space for every surviving route.
**T3767.** Independent Python cross-check: taste counts, triples of lines and their stabilisers, the e₈ Lorentz search, trinification and triality.
**T3768.** X16 verdicts per path.
**T3769.** STRUCT S6 per path; typed-graph update.
**T3770.** Block F summary.

---

# 8. BLOCK G — TASKS T3771–T3795 — P1 CONSOLIDATION AND P7/P8/P9 ROWS
**T3771.** P1 bridge over a field extension (audit G8): pre-register PR-P1-BR2. Test whether a structure-preserving P1 → EJP map exists over Q(i, √3), where the square classes −3 and −1 both become trivialisable. Decide whether the extension is native (Eisenstein / Z₆ structure in P1 and S2) or X24.
**T3772.** If the bridge exists over the extension: transfer only what the MAP proves. Record which P1 components become MAP-supported, and whether P1 can serve as the dynamics for the EJP content.
**T3773.** P1 two tastes (T3487): the taste-partner doublet's fate; the exact H1 consequence (two doublets without X5); S7 on P1.
**T3774.** P1 domain-wall / boundary operator: construct a native boundary condition breaking the Kähler–Dirac grading on the slab (or prove none exists); the index.
**T3775.** P1 relaxed first order as an author item: the gauge content (150 one-forms) and STRUCT consequences if adopted, evaluated as a labelled scenario only.
**T3776.** P1 m = 9 certificate with a streamed catalogue (OutOfMemoryError at 6 GB in Session 72): a memory-bounded implementation, or the exact requirement.
**T3777.** P1 role statement: what P1 contributes structurally after Sessions 72–73 (μ² domain-scoped sign, doublet orientation, KO reconciliation), and what it cannot (X5, families, S10 without items).
**T3778.** P1 STRUCT row and the decision-packet entries (X5, X6, X7a, X7b, H1, X16.P1, X17, X18.P1, X24).
**T3779.** P1 Python cross-check: the bridge over the extension, the boundary operator and the m = 9 bound.
**T3780.** P7 assembled structural content on [3,2] and [3,3]: bosonic rank-1 vertex field (PR-P7-LIN), the fermionic W-valued Kähler–Dirac field (Block B), links (Block B S10), the Higgs carrier (Block D/E), all through MAPs.
**T3781.** P7 κ as time reversal: chirality of the W-valued Kähler–Dirac field relative to the time orientation.
**T3782.** P7 asynchronous reduction compatibility: the line-in-cone selection along the active direction commutes with the reduction and with the link construction.
**T3783.** P7 exotics with fates.
**T3784.** P7 STRUCT row.
**T3785.** P8: after PR-P8-LIN and the re-scoped energy result, the P8 S1 status (FALSIFIED scoped, or UNDERDETERMINED). State honestly whether P8 can support g″ at all.
**T3786.** P8 sprinkling stability (if the budget allows) for any positive P8 result; otherwise record the timing.
**T3787.** P8 exotics; P8 STRUCT row.
**T3788.** P9: frame + unit → the selected point + line, natively from a CFS minimiser (closes T3278).
**T3789.** P9 CFS minimisers N = 5, 6 under PR-P9-LIN (one size beyond).
**T3790.** P9 exotics; P9 STRUCT row.
**T3791.** Cross-path comparison: P7, P8 and P9 rows side by side, with each difference traced to path data (audit F10 satisfied or not).
**T3792.** Coincidence table P1 vs EJP (only via the proved bridge).
**T3793.** Independent Python cross-check for Block G.
**T3794.** Typed-graph update for P1, P7, P8 and P9.
**T3795.** Block G summary.

---

# 9. BLOCK H — TASKS T3796–T3810 — STRUCT AND N-GATES, RECORDS, VERIFICATION, DELIVERY
**T3796.** Evaluate STRUCT (unchanged definition) for all nine paths in the author state and the all-extensions counterfactual, plus the labelled gate-definition scenarios. N-gates unchanged in method.
**T3797.** Minimum STRUCT repair sets per path. State explicitly which extensions (X17, X20, X22, X23, …) separate each path from STRUCTURAL_SM_DERIVED.
**T3798.** Regenerate the typed graph from Java (`docs/audit/TASK3641_PLUS_TYPED_GRAPH.json` + schema + `.md`), the nine PATH_STATUS files and the proof dependencies. Python re-propagation identical.
**T3799.** Finalise register v9 and Decision Packet v7, with adoption states unchanged.
**T3800.** Write `docs/audit/TASK3641_PLUS_STRUCTURAL_SM_REPORT.md` (main deliverable), led by the line-in-cone verdicts and the re-scoped falsifications.
**T3801.** Write `docs/audit/TASK3641_PLUS_MATHEMATICAL_RESULTS.md`, `…_GAP_REGISTER.md`, `…_SCENARIO_MATRIX.json`, `…_PREREGISTRATION_LEDGER.json` and `…_EVIDENCE_BUNDLE.json`.
**T3802.** Write `TASK3641_PLUS_TASK_RECORDS.json` (T3641–T3810 exactly once, closed enum, path, STRUCT, statistics and scope tags, pre-registration hash and ancestor commit), `…_BLOCKER_REGISTER.json` and `…_FALSIFICATIONS.json` (with scopes).
**T3803.** One clean offline compile, recorded.
**T3804.** One focused Maven run (`Session74CriticalDerivationTest` + the S73, S72 and S71 critical tests + catalogue; Albert exhaustive excluded), under 10 minutes. No source edits in between.
**T3805.** One run of `tools/session74/verify_session74.py` (delivery, bundle ancestry, evidence, statistics tags, all cross-checks, STRUCT recomputation).
**T3806.** Registration, catalogue and coverage checks. Write `…_VERIFICATION_SUMMARY.json` and `…_SOURCE_MANIFEST.json` (CI_NOT_RUN — Co-Scientist cannot launch CI in this session.).
**T3807.** Edit in place the master checkpoint, README, SM progress/status and catalogue.
**T3808.** Write `SESSION74_REPORT_T3641_PLUS.md` and `SESSION74_HANDOFF.md`: the Block B ★ outcomes first, then the line-in-cone verdict per path, the statistics-consistent spectral triple, the triplet fate, families, S10 and the P1 bridge.
**T3809.** `git diff --check`. Make the pre-registration commit(s) and the result commit.
**T3810.** Deliver `session74.bundle` (primary) and a ZIP (fallback), and confirm that `pax_global_header` is absent. Next pointer T3811, with the exact next task.

---

---

# 10. IMPLEMENTATION RULES FOR ALL 170 TASKS

## 10.1 Deliver actual mathematics

For every task, aim for one of:
- a proof;
- an exact certificate;
- an independent verification;
- a counterexample;
- a proven underdetermination (after the path action is applied, §0.1);
- a scoped no-go;
- a precise conditional statement.

**Extend every finite test one size beyond the last positive case.**

## 10.2 Structural discipline

- Every record carries its correct path tag (verifier-checked) and the STRUCT components it affects.
- SHARED results enter paths only via MAP nodes. The comparator is read only by the gate's comparator method.
- **Every selection result cites a pre-registration hash from a strict ancestor commit (§0.8).**
- Signs and algebraic relations may be native; magnitudes never enter STRUCT.
- **Statistics:** a selector or Higgs vev must live on a bosonic carrier and matter on a fermionic carrier. Any result that uses one carrier for both must say so and is at most CONDITIONAL_ON[X20].
- The STRUCT gate definition is unchanged.

## 10.3 Mandatory directions

Each of the following must yield an implementation, exact result, counterexample or explicit blocker:
- **Block A:** bundle delivery; the bundle-aware ancestry check; re-scoping of the statistics-inconsistent and over-broad falsifications.
- **Block B ★ (gated):** the P7 W-valued Kähler–Dirac operator; Regge holonomy; reduction-residual links; edge-frame transport; CFS spin spaces carrying W.
- **Block C:** the pure-spinor cone; the line criterion; Gr(2,5) transitivity; point + line stabiliser = g″; pre-registered PR-P7-LIN, PR-P9-LIN and PR-P8-LIN, each computed; the nativeness of X22 and X23 on P7; the positive-overlap lemma; the frustration theorem; derivation (or not) of PR-SEQ.
- **Block D:** fermionic H_F; the order-zero algebra; D_F from the Yukawa with a bosonic Higgs; the selector-coupling theorem; PR-SH-2.
- **Block E:** scalar-only mass operators; PR-DT-3 (joint Peirce Higgs carrier); the Yukawa Clebsch–Gordan decomposition (deferred three times).
- **Block F:** P7 tastes; three lines in the cone; the e₈ Lorentz search.
- **Block G:** the P1 bridge over Q(i, √3); the P7, P8 and P9 rows with differences traced to path data.

## 10.4 Verification

- `Session74CriticalDerivationTest` exercises every new operation through registered typed flows and finishes in under 3 minutes.
- `tools/session74/verify_session74.py` is independent of the Java outputs. It checks:
  - delivery (bundle ancestry, no pax);
  - statistics tags on every carrier;
  - the evidence bundle;
  - the two-commit pre-registration (ancestry, hashes, immutability);
  - path tags;
  - comparator isolation and the gate mutation tests;
  - cohomogeneity one and the Peirce decomposition;
  - two-selector isotropies;
  - the path pair actions;
  - the pure-spinor cone, the line criterion and the point + line stabiliser;
  - the PR-P7-LIN, PR-P9-LIN and PR-P8-LIN enumerations;
  - the fermionic H_F, order zero and trace polynomials;
  - the induced signs;
  - the scalar mass operators and the joint Peirce dimensions;
  - the e₈ Jacobi sample and centraliser;
  - the vector-likeness criterion;
  - the Block B ★ results (Kähler–Dirac operator, S10 constructions) and the P1 bridge;
  - the S10 constructions;
  - STRUCT recomputation from the graph JSON.
- A missing input is a FAIL, never a crash. Fix the source, not the expectation.

## 10.5 Task records

Every task T3641–T3810 appears exactly once. Each record carries:
- ID, title, correct path and STRUCT components;
- the closed-enum label, sub-label and scope, and `CONDITIONAL_ON[...]`;
- the pre-registration hash and ancestor commit (for selection results);
- the exact statement and domain;
- the source operation, typed flow and test;
- the independent check;
- the graph nodes;
- the provenance of every sign and relation;
- the limitation and next dependency.

A ★ task that is not attempted is a session defect. A deferral for budget reasons needs a timing record.

## 10.6 Final deliverables

Commit at least:
- `SESSION74_REPORT_T3471_PLUS.md` and `SESSION74_HANDOFF.md`;
- `TASK3641_PLUS_TASK_RECORDS.json`, `TASK3641_PLUS_BLOCKER_REGISTER.json` and `TASK3641_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK3641_PLUS_STRUCTURAL_SM_REPORT.md` (**main deliverable**);
- **`docs/audit/TASK3641_PLUS_EVIDENCE_BUNDLE.json`** (all logs, caches, pre-registration files, isolation grep, and the regenerated Session 71/72 evidence);
- `docs/audit/TASK3641_PLUS_{BASELINE,TYPED_GRAPH(+schema,.md),EXTENSION_REGISTER,AUTHOR_DECISION_PACKET,MATHEMATICAL_RESULTS,GAP_REGISTER,SCENARIO_MATRIX,PREREGISTRATION_LEDGER,PROOF_DEPENDENCIES,VERIFICATION_SUMMARY,SOURCE_MANIFEST}`;
- the nine `PATH_STATUS.md` files;
- the `Session74*` sources, the `*-74` operations, `Session74CriticalDerivationTest.java` and `tools/session74/*`;
- the master checkpoint, README, SM progress/status and catalogue, edited in place.

**Deliver `session74.bundle` (primary) plus a ZIP (fallback). `pax_global_header` must be absent.**

## 10.7 Completion criteria

Session 74 succeeds scientifically if it delivers as many of the following as the mathematics permits:

1. All Block B ★ tasks attempted: the P7 W-valued Kähler–Dirac operator and at least three native S10 constructions, each decided.
2. The line-in-cone theorem proved, and PR-P7-LIN / PR-P9-LIN / PR-P8-LIN computed with pre-registration in an ancestor commit; X22.P7 and X23.P7 nativeness decided.
3. A statistics-consistent finite spectral triple with an order-zero algebra, or an exact obstruction; the PR-SH-1 re-scoping applied.
4. The triplet fate from scalar-only operators and the joint Peirce carrier (PR-DT-3); the Yukawa Clebsch–Gordan decomposition done.
5. The family routes decided: P7 tastes, three lines, the e₈ Lorentz search.
6. The P1 bridge over the field extension decided.
7. Updated STRUCT rows and minimum repair sets, with any P7 / P8 / P9 differences traced to path data.

**STRUCTURAL_SM_DERIVED(Pk) is claimed only when S1–S11 are all NATIVE or ORBIT_INVARIANT for that path, with every selection pre-registered in an ancestor commit, statistics separated and no unexplained exotics. The physical SM stays NOT_DERIVED until the N-gates pass.**

The report names the highest-impact structural bottleneck per active path and the exact next task, T3811.
