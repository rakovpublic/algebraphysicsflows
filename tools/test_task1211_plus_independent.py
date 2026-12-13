"""Session 52 (T1211-T1240) independent controls: recomputes the Java certificates by different routes (see task1211_plus_controls)."""
import os
import sys
import unittest
from fractions import Fraction as Fr

import sympy as sp

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import task1211_plus_controls as C  # noqa: E402


class Task1211PlusIndependentTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.F = C.load_fixture()

    def test_t1214_native_left_ideals(self):
        e = C.WITT
        self.assertEqual(C.left_ideal_dim([C.basis(0, o) for o in range(8)], e), 8)          # O e
        self.assertEqual(C.left_ideal_dim(C.octonion_units_C(), e), 8)                        # (C x O) e
        self.assertEqual(C.left_ideal_dim(C.full_units(), e), 32)                             # principal left ideal of the even block
        self.assertEqual(C.octonion_derivations_fixing(4), 8)                                 # su(3) = Der(O) fixing l, re-derived
        self.assertEqual(C.octonion_derivations_fixing(0), 14)                                # control: all of g2 fixes 1

    def test_t1213_bridge_square_classes(self):
        Jp = C.sub(self.F['p1_J'], 16)
        jp2 = C.scalar_square(Jp)
        jd2 = C.scalar_square(self.F['dx_Jd'])
        self.assertEqual((jp2, jd2), (-12, -1))
        self.assertEqual((C.squarefree_class(-jp2), C.squarefree_class(-jd2)), (3, 1))        # no rational similitude of the complex units
        a = Fr(3, 4)
        self.assertEqual(C.gamma_closed_form(2, a), -12)                                       # the glued sigma carrier is causal type 2
        self.assertEqual([C.squarefree_class(-C.gamma_closed_form(k, a)) for k in range(1, 5)], [2, 3, 3, 2])
        for num in range(1, 200):                                                              # whenever the Euclidean determinant is a square the class is 2 or 3, never 1
            a = Fr(num, 7)
            if C.squarefree_class(8 * a + 3) == 1:
                self.assertEqual(C.squarefree_class(-C.gamma_closed_form(1, a)), 2)
                self.assertEqual(C.squarefree_class(-C.gamma_closed_form(4, a)), 2)
            if C.squarefree_class(12 * a + 7) == 1:
                self.assertEqual(C.squarefree_class(-C.gamma_closed_form(2, a)), 3)
                self.assertEqual(C.squarefree_class(-C.gamma_closed_form(3, a)), 3)

    def test_t1215_t1216_commutants_from_fixture(self):
        T = [self.F['dx_T%d' % i] for i in range(8)]
        col = [C.sub(self.F['p1_col%d' % i], 16) for i in range(8)]
        self.assertEqual(C.commutant_dim(T, 16), 24)
        self.assertEqual(C.commutant_dim(col, 16), 24)
        self.assertEqual(C.commutant_dim(T + [self.F['dx_Jd']], 16), 16)
        self.assertEqual(C.commutant_dim(col + [C.sub(self.F['p1_J'], 16)], 16), 16)
        W = [C.sub(self.F['p1_weak%d' % i], 16) for i in range(3)]
        self.assertEqual(C.commutant_dim(col + [C.sub(self.F['p1_J'], 16)] + W, 16), 4)
        rows = [r for t in T for r in t]
        self.assertEqual(16 - C.rank(rows), 4)                                                # 4 colour singlets on the Dixon ideal
        rows = [r for t in col for r in t]
        self.assertEqual(16 - C.rank(rows), 4)                                                # 4 on the CDT + sector

    def test_t1218_t1223_charge_plane(self):
        p, q = sp.symbols('p q')
        y = [p * t + q * b for t, b in zip(C.T3R, C.BL)]
        cub = sum(C.CH[k] * C.CD[k] * y[k] ** 3 for k in range(6))
        self.assertEqual(sp.expand(cub), 0)                                                    # the cubic vanishes identically on P
        for pp in range(-4, 5):
            for qq in range(-4, 5):
                if pp or qq:
                    self.assertEqual(C.anomalies(C.ray(pp, qq)), (0, 0, 0, 0))
        self.assertEqual(C.kernel_order(C.ray(3, 1)), ([1, -3, 4, -2, 0, -6], 6))
        self.assertEqual(C.kernel_order(C.ray(-3, 1))[1], 6)
        self.assertEqual(C.kernel_order(C.ray(1, 0))[1], 1)
        self.assertEqual(C.kernel_order(C.ray(0, 1))[1], 3)
        self.assertEqual(C.kernel_order(C.ray(1, 1))[1], 2)
        self.assertEqual(C.kernel_order(C.ray(2, -5))[1], 1)

    def test_t1225_t1230_higgs_gauge(self):
        for pp, qq in [(3, 1), (1, 0), (1, 1), (2, -5)]:
            y = C.ray(pp, qq)
            deltas = {abs(y[2] - y[0]), abs(y[3] - y[0]), abs(y[4] - y[1]), abs(y[5] - y[1])}
            self.assertEqual(deltas, {abs(Fr(pp))})                                             # one Higgs charge |p| for every ray
            s2, _ = C.weak_angle(pp, qq)
            self.assertEqual(s2, Fr(1) / (2 + 6 * Fr(qq, pp) ** 2))
        self.assertEqual(C.weak_angle(3, 1)[0], Fr(3, 8))
        self.assertEqual(C.weak_angle(1, 1)[0], Fr(1, 8))
        self.assertEqual(C.beta_coefficients(3, 1), (Fr(-29, 3), Fr(-35, 6), Fr(43, 18)))
        self.assertEqual(C.beta_coefficients(1, 0)[2], Fr(3, 2))

    def test_t1220_kk_cross_term_symbolic(self):
        x1, x2, k, eps = sp.symbols('x1 x2 k eps')
        m = sp.Function('m')(x1, x2)
        A1 = sp.Function('A1')(x1, x2)
        A2 = sp.Function('A2')(x1, x2)
        s1 = sp.Matrix([[0, 1], [1, 0]]); s3 = sp.Matrix([[1, 0], [0, -1]]); is2 = sp.Matrix([[0, 1], [-1, 0]]); I2 = sp.eye(2)
        kp = sp.kronecker_product
        g1, g2, g3, Jc = kp(s1, I2), kp(is2, is2), kp(s3, I2), kp(I2, is2)
        psi = sp.Matrix([sp.Function('f%d' % i)(x1, x2) for i in range(4)])
        DM = lambda v: g1 * (v.diff(x1) - k * A1 * Jc * v) + g2 * (v.diff(x2) - k * A2 * Jc * v)
        DF = lambda v: eps * k * m * g3 * Jc * v
        D = lambda v: DM(v) + DF(v)
        cross = sp.simplify(D(D(psi)) - DM(DM(psi)) - DF(DF(psi)))
        expect = eps * k * Jc * (g1 * g3 * m.diff(x1) + g2 * g3 * m.diff(x2)) * psi
        self.assertEqual(sp.simplify(cross - expect), sp.zeros(4, 1))
        self.assertEqual(g3, g1 * g2 * Jc)                                                       # fibre generator = base chirality x Jc

    def test_t1221_t1238_index_tower(self):
        for N, s in [([2], [1]), ([3], [-1]), ([2, 2], [1, -1]), ([1, 2], [-1, -1]), ([1, 2, 1], [1, 1, -1]), ([2, 1, 1], [-1, -1, -1])]:
            prod = 1
            for t in s:
                prod *= t
            self.assertEqual(C.tower_index(N, s), prod)
            self.assertEqual(C.tower_index([n + 1 for n in N], s), prod)                       # refinement invariant

    def test_t1227_flag_holonomy(self):
        self.assertEqual(C.holonomy_census(3, 1), (216, 48, 48, 0, 40))
        self.assertEqual(C.holonomy_census(2, 2), (20, 12, 12, 0, 8))
        P = sp.Matrix([[0, 0, 1], [1, 0, 0], [0, 1, 0]])
        x = sp.symbols('x')
        self.assertEqual(sp.factor_list(P.charpoly(x).as_expr())[1], [(x - 1, 1), (x ** 2 + x + 1, 1)])

    def test_t1234_bianchi_and_frozen_fibre(self):
        t = sp.symbols('t')
        for N in (2, 3, 4):
            a = sp.Function('a')(t); b = sp.Function('b')(t)
            Hs = [a.diff(t) / a] * N + [b.diff(t) / b]
            def Gii(i):
                o = [Hs[j] for j in range(N + 1) if j != i]
                return -(sum(h.diff(t) + h ** 2 for h in o) + sum(o[j] * o[k] for j in range(len(o)) for k in range(j + 1, len(o))))
            G00 = -sum(Hs[j] * Hs[k] for j in range(N + 1) for k in range(j + 1, N + 1))
            self.assertEqual(sp.simplify(G00.diff(t) + sum(Hs[i] * (G00 - Gii(i)) for i in range(N + 1))), 0)
        n, H, dH, kap = sp.symbols('n H dH kappa', positive=True)
        rho = n * (n - 1) / 2 * H ** 2 / kap
        px = -((n - 1) * (dH + H ** 2) + (n - 1) * (n - 2) / 2 * H ** 2) / kap
        py = -(n * (dH + H ** 2) + n * (n - 1) / 2 * H ** 2) / kap
        self.assertEqual(sp.simplify(py - (n * px - rho) / (n - 1)), 0)

    def test_t1212_t1236_t1237_graph_entropy_casimir(self):
        self.assertEqual(C.min_vertex_cut_bruteforce(), {2, 8, 16, 19})
        G, A, L = Fr(2), Fr(7), Fr(3)
        S = [A / L ** j / (4 * G / L ** j) for j in range(4)]
        self.assertEqual(len(set(S)), 1)                                                          # area-law entropy is KK invariant
        D = 5
        NB = D * (D - 3) // 2 + (D - 2) * 12 + 4
        NF = 16 * 2 ** (D // 2)
        self.assertEqual((NB, NF), (45, 64))
        t = sp.symbols('t')
        poly = sp.expand((1 + t) * (1 + t ** 3) ** 2 * (1 + t ** 5))
        self.assertEqual([poly.coeff(t, k) for k in range(7)], [1, 1, 0, 2, 2, 1, 2])


if __name__ == '__main__':
    unittest.main()
