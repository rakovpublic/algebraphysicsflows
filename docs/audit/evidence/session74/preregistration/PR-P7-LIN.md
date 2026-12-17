# PR-P7-LIN

Operation: `CCDRFinitePath.line-in-cone-p7-74`; tasks: T3687, T3688, T3689, T3693.

Session 74 pre-registration (prompt section 0.8, two-commit protocol). Registered in commit 1 ("prereg: ...") before any evaluation of the selection
outcome; commit 1 contains only the principle files and the ledger. Base: 5878683 (Block A hygiene + gated Block B operations; no Block C-G code exists at
registration). Infrastructure known before this file (disclosed): the Session 69-73 carriers and frame (e1, e2 = colinear rank-one pair, f1 in V0(e1),
quadrangle v, w), k (46), Peirce (1, 10, 5), the native trilinear Phi and its so(10) invariance, the Block B outputs (Kaehler-Dirac, transports, CFS spin spaces).
Provenance (section 0.9): the line-in-cone idea was supplied by the external audit (G7) knowing that a point-plus-line stabiliser can give g; it carries
weight only where the path structure derives it. No value of the statistic below on competing configurations was computed before registration. This
file is never edited after its result is known.

Carrier (bosonic): P7 vertex labels x_v in W = C^16 (bi-Cayley triple, Session 70 rank-one idempotent labels) on the Session 70 strips [T, L] = [3, 2], [3, 3], [4, 3].
Rank-one cone (X22.P7): R1 = { x != 0 : {x, y, x} in C x for every y in W^- } (Jordan-pair rank one); T3681 must separately prove R1 = { q(x) = 0 } with q the
native symmetric map W x W -> C^10 read off the so(10)-invariant trilinear Phi (q(x, y)_r = Phi(x, y, u_r)).
Interpolation rules (X23a.P7), each evaluated separately:
  (W)  affine / Whitney: x(s) = (1 - s) x_v + s x_w on an edge, barycentric on a triangle;
  (G)  orbit-path (geodesic-type): x(s) = exp(s N) x_v with N in the complexified k (any path inside R1).
Cone preservation (X23b.P7): x(s) in R1 for every s in [0, 1] on every edge (variant A) and on every 2-simplex (variant B: every barycentric point).
Competing edge relations (classified up to K x C^*): identical (x_w in C^* x_v); colinear-decomposable (x_w in R1 \ C x_v, x_v + x_w rank one); orthogonal
(x_w in R1, x_v + x_w of Jordan rank 2); higher-rank combinations (x_v + x_w of rank > 2, e.g. rank-4 colinear); every other algebraically allowed type found.
Statistic: (i) for (W)+X23b and (G)+X23b, the set of admissible relations (exact criterion, proven symbolically from the t-expansion of q, checked on the finite
label alphabet A = the members of {e1, e2, f1, v, w, e1 + e2, e1 + v, e1 + f1, e2 + v} that lie in R1); (ii) the exact k-stabiliser of each admissible
point + edge datum under the conventions: exact point + projective line, exact point + exact second vector, projective point + projective line;
(iii) variant B triangles computed directly from the quadratic expansion on the 2-simplex (not inferred from edges); (iv) T3693 counts of label
assignments on the strips satisfying each constraint, with orbits under the strip automorphism group.
Verdict rule: "(rule) selects colinear-decomposable" iff its admissible non-identical relations are exactly the colinear-decomposable class; the
selection is NATIVE only if X22.P7 and the rule (X23a, X23b) are proven native in T3690/T3691; otherwise CONDITIONAL_ON[X22.P7, X23a.P7, X23b.P7].
Tie-break: none (constant / all-identical configurations are reported as admissible if they are).
