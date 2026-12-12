"""Session 44 (T981+) independent controls (no Java output is read; the Cayley-Dickson model of task969_plus_controls uses its own
sign conventions and coordinates c*32 + q*8 + o, so only basis-independent invariants are compared).

* T981/T985: the left multiplications of the Dixon model are signed permutations; they generate a finite group G (enumerated), so
  dim_R Comm(L_T) = <chi, chi> = |G|^-1 sum_g tr(g)^2 (character theory, not a linear solve) and dim Env_L = rank of span(G).
* T982: associator / flexible-defect ideals by numpy span closure under left and right multiplication.
* T986: g2^alpha and stab(e_u) cap g2^alpha from numerically computed Der(O).
* T1002: Inv_3 of su(3) + su(2) + u(1)^m from structure constants (numerical nullspace); colour cubic and Witten parity on the model.
* T1007: finite McKean-Singer with random symmetric odd Z_3-equivariant D (floating point).
* T1008: S3-set enumeration by brute force on subsets of S3.
* T1009/T1012: independently coded staircase CDT complexes and Betti numbers via floating-point ranks; Hodge kernel of d + d*.
* T1013: oriented fibres by brute force over pairs of permutations.
* T1014: the gap-decomposition proof of E[S_2D] = 1 checked exactly for N <= 60 and by enumeration for N <= 7.
* T1021: Riordan law checked against large-cutoff truncated products; recurrence D_{k+1} = D_k - g^2 D_{k-1}.
* T999: first-order Dirac moduli of M_n(R), M_n(C), H on the unordered double by a numerical real-linear solve.
"""
import itertools
import math
from fractions import Fraction as Fr

import numpy as np

import task969_plus_controls as t


# ------------------------------------------------------------------------------------------------------------- T981
def signed_perm(M):
    n = M.shape[0]
    perm = np.argmax(np.abs(M), axis=0)
    return perm, M[perm, np.arange(n)].astype(int)


def group(gens, cap=200000):
    n = len(gens[0][0])
    key = lambda g: g[0].tobytes() + g[1].astype(np.int8).tobytes()
    e = (np.arange(n), np.ones(n, int))
    seen = {key(e): e}
    frontier = [e]
    while frontier:
        nf = []
        for g in frontier:
            for h in gens:
                x = (h[0][g[0]], h[1][g[0]] * g[1])
                k = key(x)
                if k not in seen:
                    seen[k] = x
                    nf.append(x)
        frontier = nf
        if len(seen) > cap:
            raise ValueError('group too large')
    return list(seen.values())


def trace(g):
    return int(sum(g[1][j] for j in range(len(g[0])) if g[0][j] == j))


def dense(g):
    n = len(g[0])
    M = np.zeros((n, n))
    M[g[0], np.arange(n)] = g[1]
    return M


def t981():
    T = t.table((2, 4, 8))
    L = [signed_perm(t.Lm(T, a)) for a in range(64)]
    R = [signed_perm(t.Rm(T, a)) for a in range(64)]
    GL = group(L)
    GLR = group(L + R)
    comm_L = Fr(sum(trace(g) ** 2 for g in GL), len(GL))
    comm_LR = Fr(sum(trace(g) ** 2 for g in GLR), len(GLR))
    env = int(np.linalg.matrix_rank(np.array([dense(g).ravel() for g in GL])))
    return {'|G_L|': len(GL), 'comm_L': comm_L, 'comm_LR': comm_LR, 'env_L': env}


# ------------------------------------------------------------------------------------------------------------- T982
def span_rank(vs):
    return 0 if not vs else int(np.linalg.matrix_rank(np.array(vs, dtype=float)))


def ideal_dim(T, vs):
    n = T.shape[0]
    Ls = [t.Lm(T, a).astype(float) for a in range(n)]
    Rs = [t.Rm(T, a).astype(float) for a in range(n)]
    basis = np.zeros((0, n))
    cur = np.array(vs, dtype=float)
    while True:
        cand = np.vstack([basis, cur]) if len(cur) else basis
        u, s, vt = np.linalg.svd(cand, full_matrices=False)
        r = int((s > 1e-8).sum())
        new = vt[:r]
        if r == basis.shape[0]:
            return r
        basis = new
        cur = np.array([M @ b for b in basis for M in Ls + Rs])


