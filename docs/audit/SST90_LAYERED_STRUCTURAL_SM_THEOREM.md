# SST-90 — LAYERED STRUCTURAL SM THEOREM

**STRICT (governing, AD-94): `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`. SPLIT_ALL (separate): `SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]`.** AD-85 PENDING_AUTHOR, recorded separately.

## Layers
| layer | STRICT code | SPLIT_ALL code | differs |
|---|---|---|---|
| LOCAL | 0 | 0 | 0 |
| CASCADE | 1 | 1 | 0 |
| SELECTION | 2 | 1 | 1 |
| FIELD | 1 | 1 | 0 |
| FAMILY | 1 | 1 | 0 |

S90 layer results: UPDATE `UPDATE_UNDERDETERMINED[{U0, U1}; A_src = BASE + COMM]`; ORIENTATION `ORIENTATION_TORSOR[local system on the oriented-edge set]`; X_GAUGE `LINK_TORSOR[U(1) = Levi centre acting with charge 2]`; FAMILY `UNDERDETERMINED[family multiplicity]; diagnostic INDEX_ONLY`; A1 edge `CONDITIONAL[frame / real structure iota in U(5)/O(5)]`.

## Comparator v2.2 (typed, per trivialisation)
| category | verdict |
|---|---|
| gauge_algebra_root_data | EXACT |
| sm16_multiset | EXACT |
| charge_lattice_primitive | EXACT |
| chirality | EXACT |
| anomalies | EXACT |
| sm15 | PARTIAL |
| global_group | NOT_DERIVED |
| higgs | NOT_DERIVED |
| yukawa | NOT_DERIVED |
| doublet_triplet | NOT_DERIVED |
| families | NOT_DERIVED |
| orientation_assignment | EXACT |

## Cascade-to-SM diagram (computed)
| arrow | S90 status (computed) | source operation |
|---|---|---|
| TransitionState->selector | CONDITIONAL | spectral-flag-90 |
| selector->update | UNDERDETERMINED | update-theorem-90 |
| update->retrigger | CONDITIONAL | cascade-terminal-89 |
| retrigger->history | NO_GO_SCOPED | update-theorem-90 |
| history->D_FOLD | CONDITIONAL | a1-bridge-90 |
| D_FOLD->two-fold A1 edge | PROVEN_AND_IMPLEMENTED | a1-bridge-90 |
| history->orientation | NO_GO_SCOPED | orientation-90 |
| coherence->NPU/A3 | PROVEN_AND_IMPLEMENTED | cascade-terminal-89 |
| oriented edge->LOCAL SM | CONDITIONAL | local-sm-89 |
| LOCAL->gauge field | BLOCKED_WITH_EXACT_REASON | edge-intertwiner-90 |
| LOCAL->Higgs/Yukawa | OPEN | higgs-terminal-89 |
| LOCAL->family | UNDERDETERMINED | family-carrier-90 |

## Non-claims
- No update law is derived; U-RESTRICT is not promoted; no premise is adopted (AD-97).
- No native D_FOLD, orientation section, connection, Higgs, Yukawa, global group or family number.
- SPECTRAL-FLAG is a reading conditional on U0 and S-EIG-1 (AD-98).
- STRICT governs; SPLIT_ALL is a comparator only; AD-85 is not answered.
