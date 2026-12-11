package algebra;

import mathematics.core.SerializableCore;

/**
 * Matrix class for linear algebra and spectral theory.
 */
public class Matrix<T> implements SerializableCore {
    private static final long serialVersionUID = 1L;
    
    protected int rows, cols;
    protected java.util.List<java.util.List<T>> data = null;
}
