# Session 47 — T1061–T1090 mathematical results

Input HEAD `45648b8dbe0de8c6bb6304421b444ec3e9f0555b` (= Session46 content; parent `1985d7a`). Exact rational arithmetic throughout unless a
statement is explicitly labelled NUMERICAL. SM data enter only as comparison controls after a derivation. **SM: NOT_DERIVED; P1–P6 OPEN; 0/36.**

Status vocabulary: PROVEN_AND_IMPLEMENTED, PROVEN_BUT_NOT_IMPLEMENTED, IMPLEMENTED_BUT_NOT_PROVEN, PARTIALLY_PROVEN, CONDITIONAL, FALSIFIED,
BLOCKED_WITH_EXACT_REASON, OPEN.

## 1. Objects

* **M** — the Session46 four-copy chiral module on the α = 3/4 slab glued across face 5 (`CDTGluedCarrier.four`): real dimension 32, complex
  structure J, chirality Γ, colour su(3) (8 generators), weak su(2) (3), finite Dirac D0. Blocks b = (q+, l+, q−σ, q−τ, l−σ, l−τ), real ranks
  (12, 4, 6, 6, 2, 2), chirality (+, +, −, −, −, −). Charges y = (a, b, c1, c2, d1, d2) act as Y(y) = Σ y_b J B_b.
* **TT** — the 128-dimensional Two-Tier algebra (`SparseAlgebra.twoTier`), central tier swap z = R_u.
* **L_{a,b}** — the Session45 CFS polarisation Lagrangian on S², L = 16 max(0, t² − 4a²b²), t = ((a−b)² + (a+b)²c)/2.

## 2. Hypercharge plane and Majorana selection (T1061–T1063; P1)

**Theorem 2.1 (T1061).** Let F be the span of inner fluctuations a[D0, b] (variant 1, dim 8). The charges y with [Y(y), D0] ∈ F form a
3-dimensional space Cov. Cov ∩ {linear anomalies: su(3)²Y, su(2)²Y, grav} is the plane P = span{T3R = (0,0,1,−1,1,−1), B−L = (1,−3,1,1,−3,−3)}
and the cubic anomaly vanishes identically on P.

*Proof.* Exact nullspace of Σ y_b [J B_b, D0] − Σ t_k F_k (operation `cdt-hypercharge-selection`, row 0); restriction to the anomaly rows
(rank data row 5); cubic = Σ ch_b (rk_b/2) y_b³ restricted to P is the zero polynomial (checked by polarisation). ∎

**Theorem 2.2 (Majorana disjunction).** A non-zero symmetric, colour- and weak-invariant pairing on M that is Y-invariant exists for y ∈ P
iff y lies on one of the rays d1 = 0 → (1,−3,4,−2,0,−6), d2 = 0 → (1,−3,−2,4,−6,0), d1 + d2 = 0 → T3R. (Invariance forces y_b + y_b' = 0 on the
paired blocks; only singlet blocks admit symmetric colour-invariant pairings.) Status **PARTIALLY_PROVEN**: no native datum picks one ray.

**Theorem 2.3 (T1062).** The native swap S (face maps φ, φ_M) exchanges the σ and τ copies, preserves Cov and P and maps the d1 = 0 ray to the
d2 = 0 ray. The up/down pairing Z₂ of T1043 is therefore the native isomorphism S. **PROVEN_AND_IMPLEMENTED.**

**T1063 (CONDITIONAL).** The T3R ray survives every native test; it is excluded by Higgs neutrality (the derived Higgs block has
Y6 = c1 − a; on T3R, Y6 = 1 and no component has Q = 0 under Q = T3 + Y with the weak-normalised T3). KO-dimension 6 does not help: after the
supplied doubling both rays admit Y-commuting Majorana terms (§4). SM ratios are CONDITIONAL on Higgs neutrality (equivalently on the supplied
choice of the d1 = 0 / d2 = 0 rays, which are S-equivalent).

## 3. One generation, scalar sector, minimality (T1064, T1072–T1074)

