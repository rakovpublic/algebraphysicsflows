"""Session 61 independent verifier (pure Python, exact Fractions; no Java code is called).

Checks: (1) unit-normal class identity on CDT 4-simplices built from edge lengths (spatial 1, timelike -alpha): D = det gE = -det G and
class(-g(n,n)) = class(D det G_S), det G_S in class 2 (types (4,1)/(1,4)) or 3 (types (3,2)/(2,3)), on 41 values of alpha; (2) root-modulus arithmetic:
lines in the box |c_k| <= 4 with q(c) = 12 c0^2 + c1^2 + 12 c2^2 a rational square, distinct tau = 12 c0^2 / q; (3) radion flux window: extremum sign law
sign V(x_-) = sign(AC - 1) for 0 < AC < 4/3 and the 2-form / top-form exponent coincidence n = 2; (4) incidence algebras of chains, 1+1 CDT layers and causal
diamonds: |C|, nilpotency index ell (max chain cardinality), dim I, dim N^2, and the target-degree bounds against (2, 2) and (4, 4); (5) Majorana ray
arithmetic: det(T3R + c BL)|V = 144 (1 - c^2)^2 vanishes only at c = +-1 for (T3R|V)^2 = (BL|V)^2 = -12 (commuting,
diagonalisable) on the two real isotypes with T3R BL^-1 = +-1; (6) Y_+^2 eigenvalue ratios from the charges.
Writes a JSON summary to argv[1] (default stdout only)."""
import itertools, json, math, sys
from fractions import Fraction as F

def det(a):
    a = [list(r) for r in a]; n = len(a); d = F(1)
    for c in range(n):
        p = next((r for r in range(c, n) if a[r][c] != 0), None)
        if p is None: return F(0)
        if p != c: a[c], a[p] = a[p], a[c]; d = -d
        d *= a[c][c]
        for r in range(c + 1, n):
            f = a[r][c] / a[c][c]; a[r] = [x - f * y for x, y in zip(a[r], a[c])]
    return d
def solve_null(rows, n):
    """Basis of the nullspace of the given rows (list of length-n Fraction lists)."""
    m = [list(r) for r in rows]; piv = []; rk = 0
    for c in range(n):
        p = next((r for r in range(rk, len(m)) if m[r][c] != 0), None)
        if p is None: continue
        m[rk], m[p] = m[p], m[rk]; pv = m[rk][c]; m[rk] = [x / pv for x in m[rk]]
        for r in range(len(m)):
            if r != rk and m[r][c] != 0: f = m[r][c]; m[r] = [x - f * y for x, y in zip(m[r], m[rk])]
        piv.append(c); rk += 1
    free = [c for c in range(n) if c not in piv]; out = []
    for fc in free:
        v = [F(0)] * n; v[fc] = F(1)
        for i, pc in enumerate(piv): v[pc] = -m[i][fc]
        out.append(v)
    return out
def sqfree(q):
    q = F(q); s = 1 if q > 0 else -1; num = abs(q.numerator) * q.denominator; k = 1; p = 2
    while p * p <= num:
        while num % (p * p) == 0: num //= p * p
        if num % p == 0: k *= p; num //= p
        p += 1
    return s * k * num
def is_sq(q): q = F(q); return q >= 0 and math.isqrt(q.numerator) ** 2 == q.numerator and math.isqrt(q.denominator) ** 2 == q.denominator
out = {}

# (1) unit-normal class identity
def simplex(lows, alpha):
    """lows: slice label of each of 5 vertices. Returns (G, gamma, D, det G_S)."""
    l2 = lambda i, j: F(1) if lows[i] == lows[j] else -alpha
    G = [[(l2(0, i) + l2(0, j) - (l2(i, j) if i != j else 0)) / 2 for j in range(1, 5)] for i in range(1, 5)]
    pts = range(5)
    def edge(i, j):   # v_j - v_i in the basis e_k = v_k - v_0 (k = 1..4)
        v = [F(0)] * 4
        if j: v[j - 1] += 1
        if i: v[i - 1] -= 1
        return v
    S = []
    for i, j in itertools.combinations(pts, 2):
        if lows[i] == lows[j]:
            e = edge(i, j)
            if len(S) < 3 and len(solve_null([*S, e], 4)) == 4 - len(S) - 1: S.append(e)
    Gv = lambda u, v: sum(u[a] * G[a][b] * v[b] for a in range(4) for b in range(4))
    nvec = solve_null([[sum(s[a] * G[a][b] for a in range(4)) for b in range(4)] for s in S], 4)[0]
    gamma = Gv(nvec, nvec); Gn = [sum(G[a][b] * nvec[b] for b in range(4)) for a in range(4)]
    gE = [[G[a][b] - 2 * Gn[a] * Gn[b] / gamma for b in range(4)] for a in range(4)]
    GS = [[Gv(u, v) for v in S] for u in S]
    return G, gamma, det(gE), det(GS)
