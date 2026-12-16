package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

import static mathematics.numbers.Rational.ONE;
import static mathematics.numbers.Rational.ZERO;

/**
 * Session 70 Block B (T2976-T3000): the exact coupling dictionary of the stacked M1 transfer, the M-2 positivity / convergence decision,
 * u*(7), the slot-tree / dual-tree entropy window, the n0-parity structure of the negative eigenvectors and trajectory observables.
 * <p>Dictionary. With the Session-67 action map (k0, k41, k32) = (-kappa0 - 6 Delta, kappa4 + Delta, kappa4) and the layer exponents of
 * {@code Session64Derivation.layerExp} (y^(n0_i+n0_j) z^(N41) u^(N32), each slice counted in two layers) the weight e^-S of a periodic
 * configuration equals the product of transfer entries with y = e^(-k0/2), z = e^(-k41), u = e^(-k32). Because every tetrahedron of a
 * slice is the base of exactly one (4,1) and one (1,4) simplex, N41 = 2 N3 is slice-local; with n3 = 3 n0 - 10 on stacked slices,
 * W = (zu)^-20 Q (I + u^-3 A) Q, Q = diag(x^n0), x = y z^3 u^3 = e^(kappa0/2 - 6 kappa4) (Delta cancels). Sylvester: the inertia of W is
 * that of I + u^-3 A, so positivity depends on kappa4 alone; convergence is controlled by x. The Jacobian of (ln u, ln x) in (kappa0, kappa4)
 * is 1/2, so the two conditions are independent.</p>
 */
public final class Session70Derivation {
    private Session70Derivation() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational Q(long a, long b) { return Rational.of(a, b); }
    static Rational fl(boolean b) { return b ? ONE : ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static RationalMatrix memo(String op, Rational[] in, java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op, in, f); }
    static int intIn(Rational r, int lo, int hi, String n) { return Session63Derivation.intIn(r, lo, hi, n); }
    static Rational dec(double x) { return Session67Part2Derivation.dec(x); }
    /** Linear forms in (kappa0, kappa4, Delta). */
    static Rational[] lin(long a, long b, long c) { return new Rational[]{R(a), R(b), R(c)}; }
    static Rational[] lsc(Rational[] f, Rational s) { return new Rational[]{f[0].multiply(s), f[1].multiply(s), f[2].multiply(s)}; }
    static Rational[] ladd(Rational[] a, Rational[] b) { return new Rational[]{a[0].add(b[0]), a[1].add(b[1]), a[2].add(b[2])}; }

