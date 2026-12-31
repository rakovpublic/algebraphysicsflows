# Session 129 continuation — weak actions, sections, and marking transport

Resumed the committed partial snapshot `1413b53bf0832d85101b72483e5c01168c2b2a7c`. This bundle is a delta; it does not replace the earlier ZIP or reset its run clock. All changes were committed locally and not pushed.

## Implemented and verified

- **Supplied S115 equipped Frame:** extract actual represented quaternion labels from the rooted lift, compute the two transported weak actions with the correct opposite bracket sign, and distinguish the `J`-fixed diagonal from the two commuting slots. The two slots are not two independently physically gauged factors.
- **Supplied S112/S113 flag:** analyze both nonzero determinant-section signs, expose the local quaternion commutant test, and transport the coefficient uniquely along actual preceding metric arrows. This is not fold reversal or OP20's native terminal sign.
- **Supplied ordered marking history:** require the orthogonalized representative square on actual vector coordinates alongside the raw first and second representatives. The proof distinguishes ray descent and representative descent; neither proves a native global history.
- **OP19/OP20:** derived an exact robust margin for the declared box's plain area-to-volume score, distinguished it from the normalized-score criterion, and separated conditional axis selection from terminal-sign uniqueness. These source residuals remain open.

## Reproduction and results

Temurin 17.0.21.1+2, Maven 3.9.11. Fresh focused compile: main and test classfiles major 61. The supplied typed-flow cases run via the existing algebra/operations/MathTool paths. The focused clean cohort passed 25 tests (zero failures, errors, skips). The final marking epoch also passed the same 25 tests after recompilation (zero failures, errors, skips; do not add repeat runs to the test count). The full clean run after the weak/action orientation changes was bounded at 180 s; it reached `Session97AdapterHashTest` and returned wrapper exit 124, with no terminal Maven suite result. This is not a pass and is not claimed for the later marking epoch. `testjson clean test` exited 0 and had no tests. `LEAN_NOT_RUN`; `CI_NOT_RUN`.

Exact Python verification checks bracket and sign laws on three actual equipped endpoints (27 bracket pairs, six transported label pairs), both S112 section signs, two ordered S113 line arrows, and actual raw and orthogonalized mark transport. It also checks declared box and terminal/marking fibre controls separately. The source pack and immutable queue are not modified. No new deduction transfers the result to other routes; P7 supplied scope is retained and P6 remains frozen.

```sh
source tools/java-env.sh
mvn -B -ntp -f groupimp/pom.xml -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' \
  '-Dtest=Session112StructuralTest,Session113StructuralTest#aOrthogonalReversalSignedMaps+bActualPrecedingAlgebraArrowsAndDeterminantLine,Session115CoupledTransportTest,Session115TransportTest,Session128OppositeSectorTest' \
  -Ds129.weakExport=/tmp/weak.json -Ds112.exports=/tmp/source-orientation \
  -Ds129.weakSectionExport=/tmp/sections.json -Ds129.markingExport=/tmp/marks.json clean test
PYTHONDONTWRITEBYTECODE=1 python3 tools/verify_session129_weak_orientation.py \
  --weak /tmp/weak.json --orientation /tmp/source-orientation/S112_CERTIFICATES.json \
  --sections /tmp/sections.json --markings /tmp/marks.json
```

T15760–T15767 collectively triaged 18 more original obligations, leaving 4,058 of 4,096 untriaged. The queue delta binds their contracts by original pointer and hashes and records the scoped statuses. No original obligation is closed by these continuations. The next original task is T13578-III, `/initial_obligations/2038`, for actual source/equipment comparisons in global marking transport. Native T15747 remains upstream and open.
