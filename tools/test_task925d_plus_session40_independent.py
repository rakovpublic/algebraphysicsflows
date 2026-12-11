"""Session 40 independent controls for the audited Session 39 (T925.D+) operations.

Nothing here reads Java output or production helpers. Independence:
* T925.D carrier: the Cayley-Dickson octonion slot model of session36_controls (weak half, opposite half,
  su(3)_n = Der(O)_n, L_n), not the Java soldered product; only basis-independent numbers are compared.
* Unordered double: complex matrices as integer (Re, Im) numpy pairs, the antilinear J written as W o conj,
  the full simultaneous real linear system including all first-order equations; rank over Q via Fractions.
* GF3: Molien/character averages (1/|G|) sum_g [t^k] 1/det(1-tg) and an so(3) Casimir kernel, not g-1 kernels.
* Abelian descent: a free graded-commutative word algebra with Koszul signs from sorting, truncated by F^4, dc^2.
* Dixon: the block-major crossed product of session35/36_controls (U a = alpha(a) U) on its own index layout.
* Spin: SU(2) 2x2 Gaussian-integer matrices with the adjoint covering on su(2), not quaternion 4-tuples.
* Whitney: barycentric moments and gradient Gram determinants assembled on the six-vertex complex.
Exact arithmetic throughout (Fractions / Python ints).
"""
import itertools as it
import unittest
from fractions import Fraction as F

import numpy as np

import session36_controls as s36


def frank(rows):
    """Exact rank of a list of rational rows."""
    a = [[F(x) for x in r] for r in rows if any(x != 0 for x in r)]
    if not a:
        return 0
    m, r = len(a[0]), 0
    for c in range(m):
        p = next((i for i in range(r, len(a)) if a[i][c] != 0), None)
        if p is None:
            continue
        a[r], a[p] = a[p], a[r]
        inv = 1 / a[r][c]
        a[r] = [x * inv for x in a[r]]
        for i in range(len(a)):
            if i != r and a[i][c] != 0:
                f = a[i][c]
                a[i] = [x - f * y for x, y in zip(a[i], a[r])]
        r += 1
        if r == len(a):
            break
    return r


def gram_rank(cols):
    """rank(A) = rank(A^T A) over Q for an integer/rational matrix given as a list of columns."""
    A = np.array(cols, dtype=object).T
    return frank((A.T.dot(A)).tolist())


def nullspace(rows, n):
    a = [[F(x) for x in r] for r in rows]
    piv, r = [], 0
    for c in range(n):
        p = next((i for i in range(r, len(a)) if a[i][c] != 0), None)
        if p is None:
            continue
        a[r], a[p] = a[p], a[r]
        inv = 1 / a[r][c]
        a[r] = [x * inv for x in a[r]]
        for i in range(len(a)):
            if i != r and a[i][c] != 0:
                f = a[i][c]
                a[i] = [x - f * y for x, y in zip(a[i], a[r])]
        piv.append(c)
        r += 1
    out = []
    for free in [c for c in range(n) if c not in piv]:
        v = [F(0)] * n
        v[free] = F(1)
        for i, c in enumerate(piv):
            v[c] = -a[i][free]
        out.append(v)
    return out


def commutant_dim_basis(gens, n):
    rows = []
    for g in gens:
        for i in range(n):
            for j in range(n):
                r = [F(0)] * (n * n)
                for k in range(n):
                    r[i * n + k] += g[k, j]
                    r[k * n + j] -= g[i, k]
                rows.append(r)
    return [np.array(v, dtype=object).reshape(n, n) for v in nullspace(rows, n * n)]


def span_rank(mats):
    return frank([list(m.flatten()) for m in mats]) if mats else 0


