package mathematics.numbers;

import mathematics.core.MathFailure;

import java.io.Serializable;
import java.util.Arrays;

/**
 * Session 69 (T2840-T2842): exact bioctonions O_C = Q(i) tensor O_Q. Coordinates are eight Gaussian rationals in the existing
 * Cayley-Dickson basis 1,i,j,k,l,il,jl,kl of {@link RationalOctonion}; the product is the complex-bilinear extension of the native
 * octonion product (its basis table is read from {@link RationalOctonion#multiply}, never retyped). Three involutions are kept distinct:
 * complex conjugation (antilinear, fixes the octonion units), octonionic conjugation (complex-linear) and their composite (dagger).
 * The quadratic norm n(x)=sum x_k^2 is complex BILINEAR, not a positive Hermitian norm; O_C has zero divisors.
 */
public final class Bioctonion implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int[][] INDEX = new int[8][8];
    private static final int[][] SIGN = new int[8][8];
    static {
        for (int a = 0; a < 8; a++) for (int b = 0; b < 8; b++) {
            RationalOctonion p = unitOctonion(a).multiply(unitOctonion(b));
            int found = -1;
            for (int k = 0; k < 8; k++) if (p.coordinate(k).signum() != 0) { if (found >= 0) throw new IllegalStateException("Octonion basis product is not a signed unit"); found = k; }
            INDEX[a][b] = found; SIGN[a][b] = p.coordinate(found).signum();
            Rational v = p.coordinate(found); if (!v.equals(Rational.ONE) && !v.equals(Rational.of(-1))) throw new IllegalStateException("Octonion basis product is not a signed unit");
        }
    }
    private static RationalOctonion unitOctonion(int k) { Rational[] c = new Rational[8]; Arrays.fill(c, Rational.ZERO); c[k] = Rational.ONE; return new RationalOctonion(c); }
    public static final Bioctonion ZERO = new Bioctonion(zeros());
    public static final Bioctonion ONE = unit(0);
    private final RationalComplex[] c;

    public Bioctonion(RationalComplex... coordinates) {
        if (coordinates.length != 8) throw MathFailure.invalid("A bioctonion has exactly eight Q(i) coordinates");
        c = coordinates.clone(); for (RationalComplex z : c) if (z == null) throw MathFailure.invalid("Null bioctonion coordinate");
    }
    private static RationalComplex[] zeros() { RationalComplex[] z = new RationalComplex[8]; Arrays.fill(z, new RationalComplex(Rational.ZERO, Rational.ZERO)); return z; }
    public static Bioctonion unit(int k) { RationalComplex[] z = zeros(); z[k] = new RationalComplex(Rational.ONE, Rational.ZERO); return new Bioctonion(z); }
    public static Bioctonion of(RationalOctonion real, RationalOctonion imaginary) { RationalComplex[] z = new RationalComplex[8]; for (int k = 0; k < 8; k++) z[k] = new RationalComplex(real.coordinate(k), imaginary.coordinate(k)); return new Bioctonion(z); }
    /** Signed index of e_a e_b = SIGN * e_INDEX in the native octonion basis. */
    public static int productIndex(int a, int b) { return INDEX[a][b]; }
    public static int productSign(int a, int b) { return SIGN[a][b]; }
    public RationalComplex coordinate(int k) { return c[k]; }
    public RationalComplex[] coordinates() { return c.clone(); }
    public Bioctonion add(Bioctonion o) { RationalComplex[] z = new RationalComplex[8]; for (int k = 0; k < 8; k++) z[k] = c[k].add(o.c[k]); return new Bioctonion(z); }
    public Bioctonion subtract(Bioctonion o) { return add(o.scale(new RationalComplex(Rational.of(-1), Rational.ZERO))); }
    public Bioctonion scale(RationalComplex s) { RationalComplex[] z = new RationalComplex[8]; for (int k = 0; k < 8; k++) z[k] = c[k].multiply(s); return new Bioctonion(z); }
    /** Complex-bilinear extension of the native octonion product. */
    public Bioctonion multiply(Bioctonion o) {
        RationalComplex[] z = zeros();
        for (int a = 0; a < 8; a++) { if (isZero(c[a])) continue; for (int b = 0; b < 8; b++) { if (isZero(o.c[b])) continue; RationalComplex p = c[a].multiply(o.c[b]); z[INDEX[a][b]] = SIGN[a][b] > 0 ? z[INDEX[a][b]].add(p) : z[INDEX[a][b]].subtract(p); } }
        return new Bioctonion(z);
    }
    /** Complex conjugation x^* (antilinear; fixes octonion units). */
    public Bioctonion complexConjugate() { RationalComplex[] z = new RationalComplex[8]; for (int k = 0; k < 8; k++) z[k] = c[k].conjugate(); return new Bioctonion(z); }
    /** Octonionic conjugation x-bar (complex linear). */
    public Bioctonion octonionConjugate() { RationalComplex[] z = new RationalComplex[8]; z[0] = c[0]; for (int k = 1; k < 8; k++) z[k] = c[k].negate(); return new Bioctonion(z); }
    /** The composite used in dagger: octonionic and complex conjugation. */
    public Bioctonion dagger() { return octonionConjugate().complexConjugate(); }
    /** Complex-bilinear quadratic norm n(x) = x x-bar = sum x_k^2 (NOT a positive Hermitian norm). */
    public RationalComplex bilinearNorm() { RationalComplex s = new RationalComplex(Rational.ZERO, Rational.ZERO); for (RationalComplex z : c) s = s.add(z.multiply(z)); return s; }
    /** Complex-linear trace t(x) = x + x-bar = 2 x_0. */
    public RationalComplex trace() { return c[0].add(c[0]); }
    /** Associator (xy)z - x(yz). */
    public static Bioctonion associator(Bioctonion x, Bioctonion y, Bioctonion z) { return x.multiply(y).multiply(z).subtract(x.multiply(y.multiply(z))); }
    public boolean isZero() { for (RationalComplex z : c) if (!isZero(z)) return false; return true; }
    private static boolean isZero(RationalComplex z) { return z.real.signum() == 0 && z.imaginary.signum() == 0; }
    @Override public boolean equals(Object o) { return o instanceof Bioctonion && Arrays.equals(c, ((Bioctonion) o).c); }
    @Override public int hashCode() { return Arrays.hashCode(c); }
    @Override public String toString() { return "Bioctonion" + Arrays.toString(c); }
}
