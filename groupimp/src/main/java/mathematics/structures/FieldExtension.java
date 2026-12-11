package mathematics.structures;

import java.io.Serializable;

/**
 * Field Extension mathematical structure.
 * Represents an extension field over a base field.
 */
public class FieldExtension implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private Object baseField;
    private Object extensionField;
    private int degree;
    
    public FieldExtension() {
        this("FieldExtension");
    }
    
    public FieldExtension(String name) {
        this.name = name;
        this.baseField = null;
        this.extensionField = null;
        this.degree = 0;
    }
    
    public FieldExtension(String name, Object baseField, Object extensionField, int degree) {
        this.name = name;
        this.baseField = baseField;
        this.extensionField = extensionField;
        this.degree = degree;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Object getBaseField() {
        return baseField;
    }
    
    public void setBaseField(Object baseField) {
        this.baseField = baseField;
    }
    
    public Object getExtensionField() {
        return extensionField;
    }
    
    public void setExtensionField(Object extensionField) {
        this.extensionField = extensionField;
    }
    
    public int getDegree() {
        return degree;
    }
    
    public void setDegree(int degree) {
        this.degree = degree;
    }
}
