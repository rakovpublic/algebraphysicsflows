package operations.flat;

import java.io.Serializable;

/**
 * Base interface/class for flat operations.
 */
public abstract class FlatOperation extends AbstractFlatOperation<String> implements Serializable {
    public static final long serialVersionUID = 1L;
    
    protected FlatOperation(String name) {
        super(name);
    }
}
