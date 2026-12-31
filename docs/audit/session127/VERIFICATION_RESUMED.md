# Session 127 resumed verification

Code commit `bf7b99af0c4dead883d81c6ce37b7c8936f8fac9`, tree `ee3c08caae57672e04b5a1ef969723a2b3257955`. Upstream `dfa5083f10774e488159b1aa919a9a583e6865e8` was fetched into the existing checkout; it is an ancestor of the resume base `50074217d83c6a651b31cf99e5fb22bee33d2413`. The S126 code epoch `a5372adc` is an ancestor of the resume base, not of the public ref. No push. The original record is preserved in `VERIFICATION.md` and Git history.

The pinned toolchain was restored by `cos-install manual apps/session124-toolchain/setup/java-maven.sh --app session124-toolchain` from the workspace root. Temurin 17.0.21.1+2, javac 17.0.21.1, Maven 3.9.11. `javap -verbose` observed class-file major 52 for `SourceMechanismCertificate`; Java 8 runtime was not tested.

Commands from the repository root (`d` is a fresh scratch directory):

```sh
source tools/java-env.sh
export MAVEN_OPTS='-Xmx640m -XX:ActiveProcessorCount=2'
mvn -B -ntp -f groupimp/pom.xml -Ds101.build.directory="$d/focused" \
  '-DargLine=-Xmx1800m -XX:ActiveProcessorCount=2' \
  -Dtest=Session102MechanismTest,Session102AdmissionTest,Session124SourceExtensionsTest,NativeTransitionAndResetTest clean test
mvn -B -ntp -f groupimp/pom.xml -Ds101.build.directory="$d/full" \
  '-DargLine=-Xmx2100m -XX:ActiveProcessorCount=2' clean test
mvn -B -ntp -f testjson/pom.xml -Dproject.build.directory="$d/testjson" test
python3 tools/verify_session127.py docs/audit/session127/TASK_QUEUE_RUN.json ee3c08caae57672e04b5a1ef969723a2b3257955
```

- Focused: **73 tests, 0 failures, 0 errors, 0 skips**, exit `0` (4 class reports).
- Full clean at checkpoint 2026-12-30T23:46:04.881078+00:00: **`NO_TERMINAL_RESULT_AT_CHECKPOINT`**, exit `None`; 0 completed class reports, 0 tests, 0 failures, 0 errors, 0 skips in those reports. Latest started class `algebra.concrete.Session97AdapterHashTest`. A separate JVM thread sample during the full run was runnable in the predecessor's exact rational invariant census (`Session95Invariants.nonzeroBrackets` from `Session96Kempf`), not a terminal diagnostic.
- `testjson`: `EXIT_0_NO_TESTS`, exit `0`. `CI_NOT_RUN`; `LEAN_NOT_RUN`.
- Exact replay: exit 0; SHA-256 `5bd42b498d48b69aeec2dea45553c14181315e14b26c61c2f3842edba0d599fe`. Verified all 4,096 obligation pointers, all 2,207 separate inherited references, the prior rational controls and the two declared entropy window profiles. No original physical obligation closed.
- The checkpoint status and timestamp are not active-duration evidence. The original run remains `ACTIVE_NOT_COMPLETE`; no unattended restart guarantee.
