"""Session 65 independent verifier (T1745-T1820).

Recomputes, without the Java code, the load-bearing Session 65 facts with the pure-Python library s65lib.py (exact Fractions; numpy / mpmath only for the
controlled numerics) and compares them with the values the Java operations return (recorded in the targeted Maven test). Writes
docs/audit/evidence/session65/python_verify.json. Usage: python3 tools/session65/verify_session65.py
"""
import itertools, json, math, sys, time
from fractions import Fraction as F
from collections import Counter
from pathlib import Path
import numpy as np
import mpmath as mp
import sympy

sys.path.insert(0, str(Path(__file__).resolve().parent))
import s65lib as L

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session65/python_verify.json"
checks = []
def check(name, ok, detail=""):
    checks.append({"check": name, "pass": bool(ok), "detail": str(detail)})
    print(("PASS " if ok else "FAIL ") + name + (" :: " + str(detail) if detail else ""), flush=True)
t0 = time.time()

# ------------------------------------------------------------------ T1771-T1774 exact local layers
tau = {'p0': (0, 0, 0), 'p1': (1, 0, 0), 'p2': (0, 1, 0), 'p3': (0, 0, 1), 'w': (F(1, 4), F(1, 4), F(1, 4))}
T = ['p0', 'p1', 'p2', 'p3']; sides = [set(T) - {x} for x in T]; sub = [(set(T) - {x}) | {'w'} for x in T]
B = {'a': (1, 0, 0), 'b': (0, 1, 0), 'c': (-1, -1, 0), 'd': (0, 0, 1), 'e': (0, 0, -1)}
T0 = [{'a', 'b', 'c', 'd'}, {'a', 'b', 'c', 'e'}]; T1 = [{'a', 'b', 'd', 'e'}, {'b', 'c', 'd', 'e'}, {'a', 'c', 'd', 'e'}]
bs = [{'a', 'b', 'd'}, {'b', 'c', 'd'}, {'a', 'c', 'd'}, {'a', 'b', 'e'}, {'b', 'c', 'e'}, {'a', 'c', 'e'}]
LY = {'tau_stay': L.enumerate_layers(tau, None, [T], [T], sides), 'tau_up': L.enumerate_layers(tau, None, [T], sub, sides),
      'tau_down': L.enumerate_layers(tau, None, sub, [T], sides), 'B_stay': L.enumerate_layers(B, None, T0, T0, bs),
      'B_flip': L.enumerate_layers(B, None, T0, T1, bs), 'B_unflip': L.enumerate_layers(B, None, T1, T0, bs)}
TE = [(a, b) for a, b in itertools.combinations(T, 2)]
BE = [('a', 'b'), ('b', 'c'), ('a', 'c'), ('a', 'd'), ('b', 'd'), ('c', 'd'), ('a', 'e'), ('b', 'e'), ('c', 'e')]
def pat(Lr, SE):
    E = set()
    for S in Lr:
        for p, q in itertools.combinations(S, 2):
            if p[1] != q[1]: E.add((p, q) if p[1] == 0 else (q, p))
    return tuple(1 if ((x, 0), (y, 1)) in E else 0 for x, y in SE)
