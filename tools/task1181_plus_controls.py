"""Session 51 (T1181-T1210) independent controls.

Each function recomputes a Java certificate of the Session 51 typed flows by a different route (pure Python / sympy / numpy / scipy), so that the
JUnit values are not checked against themselves:
  * crystallographic restriction via Euler's phi on prime powers (psi(n)), not via integer companion matrices;
  * slice automorphism orders by facet-preserving vertex permutations (backtracking on the 1-skeleton);
  * the KK chain rule by explicit Weyl rescaling of sequential circle reductions;
  * Benincasa-Dowker layer coefficients from the product form of the vanishing polynomial (not from the moment linear system);
  * Gauss-Bonnet for triangulated surfaces with disclinations;
  * the Hantzsche-Wendt torsion-freeness by the diagonal fixed-point criterion;
  * the Epstein-zeta ordering of unit-area T^2 lattices by vectorised lattice sums;
  * the intrinsic CDT scale N* from Vol(S^n);
  * the CFS Delsarte-Yudin LP (re-solved with HiGHS) and the exact admissibility of the degree-30 witness.
No Standard Model datum is used.
"""
from fractions import Fraction as Fr
from itertools import combinations
import math

import numpy as np


# ------------------------------------------------------------------------------------------------ T1190 crystallographic restriction
def factor(n):
    f, p = {}, 2
    while p * p <= n:
        while n % p == 0:
            f[p] = f.get(p, 0) + 1
            n //= p
        p += 1
    if n > 1:
        f[n] = f.get(n, 0) + 1
    return f


def psi(n):
    """Minimal rank of an integral matrix of order n (Hiller): sum of phi(p^k) over prime powers, minus 1 when n = 2 mod 4."""
    if n == 1:
        return 0
    s = sum((p - 1) * p ** (k - 1) for p, k in factor(n).items())
    return s - 1 if n % 4 == 2 else s


def admissible_orders(r, nmax):
    return [n for n in range(1, nmax + 1) if psi(n) <= r]


# ------------------------------------------------------------------------------------------------ T1191 slice automorphisms
def facet_automorphisms(nv, facets):
    F = {frozenset(f) for f in facets}
    adj = [[False] * nv for _ in range(nv)]
    for f in F:
        for a, b in combinations(f, 2):
            adj[a][b] = adj[b][a] = True
    count = 0
    img = [-1] * nv
    used = [False] * nv

    def bt(k):
        nonlocal count
        if k == nv:
            if {frozenset(img[v] for v in f) for f in F} == F:
                count += 1
            return
        for v in range(nv):
            if used[v]:
                continue
            if all(adj[u][k] == adj[img[u]][v] for u in range(k)):
                used[v] = True
                img[k] = v
                bt(k + 1)
                used[v] = False
    bt(0)
    return count


def simplex_boundary(n):
    return [c for c in combinations(range(n + 2), n + 1)]


def cross_polytope_3sphere():
    return [tuple(i + 4 * s[i] for i in range(4)) for s in [[(m >> j) & 1 for j in range(4)] for m in range(16)]]


def cycle_join(p, q):
    ep = [(i, (i + 1) % p) for i in range(p)]
    eq = [(p + i, p + (i + 1) % q) for i in range(q)]
    return [a + b for a in ep for b in eq]


# ------------------------------------------------------------------------------------------------ T1185 KK chain rule
def sequential_vacuum_exponents(D, k):
    """Reduce D -> D-1 -> ... -> D-k on circles of radii L_1..L_k (measured in the ORIGINAL D-metric). Track the exponent of every L_i in the Einstein-frame
    vacuum term of the target dimension. Returns the list of exponents (all equal to -2/(D-k-2) if the chain rule holds)."""
    import sympy as sp
    exps = [sp.Integer(0)] * k
    conv = [sp.Integer(0)] * k   # Einstein-frame radius L_i^E = prod_j L_j^{conv_ij} L_i: track only the exponent vector for the current step
    for step in range(k):
        d = D - step - 1                     # target dimension of this step
        # radius of circle 'step' in the current Einstein frame: L_step * prod_{j<step} L_j^{c_j}
        c = [sp.Integer(0)] * k
        c[step] = sp.Integer(1)
        for j in range(step):
            c[j] = conv[j]
        # V -> V * L_E^{-2/(d-2)}
        exps = [exps[i] + c[i] * sp.Rational(-2, d - 2) for i in range(k)]
        # the Einstein metric of dimension d is L_E^{2/(d-2)} times the reduced metric: lengths scale by L_E^{1/(d-2)}
        conv = [conv[i] + c[i] * sp.Rational(1, d - 2) for i in range(k)]
    return exps


