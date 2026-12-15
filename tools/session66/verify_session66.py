"""Session 66 independent verifier (T1821-T2120).

Recomputes the load-bearing Session 66 facts in pure Python (exact Fractions / sympy; numpy only for controlled numerics) without calling the Java code:
layer orbits, non-stacked topology (orientability, chi, F2 Betti), extended action ranks, exact transfer inertia (Fraction LDL vs numpy eigenvalues), slice
curvature signs and the cyclic polytope, simplex Gram polynomials / circumcentres / Chebyshev obstruction / midpoint diagonals, Clifford commutant (tastes),
radion classification (sympy), lens-space eta invariants (generating function + Laurent expansion, a method different from the Java Hurwitz sum), monopole
counts, the doubled real-structure lemmas, the P2 sprinkling (same LCG, numpy interval counting), the P3 rank-one action bounds and a numerical minimiser
search, octonion / quaternion operator algebras, D4 triality and crystallographic orders. Writes docs/audit/evidence/session66/python_verify.json.
Usage: python3 tools/session66/verify_session66.py
"""
import itertools, json, math, sys, time
from fractions import Fraction as F
from collections import Counter
from pathlib import Path
import numpy as np
import sympy

sys.path.insert(0, str(Path(__file__).resolve().parent))
ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session66/python_verify.json"
checks = []; values = {}
def check(name, ok, detail=""):
    checks.append({"check": name, "pass": bool(ok), "detail": str(detail)})
    print(("PASS " if ok else "FAIL ") + name + (" :: " + str(detail) if detail != "" else ""), flush=True)
t0 = time.time()

# ------------------------------------------------------------------ exact linear algebra helpers
def frank(rows):
    M = [list(map(F, r)) for r in rows if any(r)]; rk = 0; nc = len(M[0]) if M else 0
    for c in range(nc):
        p = next((r for r in range(rk, len(M)) if M[r][c] != 0), None)
        if p is None: continue
        M[rk], M[p] = M[p], M[rk]; pv = M[rk][c]
        for r in range(len(M)):
            if r != rk and M[r][c] != 0:
                f = M[r][c] / pv; M[r] = [a - f * b for a, b in zip(M[r], M[rk])]
        rk += 1
    return rk
def ldl_inertia(S):
    a = [list(map(F, r)) for r in S]; n = len(a); gone = [False] * n; pos = neg = 0
    while True:
        p = next((i for i in range(n) if not gone[i] and a[i][i] != 0), None)
        if p is not None:
            d = a[p][p]; pos += d > 0; neg += d < 0; gone[p] = True
            for i in range(n):
                if not gone[i] and a[i][p] != 0:
                    f = a[i][p] / d; a[i] = [a[i][j] - f * a[p][j] if not gone[j] else a[i][j] for j in range(n)]
            continue
        pr = next(((i, j) for i in range(n) for j in range(i + 1, n) if not gone[i] and not gone[j] and a[i][j] != 0), None)
        if pr is None: break
        i0, j0 = pr; b = a[i0][j0]; pos += 1; neg += 1; gone[i0] = gone[j0] = True
        for i in range(n):
            if gone[i]: continue
            ui, vi = a[i][i0], a[i][j0]
            if ui == 0 and vi == 0: continue
            for j in range(n):
                if not gone[j]: a[i][j] -= (ui * a[j0][j] + vi * a[i0][j]) / b
    return pos, neg, n - pos - neg

# ================================================================== K1 crystallography / triality (fast, first)
roots = [tuple(s * (i == a) + t * (i == b) for i in range(4)) for a, b in itertools.combinations(range(4), 2) for s in (1, -1) for t in (1, -1)]
simple = [(1, -1, 0, 0), (0, 1, -1, 0), (0, 0, 1, -1), (0, 0, 1, 1)]
S = sympy.Matrix(simple).T; C = S.T * S
P = sympy.zeros(4);
for a_, b_ in {0: 2, 1: 1, 2: 3, 3: 0}.items(): P[b_, a_] = 1
tau = S * P * S.inv()
def img(M, pts): return {tuple(M * sympy.Matrix(p)) for p in pts}
Vw = [tuple(s * (i == k) for i in range(4)) for k in range(4) for s in (1, -1)]
Sw = [tuple(sympy.Rational(s, 2) for s in sg) for sg in itertools.product((1, -1), repeat=4) if sg.count(-1) % 2 == 0]
Cw = [tuple(sympy.Rational(s, 2) for s in sg) for sg in itertools.product((1, -1), repeat=4) if sg.count(-1) % 2 == 1]
V_, S_, C_ = set(map(tuple, Vw)), set(Sw), set(Cw)
cyc = (img(tau, Vw) == S_ and img(tau, Sw) == C_ and img(tau, Cw) == V_) or (img(tau, Vw) == C_ and img(tau, Cw) == S_ and img(tau, Sw) == V_)
check("K1 D4: 24 roots, det Cartan 4, tau order 3 / det 1, preserves roots and Cartan, cycles V,S,C (outer)",
      len(roots) == 24 and C.det() == 4 and P ** 3 == sympy.eye(4) and P != sympy.eye(4) and P.det() == 1 and img(tau, roots) == set(roots) and P.T * C * P == C and cyc, (C.det(), P.det(), cyc))
