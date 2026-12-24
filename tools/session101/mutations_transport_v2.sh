#!/usr/bin/env bash
# Isolated bounded production-bytecode mutations. Not full T8390 acceptance.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
CLASSES="mathematics.topology.UpdateLaw,mathematics.topology.TransitionState,mathematics.topology.SpectralFlag,mathematics.topology.SpectralRestrictionCertificate,mathematics.topology.CascadeState,mathematics.topology.ContentTransferCertificate,mathematics.topology.EventQueuePolicy,mathematics.topology.ResetDifferentialCertificate,mathematics.topology.ResetStateCertificate,mathematics.topology.ResetMapDefinition*,mathematics.topology.SpatialTangentEmbedding,mathematics.topology.OccupancySelectionTheory,mathematics.topology.CascadeHistory,mathematics.topology.InvariantPlaneVariety,mathematics.topology.OrientationLocalSystem,mathematics.topology.TransporterComparisonResult"
TESTS="mathematics.jordan.LocalQueueEventTest,mathematics.jordan.ResetStateTransportTest,mathematics.jordan.PolynomialResetContractTest,mathematics.jordan.AlgebraicSpectralFlagTest,mathematics.jordan.SpatialSpectralFlagTest,mathematics.jordan.NativeTransitionAndResetTest,mathematics.jordan.Session101SafeguardsTest,mathematics.jordan.Session100CriticalDerivationTest,mathematics.jordan.P7ExactMatrixTest,mathematics.jordan.P7PathGroupoidTest,mathematics.jordan.P7OrientationSystemTest,mathematics.jordan.P7TransporterComparisonTest,mathematics.jordan.Session101MutationContractTest,mathematics.jordan.OccupancyFirewallClassificationTest"
TESTS="${TESTS}${S101_EXTRA_MUTATION_TESTS:+,$S101_EXTRA_MUTATION_TESTS}"
export MAVEN_OPTS="${MAVEN_OPTS:--Xmx1g}"
exec bash "$ROOT/tools/session101/maven101.sh" ${S101_MAVEN_OFFLINE--o} -B -Dmaven.compiler.useIncrementalCompilation=false test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage \
  "-DtargetClasses=$CLASSES" "-DtargetTests=$TESTS" '-Dfeatures=+CLASSLIMIT(limit[10])' \
  -Dthreads=1 -DjvmArgs=-Xmx1g -Dverbose=true -DtimeoutConstant=120000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
  -DtimestampedReports=false -DreportsDirectory=target/pit-reports-v2-bounded \
  -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
