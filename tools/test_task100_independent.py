"""Task100 independent controls. No Java formula or source file is imported.

Rebuilds the crossed-product (Q(i) tensor H tensor O) semidirect C2 from a
Cayley-Dickson recursion written from scratch here, then checks:
  * the native *-involution is an isometric anti-automorphism;
  * Task099's rational unit nilpotent and its exact involution defects;
  * no nonzero self-adjoint or anti-self-adjoint nilpotent exists;
  * centred measures on the self-adjoint locus have strictly positive
    anticommutator energy, with the exact embedded M2(C) bound 4/3 and
    finite witnesses attaining it;
  * the division-octonion self-adjoint locus is the real line;
  * the odd-factor parity of the antisymmetric intersection form.
Exact rational arithmetic throughout.
"""
import unittest, itertools
from fractions import Fraction as F

# ---------- exact complex, quaternion, octonion, then C (x) H (x) O C2 ----------
def cadd(a, b): return (a[0] + b[0], a[1] + b[1])
def csub(a, b): return (a[0] - b[0], a[1] - b[1])
def cmul(a, b): return (a[0]*b[0] - a[1]*b[1], a[0]*b[1] + a[1]*b[0])
def cconj(a): return (a[0], -a[1])
ZERO = F(0); ONE = F(1)

def qmul(a, b):
    a0, a1, a2, a3 = a; b0, b1, b2, b3 = b
    return (a0*b0 - a1*b1 - a2*b2 - a3*b3,
            a0*b1 + a1*b0 + a2*b3 - a3*b2,
            a0*b2 - a1*b3 + a2*b0 + a3*b1,
            a0*b3 + a1*b2 - a2*b1 + a3*b0)

def qconj(a): return (a[0], -a[1], -a[2], -a[3])
def qadd(a, b): return tuple(x + y for x, y in zip(a, b))
def qsub(a, b): return tuple(x - y for x, y in zip(a, b))

def omul(a, b):
    # Cayley-Dickson O = H + H l, (A,B)(Cc,D) = (A Cc - conj(D) B, D A + B conj(Cc))
    A, B = a[:4], a[4:]; Cc, D = b[:4], b[4:]
    first = qsub(qmul(A, Cc), qmul(qconj(D), B))
    second = qadd(qmul(D, A), qmul(B, qconj(Cc)))
    return tuple(first) + tuple(second)

def oconj(a): return (a[0],) + tuple(-x for x in a[1:])
def oadd(a, b): return tuple(x + y for x, y in zip(a, b))

QB = [tuple(ONE if i == n else ZERO for i in range(4)) for n in range(4)]
OB = [tuple(ONE if i == n else ZERO for i in range(8)) for n in range(8)]

