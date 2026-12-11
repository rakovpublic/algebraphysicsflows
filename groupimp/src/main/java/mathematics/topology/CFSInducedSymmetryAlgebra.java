package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import java.util.*;

/** Unresolved physical bridge. Raw operator matrices alone specify neither a measure,
 * admissible transformation group nor a bulk-to-boundary map. No empty-list success.
 */
public final class CFSInducedSymmetryAlgebra {
    private final List<RationalMatrix> data;
    public CFSInducedSymmetryAlgebra(List<RationalMatrix> operators) { data=Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(operators))); }
    public List<RationalMatrix> getActionPreservingTransformations() { throw MathFailure.undefined("UNRESOLVED: specify the causal measure, admissible group and action-preservation equations"); }
    public List<RationalMatrix> getDescendingTransformations() { throw MathFailure.undefined("UNRESOLVED: no CFS-to-boundary map and source action were derived"); }
    public List<RationalMatrix> computeInducedLieAlgebra() { throw MathFailure.undefined("UNRESOLVED: no induced boundary generators were derived"); }
    public List<RationalMatrix> getCfsOperatorData() { return data; }
    public RationalMatrix getFoldMap() { throw MathFailure.undefined("UNRESOLVED: no fold map supplied or derived"); }
}
