package algebra;

import mathematics.core.SerializableCore;

/**
 * Simplex collection for simplicial complexes in algebraic topology.
 */
public class SimplexCollection<T> implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected String name = "SimplexCollection";
    protected java.util.Collection<T> simplices = java.util.Collections.emptyList();
}
