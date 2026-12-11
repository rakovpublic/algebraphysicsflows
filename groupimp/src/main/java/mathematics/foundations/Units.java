package mathematics.foundations;

import java.io.Serializable;

/**
 * Unit types for dimension analysis.
 */
public class Units implements Serializable {
    public static final long serialVersionUID = 1L;
    
    /** Dimensional unit base class */
    public abstract static class BaseUnit implements Serializable {
        private String name;
        private double magnitude;
        
        public BaseUnit(String name, double magnitude) {
            this.name = name;
            this.magnitude = magnitude;
        }
    }
    
    /** Identity unit */
    public static final Unit EMPTY_UNIT = new Unit("empty", 1.0);
}
