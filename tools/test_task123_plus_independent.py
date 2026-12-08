"""Session 16 (Tasks123-145) independent controls.

Every check re-derives the statement with code that does NOT call the Java engine and uses
different algorithms (Fraction arithmetic, Jacobi pivots after a random unimodular congruence
instead of the Java Schur pivots, a different octonion Fano convention, explicit 3D CDT simplicial
complexes with explicit (2,6) and (2,3) moves, Pfaffians by matching expansion).  Only
test_task121_contour_representation is NUMERICAL evidence (P1): it confirms the analytic
pole/branch-cut decomposition and is not used to certify any exact identity.
"""
import itertools, math, random, unittest
from fractions import Fraction as Fr


# ---------------------------------------------------------------- exact linear algebra
def rank(rows):
    A = [[Fr(x) for x in r] for r in rows]
    if not A:
        return 0
    r = 0
    m = len(A[0])
    for c in range(m):
        p = next((i for i in range(r, len(A)) if A[i][c] != 0), None)
        if p is None:
            continue
        A[r], A[p] = A[p], A[r]
        pv = A[r][c]
        for i in range(len(A)):
            if i != r and A[i][c] != 0:
                f = A[i][c] / pv
                A[i] = [a - f * b for a, b in zip(A[i], A[r])]
        r += 1
        if r == len(A):
            break
    return r


def matmul(A, B):
    Bt = list(zip(*B))
    return [[sum(a * b for a, b in zip(r, c) if a and b) for c in Bt] for r in A]


def add(A, B, s=1):
    return [[a + s * b for a, b in zip(r, q)] for r, q in zip(A, B)]


def T(A):
    return [list(r) for r in zip(*A)]


def zeros(n, m=None):
    return [[Fr(0)] * (m if m is not None else n) for _ in range(n)]


def eye(n):
    return [[Fr(int(i == j)) for j in range(n)] for i in range(n)]


def iszero(A):
    return all(x == 0 for r in A for x in r)


# ---------------------------------------------------------------- CDT strips (independent re-implementation)
def periodic_strip(layers):
    LV, times, nxt = [], [], 0
    for t, n in enumerate(layers):
        LV.append(list(range(nxt, nxt + n))); times += [t] * n; nxt += n
    tris = []
    for t in range(len(layers) - 1):
        b, u = LV[t], LV[t + 1]; m, n = len(b), len(u); i = j = 0
        while i < m or j < n:
            if j == n or (i < m and (i + 1) * n <= (j + 1) * m):
                tris.append((b[i % m], b[(i + 1) % m], u[j % n])); i += 1
            else:
                tris.append((b[i % m], u[(j + 1) % n], u[j % n])); j += 1
    return times, sorted({tuple(sorted(x)) for x in tris})


def open_strip(layers):
    LV, times, nxt = [], [], 0
    for t, n in enumerate(layers):
        LV.append(list(range(nxt, nxt + n))); times += [t] * n; nxt += n
    tris = []
    for t in range(len(layers) - 1):
        b, u = LV[t], LV[t + 1]; i = j = 0
        while i < len(b) - 1 or j < len(u) - 1:
            if j == len(u) - 1 or (i < len(b) - 1 and (i + 1) * len(u) >= (j + 1) * len(b)):
                tris.append((b[i], b[i + 1], u[j])); i += 1
            else:
                tris.append((b[i], u[j + 1], u[j])); j += 1
    return times, sorted({tuple(sorted(x)) for x in tris})


def cochain(times, tris):
    V = len(times)
    E = sorted({p for f in tris for p in itertools.combinations(f, 2)})
    F = tris
    ei = {e: k for k, e in enumerate(E)}
    n = V + len(E) + len(F)
    d = zeros(n)
    for k, (a, b) in enumerate(E):
        d[V + k][a] -= 1; d[V + k][b] += 1
    for k, (a, b, c) in enumerate(F):
        r = V + len(E) + k
        d[r][V + ei[(b, c)]] += 1; d[r][V + ei[(a, c)]] -= 1; d[r][V + ei[(a, b)]] += 1
    deg = [0] * V + [1] * len(E) + [2] * len(F)
    return V, E, F, d, deg


