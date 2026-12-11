package mathematics;

import java.io.Serializable;
import java.util.*;

/**
 * Algebraic structure for spectral theory computations.
 */
public final class SpectralTheoryAlgebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private List<java.lang.Object> operators;
    private List<mathematics.linear.IntegerMatrix> matrices;
    private Map<java.lang.Object, java.lang.Object> eigenmaps;
    
    public SpectralTheoryAlgebra() {
        this.operators = new ArrayList<>();
        this.matrices = new ArrayList<>();
        this.eigenmaps = new HashMap<>();
    }
    
    public List<java.lang.Object> getOperators() {
        return Collections.unmodifiableList(operators);
    }
    
    public void setOperators(List<java.lang.Object> operators) {
        this.operators = new ArrayList<>(operators);
    }
    
    public List<mathematics.linear.IntegerMatrix> getMatrices() {
        return Collections.unmodifiableList(matrices);
    }
    
    public Map<java.lang.Object, java.lang.Object> getEigenmaps() {
        return Collections.unmodifiableMap(eigenmaps);
    }
}
