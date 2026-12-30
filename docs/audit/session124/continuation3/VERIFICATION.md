# Verification and reproduction

Code epoch `82a5c5b0790aa07330864885f172c4c0533ce23f`. Commands are run from the existing `algebraphysicsflows` project root. Python 3.14.4. The detached environment has neither `java` nor `mvn` (`command -v` exits 1, invocation exits 127). There is no tracked Maven wrapper or top-level POM; the tracked POMs are `groupimp/pom.xml` and `testjson/pom.xml`.

## Exact fresh checks (all exit 0)

```sh
export PYTHONDONTWRITEBYTECODE=1
python3 -u tools/session124/independent124_c3.py --receipt /tmp/s124c3-exact.json
python3 -u tools/session124/verify124_c3_common_carrier.py --receipt /tmp/s124c3-common-v2.json
python3 -u tools/session124/verify124_c3_paths.py --receipt /tmp/s124c3-paths.json
```

Receipts in `evidence/`: `STRICT_MATCH_EXACT.json`, 50 bounded pair cases plus 48 identity/wider radial controls, 2,562 counted checks; `COMMON_CARRIER_EXACT.json`, 126 declared subsets, 1,437 counted checks; `SERIAL_PATHS_EXACT.json`, 12 paths, 311 counted checks. The first suite also rejects two corrupted base-point fixtures. Case counts are not task counts. The initial carrier harness failed on a binary concatenation API misuse; after correction the asserted two-real-dimensional full-family survivor at source10 was also rejected. The final gate records the independently verified one-dimensional survivor and retains the narrower two-dimensional control using only real projection and unitary.

## Inherited exact regressions (all exit 0; byte-identical)

```sh
python3 -u tools/session124/independent124.py --receipt /tmp/s124c3-reg-base.json
python3 -u tools/session124/independent124_c1.py --receipt /tmp/s124c3-reg-c1.json
python3 tools/session124/verify124_c1_circles.py --e1 /tmp/s124c3-reg-c1.json --receipt /tmp/s124c3-reg-circles.json
python3 -u tools/session124/independent124_c2.py --receipt /tmp/s124c3-reg-c2.json
python3 tools/session124/verify124_c2_unitaries.py --receipt /tmp/s124c3-reg-unitary.json
```

The five files compare byte-for-byte with S124 `evidence/INDEPENDENT_EXACT.json`, continuation1 `evidence/{INDEPENDENT_EXACT,SPIN_CIRCLES}.json`, and continuation2 `evidence/{RESET_RELATIONS_EXACT,UNITARY_COMPARATORS}.json` respectively.

## Maven attempted at the code epoch (all exit 127)

```sh
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c3-focused '-Dtest=Session124ResetJetRelationTest,Session124ConfigurationJetsTest,Session124SourceTangentTest,Session110ContinuationTest' -DargLine=-Xmx1800m test
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c3-full -DargLine=-Xmx1800m clean test
mvn -f testjson/pom.xml clean test
```

`BLOCKED_TOOLCHAIN`: zero Java compilation or tests. The exact code regression is not a Java execution or cross-comparison. CI `CI_NOT_RUN`; Lean `NOT_RUN`. Previous release files are unchanged. No push.
