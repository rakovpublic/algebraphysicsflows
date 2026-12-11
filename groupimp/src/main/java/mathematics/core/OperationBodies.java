package mathematics.core;

import java.io.Serializable;

/**
 * Interface bodies for operations with different arities.
 */
public interface OperationBodies extends Serializable {
    public static final long serialVersionUID = 1L;
    
    /** Unary operation body */
    public interface Unary<A, B> extends Serializable {
        public static final long serialVersionUID = 1L;
        
        default Object apply(Object a) {
            throw new UnsupportedOperationException();
        }
    }
    
    /** Binary operation body */
    public interface Binary<A, B, C> extends Serializable {
        public static final long serialVersionUID = 1L;
        
        default Object apply(Object a, Object b) {
            throw new UnsupportedOperationException();
        }
    }
    
    /** Predicate operation body */
    public interface Predicate<T> extends Serializable {
        public static final long serialVersionUID = 1L;
        
        default boolean test(T t) {
            return false;
        }
    }
}
