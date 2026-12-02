package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

public class VerifyStageA {
    public static void main(String[] args) {
        System.out.println("Starting Stage A Verification: Left-Ideal Property...");

        List<DixonMinimalLeftIdeal.State> states = DixonMinimalLeftIdeal.model().states();
        if (states.size() != 16) {
            throw new RuntimeException("Expected 16 states, found " + states.size());
        }

        // Construct basis matrix B (128x16)
        Rational[][] bData = new Rational[128][16];
        for (int j = 0; j < 16; j++) {
            RationalDixonZ2 v_dx = states.get(j).vector();
            RationalVector v = v_dx.toVector();
            for (int i = 0; i < 128; i++) {
                bData[i][j] = v.get(i);
            }
        }
        RationalMatrix basisMatrix = new RationalMatrix(bData);

        // Algebra basis (64 elements)
        List<RationalDixonZ2> algebraBasis = new ArrayList<>();
        // Even block
        for (int q = 0; q < 4; q++) {
            for (int o = 0; o < 8; o++) {
                algebraBasis.add(RationalDixonZ2.basis(q, o));
            }
        }
        // Odd block
        for (int i = 0; i < 32; i++) {
            // We need 32 odd elements. 
            // RationalDixonZ2.U is one. 
            // The odd block is (even block) * U.
            // But the multiplication (a + b*u)(c + d*u) = (ac + b*alpha(d)) + (ad + b*alpha(c))*u
            // Let's just use the fact that there are 32 even elements and we multiply them by U.
            // Wait, RationalDixonZ2.groupBasis(i) only gives 4. 
            // Let's use the basis(q, o) and multiply by U.
        }
        
        // Re-evaluating algebra basis:
        // The algebra is a crossed product of Q(i) and H(Q) by C2.
        // Basis = {e_i | i in {0..31}} U {u * e_i | i in {0..31}}
        // where e_i are the 32 basis elements of the H(Q) tensor Q(i) part.
        
        List<RationalDixonZ2> fullAlgebraBasis = new ArrayList<>();
        // Even elements: basis(q, o)
        for (int q = 0; q < 4; q++) {
            for (int o = 0; o < 8; o++) {
                fullAlgebraBasis.add(RationalDixonZ2.basis(q, o));
            }
        }
        // Odd elements: basis(q, o) * U
        // Since U is the group basis at index 0, and it's a crossed product:
        // We can just multiply the even basis by U.
        RationalDixonZ2 U = RationalDixonZ2.U;
        for (RationalDixonZ2 e : fullAlgebraBasis) {
            fullAlgebraBasis.add(e.multiply(U));
        }

        // Verification
        boolean allClosed = true;
        for (int i = 0; i < fullAlgebraBasis.size(); i++) {
            RationalDixonZ2 b = fullAlgebraBasis.get(i);
            for (int j = 0; j < 16; j++) {
                RationalDixonZ2 s = states.get(j).vector();
                RationalDixonZ2 product = b.multiply(s);
                RationalVector pVec = product.toVector();
                
                // Check if pVec is in span of basisMatrix
                // We can use the fact that if it's in the span, then the rank of 
                // [basisMatrix, pVec] is the same as rank of [basisMatrix]
                Rational[][] augmentedData = new Rational[128][17];
                for(int r=0; r<128; r++) {
                    for(int c=0; c<16; c++) augmentedData[r][c] = bData[r][c];
                    augmentedData[r][16] = pVec.get(r);
                }
                RationalMatrix augmentedMatrix = new RationalMatrix(augmentedData);
                
                if (augmentedMatrix.rank() > basisMatrix.rank()) {
                    System.out.println("FAILURE: Algebra basis element " + i + " * State " + j + " is not in the left ideal.");
                    System.out.println("Product: " + product);
                    allClosed = false;
                }
            }
        }

        if (allClosed) {
            System.out.println("SUCCESS: The 16-dimensional occupation basis is a left ideal of the RationalDixonZ2 algebra.");
        } else {
            System.exit(1);
        }
    }
}
