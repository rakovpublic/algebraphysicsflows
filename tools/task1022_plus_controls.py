"""Session 45 (T1022+) independent controls (no Java output is read). The Dixon model is the Cayley-Dickson model of
task969_plus_controls (coordinates c*32 + q*8 + o, its own sign conventions), so only basis-independent invariants are compared.

* T1022 (Task 8): spectra of F = a0 + sum x_a R_{i q_a} by numerical eigenvalues (a0 +- |x|, multiplicity 32 each) -> Lorentz-cone
  positivity, boundary rank 32; symmetric part of Comm(L_T) by a numerical commutant solve.
* T1023 (Task 9): the CFS Lagrangian L = sum |lambda|^2 - (1/64) (sum |lambda|)^2 evaluated from numerical eigenvalues of the 64x64
  products F_i F_j for the octahedron / single point / antipodal pair (Java uses the exact quadratic of the closed chain instead).
* T1029: the native mass operator D = R_{i v} (v perp u) checked directly (symmetric, Gamma-odd, J-linear, order zero with every L_a,
  so inner fluctuations vanish, D^2 = |v|^2, rank 64) and the Majorana spaces (32 chiral weak, 20 vector weak) by a numerical solve.
* T1028 (Task 30): H^3 of su(3) + su(2) + u(1)^6 from the Chevalley-Eilenberg complex built from Gell-Mann / Pauli structure
  constants (numerical ranks), the Poincare product for H^5 and the Chern-Weil generating function for Inv_3.
* T1024-T1026: sympy Gram matrices of the CDT simplices (independently coded), the Hodge-star criterion S^2 = det(g_E) on
  Lambda^2 for the rational splitting of so(V, g_E), and the square class of -g_E(n, n) (native complex field).
* T1030 (Task 41): Wilson-Kahler-Dirac operator on an independently built staircase S^2 x I complex: numerical spectrum of H_W^2
  against the universal bound and the signature / overlap index.
"""
import itertools
import math
from fractions import Fraction as Fr

import numpy as np

import task969_plus_controls as t
import task981_plus_controls as c44

T = None


def model():
    global T
    if T is None:
        T = t.table((2, 4, 8))
    return T


def ix(c, q, o):
    return c * 32 + q * 8 + o


def L(a):
    return t.Lm(model(), a).astype(float)


def R(a):
    return t.Rm(model(), a).astype(float)


def _null(A, tol=1e-8):
    w, v = np.linalg.eigh(A)
    return v[:, w < tol * max(1.0, w.max())].T


def commutant(ops, n=64):
    I = np.eye(n)
    A = sum((np.kron(I, o.T) - np.kron(o, I)).T @ (np.kron(I, o.T) - np.kron(o, I)) for o in ops)
    return [v.reshape(n, n) for v in _null(A)]


def left_generators():
    return [L(ix(1, 0, 0))] + [L(ix(0, q, 0)) for q in range(1, 4)] + [L(ix(0, 0, o)) for o in range(1, 8)]


# ------------------------------------------------------------------------------------------------------------- T1022
def t1022(a0, x):
    Rq = [R(ix(1, q, 0)) for q in (1, 2, 3)]
    F = a0 * np.eye(64) + sum(xa * r for xa, r in zip(x, Rq))
    w = np.linalg.eigvalsh((F + F.T) / 2)
    symmetric = np.allclose(F, F.T)
    pos, neg = int((w > 1e-9).sum()), int((w < -1e-9).sum())
    return {'symmetric': symmetric, 'n+': pos, 'n-': neg, 'n0': 64 - pos - neg,
            'eigs': sorted(set(np.round(w, 9))), 'rank': int(np.linalg.matrix_rank(F, 1e-9))}


def comm_sym_dim():
    C = commutant(left_generators())
    X = np.array([c.ravel() for c in C]).T
    S = np.array([(c - c.T).ravel() for c in C]).T
    return len(C), len(C) - int(np.linalg.matrix_rank(S, 1e-8))


# ------------------------------------------------------------------------------------------------------------- T1023
def projector(u):
    Ri = sum(ui * R(ix(1, q, 0)) for ui, q in zip(u, (1, 2, 3)))
    return (np.eye(64) - Ri) / 2


