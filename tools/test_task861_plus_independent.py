"""Independent Python controls for Session 30 (T861-T870); see tools/session30_controls.py."""
import unittest
from fractions import Fraction as Fr
import session30_controls as c


class Task861PlusIndependent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.r = c.run()

    def test_t861_composition_solved_unique_up_to_sign(self):
        for key, eps in (("t861_solutions_eps+1", 1), ("t861_solutions_eps-1", -1)):
            sols = {(d["c1"], d["c2"], d["c3"]) for d in self.r[key]}
            self.assertEqual(sols, {(str(eps), "1", "-1"), (str(-eps), "-1", "1")})

    def test_t861_structure(self):
        s = self.r["t861_structure"]
        self.assertEqual((s["alternative"], s["dimDer"], s["soV_derivations"], s["inv3"], s["equivariant_products"], s["stab_n"]),
                         (True, 14, True, 2, 3, 8))

    def test_t861_flipped_sign_is_not_composition(self):
        self.assertTrue(self.r["t861_flip_fails"])

    def test_t861D_canonical_transition_reverses_orientation(self):
        d = self.r["t861D"]
        self.assertEqual((d["det_canonical"], d["det_regge"], d["neighbour_equilateral"]), (-1, 1, True))

    def test_t862_t867_colour_commutant_and_BL_ray(self):
        d = self.r["t862_t867"]
        self.assertEqual((d["dim_stab"], d["commutant_End_O"], d["commutant_with_Lu"]), (8, 6, 4))
        self.assertEqual((d["unimodular_singlet_charge_for_triplet_1"], d["majorana_singlet_charge"]), (-3, -6))

    def test_t863_twisted_group_lifts(self):
        e, o = self.r["t863_even"], self.r["t863_odd"]
        self.assertEqual((e["commutes_with_alpha"], e["dim_w"], e["verified_all_pairs"], e["support"]), (True, 2, True, [0, 1]))
        self.assertEqual((o["commutes_with_alpha"], o["dim_w"], o["verified_all_pairs"]), (False, 0, True))

    def test_t863_derivation_lifts_are_so4_alpha(self):
        d = self.r["t863_derivations"]
        self.assertEqual((d["dim"], d["M_rank"], d["z_rank"], d["verified_all_pairs"], d["M_commute_alpha"]), (6, 6, 0, True, True))

    def test_t865_clifford_sectors(self):
        t = self.r["t865"]
        self.assertEqual(t["Cl(4,1) v^2=+g, g=(+,+,+,+,-)"], {"omega_squared": -1, "omega_central": True})
        self.assertEqual(t["Cl(1,4) v^2=-g"]["omega_squared"], 1)
        self.assertEqual((t["Cl0(4,0)"]["omega4_squared"], t["Cl0(4,0)"]["omega4_central_in_even"]), (1, True))
        self.assertTrue(t["H+H-"]["commute"]); self.assertEqual(t["H+H-"]["span_End_V"], 16)

    def test_t870_index_never_three(self):
        for sigma in range(-160, 161, 16):
            r = c.t870_index(sigma, 0)
            self.assertEqual(r["index_triplet"] % 42, 0); self.assertEqual(r["index_singlet"] % 2, 0)
            self.assertNotIn(abs(r["index_triplet"]), (3,)); self.assertNotEqual(abs(r["index_singlet"]), 3)
        self.assertEqual(c.t870_index(-16, 0)["index_triplet"], Fr(-42))


if __name__ == "__main__":
    unittest.main()
