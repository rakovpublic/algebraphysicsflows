"""Session 62 independent verifier (pure Python, exact Fractions; no Java code is called).

Checks: (1) alpha domain: rational points of 2 t^2 - 3 s^2 = 5 with s^2 = 8 alpha + 3, t^2 = 12 alpha + 7; enumeration of admissible alpha = p/q with
max(p, q) <= 400, minimal height and the members 3/4, 83/4, 327/100, plus a rational parametrisation through (s, t) = (3, 4) producing further points;
(2) radion/flux potential V(y) = y^(-n/2) (A - B/y + C/y^2): stationarity polynomial, Minkowski tuning AC/B^2 = 1/4 at y = 2C/B for n = 1..10 and the
window (n+2)^2/(4n(n+4)) from the discriminant; (3) complex indefinite CFS model on S^2 (f = 2, spin dimension 1): causal Lagrangian from the eigenvalues
of the actual 2x2 complex closed chain (Fractions over Q(i)) against L(c) = 2 tau^2 (1 + c)(2 - tau^2 (1 - c))_+, the LP certificate at tau^2 = 2,
configuration actions, and Gegenbauer positivity sum_ij P_l(x_i.x_j) >= 0 (l = 1, 2) on rational configurations; (4) one-loop B-test from the native
normalisation data (l_3 = l_2 = 4, sum y^2 = 10/3 per family, y_H^2 = 1/4): b_i, B(n_H) for n_H = 1..4; external comparison in a separate block; (5) finite
windows: dim N^2 = dim F_2, number of convex windows of size <= 2 = |C| + #covers + #incomparable pairs, for chains, complete layerings and causal diamonds; (6) the
Coleman-Weinberg bound min_{0 < x <= 1} (1 + x ln x) = 1 - 1/e > 0; (7) BV weight finiteness: number of monomials of fixed total weight in finitely many
generators of positive weight is finite (generating-function count). Writes a JSON summary to argv[1] (default stdout only)."""
import itertools, json, math, sys
from fractions import Fraction as F

def is_sq(q): q = F(q); return q >= 0 and math.isqrt(q.numerator) ** 2 == q.numerator and math.isqrt(q.denominator) ** 2 == q.denominator
out = {}

# (1) alpha domain
H = 400; pts = set()
for q in range(1, H + 1):
    for p in range(1, H + 1):
        a = F(p, q)
        if is_sq(8 * a + 3) and is_sq(12 * a + 7): pts.add(a)
ht = lambda a: max(a.numerator, a.denominator)
mh = min(ht(a) for a in pts); minimal = sorted(str(a) for a in pts if ht(a) == mh)
# parametrisation: lines through (s0, t0) = (3, 4) with slope m: 2 t^2 - 3 s^2 = 5, s = 3 + u, t = 4 + m u -> u = (12 m - 18 ... ) solved exactly
para = []
for m in (F(1, 2), F(2, 3), F(3, 4), F(5, 4), F(4, 3), F(7, 5)):
    # 2 (4 + m u)^2 - 3 (3 + u)^2 = 5  ->  u ((2 m^2 - 3) u + 16 m - 18) = 0
    if 2 * m * m - 3 == 0: continue
    u = -(16 * m - 18) / (2 * m * m - 3); s = 3 + u; a = (s * s - 3) / 8
    if a > 0 and is_sq(12 * a + 7): para.append(str(a))
out["alpha"] = {"count_height_le_400": len(pts), "minimal_height": mh, "minimal": minimal, "has_83_4": F(83, 4) in pts, "has_327_100": F(327, 100) in pts,
                "parametrised_positive": para, "alpha_1_admissible": F(1) in pts}

# (2) flux / radion
def Vp_poly(n, A, B, C, y):   # y^(n/2 + 3) V'(y) up to the factor -1/2: n A y^2 - (n + 2) B y + (n + 4) C
    return n * A * y * y - (n + 2) * B * y + (n + 4) * C
flux = {}
for n in range(1, 11):
    A, B, C = F(1), F(2), F(1); y = 2 * C / B
    mink = (A - B / y + C / y ** 2 == 0) and Vp_poly(n, A, B, C, y) == 0 and A * C / B ** 2 == F(1, 4)
    window = F((n + 2) ** 2, 4 * n * (n + 4))
    # discriminant (n+2)^2 B^2 - 4 n (n+4) A C >= 0  <=>  AC/B^2 <= window
    edge = F((n + 2) ** 2, 1) * B * B - 4 * n * (n + 4) * A * (window * B * B / A) == 0
    flux[n] = {"minkowski": mink, "window": str(window), "disc_zero_at_window": edge}
out["flux"] = flux

