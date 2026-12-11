package mathematics.linear;

import java.util.List;

/**
 * Decomposition result class.
 */
public class Decomposition {
    private final IntegerMatrix p;  // Permutation matrix
    private final IntegerMatrix d;  // Diagonal matrix
    private final IntegerMatrix u;  // Unipotent matrix
    
    public Decomposition(IntegerMatrix p, IntegerMatrix d, IntegerMatrix u) {
        this.p = p != null ? p : new IntegerMatrix(0, 0);
        this.d = d != null ? d : new IntegerMatrix(0, 0);
        this.u = u != null ? u : new IntegerMatrix(0, 0);
    }
    
    public IntegerMatrix getP() {
        return p;
    }
    
    public IntegerMatrix getD() {
        return d;
    }
    
    public IntegerMatrix getU() {
        return u;
    }
}
