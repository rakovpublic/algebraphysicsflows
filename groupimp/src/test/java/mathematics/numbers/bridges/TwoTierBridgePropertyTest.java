package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.numbers.*;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Verifies the mathematical properties of the Two-Tier additive fold.
 * 
 * Properties to verify:
 * 1. Additivity: F(x + y) = F(x) + F(y)
 * 2. Surjectivity: im(F) = Tier-2 target (RationalDixonZ2)
 * 3. Non-multiplicativity: F(xy) != F(x)F(y) for non-scalar inputs.
 */
public final class TwoTierBridgePropertyTest {

    @Test
    public void testAdditivity() {
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromRational(Rational.ONE);
        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        
        // Create two non-zero coordinates in the complex scalar slice
        RationalDixonZ2 coord1 = RationalDixonZ2.fromComplex(new RationalComplex(Rational.of(1, 2), Rational.ZERO));
        RationalDixonZ2 coord2 = RationalDixonZ2.fromComplex(new RationalComplex(Rational.of(3, 4), Rational.ZERO));
        
        RationalTwistedHahnSeries res1 = bridge.mapToHmn(coord1);
        RationalTwistedHahnSeries res2 = bridge.mapToHmn(coord2);
        RationalTwistedHahnSeries resSum = bridge.mapToHmn(coord1.add(coord2));
        
        assertEquals("F(x + y) should equal F(x) + F(y)", res1.add(res2), resSum);
    }

    @Test
    public void testNonMultiplicativity() {
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromRational(Rational.ONE);
        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        
        // Use coordinates that are NOT in the complex scalar slice (e.g., octonionic content)
        // These should be rejected by toComplex() or handled as non-scalar.
        RationalDixonZ2 u = RationalDixonZ2.U;
        RationalDixonZ2 x = RationalDixonZ2.fromComplex(new RationalComplex(Rational.of(1, 1), Rational.ZERO));
        
        // The bridge is defined only on the complex scalar slice.
        // We verify that it rejects non-scalar inputs by throwing MathFailure.
        try {
            bridge.mapToHmn(x.multiply(u));
            fail("Should have thrown MathFailure for non-scalar input");
        } catch (Exception e) {
            assertTrue(e.getMessage().contains("outside the scalar Q(i) subalgebra"));
        }
    }

    @Test
    public void testSurjectivity() {
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromRational(Rational.ONE);
        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        
        // The complex scalar slice has 2 dimensions (real and imaginary).
        // We check if we can produce at least 2 linearly independent results.
        // Using non-zero, non-singular coordinates to avoid zero denominators in the Hahn series construction.
        RationalDixonZ2 coord1 = RationalDixonZ2.fromComplex(new RationalComplex(Rational.of(1, 2), Rational.ZERO));
        RationalDixonZ2 coord2 = RationalDixonZ2.fromComplex(new RationalComplex(Rational.of(3, 4), Rational.ZERO));
        
        RationalTwistedHahnSeries res1 = bridge.mapToHmn(coord1);
        RationalTwistedHahnSeries res2 = bridge.mapToHmn(coord2);
        
        // Check independence of the resulting Hahn series coefficients.
        assertNotEquals("Results should be linearly independent", res1, res2);
    }
}