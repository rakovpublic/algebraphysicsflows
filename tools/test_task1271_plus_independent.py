"""Session 54 (T1271-T1300) independent controls; see task1271_plus_controls.py for the independence level of each check."""
import itertools
import os
import random
import unittest
from fractions import Fraction as Fr

import sympy as sp

import task1271_plus_controls as T


class DixonCarrierFromFirstPrinciples(unittest.TestCase):
    """T1275 / T1276 / T1279 (FULL independence: own Cayley-Dickson octonions and C x H x O product)."""
    @classmethod
    def setUpClass(cls):
        cls.r = T.dixon_carrier_certificate()

    def test_octonions_alternative_and_normed(self):
        units = [T.unit(8, k) for k in range(8)]
        for a, b in itertools.product(units, repeat=2):
            self.assertEqual(T.omul(T.omul(a, a), b), T.omul(a, T.omul(a, b)))
            self.assertEqual(T.omul(T.omul(a, b), b), T.omul(a, T.omul(b, b)))

    def test_Ae_is_not_a_left_ideal(self):
        r = self.r
        self.assertEqual((r['dim_Ae'], r['closure1_Ae'], r['closure2_Ae'], r['left_mults_not_preserving_Ae']), (32, 56, 64, 48))

    def test_Wp_native_carrier(self):
        r = self.r
        self.assertTrue(r['p_idempotent'] and r['p_commutes_iC_iH'] and r['Wp_invariant_all_64'] and r['G_squared_identity'] and r['Wp_is_direct_sum'])
        self.assertEqual((r['dim_Wp'], r['Wp_scalar_field_dim'], r['dim_Wplus'], r['dim_Wminus']), (32, 2, 16, 16))
        self.assertEqual(r['colour_derivations'], 8)
        self.assertTrue(r['Wplus_invariant_colour'])
        self.assertTrue(all(r['Wplus_invariant_selected'].values()))
        self.assertEqual(r['octonion_units_mapping_Wplus_to_Wminus'], 6)
        self.assertTrue(r['J_squared_minus_one'])

    def test_historical_span_semantics(self):
        r = self.r
        self.assertEqual(r['dim_H16'], 16)
        self.assertTrue(r['H16_in_Ae'])
        self.assertEqual((r['H16_cap_Wp'], r['H16_cap_Wplus'], r['H16_cap_Wminus']), (0, 0, 0))
        self.assertEqual((r['H16_closure1'], r['H16_preserving_left_mults']), (56, 8))
        self.assertTrue(r['H16_invariant_colour'])
        self.assertEqual(r['H16_invariant_selected'], {'iC': True, 'iH': False, 'jH': True, 'kH': False, 'l': True})

    def test_colour_and_left_H_on_Wplus(self):
        r = self.r
        self.assertEqual((r['colour_singlet_dim'], r['comm_colour'], r['comm_colour_J'], r['comm_colour_J_H']), (4, 24, 16, 4))
        self.assertTrue(r['isotypes_split'] and r['H_commutes_colour_J'])
        self.assertEqual((r['H_rank_on_singlet'], r['H_rank_on_triplet']), (4, 12))


class BridgeScalarField(unittest.TestCase):
    """T1277 (FULL): closed forms, product identities and the field-by-field quantifier."""
    def test_product_identities(self):
        expected = {1: (2, (8 * T.ALPHA + 3) / 4), 2: (3, (12 * T.ALPHA + 7) / 8), 3: (3, (12 * T.ALPHA + 7) / 12), 4: (2, (8 * T.ALPHA + 3) / 16)}
        for k in range(1, 5):
            c, t = T.product_identity(k)
            self.assertEqual(c, expected[k][0])
            self.assertEqual(sp.simplify(t - expected[k][1]), 0)

    def test_quantifier_over_Q_and_quadratic_fields(self):
        cls = {1: 2, 2: 3, 3: 3, 4: 2}
        rnd = random.Random(54)
        for _ in range(200):
            a = Fr(rnd.randint(1, 60), rnd.randint(1, 40))
            for k in range(1, 5):
                D, g = (sp.Rational(x.subs(T.ALPHA, sp.Rational(a.numerator, a.denominator))) for x in T.closed_forms()[k])
                D, mg = Fr(int(D.p), int(D.q)), Fr(int((-g).p), int((-g).q))
                self.assertGreater(D, 0)
                self.assertGreater(mg, 0)
                self.assertEqual(T.square_free(D * mg), cls[k])
                self.assertFalse(T.is_square_in(D, 1) and T.is_square_in(mg, 1))          # NO_GO over Q
                for d in (2, 3, 5, 6, 7, -1):
                    both = T.is_square_in(D, d) and T.is_square_in(mg, d)
                    if d != cls[k]:
                        self.assertFalse(both)                                          # persists over Q(sqrt d)
        # witness: over Q(sqrt 2) the obstruction fails for k = 1 at alpha = 3/4 (D = 9/16 square, -gamma = 18 = 2 * 9)
        D, mg = Fr(8 * 3 + 12, 64), Fr(2 * (6 + 3))
        self.assertTrue(T.is_square_in(D, 2) and T.is_square_in(mg, 2))
        self.assertFalse(T.is_square_in(mg, 1))

    def test_positivity_domain(self):
        a = sp.Symbol('a', real=True)
        self.assertEqual(sp.solve(8 * a + 3 > 0, a).as_set(), sp.Interval.open(sp.Rational(-3, 8), sp.oo))
        self.assertEqual(sp.solve(12 * a + 7 > 0, a).as_set(), sp.Interval.open(sp.Rational(-7, 12), sp.oo))


