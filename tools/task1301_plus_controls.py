"""Session 55 (T1301-T1330) independent controls for the Hyperspherical Space Postulate (HSP) campaign.

Independence levels (none of these reads Java output tables or reuses the Java helpers):
  * FULL (symbolic, different chart): S^D curvature, Gauss/Codazzi, normal reversal and volume element are recomputed with sympy in HYPERSPHERICAL ANGLE
    coordinates (Java uses rational stereographic jets); the closed-FLRW Einstein tensor in (t, chi, theta, phi); the deformation first variation on S^2
    in polar coordinates; the Hopf reduction in Euler angles; the Nambu-Goto brane by Euler-Lagrange equations.
  * FULL (own exact algebra): integer Smith normal form homology of the boundary of the (D+1)-simplex and of the lens-space cell complex; harmonic
    polynomial kernels (degeneracies); explicit sigma.J matrices with sympy square roots (Dirac spectrum); quaternion isotropy algebras; RVM background by
    symbolic substitution; flux-radion stationary points by sympy solve.
  * OPERATOR-LEVEL: the product-geometry OP20 and Higgs checks read only the Session 54 native operator fixture (operators, no tables) and build the
    tensor products here; word traces on the 128-dimensional product are evaluated modulo a large prime (a non-zero residue proves non-vanishing; all-zero
    residues are corroborated by the exact factorisation Tr(A (x) B) = Tr A Tr B, which is checked exactly).
"""
import itertools
import json
import os
from fractions import Fraction as Fr

import sympy as sp

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
FIXTURE = os.path.join(ROOT, 'groupimp', 'src', 'test', 'resources', 'mathematics', 'session54_p1_operators.txt')


# ----------------------------------------------------------------------------------------------- symbolic Riemannian geometry
def is_zero(e):
    """Exact symbolic zero test robust to trigonometric forms (expand_trig, then exponential rewriting)."""
    e = sp.simplify(e)
    if e == 0:
        return True
    if sp.simplify(sp.expand_trig(e)) == 0:
        return True
    return sp.simplify(sp.expand(e.rewrite(sp.exp))) == 0


def christoffel(g, x):
    n = len(x)
    gi = g.inv()
    return [[[sp.simplify(sum(gi[k, l] * (sp.diff(g[l, i], x[j]) + sp.diff(g[l, j], x[i]) - sp.diff(g[i, j], x[l])) for l in range(n)) / 2)
              for j in range(n)] for i in range(n)] for k in range(n)]


def riemann_down(g, x, G=None):
    """R_{lkij} = g_{lm} R^m_{kij}, R^m_{kij} = d_i G^m_{jk} - d_j G^m_{ik} + G^m_{ip} G^p_{jk} - G^m_{jp} G^p_{ik}."""
    n = len(x)
    G = G or christoffel(g, x)
    up = {}
    for m, k, i, j in itertools.product(range(n), repeat=4):
        up[m, k, i, j] = sp.diff(G[m][j][k], x[i]) - sp.diff(G[m][i][k], x[j]) + sum(G[m][i][p] * G[p][j][k] - G[m][j][p] * G[p][i][k] for p in range(n))
    return {(l, k, i, j): sp.simplify(sum(g[l, m] * up[m, k, i, j] for m in range(n))) for l, k, i, j in itertools.product(range(n), repeat=4)}, up


def scalar_curvature(g, x):
    n = len(x)
    Rd, up = riemann_down(g, x)
    gi = g.inv()
    ric = sp.Matrix(n, n, lambda k, j: sum(up[i, k, i, j] for i in range(n)))
    return sp.simplify(sum(gi[k, j] * ric[k, j] for k in range(n) for j in range(n))), ric, Rd


def hyperspherical(D, R):
    """X(angles) for S^D(R) in R^{D+1}: x_1 = R cos a1, x_2 = R sin a1 cos a2, ..., x_{D+1} = R sin a1 ... sin aD."""
    a = sp.symbols('a1:%d' % (D + 1), real=True)
    X, s = [], R
    for k in range(D):
        X.append(s * sp.cos(a[k]))
        s = s * sp.sin(a[k])
    X.append(s)
    return sp.Matrix(X), list(a)


def sphere_geometry(D):
    """Full symbolic certificate for S^D(R) (outward normal n = X / R, K_ij = -<d_i d_j X, n>)."""
    R = sp.Symbol('R', positive=True)
    X, a = hyperspherical(D, R)
    T = [X.diff(v) for v in a]
    h = sp.Matrix(D, D, lambda i, j: sp.simplify(T[i].dot(T[j])))
    n = X / R
    K = sp.Matrix(D, D, lambda i, j: sp.simplify(-X.diff(a[i]).diff(a[j]).dot(n)))
    out = {'normal_unit': sp.simplify(n.dot(n)) == 1, 'normal_orthogonal': all(sp.simplify(t.dot(n)) == 0 for t in T)}
    out['K_equals_h_over_R'] = sp.simplify(K - h / R) == sp.zeros(D, D)
    shape = sp.simplify(h.inv() * K)
    out['shape_operator_identity_over_R'] = sp.simplify(shape - sp.eye(D) / R) == sp.zeros(D, D)
    out['mean_curvature'] = sp.simplify(shape.trace())
    scal, ric, Rd = scalar_curvature(h, a)
    out['scal'] = scal
    out['ricci_einstein'] = sp.simplify(ric - (D - 1) * h / R ** 2) == sp.zeros(D, D)
    gauss = all(sp.simplify(Rd[l, k, i, j] - (K[l, i] * K[k, j] - K[l, j] * K[k, i])) == 0 for l, k, i, j in itertools.product(range(D), repeat=4))
    out['gauss'] = gauss
    Km = -K
    out['gauss_reversed_normal'] = all(sp.simplify(Rd[l, k, i, j] - (Km[l, i] * Km[k, j] - Km[l, j] * Km[k, i])) == 0 for l, k, i, j in itertools.product(range(D), repeat=4))
    G = christoffel(h, a)

    def cov(Kx, i, j, k):
        return sp.diff(Kx[j, k], a[i]) - sum(G[m][i][j] * Kx[m, k] + G[m][i][k] * Kx[j, m] for m in range(D))
    out['codazzi'] = all(is_zero(cov(K, i, j, k) - cov(K, j, i, k)) for i, j, k in itertools.product(range(D), repeat=3))
    out['codazzi_reversed'] = all(is_zero(cov(Km, i, j, k) - cov(Km, j, i, k)) for i, j, k in itertools.product(range(D), repeat=3))
    out['mean_curvature_reversed'] = sp.simplify((h.inv() * Km).trace())
    K2 = sp.simplify(sum((h.inv() * K)[i, j] * (h.inv() * K)[j, i] for i in range(D) for j in range(D)))
    out['contracted_gauss'] = sp.simplify(scal - (out['mean_curvature'] ** 2 - K2)) == 0
    out['volume_element'] = sp.simplify(sp.sqrt(h.det()))
    vol = out['volume_element']
    for v in a[:-1]:
        vol = sp.integrate(vol, (v, 0, sp.pi))
    out['total_volume'] = sp.simplify(sp.integrate(vol, (a[-1], 0, 2 * sp.pi)))
    return out


