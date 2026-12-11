package mathematics.topology;

import java.util.List;
import mathematics.linear.IntegerMatrix;

/**
 * Linear system representation.
 */
public class LinearSystem {
    private IntegerMatrix matrixA;
    private IntegerVector vectorB;
    
    public LinearSystem(IntegerMatrix matrix, IntegerVector b) {
        this.matrixA = matrix != null ? matrix : new IntegerMatrix(0, 0);
        this.vectorB = b != null ? b : null;
    }
    
    public static LinearSystem create(int rows, int cols) {
        return new LinearSystem(new IntegerMatrix(rows, cols), null);
    }
    
    public IntegerMatrix getMatrixA() {
        return matrixA;
    }
}
