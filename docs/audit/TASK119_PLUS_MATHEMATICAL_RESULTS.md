# Session 15 — Tasks 116, 119–122, Pachner index law, reconciliation

Input HEAD `c094ed498ddd9b2cc9def0eb90d1dd3c99cf2015` (parent `d4fa528c`), branch `ccdr-derivation-audit`; verified current with `git ls-remote` at session start. All new work is an **uncommitted** delta against `c094ed4` (no commit, push or history rewrite).

Grades: P0 open · P1 heuristic · P2 exact finite computation · P3 restricted analytic · P4 theorem with proof · P5 native implementation + JUnit + independent control. **P5 is not a physical derivation. The Standard Model is not derived.**

---

## 0. Reconciliation of Tasks 113–118 (C1–C3)

| Item | Finding |
|---|---|
| Live HEAD | `c094ed4` = expected; parent `d4fa528`. Unchanged during the session. |
| Commit metadata | `c094ed4` authored/committed as `Your Name <you@example.com>`, **unsigned**. Authorship is unverified; history preserved, not rewritten. |
| CI | No GitHub Actions runs/checks for `c094ed4`; branch unprotected. All test evidence below is **local**, not remote CI. |
| Source ↔ test | All 34 files listed in `evidence/task114/tested-source-manifest.json` hash-match the committed blobs at `c094ed4`: the committed source *is* the Task114–118 tested source. |
| Manifest completeness | The Task114 manifest omits 7 post-test evidence files (TASK114 verification summary, baseline/final Maven tails, suite-count TSVs, `python-final.txt`, the manifest itself). These are outputs, not tested inputs; recorded, not silently fixed. The session-15 manifest (`evidence/task119/tested-source-manifest.json`) hashes every changed file. |
| Counter conflict | `AUTONOMOUS_RESEARCH_STATUS.json` `final` = 1590 tests / 202 suites / 232 Python / 2151 ops / 2641 concepts is a **stale copy of the Task108–113 tree** (d4fa528 + Task113). The Task114–118 tree (= `c094ed4`) values are **1596 / 203 / 239 / 2156 / 2646**. Re-measured this session on a fresh clone of `c094ed4`: **1596 tests, 203 suites, 0 F/E/S, BUILD SUCCESS** (24:30 min, finished 2026-12-08T14:25:20Z). |
| Dangling references | STATUS cites `evidence/task113/final-maven-clean-verify.txt` and `final-python.txt`, which do not exist in the repository. |
| "Uncommitted" wording | README/checkpoint/ledger still describe Tasks113–118 as uncommitted against `d4fa528`; they are committed as `c094ed4`. Corrected in this delta. |

---

## 1. Task 116 — nine-frame second-order certificate (P2 exact + P5)

**Setting.** Self-adjoint part H (dim 44) of the 128-dim rational Dixon/Z2 boundary, Jordan structure constants `w_ijk` from the native anticommutator. Retained point `M0 = P_V/9`, V = span of the Clifford nine-frame `{ie1,ie2,ie3,ie4,giKe4,giJe4,Ie5,Ie6,Ie7}` (coordinates 3,5,7,9,121,105,26,28,30), quadratic `Q`, Task108 multiplier `Z ⪰ 0` with spectrum `{0⁹,(16/9)³⁰,(32/9)¹⁸,(48/9)⁶,(64/9)¹}`.

**Critical cone.** `C = {Δ = Δᵀ, Δ_⊥⊥ = 0, tr Δ = 0}`, dim `8 + 36 + 9·35 = 539`.

**Second-order form.** `h(Δ) = Q(Δ) + 9 tr(Z Δ P_V Δ)` (Shapiro σ-term of the PSD cone at `M0` with multiplier `Z`).

**Theorem 116.1 (exact).** `h` restricted to `C` is positive semidefinite, **rank 526, nullity 13**. Proof: `162h` is integral in the sparse basis; it splits into 274 connected blocks (largest 8); exact LDLᵀ elimination on every block has nonnegative pivots, and zero pivots occur only with zero rows.

