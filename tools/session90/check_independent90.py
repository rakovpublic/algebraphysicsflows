#!/usr/bin/env python3
"""Session 90 independent checker (T6400, T6500, T6505, plus B/C/E/F cross-checks). Recomputes the Session 90 numbers with code paths that share nothing with the Java
operations (Python fractions / sympy, own geometry, own union-find and F_2 elimination, abstract C^10 model) and compares them with the Java rows in
docs/audit/evidence/session90/TASK6361_PLUS_OPS_ROWS.json. Writes docs/audit/evidence/session90/TASK6361_PLUS_CHECK_INDEPENDENT.json; exit 1 on any mismatch."""
import json, sys
from fractions import Fraction as F
from itertools import product, combinations, permutations
from pathlib import Path
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session90"
OPS = json.loads((EV / "TASK6361_PLUS_OPS_ROWS.json").read_text())["ops"]


def rows(op, tag):
    return [[c for c in r[1:]] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def ints(r, n):
    return [int(F(x)) for x in r[:n]]


CHECKS = []


def check(name, got, want):
    CHECKS.append({"check": name, "independent": got, "java": want, "pass": got == want})


# ------------------------------------------------------------------ B: geometry from scratch
def simp3():
    P = [p for p in product(range(3), repeat=3) if sum(p) > 0]
    out = []
    for u, v, w in combinations(P, 3):
        if sp.Matrix([u, v, w]).det() != 0:
            out.append(((0, 0, 0), u, v, w))
    return out


def cov_uniform_simplex(S):  # E[x x^T] for the uniform simplex = (sum p p^T + s s^T) / ((n)(n+1)), n = d+1 vertices
    n = len(S); s = [sum(p[x] for p in S) for x in range(3)]
    return [[F(s[x] * s[y] + sum(p[x] * p[y] for p in S), n * (n + 1)) - F(s[x], n) * F(s[y], n) for y in range(3)] for x in range(3)]


def hull(pts):
    pts = sorted(set(pts))
    if len(pts) < 3:
        return pts
    cr = lambda o, a, b: (a[0] - o[0]) * (b[1] - o[1]) - (a[1] - o[1]) * (b[0] - o[0])
    lo, up = [], []
    for p in pts:
        while len(lo) >= 2 and cr(lo[-2], lo[-1], p) <= 0: lo.pop()
        lo.append(p)
    for p in reversed(pts):
        while len(up) >= 2 and cr(up[-2], up[-1], p) <= 0: up.pop()
        up.append(p)
    return lo[:-1] + up[:-1]


def polygon_law(pts):  # Green's theorem moments (different formula from the Java triangle fan)
    h = hull(pts)
    if len(h) < 3:
        return None
    A = Sx = Sy = Sxx = Syy = Sxy = F(0)
    for i in range(len(h)):
        (x0, y0), (x1, y1) = h[i], h[(i + 1) % len(h)]
        c = x0 * y1 - x1 * y0
        A += c; Sx += (x0 + x1) * c; Sy += (y0 + y1) * c
        Sxx += (x0 * x0 + x0 * x1 + x1 * x1) * c; Syy += (y0 * y0 + y0 * y1 + y1 * y1) * c; Sxy += (x0 * y1 + 2 * x0 * y0 + 2 * x1 * y1 + x1 * y0) * c
    A /= 2; mx = Sx / (6 * A); my = Sy / (6 * A)
    return (mx, my), [[Sxx / (12 * A) - mx * mx, Sxy / (24 * A) - mx * my], [Sxy / (24 * A) - mx * my, Syy / (12 * A) - my * my]], A


def drop(M, a):
    i = [k for k in range(3) if k != a]; return [[M[r][c] for c in i] for r in i]


def argmin(v):
    m = min(v); return frozenset(i for i, x in enumerate(v) if x == m)


def proj(S, a):
    return [tuple(F(p[x]) for x in range(3) if x != a) for p in S]


def section(S, a, c):
    pts = []
    for p in S:
        if p[a] == c: pts.append(p)
    for p, q in combinations(S, 2):
        if (p[a] - c) * (q[a] - c) < 0:
            t = F(c - p[a], 1) / (q[a] - p[a]); pts.append(tuple(p[x] + t * (q[x] - p[x]) for x in range(3)))
    return [tuple(F(p[x]) for x in range(3) if x != a) for p in pts]


def code2(C):
    f = argmin([C[0][0], C[1][1]]); return 3 if len(f) == 2 else (1 if 0 in f else 2)


def mix(m0, C0, m1, C1, l):
    k = 1 - l; m = [k * m0[i] + l * m1[i] for i in range(2)]
    return [[k * (C0[i][j] + m0[i] * m0[j]) + l * (C1[i][j] + m1[i] * m1[j]) - m[i] * m[j] for j in range(2)] for i in range(2)]


S3 = simp3()
st = []
for idx, S in enumerate(S3):
    M = cov_uniform_simplex(S); fr = argmin([M[i][i] for i in range(3)])
    if len(fr) != 1: continue
    a = next(iter(fr)); mu = [F(sum(p[x] for p in S), 4) for x in range(3)]
    L1 = polygon_law(proj(S, a)); L2 = polygon_law(section(S, a, mu[a]))
    m0 = [mu[x] for x in range(3) if x != a]; C0 = drop(M, a)
    st.append((C0, L1[1], L2[1], mix(m0, C0, list(L1[0]), L1[1], F(1, 2)), L1[2], L2[2]))
c01 = sum(1 for s in st if s[0] != s[1]); c02 = sum(1 for s in st if s[0] != s[2]); c12 = sum(1 for s in st if s[1] != s[2])
check("B cov differ (6383)", [len(st), len(st), c01, c02, c12], ints(rows("update-candidates-90", 6383)[0], 5))
pairs = [(0, 1), (0, 2), (1, 2), (0, 3), (1, 3)]
check("B next-fold disagreements (6384)", [sum(1 for s in st if code2(s[i]) != code2(s[j])) for i, j in pairs], ints(rows("update-candidates-90", 6384)[0], 5))
check("B next-fold ties (16384)", [sum(1 for s in st if code2(s[i]) == 3) for i in range(3)], ints(rows("update-candidates-90", 16384)[0], 3))
check("B support shrink U2 (6386 col 5)", sum(1 for s in st if s[5] < s[4]), ints(rows("update-candidates-90", 6386)[0], 5)[4])

# COV: groups of simplices with equal covariance; U1 differs within a group
groups = {}
for i, S in enumerate(S3): groups.setdefault(str(cov_uniform_simplex(S)), []).append(i)
shared = [g for g in groups.values() if len(g) > 1]; wit = 0
for g in shared:
    for a in range(3):
        cs = set()
        for i in g:
            L = polygon_law(proj(S3[i], a))
            if L: cs.add(str(L[1]))
        if len(cs) > 1: wit += 1
check("B COV witnesses (6391)", [len(groups), len(shared), wit], ints(rows("update-candidates-90", 6391)[0], 3))


# fold-order commutativity on the final 1-d law
def seg(lo, hi):
    return ((lo + hi) / 2, (hi - lo) ** 2 / 12)


def final(S, a, b, u):
    c = 3 - a - b; M = cov_uniform_simplex(S); mu = [F(sum(p[x] for p in S), 4) for x in range(3)]
    lo, hi = min(p[c] for p in S), max(p[c] for p in S)
    if u == 0: return (mu[c], M[c][c])
    if u == 1: return seg(F(lo), F(hi))
    rem = [x for x in range(3) if x != a]; kb = rem.index(b); kc = 1 - kb
    if u == 2:
        P = section(S, a, mu[a]); L = polygon_law(P); cb = L[0][kb]; h = hull(P); vals = []
        for i in range(len(h)):
            p, q = h[i], h[(i + 1) % len(h)]
            if p[kb] == cb: vals.append(p[kc])
            if (p[kb] - cb) * (q[kb] - cb) < 0: t = (cb - p[kb]) / (q[kb] - p[kb]); vals.append(p[kc] + t * (q[kc] - p[kc]))
        return seg(min(vals), max(vals))
    L = polygon_law(proj(S, a)); w = [F(1, 4), F(1, 4), F(1, 2)]; comp = [(mu[c], M[c][c]), (L[0][kc], L[1][kc][kc]), seg(F(lo), F(hi))]
    m = sum(w[i] * comp[i][0] for i in range(3)); s2 = sum(w[i] * (comp[i][1] + comp[i][0] ** 2) for i in range(3)); return (m, s2 - m * m)


comm = []
for u in range(4):
    bad = sum(1 for S in S3 for a in range(3) for b in range(a + 1, 3) if final(S, a, b, u) != final(S, b, a, u))
    comm.append([u, 3 * len(S3), bad])
check("B fold-order commutativity (6385)", comm, [ints(r, 3) for r in rows("update-axioms-90", 6385)])


# LCG generic sample and frozen witness
def lcg(N=4000):
    x = 90; out = []
    for _ in range(N):
        S = []
        for _ in range(4):
            p = []
            for _ in range(3):
                x = (1103515245 * x + 12345) % (1 << 31); p.append((x >> 16) % 31)
            S.append(tuple(p))
        out.append(S)
    return out


n = d = s = 0; w = -1
for i, S in enumerate(lcg()):
    if sp.Matrix([[S[k][x] - S[0][x] for x in range(3)] for k in (1, 2, 3)]).det() == 0: continue
    M = cov_uniform_simplex(S); fr = argmin([M[k][k] for k in range(3)])
    if len(fr) != 1: continue
    a = next(iter(fr)); L = polygon_law(proj(S, a))
    if L is None: continue
    n += 1; f0, f1 = code2(drop(M, a)), code2(L[1])
    if f0 != f1:
        d += 1
        if f0 != 3 and f1 != 3:
            s += 1; w = i if w < 0 else w
check("B generic strict disagreement (6402 cols 3-6)", [n, d, s, w], ints(rows("update-theorem-90", 6402)[0], 6)[2:])

# ------------------------------------------------------------------ C: spectral flag with sympy
def cayley(p, q, r):
    K = sp.Matrix([[0, p, q], [-p, 0, r], [-q, -r, 0]]); I = sp.eye(3); return (I - K).inv() * (I + K)


t = sp.symbols("t"); ok1 = ok2 = n1 = n2 = 0
for k in [(1, 2, 3), (2, -1, 1), (1, 1, -2), (3, 1, 2), (1, -3, 2)]:
    O = cayley(*k)
    for D in [(1, 2, 3), (1, 4, 9), (2, 3, 7)]:
        M = O * sp.diag(*D) * O.T
        for i in range(3):
            v = O[:, i]; P = sp.eye(3) - v * v.T / (v.T * v)[0]; n1 += 1
            if sp.expand((P * M * P).charpoly(t).as_expr() - t * sp.prod([t - D[j] for j in range(3) if j != i])) == 0 and P * M == M * P: ok1 += 1
            for j in range(3):
                if j == i: continue
                u = O[:, j]; P2 = P - u * u.T / (u.T * u)[0]; n2 += 1
                if sp.expand((P2 * M * P2).charpoly(t).as_expr() - t ** 2 * (t - D[3 - i - j])) == 0 and P * P2 == P2: ok2 += 1
sf = ints(rows("spectral-flag-90", 6408)[0], 3); sf2 = ints(rows("spectral-flag-90", 6410)[0], 3)
check("C spectral flag (6408/6410)", [n1, ok1, n2, ok2], [sf[0], min(sf[1], sf[2]), sf2[0], min(sf2[1], sf2[2])])

# ------------------------------------------------------------------ E: abstract C^10 model of a native edge (independent of the S84 spinor machinery)
I = sp.I
sig = lambda v: sp.Matrix([sp.conjugate(v[(a + 5) % 10]) for a in range(10)])
herm = lambda a, b: sum(sp.conjugate(a[i]) * b[i] for i in range(10))
q = lambda u, v: sum(u[a] * v[a + 5] + u[a + 5] * v[a] for a in range(5))
e = lambda k: sp.Matrix([1 if i == k else 0 for i in range(10)])
Qx = [e(3), e(4)]; Qy = [sig(x) for x in Qx]                                    # L_x = span(e0..e4), N = span(e0, e1, e2), L_y = N + sigma Q_x
iso = all(sp.simplify(q(a, b)) == 0 for a in [e(0), e(1), e(2)] + Qy for b in [e(0), e(1), e(2)] + Qy)
A_zero = all(sp.simplify(herm(a, b)) == 0 for a in Qy for b in Qx)
# su(2) on Q_x (orthonormal basis), induced action on Q_y = conj; Hom_su(2) = {M : M A = conj(A) M}
gens = [sp.Matrix([[I, 0], [0, -I]]), sp.Matrix([[0, 1], [-1, 0]]), sp.Matrix([[0, I], [I, 0]])]
m = sp.symbols("m0:4"); Mm = sp.Matrix(2, 2, m); eqs = []
for A in gens: eqs += list(Mm * A - A.conjugate() * Mm)
sol = sp.linsolve(eqs, m); hom_dim = len(list(sol)[0].free_symbols)
Teps = sp.Matrix([[0, -1], [1, 0]])                                              # T = sigma o j, j q1 = q2, j q2 = -q1 (orthonormal), matrix in (q, sigma q) bases
inHom = all(sp.simplify(x) == 0 for A in gens for x in (Teps * A - A.conjugate() * Teps))
c = sp.Rational(3, 5) + sp.Rational(4, 5) * I
centre = sp.simplify(c.conjugate() * Teps * (1 / c) - c.conjugate() ** 2 * Teps) == sp.zeros(2)
inv_sign = (Teps.conjugate() * Teps) == -sp.eye(2)                                # T_yx = sigma j_y with j_y = sigma j sigma: matrix conj(T) in the swapped bases
ei = rows("edge-intertwiner-90", 6470)[0]
check("E abstract native edge: isotropic L_y, A = 0, dim Hom_su(2) = 1, T in Hom, centre charge 2, T_yx T_xy = -1",
      [iso, A_zero, hom_dim, inHom, centre, inv_sign], [True, int(F(rows("polar-transport-90", 6451)[0][3])) == 258, int(F(ei[2])) // 258, int(F(ei[3])) == 258, int(F(rows("edge-intertwiner-90", 6469)[0][0])) == 258, int(F(rows("edge-intertwiner-90", 6461)[0][0])) == 258])

# ------------------------------------------------------------------ D: topology from the exported edge list (own union-find, own F_2 elimination)
edges = [tuple(int(F(x)) for x in r[:3]) for r in rows("orientation-90", 6442)]
verts = sorted({(c, x) for c, x, y in edges} | {(c, y) for c, x, y in edges}); vi = {v: i for i, v in enumerate(verts)}
rowsF2 = []
for c, x, y in edges:
    rowsF2.append((1 << vi[(c, x)]) | (1 << vi[(c, y)]))


def rank_f2(vecs):
    basis = {}; r = 0
    for v in vecs:
        while v:
            h = v.bit_length() - 1
            if h in basis: v ^= basis[h]
            else: basis[h] = v; r += 1; break
    return r


rk = rank_f2(rowsF2); V, E = len(verts), len(edges); b0 = V - rk; b1 = E - rk
check("D edge graph over F_2 (16442)", [V, E, b0, b1], ints(rows("orientation-90", 16442)[0], 4))
# line graph per complex: vertices = edges, adjacency = shared endpoint
lg_e = 0; lg_c = 0; per = {}
for k, (c, x, y) in enumerate(edges): per.setdefault(c, []).append((x, y))
for c, E_ in per.items():
    n = len(E_); par = list(range(n))
    def f(i):
        while par[i] != i: par[i] = par[par[i]]; i = par[i]
        return i
    for i in range(n):
        for j in range(i + 1, n):
            if set(E_[i]) & set(E_[j]): lg_e += 1; par[f(i)] = f(j)
    lg_c += len({f(i) for i in range(n)})
check("D line graph (S89 cover: edges, components, cycle rank)", [lg_e, lg_c, lg_e - len(edges) + lg_c], ints(rows("orientation-90", 26442)[0], 3))

# ------------------------------------------------------------------ F: action groupoids
def groupoid(d, k, ordered):
    objs = set()
    for p in permutations(range(d), k): objs.add(p if ordered else tuple(sorted(p)))
    G = list(permutations(range(d))); act = lambda g, h: tuple(g[x] for x in h) if ordered else tuple(sorted(g[x] for x in h))
    seen = set(); orbits = 0; card = F(0); stab0 = None
    for h in sorted(objs):
        if h in seen: continue
        orbits += 1; orb = {act(g, h) for g in G}; seen |= orb; stab = sum(1 for g in G if act(g, h) == h); card += F(1, stab); stab0 = stab0 or stab
    return [d, k, 1 if ordered else 0, len(objs), orbits, stab0, card]


mine = [groupoid(d, k, o) for d in range(3, 7) for k in range(1, 4) if k < d for o in (True, False)]
java = [[int(F(r[0])), int(F(r[1])), int(F(r[2])), int(F(r[3])), int(F(r[4])), int(F(r[5])), F(r[6])] for r in rows("family-carrier-90", 6480)]
check("F action groupoids (6480)", [str(x) for x in mine], [str(x) for x in java])

# ------------------------------------------------------------------ G: ablation (named columns, S89 evidence JSON) and Betti (Poincare polynomial of OG(5,10))
abl = json.loads((ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_ABLATION.json").read_text())["rows"]
COL = {"tag": 0, "run": 1, "atom": 2, "output": 3, "verdict": 4}
ab = [r for r in abl if r[COL["tag"]] == "6276"]
cnt = [sum(1 for r in ab if r[COL["verdict"]] == str(k)) for k in range(4)]
check("G ablation verdicts from S89 evidence JSON (6499)", [len(ab)] + cnt, ints(rows("ablation-recount-90", 6499)[0], 5))
x = sp.symbols("x"); poinc = sp.Poly(sp.expand((1 + x) * (1 + x ** 2) * (1 + x ** 3) * (1 + x ** 4)), x).all_coeffs()[::-1]
check("G Betti numbers = coefficients of (1+x)(1+x^2)(1+x^3)(1+x^4) (OG(5,10))", [int(c) for c in poinc], [int(F(r[1])) for r in rows("topology-90", 6504)])

out = {"session": 90, "checks": CHECKS, "all_pass": all(c["pass"] for c in CHECKS), "n_checks": len(CHECKS)}
(EV / "TASK6361_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
for c in CHECKS: print(("PASS " if c["pass"] else "FAIL ") + c["check"] + ("" if c["pass"] else f"  independent={c['independent']} java={c['java']}"))
print(f"{sum(c['pass'] for c in CHECKS)}/{len(CHECKS)} independent checks pass")
sys.exit(0 if out["all_pass"] else 1)
