package mathematics.structures;

import java.io.Serializable;

/** A zero homomorphism (maps everything to zero element). */
public final class ZeroAbelianGroupHomomorphism implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final ZeroAbelianGroupHomomorphism INSTANCE = new ZeroAbelianGroupHomomorphism();

    private ZeroAbelianGroupHomomorphism() {}

    /** Check if this is the zero homomorphism */
    public boolean isZero() {
        return true;
    }
}
