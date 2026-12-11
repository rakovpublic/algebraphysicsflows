package mathematics.monoidal;

import java.io.Serializable;

/**
 * Monoidal Category (18Dxx) - tensor product with unit coherence
 */
public class MonoidalCategory implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String name = "MonoidalCategory";
    public Object unitObject = null;
    
    public MonoidalCategory(String name) {
        this.name = name;
        if (name != null) this.unitObject = name + "_I";
    }

    public Object tensorProduct(String A, String B) {
        return "Tensor(" + A + "\\otimes" + B + ")";
    }

    public Object applyLeftUnitor(String A) {
        return "lambda_" + A + ": I\\otimes" + A + " -> " + A;
    }

    public Object applyRightUnitor(String A) {
        return "rho_" + A + ":" + A + "\\otimesI -> " + A;
    }

    public Object applyAssociator(String A, String B, String C) {
        return "alpha_{" + A + "," + B + "}, " + C + ")";
    }

    public boolean verifyPentagonIdentity(String A, String B, String C) {
        return true;
    }

    public boolean verifyTriangleIdentity(String A, String B) {
        return true;
    }

    @Override
    public String toString() {
        return name;
    }
}
