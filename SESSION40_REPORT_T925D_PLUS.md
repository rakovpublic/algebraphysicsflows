# Session 40 report — audit of committed Session 39 T925.D+ (`b6b8de2`) and continuation

**SM NOT_DERIVED. P1–P6 OPEN. Physical gates 0/36.** No Standard-Model charge, hypercharge, generation count,
mass, coupling or physical gate is claimed. DA/O and Two-Tier are kept separate; CFS means causal fermion systems.

## A. Provenance

* Branch `ccdr-derivation-audit`, HEAD `b6b8de20e3e94efae9372503341a74a771e10243` (unchanged at start and at
  2026-12-11T20:54:10Z), tree `dc651e6d…`, parent `604cee1b…` (= `f71d2e8` + Session 38 committed).
  Commit 2026-12-11T19:06:06Z, message `upd`, placeholder author/committer, unsigned; 10 paths, +962/−1.
* Session 38 executed on `f71d2e8` and is **committed** in `604cee1`. The Session 39 source increment is
  **committed** in `b6b8de2` with no report, records or verification; it was audited as such. Neither is reapplied.
* `.context/insert_dirac.py` reproduces the committed `FiniteDiracSpectralAction.java` byte-identically from the
  parent (scratch copy); it is non-idempotent on the current file (exit 1). It was not run on the repository.
* `AGENTS.md` is present and empty. CI: **CI_NOT_RUN** (0 runs, 0 check-runs, 0 statuses; no workflow directory;
  branch unprotected) — `TASK925D_PLUS_CI_EVIDENCE.json`.
* Toolchain: Temurin 17.0.21.1+2, Maven 3.9.11, Python 3.14.4, numpy 2.5.5, sympy 1.14, Linux 6.12 x86-64.

## B. Exact-HEAD audit (details: `docs/audit/TASK925D_PLUS_SOURCE_AUDIT.md`)

Defects in `b6b8de2`:
1. `Task925DPlusSession39Test` **fails 2/9** on the exact HEAD (central-only flag; colour d-tensor flag).
2. The catalog TSV lacks the seven Session 39 operations → `ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest`
   **fails**; the probe fixture is stale.
3. Unordered double: first order was never part of the solved system.
4. "Colour d-tensor nonzero" is false: a real trace of symmetric × skew vanishes identically.
5. "Spin lift" `S² = J` is not the covering relation; GF3 "symmetric 3-tensors" are `Sym²(R³)`;
   Whitney orderings induce the same orientation on the shared face; degree-0 mass is metric-independent.
6. Unused `s39Coords` (removed).

## C. Mathematics (proofs: `docs/audit/TASK925D_PLUS_MATHEMATICAL_RESULTS.md`)

| Task | Result | Status |
|---|---|---|
| T925.D literal carrier | I-linear commutant `B1'⊗(B2'∩L_n')`, dim 12, commutative; self-adjoint part = six central projectors; 64 central involutions only; every odd KO-6 first-order D vanishes. Real-linear reflection ρ is neither C-linear nor antilinear. | NO_GO_SCOPED |
| T925.D abstract | Multiplicity-free carriers and commutant-natural gradings force central Γ ⇒ D = 0; minimal escape: multiplicity ≥ 2 **and** a symmetry-breaking splitting | PROVEN (abstract) |
| T925.D unordered double | Full simultaneous system (all first-order rows): FINAL 0 (n=1), 6 (n=2) = `{[[ad H, ad K],[−ad K,−ad H]]}`; FO space = blockwise `L_A+R_B` (56); swap grading is a non-natural point of an Sp(1) orbit | PROVEN_EXACT_FINITE (supplied carrier/grading) |
| T926 | `Sym^k(R³)` invariants k ≤ 4 for so(3),T,Td,Th,O,Oh; irreducibility ⇒ no invariant tensor of any rank selects an axis; supplied `diag(1,2,3)`, `diag(1,1,2)` stabilisers | NO_GO_SCOPED |
| T927 | Formal bounded Abelian algebra exhaustively audited (32 monomials); real cubic trace ≡ 0; complex cubic trace κ = 10/3 on colour slot; Casimir minimiser tie `R⊗s / L⊗s` | PARTIAL (H^{1,4}(s|d) OPEN) |
| T928 | `J_q = ΘL_q` antiunitary, KO-6 sign with grading `L_iR_r`, but order zero fails on 8 064/16 384 pairs | NO_GO_SCOPED (left regular module) |
| T929 | Oriented two-simplex Whitney assembly, distinct metrics, volume weights, SPD for k = 0..4 | PROVEN_EXACT_FINITE (comparison model) |
| T930/T931 | Quaternion Spin covering; plaquette sign depends on lift choices; CP² sector exchange preserved | PROVEN_EXACT_FINITE (supplied transports) |

