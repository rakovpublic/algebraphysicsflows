package operations;

import mathematics.numbers.Rational;
import mathematics.numbers.StandardModelYukawaSector;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** Exact checks of the Yukawa-to-mass relation. All couplings are supplied rationals. */
public final class StandardModelYukawaSectorTest {

    @Test
    public void theMassRelationAndItsInverseAreExact() {
        StandardModelYukawaSector sector = StandardModelYukawaSector.of(Rational.of(8));
        assertEquals(Rational.of(1, 2500), sector.massSquared(Rational.of(1, 100)));
        assertEquals(Rational.of(1, 25), sector.massSquared(Rational.of(1, 10)));
        assertEquals(Rational.of(1, 10000),
                sector.yukawaSquared(sector.massSquared(Rational.of(1, 100))));
        assertTrue(sector.roundTrips(Rational.of(1, 100)));
        assertTrue(sector.roundTrips(Rational.of(7, 3)));
        assertEquals(0.02, sector.mass(Rational.of(1, 100)), 1e-12);
    }

    @Test
    public void massRatiosAreIndependentOfTheVacuumExpectationValue() {
        StandardModelYukawaSector first = StandardModelYukawaSector.of(Rational.of(8));
        StandardModelYukawaSector second = StandardModelYukawaSector.of(Rational.of(18));
        Rational squaredRatio = Rational.of(100);
        assertEquals(squaredRatio, first.massSquaredRatio(Rational.of(1, 10), Rational.of(1, 100)));
        assertEquals(squaredRatio, second.massSquaredRatio(Rational.of(1, 10), Rational.of(1, 100)));
        assertEquals(squaredRatio, first.massSquared(Rational.of(1, 10))
                .divide(first.massSquared(Rational.of(1, 100))));
    }

    @Test
    public void zeroYukawaGivesAVanishingMassAndInvalidInputIsRejected() {
        StandardModelYukawaSector sector = StandardModelYukawaSector.of(Rational.of(8));
        assertTrue(sector.isMassless(Rational.ZERO));
        assertEquals(Rational.ZERO, sector.massSquared(Rational.ZERO));
        assertFalse(sector.isMassless(Rational.of(1, 100)));
        try {
            StandardModelYukawaSector.of(Rational.ZERO);
            org.junit.Assert.fail("v^2 must be positive");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("v^2"));
        }
        try {
            sector.yukawaSquared(Rational.of(-1));
            org.junit.Assert.fail("a squared mass cannot be negative");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("m^2"));
        }
        try {
            sector.massSquaredRatio(Rational.ONE, Rational.ZERO);
            org.junit.Assert.fail("a vanishing denominator must be rejected");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("Yukawa"));
        }
    }
}
