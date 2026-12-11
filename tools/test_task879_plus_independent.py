"""Independent Python controls for Session 34 (T879 Clifford chirality exclusion, T880 derivations, T894/T895/T897 gauge algebra, Casimirs,
hypercharge, anomalies and kernels, T879.P4/T901 Dixon Clifford parity).

Asserts every value printed by tools/session34_controls.py (own Cayley-Dickson model, own crossed product, exact Fraction elimination, GF(p)
ranks, own Chevalley-Eilenberg complex). The Java certificates use the native soldered product; agreement on basis-independent invariants is a
cross-model, cross-implementation check.

Run: python3 -m unittest tools.test_task879_plus_independent
"""
import unittest
from fractions import Fraction as Fr

import session34_controls as c

EXPECTED = {
    "clifford_relations": True,
    "omega4_equals_alpha": True,
    "dimDer_O": 14,
    "exactly_one_half_derivations": True,
    "dims_halves": [3, 3],
    "fix_halves": [4, 4],
    "other_half_cap_Der": 0,
    "so4Cl_cap_Der": 3,
    "dim_su3_n": 8,
    "centraliser_su3_in_so4Cl": 0,
    "C_Der_spd": 3,
    "commutant_spd": [20, 9],
    "spd_acts_on_V_only": True,
    "J0_anti_automorphism": True,
    "J0_antilinear": True,
    "J0_Gamma_J0_is_L_iCu": True,
    "L_iCu_breaks_weak": True,
    "comm_L_R_on_CH": 2,
    "fix_L_ImH_R_ImH": [0, 0],
    "DerB_nullity_upper_bound": 17,
    "DerB_witnesses": [17, True, 17],
    "DerA_lifts": [34, True, 34, 17],
    "dim_g": 12,
    "CE_H1_H2_H3": [1, 0, 2],
    "colour_casimir_on_W": Fr(4, 9),
    "weak_casimir": Fr(3, 8),
    "anomaly_BminusL": [0, 0, 0],
    "anomaly_T3R": [16, 12, 4],
    "anomaly_chiral_example": [0, 0, 0],
    "tr_gamma_Y4_example": Fr(-1728, 2401),
    "P3_complex_dim": 12,
    "BL_on_3_and_3bar": [True, True],
    "kernel_U1C": 2,
    "kernel_U1BL": 6,
    "Wspd_dim": 3,
    "W_graded_lifts_are_derivations": True,
    "W_fixed_dim": 64,
    "W_fixed_is_alpha_even": True,
    "spd_in_su3_e1": 3,
    "spd_vs_su3_e4": [0, 0],
    "W_weak_singlets": 0,
    "W_LU_weak_blind": True,
}


class Task879PlusIndependent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.out = c.run(verbose=False)

    def test_clifford_chirality_exclusion(self):
        for k in ("clifford_relations", "omega4_equals_alpha", "dimDer_O", "exactly_one_half_derivations", "dims_halves", "fix_halves",
                  "other_half_cap_Der", "so4Cl_cap_Der", "dim_su3_n", "centraliser_su3_in_so4Cl", "C_Der_spd", "commutant_spd", "spd_acts_on_V_only"):
            self.assertEqual(self.out[k], EXPECTED[k], k)

    def test_real_structure_and_carrier(self):
        for k in ("J0_anti_automorphism", "J0_antilinear", "J0_Gamma_J0_is_L_iCu", "L_iCu_breaks_weak", "comm_L_R_on_CH", "fix_L_ImH_R_ImH"):
            self.assertEqual(self.out[k], EXPECTED[k], k)

    def test_derivations_gauge_algebra_casimirs(self):
        for k in ("DerB_nullity_upper_bound", "DerB_witnesses", "DerA_lifts", "dim_g", "CE_H1_H2_H3", "colour_casimir_on_W", "weak_casimir"):
            self.assertEqual(self.out[k], EXPECTED[k], k)

    def test_hypercharge_anomalies_kernels(self):
        for k in ("anomaly_BminusL", "anomaly_T3R", "anomaly_chiral_example", "tr_gamma_Y4_example", "P3_complex_dim", "BL_on_3_and_3bar",
                  "kernel_U1C", "kernel_U1BL"):
            self.assertEqual(self.out[k], EXPECTED[k], k)

    def test_dixon_clifford_parity(self):
        for k in ("Wspd_dim", "W_graded_lifts_are_derivations", "W_fixed_dim", "W_fixed_is_alpha_even", "spd_in_su3_e1", "spd_vs_su3_e4",
                  "W_weak_singlets", "W_LU_weak_blind"):
            self.assertEqual(self.out[k], EXPECTED[k], k)

    def test_count(self):
        self.assertEqual(set(self.out), set(EXPECTED))


if __name__ == "__main__":
    unittest.main()
