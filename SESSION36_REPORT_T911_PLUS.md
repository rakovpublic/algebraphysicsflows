# Session 36 report — T911–T918

**Standard Model: NOT_DERIVED. P1–P6: OPEN. Physical gates: 0/36.**

The full proofs are in `docs/audit/TASK911_PLUS_MATHEMATICAL_RESULTS.md` and the provenance in `docs/audit/TASK911_PLUS_SOURCE_AUDIT.md`. Machine-readable records are in `TASK911_PLUS_*.json`.

## A. Executive result

- **Starting HEAD:** `ba4b9b778b6b9a7660bc2fe94466804cd9213256`, unchanged on the remote at both checks.
- **Ending state:** the same HEAD plus additive uncommitted changes, with nothing committed or pushed.
- **Provenance correction.** Session 35 is committed in `ba4b9b7`. Its "uncommitted" wording is historical and left as written, and it was not reapplied. All 944 tested-source manifest hashes match the committed source.

### Main discoveries

1. **T911.** On the native data (V, g, or, n, μ_ε), there is **no selection** among candidates A–F. Only the separate-slot carrier `M = E ⊗ (E, sL_n)` carries commuting native chiral weak and colour actions, and it needs the extension **Axiom SS**. Under SS, N-naturality and an admissible (closed, anomaly-free) charge, M is the **unique** subcarrier, up to the ε/s/n torsor.
   - As a graded `su2 ⊕ su3` representation, M is exactly 2 × (one generation with ν_R).
   - The opposite half d̄ splits the right singlets 1 + 3, so M is not Pati–Salam.
2. **T913.** The anomaly-free locus on M is:
   - under GF1 (d̄ global): a **rational nodal cubic**, an infinite family with an explicit parametrisation;
   - under GF1+ (d̄ gauged): **exactly two rays**, B−L and `Y* = (21, −15, −6, −7, 5, 2)`, with global kernel Z₆ and charge ratios quantised by anomaly cancellation alone.

   SM hypercharge does **not** commute with d̄; this is proven by a multiplicity count, (3, 9) versus (6, 6). It therefore needs the unselected axis GF3, which ties back to T910.
3. **T912.** A discrete self-dual deformation complex works on any closed oriented combinatorial 4-manifold. It gives an exact rectangular index `−(χ + εσ)/2` and is invariant under refinement.
   - Checked on S⁴, CP²₉, S²×S² and both CP²#CP² gluings, in both orientations and both ε.
   - The index changes under orientation reversal while the f-vector stays the same. This is a **no-go for orientation-blind discretisations**.
   - The continuum limit holds only under assumptions (Dodziuk / Dodziuk–Patodi). The twisted carrier is OPEN, with the required extra inputs classified.
4. **T914 (P4).** The fold idempotent `(1 + s·i_C n)/2` on the actual Dixon product is module-level only, since e is non-nuclear.
   - Chirality swaps p and p̄.
   - `Θ = conj ∘ α` is a native real structure that preserves p.
   - Colour ∩ Comm(α) is so(3).
5. **T915/T916 (P2/P5, P3/P6).** A reflection fixing n gives an algebra isomorphism `E_ε → E_{−ε}`. So the carrier and anomaly analysis survive orientation loss, but the discrete index does not. The CFS mirror equals J and leaves the anomaly loci invariant. It does not select a KO dimension: KO-0 and KO-6 are both native.
6. **T917 (crystallography).** Improper point-group elements act exactly as the orientation torsor and send σ to −σ. No particle inference is made.

### Remaining critical problems

- The selection of SS and GF3 is not derived.
- The KO choice and the first-order condition (`D_F` not built) are open.
- The discrete twisted carrier and a native inner product are not constructed.
- BV descent is open.

## B–D. T911, T912, T913

See the mathematical results file, sections T911.0–T911.5, T912.1–T912.4 and T913.1–T913.5. It contains the full candidate matrix, the block tables, the explicit triangulation data and the anomaly polynomials.

## E. Six paths

