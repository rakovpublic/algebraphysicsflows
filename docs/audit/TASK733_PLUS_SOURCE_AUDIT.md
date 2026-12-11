# Session 24 source audit and reconciliation (Tasks 733–748)

## Live branch reconciliation
* `git ls-remote` on `ccdr-derivation-audit`: `89206364049bc3dc822efe4810c5fca99a9ef735` ("upd", author/committer `Your Name <you@example.com>`), parent `f15b95ceef377cc1d01d3da0138c60a44bd77cfe`, tree `a773a0e9718a1d941827ab3385b1d93fa4ee05f0`.
* The commit is f15b95c plus the Session 23 delta. Source, tools and docs are identical to the delivered Session 23 tree, so Session 23 is committed and was **not** reapplied.
* The same commit also adds about 5,900 files: evidence/surefire XMLs (many with truncated names) and **46 non-evidence files with truncated names**, e.g. `groupimp/src/main/java/algebra/concrete/RationalMultivariatePolynomialAlgebra.ja`. Each of the 46 is a byte-identical duplicate of the full-name file. They are inert for Maven, since they lack the `.java` suffix. They were **not deleted**. Recommend removing them in a properly attributed cleanup commit. The list is in `TASK733_PLUS_CHANGED_FILES.txt` (appendix).
* Baseline: pristine checkout of 8920636, `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify`: 1666 tests, 0 failures/errors/skips, BUILD SUCCESS, 34:51 min, exit 0.
* Toolchain: Temurin 17.0.21.1, Maven 3.9.11, provisioned under `/tmp/ccdr-java-toolchain` (not on default PATH; `JAVA_HOME` required).

## Architecture compliance
| Operation | Owner method (`FiniteAlgebraFieldAction`) | Dispatch | Flows | Task |
|---|---|---|---|---|
| `cdt-simplex-vertex-gram` | `cdtSimplexVertexGram` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow, TwoTierFlow (shared simplex geometry) | T733 |
| `cdt-octonion-vertex-fibre-certificate` | `cdtOctonionVertexFibreCertificate` | Mat(Q)→Mat(Q) **one-operand** | DAOModuleFlow only | T733–T734 |
| `pati-salam-majorana-stabilizer-certificate` | `patiSalamMajoranaStabilizerCertificate` | Vec(Q)→Mat(Q) transfer | DAOModuleFlow only | T736–T737 |
| `dixon-colour-conjugate-completion-certificate` | `dixonColourConjugateCompletionCertificate` | Vec(Q)→Mat(Q) transfer | TwoTierFlow only | T745 |

* No new class, registry, dispatcher or engine. The new methods reuse existing helpers (`octonionDerivations`, `semisimpleCommutingRightActions`, `linearCentraliser`, Gaussian-rational `gq/gadd/gmul/sandwich/cNullity`, `rankOf`).
* The actual `RationalOctonion` and `RationalDixonZ2` products are used, and no associative surrogate replaces Dixon.
* Catalog rows were added to `concrete-catalog.tsv`, with scoped CONDITIONS and the test mapping in `tools/sync_native_catalog.py`. Regeneration gives 2216 operations.
* The colour action in T745 is explicitly coefficientwise (a module action, not a derivation). No boundary fold is used.
* Expected values in tests are mathematical invariants proved in the results document. Negative tests reject degenerate/asymmetric Gram matrices, unknown simplex types, zero forms and α-even units.

## Independent controls
`tools/session24_core.py` (Fraction linear algebra, Cayley–Dickson), `session24_cdt_fibre.py`, `session24_majorana.py` (sympy QQ_I) and `session24_dixon.py` (independent Dixon Z2 product) share no Java code. Tests: `tools/test_task733_plus_independent.py`.

## Session 25 provenance note (appended; historical text above unchanged)
The Session 24 working-tree patch described above as "uncommitted against 8920636" is now committed as `744a75986595b2916ede70ba5a977ee45e681108` (tree `a95ced9e…`, byte-identical to 8920636 + the delivered Session 24 patch). Input commit of Session 24: `8920636`; current branch HEAD at the start of Session 25: `744a759`. The 46 duplicates were re-verified byte-identical in Session 25; a separate cleanup patch is provided (see `TASK749_PLUS_SOURCE_AUDIT.md`).
