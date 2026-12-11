package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

public class MultiplicationTest {
    public static void main(String[] args) {
        RationalDixonZ2 b01 = RationalDixonZ2.basis(0, 1);
        RationalDixonZ2 state3 = DixonMinimalLeftIdeal.model().states().get(3).vector();
        
        RationalDixonZ2 product = b01.multiply(state3);
        System.out.println("Basis b(0,1): " + b01);
        System.out.println("State 3: " + state3);
        System.out.println("Product: " + product);
        
        RationalVector pVec = product.toVector();
        System.out.println("Product Vector: " + pVec);
        
        // Check if in span of states
        RationalMatrix basisMatrix = DixonMinimalLeftIdeal.model().columnMatrix(
            DixonMinimalLeftIdeal.model().states().stream().map(s -> s.vector()).toList()
        );
        // This part is tricky because I don't know the exact rank logic in the test
        // but I can at least see the values.
    }
}
