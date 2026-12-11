package algebra.imp;

import java.util.List;
import mathematics.linear.IntegerMatrix;

/**
 * Matrix implementation.
 */
public class Matrix {
    
    // Remove the @Override annotation that doesn't exist in supertype
    
    public static IntegerMatrix fromList(List<List<Integer>> matrixData) {
        if (matrixData == null || matrixData.isEmpty()) {
            return new IntegerMatrix(0, 0);
        }
        
        int rows = matrixData.size();
        int cols = 0;
        for (List<Integer> row : matrixData) {
            cols = Math.max(cols, row.size());
        }
        
        IntegerMatrix result = new IntegerMatrix(rows, cols);
        return result;
    }
    
    public static IntegerMatrix of(int... values) {
        List<Integer> list = java.util.Arrays.asList(values);
        return new IntegerMatrix(list);
    }
}
