#!/usr/bin/env bash
# H only: a single focused Maven invocation; no baseline or automatic reruns.
set -euo pipefail
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
HERE="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$HERE/groupimp"
exec mvn -o -B -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 \
 -Ds101.build.directory="${S109_BUILD:-/tmp/ccdr-s109/build-H0}" \
 -DargLine=-Xmx1536m -DforkCount=1 -DreuseForks=true \
 "-Dtest=${S109_SELECTOR:-Session109FiniteTest,Session108CompletionTest#normalProductionRegistrationAndMissingProducerControls}" \
 -Ds109.exports="${S109_EXPORTS:-/tmp/ccdr-s109/exports-H0}" test
