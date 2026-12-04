package mathematics.numbers;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exact computation of the full 128-dimensional derivation algebra of the
 * Two-Tier Hybrid Algebra.
 *
 * <p>The expected dimensions are the ones established by the exact rational
 * computation in {@link FullTwoTierDerivationAlgebra}.  These tests assert the
 * computed values and, in particular, that the full algebra is strictly larger
 * than the factor-wise 10-dimensional subalgebra and that the colour
 * {@code su(3)} does not extend.</p>
 */
public class FullTwoTierDerivationAlgebraTest {

    @Test
    public void fullDerivationAlgebraIsTwentySixDimensional() {
        assertEquals(26, FullTwoTierDerivationAlgebra.model().dimension());
    }

    @Test
    public void factorWiseAndMixedPartsSplitTheFullAlgebra() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(10, model.factorWiseDimension());
        assertEquals(16, model.mixedDimension());
        assertEquals(model.dimension(), model.factorWiseDimension() + model.mixedDimension());
        assertTrue("the full derivation algebra strictly contains the factor-wise subalgebra",
                model.dimension() > model.factorWiseDimension());
    }

    @Test
    public void everyFullDerivationAnnihilatesTheC2Generator() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(model.dimension(), model.annihilatingUDimension());
    }

    @Test
    public void derivationsSplitByTheCrossedProductGrading() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(18, model.gradingPreservingDimension());
        assertEquals(8, model.gradingReversingDimension());
        assertEquals(model.dimension(),
                model.gradingPreservingDimension() + model.gradingReversingDimension());
    }

    @Test
    public void derivationAlgebraHasTwoDimensionalCentreAndTwentyFourDimensionalDerivedAlgebra() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(2, model.centreDimension());
        assertEquals(24, model.derivedDimension());
    }

    @Test
    public void traceFormAndKillingFormRanksAreComputedExactly() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals("the trace form is non-degenerate on Der(A)", 26, model.traceFormRank());
        assertEquals(24, model.killingFormRank());
    }

    @Test
    public void derivationBracketSatisfiesJacobi() {
        assertTrue(FullTwoTierDerivationAlgebra.model().jacobiSatisfied());
    }

    @Test
    public void everyBasisMatrixSatisfiesTheLeibnizRule() {
        assertTrue(FullTwoTierDerivationAlgebra.model().everyBasisMatrixIsADerivation());
        assertEquals(26, FullTwoTierDerivationAlgebra.model().basis().size());
    }

    @Test
    public void restrictionToTheOctonionFactorHasSixDimensionalImageAndKernel() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(12, model.octonionPreservingDimension());
        assertEquals(6, model.octonionRestrictionImageDimension());
        assertEquals(6, model.octonionRestrictionKernelDimension());
    }

    @Test
    public void colourSuThreeDoesNotExtendToTheFullDerivationAlgebra() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(3, model.colourExtensionDimension());
        assertFalse(model.containsFullColourSu3());
    }

    @Test
    public void noStandardModelGaugeAlgebraIsContainedInTheFullDerivationAlgebra() {
        assertFalse(FullTwoTierDerivationAlgebra.model().containsCommutingStandardModelGauge());
    }
}