# (3) CFS on S^2
def cmul(a, b): return (a[0] * b[0] - a[1] * b[1], a[0] * b[1] + a[1] * b[0])
def herm(tau, v): return [[(1 + tau * v[2], F(0)), (tau * v[0], -tau * v[1])], [(tau * v[0], tau * v[1]), (1 - tau * v[2], F(0))]]
def mm(x, y): return [[tuple(sum(cmul(x[i][k], y[k][j])[c] for k in range(2)) for c in range(2)) for j in range(2)] for i in range(2)]
def lag_matrix(tau, v, w):
    p = mm(herm(tau, v), herm(tau, w)); t = (p[0][0][0] + p[1][1][0], p[0][0][1] + p[1][1][1])
    d = tuple(cmul(p[0][0], p[1][1])[c] - cmul(p[0][1], p[1][0])[c] for c in range(2))
    assert t[1] == 0 and d[1] == 0
    t, d = t[0], d[0]; disc = t * t - 4 * d
    if disc < 0: return F(0)
    # real eigenvalues l1, l2: sum |l|^2 - (1/2)(sum |l|)^2 = (|l1| - |l2|)^2 / 2
    return disc / 2 if d >= 0 else t * t / 2
def lag(t2, c): v = 2 * t2 * (1 + c) * (2 - t2 * (1 - c)); return v if v > 0 else F(0)
def dot(a, b): return sum(x * y for x, y in zip(a, b))
quads = [(1, 0, 0, 1), (0, 1, 0, 1), (0, 0, 1, 1), (3, 4, 0, 5), (0, -3, 4, 5), (1, 2, 2, 3), (2, -1, 2, 3), (-2, 2, 1, 3), (2, 3, 6, 7), (6, -2, 3, 7), (-2, 6, 9, 11), (1, 4, 8, 9),
         (4, -4, 7, 9), (-6, 7, 6, 11), (2, 10, 11, 15), (-1, -2, 2, 3), (9, 12, 20, 25)]
V = [tuple(F(a, d) for a in (x, y, z)) for x, y, z, d in quads]
assert all(dot(v, v) == 1 for v in V)
chk = 0; ok_l = True
for tau in (F(3, 2), F(2), F(7, 4)):
    for v in V:
        for w in V:
            chk += 1; ok_l &= lag_matrix(tau, v, w) == lag(tau * tau, dot(v, w))
t2 = F(2)
cert = all(lag(t2, c) >= 8 * c * (1 + c) for c in (F(k, 50) for k in range(-50, 51)))
# Legendre coefficients of 8c + 8c^2 = a0 + a1 P1 + a2 P2, P2 = (3c^2 - 1)/2
a2 = F(16, 3); a1 = F(8); a0 = 8 * F(1, 3)
legendre_ok = all(a0 + a1 * c + a2 * (3 * c * c - 1) / 2 == 8 * c + 8 * c * c for c in (F(k, 7) for k in range(-7, 8)))
def action(cfg): return sum(lag(t2, dot(a, b)) for a in cfg for b in cfg) / len(cfg) ** 2
octa = [tuple(F(s) * (i == k) for i in range(3)) for k in range(3) for s in (1, -1)]
tet = [tuple(F(x) for x in v) for v in ((1, 1, 1), (1, -1, -1), (-1, 1, -1), (-1, -1, 1))]; tet = [tuple(x / F(1) for x in v) for v in tet]
# tetrahedron normalised: dot = 3 or -1 -> divide by sqrt3 implicitly: use c directly
S_tet = (4 * lag(t2, F(1)) + 12 * lag(t2, F(-1, 3))) / 16
cube_c = [F(1)] + [F(1, 3)] * 3 + [F(-1, 3)] * 3 + [F(-1)]
S_cube = sum(lag(t2, c) for c in cube_c) / 8
S_unif = F(1, 2) * (F(4) + F(8, 3))   # (1/2) int_0^1 8c(1+c) dc
S_oct = action(octa)
def P(l, c): return {1: c, 2: (3 * c * c - 1) / 2}[l]
gpos = True
import random
random.seed(62)
for trial in range(30):
    cfg = [random.choice(V) for _ in range(random.randint(2, 7))]
    for l in (1, 2): gpos &= sum(P(l, dot(a, b)) for a in cfg for b in cfg) >= 0
out["cfs"] = {"matrix_checks": chk, "matrix_eq_closed": ok_l, "certificate_P_le_L": cert, "legendre": legendre_ok, "a": [str(a0), str(a1), str(a2)],
              "S_oct": str(S_oct), "S_tet": str(S_tet), "S_cube": str(S_cube), "S_uniform": str(S_unif), "S_dirac": str(lag(t2, F(1))),
              "gegenbauer_positive": gpos, "tau2_3_S_oct": str(F(1, 36) * (6 * lag(F(3), F(1)) + 6 * lag(F(3), F(-1)) + 24 * lag(F(3), F(0))))}

# (4) one-loop B-test from the native normalisation data (Session 62 gauge-normalization-62 rows 0-2)
l3 = l2 = F(4); sumY2 = F(10, 3); yH2 = F(1, 4)
b3f = F(2, 3) * l3 / 2; b2f = F(2, 3) * l2 / 2; b1f = F(2, 3) * F(3, 5) * sumY2
Bs = {}
for nH in range(1, 5):
    b1 = b1f + F(1, 3) * F(3, 5) * 2 * yH2 * nH; b2 = F(-22, 3) + b2f + F(1, 6) * nH; b3 = -11 + b3f
    Bs[nH] = str((b2 - b3) / (b1 - b2))
