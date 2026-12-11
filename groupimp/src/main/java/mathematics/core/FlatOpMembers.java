package mathematics.core;

import java.io.Serializable;

/**
 * Interface for flat operation members providing metadata.
 */
public interface FlatOpMembers extends Serializable {
    
    String getIdentifier();
    
    default void setIdentifier(String identifier) {
        // No-op default implementation
    }
    
    Object getTarget();
    
    default void setTarget(Object target) {
        // No-op default implementation
    }
    
    Object getDefaultElement();
    
    default void setDefaultElement(Object element) {
        // No-op default implementation
    }
}
