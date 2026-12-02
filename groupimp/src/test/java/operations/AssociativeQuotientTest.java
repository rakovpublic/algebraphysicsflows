package operations;

import mathematics.numbers.AssociativeQuotient;
import mathematics.numbers.FiniteDimensionalAlgebra;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalOctonion;
import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact tests of the E3 alternative: quotient by the associator ideal.
 *
 * <p>Two examples are used. First, a three-dimensional unital algebra with a single
 * nonzero associator, where the quotient is a genuine two-dimensional associative
 * algebra. Second, the rational octonions, which are simple; their associator ideal is
 * therefore the whole algebra and the quotient is zero. Both conclusions are derived by
 * the same exact construction, not assumed.</p>
 */
public final class AssociativeQuotientTest {

    @Test
    public void theThreeDimensionalWitnessQuotientsToATwoDimensionalAssociativeAlgebra() {
        FiniteDimensionalAlgebra algebra = witness();
        assertEquals(3, algebra.dimension());
        assertTrue(algebra.hasIdentity());
        assertFalse("the witness is deliberately nonassociative", algebra.isAssociative());

        Rational[] associator = algebra.associator(1, 1, 2);
        assertFalse("(x x) y - x (x y) = -y is nonzero", algebra.isZero(associator));

        AssociativeQuotient quotient = AssociativeQuotient.byAssociatorIdeal(algebra);
        assertEquals(1, quotient.idealDimension());
        assertEquals(2, quotient.quotientDimension());
        assertFalse(quotient.associatorIdealIsWholeAlgebra());
        assertTrue("the quotient is associative by construction", quotient.quotientIsAssociative());

        Rational[] projectionOfY = quotient.project(algebra.basisVector(2));
        assertArrayEquals(new Rational[]{Rational.ZERO, Rational.ZERO}, projectionOfY);
        assertTrue("the quotient retains an identity", quotient.quotient().hasIdentity());
        // x^2 = y is killed by the quotient, so the surviving x satisfies x^2 = 0.
        for (int k = 0; k < 2; k++) {
            assertEquals(Rational.ZERO, quotient.quotient().coefficient(1, 1, k));
        }
    }

    @Test
    public void theOctonionAssociatorIdealIsTheWholeAlgebra() {
        FiniteDimensionalAlgebra octonions = octonions();
        assertEquals(8, octonions.dimension());
        assertTrue(octonions.hasIdentity());
        assertFalse("the octonions are not associative", octonions.isAssociative());
        assertFalse("a concrete associator is nonzero",
                octonions.isZero(octonions.associator(1, 2, 4)));

        AssociativeQuotient quotient = AssociativeQuotient.byAssociatorIdeal(octonions);
        assertTrue("the octonions are simple, so the nonzero associator ideal is everything",
                quotient.associatorIdealIsWholeAlgebra());
        assertEquals(0, quotient.quotientDimension());
        assertTrue(quotient.quotientIsAssociative());
    }

    /**
     * Basis 1, x, y with x^2 = y, x y = y, y x = 0, y^2 = 0. Then
     * (x x) y - x (x y) = y y - x y = -y.
     */
    private static FiniteDimensionalAlgebra witness() {
        Rational[][][] constants = FiniteDimensionalAlgebra.cube(3);
        for (int i = 0; i < 3; i++) {
            constants[0][i][i] = Rational.ONE;
            constants[i][0][i] = Rational.ONE;
        }
        constants[1][1][2] = Rational.ONE;
        constants[1][2][2] = Rational.ONE;
        return new FiniteDimensionalAlgebra(constants);
    }

    private static FiniteDimensionalAlgebra octonions() {
        RationalOctonion[] basis = {
                RationalOctonion.ONE, RationalOctonion.I, RationalOctonion.J, RationalOctonion.K,
                RationalOctonion.L, RationalOctonion.IL, RationalOctonion.JL, RationalOctonion.KL
        };
        Rational[][][] constants = FiniteDimensionalAlgebra.cube(8);
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                RationalOctonion product = basis[i].multiply(basis[j]);
                for (int k = 0; k < 8; k++) constants[i][j][k] = product.coordinate(k);
            }
        }
        return new FiniteDimensionalAlgebra(constants);
    }
}
