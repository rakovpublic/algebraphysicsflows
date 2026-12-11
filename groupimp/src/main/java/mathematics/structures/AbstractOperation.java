package mathematics.structures;

/**
 * Abstract base class for operations.
 */
public abstract class AbstractOperation {
    
    protected AbstractOperation() {
    }
    
    protected AbstractOperation(String identifier) {
    }
    
    // Remove the @Override annotation that references non-existent methods
    
    public String getOperationName() {
        return "Abstract operation";
    }
}
