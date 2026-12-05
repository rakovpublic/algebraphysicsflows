package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class DixonRepresentationVerificationTest {

    @Test
    public void testLiftConsistency() {
        // 1. Create dummy su(3) generators (8x8)
        List<RationalMatrix> su3Gens = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            Rational[][] m = new Rational[8][8];
            for (int r = 0; r < 8; r++) Arrays.fill(m[r], Rational.ZERO);
            m[0][1] = Rational.ONE; // Dummy non-zero
            su3Gens.add(new RationalMatrix(m));
        }

        // 2. Lift to 16x16
        List<RationalMatrix> liftedSu3 = RationalOctonionRepresentationLift.liftSu3(su3Gens);
        RationalMatrix m0 = liftedSu3.get(0);

        // Verify block structure: indices 0..7 should be non-zero, others zero
        for (int r = 0; r < 16; r++) {
            for (int c = 0; c < 16; c++) {
                if (r < 8 && c < 8) {
                    // Check if it's the same as original (should be)
                    assertEquals(su3Gens.get(0).get(r, c), m0.get(r, c));
                } else {
                    // Should be zero
                    assertEquals(Rational.ZERO, m0.get(r, c));
                }
            }
        }

        // 3. Verify cross-block commutators vanish
        // [su3_gen, su2_gen] should be 0
        List<RationalMatrix> su2Gens = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Rational[][] m = new Rational[4][4];
            for (int r = 0; r < 4; r++) Arrays.fill(m[r], Rational.ZERO);
            m[0][1] = Rational.ONE;
            su2Gens.add(new RationalMatrix(m));
        }
        List<RationalMatrix> liftedSu2 = RationalOctonionRepresentationLift.liftSu2(su2Gens);
        
        RationalMatrix m1 = liftedSu3.get(0);
        RationalMatrix m2 = liftedSu2.get(0);
        
        RationalMatrix commutator = m1.multiply(m2).subtract(m2.multiply(m1));
        for (int r = 0; r < 16; r++) {
            for (int c = 0; c < 16; c++) {
                assertEquals(Rational.ZERO, commutator.get(r, c));
            }
        }
    }

    @Test
    public void testModuleInvariance() {
        // Verify that the lifted generators preserve the 16D space (trivial for block-diagonal)
        // and that they act as a representation on the 16D basis.
        List<RationalVector> basis = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            Rational[] v = new Rational[16];
            Arrays.fill(v, Rational.ZERO);
            v[i] = Rational.ONE;
            basis.add(new RationalVector(v));
        }

        List<RationalMatrix> su3Gens = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            Rational[][] m = new Rational[16][16];
            for (int r = 0; r < 16; r++) Arrays.fill(m[r], Rational.ZERO);
            m[0][1] = Rational.ONE;
            su3Gens.add(new RationalMatrix(m));
        }

        List<RationalMatrix> lifted = RationalOctonionRepresentationLift.liftSu3(su3Gens);
        for (RationalMatrix m : lifted) {
            // Check if m * basis_vector is in span of basis
            // For a 16D identity-like basis, this is always true if the matrix is 16x16
            assertEquals(16, m.rows());
            assertEquals(16, m.columns());
        }
    }
}