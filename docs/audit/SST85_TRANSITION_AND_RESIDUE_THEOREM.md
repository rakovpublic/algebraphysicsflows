# SST-85 — Transition and residue theorem (T5641–T5646)

I85 hash: PR-I85.json sha256 b162a4f7906be30ac8c9a26a4fe42314c08088bf7ca56dc9082ab93738936987.

## Part I — Stream T
Overall **N_PRESCRIBED_ONLY**: under the verbatim reading the fold is single-direction (k → k − 1 prescribed, not derived); eigen-readings are declared and give reading-dependent n. TT-1 underdetermined, TT-6 blocked. No HC edit (AD-54).

## Part II — R85
R85 = {A1, CLIFFOLD, D_FOLD, EXT_SEDS3, H_UNIQUE, INT_FLUX_SELECT, INT_T2FLUX, ISO_CARRIER, N_DIST, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT} (15 atoms). Core in every sufficient package: {SEL_B, X_GAUGE, X_TENSOR}; minimal residual size 4, 2 minimal sets: {EXT_SEDS3, SEL_B, X_GAUGE, X_TENSOR}; {SEL_B, X_GAUGE, X_TENSOR, X_TENSOR_SECT}. Entailment necessity on the v20 antichain: 68/68/68.

Derived over I85: D0_EQ_M, F_ALIGN, SPINZ4, X10, X22, X23b (D0_EQ_M, F_ALIGN, SPINZ4 only over ISO_CARRIER).

## Three-column counting against R84
| atom | S85 verdict | S84 verdict | class | in R85 | evidence change | scope change | relabel |
|---|---|---|---|---|---|---|---|
| A1 | NO_GO_SCOPED[U83] | NO_GO_SCOPED[U83] | GENERIC | yes | - | - | - |
| CLIFFOLD | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| D0_EQ_M | DERIVED_OVER[I85|ISO_CARRIER] | DERIVED_OVER[I84] | TARGET_SHAPED | no | - | scope: DERIVED_OVER[I84] -> DERIVED_OVER[I85|ISO_CARRIER] | - |
| D_FOLD | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| EXT_SEDS3 | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| F_ALIGN | DERIVED_OVER[I85|ISO_CARRIER] | DERIVED_OVER[I84] | TARGET_SHAPED | no | - | scope: DERIVED_OVER[I84] -> DERIVED_OVER[I85|ISO_CARRIER] | - |
| H_UNIQUE | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| INT_FLUX_SELECT | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| INT_T2FLUX | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| ISO_CARRIER | NO_GO_SCOPED[U85-CX] | NEW_OR_CLASS | TARGET_SHAPED | yes | - | - | new atom |
| N_DIST | NO_GO_SCOPED[U83] | NO_GO_SCOPED[U83] | GENERIC | yes | - | - | - |
| SCALAR_U1_FLUX | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes | - | - | - |
| SEL_B | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | GENERIC | yes | - | - | - |
| SPINZ4 | DERIVED_OVER[I85|ISO_CARRIER] | DERIVED_OVER[I84] | TARGET_SHAPED | no | - | scope: DERIVED_OVER[I84] -> DERIVED_OVER[I85|ISO_CARRIER] | - |
| X10 | DERIVED_OVER[I85] | DERIVED_OVER[I84] | CONVENTION | no | - | - | relabel: DERIVED_OVER[I84] -> DERIVED_OVER[I85] |
| X22 | DERIVED_OVER[I85] | DERIVED_OVER[I84] | GENERIC | no | - | - | relabel: DERIVED_OVER[I84] -> DERIVED_OVER[I85] |
| X23a | NO_GO_SCOPED[U83] | NO_GO_SCOPED[U83] | AUTHOR_DEFINITION | yes | - | - | - |
| X23b | DERIVED_OVER[I85] | DERIVED_OVER[I84] | GENERIC | no | - | - | relabel: DERIVED_OVER[I84] -> DERIVED_OVER[I85] |
| X_GAUGE | NO_GO_SCOPED[U85-CX] | NO_GO_SCOPED[U84-GAU] | GENERIC | yes | - | scope: NO_GO_SCOPED[U84-GAU] -> NO_GO_SCOPED[U85-CX] | - |
| X_TENSOR | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | GENERIC | yes | - | - | - |
| X_TENSOR_SECT | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | GENERIC | yes | - | - | - |

## Non-claims
No SM derivation; no adoption (AD-57 NOT YET); ISO_CARRIER not adopted; no dimension count derived; no gauge field; 0/54 physical gates; S₃ frozen; HC unchanged.
