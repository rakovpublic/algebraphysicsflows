#!/bin/sh
# Session 82 reproduction (T5166). Requires JDK 17 and Maven 3.9.x with the offline repository populated (mvn -o).
set -e
cd "$(dirname "$0")/../.."
mvn -o -q -f groupimp/pom.xml clean test-compile
mvn -o -f groupimp/pom.xml surefire:test -Dtest='Session82CriticalDerivationTest,Session81CriticalDerivationTest,Session80CriticalDerivationTest,Session79CriticalDerivationTest,Session78CriticalDerivationTest,Session77CriticalDerivationTest,Session76CriticalDerivationTest,Session75CriticalDerivationTest,Session74CriticalDerivationTest,Session73CriticalDerivationTest,Session72CriticalDerivationTest,Session71CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -DfailIfNoTests=false
CP="groupimp/target/classes:$(find ~/.m2/repository/org/apache/logging/log4j -name 'log4j-*.jar' | tr '\n' ':')"
java -Xmx3g -cp "$CP" mathematics.jordan.Session82Export docs/audit/evidence/session82/OPS_ROWS_S82.json
java -Xmx3g -cp "$CP" mathematics.topology.Session82StructGate docs/audit/TASK5001_PLUS_TYPED_GRAPH.json
python3 tools/session82/check_independent82.py
python3 tools/session82/write_session82.py
python3 tools/session82/verify_session82.py --tree HEAD
