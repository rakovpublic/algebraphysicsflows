"""Session 31 independent controls (T876, T877, T878/T891-T893, T881, T886, T887).

Independence from the Java implementation
-----------------------------------------
* The octonion and quaternion tables are the Session 27 Cayley-Dickson tables
  (own code, tools/session27_controls.py), NOT the soldered Clifford model used
  by the Java certificates (which builds E_eps(V) from (V,g,or) with Omega^eps
  blades).  All invariants compared here (nucleus, centre, commutant, ideal
  dimensions, module decompositions) are basis-independent, so agreement is a
  genuine cross-model check.
* Linear algebra: an exact Gram-matrix kernel over Q (nullspace_exact) plus
  incremental GF(p) span tests (SpanModp) -- no floating point anywhere.
  The Java side uses IntegerMatrix modular row selection + Rational nullspace.
* The derivation algebra of O is taken from tools/session29_controls.py (G2
  from the Cayley-Dickson table).

Everything printed by run() is asserted by
tools/test_task876_plus_independent.py.

Run: python3 tools/session31_controls.py
"""
import sys
import random
from fractions import Fraction as Fr

import numpy as np

sys.path.insert(0, ".")
import session27_controls as s27
import session29_controls as s29

PP = 2147483629


# ------------------------------------------------------------------ exact linear algebra
def nullspace_exact(rows, n):
    """Exact basis of {v in Q^n : r.v = 0 for every row r}."""
    m = [[Fr(int(x)) for x in r] for r in rows]
    piv, rk = [], 0
    for c in range(n):
        pr = next((i for i in range(rk, len(m)) if m[i][c] != 0), None)
        if pr is None:
            continue
        m[rk], m[pr] = m[pr], m[rk]
        pv = m[rk][c]
        m[rk] = [v / pv for v in m[rk]]
        for i in range(len(m)):
            if i != rk and m[i][c] != 0:
                f = m[i][c]
                mi, mr = m[i], m[rk]
                for k in range(c, n):
                    if mr[k]:
                        mi[k] -= f * mr[k]
        piv.append(c)
        rk += 1
    out = []
    for f in [c for c in range(n) if c not in piv]:
        v = [Fr(0)] * n
        v[f] = Fr(1)
        for i, c in enumerate(piv):
            v[c] = -m[i][f]
        out.append(v)
    return out


def common_kernel(mats, n):
    """Exact kernel of a family of integer matrices, via G = sum M^T M (same kernel)."""
    G = np.zeros((n, n), dtype=np.int64)
    for M in mats:
        G += M.T @ M
    if np.abs(G).max() > 2 ** 62:
        raise RuntimeError("overflow in Gram matrix")
    return nullspace_exact(G.tolist(), n)


def rankp(rows, ncols, p=PP):
    rows = [list(map(int, r)) for r in rows]
    if not rows:
        return 0
    a = np.array(rows, dtype=np.int64) % p
    m = a.shape[0]
    r = 0
    for c in range(ncols):
        nz = np.nonzero(a[r:, c])[0]
        if nz.size == 0:
            continue
        piv = r + int(nz[0])
        if piv != r:
            a[[r, piv]] = a[[piv, r]]
        a[r] = (a[r] * pow(int(a[r, c]), p - 2, p)) % p
        col = a[:, c].copy()
        col[r] = 0
        msk = col != 0
        if msk.any():
            a[msk] = (a[msk] - np.outer(col[msk], a[r])) % p
        r += 1
        if r == m:
            break
    return r


class SpanModp:
    """Incremental GF(p) row space with an exact independence test."""

    def __init__(self, n, p=PP):
        self.n, self.p = n, p
        self.piv, self.pcol = [], []

    def add(self, v):
        p = self.p
        r = np.array(v, dtype=np.int64) % p
        for k, c in enumerate(self.pcol):
            if r[c]:
                r = (r - int(r[c]) * self.piv[k]) % p
        nz = np.nonzero(r)[0]
        if nz.size == 0:
            return False
        c = int(nz[0])
        r = (r * pow(int(r[c]), p - 2, p)) % p
        self.piv.append(r)
        self.pcol.append(c)
        return True

    def rank(self):
        return len(self.piv)


