"""Session 37 independent exact control for T919/T920 (standalone, no repository Java).

Re-derives from the separator-slot definitions:
  * the soldered product mu on E = R + Lambda^2_eps + V and the derivation algebra;
  * dim <d,dbar> = 26, dim <su3_n> = 19, commutants 3 and 6, dim A = 494 > 18 = dim A';
  * J_C and swap order-zero witnesses are nonzero;
  * the soldered Dirac D_cl = sum_i L_{v_i} (x) L_{v_i}: self-adjoint, {D,Gamma}=0,
    D^2(D^2-4)(D^2-16)=0, rank 40, kernel 24, traces, kernel split 12/12;
  * the fold stabiliser so(3) acts irreducibly on Lambda^2_eps (commutant = scalars).

Exit code 0 and "PASS" only when every exact assertion holds.
"""
from fractions import Fraction as F

# ---------- exact linear algebra (independent implementation) ----------
def zeros(r, c):
    return [[F(0)] * c for _ in range(r)]

def eye(n):
    m = zeros(n, n)
    for i in range(n):
        m[i][i] = F(1)
    return m

def mul(a, b):
    n, k, m = len(a), len(b), len(b[0])
    out = zeros(n, m)
    for i in range(n):
        for t in range(k):
            x = a[i][t]
            if x == 0:
                continue
            bt = b[t]
            for j in range(m):
                if bt[j] != 0:
                    out[i][j] += x * bt[j]
    return out

def add(a, b):
    return [[a[i][j] + b[i][j] for j in range(len(a[0]))] for i in range(len(a))]

def sub(a, b):
    return [[a[i][j] - b[i][j] for j in range(len(a[0]))] for i in range(len(a))]

def scal(a, s):
    return [[x * s for x in row] for row in a]

def tr(a):
    return sum(a[i][i] for i in range(len(a)))

def trans(a):
    return [[a[j][i] for j in range(len(a))] for i in range(len(a[0]))]

def iszero(a):
    return all(x == 0 for row in a for x in row)

def eq(a, b):
    return len(a) == len(b) and all(a[i][j] == b[i][j] for i in range(len(a)) for j in range(len(a[0])))

def rref(rows, ncols):
    b = []
    piv = []
    for r in rows:
        v = list(r)
        for i in range(len(b)):
            if v[piv[i]] != 0:
                f = v[piv[i]]
                v = [v[j] - f * b[i][j] for j in range(ncols)]
        p = next((j for j in range(ncols) if v[j] != 0), -1)
        if p < 0:
            continue
        inv = F(1) / v[p]
        v = [x * inv for x in v]
        for i in range(len(b)):
            if b[i][p] != 0:
                f = b[i][p]
                b[i] = [b[i][j] - f * v[j] for j in range(ncols)]
        b.append(v)
        piv.append(p)
    return b, piv

def rank(rows, ncols):
    return len(rref(rows, ncols)[0])

def nullspace(rows, ncols):
    b, piv = rref(rows, ncols)
    free = [j for j in range(ncols) if j not in piv]
    out = []
    for f in free:
        v = [F(0)] * ncols
        v[f] = F(1)
        for i in range(len(b)):
            v[piv[i]] = -b[i][f]
        out.append(v)
    return out

def flat(a):
    return [a[i][j] for i in range(len(a)) for j in range(len(a[0]))]

def unflat(v, n):
    m = zeros(n, n)
    k = 0
    for i in range(n):
        for j in range(n):
            m[i][j] = v[k]
            k += 1
    return m

def kron(a, b):
    p, q = len(a), len(b)
    out = zeros(p * q, p * q)
    for i in range(p):
        for j in range(p):
            if a[i][j] == 0:
                continue
            for k in range(q):
                for l in range(q):
                    if b[k][l] != 0:
                        out[i * q + k][j * q + l] = a[i][j] * b[k][l]
    return out

def closure(gens, n, cap=200):
    rows, piv, cur = [], [], []

    def adde(m):
        v = flat(m)
        for i in range(len(rows)):
            if v[piv[i]] != 0:
                f = v[piv[i]]
                v = [v[j] - f * rows[i][j] for j in range(n * n)]
        p = next((j for j in range(n * n) if v[j] != 0), -1)
        if p < 0:
            return False
        inv = F(1) / v[p]
        v = [x * inv for x in v]
        for i in range(len(rows)):
            if rows[i][p] != 0:
                f = rows[i][p]
                rows[i] = [rows[i][j] - f * v[j] for j in range(n * n)]
        rows.append(v)
        piv.append(p)
        cur.append(m)
        return True

    adde(eye(n))
    for g in gens:
        adde(g)
    changed = True
    while changed:
        assert len(cur) <= cap
        changed = False
        snap = list(cur)
        for a in snap:
            for b in snap:
                if adde(mul(a, b)):
                    changed = True
    return cur

