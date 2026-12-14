"""Session 55 (T1301-T1330) independent controls; see task1301_plus_controls.py for the independence level of each check."""
import unittest

import sympy as sp

import task1301_plus_controls as T


class SphereEmbeddingInAngles(unittest.TestCase):
    """T1304 / T1305 (FULL: hyperspherical angles, symbolic; Java uses stereographic rational jets)."""
    @classmethod
    def setUpClass(cls):
        cls.g = {D: T.sphere_geometry(D) for D in (2, 3)}

    def test_intrinsic_curvature(self):
        R = sp.Symbol('R', positive=True)
        for D, r in self.g.items():
            self.assertEqual(sp.simplify(r['scal'] - D * (D - 1) / R ** 2), 0)
            self.assertTrue(r['ricci_einstein'])
        self.assertEqual(sp.simplify(self.g[3]['total_volume'] - 2 * sp.pi ** 2 * R ** 3), 0)

    def test_extrinsic_and_gauss_codazzi(self):
        R = sp.Symbol('R', positive=True)
        for D, r in self.g.items():
            self.assertTrue(r['normal_unit'] and r['normal_orthogonal'] and r['K_equals_h_over_R'] and r['shape_operator_identity_over_R'])
            self.assertEqual(sp.simplify(r['mean_curvature'] - D / R), 0)
            self.assertTrue(r['gauss'] and r['codazzi'] and r['contracted_gauss'])

    def test_normal_reversal(self):
        R = sp.Symbol('R', positive=True)
        for D, r in self.g.items():
            self.assertEqual(sp.simplify(r['mean_curvature_reversed'] + D / R), 0)
            self.assertTrue(r['gauss_reversed_normal'] and r['codazzi_reversed'])


class FlatLimitAndDeformations(unittest.TestCase):
    """T1306 / T1307 (FULL: sympy series; S^2 first variation in polar coordinates)."""
    def test_flat_limit_series(self):
        r = T.flat_limit(3)
        self.assertEqual(r['area'][:3], [1, sp.Rational(-1, 3), sp.Rational(2, 45)])
        self.assertEqual(r['volume'][:3], [1, sp.Rational(-1, 5), sp.Rational(2, 105)])
        self.assertEqual(r['volume'][1], r['gray'])
        self.assertEqual(r['rnc'], sp.Rational(-1, 3))
        for D in (2, 4, 5):
            f = T.flat_limit(D, 2)
            self.assertEqual(f['volume'][1], f['gray'])

    def test_first_variation_s2(self):
        for l in range(4):
            ok, s1 = T.deformation_s2(l)
            self.assertTrue(ok, (l, s1))
        self.assertEqual(T.deformation_s2(1)[1], 0)      # l = 1: translation, no first-order intrinsic change


class TopologyByOwnSmithForm(unittest.TestCase):
    """T1308 / T1320 (FULL: own integer Smith normal form)."""
    def test_spheres(self):
        for D in range(1, 5):
            H = T.simplex_boundary_sphere(D)
            self.assertEqual([h[0] for h in H], [1] + [0] * (D - 1) + [1])
            self.assertTrue(all(not h[1] for h in H))
        H3 = T.simplex_boundary_sphere(3)
        self.assertEqual(H3[2][0], 0)                      # H^2(S^3) = free(H_2) + tors(H_1) = 0
        self.assertEqual(T.z2_h1_dim(H3), 0)               # unique spin structure, no Z_2 (S) twist

    def test_lens(self):
        for p in range(1, 7):
            H = T.lens_homology(p)
            self.assertEqual(H[1], (0, [p] if p > 1 else []))
            self.assertEqual(H[3][0], 1)
            self.assertEqual(T.z2_h1_dim(H), 1 if p % 2 == 0 else 0)


class ClosedFlrwAndBranes(unittest.TestCase):
    """T1303 / T1309 / T1310 (FULL: Einstein tensor in (t, chi, theta, phi); Euler-Lagrange for the brane)."""
    def test_friedmann_k1(self):
        r = T.closed_flrw()
        t = sp.Symbol('t', real=True)
        a = sp.Function('a')(t)
        self.assertEqual(sp.simplify(r['G_tt'] - 3 * (sp.diff(a, t) ** 2 + 1) / a ** 2), 0)
        self.assertEqual(sp.simplify(r['G_ss_over_g'] + (2 * sp.diff(a, t, 2) / a + sp.diff(a, t) ** 2 / a ** 2 + 1 / a ** 2)), 0)
        self.assertTrue(r['G_ti_zero'] and r['isotropic'] and r['bianchi_continuity'] and r['lorentzian_constraint'])
        a0 = sp.Symbol('a0', positive=True)
        self.assertEqual(sp.simplify(r['static_growth_rate2'] - 1 / a0 ** 2), 0)

    def test_minkowski_embedding_minisuperspace_casimir(self):
        r = T.flrw_extras()
        self.assertTrue(r['minkowski_embedding'] and r['comoving_geodesic'] and r['minisuperspace'])
        self.assertEqual(r['casimir_coefficient'], sp.Rational(1, 240))

    def test_nambu_goto(self):
        r = T.nambu_goto_s3()
        self.assertTrue(r['energy_conserved'] and r['friedmann_like'])


