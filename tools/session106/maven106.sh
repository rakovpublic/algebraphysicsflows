#!/usr/bin/env bash
# Block H only: one selected invocation; no baseline, historical cohort or CI.
set -uo pipefail
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
HERE="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$HERE/groupimp"
exec /tmp/ccdr-java-toolchain/maven/bin/mvn -o -B \
 -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 \
 -Ds101.build.directory="${S106_BUILD:-/tmp/ccdr-s106c/build}" \
 -DargLine=-Xmx1536m -DforkCount=1 -DreuseForks=true \
 -Dtest=Session106ConstructionTest,Session106CompletionTest -Ds106.output="${S106_EXPORTS:-/tmp/ccdr-s106c/exports}" test