* **T1064 (CONDITIONAL).** On the d1 = 0 ray (Y6 coprime): blocks (complex dim, triplets, weak dim, chirality, Y6) = (6,1,2,+,1), (2,0,2,+,−3),
  (3,1,1,−,4), (3,1,1,−,−2), (1,0,1,−,0), (1,0,1,−,−6); Higgs Y6 = 3; ker(SU(3)×SU(2)×U(1) → GL(M)) has order 6 (Z6); all anomalies vanish;
  Witten parity even; charges in Z/3. *Comparison:* this multiset equals one SM generation with ν_R.
* **T1072.** Fluctuated D = D0 + Σ t_k F_k: quadratic form rank 4, not positive definite; Tr D² and Tr D⁴ exact (row 1); all fermion masses equal for
  the derived D0 ⇒ **mass hierarchy FALSIFIED** as a consequence of D0 + inner fluctuations (F47-8).
* **T1073/T1074 (PROVEN_AND_IMPLEMENTED, scoped).** Sub-carriers (+ sector with {}, {σ}, {τ}, {σ,τ} minus copies): anomaly-free a ≠ 0 only for
  the full four-copy module; minimal completion = the full 32-real module (|P| = 2, centre dim 12); identical at α = 83/4.

## 4. Real structure (T1065)

`cdt-real-structure-obstruction` (row 0): antilinear maps on M commuting with colour, weak and Γ exist (rank 8), but **none anticommutes with Γ**,
so ε'' = −1 (KO 2, 6) is impossible on M; the minimal extension carrying an invertible colour/weak-commuting antilinear JJ with ε'' = −1 has real
dimension 64 and the doubling M ⊕ M̄ realises it (JJ(ξ, η) = (sη, ξ), Γ̃ = Γ ⊕ ε''Γ). Rows 1–4, (s, ε'') → KO 0, 4, 2, 6: Γ̃-odd JJ-compatible
Majorana operators 0, 0, 10, 10; self-adjoint ones 0, 0, 4, 6; those commuting with Y on the d1 = 0 ray 0, 0, 0, 2 and on the T3R ray 0, 0, 4, 2;
D0 ⊕ D0 is compatible in every case. Hence: **no real structure of KO-dimension 2 or 6 on M (PROVEN_AND_IMPLEMENTED no-go)**; in KO 6 after the
supplied doubling the d1 = 0 ray and the T3R ray both admit Y-commuting Majorana terms, so **KO 6 alone does not select the SM ray**; the
selection in T1063 rests on Higgs neutrality (CONDITIONAL).

## 5. Transport field (T1066–T1070)

**Theorem 5.1 (T1067).** For the slab with (time)² = −α the type-changing face transports have
γ1 = −2(8α+3), γ4 = −(8α+3)/8, γ2 = −3(12α+7)/4, γ3 = −(12α+7)/3, det g_E = (8α+3)/16 and (12α+7)/16, h² = (8α+3)/(12α+7), and
λ² ≡ 6(8α+3)(12α+7) mod squares. Carriers are rational iff 8α+3 = u² and (12α+7)/… a square, i.e. α = (u²−3)/8 with 3u² − 2v² = −5; then
λ² = 6(uv)², so **Q(√6) is forced for every admissible α**. Conic solutions: α = 3/4 (13, 16), 83/4, 479/4 (m = −1: (31, 38)), …;
α = 1/2, 1 are not on the conic (λ² classes 546, 1254). Wick-rotated Euclidean simplices exist iff α > 7/12 (leading minors α, (4α−1)/4,
(3α−1)/4, (8α−3)/16 and (12α−7)/16). α is **not selected** natively. Independent symbolic control: `alpha_conic`.

**Theorem 5.2 (T1068, scoped).** For temporal refinement and spatial 1–4 Pachner refinement (kinds 0–3: tops 20/40/32/64, faces 45/95/72/152) all
transports lie in Q(√6), are isomorphisms with the inverse law on each face, and hinge holonomies have degree 2 and fix the time normal.

**Theorem 5.3 (T1066, no-go).** On all four kinds the flat sections of the transport field are exactly span{time normal} (dim 1); none lies in W;
each hinge holonomy has a +1 eigen-axis but these axes disagree, so there is no flat fold vector and no flat projective fold line.

**T1069/T1070.** The transported finite Dirac operator is covariant on all 45 faces, Γ-odd and isometric; two-sided geometric hopping only on the
9 mirror faces, orientation-dependent on 36. index = tr Γ = 0 on each refined carrier. Continuum: **BLOCKED_WITH_EXACT_REASON** (no native
refinement sequence with spectral control).

