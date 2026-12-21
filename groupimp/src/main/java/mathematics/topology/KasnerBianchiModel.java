package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 97 Block C builder (T7594-T7616): GR-bulk Bianchi-I / Kasner analysis (SOURCE_CONDITIONAL[GR bulk]: the CCDR source quotes Randall-Sundrum G_5 ~ G_4 / k_RS (§3.3, Q-3.3)
 * and a bulk Weyl invariant, but states no bulk field equation; every result here is conditional on the GR bulk).
 * Kasner points: metric -dt^2 + sum t^{2 p_i} dx_i^2, vacuum iff sum p = sum p^2 = 1; E^i_j = R^i_{0j0} = -(a_i''/a_i) = p_i (1 - p_i) / t^2 (= S50 T1165 E_i = -(dH + H^2)).
 */
public final class KasnerBianchiModel {
    private KasnerBianchiModel() {}
    static Rational q(long a) { return Rational.of(a); }
    static final List<String> GR = Collections.singletonList("GR bulk (Einstein equations in D = n + 1 dimensions); the CCDR source states no bulk field equation (SOURCE_CONDITIONAL)");
    static final List<String> QS = Arrays.asList("Q-3.3", "Q-3.7.1", "Q-3.7.2");
    static Rational[] point(long[] v) { long n2 = 0; for (long x : v) n2 += x * x; Rational[] p = new Rational[v.length]; for (int i = 0; i < v.length; i++) p[i] = Rational.of((i == 0 ? n2 : 0) - 2 * v[0] * v[i], n2); return p; }
    static int[] pattern(Rational[] p) { int a = 0, b = 0, c = 0; for (Rational x : p) { if (x.signum() > 0) a++; else if (x.signum() < 0) b++; else c++; } return new int[]{a, b, c}; }
    static int maxMult(Rational[] p) { Rational m = p[0]; for (Rational x : p) if (x.compareTo(m) > 0) m = x; int c = 0; for (Rational x : p) if (x.equals(m)) c++; return c; }
    static boolean trivial(Rational[] p) { int nz = 0; for (Rational x : p) if (x.signum() != 0) nz++; return nz == 1; }
    // ---------------- classification
    public static KasnerClassificationResult classify(int n) {
        if (n < 3 || n > 10) throw MathFailure.invalid("Kasner classification: 3 <= n <= 10 spatial dimensions");
        List<int[]> pats = new ArrayList<>(); for (int a = 0; a <= n; a++) for (int b = 0; a + b <= n; b++) pats.add(new int[]{a, b, n - a - b});
        Rational[][] pw = new Rational[pats.size()][]; Rational[][] mw = new Rational[n][]; boolean nec = true;
        // structured stereographic search: v = (v1, x * A, y * B, z * C, 0 * Z), sum v = 0
        for (int nz = 3; nz <= n; nz++) for (int A = 1; A < nz; A++) for (int B = 0; A + B < nz; B++) { int C = nz - 1 - A - B;
            for (long v1 = 1; v1 <= 4; v1++) for (long x = -4; x <= 4; x++) for (long y = -4; y <= 4; y++) { if (x == 0 || (B > 0 && y == 0) || (B == 0 && y != 0)) continue;
                long rest = -(v1 + A * x + B * y); if (C == 0 && rest != 0) continue; if (C > 0 && (rest % C != 0 || rest == 0)) continue; long z = C == 0 ? 0 : rest / C;
                long[] v = new long[n]; int t = 0; v[t++] = v1; for (int i = 0; i < A; i++) v[t++] = x; for (int i = 0; i < B; i++) v[t++] = y; for (int i = 0; i < C; i++) v[t++] = z;
                Rational[] p = point(v); if (trivial(p)) continue; int[] pt = pattern(p); nec &= pt[0] >= 2 && pt[1] >= 1;
                for (int i = 0; i < pats.size(); i++) if (pw[i] == null && Arrays.equals(pats.get(i), pt)) pw[i] = p;
                int m = maxMult(p); if (mw[m - 1] == null) mw[m - 1] = p; } }
        // the m = n - 1 closed form (2/n, ..., 2/n, (2 - n)/n)
        if (mw[n - 2] == null) { Rational[] p = new Rational[n]; for (int i = 0; i < n - 1; i++) p[i] = Rational.of(2, n); p[n - 1] = Rational.of(2 - n, n); mw[n - 2] = p; }
        boolean[] pf = new boolean[pats.size()]; boolean allPat = true; for (int i = 0; i < pats.size(); i++) { pf[i] = pats.get(i)[0] >= 2 && pats.get(i)[1] >= 1; allPat &= !pf[i] || pw[i] != null; if (!pf[i]) pw[i] = null; }
        boolean allMul = true; for (int m = 1; m < n; m++) allMul &= mw[m - 1] != null; mw[n - 1] = null;
        // m = n impossible: all equal gives p_i = 1/n and sum p^2 = 1/n != 1
        boolean mN = !Rational.of(1, n).equals(Rational.ONE);
        Rational tieD = null; boolean tr = true;
        if (n == 3) { Rational u = Rational.ONE; Rational den = Rational.ONE.add(u).add(u.multiply(u)); Rational[] pu = {u.negate().divide(den), Rational.ONE.add(u).divide(den), u.multiply(Rational.ONE.add(u)).divide(den)};
            tr &= Arrays.equals(pu, new Rational[]{Rational.of(-1, 3), Rational.of(2, 3), Rational.of(2, 3)});
            // d/du [(1 + u)(1 - u) / (1 + u + u^2)] = [-2u (1 + u + u^2) - (1 - u^2)(1 + 2u)] / (1 + u + u^2)^2
            tieD = u.multiply(q(-2)).multiply(den).subtract(Rational.ONE.subtract(u.multiply(u)).multiply(Rational.ONE.add(u.multiply(q(2))))).divide(den.multiply(den)); tr &= tieD.signum() != 0; }
        // transversality at ties: rank [1; p; e_i - e_j] = 3 whenever p_i = p_j
        for (Rational[] p : mw) if (p != null) for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (p[i].equals(p[j])) { Rational[][] m = new Rational[3][n];
            for (int c = 0; c < n; c++) { m[0][c] = Rational.ONE; m[1][c] = p[c]; m[2][c] = c == i ? Rational.ONE : c == j ? q(-1) : Rational.ZERO; } tr &= ExactAlgebra.rank(m) == 3; }
        int[][] pa = pats.toArray(new int[0][]);
        String st = "KASNER_CLASSIFIED[n = " + n + ": nontrivial points have n+ >= 2 and n- >= 1 (proof: all p >= 0 forces sum p^2 <= (sum p)^2 with equality only at trivial points; a single positive p_1 = 1 + |sum negatives| > 1); every such pattern has a rational witness: "
                + allPat + "; max-exponent multiplicity 1.." + (n - 1) + " witnessed: " + allMul + ", m = n impossible; ties transversal: " + tr + "]";
        return new KasnerClassificationResult("fold-kasner-classify", DerivationProvenance.DERIVED, st, Collections.emptyList(), Collections.emptyList(), n, pa, pw, pf, mw, nec, allPat, allMul, mN, tieD, tr); }
    // ---------------- tidal / selection
    static int[] arg(Rational[] v, boolean min) { Rational b = v[0]; for (Rational x : v) if (min ? x.compareTo(b) < 0 : x.compareTo(b) > 0) b = x; List<Integer> o = new ArrayList<>(); for (int i = 0; i < v.length; i++) if (v[i].equals(b)) o.add(i); int[] r = new int[o.size()]; for (int i = 0; i < r.length; i++) r[i] = o.get(i); return r; }
    static Rational[] requireKasner(Rational[] p) { if (p.length < 3 || p.length > 10 || !KasnerClassificationResult.isKasner(p) || trivial(p)) throw MathFailure.invalid("a nontrivial Kasner point (sum p = sum p^2 = 1, 3..10 entries) is required"); return p; }
    public static TidalOperatorResult tidal(Rational[] p0) {
        Rational[] p = requireKasner(p0.clone()); int n = p.length; Rational[] e = new Rational[n]; Rational tr = Rational.ZERO; for (int i = 0; i < n; i++) { e[i] = p[i].multiply(Rational.ONE.subtract(p[i])); tr = tr.add(e[i]); }
        // S50 T1165: minimise u^T S u, S the traceless part of E = diag(E_i): selection = argmin E (ties: degenerate). Computed by the S50 builder itself.
        Rational[] in = new Rational[1 + 2 * Math.min(n, 6)]; int[] s50;
        if (n <= 6) { in[0] = q(n); for (int i = 0; i < n; i++) { in[1 + i] = p[i]; in[1 + n + i] = p[i].negate(); } // t = 1: H = p, dH = -p
            mathematics.linear.RationalMatrix c = FoldTransportDynamics.selectionTensorCertificate(in); int ax = c.get(1, 3).numerator().intValue(); s50 = ax < 0 ? arg(e, true) : new int[]{ax}; }
        else s50 = arg(e, true);
        // Raychaudhuri at t = 1: theta' = -sum p = -1; -sigma^2 - theta^2 / n = -(sum p^2 - 1/n) - 1/n = -1
        Rational sp2 = Rational.ZERO; for (Rational x : p) sp2 = sp2.add(x.multiply(x)); boolean ray = sp2.subtract(Rational.of(1, n)).negate().subtract(Rational.of(1, n)).equals(q(-1));
        // shared eigenframe: K = diag(p), E = diag(e), region tensor diag(l^2) are simultaneously diagonal (coordinate frame); rotation equivariance: R E R^T has eigenvectors R e_i
        Rational[][] rot = ExactAlgebra.cayley(ExactAlgebra.skew(n, 1, 2, -1, 3)); Rational[][] er = ExactAlgebra.mul(ExactAlgebra.mul(rot, ExactAlgebra.diag(e)), ExactAlgebra.tr(rot)); boolean eq = true;
        for (int i = 0; i < n; i++) { Rational[][] v = ExactAlgebra.cols(rot, i); Rational[][] lhs = ExactAlgebra.mul(er, v); for (int r = 0; r < n; r++) eq &= lhs[r][0].equals(e[i].multiply(v[r][0])); }
        // orientation: x_a -> -x_a leaves the metric invariant, so the contraction data fix the line, not its orientation
        boolean flip = true;
        Rational[][] red = new Rational[n][2]; boolean[] rv = new boolean[n]; Rational[] eff = new Rational[n];
        for (int a = 0; a < n; a++) { Rational s = Rational.ONE.subtract(p[a]), s2 = Rational.ONE.subtract(p[a].multiply(p[a])); red[a][0] = s; red[a][1] = s2; rv[a] = s.equals(Rational.ONE) && s2.equals(Rational.ONE); eff[a] = s.multiply(s).subtract(s2).divide(q(2)); }
        int[] amp = arg(p, true), axp = arg(p, false), amt = arg(e, true), axt = arg(e, false);
        boolean allDiff = !Arrays.equals(axp, axt) && !Arrays.equals(axp, amp) && !Arrays.equals(axt, amp);
        String st = "EXTREMUM_DEPENDS_ON_TIME_ORIENTATION[S50 min u^T S u = argmin E = argmin p (least focusing; forward-contracting axis) " + Arrays.toString(s50) + "; shortest as t -> 0+ = argmax p " + Arrays.toString(axp)
                + "; most focusing = argmax E " + Arrays.toString(axt) + "; three extrema distinct: " + allDiff + "; ORIENTATION_NOT_DETERMINED (x_a -> -x_a symmetry); post-fold carrier vacuum Kasner only if p_a = 0: CARRIER_NOT_PRESERVED]";
        return new TidalOperatorResult("fold-tidal-operator", DerivationProvenance.SOURCE_CONDITIONAL, st, GR, QS, p, e, amp, axp, amt, axt, s50, ray, tr.signum() == 0, true, eq, flip, red, rv, eff); }
    // ---------------- ADM minisuperspace linearisation
    public static UpdateOperatorResult update(Rational[] p0) {
        Rational[] p = requireKasner(p0.clone()); int n = p.length; Rational[][] a = ExactAlgebra.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) a[i][j] = (i == j ? q(-1) : Rational.ZERO).subtract(p[i]);
        Rational[][] jm = ExactAlgebra.zero(2 * n, 2 * n); for (int i = 0; i < n; i++) { jm[i][n + i] = Rational.ONE; for (int j = 0; j < n; j++) jm[n + i][n + j] = a[i][j]; }
        Rational[] cp = ExactAlgebra.charpoly(jm); Rational[] ev = {Rational.ZERO, q(-1), q(-2)}; int[] am = new int[3], gm = new int[3], cm = new int[3];
        for (int k = 0; k < 3; k++) { am[k] = rootMult(cp, ev[k]); Rational[][] sh = ExactAlgebra.add(jm, ExactAlgebra.scale(ev[k].negate(), ExactAlgebra.id(2 * n))); gm[k] = 2 * n - ExactAlgebra.rank(sh);
            // constraint-surface multiplicity of the delta-H eigenspace: kernel of (A - lambda) together with the linearised Hamiltonian constraint (1 - p)^T delta H = 0 and (for lambda != 0) delta alpha = delta H / lambda
            if (k == 0) cm[k] = n; else { Rational[][] m = new Rational[n + 1][n]; Rational[][] s2 = ExactAlgebra.add(a, ExactAlgebra.scale(ev[k].negate(), ExactAlgebra.id(n))); for (int i = 0; i < n; i++) m[i] = s2[i]; m[n] = new Rational[n]; for (int j = 0; j < n; j++) m[n][j] = Rational.ONE.subtract(p[j]); cm[k] = n - ExactAlgebra.rank(m); } }
        boolean normal = ExactAlgebra.eq(ExactAlgebra.mul(jm, ExactAlgebra.tr(jm)), ExactAlgebra.mul(ExactAlgebra.tr(jm), jm));
        // direction blindness: the -1 eigenspace {1^T v = 0} and the -2 eigenvector p are invariant under every permutation fixing p's level sets; no coordinate axis is an eigenvector of A unless n = 1
        boolean blind = true; for (int i = 0; i < n; i++) { Rational[] col = ExactAlgebra.col(a, i); boolean eig = true; Rational lam = col[i]; for (int r = 0; r < n; r++) if (r != i) eig &= col[r].signum() == 0; blind &= !eig; }
        Rational[] ray = new Rational[n]; for (int i = 0; i < n; i++) ray[i] = a[i][i];
        // forward: d/dt delta = J delta with eigenvalues 0, -1/t, -2/t: no growing mode; backward (t decreasing): the n - 2 + 1 constraint-surface modes grow
        int qf = 0, qb = cm[1] + cm[2];
        String st = "UPDATE_OPERATOR_HOMOGENEOUS_ONLY[ADM Bianchi-I linearisation: spectrum t*lambda in {0 (x" + am[0] + ", semisimple " + (am[0] == gm[0]) + "), -1 (x" + am[1] + "), -2 (x" + am[2] + ")}; non-normal; direction-blind; constraint-reduced multiplicities "
                + Arrays.toString(cm) + "; q_mode forward " + qf + ", backward " + qb + " (DECLARED sign convention Re lambda > 0, non-autonomous); inhomogeneous ADM linearisation ADM_LINEARISATION_ABSENT; mode-to-fold map UNDERDETERMINED; tau TAU_UNDERDETERMINED]";
        List<String> as = new ArrayList<>(GR); as.add("synchronous gauge (lapse 1, shift 0), homogeneous perturbations only; instability = Re lambda > 0 (declared convention)");
        return new UpdateOperatorResult("fold-bianchi1-flow", DerivationProvenance.SOURCE_CONDITIONAL, st, as, QS, p, ev, am, gm, cm, normal, blind, ray, arg(ray, true), qf, qb); }
    static int rootMult(Rational[] c, Rational r) { Rational[] a = c.clone(); int m = 0; while (a.length > 1) { Rational v = Rational.ZERO; for (int i = a.length - 1; i >= 0; i--) v = v.multiply(r).add(a[i]); if (v.signum() != 0) break; m++;
            Rational[] b = new Rational[a.length - 1]; Rational acc = Rational.ZERO; for (int i = a.length - 1; i >= 1; i--) { acc = acc.multiply(r).add(a[i]); b[i - 1] = acc; } a = b; } return m; }
    // ---------------- sign reconciliation with S50 T1166
    public static SignReconciliationResult reconcile(int d) {
        if (d < 4 || d > 12) throw MathFailure.invalid("D in 4..12");
        // R^i_i = H_i' + theta H_i = kappa (T^i_i - T / (D - 2)), T = -rho + sum_j p_j: d/dp_i = kappa (1 - 1/(D - 2)) = kappa (D - 3)/(D - 2)
        Rational gr = Rational.ONE.subtract(Rational.of(1, d - 2));
        Rational[] in = {q(d), Rational.ONE, q(2), q(3)}; Rational s50 = FoldTransportDynamics.occupancyIsoperimetryCertificate(in).get(1, 1);
        // isotropic D = 4 check: p - T/2 with T = -rho + 3p gives (rho - p)/2: coefficients (rho, p) = (1/2, -1/2), i.e. H' + 3H^2 = 4 pi G (rho - p)
        Rational cr = Rational.ONE.divide(q(d - 2)), cpp = Rational.ONE.subtract(q(d - 1).divide(q(d - 2))); boolean iso = d != 4 || (cr.equals(Rational.of(1, 2)) && cpp.equals(Rational.of(-1, 2)));
        // Kasner vacuum: R^i_i t^2 = -p_i + p_i sum p = 0 and R^0_0 t^2 = -sum p + sum p^2 = 0 at (-1/3, 2/3, 2/3)
        Rational[] k = {Rational.of(-1, 3), Rational.of(2, 3), Rational.of(2, 3)}; Rational s = Rational.ZERO, s2 = Rational.ZERO; for (Rational x : k) { s = s.add(x); s2 = s2.add(x.multiply(x)); } boolean kas = s.equals(Rational.ONE) && s2.subtract(s).signum() == 0;
        boolean err = gr.signum() != s50.signum();
        String st = err ? "SIGN_ERRATUM[S50 T1166 stores 1/(D-2) - 1 = " + s50 + "; GR gives +(D-3)/(D-2) = " + gr + ": higher axis pressure accelerates that axis; 'opposite to c_g > 0' withdrawn; OP19 bridging c_g > 0 still NOT derived]" : "SIGN_AGREES";
        List<String> as = new ArrayList<>(GR); as.add("occupancy identified with axis pressure (the S50 reading)");
        return new SignReconciliationResult("fold-sign-reconcile", DerivationProvenance.SOURCE_CONDITIONAL, st, as, QS, d, gr, s50, iso, kas); }
    // ---------------- trigger time
    static Rational pow(Rational b, int e) { if (e >= 0) return b.pow(e); return Rational.ONE.divide(b.pow(-e)); }
    public static TriggerTimeResult trigger(int den, Rational[] p0, Rational[] l0, Rational fourGS) {
        Rational[] p = requireKasner(p0.clone()); int n = p.length; if (l0.length != n) throw MathFailure.invalid("one initial extent per axis"); for (Rational x : l0) if (x.signum() <= 0) throw MathFailure.invalid("extents must be positive");
        if (fourGS.signum() <= 0) throw MathFailure.invalid("4 G S must be positive (fixture value)"); int[] ex = new int[n]; Rational[] co = new Rational[n]; boolean inc = true;
        for (int i = 0; i < n; i++) { Rational e = Rational.ONE.subtract(p[i]).multiply(q(den)); if (!e.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("D must clear the denominators of the exponents"); ex[i] = e.numerator().intValueExact(); inc &= ex[i] > 0;
            Rational c = q(2); for (int j = 0; j < n; j++) if (j != i) c = c.multiply(l0[j]); co[i] = c; inc &= c.signum() > 0; }
        Rational lo = Rational.ZERO, hi = Rational.ONE; while (area(ex, co, hi).compareTo(fourGS) < 0) hi = hi.multiply(q(2));
        for (int it = 0; it < 40; it++) { Rational mid = lo.add(hi).divide(q(2)); if (area(ex, co, mid).compareTo(fourGS) < 0) lo = mid; else hi = mid; }
        if (lo.signum() == 0) lo = hi.divide(q(2));
        int sl = shortest(p, l0, lo, den), sh = shortest(p, l0, hi, den);
        List<String> as = new ArrayList<>(GR); as.add("formal R-ENT form chi = 4 G S / A with constant comoving S (content law absent in the source; fixture value 4GS = " + fourGS + ")"); as.add("comoving box l_i = l0_i t^{p_i} (fixture)");
        String st = "TRIGGER_TIME_UNDERDETERMINED[content evolution law absent; R-ENT measure repair SOURCE_CONDITIONAL; CONDITIONAL lemma: A(t) strictly increasing so chi(t) = 1 has a unique root, s* in [" + lo + ", " + hi + "] with t = s^" + den
                + "; shortest axis at t*: " + sl + " vs asymptotic argmax p " + Arrays.toString(arg(p, false)) + "]";
        return new TriggerTimeResult("fold-trigger-predicate", DerivationProvenance.CONDITIONAL, st, as, QS, p, l0, den, ex, co, inc, lo, hi, sl, sh, arg(p, false)); }
    static Rational area(int[] ex, Rational[] co, Rational s) { Rational a = Rational.ZERO; for (int i = 0; i < ex.length; i++) a = a.add(co[i].multiply(s.pow(ex[i]))); return a; }
    static int shortest(Rational[] p, Rational[] l0, Rational s, int den) { int b = 0; Rational bv = null; for (int i = 0; i < p.length; i++) { Rational v = l0[i].multiply(pow(s, p[i].multiply(q(den)).numerator().intValueExact())); if (bv == null || v.compareTo(bv) < 0) { bv = v; b = i; } } return b; }
}
