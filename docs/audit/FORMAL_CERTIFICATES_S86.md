# Formal certificates (T5826–T5831)

**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `SM_STRUCT_CONDITIONAL[P*]`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET.

Install: `cos-install manual apps/ccdr-research-toolchain/setup/lean.sh --app ccdr-research-toolchain` → Lean (version 4.15.0, x86_64-unknown-linux-gnu, commit 11651562caae, Release) (core, no mathlib).

| file | status | exit | seconds |
|---|---|---|---|
| DEG86.lean | FINITE_CERTIFICATE_CHECKED | 0 | 0.39 |
| Jacobi86.lean | FINITE_CERTIFICATE_CHECKED | 0 | 3.0 |
| PMT86.lean | FINITE_CERTIFICATE_CHECKED | 0 | 0.19 |

`native_decide` trusts Lean's compiled evaluator; these are finite certificate checks of exported rows, not PROVEN_FORMALLY_CHECKED theorems. Mutated copies (one changed table entry / mask / structure constant) fail.

## Task verdicts

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| 5826 |  | Lean installation attempt | `PROVEN_AND_IMPLEMENTED` | Lean attempted: cos-install manual apps/ccdr-research-toolchain/setup/lean.sh --app ccdr-research-toolchain installed elan + Lean 4.15.0 (core, no mathlib) - Lean 4.15.0: 3/3 files FINITE_CERTIFICATE_CHECKED (native_decide), 0 PROVEN_FORMALLY_CHECKED. |
| 5827 |  | Formal certificate: NPU theorem | `PROVEN_COMPUTER_ASSISTED` | formal-export-86 rows 5827 (84 NPU obligations) and DEG86.lean (DEG table + unique line maximum) checked by Lean native_decide: finite certificate, not a formal proof of the all-r theorem. |
| 5828 |  | Formal certificate: moment-map triangle theorem | `BLOCKED_WITH_EXACT_REASON` | Moment-map triangle rows exported (formal-export-86 rows 5828) but no Lean statement: core Lean without mathlib has no rationals/Hermitian forms library; checker-ready rows only. |
| 5829 |  | Formal certificates: native bracket and Peirce identities | `PROVEN_COMPUTER_ASSISTED` | formal-export-86 rows 5829/15829 (12-dim, 220 triples, 0 violations; Peirce flags) and Jacobi86.lean checked by Lean native_decide (finite). |
| 5830 |  | Formal certificate: PMT entailment/minimality | `PROVEN_COMPUTER_ASSISTED` | formal-export-86 rows 5830/15830 and PMT86.lean: antichain, minimum cardinality 6, core atoms checked by Lean native_decide; entailment itself is the Java PMT re-checked by Python I7. |
| 5831 |  | Formalisation status | `PROVEN_AND_IMPLEMENTED` | Formalisation status (FORMAL_CERTIFICATES_S86.md): 3 Lean files FINITE_CERTIFICATE_CHECKED (native_decide), 0 PROVEN_FORMALLY_CHECKED claims. |