# ======================================================================= T925.D literal carrier
class LiteralCarrierCommutant(unittest.TestCase):
    def test_self_adjoint_I_linear_commutant_is_central_all_signs(self):
        d, db, su3, alpha, ln0 = s36.native_slot_ops()
        I8 = np.eye(8, dtype=object)
        for s in (-1, 1):
            ln = ln0 * s
            c1 = commutant_dim_basis(list(d) + list(db), 8)
            c2 = commutant_dim_basis(list(su3), 8)
            ci = commutant_dim_basis(list(su3) + [ln], 8)
            self.assertEqual((len(c1), len(c2), len(ci)), (3, 6, 4))
            sym = lambda B: span_rank([x + x.T for x in B])
            skew = lambda B: span_rank([x - x.T for x in B])
            self.assertEqual((sym(c1), skew(c1), sym(ci), skew(ci), sym(c2)), (3, 0, 2, 2, 4))
            # Slot-2 central projectors: P_s onto the su(3)-fixed plane, P_k = 1 - P_s (orthogonal, since generators are skew).
            fixed = nullspace([list(r) for g in su3 for r in g], 8)
            V = np.array(fixed, dtype=object).T
            G = V.T.dot(V)
            Ginv = np.array([[F(x) for x in r] for r in _inv2(G)], dtype=object)
            Ps = V.dot(Ginv).dot(V.T)
            Pk = I8 - Ps
            self.assertTrue((Ps.dot(Ps) == Ps).all() and (Ps == Ps.T).all())
            sym_ci = [x + x.T for x in ci]
            self.assertEqual(span_rank(sym_ci + [Ps, Pk]), 2)      # symmetric part of the I-linear commutant = span{P_s, P_k}
            self.assertEqual(span_rank(list(ci) + [Ps, Pk, ln.dot(Ps), ln.dot(Pk)]), 4)
            # commutativity of both factors => self-adjoint I-linear commutant on E (x) E = sym(c1) (x) span{P_s,P_k}: 3*2 = 6 projectors.
            for X in c1:
                for Y in c1:
                    self.assertTrue((X.dot(Y) == Y.dot(X)).all())
            for X in ci:
                for Y in ci:
                    self.assertTrue((X.dot(Y) == Y.dot(X)).all())
            # Session 39 plane reflection analogue: an involution in the slot-2 commutant that breaks I.
            rho = I8 - 2 * _line_projector(fixed[0])
            self.assertTrue(all((rho.dot(g) == g.dot(rho)).all() for g in su3))
            self.assertFalse((rho.dot(ln) == ln.dot(rho)).all())
            self.assertTrue((rho.dot(rho) == I8).all())
            # rho is conjugate-linear on the singlet plane and complex-linear on the triplet: neither C-linear nor antilinear overall.
            self.assertTrue((rho.dot(ln).dot(Ps) == -ln.dot(rho).dot(Ps)).all())
            self.assertTrue((rho.dot(ln).dot(Pk) == ln.dot(rho).dot(Pk)).all())


def _inv2(G):
    n = len(G)
    a = [[F(G[i][j]) for j in range(n)] + [F(int(i == j)) for j in range(n)] for i in range(n)]
    for c in range(n):
        p = next(i for i in range(c, n) if a[i][c] != 0)
        a[c], a[p] = a[p], a[c]
        inv = 1 / a[c][c]
        a[c] = [x * inv for x in a[c]]
        for i in range(n):
            if i != c and a[i][c] != 0:
                f = a[i][c]
                a[i] = [x - f * y for x, y in zip(a[i], a[c])]
    return [r[n:] for r in a]


def _line_projector(v):
    v = np.array(v, dtype=object)
    return np.outer(v, v) / sum(x * x for x in v)


# ======================================================================= T925.D unordered double
class CMat:
    """Complex matrix as integer (re, im) arrays."""
    def __init__(self, re, im):
        self.re, self.im = np.array(re, dtype=object), np.array(im, dtype=object)

    def __matmul__(self, o):
        return CMat(self.re.dot(o.re) - self.im.dot(o.im), self.re.dot(o.im) + self.im.dot(o.re))

    def __sub__(self, o):
        return CMat(self.re - o.re, self.im - o.im)

    def __add__(self, o):
        return CMat(self.re + o.re, self.im + o.im)

    def conj(self):
        return CMat(self.re, -self.im)

    def dag(self):
        return CMat(self.re.T, -self.im.T)

    def flat(self):
        return list(self.re.flatten()) + list(self.im.flatten())

    def zero(self):
        return not any(self.re.flatten()) and not any(self.im.flatten())


def unordered_double(n):
    q = n * n
    N = 2 * q
    idx = lambda copy, i, j: copy * q + i * n + j
    Z = np.zeros((N, N), dtype=object)

    def left(i, j, imag=False):
        m = np.zeros((N, N), dtype=object)
        for copy in range(2):
            for k in range(n):
                m[idx(copy, i, k), idx(copy, j, k)] = 1
        return CMat(Z, m) if imag else CMat(m, Z)

    S = np.zeros((N, N), dtype=object)
    for k in range(q):
        S[k, q + k] = S[q + k, k] = 1
    S = CMat(S, Z)
    # J(x,y) = (-y^dagger, x^dagger) = W conj(v) with W: copy1 (i,j) -> copy0 (j,i) with sign -1; copy0 (i,j) -> copy1 (j,i).
    W = np.zeros((N, N), dtype=object)
    for i in range(n):
        for j in range(n):
            W[idx(0, j, i), idx(1, i, j)] = -1
            W[idx(1, j, i), idx(0, i, j)] = 1
    W = CMat(W, Z)

    def J_of(A):  # J A J^-1 for complex-linear A: W conj(A) W^-1, W^-1 = -W (W real, W^2 = -1)
        return CMat(-(W @ A.conj() @ W).re, -(W @ A.conj() @ W).im)

    gens = [left(i, j, im) for i in range(n) for j in range(n) for im in (False, True)]
    return N, S, W, J_of, gens, left


