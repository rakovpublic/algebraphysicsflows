# PATH_D_EXACT_MODELS_S92 — direct versus sequential on exact finite models (T6811–T6835)

Classification uses outcome equivalence (AD-126); history counters are reported separately; N_events never witnesses irreducibility (Rule 73).

## Boxes
| d | c | r | direct KF records | OUTCOME_EQUIVALENT | IRR selector | IRR intermediate trigger | DIRECT_INADMISSIBLE | endpoint-admissible r |
|---|---|---|---|---|---|---|---|---|
| 3 | 1 | 1 | 119 | 119 | 0 | 0 | 0 | 0 |
| 3 | 1 | 2 | 119 | 119 | 0 | 0 | 0 | 0 |
| 3 | 2 | 1 | 119 | 48 | 0 | 0 | 71 | 0 |
| 3 | 2 | 2 | 119 | 65 | 0 | 54 | 0 | 0 |
| 4 | 1 | 1 | 329 | 329 | 0 | 0 | 0 | 1 |
| 4 | 1 | 2 | 364 | 364 | 0 | 0 | 0 | 0 |
| 4 | 1 | 3 | 329 | 329 | 0 | 0 | 0 | 0 |
| 4 | 2 | 1 | 329 | 78 | 0 | 0 | 251 | 1 |
| 4 | 2 | 2 | 364 | 95 | 0 | 269 | 0 | 0 |
| 4 | 2 | 3 | 329 | 109 | 0 | 220 | 0 | 0 |
| 5 | 1 | 1 | 791 | 791 | 0 | 0 | 0 | 1 |
| 5 | 1 | 2 | 945 | 945 | 0 | 0 | 0 | 1 |
| 5 | 1 | 3 | 945 | 945 | 0 | 0 | 0 | 0 |
| 5 | 1 | 4 | 791 | 791 | 0 | 0 | 0 | 0 |
| 5 | 2 | 1 | 791 | 61 | 0 | 0 | 730 | 1 |
| 5 | 2 | 2 | 945 | 6 | 0 | 580 | 359 | 1 |
| 5 | 2 | 3 | 945 | 0 | 0 | 945 | 0 | 0 |
| 5 | 2 | 4 | 791 | 0 | 0 | 791 | 0 | 0 |
| 6 | 1 | 1 | 1715 | 1715 | 0 | 0 | 0 | 1 |
| 6 | 1 | 2 | 2198 | 2198 | 0 | 0 | 0 | 1 |
| 6 | 1 | 3 | 2352 | 2352 | 0 | 0 | 0 | 1 |
| 6 | 1 | 4 | 2198 | 2198 | 0 | 0 | 0 | 0 |
| 6 | 1 | 5 | 1715 | 1715 | 0 | 0 | 0 | 0 |
| 6 | 2 | 1 | 1715 | 46 | 0 | 0 | 1669 | 1 |
| 6 | 2 | 2 | 2198 | 0 | 0 | 869 | 1329 | 1 |
| 6 | 2 | 3 | 2352 | 0 | 0 | 2352 | 0 | 1 |
| 6 | 2 | 4 | 2198 | 0 | 0 | 2198 | 0 | 0 |
| 6 | 2 | 5 | 1715 | 0 | 0 | 1715 | 0 | 0 |

## Symbolic equality strata
| d | #strata | (stratum, r) pairs | KF = S-FRAME | unique at a gap |
|---|---|---|---|---|
| 3 | 4 | 8 | 8 | 4 |
| 4 | 8 | 24 | 24 | 12 |
| 5 | 16 | 64 | 64 | 32 |
| 6 | 32 | 160 | 160 | 80 |

## Generic families
SIMPLICES[S-EIG-1 = KF on simple spectrum; S-FRAME = KF on SIMP3 r1 9/2132; M and U selectors identical (w = 1)]; ELLIPSOIDS[rotated ELL92: S-FRAME = KF on 0/84 (state, r)]; GENERIC[LCG r1: S-FRAME = KF 0/3994; W90 + perturbations 0/25; finite samples only]; IRREDUCIBLE_WITNESSES[S-FRAME vs KF: non-zero off-diagonal block entry (23 minimal witnesses); c = 2 boxes: intermediate trigger; never N_events].

## Distributions and maxima (cluster rule candidate; m_cascade separate)
| family | #states | r = 1 | r = 2 | r = 3 | r = 4 | r = 5 | r = 6 | endpoint-admissible |
|---|---|---|---|---|---|---|---|---|
| 1 | 84 | 56 | 21 | 7 | 0 | 0 | 0 | 0 |
| 2 | 210 | 126 | 56 | 21 | 7 | 0 | 0 | 126 |
| 3 | 462 | 252 | 126 | 56 | 21 | 7 | 0 | 378 |
| 4 | 924 | 462 | 252 | 126 | 56 | 21 | 7 | 840 |
| 5 | 3994 | 3994 | 0 | 0 | 0 | 0 | 0 | 0 |
| 6 | 25 | 25 | 0 | 0 | 0 | 0 | 0 | 0 |
| 7 | 2132 | 2122 | 8 | 2 | 0 | 0 | 0 | 0 |
| 8 | 600 | 600 | 0 | 0 | 0 | 0 | 0 | 600 |
| 9 | 27 | 15 | 12 | 0 | 0 | 0 | 0 | 15 |

