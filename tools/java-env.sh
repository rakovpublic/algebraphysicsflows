#!/usr/bin/env bash
# Source this file: source tools/java-env.sh
# JDK 17 runtime and Java 17 release target; Maven remains authoritative.
export CCDR_TOOLCHAIN_HOME="${CCDR_TOOLCHAIN_HOME:-/tmp/ccdr-java-toolchain}"
if [[ -x "$CCDR_TOOLCHAIN_HOME/jdk/bin/java" && -x "$CCDR_TOOLCHAIN_HOME/maven/bin/mvn" ]]; then
  export JAVA_HOME="$CCDR_TOOLCHAIN_HOME/jdk"
  export PATH="$JAVA_HOME/bin:$CCDR_TOOLCHAIN_HOME/maven/bin:$PATH"
else
  echo 'Toolchain not provisioned. Run: bash tools/bootstrap-java.sh' >&2
  return 1 2>/dev/null || exit 1
fi
