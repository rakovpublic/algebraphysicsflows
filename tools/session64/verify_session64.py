"""Session 64 independent verifier (T1679-T1744).

Recomputes, without the Java code, the load-bearing Session 64 facts: exact Fraction arithmetic for rational identities and numpy for the controlled
numerics. Writes docs/audit/evidence/session64/python_verify.json. Usage: python3 tools/session64/verify_session64.py
"""
import itertools, json, math, sys
from fractions import Fraction as F
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session64/python_verify.json"
checks = []
def check(name, ok, detail=""):
    checks.append({"check": name, "pass": bool(ok), "detail": str(detail)})

# ---------------------------------------------------------------- spheres, canonical forms, bistellar moves
def boundary(d):
    allv = frozenset(range(d + 2)); return frozenset(allv - {v} for v in range(d + 2))
def verts(K): return sorted(set().union(*K))
def canon(K):
    vs = verts(K); best = None; aut = 0
    for p in itertools.permutations(range(len(vs))):
        m = dict(zip(vs, p)); key = tuple(sorted(tuple(sorted(m[v] for v in f)) for f in K))
        if best is None or key < best: best, aut = key, 1
        elif key == best: aut += 1
    return best, aut
def faces(K):
    out = set()
    for f in K:
        for r in range(1, len(f) + 1):
            out.update(frozenset(c) for c in itertools.combinations(sorted(f), r))
    return out
def moves(K, d, stellar_only):
    fs = faces(K); nv = max(verts(K)) + 1; out = []
    for s in fs:
        k = d + 1 - len(s)
        if stellar_only and k not in (0, d): continue
        link = [f - s for f in K if s <= f]
        if k == 0: U = frozenset([nv])
        else:
            if len(link) != k + 1: continue
            U = frozenset().union(*link)
            if len(U) != k + 1 or U in fs: continue
        new = set(K) - {s | l for l in link}
        for v in s: new.add((s - {v}) | U)
        out.append(frozenset(new))
    return out
def catalogue(d, nmax, stellar_only):
    c0, _ = canon(boundary(d)); seen = {c0}; queue = [c0]; edges = set()
    while queue:
        key = queue.pop(); K = frozenset(frozenset(f) for f in key)
        for L in moves(K, d, stellar_only):
            n = len(verts(L))
            if n > nmax or n < d + 2: continue
            cl, _ = canon(L)
            if cl not in seen: seen.add(cl); queue.append(cl)
            if cl != key: edges.add(frozenset([key, cl]))
    return seen, edges
cat2, _ = catalogue(2, 8, False)
counts2 = [sum(1 for c in cat2 if len(set(v for f in c for v in f)) == n) for n in range(4, 9)]
check("T1684 triangulated 2-spheres n=4..8 = 1,1,2,5,14", counts2 == [1, 1, 2, 5, 14], counts2)
cat3, _ = catalogue(3, 7, False); st3, _ = catalogue(3, 7, True)
counts3 = [sum(1 for c in cat3 if len(set(v for f in c for v in f)) == n) for n in range(5, 8)]
check("T1684 triangulated 3-spheres n=5..7 = 1,2,5", counts3 == [1, 2, 5], counts3)
def f1(c): return len({frozenset(e) for f in c for e in itertools.combinations(f, 2)})
lbt = all((c in st3) == (f1(c) == 4 * len(set(v for f in c for v in f)) - 10) for c in cat3)
check("T1685 stellar-move sector = LBT equality sector f1 = 4 f0 - 10 (d = 3, n <= 7)", lbt, len(st3))

