package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalOperatorDescent;
import java.util.*;

/** Checks an EXPLICITLY supplied finite fold and operators, not an invented zero fold.
 * The caller must separately establish that F and X come from a CDT construction.
 */
public final class CDTBoundaryFoldCompatibility {
    private final List<RationalMatrix> cdtGeometryData;
    private final RationalMatrix foldMap;
    public CDTBoundaryFoldCompatibility(List<RationalMatrix> data) { this(data,null); }
    public CDTBoundaryFoldCompatibility(List<RationalMatrix> operators,RationalMatrix fold) {
        if(operators==null) throw new IllegalArgumentException("Operator list required");
        cdtGeometryData=Collections.unmodifiableList(new ArrayList<>(operators)); foldMap=fold;
    }
    private RationalMatrix requireFold() {
        if(foldMap==null) throw MathFailure.undefined("UNRESOLVED: no finite fold matrix was supplied or derived"); return foldMap;
    }
    public boolean checkDescent() {
        RationalMatrix f=requireFold();
        for(RationalMatrix x:cdtGeometryData) if(!RationalOperatorDescent.descends(f,x)) return false;
        return true;
    }
    public List<RationalMatrix> computeInducedOperators() {
        RationalMatrix f=requireFold(); List<RationalMatrix> result=new ArrayList<>();
        for(RationalMatrix x:cdtGeometryData) result.add(RationalOperatorDescent.induced(f,x));
        return Collections.unmodifiableList(result);
    }
    public boolean verifyIntertwining(RationalMatrix x) {
        RationalMatrix f=requireFold(); if(!RationalOperatorDescent.descends(f,x)) return false;
        return RationalOperatorDescent.induced(f,x).multiply(f).equals(f.multiply(x));
    }
    public List<String> identifyLostSignatures() {
        RationalMatrix f=requireFold();
        return Collections.singletonList("Linear kernel dimension="+(f.columns()-f.rank())+"; lost physical observables not classified");
    }
    public List<RationalMatrix> getCdtGeometryData() { return cdtGeometryData; }
    public RationalMatrix getFoldMap() { return requireFold(); }
}
