package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import java.util.*;

/** Boundary of the CFS route: a physical boundary map has not been constructed. */
public final class CFSToTwoTierOperatorMap {
    private final List<RationalMatrix> data;
    public CFSToTwoTierOperatorMap(List<RationalMatrix> operators) { data=Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(operators))); }
    public List<RationalMatrix> mapToTwoTier() { throw MathFailure.undefined("UNRESOLVED: no CFS-to-Two-Tier map specified"); }
    public boolean capturesExtraInformation() { throw MathFailure.undefined("UNRESOLVED: requires a defined map and a comparison of its fibres with pair-spectral equivalence classes"); }
    public boolean isFoldInvariant() { throw MathFailure.undefined("UNRESOLVED: no CFS boundary intertwining relation established"); }
    public List<RationalMatrix> getCfsOperatorData() { return data; }
    public RationalMatrix getFoldMap() { throw MathFailure.undefined("UNRESOLVED: no fold supplied or derived"); }
}
