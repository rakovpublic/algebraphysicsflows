# PR-SH-1

Operation: `CCDRFinitePath.ejp-spectral-action-73`; tasks: T3541, T3544, T3545, T3546, T3547, T3548, T3549, T3550.

Session 73 pre-registration (prompt section 0.8, two-commit protocol). Registered in commit 1 ("prereg: ...") before any evaluation of the selection
outcome. Infrastructure computed before this file (disclosed): carriers, Peirce projectors, the frame/quadrangle (e1, e2, v, w) with e2, v in V1(e1),
w in V0(e1), the k-invariant hermitian form on A0, and so(10)-invariance of the native trilinear Phi (0 defects). No value of the functional below on
competing configurations was computed before registration. This file is never edited after its result is known.
Operator: D_EJP on H_F = W (+) W* (+) A0* (x) C^2 (dims 16 + 16 + 20), self-adjoint for the forms (gram on W, gram^-1 on W*, HA^-1 on A0*),
with off-diagonal blocks from the unique so(10) trilinear Phi(x, y, a) = T((X x Y) o A) (Freudenthal cross product in the complexified Albert algebra):
Y_h : W -> W*, (Y_h x)(y) = Phi(x, y, h) (Higgs h in A0); T_{s_k} : W -> A0*, (T_s x)(a) = Phi(x, s, a) (selector s_k in W, k = 1, 2);
D = [[0, Y_h^dag, T_1^dag, T_2^dag], [Y_h, 0, 0, 0], [T_1, 0, 0, 0], [T_2, 0, 0, 0]] (W* and A0* blocks are the V- side; grading +1 on W, -1 on the rest).
Functional: spectral action Tr f(D^2 / Lambda^2) = f4 Lambda^4 Tr 1 - f2 Lambda^2 Tr D^2 + (f0 / 2) Tr D^4 + O(Lambda^-2) with
f0, f2, f4 > 0 natively (f >= 0); magnitudes free. With M = Y^dag Y + T1^dag T1 + T2^dag T2 on W: Tr D^2 = 2 Tr M, Tr D^4 = Tr M^2 + Tr N^2 = 2 Tr M^2 (N = D^2 on the
V- side, Tr N^2 = Tr M^2); all signs below are read from these exact traces.
Relation data (X21 SHARED): the relation term R(s1, s2) = Tr(T_1^dag T_1 T_2^dag T_2) enters Tr D^4 with coefficient +4 (so +2 f0 > 0 in the action): the
induced potential prefers the pair relation minimising P_SH(e1, y) = Tr(T_{e1}^dag T_{e1} T_y^dag T_y) over the unit rank-one orbit square
y(c1, s1, c2, s2) = c1 c2 e1 + s1 c2 e2 + c1 s2 v + s2 s1 w (corners: e1 identical, e2 and v colinear, w orthogonal).
Tie-break: NATIVELY_SELECTED (SHARED) iff the argmin over the square lies on one relation class (corner type) strictly; if V1 and V0 corners tie,
UNDERDETERMINED with boundary. Variants: none (the coefficient sign is fixed by f0 > 0).
Further induced signs (exact): c (single-field quartic Tr((T_s^dag T_s)^2) relative to (Tr T_s^dag T_s)^2 at e1 vs a generic single-field point),
I3-type coefficient = the relation term above, Higgs mu^2(h) = -2 f2 Lambda^2 ||Y_h||^2 + f0 Tr(Y_h^dag Y_h (T1^dag T1 + T2^dag T2)) (F8 method: sign in
the domain Lambda^2 > f0 m_max / (2 f2 y_min)), vacuum orientation from the quartic Tr((Y_h^dag Y_h)^2) / ||Y_h||^4 on doublet vs triplet directions
(the smaller ratio is preferred for a negative mu^2 with positive quartic).
Exact computation: exact matrices over Q(i); polynomial traces evaluated on rational points of the square (grid t in {0, 1/4, 1/3, 1/2, 2/3, 3/4, 1}
for both angles) and on the corners.
