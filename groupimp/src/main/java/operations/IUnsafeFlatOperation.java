package operations;

import java.io.Serializable;
import mathematics.core.MathTool;

/**
 * Unsafe flat operation interface for direct computation without type safety.
 */
public interface IUnsafeFlatOperation extends Serializable {
    public static final long serialVersionUID = 1L;
    
    /**
     * Compute result without generic type parameter.
     * Removed <T> generic to avoid compilation errors.
     */
    Object computeWith(Object operand);
}
