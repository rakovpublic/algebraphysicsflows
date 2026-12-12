"""Session 42 (T941+) independent controls.  No Java output is read.

Independence from the Java implementation
-----------------------------------------
* The literal carrier is rebuilt from the Cayley-Dickson octonions (session36_controls / task935_plus_controls), NOT the
  soldered product used by Java.  Only basis-independent numbers are compared.
* T941: order zero of every candidate compression E is tested by integer matrix products (2E is integral).
* T942: the order-zero enlargements are counted by a dynamic programme over sigma-orbits with a capped content state
  (a different algorithm from the Java depth-first search); block dimensions and real/complex types are derived here
  from the Casimir projectors, the octonion conjugation and the cubic su(3) trace.
* T943/T944/T963: the unit u0 = 1 (x) 1 of the Cayley-Dickson octonions, Y = I_C Q, the gauge-invariant KO-6 line and its
  weight-2 rotation, the integral quarter turn g4 and kappa-reality are recomputed in the CD model.
* T945: explicit invariant symmetric/skew forms (exact lower bounds) on the CD carrier.
* T948: Hasse parity, bridges (DFS low-link, not union-find) and the subdivision pull-back over GF(2).
* T949: finite index = tr Gamma for odd operators on a graded space (exact Fraction ranks).
* T952/T953: Dixon algebra C (x) H (x) O from the CD tables (index p*32+q*8+o, not Java's 16q+2o+c): envelope dimensions,
  left nucleus, multiplicative domains.
Exact integers / Fractions throughout; float64 is used only for integer products far below 2^53.
"""
from fractions import Fraction as F
from itertools import combinations
import random

import numpy as np

import session34_controls as c
import session36_controls as s36
import task935_plus_controls as t35


# ----------------------------------------------------------------------------- shared
def mm(a, b):
    return a.astype(np.float64).dot(b.astype(np.float64)).round().astype(np.int64)


def commutes(a, b):
    return not np.any(mm(a, b) - mm(b, a))


class Carrier42:
    """CD-model polarised data plus the Session 42 objects (all matrices integral; halves kept as 2x)."""

    def __init__(self, s=1):
        pd = t35.Polarised(s)
        self.pd, self.s = pd, s
        m = pd.m
        n = 64
        Z = np.zeros((n, n), dtype=np.int64)
        self.Z = Z
        self.one = pd.one
        self.chi, self.J, self.iC, self.IC = pd.chi, pd.J, pd.iC, pd.IC
        self.XC = pd.XC
        self.P = {k: t35._int(v) for k, v in m['proj'].items()}
        self.PC = {k: t35.blockdiag(v, v) for k, v in self.P.items()}
        self.Q = self.PC['R1']
        self.G6 = mm(pd.alphaC, pd.chi)
        self.twoPp, self.twoPm = pd.one + pd.chi, pd.one - pd.chi
        k8 = np.diag([1, -1, -1, -1, -1, -1, -1, -1]).astype(np.int64)
        self.kappa8 = k8
        self.kappa = np.kron(np.eye(8, dtype=np.int64), k8)
        self.kappaC = t35.blockdiag(self.kappa, self.kappa)
        self.gens = pd.gens
        self.I = pd.I
        self.Rn = t35._int(c.right(c.OT, s36.N_IDX))
        self.Ln = t35._int(c.left(c.OT, s36.N_IDX))
        self.Y = mm(self.IC, self.Q)

    # 2E for E = P+ on blocks with sign +, P- on blocks with sign -, plus optional extra 2E pieces
    def two_e(self, signs, extra=None):
        out = np.zeros_like(self.one)
        for k, sg in signs.items():
            out = out + mm(self.twoPp if sg > 0 else self.twoPm, self.PC[k])
        if extra is not None:
            out = out + extra
        return out

    def order_zero(self, twoE):
        L = [mm(x, twoE) for x in self.XC]
        R = [mm(mm(self.J, a), self.J) for a in L]
        return all(commutes(a, b) for a in L for b in R)

    def is_projection(self, twoE):
        return (not np.any(mm(twoE, twoE) - 2 * twoE)) and (twoE == twoE.T).all() and all(commutes(twoE, x) for x in self.XC)


