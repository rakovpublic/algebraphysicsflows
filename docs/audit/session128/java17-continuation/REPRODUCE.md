# Reproduce the Java 17 migration and exact continuation

From the archive root, use `bash tools/bootstrap-java.sh` only if the supported toolchain is not present, then:

```bash
source tools/java-env.sh
java -version
mvn -version

mvn -B -ntp -f groupimp/pom.xml \
  -Dmaven.compiler.useIncrementalCompilation=false \
  -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' \
  -Dtest=Session102MechanismTest,Session102AdmissionTest,Session124SourceExtensionsTest,NativeTransitionAndResetTest clean test
mvn -B -ntp -f groupimp/pom.xml \
  '-Dtest=Session94CriticalDerivationTest#sparseOrbitRankMatchesFullMatrixInBothRealStructures' test
mvn -B -ntp -f testjson/pom.xml clean test

javap -verbose groupimp/target/classes/mathematics/topology/SourceMechanismCertificate.class | grep 'major version'
PYTHONDONTWRITEBYTECODE=1 python3 tools/verify_session128.py
PYTHONDONTWRITEBYTECODE=1 python3 tools/verify_session128_right_action.py
```

The focused run used scratch build paths; the separate S94 selector reused its compiled classes and invoked `surefire:test`. The bounded full command used no selector, a separate scratch target, `-Dmaven.compiler.useIncrementalCompilation=false`, `-DargLine='-Xmx1700m -XX:ActiveProcessorCount=2'` and a 210-second timeout. To run the entire suite without that cutoff:

```bash
mvn -B -ntp -f groupimp/pom.xml -DargLine='-Xmx1700m -XX:ActiveProcessorCount=2' clean test
```

`maven.compiler.release=17` enforces the language, standard-library API and class-file release together. Neither module is intended to run on Java 8 or 11 after this migration. The previous reports in `docs/audit/session128/` are retained as historical evidence for a different commit. Build logs here bind to the migrated Maven inputs; the independent verifier proves only the stated conditional algebraic controls.
