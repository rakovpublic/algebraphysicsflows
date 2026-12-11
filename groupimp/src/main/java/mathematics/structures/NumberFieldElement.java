package mathematics.structures;

import mathematics.calculus.Polynomial;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.PolynomialIrreducibility;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of an algebraic number field K=Q[x]/(m) with m monic and PROVED irreducible over Q (Kronecker for degree<=12, exact
 * Zassenhaus factorization otherwise; nothing is assumed).  Elements are coordinate vectors in the power basis 1,a,...,a^{n-1}.
 * Field arithmetic is exact; inverses use the multiplication matrix.  Polynomials over K are lists of coefficients
 * (constant term first).  Factorization of Q-polynomials (and of K-polynomials) over K uses Trager's norm method with
 * exact Q-factorization of the norm, bounded by deg(norm)<=24; beyond that an IMPLEMENTATION_FAILURE states the bound.
 */
public final class NumberFieldElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DEGREE=24, FACTOR_LIMIT=24, MATRIX_LIMIT=24;
    public static final class Field implements Serializable {
        private static final long serialVersionUID=1L;
        private final Polynomial modulus; private final int n;
        public Field(Polynomial modulus) { this(modulus,true); }
        Field(Polynomial modulus,boolean check) {
            if(modulus.degree()<1) throw MathFailure.invalid("Number field modulus must have positive degree");
            if(!modulus.coefficient(modulus.degree()).equals(Rational.ONE)) throw MathFailure.invalid("Number field modulus must be monic");
            if(modulus.degree()>MATRIX_LIMIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Number fields support degree <= 24");
            if(check) { PolynomialIrreducibility.Status s=modulus.degree()<=12?PolynomialIrreducibility.classify(modulus):
                    (mathematics.numbers.PolynomialFactorization.irreducible(modulus)?PolynomialIrreducibility.Status.IRREDUCIBLE:PolynomialIrreducibility.Status.REDUCIBLE);
                if(s==PolynomialIrreducibility.Status.UNRESOLVED) s=mathematics.numbers.PolynomialFactorization.irreducible(modulus)?PolynomialIrreducibility.Status.IRREDUCIBLE:PolynomialIrreducibility.Status.REDUCIBLE;
                if(s==PolynomialIrreducibility.Status.REDUCIBLE) throw MathFailure.invalid("Modulus is reducible over Q; Q[x]/(m) is not a field");
                if(s!=PolynomialIrreducibility.Status.IRREDUCIBLE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Irreducibility of the modulus is unresolved"); }
            this.modulus=modulus; this.n=modulus.degree();
        }
        public Polynomial modulus() { return modulus; }
        public int degree() { return n; }
        public NumberFieldElement of(Rational... c) { Rational[] a=ExactLinear.zeros(n); for(int i=0;i<c.length&&i<n;i++) a[i]=c[i]; if(c.length>n) throw MathFailure.undefined("Too many coordinates"); return new NumberFieldElement(this,new RationalVector(a)); }
        public NumberFieldElement constant(Rational c) { return of(c); }
        public NumberFieldElement generator() { if(n==1) return of(modulus.coefficient(0).negate()); Rational[] a=ExactLinear.zeros(n); a[1]=Rational.ONE; return new NumberFieldElement(this,new RationalVector(a)); }
        public NumberFieldElement fromPolynomial(Polynomial p) { Polynomial r=p.remainder(modulus); Rational[] a=ExactLinear.zeros(n); for(int i=0;i<=r.degree();i++) a[i]=r.coefficient(i); return new NumberFieldElement(this,new RationalVector(a)); }
        /** Companion matrix of the generator (column j = a * a^j). */
        public RationalMatrix generatorMatrix() { Rational[][] c=new Rational[n][n]; for(Rational[] r:c) Arrays.fill(r,Rational.ZERO); for(int j=0;j<n;j++) { if(j+1<n) c[j+1][j]=Rational.ONE; else for(int i=0;i<n;i++) c[i][j]=modulus.coefficient(i).negate(); } return new RationalMatrix(c); }
        @Override public boolean equals(Object o) { return o instanceof Field&&modulus.equals(((Field)o).modulus); }
        @Override public int hashCode() { return modulus.hashCode(); }
        @Override public String toString() { return "Q[a]/("+modulus+")"; }
    }
    private final Field field; private final RationalVector coordinates;
    public NumberFieldElement(Field field,RationalVector coordinates) { this.field=Objects.requireNonNull(field); this.coordinates=Objects.requireNonNull(coordinates); if(coordinates.dimension()!=field.n) throw MathFailure.invalid("Number field coordinate dimension mismatch"); }
    public Field field() { return field; }
    public RationalVector coordinates() { return coordinates; }
    private void same(NumberFieldElement b) { if(!field.equals(b.field)) throw MathFailure.undefined("Elements of different number fields"); }
    public boolean isZero() { return ExactLinear.isZero(coordinates); }
    public NumberFieldElement add(NumberFieldElement b) { same(b); return new NumberFieldElement(field,coordinates.add(b.coordinates)); }
    public NumberFieldElement subtract(NumberFieldElement b) { return add(b.negate()); }
    public NumberFieldElement negate() { return scale(Rational.of(-1)); }
    public NumberFieldElement scale(Rational r) { return new NumberFieldElement(field,coordinates.scale(r)); }
    public Polynomial polynomial() { Rational[] a=new Rational[field.n]; for(int i=0;i<field.n;i++) a[i]=coordinates.get(i); return new Polynomial(a); }
    public NumberFieldElement multiply(NumberFieldElement b) { same(b); return field.fromPolynomial(polynomial().multiply(b.polynomial())); }
    /** Matrix of multiplication by this element in the power basis. */
    public RationalMatrix multiplicationMatrix() { int n=field.n; Rational[][] a=new Rational[n][n]; NumberFieldElement e=field.of(Rational.ONE); NumberFieldElement g=field.generator();
        for(int j=0;j<n;j++) { RationalVector c=multiply(e).coordinates; for(int i=0;i<n;i++) a[i][j]=c.get(i); e=e.multiply(g); } return new RationalMatrix(a); }
    public NumberFieldElement inverse() { if(isZero()) throw MathFailure.undefined("Zero has no inverse"); RationalVector one=field.of(Rational.ONE).coordinates; return new NumberFieldElement(field,multiplicationMatrix().inverse().multiply(one)); }
    public NumberFieldElement divide(NumberFieldElement b) { return multiply(b.inverse()); }
    public NumberFieldElement pow(int k) { if(k<0) return inverse().pow(-k); NumberFieldElement r=field.of(Rational.ONE); for(int i=0;i<k;i++) r=r.multiply(this); return r; }
    public Rational norm() { return multiplicationMatrix().determinant(); }
    public Rational trace() { RationalMatrix m=multiplicationMatrix(); Rational t=Rational.ZERO; for(int i=0;i<field.n;i++) t=t.add(m.get(i,i)); return t; }
    public Polynomial characteristicPolynomial() { return multiplicationMatrix().characteristicPolynomial(); }
    public Polynomial minimalPolynomial() { return multiplicationMatrix().minimalPolynomial().monic(); }
    public boolean isRational() { for(int i=1;i<field.n;i++) if(coordinates.get(i).signum()!=0) return false; return true; }
    @Override public boolean equals(Object o) { return o instanceof NumberFieldElement&&field.equals(((NumberFieldElement)o).field)&&coordinates.equals(((NumberFieldElement)o).coordinates); }
    @Override public int hashCode() { return Objects.hash(field,coordinates); }
    @Override public String toString() { return coordinates+" in "+field; }

    // ---------- polynomials over K (constant term first) ----------
    public static List<NumberFieldElement> lift(Field k,Polynomial p) { List<NumberFieldElement> out=new ArrayList<>(); for(int i=0;i<=p.degree();i++) out.add(k.constant(p.coefficient(i))); return trim(k,out); }
    static List<NumberFieldElement> trim(Field k,List<NumberFieldElement> p) { List<NumberFieldElement> a=new ArrayList<>(p); while(!a.isEmpty()&&a.get(a.size()-1).isZero()) a.remove(a.size()-1); return a; }
    static List<NumberFieldElement> polyMul(Field k,List<NumberFieldElement> a,List<NumberFieldElement> b) { if(a.isEmpty()||b.isEmpty()) return new ArrayList<>(); List<NumberFieldElement> o=new ArrayList<>(); for(int i=0;i<a.size()+b.size()-1;i++) o.add(k.constant(Rational.ZERO)); for(int i=0;i<a.size();i++) for(int j=0;j<b.size();j++) o.set(i+j,o.get(i+j).add(a.get(i).multiply(b.get(j)))); return trim(k,o); }
    /** [quotient, remainder] of a by nonzero b over K. */
    static List<List<NumberFieldElement>> polyDivide(Field k,List<NumberFieldElement> a,List<NumberFieldElement> b) {
        b=trim(k,b); if(b.isEmpty()) throw MathFailure.undefined("Division by the zero polynomial"); List<NumberFieldElement> r=trim(k,a); int db=b.size()-1;
        List<NumberFieldElement> q=new ArrayList<>(); for(int i=0;i<Math.max(1,r.size()-db);i++) q.add(k.constant(Rational.ZERO)); NumberFieldElement lead=b.get(db).inverse();
        while(r.size()-1>=db&&!r.isEmpty()) { int s=r.size()-1-db; NumberFieldElement c=r.get(r.size()-1).multiply(lead); q.set(s,q.get(s).add(c)); List<NumberFieldElement> t=new ArrayList<>(r); for(int i=0;i<=db;i++) t.set(s+i,t.get(s+i).subtract(c.multiply(b.get(i)))); t.remove(t.size()-1); r=trim(k,t); }
        return Arrays.asList(trim(k,q),r);
    }
    static List<NumberFieldElement> monicK(Field k,List<NumberFieldElement> a) { a=trim(k,a); NumberFieldElement l=a.get(a.size()-1).inverse(); List<NumberFieldElement> o=new ArrayList<>(); for(NumberFieldElement x:a) o.add(x.multiply(l)); return o; }
    static List<NumberFieldElement> polyGcd(Field k,List<NumberFieldElement> a,List<NumberFieldElement> b) { a=trim(k,a); b=trim(k,b); while(!b.isEmpty()) { List<NumberFieldElement> r=polyDivide(k,a,b).get(1); a=b; b=r; } return a.isEmpty()?a:monicK(k,a); }
    /** p(x+c) over K. */
    static List<NumberFieldElement> shift(Field k,List<NumberFieldElement> p,NumberFieldElement c) {
        List<NumberFieldElement> out=new ArrayList<>(); List<NumberFieldElement> pw=new ArrayList<>(Collections.singletonList(k.constant(Rational.ONE))); List<NumberFieldElement> lin=Arrays.asList(c,k.constant(Rational.ONE));
        for(int i=0;i<p.size();i++) { List<NumberFieldElement> t=new ArrayList<>(); for(NumberFieldElement x:pw) t.add(x.multiply(p.get(i))); out=add(k,out,t); pw=polyMul(k,pw,lin); } return trim(k,out);
    }
    static List<NumberFieldElement> add(Field k,List<NumberFieldElement> a,List<NumberFieldElement> b) { List<NumberFieldElement> o=new ArrayList<>(); for(int i=0;i<Math.max(a.size(),b.size());i++) { NumberFieldElement x=i<a.size()?a.get(i):k.constant(Rational.ZERO),y=i<b.size()?b.get(i):k.constant(Rational.ZERO); o.add(x.add(y)); } return trim(k,o); }
    static List<NumberFieldElement> derivative(Field k,List<NumberFieldElement> p) { List<NumberFieldElement> o=new ArrayList<>(); for(int i=1;i<p.size();i++) o.add(p.get(i).scale(Rational.of(i))); return trim(k,o); }
    /** Norm_{K/Q} of a K-polynomial: characteristic polynomial of x acting on K[x]/(p) as a Q-space. */
    static Polynomial norm(Field k,List<NumberFieldElement> p) {
        p=monicK(k,p); int d=p.size()-1,n=k.n,N=d*n; if(N>MATRIX_LIMIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Norm computation exceeds dimension 24");
        Rational[][] a=new Rational[N][N]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO);
        for(int j=0;j<d;j++) for(int i=0;i<n;i++) { int col=j*n+i; // basis gamma^i x^j
            if(j+1<d) { a[(j+1)*n+i][col]=Rational.ONE; continue; }
            NumberFieldElement gi=k.generator().pow(i);
            for(int t=0;t<d;t++) { RationalVector c=p.get(t).multiply(gi).negate().coordinates(); for(int r=0;r<n;r++) a[t*n+r][col]=a[t*n+r][col].add(c.get(r)); } }
        return new RationalMatrix(a).characteristicPolynomial();
    }
    static boolean squarefree(Polynomial p) { return p.gcd(p.derivative()).degree()==0; }
    /** Monic irreducible factors over K of a squarefree K-polynomial (Trager), each listed once. */
    public static List<List<NumberFieldElement>> factorOver(Field k,List<NumberFieldElement> p) {
        p=monicK(k,p); if(p.size()<=2) return Collections.singletonList(p);
        if(!polyGcd(k,p,derivative(k,p)).equals(Collections.singletonList(k.constant(Rational.ONE)))) throw MathFailure.undefined("Polynomial must be squarefree over K");
        if((p.size()-1)*k.n>FACTOR_LIMIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Factorization over K needs deg(p)[K:Q]<=24");
        for(int s=0;s<=12;s++) {
            NumberFieldElement c=k.generator().scale(Rational.of(-s)); List<NumberFieldElement> ps=shift(k,p,c); // p(x - s a)
            Polynomial nm=norm(k,ps); if(!squarefree(nm)) continue;
            List<List<NumberFieldElement>> out=new ArrayList<>();
            for(Polynomial h:mathematics.numbers.PolynomialFactorization.factor(nm)) { List<NumberFieldElement> g=polyGcd(k,ps,lift(k,h)); if(g.size()>1) out.add(shift(k,g,c.negate())); }
            return out;
        }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No squarefree norm shift found within 12 tries");
    }
    /** All roots in K of a Q-polynomial (exact, via factorization over K). */
    public static List<NumberFieldElement> rootsIn(Field k,Polynomial p) {
        Polynomial sq=p.monic().divideExact(p.gcd(p.derivative()).monic()); List<NumberFieldElement> out=new ArrayList<>();
        for(List<NumberFieldElement> f:factorOver(k,lift(k,sq))) if(f.size()==2) out.add(f.get(0).negate());
        return out;
    }
    /** Q-algebra embeddings K->L, as images of the generator of K. */
    public static List<NumberFieldElement> embeddings(Field k,Field l) { return rootsIn(l,k.modulus); }
    /** Automorphisms of K as images of its generator; K is normal iff there are [K:Q] of them. */
    public static List<NumberFieldElement> automorphisms(Field k) { return embeddings(k,k); }

    /** Primitive-element compositum of K and L: a field M with images of both generators, M generated by a+s*b. */
    public static NumberFieldElement[] compositum(Field k,Field l) {
        int n=k.n,m=l.n,N=n*m; if(N>MATRIX_LIMIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Compositum tensor algebra exceeds dimension 24");
        RationalMatrix A=ExactLinear.kronecker(k.generatorMatrix(),RationalMatrix.identity(m)),B=ExactLinear.kronecker(RationalMatrix.identity(n),l.generatorMatrix());
        for(int s=1;s<=12;s++) {
            RationalMatrix T=A.add(B.scale(Rational.of(s))); Polynomial chi=T.characteristicPolynomial(); if(!squarefree(chi)) continue;
            Polynomial h=null; for(Polynomial f:mathematics.numbers.PolynomialFactorization.factor(chi)) if(h==null||f.degree()>h.degree()) h=f;
            // every factor gives a compositum; the one of maximal degree is the (unique up to iso when one exists) linearly disjoint case;
            // any factor is a valid compositum (a field generated by images of a and b), recorded with its embeddings.
            RationalMatrix hT=evaluate(h,T); List<RationalVector> ker=ExactLinear.nullspace(arr(hT),N); RationalVector w=ker.get(0);
            List<RationalVector> basis=new ArrayList<>(); RationalVector cur=w; for(int i=0;i<h.degree();i++) { basis.add(cur); cur=T.multiply(cur); }
            Field M=new Field(h,h.degree()<=MAX_DEGREE);
            RationalVector ca=ExactLinear.coordinates(basis,A.multiply(w),N),cb=ExactLinear.coordinates(basis,B.multiply(w),N);
            return new NumberFieldElement[]{new NumberFieldElement(M,ca),new NumberFieldElement(M,cb)};
        }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No separating primitive element a+s b with s<=12");
    }
    static RationalMatrix evaluate(Polynomial h,RationalMatrix T) { int N=T.rows(); RationalMatrix r=ExactLinear.zeroMatrix(N,N),p=RationalMatrix.identity(N); for(int i=0;i<=h.degree();i++) { r=r.add(p.scale(h.coefficient(i))); p=p.multiply(T); } return r; }
    static Rational[][] arr(RationalMatrix m) { Rational[][] a=new Rational[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) a[i][j]=m.get(i,j); return a; }

    /** Splitting field of a squarefree Q-polynomial as a tower collapsed by primitive elements, with all roots. */
    public static List<NumberFieldElement> splittingRoots(Polynomial p) {
        Polynomial q=p.monic(); if(!squarefree(q)) throw MathFailure.undefined("Splitting-field construction needs a squarefree polynomial");
        List<Polynomial> fs=mathematics.numbers.PolynomialFactorization.factor(q); Polynomial first=null; for(Polynomial f:fs) if(f.degree()>1&&(first==null||f.degree()>first.degree())) first=f;
        Field K=first==null?new Field(new Polynomial(Rational.ZERO,Rational.ONE)):new Field(first);
        List<NumberFieldElement> roots=new ArrayList<>(); if(first!=null) roots.add(K.generator());
        while(true) {
            List<NumberFieldElement> rem=lift(K,q); for(NumberFieldElement r:roots) rem=polyDivide(K,rem,Arrays.asList(r.negate(),K.constant(Rational.ONE))).get(0);
            if(rem.size()==1) return roots;
            if(rem.size()==2) { roots.add(monicK(K,rem).get(0).negate()); return roots; }
            List<List<NumberFieldElement>> fac=factorOver(K,rem); List<NumberFieldElement> pick=null; boolean progressed=false;
            for(List<NumberFieldElement> f:fac) { if(f.size()==2) { roots.add(f.get(0).negate()); progressed=true; } else if(pick==null||f.size()<pick.size()) pick=f; }
            if(progressed) continue;
            // adjoin a root of the smallest irreducible factor: K' = K[y]/(pick), primitive element y+s a
            NumberFieldElement[] ext=extendIrreducible(K,pick); Field K2=ext[0].field();
            List<NumberFieldElement> moved=new ArrayList<>(); for(NumberFieldElement r:roots) moved.add(image(r,ext[1]));
            moved.add(ext[0]); roots=moved; K=K2;
        }
    }
    /** Simple extension K(b), b a root of the irreducible K-polynomial f: returns [image of b, image of K's generator] in the new field. */
    public static NumberFieldElement[] extend(Field k,List<NumberFieldElement> f) {
        f=monicK(k,f); if(f.size()<3) throw MathFailure.undefined("Extension polynomial must have degree >=2");
        if((f.size()-1)*k.n>FACTOR_LIMIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Irreducibility over K is only decided for deg(f)[K:Q]<=24");
        if(factorOver(k,f).size()!=1) throw MathFailure.undefined("Polynomial is reducible over K; K[y]/(f) is not a field");
        return extendIrreducible(k,f);
    }
    static NumberFieldElement[] extendIrreducible(Field k,List<NumberFieldElement> f) {
        f=monicK(k,f); int d=f.size()-1,n=k.n,N=d*n; if(N>MATRIX_LIMIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Extension degree exceeds 24");
        // Q-linear operators on K[y]/(f): Y = mult by y, G = mult by the generator of K
        Rational[][] Y=new Rational[N][N],G=new Rational[N][N]; for(Rational[] r:Y) Arrays.fill(r,Rational.ZERO); for(Rational[] r:G) Arrays.fill(r,Rational.ZERO);
        RationalMatrix gm=k.generatorMatrix();
        for(int j=0;j<d;j++) for(int i=0;i<n;i++) { int col=j*n+i;
            for(int r=0;r<n;r++) G[j*n+r][col]=gm.get(r,i);
            if(j+1<d) Y[(j+1)*n+i][col]=Rational.ONE; else { NumberFieldElement gi=k.generator().pow(i); for(int t=0;t<d;t++) { RationalVector c=f.get(t).multiply(gi).negate().coordinates(); for(int r=0;r<n;r++) Y[t*n+r][col]=Y[t*n+r][col].add(c.get(r)); } } }
        RationalMatrix YM=new RationalMatrix(Y),GM=new RationalMatrix(G);
        for(int s=0;s<=12;s++) { RationalMatrix T=YM.add(GM.scale(Rational.of(s))); Polynomial chi=T.characteristicPolynomial(); if(!squarefree(chi)) continue;
            RationalVector w=ExactLinear.unit(N,0); List<RationalVector> basis=new ArrayList<>(); RationalVector cur=w; for(int i=0;i<N;i++) { basis.add(cur); cur=T.multiply(cur); }
            if(ExactLinear.rank(basis,N)!=N) continue;
            Field M=new Field(chi.monic(),false); // K[y]/(f) is a field (f irreducible over K) generated by T, so chi is its minimal polynomial
            return new NumberFieldElement[]{new NumberFieldElement(M,ExactLinear.coordinates(basis,YM.multiply(w),N)),new NumberFieldElement(M,ExactLinear.coordinates(basis,GM.multiply(w),N))};
        }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No primitive element y+s a with s<=12");
    }
    /** Image of x under the embedding sending the generator of x's field to g. */
    public static NumberFieldElement image(NumberFieldElement x,NumberFieldElement g) { NumberFieldElement r=g.field().constant(Rational.ZERO),p=g.field().constant(Rational.ONE); for(int i=0;i<x.field.n;i++) { r=r.add(p.scale(x.coordinates.get(i))); p=p.multiply(g); } return r; }
    /** Polynomial evaluation in K. */
    public static NumberFieldElement evaluate(Polynomial p,NumberFieldElement x) { NumberFieldElement r=x.field.constant(Rational.ZERO); for(int i=p.degree();i>=0;i--) r=r.multiply(x).add(x.field.constant(p.coefficient(i))); return r; }

    /** Exact Galois group of an irreducible polynomial of degree <=4 by resolvents: name and order. */
    public static String galoisGroup(Polynomial p) {
        Polynomial f=p.monic(); int d=f.degree();
        if(!mathematics.numbers.PolynomialFactorization.irreducible(f)) throw MathFailure.undefined("Galois group classification requires a proved irreducible polynomial");
        if(d==1) return "C1"; if(d==2) return "C2";
        Rational disc=discriminant(f); boolean sq=isSquare(disc);
        if(d==3) return sq?"C3":"S3";
        if(d!=4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Resolvent classification implemented for degree <=4");
        Rational a=f.coefficient(3),b=f.coefficient(2),c=f.coefficient(1),e=f.coefficient(0);
        // resolvent cubic with roots x1x2+x3x4 etc.: y^3 - b y^2 + (ac-4e) y - (a^2 e - 4be + c^2)
        Polynomial r=new Polynomial(a.multiply(a).multiply(e).subtract(Rational.of(4).multiply(b).multiply(e)).add(c.multiply(c)).negate(),a.multiply(c).subtract(Rational.of(4).multiply(e)),b.negate(),Rational.ONE);
        List<Rational> roots=distinct(r.rationalRoots());
        if(roots.isEmpty()) return sq?"A4":"S4";
        if(roots.size()==3) return "V4";
        Rational t=roots.get(0); // Kappe-Warren
        boolean split=splitsOver(new Polynomial(e,t.negate(),Rational.ONE),disc)&&splitsOver(new Polynomial(b.subtract(t),a,Rational.ONE),disc);
        return split?"C4":"D4";
    }
    static List<Rational> distinct(List<Rational> l) { return new ArrayList<>(new LinkedHashSet<>(l)); }
    static boolean splitsOver(Polynomial quad,Rational disc) { Rational D=quad.coefficient(1).multiply(quad.coefficient(1)).subtract(Rational.of(4).multiply(quad.coefficient(0))); return D.signum()==0||isSquare(D)||isSquare(D.multiply(disc)); }
    public static int galoisOrder(String g) { switch(g) { case "C1": return 1; case "C2": return 2; case "C3": return 3; case "S3": return 6; case "C4": return 4; case "V4": return 4; case "D4": return 8; case "A4": return 12; case "S4": return 24; default: throw MathFailure.undefined("Unknown group"); } }
    /** Discriminant of a monic polynomial as (-1)^{n(n-1)/2} Res(f,f'), computed from the Sylvester matrix. */
    public static Rational discriminant(Polynomial f) {
        f=f.monic(); int n=f.degree(); Polynomial g=f.derivative(); int m=g.degree(); int N=n+m; Rational[][] s=new Rational[N][N]; for(Rational[] r:s) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<m;i++) for(int j=0;j<=n;j++) s[i][i+j]=f.coefficient(n-j);
        for(int i=0;i<n;i++) for(int j=0;j<=m;j++) s[m+i][i+j]=g.coefficient(m-j);
        Rational res=new RationalMatrix(s).determinant(); return ((n*(n-1)/2)%2==0)?res:res.negate();
    }
    public static boolean isSquare(Rational q) { if(q.signum()<0) return false; if(q.signum()==0) return true; java.math.BigInteger a=q.numerator(),b=q.denominator(),ra=a.sqrt(),rb=b.sqrt(); return ra.multiply(ra).equals(a)&&rb.multiply(rb).equals(b); }
}
