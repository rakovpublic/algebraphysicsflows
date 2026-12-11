package mathematics.foundations;

import mathematics.foundations.FiniteSet;
import java.io.Serializable;

/**
 * Inverse relation on finite sets - non-generic implementation.
 */
public class InverseRelation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected FiniteSet domainSet;
    protected Object inverseMap;
}
