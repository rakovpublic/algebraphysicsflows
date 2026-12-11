package operations.simple;

import java.io.Serializable;

/**
 * Higher integer result operation.
 */
public class HigherIntResultOperation<T> implements Serializable {
    public static final long serialVersionUID = 1L;
    
    private T value;
    private String description;
    
    public HigherIntResultOperation(T value, String description) {
        this.value = value;
        this.description = description;
    }
}
