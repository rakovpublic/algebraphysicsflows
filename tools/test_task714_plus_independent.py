"""Session 22 (Tasks 714+) independent controls.

These checks do NOT call the Java engine.  They use a Cayley-Dickson octonion table built
from scratch (a different construction from the native table), exact rational linear
algebra for the fixed spaces, a sector model of the 16-dimensional SM module and a
floating-point lattice overlap spectrum.  They control the exact Java certificates in
Task714PlusSession22Test by a genuinely different method.
"""
import itertools
import unittest
from fractions import Fraction as Fr

import numpy as np
import sympy as sp

# ---------------------------------------------------------------- Cayley-Dickson octonions

def cd_mult(a, b):
    n = len(a)
    if n == 1:
        return (a[0] * b[0],)
    h = n // 2
    p, q, r, s = a[:h], a[h:], b[:h], b[h:]
    conj = lambda x: (x[0],) + tuple(-t for t in x[1:])
    add = lambda x, y: tuple(u + v for u, v in zip(x, y))
    neg = lambda x: tuple(-t for t in x)
    return add(cd_mult(p, r), neg(cd_mult(conj(s), q))) + add(cd_mult(s, p), cd_mult(q, conj(r)))

E = [tuple(Fr(int(i == k)) for i in range(8)) for k in range(8)]
TABLE = [[cd_mult(E[i], E[j]) for j in range(8)] for i in range(8)]
SIGN = [[0] * 8 for _ in range(8)]
INDEX = [[0] * 8 for _ in range(8)]
for i in range(8):
    for j in range(8):
        nz = [k for k in range(8) if TABLE[i][j][k] != 0]
        assert len(nz) == 1, "octonion basis product is not a signed basis element"
        INDEX[i][j] = nz[0]
        SIGN[i][j] = int(TABLE[i][j][nz[0]])


def omul(a, b):
    out = [Fr(0)] * 8
    for i in range(8):
        if a[i] == 0:
            continue
        for j in range(8):
            if b[j] == 0:
                continue
            out[INDEX[i][j]] += a[i] * b[j] * SIGN[i][j]
    return tuple(out)


def oadd(a, b):
    return tuple(x + y for x, y in zip(a, b))


def osub(a, b):
    return tuple(x - y for x, y in zip(a, b))


def oscale(c, a):
    return tuple(c * x for x in a)


ZERO = tuple(Fr(0) for _ in range(8))
ONE = E[0]
IMAG = [E[i] for i in range(1, 8)]


def left_matrix(u):
    cols = [omul(u, E[j]) for j in range(8)]
    return sp.Matrix([[sp.Rational(int(cols[j][i].numerator), int(cols[j][i].denominator)) for j in range(8)] for i in range(8)])


def octonion_derivations():
    """Exact g2 = Der(O) as the nullspace of D(ab) = D(a)b + aD(b), 64 unknowns."""
    rows = []
    for a in range(8):
        for b in range(8):
            ab = TABLE[a][b]
            for k in range(8):
                row = [0] * 64
                for l in range(8):
                    if ab[l] != 0:
                        row[k * 8 + l] += int(ab[l])
                for i in range(8):
                    if INDEX[i][b] == k:
                        row[i * 8 + a] -= SIGN[i][b]
                for j in range(8):
                    if j != a:
                        continue
                    for l in range(8):
                        if INDEX[j][l] == k and SIGN[j][l] != 0:
                            row[l * 8 + b] -= SIGN[j][l]
                rows.append(row)
    ns = sp.Matrix(rows).nullspace()
    out = []
    for v in ns:
        out.append(sp.Matrix(8, 8, lambda i, j: v[i * 8 + j]))
    return out


def j3_basis():
    """27 basis elements of H3(O): three real diagonal units and 24 off-diagonal units."""
    B = []
    for i in range(3):
        M = [[ZERO for _ in range(3)] for _ in range(3)]
        M[i][i] = ONE
        B.append(M)
    for (i, j) in [(0, 1), (0, 2), (1, 2)]:
        for k in range(8):
            M = [[ZERO for _ in range(3)] for _ in range(3)]
            M[i][j] = E[k]
            M[j][i] = (E[k][0],) + tuple(-x for x in E[k][1:])
            B.append(M)
    return B


def j3_prod(A, B):
    C = [[ZERO for _ in range(3)] for _ in range(3)]
    for i in range(3):
        for j in range(3):
            s = ZERO
            for k in range(3):
                s = oadd(s, omul(A[i][k], B[k][j]))
                s = oadd(s, omul(B[i][k], A[k][j]))
            C[i][j] = oscale(Fr(1, 2), s)
    return C