def n32(Lr): return sum(1 for S in Lr if sum(1 for p in S if p[1] == 0) in (2, 3))
reg = {0: ('tau_stay', T, 'tau_stay'), 1: ('tau_up', T, 'tau_down'), 2: ('B_stay', 'abcde', 'B_stay'), 3: ('B_flip', 'abcde', 'B_unflip'), 4: ('B_unflip', 'abcde', 'B_flip')}
expect = {0: (24, 24, 0, {2: 24}), 1: (96, 24, 0, {2: 24, 4: 24, 6: 24, 8: 24}), 2: (208, 100, 0, {4: 96, 6: 112}), 3: (250, 84, 18, {4: 86, 6: 164}), 4: (250, 84, 18, {4: 86, 6: 164})}
TAB = {}
for r, (key, vs, rkey) in reg.items():
    SE = TE if r < 2 else BE; C = Counter(pat(x, SE) for x in LY[key]); h = Counter(n32(x) for x in LY[key])
    Cr = Counter(pat(x, SE) for x in LY[rkey]); trc = all(Cr.get(tuple(1 - x for x in p), 0) == n for p, n in C.items()) and sum(Cr.values()) == sum(C.values())
    tops = set()
    for o in itertools.permutations(vs):
        rk = {v: i for i, v in enumerate(o)}; tops.add(tuple(1 if rk[x] < rk[y] else 0 for x, y in SE))
    z = sum(1 for p in tops if C.get(p, 0) == 0)
    e = expect[r]
    check(f"T1772 region {r}: #layers, #patterns, #orders without layer, N32 histogram", (len(LY[key]), len(C), z, dict(h)) == e and trc, (len(LY[key]), len(C), z, dict(h), trc))
    TAB[key] = {}
    for x in LY[key]: TAB[key].setdefault(pat(x, SE), []).append(x)
conecount = Counter(len(v) for v in TAB['tau_up'].values())
check("T1773 cone: four layers for every side pattern (S64 omitted 1+u^2+u^4+u^6)", conecount == Counter({4: 24}), dict(conecount))

# ------------------------------------------------------------------ T1763-T1770 measures
def mats(D, a, y, z, u):
    s = D['s']; n0, n3, aut, lab, labD, orb, orbD = [D[k] for k in ('n0', 'n3', 'aut', 'lab', 'labD', 'orb', 'orbD')]
    def fug(i, j):
        n = min(n3[i], n3[j]); return y ** (n0[i] + n0[j]) * z ** (2 * n + (0 if i == j else 3)) * u ** (2 * n)
    cp = 1 + u ** 2 + u ** 4 + u ** 6; out = {}
    for name in ('M0', 'M1', 'G1', 'G4'):
        M = [[F(0)] * s for _ in range(s)]
        for i in range(s):
            for j in range(s):
                if i == j: mu = 1 if name in ('M0', 'M1') else a[i]
                elif n0[j] == n0[i] + 1: mu = {'M0': orb[i][j], 'M1': F(lab[i][j], aut[i]), 'G1': lab[i][j] * a[i], 'G4': lab[i][j] * a[i] * cp}[name]
                elif n0[j] == n0[i] - 1: mu = {'M0': orbD[i][j], 'M1': F(labD[i][j], aut[i]), 'G1': F(lab[j][i] * a[j] * aut[i], aut[j]), 'G4': F(lab[j][i] * a[j] * aut[i], aut[j]) * cp}[name]
                else: mu = 0
                M[i][j] = mu * fug(i, j) if mu else F(0)
        out[name] = M
    return out
def tr3(M):
    s = len(M); return sum(M[i][j] * M[j][k] * M[k][i] for i in range(s) for j in range(s) for k in range(s))
Z3 = {1: ('125/68719476736', '3125/3298534883328', '4282875/134217728', '58957875/134217728'),
      2: ('8061/4398046511104', '3127/3298534883328', '1055838375/8589934592', '15490038375/8589934592'),
      3: ('516087/281474976710656', '1067443/1125899906842624', '229731859125/549755813888', '3289262846625/549755813888')}