def block(a, b, c, dd):
    return [ra + rb for ra, rb in zip(a, b)] + [rc + rd for rc, rd in zip(c, dd)]


class Task123DoubledHodge(unittest.TestCase):
    def check(self, times, tris, kerD):
        V, E, F, d, deg = cochain(times, tris); n = len(deg)
        D = add(d, T(d))
        eps = [[Fr((-1) ** deg[i]) if i == j else Fr(0) for j in range(n)] for i in range(n)]
        dt = matmul(eps, T(d)); Dt = add(dt, T(dt))
        self.assertTrue(iszero(matmul(dt, dt)))
        H = [[Fr(1 if deg[i] == 0 else -1) if i == j else Fr(0) for j in range(n)] for i in range(n)]
        self.assertTrue(iszero(add(matmul(matmul(H, Dt), H), D)))          # H Dtilde H = -D
        Z = zeros(n)
        D2 = block(D, Z, Z, Dt); G = block(Z, H, H, Z)
        self.assertTrue(iszero(add(matmul(G, D2), matmul(D2, G))))
        self.assertEqual(matmul(G, G), eye(2 * n))
        self.assertEqual(n - rank(D), kerD)
        # dim(ker D2 cap ker(G-1)) - dim(ker D2 cap ker(G+1)) by stacking the two systems
        k_plus = 2 * n - rank(D2 + add(G, eye(2 * n), -1))
        k_minus = 2 * n - rank(D2 + add(G, eye(2 * n), 1))
        self.assertEqual(k_plus - k_minus, 0)
        self.assertEqual(k_plus, kerD)
        self.assertNotEqual(V, len(F))                                     # no primal C0<->C2 bijection

    def test_cylinder(self):
        self.check(*periodic_strip([3, 3, 3]), 2)

    def test_disk(self):
        self.check(*open_strip([2, 3, 2]), 1)


# ---------------------------------------------------------------- Task124/127/128 gauged overlap
def flat_z2(times, E, F):
    ei = {e: k for k, e in enumerate(E)}
    rows = [(1 << ei[(a, b)]) | (1 << ei[(b, c)]) | (1 << ei[(a, c)]) for (a, b, c) in F]
    hol = 0
    for k, (a, b) in enumerate(E):
        if times[a] == 0 and times[b] == 0:
            hol |= 1 << k
    m = len(E); rows.append(hol | (1 << m))
    R = rows[:]; piv = []; r = 0
    for c in range(m):
        p = next((i for i in range(r, len(R)) if R[i] >> c & 1), None)
        if p is None:
            continue
        R[r], R[p] = R[p], R[r]
        for i in range(len(R)):
            if i != r and R[i] >> c & 1:
                R[i] ^= R[r]
        piv.append(c); r += 1
    assert all(not (R[i] >> m & 1) for i in range(r, len(R)))
    w = [0] * m
    for i, c in enumerate(piv):
        w[c] = R[i] >> m & 1
    return w


PH = [(1, 0), (0, 1), (-1, 0), (0, -1)]


def gauged(times, tris, q, s):
    V, E, F, _, deg = cochain(times, tris); n = len(deg)
    ei = {e: k for k, e in enumerate(E)}
    first, last = {}, {}
    for x, t in enumerate(times):
        first[t] = min(first.get(t, x), x); last[t] = max(last.get(t, x), x)
    ph = [0] * len(E)
    for k, (a, b) in enumerate(E):
        if times[a] == times[b] and a == first[times[a]] and b == last[times[a]] and b - a >= 2:
            ph[k] = (q * times[a]) % 4
    if s:
        w = flat_z2(times, E, F)
        ph = [(p + 2 * x) % 4 for p, x in zip(ph, w)]
    re, im = zeros(n), zeros(n)

    def put(r, c, k):
        re[r][c] += PH[k][0]; im[r][c] += PH[k][1]
    for k, (a, b) in enumerate(E):
        re[V + k][a] -= 1; put(V + k, b, ph[k])
    for k, (a, b, c) in enumerate(F):
        r = V + len(E) + k
        put(r, V + ei[(b, c)], ph[ei[(a, b)]]); re[r][V + ei[(a, c)]] -= 1; re[r][V + ei[(a, b)]] += 1
    return V, E, F, deg, re, im


