package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of a finite-dimensional presented coalgebra / bialgebra / Hopf algebra over Q (dimension 1..16).
 * Presentation data (any subset that is structurally meaningful): multiplication m[k][i][j] with unit vector,
 * comultiplication Delta(e_k)=sum_{i,j} D[i][j][k] e_i tensor e_j with counit vector, antipode matrix S.
 * Every supplied axiom is checked exhaustively on bases before acceptance: associativity/unit, coassociativity/counit,
 * multiplicativity of Delta and epsilon (bialgebra), and m(S tensor id)Delta=u epsilon=m(id tensor S)Delta (Hopf).
 * Tensor products of presentations are computed (with factor bookkeeping); for A* tensor B the product is the
 * convolution product on Hom(A,B).  Work budget 5*10^7 elementary products per check.
 */
public final class FiniteHopfElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=16; static final long BUDGET=50_000_000L;
    public static final class Presentation implements Serializable {
        private static final long serialVersionUID=1L;
        final int d; final Rational[][][] m; final Rational[] unit; final Rational[][][] delta; final Rational[] counit; final Rational[][] antipode;
        final Presentation left,right; final Presentation dualOf;
        public Presentation(RationalTensor multiplication,RationalVector unit,RationalTensor comultiplication,RationalVector counit,RationalMatrix antipode) { this(dims(multiplication,comultiplication),arr3(multiplication),arr(unit),arr3(comultiplication),arr(counit),arr2(antipode),null,null,null); }
        Presentation(int d,Rational[][][] m,Rational[] unit,Rational[][][] delta,Rational[] counit,Rational[][] antipode,Presentation left,Presentation right,Presentation dualOf) {
            if(d<1||d>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hopf presentations support dimension 1..16");
            if((m==null)!=(unit==null)) throw MathFailure.invalid("Multiplication and unit must be supplied together");
            if((delta==null)!=(counit==null)) throw MathFailure.invalid("Comultiplication and counit must be supplied together");
            if(m==null&&delta==null) throw MathFailure.invalid("A presentation needs an algebra or a coalgebra structure");
            if(antipode!=null&&(m==null||delta==null)) throw MathFailure.invalid("An antipode requires a bialgebra");
            this.d=d; this.m=m; this.unit=unit; this.delta=delta; this.counit=counit; this.antipode=antipode; this.left=left; this.right=right; this.dualOf=dualOf;
            check(m,d,"multiplication"); check(delta,d,"comultiplication"); if(unit!=null&&unit.length!=d||counit!=null&&counit.length!=d) throw MathFailure.invalid("Unit/counit length mismatch");
            if(antipode!=null&&(antipode.length!=d||antipode[0].length!=d)) throw MathFailure.invalid("Antipode must be d x d");
            long[] work={0};
            if(m!=null) verifyAlgebra(work); if(delta!=null) verifyCoalgebra(work); if(m!=null&&delta!=null) verifyBialgebra(work); if(antipode!=null) verifyAntipode();
        }
        static int dims(RationalTensor a,RationalTensor b) { RationalTensor t=a!=null?a:b; if(t==null) throw MathFailure.invalid("No structure tensor supplied"); return t.shape().get(0); }
        static void check(Rational[][][] t,int d,String what) { if(t!=null&&(t.length!=d||t[0].length!=d||t[0][0].length!=d)) throw MathFailure.invalid("The "+what+" tensor must be d x d x d"); }
        static Rational[] arr(RationalVector v) { if(v==null) return null; Rational[] a=new Rational[v.dimension()]; for(int i=0;i<a.length;i++) a[i]=v.get(i); return a; }
        static Rational[][] arr2(RationalMatrix v) { if(v==null) return null; Rational[][] a=new Rational[v.rows()][v.columns()]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) a[i][j]=v.get(i,j); return a; }
        static Rational[][][] arr3(RationalTensor t) { if(t==null) return null; List<Integer> s=t.shape(); if(s.size()!=3) throw MathFailure.invalid("Structure tensors have order 3"); Rational[][][] a=new Rational[s.get(0)][s.get(1)][s.get(2)]; for(int i=0;i<s.get(0);i++) for(int j=0;j<s.get(1);j++) for(int k=0;k<s.get(2);k++) a[i][j][k]=t.get(i,j,k); return a; }
        static void spend(long[] w,long n) { w[0]+=n; if(w[0]>BUDGET) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hopf axiom verification exceeded its work budget"); }
        public int dimension() { return d; }
        public boolean hasAlgebra() { return m!=null; } public boolean hasCoalgebra() { return delta!=null; } public boolean hasAntipode() { return antipode!=null; }
        Rational[] mult(Rational[] a,Rational[] b) { Rational[] o=ExactLinear.zeros(d); for(int i=0;i<d;i++) if(a[i].signum()!=0) for(int j=0;j<d;j++) if(b[j].signum()!=0) { Rational c=a[i].multiply(b[j]); for(int k=0;k<d;k++) if(m[k][i][j].signum()!=0) o[k]=o[k].add(c.multiply(m[k][i][j])); } return o; }
        /** Delta(a) as d x d coefficient array. */
        Rational[][] comult(Rational[] a) { Rational[][] o=new Rational[d][d]; for(Rational[] r:o) Arrays.fill(r,Rational.ZERO); for(int k=0;k<d;k++) if(a[k].signum()!=0) for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(delta[i][j][k].signum()!=0) o[i][j]=o[i][j].add(a[k].multiply(delta[i][j][k])); return o; }
        Rational[] e(int i) { Rational[] v=ExactLinear.zeros(d); v[i]=Rational.ONE; return v; }
        Rational eps(Rational[] a) { Rational s=Rational.ZERO; for(int i=0;i<d;i++) s=s.add(a[i].multiply(counit[i])); return s; }
        Rational[] S(Rational[] a) { Rational[] o=ExactLinear.zeros(d); for(int i=0;i<d;i++) for(int j=0;j<d;j++) o[i]=o[i].add(antipode[i][j].multiply(a[j])); return o; }
        void verifyAlgebra(long[] w) {
            for(int i=0;i<d;i++) { if(!Arrays.equals(mult(unit,e(i)),e(i))||!Arrays.equals(mult(e(i),unit),e(i))) throw MathFailure.invalid("Unit law fails"); }
            for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Rational[] ab=mult(e(a),e(b)); for(int c=0;c<d;c++) { spend(w,2L*d*d); if(!Arrays.equals(mult(ab,e(c)),mult(e(a),mult(e(b),e(c))))) throw MathFailure.invalid("Multiplication is not associative"); } }
        }
        void verifyCoalgebra(long[] w) {
            for(int k=0;k<d;k++) {
                Rational[][] D=comult(e(k));
                // (Delta tensor id)Delta and (id tensor Delta)Delta as d^3 arrays
                Rational[][][] L=zero3(),R=zero3();
                for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(D[i][j].signum()!=0) { spend(w,(long)d*d*d); Rational[][] Di=comult(e(i)),Dj=comult(e(j));
                    for(int p=0;p<d;p++) for(int q=0;q<d;q++) { if(Di[p][q].signum()!=0) L[p][q][j]=L[p][q][j].add(D[i][j].multiply(Di[p][q])); if(Dj[p][q].signum()!=0) R[i][p][q]=R[i][p][q].add(D[i][j].multiply(Dj[p][q])); } }
                if(!Arrays.deepEquals(L,R)) throw MathFailure.invalid("Comultiplication is not coassociative");
                Rational[] l=ExactLinear.zeros(d),r=ExactLinear.zeros(d);
                for(int i=0;i<d;i++) for(int j=0;j<d;j++) { l[j]=l[j].add(counit[i].multiply(D[i][j])); r[i]=r[i].add(D[i][j].multiply(counit[j])); }
                if(!Arrays.equals(l,e(k))||!Arrays.equals(r,e(k))) throw MathFailure.invalid("Counit law fails");
            }
        }
        Rational[][][] zero3() { Rational[][][] t=new Rational[d][d][d]; for(Rational[][] a:t) for(Rational[] b:a) Arrays.fill(b,Rational.ZERO); return t; }
        Rational[][] tensorMult(Rational[][] x,Rational[][] y,long[] w) { Rational[][] o=new Rational[d][d]; for(Rational[] r:o) Arrays.fill(r,Rational.ZERO);
            for(int p=0;p<d;p++) for(int q=0;q<d;q++) if(x[p][q].signum()!=0) for(int r=0;r<d;r++) for(int s=0;s<d;s++) if(y[r][s].signum()!=0) { spend(w,(long)d*d); Rational c=x[p][q].multiply(y[r][s]); for(int a=0;a<d;a++) if(m[a][p][r].signum()!=0) for(int b=0;b<d;b++) if(m[b][q][s].signum()!=0) o[a][b]=o[a][b].add(c.multiply(m[a][p][r]).multiply(m[b][q][s])); }
            return o; }
        void verifyBialgebra(long[] w) {
            Rational[][] du=comult(unit); for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(!du[i][j].equals(unit[i].multiply(unit[j]))) throw MathFailure.invalid("Delta(1) is not 1 tensor 1");
            if(!eps(unit).equals(Rational.ONE)) throw MathFailure.invalid("epsilon(1) is not 1");
            for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Rational[] ab=mult(e(a),e(b));
                if(!eps(ab).equals(eps(e(a)).multiply(eps(e(b))))) throw MathFailure.invalid("Counit is not multiplicative");
                if(!Arrays.deepEquals(comult(ab),tensorMult(comult(e(a)),comult(e(b)),w))) throw MathFailure.invalid("Comultiplication is not multiplicative at ("+a+","+b+")"); }
        }
        void verifyAntipode() {
            for(int k=0;k<d;k++) { Rational[][] D=comult(e(k)); Rational[] l=ExactLinear.zeros(d),r=ExactLinear.zeros(d);
                for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(D[i][j].signum()!=0) { Rational[] x=mult(S(e(i)),e(j)),y=mult(e(i),S(e(j))); for(int t=0;t<d;t++) { l[t]=l[t].add(D[i][j].multiply(x[t])); r[t]=r[t].add(D[i][j].multiply(y[t])); } }
                Rational[] target=new Rational[d]; for(int t=0;t<d;t++) target[t]=unit[t].multiply(counit[k]);
                if(!Arrays.equals(l,target)||!Arrays.equals(r,target)) throw MathFailure.invalid("Antipode axiom fails on basis vector "+k); }
        }
        public FiniteHopfElement basis(int i) { if(i<0||i>=d) throw MathFailure.undefined("Basis index out of range"); return new FiniteHopfElement(this,new RationalVector(e(i))); }
        public RationalVector unitVector() { return unit==null?null:new RationalVector(unit.clone()); }
        public RationalVector counitVector() { return counit==null?null:new RationalVector(counit.clone()); }
        public RationalMatrix antipodeMatrix() { return antipode==null?null:new RationalMatrix(antipode); }
        public RationalTensor multiplicationTensor() { return m==null?null:tensor(m); }
        public RationalTensor comultiplicationTensor() { return delta==null?null:tensor(delta); }
        static RationalTensor tensor(Rational[][][] t) { int a=t.length,b=t[0].length,c=t[0][0].length; Rational[] e=new Rational[a*b*c]; for(int i=0;i<a;i++) for(int j=0;j<b;j++) for(int k=0;k<c;k++) e[(i*b+j)*c+k]=t[i][j][k]; return new RationalTensor(new int[]{a,b,c},e); }
        /** Linear dual: algebra from the coalgebra and conversely, S transposed. */
        public Presentation dual() {
            Rational[][][] dm=null,dd=null; if(delta!=null) { dm=zero3(); for(int i=0;i<d;i++) for(int j=0;j<d;j++) for(int k=0;k<d;k++) dm[k][i][j]=delta[i][j][k]; }
            if(m!=null) { dd=zero3(); for(int i=0;i<d;i++) for(int j=0;j<d;j++) for(int k=0;k<d;k++) dd[i][j][k]=m[k][i][j]; }
            Rational[][] s=null; if(antipode!=null) { s=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) s[i][j]=antipode[j][i]; }
            return new Presentation(d,dm,counit==null?null:counit.clone(),dd,unit==null?null:unit.clone(),s,null,null,this);
        }
        /** Tensor product presentation with basis e_i tensor f_j at index i*dB+j (factor-wise structure). */
        public Presentation tensor(Presentation b) {
            int n=d*b.d; if(n>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Tensor presentation exceeds dimension 16");
            Rational[][][] tm=null,td=null; Rational[] tu=null,tc=null; Rational[][] ts=null;
            if(m!=null&&b.m!=null) { tm=new Rational[n][n][n]; tu=new Rational[n];
                for(int i=0;i<d;i++) for(int j=0;j<b.d;j++) { tu[i*b.d+j]=unit[i].multiply(b.unit[j]);
                    for(int p=0;p<d;p++) for(int q=0;q<b.d;q++) for(int r=0;r<d;r++) for(int s=0;s<b.d;s++) tm[r*b.d+s][i*b.d+j][p*b.d+q]=m[r][i][p].multiply(b.m[s][j][q]); } }
            if(delta!=null&&b.delta!=null) { td=new Rational[n][n][n]; tc=new Rational[n];
                for(int i=0;i<d;i++) for(int j=0;j<b.d;j++) { tc[i*b.d+j]=counit[i].multiply(b.counit[j]);
                    for(int p=0;p<d;p++) for(int q=0;q<b.d;q++) for(int r=0;r<d;r++) for(int s=0;s<b.d;s++) td[p*b.d+q][r*b.d+s][i*b.d+j]=delta[p][r][i].multiply(b.delta[q][s][j]); } }
            if(tm!=null&&td!=null&&antipode!=null&&b.antipode!=null) { ts=new Rational[n][n]; for(int i=0;i<d;i++) for(int j=0;j<b.d;j++) for(int p=0;p<d;p++) for(int q=0;q<b.d;q++) ts[i*b.d+j][p*b.d+q]=antipode[i][p].multiply(b.antipode[j][q]); }
            if(tm==null&&td==null) throw MathFailure.undefined("Factors share neither an algebra nor a coalgebra structure");
            return new Presentation(n,tm,tu,td,tc,ts,this,b,null);
        }
        public Presentation withoutAntipode() { return new Presentation(d,m,unit,delta,counit,null,left,right,dualOf); }
        public Presentation coalgebraPart() { if(delta==null) throw MathFailure.undefined("No coalgebra structure"); return new Presentation(d,null,null,delta,counit,null,null,null,null); }
        public Presentation algebraPart() { if(m==null) throw MathFailure.undefined("No algebra structure"); return new Presentation(d,m,unit,null,null,null,null,null,null); }
        @Override public boolean equals(Object o) { if(!(o instanceof Presentation)) return false; Presentation p=(Presentation)o; return d==p.d&&Arrays.deepEquals(m,p.m)&&Arrays.equals(unit,p.unit)&&Arrays.deepEquals(delta,p.delta)&&Arrays.equals(counit,p.counit)&&Arrays.deepEquals(antipode,p.antipode); }
        @Override public int hashCode() { return Objects.hash(d,Arrays.deepHashCode(m),Arrays.deepHashCode(delta),Arrays.deepHashCode(antipode)); }
        @Override public String toString() { return (antipode!=null?"Hopf":m!=null&&delta!=null?"Bialgebra":delta!=null?"Coalgebra":"Algebra")+"(Q,dim="+d+")"; }
    }
    private final Presentation presentation; private final RationalVector coordinates;
    public FiniteHopfElement(Presentation presentation,RationalVector coordinates) { this.presentation=Objects.requireNonNull(presentation); this.coordinates=Objects.requireNonNull(coordinates); if(coordinates.dimension()!=presentation.d) throw MathFailure.invalid("Coordinate dimension mismatch"); }
    public Presentation presentation() { return presentation; }
    public RationalVector coordinates() { return coordinates; }
    Rational[] a() { return Presentation.arr(coordinates); }
    FiniteHopfElement of(Rational[] v) { return new FiniteHopfElement(presentation,new RationalVector(v)); }
    private void same(FiniteHopfElement b) { if(!presentation.equals(b.presentation)) throw MathFailure.undefined("Elements of different presentations"); }
    public FiniteHopfElement add(FiniteHopfElement b) { same(b); return new FiniteHopfElement(presentation,coordinates.add(b.coordinates)); }
    public FiniteHopfElement scale(Rational r) { return new FiniteHopfElement(presentation,coordinates.scale(r)); }
    public FiniteHopfElement multiply(FiniteHopfElement b) { same(b); if(presentation.m==null) throw MathFailure.undefined("Coalgebra presentation has no multiplication"); return of(presentation.mult(a(),b.a())); }
    public RationalMatrix coproduct() { if(presentation.delta==null) throw MathFailure.undefined("No comultiplication"); return new RationalMatrix(presentation.comult(a())); }
    public Rational counit() { if(presentation.counit==null) throw MathFailure.undefined("No counit"); return presentation.eps(a()); }
    public FiniteHopfElement antipode() { if(presentation.antipode==null) throw MathFailure.undefined("No antipode"); return of(presentation.S(a())); }
    public FiniteHopfElement tensor(FiniteHopfElement b) { Presentation t=presentation.tensor(b.presentation); Rational[] v=new Rational[t.d]; for(int i=0;i<presentation.d;i++) for(int j=0;j<b.presentation.d;j++) v[i*b.presentation.d+j]=coordinates.get(i).multiply(b.coordinates.get(j)); return new FiniteHopfElement(t,new RationalVector(v)); }
    /** Same coordinates read in the dual basis of the dual presentation. */
    public FiniteHopfElement dual() { return new FiniteHopfElement(presentation.dual(),coordinates); }
    /** Primitive elements Delta x = x tensor 1 + 1 tensor x (bialgebra). */
    public List<FiniteHopfElement> primitives() {
        Presentation p=presentation; if(p.m==null||p.delta==null) throw MathFailure.undefined("Primitive elements need a bialgebra"); int d=p.d; Rational[][] eq=new Rational[d*d][d];
        for(int k=0;k<d;k++) { Rational[][] D=p.comult(p.e(k)); for(int i=0;i<d;i++) for(int j=0;j<d;j++) eq[i*d+j][k]=D[i][j].subtract(i==k?p.unit[j]:Rational.ZERO).subtract(j==k?p.unit[i]:Rational.ZERO); }
        List<FiniteHopfElement> out=new ArrayList<>(); for(RationalVector v:ExactLinear.nullspace(eq,d)) out.add(new FiniteHopfElement(p,v)); return out;
    }
    /** Left integrals: x Lambda = epsilon(x) Lambda for all x. */
    public List<FiniteHopfElement> leftIntegrals() {
        Presentation p=presentation; if(p.m==null||p.counit==null) throw MathFailure.undefined("Integrals need multiplication and counit"); int d=p.d; Rational[][] eq=new Rational[d*d][d];
        for(int x=0;x<d;x++) for(int k=0;k<d;k++) { Rational[] r=p.mult(p.e(x),p.e(k)); for(int o=0;o<d;o++) eq[x*d+o][k]=r[o].subtract(o==k?p.counit[x]:Rational.ZERO); }
        List<FiniteHopfElement> out=new ArrayList<>(); for(RationalVector v:ExactLinear.nullspace(eq,d)) out.add(new FiniteHopfElement(p,v)); return out;
    }
    /** Larson-Sweedler/Maschke: a finite-dimensional Hopf algebra is semisimple iff epsilon(Lambda)!=0 for a left integral. */
    public boolean semisimple() { if(presentation.antipode==null) throw MathFailure.undefined("Maschke criterion requires a Hopf algebra"); List<FiniteHopfElement> l=leftIntegrals(); if(l.size()!=1) throw MathFailure.invalid("Integral space is not one-dimensional"); return l.get(0).counit().signum()!=0; }
    /** Smallest subcoalgebra containing the vector: span of (f tensor id tensor g) Delta^2(c) (fundamental theorem). */
    public List<RationalVector> subcoalgebraGenerated() { return subcoalgebra(Collections.singletonList(coordinates)); }
    List<RationalVector> subcoalgebra(List<RationalVector> vs) {
        Presentation p=presentation; if(p.delta==null) throw MathFailure.undefined("No comultiplication"); int d=p.d; List<RationalVector> out=new ArrayList<>();
        for(RationalVector v:vs) { Rational[][] D=p.comult(Presentation.arr(v));
            for(int f=0;f<d;f++) for(int g=0;g<d;g++) { Rational[] mid=ExactLinear.zeros(d); for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(D[i][j].signum()!=0) { Rational[][] Di=p.comult(p.e(i)); for(int q=0;q<d;q++) if(Di[f][q].signum()!=0&&j==g) mid[q]=mid[q].add(D[i][j].multiply(Di[f][q])); } out.add(new RationalVector(mid)); } }
        return ExactLinear.basis(out,d);
    }
    /** Smallest sub-Hopf algebra (subalgebra + subcoalgebra + S-stable) containing this element. */
    public List<RationalVector> subHopfGenerated() {
        Presentation p=presentation; if(p.antipode==null) throw MathFailure.undefined("Sub-Hopf closure needs a Hopf algebra"); int d=p.d;
        List<RationalVector> cur=new ArrayList<>(); cur.add(new RationalVector(p.unit)); cur.add(coordinates); cur=ExactLinear.basis(cur,d);
        while(true) { List<RationalVector> nx=new ArrayList<>(cur); nx.addAll(subcoalgebra(cur)); for(RationalVector x:cur) { nx.add(new RationalVector(p.S(Presentation.arr(x)))); for(RationalVector y:cur) nx.add(new RationalVector(p.mult(Presentation.arr(x),Presentation.arr(y)))); }
            nx=ExactLinear.basis(nx,d); if(nx.size()==cur.size()) return cur; cur=nx; }
    }
    /** Hopf ideal test for the span of the matrix columns: two-sided ideal, coideal, epsilon(I)=0, S(I) in I. */
    public boolean isHopfIdeal(List<RationalVector> ideal) {
        Presentation p=presentation; int d=p.d; if(p.antipode==null) throw MathFailure.undefined("Hopf ideals need a Hopf algebra");
        for(RationalVector v:ideal) { Rational[] x=Presentation.arr(v); if(p.eps(x).signum()!=0) return false; if(!ExactLinear.inSpan(ideal,new RationalVector(p.S(x)),d)) return false;
            for(int i=0;i<d;i++) { if(!ExactLinear.inSpan(ideal,new RationalVector(p.mult(p.e(i),x)),d)||!ExactLinear.inSpan(ideal,new RationalVector(p.mult(x,p.e(i))),d)) return false; } }
        return isCoideal(ideal);
    }
    boolean isCoideal(List<RationalVector> ideal) {
        Presentation p=presentation; int d=p.d; List<RationalVector> base=ExactLinear.basis(ideal,d); List<RationalVector> full=ExactLinear.extendBasis(base,d); int k=base.size();
        RationalMatrix inv=ExactLinear.columns(full,d).inverse();
        for(RationalVector v:base) { Rational[][] D=p.comult(Presentation.arr(v)); // coefficients in the adapted basis must vanish on (complement x complement)
            Rational[][] C=new Rational[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Rational s=Rational.ZERO; for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(D[i][j].signum()!=0) s=s.add(inv.get(a,i).multiply(D[i][j]).multiply(inv.get(b,j))); C[a][b]=s; }
            for(int a=k;a<d;a++) for(int b=k;b<d;b++) if(C[a][b].signum()!=0) return false; }
        return true;
    }
    /** Quotient Hopf algebra H/I (I a checked Hopf ideal); the image of this element in it. */
    public FiniteHopfElement quotient(List<RationalVector> ideal) {
        if(!isHopfIdeal(ideal)) throw MathFailure.undefined("Subspace is not a Hopf ideal");
        Presentation p=presentation; int d=p.d; List<RationalVector> base=ExactLinear.basis(ideal,d),full=ExactLinear.extendBasis(base,d); int k=base.size(),q=d-k; if(q==0) throw MathFailure.undefined("Quotient by the whole algebra is zero");
        RationalMatrix inv=ExactLinear.columns(full,d).inverse(); Rational[][][] qm=new Rational[q][q][q],qd=new Rational[q][q][q]; Rational[] qu=new Rational[q],qc=new Rational[q]; Rational[][] qs=new Rational[q][q];
        RationalVector uu=inv.multiply(new RationalVector(p.unit)); for(int a=0;a<q;a++) { qu[a]=uu.get(k+a); qc[a]=p.eps(Presentation.arr(full.get(k+a))); }
        for(int a=0;a<q;a++) { Rational[] xa=Presentation.arr(full.get(k+a));
            RationalVector s=inv.multiply(new RationalVector(p.S(xa))); for(int o=0;o<q;o++) qs[o][a]=s.get(k+o);
            Rational[][] D=p.comult(xa); for(int o1=0;o1<q;o1++) for(int o2=0;o2<q;o2++) { Rational t=Rational.ZERO; for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(D[i][j].signum()!=0) t=t.add(inv.get(k+o1,i).multiply(D[i][j]).multiply(inv.get(k+o2,j))); qd[o1][o2][a]=t; }
            for(int b=0;b<q;b++) { RationalVector pr=inv.multiply(new RationalVector(p.mult(xa,Presentation.arr(full.get(k+b))))); for(int o=0;o<q;o++) qm[o][a][b]=pr.get(k+o); } }
        Presentation qp=new Presentation(q,qm,qu,qd,qc,qs,null,null,null); RationalVector c=inv.multiply(coordinates); Rational[] v=new Rational[q]; for(int a=0;a<q;a++) v[a]=c.get(k+a);
        return new FiniteHopfElement(qp,new RationalVector(v));
    }
    /** Smallest k<=64 with S^k=id, or 0 when none is found within that bound. */
    public int antipodeOrder() { Presentation p=presentation; if(p.antipode==null) throw MathFailure.undefined("No antipode"); RationalMatrix S=new RationalMatrix(p.antipode),P=S; for(int k=1;k<=64;k++) { if(P.equals(RationalMatrix.identity(p.d))) return k; P=P.multiply(S); } return 0; }
    /** Quasitriangularity of R=sum r_ij e_i tensor e_j: Delta^op(x)R=R Delta(x), (Delta tensor id)R=R13R23, (id tensor Delta)R=R13R12; also invertibility. */
    public boolean quasitriangular(RationalMatrix r) {
        Presentation p=presentation; int d=p.d; if(p.m==null||p.delta==null) throw MathFailure.undefined("Quasitriangularity needs a bialgebra"); long[] w={0};
        Rational[][] R=Presentation.arr2(r); if(R.length!=d||R[0].length!=d) throw MathFailure.invalid("R must be d x d");
        for(int x=0;x<d;x++) { Rational[][] D=p.comult(p.e(x)),Dop=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) Dop[i][j]=D[j][i]; if(!Arrays.deepEquals(p.tensorMult(Dop,R,w),p.tensorMult(R,D,w))) return false; }
        // (Delta tensor id)R vs R13 R23 in A^{tensor 3} coefficient arrays
        Rational[][][] L=p.zero3(),M=p.zero3(),L2=p.zero3(),M2=p.zero3();
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(R[i][j].signum()!=0) { Rational[][] Di=p.comult(p.e(i)),Dj=p.comult(p.e(j)); for(int a=0;a<d;a++) for(int b=0;b<d;b++) { if(Di[a][b].signum()!=0) L[a][b][j]=L[a][b][j].add(R[i][j].multiply(Di[a][b])); if(Dj[a][b].signum()!=0) L2[i][a][b]=L2[i][a][b].add(R[i][j].multiply(Dj[a][b])); } }
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(R[i][j].signum()!=0) for(int k=0;k<d;k++) for(int l=0;l<d;l++) if(R[k][l].signum()!=0) { Rational c=R[i][j].multiply(R[k][l]); Rational[] jl=p.mult(p.e(j),p.e(l)),ik=p.mult(p.e(i),p.e(k));
            // R13 R23 = sum r_ij r_kl e_i tensor e_k tensor e_j e_l ; R13 R12 = sum r_ij r_kl e_i e_k tensor e_l tensor e_j
            for(int t=0;t<d;t++) { if(jl[t].signum()!=0) M[i][k][t]=M[i][k][t].add(c.multiply(jl[t])); if(ik[t].signum()!=0) M2[t][l][j]=M2[t][l][j].add(c.multiply(ik[t])); } }
        if(!Arrays.deepEquals(L,M)||!Arrays.deepEquals(L2,M2)) return false;
        return invertible(R,w);
    }
    private boolean invertible(Rational[][] R,long[] w) { Presentation p=presentation; int d=p.d; // left multiplication by R on A tensor A is invertible
        Rational[][] big=new Rational[d*d][d*d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Rational[][] y=new Rational[d][d]; for(Rational[] row:y) Arrays.fill(row,Rational.ZERO); y[a][b]=Rational.ONE; Rational[][] o=p.tensorMult(R,y,w); for(int i=0;i<d;i++) for(int j=0;j<d;j++) big[i*d+j][a*d+b]=o[i][j]; }
        return new RationalMatrix(big).rank()==d*d; }
    /** For an element of A* tensor B: its d_B x d_A matrix as a linear map A->B. */
    public RationalMatrix asLinearMap() { Presentation p=presentation; if(p.left==null||p.left.dualOf==null) throw MathFailure.undefined("Element is not in a presentation A* tensor B"); int dA=p.left.d,dB=p.right.d; Rational[][] f=new Rational[dB][dA]; for(int a=0;a<dA;a++) for(int b=0;b<dB;b++) f[b][a]=coordinates.get(a*dB+b); return new RationalMatrix(f); }
    /** Checks that the linear map encoded in A* tensor B is a morphism of all structures present in both A and B. */
    public boolean isMorphism() {
        RationalMatrix F=asLinearMap(); Presentation A=presentation.left.dualOf,B=presentation.right; int dA=A.d,dB=B.d; long[] w={0};
        if(A.m!=null&&B.m!=null) { if(!F.multiply(new RationalVector(A.unit)).equals(new RationalVector(B.unit))) return false;
            for(int i=0;i<dA;i++) for(int j=0;j<dA;j++) if(!F.multiply(new RationalVector(A.mult(A.e(i),A.e(j)))).equals(new RationalVector(B.mult(Presentation.arr(F.column(i)),Presentation.arr(F.column(j)))))) return false; }
        if(A.delta!=null&&B.delta!=null) { for(int k=0;k<dA;k++) { Rational[][] D=A.comult(A.e(k)); Rational[][] img=new Rational[dB][dB]; for(Rational[] r:img) Arrays.fill(r,Rational.ZERO);
                for(int i=0;i<dA;i++) for(int j=0;j<dA;j++) if(D[i][j].signum()!=0) for(int a=0;a<dB;a++) for(int b=0;b<dB;b++) img[a][b]=img[a][b].add(D[i][j].multiply(F.get(a,i)).multiply(F.get(b,j)));
                if(!Arrays.deepEquals(img,B.comult(Presentation.arr(F.column(k))))) return false; if(!B.eps(Presentation.arr(F.column(k))).equals(A.counit[k])) return false; } }
        if(A.antipode!=null&&B.antipode!=null) if(!F.multiply(new RationalMatrix(A.antipode)).equals(new RationalMatrix(B.antipode).multiply(F))) return false;
        return true;
    }
    /** Identity map of A as an element of A* tensor A (convolution inverse of id is the antipode). */
    public static FiniteHopfElement identityMap(Presentation a) { Presentation t=a.dual().tensor(a); Rational[] v=ExactLinear.zeros(t.d); for(int i=0;i<a.d;i++) v[i*a.d+i]=Rational.ONE; return new FiniteHopfElement(t,new RationalVector(v)); }
    /** Truncated tensor coalgebra T^{<=N}(Q^k) with deconcatenation (an honest finite subcoalgebra of T^c(V)). */
    public static Presentation tensorCoalgebra(int k,int N) {
        List<int[]> words=new ArrayList<>(); words.add(new int[0]); int start=0;
        for(int len=1;len<=N;len++) { int end=words.size(); for(int w=start;w<end;w++) if(words.get(w).length==len-1) for(int x=0;x<k;x++) { int[] nw=Arrays.copyOf(words.get(w),len); nw[len-1]=x; words.add(nw); } start=end; }
        int d=words.size(); if(k<1||N<0||d>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Truncated tensor coalgebra must have dimension<=16");
        Map<String,Integer> index=new HashMap<>(); for(int i=0;i<d;i++) index.put(Arrays.toString(words.get(i)),i);
        Rational[][][] D=new Rational[d][d][d]; for(Rational[][] a:D) for(Rational[] b:a) Arrays.fill(b,Rational.ZERO); Rational[] c=ExactLinear.zeros(d); c[0]=Rational.ONE;
        for(int w=0;w<d;w++) { int[] word=words.get(w); for(int cut=0;cut<=word.length;cut++) D[index.get(Arrays.toString(Arrays.copyOfRange(word,0,cut)))][index.get(Arrays.toString(Arrays.copyOfRange(word,cut,word.length)))][w]=Rational.ONE; }
        return new Presentation(d,null,null,D,c,null,null,null,null);
    }
    public static Presentation fromGroup(FiniteGroupHopf g) {
        int d=g.dimension(); if(d>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Group Hopf bridge supports dimension<=16");
        Rational[][][] m=new Rational[d][d][d],D=new Rational[d][d][d]; Rational[] u=Presentation.arr(g.unit().coefficients()),c=new Rational[d]; Rational[][] S=new Rational[d][d];
        for(int i=0;i<d;i++) { FiniteGroupHopf b=g.basis(i); c[i]=b.counit(); RationalVector s=b.antipode().coefficients(); RationalTensor cp=b.coproduct();
            for(int k=0;k<d;k++) S[k][i]=s.get(k); for(int p=0;p<d;p++) for(int q=0;q<d;q++) D[p][q][i]=cp.get(p,q);
            for(int j=0;j<d;j++) { RationalVector pr=b.multiply(g.basis(j)).coefficients(); for(int k=0;k<d;k++) m[k][i][j]=pr.get(k); } }
        return new Presentation(d,m,u,D,c,S,null,null,null);
    }
    public static Presentation fromSweedler() {
        int d=4; Rational[][][] m=new Rational[d][d][d],D=new Rational[d][d][d]; Rational[] u=Presentation.arr(SweedlerHopfElement.basis(0).coefficients()),c=new Rational[d]; Rational[][] S=new Rational[d][d];
        for(int i=0;i<d;i++) { SweedlerHopfElement b=SweedlerHopfElement.basis(i); c[i]=b.counit(); RationalVector s=b.antipode().coefficients(); RationalTensor cp=b.coproduct();
            for(int k=0;k<d;k++) S[k][i]=s.get(k); for(int p=0;p<d;p++) for(int q=0;q<d;q++) D[p][q][i]=cp.get(p,q);
            for(int j=0;j<d;j++) { RationalVector pr=b.multiply(SweedlerHopfElement.basis(j)).coefficients(); for(int k=0;k<d;k++) m[k][i][j]=pr.get(k); } }
        return new Presentation(d,m,u,D,c,S,null,null,null);
    }
    @Override public boolean equals(Object o) { return o instanceof FiniteHopfElement&&presentation.equals(((FiniteHopfElement)o).presentation)&&coordinates.equals(((FiniteHopfElement)o).coordinates); }
    @Override public int hashCode() { return Objects.hash(presentation,coordinates); }
    @Override public String toString() { return presentation+coordinates.toString(); }
}
