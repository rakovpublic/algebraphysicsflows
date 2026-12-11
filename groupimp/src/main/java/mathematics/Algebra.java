package mathematics;

import java.io.Serializable;

/**
 * Abstract Algebra interface defining basic algebra operations.
 */
public interface Algebra extends Serializable {
    
    /** Returns the name of this algebra */
    String getName();
    
    /** Build an algebra item from a value */
    Object buildAlgebraItem(Object value);
    
    /** Check if algebra is empty */
    boolean isEmpty();
}
