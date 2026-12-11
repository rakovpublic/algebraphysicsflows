package operations.simple;

import java.io.Serializable;

/**
 * Abstract base operation.
 */
public abstract class AbstractOperation implements Serializable {
    public static final long serialVersionUID = 1L;
    
    private String name;
    
    protected AbstractOperation(String name) {
        this.name = name;
    }
}
