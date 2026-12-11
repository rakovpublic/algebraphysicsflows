package mathematics.structures;

import java.io.Serializable;

public class Solution implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String description;
    
    public Solution() {
        this.description = "";
    }
    
    public Solution(String description) {
        this.description = description;
    }
}
