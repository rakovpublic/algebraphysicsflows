"""Session 28 independent controls (T790 repair, T789.5 exact first-order lemma, T826, T836-T839, T842, T834, T828).

Independent of the Java implementation: the Dixon/octonion tables, Lambda-factor operators and exact rank routines
are the Session 27 Python ones (own Cayley-Dickson convention, Fractions); the holonomy, fold, causal-set and
polyomino computations below are written from their definitions.  Exact arithmetic except t828_numerical, which is
explicitly NUMERICAL.  Run: python3 tools/session28_controls.py
"""
from fractions import Fraction as Fr
from itertools import permutations
import json
import session27_controls as s27

rank, nullspace, matmul = s27.rank, s27.nullspace, s27.matmul


def ident(n):
    return [[Fr(int(i == j)) for j in range(n)] for i in range(n)]


def sub(A, B):
    return [[a - b for a, b in zip(r, s)] for r, s in zip(A, B)]


def add(A, B):
    return [[a + b for a, b in zip(r, s)] for r, s in zip(A, B)]


def scal(c, A):
    return [[c * a for a in r] for r in A]


def comm(A, B):
    return sub(matmul(A, B), matmul(B, A))


def is_zero(A):
    return all(v == 0 for r in A for v in r)


def commutant_basis(gens, n):
    rows = []
    for g in gens:
        for i in range(n):
            for j in range(n):
                row = [Fr(0)] * (n * n)
                for k in range(n):
                    row[i * n + k] += g[k][j]
                    row[k * n + j] -= g[i][k]
                rows.append(row)
    return [[[v[i * n + j] for j in range(n)] for i in range(n)] for v in nullspace(rows, n * n)]


def within(space, others):
    """dim of {x in span(space) : [x, y] = 0 for y in others}."""
    if not space:
        return 0
    n = len(space[0])
    cols = []
    for x in space:
        col = []
        for y in others:
            col += [v for r in comm(x, y) for v in r]
        cols.append(col)
    rows = [[cols[c][r] for c in range(len(space))] for r in range(len(cols[0]))]
    return len(space) - rank(rows, len(space))


# ---------------------------------------------------------------- T790 repair: every degree, own tables
def t790_window(u=7, mode=1, K=3):
    yc = [s27.idx(b, 0, o, 0) for b in range(2) for o in range(8)]
    pos = {a: i for i, a in enumerate(yc)}

    def red(f):
        m = [[Fr(0)] * 16 for _ in range(16)]
        for j, a in enumerate(yc):
            s, k = f[a]
            m[pos[k]][j] = Fr(s)
        return m

    def sigma_sign(i):
        b, q, o, p = s27.BASIS[i]
        v = 1
        if mode == 1 and o >= 4:
            v = -v
        if mode == 2 and q in (2, 3):
            v = -v
        return v
    sg = [sigma_sign(i) for i in range(s27.N)]
    aut = all(sg[s27.T[a][c][1]] == sg[a] * sg[c] for a in range(s27.N) for c in range(s27.N))
    ru0, rU0 = s27.right(s27.idx(0, 0, u, 0)), s27.right(s27.idx(1, 0, 0, 0))
    dims, gens = [], []
    for g in range(K):
        e = g % 2 if any(v == -1 for v in sg) else 0

        def tw(f):   # sigma^e f sigma^-e on signed-permutation form
            if e == 0:
                return f
            return [(sg[j] * f[j][0] * sg[f[j][1]], f[j][1]) for j in range(s27.N)]
        yu, yU = red(tw(ru0)), red(tw(rU0))
        dims.append(len(commutant_basis([yu, yU], 16)))
        for y in (yu, yU):
            if y not in gens:
                gens.append(y)
    right_c = commutant_basis(gens, 16)
    two = len(right_c)
    if K >= 2 and mode == 1:
        al = [[Fr(s27.alpha_sign(i % 8)) if i == j else Fr(0) for j in range(16)] for i in range(16)]
        two = within(right_c, [al])
    return {"sigma_automorphism": aut, "per_degree": dims, "degreewise": sum(dims), "right": len(right_c), "two_sided": two}


# ---------------------------------------------------------------- octonion holonomy (own CD product)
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


