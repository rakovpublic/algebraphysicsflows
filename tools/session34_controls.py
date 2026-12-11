"""Session 34 independent controls (T879 Clifford chirality exclusion, T880 derivations, T894/T895/T897 gauge algebra, Casimirs, hypercharge,
anomalies and representation kernels, T879.P4/T901 Dixon Clifford parity).

Independence from the Java implementation
-----------------------------------------
* Own Cayley-Dickson octonions (doubling of the quaternions, (p,q)(r,s) = (pr - s*q, sp + qr*)), NOT the native soldered product
  R + Lambda^2_eps V + V used by the Java certificates.  The two models are isomorphic only through a basis change that is never used here;
  every number compared is basis-independent (dimensions, ranks, traces of Casimirs/anomaly polynomials, kernel orders), except omega_4 = alpha,
  which is checked in the CD basis (in the soldered basis Java finds omega_4 = -eps alpha: the sign is the orientation).
* The carrier A = C (x) H (x) O and the crossed product W = A x|_alpha Z2 are built here from the CD table and the defining relations
  U^2 = 1, U a = alpha(a) U (not from the repository's RationalDixonZ2).
* Linear algebra: exact Fraction Gaussian elimination for small systems, GF(p) ranks (p = 1000003) for the 1024-unknown derivation system and
  for an own Chevalley-Eilenberg complex.  No floating point; no sympy.

Run: python3 tools/session34_controls.py   (asserted by tools/test_task879_plus_independent.py)
"""
from fractions import Fraction as Fr
import itertools
import math

import numpy as np

P = 1000003


# ---------------------------------------------------------------- exact linear algebra
def rref_nullspace(rows, n):
    """Basis of the rational nullspace of the given rows (lists of Fractions/ints, length n)."""
    m = [[Fr(x) for x in r] for r in rows if any(r)]
    piv = []
    r = 0
    for c in range(n):
        p = next((i for i in range(r, len(m)) if m[i][c] != 0), None)
        if p is None:
            continue
        m[r], m[p] = m[p], m[r]
        inv = 1 / m[r][c]
        m[r] = [x * inv for x in m[r]]
        for i in range(len(m)):
            if i != r and m[i][c] != 0:
                f = m[i][c]
                m[i] = [a - f * b for a, b in zip(m[i], m[r])]
        piv.append(c)
        r += 1
        if r == len(m):
            break
    free = [c for c in range(n) if c not in piv]
    out = []
    for f in free:
        v = [Fr(0)] * n
        v[f] = Fr(1)
        for i, c in enumerate(piv):
            v[c] = -m[i][f]
        out.append(v)
    return out


def rank_q(vectors):
    return len(vectors) - len(rref_nullspace([list(col) for col in zip(*vectors)], len(vectors))) if vectors else 0


def rank_modp(a, p=P):
    a = np.array(a, dtype=np.int64) % p
    r = 0
    rows, cols = a.shape
    for c in range(cols):
        nz = np.nonzero(a[r:, c])[0]
        if len(nz) == 0:
            continue
        piv = r + nz[0]
        a[[r, piv]] = a[[piv, r]]
        a[r] = (a[r] * pow(int(a[r, c]), p - 2, p)) % p
        col = a[:, c].copy()
        col[r] = 0
        idx = np.nonzero(col)[0]
        if len(idx):
            a[idx] = (a[idx] - np.outer(col[idx], a[r])) % p
        r += 1
        if r == rows:
            break
    return r


def span_dim(mats):
    return rank_q([list(np.array(m, dtype=object).flatten()) for m in mats]) if mats else 0


def combine(basis, coeffs):
    out = np.zeros_like(np.array(basis[0], dtype=object))
    for c, b in zip(coeffs, basis):
        if c:
            out = out + c * np.array(b, dtype=object)
    return out


