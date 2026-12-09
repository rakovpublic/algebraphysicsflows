"""Session 21 (Tasks 440-713) independent controls.

Every check here uses a construction that does NOT call the Java engine: Cayley-Dickson octonions (a different basis/sign convention from
the native table), a representation-theoretic sector model, floating-point linear algebra and brute-force enumeration.  They control the
exact Java certificates of Task440To713CampaignExactTest by a genuinely different method.
"""
import itertools
import unittest
from fractions import Fraction as Fr

import numpy as np

# ---------------------------------------------------------------- Cayley-Dickson algebras (independent of the native table)


def cd_mult(a, b):
    n = len(a)
    if n == 1:
        return a * b
    h = n // 2
    p, q, r, s = a[:h], a[h:], b[:h], b[h:]
    conj = lambda x: np.concatenate([x[:1], -x[1:]]) if len(x) > 1 else x
    return np.concatenate([cd_mult(p, r) - cd_mult(conj(s), q), cd_mult(s, p) + cd_mult(q, conj(r))])


def basis(n, i):
    e = np.zeros(n)
    e[i] = 1.0
    return e


def mult_table(n):
    T = np.zeros((n, n, n))
    for i in range(n):
        for j in range(n):
            T[i, j] = cd_mult(basis(n, i), basis(n, j))
    return T


OCT = mult_table(8)


def Lmat(u):
    return np.einsum('i,ijk->kj', u, OCT)


def Rmat(u):
    return np.einsum('j,ijk->ki', u, OCT)


def nullspace(A, tol=1e-9):
    u, s, vt = np.linalg.svd(A, full_matrices=True)
    r = int(np.sum(s > tol))
    return vt[r:]


def derivations(T):
    n = T.shape[0]
    rows = []
    for a in range(n):
        for b in range(n):
            for k in range(n):
                r = np.zeros((n, n))  # D[k, c] unknown: D(e_c) = sum_k D[k,c] e_k
                r[k, :] += T[a, b]           # D(e_a e_b)_k
                r[:, a] -= T[:, b, k]        # (D e_a) e_b
                r[:, b] -= T[a, :, k]        # e_a (D e_b)
                rows.append(r.ravel())
    return [v.reshape(n, n) for v in nullspace(np.array(rows))]


G2 = derivations(OCT)


def casimir(X):
    G = np.array([[np.sum(a * b) for b in G2] for a in G2])
    Gi = np.linalg.inv(G)
    out = np.zeros_like(X)
    for i, a in enumerate(G2):
        for j, b in enumerate(G2):
            out -= Gi[i, j] * (a @ (b @ X - X @ b) - (b @ X - X @ b) @ a)
    return out


def stab_dim(X):
    A = np.array([(d @ X - X @ d).ravel() for d in G2]).T
    return 14 - np.linalg.matrix_rank(A, 1e-9)


class ComplexStructureSelection(unittest.TestCase):
    def test_casimir_spectrum_and_argmin(self):
        self.assertEqual(len(G2), 14)
        e7 = basis(8, 7)
        lam1 = np.sum(casimir(Lmat(e7)) * Lmat(e7)) / np.sum(Lmat(e7) ** 2)
        lam2 = np.sum(casimir(G2[0]) * G2[0]) / np.sum(G2[0] ** 2)
        self.assertAlmostEqual(lam2 / lam1, 2.0, places=9)
        for u in range(1, 8):
            for M in (Lmat(basis(8, u)), Rmat(basis(8, u))):
                self.assertTrue(np.allclose(casimir(M), lam1 * M))
        rng = np.random.default_rng(1)
        Fmin = 8 * lam1
        for _ in range(20):
            O, _ = np.linalg.qr(rng.normal(size=(8, 8)))
            J = O @ Lmat(e7) @ O.T
            self.assertTrue(np.allclose(J @ J, -np.eye(8)))
            self.assertGreaterEqual(np.sum(J * casimir(J)), Fmin - 1e-9)
        # J = L_u + t R_u is a complex structure only for t = 0 (Lemma T442), numerically on a grid
        for t in np.linspace(-1.5, 1.5, 31):
            J = Lmat(e7) + t * Rmat(e7)
            if abs(t) > 1e-12:
                self.assertFalse(np.allclose(J @ J, -np.eye(8)))
        self.assertEqual(stab_dim(Lmat(e7)), 8)
        self.assertEqual(stab_dim(Rmat(e7)), 8)

    def test_conjugation_exchanges_left_and_right(self):
        C = np.diag([1.0] + [-1.0] * 7)
        for d in G2:
            self.assertTrue(np.allclose(C @ d, d @ C))
        for u in range(1, 8):
            self.assertTrue(np.allclose(C @ Lmat(basis(8, u)) @ C, -Rmat(basis(8, u))))