def t982(dims):
    T = t.table(dims).astype(float)
    n = T.shape[0]
    mul = lambda x, y: np.einsum('a,b,abc->c', x, y, T)
    E = np.eye(n)
    ass, flex = [], []
    for a in range(n):
        for x in range(n):
            for b in range(n):
                v = mul(mul(E[a], E[x]), E[b]) - mul(E[a], mul(E[x], E[b]))
                ass.append(v)
                w = mul(mul(E[b], E[x]), E[a]) - mul(E[b], mul(E[x], E[a]))
                flex.append(v + w)
    ra, rf = span_rank(ass), span_rank(flex)
    ia = ideal_dim(T, [v for v in ass if np.abs(v).max() > 0][:400]) if ra else 0
    iff = ideal_dim(T, [v for v in flex if np.abs(v).max() > 0][:400]) if rf else 0
    return n, ra, ia, n - ia, rf, iff, n - iff


# ------------------------------------------------------------------------------------------------------------- T986
def t986(u):
    der = t.octonion_derivations()
    alpha = np.diag([1, 1, 1, 1, -1, -1, -1, -1.0])
    def cdim(ops, extra):
        M = np.array([(o @ extra - extra @ o).ravel() for o in ops]).T
        return len(ops) - int(np.linalg.matrix_rank(M, tol=1e-8))
    g2a = cdim(der, alpha)
    M = np.array([d[:, u] for d in der]).T
    coef = t._null(M)
    stab = [sum(coef[k, s] * der[k] for k in range(len(der))) for s in range(coef.shape[1])]
    return len(der), g2a, len(stab), cdim(stab, alpha)


# ------------------------------------------------------------------------------------------------------------ T1002
def inv3_dimension(f):
    """dim of symmetric invariant cubics for structure constants f[i][j] (vector of length dim)."""
    d = len(f)
    mons = [m for m in itertools.combinations_with_replacement(range(d), 3)]
    idx = {m: i for i, m in enumerate(mons)}
    rows = []
    for w in range(d):
        for m in mons:
            r = np.zeros(len(mons))
            for slot in range(3):
                br = f[w][m[slot]]
                for k in range(d):
                    if abs(br[k]) > 1e-12:
                        s = list(m)
                        s[slot] = k
                        r[idx[tuple(sorted(s))]] += br[k]
            if np.abs(r).max() > 0:
                rows.append(r)
    return len(mons) - int(np.linalg.matrix_rank(np.array(rows), tol=1e-8))


def structure_constants(ops):
    B = np.array([o.ravel() for o in ops]).T
    f = []
    for a in ops:
        row = []
        for b in ops:
            c = a @ b - b @ a
            x, *_ = np.linalg.lstsq(B, c.ravel(), rcond=None)
            assert np.allclose(B @ x, c.ravel(), atol=1e-8)
            row.append(x)
        f.append(row)
    return f


def gauge_inv3(m):
    """su(3) (from Der(O) stabiliser) + su(2) (Pauli-free: quaternion left units) + u(1)^m as a block-diagonal matrix algebra."""
    der = t.octonion_derivations()
    M = np.array([d[:, 7] for d in der]).T
    coef = t._null(M)
    su3 = [sum(coef[k, s] * der[k] for k in range(len(der))) for s in range(coef.shape[1])]
    T4 = t.table((4,)).astype(float)
    su2 = [t.Lm(T4, q) for q in (1, 2, 3)]
    n = 8 + 4 + m
    def emb(x, off):
        Z = np.zeros((n, n))
        Z[off:off + x.shape[0], off:off + x.shape[0]] = x
        return Z
    ops = [emb(x, 0) for x in su3] + [emb(x, 8) for x in su2]
    for k in range(m):
        Z = np.zeros((n, n))
        Z[12 + k, 12 + k] = 1
        ops.append(Z)
    return inv3_dimension(structure_constants(ops))


def colour_cubic_and_witten():
    T = t.table((2, 4, 8)).astype(float)
    idx = lambda c, q, o: c * 32 + q * 8 + o
    der = t.octonion_derivations()
    M = np.array([d[:, 7] for d in der]).T
    coef = t._null(M)
    su3 = [np.kron(np.eye(8), sum(coef[k, s] * der[k] for k in range(len(der)))) for s in range(coef.shape[1])]
    J = t.Lm(T, idx(1, 0, 0))
    G = -J @ t.Rm(T, idx(0, 3, 0))
    GJ = G @ J
    mx = 0.0
    for a, b, c in itertools.combinations_with_replacement(range(8), 3):
        val = np.trace(GJ @ su3[a] @ (su3[b] @ su3[c] + su3[c] @ su3[b]))
        mx = max(mx, abs(val))
    P = (np.eye(64) + G) / 2
    return mx, int(round(np.trace(P))) // 4