ABS = {1: (True, True), 2: (False, False), 3: (False, False)}
for m in (1, 2, 3):
    D = L.stackedTM(m); a = [L.count_orient(K) for K in D['reps']]
    check(f"T1764 m={m}: a(K) = 120*5^(n-5) by enumeration", a == [120 * 5 ** (n - 5) for n in D['n0']], a)
    Ms = mats(D, a, F(1, 2), F(1), F(1)); got = tuple(str(tr3(Ms[k])) for k in ('M0', 'M1', 'G1', 'G4'))
    check(f"T1765 m={m}: tr W^3 of M0, M1, G1, G4 equal the Java values and are pairwise distinct", got == Z3[m] and len(set(got)) == 4, got)
    s = D['s']; n0, n3, aut, lab, labD, orb, orbD = [D[k] for k in ('n0', 'n3', 'aut', 'lab', 'labD', 'orb', 'orbD')]
    G = Ms['G1']; Fm = np.array([[float(G[i][j] * aut[j]) for j in range(s)] for i in range(s)]); ev = np.linalg.eigvalsh((Fm + Fm.T) / 2)
    check(f"T1767 m={m}: groupoid transfer has a negative eigenvalue (no H = -ln T)", (ev < -1e-12 * ev.max()).any(), np.round(ev, 6).tolist())
    E = []; rG = []; rM0 = []
    for i in range(s): E.append([2 * n0[i], 2 * n3[i], 2 * n3[i], 1]); rG.append(F(a[i])); rM0.append(F(1))
    for i in range(s):
        for j in range(s):
            if lab[i][j]:
                nm = min(n3[i], n3[j]); E.append([2 * (n0[i] + n0[j]), 2 * (2 * nm + 3), 4 * nm, 2])
                M1 = F(lab[i][j], aut[i]) * F(labD[j][i], aut[j]); G1 = (lab[i][j] * a[i]) * F(lab[i][j] * a[i] * aut[j], aut[i]); M0 = orb[i][j] * orbD[j][i]
                rG.append(G1 / M1); rM0.append(M0 / M1)
    ln = sympy.Matrix(E).T.nullspace()
    def ok(r):
        for w in ln:
            w = w * sympy.ilcm(*[x.q for x in w]); p = F(1)
            for c, x in enumerate(w): p *= r[c] ** int(x)
            if p != 1: return False
        return True
    check(f"T1769 m={m}: absorbability (G1~M1, M0~M1) by the left-null cycle criterion", (ok(rG), ok(rM0)) == ABS[m], (len(E), len(ln), ok(rG), ok(rM0)))

# ------------------------------------------------------------------ T1752-T1758 action identifiability
rows = []; sigs = []
for TT in (3, 4, 5):
    for sl, ly in L.configurations(TT, 1, 400 if TT == 3 else 120):
        c, sg = L.invariants(L.build(sl, ly, TT), TT); rows.append(c); sigs.append(sg)
keys = ['N0', 'N1s', 'N1t', 'N2s', 'N2t', 'N3s', 'N3t', 'N41', 'N32', 'T']
check("T1753 ten global counts have rank 3 on the m=1 layered ensemble (192 configurations)", len(rows) == 192 and L.rank([[r[k] for k in keys] for r in rows]) == 3, len(rows))
tk = sorted(set(k for s in sigs for k in s if k[0] == 't')); Ht = [[s.get(k, 0) for k in tk] for s in sigs]
seen = {}; wit = None
for i, r in enumerate(rows):
    k = (r['N0'], r['N41'], r['N32'], r['T'])
    if k in seen and Ht[seen[k]] != Ht[i]: wit = (seen[k], i); break
    seen.setdefault(k, i)
check("T1755 witness: equal counts, different timelike hinge histograms (local action non-unique)", wit == (1, 2), wit)

# ------------------------------------------------------------------ T1759-T1762 Regge closed form
mp.mp.dps = 40
def angles(low, alpha):
    G = [[0] * 4 for _ in range(4)]
    for i in range(1, 5):
        for j in range(1, 5):
            l0i = 1 if low[0] == low[i] else alpha; l0j = 1 if low[0] == low[j] else alpha; lij = 0 if i == j else (1 if low[i] == low[j] else alpha)
            G[i - 1][j - 1] = F(l0i + l0j - lij) / 2
    K = mp.matrix([[mp.mpf(x.numerator) / x.denominator for x in r] for r in G]) ** -1
    Gm = [[mp.mpf(0)] * 5 for _ in range(5)]
    for a_ in range(1, 5):
        for b in range(1, 5): Gm[a_][b] = K[a_ - 1, b - 1]
    for b in range(1, 5):
        s = sum(K[a_ - 1, b - 1] for a_ in range(1, 5)); Gm[0][b] = -s; Gm[b][0] = -s
    Gm[0][0] = sum(K[a_, b] for a_ in range(4) for b in range(4)); nl = sum(low); out = {}
    for i in range(5):
        for j in range(i + 1, 5):
            trl = [low[k] for k in range(5) if k not in (i, j)]; big = nl if nl >= 3 else 5 - nl; tl = sum(trl) if nl >= 3 else 3 - sum(trl)
            out.setdefault((big, tl), mp.acos(-Gm[i][j] / mp.sqrt(Gm[i][i] * Gm[j][j])))
    return out
