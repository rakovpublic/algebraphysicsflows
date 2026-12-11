package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Morphism of semi-free DGAs f:(A,d_A)->(B,d_B) determined by generator images; f is the unique algebra map
 * extending them.  Accepted only if every image is zero or homogeneous with the generator's degree, weight and
 * intrinsic parity, and f d_A = d_B f on generators (sufficient: both sides are f-derivations).
 * Cohomology maps and quasi-isomorphism checks are exact on finitely many (degree,weight) pieces and report that range.
 */
public final class SemiFreeDGAMorphism implements Serializable {
    private static final long serialVersionUID=1L;
    private final SemiFreeDGA.Presentation source,target;
    private final List<SuperPolynomial> images;
    public SemiFreeDGAMorphism(SemiFreeDGA.Presentation source,SemiFreeDGA.Presentation target,List<SuperPolynomial> images) {
        this.source=Objects.requireNonNull(source); this.target=Objects.requireNonNull(target);
        if(images.size()!=source.signature().size()) throw MathFailure.invalid("One image per source generator is required");
        SuperPolynomial.Signature s=source.signature();
        for(int i=0;i<images.size();i++) { SuperPolynomial x=images.get(i); if(!x.signature().equals(target.signature())) throw MathFailure.invalid("Images must lie in the target");
            if(x.isZero()) continue; if(!x.isHomogeneous()||x.degree()!=s.degree(i)||x.weight()!=s.weight(i)) throw MathFailure.invalid("Image of generator "+i+" must preserve degree and weight");
            for(List<Integer> m:x.terms().keySet()) if(x.monomialParity(m)!=s.total(i)) throw MathFailure.invalid("Image of generator "+i+" must preserve intrinsic parity"); }
        if(source.weightShift()!=target.weightShift()&&!zeroImages(images)&&!source.zeroDifferential()&&!target.zeroDifferential()) throw MathFailure.invalid("Source and target differentials shift weight differently");
        this.images=Collections.unmodifiableList(new ArrayList<>(images));
        for(int i=0;i<images.size();i++) { SuperPolynomial lhs=apply(source.differential().get(i)),rhs=images.get(i).applyDerivation(target.differential(),1);
            if(!lhs.equals(rhs)) throw MathFailure.invalid("f d != d f on generator "+i+"; not a chain map"); }
    }
    private static boolean zeroImages(List<SuperPolynomial> im) { for(SuperPolynomial x:im) if(!x.isZero()) return false; return true; }
    public SemiFreeDGA.Presentation source() { return source; }
    public SemiFreeDGA.Presentation target() { return target; }
    public List<SuperPolynomial> images() { return images; }
    public SuperPolynomial apply(SuperPolynomial x) { if(!x.signature().equals(source.signature())) throw MathFailure.undefined("Element is not in the source"); return x.substitute(target.signature(),images); }
    public SemiFreeDGA apply(SemiFreeDGA x) { if(!x.presentation().equals(source)) throw MathFailure.undefined("Element is not in the source DGA"); return new SemiFreeDGA(target,apply(x.value())); }
    public SemiFreeDGAMorphism compose(SemiFreeDGAMorphism after) {
        if(!after.source.equals(target)) throw MathFailure.undefined("Morphisms are not composable");
        List<SuperPolynomial> im=new ArrayList<>(); for(SuperPolynomial x:images) im.add(after.apply(x)); return new SemiFreeDGAMorphism(source,after.target,im);
    }
    public static SemiFreeDGAMorphism identity(SemiFreeDGA.Presentation p) { List<SuperPolynomial> im=new ArrayList<>(); for(int i=0;i<p.signature().size();i++) im.add(SuperPolynomial.generator(p.signature(),i)); return new SemiFreeDGAMorphism(p,p,im); }
    /** Rank of the induced map H^{n,w}(A)->H^{n,w}(B). */
    public int inducedRank(int degree,int weight) {
        SemiFreeDGA a=new SemiFreeDGA(source,SuperPolynomial.one(source.signature())),b=new SemiFreeDGA(target,SuperPolynomial.one(target.signature()));
        List<List<Integer>> tb=b.piece(degree,weight); int n=tb.size(); List<RationalVector> span=new ArrayList<>();
        // coboundaries in B
        for(SemiFreeDGA x:pieceElements(b,degree-1,weight-target.weightShift())) span.add(x.d(x.value()).coordinates(tb));
        int base=ExactLinear.rank(span,n);
        for(SemiFreeDGA h:a.cohomologyBasis(degree,weight)) span.add(apply(h.value()).coordinates(tb));
        return ExactLinear.rank(span,n)-base;
    }
    private static List<SemiFreeDGA> pieceElements(SemiFreeDGA b,int degree,int weight) { List<SemiFreeDGA> out=new ArrayList<>(); for(List<Integer> m:b.piece(degree,weight)) out.add(b.with(SuperPolynomial.monomial(b.presentation().signature(),m,Rational.ONE))); return out; }
    /** True iff H(f) is bijective on every piece with |degree|<=maxDegree and 0<=weight<=maxWeight (a bounded certificate, not a global claim unless the pieces exhaust both cohomologies). */
    public boolean quasiIsomorphismOnPieces(int maxDegree,int maxWeight) {
        if(maxDegree<0||maxWeight<0||maxDegree>16||maxWeight>32) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Quasi-isomorphism range must satisfy 0<=degree<=16, 0<=weight<=32");
        SemiFreeDGA a=new SemiFreeDGA(source,SuperPolynomial.one(source.signature())),b=new SemiFreeDGA(target,SuperPolynomial.one(target.signature()));
        for(int n=-maxDegree;n<=maxDegree;n++) for(int w=0;w<=maxWeight;w++) { int ha=a.cohomologyDimension(n,w),hb=b.cohomologyDimension(n,w); if(ha!=hb||inducedRank(n,w)!=ha) return false; }
        return true;
    }
    /** CE map CE(h)->CE(g) induced by a Lie superalgebra morphism phi:g->h (matrix dim h x dim g): c_h^k -> sum_i phi[k][i] c_g^i. */
    public static SemiFreeDGAMorphism chevalleyEilenberg(LieSuperElement.Structure g,LieSuperElement.Structure h,RationalMatrix phi) {
        if(!isLieMorphism(g,h,phi)) throw MathFailure.invalid("Matrix is not a parity-preserving Lie superalgebra morphism");
        SemiFreeDGA cg=g.chevalleyEilenberg(),ch=h.chevalleyEilenberg(); List<SuperPolynomial> im=new ArrayList<>();
        for(int k=0;k<h.dimension();k++) { SuperPolynomial t=SuperPolynomial.zero(cg.presentation().signature()); for(int i=0;i<g.dimension();i++) t=t.add(SuperPolynomial.generator(cg.presentation().signature(),i).scale(phi.get(k,i))); im.add(t); }
        return new SemiFreeDGAMorphism(ch.presentation(),cg.presentation(),im);
    }
    public static boolean isLieMorphism(LieSuperElement.Structure g,LieSuperElement.Structure h,RationalMatrix phi) {
        if(phi.rows()!=h.dimension()||phi.columns()!=g.dimension()) throw MathFailure.invalid("Morphism matrix must be dim(h) x dim(g)");
        for(int r=0;r<h.dimension();r++) for(int c=0;c<g.dimension();c++) if(phi.get(r,c).signum()!=0&&h.parity(r)!=g.parity(c)) return false;
        for(int i=0;i<g.dimension();i++) for(int j=0;j<g.dimension();j++) if(!phi.multiply(g.bracket(ExactLinear.unit(g.dimension(),i),ExactLinear.unit(g.dimension(),j))).equals(h.bracket(phi.column(i),phi.column(j)))) return false;
        return true;
    }
    @Override public boolean equals(Object o) { return o instanceof SemiFreeDGAMorphism&&source.equals(((SemiFreeDGAMorphism)o).source)&&target.equals(((SemiFreeDGAMorphism)o).target)&&images.equals(((SemiFreeDGAMorphism)o).images); }
    @Override public int hashCode() { return Objects.hash(source,target,images); }
    @Override public String toString() { return "DGAMap("+source.signature().size()+"->"+target.signature().size()+" gens)"; }
}
