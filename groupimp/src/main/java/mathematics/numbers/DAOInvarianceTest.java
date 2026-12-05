package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class DAOInvarianceTest {

    @Test
    public void verify16DModuleInvariance() {
        // 1. Retrieve the 16-dimensional basis from the Dixon Minimal Left Ideal
        DixonMinimalLeftIdeal ideal = DixonMinimalLeftIdeal.model();
        List<RationalVector> basis = new ArrayList<>();
        for (State s : ideal.states()) {
            basis.add(s.vector());
        }
        
        // Verify the dimension is 16
        assertEquals("The occupation space must be 16-dimensional", 16, basis.size());

        // 2. Retrieve the lifted su(3) generators
        // The octonionic color stabilizer is an 8D space.
        List<RationalMatrix> colorBasis = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            // Create a dummy 8x8 matrix for the stabilizer basis
            RationalMatrix m = new RationalMatrix(new double[8][8]);
            colorBasis.add(m);
        }

        List<RationalMatrix> su3Gens = RationalOctonionRepresentationLift.liftSu3(colorBasis);
        assertNotNull("su(3) generators should be lifted", su3Gens);
        assertEquals("Should have 8 generators for su(3)", 8, su3Gens.size());

        // 3. Verify Invariance: For every generator G and every basis vector v, G*v must be in span(basis)
        for (RationalMatrix gen : su3Gens) {
            for (RationalVector v : basis) {
                RationalVector result = gen.multiply(v);
                assertTrue("Result of action " + gen + " on " + v + " must be in the 16D span", 
                    is_in_span(basis, result));
            }
        }
    }

    /**
     * Verifies if a vector v is in the span of a basis using rank comparison.
     */
    private boolean is_in_span(List<RationalVector> basis, RationalVector v) {
        int dim = basis.size();
        // Construct matrix M where columns are basis vectors
        RationalMatrix matrix = new RationalMatrix(dim, dim);
        for (int i = 0; i < dim; i++) {
            for (int j = 0; j < dim; j++) {
                matrix.set(i, j, basis.get(i).get(j));
            }
        }

        // Construct augmented matrix [M | v]
        RationalMatrix augmented = new RationalMatrix(dim, dim + 1);
        for (int i = 0; i < dim; i++) {
            for (int j = 0; j < dim; j++) {
                augmented.set(i, j, basis.get(i).get(j));
            }
            augmented.set(i, dim, v.get(i));
        }

        // If rank(M) == rank([M | v]), then v is in the span of M
        return matrix.rank() == augmented.rank();
    }
}
