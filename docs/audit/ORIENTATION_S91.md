# ORIENTATION_S91 — non-vacuous overlaps, centre transport, monodromy, FLIP_INNER (T6621–T6640)

| overlap notion | count |
|---|---|
| oriented-edge pairs sharing a vertex | 1400 |
| line-graph pairs | 350 |
| star intersections (distance <= 2) | 177 |
| transport overlaps | 700 |
| charts | 258 |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6621 | ★ | PROVEN | FINITE_COMPUTATION | OVERLAPS_NON_EMPTY[1400 oriented-edge pairs, 177 star intersections, 700 transport, 258 charts] |
| T6622 | ★ | PROVEN | FINITE_COMPUTATION | CENTRE_TRANSPORT_CONSISTENT[258 traversals; carries no sign] |
| T6623 | ★ | NOT_DERIVED | FINITE_COMPUTATION | NO_ORIENTATION_DATUM[T_yx T_xy scalar on 129/129; transition sign undefined] |
| T6624 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | MONODROMY[SAME_ROLE: Z2 on 94/94 triangles, 58/65 odd fundamental cycles; ALTERNATING undefined at 58 vertices of degree >= 3; TRANSPORT undefined] |
| T6625 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[SRC 14 = SAME_ROLE non-bipartite complexes; HT 13 = ALTERNATING with degree >= 3; map: identical constraint systems] |
| T6626 | ★ | BLOCKED | FINITE_COMPUTATION | BLOCKED_WITH_EXACT_REASON[81/73 not explained: transport carries no orientation; earlier explanation not re-derivable] |
| T6627 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | CHIRALITY_FAILURES[SAME_ROLE 14 complexes, ALTERNATING 13 complexes over 350 overlaps] |
| T6628 | ★ | PROVEN | FINITE_COMPUTATION | FLIP_INNER[Spin(10) ambient]: rho(tau) swaps L_x, L_y (10/10), involution (10/10), not in the edge Levi |
| T6629 | ★ | PROVEN | THEOREM | FLIP_NOT_IN_HOLONOMY[ambient Spin(10) only; not in star stabiliser or native holonomy] |
| T6630 |  | CONDITIONAL | DECLARED | REPRODUCED[S90 typed classifier 129 / 258]; LOCAL CONDITIONAL[orientation DECLARED] |
| T6631 |  | NOT_DERIVED | FINITE_COMPUTATION | NOT_DERIVED[orientation_assignment per trivialisation: 258 trivialisations, 350 overlaps; native section absent] |
| T6632 |  | CONDITIONAL | DECLARED | DECLARED[ORIENT provenance unchanged] |
| T6633 |  | PROVEN | EXTERNAL_COMPARATOR | CITED[S83 T5215: one-fold star, first fold fixed] |
| T6634 |  | PROVEN | FINITE_COMPUTATION | PROVEN[reversal normalises {L_x, L_y} on 10/10; ambient Spin(10), not a derived gauge action] |
| T6635 |  | NOT_DERIVED | FINITE_COMPUTATION | NOT_DERIVED[star-induced orientation: Pi-fixed lines 2 (CX-PL v0), 1 (PENCIL v0); the order of a fixed pair is a convention] |
| T6636 |  | NOT_DERIVED | FINITE_COMPUTATION | NOT_DERIVED[cascade order orientation inconsistent on overlaps (81/73)] |
| T6637 |  | PROVEN | THEOREM | PROVEN[Lean Lean (version 4.15.0 core: fock_twisted, b1_edge_graph in formal/session91/S91Certificates.lean] |
| T6638 |  | PROVEN | FINITE_COMPUTATION | UNCHANGED[six quantities] |
| T6639 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | MONODROMY_OBSTRUCTED[Z2] (SAME_ROLE; non-vacuous overlaps; ALTERNATING undefined; transport carries no orientation) |
