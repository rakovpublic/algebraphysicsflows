package mathematics;

import java.io.Serializable;

/**
 * Abstract algebra implementation.
 */
public abstract class AbstractAlgebra implements Algebra, Serializable {
    protected AbstractAlgebra() {
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}
