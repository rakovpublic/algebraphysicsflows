# Session 27 source and provenance audit (T789–T825)

> **Provenance correction (Session 28, 2026-12-09):** Session 27's input HEAD was `578afe81`. Its T789–T825 source, tests and reports are committed in `f0cd6c05014c6515a19b656138dad4d8dcaaf021` (parent `578afe81`, tree `95af018c`, placeholder author/committer `Your Name <you@example.com>`, unsigned). Statements below that call Session 27 an "uncommitted working-tree patch" are historical. Session 27's verification (1703 Maven / 361 Python, exit 0) is a local working-tree run; GitHub Actions for `f0cd6c0` are NOT verified (0 check-runs, 0 runs). No Session 27 patch should be re-applied. Current status: Session 28 (T826–T847) on input `f0cd6c0`, next task T848 — see `docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` and `docs/audit/NEXT_SESSION_CHECKPOINT_TASK_PLUS.md`.
> **Wording correction (Session 28, 2026-12-09):** the Bravais regression below uses 4 *deterministic* unimodular test matrices (identity, two explicit skews, a cyclic permutation), not "random" skews.


## Live branch

* `ccdr-derivation-audit` HEAD: `578afe81c340fad25239e8efc453500bdbb31beb`, message "upd", author `Your Name <you@example.com>` (placeholder identity), 2026-12-09T21:27:29+02:00, tree `11e0dcdf3edf2a0158ccc7ce449908eb33ddd53e`, parent `affd74188a42c7ca7c574fd5e528fdf97a10ad54`, unsigned.
* `578afe8` vs `affd741`: 54 files (34 added, 20 modified) = Session 26 (T778–T788) + the crystallography domain (`mathematics.crystallography`, 16 classes, 3 builders, 210 operations).
* The Session 26 verification (1683 tests) predates the crystallography domain. Session 27 therefore ran a fresh **baseline Maven on a pristine copy of 578afe8** (see `TASK789_PLUS_VERIFICATION_SUMMARY.json`).
* CI is not verified: no Actions run was inspected or claimed.
* Session 27 makes no commit. It does not push, rewrite or delete anything. Output = working-tree patch against `578afe8`.

## Provenance note

Session 26's input was `affd741`. Its patch, together with the separately developed crystallography domain, is committed in `578afe8` under a placeholder author identity. A dated note was added to `SESSION26_REPORT_Tasks778_PLUS.md` and to the checkpoint. No historical sentence was deleted.

## Count reconciliation

| state | operations | builders | coverage concepts |
|---|---|---|---|
| Session 26 before crystallography (affd741 + S26 patch) | 2226 | 83 | — |
| 578afe8 (S26 + crystallography) | 2436 | 86 | 2929 |
| Session 27 working tree | **2440** (+4) | 86 | **2933** (+4) |

`sync_native_catalog.py --check` and `coverage.py --check` exit 0 on both 578afe8 and the Session 27 tree.

## Crystallography domain audit (T817/T818)

| # | item | finding |
|---|---|---|
| 1 | `Lattice` Gram / reduction exactness | rational, exact; OK |
| 2 | `BravaisType.classify`, monoclinic | **defect**: any index ≠ 1 was reported as mS. Fixed: index ∈ {1, 2}, else IMPLEMENTATION_FAILURE |
| 3 | `BravaisType.classify`, orthorhombic | **defect**: index 3 or > 4 was silently labelled oS/oI. Fixed: index ∈ {1, 2, 4} |
| 4 | `BravaisType.classify`, cubic | **defect**: any index ≠ 1, 2 was reported as cF. Fixed: index ∈ {1, 2, 4}, and index 2 must be I-centred |
| 5 | rhombohedral/hexagonal/tetragonal branches | already guarded; OK |
| 6 | `MaterialTensor.isInvariantUnder` | **defect**: reported formal coordinate invariance for groups not preserving the frame metric, inconsistent with `symmetrize`/`invariantBasis` (which reject). Fixed: returns false (predicate stays total) |
| 7 | `MaterialTensor.transform` metric law W^-T G W^-1 | OK |
| 8 | `PointGroup` 32 classes / extension cohomology | matches existing exact test |
| 9 | `SpaceGroup` symmorphy, absences, Wyckoff | OK; nonsymmorphic data live in H²(P, Z³) (used in T819) |
| 10 | `Diffraction` structure factors | exact rational/cyclotomic; OK |
| 11 | `Phonons` certified spectra | interval-certified; OK |
| 12 | `VoronoiCell` / Brillouin zones | exact; OK |
| 13 | `Representation` selection rules / little groups | OK |
| 14 | `PeriodicField` finite Fourier laws | OK; translation-symmetric inputs only (T822 scope) |
| 15 | flow wiring / registry | no parallel registry; the 3 builders are registered through the existing catalog |

New test `Session27CrystallographyAuditTest`:
* all 14 Bravais types × 4 random unimodular skews, with expected multiplicities;
* in frame metric diag(1, 1, 4), `isInvariantUnder` is false for m-3m and true for 4/mmm;
* `symmetrize` and `invariantBasis` throw for m-3m.

## Architecture (Session 27 operations)

Four `unary(...)` registrations in `CCDRFinitePathAlgebra`, implemented in `FiniteAlgebraFieldAction` and catalogued (+4 TSV rows):

| operation | parameters | facades |
|---|---|---|
| `two-tier-dixon-real-structure-certificate` | [u] | TwoTierFlow |
| `dixon-hahn-completion-commutant-certificate` | [u, mode, window] | TwoTierFlow |
| `simplicial-euler-overlap-index-certificate` | [surface, seed, roughness, mass, wilson] | TwoTierFlow, DAOModuleFlow |
| `cdt-simplex-local-symmetry-certificate` | [kind, v, t2] | TwoTierFlow, DAOModuleFlow |

All facades go through `performAlgebraTransfer`. No new registry, dispatcher or flow. The Dixon computations use the native non-associative product.

## Development failures (Session 27)

* A first draft of the T789 product table recomputed all 128² products through the generic path (slow). It now uses C-bilinearity with an explicit re-check on rows c < 4. Results are unchanged.
* No Session 26 source defect was found beyond the crystallography items above.
