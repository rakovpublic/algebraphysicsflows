"""Independent Python controls for session 15 (Tasks116, 119-122, Pachner index law).

These re-derive the Java certificates with separately written code: the Dixon tensor from
test_task108_independent (its own Cayley-Dickson product), strips from test_task113_independent,
a Cayley-Dickson octonion product written here, increasing-subsequence chain counting for
Task121 and exact O(3) symmetry search for Task122. Exact rational arithmetic throughout
(floats only for the informational eigenvalue check in Task116).
"""
import itertools
import unittest
from fractions import Fraction as F
from math import comb, factorial

import numpy as np

from test_task108_independent import T, NINE, null
from test_task113_independent import strip, boundaries


# ---------------------------------------------------------------- Task116
def task116_second_order():
    theta = T[0]
    idx = list(np.flatnonzero(np.diag(theta) == 1)); d = len(idx)
    C = (T + T.transpose(0, 2, 1))[idx][:, idx][:, :, idx].astype(np.int64)
    pos = [idx.index(i) for i in NINE]; perp = [i for i in range(d) if i not in pos]
    G9 = sum(C[:, :, a].T @ C[:, :, a] for a in pos) * 2
    q0 = F(int(sum(C[:, a, b] @ C[:, a, b] for a in pos for b in pos)), 81)
    assert q0 == F(4, 9)
    Z81 = 9 * G9 - 72 * np.eye(d, dtype=np.int64)
    assert not Z81[:, pos].any()
    basis = []
    for a in range(8): basis.append({(pos[a], pos[a]): 1, (pos[8], pos[8]): -1})
    for a in range(9):
        for b in range(a + 1, 9): basis.append({(pos[a], pos[b]): 1, (pos[b], pos[a]): 1})
    for a in range(9):
        for c in perp: basis.append({(pos[a], c): 1, (c, pos[a]): 1})
    n = len(basis)
    Ms = []
    for e in basis:
        M = np.zeros((d, d), dtype=np.int64)
        for (i, j), v in e.items(): M[i, j] += v
        Ms.append(M)
    K = np.einsum('kjl,kmi->ijlm', C, C).reshape(d * d, d * d)
    B = np.array([M.ravel() for M in Ms], dtype=np.int64)
    HQ = B @ K @ B.T
    PV = np.zeros((d, d), dtype=np.int64); PV[pos, pos] = 1
    ZM = [Z81 @ M for M in Ms]; PM = [PV @ M for M in Ms]
    H = np.empty((n, n), dtype=object)
    for i in range(n):
        for j in range(i, n):
            s = int(np.sum(ZM[i] * PM[j].T)) + int(np.sum(ZM[j] * PM[i].T))
            H[i, j] = H[j, i] = F(int(HQ[i, j])) + F(9 * s, 162)
    adj = [[j for j in range(n) if j != i and H[i, j] != 0] for i in range(n)]
    seen = [False] * n; comps = []
    for s0 in range(n):
        if seen[s0]: continue
        st = [s0]; seen[s0] = True; c = []
        while st:
            x = st.pop(); c.append(x)
            for y in adj[x]:
                if not seen[y]: seen[y] = True; st.append(y)
        comps.append(sorted(c))
    rank = ker = 0; psd = True
    for c in comps:
        A = [[H[i, j] for j in c] for i in c]; m = len(A)
        for k in range(m):
            piv = A[k][k]
            if piv < 0: psd = False; break
            if piv == 0:
                if any(A[k][j] != 0 for j in range(m) if j != k): psd = False
                ker += 1; continue
            rank += 1
            for i in range(k + 1, m):
                if A[i][k] != 0:
                    f = A[i][k] / piv
                    for j in range(k, m): A[i][j] -= f * A[k][j]
    # first-order deformation directions and their membership in ker h
    p = len(perp); rows = set()
    for i in range(9):
        for j in range(i, 9):
            for k in range(1, d):
                r = [0] * (9 * p)
                for c, qq in enumerate(perp):
                    r[j * p + c] += int(C[k, pos[i], qq]); r[i * p + c] += int(C[k, qq, pos[j]])
                if any(r): rows.add(tuple(r))
    Nn = null([list(r) for r in rows])
    key = {}
    for r, e in enumerate(basis):
        if all(a != b for a, b in e) and len(e) == 2:
            (i, j), _ = list(e.items())[0]; key[(min(i, j), max(i, j))] = r
    in_kernel = 0
    for v in Nn:
        vec = [F(0)] * n
        for c, x in enumerate(v):
            if x:
                i, qq = divmod(c, p); a_, b_ = pos[i], perp[qq]
                vec[key[(min(a_, b_), max(a_, b_))]] += F(x)
        if all(sum(H[r, s] * vec[s] for s in range(n) if vec[s]) == 0 for r in range(n)): in_kernel += 1
    return n, len(comps), max(map(len, comps)), rank, ker, psd, len(Nn), in_kernel


