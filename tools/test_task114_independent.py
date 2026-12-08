"""Task114-118 independent controls; imports no Java source or results.
P1/P4: index rigidity of a twisted cochain operator under RANDOM non-flat orthogonal
transport (own strips, numpy ranks) and the on-site index law. P2/P5: own order-complex
homology of 2-dimensional orders (ordinal sums of antichains are spheres). P3/P6: the
n=1 CFS Lagrangian (own eigenvalue implementation) is invariant under complex conjugation
while Im tr(xyz)=2 v1.(v2 x v3) is reversed. SM: weak-isotypic chiral indices have
opposite signs, which the uniform-sign law forbids.
Run OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p test_task114_independent.py -v.
"""
import unittest, itertools
import numpy as np
from test_task113_independent import strip, boundaries

def rand_orth(rng, n=8):
    q, r = np.linalg.qr(rng.normal(size=(n, n)))
    return q * np.sign(np.diag(r))

def twisted_A(n, edges, faces, rng, fibre=8, flat=False):
    d1, d2 = boundaries(n, edges, faces)          # d1: V x E (vertex-edge), d2: E x F
    E, Fc = len(edges), len(faces)
    A = np.zeros((fibre * E, fibre * (n + Fc)))
    I = np.eye(fibre)
    for k in range(E):
        U = I if flat else rand_orth(rng, fibre)
        for a in range(n):
            s = d1[a, k]
            if s: A[fibre*k:fibre*k+fibre, fibre*a:fibre*a+fibre] = s * (U if s > 0 else I)
    for g in range(Fc):
        W = I if flat else rand_orth(rng, fibre)
        first = True
        for k in range(E):
            s = d2[k, g]
            if s:
                A[fibre*k:fibre*k+fibre, fibre*(n+g):fibre*(n+g)+fibre] = s * ((W if first else I).T)
                first = False
    return A, d1.shape[1], d2.shape[1]

def rank(M):
    """Session 16 audit: EXACT Fraction rank whenever M is integral (flat transports, homology boundaries);
    only the random real-orthogonal transports remain numerical (P1) - see the exact Cayley companion test."""
    M = np.asarray(M)
    if np.all(np.abs(M - np.round(M)) == 0):
        return exact_rank([[int(x) for x in r] for r in np.round(M).astype(np.int64)])
    return int(np.linalg.matrix_rank(M, tol=1e-9))

def exact_rank(rows):
    from fractions import Fraction as Fr
    A = [[Fr(x) for x in r] for r in rows]; r = 0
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

def cayley_orth(rng, n=8):
    """Exact RATIONAL orthogonal matrix (I-S)(I+S)^{-1} from a random integer skew S, as Fractions."""
    from fractions import Fraction as Fr
    S = rng.integers(-3, 4, size=(n, n)); S = np.triu(S, 1); S = S - S.T
    I = [[Fr(int(i == j)) for j in range(n)] for i in range(n)]
    P = [[I[i][j] + int(S[i, j]) for j in range(n)] for i in range(n)]
    Mm = [[I[i][j] - int(S[i, j]) for j in range(n)] for i in range(n)]
    # invert P exactly
    A = [r[:] + I[k][:] for k, r in enumerate(P)]
    for c in range(n):
        p = next(i for i in range(c, n) if A[i][c] != 0); A[c], A[p] = A[p], A[c]
        pv = A[c][c]; A[c] = [x / pv for x in A[c]]
        for i in range(n):
            if i != c and A[i][c] != 0:
                f = A[i][c]; A[i] = [a - f * b for a, b in zip(A[i], A[c])]
    Pinv = [r[n:] for r in A]
    return [[sum(Mm[i][k] * Pinv[k][j] for k in range(n)) for j in range(n)] for i in range(n)]

