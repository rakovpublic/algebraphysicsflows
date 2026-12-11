package mathematics.structures;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Combinatorial designs implementation.
 */
public class CombinatorialDesigns implements Iterable<String> {
    private List<Object> points = new ArrayList<>();
    private List<Object> blocks = new ArrayList<>();
    
    public void addPoint(Object point) {
        this.points.add(point);
    }
    
    public void addBlock(Object block) {
        this.blocks.add(block);
    }
    
    @Override
    public Iterator<String> iterator() {
        return null; // Stub implementation
    }
    
    /**
     * Get the number of points.
     */
    public int sizePoints() {
        return points.size();
    }
    
    /**
     * Get the number of blocks.
     */
    public int sizeBlocks() {
        return blocks.size();
    }
}
