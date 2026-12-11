package filesystems;

import java.io.Serializable;

/**
 * Marker type for filesystem attribute.
 */
public class A implements Serializable {
    public static final long serialVersionUID = 1L;
    
    public String getAttribute() { return null; }
    public void setAttribute(String attribute) {}
}
