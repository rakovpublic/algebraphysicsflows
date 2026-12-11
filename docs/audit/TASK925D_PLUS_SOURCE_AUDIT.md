# T925.D+ — source audit of commit `b6b8de2` (Session 39 increment) and Session 40 corrections

## Provenance (resolved live at session start and re-checked at the end)

| Field | Value |
|---|---|
| Branch | `ccdr-derivation-audit` (unprotected, required checks disabled) |
| HEAD | `b6b8de20e3e94efae9372503341a74a771e10243` (unchanged from the prompt) |
| Parent | `604cee1b5c088b5cf4e41eb3c9f84defa0c5cf0a` (= `f71d2e8` + Session 38 committed) |
| Tree | `dc651e6dad2cdd81b333e4e86e4c7032f0939dad` |
| Commit | 2026-12-11T21:06:06+02:00 (= 19:06:06Z), message `upd`, author/committer `Your Name <you@example.com>`, unsigned |
| Diff vs parent | 10 paths, +962/−1 |
| CI | 0 workflow runs, 0 check-runs, 0 statuses, combined `pending` (no statuses), no `.github/workflows/` → **CI_NOT_RUN** |
| `AGENTS.md` | present, empty (0 lines) |

The ten changed paths are exactly those listed in the Session 40 prompt (two `.context` files, registration,
two flows, three owners, one JUnit class, one Python control).

## `.context` files

* `.context/dirac_method.java` is the insertion snippet for `unorderedDoubleSwapDirac`; `.context/insert_dirac.py`
  edits imports and inserts it. Applying the script to the **parent** version of `FiniteDiracSpectralAction.java`
  in a scratch copy reproduces the committed file **byte-identically** → the pair is genuine provenance.
* On the current source (scratch copy only) the script exits 1 with "import anchor missing": it is not idempotent.
  It was **not** run on the repository. The files are left untouched as historical provenance.

## `s39Coords`

No call site anywhere in the tree; its body ended in `throw new IllegalStateException("unused")`. Removed (comment left
in place). `s39Pair` provides the actual coordinates.

## Exact-HEAD defects found

1. **Failing JUnit on HEAD.** `Task925DPlusSession39Test` fails 2/9 on `b6b8de2`:
   `iLinearCommutantInvolutionsAreCentral` (cell 1,0: expected 1, got 0) and
   `abelianDescentAndCasimirMinimizers` (cell 0,1: expected 1, got 0). Both are production-logic errors
   (§3.3, §6.3 of the prompt), fixed in code; the test assertions are retained with explanatory comments.
2. **Stale catalog.** The seven Session 39 registrations were not added to
   `groupimp/src/test/resources/mathematics/concrete-catalog.tsv`; `ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest`
   fails on HEAD and `continuation_native_probe.py --check` is stale (`snapshot.operations` 3424 vs fixture 3417).
   Regenerated with `ConcreteAlgebrasExample --catalog`, `sync_native_catalog.py`, `coverage.py`, and the probe fixture.
3. **Unordered double:** first order not in the solved system (only one witness checked) — rewritten (§2 of the results).
4. **Colour d-tensor:** a real trace of sym×skew, identically 0; claim "nonzero" false.
5. **Spin:** `S² = J` is not the covering relation.
6. **Whitney:** degree-0 output metric-independent; orderings give the same induced orientation on the shared face.
7. **GF3:** "symmetric 3-tensors" was `Sym²(R³)`.

## Operation-by-operation verdicts

| Operation | Owner | Registration / flow | Input → output | Verdict after audit |
|---|---|---|---|---|
| `native-noncentral-grading-certificate` | `FiniteAlgebraFieldAction` | unary Vec→Mat; `DAOModuleFlow.nativeNoncentralGradingCertificate` (`performAlgebraTransfer`) | `[eps,s]` → 4×8 | Flag logic corrected; theorem PROVEN_EXACT_FINITE on the literal carrier; row 3 added (tensor commutant, I-span, commutativity) |
| `unordered-double-swap-dirac` | `FiniteDiracSpectralAction` | unary; `DAOModuleFlow.unorderedDoubleSwapDirac` | `[n]`, n∈{1,2} → (3+dim)×max(8,8n⁴) | Rewritten: full complex-linear basis, all first-order rows, final dims 0/6, closed form, Sp(1) non-naturality |
| `gf3-invariant-tensor-certificate` | `FiniteAlgebraFieldAction` | unary; `DAOModuleFlow` | `[]` → 2×8 | Terminology fixed (rank two); stabiliser row added |
| `abelian-descent-casimir-certificate` | `FiniteAlgebraFieldAction` | unary; `DAOModuleFlow` | `[eps,s]` → 5×8 | Column 1 semantics corrected; exhaustive algebra audit, complex cubic trace (κ=10/3), minimiser masks |
| `spin-lift-plaquette-certificate` | `FiniteAlgebraFieldAction` | unary; `DAOModuleFlow` | `[]` → 1×8 | Output kept for compatibility; documented as SO(2) powers + CP² numbers, not a Spin lift |
| `dixon-native-ko6-candidate-certificate` | `FiniteAlgebraFieldAction` | unary; `TwoTierFlow` | `[s]` → 4×8 | Correct necessary conditions; documented as such |
| `whitney-two-simplex-vertex-mass` | `SimplicialCochain` | unary Mat→Mat; `DAOModuleFlow` (`performOneOperandOperation`) | 4×4 Gram → 6×6 | Correct arithmetic; scope/orientation documentation corrected |
| **new** `gf3-higher-rank-tensor-certificate` | `FiniteAlgebraFieldAction` | unary; `DAOModuleFlow` | `[]` → 6×8 | Sym^1..4 invariants for so(3), T, Td, Th, O, Oh |
| **new** `spin-covering-plaquette-certificate` | `FiniteAlgebraFieldAction` | unary; `DAOModuleFlow` | `[]` → 4×8 | Quaternion covering, lifts, plaquette signs |
| **new** `dixon-jq-ko6-audit-certificate` | `FiniteAlgebraFieldAction` | unary; `TwoTierFlow` | `[s]` → 6×8 | Antiunitarity, grading, order-zero failure (scoped NO_GO) |
| **new** `whitney-two-simplex-assembly` | `SimplicialCochain` | binary Mat×Vec→Mat; `DAOModuleFlow` (`performCustomMemberOperation`) | `[G1;G2]`, `[k,w1,w2]` → (F+1)×max(F,8) | Oriented assembly, distinct metrics, all degrees |

All eleven operations are exercised through their typed flows in `Task925DPlusSession40Test` (and the original seven
also in the corrected `Task925DPlusSession39Test`), including invalid inputs. Independent controls:
`tools/test_task925d_plus_session40_independent.py` (15 tests; no Java output read).
The Session 39 Python file `tools/test_task925d_plus_independent.py` (6 tests, not 7) is retained unchanged;
its hard-coded Casimir arrays are superseded by the recomputation in the new file.