**Theorem 116.2 (exact).** The 13 first-order deformation directions (rref basis of the linearised Clifford equations, sparse ±1 entries) span `ker h`. Each basis direction `A` is an **exact great circle of nine-frames**: `b_i = A a_i` are orthonormal or zero, orthogonal to V, `{b_i,b_j} = 2⟨b_i,b_j⟩1` and `{a_i,b_j}+{b_i,a_j} = 0`, so `a_i(t) = cos t·a_i + sin t·b_i` is a Clifford nine-frame (Q = 4/9) for every t.

**Counterexample 116.3 (numerical, residual ≈ 1).** Compositions of two circle rotations, and `exp(Σ t_k X_k)` of the 13 generators, leave the frame set. The `X_k` are not derivations of the Jordan product (residual 2). So the naive product parametrisation `Π_k exp(t_k X_k)` of a 13-manifold is **false**.

**Status.**
- The second-order condition holds (critical cone PSD), but the 13-dim kernel means second order is **not strict**. Local minimality therefore needs higher-order or manifold arguments: **OPEN (P0)**.
- The minimiser set contains 13 independent exact circles through M0. Whether it is a smooth 13-manifold is **OPEN**.
- The global SDP/SOS bound `Q(M−M0) ≥ −⟨Z,M⟩` over all ranks, and the rank ≥ 10 bound, are **OPEN**. No all-rank global claim is made.
- Side fact: `{x : {x,a_i} ∈ ℚ1 ∀i} = V` (dim 9).

Native: `FiniteAlgebraFieldAction.dixonNineFrameSecondOrderCertificate`, op `CCDRFinitePath.dixon-nine-frame-second-order-certificate`, `TwoTierFlow.dixonNineFrameSecondOrderCertificate`. Independent control: `tools/test_task119_plus_independent.py` (separate Cayley–Dickson Dixon tensor).

---

## 2. Task 119 — Kähler–Dirac / staggered chirality on native CDT (P1, P4)

**Setting.** Native CDT strips with rational cochains `C0⊕C1⊕C2` and the standard inner product. `d` is the incidence differential, `δ = dᵀ`, `D_K = d + δ`, `Δ = D_K²`, Γ is cochain-degree parity and `Y = d − δ`.

**Theorem 119.1 (exact, strips (3,3,3)per, (3,4,3)per, (2,3,2)disk, (3,3)per, (3,4)per).**
- The **on-site** (diagonal) anticommutant of `D_K` has dim 1, equal to ℚΓ.
- The **range-1** anticommutant (support = diagonal ∪ supp D_K) has dim 3, equal to `span{Γ, ΓD_K, Y}`.
- The range-1 commutant has dim 3, equal to `span{I, D_K, ΓY}`. All three are symmetric, so the skew part is 0.

**Lemma 119.2.** For `X = aΓ + bΓD + cY`:

  `X² = a² − (b²+c²)Δ + 2bc·Γ(δd − dδ)`.

If `Δ|C0 ≠ 0` and `Δ|C2 ≠ 0` (true on every tested strip), then `X² = 1` forces `b = c = 0`, so `X = ±Γ`.

**Corollary 119.3 (P4 under the finite hypotheses).**
- On these strips the only local (range ≤ 1) involution anticommuting with the Kähler–Dirac operator is cochain parity.
- Cochain parity is the staggered ε = γ5⊗ξ5, a **taste non-singlet**, not the physical γ5⊗1.
- No local skew operator commutes with `D_K`, so no local complex structure on cochains commutes with D.

**Theorem 119.4 (trace rigidity, P4, any finite complex).** Let `D = D*` and let Γ' be any involution with `Γ'D = −DΓ'`. Then `Ind = tr(Γ'|ker D) = tr Γ'`, because the nonzero spectrum pairs `λ ↔ −λ` with Γ'-trace 0. Hence any gauge-independent Γ' gives a **topologically constant** index, and T114 is the special case Γ' = parity (`tr = χ`).

**Obstructions to non-parity gradings.**
- (a) A grade-reversing involution `C_p → C_{d−p}` needs `f_p = f_{d−p}`. On strips `V ≠ F`, so it is unavailable without the dual complex.
- (b) The primal–dual Hodge Γ is off-diagonal, so `tr = 0` and the index is identically 0.
- (c) The Ginsparg–Wilson overlap built on parity Γ with `W = f(Δ)` gives index `χ·rank W`, which is again uniform-sign.

