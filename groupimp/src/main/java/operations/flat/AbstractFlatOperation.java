package operations.flat;

import java.io.Serializable;

/**
 * Abstract base class for flat operations.
 */
public abstract class AbstractFlatOperation<T> implements Serializable {
    public static final long serialVersionUID = 1L;
    
    protected String name;
    protected T result;
    
    protected AbstractFlatOperation(String name) {
        this.name = name;
    }
    
    protected AbstractFlatOperation() {
        this.name = "<unnamed>";
    }
    
    public String getName() {
        return name;
    }
}
