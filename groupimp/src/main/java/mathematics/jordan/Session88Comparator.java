package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 88 Block D (T6095-T6109; PR-CMP88): comparator v2. Read-only: it consumes only the immutable hashed tables of the reference P*-driven run
 * (Session88Flow.out / referenceHashes) and the versioned target table below; the flow hashes are recorded before and after.
 * Verdicts: 0 EXACT_MATCH, 1 MATCH_WITH_EXTRA_COUPLINGS, 2 PARTIAL_MATCH, 3 MISMATCH, 4 NOT_DERIVED.
 */
public final class Session88Comparator {
    private Session88Comparator() {}
    /** Versioned target table (PR-CMP88 target_table): colour (1, 3, -3 = 3bar), weak dimension, 6Y. SM16 = SM15 + (1, 1, 0). */
    static final int[][] SM15 = {{3, 2, 1}, {-3, 1, -4}, {-3, 1, 2}, {1, 2, -3}, {1, 1, 6}}, SM16 = {{3, 2, 1}, {-3, 1, -4}, {-3, 1, 2}, {1, 2, -3}, {1, 1, 6}, {1, 1, 0}};
    static final int[] HIGGS = {0, 1, 2, 3};
    static final String[] CATEGORIES = {"gauge_algebra", "representation_content_SM15", "representation_content_SM16", "charge_lattice", "chirality", "higgs", "yukawa", "doublet_triplet", "anomalies", "families"};
    static int I(Object o) { return ((Number) o).intValue(); }
    static List<Object[]> rows(List<Object[]> t, long tag) { List<Object[]> o = new ArrayList<>(); for (Object[] r : t) if (((Number) r[0]).longValue() == tag) o.add(r); return o; }

    static final class Result { int[] verdict = new int[CATEGORIES.length]; int colour = -1, weak = -1, ySign, colourConj; int[][] content; long[] anomaly = new long[6]; boolean hashesStable; int yukawaAllowed, yukawaPairs; String[] lieType; }
    static Result compare() { String[] before = Session88Flow.referenceHashes(); Result r = new Result();
        List<Object[]> t0 = Session88Flow.out(0), t1 = Session88Flow.out(1), t2 = Session88Flow.out(2), t5 = Session88Flow.out(5), t6 = Session88Flow.out(6), t10 = Session88Flow.out(10), t11 = Session88Flow.out(11), t4 = Session88Flow.out(4);
        // ---- Lie type (modulo Cartan-Killing classification): compact simple of dimension 8 is A2, of dimension 3 is A1
        List<Object[]> id = rows(t11, 16090); r.lieType = new String[id.size()]; for (Object[] x : id) { int k = I(x[1]), d = I(x[2]); boolean neg = I(x[3]) == 1; int rk = I(x[4]); String ty = !neg ? "NONCOMPACT" : d == 8 && rk <= 2 ? "A2" : d == 3 && rk <= 1 ? "A1" : "OTHER"; r.lieType[k] = ty; if (ty.equals("A2")) r.colour = k; if (ty.equals("A1")) r.weak = k; }
        Object[] h0 = rows(t0, 5806).get(0); boolean direct = I(rows(t0, 25806).get(0)[1]) == 1; r.verdict[0] = r.colour >= 0 && r.weak >= 0 && id.size() == 2 && I(h0[3]) == 1 && direct ? 0 : 3;
        // ---- representation content: colour class relative to the colour factor of the colour-triplet weak-doublet sector
        List<Object[]> sec = rows(t1, 15807); int m = sec.size(); int[] c = new int[m], w = new int[m], y = new int[m]; for (int i = 0; i < m; i++) { c[i] = 1; w[i] = 1; y[i] = I(sec.get(i)[5]); }
        for (Object[] x : rows(t6, 15812)) { int i = I(x[1]), k = I(x[2]); if (k == r.colour) c[i] = I(x[3]); if (k == r.weak) w[i] = I(x[3]); }
        int refSec = -1; for (int i = 0; i < m; i++) if (c[i] == 3 && w[i] == 2) refSec = i;
        int[] orient = new int[m]; for (int i = 0; i < m; i++) orient[i] = c[i] == 3 ? 0 : 1;
        if (refSec >= 0 && r.colour >= 0) for (Object[] x : rows(t10, 16089)) if (I(x[1]) == r.colour && I(x[2]) == refSec && c[I(x[3])] == 3) { int j = I(x[3]); orient[j] = I(x[4]) > 0 ? 3 : I(x[5]) > 0 ? -3 : 0; }
        int[][] content = new int[m][]; for (int i = 0; i < m; i++) content[i] = new int[]{c[i] == 3 ? orient[i] : 1, w[i], y[i]}; r.content = content;
        int[] best = match(content, SM16); r.ySign = best[0]; r.colourConj = best[1]; r.verdict[2] = best[2] == 1 ? 0 : 3;
        int[] b15 = match(content, SM15); r.verdict[1] = b15[2] == 1 ? 0 : (best[2] == 1 ? 2 : 3);
        // ---- charge lattice: primitive integer 6Y equals the target 6Y up to Aut(U(1)) (the sign found above); never rescaled
        r.verdict[3] = best[2] == 1 ? 0 : 3;
        // ---- chirality: every self-conjugate sector is a neutral gauge singlet
        boolean chiralOk = true; for (Object[] x : rows(t2, 15808)) { int i = I(x[1]), p = I(x[2]); if (p >= 0 && !(c[i] == 1 && w[i] == 1 && y[i] == 0)) chiralOk = false; } r.verdict[4] = chiralOk ? 0 : 3;
        // ---- Higgs / Yukawa / doublet-triplet: no flow-produced Lorentz-scalar doublet object (AD-77) -> NOT_DERIVED
        r.verdict[5] = 4; r.verdict[6] = 4; r.verdict[7] = 4; Object[] yk = rows(t5, 5811).get(0); r.yukawaPairs = I(yk[1]); r.yukawaAllowed = I(yk[2]);
        // ---- anomalies from the derived content (exact integer sums)
        long su3 = 0, su2y = 0, su3y = 0, y3 = 0, gy = 0, doublets = 0; for (int[] f : content) { int cd = Math.abs(f[0]), wd = f[1]; long yy = (long) r.ySign * f[2]; if (cd == 3) { su3 += (long) Integer.signum(f[0]) * wd; su3y += wd * yy; } if (wd == 2) { su2y += cd * yy; doublets += cd; } y3 += (long) cd * wd * yy * yy * yy; gy += (long) cd * wd * yy; }
        r.anomaly = new long[]{su3, su2y, su3y, y3, gy, doublets % 2}; boolean free = true; for (long a : r.anomaly) if (a != 0) free = false; r.verdict[8] = free ? 0 : 3;
        // ---- families: native [FAM] terminal (Block F); declared multiplicities do not count as derived
        r.verdict[9] = rows(t4, 5810).isEmpty() ? 3 : 4;
        r.hashesStable = Arrays.equals(before, Session88Flow.referenceHashes()); return r; }
    /** Exact multiset comparison under Aut(U(1)) = {+-1} and the outer automorphism of su(3) (3 <-> 3bar): returns {ySign, colourConj, match}. */
    static int[] match(int[][] content, int[][] target) { List<String> T = new ArrayList<>(); for (int[] t : target) T.add(Arrays.toString(t)); Collections.sort(T);
        for (int s : new int[]{1, -1}) for (int cc = 0; cc < 2; cc++) { List<String> F = new ArrayList<>(); for (int[] f : content) F.add(Arrays.toString(new int[]{cc == 1 && Math.abs(f[0]) == 3 ? -f[0] : f[0], f[1], s * f[2]})); Collections.sort(F); if (F.equals(T)) return new int[]{s, cc, 1}; }
        return new int[]{0, 0, 0}; }

