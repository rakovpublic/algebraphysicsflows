package mathematics.core;

/**
 * Abstract base class for algebraic structures.
 */
public abstract class AbstractAlgebra {
    
    protected String name;
    protected Object zeroElement;
    protected Object oneElement;
    
    public AbstractAlgebra(String name) {
        this.name = (name != null ? name : getClass().getSimpleName());
        this.zeroElement = 0;
        this.oneElement = 1;
    }

    @Override
    public String toString() {
        return "AbstractAlgebra{name='" + name + "'}";
    }
}
