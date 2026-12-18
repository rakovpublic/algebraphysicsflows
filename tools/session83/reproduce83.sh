#!/usr/bin/env bash
# Session 83 reproduction (T5336): compile, focused Maven, exports, independent Python, writer, verifier. Requires JDK 17 + Maven 3.9 (offline repo filled).
set -euo pipefail
cd "$(dirname "$0")/../.."
( cd groupimp && mvn -o -q clean compile )
( cd groupimp && mvn -o -q test -Dtest='Session83CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -DfailIfNoTests=false -Dsurefire.failIfNoSpecifiedTests=false )
CP="groupimp/target/classes:$(cd groupimp && mvn -o -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)"
java -cp "$CP" mathematics.jordan.Session83Export docs/audit/evidence/session83/OPS_ROWS_S83.json
java -cp "$CP" mathematics.topology.Session83StructGate docs/audit/TASK5171_PLUS_TYPED_GRAPH.json
python3 tools/session83/check_independent83.py
python3 tools/session83/write_session83.py
python3 tools/session83/verify_session83.py
python3 tools/session83/write_session83.py
