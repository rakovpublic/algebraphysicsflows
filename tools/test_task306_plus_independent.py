"""Session 20 (Tasks 306-439) independent controls.

Every control uses a method different from the native Java implementation:
* octonions from the Cayley-Dickson doubling of the quaternions (not the repository table);
* automorphism count by extension of basic triples (not signed-permutation enumeration);
* anomaly traces from representation dimensions and Dynkin indices (not operator traces), global kernels by brute force;
* CFS split n = 2 identity from floating eigenvalues of the full 4 x 4 closed chain (not the block formulas);
* T335 identity / bound, T369 torus reduction, T382 derivation dimension by floating linear algebra;
* simplicial CDT torus topology (Euler characteristic, GF(2) spin classes) from an independently built triangulation.
"""
import itertools
import unittest
from fractions import Fraction as F

import numpy as np


# ---------------------------------------------------------------- octonions (Cayley-Dickson)
def qmul(a, b):
    a0, a1, a2, a3 = a
    b0, b1, b2, b3 = b
    return (a0*b0 - a1*b1 - a2*b2 - a3*b3, a0*b1 + a1*b0 + a2*b3 - a3*b2,
            a0*b2 - a1*b3 + a2*b0 + a3*b1, a0*b3 + a1*b2 - a2*b1 + a3*b0)


def qconj(a):
    return (a[0], -a[1], -a[2], -a[3])


def omul(x, y):
    a, b, c, d = tuple(x[:4]), tuple(x[4:]), tuple(y[:4]), tuple(y[4:])
    first = tuple(p - q for p, q in zip(qmul(a, c), qmul(qconj(d), b)))
    second = tuple(p + q for p, q in zip(qmul(d, a), qmul(b, qconj(c))))
    return np.array(first + second)


E = np.eye(8)
TABLE = np.array([[omul(E[i], E[j]) for j in range(8)] for i in range(8)])  # TABLE[i,j] = e_i e_j


def signed_basis(v):
    nz = np.nonzero(np.round(v, 12))[0]
    assert len(nz) == 1
    return int(np.sign(v[nz[0]])), int(nz[0])


def Lmat(a):
    return np.array([omul(a, E[k]) for k in range(8)]).T


def Rmat(a):
    return np.array([omul(E[k], a) for k in range(8)]).T


def conj_o(a):
    c = -np.array(a, dtype=float)
    c[0] = a[0]
    return c


