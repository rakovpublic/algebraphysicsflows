# PATH_B_GRASSMANNIAN_SELECTOR_S92 — tensor gate, Ky Fan, extent sets vs U spectrum, cluster rule (T6761–T6785)

Tensor gate (AD-129, Rule 85): TENSOR_GATE[source defines diagonal U_a only; U_ab CANDIDATE extension (AD-129); symmetric and finite; PSD on frozen w = 1 models 4204/4204; PSD for signed w not established].

## Ky Fan on boxes
| d | (box, r) with gap (unique) | checked | tied (box, r) | tie consistent |
|---|---|---|---|---|
| 3 | 112 | 112 | 56 | 56 |
| 4 | 378 | 378 | 252 | 252 |
| 5 | 1008 | 1008 | 840 | 840 |
| 6 | 2310 | 2310 | 2310 | 2310 |

## Cluster rule r = mult(lambda_min) (candidate)
| family | #states | r = 1 | r = 2 | r = 3 | r = 4 |
|---|---|---|---|---|---|
| 1 | 84 | 56 | 21 | 7 | 0 |
| 2 | 210 | 126 | 56 | 21 | 7 |
| 3 | 3994 | 3994 | 0 | 0 | 0 |
| 4 | 1 | 1 | 0 | 0 | 0 |
| 5 | 2132 | 2122 | 8 | 2 | 0 |
| 6 | 600 | 600 | 0 | 0 | 0 |
| 7 | 27 | 15 | 12 | 0 | 0 |

Families: 1 TS89 d3, 2 TS89 d4, 3 LCG, 4 W90, 5 SIMP3, 6 SIMP4, 7 ELL92 (designed axis ties).

## Extent strata (S89 history classes) versus the actual occupancy spectrum
| d | #boxes | unique a1 < a2 < a3 | lower tie a1 = a2 < a3 (order-only) | a2 = a3 (different plane, incl. triple) | triple | S89 unique | S89 order-only | S89 different |
|---|---|---|---|---|---|---|---|---|
| 3 | 84 | 35 | 21 | 28 | 7 | 35 | 21 | 28 |
| 4 | 210 | 70 | 56 | 84 | 28 | 70 | 56 | 84 |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6761 | ★ | CONDITIONAL | PREMISE_SUPPLIED | TENSOR_GATE[source defines diagonal U_a only; U_ab CANDIDATE extension (AD-129); symmetric and finite; PSD on frozen w = 1 models 4204/4204; PSD for signed w not established] |
| T6762 | ★ | PROVEN | THEOREM | PROVEN[Ky Fan on boxes: coordinate minimum = sum of r smallest eigenvalues on all (box, r), d = 3..6] |
| T6763 | ★ | PROVEN | THEOREM | PROVEN[Ky Fan: min over Gr(r, n) of tr(P_E U) = lambda_1 + ... + lambda_r; Rayleigh certificates on 3994/3994 LCG] |
| T6764 | ★ | PROVEN | THEOREM | PROVEN[unique minimiser iff lambda_r < lambda_(r+1): unique 3808/3808, ties consistent 3458/3458] |
| T6765 | ★ | PROVEN | THEOREM | PROVEN[nesting: Ky Fan subspaces form the eigenflag on simple-spectrum states (3994/3994 LCG)] |
| T6766 | ★ | UNDERDETERMINED | THEOREM | RANK_SUPPLIED[Ky Fan selects E given r; increments lambda_r monotone for PSD U, not for indefinite U; r is not selected] |
| T6767 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[correlation witnesses: best coordinate pair differs from the Ky Fan plane on 3994/3994 LCG (strict 3994); W90 1] |
| T6768 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | NOT_COMPARABLE[raw isoperimetric across ranks always picks m = 1 (I_1 = 2) on all boxes; not a rank law] |
| T6769 | ★ | UNDERDETERMINED | THEOREM | NOT_DIMENSIONLESS[log-det carries L^(2r); within-rank minimiser = Ky Fan on 798/798 boxes] |
| T6770 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | CANDIDATE_DIFFERS[fourth-moment coordinate minimiser differs from Ky Fan coordinate plane on 275/3994 LCG] |
| T6771 | ★ | CONDITIONAL | PREMISE_SUPPLIED | NO_CROSS_RANK_CURRENCY[only chi_(D-r) is comparable across r, conditional on AD-122 KK] |
| T6772 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[chi compatibility: argmax rho^dir_r = Ky Fan minimiser set on all (box, r), d = 3..6] |
| T6773 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | GENERALISED_OP19_FAILS[argmin U_r != argmin I_(n-r) on 196/196 (box, r); countermodel (1,1,10)] |
| T6774 | ★ | PROVEN | THEOREM | PROVEN[slab limit: A/V after direct = after sequential] |
| T6775 |  | CONDITIONAL | PREMISE_SUPPLIED | CLUSTER_CANDIDATE[U = cI gives r = d: endpoint-inadmissible] |
| T6776 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CLUSTER_RULE_CANDIDATE[r = mult(lambda_min): generic LCG simple 3994/3994 (r = 1); ELL92 with designed axis ties simple 15/27); boxes d4 r = 1/2/3/4: 126/56/21/7] |
| T6777 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[J3 extent sets = S89 history classes: d3 35/21/28, d4 70/56/84 (unique/order-only/different)] |
| T6778 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[actual U spectrum: box eigen-pattern = extent ties (diagonal U); generic simple LCG 3994/3994; extent strata are not occupancy-spectrum strata off boxes] |
| T6779 | ★ | NOT_DERIVED | THEOREM | NO_ORIENTATION_FROM_CLUSTER[spectral subspace unoriented] |
| T6780 |  | PROVEN | FINITE_COMPUTATION | PROVEN[S-FRAME not rotation-covariant on 3994/3994 LCG; S-EIG-1 covariant on simple spectrum 3994] |
| T6781 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core: kyfan_coord, cluster_d3 in formal/session92/S92Certificates.lean] |
| T6782 |  | PROVEN | FINITE_COMPUTATION | PROVEN[check_independent92 area D: 4/4 independent recomputations pass] |
| T6783 |  | PROVEN | FINITE_COMPUTATION | PROVEN[21 Block D verdicts carry provenance codes (provenance-92 rows #6734)] |
| T6784 | ★ | UNDERDETERMINED | THEOREM | PATH_B_TERMINAL[RANK_SUPPLIED: Ky Fan selects E given r; cluster rule is a candidate; no cross-rank currency without AD-122] |