def dirac_system(n, first_order=True):
    N, S, W, J_of, gens, left = unordered_double(n)
    Z = np.zeros((N, N), dtype=object)
    cols = []
    opp = [J_of(left(j, i, False).dag()) for i in range(n) for j in range(n)]  # J b* J^-1 for b = E_ij (complex span suffices)
    opp_c = [J_of(CMat(Z, -left(j, i, False).re)) for i in range(n) for j in range(n)]
    for r in range(N):
        for c in range(N):
            for im in (0, 1):
                e = np.zeros((N, N), dtype=object)
                e[r, c] = 1
                D = CMat(Z, e) if im else CMat(e, Z)
                feat = (D - D.dag()).flat() + (S @ D + D @ S).flat() + (J_of(D) - D).flat()
                if first_order:
                    for a in gens[::2]:
                        com = D @ a - a @ D
                        for b in opp:
                            feat += (com @ b - b @ com).flat()
                cols.append(feat)
    return cols


class UnorderedDouble(unittest.TestCase):
    def test_real_structure_and_order_zero(self):
        for n in (1, 2):
            N, S, W, J_of, gens, left = unordered_double(n)
            I = CMat(np.eye(N, dtype=object), np.zeros((N, N), dtype=object))
            # J^2 = W conj(W) = W^2 = -1 ; J S = -S J ; W orthogonal => J antiunitary.
            self.assertTrue(((W @ W.conj()).re == -I.re).all())
            self.assertTrue(((W @ S.conj()).re == -(S @ W).re).all())
            self.assertTrue((W.re.dot(W.re.T) == I.re).all())
            # J b* J^-1 is right multiplication by b on both copies; order zero holds.
            q = n * n
            for i in range(n):
                for j in range(n):
                    b = J_of(left(i, j).dag())
                    R = np.zeros((N, N), dtype=object)
                    for copy in range(2):
                        for k in range(n):
                            R[copy * q + k * n + j, copy * q + k * n + i] = 1   # x -> x E_ij maps E_ki to E_kj
                    self.assertTrue((b.re == R).all() and not any(b.im.flatten()))
                    for a in gens:
                        self.assertTrue((a @ b - b @ a).zero())

    def test_full_simultaneous_system_n1_n2(self):
        for n, final, pre in ((1, 0, 0), (2, 6, 12)):
            cols = dirac_system(n, first_order=True)
            self.assertEqual(len(cols), 8 * n ** 4)
            self.assertEqual(len(cols) - gram_rank(cols), final)
            pre_cols = dirac_system(n, first_order=False)
            self.assertEqual(len(pre_cols) - gram_rank(pre_cols), pre)

    def test_closed_form_spans_the_solution_space(self):
        n = 2
        N, S, W, J_of, gens, left = unordered_double(n)
        q = n * n
        Z = np.zeros((N, N), dtype=object)
        # ad on M_2(C) in row-major coordinates; H Hermitian traceless, K anti-Hermitian traceless.
        def ad(Hre, Him):
            Are = np.zeros((q, q), dtype=object)
            Aim = np.zeros((q, q), dtype=object)
            for i in range(n):
                for j in range(n):
                    for k in range(n):
                        # [H, E_ij] = sum_k H_ki E_kj - E_ik H_jk
                        Are[k * n + j, i * n + j] += Hre[k][i]
                        Aim[k * n + j, i * n + j] += Him[k][i]
                        Are[i * n + k, i * n + j] -= Hre[j][k]
                        Aim[i * n + k, i * n + j] -= Him[j][k]
            return Are, Aim
        herm = [([[1, 0], [0, -1]], [[0, 0], [0, 0]]), ([[0, 1], [1, 0]], [[0, 0], [0, 0]]), ([[0, 0], [0, 0]], [[0, -1], [1, 0]])]
        sols = []
        for Hre, Him in herm:
            for role in (0, 1):
                Are, Aim = ad(Hre, Him)
                if role == 1:  # K = i H
                    Are, Aim = -Aim, Are
                zr = np.zeros((q, q), dtype=object)
                if role == 0:
                    D = CMat(np.block([[Are, zr], [zr, -Are]]), np.block([[Aim, zr], [zr, -Aim]]))
                else:
                    D = CMat(np.block([[zr, Are], [-Are, zr]]), np.block([[zr, Aim], [-Aim, zr]]))
                self.assertTrue((D - D.dag()).zero())
                self.assertTrue((S @ D + D @ S).zero())
                self.assertTrue((J_of(D) - D).zero())
                for a in gens:
                    com = D @ a - a @ D
                    for i in range(n):
                        for j in range(n):
                            b = J_of(left(i, j).dag())
                            self.assertTrue((com @ b - b @ com).zero())
                sols.append(D.flat())
        self.assertEqual(frank(sols), 6)


# ======================================================================= T926 tensors
def m3(*v):
    return np.array(v, dtype=object).reshape(3, 3)


def close(gens):
    group = [np.eye(3, dtype=object)]
    keys = {tuple(group[0].flatten())}
    frontier = list(group)
    while frontier:
        nxt = []
        for g in frontier:
            for h in gens:
                p = g.dot(h)
                k = tuple(p.flatten())
                if k not in keys:
                    keys.add(k)
                    group.append(p)
                    nxt.append(p)
        frontier = nxt
    return group


