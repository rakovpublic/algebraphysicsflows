package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 72 native STRUCT witnesses (T3456, audit E8). Session 71's gate attached hard-coded witness strings to the STRUCT nodes
 * ({@code Session71TypedGraph.witnessFor}); here every witness is recomputed from the bi-Cayley chain, so a wrong computation can no longer
 * agree with the comparator by construction. This class never reads the SM comparator.
 * <ul>
 * <li>S1: dimensions of the colour and weak factors of g'' (kernels on the 2- and 3-dim sectors) and of the g'' centre.</li>
 * <li>S2: order and cyclicity of the central kernel of the g'' action on W ({@code ejp-global-form-70} row 3044).</li>
 * <li>S3: sector table "dim:6Y" with Y normalised to eigenvalue i on the charged one-dimensional sector, sorted by (dim, 6Y).</li>
 * <li>S4: primitivity of the 6Y lattice (gcd 1).</li>
 * <li>S5: Tr Y, Tr Y^3, mixed traces, Witten parity ({@code ejp-chirality-anomaly-70} row 3052).</li>
 * <li>S7: complex Higgs doublets inside Fix(J0) with |6Y| of their sector ({@code ejp-higgs-real-structure-72}).</li>
 * <li>S9: dimension of the g'' stabiliser of a nonzero doublet vector of A0, and whether it contains the colour factor.</li>
 * <li>S6, S8, S10, S11: not witnessed natively ("-").</li>
 * </ul>
 */
public final class Session72Witness {
    private Session72Witness() {}
    private static Map<String, String> cache;

