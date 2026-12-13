"""Session 47 (T1061-T1090) independent controls.

Nothing here reads Java output. Each control rebuilds its object from first principles in Python (fractions / sympy, exact unless a function is
explicitly labelled NUMERICAL):

* octonion_blocks          - octonions from the Fano-plane table, G2 = Der(O) and su(3)_e = stabiliser of e (exact nullspaces); real
                             decomposition O = (1, e) + 6 per copy, hence the four-copy block ranks (12, 4, 6, 6, 2, 2).
* charge_plane             - anomaly rows from (ranks, chirality, colour/weak type); the plane P = span{T3R, B-L} is anomaly free
                             identically (cubic polarisation vanishes); the three Majorana rays on P.
* spectral_couplings       - k3, k2, k1, sin^2 theta_W and GUT ratio on a derived ray, from ranks and charges only.
* inv3_dimension           - dim of g-invariant symmetric 3-tensors of su(3)+su(2)+u(1)^3 built from Gell-Mann / Pauli matrices (= 17).
* alpha_conic              - symbolic: lambda^2 class 6(8a+3)(12a+7) on the conic, Wick minors threshold 7/12.
* cfs_* controls           - kernel scaling identity, Sturm certification of the Session 47 Delsarte-Yudin witness, exact action of the
                             Session 47 upper witness, support bound, uniform instability coefficient.
* lp_saturation            - NUMERICAL: LP value of the Delsarte-Yudin bound up to degree 40 (scipy HiGHS on a grid).
* curved_bd_*              - exact flat census of E[S_BD] by enumeration of all permutations; exact first-order curved coefficient by
                             an independent polynomial-integration implementation.
* eilenberg_exact          - exact (integer) replacement of the Session 46 floating-point rank used for T1039.
"""
import itertools, math
from fractions import Fraction as Fr
import sympy as sp

# ------------------------------------------------------------------------------------------------- octonions
FANO = [(1, 2, 3), (1, 4, 5), (1, 7, 6), (2, 4, 6), (2, 5, 7), (3, 4, 7), (3, 6, 5)]
def oct_table():
    T = [[None] * 8 for _ in range(8)]
    for i in range(8): T[0][i] = (1, i); T[i][0] = (1, i)
    for i in range(1, 8): T[i][i] = (-1, 0)
    for a, b, c in FANO:
        for x, y, z in ((a, b, c), (b, c, a), (c, a, b)): T[x][y] = (1, z); T[y][x] = (-1, z)
    return T
def omul(x, y, T=oct_table()):
    r = [Fr(0)] * 8
    for i in range(8):
        if x[i] == 0: continue
        for j in range(8):
            if y[j] == 0: continue
            s, k = T[i][j]; r[k] += s * x[i] * y[j]
    return r
def nullspace(rows, n):
    M = sp.Matrix(rows) if rows else sp.zeros(0, n)
    return [list(v) for v in M.nullspace()] if rows else [list(sp.eye(n)[:, i]) for i in range(n)]
def unit(i): v = [Fr(0)] * 8; v[i] = Fr(1); return v
def derivations(fix=None):
    """D in gl(8): D(xy) = D(x) y + x D(y) on basis pairs; optionally D(e_fix) = 0."""
    rows = []
    for i in range(8):
        for j in range(8):
            p = omul(unit(i), unit(j))
            for k in range(8):
                row = [0] * 64
                for m in range(8):                                   # (D p)_k = sum_m D[k][m] p_m
                    if p[m]: row[k * 8 + m] += p[m]
                for m in range(8):                                   # -(D e_i e_j)_k - (e_i D e_j)_k
                    q = omul(unit(m), unit(j))
                    if q[k]: row[m * 8 + i] -= q[k]
                    q = omul(unit(i), unit(m))
                    if q[k]: row[m * 8 + j] -= q[k]
                if any(row): rows.append(row)
    if fix is not None:
        for k in range(8):
            row = [0] * 64; row[k * 8 + fix] = 1; rows.append(row)
    return [sp.Matrix(8, 8, v) for v in nullspace(rows, 64)]
