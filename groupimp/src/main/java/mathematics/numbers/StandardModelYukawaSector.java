package mathematics.numbers;

import java.io.Serializable;

/**
 * Exact tree-level relation between a supplied Yukawa coupling and a fermion mass after
 * electroweak symmetry breaking.
 *
 * <p>With the Higgs doublet written as {@code (0, (v + h)/sqrt 2)}, a Yukawa term
 * {@code y fbar_L phi f_R} produces {@code m_f = y_f v / sqrt 2}, hence</p>
 * <pre>
 *   m_f^2 = y_f^2 v^2 / 2,        y_f^2 = 2 m_f^2 / v^2.
 * </pre>
 *
 * <p>The Yukawa couplings themselves are supplied (they are the fitted fermion masses in
 * disguise); only the conversion and its exact inverse are claimed here. Generation
 * mixing requires the separate CKM audit, and the physical values are not derived from
 * CCDR.</p>
 */
public final class StandardModelYukawaSector implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Rational vSquared;

    private StandardModelYukawaSector(Rational vSquared) {
        this.vSquared = vSquared;
    }

    public static StandardModelYukawaSector of(Rational vacuumExpectationValueSquared) {
        if (vacuumExpectationValueSquared.signum() <= 0) {
            throw new IllegalArgumentException("v^2 must be positive");
        }
        return new StandardModelYukawaSector(vacuumExpectationValueSquared);
    }

    public Rational vSquared() { return vSquared; }

    /** {@code m_f^2 = y_f^2 v^2 / 2}. */
    public Rational massSquared(Rational yukawa) {
        return yukawa.multiply(yukawa).multiply(vSquared).divide(Rational.of(2));
    }

    /** The inverse relation {@code y_f^2 = 2 m_f^2 / v^2}. */
    public Rational yukawaSquared(Rational massSquared) {
        if (massSquared.signum() < 0) throw new IllegalArgumentException("m^2 must be non-negative");
        return Rational.of(2).multiply(massSquared).divide(vSquared);
    }

    /** Exact squared mass ratio {@code m_1^2 / m_2^2 = y_1^2 / y_2^2}, independent of v. */
    public Rational massSquaredRatio(Rational firstYukawa, Rational secondYukawa) {
        if (secondYukawa.signum() == 0) throw new IllegalArgumentException("the second Yukawa is zero");
        return firstYukawa.multiply(firstYukawa)
                .divide(secondYukawa.multiply(secondYukawa));
    }

    public boolean isMassless(Rational yukawa) { return yukawa.signum() == 0; }

    /** Round trip: applying both exact relations returns the original Yukawa square. */
    public boolean roundTrips(Rational yukawa) {
        return yukawaSquared(massSquared(yukawa)).equals(yukawa.multiply(yukawa));
    }

    public double mass(Rational yukawa) {
        Rational squared = massSquared(yukawa);
        return Math.sqrt(squared.numerator().doubleValue() / squared.denominator().doubleValue());
    }
}
