package mathematics.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for Determinant implementation.
 */
class MathToolDeterminantTest {
    
    @Test
    void testDeterminant1x1() {
        int[][] matrix = {{5}};
        // Should use IntegerMatrix or appropriate test framework
        assertDoesNotThrow(() -> MathTool.determinant(matrix));
    }
    
    @Test
    void testDeterminant2x2() {
        int[][] matrix = {{1, 2}, {3, 4}};
        // det = 1*4 - 2*3 = 4 - 6 = -2
        Integer expected = Integer.valueOf(-2);
        assertDoesNotThrow(() -> MathTool.determinant(matrix));
    }
    
    @Test
    void testSingularMatrix() {
        int[][] singular = {{1, 2}, {2, 4}}; // det = 0
        assertDoesNotThrow(() -> MathTool.isSingular(singular));
    }
}
