"""Session 52 (T1211-T1240) independent controls. Exact Fraction arithmetic only; no Java code is called.

Part A is an independent implementation of the even Dixon algebra Q(i) (x) H (x) O (Cayley-Dickson tables built here).
Part B recomputes the module invariants from a matrix fixture dumped from the Java model.
Part C contains closed-form or brute-force controls (charge rays, Higgs data, KK product Dirac, index tower, holonomy, Bianchi I, DAG cut)."""
import os
from fractions import Fraction as Fr
import itertools
def qmul(a,b):
    r,i,j,k=a; R,I,Jj,K=b
    return (r*R-i*I-j*Jj-k*K, r*I+i*R+j*K-k*Jj, r*Jj-i*K+j*R+k*I, r*K+i*Jj-j*I+k*R)
def qconj(a): return (a[0],-a[1],-a[2],-a[3])
def qadd(a,b): return tuple(x+y for x,y in zip(a,b))
def qsub(a,b): return tuple(x-y for x,y in zip(a,b))
def omul(x,y):
    a,b=x[:4],x[4:]; c,d=y[:4],y[4:]
    return qsub(qmul(a,c),qmul(qconj(d),b))+qadd(qmul(d,a),qmul(b,qconj(c)))
def unit(n,k): v=[0]*n; v[k]=1; return tuple(v)
# signed basis tables
QT={}; OT={}
for a in range(4):
    for b in range(4):
        p=qmul(unit(4,a),unit(4,b)); k=[t for t in range(4) if p[t]!=0][0]; QT[a,b]=(k,p[k])
for a in range(8):
    for b in range(8):
        p=omul(unit(8,a),unit(8,b)); k=[t for t in range(8) if p[t]!=0][0]; OT[a,b]=(k,p[k])
# element: dict (q,o) -> (re,im) Fractions
def cmul(x,y): return (x[0]*y[0]-x[1]*y[1], x[0]*y[1]+x[1]*y[0])
def mul(X,Y):
    out={}
    for (qa,oa),c in X.items():
        for (qb,ob),d in Y.items():
            qk,s1=QT[qa,qb]; ok,s2=OT[oa,ob]; s=s1*s2; v=cmul(c,d)
            key=(qk,ok); o=out.get(key,(Fr(0),Fr(0)))
            out[key]=(o[0]+s*v[0],o[1]+s*v[1])
    return {k:v for k,v in out.items() if v!=(0,0)}
def add(X,Y):
    out=dict(X)
    for k,v in Y.items():
        o=out.get(k,(Fr(0),Fr(0))); out[k]=(o[0]+v[0],o[1]+v[1])
    return {k:v for k,v in out.items() if v!=(0,0)}
def scal(X,re,im=0): return {k:cmul(v,(Fr(re),Fr(im))) for k,v in X.items() if cmul(v,(Fr(re),Fr(im)))!=(0,0)}
def basis(q,o,re=1,im=0): return {(q,o):(Fr(re),Fr(im))}
ONE=basis(0,0); I_C=basis(0,0,0,1)
def vec(X):
    """flatten to Q^64 (even block only): index 2*(8q+o)+part, matching the Java toVector order on the even block."""
    v=[Fr(0)]*64
    for (q,o),(re,im) in X.items(): v[2*(8*q+o)]=re; v[2*(8*q+o)+1]=im
    return v
WITT=add(scal(ONE,Fr(1,2)), scal(mul(I_C,basis(0,4)),Fr(1,2)))   # (1 + i_C l)/2

# ----------------------------------------------------------------------------------------------- exact linear algebra
def rank(rows):
    """Rank over Q of a list of rows (lists of Fractions / ints), sparse elimination."""
    piv = {}
    r = 0
    for row in rows:
        v = {i: Fr(x) for i, x in enumerate(row) if x != 0}
        while v:
            p = min(v)
            if p in piv:
                pr = piv[p]
                f = v[p] / pr[p]
                for k, x in pr.items():
                    nv = v.get(k, Fr(0)) - f * x
                    if nv == 0:
                        v.pop(k, None)
                    else:
                        v[k] = nv
            else:
                piv[p] = v
                r += 1
                break
    return r