A41 = angles((True, True, True, True, False), F(3, 4)); A32 = angles((True, True, True, False, False), F(3, 4))
as_ = mp.sqrt(3) / 4; at = mp.sqrt(mp.mpf(1) / 2) / 2
k0 = 4 * mp.pi * at; k41 = 2 * mp.pi * (as_ + at) - (4 * as_ * A41[(4, 3)] + 6 * at * A41[(4, 2)]); k32 = 4 * mp.pi * at - (as_ * A32[(3, 3)] + 6 * at * A32[(3, 2)] + 3 * at * A32[(3, 1)])
cf = [k0 + 6 * k41, k32, -20 * k41]; s64 = [9213 / 2500, -212 / 625, 12629 / 5000]
check("T1760 closed-form Regge coefficients reproduce the Session 64 fit (c_N0, c_N32, c_T) to 1e-4", all(abs(float(x) - y) < 6e-5 for x, y in zip(cf, s64)), [mp.nstr(x, 12) for x in cf])

# ------------------------------------------------------------------ T1775-T1782 non-stacked ensemble (T = 4, m = 1)
def names(sig, link):
    x, y, z = L.bits(sig); p, q = L.bits(link); return {'a': x, 'b': y, 'c': z, 'd': p, 'e': q}
def label_pattern(nm): return tuple(1 if nm[x] < nm[y] else 0 for x, y in BE)
def pick(Ls): return min(Ls, key=lambda x: (n32(x), sorted(sorted(S) for S in x)))
def flip_options(K):
    out = []
    for s, U, Kn in L.flips23(K):
        nm = names(s, U); Ls = TAB['B_flip'].get(label_pattern(nm), [])
        if Ls: out.append((3, s, U, Kn, nm, pick(Ls)))
    for s, U, Kn in L.flips32(K):
        nm = names(U, s); Ls = TAB['B_unflip'].get(label_pattern(nm), [])
        if Ls: out.append((4, s, U, Kn, nm, pick(Ls)))
    return out
def xconfigs(TT, m, cap):
    out = []; slices = [L.bnd(3)]; layers = []
    def grow():
        if len(out) >= cap: return
        t = len(layers); K = slices[t]; opts = [(0, 0, 0, K, None, None)]
        if L.nverts(K) < 5 + m:
            w = L.vmask(K).bit_length()
            for x in K: opts.append((1, x, w, L.stellar(K, x, w), None, None))
        for (w, U) in L.removable(K): opts.append((2, U, w, L.remove(K, w, U), None, None))
        opts += flip_options(K)
        for o in opts:
            nx = o[3]
            if t == TT - 1 and nx != slices[0]: continue
            if L.nverts(nx) - 5 > TT - 1 - t: continue
            layers.append(o)
            if t < TT - 1: slices.append(nx)
            if t == TT - 1: out.append((list(slices), list(layers)))
            else: grow()
            layers.pop()
            if t < TT - 1: slices.pop()
            if len(out) >= cap: return
    grow(); return out
