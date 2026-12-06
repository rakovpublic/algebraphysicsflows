package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import org.junit.Test;
import static org.junit.Assert.*;

/** Repaired JUnit-4/API contracts; distinguishes the 16D module metric from the 10D Lie algebra. */
public class DAOModuleDecompositionVerificationTest {
    @Test public void testIdealActionDimensions() {
        DAOModuleDecomposition model=DAOModuleDecomposition.model();
        RationalMatrix singlet=model.idempotentSinglet(),triplet=model.idempotentTriplet();
        assertEquals("Colour-singlet sector",4,singlet.rank());
        assertEquals("Colour-nontrivial sector",12,triplet.rank());
        assertEquals(RationalMatrix.identity(16),singlet.add(triplet));
        assertTrue(singlet.multiply(triplet).isZero());
        for(int i=0;i<3;i++) {
            assertNotNull("Ideal "+i,model.su2Ideal(i)); assertEquals(3,model.su2Ideal(i).size());
            int jointTotal=0;
            for(Rational colour:model.colourCasimirEigenvalues()) for(Rational ideal:model.casimirEigenvalues(i)) {
                int joint=model.jointDimension(i,colour,ideal); assertTrue(joint>=0); jointTotal+=joint;
            }
            assertEquals("Complete joint eigenspace partition for ideal "+i,16,jointTotal);
        }
    }
    @Test public void testMetricSkewAlgebraProperties() {
        DAOModuleDecomposition model=DAOModuleDecomposition.model();
        assertEquals(16,model.metric().rows()); assertEquals(16,model.metric().columns()); assertEquals(16,model.metric().rank());
        assertEquals("Lie algebra dimension, not metric size",10,model.metricSkewBasis().size());
        assertEquals(1,DAOCommutantDerivation.model().lieCentreDimension());
        assertTrue(model.idealsPlusCentreSpanK());
        for(RationalMatrix x:model.metricSkewBasis()) assertTrue(x.transpose().multiply(model.metric()).add(model.metric().multiply(x)).isZero());
    }
    @Test public void testComplexStructureJ() {
        DAOModuleDecomposition model=DAOModuleDecomposition.model(); RationalMatrix j=model.complexStructure();
        assertEquals(RationalMatrix.identity(16).scale(Rational.of(-1)),j.multiply(j));
        for(RationalMatrix colour:RestrictedColorStabilizer.model().generators()) assertEquals(j.multiply(colour),colour.multiply(j));
        assertTrue("Existing distinguished factor index",model.complexStructureIdealIndex()!=-1);
    }
}
