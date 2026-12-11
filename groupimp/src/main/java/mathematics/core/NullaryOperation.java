package mathematics.core;

import java.io.Serializable;

/**
 * Nullary operation (constant) interface.
 * Represents zero-argument mathematical operations/constants.
 */
@FunctionalInterface
public interface NullaryOperation<T> extends Serializable {
    /** Get constant value */
    T get();
}
