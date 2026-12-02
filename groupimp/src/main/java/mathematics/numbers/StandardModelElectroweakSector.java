package mathematics.numbers;

import java.io.Serializable;

/**
 * Exact tree-level electroweak sector for the Standard Model Higgs mechanism.
 *
 * <p><b>Inputs are supplied parameters, not CCDR outputs.</b> The class takes the
 * {@code SU(2)} and {@code U(1)} couplings, the quartic coupling and the tachyonic mass
 * parameter as exact rationals. Everything else is derived:</p>
 * <pre>
 *   V(x) = mu^2 x + lambda x^2,          x = phi^dagger phi,
 *   x_min = v^2 / 2 = -mu^2 / (2 lambda),
 *   m_H^2 = 2 lambda v^2 = -2 mu^2,
 *   m_W^2 = g^2 v^2 / 4,
 *   m_Z^2 = (g^2 + g'^2) v^2 / 4,
 *   m_photon^2 = 0,
 *   sin^2(theta_W) = g'^2 / (g^2 + g'^2),
 *   rho = m_W^2 / (m_Z^2 cos^2 theta_W) = 1.
 * </pre>
 *
 * <p>The rational arithmetic keeps the relations exact; the square roots that convert
 * squared masses to masses are exposed only as diagnostics. Nothing physical is fitted
 * here: the caller supplies the parameters.</p>
 */
public final class StandardModelElectroweakSector implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Rational g;
    private final Rational gPrime;
    private final Rational lambda;
    private final Rational muSquared;

    private StandardModelElectroweakSector(Rational g, Rational gPrime, Rational lambda,
            Rational muSquared) {
        this.g = g;
        this.gPrime = gPrime;
        this.lambda = lambda;
        this.muSquared = muSquared;
    }

    /**
     * @param g           SU(2) gauge coupling, positive
     * @param gPrime      U(1) gauge coupling, positive
     * @param lambda      Higgs quartic coupling, positive
     * @param muSquared   tachyonic mass parameter, strictly negative
     */
    public static StandardModelElectroweakSector of(Rational g, Rational gPrime, Rational lambda,
            Rational muSquared) {
        if (g.signum() <= 0) throw new IllegalArgumentException("g must be positive");
        if (gPrime.signum() <= 0) throw new IllegalArgumentException("g' must be positive");
        if (lambda.signum() <= 0) throw new IllegalArgumentException("lambda must be positive");
        if (muSquared.signum() >= 0) {
            throw new IllegalArgumentException("mu^2 must be negative for symmetry breaking");
        }
        return new StandardModelElectroweakSector(g, gPrime, lambda, muSquared);
    }

    public Rational g() { return g; }
    public Rational gPrime() { return gPrime; }
    public Rational lambda() { return lambda; }
    public Rational muSquared() { return muSquared; }

    /** {@code v^2 = -mu^2 / lambda}. */
    public Rational vSquared() { return muSquared.negate().divide(lambda); }

    /** The invariant {@code phi^dagger phi} at the minimum: {@code v^2 / 2}. */
    public Rational minimumInvariant() { return vSquared().divide(Rational.of(2)); }

    /** {@code V(x) = mu^2 x + lambda x^2}. */
    public Rational potential(Rational invariant) {
        return muSquared.multiply(invariant).add(lambda.multiply(invariant).multiply(invariant));
    }

    /** {@code V'(x) = mu^2 + 2 lambda x}. */
    public Rational potentialDerivative(Rational invariant) {
        return muSquared.add(Rational.of(2).multiply(lambda).multiply(invariant));
    }

    /** {@code V''(x) = 2 lambda}. */
    public Rational potentialSecondDerivative(Rational invariant) {
        return Rational.of(2).multiply(lambda);
    }

    public boolean minimumIsStationary() {
        return potentialDerivative(minimumInvariant()).signum() == 0;
    }

    public boolean minimumIsStable() {
        return potentialSecondDerivative(minimumInvariant()).signum() > 0;
    }

    /**
     * Physical Higgs mass squared: the curvature of the potential in the radial mode
     * {@code h} defined by {@code phi^dagger phi = (v + h)^2 / 2}. At the minimum
     * {@code V'(x_min) = 0}, so {@code d^2V/dh^2 = V''(x_min) v^2 = 2 lambda v^2}.
     */
    public Rational higgsMassSquared() {
        return potentialSecondDerivative(minimumInvariant()).multiply(vSquared());
    }

    /** {@code m_W^2 = g^2 v^2 / 4}. */
    public Rational wMassSquared() {
        return g.multiply(g).multiply(vSquared()).divide(Rational.of(4));
    }

    /** {@code m_Z^2 = (g^2 + g'^2) v^2 / 4}. */
    public Rational zMassSquared() {
        return g.multiply(g).add(gPrime.multiply(gPrime)).multiply(vSquared())
                .divide(Rational.of(4));
    }

    public Rational photonMassSquared() { return Rational.ZERO; }

    /** The tree-level difference {@code m_Z^2 - m_W^2 = g'^2 v^2 / 4}. */
    public Rational zMinusWMassSquared() {
        return zMassSquared().subtract(wMassSquared());
    }

    public Rational sinSquaredWeinbergAngle() {
        return gPrime.multiply(gPrime).divide(g.multiply(g).add(gPrime.multiply(gPrime)));
    }

    public Rational cosSquaredWeinbergAngle() {
        return g.multiply(g).divide(g.multiply(g).add(gPrime.multiply(gPrime)));
    }

    /** Tree-level rho parameter; equals one in the Standard Model. */
    public Rational rhoParameter() {
        return wMassSquared().divide(zMassSquared().multiply(cosSquaredWeinbergAngle()));
    }

    /** The relation {@code v^2 = 4 m_W^2 / g^2}, checked exactly. */
    public boolean vacuumRelationHolds() {
        return vSquared().equals(wMassSquared().multiply(Rational.of(4))
                .divide(g.multiply(g)));
    }

    public double vacuumExpectationValue() { return Math.sqrt(toDouble(vSquared())); }
    public double higgsMass() { return Math.sqrt(toDouble(higgsMassSquared())); }
    public double wMass() { return Math.sqrt(toDouble(wMassSquared())); }
    public double zMass() { return Math.sqrt(toDouble(zMassSquared())); }

    private static double toDouble(Rational value) {
        return value.numerator().doubleValue() / value.denominator().doubleValue();
    }
}
