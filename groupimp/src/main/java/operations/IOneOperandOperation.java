package operations;

import mathematics.core.AbstractAlgebra;

/**
 * IOneOperandOperation - interface for single operand operations.
 */
public interface IOneOperandOperation<T> {
    
    /**
     * Execute the operation on the single operand.
     */
    Object execute();
}
