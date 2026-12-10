# Session 30 — source audit (T861–T875)

Input `b7f906fc74cc8f5aee36ec754df45a9be3bbfe6f` (= fa9ab29 + Session 29, committed verbatim; checked byte-identical against the Session 29 working tree apart from `__pycache__`; 30 files, +2913/−658). Output: uncommitted patch against b7f906f.

## Provenance correction (additive)
- **Session 29 input and output.** Session 29's input was `fa9ab29deb56befdaa261e142964fb0a15df3f40`. Its output was committed as `b7f906fc74cc8f5aee36ec754df45a9be3bbfe6f` (parent fa9ab29, tree 068633f3). The commit uses the placeholder author/committer `Your Name <you@example.com>`, is unsigned and has the message `upd`.
- **Historical wording.** Statements in the Session 29 report that call its output "an uncommitted patch against fa9ab29" are historical.
- **Verification provenance.** The Session 29 verification (1714 Maven / 223 suites / 381 Python) was a local working-tree run, not a GitHub Actions run.
- **No reapplication.** Session 30 did not reapply Session 29.
- **CI.** GitHub Actions for b7f906f, checked directly through the API: 0 workflow runs, 0 check-runs, combined status `pending` with 0 statuses, and no `.github/workflows` directory. **CI has never run on this branch.**

## Architecture compliance
Concrete algebra → registered operation → shared MathTool → typed flow:
- **Operations.** The two new operations are static methods in the existing owner `mathematics.topology.FiniteAlgebraFieldAction`, using `s30*` private helpers.
- **Registration.** They are registered in the existing `algebra.concrete.CCDRFinitePathAlgebra` with `unary(... finiteVectors → rectangularMatrices ...)`. This is the established one-operand Vec(Q) → Mat(Q) dispatch; no custom-result dispatch was added.
- **Typed flows.** `DAOModuleFlow.solderedOctonionStructureCertificate` serves the DA/O operation and `TwoTierFlow.dixonGradedLiftClassificationCertificate` serves the Two-Tier one. DA/O and Two-Tier stay separate.
- **Nothing parallel.** There is no new registry, engine, dispatcher or flow framework, and no duplicate arithmetic.
- **Reused components.** The operations reuse `RationalMatrix`, `Rational`, `RationalOctonion`, `octonionDerivations`, the Session 25–29 helpers (`s26Commutant`, `s25DerivedDim`, `s27ProductTable` / `s27SignedIndex` for the actual Dixon table, `s28OrderThree`, `s28OctAut`, `s29Order`) and `PointGroup.CrystalClasses` in the test.
- **Dixon product.** The Dixon product is the actual `RationalDixonZ2` table via `s27ProductTable`; no associative surrogate is used. The α convention is parity −1 on octonion coordinates 4…7, as in the existing code.
- **Catalog.** The catalog manifest (`groupimp/src/test/resources/mathematics/concrete-catalog.tsv`, 2 rows) and `tools/sync_native_catalog.py` (conditions, test mapping) were updated. `mathematics-coverage.json`, `docs/CROSS_DOMAIN_OPERATION_CATALOG.md` and `docs/MATHEMATICS_COVERAGE.md` were regenerated. Totals: 2449 operations, 86 builders, 2942 concepts.

## Exactness and scope
- **Exact arithmetic.** All arithmetic is exact (Rational, or long with an explicit common denominator).
- **Nullspaces.** These are computed exactly on rows selected by a mod-p rank test. Independence mod p implies independence over Q, so the selected rows have full rank over Q. **Every nullspace vector is then verified on all basis pairs** (8192 mixed pairs for group lifts, 16384 pairs for derivation lifts, 16384 pairs for w = 1). If verification fails, the certificate reports 0 in the verification column; it does not hide the failure.
- **Theorems versus certificates.**
  - The general theorems (861.A–C uniqueness, 863.A, 864, 870) are proved in `TASK861_PLUS_MATHEMATICAL_RESULTS.md`; the operations verify finite instances and exact hypotheses.
  - The classification 863.B is a complete exact linear classification at its stated scope, octonion-index maps M plus z. It is not a classification of all Dixon derivations.
- **No answer tables.** No expected value is hard-coded in the operations. The crystal-bridge prediction column is computed by a character formula independent of the centraliser computation, and the test recomputes it from traces.

## Defect found and fixed in this session
- **What was wrong.** While writing the docs, it turned out that `solderedOctonionStructureCertificate` row 1 col 5 ("dim stab-commutant in End(W)") filtered *basis vectors* of the commutant supported on W, instead of projecting the commutant to P_W·comm·P_W. This under-counted, giving 1 instead of 2.
- **Fix.** The column now computes dim P_W comm P_W. This equals comm ∩ End(W), because the trivial and W isotypic components are separate.
- **Test.** The assertion was changed to 2, which agrees with the Schur argument (C = span(1, J)) and with the Python commutant 6 = 4 (gl(2,R)) + 2 (C).

A second defect was caught by the certificate itself during development. An under-sampled row selection (a fixed stride that only hit even×odd pairs) gave an 8-dimensional w-space that failed the all-pairs verification. The selection now uses a coprime stride over all mixed pairs. Verification passes and agrees with the Python control (2 / 0 / 0).

## Previously identified constraints (not reopened; no regression observed)
- **RationalMatrixSpectral** dimension limit versus the 128-dimensional carrier: unchanged. T868 exact matrices on the 128-dimensional carrier: NOT_IMPLEMENTED.
- **WittGaugeAction** Casimir normalisation and the derived/supplied distinction: untouched.
- **Derived colour versus supplied lift:** sharpened by 863.B/C. The supplied block-diagonal lift is one of the so(4)_α graded lifts, and it never contains full su(3).
- **T778 J, T789.5 lemma (full-carrier gap), Dixon nucleus/centre, T837 α-odd obstruction, T790 repaired certificate:** untouched. The T837 obstruction is now proved for all graded derivation lifts (863.E).

## Independence of controls
`tools/session30_controls.py` does not copy the Java code:
- It **solves** for the structure constants symbolically, whereas Java checks a fixed solution.
- It computes invariant 3-forms and equivariant products from symbolic nullspaces.
- It uses its own Clifford blade product, the Session 27 Python octonion and Dixon tables, its own lift equations formulated as dictionaries, and random pair samples (seeds 1 and 5).
- It uses its own index arithmetic.

## Not done (honest)
- No Java operation for T864 (topological statements), T866.B or T870 (index): these are proved in text, and T870 is checked in Python only.
- No crystallographic groupoid or aperiodic refinement (T871).
- The construction-swap results are textual; no new certificates.
