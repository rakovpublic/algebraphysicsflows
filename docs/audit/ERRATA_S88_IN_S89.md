# Errata to Session 88, recorded in Session 89 (F1–F6; T6195–T6197)

First written at preregistration (S89-PREREG, before any Session 89 result) and renumbered here to the prompt's F1–F6. Each entry quotes the Session 88 source
verbatim (`groupimp/src/main/java/mathematics/jordan/Session88Flow.java` at `session88` = 4d529a4d). `verify_session89.py` checks every quote against that file.
No Session 88 evidence file is edited. The Session 88 results stay as committed and are read with these corrections.

| F | Session 88 code or state (verbatim) | Defect | Session 89 replacement |
|---|---|---|---|
| F1 | `if (P.contains("NPU")) r.selRoute = "NPU"; else if (P.contains("MAX_INSTABILITY")) ...` (line 101); `return (o == 4 \|\| o == 8 \|\| o == 9) ? 0 : 1;` (line 151) | circular ablation: the route and the output class depend on atom names or output indices, not on constructions. This gave 576 cells and 0 CHANGED | `Session89Selection.ATOM_OBJECTS`: each atom is a role object (role, provenance, payload) frozen in PR-SEM89, and the flow dispatches on roles. `outputClass` is computed from runs, ablated runs and a reversal test of each output (`orientationSensitive`). Ablation re-executes the construction on the ablated object set |
| F2 | single-endpoint cut `g'' = l_c ∩ ker tr(P_1/2(e_x)·)`. In the flow, `r.y = nb.get(0)` (line 105) records no orientation | hidden orientation Z2 | LOCAL treats both endpoints symmetrically: the endpoint cuts [1:−5] and [5:−1] in (X_x, X_y), the reversal element T and the assignment tables of both orientations. The comparator compares the two orientations separately |
| F3 | `X_TENSOR` kept as a pool atom while `X_TENSOR^alg` was `DERIVED_OVER[I88]` | double count | AD-90 default: X_TENSOR^alg enters B89 through `R3.carrier.base` (empty premises, tag `UNIVERSAL_DERIVED_OVER[I88]`). Only `X_TENSOR_LORENTZ` stays in the pool. An S88-pool compatibility variant is kept |
| F4 | `int declared = P.contains("EXT_SEDS3") ? 3 : (P.contains("X_TENSOR_SECT") && P.contains("MULT_F_3") ? 3 : 0)` (line 108) | literal family count | the declared dimension is read from `PR-SEM89.declared_family_dimension` (the premise's own TARGET clause) through the FAMILY_DECL role object. The verifier runs a literal scan |
| F5 | `for (int v = 0; v < c.V.size() && r.ci < 0; v++) { ... r.y = nb.get(0); ... }` (line 105) | an example edge is selected after testing a premise | the selector route evaluates every oriented edge of every complex on which the selector object holds (64). The cascade route constructs edges from DF-WITT histories at all labels (81). Representative independence is certified over the whole route |
| F6 | S88 non-★ tasks PARTIALLY_PROVEN, OPEN packaging/SHA tasks, no Lean/Mathlib proof | unresolved delivery/formal work | Session 89 gives each task exactly one verdict. Lean is reported as CHECKED only if it actually ran (see FORMAL_CERTIFICATES_S89.md). CI is reported as CI_NOT_RUN |

The Session 88 terminal labels are unchanged: STRICT `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`, with the SPLIT_ALL alternative. However, the S88 hypercharge
table is a single-orientation table (F2) and must not be read as orientation independent.
