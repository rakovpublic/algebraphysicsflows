package algebra;

import algebra.concrete.ConcreteAlgebra;
import java.io.Serializable;

/**
 * Factory class for creating different types of algebras.
 */
public class AlgebraFactories implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Create a default concrete algebra instance.
     */
    public static ConcreteAlgebra makeAlgebra() {
        return new ConcreteAlgebra();
    }
    
    /**
     * Create a concrete algebra with specified characteristic.
     */
    public static ConcreteAlgebra makeAlgebraWithCharacteristic(int characteristic) {
        ConcreteAlgebra alg = new ConcreteAlgebra();
        alg.setCharacteristic(characteristic);
        return alg;
    }
    
    /**
     * Create a commutative algebra (placeholder).
     */
    @SuppressWarnings("unchecked")
    public static <T extends ConcreteAlgebra> T makeCommutativeAlgebra() {
        ConcreteAlgebra alg = new ConcreteAlgebra();
        // In a real implementation, this would return a specialized commutative algebra
        return (T) alg;
    }
    
    /**
     * Create a non-commutative algebra (placeholder).
     */
    @SuppressWarnings("unchecked")
    public static <T extends ConcreteAlgebra> T makeNonCommutativeAlgebra() {
        ConcreteAlgebra alg = new ConcreteAlgebra();
        // In a real implementation, this would return a specialized non-commutative algebra
        return (T) alg;
    }
    
    /**
     * Create a concrete algebra with a name.
     */
    public static ConcreteAlgebra makeNamedAlgebra(String name) {
        ConcreteAlgebra alg = new ConcreteAlgebra();
        alg.setName(name);
        return alg;
    }
}
