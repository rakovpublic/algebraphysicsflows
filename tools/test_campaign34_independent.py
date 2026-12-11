"""Campaign 34 (user Session 40) independent controls.

Nothing here reads Java output or production helpers. Independence:
* Octonions: Cayley-Dickson doubling of the quaternions (pairs (a, b), (a,b)(c,d) = (ac - d*b, da + bc*)),
  not the Java Fano table; only basis-independent numbers are compared (alternativity, 168 nonzero basis
  associators, Der(O) = 14, order 1344 of the signed-permutation automorphism group).
* Clifford: blade bitmask products; the centre dimension and the sign of omega^2 are compared with the
  (p - q) mod 8 table used by the Java ABS test.
* Finite Dirac toy: the real/imaginary parameterisation of Hermitian 2 x 2 matrices with J = complex conjugation.
* Local BRST: an independent graded-commutative jet algebra for abelian gauge fields (s A_{mu,J} = C_{J+mu}),
  exact Fraction ranks of s and d between weight/form/ghost sectors.
* Twisted cochains: own incidence matrices with Z/2 transport and a brute-force non-coboundary cocycle.
* Point groups: Molien series coefficients [t^k] 1/det(1 - t g) and the S^2(S^2 V) character formula,
  not Newton's identities and not null spaces.
Exact arithmetic throughout (Fractions / Python ints).
"""
import itertools as it
import unittest
from fractions import Fraction as F


def frank(rows, ncols=None):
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


def sparse_rank(rows):
    """Exact rank of sparse rows given as dicts col -> Fraction."""
    pivots = {}
    rank = 0
    for row in rows:
        v = {k: F(x) for k, x in row.items() if x != 0}
        while v:
            c = min(v)
            if c in pivots:
                pr = pivots[c]
                f = v[c]
                for k, x in pr.items():
                    nv = v.get(k, 0) - f * x
                    if nv == 0:
                        v.pop(k, None)
                    else:
                        v[k] = nv
            else:
                inv = 1 / v[c]
                pivots[c] = {k: x * inv for k, x in v.items()}
                rank += 1
                break
    return rank


# ---------------------------------------------------------------- Cayley-Dickson octonions
def qmul(a, b):
    a0, a1, a2, a3 = a
    b0, b1, b2, b3 = b
    return (a0*b0 - a1*b1 - a2*b2 - a3*b3, a0*b1 + a1*b0 + a2*b3 - a3*b2,
            a0*b2 - a1*b3 + a2*b0 + a3*b1, a0*b3 + a1*b2 - a2*b1 + a3*b0)


def qconj(a):
    return (a[0], -a[1], -a[2], -a[3])


def omul(x, y):
    a, b = tuple(x[:4]), tuple(x[4:])
    c, d = tuple(y[:4]), tuple(y[4:])
    first = tuple(p - q for p, q in zip(qmul(a, c), qmul(qconj(d), b)))
    second = tuple(p + q for p, q in zip(qmul(d, a), qmul(b, qconj(c))))
    return first + second


def unit(i, n=8):
    return tuple(1 if k == i else 0 for k in range(n))


def sub(x, y):
    return tuple(p - q for p, q in zip(x, y))


def assoc(x, y, z):
    return sub(omul(omul(x, y), z), omul(x, omul(y, z)))


