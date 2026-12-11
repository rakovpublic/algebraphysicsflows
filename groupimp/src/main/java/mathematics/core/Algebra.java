package mathematics.core;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Algebra interface/type for mathematical structures.
 */
public class Algebra implements Serializable {
    private String name;
    private Object element;
    
    public Algebra() {
        this.name = "";
    }
    
    @SuppressWarnings("unchecked")
    public <T> Algebra(String name, T element) {
        if (name != null) {
            this.name = name;
        } else {
            this.name = "";
        }
        if (element != null) {
            this.element = element;
        } else {
            this.element = new Object();
        }
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getElementAs(T initialElement) {
        // Return element or initialize with default
        if (element == null && initialElement != null) {
            return (T) new Object();
        }
        return (T) element;
    }
    
    @Override
    public String toString() {
        return "Algebra{name='" + name + "', element=" + element + "}";
    }
}