def realify(re, im):
    return [r1 + [-x for x in r2] for r1, r2 in zip(re, im)] + [r2 + r1 for r1, r2 in zip(re, im)]


def jacobi_signature(S, seed=7):
    """Signature of an INVERTIBLE symmetric S: random unimodular congruence, then Jacobi's rule
    (pivots of plain Gaussian elimination = ratios of leading principal minors)."""
    rnd = random.Random(seed); n = len(S)
    for _ in range(30):
        P = eye(n)
        for _ in range(3 * n):
            i, j = rnd.randrange(n), rnd.randrange(n)
            if i != j:
                c = rnd.choice([-1, 1])
                for r in range(n):
                    P[r][j] += c * P[r][i]
        B = matmul(matmul(T(P), S), P); pos = neg = 0; ok = True
        for c in range(n):
            if B[c][c] == 0:
                ok = False; break
            if B[c][c] > 0:
                pos += 1
            else:
                neg += 1
            for i in range(c + 1, n):
                if B[i][c] != 0:
                    f = B[i][c] / B[c][c]
                    B[i] = [a - f * b for a, b in zip(B[i], B[c])]
        if ok:
            return pos - neg
    raise RuntimeError('no generic congruence found')


class Task124GaugedOverlap(unittest.TestCase):
    def indices(self, times, tris, m, q, s):
        V, E, F, deg, re, im = gauged(times, tris, q, s); n = len(deg)
        d = realify(re, im); dA = T(d); D = add(d, dA); N = 2 * n
        eps = [[Fr((-1) ** deg[i % n]) if i == j else Fr(0) for j in range(N)] for i in range(N)]
        J = zeros(N)
        for i in range(n):
            J[i][n + i] = Fr(-1); J[n + i][i] = Fr(1)
        iD = matmul(J, D)
        mI = [[Fr(m) if i == j else Fr(0) for j in range(N)] for i in range(N)]
        out = []
        for W in (matmul(D, D), add(matmul(dA, d), matmul(d, dA), -1), matmul(dA, d)):
            H = matmul(eps, add(add(iD, W), mI, -1))
            self.assertEqual(H, T(H))
            out.append(Fr(-jacobi_signature(H), 4))
        chi = V - len(E) + len(F)
        return out, chi, iszero(matmul(d, d))

    def test_functional_wilson_law_and_backgrounds(self):
        times, tris = periodic_strip([3, 3])
        flat = {}
        for q, s in [(0, 0), (0, 1), (1, 0), (2, 0)]:
            (a, b, c), chi, fl = self.indices(times, tris, Fr(1, 2), q, s)
            self.assertEqual(a, Fr(chi, 2))                                # T124.1 gauge-blind law
            flat[(q, s)] = fl
        self.assertTrue(flat[(0, 1)])                                      # NS twist is flat
        self.assertFalse(flat[(1, 0)])                                     # q=1 is curved

    def test_disk_half_integer(self):
        times, tris = open_strip([2, 2, 2])
        (a, b, c), chi, _ = self.indices(times, tris, Fr(1, 2), 0, 0)
        self.assertEqual((a, chi), (Fr(1, 2), 1))
        (a, b, c), chi, _ = self.indices(times, tris, Fr(-1, 2), 0, 0)
        self.assertEqual(a, Fr(-1, 2))


# ---------------------------------------------------------------- Task125: explicit 3D CDT S^2 x S^1 and CDT moves
def staircase_3d(surface_tris, nverts, T_):
    """Closed periodic-time 3D CDT: prism abc x [t,t+1] (a<b<c) -> (abc c'),(ab b'c'),(a a'b'c')."""
    vid = lambda x, t: (t % T_) * nverts + x
    tets = []
    for t in range(T_):
        for tri in surface_tris:
            a, b, c = sorted(tri)
            A, B, C = vid(a, t), vid(b, t), vid(c, t)
            A1, B1, C1 = vid(a, t + 1), vid(b, t + 1), vid(c, t + 1)
            tets += [tuple(sorted(x)) for x in ((A, B, C, C1), (A, B, B1, C1), (A, A1, B1, C1))]
    return tets


