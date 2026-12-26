#!/usr/bin/env bash
# Block H only. One focused invocation; no full or historical test cohort.
set -uo pipefail
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
HERE="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$HERE/groupimp"
exec /tmp/ccdr-java-toolchain/maven/bin/mvn -o -B \
 -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 \
 -Ds101.build.directory="${S107_BUILD:-/tmp/ccdr-s107/build}" \
 -DargLine=-Xmx1536m -DforkCount=1 -DreuseForks=true \
 -Dtest=Session107ConstructionTest,Session107ContinuationTest -Ds107.output="${S107_EXPORTS:-/tmp/ccdr-s107/exports}" test