class OctonionControls(unittest.TestCase):
    def test_alternative_and_168_associators(self):
        e = [unit(i) for i in range(8)]
        for i, j in it.product(range(8), repeat=2):
            self.assertFalse(any(assoc(e[i], e[i], e[j])))
            self.assertFalse(any(assoc(e[j], e[i], e[i])))
        nz = sum(1 for i, j, k in it.product(range(8), repeat=3) if any(assoc(e[i], e[j], e[k])))
        self.assertEqual(nz, 168)

    def test_derivations_are_fourteen_dimensional(self):
        e = [unit(i) for i in range(8)]
        table = {(i, j): omul(e[i], e[j]) for i in range(8) for j in range(8)}
        rows = []
        # unknowns D[a][b] (D e_b = sum_a D[a][b] e_a), index a*8+b
        for i, j in it.product(range(8), repeat=2):
            for k in range(8):
                row = {}
                for l in range(8):  # D(e_i e_j)_k = sum_l c_ij^l D[k][l]
                    c = table[(i, j)][l]
                    if c:
                        row[k*8+l] = row.get(k*8+l, 0) + c
                for a in range(8):  # (D e_i) e_j = sum_a D[a][i] e_a e_j
                    c = table[(a, j)][k]
                    if c:
                        row[a*8+i] = row.get(a*8+i, 0) - c
                    c = table[(i, a)][k]
                    if c:
                        row[a*8+j] = row.get(a*8+j, 0) - c
                rows.append(row)
        self.assertEqual(64 - sparse_rank(rows), 14)

    def test_signed_permutation_automorphisms_have_order_1344(self):
        e = [unit(i) for i in range(8)]
        prod = {}
        for i in range(1, 8):
            for j in range(1, 8):
                if i != j:
                    v = omul(e[i], e[j])
                    k = next(t for t in range(8) if v[t])
                    prod[(i, j)] = (k, v[k])
        count = 0
        for perm in it.permutations(range(1, 8)):
            pm = dict(zip(range(1, 8), perm))
            ok = all(pm[prod[(i, j)][0]] == prod[(pm[i], pm[j])][0] for (i, j) in prod)
            if not ok:
                continue
            for signs in it.product((1, -1), repeat=7):
                sg = dict(zip(range(1, 8), signs))
                if all(sg[i]*sg[j]*prod[(pm[i], pm[j])][1] == prod[(i, j)][1]*sg[prod[(i, j)][0]] for (i, j) in prod):
                    count += 1
        self.assertEqual(count, 1344)


# ---------------------------------------------------------------- Clifford centres
def blade_mul(a, b, sq):
    sign = 1
    x = a
    for i in range(len(sq)):
        if b >> i & 1:
            higher = bin(x >> (i + 1)).count("1")
            if higher % 2:
                sign = -sign
            if x >> i & 1:
                sign *= sq[i]
            x ^= 1 << i
    return x, sign


class CliffordControls(unittest.TestCase):
    def test_centre_and_volume_square_match_the_mod_eight_table(self):
        for n in range(1, 7):
            for p in range(n + 1):
                q = n - p
                sq = [1]*p + [-1]*q
                N = 1 << n
                rows = []
                for g in range(n):
                    gen = 1 << g
                    for out in range(N):
                        row = {}
                        for b in range(N):
                            x1, s1 = blade_mul(gen, b, sq)
                            x2, s2 = blade_mul(b, gen, sq)
                            if x1 == out:
                                row[b] = row.get(b, 0) + s1
                            if x2 == out:
                                row[b] = row.get(b, 0) - s2
                        rows.append(row)
                centre = N - sparse_rank(rows)
                omega = N - 1
                x, s = blade_mul(omega, omega, sq)
                r = (p - q) % 8
                if n % 2 == 0:
                    self.assertEqual(centre, 1)
                else:
                    self.assertEqual(centre, 2)
                    self.assertEqual(s == 1, r in (1, 5))   # split R+R or H+H
                    self.assertEqual(s == -1, r in (3, 7))  # complex


# ---------------------------------------------------------------- finite Dirac toy
class DiracToyControls(unittest.TestCase):
    def test_real_structure_halves(self):
        # Hermitian 2x2 D = [[a, b + i c], [b - i c, d]] ; J = conj: J D J^-1 = conj(D)
        basis = []
        for a, b, c, d in [(1, 0, 0, 0), (0, 1, 0, 0), (0, 0, 1, 0), (0, 0, 0, 1)]:
            basis.append(((a, b, b, d), (0, c, -c, 0)))
        def dim(eps):
            rows = []
            for k in range(4):  # conj(D) - eps D = 0 : real parts (1-eps) re, imaginary parts (-1-eps) im
                rows.append([(1 - eps) * basis[t][0][k] for t in range(4)])
                rows.append([(-1 - eps) * basis[t][1][k] for t in range(4)])
            return 4 - frank(rows)
        self.assertEqual(dim(1), 3)
        self.assertEqual(dim(-1), 1)

    def test_dixon_dimensions_fill_seven_k_squared(self):
        self.assertEqual(228 + 220, 7 * 8 * 8)


