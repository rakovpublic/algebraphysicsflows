# PR-NDIST-1 — A1 + N-DIST => A3 in full W, with the competing pure-plane outcome

Operation: `CCDRFinitePath.pure-subspaces-79`; tasks: T4506, T4507, T4508, T4509, T4518, T4519, T4520.

Session 79 pre-registration (prompt section 0.9: S79-PREREG commit, strict ancestor of every result commit; first parent a9c0ceb5 = live public HEAD, second parent 92b6ccbb = verified Session 78 bundle tip). Written before any Session 79 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids (errata). Infrastructure known before registration (disclosed): Session 69-78 objects (W = C^16 bi-Cayley Peirce-1/2 triple with the covector-valued quadratic q / polarisation B, k = so(10)+u(1) (46), A0 = C^10, frame e1, e2, l = span(e1, e2), g'' (12), the S77 6Y lattice, the S78 normal carrier N_e, the S78 Whitney transport), the external Session 78 audit findings M1-M10 and the expectations and competing outcomes written in the prompt (including the prompt's statement that full-W pure planes are a concrete competing outcome). Provenance (section 0.10): each principle is a test hypothesis, not a native constraint. AD-13 structural mode applies.

## Definitions
- W = repository C^16 with the covector-valued quadratic Q(x) = q(x, x) (all 10 components) and polarisation B(x, y) = q(x, y), Q(x) = B(x, x). Pure cone C = {x != 0 : Q(x) = 0} (all components).
- A1 (S77): labels pure, complete edge B-admissibility (B(x_u, x_v) = 0 on every edge) and X23a affine interpolation pure on every simplex. Polarisation identity Q(sum l_i x_i) = sum l_i^2 Q(x_i) + 2 sum_{i<j} l_i l_j B(x_i, x_j) (proved per component).
- N-DIST: adjacent labels projectively distinct. A3: every closed vertex star spans at most one projective line (rank <= 2).
- Linear subspace U of W lies in the cone iff B|UxU = 0 (polarisation).
## Competing outcomes
- ND-a (implication): every A1 + N-DIST configuration on every admissible complex satisfies A3 in full W (proof over all pure linear subspaces).
- ND-b (pure-plane countermodel): a projective plane P(U) through [e1], dim U = 3, B|UxU = 0, exists in the repository W; three (or more) pairwise projectively distinct labels from U give an A1 + N-DIST configuration whose vertex star spans more than one line. Then A1 + N-DIST does not imply A3; the weakest additional condition is reported and PR-TS-1 classified.
- Classification of pure linear subspaces through [e1] (lines / planes / maximal) by exact certificate (weight-clique enumeration + Borel fixed-point completeness argument); literature identification (Cartan/Chevalley spinor variety OG(5,10)) is a cross-check only.
- Scope: triangles, higher simplices, boundary stars, isolated vertices, links not face-connected; reduced five-label results keep their scope.
