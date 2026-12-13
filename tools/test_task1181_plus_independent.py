"""Session 51 (T1181-T1210) independent controls: recomputes the Java certificates by different routes (see task1181_plus_controls)."""
import os
import sys
import unittest
from fractions import Fraction as Fr

import sympy as sp

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import task1181_plus_controls as C  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
WITNESS = os.path.join(HERE, '..', 'groupimp', 'src', 'test', 'resources', 'mathematics', 'session51_cfs_lp_witness_d30.txt')


class Task1181PlusIndependentTest(unittest.TestCase):
    def test_t1190_crystallographic_restriction(self):
        self.assertEqual(C.admissible_orders(2, 30), [1, 2, 3, 4, 6])
        self.assertEqual(C.admissible_orders(3, 12), [1, 2, 3, 4, 6])           # Java T1190 r0 = [3, 12, 5, 6, ...]
        o4 = C.admissible_orders(4, 30)
        self.assertEqual(o4, [1, 2, 3, 4, 5, 6, 8, 10, 12])                       # Java: 9 orders, largest 12
        self.assertEqual(C.psi(5), 4); self.assertEqual(C.psi(10), 4); self.assertEqual(C.psi(7), 6)

    def test_t1191_slice_automorphisms(self):
        self.assertEqual(C.facet_automorphisms(5, C.simplex_boundary(3)), 120)
        self.assertEqual(C.facet_automorphisms(8, C.cross_polytope_3sphere()), 384)
        self.assertEqual(C.facet_automorphisms(7, C.cycle_join(3, 4)), 48)
        self.assertEqual(C.facet_automorphisms(10, C.cycle_join(5, 5)), 200)
        self.assertEqual(C.facet_automorphisms(8, C.cycle_join(4, 4)), 384)     # C_4 * C_4 is the 16-cell

    def test_t1185_kk_chain_rule(self):
        for D in range(5, 13):
            for k in range(1, D - 3):
                ex = C.sequential_vacuum_exponents(D, k)
                self.assertTrue(all(e == sp.Rational(-2, D - k - 2) for e in ex), (D, k, ex))

    def test_t1207_bd_coefficients(self):
        self.assertEqual(C.bd_coefficients_product_form(2), [1, -2, 1])
        self.assertEqual(C.bd_coefficients_product_form(4), [1, -9, 16, -8])
        self.assertEqual(C.bd_coefficients_product_form(6), [1, -34, 141, -189, 81])   # Java T1207 row 1
        self.assertEqual(sum(C.bd_coefficients_product_form(8)), 0)

    def test_t1198_gauss_bonnet(self):
        chi, dfc = C.euler_and_defect(12, C.ICOSAHEDRON)
        self.assertEqual((chi, dfc), (2, 12))                                       # sum (6 - deg) = 6 chi
        chi, dfc = C.euler_and_defect(*C.torus_triangulation(5, 6))
        self.assertEqual((chi, dfc), (0, 0))

    def test_t1190_hantzsche_wendt(self):
        h = Fr(1, 2)
        n, ok = C.diagonal_torsion_free([((1, -1, -1), (h, h, 0)), ((-1, 1, -1), (0, h, h))])
        self.assertEqual((n, ok), (4, True))
        n, ok = C.diagonal_torsion_free([((-1, -1), (0, 0))])
        self.assertEqual((n, ok), (2, False))

    def test_t1204_epstein_ordering(self):
        for D in (3, 5, 8):
            zs, zh, zr = C.epstein_ordering(D)
            self.assertLess(zh, zs); self.assertLess(zs, zr)

    def test_t1187_intrinsic_scale(self):
        self.assertEqual(C.n_star(3), 168)
        self.assertEqual(C.n_star(4), 1130)
        self.assertEqual(C.n_star(2), 30)

    def test_t1208_lp_witness_and_saturation(self):
        with open(WITNESS) as f:
            rows = [l.split() for l in f if not l.startswith('#') and l.strip()]
        g = [Fr(x) for x in rows[0]]
        self.assertEqual(g[0], Fr(759347354, 790356377))
        self.assertGreater(g[0], Fr(9607581, 10000000))
        nonneg, slack = C.witness_check(g)
        self.assertTrue(nonneg); self.assertGreater(slack, 0)
        # a finite grid relaxes the LP, so each grid optimum bounds the true LP optimum from above; the grid optimum is grid-sensitive (HiGHS), so only the
        # 4000-point grid used for the witness is checked here (NUMERICAL): the LP gains < 1e-6 from degree 30 to 40 and stays below 0.960767
        g30, g40 = C.lp_lower_bound(30, 4000), C.lp_lower_bound(40, 4000)
        self.assertGreater(g30, float(g[0])); self.assertLess(g40, 0.960767)
        self.assertLess(abs(g40 - g30), 1e-6)


if __name__ == '__main__':
    unittest.main()
