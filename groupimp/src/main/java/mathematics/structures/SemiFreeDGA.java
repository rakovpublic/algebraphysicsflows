package mathematics.structures;

import mathematics.calculus.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Semi-free graded-commutative DGA (Q[generators], d) over Q: the underlying algebra is the free graded-commutative
 * SuperPolynomial algebra; d is the unique odd derivation of degree +1 extending supplied generator images.
 * The presentation is accepted only when every image is homogeneous of degree deg+1 and weight w+shift (common shift),
 * and d^2 vanishes on every generator (d^2=(1/2)[d,d] is a derivation, so this proves d^2=0 everywhere).
 * Cohomology is computed exactly in finite (degree,weight) pieces; it is a bigraded piece, never a silent truncation
 * of an infinite total degree.  Piece basis bound 600.
 */
public final class SemiFreeDGA implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int PIECE_LIMIT=600;
    public static final class Presentation implements Serializable {
        private static final long serialVersionUID=1L;
        private final SuperPolynomial.Signature signature;
        private final List<SuperPolynomial> differential;
        private final int weightShift;
        public Presentation(SuperPolynomial.Signature signature,List<SuperPolynomial> differential) {
            this.signature=Objects.requireNonNull(signature);
            if(differential.size()!=signature.size()) throw MathFailure.invalid("One differential image per generator is required");
            Integer shift=null;
            for(int i=0;i<differential.size();i++) {
                SuperPolynomial d=differential.get(i);
                if(!d.signature().equals(signature)) throw MathFailure.invalid("Differential images must use the presentation signature");
                if(d.isZero()) continue;
                if(!d.isHomogeneous()) throw MathFailure.invalid("d(x"+i+") is not homogeneous in degree and weight");
                if(d.degree()!=signature.degree(i)+1) throw MathFailure.invalid("d(x"+i+") must have degree "+(signature.degree(i)+1));
                if(d.totalParity()!=(signature.total(i)^1)) throw MathFailure.invalid("d must be odd: d(x"+i+") has the wrong parity");
                int s=d.weight()-signature.weight(i); if(shift!=null&&shift!=s) throw MathFailure.invalid("d must shift weight uniformly"); shift=s;
            }
            weightShift=shift==null?0:shift;
            this.differential=Collections.unmodifiableList(new ArrayList<>(differential));
            for(int i=0;i<signature.size();i++) if(!differential.get(i).applyDerivation(this.differential,1).isZero())
                throw MathFailure.invalid("d^2 is nonzero on generator "+i+"; not a differential");
        }
        public SuperPolynomial.Signature signature() { return signature; }
        public List<SuperPolynomial> differential() { return differential; }
        public int weightShift() { return weightShift; }
        public boolean zeroDifferential() { for(SuperPolynomial x:differential) if(!x.isZero()) return false; return true; }
        @Override public boolean equals(Object o) { return o instanceof Presentation&&signature.equals(((Presentation)o).signature)&&differential.equals(((Presentation)o).differential); }
        @Override public int hashCode() { return Objects.hash(signature,differential); }
        @Override public String toString() { return "SemiFreeDGA("+signature+",d="+differential+")"; }
    }
    private final Presentation presentation;
    private final SuperPolynomial value;
    public SemiFreeDGA(Presentation presentation,SuperPolynomial value) {
        this.presentation=Objects.requireNonNull(presentation); this.value=Objects.requireNonNull(value);
        if(!value.signature().equals(presentation.signature())) throw MathFailure.invalid("Value uses a different signature");
    }
    public Presentation presentation() { return presentation; }
    public SuperPolynomial value() { return value; }
    public SemiFreeDGA with(SuperPolynomial v) { return new SemiFreeDGA(presentation,v); }
    private void same(SemiFreeDGA b) { if(!presentation.equals(b.presentation)) throw MathFailure.undefined("Different DGA presentations"); }
    public SemiFreeDGA add(SemiFreeDGA b) { same(b); return with(value.add(b.value)); }
    public SemiFreeDGA multiply(SemiFreeDGA b) { same(b); return with(value.multiply(b.value)); }
    public SemiFreeDGA scale(Rational r) { return with(value.scale(r)); }
    public SemiFreeDGA differential() { return with(d(value)); }
    public SuperPolynomial d(SuperPolynomial v) { return v.applyDerivation(presentation.differential,1); }
    public SemiFreeDGA generator(int i) { return with(SuperPolynomial.generator(presentation.signature,i)); }
    public SemiFreeDGA unit() { return with(SuperPolynomial.one(presentation.signature)); }
    /** Leibniz defect d(ab)-(da)b-(-1)^|a| a(db): zero for every pair, returned for independent checks. */
    public SemiFreeDGA leibnizDefect(SemiFreeDGA b) {
        same(b); int p=value.totalParity(); SuperPolynomial r=d(value.multiply(b.value)).subtract(d(value).multiply(b.value));
        SuperPolynomial t=value.multiply(d(b.value)); return with(p==1?r.add(t):r.subtract(t));
    }
    public List<List<Integer>> piece(int degree,int weight) { return SuperPolynomial.pieceBasis(presentation.signature,degree,weight,PIECE_LIMIT); }
    /** Matrix of d from piece (n,w) to (n+1,w+shift), columns indexed by the source basis. */
    public Rational[][] differentialMatrix(int degree,int weight) {
        List<List<Integer>> src=piece(degree,weight),dst=piece(degree+1,weight+presentation.weightShift);
        Rational[][] a=new Rational[dst.size()][src.size()];
        for(int j=0;j<src.size();j++) { RationalVector c=d(SuperPolynomial.monomial(presentation.signature,src.get(j),Rational.ONE)).coordinates(dst); for(int i=0;i<dst.size();i++) a[i][j]=c.get(i); }
        return a;
    }
    private List<RationalVector> image(int degree,int weight) {
        int s=presentation.weightShift; List<List<Integer>> prev=piece(degree-1,weight-s); int n=piece(degree,weight).size();
        Rational[][] a=differentialMatrix(degree-1,weight-s); List<RationalVector> cols=new ArrayList<>();
        for(int j=0;j<prev.size();j++) { Rational[] c=new Rational[n]; for(int i=0;i<n;i++) c[i]=a[i][j]; cols.add(new RationalVector(c)); }
        return ExactLinear.basis(cols,n);
    }
    private List<RationalVector> kernel(int degree,int weight) { return ExactLinear.nullspace(differentialMatrix(degree,weight),piece(degree,weight).size()); }
    public int cohomologyDimension(int degree,int weight) { return kernel(degree,weight).size()-image(degree,weight).size(); }
    /** Cocycle representatives completing a basis of the coboundaries inside the cocycles. */
    public List<SemiFreeDGA> cohomologyBasis(int degree,int weight) {
        List<List<Integer>> basis=piece(degree,weight); int n=basis.size(); List<RationalVector> span=new ArrayList<>(image(degree,weight)); List<SemiFreeDGA> out=new ArrayList<>();
        for(RationalVector z:kernel(degree,weight)) if(!ExactLinear.inSpan(span,z,n)) { span.add(z); out.add(with(SuperPolynomial.fromCoordinates(presentation.signature,basis,z))); }
        return out;
    }
    public boolean isCocycle() { return d(value).isZero(); }
    /** Exact primitive b with db=value for a homogeneous value, or failure when value is not a coboundary. */
    public SemiFreeDGA primitive() {
        if(value.isZero()) return with(value);
        int n=value.degree(),w=value.weight(),s=presentation.weightShift; List<List<Integer>> prev=piece(n-1,w-s),here=piece(n,w);
        Rational[][] a=differentialMatrix(n-1,w-s); RationalVector target=value.coordinates(here);
        if(prev.isEmpty()) throw MathFailure.undefined("Not a coboundary: the preceding piece is zero");
        List<RationalVector> cols=new ArrayList<>(); for(int j=0;j<prev.size();j++) { Rational[] c=new Rational[here.size()]; for(int i=0;i<here.size();i++) c[i]=a[i][j]; cols.add(new RationalVector(c)); }
        List<RationalVector> indep=new ArrayList<>(); List<Integer> which=new ArrayList<>(); int r=0;
        for(int j=0;j<cols.size();j++) { List<RationalVector> t=new ArrayList<>(indep); t.add(cols.get(j)); int q=ExactLinear.rank(t,here.size()); if(q>r) { indep.add(cols.get(j)); which.add(j); r=q; } }
        RationalVector c=ExactLinear.coordinates(indep,target,here.size()); if(c==null) throw MathFailure.undefined("Not a coboundary in this (degree,weight) piece");
        Rational[] x=ExactLinear.zeros(prev.size()); for(int k=0;k<which.size();k++) x[which.get(k)]=c.get(k);
        return with(SuperPolynomial.fromCoordinates(presentation.signature,prev,new RationalVector(x)));
    }
    public boolean isCoboundary() { try { primitive(); return true; } catch(MathFailure f) { if(f.kind()==MathFailure.Kind.IMPLEMENTATION_FAILURE) throw f; return false; } }
    /** Embedding of a signature into the concatenation, at the given offset. */
    static List<SuperPolynomial> embedding(SuperPolynomial.Signature from,SuperPolynomial.Signature into,int offset) {
        List<SuperPolynomial> im=new ArrayList<>(); for(int i=0;i<from.size();i++) im.add(SuperPolynomial.generator(into,offset+i)); return im;
    }
    /** Tensor product DGA with Koszul signs supplied by the shared graded-commutative multiplication; value a tensor b. */
    public SemiFreeDGA tensor(SemiFreeDGA b) {
        if(presentation.weightShift!=b.presentation.weightShift&&!allZero(presentation)&&!allZero(b.presentation)) throw MathFailure.undefined("Tensor factors must share the weight shift of d");
        SuperPolynomial.Signature s=presentation.signature.concat(b.presentation.signature);
        List<SuperPolynomial> e1=embedding(presentation.signature,s,0),e2=embedding(b.presentation.signature,s,presentation.signature.size());
        List<SuperPolynomial> d=new ArrayList<>(); for(SuperPolynomial x:presentation.differential) d.add(x.substitute(s,e1)); for(SuperPolynomial x:b.presentation.differential) d.add(x.substitute(s,e2));
        return new SemiFreeDGA(new Presentation(s,d),value.substitute(s,e1).multiply(b.value.substitute(s,e2)));
    }
    private static boolean allZero(Presentation p) { for(SuperPolynomial x:p.differential) if(!x.isZero()) return false; return true; }
    /** Koszul-Tate resolution stage for polynomial constraints G_a(x) with constant reducibility Z (rows alpha): d P_a=G_a, d P_alpha=sum_a Z[alpha][a] P_a. */
    public static SemiFreeDGA koszulTate(PolynomialMap constraints,RationalMatrix reducibility) {
        List<MultivariatePolynomial> g=constraints.components(); int n=g.get(0).variableCount(),m=g.size(),r=reducibility==null?0:reducibility.rows();
        if(reducibility!=null&&reducibility.columns()!=m) throw MathFailure.invalid("Reducibility matrix needs one column per constraint");
        int[] deg=new int[n+m+r],par=new int[n+m+r],w=new int[n+m+r],c=new int[n+m+r]; Arrays.fill(c,-1);
        for(int i=0;i<n;i++) { deg[i]=0; w[i]=1; }
        for(int a=0;a<m;a++) { if(g.get(a).isZero()) throw MathFailure.invalid("Constraints must be nonzero"); int wd=homogeneousDegree(g.get(a)); if(wd<1) throw MathFailure.invalid("Constraints must be homogeneous of positive degree"); deg[n+a]=-1; w[n+a]=wd; }
        for(int al=0;al<r;al++) { Integer wd=null; for(int a=0;a<m;a++) if(reducibility.get(al,a).signum()!=0) { if(wd!=null&&wd!=w[n+a]) throw MathFailure.invalid("Each reducibility row must combine constraints of one weight"); wd=w[n+a]; }
            if(wd==null) throw MathFailure.invalid("Zero reducibility row"); deg[n+m+al]=-2; w[n+m+al]=wd; }
        SuperPolynomial.Signature s=new SuperPolynomial.Signature(deg,par,w,c);
        List<SuperPolynomial> d=new ArrayList<>(); for(int i=0;i<n;i++) d.add(SuperPolynomial.zero(s));
        for(int a=0;a<m;a++) d.add(fromPolynomial(s,g.get(a)));
        for(int al=0;al<r;al++) { SuperPolynomial t=SuperPolynomial.zero(s); for(int a=0;a<m;a++) t=t.add(SuperPolynomial.generator(s,n+a).scale(reducibility.get(al,a))); d.add(t); }
        return new SemiFreeDGA(new Presentation(s,d),SuperPolynomial.one(s));
    }
    public static final int MAX_TATE_GENERATORS=24;
    /** Tate's process: adjoin generators y of degree k-1 with dy = z for a basis of H^k in weights 1..maxWeight (weight by weight, recomputing after each);
     *  certified by recomputing H^k=0 on those pieces. Lower-degree pieces may acquire new classes, killed by later calls. */
    public SemiFreeDGA killCohomology(int degree,int maxWeight) {
        if(maxWeight<1||maxWeight>12) throw MathFailure.undefined("Weight bound 1..12");
        SemiFreeDGA cur=this;
        for(int w=1;w<=maxWeight;w++) {
            List<SemiFreeDGA> classes=cur.cohomologyBasis(degree,w); if(classes.isEmpty()) continue;
            SuperPolynomial.Signature old=cur.presentation.signature; int n=old.size(),k=classes.size();
            if(n+k>MAX_TATE_GENERATORS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Tate resolution exceeds "+MAX_TATE_GENERATORS+" generators");
            int[] deg=new int[n+k],par=new int[n+k],wt=new int[n+k],conj=new int[n+k];
            for(int i=0;i<n;i++) { deg[i]=old.degree(i); par[i]=old.parity(i); wt[i]=old.weight(i); conj[i]=old.conjugate(i); }
            for(int j=0;j<k;j++) { SuperPolynomial z=classes.get(j).value; deg[n+j]=degree-1; wt[n+j]=w-cur.presentation.weightShift; conj[n+j]=-1;
                par[n+j]=Math.floorMod((z.totalParity()^1)-(degree-1),2); }
            SuperPolynomial.Signature sig=new SuperPolynomial.Signature(deg,par,wt,conj); List<SuperPolynomial> emb=new ArrayList<>(); for(int i=0;i<n;i++) emb.add(SuperPolynomial.generator(sig,i));
            List<SuperPolynomial> d=new ArrayList<>(); for(SuperPolynomial x:cur.presentation.differential) d.add(x.substitute(sig,emb));
            for(SemiFreeDGA z:classes) d.add(z.value.substitute(sig,emb));
            cur=new SemiFreeDGA(new Presentation(sig,d),cur.value.substitute(sig,emb));
            if(cur.cohomologyDimension(degree,w)!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Killing step left cohomology in weight "+w);
        }
        return cur;
    }
    /** Koszul-Tate resolution with automatically detected reducibility: start from the irreducible stage and kill H_{-1},...,H_{-stages} in weights<=maxWeight. */
    public static SemiFreeDGA koszulTateAutomatic(PolynomialMap constraints,int stages,int maxWeight) {
        if(stages<1||stages>4) throw MathFailure.undefined("Stages 1..4");
        SemiFreeDGA r=koszulTate(constraints,null); for(int k=1;k<=stages;k++) r=r.killCohomology(-k,maxWeight); return r;
    }
    static int homogeneousDegree(MultivariatePolynomial p) { Integer d=null; for(List<Integer> m:p.coefficients().keySet()) { int t=0; for(int e:m) t+=e; if(d!=null&&d!=t) return -1; d=t; } return d==null?-1:d; }
    static SuperPolynomial fromPolynomial(SuperPolynomial.Signature s,MultivariatePolynomial p) {
        Map<List<Integer>,Rational> m=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:p.coefficients().entrySet()) { List<Integer> k=new ArrayList<>(Collections.nCopies(s.size(),0)); for(int i=0;i<e.getKey().size();i++) k.set(i,e.getKey().get(i)); m.put(k,e.getValue()); }
        return new SuperPolynomial(s,m);
    }
    /** BRST/BV differential s=(S,-) of a solution of the classical master equation (S,S)=0. */
    public static SemiFreeDGA fromMasterAction(SuperPolynomial action) {
        if(!action.isZero()&&action.totalParity()!=0) throw MathFailure.invalid("BV master action must be even");
        if(!action.antibracket(action).isZero()) throw MathFailure.undefined("S does not satisfy the classical master equation (S,S)=0");
        SuperPolynomial.Signature s=action.signature(); List<SuperPolynomial> d=new ArrayList<>();
        for(int i=0;i<s.size();i++) d.add(action.antibracket(SuperPolynomial.generator(s,i)));
        return new SemiFreeDGA(new Presentation(s,d),SuperPolynomial.one(s));
    }
    /** Bridge to the existing exterior DGA: requires every generator of degree 1 and intrinsic parity 0 (ordinary CE of a Lie algebra). */
    public ExteriorDifferentialElement toExterior() {
        SuperPolynomial.Signature s=presentation.signature; int n=s.size();
        for(int i=0;i<n;i++) if(s.degree(i)!=1||s.parity(i)!=0) throw MathFailure.undefined("Exterior bridge needs purely even degree-one generators");
        List<RationalExterior> images=new ArrayList<>(); for(SuperPolynomial x:presentation.differential) images.add(exterior(x,n));
        return new ExteriorDifferentialElement(images,exterior(value,n));
    }
    static RationalExterior exterior(SuperPolynomial p,int n) {
        RationalExterior out=RationalExterior.zero(n);
        for(Map.Entry<List<Integer>,Rational> e:p.terms().entrySet()) { RationalExterior t=RationalExterior.scalar(n,e.getValue());
            for(int i=0;i<n;i++) if(e.getKey().get(i)==1) t=t.wedge(RationalExterior.fromVector(ExactLinear.unit(n,i))); out=out.add(t); }
        return out;
    }
    @Override public boolean equals(Object o) { return o instanceof SemiFreeDGA&&presentation.equals(((SemiFreeDGA)o).presentation)&&value.equals(((SemiFreeDGA)o).value); }
    @Override public int hashCode() { return Objects.hash(presentation,value); }
    @Override public String toString() { return "DGA["+presentation.signature.size()+" gens]("+value+")"; }
}