def cfs_action(a, b, pts):
    F = [a * projector(u) - b * projector(-np.asarray(u)) for u, _ in pts]
    S = 0.0
    for i, (_, wi) in enumerate(pts):
        for j, (_, wj) in enumerate(pts):
            lam = np.linalg.eigvals(F[i] @ F[j])
            S += wi * wj * (np.sum(np.abs(lam) ** 2) - np.sum(np.abs(lam)) ** 2 / 64)
    return S


def octahedron():
    pts = []
    for k in range(3):
        for s in (1, -1):
            u = np.zeros(3)
            u[k] = s
            pts.append((u, 1 / 6))
    return pts


# ------------------------------------------------------------------------------------------------------------- T1029
def colour(u=7):
    der = t.octonion_derivations()
    M = np.array([d[:, u] for d in der]).T
    coef = t._null(M)
    su3 = [sum(coef[k, s] * der[k] for k in range(len(der))) for s in range(coef.shape[1])]
    return [np.kron(np.eye(8), x) for x in su3]


def t1029_mass(v=(1.0, 0.0)):
    J = L(ix(1, 0, 0))
    G = -J @ R(ix(0, 3, 0))
    D = v[0] * R(ix(1, 1, 0)) + v[1] * R(ix(1, 2, 0))
    I = np.eye(64)
    LH = [L(ix(0, q, 0)) for q in (1, 2, 3)]
    P = (I + G) / 2
    W = [l @ P for l in LH]
    Lall = [L(a) for a in range(64)]
    bad = R(ix(1, 3, 0))
    return {'symmetric': np.allclose(D, D.T), 'gamma_odd': np.allclose(G @ D, -D @ G), 'J_linear': np.allclose(D @ J, J @ D),
            'order_zero_all_L': all(np.allclose(D @ x, x @ D) for x in Lall),
            'square': np.allclose(D @ D, (v[0] ** 2 + v[1] ** 2) * I), 'rank': int(np.linalg.matrix_rank(D)),
            'commutes_colour': all(np.allclose(D @ x, x @ D) for x in colour()),
            'commutes_LH': all(np.allclose(D @ x, x @ D) for x in LH), 'breaks_W': not all(np.allclose(D @ x, x @ D) for x in W),
            'R_iu_gamma_odd': np.allclose(G @ bad, -bad @ G)}


def majorana_dims(u=7):
    J = L(ix(1, 0, 0))
    G = -J @ R(ix(0, 3, 0))
    I = np.eye(64)
    LH = [L(ix(0, q, 0)) for q in (1, 2, 3)]
    W = [l @ (I + G) / 2 for l in LH]
    col = colour(u)
    idx = [(i, j) for i in range(64) for j in range(i, 64)]

    def solve(ops):
        # unknown symmetric D (2080 coordinates): D J + J D = 0, [D, o] = 0
        rows = []
        for o in [J] + ops:
            M = np.zeros((64 * 64, len(idx)))
            for k, (i, j) in enumerate(idx):
                E = np.zeros((64, 64))
                E[i, j] = 1
                E[j, i] = 1
                M[:, k] = ((E @ o + o @ E) if o is J else (E @ o - o @ E)).ravel()
            rows.append(M.T @ M)
        return len(_null(sum(rows)))
    return solve(col + W), solve(col + LH)


# ------------------------------------------------------------------------------------------------------------- T1028
def gauge_basis(m=6):
    lam = np.zeros((8, 3, 3), complex)
    lam[0][0, 1] = lam[0][1, 0] = 1
    lam[1][0, 1], lam[1][1, 0] = -1j, 1j
    lam[2][0, 0], lam[2][1, 1] = 1, -1
    lam[3][0, 2] = lam[3][2, 0] = 1
    lam[4][0, 2], lam[4][2, 0] = -1j, 1j
    lam[5][1, 2] = lam[5][2, 1] = 1
    lam[6][1, 2], lam[6][2, 1] = -1j, 1j
    lam[7] = np.diag([1, 1, -2]) / math.sqrt(3)
    sig = np.array([[[0, 1], [1, 0]], [[0, -1j], [1j, 0]], [[1, 0], [0, -1]]], complex)
    n = 8 + 3 + m
    f = np.zeros((n, n, n))
    for blocks, off in ((lam, 0), (sig, 8)):
        X = [1j * b / 2 for b in blocks]
        k = len(X)
        Bm = np.array([x.ravel() for x in X]).T
        for a in range(k):
            for b in range(k):
                br = X[a] @ X[b] - X[b] @ X[a]
                co = np.linalg.lstsq(Bm, br.ravel(), rcond=None)[0]
                f[off + a, off + b, off:off + k] = co.real
    return f


