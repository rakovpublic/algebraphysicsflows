package mathematics.core;

import java.io.Serializable;

/**
 * Interface for abstract operation members with metadata support.
 */
public interface AbstractOpMembers extends Serializable {
    
    /**
     * Get the identifier/name of this member.
     */
    String getName();
    
    /**
     * Set the identifier/name of this member.
     */
    void setName(String name);
    
    /**
     * Get the current operation count.
     */
    int getOperationCount();
    
    /**
     * Check if this is a constant operation.
     */
    boolean isConstant();
}
