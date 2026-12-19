# SST-93 — nine-layer structural theorem (T7022–T7029)

**STRICT (governing, AD-94): SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*].** SPLIT_ALL (separate; AD-85 pending; does not govern): SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]. Nothing adopted (AD-97 NOT YET).

## Layers (codes 0 DERIVED, 1 CONDITIONAL, 2 UNDERDETERMINED / BLOCKED / NOT_DERIVED / NO_GO_SCOPED, 3 CONTRADICTED)
| layer | S93 source tasks | STRICT | SPLIT_ALL | source verdicts |
|---|---|---|---|---|
| RANK_IDENTIFIABILITY | T6905 | 2 | 2 | RANK_UNDERDETERMINED[premise-independent on d >= 5 (M1, M2); endpoint-determined at d = 4; outcome-identifiable only with relaxation before re-trigger (AD-133 symbolic); dynamical and information routes absent] |
| LOCAL_MAP | T6925 | 1 | 1 | CANDIDATE_LOCAL_MAP[continuous collar (AD-134), exact DF; overlaps commute iff projections commute, collars invariant and P1P2(c1 - c2) = 0; ASYNC_ORDER_DEPENDENT outside; exclusion BLOCKED] |
| CAPACITY | T6945 | 1 | 1 | CAPACITY_TRIAD[pre REINDEXED (AD-121); post CONDITIONAL (KK); direct NOT_DERIVED; AD-124 premise] + TENSOR_FRAME_LABELLED + OP19 corrected |
| A3 | T6970 | 2 | 2 | A3_PREMISE[GIT polarity mismatch; closed orbit = maximum isotropy (Rule 90); gluing countermodel] |
| Q_CARRIER | T6979 | 2 | 2 | HOM_NO_GO[no native SO(n) -> U(5) homomorphism: linear and bilinear maps vanish]; Clifford / projection CONDITIONAL on iota; incidence fibre dim 6 |
| ORIENTATION | T6986 | 2 | 2 | ORIENTATION_NOT_DERIVED[native determinant line real-positive on every cycle; SAME_ROLE -1 not reproduced; w1 = 0 (no global obstruction)] |
| BUNDLE_CONNECTION | T6998 | 2 | 2 | NO_GO[scoped, AD-116: cocycle fails, transport path-dependent and non-unitary] |
| SPECTRAL_TRIPLE | T7006 | 2 | 2 | DF_NONZERO NOT_DERIVED; HIGGS_FROM_FLUCTUATION NOT_DERIVED; YUKAWA_HOM computed |
| FAMILY | T7012 | 2 | 2 | FAMILY_UNDERDETERMINED[missing kernel theorem] |

## Gate v28
| case | expected | got |
|---|---|---|
| 0 | 0 | 0 |
| 1 | 1 | 1 |
| 2 | 2 | 2 |
| 3 | 3 | 3 |
| 4 | 1 | 1 |
| 5 | 2 | 2 |
| 6 | 2 | 2 |

GATE_V28[7/7 synthetic cases over 9 layers; 3 negative controls rejected]

## Diagram from S93 T-verdicts (Rule 64)
| arrow | S93 source verdicts | code (worst) |
|---|---|---|
| TransitionState->event class/rank | T6905 UNDERDETERMINED | 2 |
| event class/rank->local map | T6905 UNDERDETERMINED, T6925 CONDITIONAL | 2 |
| local map->selector | T6925 CONDITIONAL, T6937 CONDITIONAL | 1 |
| selector->update | T6937 CONDITIONAL, T6922 CONDITIONAL | 1 |
| update->cascade | T6922 CONDITIONAL, T6897 CONDITIONAL | 1 |
| cascade->A3 | T6970 NOT_DERIVED | 2 |
| A3->Q carrier | T6970 NOT_DERIVED, T6979 PATH_DEPENDENT_OR_NO_GO | 2 |
| Q carrier->orientation | T6979 PATH_DEPENDENT_OR_NO_GO, T6986 NOT_DERIVED | 2 |
| orientation->bundle/connection | T6986 NOT_DERIVED, T6998 PATH_DEPENDENT_OR_NO_GO | 2 |
| bundle/connection->spectral triple | T6998 PATH_DEPENDENT_OR_NO_GO, T7006 NOT_DERIVED | 2 |
| spectral triple->family | T7006 NOT_DERIVED, T7012 UNDERDETERMINED | 2 |

## Cross-workstream matrix (T7022)
| B: rank-2 identifiable (relax first) | C: local map candidate | F: native iota | feeds a typed Q |
|---|---|---|---|
| 1 | 1 | 0 | 0 |

## Comparator v2.5 (T7024)
| category | verdict (0 exact, 1 partial, 2 not derived / no-go) |
|---|---|
| holonomy | 1 |
| permutation image | 1 |
| structure group | 2 |
| orientation | 2 |
| family | 2 |
| non-abelian residual | 2 |
| bundle / connection | 2 |
| spectral triple | 1 |
| family kernel | 2 |

