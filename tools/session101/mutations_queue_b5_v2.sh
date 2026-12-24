#!/usr/bin/env bash
# B5-A2 actual bounded queue/policy/history bytecode mutations; no input case is counted as a mutant.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
export MAVEN_OPTS=-Xmx256m
exec bash "$ROOT/tools/session101/maven101.sh" -B -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 org.pitest:pitest-maven:1.17.4:mutationCoverage \
 '-DtargetClasses=mathematics.topology.EventQueuePolicy,mathematics.topology.CascadeStepRequest,mathematics.topology.CascadeState,mathematics.topology.CascadeHistory' \
 '-DtargetTests=mathematics.jordan.LocalQueueEventTest,mathematics.jordan.NativeTransitionAndResetTest,mathematics.jordan.Session101SafeguardsTest' \
 '-Dmutators=CONDITIONALS_BOUNDARY,NEGATE_CONDITIONALS,TRUE_RETURNS,FALSE_RETURNS' '-Dfeatures=+CLASSLIMIT(limit[35])' \
 -Dthreads=1 -DjvmArgs=-Xmx1g -Dverbose=true -DtimeoutConstant=120000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
 -DtimestampedReports=false -DreportsDirectory=target/pit-reports-b5-queue \
 -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
