# PATH_A_CRITICAL_MODES_S92 — native functional audit, isotropy, branching, full mode Hessian (T6736–T6760)

Native audit: NO_NATIVE_STABILITY_FUNCTIONAL[chi, I_k, F[dV], U_a, M_ab defined; none has a fold-deformation variation]. Stability operator: NO_STABILITY_OPERATOR[missing: fold-deformation space, coefficients, mode-to-direction map].

## Candidate family (not native)
| n | Hessian eigenvalue n^n | multiplicity | positive definite |
|---|---|---|---|
| 2 | 4 | 1 | 1 |
| 3 | 27 | 2 | 1 |
| 4 | 256 | 3 | 1 |
| 5 | 3125 | 4 | 1 |
| 6 | 46656 | 5 | 1 |

## Conditional isotropy and branching
| n | p | tr A^3 (Java) | p(n-p)(n-2p)n | agree |
|---|---|---|---|---|
| 2 | 1 | 0 | 0 | 1 |
| 3 | 1 | 6 | 6 | 1 |
| 3 | 2 | -6 | -6 | 1 |
| 4 | 1 | 24 | 24 | 1 |
| 4 | 2 | 0 | 0 | 1 |
| 4 | 3 | -24 | -24 | 1 |
| 5 | 1 | 60 | 60 | 1 |
| 5 | 2 | 30 | 30 | 1 |
| 5 | 3 | -30 | -30 | 1 |
| 5 | 4 | -60 | -60 | 1 |
| 6 | 1 | 120 | 120 | 1 |
| 6 | 2 | 96 | 96 | 1 |
| 6 | 3 | 0 | 0 | 1 |
| 6 | 4 | -96 | -96 | 1 |
| 6 | 5 | -120 | -120 | 1 |

Quartic invariants: PROVEN[quartic invariants (tr A^2)^2, tr A^4 dependent for n <= 3, independent for n >= 4]. Branch to rank: BRANCH_TO_RANK_NOT_DETERMINED[amplitude sign selects n - p or p; the isotropy subgroup does not fix r].

## Full mode Hessian (candidate dynamics, AD-123)
CANDIDATE_HESSIAN[exact eigenstructure on all grid points; strict minima only m = 1 (gamma > 2 beta) or m = n (gamma < 2 beta); interior 2 <= m <= n-1 never strict; violations 0]. CANDIDATE_DYNAMICS[AD-123: selected mode counts {1, n} only; beta, gamma not native]. Mode-to-direction: MODE_TO_DIRECTION_ABSENT[m = n mode is the dilation (kernel 1); no native mode-to-direction map].

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6736 | ★ | NOT_DERIVED | FINITE_COMPUTATION | NO_NATIVE_STABILITY_FUNCTIONAL[chi, I_k, F[dV], U_a, M_ab defined; none has a fold-deformation variation] |
| T6737 | ★ | CONDITIONAL | THEOREM | CANDIDATE_FAMILY[volume-preserving log-extent thinning; Hessian of (sum e^-s)^n at the cube = n^n on traceless directions, multiplicity n - 1, positive definite (n = 2..6)] |
| T6738 | ★ | NOT_DERIVED | FINITE_COMPUTATION | NO_STABILITY_OPERATOR[missing: fold-deformation space, coefficients, mode-to-direction map] |
| T6739 | ★ | PROVEN | THEOREM | SYMMETRY_FORCED_MULTIPLICITY[candidate eigenvalue multiplicity n - 1 forced by B_n (commutant dim 1); multiplicity is not rank (Rule 74)] |
| T6740 | ★ | PROVEN | FINITE_COMPUTATION | GENERICITY[ties: TS89 d = 3 boxes 49/84 (lattice), LCG 0/3994; codimension-2 crossing rule EXTERNAL_COMPARATOR only] |
| T6741 | ★ | CONDITIONAL | THEOREM | CONDITIONAL_ISOTROPY[B_n-invariant symmetric tensors = c I (n = 2..6); isotropic U only if all anisotropy sources vanish] |
| T6742 | ★ | UNDERDETERMINED | DECLARED | ANISOTROPY_REGENERATED[matter M_ab and tidal terms are rank-2 tensors; Weyl, extrinsic and residue enter as scalars; coefficients not in source] |
| T6743 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[isotropy lattice: B_p1 x ... x B_pk, fixed dimension in Sym^2_0 = k - 1 for all 28 partitions n <= 6] |
| T6744 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[cubic coefficient tr A^3 = p(n-p)(n-2p)n on axial lines; vanishes iff n = 2p; identically zero for n = 2] |
| T6745 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[quartic invariants (tr A^2)^2, tr A^4 dependent for n <= 3, independent for n >= 4] |
| T6746 | ★ | UNDERDETERMINED | THEOREM | BRANCH_TO_RANK_NOT_DETERMINED[amplitude sign selects n - p or p; the isotropy subgroup does not fix r] |
| T6747 | ★ | CONDITIONAL | THEOREM | CANDIDATE_HESSIAN[exact eigenstructure on all grid points; strict minima only m = 1 (gamma > 2 beta) or m = n (gamma < 2 beta); interior 2 <= m <= n-1 never strict; violations 0] |
| T6748 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CANDIDATE_DYNAMICS[AD-123: selected mode counts {1, n} only; beta, gamma not native] |
| T6749 | ★ | UNDERDETERMINED | DECLARED | UNRESOLVED_SEQUENTIAL[closely spaced crossings with equal symbolic tau_local keep all records] |
| T6750 | ★ | NOT_DERIVED | THEOREM | MODE_TO_DIRECTION_ABSENT[m = n mode is the dilation (kernel 1); no native mode-to-direction map] |
| T6751 |  | PROVEN | EXTERNAL_COMPARATOR | EXTERNAL_COMPARATOR[Zel'dovich-type collapse counting stated with assumptions; not native] |
| T6752 |  | PROVEN | FINITE_COMPUTATION | PROVEN[ties: TS89 d3 49/84, d4 175/210, LCG 0/3994, W90 0] |
| T6753 |  | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | OP19_COUNTERMODEL[(1,1,10): I_2^2 242/5 vs 16] |
| T6754 |  | PROVEN | FINITE_COMPUTATION | WITNESS[(1,1,1,2): lambda_min multiplicity 3, cluster rank 3, endpoint-inadmissible in d = 4] |
| T6755 |  | PROVEN | DECLARED | PROVEN[six quantities per candidate branch kept separate] |
| T6756 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core: hessian_cube, axial_cubic, isotropy_lattice in formal/session92/S92Certificates.lean] |
| T6757 |  | PROVEN | FINITE_COMPUTATION | PROVEN[check_independent92 area C: 6/6 independent recomputations pass] |
| T6758 |  | PROVEN | FINITE_COMPUTATION | PROVEN[21 Block C verdicts carry provenance codes (provenance-92 rows #6734)] |
| T6759 | ★ | NOT_DERIVED | THEOREM | PATH_A_TERMINAL[NO_STABILITY_OPERATOR natively; CANDIDATE_DYNAMICS (AD-123) selects m in {1, n}; mode-to-direction absent => no native rank] |