def commutant(gens, n):
    rows = []
    for g in gens:
        for i in range(n):
            for j in range(n):
                r = [F(0)] * (n * n)
                for k in range(n):
                    r[i * n + k] += g[k][j]
                    r[k * n + j] -= g[i][k]
                rows.append(r)
    return [unflat(v, n) for v in nullspace(rows, n * n)]

# ---------- separator-slot carrier ----------
def omega(eps):
    perm = [(0, 1, 2, 3), (0, 2, 1, 3), (0, 3, 1, 2)]
    sgn = [1, -1, 1]
    out = []
    for a in range(3):
        m = zeros(4, 4)
        i, j, k, l = perm[a]
        m[i][j] = F(1)
        m[j][i] = F(-1)
        m[k][l] = F(sgn[a] * eps)
        m[l][k] = F(-sgn[a] * eps)
        out.append(m)
    return out

def soldered(eps):
    om = omega(eps)
    mu = [[[F(0)] * 8 for _ in range(8)] for _ in range(8)]
    for b in range(8):
        mu[0][b][b] = F(1)
        mu[b][0][b] = F(1)
    q = F(1, 4)
    for a in range(1, 4):
        for b in range(1, 4):
            P = mul(om[b - 1], om[a - 1])
            mu[a][b][0] = tr(P) * q
            for k in range(1, 4):
                mu[a][b][k] = tr(mul(trans(om[k - 1]), P)) * q
    for a in range(1, 4):
        for i in range(4):
            for j in range(4):
                mu[a][4 + j][4 + i] = om[a - 1][i][j]
                mu[4 + j][a][4 + i] = -om[a - 1][i][j]
    for i in range(4):
        for j in range(4):
            mu[4 + i][4 + j][0] = F(-1) if i == j else F(0)
            for a in range(1, 4):
                mu[4 + i][4 + j][a] = om[a - 1][i][j] * F(-1)
    return mu

def unit(i):
    v = [F(0)] * 8
    v[i] = F(1)
    return v

def leftmult(mu, x):
    m = zeros(8, 8)
    for c in range(8):
        for a in range(8):
            if x[a] == 0:
                continue
            for k in range(8):
                if mu[a][c][k] != 0:
                    m[k][c] += x[a] * mu[a][c][k]
    return m

def lift(om, X):
    m = zeros(8, 8)
    for i in range(4):
        for j in range(4):
            m[4 + i][4 + j] = X[i][j]
    q = F(1, 4)
    for a in range(3):
        C = sub(mul(X, om[a]), mul(om[a], X))
        for b in range(3):
            m[1 + b][1 + a] = tr(mul(trans(om[b]), C)) * q
    return m

def derivations(mu):
    n = 8
    rows = []
    for a in range(n):
        for b in range(n):
            for k in range(n):
                r = [F(0)] * (n * n)
                for c in range(n):
                    r[k * n + c] += mu[a][b][c]
                    r[c * n + a] -= mu[c][b][k]
                    r[c * n + b] -= mu[a][c][k]
                rows.append(r)
    return [unflat(v, n) for v in nullspace(rows, n * n)]

def stabiliser(der, v):
    rows = []
    for i in range(len(v)):
        rows.append([sum(d[i][j] * v[j] for j in range(len(v))) for d in der])
    out = []
    for x in nullspace(rows, len(der)):
        comb = zeros(len(der[0]), len(der[0]))
        for a, c in enumerate(x):
            if c != 0:
                comb = add(comb, scal(der[a], c))
        out.append(comb)
    return out

def comm(a, b):
    return sub(mul(a, b), mul(b, a))

ok = True
def check(name, cond):
    global ok
    print(("PASS " if cond else "FAIL ") + name)
    ok = ok and bool(cond)

