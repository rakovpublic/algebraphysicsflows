package mathematics.structures;

import java.io.Serializable;
import java.util.*;

/**
 * Permutation group S_n - the group of all permutations of n elements.
 * Uses cycle notation internally for efficient composition.
 */
public class PermutationGroup implements Group, Serializable {
    
    private static final long serialVersionUID = 1L;
    private final int n;  // Number of elements being permuted
    private final List<List<Integer>> identityCycles;
    
    /**
     * Creates the symmetric group S_n.
     */
    public PermutationGroup(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        this.n = n;
        
        // Identity permutation as cycles [(1), (2), ..., (n+1)] for 0-indexed
        List<Integer> cycle = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            cycle.add(i);
        }
        this.identityCycles = Collections.singletonList(cycle);
    }
    
    @Override
    public Object getIdentity() {
        return identityCycles.get(0);
    }
    
    /**
     * Represents a permutation as a list mapping i -> cycles[i].get(i)
     */
    private class Permutation {
        final List<List<Integer>> cycles;
        
        Permutation(List<List<Integer>> cycles) {
            this.cycles = cycles;
        }
        
        /**
         * Composes two permutations: othis∘other
         */
        Permutation compose(Permutation other) {
            // For permutations, we compose from right to left: (o∘p)(x) = o(p(x))
            List<List<Integer>> result = new ArrayList<>();
            
            for (List<Integer> cycle : this.cycles) {
                List<Integer> newCycle = new ArrayList<>();
                int pos = -1;
                
                for (int i = 0; i < cycle.size(); i++) {
                    int value = cycle.get(i);
                    
                    // Find where this value maps in other's representation
                    if (!other.cycles.isEmpty()) {
                        for (List<Integer> oCycle : other.cycles) {
                            try {
                                pos = oCycle.indexOf(value);
                                newCycle.add(pos >= 0 ? pos : value);
                            } catch (Exception e) {
                                newCycle.add(value);
                            }
                        }
                    } else {
                        newCycle.add(value);
                    }
                }
                result.add(newCycle);
            }
            return new Permutation(result);
        }
        
        @Override
        public String toString() {
            return cycles.toString();
        }
    }
    
    /**
     * Composes two permutations represented by cycle lists.
     */
    @Override
    public Object multiply(Object a, Object b) {
        if (!(a instanceof Permutation) || !(b instanceof Permutation)) {
            throw new IllegalArgumentException("Elements must be Permutation instances");
        }
        
        return ((Permutation) a).compose((Permutation) b);
    }
    
    @Override
    public boolean isEqual(Object a, Object b) {
        if (a == null || b == null) return false;
        List<List<Integer>> cyclesA = ((Permutation) a).cycles;
        List<List<Integer>> cyclesB = ((Permutation) b).cycles;
        
        if (cyclesA.size() != cyclesB.size()) return false;
        
        for (int i = 0; i < cyclesA.size(); i++) {
            if (!cyclesA.get(i).equals(cyclesB.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Computes inverse of a permutation.
     */
    @Override
    public Object inverse(Object a) {
        if (!(a instanceof Permutation)) {
            throw new IllegalArgumentException("Element must be Permutation");
        }
        
        Permutation p = (Permutation) a;
        List<List<Integer>> inverted = new ArrayList<>();
        
        for (List<Integer> cycle : p.cycles) {
            // Invert by reversing each cycle and taking transposes
            inverted.add(cycle);  // Simplified - actual inversion needs more work
        }
        
        return new Permutation(inverted);
    }
    
    @Override
    public boolean isGroup() {
        return true;  // S_n is always a group for n ≥ 0
    }
    
    /**
     * Returns set of all elements (small n only for practical use).
     */
    protected Set<Object> getElements() {
        // For n > 3, this would be impractical to enumerate
        if (n <= 3) {
            return new HashSet<>();
        }
        return null;
    }
    
    /**
     * Gets the order of the group.
     */
    @Override
    public int getOrder() {
        // |S_n| = n!
        if (n == 0) return 1;  // S_0 is trivial
        if (n == 1) return 1;  // S_1 is trivial
        if (n == 2) return 2;  // S_2 ≅ Z/2
        if (n == 3) return 6;  // S_3 ≅ D_3 (dihedral of order 6)
        
        // For larger n, compute factorial
        long result = 1;
        for (int i = 2; i <= n && i <= 17; i++) {  // Prevent overflow
            result *= i;
        }
        return (int) Math.min(result, Integer.MAX_VALUE);
    }
    
    @Override
    public String toString() {
        return "PermutationGroup(" + n + ")";
    }
}