def nullity(rows, ncols):
    return ncols - rank(rows)


def mat_rows(M):
    return [list(r) for r in M]


def mmul(A, B):
    n, m, p = len(A), len(B), len(B[0])
    out = [[Fr(0)] * p for _ in range(n)]
    for i in range(n):
        Ai = A[i]
        for k in range(m):
            a = Ai[k]
            if a:
                Bk = B[k]
                for j in range(p):
                    if Bk[j]:
                        out[i][j] += a * Bk[j]
    return out


def ident(n):
    return [[Fr(int(i == j)) for j in range(n)] for i in range(n)]


def sub(A, n):
    return [row[:n] for row in A[:n]]


def commutant_rows(gens, n):
    rows = []
    for g in gens:
        for i in range(n):
            for j in range(n):
                row = [Fr(0)] * (n * n)
                for k in range(n):
                    if g[k][j]:
                        row[i * n + k] += g[k][j]
                    if g[i][k]:
                        row[k * n + j] -= g[i][k]
                if any(row):
                    rows.append(row)
    return rows


def commutant_dim(gens, n):
    return nullity(commutant_rows(gens, n), n * n)


# ----------------------------------------------------------------------------------------------- Part A: Dixon algebra
def left_ideal_dim(gens_left, e):
    return rank([vec(mul(x, e)) for x in gens_left])


def octonion_units_C():
    return [basis(0, o) for o in range(8)] + [basis(0, o, 0, 1) for o in range(8)]


def full_units():
    return [basis(q, o, re, im) for q in range(4) for o in range(8) for (re, im) in ((1, 0), (0, 1))]


def octonion_derivations_fixing(l=4):
    """Derivations D of the octonions (8 x 8 unknowns) with D(e_l) = 0: dimension of the solution space."""
    rows = []
    for a in range(8):
        for b in range(8):
            k, s = OT[a, b]
            for r in range(8):
                row = [Fr(0)] * 64
                # (D(e_a e_b))_r = s D[r][k];  (D e_a) e_b: sum_t D[t][a] (e_t e_b)_r ; e_a (D e_b): sum_t D[t][b] (e_a e_t)_r
                row[r * 8 + k] += s
                for t in range(8):
                    kk, ss = OT[t, b]
                    if kk == r:
                        row[t * 8 + a] -= ss
                    kk, ss = OT[a, t]
                    if kk == r:
                        row[t * 8 + b] -= ss
                rows.append(row)
    for r in range(8):
        row = [Fr(0)] * 64
        row[r * 8 + l] = Fr(1)
        rows.append(row)
    return nullity(rows, 64)


# ----------------------------------------------------------------------------------------------- Part B: fixture
FIXTURE = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'groupimp', 'src', 'test', 'resources', 'mathematics', 'session52_p1_dixon_matrices.txt')


def load_fixture(path=FIXTURE):
    d = {}
    lines = open(path).read().split('\n')
    i = 0
    while i < len(lines):
        ln = lines[i].strip()
        if not ln or ln.startswith('#'):
            i += 1
            continue
        name, r, c = ln.split()
        r = int(r)
        d[name] = [[Fr(x) for x in lines[i + 1 + k].split()] for k in range(r)]
        i += 1 + r
    return d


def scalar_square(J):
    n = len(J)
    S = mmul(J, J)
    s = S[0][0]
    return s if all(S[i][j] == (s if i == j else 0) for i in range(n) for j in range(n)) else None


def squarefree_class(x):
    x = Fr(x)
    n = x.numerator * x.denominator
    sg = -1 if n < 0 else 1
    n = abs(n)
    out, p = 1, 2
    while p * p <= n:
        e = 0
        while n % p == 0:
            n //= p
            e += 1
        if e % 2:
            out *= p
        p += 1
    if n > 1:
        out *= n
    return sg * out