def xbuild(slices, layers, TT):
    tops = []
    for t in range(TT):
        typ, tau_, w, _, nm, Lr = layers[t]; u = (t + 1) % TT; base = slices[u] if typ == 2 else slices[t]; region = set()
        if typ in (3, 4):
            for S in Lr:
                lv0 = [p for p in S if p[1] == 0]
                if len(lv0) == 4: region.add(frozenset(nm[p[0]] for p in lv0))
            for S in Lr: tops.append(tuple(sorted(L.gid(nm[p[0]], t if p[1] == 0 else u) for p in S)))
        for fct in base:
            cv = L.bits(fct)
            if typ in (3, 4) and frozenset(cv) in region: continue
            for i in range(4):
                if typ == 1 and fct == tau_ and i == 0:
                    for j in range(4): tops.append(tuple(sorted([L.gid(cv[0], t), L.gid(w, u)] + [L.gid(cv[a], u) for a in range(4) if a != j])))
                    continue
                if typ == 2 and fct == tau_ and i == 3:
                    for j in range(4): tops.append(tuple(sorted([L.gid(w, t), L.gid(cv[3], u)] + [L.gid(cv[a], t) for a in range(4) if a != j])))
                    continue
                tops.append(tuple(sorted([L.gid(cv[a], t) for a in range(i + 1)] + [L.gid(cv[a], u) for a in range(i, 4)])))
    return tops
def gf2rank(rws):
    rk = 0; piv = {}
    for r in rws:
        while r:
            h = r.bit_length() - 1
            if h in piv: r ^= piv[h]
            else: piv[h] = r; rk += 1; break
    return rk
def betti(tops):
    fs = [set() for _ in range(5)]
    for s in tops:
        for k in range(1, 6):
            for c in itertools.combinations(s, k): fs[k - 1].add(c)
    idx = [{f: i for i, f in enumerate(sorted(Fs))} for Fs in fs]; rk = [0] * 6
    for k in range(1, 5):
        rw = []
        for f in fs[k]:
            r = 0
            for i in range(len(f)): r |= 1 << idx[k - 1][f[:i] + f[i + 1:]]
            rw.append(r)
        rk[k] = gf2rank(rw)
    return [len(fs[k]) - rk[k] - rk[k + 1] for k in range(5)]
cs = xconfigs(4, 1, 400); nfl = sum(1 for sl, ly in cs if any(l[0] in (3, 4) for l in ly)); cl = bt = 0
for sl, ly in cs:
    tops = xbuild(sl, ly, 4); fm = Counter()
    for s in tops:
        for i in range(5): fm[s[:i] + s[i + 1:]] += 1
    cl += all(v == 2 for v in fm.values()); bt += betti(tops) == [1, 1, 0, 1, 1]
check("T1778 non-stacked T=4, m=1: 76 configurations, 20 with flip layers, all closed with Betti (1,1,0,1,1)", (len(cs), nfl, cl, bt) == (76, 20, 76, 76), (len(cs), nfl, cl, bt))
allc = []
for TT in (3, 4, 5):
    for sl, ly in xconfigs(TT, 1, 400):
        tops = xbuild(sl, ly, TT); N0 = len(set(v for s in tops for v in s)); lw = [sum(L.lowness(s, TT)) for s in tops]; N41 = sum(1 for x in lw if x in (1, 4))
        allc.append((N0, N41, len(tops) - N41, TT))
viol = sum(1 for c in allc if c[1] != 6 * c[0] - 20 * c[3])
check("T1779 union T=3..5: rank(N0,N41,N32,T) = 4 and 120 of 368 configurations violate N41 = 6N0 - 20T", (L.rank([list(c) for c in allc]), viol, len(allc)) == (4, 120, 368), (L.rank([list(c) for c in allc]), viol, len(allc)))

# ------------------------------------------------------------------ T1791-T1796 refinement
def stellar_edges(G):
    n = len(G); P = [[F(0)] * n] + [[F(1) if i == k else F(0) for i in range(n)] for k in range(n)]; c = [F(1, n + 1)] * n
    return [sum((c[i] - P[k][i]) * G[i][j] * (c[j] - P[k][j]) for i in range(n) for j in range(n)) for k in range(n + 1)]
