# Session 66 mathematical results (T1821–T2120)

Input `1935038b13f459fc62aa45af92ada5d2cd19c677` (branch `ccdr-derivation-audit`). All results come from `Session66Derivation` (18 operations, registered as `CCDRFinitePath.*-66`, flows `DAOModuleFlow.*66`). They are tested in `Session66CriticalDerivationTest` (18/18) and independently recomputed by `tools/session66/verify_session66.py` (42/42). Physical inputs (alpha, fugacities, n, Lambda, k, g, flux, F, p, q, monopole g, N) are operation arguments. SM NOT_DERIVED, 0/36. P1–P6 are independent.

## 1. Action (T1836–T1855)
- **Source reading.** Synthesis §1.4 states Z = Σ_T exp(−S_Regge), with Weyl² only at k ≥ 5. CCDR l.3493-3497 states the spectral action, with f unspecified. Four things are not stated: whether T is labelled or unlabelled, the couplings, the Wick prescription and the scale.
- **Combined ensemble.** 192 stacked + 368 non-stacked = 560 configurations (T = 3..5, m = 1).
  - The ten-count rank is 4, compared with 3 on the stacked part only.
  - Hinge histogram ranks: full 23, timelike 21, spacelike 4; counts + timelike 22; 27 signature classes.
- **Non-uniqueness theorem (finite, exact).** There are 5002 pairs of non-stacked configurations with equal (N0, N41, N32, T) and different local hinge data. Example: R2 = 416.9206 vs 432.4831.
- **Exact Schlaefli derivative.** dΘ/dα = (da_t/dα) Σ_timelike θ_h.
  - At α = 3/4: k0′ = 4.4429, k41′ = −0.6836, k32′ = 0.4282, which agree with the finite differences.
  - Jacobian det 0.0980 ≠ 0. (G, Λ, α) is a genuine three-parameter family.
- **Minimal extension.** "The action is the Regge action of the AJL metric" plus three numbers. This is an EXTENSION, not derived.

## 2. Measure and positivity (T1856–T1865, T1887–T1895)
- M1 = groupoid cardinality and M0 = iso-class count (Burnside). The manuscripts' Σ_T does not decide between them.
- Exact Sylvester LDLᵀ inertia (pos, neg, zero), which agrees with Descartes in all 13 cases:

| m | M0 | M1 | G1 | G4 |
|---|----|----|----|----|
| 1 | (1,0,1) | (2,0,0) | (1,1,0) | (1,1,0) |
| 2 | (2,1,0) | (3,0,0) | (2,1,0) | (2,1,0) |
| 3 | (5,1,0) | (6,0,0) | (4,2,0) | (4,2,0) |

- Extended non-stacked groupoid transfer (m = 1): 3 states, inertia (2,1,0).
- **Selection (CONDITIONAL).** Link reflection positivity selects **M1** among the four tested measures on the stacked sector. Only M1 admits H = −ln T there. The extended M1 transfer is the next task (T2121).
- Inertia is a similarity invariant. Therefore M1 and G1 are not related by any positive diagonal similarity, even at m = 1 where their partition functions are absorbable.

## 3. Local layers and the non-stacked ensemble (T1866–T1886)
- Layers / orbits under the region group (orbits under the orientation-preserving subgroup in brackets):

| Region | Layers | Orbits |
|---|---|---|
| Stay | 24 | 1 (2) |
| 1-4 | 96 | 4 (8) |
| Bipyramid stay | 208 | 20 (36) |
| 2-3 | 250 | 26 (45) |
| 3-2 | 250 | 26 (45) |
| 4-1 | 96 | 4 (8) |

  Time reversal maps the regions to each other bijectively.
- In the flip regions, the 18 of 96 label orders that admit no layer form 2 group orbits, so the obstruction is intrinsic.
- **FALSIFIED (F1).** The minimal-N32 representative rule is not canonical: there are 7 distinct N32 histograms, and 166 of 250 layers are discarded.
- **Topology certificates.** All 16 (T = 3) and 76 (T = 4, 20 with flips) configurations are:
  - closed and orientable, with χ = 0;
  - Betti (1,1,0,1,1) over F2 and F_p;
  - PL manifolds, since every vertex link reduces to ∂Δ⁴.
  - Slice graph: 8 classes; 1 component under all moves, 5 under stellar moves only.

