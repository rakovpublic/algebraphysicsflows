package algebra.test;

import algebra.concrete.*;
import mathematics.numbers.*;
import mathematics.structures.Permutation;
import java.util.*;

/**
 * Demonstration of the Symmetry Chain Flow.
 * Maps geometric symmetries (S5) to algebraic generators in the Dixon model.
 */
public class SymmetryToAlgebraFlowTest {
    public static void main(String[] args) {
        // 1. Setup Foundations
        Algebra<Unit> unit = new Unit();
        BooleanAlgebra truth = new BooleanAlgebra(unit);
        RationalField rationals = new RationalField(truth);
        IntegerRing integers = new IntegerRing(rationals, truth);
        NaturalSemiring naturals = new NaturalSemiring(integers, truth);

        // 2. Initialize Geometric Symmetry (S5)
        SymmetricGroup s5 = new SymmetricGroup(5, naturals, integers, truth);
        
        // 3. Initialize Algebraic Carrier (DixonZ2)
        RationalDixonZ2Algebra dixon = new RationalDixonZ2Algebra(
            rationals, new RationalComplexField(truth),
            new RationalImaginaryAlgebra(truth), new RationalQuaternionAlgebra(truth),
            new RationalOctonionAlgebra(truth), new RationalVectorFamily(rationals, naturals),
            new RationalMatrixFamily(rationals, new RationalVectorFamily(rationals, naturals), naturals, truth, 
            new RationalMatrixAlgebra(rationals, new RationalVectorFamily(rationals, naturals), naturals)), truth
        );
        
        // 4. Initialize Chiral Fold (Geometry -> Algebra Bridge)
        CCDRChiralFold chiralFold = new CCDRChiralFold(1, 1, 1, 1);
        SymmetryChainBridge bridge = new SymmetryChainBridge(s5, dixon, chiralFold);

        System.out.println("--- Symmetry to Algebra Flow Demonstration ---");

        // Test Case 1: A 3-cycle in S5 (e.g., (0,1,2))
        // This should map to a Z3 component in the Dixon algebra.
        Permutation p1 = new Permutation(5, new int[]{1, 2, 0, 3, 4});
        RationalDixonZ2 result1 = bridge.mapSymmetryToDixon(p1, RationalCyclotomic.one(3));
        System.out.println("Permutation (0,1,2): " + result1);

        // Test Case 2: A double transposition (e.g., (0,1)(2,3))
        // This should map to a Z2 component in the Dixon algebra.
        Permutation p2 = new Permutation(5, new int[]{1, 0, 3, 2, 4});
        RationalDixonZ2 result2 = bridge.mapSymmetryToDixon(p2, RationalCyclotomic.one(2));
        System.out.println("Permutation (0,1)(2,3): " + result2);

        // Test Case 3: V4 Kernel element (e.g., Identity)
        // This should map to the zero-identity in the quotient.
        Permutation p3 = new Permutation(5, new int[]{0, 1, 2, 3, 4});
        RationalDixonZ2 result3 = bridge.mapSymmetryToDixon(p3, RationalCyclotomic.one(4));
        System.out.println("Permutation Identity: " + result3);

        System.out.println("--------------------------------------------------");
        if (result1.isZero() == false && result2.isZero() == false && result3.isZero()) {
            System.out.println("SUCCESS: Symmetry chain correctly mapped to algebraic generators.");
        } else {
            System.out.println("FAILURE: Mapping logic produced unexpected results.");
            System.exit(1);
        }
    }
}