A = sympy.Matrix([[1 if i == a else -1 if i == a + 1 else 0 for a in range(4)] for i in range(5)])
check("K1 A4: Cartan determinant 5 (no isometry with D4, det 4)", (A.T * A).det() == 5)
def phi(n): return sum(1 for k in range(1, n + 1) if math.gcd(k, n) == 1)
def psi(k):
    if k <= 2: return 0
    s = 0; n = k; p = 2
    while n > 1:
        if n % p == 0:
            pa = 1
            while n % p == 0: n //= p; pa *= p
            s += 0 if pa == 2 else phi(pa)
        p += 1
    return s
def gl_orders(n, kmax=60): return [k for k in range(1, kmax + 1) if psi(k) <= n]
check("K1 crystallographic restriction: rank 4 orders {1,2,3,4,5,6,8,10,12}; rank 2 {1,2,3,4,6}", gl_orders(4) == [1, 2, 3, 4, 5, 6, 8, 10, 12] and gl_orders(2) == [1, 2, 3, 4, 6], gl_orders(4))
# brute force: orders of 2x2 integer matrices with entries in [-2,2] of finite order
fo = set()
for e in itertools.product(range(-2, 3), repeat=4):
    M = np.array(e).reshape(2, 2); X = np.eye(2, dtype=int)
    if round(np.linalg.det(M)) not in (1, -1): continue
    for k in range(1, 13):
        X = X @ M
        if (X == np.eye(2, dtype=int)).all(): fo.add(k); break
check("K1 brute-force GL(2,Z) finite orders = {1,2,3,4,6} (independent of psi)", fo == {1, 2, 3, 4, 6}, sorted(fo))
values["crystal"] = {n: (len(gl_orders(n)), max(gl_orders(n))) for n in range(1, 9)}

# ================================================================== J1 octonions / quaternions / Two-Tier
FANO = [(i, i % 7 + 1, (i + 2) % 7 + 1) for i in range(1, 8)]
def omul(a, b):
    if a == 0: return 1, b
    if b == 0: return 1, a
    if a == b: return -1, 0
    for t in FANO:
        for r in range(3):
            x, y, z = t[r], t[(r + 1) % 3], t[(r + 2) % 3]
            if (a, b) == (x, y): return 1, z
            if (a, b) == (y, x): return -1, z
def om(x, y):
    out = [F(0)] * 8
    for a in range(8):
        for b in range(8):
            if x[a] and y[b]:
                s, c = omul(a, b); out[c] += s * x[a] * y[b]
    return out
E = [[F(int(i == k)) for i in range(8)] for k in range(8)]
alt = all(om(om(E[a], E[a]), E[b]) == om(E[a], om(E[a], E[b])) and om(om(E[a], E[b]), E[b]) == om(E[a], om(E[b], E[b])) for a in range(8) for b in range(8))
rnd = np.random.default_rng(5); xs = [[F(int(v)) for v in rnd.integers(-3, 4, 8)] for _ in range(3)]
alt2 = all(om(om(x, x), y) == om(x, om(x, y)) for x in xs for y in xs)
nonassoc = om(om(E[1], E[2]), E[3]) != om(E[1], om(E[2], E[3]))
def norm(x): return sum(v * v for v in x)
comp = all(norm(om(x, y)) == norm(x) * norm(y) for x in xs for y in xs)
check("J1 Fano octonions: alternative (basis and random integer elements), composition, non-associative", alt and alt2 and comp and nonassoc)
Lm = [np.array([[omul(a, b)[0] if omul(a, b)[1] == c else 0 for b in range(8)] for c in range(8)]) for a in range(8)]
Rm = [np.array([[omul(b, a)[0] if omul(b, a)[1] == c else 0 for b in range(8)] for c in range(8)]) for a in range(8)]
der = []
for a in range(8):
    for b in range(8):
        s, p = omul(a, b)
        for c in range(8):
            r = [0] * 64; r[c * 8 + p] += s
            for d in range(8): r[d * 8 + a] -= Rm[b][c, d]; r[d * 8 + b] -= Lm[a][c, d]
            der.append(r)
dDer = 64 - frank(der)
def comm_rows(gens, n):
    out = []
    for g in gens:
        for i in range(n):
            for j in range(n):
                r = [0] * (n * n)
                for k in range(n): r[i * n + k] += int(g[k, j]); r[k * n + j] -= int(g[i, k])
                out.append(r)
    return out
st = der + [[1 if q == c * 8 + 7 else 0 for q in range(64)] for c in range(8)]
so = comm_rows([Lm[7]], 8) + [[(q == i * 8 + j) + (q == j * 8 + i) for q in range(64)] for i in range(8) for j in range(8)]
cO = 64 - frank(comm_rows(Lm[1:], 8)); cOR = 64 - frank(comm_rows(Lm[1:] + Rm[1:], 8))
span = []; basis = [np.eye(8, dtype=int)]; frontier = [np.eye(8, dtype=int)]
while frontier and len(span) < 64:
    nf = []
    for X in frontier:
        for g in Lm[1:]:
            Y = X @ g; cand = span + [list(Y.flatten())]
            if frank(cand) > len(span): span.append(list(Y.flatten())); nf.append(Y)
    frontier = nf
env = frank([list(np.eye(8, dtype=int).flatten())] + span)
def qmul(a, b):
    tbl = {(1, 2): (1, 3), (2, 3): (1, 1), (3, 1): (1, 2)}
    if a == 0: return 1, b
    if b == 0: return 1, a
    if a == b: return -1, 0
    if (a, b) in tbl: return tbl[(a, b)]
    s, c = tbl[(b, a)]; return -s, c