class OctonionSelectionChirality(unittest.TestCase):
    def test_automorphisms_by_triple_extension(self):
        units = [(s, i) for i in range(1, 8) for s in (1, -1)]
        count, orbit7 = 0, set()
        prod = {}
        for i in range(8):
            for j in range(8):
                prod[(i, j)] = signed_basis(TABLE[i, j])
        for a in units:
            for b in units:
                if b[1] == a[1]:
                    continue
                ab = prod[(a[1], b[1])]
                for c in units:
                    if c[1] in (a[1], b[1], ab[1]):
                        continue
                    # images of the basic triple (e1, e2, e4) of the Cayley-Dickson basis; extend multiplicatively
                    img = {0: (1, 0), 1: a, 2: b, 4: c}
                    s3, i3 = prod[(a[1], b[1])]
                    img[3] = (a[0]*b[0]*s3, i3)
                    for src, (x, y) in {5: (1, 4), 6: (2, 4), 7: (3, 4)}.items():
                        sx, ix = img[x]
                        sy, iy = img[y]
                        sp, ip = prod[(ix, iy)]
                        s_src, i_src = prod[(x, y)]
                        img[i_src] = (sx*sy*sp*s_src, ip)
                    ok = len({v[1] for v in img.values()}) == 8
                    for i in range(8):
                        for j in range(8):
                            if not ok:
                                break
                            si, ii = prod[(i, j)]
                            lhs = (si*img[ii][0], img[ii][1])
                            sp, ip = prod[(img[i][1], img[j][1])]
                            rhs = (img[i][0]*img[j][0]*sp, ip)
                            ok = lhs == rhs
                    if ok:
                        count += 1
                        orbit7.add(img[7][0]*img[7][1])
        self.assertEqual(count, 1344)
        self.assertEqual(len(orbit7), 14)
        self.assertIn(-7, orbit7)

    def test_left_right_cl8_orientation_flip(self):
        def omega(right):
            gam = []
            for a in range(8):
                M = Rmat if right else Lmat
                top, bot = M(E[a]), M(conj_o(E[a]))
                g = np.zeros((16, 16))
                g[:8, 8:] = top
                g[8:, :8] = bot
                gam.append(g)
            for a in range(8):
                for b in range(8):
                    self.assertTrue(np.allclose(gam[a] @ gam[b] + gam[b] @ gam[a], 2*np.eye(16)*(a == b)))
            w = np.eye(16)
            for g in gam:
                w = w @ g
            G = np.diag([1.0]*8 + [-1.0]*8)
            if np.allclose(w, G):
                return 1
            if np.allclose(w, -G):
                return -1
            return 0
        eL, eR = omega(False), omega(True)
        self.assertIn(eL, (1, -1))
        self.assertEqual(eL, -eR)
        # octonion conjugation C intertwines L_a and R_abar; det C = -1
        C = np.diag([1.0] + [-1.0]*7)
        for a in range(8):
            self.assertTrue(np.allclose(C @ Lmat(E[a]) @ C, Rmat(conj_o(E[a]))))
        self.assertAlmostEqual(np.linalg.det(C), -1.0)

    def test_g2_stabilisers_and_alpha_centraliser(self):
        # derivations by float nullspace of the Leibniz equations (independent of octonionDerivations())
        rows = []
        for i in range(8):
            for j in range(8):
                for k in range(8):
                    r = np.zeros(64)
                    # (D(e_i e_j))_k - (D e_i e_j)_k - (e_i D e_j)_k, D = sum d[p,q] E_pq
                    v = TABLE[i, j]
                    for p in range(8):
                        r[k*8+p] += v[p]
                    for p in range(8):
                        r[p*8+i] -= TABLE[p, j][k]
                        r[p*8+j] -= TABLE[i, p][k]
                    rows.append(r)
        A = np.array(rows)
        s = np.linalg.svd(A, compute_uv=False)
        self.assertEqual(int((s < 1e-9).sum()) + (64 - len(s) if len(s) < 64 else 0), 14)
        _, _, vt = np.linalg.svd(A)
        der = vt[-14:]
        for u in range(1, 8):
            M = np.array([[d.reshape(8, 8)[p, u] for d in der] for p in range(8)])
            self.assertEqual(14 - np.linalg.matrix_rank(M, 1e-9), 8)
        alpha = np.diag([1.0]*4 + [-1.0]*4)   # fixes the quaternion subalgebra 1,e1,e2,e3 of the doubling
        M = np.array([(d.reshape(8, 8) @ alpha - alpha @ d.reshape(8, 8)).ravel() for d in der]).T
        self.assertEqual(14 - np.linalg.matrix_rank(M, 1e-9), 6)


# ---------------------------------------------------------------- hypercharge / anomalies / kernels (representation dimensions)
# sectors: Q_L, L_L, u_R, d_R, nu_R, e_R ; chirality, colour dim, weak dim
SECT = [(1, 3, 2), (1, 1, 2), (-1, 3, 1), (-1, 3, 1), (-1, 1, 1), (-1, 1, 1)]
B = [F(1, 3), 0, F(1, 3), F(1, 3), 0, 0]
L = [0, 1, 0, 0, 1, 1]
GB = [B[i]*SECT[i][0] for i in range(6)]
GL = [L[i]*SECT[i][0] for i in range(6)]
T3R = [0, 0, F(1, 2), F(-1, 2), F(1, 2), F(-1, 2)]   # u/nu up, d/e down
YSM = [F(1, 6), F(-1, 2), F(2, 3), F(-1, 3), F(0), F(-1)]
BL = [F(1, 3), F(-1), F(1, 3), F(1, 3), F(-1), F(-1)]


def nullspace(rows, n):
    M = [list(map(F, r)) for r in rows]
    piv, r = [], 0
    for c in range(n):
        p = next((i for i in range(r, len(M)) if M[i][c] != 0), None)
        if p is None:
            continue
        M[r], M[p] = M[p], M[r]
        M[r] = [x / M[r][c] for x in M[r]]
        for i in range(len(M)):
            if i != r and M[i][c] != 0:
                M[i] = [a - M[i][c]*b for a, b in zip(M[i], M[r])]
        piv.append(c)
        r += 1
    free = [c for c in range(n) if c not in piv]
    basis = []
    for f in free:
        v = [F(0)]*n
        v[f] = F(1)
        for i, c in enumerate(piv):
            v[c] = -M[i][f]
        basis.append(v)
    return basis


