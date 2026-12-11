package operations;

import mathematics.core.Outcome;

/**
 * Abstract base class for flat operations.
 */
public abstract class AbstractFlatOperation extends AbstractOperation {
    
    protected AbstractFlatOperation(String identifier, Object data) {
        super(identifier);
        if (data != null) {
            this.setData(data);
        }
    }
    
    @Override
    public Outcome<Object, ?> evaluate(Object input) {
        // Default implementation - subclasses should override
        return Outcome.success(null);
    }
}
