# PR-LINE-2 — line constancy under A3 and the reduced configuration (line components plus point fields)

Operation: `CCDRFinitePath.line-constancy-78`; tasks: T4336, T4337, T4348, T4349, T4350.

Session 78 pre-registration (prompt section 0.9: S78-PREREG commit, strict ancestor of every result commit; first parent f4cdfe22 = live public HEAD, second parent cd82deed = verified Session 77 bundle tip). Written before any Session 78 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids. Infrastructure known before registration (disclosed): Session 69-77 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10)+u(1) (46), so(10) (45), g'' (12), Stab_k(p) (13), frame e1, e2 (q-colinear weight pair), f1, A0 = C^10, q (covector-valued, S77), Phi, real structure c, S77 isotropy strata, S77 composite connection and carriers, S77 6Y lattice), the audit findings L1-L10 of the S77 audit, and the expectations written in the prompt. Toolchain probes only reproduced previously certified facts. Provenance (section 0.10): each principle is a test hypothesis and not a native constraint. AD-13 structural mode applies.

## Definitions (fixed before computation)
- Labels: x_v in W (vector representatives), projective labels [x_v] in P(W). Edge admissibility (A1 edge part, X23b): q(x_v, x_w) = 0 for every edge, with all labels pure (X22). This is the S77 theorem A1 <=> X22 + X23b (full vector-valued Q/B system, section 0.11).
- Relation used: **q-colinearity** (q(x, y) = 0, i.e. dim L_x cap L_y = 3, pure pencil). Jordan collinearity (Peirce y in V1(x) and x in V1(y)) is a separate, strictly stronger label (S77 T4167) and is NOT used by A3.
- A3 (star form): for every vertex v the projective labels of the closed star of v span at most one projective line through [x_v] (0-line constant stars allowed: variant A3-le1); variant A3-eq1 additionally forbids constant stars. Both are evaluated.
- Distinct-label graph G_d: vertices of the complex, edges = complex edges with [x_v] != [x_w].
- Enumeration domain: periodic 1+1 CDT strips [T, L] in {[3,3], [4,3], [4,4], [5,4]} plus one size beyond ([5,5]) if feasible; alphabet = pure points on two transverse lines l1 = span(e1, e2), l2 = span(e1, y) through e1 (q(e2, y) != 0), with 3 points per line (e1, e2, e1+e2; y, e1+y), i.e. 5 labels.

## Competing outcomes
- LC-T: theorem holds: A3 + edge [x_v] != [x_w] => l_v = l_w; labels on each component of G_d lie on one line.
- LC-F: a counterexample exists (an A3 configuration with a distinct-label edge whose two stars use different lines).
- Degenerate edges: DG-0 (no A1+A3 configuration changes line across an equal-label edge) / DG-1 (line changes across equal-label edges occur; counted exactly).
- Residual admissibility on P(l): RA-T (every pair of points of a q-colinear line is q-colinear, so every P(l)-valued field is A1-admissible on faces inside l) / RA-F.
- Refinement: RF-T (barycentric subdivision with X23a midpoint labels preserves A1, A3 and line-component labels) / RF-F (A3 fails at new stars) / RF-C (conditional on degenerate-edge handling).

No outcome is preferred. A finite enumeration confirms; it is not a proof. The proof must use only the A3 relation (two distinct points determine one line).
