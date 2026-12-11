"""Session 29 independent controls (T848 A_hol classification, T848.3-4 canonical monodromy, T849 fibre functionals, T851).

Independent of the Java implementation: octonions and the Dixon table are the Session 27 Python ones (own basis order and
Cayley-Dickson code), the SO(4) elements of G2 are built from quaternion pairs written here, g_u is built as the pair
(conj(t)^2, 1) instead of the Java projector formula, and the monodromy code walks dual graphs written from the definitions.
All arithmetic is exact (Fractions / integers).  Run: python3 tools/session29_controls.py
"""
from fractions import Fraction as Fr
from itertools import combinations, permutations, product
from collections import deque
import json
import session27_controls as s27

rank, nullspace, matmul = s27.rank, s27.nullspace, s27.matmul


# ---------------------------------------------------------------- octonions as 8-vectors (s27 basis: o<4 quaternion, o>=4 l-part)
def omul(x, y):
    out = [Fr(0)] * 8
    for a in range(8):
        if x[a] == 0:
            continue
        for b in range(8):
            if y[b] == 0:
                continue
            s, c = s27.oct_mul(a, b)
            out[c] += s * x[a] * y[b]
    return out


def qmul(p, q):
    a0, a1, a2, a3 = p
    b0, b1, b2, b3 = q
    return [a0 * b0 - a1 * b1 - a2 * b2 - a3 * b3, a0 * b1 + a1 * b0 + a2 * b3 - a3 * b2,
            a0 * b2 - a1 * b3 + a2 * b0 + a3 * b1, a0 * b3 + a1 * b2 - a2 * b1 + a3 * b0]


def qconj(p):
    return [p[0], -p[1], -p[2], -p[3]]


def qnorm(p):
    return sum(v * v for v in p)


def pair(p, q):
    """(a, b) -> (p a pbar, q b pbar)/N as an 8x8 matrix (columns = images of basis vectors)."""
    n = qnorm(p)
    assert n == qnorm(q)
    cols = []
    for c in range(8):
        e = [Fr(int(i == c)) for i in range(8)]
        a, b = e[:4], e[4:]
        a2 = [v / n for v in qmul(qmul(p, a), qconj(p))]
        b2 = [v / n for v in qmul(qmul(q, b), qconj(p))]
        cols.append(a2 + b2)
    return [[cols[c][r] for c in range(8)] for r in range(8)]


def apply(M, v):
    return [sum(M[i][k] * v[k] for k in range(len(v))) for i in range(len(M))]


def is_aut(M):
    E = [[Fr(int(i == c)) for i in range(8)] for c in range(8)]
    for a in range(8):
        for b in range(8):
            if apply(M, omul(E[a], E[b])) != omul(apply(M, E[a]), apply(M, E[b])):
                return False
    return True


def ident(n):
    return [[Fr(int(i == j)) for j in range(n)] for i in range(n)]


DER = None


def der():
    global DER
    if DER is None:
        DER = [[[Fr(v[i * 8 + j]) for j in range(8)] for i in range(8)] for v in s27.oct_derivations()]
    return DER


def comb(space, coeffs):
    n = len(space[0])
    return [[sum(c * X[i][j] for c, X in zip(coeffs, space)) for j in range(n)] for i in range(n)]


def centraliser(space, gens):
    """basis of {X in span(space) : g X g^-1 = X} computed as [X, g] = 0."""
    cols = []
    for X in space:
        col = []
        for g in gens:
            XG, GX = matmul(X, g), matmul(g, X)
            col += [XG[i][j] - GX[i][j] for i in range(8) for j in range(8)]
        cols.append(col)
    rows = [[cols[k][r] for k in range(len(space))] for r in range(len(cols[0]))]
    return [comb(space, v) for v in nullspace(rows, len(space))]


def fix_dim(gs):
    rows = []
    for g in gs:
        for i in range(8):
            rows.append([g[i][j] - Fr(int(i == j)) for j in range(8)])
    return 8 - rank(rows, 8)


def trace(g):
    return sum(g[i][i] for i in range(len(g)))


