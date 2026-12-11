package operations;

import algebra.Algebra;
import mathematics.core.ObjectHolder;
import java.io.Serializable;

/**
 * Interface for one-operand flat operations.
 */
public interface IOneOperandFlatOperation extends IAbsOperation, ObjectHolder, Serializable {
    /**
     * Get the result base class of this operation's algebra.
     */
    Class getSecondElementClass();
    
    /**
     * Perform the flat operation on input.
     * @param input input element
     * @return result of operation
     */
    Object performOperation(Object input);
}