# ------------------------------------------------------------------------------------------------ T1207 Benincasa-Dowker coefficients
def bd_coefficients_product_form(d):
    """P(s) = prod_{j=1}^{d/2+1} (s - 2j/d) expanded in the basis binom(s+i-1, i), normalised to c_0 = P(0) = 1."""
    import sympy as sp
    s = sp.Symbol('s')
    L = d // 2 + 2
    P = sp.expand(sp.prod([s - sp.Rational(2 * j, d) for j in range(1, d // 2 + 2)]))
    basis = [sp.expand(sp.binomial(s + i - 1, i).expand(func=True)) if i > 0 else sp.Integer(1) for i in range(L)]
    cs = sp.symbols('c0:%d' % L)
    eq = sp.Poly(sp.expand(sum(cs[i] * basis[i] for i in range(L)) - P), s).all_coeffs()
    sol = sp.solve(eq, cs, dict=True)[0]
    c = [sp.nsimplify(sol[x]) for x in cs]
    return [x / c[0] for x in c]


# ------------------------------------------------------------------------------------------------ T1198 Gauss-Bonnet with disclinations
def torus_triangulation(n, m):
    tri = []
    v = lambda i, j: (i % n) * m + (j % m)
    for i in range(n):
        for j in range(m):
            tri.append((v(i, j), v(i + 1, j), v(i, j + 1)))
            tri.append((v(i + 1, j), v(i + 1, j + 1), v(i, j + 1)))
    return n * m, tri


def euler_and_defect(nv, tris):
    edges = {frozenset(e) for t in tris for e in combinations(t, 2)}
    deg = [0] * nv
    for e in edges:
        for x in e:
            deg[x] += 1
    chi = nv - len(edges) + len(tris)
    return chi, sum(6 - x for x in deg)


ICOSAHEDRON = [(0, 1, 2), (0, 2, 3), (0, 3, 4), (0, 4, 5), (0, 5, 1), (1, 2, 6), (2, 3, 7), (3, 4, 8), (4, 5, 9), (5, 1, 10),
               (6, 7, 2), (7, 8, 3), (8, 9, 4), (9, 10, 5), (10, 6, 1), (11, 6, 7), (11, 7, 8), (11, 8, 9), (11, 9, 10), (11, 10, 6)]


# ------------------------------------------------------------------------------------------------ T1190 Hantzsche-Wendt
def diagonal_torsion_free(gens):
    """gens: list of (diag, t) with diag entries +/-1 and t rational. Generates the holonomy group (commuting diagonals) with translation parts mod Z and
    checks for every nontrivial element (A, t) that some coordinate has A_ii = 1 and t_i not in Z (no fixed point)."""
    r = len(gens[0][0])
    elems = {tuple([1] * r): tuple([Fr(0)] * r)}
    frontier = list(elems.items())
    while frontier:
        new = []
        for A, t in frontier:
            for B, s in gens:
                C = tuple(a * b for a, b in zip(A, B))
                u = tuple((a * x + y) % 1 for a, x, y in zip(A, s, t))     # (A,t)(B,s) = (AB, A s + t)
                if C not in elems:
                    elems[C] = u
                    new.append((C, u))
        frontier = new
    ok = all(any(A[i] == 1 and t[i] % 1 != 0 for i in range(r)) for A, t in elems.items() if A != tuple([1] * r))
    return len(elems), ok


# ------------------------------------------------------------------------------------------------ T1204 Epstein ordering
def epstein(a11, a12, a22, s, K=300):
    m, n = np.meshgrid(np.arange(-K, K + 1), np.arange(-K, K + 1))
    q = a11 * m * m + 2 * a12 * m * n + a22 * n * n
    q = q[(m != 0) | (n != 0)].astype(float)
    return float(np.sum(q ** (-s)))


def epstein_ordering(D):
    s = D / 2.0
    ah = 2 / math.sqrt(3)
    return epstein(1, 0, 1, s), epstein(ah, ah / 2, ah, s), epstein(2, 0, 0.5, s)


# ------------------------------------------------------------------------------------------------ T1187 intrinsic CDT scale
def vol_sphere(n):
    return 2 * math.pi ** ((n + 1) / 2) / math.gamma((n + 1) / 2)


def n_star(n):
    """Least N with (a/R)^n < 1, where N a^n sqrt(n+1) / (n! 2^(n/2)) = Vol(S^n) R^n."""
    M = vol_sphere(n) * math.factorial(n) * 2 ** (n / 2) / math.sqrt(n + 1)
    return math.floor(M) + 1


# ------------------------------------------------------------------------------------------------ T1208 CFS LP
A_, B_ = 1.0, 1.0 / 3.0


def lagrangian(c):
    t = ((A_ - B_) ** 2 + (A_ + B_) ** 2 * c) / 2
    return 16 * np.maximum(0, t * t - 4 * A_ * A_ * B_ * B_)


def lp_lower_bound(D, M=3000):
    from numpy.polynomial import legendre as Lg
    from scipy.optimize import linprog
    c = np.concatenate([np.cos(np.linspace(0, np.pi, M)), np.linspace(-1, 1, M)])
    P = np.array([Lg.legval(c, [0] * l + [1]) for l in range(D + 1)]).T
    res = linprog(-np.eye(D + 1)[0], A_ub=P, b_ub=lagrangian(c), bounds=[(None, None)] + [(0, None)] * D, method='highs')
    return float(res.x[0])


def witness_check(coeffs, grid=200001):
    from numpy.polynomial import legendre as Lg
    cc = np.linspace(-1, 1, grid)
    val = Lg.legval(cc, [float(x) for x in coeffs])
    return all(x >= 0 for x in coeffs[1:]), float((lagrangian(cc) - val).min())