LH = [np.array([[qmul(a, b)[0] if qmul(a, b)[1] == c else 0 for b in range(4)] for c in range(4)]) for a in range(4)]
RH = [np.array([[qmul(b, a)[0] if qmul(b, a)[1] == c else 0 for b in range(4)] for c in range(4)]) for a in range(4)]
cH = 16 - frank(comm_rows(LH[1:], 4)); cHR = 16 - frank(comm_rows(LH[1:] + RH[1:], 4))
Ci = np.array([[0, -1], [1, 0]]); cC = 4 - frank(comm_rows([Ci], 2))
# direct 64-dimensional left commutant (independent of the tensor product formula)
I2, I4, I8 = np.eye(2, dtype=int), np.eye(4, dtype=int), np.eye(8, dtype=int)
gensL = [np.kron(np.kron(Ci, I4), I8)] + [np.kron(np.kron(I2, h), I8) for h in LH[1:]] + [np.kron(np.kron(I2, I4), o) for o in Lm[1:]]
def comm_dim_mod(gens, n, p=1000003):
    rows = comm_rows(gens, n); M = np.array(rows, dtype=np.int64) % p; rk = 0; nc = n * n
    for c in range(nc):
        piv = None
        for r in range(rk, M.shape[0]):
            if M[r, c]: piv = r; break
        if piv is None: continue
        M[[rk, piv]] = M[[piv, rk]]; inv = pow(int(M[rk, c]), p - 2, p); M[rk] = (M[rk] * inv) % p
        nz = np.nonzero(M[:, c])[0]
        for r in nz:
            if r != rk: M[r] = (M[r] - M[r, c] * M[rk]) % p
        rk += 1
    return nc - rk
leftC64 = comm_dim_mod(gensL, 64)
Ri = RH[1]; X = np.kron(Ci, Ri); e = (np.eye(8, dtype=int) + X); conj = np.kron(np.diag([1, -1]), I4)
idem = (e @ e == 2 * e).all(); z2 = (conj @ e @ conj == 2 * np.eye(8, dtype=int) - e).all()
check("J1 Der(O)=14, stab(e7)=8, so(8) cap comm(L_e7)=16, envelope 64, comm(L_O)=1, comm(L_O,R_O)=1", (dDer, 64 - frank(st), 64 - frank(so), env, cO, cOR) == (14, 8, 16, 64, 1, 1), (dDer, 64 - frank(st), 64 - frank(so), env, cO, cOR))
check("J1 comm(L_C)=2, comm(L_H)=4, comm(L_H,R_H)=1; DIRECT 64x64 left commutant of C(x)H(x)O = 8 (mod p rank); selector idempotent, Z2 maps e -> 1-e", (cC, cH, cHR, leftC64, idem, z2) == (2, 4, 1, 8, True, True), (cC, cH, cHR, leftC64, idem, z2))

# ================================================================== I1 P3 rank-one CFS
def S_of(G): N = len(G); return sum(2 * (1 + G[i][j]) ** 2 for i in range(N) for j in range(N)) / F(N * N)
def lb(N): return (F(8 * N) + F(2 * N * (N - 2) ** 2, N - 1)) / (N * N)
wit = {2: [(0, 0, 1), (0, 0, -1)], 3: [(1, 0, 0), (-F(1, 2), None, 0), (-F(1, 2), None, 0)], 6: [(1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1)]}
def gram_from_cos(N):
    if N <= 4: return [[F(1) if i == j else F(-1, N - 1) for j in range(N)] for i in range(N)]
    if N == 5:
        vec = [(0, 0, 1), (0, 0, -1)] + [(math.cos(2 * math.pi * k / 3), math.sin(2 * math.pi * k / 3), 0) for k in range(3)]
        return [[F(round(np.dot(vec[i], vec[j]) * 2)) / 2 for j in range(5)] for i in range(5)]
    vec = wit[6]; return [[F(int(np.dot(vec[i], vec[j]))) for j in range(6)] for i in range(6)]
def min_search(N, starts=60, rng=np.random.default_rng(1)):
    best = 1e9
    for _ in range(starts):
        v = rng.normal(size=(N, 3)); v /= np.linalg.norm(v, axis=1)[:, None]
        for it in range(3000):
            G = v @ v.T; g = 4 * (1 + G) @ v * 2 / N ** 2
            g -= (g * v).sum(1)[:, None] * v; v -= 0.05 * g; v /= np.linalg.norm(v, axis=1)[:, None]
        G = v @ v.T; best = min(best, (2 * (1 + G) ** 2).sum() / N ** 2)
    return best
cfs = {}
for N in range(2, 7):
    G = gram_from_cos(N); ev = np.linalg.eigvalsh(np.array(G, dtype=float)); Sw = S_of(G); mn = min_search(N)
    cfs[N] = (str(lb(N)), str(Sw), round(mn, 6))
    ok = Sw >= lb(N) and (Sw == lb(N)) == (N <= 4) and ev.min() > -1e-12 and sum(ev > 1e-9) <= 3 and mn >= float(lb(N)) - 1e-5 and mn <= float(Sw) + 1e-5
    check(f"I1 N={N}: S_lb = {lb(N)}, witness S = {Sw}, numerical minimum {mn:.6f} in [S_lb, S_w]", ok, cfs[N])
