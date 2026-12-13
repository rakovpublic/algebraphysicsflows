"""Independent Python controls for Session 49 (T1121-T1150).

Each function recomputes a Session 49 result from first principles without calling the Java engine:
  * explicit numpy Clifford matrices (Kronecker products of Pauli matrices) for the spinor-reduction sweep (T1133-T1135, T1141);
  * Fraction arithmetic for Myrheim-Meyer relation densities and Dirac multiplicities (T1123), KK degree-of-freedom counts (T1124),
    dimension-count bounds (T1131), the hierarchy carrier ratios (T1150);
  * scipy ODE integration of the consistent RVM (T1127) and its fixed-point stability (T1128);
  * incidence matrices of finite fibres for the index and the lowest Dirac singular value (T1132, T1134, T1143);
  * a direct breadth-first search of the asynchronous cascade (T1126);
  * sympy integrals and Fraction sums for the curved Benincasa-Dowker expectation (T1147);
  * sympy Sturm root counting for the CFS f_l tail intervals (T1148);
  * 2D-order incidence algebra counts (T1149).
No Standard Model datum is used anywhere.
"""
import itertools
import math
from collections import deque
from fractions import Fraction as Fr

import numpy as np

# ------------------------------------------------------------------------------------------------- Clifford matrices
_S = [np.array([[0, 1], [1, 0]], complex), np.array([[0, -1j], [1j, 0]], complex), np.array([[1, 0], [0, -1]], complex)]
def _kron(*ms):
    r = np.eye(1, dtype=complex)
    for m in ms: r = np.kron(r, m)
    return r
def gammas(D):
    """D Hermitian, mutually anticommuting matrices squaring to 1, of size 2^floor(D/2)."""
    n = D // 2; I = np.eye(2, dtype=complex); g = []
    for k in range(n):
        g.append(_kron(*([_S[2]] * k + [_S[0]] + [I] * (n - k - 1))))
        g.append(_kron(*([_S[2]] * k + [_S[1]] + [I] * (n - k - 1))))
    if D % 2 == 1:
        w = np.eye(2 ** n, dtype=complex)
        for x in g: w = w @ x
        g.append(_norm(w))
    return g[:D]
def _norm(M):
    """Scale a product of gamma matrices by a power of i so that it squares to +1 (Hermitian involution)."""
    for ph in (1, 1j, -1, -1j):
        X = ph * M
        if np.allclose(X @ X, np.eye(len(M))) and np.allclose(X, X.conj().T): return X
    raise ValueError("not normalisable")
def _prod(ms, n):
    r = np.eye(n, dtype=complex)
    for m in ms: r = r @ m
    return r

def lift(g, y, code):
    n = len(g[0])
    if code in (2, 3): R = _norm(g[y])
    elif code in (4, 5): R = _norm(_prod([g[i] for i in range(len(g)) if i != y], n))
    elif code in (6, 7): R = _norm(_prod(g[:y], n))
    else: return None
    return -R if code % 2 == 1 else R

def history(D, weyl, codes):
    """(dim zero modes, 4D chiral index) for a Dirac (weyl=0) or Weyl (+/-1) parent and a code sequence ending at D - len(codes)."""
    g = gammas(D); n = len(g[0]); Rs = []
    if weyl: W = _norm(_prod(g, n)); Rs.append(W if weyl > 0 else -W)
    empty = False
    for s, c in enumerate(codes):
        if c == 1: empty = True
        L = lift(g, D - 1 - s, c)
        if L is not None: Rs.append(L)
    if empty: return 0, 0
    for A, B in itertools.combinations(Rs, 2):
        if not np.allclose(A @ B, B @ A): return 0, 0
    P = np.eye(n, dtype=complex)
    for R in Rs: P = P @ (np.eye(n) + R) / 2
    b = D - len(codes); dim = int(round(np.trace(P).real))
    if b % 2: return dim, 0
    G = _norm(_prod(g[:b], n))
    return dim, int(round(np.trace(G @ P).real))

