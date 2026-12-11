package mathematics.structures;

import java.util.List;
import mathematics.core.Outcome;

/**
 * Custom member flat operation implementation.
 */
public class CustomMemberFlatOperation<A,V> extends FlatOpMembers {
    private Object target;
    
    @Override
    public Object getTarget() {
        return target != null ? target : Algebra.class;
    }
    
    public void setTarget(Object target) {
        this.target = target;
    }
    
    @Override
    public Class<?> getSecondElementClass() {
        return Algebra.class;
    }
    
    protected <T> Outcome<Object, List<T>> performOperation(Object input) {
        return Outcome.success(null);
    }
}
