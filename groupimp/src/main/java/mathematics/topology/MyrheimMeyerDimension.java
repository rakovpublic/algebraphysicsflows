package mathematics.topology;

import mathematics.numbers.Rational;

/**
 * Myrheim–Meyer causal-set dimension estimator.
 *
 * <p>For a Poisson sprinkling into a d-dimensional Minkowski causal diamond, the
 * expected relation ratio is</p>
 * <pre>
 *   &lt;C_2&gt; / &lt;C_1&gt;^2 = Gamma(d+1) Gamma(d/2) / (4 Gamma(3d/2)),
 * </pre>
 * <p>and the ordering fraction (the fraction of pairs that are related) is twice that
 * ratio. The estimator inverts the ordering fraction. Exact rational values are provided
 * for integer dimensions 1..5; the general inversion is numerical, as it necessarily is.</p>
 *
 * <p>This is a dimension <em>estimator</em> for manifold-like causal sets. It is not a
 * theorem that an arbitrary finite poset has an integer dimension, and the repository
 * does not establish a continuum limit.</p>
 */
public final class MyrheimMeyerDimension {
    private MyrheimMeyerDimension() {}

    /** Exact ordering fraction f(d) for d = 1,...,5. */
    public static Rational orderingFractionExact(int dimension) {
        switch (dimension) {
            case 1: return Rational.ONE;
            case 2: return Rational.of(1, 2);
            case 3: return Rational.of(8, 35);
            case 4: return Rational.of(1, 10);
            case 5: return Rational.of(128, 3003);
            default:
                throw new IllegalArgumentException(
                        "exact ordering fraction is tabulated only for dimensions 1..5");
        }
    }

    /** Exact relation ratio &lt;C_2&gt;/&lt;C_1&gt;^2 for d = 1,...,5. */
    public static Rational relationRatioExact(int dimension) {
        return orderingFractionExact(dimension).divide(Rational.of(2));
    }

    /**
     * Ordering fraction for real dimension d, evaluated with the log-Gamma function.
     * Monotonically decreasing from 1 at d = 1 towards 0.
     */
    public static double orderingFraction(double dimension) {
        if (dimension <= 0) throw new IllegalArgumentException("dimension must be positive");
        double log = logGamma(dimension + 1) + logGamma(dimension / 2.0)
                - logGamma(3.0 * dimension / 2.0) - Math.log(4.0);
        return 2.0 * Math.exp(log);
    }

    /**
     * Inverts the exact continuum ordering fraction. Returns the unique d with
     * {@code orderingFraction(d) = fraction}. A value of 0 is outside the
     * manifold-like range and is reported as {@link Double#NaN}.
     */
    public static double dimensionFromOrderingFraction(double fraction) {
        if (!(fraction > 0.0) || fraction > 1.0) return Double.NaN;
        double low = 0.01, high = 64.0;
        for (int i = 0; i < 200; i++) {
            double mid = 0.5 * (low + high);
            if (orderingFraction(mid) > fraction) low = mid;
            else high = mid;
        }
        return 0.5 * (low + high);
    }

    /** Lanczos approximation to log Gamma for positive real arguments. */
    static double logGamma(double x) {
        double[] coefficients = {
                676.5203681218851, -1259.1392167224028, 771.32342877765313,
                -176.61502916214059, 12.507343278686905, -0.13857109526572012,
                9.9843695780195716e-6, 1.5056327351493116e-7
        };
        if (x < 0.5) {
            // Reflection formula; not needed for the positive arguments used here.
            return Math.log(Math.PI / Math.sin(Math.PI * x)) - logGamma(1.0 - x);
        }
        x -= 1.0;
        double a = 0.99999999999980993;
        double t = x + 7.5;
        for (int i = 0; i < coefficients.length; i++) {
            a += coefficients[i] / (x + i + 1.0);
        }
        return 0.5 * Math.log(2.0 * Math.PI) + (x + 0.5) * Math.log(t) - t + Math.log(a);
    }
}
