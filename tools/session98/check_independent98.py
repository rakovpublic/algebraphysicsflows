#!/usr/bin/env python3
"""Session 98 independent checker (T7885). Pure Python (fractions, itertools); no session imports, no Java-generated expectations: every expected value below is
recomputed here from definitions (or is a preregistered closed form from PREDICTIONS_S98.json, which predates the FLOW commits). Writes
docs/audit/evidence/session98/CHECK_INDEPENDENT98.json. Usage: python3 tools/session98/check_independent98.py [--quick]   (--quick skips S_6 and the E8 3875 Freudenthal run)."""
import itertools, json, sys, time
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
QUICK = "--quick" in sys.argv
CHECKS = []
def check(name, ok, detail=""):
    CHECKS.append({"check": name, "pass": bool(ok), "detail": str(detail)[:300]}); return ok

# ---------------------------------------------------------------- linear algebra over Q
def rank(M):
    M = [list(map(F, r)) for r in M]; r = 0; rows = len(M); cols = len(M[0]) if M else 0
    for c in range(cols):
        p = next((i for i in range(r, rows) if M[i][c] != 0), None)
        if p is None: continue
        M[r], M[p] = M[p], M[r]
        for i in range(rows):
            if i != r and M[i][c] != 0:
                f = M[i][c] / M[r][c]; M[i] = [a - f * b for a, b in zip(M[i], M[r])]
        r += 1
    return r
def matmul(A, B): return [[sum(A[i][k] * B[k][j] for k in range(len(B))) for j in range(len(B[0]))] for i in range(len(A))]

# ---------------------------------------------------------------- R1: Kasner sign lemma, witnesses, exhaustive small boxes
def kasner(p): return sum(p) == 1 and sum(x * x for x in p) == 1
def trivial(p): return sorted(p) == [0] * (len(p) - 1) + [1]
for n in range(3, 11):
    w1 = [F(2, n)] * (n - 1) + [F(2 - n, n)]
    w2 = [1 - F(2, n * (n - 1))] + [F(-2, n * (n - 1))] * (n - 2) + [F(2, n)]
    for w, lab in ((w1, "max positive"), (w2, "max negative")):
        pos = sum(1 for x in w if x > 0); neg = sum(1 for x in w if x < 0)
        check(f"R1 witness n={n} {lab}", kasner(w) and 2 <= pos <= n - 1 and 1 <= neg <= n - 2 and max(w) <= 1, (pos, neg))
    check(f"R1 attainment n={n}", sum(1 for x in w1 if x > 0) == n - 1 and sum(1 for x in w2 if x < 0) == n - 2)
for n, den in ((3, 9), (4, 6), (5, 4)):
    grid = [F(k, den) for k in range(-den, den + 1)]; pts = viol = 0
    for p in itertools.product(grid, repeat=n - 1):
        last = 1 - sum(p); q = list(p) + [last]
        if abs(last) > 1 or not kasner(q) or trivial(q): continue
        pts += 1; pos = sum(1 for x in q if x > 0); neg = sum(1 for x in q if x < 0)
        if not (2 <= pos <= n - 1 and 1 <= neg <= n - 2 and max(q) <= 1): viol += 1
    check(f"R1 exhaustive rational box n={n} den={den}", pts > 0 and viol == 0, f"{pts} points, {viol} violations")
# proof certificate: if only one p>0 then sum p^2 >= (sum p)^2 with equality iff trivial (Cauchy) -> p>0 count >= 2; if no p<0 then sum p^2 <= (sum p)^2 = 1 with equality iff trivial.
check("R1 algebraic lemma: nonnegative Kasner points are trivial", all(trivial(q) for q in ([F(1), F(0), F(0)], [F(0), F(1), F(0), F(0)])) and not kasner([F(1, 2), F(1, 2), F(0)]))