def flat_limit(D, N=4):
    r, R, x = sp.symbols('r R x', positive=True)
    area = sp.series((sp.sin(x) / x) ** (D - 1), x, 0, 2 * N + 1).removeO()
    vol_ratio = sp.expand(sp.integrate(r ** (D - 1) * area.subs(x, r / R), (r, 0, r)) * D / r ** D)
    eps = sp.Symbol('eps')
    v = sp.Poly(sp.expand(vol_ratio.subs(r, sp.sqrt(eps) * R)), eps).all_coeffs()[::-1]
    a = sp.Poly(sp.expand(area.subs(x, sp.sqrt(eps))), eps).all_coeffs()[::-1]
    rnc = sp.series((sp.sin(x) / x) ** 2, x, 0, 4).removeO().coeff(x, 2)
    return {'area': a, 'volume': v, 'gray': sp.Rational(-D * (D - 1), 6 * (D + 2)), 'rnc': rnc}


def deformation_s2(l):
    """S^2(R), X = (1 + eps phi) X0, phi = P_l(cos t); first-order Scal change vs -2 (D - 1) phi (D - l (l + D - 1)) / R^2 with D = 2."""
    t, p, R, e = sp.symbols('t p R e', positive=True)
    X0 = sp.Matrix([R * sp.sin(t) * sp.cos(p), R * sp.sin(t) * sp.sin(p), R * sp.cos(t)])
    phi = sp.legendre(l, sp.cos(t))
    X = (1 + e * phi) * X0
    T = [X.diff(t), X.diff(p)]
    h = sp.Matrix(2, 2, lambda i, j: sp.simplify(T[i].dot(T[j])))
    # Gaussian curvature of a diagonal 2D metric (E, G) with F = 0
    E, Gm = h[0, 0], h[1, 1]
    assert sp.simplify(h[0, 1]) == 0
    Kg = -1 / (2 * sp.sqrt(E * Gm)) * (sp.diff(sp.diff(Gm, t) / sp.sqrt(E * Gm), t) + sp.diff(sp.diff(E, p) / sp.sqrt(E * Gm), p))
    scal1 = sp.simplify(sp.diff(2 * Kg, e).subs(e, 0))
    if isinstance(scal1, sp.Piecewise):      # generic branch sin(t) != 0 (the pole t = 0, pi of the polar chart is excluded)
        scal1 = scal1.args[-1][0]
    pred = -2 * (2 - 1) * phi * (2 - l * (l + 1)) / R ** 2
    return is_zero(scal1 - pred), scal1


# ----------------------------------------------------------------------------------------------- integer homology (own Smith normal form)
def smith_invariants(M):
    """Non-zero invariant factors of an integer matrix (list of rows) by elementary row/column operations."""
    A = [list(map(int, r)) for r in M]
    if not A or not A[0]:
        return []
    m, n = len(A), len(A[0])
    out, t = [], 0
    while t < min(m, n):
        piv = None
        for i in range(t, m):
            for j in range(t, n):
                if A[i][j] != 0 and (piv is None or abs(A[i][j]) < abs(A[piv[0]][piv[1]])):
                    piv = (i, j)
        if piv is None:
            break
        i, j = piv
        A[t], A[i] = A[i], A[t]
        for r in A:
            r[t], r[j] = r[j], r[t]
        done = False
        while not done:
            done = True
            for i in range(t + 1, m):
                q = A[i][t] // A[t][t]
                if q:
                    A[i] = [x - q * y for x, y in zip(A[i], A[t])]
                if A[i][t] != 0:
                    A[t], A[i] = A[i], A[t]
                    done = False
            for j in range(t + 1, n):
                q = A[t][j] // A[t][t]
                if q:
                    for r in A:
                        r[j] -= q * r[t]
                if A[t][j] != 0:
                    for r in A:
                        r[t], r[j] = r[j], r[t]
                    done = False
            if done:
                bad = [(i, j) for i in range(t + 1, m) for j in range(t + 1, n) if A[i][j] % A[t][t] != 0]
                if bad:
                    i, _ = bad[0]
                    A[t] = [x + y for x, y in zip(A[t], A[i])]
                    done = False
        out.append(abs(A[t][t]))
        t += 1
    return out


