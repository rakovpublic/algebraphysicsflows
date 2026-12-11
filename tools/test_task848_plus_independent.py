"""Independent Python controls for Session 29 (T848 A_hol classification and canonical monodromy, T849, T851). Does not call Java."""
import unittest
import session29_controls as c


class Task848PlusIndependent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.g2 = c.t848_g2()

    def test_frame_free_commutant(self):
        self.assertEqual(self.g2["commutant_DerO"], 2)

    def test_tensorial_route_gives_c4_class(self):
        self.assertEqual(self.g2["tensorial"], dict(aut=True, order=12, fix=4, trace="2", c_t=4, c_img=0))

    def test_spinorial_route(self):
        self.assertEqual(self.g2["spinor"], dict(aut=True, order=24, fix3=2, trace3="-1", c3=8, c_img=3))

    def test_abelianisation_keeps_su3(self):
        self.assertEqual(self.g2["abelian"], dict(aut=True, order=3, fix=2, trace="-1", c=8, c_equals_stab_u=True, g_fixes_u=True))

    def test_three_two_patch_breaks_to_so3(self):
        self.assertEqual(self.g2["s3"], dict(aut=True, tau2=True, inverts=True, tau_u=True, order=6, c=3, nonabelian=True))

    def test_t851_no_parallel_quaternionic_structure(self):
        self.assertEqual(self.g2["t851"], dict(J2=True, J_commutes_g=True, parallel_linear=18, parallel_antilinear=0))

    def test_fold_address_soldering(self):
        self.assertEqual(self.g2["soldering"], dict(stab_n=8, slice_rotations_fix_n=True, chiral_fixes_n=False, a4_commutant_in_stab=0, so4_schur_scalars=3, alpha_is_pair_1_minus1=True))

    def test_local_permutation_groups(self):
        r = c.inverted_three_cycles()
        self.assertEqual(r["S5"], dict(order=120, three_cycle_inverted=True, abelianisation=2))
        self.assertEqual(r["A5"], dict(order=60, three_cycle_inverted=True, abelianisation=1))
        self.assertEqual(r["S4_apex"], dict(order=24, three_cycle_inverted=True, abelianisation=2))
        self.assertEqual(r["A4_apex"], dict(order=12, three_cycle_inverted=False, abelianisation=3))
        self.assertEqual(r["S3xS2_even"], dict(order=6, three_cycle_inverted=True, abelianisation=2))

    def test_monodromy_simply_connected_young(self):
        for cx in (c.boundary_simplex(2), c.boundary_simplex(3), c.boundary_simplex(4)):
            r = c.monodromy(cx)
            self.assertTrue(r["generated_by_transpositions"])
            self.assertEqual(r["abelianisation"] % 3 != 0, True)
        self.assertEqual(c.monodromy(c.boundary_simplex(4))["order"], 120)
        self.assertEqual(c.monodromy(c.OCTAHEDRON)["order"], 1)
        self.assertEqual(c.monodromy(c.CROSS5)["order"], 1)

    def test_monodromy_tori_colour_shift(self):
        self.assertEqual(c.monodromy(c.MOBIUS7)["abelianisation"], 3)
        self.assertEqual(c.monodromy(c.kuhn(2, 4))["order"], 3)
        self.assertEqual(c.monodromy(c.kuhn(2, 3))["order"], 1)
        self.assertEqual(c.monodromy(c.kuhn(3, 3))["order"], 4)
        r = c.monodromy(c.kuhn(4, 3))
        self.assertEqual((r["order"], r["has_order3"], r["euler"]), (5, False, 0))

    def test_t849_densities(self):
        self.assertEqual(c.t849(), {"H": ("0", "3/2"), "O": ("21/16", "21/8"), "CHO": ("21/16", "69/32"), "Dixon": ("21/16", "63/32")})


if __name__ == "__main__":
    unittest.main()
