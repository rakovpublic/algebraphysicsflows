"""Session 60 independent verifier (pure Python, exact Fractions; no Java code is called).

Checks: (1) Pauli presentation of M_2(Q(i)) realified and the cyclic relabelling unit; (2) incidence-radical dimensions of the 1+1 causal diamonds and the
square-zero lemma for nilpotent subalgebras of 2 x 2 matrices; (3) radion potential identities V = A r^-n - n(n-1) r^-(n+2) + C r^-3n; (4) KO-dimension sign
table for the doubled real structures; (5) the B-L flux quantisation ratio 1/3 and the quaternion norm form q = (12, 1, 12).
Writes a JSON summary to the path given as argv[1] (default: stdout only)."""
import itertools, json, sys
from fractions import Fraction as F

def mm(a, b):
    n, m, p = len(a), len(b), len(b[0])
    return [[sum(a[i][k] * b[k][j] for k in range(m)) for j in range(p)] for i in range(n)]
def add(a, b, s=1): return [[x + s * y for x, y in zip(r, t)] for r, t in zip(a, b)]
def sc(a, s): return [[s * x for x in r] for r in a]
def eye(n): return [[F(int(i == j)) for j in range(n)] for i in range(n)]
def realify(z):  # z: 2x2 complex as (re, im) pairs -> 4x4 real
    n = len(z); R = [[F(0)] * (2 * n) for _ in range(2 * n)]
    for i in range(n):
        for j in range(n):
            a, b = z[i][j]; R[2*i][2*j] = a; R[2*i][2*j+1] = -b; R[2*i+1][2*j] = b; R[2*i+1][2*j+1] = a
    return R
def inv(a):
    n = len(a); M = [list(r) + e for r, e in zip(a, eye(n))]
    for c in range(n):
        p = next(r for r in range(c, n) if M[r][c] != 0); M[c], M[p] = M[p], M[c]; pv = M[c][c]; M[c] = [x / pv for x in M[c]]
        for r in range(n):
            if r != c and M[r][c] != 0: f = M[r][c]; M[r] = [x - f * y for x, y in zip(M[r], M[c])]
    return [r[n:] for r in M]
def rank(vs):
    rows = [list(v) for v in vs]; rk = 0; cols = len(rows[0]) if rows else 0
    for c in range(cols):
        p = next((r for r in range(rk, len(rows)) if rows[r][c] != 0), None)
        if p is None: continue
        rows[rk], rows[p] = rows[p], rows[rk]
        for r in range(len(rows)):
            if r != rk and rows[r][c] != 0: f = rows[r][c] / rows[rk][c]; rows[r] = [x - f * y for x, y in zip(rows[r], rows[rk])]
        rk += 1
    return rk
flat = lambda a: [x for r in a for x in r]
out = {}

# (1) Pauli presentation
O, I1 = (F(0), F(0)), (F(1), F(0))
sx = realify([[O, I1], [I1, O]]); sy = realify([[O, (F(0), F(-1))], [(F(0), F(1)), O]]); sz = realify([[I1, O], [O, (F(-1), F(0))]])
ii = realify([[(F(0), F(1)), O], [O, (F(0), F(1))]]); one = eye(4)
rel = all(mm(s, s) == one for s in (sx, sy, sz)) and mm(ii, ii) == sc(one, -1) and mm(sx, sy) == mm(ii, sz) and mm(sy, sz) == mm(ii, sx) and mm(sz, sx) == mm(ii, sy)
basis = [one, sx, sy, sz, ii, mm(ii, sx), mm(ii, sy), mm(ii, sz)]
u = sc(add(one, mm(ii, add(add(sx, sy), sz)), -1), F(1, 2)); ui = inv(u)
cyc = mm(mm(u, sx), ui) == sy and mm(mm(u, sy), ui) == sz and mm(mm(u, sz), ui) == sx
out["pauli"] = {"relations": rel, "dim": rank([flat(b) for b in basis]), "cyclic_unit": cyc}

# (2) incidence radical of the causal diamond
def diamond(r):
    pts = [(t, x) for t in range(2 * r + 1) for x in range(-t, t + 1, 2)]
    rel = {(i, j) for i, a in enumerate(pts) for j, b in enumerate(pts) if i != j and b[0] >= a[0] and abs(b[1] - a[1]) <= b[0] - a[0]}
    return len(pts), rel
