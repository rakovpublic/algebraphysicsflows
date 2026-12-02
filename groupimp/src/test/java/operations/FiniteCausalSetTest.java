package operations;

import mathematics.numbers.Rational;
import mathematics.topology.FiniteCausalSet;
import mathematics.topology.MyrheimMeyerDimension;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact finite causal-set structure and a numerical check of the Myrheim–Meyer
 * estimator. No continuum limit is claimed.
 */
public final class FiniteCausalSetTest {

    @Test
    public void chainAndAntichainHaveTheExpectedOrderTheory() {
        FiniteCausalSet chain = FiniteCausalSet.chain(5);
        assertEquals(5, chain.size());
        assertEquals(10, chain.relationCount());
        assertEquals(Rational.ONE, chain.orderingFraction());
        assertEquals(4, chain.linkCount());
        assertTrue(chain.isChain());
        assertFalse(chain.isAntichain());
        assertEquals(5, chain.chainCount(1));
        assertEquals(10, chain.chainCount(2));
        assertEquals(10, chain.chainCount(3));
        assertEquals(1.0, chain.dimensionEstimate(), 1e-9);

        FiniteCausalSet antichain = FiniteCausalSet.antichain(5);
        assertEquals(0, antichain.relationCount());
        assertEquals(Rational.ZERO, antichain.orderingFraction());
        assertEquals(0, antichain.linkCount());
        assertTrue(antichain.isAntichain());
        assertEquals(0, antichain.chainCount(2));
        assertTrue("the estimator is undefined for an edgeless set",
                Double.isNaN(antichain.dimensionEstimate()));
    }

    @Test
    public void productGridRelationsLinksAndChainsAreExact() {
        FiniteCausalSet grid = FiniteCausalSet.productGrid(3, 3);
        assertEquals(9, grid.size());
        // Comparable ordered pairs including equality: 6 * 6 = 36; strict = 36 - 9.
        assertEquals(27, grid.relationCount());
        assertEquals(Rational.of(3, 4), grid.orderingFraction());
        assertEquals(27, grid.chainCount(2));
        // Cover relations: two per row plus two per column.
        assertEquals(12, grid.linkCount());
        for (int a = 0; a < grid.size(); a++) {
            for (int b = 0; b < grid.size(); b++) {
                if (grid.isLink(a, b)) {
                    assertEquals("a link has exactly its two endpoints in the interval",
                            2, grid.intervalSize(a, b));
                }
            }
        }
    }

    @Test
    public void theOnePlusOneDimensionalCausalDiamondIsAValidCausalSet() {
        FiniteCausalSet diamond = FiniteCausalSet.causalDiamond(1);
        assertEquals(6, diamond.size());
        // (0,0) precedes all six points; (1,-1) precedes (2,-2),(2,0);
        // (1,1) precedes (2,0),(2,2); the three future points precede themselves.
        assertEquals(9, diamond.relationCount());
        assertEquals(Rational.of(3, 5), diamond.orderingFraction());
        assertTrue(diamond.precedes(0, 5));
        assertTrue("(1,-1) precedes (2,-2)", diamond.precedes(1, 3));
        assertTrue("(1,-1) precedes (2,0)", diamond.precedes(1, 4));
        assertFalse("the left-moving point is not below the right-moving future point",
                diamond.precedes(1, 5));
        // Transitivity is enforced by construction; check a non-trivial instance.
        assertTrue(diamond.related(0, 1) && diamond.related(1, 4) && diamond.related(0, 4));

        double estimate = diamond.dimensionEstimate();
        assertTrue("the tiny diamond estimates between one and two dimensions",
                estimate > 1.0 && estimate < 2.0);
    }

    @Test
    public void cyclesAreRejected() {
        try {
            FiniteCausalSet.fromStrictRelations(2, new int[][]{{0, 1}, {1, 0}});
            org.junit.Assert.fail("a cycle must violate antisymmetry");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("antisymmetry"));
        }
    }

    @Test
    public void theMyrheimMeyerEstimatorInvertsItsExactIntegerValues() {
        assertEquals(Rational.ONE, MyrheimMeyerDimension.orderingFractionExact(1));
        assertEquals(Rational.of(1, 2), MyrheimMeyerDimension.orderingFractionExact(2));
        assertEquals(Rational.of(8, 35), MyrheimMeyerDimension.orderingFractionExact(3));
        assertEquals(Rational.of(1, 10), MyrheimMeyerDimension.orderingFractionExact(4));
        assertEquals(Rational.of(128, 3003), MyrheimMeyerDimension.orderingFractionExact(5));

        for (int dimension = 1; dimension <= 5; dimension++) {
            Rational fraction = MyrheimMeyerDimension.orderingFractionExact(dimension);
            double value = fraction.numerator().doubleValue() / fraction.denominator().doubleValue();
            assertEquals("estimator must invert the exact ordering fraction for d=" + dimension,
                    dimension, MyrheimMeyerDimension.dimensionFromOrderingFraction(value), 1e-9);
        }
    }
}
