"""Session26 independent exact controls for T778-T783 (Fractions; no Java code shared)."""
import os, sys, unittest
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from fractions import Fraction as F
import session26_controls as c


class Task778FullCarrierJ(unittest.TestCase):
    def test_j_swaps_chirality_on_the_colour_triplet(self):
        r = c.t778(41, 4, -1)
        self.assertTrue(r['j^2=-q'])
        self.assertTrue(r['{j, wR x 1}=0'])
        self.assertTrue(r['[j,Gam]=0 on line'])
        self.assertTrue(r['{j,Gam}=0 on W'])
        self.assertFalse(r['[j,Gam]=0 full'])
        self.assertTrue(r['j antilinear on line'] and r['j linear on W'])
        self.assertEqual((r['jcomm dim line'], r['derived line']), (6, 6))
        self.assertEqual((r['jcomm dim W'], r['derived W']), (4, 3))
        self.assertEqual((r['jcomm dim full'], r['derived full']), (3, 3))
        self.assertTrue(r['full jcomm inside even x 1 (no L_u part)'])
        self.assertEqual(r['dim antilinear su3-equivariant on O'], 2)
        self.assertTrue(r['all vanish on W (cols)'])


class Task779GeneralBound(unittest.TestCase):
    def test_families_not_used_by_the_java_test(self):
        chans = []
        # rank one phi with three nonzero entries, mixed supports
        for idx in ([8, 12, 9], [0, 4, 8], [8, 13, 2], [1, 5, 6], [0, 4, 0]):
            phi = [F(0)] * 16
            for t, i in enumerate(idx): phi[i] += F(t + 1)
            chans.append([[phi[i] * phi[j] for j in range(16)] for i in range(16)])
        # rank two inside T+ x 1 (the old stabiliser tie, mirrored chirality)
        M = [[F(0)] * 16 for _ in range(16)]; M[0][0] = F(1); M[4][4] = F(2); chans.append(M)
        # Segre with non-basis t+ direction
        phi = [F(0)] * 16; phi[0] = F(2); phi[4] = F(-3); chans.append([[phi[i] * phi[j] for j in range(16)] for i in range(16)])
        expect_segre = [False, False, False, False, True, False, True]
        for M, seg in zip(chans, expect_segre):
            ok, dims = c.t779_bound_ok(M)
            self.assertTrue(ok, dims)
            self.assertEqual(c.t779_is_segre(M), seg)
        self.assertEqual(c.t779_dims(chans[5]), (28, 23))


class Task782ChargeLattice(unittest.TestCase):
    def test_wq_anomaly_equals_unimodularity_and_z6(self):
        r = c.t782_wq()
        self.assertEqual(r['su3'], (0, 0)); self.assertEqual(r['grav'], (0, 0))
        self.assertTrue(r['A_equals_U'])
        self.assertEqual(r['ray'], [1, -3, 4, -2, 0, -6]); self.assertEqual(r['cubic'], 0)
        self.assertEqual(r['kernel_order'], 6); self.assertTrue(r['cyclic'])


class Task783ReducedModel(unittest.TestCase):
    def test_reduced_model_matches_the_closed_form(self):
        cases = [((c.yk([[1, 2], [3, 5]]), c.yk([[2, -1], [1, 4]])), (16, 8)),
                 ((c.yk([[1, 0], [0, 2]]), c.yk([[3, 0], [0, 5]])), (8, 4)),
                 ((c.yk([[1, 2], [3, 5]]), c.yk([[2, 4], [1, 4]])), (12, 8)),
                 ((c.yk([[1, 2], [3, 5]], [[1, 0], [0, -1]]), c.yk([[0, 0], [0, 0]])), (8, 8))]
        a, b = F(3, 5), F(4, 5)
        cases.append(((c.yk([[a, b], [-2 * b, 2 * a]]), c.yk([[3 * a, 3 * b], [-5 * b, 5 * a]])), (8, 4)))
        for (Yl, Yq), (u, q) in cases:
            self.assertEqual(c.t783_reduced(Yl, Yq, False), u)
            self.assertEqual(c.t783_reduced(Yl, Yq, True), q)


if __name__ == '__main__':
    unittest.main()


class Task785OverlapIndex(unittest.TestCase):
    def test_d_commuting_overlap_has_index_chi(self):
        for seed in range(4):
            idx, gw = c.t785_overlap_index(seed)
            self.assertEqual(idx, 2)
            self.assertLess(gw, 1e-9)
            idx, gw = c.t785_overlap_index(seed, wilson=lambda D, g: 0.3 * D @ D)
            self.assertEqual(idx, 2)
            self.assertLess(gw, 1e-9)
