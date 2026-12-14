"""Session 53 (T1241-T1270) independent controls. Exact Fraction / sympy arithmetic (numpy only for floating continuum checks); no Java code is called.

Routes differ from the Java implementation: the causal-simplex Gram determinant and normal norm are derived symbolically in alpha, the joint-commutant intersection by
sympy nullspaces of the block system [B1 | -B2], the equivariant index by complex characters, the Bianchi identities from a symbolic Einstein tensor for every n, the
torus spectrum from an explicit numpy Laplacian and integer ranks, the dependency-graph cut by exhaustive subset search."""
import itertools
import math
import os
import re
from fractions import Fraction as Fr

import sympy as sp

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)

# ----------------------------------------------------------------------------------------------- T1245 / T1246 causal simplex arithmetic
ALPHA = sp.symbols('alpha', positive=True)


def simplex_closed_form(k):
    """(D(alpha), gamma(alpha)) for causal type k: Gram matrix of the 4-simplex edge vectors, reflection in the normal of the soldered face; gamma = -n^T g_E n."""
    low = [1] * k + [0] * (5 - k)

    def sq(x, y):
        if x == y:
            return 0
        return 1 if low[x] == low[y] else -ALPHA
    G = sp.Matrix(4, 4, lambda i, j: sp.Rational(1, 2) * (sq(0, i + 1) + sq(0, j + 1) - (0 if i == j else sq(i + 1, j + 1))))
    W = []
    for i in range(5):
        for j in range(i + 1, 5):
            if low[i] == low[j]:
                v = [0] * 4
                if i > 0:
                    v[i - 1] -= 1
                v[j - 1] += 1
                W.append(sp.Matrix(v))
    n = (sp.Matrix.hstack(*W).T * G).nullspace()[0]
    gnn = (n.T * G * n)[0]
    gE = G - 2 * (G * n) * (G * n).T / gnn
    return sp.factor(gE.det()), sp.factor(-(n.T * gE * n)[0])


def square_free(q):
    """Square-free part of a non-zero rational (sign kept)."""
    q = Fr(q)
    s = 1 if q > 0 else -1
    m = abs(q.numerator) * q.denominator
    out = 1
    for p, e in sp.factorint(m).items():
        if e % 2:
            out *= p
    return s * out


# ----------------------------------------------------------------------------------------------- T1244 intersection
def intersect_dim(B1, B2):
    """dim(span B1 cap span B2) for lists of sympy column vectors, via the kernel of [B1 | -B2] (pushed forward through B1)."""
    A = sp.Matrix.hstack(*B1)
    Bm = sp.Matrix.hstack(*B2)
    ker = sp.Matrix.hstack(A, -Bm).nullspace()
    if not ker:
        return 0
    imgs = [A * v[:A.shape[1], :] for v in ker]
    return sp.Matrix.hstack(*imgs).rank()


# ----------------------------------------------------------------------------------------------- T1251 circle eta invariant
def circle_eta(theta):
    """eta of -i d/dx on the circle with holonomy exp(2 pi i theta), 0 <= theta < 1: Hurwitz zeta, eta = 1 - 2 theta (0 at theta = 0)."""
    theta = Fr(theta) % 1
    return Fr(0) if theta == 0 else 1 - 2 * theta


# ----------------------------------------------------------------------------------------------- T1259 equivariant index (complex characters)
LATTICE = {2: ((-1, 0), (0, -1)), 3: ((0, -1), (1, -1)), 4: ((0, -1), (1, 0)), 6: ((1, -1), (1, 0))}


def mat_pow(g, j):
    r = ((1, 0), (0, 1))
    for _ in range(j):
        r = ((r[0][0] * g[0][0] + r[0][1] * g[1][0], r[0][0] * g[0][1] + r[0][1] * g[1][1]),
             (r[1][0] * g[0][0] + r[1][1] * g[1][0], r[1][0] * g[0][1] + r[1][1] * g[1][1]))
    return r


def equivariant_index(n, m):
    """Atiyah-Bott with complex floating characters (rounded): (1/n) sum_{j>0} chi^j det(1 - g^j) / (1 - lambda^-j) and the cohomological value."""
    z = complex(math.cos(2 * math.pi / n), math.sin(2 * math.pi / n))
    chi = z ** m
    ab = 0
    for j in range(1, n):
        gj = mat_pow(LATTICE[n], j)
        F = (1 - gj[0][0]) * (1 - gj[1][1]) - gj[0][1] * gj[1][0]
        ab += chi ** j * F / (1 - z ** (-j))
    ab /= n
    coh = (1 if m % n == 0 else 0) - (1 if (m + 1) % n == 0 else 0)
    return coh, ab


