# Fold-event theorem S99 (E1-E6, H1, DeWitt, q table)

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

Theorem record (`fold-event-theorem`, provenance CONDITIONAL): `FOLD_EVENT_THEOREM[E1 SOURCE_CONDITIONAL+FIXTURE (native UNDERDETERMINED); E2 SOURCE_CONDITIONAL+FIXTURE; E3 NOT_DERIVED; E4 q_source = 1 HARD_CORE, q_event^native NOT_COMPUTABLE, q_event^cmp = 1 BY_CONSTRUCTION; E5 SOURCE_CONDITIONAL[GR_BULK,KK]; E6 RELAXATION_LAW_ABSENT, three branches]`

| part | statement | native | source-conditional | comparator | missing object | verdict |
|---|---|---|---|---|---|---|
| E1 | trajectory from admissible data reaches Sigma_D; time bracketed exactly | UNDERDETERMINED[TRIGGER_SURFACE_DEFINED[Sigma = {chi = 1} as a set; event times undefined: VECTOR_FIELD_ABSENT[ABSENT[SOURCE_INPUT_MISSING: nonlinear local update law for V_k between events]]]] | TRIGGER_SURFACE[regular; first event backward NONE, forward NONE, base on Sigma] | none (GR has no chi) | nonlinear local update law; content law (AD-189 FIXTURE) | SOURCE_CONDITIONAL+FIXTURE; native UNDERDETERMINED |
| E2 | chi' != 0 at the reached point; sign per orientation | UNDERDETERMINED[no vector field] | TRANSVERSE[1 crossing(s): sign of chi' decided exactly from L_F(Dn - N) at the isolated root] | BKL wall crossing is transverse (bounce analogue) | nonlinear local update law | SOURCE_CONDITIONAL+FIXTURE; native UNDERDETERMINED |
| E3 | direction from source dchi, F, directional data and the constrained second variation on T C_D | DIRECTION_RULE_NOT_DERIVED[source directional saturation data chi_a; omega_a domain and normalisation (Q99-3.7.2w underdetermined; OP19 open); content model on the region (U_a needs one)]; CONDITIONAL branch unavailable (no exact flow: VECTOR_FIELD_ABSENT[ABSENT[SOURCE_INPUT_MISSING: nonlinear local update law for V_k between events]]) | DIRECTION_RULE_NOT_DERIVED[source directional saturation data chi_a; omega_a domain and normalisation (Q99-3.7.2w underdetermined; OP19 open); content model on the region (U_a needs one)]; CONDITIONAL[SHORTEST_AT_TRIGGER -> [a_1]] | BKL selects the negative-exponent axis (bounce, not fold) | source directional saturation data chi_a; omega_a domain and normalisation (Q99-3.7.2w underdetermined; OP19 open); content model on the region (U_a needs one) | NOT_DERIVED (native DIRECTION_RULE_NOT_DERIVED); GR_BULK branch CONDITIONAL |
| E4 | q_event = spatial fibre dimension of the actual reset map | q_source = 1 HARD_CORE; q_event^native NOT_COMPUTABLE[NATIVE_RESET_ABSENT: ABSENT[NATIVE_RESET_ABSENT: the source states that one direction is removed but gives no map on states]] | q_event^cmp = 1 BY_CONSTRUCTION (KK circle; box quotient): NATIVE_RESET_ABSENT[q_event^native NOT_COMPUTABLE]; comparators 4 (q_event^cmp = spatial fibre dimension n - rank, coordinate-free) | KK circle comparator | native reset/quotient map R_{D,q} | NOT_DERIVED natively; comparator 1 BY_CONSTRUCTION |
| E5 | R(Sigma_D) inside C_{D-q} with full constraint and transported fields | q_source = 1; C_{D-1} not checkable (no native constraints/reset) | POST_FOLD_CARRIER[K_{5,0} -> K_{4,1} by KK_CIRCLE[axis 1]] | KK reduction K_{d,m} -> K_{d-1,m+1} (S98 fold-kk-reduce, non-vacuum) | native reset map | SOURCE_CONDITIONAL[GR_BULK, KK, circle, isometry, truncation] |
| E6 | next event defined from x+ = R(x-); retrigger versus relaxation on the same trajectory | RELAXATION_LAW_ABSENT[ABSENT[RELAXATION_LAW_ABSENT]] | RETRIGGER_IMMEDIATE[chi+ = 61/31 >= 1 at x+ = R(x-)] | GR quiescent attractor (EXTERNAL_COMPARATOR, truncated sector) | relaxation criterion; timing order | RELAXATION_LAW_ABSENT; three timing branches (TIMING_ORDER_UNDERDETERMINED natively) |

## H1 (gauge-reduced homogeneous spectrum), corrected constraint