**Minimal escape (P0/P1, not proven).** The remaining candidate is a primal+dual doubled Kähler–Dirac complex with an overlap operator whose γ5 is a Hodge-star (taste-singlet) grading. Its continuum taste-splitting is not established. The question "a local physical Γ5 distinct from parity, exact or up to O(a)" is answered **negatively for range ≤ 1 on single CDT strips**. Larger ranges and the doubled complex remain **OPEN**.

Native: `cdtKahlerDiracChiralityCertificate`, op `cdt-kahler-dirac-chirality-certificate`, facades in both flows (the cochain carrier is shared by P1 and P4; the module layer is not).

---

## 3. Task 120 — native complex structures on O(ℚ) (P1)

**Theorem 120.1 (P4).** Let `J = L_x + R_y` with `x, y` imaginary octonions. Then `J² = −1` **iff** either `x = 0, |y| = 1` or `y = 0, |x| = 1`.

Proof:
- `J² = −(|x|²+|y|²) + (L_xR_y + R_yL_x)`, using alternativity `L_x² = −|x|²`.
- Evaluating at 1 gives `(L_xR_y + R_yL_x)1 = 2xy`, which is scalar only for `y ∥ x`.
- For `y = λx` with `|x| = 1`, the operator `L_xR_x` has eigenvalue −1 on `span{1,x}` and +1 on the complement. So `2λL_xR_x` is scalar only for λ = 0, and symmetrically for `x = 0`.

**Proposition 120.2.**
- Conjugation C satisfies `C L_x C = −R_x`, so the two S⁶ families are exchanged.
- G₂ = Aut(O) acts transitively on each S⁶. Hence **no native selector picks a unique J**, and nonuniqueness is proved.
- Stabiliser in Der(O) = g₂ (dim 14, solved exactly): `su(3)` (dim 8). Commutant in so(8): `u(4)` (dim 16).

**Proposition 120.3 (Γ-odd case).** On a parity-graded cochain carrier, a `J'` that is Γ-odd and commutes with D forces the relevant grading to be antilinear for the J'-complex structure, i.e. a real structure. The complex index then vanishes, so this route needs χ = 0 and gives no chirality. A cochain-only J commuting with D and Γ cannot exist when `b0` is odd, because the kernel would carry a complex structure.

**Recomputed P1 spectrum (J3).** With `J = L_u` the fibre decomposes under su(3) as `1 ⊕ 3` over ℂ, with multiplicities `χ·(1+3)`:
- the same sign throughout,
- **no weak doublets**,
- vector-like on χ = 0.

This is a derived negative result, not an SM input.

Native: `octonionComplexStructurePencil` (+ exact `octonionDerivations`), op `octonion-complex-structure-pencil`, `DAOModuleFlow` only (DA/O-specific).

---

## 4. Task 121 — exact variance of the CST random-order Euler characteristic (P2, P5)

**Theorem 121.1 (P4, exact).** For the uniformly random 2D order on N elements,

  `E[χ²] = Σ_{u=1}^{N} C(N,u) a_u / u!`,  `Σ_u a_u xᵘ = s/(1−xs) − 2/(1+x) + 1`,  `s = (1+4x)^{−1/2}`.

Proof sketch:
- Expand `χ² = Σ_{S,T chains} (−1)^{|S|+|T|}`.
- For `U = S ∪ T`, `|U| = u`, the event that both are chains is that two chains glued at their common elements are consistent with the random order.
- Summing signed segment interleavings `C(a+b,a)` between consecutive common elements gives the segment series `Σ_k (−1)^k C(2k,k) x^k = s`.
- Concatenating segments gives the geometric series `s/(1−xs)`; `−2/(1+x)+1` removes S = ∅ or T = ∅.
- Coefficients: `a_u = 0,1,1,−7,27,−95,331,−1163,4133,−14843,53789,−196415,721885`.

Verified by exhaustive enumeration of all permutations for N ≤ 9 (Python) and N ≤ 6 through the native `twoDimensionalOrder` and chain counts (Java).

Exact values:

| N | E χ | E χ² | Var χ |
|---|---|---|---|
| 1 | 1 | 1 | 0 |
| 2 | 3/2 | 5/2 | 1/4 |
| 3 | 5/3 | 10/3 | 5/9 |
| 4 | 13/8 | 83/24 | 157/192 |
| 5 | 22/15 | 19/6 | 457/450 |
| 6 | 181/144 | 1981/720 | 121459/103680 |
| 7 | 437/420 | 3029/1260 | 25899/19600 |
| 8 | 4873/5760 | 89189/40320 | 347505737/232243200 |
| 9 | 3131/4536 | 11359/5184 | 17640355/10287648 |

**Theorem 121.2 (P4, asymptotics).** `E[χ²] = L_N(2−√5)/√5 + O(1)`.

Proof:
- `A(x)` has a simple pole at `x* = 2+√5`, with residue term `(1/√5) Σ ρᵘ xᵘ`, `ρ = √5−2`, and a branch cut on `(−∞,−1/4]`.
- `Σ_u C(N,u)(−y)ᵘ/u! = L_N(y)`. The pole contributes `L_N(−ρ)/√5`.
- The cut contribution is bounded uniformly in N by Szegő's bound `|L_N(y)| ≤ e^{y/2}` for y ≥ 0 after contour deformation.
- Perron's formula for Laguerre polynomials at negative argument then gives

  `Var χ ~ e^{−ρ/2} / (2√(5π)) · (ρN)^{−1/4} · e^{2√(ρN)} → ∞`, while `E χ = 1 − L_N(1) → 1`.

**Corollary 121.3.** χ of random 2D orders is **not self-averaging**. Its relative fluctuation diverges stretched-exponentially. This proves the Task117 numerical observation.

Numerical (separated): `E χ² − main term ∈ [0.1, 2.1]` for N ≤ 1280, and `Var(1280) ≈ 3.41·10¹³`.

**Consequence for P2/P5.** The chain-parity index is a non-self-averaging random variable on sprinkled orders. Any CST chirality must come from a non-parity operator (OPEN).

Native: `FiniteCausalSet.randomOrderEulerMoments`, `orderComplexEuler`, op `cst-random-order-euler-moments`, both flows.

---

## 5. Task 122 — CFS chirality and spontaneous Z₂ breaking (P3, P6)

**Lemma 122.1 (P4).** `∭ Im tr(xyz) dρ³ ≡ 0` for every measure: relabelling x ↔ z reverses the cyclic order and conjugates the trace. The natural trilinear order parameter is therefore identically zero, and chirality must be decided geometrically.

**Theorem 122.2 (P4, uses the existing boundedness theorem).**
- Take n = 1, fixed V, T, and `B_min ≤ C < 7T⁴/(12V²)`.
- The full-domain global minimiser set consists exactly of the constant-trace rank-one measures whose Bloch measure is centred and isotropic (spherical 2-designs).
- This set is **convex and conjugation-invariant**. For every minimiser ρ, `(ρ+ρ̄)/2` is an **achiral** minimiser.

**Theorem 122.3 (P2 exact + P5).**
- There is an exact rational **chiral** global minimiser: 9 atoms with rational unit Bloch vectors and exact weights summing to 1.
- It has S = 1/6, B = B_min = 1/3 and T = 1.
- It has **no improper O(3) symmetry**, decided by an exact search of all candidate orthogonal maps.
- Its mirror ρ̄ is also a minimiser, and the mirror mixture is achiral.

**Correction to Task118.** The Task118 "achiral" flag compared `ρ̄` with `ρ` in a fixed basis, so it is basis-dependent. The n = 1 action depends only on O(3) invariants, and `{e_x,e_y,e_z}` is O(3)-achiral (it has a reflection swapping two axes). The new certificate is rotation-invariant.

**Conclusion on SSB (P4 in this regime).** Chirality is a **flat modulus** of a convex minimiser set: chiral and achiral minimisers have equal action. With a source `h·O` for any orientation-odd O, `lim_{h→0⁺}` selects `sup O` over the minimiser set, and the result depends on the order of limits and on O. There is no energetic Z₂ breaking (no gap between chiral and achiral minimisers).

**Observation (P1, not a theorem).** The degree-9 Gram pseudoscalar P and the quartic O4 vanish on all tested 2-designs but not generically.

**Still open:**
- n ≥ 2;
- the regime C ≥ 7T⁴/(12V²);
- refinement limits.