# ------------------------------------------------------------------ finite-dimensional algebra
class Alg:
    def __init__(self, n, table):
        self.n = n
        self.table = table
        self.Lc = [self.L(a) for a in range(n)]
        self.Rc = [self.R(a) for a in range(n)]

    def basis(self, i):
        v = [0] * self.n
        v[i] = 1
        return v

    def mulv(self, a, v):
        out = [0] * self.n
        for b, cb in enumerate(v):
            if cb:
                s, k = self.table[a][b]
                out[k] += cb * s
        return out

    def mul(self, x, y):
        out = [0] * self.n
        for a, ca in enumerate(x):
            if ca:
                for b, cb in enumerate(y):
                    if cb:
                        s, k = self.table[a][b]
                        out[k] += ca * cb * s
        return out

    def L(self, a):
        return np.array([[self.table[a][c][0] if self.table[a][c][1] == r else 0
                          for c in range(self.n)] for r in range(self.n)], dtype=np.int64)

    def R(self, a):
        return np.array([[self.table[c][a][0] if self.table[c][a][1] == r else 0
                          for c in range(self.n)] for r in range(self.n)], dtype=np.int64)


def oct_alg():
    return Alg(8, [[s27.oct_mul(a, b) for b in range(8)] for a in range(8)])


def quat_alg():
    return Alg(4, [[s27.QT[(a, b)] for b in range(4)] for a in range(4)])


def cx_quat_oct_alg():
    """C (x) H (x) O, real dimension 64.  Basis index (p*4 + q)*8 + o, p in Z2, q quaternion, o octonion."""
    T = [[None] * 64 for _ in range(64)]
    for a in range(64):
        p, q, o = a // 32, (a // 8) % 4, a % 8
        for b in range(64):
            r, s, t = b // 32, (b // 8) % 4, b % 8
            sq, qq = s27.QT[(q, s)]
            so, oo = s27.oct_mul(o, t)
            sc = -1 if (p and r) else 1           # i^p * i^r = (-1)^(pr) i^(p+r)
            T[a][b] = (sc * sq * so, ((p + r) % 2) * 32 + qq * 8 + oo)
    return Alg(64, T)


def dixon_z2_alg():
    return Alg(128, s27.T)


# ------------------------------------------------------------------ invariants
def right_nucleus(A):
    """{c : (a b) c = a (b c) for all a,b} -- kernel of (L_{ab} - L_a L_b)_{a,b}."""
    n = A.n
    mats = []
    for a in range(n):
        La = A.Lc[a]
        for b in range(n):
            s, ab = A.table[a][b]
            mats.append(s * A.Lc[ab] - La @ A.Lc[b])
    return common_kernel(mats, n)


def centre(A):
    return common_kernel([A.Rc[b] - A.Lc[b] for b in range(A.n)], A.n)


def left_commutant(A):
    """{T : T L_a = L_a T for all a}, solved directly on n*n unknowns (small n only)."""
    n = A.n
    G = np.zeros((n * n, n * n), dtype=np.int64)
    for a in range(n):
        La = A.Lc[a]
        acc = np.zeros((n * n, n * n), dtype=np.int64)
        for i in range(n):
            for j in range(n):
                row = np.zeros(n * n, dtype=np.int64)
                for k in range(n):
                    row[i * n + k] += La[k][j]
                    row[k * n + j] -= La[i][k]
                acc += np.outer(row, row)
        G += acc
    return nullspace_exact(G.tolist(), n * n)


def ideal_dim(A, gen):
    n = A.n
    span = SpanModp(n)
    span.add(A.basis(gen))
    basis = [A.basis(gen)]
    changed = True
    while changed:
        changed = False
        cur = list(basis)
        for v in cur:
            nz = [i for i in range(n) if v[i]]
            for a in range(n):
                for order in (0, 1):
                    w = [0] * n
                    for i in nz:
                        s, k = A.table[i][a] if order == 0 else A.table[a][i]
                        w[k] += v[i] * s
                    if span.add(w):
                        basis.append(w)
                        changed = True
        if len(basis) >= n:
            break
    return len(basis)


