# Session 128 verification

## Code binding

All Maven runs used modules exported from local base commit `40bb60c1d18b0a7d7ece6ee7e60bcd0b67718012`, tree `adb1f0c21123cd26ed27ba9b2d2e8c4f70d34716`, on local scratch. `groupimp` and `testjson` module trees at the local base match fetched public commit `8fb47f7076646066ee80703988c39f6dc3367fe8`; these module trees were not changed in S128. See `START_CONTEXT_MANIFEST.json` for the exact module trees and source digests.

## Maven and Java

After `source tools/java-env.sh`: Temurin JDK `17.0.21.1+2`, `javac 17.0.21.1`, Apache Maven `3.9.11`. `SourceMechanismCertificate.class` from the normal build had bytecode major **52**. A Java 8 JVM was not used.

| Check | New observed result |
|---|---|
| Normal Java 17 focused clean `groupimp` | **73 passed**, 0 failures, 0 errors, 0 skipped; exit **0**. |
| Strict Java 8 standard-library API gate | **Compile failure**, exit **1** under `--release 8`; 59 missing-symbol diagnostics across 29 main sources, before tests. The diagnostics identify `BigInteger.sqrt()` (47), `BigInteger.TWO` (7), `Arrays.compare(int[],int[])` (3), and `InputStream.readAllBytes()` (2). No test failure or Java 8 runtime pass is implied. An earlier strict attempt gave a Maven plugin-class loading failure and was superseded by the clean retry. |
| Full clean `groupimp`, initial attempt | Compiled and entered `Session97AdapterHashTest`; **no terminal result** recovered after workspace disruption. |
| Full clean `groupimp`, bounded retry | Compiled 1,221 main and 449 test sources and entered `Session97AdapterHashTest`; wrapper exit **124** (125-second cutoff). No full-suite Maven pass or failure established. |
| Clean `testjson` | Exit **0**, **no tests to run**. |
| CI / Lean | `CI_NOT_RUN` / `LEAN_NOT_RUN`. |

Maven reproduction from the ZIP root (use `bash tools/bootstrap-java.sh` if the repository's toolchain is not provisioned):

```bash
source tools/java-env.sh
java -version
mvn -version
mvn -B -ntp -f groupimp/pom.xml \
  -Dmaven.compiler.useIncrementalCompilation=false \
  -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' \
  -Dtest=Session102MechanismTest,Session102AdmissionTest,Session124SourceExtensionsTest,NativeTransitionAndResetTest clean test
mvn -B -ntp -f groupimp/pom.xml \
  -Dmaven.compiler.useIncrementalCompilation=false -Dmaven.compiler.release=8 clean test
mvn -B -ntp -f groupimp/pom.xml clean test
mvn -B -ntp -f testjson/pom.xml clean test
```

The API gate is intentionally diagnostic: the code and its existing POM have not been rewritten or represented as Java 8 compatible.

## Independent replays

```bash
python3 tools/verify_session127.py docs/audit/session127/TASK_QUEUE_RUN.json adb1f0c21123cd26ed27ba9b2d2e8c4f70d34716
python3 tools/verify_session127_recovery.py
python3 tools/verify_session128.py
```

The first replay verified 4,096 original rows and pointers, 2,207 separately inherited references, and 99 historical records; the second replay verified the separate recovery overlay and 11,976 declared-box comparisons. The new verifier passed 160 Gaussian-rational pencil cases, dual-order/variance adversaries, clock mutation controls, and exact source-ledger/overlay binding for T13542-III. No original obligation was closed. These are independent Python checks, not additional Maven tests.
