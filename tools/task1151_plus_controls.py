"""Independent Python controls for Session 50 (T1151-T1180).

Each function recomputes a Session 50 result from first principles without calling the Java engine:
  * sympy Einstein tensors and covariant divergences for the D-dimensional Bianchi-I system (T1154) and the dimension-general RVM (T1153);
  * a sympy Kaluza-Klein reduction of an explicit (d+1)-metric, compared with R_d - 2 Box(phi)/phi - phi^2 F^2 / 4 (T1162);
  * sympy exact solution of the canonical RVM ODE and its fixed points (T1156);
  * explicit numpy Clifford matrices: anticommutation, chirality, odd-dimensional centre (T1170);
  * mpmath Hurwitz-zeta eta invariants of the twisted circle Dirac operator and the spectral flow (T1172);
  * mpmath quadrature of the CFS instability function f_l near gamma = 1 against the scaling limit g(t) and the T1180 bounds;
  * a plain-Python reachability search of the general asynchronous cascade (T1161) and the BD next-order constants (T1179).
No Standard Model datum is used anywhere.
"""
import itertools
from fractions import Fraction as Fr

import numpy as np
import sympy as sp
import mpmath as mpm


# ------------------------------------------------------------------------------------------------- geometry helpers (sympy)
def ricci_scalar(g, xs):
    """Ricci scalar of the metric matrix g in coordinates xs (Levi-Civita, convention R^a_bcd = d_c Gamma^a_db - ...)."""
    n = len(xs); gi = sp.simplify(g.inv())
    Gam = [[[sp.simplify(sum(gi[a, e] * (sp.diff(g[e, b], xs[c]) + sp.diff(g[e, c], xs[b]) - sp.diff(g[b, c], xs[e])) for e in range(n)) / 2)
             for c in range(n)] for b in range(n)] for a in range(n)]
    def ric(b, d):
        s = 0
        for a in range(n):
            s += sp.diff(Gam[a][d][b], xs[a]) - sp.diff(Gam[a][a][b], xs[d])
            for e in range(n):
                s += Gam[a][a][e] * Gam[e][d][b] - Gam[a][d][e] * Gam[e][a][b]
        return s
    return sp.simplify(sum(gi[b, d] * ric(b, d) for b in range(n) for d in range(n))), Gam


def einstein_divergence_bianchi_I(n):
    """D = n + 1 Bianchi-I metric -dt^2 + sum a_i(t)^2 dx_i^2: returns nabla_mu G^mu_0 (must vanish identically)."""
    t = sp.symbols('t'); xs = [t] + list(sp.symbols('x1:%d' % (n + 1))); a = [sp.Function('a%d' % i)(t) for i in range(1, n + 1)]
    g = sp.diag(-1, *[ai ** 2 for ai in a]); gi = g.inv(); N = n + 1
    Gam = [[[sum(gi[r, e] * (sp.diff(g[e, b], xs[c]) + sp.diff(g[e, c], xs[b]) - sp.diff(g[b, c], xs[e])) for e in range(N)) / 2 for c in range(N)] for b in range(N)] for r in range(N)]
    Ric = sp.zeros(N)
    for b in range(N):
        for d in range(N):
            s = 0
            for r in range(N):
                s += sp.diff(Gam[r][d][b], xs[r]) - sp.diff(Gam[r][r][b], xs[d])
                for e in range(N): s += Gam[r][r][e] * Gam[e][d][b] - Gam[r][d][e] * Gam[e][r][b]
            Ric[b, d] = sp.simplify(s)
    R = sp.simplify(sum(gi[b, d] * Ric[b, d] for b in range(N) for d in range(N)))
    Gup = sp.simplify(gi * (Ric - R * g / 2) * gi)
    div = sum(sp.diff(Gup[m, 0], xs[m]) for m in range(N))
    div += sum(Gam[m][m][l] * Gup[l, 0] for m in range(N) for l in range(N)) + sum(Gam[0][m][l] * Gup[m, l] for m in range(N) for l in range(N))
    return sp.simplify(div), sp.simplify(Gup[0, 0])


