package operations.simple;

import algebra.Algebra;
import mathematics.core.SerializableCore;

/**
 * Simple transfer operation interface (renamed from ITransferOperation to avoid ambiguity).
 */
public interface SimpleITransferOperation {
    Algebra getSourceAlgebra();
    Algebra getTargetAlgebra();
    void execute();
}