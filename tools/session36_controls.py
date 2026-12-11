"""Session 36 independent controls (T911 separate-slot carrier, T912 discrete self-dual deformation complex,
T913 selected-carrier anomaly locus, T914 Dixon fold idempotent, T915 orientation torsor).

Independence from the Java implementation
-----------------------------------------
* T911/T913 use the Cayley-Dickson octonions of session34_controls (O = H + H l, n = l), NOT the soldered product used by
  Java.  The weak half d = diag(0, L_y), the opposite geometric half dbar = diag(L_x - R_x, -R_x), su(3)_n = Der(O)_n and the
  complex structure L_n are rebuilt here; only basis-independent numbers are compared.
* T912 has its own coboundary/orientation/Alexander-Whitney/Sylvester-inertia code (no repository topology code).
* T914 uses the block-major crossed product of session35_controls (U a = alpha(a) U), not RationalDixonZ2.
* T915 re-implements the written T861 soldered product definition and checks a reflection isomorphism eps -> -eps.
Exact Fractions throughout; no floating point and no sympy.
"""
from fractions import Fraction as F
from itertools import combinations, product
from math import gcd
import numpy as np
from functools import lru_cache

import session34_controls as c

# ----------------------------------------------------------------------------- T911: separate-slot carrier
I8 = np.eye(8, dtype=object)
Z4 = np.zeros((4, 4), dtype=object)
QL = [np.array(c.left(c.QT, i), dtype=object) for i in range(4)]
QR = [np.array(c.right(c.QT, i), dtype=object) for i in range(4)]
N_IDX = 4  # n = l in the Cayley-Dickson model


@lru_cache(maxsize=None)
def native_slot_ops():
    """Weak half d, opposite half dbar, su(3)_n, alpha and L_n on one octonion slot (CD model)."""
    d = [np.block([[Z4, Z4], [Z4, QL[i]]]) for i in (1, 2, 3)]
    db = [np.block([[QL[i] - QR[i], Z4], [Z4, -QR[i]]]) for i in (1, 2, 3)]
    su3 = c.stab(c.derivations(c.OT), [1 if i == N_IDX else 0 for i in range(8)])
    ln = np.array(c.left(c.OT, N_IDX), dtype=object)
    return d, db, [np.array(x, dtype=object) for x in su3], np.array(c.ALPHA, dtype=object), ln


def _comm(a, b):
    return a.dot(b) - b.dot(a)


def _proj(idx):
    return np.diag([1 if i in idx else 0 for i in range(8)]).astype(object)


BLOCKS = ('R1', 'L1', 'V1', 'R3', 'L3', 'V3')


@lru_cache(maxsize=None)
def carrier(s=1):
    """M = E (x)_R (E, s L_n): generators, grading, complex structure and the six native isotypic projectors."""
    d, db, su3, alpha, ln = native_slot_ops()
    K = np.kron
    D = [K(x, I8) for x in d]
    DB = [K(x, I8) for x in db]
    S = [K(I8, x) for x in su3]
    G = K(alpha, I8)
    I = K(I8, s * ln)
    cas3 = c.casimir(su3)
    # Projectors derived from Casimirs (not from a supplied table): slot1 V = Cw/3, Lambda = Cb(1-PV)/8; slot2 K = Cs/c3.
    cw8 = -sum(x.dot(x) for x in d)
    cb8 = -sum(x.dot(x) for x in db)
    pv = cw8 * F(1, 3)
    pl = cb8.dot(I8 - pv) * F(1, 8)
    pr = I8 - pv - pl
    c3 = sum(cas3[i, i] for i in range(8)) / 6
    pk = cas3 * (1 / c3)
    ps = I8 - pk
    proj = {'R1': K(pr, ps), 'L1': K(pl, ps), 'V1': K(pv, ps), 'R3': K(pr, pk), 'L3': K(pl, pk), 'V3': K(pv, pk)}
    return dict(d=d, db=db, su3=su3, alpha=alpha, ln=s * ln, D=D, DB=DB, S=S, G=G, I=I, proj=proj,
                Cw=K(cw8, I8), Cb=K(cb8, I8), Cs=K(I8, cas3), slot_proj=(pr, pl, pv, ps, pk), c3=c3)


