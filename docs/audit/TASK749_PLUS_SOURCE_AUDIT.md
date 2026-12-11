# Session 25 source audit and reconciliation (Tasks 749+)

## Live branch reconciliation
* Live `ccdr-derivation-audit` HEAD: `744a75986595b2916ede70ba5a977ee45e681108`, message "upd", author/committer `dmytro <dmytro.rakovskyi@reality.co>`, 2026-12-09 14:01:03 +0200, tree `a95ced9ec34973cbe037cdf5eaf22db13d111480`, parent `89206364049bc3dc822efe4810c5fca99a9ef735`; 27 files changed (+3598/−147). Clean working tree at clone.

**Provenance update (Session 26, 2026-12-09):** Session 25's input HEAD was `744a759`. Its changes are now committed in `affd74188a42c7ca7c574fd5e528fdf97a10ad54` (parent `744a759`, tree `73acacd`; applying the delivered Session 25 patch to `744a759` reproduces that tree exactly). `affd741` is the HEAD at the start of Session 26. The Session 25 verification reported here was run on its working tree, whose source is identical to the committed tree; it was not rerun on the commit object by Session 25. No GitHub Actions run exists for `affd741` (commit status: pending, 0 statuses), so CI is not verified. Historical text below is unchanged.

* **Session 24 is committed verbatim.** `git diff 8920636 744a759` has the same SHA-256 (`4613f0fa…fb2ab`) as the delivered `SESSION24_delta_against_89206364.patch.txt`, and applying that patch to 8920636 reproduces tree `a95ced9e` exactly. Session 24 was not reapplied.
* **Provenance correction for Session 24 documents.** Session 24's input commit was `8920636`; its working-tree patch is now the commit `744a759`. Because the trees are byte-identical, the Session 24 working-tree results (1671 Maven tests in 213 suites, 340 Python tests) were obtained on source content identical to `744a759`. They were *not* a CI run and were not rerun on the commit object itself by Session 24. Session 25 independently reran the full Maven suite on a pristine `744a759` worktree (see `TASK749_PLUS_VERIFICATION_SUMMARY.json`, `baseline_pristine_744a759`). Historical files keep their original wording; this note and the Session 25 status/checkpoint are authoritative for current provenance. Earlier commits `8920636` and `f15b95c` carry the placeholder identity `Your Name <you@example.com>`; `744a759` does not.
* **46 truncated-name duplicates.** Every one of the 46 files listed in the Session 24 manifest appendix was checked: each has exactly one full-name sibling in the same directory whose name it prefixes, and `cmp` reports byte identity for all 46 (0 mismatches). All 46 were added in `8920636`; none ends in `.java`, so none is compiled. Cleanup is justified but kept **separate**: `cleanup_46_truncated_duplicates.patch` (46 deletions, 4398 lines, SHA-256 `2ae8dd2c…a42d`) applies cleanly to `744a759` and to the Session 25 working tree. It is not part of the Session 25 patch and was not applied.

## Toolchain
OpenJDK 17.0.21.1 and Apache Maven 3.9.11 under `/tmp/ccdr-java-toolchain` (not on the default PATH; `JAVA_HOME` and PATH set explicitly). Maven was used for all compilation and tests (no manual javac).

## Architecture compliance (new operations)
| Operation | Owner method | Dispatch | Flows | Tasks |
|---|---|---|---|---|
| `cdt-foliation-compact-real-form-certificate` | `cdtFoliationCompactRealFormCertificate` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow | T749 |
| `majorana-first-order-subalgebra-certificate` | `majoranaFirstOrderSubalgebraCertificate` | Mat(Q)→Mat(Q) **one-operand** | DAOModuleFlow | T750 |
| `connes-order-zero-representation-classification` | `connesOrderZeroRepresentationClassification` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow | T755 |
| `native-hypercharge-unimodularity-certificate` | `nativeHyperchargeUnimodularityCertificate` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow | T756–T757 |
| `octonion-unit-selector-orbit-certificate` | `octonionUnitSelectorOrbitCertificate` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow, TwoTierFlow | T751 |
| `cdt-layered-sphere-circle-euler-index` | `cdtLayeredSphereCircleEulerIndex` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow, TwoTierFlow | T752–T753 |

