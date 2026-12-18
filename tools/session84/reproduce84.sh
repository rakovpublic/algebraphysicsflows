#!/usr/bin/env bash
# Session 84 reproduction (T5506): compile, focused Maven, exports, independent Python, writer, verifier. Requires JDK 17 + Maven 3.9 (offline repo filled).
set -euo pipefail
cd "$(dirname "$0")/../.."
( cd groupimp && mvn -o -q clean compile )
( cd groupimp && mvn -o -q test -Dtest='Session84CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -DfailIfNoTests=false -Dsurefire.failIfNoSpecifiedTests=false )
CP="groupimp/target/classes:$(cd groupimp && mvn -o -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)"
java -Xmx6g -cp "$CP" mathematics.jordan.Session84Export docs/audit/evidence/session84/OPS_ROWS_S84.json
java -Xmx6g -cp "$CP" mathematics.topology.Session84StructGate docs/audit/TASK5341_PLUS_TYPED_GRAPH.json
python3 tools/session84/check_independent84.py
python3 tools/session84/write_session84.py
python3 tools/session84/verify_session84.py
python3 tools/session84/write_session84.py
