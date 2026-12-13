"""Session 47 (T1061-T1090) independent controls as unit tests (see tools/task1061_plus_controls.py). No Java output is read."""
import os, sys, unittest
sys.path.insert(0, os.path.dirname(__file__))
import task1061_plus_controls as C
import sympy as sp
from fractions import Fraction as Fr

RES = os.path.join(os.path.dirname(__file__), "..", "groupimp", "src", "test", "resources", "mathematics")


class T1061OctonionBlocks(unittest.TestCase):
    def test_block_ranks_from_g2_stabiliser(self):
        r = C.octonion_blocks()
        self.assertEqual((r["g2"], r["su3"], r["fixed"], r["per_copy"]), (14, 8, 2, (6, 2)))
        self.assertEqual(r["ranks"], (12, 4, 6, 6, 2, 2))


class T1061ChargePlane(unittest.TestCase):
    def test_plane_anomaly_free_and_majorana_rays(self):
        r = C.charge_plane()
        self.assertEqual(r["linear"], [0, 0, 0]); self.assertEqual(r["cubic"], 0)
        self.assertEqual(r["rays"], {"d1=0": [1, -3, 4, -2, 0, -6], "d2=0": [1, -3, -2, 4, -6, 0], "d1+d2=0": [0, 0, 1, -1, 1, -1]})


class T1089Spectral(unittest.TestCase):
    def test_sm_ray(self):
        r = C.spectral_couplings((1, -3, 4, -2, 0, -6))
        self.assertEqual((r["triplets"], r["k3"], r["k2"], r["k1"], r["sin2"], r["gut"], r["higgs_neutral"]), (4, 2, 2, Fr(10, 3), Fr(3, 8), 1, True))

    def test_t3r_ray_fails_higgs_neutrality(self):
        r = C.spectral_couplings((0, 0, 1, -1, 1, -1))
        self.assertFalse(r["higgs_neutral"]); self.assertEqual(r["sin2"], Fr(9, 10))


class T1086Inv3(unittest.TestCase):
    def test_inv3_dimension(self):
        self.assertEqual(C.inv3_dimension(3), 17)


class T1067AlphaConic(unittest.TestCase):
    def test_conic_and_threshold(self):
        r = C.alpha_conic()
        self.assertEqual(r["lam2_on_conic"], 0); self.assertEqual(r["threshold"], sp.Rational(7, 12)); self.assertEqual(r["a34"], 864); self.assertEqual(r["uv34"], (13, 16))


class T1082Cfs(unittest.TestCase):
    def test_scaling(self):
        r = C.cfs_scaling()
        self.assertEqual((r["gamma"], r["scale"], r["identity"], r["lip"]), (Fr(1, 2), Fr(1024, 81), True, True))

    def test_bracket(self):
        S, n = C.cfs_upper(os.path.join(RES, "session47_cfs_upper_witness.txt"))
        lo = C.cfs_lower(os.path.join(RES, "session47_cfs_lp_witness.txt"))
        self.assertEqual(n, 60); self.assertTrue(lo["nonneg"] and lo["below"]); self.assertEqual(lo["g0"], sp.Rational(9607581, 10000000))
        self.assertLess(S, Fr(10355, 10000)); self.assertGreater(S, Fr(10354, 10000))
        self.assertLess(S, Fr(10377, 10000))                      # improves the Session 46 upper witness (1.03767)

    def test_support_and_instability(self):
        self.assertEqual(C.support_bound(Fr(129431, 125000)), 13)
        self.assertEqual(C.uniform_coefficient(sp.Rational(1, 2), 5), sp.Rational(-693, 32768))

    def test_lp_saturation_numerical(self):
        """NUMERICAL control (labelled): the LP bound saturates near 0.96077 for degrees 14..40."""
        r = C.lp_saturation((14, 40))
        self.assertAlmostEqual(r[14], 0.96076, places=4); self.assertAlmostEqual(r[40], 0.96077, places=4)


class T1079CurvedBD(unittest.TestCase):
    def test_flat_census(self):
        self.assertEqual(set(C.flat_census(7).values()), {1})

    def test_first_order(self):
        self.assertEqual(C.curved_first_order(7, [(1, 1, 1)]), sp.Rational(79, 1120))
        self.assertEqual(C.curved_first_order(5, [(1, 0, 1), (0, 2, 3)]), 0)       # separable perturbation: null reparametrisation


class T1039EilenbergExact(unittest.TestCase):
    def test_exact_integer_rank(self):
        self.assertEqual(C.eilenberg_all(), {"H": 6, "O": 5, "T": 0})


if __name__ == "__main__":
    unittest.main()