## 6. Triality versus colour (T1071)

For e ∈ {1, 4, 7}: θ (order 3, `OctonionTriality`) fixes su(3)_e pointwise; the centraliser c of su(3)_e in so(8) is 2-dimensional abelian and
contains L_e, R_e; θ|c has order 3 without fixed vector. Hence no triality-generated generation symmetry commutes with a colour-commuting u(1).
**PROVEN_AND_IMPLEMENTED (no-go)**; F47-1.

## 7. Two-Tier chiral completion (T1075–T1078; P4)

* T1075: Der(TT) = 26 = (u(1) ⊕ su(2)⁴) ⊗ C; no real form of sl(3) embeds; the D⊕D derivation subspace has dim 3. No colour from derivations.
* T1076: block multiplicities (2,2,4,4,4,8); explicit anomaly-free non-central skew charges in all six blocks; a 12-dimensional identically anomaly-free
  pair-antisymmetric space ⇒ **no unique hypercharge** (F47-4). Count comparison: 4 × (SM + ν_R).
* T1077 (PARTIALLY_PROVEN): R_N = e₊R_N ⊕ e₋R_N (each dim 8, centre Q(i)), tier automorphism swaps e±, order zero holds; a split M₂(Q(i))
  idempotent was not exhibited.
* T1078: if z ∈ R_N is central, every z-odd first-order D vanishes (exact); real structure OPEN.

## 8. Causal sets (T1079–T1081; P2/P5)

**Theorem 8.1 (T1079).** For N points sprinkled with density (1 + εw)/V on the null diamond [0,1]²,
E[S_BD] = S0(N) + ε S1(N; w) + O(ε²) with S0(N) = 1 for all N and S1 linear in w, computed exactly by
E[N_k] = N(N−1) ∫_{x≺y} μ(x)μ(y) C(N−2,k) p^k(1−p)^{N−2−k}. S1 vanishes for w = f(u) + g(v) (null reparametrisation). w = uv: S1(7) = 79/1120,
S1(40) = 138347795744993467/408248535423783600 ≈ 0.3389. NUMERICAL (Python, N ≤ 160): S1 ≈ 0.442 at N = 160, extrapolated 0.48–0.54; not proven.
Also S1(uv) = S1(uv²) = S1(u²v) (exact; N = 3, 7, 15) while S1(u²v²) differs — S1 is not the corner functional ∫∫∂u∂v w.

**T1080.** Order-derivable: time orientation, Cl(1,1) null-frame module with chirality γ0γ1 = diag(±1), parity (realiser swap) exchanges the null
directions and flips chirality. Null reparametrisations preserve the order and act as local boosts diag(λ_x, 1/λ_x), so the boost connection is
pure gauge: **not order-derivable** (PARTIALLY_PROVEN).

**T1081 (no-go).** dim Inc(C) = |C| + #relations; Inc is associative, TT is not; any refinement containing a 16-chain has dim Inc ≥ 136 > 128, so no
faithful refinement-compatible map Inc(C) → TT exists.

## 9. CFS global closure (T1082–T1085, T1087, T1088; P3/P6)

**Theorem 9.1 (scaling, T1082).** t + 2ab = (a+b)²(1+c)/2 and t − 2ab = (a+b)²(c−γ)/2 with γ = (−a²+6ab−b²)/(a+b)², hence
L_{a,b}(c) = 4(a+b)⁴ (1+c)(c−γ)₊. The admissible family is the one-parameter family K_γ, min S_{a,b} = 4(a+b)⁴ m(γ), and the Lipschitz constant
16(a²+b²)(a+b)² = 4(a+b)⁴(3−γ).

**Bracket (a, b) = (1, 1/3) (γ = 1/2).** Lower: Delsarte–Yudin witness of degree 14, g₀ = 9607581/10000000, gₗ ≥ 0, g ≤ L certified by exact Sturm
counts on [−1, 1/2] and [1/2, 1]. Upper: 60-point rational configuration, exact S ≈ 1.0354479403. Certified bracket **[0.9607581, 1.0354479]**
(Session46: [0.96066, 1.03767]). NUMERICAL: LP optimum 0.960758 (D = 14) → 0.960766 (D = 30, 40): the linear-programming method saturates, so closing
the gap needs a three-point (SDP) bound or an identified minimiser. **PARTIALLY_PROVEN.**

