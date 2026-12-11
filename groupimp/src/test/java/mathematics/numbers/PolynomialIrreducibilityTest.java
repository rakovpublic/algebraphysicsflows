package mathematics.numbers;

import mathematics.calculus.Polynomial;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact regression tests for {@link PolynomialIrreducibility}.
 *
 * <p>The reducible quartic used here is the minimal polynomial of a generic
 * element of the centroid of a 12-dimensional ideal that splits as a direct sum
 * of two 6-dimensional ideals.  It factors as
 * {@code (x^2 - 6x + 10)(x^2 - 14x + 74)}.  A classifier that misses it would
 * wrongly certify a field centroid; the test therefore pins the transposed
 * Vandermonde fix and the completeness of the Kronecker enumeration.</p>
 */
public class PolynomialIrreducibilityTest {

    private static Polynomial polynomial(long... coefficients) {
        Rational[] values = new Rational[coefficients.length];
        for (int i = 0; i < coefficients.length; i++) {
            values[i] = Rational.of(coefficients[i]);
        }
        return new Polynomial(values);
    }

    @Test
    public void theQuadraticFieldPolynomialIsIrreducible() {
        Polynomial q = polynomial(10, -6, 1);
        assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE,
                PolynomialIrreducibility.classify(q));
        assertTrue(PolynomialIrreducibility.isIrreducible(q));
    }

    @Test
    public void aReducibleQuarticIsNotMisclassifiedAsIrreducible() {
        // (x^2 - 6x + 10)(x^2 - 14x + 74)
        Polynomial quartic = polynomial(740, -584, 168, -20, 1);
        assertEquals(PolynomialIrreducibility.Status.REDUCIBLE,
                PolynomialIrreducibility.classify(quartic));
        assertFalse(PolynomialIrreducibility.isIrreducible(quartic));
    }

    @Test
    public void aProductOfTwoIrreducibleQuadraticsIsReducible() {
        // (x^2 + 1)(x^2 + 2) = x^4 + 3x^2 + 2 has no rational root.
        Polynomial quartic = polynomial(2, 0, 3, 0, 1);
        assertEquals(PolynomialIrreducibility.Status.REDUCIBLE,
                PolynomialIrreducibility.classify(quartic));
    }

    @Test
    public void genuineIrreducibleQuarticsAreRecognised() {
        // x^4 + 1 is irreducible over Q.
        assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(1, 0, 0, 0, 1)));
        // x^4 - x - 1 is irreducible over Q.
        assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(-1, -1, 0, 0, 1)));
        // x^4 - 2 is irreducible by Eisenstein at 2.
        assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(-2, 0, 0, 0, 1)));
    }

    @Test
    public void aDifferenceOfSquaresQuarticIsReducible() {
        // x^4 - 4 = (x^2 - 2)(x^2 + 2)
        assertEquals(PolynomialIrreducibility.Status.REDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(-4, 0, 0, 0, 1)));
    }

    @Test
    public void linearAndCubicControlsBehave() {
        assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(-3, 1)));
        // x^3 - 2 is irreducible (Eisenstein at 2).
        assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(-2, 0, 0, 1)));
        // x^3 - x = x(x - 1)(x + 1).
        assertEquals(PolynomialIrreducibility.Status.REDUCIBLE,
                PolynomialIrreducibility.classify(polynomial(0, -1, 0, 1)));
    }
}