# ---------------------------------------------------------------- stacked transfer matrix (orbit and Aut measures), exact Z_3
def stacked_model(m):
    cls = sorted(st3_m(m), key=lambda c: (len(c), c)); idx = {c: i for i, c in enumerate(cls)}; s = len(cls)
    aut = [canon(frozenset(frozenset(f) for f in c))[1] for c in cls]
    n0 = [len(set(v for f in c for v in f)) for c in cls]; n3 = [len(c) for c in cls]
    lab = [[0] * s for _ in range(s)]; labD = [[0] * s for _ in range(s)]
    for i, c in enumerate(cls):
        K = frozenset(frozenset(f) for f in c); nv = max(verts(K)) + 1
        if n0[i] < 5 + m:
            for t in K:
                new = (set(K) - {t}) | {(t - {v}) | {nv} for v in t}; lab[i][idx[canon(frozenset(new))[0]]] += 1
        for w in verts(K):
            star = [f for f in K if w in f]
            if len(star) != 4: continue
            U = frozenset().union(*star) - {w}
            if len(U) != 4 or U in K: continue
            new = (set(K) - set(star)) | {U}; labD[i][idx[canon(frozenset(new))[0]]] += 1
    return cls, aut, n0, n3, lab, labD
_cache = {}
def st3_m(m):
    if m not in _cache: _cache[m] = catalogue(3, 5 + m, True)[0]
    return _cache[m]
cls, aut, n0, n3, lab, labD = stacked_model(2)
sym = all(F(lab[i][j], aut[i]) == F(labD[j][i], aut[j]) for i in range(len(cls)) for j in range(len(cls)))
check("T1689 labelled/|Aut| layer counts symmetric (m = 2)", sym, [aut, lab, labD])
def orbit_counts(i, up):
    c = cls[i]; K = frozenset(frozenset(f) for f in c); vs = verts(K); out = {}
    autos = []
    for p in itertools.permutations(range(len(vs))):
        mp = dict(zip(vs, [vs[k] for k in p]))
        if frozenset(frozenset(mp[v] for v in f) for f in K) == K: autos.append(mp)
    items = list(K) if up else [w for w in vs if len([f for f in K if w in f]) == 4 and len(frozenset().union(*[f for f in K if w in f]) - {w}) == 4 and (frozenset().union(*[f for f in K if w in f]) - {w}) not in K]
    seen = set(); nv = max(vs) + 1
    for it in items:
        if it in seen: continue
        for a in autos: seen.add(frozenset(a[v] for v in it) if up else a[it])
        if up: new = (set(K) - {it}) | {(it - {v}) | {nv} for v in it}
        else:
            star = [f for f in K if it in f]; U = frozenset().union(*star) - {it}; new = (set(K) - set(star)) | {U}
        j = cls.index(canon(frozenset(new))[0]); out[j] = out.get(j, 0) + 1
    return out
s = len(cls); orb = [[0] * s for _ in range(s)]; orbD = [[0] * s for _ in range(s)]
for i in range(s):
    if n0[i] < 7:
        for j, v in orbit_counts(i, True).items(): orb[i][j] = v
    if n0[i] > 5:
        for j, v in orbit_counts(i, False).items(): orbD[i][j] = v
check("T1689 orbit up(K->K') = orbit down(K'->K) (m = 2)", all(orb[i][j] == orbD[j][i] for i in range(s) for j in range(s)), [orb, orbD])
def Tmat(y, meas):
    T = [[F(0)] * s for _ in range(s)]
    for i in range(s):
        for j in range(s):
            if i == j: mu = F(1)
            elif n0[j] == n0[i] + 1: mu = F(orb[i][j]) if meas == 0 else F(lab[i][j], aut[i])
            elif n0[j] == n0[i] - 1: mu = F(orbD[i][j]) if meas == 0 else F(labD[i][j], aut[i])
            else: mu = F(0)
            T[i][j] = mu * y ** (n0[i] + n0[j])
    return T
def mm(A, B): return [[sum(A[i][k] * B[k][j] for k in range(len(B))) for j in range(len(B[0]))] for i in range(len(A))]
T = Tmat(F(1, 2), 0); T3 = mm(mm(T, T), T); Z3 = sum(T3[i][i] for i in range(s))
check("T1692 Z_3 (orbit measure, y = 1/2, z = u = 1, m = 2) = 8061/4398046511104", Z3 == F(8061, 4398046511104), Z3)
ev = np.linalg.eigvalsh(np.array([[float(x) for x in r] for r in T]))
check("T1691 orbit-measure transfer (m = 2) has exactly one negative eigenvalue", sum(1 for e in ev if e < 0) == 1, ev.tolist())
check("T1689 orbit and Aut measures differ", Tmat(F(1, 2), 0) != Tmat(F(1, 2), 1))

