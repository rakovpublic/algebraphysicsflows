"""Session 36 independent controls (CD-model octonions, own topology, own crossed product); exact Fractions only."""
import unittest
from fractions import Fraction as F

import session36_controls as s36


class SeparateSlotCarrier(unittest.TestCase):
    def test_carrier_structure(self):
        for s in (1, -1):
            out = s36.carrier_summary(s)
            self.assertTrue(out['I2'] and out['I_commutes'] and out['d_dbar_commute'] and out['derivations'] and out['idempotent'])
            self.assertEqual(out['Lx_commuting_su3'], [0, 4])
            self.assertEqual(out['comm8'], dict(d=20, su3=6, su3_ln=4, native=3))
            self.assertEqual([out['cdim'][k] for k in s36.BLOCKS], [1, 3, 4, 3, 9, 12])
            self.assertEqual([out['gamma'][k] for k in s36.BLOCKS], [1, 1, -1, 1, 1, -1])
            self.assertEqual([out['Cw'][k] for k in s36.BLOCKS], [0, 0, 3, 0, 0, 3])
            self.assertEqual([out['Cb'][k] for k in s36.BLOCKS], [0, 8, 3, 0, 8, 3])
            c3 = out['c3']
            self.assertEqual([out['Cs'][k] for k in s36.BLOCKS], [0, 0, 0, c3, c3, c3])


class AnomalyLocus(unittest.TestCase):
    def test_gf1_plus_two_rays(self):
        dim, rays = s36.locus(gauge_dbar=True)
        self.assertEqual(dim, 2)
        self.assertEqual(rays, [(3, 3, 3, -1, -1, -1), (21, -15, -6, -7, 5, 2)])

    def test_gf1_curve_and_parametrisation(self):
        self.assertEqual(s36.locus(gauge_dbar=False), (3, 'curve'))
        for l in range(-3, 4):
            for m in range(-3, 4):
                if (l, m) == (0, 0) or l ** 3 + 3 * m ** 3 == 0:
                    continue
                q, a, b = s36.gf1_point(l, m)
                self.assertEqual(s36.gf1_cubic(q, a, b), 0)
                an = s36.anomalies(s36.gf1_full(q, a, b))
                self.assertTrue(all(an[k] == 0 for k in ('ccY', 'wwY', 'grav', 'YYY')))

    def test_q_zero_branch_has_no_rational_point(self):
        # q=0: cubic -12(2a^3+6b^3); 2a^3+6b^3=0 <=> (a/b)^3=-3, irrational
        self.assertEqual(s36.rational_roots([F(2), F(0), F(0), F(6)]), [])

    def test_subcarrier_uniqueness(self):
        for gauge in (True, False):
            scan = s36.subcarrier_scan(gauge)
            nonzero = [S for S, (dim, rays) in scan.items() if rays == 'curve' or rays == 'plane' or (isinstance(rays, list) and rays)]
            self.assertEqual(nonzero, [s36.BLOCKS])

    def test_global_kernel_z6(self):
        for y in ((-3, -3, -3, 1, 1, 1), (21, -15, -6, -7, 5, 2)):
            ker = s36.central_kernel(y)
            self.assertEqual(ker['order'], 6)
            self.assertTrue(ker['cyclic'])


class DiscreteSelfDual(unittest.TestCase):
    def check(self, facets, chi, sigma_plus):
        for o in (1, -1):
            for eps in (1, -1):
                r = s36.self_dual_complex(facets, o, eps)
                self.assertTrue(r['dd_zero'] and r['Q_symmetric'])
                self.assertEqual(r['chi'], chi)
                self.assertEqual(abs(r['sigma']), sigma_plus)
                self.assertEqual(r['index'], r['formula'])

    def test_s4_and_cp2(self):
        self.check(s36.S4_6, 2, 0)
        self.check(s36.CP2_9, 3, 1)

    def test_orientation_and_refinement(self):
        a = s36.self_dual_complex(s36.CP2_9, 1, 1)
        b = s36.self_dual_complex(s36.CP2_9, -1, 1)
        self.assertEqual(a['f'], b['f'])
        self.assertNotEqual(a['index'], b['index'])
        r = s36.stellar(s36.CP2_9, 0)
        anchor = s36.CP2_9[-1]
        c = s36.self_dual_complex(r, 1, 1, anchor_facet=anchor)
        d = s36.self_dual_complex(s36.CP2_9, 1, 1, anchor_facet=anchor)
        self.assertEqual([x - y for x, y in zip(c['f'], d['f'])], [1, 5, 10, 10, 4])
        self.assertEqual((c['index'], c['sigma']), (d['index'], d['sigma']))

    def test_s2xs2_once(self):
        r = s36.self_dual_complex(s36.S2S2, 1, 1)
        self.assertEqual(r['f'], [16, 84, 216, 240, 96])
        self.assertEqual((r['sigma'], r['index']), (0, -2))

    def test_connected_sums(self):
        sig = sorted(abs(s36.self_dual_complex(s36.connected_sum(s36.CP2_9, s36.CP2_9, fl), 1, 1)['sigma']) for fl in (False, True))
        self.assertEqual(sig, [0, 2])


class DixonFoldAndTorsor(unittest.TestCase):
    def test_dixon_fold(self):
        r = s36.dixon_fold(1)
        self.assertTrue(r['e_square_one'] and r['idempotent'] and r['alpha_automorphism'] and r['alpha_anticommutes'])
        self.assertEqual((r['rank_P'], r['rank_PA']), (64, 32))
        self.assertGreater(r['nonassociative_pairs'], 0)
        self.assertTrue(r['weak_commutes'] and r['su3_commutes_PA'] and r['theta_involution'] and r['theta_antilinear'] and r['theta_preserves'])
        self.assertEqual((r['su3_fixed_in_PA'], r['su3_alpha']), (8, 3))

    def test_reflection_isomorphism(self):
        for eps in (1, -1):
            r = s36.reflection_iso(eps)
            self.assertTrue(r['iso'] and r['fixes_n'])
            self.assertFalse(r['identity_is_iso'])

    def test_fold_conjugation_preserves_anomaly_rows(self):
        self.assertEqual(s36.anomaly_coefficients(1), s36.anomaly_coefficients(-1))


if __name__ == '__main__':
    unittest.main()