def homology_from_boundaries(dims, bd):
    """dims[k] = #k-cells; bd[k] = matrix of d_k: C_k -> C_{k-1} (rows c_{k-1}). Returns [(free rank, torsion factors)]."""
    top = len(dims) - 1
    inv = {k: (smith_invariants(bd[k]) if 1 <= k <= top and dims[k] and dims[k - 1] else []) for k in range(top + 2)}
    res = []
    for k in range(top + 1):
        free = dims[k] - len(inv[k]) - len(inv.get(k + 1, []))
        res.append((free, [x for x in inv.get(k + 1, []) if x != 1]))
    return res


def simplex_boundary_sphere(D):
    V = list(range(D + 2))
    cells = {k: list(itertools.combinations(V, k + 1)) for k in range(D + 1)}
    dims = [len(cells[k]) for k in range(D + 1)]
    bd = {}
    for k in range(1, D + 1):
        idx = {c: i for i, c in enumerate(cells[k - 1])}
        M = [[0] * len(cells[k]) for _ in cells[k - 1]]
        for j, c in enumerate(cells[k]):
            for s in range(len(c)):
                M[idx[c[:s] + c[s + 1:]]][j] += (-1) ** s
        bd[k] = M
    return homology_from_boundaries(dims, bd)


def lens_homology(p):
    return homology_from_boundaries([1, 1, 1, 1], {1: [[0]], 2: [[p]], 3: [[0]]})


def z2_h1_dim(H):
    free, tors = H[1]
    return free + sum(1 for x in tors if x % 2 == 0)


# ----------------------------------------------------------------------------------------------- closed FLRW and branes
def closed_flrw():
    t, chi, th, ph = sp.symbols('t chi theta phi', real=True)
    a = sp.Function('a')(t)
    x = [t, chi, th, ph]
    g = sp.diag(-1, a ** 2, a ** 2 * sp.sin(chi) ** 2, a ** 2 * sp.sin(chi) ** 2 * sp.sin(th) ** 2)
    scal, ric, _ = scalar_curvature(g, x)
    Gt = sp.simplify(ric - scal * g / 2)
    out = {'G_tt': sp.simplify(Gt[0, 0]), 'G_ss_over_g': sp.simplify(Gt[1, 1] / g[1, 1]), 'G_ti_zero': all(sp.simplify(Gt[0, i]) == 0 for i in range(1, 4)),
           'isotropic': sp.simplify(Gt[2, 2] / g[2, 2] - Gt[1, 1] / g[1, 1]) == 0 and sp.simplify(Gt[3, 3] / g[3, 3] - Gt[1, 1] / g[1, 1]) == 0}
    H = sp.diff(a, t) / a
    rho, p = out['G_tt'], out['G_ss_over_g']     # T_ij = p g_ij
    out['bianchi_continuity'] = sp.simplify(sp.diff(rho, t) + 3 * H * (rho + p)) == 0
    # Lorentzian constraint 3R + K^2 - K_ij K^ij = 2 G_tt with K_ij = (1/2) d_t g_ij
    out['lorentzian_constraint'] = sp.simplify(6 / a ** 2 + (3 * H) ** 2 - 3 * H ** 2 - 2 * out['G_tt']) == 0
    # Einstein static universe: a'' = -(rho + 3p) a / 6 + Lambda a / 3 with dust rho = rho0 a0^3 / a^3
    A, a0, r0, L = sp.symbols('A a0 rho0 Lambda', positive=True)
    acc = -r0 * a0 ** 3 / A ** 3 * A / 6 + L * A / 3
    sol = sp.solve([acc.subs(A, a0), (r0 + L) / 3 - 1 / a0 ** 2], [r0, L], dict=True)[0]
    out['static'] = sol
    out['static_growth_rate2'] = sp.simplify(sp.diff(acc, A).subs(A, a0).subs(sol))
    return out


def flrw_extras():
    """T1309/T1312/T1328 additions: closed FLRW as a hypersurface of Minkowski R^{1,4}; comoving geodesics; minisuperspace Lagrangian;
    zeta-regularised conformal-scalar Casimir energy on S^3 (CONDITIONAL on zeta regularisation)."""
    t, chi, th, ph = sp.symbols('t chi theta phi', real=True)
    a = sp.Function('a')(t)
    ad = sp.diff(a, t)
    T = sp.Function('T')(t)
    # X = (T(t), a(t) omega) in R^{1,4}; induced metric -(T'^2 - a'^2) dt^2 + a^2 dOmega_3^2
    om = [sp.cos(chi), sp.sin(chi) * sp.cos(th), sp.sin(chi) * sp.sin(th) * sp.cos(ph), sp.sin(chi) * sp.sin(th) * sp.sin(ph)]
    X = [T] + [a * w for w in om]
    eta = sp.diag(-1, 1, 1, 1, 1)
    x = [t, chi, th, ph]
    J = sp.Matrix([[sp.diff(Xi, xj) for xj in x] for Xi in X])
    ind = sp.simplify(J.T * eta * J)
    Tdot = sp.sqrt(1 + ad ** 2)
    ind_sub = sp.simplify(ind.subs(sp.diff(T, t), Tdot))
    target = sp.diag(-1, a ** 2, a ** 2 * sp.sin(chi) ** 2, a ** 2 * sp.sin(chi) ** 2 * sp.sin(th) ** 2)
    out = {'minkowski_embedding': sp.simplify(ind_sub - target) == sp.zeros(4, 4)}
    g = target
    G = christoffel(g, x)
    out['comoving_geodesic'] = all(sp.simplify(G[i][0][0]) == 0 for i in range(1, 4))
    # minisuperspace: sqrt(-g) Scal integrated over the unit S^3 (volume 2 pi^2) equals 2 pi^2 * 6 (-a a'^2 + a) + d/dt(...)
    scal, _, _ = scalar_curvature(g, x)
    dens = sp.simplify(a ** 3 * scal)
    lag = 6 * (-a * ad ** 2 + a)
    out['minisuperspace'] = sp.simplify(dens - lag - sp.diff(6 * a ** 2 * ad, t)) == 0
    # conformal scalar on R x S^3(R): omega_l = (l+1)/R, degeneracy (l+1)^2; E = (1/2R) zeta(-3) = 1/(240 R)
    out['casimir_coefficient'] = sp.Rational(1, 2) * sp.zeta(-3)
    return out


