package mathematics.core;

import java.io.Serializable;

/** Domain-specific number implementations for different algebraic structures. */
public class NumberDomains implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private NumberDomains() {}
    
    public Object getRealField() { return null; }
    public Object getComplexField() { return null; }
    public Object getFiniteField(int p) { return null; }
    public Object getRationalField() { return null; }
}
