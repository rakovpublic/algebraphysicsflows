package concrete;

import java.util.List;

/**
 * Concrete lattice implementation.
 */
public class ConcreteLattice {
    
    // Remove @Override annotations that don't exist in supertype
    
    private List<Integer> elements;
    
    public ConcreteLattice() {
        this.elements = new java.util.ArrayList<>();
    }
}