def nambu_goto_s3():
    t = sp.Symbol('t')
    R = sp.Function('R')(t)
    s = sp.Symbol('sigma', positive=True)
    Lg = -s * R ** 3 * sp.sqrt(1 - sp.diff(R, t) ** 2)
    eom = sp.euler_equations(Lg, R, t)[0].lhs
    Rdd = sp.solve(eom, sp.diff(R, t, 2))[0]
    E = s * R ** 3 / sp.sqrt(1 - sp.diff(R, t) ** 2)
    dE = sp.simplify(sp.diff(E, t).subs(sp.diff(R, t, 2), Rdd))
    v, a = sp.symbols('v a', positive=True)
    Hh = (v ** 2 / (1 - v ** 2)) / a ** 2 + 1 / a ** 2
    Rm6 = a ** 6 / (1 - v ** 2)
    return {'Rdd': sp.simplify(Rdd), 'energy_conserved': dE == 0, 'friedmann_like': sp.simplify(Hh - Rm6 / a ** 8) == 0}


def rvm_background(variant):
    a = sp.Symbol('a', positive=True)
    w, nu, c0, k, C = sp.symbols('w nu c0 k C')
    p = 3 * (1 + w) * (1 - nu)
    B = c0 / (1 - nu)
    A = -k * (1 + 3 * w) / (p - 2) if variant == 'A' else -k
    y = C * a ** (-p) + A * a ** (-2) + B
    if variant == 'A':
        rhs = k / a ** 2 - sp.Rational(3, 2) * (1 + w) * ((1 - nu) * y + k / a ** 2 - c0)
    else:
        rhs = k / a ** 2 - sp.Rational(3, 2) * (1 + w) * ((1 - nu) * (y + k / a ** 2) - c0)
    u = sp.Symbol('u', real=True)
    res = sp.simplify(sp.expand(sp.powsimp(sp.expand((a / 2 * sp.diff(y, a) - rhs).subs(a, sp.exp(u))), force=True)))
    return res == 0, sp.simplify(A)


def rvm_hdot_derivation():
    """From H^2 + k/a^2 = (rho_m + rho_L)/3 and rho_m' + rho_L' = -3H(1+w) rho_m derive H' = k/a^2 - (3/2)(1+w) rho_m/3 for variant A."""
    H, Hd, a, k, w, nu, rm, c0 = sp.symbols('H Hd a k w nu rho_m c0')
    # variant A: rho_L = 3 (c0 + nu H^2); differentiate Friedmann: 2 H Hd - 2 k H / a^2 = (rm' + rL') / 3 = -H (1 + w) rm
    sol = sp.solve(sp.Eq(2 * H * Hd - 2 * k * H / a ** 2, -H * (1 + w) * rm), Hd)[0]
    return sp.simplify(sol - (k / a ** 2 - sp.Rational(3, 2) * (1 + w) * rm / 3)) == 0


# ----------------------------------------------------------------------------------------------- quaternions, so(4), isotropy
def qmul(a, b):
    a0, a1, a2, a3 = a
    b0, b1, b2, b3 = b
    return (a0 * b0 - a1 * b1 - a2 * b2 - a3 * b3, a0 * b1 + a1 * b0 + a2 * b3 - a3 * b2, a0 * b2 - a1 * b3 + a2 * b0 + a3 * b1, a0 * b3 + a1 * b2 - a2 * b1 + a3 * b0)


def mult_matrix(q, left):
    cols = []
    for k in range(4):
        e = [0, 0, 0, 0]
        e[k] = 1
        cols.append(qmul(q, e) if left else qmul(e, q))
    return sp.Matrix(4, 4, lambda r, c: cols[c][r])


def so4_certificate():
    units = [(0, 1, 0, 0), (0, 0, 1, 0), (0, 0, 0, 1)]
    L = [mult_matrix(u, True) for u in units]
    Rr = [mult_matrix(u, False) for u in units]
    br = lambda A, B: A * B - B * A
    eps = lambda a, b: 1 if (a, b) in ((0, 1), (1, 2), (2, 0)) else -1
    out = {'antisymmetric': all(M.T == -M for M in L + Rr), 'L_R_commute': all(br(x, y) == sp.zeros(4, 4) for x in L for y in Rr),
           'L_brackets': all(br(L[a], L[b]) == 2 * eps(a, b) * L[3 - a - b] for a in range(3) for b in range(3) if a != b),
           'R_brackets': all(br(Rr[a], Rr[b]) == -2 * eps(a, b) * Rr[3 - a - b] for a in range(3) for b in range(3) if a != b)}
    out['dim'] = sp.Matrix([list(M) for M in L + Rr]).rank()
    # tangency and Killing on S^3: the ambient field M x is tangent (x . M x = 0 for antisymmetric M) and its flow preserves the round metric
    x = sp.Matrix(sp.symbols('x0:4'))
    out['tangent'] = all(sp.expand(x.dot(M * x)) == 0 for M in L + Rr)
    return out