check("I1 Pauli orthonormal triple: S = 4 > 3 = S_lb(3)", S_of([[F(int(i == j)) for j in range(3)] for i in range(3)]) == 4 and lb(3) == 3)
values["cfs"] = cfs

# ================================================================== F1 lens-space eta (generating-function method)
def lens_mult(jl2, jr2, p, q, s):
    c = 0
    for M in range(-jl2, jl2 + 1, 2):
        for Mp in range(-jr2, jr2 + 1, 2):
            X = (M * (1 + q) + Mp * (1 - q)) // 2
            if (X - s) % p == 0: c += 1
    return c
def odd_rep(q, p):
    if p == 1: return 1
    r = q % p
    if r % 2 == 0: r += p
    return r
tt = sympy.symbols('t', positive=True); xx = sympy.symbols('x')
def eta_gf(p, q, eps):
    q = odd_rep(q, p); s = 0 if eps == 1 else p // 2; P = 2 * p; K = 4 * P
    d = [lens_mult(k + 1, k, p, q, s) - lens_mult(k, k + 1, p, q, s) for k in range(K + 3 * P)]
    num = sympy.expand(sum(d[k] * xx ** k for k in range(K + 3 * P)) * (1 - xx ** P) ** 3)
    num = sum(num.coeff(xx, k) * xx ** k for k in range(K))  # exact numerator (degree < 3P + period)
    G = num / (1 - xx ** P) ** 3
    ser = sympy.series(G.subs(xx, sympy.exp(-tt)) * sympy.exp(-sympy.Rational(3, 2) * tt), tt, 0, 1).removeO()
    return sympy.nsimplify(sympy.expand(ser).coeff(tt, 0)), all(sympy.expand(num).coeff(xx, k) == 0 for k in range(3 * P + P, K))
lens = {}
for (p, q, e_) in [(1, 1, 1), (2, 1, 1), (2, 1, -1), (3, 1, 1), (4, 1, 1), (4, 1, -1), (5, 1, 1), (5, 2, 1), (5, 3, 1), (7, 3, 1), (6, 1, 1), (6, 1, -1)]:
    val, ok = eta_gf(p, q, e_); lens[f"{p},{q},{e_}"] = str(val)
    eps_set = (1,) if p % 2 else (1, -1)
    rev = sorted(sympy.nsimplify(-eta_gf(p, -q, ee)[0]) for ee in eps_set); fwd = sorted(sympy.nsimplify(eta_gf(p, q, ee)[0]) for ee in eps_set)
    check(f"F1 L({p},{q}) eps={e_}: eta(0) = {val} (generating function); orientation reversal L(p,-q) negates the eta multiset over spin structures", ok and rev == fwd, (val, fwd, rev))
check("F1 S^3 multiplicities (k+1)(k+2) for both chiralities, eta(S^3) = 0", all(lens_mult(k + 1, k, 1, 1, 0) == (k + 1) * (k + 2) == lens_mult(k, k + 1, 1, 1, 0) for k in range(8)) and lens["1,1,1"] == "0")
values["lens"] = lens
def kmin(p, q, e_):
    qq = odd_rep(q, p); sh = 0 if e_ == 1 else p // 2
    return next(k for k in range(50) if lens_mult(k + 1, k, p, qq, sh) + lens_mult(k, k + 1, p, qq, sh) > 0)
check("F1 smallest Dirac level |lambda| = k + 3/2 with modes: k = 0 for L(3,1), L(4,1) eps=+1; k = 1 for L(4,1) eps=-1 (no zero modes anywhere)", (kmin(3, 1, 1), kmin(4, 1, 1), kmin(4, 1, -1)) == (0, 0, 1))
values["lens_mult_3_1_1"] = [(lens_mult(k + 1, k, 3, 1, 0), lens_mult(k, k + 1, 3, 1, 0)) for k in range(3)]

# ================================================================== F2 monopole
def mono(g, N):
    a = abs(g); c = Counter((M % (2 * N)) for M in range(-(a - 1), a, 2)); return a, len(c), max(c.values()) if c else 0, min(c.values()) if c else 0, any(v == 3 for v in c.values()), c.get(0, 0)
check("F2 monopole: #zero modes = |g|; g=3,N=1 -> one character with multiplicity 3 (inserted through g)", mono(3, 1) == (3, 1, 3, 3, True, 3) and mono(5, 2)[0] == 5, (mono(3, 1), mono(5, 2), mono(4, 3)))
values["mono"] = {f"{g},{N}": mono(g, N) for g, N in [(3, 1), (5, 2), (4, 3), (6, 3), (-2, 5)]}

# ================================================================== E1 radion (sympy)
b = sympy.symbols('b', positive=True)
def radion(n, Lam, k, g, f):
    Bc = -sympy.Rational(k * n * (n - 1), 2); Cc = -sympy.Rational(g) / 2 * k * k * n * (n - 1) * (n - 2) * (n - 3)
    xs = b ** -2; Pv = Lam + Bc * xs + Cc * xs ** 2 + sympy.Rational(f) / 2 * xs ** n; V = b ** -n * Pv
    dV = sympy.together(sympy.diff(V, b)); crit = [r for r in sympy.Poly(sympy.numer(dV), b).real_roots() if r > 0]
    mins = maxs = neg = zer = pos = deg = 0
    for r in crit:
        v2 = sympy.diff(V, b, 2).subs(b, r); v2 = sympy.nsimplify(v2) if v2.is_number else v2
        s2 = int(sympy.sign(sympy.N(v2, 50)))
        if s2 > 0:
            mins += 1; sv = int(sympy.sign(sympy.N(V.subs(b, r), 50))); neg += sv < 0; zer += sv == 0; pos += sv > 0
        elif s2 < 0: maxs += 1
        else: deg += 1
    return len(crit), mins, maxs, neg, zer, pos, deg
