"""Session 27 independent controls (T785.2, T786, T789, T790, T820).

Independent of the Java implementation: own Cayley-Dickson octonions, own quaternion and Z2 crossed-product
basis multiplication (from the defining formula (a+bU)(c+dU)=(ac+b alpha(d))+(ad+b alpha(c))U), own simplicial
complexes and exact Q(i) inertia, own exterior-algebra permutation action.  Exact arithmetic (int, Fraction) except
the T786 control, which is explicitly NUMERICAL.  Run: python3 tools/session27_controls.py
"""
from fractions import Fraction as Fr
from itertools import permutations
import json

# ---------------------------------------------------------------- octonions (Cayley-Dickson over H)
_q = [[(1, 0), (1, 1), (1, 2), (1, 3)], [(1, 1), (-1, 0), (1, 3), (-1, 2)],
      [(1, 2), (-1, 3), (-1, 0), (1, 1)], [(1, 3), (1, 2), (-1, 1), (-1, 0)]]
QT = {(a, b): _q[a][b] for a in range(4) for b in range(4)}


def qconj_sign(a):
    return 1 if a == 0 else -1


def oct_mul(a, b):
    """Basis o=0..7; o<4 quaternion part, o>=4 is (o-4)*l. Cayley-Dickson (p,q)(r,s)=(pr - s* q, s p + q r*)."""
    pa, la = a % 4, a >= 4
    pb, lb = b % 4, b >= 4
    if not la and not lb:
        return QT[pa, pb]
    if not la and lb:                      # p (s l) = (s p) l
        s, c = QT[pb, pa]
        return s, c + 4
    if la and not lb:                      # (q l) r = (q r*) l
        s, c = QT[pa, pb]
        return s * qconj_sign(pb), c + 4
    s, c = QT[pb, pa]                      # (q l)(s l) = - s* q
    return -s * qconj_sign(pb), c


def alpha_sign(o):
    return -1 if o >= 4 else 1


# ---------------------------------------------------------------- Dixon real basis (blk, q, o, p)
def idx(b, q, o, p):
    return ((b * 4 + q) * 8 + o) * 2 + p


BASIS = [(b, q, o, p) for b in range(2) for q in range(4) for o in range(8) for p in range(2)]
N = 128


def dmul(x, y):
    """Product of real basis elements -> (sign, index): C central, H (x) O coefficientwise, Z2 crossed product."""
    b1, q1, o1, p1 = BASIS[x]
    b2, q2, o2, p2 = BASIS[y]
    sq, q = QT[q1, q2]
    so, o = oct_mul(o1, o2)
    s = sq * so
    if b1 == 1:                            # (bU) c = b alpha(c) U ; (bU)(dU) = b alpha(d)
        s *= alpha_sign(o2)
    p = p1 + p2
    if p == 2:
        s, p = -s, 0
    return s, idx(b1 ^ b2, q, o, p)


T = [[dmul(x, y) for y in range(N)] for x in range(N)]


def nucleus():
    ln, mn, rn = [True] * N, [True] * N, [True] * N
    for a in range(N):
        Ta = T[a]
        for b in range(N):
            s1, ab = Ta[b]
            Tab, Tb = T[ab], T[b]
            for c in range(N):
                s2, l = Tab[c]
                t1, bc = Tb[c]
                t2, r = Ta[bc]
                if l != r or s1 * s2 != t1 * t2:
                    ln[a] = mn[b] = rn[c] = False
    nuc = [a for a in range(N) if ln[a] and mn[a] and rn[a]]
    centre = [a for a in nuc if all(T[a][b] == T[b][a] for b in range(N))]
    return sum(ln), sum(mn), sum(rn), nuc, centre


