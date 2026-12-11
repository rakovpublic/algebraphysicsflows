package mathematics.core;

import java.io.Serializable;

/**
 * Marker type for calculus operations.
 */
public class Work implements Serializable {
    public static final long serialVersionUID = 1L;
    private String description;
    private boolean completed = false;
    
    public Work() {}
    
    public Work(String description) {
        this.description = description;
        this.completed = false;
    }
}
