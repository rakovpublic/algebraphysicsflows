package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

public class MultiplicationDebug {
    public static void main(String[] args) {
        RationalDixonZ2 b01 = RationalDixonZ2.basis(0, 1);
        RationalDixonZ2 b01_sq = b01.multiply(b01);
        
        System.out.println("Basis b(0,1): " + b01);
        System.out.println("b(0,1)^2: " + b01_sq);
        
        RationalDixonZ2 vacuum = RationalDixonZ2.wittVacuum();
        RationalDixonZ2 state3 = b01.multiply(vacuum);
        RationalDixonZ2 product = b01.multiply(state3);
        
        System.out.println("Vacuum: " + vacuum);
        System.out.println("State 3 (b(0,1)*w): " + state3);
        System.out.println("Product (b(0,1)*(b(0,1)*w)): " + product);
        
        RationalVector pVec = product.toVector();
        for(int i=0; i<128; i++) {
            if(pVec.get(i).signum() != 0) {
                System.out.println("Non-zero at index " + i + ": " + pVec.get(i));
            }
        }
    }
}
