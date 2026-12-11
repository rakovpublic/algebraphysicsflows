# Session 35 source and provenance audit

## Actual input and branch protection

* Workspace root was not a Git checkout. Existing user checkouts were left untouched. An isolated full clone was made from the live authoritative `ccdr-derivation-audit`, fetched and inspected before source edits.
* HEAD `002f630f574dc16b0bb5f206ab4690facf7ebb93`, tree `13399208349f9e528aeef5114c1cfb93b3b8248b`.
* Merge parents: first `e15294c9c10ff4e3c7be90d28f45be8044a08f1e` (contains Session34), second `5e93219387d09b1fdefe1213776c5d57dadea867` (Campaign33). Session34 control history was checked; all 16 overlapping input hashes agree with the historical Session34 verification manifest.
* Live `new-branch=6944c90248c33b0d1f11276f4910dab082c7e6cf`; merge base `2dda921ef8324f10713d09d0fb89acd56a2f3aef`; left/right divergence `2/75`. No merge/cherry-pick/reset/rebase/commit/push/staging into the real index was done. Git history remains unchanged.
* Initial clone working tree was clean. `TASK903_PLUS_BASELINE.json` records original hashes and status. `branch-baseline.log` records the mandatory branch/ref/graph commands. Existing Session34 reports were not rewritten, regenerated or reapplied. Current metadata is reconciled additively; historical original patch status remains historical.
* API check: no Actions run, check-run or commit status for the input tip. There are no tree `.github/workflows` files, but the API lists one dynamic **Dependabot Updates** workflow. Therefore the precise conclusion is **no build/test CI evidence for this tip**, not “no workflow has ever existed.” Session35 verification is local.
* Academia Co-scientist served this run on GPT-6.1 Sol. This run did not use the requested Opus5.5 model; no claim of Opus execution is made.

## Toolchain

Java and Maven were initially outside PATH. Verified binaries are provisioned Temurin OpenJDK17.0.21.1 and Apache Maven3.9.11; setting `JAVA_HOME=/tmp/ccdr-java-toolchain/jdk` and prepending its bin plus Maven bin makes both usable. Maven targets the existing project configuration; no manual javac compilation substitutes for Maven. The repository's existing continuation-probe script may itself invoke its own compilation subprocess as part of its established check.

All actual versions, commands, observed exits/counts/runtimes and frozen-file checks are in `TASK903_PLUS_VERIFICATION_SUMMARY.json` and the evidence logs. Historical Session34 counts are not presented as fresh baseline runs. Evidence logs are preserved losslessly as `.log.gz` (raw and compressed SHA256 values in `log-integrity.json`), so their original trailing spaces do not introduce Git patch whitespace errors.

## Reused architecture and new implementation

| File | Additive change |
|---|---|
| `groupimp/src/main/java/mathematics/topology/FiniteAlgebraFieldAction.java` | Three public certificates, two small private helpers, all in the existing owner. Exact rational calculations and actual product tables; no new arithmetic/engine. |
| `groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java` | Three unary Vec(Q)→Mat(Q) registrations adjacent to the preserved Session34 registrations. |
| `groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java` | Typed entry points for carrier-category and normalized-symbol certificates. |
| `groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java` | Typed entry point for actual Dixon Peirce-corner certificate only. |
| `groupimp/src/test/java/mathematics/numbers/Task903PlusSession35Test.java` | Six JUnit cases including both orientations, rational/zero covectors, bad dimensions/signs, registration, actual product and split-spinor bound rejection. |
| `tools/session35_controls.py` / `tools/test_task903_plus_independent.py` | Independent CD/Fraction/exterior-Hodge/crossed-product/anomaly/kernel/index controls; ten unittest cases. |
| `groupimp/src/test/resources/mathematics/concrete-catalog.tsv` | Three manifest rows, no duplicate Session34 operation. |
| Generated catalog/coverage/probe files | Refreshed with existing tooling, 3404 operations/134 builders/3945 scoped concepts. |

Dispatch is `Algebra → existing concrete builder registration → shared ConcreteMathematics/MathTool → typed AlgebraFlow`. All three inputs are Vec(Q), outputs Mat(Q), so the established algebra-transfer route is used. No same-carrier dispatch semantics were changed. DA/O-specific operations are not exposed on TwoTierFlow. The Dixon corner uses actual `s27ProductTable`/`RationalDixonZ2`; operator matrices represent left/right multiplication, not a replacement algebra product.

### New operation contracts

