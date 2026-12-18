#!/usr/bin/env bash
# Session 85 reproduction (T5676): compile, focused Maven (exactly the set quoted in the report, R7), exports, independent Python, writer, verifier.
# Requires JDK 17 + Maven 3.9 (offline repository filled). Run from a clean checkout of the session85 ref.
set -euo pipefail
cd "$(dirname "$0")/../.."
( cd groupimp && mvn -o -q clean compile )
( cd groupimp && mvn -o test -Dtest='Session7*CriticalDerivationTest,Session8*CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -DfailIfNoTests=false -Dsurefire.failIfNoSpecifiedTests=false )
CP="groupimp/target/classes"
java -Xmx3g -cp "$CP" mathematics.jordan.Session85Export docs/audit/evidence/session85/OPS_ROWS_S85.json
java -Xmx3g -cp "$CP" mathematics.topology.Session85StructGate docs/audit/TASK5511_PLUS_TYPED_GRAPH.json
python3 tools/session85/check_independent85.py
python3 tools/session85/write_session85.py
python3 tools/session85/verify_session85.py ${1:+--bundle "$1"}
python3 tools/session85/write_session85.py
