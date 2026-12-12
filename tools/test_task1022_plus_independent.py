"""Session 45 (T1022+) independent controls; see task1022_plus_controls for the methods (no Java output is read)."""
import unittest
from fractions import Fraction as Fr

import numpy as np

import task1022_plus_controls as c


class T1022SelfAdjointFibre(unittest.TestCase):
    def test_lorentz_cone_spectrum(self):
        r = c.t1022(2, (1, 0.5, 1))
        self.assertTrue(r['symmetric'])
        self.assertEqual((r['n+'], r['n-'], r['n0']), (64, 0, 0))
        np.testing.assert_allclose(r['eigs'], [0.5, 3.5])          # a0 -+ |x|, |x| = 3/2

    def test_boundary_and_outside(self):
        b = c.t1022(5, (3, 4, 0))
        self.assertEqual((b['n+'], b['n0'], b['rank']), (32, 32, 32))
        self.assertEqual(c.t1022(1, (0, 2, 0))['n-'], 32)

    def test_symmetric_commutant(self):
        self.assertEqual(c.comm_sym_dim(), (8, 4))


class T1023CfsPenalty(unittest.TestCase):
    def test_octahedron_and_points(self):
        self.assertAlmostEqual(c.cfs_action(1, 0, c.octahedron()), 16 / 3, places=9)
        self.assertAlmostEqual(c.cfs_action(1, 1 / 3, c.octahedron()), 512 / 243, places=9)
        u = np.array([0, 0, 1.0])
        self.assertAlmostEqual(c.cfs_action(1, 1 / 3, [(u, 1.0)]), 1024 / 81, places=9)
        self.assertAlmostEqual(c.cfs_action(1, 1 / 3, [(u, .5), (-u, .5)]), 512 / 81, places=9)

    def test_a_equals_b_degenerate(self):
        pts = [(np.array([0, 0, 1.0]), .5), (np.array([.6, .8, 0]), .5)]
        self.assertAlmostEqual(c.cfs_action(1, 1, pts), 0.0, places=9)


class T1029NativeMass(unittest.TestCase):
    def test_mass_operator(self):
        r = c.t1029_mass()
        for k in ('symmetric', 'gamma_odd', 'J_linear', 'order_zero_all_L', 'square', 'commutes_colour', 'commutes_LH', 'breaks_W'):
            self.assertTrue(r[k], k)
        self.assertEqual(r['rank'], 64)
        self.assertFalse(r['R_iu_gamma_odd'])

    def test_majorana_dimensions(self):
        self.assertEqual(c.majorana_dims(), (32, 20))


class T1028LieCohomology(unittest.TestCase):
    def test_chevalley_eilenberg_h3(self):
        f = c.gauge_basis()
        h3, dd = c.ce_betti3(f)
        self.assertLess(dd, 1e-9)
        self.assertEqual(h3, 22)
        self.assertEqual(c.killing_inertia(f, list(range(11))), (0, 11, 0))

    def test_poincare_and_chern_weil(self):
        p = c.poincare()
        self.assertEqual((p[3], p[5]), (22, 37))
        self.assertEqual(c.chern_weil_inv3(), 69)


class T1024CdtCarrier(unittest.TestCase):
    def test_hodge_splitting_and_native_field(self):
        import sympy as sp
        expect = {(1, sp.Rational(3, 4)): (sp.Rational(9, 16), 2), (2, sp.Rational(3, 4)): (1, 3), (1, sp.Integer(1)): (sp.Rational(11, 16), 22),
                  (2, sp.Rational(1, 6)): (sp.Rational(9, 16), 3)}
        for (low, al), (det, cls) in expect.items():
            G, GE, n, rw = c.cdt_simplex(low, al)
            self.assertEqual(rw, 3)
            S2, d = c.hodge_square(GE)
            self.assertEqual(d, det)
            self.assertEqual(S2, d * sp.eye(6))
            self.assertEqual(c.squarefree_class((n.T * GE * n)[0]), cls)   # -gamma = g_E(n, n)
            self.assertTrue(all(GE[:k, :k].det() > 0 for k in range(1, 5)))

    def test_ajl_continuation(self):
        import sympy as sp
        G, _, _, _ = c.cdt_simplex(2, -sp.Rational(1, 6))
        self.assertEqual(G.det(), -sp.Rational(5, 16))


class T1030WilsonOverlap(unittest.TestCase):
    def test_gap_and_index(self):
        a = c.wilson(c.s2_slab(), 1, 0.5)
        self.assertEqual((a['cochains'], a['chi'], a['index']), (70, 2, -2))
        self.assertTrue(a['identity'] and a['sym'])
        self.assertAlmostEqual(a['min_H2'], 0.25, places=8)
        b = c.wilson(c.s2_slab(), 1, 2, 1 / 3)
        self.assertGreaterEqual(b['min_H2'], b['bound'] - 1e-9)
        t = c.wilson(c.c44.staircase(c.c44.sphere(1), 1, 3, 3, True), 0.5, 1.5)
        self.assertEqual((t['cochains'], t['chi'], t['index']), (54, 0, 0))
        self.assertGreaterEqual(t['min_H2'], t['bound'] - 1e-9)


if __name__ == '__main__':
    unittest.main()
