# Session 67 Part 1 — mathematical results (T2121–T2250, T2291–T2330)

Input `2044a3f`. Registered operations `CCDRFinitePath.*-67` (8). Focused test `Session67CriticalDerivationTest` 7/7; independent verifier `tools/session67/verify_session67.py` 26/26. Values marked NUMERICAL are floating; all others exact.

## 1. Stacked M1 transfer (Block A/C)

**Theorem 1 (congruence).** On the stacked sector every transition changes (n0, n3) by (±1, ±3). Hence the M1 weight y^{n0_i+n0_j} z^{2 min(n3)+3} u^{2 min(n3)} factorises and
M1(y, z, u) = D M1(1, 1, u) D, D = diag(y^{n0} z^{n3}) > 0, and M1(1,1,u) = D̂ (I + u⁻³ A_m) D̂ with A_m symmetric, u-independent.
*Consequence:* y, z never change inertia (Sylvester); the 9-point grid result is a corollary.

**Theorem 2 (threshold).** A_m is bipartite (n0 parity), so its spectrum is symmetric about 0. Therefore M1 is PD **iff** u³ > λ_max(A_m), i.e. u > u*(m) = λ_max^{1/3}; the crossing is unique because u⁻³ is strictly decreasing. The number of negative eigenvalues equals #{λ ∈ spec A_m : λ > u³}.

| m | states | deg minpoly(24λ) | u*(m) | inertia at u = 1 |
|---|---|---|---|---|
| 1 | 2 | 1 | 0.346681 | (2,0,0) |
| 2 | 3 | 2 (x²−17) | 0.555910 | (3,0,0) |
| 3 | 6 | 4 (x⁴−213x²+196) | 0.846600 | (6,0,0) |
| 4 | 13 | 8 | 1.228157 | (12,1,0) |
| 5 | 43 | 18 | 1.626002 | (38,5,0) |
| 6 | 174 | 64 | 1.966898 | not computed |

m = 5: u = 3/2 (42,1,0); u = 2, 4 PD.

**Theorem 3 (monotone, unbounded).** A_{m−1} is a principal submatrix of A_m (Cauchy interlacing ⇒ u* non-decreasing). The path-stacked sphere P_k (1-skeleton the 4th power of a path, |Aut| = 2 for k ≥ 9; 48, 12, 4 for k = 6, 7, 8) is a state with n3 = 3k − 10 up-neighbours of label weight ≥ 1, so λ_max(A_m) ≥ √(3m+2)/2 for m ≥ 5. Hence **sup_m u*(m) = ∞**: no fixed coupling gives one-step positivity at all slice sizes (NO_GO_SCOPED).

**F67-1.** At m = 4, (y,z,u) = (1/2,1,1), M1 has inertia (12,1,0); the negative eigenvalue 1 − λ_max(A_4) = −0.852513 (NUMERICAL), eigenvector weight on n0 = 5..9: 0, 0.0004, 0.049, 0.500, 0.451 (NUMERICAL).

## 2. Measure comparison (Block C)

m = 4, u = 1: M0 (9,4,0), M1 (12,1,0), G1 (9,4,0), G4 (9,4,0); u = 2: M0, M1, G1 (13,0,0), G4 (9,4,0). M0 at m = 1, u = 1: (1,0,1) (singular).
Thresholds (NUMERICAL): m = 1: M1 0.3467, M0 1, G1 1.1225; m = 4: M1 1.2282 < M0 1.4815 < G1 1.5547.
**G4** = Δ + c_up(u) B_{G1} with c_up = u⁻³+u⁻¹+u+u³ ≥ 4 and 4 λ_max(B_{G1}) > 1: indefinite for every u > 0 (exact, m = 1..4).
Positivity selects no measure.

## 3. All-layer M1 (Block C)

Label-averaged local layer polynomials: c_up = u⁻³+u⁻¹+u+u³, c_flip = u⁻¹ + (3/2)u, B_stay = 1 + (9/10)u². PD windows (bisection, NUMERICAL): m = 1 stacked (0.3634, 2.7518), m = 1 with flips (0.3686, 2.6791), m = 2 stacked (0.6678, 1.4975). Exact never-PD certificates: m = 2 with flips (8 states; (6,2,0) at u = 1), m = 3 stacked (6) and with flips (47).

## 4. Reflection transfer (Block C)

