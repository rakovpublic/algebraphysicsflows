package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.io.Serializable;
import java.util.Arrays;

/**
 * Session 69 (T2801-T2805, T2833-T2835): an element of one carrier V_sigma of a registered Jordan pair. The pair is identified by its
 * code (1 = matrix control [1,p,q], 2 = Albert, 3 = bi-Cayley, 4 = literal bi-Cayley column reading); the carrier by sigma = +1 or -1.
 * Elements of different pairs or carriers are never silently combined: every operation checks pair code and sign and fails with a typed
 * {@link JordanPairStructure.Defect}.
 */
public final class JordanPairElement implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int[] pairCode; private final int sign; private final RationalComplex[] coords;

    public JordanPairElement(int[] pairCode, int sign, RationalComplex[] coords) {
        this.pairCode = pairCode.clone(); if (sign != 1 && sign != -1) throw JordanPairStructure.failure(JordanPairStructure.Defect.SIGN, "Carrier sign must be +1 or -1");
        this.sign = sign; int n = structure().dimension(sign);
        if (coords.length != n) throw JordanPairStructure.failure(JordanPairStructure.Defect.DIMENSION, "Carrier V" + (sign > 0 ? "+" : "-") + " of " + structure().name + " has dimension " + n);
        this.coords = coords.clone();
    }
    /** [pair code (, p, q), sign, re_0..re_{n-1}, im_0..im_{n-1}]. */
    public static JordanPairElement fromSpec(RationalVector v) {
        if (v.dimension() < 2) throw MathFailure.invalid("Supply [pair code (, p, q), sign, re..., im...]");
        int code = Session69Certificates.integer(v.get(0), "Pair code"); int off = code == 1 ? 3 : 1;
        int[] pc = code == 1 ? new int[]{1, Session69Certificates.integer(v.get(1), "p"), Session69Certificates.integer(v.get(2), "q")} : new int[]{code};
        int sign = Session69Certificates.integer(v.get(off), "Carrier sign");
        JordanPairStructure s = Session69Certificates.pair(pc); int n = s.dimension(sign == 1 ? 1 : -1);
        if (v.dimension() != off + 1 + 2 * n) throw JordanPairStructure.failure(JordanPairStructure.Defect.DIMENSION, "Expected " + (off + 1 + 2 * n) + " entries for " + s.name);
        RationalComplex[] c = new RationalComplex[n]; for (int i = 0; i < n; i++) c[i] = new RationalComplex(v.get(off + 1 + i), v.get(off + 1 + n + i));
        return new JordanPairElement(pc, sign, c);
    }
    public JordanPairStructure structure() { return Session69Certificates.pair(pairCode); }
    public int sign() { return sign; }
    public RationalComplex[] coordinates() { return coords.clone(); }
    public RationalVector coordinateVector() { Rational[] o = new Rational[2 * coords.length]; for (int i = 0; i < coords.length; i++) { o[i] = coords[i].real; o[coords.length + i] = coords[i].imaginary; } return new RationalVector(o); }
    private void samePair(JordanPairElement o) { if (!Arrays.equals(pairCode, o.pairCode)) throw JordanPairStructure.failure(JordanPairStructure.Defect.DIMENSION, "Elements belong to different Jordan pairs"); }
    public JordanPairElement add(JordanPairElement o) { samePair(o); if (o.sign != sign) throw JordanPairStructure.failure(JordanPairStructure.Defect.SIGN, "Cannot add elements of V+ and V-"); return new JordanPairElement(pairCode, sign, Qi.add(coords, o.coords)); }
    public JordanPairElement kappa() { return new JordanPairElement(pairCode, -sign, structure().kappa(sign, coords)); }
    /** Q_x y = {x,y,x}_sigma with x in V_sigma (this) and y in V_-sigma. */
    public JordanPairElement quadratic(JordanPairElement y) { samePair(y); if (y.sign != -sign) throw JordanPairStructure.failure(JordanPairStructure.Defect.SIGN, "Q_x y needs y in the opposite carrier"); return new JordanPairElement(pairCode, sign, structure().quadratic(sign, coords, y.coords)); }
    /** Realified matrix of D(x,y) = {x,y,.}_sigma on V_sigma. */
    public RationalMatrix dMatrix(JordanPairElement y) { samePair(y); if (y.sign != -sign) throw JordanPairStructure.failure(JordanPairStructure.Defect.SIGN, "D(x,y) needs y in the opposite carrier"); return new RationalMatrix(Qi.realify(structure().dOperator(sign, coords, y.coords))); }
    /** For x in V- (the hermitian triple W): [is tripotent, dim P1, dim P1/2, dim P0]. */
    public RationalVector peirceDimensions() {
        if (sign != -1) throw JordanPairStructure.failure(JordanPairStructure.Defect.SIGN, "The hermitian triple lives on V-");
        JordanPairStructure s = structure(); if (!JordanTripleAnalysis.isTripotent(s, coords)) return new RationalVector(Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO);
        JordanTripleAnalysis.Peirce p = JordanTripleAnalysis.peirce(s, coords); return new RationalVector(Rational.ONE, Rational.of(p.dim1), Rational.of(p.dimHalf), Rational.of(p.dim0));
    }
    @Override public boolean equals(Object o) { return o instanceof JordanPairElement && Arrays.equals(pairCode, ((JordanPairElement) o).pairCode) && sign == ((JordanPairElement) o).sign && Arrays.equals(coords, ((JordanPairElement) o).coords); }
    @Override public int hashCode() { return Arrays.hashCode(coords) * 31 + sign + 7 * Arrays.hashCode(pairCode); }
    @Override public String toString() { return structure().name + ".V" + (sign > 0 ? "+" : "-") + Arrays.toString(coords); }
}
