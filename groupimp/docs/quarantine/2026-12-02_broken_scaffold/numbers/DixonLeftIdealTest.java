package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import java.util.*;

public class DixonLeftIdealTest {
    @Test
    public void testLeftIdealProperty() {
        DixonMinimalLeftIdeal model = DixonMinimalLeftIdeal.model();
        List<DixonMinimalLeftIdeal.State> states = model.states();
        
        System.out.println("Verifying Left-Ideal Property of the 16-dimensional module...");
        System.out.println("Module Dimension: " + states.size());

        // Reconstruct the basis matrix B
        int dim = 128;
        Rational[][] B_data = new Rational[dim][states.size()];
        for (int j = 0; j < states.size(); j++) {
            RationalVector v = states.get(j).vector().toVector();
            for (int i = 0; i < dim; i++) {
                B_data[i][j] = v.get(i);
            }
        }
        RationalMatrix B = new RationalMatrix(B_data);
        
        // Gram matrix G = B^T * B (16x16)
        RationalMatrix G = B.transpose().multiply(B);
        RationalMatrix G_inv = G.inverse();

        boolean allClosed = true;
        int failedTests = 0;

        // Iterate over all 128 basis elements of the DixonZ2 algebra
        for (int q = 0; q < 8; q++) {
            for (int o = 0; o < 8; o++) {
                RationalDixonZ2 b = RationalDixonZ2.basis(q, o);
                for (int j = 0; j < states.size(); j++) {
                    RationalDixonZ2 result = b.multiply(states.get(j).vector());
                    RationalVector resV = result.toVector();
                    
                    // Check if resV is in span of B
                    // c = G_inv * B^T * resV
                    RationalVector coords = G_inv.multiply(B.transpose().multiply(resV));
                    
                    // Verify reconstruction
                    RationalVector reconstructed = B.multiply(coords);
                    if (!reconstructed.equals(resV)) {
                        allClosed = false;
                        failedTests++;
                        System.out.println("DEBUG: Failure with basis element: b(" + q + "," + o + ") at state j=" + j);
                        System.out.println("   b coords: " + b.coordinates);
                        System.out.println("   resV: " + resV);
                        System.out.println("   reconstructed: " + reconstructed);
                        break;
                    }
                }
                if (!allClosed) break;
            }
            if (!allClosed) break;
        }

        if (!allClosed) {
            throw new RuntimeException("Failure: Module is not closed under all 64 basis elements. Failed tests: " + failedTests);
        }

        // Now check the remaining 64 basis elements (the "odd" grade part)
        for (int q = 0; q < 8; q++) {
            for (int o = 0; o < 8; o++) {
                RationalDixonZ2 b = RationalDixonZ2.basis(q, o).multiply(DixonMinimalLeftIdeal.complexI());
                for (int j = 0; j < states.size(); j++) {
                    RationalDixonZ2 result = b.multiply(states.get(j).vector());
                    RationalVector resV = result.toVector();
                    
                    RationalVector coords = G_inv.multiply(B.transpose().multiply(resV));
                    RationalVector reconstructed = B.multiply(coords);
                    
                    if (!reconstructed.equals(resV)) {
                        allClosed = false;
                        failedTests++;
                        break;
                    }
                }
                if (!allClosed) break;
            }
            if (!allClosed) break;
        }

        if (!allClosed) {
            throw new RuntimeException("Failure: Module is not closed under the full 128 basis elements. Failed tests: " + failedTests);
        }
    }
}
