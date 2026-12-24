#!/usr/bin/env bash
# Actual bytecode followup on baseline-passing predicates. Nonnative fixtures are NOT scientific certificates.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
CLASSES='mathematics.topology.UpdateLaw,mathematics.topology.TransitionState,mathematics.topology.SpectralFlag,mathematics.topology.SpectralRestrictionCertificate,mathematics.topology.CascadeState,mathematics.topology.ContentTransferCertificate,mathematics.topology.EventQueuePolicy,mathematics.topology.ResetDifferentialCertificate,mathematics.topology.ResetStateCertificate,mathematics.topology.ResetMapDefinition*,mathematics.topology.SpatialTangentEmbedding,mathematics.topology.OccupancySelectionTheory,mathematics.topology.CascadeHistory,mathematics.topology.InvariantPlaneVariety,mathematics.topology.OrientationLocalSystem,mathematics.topology.TransporterComparisonResult,mathematics.topology.S100Results$QExtensionResult,mathematics.topology.S100Results$DescentResult,mathematics.topology.S100Results$A3SelectorTheoremResult,mathematics.topology.S100Results$FermionicRealizationResult,mathematics.topology.S100Results$SpinIndexResult,mathematics.topology.IntrinsicCarrierResult,mathematics.topology.FamilyCarrierAuditResult'
TESTS='mathematics.jordan.Session101MutationContractTest,mathematics.jordan.LocalQueueEventTest,mathematics.jordan.ResetStateTransportTest,mathematics.jordan.PolynomialResetContractTest,mathematics.jordan.AlgebraicSpectralFlagTest,mathematics.jordan.SpatialSpectralFlagTest,mathematics.jordan.NativeTransitionAndResetTest,mathematics.jordan.Session101SafeguardsTest,mathematics.jordan.P7PathGroupoidTest,mathematics.jordan.P7OrientationSystemTest,mathematics.jordan.FermionicCircleDomainTest,mathematics.jordan.FermionicResultContractTest,mathematics.jordan.P7FrameFamilyTest'
export MAVEN_OPTS="${MAVEN_OPTS:--Xmx1g}"
exec bash "$ROOT/tools/session101/maven101.sh" -o -B -Dmaven.compiler.useIncrementalCompilation=false test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage \
  "-DtargetClasses=$CLASSES" "-DtargetTests=$TESTS" '-Dfeatures=+CLASSLIMIT(limit[10])' \
  -Dthreads=1 -DjvmArgs=-Xmx1g -Dverbose=true -DtimeoutConstant=120000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
  -DtimestampedReports=false -DreportsDirectory=target/pit-reports-v2-predicate-repairs \
  -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