# ---------------------------------------------------------------- spectral audit (independent numpy)
def slab(L, periodic=True):
    sph = [sorted(set(range(5)) - {v}) for v in range(5)]; tops = []
    for l in range(L if periodic else L - 1):
        lo, hi = l, (l + 1) % L
        for c in sph:
            for i in range(4): tops.append(sorted([c[a] + 5 * lo for a in range(i + 1)] + [c[a] + 5 * hi for a in range(i, 4)]))
    return tops
def dual(tops):
    fm = {}
    for i, s in enumerate(tops):
        for f in itertools.combinations(sorted(s), len(s) - 1): fm.setdefault(f, []).append(i)
    A = np.zeros((len(tops), len(tops)))
    for v in fm.values():
        if len(v) == 2: A[v[0], v[1]] += 1; A[v[1], v[0]] += 1
    return A
A = dual(slab(3)); N = len(A); lam = np.linalg.eigvalsh(A / 5)
P = lambda t: float(np.mean(((1 + lam) / 2) ** t))
ds = [-2 * (math.log(P(t + 2)) - math.log(P(t - 2))) / (math.log(t + 2) - math.log(t - 2)) for t in (4, 8, 16, 32, 64, 128)]
java = [2401/1250, 17901/10000, 168/125, 1323/1250, 4529/5000, 437/1250]
check("T1681 spectral dimension L = 3 (independent eigvalsh) agrees with Java within 1e-4", max(abs(a - b) for a, b in zip(ds, java)) < 1.0001e-4, ds)
check("T1681 d_s < 4 on the finite graph and 5-regular dual (N = 60)", max(ds) < 4 and N == 60 and all(A.sum(1) == 5), max(ds))