## Scoped finite-only conjectures (T6828, Rule 79)
| id | from | statement |
|---|---|---|
| C92-1 | T6821 | generic simplices: S-FRAME sequential never reproduces the KF plane for r >= 1 (finite LCG and W90 + perturbation samples only) |
| C92-2 | T6795 | under the doubled circumference c = 2 most first stages are subthreshold on lattice boxes (TS89 finite) |
| C92-3 | T6823 | cluster rule ranks on generic families are 1 (simple spectrum) except on designed ties (finite) |
| C92-4 | T6798 | c = 2 cascade stops before the endpoint on most boxes and never on balls n <= 3 (finite boxes d = 3..6) |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6811 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[9 model classes: TS89 d3/d4, TS92 d5/d6, LCG, W90 + 24 perturbations, SIMP3, SIMP4, ELL92; spatial d, D = d + 1] |
| T6812 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[direct KF enumerator: 14910 direct records (all tie choices), d = 3..6, r = 1..d-1] |
| T6813 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[sequential enumerator: S-FRAME (all ties), S-EIG-1, cluster; one record per trigger] |
| T6814 | ★ | PROVEN | FINITE_COMPUTATION | INTERMEDIATE_ADMISSIBILITY[c = 1: every stage admissible; c = 2: 9993 direct records whose every reachable history fails an intermediate trigger] |
| T6815 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[10 invariants equal on outcome-equivalent pairs; history-equivalent pairs 0 (r >= 2)] |
| T6816 | ★ | PROVEN | FINITE_COMPUTATION | CLASSIFIED[c = 1: all direct records OUTCOME_EQUIVALENT (d = 3..6); c = 2 d4 r2: 95 equivalent, 269 irreducible (intermediate trigger), 0 direct-inadmissible; endpoint: d3 none, d4 r = 1 only] |
| T6817 | ★ | PROVEN | FINITE_COMPUTATION | GAP_STRATA[unique direct set at a gap; at a tie the direct KF record carries the same choice set: no path dependence removed] |
| T6818 | ★ | PROVEN | THEOREM | SYMBOLIC[ordered equality strata d = 3..6: KF direct sets = S-FRAME reachable sets on all (stratum, r)] |
| T6819 | ★ | PROVEN | FINITE_COMPUTATION | SIMPLICES[S-EIG-1 = KF on simple spectrum; S-FRAME = KF on SIMP3 r1 9/2132; M and U selectors identical (w = 1)] |
| T6820 | ★ | PROVEN | FINITE_COMPUTATION | ELLIPSOIDS[rotated ELL92: S-FRAME = KF on 0/84 (state, r)] |
| T6821 | ★ | PROVEN | FINITE_COMPUTATION | GENERIC[LCG r1: S-FRAME = KF 0/3994; W90 + perturbations 0/25; finite samples only] |
| T6822 | ★ | PROVEN | FINITE_COMPUTATION | IRREDUCIBLE_WITNESSES[S-FRAME vs KF: non-zero off-diagonal block entry (23 minimal witnesses); c = 2 boxes: intermediate trigger; never N_events] |
| T6823 | ★ | PROVEN | FINITE_COMPUTATION | DISTRIBUTIONS[cluster r: boxes d4 126/56/21/7 (r = 1..4); LCG r = 1 3994/3994; m_cascade reported separately] |
| T6824 | ★ | PROVEN | FINITE_COMPUTATION | MAXIMA[cluster r_max = d (cube); endpoint-admissible cluster max d5 2, d6 3; candidate dynamics {1, n}; KF rank supplied; m_cascade max (c = 1) = d - 1, separate] |
| T6825 | ★ | PROVEN | THEOREM | PROVEN[orientation fibres: half of the r! 2^r ordered signed histories give the direct orientation] |
| T6826 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[direct and sequential residual stabilisers equal on all boxes] |
| T6827 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[six quantities per history: direct N_events 1, n_geom r; sequential N_events r, n_retrig r - 1; n_enc, n_large, n_peaks open] |
| T6828 |  | PROVEN | FINITE_COMPUTATION | PROVEN[4 scoped finite-only conjectures stated (Rule 79), none promoted] |
| T6829 | ★ | PROVEN | THEOREM | SYMBOLIC_PROOFS[box ratio, telescoping, KF = S-FRAME on strata, gap uniqueness] |
| T6830 |  | PROVEN | FINITE_COMPUTATION | FINITE_ONLY_FLAGS[6/6 finite claims labelled] |
| T6831 |  | NOT_DERIVED | THEOREM | NO_RANK_INFERENCE[tensor-network channels lack a direction map] |
| T6832 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core: strata, compositions, proj_counterexample in formal/session92/S92Certificates.lean] |
| T6833 |  | PROVEN | FINITE_COMPUTATION | PROVEN[check_independent92 area F: 4/4 independent recomputations pass] |
| T6834 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | PATH_D_TERMINAL[c = 1 boxes: every direct record outcome-equivalent to an admissible sequential history; irreducibility only via convention c = 2 or a frame-dependent selector; rank distributions candidate-only => RANK_UNDERDETERMINED] |
