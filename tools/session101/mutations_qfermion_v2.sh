#!/usr/bin/env bash
# Prospective bounded Q/A3/fermionic guards, not full all-area release acceptance.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
CLASSES='mathematics.topology.S100Results$QExtensionResult,mathematics.topology.S100Results$DescentResult,mathematics.topology.S100Results$A3SelectorTheoremResult,mathematics.topology.S100Results$FermionicRealizationResult,mathematics.topology.S100Results$SpinIndexResult,mathematics.topology.IntrinsicCarrierResult,mathematics.topology.FamilyCarrierAuditResult'
TESTS='mathematics.jordan.P7QDescentAuditTest,mathematics.jordan.P7QEqualiserTest,mathematics.jordan.P7A3CarrierTest,mathematics.jordan.P7FrameFamilyTest,mathematics.jordan.FermionicCircleDomainTest,mathematics.jordan.FermionicResultContractTest,mathematics.jordan.Session101MutationContractTest'
TESTS="${TESTS}${S101_EXTRA_MUTATION_TESTS:+,$S101_EXTRA_MUTATION_TESTS}"
export MAVEN_OPTS="${MAVEN_OPTS:--Xmx1g}"
exec bash "$ROOT/tools/session101/maven101.sh" ${S101_MAVEN_OFFLINE--o} -B -Dmaven.compiler.useIncrementalCompilation=false test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage \
 "-DtargetClasses=$CLASSES" "-DtargetTests=$TESTS" '-Dfeatures=+CLASSLIMIT(limit[10])' \
 -Dthreads=1 -DjvmArgs=-Xmx1g -Dverbose=true -DtimeoutConstant=120000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
 -DtimestampedReports=false -DreportsDirectory=target/pit-reports-v2-qfermion \
 -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
