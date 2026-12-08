"""Tasks103-106 independent controls. No Java source or output is imported.

Re-uses only the from-scratch Cayley-Dickson Dixon-Z2 construction of
test_task100_independent.py (itself Java-independent) and checks:
  * Task103: ||x-x*||^2 = 2(||x||^2 - tau(x^2)), ||x+x*||^2 = 2(||x||^2 + tau(x^2))
    exactly on random rational elements of both carriers; octonion moment formula
    and the penalised crossing lambda* = 6/7;
  * Task104: all 64 self-adjoint Dixon basis units are involutions; exact maximal
    clique profile {1:1,3:165,5:1152,7:1616,9:80}; the nine-clique measure has
    energy exactly 4/9; basis-diagonal pair energies are 4*(commute);
  * Task105: exact integer Clifford relations for the left and right regular
    actions of the nine generators; scalar volume element; maximality of the
    spin factor (exact rank 64);
  * Task106: centraliser dimensions 12 (J=R_e4) and 10 (J=R_e1) by exact rank
    over GF(p) for two large primes AND floating SVD; su(3)+su(2)+u(1) Killing
    pattern; |Y| ratio 3 between colour-singlet and colour-triplet sectors;
    vector-like (self-conjugate) J-complex module via the cubic su(3) trace.
"""
import unittest, itertools, importlib.util, os, random
from fractions import Fraction as F
import numpy as np

HERE = os.path.dirname(os.path.abspath(__file__))
spec = importlib.util.spec_from_file_location('t100', os.path.join(HERE, 'test_task100_independent.py'))
t = importlib.util.module_from_spec(spec); spec.loader.exec_module(t)

ZERO, ONE = F(0), F(1)

def basis128(r):
    x = t.dz(); c = r // 2
    x[c] = (ONE, ZERO) if r % 2 == 0 else (ZERO, ONE)
    return x

def flat(x):
    out = []
    for a, b in x: out += [a, b]
    return out

def unflat(v):
    return [(v[2*c], v[2*c+1]) for c in range(64)]

# exact integer structure tensor T[k][i][j] for e_i e_j (entries in {0,+-1})
_T = None
def tensor():
    global _T
    if _T is None:
        T = np.zeros((128, 128, 128), dtype=np.int64)
        B = [basis128(r) for r in range(128)]
        for i in range(128):
            for j in range(128):
                v = flat(t.dmul(B[i], B[j]))
                for k, c in enumerate(v):
                    if c != 0:
                        assert c.denominator == 1
                        T[k, i, j] = int(c)
        _T = T
    return _T

def star_matrix():
    S = np.zeros((128, 128), dtype=np.int64)
    for r in range(128):
        v = flat(t.dstar(basis128(r)))
        for k, c in enumerate(v):
            if c != 0: S[k, r] = int(c)
    return S

NINE = [3, 5, 7, 9, 2*(32+3*8+4)+1, 2*(32+2*8+4)+1, 2*(8+5), 2*(8+6), 2*(8+7)]

def rank_mod_p(A, p):
    A = np.array(A, dtype=object) % p
    A = A.astype(np.int64)
    rows, cols = A.shape; r = 0
    for c in range(cols):
        piv = None
        for i in range(r, rows):
            if A[i, c] % p != 0: piv = i; break
        if piv is None: continue
        A[[r, piv]] = A[[piv, r]]
        inv = pow(int(A[r, c]), p - 2, p)
        A[r] = (A[r] * inv) % p
        nz = np.nonzero(A[:, c])[0]
        for i in nz:
            if i != r: A[i] = (A[i] - A[i, c] * A[r]) % p
        r += 1
        if r == rows: break
    return r

def exact_rank(rows):
    M = [list(map(F, r)) for r in rows]; rank = 0
    ncol = len(M[0]) if M else 0
    for c in range(ncol):
        piv = next((i for i in range(rank, len(M)) if M[i][c] != 0), None)
        if piv is None: continue
        M[rank], M[piv] = M[piv], M[rank]
        for i in range(len(M)):
            if i != rank and M[i][c] != 0:
                f = M[i][c] / M[rank][c]
                M[i] = [a - f * b for a, b in zip(M[i], M[rank])]
        rank += 1
    return rank



def _exact_rank_q(rows):
    from fractions import Fraction as Fr
    A = [[Fr(int(x)) for x in r] for r in rows]; r = 0
    for c in range(len(A[0]) if A else 0):
        p = next((i for i in range(r, len(A)) if A[i][c] != 0), None)
        if p is None: continue
        A[r], A[p] = A[p], A[r]
        for i in range(len(A)):
            if i != r and A[i][c] != 0:
                f = A[i][c] / A[r][c]; A[i] = [a - f * b for a, b in zip(A[i], A[r])]
        r += 1
    return r