def octonion_blocks(e=7):
    g2 = derivations(); su3 = derivations(fix=e)
    fixed = nullspace([list(D.row(k)) for D in su3 for k in range(8)], 8)     # common kernel = vectors annihilated by su(3)_e
    per_copy = (8 - len(fixed), len(fixed))                                   # (triplet real dim, singlet real dim)
    # four-copy module: + sector = two copies (weak doublet), - sector = two copies sigma, tau (weak singlets)
    ranks = (2 * per_copy[0], 2 * per_copy[1], per_copy[0], per_copy[0], per_copy[1], per_copy[1])
    return dict(g2=len(g2), su3=len(su3), fixed=len(fixed), per_copy=per_copy, ranks=ranks)

# ------------------------------------------------------------------------------------------------- charges
CHIR = (1, 1, -1, -1, -1, -1); COLOUR = (3, 1, 3, 3, 1, 1); WEAK = (2, 2, 1, 1, 1, 1)
def anomaly_rows(ranks):
    d = [Fr(r, 2) for r in ranks]
    a33 = [CHIR[b] * d[b] / 6 if COLOUR[b] == 3 else 0 for b in range(6)]
    a22 = [CHIR[b] * d[b] / 4 if WEAK[b] == 2 else 0 for b in range(6)]
    gr = [CHIR[b] * d[b] for b in range(6)]
    return a33, a22, gr
def charge_plane(ranks=(12, 4, 6, 6, 2, 2)):
    s, t = sp.symbols("s t")
    T3R = (0, 0, 1, -1, 1, -1); BL = (1, -3, 1, 1, -3, -3)
    y = [s * T3R[b] + t * BL[b] for b in range(6)]
    lin = [sp.expand(sum(r[b] * y[b] for b in range(6))) for r in anomaly_rows(ranks)]
    cubic = sp.expand(sum(CHIR[b] * sp.Rational(ranks[b], 2) * y[b] ** 3 for b in range(6)))
    rays = {}
    for name, cond in (("d1=0", y[4]), ("d2=0", y[5]), ("d1+d2=0", y[4] + y[5])):
        ls, lt = sp.diff(cond, s), sp.diff(cond, t)                      # condition linear in (s, t): ray (s, t) = (lt, -ls)
        v = [sp.expand(c.subs({s: lt, t: -ls})) for c in y]
        g = sp.gcd([sp.Integer(c) for c in v if c != 0]); lead = next(c for c in v if c != 0)
        rays[name] = [int(c / g * sp.sign(lead)) for c in v]
    return dict(linear=lin, cubic=cubic, rays=rays)
def spectral_couplings(y6, ranks=(12, 4, 6, 6, 2, 2)):
    d = [Fr(r, 2) for r in ranks]
    trip = sum(d[b] / 3 for b in range(6) if COLOUR[b] == 3); dbl = sum(d[b] / 2 for b in range(6) if WEAK[b] == 2)
    k3 = trip / 2; k2 = dbl / 2; k1 = sum(d[b] * Fr(y6[b], 6) ** 2 for b in range(6))
    higgs = y6[2] - y6[0]
    return dict(triplets=trip, k3=k3, k2=k2, k1=k1, sin2=k2 / (k1 + k2), gut=Fr(5, 3) * k2 / k1, higgs_neutral=abs(higgs) == 3)

# ------------------------------------------------------------------------------------------------- Inv_3
def gell_mann():
    I = sp.I; L = []
    def m(entries): M = sp.zeros(3); [M.__setitem__((i, j), v) for (i, j), v in entries.items()]; return M
    L += [m({(0, 1): 1, (1, 0): 1}), m({(0, 1): -I, (1, 0): I}), m({(0, 0): 1, (1, 1): -1}), m({(0, 2): 1, (2, 0): 1}), m({(0, 2): -I, (2, 0): I}),
          m({(1, 2): 1, (2, 1): 1}), m({(1, 2): -I, (2, 1): I}), sp.diag(1, 1, -2) / sp.sqrt(3)]
    return L