def gamma_closed_form(k, a):
    """Causal type k carrier: J^2 = gamma(a) (closed forms derived symbolically in the Session 52 exploration)."""
    a = Fr(a)
    return {1: -2 * (8 * a + 3), 2: Fr(-3, 4) * (12 * a + 7), 3: Fr(-1, 3) * (12 * a + 7), 4: Fr(-1, 8) * (8 * a + 3)}[k]


# ----------------------------------------------------------------------------------------------- Part C: P1 charge data
# block order q+, l+, q-sigma, q-tau, l-sigma, l-tau: complex dims, colour dims, weak dims, chirality
CD = [6, 2, 3, 3, 1, 1]
COL = [3, 1, 3, 3, 1, 1]
WK = [2, 2, 1, 1, 1, 1]
CH = [1, 1, -1, -1, -1, -1]
T3R = [0, 0, 1, -1, 1, -1]
BL = [1, -3, 1, 1, -3, -3]


def ray(p, q):
    return [Fr(p) * t + Fr(q) * b for t, b in zip(T3R, BL)]


def anomalies(y):
    col = sum(Fr(CH[b] * CD[b], COL[b]) * Fr(1, 2) * y[b] for b in range(6) if COL[b] == 3)
    wk = sum(Fr(CH[b] * CD[b], WK[b]) * Fr(1, 2) * y[b] for b in range(6) if WK[b] == 2)
    grav = sum(CH[b] * CD[b] * y[b] for b in range(6))
    cub = sum(CH[b] * CD[b] * y[b] ** 3 for b in range(6))
    return col, wk, grav, cub