for eps in (1, -1):
    mu = soldered(eps)
    om = omega(eps)
    dom = omega(-eps)
    der = derivations(mu)
    nvec = unit(4)
    su3 = stabiliser(der, nvec)
    d = [lift(om, dom[a]) for a in range(3)]
    db = [lift(om, om[a]) for a in range(3)]

    B1 = closure(d + db, 8)          # unital, 26
    B2 = closure(su3, 8)             # unital, 19
    check("eps=%d dim <d,dbar>=26" % eps, len(B1) == 26)
    check("eps=%d dim <su3_n>=19" % eps, len(B2) == 19)
    check("eps=%d dim B1'=3" % eps, len(commutant(B1, 8)) == 3)
    check("eps=%d dim B2'=6" % eps, len(commutant(B2, 8)) == 6)
    check("eps=%d dim A=494 > 18=dim A'" % eps, 26 * 19 == 494 and 3 * 6 == 18 and 494 > 18)

    # J_C order zero needs both factors abelian: they are not.
    nc1 = any(not iszero(comm(a, b)) for a in B1 for b in B1)
    nc2 = any(not iszero(comm(a, b)) for a in B2 for b in B2)
    check("eps=%d B1,B2 noncommutative" % eps, nc1 and nc2)

    # J_S order-zero witness [d_0, su3_0] != 0 (4 nonzero entries).
    w = comm(d[0], su3[0])
    check("eps=%d [d_0,su3_0] has 4 nonzero entries" % eps, sum(1 for r in w for x in r if x != 0) == 4)

    # soldered Dirac.
    alpha = zeros(8, 8)
    for i in range(8):
        alpha[i][i] = F(1) if i < 4 else F(-1)
    G = kron(alpha, eye(8))
    V = [leftmult(mu, unit(4 + k)) for k in range(4)]
    D = zeros(64, 64)
    for x in V:
        D = add(D, kron(x, x))
    check("eps=%d D self-adjoint" % eps, eq(D, trans(D)))
    check("eps=%d {D,Gamma}=0" % eps, iszero(add(mul(D, G), mul(G, D))))
    D2 = mul(D, D)
    D4 = mul(D2, D2)
    ann = mul(mul(D2, sub(D2, scal(eye(64), F(4)))), sub(D2, scal(eye(64), F(16))))
    check("eps=%d D^2(D^2-4)(D^2-16)=0" % eps, iszero(ann))
    check("eps=%d rank D=40, kernel 24" % eps, rank([D[i] for i in range(64)], 64) == 40)
    check("eps=%d tr D^2=256, tr D^4=2560" % eps, tr(D2) == 256 and tr(D4) == 2560)
    plus = [i * 8 + k for i in range(4) for k in range(8)]
    minus = [i * 8 + k for i in range(4, 8) for k in range(8)]
    X = [[D[plus[a]][minus[b]] for b in range(32)] for a in range(32)]
    rX = rank([X[i] for i in range(32)], 32)
    check("eps=%d graded index 0, kernel split 12/12" % eps, rX == 20 and 32 - rX == 12)

    # fold stabiliser on Lambda^2_eps.
    so = []
    for i in range(4):
        for j in range(i + 1, 4):
            m = zeros(4, 4)
            m[i][j] = F(1)
            m[j][i] = F(-1)
            so.append(m)
    stab = [x for x in so if all(x[i][0] == 0 for i in range(4))]
    rep = []
    for x in stab:
        a = zeros(3, 3)
        for c in range(3):
            diff = sub(mul(x, om[c]), mul(om[c], x))
            for b in range(3):
                a[b][c] = tr(mul(trans(om[b]), diff)) * F(1, 4)
        rep.append(a)
    check("eps=%d dim stab=3, commutant on Lambda^2=1" % eps, len(stab) == 3 and len(commutant(rep, 3)) == 1)
    cas = zeros(3, 3)
    for r in rep:
        cas = add(cas, mul(r, r))
    check("eps=%d so(3) Casimir=-2I" % eps, eq(cas, scal(eye(3), F(-2))))
    v = [F(1), F(2), F(3)]
    orb = [v] + [[sum(r[i][j] * v[j] for j in range(3)) for i in range(3)] for r in rep]
    check("eps=%d span of vector and orbit tangents has rank 3 (sphere orbit tangent dimension 2)" % eps, rank(orb, 3) == 3)
    for a in (1, 2, 3):
        w2 = zeros(4, 4)
        w2[0][a] = F(1)
        w2[a][0] = F(-1)
        c = tr(mul(trans(om[a - 1]), w2)) * F(1, 4)
        check("eps=%d n^e_%d along Omega_%d = 1/2" % (eps, a, a - 1), c == F(1, 2))

print("PASS" if ok else "FAIL")
raise SystemExit(0 if ok else 1)