def kernel_order(y):
    """|{(k mod 3, s mod 2, theta mod 1)}| acting trivially on the normalised integer charges q (gcd 1); theta on the grid (1/36)Z,
    which contains every solution because theta*q_i must lie in (1/6)Z for coprime q_i."""
    den = 1
    for v in y:
        den = den * v.denominator // int(np.gcd(den, v.denominator))
    ints = [int(v*den) for v in y]
    g = 0
    for v in ints:
        g = int(np.gcd(g, abs(v)))
    y = [F(v, g) for v in ints] if g else y
    D = 36
    cnt = 0
    for k in range(3):
        for s in range(2):
            for m in range(D):
                th = F(m, D)
                ok = True
                for (chi, c, w), yy in zip(SECT, y):
                    ph = F(k, 3)*(c == 3) + F(s, 2)*(w == 2) + th*yy
                    ok &= ph.denominator == 1
                if ok:
                    cnt += 1
    return cnt


class HyperchargeFamily(unittest.TestCase):
    def test_native_span_identity_anomalies_and_kernels(self):
        for i in range(6):
            self.assertEqual(YSM[i], T3R[i] + (B[i] - L[i]) / 2)
        span = [B, L, GB, GL, T3R]
        grav = [sum(SECT[i][0]*SECT[i][1]*SECT[i][2]*g[i] for i in range(6)) for g in span]
        su3 = [sum(SECT[i][0]*F(1, 2)*SECT[i][2]*g[i] for i in range(6) if SECT[i][1] == 3) for g in span]
        su2 = [sum(SECT[i][0]*F(1, 2)*SECT[i][1]*g[i] for i in range(6) if SECT[i][2] == 2) for g in span]
        ns = nullspace([grav, su3, su2], 5)
        self.assertEqual(len(ns), 2)
        Y = lambda t: [sum(t[b]*ns[b][c]*span[c][i] for b in range(2) for c in range(5)) for i in range(6)]
        for a, b in itertools.product(range(-2, 3), repeat=2):
            y = Y([F(a), F(b)])
            self.assertEqual(sum(SECT[i][0]*SECT[i][1]*SECT[i][2]*y[i]**3 for i in range(6)), 0)
        # Y_SM and B-L both in the family; y_nu not constant on it
        M = [Y([F(1), F(0)]), Y([F(0), F(1)])]
        for target in (YSM, BL):
            self.assertEqual(len(nullspace([[M[0][i], M[1][i], -target[i]] for i in range(6)], 3)), 1)
        self.assertTrue(M[0][4] != 0 or M[1][4] != 0)
        expect = {F(0): 6, F(1, 2): 3, F(-1, 2): 1, F(1): 2, F(-1): 6, F(1, 3): 6, F(-1, 3): 6, F(3, 2): 3, F(-3, 2): 3, F(1, 6): 3}
        for t, z in expect.items():
            self.assertEqual(kernel_order([YSM[i] + t*BL[i] for i in range(6)]), z, t)

    def test_su2_embedding_census(self):
        # embeddings by bits (colour_L, singlet_L, colour_R, singlet_R); doublet number = 3 cL + sL + 3 cR + sR
        res = []
        for bits in range(1, 16):
            cL, sL, cR, sR = bits & 1, bits >> 1 & 1, bits >> 2 & 1, bits >> 3 & 1
            d = 3*cL + sL + 3*cR + sR
            one = (cL + sL == 0) != (cR + sR == 0)
            res.append((bits, d, one))
        self.assertEqual(sum(1 for r in res if r[1] % 2 == 0), 7)
        self.assertEqual(sum(1 for r in res if r[2]), 6)
        self.assertEqual(sorted(r[0] for r in res if r[2] and r[1] % 2 == 0), [3, 12])


