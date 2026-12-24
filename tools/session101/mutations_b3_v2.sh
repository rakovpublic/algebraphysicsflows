#!/usr/bin/env bash
# Prospective B3 behavioral mutations; bounded sampling is not full all-area acceptance.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
CLASSES='mathematics.topology.S100Results,mathematics.topology.S100Results$OccupancyTensorResult,mathematics.topology.S100Results$SelectionSubspaceResult,mathematics.topology.S100Results$SourceFrameSelectionResult,mathematics.topology.EventResults$SaturationResult,mathematics.topology.EventResults$DirectionalSaturationResult,mathematics.topology.SourceFrameSelectionRequest'
TESTS='mathematics.jordan.OccupancyFirewallClassificationTest,mathematics.jordan.Session99CriticalDerivationTest,mathematics.jordan.Session100CriticalDerivationTest,mathematics.jordan.Session101SafeguardsTest,mathematics.jordan.NativeTransitionAndResetTest,mathematics.jordan.SpatialSpectralFlagTest'
TESTS="${TESTS}${S101_EXTRA_MUTATION_TESTS:+,$S101_EXTRA_MUTATION_TESTS}"
export MAVEN_OPTS="${MAVEN_OPTS:--Xmx1g}"
exec bash "$ROOT/tools/session101/maven101.sh" ${S101_MAVEN_OFFLINE--o} -B -Dmaven.compiler.useIncrementalCompilation=false test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage \
 "-DtargetClasses=$CLASSES" "-DtargetTests=$TESTS" '-Dfeatures=+CLASSLIMIT(limit[10])' '-DexcludedMethods=st,absentOr' \
 -Dthreads=1 -DjvmArgs=-Xmx1g -Dverbose=true -DtimeoutConstant=120000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
 -DtimestampedReports=false -DreportsDirectory=target/pit-reports-v2-b3 \
 -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
