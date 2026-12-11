package mathematics.numbers;

import mathematics.linear.RationalMatrix;

import java.io.Serializable;

/**
 * Exact Euclidean propagator of the implemented finite Dirac operator.
 *
 * <p>Because {@code D^2 = I}, the operator {@code D^2 + m^2} is the scalar
 * {@code (1 + m^2) I}, so the propagator is</p>
 * <pre>
 *   G(m^2) = (D^2 + m^2)^{-1} = I / (1 + m^2).
 * </pre>
 *
 * <p>This is a genuine exact solution of the propagator equation for the finite triple,
 * verified by multiplying the actual matrices. It also records an honest limitation: the
 * finite operator has no zero eigenvalue, so there is no massless pole. A continuum
 * propagator with a lightlike pole is not produced by this construction.</p>
 */
public final class FinitePropagatorAudit implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final FinitePropagatorAudit MODEL =
            new FinitePropagatorAudit(FiniteSpectralActionAudit.model());

    private final FiniteSpectralActionAudit audit;
    private final int dimension;

    private FinitePropagatorAudit(FiniteSpectralActionAudit audit) {
        this.audit = audit;
        this.dimension = audit.dimension();
    }

    public static FinitePropagatorAudit model() { return MODEL; }

    public int dimension() { return dimension; }

    /** The exact Euclidean propagator {@code I/(1+m^2)} for {@code m^2 >= 0}. */
    public RationalMatrix propagator(Rational massSquared) {
        if (massSquared.signum() < 0) {
            throw new IllegalArgumentException("the finite propagator is defined here for m^2 >= 0");
        }
        Rational denominator = Rational.ONE.add(massSquared);
        return identity(dimension).scale(Rational.ONE.divide(denominator));
    }

    /** Verifies {@code (D^2 + m^2 I) G(m^2) = I} with the actual matrices. */
    public boolean satisfiesPropagatorEquation(Rational massSquared) {
        RationalMatrix operator = audit.diracSquared()
                .add(identity(dimension).scale(massSquared));
        return operator.multiply(propagator(massSquared)).equals(identity(dimension));
    }

    /** True when the propagator is a scalar multiple of the identity. */
    public boolean isScalar(Rational massSquared) {
        RationalMatrix value = propagator(massSquared);
        Rational diagonal = value.get(0, 0);
        for (int r = 0; r < dimension; r++) {
            for (int c = 0; c < dimension; c++) {
                Rational expected = r == c ? diagonal : Rational.ZERO;
                if (!value.get(r, c).equals(expected)) return false;
            }
        }
        return true;
    }

    /**
     * The finite operator has no zero eigenvalue ({@code D^2 = I}), so no massless pole
     * exists in this model.
     */
    public boolean hasMasslessPole() {
        return !audit.diracIsInvolution();
    }

    private static RationalMatrix identity(int size) {
        Rational[][] entries = new Rational[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                entries[r][c] = r == c ? Rational.ONE : Rational.ZERO;
            }
        }
        return new RationalMatrix(entries);
    }
}
