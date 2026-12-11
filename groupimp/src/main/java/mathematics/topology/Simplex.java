package mathematics.topology;

import java.util.ArrayList;
import java.util.List;

/**
 * Simplex representation.
 */
public class Simplex {
    private List<Integer> vertices;
    
    public Simplex(List<Integer> vertexList) {
        this.vertices = new ArrayList<>(vertexList);
    }
    
    public Simplex(int... vertexIds) {
        this.vertices = new ArrayList<>();
        for (int v : vertexIds) {
            this.vertices.add(v);
        }
    }
    
    public List<Integer> getVertexList() {
        return vertices;
    }
    
    public int degree() {
        if (vertices.isEmpty()) return -1;
        return vertices.size() - 1;
    }
    
    @Override
    public String toString() {
        return "Simplex{" + vertices + "}";
    }
}