def typed_counts(tets, time, T_):
    faces = {k: set() for k in range(4)}
    for tet in tets:
        for k in range(1, 5):
            for f in itertools.combinations(tet, k):
                faces[k - 1].add(f)

    def lows(f):
        ts = [time[x] for x in f]; tset = set(ts)
        if len(tset) == 1:
            return len(f), 0
        t0, t1 = sorted(tset)
        lo = t0 if (t1 - t0) % T_ == 1 else t1
        return sum(1 for x in ts if x == lo), sum(1 for x in ts if x != lo)
    c = dict.fromkeys(ORDER, 0); c['v'] = len(faces[0])
    for e in faces[1]:
        c['es' if lows(e)[1] == 0 else 'et'] += 1
    for f in faces[2]:
        lo, hi = lows(f); c['fs' if hi == 0 else ('f21' if lo == 2 else 'f12')] += 1
    for t in faces[3]:
        lo, hi = lows(t); c['T31' if lo == 3 else ('T13' if lo == 1 else 'T22')] += 1
    return c


ORDER = ['v', 'es', 'et', 'fs', 'f21', 'f12', 'T31', 'T13', 'T22']
SG = [1, -1, -1, 1, 1, 1, -1, -1, -1]


def tri_index(tets):
    d = {}
    for t in tets:
        for f in itertools.combinations(t, 3):
            d.setdefault(f, []).append(t)
    return d


def move_26(tets, time, newv):
    for tri, ts in tri_index(tets).items():
        if len({time[x] for x in tri}) == 1 and len(ts) == 2:
            t1, t2 = ts
            p = [x for x in t1 if x not in tri][0]; q = [x for x in t2 if x not in tri][0]
            new = [t for t in tets if t not in (t1, t2)]
            for (x, y) in itertools.combinations(tri, 2):
                new.append(tuple(sorted((x, y, newv, p)))); new.append(tuple(sorted((x, y, newv, q))))
            time[newv] = time[tri[0]]
            return new
    raise RuntimeError('no (2,6) site')


def move_23(tets, time):
    edges = {e for t in tets for e in itertools.combinations(t, 2)}
    for tri, ts in tri_index(tets).items():
        if len(ts) != 2 or len({time[x] for x in tri}) == 1:
            continue
        t1, t2 = ts
        d = [x for x in t1 if x not in tri][0]; e = [x for x in t2 if x not in tri][0]
        if time[d] == time[e] or tuple(sorted((d, e))) in edges:
            continue
        new = [t for t in tets if t not in (t1, t2)]
        for (x, y) in itertools.combinations(tri, 2):
            new.append(tuple(sorted((x, y, d, e))))
        return new
    raise RuntimeError('no (2,3) site')


def vec(c):
    return [c[k] for k in ORDER]