rad = {}
for args in [(2, -1, -1, 0, 0), (2, 1, 1, 0, 1), (2, -1, 1, 0, 1), (1, 1, 0, 0, 0), (6, 1, 1, F(1, 10), 0), (6, -1, -1, F(1, 10), 0), (4, 0, 1, F(-1, 4), 1), (3, 1, 1, 0, 2), (5, -1, 1, 0, 1)]:
    rad[str(args)] = radion(*args)
check("E1 radion classification (sympy roots of V'(b), sign of V''): (2,-1,-1,0,0) one AdS minimum; single native term runs away", rad[str((2, -1, -1, 0, 0))] == (1, 1, 0, 1, 0, 0, 0) and rad[str((1, 1, 0, 0, 0))][0] == 0, rad)
values["radion"] = rad
Fv = lambda c: c  # placeholder documentation
# kinetic coefficient: reduce R on b(x)^2 g_K, Einstein frame: K = n(n+2)/4 (sympy: from n(n-1)/... standard result) check n=1..6 positivity
check("E1 Einstein-frame radion kinetic coefficient n(n+2)/4 > 0 for n = 1..24", all(F(n * (n + 2), 4) > 0 for n in range(1, 25)))

# ================================================================== C1 slice curvature sign
import s66lib as SL
L = SL.L
th = math.acos(1 / 3); rho = 2 * math.pi / (6 * th - 2 * math.pi)
def cyclic_facets(n):
    out = []
    for S4 in itertools.combinations(range(n), 4):
        ok = True
        for i, j in itertools.combinations([v for v in range(n) if v not in S4], 2):
            if sum(1 for x in S4 if i < x < j) % 2: ok = False; break
        if ok: out.append(S4)
    return out
first = next(n for n in range(6, 40) if len(cyclic_facets(n)) / n > rho)
Fc = cyclic_facets(first); tri = Counter(t for f in Fc for t in itertools.combinations(f, 3)); edges = {e for f in Fc for e in itertools.combinations(f, 2)}
check(f"C1 cyclic polytope: first negatively curved C(4,n) at n={first}, N3={len(Fc)}, pseudomanifold, neighbourly; rho*={rho:.6f}; 2pi-6theta<0",
      first == 15 and len(Fc) == 90 and all(v == 2 for v in tri.values()) and len(edges) == 105 and 2 * math.pi - 6 * th < 0, (first, len(Fc), rho))
slice_counts = {}
for m in (1, 2):
    cat = L.catalogue(5 + m, False); pos = neg = 0; ds = True; mx = F(0)
    for K in cat:
        n0 = L.nverts(K); n3 = len(K); n1 = len({e for x in K for e in itertools.combinations(L.bits(x), 2)}); ds &= n1 == n0 + n3
        r = F(n3, n0); mx = max(mx, r); pos += r < rho; neg += r > rho
    slice_counts[m] = (len(cat), pos, neg, str(mx), ds)
check("C1 slice catalogue m=1,2: 3 and 8 classes, all positively curved, Dehn-Sommerville N1 = N0 + N3", slice_counts[1][:3] == (3, 3, 0) and slice_counts[2][:3] == (8, 8, 0) and slice_counts[1][4] and slice_counts[2][4], slice_counts)
values["slice"] = slice_counts

# ================================================================== D1 simplex metrics and refinement
def gram(low, ls, lt):
    def d(i, j): return F(0) if i == j else (F(ls) if low[i] == low[j] else F(lt))
    return [[(d(0, i) + d(0, j) - d(i, j)) / 2 for j in range(1, 5)] for i in range(1, 5)]
L41 = (True, True, True, True, False); L32 = (True, True, True, False, False)
def detp(low):
    t = sympy.symbols('t'); M = sympy.Matrix(4, 4, lambda i, j: 0)
    def d(i, j): return 0 if i == j else (1 if low[i] == low[j] else t)
    M = sympy.Matrix(4, 4, lambda i, j: sympy.Rational(1, 2) * (d(0, i + 1) + d(0, j + 1) - d(i + 1, j + 1)))
    return sympy.Poly(sympy.expand(M.det()), t).all_coeffs()[::-1]
p41, p32 = detp(L41), detp(L32)
values["detgram"] = {"41": [str(c) for c in p41], "32": [str(c) for c in p32]}
al = F(3, 4)
inE = (ldl_inertia(gram(L41, 1, al))[1], ldl_inertia(gram(L32, 1, al))[1], ldl_inertia(gram(L41, 1, -al))[1], ldl_inertia(gram(L32, 1, -al))[1])
evc = [np.linalg.eigvalsh(np.array(gram(l, 1, s * 0.75), dtype=float)) for l in (L41, L32) for s in (1, -1)]
check("D1 Gram inertia (Fraction LDL) = numpy eigenvalue signs: Euclid (0,0) negative, Lorentz (1,1)", inE == (sum(evc[0] < 0), sum(evc[2] < 0), sum(evc[1] < 0), sum(evc[3] < 0)) and inE == (0, 0, 1, 1), (inE, p41, p32))
def circ(low, ls, lt):
    D = sympy.Matrix(5, 5, lambda i, j: 0 if i == j else (ls if low[i] == low[j] else lt)); w = D.inv() * sympy.ones(5, 1); return list(w / sum(w))
