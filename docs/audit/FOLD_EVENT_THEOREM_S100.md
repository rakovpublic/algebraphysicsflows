# Fold-event theorem S100 (occupancy selection OT1-OT4, SF1, NR1, first hit, q table v2)

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

## OT1-OT4 occupancy tensor and spectral selection

- `fold-occupancy-tensor-v2` (I3 box (1,2,3,5), provenance CONDITIONAL): `OCCUPANCY_TENSOR[UNIFORM_PIECE_MOMENT, POSITIVE_MEASURE, tr U = S_total = 30]`; U = diag(10/13, 40/13, 90/13, 250/13), tr U = S_total = 30.
- kernel claims: symmetric: KERNEL_INDEPENDENT (second moments are symmetric); frame_identity_U_aa: KERNEL_INDEPENDENT (definition of U_a as the a-a component); trace_identity_trU_eq_S_total: KERNEL_INDEPENDENT given tr Mhat = 1 on the support (normalisation of Q99-3.7.2w); chi_eq_trU_over_capacity: KERNEL_INDEPENDENT given the trace identity (C40); psd_positive_measure: KERNEL_INDEPENDENT (Mhat is a convex combination of PSD moments); OT4_Mhat_diag_L2_over_sumL2: KERNEL_DEPENDENT: holds for the ordinary uniform central moment (UNIFORM_PIECE_MOMENT); evenness alone is insufficient (EVEN_ISOTROPIC gives I/n) (C56); E_min_and_q_sel: KERNEL_DEPENDENT through U; defined for every kernel once U and g are given
- `fold-selection-subspace`: `E_MIN[q_sel = 1, lambda_min = 10/13, U# = g^-1 U; LEAST_OCCUPANCY_READING]`; (1,1,1,3): `E_MIN[q_sel = 3, lambda_min = 1/4, U# = g^-1 U; LEAST_OCCUPANCY_READING]`; (1,1,2): `E_MIN[q_sel = 2, lambda_min = 1/3, U# = g^-1 U; LEAST_OCCUPANCY_READING]`; non-uniform (2,2,3,3,7): `E_MIN[q_sel = 2, lambda_min = 336/25, U# = g^-1 U; LEAST_OCCUPANCY_READING]`.
- OT2 (source frame vs spectral): `SOURCE_FRAME_DATA_ABSENT[the Q99-3.7.1a adapted frame is not supplied as data; q_frame NOT_COMPUTABLE]`. q_sel and q_frame stay distinct; the Rayleigh witness U = R diag(1,3) R^T (checker OT2.rayleigh_non_eigenframe) shows a frame-axis minimum 43/25 > lambda_min = 1.
- OT3: `SELECTION_CODIMENSION[codim = q(q+1)/2 - 1 general, q - 1 diagonal; n = 2..6; genericity not transferred]`

| n | q | dim Sym(n) | stratum dim | codim | q(q+1)/2 - 1 | diagonal codim |
|---|---|---|---|---|---|---|
| 2 | 1 | 3 | 3 | 0 | 0 | 0 |
| 2 | 2 | 3 | 1 | 2 | 2 | 1 |
| 3 | 1 | 6 | 6 | 0 | 0 | 0 |
| 3 | 2 | 6 | 4 | 2 | 2 | 1 |
| 3 | 3 | 6 | 1 | 5 | 5 | 2 |
| 4 | 1 | 10 | 10 | 0 | 0 | 0 |
| 4 | 2 | 10 | 8 | 2 | 2 | 1 |
| 4 | 3 | 10 | 5 | 5 | 5 | 2 |
| 4 | 4 | 10 | 1 | 9 | 9 | 3 |
| 5 | 1 | 15 | 15 | 0 | 0 | 0 |
| 5 | 2 | 15 | 13 | 2 | 2 | 1 |
| 5 | 3 | 15 | 10 | 5 | 5 | 2 |
| 5 | 4 | 15 | 6 | 9 | 9 | 3 |
| 5 | 5 | 15 | 1 | 14 | 14 | 4 |
| 6 | 1 | 21 | 21 | 0 | 0 | 0 |
| 6 | 2 | 21 | 19 | 2 | 2 | 1 |
| 6 | 3 | 21 | 16 | 5 | 5 | 2 |
| 6 | 4 | 21 | 12 | 9 | 9 | 3 |
| 6 | 5 | 21 | 7 | 14 | 14 | 4 |
| 6 | 6 | 21 | 1 | 20 | 20 | 5 |

Genericity is a statement in matrix space; it is not transferred to initial data (no first-hit transversality of the occupancy map is available: the vector field is ABSENT on I3).

## SF1 and the selection-rule comparison

- I3 box: `SELECTION_RULES_AGREE[on this instance]`
- (1,1,1,3): `SELECTION_RULES_DISTINCT[least occupancy [0, 1, 2], capacity [0, 1, 2], isoperimetric scale-invariant [3], literal [3] (SF1, Q100-3.7.2b-8)]`
- grid n = 3: `SELECTION_RULES_DISTINCT[grid n = 3, L <= 3: 10 boxes; isoperimetric disagreements 3 / 0; capacity 0]`
- grid n = 4: `SELECTION_RULES_DISTINCT[grid n = 4, L <= 4: 35 boxes; isoperimetric disagreements 16 / 2; capacity 0]`

Least occupancy is the primary reading and the isoperimetric rule a comparator (AD-219 default, DEFAULT_PENDING_AUTHOR); no bridge is silently resolved.

