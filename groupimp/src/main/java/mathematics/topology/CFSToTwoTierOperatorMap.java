package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.RationalDixonZ2;
import java.util.*;

/**
 * CFS route to the Two-Tier algebra (path P6).
 *
 * <p>Session 60 (T1494/T1495): {@link #pauli()} defines the operator map of the Pauli presentation of the three-point Pauli CFS into the actual Two-Tier algebra,
 * s_k -> i (x) q_k (x) 1, i -> the complex unit, and returns the induced left-multiplication operators on the 128-dimensional carrier (a representation, since the
 * images lie in the left nucleus). A physical boundary map, a fold intertwiner and a selected vacuum are still not constructed: those methods stay UNRESOLVED.</p>
 */
public final class CFSToTwoTierOperatorMap {
    private final List<RationalMatrix> data;
    private final boolean pauli;
    public CFSToTwoTierOperatorMap(List<RationalMatrix> operators) { data=Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(operators))); pauli=false; }
    private CFSToTwoTierOperatorMap(List<RationalMatrix> operators,boolean p) { data=Collections.unmodifiableList(new ArrayList<>(operators)); pauli=p; }
    /** The Pauli-presentation operator map (Session 60). */
    public static CFSToTwoTierOperatorMap pauli() { return new CFSToTwoTierOperatorMap(Session60CausalPaths.cfsBasis(),true); }
    /** Left-multiplication matrices (128 x 128) of the images of [1, s_x, s_y, s_z, i, i s_x, i s_y, i s_z]; unresolved for unstructured operator data. */
    public List<RationalMatrix> mapToTwoTier() {
        if(!pauli) throw MathFailure.undefined("UNRESOLVED: no CFS-to-Two-Tier map specified for unstructured operator data (use pauli())");
        List<RationalMatrix> out=new ArrayList<>(); for(RationalDixonZ2 x:Session60CausalPaths.twoTierImages()) out.add(x.leftMultiplicationMatrix()); return out;
    }
    public boolean capturesExtraInformation() { throw MathFailure.undefined("UNRESOLVED: requires a defined map and a comparison of its fibres with pair-spectral equivalence classes"); }
    public boolean isFoldInvariant() { throw MathFailure.undefined("UNRESOLVED: no CFS boundary intertwining relation established"); }
    public List<RationalMatrix> getCfsOperatorData() { return data; }
    public RationalMatrix getFoldMap() { throw MathFailure.undefined("UNRESOLVED: no fold supplied or derived"); }
}
