package algebra;

import java.util.Map;
import mathematics.core.SerializableCore;

/**
 * Linear operator on vector spaces for spectral theory.
 */
public class LinearOperator<T> implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected String name = "LinearOperator";
    protected int dimension = 0;
    protected Map<Integer, Double> eigenvalues = java.util.Collections.emptyMap();
}
