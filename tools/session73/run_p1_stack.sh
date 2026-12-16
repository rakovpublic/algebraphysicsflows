#!/bin/sh
# Session 73 (T3479): standalone P1 stack run (not under Maven/surefire). Session 72 stack + the Block B entries (face normalisation, route (b),
# relaxed/twisted first order, internal data, mu^2 domain, bridge, X7b). Cache keyed by (op, input); --fresh recomputes every entry; results are compared
# with the Session 72 manifest (REPRODUCED / MISMATCH / NEW). Budget 1800 s.
# Usage: tools/session73/run_p1_stack.sh <classpath-of-log4j-jars>
set -e
E=docs/audit/evidence/session73
java -Xmx6g -cp "groupimp/target/classes:$1" mathematics.topology.Session73P1 $E/p1_stack_cache 1800 docs/audit/evidence/session72/p1_stack_cache/manifest.tsv --fresh
