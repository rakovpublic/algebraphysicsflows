package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

public class DebugDixon {
    public static void main(String[] args) {
        RationalDixonZ2 b = RationalDixonZ2.basis(0, 1);
        RationalDixonZ2 m = RationalDixonZ2.basis(0, 2);
        RationalDixonZ2 w = RationalDixonZ2.wittIdempotent(true);
        
        RationalDixonZ2 state = m.multiply(w);
        RationalDixonZ2 product = b.multiply(state);
        
        System.out.println("Basis b(0,1): " + b);
        System.out.println("Monomial m(0,2): " + m);
        System.out.println("Witt vacuum w: " + w);
        System.out.println("State s = m * w: " + state);
        System.out.println("Product p = b * s: " + product);
        
        // Check if product is in the span of {m_k * w}
        // We need the basis of the ideal. 
        // Since we can't easily get all monomials here, let's just check if it's 
        // "close" to some known monomial * w.
        // Specifically, check if it matches (b * m) * w.
        RationalDixonZ2 expected = b.multiply(m).multiply(w);
        System.out.println("Expected (b * m) * w: " + expected);
        
        if (product.equals(expected)) {
            System.out.println("SUCCESS: Product matches expected value.");
        } else {
            System.out.println("FAILURE: Product does not match expected value.");
        }
    }
}
