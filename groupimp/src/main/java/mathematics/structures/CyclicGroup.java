package mathematics.structures;

import java.io.Serializable;
import java.util.*;

/**
 * Cyclic group Z/nZ (integers modulo n) with addition as operation.
 * Every cyclic group is isomorphic to Z/nZ for some n or infinite Z.
 */
public class CyclicGroup implements Group, Serializable {
    
    private static final long serialVersionUID = 1L;
    private final int n;  // Order of the group (n=0 means infinite Z)
    private final int generator;
    private final Map<Integer, Integer> powers;
    
    /**
     * Creates a finite cyclic group of order n.
     */
    public CyclicGroup(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Order must be non-negative: " + n);
        }
        this.n = n;
        this.generator = 1;  // Generator for additive cyclic group
        
        powers = new HashMap<>();
        addPowers();
    }
    
    /**
     * Creates infinite cyclic group (isomorphic to integers Z).
     */
    public CyclicGroup() {
        this.n = 0;
        this.generator = 1;
        this.powers = new HashMap<>();
    }
    
    private void addPowers() {
        // For additive group, powers[i] = i * generator
        for (int i = -n + 2; i <= n && i != 0; i++) {
            int value = (i % n + n) % n;
            powers.put(i, value);
        }
    }
    
    @Override
    public Object getIdentity() {
        return 0;
    }
    
    @Override
    public boolean isEqual(Object a, Object b) {
        if (a instanceof Integer && b instanceof Integer) {
            int va = ((Integer) a).intValue();
            int vb = ((Integer) b).intValue();
            
            // For finite cyclic groups, elements are modulo n
            if (n > 0) {
                return (va % n + n) % n == (vb % n + n) % n;
            } else {
                return va.equals(vb);
            }
        }
        return false;
    }
    
    @Override
    public Object multiply(Object a, Object b) {
        // Additive group: a + b mod n
        if (n > 0) {
            int sum = ((Integer) a).intValue() + ((Integer) b).intValue();
            return (sum % n + n) % n;
        } else {
            return ((Integer) a).intValue() + ((Integer) b).intValue();
        }
    }
    
    @Override
    public Object inverse(Object a) {
        // Additive inverse: -a mod n
        if (n > 0) {
            int neg = -((Integer) a).intValue();
            return (neg % n + n) % n;
        } else {
            return -((Integer) a).intValue();
        }
    }
    
    @Override
    public boolean isGroup() {
        // Cyclic groups always satisfy group axioms
        return true;
    }
    
    @Override
    public int getOrder() {
        return n;
    }
    
    /**
     * Generates the powers/elements of this cyclic group.
     */
    public Set<Object> getElements() {
        if (n <= 0) {
            // For infinite case, return empty set or special marker
            return new HashSet<>();
        }
        
        Set<Object> elements = new HashSet<>();
        for (int i = 0; i < n; i++) {
            elements.add(i);
        }
        return elements;
    }
    
    /**
     * Gets all generators of this cyclic group.
     */
    public List<Integer> getGenerators() {
        if (n <= 0) return new ArrayList<>();
        
        // Generators are elements coprime to n
        List<Integer> generators = new ArrayList<>();
        for (int g = 1; g < n; g++) {
            if (gcd(g, n) == 1) {
                generators.add(g);
            }
        }
        return generators;
    }
    
    /**
     * Computes gcd of two integers.
     */
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
    
    /**
     * Converts to additive notation.
     */
    @Override
    public String toString() {
        if (n == 0) {
            return "Z (infinite cyclic group)";
        } else {
            return "Z/" + n + "Z (cyclic group of order " + n + ")";
        }
    }
}
