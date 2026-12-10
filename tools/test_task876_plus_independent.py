"""Independent Python controls for Session 31 (T876, T877, T878/T891-T893, T881, T886, T887).

Asserts every value printed by tools/session31_controls.py. The control uses the
Session 27 Cayley-Dickson tables (NOT the native soldered product used by the
Java certificates), exact Gram-matrix kernels and incremental GF(p) span tests,
so agreement is a genuine cross-model, cross-implementation check.

Run: python3 -m unittest tools.test_task876_plus_independent
"""
import unittest

import session31_controls as c


EXPECTED = {
    "dimDer_O": 14,
    "O_nucleus_dim": 1,
    "O_commutant_dim": 1,
    "O_composition": True,
    "O_associative": False,
    "H_nucleus_dim": 4,
    "H_commutant_dim": 4,
    "H_composition": True,
    "dimR_E": 8,
    "dimR_Hm": 4,
    "dimR_C": 2,
    "dimR_A": 64,
    "dimC_A": 32,
    "dimR_W": 128,
    "dimR_W_equal_2_A": True,
    "A_nucleus_dim": 8,
    "A_centre_dim": 2,
    "A_commutant_dim": 8,
    "A_commutant_is_right_nucleus": True,
    "A_associative": False,
    "A_ideal_dims": [64],
    "A_H_fixed_space_dim": 0,
    "dim_Ae": 32,
    "dim_Af": 32,
    "Ae_plus_Af_is_A": True,
    "Ae_is_left_ideal": True,
    "Ae_not_right_ideal": True,
    "Ae_H_fixed_space_dim": 0,
    "weak_doublet_copies": 2,
    "weak_singlet_copies": 0,
    "Gamma_involution": True,
    "Gamma_commutes_with_left_action": True,
    "Gamma_c_in_nucleus": True,
    "dim_Xplus": 32,
    "dim_Xminus": 32,
    "rankH_Xplus": 8,
    "rankH_Xminus": 8,
    "grading_family_parameters": 2,
    "alpha_is_grading": True,
    "alpha_is_automorphism_O": True,
    "alpha_fixes_H": True,
    "alpha_negates_odd_part": True,
    "alpha_anticommutes_with_odd_left_mult": True,
    "jacobi_defect_nonzero": True,
    "jacobi_defect_norm2": 144,
    "dimDer_H": 3,
    "dimDer_A_lift": 17,
    "dim_colour_St": 8,
    "comm_colour_dim": 6,
    "comm_colour_skew": 2,
    "comm_u1_dim": 2,
    "comm_u1_skew": 1,
    "comm_weak_dim": 4,
    "comm_weak_skew": 3,
    "comm_gauge_dim": 48,
    "comm_gauge_skew": 24,
    "comm_gauge_traceless": 23,
    "BL_trace_triplet": -2,
    "BL_trace_singlet": -6,
    "BL_ray_ratio": -3,
    "centre_idempotents": 2,
    "centre_orthogonal_idempotents_max": 2,
    "generation_decomposition": 0,
    "W_even_dim": 64,
    "W_odd_dim": 64,
    "W_same_unit": True,
    "W_H_unital": True,
    "W_associative": False,
    "U_squares_to_one": True,
    "U_alpha_twist": True,
    "W_ideal_dims_sample": [128],
    "W_nucleus_lower_bound": 16,
    "W_nucleus_candidates_are_nuclear": True,
    "W_centre_dim": 2,
}


class Task876PlusIndependent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.r = c.run(verbose=False)

    def test_every_control_value(self):
        self.assertEqual(set(self.r), set(EXPECTED))
        for key, want in EXPECTED.items():
            with self.subTest(key=key):
                self.assertEqual(self.r[key], want)

    def test_dimension_bookkeeping(self):
        self.assertEqual(self.r["dimR_W"], 2 * self.r["dimR_A"])
        self.assertEqual(self.r["dimC_A"] * 2, self.r["dimR_A"])
        self.assertEqual(self.r["dim_Ae"] + self.r["dim_Af"], self.r["dimR_A"])

    def test_no_weak_singlet_and_no_generations(self):
        self.assertEqual(self.r["weak_singlet_copies"], 0)
        self.assertEqual(self.r["weak_doublet_copies"], 2)
        self.assertEqual(self.r["generation_decomposition"], 0)
        self.assertEqual(self.r["centre_idempotents"], 2)

    def test_two_tier_does_not_add_singlets(self):
        self.assertEqual(self.r["W_nucleus_lower_bound"], 16)
        self.assertTrue(self.r["W_nucleus_candidates_are_nuclear"])
        self.assertEqual(self.r["weak_singlet_copies"], 0)


if __name__ == "__main__":
    unittest.main()
