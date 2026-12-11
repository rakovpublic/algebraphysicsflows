package operations;

import mathematics.numbers.CkmMixingAudit;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact checks of the CKM parametrisation. The angles and phase are supplied; unitarity
 * and the Jarlskog identity are mathematical consequences.
 */
public final class CkmMixingAuditTest {

    @Test
    public void theCpViolatingParametrisationIsExactlyUnitary() {
        CkmMixingAudit ckm = CkmMixingAudit.cpViolatingExample();
        assertTrue(ckm.isUnitary());
        assertFalse(ckm.isReal());
        assertEquals(Rational.ONE, ckm.sinDelta());
        // V_ub = s13 e^{-i delta} = -i * 15/17 for delta with e^{i delta} = i.
        assertEquals(new RationalComplex(Rational.ZERO, Rational.of(-15, 17)),
                ckm.matrix().get(0, 2));
        assertEquals(new RationalComplex(Rational.of(24, 85), Rational.ZERO),
                ckm.matrix().get(0, 0));
    }

    @Test
    public void theJarlskogInvariantMatchesTheClosedForm() {
        CkmMixingAudit ckm = CkmMixingAudit.cpViolatingExample();
        Rational jarlskog = ckm.jarlskogInvariant();
        assertEquals(Rational.of(27648, 830297), jarlskog);
        assertFalse("the representative mixing violates CP", jarlskog.signum() == 0);
        assertEquals(ckm.jarlskogClosedForm(), jarlskog);
    }

    @Test
    public void aRealMixingMatrixIsOrthogonalAndConservesCp() {
        CkmMixingAudit ckm = CkmMixingAudit.realExample();
        assertTrue(ckm.isUnitary());
        assertTrue(ckm.isOrthogonal());
        assertTrue(ckm.isReal());
        assertEquals(Rational.ZERO, ckm.sinDelta());
        assertEquals(Rational.ZERO, ckm.jarlskogInvariant());
        assertEquals(Rational.ZERO, ckm.jarlskogClosedForm());
    }

    @Test
    public void invalidAnglesAndPhasesAreRejected() {
        try {
            CkmMixingAudit.standard(Rational.of(1, 2), Rational.of(1, 2),
                    Rational.of(5, 13), Rational.of(12, 13),
                    Rational.of(8, 17), Rational.of(15, 17),
                    new RationalComplex(Rational.ONE, Rational.ZERO));
            org.junit.Assert.fail("c^2 + s^2 must equal one");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("c^2 + s^2"));
        }
        try {
            CkmMixingAudit.standard(Rational.of(3, 5), Rational.of(4, 5),
                    Rational.of(5, 13), Rational.of(12, 13),
                    Rational.of(8, 17), Rational.of(15, 17),
                    new RationalComplex(Rational.ONE, Rational.ONE));
            org.junit.Assert.fail("the phase must have unit modulus");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("unit modulus"));
        }
    }
}