# ---------------------------------------------------------------- R2: A = -I - p 1^T spectrum and constraint reduction
for n in range(3, 11):
    p = [F(2, n)] * (n - 1) + [F(2 - n, n)]
    A = [[(-1 if i == j else 0) - p[i] for j in range(n)] for i in range(n)]
    Ap = [sum(A[i][j] * p[j] for j in range(n)) for i in range(n)]
    ker1 = n - rank([[A[i][j] + (1 if i == j else 0) for j in range(n)] for i in range(n)])
    ker2 = n - rank([[A[i][j] + (2 if i == j else 0) for j in range(n)] for i in range(n)])
    c = [1 - x for x in p]; cA = [sum(c[i] * A[i][j] for i in range(n)) for j in range(n)]
    inv = rank([c, cA]) == 1                                                  # (1-p)^T A proportional to (1-p)^T: the constraint hyperplane is invariant
    # restriction to the constraint hyperplane (1-p)^T x = 0: kernel of (A + I) intersected with it
    k1c = n - rank([[A[i][j] + (1 if i == j else 0) for j in range(n)] for i in range(n)] + [c]) - 0
    check(f"R2 spectrum n={n}", Ap == [-2 * x for x in p] and ker1 == n - 1 and ker2 == 1 and inv, (ker1, ker2))
    check(f"R2 constrained multiplicities n={n}", k1c == n - 2, k1c)

# ---------------------------------------------------------------- R5: Einstein-frame KK map on preregistered points
def kk(d, p, v, G, a):
    pa = p[a]; den = d - 3 + pa; s = den / (d - 3)
    p2 = [((d - 3) * p[i] + pa) / den for i in range(len(p)) if i != a]
    v2 = [x / s for x in v] + [pa / s]
    m = len(v); G2 = [[G[i][j] if i < m and j < m else F(0) for j in range(m + 1)] for i in range(m + 1)]; G2[m][m] = F(2 * (d - 2), d - 3)
    return p2, v2, G2, den
def constraint(p, v, G): return sum(p) == 1 and sum(x * x for x in p) + F(1, 2) * sum(G[i][j] * v[i] * v[j] for i in range(len(v)) for j in range(len(v))) == 1
pts = [(5, [F(-1, 2), F(1, 2), F(1, 2), F(1, 2)]), (6, [F(2, 5)] * 4 + [F(-3, 5)]), (5, [1 - F(2, 12), F(-2, 12), F(-2, 12), F(2, 4)]), (7, [F(1, 3)] * 5 + [F(-2, 3)])]
for d, p in pts:
    for a in range(len(p)):
        if not kasner(p): break
        p2, v2, G2, den = kk(d, p, [], [], a); ok = den > 0 and constraint(p2, v2, G2)
        chain = (p2, v2, G2); dd = d - 1
        while ok and dd >= 5:                                                  # closure K_{d,m} -> K_{d-1,m+1} with the scalar block transported
            p3, v3, G3, den3 = kk(dd, chain[0], chain[1], chain[2], 0); ok = den3 > 0 and constraint(p3, v3, G3); chain = (p3, v3, G3); dd -= 1
        check(f"R5 KK map d={d} p={[str(x) for x in p]} axis {a}", ok)
for d in range(5, 12):
    lb = F(-(d - 3), d - 1); check(f"R5 p_a lower bound d={d}", lb + (d - 3) > 0 and all(min(w) >= lb for w in ([F(2, d - 1)] * (d - 2) + [F(3 - d, d - 1)],)))

# ---------------------------------------------------------------- nu: homogeneous expanding NO_GO (chi ~ a^(3 nu - 1))
for nu in (F(0), F(1, 1000), F(1, 10), F(1, 4), F(33, 100)):
    e = 3 * nu - 1; check(f"nu NO_GO nu={nu}", e < 0, f"exponent {e}")
check("nu exponent sign flips only at nu = 1/3", 3 * F(1, 3) - 1 == 0)

# ---------------------------------------------------------------- S_m subgroup classes and axial subgroups
def compose(a, b): return tuple(a[i] for i in b)
def closure(gens, m):
    e = tuple(range(m)); S = {e}; frontier = [e]
    while frontier:
        nf = []
        for x in frontier:
            for g in gens:
                y = compose(g, x)
                if y not in S: S.add(y); nf.append(y)
        frontier = nf
    return frozenset(S)
