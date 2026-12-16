# PR-P9-2

Operation: `CCDRFinitePath.pair-selection-p9-73`; tasks: T3523, T3524, T3536.

Session 73 pre-registration (prompt section 0.8, two-commit protocol). Registered in commit 1 ("prereg: ...") before any evaluation of the selection
outcome. Infrastructure computed before this file (disclosed): carriers, Peirce projectors, the frame/quadrangle (e1, e2, v, w) with e2, v in V1(e1),
w in V0(e1), the k-invariant hermitian form on A0, and so(10)-invariance of the native trilinear Phi (0 defects). No value of the functional below on
competing configurations was computed before registration. This file is never edited after its result is known.
Functional: S_P9 = sum_{i != j} L_A(x_i, x_j), L_A = tau_A^2 / 2, the Session 70 CFS-type Lagrangian of the rank-one closed chain (spectrum {tau, 0, ...}).
Carrier: finite CFS configurations of N = 2, 3, 4 frame points with W-valued frame data in Omega = {e1, e2, v, w}; and the N = 2 continuum
y(c1, s1, c2, s2) on the pair square (rational points c = (1 - t^2)/(1 + t^2), s = 2t/(1 + t^2), t in {0, 1/4, 1/3, 1/2, 2/3, 3/4, 1}).
Coefficient provenance: CFS Lagrangian positivity (L >= 0), no free coefficient. Relation data and tie-break as PR-P7-2; the CFS action has no sign
choice, so NATIVELY_SELECTED iff the minimisers' distinct pairs carry one relation; if V1 and V0 give equal values, UNDERDETERMINED with coefficient 0.
Exact computation: exhaustive over 4^N (N = 2, 3, 4) assignments with the constraint that the frame points are pairwise distinct labels
(a CFS configuration of N distinct points); minimum, minimisers, relation types; continuum: min over the rational grid with the corner values.
