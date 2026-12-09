"""Session25 independent exact controls for T749-T757 (pure Python Fractions; no Java code shared).
See docs/audit/TASK749_PLUS_MATHEMATICAL_RESULTS.md.  Complex matrices are pairs (re, im) of Fraction matrices.
T756 uses an explicit parametrisation of the unitary centre (a different route from the Java centre computation)."""
import itertools, os, sys
from fractions import Fraction as F
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from session24_core import rank, nullspace, cd_mult, unit, Lmat, derivations_O

# ---------------- real matrices ----------------
def zeros(n, m=None): m = n if m is None else m; return [[F(0)] * m for _ in range(n)]
def ident(n): A = zeros(n); [A[i].__setitem__(i, F(1)) for i in range(n)]; return A
def mm(A, B):
    n, k, m = len(A), len(B), len(B[0]); out = zeros(n, m)
    for i in range(n):
        Ai = A[i]; oi = out[i]
        for t in range(k):
            a = Ai[t]
            if a:
                Bt = B[t]
                for j in range(m):
                    if Bt[j]: oi[j] += a * Bt[j]
    return out
def add(A, B, s=1): return [[a + s * b for a, b in zip(r, q)] for r, q in zip(A, B)]
def sc(A, s): return [[s * a for a in r] for r in A]
def tr(A): return [list(r) for r in zip(*A)]
def flat(A): return [x for r in A for x in r]
def kron(A, B):
    n, m = len(A), len(B); K = zeros(n * m)
    for i in range(n):
        for j in range(n):
            if A[i][j]:
                for p in range(m):
                    for q in range(m): K[i * m + p][j * m + q] = A[i][j] * B[p][q]
    return K
def det(A):
    A = [list(r) for r in A]; n = len(A); d = F(1)
    for c in range(n):
        p = next((i for i in range(c, n) if A[i][c] != 0), None)
        if p is None: return F(0)
        if p != c: A[p], A[c] = A[c], A[p]; d = -d
        d *= A[c][c]
        for i in range(c + 1, n):
            f = A[i][c] / A[c][c]
            if f: A[i] = [x - f * y for x, y in zip(A[i], A[c])]
    return d
def inertia(S):
    """Sylvester inertia by symmetric Gaussian elimination with 2x2 repair."""
    A = [list(r) for r in S]; n = len(A); pos = neg = 0; alive = list(range(n))
    while alive:
        p = next((i for i in alive if A[i][i] != 0), None)
        if p is None:
            pr = next(((i, j) for i in alive for j in alive if i != j and A[i][j] != 0), None)
            if pr is None: break
            i, j = pr
            for k in range(n): A[i][k] += A[j][k]
            for k in range(n): A[k][i] += A[k][j]
            continue
        if A[p][p] > 0: pos += 1
        else: neg += 1
        alive.remove(p)
        for i in alive:
            f = A[i][p] / A[p][p]
            if f:
                A[i] = [x - f * y for x, y in zip(A[i], A[p])]
        for i in alive: A[p][i] = A[i][p] = F(0)
    return pos, neg
def kernel_dim(images):
    """dim of {c : sum c_t images[t] = 0}"""
    cols = len(images); rows = [list(r) for r in zip(*images)]
    return len(nullspace(rows, cols))
def kernel(images):
    cols = len(images); rows = [list(r) for r in zip(*images)]
    return nullspace(rows, cols)
def span_rank(mats): return rank([flat(M) for M in mats])

# ---------------- T749: CDT vertex data ----------------
def gram(kind, v, t2):
    sl = [0, 0, 0, 0, 1] if kind == 41 else [0, 0, 0, 1, 1]
    o = [w for w in range(5) if w != v]
    L = lambda a, b: F(0) if a == b else (F(1) if sl[a] == sl[b] else t2)
    return [[(L(v, o[a]) + L(v, o[b]) - L(o[a], o[b])) / 2 for b in range(4)] for a in range(4)], sl, o
def clifford(G):
    """exterior algebra in a DIFFERENT basis order than Java: index = sorted tuple of edges; left c_a = e_a^ + i_a, right r_a = (e_a^ - i_a) Gdeg"""
    subsets = [s for k in range(5) for s in itertools.combinations(range(4), k)]
    pos = {s: i for i, s in enumerate(subsets)}
    def wedge(a):
        M = zeros(16)
        for s in subsets:
            if a in s: continue
            t = tuple(sorted(s + (a,))); sign = (-1) ** sum(1 for x in s if x < a)
            M[pos[t]][pos[s]] = F(sign)
        return M
    E = [wedge(a) for a in range(4)]
    Gd = zeros(16)
    for s in subsets: Gd[pos[s]][pos[s]] = F((-1) ** len(s))
    c, r = [], []
    for a in range(4):
        io = zeros(16)
        for b in range(4):
            if G[a][b]: io = add(io, sc(tr(E[b]), G[a][b]))
        c.append(add(E[a], io)); r.append(mm(add(E[a], io, -1), Gd))
    return subsets, c, r