1. `CCDRFinitePath.native-carrier-category-certificate([eps])`, eps=±1, 4×8 result. It builds all 16 actual Clifford blades from soldered O left multiplication, compares all 256 products with `RationalClifford.basis/multiply`, computes the even image/centre, the chiral derivation envelope and its commutant/bicommutant, the fold-stabilizer commutant, J/parity compatibility and a C2 normalizer versus commutator test. Dimensions are computed by exact rank/nullspace, not inserted as expected answers.
2. `CCDRFinitePath.soldered-dirac-symbol-certificate([eps,xi0,xi1,xi2,xi3])`, 5×8 result. It builds the **actual** octonion L_xi and independently forms its normalized self-dual differential-symbol block; arbitrary rational covectors are allowed, including zero. The first row carries squared norm, rank and compatibility flags; remaining rows carry the actual 4×4 block. The basis identification Ω↦−Ω is explicit. No global closure/continuum theorem is encoded in a finite flag.
3. `CCDRFinitePath.dixon-peirce-corner-certificate([])`, 2×8 result. It forms left/right p± operators on W128, checks all four Peirce projectors and their sum/orthogonality, tests U in **all three nucleus slots on all 128² pairs**, verifies all 32² corner-model products against the actual W table, and tests **all 32³** associativity triples of that model. The private exact signed-triple test does not use the older stride-sampled associator witness. It computes centre and weak fixed dimensions. The centre dimension is additionally justified by the model proof `C⊗H⊗H=M4(C)`; the common centre-rank helper uses its documented modular bound.

## Independent controls and exactness

Java uses the soldered product; Python uses Session34's separately constructed Cayley–Dickson product, its own quaternion rules and exact Fraction elimination. Reuse of earlier independent Python helpers is explicit: Python is independent of Java, not a newly written independent implementation of its own previous controls. The critical new form-symbol computation uses exterior pairs and permutation/Hodge signs instead of Java's Ω array. The new crossed product is built from its relations in a block-major basis, unlike Java's interleaved coordinates. No Java output/table is read as an answer.

Anomaly controls verify rational charts by exact arithmetic and use integer determinant divisors for global kernels. They do not replace the written proofs of completeness. The topology control checks connected-sum Betti/index arithmetic, not a triangulation construction. The new T910 independent exact calculation (recorded with a reproducible command in the proof report and `TASK903_PLUS_ADDITIONAL_CONTROLS.json`) is a **separate control**, not an eleventh unittest or a seventh JUnit case. The later fold-block, common quaternion/projector closure and simultaneous-phase examples are likewise separately recorded exact controls, not extra unittest counts. It uses prior independent CD helpers and checks actual derivations on all basis pairs before taking rational joint commutants.

The finite generalizations are supported by explicit proofs: tensor symmetry is a tensor-naturality theorem, not a finite rank extrapolation; global Dirac/self-adjointness is conditional smooth elliptic theory, not software verification; complete anomaly charts are obtained by solving the displayed split quadratic equation, not grid search. The `E⊗E` counterexample uses an exact tensor Leibniz argument and existing independently checked factor actions; it is **not** reported as a new full64/128 rank test or selected native matter representation.

## Development failures and reruns

* First focused run compiled and ran six new JUnit tests: **one failure** in the symbol identification flag. The exterior/soldered Ω sign convention was inconsistent. The form row was corrected by the explicit Ω↦−Ω codomain identification; this is an isometric basis change, not weakening the expected identity. The rational norm/rank and Clifford-square tests were already passing. The corrected focused regression ran23 tests with zero failures/errors/skips.
* A first full Maven and Python attempt was intentionally terminated to strengthen the new Dixon code from the inherited sampled associator helper to exhaustive signed-triple checks, and to check U nuclearity in all slots independently. Those interrupted attempts are **not passes** and are preserved in evidence.
* After that strengthening, focused23 Java and10 Python cases passed again. Final complete suites were restarted on the frozen source/test/tool/resource tree. No Java/test/Python source was edited after that final restart. Report/matrix/status files were generated while tests ran; their JSON validity and final diff were separately checked.

## Scope not implemented

No new builder; no duplicated engine/registry/dispatcher; no imported SM matrices/charge table. Generic Pin/Spin/split-spinor/SpinAtlas bounds were inspected but no global physical lift was manufactured. No new supermatrix, jet-descent, heat/zeta, Laurent/Toeplitz, NC completion, Poisson, vertex or KK proxy was inserted. The conditional analytic smooth operator and Fredholm class are proved in text but **NOT_IMPLEMENTED as an analytic/CDT-refinement capability**. Physical carrier selection, native AF replacement, admissible J0-real Dirac, generation selection, scalars and Yukawas remain unresolved. The abstract fibre-type H+C+M3(C) construction is explicit but its physical represented role is not selected. Retaining the original quaternion action and fold projector on their common V generates M4(R)/M4(C) instead; this is an exact scoped obstruction, not a changed Dixon product.

## Delivery protocol

The delivered ZIP is a **small source/audit continuation kit**, not a replacement for the full authoritative Git history. It includes a source-only snapshot plus the additive patch and Session35 evidence. Historical bulky evidence/build outputs and `.git` are intentionally omitted to keep downloads small. To preserve full history, clone/fetch the authoritative branch, verify the exact base SHA, and apply the included patch after `git apply --check`. Do not overwrite a dirty user tree with the snapshot. No history was removed from the authoritative remote or the isolated full clone.