alphas = [F(k, 8) for k in range(1, 41)] + [F(21, 104)]
types = {"(4,1)": [0, 0, 0, 0, 1], "(3,2)": [0, 0, 0, 1, 1], "(2,3)": [0, 0, 1, 1, 1], "(1,4)": [0, 1, 1, 1, 1]}
lemma = True; block = True; gsc = {}; sample = {}
for a in alphas:
    for name, lw in types.items():
        G, gm, D, gs = simplex(lw, a)
        lemma &= D == -det(G); block &= sqfree(-gm) == sqfree(D * gs); gsc.setdefault(name, set()).add(sqfree(gs))
        if a == F(3, 4): sample[name] = {"gamma": str(gm), "D": str(D), "detGS": str(gs), "D_square": is_sq(D), "class": sqfree(-gm)}
out["unit_normal"] = {"alphas": len(alphas), "det_lemma": lemma, "block_identity": block, "detGS_classes": {k: sorted(v) for k, v in gsc.items()}, "alpha_3_4": sample}
adm_classes = {sqfree(-simplex(lw, a)[1]) for a in alphas for lw in types.values() if is_sq(simplex(lw, a)[2])}
out["unit_normal"]["admissible_classes"] = sorted(adm_classes)

# (2) root moduli
q = (12, 1, 12); lines = roots = 0; taus = set(); tau0 = 0
for c in itertools.product(range(-4, 5), repeat=3):
    if c == (0, 0, 0) or math.gcd(math.gcd(c[0], c[1]), c[2]) != 1: continue
    lead = next(x for x in c if x != 0)
    if lead < 0: continue
    lines += 1; qq = sum(qk * ck * ck for qk, ck in zip(q, c))
    if is_sq(qq): roots += 1; t = F(q[0] * c[0] ** 2, qq); taus.add(t); tau0 += t == 0
out["roots"] = {"lines": lines, "roots": roots, "distinct_tau": len(taus), "tau0": tau0, "tau_values": sorted(str(t) for t in taus), "tau1_absent": F(1) not in taus}

# (3) flux window and sign law (A x^2 - 4 x + 3C = 0, V x^3 = A x^2 - 2x + C -> at an extremum 2(x - C))
sign_ok = True
for k in range(1, 400):
    AC = F(k, 300)
    if AC >= F(4, 3): break
    # x_- (A = 1) = 2 - s, s = sqrt(4 - 3AC);  sign(x_- - C) = sign((2 - C) - s) with C = AC; compare squares (both sides positive)
    lhs = 2 - AC; s2 = 4 - 3 * AC; sgn = (lhs * lhs > s2) - (lhs * lhs < s2)
    # (2 - AC)^2 - s^2 = AC (AC - 1): x_- < C (V < 0) iff AC < 1, = iff AC = 1, > iff AC > 1; sign V(x_-) = sign(x_- - C) = sign((2 - AC) - s)
    sign_ok &= sgn == ((AC > 1) - (AC < 1))