# ---------------------------------------------------------------- T335 admissibility bound (float, random fields)
class AdmissibilityBound(unittest.TestCase):
    def test_identity_and_bound(self):
        rng = np.random.default_rng(335)
        g1 = np.array([[0, 1], [1, 0]], complex)
        g2 = np.array([[0, -1j], [1j, 0]])
        for trial in range(40):
            Lx, N = int(rng.integers(2, 6)), int(rng.integers(1, 3))
            amp = rng.uniform(0, 0.2)
            n = Lx*Lx*N
            T = [np.zeros((n, n), complex) for _ in range(2)]
            Us = {}
            for x in range(Lx):
                for y in range(Lx):
                    for mu in range(2):
                        H = rng.normal(size=(N, N)) + 1j*rng.normal(size=(N, N))
                        H = amp*(H + H.conj().T)/2
                        w, V = np.linalg.eigh(H)
                        U = V @ np.diag(np.exp(1j*w)) @ V.conj().T
                        Us[(mu, x, y)] = U
                        t = ((x+1) % Lx)*Lx + y if mu == 0 else x*Lx + (y+1) % Lx
                        s = x*Lx + y
                        T[mu][s*N:(s+1)*N, t*N:(t+1)*N] = U
            eps = 0
            for x in range(Lx):
                for y in range(Lx):
                    P = Us[(0, x, y)] @ Us[(1, (x+1) % Lx, y)] @ Us[(0, x, (y+1) % Lx)].conj().T @ Us[(1, x, y)].conj().T
                    eps = max(eps, np.linalg.norm(np.eye(N) - P, 2))
            P = lambda g, sgn: (np.eye(2) + sgn*g)/2
            W = [np.kron(T[m], P([g1, g2][m], -1)) + np.kron(T[m].conj().T, P([g1, g2][m], 1)) for m in range(2)]
            X = np.eye(2*n) - W[0] - W[1]
            H2 = X.conj().T @ X
            a = [np.eye(n) - (t + t.conj().T)/2 for t in T]
            s = [(t - t.conj().T)/2j for t in T]
            com = lambda A, Bm: A @ Bm - Bm @ A
            R = np.eye(2*n) + np.kron(a[0] @ a[1] + a[1] @ a[0], np.eye(2)) + 1j*np.kron(com(a[0], s[1]), g2) \
                + 1j*np.kron(com(a[1], s[0]), g1) + np.kron(com(s[0], s[1]), g1 @ g2)
            # module ordering differs from the Java one (colour-site major, spin minor); the identity is basis independent
            self.assertLess(np.abs(H2 - R).max(), 1e-10)
            self.assertGreaterEqual(np.linalg.eigvalsh(H2).min(), 1 - 7*eps - 1e-10)


# ---------------------------------------------------------------- T369 torus reduction and SU(2) pairing (float)
def iK(perm, N, links):
    n = len(perm)
    K = np.zeros((N*n, N*n), complex)
    e = 0
    for i in range(n):
        for j in range(i+1, n):
            if perm[i] < perm[j]:
                K[N*i:N*i+N, N*j:N*j+N] = 1j*links[e]
                K[N*j:N*j+N, N*i:N*i+N] = (1j*links[e]).conj().T
                e += 1
    return K


class SunFibreWalls(unittest.TestCase):
    def test_torus_reduction(self):
        rng = np.random.default_rng(369)
        for perm in [(0, 1, 2), (1, 3, 4, 0, 2), (0, 1, 2, 3, 4, 5), (0, 2, 1, 3)]:
            E_ = sum(1 for i in range(len(perm)) for j in range(i+1, len(perm)) if perm[i] < perm[j])
            for _ in range(10):
                u = np.exp(2j*np.pi*rng.random(E_))
                D1 = np.linalg.det(iK(perm, 1, [np.array([[x]]) for x in u])).real
                D1c = np.linalg.det(iK(perm, 1, [np.array([[np.conj(x)**2]]) for x in u])).real
                D3 = np.linalg.det(iK(perm, 3, [np.diag([x, x, np.conj(x)**2]) for x in u])).real
                D2 = np.linalg.det(iK(perm, 2, [np.diag([x, np.conj(x)]) for x in u])).real
                self.assertAlmostEqual(D3, D1**2*D1c, delta=1e-8*(1 + abs(D3)))
                self.assertAlmostEqual(D2, (-1)**len(perm)*D1**2, delta=1e-8*(1 + abs(D2)))

    def test_su2_sign_constant_and_su3_odd_moment(self):
        rng = np.random.default_rng(370)
        perm = (0, 1, 2, 3, 4)
        E_ = 10

        def haar(N):
            Z = (rng.normal(size=(N, N)) + 1j*rng.normal(size=(N, N)))/np.sqrt(2)
            Q, R = np.linalg.qr(Z)
            Q = Q @ np.diag(np.diag(R)/abs(np.diag(R)))
            return Q/np.linalg.det(Q)**(1/N)
        signs2, signs3, odd3 = set(), set(), 0.0
        for _ in range(40):
            H2 = iK(perm, 2, [haar(2) for _ in range(E_)])
            self.assertLess(abs(np.trace(H2 @ H2 @ H2)), 1e-9)
            signs2.add(np.sign(np.linalg.det(H2).real))
            H3 = iK(perm, 3, [haar(3) for _ in range(E_)])
            odd3 = max(odd3, abs(np.trace(H3 @ H3 @ H3)))
            signs3.add(np.sign(np.linalg.det(H3).real))
        self.assertEqual(len(signs2), 1)
        self.assertEqual(signs3, {-1.0, 1.0})
        self.assertGreater(odd3, 1e-3)