    /** Native witness strings keyed S1..S11 ("-" = not witnessed). */
    public static synchronized Map<String, String> witnesses() {
        if (cache != null) return cache; Map<String, String> w = new TreeMap<>(); for (int s = 1; s <= 11; s++) w.put("S" + s, "-");
        Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); BiCayleyStandardModelChain c = sm.c;
        w.put("S1", "su3:" + sm.su3.size() + ",su2:" + sm.su2.size() + ",u1:" + c.centre().size());
        RationalMatrix gf = Session70ExceptionalAlgebra.globalForm(zero()); Rational[] r44 = find(gf, 3044);
        if (r44 != null && r44[5].signum() != 0) w.put("S2", "Z" + r44[4].numerator());
        List<int[]> tab = new ArrayList<>(); BigInteger g = BigInteger.ZERO;
        for (int s = 0; s < sm.sec.size(); s++) { Rational y6 = sm.y[s].multiply(Rational.of(6)); if (!y6.denominator().equals(BigInteger.ONE)) { tab = null; break; } tab.add(new int[]{sm.sec.get(s)[2], y6.numerator().intValueExact()}); g = g.gcd(y6.numerator()); }
        if (tab != null) { tab.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1])); StringBuilder b = new StringBuilder(); for (int[] t : tab) b.append(b.length() > 0 ? "," : "").append(t[0]).append(':').append(t[1]); w.put("S3", b.toString());
            w.put("S4", g.equals(BigInteger.ONE) ? "6Y:primitive" : "6Y:gcd" + g); }
        Rational[] r52 = find(Session70ExceptionalAlgebra.chiralityAnomaly(zero()), 3052);
        if (r52 != null) w.put("S5", "TrY=" + r52[1] + ",TrY3=" + r52[2] + ",mixed=" + (r52[3].signum() == 0 && r52[4].signum() == 0 ? "0" : "nonzero") + ",Witten=" + (r52[6].signum() != 0 ? "even" : "odd"));
        // S7: doublets in Fix(J0): rows 3352 of the Higgs real-structure operation ([6Y, dim, maps, realFix] per sector, then [#doublets, #triplets, flag])
        RationalMatrix hr = Session72Selection.higgsRealStructure72(zero()); int dbl = -1, dy = 0;
        int last = -1; for (int i = 0; i < hr.rows(); i++) if (hr.get(i, 0).equals(Rational.of(3352))) { last = i; if (hr.columns() > 4 && hr.get(i, 2).equals(Rational.of(2)) && hr.get(i, 1).signum() > 0 && hr.get(i, 3).signum() != 0) dy = hr.get(i, 1).numerator().intValueExact(); }
        if (last >= 0) dbl = hr.get(last, 1).numerator().intValueExact();
        if (dbl >= 0 && dy != 0) w.put("S7", "(1,2)_" + Rational.of(dy, 6) + ":" + dbl);
        // S9: stabiliser in g'' (on A0) of a nonzero doublet vector
        Session71StructuralChain.Chain h = Session71StructuralChain.chain(); Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift();
        RationalComplex[][] YA = al.on0(al.lift(sm.Y)); TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, Rational.of(6), 36);
        List<RationalComplex[]> D = es.get(dy); if (D != null && D.size() == 2) { RationalComplex[] v = D.get(0); List<RationalComplex[][]> gA = Session71StructuralChain.onA0(h.G2);
            int st = Session71Lie.vectorStabiliser(gA, v).size(); boolean colour = true; for (RationalComplex[][] X : sm.su3) colour &= Qi.isZero(Qi.apply(al.on0(al.lift(X)), v));
            w.put("S9", (colour ? "su3+u1em:" : "other:") + st); }
        cache = Collections.unmodifiableMap(w); return cache;
    }
    static Rational q(String x) { String[] f = x.split("/"); return f.length == 1 ? Rational.of(Long.parseLong(f[0])) : Rational.of(Long.parseLong(f[0]), Long.parseLong(f[1])); }
    static RationalVector zero() { return new RationalVector(new Rational[]{Rational.ZERO}); }
    static Rational[] find(RationalMatrix m, long task) { for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(Rational.of(task))) { Rational[] r = new Rational[m.columns()]; for (int j = 0; j < r.length; j++) r[j] = m.get(i, j); return r; } return null; }

    /**
     * T3456 ({@code ejp-struct-witness-72}). Input [0]. Numeric form of the native witnesses. Rows:
     * <pre>
     * 3456: [1, dim su3, dim su2, dim centre]                       (S1)
     * 3456: [2, central kernel order, flag cyclic]                  (S2)
     * 3456: [3, dim, 6Y] one row per sector, sorted                 (S3)
     * 3456: [4, gcd of 6Y]                                          (S4)
     * 3456: [5, Tr Y, Tr Y^3, flag(mixed traces 0), flag(Witten even)] (S5)
     * 3456: [7, 6Y of the doublet sector, #complex doublets in Fix(J0)]   (S7)
     * 3456: [9, dim of the g''-stabiliser of a doublet vector, flag(contains colour)] (S9)
     * </pre>
     */
    public static RationalMatrix structWitness72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]"); Map<String, String> w = witnesses(); Session69Certificates.Table t = new Session69Certificates.Table();
        Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm();
        t.row(3456, 1, sm.su3.size(), sm.su2.size(), sm.c.centre().size());
        Rational[] r44 = find(Session70ExceptionalAlgebra.globalForm(zero()), 3044); t.row(3456, 2, r44[4], r44[5]);
        List<int[]> tab = new ArrayList<>(); BigInteger g = BigInteger.ZERO; for (int s = 0; s < sm.sec.size(); s++) { int y6 = sm.y[s].multiply(Rational.of(6)).numerator().intValueExact(); tab.add(new int[]{sm.sec.get(s)[2], y6}); g = g.gcd(BigInteger.valueOf(y6)); }
        tab.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1])); for (int[] x : tab) t.row(3456, 3, x[0], x[1]);
        t.row(3456, 4, g.intValueExact());
        Rational[] r52 = find(Session70ExceptionalAlgebra.chiralityAnomaly(zero()), 3052); t.row(3456, 5, r52[1], r52[2], r52[3].signum() == 0 && r52[4].signum() == 0, r52[6].signum() != 0);
        String s7 = w.get("S7"), s9 = w.get("S9");
        if (!s7.equals("-")) { String[] p = s7.substring("(1,2)_".length()).split(":"); t.row(3456, 7, q(p[0]).multiply(Rational.of(6)), Integer.parseInt(p[1])); }
        if (!s9.equals("-")) { String[] p = s9.split(":"); t.row(3456, 9, Integer.parseInt(p[1]), p[0].equals("su3+u1em")); }
        return t.matrix();
    }
}
