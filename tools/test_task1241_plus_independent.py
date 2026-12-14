"""Session 53 (T1241-T1270) independent controls: recomputes Java certificates by different routes (see task1241_plus_controls)."""
import cmath
import os
import sys
import unittest
from fractions import Fraction as Fr

import sympy as sp

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import task1241_plus_controls as C  # noqa: E402

A = C.ALPHA


class Task1241PlusIndependentTest(unittest.TestCase):

    def test_t1245_closed_forms_match_java(self):
        java = {(1, Fr(3, 4)): (Fr(9, 16), -18), (2, Fr(3, 4)): (1, -12), (3, Fr(3, 4)): (None, Fr(-16, 3)), (4, Fr(3, 4)): (Fr(9, 16), Fr(-9, 8)),
                (1, Fr(5, 8)): (Fr(1, 2), -16), (2, Fr(1)): (Fr(19, 16), Fr(-57, 4))}
        forms = {k: C.simplex_closed_form(k) for k in range(1, 5)}
        for (k, al), (D, g) in java.items():
            Dk, gk = forms[k]
            if D is not None:
                self.assertEqual(sp.Rational(Dk.subs(A, sp.Rational(al.numerator, al.denominator))), sp.Rational(D))
            self.assertEqual(sp.Rational(gk.subs(A, sp.Rational(al.numerator, al.denominator))), sp.Rational(g))

    def test_t1246_square_class_of_gamma_over_D_is_alpha_independent(self):
        # -gamma / D is a constant per type (32, 12, 16/3, 1/2): its square class (2, 3, 3, 2) never equals 1, for every alpha
        for k, cls in zip(range(1, 5), (2, 3, 3, 2)):
            D, g = C.simplex_closed_form(k)
            ratio = sp.simplify(-g / D)
            self.assertTrue(ratio.is_Rational)
            self.assertEqual(C.square_free(Fr(int(ratio.p), int(ratio.q))), cls)

    def test_t1244_intersection_by_block_kernel(self):
        e = [sp.Matrix([1 if i == k else 0 for i in range(4)]) for k in range(4)]
        self.assertEqual(C.intersect_dim([e[0], e[1], e[2]], [e[1] + e[3], e[2], e[0] + e[3]]), 2)
        self.assertEqual(C.intersect_dim([e[0], e[1]], [e[2], e[3]]), 0)
        self.assertEqual(C.intersect_dim([e[2], e[1], e[0]], [e[0] + e[3], e[2], e[1] + e[3]]), 2)    # basis order
        # Grassmann formula on a random-looking rational example
        B1 = [sp.Matrix([1, 2, 0, 1, 3]), sp.Matrix([0, 1, 1, 0, 2]), sp.Matrix([2, 0, 1, 1, 0])]
        B2 = [B1[0] + 2 * B1[1], sp.Matrix([0, 0, 0, 1, 1]), sp.Matrix([1, 1, 1, 1, 1])]
        tot = sp.Matrix.hstack(*(B1 + B2)).rank()
        self.assertEqual(C.intersect_dim(B1, B2), 3 + sp.Matrix.hstack(*B2).rank() - tot)

    def test_t1251_eta(self):
        self.assertEqual(C.circle_eta(Fr(1, 3)), Fr(1, 3))
        self.assertEqual(C.circle_eta(Fr(2, 3)), Fr(-1, 3))     # reversed orientation: eta changes sign
        self.assertEqual(C.circle_eta(0), 0)

    def test_t1259_equivariant_index(self):
        for n in (2, 3, 4, 6):
            vals = []
            for m in range(n):
                coh, ab = C.equivariant_index(n, m)
                self.assertAlmostEqual(ab.real, coh, places=9)
                self.assertAlmostEqual(ab.imag, 0, places=9)
                vals.append(coh)
            self.assertLessEqual(max(abs(v) for v in vals), 1)
            self.assertEqual(sum(vals), 0)
            g = C.LATTICE[n]
            self.assertEqual((1 - g[0][0]) * (1 - g[1][1]) - g[0][1] * g[1][0], {2: 4, 3: 3, 4: 2, 6: 1}[n])

    def test_t1255_bianchi_and_freezing_for_several_n(self):
        for n in (2, 3, 4):
            (G00, Gii, Gff), (H, Hf, dH, dHf) = C.einstein_static_fibre(n)
            st = {Hf: 0, dHf: 0, dH: 0}
            self.assertEqual(sp.simplify(G00.subs(st) + sp.Rational(n * (n - 1), 2) * H ** 2), 0)   # mixed G^0_0 = -rho convention
            self.assertEqual(sp.simplify(Gff.subs(st) + sp.Rational(n * (n + 1), 2) * H ** 2), 0)
            self.assertEqual(sp.simplify(Gii.subs(st) + sp.Rational(n * (n - 1), 2) * H ** 2), 0)
        Ls, rho, H2 = C.freezing(3, 1, -6, 1)
        self.assertEqual((Ls, rho, H2), (-6, -5, Fr(-5, 3)))
        Ls, rho, H2 = C.freezing(3, 1, 1, -1)
        self.assertEqual((Ls, rho, H2), (6, 5, Fr(5, 3)))

    def test_t1257_cascade(self):
        self.assertEqual(C.cascade(3, 1, [Fr(1, 2), 1, 2]), (Fr(1, 15), 1, 3, 3, Fr(1, 5)))
        self.assertEqual(C.cascade(10, 1, [1, 3, Fr(1, 2)]), (Fr(1, 21), 2, 3, 2, Fr(10, 21)))

    def test_t1258_omega(self):
        J = sp.Matrix([[0, -12], [1, 0]])       # J^2 = -12 on Q^2 (companion form)
        W = (-sp.eye(2) + J / 2) / 2
        self.assertEqual(W ** 3, sp.eye(2))
        self.assertNotEqual(W, sp.eye(2))
        self.assertEqual(sp.factor(W.charpoly().as_expr()), sp.symbols('lambda') ** 2 + sp.symbols('lambda') + 1)

    def test_t1263_regular_torus(self):
        V, E, F, b0, b1, b2 = C.torus_betti(8, 8)
        self.assertEqual((V, E, F, b0, b1, b2), (64, 192, 128, 1, 2, 1))
        l1, w = C.torus_lambda1(8, 8)
        self.assertAlmostEqual(l1, 4 - 2 * 2 ** 0.5, places=9)      # 4 (1 - cos(pi / 4))
        l1b, _ = C.torus_lambda1(12, 12)
        self.assertAlmostEqual(l1b * 144, 4 * 144 * (1 - cmath.cos(2 * cmath.pi / 12).real), places=7)

    def test_t1262_cdt2d(self):
        m = [C.cdt2d_mean(0.5 - (1 / 16) / 4 ** i, 600) for i in range(3)]
        self.assertAlmostEqual(m[0], 2.0656, places=3)
        self.assertAlmostEqual(m[2] * (1 / 256) ** 0.5, 0.5, places=2)
        self.assertTrue(m[0] < m[1] < m[2])

    def test_t1267_t1269_spectrum_sums(self):
        self.assertEqual(C.anomaly_sums(C.SPECTRUM_31), (0, 0, 0, 0))
        T3, T2, b3, b2 = C.beta_one_loop(C.SPECTRUM_31)
        self.assertEqual((T3, T2, b3, b2), (2, 2, Fr(-29, 3), Fr(-35, 6)))

    def test_t1242_t1270_cut(self):
        edges = C.p1_edges_from_source()
        self.assertEqual(len(edges), 48)
        st = [0, 0, 3, 0, 0, 1, 4, 1, 0, 4, 1, 1, 0, 1, 1, 1, 3, 3, 1, 4, 1, 1, 0, 1, 3, 3, 4, 3, 4]
        k, sols = C.min_vertex_cut(29, edges, st, max_size=6)
        self.assertEqual(k, 6)
        self.assertIn({6, 13, 14, 16, 19, 20}, sols)


if __name__ == '__main__':
    unittest.main()
