# PR-FOLD-1 — X27.FOLD.P7 "one fold address per reduction step" and the Synthesis correspondence dictionary

Operation: `CCDRFinitePath.maxiso-fold-78`; tasks: T4343, T4344, T4359.

Session 78 pre-registration (prompt section 0.9: S78-PREREG commit, strict ancestor of every result commit; first parent f4cdfe22 = live public HEAD, second parent cd82deed = verified Session 77 bundle tip). Written before any Session 78 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids. Infrastructure known before registration (disclosed): Session 69-77 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10)+u(1) (46), so(10) (45), g'' (12), Stab_k(p) (13), frame e1, e2 (q-colinear weight pair), f1, A0 = C^10, q (covector-valued, S77), Phi, real structure c, S77 isotropy strata, S77 composite connection and carriers, S77 6Y lattice), the audit findings L1-L10 of the S77 audit, and the expectations written in the prompt. Toolchain probes only reproduced previously certified facts. Provenance (section 0.10): each principle is a test hypothesis and not a native constraint. AD-13 structural mode applies.

## Definition of X27.FOLD (fixed before evaluation)
Per vertex v, a unit direction n_v in a specified imaginary-unit sphere S, with orientation epsilon_v in {±1}. No compatibility with neighbour labels is part of X27.FOLD. Adding "the star labels lie on the line determined by n_c" would restate A3, which is target-shaped. Three candidate spaces, evaluated separately:
- F-S2: the unit sphere of the moving su(2)_R of a given line (defined only once a line is given).
- F-S6: the unit sphere of Im(O) in the repository Albert model (requires the frame E22 / X10 and an identification of R^9 = R + O).
- F-S9: the unit sphere of the native real form of A0 (real unit n with c n = n).

For each candidate decide: (a) native (supplied by a k-invariant or otherwise non-target object) or not; (b) implies A3 / supplies point data only / supplies line data only / implies nothing about lines. The computational test is fixed-point analysis: does Stab_k(n) fix a line or a point?

## Competing outcomes
- FD-A3 (implies A3) / FD-PT (point data only) / FD-LN (line data only) / FD-0 (nothing). Native: FN-Y / FN-N.

## Correspondence dictionary (AD-17, label only)
point <-> Im(H)_R / su(2)_R unit; line <-> (sigma, Im(O) unit); orientation epsilon <-> which so(4) ideal is broken. The algebraic parts are proved independently in PR-OCT-1 (ID / OUT outcomes). Every dictionary edge is a `CORRESPONDENCE` edge and never feeds STRUCT. The hard core is not reinterpreted.