def order_three(up):
    """g = P_line - 1/2 P_W + 1/(2r) L_u' P_W with |u'|^2 = 3 r^2 (columns = images of basis vectors)."""
    n2 = sum(Fr(v) ** 2 for v in up)
    r2 = n2 / 3
    r = None
    for den in range(1, 50):
        for num in range(1, 500):
            if Fr(num, den) ** 2 == r2:
                r = Fr(num, den)
                break
        if r is not None:
            break
    assert r is not None
    uc = [Fr(0)] + [Fr(v) for v in up]
    g = [[Fr(0)] * 8 for _ in range(8)]
    for c in range(8):
        e = [Fr(int(i == c)) for i in range(8)]
        dot = sum(e[i] * uc[i] for i in range(1, 8))
        line = [(e[0] if i == 0 else 0) + uc[i] * dot / n2 for i in range(8)]
        w = [e[i] - line[i] for i in range(8)]
        lw = omul(uc, w)
        for i in range(8):
            g[i][c] = line[i] - w[i] / 2 + lw[i] / (2 * r)
    return g


def is_aut(g):
    cols = [[g[i][c] for i in range(8)] for c in range(8)]
    for a in range(8):
        for b in range(8):
            s, c = s27.oct_mul(a, b)
            lhs = [s * g[i][c] for i in range(8)]
            if lhs != omul(cols[a], cols[b]):
                return False
    return True


def der_basis():
    return [[[Fr(d[o * 8 + i]) for i in range(8)] for o in range(8)] for d in s27.oct_derivations()]


def t836(up=(1, 1, 1, 0, 0, 0, 0), vp=None):
    g = order_three(up)
    I = ident(8)
    g2 = matmul(g, g)
    D = der_basis()
    fix = 8 - rank(sub(g, I), 8)
    cg = within(D, [g])
    uc = [Fr(0)] + [Fr(v) for v in up]
    stab_rows = [[sum(D[a][i][k] * uc[k] for k in range(8)) for a in range(len(D))] for i in range(8)]
    stab = len(D) - rank(stab_rows, len(D))
    gm = order_three(tuple(-v for v in up))
    out = {"aut": is_aut(g), "g3=1": matmul(g2, g) == I, "fix_O": fix, "dim_Der": len(D), "centraliser": cg,
           "stab_u": stab, "orientation_g(-u)=g^-1": gm == g2, "g!=g^-1": g != g2}
    inv = [[Fr(0)] * 8 for _ in range(8)]
    for i in range(8):
        inv[i][i] = Fr(1 if i < 4 else -1)
    out["involution_aut"] = is_aut(inv)
    out["involution_centraliser"] = within(D, [inv])
    if vp is not None:
        h = order_three(vp)
        out["pair_commute"] = matmul(g, h) == matmul(h, g)
        out["pair_centraliser"] = within(D, [g, h])
        out["pair_fix_O"] = 8 - rank(sub(g, I) + sub(h, I), 8)
    return out


def t837_dixon(up):
    g = order_three(up)
    al = [[Fr(s27.alpha_sign(i)) if i == j else Fr(0) for j in range(8)] for i in range(8)]
    ag = matmul(matmul(al, g), al)
    return {"commutes_alpha": ag == g, "alpha_g_alpha=g^-1": ag == matmul(g, g)}


# ---------------------------------------------------------------- T842 oriented fold index
def fold_op(L, eps, walls, seed):
    c, up, placed, x = [], True, 0, seed * 7 + 3
    for i in range(L):
        if walls and i > 0 and placed < walls and i == (placed + 1) * L // (walls + 1):
            up, placed = not up, placed + 1
        x = (x * 1103515245 + 12345) % 2 ** 31
        r = x % 5 + 1
        v = Fr(r + 1, r)
        c.append(v if up else 1 / v)
    d = [[Fr(0)] * (L + 1) for _ in range(L)]
    for i in range(L):
        d[i][i + 1], d[i][i] = Fr(1), -c[i]
    return d if eps > 0 else [list(r) for r in zip(*d)]


def index(M):
    rk = rank(M, len(M[0]))
    return (len(M[0]) - rk) - (len(M) - rk)