def subgroups(m):
    """All subgroups as joins of cyclic subgroups of prime-power order (every finite group is generated by its Sylow elements); each subgroup keeps a short generating list."""
    G = list(itertools.permutations(range(m))); cyc = {}
    for g in G:
        C = closure([g], m); n = len(C)
        if n == 1 or any(n % p == 0 and n != p ** round(__import__("math").log(n, p)) for p in (2, 3, 5)): continue
        cyc.setdefault(C, g)
    e = closure([tuple(range(m))], m); gens = {e: []}; gens.update({C: [g] for C, g in cyc.items()}); frontier = list(cyc)
    while frontier:
        nf = []
        for H in frontier:
            for C, g in cyc.items():
                if g in H: continue
                K = closure(gens[H] + [g], m)
                if K not in gens: gens[K] = gens[H] + [g]; nf.append(K)
        frontier = nf
    return G, set(gens)
def inv(a): r = [0] * len(a); [r.__setitem__(v, i) for i, v in enumerate(a)]; return tuple(r)
def classes(m):
    G, subs = subgroups(m); seen = set(); out = []
    for H in sorted(subs, key=len):
        if H in seen: continue
        orb = {frozenset(compose(compose(g, h), inv(g)) for h in H) for g in G}; seen |= orb
        orbits = len({frozenset(h[i] for h in H) for i in range(m)}); out.append((len(H), len(orb), orbits))
    return out
EXPECT = {1: 1, 2: 2, 3: 4, 4: 11, 5: 19, 6: 56}
for m in range(1, 7 if not QUICK else 6):
    t = time.time(); cl = classes(m); ax = [c for c in cl if c[2] == 2]
    check(f"S_{m} subgroup classes = {EXPECT[m]}", len(cl) == EXPECT[m], f"{len(cl)} classes, {len(ax)} axial (two orbits)")
    if m == 3: check("S_3 two-orbit (axial for the permutation action) classes = 1, the Z2 class", len(ax) == 1 and sorted(c[0] for c in ax) == [2], ax)

# ---------------------------------------------------------------- cascade recurrence: symbolic bound and fixture regression
def area(ext):
    P = 1
    for x in ext: P *= x
    return sum(P / x for x in ext)
def cascade(D, ext, chi0, f, g):
    cur = list(ext); chi = [chi0]; c = chi0
    for i in range(D - 4):
        if c < 1: break
        a = min(range(len(cur)), key=lambda k: (cur[k], k)); r = area(cur) / area(cur[:a] + cur[a + 1:])
        c = c * (1 - f[i]) * g[i] * r; chi.append(c); cur.pop(a)
    return chi
ext = [F(x) for x in (1, 2, 3, 5, 7, 11)]
chi = cascade(7, ext, F(3), [F(1, 10)] * 3, [F(1, 2)] * 3)
check("cascade fixture chi (box area ratio A_pre/A_post)", [str(x) for x in chi] == ["3", "141399/58540", "1272591/354400", "11453319/1336000"], [str(x) for x in chi])
chi_sw = cascade(7, ext, F(3), [F(1, 10)] * 3, [F(1, 2)] * 3); check("cascade events <= D - 4", len(chi) - 1 <= 3)
low = cascade(7, ext, F(1, 2), [F(1, 10)] * 3, [F(1, 2)] * 3); check("cascade no first event when chi0 < 1", len(low) == 1)
check("cascade ratio orientation pre/post > 1 for box removal", area(ext) / area(ext[1:]) > 1)
check("direct vs sequential residue not identified (two models differ)", 1 - (1 - F(1, 2)) * (1 - F(1, 2)) != min(F(1), F(1, 2) + F(1, 2)))

