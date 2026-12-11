package operations;

import java.io.Serializable;

/**
 * Base interface for mathematical operations.
 */
public interface Operation extends Serializable {
    public static final long serialVersionUID = 1L;
    
    String getName();
    int getArity();
}
