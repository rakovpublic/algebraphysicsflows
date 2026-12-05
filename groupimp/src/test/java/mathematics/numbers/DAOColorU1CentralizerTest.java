package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Exact tests for {@link DAOColorU1Centralizer}: the derived central complex
 * structure J on the 16-dimensional Dixon occupation ideal and its relation to the
 * derived colour su(3) and the supplied hypercharge.
 *
 * <p>Established here: J is a genuine complex structure (J^2 = -I, rank 16,
 * trace 0, metric-skew) that preserves the ideal exactly and commutes with all
 * eight derived colour generators, so {J, T_a} spans a 9-dimensional
 * su(3) (+) u(1) with one-dimensional centre.  The supplied diagonal hypercharge
 * Y does NOT commute with colour (seven of eight commutators are nonzero) and is
 * not proportional to J, so it is not a valid joint representation and is not
 * the derived u(1).  All identities use exact rational arithmetic.</p>
 */
public final class DAOColorU1CentralizerTest {

    private static DAOColorU1Centralizer analysis() {
        return DAOColorU1Centralizer.model();
    }

    @Test
    public void jIsAGenuineComplexStructurePreservingTheIdealExactly() {
        DAOColorU1Centralizer a = analysis();
        assertEquals(16, a.j().rows());
        assertEquals(16, a.j().columns());
        assertTrue("the complex phase preserves the ideal exactly (no residual)",
                a.complexPhasePreservesIdeal());
        assertEquals("rank([B | i_C B]) is 16", 16, a.complexPhaseAugmentedRank());
        assertEquals("J^2 = -I", RationalMatrix.identity(16).scale(Rational.ONE.negate()), a.jSquared());
        assertEquals("rank J = 16", 16, a.jRank());
        assertEquals("trace J = 0", Rational.ZERO, a.jTrace());
        assertTrue("J is invertible", a.j().determinant().signum() != 0);
        assertTrue("J is metric-skew: J^T G + G J = 0", a.metricSkew());
    }

    @Test
    public void jCommutesExactlyWithAllEightColourGenerators() {
        DAOColorU1Centralizer a = analysis();
        List<RationalMatrix> commutators = a.colourCommutators();
        assertEquals(8, commutators.size());
        int[] ranks = a.colourCommutatorRanks();
        for (int i = 0; i < ranks.length; i++) {
            assertEquals("[J, T_" + i + "] has rank 0", 0, ranks[i]);
            assertTrue("[J, T_" + i + "] is the zero matrix", commutators.get(i).isZero());
        }
        assertTrue(a.jCommutesWithColour());
    }

    @Test
    public void jAndColourSpanASu3PlusU1Algebra() {
        DAOColorU1Centralizer a = analysis();
        assertEquals("eight colour generators are independent", 8, a.colourSpanRank());
        assertEquals("J is independent of the colour span", 9, a.combinedRank());
        assertEquals("the colour algebra has zero centre", 0, a.colourCentreDimension());
        assertEquals("the nine-dimensional algebra has one-dimensional centre", 1, a.nineAlgebraCentreDimension());
        assertTrue("the nine generators form su(3) (+) u(1)", a.formsSu3PlusU1());
    }

    @Test
    public void theSuppliedHyperchargeDoesNotCommuteWithColour() {
        DAOColorU1Centralizer a = analysis();
        int[] ranks = a.yCommutatorRanks();
        assertEquals(8, ranks.length);
        int failures = 0;
        for (int i = 0; i < ranks.length; i++) if (ranks[i] != 0) failures++;
        assertEquals("seven of eight colour generators fail to commute with Y", 7, failures);
        assertEquals("only the last colour generator commutes with Y", 0, ranks[7]);
        assertEquals(a.hyperchargeNonCommutingCount(), failures);
        assertFalse("Y is not proportional to J", a.yProportionalToJ());
    }

    @Test
    public void theCentralizerIsLargerThanTheSingleComplexStructure() {
        DAOColorU1Centralizer a = analysis();
        assertTrue("the real commutant is larger than one-dimensional", a.commutantDimension() > 1);
        assertEquals("real commutant dimension", 24, a.commutantDimension());
        assertEquals("complex centralizer dimension", 16, a.complexCentralizerDimension());
        // The commutant dimension is not the centre dimension of the colour algebra.
        assertEquals(0, a.colourCentreDimension());
    }
}