# ---------------------------------------------------------------- Task119
def dirac(layers, periodic):
    n, edges, faces = strip(layers, periodic); d1, d2 = boundaries(n, edges, faces)
    V, E, Fc = n, len(edges), len(faces); N = V + E + Fc
    D = np.zeros((N, N), dtype=np.int64)
    D[:V, V:V + E] = d1; D[V:V + E, :V] = d1.T; D[V:V + E, V + E:] = d2; D[V + E:, V:V + E] = d2.T
    G = np.diag([1] * V + [-1] * E + [1] * Fc)
    return D, G, (V, E, Fc)


def exact_rank(rows):
    """Exact rank over Q by Fraction Gaussian elimination (session 16 audit: replaces float matrix_rank)."""
    A = [[F(x) for x in r] for r in rows]; r = 0
    if not A: return 0
    for c in range(len(A[0])):
        p = next((i for i in range(r, len(A)) if A[i][c] != 0), None)
        if p is None: continue
        A[r], A[p] = A[p], A[r]
        for i in range(len(A)):
            if i != r and A[i][c] != 0:
                f = A[i][c] / A[r][c]; A[i] = [a - f * b for a, b in zip(A[i], A[r])]
        r += 1
        if r == len(A): break
    return r


def supported(D, support, sign):
    N = D.shape[0]; var = sorted(support); ix = {p: k for k, p in enumerate(var)}; rows = []
    for a in range(N):
        for b in range(N):
            r = [0] * len(var); nz = False
            for c in np.flatnonzero(D[:, b]):
                if (a, c) in ix: r[ix[(a, c)]] += int(D[c, b]); nz = True
            for c in np.flatnonzero(D[a, :]):
                if (c, b) in ix: r[ix[(c, b)]] += sign * int(D[a, c]); nz = True
            if nz and any(r): rows.append(r)
    return var, (null(rows) if rows else [[F(int(i == j)) for j in range(len(var))] for i in range(len(var))])


def task119(layers, periodic):
    D, G, (V, E, Fc) = dirac(layers, periodic); N = D.shape[0]
    onsite = {(i, i) for i in range(N)}
    r1 = onsite | {(i, j) for i in range(N) for j in range(N) if D[i, j]}
    _, a0 = supported(D, onsite, 1)
    var, a1 = supported(D, r1, 1)
    _, c1 = supported(D, r1, -1)
    Y = np.zeros((N, N), dtype=np.int64); Y[V:V + E, :V] = D[V:V + E, :V]; Y[V + E:, V:V + E] = D[V + E:, V:V + E]; Y = Y - Y.T
    def coords(X): return [X[i, j] for (i, j) in var]
    anti = [coords(G), coords(G @ D), coords(Y)]
    comm = [coords(np.eye(N, dtype=np.int64)), coords(D), coords(G @ Y)]
    rk = exact_rank  # session 16: exact rational rank (was numpy.linalg.matrix_rank on floats)
    ix = {p: k for k, p in enumerate(var)}
    skew = [[(v[k] - v[ix[(j, i)]]) / 2 for k, (i, j) in enumerate(var)] for v in c1]
    return dict(VEF=(V, E, Fc), onsite=len(a0), range1=len(a1), anti_union=rk(anti + [list(v) for v in a1]), anti3=rk(anti),
                comm=len(c1), comm3=rk(comm), comm_union=rk(comm + [list(v) for v in c1]),
                skew=rk(skew) if skew and any(any(r) for r in skew) else 0,
                trG=int(np.trace(G)), anticommute=not (G @ D + D @ G).any() and not (Y @ D + D @ Y).any())


