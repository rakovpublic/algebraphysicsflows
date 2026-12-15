package mathematics.topology;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Map from Causal Fermion System (CFS) operator data into the DA/O carrier (path P3).
 *
 * <p>Session 60 (T1488/T1489): {@link #pauli()} builds an actual, verified Q-algebra homomorphism from the realified operator algebra of the three-point
 * Pauli CFS (presented by s_x, s_y, s_z, i; Q-dimension 8, centre Q(i)) into the colour/J commutant of the Dixon DA/O model, with i -> J_D. The images are
 * matrix units derived inside each central component of Comm(colour_D, J_D) (no basis supplied). The map is injective, covariant under the cyclic relabelling of
 * the CFS points, and unique only up to conjugation by the commutant and the sign of i: it is NOT selected by the CFS action or weights.</p>
 *
 * <p>The legacy constructor (arbitrary operator data, no presentation) defines no map: {@link #constructMap()} is then empty and the checks return false.</p>
 */
public final class CFSToDAO_Coupling {

    private final List<RationalMatrix> operatorData;
    private final List<RationalMatrix> daoOccupationBasis;
    private final Session60CausalPaths.DixonPauli dixon;

    public CFSToDAO_Coupling(List<RationalMatrix> operatorData) {
        this.operatorData = operatorData;
        this.daoOccupationBasis = new ArrayList<>();
        this.dixon = null;
    }
    private CFSToDAO_Coupling(List<RationalMatrix> source, Session60CausalPaths.DixonPauli d) {
        this.operatorData = Collections.unmodifiableList(new ArrayList<>(source));
        this.dixon = d;
        this.daoOccupationBasis = d.img == null ? new ArrayList<>() : Collections.unmodifiableList(new ArrayList<>(d.img));
    }

    /** The Pauli-presentation map of the three-point Pauli CFS into the Dixon colour/J commutant (Session 60). */
    public static CFSToDAO_Coupling pauli() { return new CFSToDAO_Coupling(Session60CausalPaths.cfsBasis(), Session60CausalPaths.dixonPauli()); }

    /** Images of the source basis [1, s_x, s_y, s_z, i, i s_x, i s_y, i s_z] (16 x 16 rational), or empty when no map is defined. */
    public List<RationalMatrix> constructMap() { return daoOccupationBasis; }

    /** Covariance under the cyclic relabelling of the three CFS points (false when no map is defined). */
    public boolean isOperatorInvariant() { return !daoOccupationBasis.isEmpty() && Session60CausalPaths.covariant(operatorData, daoOccupationBasis); }

    /** The images commute with the Dixon colour generators and J_D and satisfy the Pauli relations (false when no map is defined). */
    public boolean isOctonionCompatible() {
        if (daoOccupationBasis.isEmpty()) return false;
        boolean ok = Session60CausalPaths.pauliRelations(daoOccupationBasis);
        for (RationalMatrix y : daoOccupationBasis) { for (RationalMatrix g : dixon.colD) ok &= Session60CausalPaths.commutes(y, g); ok &= Session60CausalPaths.commutes(y, dixon.JD); }
        return ok;
    }

    /** Kernel of the map on the 8-dimensional source: empty list when injective (rank 8); otherwise a placeholder entry per missing rank. */
    public List<RationalMatrix> computeKernelAndImage() {
        List<RationalMatrix> k = new ArrayList<>(); if (daoOccupationBasis.isEmpty()) return k;
        int rank = Session60CausalPaths.span(daoOccupationBasis); for (int i = rank; i < operatorData.size(); i++) k.add(RationalMatrix.identity(1)); return k;
    }

    Session60CausalPaths.DixonPauli dixon() { return dixon; }
    public List<RationalMatrix> getOperatorData() { return operatorData; }
    public List<RationalMatrix> getDaoOccupationBasis() { return daoOccupationBasis; }
}
