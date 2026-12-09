"""Session24 independent exact controls for T733/T736/T745 (Fractions and sympy; no Java code shared)."""
import os, sys, unittest
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from fractions import Fraction as F
import session24_cdt_fibre as fibre
import session24_majorana as maj


class Task733CdtOctonionFibre(unittest.TestCase):
    def test_lorentzian_vertex_grams_have_signature_three_one(self):
        for kind in (41, 32):
            for v in range(5):
                G = fibre.cdt_gram(kind, v, F(-1))
                self.assertEqual(tuple(fibre.inertia(G)), (3, 1))
                self.assertLess(fibre.det(G), 0)

    def test_lorentzian_fibre_certificate(self):
        r = fibre.fibre_certificate(fibre.cdt_gram(41, 4, F(-1)))
        self.assertTrue(r['clifford_relations_and_commutation'])
        self.assertTrue(r['wL_sq_eq_detG'] and r['wR_sq_eq_detG'])
        self.assertEqual(r['wLwR_equals_sign_detG_Gdeg'], 1)
        self.assertEqual(r['on_even_forms_wR_equals_sign_wL'], 1)
        self.assertEqual((r['left_algebra_dim'], r['right_algebra_dim'], r['joint_dim']), (16, 16, 256))


class Task736MajoranaStabiliser(unittest.TestCase):
    def check(self, name, eff, comm):
        d, mats = maj.stabilizer(maj.CASES[name])
        self.assertEqual(maj.real_span_rank(mats), eff)
        self.assertEqual(maj.complex_commutant_dim(mats), comm)

    def test_product_orbit_is_maximal_with_six_sector_commutant(self):
        self.check('product_Tminus_singlet', 14, 6)

    def test_mixed_orbit_is_smaller(self):
        self.check('mixed_Tplus_plus_Tminus', 11, 12)


class Task745DixonCompletion(unittest.TestCase):
    def test_conjugate_blocks_and_vector_like_weak_action(self):
        import session24_dixon as dixon
        r = dixon.certificate()
        self.assertTrue(r['Ru_sq_minus1'])
        self.assertEqual((r['eigenspace_complex_dim'], r['even_block_complex_dim'], r['odd_block_complex_dim']), (32, 16, 16))
        self.assertTrue(r['J_sq_identity'] and r['J_swaps_blocks'] and r['J_commutes_LH_RH_colour'])
        e, o = r['trC_D3_even'][1], r['trC_D3_odd'][1]
        self.assertNotEqual(F(e), 0)
        self.assertEqual(F(e), -F(o))
        self.assertEqual(r['colour_commuting_with_alpha_dim'], 3)
        self.assertEqual(r['LH_nonzero_on_both_gradings'], [True, True])


if __name__ == '__main__':
    unittest.main()