# ---------------------------------------------------------------- Task120 (own Cayley-Dickson)
def cd_mul(a, b):
    n = len(a)
    if n == 1: return [a[0] * b[0]]
    h = n // 2; p, q = a[:h], a[h:]; r, s = b[:h], b[h:]
    conj = lambda x: [x[0]] + [-t for t in x[1:]]
    left = [u - v for u, v in zip(cd_mul(p, r), cd_mul(conj(s), q))]
    right = [u + v for u, v in zip(cd_mul(s, p), cd_mul(q, conj(r)))]
    return left + right


def lr_matrix(x, left):
    cols = []
    for k in range(8):
        e = [F(0)] * 8; e[k] = F(1)
        cols.append(cd_mul(x, e) if left else cd_mul(e, x))
    return [[cols[c][r] for c in range(8)] for r in range(8)]


def mm(A, B): return [[sum(A[i][k] * B[k][j] for k in range(8)) for j in range(8)] for i in range(8)]
def madd(A, B): return [[A[i][j] + B[i][j] for j in range(8)] for i in range(8)]


# ---------------------------------------------------------------- Task121
def a_coeffs(n):
    seg = [F((-1) ** k * comb(2 * k, k)) for k in range(n + 1)]
    A = [F(0)] * (n + 1); powr = seg[:]
    for r in range(n + 1):
        for u in range(n + 1 - r): A[u + r] += powr[u]
        new = [F(0)] * (n + 1)
        for a in range(n + 1):
            if powr[a]:
                for b in range(n + 1 - a): new[a + b] += powr[a] * seg[b]
        powr = new
    for u in range(n + 1): A[u] -= 2 * (-1) ** u
    A[0] += 1
    return A


def chi_perm(p):
    f = [0] * len(p)
    for i in range(len(p)):
        f[i] = 1 - sum(f[j] for j in range(i) if p[j] < p[i])
    return sum(f)


# ---------------------------------------------------------------- Task122
DESIGN = [("67541963342987/547374994825464", "-18/35", "3/7", "-26/35"), ("25413058394875/168423075330912", "0", "24/25", "7/25"),
          ("455962133181247/9122916580424400", "-2/11", "-6/11", "-9/11"), ("490271940333025/4378999958603712", "0", "-4/5", "-3/5"),
          ("485575727348705/4378999958603712", "0", "-4/5", "3/5"), ("782257760141913/12163888773899200", "16/141", "44/141", "-133/141"),
          ("180371228001727/8757999917207424", "12/49", "24/49", "41/49"), ("2344964706119593/13684374870636600", "-18/23", "-3/23", "14/23"),
          ("1722056256748231/8757999917207424", "84/85", "0", "13/85")]


def det3(a, b, c):
    return a[0] * (b[1] * c[2] - b[2] * c[1]) - a[1] * (b[0] * c[2] - b[2] * c[0]) + a[2] * (b[0] * c[1] - b[1] * c[0])


def improper_symmetries(ws, vs):
    """Brute force: every orthogonal R mapping some non-coplanar triple onto three support points,
    kept if it preserves the weighted support. Returns count of det -1 symmetries (None if coplanar)."""
    pts = {}
    for w, v in zip(ws, vs): pts[tuple(v)] = pts.get(tuple(v), 0) + w
    keys = list(pts)
    base = next((t for t in itertools.combinations(keys, 3) if det3(*t) != 0), None)
    if base is None: return None
    X = np.array([[base[c][r] for c in range(3)] for r in range(3)], dtype=object)
    found = 0
    for t in itertools.permutations(keys, 3):
        # solve R X = Y exactly by Cramer on rows
        Y = [[t[c][r] for c in range(3)] for r in range(3)]
        dX = det3(*[list(X[:, c]) for c in range(3)])
        R = []
        for r in range(3):
            row = []
            for k in range(3):
                cols = [list(X[i, :]) for i in range(3)]  # rows of X
                M = [list(cols[i]) for i in range(3)]
                M[k] = Y[r]
                row.append(det3(*M) / dX)
            R.append(row)
        if any(sum(R[k][i] * R[k][j] for k in range(3)) != (1 if i == j else 0) for i in range(3) for j in range(3)): continue
        if det3(*R) != -1: continue
        if all(pts.get(tuple(sum(R[i][k] * v[k] for k in range(3)) for i in range(3))) == pts[v] for v in keys): found += 1
    return found


