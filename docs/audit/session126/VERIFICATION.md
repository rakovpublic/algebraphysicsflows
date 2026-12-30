# Verification

Toolchain: Temurin `17.0.21.1+2`, Maven `3.9.11`, Java bytecode target 1.8. No Java 8 runtime, CI or Lean verification.

- **Final focused Maven, code `f370a5cbae2363762be5dacc81363cc9e29d4e65`:** clean build and exit 0; **90 tests, 0 failures, 0 errors, 0 skips**. Includes both registered source-cut operations through the new inventory test, Session102 admission, Sessions124/125, local queues, reset transport, polynomial reset and runtime registration manifest. Earlier resumed T15740-only focus also passed 90; overlapping results are not added.
- **Final full clean Maven:** INCOMPLETE at checkpoint; 14 completed class reports, 67 tests, 0 failures, 0 errors, 0 skips; no terminal Maven result at capture. The two original four-minute command attempts ended with timeout 124; no pass claimed for them. A resumed earlier-code clean run is distinct and is not evidence for the final full gate.
- **testjson**, unchanged sources: Maven exit 0, Surefire **No tests to run**.
- **Exact independent checks:** `python3 tools/session124/verify126_first_hit.py` ran twice with identical output, four witness sets and eight corruption controls, plus quoted-line hash and the declared two-site density reversal. The inherited tangent-minors receipt reproduced its mathematical payload and checker hash; its `epoch` field is updated, so the entire file is not byte-identical to S125. The reproduced original ledger resolution matched 2,207 inherited references; no generic DAG or original closure asserted.

Final focused command (staged exact source snapshot, external build dir):

```sh
source tools/java-env.sh
MAVEN_OPTS=-Xmx650m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/s126-audit-verified -DargLine=-Xmx1800m '-Dtest=Session102MechanismTest#carrierInventoryDistinguishesFixtureFieldsFromNativeProducers,Session102AdmissionTest,Session124*,Session125ConstrainedJetSquareTest,LocalQueueEventTest,ResetStateTransportTest,PolynomialResetContractTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' clean test
MAVEN_OPTS=-Xmx700m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/s126-audit-clean-final -DargLine=-Xmx2400m clean test
```

Full logs are separate delivery evidence, not checked-in build products. Full mutation coverage was not run.

## Continued verification at 2026-12-30T19:27:56Z

- `3ae92f5816956294faf7a76a0667bb9cb9edfbde`: Maven clean focused exit 0, 7 tests and no failures/errors/skips (one registered window regression, one source inventory regression and five DAO commutant tests). Exact window checker reran twice with byte-identical receipts: 36 permutations across three cases and three controls.
- Latest clean gate on the new sparse code did not reach terminal status at this checkpoint (12 class reports; 56 observed tests, 0 failures, 0 errors, 0 skips); the parallel isolated S58/Session100 gate was launched separately. The older duplicate full gate from `/tmp/s126-source` was stopped to free memory; no pass claimed. The prior exact-source baseline full run in a different scratch tree is distinct.
- Legacy receipt replay remained in progress at checkpoint: 13 checker groups have confirmed matching output, not the final 25-receipt count.

## T15744–T15745 focused results, 2026-12-30T20:20:36Z

- T15744 scope `89448bf149bd64980ae48a8d015a42ea044a16df`: 38 focused Maven tests passed; exact rational orientation verifier reproduced byte-for-byte (three input cases, twelve malformed witness controls).
- Final combined scope `a5372adcb0cd28a0281c2f4189b1cd54728c4580`: clean focused Maven exit **0**, **47** tests, 0 failures/errors/skips. Includes existing reset-state and admission, both existing metric completions and new relative orientation, addressed field audit, Session 125 square and the runtime coverage manifest. Exact field witness replay was byte-identical; independent work consumes no saved Java success flags.
- Latest post-T15745 clean `groupimp`: 0 completed class reports; 0 observed tests, 0 failures, 0 errors, 0 skips; no terminal result. The competing T15744 clean run was stopped when superseded; no pass inferred. No new CI, Lean or testjson run.

```sh
source tools/java-env.sh
MAVEN_OPTS=-Xmx650m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/s126-fields-build -DargLine=-Xmx1700m '-Dtest=ResetFieldRankRecordTest,Session100CriticalDerivationTest#rankOneMetricDoesNotChooseAQuotientOrientation+metricResetBothCompletions,Session102AdmissionTest,ResetStateTransportTest,Session125ConstrainedJetSquareTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' clean test
MAVEN_OPTS=-Xmx700m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/s126-fields-clean-final -DargLine=-Xmx2250m clean test
```
