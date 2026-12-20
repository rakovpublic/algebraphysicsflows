# Session 96 mathematical correction register (T7388)

Frozen before any Session 96 result is committed. Each item names the defect, the correction S96 implements, and the operation that implements it.

| # | Item | Correction | Operation |
|---|---|---|---|
| C1 | Occupancy specification gaps | CCDR v7.10 section 3.7.2 names the integrand (rho + c_W W_k / G_k) and the kernel M^_ab but not the averaging region, normalisation or origin: SOURCE_SPECIFICATION_INCOMPLETE; no x_a x_b kernel substituted (Rule 136) | fold-occupancy-96 (T7397) |
| C2 | Dimensional audit | [G_k] = L^(k-2), [W_k] = L^-4: the Weyl term needs [c_W] = L^2, the source states c_W = O(1); c_W stays symbolic (AD-167 in the AD file; Rule 136) | fold-occupancy-96 (T7401, T7419) |
| C3 | Moment additivity | raw fixed-origin moments are additive on disjoint supports with inclusion-exclusion on overlaps; centred moments are not, the parallel-axis term is required (Rule 138) | fold-occupancy-96 (T7399, T7400) |
| C4 | Projection shape | orthogonal projection uses the compression P_v A P_v on v-perp; the Schur-complement shape matrix is a different object (Rule 139) | fold-projection-96 (T7405, T7406) |
| C5 | Perimeter counterexample | equal projected areas (det A v^T A^-1 v equal) with unequal perimeters, exact over Q(sqrt 2): no scalar Phi(det A, v^T A^-1 v) measures the boundary (Rule 140, AD-168) | fold-projection-96 (T7407, T7408) |
| C6 | Coarea formula | (chi'/chi)/gamma = A_pre/A_post = l_a + 1/Sigma' under content preservation; Sigma/Sigma' is the fixed-density convention; the two are never mixed | fold-coarea-law, fold-transition-96 (T7433-T7438) |
| C7 | Davis-Kahan conditions | sin theta <= ||E|| / (Delta - ||E||) with ||E|| < Delta; the naive ||E||/Delta is not a theorem (Rule 143) | fold-stability-96 (T7425) |
| C8 | Genericity caveat | matrix-space codimension r(r+1)/2 - 1 transfers to a state family only under transversality (Rule 142) | fold-stability-96 (T7423, T7424) |
| C9 | Cascade flag | the initial spectral flag and the recursively recomputed quotient flag are different objects until an equality theorem (Rule 144, AD-169) | fold-cascade-96 (T7427, T7428) |
| C10 | Kempf scope | the full SL(5) predicate on all 84 stars; torus tests are diagnostics; a 63-star subset is not exhaustive (AD-171) | a3-kempf-96 (T7476-T7483) |
| C11 | CC08 / CCM07 stage separation | CC08 (M2(H) + M4(C) -> grading -> order one -> C + H + M3(C)) and CCM07 (A_LR, off-diagonal T, A(T)) are separately typed; irreducibility is applied at the stage each paper imposes it (Rule 145, AD-163) | comparator-cc08-96, comparator-ccm07-96 (T7496-T7506) |
| C12 | 5D / 4D chirality | the 5D Clifford volume omega_5 is a scalar (D = 5 odd); 4D chirality gamma5 is a separate grading; fixed-point parities are data unless derived (Rule 145, AD-172) | fold-chirality-96 (T7516-T7530) |