def det3(a):
    return (a[0][0] * (a[1][1] * a[2][2] - a[1][2] * a[2][1]) - a[0][1] * (a[1][0] * a[2][2] - a[1][2] * a[2][0])
            + a[0][2] * (a[1][0] * a[2][1] - a[1][1] * a[2][0]))


def sym_traces(g, kmax):
    """tr Sym^k(g) for k<=kmax from 1/det(1 - t g) = sum_k tr Sym^k(g) t^k."""
    e1 = g[0][0] + g[1][1] + g[2][2]
    e2 = sum(g[i][i] * g[j][j] - g[i][j] * g[j][i] for i in range(3) for j in range(i + 1, 3))
    e3 = det3(g)
    c = [1, -e1, e2, -e3]
    h = [F(1)]
    for k in range(1, kmax + 1):
        h.append(-sum(c[i] * h[k - i] for i in range(1, min(k, 3) + 1)))
    return h


def molien(group, k):
    return sum(sym_traces(g, k)[k] for g in group) / F(len(group))


C3, D1, RZ, SXY, MINUS = m3(0, 0, 1, 1, 0, 0, 0, 1, 0), m3(1, 0, 0, 0, -1, 0, 0, 0, -1), m3(0, -1, 0, 1, 0, 0, 0, 0, 1), m3(0, 1, 0, 1, 0, 0, 0, 0, 1), m3(-1, 0, 0, 0, -1, 0, 0, 0, -1)
GROUPS = {'T': (C3, D1), 'Td': (C3, D1, SXY), 'Th': (C3, D1, MINUS), 'O': (C3, RZ), 'Oh': (C3, RZ, MINUS)}


class GF3Tensors(unittest.TestCase):
    def test_molien_invariant_dimensions(self):
        expected = {1: (0, 0, 0, 0, 0), 2: (1, 1, 1, 1, 1), 3: (1, 1, 0, 0, 0), 4: (2, 2, 2, 2, 2)}
        groups = {k: close(v) for k, v in GROUPS.items()}
        self.assertEqual([len(groups[k]) for k in ('T', 'Td', 'Th', 'O', 'Oh')], [12, 24, 24, 24, 48])
        for k, exp in expected.items():
            self.assertEqual(tuple(molien(groups[g], k) for g in ('T', 'Td', 'Th', 'O', 'Oh')), exp)
        self.assertTrue(all(det3(g) == 1 for g in groups['O']))

    def test_so3_invariants_via_casimir_kernel(self):
        # Sym^k(R^3) as polynomials; Casimir = sum_a L_a^2 with L_a = x_j d_i - x_i d_j; invariants = its kernel.
        for k, exp in ((1, 0), (2, 1), (3, 0), (4, 1)):
            mons = [m for m in it.product(range(k + 1), repeat=3) if sum(m) == k]
            pos = {m: i for i, m in enumerate(mons)}
            n = len(mons)

            def L(a):
                i, j = (a + 1) % 3, (a + 2) % 3
                M = [[F(0)] * n for _ in range(n)]
                for c, m in enumerate(mons):
                    if m[i]:
                        e = list(m); e[i] -= 1; e[j] += 1
                        M[pos[tuple(e)]][c] += m[i]
                    if m[j]:
                        e = list(m); e[j] -= 1; e[i] += 1
                        M[pos[tuple(e)]][c] -= m[j]
                return np.array(M, dtype=object)
            cas = sum(L(a).dot(L(a)) for a in range(3))
            self.assertEqual(n - frank(cas.tolist()), exp)

    def test_stabilisers_and_axis_selection(self):
        O, Oh = close((C3, RZ)), close((C3, RZ, MINUS))
        stab = lambda G, X: [g for g in G if (g.dot(X).dot(g.T) == X).all()]
        d123, d112 = np.diag([1, 2, 3]).astype(object), np.diag([1, 1, 2]).astype(object)
        s = stab(O, d123)
        self.assertEqual((len(s), len(stab(Oh, d123)), len(stab(O, d112)), len(stab(Oh, d112))), (4, 8, 8, 16))
        self.assertTrue(all(any(g[a][a] == -1 for g in s) for a in range(3)))   # every eigenline is reversed
        self.assertTrue(any(g[2][2] == -1 for g in stab(O, d112)))               # z-axis selected only projectively
        # no group element-wide fixed vector: cubic groups are irreducible on R^3
        for gens in GROUPS.values():
            rows = [list(r) for g in gens for r in (g - np.eye(3, dtype=object))]
            self.assertEqual(frank(rows), 3)
        # xyz: T- and Td-invariant pseudo-scalar, odd under the quarter turn and under -1.
        for g, sign in ((C3, 1), (D1, 1), (SXY, 1), (RZ, -1), (MINUS, -1)):
            x = np.array([1, 2, 5], dtype=object)
            y = g.T.dot(x)
            self.assertEqual(y[0] * y[1] * y[2], sign * x[0] * x[1] * x[2])