def chirality_sweep(Dmax=8):
    rows = []; flags = dict(no3=True, pow2=True, strict_low=True, circles=True, total=0)
    for D in range(5, Dmax + 1):
        k = D - 4; sc = sz = sn = smax = ec = en = emax = 0
        for w in ((0, 1, -1) if D % 2 == 0 else (0,)):
            for codes in itertools.product(range(8), repeat=k):
                dim, ind = history(D, w, codes); a = abs(ind); strict = max(codes) <= 5
                ec += 1; flags["total"] += 1
                if a:
                    en += 1; emax = max(emax, a); flags["pow2"] &= (a & (a - 1)) == 0; flags["no3"] &= a != 3
                    flags["circles"] &= any(c >= 2 for c in codes)
                if strict:
                    sc += 1; sz += dim > 0
                    if a: sn += 1; smax = max(smax, a); flags["strict_low"] &= (D <= 6 and w == 0)
        rows.append((D, sc, sz, sn, smax, ec, en, emax))
    return rows, flags

# ------------------------------------------------------------------------------------------------- T1123 / T1124 / T1131 / T1150
def _gamma_ratio_half(x2, y2):
    """Gamma(x2/2) / Gamma(y2/2) for positive integers of equal parity, exactly."""
    r = Fr(1)
    while x2 > y2: x2 -= 2; r *= Fr(x2, 2)
    while y2 > x2: y2 -= 2; r /= Fr(y2, 2)
    return r
def mm_fraction(d):
    """Myrheim-Meyer relation density <R>/n^2 = Gamma(d+1) Gamma(d/2) / (4 Gamma(3d/2)) (half the ordering fraction <R>/C(n,2))."""
    return Fr(math.factorial(d), 4) * _gamma_ratio_half(d, 3 * d)
