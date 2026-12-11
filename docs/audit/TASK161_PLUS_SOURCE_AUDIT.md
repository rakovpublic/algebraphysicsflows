# Tasks 161–163 — Repository reconciliation and source audit (Session 17)

## Task 161 — Baseline

| item | value |
|---|---|
| live HEAD (branch `ccdr-derivation-audit`) | `f78de6d58624809145233a05e132f5e6800234b2` |
| tree | `84c2c4832a859ea9e1e4d00f1372d57933576251` |
| parent | `214ab77ad0b258c863b531d8815cc367ebe1bd52` (tree `370804375f4d480faab948b7fc76115371ba4e6f`), grand-parent `c094ed4` |
| timestamp | 2026-12-08 18:26:39 +0200 |
| author / committer | `Your Name <you@example.com>` / same; unsigned; message `upd` |
| diff 214ab77 → f78de6d | 11 files, +1209 / −3 |
| branch protection / required checks | none observed via the public API; **no GitHub Actions run or status check observed** — no remote CI is claimed |

Changed files in f78de6d: `SESSION16_REPORT_Tasks123-160.md`, `CCDRFinitePathAlgebra.java`, `DAOModuleFlow.java`, `TwoTierFlow.java`,
`FiniteCausalFermionSystem.java`, `FiniteAlgebraFieldAction.java`, `FiniteCausalSet.java`, `tools/test_task103_independent.py`,
`tools/test_task114_independent.py`, `tools/test_task119_plus_independent.py`, `tools/test_task123_plus_independent.py`.

**Discrepancy resolution.**
- All 10 committed source/test files are byte-identical to the Session 16 working tree that was tested. The committed tree = tested tree + report.
- The Session 16 report describes the **pre-commit snapshot** ("no commit was made" was true when written; the user committed afterwards).
  Its source manifest refers to the working tree on top of `214ab77`, which is now `f78de6d` minus the report.
- No uncommitted Session 16 change is missing from the public branch.

## Task 162 — Verification gaps

- The Session 16 full `mvn clean verify` **never completed** (the log ends mid-run; the process was killed by a sandbox outage). The Session 16
  Python discover completed (257 tests OK, 303 s).
- **New defect found:** the committed `f78de6d` **fails** `ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest`, because the native
  manifest `concrete-catalog.tsv` was never regenerated after the 9 new registrations
  (`tools/session17_evidence/outputs/f78de6d_ConcreteAlgebrasTest.txt`). f78de6d is therefore not a green tree.
- Fixed in Session 17: manifest regenerated with `ConcreteAlgebrasExample --catalog` (+14 rows: 9 S16 + 5 S17); `sync_native_catalog.py` and
  `coverage.py` rerun; both `--check` pass (2176 ops / 83 builders; 2666 concepts / 112 domains / 9 extensions).
- Full verification on the final source tree: see `TASK161_PLUS_VERIFICATION_SUMMARY.json`.

## Task 163 — Operation registry audit

Session 16 registered **9** operations (the report said 10 but listed nine). Manifest diff confirms 9.

| op (S16) | registration | input → output | DAO facade | Two-Tier facade | computes (not precomputed) | public-op test (S17) |
|---|---|---|---|---|---|---|
| cdt-doubled-hodge-kahler-dirac-certificate | yes | Vec(Q) → Mat(Q) | yes | yes | yes | Task123To160CampaignExactTest |
| cdt-gauged-overlap-index-certificate | yes | Vec(Q) → Mat(Q) | yes | yes | yes | yes |
| cdt-foliated-move-index-law | yes | Vec(Q) → Mat(Q) | yes | yes | **hard-coded move tables** (d=2,3); now independently reproduced by the generated S17 op | yes |
| cdt-typed-fibre-index | yes | Vec(Q) → Mat(Q) | yes | yes | yes | yes |
| cdt-range-chirality-certificate | yes | Vec(Q) → Mat(Q) | yes | yes | yes | yes (r=1) |
| cdt-gauged-wilson-trace-certificate | yes | Vec(Q) → Mat(Q) | yes | yes | yes | yes |
| octonion-colour-centraliser-certificate | yes | Vec(Q) → Mat(Q) | yes | no (DA/O only, correct) | yes | yes |
| cst-pauli-jordan-pfaffian-distribution | yes | Vec(Q) → Mat(Q) | yes | yes | exhaustive enumeration | yes |
| cfs-hermitian-mirror-energy-gap | yes | FiniteCFSMeasure → Mat(Q) | yes | yes | yes; **documentation sign error** (Q ≥ 0 should be Q ≤ 0, T183) — Javadoc fixed in Session 18 (T218) | yes |

Session 17 additions (existing owners only; no new engine/registry/dispatcher):
`cdt-foliated-move-law-general`, `simplicial-wilson-trace-certificate`, `cdt-doubled-grading-trace-certificate`,
`octonion-colour-commutant-module-certificate` (DA/O facade only), `octonion-left-multiplication-trace-law`. Owner:
`FiniteAlgebraFieldAction` (+183 lines); registration: `CCDRFinitePathAlgebra` (+19); facades: `DAOModuleFlow` (+20), `TwoTierFlow` (+16).

Exactness audit: all new ops use `Rational`/`RationalMatrix`; Wilson links are exact Pythagorean unit phases. Remaining float rank:
`tools/task113_second_order_evidence.py` (`derivation_orbit_tangent_rank`) operates on float numerical solutions and is labelled
"NUMERICAL float64 EVIDENCE" in its output — kept as P1, documented, not used as proof. `tools/test_task103_independent.py` still uses a float
`matrix_rank` for the colour kernel (P1, labelled in S16).
Independent controls: Wilson identity with Cayley-transform U(2) links on independently built complexes; foliated moves from an explicit
vertex-set generator; octonions with a different Fano convention; Pauli–Jordan via Bareiss determinants; automorphisms by brute force.

## Source manifest (final tree; sha256)

See `TASK161_PLUS_CHANGED_FILES.txt` (includes hashes and the statement tested-tree = final-tree for all source/test/generated files).