# ---------------------------------------------------------------- exact linear algebra
def _reduce(rows, ncols):
    m = [list(map(Fr, r)) for r in rows]
    pivs, rk = [], 0
    for c in range(ncols):
        piv = next((i for i in range(rk, len(m)) if m[i][c] != 0), None)
        if piv is None:
            continue
        m[rk], m[piv] = m[piv], m[rk]
        pv = m[rk][c]
        m[rk] = [v / pv for v in m[rk]]
        for i in range(len(m)):
            if i != rk and m[i][c] != 0:
                f = m[i][c]
                mi, mr = m[i], m[rk]
                for k in range(c, ncols):
                    if mr[k] != 0:
                        mi[k] -= f * mr[k]
        pivs.append(c)
        rk += 1
    return m, pivs


def rank(rows, ncols):
    return len(_reduce(rows, ncols)[1])


def nullspace(rows, n):
    m, pivs = _reduce(rows, n)
    basis = []
    for f in [c for c in range(n) if c not in pivs]:
        v = [Fr(0)] * n
        v[f] = Fr(1)
        for i, c in enumerate(pivs):
            v[c] = -m[i][f]
        basis.append(v)
    return basis


def matmul(A, B):
    k, m = len(B), len(B[0])
    return [[sum(A[i][t] * B[t][j] for t in range(k) if A[i][t] != 0) for j in range(m)] for i in range(len(A))]


def commutant_dim(gens, n):
    rows = []
    for g in gens:
        for i in range(n):
            for j in range(n):
                r = [0] * (n * n)
                for k in range(n):
                    r[i * n + k] += g[k][j]
                    r[k * n + j] -= g[i][k]
                rows.append(r)
    return n * n - rank(rows, n * n)


# ---------------------------------------------------------------- octonion derivations, colour su(3)_u
def oct_derivations():
    rows = []
    for x in range(8):
        for y in range(8):
            s, z = oct_mul(x, y)
            for out in range(8):
                r = [0] * 64                       # unknown D[out][in] at out*8+in
                r[out * 8 + z] += s                # D(xy)
                for w in range(8):                 # - D(x) y
                    sw, zz = oct_mul(w, y)
                    if zz == out:
                        r[w * 8 + x] -= sw
                for w in range(8):                 # - x D(y)
                    sw, zz = oct_mul(x, w)
                    if zz == out:
                        r[w * 8 + y] -= sw
                rows.append(r)
    return nullspace(rows, 64)


def colour_su3(u=7):
    der = oct_derivations()
    coeffs = nullspace([[d[o * 8 + u] for d in der] for o in range(8)], len(der))
    mats = [[[sum(c[k] * der[k][o2 * 8 + o] for k in range(len(der))) for o in range(8)] for o2 in range(8)] for c in coeffs]
    return len(der), mats


# ---------------------------------------------------------------- T789
def sign_map(mode):
    """0 kappa; 1 native * (alpha on U block); 2 *_-; 3 Y1 = kappa o coefficientwise conj; 4 Y3 = Y1 o theta."""
    s = []
    for (b, q, o, p) in BASIS:
        v = -1 if p == 1 else 1
        if mode >= 1:
            if q != 0:
                v = -v
            if o != 0:
                v = -v
        if mode in (1, 2) and b == 1 and o >= 4:
            v = -v
        if mode in (2, 4) and b == 1:
            v = -v
        s.append(v)
    return s


def right(x):
    return [T[j][x] for j in range(N)]


def conj_perm(sg, f):
    return [(sg[j] * f[j][0] * sg[f[j][1]], f[j][1]) for j in range(N)]


def compose(f, g):
    out = []
    for j in range(N):
        s, k = g[j]
        t, l = f[k]
        out.append((s * t, l))
    return out


