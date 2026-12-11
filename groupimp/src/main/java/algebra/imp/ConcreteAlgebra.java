package algebra.imp;

import java.io.Serializable;
import java.util.List;
import java.math.BigInteger;

/** Concrete algebra implementation. */
public class ConcreteAlgebra extends Algebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    public ConcreteAlgebra() {
        super();
    }
    
    public abstract String getName();
    
    @Override
    public String toString() {
        return "ConcreteAlgebra{name='" + getName() + "'}";
    }
}
