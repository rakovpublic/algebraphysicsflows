#!/bin/sh
# Session 74 (T3793): standalone P1 stack run (not under Maven/surefire). Session 73 stack + the Block G entries (p1BridgeExt74 = PR-P1-BR2 over
# Q(i, sqrt 3); p1Boundary74 = relative Kaehler-Dirac indices). Cache keyed by (op, input); --fresh recomputes every entry; results are compared
# with the Session 73 manifest (REPRODUCED / MISMATCH / NEW). Budget 1800 s.
# Usage: tools/session74/run_p1_stack.sh <classpath-of-log4j-jars> [classes-dir (default groupimp/target/classes)]
set -e
E=docs/audit/evidence/session74
C=${2:-groupimp/target/classes}
java -Xmx6g -cp "$C:$1" mathematics.topology.Session74P1 $E/p1_stack_cache 1800 docs/audit/evidence/session73/p1_stack_cache/manifest.tsv --fresh