def exterior(M, subsets):
    out = zeros(16)
    for i, I in enumerate(subsets):
        for j, J in enumerate(subsets):
            if len(I) != len(J): continue
            out[i][j] = F(1) if not I else det([[M[p][q] for q in J] for p in I])
    return out
def t749(kind, v, t2):
    G, sl, o = gram(kind, v, t2)
    diffs = []
    for p, q in itertools.combinations(range(5), 2):
        if sl[p] == sl[q]:
            x = [F(0)] * 4
            for a in range(4):
                if o[a] == p: x[a] += 1
                if o[a] == q: x[a] -= 1
            diffs.append(x)
    ns = nullspace(mm(diffs, G), 4); assert len(ns) == 1
    n = ns[0]; tau = sum(n[a] * (sl[o[a]] - sl[v]) for a in range(4))
    if tau < 0: n = [-x for x in n]
    Gn = [sum(G[a][b] * n[b] for b in range(4)) for a in range(4)]
    q = -sum(n[a] * Gn[a] for a in range(4))
    subsets, c, r = clifford(G)
    B = exterior(G, subsets)
    R = [[(F(1) if i == j else F(0)) + 2 * n[i] * Gn[j] / q for j in range(4)] for i in range(4)]
    P = mm(B, exterior(R, subsets)); Pos = P if q > 0 else B
    even = []
    for s in subsets:
        if len(s) % 2 == 0:
            X = ident(16)
            for a in s: X = mm(X, r[a])
            even.append(X)
    comp0 = kernel_dim([flat(add(mm(tr(X), Pos), mm(Pos, X))) for X in even])
    Lu = [[F(0), F(-1)], [F(1), F(0)]]; sig = [[F(1), F(0)], [F(0), F(-1)]]; I2 = ident(2)
    big = [kron(X, I2) for X in even] + [kron(X, Lu) for X in even]
    Pb = kron(Pos, I2)
    ker = kernel([flat(add(mm(tr(X), Pb), mm(Pb, X))) for X in big])
    comp = [sum_comb(big, cv) for cv in ker]
    rn = zeros(16)
    for a in range(4):
        if n[a]: rn = add(rn, sc(r[a], n[a]))
    j = kron(rn, sig)
    jk = kernel([flat(add(mm(j, X), mm(X, j), -1)) for X in comp])
    jc = [sum_comb(comp, cv) for cv in jk]
    derived = lambda xs: span_rank([add(mm(x, y), mm(y, x), -1) for x in xs for y in xs])
    Gcart = [[G[a][b] + 2 * Gn[a] * Gn[b] / q for b in range(4)] for a in range(4)]
    return dict(q=q, B=inertia(B), P=inertia(P), compact0=comp0, compactL=len(comp), derivedL=derived(comp),
                jsq=mm(j, j) == sc(ident(32), -q), jcomm=len(jc), jderived=derived(jc) if jc else 0,
                cartan_eq_wick=(Gcart == gram(kind, v, -t2)[0]), Gcart=inertia(Gcart))
def sum_comb(xs, cv):
    S = zeros(len(xs[0]))
    for t, c in enumerate(cv):
        if c: S = add(S, sc(xs[t], c))
    return S

# ---------------- complex 16x16 helpers for T750/T755/T756 ----------------
def cz(n=16): return (zeros(n), zeros(n))
def cmul(A, B): return (add(mm(A[0], B[0]), mm(A[1], B[1]), -1), add(mm(A[0], B[1]), mm(A[1], B[0])))
def cadd(A, B, s=1): return (add(A[0], B[0], s), add(A[1], B[1], s))
def cadj(A): return (tr(A[0]), sc(tr(A[1]), -1))
def cconj(A): return (A[0], sc(A[1], -1))
def cflat(A): return flat(A[0]) + flat(A[1])
def ciszero(A): return all(x == 0 for x in cflat(A))
def entry(i, j, re=0, im=0):
    A = cz(); A[0][i][j] = F(re); A[1][i][j] = F(im); return A
