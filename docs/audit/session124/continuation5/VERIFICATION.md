# Verification at the final code epoch

Code epoch `7f97f2a8c4f2976c25f01d3d152f5ccfee11ad09`; prior local delivery `20efea59cc3558177cbdfa364982f3e0c30f0054`. Python 3.14.4. Run from the existing `algebraphysicsflows` root. No Java output is used as input to an exact checker.

```sh
export PYTHONDONTWRITEBYTECODE=1
python3 -u tools/session124/independent124_c5_extensions.py --receipt /tmp/s124c5-extension.json
python3 -u tools/session124/verify124_c5_radials.py --receipt /tmp/s124c5-radials.json
python3 -u tools/session124/verify124_c5_diagram.py --receipt /tmp/s124c5-diagram.json
python3 -u tools/session124/verify124_c5_forks.py --receipt /tmp/s124c5-forks.json
python3 -u tools/session124/verify124_c5_stabilizers.py --receipt /tmp/s124c5-stabilizers-final.json
```

All five final exact runs exited 0. The preliminary stabilizer run used lists rather than matrix columns in the independent verification harness; corrected and excluded from final results. Receipts are under `evidence/`.

| Receipt | Exact scope | Counted checks |
| --- | --- | ---: |
| `EXTENSION_EXACT.json` | 28 actual arrows, five domains, four relative affine stages, 42 ordered compositions | 2,138 |
| `FINITE_RADIAL_EXACT.json` | shared obstructed radial covector, ten symbolic quadratic coefficients, five straight/curved off-base pairs | 361 |
| `DIAGRAM_EXACT.json` | full finite diagram, six components, coherent sections by independent label-occurrence gluing | 1,783 |
| `FORK_EXACT.json` | 16 actual distinct nonidentity refinement pairs and the explicit one-dimensional gluing obstruction | 1,651 |
| `STABILIZER_EXACT.json` | diagonal and component-wise ray isotropy and actual residual actions | 206 |

## Inherited exact regressions

Freshly reran all **15** prior exact checkers and used `cmp` against the committed receipts; all were byte-identical. Reproduction commands are in the preceding Session124 releases. The circle checker depends on the freshly generated c1 receipt: after the initial parallel launch attempted to read that unready file, it was rerun successfully after c1 completed. The byte comparison uses that final run; no other inherited run is counted twice. These are not Java runtime results.

## Focused and full Maven gates attempted at the code epoch

```sh
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c5-focused '-Dtest=Session124SourceExtensionsTest,Session124ConfigurationJetsTest,Session124ResetJetRelationTest,Session124SourceTangentTest,Session110ContinuationTest' -DargLine=-Xmx1800m test
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c5-full -DargLine=-Xmx1800m clean test
mvn -f testjson/pom.xml clean test
```

All stopped with shell exit 127 before any Java compilation or tests. `command -v java` and `command -v mvn` each returned 1; both version commands returned 127. No root Maven aggregator or tracked wrapper. **0 Java tests executed.** No Java 8 runtime, clean Maven success, CI, Lean, or compiled Java/Python cross-comparison is claimed. `git diff --check` passed for staged code and release reports. The release is local and previous packages were not modified.