    /** T6095 ({@code CCDRFinitePath.lie-type-88}). Input []. Per ideal [6095, ideal, dim, Killing negative definite, rank bound, type (1 = A2, 2 = A1, 0 other), Cartan matrix entries...]. */
    public static RationalMatrix lieType88(RationalVector v) { noArg(ints(v, "lie-type-88 takes []"), "lie-type-88"); Session69Certificates.Table t = table(); Result r = compare();
        for (Object[] x : rows(Session88Flow.out(11), 16090)) { int k = I(x[1]); String ty = r.lieType[k]; if (ty.equals("A2")) t.row(6095, k, I(x[2]), I(x[3]), I(x[4]), 1, 2, -1, -1, 2); else if (ty.equals("A1")) t.row(6095, k, I(x[2]), I(x[3]), I(x[4]), 2, 2); else t.row(6095, k, I(x[2]), I(x[3]), I(x[4]), 0); }
        return t.matrix(); }
    /**
     * T6096-T6106 ({@code CCDRFinitePath.sm-comparator-88}). Input []. [6096, category, verdict] for the ten categories; content [16096, sector, colour (1 / 3 / -3), weak dim, 6Y];
     * [26096, ySign, colourConj, #Yukawa pairs, #W-internal trilinears allowed, flow hashes unchanged]; anomalies [36096, SU3^3, SU2^2 Y, SU3^2 Y, Y^3, grav Y, #doublets mod 2]; target rows [46096, set (15/16), colour, weak, 6Y].
     */
    public static RationalMatrix smComparator88(RationalVector v) { noArg(ints(v, "sm-comparator-88 takes []"), "sm-comparator-88"); Session69Certificates.Table t = table(); Result r = compare();
        for (int i = 0; i < CATEGORIES.length; i++) t.row(6096, i, r.verdict[i]); for (int i = 0; i < r.content.length; i++) t.row(16096, i, r.content[i][0], r.content[i][1], r.content[i][2]);
        t.row(26096, r.ySign, r.colourConj, r.yukawaPairs, r.yukawaAllowed, r.hashesStable); t.row(36096, r.anomaly[0], r.anomaly[1], r.anomaly[2], r.anomaly[3], r.anomaly[4], r.anomaly[5]);
        for (int[] x : SM15) t.row(46096, 15, x[0], x[1], x[2]); for (int[] x : SM16) t.row(46096, 16, x[0], x[1], x[2]); return t.matrix(); }
}
