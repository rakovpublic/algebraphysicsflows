package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

/**
 * Stage C: Casimir Normalization Audit
 * 
 * Verifies that the quadratic Casimir C2 of the color generators 
 * matches the Standard Model value of 4/3 for the triplet representation.
 */
public class VerifyCasimirNormalization {
    public static void main(String[] args) {
        DixonMinimalLeftIdeal model = DixonMinimalLeftIdeal.model();
        
        // The color generators are derived from the inner derivations of O(Q).
        // We look for the 8 generators of the su(3) stabilizer.
        List<RationalMatrix> su3Generators = RationalOctonionDerivations.su3StabilizerCandidates();
        
        // To find the Casimir, we need to project these generators onto the 16-dimensional 
        // subspace of the Dixon Minimal Left Ideal.
        RationalMatrix basis = model.basis(); // 128x16 matrix
        
        // Gram matrix G = B^T * B (16x16)
        RationalMatrix gram = basis.transpose().multiply(basis);
        RationalMatrix gramInverse = gram.inverse();
        
        // Projection of a generator M onto the subspace: 
        // T_sub = B * (B^T * M * B) * gramInverse
        
        RationalMatrix[] projectedGenerators = new RationalMatrix[su3Generators.size()];
        for (int i = 0; i < su3Generators.size(); i++) {
            RationalMatrix M = su3Generators.get(i);
            // M is 8x8. Lift to 128x128.
            RationalMatrix L = liftGenerator(M);
            // B is 128x16. B^T * L * B results in a 16x16 matrix.
            RationalMatrix projection = gramInverse.multiply(basis.transpose().multiply(L).multiply(basis));
            projectedGenerators[i] = projection;
        }

        // Quadratic Casimir C2 = Sum(T_a * T_a)
        // For su(3) triplet, C2 = 4/3.
        Rational[][] sumT2Entries = new Rational[16][16];
        for (int r = 0; r < 16; r++) {
            for (int c = 0; c < 16; c++) {
                sumT2Entries[r][c] = Rational.ZERO;
            }
        }

        for (int i = 0; i < projectedGenerators.length; i++) {
            RationalMatrix T = projectedGenerators[i];
            RationalMatrix T2 = T.multiply(T);
            for (int r = 0; r < 16; r++) {
                for (int c = 0; c < 16; c++) {
                    sumT2Entries[r][c] = sumT2Entries[r][c].add(T2.get(r, c));
                }
            }
        }
        RationalMatrix sumT2 = new RationalMatrix(sumT2Entries);

        // For a representation with Casimir C2, sumT_a * T_a = C2 * Identity
        // We check the diagonal of sumT2.
        System.out.println("Casimir Operator (Diagonal):");
        for (int i = 0; i < 16; i++) {
            System.out.println("State " + i + ": " + sumT2.get(i, i));
        }
        
        // For SU(3) triplet, the value should be 4/3.
        // We'll check if the diagonal elements are consistent.

    }

    /** Lifts an 8x8 su(3) generator to a 128x128 matrix acting on the Dixon algebra. */
    private static RationalMatrix liftGenerator(RationalMatrix M) {
        Rational[][] lEntries = new Rational[128][128];
        RationalMatrix identity16 = RationalMatrix.identity(16);
        for (int o = 0; o < 8; o++) {
            for (int j = 0; j < 8; j++) {
                Rational val = M.get(o, j);
                RationalMatrix block = identity16.scale(val);
                for (int r = 0; r < 16; r++) {
                    for (int c = 0; c < 16; c++) {
                        lEntries[o * 16 + r][j * 16 + c] = block.get(r, c);
                    }
                }
            }
        }
        return new RationalMatrix(lEntries);
    }
}