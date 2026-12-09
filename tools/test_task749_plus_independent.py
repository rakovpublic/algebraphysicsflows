"""Session25 independent exact controls for T749-T757 (Fractions; no Java code shared)."""
import os, sys, unittest
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from fractions import Fraction as F
import session25_controls as c
from session24_core import unit


class Task749CompactRealForm(unittest.TestCase):
    def test_lorentzian_foliation_cartan_form(self):
        for kind, v in ((41, 4), (32, 0)):
            r = c.t749(kind, v, F(-1))
            self.assertGreater(r['q'], 0)
            self.assertEqual(r['B'], (8, 8))
            self.assertEqual(r['P'], (16, 0))
            self.assertEqual((r['compact0'], r['compactL'], r['derivedL']), (4, 8, 6))
            self.assertTrue(r['jsq'])
            self.assertEqual((r['jcomm'], r['jderived']), (6, 6))
            self.assertFalse(r['cartan_eq_wick'])
            self.assertEqual(r['Gcart'], (4, 0))

    def test_euclidean_gram_gives_sp1_sp1_directly(self):
        r = c.t749(41, 4, F(1))
        self.assertLess(r['q'], 0)
        self.assertEqual(r['B'], (16, 0))
        self.assertEqual(r['compact0'], 6)


class Task750FirstOrderSubalgebra(unittest.TestCase):
    def test_segre_singlet_is_maximal(self):
        self.assertEqual(c.t750(c.channel_outer([(8, 1)])), (32, 30, 24, 24))
        self.assertEqual(c.t750(c.channel_outer([(0, 1)])), (32, 30, 24, 24))

    def test_competitors_are_strictly_smaller(self):
        self.assertEqual(c.t750(c.channel_outer([(9, 1)])), (28, 22, 20, 16))
        self.assertEqual(c.t750(c.channel_outer([(8, 1), (13, 1)])), (22, 18, 17, 13))
        rank_two = [[F(0)] * 16 for _ in range(16)]; rank_two[8][12] = rank_two[12][8] = F(1)
        self.assertEqual(c.t750(rank_two), (28, 28, 23, 23))


class Task755OrderZero(unittest.TestCase):
    def test_unique_up_to_mirror(self):
        for cf in (True, False):
            admissible, surv = c.t755(cf)
            self.assertEqual(admissible, 2)
            self.assertEqual(sorted(surv), [(1, 1, 2, 2), (2, 2, 1, 1)])


class Task756Hypercharge(unittest.TestCase):
    def test_wu_anomaly_ray_unimodularity_vacuous(self):
        r = c.t756(0)
        self.assertEqual((r['rank'], r['dA'], r['dU'], r['dB']), (3, 1, 3, 1))
        self.assertEqual(r['ray'], [1, -3, 4, -2, 0, -6]); self.assertEqual(r['cubic'], 0)

    def test_wq_anomaly_equals_unimodularity(self):
        r = c.t756(1)
        self.assertEqual((r['rank'], r['dA'], r['dU'], r['dB']), (2, 1, 1, 1))
        self.assertEqual(r['ray'], [1, -3, 4, -2, 0, -6]); self.assertEqual(r['cubic'], 0)


class Task751UnitSelector(unittest.TestCase):
    def test_no_fixed_unit_and_alpha_classes(self):
        r7 = c.t751(unit(8, 7)); r1 = c.t751(unit(8, 1))
        for r in (r7, r1):
            self.assertEqual((r['g2'], r['g2fixed'], r['su3'], r['so4'], r['so4fixed'], r['g2tangent']), (14, 0, 8, 6, 0, 6))
        self.assertEqual((r7['so4tangent'], r7['cap']), (3, 3))
        self.assertEqual((r1['so4tangent'], r1['cap']), (2, 4))


class Task752LayeredComplex(unittest.TestCase):
    def test_sphere_circle(self):
        f, chi, b = c.t752(3)
        self.assertEqual(f[0], 15); self.assertEqual(f[4], 60); self.assertEqual(chi, 0); self.assertEqual(b, [1, 1, 0, 1, 1])


if __name__ == "__main__":
    unittest.main()
