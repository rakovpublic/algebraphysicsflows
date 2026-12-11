package operations.simple;

import algebra.Algebra;
import mathematics.core.SerializableCore;
import mathematics.core.ObjectHolder;
import mathematics.core.Outcome;
import operations.AbstractOperation;
import operations.IAbsOperation;

/** Mixed flat operation implementation. */
public final class MixedFlatOperation extends AbstractOperation implements IAbsOperation, ObjectHolder {
    private Object firstElement;
    private Object secondElement;
    
    public MixedFlatOperation(Object firstElement, Object secondElement) {
        this.firstElement = firstElement;
        this.secondElement = secondElement;
    }
    
    @Override
    public String getIdentifier() { return "MixedFlatOperation"; }
    
    @Override
    public Class getSecondElementClass() {
        return Algebra.class;
    }
}
