package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;

/** Optional supplied finite linear encoding. It is not a derived causal-set representation. */
public final class CSTTwoTierConstruction {
    private final List<RationalMatrix> invariants;
    private final RationalMatrix map;
    public CSTTwoTierConstruction(List<RationalMatrix> invariants) { this(invariants,null); }
    public CSTTwoTierConstruction(List<RationalMatrix> invariants,RationalMatrix map) {
        this.invariants=Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(invariants))); this.map=map;
    }
    private RationalMatrix requireMap() { if(map==null) throw MathFailure.undefined("UNRESOLVED: no CST encoding map supplied or derived"); return map; }
    public boolean isInjective() { RationalMatrix f=requireMap(); return f.rank()==f.columns(); }
    public boolean isNonFaithful() { throw MathFailure.undefined("UNRESOLVED: representation faithfulness requires a specified source symmetry action, not only linear injectivity"); }
    public boolean isAdditive() {
        RationalMatrix f=requireMap();
        for(int i=0;i<f.columns();i++) for(int j=0;j<f.columns();j++) {
            Rational[] x=new Rational[f.columns()],y=new Rational[f.columns()]; Arrays.fill(x,Rational.ZERO); Arrays.fill(y,Rational.ZERO); x[i]=Rational.ONE; y[j]=Rational.ONE;
            RationalVector a=new RationalVector(x),b=new RationalVector(y);
            if(!f.multiply(a.add(b)).equals(f.multiply(a).add(f.multiply(b)))) return false;
        }
        return true;
    }
    public boolean isIsomorphismInvariant() { throw MathFailure.undefined("UNRESOLVED: no relabelling action on the invariant coordinates supplied"); }
    public boolean isFoldCompatible() { throw MathFailure.undefined("UNRESOLVED: requires explicit parity actions and an intertwiner"); }
    public List<RationalMatrix> computeInducedRepresentation() { throw MathFailure.undefined("UNRESOLVED: no source automorphism action supplied"); }
    public List<RationalMatrix> getCausalInvariants() { return invariants; }
    public RationalMatrix getFoldMap() { return requireMap(); }
}
