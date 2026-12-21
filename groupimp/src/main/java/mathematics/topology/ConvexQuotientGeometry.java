package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 97 Block D builder (T7624-T7630): rank-q quotients of convex regions.
 * Box: {@link CCDRBoxFoldGeometry#rankQQuotient}. Zonotope Z = sum [0, g_i] in R^n: vol_d = sum_{|I| = d} |det g_I|, boundary measure 2 sum_{|J| = d - 1} sqrt(Gram(g_J)); the post region
 * of the quotient by the coordinate subspace W = span{e_a : a in S} is the projected zonotope (generators with the S coordinates dropped); a general (non-zonotope) polytope is NOT implemented.
 * Ellipsoid E = {x : x^T A^{-1} x <= 1}: the projection onto W-perp (orthonormal basis U, [U W] orthogonal) is the ellipsoid of U^T A U and det(U^T A U) = det A det(W^T A^{-1} W)
 * (Jacobi complementary minor); its boundary measure is not exact (elliptic integrals: UNAVAILABLE_EXACT).
 */
public final class ConvexQuotientGeometry {
    private ConvexQuotientGeometry() {}
    static Rational q(long a) { return Rational.of(a); }
    static final List<String> QS = Arrays.asList("Q-3.7.1", "Q-3.7.2");
    public static QuotientLawResult box(Rational[] l, int[] s) {
        Rational[] r = CCDRBoxFoldGeometry.rankQQuotient(l, s);
        String st = "QUOTIENT_LAW_DERIVED[box, q = " + s.length + ": A_pre / A_post = prod_S l_a * sum(1/l) / sum_{not S}(1/l) = " + r[2] + "]";
        return new QuotientLawResult("fold-quotient-rank-q", DerivationProvenance.DERIVED, st, Collections.emptyList(), QS, QuotientLawResult.Shape.BOX, l.length, s.length, s.clone(), r[4], r[5], r[0], r[1], r[2], true, r[2].equals(r[3]), true, new Rational[0], new Rational[0]); }
    static void subsets(int m, int k, int start, int[] cur, int pos, List<int[]> out) { if (pos == k) { out.add(cur.clone()); return; } for (int i = start; i < m; i++) { cur[pos] = i; subsets(m, k, i + 1, cur, pos + 1, out); } }
    static List<int[]> subsets(int m, int k) { List<int[]> o = new ArrayList<>(); subsets(m, k, 0, new int[k], 0, o); return o; }
    static Rational volume(Rational[][] g, int d) { Rational v = Rational.ZERO; for (int[] I : subsets(g.length, d)) { Rational[][] m = new Rational[d][d]; for (int x = 0; x < d; x++) m[x] = g[I[x]]; Rational dt = ExactAlgebra.det(m); v = v.add(dt.signum() < 0 ? dt.negate() : dt); } return v; }
    static Rational[] radicands(Rational[][] g, int d) { List<Rational> o = new ArrayList<>(); for (int[] J : subsets(g.length, d - 1)) { Rational[][] m = new Rational[d - 1][]; for (int x = 0; x < d - 1; x++) m[x] = g[J[x]];
            Rational gr = ExactAlgebra.det(ExactAlgebra.mul(m, ExactAlgebra.tr(m))); if (gr.signum() != 0) o.add(gr); } return o.toArray(new Rational[0]); }
    static Rational sqrtExact(Rational x) { BigInteger a = x.numerator().sqrt(), b = x.denominator().sqrt(); if (a.multiply(a).equals(x.numerator()) && b.multiply(b).equals(x.denominator())) return Rational.of(a).divide(Rational.of(b)); return null; }
    static Rational area(Rational[] rad) { Rational s = Rational.ZERO; for (Rational r : rad) { Rational t = sqrtExact(r); if (t == null) return null; s = s.add(t); } return s.multiply(q(2)); }
    public static QuotientLawResult zonotope(Rational[][] gens, int[] s) {
        int n = gens[0].length, q = s.length; if (q < 1 || q > n - 1) throw MathFailure.invalid("zonotope quotient: 1 <= q <= n - 1"); if (gens.length < n) throw MathFailure.invalid("zonotope: at least n generators (full-dimensional)");
        boolean[] in = new boolean[n]; for (int a : s) in[a] = true; Rational[][] pg = new Rational[gens.length][n - q]; for (int i = 0; i < gens.length; i++) { int c = 0; for (int a = 0; a < n; a++) if (!in[a]) pg[i][c++] = gens[i][a]; }
        Rational v = volume(gens, n), vp = volume(pg, n - q); if (v.signum() == 0) throw MathFailure.invalid("zonotope: generators must span R^n");
        Rational[] rp = radicands(gens, n), rpp = n - q >= 2 ? radicands(pg, n - q) : new Rational[0]; Rational ap = area(rp), app = n - q >= 2 ? area(rpp) : q(2); boolean exact = ap != null && app != null && app.signum() > 0;
        Rational ar = exact ? ap.divide(app) : null;
        // box regression: axis-aligned generators l_i e_i reproduce the box formula
        boolean axis = gens.length == n; for (int i = 0; i < gens.length && axis; i++) for (int a = 0; a < n; a++) axis &= (a == i) == (gens[i][a].signum() != 0);
        boolean closed = true; if (axis) { Rational[] l = new Rational[n]; for (int i = 0; i < n; i++) l[i] = gens[i][i].signum() < 0 ? gens[i][i].negate() : gens[i][i]; closed = exact && CCDRBoxFoldGeometry.rankQQuotient(l, s)[2].equals(ar); }
        String st = exact ? "QUOTIENT_LAW_DERIVED[zonotope, q = " + q + ": exact area ratio " + ar + (axis ? " (box regression " + closed + ")" : "") + "]" : "QUOTIENT_LAW_VOLUME_ONLY[zonotope, q = " + q + ": volumes exact (" + v + ", " + vp + "); boundary measure is 2 sum sqrt(radicand) with non-square radicands: UNAVAILABLE_EXACT]";
        return new QuotientLawResult("fold-polytope-quotient", DerivationProvenance.DERIVED, st, Collections.emptyList(), QS, QuotientLawResult.Shape.ZONOTOPE, n, q, s.clone(), v, vp, ap, app, ar, exact, closed, true, rp, rpp); }
    public static QuotientLawResult ellipsoid(Rational[][] a, Rational[][] orth, int q) {
        int n = a.length; if (q < 1 || q > n - 1) throw MathFailure.invalid("ellipsoid quotient: 1 <= q <= n - 1"); if (!ExactAlgebra.symmetric(a)) throw MathFailure.invalid("ellipsoid: symmetric A");
        if (!ExactAlgebra.eq(ExactAlgebra.mul(ExactAlgebra.tr(orth), orth), ExactAlgebra.id(n))) throw MathFailure.invalid("ellipsoid: orthogonal basis matrix required");
        int[] ws = new int[q], us = new int[n - q]; for (int i = 0; i < q; i++) ws[i] = i; for (int i = 0; i < n - q; i++) us[i] = q + i; Rational[][] w = ExactAlgebra.cols(orth, ws), u = ExactAlgebra.cols(orth, us);
        Rational da = ExactAlgebra.det(a); if (da.signum() <= 0) throw MathFailure.invalid("ellipsoid: A positive definite"); Rational dp = ExactAlgebra.det(ExactAlgebra.mul(ExactAlgebra.mul(ExactAlgebra.tr(u), a), u));
        Rational jac = da.multiply(ExactAlgebra.det(ExactAlgebra.mul(ExactAlgebra.mul(ExactAlgebra.tr(w), ExactAlgebra.inv(a)), w))); boolean det = dp.equals(jac);
        String st = "QUOTIENT_LAW_VOLUME_ONLY[ellipsoid, q = " + q + ": det(U^T A U) = det A det(W^T A^-1 W) = " + dp + " (" + det + "); boundary measure UNAVAILABLE_EXACT; boundary depends on the full projected spectrum (strict isoperimetric inequality: equal projected volume, different spectra give different boundary measures)]";
        return new QuotientLawResult("fold-ellipsoid-projection-q", DerivationProvenance.DERIVED, st, Collections.emptyList(), QS, QuotientLawResult.Shape.ELLIPSOID, n, q, ws, da, dp, null, null, null, false, true, det, new Rational[0], new Rational[0]); }
}