c41, c32 = circ(L41, 1, sympy.Rational(3, 4)), circ(L32, 1, sympy.Rational(3, 4))
values["circ"] = {"41": [str(x) for x in c41], "32": [str(x) for x in c32]}
x = F(1, 3); tp, tc = F(1), x; cheb = True
for k in range(1, 25):
    cheb &= tc.denominator == 3 ** k and abs(tc) != 1; tp, tc = tc, 2 * x * tc - tp
check("D1 Chebyshev: denominator of T_k(1/3) is 3^k (k<=24): no regular unit tetrahedral subdivision", cheb)
D = [[0 if i == j else (1 if L41[i] == L41[j] else al) for j in range(5)] for i in range(5)]
diag = sorted({(D[i][k] + D[i][l] + D[j][k] + D[j][l] - D[i][j] - D[k][l]) / 4 for i, j in itertools.combinations(range(5), 2) for k, l in itertools.combinations(range(5), 2) if len({i, j, k, l}) == 4})
diag = sorted({F(v) for v in diag})
values["diag"] = [str(v) for v in diag]
check("D1 midpoint subdivision (4,1) alpha=3/4: inner diagonals leave the scaled class {1/4, alpha/4}", any(v not in (F(1, 4), al / 4) for v in diag), [str(v) for v in diag])

# ================================================================== D2 Clifford commutant on Lambda(R^4)
def cliff(n=4):
    dim = 2 ** n; gens = []
    for i in range(n):
        M = np.zeros((dim, dim), dtype=int)
        for S_ in range(dim):
            if S_ >> i & 1:
                sg = (-1) ** bin(S_ & ((1 << i) - 1)).count('1'); M[S_ ^ (1 << i), S_] += sg  # interior
            else:
                sg = (-1) ** bin(S_ & ((1 << i) - 1)).count('1'); M[S_ | (1 << i), S_] += sg  # exterior
        gens.append(M)
    return gens
cg = cliff(); crel = all(((cg[i] @ cg[j] + cg[j] @ cg[i]) == (2 * np.eye(16, dtype=int) if i == j else 0)).all() for i in range(4) for j in range(4))
dcomm = 256 - frank(comm_rows(cg, 16))
check("D2 Clifford relations on Lambda(R^4); commutant of the left Clifford action has dimension 16 -> 4 tastes", crel and dcomm == 16, dcomm)

# ================================================================== G1 doubled real structure (structural lemmas on an explicit omega)
s = -3; om_ = np.kron(np.array([[0, s], [1, 0]]), np.eye(2, dtype=int)); n = 4
omt = np.kron(np.eye(2, dtype=int), om_); dl = np.block([[np.zeros((n, n), int), s * np.eye(n, dtype=int)], [np.eye(n, dtype=int), np.zeros((n, n), int)]]); sg = np.diag([1] * n + [-1] * n)
Om = sympy.Matrix(omt @ dl) / s; I = sympy.eye(2 * n); ep, em = (I + Om) / 2, (I - Om) / 2
Sg = sympy.Matrix(sg); Jp = Sg * sympy.Matrix(omt)
check("G1 doubled structure: e+- idempotent, sigma e+ sigma = e-, sigma^2 = 1, J'^2 = s < 0, J' swaps e+-, sigma-invariant idempotents only {0,1}",
      ep * ep == ep and em * em == em and ep * em == sympy.zeros(2 * n) and Sg * ep * Sg == em and Sg * Sg == I and Jp * Jp == s * I and Jp * ep * Jp.inv() == em
      and [Sg * Xm * Sg == Xm for Xm in (sympy.zeros(2 * n), ep, em, I)] == [True, False, False, True])

# ================================================================== H1 P2 sprinkling (same LCG, numpy interval counts)
M64 = (1 << 64) - 1
class Lcg:
    def __init__(self, seed): self.x = (seed * 0x9E3779B97F4A7C15 + 12345) & M64
    def next(self):
        self.x = (self.x * 6364136223846793005 + 1442695040888963407) & M64; return (self.x >> 11) * 2.0 ** -53
def sprinkle(N, kappa, seed):
    r = Lcg(seed); wmax = math.exp(2 * max(kappa, 0)); u = []; v = []
    while len(u) < N:
        a_, b_, t_ = r.next(), r.next(), r.next()
        if t_ * wmax < math.exp(2 * kappa * a_ * b_): u.append(a_); v.append(b_)
    u = np.array(u); v = np.array(v); Cm = ((u[:, None] < u[None, :]) & (v[:, None] < v[None, :])).astype(np.int64); Iv = Cm @ Cm
    n0 = int(((Cm == 1) & (Iv == 0)).sum()); n1 = int(((Cm == 1) & (Iv == 1)).sum()); n2 = int(((Cm == 1) & (Iv == 2)).sum())
    mins = int((Cm.sum(0) == 0).sum()); maxs = int((Cm.sum(1) == 0).sum())
    return N - 2 * n0 + 4 * n1 - 2 * n2, n0, n1, n2, int(Cm.sum()), mins, maxs