# ----------------------------------------------------------------------------------------------- T1255 Bianchi / freezing
def einstein_static_fibre(n):
    """Symbolic Einstein tensor of -dt^2 + a(t)^2 dx_n^2 + b(t)^2 dy^2 in terms of H, H_f, dH, dH_f; returns (G^0_0, G^i_i, G^f_f)."""
    t = sp.symbols('t')
    a = sp.Function('a')(t)
    b = sp.Function('b')(t)
    X = sp.symbols('x1:%d' % (n + 2))
    coords = [t] + list(X)
    N = n + 2
    g = sp.diag(-1, *([a ** 2] * n), b ** 2)
    gi = g.inv()
    Gam = [[[sum(gi[i, l] * (sp.diff(g[l, j], coords[k]) + sp.diff(g[l, k], coords[j]) - sp.diff(g[j, k], coords[l])) / 2 for l in range(N))
             for k in range(N)] for j in range(N)] for i in range(N)]

    def ric(i, j):
        return sp.simplify(sum(sp.diff(Gam[k][i][j], coords[k]) for k in range(N)) - sum(sp.diff(Gam[k][i][k], coords[j]) for k in range(N))
                           + sum(Gam[k][k][l] * Gam[l][i][j] for k in range(N) for l in range(N)) - sum(Gam[k][j][l] * Gam[l][i][k] for k in range(N) for l in range(N)))
    R = sp.Matrix(N, N, lambda i, j: ric(i, j) if i == j else 0)
    Rs = sp.simplify(sum(gi[i, i] * R[i, i] for i in range(N)))
    H, Hf, dH, dHf = sp.symbols('H H_f dH dH_f')

    def sub(e):
        e = e.subs({sp.diff(a, t, 2): (dH + H ** 2) * a, sp.diff(b, t, 2): (dHf + Hf ** 2) * b}).subs({sp.diff(a, t): H * a, sp.diff(b, t): Hf * b})
        return sp.expand(sp.simplify(e))
    G00 = sub((R[0, 0] - Rs * g[0, 0] / 2) * gi[0, 0])
    Gii = sub((R[1, 1] - Rs * g[1, 1] / 2) * gi[1, 1])
    Gff = sub((R[N - 1, N - 1] - Rs * g[N - 1, N - 1] / 2) * gi[N - 1, N - 1])
    return (G00, Gii, Gff), (H, Hf, dH, dHf)


def freezing(n, kappa, Lam, rhoC):
    """Closed-form frozen-fibre data: Lambda* = -n(n+1)/2 rho_C, H^2 = kappa (Lambda* + rho_C) / (n(n-1)/2) (with G^0_0 = -rho convention of the Java op)."""
    a = Fr(n * (n - 1), 2)
    b = Fr(n * (n + 1), 2)
    Ls = -b * Fr(rhoC)
    rho = Ls + Fr(rhoC)
    return Ls, rho, Fr(kappa) * rho / a


# ----------------------------------------------------------------------------------------------- T1257 cascade
def cascade(chi, lam, Ls):
    chi = Fr(chi)
    lam = Fr(lam)
    r = [Fr(1, 2 * math.floor(lam * Fr(L)) + 1) for L in Ls]
    prod = Fr(1)
    for x in r:
        prod *= x
    steps = []
    for perm in itertools.permutations(range(len(Ls))):
        c = chi
        s = 0
        for j in perm:
            if c >= 1:
                c *= r[j]
                s += 1
        steps.append(s)
    c = chi
    s = 0
    for j in range(len(Ls)):
        if c >= 1:
            c *= r[j]
            s += 1
    return prod, min(steps), max(steps), s, c


# ----------------------------------------------------------------------------------------------- T1263 causal torus (regular)
def regular_torus(N, T):
    """Edges and triangles of the regular causal torus (triangular lattice): vertex (t, i) -> t N + i."""
    V = N * T
    E = set()
    F = []
    for t in range(T):
        for i in range(N):
            v = t * N + i
            r = t * N + (i + 1) % N
            u = ((t + 1) % T) * N + i
            ur = ((t + 1) % T) * N + (i + 1) % N
            for e in ((v, r), (v, u), (r, u)):
                E.add(tuple(sorted(e)))
            F.append((v, r, u))
            F.append((r, ur, u))
    for t in range(T):
        for i in range(N):
            E.add(tuple(sorted((((t + 1) % T) * N + i, ((t + 1) % T) * N + (i + 1) % N))))
    return V, sorted(E), F


def torus_betti(N, T):
    V, E, F = regular_torus(N, T)
    eix = {e: k for k, e in enumerate(E)}
    d1 = sp.zeros(V, len(E))
    for k, (a, b) in enumerate(E):
        d1[a, k] = -1
        d1[b, k] = 1
    d2 = sp.zeros(len(E), len(F))
    for f, tri in enumerate(F):
        for x, y in ((tri[0], tri[1]), (tri[1], tri[2]), (tri[2], tri[0])):
            k = eix[tuple(sorted((x, y)))]
            d2[k, f] += 1 if x < y else -1
    assert (d1 * d2).is_zero_matrix
    r1, r2 = d1.rank(), d2.rank()
    return V, len(E), len(F), V - r1, len(E) - r1 - r2, len(F) - r2


