package operations;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.math.BigInteger;
import java.util.*;

/**
 * Test to verify the Fermion Representation dimensions L+ and L-
 * in the Dixon Z2 Algebra.
 */
public class FermionDimensionTest {

        Algebra<Unit> unit = new Unit();
        BooleanAlgebra truth = new BooleanAlgebra(unit);
        RationalField rationals = new RationalField(truth);
        IntegerRing integers = new IntegerRing(rationals, truth);
        NaturalSemiring naturals = new NaturalSemiring(integers, truth);

        // Initialize Symmetric Group S5
        SymmetricGroup s5 = new SymmetricGroup(5, naturals, integers, truth);
        
        // Initialize the Dixon Algebra and Fold
        RationalDixonZ2Algebra dixon = new RationalDixonZ2Algebra(
            rationals, new RationalComplexField(truth),
            new RationalImaginaryAlgebra(truth), new RationalQuaternionAlgebra(truth),
            new RationalOctonionAlgebra(truth), new RationalVectorFamily(rationals, naturals),
            new RationalMatrixFamily(rationals, new RationalVectorFamily(rationals, naturals), naturals, truth, new RationalMatrixAlgebra(rationals, new RationalVectorFamily(rationals, naturals), naturals)), truth
        );
        
        // Orientation fold - selecting a known consistent configuration
        CCDRChiralFold chiralFold = new CCDRChiralFold(1, 1, 1, 1);
        SymmetryChainBridge bridge = new SymmetryChainBridge(s5, dixon, chiralFold);

        System.out.println("--- V4 Kernel & Quotient Mapping Verification ---");

        // Definition of V4 elements acting on {0,1,2,3} fixing 4
        int[][] v4Images = {
            {0, 1, 2, 3, 4}, // Identity
            {1, 0, 3, 2, 4}, // (0,1)(2,3)
            {2, 3, 0, 1, 4}, // (0,2)(1,3)
            {3, 1, 2, 0, 4}  // (0,3)(1,2)
        };

        int kernelCount = 0;
        for (int i = 0; i < v4Images.length; i++) {
            Permutation p = new Permutation(5, v4Images[i]);
            
            // mapSymmetryToDixon returns a result where the rational part 
            // is 0 if the permutation is in the V4 kernel.
            RationalDixonZ2 result = bridge.mapSymmetryToDixon(p, RationalCyclotomic.one(4));
            
            // Check if it projects to the zero-identity in the quotient
            if (result.isZero()) {
                kernelCount++;
                System.out.println("Permutation " + i + " [" + java.util.Arrays.toString(v4Images[i]) + "]: Correctly identified as V4 Kernel (maps to zero)");
            } else {
                System.out.println("Permutation " + i + " [" + java.util.Arrays.toString(v4Images[i]) + "]: Failed Kernel Check! Result: " + result);
            }
        }

        System.out.println("--------------------------------------------------");
        if (kernelCount == 4) {
            System.out.println("SUCCESS: All 4 expected V4 elements correctly identified.");
        } else {
            System.out.println("FAILURE: Only " + kernelCount + " out of 4 V4 elements were correctly identified.");
            System.exit(1);
        }
    }
}
