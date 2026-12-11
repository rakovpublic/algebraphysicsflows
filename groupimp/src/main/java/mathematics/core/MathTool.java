package mathematics.core;

import java.util.List;
import java.util.Objects;
import mathematics.linear.IntegerVector;

/**
 * Collection of mathematical utility functions.
 */
public class MathTool {
    private MathTool() {} // Utility class
    
    public static boolean isNumeric(Object obj) {
        if (obj == null) return false;
        try {
            Double.parseDouble(obj.toString());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    @Deprecated
    public static IntegerVector zeroVector(int size) {
        List<Integer> zeros = new java.util.ArrayList<>();
        for (int i = 0; i < size; i++) {
            zeros.add(0);
        }
        return new IntegerVector(zeros);
    }
    
    public static int abs(int x) {
        return x >= 0 ? x : -x;
    }
    
    // Additional methods for ConcreteAlgebrasExample
    public static MathTool getInstance() { return new MathTool(); }
    
    public static java.math.BigInteger add(java.math.BigInteger a, java.math.BigInteger b) {
        return a.add(b);
    }
    
    public static java.math.BigInteger gcd(int x, int y) {
        if (y == 0) return java.math.BigInteger.valueOf(x);
        if (x == 0) return java.math.BigInteger.valueOf(y);
        int g = java.lang.Math.abs(x), k = java.lang.Math.abs(y);
        while (k != 0) {
            int temp = k;
            k = g % k;
            g %= k;
            int t = g;
            g = k;
            k = t;
        }
        return java.math.BigInteger.valueOf(x >= 0 ? g : -g);
    }
    
    public static long permutation(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;
        if (n < k) return 0;
        java.math.BigInteger result = java.math.BigInteger.ONE;
        for (int i = 0; i < k; i++) {
            result = result.multiply(java.math.BigInteger.valueOf(n - i));
        }
        // Divide by k!
        for (int i = 1; i <= k; i++) {
            result = result.divide(java.math.BigInteger.valueOf(i));
        }
        return result.longValue();
    }
    
    public static long combination(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;
        if (n < k) return 0;
        int smaller = Math.min(k, n - k);
        java.math.BigInteger result = java.math.BigInteger.ONE;
        for (int i = 0; i < smaller; i++) {
            result = result.multiply(java.math.BigInteger.valueOf(n - i));
        }
        // Divide by smaller!
        for (int i = 1; i <= smaller; i++) {
            result = result.divide(java.math.BigInteger.valueOf(i));
        }
        return result.longValue();
    }
}