## NR1 metric-projection reset

- SINGLE (I3): `SOURCE_QUOTED_PARTIAL[metric component only: h = g - ...; q_metric = 1; full reset NOT_COMPUTABLE (AD-214)]`
- SINGLE (1,1,1,3): `SOURCE_QUOTED_PARTIAL[metric component only: h = g - ...; q_metric = 1; full reset NOT_COMPUTABLE (AD-214)]`
- PROJECTOR (1,1,1,3): `SOURCE_QUOTED_PARTIAL[metric component only: h = g - ...; q_metric = 3; full reset NOT_COMPUTABLE (AD-214)]`
- hard-core test (I3): `HARD_CORE_TEST[q_source = 1 (HARD_CORE, Q99-3.7.1a); q_sel = 1: consistent]`; (1,1,1,3): `HARD_CORE_TEST[q_source = 1 (HARD_CORE, Q99-3.7.1a); q_sel = 3: SINGLE non-unique, PROJECTOR tension]`
- constraint transport (I1): `CONSTRAINTS_PRESERVED[L_F h_j in (h_1..h_k) over Q, 2 certificates]` - projection is not KK reduction; full-state reset ABSENT (AD-214).

Both completions are reported, neither adopted (AD-220 default).

## First hit and E29

- I1 on-Sigma datum (E29 repair): `BY_CONSTRUCTION[initial datum on Sigma: chi(initial) = 1; E1 vacuous on this instance (E29)]`
- I1 off-surface FIXTURE (content 61, chi0 = 1/2; never used in STRICT): `FIRST_HIT_BACKWARD_ONLY[forward TRIGGER_NOT_REACHED; contracting branch hits Sigma at tau* in (186867911039/274877906944, 747471644157/1099511627776]; chi(initial) = 1/2]`
- I3: `VECTOR_FIELD_ABSENT[ABSENT[SOURCE_INPUT_MISSING: nonlinear local update law for V_k between events] (AD-212)]`
- RVM: energy exchange is not equated with entropy transfer (equation of state, temperature, volume evolution and Weyl entropy evolution absent): no conditional flow (T8139 NOT_DERIVED).
- Native action / kinetic search (T8131): no quoted action; `ConstrainedVariationalStabilityAlgebra` NOT_CREATED[no native action] (T8132).

## H1 table (E35: regenerated, one row per n)

| n | inputs | time translation | sphere moves | rescalings | growing fwd / bwd |
|---|---|---|---|---|---|
| 3 | [3, 0, -1/3, 2/3, 2/3], W1(3) | 1 | 1 | 3 | 0 / 0 |
| 4 | W1(4) | 1 | 2 | 4 | 0 / 0 |
| 5 | W1(5) | 1 | 3 | 5 | 0 / 0 |
| 6 | W1(6) | 1 | 4 | 6 | 0 / 0 |
| 7 | W1(7) | 1 | 5 | 7 | 0 / 0 |
| 8 | W1(8) | 1 | 6 | 8 | 0 / 0 |
| 9 | W1(9) | 1 | 7 | 9 | 0 / 0 |
| 10 | W1(10) | 1 | 8 | 10 | 0 / 0 |

The S99 table listed n = 3 twice (two inputs produce the same certificate); the rows are now keyed by n with all inputs listed.

## Compactification amount table v2 (D = 5..11, endpoint 4)

| D | completion | branch | q_source | q_sel | q_frame | q_sat | q_metric | q_event^native | q_event^cmp | q_burst | N_events | q_eff |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| 5 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 1 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 1 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 5 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 1 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 5 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 1 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 5 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 1 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 1 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 5 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 1 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 5 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 1 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 6 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 2 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 2 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 6 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 2 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 6 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 2 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 6 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 2 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 2 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 6 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 2 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 6 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 2 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 7 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 3 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 3 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 7 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 3 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 7 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 3 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 7 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 3 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 3 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 7 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 3 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 7 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 3 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 8 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 4 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 4 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 8 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 4 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 8 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 4 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 8 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 4 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 4 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 8 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 4 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 8 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 4 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 9 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 5 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 5 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 9 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 5 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 9 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 5 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 9 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 5 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 5 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 9 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 5 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 9 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 5 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 10 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 6 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 6 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 10 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 6 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 10 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 6 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 10 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 6 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 6 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 10 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 6 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 10 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 6 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 11 | SINGLE | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 7 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 7 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 11 | SINGLE | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 7 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 11 | SINGLE | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | 1 per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 7 = D - endpoint (history-dependent) | metric-only cumulative = N_events; native NOT_COMPUTABLE |
| 11 | PROJECTOR | IMMEDIATE (f < phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | <= 7 sequential rank-one events under the CD3 hypotheses (CONDITIONAL) | <= 7 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 11 | PROJECTOR | EQUALITY (f = phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | UNDERDETERMINED[event-queue boundary semantics absent] | <= 7 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
| 11 | PROJECTOR | DELAYED (f > phi) | 1 HARD_CORE[Q99-3.7.1a] | SPECTRAL[instance-dependent; generic 1 i | NOT_COMPUTABLE[source frame da | DIRECTIONAL_SATURATION_DATA_AB | q_sel per event (metric component only) | NOT_COMPUTABLE[AD-214] | 1 BY_CONSTRUCTION[KK circle co | 1 per trigger (no zero-time burst); timing UNDERDETERMINED | <= 7 = D - endpoint (history-dependent) | metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE |
