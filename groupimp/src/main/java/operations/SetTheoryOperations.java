package operations;

import java.util.HashSet;
import java.util.Set;

/**
 * Set theory operations for mathematical computation.
 */
public class SetTheoryOperations {
    
    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        HashSet<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }
    
    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        HashSet<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }
    
    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        HashSet<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }
    
    public static <T> boolean isSubsetOf(Set<T> subset, Set<T> superset) {
        return superset.containsAll(subset);
    }
}