def t789(u=7):
    dl, dm, dr, nuc, centre = nucleus()
    res = {"nucleus": [dl, dm, dr, len(nuc)], "centre": len(centre)}
    U, I = idx(1, 0, 0, 0), idx(0, 0, 0, 1)
    res["U_in_nucleus"] = U in nuc
    nder, su3 = colour_su3(u)
    res["dim_Der_O"] = nder
    res["dim_su3_u"] = len(su3)
    links = {(o, o2) for d in su3 for o in range(8) for o2 in range(8) if d[o2][o] != 0}
    rU = right(U)
    Li = [T[I][j] for j in range(N)]
    rN = [right(n) for n in nuc]
    rows = {}
    for mode in range(5):
        sg = sign_map(mode)
        anti = all(T[a][b][1] == T[b][a][1] and sg[T[a][b][1]] * T[a][b][0] == sg[a] * sg[b] * T[b][a][0]
                   for a in range(N) for b in range(N))
        auto = all(sg[T[a][b][1]] * T[a][b][0] == sg[a] * sg[b] * T[a][b][0] for a in range(N) for b in range(N))
        antilin = conj_perm(sg, Li) == [(-s, k) for s, k in Li]
        colour = all(sg[idx(b, q, o, p)] == sg[idx(b, q, o2, p)]
                     for (o, o2) in links for b in range(2) for q in range(4) for p in range(2))
        y = conj_perm(sg, rU)
        sgn = 1 if y == rU else (-1 if y == [(-s, k) for s, k in rU] else 0)
        oz = all(compose(x, conj_perm(sg, z)) == compose(conj_perm(sg, z), x) for x in rN for z in rN)
        rows[mode] = [anti, auto, antilin, colour, sgn, oz]
    res["candidates"] = rows
    # chirality-projector lemma on the nucleus subspace: odd D with [[D,P+],J P+ J^-1]=0 vanish
    nd = len(nuc)
    pos = {a: i for i, a in enumerate(nuc)}
    G = [[0] * nd for _ in range(nd)]
    for j, a in enumerate(nuc):
        s, k = rU[a]
        G[pos[k]][j] = s
    P = [[Fr(int(i == j) + G[i][j], 2) for j in range(nd)] for i in range(nd)]
    y3 = sign_map(4)
    Y = [[y3[nuc[i]] if i == j else 0 for j in range(nd)] for i in range(nd)]
    PJ = matmul(matmul(Y, P), Y)
    M = [[Fr(int(i == j) - G[i][j], 2) for j in range(nd)] for i in range(nd)]
    nn = nd * nd
    eqs = []
    for i in range(nd):
        for j in range(nd):
            r = [0] * nn
            for k in range(nd):
                r[i * nd + k] += G[k][j]
                r[k * nd + j] += G[i][k]
            eqs.append(r)
    odd = nn - rank(eqs, nn)
    PPJ, PJP = matmul(P, PJ), matmul(PJ, P)
    for i in range(nd):
        for j in range(nd):
            eqs.append([int(i == k) * PPJ[l][j] - P[i][k] * PJ[l][j] - PJ[i][k] * P[l][j] + PJP[i][k] * int(l == j)
                        for k in range(nd) for l in range(nd)])
    fo = nn - rank(eqs, nn)
    res["lemma"] = {"odd": odd, "first_order_odd": fo, "JPJ_is_Pminus": PJ == M}
    return res