def isometry_dim_left_invariant(lams):
    """dim Isom(SU(2), sum lam_a sigma_a^2) = 3 + dim{X in su(2) : ad_X is g-skew} (own construction with structure constants [e_a, e_b] = 2 eps e_c)."""
    X = sp.symbols('X0:3')
    eps = sp.LeviCivita
    ad = sp.Matrix(3, 3, lambda c, b: sum(2 * eps(x, b, c) * X[x] for x in range(3)))
    g = sp.diag(*lams)
    eqs = list(g * ad + (g * ad).T)
    M = sp.Matrix([[sp.diff(e, xx) for xx in X] for e in eqs])
    return 3 + (3 - M.rank())


def isotropy(xq, a0, b0):
    """Stabiliser of x in so(4) acting by (a, b) . x = a x - x b; returns dims and premise-(b) solution dimension."""
    cols = []
    for c in range(6):
        e = [0, 0, 0, 0]
        e[1 + c % 3] = 1
        v = qmul(e, xq) if c < 3 else tuple(-t for t in qmul(xq, e))
        cols.append(v)
    M = sp.Matrix(4, 6, lambda r, c: cols[c][r])
    ker = M.nullspace()
    PL = sp.Matrix.hstack(*[k[:3, 0] for k in ker]) if ker else sp.zeros(3, 0)
    PR = sp.Matrix.hstack(*[k[3:, 0] for k in ker]) if ker else sp.zeros(3, 0)
    G = sp.Matrix(4, 4, lambda r, c: (sp.Matrix(qmul(a0, tuple(1 if i == c else 0 for i in range(4)))) - sp.Matrix(qmul(tuple(1 if i == c else 0 for i in range(4)), b0)))[r])
    return {'dim': len(ker), 'rank_L': PL.rank(), 'rank_R': PR.rank(), 'premise_b_solutions': 4 - G.rank(),
            'norms': (sum(t * t for t in a0), sum(t * t for t in b0))}


# ----------------------------------------------------------------------------------------------- harmonics and moments
def harmonic_dimension(N, l):
    """dim ker(Laplacian) on homogeneous polynomials of degree l in N variables (= scalar harmonics of degree l on S^{N-1})."""
    x = sp.symbols('x0:%d' % N)
    mons = [m for m in itertools.combinations_with_replacement(x, l)]
    mons = [sp.Mul(*m) for m in mons]
    if l < 2:
        return len(mons)
    low = [sp.Mul(*m) for m in itertools.combinations_with_replacement(x, l - 2)]
    idx = {m: i for i, m in enumerate(low)}
    A = sp.zeros(len(low), len(mons))
    for j, m in enumerate(mons):
        lap = sp.expand(sum(sp.diff(m, v, 2) for v in x))
        for term in sp.Add.make_args(lap):
            if term == 0:
                continue
            c, mm = term.as_coeff_Mul()
            A[idx[mm], j] += c
    return len(mons) - A.rank()


def sphere_moments(n):
    """<x_1^2>, <x_1 x_2>, <x_1^4> on the unit S^n (n = 2, 3) by explicit angular integration."""
    X, a = hyperspherical(n, 1)
    T = [X.diff(v) for v in a]
    h = sp.Matrix(n, n, lambda i, j: sp.simplify(T[i].dot(T[j])))
    dv = sp.sqrt(sp.simplify(h.det()))
    dv = sp.simplify(dv.subs({sp.Abs(sp.sin(v)): sp.sin(v) for v in a}))

    def integ(f):
        r = sp.simplify(f * dv)
        for v in a[:-1]:
            r = sp.integrate(r, (v, 0, sp.pi))
        return sp.simplify(sp.integrate(r, (a[-1], 0, 2 * sp.pi)))
    vol = integ(sp.Integer(1))
    return integ(X[0] ** 2) / vol, integ(X[0] * X[1]) / vol, integ(X[0] ** 4) / vol


# ----------------------------------------------------------------------------------------------- Dirac on S^3 by explicit sigma . J
def spin_matrices(j):
    m = [j - k for k in range(int(2 * j) + 1)]
    d = len(m)
    Jz = sp.diag(*m)
    Jp = sp.zeros(d, d)
    for k in range(1, d):
        Jp[k - 1, k] = sp.sqrt(j * (j + 1) - m[k] * (m[k] + 1))
    Jm = Jp.T
    return (Jp + Jm) / 2, (Jp - Jm) / (2 * sp.I), Jz


def dirac_s3_spectrum(R, jmax2):
    """Eigenvalues of D = 2 sigma.J + 3/2 (unit S^3, scaled by 1/R) on sum_j (2j+1) V_j (x) C^2 for 2j <= jmax2."""
    sx, sy, sz = sp.Matrix([[0, 1], [1, 0]]), sp.Matrix([[0, -sp.I], [sp.I, 0]]), sp.Matrix([[1, 0], [0, -1]])
    spec = {}
    for tj in range(jmax2 + 1):
        j = sp.Rational(tj, 2)
        Jx, Jy, Jz = spin_matrices(j)
        Dm = 2 * (sp.kronecker_product(Jx, sx) + sp.kronecker_product(Jy, sy) + sp.kronecker_product(Jz, sz)) + sp.Rational(3, 2) * sp.eye(2 * (tj + 1))
        for ev, mult in Dm.eigenvals().items():
            lam = sp.nsimplify(sp.simplify(ev)) / R
            spec[lam] = spec.get(lam, 0) + mult * (tj + 1)
    return spec


