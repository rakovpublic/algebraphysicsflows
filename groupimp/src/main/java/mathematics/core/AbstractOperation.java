package mathematics.core;

import java.io.Serializable;

/**
 * Abstract base class for flat operations with identifier and target support.
 */
public abstract class AbstractOperation implements FlatOpMembers, Serializable {
    
    private String identifier;
    private Object target;
    private Object defaultElement;
    
    public AbstractOperation() {
        this.identifier = "";
        this.target = null;
        this.defaultElement = null;
    }
    
    @Override
    public String getIdentifier() {
        return identifier;
    }
    
    @Override
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
    
    @Override
    public Object getTarget() {
        return target;
    }
    
    @Override
    public void setTarget(Object target) {
        this.target = target;
    }
    
    @Override
    public Object getDefaultElement() {
        return defaultElement;
    }
    
    @Override
    public void setDefaultElement(Object element) {
        this.defaultElement = element;
    }
    
    /**
     * Execute the operation.
     */
    public abstract Outcome execute();
}
