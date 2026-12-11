package mathematics.topology;

import java.io.Serializable;
import java.util.*;

public class ChainComplex implements Serializable {
    private static final long serialVersionUID = 1L;
    protected int dimension;
    protected List<Object> chains;
    protected Map<Integer, Object> boundaryMaps;
    
    public ChainComplex() {
        this.dimension = 0;
        this.chains = new ArrayList<>();
        this.boundaryMaps = new HashMap<>();
    }
    
    public ChainComplex(int dimension) {
        this.dimension = dimension;
        this.chains = new ArrayList<>(dimension + 1);
        this.boundaryMaps = new HashMap<>();
        for (int i = 0; i <= dimension; i++) {
            chains.add(null);
        }
    }
    
    public void setBoundaryMap(int n, Map<Integer, Object> boundary) {
        if (boundary != null) {
            this.boundaryMaps.put(n, boundary);
        }
    }
    
    public Map<Integer, Object> getBoundaryMap(int n) {
        return boundaryMaps.getOrDefault(n, null);
    }
    
    @Deprecated
    @Override
    public String toString() {
        return "ChainComplex{dimension=" + dimension + ", chains=" + chains + "}";
    }
}
