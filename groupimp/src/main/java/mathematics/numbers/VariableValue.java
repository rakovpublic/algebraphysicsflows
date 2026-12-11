package mathematics.numbers;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Represents a variable value in an equation solution.
 * MSC2020: 12-08 (General mathematical concepts)
 */
public class VariableValue<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final String variableName;
    private final T value;

    public VariableValue(String variableName, T value) {
        this.variableName = variableName;
        this.value = value;
    }
    
    public String getVariableName() {
        return variableName;
    }
    
    public T getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return variableName + " = " + value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VariableValue<?> that = (VariableValue<?>) o;
        return Objects.equals(variableName, that.variableName) && 
               Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(variableName, value);
    }
}
