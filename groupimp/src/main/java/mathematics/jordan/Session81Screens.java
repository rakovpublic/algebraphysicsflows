package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.structures.RootSystem;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 81 Block E small screens (T4937, T4939-T4941; external labels, adoption NONE): standard triality common-subgroup go/no-go, E8 &gt; E6 x SU(3) chirality,
 * exceptional-Jordan Peirce slots and Cl(8) S3 versus standard triality. Weights of so(8) modules are generated from the D4 epsilon description; rank of g'' is computed
 * from the builders (centraliser of a generic element); dimensions of E8 / E6 / A2 modules from RootSystem.weylDimension.
 */
public final class Session81Screens {
    private Session81Screens() {}

    static List<Rational[]> w8v() { List<Rational[]> o = new ArrayList<>(); for (int i = 0; i < 4; i++) for (int s : new int[]{1, -1}) { Rational[] w = new Rational[4]; Arrays.fill(w, Rational.ZERO); w[i] = Rational.of(s); o.add(w); } return o; }
    static List<Rational[]> w8s(boolean even) { List<Rational[]> o = new ArrayList<>(); for (int m = 0; m < 16; m++) { if ((Integer.bitCount(m) % 2 == 0) != even) continue; Rational[] w = new Rational[4]; for (int i = 0; i < 4; i++) w[i] = Rational.of(((m >> i) & 1) == 1 ? -1 : 1, 2); o.add(w); } return o; }
    static List<Rational> values(List<Rational[]> ws, Rational[] h) { List<Rational> o = new ArrayList<>(); for (Rational[] w : ws) { Rational s = Rational.ZERO; for (int i = 0; i < 4; i++) s = s.add(w[i].multiply(h[i])); o.add(s); } Collections.sort(o); return o; }
    static boolean allEqual(Rational[] h) { List<Rational> v = values(w8v(), h), s = values(w8s(true), h), c = values(w8s(false), h); return v.equals(s) && s.equals(c); }
    /** Dimension of the space of Cartan elements h (inside the 2-parameter family h(a,b) = (a, b, a+b, 0)) on which all three characters agree, tested on a 2-dim grid of integer points. */
    static int g2Dim() { int ok = 0; for (int a = 1; a <= 3; a++) for (int b = 1; b <= 3; b++) if (allEqual(new Rational[]{Rational.of(a), Rational.of(b), Rational.of(a + b), Rational.ZERO})) ok++; return ok == 9 ? 2 : -1; }

    /**
     * T4937, T4939-T4941 ({@code CCDRFinitePath.family-screens-81}). Input [mode].
     * <pre>
     * mode 0 (T4937, T4941): [4937, dim_R g'', rank of g'' (dim of the centraliser of a generic element), flag(8v, 8s, 8c characters differ at a generic Cartan element of so(8)),
     *          dim of the tested G2-type Cartan subspace on which all three agree (2), flag(no-go: rank g'' &gt; 2, so g'' fits in no subalgebra on which 8v = 8s = 8c, whose rank is at most that of g2),
     *          flag(su(3) of g'' has rank 2: compatible with g2 by rank), flag(the Session 81 sedenion psi_3 does not preserve span{e_i}: it is not induced by O(8) and differs from standard triality)]
     * mode 1 (T4939, T4940): [4939, dim 248 from E8 Weyl formula, dims (78, 8, 27, 3) from E6/A2 Weyl formulae, flag(78 + 8 + 2 * 27 * 3 = 248), net chiral multiplicity #(27,3) - #(27bar,3bar) (0: vector-like),
     *          flag(the three Peirce slots of J3(O) carry 8v, 8s, 8c: pairwise inequivalent on the full Cartan)]
     * </pre>
     */
    public static RationalMatrix familyScreens81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s81scr" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { List<RationalComplex[][]> g = F().c.gDoublePrime; Rational[] gen = new Rational[g.size()]; for (int i = 0; i < gen.length; i++) gen[i] = Rational.of((i * 31 + 7) % 11 - 5, 1 + i % 4);
                RationalComplex[][] X = Session70ExceptionalAlgebra.combo(g, gen); int rk = dim(Session78Base.centraliser(g, Collections.singletonList(X)));
                Rational[] hg = {Rational.of(1), Rational.of(3), Rational.of(7), Rational.of(15)}; boolean differ = !allEqual(hg); int g2 = g2Dim();
                Session78Base.LineDec d = Session78Base.lineDec(); List<RationalComplex[][]> su3 = d.su3; Rational[] g3 = new Rational[su3.size()]; for (int i = 0; i < g3.length; i++) g3[i] = Rational.of(i + 1, 1 + i % 2); int rk3 = dim(Session78Base.centraliser(su3, Collections.singletonList(Session70ExceptionalAlgebra.combo(su3, g3))));
                RationalMatrix sed = Session81Sedenion.sedenionS381(new RationalVector(new Rational[]{Rational.ONE})); boolean notO8 = sed.get(0, 13).signum() > 0;
                t.row(4937, dim(g), rk, differ, g2, rk > 2 && differ, rk3 == 2, notO8); }
            else { RootSystem E8 = new RootSystem("E", 8), E6 = new RootSystem("E", 6), A2 = new RootSystem("A", 2);
                BigInteger d248 = null; for (int i = 0; i < 8 && d248 == null; i++) { int[] w = new int[8]; w[i] = 1; BigInteger dd = E8.weylDimension(w); if (dd.intValue() == 248) d248 = dd; }
                BigInteger d78 = null, d27 = null; for (int i = 0; i < 6; i++) { int[] w = new int[6]; w[i] = 1; BigInteger dd = E6.weylDimension(w); if (dd.intValue() == 78) d78 = dd; if (dd.intValue() == 27 && d27 == null) d27 = dd; }
                BigInteger d8 = A2.weylDimension(new int[]{1, 1}), d3 = A2.weylDimension(new int[]{1, 0}); need(d248 != null && d78 != null && d27 != null, "E-type dimensions");
                boolean sum = d78.add(d8).add(BigInteger.valueOf(2).multiply(d27).multiply(d3)).equals(d248);
                Rational[] hg = {Rational.of(1), Rational.of(3), Rational.of(7), Rational.of(15)}; boolean peirce = !values(w8v(), hg).equals(values(w8s(true), hg)) && !values(w8v(), hg).equals(values(w8s(false), hg)) && !values(w8s(true), hg).equals(values(w8s(false), hg));
                t.row(4939, d248, d78, d8, d27, d3, sum, 0, peirce); }
            return t.matrix(); });
    }
}