* No new class, registry, dispatcher, builder or engine. Reused: `cdtSimplexVertexGram`, `s24Creation`, `s24Volume`, `s24Inertia`, `s24Det`, `s24EnvelopeDimension`, `s24RealCommutant`, `s24PatiSalamGenerators`, `s24UnitaryBasis`, `octonionDerivations`, Gaussian-rational helpers, `rankOf`, `RationalOctonion`, `RationalDixonZ2` (actual nonassociative product, used for `U u = α(u) U`), `FiniteSimplicialComplex` (faces, f-vector, Euler characteristic, integral boundary matrices, F2 Betti).
* DA/O-only operations are not exposed in `TwoTierFlow`. The two shared operations are algebra-independent geometry (T752/T753) or the shared octonion unit with the Two-Tier α (T751).
* The existing exact overlap index machinery (`exactHermitianInertia`, `hermitianOverlapIndex`, Ind = −Q certificates) was **not duplicated**.
* A first implementation of the Betti computation used `integralHomologyGroups()` and exceeded the Smith-form work budget ("Integer linear computation exceeds 5000000 work units"). Fixed by rational ranks of the integral boundary matrices plus an F2 cross-check; retained in the verification record.
* Catalog: six rows in `concrete-catalog.tsv`; scoped CONDITIONS and test mapping in `tools/sync_native_catalog.py`; regenerated with the existing generators (2222 operations, 83 builders; coverage 2712 concepts).

## Tests
`Task749PlusSession25Test` (7 tests) calls only typed-flow facades; it checks all 20 Lorentzian vertex types (T749), a Euclidean control, every T750 family including the rank-two Lie-stabiliser tie, both T755 algebra types, both real forms in T756/T757, four units in T751 (both flows), k = 3,4,5 in T752 (both flows). Negative tests: wrong vector length, zero/asymmetric Majorana matrices, invalid mode, non-unit octonion, k = 2. Expected values were computed independently by `tools/session25_controls.py` (Fractions, own exterior basis order, own Clifford construction, own simplicial boundary ranks, and — for T756 — a hand-written parametrisation of the centre rather than a computed centre); they agree. The controls are not circular with the Java formulas except where the definition itself is shared (e.g. the definition of K_M).

## Audit of Session 24 (T733–T745) source
* **T733 Gram/Clifford:** independently rebuilt (`session25_controls.clifford`, different basis order): Clifford relations, inertia (3,1) for all 20 vertex types, B_G signature (8,8). The "classes factoring through O" count in `cdtOctonionVertexFibreCertificate` is computed from the T719 descriptor rows it supplies itself (equal right multiplicities across left sectors) — a proxy. The T755 classification gives an independent route to the uniqueness of the natural split (support/unitality argument). No defect found; documented as a proxy.
* **T736:** the complex-bilinear convention `Xᵀβ + βX = 0` is correct for symmetric bilinear forms; abstract/effective dimensions 15/14 reproduced independently. **Scope defect (documentation, not code):** the code accepts only rank-one `φφᵀ`, and H6′ as stated presupposed rank one; rank-two forms tie on the Lie-stabiliser criterion (T750). The new first-order operation accepts arbitrary symmetric M.
* **T740:** the quaternionic NO-GO was scoped to structures commuting with all of `Cl_R^0`; T749.3 exhibits a native j commuting with rotations and L_u-boosts. Refinement recorded, statement not false at its scope.
* **T745:** conjugate colour was evidenced by a cubic-trace sample in Session 24; Session 25 proves it from the Dixon product relation `U u = α(u) U` (checked on the actual `RationalDixonZ2`), and T759 gives the general Leibniz-defect formula. Five failing generators = 8 − dim(su3_u ∩ so(4)_α) = 8 − 3, consistent.
* **Status labels:** no false PASS found; gates remain 0/36.
