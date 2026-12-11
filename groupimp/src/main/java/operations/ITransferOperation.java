package operations;

import algebra.Algebra;
import mathematics.core.ObjectHolder;
import java.io.Serializable;

/**
 * Interface for transfer operations between algebras.
 */
public interface ITransferOperation extends IAbsOperation, ObjectHolder, Serializable {
    /**
     * Transfer an element from source algebra to target algebra.
     * @param sourceElement element from source
     * @param targetElement element in target
     * @return result of transfer
     */
    Object transfer(Object sourceElement, Object targetElement);
}
