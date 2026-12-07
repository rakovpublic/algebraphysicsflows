#!/usr/bin/env bash
set -euo pipefail
# Pinned, checksum-verified user-space toolchain. No system package changes.
# Workspace storage is mounted noexec; executable runtimes live in /tmp.
# cos-install records this script and reruns it in a new sandbox.
base="${CCDR_TOOLCHAIN_HOME:-/tmp/ccdr-java-toolchain}"
mkdir -p "$base"
if [[ ! -x "$base/jdk/bin/java" ]]; then
  work=$(mktemp -d)
  curl --fail --location --retry 3 'https://github.com/adoptium/temurin17-binaries/releases/download/jdk-17.0.21.1%2B2/OpenJDK17U-jdk_x64_linux_hotspot_17.0.21.1_2.tar.gz' -o "$work/jdk.tar.gz"
  expected='0b0ac5eab6db6abaec68c9913bcddb31321e5da411c45073d520d9c125e6f7b4'
  actual=$(sha256sum "$work/jdk.tar.gz"); actual=${actual%% *}
  [[ "$actual" == "$expected" ]] || { echo 'JDK checksum mismatch' >&2; exit 1; }
  mkdir -p "$base/jdk"
  tar -xzf "$work/jdk.tar.gz" --strip-components=1 -C "$base/jdk"
fi
if [[ ! -x "$base/maven/bin/mvn" ]]; then
  work=$(mktemp -d)
  url='https://archive.apache.org/dist/maven/maven-3/3.9.11/binaries/apache-maven-3.9.11-bin.tar.gz'
  curl --fail --location --retry 3 "$url" -o "$work/maven.tar.gz"
  expected='bcfe4fe305c962ace56ac7b5fc7a08b87d5abd8b7e89027ab251069faebee516b0ded8961445d6d91ec1985dfe30f8153268843c89aa392733d1a3ec956c9978'
  actual=$(sha512sum "$work/maven.tar.gz"); actual=${actual%% *}
  [[ "$actual" == "$expected" ]] || { echo 'Maven checksum mismatch' >&2; exit 1; }
  mkdir -p "$base/maven"
  tar -xzf "$work/maven.tar.gz" --strip-components=1 -C "$base/maven"
fi
export JAVA_HOME="$base/jdk"
export PATH="$JAVA_HOME/bin:$base/maven/bin:$PATH"
java -version
mvn -version