def ce_betti3(f):
    n = f.shape[0]
    combos = {k: list(itertools.combinations(range(n), k)) for k in (2, 3, 4)}
    pos = {k: {c: i for i, c in enumerate(v)} for k, v in combos.items()}

    def dmat(k):
        # (d omega)(x_0..x_k) = sum_{i<j} (-1)^{i+j} omega([x_i, x_j], x_0..^i..^j..x_k)
        M = np.zeros((len(combos[k + 1]), len(combos[k])))
        for r, xs in enumerate(combos[k + 1]):
            for i in range(k + 1):
                for j in range(i + 1, k + 1):
                    rest = [x for t_, x in enumerate(xs) if t_ not in (i, j)]
                    for c_ in np.nonzero(np.abs(f[xs[i], xs[j]]) > 1e-12)[0]:
                        arr = [int(c_)] + rest
                        if len(set(arr)) < len(arr):
                            continue
                        perm = sorted(range(len(arr)), key=lambda z: arr[z])
                        sgn = _perm_sign(perm)
                        M[r, pos[k][tuple(sorted(arr))]] += (-1) ** (i + j) * sgn * f[xs[i], xs[j], c_]
        return M
    d2, d3 = dmat(2), dmat(3)
    r2, r3 = np.linalg.matrix_rank(d2, 1e-8), np.linalg.matrix_rank(d3, 1e-8)
    return len(combos[3]) - r3 - r2, float(np.abs(d3 @ d2).max())


def _perm_sign(p):
    p = list(p)
    s = 1
    for i in range(len(p)):
        while p[i] != i:
            j = p[i]
            p[i], p[j] = p[j], p[i]
            s = -s
    return s


def killing_inertia(f, idx):
    K = np.einsum('acd,bdc->ab', f, f)[np.ix_(idx, idx)]
    w = np.linalg.eigvalsh(K)
    return int((w > 1e-9).sum()), int((w < -1e-9).sum()), int((np.abs(w) <= 1e-9).sum())


def poincare(m=6):
    # explicit product of (1 + t^3)(1 + t^5) (su3), (1 + t^3) (su2), (1 + t)^m
    out = np.zeros(20, dtype=np.int64)
    out[0] = 1
    for deg in (3, 5, 3) + (1,) * m:
        new = out.copy()
        new[deg:] += out[:-deg]
        out = new
    return out