BL = ('R1', 'L1', 'V1', 'R3', 'L3', 'V3')


def t941(s=1):
    """Order zero of the four E_sigma and of four negative candidates; complex-linearity selects E_{++}."""
    C = Carrier42(s)
    base = {'R1': 1, 'R3': 1, 'L3': 1, 'V3': 1}
    sig = {}
    for s1 in (1, -1):
        for s2 in (1, -1):
            d = dict(base)
            d['L1'], d['V1'] = s1, s2
            sig[(s1, s2)] = C.two_e(d)
    out = {'oz': {k: C.order_zero(v) for k, v in sig.items()}, 'proj': all(C.is_projection(v) for v in sig.values())}
    off = {k: 1 for k in BL if k != 'L1'}
    full = C.two_e(off, 2 * C.PC['L1'])
    pl = C.pd.m['slot_proj'][1]
    e0 = np.zeros((8, 8), dtype=object)
    e0[0, 0] = 1
    line = t35._int(np.kron(pl, e0))
    real_line = C.two_e(off, 2 * t35.blockdiag(line, line))
    # non-isotropic complex line e0 + 2 i e4 on the slot-2 singlet of L1 (times 5 to stay integral; 2E*5)
    x8 = np.zeros((8, 8), dtype=object)
    y8 = np.zeros((8, 8), dtype=object)
    x8[0, 0], x8[4, 4], y8[4, 0], y8[0, 4] = 1, 4, 2, -2
    X, Yv = t35._int(np.kron(pl, x8)), t35._int(np.kron(pl, y8))
    cl = np.block([[X, -Yv], [Yv, X]])
    nonIso5 = 5 * C.two_e(off) + 2 * cl
    neg3 = C.two_e({'R1': 1, 'L1': 1, 'V1': 1, 'R3': -1, 'L3': 1, 'V3': 1})
    out['neg'] = [C.order_zero(full), C.order_zero(real_line), C.order_zero(nonIso5), C.order_zero(neg3)]
    out['neg_proj'] = [C.is_projection(full), C.is_projection(real_line), C.is_projection(neg3),
                       (not np.any(mm(nonIso5, nonIso5) - 10 * nonIso5))]
    lin = [k for k, v in sig.items() if not np.any(mm(v, C.IC - C.iC))]
    out['linear'] = lin
    # kappa: commutes with A and alpha, kappa I kappa = -s R_n on M, anti-automorphism
    out['kappa_comm'] = all(commutes(C.kappa, g) for g in C.gens) and commutes(C.kappa, t35._int(C.pd.m['G']))
    Iprime = -s * np.kron(np.eye(8, dtype=np.int64), C.Rn)
    out['kappa_I'] = not np.any(mm(mm(C.kappa, C.I), C.kappa) - Iprime)
    K = sum((C.P[k] for k in ('R3', 'L3', 'V3')), np.zeros((64, 64), dtype=np.int64))
    out['Iprime_K'] = not np.any(mm(Iprime, K) - mm(C.I, K))
    out['Iprime_S'] = not np.any(mm(Iprime, np.eye(64, dtype=np.int64) - K) + mm(C.I, np.eye(64, dtype=np.int64) - K))
    # R_sigma conjugates E_{++} to E_sigma
    rs = []
    for (s1, s2) in ((1, -1), (-1, 1), (-1, -1)):
        R = C.PC['R1'] + C.PC['R3'] + C.PC['L3'] + C.PC['V3']
        R = R + (C.PC['L1'] if s1 > 0 else mm(C.kappaC, C.PC['L1']))
        R = R + (C.PC['V1'] if s2 > 0 else mm(C.kappaC, C.PC['V1']))
        ok = (not np.any(mm(R, R.T) - C.one)) and commutes(R, C.J) and all(commutes(R, x) for x in C.XC)
        ok = ok and not np.any(mm(mm(R, sig[(1, 1)]), R.T) - sig[(s1, s2)])
        rs.append(ok)
    out['R_sigma'] = rs
    return out


