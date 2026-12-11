package mathematics.core;

import java.io.Serializable;

/**
 * Operation returning second result.
 */
public class SecondResultOperation<T, U, V> implements Serializable {
    
    public static final long serialVersionUID = 1L;
    private final T first;
    private final V second;
    
    public SecondResultOperation(T first, V second) {
        this.first = first;
        this.second = second;
    }
}