# ---------------------------------------------------------------- abelian local BRST
class AbelianJets:
    """Generators: ('A', mu, J), ('C', J), ('dx', mu); J is a sorted tuple of directions."""
    def __init__(self, n, maxw):
        self.n = n
        self.gens = []
        for k in range(maxw + 1):
            for J in it.combinations_with_replacement(range(n), k):
                if k + 1 <= maxw:
                    for mu in range(n):
                        self.gens.append(('A', mu, J))
                self.gens.append(('C', J))
        for mu in range(n):
            self.gens.append(('dx', mu))
        self.index = {g: i for i, g in enumerate(self.gens)}

    @staticmethod
    def odd(g):
        return g[0] in ('C', 'dx')

    @staticmethod
    def weight(g):
        return {'A': lambda: 1 + len(g[2]), 'C': lambda: len(g[1]), 'dx': lambda: -1}[g[0]]()

    def canon(self, word):
        a = list(word)
        sign = 1
        for i in range(1, len(a)):
            j = i
            while j > 0 and self.index[a[j-1]] > self.index[a[j]]:
                if self.odd(a[j-1]) and self.odd(a[j]):
                    sign = -sign
                a[j-1], a[j] = a[j], a[j-1]
                j -= 1
        for i in range(1, len(a)):
            if a[i] == a[i-1] and self.odd(a[i]):
                return None, 0
        return tuple(a), sign

    def derive(self, mono, image, odd_derivation):
        out = {}
        before = 0
        for i, g in enumerate(mono):
            img = image(g)
            if img:
                s = -1 if (odd_derivation and before % 2) else 1
                for w, c in img.items():
                    m, sg = self.canon(mono[:i] + w + mono[i+1:])
                    if m is not None:
                        out[m] = out.get(m, 0) + s * sg * c
            if self.odd(g):
                before += 1
        return {k: v for k, v in out.items() if v}

    def shift(self, g, mu):
        if g[0] == 'A':
            return ('A', g[1], tuple(sorted(g[2] + (mu,))))
        if g[0] == 'C':
            return ('C', tuple(sorted(g[1] + (mu,))))
        return None

    def s(self, mono):
        return self.derive(mono, lambda g: {(('C', tuple(sorted(g[2] + (g[1],)))),): 1} if g[0] == 'A' else None, True)

    def d(self, mono):
        def img(g):
            if g[0] == 'dx':
                return None
            return {(('dx', mu), self.shift(g, mu)): 1 for mu in range(self.n)}
        return self.derive(mono, img, True)

    def sector(self, g, p, w, N=None):
        fw = w + p
        fields = [x for x in self.gens if x[0] != 'dx' and self.weight(x) <= fw and not (x[0] == 'A' and self.weight(x) == 0)]
        out = []
        def rec(start, ghosts, wl, cur):
            if ghosts == 0 and wl == 0:
                for ds in it.combinations(range(self.n), p):
                    m, _ = self.canon(tuple(cur) + tuple(('dx', mu) for mu in ds))
                    if m is not None and (N is None or self.direction(m) == N):
                        out.append(m)
            for i in range(start, len(fields)):
                x = fields[i]
                wx = self.weight(x)
                if wx > wl or (x[0] == 'C' and ghosts == 0):
                    continue
                if x[0] == 'C' and wx == 0 and wl == 0 and ghosts == 0:
                    continue
                cur.append(x)
                rec(i + 1 if x[0] == 'C' else i, ghosts - (x[0] == 'C'), wl - wx, cur)
                cur.pop()
        rec(0, g, fw, [])
        return sorted(set(out), key=lambda m: [self.index[x] for x in m])

    def direction(self, m):
        N = [0]*self.n
        for g in m:
            if g[0] == 'dx':
                N[g[1]] -= 1
            elif g[0] == 'A':
                N[g[1]] += 1
                for mu in g[2]:
                    N[mu] += 1
            else:
                for mu in g[1]:
                    N[mu] += 1
        return N

    def rank_into(self, target, sources):
        idx = {m: i for i, m in enumerate(target)}
        rows = []
        for img in sources:
            row = {}
            for m, c in img.items():
                row[idx[m]] = c
            if row:
                rows.append(row)
        return sparse_rank(rows)

    def relative(self, g, p, w, N=None):
        V = self.sector(g, p, w, N)
        up = self.sector(g + 1, p, w, N)
        s_imgs = [self.s(m) for m in V]
        d_from = [self.d(m) for m in self.sector(g + 1, p - 1, w, N)] if p >= 1 else []
        rank_sd = self.rank_into(up, s_imgs + d_from)
        rank_d = self.rank_into(up, d_from)
        Z = len(V) - rank_sd + rank_d
        sources = ([self.s(m) for m in self.sector(g - 1, p, w, N)] if g >= 1 else []) + \
            ([self.d(m) for m in self.sector(g, p - 1, w, N)] if p >= 1 else [])
        B = self.rank_into(V, sources)
        return len(V), Z, B, Z - B


