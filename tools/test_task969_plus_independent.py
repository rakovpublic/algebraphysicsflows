"""Session 43 (T969+) independent controls (no Java output is read).

* T969: ordinary versus alternative order-zero defect ranks on CD models of H, CxH, O, CxO, HxO and C x H x O.
* T970: Der(O), colour stabiliser, L_H / ad_H Casimir spectra, commutation, chiral split content and two commutant dimensions
  (zero eigenvalues of sum ad^T ad, a different method from the Java exact sparse solve).
* T975: sympy solution of the anomaly / Yukawa / Majorana systems for the SUPPLIED Standard-Model control and the factorisation of
  the cubic on the Dixon derived content (three linear factors).
* T971: triality algebra dimension, surviving slot maps, theta fixed / omega dimensions.
* T976/T977: CDT Wick thresholds by sympy; Whitney mass matrix of an equilateral triangle in explicit coordinates (exact midpoint rule).
* T978: Benincasa-Dowker abundances, actions and symmetrised inertia. T979: realizers / automorphisms by brute force; mirror isomorphism.
"""
import math
import itertools
import unittest

import numpy as np
import sympy as sp

import task969_plus_controls as t


class T969OrderZero(unittest.TestCase):
    def test_defect_ranks(self):
        expected = {(4,): (4, 0, 0, True), (2, 4): (8, 0, 0, True), (8,): (8, 21, 0, True), (2, 8): (16, 42, 0, True),
                    (4, 8): (32, 336, 126, False), (2, 4, 8): (64, 672, 252, False)}
        for dims, exp in expected.items():
            self.assertEqual(t.t969(dims), exp, dims)


class T970DixonLattice(unittest.TestCase):
    def test_weak_colour_lattice(self):
        r = t.t970(3)
        self.assertEqual((r['der'], r['stab']), (14, 8))
        self.assertEqual(r['L_spec'], {-3.0: 64})                 # pure doublets
        self.assertEqual(r['ad_spec'], {0.0: 16, -8.0: 48})       # 1 + 3 (historical falsification reproduced)
        self.assertTrue(r['colour_L'] and r['colour_R'] and r['colour_J'] and r['gamma_sq'])
        self.assertEqual(r['content'], (8, 24, 8, 24))
        self.assertEqual(r['comm_colour_L'], 96)
        self.assertEqual(r['comm_colour_W_gamma_J'], 60)


class T975Charges(unittest.TestCase):
    def test_sm_control(self):
        self.assertEqual(t.classify(t.SM)[0], 2)
        k, qv, free, cubic = t.classify(t.SM, t.YUK[:3])
        self.assertEqual(k, 1)
        ratio = [sp.nsimplify(x / qv[0]) for x in qv]
        self.assertEqual(ratio, [1, -3, 4, -2, -6])
        k, qv, free, cubic = t.classify(t.SM + [t.NUR], t.YUK)
        self.assertEqual((k, cubic), (2, 0))
        k, qv, free, cubic = t.classify(t.SM + [t.NUR], t.YUK, [5])
        self.assertEqual(k, 1)
        self.assertEqual([sp.nsimplify(x / qv[0]) for x in qv], [1, -3, 4, -2, -6, 0])

    def test_dixon_derived_family_three_planes(self):
        k, qv, free, cubic, fac, lin = t.dixon_family_factors()
        self.assertEqual(k, 3)
        self.assertEqual(len(lin), 3)
        self.assertEqual(sp.simplify(qv[0] - qv[3]), 0)           # q[(1,2)+] = q[(1,1)-] on the whole linear family


class T971Triality(unittest.TestCase):
    def test_triality(self):
        dim, maps, fixed, omega = t.t971()
        self.assertEqual(dim, 28)
        self.assertEqual(len(maps), 6)
        self.assertEqual(len({m[0] for m in maps}), 6)
        self.assertIn(((1, 2, 0), (1, 0, 1)), maps)
        self.assertEqual((fixed, omega), (14, 14))


class T976Geometry(unittest.TestCase):
    def test_cdt_thresholds(self):
        exp = {(2, 1): sp.Rational(1, 4), (3, 1): sp.Rational(1, 3), (3, 2): sp.Rational(1, 2), (4, 1): sp.Rational(3, 8), (4, 2): sp.Rational(7, 12), (4, 3): sp.Rational(7, 12)}
        for (d, k), v in exp.items():
            self.assertEqual(t.cdt_threshold(d, k), v)

    def test_whitney_triangle(self):
        M, G, area = t.whitney_equilateral_triangle()
        self.assertTrue(np.allclose(G, [[4 / 3, -2 / 3, -2 / 3], [-2 / 3, 4 / 3, -2 / 3], [-2 / 3, -2 / 3, 4 / 3]]))
        self.assertTrue(np.allclose(M, [[5 / 9, 1 / 9, -1 / 9], [1 / 9, 5 / 9, 1 / 9], [-1 / 9, 1 / 9, 5 / 9]]))
        self.assertTrue(np.all(np.linalg.eigvalsh(M) > 0))

    def test_equilateral_deficit(self):
        self.assertEqual(math.floor(2 * math.pi / math.acos(1 / 4)), 4)
        self.assertEqual(math.floor(2 * math.pi / math.acos(1 / 3)), 5)


class T978T979CausalSets(unittest.TestCase):
    def test_bd(self):
        self.assertEqual(t.bd(t.chain(5))[:5], ([4, 3, 2, 1], 5, 4, 3, 2))
        self.assertEqual(t.bd([[False] * 4 for _ in range(4)])[:3], ([0, 0, 0, 0], 4, 4))
        r = t.bd(t.diamond(2))
        self.assertEqual(r[:5], ([20, 12, 12, 2], -1, -73, 7, 8))
        self.assertEqual(r[5], 15)

    def test_realizers(self):
        self.assertEqual(t.realizers([1, 3, 0, 2]), (5, 1, 1))
        self.assertEqual(t.realizers([1, 0, 3, 2]), (4, 2, 4))
        self.assertEqual(t.realizers([0, 1, 2]), (1, 1, 1))
        for p in itertools.permutations(range(6)):
            self.assertTrue(t.mirror_isomorphic(list(p)))


if __name__ == '__main__':
    unittest.main()
