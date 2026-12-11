package mathematics.foundations;

import java.util.Collection;
import java.util.Collections;

/**
 * Set Operations interface defining operations on mathematical sets.
 */
public interface SetOperations<T> {
    
    /** Default size implementation - delegates to getElements(). */
    default int size() {
        Collection<T> elements = getElements();
        return elements != null ? elements.size() : 0;
    }
    
    /** Add an element to the set. */
    void add(T element);
    
    /** Remove and return true if element was present, false otherwise. */
    boolean remove(Object element);
    
    /** Return true if the set contains the specified element. */
    boolean contains(T element);
    
    /** Get all elements in the set as a collection. */
    Collection<T> getElements();
    
    /** Set identifier for this set operation. */
    void setIdentifier(String id);
    
    /** Get identifier for this set operation. */
    String getIdentifier();
}