# ----------------------------------------------------------------------------------------------- Hopf reduction in Euler angles
def hopf_euler():
    th, ph, ps, R = sp.symbols('theta phi psi R', positive=True)
    x = [th, ph, ps]
    g = sp.Matrix([[R ** 2 / 4, 0, 0], [0, R ** 2 / 4, R ** 2 / 4 * sp.cos(th)], [0, R ** 2 / 4 * sp.cos(th), R ** 2 / 4]])
    g[1, 1] = R ** 2 / 4 * (sp.sin(th) ** 2 + sp.cos(th) ** 2)
    scal, _, _ = scalar_curvature(g, x)
    xi = sp.Matrix([0, 0, 2])   # 2 d_psi: |xi|^2 = R^2, period 2 pi
    xi2 = sp.simplify((xi.T * g * xi)[0])
    flat = g * xi / xi2          # theta = xi^flat / |xi|^2
    F = sp.Matrix(3, 3, lambda i, j: sp.simplify(sp.diff(flat[j], x[i]) - sp.diff(flat[i], x[j])))
    gi = g.inv()
    F2 = sp.simplify(sum(gi[i, k] * gi[j, l] * F[i, j] * F[k, l] for i in range(3) for j in range(3) for k in range(3) for l in range(3)) / 2)
    gb = sp.diag(R ** 2 / 4, R ** 2 / 4 * sp.sin(th) ** 2)
    KB = sp.simplify(scalar_curvature(gb, [th, ph])[0] / 2)
    c1 = sp.simplify(sp.integrate(sp.integrate(F[0, 1], (th, 0, sp.pi)), (ph, 0, 2 * sp.pi)) / (2 * sp.pi))
    return {'scal': scal, 'xi2': xi2, 'F2': F2, 'K_base': KB, 'c1': c1, 'iF': [sp.simplify(sum(xi[i] * F[i, j] for i in range(3))) for j in range(3)]}


def monopole_dirac_levels(m, levels=4):
    q = sp.Rational(m, 2)
    out = []
    for k in range(levels):
        j = abs(q) - sp.Rational(1, 2) + k
        out.append(((j + sp.Rational(1, 2)) ** 2 - q ** 2, 2 * j + 1))
    return out


# ----------------------------------------------------------------------------------------------- flux radion
def flux_radion(n, a, b, L):
    x = sp.Symbol('x', positive=True)
    V = L - a * x + b * x ** n
    crit = sp.solve(sp.diff(V, x), x)
    out = {'critical': crit}
    if crit:
        xs = crit[0]
        out['V2'] = sp.simplify(sp.diff(V, x, 2).subs(x, xs))
        out['Vstar'] = sp.simplify(V.subs(x, xs))
    return out


# ----------------------------------------------------------------------------------------------- operator fixture: OP20 extension and Higgs on the product
def load_fixture(path=FIXTURE):
    d = {}
    with open(path) as fh:
        lines = fh.read().split('\n')
    i = 0
    while i < len(lines):
        ln = lines[i].strip()
        if not ln or ln.startswith('#'):
            i += 1
            continue
        name, r, c = ln.split()
        r, c = int(r), int(c)
        d[name] = [[Fr(x) for x in lines[i + 1 + k].split()] for k in range(r)]
        i += 1 + r
    return d


P_MOD = 1000003


def to_mod(M):
    import numpy as np
    return np.array([[(x.numerator % P_MOD) * pow(x.denominator % P_MOD, P_MOD - 2, P_MOD) % P_MOD for x in row] for row in M], dtype=np.int64)


def kron_mod(A, B):
    import numpy as np
    return np.kron(A, B) % P_MOD


def op20_product(F, R=Fr(2), max_len=4):
    import numpy as np
    h = Fr(3, 2) / R
    DM = [[h if (i == j and i < 2) else (-h if i == j else Fr(0)) for j in range(4)] for i in range(4)]
    P = [[Fr(1) if (i + 2) % 4 == j else Fr(0) for j in range(4)] for i in range(4)]
    n = len(F['J'])
    I4, IF = to_mod([[Fr(int(i == j)) for j in range(4)] for i in range(4)]), to_mod([[Fr(int(i == j)) for j in range(n)] for i in range(n)])
    dm, pm = to_mod(DM), to_mod(P)
    G, D0, J, T, S = (to_mod(F[k]) for k in ('gamma', 'd0', 'J', 'yT3R', 'S'))
    Dt = (kron_mod(dm, G) + kron_mod(I4, D0)) % P_MOD
    letters = [Dt, kron_mod(pm, IF), kron_mod(dm, IF), kron_mod(I4, J), kron_mod(I4, T)]
    N = 4 * n
    count, nz = 0, 0
    stack = [(np.eye(N, dtype=np.int64), 0, 0)]
    while stack:
        M, ln, tc = stack.pop()
        if ln > 0 and tc % 2 == 1:
            count += 1
            if int(np.trace(M) % P_MOD) != 0:
                nz += 1
        if ln == max_len:
            continue
        for k, Lk in enumerate(letters):
            stack.append(((M @ Lk) % P_MOD, ln + 1, tc + (k == 4)))
    S1 = kron_mod(I4, S)
    out = {'odd_words': count, 'nonzero_traces': nz}
    out['S1_commutes'] = all(np.array_equal((S1 @ L) % P_MOD, (L @ S1) % P_MOD) for L in letters[:4])
    out['S1_anticommutes_T'] = np.array_equal((S1 @ letters[4] + letters[4] @ S1) % P_MOD, np.zeros((N, N), dtype=np.int64))
    out['square'] = np.array_equal((Dt @ Dt) % P_MOD, (kron_mod((dm @ dm) % P_MOD, IF) + kron_mod(I4, (D0 @ D0) % P_MOD)) % P_MOD)
    return out