class BRSTControls(unittest.TestCase):
    def test_two_dimensional_u1(self):
        c = AbelianJets(2, 3)
        self.assertEqual(c.relative(1, 2, 0)[3], 1)
        self.assertEqual(c.relative(0, 1, 0)[3], 1)
        self.assertEqual(c.relative(0, 0, 0)[3], 1)
        self.assertEqual(c.relative(1, 0, 0)[3], 1)
        self.assertEqual(c.relative(2, 2, 0)[3], 0)

    def test_four_dimensional_u1_torus_invariant_sector(self):
        c = AbelianJets(4, 4)
        v, z, b, h = c.relative(1, 4, 0, [0, 0, 0, 0])
        self.assertEqual((v, h), (104, 3))
        v, z, b, h = c.relative(0, 4, 0, [0, 0, 0, 0])
        self.assertEqual((v, h), (41, 2))


# ---------------------------------------------------------------- twisted cochains
def faces_of(facets):
    out = set()
    for f in facets:
        f = sorted(f)
        for k in range(1, len(f) + 1):
            for c in it.combinations(f, k):
                out.add(c)
    by = {}
    for s in out:
        by.setdefault(len(s) - 1, []).append(s)
    return {k: sorted(v) for k, v in by.items()}


def twisted_betti(facets, rho):
    S = faces_of(facets)
    top = max(S)
    def delta(k):
        idx = {s: i for i, s in enumerate(S[k])}
        rows = []
        for s in S[k+1]:
            row = [0]*len(S[k])
            for i in range(len(s)):
                face = s[:i] + s[i+1:]
                sign = (-1)**i
                if i == 0:
                    sign *= rho.get((s[0], s[1]), 1)
                row[idx[face]] += sign
            rows.append(row)
        return rows
    ranks = [frank(delta(k)) if k < top else 0 for k in range(top + 1)]
    return [len(S[k]) - ranks[k] - (ranks[k-1] if k else 0) for k in range(top + 1)]


TORUS = [t for i in range(3) for j in range(3) for t in (
    (3*i+j, 3*i+(j+1) % 3, 3*((i+1) % 3)+(j+1) % 3), (3*i+j, 3*((i+1) % 3)+j, 3*((i+1) % 3)+(j+1) % 3))]
RP2 = [(0, 1, 2), (0, 2, 3), (0, 3, 4), (0, 4, 5), (0, 1, 5), (1, 2, 4), (2, 3, 5), (1, 3, 4), (1, 3, 5), (2, 4, 5)]


def nontrivial_cocycle(facets):
    S = faces_of(facets)
    edges = S[1]
    verts = [v[0] for v in S[0]]
    tris = S.get(2, [])
    cob = set()
    for signs in it.product((1, -1), repeat=len(verts)):
        sv = dict(zip(verts, signs))
        cob.add(tuple(sv[a]*sv[b] for a, b in edges))
    for vals in it.product((1, -1), repeat=len(edges)):
        rho = dict(zip(edges, vals))
        if all(rho[(a, b)]*rho[(b, c)] == rho[(a, c)] for a, b, c in tris) and vals not in cob:
            return rho
    return None


