# Reproduction — S115 covector continuation

From the ZIP root, provision the repository's Java 17/Maven toolchain only if needed, then:

```bash
source tools/java-env.sh
mvn -B -ntp -f groupimp/pom.xml \
  -Dmaven.compiler.useIncrementalCompilation=false \
  -DargLine='-Xmx1600m -XX:ActiveProcessorCount=2' \
  -Dtest=Session128OppositeSectorTest,Session115TransportTest \
  -Ds115.exports=/tmp/ccdr-covector-replay clean test
mvn -B -ntp -f testjson/pom.xml clean test
PYTHONDONTWRITEBYTECODE=1 python3 tools/verify_session128_covectors.py
PYTHONDONTWRITEBYTECODE=1 python3 tools/verify_session128_covectors.py /tmp/ccdr-covector-replay/S115_MAPS.json
```

The existing S115 JSON export does not serialize the new covectors. The independent checker computes them from exact existing creator coordinates and sector matrices. The Java integration test directly checks the new result against the inverse transpose on the actual registered arrows and verifies ordered dual composition. The archived and fresh S115 maps in this continuation were byte-identical; the archive references the existing checked-in map without adding a duplicate.

A bounded full clean invocation used an independent scratch target, `-Dmaven.compiler.useIncrementalCompilation=false`, `-DargLine='-Xmx1700m -XX:ActiveProcessorCount=2'`, no test selector, and a 180-second cutoff. It began before adjustment of the new negative tests' expected exception class (`MathFailure`, the established owner convention); production source and the existing S115 test assertions were unchanged. Do not treat that invocation as a full-suite result. The final focused command uses the corrected harness on the source archived here.
