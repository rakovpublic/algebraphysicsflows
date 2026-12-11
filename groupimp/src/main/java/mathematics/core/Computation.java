package mathematics.core;

public class Computation {
    private final Object result;
    
    public Computation(Object result) {
        this.result = result;
    }
    
    @Deprecated
    public Computation() {
        this(null);
    }
}
