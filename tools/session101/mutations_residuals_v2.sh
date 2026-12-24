#!/usr/bin/env bash
# Prospectively reexecute precise method families containing both prior survivors.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
export MAVEN_OPTS="${MAVEN_OPTS:--Xmx1g}"
EXCLUDED="$(python3 - "$ROOT" <<'PY'
import subprocess,re,sys
from pathlib import Path
root=Path(sys.argv[1]);text=subprocess.check_output(['/tmp/ccdr-java-toolchain/jdk/bin/javap','-p','-classpath',str(root/'groupimp/target/classes'),'mathematics.topology.OccupancySelectionTheory','mathematics.topology.TransitionState'],text=True)
names=set(re.findall(r'\b([A-Za-z_$][\w$]*)\([^;{}]*\)(?: throws [^;]+)?;',text))
assert {'metricReset','isValid'} <= names
print(','.join(sorted(names-{'metricReset','isValid','TransitionState','OccupancySelectionTheory'})))
PY
)"
TESTS="mathematics.jordan.NativeTransitionAndResetTest,mathematics.jordan.Session101MutationContractTest,mathematics.jordan.OccupancyFirewallClassificationTest${S101_EXTRA_MUTATION_TESTS:+,$S101_EXTRA_MUTATION_TESTS}"
exec bash "$ROOT/tools/session101/maven101.sh" ${S101_MAVEN_OFFLINE--o} -B -Dmaven.compiler.useIncrementalCompilation=false test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage \
 '-DtargetClasses=mathematics.topology.OccupancySelectionTheory,mathematics.topology.TransitionState' \
 "-DtargetTests=$TESTS" \
 "-DexcludedMethods=$EXCLUDED" '-Dmutators=MATH,TRUE_RETURNS' '-Dfeatures=+CLASSLIMIT(limit[100])' \
 -Dthreads=1 -DjvmArgs=-Xmx1g -Dverbose=true -DtimeoutConstant=20000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
 -DtimestampedReports=false -DreportsDirectory=target/pit-reports-v2-residuals \
 -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