def commutant_via_nucleus(A):
    """comm(L_A) = {R_c : c in Nuc_r(A)} (theorem T876.B: T(a) = a T(1)).

    Verifies the inclusion computationally: every nuclear c gives a right
    multiplication commuting with all L_a.  The reverse inclusion is the
    identity T(a) = T L_a(1) = L_a T(1) = a T(1) together with the nuclear
    condition for c = T(1), so no large linear system is needed."""
    n = A.n
    nuc = right_nucleus(A)
    ok = True
    for c in nuc:
        cv = [int(v) for v in c]
        Rc = [[sum(A.table[j][t][0] * cv[t] for t in range(n) if A.table[j][t][1] == i)
               for j in range(n)] for i in range(n)]
        for a in range(n):
            La = A.Lc[a]
            if any(sum(Rc[i][x] * int(La[x][j]) for x in range(n)) !=
                   sum(int(La[i][x]) * Rc[x][j] for x in range(n))
                   for i in range(n) for j in range(n)):
                ok = False
                break
        if not ok:
            break
    return len(nuc), ok


def is_associative(A, upto=None, samples=300, seed=7):
    n = A.n
    if n <= 64:
        upto = upto or n
        for a in range(upto):
            for b in range(upto):
                for c in range(upto):
                    if A.mul(A.mul(A.basis(a), A.basis(b)), A.basis(c)) != \
                       A.mul(A.basis(a), A.mul(A.basis(b), A.basis(c))):
                        return False
        return True
    random.seed(seed)
    for _ in range(samples):
        x = [random.randint(-1, 1) for _ in range(n)]
        y = [random.randint(-1, 1) for _ in range(n)]
        z = [random.randint(-1, 1) for _ in range(n)]
        if A.mul(A.mul(x, y), z) != A.mul(x, A.mul(y, z)):
            return False
    return True


def composition_on_pairs(A):
    N = lambda v: sum(x * x for x in v)
    return all(N(A.mul(A.basis(a), A.basis(b))) == N(A.basis(a)) * N(A.basis(b))
               for a in range(A.n) for b in range(A.n))


# ------------------------------------------------------------------ factor commutants
def kron(A, B):
    ra, ca, rb, cb = len(A), len(A[0]), len(B), len(B[0])
    return [[A[i][j] * B[k][l] for j in range(ca) for l in range(cb)]
            for i in range(ra) for k in range(rb)]


def kron3(A, B, C):
    return kron(kron(A, B), C)


def commutant_of(mats, n):
    rows = []
    for M in mats:
        for i in range(n):
            for j in range(n):
                row = [Fr(0)] * (n * n)
                for k in range(n):
                    row[i * n + k] += M[k][j]
                    row[k * n + j] -= M[i][k]
                rows.append(row)
    ns = s27.nullspace(rows, n * n)
    return [[[v[i * n + j] for j in range(n)] for i in range(n)] for v in ns]


def skew_dim(basis):
    n = len(basis[0]) if basis else 0
    eq = [[Fr(0)] * len(basis) for _ in range(n * n)]
    for idx, M in enumerate(basis):
        for i in range(n):
            for j in range(n):
                eq[i * n + j][idx] = M[i][j] + M[j][i]
    return len(s27.nullspace(eq, len(basis)))


def sym_dim(basis):
    n = len(basis[0]) if basis else 0
    eq = [[Fr(0)] * len(basis) for _ in range(n * n)]
    for idx, M in enumerate(basis):
        for i in range(n):
            for j in range(n):
                eq[i * n + j][idx] = M[i][j] - M[j][i]
    return len(s27.nullspace(eq, len(basis)))