class Task103TraceForm(unittest.TestCase):
    def test_dixon_identity_on_random_rational_elements(self):
        random.seed(103)
        for _ in range(6):
            x = [(F(random.randint(-4, 4), random.randint(1, 3)), F(random.randint(-4, 4), random.randint(1, 3))) for _ in range(64)]
            xs = t.dstar(x)
            d = [(a - c, b - e) for (a, b), (c, e) in zip(x, xs)]
            s = [(a + c, b + e) for (a, b), (c, e) in zip(x, xs)]
            tau = t.dmul(x, x)[0][0]
            n2 = t.dnorm2(x)
            self.assertEqual(t.dnorm2(d), 2 * (n2 - tau))
            self.assertEqual(t.dnorm2(s), 2 * (n2 + tau))

    def test_octonion_identity_and_moment_formula(self):
        random.seed(7)
        pts = [tuple(F(random.randint(-3, 3), random.randint(1, 3)) for _ in range(8)) for _ in range(5)]
        for x in pts:
            xs = t.oconj(x); tau = t.omul(x, x)[0]; n2 = sum(c * c for c in x)
            self.assertEqual(sum((a - b) ** 2 for a, b in zip(x, xs)), 2 * (n2 - tau))
        n = len(pts)
        E = sum(sum(c * c for c in t.oadd(t.omul(x, y), t.omul(y, x))) for x in pts for y in pts) / F(n * n)
        a = sum(x[0] ** 2 for x in pts) / n
        N = [[sum(x[i] * x[j] for x in pts) / n for j in range(1, 8)] for i in range(1, 8)]
        trN = sum(N[i][i] for i in range(7)); trN2 = sum(N[i][j] ** 2 for i in range(7) for j in range(7))
        self.assertEqual(E, 4 * (a * a + trN2 + 2 * a * trN))

    def test_penalised_octonion_reduced_problem(self):
        # unit sphere: a = 1 - t, tr N = t, tr N^2 >= t^2/7; E/4 >= 1 - 6t^2/7; penalty 4 lambda t
        for lam in [F(1, 10), F(1, 2), F(6, 7), F(1), F(2)]:
            vals = [4 * (1 - F(6, 7) * tt * tt) + 4 * lam * tt for tt in [F(k, 700) for k in range(701)]]
            self.assertEqual(min(vals), min(F(4), F(4, 7) + 4 * lam))
        self.assertEqual(F(4, 7) + 4 * F(6, 7), F(4))


