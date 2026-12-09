"""Independent Python controls for Session 27 (T785.2, T786, T789, T790, T820). Does not call Java."""
import unittest
from fractions import Fraction as Fr
import session27_controls as c


class Task789PlusIndependent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.r789 = c.t789()

    def test_t789_nucleus_and_candidates(self):
        r = self.r789
        self.assertEqual(r["nucleus"], [16, 16, 16, 16])
        self.assertEqual(r["centre"], 2)
        self.assertTrue(r["U_in_nucleus"])
        self.assertEqual((r["dim_Der_O"], r["dim_su3_u"]), (14, 8))
        cand = r["candidates"]
        self.assertEqual(cand[0], [False, True, True, True, 1, False])     # kappa
        self.assertEqual(cand[1], [True, False, True, False, 0, True])     # native *
        self.assertEqual(cand[2], [True, False, True, False, 0, True])     # *_-
        self.assertEqual(cand[3], [False, False, True, True, 1, True])     # Y1
        self.assertEqual(cand[4], [False, False, True, True, -1, True])    # Y3

    def test_t789_chirality_projector_lemma(self):
        self.assertEqual(self.r789["lemma"], {"odd": 128, "first_order_odd": 0, "JPJ_is_Pminus": True})

    def test_t789_lambda_factor(self):
        r = c.t789_lambda()
        self.assertEqual(r["exact"]["G(s,s)"], "1")
        self.assertEqual(r["exact"]["omega_R^2"], "-1")
        self.assertTrue(r["exact"]["rs^2=G(s,s)"])
        self.assertTrue(r["exact"]["rs_anticommutes_omega"])
        n = r["numerical"]
        for k in ("Gamma^2=1", "J^2=+1", "JGamma=-GammaJ", "weak_in_Gamma_plus", "DF_odd", "JD=DJ"):
            self.assertTrue(n[k], k)
        self.assertLess(n["order_zero_max"], 1e-12)
        self.assertGreater(n["DF_norm"], 0.1)
        self.assertLess(n["first_order_max"], 1e-10)
        self.assertGreater(n["first_order_max_nonlinear_D"], 1e-3)

    def test_t790(self):
        self.assertEqual(c.t790(), {"C": 64, "C_alpha": 32, "k": [4, 4]})

    def test_t785_exact_indices(self):
        m = Fr(3, 2)
        self.assertEqual(c.euler_overlap_index(0, 3, 7, m, 1)["index"], 2)       # smooth links: chi(S^2)
        r = c.euler_overlap_index(0, 3, 0, m, 1)
        self.assertEqual((r["index"], r["W_commutes_with_D"]), (0, False))       # rough links, non-commuting W: index != chi
        self.assertEqual(c.euler_overlap_index(0, 3, 0, m, 0)["index"], 2)       # D-commuting W: chi
        self.assertEqual(c.euler_overlap_index(1, 1, 8, m, 1)["index"], 0)       # smooth torus: chi(T^2)=0
        self.assertEqual(c.euler_overlap_index(1, 1, 0, m, 1)["index"], -1)      # rough torus

    def test_t820(self):
        self.assertEqual(c.t820(41, 4), {"order": 24, "invariant_vectors": 1, "lambda_invariants": [1, 1, 0, 0, 0], "G(w,w)": Fr(-22)})
        self.assertEqual(c.t820(41, 0)["order"], 6)
        self.assertEqual(c.t820(41, 0)["invariant_vectors"], 2)
        self.assertEqual(c.t820(32, 0)["order"], 4)

    def test_t786_numerical_sharpness(self):
        vals = c.t786_checkerboard((0.001, 0.01, 0.1))
        ratios = [v for _, v in vals]
        self.assertTrue(all(x < 1 for x in ratios))
        self.assertGreater(ratios[0], 0.999)
        self.assertTrue(ratios[0] > ratios[1] > ratios[2])


if __name__ == "__main__":
    unittest.main()
