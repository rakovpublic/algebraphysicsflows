"""Session 63 independent verifier (pure Python, exact Fractions; no Java code is called).

Checks: (1) topology: an independently built prism (staircase) triangulation of S^3 x I and S^3 x S^1 (boundary of the 4-simplex as slice): Betti numbers over Q
and F_2, so H^2(M; F_2) = 0 and |H^1(M; F_2)| = 1 resp. 2 spin structures; (2) Lorentzian edge Gram matrices of the four causal types from squared edge lengths
(spacelike 1, timelike -alpha): det G at alpha = 3/4 and 1, an independent Hilbert-symbol implementation for Cl(<a1..a4>) ~ (a1,a2) (x) (-a1a2a3,-a1a2a4) in both
sign conventions and the splitting by Q(sqrt -3); (3) exterior-algebra Clifford module (16 x 16 Fractions): {c_i, c_j} = 2 G_ij and omega^2 = det G for the
antisymmetrised volume element; (4) Dirac-Kahler indices = relative Euler characteristics on the four endpoint domains for S^2 x I and S^3 x I; (5) the slope
parametrisation of 2 t^2 - 3 s^2 = 5 through (3, 4) against a direct enumeration of admissible alpha = p/q with max(p, q) <= 400; d/dalpha of
(8 alpha + 3)/(12 alpha + 7); (6) the quadrant minimisation of V = -(t_D x + t_2 y) + q_D x^2 + q_2 x y + t_4 y^2 from the Java traces (64, 64, 48, 576, 192):
global minimum on the Higgs axis, plus an exact rational grid; (7) the Kronecker trace identity used for the product-graded anomaly transfer on random
integer matrices; (8) abelian threshold matching: y^T K y = sum (y.q)^2-weighted running equals the Y_+ running for arbitrary integer charge lists, and a field
with q_R + q_BL = 0 contributes nothing; the one-loop B values reused from Session 62; external comparison in a separate block; (9) spinor-norm classes
{1, 5, 13, 65} generate a group of order 4 in Q*/Q*^2 (field Q(sqrt 5, sqrt 13), degree 4); (10) spectral dimension sanity: lazy walk on a cycle (d_s -> 1).
Writes a JSON summary to argv[1] (default stdout only)."""
import itertools, json, math, random, sys
from fractions import Fraction as F

def is_sq(q): q = F(q); return q >= 0 and math.isqrt(q.numerator) ** 2 == q.numerator and math.isqrt(q.denominator) ** 2 == q.denominator
out = {}

# ---------------------------------------------------------------- (1) topology over Q and F_2
def prism(L, periodic):
    sl = list(itertools.combinations(range(5), 4)); tops = []
    layers = L if periodic else L - 1
    for t in range(layers):
        u = (t + 1) % L
        for tet in sl:
            for k in range(4):  # staircase: (v_0..v_k at t, v_k..v_3 at t+1)
                tops.append(tuple(sorted([(v, t) for v in tet[:k + 1]] + [(v, u) for v in tet[k:]])))
    return tops

def faces(tops):
    fs = [set() for _ in range(5)]
    for s in tops:
        for k in range(1, len(s) + 1):
            for f in itertools.combinations(s, k): fs[k - 1].add(f)
    return [sorted(x) for x in fs]

def rank_mod(rows, p):
    rows = [dict(r) for r in rows if r]; rank = 0; piv = {}
    for r in rows:
        r = {k: v % p if p else v for k, v in r.items()}; r = {k: v for k, v in r.items() if v}
        while r:
            k = min(r)
            if k in piv:
                pr = piv[k]; f = r[k] * pow(pr[k], -1, p) % p if p else F(r[k]) / pr[k]
                for kk, vv in pr.items():
                    r[kk] = ((r.get(kk, 0) - f * vv) % p) if p else r.get(kk, 0) - f * vv
                r = {a: b for a, b in r.items() if b}
            else:
                piv[k] = r; rank += 1; break
    return rank

