package mathematics.numbers;

import mathematics.linear.ComplexRationalMatrix;
import mathematics.linear.RationalMatrix;

import java.io.Serializable;

/**
 * Exact audit of a three-generation CKM mixing matrix in the standard parametrisation.
 *
 * <p>The three mixing angles and the CP phase are <b>supplied</b>, exactly as they are
 * fitted in the Standard Model; this class does not derive them from CCDR. What it does
 * establish is exact mathematics: the parametrised matrix is unitary over {@code Q(i)},
 * and its Jarlskog invariant agrees with the closed-form product
 * {@code c12 c23 c13^2 s12 s23 s13 sin(delta)}. A real mixing matrix (zero phase) has
 * vanishing Jarlskog invariant, while a genuinely complex one need not.</p>
 *
 * <p>The phase is represented by an exact unit complex number {@code e^{i delta}}. For
 * the CP-violating example the phase is {@code i}, so {@code sin(delta) = 1}; this keeps
 * every entry in {@code Q(i)} without introducing transcendental numbers.</p>
 */
public final class CkmMixingAudit implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Rational c12, s12, c23, s23, c13, s13;
    private final RationalComplex phase;
    private final ComplexRationalMatrix matrix;

    private CkmMixingAudit(Rational c12, Rational s12, Rational c23, Rational s23,
            Rational c13, Rational s13, RationalComplex phase) {
        this.c12 = c12;
        this.s12 = s12;
        this.c23 = c23;
        this.s23 = s23;
        this.c13 = c13;
        this.s13 = s13;
        this.phase = phase;
        this.matrix = build();
    }

    /**
     * @param c12 cos(theta12), with {@code c12^2 + s12^2 = 1}
     * @param s12 sin(theta12)
     * @param c23 cos(theta23)
     * @param s23 sin(theta23)
     * @param c13 cos(theta13)
     * @param s13 sin(theta13)
     * @param phase {@code e^{i delta}}, required to have unit modulus
     */
    public static CkmMixingAudit standard(Rational c12, Rational s12, Rational c23,
            Rational s23, Rational c13, Rational s13, RationalComplex phase) {
        checkPythagorean("12", c12, s12);
        checkPythagorean("23", c23, s23);
        checkPythagorean("13", c13, s13);
        if (!phase.normSquared().equals(Rational.ONE)) {
            throw new IllegalArgumentException("the CP phase must have unit modulus");
        }
        return new CkmMixingAudit(c12, s12, c23, s23, c13, s13, phase);
    }

    /** A representative CP-violating matrix with rational angles and phase {@code i}. */
    public static CkmMixingAudit cpViolatingExample() {
        return standard(Rational.of(3, 5), Rational.of(4, 5),
                Rational.of(5, 13), Rational.of(12, 13),
                Rational.of(8, 17), Rational.of(15, 17),
                new RationalComplex(Rational.ZERO, Rational.ONE));
    }

    /** The same angles with real phase one; the resulting mixing is orthogonal. */
    public static CkmMixingAudit realExample() {
        return standard(Rational.of(3, 5), Rational.of(4, 5),
                Rational.of(5, 13), Rational.of(12, 13),
                Rational.of(8, 17), Rational.of(15, 17),
                new RationalComplex(Rational.ONE, Rational.ZERO));
    }

    public ComplexRationalMatrix matrix() { return matrix; }
    public RationalComplex phase() { return phase; }
    public Rational sinDelta() { return phase.imaginary; }

    public boolean isUnitary() {
        ComplexRationalMatrix identity = ComplexRationalMatrix.identity(3);
        return matrix.multiply(matrix.conjugateTranspose()).equals(identity)
                && matrix.conjugateTranspose().multiply(matrix).equals(identity);
    }

    /** {@code J = Im(V_us V_cb V_ub^* V_cs^*)}. */
    public Rational jarlskogInvariant() {
        RationalComplex product = matrix.get(0, 1)   // V_us
                .multiply(matrix.get(1, 2))          // V_cb
                .multiply(matrix.get(0, 2).conjugate()) // V_ub^*
                .multiply(matrix.get(1, 1).conjugate()); // V_cs^*
        return product.imaginary;
    }

    /** {@code c12 c23 c13^2 s12 s23 s13 sin(delta)}. */
    public Rational jarlskogClosedForm() {
        return c12.multiply(c23).multiply(c13).multiply(c13)
                .multiply(s12).multiply(s23).multiply(s13).multiply(phase.imaginary);
    }

    /** True when the mixing is real, in which case CP is conserved by the mixing matrix. */
    public boolean isReal() { return phase.imaginary.signum() == 0; }

    public boolean isOrthogonal() {
        if (!isReal()) return false;
        ComplexRationalMatrix product = matrix.multiply(matrix.conjugateTranspose());
        if (!product.equals(ComplexRationalMatrix.identity(3))) return false;
        ComplexRationalMatrix transposeProduct = matrix.multiply(transpose(matrix));
        return transposeProduct.equals(ComplexRationalMatrix.identity(3));
    }

    private static ComplexRationalMatrix transpose(ComplexRationalMatrix value) {
        Rational[][] real = new Rational[value.columns()][value.rows()];
        Rational[][] imaginary = new Rational[value.columns()][value.rows()];
        for (int r = 0; r < value.rows(); r++) {
            for (int c = 0; c < value.columns(); c++) {
                real[c][r] = value.get(r, c).real;
                imaginary[c][r] = value.get(r, c).imaginary;
            }
        }
        return new ComplexRationalMatrix(new RationalMatrix(real), new RationalMatrix(imaginary));
    }

    private ComplexRationalMatrix build() {
        RationalComplex[][] entries = new RationalComplex[3][3];
        entries[0][0] = real(c12.multiply(c13));
        entries[0][1] = real(s12.multiply(c13));
        entries[0][2] = scale(s13, phase.conjugate());

        entries[1][0] = real(s12.multiply(c23)).negate()
                .subtract(scale(c12.multiply(s23).multiply(s13), phase));
        entries[1][1] = real(c12.multiply(c23))
                .subtract(scale(s12.multiply(s23).multiply(s13), phase));
        entries[1][2] = real(s23.multiply(c13));

        entries[2][0] = real(s12.multiply(s23))
                .subtract(scale(c12.multiply(c23).multiply(s13), phase));
        entries[2][1] = real(c12.multiply(s23)).negate()
                .subtract(scale(s12.multiply(c23).multiply(s13), phase));
        entries[2][2] = real(c23.multiply(c13));

        Rational[][] realPart = new Rational[3][3];
        Rational[][] imaginaryPart = new Rational[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                realPart[r][c] = entries[r][c].real;
                imaginaryPart[r][c] = entries[r][c].imaginary;
            }
        }
        return new ComplexRationalMatrix(new RationalMatrix(realPart), new RationalMatrix(imaginaryPart));
    }

    private static RationalComplex real(Rational value) {
        return new RationalComplex(value, Rational.ZERO);
    }

    private static RationalComplex scale(Rational factor, RationalComplex value) {
        return new RationalComplex(factor.multiply(value.real), factor.multiply(value.imaginary));
    }

    private static void checkPythagorean(String label, Rational cosine, Rational sine) {
        if (!cosine.multiply(cosine).add(sine.multiply(sine)).equals(Rational.ONE)) {
            throw new IllegalArgumentException("angle " + label + " must satisfy c^2 + s^2 = 1");
        }
    }
}
