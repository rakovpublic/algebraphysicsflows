# Session 60 — mathematical results (T1451–T1500)

Input `7c3ad6a94ec8b20f42fa58386230a0dca2874d11` (branch `ccdr-derivation-audit`), 2026-12-15. All statements are exact (rational or number-field arithmetic). Face 5 means the
glued pair of slab face 5 at CDT parameter α = 3/4 (types 2|2, g(n,n) = −12, L = Q(√3)). "Scoped" NO_GO means: within the stated class of constructions only.
Physical Standard Model: **NOT_DERIVED** (0/36 gates).

## 1. Doubled carrier and real structure (T1456–T1461, `doubled-real-structure-60`)

* **Carrier.** Res_{L/Q} H = H ⊗ M₂ (dim 64), σ = 1 ⊗ Gal. With F = [[1, g], [1, −g]] (g² = d = 3) the split model over L is H ⊕ H̄, Tr_{L/Q} h = Φᵀ (h ⊕ h) Φ.
* **Galois action.** σ² = 1, σ Res(Ĵ) σ = −Res(Ĵ), σ commutes with Res of J, Γ, D0, colour and weak, and is Tr h-orthogonal; h has signature (32, 0).
* **No rational chiral grading.** A grading equal to Γ on one component and −Γ on the other would be Γ ⊗ e with e ∈ L, e² = 1, e ≠ ±1: impossible. Γ ⊕ −Γ exists only through m_δ/δ.
* **KO signs.** J = σ, D = D0 ⊕ D0: Γ ⊕ Γ gives (ε, ε′, ε″) = (1, 1, 1) → KO 0; Γ ⊕ −Γ gives (1, 1, −1) → KO 6 (also checked in the Python verifier table).
* **Chiral bimodule.** π_χ(a) = a ⊕ 0, π_R(b) = 0 ⊕ b* (b* = h⁻¹bᵀh): opposite law exact, π_χ faithful (13), σ exchanges left and right; the gauge action π_χ(a) − π_R(a) = a ⊕ a = Res(a) is rational, π_χ itself is defined only over L.

## 2. Order zero, first order, Majorana (T1458, T1459, T1471, T1472, `doubled-order-zero-60`)

* Galois-diagonal action: 60 of 169 generator pairs violate order zero (54 colour pairs). Chiral bimodule: 0 violations; π_R(g) ⊂ Comm(π_χ(g)) (dim 1036 = dim Comm_H(g) + n² + n·dim V + n·(n − dim U) = 12 + 1024 + 0 + 0).
* Any right colour action commuting with colour, Γ, D0 vanishes on the triplets: Comm(colour, Γ, D0) has dim 24, its largest Q-simple triplet ideal has dim 6 < 8.
* **First order ⇔ A(U) ⊆ V** for the Majorana block A (AJ = −JA, h-symmetric; KO6: AΓ = ΓA, KO0: AΓ = −ΓA), U = gH, V = H^g.
  Left algebra colour: (U, V) = (24, 8), admissible 60 (KO6) / 56 (KO0); + weak: (28, 4), 30 / 32; + T3R: V = 0 → 0; + B−L: 0. No admissible block commutes with B−L.
  **NO_GO (scoped):** a first-order Majorana term is incompatible with T3R or B−L in the left algebra and always carries B−L charge.

## 3. Native origin of L (T1463–T1465, T1468, `native-root-stabilizer-60`, `cdt-dao-coupling-60`)

* **Geometric class.** For each simplex of the glued pair, J² = g(n,n) where n is the unit slice normal and e4² = g(n,n) in the Cayley–Dickson construction O_γ. Hence
  L = Q(√(−g(n,n))) is the field of the unit normal. For face 5 both simplices give g(n,n) = −12, class 3; the class and the causal type are invariant under all 120 vertex
  orders of each simplex (240/240).
* **Root family.** K(c) = I(c) J, I(c) = W(c) + D0 W(c) D0. The I_k anticommute pairwise and K(c)² = −γ q(c) with q = (12, 1, 12) positive definite; exactly one coefficient is a
  rational square, so K_k is a root of −γ for one coordinate direction (k* = 1).
* **Stabiliser.** For k* = 1 the stabiliser in the 13-dim gauge algebra has dim 10 = su(3) (8) + W1 + B−L; T3R is broken; K is h-symmetric, Γ-even, commutes with J and D0
  and is S-odd. Every root breaks SU(2)_weak → U(1): **L is native as a field class, but its algebraic realisation requires a symmetry-breaking choice (CONDITIONAL).**
* **Residual commutant.** Comm(colour, Γ, D0) filtered by J and the stabiliser generators: dim 8, commutative, K central, Q[K] = L; K is not in the weak-compatible
  commutant; no K_k separates the rays T3R + c·BL; 2 of the K_k are S-odd. **NO_GO (scoped):** the root family gives no hypercharge selector.

## 4. S-automorphism domain (T1466, T1467, `equal-type-domain-60`)

Scan of faces 0–44 at α = 3/4: 29 admissible (16 not admissible). All 20 equal-type faces satisfy the automorphism theorem (S² = 1, S commutes with colour, is an
h-isometry and reverses T3R; k = 8, F_sa = 4). The 9 mixed faces (4, 6, 7, 19, 20, 21, 30, 38, 43; types 2|3): S is not an h-isometry, still reverses T3R (k = 4, F_sa = 1).
Summary row [29, 20, 20, 9, 0, 9, 16, 0]. Other α values: NOT_RUN_RESOURCE_LIMIT.

## 5. Higgs, Yukawa, charges, flux (T1469, T1470, T1473, T1474, T1478, `higgs-yukawa-spectral-60`)