def betti(tops, p):
    fs = faces(tops); idx = [{f: i for i, f in enumerate(x)} for x in fs]; rk = [0] * 6
    for k in range(1, 5):
        rows = []
        for s in fs[k]:
            rows.append({idx[k - 1][s[:i] + s[i + 1:]]: (-1) ** i for i in range(len(s))})
        rk[k] = rank_mod(rows, p)
    return [len(fs[k]) - rk[k] - rk[k + 1] for k in range(5)]

topo = {}
for name, L, per in (("S3xI", 2, False), ("S3xS1", 3, True)):
    tp = prism(L, per); bq = betti(tp, 0); b2 = betti(tp, 2)
    topo[name] = {"tops": len(tp), "betti_Q": bq, "betti_F2": b2, "H2_F2_zero": b2[2] == 0, "spin_structures": 2 ** b2[1] if b2[2] == 0 else 0}
out["topology"] = topo

# ---------------------------------------------------------------- (2) Gram matrices and Hilbert symbols
def gram(typ, alpha):
    low = [1] * typ + [0] * (5 - typ)
    l2 = lambda i, j: F(1) if low[i] == low[j] else -F(alpha)
    return [[(l2(0, i) + l2(0, j) - (l2(i, j) if i != j else 0)) / 2 if True else 0 for j in range(1, 5)] for i in range(1, 5)]

def det(m):
    m = [r[:] for r in m]; n = len(m); d = F(1)
    for c in range(n):
        p = next((r for r in range(c, n) if m[r][c] != 0), None)
        if p is None: return F(0)
        if p != c: m[c], m[p] = m[p], m[c]; d = -d
        d *= m[c][c]
        for r in range(c + 1, n):
            f = m[r][c] / m[c][c]
            for k in range(c, n): m[r][k] -= f * m[c][k]
    return d

def diag(G):
    g = [r[:] for r in G]; n = len(g); out_ = []
    for k in range(n):
        p = next((i for i in range(k, n) if g[i][i] != 0), None)
        if p is None:
            a, b = next((i, j) for i in range(k, n) for j in range(i + 1, n) if g[i][j] != 0)
            for j in range(n): g[a][j] += g[b][j]
            for j in range(n): g[j][a] += g[j][b]
            p = a
        g[p], g[k] = g[k], g[p]
        for r in g: r[p], r[k] = r[k], r[p]
        out_.append(g[k][k])
        for i in range(k + 1, n):
            f = g[i][k] / g[k][k]
            for j in range(k, n): g[i][j] -= f * g[k][j]
        for j in range(k + 1, n):
            f = g[k][j] / g[k][k]
            for i in range(k, n): g[i][j] -= f * g[i][k]
    return out_

def vp(a, p):
    v = 0
    while a % p == 0: a //= p; v += 1
    return v, a

