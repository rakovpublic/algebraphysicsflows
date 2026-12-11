package filesystems;

import java.io.Serializable;

/**
 * Marker type for filesystem key extending Serializable.
 */
public class K extends Object implements Serializable {
    public static final long serialVersionUID = 1L;
    
    public String getKey() { return null; }
    public void setKey(String key) {}
}
