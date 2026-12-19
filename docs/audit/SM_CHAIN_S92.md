# SM_CHAIN_S92 — AD-113..119 compliance, second-neighbourhood stars, E_coll → Q, cover search, L1–L4 (T6836–T6855)

Twisted holonomy group: PROVEN[twisted group (order 1920) isomorphic to W(D5) via g -> g (-I)^par(pi) (3686400 pairs); not the standard subset (meet 960); COMPARATOR PARTIAL]. Second neighbourhood: PROVEN_AND_IMPLEMENTED[81 second-neighbourhood stars from L_x cap L_z; Rule 63 equivariance 8/8]; FRAME_SCOPED[second neighbourhood frames 2/81 (S91 first star 2); complex-wide 2; new frames among the 79: 0]; MATCHING_SUPPLIED[equivariant axis matching possible at 0/81 vertices; no invented matching].
E_coll → Q: NO_NATIVE_MAP[E_coll -> Q: L_x cap sigma L_x = 0 at 81/81 vertices; complexification lands in T_spatial tensor C, not L_x; no native R^n -> L_x]. Double cover: NO_NATIVE_DOUBLE_COVER[4 candidates: Segre scalar T_yx T_xy = s id on 129/129 edges, positive rational on 26 only under the c = 1 representative (T unique up to C*: sign not native); det line connected; bipartite and star-ordering covers not native]; MONODROMY_OBSTRUCTED[Z2] (94/94 triangles; no native cover).

## L1–L4 over the S92 pool (T6848–T6849)
| layer | STRICT | blocking sources | their provenance | liftable by premises | minimal premise set |
|---|---|---|---|---|---|
| EVENT_RANK | 2 | T6857 | THEOREM | False | - |
| UPDATE | 1 | - | - | False | - |
| SELECTION_CASCADE | 2 | T6784 | THEOREM | False | - |
| ORIENTATION | 2 | T6845 | FINITE_COMPUTATION | False | - |
| TRANSPORT_FIELD | 2 | T6842 | THEOREM | False | - |
| FAMILY | 2 | T6847 | THEOREM | False | - |

Rank premises kept separate: RANK_ONE (AD-120 open hypothesis) (T6853), RANK_R_CLUSTER (cluster rule candidate) (T6776), CASCADE_STOP (sequential stop rule) (T6798).

## Computed ablation (T6850)
| premise removed | rank premise | layers changed | gate |
|---|---|---|---|
| T6718 | False | - | BLOCKED |
| T6720 | False | - | BLOCKED |
| T6730 | False | - | BLOCKED |
| T6732 | False | - | BLOCKED |
| T6742 | False | - | BLOCKED |
| T6748 | False | - | BLOCKED |
| T6749 | False | - | BLOCKED |
| T6755 | False | - | BLOCKED |
| T6761 | False | - | BLOCKED |
| T6771 | False | - | BLOCKED |
| T6775 | False | - | BLOCKED |
| T6776 | True | - | BLOCKED |
| T6786 | False | - | BLOCKED |
| T6787 | False | - | BLOCKED |
| T6789 | False | - | BLOCKED |
| T6790 | False | - | BLOCKED |
| T6795 | False | - | BLOCKED |
| T6800 | False | - | BLOCKED |
| T6836 | False | UPDATE | BLOCKED |
| T6840 | False | - | BLOCKED |
| T6843 | False | - | BLOCKED |
| T6846 | False | - | BLOCKED |
| T6853 | True | - | BLOCKED |
| T6860 | False | - | BLOCKED |
| T6798 | True | - | BLOCKED |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6836 | ★ | CONDITIONAL | EXPLICIT_USER_DECISION | UPDATE_CONDITIONAL[AD-113 rank-r; AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE visible] |
| T6837 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[twisted group (order 1920) isomorphic to W(D5) via g -> g (-I)^par(pi) (3686400 pairs); not the standard subset (meet 960); COMPARATOR PARTIAL] |
| T6838 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[81 second-neighbourhood stars from L_x cap L_z; Rule 63 equivariance 8/8] |
| T6839 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | FRAME_SCOPED[second neighbourhood frames 2/81 (S91 first star 2); complex-wide 2; new frames among the 79: 0] |
| T6840 | ★ | CONDITIONAL | PREMISE_SUPPLIED | MATCHING_SUPPLIED[equivariant axis matching possible at 0/81 vertices; no invented matching] |
| T6841 | ★ | NOT_DERIVED | THEOREM | NO_NATIVE_MAP[E_coll -> Q: L_x cap sigma L_x = 0 at 81/81 vertices; complexification lands in T_spatial tensor C, not L_x; no native R^n -> L_x] |
| T6842 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | CLASS_C_COMPARATOR[extra structure only; STRICT TRANSPORT/FIELD NO_GO scoped (AD-116)] |
| T6843 |  | NOT_DERIVED | PREMISE_SUPPLIED | NOT_DERIVED[U(3) x U(2) links extra structure; S91 scope kept] |
| T6844 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | NO_NATIVE_DOUBLE_COVER[4 candidates: Segre scalar T_yx T_xy = s id on 129/129 edges, positive rational on 26 only under the c = 1 representative (T unique up to C*: sign not native); det line connected; bipartite and star-ordering covers not native] |
| T6845 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | MONODROMY_OBSTRUCTED[Z2] (94/94 triangles; no native cover) |
| T6846 |  | PROVEN | DECLARED | RETIRED[81/73 not used by any active status] |
| T6847 | ★ | UNDERDETERMINED | THEOREM | FAMILY_UNDERDETERMINED[no native multiplicity theorem; BWB/Kodaira MODULO AD-83] |
| T6848 |  | PROVEN | FINITE_COMPUTATION | PROVEN[L1-L4 recomputed over the S92 pool: 24 supplied / declared premises + 3 rank premises kept separate; 5 layers blocked, 0 liftable by premises; S89 TASK6191_PLUS_L1L4.json carried unchanged (present)] |
| T6849 |  | NOT_DERIVED | FINITE_COMPUTATION | NOT_DERIVED[condition not met: no minimal premise set exists: every blocking layer source is a FINITE_COMPUTATION / THEOREM obstruction, so no L2 proof object can be formed] |
| T6850 |  | PROVEN | FINITE_COMPUTATION | PROVEN[25 premises ablated (Rule 41); rank-one premise T6853 ablation changes no layer (gate BLOCKED); no other hypothesis altered] |
| T6851 |  | PROVEN | THEOREM | RECORDED[Lambda(5) constant product; nonconstant family needs a native twist and a varying base] |
| T6852 |  | UNDERDETERMINED | FINITE_COMPUTATION | H_UNIQUE_CANDIDATE[(1,1,1,2): cluster r = 3 removes order dependence but is endpoint-inadmissible in d = 4; extent strata = U eigenstrata on boxes only] |
| T6853 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CASCADE_CONDITIONAL[rank-one premise (AD-120) \| cluster candidate r = 3 at (1,1,1,2) inadmissible \| Path C sequential: no stop on boxes (c = 1); m_cascade not merged] |
| T6854 |  | PROVEN | FINITE_COMPUTATION | PROVEN[provenance propagated to 125 computed verdicts; Rule 47 cap evaluated on 6 layers] |
