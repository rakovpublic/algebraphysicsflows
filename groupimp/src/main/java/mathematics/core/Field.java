package mathematics.core;

import java.util.List;
import java.math.BigInteger;
import algebra.AbstractAlgebra;

/**
 * Field - characteristic 0 or finite field.
 */
public class Field extends AbstractAlgebra {
    private final boolean charZero;
    private int characteristic = 0;
    private String name; // Changed from final to mutable
    
    public Field(String name) {
        this.name = (name != null ? name : "Field");
        this.charZero = true;
    }
    
    @Deprecated
    public Field(boolean charZero) {
        super(); // No name - will cause issue unless parent has default constructor
        this.charZero = charZero;
        this.name = "Field";
    }
    
    public boolean getCharZero() { return charZero; }
    
    public int getCharacteristic() { return characteristic; }
    
    @Deprecated
    public void setCharacteristic(int value) {
        if (value > 0 && value < Character.MAX_VALUE) {
            this.characteristic = value;
        }
    }
    
    @Deprecated
    public boolean isCharacteristicZero() { return charZero; }
}
