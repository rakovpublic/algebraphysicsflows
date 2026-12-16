# PR-P7-2

Operation: `CCDRFinitePath.pair-selection-p7-73`; tasks: T3519, T3520, T3536.

Session 73 pre-registration (prompt section 0.8, two-commit protocol). Registered in commit 1 ("prereg: ...") before any evaluation of the selection
outcome. Infrastructure computed before this file (disclosed): carriers, Peirce projectors, the frame/quadrangle (e1, e2, v, w) with e2, v in V1(e1),
w in V0(e1), the k-invariant hermitian form on A0, and so(10)-invariance of the native trilinear Phi (0 defects). No value of the functional below on
competing configurations was computed before registration. This file is never edited after its result is known.
Functional: S_P7 = beta * sum_{edges (i,j)} tau_A(x_i, x_j), tau_A(x, y) = |G(x, y)|^2 / (G(x, x) G(y, y)), G = trace form (gram) of the bi-Cayley triple.
This is the W-valued analogue of the Session 70 CDT selector S = beta sum T(e_v o e_w) (for rank-one idempotents T(e o f) is the squared overlap).
Carrier: bosonic W-valued vertex field on the 1+1 CDT strips (Session70CausalEJP.Strip) [3,2], [3,3], [4,3]; labels Omega = {e1, e2, v, w}
(unit rank-one tripotents forming the quadrangle; e1 _|_ w, e2 _|_ v, all other pairs colinear).
Coefficient provenance: beta = +1 and beta = -1 (Session 70/71: sign of beta not native); tau_A >= 0. Peirce orthogonality (structural, known):
G(x, y) depends only on the V2(x) component of y, so the coefficient of the V1 and of the V0 Peirce norm in tau_A is identically 0.
Relation data: relation of each edge in each minimiser: identical (V2), colinear (V1), orthogonal (V0).
Tie-break: X21 on P7 NATIVELY_SELECTED only if both signs of beta give minimisers whose non-identical edges all carry one relation; if the
functional cannot distinguish V1 from V0 (equal values) the verdict is NO_GO_SCOPED / UNDERDETERMINED with coefficient identically zero.
Exact computation: exhaustive enumeration of 4^n assignments (n = 6, 9, 12) with exact rational tau; minimum, #minimisers, relation counts on
edges of minimisers, orbit count under Aut(strip) x relabelings preserving the quadrangle (when #minimisers <= 200000).