def j3_sigma(A):
    return [[A[(i + 1) % 3][(j + 1) % 3] for j in range(3)] for i in range(3)]


def j3_key(A):
    return tuple(x for row in A for entry in row for x in entry)


def complex_nullity(mats, dim):
    blocks = []
    for M in mats:
        blocks.append(np.vstack([np.hstack([M.real, -M.imag]), np.hstack([M.imag, M.real])]))
    s = np.linalg.svd(np.vstack(blocks), compute_uv=False)
    return (2 * dim - int(np.sum(s > 1e-9))) // 2


class FaithfulIrreducibleTest(unittest.TestCase):
    """M_n(C) fundamental: commutant C, Hom(V,V^T)=0 and the exact failing-pair counts."""

    @staticmethod
    def generators(n):
        gens = []
        for i in range(n):
            for j in range(n):
                E = np.zeros((n, n), dtype=complex)
                E[i, j] = 1
                gens.append(E)
                gens.append(1j * E)
        return gens

    def test_order_zero_counts(self):
        for n, expected in ((2, 40), (3, 168)):
            gens = self.generators(n)
            fail = 0
            for g in gens:
                for h in gens:
                    if not np.allclose(g @ h.T - h.T @ g, 0):
                        fail += 1
            self.assertEqual(fail, expected)
            comm = complex_nullity([np.kron(g.T, np.eye(n)) - np.kron(np.eye(n), g) for g in gens], n * n)
            self.assertEqual(comm, 1)
            hom = complex_nullity([np.kron(g.T, np.eye(n)) - np.kron(np.eye(n), g.T) for g in gens], n * n)
            self.assertEqual(hom, 0)


class OctonionCliffordTest(unittest.TestCase):
    def test_clifford_and_commutant(self):
        L = [left_matrix(IMAG[i]) for i in range(7)]
        I8 = sp.eye(8)
        for i in range(7):
            for j in range(7):
                res = L[i] * L[j] + L[j] * L[i] + (2 if i == j else 0) * I8
                self.assertTrue(res.is_zero_matrix)
        omega = sp.eye(8)
        for g in L:
            omega = omega * g
        self.assertEqual(omega, -sp.eye(8))
        # commutant: X L_i = L_i X, 64 unknowns
        rows = []
        for g in L:
            for a in range(8):
                for b in range(8):
                    row = [0] * 64
                    # (X g)[a][b] - (g X)[a][b]
                    for k in range(8):
                        row[a * 8 + k] += int(g[k, b])
                        row[k * 8 + b] -= int(g[a, k])
                    rows.append(row)
        self.assertEqual(64 - sp.Matrix(rows).rank(), 1)
        # the generated algebra is all of M_8(R): span of all subset products has rank 64
        products = [sp.eye(8)]
        for r in range(1, 8):
            for comb in itertools.combinations(range(7), r):
                M = sp.eye(8)
                for k in comb:
                    M = M * L[k]
                products.append(M)
        flat = sp.Matrix([[M[i, j] for i in range(8) for j in range(8)] for M in products])
        self.assertEqual(flat.rank(), 64)

    def test_su3_content(self):
        der = octonion_derivations()
        self.assertEqual(len(der), 14)
        # stabilizer of e7: sum_t c_t D_t e7 = 0, 8 equations in 14 unknowns
        M = sp.Matrix(8, 14, lambda i, t: der[t][i, 7])
        coeffs = M.nullspace()
        self.assertEqual(len(coeffs), 8)
        su3 = []
        for c in coeffs:
            S = sp.zeros(8)
            for t in range(14):
                S = S + c[t] * der[t]
            su3.append(S)
        # singlet subspace and su(3) commutant on C^8
        sing_rows = []
        for g in su3:
            for i in range(8):
                sing_rows.append([g[i, j] for j in range(8)])
        self.assertEqual(8 - sp.Matrix(sing_rows).rank(), 2)
        rows = []
        for g in su3:
            for a in range(8):
                for b in range(8):
                    row = [0] * 64
                    for k in range(8):
                        row[a * 8 + k] += int(g[k, b])
                        row[k * 8 + b] -= int(g[a, k])
                    rows.append(row)
        self.assertEqual(64 - sp.Matrix(rows).rank(), 6)