def _trc(x):
    """Complex trace of a C-linear real operator commuting with I whose I-twisted trace vanishes."""
    return F(sum(x[i, i] for i in range(x.shape[0]))) / 2


def carrier_summary(s=1):
    m = carrier(s)
    I64 = np.eye(64, dtype=object)
    out = {}
    out['I2'] = (m['I'].dot(m['I']) == -I64).all()
    out['I_commutes'] = all((_comm(m['I'], x) == 0).all() for x in m['D'] + m['DB'] + m['S'] + [m['G']])
    out['d_dbar_commute'] = all((_comm(x, y) == 0).all() for x in m['d'] for y in m['db'])
    out['derivations'] = all(c.is_derivation(c.OT, x) for x in m['d'] + m['db'])
    out['Lx_commuting_su3'] = [x for x in range(8) if all((_comm(np.array(c.left(c.OT, x), dtype=object), y) == 0).all() for y in m['su3'])]
    cd = lambda g: len(c.commutant(g, 8))
    out['comm8'] = dict(d=cd(m['d']), su3=cd(m['su3']), su3_ln=cd(m['su3'] + [m['ln']]), native=cd(m['d'] + m['db'] + [m['alpha']]))
    P = m['proj']
    out['idempotent'] = all((p.dot(p) == p).all() for p in P.values()) and (sum(P.values()) == I64).all()
    out['cdim'] = {k: _trc(p) for k, p in P.items()}
    out['gamma'] = {k: _trc(m['G'].dot(p)) / _trc(p) for k, p in P.items()}
    out['Cw'] = {k: _trc(m['Cw'].dot(p)) / _trc(p) for k, p in P.items()}
    out['Cb'] = {k: _trc(m['Cb'].dot(p)) / _trc(p) for k, p in P.items()}
    out['Cs'] = {k: _trc(m['Cs'].dot(p)) / _trc(p) for k, p in P.items()}
    out['c3'] = m['c3']
    return out


# ----------------------------------------------------------------------------- T913: anomaly locus on the carrier
@lru_cache(maxsize=None)
def anomaly_coefficients(s=1):
    """Per-block coefficients of the Gamma-weighted complex traces, computed from the actual operators."""
    m = carrier(s)
    P, G = m['proj'], m['G']
    rows = {}
    for name, cas in (('ccY', m['Cs']), ('wwY', m['Cw']), ('bbY', m['Cb']), ('grav', None)):
        rows[name] = [(_trc(G.dot(cas).dot(P[k])) if cas is not None else _trc(G.dot(P[k]))) for k in BLOCKS]
    rows['YYY'] = [_trc(G.dot(P[k])) for k in BLOCKS]
    return rows


def anomalies(y, s=1, coeff=None):
    co = coeff or anomaly_coefficients(s)
    lin = {k: sum(F(a) * F(b) for a, b in zip(co[k], y)) for k in ('ccY', 'wwY', 'bbY', 'grav')}
    lin['YYY'] = sum(F(a) * F(b) ** 3 for a, b in zip(co['YYY'], y))
    return lin


def _nullspace(rows, n):
    return c.rref_nullspace([[F(x) for x in r] for r in rows], n)


def _binary_cubic(coeffs, v1, v2):
    """Coefficients (A,B,C,D) of sum_k w_k (s v1_k + t v2_k)^3 = A s^3 + B s^2 t + C s t^2 + D t^3."""
    A = sum(w * a ** 3 for w, a, b in zip(coeffs, v1, v2))
    B = sum(3 * w * a * a * b for w, a, b in zip(coeffs, v1, v2))
    C = sum(3 * w * a * b * b for w, a, b in zip(coeffs, v1, v2))
    D = sum(w * b ** 3 for w, a, b in zip(coeffs, v1, v2))
    return A, B, C, D


def _divisors(n):
    n = abs(n)
    return [k for k in range(1, n + 1) if n % k == 0] if n else [0]


