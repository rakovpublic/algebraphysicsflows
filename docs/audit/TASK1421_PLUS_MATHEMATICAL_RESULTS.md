# Session 59 (T1421–T1450) — mathematical results, P1 CDT–DA/O

Input `c76afe0` (branch `ccdr-derivation-audit`). **SM NOT_DERIVED; 0/36 gates.** All results exact (Q or L = Q(√d)); levels: 1 abstract, 2 adjoined-field, 3 native carrier, 4 compactification-conditional, 5 physical SM.
All numbers below come from `mathematics.topology.Session59P1Derivation` (registered as `CCDRFinitePath.*-59`, typed flows in `DAOModuleFlow`), carrier `[face, α] = [5, 3/4]` unless stated.

## 1. Colour identification ψ is derived over L (T1427–T1429) — PROVEN_COMPUTER_ASSISTED, level 2
* **Over Q no isomorphism:** Killing determinant square classes 1 (P1) vs 3 (Dixon); unique invariant cubic each, ⟨d,d⟩ classes −30 vs −10 with ratio class 3 = class(−γ), γ = −12. So the two colour algebras are Q-forms that become isomorphic only over L = Q(√3).
* **Construction:** a non-central rational involution x of the triplet commutant gives e = (P_t + x)/2 and 6-dim rational irreducible submodules V_P, V_D (one invariant form each, J-stable). Ĵ-Gram–Schmidt (a = 1/12, 20/529, 437/6400), λ = 1/(a₀a₁a₂) = 88320/19, orthonormalisation by exact norm equations (e.g. 1/160 = (3/40)² + (1/40)²). Then Y Ĵ = J_D Y and YᵀH_D Y = λH_P exactly; ψ(x) = YxY⁻¹ ∈ span_L(Dixon colour), invertible, 0 bracket / 0 trace-form failures.
* **Bridge:** {X : XĴ = J_D X, Xc = ψ(c)X} has L-dimension 16 with an invertible witness satisfying every equation. Probe runs: faces 16, 10, 4 give the same structure (λ = 87480/7, 471040/1377, 66240/17).
* Consequence: graph node 38 (ψ) supplied → derived; node 2 (bridge) derived over L. **Not closed:** node 37 (L) is still adjoined.

## 2. Semilinear real structures (T1424–T1426)
* NumberFieldMatrix gained σ-semilinear maps (composition, inverse, Weil restriction, Galois-descent fixed dimension, semilinear intertwiners).
* **Galois doubling (PROVEN_COMPUTER_ASSISTED):** on Res_{L/Q}H (dim 64) σ is Q-linear, σ² = 1, σĴσ = −Ĵ, commutes with J, colour, weak, Γ, D0, orthogonal for Tr h. Hence Res H ⊗ R ≅ H ⊕ H̄ with σ the particle/antiparticle swap.
* KO signs: σ gives (1,1,1) = KO 0 but 54 failing order-zero colour pairs; Γσ has ε′ = −1 (no even KO).
* **Order-zero NO_GO (scoped to the undoubled carrier, any U):** Comm(colour, Γ, D0) has dim 24; the Q-simple ideals of its triplet part have dim 6 < 8, and rank P_s = 8 < rank P_t = 24, so no invertible U (linear or semilinear, any field) gives U colour U⁻¹ ⊂ Comm(colour). Same for the odd variant (dim 48). Charge conjugation: 0 colour-equivariant J-antilinear maps on the triplets (32 on singlets). Doubled carrier: OPEN.

## 3. Native square root (T1430) — NO_GO, scoped
Comm(C, J, Γ, D0, weak) = K ⊕ K, K = Q(√γ) = Q(√−3), dim 4, commutative; √(−γ) = √12 ∉ K. The native K = IJ (I = W₂ + D0W₂D0, I² = −1) satisfies K² = 12 but breaks the weak algebra (Comm without D0: dim 20, centre 8).

## 4. Hypercharge ray (T1431/T1432) — NO_GO, equal types
S commutes with colour, J, Γ, D0, is an h-isometry, preserves span(weak) and B−L, and S T3R S = −T3R: no automorphism-equivariant selector of Y = T3R ± BL exists; spectral moments Tr(D0 ± T3R + BL)^k agree for k = 2, 4, 6. Face 4 (mixed): S reverses T3R but is not an h-isometry (scope as F58-1).

## 5. B−L / Majorana (T1433) — NO_GO, scoped
Majorana-type space dim 6, all of B−L charge (ad(BL)² = −48; face 16: −72); BL-invariant part 0.

## 6. Higgs (T1434) — PARTIALLY_PROVEN
F_sa (dim 4): orbit of D0 is the 3-sphere ⇒ every invariant potential on F_sa is radial in all degrees. Full Γ-odd colour/J-compatible fluctuation space Y: dim 16, g-stable, 16 invariant quadratics, generic orbit dim 4 ⇒ non-radial invariants exist only off the Higgs sector, coefficients not native.

## 7. Compactification (T1435–T1437)
M4 × Sⁿ Einstein product: Λ₄r² = n − 1, Λ_D r² = (D−2)(n−1)/2 (CONDITIONAL on the product ansatz). Round Sⁿ Dirac: |λ_k|r = n/2 + k, multiplicity 2^[n/2]·C(k+n−1,k), no harmonic spinors. Index 0 untwisted; S² with O(q) twist has index q (Riemann–Roch) — chiral zero modes need a supplied flux: BLOCKED_WITH_EXACT_REASON.

## 8. Order three and lattices (T1438, T1447) — CONDITIONAL
Class −3 carriers: ω = (−1 + J/2)/2 is a native central order-3 element acting by one character (equivariant index 0: not a generation symmetry). det(1 − C_ω) = 3 = det A₂ Cartan = |Z(SU(3))| = #fixed points of T²/Z₃; class −2 carriers (face 16): only −1, 4 fixed points. Using these requires a supplied compactification.

## 9. BV (T1439) — PARTIALLY_PROVEN
CE cohomology of the 13-dim P1 gauge algebra in all degrees: Betti [1,2,1,2,4,3,3,3,3,4,2,1,2,1] = (1+t)²(1+t³)²(1+t⁵), total 32, d² = 0. Full local H(s|d) in all weights relies on Barnich–Brandt–Henneaux (CONDITIONAL, literature).

## 10. Six paths (T1441–T1446)
| path | causal centre dim | causal complex class | algebra class | map in source | status | extension needed |
|---|---|---|---|---|---|---|
| P1 CDT→DA/O | 4 | 3 | 1 | derived over L | CONDITIONAL (L adjoined) | 2 |
| P2 CST→DA/O | 1 | none | 1 | stub (empty) | BLOCKED | 2 |
| P3 CFS→DA/O | 2 | 1 | 1 | stub (empty) | BLOCKED | 1 |
| P4 CDT→Two-Tier | 4 | 3 | 1 | none | BLOCKED | 2 |
| P5 CST→Two-Tier | 1 | none | 1 | supplied encoding | SUPPLIED | 2 |
| P6 CFS→Two-Tier | 2 | 1 | 1 | not constructed | BLOCKED | 1 |

## 11. Graph (T1422/T1440)
51 nodes / 93 edges, acyclic, longest chain 18; derived 17, conditional 15, supplied 1 (node 37, L), NO_GO 11, blocked 7; minimum cut 6; 31 non-derived ancestors of the 4D action. 31 nodes depend on L; 14 non-derived ancestors are independent of L.