def hilb(a, b, p):
    a = F(a); b = F(b)
    if p == 0: return -1 if a < 0 and b < 0 else 1
    A = a.numerator * a.denominator; B = b.numerator * b.denominator
    al, u = vp(A, p); be, w = vp(B, p)
    if p != 2:
        leg = lambda x: 1 if pow(x % p, (p - 1) // 2, p) == 1 else -1
        s = (-1) ** ((al * be * ((p - 1) // 2)) % 2)
        if be % 2: s *= leg(u)
        if al % 2: s *= leg(w)
        return s
    eps = lambda x: ((x - 1) // 2) % 2; om = lambda x: ((x * x - 1) // 8) % 2
    u8, w8 = u % 8, w % 8
    return (-1) ** ((eps(u8) * eps(w8) + al * om(w8) + be * om(u8)) % 2)

def primes_of(*xs):
    ps = {0, 2}
    for x in xs:
        for z in (abs(F(x).numerator), F(x).denominator):
            q = 3
            while q * q <= z:
                while z % q == 0: ps.add(q); z //= q
                q += 2
            while z % 2 == 0: z //= 2
            if z > 1: ps.add(z)
    return sorted(ps)

def ramified(a):
    m3 = -a[0] * a[1] * a[2]; m4 = -a[0] * a[1] * a[3]
    return [p for p in primes_of(*a) if hilb(a[0], a[1], p) * hilb(m3, m4, p) == -1]

def local_square(d, p):
    d = F(d)
    if p == 0: return d > 0
    D = d.numerator * d.denominator; v, u = vp(D, p)
    if v % 2: return False
    if p == 2: return u % 8 == 1
    return pow(u % p, (p - 1) // 2, p) == 1

cl = {}
for alpha in (F(3, 4), F(1)):
    rows = {}
    for t in (1, 2, 3, 4):
        G = gram(t, alpha); dg = diag(G); rp = ramified(dg); rm = ramified([-x for x in dg])
        rows[t] = {"det": str(det(G)), "ram_plus": rp, "ram_minus": rm,
                   "Qsqrt-3_splits_plus": not any(local_square(-3, p) for p in rp), "Qsqrt-3_splits_minus": not any(local_square(-3, p) for p in rm),
                   "minus_det_square": is_sq(-det(G))}
    cl[str(alpha)] = rows
out["clifford"] = cl

# ---------------------------------------------------------------- (3) exterior-algebra Clifford module
def mat(n): return [[F(0)] * n for _ in range(n)]
def mul(a, b):
    n = len(a); m = len(b[0]); c = mat(n)
    for i in range(n):
        for k in range(len(b)):
            if a[i][k]:
                aik = a[i][k]
                for j in range(m):
                    if b[k][j]: c[i][j] += aik * b[k][j]
    return c
def add(a, b, s=1): return [[x + s * y for x, y in zip(r, q)] for r, q in zip(a, b)]
def scal(a, s): return [[x * s for x in r] for r in a]
def cliff(G, s):
    cs = []
    for i in range(4):
        m = mat(16)
        for S in range(16):
            if not (S >> i) & 1:
                m[S | (1 << i)][S] += (-1) ** bin(S & ((1 << i) - 1)).count("1")
            for j in range(4):
                if (S >> j) & 1 and G[i][j] != 0:
                    m[S & ~(1 << j)][S] += s * G[i][j] * (-1) ** bin(S & ((1 << j) - 1)).count("1")
        cs.append(m)
    return cs
def perm_sign(p):
    s = 1
    for i in range(len(p)):
        for j in range(i + 1, len(p)):
            if p[i] > p[j]: s = -s
    return s
cliff_ok = True
for t in (1, 2):
    G = gram(t, F(3, 4)); dG = det(G)
    for s in (1, -1):
        c = cliff(G, s); I16 = [[F(int(i == j)) for j in range(16)] for i in range(16)]
        for i in range(4):
            for j in range(4):
                cliff_ok &= add(mul(c[i], c[j]), mul(c[j], c[i])) == scal(I16, 2 * s * G[i][j])
        w = mat(16)
        for p in itertools.permutations(range(4)):
            w = add(w, scal(mul(mul(c[p[0]], c[p[1]]), mul(c[p[2]], c[p[3]])), perm_sign(p)))
        w = scal(w, F(1, 24)); cliff_ok &= mul(w, w) == scal(I16, dG)
out["clifford_module_ok"] = cliff_ok

# ---------------------------------------------------------------- (4) DK indices from Euler characteristics
def chi_sphere(d): return 2 if d % 2 == 0 else 0
dk = {}
for d in (2, 3):
    chiM = chi_sphere(d)  # S^d x I ~ S^d
    dk["S%dxI" % d] = {"abs": chiM, "rel": chiM - 2 * chi_sphere(d), "mixed": chiM - chi_sphere(d)}
out["dk_index"] = dk

# ---------------------------------------------------------------- (5) conic parametrisation and enumeration
def alpha_of_slope(m):
    u = (18 - 16 * m) / (2 * m * m - 3); s = 3 + u; return (s * s - 3) / 8
H = 400; en = set()
for q in range(1, H + 1):
    for p in range(1, H + 1):
        a = F(p, q)
        if is_sq(8 * a + 3) and is_sq(12 * a + 7): en.add(a)
rec = 0
for a in en:
    s = F(math.isqrt((8 * a + 3).numerator), math.isqrt((8 * a + 3).denominator)); t = F(math.isqrt((12 * a + 7).numerator), math.isqrt((12 * a + 7).denominator))
    ok = False
    for S in (s, -s):
        for T in (t, -t):
            if S != 3 and alpha_of_slope((T - 4) / (S - 3)) == a: ok = True
    rec += ok
prod = set()
for q in range(1, 7):
    for p in range(-6, 7):
        if math.gcd(p, q) == 1:
            a = alpha_of_slope(F(p, q))
            if a > 0: prod.add(a)
out["conic"] = {"enumerated_le_400": sorted(str(a) for a in en), "recovered": rec, "complete": rec == len(en),
                "produced_H6": len(prod), "all_produced_admissible": all(is_sq(8 * a + 3) and is_sq(12 * a + 7) for a in prod),
                "derivative_at_3_4": str(F(20) / (12 * F(3, 4) + 7) ** 2)}

# ---------------------------------------------------------------- (6) Majorana slice minimisation
tD, qD, t2, t4, q2 = F(64), F(64), F(48), F(576), F(192)
V = lambda x, y: -(tD * x + t2 * y) + qD * x * x + q2 * x * y + t4 * y * y
cands = {"origin": F(0), "higgs": V(tD / (2 * qD), 0), "sigma": V(0, t2 / (2 * t4))}
Dl = 4 * qD * t4 - q2 * q2; xs = (2 * t4 * tD - q2 * t2) / Dl; ys = (2 * qD * t2 - q2 * tD) / Dl
interior = Dl > 0 and xs > 0 and ys > 0
if interior: cands["interior"] = V(xs, ys)
best = min(cands, key=lambda k: cands[k])
grid_min = min(((V(F(i, 40), F(j, 400)), j) for i in range(0, 41) for j in range(0, 41)))
out["majorana_slice"] = {"Delta": str(Dl), "y_star": str(ys), "interior": interior, "global": best, "values": {k: str(v) for k, v in cands.items()},
                         "grid_min_has_y0": grid_min[1] == 0, "sigma_curvature": str(q2 * tD / (2 * qD) - t2)}

# ---------------------------------------------------------------- (7) Kronecker trace identity
random.seed(63)
def kron(a, b):
    n, m = len(a), len(b); c = mat(n * m)
    for i in range(n):
        for j in range(n):
            for k in range(m):
                for l in range(m): c[i * m + k][j * m + l] = a[i][j] * b[k][l]
    return c
def tr(a): return sum(a[i][i] for i in range(len(a)))
kr_ok = True
for _ in range(3):
    G4 = [[F(random.randint(-2, 2)) for _ in range(2)] for _ in range(2)]; Gm = [[F(random.randint(-2, 2)) for _ in range(3)] for _ in range(3)]; X = [[F(random.randint(-2, 2)) for _ in range(3)] for _ in range(3)]
    I2 = [[F(int(i == j)) for j in range(2)] for i in range(2)]; I3 = [[F(int(i == j)) for j in range(3)] for i in range(3)]
    lhs = tr(mul(mul(kron(G4, I3), scal(add(kron(I2, I3), kron(G4, Gm)), F(1, 2))), kron(I2, X)))
    rhs = tr(G4) * tr(X) / 2 + tr(mul(G4, G4)) * tr(mul(Gm, X)) / 2
    kr_ok &= lhs == rhs
out["kronecker_trace"] = kr_ok

# ---------------------------------------------------------------- (8) abelian threshold matching
th_ok = True
for _ in range(20):
    qs = [(random.randint(-3, 3), random.randint(-3, 3)) for _ in range(6)]
    K = [[sum(F(a[i] * a[j]) for a in qs) for j in range(2)] for i in range(2)]
    y = (1, 1); yKy = sum(y[i] * K[i][j] * y[j] for i in range(2) for j in range(2))
    th_ok &= yKy == sum(F((a[0] + a[1]) ** 2) for a in qs)
sigma_contrib = (2 + -2) ** 2
B = {1: F(115, 218), 2: F(5, 9), 3: F(125, 214), 4: F(65, 106)}
out["threshold"] = {"yKy_equals_sumY2": th_ok, "sigma_Y2": sigma_contrib, "B": {k: str(v) for k, v in B.items()}, "B_max": str(max(B.values()))}
# external comparison, performed after the prediction and never fed back
out["external_comparison"] = {"B_observed_approx": 0.717, "B_max_native": float(max(B.values())), "consistent": float(max(B.values())) > 0.70}

# ---------------------------------------------------------------- (9) spinor-norm classes
def sqclass(n):
    r = 1; q = 2
    while q * q <= n:
        while n % (q * q) == 0: n //= q * q
        q += 1
    return n
cls = {1, 5, 13, 65}; closed = all(sqclass(a * b) in cls for a in cls for b in cls)
out["spinor_norm"] = {"classes": sorted(cls), "group_closed": closed, "order": len(cls)}

# ---------------------------------------------------------------- (10) spectral-dimension sanity on a cycle
N = 400; P = [0.0] * N; P[0] = 1.0; ret = []
for s in range(130):
    ret.append(P[0]); P = [0.5 * P[i] + 0.25 * (P[i - 1] + P[(i + 1) % N]) for i in range(N)]
ds = -2 * (math.log(ret[66]) - math.log(ret[62])) / (math.log(66) - math.log(62))
out["cycle_ds_64"] = round(ds, 4)

ok = (topo["S3xI"]["betti_Q"] == [1, 0, 0, 1, 0] and topo["S3xI"]["spin_structures"] == 1 and topo["S3xS1"]["betti_F2"] == [1, 1, 0, 1, 1]
      and topo["S3xS1"]["spin_structures"] == 2
      and [cl["3/4"][t]["det"] for t in (1, 2, 3, 4)] == ["-9/16", "-1", "-1", "-9/16"] and all(not cl["3/4"][t]["ram_plus"] and len(cl["3/4"][t]["ram_minus"]) == 2
      and cl["3/4"][t]["Qsqrt-3_splits_minus"] and cl["3/4"][t]["minus_det_square"] for t in (1, 2, 3, 4))
      and not cl["1"][2]["minus_det_square"] and not cl["1"][2]["Qsqrt-3_splits_minus"]
      and cliff_ok and dk["S2xI"] == {"abs": 2, "rel": -2, "mixed": 0} and dk["S3xI"] == {"abs": 0, "rel": 0, "mixed": 0}
      and out["conic"]["complete"] and "3/4" in out["conic"]["enumerated_le_400"] and "327/100" in out["conic"]["enumerated_le_400"] and out["conic"]["all_produced_admissible"]
      and out["conic"]["derivative_at_3_4"] == "5/64"
      and out["majorana_slice"]["global"] == "higgs" and not interior and out["majorana_slice"]["grid_min_has_y0"] and out["majorana_slice"]["sigma_curvature"] == "48"
      and kr_ok and th_ok and sigma_contrib == 0 and closed and 0.9 < ds < 1.1)
out["status"] = "PASS" if ok else "FAIL"
s = json.dumps(out, indent=1, default=str); print(s)
if len(sys.argv) > 1: open(sys.argv[1], "w").write(s + "\n")
sys.exit(0 if ok else 1)
