package mathematics.topology;

import java.io.Serializable;
import java.util.*;

/**
 * Simplicial complex structure for algebraic topology.
 */
public final class SimplicialComplex implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String name;
    private List<Set<Object>> simplices;
    private Set<Object> vertices;
    
    public SimplicialComplex(String name) {
        this.name = name;
        this.simplices = new ArrayList<>();
        this.vertices = new HashSet<>();
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public List<Set<Object>> getSimplex() {
        return Collections.unmodifiableList(simplices);
    }
    
    public void addSimplex(Set<Object> simplex) {
        this.simplices.add(simplex);
        for (Object v : simplex) {
            this.vertices.add(v);
        }
    }
    
    public Set<Object> getVertices() {
        return Collections.unmodifiableSet(vertices);
    }
}
