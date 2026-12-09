package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.List;

public class RestrictedColorStabilizerTest {

    public static void main(String[] args) {
        // Mock generators for testing: Using a simple non-commutative set
        // G1 = [[0, 1], [0, 0]]
        // G2 = [[0, 0], [1, 0]]
        // G3 = [[1, 0], [0, -1]]
        // These satisfy [G1, G2] = G3, [G2, G3] = G1, [G3, G1] = G2 (scaled by constants)
        
        List<RationalMatrix> generators = new ArrayList<>();
        
        RationalMatrix g1 = RationalMatrix.zero(2, 2);
        g1.set(0, 1, Rational.ONE);
        
        RationalMatrix g2 = RationalMatrix.zero(2, 2);
        g2.set(1, 0, Rational.ONE);
        
        RationalMatrix g3 = RationalMatrix.zero(2, 2);
        g3.set(0, 0, Rational.ONE);
        g3.set(1, 1, Rational.valueOf(-1));
        
        generators.add(g1);
        generators.add(g2);
        generators.add(g3);

        RestrictedColorStabilizer stabilizer = new RestrictedColorStabilizer(generators);

        // Test Trace Form: Tr(G1*G1) = 0, Tr(G2*G2) = 0, Tr(G3*G3) = 2
        RationalMatrix traceForm = stabilizer.traceForm(generators);
        assert traceForm.get(0, 0).equals(Rational.ZERO);
        assert traceForm.get(1, 1).equals(Rational.ZERO);
        assert traceForm.get(2, 2).equals(Rational.valueOf(2));

        // Test Casimir: C = G1^2 + G2^2 + G3^2
        // G1^2 = [[0, 0], [0, 1]]
        // G2^2 = [[1, 0], [0, 0]]
        // G3^2 = [[1, 0], [0, 1]]
        // C = [[2, 0], [0, 2]]
        RationalMatrix casimir = stabilizer.casimir(generators);
        assert casimir.get(0, 0).equals(Rational.valueOf(2));
        assert casimir.get(1, 1).equals(Rational.valueOf(2));

        // Test Structure Constants
        // [G1, G2] = G1*G2 - G2*G1 = [[1,0],[0,0]] - [[0,0],[0,1]] = [[1,0],[0,-1]] = G3
        // So f_12 results in G3
        List<RationalMatrix> f = stabilizer.structureConstants();
        assert f.size() == 3;
        
        // Verify f_12 results in G3
        RationalMatrix f12 = f.get(0).get(1);
        assert f12.get(0, 0).equals(Rational.ONE);
        assert f12.get(1, 1).equals(Rational.valueOf(-1));

        // Test Algebraic Hypercharge & Verification
        // For these matrices, the stabilizer will compute the best fit in the commutant
        stabilizer.compute();
        RationalMatrix algH = stabilizer.getAlgebraicHypercharge();
        assert algH != null;

        // Check Verifications
        boolean colorCommutation = stabilizer.verifyColorCommutation();
        boolean weakCompatibility = stabilizer.verifyWeakCompatibility();

        System.out.println("Trace Form Check: " + traceForm);
        System.out.println("Casimir Check: " + casimir);
        System.out.println("Color Commutation: " + colorCommutation);
        System.out.println("Weak Compatibility: " + weakCompatibility);

        if (colorCommutation && weakCompatibility) {
            System.out.println("All tests passed!");
        } else {
            System.err.println("Tests failed!");
            System.exit(1);
        }
    }
}
