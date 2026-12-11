package mathematics.operations.flat;

import java.io.Serializable;
import mathematics.core.Computation;
import mathematics.core.FlatOpMembers;
import mathematics.core.Outcome;

/**
 * One-operand flat operation implementation.
 */
public class OneOperandFlatOperation implements Serializable, FlatOpMembers {
    
    private String identifier;
    private Object target;
    private Object defaultElement;
    private Outcome result;
    private Computation computationResult;
    
    public OneOperandFlatOperation() {
        this.identifier = null;
        this.target = null;
        this.defaultElement = null;
        this.result = new Outcome(null, null, null);
        this.computationResult = new Computation("one_operand_operation", null, null, 0);
    }
    
    @Override
    public String getIdentifier() {
        return identifier;
    }
    
    @Override
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
    
    @Override
    public Object getTarget() {
        return target;
    }
    
    @Override
    public void setTarget(Object target) {
        this.target = target;
    }
    
    @Override
    public Object getDefaultElement() {
        return defaultElement;
    }
    
    @Override
    public void setDefaultElement(Object element) {
        this.defaultElement = element;
    }
    
    public Outcome getResult() {
        return result;
    }
    
    @SuppressWarnings("unchecked")
    public Computation getComputationResult() {
        return computationResult;
    }
}