# ======================================================================= T927 abelian descent
GEN = {'c': (1, 0), 'A': (0, 1), 'F': (0, 2), 'dc': (1, 1)}
ORDER = ['c', 'A', 'F', 'dc']


def tdeg(g):
    return sum(GEN[g])


def normal(word):
    """Sort a word of generators into c A F dc order with Koszul signs; return (sign, word) or (0, None)."""
    w = list(word)
    sign = 1
    for i in range(len(w)):
        for j in range(len(w) - 1 - i):
            if ORDER.index(w[j]) > ORDER.index(w[j + 1]):
                if tdeg(w[j]) % 2 and tdeg(w[j + 1]) % 2:
                    sign = -sign
                w[j], w[j + 1] = w[j + 1], w[j]
    if w.count('c') > 1 or w.count('A') > 1 or w.count('F') > 3 or w.count('dc') > 1:
        return 0, None
    return sign, tuple(w)


def pmul(p, q):
    out = {}
    for a, x in p.items():
        for b, y in q.items():
            s, w = normal(a + b)
            if s:
                out[w] = out.get(w, 0) + s * x * y
    return {k: v for k, v in out.items() if v}


def padd(*ps):
    out = {}
    for p in ps:
        for k, v in p.items():
            out[k] = out.get(k, 0) + v
    return {k: v for k, v in out.items() if v}


def pscale(p, s):
    return {k: s * v for k, v in p.items() if s * v}


DIFF = {False: {'c': {('dc',): 1}, 'A': {('F',): 1}, 'F': {}, 'dc': {}},
        True: {'c': {}, 'A': {('dc',): -1}, 'F': {}, 'dc': {}}}


def derive(p, brst):
    out = {}
    for word, coef in p.items():
        for i, g in enumerate(word):
            pre = sum(tdeg(x) for x in word[:i])
            term = pmul(pmul({word[:i]: 1}, DIFF[brst][g]), {word[i + 1:]: 1})
            out = padd(out, pscale(term, coef * (-1) ** pre))
    return out


def all_monomials():
    out = []
    for a, b, f, e in it.product((0, 1), (0, 1), range(4), (0, 1)):
        out.append(('c',) * a + ('A',) * b + ('F',) * f + ('dc',) * e)
    return out


class AbelianDescent(unittest.TestCase):
    def test_algebra_axioms_on_all_32_monomials(self):
        mons = all_monomials()
        self.assertEqual(len(mons), 32)
        deg = lambda w: sum(tdeg(g) for g in w)
        for x in mons:
            for y in mons:
                X, Y = {x: 1}, {y: 1}
                self.assertEqual(pmul(X, Y), pscale(pmul(Y, X), (-1) ** (deg(x) * deg(y))))
                for brst in (False, True):
                    self.assertEqual(derive(pmul(X, Y), brst), padd(pmul(derive(X, brst), Y), pscale(pmul(X, derive(Y, brst)), (-1) ** deg(x))))
                for z in mons:
                    Z = {z: 1}
                    self.assertEqual(pmul(pmul(X, Y), Z), pmul(X, pmul(Y, Z)))
            dx, sx = derive({x: 1}, False), derive({x: 1}, True)
            self.assertEqual(derive(dx, False), {})
            self.assertEqual(derive(sx, True), {})
            self.assertEqual(padd(derive(dx, True), derive(sx, False)), {})
            bid = lambda w: (sum(GEN[g][0] for g in w), sum(GEN[g][1] for g in w))
            for w in dx:
                self.assertEqual(bid(w), (bid(x)[0], bid(x)[1] + 1))
            for w in sx:
                self.assertEqual(bid(w), (bid(x)[0] + 1, bid(x)[1]))

    def test_descent_identities(self):
        AFF, cFF, F3 = {('A', 'F', 'F'): 1}, {('c', 'F', 'F'): 1}, {('F', 'F', 'F'): 1}
        self.assertEqual(derive(AFF, False), F3)
        self.assertEqual(padd(derive(AFF, True), derive(cFF, False)), {})
        self.assertEqual(derive(cFF, True), {})
        self.assertEqual(derive(F3, False), {})