# ---------------------------------------------------------------- sector model (representation theory, no matrices)


def anomaly(blocks, y):
    """blocks: list of (chi, colour dim, doublet?) with charges y per weak component (two per block)."""
    g = c3 = c2 = cub = Fr(0)
    for (chi, c, d), (y0, y1) in zip(blocks, y):
        for q in (y0, y1):
            g += chi * c * q
            cub += chi * c * q ** 3
            if c == 3:
                c3 += chi * q
            if d:
                c2 += chi * c * q
    return g, c3, c2, cub


class ProtectionAndHypercharge(unittest.TestCase):
    def test_protection_census(self):
        prot = []
        for bits in range(1, 16):
            cL, sL, cR, sR = bits & 1, (bits >> 1) & 1, (bits >> 2) & 1, (bits >> 3) & 1
            # Hom_{su3+su2}(V_L, V_R) = 0 iff the colour blocks and the singlet blocks carry inequivalent su(2) representations
            protected = cL != cR and sL != sR
            witten = (3 * cL + sL + 3 * cR + sR) % 2 == 0
            if protected:
                prot.append((bits, witten))
        self.assertEqual(sorted(b for b, _ in prot), [3, 6, 9, 12])
        self.assertTrue(all(w for _, w in prot))

    def test_cubic_factorisation_three_planes(self):
        SM = [(1, 3, 1), (1, 1, 1), (-1, 3, 0), (-1, 1, 0)]
        rng = np.random.default_rng(5)
        for _ in range(40):
            Q, a, b = (Fr(int(x), int(m)) for x, m in zip(rng.integers(-6, 7, 3), rng.integers(1, 5, 3)))
            y = [(Q, Q), (-3 * Q, -3 * Q), (Q + a, Q - a), (-3 * Q - b, -3 * Q + b)]   # R singlet: (nu, e)
            g, c3, c2, cub = anomaly(SM, y)
            self.assertEqual((g, c3, c2), (0, 0, 0))
            self.assertEqual(cub, 18 * Q * (b * b - a * a))
        ySM = [(Fr(1, 6),) * 2, (Fr(-1, 2),) * 2, (Fr(2, 3), Fr(-1, 3)), (Fr(0), Fr(-1))]
        self.assertEqual(anomaly(SM, ySM), (0, 0, 0, 0))

    def test_majorana_ray_selection(self):
        # sectors and (Y_SM, B-L) charges; candidate same-chirality colour-singlet pairs from su(2) invariant theory
        ySM = {'L': Fr(-1, 2), 'nu': Fr(0), 'e': Fr(-1)}
        yBL = {'L': Fr(-1), 'nu': Fr(-1), 'e': Fr(-1)}
        cands = [('nu', 'nu'), ('e', 'e'), ('e', 'nu'), ('L', 'L')]
        rays = set()
        for s, t in cands:
            fx, fz = ySM[s] + ySM[t], yBL[s] + yBL[t]
            x, z = fz, -fx
            rays.add((Fr(1), z / x) if x != 0 else (Fr(0), Fr(1)))
        def left_blind(x, z):
            return x / 6 + z / 3 == 0 and -x / 2 - z == 0
        normal = {r for r in rays if not left_blind(*r)}
        self.assertEqual(len(rays), 3)
        self.assertEqual(len(normal), 2)
        self.assertIn((Fr(1), Fr(0)), normal)          # Y_SM
        self.assertIn((Fr(1), Fr(-1)), normal)         # Y_SM - (B-L): the R-label swap image

