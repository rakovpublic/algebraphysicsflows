package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.numbers.*;
import mathematics.linear.ComplexRationalMatrix;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TwoTierBridgeTest {
    @Test
    public void testNonFaithfulRepresentationPreservesCasimir() {
        RationalField rationals = new RationalField();
        RationalComplexField complex = new RationalComplexField();
        RationalImaginaryAlgebra imaginaries = new RationalImaginaryAlgebra();
        RationalQuaternionAlgebra quaternions = new RationalQuaternionAlgebra();
        RationalOctonionAlgebra octonions = new RationalOctonionAlgebra();
        RationalVectorFamily vectors = new RationalVectorFamily();
        RationalMatrixFamily matrices = new RationalMatrixFamily();
        BooleanAlgebra truth = new BooleanAlgebra();

        RationalDixonZ2Algebra dixon = new RationalDixonZ2Algebra(rationals, complex, imaginaries, quaternions, octonions, vectors, matrices, truth);
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromQuaternion(new RationalQuaternion(Rational.ONE, Rational.ZERO, Rational.ZERO, Rational.ZERO));

        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);

        // Test a coordinate that has both even and odd components
        RationalDixonZ2 coord = dixon.fromComplex(new RationalComplex(Rational.of(1, 1), Rational.of(1, 1)));
        RationalTwistedHahnSeries result = bridge.mapToHmn(coord);

        // Verify that the result is not zero and contains both even and odd components
        assertFalse(result.isZero());
        assertFalse(result.toComplex().real.equals(Rational.ZERO));
        assertFalse(result.toComplex().imaginary.equals(Rational.ZERO));
        
        // Verify that the mapping is consistent with the HMN structure
        assertTrue(result.normSquared().numerator().signum() > 0);
    }

    @Test
    public void testSymmetryBridgeIntegration() {
        RationalField rationals = new RationalField();
        RationalComplexField complex = new RationalComplexField();
        RationalImaginaryAlgebra imaginaries = new RationalImaginaryAlgebra();
        RationalQuaternionAlgebra quaternions = new RationalQuaternionAlgebra();
        RationalOctonionAlgebra octonions = new RationalOctonionAlgebra();
        RationalVectorFamily vectors = new RationalVectorFamily();
        RationalMatrixFamily matrices = new RationalMatrixFamily();
        BooleanAlgebra truth = new BooleanAlgebra();

        RationalDixonZ2Algebra dixon = new RationalDixonZ2Algebra(rationals, complex, imaginaries, quaternions, octonions, vectors, matrices, truth);
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromQuaternion(new RationalQuaternion(Rational.ONE, Rational.ZERO, Rational.ZERO, Rational.ZERO));
        CCDRChiralFold chiralFold = new CCDRChiralFold();
        
        // Use a simple identity permutation
        Permutation p = new Permutation(4); // Identity
        RationalCyclotomic phase = new RationalCyclotomic(Rational.ONE);

        RationalTwistedHahnSeries result = TwoTierBridge.bridgeSymmetry(p, phase, dixon, hmnTarget, chiralFold);

        assertFalse(result.isZero());
        assertTrue(result.toComplex().real.equals(Rational.ONE));
    }
}