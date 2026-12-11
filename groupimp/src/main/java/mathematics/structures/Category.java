package mathematics.structures;

import java.io.Serializable;
import java.util.*;

/** Category for functor category theory. */
public class Category implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Set<Object> objectSet = new HashSet<>();
    
    public Category() {}
    
    @Override
    public String toString() { return "Category{objectSet=" + objectSet.size() + "}"; }
}