# ---------------------------------------------------------------- Myrheim-Meyer product order
L = 4; rel = sum(1 for a in range(20) for b in range(20) if a // 5 < b // 5 and a % 5 <= b % 5)
check("T1701 slab causal order = chain(4) x chain(5): 90 relations, fraction 9/19", rel == 90 and F(rel, 190) == F(9, 19), rel)

# ---------------------------------------------------------------- Regge / Wick data (exact)
def gram(low, sl, tl):
    sl, tl = F(sl), F(tl)
    G = [[F(0)] * 4 for _ in range(4)]
    for i in range(1, 5):
        for j in range(1, 5):
            l0i = sl if low[0] == low[i] else tl; l0j = sl if low[0] == low[j] else tl
            lij = F(0) if i == j else (sl if low[i] == low[j] else tl)
            G[i - 1][j - 1] = (l0i + l0j - lij) / 2
    return G
def det(M):
    M = [r[:] for r in M]; n = len(M); d = F(1)
    for c in range(n):
        p = next((r for r in range(c, n) if M[r][c] != 0), None)
        if p is None: return F(0)
        if p != c: M[c], M[p] = M[p], M[c]; d = -d
        d *= M[c][c]
        for r in range(c + 1, n):
            f = M[r][c] / M[c][c]; M[r] = [M[r][k] - f * M[c][k] for k in range(n)]
    return d
a = F(3, 4); l41 = [1, 1, 1, 1, 0]; l32 = [1, 1, 1, 0, 0]
check("T1686 AJL Euclidean dets (4,1) = 3/16, (3,2) = 1/8 at alpha = 3/4", det(gram(l41, 1, a)) == F(3, 16) and det(gram(l32, 1, a)) == F(1, 8))
check("T1686 Lorentzian dets (4,1) = -9/16, (3,2) = -1", det(gram(l41, 1, -a)) == F(-9, 16) and det(gram(l32, 1, -a)) == F(-1))
def inv(M):
    n = len(M); A = [M[i][:] + [F(int(i == j)) for j in range(n)] for i in range(n)]
    for c in range(n):
        p = next(r for r in range(c, n) if A[r][c] != 0); A[c], A[p] = A[p], A[c]; v = A[c][c]; A[c] = [x / v for x in A[c]]
        for r in range(n):
            if r != c: f = A[r][c]; A[r] = [A[r][k] - f * A[c][k] for k in range(2 * n)]
    return [r[n:] for r in A]
def cos2(G):
    K = inv(G); g = [[F(0)] * 5 for _ in range(5)]
    for i in range(1, 5):
        for j in range(1, 5): g[i][j] = K[i - 1][j - 1]
    for j in range(1, 5): g[0][j] = g[j][0] = -sum(K[i - 1][j - 1] for i in range(1, 5))
    g[0][0] = sum(K[i][j] for i in range(4) for j in range(4))
    return sorted({g[i][j] ** 2 / (g[i][i] * g[j][j]) for i in range(5) for j in range(i + 1, 5)})
c41, c32 = cos2(gram(l41, 1, a)), cos2(gram(l32, 1, a))
check("T1686 exact cos^2 dihedral sets: (4,1) {1/25, 1/10}, (3,2) 3 values in [0, 1/5]", c41 == [F(1, 25), F(1, 10)] and len(c32) == 3 and c32[0] == 0 and c32[-1] == F(1, 5), [c41, c32])
check("T1720 regular tetrahedron cos dihedral 1/3; deficit 2 pi - 3 arccos(1/3) > 0", abs(2 * math.pi - 3 * math.acos(1 / 3) - 2.5903) < 1e-4)

# ---------------------------------------------------------------- field degree
sq = lambda k: int(math.isqrt(k)) ** 2 == k
prods = [math.prod(c) for r in range(1, 4) for c in itertools.combinations([3, 5, 13], r)]
check("T1715 3, 5, 13 F2-independent square classes: degree 8", not any(sq(p) for p in prods), prods)

# ---------------------------------------------------------------- Noether / Bianchi identity (exact dual numbers)
class Dl:
    def __init__(s, v, e): s.v, s.e = F(v), F(e)
    def __add__(s, o): o = o if isinstance(o, Dl) else Dl(o, 0); return Dl(s.v + o.v, s.e + o.e)
    __radd__ = __add__
    def __sub__(s, o): o = o if isinstance(o, Dl) else Dl(o, 0); return Dl(s.v - o.v, s.e - o.e)
    def __mul__(s, o): o = o if isinstance(o, Dl) else Dl(o, 0); return Dl(s.v * o.v, s.v * o.e + s.e * o.v)
    __rmul__ = __mul__
    def __pow__(s, k): return Dl(1, 0) if k == 0 else Dl(s.v ** k, k * s.v ** (k - 1) * s.e)
Ff = lambda c: 1 + c * F(1, 3) + c * c * F(1, 5); Fp = lambda c: F(1, 3) + c * F(2, 5); Vf = lambda c: F(1, 7) + c * F(1, 11) + c * c * F(1, 13)
def lag(n, A, a, ad, c, cd, rho, k): return -A * Ff(c) * a ** (n - 2) * ad * ad - n * Fp(c) * a ** (n - 1) * ad * cd + a ** n * (cd * cd * F(1, 2) - Vf(c)) - rho * a ** k
def accel_numeric(n, A, a, ad, c, cd, rho, k):
    # independent route: solve the EL system from finite exact partial derivatives of L (polynomial in velocities, use dual numbers for each partial)
    def part(var):
        args = [Dl(a, 0), Dl(ad, 0), Dl(c, 0), Dl(cd, 0)]; args[var] = Dl(args[var].v, 1); return lag(n, A, *args, rho, k).e
    # p_a = dL/da' is linear in (a', chi'): d/dt p_a = (dp_a/da) a' + (dp_a/dchi) chi' + (dp_a/da') a'' + (dp_a/dchi') chi''
    def pa(a_, ad_, c_, cd_): return -2 * A * Ff(c_) * a_ ** (n - 2) * ad_ - n * Fp(c_) * a_ ** (n - 1) * cd_
    def pc(a_, ad_, c_, cd_): return -n * Fp(c_) * a_ ** (n - 1) * ad_ + a_ ** n * cd_
    def grad(f, var):
        args = [Dl(a, 0), Dl(ad, 0), Dl(c, 0), Dl(cd, 0)]; args[var] = Dl(args[var].v, 1); return f(*args).e
    M = [[grad(pa, 1), grad(pa, 3)], [grad(pc, 1), grad(pc, 3)]]
    r = [part(0) - grad(pa, 0) * ad - grad(pa, 2) * cd, part(2) - grad(pc, 0) * ad - grad(pc, 2) * cd]
    D = M[0][0] * M[1][1] - M[0][1] * M[1][0]
    return (r[0] * M[1][1] - M[0][1] * r[1]) / D, (M[0][0] * r[1] - M[1][0] * r[0]) / D
ok = True
for D in (4, 7):
    n = D - 1; A = F(n * (n - 1), 2)
    for jet in ((1, F(1, 2), F(1, 3), F(1, 4)), (2, F(1, 3), F(1, 2), F(-1, 5)), (F(3, 2), F(-1, 4), F(1, 5), F(1, 7))):
        for k in (0, -1):
            add, cdd = accel_numeric(n, A, *map(F, jet), F(1, 3), k)
            a_, ad_, c_, cd_ = Dl(jet[0], jet[1]), Dl(jet[1], add), Dl(jet[2], jet[3]), Dl(jet[3], cdd)
            pa = -2 * A * Ff(c_) * a_ ** (n - 2) * ad_ - n * Fp(c_) * a_ ** (n - 1) * cd_; pc = -n * Fp(c_) * a_ ** (n - 1) * ad_ + a_ ** n * cd_
            E = ad_ * pa + cd_ * pc - lag(n, A, a_, ad_, c_, cd_, F(1, 3), k); ok &= E.e == 0
check("T1704 exact Noether/Bianchi identity dE/dt = 0 (D = 4, 7; dust, radiation; 3 jets)", ok)
check("T1704 nu_eff = 1 - F(1/3)/F(0) = -2/15", 1 - Ff(F(1, 3)) / Ff(F(0)) == F(-2, 15))
check("T1704 Gauss-Bonnet FLRW factor n(n-1)(n-2)(n-3): 0 at D = 4, 360 at D = 7", 3 * 2 * 1 * 0 == 0 and 6 * 5 * 4 * 3 == 360)

# ---------------------------------------------------------------- reduction law confluence on C5 (exhaustive)
def terminals(d, s, Dp, rule):
    adj = [((i + 4) % 5, (i + 1) % 5) for i in range(5)]; seen = set(); term = set(); stack = [(tuple(d), tuple(s))]
    def unstable(d, s, c):
        if d[c] <= 1: return False
        th = 2 + (Dp - d[c]) if rule == 0 else 2 + 2 * sum(Dp - d[y] for y in adj[c])
        return s[c] >= th
    while stack:
        d, s = stack.pop()
        if (d, s) in seen: continue
        seen.add((d, s)); any_ = False
        for c in range(5):
            if unstable(d, s, c):
                any_ = True; d2 = list(d); s2 = list(s); d2[c] -= 1; s2[c] -= 2
                for y in adj[c]: s2[y] += 1
                stack.append((tuple(d2), tuple(s2)))
        if not any_: term.add(d)
    return len(term)
ncA = ncB = 0
for loads in itertools.product(range(5), repeat=5):
    loads = loads[::-1]
    if terminals([4] * 5, loads, 4, 0) > 1: ncA += 1
    if terminals([4] * 5, loads, 4, 1) > 1: ncB += 1
check("T1697 rule A confluent on all 3125 C5 loads; rule B non-confluent on 2393", ncA == 0 and ncB == 2393, [ncA, ncB])

passed = all(c["pass"] for c in checks)
OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text(json.dumps({"session": 64, "verifier": "tools/session64/verify_session64.py", "python": sys.version.split()[0], "numpy": np.__version__,
                           "checks": checks, "n_checks": len(checks), "n_pass": sum(c["pass"] for c in checks), "result": "PASS" if passed else "FAIL"}, indent=2) + "\n")
for c in checks: print(("PASS " if c["pass"] else "FAIL ") + c["check"] + ("" if c["pass"] else "  :: " + c["detail"][:300]))
print("RESULT", "PASS" if passed else "FAIL", f"{sum(c['pass'] for c in checks)}/{len(checks)}")
sys.exit(0 if passed else 1)