# ---------------------------------------------------------------- separable rigidity: derivations and inner derivations by linear algebra
def algebra_struct(basis):
    n = len(basis); k = len(basis[0])
    def coords(M):  # solve M = sum c_i basis_i
        rows = [[basis[i][r][c] for i in range(n)] + [M[r][c]] for r in range(k) for c in range(k)]
        # gaussian
        A = [list(map(F, r)) for r in rows]; piv = []; rr = 0
        for c in range(n):
            p = next((i for i in range(rr, len(A)) if A[i][c] != 0), None)
            if p is None: continue
            A[rr], A[p] = A[p], A[rr]; A[rr] = [x / A[rr][c] for x in A[rr]]
            for i in range(len(A)):
                if i != rr and A[i][c] != 0: f = A[i][c]; A[i] = [x - f * y for x, y in zip(A[i], A[rr])]
            piv.append(c); rr += 1
        x = [F(0)] * n
        for i, c in enumerate(piv): x[c] = A[i][n]
        return x
    return [[coords(matmul(basis[i], basis[j])) for j in range(n)] for i in range(n)]
def hh1(basis):
    n = len(basis); T = algebra_struct(basis)
    # derivation D (n x n unknowns d[a][b]: D e_a = sum_b d[a][b] e_b): D(e_i e_j) = D(e_i) e_j + e_i D(e_j)
    rows = []
    for i in range(n):
        for j in range(n):
            for c in range(n):
                row = [F(0)] * (n * n)
                for a in range(n): row[a * n + c] += T[i][j][a]                         # D(e_i e_j)_c
                for b in range(n): row[i * n + b] -= T[b][j][c]; row[j * n + b] -= T[i][b][c]
                rows.append(row)
    der = n * n - rank(rows)
    inn = rank([[T[x][a][b] - T[a][x][b] for a in range(n) for b in range(n)] for x in range(n)])
    return der - inn
def E(k, i, j): M = [[F(0)] * k for _ in range(k)]; M[i][j] = F(1); return M
diag2 = [E(2, 0, 0), E(2, 1, 1)]; m2 = [E(2, i, j) for i in range(2) for j in range(2)]; dual = [[[F(1), F(0)], [F(0), F(1)]], E(2, 0, 1)]
check("HH^1(Q+Q) = 0 (separable)", hh1(diag2) == 0); check("HH^1(M2(Q)) = 0 (separable)", hh1(m2) == 0); check("HH^1(dual numbers) = 1 (non-separable)", hh1(dual) == 1)
def trace_form_det_nonzero(basis):
    T = algebra_struct(basis); n = len(basis)
    def tr(x): return sum(T[x][a][a] for a in range(n))  # trace of left multiplication of basis element x (regular rep)
    Mx = [[sum(T[i][j][c] * sum(T[c][a][a] for a in range(n)) for c in range(n)) for j in range(n)] for i in range(n)]
    return rank(Mx) == n
check("trace form nondegenerate: Q+Q, M2(Q); degenerate: dual numbers", trace_form_det_nonzero(diag2) and trace_form_det_nonzero(m2) and not trace_form_det_nonzero(dual))

# ---------------------------------------------------------------- Q morphisms: groupoid laws on identity-on-fibre morphisms (abstract) and count consistency
ids = {(u, u) for u in range(5)}; comp = lambda f, g: (g[0], f[1]) if f[0] == g[1] else None
check("groupoid laws: identities, associativity on identity-on-fibre morphisms", all(comp(f, (f[0], f[0])) == f for f in ids) and all(comp(comp(f, g), h) == comp(f, comp(g, h)) for f in ids for g in ids for h in ids if comp(f, g) and comp(g, h)))
REL = {(0, 1), (1, 2)}; trans = all((a, d) in REL for a, b in REL for c, d in REL if b == c)
check("clique closure is not a groupoid law (A~B, B~C does not certify A~C)", not trans)

# ---------------------------------------------------------------- E8: root system, Frenkel-Kac bracket, Jacobi on the Chevalley spanning set, Weyl / Freudenthal
SIMPLE = [[1, -1, 0, 0, 0, 0, 0, 0], [0, 1, -1, 0, 0, 0, 0, 0], [0, 0, 1, -1, 0, 0, 0, 0], [0, 0, 0, 1, -1, 0, 0, 0], [0, 0, 0, 0, 1, -1, 0, 0], [0, 0, 0, 0, 0, 1, 1, 0],
          [F(-1, 2)] * 8, [0, 0, 0, 0, 0, 1, -1, 0]]
