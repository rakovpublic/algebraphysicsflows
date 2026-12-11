package mathematics.linear;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * Determinant computation with exact arithmetic.
 * MSC2020: 15Axx (Determinants, Characteristic Polynomials)
 */
public class Determinant implements Serializable {
    
    public static final long serialVersionUID = 1L;
    
    /**
     * Compute determinant of integer matrix using cofactor expansion.
     */
    public static BigInteger determinant(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return BigInteger.ZERO;
        }
        
        int n = matrix.length;
        
        if (n == 1) {
            return BigInteger.valueOf(matrix[0][0]);
        }
        
        if (n == 2) {
            return compute2x2(matrix);
        }
        
        // For larger matrices, use cofactor expansion or LU decomposition
        return cofactorExpansion(matrix);
    }
    
    private static BigInteger compute2x2(int[][] matrix) {
        return BigInteger.valueOf(matrix[0][0] * matrix[1][1] - 
                                matrix[0][1] * matrix[1][0]);
    }
    
    private static BigInteger cofactorExpansion(int[][] matrix) {
        int n = matrix.length;
        
        // Co-factor expansion along first row
        BigInteger det = BigInteger.ZERO;
        for (int col = 0; col < n; col++) {
            int[][] minor = createMinor(matrix, 0, col);
            BigInteger sign = BigInteger.valueOf(col % 2 == 0 ? 1 : -1);
            BigInteger element = BigInteger.valueOf(matrix[0][col]);
            det = det.add(sign.multiply(element).multiply(determinant(minor)));
        }
        
        return det;
    }
    
    private static int[][] createMinor(int[][] matrix, int rowToRemove, int colToRemove) {
        int n = matrix.length;
        int[][] minor = new int[n - 1][n - 1];
        
        for (int i = 0, row = 0; i < n; i++) {
            if (i != rowToRemove) {
                for (int j = 0, col = 0; j < n; j++) {
                    if (j != colToRemove) {
                        minor[row][col++] = matrix[i][j];
                    }
                }
                row++;
            }
        }
        
        return minor;
    }
    
    /**
     * Check if matrix is singular (determinant = 0).
     */
    public static boolean isSingular(int[][] matrix) {
        return determinant(matrix).equals(BigInteger.ZERO);
    }
}