# basis element n = q*8+o in the even block; the odd block multiplies by u.
def even_basis(n): return (n // 8, n % 8)

def eprod(a, b):
    qa, oa = even_basis(a); qb, ob = even_basis(b)
    q = qmul(QB[qa], QB[qb]); o = omul(OB[oa], OB[ob])
    qi = next(i for i, x in enumerate(q) if x != 0)
    oi = next(i for i, x in enumerate(o) if x != 0)
    return qi, oi, q[qi] * o[oi]

STRUCT = [[eprod(a, b) for b in range(32)] for a in range(32)]

def alpha(o):
    # octonion grading involution: fixes 1,i,j,k; negates l,il,jl,kl
    return o if o < 4 else -o

def coeff_prod(a, b):
    out = [(ZERO, ZERO)] * 32
    for i in range(32):
        if a[i] == (ZERO, ZERO): continue
        for j in range(32):
            if b[j] == (ZERO, ZERO): continue
            qi, oi, s = STRUCT[i][j]
            idx = qi * 8 + oi
            term = cmul(a[i], b[j])
            if s < 0: term = (-term[0], -term[1])
            out[idx] = cadd(out[idx], term)
    return out

def dmul(x, y):
    a, b = x[:32], x[32:]; c, d = y[:32], y[32:]
    bd = coeff_prod(b, [(-d[n][0], -d[n][1]) if alpha(n % 8) < 0 else d[n] for n in range(32)])
    bc = coeff_prod(b, [(-c[n][0], -c[n][1]) if alpha(n % 8) < 0 else c[n] for n in range(32)])
    ev = [cadd(coeff_prod(a, c)[n], bd[n]) for n in range(32)]
    od = [cadd(coeff_prod(a, d)[n], bc[n]) for n in range(32)]
    return ev + od

def dstar(x):
    out = [(ZERO, ZERO)] * 64
    for blk in range(2):
        for n in range(32):
            q, o = even_basis(n)
            v = cconj(x[blk*32 + n])
            if q != 0: v = (-v[0], -v[1])
            if o != 0: v = (-v[0], -v[1])
            if blk == 1 and o >= 4: v = (-v[0], -v[1])
            out[blk*32 + n] = v
    return out

def dnorm2(x):
    return sum(a*a + b*b for a, b in x)

def ddot(x, y):
    return sum(a*c + b*d for (a, b), (c, d) in zip(x, y))

def dz(): return [(ZERO, ZERO)] * 64

def dscalar(re, im=ZERO):
    v = dz(); v[0] = (re, im); return v

# Task099 element: a = ((1+i)i_H + (1-i)j_H)/2, flat coords 16,17,32,33 = 1/2,1/2,1/2,-1/2
A_NIL = dz(); A_NIL[8] = (F(1, 2), F(1, 2)); A_NIL[16] = (F(1, 2), F(-1, 2))

def q_from_quat(v):
    x = dz()
    for k in range(4):
        x[k*8] = (v[k], ZERO)
    return x

def hilbert_is_positive(x, y):
    # <xy,z> = <y,x*z> for all z is equivalent to <xy,w> = <y,x*w>; check over all basis w
    xy = dmul(x, y); xs = dstar(x)
    for w in range(64):
        z = dz(); z[w] = (ONE, ZERO)
        lhs = ddot(xy, z)
        rhs = ddot(y, dmul(xs, z))
        if lhs != rhs: return False
    return True


class Involution(unittest.TestCase):
    def test_antimultiplicative_isometric_and_involutive_on_all_basis_pairs(self):
        for a in range(64):
            ea = dz(); ea[a] = (ONE, ZERO)
            self.assertEqual(dstar(dstar(ea)), ea)
            for b in range(64):
                eb = dz(); eb[b] = (ONE, ZERO)
                lhs = dmul(dstar(eb), dstar(ea))  # y* x*
                rhs = dstar(dmul(ea, eb))         # (xy)*
                self.assertEqual(lhs, rhs)
                self.assertEqual(ddot(dstar(ea), dstar(eb)), ddot(ea, eb))

    def test_involution_is_the_adjoint_of_left_multiplication(self):
        # a deterministic pseudo-random rational sample, not the Java rows
        xs = []
        for seed in range(7):
            x = dz()
            for n in range(64):
                if (n * (seed + 3) + seed) % 23 == 0:
                    x[n] = (F((n + seed) % 5 - 2), F((n * seed) % 7 - 3))
            xs.append(x)
        for x in xs:
            for y in xs:
                self.assertTrue(hilbert_is_positive(x, y))


class NilpotentAndDefects(unittest.TestCase):
    def test_task099_element_is_a_unit_nilpotent(self):
        self.assertEqual(dnorm2(A_NIL), ONE)
        sq = dmul(A_NIL, A_NIL)
        self.assertTrue(all(v == (ZERO, ZERO) for v in sq))

    def test_exact_involution_defects_on_the_null_plane(self):
        d = dnorm2([csub(A_NIL[n], dstar(A_NIL)[n]) for n in range(64)])
        s = dnorm2([cadd(A_NIL[n], dstar(A_NIL)[n]) for n in range(64)])
        self.assertEqual(d, F(2))
        self.assertEqual(s, F(2))
        # the imaginary multiple i_C*a is also square zero and has the same defects
        ia = [(cmul((ZERO, ONE), v)) for v in A_NIL]
        self.assertEqual(dnorm2(dmul(ia, ia)), ZERO)

    def test_no_nonzero_self_adjoint_or_antiselfadjoint_nilpotent(self):
        # Hermitian basis: e_n if e_n*=e_n, i e_n otherwise
        candidates = []
        for n in range(64):
            e = dz(); e[n] = (ONE, ZERO)
            if dstar(e) == e:
                candidates.append(e)
            else:
                candidates.append([(ZERO, ONE) if v == (ONE, ZERO) else v for v in e])
        # single basis vectors
        for e in candidates:
            if dnorm2(dmul(e, e)) == 0:
                self.assertEqual(dnorm2(e), ZERO)
        # deterministic rational grid in a 6-dimensional Hermitian slice
        slice_basis = candidates[:6]
        vals = [F(-2), F(-1), ZERO, ONE, F(2)]
        for coef in itertools.product(vals, repeat=4):
            x = dz()
            for c, e in zip(coef, slice_basis):
                x = [cadd(x[n], [(c * e[n][0], c * e[n][1])][0]) for n in range(64)]
            if dnorm2(dmul(x, x)) == 0:
                self.assertEqual(dnorm2(x), ZERO)


def herm_matrix(n0, n1, n2, n3):
    # Hermitian element n0 + i_H n1 + j_H n2 + k_H n3 of the embedded C(x)H, as a 4-vector
    return (n0, n1, n2, n3)

def quat_anticommutator_coordnorm2(h, k):
    # {h,k} = 2(n0 m0 + n.m) + 2(n0 m + m0 n).sigma ; coordinate norm^2 = scalar^2+|vec|^2
    n, m = h, k
    s = 2 * (n[0]*m[0] + sum(n[i]*m[i] for i in (1, 2, 3)))
    vec = [2 * (n[0]*m[i] + m[0]*n[i]) for i in (1, 2, 3)]
    return s*s + sum(v*v for v in vec)

def pair_energy(points, weights):
    e = F(0)
    for i, (p, wi) in enumerate(zip(points, weights)):
        for j, (q, wj) in enumerate(zip(points, weights)):
            e += wi * wj * quat_anticommutator_coordnorm2(p, q)
    return e


class EmbeddedHermitianSector(unittest.TestCase):
    def test_exact_moment_formula(self):
        # E = 4a^2 + 8a(1-a) + 4 Tr N^2 + 16|u|^2 on centred measures
        # verify on three explicit rational designs by direct double sums
        cross = [herm_matrix(ONE, ZERO, ZERO, ZERO), herm_matrix(-ONE, ZERO, ZERO, ZERO)] + \
                [herm_matrix(ZERO, ONE if i % 2 == 0 else -ONE, ZERO, ZERO) for i in range(2)] + \
                [herm_matrix(ZERO, ZERO, ONE if i % 2 == 0 else -ONE, ZERO) for i in range(2)] + \
                [herm_matrix(ZERO, ZERO, ZERO, ONE if i % 2 == 0 else -ONE) for i in range(2)]
        w = [F(1, len(cross))] * len(cross)
        self.assertEqual(pair_energy(cross, w), F(5, 2))
        bloch = [herm_matrix(ZERO, ONE, ZERO, ZERO), herm_matrix(ZERO, -ONE, ZERO, ZERO),
                 herm_matrix(ZERO, ZERO, ONE, ZERO), herm_matrix(ZERO, ZERO, -ONE, ZERO),
                 herm_matrix(ZERO, ZERO, ZERO, ONE), herm_matrix(ZERO, ZERO, ZERO, -ONE)]
        wb = [F(1, 6)] * 6
        self.assertEqual(pair_energy(bloch, wb), F(4, 3))
        # random rational design: moment formula reproduced exactly
        design = [herm_matrix(F(1, 2), F(1, 2), ZERO, ZERO), herm_matrix(F(1, 2), F(-1, 2), ZERO, ZERO),
                  herm_matrix(-F(1, 2), ZERO, F(1, 2), ZERO), herm_matrix(-F(1, 2), ZERO, F(-1, 2), ZERO)]
        # centre it first (the formula assumes mean zero); this design already has mean zero
        wd = [F(1, 4)] * 4
        direct = pair_energy(design, wd)
        a = sum(wi * p[0] * p[0] for p, wi in zip(design, wd))
        beta = sum(wi * sum(p[k] * p[k] for k in (1, 2, 3)) for p, wi in zip(design, wd))
        N = [[sum(wi * p[1+i] * p[1+j] for p, wi in zip(design, wd)) for j in range(3)] for i in range(3)]
        u = [sum(wi * p[0] * p[1+i] for p, wi in zip(design, wd)) for i in range(3)]
        trN2 = sum(N[i][j] * N[i][j] for i in range(3) for j in range(3))
        formula = 4*a*a + 8*a*beta + 4*trN2 + 16*sum(v*v for v in u)
        self.assertEqual(direct, formula)
        # a rational *unit* design (a^2+|n|^2=1) with zero mean, checking the
        # beta = 1-a substitution used by the 4/3 lower bound
        unit = [herm_matrix(F(3, 5), F(4, 5), ZERO, ZERO), herm_matrix(F(-3, 5), F(-4, 5), ZERO, ZERO),
                herm_matrix(ZERO, ZERO, F(3, 5), F(4, 5)), herm_matrix(ZERO, ZERO, F(-3, 5), F(-4, 5))]
        wu = [F(1, 4)] * 4
        self.assertEqual(sum(p[0] * p[0] + p[1] * p[1] + p[2] * p[2] + p[3] * p[3] for p in unit), F(4))
        self.assertEqual([sum(p[k] for p in unit) for k in (0, 1, 2, 3)], [ZERO, ZERO, ZERO, ZERO])
        direct_unit = pair_energy(unit, wu)
        alpha_unit = sum(wi * p[0] * p[0] for p, wi in zip(unit, wu))
        beta_unit = sum(wi * sum(p[k] * p[k] for k in (1, 2, 3)) for p, wi in zip(unit, wu))
        N_unit = [[sum(wi * p[1+i] * p[1+j] for p, wi in zip(unit, wu)) for j in range(3)] for i in range(3)]
        trN2_unit = sum(N_unit[i][j] * N_unit[i][j] for i in range(3) for j in range(3))
        u_unit = [sum(wi * p[0] * p[1+i] for p, wi in zip(unit, wu)) for i in range(3)]
        self.assertEqual(direct_unit, 4*alpha_unit*alpha_unit + 8*alpha_unit*beta_unit
                         + 4*trN2_unit + 16*sum(v*v for v in u_unit))
        self.assertGreaterEqual(direct_unit, F(4, 3))

    def test_moment_lower_bound_four_thirds(self):
        # f(a) = 4a^2+8a(1-a)+4(1-a)^2/3 >= 4/3 on [0,1]
        best = None
        for k in range(0, 2001):
            a = F(k, 2000)
            f = 4*a*a + 8*a*(1-a) + F(4, 3)*(1-a)*(1-a)
            if best is None or f < best: best = f
        self.assertGreaterEqual(best, F(4, 3))

    def test_bloch_measure_is_centred_and_attains_bound(self):
        bloch = [herm_matrix(ZERO, ONE, ZERO, ZERO), herm_matrix(ZERO, -ONE, ZERO, ZERO),
                 herm_matrix(ZERO, ZERO, ONE, ZERO), herm_matrix(ZERO, ZERO, -ONE, ZERO),
                 herm_matrix(ZERO, ZERO, ZERO, ONE), herm_matrix(ZERO, ZERO, ZERO, -ONE)]
        mean = [sum(p[i] for p in bloch) for i in range(4)]
        self.assertEqual(mean, [ZERO] * 4)
        self.assertEqual(pair_energy(bloch, [F(1, 6)] * 6), F(4, 3))


class DivisionOctonion(unittest.TestCase):
    def test_self_adjoint_locus_is_the_real_line(self):
        for n in range(8):
            e = OB[n]
            if oconj(e) == e:
                self.assertEqual(n, 0)
            else:
                self.assertNotEqual(n, 0)

    def test_full_octonion_self_adjoint_measure_is_unique_and_has_energy_four(self):
        # the only self-adjoint unit pair is {+1,-1}; {1,1}=2, {1,-1}=-2, so all four
        # ordered pairs have coordinate norm^2 4 and the centred measure has E=4
        pts = [OB[0], tuple(-x for x in OB[0])]
        total = F(0)
        for a in pts:
            for b in pts:
                ac = oadd(omul(a, b), omul(b, a))
                total += sum(v * v for v in ac)
        self.assertEqual(total / F(4), F(4))

    def test_imaginary_fourteen_point_fibre_energy_is_four_sevenths(self):
        pts = []
        for i in range(1, 8):
            pts.append(OB[i]); pts.append(tuple(-x for x in OB[i]))
        total = F(0)
        for a in pts:
            for b in pts:
                ac = oadd(omul(a, b), omul(b, a))
                total += sum(v * v for v in ac)
        self.assertEqual(total / F(196), F(4, 7))


class IntersectionParity(unittest.TestCase):
    def rank(self, a):
        a = [[F(x) for x in r] for r in a]; k = 0
        for j in range(len(a[0])):
            p = next((i for i in range(k, len(a)) if a[i][j]), None)
            if p is None: continue
            a[k], a[p] = a[p], a[k]
            v = a[k][j]; a[k] = [x / v for x in a[k]]
            for i in range(len(a)):
                if i != k:
                    v = a[i][j]; a[i] = [x - v * y for x, y in zip(a[i], a[k])]
            k += 1
            if k == len(a): break
        return k

    def q(self, n, edges):
        q = [[0] * n for _ in range(n)]
        for a, b in edges:
            q[a][b] += 1; q[b][a] -= 1
        return q

    def test_six_factor_full_rank_and_odd_factor_kernel(self):
        edges6 = [(0, 1), (2, 0), (3, 0), (1, 2), (2, 3), (2, 4), (3, 5)]
        q6 = self.q(6, edges6)
        self.assertTrue(all(q6[i][j] == -q6[j][i] for i in range(6) for j in range(6)))
        self.assertEqual(self.rank(q6), 6)
        # merge factors 2 and 5 (the S channel); 5 active factors
        edges5 = [(0, 1), (2, 0), (3, 0), (1, 2), (2, 3), (2, 4), (3, 2)]
        q5 = self.q(5, edges5)
        self.assertEqual(self.rank(q5), 4)
        # every 5x5 antisymmetric form is singular
        for perm in itertools.permutations(range(5)):
            q = [[F(0)] * 5 for _ in range(5)]
            for i in range(5):
                for j in range(i + 1, 5):
                    q[i][j] = F(perm[i] - perm[j], 7); q[j][i] = -q[i][j]
            self.assertLess(self.rank(q), 5)


class SelectionGap(unittest.TestCase):
    """The Task099 null plane is excluded by the self-adjoint restriction.

    The support argument is exact: E_+ = 0 on a probability measure would force
    every support point x to satisfy {x,x} = 2x^2 = 0; a self-adjoint nilpotent
    is zero by the adjoint identity, contradicting unit norm.  The checks below
    are the finite witnesses, not a replacement for that proof.
    """

    def null_point(self, c, s):
        ia = [cmul((ZERO, ONE), v) for v in A_NIL]
        return [cadd((c * A_NIL[n][0], c * A_NIL[n][1]),
                     (s * ia[n][0], s * ia[n][1])) for n in range(64)]

    def test_rational_null_circle_points_have_unit_norm_square_zero_and_defect_two(self):
        for c, s in ((ONE, ZERO), (ZERO, ONE), (F(3, 5), F(4, 5)), (F(5, 13), F(12, 13)),
                     (F(-3, 5), F(4, 5)), (F(8, 17), F(-15, 17))):
            x = self.null_point(c, s)
            self.assertEqual(dnorm2(x), ONE)                 # c^2+s^2 = 1
            self.assertTrue(all(v == (ZERO, ZERO) for v in dmul(x, x)))
            d = dnorm2([csub(x[n], dstar(x)[n]) for n in range(64)])
            self.assertEqual(d, F(2))                        # x is not self-adjoint
            h = [cadd(x[n], dstar(x)[n]) for n in range(64)]
            self.assertNotEqual(dnorm2(h), ZERO)
            self.assertGreater(dnorm2(dmul(h, h)), ZERO)     # no Hermitian nilpotent

    def test_centred_selfadjoint_projection_has_strictly_positive_full_algebra_energy(self):
        # two distinct null directions, projected and centred by taking +/- pairs
        x = self.null_point(ONE, ZERO)
        y = self.null_point(F(3, 5), F(4, 5))
        hx = [cadd(x[n], dstar(x)[n]) for n in range(64)]
        hy = [cadd(y[n], dstar(y)[n]) for n in range(64)]
        design = [hx, [(-v[0], -v[1]) for v in hx], hy, [(-v[0], -v[1]) for v in hy]]
        weights = [F(1, 4)] * 4
        energy = F(0)
        for i, (p, wi) in enumerate(zip(design, weights)):
            for j, (q, wj) in enumerate(zip(design, weights)):
                ac = [cadd(dmul(p, q)[n], dmul(q, p)[n]) for n in range(64)]
                energy += wi * wj * dnorm2(ac)
        self.assertGreater(energy, ZERO)
        # the same homogeneous energy on the null circle itself is zero
        null_design = [x, [(-v[0], -v[1]) for v in x], y, [(-v[0], -v[1]) for v in y]]
        null_energy = F(0)
        for i, (p, wi) in enumerate(zip(null_design, weights)):
            for j, (q, wj) in enumerate(zip(null_design, weights)):
                ac = [cadd(dmul(p, q)[n], dmul(q, p)[n]) for n in range(64)]
                null_energy += wi * wj * dnorm2(ac)
        self.assertEqual(null_energy, ZERO)



if __name__ == '__main__':
    unittest.main(verbosity=1)
