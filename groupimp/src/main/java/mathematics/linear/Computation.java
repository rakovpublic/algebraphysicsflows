package mathematics.linear;

import java.util.List;

/**
 * Computation result class.
 */
public class Computation {
    private final IntegerMatrix matrix;
    
    public Computation(IntegerMatrix matrix) {
        this.matrix = matrix != null ? matrix : new IntegerMatrix(0, 0);
    }
    
    public IntegerMatrix getMatrix() {
        return matrix;
    }
}
