package mathematics.structures;

import java.io.Serializable;
import java.util.*;

/** Functor between categories for category theory. */
public class Functor implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Category sourceCategory;
    private Category targetCategory;
    
    public Functor() {}
    
    public void setSourceCategory(Category c) { this.sourceCategory = c; }
    public void setTargetCategory(Category c) { this.targetCategory = c; }
    
    @Override
    public String toString() { 
        return "Functor{source=" + (sourceCategory != null ? sourceCategory.getClass().getSimpleName() : "null") 
               + ", target=" + (targetCategory != null ? targetCategory.getClass().getSimpleName() : "null") + "}"; 
    }
}
