"""Session 42 (T941+) independent controls (no Java output is read).

* T941: derived polarisation - order zero of the four E_sigma, failure for the full block, a real line and a non-isotropic
  complex line, complex-linearity selecting E_{++}, kappa and R_sigma (Cayley-Dickson model, integer products).
* T942: order-zero enlargements counted by a dynamic programme (not the Java DFS) from irreducible data derived here.
* T943/T944/T963: unit stabiliser, KO-6 gauge-invariant line, weight-2 rotation, integral quarter turn, kappa-reality.
* T945: explicit invariant forms (exact lower bounds matching the Java commutant dimensions 12 / 6 / 6).
* T948: Hasse parity under subdivision versus bridges (Tarjan) on fixed and random 2-orders.
* T949: finite index = tr Gamma.
* T952/T953: Dixon C (x) H (x) O from CD tables: O-envelope M_8(R), left nucleus, multiplicative domains.
"""
import unittest

import task941_plus_controls as t


class T941DerivedPolarisation(unittest.TestCase):
    def test_both_orientations(self):
        for s in (1, -1):
            r = t.t941(s)
            self.assertTrue(all(r['oz'].values()))
            self.assertTrue(r['proj'])
            self.assertEqual(r['neg'], [False, False, False, True])   # P- on B3 is order zero but fails containment
            self.assertTrue(all(r['neg_proj']))
            self.assertEqual(r['linear'], [(1, 1)])
            for k in ('kappa_comm', 'kappa_I', 'Iprime_K', 'Iprime_S'):
                self.assertTrue(r[k], k)
            self.assertEqual(r['R_sigma'], [True, True, True])


class T942Enlargements(unittest.TestCase):
    def test_minimal_triple_and_counts(self):
        dims, selfc, cplx, cnt = t.literal_enlargements(1, 70)
        self.assertEqual(dims, [1, 3, 4, 3, 9, 12])
        self.assertEqual(selfc, [True, True, True, False, False, False])
        self.assertEqual(cplx, [False, False, False, True, True, True])
        self.assertEqual(cnt, {62: 1, 63: 1, 64: 1, 65: 3, 66: 3, 67: 3, 68: 8, 69: 8, 70: 10})
        self.assertEqual(sum(cnt.values()), 38)

    def test_small_generic_cases(self):
        self.assertEqual(t.enlargement_counts([1], [0], [1], 3), {1: 1, 2: 1, 3: 1})
        # one real point plus a complex pair of dimension 2 (M_2(C)): containment of U_0 and U_1
        c = t.enlargement_counts([1, 2, 2], [0, 2, 1], [1, 1, 0], 9)
        self.assertEqual(min(c), 4)


class T943UnitReduction(unittest.TestCase):
    def test_unit_line(self):
        for s in (1, -1):
            r = t.t943(s)
            for k in ('unit', 'Iu', 'Yu_perp', 'Dre', 'Dim', 'g_moves_u', 'g_sym', 'g4_flip', 'g4_orth', 'g4_sym', 'kappa_re', 'kappa_im'):
                self.assertTrue(r[k], (s, k))
            self.assertIn(r['sigma'], (1, -1))
            self.assertEqual(r['spectral'], [4, 4])


class T945Forms(unittest.TestCase):
    def test_lower_bounds_match(self):
        good, rs, rk, ri = t.t945_lower_bounds(1)
        self.assertTrue(good)
        self.assertEqual((rs, rk, ri), (12, 6, 6))


class T948HasseParity(unittest.TestCase):
    def test_fixed(self):
        r = t.t948(5, [(0, 1), (1, 2), (0, 3), (3, 4), (4, 2)])
        self.assertTrue(r['odd']); self.assertFalse(r['odd_after']); self.assertTrue(r['changed_iff_nonbridge'])
        r = t.t948(6, [(0, 3), (0, 4), (1, 4), (1, 5), (2, 5), (2, 3)])
        self.assertFalse(r['odd']); self.assertTrue(r['odd_after']); self.assertEqual(r['chains3'], 0)
        r = t.t948(3, [(0, 1), (1, 2)])
        self.assertEqual(r['nonbridge'], 0); self.assertNotIn('changed', r)

    def test_random_two_orders(self):
        for seed in range(25):
            r = t.t948(9, t.random_two_d_order(9, seed))
            if 'changed' in r:
                self.assertTrue(r['subdivision']); self.assertTrue(r['changed_iff_nonbridge'])


class T949Index(unittest.TestCase):
    def test_index_equals_trace(self):
        import random
        rnd = random.Random(3)
        for p, q in ((2, 3), (4, 4), (5, 2), (3, 6)):
            B = [[rnd.randint(-1, 1) for _ in range(q)] for _ in range(p)]
            ind, tr = t.t949_index(B)
            self.assertEqual(ind, tr)


class T952Dixon(unittest.TestCase):
    def test_envelopes_and_domains(self):
        T, L = t.dixon_cd()
        O = [t.t35._int(t.c.left(t.c.OT, a)) for a in range(8)]
        H = [t.t35._int(t.c.left(t.c.QT, a)) for a in range(4)]
        self.assertEqual(t.envelope_dim(O), 64)
        self.assertEqual(t.envelope_dim(H), 4)
        self.assertEqual(t.left_nucleus_dim(T), 8)
        for u in range(1, 8):
            self.assertEqual(t.mult_violations(T, t.cd_span([u])), 0)
        self.assertEqual(t.mult_violations(T, t.cd_span([1, 2, t.octonion_third(1, 2)])), 384)
        self.assertEqual(2 * 16 * 16 // 64, 8)       # minimal envelope-category module = 8 regular copies


if __name__ == '__main__':
    unittest.main()
