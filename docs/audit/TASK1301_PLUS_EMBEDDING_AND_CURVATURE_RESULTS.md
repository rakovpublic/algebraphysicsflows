# T1301+ Embedding and curvature results (Session 55)

All values are exact rationals produced by `mathematics.geometry.HypersphereGeometry`, which uses stereographic rational jets (`ExactJet`). They are independently recomputed with sympy in hyperspherical angles (`tools/test_task1301_plus_independent.py`).

## §1 Intrinsic geometry of S^D(R) (T1304)

- **Metric and curvature.** g_ij = 4R⁴/(R²+|u|²)² δ_ij, R_ijkl = (g_ik g_jl − g_il g_jk)/R², Ric = (D−1)g/R², Scal = D(D−1)/R² and G_ij = −(D−1)(D−2)g_ij/(2R²).
- **Geodesics.** Great circles satisfy the geodesic equation exactly (residual 0).
- **Example values.** At D = 3, R = 5/2: Scal = 24/25. The total volume of S³ is 2π²R³ (sympy).

## §2 Extrinsic geometry (T1305)

- **Normal and curvature.** n = X/R is a unit vector orthogonal to the tangent frame. K_ij = h_ij/R, the shape operator is id/R and H = D/R (D = 3, R = 5/2: H = 6/5).
- **Gauss and Codazzi.** Gauss R_ijkl = K_ik K_jl − K_il K_jk holds exactly; contracted, Scal = H² − |K|². The Codazzi residual is 0.
- **Normal reversal.** n → −n gives K → −K and H → −H. Gauss (quadratic in K), Codazzi and the intrinsic geometry are invariant.
- **Beez–Killing rigidity.** For D ≥ 3, K is determined by h up to sign.

## §3 Nearly-flat limit (T1306), ε = r²/R²

| Quantity (D = 3) | Series |
|---|---|
| geodesic-sphere area ratio | 1 − ε/3 + 2ε²/45 + … |
| ball volume ratio | 1 − ε/5 + 2ε²/105 + … (Gray: −Scal r²/(6(D+2)) ⇒ −1/5) |
| Riemann normal coordinates | g_ij = δ_ij − (1/3) R_ikjl x^k x^l |
| geodesic deviation J(r)/r | 1 − ε/6 + … |
| Laplacian / conformal scalar / Dirac | l(l+2)/R², (l+1)/R, (k+3/2)/R |

Every correction is O(ε) and vanishes as R → ∞ at fixed r. The Gray coefficient was checked symbolically for D = 2…5.

## §4 Weak deformations (T1307)

The deformation is X_ε = (1 + εφ)X₀ with φ a degree-l harmonic. The first-variation formula δScal = −2(D−1)φ(D − l(l+D−1))/R² is confirmed against the exactly deformed metric to O(ε²); at D = 3, R = 2 the l = 0 mode gives δScal = −3.

- **l = 1 and rigid translation.** No first-order intrinsic change: this is a translation plus a tangential diffeomorphism.
- **l ≥ 2.** Genuine shape modes.
- **Area Jacobi operator.** Eigenvalues (l(l+2) − 3)/R², i.e. −3, 0, 5, 12, 21 at unit R. The sphere is volume-constrained stable.
- **What deformations cannot change.** Topology, spin structure and all indices.
- **Finite-group-invariant (crystallographic) deformations.** These are controlled perturbations. Their first-order Dirac shifts were not computed (OPEN).

## §5 Topology (T1308)

Computed with our own integer Smith normal form.

- **Spheres.** H_*(S^D) = (Z, 0, …, 0, Z) for D = 1…6.
- **S³ in detail.** H²(S³) = 0, H³(S³) = Z, H¹(S³;Z₂) = 0 and π₁ = 0.
- **Consequences for S³.** Every line bundle is trivial and there is no global U(1) flux. The spin structure is unique and there is no S-twist. Every principal bundle with connected G is trivial, and S³ is parallelizable.
- **Still allowed.** 3-form flux and the WZW level (quantised by H³ = Z), local curvature, and Chern–Simons functionals.
- **Lens spaces L(p,1).** H₁ = Z_p; there are flat Z_p bundles, and 2 spin structures iff p is even.