## Non-claims
- AD-97 adoption NOT YET (nothing adopted)
- direct rank is premise-independent under P-RET-core (RANK_UNDERDETERMINED)
- outcome identifiability depends on the symbolic relaxation ordering (AD-133)
- the collar local map is a candidate (AD-134), not a source map
- capacity ratio conditional on AD-121 reindex and KK premises; direct rank capacity not derived
- S-conservation is the AD-124 premise
- U_ab tensor is frame-labelled; extension X-UTENSOR
- A3 remains a premise (GIT polarity mismatch; closed orbit = maximum isotropy)
- no native S_x -> L_x map; Q not derived
- orientation (SAME_ROLE -1) not reproduced natively
- no native bundle cocycle or unitary connection (scoped NO_GO)
- D_F != 0 and Higgs fluctuation not derived
- no family multiplicity
- E8/Z5 bracket BLOCKED (Q(zeta_5))
- STRICT governs; SPLIT_ALL separate (AD-85 pending)
- AD-130 PENDING_DEFAULT_YES

## Verdicts (Block H)
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T7016 |  | PROVEN | THEOREM | CLASSIFICATION[stratum -> layer: k = 1 supports A3 only (S83 irrelevance lemma); k >= 2 field / family deferred] |
| T7017 | ★ | BLOCKED | EXTERNAL_COMPARATOR | BLOCKED_WITH_EXACT_REASON[explicit g1 x g1 -> g2 bracket needs Q(zeta_5) arithmetic]; Cartan dim 2 MODULO Springer, degree product 600 |
| T7018 | ★ | BLOCKED | FINITE_COMPUTATION | BLOCKED[the 106 nilpotent theta-orbits of E8/Z5 need the explicit g1 x g1 -> g2 bracket over Q(zeta_5), which T7017 records as blocked; no certified orbit list in S93] |
| T7019 | ★ | BLOCKED | FINITE_COMPUTATION | BLOCKED[closure order and stabiliser jumps need the T7018 orbit list (blocked)] |
| T7020 | ★ | PROVEN | THEOREM | PROVEN[E8 = sl5 + sl5 + 4 x (C^5 (x) Lambda^2 C^5): 48 + 4 x 50 = 248; Lambda^2 C^5 a factor of every g_i] |
| T7021 | ★ | PROVEN | FINITE_COMPUTATION | CLASSIFICATION_WITH_LAYER_SUPPORT[not a selector (Rule 90)] |
| T7022 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | CROSS_MATRIX[B: rank-2 identifiable only with relaxation first; C: candidate local map; F: native iota 0 => no rank-2 result feeds a typed Q construction] |
| T7023 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[L1-L4 recomputed over the S93 pool: 16 supplied / declared premises; 7 of 9 layers blocked, 0 premise-liftable; no layer is premise-liftable (every blocking source is a FINITE_COMPUTATION / THEOREM obstruction), so no L2 proof object exists; S89 L1L4 carried (present); recomputed STRICT layers equal the Java layers] |
| T7024 | ★ | NOT_DERIVED | EXTERNAL_COMPARATOR | COMPARATOR_v2.5[S92 rows (holonomy partial; structure group, orientation, family, non-abelian residual NOT_DERIVED) + bundle NO_GO, spectral triple partial (H_F, KO 6), family kernel NOT_DERIVED] |
| T7025 | ★ | UNDERDETERMINED | THEOREM | SST93_STRICT[RANK_IDENTIFIABILITY=2, LOCAL_MAP=1, CAPACITY=1, A3=2, Q_CARRIER=2, ORIENTATION=2, BUNDLE_CONNECTION=2, SPECTRAL_TRIPLE=2, FAMILY=2] => SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] |
| T7026 | ★ | UNDERDETERMINED | EXPLICIT_USER_DECISION | SST93_SPLIT_ALL[RANK_IDENTIFIABILITY=2, LOCAL_MAP=1, CAPACITY=1, A3=2, Q_CARRIER=2, ORIENTATION=2, BUNDLE_CONNECTION=2, SPECTRAL_TRIPLE=2, FAMILY=2] => SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (AD-85 pending; separate) |
| T7027 | ★ | PROVEN | FINITE_COMPUTATION | GATE_V28[7/7 synthetic cases over 9 layers; 3 negative controls rejected] |
| T7028 | ★ | PROVEN | FINITE_COMPUTATION | DIAGRAM_FROM_T_VERDICTS[11 arrows; worst class over sources] |
| T7029 | ★ | PROVEN | FINITE_COMPUTATION | STAR_DISCIPLINE[122/122 star tasks of Blocks B-H with computed verdicts; violations 0; writer completes T7018, T7019, T7023, T7035-T7037 and Block A] |