def fold_product_index(L, e1, e2, walls=1, seed=1):
    a, b = fold_op(L, e1, walls, seed), fold_op(L, e2, walls, seed + 1)
    a0, a1, b0, b1 = len(a[0]), len(a), len(b[0]), len(b)
    dom, cod = a0 * b0 + a1 * b1, a1 * b0 + a0 * b1
    m = [[Fr(0)] * dom for _ in range(cod)]
    for i in range(a1):
        for j in range(a0):
            for s in range(b0):
                m[i * b0 + s][j * b0 + s] = a[i][j]
    for i in range(a1):
        for s in range(b0):
            for t in range(b1):
                m[i * b0 + s][a0 * b0 + i * b1 + t] = -b[t][s]
    for j in range(a0):
        for t in range(b1):
            for s in range(b0):
                m[a1 * b0 + j * b1 + t][j * b0 + s] = b[t][s]
    for j in range(a0):
        for i in range(a1):
            for t in range(b1):
                m[a1 * b0 + j * b1 + t][a0 * b0 + i * b1 + t] = a[i][j]
    return index(m)


# ---------------------------------------------------------------- T826 causal-set link fibre naturality
def cst_naturality(n, x, rel):
    lt = [[False] * n for _ in range(n)]
    for a, b in rel:
        lt[a][b] = True
    for k in range(n):
        for i in range(n):
            for j in range(n):
                if lt[i][k] and lt[k][j]:
                    lt[i][j] = True
    link = [[lt[i][j] and not any(lt[i][k] and lt[k][j] for k in range(n)) for j in range(n)] for i in range(n)]
    L = [y for y in range(n) if link[x][y]] + [y for y in range(n) if link[y][x]]
    stab = [p for p in permutations(range(n)) if p[x] == x and all(lt[i][j] == lt[p[i]][p[j]] for i in range(n) for j in range(n))]
    orbits = {frozenset(p[y] for p in stab) for y in L}
    orbitals = {frozenset((p[a], p[b]) for p in stab) for a in L for b in L}
    big = [o for o in orbits if len(o) >= 2]
    two = all(len({frozenset((p[a], p[b]) for p in stab) for a in o for b in o}) == 2 for o in big)
    m = len(orbits)
    thm = two and len(orbitals) == m * m + len(big)
    dims = set()
    if thm:
        std = [len(o) - 1 for o in big]
        for mask in range(1 << len(std)):
            s = sum(std[i] for i in range(len(std)) if mask >> i & 1)
            dims |= {s + w for w in range(m + 1)}
    return {"L+": sum(link[x]), "L-": sum(link[y][x] for y in range(n)), "stab": len(stab), "orbits": m,
            "commutant": len(orbitals), "theorem": thm, "dims": sorted(dims), "natural_4": 4 in dims}