Site RP holds for every u (W symmetric). Link RP needs W PSD: fails at m = 4, u = 1; holds at u = 5/4. T² is PSD for every symmetric T; ln T² exists iff T is invertible. Exact Z_T: m = 2, T = 3: 305/96 (periodic), 193/192 (fixed); m = 4, T = 4: 14469041/165888, 335249/331776. m = 4, u = 5/4 (NUMERICAL): λ₀ 2.4101, |λ₁| 2.0523, gap 0.1607, correlation length 6.22; Perron weight on n0 = 7, 8, 9: 0.0002, 0.188, 0.812. Primitivity exponent 4 (m = 4).

## 5. Slice curvature (Block A)

N1 = N0 + N3 and Σ edge degrees = 6 N3 on an equilateral PL 3-sphere, so the Regge curvature is positive iff N3/N0 < **ρ* = π / (3 arccos(1/3) − π) = 5.698666285718830815…**

## 6. Native D0 and the product candidate (Block E)

Internal (face 5, α = 3/4, dim 32, h PD): D0² = 1, [D0, colour] = 0, [D0, J] = 0, **{D0, Γ_int} = 0**, [D0, Γ_int] ≠ 0, D0 h-self-adjoint, breaks the weak generators; J² = −12, [J, Γ] = 0.
Product D = D_KD⊗1 + Γ_KD⊗D0, Γ = Γ_KD⊗Γ_int: {D, Γ} = 1⊗{D0, Γ_int} = 0 (exact); D self-adjoint for Euclidean⊗h.
Doubled internal model: σ² = 1, σD = Dσ, σΓ = −Γσ: signs (+,+,−), KO 6.
KD factor (CDT complex T = 3, m = 1: N = 450, 15 vertices): first order with J = id fails on 165 vertex pairs; front/back opposite action holds but no unitary J (rank mismatch at 14 vertices, 870 obstruction entries). Python control on ∂Δ⁴: 25 / 0 / 4.
Product: first order fails for C(V)⊗A_F; holds for 1⊗A_F.

## 7. Species polarisation (Block E)

ω² = s = −9/16; e₊ = (1+Ω)/2 rank 16, σ e₊ σ = 1 − e₊ (polarisation, F67-3); e₊ commutes with δ, the doubled Clifford generators and the holonomies; e₊ is not Euclidean-symmetric.
Taste decomposition: Comm(Clifford, δ) on e₊H has Q-dim 8 and is the quaternion algebra (−16/9, −13/12) over L = Q(i), split because −16/9 = (4i/3)²: M₂(L). Explicit idempotent of rank 8: e₊H = S ⊕ S, S irreducible (commutant L). **Taste multiplicity 2.** With the 3 holonomies the commutant is L (Q-dim 2).

## 8. Typed graph (Block B)

158 nodes, 0 violations. DERIVED 26, CONDITIONAL 39, NUMERICAL 1, FALSIFIED 0, NO_GO_SCOPED 8, UNDERDETERMINED 3, BLOCKED 43, OPEN 38. P1 Level-A sink BLOCKED (55 ancestors, 40 non-derived); minimum cut 1 (`P1.CONT.M1_continuum_limit`), 33 single cuts. Single-extension changes X1a…X9: 0, 0, 3, 1, 1, 1, 1, 1, 0, 1, 1; synergy X1a+X1b +1, X7a+X7b +13. With all scenarios: P1 N1–N3 and P2–P6 N2 hold counterfactually; residual repair set {M-1, M-2, critical point, EWSB, one Higgs doublet}.

---

# Part 2 (Blocks D, F, G, H, K) — operations in `Session67Part2Derivation`

Section 8 above is the Part 1 graph state; after Part 2 the graph has **170 nodes, 222 edges, 0 violations**: DERIVED 31, CONDITIONAL 40, NUMERICAL 3, FALSIFIED 0, NO_GO_SCOPED 10, UNDERDETERMINED 4, BLOCKED 44, OPEN 38; 34 single-node cuts of the P1 Level-A sink; gates, repair set and synergies unchanged.

## 9. Standard-CDT branch (Block D; `cdt-action-map-67`, `cdt-branch-67`)