def torus_lambda1(N, T):
    import numpy as np
    V, E, _ = regular_torus(N, T)
    L = np.zeros((V, V))
    for a, b in E:
        L[a, b] -= 1
        L[b, a] -= 1
        L[a, a] += 1
        L[b, b] += 1
    w = np.sort(np.linalg.eigvalsh(L))
    return w[1], w


# ----------------------------------------------------------------------------------------------- T1262 2D CDT
def cdt2d_mean(g, L):
    import numpy as np
    a = np.arange(1, L + 1, dtype=float)
    lf = np.concatenate([[0.0], np.cumsum(np.log(np.arange(1, 2 * L + 2)))])
    A, B = np.meshgrid(a, a, indexing='ij')
    Ai, Bi = A.astype(int), B.astype(int)
    K = np.exp(0.5 * np.log(A * B) + (A + B) * math.log(g) + lf[Ai + Bi] - lf[Ai] - lf[Bi] - np.log(A + B))
    w, v = np.linalg.eigh(K)
    p = v[:, -1] ** 2
    return float((p * a).sum() / p.sum())


# ----------------------------------------------------------------------------------------------- T1266 / T1269 spectrum table (charges are the Java T1249 output rows, recomputed sums)
SPECTRUM_31 = [  # block, real rank, colour dim, weak dim, chirality, complex dim, hypercharge on ray (3, 1)
    (0, 12, 3, 2, 1, 6, 1), (1, 4, 1, 2, 1, 2, -3), (2, 6, 3, 1, -1, 3, 4), (3, 6, 3, 1, -1, 3, -2), (4, 2, 1, 1, -1, 1, 0), (5, 2, 1, 1, -1, 1, -6)]


def anomaly_sums(spec):
    grav = sum(c * d * y for _, _, _, _, c, d, y in spec)
    cubic = sum(c * d * y ** 3 for _, _, _, _, c, d, y in spec)
    col = sum(c * (d // cd) * y for _, _, cd, _, c, d, y in spec if cd == 3)
    weak = sum(c * (d // wd) * y for _, _, _, wd, c, d, y in spec if wd == 2)
    return grav, cubic, col, weak


def beta_one_loop(spec, n_colour=3, n_weak=2, higgs_doublets=1):
    T3 = sum(Fr(d, cd) * Fr(1, 2) for _, _, cd, _, _, d, _ in spec if cd == n_colour)
    T2 = sum(Fr(d, wd) * Fr(1, 2) for _, _, _, wd, _, d, _ in spec if wd == n_weak)
    b3 = Fr(-11 * n_colour, 3) + Fr(2, 3) * T3
    b2 = Fr(-11 * n_weak, 3) + Fr(2, 3) * T2 + Fr(1, 3) * Fr(1, 2) * higgs_doublets
    return T3, T2, b3, b2


# ----------------------------------------------------------------------------------------------- T1242 / T1270 DAG
def p1_edges_from_source():
    src = open(os.path.join(ROOT, 'groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java')).read()
    m = re.search(r'static final int\[\]\[\] P1_EDGES=\{(.*?)\};', src, re.S)
    base = [tuple(int(x) for x in p) for p in re.findall(r'\{(\d+),(\d+)\}', m.group(1))]
    m2 = re.search(r'int\[\]\[\] add=\{(.*?)\};', src, re.S)
    extra = [tuple(int(x) for x in p) for p in re.findall(r'\{(\d+),(\d+)\}', m2.group(1))]
    return base + extra


def min_vertex_cut(nodes, edges, status, sink=21, max_size=8):
    """Smallest set of non-derived nodes (sink excluded) meeting every source-to-sink path, by exhaustive search in increasing size."""
    indeg = {v: 0 for v in range(nodes)}
    for a, b in edges:
        indeg[b] += 1
    sources = [v for v in range(nodes) if indeg[v] == 0]
    cand = [v for v in range(nodes) if status[v] != 0 and v != sink]

    def reaches(removed):
        seen = set()
        stack = [s for s in sources if s not in removed]
        while stack:
            x = stack.pop()
            if x in seen:
                continue
            seen.add(x)
            if x == sink:
                return True
            stack.extend(b for a, b in edges if a == x and b not in removed)
        return False
    for k in range(max_size + 1):
        sols = [set(c) for c in itertools.combinations(cand, k) if not reaches(set(c))]
        if sols:
            return k, sols
    return None, []