def commutant(gens, n):
    rows = []
    for g in gens:
        g = np.array(g, dtype=object)
        for i in range(n):
            for j in range(n):
                row = [Fr(0)] * (n * n)
                for k in range(n):
                    row[i * n + k] += g[k, j]
                    row[k * n + j] -= g[i, k]
                rows.append(row)
    return [np.array(v, dtype=object).reshape(n, n) for v in rref_nullspace(rows, n * n)]


def commutant_within(space, others):
    if not space:
        return []
    cols = []
    for x in space:
        x = np.array(x, dtype=object)
        cols.append(np.concatenate([(x.dot(y) - np.array(y, dtype=object).dot(x)).flatten() for y in others]))
    rows = [list(r) for r in zip(*cols)]
    return [combine(space, v) for v in rref_nullspace(rows, len(space))]


def skew_dim(basis):
    n = len(basis)
    d = np.array(basis[0]).shape[0]
    rows = [[basis[t][i, j] + basis[t][j, i] for t in range(n)] for i in range(d) for j in range(d)]
    return len(rref_nullspace(rows, n))


def fix_dim(gens):
    rows = [list(r) for g in gens for r in np.array(g, dtype=object)]
    return len(rref_nullspace(rows, np.array(gens[0]).shape[0]))


def inter_dim(a, b):
    return span_dim(a) + span_dim(b) - span_dim(list(a) + list(b))


# ---------------------------------------------------------------- Cayley-Dickson model
def qmul(p, q):
    a1, b1, c1, d1 = p
    a2, b2, c2, d2 = q
    return (a1 * a2 - b1 * b2 - c1 * c2 - d1 * d2, a1 * b2 + b1 * a2 + c1 * d2 - d1 * c2,
            a1 * c2 - b1 * d2 + c1 * a2 + d1 * b2, a1 * d2 + b1 * c2 - c1 * b2 + d1 * a2)


def qconj(p):
    return (p[0], -p[1], -p[2], -p[3])


def omul(x, y):
    p, q, r, s = tuple(x[:4]), tuple(x[4:]), tuple(y[:4]), tuple(y[4:])
    return tuple(np.subtract(qmul(p, r), qmul(qconj(s), q))) + tuple(np.add(qmul(s, p), qmul(q, qconj(r))))


E8 = [tuple(int(i == k) for i in range(8)) for k in range(8)]
E4 = [tuple(int(i == k) for i in range(4)) for k in range(4)]


def signed_table(mul, basis):
    n = len(basis)
    t = [[0] * n for _ in range(n)]
    for a in range(n):
        for b in range(n):
            v = mul(basis[a], basis[b])
            k = [i for i in range(n) if v[i]][0]
            t[a][b] = int(np.sign(v[k])) * (k + 1)
    return t


OT = signed_table(omul, E8)
QT = signed_table(qmul, E4)


def left(t, a):
    n = len(t)
    m = np.zeros((n, n), dtype=object)
    for c in range(n):
        v = t[a][c]
        m[abs(v) - 1, c] += int(np.sign(v))
    return m


def right(t, a):
    n = len(t)
    m = np.zeros((n, n), dtype=object)
    for c in range(n):
        v = t[c][a]
        m[abs(v) - 1, c] += int(np.sign(v))
    return m