class Task104DixonGap(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.T = tensor(); cls.S = star_matrix()
        cls.herm = [r for r in range(128) if cls.S[r, r] == 1 and np.count_nonzero(cls.S[:, r]) == 1]

    def anti(self, a, b):
        return not np.any(self.T[:, a, b] + self.T[:, b, a])

    def test_self_adjoint_basis_units_are_involutions(self):
        self.assertEqual(len(self.herm), 64)
        for r in self.herm:
            sq = self.T[:, r, r]
            self.assertEqual(sq[0], 1); self.assertEqual(np.count_nonzero(sq), 1)

    def test_clique_profile(self):
        adj = {a: set(b for b in self.herm if b != a and self.anti(a, b)) for a in self.herm}
        counts = {}
        def bk(R, P, X):
            if not P and not X:
                counts[len(R)] = counts.get(len(R), 0) + 1; return
            u = max(P | X, key=lambda v: len(P & adj[v]))
            for v in list(P - adj[u]):
                bk(R + [v], P & adj[v], X & adj[v]); P = P - {v}; X = X | {v}
        bk([], set(self.herm), set())
        self.assertEqual(counts, {1: 1, 3: 165, 5: 1152, 7: 1616, 9: 80})

    def test_nine_clique_energy_four_ninths_and_motzkin_straus_form(self):
        for a in NINE: self.assertIn(a, self.herm)
        for a, b in itertools.combinations(NINE, 2): self.assertTrue(self.anti(a, b))
        pts = [(a, s) for a in NINE for s in (1, -1)]
        E = F(0)
        for a, s in pts:
            for b, u in pts:
                v = s * u * (self.T[:, a, b] + self.T[:, b, a])
                E += int(v @ v)
        self.assertEqual(E / F(len(pts) ** 2), F(4, 9))
        for a in self.herm[:16]:
            for b in self.herm:
                v = self.T[:, a, b] + self.T[:, b, a]
                self.assertEqual(int(v @ v), 0 if self.anti(a, b) else 4)


class Task105Clifford(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        T = tensor()
        cls.L = [T[:, a, :] for a in NINE]; cls.R = [T[:, :, a] for a in NINE]
        cls.T = T

    def test_left_and_right_clifford_relations_exact(self):
        I = np.eye(128, dtype=np.int64)
        for i in range(9):
            for j in range(9):
                tgt = 2 * I if i == j else 0 * I
                self.assertTrue(np.array_equal(self.L[i] @ self.L[j] + self.L[j] @ self.L[i], tgt))
                self.assertTrue(np.array_equal(self.R[i] @ self.R[j] + self.R[j] @ self.R[i], tgt))

    def test_volume_element_scalar(self):
        W = np.eye(128, dtype=np.int64)
        for Lm in self.L: W = W @ Lm
        self.assertTrue(np.array_equal(W, W[0, 0] * np.eye(128, dtype=np.int64)))
        self.assertIn(W[0, 0], (1, -1))

    def test_spin_factor_maximal(self):
        S = star_matrix()
        herm = [r for r in range(128) if S[r, r] == 1 and np.count_nonzero(S[:, r]) == 1]
        cols = []
        for r in herm:
            col = []
            for g in NINE: col += list(self.T[:, r, g] + self.T[:, g, r])
            cols.append(col)
        A = np.array(cols, dtype=np.int64).T
        self.assertEqual(rank_mod_p(A, 1000003), 64)


class Task106Centraliser(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        T = tensor()
        L = [T[:, a, :] for a in NINE]
        cls.gens = [L[a] @ L[b] for a, b in itertools.combinations(range(9), 2)]  # 2 x so(9) basis, integer
        cls.T = T

    def centraliser(self, b):
        J = self.T[:, :, b]
        self.assertTrue(np.array_equal(J @ J, -np.eye(128, dtype=np.int64)))
        A = np.array([(g @ J - J @ g).ravel() for g in self.gens], dtype=np.int64).T
        nz = np.nonzero(np.any(A != 0, axis=1))[0]; A = A[nz]
        r1 = rank_mod_p(A, 1000003); r2 = rank_mod_p(A, 998244353)
        G = A.T.astype(object) @ A.astype(object)      # exact integer Gram matrix; rank(A) = rank(A^T A) over Q
        rf = _exact_rank_q(G.tolist())                   # session 16 audit: was float matrix_rank
        self.assertEqual(r1, r2); self.assertEqual(r1, rf)
        return 36 - r1, J

    def test_so9_dimension(self):
        G = np.array([g.ravel() for g in self.gens], dtype=np.int64).T
        G = G[np.nonzero(np.any(G != 0, axis=1))[0]]
        self.assertEqual(rank_mod_p(G, 1000003), 36)

    def test_e4_and_e1_centraliser_dimensions(self):
        self.assertEqual(self.centraliser(8)[0], 12)
        self.assertEqual(self.centraliser(2)[0], 10)

    def test_standard_model_pattern_and_vector_like_module(self):
        J = self.T[:, :, 8].astype(float)
        gens = [g.astype(float) / 2 for g in self.gens]
        A = np.array([(g @ J - J @ g).ravel() for g in gens]).T
        # A is tall (16384x36); the unused full U would allocate >2 GiB.
        # Reduced SVD retains the SAME complete 36x36 V^t and its nullspace.
        u, s, vt = np.linalg.svd(A, full_matrices=False)
        null = vt[np.sum(s > 1e-8):]
        Cb = [sum(c * g for c, g in zip(v, gens)) for v in null]
        n = len(Cb); self.assertEqual(n, 12)
        B = np.array([b.ravel() for b in Cb]).T
        co = lambda X: np.linalg.lstsq(B, X.ravel(), rcond=None)[0]
        ad = np.zeros((n, n, n))
        for i in range(n):
            for j in range(n): ad[i][:, j] = co(Cb[i] @ Cb[j] - Cb[j] @ Cb[i])
        K = np.array([[np.trace(ad[i] @ ad[j]) for j in range(n)] for i in range(n)])
        w, V = np.linalg.eigh(K)
        groups = {}
        for val, vec in zip(w, V.T): groups.setdefault(round(val, 6), []).append(sum(c * g for c, g in zip(vec, Cb)))
        self.assertEqual(sorted(len(v) for v in groups.values()), [1, 3, 8])
        su3 = max(groups.values(), key=len)
        Y = [v for v in groups.values() if len(v) == 1][0][0]
        y2 = np.round(np.linalg.eigvalsh(-(Y @ Y)) / np.min(np.linalg.eigvalsh(-(Y @ Y))), 6)
        vals, cnt = np.unique(y2, return_counts=True)
        self.assertEqual(list(vals), [1.0, 9.0]); self.assertEqual(list(cnt), [96, 32])
        # NUMERICAL (P1): su3 here comes from a float Killing-form eigendecomposition; the exact colour kernel
        # is certified natively (Java exact tests). This float rank is evidence only, not a certificate.
        colour_kernel = 128 - np.linalg.matrix_rank(np.vstack(su3), tol=1e-8)
        self.assertEqual(colour_kernel, 32)
        H = J @ Y
        ev, U = np.linalg.eigh((H + H.T) / 2)
        small = np.min(np.abs(ev))
        Vp = U[:, np.abs(ev - small) < 1e-6]; Vm = U[:, np.abs(ev + small) < 1e-6]
        X = su3[0] + 0.37 * su3[3] + 0.11 * su3[5]; h = -J @ X
        tp = np.trace(Vp.T @ h @ h @ h @ Vp); tm = np.trace(Vm.T @ h @ h @ h @ Vm)
        self.assertGreater(abs(tp), 1e-3)
        self.assertAlmostEqual(tp, -tm, places=8)   # 3 and 3-bar paired: vector-like


if __name__ == '__main__':
    unittest.main(verbosity=2)
