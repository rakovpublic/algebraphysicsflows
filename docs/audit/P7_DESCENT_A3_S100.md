# P7 local-carrier descent and A3 selector S100

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

Atlas P7-S99: 16 complexes, 17 components, 81 vertices, 13 shared fibres; exhaustive (no sampling).

- invariant-plane variety: `INV2_VARIETY[17 components: 2 DETERMINED, 14 MODULI, 1 OBSTRUCTED (empty), 0 UNDERDETERMINED]`
- Q extension: `Q_EXTENSION[8 of 81 vertices determined (unique invariant plane on their component); others MODULI / OBSTRUCTED / off-component, not filled (AD-215)]`
- fibre product: `Q_FIBRE_PRODUCT_EMPTY[13 shared fibres: 6 empty, 1 unique, 6 moduli]`
- path independence: `PATH_INDEPENDENCE[10 of 17 components with trivial holonomy (every plane path independent); others: exactly Inv_2; glued atlas: 2 component(s); cycle basis complete true]`
- overlap recount: `OVERLAP_RECOUNT[277 pairs (S99: 277); by reason {BOTH_MODULI=197, BOTH_UNIQUE=1, ONE_EMPTY_INV2=34, UNIQUE_AND_MODULI=45}; S99 certified 1]`
- cocycle: `GROUPOID_COCYCLE_NONTRIVIAL[16 of 39 fundamental-cycle holonomies non-identity on the glued atlas; no Cech H^1 assigned]`
- descent: `Q_DESCENT_OBSTRUCTED[glued atlas of 16 complexes: component through 26 fibres has empty Inv_2 ((1,1)(4,1))]`; without CX15: `Q_DESCENT_OBSTRUCTED[glued atlas of 15 complexes: component through 26 fibres has empty Inv_2 ((1,1)(4,1))]`
- pairwise obstruction: `Q_DESCENT_OBSTRUCTED[pairwise: 19 of 120 complex pairs obstructed]`
- edge selectors: `EDGE_SELECTOR_DATA_ABSENT[no native A1 edge selector on P7-S99]`
- fermionic carrier descent: `FERMIONIC_CARRIER_ABSENT[no fermionic state carrier on the P7 fibres (BOSONIC_DIMENSION_MATCH_ONLY)]`

Witness: {"component": "glued:0", "root": 0, "vertices": 26, "nonsingular_edges": 64, "fundamental_cycles": 39, "cycle_count_check": true, "non_identity_holonomies": 16, "dimA": 17, "types": "(1,1)(4,1)", "q2class": 0, "inv2_dim": -1, "inv2_components": 0, "status": "OBSTRUCTED[Inv_2 empty]", "reason": "joint holonomy algebra of dimension 17 with types (1,1)(4,1) has no invariant 2-plane"}

| component | complex | V | E (nonsingular) | cycles | non-identity holonomies | dim A | types | Inv_2 dim | status |
|---|---|---|---|---|---|---|---|---|---|
| 0:0 | CX-LINE4 | 4 | 6 | 3 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 1:0 | CX-PLANE | 4 | 6 | 3 | 3 | 3 | (1,1)(1,1)(1,3) | 2 | MODULI[dim 2, 4 component(s)] |
| 2:0 | CX-TWOLINE | 4 | 4 | 1 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 3:0 | CX-C4 | 4 | 4 | 1 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 4:0 | CX-C6 | 6 | 8 | 3 | 3 | 3 | (1,1)(1,1)(1,3) | 2 | MODULI[dim 2, 4 component(s)] |
| 5:0 | CX-C4-REF | 8 | 14 | 7 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 6:0 | CX-LINE4-REF | 7 | 21 | 15 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 7:0 | CX-PL | 4 | 6 | 3 | 3 | 10 | (1,2)(3,1) | 0 | DETERMINED[unique invariant 2-plane] |
| 8:0 | CX-2CH | 7 | 9 | 3 | 1 | 3 | (1,1)(1,1)(1,3) | 2 | MODULI[dim 2, 4 component(s)] |
| 9:0 | CX-MIX | 6 | 11 | 6 | 5 | 3 | (1,1)(1,1)(1,3) | 2 | MODULI[dim 2, 4 component(s)] |
| 10:0 | CX86-2COMP | 2 | 1 | 0 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 10:1 | CX86-2COMP | 2 | 1 | 0 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 11:0 | CX86-PROP | 4 | 4 | 1 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 12:0 | CX86-TRI | 3 | 3 | 1 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 13:0 | CX86-PROP-REF | 7 | 13 | 7 | 0 | 1 | (1,5) | 6 | MODULI[dim 6, 1 component(s)] |
| 14:0 | CX86-PLANE3 | 4 | 6 | 3 | 3 | 10 | (1,2)(3,1) | 0 | DETERMINED[unique invariant 2-plane] |
| 15:0 | CX86-PENCIL | 5 | 10 | 6 | 6 | 17 | (1,1)(4,1) | -1 | OBSTRUCTED[Inv_2 empty] |

## A3 selector theorem

`A3_NOT_SELECTED[5 candidate selectors, each A3_TARGET_SHAPED with its failing condition; constructor: A3_FINITE_MAP_NOT_DERIVED]`

| candidate | equivariance | existence | uniqueness | compatibility | verdict |
|---|---|---|---|---|---|
| star invariant (a3-star71-analysis) | True | False | False | False | A3_TARGET_SHAPED[INVARIANT_DISTINCTION_ONLY: an invariant separating A3 is not a selector (Rule 194)] |
| global Q descent output | True | False | False | False | A3_TARGET_SHAPED[existence fails: Q_DESCENT_OBSTRUCTED[glued atlas of 16 complexes: component through 26 fibres has empty Inv_2 ((1,1)(4,1))]] |
| unique invariant planes (2 components) | True | True | True | False | A3_TARGET_SHAPED[compatibility fails: no native map from a component plane to the A3 star / A1 edge configuration] |
| E_min (spatial selection subspace) | False | False | False | False | A3_TARGET_SHAPED[excluded: GeometricToCarrierMap ABSENT (C60)] |
| S99 a3-native-fold-q-selector | False | False | False | False | A3_TARGET_SHAPED[A3_NOT_SELECTED[native fold direction (E3 DIRECTION_RULE_NOT_DERIVED[source directional saturation data chi_a; omega_a d] |

Spectral constructor rerun: `NOT_APPLICABLE[J / gamma / D constructor input absent: A3_FINITE_MAP_NOT_DERIVED]`. No E_min -> P7 use without a bridge (none exists).
