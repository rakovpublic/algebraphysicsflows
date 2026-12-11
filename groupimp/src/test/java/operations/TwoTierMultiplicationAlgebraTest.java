package operations;

import mathematics.numbers.RationalDixonZ2;
import mathematics.numbers.RationalOctonion;
import mathematics.numbers.TwoTierAlgebra;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exact finite invariants of the Two-Tier Hybrid Algebra.
 *
 * <p>The carrier is the 128-dimensional rational crossed product
 * {@code (C tensor H tensor O) semidirect C2}.  The assertions below are exact
 * rational computations.  They do not assert a Standard Model derivation.</p>
 */
public class TwoTierMultiplicationAlgebraTest {

    @Test
    public void associatorWitnessIsNonZero() {
        RationalDixonZ2 witness = TwoTierAlgebra.associator(
                RationalDixonZ2.fromOctonion(RationalOctonion.I),
                RationalDixonZ2.fromOctonion(RationalOctonion.J),
                RationalDixonZ2.fromOctonion(RationalOctonion.L));
        assertFalse("The octonion associator [i,j,l] must not vanish", witness.isZero());
    }

    @Test
    public void octonionAssociatorSpanIsSevenDimensional() {
        assertEquals(7, TwoTierAlgebra.octonionAssociatorSpanDimension());
    }

    @Test
    public void fullAssociatorSpanIsOneHundredTwelveDimensional() {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        assertEquals(112, algebra.getAssociatorSpanDimension());
    }

    @Test
    public void everyParityPatternCanProduceANonZeroAssociator() {
        RationalDixonZ2 i = RationalDixonZ2.fromOctonion(RationalOctonion.I);
        RationalDixonZ2 j = RationalDixonZ2.fromOctonion(RationalOctonion.J);
        RationalDixonZ2 l = RationalDixonZ2.fromOctonion(RationalOctonion.L);
        RationalDixonZ2 iu = i.multiply(RationalDixonZ2.U);
        RationalDixonZ2 ju = j.multiply(RationalDixonZ2.U);
        RationalDixonZ2 lu = l.multiply(RationalDixonZ2.U);
        assertFalse(TwoTierAlgebra.associator(i, j, l).isZero());       // EEE
        assertFalse(TwoTierAlgebra.associator(i, j, lu).isZero());      // EEO
        assertFalse(TwoTierAlgebra.associator(i, ju, l).isZero());      // EOE
        assertFalse(TwoTierAlgebra.associator(i, ju, lu).isZero());     // EOO
        assertFalse(TwoTierAlgebra.associator(iu, j, l).isZero());      // OEE
        assertFalse(TwoTierAlgebra.associator(iu, j, lu).isZero());     // OEO
        assertFalse(TwoTierAlgebra.associator(iu, ju, l).isZero());     // OOE
        assertFalse(TwoTierAlgebra.associator(iu, ju, lu).isZero());    // OOO
    }

    @Test
    public void octonionNucleusIsOneDimensional() {
        assertEquals(1, TwoTierAlgebra.octonionNucleusDimension());
        assertEquals(1, TwoTierAlgebra.octonionLeftNucleusDimension());
        assertEquals(1, TwoTierAlgebra.octonionMiddleNucleusDimension());
        assertEquals(1, TwoTierAlgebra.octonionRightNucleusDimension());
    }

    @Test
    public void nucleusLowerBoundIsSixteenDimensional() {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        assertEquals(16, algebra.nucleusLowerBoundDimension());
        assertEquals(16, algebra.getNucleusDimension());
    }

    @Test
    public void centerAndCommutantAreTheComplexScalarLine() {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        assertEquals(2, algebra.centerLowerBoundDimension());
        assertEquals(2, algebra.getCenterDimension());
        assertEquals(2, algebra.getCommutantDimension());
    }

    @Test
    public void generatorSpanIsTwoHundredFiftyFourDimensional() {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        assertEquals(254, algebra.getGeneratorSpanDimension());
        assertEquals(254, algebra.getMultiplicationAlgebraDimension());
    }

    @Test
    public void regularRepresentationsAreFaithful() {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        assertEquals(0, algebra.getLeftRepresentationKernelDimension());
        assertEquals(TwoTierAlgebra.DIMENSION, algebra.getLeftRepresentationImageDimension());
        assertEquals(0, algebra.getRightRepresentationKernelDimension());
        assertEquals(TwoTierAlgebra.DIMENSION, algebra.getRightRepresentationImageDimension());
    }

    @Test
    public void associatorIdealIsTheWholeAlgebraAndTheE3QuotientIsZero() {
        TwoTierAlgebra algebra = new TwoTierAlgebra();
        assertEquals(TwoTierAlgebra.DIMENSION, algebra.getAssociatorIdealDimension());
        assertEquals(0, algebra.getAssociatorQuotientDimension());
    }

    @Test
    public void crossedProductGeneratorSquaresToOne() {
        RationalDixonZ2 u = RationalDixonZ2.U;
        assertTrue(u.multiply(u).isOne());
    }
}
