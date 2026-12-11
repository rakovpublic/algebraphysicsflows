# Session 26 source and provenance audit (T778–)

## Live branch

* `ccdr-derivation-audit` HEAD (branch ref, authoritative): `affd74188a42c7ca7c574fd5e528fdf97a10ad54`, message "upd", author = committer `dmytro <dmytro.rakovskyi@reality.co>`, 2026-12-09T16:08:04+02:00, tree `73acacdab6b4bd2475763e00c1d594752bb4e00e`, parent `744a75986595b2916ede70ba5a977ee45e681108` (tree `a95ced9e…`). Unsigned (`verification.verified = false`).
* Branch protection: none. Commit status: `pending`, 0 statuses. GitHub Actions runs for `affd741`: 0. **CI not verified.**
* `affd741` vs `744a759`: 26 files (10 added, 16 modified), exactly the Session 25 manifest. Applying `SESSION25_delta_against_744a759.patch.txt` to `744a759` reproduces tree `73acacd` byte-for-byte, so **Session 25 is committed verbatim** and all six Session 25 operations, `Task749PlusSession25Test.java`, `tools/session25_controls.py` and `tools/test_task749_plus_independent.py` are present. Session 25 was not reapplied.
* Local working tree at start: fresh clone, no independent modifications.

## Provenance corrections (current state, history preserved)

A dated "Provenance update (Session 26)" note was inserted (no historical sentence deleted) in `SESSION25_REPORT_Tasks749_PLUS.md`, `TASK749_PLUS_MATHEMATICAL_RESULTS.md`, `TASK749_PLUS_SOURCE_AUDIT.md`, `NEXT_SESSION_CHECKPOINT_TASK_PLUS.md` (Session 25 section) and `AUTONOMOUS_RESEARCH_LEDGER.md`; `TASK749_PLUS_VERIFICATION_SUMMARY.json` gained `provenance_update_session26`; `AUTONOMOUS_RESEARCH_STATUS.json` now has `committed_head = input_head = affd741`, a `provenance` block, and the Session 25 snapshot under `historical_previous_status.session25`. Statement: Session 25 input `744a759`; changes committed in `affd741`; Session 25 verification was on its working tree (sources identical to the committed tree), not rerun on the commit object by Session 25; CI not verified.

## Session 25 claim audit (prompt §14)

| # | item | finding | action |
|---|---|---|---|
| 1 | T749 j / W_Q | j commutes with Γ only on the line; swaps chirality on Λ⊗W. Global W_Q REFUTED. | T778; javadoc of `cdtFoliationCompactRealFormCertificate` and its catalog condition now say "line model only"; W_Q re-scoped to Q_T |
| 2 | T750 maximality | now PROVED for all ranks (T779) | new op + tests |
| 3 | T755 256 placements | classification of the native-placement category only | T781 scope; catalog condition for `connes-order-zero-representation-classification` unchanged (already says native placements) |
| 4 | T756 supplied channel | correct: channel is an input; T779/T780 now identify it as the output of the colour-singlet axiom | catalog condition of `native-hypercharge-unimodularity-certificate` now says "SUPPLIED Segre channel; W_Q under Q_T" |
| 5 | T756 Z6 inherited | recomputed from the derived ray (T782, Fraction control) | documented |
| 6 | T757 selected blocks | general rank law (T783) | new op |
| 7 | T752 Betti range / metric | unchanged; T785.1 shows any positive cochain metric suffices for the index statement | documented |
| 8 | T753 zero index | extended to D-commuting overlaps only (T785.1) | documented |
| 9 | T759 module axiom | = commutant M8(R); not a Dixon bimodule (T788) | new op |
| 10 | T760 associator | structural only; T789 OPEN | carried |
| 11 | T762 signatures | examples, not a universal CST no-go | carried |
| 12 | T764 (8,8) | algebraic, not a minimiser | carried |

The `majorana-first-order-subalgebra-certificate` catalog condition now states that its tested families are examples and that the general statement is T779.

## Code defects found and fixed in Session 26 development

1. `cdtQuaternionicStructureFullCarrierAudit` first used `s24OctUnit(7).toVector()` (a 7-dimensional imaginary-part vector) against 8×8 derivation matrices → `MathFailure: Incompatible matrix/vector product`. Replaced by the existing `s24ColourDerivations(7)`. Found by the targeted Maven run; rerun passes.
No Session 25 source defect other than the T749 scope (item 1) was found.

## Architecture

All new operations are `unary(...)` registrations in the existing owner `CCDRFinitePathAlgebra` (Vec→Mat transfer or Mat→Mat one-operand dispatch per the existing rule), implemented in `FiniteAlgebraFieldAction`, catalogued in `concrete-catalog.tsv` (+4 rows, registration order) and reached through `DAOModuleFlow` (T778, T779, T783) or `TwoTierFlow` (T788). No new registry, dispatcher, engine or flow. The Dixon computation uses the actual `RationalDixonZ2` product (right multiplication matrices built from `RationalDixonZ2.multiply`); nonassociativity is untouched.

## 46 truncated-name duplicates

Not touched (no deletion, no cleanup patch applied).
