# PR-AX-1 — axiom reduction A1 versus X22 ∧ X23b (full vector-valued polarisation)

Operation: `CCDRFinitePath.polarisation-77`; tasks: T4166, T4178, T4184, T4287.

Session 77 pre-registration (prompt section 0.9: S77-PREREG commit, strict ancestor of every result commit; base d286177 with the verified Session 76 bundle tip 202e9853 merged as second parent). Written before any Session 77 implementation code exists and before any statistic below is evaluated; never edited after its result is known (revisions are new files with new ids). Infrastructure known before registration (disclosed): Session 69-76 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k (46), so(10) (45), g'' (12/13), e1, e2 colinear pure pair, f1 orthogonal, joint Peirce sectors of (e1, e2) with dims 2,3,3,6,1,1 (S69), A0 = C^10, q, Phi, the S75 every-edge theorem and star stabilisers, the S76 torsor data, commutant and Z6 kernel); toolchain/infrastructure probes reproduced only these previously certified facts. Provenance (section 0.10): every principle below is a test hypothesis, not a native constraint; AD-13 structural mode applies (no action, sign, minimiser, regulator or induced action).

## Objects (fixed before computation)
Q(x) = q(x, x) in C^10, the full 10-component quadratic map of Session74Cone (all components; no scalar proxy); B(x, y) = q(x, y) its symmetric polarisation (Q(x) = B(x, x)). Pure cone C = {x != 0 : Q(x) = 0}. X23a interpolant on a simplex with vertex labels x_0..x_k: f(lambda) = sum lambda_i x_i (barycentric, the repository affine Whitney 0-form extension). A1: Q(f(lambda)) = 0 for all lambda in the closed simplex, on every simplex. X22: Q(x_v) = 0 at every vertex. X23b: B(x_v, x_w) = 0 on every edge.

## Claims and competing outcomes
- C1 (identity): Q(sum lambda_i x_i) = sum lambda_i^2 Q(x_i) + 2 sum_{i<j} lambda_i lambda_j B(x_i, x_j), every component, every face dimension k = 1..4 (and every supported dimension of the repository complexes).
- C2 (converse): Q(f) = 0 on the whole simplex implies Q(x_i) = 0 and B(x_i, x_j) = 0 for all i, j (coefficient extraction of a quadratic form in lambda).
- Outcome AX-EQ: A1 <=> X22 ∧ X23b on complexes without isolated vertices; X22 is then redundant given X23b on edges (B(x, x) appears on no edge) or not — to be decided.
- Outcome AX-OBS: a face-level obstruction (some simplex with all edges admissible but an interior point outside C), or a counterexample to C2.
- Outcome AX-PART: equivalence only under extra hypotheses (stated exactly).
- Refinement (T4178): restriction of the same affine interpolant vs recomputation from new vertex values; A3 under one barycentric subdivision, including the Session 75 cone-plane caveat.
Falsification rule: a single exact counterexample refutes the corresponding claim. Stopping rule: exact rational arithmetic; no change of definitions after the result.