# ----------------------------------------------------------------------------- T942 dynamic programme
def irreducible_data(s=1):
    """Block complex dimensions, self-conjugacy (kappa witness) and complex type (cubic trace) from the CD carrier."""
    C = Carrier42(s)
    m = C.pd.m
    dims, selfc, cplx = [], [], []
    su3 = [t35._int(x) for x in m['su3']]
    ln = t35._int(m['ln'])
    pk = t35._int(m['slot_proj'][4])
    cub = None
    for a in range(8):
        for b in range(8):
            for d in range(b, 8):
                T = mm(su3[a], mm(su3[b], su3[d]) + mm(su3[d], su3[b]))
                v = int(np.trace(mm(mm(ln, pk), T)))
                if v:
                    cub = (a, b, d)
                    break
            if cub:
                break
        if cub:
            break
    S = [np.kron(np.eye(8, dtype=np.int64), x) for x in su3]
    T64 = mm(S[cub[0]], mm(S[cub[1]], S[cub[2]]) + mm(S[cub[2]], S[cub[1]]))
    for k in BL:
        P = C.P[k]
        dims.append(int(np.trace(P)) // 2)
        kP = mm(C.kappa, P)
        selfc.append(not np.any(mm(kP, C.I) + mm(C.I, kP)) and all(commutes(kP, g) for g in C.gens))
        cplx.append(int(np.trace(mm(C.I, mm(P, T64)))) != 0)
    return dims, selfc, cplx


def enlargement_counts(d, conj, req, max_dim):
    """Number of order-zero real-structure bimodules per total dimension (DP over sigma-orbits with capped content)."""
    r = len(d)
    orbits, seen = [], set()
    for i in range(r):
        for j in range(r):
            if (i, j) in seen:
                continue
            p = (conj[j], conj[i])
            seen.add((i, j))
            seen.add(p)
            comps = [(i, j)] if p == (i, j) else [(i, j), p]
            orbits.append(comps)
    need = tuple(req)
    # state: (cost, capped content tuple) -> count
    states = {(0, tuple([0] * r)): 1}
    for comps in orbits:
        cost = sum(d[a] * d[b] for a, b in comps)
        new = {}
        for (c0, have), cnt in states.items():
            m = 0
            while c0 + m * cost <= max_dim:
                h = list(have)
                for a, b in comps:
                    h[a] = min(need[a], h[a] + m * d[b])
                key = (c0 + m * cost, tuple(h))
                new[key] = new.get(key, 0) + cnt
                m += 1
        states = new
    out = {}
    for (c0, have), cnt in states.items():
        if have == need:
            out[c0] = out.get(c0, 0) + cnt
    return dict(sorted(out.items()))


def literal_enlargements(s=1, max_dim=64):
    dims, selfc, cplx = irreducible_data(s)
    d, conj, req = [], [], []
    for k in range(6):
        i = len(d)
        if selfc[k]:
            d.append(dims[k]); conj.append(i); req.append(1)
        else:
            d += [dims[k], dims[k]]; conj += [i + 1, i]; req += [1, 0]
    return dims, selfc, cplx, enlargement_counts(d, conj, req, max_dim)


# ----------------------------------------------------------------------------- T943/T944/T963
def t943(s=1):
    C = Carrier42(s)
    n = 128
    u = np.zeros(n, dtype=np.int64); u[0] = 1
    w = np.zeros(n, dtype=np.int64); w[4] = 1
    out = {}
    out['unit'] = all(c.OT[0][b] == b + 1 and c.OT[b][0] == b + 1 for b in range(8))
    out['Iu'] = not np.any(C.IC.dot(u) - s * w)
    yu = C.Y.dot(u)
    out['Yu_perp'] = bool(np.any(yu)) and int(u.dot(yu)) == 0
    re = np.zeros((64, 64), dtype=np.int64); re[0, 0], re[4, 4] = 1, -1
    im = np.zeros((64, 64), dtype=np.int64); im[0, 4] = im[4, 0] = 1
    Dre, Dim = t35.blockdiag(re, re), t35.blockdiag(im, im)

    def ok(D):
        if not (D == D.T).all() or not commutes(D, C.iC) or not commutes(D, C.J):
            return False
        if np.any(mm(D, C.G6) + mm(C.G6, D)):
            return False
        if not all(commutes(D, x) for x in C.XC):
            return False
        return t35.first_order_ok(C.pd, D)
    out['Dre'], out['Dim'] = ok(Dre), ok(Dim)
    # g = 1 - Q + (3/5) Q + (4/5) Y  -> 5g integral; rotation with weight 2
    g5 = 5 * (C.one - C.Q) + 3 * C.Q + 4 * C.Y
    rot25 = mm(mm(g5, Dre), g5.T)
    if not np.any(rot25 - (-7 * Dre + 24 * Dim)):
        out['sigma'] = 1
    elif not np.any(rot25 - (-7 * Dre - 24 * Dim)):
        out['sigma'] = -1
    else:
        out['sigma'] = 0
    out['g_moves_u'] = bool(np.any(g5.dot(u) - 5 * u))
    out['g_sym'] = all(commutes(g5, mm(x, C.twoPp)) for x in C.XC) and commutes(g5, C.J) and commutes(g5, C.G6)
    g4 = C.one - C.Q + C.Y
    out['g4_flip'] = not np.any(mm(mm(g4, Dre), g4.T) + Dre)
    out['g4_orth'] = not np.any(mm(g4, g4.T) - C.one)
    out['g4_sym'] = all(commutes(g4, mm(x, C.twoPp)) for x in C.XC) and commutes(g4, C.J) and commutes(g4, C.G6)
    out['kappa_re'] = not np.any(mm(mm(C.kappaC, Dre), C.kappaC) - Dre)
    out['kappa_im'] = not np.any(mm(mm(C.kappaC, Dim), C.kappaC) + Dim)
    out['spectral'] = [int(np.trace(mm(Dre, Dre))), int(np.trace(mm(Dim, Dim)))]
    return out


def t945_lower_bounds(s=1):
    """Explicit A-invariant symmetric (12) and skew (6) forms on M, 6 symmetric ones commuting with I; exact ranks."""
    C = Carrier42(s)
    m = C.pd.m
    pr, pl, pv, ps, pk = [t35._int(x) for x in m['slot_proj']]
    e0 = np.zeros((8, 8), dtype=np.int64); e0[0, 0] = 1
    e4 = np.zeros((8, 8), dtype=np.int64); e4[4, 4] = 1
    x04 = np.zeros((8, 8), dtype=np.int64); x04[0, 4] = x04[4, 0] = 1
    a04 = np.zeros((8, 8), dtype=np.int64); a04[0, 4], a04[4, 0] = -1, 1
    sym, skew = [], []
    for one in (pr, pl, pv):
        for S in (e0, e4, x04):
            sym.append(np.kron(one, S))
        skew.append(np.kron(one, a04))
    for one in (pr, pl, pv):
        sym.append(np.kron(one, pk))
        skew.append(mm(C.I, np.kron(one, pk)))
    good = all(all(commutes(f, g) for g in C.gens) for f in sym + skew)
    good = good and all((f == f.T).all() for f in sym) and all((f == -f.T).all() for f in skew)
    rank = c.rank_q([tuple(int(v) for v in f.flatten()) for f in sym])
    rank_k = c.rank_q([tuple(int(v) for v in f.flatten()) for f in skew])
    plane = e0 + e4
    withI = [f for f in sym + [np.kron(one, plane) for one in (pr, pl, pv)] if commutes(f, C.I)]
    rank_i = c.rank_q([tuple(int(v) for v in f.flatten()) for f in withI])
    return good, rank, rank_k, rank_i


# ----------------------------------------------------------------------------- T948 Hasse parity
def closure(n, pairs):
    R = [[False] * n for _ in range(n)]
    for a, b in pairs:
        R[a][b] = True
    for k in range(n):
        for i in range(n):
            if R[i][k]:
                for j in range(n):
                    if R[k][j]:
                        R[i][j] = True
    return R


def links_of(n, R):
    return [(a, b) for a in range(n) for b in range(n) if R[a][b] and not any(R[a][m] and R[m][b] for m in range(n))]


def bipartite(n, E):
    adj = {i: [] for i in range(n)}
    for a, b in E:
        adj[a].append(b); adj[b].append(a)
    col = {}
    for s0 in range(n):
        if s0 in col:
            continue
        col[s0] = 0
        stack = [s0]
        while stack:
            x = stack.pop()
            for y in adj[x]:
                if y not in col:
                    col[y] = 1 - col[x]; stack.append(y)
                elif col[y] == col[x]:
                    return False
    return True


def bridges(n, E):
    """Bridge edges by Tarjan low-link (edge ids)."""
    adj = {i: [] for i in range(n)}
    for k, (a, b) in enumerate(E):
        adj[a].append((b, k)); adj[b].append((a, k))
    disc, low, out, t = {}, {}, set(), [0]

    def dfs(v, pe):
        disc[v] = low[v] = t[0]; t[0] += 1
        for w, k in adj[v]:
            if k == pe:
                continue
            if w in disc:
                low[v] = min(low[v], disc[w])
            else:
                dfs(w, k)
                low[v] = min(low[v], low[w])
                if low[w] > disc[v]:
                    out.add(k)
    for v in range(n):
        if v not in disc:
            dfs(v, -1)
    return out


def gf2_coboundary(n, E, target_edges):
    """Is the indicator of target_edges equal to delta0 f for some f: V -> Z2?  Brute force over components' 2-colourings."""
    # f is determined on each component by its value at one vertex; propagate along a spanning forest and test all edges
    adj = {i: [] for i in range(n)}
    for k, (a, b) in enumerate(E):
        adj[a].append((b, k)); adj[b].append((a, k))
    f = {}
    for s0 in range(n):
        if s0 in f:
            continue
        f[s0] = 0
        stack = [s0]
        while stack:
            x = stack.pop()
            for y, k in adj[x]:
                val = f[x] ^ (1 if k in target_edges else 0)
                if y not in f:
                    f[y] = val; stack.append(y)
    return all((f[a] ^ f[b]) == (1 if k in target_edges else 0) for k, (a, b) in enumerate(E))


def t948(n, pairs):
    R = closure(n, pairs)
    E = links_of(n, R)
    odd = not bipartite(n, E)
    br = bridges(n, E)
    nb = [k for k in range(len(E)) if k not in br]
    res = dict(V=n, E=len(E), odd=odd, nonbridge=len(nb), chains3=sum(1 for a in range(n) for b in range(n) for z in range(n) if R[a][b] and R[b][z]))
    if nb:
        k = nb[0]
        a, b = E[k]
        m = n
        P = [(x, y) for x in range(n) for y in range(n) if R[x][y]]
        P += [(x, m) for x in range(n) if x == a or R[x][a]] + [(m, y) for y in range(n) if y == b or R[b][y]]
        R2 = closure(n + 1, P)
        E2 = links_of(n + 1, R2)
        expected = [e for e in E if e != (a, b)] + [(a, m), (m, b)]
        res['subdivision'] = sorted(E2) == sorted(expected)
        res['odd_after'] = not bipartite(n + 1, E2)
        res['changed'] = not gf2_coboundary(n, E, {k})
        res['changed_iff_nonbridge'] = res['changed'] and all(gf2_coboundary(n, E, {j}) for j in br)
    return res


def random_two_d_order(n, seed):
    rnd = random.Random(seed)
    p = list(range(n)); rnd.shuffle(p)
    return [(i, j) for i in range(n) for j in range(n) if i < j and p[i] < p[j]]


# ----------------------------------------------------------------------------- T949 finite index
def frac_rank(rows):
    M = [[F(x) for x in r] for r in rows]
    rk, col = 0, 0
    ncol = len(M[0]) if M else 0
    while rk < len(M) and col < ncol:
        piv = next((i for i in range(rk, len(M)) if M[i][col] != 0), None)
        if piv is None:
            col += 1; continue
        M[rk], M[piv] = M[piv], M[rk]
        for i in range(len(M)):
            if i != rk and M[i][col] != 0:
                f = M[i][col] / M[rk][col]
                M[i] = [x - f * y for x, y in zip(M[i], M[rk])]
        rk += 1; col += 1
    return rk


def t949_index(B):
    """D = [[0, B], [B^T, 0]] on H+ (+) H-; ind D+ = dim ker B^T... returns (dim ker D_+ - dim ker D_-, tr Gamma)."""
    p, q = len(B), len(B[0])           # B : H- (q) -> H+ (p);  D_+ = B^T : H+ -> H-
    r = frac_rank(B)
    ker_plus = p - r                   # ker B^T on H+
    ker_minus = q - r                  # ker B on H-
    return ker_plus - ker_minus, p - q


# ----------------------------------------------------------------------------- T952/T953 Dixon (CD tables)
def dixon_cd():
    T = c.AT                             # C (x) H (x) O, index p*32 + q*8 + o
    n = 64
    L = [t35._int(c.left(T, a)) for a in range(n)]
    return T, L


def envelope_dim(mats):
    """Exact dimension of the unital associative algebra generated by integer matrices (closure under products)."""
    d = mats[0].shape[0]
    basis = [np.eye(d, dtype=np.int64)]
    vecs = [tuple(basis[0].flatten())]
    frontier = list(basis)
    rank = c.rank_q(vecs)
    while frontier:
        nxt = []
        for x in frontier:
            for g in mats:
                y = mm(x, g)
                trial = vecs + [tuple(y.flatten())]
                r = c.rank_q(trial)
                if r > rank:
                    vecs, rank = trial, r
                    nxt.append(y)
        frontier = nxt
    return rank


def table_mul(T, a, b):
    v = T[a][b]
    return abs(v) - 1, (1 if v > 0 else -1)


def mult_violations(T, idx):
    n = len(T)
    bad = 0
    for a in idx:
        for b in idx:
            k, sg = table_mul(T, a, b)
            for x in range(n):
                y, s1 = table_mul(T, b, x)
                z, s2 = table_mul(T, a, y)
                w, s3 = table_mul(T, k, x)
                if not (z == w and s1 * s2 == sg * s3):
                    bad += 1
                    break
    return bad


def left_nucleus_dim(T):
    """Dimension of {a : (a,x,y) = 0} - for signed monomial tables it is spanned by basis elements (checked)."""
    n = len(T)
    good = []
    for a in range(n):
        ok = True
        for x in range(n):
            ax, s1 = table_mul(T, a, x)
            for y in range(n):
                l, s2 = table_mul(T, ax, y)
                xy, s3 = table_mul(T, x, y)
                r, s4 = table_mul(T, a, xy)
                if not (l == r and s1 * s2 == s3 * s4):
                    ok = False
                    break
            if not ok:
                break
        if ok:
            good.append(a)
    return len(good)


def cd_span(units):
    os_ = sorted(set([0] + list(units)))
    return [p * 32 + q * 8 + o for p in range(2) for q in range(4) for o in os_]


def octonion_third(a, b):
    k, _ = table_mul(c.OT, a, b)
    return k
