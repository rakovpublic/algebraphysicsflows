"""Session 46 (T1031-T1060) independent controls as unit tests (see tools/task1031_plus_controls.py)."""
import os, sys, unittest
sys.path.insert(0, os.path.dirname(__file__))
import task1031_plus_controls as C
from fractions import Fraction as Fr


class T1033CdtCensus(unittest.TestCase):
    def test_slab_faces_types_heights(self):
        r = C.cdt_census()
        self.assertEqual((r["tops"], r["faces"], r["same"], r["mirror"], r["change"]), (20, 45, 20, 9, 16))
        self.assertEqual(r["irrational_h"], 0)                     # alpha = 3/4: every face height ratio is a rational square
        self.assertEqual(r["det_gE"], {1: "9/16", 2: "1", 3: "1", 4: "9/16"})
        self.assertEqual(set(r["det_class"].values()), {1})       # D1, D2 squares: carriers rational

    def test_alpha_half_not_square(self):
        r = C.cdt_census(C.sp.Rational(1, 2))
        self.assertNotEqual(set(r["det_class"].values()), {1})


class T1043FourCopyCharges(unittest.TestCase):
    def test_majorana_rays(self):
        r = C.four_copy_charges()
        self.assertEqual(r["rays"], [["1", "-3", "-2", "4", "0", "-6"], ["1", "-3", "4", "-2", "0", "-6"]])
        self.assertEqual(r["majorana_cubic"].replace(" ", ""), "18*a*(2*a+c1)*(4*a-c1)")


class T1047CfsBracket(unittest.TestCase):
    @classmethod
    def setUpClass(cls): cls.r = C.cfs_bracket()

    def test_upper_and_lower(self):
        self.assertTrue(1.0376 < self.r["S_float"] < 1.0378)
        self.assertTrue(self.r["S_float"] < 256 / 243)            # below every fully separated configuration (icosahedron)
        self.assertEqual(self.r["g0"], "36230548571/37714290000")
        self.assertTrue(self.r["lower_ok"] and self.r["g_nonneg"])

    def test_legendre_and_octahedron(self):
        self.assertEqual(self.r["legendre"], ["352/243", "296/81", "1022/243", "28/9", "5/4", "-77/288", "-923/1152", "-179/384"])
        self.assertEqual((self.r["S_oct"], self.r["phi_oct"]), ("512/243", "2560/2187"))
        self.assertLess(self.r["pauli_model_max_error"], 1e-9)   # closed-form L agrees with an independent 2x2 Pauli model


class T1049TwoTier(unittest.TestCase):
    def test_coupling(self):
        r = C.two_tier_coupling()
        self.assertAlmostEqual(r["correlated"], 32 / 3, places=9)
        self.assertAlmostEqual(r["shuffled"], 100 / 9, places=9)
        s = C.two_tier_coupling(1.0, 1 / 3)
        self.assertAlmostEqual(s["correlated"], 1024 / 243, places=9)
        self.assertAlmostEqual(s["shuffled"], 1024 / 243, places=9)


class T1039Eilenberg(unittest.TestCase):
    def test_identity_dimensions(self):
        self.assertEqual(C.eilenberg(), {"H": 6, "O": 5, "T": 0})


class T1053CausalSets(unittest.TestCase):
    def test_census(self):
        self.assertEqual(C.census(5), [(1, 1, 1), (2, 2, 2), (3, 5, 3), (4, 16, 8), (5, 63, 15)])

    def test_pfaffian_parity(self):
        self.assertEqual(C.pfaffian_label([2, 0, 4, 1, 5, 3]), (1, -1))


if __name__ == "__main__":
    unittest.main()