class Task119PlusIndependent(unittest.TestCase):
    def test_task116_second_order_form_psd_with_thirteen_dimensional_kernel(self):
        self.assertEqual(task116_second_order(), (539, 274, 8, 526, 13, True, 13, 13))

    def test_task119_local_anticommutant_is_parity_family(self):
        for layers, per, vef, trg in [((3, 3, 3), True, (9, 21, 12), 0), ((2, 3, 2), False, (7, 12, 6), 1), ((3, 4), True, (7, 14, 7), 0)]:
            r = task119(layers, per)
            self.assertEqual(r['VEF'], vef); self.assertEqual(r['trG'], trg); self.assertEqual(r['trG'], vef[0] - vef[1] + vef[2])
            self.assertTrue(r['anticommute'])
            self.assertEqual((r['onsite'], r['range1'], r['anti3'], r['anti_union']), (1, 3, 3, 3))
            self.assertEqual((r['comm'], r['comm3'], r['comm_union'], r['skew']), (3, 3, 3, 0))

    def test_task119_involution_condition(self):
        # X = aG + bGD + cY: X^2 = a^2 - (b^2+c^2) Lap + 2bc G(delta d - d delta) symbolically checked on a strip
        D, G, (V, E, Fc) = dirac((3, 3, 3), True); N = D.shape[0]
        Y = np.zeros((N, N), dtype=np.int64); Y[V:V + E, :V] = D[V:V + E, :V]; Y[V + E:, V:V + E] = D[V + E:, V:V + E]; Y = Y - Y.T
        Lap = D @ D; dmat = (D + Y) // 2  # d = degree-raising part, delta = d^T
        delta = D - dmat
        for a, b, c in [(1, 0, 0), (0, 1, 0), (0, 0, 1), (1, 1, 1), (2, -1, 3)]:
            X = a * G + b * (G @ D) + c * Y
            self.assertTrue((X @ X == a * a * np.eye(N, dtype=np.int64) - (b * b + c * c) * Lap + 2 * b * c * (G @ (delta @ dmat - dmat @ delta))).all())

    def test_task120_pencil_classification(self):
        z = F(0)
        e = lambda k, t=F(1): [t if i == k else z for i in range(8)]
        I = [[F(int(i == j)) for j in range(8)] for i in range(8)]
        for x, y, expect in [(e(1), [z] * 8, True), ([z] * 8, e(5), True), (e(1), e(1), False), (e(1, F(3, 5)), e(2, F(4, 5)), False),
                             (e(3, F(3, 5)), e(3, F(4, 5)), False)]:
            Lx, Ry = lr_matrix(x, True), lr_matrix(y, False)
            J = madd(Lx, Ry); J2 = mm(J, J)
            self.assertEqual(J2 == [[-v for v in row] for row in I], expect)
            S = madd(mm(Lx, Ry), mm(Ry, Lx))
            self.assertEqual([S[r][0] for r in range(8)], [2 * t for t in cd_mul(x, y)])
        # L_u R_u: eigenvalue -1 on span{1,u}, +1 on its complement (u=e3)
        u = e(3); P = mm(lr_matrix(u, True), lr_matrix(u, False))
        diag = [P[i][i] for i in range(8)]
        self.assertTrue(all(P[i][j] == 0 for i in range(8) for j in range(8) if i != j))
        self.assertEqual(sorted(diag), [-1, -1] + [1] * 6); self.assertEqual(diag[0], -1); self.assertEqual(diag[3], -1)
        # conjugation exchanges the families: C L_x C = -R_x
        Cm = [[F((1 if i == 0 else -1) if i == j else 0) for j in range(8)] for i in range(8)]
        x = [z, F(1, 3), F(2, 3), z, F(2, 3), z, z, z]
        self.assertEqual(mm(mm(Cm, lr_matrix(x, True)), Cm), [[-v for v in row] for row in lr_matrix(x, False)])

    def test_task121_second_moment_formula_vs_all_permutations(self):
        a = a_coeffs(12)
        self.assertEqual([int(t) for t in a], [0, 1, 1, -7, 27, -95, 331, -1163, 4133, -14843, 53789, -196415, 721885])
        for N in range(1, 9):
            E1 = sum(F((-1) ** (j - 1) * comb(N, j), factorial(j)) for j in range(1, N + 1))
            E2 = sum(F(comb(N, u), factorial(u)) * a[u] for u in range(1, N + 1))
            s1 = s2 = 0
            for p in itertools.permutations(range(N)):
                c = chi_perm(p); s1 += c; s2 += c * c
            self.assertEqual(F(s1, factorial(N)), E1); self.assertEqual(F(s2, factorial(N)), E2)

    def test_task121_main_term(self):
        # E chi^2 - L_N(2-sqrt5)/sqrt5 stays bounded on N<=400 while Var grows
        import math
        a = a_coeffs(400); x0 = 2 - math.sqrt(5)
        def lag(N, y):
            l0, l1 = 1.0, 1.0 - y
            if N == 0: return l0
            for k in range(1, N): l0, l1 = l1, ((2 * k + 1 - y) * l1 - k * l0) / (k + 1)
            return l1
        for N in (50, 100, 200, 400):
            E2 = float(sum(F(comb(N, u), factorial(u)) * a[u] for u in range(1, N + 1)))
            self.assertLess(abs(E2 - lag(N, x0) / math.sqrt(5)), 2.5)

    def test_task122_chiral_design_is_isotropic_and_has_no_improper_symmetry(self):
        ws = [F(w) for w, *_ in DESIGN]; vs = [tuple(F(c) for c in v) for _, *v in DESIGN]
        self.assertEqual(sum(ws), 1)
        for v in vs: self.assertEqual(sum(c * c for c in v), 1)
        for i in range(3): self.assertEqual(sum(w * v[i] for w, v in zip(ws, vs)), 0)
        for i in range(3):
            for j in range(3): self.assertEqual(sum(w * v[i] * v[j] for w, v in zip(ws, vs)), F(int(i == j), 3))
        self.assertEqual(improper_symmetries(ws, vs), 0)
        mirror = [tuple(-c if k == 1 else c for k, c in enumerate(v)) for v in vs]  # conjugation = sigma_y -> -sigma_y
        self.assertGreater(improper_symmetries([w / 2 for w in ws] * 2, vs + mirror), 0)
        # the Task118 'chiral' support {e_x,e_y,e_z} is O(3)-achiral (reflection swapping two axes)
        self.assertGreater(improper_symmetries([F(1, 3)] * 3, [(1, 0, 0), (0, 1, 0), (0, 0, 1)]), 0)

    def test_pachner_index_law(self):
        def faces(simplices):
            out = set()
            for s in simplices:
                for k in range(1, len(s) + 1):
                    out.update(itertools.combinations(s, k))
            return out
        for d in range(2, 7):
            deltas = []
            for i in range(1, d + 2):
                A = tuple(range(i)); B = tuple(range(i, d + 2))
                old = [tuple(sorted(A + tuple(b for b in B if b != x))) for x in B]
                new = [tuple(sorted(tuple(a for a in A if a != x) + B)) for x in A]
                fo, fn = faces(old), faces(new)
                deltas.append([sum(1 for c in fn if len(c) == k + 1) - sum(1 for c in fo if len(c) == k + 1) for k in range(d + 1)])
            ns = null([[F((-1) ** k * x) for k, x in enumerate(r)] for r in deltas])
            self.assertEqual(len(ns), d // 2 + 1)
            fb = [comb(d + 2, k + 1) for k in range(d + 1)]
            for v in ns:
                self.assertEqual(sum((-1) ** k * fb[k] * v[k] for k in range(d + 1)), (1 + (-1) ** d) * v[0])


if __name__ == "__main__":
    unittest.main()
