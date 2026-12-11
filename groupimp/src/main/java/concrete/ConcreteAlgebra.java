package concrete;

import java.util.List;

/**
 * Concrete algebra implementation.
 */
public class ConcreteAlgebra {
    
    // Remove @Override annotations that don't exist in supertype
    
    private int characteristic = 0;
    
    public void setCharacteristic(int c) {
        this.characteristic = c;
    }
}