class IndexRigidity(unittest.TestCase):
    def test_random_nonflat_transport_preserves_index(self):
        rng = np.random.default_rng(114)
        for layers, per in (([3, 3], True), ([3, 4], True), ([2, 2], False), ([3, 3, 3], True), ([2, 3, 2], False)):
            n, edges, faces = strip(layers, per)
            chi = n - len(edges) + len(faces)
            for trial in range(3):
                A, E, Fc = twisted_A(n, edges, faces, rng)
                r = rank(A)
                ev, od = 8 * (n + Fc) - r, 8 * E - r
                self.assertEqual(ev - od, 8 * chi)
                # non-flat: d1_nabla d0_nabla != 0
                d0 = A[:, :8 * n]; d1t = A[:, 8 * n:]
                self.assertGreater(np.abs(d1t.T @ d0).max(), 1e-6)
            Af, _, _ = twisted_A(n, edges, faces, rng, flat=True)
            rf = rank(Af)
            self.assertEqual((8 * (n + Fc) - rf) - (8 * len(edges) - rf), 8 * chi)

    def test_exact_cayley_nonflat_transport_preserves_index(self):
        """Session 16: EXACT version (rational Cayley transports, Fraction ranks) of the rigidity check."""
        from fractions import Fraction as Fr
        rng = np.random.default_rng(1160)
        for layers, per in (([3, 3], True), ([2, 2], False)):
            n, edges, faces = strip(layers, per)
            d1, d2 = boundaries(n, edges, faces); E, Fc = len(edges), len(faces); f = 8
            I = [[Fr(int(i == j)) for j in range(f)] for i in range(f)]
            A = [[Fr(0)] * (f * (n + Fc)) for _ in range(f * E)]
            for k in range(E):
                U = cayley_orth(rng, f)
                for a in range(n):
                    s = int(d1[a, k])
                    if s:
                        B = U if s > 0 else I
                        for i in range(f):
                            for j in range(f): A[f * k + i][f * a + j] = s * B[i][j]
            for g in range(Fc):
                W = cayley_orth(rng, f); first = True
                for k in range(E):
                    s = int(d2[k, g])
                    if s:
                        B = W if first else I; first = False
                        for i in range(f):
                            for j in range(f): A[f * k + i][f * (n + g) + j] = s * B[j][i]
            r = exact_rank(A); chi = n - E + Fc
            self.assertEqual((f * (n + Fc) - r) - (f * E - r), f * chi)
            d0 = [row[:f * n] for row in A]; d1t = [row[f * n:] for row in A]
            prod = [[sum(d1t[k][i] * d0[k][j] for k in range(f * E)) for j in range(f * n)] for i in range(f * Fc)]
            self.assertTrue(any(x != 0 for row in prod for x in row))      # genuinely non-flat

    def test_on_site_index_law(self):
        rng = np.random.default_rng(115)
        for layers, per in (([3, 3], True), ([4, 5, 4], True), ([2, 2], False), ([3, 3], False), ([2, 3, 2], False)):
            n, edges, faces = strip(layers, per)
            use = {}
            for f in faces:
                for e in itertools.combinations(f, 2): use[e] = use.get(e, 0) + 1
            bd = sum(1 for c in use.values() if c == 1)
            V, E, Fc = n, len(edges), len(faces); chi = V - E + Fc
            self.assertEqual(3 * Fc, 2 * E - bd)
            for _ in range(10):
                m0, m1, m2 = (int(x) for x in rng.integers(0, 6, 3))
                ind = V * m0 - E * m1 + Fc * m2
                self.assertEqual(2 * ind, 2 * chi * m0 + Fc * (m0 - 3 * m1 + 2 * m2) + bd * (m0 - m1))

    def test_standard_model_virtual_index_is_not_a_multiple_of_a_representation(self):
        # Dirac convention (hypothesis of Corollary 114.4): D is J-linear and J commutes with Gamma,
        # so left and right zero modes are compared as J-complex reps. One generation:
        doublets = 3 + 1          # Q_L (3 colours), L_L
        singlets = -(3 + 3 + 1)   # u_R, d_R, e_R  (nu_R would add -1)
        self.assertGreater(doublets, 0); self.assertLess(singlets, 0)
        # uniform-sign law: ind_pi = chi * m(pi), m(pi) >= 0 -> no chi realises both signs
        for chi in range(-5, 6):
            for md in range(0, 5):
                for ms in range(0, 9):
                    self.assertFalse(chi * md > 0 and chi * ms < 0)