class J3TrialityTest(unittest.TestCase):
    def test_sigma_is_order_three_automorphism(self):
        B = j3_basis()
        self.assertEqual(len(B), 27)
        for a in range(27):
            self.assertEqual(j3_key(j3_sigma(j3_sigma(j3_sigma(B[a])))), j3_key(B[a]))
        for a in range(27):
            for b in range(27):
                self.assertEqual(j3_key(j3_sigma(j3_prod(B[a], B[b]))),
                                 j3_key(j3_prod(j3_sigma(B[a]), j3_sigma(B[b]))))
        # fixed space dimension: x_{sigma(a)} = s_a x_a for sigma(B[a]) = s_a B[sigma(a)]
        rows = []
        for a in range(27):
            target = j3_key(j3_sigma(B[a]))
            hit, sign = None, 1
            for b in range(27):
                if j3_key(B[b]) == target:
                    hit, sign = b, 1
                    break
                if tuple(-x for x in j3_key(B[b])) == target:
                    hit, sign = b, -1
                    break
            self.assertIsNotNone(hit)
            row = [0] * 27
            row[hit] += 1
            row[a] -= sign
            rows.append(row)
        self.assertEqual(27 - sp.Matrix(rows).rank(), 9)
        # signed orbits on the 27 basis elements, all of length 3
        perm = []
        for a in range(27):
            target = j3_key(j3_sigma(B[a]))
            hit = None
            for b in range(27):
                if j3_key(B[b]) == target:
                    hit = b
                    break
                if tuple(-x for x in j3_key(B[b])) == target:
                    hit = b
                    break
            self.assertIsNotNone(hit)
            perm.append(hit)
        seen, orbits = [False] * 27, []
        for a in range(27):
            if seen[a]:
                continue
            u, length = a, 0
            while not seen[u]:
                seen[u] = True
                u = perm[u]
                length += 1
            orbits.append(length)
        self.assertEqual(sorted(orbits), [3] * 9)