Map: (k₀, k₄₁, k₃₂) = (−κ₀−6Δ, κ₄+Δ, κ₄), det −1, integral inverse; S_count = S_CDT symbolically. Δ-coefficient N₄₁ − 6N₀ = Ξ − 20T with flip excess Ξ ∈ [0, 4]: Ξ = 0 on all 192 stacked configurations (T = 3, 4, 5 samples), Ξ ≠ 0 on flips (368). Affine count rank at T = 4: stacked 3, with flips 4. 1↔4 move: ΔN = (1, 6, 0), ΔS = −κ₀ + 6κ₄.
Gram (unit spacelike, timelike length² t): det Gram₄₁ = t/2 − 3/16, det Gram₃₂ = 3t/4 − 7/16 (thresholds 3/8, 7/12); Lorentzian data have inertia (3,1) for every α > 0; α → −α gives Euclidean-admissible data iff α > 7/12. Regge coefficients at α = 1: k₀ = 5.441399, k₄₁ = k₃₂ = −0.266212, V = 0.0232924 (NUMERICAL values).
Exact branch (stacked transfer W, Z = tr W^T, cross-checked by path enumeration): m = 1, T = 4, M0, (1,1,1): Z = 16, Z_fix = 8, ⟨N₀⟩ = 22, ⟨N₄₁⟩ = 52, ⟨N₃₂⟩ = 46, Var N₀ = 1, Var N₄₁ = 36, Cov = 6; M1: Z = 335233/165888. m = 2, T = 3, M1, (1/2,1/3,1/2): Z = 305/96, Z_fix = 193/192, ⟨N₄⟩ = 29448/305; labelled/unlabelled ratio 1225/6544, Δ⟨N₀⟩ = −9/122. W inertia at (1/2,1/3,1/2): m = 1 (2,0), m = 2 (2,1). Slice densities: max n₃/n₀ = 4/3 (m = 1), 11/7 (m = 2) < ρ* = 5.69866; first negatively curved slice needs n₀ ≥ 15. Conditional on X1a, X1b, X2.

## 10. Majorana / σ / hypercharge (Block F; `majorana-product-67`)

Face 5, α = 3/4: 16 first-order KO-6 Majorana blocks, 2 Y₊-neutral. Invariants tD = 64, qD = 64, t₂ = 48, t₄ = 576, q₂ = 192; product identities for D_KD⊗1 + Γ⊗X hold exactly. Unweighted spectral class: argmin on the Higgs axis, σ = 0 (NO_GO_SCOPED for X7b); weighted class: least weight with σ ≠ 0 is 3 (UNDERDETERMINED). Under σ ≠ 0: ray a = b (Y₊ = T3R + (B−L)), residual algebra dim 12, kernel order 6, B−L anomaly traces 0, dim ker Y₊ = 2.

## 11. Family index (Block G; `family-flux-67`, `lattice-twisted-index-67`)

Chiral blocks (Γ, colour, Casimir, t, l, dim): (−1,1,0,−1,−1,2), (−1,1,0,1,−1,2), (−1,3,0,−1,1/3,6), (−1,3,0,1,1/3,6), (1,1,−25,0,−1,4), (1,3,−25,0,1/3,12). Universal rays in span{T3R, B−L}: 0. Index on a closed oriented surface = qQ per block, never uniform (NO_GO_SCOPED). Lattice Wilson–Dirac (m = −1) on L×L tori: index −k at L = 4, 6, 8 (k = 1: positive/negative 17/15, 37/35, 65/63), gap 0.80–0.95 (NUMERICAL).

## 12. Radion (Block H; `radion-classify-67`)

V = b^−n P(x), x = b^−2, Q = nP + 2xP′. Native {Λ, B}: x* = −nΛ/((n+2)B), Q′ = (n+2)B, V(b*) = 2Λb*^−n/(n+2) ⇒ every minimum AdS (symbolic n). Quadratic: disc Q = (n+2)²B² − 4n(n+4)ΛC; window r = ΛC/B² ≤ (n+2)²/(4n(n+4)) (w₂ = 1/3, w₆ = 4/15), Minkowski at r = 1/4 (x* = 2, m² = 4 at n = 2), dS for 1/4 < r < w_n; n = 2: r = 3/10 dS, 1/2 none; n = 6, r = 1/8 AdS. Casimir witness (n = 2, P = 3 − 3x + x⁴): dS.

## 13. Extension independence (Block K; `extension-independence-67`)

55 pairs: 20 independent (scoped countermodels), 2 implied (definitional), 0 contradicted, 33 unknown. Largest proved pairwise-independent set {X2, X4, X7b, X8} (brute force, mask 788). Level-A minimal union {X5, X6, X7a, X7b, X8} (mask 992); Level-B union empty (no gate reachable). Joint independence proved only for X4.
