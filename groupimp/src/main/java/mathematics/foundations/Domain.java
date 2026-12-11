package mathematics.foundations;

import java.io.Serializable;
import mathematics.core.SerializableCore;

/**
 * Domain class representing a mathematical domain.
 */
public class Domain implements Serializable, SerializableCore {
    protected static final long serialVersionUID = 1L;
    
    protected String name = "domain";
    protected Object element;
    
    public void setName(String name) { 
        this.name = (name != null) ? name : "domain"; 
    }
    
    public String getName() { 
        return this.name; 
    }
    
    public Object getElement() { 
        return this.element; 
    }
    
    public void setElement(Object element) { 
        this.element = element; 
    }
}
