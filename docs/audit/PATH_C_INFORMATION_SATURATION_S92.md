# PATH_C_INFORMATION_SATURATION_S92 — capacity, KK premise, ratios, cascade, channels (T6786–T6810)

## Units and capacities (AD-121 / AD-122)
| row | values |
|---|---|
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 4 2 2 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 5 3 3 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 6 4 4 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 7 5 5 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 8 6 6 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 9 7 7 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 10 8 8 0 1 0 |
| 6786 units (D, boundary index, [G_D] exp, ratio exp AD-121, literal source exp, alt spatial exp) | 11 9 9 0 1 0 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 4 1 1 1 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 4 2 0 0 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 5 1 2 2 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 5 2 1 1 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 5 3 0 0 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 6 1 3 3 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 6 2 2 2 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 6 3 1 1 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 6 4 0 0 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 7 1 4 4 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 7 2 3 3 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 7 3 2 2 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 7 4 1 1 1 |
| 6787 pre / post (D, r, post boundary index, [G] exp, dimensionless) | 7 5 0 0 1 |

## Ball ratio rho_n = c pi^e
| n | c num | c den | e | sign(rho - 1) |
|---|---|---|---|---|
| 2 | 1 | 2 | 1 | 1 |
| 3 | 1 | 1 | 0 | 0 |
| 4 | 1 | 4 | 1 | -1 |
| 5 | 2 | 3 | 0 | -1 |
| 6 | 3 | 16 | 1 | -1 |

Box theorem: PROVEN[box theorem rho_a = 1 + x_a/(S - x_a) > 1; argmax = least extent on all boxes d = 3..6]. Convex: PROVEN[prism rho = 1 + 2 Vol(K')/(w A(dK')) > 1 (1092/1092); cylinder R = 1, w = 2: least occupancy (disc) != argmax rho (axis); no universal convex sign]. Length convention: CONVENTION_DEPENDENT[c = 1: no subthreshold stage; c = 2: 966/1092 first stages subthreshold].

## Cascade stopping (sequential only; m_cascade is not r_direct, Rule 84)
| d | c | #boxes | no stop before endpoint | stop j = 1 | j = 2 | j = 3 | j = 4 | j = 5 |
|---|---|---|---|---|---|---|---|---|
| 3 | 1 | 84 | 84 | 0 | 0 |  |  |  |
| 3 | 2 | 84 | 48 | 36 | 0 |  |  |  |
| 4 | 1 | 210 | 210 | 0 | 0 | 0 |  |  |
| 4 | 2 | 210 | 68 | 132 | 10 | 0 |  |  |
| 5 | 1 | 462 | 462 | 0 | 0 | 0 | 0 |  |
| 5 | 2 | 462 | 0 | 401 | 55 | 6 | 0 |  |
| 6 | 1 | 924 | 924 | 0 | 0 | 0 | 0 | 0 |
| 6 | 2 | 924 | 0 | 878 | 46 | 0 | 0 | 0 |

