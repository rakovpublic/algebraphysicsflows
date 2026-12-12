"""Session 43 (T969+) independent controls. No Java output is read; every carrier is rebuilt from a Cayley-Dickson
model (different sign conventions and coordinate order from SparseAlgebra), and every count is recomputed by a
different method (floating SVD / eigenvalues on deduplicated rows, sympy factorisation, brute-force enumeration,
explicit coordinates with an exact quadrature rule).
"""
import itertools
import math
from fractions import Fraction as Fr

import numpy as np
import sympy as sp


# ----------------------------------------------------------------------------------------------------------- CD model
def cd_table(n):
    """Signed basis table e_a e_b = S[a,b] e_{I[a,b]} with (p,q)(r,s) = (pr - s*q, sp + qr*)."""
    if n == 1:
        return np.array([[1]]), np.array([[0]])
    s, ix = cd_table(n // 2)
    h = n // 2
    S = np.zeros((n, n), int)
    I = np.zeros((n, n), int)
    conj = lambda i: 1 if i == 0 else -1
    for a in range(n):
        for b in range(n):
            if a < h and b < h:
                S[a, b], I[a, b] = s[a, b], ix[a, b]
            elif a < h <= b:
                S[a, b], I[a, b] = s[b - h, a], ix[b - h, a] + h
            elif b < h <= a:
                S[a, b], I[a, b] = s[a - h, b] * conj(b), ix[a - h, b] + h
            else:
                aa, bb = a - h, b - h
                S[a, b], I[a, b] = -conj(bb) * s[bb, aa], ix[bb, aa]
    return S, I


def table(dims):
    tabs = [cd_table(d) for d in dims]
    n = int(np.prod(dims))
    T = np.zeros((n, n, n), np.int64)
    coords = list(itertools.product(*[range(d) for d in dims]))
    def join(c):
        x = 0
        for d, v in zip(dims, c):
            x = x * d + v
        return x
    for a, ca in enumerate(coords):
        for b, cb in enumerate(coords):
            sg, cc = 1, []
            for (S, I), u, v in zip(tabs, ca, cb):
                sg *= S[u, v]
                cc.append(I[u, v])
            T[a, b, join(cc)] = sg
    return T


def Lm(T, a):
    return T[a].T.copy()


def Rm(T, a):
    return T[:, a, :].T.copy()


def rank_dedup(rows):
    """Rank of a set of integer vectors after removing zero rows and duplicates up to sign."""
    seen, keep = set(), []
    for r in rows:
        if not r.any():
            continue
        nz = r[np.nonzero(r)[0][0]]
        k = (r * (1 if nz > 0 else -1)).tobytes()
        if k not in seen:
            seen.add(k)
            keep.append(r)
    if not keep:
        return 0
    return int(np.linalg.matrix_rank(np.array(keep, dtype=float)))


# ------------------------------------------------------------------------------------------------------------- T969
def t969(dims):
    """(n, D_ord, D_alt, flexible?) for the tensor product of CD algebras of the given dimensions."""
    T = table(dims)
    n = T.shape[0]
    Ls = [Lm(T, a) for a in range(n)]
    Rs = [Rm(T, a) for a in range(n)]
    ordi, alt = [], []
    flexible = True
    for a in range(n):
        for b in range(n):
            c = Ls[a] @ Rs[b] - Rs[b] @ Ls[a]
            d = Rs[a] @ Ls[b] - Ls[b] @ Rs[a]
            ordi.append(c.ravel())
            alt.append((c - d).ravel())
            if (c - d).any():
                flexible = False
    return n, rank_dedup(ordi), rank_dedup(alt), flexible


# ------------------------------------------------------------------------------------------------------------- T970
def _null(A, tol=1e-9):
    u, s, vt = np.linalg.svd(A)
    r = int((s > tol * max(1.0, s[0] if len(s) else 1.0)).sum())
    return vt[r:].T


def octonion_derivations():
    S8, I8 = cd_table(8)
    TO = np.zeros((8, 8, 8))
    for a in range(8):
        for b in range(8):
            TO[a, b, I8[a, b]] = S8[a, b]
    rows = []
    for j in range(8):
        for k in range(8):
            for l in range(8):
                r = np.zeros(64)
                r[l * 8 + I8[j, k]] += S8[j, k]
                for i in range(8):
                    r[i * 8 + j] -= TO[i, k, l]
                    r[i * 8 + k] -= TO[j, i, l]
                rows.append(r)
    D = _null(np.array(rows))
    return [D[:, t].reshape(8, 8) for t in range(D.shape[1])]


def commutant_dim(ops, tol=1e-7):
    """dim {X : [X, G] = 0 for all G} from the zero eigenvalues of K = sum ad_G^T ad_G (vec row-major)."""
    n = ops[0].shape[0]
    I = np.eye(n)
    K = np.zeros((n * n, n * n))
    for G in ops:
        A = np.kron(G, I) - np.kron(I, G.T)        # vec_r([G, X]) = (G (x) I - I (x) G^T) vec_r(X)
        K += A.T @ A
    ev = np.linalg.eigvalsh(K)
    return int((ev < tol).sum())


def t970(u=7, with_commutant=True):
    T = table((2, 4, 8))      # coordinate c*32 + q*8 + o
    idx = lambda c, q, o: c * 32 + q * 8 + o
    der = octonion_derivations()
    M = np.array([d[:, u] for d in der]).T
    coef = _null(M)
    su3 = [sum(coef[t, s] * der[t] for t in range(len(der))) for s in range(coef.shape[1])]
    colour = [np.kron(np.eye(8), x) for x in su3]
    LH = [Lm(T, idx(0, q, 0)).astype(float) for q in (1, 2, 3)]
    RH = [Rm(T, idx(0, q, 0)).astype(float) for q in (1, 2, 3)]
    J = Lm(T, idx(1, 0, 0)).astype(float)
    out = {'der': len(der), 'stab': len(su3)}
    cas = lambda gs: sum(g @ g for g in gs)
    evL = np.round(np.linalg.eigvalsh(cas(LH)), 6)
    evA = np.round(np.linalg.eigvalsh(cas([l - r for l, r in zip(LH, RH)])), 6)
    out['L_spec'] = {float(v): int((evL == v).sum()) for v in set(evL)}
    out['ad_spec'] = {float(v): int((evA == v).sum()) for v in set(evA)}
    comm = lambda A, B: max(abs(a @ b - b @ a).max() for a in A for b in B)
    out['colour_L'] = comm(colour, LH) < 1e-9
    out['colour_R'] = comm(colour, RH) < 1e-9
    out['colour_J'] = comm(colour, [J]) < 1e-9
    G = -J @ RH[2]
    P = (np.eye(64) + G) / 2
    out['gamma_sq'] = np.allclose(G @ G, np.eye(64))
    Cc = cas(colour)
    lam = min(np.linalg.eigvalsh(Cc))
    Ptrip = Cc / lam
    out['content'] = (round(np.trace(P @ (np.eye(64) - Ptrip))), round(np.trace(P @ Ptrip)),
                      round(np.trace((np.eye(64) - P) @ (np.eye(64) - Ptrip))), round(np.trace((np.eye(64) - P) @ Ptrip)))
    if with_commutant:
        out['comm_colour_L'] = commutant_dim(colour + LH)
        W = [l @ P for l in LH]
        out['comm_colour_W_gamma_J'] = commutant_dim(colour + W + [G, J])
    return out


# ------------------------------------------------------------------------------------------------------------- T975
def classify(fields, couplings=(), majorana=()):
    """fields: (dc, dw, chi, m); couplings: (i, si, j, sj, h, sh); returns (linear dim, sympy factor list of the cubic or None)."""
    F = len(fields)
    nS = max([c[4] for c in couplings if c[4] >= 0], default=-1) + 1
    q = sp.symbols('q0:%d' % F)
    s = sp.symbols('s0:%d' % max(nS, 1))
    eqs = [sum(chi * m * dw * sp.Rational(1, 2) * q[f] for f, (dc, dw, chi, m) in enumerate(fields) if dc == 3),
           sum(chi * m * dc * sp.Rational(1, 2) * q[f] for f, (dc, dw, chi, m) in enumerate(fields) if dw == 2),
           sum(chi * m * dc * dw * q[f] for f, (dc, dw, chi, m) in enumerate(fields))]
    for (i, si, j, sj, h, sh) in couplings:
        eqs.append(si * q[i] + sj * q[j] + (sh * s[h] if h >= 0 else 0))
    for i in majorana:
        eqs.append(q[i])
    unknowns = list(q) + (list(s[:nS]) if nS else [])
    sol = sp.solve([e for e in eqs if e != 0], unknowns, dict=True)
    sol = sol[0] if sol else {}
    qv = [sp.simplify(x.subs(sol)) for x in q]
    free = sorted(set().union(*[x.free_symbols for x in qv]), key=str)
    cubic = sp.expand(sum(chi * m * dc * dw * qv[f] ** 3 for f, (dc, dw, chi, m) in enumerate(fields)))
    return len(free), qv, free, cubic


SM = [(3, 2, 1, 1), (1, 2, 1, 1), (3, 1, -1, 1), (3, 1, -1, 1), (1, 1, -1, 1)]
NUR = (1, 1, -1, 1)
YUK = [(0, -1, 3, 1, 0, 1), (0, -1, 2, 1, 0, -1), (1, -1, 4, 1, 0, 1), (1, -1, 5, 1, 0, -1)]
# Dixon derived content (rebuilt here from the projector traces of t970, not from Java): blocks
# (1,2)+ x2, (3,2)+, (3bar,2)+, (1,1)- x4, (3,1)- x2, (3bar,1)- x2
DIXON = [(1, 2, 1, 2), (3, 2, 1, 1), (3, 2, 1, 1), (1, 1, -1, 4), (3, 1, -1, 2), (3, 1, -1, 2)]


def dixon_family_factors():
    k, qv, free, cubic = classify(DIXON)
    fac = sp.factor_list(cubic)
    lin = [f for f, e in fac[1] if sp.Poly(f, *free).total_degree() == 1]
    return k, qv, free, cubic, fac, lin


# ------------------------------------------------------------------------------------------------------------- T971
def t971():
    S8, I8 = cd_table(8)
    def mult(x, y):
        out = np.zeros(8)
        for a in range(8):
            if x[a] == 0:
                continue
            for b in range(8):
                if y[b] != 0:
                    out[I8[a, b]] += S8[a, b] * x[a] * y[b]
        return out
    pairs = [(i, j) for i in range(8) for j in range(i + 1, 8)]
    E = np.eye(8)
    # linear map from 84 skew parameters to the triality defect
    def skew(v):
        M = np.zeros((8, 8))
        for k, (i, j) in enumerate(pairs):
            M[i, j], M[j, i] = v[k], -v[k]
        return M
    cols = []
    for p in range(84):
        v = np.zeros(84); v[p] = 1
        A, B, C = skew(v[:28]), skew(v[28:56]), skew(v[56:])
        col = []
        for a in range(8):
            for b in range(8):
                col.extend(A @ mult(E[a], E[b]) - mult(B @ E[a], E[b]) - mult(E[a], C @ E[b]))
        cols.append(col)
    Mx = np.array(cols).T
    N = _null(Mx)
    dim = N.shape[1]
    kap = np.diag([1, -1, -1, -1, -1, -1, -1, -1.0])
    def unpack(v):
        return [skew(v[:28]), skew(v[28:56]), skew(v[56:])]
    def pack(t):
        return np.concatenate([[X[i, j] for (i, j) in pairs] for X in t])
    basis = [unpack(N[:, t]) for t in range(dim)]
    def inside(t):
        v = pack(t)
        res = v - N @ (N.T @ v)
        return np.abs(res).max() < 1e-8
    maps = []
    for perm in itertools.permutations(range(3)):
        for flags in itertools.product([0, 1], repeat=3):
            ok = all(inside([kap @ t[perm[k]] @ kap if flags[k] else t[perm[k]] for k in range(3)]) for t in basis)
            if ok:
                maps.append((perm, flags))
    perm, flags = [m for m in maps if m[0] == (1, 2, 0)][0]
    Th = np.array([N.T @ pack([kap @ t[perm[k]] @ kap if flags[k] else t[perm[k]] for k in range(3)]) for t in basis]).T
    fixed = dim - np.linalg.matrix_rank(Th - np.eye(dim))
    omega = dim - np.linalg.matrix_rank(Th @ Th + Th + np.eye(dim))
    return dim, maps, fixed, omega


# ------------------------------------------------------------------------------------------------------- T976/T977
def cdt_threshold(d, k):
    a = sp.symbols('alpha', positive=True)
    L = lambda i, j: 0 if i == j else (1 if (i < k) == (j < k) else a)
    best = None
    for r in range(2, d + 2):
        for sub in itertools.combinations(range(d + 1), r):
            v0, rest = sub[0], sub[1:]
            G = sp.Matrix(len(rest), len(rest), lambda i, j: sp.Rational(1, 2) * (L(v0, rest[i]) + L(v0, rest[j]) - L(rest[i], rest[j])))
            det = sp.expand(G.det())
            if det.free_symbols:
                for root in sp.solve(det, a):
                    best = root if best is None or root > best else best
    return best


def whitney_equilateral_triangle():
    """Explicit coordinates; edge-midpoint rule is exact for quadratics on triangles."""
    P = [np.array([0.0, 0.0]), np.array([1.0, 0.0]), np.array([0.5, math.sqrt(3) / 2])]
    A = np.array([[1, 1, 1], [P[0][0], P[1][0], P[2][0]], [P[0][1], P[1][1], P[2][1]]])
    Ai = np.linalg.inv(A)                # lambda(x) = Ai @ (1, x, y)
    grad = [Ai[i, 1:] for i in range(3)]
    lam = lambda x: Ai @ np.array([1, x[0], x[1]])
    area = abs(np.linalg.det(A)) / 2
    mids = [(P[0] + P[1]) / 2, (P[1] + P[2]) / 2, (P[0] + P[2]) / 2]
    edges = [(0, 1), (0, 2), (1, 2)]
    def w(e, x):
        i, j = e
        l = lam(x)
        return l[i] * grad[j] - l[j] * grad[i]
    M = np.array([[area * sum(w(e, x) @ w(f, x) for x in mids) / 3 for f in edges] for e in edges])
    G = np.array([[g1 @ g2 for g2 in grad] for g1 in grad])
    return M / area, G, area   # M / vol


# ----------------------------------------------------------------------------------------------------------- T978
def causal_matrix(points, rel):
    n = len(points)
    return [[i != j and rel(points[i], points[j]) for j in range(n)] for i in range(n)]


def bd(prec):
    n = len(prec)
    Ncount = [0, 0, 0, 0]
    B = np.zeros((n, n))
    for x in range(n):
        B[x, x] = -2
    for a in range(n):
        for b in range(n):
            if prec[a][b]:
                k = sum(1 for z in range(n) if prec[a][z] and prec[z][b])
                if k < 4:
                    Ncount[k] += 1
                B[b, a] = {0: 4, 1: -8, 2: 4}.get(k, 0)
    s2 = n - 2 * Ncount[0] + 4 * Ncount[1] - 2 * Ncount[2]
    s4 = n - Ncount[0] + 9 * Ncount[1] - 16 * Ncount[2] + 8 * Ncount[3]
    ev = np.linalg.eigvalsh(B + B.T)
    return Ncount, s2, s4, int((ev < -1e-9).sum()), int((ev > 1e-9).sum()), np.linalg.matrix_rank(B)


def chain(n):
    return [[i < j for j in range(n)] for i in range(n)]


def diamond(r):
    pts = [(t, x) for t in range(2 * r + 1) for x in range(-t, t + 1, 2)]
    return causal_matrix(pts, lambda p, q: q[0] >= p[0] and abs(q[1] - p[1]) <= q[0] - p[0] and p != q)


# ----------------------------------------------------------------------------------------------------------- T979
def two_order(p):
    n = len(p)
    return [[i < j and p[i] < p[j] for j in range(n)] for i in range(n)]


def realizers(p):
    n = len(p)
    prec = two_order(p)
    exts = []
    for perm in itertools.permutations(range(n)):
        pos = {e: i for i, e in enumerate(perm)}
        if all(pos[a] < pos[b] for a in range(n) for b in range(n) if prec[a][b]):
            exts.append(pos)
    count = 0
    for x in range(len(exts)):
        for y in range(x, len(exts)):
            u, v = exts[x], exts[y]
            if all(((u[a] < u[b]) and (v[a] < v[b])) == prec[a][b] for a in range(n) for b in range(n) if a != b):
                count += 1
    autos = sum(1 for g in itertools.permutations(range(n)) if all(prec[a][b] == prec[g[a]][g[b]] for a in range(n) for b in range(n)))
    return len(exts), count, autos


def mirror_isomorphic(p):
    n = len(p)
    inv = [0] * n
    for i, x in enumerate(p):
        inv[x] = i
    A, B = two_order(p), two_order(inv)
    return all(A[a][b] == B[p[a]][p[b]] for a in range(n) for b in range(n))
