package operations;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.FinitePropagatorAudit;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** Exact checks of the finite Euclidean propagator. */
public final class FinitePropagatorAuditTest {

    @Test
    public void thePropagatorIsTheScalarInverse() {
        FinitePropagatorAudit audit = FinitePropagatorAudit.model();
        assertEquals(128, audit.dimension());
        RationalMatrix propagator = audit.propagator(Rational.of(3));
        assertEquals(Rational.of(1, 4), propagator.get(0, 0));
        assertEquals(Rational.of(1, 4), propagator.get(127, 127));
        assertEquals(Rational.ZERO, propagator.get(0, 1));
        assertTrue(audit.isScalar(Rational.of(3)));
        assertTrue(audit.isScalar(Rational.ZERO));
    }

    @Test
    public void thePropagatorEquationHoldsExactly() {
        FinitePropagatorAudit audit = FinitePropagatorAudit.model();
        assertTrue("(D^2 + 3 I) G(3) = I", audit.satisfiesPropagatorEquation(Rational.of(3)));
        assertTrue("(D^2) G(0) = I", audit.satisfiesPropagatorEquation(Rational.ZERO));
        assertTrue(audit.satisfiesPropagatorEquation(Rational.of(7, 2)));
        assertTrue(audit.satisfiesPropagatorEquation(Rational.of(99)));
    }

    @Test
    public void thereIsNoMasslessPoleInTheFiniteModel() {
        FinitePropagatorAudit audit = FinitePropagatorAudit.model();
        assertFalse("D^2 = I has no zero eigenvalue", audit.hasMasslessPole());
        assertEquals(Rational.ONE, audit.propagator(Rational.ZERO).get(0, 0));
    }

    @Test
    public void unphysicalMassSquaredIsRejected() {
        try {
            FinitePropagatorAudit.model().propagator(Rational.of(-1));
            org.junit.Assert.fail("negative m^2 is outside the stated domain");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("m^2"));
        }
    }
}
