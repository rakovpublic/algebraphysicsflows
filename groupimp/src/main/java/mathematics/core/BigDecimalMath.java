package mathematics.core;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Mathematical utilities for exact arithmetic with BigDecimal.
 */
public class BigDecimalMath implements Serializable {
    public static final long serialVersionUID = 1L;
    
    /** Addition with arbitrary precision */
    public static BigDecimal addExact(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }
    
    /** Multiplication with arbitrary precision */
    public static BigDecimal multiplyExact(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }
    
    /** Division with remainder */
    public static BigDecimal[] divideWithRemainder(BigDecimal dividend, BigDecimal divisor, int scale) {
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return new BigDecimal[] { dividend.divide(divisor, Math.min(100, scale + 2), BigDecimal.ROUND_HALF_UP),
                                  dividend.remainder(divisor) };
    }
}
