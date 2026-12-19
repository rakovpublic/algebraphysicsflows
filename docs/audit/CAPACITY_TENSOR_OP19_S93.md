# CAPACITY_TENSOR_OP19_S93 — capacity triad, KK topology, tensor gate, cluster rule, OP19 (T6926–T6945)

**Terminal (T6945): CAPACITY_TRIAD[pre REINDEXED (AD-121); post CONDITIONAL (KK); direct NOT_DERIVED; AD-124 premise] + TENSOR_FRAME_LABELLED + OP19 corrected**

## Ball ratios rho_n = n ω_n / (2c(n−1) ω_(n−1)) as q·π^e
| c | n | q num | q den | pi exponent | sign(rho - 1) |
|---|---|---|---|---|---|
| 1 | 2 | 1 | 2 | 1 | 1 |
| 1 | 3 | 1 | 1 | 0 | 0 |
| 1 | 4 | 1 | 4 | 1 | -1 |
| 1 | 5 | 2 | 3 | 0 | -1 |
| 1 | 6 | 3 | 16 | 1 | -1 |
| 2 | 2 | 1 | 4 | 1 | -1 |
| 2 | 3 | 1 | 2 | 0 | -1 |
| 2 | 4 | 1 | 8 | 1 | -1 |
| 2 | 5 | 1 | 3 | 0 | -1 |
| 2 | 6 | 3 | 32 | 1 | -1 |

## Path D irreducibility by topology (c = 1 circle, c = 2 orbifold; AD-131 no selection)
| c | d | pairs | (box, pair) records | irreducible | criterion 2x_a < S and 2x_b < S | endpoint-admissible |
|---|---|---|---|---|---|---|
| 1 | 4 | 2 | 1260 | 0 | 0 | 0 |
| 1 | 5 | 2 | 4620 | 0 | 0 | 1 |
| 2 | 4 | 2 | 1260 | 1026 | 1026 | 0 |
| 2 | 5 | 2 | 4620 | 4376 | 4376 | 1 |

## OP19 corrected S92 table (K2)
| d | r | boxes | equal | differ |
|---|---|---|---|---|
| 3 | 1 | 84 | 38 | 46 |
| 3 | 2 | 84 | 7 | 77 |
| 4 | 1 | 210 | 77 | 133 |
| 4 | 2 | 210 | 67 | 143 |
| 4 | 3 | 210 | 7 | 203 |

## OP19 restricted regions with endpoint labels
| d | r | boxes | equal | defining inequalities per box | endpoint-admissible (r <= d - 3) |
|---|---|---|---|---|---|
| 4 | 1 | 210 | 77 | 3 | 1 |
| 4 | 2 | 210 | 67 | 5 | 0 |
| 5 | 1 | 462 | 265 | 4 | 1 |
| 5 | 2 | 462 | 228 | 9 | 1 |
| 5 | 3 | 462 | 114 | 9 | 0 |

d = 3, r = 1: equal iff b² > ac or a = b = c — 84/84 rows match.

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6926 | ★ | CONDITIONAL | EXPLICIT_USER_DECISION | CAPACITY_REINDEXED[A_(D-2)/(4 G_D) dimensionless after the D = k reindex (AD-121); literal source exponent 1] |
| T6927 | ★ | CONDITIONAL | PREMISE_SUPPLIED | POST_CAPACITY_CONDITIONAL[KK premises: fibre topology, normalisation, area law in D - r] |
| T6928 | ★ | NOT_DERIVED | FINITE_COMPUTATION | DIRECT_RANK_CAPACITY_NOT_DERIVED[missing: one-trigger cross-rank functional, residual-boundary entropy, S partition] |
| T6929 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CONDITIONAL[S-conservation is the AD-124 premise; no source quote] |
| T6930 | ★ | NOT_DERIVED | FINITE_COMPUTATION | NOT_DERIVED[f_j is a transfer fraction only; residual boundary entropy not native] |
| T6931 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CONDITIONAL[KK by topology (c = 1 S^1, c = 2 S^1/Z2): area ratio at G_(D-r) = G_D/(c^r prod l) equals S/(c^r(S - sum x)) on 149184/149184] |
| T6932 | ★ | PROVEN | THEOREM | PROVEN[ball rho_n: c = 1 above 1 only at n = 2, marginal at n = 3, below for n = 4..6; c = 2 below 1 for n = 2..6; box first stages subthreshold: c = 1 none, c = 2 d3 36/84, d6 878/924] |
| T6933 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[Path D irreducibility by topology: c = 1 none; c = 2 irreducible iff 2 x_a < S and 2 x_b < S (d = 4 1026/1260, d = 5 4376/4620); d = 4 rank 2 endpoint-inadmissible] |
| T6934 | ★ | PROVEN | FINITE_COMPUTATION | SOURCE_CONTRACTION[U_a = int [rho + (c_W/G_k) W_k] omega_a, omega_a = M_aa/tr M (paras 122, 123), a-a component in the para-116 adapted frame] |
| T6935 | ★ | PROVEN | THEOREM | PROVEN[read in every orthonormal frame, polarisation reconstructs U_ab = int w M_ab/tr M uniquely (18/18, n = 2..4); from one frame not unique (witness)] |
| T6936 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[signed controls: [[3/2,-1/2],[-1/2,3/2]] PD, diag(1,-2) not PSD, positive measure PD; quadratic-form identity 49/49 each] |
| T6937 | ★ | CONDITIONAL | PREMISE_SUPPLIED | TENSOR_FRAME_LABELLED[STRICT] + TENSOR_EXTENSION[X-UTENSOR] |
| T6938 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | ANISOTROPY[rank-2 sources: matter M_ab, tidal; Weyl, residue, extrinsic as scalars; no source fixes the cubic sign] |
| T6939 | ★ | PROVEN | FINITE_COMPUTATION | CLUSTER_RULE_REFUTED_AT_ISOTROPY[U = cI: mult(lambda_min) = n gives r = n, endpoint-inadmissible n = 2..6] |
| T6940 | ★ | PROVEN | THEOREM | OP19_CORRECTED[S92 table rows (d, r): (3,1) 38/84, (3,2) 7, (4,1) 77, (4,2) 67, (4,3) 7; d = 3, r = 1 theorem: equal iff b^2 > ac or a = b = c (84/84 rows match)] |
| T6941 | ★ | PROVEN | FINITE_COMPUTATION | OP19_REGIONS[d = 4: r = 1 77/210, r = 2 67; d = 5: r = 1 265/462, r = 2 228, r = 3 114; C(d, r) - 1 polynomial inequalities per box; endpoint label per row] |
| T6942 | ★ | CONDITIONAL | EXTERNAL_COMPARATOR | PROVEN_MODULO[ellipsoid class: ellipse perimeter monotonicity (EXTERNAL)] + PROVEN[corner simplex: right-triangle lemma]; both reproduce 38/84 |
| T6943 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[generic point data: isoperimetric undefined; r = n - 1 vacuous (I_1 = 2, 84 tied boxes)] |
| T6944 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core: op19_d3, pathD_d4, balls; check_independent93 area D: 7/7; 19 Block D verdicts with provenance] |
| T6945 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CAPACITY_TRIAD[pre REINDEXED (AD-121); post CONDITIONAL (KK); direct NOT_DERIVED; AD-124 premise] + TENSOR_FRAME_LABELLED + OP19 corrected |
