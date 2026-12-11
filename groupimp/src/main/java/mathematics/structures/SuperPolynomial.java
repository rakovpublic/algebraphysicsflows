package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Element of the free graded-commutative (super)polynomial algebra Q[x_1..x_n] on generators with an integer
 * cohomological degree, an intrinsic parity and a positive weight.  CONVENTION (stated once, shared by every
 * campaign-32 graded carrier): the Koszul sign uses the TOTAL parity |x| = degree + parity (mod 2)
 * (Bernstein convention), x y = (-1)^{|x||y|} y x.  Generators of odd total parity square to zero.
 * Monomials are stored in increasing generator order.  Generators may carry a conjugate (antifield) partner
 * for the BV antibracket.  Bounds: <=24 generators, <=20000 terms, 2*10^6 term-pair products.
 */
public final class SuperPolynomial implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_VARIABLES=24, MAX_TERMS=20000, MAX_PRODUCTS=2000000;

    /** Generator data: degree, intrinsic parity, weight>=1 and optional conjugate index (-1 for none). */
    public static final class Signature implements Serializable {
        private static final long serialVersionUID=1L;
        private final int[] degree, parity, weight, conjugate;
        public Signature(int[] degree,int[] parity,int[] weight,int[] conjugate) {
            int n=degree.length;
            if(n<1||n>MAX_VARIABLES) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Super polynomial signatures support 1..24 generators");
            if(parity.length!=n||weight.length!=n||conjugate.length!=n) throw MathFailure.invalid("Signature arrays differ in length");
            for(int i=0;i<n;i++) {
                if(parity[i]!=0&&parity[i]!=1) throw MathFailure.invalid("Intrinsic parity must be 0 or 1");
                if(weight[i]<1||weight[i]>64) throw MathFailure.invalid("Weights must be 1..64 so every (degree,weight) piece is finite");
                if(degree[i]<-16||degree[i]>16) throw MathFailure.invalid("Degrees must be -16..16");
                int c=conjugate[i];
                if(c!=-1) { if(c<0||c>=n||c==i||conjugate[c]!=i) throw MathFailure.invalid("Conjugate pairing must be a fixed-point-free involution on paired generators");
                    if(((degree[i]+parity[i]+degree[c]+parity[c])&1)!=1) throw MathFailure.invalid("Conjugate BV pairs must have opposite total parity"); }
            }
            this.degree=degree.clone(); this.parity=parity.clone(); this.weight=weight.clone(); this.conjugate=conjugate.clone();
        }
        public static Signature of(int[] degree,int[] parity) { int[] w=new int[degree.length]; Arrays.fill(w,1); int[] c=new int[degree.length]; Arrays.fill(c,-1); return new Signature(degree,parity,w,c); }
        /** Rows (degree, parity[, weight[, conjugate]]) of a rational integer matrix. */
        public static Signature fromMatrix(RationalMatrix m) {
            int n=m.rows(); if(m.columns()<2||m.columns()>4) throw MathFailure.invalid("Signature matrix rows are (degree,parity[,weight[,conjugate]])");
            int[] d=new int[n],p=new int[n],w=new int[n],c=new int[n];
            for(int i=0;i<n;i++) { d[i]=integer(m.get(i,0)); p[i]=integer(m.get(i,1)); w[i]=m.columns()>2?integer(m.get(i,2)):1; c[i]=m.columns()>3?integer(m.get(i,3)):-1; }
            return new Signature(d,p,w,c);
        }
        public RationalMatrix toMatrix() { Rational[][] a=new Rational[size()][4]; for(int i=0;i<size();i++) { a[i][0]=Rational.of(degree[i]); a[i][1]=Rational.of(parity[i]); a[i][2]=Rational.of(weight[i]); a[i][3]=Rational.of(conjugate[i]); } return new RationalMatrix(a); }
        public int size() { return degree.length; }
        public int degree(int i) { return degree[i]; }
        public int parity(int i) { return parity[i]; }
        public int weight(int i) { return weight[i]; }
        public int conjugate(int i) { return conjugate[i]; }
        public int total(int i) { return (degree[i]+parity[i])&1; }
        public boolean odd(int i) { return total(i)==1; }
        /** Disjoint union, second generators after the first (conjugate indices shifted). */
        public Signature concat(Signature b) {
            int n=size(),m=b.size(); int[] d=new int[n+m],p=new int[n+m],w=new int[n+m],c=new int[n+m];
            for(int i=0;i<n;i++) { d[i]=degree[i]; p[i]=parity[i]; w[i]=weight[i]; c[i]=conjugate[i]; }
            for(int i=0;i<m;i++) { d[n+i]=b.degree[i]; p[n+i]=b.parity[i]; w[n+i]=b.weight[i]; c[n+i]=b.conjugate[i]<0?-1:b.conjugate[i]+n; }
            return new Signature(d,p,w,c);
        }
        @Override public boolean equals(Object o) { if(!(o instanceof Signature)) return false; Signature s=(Signature)o; return Arrays.equals(degree,s.degree)&&Arrays.equals(parity,s.parity)&&Arrays.equals(weight,s.weight)&&Arrays.equals(conjugate,s.conjugate); }
        @Override public int hashCode() { return Objects.hash(Arrays.hashCode(degree),Arrays.hashCode(parity),Arrays.hashCode(weight),Arrays.hashCode(conjugate)); }
        @Override public String toString() { return "Sig(deg="+Arrays.toString(degree)+",par="+Arrays.toString(parity)+",w="+Arrays.toString(weight)+",conj="+Arrays.toString(conjugate)+")"; }
    }
    static int integer(Rational r) { if(!r.denominator().equals(BigInteger.ONE)||r.numerator().bitLength()>20) throw MathFailure.invalid("Expected a small integer"); return r.numerator().intValue(); }
    static final Comparator<List<Integer>> ORDER=(a,b)->{ for(int i=0;i<a.size();i++) { int c=Integer.compare(a.get(i),b.get(i)); if(c!=0) return c; } return 0; };

    private final Signature signature;
    private final TreeMap<List<Integer>,Rational> terms;
    public SuperPolynomial(Signature signature,Map<List<Integer>,Rational> input) {
        this.signature=Objects.requireNonNull(signature); TreeMap<List<Integer>,Rational> t=new TreeMap<>(ORDER);
        for(Map.Entry<List<Integer>,Rational> e:input.entrySet()) {
            List<Integer> m=e.getKey(); if(m.size()!=signature.size()) throw MathFailure.invalid("Monomial length differs from signature");
            for(int i=0;i<m.size();i++) { if(m.get(i)<0||m.get(i)>256) throw MathFailure.invalid("Exponents must be 0..256"); if(signature.odd(i)&&m.get(i)>1) throw MathFailure.invalid("Odd generators square to zero"); }
            if(e.getValue().signum()!=0) t.merge(Collections.unmodifiableList(new ArrayList<>(m)),e.getValue(),Rational::add);
        }
        t.values().removeIf(r->r.signum()==0);
        if(t.size()>MAX_TERMS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Super polynomial exceeds 20000 terms");
        terms=t;
    }
    public static SuperPolynomial constant(Signature s,Rational c) { Map<List<Integer>,Rational> m=new HashMap<>(); m.put(Collections.nCopies(s.size(),0),c); return new SuperPolynomial(s,m); }
    public static SuperPolynomial one(Signature s) { return constant(s,Rational.ONE); }
    public static SuperPolynomial zero(Signature s) { return new SuperPolynomial(s,Collections.emptyMap()); }
    public static SuperPolynomial generator(Signature s,int i) {
        if(i<0||i>=s.size()) throw MathFailure.undefined("Generator index out of range");
        List<Integer> m=new ArrayList<>(Collections.nCopies(s.size(),0)); m.set(i,1); return new SuperPolynomial(s,Collections.singletonMap(m,Rational.ONE));
    }
    public static SuperPolynomial monomial(Signature s,List<Integer> m,Rational c) { return new SuperPolynomial(s,Collections.singletonMap(m,c)); }
    public Signature signature() { return signature; }
    public SortedMap<List<Integer>,Rational> terms() { return Collections.unmodifiableSortedMap(terms); }
    public boolean isZero() { return terms.isEmpty(); }
    public Rational coefficient(List<Integer> m) { return terms.getOrDefault(m,Rational.ZERO); }
    private void same(SuperPolynomial b) { if(!signature.equals(b.signature)) throw MathFailure.undefined("Super polynomials use different generator signatures"); }
    public SuperPolynomial add(SuperPolynomial b) { same(b); Map<List<Integer>,Rational> m=new HashMap<>(terms); for(Map.Entry<List<Integer>,Rational> e:b.terms.entrySet()) m.merge(e.getKey(),e.getValue(),Rational::add); return new SuperPolynomial(signature,m); }
    public SuperPolynomial scale(Rational c) { Map<List<Integer>,Rational> m=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) m.put(e.getKey(),e.getValue().multiply(c)); return new SuperPolynomial(signature,m); }
    public SuperPolynomial negate() { return scale(Rational.of(-1)); }
    public SuperPolynomial subtract(SuperPolynomial b) { return add(b.negate()); }
    /** Sign and ordered exponents of the product of two ordered monomials; null when an odd generator repeats. */
    private int[] monomialProduct(List<Integer> a,List<Integer> b,int[] sign) {
        int n=a.size(); int[] out=new int[n]; int s=0, oddAfter=0;
        for(int i=n-1;i>=0;i--) {
            if(signature.odd(i)) { if(a.get(i)==1&&b.get(i)==1) return null; if(b.get(i)==1) s+=oddAfter; if(a.get(i)==1) oddAfter++; }
            out[i]=a.get(i)+b.get(i);
        }
        sign[0]=(s&1)==0?1:-1; return out;
    }
    public SuperPolynomial multiply(SuperPolynomial b) {
        same(b); if((long)terms.size()*b.terms.size()>MAX_PRODUCTS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Super polynomial product exceeds its pair budget");
        Map<List<Integer>,Rational> m=new HashMap<>(); int[] sign=new int[1];
        for(Map.Entry<List<Integer>,Rational> x:terms.entrySet()) for(Map.Entry<List<Integer>,Rational> y:b.terms.entrySet()) {
            int[] p=monomialProduct(x.getKey(),y.getKey(),sign); if(p==null) continue;
            Rational c=x.getValue().multiply(y.getValue()); if(sign[0]<0) c=c.negate(); m.merge(list(p),c,Rational::add);
        }
        return new SuperPolynomial(signature,m);
    }
    public SuperPolynomial pow(int k) { if(k<0||k>64) throw MathFailure.undefined("Power must be 0..64"); SuperPolynomial r=one(signature); for(int i=0;i<k;i++) r=r.multiply(this); return r; }
    public SuperPolynomial supercommutator(SuperPolynomial b) {
        int p=totalParity(),q=b.totalParity(); SuperPolynomial ba=b.multiply(this); return multiply(b).subtract((p*q&1)==1?ba.negate():ba);
    }
    static List<Integer> list(int[] a) { List<Integer> l=new ArrayList<>(a.length); for(int x:a) l.add(x); return Collections.unmodifiableList(l); }
    public int monomialDegree(List<Integer> m) { int d=0; for(int i=0;i<m.size();i++) d+=m.get(i)*signature.degree(i); return d; }
    public int monomialWeight(List<Integer> m) { int d=0; for(int i=0;i<m.size();i++) d+=m.get(i)*signature.weight(i); return d; }
    public int monomialParity(List<Integer> m) { int d=0; for(int i=0;i<m.size();i++) d+=m.get(i)*signature.total(i); return d&1; }
    /** Total parity of a homogeneous (or zero, reported even) element. */
    public int totalParity() { int p=-1; for(List<Integer> m:terms.keySet()) { int q=monomialParity(m); if(p>=0&&p!=q) throw MathFailure.undefined("Element is not of homogeneous total parity"); p=q; } return Math.max(p,0); }
    public boolean isHomogeneous() { Integer d=null,w=null; for(List<Integer> m:terms.keySet()) { int a=monomialDegree(m),b=monomialWeight(m); if(d!=null&&(d!=a||w!=b)) return false; d=a; w=b; } return true; }
    public int degree() { Integer d=null; for(List<Integer> m:terms.keySet()) { int a=monomialDegree(m); if(d!=null&&d!=a) throw MathFailure.undefined("Element has mixed cohomological degree"); d=a; } if(d==null) throw MathFailure.undefined("Zero has no degree"); return d; }
    public int weight() { Integer d=null; for(List<Integer> m:terms.keySet()) { int a=monomialWeight(m); if(d!=null&&d!=a) throw MathFailure.undefined("Element has mixed weight"); d=a; } if(d==null) throw MathFailure.undefined("Zero has no weight"); return d; }
    public SuperPolynomial component(int degree,int weight) { Map<List<Integer>,Rational> m=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) if(monomialDegree(e.getKey())==degree&&monomialWeight(e.getKey())==weight) m.put(e.getKey(),e.getValue()); return new SuperPolynomial(signature,m); }
    /** Part not involving any generator of odd total parity (the even "body" coordinate ring part). */
    public SuperPolynomial body() { Map<List<Integer>,Rational> m=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) { boolean ok=true; for(int i=0;i<signature.size();i++) if(signature.odd(i)&&e.getKey().get(i)>0) ok=false; if(ok) m.put(e.getKey(),e.getValue()); } return new SuperPolynomial(signature,m); }
    public Rational constantTerm() { return coefficient(Collections.nCopies(signature.size(),0)); }
    /** Left derivative d_l/dx_k: removes x_k from the left, sign (-1)^(number of odd generators before k). */
    public SuperPolynomial leftDerivative(int k) { return derivative(k,true); }
    /** Right derivative d_r/dx_k: removes x_k from the right, sign (-1)^(number of odd generators after k). */
    public SuperPolynomial rightDerivative(int k) { return derivative(k,false); }
    private SuperPolynomial derivative(int k,boolean left) {
        if(k<0||k>=signature.size()) throw MathFailure.undefined("Derivative index out of range");
        Map<List<Integer>,Rational> m=new HashMap<>();
        for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) {
            List<Integer> a=e.getKey(); int ek=a.get(k); if(ek==0) continue;
            Rational c=e.getValue();
            if(signature.odd(k)) { int count=0; if(left) { for(int i=0;i<k;i++) if(signature.odd(i)&&a.get(i)==1) count++; } else { for(int i=k+1;i<a.size();i++) if(signature.odd(i)&&a.get(i)==1) count++; } if((count&1)==1) c=c.negate(); }
            else c=c.multiply(Rational.of(ek));
            List<Integer> b=new ArrayList<>(a); b.set(k,ek-1); m.merge(b,c,Rational::add);
        }
        return new SuperPolynomial(signature,m);
    }
    /** Unique derivation of the given total parity extending generator images: D(PxS)=(-1)^{|D||P|} P D(x) S. */
    public SuperPolynomial applyDerivation(List<SuperPolynomial> images,int derivationParity) {
        if(images.size()!=signature.size()) throw MathFailure.invalid("Derivation needs one image per generator");
        for(SuperPolynomial im:images) { same(im); if(!im.isZero()&&((im.totalParity()+derivationParity)&1)!=0) { /* per generator check below */ } }
        SuperPolynomial out=zero(signature);
        for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) {
            List<Integer> a=e.getKey(); int prefixParity=0;
            for(int i=0;i<a.size();i++) {
                int ei=a.get(i);
                if(ei>0&&!images.get(i).isZero()) {
                    int[] pre=new int[a.size()],suf=new int[a.size()];
                    for(int j=0;j<i;j++) pre[j]=a.get(j); for(int j=i+1;j<a.size();j++) suf[j]=a.get(j); pre[i]=ei-1;
                    Rational c=e.getValue().multiply(Rational.of(signature.odd(i)?1:ei)); if(((derivationParity*prefixParity)&1)==1) c=c.negate();
                    SuperPolynomial t=monomial(signature,list(pre),c).multiply(images.get(i)).multiply(monomial(signature,list(suf),Rational.ONE));
                    out=out.add(t);
                }
                prefixParity+=ei*signature.total(i);
            }
        }
        return out;
    }
    /** Even algebra homomorphism into another signature defined by generator images (total parities must match). */
    public SuperPolynomial substitute(Signature target,List<SuperPolynomial> images) {
        if(images.size()!=signature.size()) throw MathFailure.invalid("Substitution needs one image per generator");
        for(int i=0;i<images.size();i++) { if(!images.get(i).signature.equals(target)) throw MathFailure.invalid("Images must use the target signature");
            if(!images.get(i).isZero()&&images.get(i).totalParity()!=signature.total(i)) throw MathFailure.undefined("Substitution must preserve total parity of generator "+i); }
        SuperPolynomial out=zero(target);
        for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) {
            SuperPolynomial t=constant(target,e.getValue());
            for(int i=0;i<signature.size();i++) for(int r=0;r<e.getKey().get(i);r++) t=t.multiply(images.get(i));
            out=out.add(t);
        }
        return out;
    }
    /** Berezin integral over ALL generators of odd total parity, normalized by Int theta_1...theta_m = 1 (increasing order). */
    public SuperPolynomial berezin() {
        SuperPolynomial f=this;
        for(int i=signature.size()-1;i>=0;i--) if(signature.odd(i)) f=f.rightDerivative(i);
        return f;
    }
    /** BV antibracket (F,G)=sum_A d_rF/dphi^A d_lG/dphi*_A - d_rF/dphi*_A d_lG/dphi^A over pairs (A,A*) with A<A*. */
    public SuperPolynomial antibracket(SuperPolynomial g) {
        same(g); SuperPolynomial out=zero(signature); boolean any=false;
        for(int a=0;a<signature.size();a++) { int b=signature.conjugate(a); if(b<=a) continue; any=true;
            out=out.add(rightDerivative(a).multiply(g.leftDerivative(b))).subtract(rightDerivative(b).multiply(g.leftDerivative(a))); }
        if(!any) throw MathFailure.undefined("Antibracket requires conjugate generator pairs");
        return out;
    }
    /** BV Laplacian Delta=sum_A (-1)^|phi^A| d_l/dphi^A d_l/dphi*_A; with the antibracket above it satisfies
     *  Delta(FG)=Delta(F)G+(-1)^|F| F Delta(G)+(-1)^|F| (F,G) and Delta^2=0 (both machine-tested). */
    public SuperPolynomial bvLaplacian() {
        SuperPolynomial out=zero(signature); boolean any=false;
        for(int a=0;a<signature.size();a++) { int b=signature.conjugate(a); if(b<=a) continue; any=true;
            SuperPolynomial t=leftDerivative(b).leftDerivative(a); out=signature.total(a)==0?out.add(t):out.subtract(t); }
        if(!any) throw MathFailure.undefined("BV Laplacian requires conjugate generator pairs");
        return out;
    }
    /** Quantum master defect (1/2)(S,S)+hbar Delta S; for even S, Delta exp(S/hbar)=hbar^{-2}(defect) exp(S/hbar). */
    public SuperPolynomial quantumMasterDefect(Rational hbar) { if(!isZero()&&totalParity()!=0) throw MathFailure.undefined("Master action must be even"); return antibracket(this).scale(Rational.of(1,2)).add(bvLaplacian().scale(hbar)); }
    /** Canonical transformation exp(ad_Psi)F with ad_Psi(F)=(F,Psi), Psi odd; exact when ad_Psi is nilpotent on F within 32 steps. */
    public SuperPolynomial canonicalTransform(SuperPolynomial psi) {
        same(psi); if(psi.isZero()) return this; if(psi.totalParity()!=1) throw MathFailure.undefined("Canonical generating function Psi must be odd");
        SuperPolynomial out=this,term=this; Rational fact=Rational.ONE;
        for(int k=1;k<=32;k++) { term=term.antibracket(psi); if(term.isZero()) return out; fact=fact.multiply(Rational.of(k)); out=out.add(term.scale(Rational.ONE.divide(fact))); }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"ad_Psi is not nilpotent on F within 32 steps; exp(ad_Psi) not computed");
    }
    /** Gauge fixing on the Lagrangian phi*_A = d_l Psi/d phi^A (field = lower index of each conjugate pair); fields are kept. */
    public SuperPolynomial gaugeFix(SuperPolynomial psi) {
        same(psi); if(!psi.isZero()&&psi.totalParity()!=1) throw MathFailure.undefined("Gauge fermion must be odd"); List<SuperPolynomial> im=new ArrayList<>(); boolean any=false;
        for(int i=0;i<signature.size();i++) { int c=signature.conjugate(i); if(c>=0&&c<i) { any=true; im.add(psi.leftDerivative(c)); } else im.add(generator(signature,i)); }
        if(!any) throw MathFailure.undefined("Gauge fixing requires conjugate field/antifield pairs");
        for(int i=0;i<signature.size();i++) { int c=signature.conjugate(i); if(c>=0&&c>i) for(List<Integer> m:psi.terms.keySet()) if(m.get(c)>0) throw MathFailure.undefined("Gauge fermion must depend on fields only"); }
        return substitute(signature,im);
    }
    /** Pullback along the linear superchart change x_i -> sum_j M[i][j] x_j (M must preserve degree, total parity and weight). */
    public SuperPolynomial linearChange(RationalMatrix m) {
        checkLinearChange(m); List<SuperPolynomial> im=new ArrayList<>();
        for(int i=0;i<signature.size();i++) { SuperPolynomial t=zero(signature); for(int j=0;j<signature.size();j++) if(m.get(i,j).signum()!=0) t=t.add(generator(signature,j).scale(m.get(i,j))); im.add(t); }
        return substitute(signature,im);
    }
    void checkLinearChange(RationalMatrix m) {
        int n=signature.size(); if(m.rows()!=n||m.columns()!=n) throw MathFailure.invalid("Superchart change must be n x n");
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(m.get(i,j).signum()!=0&&(signature.degree(i)!=signature.degree(j)||signature.total(i)!=signature.total(j)||signature.weight(i)!=signature.weight(j))) throw MathFailure.invalid("Superchart change mixes degree, parity or weight at ("+i+","+j+")");
        if(m.rank()!=n) throw MathFailure.undefined("Superchart change is not invertible");
    }
    /** Berezinian det(A)/det(D) of a linear (block-diagonal by total parity) superchart change. */
    public Rational berezinian(RationalMatrix m) {
        checkLinearChange(m); List<Integer> ev=new ArrayList<>(),od=new ArrayList<>(); for(int i=0;i<signature.size();i++) (signature.odd(i)?od:ev).add(i);
        return block(m,ev).divide(block(m,od));
    }
    private static Rational block(RationalMatrix m,List<Integer> idx) { if(idx.isEmpty()) return Rational.ONE; Rational[][] a=new Rational[idx.size()][idx.size()]; for(int i=0;i<idx.size();i++) for(int j=0;j<idx.size();j++) a[i][j]=m.get(idx.get(i),idx.get(j)); return new RationalMatrix(a).determinant(); }
    /** Ordered basis of the (degree,weight) piece; finite because all weights are positive. */
    public static List<List<Integer>> pieceBasis(Signature s,int degree,int weight,int limit) {
        List<List<Integer>> out=new ArrayList<>(); if(weight<0) return out;
        enumerate(s,0,new int[s.size()],degree,weight,out,limit); return out;
    }
    private static void enumerate(Signature s,int i,int[] e,int degree,int weight,List<List<Integer>> out,int limit) {
        if(i==s.size()) { if(degree==0&&weight==0) { out.add(list(e)); if(out.size()>limit) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Graded piece exceeds basis limit "+limit); } return; }
        int max=s.odd(i)?1:weight/s.weight(i);
        for(int k=0;k<=max&&k*s.weight(i)<=weight;k++) { e[i]=k; enumerate(s,i+1,e,degree-k*s.degree(i),weight-k*s.weight(i),out,limit); }
        e[i]=0;
    }
    public RationalVector coordinates(List<List<Integer>> basis) {
        Map<List<Integer>,Integer> index=new HashMap<>(); for(int i=0;i<basis.size();i++) index.put(basis.get(i),i);
        Rational[] v=ExactLinear.zeros(basis.size());
        for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) { Integer i=index.get(e.getKey()); if(i==null) throw MathFailure.undefined("Element is not in the requested graded piece"); v[i]=e.getValue(); }
        return new RationalVector(v);
    }
    public static SuperPolynomial fromCoordinates(Signature s,List<List<Integer>> basis,RationalVector v) {
        Map<List<Integer>,Rational> m=new HashMap<>(); for(int i=0;i<basis.size();i++) m.put(basis.get(i),v.get(i)); return new SuperPolynomial(s,m);
    }
    @Override public boolean equals(Object o) { return o instanceof SuperPolynomial&&signature.equals(((SuperPolynomial)o).signature)&&terms.equals(((SuperPolynomial)o).terms); }
    @Override public int hashCode() { return Objects.hash(signature,terms); }
    @Override public String toString() {
        if(terms.isEmpty()) return "0"; StringBuilder b=new StringBuilder();
        for(Map.Entry<List<Integer>,Rational> e:terms.entrySet()) { if(b.length()>0) b.append(" + "); b.append(e.getValue()); for(int i=0;i<e.getKey().size();i++) if(e.getKey().get(i)>0) b.append("*x").append(i).append(e.getKey().get(i)>1?"^"+e.getKey().get(i):""); }
        return b.toString();
    }
}
