package filesystems;

import java.io.Serializable;

/**
 * Marker type for filesystem transfer.
 */
public class T implements Serializable {
    public static final long serialVersionUID = 1L;
    
    public String getTransfer() { return null; }
    public void setTransfer(String transfer) {}
}
