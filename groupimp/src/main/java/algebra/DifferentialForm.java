package algebra;

import java.util.List;
import mathematics.core.SerializableCore;

/**
 * Differential form in exterior algebra.
 */
public class DifferentialForm<T> implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected String name = "DifferentialForm";
    protected T coefficient = null;
    protected int degree = 0;
    protected List<T> basisForms = java.util.Collections.emptyList();
}