class CubicTraceAndCasimirs(unittest.TestCase):
    def setUp(self):
        self.d, self.db, self.su3, self.alpha, self.ln = s36.native_slot_ops()

    def test_real_trace_vanishes_complex_trace_kappa(self):
        gens = self.su3
        for X in gens:
            self.assertTrue((X.T == -X).all())
        k = len(gens)
        for a, b, c in it.product(range(k), repeat=3):
            self.assertEqual(np.trace((gens[a].dot(gens[b]) + gens[b].dot(gens[a])).dot(gens[c])), 0)
        B = [[-np.trace(gens[a].dot(gens[b])) for b in range(k)] for a in range(k)]
        Bi = np.array(_inv2(B), dtype=object)
        for s in (-1, 1):
            I = self.ln * s
            d = np.zeros((k, k, k), dtype=object)
            for a, b, c in it.product(range(k), repeat=3):
                d[a, b, c] = F(np.trace(I.dot(gens[a]).dot(gens[b].dot(gens[c]) + gens[c].dot(gens[b]))), -2)
            up = np.einsum('ad,be,cf,def->abc', Bi, Bi, Bi, d)
            kappa = sum(d[a, b, c] * up[a, b, c] for a, b, c in it.product(range(k), repeat=3))
            self.assertEqual(kappa, F(10, 3))
        # weak complex cubic trace on E (x) E vanishes: (X(x)1), I = 1 (x) L_n, tr(L_n) = 0.
        self.assertEqual(np.trace(self.ln), 0)

    def test_casimir_block_values_and_minimisers(self):
        cw = -sum(x.dot(x) for x in self.d)
        cb = -sum(x.dot(x) for x in self.db)
        k = len(self.su3)
        B = [[-np.trace(self.su3[a].dot(self.su3[b])) for b in range(k)] for a in range(k)]
        Bi = _inv2(B)
        cs = -sum(Bi[a][b] * self.su3[a].dot(self.su3[b]) for a in range(k) for b in range(k))
        I8 = np.eye(8, dtype=object)
        # slot-1 blocks as joint eigenspaces of (cw, cb); slot-2 blocks as eigenspaces of cs.
        def eig(M, lam):
            return nullspace((M - lam * I8).tolist(), 8)
        # V: cw = 3 (dim 4); R: cw = cb = 0 (dim 1); L: cw = 0, cb = 8 (dim 3). Blocks are joint eigenspaces.
        joint = lambda lw, lb: nullspace((cw - lw * I8).tolist() + (cb - lb * I8).tolist(), 8)
        self.assertEqual((len(eig(cw, 3)), len(joint(0, 0)), len(joint(0, 8))), (4, 1, 3))
        weak = {'R': 0, 'L': 0, 'V': 3}
        sing, trip = eig(cs, 0), eig(cs, F(4, 3))
        self.assertEqual((len(sing), len(trip)), (2, 6))
        colour = {'s': F(0), 'k': F(4, 3)}
        blocks = [(a, b) for b in ('s', 'k') for a in ('R', 'L', 'V')]
        cval = [colour[b] for a, b in blocks]
        wval = [weak[a] for a, b in blocks]
        tot = [x + y for x, y in zip(cval, wval)]
        mask = lambda vals: sum(1 << i for i, v in enumerate(vals) if v == min(vals))
        self.assertEqual((mask(cval), mask(wval), mask(tot)), (7, 27, 3))
        # the sum minimiser is NOT unique: R(x)s and L(x)s tie; no selector without extra data.
        self.assertEqual(bin(mask(tot)).count('1'), 2)


# ======================================================================= T928 Dixon
def dixon():
    T = s36.c.AT

    def mul(a, b):
        ba, aa = divmod(a, 64)
        bb, ab = divmod(b, 64)
        v = T[aa][ab]
        return (-1 if ba and ab % 8 >= 4 else 1) * (1 if v > 0 else -1), ((ba + bb) % 2) * 64 + abs(v) - 1
    return mul


def sp_left(mul, a):
    return tuple(mul(a, x) for x in range(128))


def sp_right(mul, a):
    return tuple(mul(x, a) for x in range(128))


def comp(a, b):
    out = []
    for k in range(128):
        sb, jb = b[k]
        sa, ja = a[jb]
        out.append((sa * sb, ja))
    return tuple(out)


def neg(a):
    return tuple((-s, j) for s, j in a)


def inv(a):
    out = [None] * 128
    for k, (s, j) in enumerate(a):
        out[j] = (s, k)
    return tuple(out)


ID = tuple((1, k) for k in range(128))