# ---------------------------------------------------------------- T789.5 exact first-order lemma (Kronecker factors, Fractions)
class QM:
    """Exact rational matrix = integer numpy array / positive integer denominator (int64 with overflow guard)."""

    def __init__(self, a, d=1):
        import numpy as np
        from math import gcd
        a = np.asarray(a, dtype=np.int64)
        g = 0
        for v in a.flat:
            g = gcd(g, int(v))
            if g == 1:
                break
        g = gcd(g, d) if g else d
        self.a, self.d = (a // g, d // g) if g > 1 else (a, d)

    @staticmethod
    def of(F):
        from math import lcm
        d = 1
        for r in F:
            for v in r:
                d = lcm(d, Fr(v).denominator)
        return QM([[int(Fr(v) * d) for v in r] for r in F], d)

    def _chk(self, x):
        import numpy as np
        assert np.abs(x).max(initial=0) < 2 ** 62, "int64 overflow guard"
        return x

    def __matmul__(self, o):
        import numpy as np
        bound = int(np.abs(self.a).max(initial=0)) * int(np.abs(o.a).max(initial=0)) * self.a.shape[1]
        assert bound < 2 ** 62, "int64 overflow guard"
        return QM(self.a @ o.a, self.d * o.d)

    def __add__(self, o):
        return QM(self._chk(self.a * o.d + o.a * self.d), self.d * o.d)

    def __sub__(self, o):
        return QM(self._chk(self.a * o.d - o.a * self.d), self.d * o.d)

    def scale(self, f):
        f = Fr(f)
        return QM(self.a * f.numerator, self.d * f.denominator)

    def zero(self):
        return not self.a.any()

    def __eq__(self, o):
        return (self - o).zero()

    def kron(self, o):
        import numpy as np
        return QM(np.kron(self.a, o.a), self.d * o.d)


def qcomm(A, B):
    return A @ B - B @ A


def t789_lambda_exact():
    """Exact (rational) certificate of the hypotheses of the T789.5(iv) first-order lemma on the 256-dim realified
    Lambda (x) N carrier: J^2=1, J P+ J = P-, J antilinear, A block-diagonal and C-linear, J A J block-diagonal,
    order zero, J A J acts on the P+ block by complex scalars, A acts on the P- block by complex scalars.
    Lemma: then [[D,a],J b J]=0 for EVERY C-linear D preserving P+ (+) P- (proof in TASK826_PLUS_MATHEMATICAL_RESULTS.md)."""
    import numpy as np
    g, _, _ = s27.gram(41, 4, Fr(-13, 8))
    r, w = s27._ext_ops(g)
    rs = sub(r[0], r[1])
    _, _, _, nuc, _ = s27.nucleus()
    pos = {a: i for i, a in enumerate(nuc)}

    def onN(f):
        m = [[Fr(0)] * 16 for _ in range(16)]
        for j, a in enumerate(nuc):
            s, k = f[a]
            m[pos[k]][j] = Fr(s)
        return m
    Li = QM.of(onN([s27.T[s27.idx(0, 0, 0, 1)][j] for j in range(s27.N)]))
    RU = QM.of(onN(s27.right(s27.idx(1, 0, 0, 0))))
    y3 = s27.sign_map(4)
    Y = QM.of([[Fr(y3[a]) if i == j else Fr(0) for j, _ in enumerate(nuc)] for i, a in enumerate(nuc)])
    I16 = QM(np.eye(16, dtype=np.int64))
    I256 = QM(np.eye(256, dtype=np.int64))
    W, RS = QM.of(w), QM.of(rs)
    GT = W.kron(Li)
    J = RS.kron(Y)
    Ii = I16.kron(Li)
    Pp = I16.kron((I16 + RU).scale(Fr(1, 2)))
    Pm = I256 - Pp
    PTp, PTm = (I256 + GT).scale(Fr(1, 2)), (I256 - GT).scale(Fr(1, 2))

    def Rred(q, sgn):
        h = s27.idx(0, 0, 0, 1) if q == -1 else s27.idx(0, q, 0, 0)
        hu = s27.T[h][s27.idx(1, 0, 0, 0)]
        A = QM.of(onN(s27.right(h))) + QM.of(onN(s27.right(hu[1]))).scale(sgn * hu[0])
        return I16.kron(A.scale(Fr(1, 2)))
    A = [PTp @ Rred(q, 1) for q in range(4)] + [PTm @ Rred(0, 1), PTm @ Rred(-1, 1)] + [Rred(0, -1), Rred(-1, -1)]
    Ao = [J @ x @ J for x in A]

    def scalar_on(y, P):
        yp, P1, P2 = y @ P, P, Ii @ P
        rows = [[Fr(int(P1.a.flat[k]), P1.d), Fr(int(P2.a.flat[k]), P2.d), Fr(int(yp.a.flat[k]), yp.d)]
                for k in range(256 * 256) if P1.a.flat[k] or P2.a.flat[k] or yp.a.flat[k]]
        return rank([r_[:2] for r_ in rows], 2) == rank(rows, 3)
    return {"J^2=1": J @ J == I256, "JPpJ=Pm": J @ Pp @ J == Pm, "J_antilinear": J @ Ii @ J == Ii.scale(-1),
            "A_block_diag_and_C_linear": all(qcomm(x, Pp).zero() and qcomm(x, Ii).zero() for x in A),
            "Ao_block_diag": all(qcomm(y, Pp).zero() for y in Ao),
            "order_zero_exact": all(qcomm(x, y).zero() for x in A for y in Ao),
            "Ao_scalar_on_Pp": all(scalar_on(y, Pp) for y in Ao),
            "A_scalar_on_Pm": all(scalar_on(x, Pm) for x in A),
            "weak_nonzero_on_Pp": all(not (x @ Pp).zero() for x in A[:4]),
            "G(s,s)": str(g[0][0] + g[1][1] - 2 * g[0][1])}


# ---------------------------------------------------------------- T834 discrete isoperimetric non-uniqueness
def polyomino_min_perimeter(nmax=8):
    from itertools import product as _p
    out = {}
    shapes = {frozenset([(0, 0)])}

    def norm(s):
        best = None
        for t in range(8):
            pts = []
            for x, y in s:
                if t & 4:
                    x, y = y, x
                if t & 1:
                    x = -x
                if t & 2:
                    y = -y
                pts.append((x, y))
            mx, my = min(p[0] for p in pts), min(p[1] for p in pts)
            c = tuple(sorted((x - mx, y - my) for x, y in pts))
            if best is None or c < best:
                best = c
        return frozenset(best)
    for n in range(1, nmax + 1):
        if n > 1:
            new = set()
            for s in shapes:
                for (x, y) in s:
                    for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                        c = (x + dx, y + dy)
                        if c not in s:
                            new.add(norm(s | {c}))
            shapes = new
        per = {s: sum(1 for (x, y) in s for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)) if (x + dx, y + dy) not in s) for s in shapes}
        mn = min(per.values())
        out[n] = {"free_polyominoes": len(shapes), "min_perimeter": mn, "minimisers": sum(1 for v in per.values() if v == mn)}
    return out