**T1083.** The second variation of S at the uniform measure along Y_l is f_l(γ)‖·‖². For γ ∈ {−99/100, −9/10, −1/2, −1/3, 0, 1/3, 1/2, 9/10} some
f_l < 0 with first l = 3, 3, 4, 4, 4, 5, 5, 12 (e.g. f₅(1/2) = −693/32768): the uniform measure is not a local minimiser. **PARTIALLY_PROVEN**
(all γ not covered; minimiser not classified).

**Theorem 9.2 (T1084, P6 = 2 × P3).** For 0 < b < a and any finite measure on S²×S², S_TT = S₊ + S₋ + C with S± = S_P3(μ±) and
C = Σ w_iw_j (s₊−s₋)²/128 ≥ 0. Hence min S_TT = 2 min S_P3, attained iff both marginals minimise S_P3 and c⁺_ij = c⁻_ij on every pair interacting in
either sector. Pairs non-interacting in both sectors are unconstrained: **partial locking** (example: two clusters rotated differently, C = 0).
**PROVEN_AND_IMPLEMENTED.**

**Theorem 9.3 (T1085).** |S(μ) − S(μ')| ≤ 2 Lip δ for equal-weight configurations with max_i |x_i − x'_i| ≤ δ; S is weak-* continuous on the compact
set of probability measures, minimisers exist and finite-support minima Γ-converge. The CFS spacetime continuum (Hilbert-space dimension → ∞) is
**BLOCKED_WITH_EXACT_REASON**: no native carrier sequence exists.

**Theorem 9.4 (T1087/T1088, support bound).** For k support points Σw_i² ≥ 1/k gives S ≥ L(1)/k; with S_up = 129431/125000 every P3 minimiser has
≥ 13 support points, and every P6 minimiser ≥ 13 distinct polarisation pairs. CFS never selects a single polarisation (P3) or a single non-central
charge (P6).

## 10. Anomaly descent and spectral couplings (T1086, T1089)

**Theorem 10.1 (T1086).** g = su(3) ⊕ su(2) ⊕ u(1)³ (Cov) acting on M: dim Inv₃(g) = 17 (= 1 + 10 + 3 + 3). The module anomaly tensor
A_abc = tr(Γ J sym(T_aT_bT_c))/12 lies in Inv₃ (12 non-zero components); A vanishes on su(3) ⊕ su(2) and, with Abelian legs in V₀ ⊂ Cov, vanishes
identically iff V₀ ⊆ P; the gravitational trace vanishes on P. Flavour commutant (with J) dim 12. Antifield-independent candidate anomalies:
ω¹₄ = d_abc C^a d(A^b dA^c + ¼ f^c_de A^b A^d A^e) from ω⁰₆ = d_abc F^aF^bF^c; for g_P = su(3) ⊕ su(2) ⊕ P all coefficients vanish. The
antifield-dependent part of H^{1,4}(s|d) is not computed natively; for compact reductive g (checked: Killing form of the semisimple part
non-degenerate, centre = Abelian part) it is governed by Barnich–Brandt–Henneaux (cited). **PARTIALLY_PROVEN.**

**Theorem 10.2 (T1089, CONDITIONAL).** With H = J e_weak (H² = ν P_doublet, H³ = νH, tr H = 0) and Y = Y6/6 normalised by Higgs neutrality, the
traces on M are: #triplets = 4 (operator index on every colour generator), k₃ = 2, k₂ = 2, k₁ = 10/3, tr(T₃Y) = 0. Equal-coefficient finite spectral
action ⇒ g₃ = g₂, g′²/g² = 3/5, sin²θ_W = 3/8, g₁(GUT) = g₂. On the T3R ray Higgs neutrality fails (sin² = 9/10 in that normalisation).
Conditional on the T1063 ray and the supplied spectral-action form; Seeley–DeWitt continuum terms need T1069.

## 11. Audit (T1090)

0/36 gates; SM NOT_DERIVED; P1–P6 OPEN. See `TASK1061_PLUS_SIX_PATH_MATRIX.json`, `TASK1061_PLUS_BLOCKER_REGISTER.json` and
`TASK1061_PLUS_FALSIFICATIONS.json`.