# ---------------------------------------------------------------- T790 (reduced (blk, o) factor)
def t790(u=7):
    yc = [idx(b, 0, o, 0) for b in range(2) for o in range(8)]
    pos = {a: i for i, a in enumerate(yc)}

    def red(f):
        m = [[0] * 16 for _ in range(16)]
        for j, a in enumerate(yc):
            s, k = f[a]
            m[pos[k]][j] = s
        return m
    ru, rU = red(right(idx(0, 0, u, 0))), red(right(idx(1, 0, 0, 0)))
    al = [[(alpha_sign(i % 8) if i == j else 0) for j in range(16)] for i in range(16)]
    a = matmul(al, rU)
    plus = 16 - rank([[a[i][j] - int(i == j) for j in range(16)] for i in range(16)], 16)
    minus = 16 - rank([[a[i][j] + int(i == j) for j in range(16)] for i in range(16)], 16)
    return {"C": commutant_dim([ru, rU], 16), "C_alpha": commutant_dim([ru, rU, al], 16), "k": [plus // 2, minus // 2]}


# ---------------------------------------------------------------- T785.2 exact Q(i) inertia
class G:
    __slots__ = ("r", "i")

    def __init__(s, r, i=0):
        s.r, s.i = Fr(r), Fr(i)

    def __add__(s, o):
        return G(s.r + o.r, s.i + o.i)

    def __sub__(s, o):
        return G(s.r - o.r, s.i - o.i)

    def __mul__(s, o):
        return G(s.r * o.r - s.i * o.i, s.r * o.i + s.i * o.r)

    def conj(s):
        return G(s.r, -s.i)

    def zero(s):
        return s.r == 0 and s.i == 0


def unit(seed, k, rough):
    """The link assignment (input definition, same deterministic generator as the Java certificate)."""
    x = seed * 1000003 + k * 7919 + 12345
    for _ in range(3):
        x = (1103515245 * x + 12345) & 0x7fffffff
    py = [(3, 4, 5), (5, 12, 13), (8, 15, 17), (7, 24, 25), (20, 21, 29)]
    if rough >= 2:
        c = (x >> 8) % 3
        if c == 0:
            return G(1)
        r = rough
        return G(Fr(r * r - 1, r * r + 1), Fr(2 * r if c == 1 else -2 * r, r * r + 1))
    a, b, cc = py[(x >> 8) % 5]
    z = G(Fr(a, cc), Fr(b, cc))
    return [z, z.conj(), z * G(0, 1), G(-z.r, -z.i)][(x >> 4) % 4]


def surface(kind):
    tris = []
    if kind == 0:
        V = 6
        for top in (4, 5):
            for k in range(4):
                tris.append(tuple(sorted((top, k, (k + 1) % 4))))
    else:
        L = 3 if kind == 1 else 4
        V = L * L
        for x in range(L):
            for y in range(L):
                a, b = x * L + y, ((x + 1) % L) * L + y
                c, d = ((x + 1) % L) * L + (y + 1) % L, x * L + (y + 1) % L
                tris.append(tuple(sorted((a, b, c))))
                tris.append(tuple(sorted((a, c, d))))
    return V, tris


def inertia(H):
    n = len(H)
    h = [row[:] for row in H]
    done = [False] * n
    pos = neg = zer = 0
    for _ in range(n):
        p = next((i for i in range(n) if not done[i] and h[i][i].r != 0), None)
        if p is None:
            pair = next(((a, b) for a in range(n) if not done[a] for b in range(n)
                         if not done[b] and b != a and not h[a][b].zero()), None)
            if pair is None:
                zer += sum(1 for i in range(n) if not done[i])
                break
            a, b = pair
            lam = G(1) if h[a][b].r != 0 else G(0, 1)
            for k in range(n):
                h[a][k] = h[a][k] + lam.conj() * h[b][k]
            for k in range(n):
                h[k][a] = h[k][a] + h[k][b] * lam
            p = a
        d = h[p][p].r
        pos += d > 0
        neg += d < 0
        done[p] = True
        col = [G(h[i][p].r / d, h[i][p].i / d) for i in range(n)]
        for i in range(n):
            if not done[i] and not col[i].zero():
                for k in range(n):
                    if not done[k] and not h[p][k].zero():
                        h[i][k] = h[i][k] - col[i] * h[p][k]
    return pos, neg, zer


def euler_overlap_index(kind, seed, rough, mass, wilson):
    V, tris = surface(kind)
    edges = sorted({(t[i], t[j]) for t in tris for i in range(3) for j in range(i + 1, 3)})
    link = {e: (G(1) if rough == -1 else unit(seed, k, rough)) for k, e in enumerate(edges)}
    nE, nF = len(edges), len(tris)
    n = V + nE + nF
    eix = {e: i for i, e in enumerate(edges)}
    d = [[G(0) for _ in range(n)] for _ in range(n)]
    for i, (a, b) in enumerate(edges):
        d[V + i][b] = d[V + i][b] + link[(a, b)]
        d[V + i][a] = d[V + i][a] - G(1)
    for f, (a, b, c) in enumerate(tris):
        r = V + nE + f
        d[r][V + eix[(b, c)]] = d[r][V + eix[(b, c)]] + link[(a, b)]
        d[r][V + eix[(a, c)]] = d[r][V + eix[(a, c)]] - G(1)
        d[r][V + eix[(a, b)]] = d[r][V + eix[(a, b)]] + G(1)

    def mm(A, B):
        out = [[G(0) for _ in range(n)] for _ in range(n)]
        for i in range(n):
            for k in range(n):
                if A[i][k].zero():
                    continue
                for j in range(n):
                    if not B[k][j].zero():
                        out[i][j] = out[i][j] + A[i][k] * B[k][j]
        return out
    ds = [[d[j][i].conj() for j in range(n)] for i in range(n)]
    D = [[d[i][j] + ds[i][j] for j in range(n)] for i in range(n)]
    if wilson == 0:
        W = mm(D, D)
    else:
        A1, A2 = mm(ds, d), mm(d, ds)
        W = [[A1[i][j] + A2[i][j] for j in range(n)] for i in range(n)]
    WD, DW = mm(W, D), mm(D, W)
    commutes = all((WD[i][j] - DW[i][j]).zero() for i in range(n) for j in range(n))
    H = []
    for i in range(n):
        g = 1 if (i < V or i >= V + nE) else -1
        row = []
        for j in range(n):
            x = G(0, 1) * D[i][j] + W[i][j]
            if i == j:
                x = x - G(mass)
            row.append(x if g == 1 else G(-x.r, -x.i))
        H.append(row)
    p, m, z = inertia(H)
    chi = V - nE + nF
    return {"index": (Fr(chi - (p - m), 2) if z == 0 else None), "chi": chi, "n0": z, "W_commutes_with_D": commutes}


# ---------------------------------------------------------------- T820
def gram(kind, v, t2):
    sl = [0, 0, 0, 0, 1] if kind == 41 else [0, 0, 0, 1, 1]
    o = [w for w in range(5) if w != v]

    def L(a, b):
        return Fr(1) if sl[a] == sl[b] else Fr(t2)
    g = [[(L(v, o[a]) + L(v, o[b]) - (0 if a == b else L(o[a], o[b]))) / 2 for b in range(4)] for a in range(4)]
    return g, sl, o


def t820(kind, v, t2=-1):
    g, sl, o = gram(kind, v, t2)
    aut = [p for p in permutations(range(4))
           if all(sl[o[p[a]]] == sl[o[a]] for a in range(4)) and all(g[p[a]][p[b]] == g[a][b] for a in range(4) for b in range(4))]
    rows = []
    for p in aut:
        for a in range(4):
            r = [0] * 4
            r[p[a]] += 1
            r[a] -= 1
            rows.append(r)
    inv = 4 - rank(rows, 4)
    lam = []
    for k in range(5):
        subs = [s for s in range(16) if bin(s).count("1") == k]
        rr = []
        for p in aut:
            for si, s in enumerate(subs):
                el = [p[a] for a in range(4) if s >> a & 1]
                sgn = 1
                for i in range(len(el)):
                    for j in range(i + 1, len(el)):
                        if el[i] > el[j]:
                            sgn = -sgn
                img = sum(1 << x for x in el)
                r = [0] * len(subs)
                r[subs.index(img)] += sgn
                r[si] -= 1
                rr.append(r)
        lam.append(len(subs) - rank(rr, len(subs)))
    gww = sum(g[a][b] for a in range(4) for b in range(4)) if inv == 1 else None
    return {"order": len(aut), "invariant_vectors": inv, "lambda_invariants": lam, "G(w,w)": gww}


# ---------------------------------------------------------------- T786 (NUMERICAL only)
def t786_checkerboard(phis=(0.01, 0.1, 0.4)):
    import numpy as np
    sx = np.array([[0, 1], [1, 0]], complex)
    sy = np.array([[0, -1j], [1j, 0]], complex)
    out = []
    for phi in phis:
        L = 2
        th = np.zeros((2, L, L))
        th[0, 0, 0] = phi / 2
        th[0, 1, 1] = phi / 2
        Nn = L * L
        Tx = np.zeros((Nn, Nn), complex)
        Ty = np.zeros((Nn, Nn), complex)
        for y in range(L):
            for x in range(L):
                i = y * L + x
                Tx[y * L + (x + 1) % L, i] += np.exp(1j * th[0, y, x])
                Ty[((y + 1) % L) * L + x, i] += np.exp(1j * th[1, y, x])
        a1 = np.eye(Nn) - (Tx + Tx.conj().T) / 2
        s1 = (Tx - Tx.conj().T) / 2j
        a2 = np.eye(Nn) - (Ty + Ty.conj().T) / 2
        s2 = (Ty - Ty.conj().T) / 2j
        X = (-np.eye(2 * Nn) + np.kron(np.eye(2), a1) + 1j * np.kron(sx, s1) + np.kron(np.eye(2), a2) + 1j * np.kron(sy, s2))
        lam = np.linalg.eigvalsh(X.conj().T @ X).min()
        eps = max(abs(1 - np.exp(1j * (th[0, y, x] + th[1, y, (x + 1) % L] - th[0, (y + 1) % L, x] - th[1, y, x])))
                  for y in range(L) for x in range(L))
        out.append((phi, float((1 - lam) / eps)))
    return out


if __name__ == "__main__":
    report = {"T789": t789(), "T790": t790(),
              "T785": {str(c): euler_overlap_index(*c) for c in
                       [(0, 3, 7, Fr(3, 2), 1), (0, 3, 0, Fr(3, 2), 1), (0, 3, 0, Fr(3, 2), 0), (0, 3, -1, Fr(3, 2), 1)]},
              "T820": {"41/4": t820(41, 4), "41/0": t820(41, 0), "32/0": t820(32, 0)},
              "T786_numerical": t786_checkerboard()}
    print(json.dumps(report, default=str, indent=1))


# ---------------------------------------------------------------- T789.5 (Lambda (x) N, KO exact; first order NUMERICAL)
def _ext_ops(g):
    eps = []
    for a in range(4):
        m = [[Fr(0)] * 16 for _ in range(16)]
        for s in range(16):
            if not s >> a & 1:
                m[s | 1 << a][s] = Fr(1 if bin(s & ((1 << a) - 1)).count("1") % 2 == 0 else -1)
        eps.append(m)
    deg = [[Fr((-1) ** bin(i).count("1")) if i == j else Fr(0) for j in range(16)] for i in range(16)]
    r = []
    for a in range(4):
        iota = [[sum(g[a][b] * eps[b][j][i] for b in range(4)) for j in range(16)] for i in range(16)]
        r.append(matmul([[eps[a][i][j] - iota[i][j] for j in range(16)] for i in range(16)], deg))
    w = [[Fr(0)] * 16 for _ in range(16)]
    for p in permutations(range(4)):
        sg = 1
        for i in range(4):
            for j in range(i + 1, 4):
                if p[i] > p[j]:
                    sg = -sg
        m = matmul(matmul(matmul(r[p[0]], r[p[1]]), r[p[2]]), r[p[3]])
        w = [[w[i][j] + Fr(sg, 24) * m[i][j] for j in range(16)] for i in range(16)]
    return r, w


def t789_lambda(seed=1):
    """Apex (4,1) vertex with t^2=-13/8 (det G=-1, so Gamma_T=omega_R (x) i needs no normalisation) and spacelike s=e0-e1
    (G(s,s)=1). Reduced carrier Lambda (x) N (N = nucleus, 16 real). Returns exact KO facts and the NUMERICAL first-order residual."""
    import numpy as np
    g, _, _ = gram(41, 4, Fr(-13, 8))
    r, w = _ext_ops(g)
    rs = [[r[0][i][j] - r[1][i][j] for j in range(16)] for i in range(16)]
    gss = g[0][0] + g[1][1] - 2 * g[0][1]
    _, _, _, nuc, _ = nucleus()
    pos = {a: i for i, a in enumerate(nuc)}

    def onN(f):
        m = np.zeros((16, 16))
        for j, a in enumerate(nuc):
            s, k = f[a]
            m[pos[k], j] = s
        return m
    Li = onN([T[idx(0, 0, 0, 1)][j] for j in range(N)])
    RU = onN(right(idx(1, 0, 0, 0)))
    y3 = sign_map(4)
    Y = np.diag([float(y3[a]) for a in nuc])
    F = lambda M: np.array([[float(x) for x in row] for row in M])
    W, RS = F(w), F(rs)
    I16, I256 = np.eye(16), np.eye(256)
    GT = np.kron(W, Li)
    Gam = GT @ np.kron(I16, RU)
    J = np.kron(RS, Y)
    exact = {"G(s,s)": str(gss), "omega_R^2": str(matmul(w, w)[0][0]),
             "rs^2=G(s,s)": matmul(rs, rs) == [[gss if i == j else 0 for j in range(16)] for i in range(16)],
             "rs_anticommutes_omega": all(x + y == 0 for a, b in zip(matmul(rs, w), matmul(w, rs)) for x, y in zip(a, b))}
    PTp, PTm = (I256 + GT) / 2, (I256 - GT) / 2
    Pp = np.kron(I16, (I16 + RU) / 2)

    def Rred(q, sgn):      # R(h P_sgn) on N for quaternion unit h=q (and complex unit when q=-1)
        h = idx(0, 0, 0, 1) if q == -1 else idx(0, q, 0, 0)
        hu = T[h][idx(1, 0, 0, 0)]
        A = onN(right(h)) + sgn * hu[0] * onN(right(hu[1]))
        return np.kron(I16, A / 2)
    weak = [PTp @ Rred(q, 1) for q in range(4)]
    hyp = [PTm @ Rred(0, 1), PTm @ Rred(-1, 1)]
    anti = [Rred(0, -1), Rred(-1, -1)]
    A = weak + hyp + anti
    Ao = [J @ x @ J for x in A]
    cm = lambda x, y: x @ y - y @ x
    rng = np.random.default_rng(seed)
    X = rng.integers(-2, 3, (256, 256)).astype(float)
    Ii = np.kron(I16, Li)
    Dp = Pp @ X @ Pp
    Dp = (Dp - Gam @ Dp @ Gam) / 2
    Dp = (Dp - Ii @ Dp @ Ii) / 2
    DF = Dp + J @ Dp @ J
    num = {"Gamma^2=1": bool(np.allclose(Gam @ Gam, I256)), "J^2=+1": bool(np.allclose(J @ J, I256)),
           "JGamma=-GammaJ": bool(np.allclose(J @ Gam, -Gam @ J)),
           "order_zero_max": float(max(np.abs(cm(x, y)).max() for x in A for y in Ao)),
           "weak_in_Gamma_plus": bool(all(np.allclose(x @ (I256 - Gam), 0) and np.allclose((I256 - Gam) @ x, 0) for x in weak)),
           "DF_norm": float(np.abs(DF).max()), "DF_odd": bool(np.allclose(DF @ Gam, -Gam @ DF)), "JD=DJ": bool(np.allclose(J @ DF, DF @ J)),
           "first_order_max": float(max(np.abs(cm(cm(DF, x), y)).max() for x in A for y in Ao))}
    # the same with a NON complex-linear D_F fails first order (C-linearity is necessary)
    Dq = Pp @ X @ Pp
    Dq = (Dq - Gam @ Dq @ Gam) / 2
    DFq = Dq + J @ Dq @ J
    num["first_order_max_nonlinear_D"] = float(max(np.abs(cm(cm(DFq, x), y)).max() for x in A for y in Ao))
    return {"exact": exact, "numerical": num}
