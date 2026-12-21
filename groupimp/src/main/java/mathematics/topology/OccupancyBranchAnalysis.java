package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 97 Block B builder (T7574-T7589, Rule 147): occupancy tensors on an explicit branch and chi reading. The Weyl summand of U_a (CCDR §3.7.2, Q-3.7.2a:
 * "U_a = ∫ [ρ_matter + (c_W/G_k) W_k] · ω_a d^k x") is sign-indefinite (C^2 = 8(|E|^2 - |B|^2) in k = 4, see {@link WeylFrameDecomposition}); the matter summand is a weighted second
 * moment (PSD for non-negative weights; positivity of rho_matter is not a source-stated energy condition). Data are given in the common eigenframe (diagonal entries) and checked
 * in a rotated frame R U R^T with an exact Cayley rotation.
 */
public final class OccupancyBranchAnalysis {
    private OccupancyBranchAnalysis() {}
    static Rational q(long a) { return Rational.of(a); }
    static int[] arg(Rational[] v, boolean min, boolean abs) { Rational b = null; for (Rational x : v) { Rational y = abs && x.signum() < 0 ? x.negate() : x; if (b == null || (min ? y.compareTo(b) < 0 : y.compareTo(b) > 0)) b = y; }
        List<Integer> o = new ArrayList<>(); for (int i = 0; i < v.length; i++) { Rational y = abs && v[i].signum() < 0 ? v[i].negate() : v[i]; if (y.equals(b)) o.add(i); } return o.stream().mapToInt(Integer::intValue).toArray(); }
    static int[] negative(Rational[] v) { List<Integer> o = new ArrayList<>(); for (int i = 0; i < v.length; i++) if (v[i].signum() < 0) o.add(i); return o.stream().mapToInt(Integer::intValue).toArray(); }
    public static OccupancyTensorResult analyse(OccupancyBranch b, ChiReading reading, Rational[] matter, Rational[] weyl) {
        int n = matter.length; if (n < 2 || weyl.length != n) throw MathFailure.invalid("occupancy: matter and Weyl diagonal data of equal length n >= 2");
        for (Rational x : matter) if (x.signum() < 0) throw MathFailure.invalid("matter second moments are non-negative (weighted second moment of a non-negative weight)");
        Rational[] w = new Rational[n]; Rational[] t = new Rational[n];
        for (int i = 0; i < n; i++) { switch (b) { case SOURCE_FAITHFUL: case SIGNED: w[i] = weyl[i]; break; default: w[i] = weyl[i].signum() < 0 ? weyl[i].negate() : weyl[i]; } t[i] = matter[i].add(w[i]); }
        Rational[][] u = ExactAlgebra.diag(t); int[] in = ExactAlgebra.inertia(u);
        Rational[][] rot = ExactAlgebra.cayley(ExactAlgebra.skew(n, 1, -2, 1, 3, -1)); Rational[][] ur = ExactAlgebra.mul(ExactAlgebra.mul(rot, u), ExactAlgebra.tr(rot));
        boolean fc = Arrays.equals(ExactAlgebra.inertia(ur), in) && Arrays.equals(ExactAlgebra.charpoly(ur), ExactAlgebra.charpoly(u)) && ExactAlgebra.symmetric(ur);
        // equivariance: every selector is spectral, so the selected lines of R U R^T are R e_i: check (R U R^T)(R e_i) = t_i R e_i for every i
        boolean eq = true; for (int i = 0; i < n; i++) { Rational[][] v = ExactAlgebra.cols(rot, i), l = ExactAlgebra.mul(ur, v); for (int r = 0; r < n; r++) eq &= l[r][0].equals(t[i].multiply(v[r][0])); }
        int[] amin = arg(t, true, false), amax = arg(t, false, false), neg = negative(t), aabs = arg(t, true, true); boolean rev = !Arrays.equals(arg(matter, true, false), amin);
        boolean[] mom = momentFixture();
        List<String> as = new ArrayList<>(); List<String> qs = new ArrayList<>(Arrays.asList("Q-1.1c", "Q-3.7.2a"));
        DerivationProvenance pv;
        if (b == OccupancyBranch.SOURCE_FAITHFUL) { pv = DerivationProvenance.SOURCE_CONDITIONAL; as.add("U_a as written (Q-3.7.2a); averaging domain, origin, normalisation and transformation law are NOT stated in the source: the diagonal data are supplied (FIXTURE)"); }
        else if (b == OccupancyBranch.SIGNED) { pv = DerivationProvenance.SOURCE_CONDITIONAL; as.add("source U_a with the signed Weyl summand (Q-3.7.2a) in the e_0 frame of Q-3.7.1"); }
        else { pv = DerivationProvenance.PREMISE_SUPPLIED; as.add("positive replacement |W| of the Weyl summand: no source definition (premise)"); }
        as.add("chi reading " + reading.name());
        String st = (b == OccupancyBranch.SIGNED ? (in[1] > 0 ? "OCCUPANCY_SIGN_INDEFINITE" : "OCCUPANCY_PSD_ON_INPUT") : b == OccupancyBranch.SOURCE_FAITHFUL ? "SOURCE_SPECIFICATION_INCOMPLETE" : "OCCUPANCY_PSD_BY_PREMISE")
                + "[" + b + ", " + reading + ": inertia " + Arrays.toString(in) + "; selectors argmin " + Arrays.toString(amin) + ", argmax " + Arrays.toString(amax) + ", E_<0 " + Arrays.toString(neg) + ", argmin|.| " + Arrays.toString(aabs)
                + "; matter argmin reversed " + rev + "]";
        return new OccupancyTensorResult("fold-occupancy-branch", pv, st, as, qs, b, reading, matter.clone(), w, t, in, fc, eq, amin, amax, neg, aabs, rev, mom[0], mom[1], mom[2]); }
    /** point-mass fixture in R^2: A = {(0,0) w1, (2,0) w1}, B = {(0,3) w2}: parallel axis, union additivity of uncentred moments, non-additivity of centred moments. */
    static boolean[] momentFixture() {
        Rational[][] ptsA = {{q(0), q(0)}, {q(2), q(0)}}, ptsB = {{q(0), q(3)}}; Rational[] wa = {q(1), q(1)}, wb = {q(2)}; Rational[] o = {q(1), q(1)};
        Rational[][] mA = moment(ptsA, wa, o), mB = moment(ptsB, wb, o); Rational[][] all = {ptsA[0], ptsA[1], ptsB[0]}; Rational[] wall = {q(1), q(1), q(2)};
        boolean unc = ExactAlgebra.eq(moment(all, wall, o), ExactAlgebra.add(mA, mB));
        Rational[] cA = centroid(ptsA, wa), cB = centroid(ptsB, wb), cAll = centroid(all, wall);
        boolean cen = ExactAlgebra.eq(moment(all, wall, cAll), ExactAlgebra.add(moment(ptsA, wa, cA), moment(ptsB, wb, cB)));
        Rational wt = q(4); Rational[][] mc = moment(all, wall, cAll); Rational[][] par = ExactAlgebra.zero(2, 2); for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) par[i][j] = mc[i][j].add(wt.multiply(cAll[i].subtract(o[i])).multiply(cAll[j].subtract(o[j])));
        boolean pa = ExactAlgebra.eq(par, moment(all, wall, o)); return new boolean[]{pa, unc, cen}; }
    static Rational[][] moment(Rational[][] pts, Rational[] w, Rational[] o) { int d = o.length; Rational[][] m = ExactAlgebra.zero(d, d); for (int p = 0; p < pts.length; p++) for (int i = 0; i < d; i++) for (int j = 0; j < d; j++)
        m[i][j] = m[i][j].add(w[p].multiply(pts[p][i].subtract(o[i])).multiply(pts[p][j].subtract(o[j]))); return m; }
    static Rational[] centroid(Rational[][] pts, Rational[] w) { int d = pts[0].length; Rational[] c = new Rational[d]; Rational s = Rational.ZERO; for (Rational x : w) s = s.add(x); for (int i = 0; i < d; i++) { Rational t = Rational.ZERO; for (int p = 0; p < pts.length; p++) t = t.add(w[p].multiply(pts[p][i])); c[i] = t.divide(s); } return c; }
}