def rvm_density_exponent(D, w, nu):
    """Canonical RVM in D dims with c0 = 0: n_D H^2 = rho_m + rho_L, rho_L = nu n_D H^2, rho_tot' + (D-1) H (1+w) rho_m = 0.
    Returns e with rho_m ~ a^(-e) (sympy-solved)."""
    nD = sp.Rational((D - 1) * (D - 2), 2); e, H = sp.symbols('e H', positive=True)
    rho_m = (1 - nu) * nD * H ** 2                                   # Friedmann with rho_L = nu n_D H^2
    # d/dN of rho_tot = n_D H^2 and rho_m = (1-nu) n_D H^2 both scale as H^2 ~ a^(-e): d rho_tot/dN = -e n_D H^2
    eq = sp.Eq(-e * nD * H ** 2 + (D - 1) * (1 + w) * rho_m, 0)
    return sp.solve(eq, e)[0]


def kk_identity_check(d, case):
    """(d+1)-metric g_ab + phi^2 A_a A_b, g_a,y = phi^2 A_a, g_yy = phi^2 with explicit rational-polynomial data: checks
    R_(d+1) = R_d - 2 Box(phi) / phi - phi^2 F_ab F^ab / 4 exactly; returns (difference, F nonzero)."""
    xs = list(sp.symbols('x0:%d' % d)); y = sp.symbols('y'); X = xs + [y]
    g = sp.diag(*[1 + xs[(i + 1) % d] ** 2 for i in range(d)])
    phi = 2 + xs[0] ** 2 + (xs[1] if d > 1 else 0) ** 2 / 3
    A = [xs[1], xs[0] * xs[1]] + [0] * (d - 2) if case == 1 else [xs[1 % d]] + [0] * (d - 2) + [-xs[0]]
    A = A[:d]
    G = sp.zeros(d + 1)
    for a in range(d):
        for b in range(d): G[a, b] = g[a, b] + phi ** 2 * A[a] * A[b]
        G[a, d] = G[d, a] = phi ** 2 * A[a]
    G[d, d] = phi ** 2
    Rbig, _ = ricci_scalar(G, X)
    Rd, Gam = ricci_scalar(g, xs); gi = g.inv(); sq = sp.sqrt(g.det())
    box = sum(sp.diff(sq * gi[a, b] * sp.diff(phi, xs[b]), xs[a]) for a in range(d) for b in range(d)) / sq
    F = [[sp.diff(A[b], xs[a]) - sp.diff(A[a], xs[b]) for b in range(d)] for a in range(d)]
    F2 = sum(gi[a, c] * gi[b, e] * F[a][b] * F[c][e] for a in range(d) for b in range(d) for c in range(d) for e in range(d))
    diff = sp.simplify(Rbig - (Rd - 2 * box / phi - phi ** 2 * F2 / 4))
    return diff, any(F[a][b] != 0 for a in range(d) for b in range(d))


# ------------------------------------------------------------------------------------------------- RVM fixed points (T1156)
def rvm_fixed_points(D, w, nu, c0, ah):
    """Fixed points of the normalised canonical RVM flow x' ~ x^2 - x + c0 / ah (discriminant 1 - 4 c0 / ah), sympy-solved."""
    x = sp.symbols('x'); f = x ** 2 - x + sp.Rational(c0) / sp.Rational(ah)
    return sorted(sp.solve(f, x), key=lambda r: float(r))


# ------------------------------------------------------------------------------------------------- Clifford (T1170)
_S = [np.array([[0, 1], [1, 0]], complex), np.array([[0, -1j], [1j, 0]], complex), np.array([[1, 0], [0, -1]], complex)]
def _kron(*ms):
    r = np.eye(1, dtype=complex)
    for m in ms: r = np.kron(r, m)
    return r
def gammas(D):
    n = D // 2; I = np.eye(2, dtype=complex); g = []
    for k in range(n):
        g.append(_kron(*([_S[2]] * k + [_S[0]] + [I] * (n - k - 1))))
        g.append(_kron(*([_S[2]] * k + [_S[1]] + [I] * (n - k - 1))))
    if D % 2 == 1: g.append(_kron(*([_S[2]] * n)) if n > 0 else np.eye(1, dtype=complex))
    return g[:D]
