# Verification

## Toolchain and code equivalence

`bash tools/bootstrap-java.sh; source tools/java-env.sh; java -version; javac -version; mvn -version` verified Temurin **17.0.21.1+2**, `javac` **17.0.21.1**, Maven **3.9.11**. Both POMs use compiler plugin 3.13.0 and `maven.compiler.release=17`. Class-header scan: 2,512 `groupimp` main, 462 `groupimp` test, and 5 `testjson` main class files, all major 61. `testjson` has no test sources. Focused builds used a scratch materialization of the integrated tree with the two patched Java files. Both tested blobs were independently matched to the worktree and Git objects after the mount recovered.

## Test outcomes

- `testjson clean test`: exit 0, production compilation succeeded, no tests.
- Two nonoverlapping focused `groupimp` `surefire:test` cohorts on freshly compiled Java 17 outputs: **77 + 18 = 95 tests passed**, both exits 0, no failures, errors or skips. The 18 include the S115 coupled typed-flow cohort with the new weighted dual test; both exports of its endpoint matrices were byte-identical. The selected S94 sparse-orbit method passed in the 77-test cohort; the separate `blockESpectral` method reported one completed test in a bounded invocation whose subsequent tests did not finish, not a full S94 class pass.
- The initial workspace clean focused build reached test compilation and timed out (480-second bound; exit 124). The broad scratch focused build compiled main and test sources, completed the 18 focused tests and then timed out traversing the full S94 class (480 seconds; exit 124). Its sampled stack put exact arithmetic in `Session94Kato.Ech.add` during holonomy algebra construction. No failed assertion was observed in the cited completed test classes.
- Full clean `groupimp`: wrapper exit **124**; **TIMEOUT; NO TERMINAL MAVEN SUITE RESULT**. The complete console is bundled. In the full-suite order, a sample from `Session97AdapterHashTest.deprecatedAdaptersAreByteIdentical` showed `Session96Kempf.census` → `Session95Invariants.nonzeroBrackets` → exact rational products. This is a different observed call chain from the S94 sample and not a proof it is the only full-suite hotspot. An exact optimization candidate is to exploit known antisymmetry and sparsity in bracket enumeration, but no performance or semantic change to those tests or algorithms was made here.
- `LEAN_NOT_RUN`; `CI_NOT_RUN`.

## Reproduction

From the integrated branch plus Section 129 source changes, run:

```sh
bash tools/bootstrap-java.sh
source tools/java-env.sh
mvn -B -ntp -f groupimp/pom.xml -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' \
  -Dtest=Session115CoupledTransportTest,Session124SourceExtensionsTest,Session112StructuralTest,Session128OppositeSectorTest \
  -Ds129.export=/tmp/session129-actual.json test
mvn -B -ntp -f groupimp/pom.xml -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' \
  -Dtest=Session102MechanismTest,Session102AdmissionTest,NativeTransitionAndResetTest,Session115TransportTest,Session94CriticalDerivationTest#sparseOrbitRankMatchesFullMatrixInBothRealStructures test
mvn -B -ntp -f testjson/pom.xml clean test
mvn -B -ntp -f groupimp/pom.xml -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' clean test
PYTHONDONTWRITEBYTECODE=1 python3 tools/verify_session129_equipped_dual.py /tmp/session129-actual.json
```

The Python checker solves the endpoint evaluation system independently over exact Gaussian rationals. It verified two attached bridges, 48 equipped-action squares, 24 label transport pairs across the shared Frame, and the declared adverse controls. Passing `--field-fixture docs/audit/session115/COUPLED_C0/S115_COUPLED_MAPS.json` verifies two archival S115 field arrows and their signed real-root embeddings. The inherited T15750 and T15751 verifiers also replayed; their scopes/hashes are in the evidence files. The bundle includes Maven console logs and SHA-256 bindings; it excludes build caches and compiled classes. Synthetic controls are not evidence for any physical source identification.
