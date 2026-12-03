package mathematics.numbers;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exact invariants of the Two-Tier Hybrid Algebra.
 *
 * <p>These tests assert computed dimensions, not the physical Standard Model
 * derivation.  The upper bounds for the nucleus and the associator span are
 * proved in {@code CCDR_SM_TWO_TIER_OBSTRUCTION_INVESTIGATION.md}; the tests
 * verify the explicit lower bounds and the factor computations.</p>
 */
public class TwoTierDerivationAlgebraTest {

    @Test
    public void octonionDerivationAlgebraIsFourteenDimensional() {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(14, derivations.getOctonionDerivationDimension());
    }

    @Test
    public void quaternionDerivationAlgebraIsThreeDimensional() {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(3, derivations.getQuaternionDerivationDimension());
    }

    @Test
    public void crossedProductDerivationAlgebraIsSevenDimensional() {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(7, derivations.getCrossedProductDerivationDimension());
    }

    @Test
    public void everyCrossedProductDerivationAnnihilatesTheC2Generator() {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(derivations.getCrossedProductDerivationDimension(),
                derivations.getCrossedProductDerivationsAnnihilatingUDimension());
    }

    @Test
    public void crossedProductDerivationsSplitByGrading() {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(6, derivations.getCrossedProductGradingPreservingDerivationDimension());
        assertEquals(1, derivations.getCrossedProductGradingReversingDerivationDimension());
        assertEquals(derivations.getCrossedProductDerivationDimension(),
                derivations.getCrossedProductGradingPreservingDerivationDimension()
                        + derivations.getCrossedProductGradingReversingDerivationDimension());
    }

    @Test
    public void factorWiseDerivationsAreTenDimensional() {
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(10, derivations.getFactorWiseDerivationDimension());
        assertNotEquals("The factor-wise derivation algebra is not the twelve-dimensional SM gauge algebra",
                12, derivations.getFactorWiseDerivationDimension());
    }

    @Test
    public void colorStabilizerIsLargerThanTheRestrictedCrossedProductDerivations() {
        // Every crossed-product derivation annihilates u, so restriction to the
        // even block O is injective and its image has dimension 7 inside Der(O).
        // The colour stabilizer of a unit imaginary octonion has dimension 8, so
        // it cannot be contained in that 7-dimensional image.
        TwoTierDerivationAlgebra derivations = new TwoTierDerivationAlgebra();
        assertEquals(derivations.getCrossedProductDerivationDimension(),
                derivations.getCrossedProductDerivationsAnnihilatingUDimension());
        assertTrue(OctonionDerivationAlgebra.model().colorDimension()
                > derivations.getCrossedProductDerivationDimension());
    }
}
