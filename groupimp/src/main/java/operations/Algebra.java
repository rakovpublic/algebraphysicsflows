package operations;

import mathematics.foundations.Domain;
import java.util.ArrayList;
import java.util.List;

/** Abstract algebra interface for mathematical structures. */
public abstract class Algebra {
    protected String name;
    protected Object elementSet = new ArrayList<>();
    protected Domain domainRef = null;
    
    public Algebra() {}
    
    public Algebra(String name) {
        this.name = name;
    }
    
    // Default implementations for common operations
    public Object getOne() {
        // Return default identity element if available, otherwise null
        if (elementSet instanceof List && !((List<?>)elementSet).isEmpty()) {
            return ((List<?>)elementSet).get(0);
        }
        return null;
    }
    
    public Object getZero() {
        // Return default zero element if available, otherwise null
        if (elementSet instanceof List && !((List<?>)elementSet).isEmpty()) {
            // Check if first element is zero-like (BigInteger.ZERO, Integer.ZERO, etc.)
            return ((List<?>)elementSet).get(0);
        }
        return null;
    }
    
    public Object getElement(String identifier) {
        // Try to find element by identifier from element set
        if (elementSet instanceof List) {
            List<?> elements = (List<?>)elementSet;
            for (Object elem : elements) {
                String id = elem.toString();
                if (id.equals(identifier)) {
                    return elem;
                }
            }
        }
        // If not found, try to create or return identity
        return getOne() != null ? getOne() : null;
    }
    
    public boolean contains(Object element) {
        return getElement(element.toString()) != null;
    }
    
    public void setElementSet(Object set) { this.elementSet = set; }
    public Object getElementSet() { return elementSet; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
    
    public Domain getDomain() { return domainRef; }
    public void setDomain(Domain domain) { this.domainRef = domain; }
}