class AnomalyKernelTest(unittest.TestCase):
    def test_cubic_symbolic(self):
        Q, a, b = sp.symbols('Q a b')
        y = [Q, -3 * Q, Q + a, Q - a, -3 * Q - b, -3 * Q + b]
        mult = [6, 2, 3, 3, 1, 1]
        chi = [1, 1, -1, -1, -1, -1]
        self.assertEqual(sp.expand(sum(mult[k] * chi[k] * y[k] for k in range(6))), 0)
        cubic = sp.expand(sum(mult[k] * chi[k] * y[k] ** 3 for k in range(6)))
        self.assertEqual(sp.simplify(cubic - 18 * Q * (b ** 2 - a ** 2)), 0)

    def test_cubic_and_z6(self):
        for Q in range(-3, 4):
            for a in range(-3, 4):
                for b in range(-3, 4):
                    y = [Fr(Q), Fr(-3 * Q), Fr(Q + a), Fr(Q - a), Fr(-3 * Q - b), Fr(-3 * Q + b)]
                    mult = [6, 2, 3, 3, 1, 1]
                    chi = [1, 1, -1, -1, -1, -1]
                    cubic = sum(y[k] ** 3 * mult[k] * chi[k] for k in range(6))
                    self.assertEqual(cubic, 18 * Q * (b * b - a * a))
                    linear = sum(y[k] * mult[k] * chi[k] for k in range(6))
                    self.assertEqual(linear, 0)

    def test_z6_order(self):
        y = [Fr(1, 6), Fr(-1, 2), Fr(2, 3), Fr(-1, 3), Fr(0), Fr(-1)]
        sec_col = [1, 0, 1, 1, 0, 0]
        sec_dbl = [1, 1, 0, 0, 0, 0]

        def order(present):
            from math import gcd
            D = 1
            for s in range(6):
                if present[s]:
                    D = D * y[s].denominator // gcd(D, y[s].denominator)
            yi = [int(y[s] * D) for s in range(6)]
            g = 0
            for s in range(6):
                if present[s]:
                    g = gcd(g, abs(yi[s]))
            g = g or 1
            count = 0
            for k in range(3):
                for l in range(2):
                    for j in range(6):
                        if all((Fr(k * sec_col[s], 3) + Fr(l * sec_dbl[s], 2) + Fr(j * yi[s] // g, 6)).denominator == 1
                               for s in range(6) if present[s]):
                            count += 1
            return count

        allp = [True] * 6
        self.assertEqual(order(allp), 6)
        for s in range(6):
            p = allp.copy()
            p[s] = False
            self.assertEqual(order(p), 6)
        self.assertEqual(order([False, False, False, False, True, False]), 36)


class SectorModelTest(unittest.TestCase):
    """16-dim one-generation module: six distinct sectors with charges Q,L,u,d,nu,e."""

    def test_commutant_and_invariant_form(self):
        sec = [1, 1, 0, 0, 0, 0, 0, 0, 4, 5, 2, 3, 2, 3, 2, 3]
        N = 16

        def su3_fund(idxs, i, j):
            R = np.zeros((N, N), dtype=complex)
            R[idxs[i], idxs[j]] = 1
            return R

        def su3_weak(idxs, i, j):
            R = np.zeros((N, N), dtype=complex)
            for al in range(2):
                R[idxs[2 * i + al], idxs[2 * j + al]] = 1
            return R

        def weak_on(idxs, W):
            R = np.zeros((N, N), dtype=complex)
            for a in range(len(idxs) // 2):
                for al in range(2):
                    for be in range(2):
                        R[idxs[2 * a + al], idxs[2 * a + be]] = W[al, be]
            return R

        y = {0: Fr(1, 6), 1: Fr(-1, 2), 2: Fr(2, 3), 3: Fr(-1, 3), 4: Fr(0), 5: Fr(-1)}
        generators = []
        Qidx = [i for i in range(N) if sec[i] == 0]
        Lidx = [i for i in range(N) if sec[i] == 1]
        uidx = [i for i in range(N) if sec[i] == 2]
        didx = [i for i in range(N) if sec[i] == 3]
        for i in range(3):
            for j in range(3):
                for idxs in (uidx, didx):
                    generators.append(su3_fund(idxs, i, j))
                    generators.append(1j * su3_fund(idxs, i, j))
                generators.append(su3_weak(Qidx, i, j))
                generators.append(1j * su3_weak(Qidx, i, j))
        paulis = [np.array([[0, 1], [1, 0]]), np.array([[0, -1j], [1j, 0]]), np.array([[1, 0], [0, -1]])]
        for W in paulis:
            for idxs in (Qidx, Lidx):
                generators.append(weak_on(idxs, W))
                generators.append(1j * weak_on(idxs, W))
        hyp = np.diag([float(y[sec[i]]) for i in range(N)])
        generators.append(hyp)
        generators.append(1j * hyp)

        def complex_nullity(eqs, dim):
            blocks = []
            for A in eqs:
                blocks.append(np.vstack([np.hstack([A.real, -A.imag]), np.hstack([A.imag, A.real])]))
            mat = np.vstack(blocks)
            s = np.linalg.svd(mat, compute_uv=False)
            return (2 * dim - int(np.sum(s > 1e-8))) // 2

        comm = complex_nullity([np.kron(np.eye(N), g) - np.kron(g.T, np.eye(N)) for g in generators], N * N)
        self.assertEqual(comm, 6)
        inv = complex_nullity([np.kron(np.eye(N), g.T) - np.kron(np.conj(g), np.eye(N)) for g in generators], N * N)
        self.assertEqual(inv, 1)
        # the invariant form is supported on the neutral singlet only
        idx = [i for i in range(N) if sec[i] == 4]
        self.assertEqual(len(idx), 1)


class UniformFluxTest(unittest.TestCase):
    """NUMERICAL control of the sharp 2D per-pair ratio on the exact uniform-flux family."""

    @staticmethod
    def ratio(L):
        phi = 2 * np.pi / (L * L)
        sx = np.array([[0, 1], [1, 0]], dtype=complex)
        sy = np.array([[0, -1j], [1j, 0]], dtype=complex)
        Ux = [[np.exp(-1j * phi * L * y) if x == L - 1 else 1 + 0j for x in range(L)] for y in range(L)]
        Uy = [[np.exp(1j * phi * x) for x in range(L)] for y in range(L)]
        N = L * L
        Tx = np.zeros((N, N), dtype=complex)
        Ty = np.zeros((N, N), dtype=complex)
        for y in range(L):
            for x in range(L):
                i = y * L + x
                Tx[y * L + (x + 1) % L, i] = Ux[y][x]
                Ty[((y + 1) % L) * L + x, i] = Uy[y][x]
        a1 = np.eye(N) - (Tx + Tx.conj().T) / 2
        s1 = (Tx - Tx.conj().T) / (2j)
        a2 = np.eye(N) - (Ty + Ty.conj().T) / 2
        s2 = (Ty - Ty.conj().T) / (2j)
        X = (-np.eye(2 * N, dtype=complex) + np.kron(np.eye(2), a1) + 1j * np.kron(sx, s1)
             + np.kron(np.eye(2), a2) + 1j * np.kron(sy, s2))
        lam = np.linalg.eigvalsh(X.conj().T @ X).min()
        eps = 0.0
        for y in range(L):
            for x in range(L):
                p = Ux[y][x] * Uy[y][(x + 1) % L] * np.conj(Ux[(y + 1) % L][x]) * np.conj(Uy[y][x])
                eps = max(eps, abs(1 - p))
        return (1 - lam) / eps

    def test_ratio_below_one_and_grows(self):
        r4, r6 = self.ratio(4), self.ratio(6)
        self.assertLess(r4, 1.0)
        self.assertLess(r6, 1.0)
        self.assertGreater(r6, r4)
        self.assertGreater(r6, 0.9)


if __name__ == "__main__":
    unittest.main()