| Path | Session 36 result | Status | Next |
|---|---|---|---|
| P1 CDT–DA/O | T911 (SS carrier, uniqueness), T913 (GF1 curve, GF1+ two rays, SM-Y obstruction), T912 (discrete index) | OPEN | T919 `D_F`/first order; T920 GF3 axis; T921 twisted complex |
| P2 CST–DA/O | T915: carrier and anomalies transfer through orientation loss; the index does not (T912.3) | OPEN | oriented decoration for the index (T906 kept) |
| P3 CFS–DA/O | T916: mirror = J, loci invariant, no KO selection | OPEN | retained-module selection (PARTIAL) |
| P4 CDT–Two-Tier | T914: fold idempotent, Θ, so(3) obstruction on the actual product | OPEN | T924 Θ-real modules |
| P5 CST–Two-Tier | DA/O torsor proven; Dixon-side reflection not computed | OPEN | Dixon reflection map |
| P6 CFS–Two-Tier | Θ is the mirror analogue and preserves p | OPEN | module equivalence under Θ |

## F. Swaps

All 22 directed records (6 foundation, 16 construction) are preserved in `TASK911_PLUS_SWAP_MATRIX.json`. No verdict changed. Each record gains notes on carrier transport, real structure, anomaly locus and discrete index:

- The carrier is preserved up to the T915 torsor, conditional on retaining (V, g, n).
- The index is lost wherever orientation is forgotten.
- The oscillating-crystallisation swap remains excluded.

## G. Advanced infrastructure

The following were applied to concrete gaps:

- `FiniteSimplicialComplex` (Euler cross-check);
- the existing derivation and stabilizer machinery (su3_n);
- commutant solvers (T911.2, T914);
- exact null spaces and inverses (Casimirs, anomaly loci);
- new exact helpers for the rational-root theorem and Sylvester inertia.

K-theory/KK, BRST/BV/CE, Hopf/fusion and super/vertex builders were inspected but not used; the reasons are given in `TASK911_PLUS_ADVANCED_MATHEMATICS_INTEGRATION.json`.

## H. Crystallography

See T917. It is a scoped bridge only.

## I. Source changes

- Five registered operations in the existing owner, `FiniteAlgebraFieldAction`, exposed through `CCDRFinitePathAlgebra` and the typed `DAOModuleFlow` (4) and `TwoTierFlow` (1).
- The catalog TSV, coverage files and probe were regenerated by the repository tools. The operation count went from 3404 to 3409; there are 134 builders and 3950 concepts.
- Tests: 8 JUnit tests in `Task911PlusSession36Test` and 13 independent Python tests in `test_task911_plus_independent.py`, with controls in `session36_controls.py`.

## J. Verification

- Toolchain: openjdk version "17.0.21.1" 2026-11-17 at /tmp/ccdr-java-toolchain/jdk (Temurin 17.0.21.1); Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b); Python 3.14.4.
- Untouched baseline at HEAD, run on a copy: `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` gave exit 0, 1922 tests in 263 suites, with 0 failures, 0 errors and 0 skipped, in 3761 s.
- Final run on the Session 36 tree: `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` gave exit 0, 1930 tests in 264 suites, with 0 failures, 0 errors and 0 skipped, in 2707 s.
- Python: `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'` gave exit 0, 431 tests, OK=True, in 1329 s.
- Focused run: `Task911PlusSession36Test` + `Task903PlusSession35Test` gave 14 tests, exit 0.
- Consistency checks: `python3 tools/sync_native_catalog.py --check` exit 0, `python3 tools/coverage.py --check` exit 0, `python3 tools/continuation_native_probe.py --check` exit 0, `git diff --check` exit 0.
- Code hash over `groupimp/src`, `pom.xml`, `tools` and coverage: before `5722a712fc467ad4…`, after `5722a712fc467ad4…`, equal: True.

Local tests are not CI. The input tip has 0 Actions runs, 0 check-runs and 0 statuses ("pending"); see `TASK911_PLUS_CI_EVIDENCE.json`.

## K. Next frontier (Session 37)

| Task | Content | Depends on |
|---|---|---|
| T919 | finite `D_F` on M; first-order condition for KO-0 versus KO-6 | T911.4 |
| T920 | native selection of GF3 (an axis in Λ²_ε) from CDT foliation or refinement data, or a no-go | T913.4, T910 |
| T921 | discrete twisted carrier: SO(4) edge connection, twisted coboundaries, index | T912.4 |
| T922 | native Whitney/CDT inner product and spectral convergence | T912.4 |
| T923 | BV/CE anomaly descent on M from native inputs | T913.3 |
| T924 | Dixon Θ-real modules and a Two-Tier analogue of M | T914 |
