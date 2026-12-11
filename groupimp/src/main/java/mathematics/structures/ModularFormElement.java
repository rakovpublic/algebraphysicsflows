package mathematics.structures;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Element of a modular form space with exact arithmetic.
 */
public class ModularFormElement implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final BigInteger qExponent;
    private final BigInteger coefficient;
    private final BigInteger weight;
    private final int level;

    public ModularFormElement(int level, int weight, BigInteger qExponent, BigInteger coefficient) {
        if (level < 0 || weight < 0) {
            throw new IllegalArgumentException("Level and weight must be non-negative");
        }
        
        this.level = level;
        this.weight = BigInteger.valueOf(weight);
        this.qExponent = qExponent != null ? qExponent : BigInteger.ZERO;
        this.coefficient = coefficient != null ? coefficient : BigInteger.ONE;
    }

    /** Create element with zero exponent */
    public ModularFormElement(int level, int weight) {
        this(level, weight, BigInteger.ZERO, BigInteger.ONE);
    }

    public int getLevel() {
        return level;
    }

    public int getWeight() {
        return weight.intValue();
    }

    public BigInteger getQExponent() {
        return qExponent;
    }

    public BigInteger getCoefficient() {
        return coefficient;
    }

    @Override
    public ModularFormElement add(ModularFormElement other) {
        try {
            Objects.requireNonNull(other);
            
            if (level != other.level) {
                throw new ArithmeticException("Cannot add modular form elements of different levels");
            }
            
            if (weight != other.weight) {
                throw new ArithmeticException("Cannot add modular form elements of different weights");
            }
            
            return new ModularFormElement(level, weight, 
                    qExponent.add(other.qExponent), 
                    coefficient.add(other.coefficient));
        } catch (NullPointerException e) {
            throw new ArithmeticException("Null pointer in addition").initCause(e);
        }
    }

    @Override
    public ModularFormElement multiply(BigInteger scalar) {
        try {
            Objects.requireNonNull(scalar);
            
            return new ModularFormElement(level, weight, qExponent, 
                    coefficient.multiply(scalar));
        } catch (NullPointerException e) {
            throw new ArithmeticException("Null scalar in multiplication").initCause(e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        ModularFormElement that = (ModularFormElement) o;
        
        try {
            return level == that.level && 
                   weight.intValue() == that.getWeight() &&
                   coefficient.equals(that.coefficient);
        } catch (NullPointerException e) {
            throw new ArithmeticException("Null pointer in equals").initCause(e);
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, weight, qExponent, coefficient);
    }

    @Override
    public String toString() {
        return "ModularFormElement{" +
                "level=" + level +
                ", weight=" + weight +
                ", qExponent=" + qExponent +
                ", coefficient=" + coefficient +
                '}';
    }
}
