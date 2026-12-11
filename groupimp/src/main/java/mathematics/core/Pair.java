package mathematics.core;

import java.io.Serializable;

/**
 * Pair type for storing two values (used in category theory and graph edges).
 */
public class Pair<T1, T2> implements Serializable {
    public static final long serialVersionUID = 1L;
    
    private final T1 first;
    private final T2 second;
    
    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }
    
    public T1 getFirst() {
        return first;
    }
    
    public T2 getSecond() {
        return second;
    }
    
    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pair)) return false;
        Pair<?, ?> that = (Pair<?, ?>) o;
        return java.util.Objects.equals(first, that.first) && 
               java.util.Objects.equals(second, that.second);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(first, second);
    }
}