class GeneralIntersection(unittest.TestCase):
    """T1278 (method control): exact intersection of random rational matrix subspaces via B1 x = B2 y, checked by the Grassmann identity."""
    def test_random_subspaces(self):
        rnd = random.Random(1278)
        for trial in range(30):
            n = 6
            c, a, b = rnd.randint(0, 2), rnd.randint(0, 2), rnd.randint(0, 2)
            vec = lambda: [Fr(rnd.randint(-3, 3), rnd.randint(1, 3)) for _ in range(n)]
            common = [vec() for _ in range(c)]
            U = common + [vec() for _ in range(a)]
            V = common + [vec() for _ in range(b)]
            if not U or not V:
                continue
            V2 = [[sum(rnd.randint(-2, 2) * v[i] for v in V) for i in range(n)] for _ in V] + V
            X = T.intersect_cols(U, V2)
            expected = T.rank(U, n) + T.rank(V2, n) - T.rank(U + V2, n)
            self.assertEqual(len(X), expected)
            for x in X:
                self.assertEqual(T.rank(U + [x], n), T.rank(U, n))
                self.assertEqual(T.rank(V2 + [x], n), T.rank(V2, n))


class OperatorLevelControls(unittest.TestCase):
    """T1281 / T1283 / T1284 / T1295 (OPERATOR-LEVEL: fixture of Java-built operators only; every derived quantity recomputed here)."""
    @classmethod
    def setUpClass(cls):
        cls.F = T.load_fixture()

    def test_block_decomposition_from_operators(self):
        bl = T.operator_blocks(self.F)
        self.assertEqual(sorted(b['dim'] for b in bl), [2, 2, 4, 6, 6, 12])
        self.assertEqual(sum(b['dim'] for b in bl), 32)
        got = sorted((b['dim'], b['cas_colour'] != 0, b['cas_weak'] != 0, int(b['chirality']), int(b['t3r']), int(b['bl'])) for b in bl)
        # the Session 53 labels t3r = (0,0,1,-1,1,-1), bl = (1,-3,1,1,-3,-3) recovered from the operators: (dim, coloured, weak doublet, chirality, t3r, bl)
        self.assertEqual(got, sorted([(12, True, True, 1, 0, 1), (4, False, True, 1, 0, -3), (6, True, False, -1, 1, 1), (6, True, False, -1, -1, 1),
                                      (2, False, False, -1, 1, -3), (2, False, False, -1, -1, -3)]))
        doublets = sum(b['dim'] for b in bl if b['cas_weak'] != 0) // 4       # complex doublets: real dimension 4 each
        self.assertEqual(doublets % 2, 0)                                      # Witten parity

    def test_anomaly_tensor_all_455_components(self):
        total, nz, grav = T.anomaly_tensor(self.F)
        self.assertEqual((total, nz, grav), (455, 0, 0))

    def test_swap_relations(self):
        self.assertTrue(all(T.s_relations(self.F).values()))

    def test_odd_words_vanish_up_to_length_5(self):
        count, nz = T.odd_words_zero_trace(self.F, 5)
        self.assertEqual((count, nz), (651, 0))
        self.assertEqual(sum((4 ** n - 2 ** n) // 2 for n in range(1, 5)), 155)

    def test_higgs_on_complete_self_adjoint_space(self):
        r = T.higgs_full_space(self.F)
        self.assertEqual((r['dim_sa'], r['dim_higgs'], r['linear_terms_8dim']), (4, 3, 2))
        self.assertFalse(r['ray_self_adjoint'])
        self.assertTrue(r['D0_in_sa'] and r['pairwise_anticommute'] and r['trace_identities'] and r['V_depends_on_rho_only'])
        self.assertEqual(r['squares'], [1, 12, 1, 12])
        f0, f2 = sp.symbols('f0 f2', positive=True)
        self.assertEqual(r['rho_star'], [f2 / f0])
        self.assertEqual(sp.simplify(r['V_min'] + 16 * f2 ** 2 / f0), 0)
        self.assertEqual([int(x) for x in r['s53_ray_P']], [32, 0, 768])
        self.assertEqual([int(x) for x in r['s53_ray_Q']], [32, 0, 1536, 0, 15232])


class SpectralAndNumerical(unittest.TestCase):
    def test_equivariant_index_exact(self):
        for n in (2, 3, 4, 6):
            idx = T.equivariant_index_exact(n)
            self.assertEqual(idx[0], 1)
            self.assertEqual(idx[n - 1], -1)
            self.assertTrue(all(idx[m] == 0 for m in range(1, n - 1)))
            self.assertTrue(all(abs(v) <= 1 for v in idx.values()))
            fix = {j: f for j, f, res in T.lefschetz_numbers(n)}
            self.assertTrue(all(res == 0 for j, f, res in T.lefschetz_numbers(n)))
            self.assertEqual(fix[1], {2: 4, 3: 3, 4: 2, 6: 1}[n])

    def test_radion_stationary_points(self):
        self.assertEqual(T.radion_stationary(4, 0, 19), [])
        self.assertEqual(T.radion_stationary(4, 1, 19), [])
        self.assertEqual(T.radion_stationary(4, 0, -105), [])
        (r, kind, v), = T.radion_stationary(4, -1, 19)
        self.assertEqual(kind, 'min')
        self.assertEqual(sp.nsimplify(r ** 10), sp.Rational(1, 114))
        self.assertTrue(v < 0)
        (r, kind, v), = T.radion_stationary(4, 1, -105)
        self.assertEqual(kind, 'max')
        self.assertEqual(sp.nsimplify(r ** 10), sp.Rational(1, 630))

    def test_torus_rational_enclosure(self):
        lo, hi = T.lambda1_M2_enclosure(8)
        self.assertTrue(Fr(7498, 100) < lo <= hi < Fr(7499, 100))
        self.assertLess(hi - lo, Fr(1, 10 ** 9))
        self.assertAlmostEqual(T.triangular_torus_lambda1_exact_numeric(8) * 64, float(lo), places=8)
        prev = 0
        for M in (8, 16, 32, 64, 128, 256):
            lo, hi = T.lambda1_M2_enclosure(M)
            self.assertGreater(lo, prev)
            self.assertLess(hi, 8 * Fr(PI_HI_SQ_NUM, PI_HI_SQ_DEN))
            prev = lo

    def test_cdt2d_finite_L_insensitivity(self):
        for delta, ref in ((1 / 16, 2.0656), (1 / 64, 4.0316), (1 / 256, 8.0157)):
            a, b = T.cdt2d_mean(delta, 600), T.cdt2d_mean(delta, 1200)
            self.assertLess(abs(a - b), 1e-9)
            self.assertAlmostEqual(a, ref, places=3)
        self.assertAlmostEqual(T.cdt2d_mean(1 / 256, 600) / 16, 0.501, places=3)

    def test_cascade_model(self):
        prod, lo, hi, k, c = T.cascade(3, 1, [Fr(1, 2), 1, 2])
        self.assertEqual((prod, lo, hi), (Fr(1, 15), 1, 3))
        prod, lo, hi, k, c = T.cascade(10, 1, [1, 3, Fr(1, 2)])
        self.assertEqual((prod, lo, hi), (Fr(1, 21), 2, 3))


PI_HI_SQ_NUM, PI_HI_SQ_DEN = (T.PI_HI ** 2).numerator, (T.PI_HI ** 2).denominator


class DerivationGraphRecord(unittest.TestCase):
    """T1298 (RECORD-LEVEL): edges parsed from the Java source, statuses from the canonical JSON record (no hard-coded status vector)."""
    def test_metrics(self):
        N, edges = T.p1_graph_from_source()
        status, g = T.load_graph_statuses()
        self.assertEqual(N, len(status))
        m = T.graph_metrics(N, edges, status)
        self.assertTrue(m['acyclic'])
        self.assertEqual((m['edges'], m['longest'], m['counts'], len(m['cut']), m['unresolved_ancestors'], m['nogo_ancestors']), (50, 10, [7, 12, 0, 7, 4], 6, 22, 7))
        self.assertEqual(sorted(set(tuple(e) for e in g['edges'])), sorted(set(edges)))
        rec = g['metrics']
        self.assertEqual((rec['nodes'], rec['edges'], rec['longest_chain'], rec['min_unresolved_vertex_cut'], rec['unresolved_ancestors_of_sink']), (30, 50, 10, 6, 22))
        # the Java cut recorded in the JSON is a valid cut
        cut = set(rec['cut_nodes'])
        self.assertEqual(len(cut), 6)
        adj = {v: [w for u, w in edges if u == v] for v in range(N)}
        indeg = {v: sum(1 for u, w in edges if w == v) for v in range(N)}
        seen, st = set(), [v for v in range(N) if indeg[v] == 0 and v not in cut]
        while st:
            x = st.pop()
            self.assertNotEqual(x, 21)
            if x in seen:
                continue
            seen.add(x)
            st.extend(w for w in adj[x] if w not in cut)


if __name__ == '__main__':
    unittest.main()
