package operations.simple;

import java.io.Serializable;

/**
 * Partitioning class for set theory operations.
 */
public class Partitioning implements Serializable {
    public static final long serialVersionUID = 1L;
    
    private int elementsCount;
    private String partitionName;
    
    public Partitioning(int elementsCount, String name) {
        this.elementsCount = elementsCount;
        this.partitionName = name;
    }
}