## Channels
| m | meas | #states | irreducible | primitive | simple PF | cut types |
|---|---|---|---|---|---|---|
| 1 | 0 | 2 | 1 | 1 | 1 | 1 |
| 1 | 1 | 2 | 1 | 1 | 1 | 1 |
| 2 | 0 | 3 | 1 | 1 | 1 | 1 |
| 2 | 1 | 3 | 1 | 1 | 1 | 1 |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6786 | ★ | CONDITIONAL | EXPLICIT_USER_DECISION | CAPACITY_DERIVED_CONDITIONAL[ratio dimensionless at D - r under AD-121 reindex; literal source reading A_(k-1)/G_k carries L^1 (flagged)] |
| T6787 | ★ | CONDITIONAL | EXPLICIT_USER_DECISION | PROVEN[pre/post: boundary index D - r - 2 = [G] exponent; ratio dimensionless (AD-121, AD-122)] |
| T6788 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[rank-one consistency: area ratio with G_(D-1) = G_D / l_a equals S85 chi' on 8946/8946] |
| T6789 | ★ | CONDITIONAL | EXPLICIT_USER_DECISION | CAPACITY_LABEL[CAPACITY_DERIVED at D - r with AD-121; post capacity needs AD-122 KK (EXTERNAL_STANDARD); no inserted area] |
| T6790 | ★ | CONDITIONAL | PREMISE_SUPPLIED | ENTROPY_PREMISE[no source quote for S-conservation; AD-124 premise; f_j symbolic] |
| T6791 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[f = 0 reproduces S91 chi' (8946/8946)] |
| T6792 | ★ | PROVEN | THEOREM | PROVEN[box theorem rho_a = 1 + x_a/(S - x_a) > 1; argmax = least extent on all boxes d = 3..6] |
| T6793 | ★ | PROVEN | THEOREM | PROVEN[ball rho_n = pi/2, 1, pi/4, 2/3, 3pi/16 (n = 2..6): sign +, 0, -, -, - => no universal sign] |
| T6794 | ★ | PROVEN | THEOREM | PROVEN[prism rho = 1 + 2 Vol(K')/(w A(dK')) > 1 (1092/1092); cylinder R = 1, w = 2: least occupancy (disc) != argmax rho (axis); no universal convex sign] |
| T6795 | ★ | UNDERDETERMINED | DECLARED | CONVENTION_DEPENDENT[c = 1: no subthreshold stage; c = 2: 966/1092 first stages subthreshold] |
| T6796 | ★ | PROVEN | THEOREM | PROVEN[relaxation: A(box) > A(ball of equal volume) certified with rational pi bounds on all boxes n = 2..6] |
| T6797 | ★ | PROVEN | THEOREM | PROVEN[direct-r box ratio = product of sequential ratios in every order (product fibre); ball telescopes only with cube fibre; relaxation breaks telescoping] |
| T6798 | ★ | PROVEN | FINITE_COMPUTATION | NO_SUBTHRESHOLD_STOP_BEFORE_ENDPOINT[boxes c = 1: 210/210 (d4); c = 2 stops: d4 142/210; balls n >= 4 stop at stage 1] |
| T6799 | ★ | NOT_DERIVED | THEOREM | NO_DIRECT_ONE_TRIGGER_LAW[cascade completes up to d - 1 stages (c = 1); m_cascade is not a direct rank (Rule 84)] |
| T6800 | ★ | PROVEN | DECLARED | PROVEN[post-fold retrigger = SEQUENTIAL with its own trigger record] |
| T6801 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[least occupancy = avalanche argmax on all boxes; cylinder witness: they differ off boxes] |
| T6802 | ★ | PROVEN | FINITE_COMPUTATION | CDT_CHANNEL[P1 transfer-matrix-64 irreducible and primitive (m = 1, 2): simple Perron-Frobenius leading eigenvalue; one temporal cut type] |
| T6803 | ★ | PROVEN | FINITE_COMPUTATION | TN_TOY[Schmidt rank chi_b^k per cut; channel count = #axes with chi > 1; no direction semantics] |
| T6804 |  | BLOCKED | FINITE_COMPUTATION | BLOCKED_WITH_EXACT_REASON[no independent GFT/TGFT construction in repo] |
| T6805 | ★ | NOT_DERIVED | THEOREM | NO_CHANNEL_TO_DIRECTION_MAP |
| T6806 | ★ | UNDERDETERMINED | THEOREM | NOT_COMPARABLE[Path A has no native mode count] |
| T6807 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core: box_rho, box_telescoping, ball_rho5 in formal/session92/S92Certificates.lean] |
| T6808 |  | PROVEN | FINITE_COMPUTATION | PROVEN[22 Block E verdicts carry provenance codes (provenance-92 rows #6734)] |
| T6809 | ★ | UNDERDETERMINED | THEOREM | PATH_C_TERMINAL[RANK_UNDERDETERMINED: capacity derived conditionally (AD-121/122/124); no direct one-trigger rank law; m_cascade separate] |
