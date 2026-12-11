package mathematics.concrete;

import java.io.Serializable;
import mathematics.core.MathTool;

/**
 * ConcreteMathematics represents a concrete mathematical structure.
 */
public class ConcreteMathematics implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String name;
    
    public ConcreteMathematics() {
        this.name = "ConcreteMathematics";
    }
}