class Task125FoliatedIndex(unittest.TestCase):
    TET = [(0, 1, 2), (0, 1, 3), (0, 2, 3), (1, 2, 3)]
    OCT = [(0, 2, 4), (0, 2, 5), (0, 3, 4), (0, 3, 5), (1, 2, 4), (1, 2, 5), (1, 3, 4), (1, 3, 5)]

    def test_relations_moves_and_foliated_index(self):
        m = [Fr(1), Fr(1, 3), 0, 0, 0, 0, 0, 0, 0]           # invariant, m_v - m_et = 1
        for mv in ([1, 3, 2, 2, 3, 3, 2, 2, 0], [0, 0, 1, 0, 1, 1, 0, 0, 1]):
            self.assertEqual(sum(s * x * y for s, x, y in zip(SG, m, mv)), 0)
        for surf, nv in ((self.TET, 4), (self.OCT, 6)):
            for T_ in (3, 4):
                tets = staircase_3d(surf, nv, T_)
                time = {t * nv + x: t for t in range(T_) for x in range(nv)}
                c = typed_counts(tets, time, T_)
                A, B, C = 2 * T_, c['fs'], c['T22']
                self.assertEqual(vec(c), [A + Fr(B, 2), Fr(3 * B, 2), A + B + C, B,
                                          Fr(3 * B + 2 * C, 2), Fr(3 * B + 2 * C, 2), B, B, C])
                t2 = move_26(tets, time, max(time) + 1); c2 = typed_counts(t2, time, T_)
                self.assertEqual([x - y for x, y in zip(vec(c2), vec(c))], [1, 3, 2, 2, 3, 3, 2, 2, 0])
                t3 = move_23(t2, time); c3 = typed_counts(t3, time, T_)
                self.assertEqual([x - y for x, y in zip(vec(c3), vec(c2))], [0, 0, 1, 0, 1, 1, 0, 0, 1])
                for cc in (c, c2, c3):
                    self.assertEqual(sum(s * x * y for s, x, y in zip(SG, m, vec(cc))), 2 * T_)

    def test_pachner_untyped_forces_m0_equal_m1_in_3d(self):
        rows = [[1, -4, 6, -3], [0, -1, 2, -1]]
        self.assertEqual(rank(rows), 2)
        for m in ([1, 1, 1, 1], [3, 3, 2, 1]):
            self.assertTrue(all(sum(a * b for a, b in zip(r, m)) == 0 for r in rows))
            self.assertEqual(m[0], m[1])


# ---------------------------------------------------------------- Task129: colour centraliser, DIFFERENT Fano convention
FANO = [(1, 2, 4), (2, 3, 5), (3, 4, 6), (4, 5, 7), (5, 6, 1), (6, 7, 2), (7, 1, 3)]


def omul_table():
    M = [[None] * 8 for _ in range(8)]
    for i in range(8):
        M[0][i] = (1, i); M[i][0] = (1, i)
    for i in range(1, 8):
        M[i][i] = (-1, 0)
    for (a, b, c) in FANO:
        for (x, y, z) in ((a, b, c), (b, c, a), (c, a, b)):
            M[x][y] = (1, z); M[y][x] = (-1, z)
    return M


def nullspace(rows, n):
    A = [[Fr(x) for x in r] for r in rows]; piv = []; r = 0
    for c in range(n):
        p = next((i for i in range(r, len(A)) if A[i][c] != 0), None)
        if p is None:
            continue
        A[r], A[p] = A[p], A[r]; pv = A[r][c]; A[r] = [x / pv for x in A[r]]
        for i in range(len(A)):
            if i != r and A[i][c] != 0:
                f = A[i][c]; A[i] = [a - f * b for a, b in zip(A[i], A[r])]
        piv.append(c); r += 1
    out = []
    for f in [c for c in range(n) if c not in piv]:
        v = [Fr(0)] * n; v[f] = Fr(1)
        for i, c in enumerate(piv):
            v[c] = -A[i][f]
        out.append(v)
    return out