class DixonJq(unittest.TestCase):
    def test_real_structure_grading_and_order_zero_failure(self):
        mul = dixon()
        theta_sign = lambda a: (-1 if a % 64 >= 32 else 1) * (-1 if a % 8 >= 4 else 1)
        Th = tuple((theta_sign(k), k) for k in range(128))
        Al = tuple((-1 if k % 8 >= 4 else 1, k) for k in range(128))
        L = [sp_left(mul, b) for b in range(128)]
        Li, Le = L[32], L[36]
        for a in range(128):
            for b in range(128):
                s, k = mul(a, b)
                self.assertEqual(theta_sign(k), theta_sign(a) * theta_sign(b))
        self.assertEqual(comp(Th, Li), neg(comp(Li, Th)))
        self.assertEqual(comp(Al, Th), comp(Th, Al))
        self.assertEqual(comp(Le, Le), ID)
        self.assertEqual(comp(comp(Al, Le), Al), neg(Le))
        J = {}
        for q in (1, 2, 3):
            Lq = L[8 * q]
            J[q] = comp(Th, Lq)
            Jq, Jinv = J[q], inv(J[q])
            self.assertEqual(comp(Jq, Jq), neg(ID))
            self.assertEqual(comp(Jq, Li), neg(comp(Li, Jq)))
            self.assertEqual(comp(Jq, Le), comp(Le, Jq))
            fails = 0
            K = [comp(comp(Jq, L[b]), Jinv) for b in range(128)]
            for b in range(128):   # the would-be opposite action is a left multiplication: q Theta(b) q^-1
                s1, k1 = mul(8 * q, b)
                s2, k2 = mul(k1, 8 * q)
                c_sign = -theta_sign(b) * s1 * s2
                self.assertEqual(K[b], L[k2] if c_sign > 0 else neg(L[k2]))
            for a in range(128):
                for b in range(128):
                    if comp(L[a], K[b]) != comp(K[b], L[a]):
                        fails += 1
            self.assertEqual(fails, 8064)
            for r in (1, 2, 3):
                G = comp(Li, sp_right(mul, 8 * r))
                self.assertEqual(comp(G, G), ID)
                self.assertEqual(inv(G), G)
                self.assertEqual(comp(Jq, G), neg(comp(G, Jq)))
                self.assertEqual(sum(s for k, (s, j) in enumerate(G) if j == k), 0)
                if q == 1:
                    for b in range(128):
                        self.assertEqual(comp(G, L[b]), comp(L[b], G))


# ======================================================================= T930 Spin
def cm(a, b):
    return [[sum(a[i][k] * b[k][j] for k in range(2)) for j in range(2)] for i in range(2)]


ONE = [[1, 0], [0, 1]]
QI, QJ, QK = [[1j, 0], [0, -1j]], [[0, 1], [-1, 0]], [[0, 1j], [1j, 0]]


def qlin(a, b, c, d):
    return [[a * ONE[i][j] + b * QI[i][j] + c * QJ[i][j] + d * QK[i][j] for j in range(2)] for i in range(2)]


def cover(g):
    """Adjoint action on su(2) = span{QI,QJ,QK}: rational 3x3 matrix (entries exact for small Gaussian integers)."""
    det = g[0][0] * g[1][1] - g[0][1] * g[1][0]
    adj = [[g[1][1], -g[0][1]], [-g[1][0], g[0][0]]]
    basis = [QI, QJ, QK]
    out = [[F(0)] * 3 for _ in range(3)]
    for c, X in enumerate(basis):
        Y = cm(cm(g, X), adj)
        # coordinates: Y = y1 QI + y2 QJ + y3 QK -> y1 = Im Y00, y2 = Re Y01, y3 = Im Y01
        coords = [Y[0][0].imag, Y[0][1].real, Y[0][1].imag]
        for r in range(3):
            out[r][c] = F(int(round(coords[r]))) / F(int(round(det.real)))
    return out


class SpinCovering(unittest.TestCase):
    def test_lifts_and_plaquette_signs(self):
        q = qlin(1, 0, 0, 1)
        Rz = [[F(0), F(-1), F(0)], [F(1), F(0), F(0)], [F(0), F(0), F(1)]]
        self.assertEqual(cover(q), Rz)
        self.assertEqual(cover([[-x for x in r] for r in q]), Rz)          # both lifts +-q cover the same rotation
        self.assertEqual(cm(q, q), qlin(0, 0, 0, 2))                        # lift of R_z(pi) is k (up to scale)

        def plaquette(edges):
            prod, norm = ONE, 1
            for e in edges:
                prod = cm(e, prod)
                norm *= (e[0][0] * e[1][1] - e[0][1] * e[1][0]).real
            self.assertEqual(prod[0][1], 0)
            self.assertEqual(prod[0][0], prod[1][1])
            self.assertEqual(prod[0][0].imag, 0)
            self.assertEqual(prod[0][0].real ** 2, norm)
            return 1 if prod[0][0].real > 0 else -1
        mq = [[-x for x in r] for r in q]
        self.assertEqual(plaquette([q, q, q, q]), -1)
        self.assertEqual(plaquette([q, q, q, mq]), 1)
        self.assertEqual(plaquette([qlin(0, 1, 0, 0), qlin(0, 0, 1, 0), qlin(0, 0, 0, 1)]), 1)
        self.assertEqual(plaquette([qlin(0, 0, 0, 1), qlin(0, 0, 1, 0), qlin(0, 1, 0, 0)]), -1)
        # CP2 sectors exchange under orientation reversal (chi=3, sigma -> -sigma).
        I = lambda eps, sigma: F(-(3 + eps * sigma), 2)
        self.assertEqual((I(1, 1), I(-1, 1)), (F(-2), F(-1)))
        self.assertEqual((I(1, -1), I(-1, -1)), (I(-1, 1), I(1, 1)))


