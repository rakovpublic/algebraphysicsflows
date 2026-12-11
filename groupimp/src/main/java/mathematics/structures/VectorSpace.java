package mathematics.structures;

import algebra.Algebra;
import mathematics.core.Field;

/**
 * Vector space over a field.
 */
public class VectorSpace {
    private Field field;
    private Object[] basis;
    
    public VectorSpace(Field field) {
        super();
        this.field = field;
    }
    
    public VectorSpace() {
        // Empty constructor for now
    }
    
    @Override
    public String toString() {
        return "VectorSpace";
    }
}
