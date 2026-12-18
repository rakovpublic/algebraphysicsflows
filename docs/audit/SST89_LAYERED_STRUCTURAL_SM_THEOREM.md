# SST-89 layered structural SM theorem

**Terminal (STRICT, binding-provisional): SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]**
Alternative (SPLIT_ALL, provisional while AD-85 is pending): SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]
Scope: local gauge-and-fermion representation theorem (rule 7). Not a full SM derivation.

| layer | label |
|---|---|
| LOCAL | LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge] |
| CASCADE | SEQUENTIAL_CASCADE_CONDITIONAL[F_UPDATE,D_FOLD,H_UNIQUE,CLIFFOLD] |
| SELECTION | SELECTION: STRICT GRAPH_ONLY; SPLIT_ALL CONDITIONAL (provisional, AD-85 pending) |
| FIELD | FIELD: X_GAUGE CONNECTION_NO_GO_SCOPED[label-edge fold transport]; SEL_B^alg CONDITIONAL[SEL_B]; SEL_B^Lorentz BLOCKED; Higgs NOT_DERIVED; X_TENSOR^Lorentz BLOCKED |
| FAMILY | FAMILY: UNDERDETERMINED[C_ext u C_label]; history carrier NO_GO_SCOPED[frame dependent] |

SST row 6332: `0 1 2 1 1 1 6 5 6 6 1 1 0 0 1 2 1`. The code assigns the terminal (terminal-rule-89 / PR-GATE-24).

Cascade-to-SM diagram:

| arrow | status |
|---|---|
| B89 -> oriented A1 edge | CONDITIONAL |
| oriented edge -> endpoint cut [1:-5]/[5:-1] | UNDERDETERMINED |
| cut -> SM16 per orientation | CONDITIONAL |
| S-FRAME selector -> fold plane | NOT_DERIVED |
| fold plane -> two-fold A1 edge | CONDITIONAL |
| update F_UPDATE -> next selector | DERIVED |
| retrigger -> cascade continuation | CONDITIONAL |
| history -> plane (H_UNIQUE) | DERIVED |
| D_FOLD -> plane at A1 | DERIVED |
| coherence -> NPU/A3 | NOT_DERIVED |
| fold transport -> X_GAUGE connection | NO_GO_SCOPED |
| families -> F (3) | UNDERDETERMINED |