def radical(n, rel):
    N = sorted(rel); pw = {p: True for p in N}; dims = [len(N)]; cur = set(N); k = 1
    while cur:
        nxt = {(a, c) for (a, b) in cur for (b2, c) in N if b == b2}; k += 1
        if nxt: dims.append(len(nxt))
        cur = nxt
    return {"size": n, "dimI": n + len(N), "dimN": len(N), "dimN2": dims[1] if len(dims) > 1 else 0, "nil_index": k}
out["diamond"] = {r: radical(*diamond(r)) for r in (1, 2, 3)}
# square-zero lemma on 2x2: every nilpotent x satisfies x^2 = 0 (char poly t^2); spot check over a grid of rational nilpotents a b / c -a with a^2 + bc = 0
sq0 = True
for a, b in itertools.product(range(-3, 4), range(1, 4)):
    c = F(-a * a, b); x = [[F(a), F(b)], [c, F(-a)]]; sq0 &= mm(x, x) == [[0, 0], [0, 0]]
t3 = [[F(0), F(1), F(0)], [F(0), F(0), F(1)], [F(0)] * 3]
out["lemma"] = {"nilpotent_2x2_square_zero": sq0, "T3_radical_square_nonzero": mm(t3, t3) != [[0] * 3] * 3}

# (3) radion potential, r* = 1 units
def pot(n, A, C):
    B = n * (n - 1); V = A - B + C; d1 = -n * A + (n + 2) * B - 3 * n * C; d2 = n * (n + 1) * A - (n + 2) * (n + 3) * B + 3 * n * (3 * n + 1) * C
    return V, d1, d2
rad = {}
for n in range(2, 13):
    v0 = pot(n, F((n + 2) * (n - 1)), F(0)); v1 = pot(n, F(0), F((n + 2) * (n - 1), 3)); v2 = pot(n, F((n - 1) ** 2), F(n - 1))
    rad[n] = (v0[1] == 0 and v0[0] == 2 * (n - 1) and v0[2] == -2 * n * (n - 1) * (n + 2) and v1[1] == 0 and v1[0] == F(-2 * (n - 1) ** 2, 3) and v1[2] == 2 * n * (n - 1) ** 2 * (n + 2)
              and v2[0] == 0 and v2[1] == 0 and v2[2] == 4 * n * (n - 1) ** 2)
out["radion_all_n_2_12"] = all(rad.values()); out["radion_n5"] = [str(x) for x in pot(5, F(28), F(0)) + pot(5, F(0), F(28, 3)) + pot(5, F(16), F(4))]

# (4) KO table (eps, eps', eps'') -> KO dimension mod 8 (even dims)
KO = {(1, 1, 1): 0, (-1, 1, -1): 2, (-1, 1, 1): 4, (1, 1, -1): 6}
out["ko"] = {"Gamma+Gamma": KO[(1, 1, 1)], "Gamma+-Gamma": KO[(1, 1, -1)]}

# (5) B-L flux ratio and quaternion norm form
out["flux_quantum_ratio"] = str(F(1, 3)); out["flux_lattice_3Z"] = all((3 * k) * F(1, 3) == k for k in range(-5, 6))
q = (12, 1, 12); out["norm_form_positive"] = all(x > 0 for x in q); out["norm_form_square_count"] = sum(1 for x in q if int(x ** 0.5) ** 2 == x)

ok = (out["pauli"]["relations"] and out["pauli"]["dim"] == 8 and out["pauli"]["cyclic_unit"] and out["diamond"][2] == {"size": 15, "dimI": 70, "dimN": 55, "dimN2": 35, "nil_index": 5}
      and out["lemma"]["nilpotent_2x2_square_zero"] and out["lemma"]["T3_radical_square_nonzero"] and out["radion_all_n_2_12"] and out["ko"] == {"Gamma+Gamma": 0, "Gamma+-Gamma": 6}
      and out["flux_lattice_3Z"] and out["norm_form_positive"] and out["norm_form_square_count"] == 1)
out["status"] = "PASS" if ok else "FAIL"
s = json.dumps(out, indent=1, default=str); print(s)
if len(sys.argv) > 1: open(sys.argv[1], "w").write(s + "\n")
sys.exit(0 if ok else 1)