class RvmOnClosedHypersurface(unittest.TestCase):
    """T1311 / T1329 (FULL: symbolic substitution)."""
    def test_backgrounds(self):
        okA, A = T.rvm_background('A')
        okB, B = T.rvm_background('B')
        self.assertTrue(okA and okB)
        k, w, nu = sp.symbols('k w nu')
        self.assertEqual(sp.simplify(B + k), 0)
        self.assertEqual(sp.simplify(A.subs(nu, 0) + k), 0)
        self.assertEqual(sp.simplify(-A.subs(w, 0) / k - 1 / (1 - 3 * nu)), 0)
        self.assertEqual(sp.simplify(-A.subs(w, sp.Rational(1, 3)) / k - 1 / (1 - 2 * nu)), 0)
        self.assertTrue(T.rvm_hdot_derivation())


class IsometriesHarmonicsDirac(unittest.TestCase):
    """T1315 / T1317 / T1318 / T1319 / T1325 (FULL: own quaternions, harmonic kernels, explicit sigma.J)."""
    def test_so4(self):
        r = T.so4_certificate()
        self.assertTrue(all(r[k] for k in ('antisymmetric', 'L_R_commute', 'L_brackets', 'R_brackets', 'tangent')))
        self.assertEqual(r['dim'], 6)
        self.assertEqual([T.isometry_dim_left_invariant(l) for l in ([1, 1, 1], [1, 1, 2], [1, 3, 2])], [6, 4, 3])

    def test_harmonic_degeneracies(self):
        from math import comb
        for n in (2, 3, 4):
            for l in range(5):
                self.assertEqual(T.harmonic_dimension(n + 1, l), comb(n + l, n) - (comb(n + l - 2, n) if l >= 2 else 0))

    def test_moments(self):
        self.assertEqual(T.sphere_moments(2), (sp.Rational(1, 3), 0, sp.Rational(1, 5)))
        self.assertEqual(T.sphere_moments(3), (sp.Rational(1, 4), 0, sp.Rational(1, 8)))

    def test_dirac_s3(self):
        spec = T.dirac_s3_spectrum(1, 5)
        for k in range(4):
            lam = sp.Rational(2 * k + 3, 2)
            self.assertEqual(spec[lam], (k + 1) * (k + 2))
            self.assertEqual(spec[-lam], (k + 1) * (k + 2))
        self.assertNotIn(0, spec)
        self.assertGreater(sp.Rational(9, 4) - sp.Rational(6, 4), 0)    # lambda_min^2 - Scal/4 > 0 (unit radius)

    def test_isotropy(self):
        r = T.isotropy((1, 0, 0, 0), (0, 1, 0, 0), (0, 0, 1, 0))
        self.assertEqual((r['dim'], r['rank_L'], r['rank_R'], r['premise_b_solutions']), (3, 3, 3, 2))
        r = T.isotropy((1, 2, -1, 3), (0, 1, 0, 0), (0, 0, 2, 0))
        self.assertEqual((r['dim'], r['premise_b_solutions']), (3, 0))


class HopfFluxRadion(unittest.TestCase):
    """T1313 / T1321 / T1312 / T1328 (FULL: Euler angles; sympy solve)."""
    def test_hopf(self):
        r = T.hopf_euler()
        R = sp.Symbol('R', positive=True)
        self.assertEqual(sp.simplify(r['scal'] - 6 / R ** 2), 0)
        self.assertEqual(sp.simplify(r['xi2'] - R ** 2), 0)
        self.assertEqual(sp.simplify(r['F2'] - 4 / R ** 4), 0)
        self.assertEqual(sp.simplify(r['K_base'] - 4 / R ** 2), 0)
        self.assertEqual(abs(r['c1']), 1)
        self.assertEqual(r['iF'], [0, 0, 0])
        for m in (1, 2, 3):
            lv = T.monopole_dirac_levels(m)
            self.assertEqual(lv[0], (0, m))

    def test_flux_radion(self):
        r = T.flux_radion(2, 1, sp.Rational(1, 8), 1)
        self.assertEqual((r['critical'], r['V2'], r['Vstar']), ([4], sp.Rational(1, 4), -1))
        self.assertEqual(T.flux_radion(3, 3, 0, 5)['critical'], [])


class ProductGeometryOperators(unittest.TestCase):
    """T1323 / T1326 / T1327 (OPERATOR-LEVEL: Session 54 operator fixture; tensor products built here)."""
    @classmethod
    def setUpClass(cls):
        cls.F = T.load_fixture()

    def test_op20_product_words(self):
        r = T.op20_product(self.F)
        self.assertEqual((r['odd_words'], r['nonzero_traces']), (330, 0))
        self.assertTrue(r['S1_commutes'] and r['S1_anticommutes_T'] and r['square'])
        self.assertTrue(T.kron_trace_identity())

    def test_higgs_product(self):
        r = T.higgs_product(self.F)
        f0, f2, R = sp.symbols('f0 f2 R', positive=True)
        self.assertEqual(r['dim_sa'], 4)
        self.assertTrue(r['product_square'])
        self.assertEqual(sp.simplify(r['a4_linear'] - 1 / (2 * R ** 2)), 0)
        self.assertEqual(sp.simplify(r['rho_star'] - (f2 / f0 - 1 / (2 * R ** 2))), 0)
        self.assertEqual(sp.simplify(r['critical_R2'] - f0 / (2 * f2)), 0)


class HspDependencyGraph(unittest.TestCase):
    """T1330: the Session 55 HSP proof-dependency graph is acyclic and its metrics match the record."""
    def test_graph(self):
        m = T.hsp_graph_metrics()
        self.assertTrue(m['acyclic'])
        self.assertEqual((m['nodes'], m['edges']), (31, 63))
        self.assertEqual(m['status_counts'].get('PROVEN_AND_IMPLEMENTED'), 13)


if __name__ == '__main__':
    unittest.main()
