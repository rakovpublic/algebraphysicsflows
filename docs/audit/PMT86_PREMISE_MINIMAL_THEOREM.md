# PMT-86 — premise-minimal theorem (T5799–T5800, T5818)

**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `SM_STRUCT_CONDITIONAL[P*]`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET.

Pool U_PM86 (20 atoms, frozen in PR-PMT86): A1, CLIFFOLD, D_FOLD, EXT_SEDS3, H_UNIQUE, INT_FLUX_SELECT, INT_T2FLUX, ISO_CARRIER, N_DIST, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, NPU, FSB, MULT_F_3, P_KN_DEG, MAX_INSTABILITY.

Exhaustive: 1048576 subsets, 45864 entail P7.STRUCT86.GATE, empty set does not, full pool does, 0 monotonicity violations (Python I7 agrees).

In every minimal set: SEL_B, X23a, X_GAUGE, X_TENSOR. In none: A1, CLIFFOLD, ISO_CARRIER. Minimum cardinality 6 (3 sets).

| # | |P*| | atoms | leave-one-out failing step |
|---|---|---|---|
| 1 | 8 | D_FOLD, EXT_SEDS3, H_UNIQUE, N_DIST, SEL_B, X23a, X_GAUGE, X_TENSOR | D_FOLD→S1; EXT_SEDS3→S6_count; H_UNIQUE→S1; N_DIST→S1; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3 |
| 2 | 9 | D_FOLD, H_UNIQUE, INT_FLUX_SELECT, INT_T2FLUX, N_DIST, SEL_B, X23a, X_GAUGE, X_TENSOR | D_FOLD→S1; H_UNIQUE→S1; INT_FLUX_SELECT→S6_count; INT_T2FLUX→S6_count; N_DIST→S1; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3 |
| 3 | 9 | D_FOLD, H_UNIQUE, INT_FLUX_SELECT, N_DIST, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR | D_FOLD→S1; H_UNIQUE→S1; INT_FLUX_SELECT→S6_count; N_DIST→S1; SCALAR_U1_FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3 |
| 4 | 6 | EXT_SEDS3, SEL_B, X23a, X_GAUGE, X_TENSOR, NPU | EXT_SEDS3→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; NPU→S1 |
| 5 | 7 | INT_FLUX_SELECT, INT_T2FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, NPU | INT_FLUX_SELECT→S6_count; INT_T2FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; NPU→S1 |
| 6 | 7 | INT_FLUX_SELECT, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, NPU | INT_FLUX_SELECT→S6_count; SCALAR_U1_FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; NPU→S1 |
| 7 | 6 | EXT_SEDS3, SEL_B, X23a, X_GAUGE, X_TENSOR, FSB | EXT_SEDS3→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; FSB→S1 |
| 8 | 7 | INT_FLUX_SELECT, INT_T2FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, FSB | INT_FLUX_SELECT→S6_count; INT_T2FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; FSB→S1 |
| 9 | 7 | INT_FLUX_SELECT, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, FSB | INT_FLUX_SELECT→S6_count; SCALAR_U1_FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; FSB→S1 |
| 10 | 9 | D_FOLD, H_UNIQUE, N_DIST, SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, MULT_F_3 | D_FOLD→S1; H_UNIQUE→S1; N_DIST→S1; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; X_TENSOR_SECT→S6_count; MULT_F_3→S6_count |
| 11 | 7 | SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, NPU, MULT_F_3 | SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; X_TENSOR_SECT→S6_count; NPU→S1; MULT_F_3→S6_count |
| 12 | 7 | SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, FSB, MULT_F_3 | SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; X_TENSOR_SECT→S6_count; FSB→S1; MULT_F_3→S6_count |
| 13 | 7 | EXT_SEDS3, N_DIST, SEL_B, X23a, X_GAUGE, X_TENSOR, P_KN_DEG | EXT_SEDS3→S6_count; N_DIST→S1; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; P_KN_DEG→S1 |
| 14 | 8 | INT_FLUX_SELECT, INT_T2FLUX, N_DIST, SEL_B, X23a, X_GAUGE, X_TENSOR, P_KN_DEG | INT_FLUX_SELECT→S6_count; INT_T2FLUX→S6_count; N_DIST→S1; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; P_KN_DEG→S1 |
| 15 | 8 | INT_FLUX_SELECT, N_DIST, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, P_KN_DEG | INT_FLUX_SELECT→S6_count; N_DIST→S1; SCALAR_U1_FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; P_KN_DEG→S1 |
| 16 | 8 | N_DIST, SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, MULT_F_3, P_KN_DEG | N_DIST→S1; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; X_TENSOR_SECT→S6_count; MULT_F_3→S6_count; P_KN_DEG→S1 |
| 17 | 6 | EXT_SEDS3, SEL_B, X23a, X_GAUGE, X_TENSOR, MAX_INSTABILITY | EXT_SEDS3→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; MAX_INSTABILITY→S1 |
| 18 | 7 | INT_FLUX_SELECT, INT_T2FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, MAX_INSTABILITY | INT_FLUX_SELECT→S6_count; INT_T2FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; MAX_INSTABILITY→S1 |
| 19 | 7 | INT_FLUX_SELECT, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, MAX_INSTABILITY | INT_FLUX_SELECT→S6_count; SCALAR_U1_FLUX→S6_count; SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; MAX_INSTABILITY→S1 |
| 20 | 7 | SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, MULT_F_3, MAX_INSTABILITY | SEL_B→S1; X23a→S1; X_GAUGE→S10; X_TENSOR→S3; X_TENSOR_SECT→S6_count; MULT_F_3→S6_count; MAX_INSTABILITY→S1 |

Consistency: T_nat model 0 satisfies the configuration atoms of every P* (pmt-minimal-86 mode 2); field atoms are declared data. **Minimality is relative to U_PM86 only, not to all imaginable theories (rule 27).**

## Task verdicts

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| 5799 | ★ | Candidate premise sets and chain entailment | `PROVEN_COMPUTER_ASSISTED` | pmt-entail-86: all 2^20 = 1048576 subsets of U_PM86 evaluated on gate v21; 45864 entail P7.STRUCT86.GATE; empty set does not, full pool does; 0 monotonicity violations; Python I7 bitset re-evaluation agrees. |
| 5800 | ★ | Premise minimality, independence and consistency | `PROVEN_COMPUTER_ASSISTED` | pmt-minimal-86: 20 inclusion-minimal sets (min cardinality 6), every proper subset fails with failing step (S1, S3, S6_count or S10); consistency model T_nat model 0 for every P*; minimality relative to U_PM86 only (rule 27). Lean PMT86.lean (antichain, min card, core atoms) Lean 4.15.0: 3/3 files FINITE_CERTIFICATE_CHECKED (native_decide), 0 PROVEN_FORMALLY_CHECKED. |