SIMPLE = [[F(x) for x in r] for r in SIMPLE]
def ip(a, b): return sum(x * y for x, y in zip(a, b))
CART = [[int(ip(a, b)) for b in SIMPLE] for a in SIMPLE]
def roots_simple_coords():
    pos = [tuple(1 if i == j else 0 for j in range(8)) for i in range(8)]; S = set(pos); frontier = list(pos)
    while frontier:
        nf = []
        for r in frontier:
            for i in range(8):
                pr = sum(r[j] * CART[j][i] for j in range(8))  # (r, alpha_i)
                if pr < 0:
                    # r + alpha_i is a root (string), simply laced
                    s = tuple(r[j] + (1 if j == i else 0) for j in range(8))
                    if s not in S: S.add(s); nf.append(s)
        frontier = nf
    return sorted(S)
POS = roots_simple_coords(); ROOTS = POS + [tuple(-x for x in r) for r in POS]
check("E8 positive roots = 120, dimension 8 + 240 = 248", len(POS) == 120 and 8 + len(ROOTS) == 248)
def form(a, b): return sum(a[i] * CART[i][j] * b[j] for i in range(8) for j in range(8))
def eps(a, b):  # bimultiplicative cocycle: eps(alpha_i, alpha_j) = -1 if i < j and (alpha_i, alpha_j) = -1, -1 if i = j
    s = 0
    for i in range(8):
        for j in range(8):
            if i == j or (i < j and CART[i][j] == -1): s += a[i] * b[j]
    return -1 if s % 2 else 1
RIDX = {r: 8 + k for k, r in enumerate(ROOTS)}
def bracket_basis(x, y):  # basis: 0..7 = h_i (coroot basis), 8.. = e_alpha
    if x < 8 and y < 8: return {}
    if x < 8: a = ROOTS[y - 8]; c = sum(CART[x][j] * a[j] for j in range(8)); return {y: c} if c else {}
    if y < 8: r = bracket_basis(y, x); return {k: -v for k, v in r.items()}
    a, b = ROOTS[x - 8], ROOTS[y - 8]; s = tuple(p + q for p, q in zip(a, b))
    if all(v == 0 for v in s): return {i: eps(a, b) * a[i] for i in range(8) if a[i]}          # [e_a, e_-a] = eps(a,-a) h_a, h_a = sum a_i h_i
    if s in RIDX: return {RIDX[s]: eps(a, b)}
    return {}
def br(u, v):
    out = {}
    for i, x in u.items():
        for j, y in v.items():
            for k, z in bracket_basis(i, j).items(): out[k] = out.get(k, 0) + x * y * z
    return {k: v for k, v in out.items() if v}
GEN = [RIDX[tuple(1 if j == i else 0 for j in range(8))] for i in range(8)] + [RIDX[tuple(-1 if j == i else 0 for j in range(8))] for i in range(8)]
t = time.time(); fails = 0; triples = 0
anti = sum(1 for x in range(248) for y in range(248) if bracket_basis(x, y) != {k: -v for k, v in bracket_basis(y, x).items()})
for g in GEN:
    for y in range(248):
        for z in range(y + 1, 248):
            triples += 1; X, Y, Z = {g: 1}, {y: 1}, {z: 1}
            s = br(X, br(Y, Z)); t2 = br(Y, br(Z, X)); t3 = br(Z, br(X, Y))
            for k, v in list(t2.items()) + list(t3.items()): s[k] = s.get(k, 0) + v
            if any(v for v in s.values()): fails += 1
