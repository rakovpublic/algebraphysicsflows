package operations.simple;

import mathematics.core.Outcome;

public class IntSumOperation implements IOperation {
    private String description = "Integer Sum";
    
    public IntSumOperation() {
        this.description = "Integer Sum";
    }
    
    public IntSumOperation(String description) {
        this.description = (description != null ? description : "Integer Sum");
    }
    
    @Override
    public String getDescription() {
        return description;
    }
    
    @Override
    public Class<?> getResultBaseClass() {
        return Integer.class;
    }
    
    @Override
    public Class<?> getSecondElementClass() {
        return Integer.class;
    }
    
    @Override
    public Outcome<Object, Object> performOperation(Object first, Object second) {
        if (first == null || second == null) {
            return Outcome.failure(new mathematics.core.MathFailure(mathematics.core.MathFailure.Kind.INVALID_ARGUMENT, "Null arguments"));
        }
        return Outcome.success(null);
    }
}
