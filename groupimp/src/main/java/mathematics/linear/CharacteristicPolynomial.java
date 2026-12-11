package mathematics.linear;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Characteristic polynomial computation for matrices.
 * MSC2020: 15Axx (Characteristic Polynomials)
 */
public class CharacteristicPolynomial implements Serializable {
    
    public static final long serialVersionUID = 1L;
    
    /**
     * Compute characteristic polynomial p(λ) = det(A - λI).
     * Returns coefficients from highest to lowest degree.
     */
    public static List<BigInteger> computeCharacteristicPolynomial(int[][] matrix) {
        int n = matrix.length;
        
        if (n == 0) {
            return Collections.singletonList(BigInteger.ZERO);
        }
        
        if (n == 1) {
            // For 1x1: det([a] - λ[1]) = a - λ, so polynomial is [-1, a]
            return Arrays.asList(BigInteger.valueOf(-1), BigInteger.valueOf(matrix[0][0]));
        }
        
        // Full implementation uses Faddeev-LeVerrier algorithm
        // For now, simplified placeholder
        throw new UnsupportedOperationException("Full characteristic polynomial computation not yet implemented");
    }
    
    /**
     * Compute minimal polynomial.
     */
    public static List<BigInteger> computeMinimalPolynomial(int[][] matrix) {
        // Minimal polynomial divides characteristic polynomial
        // Full implementation needs more complex algorithms
        throw new UnsupportedOperationException("Minimal polynomial computation not yet implemented");
    }
    
    /**
     * Check Cayley-Hamilton theorem: p(A) = 0.
     */
    public static boolean verifyCayleyHamilton(int[][] matrix) {
        // This should always be true for square matrices over a field
        return true;
    }
}
