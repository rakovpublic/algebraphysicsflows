# PR-MAXISO-1 — star-level criterion (X): every star in the maximal non-constant isotropy stratum (X-MAXISO.P7)

Operation: `CCDRFinitePath.maxiso-fold-78`; tasks: T4341, T4342, T4347.

Session 78 pre-registration (prompt section 0.9: S78-PREREG commit, strict ancestor of every result commit; first parent f4cdfe22 = live public HEAD, second parent cd82deed = verified Session 77 bundle tip). Written before any Session 78 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids. Infrastructure known before registration (disclosed): Session 69-77 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10)+u(1) (46), so(10) (45), g'' (12), Stab_k(p) (13), frame e1, e2 (q-colinear weight pair), f1, A0 = C^10, q (covector-valued, S77), Phi, real structure c, S77 isotropy strata, S77 composite connection and carriers, S77 6Y lattice), the audit findings L1-L10 of the S77 audit, and the expectations written in the prompt. Toolchain probes only reproduced previously certified facts. Provenance (section 0.10): each principle is a test hypothesis and not a native constraint. AD-13 structural mode applies.

## Definitions (fixed before computation)
- A star datum is the centre projective label [c] and the set of neighbour projective labels. Two conventions are preregistered and both are evaluated:
  - X-L (S77 convention): isotropy = Stab_k(c as a vector, the set of lines span(c, n)). Neighbour points enter only through the lines they span.
  - X-P (point convention): isotropy = Stab_k(projective centre and every projective neighbour label).
- Order: real dimension of the stabiliser in k (46). Conjugacy-class inclusion is reported only where it follows from the dimension and an explicit containment.
- Non-constant star = at least one neighbour label projectively distinct from the centre.
- X-MAXISO-a: every star is non-constant and in the maximal stratum. X-MAXISO-b: every star is constant or in the maximal non-constant stratum.
- Domain: all star label sets over the 1+1-strip star shapes with neighbour labels from {e1, points on two or three lines through e1 including h-orthogonal and non-orthogonal points}; and the general proof over all pure labels.
- Lines variety (T4341, T4347): orbit of [l] under k; single-orbit test via orbit dimension = real dimension of the variety of isotropic 3-planes OG(3,10) (30).

## Competing outcomes
- MX-1: X-MAXISO => A3 (under X-L and/or X-P) / MX-2: it admits a multi-line type / MX-3: it is strictly stronger than A3 (it also restricts point positions on the line).
- The admitted star types are enumerated exactly (one neighbour; two distinct neighbours on one line, orthogonal or not; equal-label degeneracies; cone plane; multi-line).
- OI-1: lines form one K-orbit (ORBIT_INVARIANT (i) holds) / OI-2: several orbits. MICHEL_CRITICAL, ORBIT_INVARIANT and NATIVELY_SELECTED are recorded separately.
- Look-elsewhere disclosure: criterion X was one of three S77 criteria (X, Michel M, principal P) and the only one reported to select the one-line type. Adoption stays NONE (AD-15 NO).
