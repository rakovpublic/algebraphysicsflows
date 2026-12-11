package mathematics;

import java.io.Serializable;
import java.util.*;

/**
 * Algebraic structure for lattice and order theory computations.
 */
public final class LatticeOrderTheoryAlgebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private List<java.lang.Object> lattices;
    private Map<java.lang.Object, java.lang.Object> orderRelations;
    private Set<java.lang.Object> joinOperations;
    private Set<java.lang.Object> meetOperations;
    
    public LatticeOrderTheoryAlgebra() {
        this.lattices = new ArrayList<>();
        this.orderRelations = new HashMap<>();
        this.joinOperations = new HashSet<>();
        this.meetOperations = new HashSet<>();
    }
    
    public List<java.lang.Object> getLattices() {
        return Collections.unmodifiableList(lattices);
    }
    
    public void setLattices(List<java.lang.Object> lattices) {
        this.lattices = new ArrayList<>(lattices);
    }
    
    public Map<java.lang.Object, java.lang.Object> getOrderRelations() {
        return Collections.unmodifiableMap(orderRelations);
    }
    
    public Set<java.lang.Object> getJoinOperations() {
        return Collections.unmodifiableSet(joinOperations);
    }
    
    public Set<java.lang.Object> getMeetOperations() {
        return Collections.unmodifiableSet(meetOperations);
    }
}
