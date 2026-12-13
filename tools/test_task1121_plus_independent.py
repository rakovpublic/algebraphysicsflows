"""Session 49 (T1121-T1150) independent controls: recomputes the Java certificates from first principles (see task1121_plus_controls)."""
import os
import sys
import unittest
from fractions import Fraction as Fr

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import task1121_plus_controls as C  # noqa: E402


class Task1121PlusIndependentTest(unittest.TestCase):
    def test_t1135_t1141_chirality_sweep_explicit_matrices(self):
        rows, flags = C.chirality_sweep(8)
        self.assertEqual(rows, [(5, 6, 5, 4, 2, 8, 6, 2), (6, 108, 19, 8, 2, 192, 30, 4), (7, 216, 13, 0, 0, 512, 34, 4), (8, 3888, 67, 0, 0, 12288, 190, 8)])
        self.assertTrue(flags["no3"] and flags["pow2"] and flags["strict_low"] and flags["circles"])
        self.assertEqual(flags["total"], 13000)

    def test_t1134_t1135_single_histories(self):
        self.assertEqual(abs(C.history(5, 0, (2,))[1]), 2)          # one fold of a 5D Dirac spinor
        self.assertEqual(C.history(5, 0, (0,)), (4, 0))               # circle: vector-like
        self.assertEqual(C.history(6, 0, (2, 2))[0], 0)               # two type-B folds do not commute
        self.assertEqual(abs(C.history(6, 0, (4, 2))[1]), 2)
        self.assertEqual(C.history(6, 1, (4, 2)), (0, 0))             # Weyl parent cannot be folded
        self.assertEqual(C.history(6, 0, (0, 2)), (4, 0))             # circle then parent-frame fold: vector-like
        self.assertEqual(abs(C.history(7, 0, (0, 0, 6))[1]), 4)       # two circles then effective-frame fold: chiral
        for codes in [(c1, c2, c3) for c1 in range(6) for c2 in range(6) for c3 in range(6)]:
            self.assertEqual(C.history(7, 0, codes)[1], 0)            # strict D = 7: never chiral

    def test_t1123_t1124_hierarchy_counts(self):
        self.assertEqual([C.mm_fraction(d) for d in range(4, 9)], [Fr(1, 20), Fr(64, 3003), Fr(1, 112), Fr(512, 138567), Fr(1, 660)])
        self.assertEqual(2 * C.mm_fraction(2), Fr(1, 2))               # 2D control: ordering fraction <R>/C(n,2) = 1/2
        self.assertEqual([C.dirac_copies(4, j) for j in range(5)], [1, 1, 2, 2, 4])
        for d in range(3, 12):
            k = C.kk_counts(d); self.assertEqual(k["metric"][0], k["metric"][1]); self.assertEqual(k["physical"][0], k["physical"][1])

    def test_t1131_dimension_bound(self):
        s, closed, bound = C.dimension_bound(11, Fr(1, 2))
        self.assertEqual(s, Fr(127, 64)); self.assertEqual(closed, s); self.assertEqual(bound, 2)
        for N in range(5, 40): self.assertLess(C.dimension_bound(N, Fr(1, 2))[0], 2)

    def test_t1127_rvm_ode_and_v1_degeneracy(self):
        r = C.rvm_ode_check()
        self.assertLess(r["ode_vs_closed"], 1e-8); self.assertLess(r["v1_equals_lcdm"], 1e-12)
        self.assertEqual(r["d1_per_Om"], 3); self.assertEqual(r["d1_v1_per_Om"], Fr(303, 100))
        self.assertAlmostEqual(r["d2_per_Om"], 5.91, places=12); self.assertAlmostEqual(r["d2_v1_per_Om"], 6.06, places=12)

    def test_t1128_rvm_branches(self):
        br, disc = C.rvm_branches(0.0, 3 / 16, 1.0)
        self.assertAlmostEqual(disc, 0.25); self.assertAlmostEqual(br[0][0], 0.25); self.assertAlmostEqual(br[1][0], 0.75)
        self.assertEqual([b[1] for b in br], ["attractor", "repeller"])
        br, disc = C.rvm_branches(0.01, 0.1, 0.01)
        self.assertAlmostEqual(disc, 0.9761); self.assertEqual([b[1] for b in br], ["attractor", "repeller"])

    def test_t1132_t1134_t1143_fibres(self):
        self.assertEqual(C.fibre_index(1, 10), 1); self.assertEqual(C.fibre_index(1, 10, 1, 1), -1); self.assertEqual(C.fibre_index(1, 10, 1, 0), 0)
        self.assertEqual(C.fibre_index(0, 10), 0); self.assertEqual(C.fibre_index(0, 10, anti=1), 0)
        for n in (3, 7, 20): self.assertEqual(C.fibre_index(1, n), 1)
        low, high = C.lowest_dirac_scale(100)
        self.assertTrue(78150790775 / 78935480814 <= low <= 100 / 101); self.assertGreaterEqual(high, 26048163175 / 130256569 - 1e-9)

    def test_t1126_cascade(self):
        self.assertEqual(C.cascade(0, [5] * 4, [1, 2, 1, 2]), (21, 1))
        self.assertEqual(C.cascade(1, [5] * 4, [1, 2, 1, 2]), (7, 2))

    def test_t1147_bd_symbolic(self):
        self.assertTrue(C.region_integrals_check())
        self.assertEqual(C.bd_s1(30, 1, 1), Fr(340991286612143, 1119127534925400))
        self.assertEqual(C.bd_s1(30, 2, 3), Fr(19111228773140587, 71624162235225600))
        self.assertEqual(C.bd_s1(20, 0, 2), 0)
        self.assertLess(abs(C.bd_s1(400, 1, 1) - Fr(1, 2)), abs(C.bd_s1(100, 1, 1) - Fr(1, 2)))

    def test_t1148_tail_intervals(self):
        self.assertTrue(C.tail_interval_negative(Fr(99, 100), Fr(725, 729), 54))
        self.assertTrue(C.tail_interval_negative(Fr(725, 729), Fr(5313, 5329), 73))

    def test_t1149_orders(self):
        self.assertEqual(C.order_counts(list(range(9))), dict(n=9, dim_inc=45, covers=8, quotient=30, relations=36, kept=21))
        self.assertEqual(C.order_counts([3, 0, 4, 1, 5, 2, 7, 6]), dict(n=8, dim_inc=29, covers=10, quotient=29, relations=21, kept=21))

    def test_t1150_carrier(self):
        S = Fr(10346028, 10000000); rows = C.carrier_rows(S, Fr(1), 4, 4)
        self.assertEqual(rows[4], (4, 4, Fr(2586507, 10000000), Fr(2586507, 5000000), Fr(1, 4)))
        self.assertTrue(all(r[2] <= S for r in rows))


if __name__ == "__main__":
    unittest.main()
