# Tasks114–118 source audit and reconciliation

## Live input
- `git ls-remote` (2026-12-08 13:0x UTC): `ccdr-derivation-audit` = `d4fa528c1b65fd9d64ba6c039a52ab5bfc40c2d4` (matches mandate). Parent `a4642d09`.
- `d4fa528` adds, relative to `a4642d09`, the Tasks108–112 sources/tests/tools/evidence and regenerated catalog/coverage reports. It does **not** contain Task113.

## Reconciliation of Tasks108–112 (commit) vs session-13 deliverable
Session-13 patch `CCDR_TASK108_113_SOURCE.patch.txt` was applied to a clean `a4642d09` and compared file-by-file with `d4fa528`:
- byte-identical: `Task108P1OctonionTransportExactTest`, `Task108SixFoundationObstructionsExactTest`, `Task109To112DixonExactTest`, `Task111NativeExtendedCliffordExactTest`, `FiniteAlgebraConnection`, `FiniteCausalFermionSystem` (Task108 part), `tools/sync_native_catalog.py`, `tools/task108_moment_search.py`, `tools/test_task103_independent.py`, `tools/test_task108_independent.py`, `evidence/task108/self-adjoint-counterexample-search.json`.
- differing only by Task113 additions (purely additive, no deleted lines in `groupimp/src/main`): `CCDRFinitePathAlgebra` (+22), `DAOModuleFlow` (+4), `TwoTierFlow` (+4), `FiniteAlgebraFieldAction` (+177), `FiniteCausalSet` (+41), `FiniteCausalTriangulation` (+64), catalog/coverage, README and ledgers.
- Task113 was re-applied as that additive delta (`git apply`, clean) — its tests were re-run in the final full verification (not reported from the old run).
- The stale README/ledger state noted in the mandate (Task103-era labels at `d4fa528`) is superseded by the Task113 and Task114+ entries.

## Mathematical status of Tasks108–112 (reconciled; detail in TASK108_PLUS_MATHEMATICAL_RESULTS.md)
| Item | General theorem | Finite example / input-dependent |
|---|---|---|
| 108 holonomy 7→3→1→0 | fixed spaces of a product-compatible transport group are subalgebra-invariant (general) | specific dimensions depend on the selected transports (finite) |
| 108 one-dimensional parallel space | unoriented axis: ±u both parallel (general) | — |
| 108 graph-spin lift | 2^β lift-sign sectors; not a spacetime spin structure (general) | — |
| 108 CFS Hessian information loss | conjugate supports share all scalar jets — now subsumed by Theorem 118.1 (general n) | 81/625±144i/625 witness (finite) |
| 109 Q≥4/9 | rank ≤ 9 only (Cauchy–Schwarz) | boosted Clifford family is an upper-bound witness family, not a global minimiser; unrestricted problem OPEN |
| 110 selector | — | H=1792I+128P_e4 on Dixon, 72I on O: rejected selector (exact) |
| 111 Cl(10)/Cl(11) | no extension of the old nine (general odd-volume argument) | different frames and centralisers (finite exact) |
| 112 Z6 kernel | for the SUPPLIED (V9,R_e4) only; vector-like spectrum; not the chiral SM | — |

## New source (Tasks114–118), all in existing owners
| File | Change | Registered operation / facade |
|---|---|---|
| `mathematics/topology/FiniteAlgebraFieldAction.java` | `octonionTwistedChiralIndexCertificate`, `cdtOnSiteIndexLaw` + private helpers (Cayley transform, twisted block operator, sector kernels) | `CCDRFinitePath.octonion-cdt-twisted-chiral-index-certificate`, `CCDRFinitePath.cdt-on-site-index-law`; `DAOModuleFlow`, `TwoTierFlow.cdtOnSiteIndexLaw` |
| `mathematics/topology/FiniteCausalSet.java` | `twoDimensionalOrder(int[])`, `orderComplexChainCounts()` | `CCDRFinitePath.cst-two-dimensional-order-betti`, `CCDRFinitePath.cst-order-complex-chain-counts` |
| `mathematics/numbers/FiniteCausalFermionSystem.java` | `hermitianComplexConjugate`, `hermitianMirrorCertificate` | `CCDRFinitePath.cfs-hermitian-mirror-certificate`; `DAOModuleFlow`/`TwoTierFlow.hermitianMirrorCertificate` |
| `algebra/concrete/CCDRFinitePathAlgebra.java` | 5 `unary` registrations + input parsing helpers | — |
| tests | `Task114To118IndexMirrorExactTest` (6 tests) | — |
| tools | `test_task114_independent.py` (7 tests), `task117_sprinkling_euler_stats.py` (numerical evidence) | — |
| catalog | `concrete-catalog.tsv` regenerated from the live registry via `ConcreteAlgebrasExample.catalogManifest`; `sync_native_catalog.py`, `coverage.py` regenerated | — |

## Audit checks on changed code
- No SM representation, charge or generation number is hard-coded in production code. The SM virtual index appears only in the independent Python control (as the target being tested against).
- Exact rational arithmetic throughout Java; the Cayley transform is exact (`RationalMatrix.inverse`). numpy appears only in independent controls (random transports, float ranks with tol 1e-9) and is labelled.
- Transport choices in the Task114 certificate are documented as SELECTED INPUT DATA; method names say "certificate", not "connection" or "derivation".
- `hermitianMirrorCertificate` rejects the legacy real-operator constructor path (requires the rational-Hermitian C² support).
- The face-transport rule in `twistedEvenToOdd` is an arbitrary but fixed choice; Theorem 114.1 is independent of it.
- Historical controls preserved: no change to existing operations; the 32-vs-128 spectral limit, prior gauge/Casimir mistakes and falsified embeddings are untouched (no code path altered).
