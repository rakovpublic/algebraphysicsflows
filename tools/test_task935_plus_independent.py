"""Session 41 (T935+) independent controls (no Java output is read).

* T935: the polarised double of the literal T911 carrier rebuilt from the Cayley-Dickson model (task935_plus_controls).
  KO signs, order zero, moduli-space dimensions by signed orbits, explicit lower-bound families, GF(p) upper bounds
  (rank_p of a row subset <= rank_Q of the full system), gauge-invariant dimensions.
* T936: the multi-factor unordered double rebuilt in a realified model (complex structure, J, swap grading as signed
  permutations); explicit D_{H,K} families verified exactly, GF(p) upper bounds on the solution dimension.
* T938: the regular Dixon bimodule commutant by signed-orbit counting on the Cayley-Dickson table C (x) H (x) O.
"""
import unittest

import numpy as np

import task935_plus_controls as t

P = t.P


def rank_upper_nullity(cols, p=P, seed=7):
    """Nullity upper bound of the integer matrix whose columns are given: m - rank_p(R A) with R random (rank_p(RA) <= rank_Q(A))."""
    if len(cols) == 0:
        return 0
    A = np.array(cols, dtype=np.float64).T
    m = A.shape[1]
    rng = np.random.default_rng(seed)
    k = min(A.shape[0], m + 40)
    R = rng.integers(0, p, size=(k, A.shape[0])).astype(np.float64)
    Am = np.mod(A, p)
    C = np.mod(R.dot(Am), p).astype(np.int64)  # exact: row length * p^2 < 2^53 for the sizes used
    assert A.shape[0] * p * p < 2 ** 53
    return m - t.rank_mod_p(C, p)


