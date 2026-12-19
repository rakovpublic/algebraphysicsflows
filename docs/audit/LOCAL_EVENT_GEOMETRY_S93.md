# LOCAL_EVENT_GEOMETRY_S93 — S_x, collar map, overlaps, exclusion, curved error (T6906–T6925)

Collar F(x) = x − φ(x) P_E x is a CANDIDATE_LOCAL_MAP (AD-134); S_x is AD-130 (PENDING_DEFAULT_YES). Pushforward preserves mass, not volume (Rule 104).

**Terminal (T6925): CANDIDATE_LOCAL_MAP[continuous collar (AD-134), exact DF; overlaps commute iff projections commute, collars invariant and P1P2(c1 - c2) = 0; ASYNC_ORDER_DEPENDENT outside; exclusion BLOCKED]**

## Collar continuity (S92 sharp cutoff jump² vs collar)
| n | grid points | outside U fixed | core points with F = x - P_E x | collar boundary jump^2 | S92 sharp-cutoff jump^2 |
|---|---|---|---|---|---|
| 2 | 625 | 400 | 81 | 0 | 32 |
| 3 | 15625 | 12250 | 729 | 0 | 32 |

## Overlap commutation (6 cases)
| case | grid points of U1 cap U2 | commuting | component formula verified |
|---|---|---|---|
| 1 | 380 | 204 | 380 |
| 2 | 380 | 0 | 380 |
| 3 | 420 | 420 | 420 |
| 4 | 380 | 1 | 380 |
| 5 | 420 | 0 | 420 |
| 6 | 420 | 420 | 420 |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6906 | ★ | CONDITIONAL | PREMISE_SUPPLIED | SOURCE_FRAME_AT_TRIGGER[S_x = span(e_1..e_(k-1)) of the para-116 adapted frame, time-free, not boost-invariant; distribution over U = AD-130 premise (PENDING_DEFAULT_YES)] |
| T6907 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CANDIDATE_LOCAL_MAP[collar F = x - phi P_E x: continuous (boundary jump^2 0 vs S92 sharp cutoff 32); identity outside U; projection on the core (AD-134)] |
| T6908 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[DF = I - phi P_E - (P_E x) (x) grad phi: exact quadratic remainder 7074/7074; Lipschitz bound 116714/116714; varying-plane first-order term 132/132] |
| T6909 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[F_# affine, Dirac, mass-preserving; not volume-preserving (det DF = 0 on the core, != 1 at every transition point); deviation (1 - phi)\|P_E x\| exact 2358/2358] |
| T6910 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CANDIDATE_LOCAL_MAP[AD-134: continuous collar with exact derivative; no source map] |
| T6911 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[same-E charts compatible on the core iff P_E(c1 - c2) = 0: 3/6 = predicted 3] |
| T6912 | ★ | PROVEN | THEOREM | PROVEN[component formula verified (6 cases); commuting projections alone insufficient (orthogonal non-invariant collars 204/380); sufficient: P1P2 = P2P1, phi_i o F_j = phi_i, P1P2(c1 - c2) = 0 (cases 3, 6: all points commute)] |
| T6913 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[order dependence witnesses in 4 non-commuting cases: \|F1F2x - F2F1x\|^2 > 0, residue attribution differs] |
| T6914 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[both orders: equal masses and equal total residue; supports and attributions differ outside the commuting class] |
| T6915 | ★ | BLOCKED | FINITE_COMPUTATION | BLOCKED_WITH_EXACT_REASON[no pointwise chi field in the source (chi_k is a region functional); a global post ratio is not a local exclusion law] |
| T6916 | ★ | CONDITIONAL | FINITE_COMPUTATION | RETRIGGER_ADMISSIBLE_GLOBAL_ONLY[c = 1: boxes 756/756, balls 1/4; c = 2: boxes 187/756, balls 0/4; no local criterion] |
| T6917 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | ASYNC_ORDER_DEPENDENT[overlapping supports outside the commuting class] + OVERLAP_COMMUTES[commuting projections, mutually invariant collars, P1P2(c1 - c2) = 0]; exclusion BLOCKED |
| T6918 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[triple overlaps: commuting class 2028/2028 points with 6 equal orders; generic 0/1872 (up to 6 outcomes); total residue order-independent, 6 attributions] |
| T6919 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CONDITIONAL[S_active + S_residue = S_total over 6 orders 64/64 (AD-124 premise)] |
| T6920 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[curved first-order error \|F_var - F_fix\| <= 2 kappa \|x\|^2 (1058/1058); S92 global projection = GLOBAL_EUCLIDEAN_MODEL] |
| T6921 |  | PROVEN | FINITE_COMPUTATION | REGRESSION[S92 local-update-92 reproduced: read sets 4, idempotent, overlaps 8/21 commute] |
| T6922 |  | CONDITIONAL | THEOREM | CONDITIONAL[update theorem: affine, weak*, Dirac for a fixed continuous collar; state-dependent F remains a hypothesis] |
| T6923 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core: gate truth table; Block C rows not independently recomputed (collar derivative / overlap / curved-error rows (6907-6920)) — covered by the focused test] |
| T6924 |  | PROVEN | FINITE_COMPUTATION | PROVEN[18 Block C verdicts carry provenance codes (provenance-93 rows #6904)] |
| T6925 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CANDIDATE_LOCAL_MAP[continuous collar (AD-134), exact DF; overlaps commute iff projections commute, collars invariant and P1P2(c1 - c2) = 0; ASYNC_ORDER_DEPENDENT outside; exclusion BLOCKED] |
