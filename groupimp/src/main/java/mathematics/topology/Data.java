package mathematics.topology;

import java.util.List;
import mathematics.linear.IntegerMatrix;

/**
 * Data class for simplicial maps.
 */
public class Data {
    private IntegerMatrix matrix;
    
    public Data(IntegerMatrix matrix) {
        this.matrix = matrix;
    }
    
    public static Data from(MatrixType type) {
        return new Data(new IntegerMatrix(0, 0));
    }
    
    public IntegerMatrix getMatrix() {
        return matrix;
    }
}