def taste_basis(complex_form):
    out = []
    for blk in range(2):
        small = []
        if complex_form:
            for i in range(2):
                for k in range(2):
                    small.append({(i, k): (1, 0)}); small.append({(i, k): (0, 1)})
        else:
            small = [{(0, 0): (1, 0), (1, 1): (1, 0)}, {(0, 0): (0, 1), (1, 1): (0, -1)},
                     {(0, 1): (1, 0), (1, 0): (-1, 0)}, {(0, 1): (0, 1), (1, 0): (0, 1)}]
        for x in small:
            A = cz()
            for (i, k), (re, im) in x.items():
                for o in range(4):
                    A[0][(2 * blk + i) * 4 + o][(2 * blk + k) * 4 + o] = F(re); A[1][(2 * blk + i) * 4 + o][(2 * blk + k) * 4 + o] = F(im)
            out.append(A)
    return out
def colour_basis():
    out = []
    for ph in range(2):
        A = cz()
        for m in range(4): A[ph][m * 4][m * 4] = F(1)
        out.append(A)
    for i in range(1, 4):
        for k in range(1, 4):
            for ph in range(2):
                A = cz()
                for m in range(4): A[ph][m * 4 + i][m * 4 + k] = F(1)
                out.append(A)
    return out
def pairs(complex_form):
    Z = cz()
    return [(a, Z) for a in taste_basis(complex_form)] + [(Z, b) for b in colour_basis()]
def realM(M): return (M, zeros(16))
def first_order_dim(P, M, star):
    ims = []
    for a, b in P:
        f = cflat(cadd(cmul(M, a), cmul(b, M), -1))
        if star: f += cflat(cadd(cmul(M, cadj(a)), cmul(cadj(b), M), -1))
        ims.append(f)
    return kernel_dim(ims)
def channel_outer(idx_coeffs):
    phi = [F(0)] * 16
    for i, c in idx_coeffs: phi[i] = F(c)
    return [[phi[i] * phi[j] for j in range(16)] for i in range(16)]
def t750(M):
    Mc = realM(M)
    return tuple(first_order_dim(pairs(cf), Mc, st) for cf in (True, False) for st in (False, True))

def t755(complex_form):
    tb = taste_basis(complex_form); cb = colour_basis(); per = len(tb) // 2
    summ = [tb[:per], tb[per:], cb[:2], cb[2:]]
    proj = [cz() for _ in range(4)]
    for i in range(16):
        m, o = divmod(i, 4)
        proj[0 if m < 2 else 1][0][i][i] = F(1); proj[2 if o == 0 else 3][0][i][i] = F(1)
    I = realM(ident(16)); survivors = []; admissible = 0
    for pl in itertools.product(range(4), repeat=4):
        if 0 in pl: continue
        ok = True
        for blk in (1, 2):
            on = [s for s in range(4) if pl[s] & blk]
            if any(not ciszero(cmul(proj[s], proj[t])) for s, t in itertools.combinations(on, 2)): ok = False
            tot = cz()
            for s in on: tot = cadd(tot, proj[s])
            if cflat(tot) != cflat(I): ok = False
        if not ok: continue
        admissible += 1
        Z = cz(); el = [(x if pl[s] & 1 else Z, x if pl[s] & 2 else Z) for s in range(4) for x in summ[s]]
        oz = all(ciszero(cadd(cmul(x[0], cconj(y[1])), cmul(cconj(y[1]), x[0]), -1)) and
                 ciszero(cadd(cmul(x[1], cconj(y[0])), cmul(cconj(y[0]), x[1]), -1)) for x in el for y in el)
        if oz: survivors.append(pl)
    return admissible, survivors

# ---------------- T756: explicit parametrisation (independent route) ----------------
def t756_charges(mode):
    """Charges (Q,L,u,d,nu,e) of the centre of u(K*_M) written by hand from K*:
    W_U: K* = M2(T+) + C_lambda (t- and singlet, shared) + C_lambda' (t-perp) + M3; centre phases (a, th, th', ps).
    W_Q: K* = H(T+) + C_lambda (acting diag(lambda, conj lambda) on T- and on the singlet) + M3; centre phases (th, ps).
    The gauge generator on V is pi_V(X) + conj(pi_Vbar(X)): sector charge = taste phase - colour phase."""
    if mode == 0:
        # rows: generators a, th, th', ps
        return [[1, 1, 0, 0, 0, 0], [0, -1, 1, 0, 0, -1], [0, 0, 0, 1, 0, 1], [-1, 0, -1, -1, 0, 0]], [2 * 4, 4 + 4, 4, 3 * 4]
    else:
        return [[0, -1, 1, -1, 0, -2], [-1, 0, -1, -1, 0, 0]], [4 - 4 + 4, 12]
def solve_ray(rows_y, constraints_t):
    """rows_y: charge vectors of the generators; constraints_t: list of linear functionals on generator coefficients"""
    ns = nullspace(constraints_t, len(rows_y)) if constraints_t else [list(r) for r in itertools.starmap(lambda i, _: [F(1) if j == i else F(0) for j in range(len(rows_y))], enumerate(rows_y))]
    imgs = [[sum(c[t] * rows_y[t][k] for t in range(len(rows_y))) for k in range(6)] for c in ns]
    return rank(imgs), imgs