class PolarisedDoubling(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.pd = t.Polarised(1)

    def test_ko_signs_and_order_zero(self):
        pd = self.pd
        self.assertEqual(pd.signs(6), (1, -1))
        self.assertEqual(pd.signs(0), (1, 1))
        self.assertEqual(pd.signs(2), (-1, -1))
        self.assertEqual(pd.signs(4), (-1, 1))
        self.assertTrue(t.order_zero(pd))
        self.assertEqual(t.complexified_order_zero_violations(pd), 66)
        # structural lemma: generators kill the singlet on both sides and are supported on P_+ (left) / P_- (right)
        Q = pd.Q
        twoPm = pd.one - pd.chi
        for a, b in zip(pd.left2, pd.right2):
            for x in (a, b):
                self.assertFalse(x.dot(Q).any() or Q.dot(x).any())
            self.assertFalse(a.dot(twoPm).any())
            self.assertFalse(b.dot(pd.twoPplus).any())

    def test_moduli_subspace_and_family_sizes(self):
        expect = {6: (1056, 512, 32), 0: (1024, 512, 32), 2: (992, 512, 30), 4: (1024, 512, 32)}
        for ko, (s_dim, c_dim, touch) in expect.items():
            S = t.moduli_space_basis(self.pd, ko)
            comm, touching = t.explicit_family(self.pd, ko)
            self.assertEqual((len(S), len(comm), len(touching)), (s_dim, c_dim, touch), ko)

    def test_ko6_moduli_is_544_two_sided(self):
        pd = self.pd
        comm, touching = t.explicit_family(pd, 6)
        anti = t.moduli_space_basis(pd, 6, [t.conj_op(pd.chi, -1)])
        qd = np.diag(pd.Q)
        forbidden = [o for o in anti if not all(qd[r] or qd[c] for (r, c) in o)]
        self.assertEqual(len(forbidden), 512)
        # lower bound: every touching element and a spread sample of chi-even elements pass all 196 first-order checks
        sample = [t.to_dense(o, 128) for o in touching + comm[::32]]
        self.assertTrue(t.first_order_all(pd, sample))
        # upper bound: the first-order system restricted to the forbidden span has trivial kernel over GF(p), hence over Q
        rng = np.random.default_rng(11)
        combos = []
        for _ in range(2):
            x = rng.integers(-3, 4, size=14)
            y = rng.integers(-3, 4, size=14)
            combos.append((sum(int(c) * g for c, g in zip(x, pd.left2)).astype(np.float64),
                           sum(int(c) * g for c, g in zip(y, pd.right2)).astype(np.float64)))
        cols = []
        for o in forbidden:
            D = t.to_dense(o, 128).astype(np.float64)
            parts = []
            for a, b in combos:
                da = D @ a - a @ D
                parts.append(np.mod((da @ b - b @ da).ravel(), P))
            cols.append(np.concatenate(parts))
        self.assertEqual(rank_upper_nullity(cols), 0)

    def test_gauge_invariant_dimensions(self):
        pd = self.pd
        gens = [x.astype(np.float64) for x in pd.XC]
        dims = {}
        for ko in (6, 0, 2, 4):
            comm, touching = t.explicit_family(pd, ko)
            fam = comm + touching
            cols = []
            for o in fam:
                D = t.to_dense(o, 128).astype(np.float64)
                cols.append(np.mod(np.concatenate([(D @ g - g @ D).ravel() for g in gens]), P))
            # compress rows to the nonzero support first (exactness: entries are small integers)
            A = np.array(cols).T
            A = A[np.any(A != 0, axis=1)]
            dims[ko] = rank_upper_nullity(list(A.T))
        self.assertEqual(dims, {6: 2, 0: 0, 2: 0, 4: 0})
        # lower bound for KO6: two explicit gauge-invariant operators on the singlet edge (kappa and i kappa)
        comm, touching = t.explicit_family(pd, 6)
        qd = np.diag(pd.Q)
        inv = []
        for o in touching:
            if all(qd[r] and qd[c] for (r, c) in o):
                D = t.to_dense(o, 128)
                if all(not t.comm(D, g).any() for g in pd.XC):
                    inv.append(D)
        self.assertEqual(len(inv), 2)
        self.assertTrue(t.first_order_all(pd, inv))


def _unordered_double(dims):
    """Realified model of the unordered double of M_{n_1}(C)+...: returns (gens, iR, JR, SR, N) as integer arrays."""
    h = sum(d * d for d in dims)
    N = 2 * h
    off, o = [], 0
    for d in dims:
        off.append(o)
        o += d * d

    def idx(c, i, a, b):
        return c * h + off[i] + a * dims[i] + b

    def realify(A, B):
        return np.block([[A, -B], [B, A]])

    gens = []
    for i, d in enumerate(dims):
        for r in range(d):
            for s in range(d):
                E = np.zeros((N, N), dtype=np.int64)
                for c in range(2):
                    for col in range(d):
                        E[idx(c, i, r, col), idx(c, i, s, col)] = 1
                Z = np.zeros_like(E)
                gens.append(realify(E, Z))
                gens.append(realify(Z, E))
    U = np.zeros((N, N), dtype=np.int64)
    S = np.zeros((N, N), dtype=np.int64)
    for i, d in enumerate(dims):
        for a in range(d):
            for b in range(d):
                U[idx(0, i, a, b), idx(1, i, b, a)] = -1
                U[idx(1, i, a, b), idx(0, i, b, a)] = 1
                S[idx(0, i, a, b), idx(1, i, a, b)] = 1
                S[idx(1, i, a, b), idx(0, i, a, b)] = 1
    Z = np.zeros((N, N), dtype=np.int64)
    I = np.eye(N, dtype=np.int64)
    iR = np.block([[Z, -I], [I, Z]])
    JR = np.block([[U, Z], [Z, -U]])          # J = U o conj, U real
    SR = realify(S, Z)
    return gens, iR, JR, SR, N, idx


def _dhk_family(dims):
    """Exact D_{H,K} family: per factor, H Hermitian traceless and K anti-Hermitian traceless (2(n^2-1) real parameters)."""
    gens, iR, JR, SR, N, idx = _unordered_double(dims)
    fam = []
    for i, d in enumerate(dims):
        herm = []
        for a in range(d):
            for b in range(d):
                if a < b:
                    A = np.zeros((d, d), dtype=np.int64); A[a, b] = A[b, a] = 1; herm.append((A, np.zeros_like(A)))
                    B = np.zeros((d, d), dtype=np.int64); B[a, b] = 1; B[b, a] = -1; herm.append((np.zeros_like(B), B))
        for a in range(d - 1):
            A = np.zeros((d, d), dtype=np.int64); A[a, a] = 1; A[a + 1, a + 1] = -1; herm.append((A, np.zeros_like(A)))
        for (hr, hi) in herm:
            for which in ('H', 'K'):
                # K = i * (Hermitian) is anti-Hermitian
                X = (hr, hi) if which == 'H' else (-hi, hr)
                Dc_r = np.zeros((N // 1, N // 1), dtype=np.int64)
                Dc_i = np.zeros_like(Dc_r)
                h = N // 2
                for c_in in range(2):
                    for a in range(d):
                        for b in range(d):
                            col = idx(c_in, i, a, b)
                            # ad_X e_ab = X e_ab - e_ab X
                            for k in range(d):
                                for part, M in ((0, X[0]), (1, X[1])):
                                    tgt = Dc_r if part == 0 else Dc_i
                                    v1 = M[k, a]   # (X e_ab)_{kb}
                                    v2 = M[b, k]   # (e_ab X)_{ak}
                                    # block structure [[ad H, ad K], [-ad K, -ad H]]
                                    if which == 'H':
                                        sgn, c_out = (1, 0) if c_in == 0 else (-1, 1)
                                    else:
                                        sgn, c_out = (-1, 1) if c_in == 0 else (1, 0)
                                    if v1:
                                        tgt[idx(c_out, i, k, b), col] += sgn * v1
                                    if v2:
                                        tgt[idx(c_out, i, a, k), col] -= sgn * v2
                fam.append(np.block([[Dc_r, -Dc_i], [Dc_i, Dc_r]]))
    return fam


class UnorderedDoubleMultiFactor(unittest.TestCase):
    def check(self, dims):
        gens, iR, JR, SR, N, idx = _unordered_double(dims)
        Jinv = JR.T
        right = [JR.dot(g.T).dot(Jinv) for g in gens]      # J b* J^-1 (b* = transpose of the realified matrix)
        fam = _dhk_family(dims)
        expected = sum(2 * (d * d - 1) for d in dims)
        self.assertEqual(len(fam), expected)
        for D in fam:
            self.assertTrue((D == D.T).all())
            self.assertFalse(t.comm(D, iR).any())
            self.assertFalse((D.dot(SR) + SR.dot(D)).any())
            self.assertFalse(t.comm(D, JR).any())
            for a in gens:
                da = t.comm(D, a)
                for b in right:
                    self.assertFalse(t.comm(da, b).any())
        if fam:
            self.assertEqual(t.rank_mod_p(np.array([D.ravel() for D in fam])), expected)
        # upper bound: signed-orbit basis of the linear conditions, then GF(p) rank of first-order rows
        ops = [t.transpose_op(), t.conj_op(iR), t.conj_op(SR, -1), t.conj_op(JR)]
        S = t.signed_orbit_basis(2 * N, ops)
        rng = np.random.default_rng(3)
        combos = []
        for _ in range(2):
            x = rng.integers(-3, 4, size=len(gens)); y = rng.integers(-3, 4, size=len(gens))
            combos.append((sum(int(c) * g for c, g in zip(x, gens)), sum(int(c) * g for c, g in zip(y, right))))
        cols = []
        for o in S:
            D = t.to_dense(o, 2 * N)
            cols.append(np.concatenate([t.comm(t.comm(D, a), b).ravel() for a, b in combos]) % P)
        self.assertEqual(rank_upper_nullity(cols), expected)
        # no cross-factor component in the family
        h = N // 2
        fac = {}
        for i, d in enumerate(dims):
            for c in range(2):
                for a in range(d):
                    for b in range(d):
                        fac[idx(c, i, a, b)] = i
        for D in fam:
            for r, c in zip(*np.nonzero(D)):
                self.assertEqual(fac[r % N], fac[c % N])

    def test_small_cases(self):
        for dims in ([1], [2], [1, 2], [1, 1, 2]):
            self.check(dims)


class DixonRegularCommutant(unittest.TestCase):
    def test_commutants_by_signed_orbits(self):
        import session34_controls as c
        AT = c.AT
        n = len(AT)
        L = [np.array(c.left(AT, a), dtype=np.int64) for a in range(n)]
        R = [np.array(c.right(AT, a), dtype=np.int64) for a in range(n)]
        both = t.signed_orbit_basis(n, [t.conj_op(m) for m in L + R])
        left = t.signed_orbit_basis(n, [t.conj_op(m) for m in L])
        right = t.signed_orbit_basis(n, [t.conj_op(m) for m in R])
        self.assertEqual((len(both), len(left), len(right)), (2, 8, 8))
        # span{L_a} has dimension 64 > 8: no J can map the left action into the left commutant (order-zero obstruction)
        self.assertEqual(t.rank_mod_p(np.array([m.ravel() for m in L])), 64)


if __name__ == '__main__':
    unittest.main()