# ---------------------------------------------------------------- T828 (NUMERICAL only)
def t828_numerical(L=3, trials=6, seed=2):
    import numpy as np
    import scipy.optimize as so
    sx = np.array([[0, 1], [1, 0]], complex)
    sy = np.array([[0, -1j], [1j, 0]], complex)

    def ratio(v):
        th = v.reshape(2, L, L)
        Nn = L * L
        Tx = np.zeros((Nn, Nn), complex)
        Ty = np.zeros((Nn, Nn), complex)
        for y in range(L):
            for x in range(L):
                i = y * L + x
                Tx[y * L + (x + 1) % L, i] += np.exp(1j * th[0, y, x])
                Ty[((y + 1) % L) * L + x, i] += np.exp(1j * th[1, y, x])
        I = np.eye(Nn)
        X = (-np.eye(2 * Nn) + np.kron(np.eye(2), I - (Tx + Tx.conj().T) / 2) + 1j * np.kron(sx, (Tx - Tx.conj().T) / 2j)
             + np.kron(np.eye(2), I - (Ty + Ty.conj().T) / 2) + 1j * np.kron(sy, (Ty - Ty.conj().T) / 2j))
        lam = np.linalg.eigvalsh(X.conj().T @ X).min()
        eps = max(abs(1 - np.exp(1j * (th[0, y, x] + th[1, y, (x + 1) % L] - th[0, (y + 1) % L, x] - th[1, y, x]))) for y in range(L) for x in range(L))
        return 0.0 if eps < 1e-9 or eps > 1 else (1 - lam) / eps
    rng = np.random.default_rng(seed)
    best = 0.0
    for _ in range(trials):
        r = so.minimize(lambda v: -ratio(v), rng.normal(0, 0.3, 2 * L * L), method="Nelder-Mead", options={"maxiter": 3000})
        best = max(best, -r.fun)
    return best


# ---------------------------------------------------------------- T830 / T796 graded CST -> CDT (1+1 strips)
def strip_edges(word, p, q):
    """Timelike edges (= covering relations) of the 1+1 CDT strip with cyclic up/down word; bottom b_0..b_{p-1}, top t_0..t_{q-1}."""
    i = j = 0
    E = {(0, 0)}
    for ch in word:
        if ch == "U":
            i = (i + 1) % p
        else:
            j = (j + 1) % q
        E.add((i, j))
    return frozenset(E)


def strip_reconstruction(p, q):
    """Counts label permutations preserving the covering graph of some strip but NOT its spatial cycles (labelled ambiguity),
    and checks whether isomorphism classes of covering graphs = strip types up to rotation/reflection (unlabelled)."""
    from itertools import product as _prod
    words = ["".join(b) for b in _prod("UD", repeat=p + q) if b.count("U") == p]
    cyc = lambda n: frozenset(frozenset((k, (k + 1) % n)) for k in range(n))
    cb, ct = cyc(p), cyc(q)
    witness, violating = None, 0
    for w in words:
        E = strip_edges(w, p, q)
        for pb in permutations(range(p)):
            for pt in permutations(range(q)):
                if frozenset((pb[a], pt[b]) for a, b in E) == E:
                    if frozenset(frozenset(pb[x] for x in e) for e in cb) != cb or frozenset(frozenset(pt[x] for x in e) for e in ct) != ct:
                        violating += 1
                        witness = witness or (w, sorted(E), pb, pt)
    return {"violating_automorphisms": violating, "witness": witness}


