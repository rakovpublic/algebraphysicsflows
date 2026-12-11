# Tasks103–107 source audit

- Input: `447e285a9dbb9e91296d47f46fada13703e03c59` on `ccdr-derivation-audit`. A fresh clean untouched clone passed `mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` before any edit: 1539 tests, 0 failures/errors/skips, BUILD SUCCESS, 15:50 min (`evidence/task103/baseline-full-verify.log`).
- Toolchain: Temurin JDK 17.0.21.1+2 at `/tmp/ccdr-java-toolchain/jdk`, Maven 3.9.11 at `/tmp/ccdr-java-toolchain/maven`. Neither is on PATH; `JAVA_HOME` must be exported. Source/target 1.8. JDK 8 itself was not run.
- Working branch: local `research/task103-plus`. No commit, push, reset or history rewrite.

## Modified source (4) and resource (1)

| File | Change |
|---|---|
| `groupimp/src/main/java/mathematics/topology/FiniteAlgebraFieldAction.java` | +263 lines in the existing owner. Instance ops: `nativeTraceFormCertificate`, `nativeUniformMeasureEnergies`. Static carrier-level ops (8 columns = O(Q), 128 = Dixon): `anticommutationGraph`, `cliffordSystemCertificate`, `dixonHermitianBasis`, `dixonHermitianCliqueProfile` (Bron–Kerbosch), `spinCentraliserProfile` (exact nullspace, structure constants, Killing/trace eigen-ideals, centre spectrum). Private helpers: native product/multiplication matrices, zero-skipping exact product, rational quadratic roots. All use the existing `RationalOctonion`/`RationalDixonZ2` products and `Rational`/`RationalMatrix`. |
| `groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java` | +6 registrations in the existing builder: 2 binary on `fieldActions`, 3 unary on `Mat(Q)`, 1 transfer from `Unit`. |
| `groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java` | +6 typed facades |
| `groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java` | +6 typed facades |
| `groupimp/src/test/resources/mathematics/concrete-catalog.tsv` | +6 rows, regenerated with `ConcreteAlgebrasExample --catalog`; 2134 lines, ASCII/LF |
| `mathematics-coverage.json` | Synchronised by `tools/sync_native_catalog.py`. This also adds the 6 Task100 operations that the Task100 session had not synchronised (additive only). `--check` passes: 2133 operations, 83 builders |

No new engine, registry, arithmetic, carrier or flow framework. No prior method was changed.

## Added files

- JUnit: `Task103TraceFormPenaltyExactTest` (4), `Task104DixonHermitianGapExactTest` (5), `Task105CliffordNineExactTest` (4), `Task106SpinCentraliserExactTest` (2), `Task107OctonionSpinSevenExactTest` (2): 17 tests.
- Python: `tools/test_task103_independent.py` (12 tests, Java-independent; exact Fraction/integer arithmetic, plus GF(p) ranks and floating SVD for the centraliser) and `tools/task104_numeric_evidence.py` (floating evidence, not a test).
- Docs: `TASK103_PLUS_*`, `NEXT_SESSION_CHECKPOINT_TASK103_PLUS.md`, `evidence/task103/`.

## Development failures preserved

A first Task104 witness test asserted that the complexified spin-factor design reaches the penalised curve (expected \(E=196/5625\)). The exact native result was \(E=4/9\). The analytic sector argument had used a symmetric moment where the Hermitian moment \(E[zz^*]\) is correct. The test was replaced by the exact sector bound \(E\ge4/9\) on \(\mathbb C\otimes V_9\), and the claim was withdrawn from the results. An exploratory conjecture \(m^D(\lambda)=\min(2\lambda,4/9)\) was refuted numerically.