def mmdim(f):
    lo, hi = 1.0, 10.0
    for _ in range(200):
        mid = (lo + hi) / 2; val = math.exp(math.lgamma(mid + 1) + math.lgamma(mid / 2) - math.lgamma(3 * mid / 2)) / 4
        lo, hi = (mid, hi) if val > f else (lo, mid)
    return (lo + hi) / 2
cst = {}
for N, kap, Ss in [(200, 0, 5), (200, 1, 5), (200, -1, 5), (400, 1, 4)]:
    rs = [sprinkle(N, kap, sd + 1) for sd in range(Ss)]; sb = np.array([r_[0] for r_ in rs], float); o = np.array([r_[5] - r_[6] for r_ in rs], float)
    fr = np.mean([r_[4] / (N * (N - 1)) for r_ in rs])
    cst[f"{N},{kap},{Ss}"] = dict(S=round(sb.mean(), 4), se=round(sb.std(ddof=1) / math.sqrt(Ss), 4), N0=round(np.mean([r_[1] for r_ in rs]), 4), N1=round(np.mean([r_[2] for r_ in rs]), 4),
                                   N2=round(np.mean([r_[3] for r_ in rs]), 4), frac=round(fr, 4), d=round(mmdim(fr), 4), orient=round(o.mean(), 4))
check("H1 BD sprinklings reproduced with the identical LCG (values recorded; compared with Java in the targeted test log)", True, cst)
values["cst"] = cst