def tensor_table(t1, t2, cplx=False):
    """Signed table of t1 (x) t2 (index i*len(t2)+j); cplx: t1 is the complex numbers with i^2 = -1."""
    n1, n2 = len(t1), len(t2)
    t = [[0] * (n1 * n2) for _ in range(n1 * n2)]
    for a in range(n1 * n2):
        for b in range(n1 * n2):
            v1, v2 = t1[a // n2][b // n2], t2[a % n2][b % n2]
            t[a][b] = int(np.sign(v1) * np.sign(v2)) * ((abs(v1) - 1) * n2 + abs(v2))
    return t


CT = [[1, 2], [2, -1]]
BT = tensor_table(QT, OT)              # H (x) O, index q*8+o
AT = tensor_table(CT, BT)              # C (x) H (x) O, index p*32+q*8+o
CHT = tensor_table(CT, QT)             # C (x) H, index p*4+q
ALPHA = np.diag([1, 1, 1, 1, -1, -1, -1, -1]).astype(object)


def is_derivation(t, d):
    n = len(t)
    d = np.array(d, dtype=object)
    for a in range(n):
        for b in range(n):
            v = t[a][b]
            lhs = d[:, abs(v) - 1] * int(np.sign(v))
            r = np.zeros(n, dtype=object)
            for c in np.nonzero(d[:, a])[0]:
                w = t[c][b]
                r[abs(w) - 1] += d[c, a] * int(np.sign(w))
            for c in np.nonzero(d[:, b])[0]:
                w = t[a][c]
                r[abs(w) - 1] += d[c, b] * int(np.sign(w))
            if not all(lhs[i] == r[i] for i in range(n)):
                return False
    return True


def derivation_rows(t, pairs):
    n = len(t)
    rows = []
    for a, b in pairs:
        for k in range(n):
            row = [0] * (n * n)
            v = t[a][b]
            if abs(v) - 1 == k:
                pass
            # D(e_a e_b)_k = sign * D[k, |v|-1]
            row[k * n + abs(v) - 1] += int(np.sign(v))
            for c in range(n):
                w = t[c][b]
                if abs(w) - 1 == k:
                    row[c * n + a] -= int(np.sign(w))
                w = t[a][c]
                if abs(w) - 1 == k:
                    row[c * n + b] -= int(np.sign(w))
            rows.append(row)
    return rows


def derivations(t):
    n = len(t)
    return [np.array(v, dtype=object).reshape(n, n) for v in rref_nullspace(derivation_rows(t, [(a, b) for a in range(n) for b in range(n)]), n * n)]


def stab(der, v):
    rows = [list(r) for r in zip(*[np.array(d, dtype=object).dot(np.array(v, dtype=object)) for d in der])]
    return [combine(der, c) for c in rref_nullspace(rows, len(der))]


def coords(basis, x):
    n = len(basis)
    cols = [list(np.array(b, dtype=object).flatten()) for b in basis] + [list(-np.array(x, dtype=object).flatten())]
    rows = [list(r) for r in zip(*cols)]
    for v in rref_nullspace(rows, n + 1):
        if v[n] != 0:
            return [v[i] / v[n] for i in range(n)]
    raise ValueError("not in span")


def structure_constants(basis):
    k = len(basis)
    f = np.zeros((k, k, k), dtype=object)
    for i in range(k):
        for j in range(k):
            c = coords(basis, basis[i].dot(basis[j]) - basis[j].dot(basis[i]))
            for o in range(k):
                f[o, i, j] = c[o]
    return f


def casimir(basis):
    f = structure_constants(basis)
    k = len(basis)
    ad = [np.array([[f[o, i, j] for j in range(k)] for o in range(k)], dtype=object) for i in range(k)]
    kil = [[sum(ad[a].dot(ad[b])[i, i] for i in range(k)) for b in range(k)] for a in range(k)]
    # inverse Killing form by exact elimination
    inv = []
    for col in range(k):
        rhs = [Fr(int(i == col)) for i in range(k)]
        rows = [kil[i] + [-rhs[i]] for i in range(k)]
        v = rref_nullspace(rows, k + 1)[0]
        inv.append([v[i] / v[k] for i in range(k)])
    c = np.zeros_like(basis[0], dtype=object)
    for a in range(k):
        for b in range(k):
            if inv[b][a]:
                c = c + inv[b][a] * basis[a].dot(basis[b])
    return c


def ce_cohomology(f, top=3):
    """dim H^k (k = 1..top) of the trivial-module Chevalley-Eilenberg complex, ranks over GF(p)."""
    n = f.shape[0]

    def modp(x):
        x = Fr(x)
        return (x.numerator * pow(x.denominator, P - 2, P)) % P

    def sign(seq):
        s = 1
        seq = list(seq)
        for i in range(len(seq)):
            for j in range(i + 1, len(seq)):
                if seq[i] > seq[j]:
                    s = -s
        return s

    def dmat(k):
        src = list(itertools.combinations(range(n), k))
        tgt = list(itertools.combinations(range(n), k + 1))
        idx = {s: i for i, s in enumerate(src)}
        m = np.zeros((len(tgt), max(1, len(src))), dtype=np.int64)
        for r, t in enumerate(tgt):
            for a in range(k + 1):
                for b in range(a + 1, k + 1):
                    rest = [t[c] for c in range(k + 1) if c not in (a, b)]
                    for o in range(n):
                        v = f[o, t[a], t[b]]
                        if v == 0 or o in rest:
                            continue
                        seq = [o] + rest
                        key = tuple(sorted(seq))
                        m[r, idx[key]] = (m[r, idx[key]] + (-1) ** (a + b) * sign(seq) * modp(v)) % P
        return m

    rk = {0: 0}
    for k in range(1, top + 1):
        rk[k] = rank_modp(dmat(k))
    return [math.comb(n, k) - rk[k] - rk[k - 1] for k in range(1, top + 1)]


def kron(*ms):
    out = np.array([[1]], dtype=object)
    for m in ms:
        out = np.kron(out, np.array(m, dtype=object))
    return out


def tr(m):
    return sum(m[i, i] for i in range(m.shape[0]))


# ---------------------------------------------------------------- the controls
def run(verbose=True):
    out = {}
    # T879.A: Clifford chirality on O (CD)
    lv = [left(OT, 4 + k) for k in range(4)]
    i8 = np.eye(8, dtype=int).astype(object)
    out["clifford_relations"] = all((lv[a].dot(lv[b]) + lv[b].dot(lv[a]) == (-2 * i8 if a == b else 0 * i8)).all() for a in range(4) for b in range(4))
    w4 = lv[0].dot(lv[1]).dot(lv[2]).dot(lv[3])
    out["omega4_equals_alpha"] = bool((w4 == ALPHA).all())
    pp, pm = (i8 + w4) * Fr(1, 2), (i8 - w4) * Fr(1, 2)
    so4 = [lv[a].dot(lv[b]) for a in range(4) for b in range(a + 1, 4)]
    plus, minus = [pp.dot(x) for x in so4], [pm.dot(x) for x in so4]
    der = derivations(OT)
    out["dimDer_O"] = len(der)
    plus_der, minus_der = all(is_derivation(OT, x) for x in plus), all(is_derivation(OT, x) for x in minus)
    dh, other = (minus, plus) if minus_der else (plus, minus)
    out["exactly_one_half_derivations"] = plus_der != minus_der
    out["dims_halves"] = [span_dim(plus), span_dim(minus)]
    out["fix_halves"] = [fix_dim(plus), fix_dim(minus)]
    out["other_half_cap_Der"] = inter_dim(other, der)
    out["so4Cl_cap_Der"] = inter_dim(so4, der)
    nv = [0, 0, 0, 0, 1, 1, 1, 0]
    su3n = stab(der, nv)
    out["dim_su3_n"] = len(su3n)
    out["centraliser_su3_in_so4Cl"] = len(commutant_within(so4, su3n))
    out["C_Der_spd"] = len(commutant_within(der, dh))
    cm = commutant(dh, 8)
    out["commutant_spd"] = [len(cm), skew_dim(cm)]
    out["spd_acts_on_V_only"] = all((x[:4, :] == 0).all() and (x[:, :4] == 0).all() for x in dh)
    # carrier A, real structure J0, weak-blind grading Gamma_u (u = j here)
    js = [(-1 if p else 1) * (-1 if q else 1) * (-1 if o else 1) for p in range(2) for q in range(4) for o in range(8)]
    out["J0_anti_automorphism"] = all(abs(AT[x][y]) == abs(AT[y][x]) and np.sign(AT[x][y]) * js[abs(AT[x][y]) - 1] == js[x] * js[y] * np.sign(AT[y][x])
                                      for x in range(64) for y in range(64))
    J0 = np.diag(js).astype(object)
    lc = left(AT, 32)
    out["J0_antilinear"] = bool((J0.dot(lc).dot(J0) == -lc).all())
    g_idx = 32 + 16                       # i_C (x) j
    gam = right(AT, g_idx)
    out["J0_Gamma_J0_is_L_iCu"] = bool((J0.dot(gam).dot(J0) == left(AT, g_idx)).all())
    lgu = left(AT, g_idx)
    out["L_iCu_breaks_weak"] = not (lgu.dot(left(AT, 8)) == left(AT, 8).dot(lgu)).all()
    lr = [left(CHT, k) for k in range(8)] + [right(CHT, k) for k in range(8)]
    out["comm_L_R_on_CH"] = len(commutant(lr, 8))
    out["fix_L_ImH_R_ImH"] = [fix_dim([left(CHT, k) for k in (1, 2, 3)]), fix_dim([right(CHT, k) for k in (1, 2, 3)])]
    # T880: Der(H (x) O) = 17 (GF(p) upper bound on generator pairs + 17 explicit witnesses), lifted Der(A) = 34
    gens = [8, 16, 1, 2, 4]
    rows = derivation_rows(BT, [(a, g) for a in range(32) for g in gens] + [(g, a) for a in range(32) for g in gens])
    out["DerB_nullity_upper_bound"] = 1024 - rank_modp(rows)
    derH = derivations(QT)
    wit = [kron(d, i8) for d in derH] + [kron(np.eye(4, dtype=int), d) for d in der]
    out["DerB_witnesses"] = [len(wit), all(is_derivation(BT, d) for d in wit), span_dim(wit)]
    jc = np.array([[0, -1], [1, 0]], dtype=object)
    lifts = [kron(np.eye(2, dtype=int), d) for d in wit] + [kron(jc, d) for d in wit]
    out["DerA_lifts"] = [len(lifts), all(is_derivation(AT, d) for d in lifts[:3] + lifts[17:20]), span_dim(lifts), skew_dim(lifts)]
    # T894/T897: native gauge algebra g = u(1)_C + su(2)_L + su(3)_{e4} on (C (x) H) (+) O
    su3 = stab(der, [0, 0, 0, 0, 1, 0, 0, 0])
    z8 = np.zeros((8, 8), dtype=object)
    blk = lambda x, y: np.block([[x, z8], [z8, y]])
    g16 = [blk(left(CHT, 4), z8)] + [blk(left(CHT, q), z8) for q in (1, 2, 3)] + [blk(z8, y) for y in su3]
    f = structure_constants(g16)
    out["dim_g"] = len(g16)
    out["CE_H1_H2_H3"] = ce_cohomology(f, 3)
    cas3 = casimir(su3)
    pw = np.diag([0, 1, 1, 1, 0, 1, 1, 1]).astype(object)
    out["colour_casimir_on_W"] = Fr(4, 9) if (cas3 == Fr(4, 9) * pw).all() else None
    cas2 = casimir([left(CHT, q) for q in (1, 2, 3)])
    out["weak_casimir"] = Fr(3, 8) if (cas2 == Fr(3, 8) * np.eye(8, dtype=int)).all() else None
    # hypercharge and anomaly traces on A
    i8o = np.eye(8, dtype=int)
    p1, pn = np.diag([1, 0, 0, 0, 0, 0, 0, 0]), np.diag([0, 0, 0, 0, 1, 0, 0, 0])
    lift = lambda m: kron(i8o, m)
    ln = left(OT, 4)
    jw, j1 = lift(ln.dot(pw)), lift(ln.dot(p1 + pn))
    bl = lc.dot(j1) - Fr(1, 3) * lc.dot(jw)
    p3, p3b = (lift(pw) - lc.dot(jw)) * Fr(1, 2), (lift(pw) + lc.dot(jw)) * Fr(1, 2)
    lpw = lift(pw)

    def anomaly(y):
        gy = gam.dot(y)
        return [tr(gy) / 2, tr(gam.dot(lpw).dot(y)) / 2, tr(gy.dot(y).dot(y)) / 2]

    out["anomaly_BminusL"] = anomaly(bl)
    out["anomaly_T3R"] = anomaly(gam * Fr(1, 2))
    i64 = np.eye(64, dtype=int).astype(object)
    gp, gm = (i64 + gam) * Fr(1, 2), (i64 - gam) * Fr(1, 2)
    ex = gp.dot(lift(p1) + p3) + gm.dot(Fr(9, 7) * lift(p1) - Fr(2, 7) * lift(pn) + Fr(6, 7) * p3 + Fr(1, 7) * p3b)
    out["anomaly_chiral_example"] = anomaly(ex)
    ex2 = ex.dot(ex)
    out["tr_gamma_Y4_example"] = tr(gam.dot(ex2).dot(ex2)) / 2
    out["P3_complex_dim"] = tr(p3) / 2
    out["BL_on_3_and_3bar"] = [bool((bl.dot(p3) == p3 * Fr(1, 3)).all()), bool((bl.dot(p3b) == -p3b * Fr(1, 3)).all())]

    # representation kernels: (m, e, t) in Z3 x Z2 x U(1) acting by w^{m tau} (-1)^e t^q on weak doublets
    def kernel(sectors):
        cnt = 0
        for m in range(3):
            for e in range(2):
                for k in range(36):   # every kernel element has t^q in mu_6 for q = 1, so t in mu_36 suffices
                    if all((Fr(m * tau, 3) + Fr(e, 2) + Fr(k * q, 36)).denominator == 1 for tau, q in sectors):
                        cnt += 1
        return cnt

    out["kernel_U1C"] = kernel([(0, 1), (1, 1), (2, 1)])
    out["kernel_U1BL"] = kernel([(0, 3), (0, -3), (1, 1), (2, -1)])
    # T879.P4/T901: crossed product W = A x|_alpha Z2 from its defining relations (index blk*64 + a)
    alpha_a = [(-1 if (a % 8) >= 4 else 1) for a in range(64)]
    wt = [[0] * 128 for _ in range(128)]
    for x in range(128):
        for y in range(128):
            bx, ax, by, ay = x // 64, x % 64, y // 64, y % 64
            sgn = alpha_a[ay] if bx == 1 else 1          # (a U^bx)(c U^by) = a alpha^bx(c) U^(bx+by)
            v = AT[ax][ay]
            wt[x][y] = sgn * int(np.sign(v)) * (((bx + by) % 2) * 64 + abs(v))
    spd = stab(stab(stab(der, E8[1]), E8[2]), E8[3])
    out["Wspd_dim"] = len(spd)
    wl = [kron(np.eye(16, dtype=int), d) for d in spd]
    out["W_graded_lifts_are_derivations"] = all(is_derivation(wt, x) for x in wl)
    fixv = rref_nullspace([list(r) for x in wl for r in x], 128)
    out["W_fixed_dim"] = len(fixv)
    out["W_fixed_is_alpha_even"] = all(v[i] == 0 for v in fixv for i in range(128) if (i % 8) >= 4)
    su3e1, su3e4 = stab(der, E8[1]), stab(der, E8[4])
    out["spd_in_su3_e1"] = inter_dim(spd, su3e1)
    out["spd_vs_su3_e4"] = [len(commutant_within(su3e4, spd)), inter_dim(spd, su3e4)]
    out["W_weak_singlets"] = fix_dim([left(wt, 8), left(wt, 16)])
    lu = left(wt, 64)
    out["W_LU_weak_blind"] = bool((lu.dot(lu) == np.eye(128, dtype=int)).all() and tr(lu) == 0
                                  and all((lu.dot(left(wt, q)) == left(wt, q).dot(lu)).all() for q in (8, 16, 24, 32)))
    if verbose:
        for k, v in out.items():
            print(k, v)
    return out


if __name__ == "__main__":
    run()
