package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.numbers.DAOJointModuleDecomposition;
import operations.IAbsOperation;
import java.io.Serializable;

/**
 * Registration for the joint module decomposition operation.
 */
public final class DAODecompositionRegistration implements OperationRegistration {
    public DAODecompositionRegistration() {
        super("dao_decompose", "DA/O Module Decomposition", 
               null, null, null, true, false, null);
    }
}