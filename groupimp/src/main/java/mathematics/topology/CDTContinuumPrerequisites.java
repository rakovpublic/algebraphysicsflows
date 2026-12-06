package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import java.util.*;

/** Explicit boundary: arbitrary geometry matrices are not evidence of a CDT continuum limit. */
public final class CDTContinuumPrerequisites {
    public enum Status { UNRESOLVED }
    private final List<RationalMatrix> geometryData;
    public CDTContinuumPrerequisites(List<RationalMatrix> geometryData) {
        if(geometryData==null) throw new IllegalArgumentException("Geometry list required");
        this.geometryData=Collections.unmodifiableList(new ArrayList<>(geometryData));
    }
    public List<String> getSequenceRequirements() {
        return Collections.unmodifiableList(Arrays.asList("Defined causal triangulation sequence", "Explicit causal refinement maps", "Action-derived transfer operators", "Controlled spectral convergence", "Scaling-limit proof"));
    }
    public Status status() { return Status.UNRESOLVED; }
    public boolean hasControlledRefinement() { throw MathFailure.undefined("UNRESOLVED: no refinement maps supplied or verified"); }
    public List<RationalMatrix> constructTransferMatrix() { throw MathFailure.undefined("UNRESOLVED: use an action-defined finite transfer operator; geometry matrices alone are insufficient"); }
    public boolean hasContinuumScalingLimit() { throw MathFailure.undefined("UNRESOLVED: finite fixed points do not establish a continuum limit"); }
    public List<RationalMatrix> getGeometryData() { return geometryData; }
}
