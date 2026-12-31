# Session 127 verification

Code epoch `5f0628a3c2232b62faebc7c938eeec26e02b4463`, candidate tree `14e0ab0c043f1be767d48abd56916378ecab114f`. The subsequent upstream integration does not change that tree. Temurin `17.0.21.1+2`, `javac 17.0.21.1` and Maven `3.9.11` work after `source tools/java-env.sh`. `groupimp` targets Java 8; `ResetStateCertificate.class` was observed at major version 52. No Java 8 runtime or API-compatibility gate was run. There is no root Maven reactor; use the module POM.

## Maven gates

- **Focused `groupimp`: PASS.** After remount, Maven reused the scratch compile from the interrupted clean full run (1221 main and 449 test files had compiled); `javap` confirmed the new leaf method and added field-audit regression in that scratch build. Terminal result: **93 tests, 0 failures, 0 errors, 0 skipped; exit 0**, nine classes, finished `2026-12-30T22:32:03Z`. The focused post-remount command was:

  ```sh
  source tools/java-env.sh
  MAVEN_OPTS='-Xmx640m -XX:ActiveProcessorCount=2' mvn -B -ntp -f groupimp/pom.xml \
    -Ds101.build.directory=/tmp/ccdr127.syaiQuRT/full-build \
    '-DargLine=-Xmx2000m -XX:ActiveProcessorCount=2' \
    -Dtest=PolynomialResetContractTest,ResetStateTransportTest,ResetFieldRankRecordTest,ResetRankAdmissionTest,NativeTransitionAndResetTest,Session124ResetJetRelationTest,Session125ConstrainedJetSquareTest,Session102AdmissionTest,Session124SourceExtensionsTest test
  ```

- **Full clean `groupimp`: INTERRUPTED / NO TERMINAL RESULT.** The clean run started in scratch with `mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/ccdr127.syaiQuRT/full-build '-DargLine=-Xmx2400m -XX:ActiveProcessorCount=2' clean test`. Maven entered Surefire and started `Session97AdapterHashTest`, but recorded no completed class, totals, or terminal exit before the outage. The separate initial clean focused run had no terminal result either, and its report is not used for coverage. The predecessor's 72-test focused run is not counted at this epoch.
- **`testjson`: exit 0, no tests to run.** `mvn -B -ntp -f testjson/pom.xml test`.
- **CI:** `CI_NOT_RUN`. **Lean:** `LEAN_NOT_RUN`.

## Exact independent verification

`python3 tools/verify_session127.py docs/audit/session127/TASK_QUEUE_RUN.json 14e0ab0c043f1be767d48abd56916378ecab114f` exited 0; receipt `evidence/EXACT_QUEUE_AND_LEAF.json`, SHA-256 `0c5f2c76b9dcbc219ac914ede2754f4c46a633b5dd414e3a4c7857b3f60a5f9b`. The checker resolved 4,096 canonical obligation pointers, 2,207 inherited references, and 99 historical records; evaluated the declared reset polynomial over exact rationals; and tested the conditional circle fixed-point symmetry and negative controls. It does not read Java success flags. `evidence/S126_COMMITTED_BLOBS.json` identifies 22 predecessor files verified by committed blob and one ignored predecessor log not represented by HEAD.