def dirac_copies(b, j): return 2 ** ((b + j) // 2 - b // 2)
def kk_counts(d):
    D = d + 1
    return dict(metric=(D * (D + 1) // 2, d * (d + 1) // 2 + d + 1), physical=(D * (D - 3) // 2, d * (d - 3) // 2 + (d - 2) + 1))
def dimension_bound(N, rho):
    """E_N = sum_{j<N-4} rho^j = (1 - rho^(N-4)) / (1 - rho) and the uniform bound 1 / (1 - rho)."""
    s = sum(rho ** j for j in range(N - 4)); return s, (1 - rho ** (N - 4)) / (1 - rho), 1 / (1 - rho)
def carrier_rows(S, T, b, J):
    return [(j, dirac_copies(b, j), S / dirac_copies(b, j), 2 * S / dirac_copies(b, j), T / dirac_copies(b, j)) for j in range(J + 1)]

# ------------------------------------------------------------------------------------------------- T1127 / T1128 RVM
def rvm_closed_form(z, Om, nu, w=0.0):
    Ot = Om / (1 - nu); return 1 - Ot + Ot * (1 + z) ** (3 * (1 + w) * (1 - nu))
def rvm_ode_check(Om=0.3, nu=0.01, w=0.0, zmax=3.0):
    """Integrate d rho_m / d ln a = -3(1+w) rho_m - d rho_L / d ln a with rho_L = c0 + nu H^2 and H^2 = rho_m + rho_L (units 8 pi G / 3 = 1)."""
    from scipy.integrate import solve_ivp
    c0 = (1 - Om) - nu  # H0^2 = 1: rho_L(0) = 1 - Om = c0 + nu
    def rhs(x, y):  # x = ln(1+z) = -ln a ; y = rho_m
        rm = y[0]; H2 = (rm + c0) / (1 - nu)
        # d rho_L / dlna = nu dH2/dlna; dH2/dlna = (d rho_m/dlna)/(1 - nu)  =>  d rho_m/dlna (1 + nu/(1-nu)) = -3(1+w) rm
        drm_dlna = -3 * (1 + w) * rm * (1 - nu)
        return [-drm_dlna]
    xs = np.linspace(0, math.log(1 + zmax), 60)
    sol = solve_ivp(rhs, (0, xs[-1]), [Om], t_eval=xs, rtol=1e-11, atol=1e-13)
    zs = np.exp(sol.t) - 1; H2 = (sol.y[0] + c0) / (1 - nu)
    err = float(np.max(np.abs(H2 - rvm_closed_form(zs, Om, nu, w))))
    v1 = lambda z: Om * (1 + z) ** 3 + (1 - Om) + nu * Om * ((1 + z) ** 3 - 1)
    lcdm = lambda z, om: 1 - om + om * (1 + z) ** 3
    v1_err = float(np.max(np.abs(v1(zs) - lcdm(zs, Om * (1 + nu)))))
    p = 3 * (1 + w) * (1 - nu)
    return dict(ode_vs_closed=err, v1_equals_lcdm=v1_err, d1_per_Om=Fr(3), d1_v1_per_Om=3 * (1 + Fr(nu).limit_denominator(10**6)),
                d2_per_Om=p * (p - 1) / (1 - nu), d2_v1_per_Om=6 * (1 + nu))
def rvm_branches(nu, c0, ah, w=0.0):
    """Fixed points of dH2/dt = -3(1+w) H [(1-nu) H2 - c0 - ah H2^2] (H > 0) and their stability."""
    disc = (1 - nu) ** 2 - 4 * ah * c0
    if ah == 0: return [(c0 / (1 - nu), "attractor")], disc
    r = sorted([((1 - nu) - math.sqrt(disc)) / (2 * ah), ((1 - nu) + math.sqrt(disc)) / (2 * ah)])
    f = lambda x: -((1 - nu) * x - c0 - ah * x * x)
    out = []
    for x in r:
        slope = (f(x + 1e-7) - f(x - 1e-7)) / 2e-7; out.append((x, "attractor" if slope < 0 else "repeller"))
    return out, disc

# ------------------------------------------------------------------------------------------------- T1132 / T1134 / T1143 fibres
def fibre_index(kind, n, open0=0, open1=0, anti=0):
    """Index dim ker d - dim ker d^T of the vertex-edge coboundary of an interval (kind 1) or circle (kind 0) with n edges."""
    if kind == 0:
        d = np.zeros((n, n))
        for e in range(n): d[e, e] = -1; d[e, (e + 1) % n] += (-1 if (anti and e == n - 1) else 1)
    else:
        d = np.zeros((n, n + 1))
        for e in range(n): d[e, e] = -1; d[e, e + 1] = 1
        keep = [v for v in range(n + 1) if not ((v == 0 and open0) or (v == n and open1))]; d = d[:, keep]
    r = np.linalg.matrix_rank(d)
    return (d.shape[1] - r) - (d.shape[0] - r)
def lowest_dirac_scale(n):
    d = np.zeros((n, n + 1))
    for e in range(n): d[e, e] = -n; d[e, e + 1] = n
    s = np.linalg.svd(d, compute_uv=False); s = np.sort(s[s > 1e-9])
    return s[0] / math.pi, s[-1]

# ------------------------------------------------------------------------------------------------- T1126 cascade
def cascade(rule, levels, events):
    n = len(levels); start = tuple(levels) + tuple(events); seen = {start}; q = deque([start]); term = set()
    while q:
        s = q.popleft(); moved = False
        for i in range(n):
            if s[n + i] == 0 or s[i] == 0: continue
            t = list(s); t[i] -= 1; t[n + i] -= 1; l, r = (i - 1) % n, (i + 1) % n
            if abs(t[i] - t[l]) > 1 or abs(t[i] - t[r]) > 1: continue
            if rule == 1: t[n + l] = 0; t[n + r] = 0
            moved = True; t = tuple(t)
            if t not in seen: seen.add(t); q.append(t)
        if not moved: term.add(s)
    return len(seen), len(term)

# ------------------------------------------------------------------------------------------------- T1147 curved BD expectation
def region_integrals_check(maxi=4, maxa=3):
    """Confirm the closed forms of int A^i u1^a and int A^i u2^a over 0 < u1 < u2 < 1 (A = u2 - u1) with sympy."""
    import sympy as sp
    u1, u2 = sp.symbols("u1 u2"); ok = True
    for i in range(maxi + 1):
        for a in range(maxa + 1):
            I1 = sp.integrate(sp.integrate((u2 - u1) ** i * u1 ** a, (u1, 0, u2)), (u2, 0, 1))
            I2 = sp.integrate(sp.integrate((u2 - u1) ** i * u2 ** a, (u1, 0, u2)), (u2, 0, 1))
            ok &= I1 == sp.Rational(math.factorial(a) * math.factorial(i), math.factorial(i + a + 2))
            ok &= I2 == sp.Rational(1, (i + 1) * (i + a + 2))
    return ok
def _jm(i, a, which):
    return Fr(math.factorial(a) * math.factorial(i), math.factorial(i + a + 2)) if which == 1 else Fr(1, (i + 1) * (i + a + 2))
def _jc(i, a): return (_jm(i, a + 1, 2) - _jm(i, a + 1, 1)) / (a + 1)
def bd_s1(N, a, b):
    """Direct alternating-binomial sum S_1(N; u^a v^b) of the curved first-order BD expectation (unit coefficient)."""
    vt = Fr(1, (a + 1) * (b + 1)); s1 = Fr(0)
    for k, ck in zip((0, 1, 2), (-2, 4, -2)):
        if N - 2 < k: continue
        m = N - 2 - k; acc = Fr(0)
        for l in range(m + 1):
            j = k + l; c = math.comb(N - 2, k) * math.comb(m, l) * (-1) ** l
            t0 = _jm(j, 0, 1) ** 2; t1 = -(j + 2) * vt * t0
            if j >= 1: t1 += j * _jc(j - 1, a) * _jc(j - 1, b)
            t1 += _jm(j, a, 1) * _jm(j, b, 1) + _jm(j, a, 2) * _jm(j, b, 2)
            acc += c * t1
        s1 += ck * N * (N - 1) * acc
    return s1

# ------------------------------------------------------------------------------------------------- T1148 CFS tail
def f_tail(l):
    import sympy as sp
    c, g = sp.symbols("c g")
    return sp.Poly(sp.expand(sp.Rational(2 * l + 1, 2) * sp.integrate(sp.expand((1 + c) * (c - g) * sp.legendre(l, c)), (c, g, 1))), g), g
def tail_interval_negative(lo, hi, l):
    """Certified: f_l < 0 on [lo, hi] (negative at hi, no real root in [lo, hi] after removing the (g+1) factors)."""
    import sympy as sp
    P, g = f_tail(l)
    while P.eval(-1) == 0: P = sp.div(P, sp.Poly(g + 1, g))[0]
    lo_s, hi_s = sp.Rational(lo), sp.Rational(hi)
    return P.eval(hi_s) < 0 and P.count_roots(lo_s, hi_s) == 0

# ------------------------------------------------------------------------------------------------- T1149 2D orders
def order_counts(p, cut=4):
    n = len(p); rel = {(x, y) for x in range(n) for y in range(n) if x < y and p[x] < p[y]}
    def longest(x, y):  # longest chain length (number of relations) from x to y
        if x == y: return 0
        return max([1 + longest(z, y) for z in range(n) if (x, z) in rel and ((z, y) in rel or z == y)] or [0])
    covers = sum(1 for (x, y) in rel if not any((x, z) in rel and (z, y) in rel for z in range(n)))
    kept = sum(1 for (x, y) in rel if longest(x, y) < cut)
    return dict(n=n, dim_inc=n + len(rel), covers=covers, quotient=n + kept, relations=len(rel), kept=kept)

def main():
    rows, flags = chirality_sweep(8); print("sweep", rows, flags)
    print("MM", [mm_fraction(d) for d in range(4, 9)], "KK", kk_counts(4))
    print("E_11", dimension_bound(11, Fr(1, 2)))
    print("RVM", rvm_ode_check(), rvm_branches(0.0, 3 / 16, 1.0))
    print("fibre", fibre_index(1, 10), fibre_index(1, 10, 1, 1), fibre_index(0, 10), fibre_index(0, 10, anti=1), lowest_dirac_scale(100))
    print("cascade", cascade(0, [5] * 4, [1, 2, 1, 2]), cascade(1, [5] * 4, [1, 2, 1, 2]))
    print("BD", bd_s1(30, 1, 1), float(bd_s1(400, 1, 1)))
    print("orders", order_counts(list(range(9))), order_counts([3, 0, 4, 1, 5, 2, 7, 6]))

if __name__ == "__main__":
    main()