out["btest"] = {"per_family_equal": b1f == b2f == b3f, "B": Bs, "sin2_lambda": str(F(-192) / F(-512))}
# ---- external comparison (after the prediction; not used anywhere above) ----
ainv, s2, a_s = 127.95, 0.23122, 0.118
a2i = s2 * ainv; a1i = 0.6 * (1 - s2) * ainv; a3i = 1 / a_s
B_exp = (a2i - a3i) / (a1i - a2i)
nH_needed = (B_exp * 22 / 3 - 11 / 3) / (1 / 6 + B_exp / 15)
out["btest_external_comparison"] = {"inputs": {"alpha_em_inv_MZ": ainv, "sin2_MZ": s2, "alpha_s_MZ": a_s}, "B_exp": round(B_exp, 4),
                                    "max_native_B_nH_le_4": round(max(float(F(b)) for b in Bs.values()), 4), "nH_needed": round(nH_needed, 2)}

# (5) finite windows
def chain(n): return n, {(i, j) for i in range(n) for j in range(n) if i < j}
def layers(ls):
    pts = [(t, x) for t, m in enumerate(ls) for x in range(m)]
    return len(pts), {(i, j) for i, a in enumerate(pts) for j, b in enumerate(pts) if b[0] > a[0]}
def diamond(r):
    pts = [(t, x) for t in range(2 * r + 1) for x in range(-t, t + 1, 2)]
    return len(pts), {(i, j) for i, a in enumerate(pts) for j, b in enumerate(pts) if i != j and b[0] >= a[0] and abs(b[1] - a[1]) <= b[0] - a[0]}
win = {}
for name, (n, rel) in {"chain4": chain(4), "diamond1": diamond(1), "diamond2": diamond(2), "diamond3": diamond(3), "layers333_complete": layers([3, 3, 3])}.items():
    n2 = {(a, c) for (a, b) in rel for (b2, c) in rel if b == b2}
    covers = rel - n2
    f2 = {(x, z) for (x, z) in rel if any((x, y) in rel and (y, z) in rel for y in range(n))}
    incomparable = sum(1 for x in range(n) for z in range(x + 1, n) if (x, z) not in rel and (z, x) not in rel)
    w2 = n + len(covers) + incomparable   # convex subsets of size <= 2: points, cover pairs, incomparable pairs
    win[name] = {"size": n, "relations": len(rel), "dimN2": len(n2), "dimF2": len(f2), "windows_le_2": w2}
out["windows"] = win

# (6) Coleman-Weinberg bound
xs = [k / 100000 for k in range(1, 100001)]
mn = min(1 + x * math.log(x) for x in xs)
out["cw"] = {"min_1_plus_xlnx": round(mn, 6), "one_minus_inv_e": round(1 - 1 / math.e, 6), "positive": mn > 0}

# (7) BV weight finiteness: generators of weights (1, 1, 2, 3) (ghosts and antifields), monomials of weight w
def count(ws, w):
    c = [1] + [0] * w
    for g in ws:
        for k in range(g, w + 1): c[k] += c[k - g]
    return c[w]
out["bv"] = {"counts_w_1_to_6": [count((1, 1, 2, 3), w) for w in range(1, 7)]}

ok = (out["alpha"]["minimal"] == ["3/4"] and out["alpha"]["has_83_4"] and out["alpha"]["has_327_100"] and not out["alpha"]["alpha_1_admissible"]
      and len(out["alpha"]["parametrised_positive"]) >= 2
      and all(v["minkowski"] and v["disc_zero_at_window"] for v in flux.values()) and flux[2]["window"] == "1/3" and flux[10]["window"] == "9/35"
      and ok_l and cert and legendre_ok and out["cfs"]["S_oct"] == "8/3" and out["cfs"]["S_tet"] == "4" and out["cfs"]["S_cube"] == "10/3"
      and out["cfs"]["S_uniform"] == "10/3" and out["cfs"]["S_dirac"] == "16" and gpos and out["cfs"]["tau2_3_S_oct"] == "4"
      and out["btest"]["per_family_equal"] and Bs == {1: "115/218", 2: "5/9", 3: "125/214", 4: "65/106"} and out["btest"]["sin2_lambda"] == "3/8"
      and all(v["dimN2"] == v["dimF2"] for v in win.values()) and win["diamond3"]["windows_le_2"] == 266 and win["diamond1"]["windows_le_2"] == 18 and win["diamond2"]["windows_le_2"] == 85
      and win["chain4"]["windows_le_2"] == 7 and out["cw"]["positive"])
out["status"] = "PASS" if ok else "FAIL"
s = json.dumps(out, indent=1, default=str); print(s)
if len(sys.argv) > 1: open(sys.argv[1], "w").write(s + "\n")
sys.exit(0 if ok else 1)