def rational_roots(poly):
    """Rational roots of a nonzero polynomial with Fraction coefficients (highest degree first)."""
    while poly and poly[0] == 0:
        poly = poly[1:]
    if len(poly) <= 1:
        return []
    den = 1
    for x in poly:
        den = den * x.denominator // gcd(den, x.denominator)
    ip = [int(x * den) for x in poly]
    roots = set()
    if ip[-1] == 0:
        roots.add(F(0))
        k = len(ip)
        while ip[-1] == 0:
            ip = ip[:-1]
    for p in _divisors(ip[-1]):
        for q in _divisors(ip[0]):
            for sg in (1, -1):
                r = F(sg * p, q)
                if sum(a * r ** (len(ip) - 1 - i) for i, a in enumerate(ip)) == 0:
                    roots.add(r)
    return sorted(roots)


def _primitive(v):
    den = 1
    for x in v:
        den = den * F(x).denominator // gcd(den, F(x).denominator)
    iv = [int(F(x) * den) for x in v]
    g = 0
    for x in iv:
        g = gcd(g, abs(x))
    iv = [x // g for x in iv]
    first = next(x for x in iv if x)
    return tuple(-x for x in iv) if first < 0 else tuple(iv)


def locus(subset=BLOCKS, gauge_dbar=True, s=1):
    """Exact anomaly-free U(1) locus on a native subcarrier: returns (free dimension, rational rays or 'curve')."""
    co = anomaly_coefficients(s)
    idx = [BLOCKS.index(k) for k in subset]
    names = ('ccY', 'wwY', 'bbY', 'grav') if gauge_dbar else ('ccY', 'wwY', 'grav')
    rows = [[co[nm][i] for i in idx] for nm in names]
    ns = _nullspace(rows, len(idx))
    w = [co['YYY'][i] for i in idx]
    if not ns:
        return 0, []
    if len(ns) == 1:
        cub = sum(wk * a ** 3 for wk, a in zip(w, ns[0]))
        return 1, ([_primitive(ns[0])] if cub == 0 else [])
    if len(ns) == 2:
        A, B, C, D = _binary_cubic(w, ns[0], ns[1])
        rays = []
        if A == B == C == D == 0:
            return 2, 'plane'
        if A == 0:
            rays.append(_primitive(ns[0]))
        for r in rational_roots([A, B, C, D]):
            rays.append(_primitive([r * a + b for a, b in zip(ns[0], ns[1])]))
        return 2, sorted(set(rays))
    return len(ns), 'curve'


def subcarrier_scan(gauge_dbar=True):
    """All native subcarriers (unions of the six multiplicity-free N-blocks) with cancelled cubic su(3) anomaly."""
    out = {}
    for r in range(1, 7):
        for S in combinations(BLOCKS, r):
            su3 = 4 * ('V3' in S) - (('R3' in S) + 3 * ('L3' in S))
            if su3:
                continue
            out[S] = locus(S, gauge_dbar)
    return out


def gf1_cubic(q, a, b):
    """GF1 (dbar global) restricted cubic after the three linear equations, in the (q, a3, b3) chart."""
    return (-12 * q - 3 * a) ** 3 + 3 * a ** 3 + 3 * (4 * q - 3 * b) ** 3 + 9 * b ** 3 + 96 * q ** 3


def gf1_point(l, m):
    """Rational parametrisation of the nodal GF1 cubic by lines through the B-L node (q,a3,b3)=(1,-3,1)."""
    den = 2 * (l ** 3 + 3 * m ** 3)
    return (F(den), F(-3 * (5 * l ** 3 - 3 * l * m * m + 6 * m ** 3)), F(2 * l ** 3 - 9 * l * l * m + 15 * m ** 3))


def gf1_full(q, a, b):
    """Recover the six block charges (R1,L1,V1,R3,L3,V3) from the GF1 chart."""
    return (-12 * q - 3 * a, a, -3 * q, 4 * q - 3 * b, b, q)


def central_kernel(y):
    """Kernel of Z2_w x Z2_dbar x Z3 x U(1) acting on the six blocks with integral charges y (exhaustive, exact)."""
    w = (0, 0, 1, 0, 0, 1)
    bb = (0, 0, 1, 0, 0, 1)
    tau = (0, 0, 0, 1, 1, 1)
    y = [int(v) for v in y]
    if not any(y):
        raise ValueError('zero charge: continuous kernel')
    k0 = next(i for i, v in enumerate(y) if v)
    elems = []
    for s_, t_, k_ in product(range(2), range(2), range(3)):
        target = -(F(s_ * w[k0] + t_ * bb[k0], 2) + F(k_ * tau[k0], 3))
        for mm in range(abs(y[k0])):
            th = ((target + mm) / y[k0]) % 1
            if all(((F(s_ * w[i] + t_ * bb[i], 2) + F(k_ * tau[i], 3) + th * y[i]) % 1) == 0 for i in range(6)):
                elems.append((s_, t_, k_, th))
    elems = sorted(set(elems))
    def order(e):
        n = 1
        while True:
            if (n * e[0]) % 2 == 0 and (n * e[1]) % 2 == 0 and (n * e[2]) % 3 == 0 and (n * e[3]) % 1 == 0:
                return n
            n += 1
    return {'order': len(elems), 'cyclic': any(order(e) == len(elems) for e in elems), 'elements': elems}


# ----------------------------------------------------------------------------- T912: discrete self-dual deformation complex
CP2_9 = [[1, 2, 3, 4, 5], [1, 2, 3, 4, 7], [1, 2, 3, 5, 8], [1, 2, 3, 7, 8], [1, 2, 4, 5, 6], [1, 2, 4, 6, 7], [1, 2, 5, 6, 8],
         [1, 2, 6, 7, 9], [1, 2, 6, 8, 9], [1, 2, 7, 8, 9], [1, 3, 4, 5, 9], [1, 3, 4, 7, 8], [1, 3, 4, 8, 9], [1, 3, 5, 6, 8],
         [1, 3, 5, 6, 9], [1, 3, 6, 8, 9], [1, 4, 5, 6, 7], [1, 4, 5, 7, 9], [1, 4, 7, 8, 9], [1, 5, 6, 7, 9], [2, 3, 4, 5, 9],
         [2, 3, 4, 6, 7], [2, 3, 4, 6, 9], [2, 3, 5, 7, 8], [2, 3, 5, 7, 9], [2, 3, 6, 7, 9], [2, 4, 5, 6, 8], [2, 4, 5, 8, 9],
         [2, 4, 6, 8, 9], [2, 5, 7, 8, 9], [3, 4, 6, 7, 8], [3, 4, 6, 8, 9], [3, 5, 6, 7, 8], [3, 5, 6, 7, 9], [4, 5, 6, 7, 8],
         [4, 5, 7, 8, 9]]
S4_6 = [list(x) for x in combinations(range(1, 7), 5)]


def staircase(A, B):
    """Staircase triangulation of a product of two ordered simplicial complexes."""
    out = set()
    for a in A:
        for b in B:
            p, q = len(a) - 1, len(b) - 1
            for steps in combinations(range(p + q), p):
                i = j = 0
                verts = [(a[0], b[0])]
                for st in range(p + q):
                    if st in steps:
                        i += 1
                    else:
                        j += 1
                    verts.append((a[i], b[j]))
                out.add(tuple(verts))
    labels = sorted({v for f in out for v in f})
    ix = {v: k + 1 for k, v in enumerate(labels)}
    return sorted(sorted(ix[v] for v in f) for f in out)


S2S2 = staircase(list(combinations(range(4), 3)), list(combinations(range(4), 3)))


def stellar(facets, which=0):
    """1->5 bistellar move: cone a new vertex over the boundary of one facet (an exact refinement)."""
    f = sorted(facets[which])
    new = max(max(x) for x in facets) + 1
    rest = [list(x) for i, x in enumerate(facets) if i != which]
    return rest + [sorted([v for v in f if v != u] + [new]) for u in f]


def connected_sum(K1, K2, flip=False):
    """Remove the first facet of each and glue; flip swaps two glued vertices (changes the orientation class)."""
    f1, f2 = sorted(K1[0]), sorted(K2[0])
    off = max(max(x) for x in K1)
    img = {}
    for a, b in zip(f2, f1):
        img[a] = b
    if flip:
        img[f2[0]], img[f2[1]] = f1[1], f1[0]
    rel = lambda v: img.get(v, v + off)
    return [list(x) for x in K1[1:]] + [sorted(rel(v) for v in x) for x in K2[1:]]


def _rank(rows, n):
    return n - len(c.rref_nullspace(rows, n)) if rows else 0


class Complex:
    def __init__(self, facets):
        self.facets = [tuple(sorted(f)) for f in facets]
        self.simp = [sorted({x for f in self.facets for x in combinations(f, k + 1)}) for k in range(5)]
        self.idx = [{x: i for i, x in enumerate(L)} for L in self.simp]
        self.f = [len(L) for L in self.simp]

    def delta(self, k):
        M = [[0] * self.f[k] for _ in range(self.f[k + 1])]
        for i, t in enumerate(self.simp[k + 1]):
            for j in range(k + 2):
                M[i][self.idx[k][t[:j] + t[j + 1:]]] += (-1) ** j
        return M

    def orientation(self, anchor=0, sign=1):
        ridge = {}
        for i, f in enumerate(self.facets):
            for j in range(5):
                ridge.setdefault(f[:j] + f[j + 1:], []).append((i, (-1) ** j))
        if any(len(v) != 2 for v in ridge.values()):
            raise ValueError('not a closed pseudomanifold')
        sg = [0] * len(self.facets)
        sg[anchor] = sign
        stack = [anchor]
        while stack:
            i = stack.pop()
            f = self.facets[i]
            for j in range(5):
                (a, sa), (b, sb) = ridge[f[:j] + f[j + 1:]]
                o, so, si = (b, sb, sa) if a == i else (a, sa, sb)
                want = -sg[i] * si * so
                if sg[o] == 0:
                    sg[o] = want
                    stack.append(o)
                elif sg[o] != want:
                    raise ValueError('nonorientable')
        return sg


def inertia(Q):
    n = len(Q)
    A = [[F(x) for x in r] for r in Q]
    pos = neg = 0
    live = list(range(n))
    while live:
        p = next((i for i in live if A[i][i] != 0), None)
        if p is None:
            pr = next(((i, j) for i in live for j in live if i < j and A[i][j] != 0), None)
            if pr is None:
                break
            i, j = pr
            for k in range(n):
                A[i][k] += A[j][k]
            for k in range(n):
                A[k][i] += A[k][j]
            continue
        piv = A[p][p]
        pos += piv > 0
        neg += piv < 0
        live.remove(p)
        for i in live:
            fct = A[i][p] / piv
            for k in range(n):
                A[i][k] -= fct * A[p][k]
        for i in live:
            A[p][i] = A[i][p] = F(0)
    return pos, neg


def self_dual_complex(facets, orient=1, eps=1, anchor_facet=None):
    """Exact data of B = d0^* + d1 : C^1 -> C^0 + (im d1 + Harm^2_eps) on a closed oriented combinatorial 4-manifold."""
    K = Complex(facets)
    ds = [K.delta(k) for k in range(4)]
    r = [_rank(d, K.f[k]) for k, d in enumerate(ds)]
    b = [K.f[0] - r[0], K.f[1] - r[0] - r[1], K.f[2] - r[1] - r[2], K.f[3] - r[2] - r[3], K.f[4] - r[3]]
    chi = sum((-1) ** k * x for k, x in enumerate(K.f))
    anchor = 0 if anchor_facet is None else K.facets.index(tuple(sorted(anchor_facet)))
    sg = K.orientation(anchor, orient)
    Z = c.rref_nullspace(ds[2], K.f[2])
    cur = [[F(x) for x in col] for col in zip(*ds[1])]
    rk = _rank(cur, K.f[2]) if cur else 0
    basis = []
    for z in Z:
        if _rank(cur + [z], K.f[2]) > rk:
            cur.append(z)
            rk += 1
            basis.append(z)
    tri = K.idx[2]
    cup = lambda h, g: sum(s_ * h[tri[f[:3]]] * g[tri[f[2:]]] for f, s_ in zip(K.facets, sg))
    Q = [[cup(h, g) for g in basis] for h in basis]
    bp, bn = inertia(Q) if Q else (0, 0)
    sigma = bp - bn
    b2e = bp if eps == 1 else bn
    Bm = [list(col) for col in zip(*ds[0])] + ds[1]
    rB = _rank(Bm, K.f[1])
    ker, coker = K.f[1] - rB, K.f[0] + r[1] + b2e - rB
    dd = all(not any(sum(x * y for x, y in zip(row, col)) for col in zip(*ds[k])) for k in range(3) for row in ds[k + 1])
    return dict(f=K.f, betti=b, chi=chi, sigma=sigma, b2e=b2e, ker=ker, coker=coker, index=ker - coker,
                formula=F(-(chi + eps * sigma), 2), Q=Q, Q_symmetric=all(Q[i][j] == Q[j][i] for i in range(len(Q)) for j in range(len(Q))),
                dd_zero=dd, rankB=rB, ranks=r)


# ----------------------------------------------------------------------------- T914: Dixon fold idempotent (own crossed product)
def dixon_fold(s=1):
    T = c.AT
    N = 64

    def mul(x, y):
        bx, ax = divmod(x, N)
        by, ay = divmod(y, N)
        v = T[ax][ay]
        sign = (-1 if bx and ay % 8 >= 4 else 1) * (1 if v > 0 else -1)
        return sign, ((bx + by) % 2) * N + abs(v) - 1

    e = 1 * 32 + 0 * 8 + N_IDX  # i_C (x) 1 (x) n
    sg, k = mul(e, e)
    e_square_one = (sg, k) == (1, 0)
    L = lambda a: _left(mul, a)
    Le = s * L(e)
    I = np.eye(128, dtype=object)
    P = (I + Le) * F(1, 2)
    alpha = np.diag([(-1 if (x % 64) % 8 >= 4 else 1) for x in range(128)]).astype(object)
    alpha_aut = all(_signed_eq(mul(a, b), alpha, mul, a, b) for a in range(128) for b in range(128))
    weak = [L(q * 8) for q in (1, 2, 3)]
    nonassoc = sum(1 for a in range(128) for b in range(128) if not _assoc(mul, e, a, b))
    su3 = c.stab(c.derivations(c.OT), [1 if i == N_IDX else 0 for i in range(8)])
    lift = [np.kron(np.eye(8, dtype=object), np.array(x, dtype=object)) for x in su3]
    PA = P[:64, :64]
    fixed = len(c.rref_nullspace([list(r) for g in lift + [np.eye(64, dtype=object) - PA] for r in g], 64))
    su3_alpha = len(c.commutant_within([np.array(x, dtype=object) for x in su3], [np.array(c.ALPHA, dtype=object)]))
    theta = np.diag([(-1 if ((x % 64) // 32) == 1 else 1) * (-1 if (x % 64) % 8 >= 4 else 1) for x in range(128)]).astype(object)
    LiC = L(32)
    return dict(e_square_one=e_square_one, rank_P=c.tr(P), rank_PA=c.tr(PA), idempotent=(P.dot(P) == P).all(),
                nonassociative_pairs=nonassoc, alpha_automorphism=alpha_aut, alpha_anticommutes=(alpha.dot(Le).dot(alpha) == -Le).all(),
                weak_commutes=all((_comm(w, Le) == 0).all() for w in weak), su3_commutes_PA=all((_comm(x, PA) == 0).all() for x in lift),
                su3_fixed_in_PA=fixed, su3_alpha=su3_alpha, theta_involution=(theta.dot(theta) == I).all(),
                theta_antilinear=(theta.dot(LiC).dot(theta) == -LiC).all(), theta_preserves=(theta.dot(Le).dot(theta) == Le).all())


def _left(mul, a):
    M = np.zeros((128, 128), dtype=object)
    for x in range(128):
        sg, k = mul(a, x)
        M[k, x] = sg
    return M


def _assoc(mul, a, b, d):
    s1, k1 = mul(a, b)
    s2, k2 = mul(k1, d)
    t1, l1 = mul(b, d)
    t2, l2 = mul(a, l1)
    return (s1 * s2, k2) == (t1 * t2, l2)


def _signed_eq(p, alpha, mul, a, b):
    sg, k = p
    sa, sb = alpha[a, a], alpha[b, b]
    return sg * alpha[k, k] == sa * sb * sg


# ----------------------------------------------------------------------------- T915: orientation torsor (written T861 definition)
def _omega(eps):
    p = ((0, 1, 2, 3), (0, 2, 1, 3), (0, 3, 1, 2))
    sgn = (1, -1, 1)
    out = []
    for a in range(3):
        m = np.zeros((4, 4), dtype=object)
        i, j, k, l = p[a]
        m[i, j], m[j, i] = 1, -1
        m[k, l], m[l, k] = sgn[a] * eps, -sgn[a] * eps
        out.append(m)
    return out


def soldered(eps):
    """Structure constants mu[a][b] (vector of length 8) of R + Lambda^2_eps V + V from the written definition, c3 = -1."""
    om = _omega(eps)
    mu = [[[F(0)] * 8 for _ in range(8)] for _ in range(8)]
    for b_ in range(8):
        mu[0][b_][b_] = F(1)
        mu[b_][0][b_] = F(1)
    for a in range(1, 4):
        for b_ in range(1, 4):
            Pm = om[b_ - 1].dot(om[a - 1])
            mu[a][b_][0] = F(np.trace(Pm)) / 4
            for k in range(1, 4):
                mu[a][b_][k] = F(np.trace(om[k - 1].T.dot(Pm))) / 4
    for a in range(1, 4):
        for i in range(4):
            for j in range(4):
                mu[a][4 + j][4 + i] = F(om[a - 1][i, j])
                mu[4 + j][a][4 + i] = -F(om[a - 1][i, j])
    for i in range(4):
        for j in range(4):
            mu[4 + i][4 + j][0] = F(-1 if i == j else 0)
            for a in range(1, 4):
                mu[4 + i][4 + j][a] = -F(om[a - 1][i, j])
    return mu


def _mulv(mu, x, y):
    r = [F(0)] * 8
    for a in range(8):
        if x[a]:
            for b_ in range(8):
                if y[b_]:
                    for k in range(8):
                        if mu[a][b_][k]:
                            r[k] += x[a] * y[b_] * mu[a][b_][k]
    return r


def reflection_iso(eps, refl=(1, 1, 1, -1)):
    """Phi = 1 + (R Omega R^T in the Omega_{-eps} basis) + R; True iff Phi is an algebra isomorphism mu_eps -> mu_{-eps}."""
    R = np.diag(refl).astype(object)
    om, om2 = _omega(eps), _omega(-eps)
    Phi = np.zeros((8, 8), dtype=object)
    Phi[0, 0] = 1
    Phi[4:, 4:] = R
    for a in range(3):
        img = R.dot(om[a]).dot(R.T)
        for b_ in range(3):
            Phi[1 + b_, 1 + a] = F(np.trace(om2[b_].T.dot(img))) / 4
    m1, m2 = soldered(eps), soldered(-eps)
    E = lambda k: [F(int(i == k)) for i in range(8)]
    ok = True
    for a in range(8):
        for b_ in range(8):
            lhs = list(Phi.dot(np.array(m1[a][b_], dtype=object)))
            rhs = _mulv(m2, list(Phi[:, a]), list(Phi[:, b_]))
            ok &= all(F(x) == F(y) for x, y in zip(lhs, rhs))
    identity_iso = all(m1[a][b_] == m2[a][b_] for a in range(8) for b_ in range(8))
    fixes_n = Phi[4, 4] == 1
    return dict(iso=ok, identity_is_iso=identity_iso, fixes_n=fixes_n, Phi=Phi)


if __name__ == '__main__':
    print(carrier_summary())
    print(locus())
    print(locus(gauge_dbar=False))
    print(self_dual_complex(CP2_9, 1, 1))
    print(dixon_fold())
    print(reflection_iso(1)['iso'], reflection_iso(-1)['iso'])
