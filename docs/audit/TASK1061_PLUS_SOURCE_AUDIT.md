# Session 47 — source audit (T1061–T1090)

## Input and provenance

* Branch `ccdr-derivation-audit`, HEAD `45648b8dbe0de8c6bb6304421b444ec3e9f0555b`, parent `1985d7a`, author placeholder "Your Name <you@example.com>",
  message "upd", unsigned.
* **Provenance correction (current provenance only):** the Session 46 records say "committed locally … not pushed". That is stale: the Session 46
  source is on the remote as `45648b8`. Its tree was compared file by file with the Session 46 deliverable ZIP of the local commit `087dd0b`:
  identical except for one extra root file `pax_global_header` (git-archive metadata, content `52 comment=087dd0b274bc9407ba5b8cf320e23cbb47fb2e9a`),
  i.e. the upload was made from `git archive 087dd0b`. Session 47 removes `pax_global_header` (it is not source). The historical Session 46
  records are kept unchanged.
* Baseline on `45648b8`: see `TASK1061_PLUS_VERIFICATION_SUMMARY.json`.

## Original-task text

Unchanged from Session 46: verbatim Task 8/9 and CFS-A … CFS-F statements are not in the repository; reconstructed working definitions are used.
The mapping of T1061–T1090 to original tasks is by topic (`TASK1061_PLUS_ORIGINAL47_CROSSWALK.json`).

## Supplied versus native data

| item | status in Session 47 |
|---|---|
| α | not selected (T1067): every α on the conic 3u² − 2v² = −5 works; 3/4 used, 83/4 and 479/4 cross-checked |
| face 5 / four-copy module | Session 46 native construction, reused |
| Majorana / Higgs neutrality | supplied: SM ray CONDITIONAL on Higgs neutrality (T1063); KO 6 does not select (T1065) |
| doubling M ⊕ M̄ | supplied for KO 6 (T1065) |
| spectral-action form (equal coefficients) | supplied (T1089) |
| colour index u (TT) | u = 4 for T1075–T1078 (Session 46 used u = 3 conventions; results are index-independent by the G2 action) |
| CFS (a, b) | (1, 1/3) for the bracket; scaling theorem covers all 0 < b < a |
| CFS witnesses | numerical optimiser/LP outputs rounded to rationals; only exact verification is claimed |
| LP saturation 0.96077 | NUMERICAL (scipy HiGHS), labelled |
| curved BD asymptotics | NUMERICAL extrapolation, labelled; exact values for N ≤ 60 |
| BBH antifield-dependent cohomology | cited (Barnich–Brandt–Henneaux, Phys. Rep. 338 (2000) 439), hypotheses checked natively |
| triality θ | repository `OctonionTriality` (unchanged) |

## New source files

`CDTChiralCompletion`, `CDTTransportField`, `CDTAnomalyDescent`, `CausalSetCurvedStructure` (mathematics.topology);
`TrialityColourCompatibility`, `TwoTierChiralCompletion`, `CFSGlobalClosure` (mathematics.representation); 24 operations registered in
`CCDRFinitePathAlgebra` (catalog rows added, 3644 → 3668), 24 typed flows in `DAOModuleFlow`; JUnit `Task1061PlusSession47Test` (18 tests); Python
`tools/task1061_plus_controls.py` and `tools/test_task1061_plus_independent.py` (13 tests); witnesses
`groupimp/src/test/resources/mathematics/session47_cfs_{upper,lp}_witness.txt`. Root `pax_global_header` removed. A stale Javadoc row description
in `CDTChiralCompletion.singletMinimalityCertificate` was corrected before commit.