## 4. Curvature, metric, Dirac (T1910–T1911, T1926–T1955)
- **Equilateral slices.** R > 0 iff N3/N0 < ρ* ∈ [5.6986, 5.6987]. C(4,15) (N3 = 90) is a PL 3-sphere with R < 0, so S³ topology does not imply positive curvature (F5).
- **Gram determinants.** det Gram41 = −3/16 + t/2 and det Gram32 = −7/16 + 3t/4. Euclidean admissibility requires t > 3/8 and t > 7/12. In the Lorentzian case there is exactly one negative direction.
- **Well-centredness.** The (4,1) simplex is not well-centred (its circumcentre lies on a facet), so the diagonal DEC Hodge star fails. The (3,2) simplex has minimum barycentric coordinate 1/8.
- **Refinement no-go.** T_k(1/3) has denominator 3^k, so no regular unit-tetrahedral subdivision exists. Midpoint subdivision gives inner diagonals 7/16 and 1/2. No CDT-class refinement exists.
- **Kähler-Dirac on a non-stacked carrier** (f-vector 23, 126, 274, 285, 114):
  - d∘d = 0;
  - index = χ = 0, and the kernel has 2 even and 2 odd forms;
  - the Clifford commutant has dimension 16, giving 4 tastes;
  - FEM λ1 = 3.899 vs graph 4.194; max d_s 2.755 vs 2.764 (NUMERICAL).

## 5. CCDR-RVM-KK radion (T1896–T1925)
- **Potential.** V_E(b) = b^−n P(b^−2), with P = Λ + Bx + Cx² + (f/2)xⁿ, Q = nP + 2xP′, and minima where Q′ > 0.
- **Stationary points.** Exact Sturm isolation agrees with sympy on 9 parameter sets.
- **Results.**
  - With only the native term, the radion runs away.
  - Every minimum found is AdS.
  - The kinetic coefficient n(n+2)/4 > 0, so there is no ghost.
- **ν_eff.** ν_eff = 1 − F − cF′ is exact for a given F. F itself is only declared (CONDITIONAL).

## 6. Real structure, species, Higgs/Yukawa (T1956–T2005)
- **Doubling.** Doubling over L = Q(√s), with s = −9/16 at α = 3/4, gives species projectors e± that are idempotent and commute with Clifford and the holonomies. However:
  - σe₊σ = e₋, and J′ = σω̃ (with J′² = s < 0) also swaps them;
  - only 0 and 1 are J-invariant idempotents.
- **Consequences.** There is no covariant Majorana channel, and the KO dimension is undetermined.
- **Higgs / Yukawa.** These are BLOCKED because there is no native D_F. Gauge-covariant Yukawa blocks are universal, so there is no mixing.

## 7. Lens / Hopf / monopole (T2006–T2030)
- **Exact η(0)** (Java Hurwitz–Bernoulli = Python generating function):

| Lens space | η(0) |
|---|---|
| L(2,1) | ∓1/4 |
| L(3,1) | −4/9 |
| L(4,1) | −5/8, 3/8 |
| L(5,1) | −4/5 |
| L(5,2) | 0 |
| L(7,3) | −4/7 |
| L(6,1) | −35/36, 19/36 |

- Orientation reversal negates the η multiset over spin structures; for even p it exchanges them (F3).
- There are no zero modes. The smallest level is 3/2, except L(4,1) with ε = −1, where it is 5/2 (F4).
- The monopole has |g| zero modes, where g is an input. Family numbers are therefore never derived.

## 8. P2, P3, P4–P6 (path-native; T2031–T2100)
- **P2 BD action** (N = 200, 5 seeds), NUMERICAL:
  - κ = 0: 83.2 ± 19.6; κ = 1: −10.8 ± 19.9; κ = −1: 10.4 ± 34.7;
  - Myrheim–Meyer dimension 1.987 (κ = 0) and 1.898 (κ = 1);
  - the values are dominated by boundary effects.
- **P3 rank-one CFS.** S ≥ S_lb(N) = N⁻²[8N + 2N(N−2)²/(N−1)], attained iff N ≤ 4. Brackets: N = 5 [5/2, 67/25]; N = 6 [12/5, 8/3]. A DA/O coupling is impossible in spin dimension 1.
- **Two-Tier algebra.**
  - Der(O) = 14, colour stabiliser 8, non-derivation u(4) = 16, envelope End(R⁸).
  - comm(L_O) = R; the left commutant of C⊗H⊗O = 8 (direct 64×64).
  - The rank-one selector is unique only up to automorphism, and the declared Z2 exchanges it.

## 9. Anomaly, crystallography, graph (T2101–T2120)
- Both derived carriers are vector-like (16/−16 and 4/−4), so the anomaly cancels automatically.
- D4 triality has order 3 (det 1). A4 has det 5, so it is not D4.
- The rank-4 crystallographic orders are 1, 2, 3, 4, 5, 6, 8, 10, 12. None of this produces a needed invariant.
- The six-path graph has 35 nodes: 9 derived, 3 conditional, 2 numerical, 14 obstruction, 7 blocked. SM 0/36.
