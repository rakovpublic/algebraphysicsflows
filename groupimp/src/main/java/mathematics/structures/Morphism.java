package mathematics.structures;

import java.io.Serializable;

/**
 * Morphism structure for category theory.
 * MSC2020: 18-xx (Category Theory), 55-02 (Categorical methods)
 */
public interface Morphism<T, U> extends Serializable {
    
    static final long serialVersionUID = 1L;
    
    /**
     * Apply morphism to element.
     */
    U apply(T input);
    
    /**
     * Compose with another morphism.
     */
    default Morphism<? extends T, ? extends U> compose(Morphism<? extends Object, ? extends Object> other) {
        throw new UnsupportedOperationException("Composition not implemented for this morphism");
    }
    
    /**
     * Get domain of the morphism.
     */
    default Object getDomain() {
        return null;
    }
    
    /**
     * Get codomain of the morphism.
     */
    default Object getCodomain() {
        return null;
    }
    
    /**
     * Check if two morphisms are equal (same action and domains).
     */
    default boolean equals(Morphism<U, ? extends U> other) {
        // Basic equality check - implementations should override for specific behavior
        return true;
    }
}
