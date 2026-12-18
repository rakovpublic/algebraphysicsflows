#!/usr/bin/env bash
# Session 86 reproduction (T5846): compile, flow export (phase 1), comparator (phase 2, only after the flow hashes exist), typed graph, focused + regression Maven,
# independent Python, Lean finite checks (if a lean binary is given), writer, verifier. Requires JDK 17 + Maven 3.9 (offline repository filled).
# Usage: tools/session86/reproduce86.sh [LEAN_BIN] [BUNDLE]
set -euo pipefail
cd "$(dirname "$0")/../.."
( cd groupimp && mvn -o -q clean compile )
CP="groupimp/target/classes"; E=docs/audit/evidence/session86
java -Xmx5g -Dccdr.root="$PWD" -cp "$CP" mathematics.jordan.Session86Export "$E" flow
java -Xmx5g -Dccdr.root="$PWD" -cp "$CP" mathematics.jordan.Session86Export "$E" comparator
java -Xmx5g -cp "$CP" mathematics.topology.Session86StructGate docs/audit/TASK5681_PLUS_TYPED_GRAPH.json
( cd groupimp && mvn -o test -Dtest='Session86CriticalDerivationTest' -DargLine="-Xmx5g -Dccdr.root=$PWD/.." )
( cd groupimp && mvn -o test -Dtest='Session7*CriticalDerivationTest,Session8*CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -DfailIfNoTests=false -Dsurefire.failIfNoSpecifiedTests=false -DargLine="-Xmx5g -Dccdr.root=$PWD/.." )
python3 tools/session86/check_independent86.py
if [ -n "${1:-}" ]; then python3 tools/session86/write_lean86.py --check "$1"; fi
python3 tools/session86/write_session86.py
python3 tools/session86/verify_session86.py ${2:+--bundle "$2"}
