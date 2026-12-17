# PR-XT-1 — X-TENSOR, chirality index and mass-bilinear classification

Operation: `CCDRFinitePath.xtensor-chirality-79`; tasks: T4586, T4587, T4588, T4589, T4591, T4594.

Session 79 pre-registration (prompt section 0.9: S79-PREREG commit, strict ancestor of every result commit; first parent a9c0ceb5 = live public HEAD, second parent 92b6ccbb = verified Session 78 bundle tip). Written before any Session 79 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids (errata). Infrastructure known before registration (disclosed): Session 69-78 objects (W = C^16 bi-Cayley Peirce-1/2 triple with the covector-valued quadratic q / polarisation B, k = so(10)+u(1) (46), A0 = C^10, frame e1, e2, l = span(e1, e2), g'' (12), the S77 6Y lattice, the S78 normal carrier N_e, the S78 Whitney transport), the external Session 78 audit findings M1-M10 and the expectations and competing outcomes written in the prompt (including the prompt's statement that full-W pure planes are a concrete competing outcome). Provenance (section 0.10): each principle is a test hypothesis, not a native constraint. AD-13 structural mode applies.

## Definitions
- X-TENSOR: matter field in S_L (x) W, Spin(1,3) x K acting as a commuting product; Grassmann; conjugate S_R (x) W*.
- Chiral index (left/right grading): ind = [W] - [W*] in the representation ring of g''; nonzero iff W is not isomorphic to W* as g''-module (exact character comparison).
- Invariant Lorentz mass bilinears: (S_L (x) W) x (S_L (x) W) -> C with epsilon contraction (antisymmetric on S_L) and Grassmann sign => internal tensor in Hom_g''(Sym^2 W, C). Compute its dimension, the rank of each invariant symmetric form, its radical, and its sector support.
## Competing outcomes
- MJ-a: Hom_g''(Sym^2 W, C) is nonzero, supported on a self-conjugate gauge-singlet sector (Majorana channel; rank reported) and the full multiplet admits no non-degenerate invariant mass form (rank < 16) / MJ-b: zero (no Majorana channel) / MJ-c: a non-degenerate invariant form exists (W vector-like).
- A rank-one singlet channel does not make W vector-like; blanket statements "W != W* forbids all mass bilinears" are tested and rejected if MJ-a holds.
- MAP-L: any embedding of Lorentz inside k fails to commute with g'' (centraliser obstruction, exact) / MAP-L0: a commuting embedding exists.