# ---------------------------------------------------------------- order zero / first order (floating point, different code path)


def kron(*a):
    r = np.eye(1)
    for x in a:
        r = np.kron(r, x)
    return r


SIG = [np.array([[0, 1], [1, 0]], complex), np.array([[0, -1j], [1j, 0]]), np.array([[1, 0], [0, -1]], complex)]
GM = [np.array([[0, 1, 0], [1, 0, 0], [0, 0, 0]]), np.array([[0, -1j, 0], [1j, 0, 0], [0, 0, 0]]), np.diag([1, -1, 0]),
      np.array([[0, 0, 1], [0, 0, 0], [1, 0, 0]]), np.array([[0, 0, -1j], [0, 0, 0], [1j, 0, 0]]),
      np.array([[0, 0, 0], [0, 0, 1], [0, 1, 0]]), np.array([[0, 0, 0], [0, 0, -1j], [0, 1j, 0]]), np.diag([1, 1, -2]) / np.sqrt(3)]


def emb3(m):
    x = np.zeros((4, 4), complex)
    x[1:, 1:] = m
    return x


def fo_dim(rho, sig):
    eqs = []
    for (rL, rR) in rho:
        for (sL, sR) in sig:
            cols = []
            for p in range(64):
                E = np.zeros((8, 8), complex)
                E[p // 8, p % 8] = 1
                X = E @ rL - rR @ E
                cols.append((X @ sL - sR @ X).ravel())
            eqs.extend(np.array(cols).T)
    s = np.linalg.svd(np.array(eqs), compute_uv=False)
    return 64 - int(np.sum(s > 1e-9))


class OrderZeroFirstOrder(unittest.TestCase):
    def test_first_order_dimensions(self):
        I8, Z = np.eye(8), np.zeros((8, 8))
        su2 = [(kron(np.eye(4), s / 2j), Z) for s in SIG]
        t3r = (Z, 1j * kron(np.eye(4), np.diag([.5, -.5])))
        su3 = [(1j * kron(emb3(m), np.eye(2)) / 2,) * 2 for m in GM]
        bl = (1j * kron(np.diag([-1, 1 / 3, 1 / 3, 1 / 3]), np.eye(2)),) * 2
        one = (I8, I8)
        rho = su2 + [t3r, one]
        sig = su3 + [bl, one]
        self.assertEqual(fo_dim(rho, sig), 8)
        self.assertEqual(fo_dim(sig, rho), 8)
        self.assertEqual(fo_dim(rho + sig, [one]), 64)

    def test_real_structure_is_trivial_on_the_diagonal_representation(self):
        rng = np.random.default_rng(2)
        for eps in (1, -1):
            B = rng.normal(size=(4, 4)) + 1j * rng.normal(size=(4, 4))
            pi = np.block([[B, np.zeros((4, 4))], [np.zeros((4, 4)), B.conj()]])
            M = np.block([[np.zeros((4, 4)), eps * np.eye(4)], [np.eye(4), np.zeros((4, 4))]])
            self.assertTrue(np.allclose(M @ pi.conj() @ np.linalg.inv(M), pi))

# ---------------------------------------------------------------- lattice identity (numpy, independent kernel construction)


def wilson_check(L, d, N, rng, scale):
    sites = list(itertools.product(range(L), repeat=d))
    idx = {s: i for i, s in enumerate(sites)}
    V = len(sites)
    if d == 2:
        g = [SIG[0], SIG[1]]
        g5 = SIG[2]
    else:
        g = [np.kron(SIG[0], SIG[k]) for k in range(3)] + [np.kron(SIG[1], np.eye(2))]
        g5 = np.kron(SIG[2], np.eye(2))
    ns = g[0].shape[0]

    def rand_u():
        if N == 1:
            return np.array([[np.exp(1j * scale * rng.normal())]])
        h = scale * rng.normal(size=3)
        H = sum(hh * s for hh, s in zip(h, SIG))
        w, v = np.linalg.eigh(H)
        return v @ np.diag(np.exp(1j * w)) @ v.conj().T
    U = [[rand_u() for _ in range(V)] for _ in range(d)]
    T = []
    for mu in range(d):
        M = np.zeros((V * N, V * N), complex)
        for s in sites:
            t = list(s)
            t[mu] = (t[mu] + 1) % L
            i, j = idx[s], idx[tuple(t)]
            M[i * N:(i + 1) * N, j * N:(j + 1) * N] = U[mu][i]
        T.append(M)
    I = np.eye(V * N)
    a = [I - (t + t.conj().T) / 2 for t in T]
    sx = [(t - t.conj().T) / 2j for t in T]
    X = -np.eye(V * N * ns, dtype=complex)
    for mu in range(d):
        X += np.kron(a[mu], np.eye(ns)) + 1j * np.kron(sx[mu], g[mu])
    R = np.eye(V * N * ns, dtype=complex)
    for mu in range(d):
        for nu in range(mu + 1, d):
            R += np.kron(a[mu] @ a[nu] + a[nu] @ a[mu], np.eye(ns)) + np.kron(sx[mu] @ sx[nu] - sx[nu] @ sx[mu], g[mu] @ g[nu])
            R += 1j * np.kron(a[nu] @ sx[mu] - sx[mu] @ a[nu], g[mu]) + 1j * np.kron(a[mu] @ sx[nu] - sx[nu] @ a[mu], g[nu])
    eps = 0
    for s in sites:
        for mu in range(d):
            for nu in range(mu + 1, d):
                a1 = list(s); a1[mu] = (a1[mu] + 1) % L
                b1 = list(s); b1[nu] = (b1[nu] + 1) % L
                P = U[mu][idx[s]] @ U[nu][idx[tuple(a1)]] @ U[mu][idx[tuple(b1)]].conj().T @ U[nu][idx[s]].conj().T
                eps = max(eps, np.linalg.norm(np.eye(N) - P, 2))
    H2 = X.conj().T @ X
    return np.abs(H2 - R).max(), np.linalg.eigvalsh(H2).min(), eps


class PairwiseIdentity(unittest.TestCase):
    def test_identity_and_bound(self):
        rng = np.random.default_rng(11)
        for (L, d, N, sc) in [(3, 2, 1, 0.05), (3, 2, 2, 0.05), (2, 4, 1, 0.005), (3, 2, 1, 1.0)]:
            err, lam, eps = wilson_check(L, d, N, rng, sc)
            self.assertLess(err, 1e-10)
            self.assertGreaterEqual(lam, 1 - 2.5 * d * (d - 1) * eps - 1e-10)

# ---------------------------------------------------------------- Two-Tier derivations with Cayley-Dickson factors


def dixon_table():
    Cc, Hq = mult_table(2), mult_table(4)
    n = 64
    base = np.zeros((n, n, n))
    for i in range(n):
        ci, hi, oi = i & 1, (i >> 1) & 3, i >> 3
        for j in range(n):
            cj, hj, oj = j & 1, (j >> 1) & 3, j >> 3
            v = np.einsum('a,b,c->abc', Cc[ci, cj], Hq[hi, hj], OCT[oi, oj])
            out = np.zeros(n)
            for c in range(2):
                for h in range(4):
                    for o in range(8):
                        out[c | (h << 1) | (o << 3)] = v[c, h, o]
            base[i, j] = out
    alpha = np.array([(-1.0 if (k >> 3) >= 4 else 1.0) for k in range(n)])
    T = np.zeros((128, 128, 128))
    for i in range(128):
        for j in range(128):
            bi, bj, ii, jj = i >> 6, j >> 6, i & 63, j & 63
            if bi == 0 and bj == 0:
                T[i, j, :64] = base[ii, jj]
            elif bi == 0 and bj == 1:
                T[i, j, 64:] = base[ii, jj]
            elif bi == 1 and bj == 0:
                T[i, j, 64:] = base[ii, jj] * alpha[jj]
            else:
                T[i, j, :64] = base[ii, jj] * alpha[jj]
    return T


class TwoTierDerivations(unittest.TestCase):
    def test_full_derivation_algebra(self):
        T = dixon_table()
        n = 128
        idx = np.argmax(np.abs(T), axis=2)
        sg = np.take_along_axis(T, idx[:, :, None], axis=2)[:, :, 0]
        I, J = np.meshgrid(np.arange(n), np.arange(n), indexing='ij')
        self.assertTrue(np.all(idx == (I ^ J)))
        I, J = I.ravel(), J.ravel()
        total, ders = 0, []
        for w in range(n):
            A = np.zeros((n * n, n))
            r = np.arange(n * n)
            np.add.at(A, (r, I ^ J), sg[I, J])
            np.add.at(A, (r, I), -sg[I ^ w, J])
            np.add.at(A, (r, J), -sg[I, J ^ w])
            M = A.T @ A
            ev, vec = np.linalg.eigh(M)
            k = int(np.sum(ev < 1e-8))
            total += k
            for v in vec[:, :k].T:
                ders.append((w, v))
        self.assertEqual(total, 26)
        m = len(ders)
        ar = np.arange(n)
        def br(a, b):
            (w1, v1), (w2, v2) = a, b
            return w1 ^ w2, v1[ar ^ w2] * v2 - v2[ar ^ w1] * v1
        mats = np.zeros((m, n * n))
        for k, (w, v) in enumerate(ders):
            M = np.zeros((n, n)); M[ar ^ w, ar] = v; mats[k] = M.ravel()
        def coords(x):
            w, v = x
            M = np.zeros((n, n)); M[ar ^ w, ar] = v
            c, *_ = np.linalg.lstsq(mats.T, M.ravel(), rcond=None)
            return c
        ad = np.zeros((m, m, m))
        for a in range(m):
            for b in range(m):
                ad[a][:, b] = coords(br(ders[a], ders[b]))
        K = np.einsum('aij,bji->ab', ad, ad)
        ev = np.linalg.eigvalsh((K + K.T) / 2)
        self.assertEqual((int(np.sum(ev > 1e-6)), int(np.sum(ev < -1e-6)), int(np.sum(abs(ev) <= 1e-6))), (12, 12, 2))
        self.assertEqual(np.linalg.matrix_rank(ad.reshape(m, m * m), 1e-8), 24)

# ---------------------------------------------------------------- CST grading (brute force) and CFS conjugation


class CstGradingAndCfsConjugation(unittest.TestCase):
    def test_grading_iff_height_two(self):
        for n in range(2, 7):
            for perm in itertools.permutations(range(n)):
                adj = [(i, j) for i in range(n) for j in range(i + 1, n) if perm[i] < perm[j]]
                h = [1] * n
                for j in range(n):
                    for i in range(j):
                        if perm[i] < perm[j]:
                            h[j] = max(h[j], h[i] + 1)
                exists = any(all(s[i] != s[j] for i, j in adj) for s in itertools.product((0, 1), repeat=n))
                self.assertEqual(exists, max(h) <= 2)

    def test_cfs_conjugation(self):
        rng = np.random.default_rng(4)
        herm = lambda: (lambda A: A + A.conj().T)(rng.normal(size=(4, 4)) + 1j * rng.normal(size=(4, 4)))
        some_imag = False
        for _ in range(10):
            x, y, z = herm(), herm(), herm()
            e1 = np.sort_complex(np.linalg.eigvals(x @ y).conj())
            e2 = np.sort_complex(np.linalg.eigvals(x.conj() @ y.conj()))
            self.assertTrue(np.allclose(e1, e2))
            some_imag |= abs(np.trace(x @ y @ z).imag) > 1e-6
        self.assertTrue(some_imag)


if __name__ == '__main__':
    unittest.main()
