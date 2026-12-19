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
| TransitionState->selector | CONDITIONAL/READING |
| selector->update | UNDERDETERMINED |
| update->retrigger | CONDITIONAL/READING |
| retrigger->history | PATH_DEPENDENT/NO_GO_SCOPED |
| history->D_FOLD | CONDITIONAL/READING |
| D_FOLD->two-fold A1 edge | PROVEN (literal in S89 Java; superseded by cascade-diagram-90) |
| history->orientation | CONDITIONAL/READING (literal in S89 Java; superseded by cascade-diagram-90) |
| coherence->NPU/A3 | PROVEN |
| oriented edge->LOCAL SM | PROVEN |
| LOCAL->gauge field | PATH_DEPENDENT/NO_GO_SCOPED |
| LOCAL->Higgs/Yukawa | NOT_DERIVED (literal in S89 Java; superseded by cascade-diagram-90) |
| LOCAL->family | UNDERDETERMINED (literal in S89 Java; superseded by cascade-diagram-90) |