# ------------------------------------------------------------------------------------------------------------ T1007
def mckean_singer(n, seed=1, grading=(1, 1, 1, 1, -1, -1, -1, -1)):
    rng = np.random.default_rng(seed)
    g = np.diag(np.array(grading, dtype=float))
    def odd_sym():
        X = rng.integers(-3, 4, (8, 8)).astype(float)
        X = X + X.T
        return (X - g @ X @ g) / 2
    D0, A = odd_sym(), odd_sym()
    tau = np.roll(np.eye(n), 1, axis=0)
    D = np.kron(np.eye(n), D0) + np.kron(tau, A) + np.kron(tau.T, A)
    G = np.kron(np.eye(n), g)
    Tau = np.kron(tau, np.eye(8))
    assert np.allclose(D, D.T) and np.allclose(D @ G + G @ D, 0) and np.allclose(D @ Tau, Tau @ D)
    w, V = np.linalg.eigh(D)
    K = V[:, np.abs(w) < 1e-9]
    out = []
    for j in range(n):
        Tj = np.linalg.matrix_power(Tau, j)
        lhs = np.trace(K.T @ G @ Tj @ K) if K.shape[1] else 0.0
        out.append((round(lhs, 8), round(np.trace(G @ Tj), 8)))
    return out


# ------------------------------------------------------------------------------------------------------------ T1008
def s3_transitive_faithful_sizes():
    S3 = list(itertools.permutations(range(3)))
    comp = lambda a, b: tuple(a[b[i]] for i in range(3))
    inv = lambda a: tuple(sorted(range(3), key=lambda i: a[i]))
    subs = []
    for r in range(1, 7):
        for H in itertools.combinations(S3, r):
            if (0, 1, 2) in H and all(comp(a, b) in H for a in H for b in H):
                subs.append(set(H))
    sizes = set()
    for H in subs:
        core = set(H)
        for g in S3:
            core &= {comp(comp(g, h), inv(g)) for h in H}
        if len(core) == 1:
            sizes.add(6 // len(H))
    return len(subs), sorted(sizes)


# ------------------------------------------------------------------------------------------------- T1009 / T1012
def staircase(spatial, sd, nv, L, periodic):
    tops = []
    layers = L if periodic else L - 1
    for l in range(layers):
        lo, hi = l, (l + 1) % L
        for s in spatial:
            c = sorted(s)
            for i in range(sd + 1):
                tops.append(tuple(sorted([v + lo * nv for v in c[:i + 1]] + [v + hi * nv for v in c[i:]])))
    return tops


def betti(tops):
    d = len(tops[0]) - 1
    faces = [set() for _ in range(d + 1)]
    for s in tops:
        for k in range(1, len(s) + 1):
            for f in itertools.combinations(s, k):
                faces[k - 1].add(f)
    faces = [sorted(f) for f in faces]
    index = [{f: i for i, f in enumerate(fs)} for fs in faces]
    ranks = [0] * (d + 2)
    for k in range(1, d + 1):
        B = np.zeros((len(faces[k - 1]), len(faces[k])))
        for j, s in enumerate(faces[k]):
            for i in range(len(s)):
                B[index[k - 1][s[:i] + s[i + 1:]], j] = (-1) ** i
        ranks[k] = int(np.linalg.matrix_rank(B))
    return [len(faces[k]) - ranks[k] - ranks[k + 1] for k in range(d + 1)], [len(f) for f in faces]


def sphere(n):
    return [tuple(v for v in range(n + 2) if v != s) for s in range(n + 2)]


def polygon(m):
    return [tuple(sorted((i, (i + 1) % m))) for i in range(m)]


# ------------------------------------------------------------------------------------------------------------ T1013
def ordered_realizers(p):
    n = len(p)
    rel = [[i < j and p[i] < p[j] for j in range(n)] for i in range(n)]
    exts = [q for q in itertools.permutations(range(n)) if all(not rel[a][b] or q.index(a) < q.index(b) for a in range(n) for b in range(n))]
    out = []
    for u in exts:
        for v in exts:
            ok = all(((u.index(a) < u.index(b)) and (v.index(a) < v.index(b))) == rel[a][b] for a in range(n) for b in range(n) if a != b)
            if ok:
                out.append((u, v))
    autos = [g for g in itertools.permutations(range(n)) if all(rel[a][b] == rel[g[a]][g[b]] for a in range(n) for b in range(n))]
    return out, autos


# ------------------------------------------------------------------------------------------------------------ T1014
def bd_mean_formula(N):
    EN = lambda m: sum(Fr((N - 1 - g) * (g + 1 - m), (g + 2) * (g + 1)) for g in range(m, N - 1))
    return N - 2 * EN(0) + 4 * EN(1) - 2 * EN(2)


def bd_enumerate(N):
    tot = Fr(0)
    cnt = 0
    for p in itertools.permutations(range(N)):
        a = [0, 0, 0]
        for i in range(N):
            for j in range(i + 1, N):
                if p[i] < p[j]:
                    k = sum(1 for m in range(i + 1, j) if p[i] < p[m] < p[j])
                    if k < 3:
                        a[k] += 1
        tot += N - 2 * a[0] + 4 * a[1] - 2 * a[2]
        cnt += 1
    return tot / cnt


# ------------------------------------------------------------------------------------------------------------ T1021
def strip_matrix(g, cutoff):
    return np.array([[math.comb(l + m - 1, l - 1) * g ** (l + m) for m in range(1, cutoff + 1)] for l in range(1, cutoff + 1)])


def riordan_power(g, k, size, terms=60):
    """[s^l] P_k R_k^m for l, m <= size by the closed form P_k = g^(2k-1) s/(D_{k-1} D_k), R_k = g D_{k-1}/D_k."""
    D = [np.array([1.0, 0.0]), np.array([1.0, -g])]
    for _ in range(k):
        D.append(D[-1] - g * g * D[-2])
    def series_inv(lin):
        return np.array([(-lin[1] / lin[0]) ** n / lin[0] for n in range(terms)])
    def smul(a, b):
        return np.convolve(a, b)[:terms]
    s = np.zeros(terms)
    s[1] = 1.0
    P = g ** (2 * k - 1) * smul(smul(s, series_inv(D[k - 1])), series_inv(D[k]))
    R = g * smul(np.pad(D[k - 1], (0, terms - 2)), series_inv(D[k]))
    out = np.zeros((size, size))
    col = P.copy()
    for m in range(1, size + 1):
        col = smul(col, R)
        out[:, m - 1] = col[1:size + 1]
    return out


# ------------------------------------------------------------------------------------------------------------- T999
def dirac_moduli(kind, n):
    """Real dimension of first-order Dirac operators on the unordered double, numerically (kind 'R', 'C' or 'H')."""
    m = 2 * n if kind == 'H' else n
    gens = []
    if kind in 'RC':
        for a in range(n):
            for b in range(n):
                E = np.zeros((m, m), complex)
                E[a, b] = 1
                gens.append(E)
                if kind == 'C':
                    gens.append(1j * E)
    else:
        units = [np.eye(2), np.array([[0, 1j], [1j, 0]]), np.array([[0, 1], [-1, 0]], complex), np.array([[1j, 0], [0, -1j]])]
        for a in range(n):
            for b in range(n):
                E = np.zeros((n, n))
                E[a, b] = 1
                for u in units:
                    gens.append(np.kron(E, u))
    h = m * m
    N = 2 * h
    pi = [np.kron(np.eye(2), np.kron(g, np.eye(m))) for g in gens]
    U = np.zeros((N, N))
    S = np.zeros((N, N))
    for a in range(m):
        for b in range(m):
            x0, x1, y0, y1 = a * m + b, h + a * m + b, b * m + a, h + b * m + a
            U[x0, y1] = -1
            U[x1, y0] = 1
            S[x0, x1] = S[x1, x0] = 1
    opp = [U @ p.T @ U.conj().T for p in pi]
    basis = []
    for k in range(N):
        for l in range(k, N):
            E = np.zeros((N, N), complex)
            E[k, l] = E[l, k] = 1
            basis.append(E)
            if l > k:
                F = np.zeros((N, N), complex)
                F[k, l], F[l, k] = 1j, -1j
                basis.append(F)
    cols = []
    for Dm in basis:
        eqs = [U @ Dm.conj() - Dm @ U, S @ Dm + Dm @ S]
        for p in pi:
            c = Dm @ p - p @ Dm
            for o in opp:
                eqs.append(c @ o - o @ c)
        v = np.concatenate([e.ravel() for e in eqs])
        cols.append(np.concatenate([v.real, v.imag]))
    A = np.array(cols).T
    return len(basis) - int(np.linalg.matrix_rank(A, tol=1e-8))