class Task129ColourCentraliser(unittest.TestCase):
    def test_dims(self):
        M = omul_table(); eq = []
        for a in range(8):
            for b in range(8):
                for k in range(8):
                    row = [0] * 64; s, c = M[a][b]
                    row[k * 8 + c] += s
                    for x in range(8):
                        s2, c2 = M[x][b]
                        if c2 == k:
                            row[x * 8 + a] -= s2
                        s3, c3 = M[a][x]
                        if c3 == k:
                            row[x * 8 + b] -= s3
                    eq.append(row)
        g2 = nullspace(eq, 64); self.assertEqual(len(g2), 14)
        mats = [[[v[i * 8 + j] for j in range(8)] for i in range(8)] for v in g2]
        st = nullspace([[m[i][7] for m in mats] for i in range(8)], len(mats))
        su3 = [[[sum(c * m[i][j] for c, m in zip(v, mats)) for j in range(8)] for i in range(8)] for v in st]
        self.assertEqual(len(su3), 8)
        for n, (cent, compact) in ((1, (6, 2)), (2, (24, 10))):
            N = 8 * n
            big = [[[(s[i % 8][j % 8] if i // 8 == j // 8 else 0) for j in range(N)] for i in range(N)] for s in su3]
            rows = []
            for s in big:
                for i in range(N):
                    for j in range(N):
                        r = [0] * (N * N)
                        for k in range(N):
                            if s[k][j]:
                                r[i * N + k] += s[k][j]
                            if s[i][k]:
                                r[k * N + j] -= s[i][k]
                        if any(r):
                            rows.append(r)
            self.assertEqual(N * N - rank(rows), cent)
            asym = []
            for i in range(N):
                for j in range(i, N):
                    r = [0] * (N * N); r[i * N + j] += 1; r[j * N + i] += 1; asym.append(r)
            self.assertEqual(N * N - rank(rows + asym), compact)


# ---------------------------------------------------------------- Task140: Pauli-Jordan Pfaffian by matching expansion
def pf_matchings(A):
    n = len(A)
    if n == 0:
        return 1
    if n % 2:
        return 0
    tot = 0
    for j in range(1, n):
        if A[0][j]:
            rest = [k for k in range(1, n) if k != j]
            tot += (-1) ** (j - 1) * A[0][j] * pf_matchings([[A[a][b] for b in rest] for a in rest])
    return tot


class Task140PauliJordan(unittest.TestCase):
    def test_distribution(self):
        expect = {2: (1, 0, 1), 4: (7, 1, 16), 6: (135, 45, 540)}
        for N, (p, m, z) in expect.items():
            cnt = [0, 0, 0]; ker = 0
            for perm in itertools.permutations(range(N)):
                A = [[(1 if (i < j and perm[i] < perm[j]) else (-1 if (j < i and perm[j] < perm[i]) else 0))
                      for j in range(N)] for i in range(N)]
                v = pf_matchings(A); self.assertIn(v, (-1, 0, 1))
                cnt[{1: 0, -1: 1, 0: 2}[v]] += 1; ker += N - rank(A)
            self.assertEqual(tuple(cnt), (p, m, z))
            self.assertEqual(Fr(p - m, math.factorial(N)), Fr(1, 2 ** (N // 2)))
            self.assertEqual(Fr(p + m, math.factorial(N)), Fr(2, N + 2))
        self.assertEqual(Fr(ker, 720), Fr(17, 10))


# ---------------------------------------------------------------- Task121 analytic review (NUMERICAL P1 confirmation)
def laguerre(N, x):
    a, b = 1.0, 1.0 - x
    if N == 0:
        return a
    for k in range(1, N):
        a, b = b, ((2 * k + 1 - x) * b - k * a) / (k + 1)
    return b


def exact_E2(N):
    s = [(-1) ** k * math.comb(2 * k, k) for k in range(N + 1)]; A = [0] * (N + 1)
    for u in range(N + 1):
        A[u] = s[u] + sum(s[k] * A[u - 1 - k] for k in range(u))
    a = [A[u] - (2 if u % 2 == 0 else -2) + (1 if u == 0 else 0) for u in range(N + 1)]
    return sum(Fr(math.comb(N, u) * a[u], math.factorial(u)) for u in range(1, N + 1))


class Task121ContourReview(unittest.TestCase):
    def test_task121_contour_representation(self):
        from scipy.integrate import quad
        r5 = math.sqrt(5)
        for N in (5, 10, 20, 40):
            def f(y):
                sp = -1j / math.sqrt(4 * y - 1)
                g = sp / (1 + y * sp)
                return (2 * g.imag) / (2 * math.pi) * (1 / (-y)) * laguerre(N, 1 / y)
            cut = quad(f, 0.25, 1.0, limit=400)[0] + quad(f, 1.0, math.inf, limit=400)[0]
            lhs = float(exact_E2(N)); pole = laguerre(N, 2 - r5) / r5
            resid = lhs - (1 + pole - 2 * laguerre(N, 1.0))
            self.assertAlmostEqual(abs(resid), abs(cut), delta=1e-6 * max(1.0, abs(lhs)))
            self.assertLess(abs(cut), 2 * math.e ** 2)


if __name__ == '__main__':
    unittest.main()