def inv3_dimension(n_abelian=3):
    g = gell_mann(); s = [sp.Matrix([[0, 1], [1, 0]]), sp.Matrix([[0, -sp.I], [sp.I, 0]]), sp.Matrix([[1, 0], [0, -1]])]
    gens = [("c", x) for x in g] + [("w", x) for x in s]; d = len(gens) + n_abelian
    f = [[[sp.Integer(0)] * d for _ in range(d)] for _ in range(d)]            # [X_a, X_b] = sum f_abc X_c with X = i*T/2 (real structure constants)
    def coords(kind, M):
        basis = [x for k, x in gens if k == kind]; off = 0 if kind == "c" else 8
        return {off + i: sp.nsimplify(sp.simplify((B.H * M).trace() / (B.H * B).trace())) for i, B in enumerate(basis)}
    for a in range(len(gens)):
        for b in range(len(gens)):
            ka, A = gens[a]; kb, B = gens[b]
            if ka != kb: continue
            C = (sp.I * A / 2) * (sp.I * B / 2) - (sp.I * B / 2) * (sp.I * A / 2)
            for c, v in coords(ka, C / (sp.I / 2)).items(): f[a][b][c] = sp.nsimplify(sp.simplify(v))
    triples = list(itertools.combinations_with_replacement(range(d), 3)); col = {t: k for k, t in enumerate(triples)}
    rows = []
    for x in range(d):
        for t in triples:
            row = [0] * len(triples)
            for pos in range(3):
                for e in range(d):
                    q = f[x][t[pos]][e]
                    if q != 0:
                        u = list(t); u[pos] = e; row[col[tuple(sorted(u))]] += q
            if any(r != 0 for r in row): rows.append(row)
    rank = sp.Matrix(rows).rank() if rows else 0
    return len(triples) - rank

# ------------------------------------------------------------------------------------------------- transport alpha
def alpha_conic():
    a, u, v = sp.symbols("alpha u v")
    lam2 = 6 * (8 * a + 3) * (12 * a + 7)
    on_conic = sp.simplify(lam2.subs(a, (u ** 2 - 3) / 8) - 6 * u ** 2 * v ** 2).subs(v ** 2, (3 * u ** 2 + 5) / 2)   # 0: lambda^2 = 6 (u v)^2
    on_conic = sp.simplify(on_conic)
    # Wick-rotated Euclidean simplex Gram leading minors (type 1 / type 2)
    m1 = [a, (4 * a - 1) / 4, (3 * a - 1) / 4, (8 * a - 3) / 16]; m2_last = (12 * a - 7) / 16
    thr = max([sp.solve(sp.Eq(x, 0), a)[0] for x in m1 + [m2_last]])
    return dict(lam2_on_conic=on_conic, threshold=thr, a34=lam2.subs(a, sp.Rational(3, 4)), uv34=(13, 16) if 3 * 13 ** 2 - 2 * 16 ** 2 == -5 else None)

# ------------------------------------------------------------------------------------------------- CFS
def L_ab(a, b, c):
    t = ((a - b) ** 2 + (a + b) ** 2 * c) / 2; v = t * t - 4 * a * a * b * b
    return 16 * v if v > 0 else Fr(0)
def cfs_scaling(a=Fr(1), b=Fr(1, 3)):
    g = (-a * a + 6 * a * b - b * b) / (a + b) ** 2; sc = 4 * (a + b) ** 4
    ok = all(L_ab(a, b, Fr(k, 40)) == (sc * (1 + Fr(k, 40)) * (Fr(k, 40) - g) if Fr(k, 40) > g else 0) for k in range(-40, 41))
    return dict(gamma=g, scale=sc, identity=ok, lip=16 * (a * a + b * b) * (a + b) ** 2 == sc * (3 - g))
def _read(path):
    return [l.split() for l in open(path) if l.strip() and not l.startswith("#")]
def stereo(s, t, flip):
    d = s * s + t * t + 1; p = (2 * s / d, 2 * t / d, (s * s + t * t - 1) / d); return tuple(-x for x in p) if flip else p
