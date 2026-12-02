package operations;

import mathematics.numbers.Rational;
import mathematics.numbers.StandardModelElectroweakSector;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact checks of the tree-level Higgs/electroweak relations.
 *
 * <p>The couplings are supplied rational numbers. Every asserted mass, angle and
 * parameter is derived from them by the class and independently recomputed in the test
 * from the defining formulas; no measured value is inserted.</p>
 */
public final class StandardModelElectroweakSectorTest {

    private static StandardModelElectroweakSector sample() {
        return StandardModelElectroweakSector.of(Rational.of(1, 2), Rational.of(1, 3),
                Rational.of(1, 8), Rational.of(-1));
    }

    private static double value(Rational rational) {
        return rational.numerator().doubleValue() / rational.denominator().doubleValue();
    }

    @Test
    public void theVacuumIsTheStationaryMinimumOfThePotential() {
        StandardModelElectroweakSector sector = sample();
        assertEquals("v^2 = -mu^2/lambda", Rational.of(8), sector.vSquared());
        assertEquals("x_min = v^2/2", Rational.of(4), sector.minimumInvariant());
        assertTrue(sector.minimumIsStationary());
        assertTrue(sector.minimumIsStable());
        assertEquals(Rational.ZERO, sector.potentialDerivative(sector.minimumInvariant()));
        assertEquals("V'' = 2 lambda", Rational.of(1, 4),
                sector.potentialSecondDerivative(sector.minimumInvariant()));
        assertEquals("V(x_min) = -mu^4/(4 lambda)", Rational.of(-2),
                sector.potential(sector.minimumInvariant()));
        // The stationary point is a minimum, not a maximum: V is larger on both sides.
        assertTrue(sector.potential(sector.minimumInvariant().add(Rational.ONE))
                .compareTo(sector.potential(sector.minimumInvariant())) > 0);
        assertTrue(sector.potential(sector.minimumInvariant().subtract(Rational.ONE))
                .compareTo(sector.potential(sector.minimumInvariant())) > 0);
    }

    @Test
    public void theHiggsMassIsTheCurvatureOfThePotential() {
        StandardModelElectroweakSector sector = sample();
        // m_H^2 = 2 lambda v^2 = 2 * (1/8) * 8 = 2.
        assertEquals(Rational.of(2), sector.higgsMassSquared());
        // The same value follows from m_H^2 = -2 mu^2.
        assertEquals(Rational.of(2), Rational.of(-2).multiply(sector.muSquared()));
        assertEquals(Math.sqrt(2.0), sector.higgsMass(), 1e-12);
    }

    @Test
    public void gaugeBosonMassesFollowFromTheVacuumExpectationValue() {
        StandardModelElectroweakSector sector = sample();
        // m_W^2 = g^2 v^2 / 4 = (1/4)*8/4 = 1/2.
        assertEquals(Rational.of(1, 2), sector.wMassSquared());
        // m_Z^2 = (g^2 + g'^2) v^2 / 4 = (13/36)*8/4 = 13/18.
        assertEquals(Rational.of(13, 18), sector.zMassSquared());
        assertEquals(Rational.ZERO, sector.photonMassSquared());
        // The massless photon is the orthogonal combination; m_Z^2 - m_W^2 = g'^2 v^2/4.
        assertEquals(Rational.of(2, 9), sector.zMinusWMassSquared());
        assertEquals(sector.gPrime().multiply(sector.gPrime()).multiply(sector.vSquared())
                .divide(Rational.of(4)), sector.zMinusWMassSquared());
        assertTrue(sector.vacuumRelationHolds());
        assertEquals(sector.vacuumExpectationValue(),
                2.0 * sector.wMass() / value(sector.g()), 1e-12);
    }

    @Test
    public void theWeinbergAngleAndRhoParameterAreExact() {
        StandardModelElectroweakSector sector = sample();
        // sin^2 theta_W = (1/9) / (1/4 + 1/9) = 4/13.
        assertEquals(Rational.of(4, 13), sector.sinSquaredWeinbergAngle());
        assertEquals(Rational.of(9, 13), sector.cosSquaredWeinbergAngle());
        assertEquals(Rational.ONE, sector.sinSquaredWeinbergAngle()
                .add(sector.cosSquaredWeinbergAngle()));
        assertEquals("tree-level rho = 1", Rational.ONE, sector.rhoParameter());
        assertEquals(1.0, value(sector.rhoParameter()), 0.0);
    }

    @Test
    public void unphysicalParameterChoicesAreRejected() {
        try {
            StandardModelElectroweakSector.of(Rational.ZERO, Rational.ONE, Rational.ONE, Rational.of(-1));
            org.junit.Assert.fail("g must be positive");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("g must be positive"));
        }
        try {
            StandardModelElectroweakSector.of(Rational.ONE, Rational.ONE, Rational.ONE, Rational.ONE);
            org.junit.Assert.fail("mu^2 must be negative");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("negative"));
        }
        try {
            StandardModelElectroweakSector.of(Rational.ONE, Rational.ONE, Rational.of(-1), Rational.of(-1));
            org.junit.Assert.fail("lambda must be positive");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("lambda"));
        }
        assertFalse(sample().vSquared().signum() < 0);
    }
}