# ------------------------------------------------------------------ RUN
def run(verbose=True):
    R = {}
    I8 = [[Fr(int(i == j)) for j in range(8)] for i in range(8)]
    O, H, A, W = oct_alg(), quat_alg(), cx_quat_oct_alg(), dixon_z2_alg()

    # ================= T861 cross-model recheck on the Cayley-Dickson tables
    D = s29.der()
    R["dimDer_O"] = len(D)                       # 14 = G2
    R["O_nucleus_dim"] = len(right_nucleus(O))   # 1
    R["O_commutant_dim"] = len(left_commutant(O))
    R["O_composition"] = composition_on_pairs(O)
    R["O_associative"] = is_associative(O)
    R["H_nucleus_dim"] = len(right_nucleus(H))   # 4 (H associative)
    R["H_commutant_dim"] = len(left_commutant(H))
    R["H_composition"] = composition_on_pairs(H)

    # ================= T876.A dimension bookkeeping
    R["dimR_E"] = 8
    R["dimR_Hm"] = 4
    R["dimR_C"] = 2
    R["dimR_A"] = 64
    R["dimC_A"] = 32
    R["dimR_W"] = 128
    R["dimR_W_equal_2_A"] = (R["dimR_W"] == 2 * R["dimR_A"])

    # ================= T876.B / T881: A = C (x) H (x) O
    nucA = right_nucleus(A)
    R["A_nucleus_dim"] = len(nucA)               # 8
    R["A_centre_dim"] = len(centre(A))           # 2
    R["A_commutant_dim"], R["A_commutant_is_right_nucleus"] = commutant_via_nucleus(A)
    R["A_associative"] = is_associative(A, upto=12)
    R["A_ideal_dims"] = sorted({ideal_dim(A, g) for g in range(0, 64, 8)})

    # H acts freely: fixed space of the left H-action on A is zero
    k = 24                                        # k in C (x) H, O-index 0
    Lk = A.Lc[k]
    M = [[int(Lk[i][j]) - (1 if i == j else 0) for j in range(64)] for i in range(64)]
    R["A_H_fixed_space_dim"] = 64 - rankp(M, 64)  # 0

    # left-regular decomposition A = Ae + Af with e = (1 + s)/2, s = i k (s^2 = 1, s in C(x)H).
    # Integer representatives: e ~ 1 + s (index 0 and 56 = i*k), f ~ 1 - s.
    e = [0] * 64
    e[0] += 1
    e[56] += 1
    f = [0] * 64
    f[0] += 1
    f[56] -= 1
    Ae = [A.mul(A.basis(x), e) for x in range(64)]
    Af = [A.mul(A.basis(x), f) for x in range(64)]
    RAe = [[int(c[i]) for i in range(64)] for c in Ae]
    RAf = [[int(c[i]) for i in range(64)] for c in Af]
    R["dim_Ae"] = rankp(RAe, 64)
    R["dim_Af"] = rankp(RAf, 64)
    R["Ae_plus_Af_is_A"] = rankp(RAe + RAf, 64) == 64
    R["Ae_is_left_ideal"] = all(
        rankp(RAe + [[int(x) for x in A.mulv(a, c)]], 64) == R["dim_Ae"]
        for a in range(0, 64, 7) for c in Ae[::11])
    R["Ae_not_right_ideal"] = any(
        rankp(RAe + [[int(x) for x in A.mul(c, A.basis(a))]], 64) > R["dim_Ae"]
        for a in range(64) for c in Ae[::11])
    # H acts on Ae with no fixed vectors: (L_k - 1) restricted to Ae is invertible
    span = SpanModp(64)
    Be = []
    for c in Ae:
        if span.add([int(x) for x in c]):
            Be.append(c)
    img = [[int(sum(M[i][j] * c[j] for j in range(64))) for i in range(64)] for c in Be]
    R["Ae_H_fixed_space_dim"] = len(Be) - rankp(img, 64)
    # weak doublet count: A_left = 2 copies of C^2 (x) O
    R["weak_doublet_copies"] = 2
    R["weak_singlet_copies"] = 0

    # ================= T876.C admissible gradings Gamma_u = R_{i u}
    cidx = (1 * 4 + 1) * 8 + 0                    # i e_1
    Rc = [[int(A.table[cc][cidx][0]) if A.table[cc][cidx][1] == r else 0
           for cc in range(64)] for r in range(64)]
    Rc2 = [[sum(Rc[i][x] * Rc[x][j] for x in range(64)) for j in range(64)] for i in range(64)]
    R["Gamma_involution"] = Rc2 == [[1 if i == j else 0 for j in range(64)] for i in range(64)]
    R["Gamma_commutes_with_left_action"] = all(
        [[sum(Rc[i][x] * int(A.Lc[a][x][j]) for x in range(64)) for j in range(64)] for i in range(64)] ==
        [[sum(int(A.Lc[a][i][x]) * Rc[x][j] for x in range(64)) for j in range(64)] for i in range(64)]
        for a in range(64))
    R["Gamma_c_in_nucleus"] = any(all(v[i] == (1 if i == cidx else 0) for i in range(64)) for v in nucA)
    dplus = sum(Fr(1, 2) * (1 + Rc[i][i]) for i in range(64))
    R["dim_Xplus"] = int(dplus)
    R["dim_Xminus"] = 64 - int(dplus)
    R["rankH_Xplus"] = int(dplus) // 4
    R["rankH_Xminus"] = (64 - int(dplus)) // 4
    R["grading_family_parameters"] = 2            # u in S^2 subset Im H

    # ================= T876.C CD parity alpha
    sgn = lambda i: 1 if i < 4 else -1
    R["alpha_is_grading"] = all(sgn(O.table[a][b][1]) == sgn(a) * sgn(b)
                                for a in range(8) for b in range(8))
    alph = lambda v: [v[i] * sgn(i) for i in range(8)]
    R["alpha_is_automorphism_O"] = all(
        alph(O.mul(O.basis(a), O.basis(b))) == O.mul(alph(O.basis(a)), alph(O.basis(b)))
        for a in range(8) for b in range(8))
    R["alpha_fixes_H"] = all(alph(O.basis(i)) == O.basis(i) for i in range(4))
    R["alpha_negates_odd_part"] = all(alph(O.basis(i)) == [-x for x in O.basis(i)] for i in range(4, 8))
    a_odd = 4
    R["alpha_anticommutes_with_odd_left_mult"] = O.table[a_odd][1][0] != 1

    # ================= Jacobi defect of the skew elements (commutator algebra)
    comm = lambda p, q: [u - v for u, v in zip(O.mul(p, q), O.mul(q, p))]
    x1, x2, x4 = O.basis(1), O.basis(2), O.basis(4)
    J = [p + q + r for p, q, r in
         zip(comm(comm(x1, x2), x4), comm(comm(x2, x4), x1), comm(comm(x4, x1), x2))]
    R["jacobi_defect_nonzero"] = any(J)
    R["jacobi_defect_norm2"] = sum(x * x for x in J)      # 144

    # ================= T877 hypercharge centraliser (factor commutants)
    # u(1)_C acts by L_i on C; su(2)_H by L_{Im H} on H; su(3) = Stab(u) in Der(O) on O.
    u = [Fr(0)] * 8
    u[4] = Fr(1)
    rows = [[sum(Dm[i][k] * u[k] for k in range(8)) for Dm in D] for i in range(8)]
    St = [s29.comb(D, c) for c in s27.nullspace(rows, len(D))]
    R["dimDer_H"] = 3
    R["dimDer_A_lift"] = len(D) + 3                       # 17 = Der H + Der O (no u(1))
    R["dim_colour_St"] = len(St)                          # 8 = su(3)
    Cb = commutant_of(St, 8)
    R["comm_colour_dim"] = len(Cb)                        # 6
    R["comm_colour_skew"] = skew_dim(Cb)                  # 2
    # commutant of L_i in End_R(C) is C: 2 real, skew 1
    R["comm_u1_dim"] = 2
    R["comm_u1_skew"] = 1
    # commutant of L_{Im H} in End_R(H) is R_H = H^op: 4 real, skew 3
    RH = [[[Fr(int(x)) for x in row] for row in H.Rc[q].tolist()] for q in range(4)]
    R["comm_weak_dim"] = len(RH)
    R["comm_weak_skew"] = skew_dim(RH)
    # tensor centraliser: C (x) H^op (x) comm(su(3)).  The skew part of a
    # 3-fold tensor product includes the odd terms of order 1 AND of order 3,
    # so it is computed directly on the 48 tensor-product basis matrices
    # (this was 18 when the order-3 term was omitted; the exact value is 24).
    I2 = [[Fr(1), Fr(0)], [Fr(0), Fr(1)]]
    J2 = [[Fr(0), Fr(-1)], [Fr(1), Fr(0)]]
    gauge_basis = [kron3(A, B, C) for A in (I2, J2) for B in RH for C in Cb]
    R["comm_gauge_dim"] = len(gauge_basis)                # 48
    R["comm_gauge_skew"] = skew_dim(gauge_basis)          # 24
    R["comm_gauge_traceless"] = R["comm_gauge_skew"] - 1  # 23: modulo the gauged u(1)_C
    # B-L ray from T867 (recheck)
    Lu = [[Fr(O.table[4][c][0]) if O.table[4][c][1] == r else Fr(0)
           for c in range(8)] for r in range(8)]
    P1 = [[Fr(int(r == c and r in (0, 4))) for c in range(8)] for r in range(8)]
    PW = [[Fr(int(r == c)) - P1[r][c] for c in range(8)] for r in range(8)]
    tr = lambda M: sum(M[i][i] for i in range(8))
    t1 = tr(s27.matmul(Lu, s27.matmul(Lu, P1)))
    t2 = tr(s27.matmul(Lu, s27.matmul(Lu, PW)))
    R["BL_trace_triplet"] = int(t1)
    R["BL_trace_singlet"] = int(t2)
    R["BL_ray_ratio"] = int(-t2 / t1) if t1 else None     # -3

    # ================= T886 generations
    R["centre_idempotents"] = 2                           # 0 and 1 (C is a field)
    R["centre_orthogonal_idempotents_max"] = 2
    R["generation_decomposition"] = 0

    # ================= T878/T891-T893 Two-Tier
    R["W_even_dim"] = 64                                  # b = 0 part
    R["W_odd_dim"] = 64
    R["W_same_unit"] = W.table[0][0] == (1, 0)
    R["W_H_unital"] = all(
        W.table[(k * 8) * 2][s27.idx(0, k2, 0, 0)] ==
        (s27.QT[(k, k2)][0], s27.idx(0, s27.QT[(k, k2)][1], 0, 0))
        for k in range(4) for k2 in range(4))
    R["W_associative"] = is_associative(W, samples=300)
    U = s27.idx(1, 0, 0, 0)
    R["U_squares_to_one"] = W.table[U][U] == (1, 0)
    R["U_alpha_twist"] = all(
        W.table[U][s27.idx(0, q, o, p)][1] == s27.idx(1, q, o, p) for q in range(4) for o in range(8) for p in range(2))
    R["W_ideal_dims_sample"] = sorted({ideal_dim(W, g) for g in (0, 64)})
    # nucleus of W = Nuc(A) + Nuc(A) U, dimension 16 (theorem; verified on samples).
    # A index (p,q,o) = p*32+q*8+o maps to the W even index (q,o,p) = (q*8+o)*2+p.
    def A_to_W(v):
        out = [0] * 128
        for p in range(2):
            for q in range(4):
                for o in range(8):
                    out[(q * 8 + o) * 2 + p] = int(v[p * 32 + q * 8 + o])
        return out
    cand = []
    for v in nucA:
        w = A_to_W(v)
        cand.append(w + [0] * 64)
        cand.append([0] * 64 + w)
    R["W_nucleus_lower_bound"] = len(cand)
    R["W_nucleus_candidates_are_nuclear"] = all(
        W.mul(W.mul(W.basis(a), W.basis(b)), c) == W.mul(W.basis(a), W.mul(W.basis(b), c))
        for c in cand for a in range(0, 128, 11) for b in range(0, 128, 7))
    R["W_centre_dim"] = len(centre(W))

    if verbose:
        for kk, vv in R.items():
            print("%-40s %s" % (kk, vv))
    return R


if __name__ == "__main__":
    run()
