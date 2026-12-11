package mathematics;

import java.io.Serializable;
import java.util.*;

/**
 * Algebraic structure for homotopy and homology computations.
 */
public final class HomotopyHomologyAlgebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private List<java.lang.Object> chains;
    private Map<java.lang.Object, java.lang.Object> boundaryMaps;
    
    public HomotopyHomologyAlgebra() {
        this.chains = new ArrayList<>();
        this.boundaryMaps = new HashMap<>();
    }
    
    public List<java.lang.Object> getChains() {
        return Collections.unmodifiableList(chains);
    }
    
    public void setChains(List<java.lang.Object> chains) {
        this.chains = new ArrayList<>(chains);
    }
    
    public Map<java.lang.Object, java.lang.Object> getBoundaryMaps() {
        return Collections.unmodifiableMap(boundaryMaps);
    }
    
    public void addChain(java.lang.Object chain) {
        this.chains.add(chain);
    }
}
