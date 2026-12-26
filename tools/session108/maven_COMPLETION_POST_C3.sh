#!/usr/bin/env bash
# Fresh completion H gate only. Source control writing/static review precede it.
set -uo pipefail
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
HERE="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$HERE/groupimp"
exec /tmp/ccdr-java-toolchain/maven/bin/mvn -o -B \
 -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 \
 -Ds101.build.directory="${S108_COMPLETION_BUILD:-/tmp/ccdr-s108-completion/build-H0}" \
 -DargLine=-Xmx1536m -DforkCount=1 -DreuseForks=true \
 "-Dtest=${S108_COMPLETION_SELECTOR:-Session108CompletionTest,Session108PostC3Test,Session107ConstructionTest#registrationIdentityOrderDuplicateAndUnreachable+actualV4AndPriorPremisesRetained}" \
 -Ds108.output="${S108_COMPLETION_EXPORTS:-/tmp/ccdr-s108-completion/exports-H0}" \
 -Ds108.completion.output="${S108_COMPLETION_EXPORTS:-/tmp/ccdr-s108-completion/exports-H0}" test
