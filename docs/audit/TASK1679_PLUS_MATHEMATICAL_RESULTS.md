# Session 64 mathematical results (T1679–T1744)

Input `20d94f5`. All values are computed by `Session64Derivation` (operation names `CCDRFinitePath.*-64`) and asserted in
`Session64CriticalDerivationTest`; items marked (Py) are also checked by `tools/session64/verify_session64.py`. SM NOT_DERIVED.

## R1. Slice catalogue and moves (T1684, T1685)
* Triangulated 2-spheres reachable by bistellar moves, n = 4..8: 1, 1, 2, 5, 14 classes (Py). 3-spheres from ∂Δ⁴, n = 5, 6, 7: 1, 2, 5 classes (Py); class graph 8 nodes, 9 edges, connected.
* Stellar moves preserve f₁ − 4f₀ + 10; the stellar component equals the stacked (LBT-equality) sector for n ≤ 7 (Py).

## R2. Layered configurations and action (T1684, T1686, T1687)
* T = 3, m = 1: 16 periodic configurations, all closed, foliated, F₂ Betti (1,1,0,1,1).
* Exact count relation N41 = 6 N0 − 20 T (F64-1 corrects the draft N32 claim).
* AJL Regge sum at α = 3/4 over 192 configurations: R = 3.6852 N0 − 0.3392 N32 + 2.5258 T, residual 0; Σ A δ³ residual 0.0907 (outside the span).
* Gram dets at α = 3/4: Lorentzian −9/16, −1; AJL Euclidean 3/16, 1/8; reflection 9/16, 1.

## R3. Transfer matrices (T1689–T1692, T1741)
* Orbit measure m = 2: 3 states, inertia (2,1,0) (Py); Z₃(y = 1/2, z = u = 1) = 8061/4398046511104 (Py); 40 labelled histories.
* Aut measure m = 3: 6 states, positive definite; 440 labelled histories. Orbit and Aut measures differ (Py).

## R4. Phase diagnostics (T1698–T1701)
* χ_max(T) = 1.0667 → 1.2052 (T = 3..8), χ_∞(2) = 1.2071, χ_∞(1) = 0.25, ratio 4.8284; Binder at the peak 0.4271 → 0.2281.
* Positive-polynomial Z_T and Perron–Frobenius simplicity ⇒ no non-analyticity at finite T or bounded m.
* Dimensional observables: Myrheim–Meyer of chain(4) × chain(5): fraction 9/19, estimate 2.0718 (Py); slab dual d_H 1.5025 / 1.1979; random stacked slices d_H 2.0287.

## R5. Spectral re-audit (T1681)
* L = 3 periodic slab dual graph: 60 nodes, 5-regular, gap 0.0569; max log-symmetric d_s 1.9762; agreement with cdt-ensemble-63 at 1e-4 (Py).

## R6. Reduction law (T1697, T1703)
* Rule A: 166 events, order independent, confluent; 46 saturated cells. Rule B (weight 2): 48 events, 24 distinct finals; 2393/3125 non-confluent C₅ loads (Py: rule A confluent on all loads).

## R7. χ–RVM (T1704–T1709)
* Exact energy-constraint conservation for F(χ)R/2 + scalar + matter in D = 4, 7 (Py, independent EL route); ν_eff = 1 − F/F₀ = −2/15 at the test point.
* Gauss–Bonnet FLRW factor n(n−1)(n−2)(n−3): 0 (D = 4), 360 (D = 7). Static backgrounds: H-terms vanish, V_E ∝ b^(−nInt): runaway.

## R8. Temporal order (T1711–T1714)
* λ₁/λ₀ = 0.1162, correlation time 0.4646 layers; G(dt) shift invariant and reflection symmetric.

## R9. Species and continuum (T1715–T1722)
* [Q(√3, √5, √13) : Q] = 8 (Py); 40 closed rational hinges, base with 3 hinges among 25 bases; commutant 16 → 8 → 2; ω_R² = −9/16.
* Face transport of ω_R: 29 faces up to sign, 16 up to proportionality, 0 otherwise. G(n,n) = −18; Λ(G) inertia (8,8); Λ(g_E) (16,0).
* Refinement: cos dihedral 1/3, deficit 2.5903 (Py), R² = 3/8, volume ×4; λ₁ = 5, 4, 3.5858, 3.6972.

## R10. Matter (T1723–T1732)
* Face-5 carrier: 16 first-order Majorana blocks; Hessian inertia (16,0,0) at v² = 1/2; B−L unbroken; all listed chiral traces 0.
* Y dimension 16, Goldstone rank 3, physical 13; stabiliser 9 of 13 generators.

## R11. Six paths and graph (T1733–T1738, T1682)
* P2 causal diamond r = 4: fraction 5/11, MM 2.1262. P5 window homomorphism flag 1.
* P1 graph: 21 nodes, 30 edges; 4 derived, 2 conditional, 10 numerical/no-go, 5 blocked.