def closure(gens, cap=200):
    key = lambda M: tuple(tuple(r) for r in M)
    I = ident(len(gens[0]))
    seen = {key(I)}
    out = [I]
    i = 0
    while i < len(out):
        for g in gens:
            y = matmul(g, out[i])
            if key(y) not in seen:
                seen.add(key(y))
                out.append(y)
                assert len(out) <= cap
        i += 1
    return out


def nonabelian(space):
    return any(matmul(x, y) != matmul(y, x) for x in space for y in space)


def t848_g2():
    h = Fr(1, 2)
    t = [h, h, h, h]
    one = [Fr(1), Fr(0), Fr(0), Fr(0)]
    i = [Fr(0), Fr(1), Fr(0), Fr(0)]
    D = der()
    r = {}
    # frame-free: commutant of Der O on Q^8
    from session28_controls import commutant_basis
    r["commutant_DerO"] = len(commutant_basis(D, 8))
    # tensorial A4
    rt, rs = pair(t, t), pair(i, i)
    img = closure([rt, rs])
    r["tensorial"] = dict(aut=is_aut(rt) and is_aut(rs), order=len(img), fix=fix_dim([rt]), trace=str(trace(rt)),
                          c_t=len(centraliser(D, [rt])), c_img=len(centraliser(D, [rt, rs])))
    # spinorial 2T
    pt, pi = pair(t, one), pair(i, one)
    img2 = closure([pt, pi])
    p3 = matmul(pt, pt)
    r["spinor"] = dict(aut=is_aut(pt) and is_aut(pi), order=len(img2), fix3=fix_dim([p3]), trace3=str(trace(p3)),
                       c3=len(centraliser(D, [p3])), c_img=len(centraliser(D, [pt, pi])))
    # abelianisation: g_u = (conj(t)^2, 1)
    tb2 = qmul(qconj(t), qconj(t))
    g = pair(tb2, one)
    u = [Fr(0), Fr(1), Fr(1), Fr(1), Fr(0), Fr(0), Fr(0), Fr(0)]
    stab = [comb(D, v) for v in nullspace([[apply(X, u)[k] for X in D] for k in range(8)], 14)]
    cg = centraliser(D, [g])
    allv = [sum(X, []) for X in cg + stab]
    r["abelian"] = dict(aut=is_aut(g), order=len(closure([g])), fix=fix_dim([g]), trace=str(trace(g)), c=len(cg),
                        c_equals_stab_u=(len(cg) == len(stab) == rank(allv, 64)), g_fixes_u=(apply(g, u) == u))
    # (3,2) patch: tau = (n, n), n = j - k
    n = [Fr(0), Fr(0), Fr(1), Fr(-1)]
    tau = pair(n, n)
    c4 = centraliser(D, [g, tau])
    r["s3"] = dict(aut=is_aut(tau), tau2=(matmul(tau, tau) == ident(8)), inverts=(matmul(matmul(tau, g), tau) == matmul(g, g)),
                   tau_u=(apply(tau, u) == [-v for v in u]), order=len(closure([g, tau])), c=len(c4), nonabelian=nonabelian(c4))
    # T851: parallel antilinear structures on W
    Lu = [[omul(u, [Fr(int(k == c)) for k in range(8)])[rr] for c in range(8)] for rr in range(8)]
    n2 = Fr(3)
    Pl = [[Fr(int(a == 0 and b == 0)) + (u[a] * u[b] / n2) for b in range(8)] for a in range(8)]
    Pw = [[Fr(int(a == b)) - Pl[a][b] for b in range(8)] for a in range(8)]
    J = matmul(Lu, Pw)
    rows_lin, rows_anti = [], []
    for a in range(8):
        for c in range(8):
            r1 = [Fr(0)] * 64
            r2 = [Fr(0)] * 64
            r3 = [Fr(0)] * 64
            r4 = [Fr(0)] * 64
            for k in range(8):
                r1[k * 8 + c] += Pl[a][k]
                r2[a * 8 + k] += Pl[k][c]
                r3[a * 8 + k] += g[k][c]
                r3[k * 8 + c] -= g[a][k]
                r4[a * 8 + k] += J[k][c]
                r4[k * 8 + c] += J[a][k]
            rows_lin += [r1, r2, r3]
            rows_anti += [r1, r2, r3, r4]
    r["t851"] = dict(J2=(matmul(J, J) == [[-3 * v for v in row] for row in Pw]), J_commutes_g=(matmul(J, g) == matmul(g, J)),
                     parallel_linear=64 - rank(rows_lin, 64), parallel_antilinear=64 - rank(rows_anti, 64))
    # T848.2 fold-address soldering: n = l (coordinate 4); stabiliser in Der O, slice rotations about n, Schur scalars of SO(4)
    e4 = [Fr(int(k == 4)) for k in range(8)]
    stab_n = [comb(D, v) for v in nullspace([[apply(X, e4)[k] for X in D] for k in range(8)], 14)]
    from session28_controls import commutant_basis
    so4 = [pt, pi, pair(one, t), pair(one, i)]
    r["soldering"] = dict(stab_n=len(stab_n), slice_rotations_fix_n=(apply(rt, e4) == e4 and apply(rs, e4) == e4),
                          chiral_fixes_n=(apply(pt, e4) == e4), a4_commutant_in_stab=len(centraliser(stab_n, [rt, rs])) if stab_n else 0,
                          so4_schur_scalars=len(commutant_basis(so4, 8)),
                          alpha_is_pair_1_minus1=(pair(one, [-v for v in one]) == [[Fr(int(a == b)) * (1 if a < 4 else -1) for b in range(8)] for a in range(8)]))
    return r


