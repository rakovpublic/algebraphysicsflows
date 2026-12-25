#!/usr/bin/env bash
# Final focused S105 gate only. No baseline, old cohorts or CI.
set -uo pipefail
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
HERE="$(cd "$(dirname "$0")/../.." && pwd)"
BUILD="${S105_BUILD:-/tmp/ccdr-s105/build}"
EXPORTS="${S105_EXPORTS:-/tmp/ccdr-s105/exports}"
cd "$HERE/groupimp"
exec /tmp/ccdr-java-toolchain/maven/bin/mvn -o -B \
 -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 \
 -Ds101.build.directory="$BUILD" -DargLine=-Xmx1536m \
 -DforkCount=1 -DreuseForks=true -Dtest=Session105ComposedTest \
 -Ds105.output="$EXPORTS" test