LIN = [[2, 0, -1, -1, 0, 0], [3, 1, 0, 0, 0, 0], [6, 2, -3, -3, -1, -1]]
MULT = [6, 2, -3, -3, -1, -1]
def t756(mode):
    Y, trace_weights = t756_charges(mode)
    Y = [[F(x) for x in r] for r in Y]
    anom = [[sum(F(l[k]) * Y[t][k] for k in range(6)) for t in range(len(Y))] for l in LIN]
    # unimodularity: Im tr_H pi(X) = trace weight of each generator (multiplicity of the phase on V + Vbar)
    uni = [[F(w) for w in trace_weights]]
    dA, imA = solve_ray(Y, anom); dU, _ = solve_ray(Y, uni); dB, _ = solve_ray(Y, anom + uni)
    ray = next(v for v in imA if any(v))
    den = 1
    for x in ray: den = den * x.denominator // __import__('math').gcd(den, x.denominator)
    zs = [int(x * den) for x in ray]; g = 0
    for z in zs: g = __import__('math').gcd(g, z)
    zs = [z // g for z in zs]
    if zs[0] < 0: zs = [-z for z in zs]
    cubic = sum(MULT[k] * zs[k] ** 3 for k in range(6))
    return dict(rank=rank(Y), dA=dA, dU=dU, dB=dB, ray=zs, cubic=cubic)

# ---------------- T751: G2 / so(4)_alpha ----------------
def t751(u):
    g2 = derivations_O()
    alpha = [[F(1) if (i == j and i < 4) else (F(-1) if i == j else F(0)) for j in range(8)] for i in range(8)]
    so4 = [sum_comb(g2, cv) for cv in kernel([flat(add(mm(D, alpha), mm(alpha, D), -1)) for D in g2])]
    mv = lambda D, x: [sum(D[i][k] * x[k] for k in range(8)) for i in range(8)]
    su3 = [sum_comb(g2, cv) for cv in kernel([mv(D, u) for D in g2])]
    fixed = lambda ops: len(nullspace([D[i] for D in ops for i in range(8)] + [[F(1)] + [F(0)] * 7], 8))
    cap = kernel_dim([flat(add(mm(D, alpha), mm(alpha, D), -1)) for D in su3])
    return dict(g2=len(g2), g2fixed=fixed(g2), su3=len(su3), so4=len(so4), so4fixed=fixed(so4),
                g2tangent=rank([mv(D, u) for D in g2]), so4tangent=rank([mv(D, u) for D in so4]), cap=cap)

# ---------------- T752: layered S^3 x S^1 ----------------
def t752(k):
    facets = []
    for omit in range(5):
        sp = [i for i in range(5) if i != omit]
        for t in range(k):
            for j in range(4):
                facets.append(tuple(sorted([5 * t + sp[a] for a in range(j + 1)] + [5 * ((t + 1) % k) + sp[a] for a in range(j, 4)])))
    faces = set()
    for f in facets:
        for r in range(1, 6):
            for s in itertools.combinations(f, r): faces.add(s)
    by = [sorted(s for s in faces if len(s) == d + 1) for d in range(5)]
    fvec = [len(x) for x in by]
    def bd_rank(d):
        if d == 0: return 0
        idx = {s: i for i, s in enumerate(by[d - 1])}; rows = []
        for s in by[d]:
            row = [0] * len(by[d - 1])
            for i in range(len(s)): row[idx[s[:i] + s[i + 1:]]] = (-1) ** i
            rows.append(row)
        return rank(rows)
    rk = [bd_rank(d) for d in range(5)] + [0]
    betti = [fvec[d] - rk[d] - rk[d + 1] for d in range(5)]
    return fvec, sum((-1) ** d * fvec[d] for d in range(5)), betti

if __name__ == "__main__":
    for kind in (41, 32):
        for v in range(5):
            for t2 in (F(-1), F(-7, 12)):
                print("T749", kind, v, t2, t749(kind, v, t2))
    print("T749 Euclidean", t749(41, 4, F(1)))
    for name, M in [("segre t-1", channel_outer([(8, 1)])), ("t-w", channel_outer([(9, 1)])), ("entangled", channel_outer([(8, 1), (13, 1)]))]:
        print("T750", name, t750(M))
    for cf in (True, False): a, s = t755(cf); print("T755", "M2+M2" if cf else "H+H", a, s)
    for mode in (0, 1): print("T756", mode, t756(mode))
    print("T751 e7", t751(unit(8, 7))); print("T751 e1", t751(unit(8, 1)))
    print("T752", t752(3))