def kron_trace_identity(trials=20, seed=55):
    import random
    rnd = random.Random(seed)
    ok = True
    for _ in range(trials):
        A = sp.Matrix(3, 3, lambda i, j: sp.Rational(rnd.randint(-4, 4), rnd.randint(1, 3)))
        B = sp.Matrix(4, 4, lambda i, j: sp.Rational(rnd.randint(-4, 4), rnd.randint(1, 3)))
        ok &= sp.kronecker_product(A, B).trace() == A.trace() * B.trace()
    return ok


def higgs_product(F, R=Fr(3)):
    """Exact (Fractions) check of D_tot^2 = D_M^2 (x) 1 + rho 1 on the 128-dimensional product with the Session 54 self-adjoint field space rebuilt here."""
    import task1271_plus_controls as T54   # Session 54 PYTHON control helpers (not Java): self-adjoint space from the operator fixture
    r = T54.higgs_full_space(F)
    h, D0 = F['h'], F['d0']
    fb = [F['fb%d' % k] for k in range(8)]
    n = len(h)
    rows = [[T54.madd(T54.matmul(h, X), T54.matmul(T54.transpose(X), h), -1)[i][j] for X in fb] for i in range(n) for j in range(n)]
    sa = T54.nullspace(rows, 8)
    Psi = [T54.sum_mats([T54.mscale(fb[k], v[k]) for k in range(8)]) for v in sa]
    dd = T54.trace(T54.matmul(D0, D0))
    H = []
    for X in Psi:
        Y = T54.madd(X, T54.mscale(D0, T54.trace(T54.matmul(D0, X)) / dd), -1)
        if not T54.is_zero(Y) and T54.span_rank_mats(H + [Y]) > len(H):
            H.append(Y)
    DF = T54.mscale(D0, Fr(4, 3))
    for t, Y in enumerate(H):
        DF = T54.madd(DF, T54.mscale(Y, Fr(2 * t + 1, 2)))
    rho = T54.scalar_of(T54.matmul(DF, DF))
    import numpy as np
    hv = Fr(3, 2) / R
    dmv = [hv, hv, -hv, -hv]
    # D_tot^2 block (a, b) = dm_a dm_b Gamma^2 delta_ab + dm_a (Gamma D_F + D_F Gamma) delta_ab + D_F^2: check blockwise exactly
    G = F['gamma']
    GD = T54.madd(T54.matmul(G, DF), T54.matmul(DF, G))
    GG = T54.matmul(G, G)
    ok = T54.is_zero(GD) and GG == T54.ident(n)
    s = sp.Symbol('s')
    rS = sp.Symbol('r', positive=True)
    f0, f2, Rs = sp.symbols('f0 f2 R', positive=True)
    E = -(6 / Rs ** 2 / 4 + rS)
    a4 = sp.expand((60 * (6 / Rs ** 2) * E + 180 * E ** 2) / 360)
    lin = a4.coeff(rS, 1)
    V = 32 * (-f2 * rS + f0 * (lin * rS + a4.coeff(rS, 2) * rS ** 2))
    rstar = sp.solve(sp.diff(V, rS), rS)[0]
    return {'dim_sa': r['dim_sa'], 'rho': rho, 'product_square': ok, 'a4_linear': sp.simplify(lin), 'rho_star': sp.simplify(rstar),
            'critical_R2': sp.simplify(sp.solve(sp.Eq(rstar, 0), Rs)[0] ** 2)}


# ----------------------------------------------------------------------------------------------- Session 55 HSP dependency graph
STATUS_CODES = {'PROVEN_AND_IMPLEMENTED': 0, 'PROVEN_COMPUTER_ASSISTED': 0, 'PARTIALLY_PROVEN': 1, 'CONDITIONAL': 1, 'NUMERICAL': 1, 'NO_GO': 3, 'FALSIFIED': 3,
                'BLOCKED_WITH_EXACT_REASON': 2, 'OPEN': 2}