def inverted_three_cycles():
    """For the local permutation groups: is some 3-cycle conjugate to its inverse inside the group, and |G^ab|."""
    def sign(p):
        s, seen = 1, set()
        for i in range(len(p)):
            if i in seen:
                continue
            j, L = i, 0
            while j not in seen:
                seen.add(j)
                j = p[j]
                L += 1
            s *= (-1) ** (L - 1)
        return s
    out = {}
    S5 = list(permutations(range(5)))
    groups = {"S5": S5, "A5": [p for p in S5 if sign(p) == 1],
              "S4_apex": [p for p in S5 if p[4] == 4], "A4_apex": [p for p in S5 if p[4] == 4 and sign(p) == 1],
              "S3xS2_even": [p for p in S5 if set(p[:3]) == {0, 1, 2} and sign(p) == 1]}
    c = (1, 2, 0, 3, 4)
    for k, G in groups.items():
        ci = _inv(c)
        inv = any(_compose(_compose(x, c), _inv(x)) == ci for x in G)
        D = _close(list({_compose(_compose(a, b), _compose(_inv(a), _inv(b))) for a in G for b in G}), 5)
        out[k] = dict(order=len(G), three_cycle_inverted=inv, abelianisation=len(G) // len(D))
    return out


# ---------------------------------------------------------------- canonical monodromy
def _compose(p, q):
    return tuple(p[q[i]] for i in range(len(q)))


def _inv(p):
    r = [0] * len(p)
    for i, v in enumerate(p):
        r[v] = i
    return tuple(r)


def _close(gens, n):
    idp = tuple(range(n))
    G = {idp}
    fr = [idp]
    while fr:
        nf = []
        for x in fr:
            for g in gens:
                y = _compose(g, x)
                if y not in G:
                    G.add(y)
                    nf.append(y)
        fr = nf
    return G


def monodromy(simps):
    simps = [tuple(s) for s in simps]
    n = len(simps[0])
    facets = {}
    for a, s in enumerate(simps):
        for v in s:
            facets.setdefault(frozenset(s) - {v}, []).append(a)
    adj = {a: [] for a in range(len(simps))}
    for f, l in facets.items():
        assert len(l) <= 2
        if len(l) == 2:
            a, b = l
            adj[a].append((b, f))
            adj[b].append((a, f))

    def trans(frame, b, f):
        opp = list(set(simps[b]) - f)[0]
        return tuple(opp if v not in f else v for v in frame)
    frames = {0: simps[0]}
    dq = deque([0])
    while dq:
        a = dq.popleft()
        for b, f in adj[a]:
            if b not in frames:
                frames[b] = trans(frames[a], b, f)
                dq.append(b)
    gens = set()
    for a in adj:
        for b, f in adj[a]:
            nb = trans(frames[a], b, f)
            pos = {v: i for i, v in enumerate(frames[b])}
            gens.add(tuple(pos[v] for v in nb))
    G = _close(list(gens), n)
    transp = [g for g in G if sum(1 for i in range(n) if g[i] != i) == 2]
    D = _close(list({_compose(_compose(a, b), _compose(_inv(a), _inv(b))) for a in G for b in G}), n)
    order3 = any(_compose(g, _compose(g, g)) == tuple(range(n)) and g != tuple(range(n)) for g in G)
    hinge = {}
    for s in simps:
        for c in combinations(s, n - 2):
            hinge.setdefault(frozenset(c), 0)
            hinge[frozenset(c)] += 1
    odd = sum(1 for v in hinge.values() if v % 2 == 1)
    verts = {v for s in simps for v in s}
    faces = set()
    for s in simps:
        for k in range(1, n + 1):
            for c in combinations(sorted(s), k):
                faces.add(c)
    chi = sum((-1) ** (len(c) - 1) for c in faces)
    return dict(order=len(G), transpositions=len(transp), generated_by_transpositions=(len(_close(transp, n)) == len(G)),
                abelianisation=len(G) // len(D), has_order3=order3, odd_hinges=odd, vertices=len(verts), euler=chi)


def boundary_simplex(n):
    return [tuple(c) for c in combinations(range(n + 2), n + 1)]


def kuhn(d, L):
    out = set()
    for x in product(range(L), repeat=d):
        for pi in permutations(range(d)):
            cur = list(x)
            vs = [tuple(c % L for c in cur)]
            for k in pi:
                cur[k] += 1
                vs.append(tuple(c % L for c in cur))
            out.add(tuple(sorted(sum(c * L ** i for i, c in enumerate(v)) for v in vs)))
    return sorted(out)


MOBIUS7 = [tuple(sorted((i % 7, (i + 1) % 7, (i + 3) % 7))) for i in range(7)] + [tuple(sorted((i % 7, (i + 2) % 7, (i + 3) % 7))) for i in range(7)]
OCTAHEDRON = [(a, b, c) for a in (0, 1) for b in (2, 3) for c in (4, 5)]
CROSS5 = [tuple(2 * i + s[i] for i in range(5)) for s in product((0, 1), repeat=5)]


# ---------------------------------------------------------------- fibre functionals
def table_oct():
    return [[s27.oct_mul(a, b) for b in range(8)] for a in range(8)]


def assoc_density(T):
    n = len(T)
    s = 0
    for a in range(n):
        for b in range(n):
            sab, kab = T[a][b]
            for c in range(n):
                sl, l = T[kab][c]
                sbc, kbc = T[b][c]
                sr, r = T[a][kbc]
                if l != r:
                    s += 2
                elif sab * sl != sbc * sr:
                    s += 4
    return Fr(s, n ** 3)


def comm_density(T):
    n = len(T)
    s = 0
    for a in range(n):
        for b in range(n):
            (s1, k1), (s2, k2) = T[a][b], T[b][a]
            if k1 != k2:
                s += 2
            elif s1 != s2:
                s += 4
    return Fr(s, n ** 2)


def t849():
    O = table_oct()
    H = [[O[a][b] for b in range(4)] for a in range(4)]
    D = s27.T
    even = [x for x in range(128) if s27.BASIS[x][0] == 0]
    pos = {x: i for i, x in enumerate(even)}
    CHO = [[(D[x][y][0], pos[D[x][y][1]]) for y in even] for x in even]
    return {k: (str(assoc_density(T)), str(comm_density(T))) for k, T in (("H", H), ("O", O), ("CHO", CHO), ("Dixon", D))}


def run():
    out = {"t848_g2": t848_g2()}
    cx = {"dS2": boundary_simplex(2), "octahedron": OCTAHEDRON, "mobius7": MOBIUS7, "dDelta5_S4": boundary_simplex(4), "cross5_S4": CROSS5,
          "kuhn2_3": kuhn(2, 3), "kuhn2_4": kuhn(2, 4), "kuhn3_3": kuhn(3, 3), "kuhn4_3": kuhn(4, 3)}
    out["t848_monodromy"] = {k: monodromy(v) for k, v in cx.items()}
    out["t849"] = t849()
    out["t848_permutation_groups"] = inverted_three_cycles()
    return out


if __name__ == "__main__":
    print(json.dumps(run(), indent=1, default=str))
