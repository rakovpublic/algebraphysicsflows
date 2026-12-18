#!/usr/bin/env bash
# Session 88 reproduction (T6179-T6184). Requires JDK 17+ and Maven 3.9 on PATH; Python 3.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
(cd groupimp && mvn -q -o compile)
CP="groupimp/target/classes:$(cd groupimp && mvn -q -o dependency:build-classpath -Dmdep.outputFile=/dev/stdout)"
java -Xmx5g -cp "$CP" mathematics.jordan.Session88Export "$ROOT" flow        # flow tables + hashes (frozen before the comparator)
java -Xmx4g -cp "$CP" mathematics.jordan.Session88Export "$ROOT" comparator  # read-only comparator on the frozen tables
python3 tools/session88/check_independent88.py
python3 tools/session88/write_session88.py
python3 tools/session88/verify_session88.py "$@"
# focused Maven: (cd groupimp && mvn -o test -Dtest=Session88CriticalDerivationTest -DargLine=-Xmx5g)
