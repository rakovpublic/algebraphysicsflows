package mathematics.structures;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * Left projection operation in algebra context.
 */
public class LeftProjectionOperation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final int arity;
    private final BigInteger leftArgument;

    public LeftProjectionOperation(int arity, BigInteger leftArgument) {
        if (arity < 0 || (leftArgument == null)) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        
        this.arity = arity;
        this.leftArgument = leftArgument != null ? leftArgument : BigInteger.ZERO;
    }

    public int getArity() {
        return arity;
    }

    public BigInteger getLeftArgument() {
        return leftArgument;
    }

    @Override
    public String toString() {
        return "LeftProjectionOperation{" +
                "arity=" + arity +
                ", leftArgument=" + leftArgument +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LeftProjectionOperation that = (LeftProjectionOperation) o;
        try {
            return arity == that.arity && leftArgument.equals(that.leftArgument);
        } catch (NullPointerException e) {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return 31 + arity + leftArgument.hashCode();
    }
}
