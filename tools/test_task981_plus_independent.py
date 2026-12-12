"""Session 44 (T981+) independent controls; see task981_plus_controls for the methods (no Java output is read)."""
import unittest
from fractions import Fraction as Fr

import numpy as np

import task981_plus_controls as c


class T981ModuleCategory(unittest.TestCase):
    def test_character_commutants_and_envelope(self):
        r = c.t981()
        self.assertEqual(r['|G_L|'], 1024)
        self.assertEqual(r['comm_L'], Fr(8))      # Comm(L_T) = M2(Q(i)) (8 real dims)
        self.assertEqual(r['comm_LR'], Fr(2))     # bimodule endomorphisms Q(i)
        self.assertEqual(r['env_L'], 512)         # Env_L = M16(Q(i))


class T982AssociatorIdeals(unittest.TestCase):
    def test_ideals(self):
        self.assertEqual(c.t982((4,)), (4, 0, 0, 4, 0, 0, 4))
        self.assertEqual(c.t982((8,)), (8, 7, 8, 0, 0, 0, 8))
        self.assertEqual(c.t982((2, 8)), (16, 14, 16, 0, 0, 0, 16))

    def test_quaternion_octonion(self):
        self.assertEqual(c.t982((4, 8)), (32, 28, 32, 0, 28, 32, 0))


class T986TwoTierColour(unittest.TestCase):
    def test_g2_alpha(self):
        self.assertEqual(c.t986(3), (14, 6, 8, 4))
        self.assertEqual(c.t986(5), (14, 6, 8, 3))


class T1002Anomaly(unittest.TestCase):
    def test_inv3(self):
        self.assertEqual(c.gauge_inv3(6), 69)
        self.assertEqual(c.gauge_inv3(1), 1 + 2 + 1)

    def test_colour_cubic_and_witten(self):
        mx, doublets = c.colour_cubic_and_witten()
        self.assertLess(mx, 1e-8)
        self.assertEqual(doublets, 8)


class T1007T1008Generations(unittest.TestCase):
    def test_mckean_singer_balanced(self):
        for lhs, rhs in c.mckean_singer(3):
            self.assertAlmostEqual(lhs, rhs, places=6)

    def test_mckean_singer_unbalanced(self):
        res = c.mckean_singer(3, seed=4, grading=(1, 1, 1, -1, 1, 1, 1, 1))
        self.assertAlmostEqual(res[0][1], 18.0)
        for lhs, rhs in res:
            self.assertAlmostEqual(lhs, rhs, places=6)
        for lhs, rhs in res[1:]:
            self.assertAlmostEqual(rhs, 0.0)

    def test_s3_sets(self):
        self.assertEqual(c.s3_transitive_faithful_sizes(), (6, [3, 6]))


class T1009CdtComplexes(unittest.TestCase):
    def test_betti(self):
        self.assertEqual(c.betti(c.sphere(2)), ([1, 0, 1], [4, 6, 4]))
        self.assertEqual(c.betti(c.staircase(c.sphere(2), 2, 4, 2, False)), ([1, 0, 1, 0], [8, 22, 28, 12]))
        self.assertEqual(c.betti(c.staircase(c.sphere(2), 2, 4, 3, True)), ([1, 1, 1, 1], [12, 48, 72, 36]))
        self.assertEqual(c.betti(c.staircase(c.sphere(3), 3, 5, 2, False)), ([1, 0, 0, 1, 0], [10, 35, 60, 55, 20]))
        self.assertEqual(c.betti(c.staircase(c.polygon(3), 1, 3, 3, True))[0], [1, 2, 1])


class T1013Fibres(unittest.TestCase):
    def test_fibres(self):
        f, a = c.ordered_realizers((2, 0, 4, 1, 3))
        self.assertEqual((len(f), len(a)), (2, 1))
        f, a = c.ordered_realizers((1, 0, 3, 2))
        self.assertEqual((len(f), len(a)), (4, 4))
        f, a = c.ordered_realizers((1, 3, 0, 5, 2, 4))
        self.assertEqual((len(f), len(a)), (2, 1))


class T1014BdMean(unittest.TestCase):
    def test_formula(self):
        for N in range(1, 61):
            self.assertEqual(c.bd_mean_formula(N), 1)

    def test_enumeration(self):
        for N in range(1, 8):
            self.assertEqual(c.bd_enumerate(N), 1)


class T1021Riordan(unittest.TestCase):
    def test_powers(self):
        B = c.strip_matrix(0.25, 60)
        P = B.copy()
        for k in range(2, 5):
            P = P @ B
            self.assertLess(np.abs(P[:5, :5] - c.riordan_power(0.25, k, 5)).max(), 1e-14)


class T999RealDirac(unittest.TestCase):
    def test_moduli(self):
        self.assertEqual(c.dirac_moduli('R', 1), 0)
        self.assertEqual(c.dirac_moduli('R', 2), 6)
        self.assertEqual(c.dirac_moduli('C', 2), 6)
        self.assertEqual(c.dirac_moduli('H', 1), 6)


if __name__ == '__main__':
    unittest.main()
