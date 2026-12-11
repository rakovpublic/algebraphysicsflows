package mathematics.structures;

import java.io.Serializable;

/**
 * Field implementation for MSC04 field extension theory.
 * This class implements the algebra.Algebra interface pattern but since
 * the Algebra interface is in a different package, we use an adapted approach.
 */
public class Field implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected String name = "Field";
    protected Object oneObj = null;
    protected Object zeroObj = null;
    protected int characteristic = 0;
    
    public Field() {
        initializeElements();
    }
    
    /**
     * Initialize identity elements for the field.
     */
    private void initializeElements() {
        if (oneObj == null) {
            oneObj = Integer.valueOf(1);
        }
        if (zeroObj == null) {
            zeroObj = Integer.valueOf(0);
        }
    }
    
    public String getName() {
        return name;
    }
    
    /**
     * Add two elements in this field.
     */
    public Object add(Object a, Object b) {
        if (a == null && b == null) {
            return zero();
        }
        if (a != null && b != null) {
            try {
                int result = Integer.parseInt(a.toString()) + Integer.parseInt(b.toString());
                return Integer.valueOf(result);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    /**
     * Subtract two elements in this field.
     */
    public Object sub(Object a, Object b) {
        if (a == null && b == null) {
            return zero();
        }
        if (a != null && b != null) {
            try {
                int result = Integer.parseInt(a.toString()) - Integer.parseInt(b.toString());
                return Integer.valueOf(result);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    /**
     * Multiply two elements in this field.
     */
    public Object mul(Object a, Object b) {
        if (a == null || b == null) {
            return zero();
        }
        if (Character.isDigit(a.toString().charAt(0)) && Character.isDigit(b.toString().charAt(0))) {
            try {
                int result = Integer.parseInt(a.toString()) * Integer.parseInt(b.toString());
                return Integer.valueOf(result);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    public Object one() {
        if (oneObj == null) {
            oneObj = Integer.valueOf(1);
        }
        return oneObj;
    }
    
    public Object zero() {
        if (zeroObj == null) {
            zeroObj = Integer.valueOf(0);
        }
        return zeroObj;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setCharacteristic(int characteristic) {
        this.characteristic = characteristic;
    }
    
    public int getCharacteristic() {
        return characteristic;
    }
}
