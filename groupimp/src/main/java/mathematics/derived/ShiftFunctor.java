package mathematics.derived;

import java.io.Serializable;

/** Shift functor for derived categories (degree shifting). */
public class ShiftFunctor implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public static ShiftFunctor createShiftFunctor(String name) {
        return new ShiftFunctor(name);
    }
    
    public static ShiftFunctor createInverseShiftFunctor(String name) {
        return new ShiftFunctor("-1", true);
    }
    
    private String name;
    private boolean isInverse;
    
    public ShiftFunctor(String name) {
        this.name = name;
        this.isInverse = false;
    }
    
    public ShiftFunctor(String name, boolean isInverse) {
        this.name = name;
        this.isInverse = isInverse;
    }
    
    @Override
    public String toString() {
        return "ShiftFunctor{name='" + this.name + "', isInverse=" + this.isInverse + "}";
    }
}