def cfs_upper(path, a=Fr(1), b=Fr(1, 3)):
    rows = _read(path); P = [stereo(Fr(r[0]), Fr(r[1]), r[3] == "1") for r in rows]; w = [Fr(r[2]) for r in rows]
    assert sum(w) == 1 and all(x > 0 for x in w)
    S = sum(w[i] * w[j] * L_ab(a, b, sum(x * y for x, y in zip(P[i], P[j]))) for i in range(len(P)) for j in range(len(P)))
    return S, len(P)
def cfs_lower(path, a=Fr(1), b=Fr(1, 3)):
    g = [sp.Rational(x) for x in _read(path)[0]]; c = sp.Symbol("c")
    G = sum(gl * sp.legendre(l, c) for l, gl in enumerate(g)); t = ((a - b) ** 2 + (a + b) ** 2 * c) / 2
    Lp = 16 * (t * t - 4 * a * a * b * b); cs = sp.Rational((-a * a + 6 * a * b - b * b) / (a + b) ** 2)
    def pos(p, lo, hi):
        P = sp.Poly(sp.expand(p), c); return P.eval(lo) > 0 and P.eval(hi) > 0 and P.count_roots(lo, hi) == 0
    return dict(g0=g[0], nonneg=all(x >= 0 for x in g[1:]), below=pos(-G, -1, cs) and pos(sp.expand(Lp) - G, cs, 1))
def uniform_coefficient(gamma, l):
    c = sp.Symbol("c"); return sp.Rational(2 * l + 1, 2) * sp.integrate((1 + c) * (c - gamma) * sp.legendre(l, c), (c, gamma, 1))