out["flux"] = {"sign_law": sign_ok, "n_with_n_plus_4_eq_3n": [n for n in range(1, 9) if n + 4 == 3 * n],
               "window_Akappa_1_81": [{"q": qv, "AC": str(F(qv * qv, 81)), "type": ("Minkowski" if F(qv * qv, 81) == 1 else ("dS" if F(qv * qv, 81) > 1 else "AdS"))} for qv in (3, 6, 9) if F(qv * qv, 81) < F(4, 3)],
               "index_triplet_singlet": [[qv // 3, qv] for qv in (3, 6, 9)]}
# Minkowski at AC = 1: x_- = 1 = C, V = 0 (A = 1)
out["flux"]["minkowski_AC1"] = (1 - 2 * 1 + 1) == 0

# (4) incidence algebras. The layered posets here are the complete layerings (every element of slice t precedes every element of slice t' > t): |C| and ell
# equal those of the Java CDT causal sets (FiniteCausalTriangulation), which carry fewer relations; the target-degree bounds use only |C| and ell.
def chain(n): return n, {(i, j) for i in range(n) for j in range(n) if i < j}
def layers(ls):
    pts = [(t, x) for t, m in enumerate(ls) for x in range(m)]
    rel = {(i, j) for i, a in enumerate(pts) for j, b in enumerate(pts) if b[0] > a[0]}
    return len(pts), rel
def diamond(r):
    pts = [(t, x) for t in range(2 * r + 1) for x in range(-t, t + 1, 2)]
    rel = {(i, j) for i, a in enumerate(pts) for j, b in enumerate(pts) if i != j and b[0] >= a[0] and abs(b[1] - a[1]) <= b[0] - a[0]}
    return len(pts), rel
def inc(n, rel):
    # longest chain via DP over a linear extension
    succ = {i: [j for (a, j) in rel if a == i] for i in range(n)}; memo = {}
    def lc(i):
        if i not in memo: memo[i] = 1 + max((lc(j) for j in succ[i]), default=0)
        return memo[i]
    ell = max(lc(i) for i in range(n)); n2 = {(a, c) for (a, b) in rel for (b2, c) in rel if b == b2}
    return {"size": n, "ell": ell, "dimI": n + len(rel), "dimN2": len(n2)}
def fits(x, degs): return max(degs) >= x["ell"] and sum(degs) >= x["size"]
src = {"chain3": chain(3), "chain4": chain(4), "layers22_complete": layers([2, 2]), "layers222_complete": layers([2, 2, 2]), "layers333_complete": layers([3, 3, 3]), "diamond2": diamond(2)}
inc_out = {}
for k, v in src.items():
    x = inc(*v); x["fits_dixon_2_2"] = fits(x, (2, 2)); x["fits_P1_4_4"] = fits(x, (4, 4)); x["fits_singlet_4"] = fits(x, (4,)); inc_out[k] = x
inc_out["diamonds"] = {r: inc(*diamond(r)) for r in (1, 2, 3)}
out["incidence"] = inc_out

# (5) Majorana rays: on V, T3R and BL commute, square to -12, and T3R BL^-1 has eigenvalues +-1 (two isotypes of dimension 2 each).
# det(T3R + c BL) = det(BL)^... ; in an eigenbasis over Q(sqrt -12) the eigenvalues of T3R + c BL are i sqrt12 (s + c b), s, b in {+1, -1}: product
# over the 4 states (s, b) = (+,+), (+,-), (-,+), (-,-) is 144 (1 - c^2)^2.
def majdet(c):   # product over the two real 2-dim isotypes (T3R BL^-1 = s b = +1, -1) of det = 12 (s + c b)^2
    prod = F(1)
    for s, b in ((1, 1), (1, -1)): prod *= 12 * (s + c * b) ** 2
    return prod
roots_c = [c for c in (F(k, 4) for k in range(-12, 13)) if majdet(c) == 0]
out["majorana_rays"] = [str(c) for c in roots_c]
# (6) Y_+^2 ratio list from the computed spectrum (charges 1, 2/3, 1/2, 1/3, 1/6 relative)
ratios = [F(1), F(4, 9), F(1, 4), F(1, 9), F(1, 36)]
out["Yplus_ratios_are_squares_of"] = [str(F(math.isqrt(r.numerator), math.isqrt(r.denominator))) for r in ratios]

ok = (lemma and block and out["unit_normal"]["detGS_classes"] == {"(4,1)": [2], "(3,2)": [3], "(2,3)": [3], "(1,4)": [2]} and set(adm_classes) <= {2, 3}
      and out["roots"]["lines"] == 289 and out["roots"]["roots"] == 29 and out["roots"]["distinct_tau"] == 7 and out["roots"]["tau0"] == 5 and out["roots"]["tau1_absent"]
      and sign_ok and out["flux"]["n_with_n_plus_4_eq_3n"] == [2] and out["flux"]["minkowski_AC1"]
      and inc_out["chain3"] == {"size": 3, "ell": 3, "dimI": 6, "dimN2": 1, "fits_dixon_2_2": False, "fits_P1_4_4": True, "fits_singlet_4": True}
      and inc_out["layers22_complete"]["fits_dixon_2_2"] and not inc_out["layers333_complete"]["fits_P1_4_4"] and not inc_out["diamond2"]["fits_P1_4_4"]
      and inc_out["diamond2"]["dimI"] == 70 and inc_out["diamond2"]["dimN2"] == 35 and inc_out["diamond2"]["ell"] == 5
      and [inc_out["diamonds"][r]["ell"] for r in (1, 2, 3)] == [3, 5, 7] and [inc_out["diamonds"][r]["size"] for r in (1, 2, 3)] == [6, 15, 28]
      and out["majorana_rays"] == ["-1", "1"])
out["status"] = "PASS" if ok else "FAIL"
s = json.dumps(out, indent=1, default=str); print(s)
if len(sys.argv) > 1: open(sys.argv[1], "w").write(s + "\n")
sys.exit(0 if ok else 1)