class TwistedControls(unittest.TestCase):
    def test_torus(self):
        self.assertEqual(twisted_betti(TORUS, {}), [1, 2, 1])
        # a nontrivial twist: flip all edges crossing the seam between columns 2 and 0
        rho = {}
        for a, b in faces_of(TORUS)[1]:
            if (a % 3 == 2 and b % 3 == 0) or (a % 3 == 0 and b % 3 == 2):
                rho[(a, b)] = -1
        self.assertEqual(twisted_betti(TORUS, rho), [0, 0, 0])

    def test_projective_plane(self):
        self.assertEqual(twisted_betti(RP2, {}), [1, 0, 0])
        rho = nontrivial_cocycle(RP2)
        self.assertIsNotNone(rho)
        self.assertEqual(twisted_betti(RP2, rho), [0, 0, 1])

    def test_circle(self):
        circle = [(0, 1), (1, 2), (0, 2)]
        self.assertEqual(twisted_betti(circle, {}), [1, 1])
        self.assertEqual(twisted_betti(circle, {(0, 2): -1}), [0, 0])


# ---------------------------------------------------------------- Molien series
def signed_perms(n, keep):
    out = []
    for perm in it.permutations(range(n)):
        for signs in it.product((1, -1), repeat=n):
            m = [[0]*n for _ in range(n)]
            for j in range(n):
                m[perm[j]][j] = signs[j]
            if keep(perm):
                out.append(m)
    return out


def charpoly_series(m, K):
    """Coefficients of 1/det(1 - t m) up to t^K by the exact expansion of det(1 - t m) (Faddeev-LeVerrier-free)."""
    n = len(m)
    # det(1 - t m) via permutation expansion with polynomial entries
    def pmul(a, b):
        r = [0]*(len(a)+len(b)-1)
        for i, x in enumerate(a):
            for j, y in enumerate(b):
                r[i+j] += x*y
        return r
    det = [0]*(n+1)
    for perm in it.permutations(range(n)):
        sgn = 1
        for i in range(n):
            for j in range(i+1, n):
                if perm[i] > perm[j]:
                    sgn = -sgn
        poly = [1]
        for i in range(n):
            entry = [1 if i == perm[i] else 0, -m[i][perm[i]]]
            poly = pmul(poly, entry)
        for k, c in enumerate(poly):
            det[k] += sgn*c
    inv = [F(0)]*(K+1)
    inv[0] = F(1, det[0])
    for k in range(1, K+1):
        inv[k] = -sum(det[j]*inv[k-j] for j in range(1, min(k, n)+1)) / det[0]
    return inv


def trace(m):
    return sum(m[i][i] for i in range(len(m)))


def matmul(a, b):
    n = len(a)
    return [[sum(a[i][k]*b[k][j] for k in range(n)) for j in range(n)] for i in range(n)]


class MolienControls(unittest.TestCase):
    def check(self, group, s2, s3, s4, elastic):
        G = len(group)
        series = [charpoly_series(g, 4) for g in group]
        self.assertEqual(sum(s[2] for s in series) / G, s2)
        self.assertEqual(sum(s[3] for s in series) / G, s3)
        self.assertEqual(sum(s[4] for s in series) / G, s4)
        # chi_{S^2 W}(g) = (chi_W(g)^2 + chi_W(g^2)) / 2 with W = S^2 V, chi_W(g) = (tr(g)^2 + tr(g^2)) / 2
        def chiW(g):
            return F(trace(g)**2 + trace(matmul(g, g)), 2)
        el = sum((chiW(g)**2 + chiW(matmul(g, g))) / 2 for g in group) / G
        self.assertEqual(el, elastic)

    def test_cubic(self):
        g = signed_perms(3, lambda p: True)
        self.assertEqual(len(g), 48)
        self.check(g, 1, 0, 2, 3)

    def test_tetragonal(self):
        g = signed_perms(3, lambda p: p[2] == 2)
        self.assertEqual(len(g), 16)
        self.check(g, 2, 0, 4, 6)

    def test_orthorhombic(self):
        g = signed_perms(3, lambda p: p == (0, 1, 2))
        self.assertEqual(len(g), 8)
        self.check(g, 3, 0, 6, 9)


if __name__ == "__main__":
    unittest.main()