def support_bound(S_up, a=Fr(1), b=Fr(1, 3)):
    q = L_ab(a, b, Fr(1)) / S_up; return -((-q.numerator) // q.denominator)
def lp_saturation(degrees=(14, 30, 40)):
    """NUMERICAL (scipy HiGHS on a grid; not a certificate): Delsarte-Yudin LP value for (a, b) = (1, 1/3)."""
    import numpy as np
    from numpy.polynomial import legendre as Lg
    from scipy.optimize import linprog
    grid = np.unique(np.concatenate([np.linspace(-1, 1, 6001), np.linspace(0.45, 0.55, 2001)]))
    Lc = np.where(grid > 0.5, 16 * (((2 + 8 * grid) / 9) ** 2 - 4 / 9), 0.0); out = {}
    for D in degrees:
        A = np.stack([Lg.legval(grid, np.eye(D + 1)[l]) for l in range(D + 1)], axis=1)
        r = linprog(np.r_[-1, np.zeros(D)], A_ub=A, b_ub=Lc, bounds=[(None, None)] + [(0, None)] * D, method="highs"); out[D] = -r.fun
    return out

# ------------------------------------------------------------------------------------------------- causal sets
def bd_action(p):
    n = len(p); less = lambda x, y: x < y and p[x] < p[y]; S = n; cnt = [0, 0, 0]
    for x in range(n):
        for y in range(n):
            if less(x, y):
                k = sum(1 for z in range(n) if less(x, z) and less(z, y))
                if k < 3: cnt[k] += 1
    return S - 2 * cnt[0] + 4 * cnt[1] - 2 * cnt[2]
def flat_census(nmax=7):
    return {n: Fr(sum(bd_action(p) for p in itertools.permutations(range(n))), math.factorial(n)) for n in range(1, nmax + 1)}
def curved_first_order(N, w_terms):
    """Exact d/deps E[S_BD] at eps = 0 for density (1 + eps w)/V on [0,1]^2, w = sum c u^a v^b (independent sympy implementation)."""
    u1, u2, v1, v2 = sp.symbols("u1 u2 v1 v2", positive=True)
    w = lambda u, v: sum(c * u ** a * v ** b for a, b, c in w_terms)
    Vt = sp.integrate(sp.integrate(w(sp.Symbol("x"), sp.Symbol("y")), (sp.Symbol("x"), 0, 1)), (sp.Symbol("y"), 0, 1))
    p = (u2 - u1) * (v2 - v1)
    def region(f): return sp.integrate(sp.integrate(sp.integrate(sp.integrate(f, (u1, 0, u2)), (u2, 0, 1)), (v1, 0, v2)), (v2, 0, 1))
    dp = sp.integrate(sp.integrate(w(sp.Symbol("x"), sp.Symbol("y")), (sp.Symbol("x"), u1, u2)), (sp.Symbol("y"), v1, v2)) - Vt * p
    S1 = 0
    for k, ck in ((0, -2), (1, 4), (2, -2)):
        if N - 2 < k: continue
        B = sp.binomial(N - 2, k) * p ** k * (1 - p) ** (N - 2 - k)
        dB = sp.diff(sp.binomial(N - 2, k) * sp.Symbol("P") ** k * (1 - sp.Symbol("P")) ** (N - 2 - k), sp.Symbol("P")).subs(sp.Symbol("P"), p)
        integrand = (w(u1, v1) + w(u2, v2) - 2 * Vt) * B + dB * dp
        S1 += ck * N * (N - 1) * region(sp.expand(integrand))
    return sp.nsimplify(S1)

# ------------------------------------------------------------------------------------------------- Eilenberg exact (T1039 replacement)
def cd_table(n):
    """Integer structure constants of the 2^n Cayley-Dickson algebra, (a,b)(c,d) = (ac - d* b, da + b c*)."""
    if n == 0: return {(0, 0): {0: 1}}
    m = cd_table(n - 1); k = 2 ** (n - 1)
    def mul(x, y):
        r = {}
        for i, xi in x.items():
            for j, yj in y.items():
                for kk, v in m.get((i, j), {}).items(): r[kk] = r.get(kk, 0) + xi * yj * v
        return {a: b for a, b in r.items() if b}
    conj = lambda x: {i: (v if i == 0 else -v) for i, v in x.items()}
    T = {}
    for i in range(2 * k):
        for j in range(2 * k):
            a, b = ({i: 1}, {}) if i < k else ({}, {i - k: 1}); c, d = ({j: 1}, {}) if j < k else ({}, {j - k: 1})
            r = {}
            for kk, v in mul(a, c).items(): r[kk] = r.get(kk, 0) + v
            for kk, v in mul(conj(d), b).items(): r[kk] = r.get(kk, 0) - v
            for kk, v in mul(d, a).items(): r[k + kk] = r.get(k + kk, 0) + v
            for kk, v in mul(b, conj(c)).items(): r[k + kk] = r.get(k + kk, 0) + v
            T[(i, j)] = {a2: b2 for a2, b2 in r.items() if b2}
    return T
def tensor_table(A, nA, B, nB):
    T = {}
    for (i, j), x in A.items():
        for (a, b), y in B.items():
            T[(i * nB + a, j * nB + b)] = {k * nB + c: u * v for k, u in x.items() for c, v in y.items()}
    return T
def eilenberg_exact(T, n, triples):
    def mul(x, y):
        r = {}
        for i, xi in x.items():
            for j, yj in y.items():
                for k, v in T.get((i, j), {}).items(): r[k] = r.get(k, 0) + xi * yj * v
        return r
    rows = []; perms = list(itertools.permutations(range(3)))
    for t in triples:
        cols = []
        for br in (0, 1):
            for p in perms:
                u, v, w = ({t[p[0]]: 1}, {t[p[1]]: 1}, {t[p[2]]: 1})
                cols.append(mul(mul(u, v), w) if br == 0 else mul(u, mul(v, w)))
        for k in range(n):
            row = [c.get(k, 0) for c in cols]
            if any(row): rows.append(row)
    return 12 - sp.Matrix(rows).rank()
def eilenberg_all(sample=400):
    import random
    H = cd_table(2); O = cd_table(3); C = cd_table(1)
    TT = tensor_table(tensor_table(C, 2, H, 4), 8, O, 8)
    rng = random.Random(7); trip = [tuple(rng.randrange(64) for _ in range(3)) for _ in range(sample)]
    return dict(H=eilenberg_exact(H, 4, list(itertools.product(range(4), repeat=3))), O=eilenberg_exact(O, 8, list(itertools.product(range(8), repeat=3))), T=eilenberg_exact(TT, 64, trip))

def main():
    print(octonion_blocks()); print(charge_plane()); print(spectral_couplings((1, -3, 4, -2, 0, -6))); print(alpha_conic())
if __name__ == "__main__":
    main()
