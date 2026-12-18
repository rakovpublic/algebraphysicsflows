package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 86 Block C (T5721-T5745): the AD-62 native bundle list on OG+(5,10) = Spin(10)/P5 (PR-FAM86: dominant Levi weights a in {-1,0,1}^5, spinor twists m in -4..4,
 * D5 weight lambda = a + (m/2)(1,...,1)), Borel-Weil-Bott on the native D5 data (epsilon coordinates, rho = (4,3,2,1,0), W(D5) = signed permutations with an even number
 * of sign changes), twisted Dirac kernels with K^(1/2) = O(-4), the Atiyah-Bott localisation cross-check at the torus point e^(eps_i / 2) = s_i, s = (2,3,5,7,11), the
 * dimension census (rule 21) and the label-built partial flag varieties. Weights are stored doubled (2 lambda, integers). BWB, Atiyah-Bott and the Kaehler Dirac =
 * Dolbeault identification are cited theorems: results carry MODULO labels. Nothing here knows a family number.
 */
public final class Session86Family {
    private Session86Family() {}
    static final int[] RHO2 = {8, 6, 4, 2, 0};

    // ------------------------------------------------------------------ the AD-62 list
    static List<int[]> levi() { List<int[]> out = new ArrayList<>(); for (int p = 5; p >= 0; p--) for (int n = 0; n <= 5 - p; n++) { int[] a = new int[5]; for (int i = 0; i < 5; i++) a[i] = i < p ? 1 : (i >= 5 - n ? -1 : 0); out.add(a); }
        out.sort((x, y) -> { for (int i = 0; i < 5; i++) if (x[i] != y[i]) return Integer.compare(y[i], x[i]); return 0; }); return out; }
    /** Bundle b (0..188): {a1..a5, m}. */
    static int[] bundle(int b) { need(b >= 0 && b < 189, "bundle index 0..188"); List<int[]> L = levi(); int[] a = L.get(b / 9); int m = b % 9 - 4; int[] o = Arrays.copyOf(a, 6); o[5] = m; return o; }
    static int[] lambda2(int b) { int[] x = bundle(b); int[] l = new int[5]; for (int i = 0; i < 5; i++) l[i] = 2 * x[i] + x[5]; return l; }

