# Session 15 source audit (input `c094ed4`)

## Live source
- `git ls-remote` at session start: `ccdr-derivation-audit` → `c094ed498ddd9b2cc9def0eb90d1dd3c99cf2015`, parent `d4fa528c`. Fresh clone used for the baseline and all edits.
- `c094ed4`: author/committer `Your Name <you@example.com>`, unsigned. Authorship is **not verified**. No GitHub Actions runs or checks exist, and the branch is unprotected.
- The 34 entries of `evidence/task114/tested-source-manifest.json` hash-match `c094ed4`, so the committed source equals the Task114–118 tested source. Seven post-test evidence files are not in that manifest (they are outputs, not inputs).

## Counter reconciliation

| Source tree | Maven tests / suites | Python | ops / builders | concepts |
|---|---|---|---|---|
| d4fa528 + Task113 (Task108–113 session) | 1590 / 202 | 232 | 2151 / 83 | 2641 |
| `c094ed4` (Tasks114–118; re-measured this session) | 1596 / 203 | 239 | 2156 / 83 | 2646 |
| `c094ed4` + session-15 delta | see TASK119_PLUS_VERIFICATION_SUMMARY.json | | 2162 / 83 | 2652 |

The STATUS `final` block carried the first row and is corrected. STATUS references to `evidence/task113/final-*.txt` point to files that were never committed. The references are kept as history and marked missing.

## Architecture check (C4)
- Every new mathematical method lives in an existing owner:
  - `FiniteAlgebraFieldAction` (DA/O octonion product via `carrierProduct`/`carrierMultiplicationMatrix`; Two-Tier Dixon via `RationalDixonZ2` and `anticommutator`; CDT via `CDTGeometryInvariants`/`CDTSpectralOperator`);
  - `FiniteCausalSet`;
  - `FiniteCausalFermionSystem`.
- All arithmetic is exact `Rational`/`BigInteger`. The only `long` accumulation is of integer structure constants, guarded by `longValueExact`.
- Six operations are registered in `CCDRFinitePathAlgebra`:
  - `dixon-nine-frame-second-order-certificate`
  - `cdt-kahler-dirac-chirality-certificate`
  - `octonion-complex-structure-pencil`
  - `cst-random-order-euler-moments`
  - `cfs-hermitian-chirality-certificate`
  - `pachner-index-law`
- Typed facades:
  - `DAOModuleFlow`: Kähler–Dirac, CST moments, CFS chirality, Pachner, octonion pencil. The pencil is DA/O-only.
  - `TwoTierFlow`: nine-frame second order, Kähler–Dirac, CST moments, CFS chirality, Pachner. The nine-frame certificate is Two-Tier-only.
- Tests compare facade output with direct owner calls, so registered code is the tested code.
- The catalog TSV was regenerated from the live registry (`ConcreteAlgebrasExample --catalog`). `sync_native_catalog.py` and `coverage.py` were regenerated and pass `--check`.
- No new engine, registry, dispatcher or flow framework was added.

## Changed files
See `evidence/task119/tested-source-manifest.json` (sha256 of every changed or added file).