For Bianchi-I vacuum with lapse 1 the constrained linear solutions are the time translation (-eps p / t^2), n-2 neutral Kasner-sphere moves (c / t with 1^T c = p^T c = 0) and n
constant rescalings; after quotienting gauge (time translation, rescalings) there are no physical homogeneous growing modes in either orientation (Rule 172, C27). Exact instances on the W1
Kasner points n = 3..10 (`fold-gauge-reduced-spectrum`):

| n | time translation | sphere moves | rescalings | growing fwd / bwd | status |
|---|---|---|---|---|---|
| 3 | 1 | 1 | 3 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 3 | 1 | 1 | 3 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 4 | 1 | 2 | 4 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 5 | 1 | 3 | 5 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 6 | 1 | 4 | 6 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 7 | 1 | 5 | 7 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 8 | 1 | 6 | 8 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 9 | 1 | 7 | 9 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |
| 10 | 1 | 8 | 10 | 0 / 0 | NO_GO_SCOPED[homogeneous Bianchi-I: constrained modes = 1 ti |

General n: the linearised operator on the constraint row has eigenvalue -1 with multiplicity n-1 and -2 with multiplicity 1 (p-mode); the constraint removes one direction and the
p-mode is the time translation, leaving n-2 sphere moves; this is the S98 R2 computation with the corrected (lapse-1) constraint row, re-verified exactly for each n above.
Verdict AD-200: `NO_GO_SCOPED[homogeneous]`.

## DeWitt supermetric (AD-208)

`fold-kinetic-metric` n = 4: `DEWITT[signature (3,1,0) Lorentzian; Hamiltonian constraint = -(null cone form): true; volume-preserving restriction Euclidean: true; S98 log-extent Gram = DeWitt restriction exactly: true -> relabel SOURCE_CONDITIONAL[GR_BULK]; native metric NATIVE_ROUTE_UNDERDETERMINED]`

n = 10: `DEWITT[signature (9,1,0) Lorentzian; Hamiltonian constraint = -(null cone form): true; volume-preserving restriction Euclidean: true; S98 log-extent Gram = DeWitt restriction exactly: true -> relabel `

G = I - 1 1^T on log-scale rates (scalar block (1/2) G_AB when present): inertia (n-1, 1, 0), Hamiltonian constraint = null cone, Euclidean on the volume-preserving subspace; the S98
log-extent Gram is the DeWitt restriction (relabel, not NATIVE). Independent checker R3 recomputes the inertia by Sylvester elimination.

## Directional saturation, simultaneity, reset-map rank

- `fold-directional-saturation`: `DIRECTIONAL_SATURATION_DATA_ABSENT[ABSENT[DIRECTIONAL_SATURATION_DATA_ABSENT: scalar chi_k only; 'saturates first along' is qualitative]; scalar chi = 1 gives no direction-resolved saturation (C36)]`
- simultaneous rank (I1): `SIMULTANEOUS_RANK_UNDEFINED[directional saturation data absent: q_sat not computable; q_event^native NOT_COMPUTABLE[NATIVE_RESET_ABSENT: ABSENT[NATIVE_RESET_ABSENT: the source gives no reset/quotient map on states]]]`
- `fold-reset-map`: `NATIVE_RESET_ABSENT[q_event^native NOT_COMPUTABLE]; comparators 4 (q_event^cmp = spatial fibre dimension n - rank, coordinate-free)`
- comparator reset maps (spatial fibre dimension, strata): BOX_QUOTIENT[axis 1]: rank 3, q_event^cmp 1, strata [1], BOX_QUOTIENT[axis 2]: rank 3, q_event^cmp 1, strata [1], BOX_QUOTIENT[axis 3]: rank 3, q_event^cmp 1, strata [1], BOX_QUOTIENT[axis 4]: rank 3, q_event^cmp 1, strata [1]
- no-map theorem (AD-200 iii): `NO_MAP_THEOREM[KK circle on axis 1 vs axis 2: both remove exactly one direction (q = 1, 1), both land on C_{d-1}, both consistent with chi, Q99-3.7.1a, the hard core and the endpoint rule; outputs non-isometric: the source rank rule does not determine the direction or the reset]`

## q table (D = 5..11)

| D | q_source | q_sat | q_event^native | q_event^cmp | N_events (cascade, conditional) | q_eff = sum q_i | predicted |
|---|---|---|---|---|---|---|---|
| 5 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 1 | 1 | False |
| 6 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 2 | 2 | False |
| 7 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 3 | 3 | False |
| 8 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 4 | 4 | False |
| 9 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 5 | 5 | False |
| 10 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 6 | 6 | False |
| 11 | 1 HARD_CORE | DIRECTIONAL_SATURATION_DATA_ABSENT | NOT_COMPUTABLE[NATIVE_RESET_ABSENT] | 1 (KK circle, BY_CONSTRUCTION); T^q direct maps: q (comparison objects, HARD_CORE_TENSION for q > 1) | 7 | 7 | False |

`q_eff = N_events` holds only conditionally (every actual q_i = 1 under the comparator circle reduction); neither count is predicted.
