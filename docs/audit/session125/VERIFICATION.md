# Session 125 verification

## Exact results

- Initial Java/Maven lookup failed. After the approved checksum-pinned `bash tools/bootstrap-java.sh` and `source tools/java-env.sh`, Java was Temurin 17.0.21.1+2 and Maven 3.9.11. The Maven module still targets Java 8 source/bytecode; no Java 8 runtime was tested.
- `PYTHONDONTWRITEBYTECODE=1 python3 -u tools/session124/replay125_receipts.py /tmp/session125-receipts --workers 4`: exit **0**. **25/25** exact committed receipts matched byte for byte: 15 through S124c4, five C5, two C6 and three C7. The circle checker waited for the freshly reproduced C1 receipt. The C5 independent checkers cover 28 arrows and 42 compositions, finite radial examples, 16 fork pairs, diagram coherence and stabilizers. Commands, checker hashes, expected/fresh hashes, comparison statuses and one-byte tamper checks are in `evidence/REPLAY_SUMMARY.json`. The tamper check is a byte-integrity test, not a mathematical mutation suite.
- `PYTHONDONTWRITEBYTECODE=1 python3 tools/session124/verify125_tangent_minors.py --receipt docs/audit/session125/evidence/TANGENT_MINORS.json`: exit **0**, seven exact case vectors, 105 exact deletion rank comparisons, and three corruption/discrimination controls, using direct minors on raw rational matrices. The inherited C7 prototype replay independently checks 24 actual finite chart / constraint-domain combinations with declared and synthetic reset inputs; it does not consume Java verdicts. The new major theorem and reachability/obstruction formulas are in `DERIVATION.md`.

## Original ledger recovery

`tools/session124/reconcile125_queue.py docs/audit/session125/TASK_QUEUE_RUN.json` recovered the full static S120 allocation: `docs/audit/session120/SESSION120_TASK_LEDGER.json` SHA-256 `e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`, pointer `/initial_obligations`, IDs `T11540`–`T15635`. Its 4,096 rows comprise 3,901 not executed, 192 partial scoped contributions, and three scientific decisions with the original target unproved. The separate 2,207 inherited references are not another status category for these rows. All 2,207 resolve against their three exact referenced source hashes and JSON pointer IDs; their ranges link to the S120 rows without asserting a verified execution DAG. Also indexed 99 historical continuation records across the 15 S122–S124 ledgers (`T15639`–`T15737`). Neither historical source status nor a linked comparator theorem grants a new original physical closure.

## Maven, separated by scope and epoch

| Epoch / scope | Result |
|---|---|
| Unchanged integrated source `a36bf3c`; `MAVEN_OPTS=-Xmx500m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/session125-c5 -Dtest=Session124SourceExtensionsTest test` | Exit 0; **1 test, 0 failures/errors/skips**. `actualSourceChangeAndRayVersusFiniteLift`. Does not change the historical C5 toolchain failure. |
| Pre-serialization-repair affected Session124/S125, queue and linear reset; `MAVEN_OPTS=-Xmx700m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/session125-focused -Dtest=Session124*,Session125ConstrainedJetSquareTest,LocalQueueEventTest,ResetStateTransportTest,ConcreteAlgebrasTest#testConcreteCatalogManifest test` | Exit 1; **48 tests, 0 failures, 1 error, 0 skips**. The expanded C5 test passed; the new square failed only at `NotSerializableException: Session94Kato$Graph`. The mistyped catalogue method selector did not exercise the manifest. |
| Same compiled epoch, separate `mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/session125-focused -Dtest=PolynomialResetContractTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest surefire:test` | Exit 0; **21 tests, 0 failures/errors/skips** (20 polynomial reset, 1 runtime manifest). Includes exact affine-offset admission and nonaffine rejection. |
| Post-repair focused epoch (`ef1baac174d52cf1afd6dfad29bf8c72352073e8` tested source) | Exit **0**; **69 tests, 0 failures/errors/skips**. Included five S124 test classes, the three T15738 tests, 20 polynomial reset tests, 12 reset transport tests, 28 queue tests and the runtime manifest test. The graph and its subspaces serialize with actual shared reset/chart ancestry. Per-class counts in `evidence/focused-final-terminal.txt`. |
| Clean full `groupimp` | Pre-repair build superseded during compilation (before tests); post-repair clean build launched separately. No full pass claimed. |
| `mvn -B -f testjson/pom.xml clean test` | Exit 0; Surefire **No tests to run**. Not a test-coverage pass. |

```sh
source tools/java-env.sh
MAVEN_OPTS=-Xmx700m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/session125-focused-final2 -DargLine=-Xmx1600m '-Dtest=Session124*,Session125ConstrainedJetSquareTest,LocalQueueEventTest,ResetStateTransportTest,PolynomialResetContractTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' test
MAVEN_OPTS=-Xmx700m mvn -B -f groupimp/pom.xml -Ds101.build.directory=/tmp/session125-full-final -DargLine=-Xmx2400m clean test
```

Repair: the actual `Session109SourceIncidence.Request` stores a `Session94Kato.Graph`; preserving that object and its exact `Session86Base.Sp` fibres across serialization requires both to be `Serializable`. No graph data is regenerated, dropped or replaced with a digest. A post-repair test checks that the decoded reset and chart references are still shared by identity.

T15738 is verified for the declared finite comparison, not for unavailable native producers. T15739 is a scoped verification completion, not exhaustive mutation or full-suite certification. Pre-repair terminal summaries remain in `evidence/`. The separately inherited S124 process was already running at launch and is not counted in any of these Maven numbers. No CI or Lean certificate run (`CI_NOT_RUN`). No Maven test counts from overlapping scopes were summed into a release total. `C5_TEST_MATRIX.md` records the achieved claim-side coverage and remaining mutation/exhaustiveness gaps.