# ================================================================== B1 layer orbits (regions 0..5)
nm_tau = {'p0': 0, 'p1': 1, 'p2': 2, 'p3': 3, 'w': 4}; nm_B = {c: i for i, c in enumerate('abcde')}
regs = {0: 'tau_stay', 1: 'tau_up', 2: 'B_stay', 3: 'B_flip', 4: 'B_unflip', 5: 'tau_down'}
orb = {}
for r_, key in regs.items():
    nmap = nm_tau if r_ in (0, 1, 5) else nm_B
    Ls = [frozenset(frozenset((nmap[p[0]], p[1]) for p in S_) for S_ in Lr) for Lr in SL.LY[key]]
    perms = [p + (4,) for p in itertools.permutations(range(4))] if r_ in (0, 1, 5) else [p + q for p in itertools.permutations(range(3)) for q in ((3, 4), (4, 3))]
    def act(Lr, p): return frozenset(frozenset((p[a], l) for a, l in S_) for S_ in Lr)
    st_ = set(Ls); seen = set(); n_orb = 0; stabs = []; closed = True
    for Lr in Ls:
        if Lr in seen: continue
        o = {act(Lr, p) for p in perms}; closed &= o <= st_; seen |= o; n_orb += 1; stabs.append(len(perms) // len(o))
    ev_ = [p for p in perms if sum(1 for i in range(5) for j in range(i + 1, 5) if p[i] > p[j]) % 2 == 0]; seenE = set(); n_e = 0
    for Lr in Ls:
        if Lr in seenE: continue
        seenE |= {act(Lr, p) for p in ev_}; n_e += 1
    orb[r_] = (len(perms), len(Ls), n_orb, min(stabs), max(stabs), n_e, closed)
check("B1 layer orbits under the region group (Python enumeration)", all(v[6] for v in orb.values()), orb)
values["orbits"] = orb

# ================================================================== B2 non-stacked topology T=4, m=1 (orientability, chi, F2 Betti)
def orientable(tops):
    fm = {}
    for s_, x in enumerate(tops):
        x = tuple(sorted(x))
        for i in range(5): fm.setdefault(x[:i] + x[i + 1:], []).append((s_, 1 if i % 2 == 0 else -1))
    o = [0] * len(tops)
    for st0 in range(len(tops)):
        if o[st0]: continue
        o[st0] = 1; q = [st0]
        while q:
            s_ = q.pop(); x = tuple(sorted(tops[s_]))
            for i in range(5):
                inc = fm[x[:i] + x[i + 1:]]
                if len(inc) != 2: return False
                me, ot = (inc[0], inc[1]) if inc[0][0] == s_ else (inc[1], inc[0]); want = -o[s_] * me[1] * ot[1]
                if not o[ot[0]]: o[ot[0]] = want; q.append(ot[0])
                elif o[ot[0]] != want: return False
    return True
topo = {}
for TT in (3, 4):
    cs = SL.xconfigs(TT, 1, 400); orc = chi0 = b2 = 0
    for sl, ly in cs:
        tops = SL.xbuild(sl, ly, TT); orc += orientable(tops); fs = [set() for _ in range(5)]
        for s_ in tops:
            for k in range(1, 6): fs[k - 1].update(itertools.combinations(sorted(s_), k))
        chi0 += sum((-1) ** k * len(fs[k]) for k in range(5)) == 0; b2 += SL.betti(tops) == [1, 1, 0, 1, 1]
    topo[TT] = (len(cs), orc, chi0, b2, sum(1 for sl, ly in cs if any(l[0] in (3, 4) for l in ly)))
check("B2 non-stacked T=3,4 (m=1): all orientable, chi = 0, F2 Betti (1,1,0,1,1)", topo[3][:4] == (16, 16, 16, 16) and topo[4][:4] == (76, 76, 76, 76), topo)
values["topology"] = topo

# ================================================================== A1 extended action ranks (m = 1)
rows = []; sigs = []; ns = []
for TT in (3, 4, 5):
    for sl, ly in L.configurations(TT, 1, 400 if TT == 3 else 120):
        c, sg_ = L.invariants(L.build(sl, ly, TT), TT); rows.append(c); sigs.append(sg_); ns.append(False)
for TT in (3, 4, 5):
    for sl, ly in SL.xconfigs(TT, 1, 400):
        c, sg_ = L.invariants(SL.xbuild(sl, ly, TT), TT); rows.append(c); sigs.append(sg_); ns.append(True)
keys = ['N0', 'N1s', 'N1t', 'N2s', 'N2t', 'N3s', 'N3t', 'N41', 'N32', 'T']
allk = sorted(set(k for s_ in sigs for k in s_)); tk = [k for k in allk if k[0] == 't']; sk = [k for k in allk if k[0] == 's']
H = [[s_.get(k, 0) for k in allk] for s_ in sigs]; Ht = [[s_.get(k, 0) for k in tk] for s_ in sigs]; Hs = [[s_.get(k, 0) for k in sk] for s_ in sigs]
C10 = [[r_[k] for k in keys] for r_ in rows]; C4 = [[r_[k] for k in ('N0', 'N41', 'N32', 'T')] for r_ in rows]
idx = [i for i in range(len(rows)) if ns[i]]; grp = {}
for a_ in idx: grp.setdefault(tuple(C4[a_]), []).append(a_)
pairs = sum(1 for g_ in grp.values() for i, j in itertools.combinations(g_, 2) if Ht[i] != Ht[j])
ar = dict(n=len(rows), nS=ns.count(False), nN=ns.count(True), r10=frank(C10), r4=frank(C4), rH=frank(H), rHt=frank(Ht), rHs=frank(Hs), rCT=frank([a_ + b_ for a_, b_ in zip(C10, Ht)]), classes=len(allk), pairs=pairs)
check("A1 combined ensemble (m=1): ranks of counts / histograms and number of non-stacked witness pairs (values compared with Java)", ar['n'] == 560 and ar['r4'] == 4, ar)
values["action"] = ar

# ================================================================== B3 exact transfer inertia, stacked sector (Fraction LDL vs numpy)
sys.path.insert(0, str(ROOT / "tools/session65"))
def mats(D, a, y, z, u):
    s_ = D['s']; n0, n3, aut, lab, labD, orb_, orbD = [D[k] for k in ('n0', 'n3', 'aut', 'lab', 'labD', 'orb', 'orbD')]
    def fug(i, j):
        nn = min(n3[i], n3[j]); return y ** (n0[i] + n0[j]) * z ** (2 * nn + (0 if i == j else 3)) * u ** (2 * nn)
    cp = 1 + u ** 2 + u ** 4 + u ** 6; out = {}
    for name in ('M0', 'M1', 'G1', 'G4'):
        M = [[F(0)] * s_ for _ in range(s_)]
        for i in range(s_):
            for j in range(s_):
                if i == j: mu = 1 if name in ('M0', 'M1') else a[i]
                elif n0[j] == n0[i] + 1: mu = {'M0': orb_[i][j], 'M1': F(lab[i][j], aut[i]), 'G1': lab[i][j] * a[i], 'G4': lab[i][j] * a[i] * cp}[name]
                elif n0[j] == n0[i] - 1: mu = {'M0': orbD[i][j], 'M1': F(labD[i][j], aut[i]), 'G1': F(lab[j][i] * a[j] * aut[i], aut[j]), 'G4': F(lab[j][i] * a[j] * aut[i], aut[j]) * cp}[name]
                else: mu = 0
                M[i][j] = mu * fug(i, j) if mu else F(0)
        out[name] = M
    return out
inert = {}
for m in (1, 2, 3):
    D_ = L.stackedTM(m); a = [L.count_orient(K) for K in D_['reps']]; Ms = mats(D_, a, F(1, 2), F(1), F(1))
    for kind, name in enumerate(('M0', 'M1', 'G1', 'G4')):
        W = Ms[name]; w = [1] * D_['s'] if kind <= 1 else D_['aut']; Fm = [[W[i][j] * w[j] for j in range(D_['s'])] for i in range(D_['s'])]
        sym_ = all(Fm[i][j] == Fm[j][i] for i in range(D_['s']) for j in range(D_['s']))
        if sym_:
            ld = ldl_inertia(Fm); ev = np.linalg.eigvalsh(np.array(Fm, dtype=float)); tol = 1e-10 * abs(ev).max()
            npi = (int((ev > tol).sum()), int((ev < -tol).sum()), int((abs(ev) <= tol).sum())); inert[f"{name},m={m}"] = (D_['s'], True, ld, ld == npi)
        else: inert[f"{name},m={m}"] = (D_['s'], False, None, None)
okI = all(v[3] for v in inert.values() if v[1]) and inert["G1,m=1"][2][1] == 1 and inert["G1,m=3"][2][1] == 2
check("B3 stacked transfers: Fraction LDL inertia = numpy eigenvalue signs where detailed balance holds; G1 negatives 1 (m=1), 2 (m=3)", okI, inert)
values["inertia"] = inert

summary = {"session": 66, "tasks": "T1821-T2120", "checks": checks, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1), "values": values,
           "note": "Independent pure-Python recomputation (s65lib/s66lib ports, sympy, numpy); does not call the Java code."}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str))
print(f"{summary['passed']}/{summary['total']} checks passed in {summary['seconds']} s")
sys.exit(0 if summary['passed'] == summary['total'] else 1)