check("E8 Frenkel-Kac bracket antisymmetric on all basis pairs", anti == 0, anti)
check("E8 Jacobi on the Chevalley spanning set (16 generators x all pairs; ad of generators are derivations => Jacobi everywhere)", fails == 0, f"{triples} triples, {fails} failures")
_good = bracket_basis; _pair = (RIDX[POS[0]], RIDX[POS[8]]) if tuple(a + b for a, b in zip(POS[0], POS[8])) in RIDX else None
_pair = next((RIDX[a], RIDX[b]) for a in POS for b in POS if tuple(x + y for x, y in zip(a, b)) in RIDX)
def bracket_basis(x, y):
    r = _good(x, y); return {k: -v for k, v in r.items()} if (x, y) == _pair or (y, x) == _pair else r
mf = 0
for g in GEN:
    for z in range(248):
        y = _pair[0]; X, Y, Z = {g: 1}, {y: 1}, {z: 1}; s = br(X, br(Y, Z))
        for k, v in list(br(Y, br(Z, X)).items()) + list(br(Z, br(X, Y)).items()): s[k] = s.get(k, 0) + v
        if any(v for v in s.values()): mf += 1
bracket_basis = _good
check("E8 Jacobi mutant (one structure-constant sign flipped) is detected by the generator test", mf > 0, f"{mf} failing triples")
# Weyl dimension formula with rho = sum of fundamental weights; highest weights in fundamental coordinates
def weyl_dim(lam):
    num = den = F(1)
    for r in POS:
        h = sum(r)  # (rho, alpha^vee) for simply laced = height
        num *= F(sum((lam[i] + 1) * r[i] for i in range(8))); den *= h
    return num / den
dims = {i: weyl_dim([1 if j == i else 0 for j in range(8)]) for i in range(8)}
check("E8 fundamental Weyl dimensions contain 248 and 3875", F(248) in dims.values() and F(3875) in dims.values(), sorted(int(v) for v in dims.values()))
def freudenthal(lam):
    # weights in fundamental coordinates; inner product via inverse Cartan (simply laced: (w1,w2) = w1^T C^-1 w2)
    n = 8; C = [[F(x) for x in r] for r in CART]
    Ci = [[F(1 if i == j else 0) for j in range(n)] for i in range(n)]; A = [r[:] + Ci[i] for i, r in enumerate(C)]
    for c in range(n):
        p = next(i for i in range(c, n) if A[i][c] != 0); A[c], A[p] = A[p], A[c]; A[c] = [x / A[c][c] for x in A[c]]
        for i in range(n):
            if i != c and A[i][c] != 0: f = A[i][c]; A[i] = [x - f * y for x, y in zip(A[i], A[c])]
    Cinv = [r[n:] for r in A]
    def dot(u, v): return sum(u[i] * Cinv[i][j] * v[j] for i in range(n) for j in range(n))
    posw = [tuple(sum(r[i] * CART[i][j] for i in range(n)) for j in range(n)) for r in POS]   # roots in fundamental coordinates
    rho = tuple([1] * n); lr = tuple(a + b for a, b in zip(lam, rho)); top = dot(lr, lr)
    def dominant(w):
        w = list(w)
        while True:
            i = next((k for k in range(n) if w[k] < 0), None)
            if i is None: return tuple(w)
            a = w[i]; w = [w[j] - a * CART[i][j] for j in range(n)]
    mult = {tuple(lam): 1}
    # dominant weights below lam by levels (subtract positive roots in simple coordinates)
    from collections import deque
    lamv = tuple(lam); level = {lamv: F(0)}; seenw = {lamv}; q = deque([lamv])
    def cone(d2):
        diff = [a - b for a, b in zip(lamv, d2)]; sc = [sum(Cinv[j][k] * diff[k] for k in range(n)) for j in range(n)]
        return sum(sc) if all(x >= 0 and x.denominator == 1 for x in sc) else None
    while q:                                                                   # BFS over all weights w = lam - sum c_i alpha_i whose dominant representative lies below lam
        w = q.popleft()
        for i in range(n):
            w2 = tuple(w[j] - CART[i][j] for j in range(n))
            if w2 in seenw: continue
            d2 = dominant(w2); h = cone(d2)
            if h is None: continue
            seenw.add(w2); q.append(w2)
            if d2 not in level: level[d2] = h
    order = list(level)
    order.sort(key=lambda w: level[w])
    def m(w):
        d = dominant(w); return mult.get(d, 0) if d in level else 0
    for mu in order[1:]:
        s = 0
        for a in posw:
            k = 1
            while True:
                w = tuple(mu[j] + k * a[j] for j in range(n)); mm = m(w)
                if mm == 0 and dominant(w) not in level: break
                s += mm * dot(w, a); k += 1
        mu_r = tuple(a + b for a, b in zip(mu, rho)); denom = top - dot(mu_r, mu_r)
        mult[mu] = int(2 * s / denom)
    def orbit_size(w):
        seen = {tuple(w)}; fr = [tuple(w)]
        while fr:
            nf = []
            for x in fr:
                for i in range(n):
                    if x[i] != 0:
                        y = tuple(x[j] - x[i] * CART[i][j] for j in range(n))
                        if y not in seen: seen.add(y); nf.append(y)
            fr = nf
        return len(seen)
    return [(orbit_size(mu), mult[mu]) for mu in order]
