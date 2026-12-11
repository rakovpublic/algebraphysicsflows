package mathematics.structures;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;
import java.util.function.Function;

/**
 * Representation of a module or vector space.
 */
public class Representation implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private BigInteger dimension;
    private Map<BigInteger, Object> coefficients;
    
    public Representation() {
        this.dimension = BigInteger.ZERO;
        this.coefficients = new HashMap<>();
    }
    
    @Override
    public String toString() {
        return "Representation{dimension=" + dimension + '}';
    }
}