def order_betti(n, prec):
    chains = [[(a,) for a in range(n)]]
    while True:
        nxt = [c + (b,) for c in chains[-1] for b in range(n) if prec(c[-1], b)]
        if not nxt: break
        chains.append(nxt)
    idx = [{c: i for i, c in enumerate(L)} for L in chains]
    ranks = [0] * (len(chains) + 1)
    for k in range(1, len(chains)):
        M = np.zeros((len(chains[k-1]), len(chains[k])))
        for j, c in enumerate(chains[k]):
            for o in range(len(c)): M[idx[k-1][c[:o] + c[o+1:]], j] = (-1) ** o
        ranks[k] = rank(M)
    return [len(chains[k]) - ranks[k] - ranks[k+1] for k in range(len(chains))], [len(L) for L in chains]

class TwoDimensionalOrders(unittest.TestCase):
    def test_expected_euler_characteristic_is_one_minus_laguerre(self):
        from fractions import Fraction
        from math import comb, factorial
        for n in range(1, 7):
            tot = Fraction(0); cnt = 0
            for p in itertools.permutations(range(n)):
                _, c = order_betti(n, lambda a, bb: a < bb and p[a] < p[bb])
                tot += sum((-1) ** i * x for i, x in enumerate(c)); cnt += 1
            lag = sum(Fraction(comb(n, j) * (-1) ** j, factorial(j)) for j in range(n + 1))
            self.assertEqual(tot / cnt, 1 - lag)

    def test_ordinal_sums_of_antichains_are_spheres(self):
        for k in range(1, 5):
            p = [x for i in range(k) for x in (2*i+1, 2*i)]
            b, c = order_betti(2*k, lambda a, bb: a < bb and p[a] < p[bb])
            want = [2] if k == 1 else [1] + [0] * (k - 2) + [1]
            self.assertEqual(b, want)
            self.assertEqual(sum((-1)**i * x for i, x in enumerate(c)), sum((-1)**i * x for i, x in enumerate(b)))

    def test_cone_is_contractible(self):
        p = [0, 2, 1, 4, 3, 5]
        b, _ = order_betti(6, lambda a, bb: a < bb and p[a] < p[bb])
        self.assertEqual(b[0], 1); self.assertTrue(all(x == 0 for x in b[1:]))

PAULI = [np.array([[0, 1], [1, 0]], complex), np.array([[0, -1j], [1j, 0]]), np.array([[1, 0], [0, -1]], complex)]

def herm(a, v):
    return a * np.eye(2) + sum(v[i] * PAULI[i] for i in range(3))

def lagr(x, y):
    lam = np.linalg.eigvals(x @ y)
    # n=1 causal Lagrangian (1/4) sum_{i,j} (|l_i|-|l_j|)^2: a function of |eigenvalues| only
    return 0.25 * sum((abs(l1) - abs(l2)) ** 2 for l1 in lam for l2 in lam)

class CfsMirror(unittest.TestCase):
    def test_lagrangian_conjugation_invariant_triple_trace_odd(self):
        rng = np.random.default_rng(118)
        for _ in range(200):
            xs = []
            for _ in range(3):
                v = rng.normal(size=3); a = rng.uniform(-1, 1) * np.linalg.norm(v)
                xs.append((a, v))
            X = [herm(a, v) for a, v in xs]; C = [x.conj() for x in X]
            for i in range(3):
                for j in range(3):
                    self.assertAlmostEqual(lagr(X[i], X[j]), lagr(C[i], C[j]), places=9)
            t = np.trace(X[0] @ X[1] @ X[2]); s = np.trace(C[0] @ C[1] @ C[2])
            self.assertAlmostEqual(t.imag, -s.imag, places=9)
            self.assertAlmostEqual(t.real, s.real, places=9)
            det = np.dot(xs[0][1], np.cross(xs[1][1], xs[2][1]))
            self.assertAlmostEqual(t.imag, 2 * det, places=9)

if __name__ == "__main__":
    unittest.main()