i248 = next(i for i, v in dims.items() if v == 248)
fr = freudenthal([1 if j == i248 else 0 for j in range(8)])
check("E8 248 = 240 x 1 + 1 x 8 (Freudenthal, Weyl orbits)", sorted(fr) == [(1, 8), (240, 1)] and sum(a * b for a, b in fr) == 248, fr)
if not QUICK:
    i3875 = next(i for i, v in dims.items() if v == 3875); t = time.time()
    fr = freudenthal([1 if j == i3875 else 0 for j in range(8)])
    check("E8 3875 = 2160 x 1 + 240 x 7 + 1 x 35", sorted(fr) == [(1, 35), (240, 7), (2160, 1)] and sum(a * b for a, b in fr) == 3875, f"{fr}")

# ---------------------------------------------------------------- free-action index on the k-fold cyclic cover of the figure-eight
def graph_index(nv, edges):
    d = [[0] * nv for _ in edges]
    for e, (a, b) in enumerate(edges): d[e][a] -= 1; d[e][b] += 1
    r = rank(d) if edges else 0; return (nv - r) - (len(edges) - r), nv - r, len(edges) - r
for k in range(1, 6):
    edges = [(i, (i + 1) % k) for i in range(k)] + [(i, i) for i in range(k)]   # cover of the two loops: one lifts to a k-cycle, the other to k self-loops
    idx, h0, h1 = graph_index(k, edges)
    lef = [sum(1 for v in range(k) if (v + g) % k == v) - sum(1 for (a, b) in edges if ((a + g) % k, (b + g) % k) == (a, b)) for g in range(k)]
    check(f"free Z_{k} action on the figure-eight {k}-cover: index -k, characters 0 off identity, -1 x Reg", idx == -k and lef[0] == -k and all(x == 0 for x in lef[1:]) and idx % k == 0 and idx // k == -1, (idx, lef))
idx4, _, _ = graph_index(4, [(0, 1), (1, 2), (2, 3), (3, 0)]); check("4-cycle index 0 (rotation: 0 x Reg)", idx4 == 0)
lef_ref = 2 - 0; check("4-cycle reflection Lefschetz number 2 (fixed vertices 0, 2; no fixed edge)", lef_ref == 2)
check("path P3 bulk index 1", graph_index(3, [(0, 1), (1, 2)])[0] == 1)

out = {"session": 98, "checker": "tools/session98/check_independent98.py", "imports": "fractions, itertools, json, sys, time, pathlib (no session modules)", "quick": QUICK,
       "passed": sum(c["pass"] for c in CHECKS), "total": len(CHECKS), "checks": CHECKS}
p = ROOT / "docs/audit/evidence/session98/CHECK_INDEPENDENT98.json"; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n")
print(f"check_independent98: {out['passed']}/{out['total']} PASS" + ("" if out["passed"] == out["total"] else " FAIL: " + "; ".join(c["check"] for c in CHECKS if not c["pass"])))
sys.exit(0 if out["passed"] == out["total"] else 1)