h = F(1, 2); e3 = stellar_edges([[1, h, h], [h, 1, h], [h, h, 1]])
al = F(3, 4); low = [True, True, True, True, False]
G4 = [[F((1 if low[0] == low[i] else al) + (1 if low[0] == low[j] else al) - (0 if i == j else (1 if low[i] == low[j] else al))) / 2 for j in range(1, 5)] for i in range(1, 5)]
e4 = stellar_edges(G4)
check("T1792 stellar refinement: 3D new squared edge 3/8; 4D AJL (4,1) new squared edges 39/100, 6/25 (outside {1, alpha})", e3[0] == F(3, 8) and e4[0] == F(39, 100) and e4[4] == F(6, 25), (e3[0], e4[0], e4[4]))
tris = [(1, 2, 3), (0, 2, 3), (0, 1, 3), (0, 1, 2)]; fem = []; gr = []
for k in range(4):
    nv = max(max(t) for t in tris) + 1; Lp = np.zeros((nv, nv)); E = set()
    for t in tris:
        for a_, b in itertools.combinations(t, 2): E.add((min(a_, b), max(a_, b)))
    for a_, b in E: Lp[a_, b] -= 1; Lp[b, a_] -= 1; Lp[a_, a_] += 1; Lp[b, b] += 1
    d = np.diag(Lp); Dm = np.diag(1 / np.sqrt(d)); ev = np.sort(np.linalg.eigvalsh(Dm @ Lp @ Dm)); gl = np.sort(np.linalg.eigvalsh(Lp))
    fem.append(4 ** (k + 1) * ev[1]); gr.append(gl[1] * 4 ** k)
    mid = {}; out = []; nvv = [nv]
    def mp_(a_, b):
        kk = (min(a_, b), max(a_, b))
        if kk not in mid: mid[kk] = nvv[0]; nvv[0] += 1
        return mid[kk]
    for a_, b, c in tris:
        ab, bc, ca = mp_(a_, b), mp_(b, c), mp_(c, a_); out += [(a_, ab, ca), (ab, b, bc), (ca, bc, c), (ab, bc, ca)]
    tris = out
check("T1794 FEM eigenvalues 5.3333, 10.6667, 12.4968, 12.9912 converge; graph Laplacian x 4^k has a different limit", np.allclose(fem, [5.3333, 10.6667, 12.4968, 12.9912], atol=1e-4) and abs(gr[3] / fem[3] - 1.4511) < 1e-3, (np.round(fem, 4).tolist(), np.round(gr, 4).tolist()))

# ------------------------------------------------------------------ T1801-T1804 radion criterion (symbolic)
b, A, Bc = sympy.symbols('b A B', positive=True); okr = True
for p1, p2, s1, s2 in [(-2, -4, -1, 1), (-2, -4, 1, -1), (2, -4, 1, 1), (-1, -3, -1, 1), (3, 1, 1, -1)]:
    V = s1 * A * b ** p1 + s2 * Bc * b ** p2; sol = sympy.solve(sympy.diff(V, b), b)
    stat = s1 * p1 * s2 * p2 < 0; mn = stat and s1 * p1 * (p1 - p2) > 0
    if stat != bool(sol): okr = False; continue
    if stat:
        v2 = sympy.simplify(sympy.diff(V, b, 2).subs(b, sol[0]).subs({A: 1, Bc: 1})); okr &= (v2 > 0) == mn
check("T1802 two-term radion criterion: stationary iff s1 p1 s2 p2 < 0, minimum iff s1 p1 (p1 - p2) > 0 (sympy)", okr)

summary = {"session": 65, "tasks": "T1745-T1820", "checks": checks, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1),
           "note": "Independent pure-Python recomputation (s65lib.py, ported from the Session 65 scratch prototypes); does not call the Java code."}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1))
print(f"{summary['passed']}/{summary['total']} checks passed in {summary['seconds']} s")
sys.exit(0 if summary['passed'] == summary['total'] else 1)