def chern_weil_inv3(m=6):
    # invariant polynomials: su3 generators of degree 2, 3; su2 degree 2; u(1)^m degree 1 each
    degs = [2, 3, 2] + [1] * m
    count = 0
    for e in itertools.product(*[range(3 // d + 1) for d in degs]):
        if sum(a * d for a, d in zip(e, degs)) == 3:
            count += 1
    return count


# ------------------------------------------------------------------------------------------------------------- T1024
def cdt_simplex(lowcount, alpha):
    import sympy as sp
    tt = [0] * lowcount + [1] * (5 - lowcount)
    sq = lambda i, j: 0 if i == j else (1 if tt[i] == tt[j] else -alpha)
    G = sp.Matrix(4, 4, lambda i, j: sp.Rational(1, 2) * (sq(0, i + 1) + sq(0, j + 1) - sq(i + 1, j + 1)))
    E = sp.eye(4)
    ev = lambda i: sp.zeros(4, 1) if i == 0 else E[:, i - 1]
    vecs = [ev(j) - ev(i) for i in range(5) for j in range(i + 1, 5) if tt[i] == tt[j]]
    W = sp.Matrix.hstack(*vecs)
    n = (W.T * G).nullspace()[0]
    nn = (n.T * G * n)[0]
    GE = G - 2 * (G * n) * (G * n).T / nn
    return G, GE, n, W.rank()


def hodge_square(GE):
    """Unnormalised Hodge star S on Lambda^2 (with g_E): S^2 = det(g_E) Id; splitting over Q iff det is a square."""
    import sympy as sp
    pairs = list(itertools.combinations(range(4), 2))
    gi = GE.inv()
    detg = GE.det()
    # direct, simpler formula: (*w)_{cd} = (1/2) sqrt(g) eps_{pqcd} w^{pq}; drop sqrt(g) and multiply by det g -> S^2 = det(g)
    S = sp.zeros(6, 6)
    for col, (a, b) in enumerate(pairs):
        up = gi[:, a] * gi[:, b].T - gi[:, b] * gi[:, a].T
        for row, (c, d) in enumerate(pairs):
            val = 0
            for p_ in range(4):
                for q_ in range(4):
                    if len({p_, q_, c, d}) == 4:
                        val += sp.Rational(1, 2) * _perm_sign([p_, q_, c, d]) * up[p_, q_]
            S[row, col] = val * detg
    return sp.simplify(S * S), detg


def squarefree_class(q):
    q = Fr(q)
    n = q.numerator * q.denominator
    s = 1 if n > 0 else -1
    n = abs(n)
    out, p = 1, 2
    while p * p <= n:
        while n % (p * p) == 0:
            n //= p * p
        if n % p == 0:
            out *= p
            n //= p
        p += 1
    return s * out * n


# ------------------------------------------------------------------------------------------------------------- T1030
def complex_cochains(tops):
    faces = {}
    for k in range(len(tops[0])):
        faces[k] = sorted({tuple(sorted(f)) for s in tops for f in itertools.combinations(s, k + 1)})
    D = len(tops[0]) - 1
    off, tot = [], 0
    for k in range(D + 1):
        off.append(tot)
        tot += len(faces[k])
    d = np.zeros((tot, tot))
    for k in range(1, D + 1):
        idx = {f: i for i, f in enumerate(faces[k - 1])}
        for j, f in enumerate(faces[k]):
            for i in range(len(f)):
                d[off[k] + j, off[k - 1] + idx[f[:i] + f[i + 1:]]] = (-1) ** i
    grade = np.concatenate([np.full(len(faces[k]), (-1) ** k) for k in range(D + 1)])
    deg = np.concatenate([np.full(len(faces[k]), k) for k in range(D + 1)])
    return d, grade, deg, [len(faces[k]) for k in range(D + 1)]


def wilson(tops, r, m, scale=0.0):
    d, g, deg, counts = complex_cochains(tops)
    w = 1 + scale * deg
    Wh, Wih = np.diag(np.sqrt(w)), np.diag(1 / np.sqrt(w))
    dd = Wh @ d @ Wih            # unitary picture: d* = transpose
    G = np.diag(g.astype(float))
    Da = dd - dd.T
    Lap = dd @ dd.T + dd.T @ dd
    H = G @ (Da + r * Lap - m * np.eye(len(g)))
    eig2 = np.linalg.eigvalsh(H @ H.T)
    eh = np.linalg.eigvalsh((H + H.T) / 2)
    chi = int(sum((-1) ** k * c for k, c in enumerate(counts)))
    lam2 = m * m if 2 * r * m <= 1 else min(m * m, m / r - 1 / (4 * r * r))
    sig = int((eh > 1e-9).sum() - (eh < -1e-9).sum())
    trG = int(g.sum())
    return {'cochains': len(g), 'chi': chi, 'min_H2': float(eig2.min()), 'bound': lam2, 'sym': np.allclose(H, H.T),
            'identity': np.allclose(H @ H, Lap + (r * Lap - m * np.eye(len(g))) @ (r * Lap - m * np.eye(len(g)))),
            'signature': sig, 'index': -(trG - sig) // 2}


def s2_slab():
    return c44.staircase(c44.sphere(2), 2, 4, 2, False)
