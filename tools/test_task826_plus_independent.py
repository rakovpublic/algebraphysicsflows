"""Independent Python controls for Session 28 (T790 repair, T789.5 exact lemma, T826, T834, T836-T839, T842). Does not call Java."""
import unittest
import session28_controls as c


class Task826PlusIndependent(unittest.TestCase):
    def test_t790_every_degree(self):
        self.assertEqual(c.t790_window(7, 1, 1), {"sigma_automorphism": True, "per_degree": [64], "degreewise": 64, "right": 64, "two_sided": 64})
        r = c.t790_window(7, 1, 3)
        self.assertEqual((r["degreewise"], r["right"], r["two_sided"]), (192, 64, 32))
        for mode in (0, 2):
            r = c.t790_window(7, mode, 4)
            self.assertTrue(r["sigma_automorphism"])
            self.assertEqual((r["degreewise"], r["right"], r["two_sided"]), (256, 64, 64))

    def test_t789_5_exact_first_order_hypotheses(self):
        r = c.t789_lambda_exact()
        self.assertEqual(r.pop("G(s,s)"), "1")
        self.assertTrue(all(r.values()), r)

    def test_t836_holonomy_centraliser(self):
        r = c.t836((1, 1, 1, 0, 0, 0, 0), (0, 0, 0, 1, 1, 1, 0))
        self.assertTrue(r["aut"] and r["g3=1"] and r["orientation_g(-u)=g^-1"] and r["g!=g^-1"] and r["involution_aut"])
        self.assertEqual((r["fix_O"], r["dim_Der"], r["centraliser"], r["stab_u"], r["involution_centraliser"]), (2, 14, 8, 8, 6))
        self.assertEqual((r["pair_commute"], r["pair_centraliser"], r["pair_fix_O"]), (False, 3, 1))
        r2 = c.t836((1, 0, 0, 1, 0, 0, 1), (2, 0, 0, 2, 0, 0, 2))
        self.assertEqual((r2["centraliser"], r2["pair_commute"], r2["pair_centraliser"]), (8, True, 8))

    def test_t837_alpha_parity(self):
        self.assertEqual(c.t837_dixon((1, 1, 1, 0, 0, 0, 0)), {"commutes_alpha": True, "alpha_g_alpha=g^-1": False})
        self.assertEqual(c.t837_dixon((0, 0, 0, 1, 1, 1, 0)), {"commutes_alpha": False, "alpha_g_alpha=g^-1": True})

    def test_t842_fold_index(self):
        for L in (1, 4, 13):
            for e in (1, -1):
                for k in (0, 1, 3):
                    if k <= L:
                        self.assertEqual(c.index(c.fold_op(L, e, k, 2)), e)
        for a in (1, -1):
            for b in (1, -1):
                self.assertEqual(c.fold_product_index(4, a, b, 1), a * b)

    def test_t826_cst_link_fibre(self):
        s6 = c.cst_naturality(7, 0, [(0, i) for i in range(1, 7)])
        self.assertEqual((s6["stab"], s6["commutant"], s6["dims"], s6["natural_4"]), (720, 2, [0, 1, 5, 6], False))
        self.assertTrue(c.cst_naturality(6, 0, [(0, i) for i in range(1, 6)])["natural_4"])
        r = c.cst_naturality(5, 0, [(0, 1), (0, 2), (0, 3), (4, 0)])
        self.assertEqual((r["stab"], r["commutant"], r["natural_4"]), (6, 5, True))

    def test_t834_isoperimetric_non_uniqueness(self):
        r = c.polyomino_min_perimeter(8)
        self.assertEqual([r[n]["minimisers"] for n in range(1, 9)], [1, 1, 2, 1, 1, 1, 4, 2])
        self.assertEqual([r[n]["free_polyominoes"] for n in range(1, 9)], [1, 1, 2, 5, 12, 35, 108, 369])

    def test_t830_strip_reconstruction_ambiguity(self):
        self.assertEqual(c.strip_reconstruction(3, 3)["violating_automorphisms"], 0)
        r = c.strip_reconstruction(4, 3)
        self.assertGreater(r["violating_automorphisms"], 0)
        self.assertEqual(r["witness"][0], "UUUUDDD")

    def test_t847_holohedry_axis_classes(self):
        r = c.holohedry_axis_classes()
        self.assertEqual([r[k]["order"] for k in ("-1", "2/m", "mmm", "4/mmm", "-3m", "6/mmm", "m-3m")], [2, 4, 8, 16, 12, 24, 48])
        self.assertEqual([r[k]["axis_classes"] for k in ("-1", "2/m", "mmm", "4/mmm", "-3m", "6/mmm", "m-3m")], [0, 1, 3, 3, 2, 3, 3])


if __name__ == "__main__":
    unittest.main()