# ======================================================================= T929 Whitney assembly
def local_mass(G, k):
    """Whitney k-form mass / volume on one 4-simplex from barycentric definitions."""
    Gi = _inv2(G)
    grad = [[F(-1)] * 4] + [[F(int(i == j)) for j in range(4)] for i in range(4)]
    ip = [[sum(grad[a][i] * Gi[i][j] * grad[b][j] for i in range(4) for j in range(4)) for b in range(5)] for a in range(5)]
    faces = list(it.combinations(range(5), k + 1))
    fact = 1
    for i in range(2, k + 1):
        fact *= i
    M = [[F(0)] * len(faces) for _ in faces]
    for x, f in enumerate(faces):
        for y, g in enumerate(faces):
            tot = F(0)
            for r in range(k + 1):
                for s in range(k + 1):
                    fr = [f[i] for i in range(k + 1) if i != r]
                    gs = [g[j] for j in range(k + 1) if j != s]
                    tot += (-1) ** (r + s) * F(1 + (f[r] == g[s]), 30) * _det([[ip[a][b] for b in gs] for a in fr])
            M[x][y] = tot * fact * fact
    return faces, M


def _det(m):
    n = len(m)
    if n == 0:
        return F(1)
    a = [[F(x) for x in r] for r in m]
    d = F(1)
    for c in range(n):
        p = next((i for i in range(c, n) if a[i][c] != 0), None)
        if p is None:
            return F(0)
        if p != c:
            a[c], a[p] = a[p], a[c]
            d = -d
        d *= a[c][c]
        for i in range(c + 1, n):
            f = a[i][c] / a[c][c]
            a[i] = [x - f * y for x, y in zip(a[i], a[c])]
    return d


def assemble(G1, G2, w1, w2, k):
    glob = {}
    parts = []
    for G, w, vmap in ((G1, w1, (0, 1, 2, 3, 4)), (G2, w2, (0, 1, 2, 3, 5))):
        faces, M = local_mass(G, k)
        gf = [tuple(vmap[i] for i in f) for f in faces]
        parts.append((gf, M, w))
        for f in gf:
            glob.setdefault(f, None)
    order = sorted(glob)
    pos = {f: i for i, f in enumerate(order)}
    A = [[F(0)] * len(order) for _ in order]
    for gf, M, w in parts:
        for x, f in enumerate(gf):
            for y, g in enumerate(gf):
                A[pos[f]][pos[g]] += w * M[x][y]
    return order, A


class WhitneyAssembly(unittest.TestCase):
    def test_distinct_metrics_weights_all_degrees(self):
        G1 = [[F(int(i == j)) for j in range(4)] for i in range(4)]
        G2 = [r[:] for r in G1]
        G2[3][3] = F(4)
        G3 = [[F(2), F(1), F(0), F(1)], [F(1), F(2), F(0), F(0)], [F(0), F(0), F(1), F(0)], [F(1), F(0), F(0), F(3)]]
        G4 = [r[:] for r in G3]
        G4[3] = [F(0), F(1), F(0), F(5)]
        G4[0][3] = F(0); G4[1][3] = F(1); G4[2][3] = F(0)
        for (A, B, w1, w2) in ((G1, G2, F(1, 24), F(1, 12)), (G3, G4, F(2), F(3, 7))):
            for k, nf in zip(range(5), (6, 14, 16, 9, 2)):
                order, M = assemble(A, B, w1, w2, k)
                self.assertEqual(len(order), nf)
                self.assertTrue(all(M[i][j] == M[j][i] for i in range(nf) for j in range(nf)))
                for m in range(1, nf + 1):
                    self.assertGreater(_det([r[:m] for r in M[:m]]), 0)
        order, M = assemble(G1, G2, F(1, 24), F(1, 12), 0)
        self.assertEqual((M[0][0], M[0][5], M[5][5], M[4][5]), (F(1, 120), F(1, 360), F(1, 180), F(0)))
        self.assertEqual((_det(G1) == 576 * F(1, 24) ** 2, _det(G2) == 576 * F(1, 12) ** 2), (True, True))
        # Unit weights + identical metric reproduce the Session 39 vertex mass (degree-0 data are metric independent).
        _, U = assemble(G3, G4, 1, 1, 0)
        self.assertEqual((U[0][0], U[4][4], U[5][5], U[0][4], U[4][5]), (F(2, 15), F(1, 15), F(1, 15), F(1, 30), F(0)))

    def test_oriented_gluing(self):
        def boundary(simplex, coef):
            out = {}
            for i in range(len(simplex)):
                face = simplex[:i] + simplex[i + 1:]
                out[face] = out.get(face, 0) + coef * (-1) ** i
            return out
        tau = (0, 1, 2, 3)
        old = boundary((0, 1, 2, 3, 4), 1)[tau] + boundary((0, 1, 2, 3, 5), 1)[tau]
        new = boundary((0, 1, 2, 3, 4), 1)[tau] + boundary((0, 1, 2, 3, 5), -1)[tau]
        self.assertEqual((old, new), (2, 0))


if __name__ == '__main__':
    unittest.main()