HSP_NODES = [
    ('N0', 'HSP postulate: physical space = hypersurface S^3(R_c) (postulate)', 'CONDITIONAL'),
    ('N1', 'Exact S^D embedding: h, n, K = h/R, H = D/R, Scal = D(D-1)/R^2', 'PROVEN_AND_IMPLEMENTED'),
    ('N2', 'Gauss/Codazzi/normal reversal identities', 'PROVEN_AND_IMPLEMENTED'),
    ('N3', 'Nearly-flat limit O(eps) corrections', 'PROVEN_AND_IMPLEMENTED'),
    ('N4', 'Weak deformations: delta Scal, l=1 translation, Jacobi spectrum', 'PROVEN_AND_IMPLEMENTED'),
    ('N5', 'Topology: H^2(S^3)=0, H^3=Z, unique spin, no S-twist', 'PROVEN_AND_IMPLEMENTED'),
    ('N6', 'Closed FLRW: Friedmann k=+1, Lorentzian vs Euclidean constraint, Bianchi', 'PROVEN_AND_IMPLEMENTED'),
    ('N7', 'Pure-tension S^3 brane in R^{1,4}: a^-8 term, recollapse', 'PROVEN_AND_IMPLEMENTED'),
    ('N8', 'Native HSP action (coefficients from CCDR/RVM)', 'OPEN'),
    ('N9', 'RVM on closed S^3: curvature renormalisation (variant A) / none (B)', 'CONDITIONAL'),
    ('N10', 'R_c(t) = a(t) dynamics from closed FLRW (+RVM)', 'CONDITIONAL'),
    ('N11', 'Internal S^n flux radion: minimum iff flux; Q not derived', 'CONDITIONAL'),
    ('N12', 'Hopf S^3 -> S^2 principal U(1) step: |F|^2=4/R^4, c1=1', 'PROVEN_AND_IMPLEMENTED'),
    ('N13', 'Equatorial slice is not a KK reduction', 'PROVEN_AND_IMPLEMENTED'),
    ('N14', 'Internal S^n KK: so(n+1), g^2 M^2 R_f^2 = n+1, spectra', 'PROVEN_AND_IMPLEMENTED'),
    ('N15', 'Isom(S^3) = SO(4) = SU(2)_L x SU(2)_R, Berger 4, generic 3', 'PROVEN_AND_IMPLEMENTED'),
    ('N16', 'External isometries are global, not gauge (no internal fibre)', 'NO_GO'),
    ('N17', 'S^3 fibre: both SU(2) massless; no native removal', 'NO_GO'),
    ('N18', 'Dirac on S^3: +-(k+3/2)/R, eta=0, no harmonic spinors', 'PROVEN_AND_IMPLEMENTED'),
    ('N19', 'Bundles on S^3/S^n/lens/products classified', 'PROVEN_AND_IMPLEMENTED'),
    ('N20', 'Twisted index on Hopf base = c1: |index|=1 native, 3 needs L(3,1)', 'NO_GO'),
    ('N21', 'Six-path curved extensions (P1 product only)', 'PARTIALLY_PROVEN'),
    ('N22', 'Geometric OP20 datum (product geometry)', 'NO_GO'),
    ('N23', 'Curved bundle realisation of W_p / W_+ (trivial bundle, scalar field)', 'CONDITIONAL'),
    ('N24', 'Weak diagonal from isotropy: class canonical, point/premise (b) not selected', 'CONDITIONAL'),
    ('N25', 'Hypercharge ray from geometry', 'BLOCKED_WITH_EXACT_REASON'),
    ('N26', 'Higgs on curved product: rho* shift, degeneracy not lifted', 'NO_GO'),
    ('N27', 'Curved radion stabilisation (external/internal separate)', 'CONDITIONAL'),
    ('N28', 'HSP + CCDR integration: scale / stopping condition for N', 'BLOCKED_WITH_EXACT_REASON'),
    ('N29', 'Falsifiable consequence: Omega_k^dyn / Omega_k^geo = 1/(1-3 nu) (RVM variant A)', 'CONDITIONAL'),
    ('N30', 'SM derivation (0/36 gates)', 'OPEN'),
]
HSP_EDGES = [
    ('N0', 'N1'), ('N1', 'N2'), ('N1', 'N3'), ('N1', 'N4'), ('N0', 'N5'), ('N0', 'N6'), ('N2', 'N6'), ('N1', 'N7'), ('N6', 'N7'),
    ('N4', 'N8'), ('N7', 'N8'), ('N6', 'N9'), ('N6', 'N10'), ('N9', 'N10'), ('N8', 'N10'), ('N14', 'N11'), ('N19', 'N11'), ('N15', 'N12'),
    ('N1', 'N13'), ('N12', 'N13'), ('N0', 'N14'), ('N1', 'N15'), ('N15', 'N16'), ('N14', 'N16'), ('N14', 'N17'), ('N15', 'N17'), ('N1', 'N18'),
    ('N5', 'N19'), ('N12', 'N19'), ('N19', 'N20'), ('N18', 'N20'), ('N12', 'N20'), ('N2', 'N21'), ('N18', 'N21'), ('N2', 'N22'), ('N5', 'N22'),
    ('N18', 'N22'), ('N21', 'N22'), ('N5', 'N23'), ('N21', 'N23'), ('N15', 'N24'), ('N16', 'N24'), ('N22', 'N25'), ('N21', 'N26'), ('N18', 'N26'),
    ('N4', 'N26'), ('N11', 'N27'), ('N10', 'N27'), ('N14', 'N27'), ('N3', 'N28'), ('N10', 'N28'), ('N12', 'N28'), ('N27', 'N28'), ('N9', 'N29'),
    ('N3', 'N29'), ('N24', 'N30'), ('N25', 'N30'), ('N26', 'N30'), ('N20', 'N30'), ('N27', 'N30'), ('N28', 'N30'), ('N17', 'N30'), ('N23', 'N30'),
]


def hsp_graph_metrics(nodes=HSP_NODES, edges=HSP_EDGES, sink='N30'):
    ids = [n[0] for n in nodes]
    st = {n[0]: n[2] for n in nodes}
    pre = {v: [] for v in ids}
    adj = {v: [] for v in ids}
    for u, v in edges:
        pre[v].append(u)
        adj[u].append(v)
    ind = {v: len(pre[v]) for v in ids}
    order, q = [], [v for v in ids if ind[v] == 0]
    while q:
        v = q.pop(0)
        order.append(v)
        for w in adj[v]:
            ind[w] -= 1
            if ind[w] == 0:
                q.append(w)
    longest = {v: 0 for v in ids}
    for v in order:
        for w in adj[v]:
            longest[w] = max(longest[w], longest[v] + 1)
    anc, stck = set(), [sink]
    while stck:
        x = stck.pop()
        for u in pre[x]:
            if u not in anc:
                anc.add(u)
                stck.append(u)
    counts = {}
    for v in ids:
        counts[st[v]] = counts.get(st[v], 0) + 1
    nonderived_anc = sorted((v for v in anc if STATUS_CODES[st[v]] != 0), key=lambda s: int(s[1:]))
    direct_unresolved = sorted((u for u in pre[sink] if STATUS_CODES[st[u]] != 0), key=lambda s: int(s[1:]))
    return {'nodes': len(ids), 'edges': len(edges), 'acyclic': len(order) == len(ids), 'longest_chain': max(longest.values()), 'status_counts': counts,
            'ancestors_of_sink': len(anc), 'non_derived_ancestors': nonderived_anc, 'direct_unresolved_premises_of_sink': direct_unresolved}


if __name__ == '__main__':
    print(json.dumps(hsp_graph_metrics(), indent=1))
