package mathematics.structures;

import java.io.Serializable;
import java.util.Objects;

/**
 * A simple pair container class implementing Serializable.
 */
public class Pair<T, U> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final T first;
    private final U second;
    
    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
    
    /**
     * Get the first element.
     */
    public T getFirst() {
        return first;
    }
    
    /**
     * Get the second element.
     */
    public U getSecond() {
        return second;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pair<?, ?> pair = (Pair<?, ?>) o;
        return Objects.equals(first, pair.first) && Objects.equals(second, pair.second);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
    
    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
