package operations;

import java.io.Serializable;

/**
 * ILeftProjectionOperation - interface for left projection operations.
 */
public interface ILeftProjectionOperation<A,B> extends Serializable {
    
    /**
     * Get the class of the second element (right component).
     */
    Class getSecondElementClass();
}
