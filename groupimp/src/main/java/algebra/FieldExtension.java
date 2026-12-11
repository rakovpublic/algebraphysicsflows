package algebra;

import java.io.Serializable;
import mathematics.core.SerializableCore;

/**
 * Field extension class for field theory algebra.
 */
public class FieldExtension implements Serializable, SerializableCore {
    protected static final long serialVersionUID = 1L;
    
    protected String baseField = "Base";
    protected String extensionPolynomial = "";
    protected int degree = 0;
    
    public void setBaseField(String baseField) { 
        this.baseField = (baseField != null) ? baseField : "Base"; 
    }
    
    public String getBaseField() { 
        return this.baseField; 
    }
    
    public void setExtensionPolynomial(String polynomial) { 
        this.extensionPolynomial = (polynomial != null) ? polynomial : ""; 
    }
    
    public String getExtensionPolynomial() { 
        return this.extensionPolynomial; 
    }
    
    public void setDegree(int degree) { 
        this.degree = degree; 
    }
    
    public int getDegree() { 
        return this.degree; 
    }
}