# ---------------------------------------------------------------- T374 split n = 2 CFS (full 4 x 4 closed-chain eigenvalues)
class SplitSpinTwo(unittest.TestCase):
    def test_identity_from_full_spectrum(self):
        rng = np.random.default_rng(374)

        def block():
            while True:
                a, d, b, c = rng.normal(size=4)
                if a*d - b*b - c*c <= 0:
                    return np.array([[a, b + 1j*c], [b - 1j*c, d]])

        def op():
            x = np.zeros((4, 4), complex)
            x[:2, :2] = block()
            x[2:, 2:] = block()
            return x

        def LB(x, y, n=2):
            lam = np.linalg.eigvals(x @ y)
            S = np.abs(lam).sum()
            return (np.abs(lam)**2).sum() - S**2/(2*n), S**2

        def C(x, y):
            S = [np.abs(np.linalg.eigvals(x[k:k+2, k:k+2] @ y[k:k+2, k:k+2])).sum() for k in (0, 2)]
            return 2*S[0]*S[1]

        viol = 0
        for _ in range(300):
            x, y = op(), op()
            L1, B1 = LB(x, y)
            L2, B2 = LB(x, y.conj())
            dC = C(x, y) - C(x, y.conj())
            self.assertAlmostEqual(B1 - B2, 4/3*((L1 - L2) + dC), delta=1e-8*(1 + abs(B1)))
            viol += abs((B1 - B2) - 2*(L1 - L2)) > 1e-6
        self.assertGreater(viol, 100)


# ---------------------------------------------------------------- T382 crossed-product derivations (float)
class CrossedDerivations(unittest.TestCase):
    def test_ansatz_derivation_dimension(self):
        alpha = np.diag([1.0]*4 + [-1.0]*4)
        # real basis {e_o (block 0), e_o u (block 1)}; (a + b u)(c + d u) = (ac + b alpha(d)) + (ad + b alpha(c)) u
        def mul(x, y):
            a, b, c, d = x[:8], x[8:], y[:8], y[8:]
            return np.concatenate([omul(a, c) + omul(b, alpha @ d), omul(a, d) + omul(b, alpha @ c)])
        basis = np.eye(16)
        rows = []
        for i in range(16):
            for j in range(16):
                p = mul(basis[i], basis[j])
                # unknown D = blockdiag(d0, d1), vectorised d0 (64) then d1 (64)
                def Dcol(v):
                    M = np.zeros((16, 128))
                    for blk in range(2):
                        for k in range(8):
                            for o in range(8):
                                M[blk*8+k, blk*64+k*8+o] += v[blk*8+o]
                    return M
                lhs = Dcol(p)
                Di, Dj = Dcol(basis[i]), Dcol(basis[j])
                t1 = np.array([mul(Di[:, u], basis[j]) for u in range(128)]).T
                t2 = np.array([mul(basis[i], Dj[:, u]) for u in range(128)]).T
                rows.append(lhs - t1 - t2)
        A = np.vstack(rows)
        self.assertEqual(128 - np.linalg.matrix_rank(A, 1e-9), 6)


