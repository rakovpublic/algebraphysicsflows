# Session54 independent verification coverage

Controls: `tools/task1271_plus_controls.py`, tests `tools/test_task1271_plus_independent.py` (20 tests). Independence levels:

- **FULL** — object rebuilt from first principles, nothing read from Java.
- **OPERATOR-LEVEL** — reads Java-built operators from `groupimp/src/test/resources/mathematics/session54_p1_operators.txt` (operators only; freshness enforced by `Task1271PlusSession54Test.t1283`), recomputes every derived quantity.
- **RECORD-LEVEL** — reads canonical records (JSON) and Java source text, recomputes metrics.
- **CROSS-CHECK ONLY** — no separate calculation in Session54.

| Result | Level | What is recomputed | Shared with Java |
|---|---|---|---|
| W_p, W_±, A e closures, colour/commutants, left H (T1275/T1279) | FULL | own Cayley–Dickson O, own C⊗H⊗O, own derivation solve, exact ranks | conventions only (l = e4, j_H weak bit) |
| historical 16-span semantics (T1276) | FULL | H16 from its definition, closures, invariance, intersections | definition of H16 |
| bridge closed forms and field quantifiers (T1277) | FULL | sympy product identities, square classes over Q and Q(√d) | closed forms as published |
| intersection method (T1278) | method control | own B1x = B2y kernel, Grassmann identity on random subspaces | none (Java covered by JUnit) |
| spectrum blocks (T1281) | OPERATOR-LEVEL | primary decomposition via exact characteristic polynomials | operators |
| anomaly tensors, 455 + gravitational (T1283) | OPERATOR-LEVEL | all symmetric traces | operators (supersedes the copied-table S53 control) |
| S relations, odd words ≤ 5 (T1282/T1284) | OPERATOR-LEVEL | commutators, 651 traces | operators |
| Higgs on full SA space (T1295) | OPERATOR-LEVEL | SA kernel, Clifford relations, sympy trace polynomials, V(ρ), S53 ray coefficients | operators, form h |
| equivariant index (T1290) | FULL | exact cyclotomic projections and Atiyah–Bott sums | none (supersedes the floating S53 control) |
| radion stationary points (T1287) | FULL (classification); constants 19/−105 from Java | exact sympy | spectral constants |
| torus λ1 enclosure (T1293) | FULL | rational π and cosine bounds; numpy Laplacian check | none |
| 2D CDT slice (T1292) | FULL (numerical) | kernel and eigenvector at L = 600/1200 | kernel formula |
| cascade (T1289) | FULL (re-implementation of the specified model) | permutations | model definition |
| P1 DAG (T1298) | RECORD-LEVEL | acyclicity, chain, counts, exhaustive min cut, ancestors | edge list (parsed from source), statuses (JSON record) |
| KK generalized identity (T1285) | CROSS-CHECK ONLY | — | Session52 sympy KK family; no new control |
| weak graph (T1280), BV (T1294), couplings (T1296) | CROSS-CHECK ONLY | — | JUnit flows |

Runtime: 20 tests in about 128-138 s (single module).
