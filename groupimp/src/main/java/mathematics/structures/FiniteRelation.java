package mathematics.structures;

import java.io.Serializable;
import java.util.Set;
import java.util.HashSet;

/**
 * Finite relation with proper generic type handling.
 */
public class FiniteRelation<T> implements Serializable {
    
    private Set<Set<T>> relations;
    
    public FiniteRelation() {
        this.relations = new HashSet<>();
    }
    
    public FiniteRelation(Set<Set<T>> initialRelations) {
        if (initialRelations != null) {
            this.relations = new HashSet<>(initialRelations);
        } else {
            this.relations = new HashSet<>();
        }
    }
    
    /**
     * Add a relation to the set.
     */
    public void addRelation(Set<T> relation) {
        if (relation != null) {
            relations.add(relation);
        }
    }
    
    /**
     * Get all relations as a Set of Sets.
     */
    public Set<Set<T>> getRelations() {
        return new HashSet<>(relations);
    }
}