    /**
     * T2976-T2977 ({@code CCDRFinitePath.coupling-dictionary-70}). Input [m, T], m &lt;= 4, T &lt;= 4. Rows:
     * <pre>
     * 0: [2976, m, T, #closed configurations, flag(E0 = 2 N0), flag(E1 = 2 N3: N41 slice-local), flag(E2 = sum 2 min n3), flag(product of transfer entries
     *     = (zu)^(-20T) prod x^(n0_i+n0_j) (delta + u^-3 A)_ij at (y,z,u) = (1/2,3/2,2/3) and (3,1/5,7/4))]
     * 1: [2977, coefficients of ln x in (kappa0, kappa4, Delta), coefficients of ln u in (kappa0, kappa4, Delta), det d(ln u, ln x)/d(kappa0, kappa4)]
     * </pre>
     */
    public static RationalMatrix couplingDictionary70(Rational[] in) { return memo("couplingDictionary70", in, () -> couplingDictionary70Impl(in)); }
    static RationalMatrix couplingDictionary70Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [m, T]"); int m = intIn(in[0], 1, 4, "m"), T = intIn(in[1], 1, 4, "T");
        Session64Derivation.TM t = Session64Derivation.stacked(m); int s = t.s; Rational[][] A = Session67Derivation.kernelA(t);
        boolean stackedRel = true; for (int i = 0; i < s; i++) stackedRel &= t.n3[i] == 3 * t.n0[i] - 10;
        Rational[][] pts = {{Q(1, 2), Q(3, 2), Q(2, 3)}, {R(3), Q(1, 5), Q(7, 4)}}; RationalMatrix[] W = new RationalMatrix[2];
        for (int p = 0; p < 2; p++) W[p] = Session64Derivation.transfer(t, pts[p][0], pts[p][1], pts[p][2], 1);
        long count = 0; boolean e0 = true, e1 = true, e2 = true, cong = stackedRel; int[] seq = new int[T]; long total = 1; for (int k = 0; k < T; k++) total *= s;
        for (long c = 0; c < total; c++) { long r = c; for (int k = 0; k < T; k++) { seq[k] = (int) (r % s); r /= s; }
            boolean ok = true; for (int k = 0; k < T && ok; k++) if (Session64Derivation.mult(t, seq[k], seq[(k + 1) % T], 1).signum() == 0) ok = false; if (!ok) continue; count++;
            long E0 = 0, E1 = 0, E2 = 0, N0 = 0, N3 = 0, M2 = 0;
            for (int k = 0; k < T; k++) { int i = seq[k], j = seq[(k + 1) % T]; int[] e = Session64Derivation.layerExp(t, i, j); E0 += e[0]; E1 += e[1]; E2 += e[2]; N0 += t.n0[i]; N3 += t.n3[i]; M2 += 2L * Math.min(t.n3[i], t.n3[j]); }
            e0 &= E0 == 2 * N0; e1 &= E1 == 2 * N3; e2 &= E2 == M2;
            for (int p = 0; p < 2 && cong; p++) { Rational y = pts[p][0], z = pts[p][1], u = pts[p][2], x = y.multiply(z.pow(3)).multiply(u.pow(3)), lhs = ONE, rhs = ONE.divide(z.multiply(u).pow(20 * T)), u3 = ONE.divide(u.pow(3));
                for (int k = 0; k < T; k++) { int i = seq[k], j = seq[(k + 1) % T]; lhs = lhs.multiply(W[p].get(i, j)); rhs = rhs.multiply(x.pow(t.n0[i] + t.n0[j])).multiply((i == j ? ONE : ZERO).add(A[i][j].multiply(u3))); }
                if (!lhs.equals(rhs)) cong = false; } }
        List<Rational[]> out = new ArrayList<>();
        out.add(row(R(2976), R(m), R(T), R(count), fl(e0), fl(e1), fl(e2), fl(cong)));
        Rational[] k0 = lin(-1, 0, -6), k41 = lin(0, 1, 1), k32 = lin(0, 1, 0);
        Rational[] lny = lsc(k0, Q(-1, 2)), lnz = lsc(k41, R(-1)), lnu = lsc(k32, R(-1)), lnx = ladd(lny, ladd(lsc(lnz, R(3)), lsc(lnu, R(3))));
        Rational det = lnu[0].multiply(lnx[1]).subtract(lnu[1].multiply(lnx[0]));
        out.add(row(R(2977), lnx[0], lnx[1], lnx[2], lnu[0], lnu[1], lnu[2], det));
        return rows(out);
    }

    /**
     * T2978-T2980, T2984 ({@code CCDRFinitePath.m2-decision-70}). Input [m, c], 1 &lt;= m &lt;= 7, c &gt; 1 rational (trajectory u_m = c q_m). Rows:
     * <pre>
     * For m = 6, 7 the row is NUMERICAL: [2978, m, #states, lambda_max, u*, u_m, -1, -1] (power iteration).
     * 0: [2978, m, #states, p, q (certified u* bracket: p^3 I + A not PSD, q^3 I + A PD), u_m = c q, flag(M1 PD at u_m), flag(M1 not PSD at p)]
     * 1: [2978, flag(x0^2 = 1/16 &lt; 27/256), flag(inertia of the full transfer independent of (y,z) at fixed u, 3 points, m &lt;= 4; -1 otherwise),
     *     kappa4 = -ln u_m, kappa0 = 12 kappa4 + 2 ln(1/4), x = e^(kappa0/2 - 6 kappa4) (NUMERICAL decimals), 2980, path bound (sqrt(3m+2)/2)^(1/3) (decimal)]
     * </pre>
     */
    public static RationalMatrix m2Decision70(Rational[] in) { return memo("m2Decision70", in, () -> m2Decision70Impl(in)); }
    static RationalMatrix m2Decision70Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [m, c]"); int m = intIn(in[0], 1, 7, "m"); Rational c = in[1]; if (c.compareTo(ONE) <= 0) throw MathFailure.invalid("c > 1");
        Session64Derivation.TM t = Session64Derivation.stacked(m); int s = t.s; Rational[][] A = Session67Derivation.kernelA(t);
        if (m >= 6) { // exact LDL is beyond the per-operation budget: NUMERICAL power iteration on A + I (A bipartite, spectrum symmetric)
            double lm = Session68Derivation.powerMax(Session67Derivation.toD(A)), us = Math.cbrt(lm), umd = Session68Derivation.dbl(c) * us; double k4 = -Math.log(umd), k0 = 12 * k4 + 2 * Math.log(0.25);
            List<Rational[]> out = new ArrayList<>(); out.add(row(R(2978), R(m), R(s), dec(lm), dec(us), dec(umd), R(-1), R(-1)));
            out.add(row(R(2978), fl(Q(1, 16).compareTo(Q(27, 256)) < 0), R(-1), dec(k4), dec(k0), dec(Math.exp(k0 / 2 - 6 * k4)), R(2980), dec(Math.cbrt(Math.sqrt(3.0 * m + 2) / 2)))); return rows(out); }
        Rational[] br = Session67Derivation.lambdaBracket(A); if (br == null) throw MathFailure.undefined("lambda_max bracket not certified");
        Rational p = Session68Derivation.cbrtLower(br[0]), q = Session68Derivation.cbrtUpper(br[1]), um = c.multiply(q);
        boolean below = !Session68Derivation.psd(Session68Derivation.shift(A, p.pow(3))), pd = Session67Derivation.positiveDefinite(Session68Derivation.shift(A, um.pow(3)));
        Rational x0 = Q(1, 4); boolean conv = x0.multiply(x0).compareTo(Q(27, 256)) < 0;
        Rational inv = R(-1);
        if (m <= 4) { int[] ref = null; boolean same = true; Rational[][] yz = {{Q(1, 2), Q(3, 2)}, {R(3), Q(1, 5)}, {R(7), R(2)}};
            for (Rational[] pt : yz) { RationalMatrix W = Session64Derivation.transfer(t, pt[0], pt[1], um, 1); Rational[][] w = new Rational[s][s]; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) w[i][j] = W.get(i, j);
                int[] ie = Session67Derivation.inertia(w); if (ref == null) ref = ie; else same &= Arrays.equals(ref, ie); }
            inv = fl(same && ref[0] == s); }
        List<Rational[]> out = new ArrayList<>();
        out.add(row(R(2978), R(m), R(s), p, q, um, fl(pd), fl(below)));
        double k4 = -Math.log(um.numerator().doubleValue() / um.denominator().doubleValue()), k0 = 12 * k4 + 2 * Math.log(0.25);
        out.add(row(R(2978), fl(conv), inv, dec(k4), dec(k0), dec(Math.exp(k0 / 2 - 6 * k4)), R(2980), dec(Math.cbrt(Math.sqrt(3.0 * m + 2) / 2))));
        return rows(out);
    }

    /**
     * T2981-T2982 ({@code CCDRFinitePath.entropy-window-70}). Input [m], m &lt;= 7. Rows:
     * <pre>
     * per n0 = 5..5+m: [2981, n0, #stacked classes, slot-tree bound, flag(count &lt;= bound), #trees of max degree 5 on n0 - 4 nodes, flag(count &gt;= trees)]
     * last: [2982, z_lo, z_hi, flag(P(z_lo) &lt; 1), flag(P(z_hi) &gt; 1) for P(z) = z + z^2 + z^3 + z^4, certified mu_low = 1/z_hi, 256/27]
     * </pre>
     */
    public static RationalMatrix entropyWindow70(Rational[] in) { return memo("entropyWindow70", in, () -> entropyWindow70Impl(in)); }
    static RationalMatrix entropyWindow70Impl(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [m]"); int m = intIn(in[0], 1, 7, "m");
        Session64Derivation.TM t = Session64Derivation.stacked(m); int[] cnt = new int[6 + m]; for (int v : t.n0) cnt[v]++;
        BigInteger[] slot = Session68Derivation.slotTrees(m + 1); List<Rational[]> out = new ArrayList<>();
        for (int n = 5; n <= 5 + m; n++) { int k = n - 4; int tr = Session68Derivation.trees5(k); out.add(row(R(2981), R(n), R(cnt[n]), Rational.of(slot[k]), fl(BigInteger.valueOf(cnt[n]).compareTo(slot[k]) <= 0), R(tr), fl(cnt[n] >= tr))); }
        Rational lo = Q(5187, 10000), hi = Q(5189, 10000);
        out.add(row(R(2982), lo, hi, fl(P(lo).compareTo(ONE) < 0), fl(P(hi).compareTo(ONE) > 0), ONE.divide(hi), Q(256, 27)));
        return rows(out);
    }
    static Rational P(Rational z) { return z.add(z.pow(2)).add(z.pow(3)).add(z.pow(4)); }

    /**
     * T2983, T2985, T2996 ({@code CCDRFinitePath.sector-parity-70}). Input [m, c, x, T] (m &lt;= 6). Rows:
     * <pre>
     * 0: [2983, m, flag(S A S = -A, S = diag((-1)^n0)), #connected components of the support graph of A (1 = only scalar diagonal symmetries),
     *     flag(spectrum symmetric numerically), n0 carrying the largest weight of the negative eigenvector, that weight (NUMERICAL)]
     * 1: [2985, lambda0, lambda1, xi = 1/ln(lambda0/|lambda1|) of Q(I + A/u^3)Q at u = c u*, x (NUMERICAL), 2996: mean n0 per slice for period T (NUMERICAL)]
     * </pre>
     */
    public static RationalMatrix sectorParity70(Rational[] in) { return memo("sectorParity70", in, () -> sectorParity70Impl(in)); }
    static RationalMatrix sectorParity70Impl(Rational[] in) {
        if (in.length != 4) throw MathFailure.invalid("Supply [m, c, x, T]"); int m = intIn(in[0], 1, 6, "m"); double c = Session68Derivation.dbl(in[1]), x = Session68Derivation.dbl(in[2]); int T = intIn(in[3], 1, 8, "T");
        Session64Derivation.TM t = Session64Derivation.stacked(m); int s = t.s; Rational[][] A = Session67Derivation.kernelA(t);
        boolean anti = true; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) if (A[i][j].signum() != 0 && (t.n0[i] + t.n0[j]) % 2 == 0) anti = false;
        int[] comp = new int[s]; Arrays.fill(comp, -1); int nc = 0; for (int i = 0; i < s; i++) if (comp[i] < 0) { Deque<Integer> st = new ArrayDeque<>(); st.push(i); comp[i] = nc; while (!st.isEmpty()) { int a = st.pop(); for (int b = 0; b < s; b++) if (A[a][b].signum() != 0 && comp[b] < 0) { comp[b] = nc; st.push(b); } } nc++; }
        double[][] Ad = Session67Derivation.toD(A); double[][][] ej = Session64Derivation.jacobi(Ad); double[] ev = new double[s]; for (int i = 0; i < s; i++) ev[i] = ej[0][0][i];
        int imin = 0, imax = 0; for (int i = 0; i < s; i++) { if (ev[i] < ev[imin]) imin = i; if (ev[i] > ev[imax]) imax = i; }
        boolean sym = Math.abs(ev[imin] + ev[imax]) < 1e-8 * Math.max(1, ev[imax]);
        double[] wl = new double[6 + m]; for (int i = 0; i < s; i++) { double comp_i = ej[1][i][imin]; wl[t.n0[i]] += comp_i * comp_i; } int best = 5; for (int n = 5; n < wl.length; n++) if (wl[n] > wl[best]) best = n;
        double lm = ev[imax], u3 = c * c * c * lm; double[][] W = new double[s][s]; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) W[i][j] = ((i == j ? 1 : 0) + Ad[i][j] / u3) * Math.pow(x, t.n0[i] + t.n0[j]);
        double[] e = Session68Derivation.eigvals(W); double l0 = e[s - 1], l1 = s > 1 ? Math.max(Math.abs(e[s - 2]), Math.abs(e[0])) : 0;
        double[][] P = new double[s][s]; for (int i = 0; i < s; i++) P[i][i] = 1; for (int k = 0; k < T; k++) P = Session68Derivation.mul(P, W); double Z = 0, Nn = 0; for (int i = 0; i < s; i++) { Z += P[i][i]; Nn += P[i][i] * t.n0[i]; }
        List<Rational[]> out = new ArrayList<>();
        out.add(row(R(2983), R(m), fl(anti), R(nc), fl(sym), R(best), dec(wl[best])));
        out.add(row(R(2985), dec(l0), dec(l1), dec(s > 1 ? 1 / Math.log(l0 / l1) : 0), dec(x), R(2996), dec(Nn / Z)));
        return rows(out);
    }
}
