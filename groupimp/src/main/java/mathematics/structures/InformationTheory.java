package mathematics.structures;

import java.math.BigInteger;
import java.util.*;

public class InformationTheory {
    
    public static int min(int x, int y, int z) {
        return Math.min(x, Math.min(y, z));
    }
    
    public static BigInteger gcd(BigInteger a, BigInteger b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Null argument");
        }
        return a.gcd(b);
    }
    
    public static double entropy(int n, int... counts) {
        if (n <= 0) {
            return 0.0;
        }
        
        double total = 0;
        for (int count : counts) {
            total += count;
        }
        
        if (total == 0) {
            return 0.0;
        }
        
        double entropy = 0.0;
        for (int count : counts) {
            if (count > 0) {
                double p = (double) count / total;
                entropy -= p * Math.log(p);
            }
        }
        
        return entropy;
    }
}
