# PR-DSTRAT-1 — structural stratification universe, comparator package and Σ_SM (AD-23)

Operation: `CCDRFinitePath.dstrat-orbits-80`, `CCDRFinitePath.sigma-sm-80`; tasks: T4668, T4676, T4677, T4678, T4679, T4680, T4681, T4682, T4683, T4684, T4685, T4686, T4687, T4688, T4689, T4690, T4698, T4699, T4700, T4701, T4702.

Session 80 pre-registration (S80-PREREG, written before any Session 80 code or statistic; disclosure as in PR-SELP-1).

## Universe U80
* Complexes: finite simplicial 2-complexes; vertex links may be cycles, paths (boundary vertices), pinched links (disjoint unions of cycles/paths) or isolated points; **no bound on link size**. Labels: x_u ∈ W \ {0}.
* A1 (provisional, AD-25): labels pure and B(x_u, x_w) = 0 on every edge, hence q ≡ 0 on every simplex span.
* Vertex datum: (x_v, S_v), S_v = span(x_v, x_u : u ~ v). Stratum = orbit type of ([x_v], S_v) under K = Spin(10) × U(1); complex orbit dimensions use the complexified Lie algebra so(10)_C (scalars act trivially on projective data).
* Discrete invariants: star rank r = dim S_v; purity of S_v (q|S_v ≡ 0 or not); link type and size. Continuous moduli: any family of non-conjugate (x_v, S_v) with fixed discrete invariants.

## Completeness criterion (fixed before evaluation)
For the variety F_k of pure k-dimensional subspaces (and the variety of pairs ([p], S) with p ∈ S pure): if at every torus-fixed point the complex orbit dimension equals the Zariski tangent dimension, then F_k is a finite disjoint union of closed orbits, one per Weyl-group orbit of torus-fixed points (closed orbits contain torus-fixed points by Borel's fixed-point theorem; two torus-fixed points in one G-orbit are N(T)-conjugate). If the equality fails anywhere, the classification is reported PARTIAL with the failing points.

For non-pure star spans, the endpoint is fixed in advance as one of: (1) finite classification (needs a proof), (2) parameterised schema with explicit discrete invariants and computed moduli dimensions, (3) a scoped classification on a declared bounded class (torus-stable spans of weight vectors) plus an exact statement for the remainder. A finite list of representatives is never reported as a classification of unbounded links or continuous moduli.

## Comparator package (frozen) and Σ_SM
The comparator package Π(p, S) of a stratum is the tuple of: (P1) dim_R Stab_k([p], S); (P2) dim of its centre; (P3) dim of its derived algebra; (P4) dim End_h(W) (commutant); (P5) dim Hom_h(W, W*) (0 = chiral); (P6) anomaly flag (Tr_W X = Tr_W X^3 = 0 on h); (P7) h is K-conjugate to g'' (the stabiliser of the Session 79 line representative, computed by the S79 builders, never typed in). The registered SM structural package Π_SM is Π(e1, l) evaluated by the same code. Joint package equality = equality of all seven fields. The S1–S11 components of the operative STRUCT gate are evaluated on Σ_SM only through the existing Session 79 operations; they are not re-typed.

Σ_SM = { strata of U80 with Π = Π_SM }. Uniqueness question: is Σ_SM a single K-orbit type of ([p], S) (up to the equivalence "same K-orbit")?

Individual package fields are recorded on every stratum; a field shared with non-line strata is reported as shared and is never suppressed.

## Competing outcomes
* DS-a: pure strata finitely classified (criterion met) / DS-b: criterion fails somewhere (PARTIAL).
* SM-a: Σ_SM is one orbit type / SM-b: several / SM-c: empty / SM-d: scoped-underdetermined.
