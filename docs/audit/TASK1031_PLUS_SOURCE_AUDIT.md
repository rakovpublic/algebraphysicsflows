# Session 46 — source audit (T1031–T1060)

## Input and provenance

* Branch `ccdr-derivation-audit`, HEAD `1985d7a4a66b2cef7e751e7444fd6b0cb26dcb37`, parent `bb3d3f5`, author placeholder "Your Name <you@example.com>", message "upd", unsigned.
* **Provenance correction:** the Session 45 records say "committed locally, not pushed". That is stale: the Session 45 source is on the remote as
  `1985d7a`. It differs from the Session 45 local commit `84399be` only in three generated files: `docs/CROSS_DOMAIN_OPERATION_CATALOG.md`,
  `docs/MATHEMATICS_COVERAGE.md` (still 3623 ops / 4172 records) and `docs/audit/CONTINUATION_MATHEMATICS_PROBE.json` (snapshot 3623 instead of 3631).
* On `1985d7a`, `sync_native_catalog.py --check` passes (3631 ops, 142 builders), but `coverage.py --check` FAILS with "stale generated report" for the
  two Markdown reports and the probe snapshot is stale. Session 46 regenerates all three (now 3644 ops, 4193 concepts, probe 63 outputs).

## Original-task text

* The verbatim statements of original Tasks 8 and 9 and CFS-A … CFS-F were searched for again: all 256 commits (`git log -S "CFS-A"`, `-S "CFS-F"`,
  `git grep` for "Task 8"/"Task 9" in every commit). The earliest mention is `7c523e2:TASK969_PLUS_TASK_RECORDS.json` with only
  `{"id": "CFS-A", "classification": "OPEN", "result": "not reached in Session43"}`. **No verbatim text exists in the repository; the source-gap
  label is kept**, and the reconstructed working definitions of `TASK1022_PLUS_CFS_A_F_MATRIX.json` are still used.

## Supplied versus native data

| item | status in Session 46 |
|---|---|
| α | chosen (3/4, also 1/2 tested): makes det g_E rational squares; not derived |
| colour u (TT) | supplied index u = 3 (S44 convention); every result is computed for that direction |
| Γ, weak | native: four-copy Γ from the parity isomorphism Ψ, carrier-index weak from Φ; TT chirality R_u central (no choice) |
| triality / generations | not used |
| CFS (a, b) | supplied parameters (1, 1/3) for the global bracket; P6 statements for general a, b |
| CFS witnesses | numerical optimiser and LP outputs rounded to rationals; only their exact verification is claimed |
| Majorana condition d₁ = 0, a ≠ 0 | supplied conditions (§6): hypercharge statement is CONDITIONAL on them |
| Tammes bound (N ≤ 12 at 60°) | cited (Schütte–van der Waerden 1951; Musin–Tarasov 2012), used only to exclude separated configurations |
| BBH antifield-independent descent | cited (Barnich–Brandt–Henneaux, Phys. Rep. 338 (2000) 439) |

## New source files

`MultiQuadraticNumber`, `CDTGluedCarrier`, `CausalSetParity`, `TwoTierNativeChirality`, `CFSPolarisationMeasure`, `EilenbergIdentityAnalysis`;
13 operations registered in `CCDRFinitePathAlgebra` (catalog rows added), 13 typed flows in `DAOModuleFlow`; JUnit `Task1031PlusSession46Test`
(11 tests); Python controls `tools/task1031_plus_controls.py` and `tools/test_task1031_plus_independent.py` (9 tests); witnesses in
`groupimp/src/test/resources/mathematics/session46_cfs_*_witness.txt`.