def clifford_checks(D):
    g = gammas(D); N = g[0].shape[0]; ok = True
    for i in range(D):
        for j in range(D):
            ok &= np.allclose(g[i] @ g[j] + g[j] @ g[i], 2 * (i == j) * np.eye(N))
    chir = np.eye(N, dtype=complex)
    for x in g: chir = chir @ x
    chir = chir * (1j) ** (-(D * (D - 1) // 2) % 4)
    central = all(np.allclose(chir @ x, x @ chir) for x in g)
    anti = all(np.allclose(chir @ x, -x @ chir) for x in g)
    return ok, N, np.allclose(chir @ chir, np.eye(N)), anti if D % 2 == 0 else central


# ------------------------------------------------------------------------------------------------- APS / eta (T1172)
def circle_eta(a):
    """eta(0) of i d/dtheta + a on S^1 (spectrum n + a, n in Z): Hurwitz-zeta continuation, 0 for integer a."""
    f = a - mpm.floor(a)
    if f == 0: return mpm.mpf(0)
    return mpm.hurwitz(0, f) - mpm.hurwitz(0, 1 - f)
def spectral_flow(a0, a1):
    """Net number of eigenvalues n + a crossing 0 upwards as a increases from a0 to a1 (count of integers in (-a1, -a0])."""
    return int(np.floor(float(a1)) - np.floor(float(a0)))


# ------------------------------------------------------------------------------------------------- CFS tail (T1180)
def g_limit(t, K=220):
    t = mpm.mpf(t)
    return mpm.fsum((-1) ** k * 2 * t ** (k + 2) / (mpm.factorial(k) ** 2 * 2 ** k * (k + 1) * (k + 2)) for k in range(K))
def h_limit(t, K=220):
    t = mpm.mpf(t)
    return mpm.fsum((-1) ** k * k * 2 * t ** (k + 2) / (mpm.factorial(k) ** 2 * 2 ** k * (k + 1) * (k + 2)) for k in range(K))
def G_exact(l, t):
    """(2/(2l+1)) l^4 f_l(1 - t/l^2), f_l(gamma) = (2l+1)/2 int_gamma^1 (1+c)(c-gamma) P_l(c) dc, by quadrature."""
    mpm.mp.dps = 40
    gam = 1 - mpm.mpf(t) / l ** 2
    I = mpm.quad(lambda c: (1 + c) * (c - gam) * mpm.legendre(l, c), [gam, 1])
    return l ** 4 * I


# ------------------------------------------------------------------------------------------------- general cascade (T1161)
def cascade_terminals(rule, n, edges, levels, events):
    """Asynchronous cascade: site i fires (level -> level - 1, events - 1) when level > 0 and events > 0; rule 1 additionally quenches
    (sets to 0) the levels of the graph neighbours. Returns the set of reachable terminal states."""
    nb = [set() for _ in range(n)]
    for a, b in edges: nb[a].add(b); nb[b].add(a)
    start = (tuple(levels), tuple(events)); seen = {start}; stack = [start]; term = set()
    while stack:
        L, E = stack.pop(); moved = False
        for i in range(n):
            if L[i] > 0 and E[i] > 0:
                L2, E2 = list(L), list(E); L2[i] -= 1; E2[i] -= 1
                if rule == 1:
                    for j in nb[i]: L2[j] = 0
                s = (tuple(L2), tuple(E2)); moved = True
                if s not in seen: seen.add(s); stack.append(s)
        if not moved: term.add((L, E))
    return term, len(seen)


# ------------------------------------------------------------------------------------------------- BD next order (T1179)
def bd_next_order_constants(beta31, beta32):
    """A = beta32 sum_k c_k (k+1)(k+2), B' = beta31 sum_k c_k (k+1)(k+2) - beta32 sum_k c_k (k+1)(k+2) H_(k+2), c = (-2, 4, -2)."""
    c = [-2, 4, -2]; H = lambda m: sum(Fr(1, j) for j in range(1, m + 1))
    s1 = sum(c[k] * (k + 1) * (k + 2) for k in range(3)); s2 = sum(c[k] * (k + 1) * (k + 2) * H(k + 2) for k in range(3))
    return beta32 * s1, beta31 * s1 - beta32 * s2


# ------------------------------------------------------------------------------------------------- Two-Tier grading (T1178)
def centraliser_dim(k, n=4):
    """Real dimension of the centraliser of diag(1^k, -1^(n-k)) in M_n(C) (direct linear algebra)."""
    e = np.diag([1.0] * k + [-1.0] * (n - k)); rows = []
    for i in range(n):
        for j in range(n):
            r = np.zeros(n * n)
            for t in range(n):
                r[i * n + t] += e[t, j]; r[t * n + j] -= e[i, t]
            rows.append(r)
    M = np.array(rows); return 2 * (n * n - np.linalg.matrix_rank(M))