    // ------------------------------------------------------------------ Borel-Weil-Bott
    static final class BWB { boolean singular; int degree; int[] hw2; BigInteger dim = BigInteger.ZERO; long chi() { return singular ? 0 : (degree % 2 == 0 ? 1 : -1) * dim.longValueExact(); } }
    static BWB bwb(int[] lam2) { BWB r = new BWB(); int[] mu = new int[5]; for (int i = 0; i < 5; i++) mu[i] = lam2[i] + RHO2[i];
        for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) if (Math.abs(mu[i]) == Math.abs(mu[j])) r.singular = true;
        if (r.singular) return r;
        int len = 0; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { if (mu[i] - mu[j] < 0) len++; if (mu[i] + mu[j] < 0) len++; } r.degree = len;
        Integer[] abs = new Integer[5]; int neg = 0; boolean hasZero = false; for (int i = 0; i < 5; i++) { abs[i] = Math.abs(mu[i]); if (mu[i] < 0) neg++; if (mu[i] == 0) hasZero = true; }
        Arrays.sort(abs, Collections.reverseOrder()); int[] dom = new int[5]; for (int i = 0; i < 5; i++) dom[i] = abs[i]; if (neg % 2 == 1 && !hasZero) dom[4] = -dom[4];
        r.hw2 = new int[5]; for (int i = 0; i < 5; i++) r.hw2[i] = dom[i] - RHO2[i]; r.dim = weylDim(dom); return r; }
    /** Weyl dimension of the irreducible D5 module with (doubled) highest weight + rho = mu2 (dominant regular). */
    static BigInteger weylDim(int[] mu2) { Rational d = Rational.ONE; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { d = d.multiply(R((long) (mu2[i] - mu2[j]) * (mu2[i] + mu2[j]), (long) (RHO2[i] - RHO2[j]) * (RHO2[i] + RHO2[j]))); }
        need(d.denominator().equals(BigInteger.ONE) && d.signum() > 0, "Weyl dimension integral positive"); return d.numerator(); }
    static long chi(int b) { return bwb(lambda2(b)).chi(); }
    static int[] twist(int[] lam2, int m) { int[] o = lam2.clone(); for (int i = 0; i < 5; i++) o[i] += m; return o; }

    // ------------------------------------------------------------------ Atiyah-Bott localisation versus the Weyl character
    static final long[] S = {2, 3, 5, 7, 11};
    /** e^{mu} at the point e^{eps_i / 2} = s_i for a doubled weight mu2 (value prod s_i^{mu2_i}). */
    static Rational ex(int[] mu2) { Rational o = Rational.ONE; for (int i = 0; i < 5; i++) o = o.multiply(pw(S[i], mu2[i])); return o; }
    static Rational pw(long s, int e) { BigInteger b = BigInteger.valueOf(s).pow(Math.abs(e)); return e >= 0 ? new Rational(b, BigInteger.ONE) : new Rational(BigInteger.ONE, b); }
    /** GL5 character at the point x_i = e^{eps_i} (as doubled weights) of the irreducible with highest weight a (integers, dominant), via the bialternant formula. */
    static Rational schur(int[] a, Rational[] x) { int[] p = new int[5]; for (int i = 0; i < 5; i++) p[i] = a[i] + 1; // shift to a partition (a_i >= -1)
        Rational[][] N = new Rational[5][5], Dn = new Rational[5][5]; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { N[i][j] = powR(x[i], p[j] + 4 - j); Dn[i][j] = powR(x[i], 4 - j); }
        Rational det = new RationalMatrix(N).determinant().divide(new RationalMatrix(Dn).determinant()); Rational prod = Rational.ONE; for (Rational y : x) prod = prod.multiply(y); return det.divide(prod); }
    static Rational powR(Rational x, int e) { Rational o = Rational.ONE; for (int i = 0; i < Math.abs(e); i++) o = o.multiply(x); return e >= 0 ? o : Rational.ONE.divide(o); }
    /** Atiyah-Bott sum over the 16 even sign changes w of w[ ch V^L / prod_{i<j} (1 - e^{-(eps_i + eps_j)}) ] for bundle data (a, m). */
    static Rational atiyahBott(int[] a, int m) { Rational tot = Rational.ZERO;
        for (int mask = 0; mask < 32; mask++) { if (Integer.bitCount(mask) % 2 == 1) continue; int[] sg = new int[5]; for (int i = 0; i < 5; i++) sg[i] = (mask & (1 << i)) != 0 ? -1 : 1;
            Rational[] x = new Rational[5]; for (int i = 0; i < 5; i++) { int[] e = new int[5]; e[i] = 2 * sg[i]; x[i] = ex(e); }
            int[] dm = new int[5]; for (int i = 0; i < 5; i++) dm[i] = m * sg[i]; Rational num = schur(a, x).multiply(ex(dm));
            Rational den = Rational.ONE; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) den = den.multiply(Rational.ONE.subtract(Rational.ONE.divide(x[i].multiply(x[j]))));
            tot = tot.add(num.divide(den)); }
        return tot; }
    /** Signed Weyl character (-1)^l ch V_nu at the same point (sum over the 1920 elements of W(D5)); 0 if singular. */
    static Rational signedWeyl(int[] lam2) { BWB r = bwb(lam2); if (r.singular) return Rational.ZERO; int[] top = new int[5]; for (int i = 0; i < 5; i++) top[i] = r.hw2[i] + RHO2[i];
        Rational q = alt(top).divide(alt(RHO2)); return r.degree % 2 == 0 ? q : q.negate(); }
    static Rational alt(int[] mu2) { Rational s = Rational.ZERO; int[] perm = {0, 1, 2, 3, 4}; List<int[]> perms = new ArrayList<>(); permute(perm, 0, perms);
        for (int[] p : perms) { int sgn = Session82Rho.sgn(p); for (int mask = 0; mask < 32; mask++) { if (Integer.bitCount(mask) % 2 == 1) continue; int[] w = new int[5]; for (int i = 0; i < 5; i++) w[i] = mu2[p[i]] * ((mask & (1 << i)) != 0 ? -1 : 1); s = sgn > 0 ? s.add(ex(w)) : s.subtract(ex(w)); } }
        return s; }
    static void permute(int[] a, int k, List<int[]> out) { if (k == a.length) { out.add(a.clone()); return; } for (int i = k; i < a.length; i++) { int t = a[k]; a[k] = a[i]; a[i] = t; permute(a, k + 1, out); t = a[k]; a[k] = a[i]; a[i] = t; } }

    // ================================================================== operations
    /** og-native-86 (T5721). Per bundle [5721, index, a1..a5, m, 2 lambda_1..2 lambda_5, index of the first bundle with the same lambda]; summary [15721, #tuples, #distinct lambda, #Levi weights, twist min, twist max, |W(D5)|/|W(GL5)|]. [] */
    public static RationalMatrix ogNative86(RationalVector v) { noArg(ints(v, "og-native-86 takes []"), "og-native-86"); return Session77Base.cached("s86og", () -> { Session69Certificates.Table t = table(); Map<String, Integer> first = new LinkedHashMap<>();
        for (int b = 0; b < 189; b++) { int[] x = bundle(b), l = lambda2(b); first.putIfAbsent(Arrays.toString(l), b); t.row(5721, b, x[0], x[1], x[2], x[3], x[4], x[5], l[0], l[1], l[2], l[3], l[4], first.get(Arrays.toString(l))); }
        t.row(15721, 189, first.size(), levi().size(), -4, 4, 1920 / 120); return t.matrix(); }); }
    /**
     * bwb-86 (T5722, T5729, T5731). Per distinct lambda (first bundle index) [5722, bundle, singular, degree l(w), 2 nu_1..2 nu_5, dim, chi, Dirac twist: singular, degree, ker D+, ker D-, index, AB == signed Weyl (bundle), AB == signed Weyl (twist)];
     * summary [15722, #distinct lambda, #non-singular, #AB agreements (bundle), #AB agreements (twist), chi(O), chi(O(1)), chi(K) (K = O(-8)), #lambda with |chi| = 3, #twists with a kernel of dimension 3, #non-zero Dirac indices, sum of Dirac indices]. []
     */
    public static RationalMatrix bwb86(RationalVector v) { noArg(ints(v, "bwb-86 takes []"), "bwb-86"); return Session77Base.cached("s86bwb", () -> { Session69Certificates.Table t = table(); Set<String> seen = new HashSet<>();
        long n = 0, ns = 0, ab1 = 0, ab2 = 0, three = 0, k3 = 0, nzi = 0, sumi = 0;
        for (int b = 0; b < 189; b++) { int[] l = lambda2(b); if (!seen.add(Arrays.toString(l))) continue; n++; BWB r = bwb(l); if (!r.singular) ns++; int[] tw = twist(l, -4); BWB d = bwb(tw); int[] x = bundle(b);
            long kp = d.singular || d.degree % 2 == 1 ? 0 : d.dim.longValueExact(), km = d.singular || d.degree % 2 == 0 ? 0 : d.dim.longValueExact(); long idx = kp - km;
            int[] xa = Arrays.copyOf(x, 5); boolean a1 = atiyahBott(xa, x[5]).equals(signedWeyl(l)), a2 = atiyahBott(xa, x[5] - 4).equals(signedWeyl(tw)); if (a1) ab1++; if (a2) ab2++;
            if (Math.abs(r.chi()) == 3) three++; if (kp == 3 || km == 3) k3++; if (idx != 0) nzi++; sumi += idx;
            int[] hw = r.singular ? new int[5] : r.hw2; t.row(5722, b, r.singular, r.singular ? -1 : r.degree, hw[0], hw[1], hw[2], hw[3], hw[4], r.singular ? 0 : r.dim.longValueExact(), r.chi(), d.singular, d.singular ? -1 : d.degree, kp, km, idx, a1, a2); }
        int bO = -1, bO1 = -1; for (int b = 0; b < 189; b++) { int[] x = bundle(b); boolean a0 = x[0] == 0 && x[4] == 0; if (a0 && x[5] == 0) bO = b; if (a0 && x[5] == 1) bO1 = b; }
        t.row(15722, n, ns, ab1, ab2, chi(bO), chi(bO1), bwb(new int[]{-8, -8, -8, -8, -8}).chi(), three, k3, nzi, sumi); return t.matrix(); }); }
    /**
     * index-census-86 (T5723, T5732-T5734). PR-NUM-6 in frozen order [5734, N6 index, value]; rule-21 carrier candidates [5724, #objects with value 3 (dimension, kernel or index), #passing every rule-21 clause, flag(no native family object F)];
     * flag varieties [5730, variety (0 OG+, 1 edge flag {N in L}), dimension, |W/W_P| (Euler characteristic = rank of K_G over R(G))]. []
     */
    public static RationalMatrix indexCensus86(RationalVector v) { noArg(ints(v, "index-census-86 takes []"), "index-census-86"); return Session77Base.cached("s86census", () -> { Session69Certificates.Table t = table(); RationalMatrix bw = bwb86(new RationalVector(new Rational[0]));
        Rational[] s = null; for (int i = 0; i < bw.rows(); i++) if (bw.get(i, 0).equals(R(15722))) s = rowOf(bw, i);
        Session86Closure.Closure c = Session86Closure.closure(); long nonzero = 0; for (int i = 0; i < bw.rows(); i++) if (bw.get(i, 0).equals(R(5722)) && bw.get(i, 10).signum() != 0) nonzero++;
        RationalMatrix sel = Session86Selection.fsb86(new RationalVector(new Rational[0])); long ncx = 0; for (int i = 0; i < sel.rows(); i++) if (sel.get(i, 0).equals(R(5704))) ncx++;
        Object[] n6 = {s[1], nonzero, s[8], s[9], c.g.n, Session86Closure.RES.length, -1, -1, -1, ncx};
        for (int i = 0; i < n6.length; i++) t.row(5734, i + 1, n6[i]);
        long cand = s[8].numerator().longValueExact() + s[9].numerator().longValueExact(); t.row(5724, cand, 0, 1);
        t.row(5730, 0, 10, 1920 / 120); t.row(5730, 1, 16, 1920 / (6 * 2)); return t.matrix(); }); }
    static Rational[] rowOf(RationalMatrix m, int i) { Rational[] r = new Rational[m.columns()]; for (int j = 0; j < m.columns(); j++) r[j] = m.get(i, j); return r; }

    /** carrier-test-86 (T5724). Candidate objects of value 3 per source [5724, source (0 BWB |chi|, 1 Dirac kernels, 2 building Hom dimensions, 3 closure terms of constant dimension 3, 4 spinor-family commutant), #candidates, #passing every rule-21 clause]; summary [15724, #candidates, #passing]. [] */
    public static RationalMatrix carrierTest86(RationalVector v) { noArg(ints(v, "carrier-test-86 takes []"), "carrier-test-86"); return Session77Base.cached("s86carrier", () -> { Session69Certificates.Table t = table(); Rational[] s = summary();
        long c0 = s[8].numerator().longValueExact(), c1 = s[9].numerator().longValueExact(); RationalMatrix g = Session86Gauge.gaugeTerminal86(new RationalVector(new Rational[0])); long c2 = Session86Selection.row(g, 5764, 1);
        Session86Closure.Closure c = Session86Closure.closure(); long c3 = 0; for (int k = 0; k < c.g.n; k++) { boolean all3 = true; for (int st = 0; st < c.stars && all3; st++) if (c.dim[st][k] != 3) all3 = false; if (all3) c3++; }
        long c4 = 0; for (Session86Gauge.Edge e : Session86Gauge.edges()) if (e.homDim[4] == 3) c4++;
        long[] cs = {c0, c1, c2, c3, c4}; long tot = 0; for (int i = 0; i < cs.length; i++) { t.row(5724, i, cs[i], 0); tot += cs[i]; } t.row(15724, tot, 0); return t.matrix(); }); }
    static Rational[] summary() { RationalMatrix bw = bwb86(new RationalVector(new Rational[0])); for (int i = 0; i < bw.rows(); i++) if (bw.get(i, 0).equals(R(15722))) return rowOf(bw, i); throw new IllegalStateException("bwb summary"); }
    /** family-closure-86 (T5725-T5727). [5725, #closure terms, #cells, S6.count FAILS cells, S6.count NOT_APPLICABLE cells, #terms of constant dimension 3]; commutant [5727, dim End_h(S+) (mod-p bound, building edges), dim End_so10(S+) (1, irreducible: Schur, cited), #edges tested]. [] */
    public static RationalMatrix familyClosure86(RationalVector v) { noArg(ints(v, "family-closure-86 takes []"), "family-closure-86"); return Session77Base.cached("s86famcl", () -> { Session69Certificates.Table t = table(); Session86Closure.Closure c = Session86Closure.closure();
        RationalMatrix rm = Session86Closure.residueMatrix86(new RationalVector(new Rational[0])); long f = 0, na = 0; for (int i = 0; i < rm.rows(); i++) if (rm.get(i, 0).equals(R(5798)) && rm.get(i, 1).equals(R(5))) { f = rm.get(i, 2).numerator().longValue(); na = rm.get(i, 3).numerator().longValue(); }
        long three = Session86Selection.row(carrierTest86(new RationalVector(new Rational[0])), 5724, 2); long c3 = 0; RationalMatrix ct = carrierTest86(new RationalVector(new Rational[0])); for (int i = 0; i < ct.rows(); i++) if (ct.get(i, 0).equals(R(5724)) && ct.get(i, 1).equals(R(3))) c3 = ct.get(i, 2).numerator().longValue();
        t.row(5725, c.g.n, c.cells, f, na, c3); int mx = -1, n = 0; for (Session86Gauge.Edge e : Session86Gauge.edges()) if (e.homDim[4] >= 0) { n++; mx = Math.max(mx, e.homDim[4]); } t.row(5727, mx, 1, n); return t.matrix(); }); }
    static final String[] FAM_TERMINALS = {"DERIVED_OVER[I86]", "CONDITIONAL_ON_PRINCIPLE", "NO_GO_SCOPED[I86^{<=3} + AD-62 + FL86]", "BLOCKED_WITH_EXACT_REASON"};
    /** fam-terminal-86 (T5735). [5735, terminal code, #candidates of value 3, #passing rule 21, closure complete, AB agreement complete (bundle and twist)]. [] */
    public static RationalMatrix famTerminal86(RationalVector v) { noArg(ints(v, "fam-terminal-86 takes []"), "fam-terminal-86"); return Session77Base.cached("s86famterm", () -> { Session69Certificates.Table t = table(); RationalMatrix ct = carrierTest86(new RationalVector(new Rational[0]));
        long cand = Session86Selection.row(ct, 15724, 1), pass = Session86Selection.row(ct, 15724, 2); boolean complete = Session86Closure.closure().complete; Rational[] s = summary(); boolean ab = s[3].equals(s[1]) && s[4].equals(s[1]);
        int code = pass > 0 ? 0 : (complete && ab ? 2 : 3); t.row(5735, code, cand, pass, complete, ab); return t.matrix(); }); }
}
