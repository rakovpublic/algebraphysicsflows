package algebra;

import java.io.Serializable;

/**
 * Abstract base class for all algebras.
 */
public abstract class AbstractAlgebra implements Serializable {
    protected String name; // Changed from final to mutable
    
    // Default no-arg constructor for subclasses that need it
    public AbstractAlgebra() {}
    
    public AbstractAlgebra(String name) {
        this.name = (name != null ? name : getClass().getSimpleName());
    }
    
    @Override
    public String getName() { 
        if (name == null || name.isEmpty()) {
            return getClass().getSimpleName();
        }
        return name;
    }
    
    @Override
    public String toString() { 
        if (name != null) {
            return name + " (" + getClass().getSimpleName() + ")";
        }
        return "AbstractAlgebra{" + getName() + "}";
    }
}