def kernel_order(y):
    from math import gcd
    z = [Fr(v) for v in y]
    L = 1
    for v in z:
        L = L * v.denominator // gcd(L, v.denominator)
    z = [v * L for v in z]
    G = 0
    for v in z:
        G = gcd(G, int(v))
    z = [int(v) // G for v in z] if G else [int(v) for v in z]
    M = 1
    for v in z:
        if v:
            M = M * abs(v) // gcd(M, abs(v))
    N = 6 * M
    count = 0
    for m in range(3):
        for s in range(2):
            for j in range(N):
                ok = True
                for b in range(6):
                    ph = Fr(j * z[b], N) + (Fr(m, 3) if COL[b] == 3 else 0) + (Fr(s, 2) if WK[b] == 2 else 0)
                    if ph.denominator != 1:
                        ok = False
                        break
                if ok:
                    count += 1
    return z, count


def weak_angle(p, q):
    """sin^2 theta at the cutoff with kappa = 1/(2|p|) (Higgs |Y| = 1/2): 1/(2 + 6 (q/p)^2)."""
    y = ray(p, q)
    kap = Fr(1, 2 * abs(p))
    trT3 = sum(Fr(CD[b], 4) for b in range(6) if WK[b] == 2)
    trY = sum(CD[b] * (kap * y[b]) ** 2 for b in range(6))
    return trT3 / (trT3 + trY), trY


def beta_coefficients(p, q):
    _, trY = weak_angle(p, q)
    col = sum(Fr(CD[b], 3) * Fr(1, 2) for b in range(6) if COL[b] == 3)
    wk = sum(Fr(CD[b], 2) * Fr(1, 2) for b in range(6) if WK[b] == 2)
    return -11 + Fr(2, 3) * col, Fr(-22, 3) + Fr(2, 3) * wk + Fr(1, 6), Fr(2, 3) * trY + Fr(1, 6)


# ----------------------------------------------------------------------------------------------- index tower
def chain(N, s):
    A = [[Fr(0)] * (N + 1) for _ in range(N)]
    for i in range(N):
        A[i][i] = Fr(-1)
        A[i][i + 1] = Fr(1)
    return A if s > 0 else [list(r) for r in zip(*A)]


def kron(A, B):
    return [[a * b for a in ra for b in rb] for ra in A for rb in B]


def graded_product(A1, A2):
    """Chiral operator of D1 (x) 1 + Gamma1 (x) D2 as a block matrix [[A1 (x) 1, -1 (x) A2^T], [1 (x) A2, A1^T (x) 1]] (a different block order than Java)."""
    m1, p1 = len(A1), len(A1[0])
    m2, p2 = len(A2), len(A2[0])
    I = lambda n: [[Fr(int(i == j)) for j in range(n)] for i in range(n)]
    T = lambda A: [list(r) for r in zip(*A)]
    TL = kron(A1, I(p2))
    TR = [[-x for x in r] for r in kron(I(m1), T(A2))]
    BL_ = kron(I(p1), A2)
    BR = kron(T(A1), I(m2))
    top = [a + b for a, b in zip(TL, TR)]
    bot = [a + b for a, b in zip(BL_, BR)]
    return top + bot


def index(A):
    r = rank(A)
    return (len(A[0]) - r) - (len(A) - r)


def tower_index(N, s):
    A = chain(N[0], s[0])
    for n, t in zip(N[1:], s[1:]):
        A = graded_product(A, chain(n, t))
    return index(A)


# ----------------------------------------------------------------------------------------------- flag-preserving holonomy
def holonomy_census(r, B):
    import itertools
    off = [(i, j) for i in range(r) for j in range(i + 1, r)]
    tot = fin = inv = o3 = nd = 0
    for diag in itertools.product((1, -1), repeat=r):
        for vals in itertools.product(range(-B, B + 1), repeat=len(off)):
            tot += 1
            g = [[Fr(0)] * r for _ in range(r)]
            for i in range(r):
                g[i][i] = Fr(diag[i])
            for (i, j), v in zip(off, vals):
                g[i][j] = Fr(v)
            x, order = g, 0
            for k in range(1, 13):
                if x == ident(r):
                    order = k
                    break
                x = mmul(x, g)
            if order:
                fin += 1
                inv += order <= 2
                o3 += order % 3 == 0
                nd += any(vals)
    return tot, fin, inv, o3, nd


# ----------------------------------------------------------------------------------------------- DAG cut
NODES = 22
EDGES = [(0, 2), (1, 2), (2, 3), (3, 4), (4, 5), (2, 5), (5, 6), (3, 6), (6, 7), (5, 7), (0, 8), (8, 9), (9, 10), (8, 10), (5, 10), (3, 11), (5, 11), (6, 11), (11, 12), (10, 12),
         (12, 13), (5, 14), (6, 14), (8, 14), (14, 15), (0, 16), (10, 16), (16, 17), (14, 17), (15, 18), (6, 18), (0, 19), (19, 20), (18, 21), (13, 21), (17, 21), (20, 21), (15, 21)]
STATUS = [0, 0, 3, 0, 0, 1, 4, 1, 1, 4, 1, 1, 0, 1, 1, 1, 3, 3, 1, 4, 1, 1]


def min_vertex_cut_bruteforce(status=STATUS):
    """Smallest set of unresolved non-sink nodes meeting every source-to-sink path (brute force over subsets by size)."""
    import itertools
    cand = [v for v in range(NODES) if status[v] != 0 and v != NODES - 1]
    adj = {v: [] for v in range(NODES)}
    indeg = [0] * NODES
    for a, b in EDGES:
        adj[a].append(b)
        indeg[b] += 1
    sources = [v for v in range(NODES) if indeg[v] == 0]

    def blocked(cut):
        seen, st = set(), [s for s in sources if s not in cut]
        while st:
            u = st.pop()
            if u == NODES - 1:
                return False
            if u in seen:
                continue
            seen.add(u)
            st.extend(w for w in adj[u] if w not in cut)
        return True
    for size in range(len(cand) + 1):
        for cut in itertools.combinations(cand, size):
            if blocked(set(cut)):
                return set(cut)
    return None
