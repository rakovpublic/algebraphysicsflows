package mathematics.monoidal;

import java.io.Serializable;

/**
 * Natural Isomorphisms for Monoidal Categories (18Dxx)
 */
public class NaturalIsomorphism implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String name;
    
    public NaturalIsomorphism(String name) {
        this.name = name;
    }

    /** Create associator natural isomorphism alpha_{A,B,C} */
    public static NaturalIsomorphism createAssociator(String A, String B, String C) {
        return new NaturalIsomorphism("alpha_{" + A + "," + B + "}, " + C + ")");
    }

    /** Create left unitor natural isomorphism lambda_A */
    public static NaturalIsomorphism createLeftUnitor(String A) {
        return new NaturalIsomorphism("lambda_" + A);
    }

    /** Create right unitor natural isomorphism rho_A */
    public static NaturalIsomorphism createRightUnitor(String A) {
        return new NaturalIsomorphism("rho_" + A);
    }

    @Override
    public String toString() {
        return name;
    }
}