# ---------------------------------------------------------------- T847: rotation-axis classes of the 7 holohedries (Synthesis 21.2.2 audit)
def holohedry_axis_classes():
    import numpy as np
    I = np.eye(3, dtype=int)
    gens = {"-1": [], "2/m": [np.diag([-1, 1, -1])], "mmm": [np.diag([1, -1, -1]), np.diag([-1, 1, -1])],
            "4/mmm": [np.array([[0, -1, 0], [1, 0, 0], [0, 0, 1]]), np.diag([1, -1, -1])],
            "-3m": [np.array([[0, -1, 0], [1, -1, 0], [0, 0, 1]]), np.array([[0, -1, 0], [-1, 0, 0], [0, 0, -1]])],
            "6/mmm": [np.array([[1, -1, 0], [1, 0, 0], [0, 0, 1]]), np.array([[0, 1, 0], [1, 0, 0], [0, 0, -1]])],
            "m-3m": [np.array([[0, -1, 0], [1, 0, 0], [0, 0, 1]]), np.array([[0, 0, 1], [1, 0, 0], [0, 1, 0]])]}
    out = {}
    for name, gs in gens.items():
        G = {tuple(map(tuple, I)), tuple(map(tuple, -I))}
        frontier = list(G)
        while frontier:
            a = np.array(frontier.pop())
            for g in gs + [-I]:
                c = tuple(map(tuple, g @ a))
                if c not in G:
                    G.add(c)
                    frontier.append(c)
        mats = [np.array(m) for m in G]
        axes = set()
        for m in mats:
            if round(np.linalg.det(m)) == 1 and not (m == I).all():
                ns = nullspace([[Fr(int(v)) for v in row] for row in (m - I)], 3)
                v = [int(x * max(1, *[abs(Fr(y).denominator) for y in ns[0]])) for x in ns[0]]
                from math import gcd
                gg = 0
                for x in v:
                    gg = gcd(gg, abs(x))
                v = [x // gg for x in v]
                if [x for x in v if x][0] < 0:
                    v = [-x for x in v]
                axes.add(tuple(v))
        orbits = set()
        for a in axes:
            orb = set()
            for m in mats:
                w = list(m @ np.array(a))
                if [x for x in w if x][0] < 0:
                    w = [-x for x in w]
                orb.add(tuple(int(x) for x in w))
            orbits.add(frozenset(orb))
        out[name] = {"order": len(G), "rotation_axes": len(axes), "axis_classes": len(orbits)}
    return out


if __name__ == "__main__":
    rep = {"T790": {f"mode{m}_K{K}": t790_window(7, m, K) for m in (0, 1, 2) for K in (1, 2, 3, 4)},
           "T836": t836((1, 1, 1, 0, 0, 0, 0), (0, 0, 0, 1, 1, 1, 0)),
           "T837": {"alpha_even": t837_dixon((1, 1, 1, 0, 0, 0, 0)), "alpha_odd": t837_dixon((0, 0, 0, 1, 1, 1, 0))},
           "T842": {"single": {f"L{L}e{e}k{k}": index(fold_op(L, e, k, 3)) for L in (1, 5, 17) for e in (1, -1) for k in (0, 1, 3) if k <= L},
                    "pairs": {f"{a}{b}": fold_product_index(5, a, b, 2) for a in (1, -1) for b in (1, -1)}},
           "T826": {"star6": cst_naturality(7, 0, [(0, i) for i in range(1, 7)]), "star4": cst_naturality(5, 0, [(0, i) for i in range(1, 5)]),
                    "star5": cst_naturality(6, 0, [(0, i) for i in range(1, 6)]), "3+1": cst_naturality(5, 0, [(0, 1), (0, 2), (0, 3), (4, 0)]),
                    "bicone3+3": cst_naturality(7, 0, [(0, 1), (0, 2), (0, 3), (4, 0), (5, 0), (6, 0)])},
           "T789.5": t789_lambda_exact(),
           "T834": polyomino_min_perimeter(8),
           "T830": {f"{p}x{q}": strip_reconstruction(p, q) for p in (3, 4) for q in (3, 4)},
           "T847": holohedry_axis_classes()}
    print(json.dumps(rep, default=str, indent=1))