Native: `FiniteCausalFermionSystem.hermitianChiralityCertificate`, op `cfs-hermitian-chirality-certificate`, both flows (P3 and P6 share the CFS measure layer; neither imports module results).

---

## 6. Pachner index law (Direction 7, generalises D3/Task115) (P4 + P5)

**Theorem P.1.** For on-site fibres `m = (m_0..m_d)` with `Ind = Σ (−1)^k f_k m_k`:
- Invariance under all Pachner moves `(i, d+2−i)` cuts out a subspace of dim `⌊d/2⌋+1`.
- The f-vector change is `Δf_k = C(i, k+1−(d+2−i)) − C(d+2−i, k+1−i)`; this closed form is checked against simplicial computation for d ≤ 7.
- On this subspace `Ind(∂Δ^{d+1}) = χ(S^d)·m_0`, checked for d ≤ 12.
- Klee's Dehn–Sommerville relations and disjoint-union additivity then give **`Ind_π = χ(M)·m_0(π)` on every closed PL d-manifold**.
- The index has a single sign, never mixed. For odd d it is 0, so a 4D closed PL manifold gives `χ·m_0`.

This is the d-dimensional, Pachner-refinement version of T115.1. It is not a statement about CDT foliation-preserving moves only. The CDT-restricted move set (a subset of Pachner moves) may admit a larger invariant subspace: **OPEN**.

Native: `pachnerIndexLaw`, op `pachner-index-law`, both flows.

---

## 7. Other paths, layers and directions — honest status this session

| Item | New mathematics this session | Grade |
|---|---|---|
| P1 CDT–DA/O | T119.1–119.4, T120.1–120.3, Pachner law; spectrum χ(1+3), vector-like | P4/P5 |
| P2 CST–DA/O | T121.1–121.3 (non-self-averaging) | P4/P5 |
| P3 CFS–DA/O | T122.1–122.3 (flat chiral modulus; no energetic SSB, n=1) | P4/P5 |
| P4 CDT–Two-Tier | T119 cochain obstruction applies (carrier-level only); Dixon module not touched | P4 (carrier) |
| P5 CST–Two-Tier | T121 applies (order-level only) | P4 |
| P6 CFS–Two-Tier | T122 applies at the measure layer; Dixon boundary action not touched | P4 (measure) |
| Two-Tier boundary | T116.1–116.3 | P2/P5 |
| Foundation substitutions | Shared index theorem T119.4 (trace rigidity) holds for any finite foundation with self-adjoint D and anticommuting involution; CDT χ fixed by topology vs CST χ non-self-averaging (T121) vs CFS no cochain parity — **no equivalence map**; six directed maps remain OPEN | P4 (shared lemma) |
| SSM ↔ LGT/overlap | Overlap with parity Γ: index χ·rank W (no chirality gain); Hodge-γ5 doubled complex identified as minimal escape | P4 / P0 |
| GFT/EPRL, TGFT-RG/AS, TN/HaPPY, entanglement/CDT+TN, geometry/endpoint, RVM/AQN/DCN/Dark-Cone | not advanced this session | — |
| Direction 1 | Coordinate gradient `|∂V/∂φ|/V` is not reparametrisation-invariant (counterexample `φ=sinh ψ`); only `√(G^{ij}∂_iV∂_jV)/V` is | P3 |
| Direction 2 | Exact 2×2 seesaw pole `m_light = M(√(1+4ε)−1)/2`, ε=m²/M² (Catalan series); zero-momentum Schur complement `m²/M` has relative error **exactly** `m_light/M ≤ ε` | P4 |
| Direction 3 | Nested Poisson volumes: `N(V₁)|N(V₂)=n ~ Bin(n,V₁/V₂)` and `M_t = N(V_t)+λ(V_T−V_t)` is a martingale (standard) | P3 |
| Direction 7 | Pachner index law (§6); T121 refinement non-self-averaging | P4 |
| Directions 4, 5, 6, 8, 9 | not advanced this session | — |

**SM acceptance criteria N1–N6:** none met. The strongest results this session are **obstructions**:
- no local non-parity γ5 on single strips;
- no native unique complex structure;
- a vector-like `χ(1+3)` spectrum;
- non-self-averaging CST index;
- no energetic CFS chirality.
