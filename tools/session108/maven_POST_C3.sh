#!/usr/bin/env bash
# Final H gate only: new POST_C3 tests and two directly affected old methods.
set -uo pipefail
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
HERE="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$HERE/groupimp"
exec /tmp/ccdr-java-toolchain/maven/bin/mvn -o -B \
 -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2 \
 -Ds101.build.directory="${S108_BUILD:-/tmp/ccdr-s108-post-c3/build-H0}" \
 -DargLine=-Xmx1536m -DforkCount=1 -DreuseForks=true \
 '-Dtest=Session108PostC3Test,Session107ConstructionTest#registrationIdentityOrderDuplicateAndUnreachable+actualV4AndPriorPremisesRetained' \
 -Ds108.output="${S108_EXPORTS:-/tmp/ccdr-s108-post-c3/exports-H0}" test