# ---------------------------------------------------------------- simplicial CDT torus topology (independent triangulation)
def cdt_torus(layers):
    """Closed time-periodic CDT torus: layer t has layers[t] vertices on a circle; strips between consecutive layers (cyclic)
    built by a merge of the two cyclic orders (independent of FiniteCausalTriangulation)."""
    verts = [(t, i) for t, n in enumerate(layers) for i in range(n)]
    idx = {v: k for k, v in enumerate(verts)}
    tris = []
    T = len(layers)
    for t in range(T):
        a, b = layers[t], layers[(t+1) % T]
        i = j = 0
        while i < a or j < b:
            if j >= b or (i < a and (i+1)*b <= (j+1)*a):
                tris.append((idx[(t, i % a)], idx[(t, (i+1) % a)], idx[((t+1) % T, j % b)]))
                i += 1
            else:
                tris.append((idx[(t, i % a)], idx[((t+1) % T, (j+1) % b)], idx[((t+1) % T, j % b)]))
                j += 1
    return len(verts), tris


def gf2_rank(M):
    M = [row[:] for row in M]
    r = 0
    cols = len(M[0]) if M else 0
    for c in range(cols):
        p = next((i for i in range(r, len(M)) if M[i][c]), None)
        if p is None:
            continue
        M[r], M[p] = M[p], M[r]
        for i in range(len(M)):
            if i != r and M[i][c]:
                M[i] = [x ^ y for x, y in zip(M[i], M[r])]
        r += 1
    return r


class SimplicialTorusTopology(unittest.TestCase):
    def test_euler_degrees_and_spin_classes(self):
        for layers in ([3, 3, 3], [3, 3, 3, 3], [3, 4, 3, 4], [4, 4, 4], [3, 5, 3, 5]):
            V, tris = cdt_torus(layers)
            edges = sorted({tuple(sorted(e)) for t in tris for e in ((t[0], t[1]), (t[1], t[2]), (t[0], t[2]))})
            self.assertEqual(V - len(edges) + len(tris), 0)       # torus
            self.assertEqual(len(tris), 2*V)
            deg = [0]*V
            for a, b in edges:
                deg[a] += 1
                deg[b] += 1
            self.assertEqual(sum(6 - d for d in deg), 0)
            eidx = {e: k for k, e in enumerate(edges)}
            d0 = [[1 if v in e else 0 for v in range(V)] for e in edges]           # delta^0: vertices -> edges
            d1 = [[sum(1 for e in ((t[0], t[1]), (t[1], t[2]), (t[0], t[2])) if eidx[tuple(sorted(e))] == k) % 2
                   for k in range(len(edges))] for t in tris]
            r0 = gf2_rank([list(col) for col in zip(*d0)])
            r1 = gf2_rank(d1)
            self.assertEqual(len(edges) - r1 - r0, 2)                       # dim H^1(T^2; Z2) = 2 genuine spin classes (torsor)


# ---------------------------------------------------------------- T403 CFS -> CST (eigenvalue-based relation, Gallai odd hole)
class CfsTimelikeGraph(unittest.TestCase):
    def test_induced_c5(self):
        ops = [np.array([[a, b], [b, d]], float) for a, b, d in [(-1, -1, 1), (1, 1, 1), (-2, 1, 0), (1, -1, -1), (1, -2, 3)]]
        def timelike(x, y):
            lam = np.linalg.eigvals(x @ y)
            return abs(abs(lam[0]) - abs(lam[1])) > 1e-9
        adj = [[i != j and timelike(ops[i], ops[j]) for j in range(5)] for i in range(5)]
        self.assertTrue(all(sum(r) == 2 for r in adj))
        # connected 2-regular graph on 5 vertices is C5; C5 has no transitive orientation (exhaustive)
        edges = [(i, j) for i in range(5) for j in range(i+1, 5) if adj[i][j]]
        self.assertEqual(len(edges), 5)
        for o in range(1 << len(edges)):
            r = {(i, j) if not (o >> e) & 1 else (j, i) for e, (i, j) in enumerate(edges)}
            closed = all((a, c) in r for (a, b) in r for (b2, c) in r if b == b2 and a != c)
            self.assertFalse(closed)


if __name__ == "__main__":
    unittest.main()