* Y = {h-sym, Γ-odd, commuting with colour and J}: dim 16, End_g(Y) dim 32 (2 isotypic components), F_sa ⊂ Y, D0 ∈ Y, gauge-orbit tangent of D0 dim 3, 16 invariant
  quadratics. Tr φ⁴/(Tr φ²)² is non-constant on Y and equal to 1/32 on F_sa.
* Spectral action: only Tr Φ² and Tr Φ⁴ enter, with two free moments (f₂Λ², f₄); the D0-ray minimum t² = f₂Λ²/(2f₄) is fixed only by the moment ratio; 15 invariants stay
  undetermined (PARTIALLY_PROVEN).
* End_{g,J}(H): dim 12 (4 on H+, 8 on H−), commutative ⇒ multiplicity-free: **one family**, 6 irreducible types, no mixing angles.
* Charges: distinct eigenvalues T3R² 2, BL² 2, (T3R ± BL)² 6 each, equal spectra; smallest/largest |BL|² = 1/9.
* Flux lattice (conditional on a U(1)_{B−L} monopole on S²): minimal/singlet |BL| = 1/3 ⇒ q_min = 3; S² index 1 per triplet state, 3 per singlet state per q_min; q free.

## 6. RVM-KK radion (T1475–T1477, `rvm-kk-radion-60`)

V(r) = 2Λ_D r^{−n} − n(n−1) r^{−(n+2)} + C r^{−3n} (product ansatz M4 × Sⁿ, Einstein frame). n = 5 (all n = 2..12 in the Python verifier):
no flux: 2Λ_D r² = 28, V* r⁷ = 8, V″ r⁹ = −280 (dS maximum); pure flux: C r^{−8} = 28/3, V* r⁷ = −32/3, V″ r⁹ = 1120 (AdS minimum);
Minkowski: 2Λ_D r² = 16, C r^{−8} = 4, V″ r⁹ = 320 = 4n(n−1)² (stable; ratios only). CONDITIONAL on the ansatz.

## 7. Six paths (T1483–T1497, `Session60CausalPaths`)

* **Common capability (T1496): Pauli presentation map.** Generators s_x, s_y, s_z, i with s_a² = 1, s_x s_y = i s_z (cyclic), i central, i² = −1; Q-dimension 8 (= M₂(Q(i))).
  A homomorphism is defined by images satisfying the relations and verified on all 64 basis products; covariance under the cyclic point relabelling
  u = (1 − i(s_x + s_y + s_z))/2 (u s_x u⁻¹ = s_y, verified in Java and Python).
* **P1 (T1484/T1485).** `CDTToDAO_Coupling.fromSlabFace`: Res_{L/Q}(X) is 32 × 32 of rank 32, L-linear, witness equations exact, bridge L-dim 16. Supplied: α and the Dixon target.
* **P3 (T1488/T1489).** Comm(colour_D, J_D): dim 16, centre 4, two components of dim 8, both split (rational matrix units derived: e = (P + x/q)/2, e12 = e c (P − e), e21 by a
  linear solve). Map: i ↦ J_D, relations exact, 0/64 failures, rank 8, colour/J compatible, covariant; centraliser of the image dim 4 ⇒ unique up to inner automorphisms of the
  commutant and i ↦ −J_D. Not variationally selected.
* **P6 (T1494/T1495).** s_k ↦ i ⊗ q_k ⊗ 1, i ↦ i in the Two-Tier algebra: relations exact, 0/64 failures, rank 8, 0 associators with all 128 basis elements, L_φ is a
  representation on Q¹²⁸, inside the left nucleus, commutes with the Z2 element u and with the 7 octonion units. Boundary/fold map still UNRESOLVED.
* **Radical-square lemma (P2, P4, P5; T1486, T1487, T1490–T1493).** Let A be a finite product of central simple algebras of degree 2 and N ⊂ A a nilpotent subalgebra.
  Then N² = 0. *Proof.* Project to a component B (degree 2 over its centre F). The image N_B is a nilpotent subalgebra; over the algebraic closure it is simultaneously
  strictly triangularisable in M₂, hence contained in a 1-dimensional strictly upper-triangular space, whose square is 0. ∎
  Consequently every homomorphism ρ: I(C) → A kills N(C)² and factors through I(C)/N(C)², which depends only on the Hasse diagram; if C contains a 3-chain, ρ is not faithful.
  Targets: Comm(colour_D, J_D) (two degree-2 components over Q(J_D P)); the Two-Tier left nucleus A + A u ≅ A × A, A = C ⊗ H ⊗ 1 ≅ M₂(Q(i)) (dim 16, u central, u² = ±1).
  Data: causal diamond r = 2: |C| = 15, dim I = 70, dim N = 55, dim N² = 35, N⁵ = 0; layered CDT [3,3,3]: 9 vertices, 15 relations, dim I = 24, N 15, N² 5, N³ = 0.
  Positive case (T1497): T₂(Q) embeds into the triplet component and into the Two-Tier nucleus by matrix units. Scope: algebra homomorphisms into these targets
  (for P4/P5: left-multiplication representations); maps that are merely linear are not covered.

## 8. Graph (T1462, T1498, `p1-derivation-graph-60`)

60 nodes / 115 edges, acyclic, longest chain 20; derived 21, conditional 20, supplied 0, NO_GO 12, blocked 7; min vertex cut 6; 35 unresolved ancestors of the 4D action
(9 NO_GO), 34 non-derived ancestors excluding the sink; node 47 (native root search) has the most open descendants (38). 37 nodes depend on L, 33 on ψ.
