"""Session 48 (T1091-T1120) independent controls as unit tests (see tools/task1091_plus_controls.py). No Java output is read."""
import os, sys, unittest
sys.path.insert(0, os.path.dirname(__file__))
import task1091_plus_controls as C
import task1061_plus_controls as C47
import sympy as sp
from fractions import Fraction as Fr


class T1091ChargePlane(unittest.TestCase):
    def test_derived_generators_span_anomaly_free_plane(self):
        r = C.charge_plane_basis()
        self.assertTrue(r["linear"]); self.assertEqual(r["cubic"], 0); self.assertTrue(r["same_plane"])
        self.assertEqual(r["gens"][0], (1, -3, 0, 2, -4, -2))


class T1092VacuumKappa(unittest.TestCase):
    def test_all_three_majorana_rays_admit_vacuum_charge(self):
        self.assertIn(Fr(1, 3), C.vacuum_kappa((1, -3, 4, -2, 0, -6)))
        self.assertIn(Fr(-1, 3), C.vacuum_kappa((1, -3, -2, 4, -6, 0)))
        self.assertIn(Fr(1), C.vacuum_kappa(C.T3R))          # T3R is not excluded (Session 47 exclusion was an artefact)


class T1103Spectral(unittest.TestCase):
    def test_sm_like_ray(self):
        r = C.spectral_on_ray((1, -3, 4, -2, 0, -6), Fr(1, 3))
        self.assertEqual((r["k3"], r["k2"], r["k1"], r["sin2"]), (2, 2, Fr(10, 3), Fr(3, 8)))

    def test_t3r_native_normalisation(self):
        r = C.spectral_on_ray(C.T3R, 1)
        self.assertEqual((r["k1"], r["sin2"]), (2, Fr(1, 2)))
        self.assertEqual(C.spectral_on_ray(C.T3R, Fr(1, 3))["sin2"], Fr(9, 10))   # the Session 47 value needs the SM normalisation y / 6


class T1102Cohomology(unittest.TestCase):
    def test_betti_numbers(self):
        r = C.ce_cohomology()
        self.assertEqual(r["su3"], [1, 0, 0, 1]); self.assertEqual(r["su2_u1sq"], [1, 2, 1, 1, 2])
        self.assertEqual(r["total"], [1, 2, 1, 2, 4])


class T1110ClosedForm(unittest.TestCase):
    def test_against_session47_implementation(self):
        for N in (3, 4, 5, 6):
            self.assertEqual(sp.Rational(C.bd_closed_form(N)), C47.curved_first_order(N, [(1, 1, 1)]))

    def test_deviation_values_and_limit(self):
        self.assertEqual(C.bd_closed_form(10) - Fr(1, 2), Fr(-55991, 152460))
        self.assertEqual(C.bd_closed_form(20) - Fr(1, 2), Fr(-13684885, 54318264))
        self.assertEqual(C.bd_closed_form(40), Fr(138347795744993467, 408248535423783600))
        import math
        N = 10 ** 7; H = math.log(N) + 0.5772156649 + 1 / (2 * N)        # NUMERICAL tail check of the limit 1/2
        self.assertLess(abs((N * N + 6 * N + 1) / (2 * (N + 1) ** 2) - 2 * H / (N + 1) - 0.5), 1e-4)


class T1112Incidence(unittest.TestCase):
    def test_dimensions(self):
        self.assertEqual(C.incidence_dimension(list(range(8))), 36); self.assertEqual(C.incidence_dimension([2, 0, 3, 1, 4]), 12)


class T1113Cfs(unittest.TestCase):
    def test_witness(self):
        r = C.cfs_upper48()
        self.assertEqual(r["N"], 60); self.assertTrue(r["below"]); self.assertEqual(r["kmin"], 13)
        self.assertLess(r["S"], Fr(10347, 10000)); self.assertGreater(r["S"], Fr(9607581, 10000000))

    def test_cover_and_dispersion(self):
        self.assertTrue(C.cover_check([("-1", "-11/20", 3), ("-11/20", "1/4", 4), ("1/4", "9/20", 5)]))
        self.assertTrue(C.dispersion(3)["cross_zero"])


class T1119SliceSymmetry(unittest.TestCase):
    def test_commutants(self):
        r = C.slice_symmetry()
        self.assertEqual((r["dim"], int(r["S5"]), int(r["A5"])), (6, 1, 2))


if __name__ == "__main__":
    unittest.main()
