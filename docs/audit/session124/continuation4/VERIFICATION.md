# Exact and Maven verification

Code epoch `9978af53855e2c07256e4a6b3f605044432a7da8`, parent delivery `92015e149d5469d2c42258bd76e396acd5a302e0`. Python 3.14.4. Run commands from the existing `algebraphysicsflows` folder. The new independent gates reconstruct chart data; they do not consume Java verdicts. Exact Gaussian/rational arithmetic throughout.

```sh
export PYTHONDONTWRITEBYTECODE=1
python3 -u tools/session124/independent124_c4_support.py --receipt /tmp/s124c4-support-final.json
python3 -u tools/session124/verify124_c4_support_arrows.py --receipt /tmp/s124c4-arrows.json
python3 -u tools/session124/verify124_c4_local_blocks.py --receipt /tmp/s124c4-blocks.json
python3 -u tools/session124/verify124_c4_straight.py --receipt /tmp/s124c4-straight.json
python3 -u tools/session124/verify124_c4_observability.py --receipt /tmp/s124c4-observe-final.json
python3 -u tools/session124/verify124_c4_joint_blocks.py --receipt /tmp/s124c4-joint-final.json
python3 tools/session124/verify124_c4_fock_edge.py --receipt /tmp/s124c4-fock.json
```

All seven exited 0. Receipts under `evidence/`:

| Receipt | Cases | Check count |
| --- | ---: | ---: |
| `SUPPORT_EXACT.json` | 936 support subsets | 9,592 |
| `ARROW_SUPPORT_EXACT.json` | 209 local pulls and 42 compositions | 2,759 |
| `SINGLE_BLOCKS_EXACT.json` | 81 labelled addresses | 3,151 |
| `STRAIGHT_JETS_EXACT.json` | 321 supplied basis and two-basis directions | 4,128 |
| `OBSERVABILITY_EXACT.json` | 81 site orbit ranks and 80 residual observation subsets | 1,947 |
| `JOINT_BLOCKS_EXACT.json` | 78 nonempty residual site subsets | 303 |
| `FOCK_EDGE_EXACT.json` | 10 basis-edge controls and symbolic comparison of five quadric equations | 12 |

Two preliminary failures are excluded: the observability checker initially compared compressed complex directions with ranks of a partially realified matrix, corrected by comparing both sides in complex quotient coordinates; the symbolic Fock checker initially imported the even-basis names from the wrong module, corrected to use its native export. The preliminary support enumeration was superseded by the final run with exact label profile bounds. No verification epoch used a different Java code snapshot from the committed code epoch above.

## Fresh inherited exact tests

```sh
python3 tools/session124/independent124.py --receipt /tmp/s124c4-reg-base.json
python3 -u tools/session124/independent124_c1.py --receipt /tmp/s124c4-reg-c1.json
python3 tools/session124/verify124_c1_circles.py --e1 /tmp/s124c4-reg-c1.json --receipt /tmp/s124c4-reg-circles.json
python3 -u tools/session124/independent124_c2.py --receipt /tmp/s124c4-reg-c2.json
python3 tools/session124/verify124_c2_unitaries.py --receipt /tmp/s124c4-reg-unitary.json
python3 -u tools/session124/independent124_c3.py --receipt /tmp/s124c4-reg-c3.json
python3 tools/session124/verify124_c3_common_carrier.py --receipt /tmp/s124c4-reg-common.json
python3 tools/session124/verify124_c3_paths.py --receipt /tmp/s124c4-reg-paths.json
```

All eight exited 0 and were compared byte-for-byte to their existing S124, c1, c2 and c3 receipts. No earlier release was changed.

## Requested regression and full test gates

```sh
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c4-focused '-Dtest=Session124ConfigurationJetsTest,Session124ResetJetRelationTest,Session124SourceTangentTest,Session110ContinuationTest' -DargLine=-Xmx1800m test
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c4-full -DargLine=-Xmx1800m clean test
mvn -f testjson/pom.xml clean test
```

All three were attempted and exited 127: `mvn: command not found`. Both `command -v java` and `command -v mvn` returned 1; both version commands returned 127. No tracked Maven wrapper or root aggregator. No Java build or runtime test executed, no compile claim or Java/Python cross-comparison. `CI_NOT_RUN`; Lean `NOT_RUN`. The local delivery was not pushed.
