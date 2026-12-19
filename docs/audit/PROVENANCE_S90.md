# PROVENANCE — Session 90 (T6496–T6498)

## Typed results (rule 47)
| result | type | provenance | status | rule-47 consistent |
|---|---|---|---|---|
| B.update_law_nonunique | COUNTEREXAMPLE | FINITE_COMPUTATION | UNDERDETERMINED | yes |
| B.uniqueness_under_AFF | CONDITIONAL_THEOREM | THEOREM | CONDITIONAL | yes |
| B.uniqueness_under_BODY | CONDITIONAL_THEOREM | THEOREM | CONDITIONAL | yes |
| C.spectral_flag_simple | THEOREM | THEOREM | PROVEN_AND_IMPLEMENTED | yes |
| C.SFRAME_vs_SEIG1_domain | FINITE_EXACT | FINITE_COMPUTATION | PROVEN_COMPUTER_ASSISTED | yes |
| C.no_native_bridge | SCOPED_NO_GO | THEOREM | NO_GO_SCOPED | yes |
| C.bridge_conditional_on_frame | CONDITIONAL_THEOREM | THEOREM | CONDITIONAL | yes |
| D.orientation_torsor | THEOREM | FINITE_COMPUTATION | PROVEN_COMPUTER_ASSISTED | yes |
| D.no_equivariant_global_orientation | SCOPED_NO_GO | THEOREM | NO_GO_SCOPED | yes |
| E.polar_zero_on_native_edges | THEOREM | THEOREM | PROVEN_AND_IMPLEMENTED | yes |
| E.intertwiner_U1_torsor | FINITE_EXACT | FINITE_COMPUTATION | PROVEN_COMPUTER_ASSISTED | yes |
| E.native_connection | MISSING_INPUT | THEOREM | BLOCKED_WITH_EXACT_REASON | yes |
| F.family_multiplicity | UNDERDETERMINATION | THEOREM | UNDERDETERMINED | yes |
| G.ablation_recount | FINITE_EXACT | FINITE_COMPUTATION | PROVEN_COMPUTER_ASSISTED | yes |
| H.terminal_STRICT | CONDITIONAL_THEOREM | THEOREM | CONDITIONAL | yes |

Inconsistent: 0 of 15.

## Residual premises (R90)
| premise | origin |
|---|---|
| STATE_TYPE[mu_k independent transported component (AFF) vs body-determined (BODY)] | EXTRA_MATHEMATICAL_STRUCTURE |
| S-FRAME selector (AD-58) | EXPLICIT_USER_DECISION |
| S-EIG-1 simple lowest eigenvalue on the cell | EXTRA_MATHEMATICAL_STRUCTURE |
| D_FOLD = Lagrangian real structure / frame iota in U(5)/O(5) | EXTRA_MATHEMATICAL_STRUCTURE |
| ORIENTATION section of Or(Lambda^2 z_e) (AD-100) | EXPLICIT_USER_DECISION |
| X_GAUGE section of the U(1) intertwiner torsor (AD-101) | EXPLICIT_USER_DECISION |
| triangle plane coherence Q_y^(yx) = Q_y^(yz) | EXTRA_MATHEMATICAL_STRUCTURE |
| family multiplicity | EXTRA_MATHEMATICAL_STRUCTURE |
| comparator v2.1 target data | COMPARATOR_ASSUMPTION |
| one dimension per fold, local asynchronous chi -> 1 | CCDR_HARD_CORE |
