package operations.simple;

import mathematics.core.SerializableCore;
import mathematics.core.Outcome;
import operations.IAbsOperation;

/**
 * ClosedOperation - closed operation implementation.
 */
public final class ClosedOperation extends AbstractOperation implements IAbsOperation, Serializable {
    
    public ClosedOperation() {
        super("ClosedOperation");
    }
    
    @Override
    public Class getSecondElementClass() {
        return Object.class;
    }
    
    @Override
    public Outcome execute() {
        try {
            String id = "ClosedOp_" + System.currentTimeMillis();
            return Outcome.newSuccess(Object.class);
        } catch (Exception e) {
            return Outcome.fail(e.getMessage());
        }
    }
}
