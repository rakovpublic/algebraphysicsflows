#!/bin/sh
# Session 72 (T3305): standalone P1 stack run (not under Maven/surefire). Cache keyed by (op, input); --fresh recomputes every entry;
# results are compared with the Session 71 manifest (REPRODUCED / MISMATCH / NEW). Budget 1800 s.
# Usage: tools/session72/run_p1_stack.sh <classpath-of-log4j-jars>
set -e
E=docs/audit/evidence/session72
java -Xmx6g -cp "groupimp/target/classes:$1" mathematics.topology.Session72P1 $E/p1_stack_cache 1800 docs/audit/evidence/session71/p1_stack_cache/manifest.tsv --fresh
