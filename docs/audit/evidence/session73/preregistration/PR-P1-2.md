# PR-P1-2

Operation: `CCDRFinitePath.p1-mu2-domain-73`; tasks: T3497.

Session 73 pre-registration (prompt section 0.8, two-commit protocol). Registered in commit 1 ("prereg: ...") before any evaluation of the selection
outcome. Infrastructure computed before this file (disclosed): carriers, Peirce projectors, the frame/quadrangle (e1, e2, v, w) with e2, v in V1(e1),
w in V0(e1), the k-invariant hermitian form on A0, and so(10)-invariance of the native trilinear Phi (0 defects). No value of the functional below on
competing configurations was computed before registration. This file is never edited after its result is known.
Functional: P1 spectral-action Higgs mass term mu^2(H) = f0 e(H) - 2 f2 Lambda^2 a(H) on the Session 73 fluctuation space Y (dim 4,
p1-internal-73), with a(H) = Tr(H^2)-type Yukawa trace and e(H) the quartic-order trace, both from the Session 60/72 P1 data ([5,3/4]).
Carrier: P1 internal triple (A_F, H = e+ H, D0, Y) at face 5, alpha = 3/4.
Coefficient provenance: f0 = f(0) > 0, f2 = int_0^oo f(u) u du > 0 for any f >= 0 not identically zero (native positivity); magnitudes free.
Relation data: the trace inequality e <= C_Y ||D0||^2 a with C_Y the largest generalised eigenvalue of the pencil (m, a) on Y (T3496, computed C_Y = 6).
Claim tested: mu^2(H) < 0 for every H != 0 in Y whenever Lambda^2 > C_Y f0 ||D0||^2 / (2 f2) (expansion domain Lambda >> ||D_F||).
Tie-break: none needed (sign statement). Outcome NATIVE_DOMAIN_SCOPED if the inequality holds on all of Y; FALSIFIED if some H gives mu^2 >= 0 inside the domain.
Exact computation: (i) symbolic: mu^2(H) <= (f0 C_Y ||D0||^2 - 2 f2 Lambda^2) a(H) with a(H) > 0; (ii) witnesses f = step cut-offs giving
(f0, f2) = (1, 1), (2, 1/2), (3/2, 3): evaluate mu^2 on a rational basis of Y and on D0 at Lambda^2 = threshold * (1 + 1/10) and at the threshold
(boundary: mu^2 = 0 exactly on the top generalised eigenspace, negative elsewhere); (iii) report the complement Lambda^2 <= threshold as outside the domain (no claim).
