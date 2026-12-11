package mathematics.numbers.bridges;

import mathematics.calculus.Polynomial;
import mathematics.calculus.RationalFunction;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalDixonZ2;
import mathematics.numbers.RationalOctonion;
import mathematics.numbers.RationalTwistedHahnSeries;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * The bridge is a restricted, non-faithful map, not the falsified full
 * embedding.  It is defined only on the complex scalar slice of the Dixon
 * algebra and is therefore tested only there.
 */
public class TwoTierBridgeTest {

    private static RationalTwistedHahnSeries target() {
        return new RationalTwistedHahnSeries(
                RationalFunction.of(new Polynomial(Rational.ONE)),
                RationalFunction.of(new Polynomial(Rational.ONE)),
                RationalFunction.of(new Polynomial(Rational.ONE)),
                RationalFunction.of(new Polynomial(Rational.ONE)));
    }

    @Test
    public void mapToHmnIsDefinedOnTheComplexScalarSlice() {
        TwoTierBridge bridge = new TwoTierBridge(target());
        RationalTwistedHahnSeries identity = bridge.mapToHmn(
                RationalDixonZ2.scalar(new RationalComplex(Rational.ONE, Rational.ZERO)));
        assertFalse(identity.isZero());

        RationalTwistedHahnSeries imaginary = bridge.mapToHmn(
                RationalDixonZ2.scalar(new RationalComplex(Rational.ZERO, Rational.ONE)));
        assertFalse(imaginary.isZero());
    }

    @Test
    public void mapToHmnRejectsNonScalarDixonCoordinates() {
        TwoTierBridge bridge = new TwoTierBridge(target());
        try {
            bridge.mapToHmn(RationalDixonZ2.fromOctonion(RationalOctonion.L));
            fail("The bridge must reject a non-scalar Dixon coordinate");
        } catch (RuntimeException expected) {
            // The restricted map is not a full embedding.
        }
    }
}