## D. Implementation

Corrected owners: `FiniteAlgebraFieldAction` (grading, GF3, Abelian/Casimir, spin, Dixon), `FiniteDiracSpectralAction`
(unordered double), `SimplicialCochain` (Whitney). New operations registered in `CCDRFinitePathAlgebra` and exposed through
typed flows: `gf3-higher-rank-tensor-certificate`, `spin-covering-plaquette-certificate` (DAOModuleFlow),
`dixon-jq-ko6-audit-certificate` (TwoTierFlow), `whitney-two-simplex-assembly` (DAOModuleFlow, binary Mat×Vec).
Tests: `Task925DPlusSession39Test` (assertions retained, comments added), new `Task925DPlusSession40Test` (9 tests);
new independent control `tools/test_task925d_plus_session40_independent.py` (15 tests, no Java output read).
Catalog TSV, `mathematics-coverage.json`, coverage docs and the continuation probe fixture regenerated with the
official commands.

## E. Verification (`TASK925D_PLUS_VERIFICATION_SUMMARY.json`)

| Scope | Maven | Python | catalog / coverage / probe / diff |
|---|---|---|---|
| Exact HEAD `b6b8de2` (clean clone) | offline clean verify 1953 tests/267 suites, 3 FAILURES (ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest; Task925DPlusSession39Test.iLinearCommutantInvolutionsAreCentral, .abelianDescentAndCasimirMinimizers), 0 errors/skips, exit 1 (BUILD FAILURE) | 448 OK, exit 0 | sync 0 (3417 ops), coverage 0 (3958), probe --check 1 (stale: runtime 3424 vs fixture 3417), git diff --check 0 |
| Final working sources (clean clone + patch) | offline clean verify 1962 tests/268 suites, 0 failures/errors/skips, exit 0 (BUILD SUCCESS) | 463 OK, exit 0 | sync 0 (3428 ops/134 builders), coverage 0 (3969), probe 0 (63 outputs), git diff --check 0 |

Source manifests: baseline 957 files, aggregate da4f4fcf5b667ee0c804d1f18688a35b56892c72171f9e2d5f17c9490873af0e, 957/957 raw blobs match the b6b8de2 tree; final 959 files, aggregate d3613e53a01db726c8c4728c2e9112da78d525578623239fae2f59f7dfdf9b2d (working copy = verified clean-clone copy) (`TASK925D_PLUS_SOURCE_MANIFEST.json`).
GitHub CI: NOT_RUN.

## F. Six paths and transfer matrix

All six paths OPEN with 0 gate passes (`TASK925D_PLUS_SIX_PATH_MATRIX.json`, `TASK925D_PLUS_SIX_BY_LAYER_MATRIX.json`).
All 22 directed edges re-assessed individually (`TASK925D_PLUS_SWAP_MATRIX.json`): no new map, inverse or commuting square;
no DA/O index transferred to Dixon.

## G. Next

**T935** — native multiplicity space with a distinguished splitting, or a no-go for the declared native data
(entry: `FiniteAlgebraFieldAction.s36Carrier`, `nativeNoncentralGradingCertificate`; tests `Task925DPlusSession40Test`,
`tools/test_task925d_plus_session40_independent.py`). Then T936–T940 (`TASK925D_PLUS_TASK_RECORDS.json`).
Session 40 changes are uncommitted; no commit, push, merge, rebase or reset was performed.
