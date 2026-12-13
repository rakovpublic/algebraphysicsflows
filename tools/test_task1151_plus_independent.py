"""Session 50 (T1151-T1180) independent controls: recomputes the Java certificates from first principles (see task1151_plus_controls)."""
import os
import sys
import unittest
from fractions import Fraction as Fr

import mpmath as mpm
import sympy as sp

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import task1151_plus_controls as C  # noqa: E402

# Java certificate values (Task1151PlusSession50Test) that the controls must reproduce or bound.
JAVA_GMAX_UPPER = -10.0755      # T1180 row 0 col 1 (certified upper bound of max g on [16, 30]) ~ -5037754264697469/5e14
JAVA_HSUP_UPPER = 131.690467067555823
JAVA_ESTAR = 7.707242295796561


class Task1151PlusIndependentTest(unittest.TestCase):
    def test_t1154_bianchi_identity(self):
        for n in (2, 3):
            div, _ = C.einstein_divergence_bianchi_I(n)
            self.assertEqual(div, 0)

    def test_t1153_rvm_density_exponent(self):
        self.assertEqual(C.rvm_density_exponent(4, 0, 0), 3)
        self.assertEqual(C.rvm_density_exponent(5, 0, sp.Rational(1, 100)), sp.Rational(99, 25))      # Java T1153 r0[3]
        for D in range(3, 10):
            self.assertEqual(C.rvm_density_exponent(D, sp.Rational(1, 3), sp.Rational(1, 50)), sp.Rational((D - 1) * 4 * 49, 3 * 50))

    def test_t1162_kk_reduction_identity(self):
        for case in (0, 1):
            diff, fnz = C.kk_identity_check(2, case)
            self.assertEqual(diff, 0); self.assertTrue(fnz)        # F != 0: the phi^2 F^2 / 4 term is exercised

    def test_t1156_fixed_points(self):
        self.assertEqual(C.rvm_fixed_points(4, 0, 0, Fr(3, 16), 1), [sp.Rational(1, 4), sp.Rational(3, 4)])

    def test_t1170_clifford_explicit(self):
        for D in range(2, 11):
            ok, N, sq, prop = C.clifford_checks(D)
            self.assertTrue(ok and sq and prop); self.assertEqual(N, 2 ** (D // 2))

    def test_t1172_eta_and_spectral_flow(self):
        self.assertAlmostEqual(float(C.circle_eta(mpm.mpf(-3) / 2)), 0.0, places=12)
        self.assertAlmostEqual(float(C.circle_eta(mpm.mpf(7) / 3)), 1 / 3, places=12)
        self.assertEqual(C.spectral_flow(Fr(-3, 2), Fr(7, 3)), 4)
        for a in (Fr(1, 5), Fr(2, 7), Fr(9, 10)):
            self.assertAlmostEqual(float(C.circle_eta(mpm.mpf(a.numerator) / a.denominator)), float(1 - 2 * a), places=12)

    def test_t1179_bd_constants_and_t1178_centraliser(self):
        self.assertEqual(C.bd_next_order_constants(Fr(1), Fr(1, 2)), (Fr(-2), Fr(2)))
        self.assertEqual(C.bd_next_order_constants(Fr(13, 24), Fr(1)), (Fr(-4), Fr(59, 6)))
        self.assertEqual([int(C.centraliser_dim(k)) for k in (1, 2, 3)], [20, 16, 20])

    def test_t1161_cascade(self):
        cyc = [(0, 1), (1, 2), (2, 3), (3, 0)]
        self.assertEqual(len(C.cascade_terminals(0, 4, cyc, [2, 2, 1, 1], [2, 2, 1, 1])[0]), 1)     # confluent
        self.assertEqual(len(C.cascade_terminals(1, 4, cyc, [2, 2, 1, 1], [2, 2, 1, 1])[0]), 2)     # quench: two terminal states

    def test_t1180_tail_bounds(self):
        gm = max(C.g_limit(16 + j / 20) for j in range(281))
        hm = max(abs(C.h_limit(16 + j / 20)) for j in range(281))
        self.assertLess(gm, JAVA_GMAX_UPPER); self.assertLess(hm, JAVA_HSUP_UPPER)
        self.assertLess(JAVA_GMAX_UPPER + JAVA_HSUP_UPPER / 300 + JAVA_ESTAR, 0)
        for l in (300, 450):
            for t in (16, 23, 30):
                G = C.G_exact(l, t); lim = C.g_limit(t) + C.h_limit(t) / l
                self.assertLess(G, 0); self.assertLess(abs(G - lim), JAVA_ESTAR)
                self.assertLess(abs(G - lim), 1.0)                                   # in fact O(1/l^2)


if __name__ == "__main__":
    unittest.main()
