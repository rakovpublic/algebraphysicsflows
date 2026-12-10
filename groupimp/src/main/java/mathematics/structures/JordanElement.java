package mathematics.structures;

import mathematics.calculus.Polynomial;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of a finite-dimensional Jordan algebra over Q given by structure constants c[k][i][j] (e_i o e_j = sum_k c e_k).
 * Commutativity and the fully linearised Jordan identity are checked exhaustively on basis quadruples (equivalent to the
 * Jordan identity in characteristic 0).  Provides special algebras A^+, spin factors, symmetric matrices H_n(Q), the
 * quadratic representation, triple products, minimal polynomials, Peirce decompositions, derivations and the trace-form
 * semisimplicity criterion (char 0: semisimple iff tr L_{x o y} is nondegenerate).
 */
public final class JordanElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=16;
    public static final class Structure implements Serializable {
        private static final long serialVersionUID=1L;
        final int n; final Rational[][][] c;
        public Structure(RationalTensor t) {
            List<Integer> s=t.shape(); if(s.size()!=3||!s.get(0).equals(s.get(1))||!s.get(1).equals(s.get(2))||s.get(0)<1) throw MathFailure.invalid("Jordan constants need shape [n,n,n] (out,left,right)");
            n=s.get(0); if(n>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Jordan algebras support dimension<=16");
            c=new Rational[n][n][n]; for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[k][i][j]=t.get(k,i,j);
            for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!c[k][i][j].equals(c[k][j][i])) throw MathFailure.invalid("Jordan product must be commutative");
            for(int a=0;a<n;a++) for(int b=a;b<n;b++) for(int cc=b;cc<n;cc++) for(int y=0;y<n;y++) {
                RationalVector ea=e(a),eb=e(b),ec=e(cc),ey=e(y);
                RationalVector lhs=mul(mul(mul(ea,eb),ey),ec).add(mul(mul(mul(eb,ec),ey),ea)).add(mul(mul(mul(ec,ea),ey),eb));
                RationalVector rhs=mul(mul(ea,eb),mul(ey,ec)).add(mul(mul(eb,ec),mul(ey,ea))).add(mul(mul(ec,ea),mul(ey,eb)));
                if(!lhs.equals(rhs)) throw MathFailure.invalid("Linearised Jordan identity fails on basis ("+a+","+b+","+cc+";"+y+")"); }
        }
        public int dimension() { return n; }
        RationalVector e(int i) { return ExactLinear.unit(n,i); }
        RationalVector mul(RationalVector x,RationalVector y) { Rational[] o=ExactLinear.zeros(n); for(int i=0;i<n;i++) { if(x.get(i).signum()==0) continue; for(int j=0;j<n;j++) { if(y.get(j).signum()==0) continue; Rational p=x.get(i).multiply(y.get(j)); for(int k=0;k<n;k++) if(c[k][i][j].signum()!=0) o[k]=o[k].add(p.multiply(c[k][i][j])); } } return new RationalVector(o); }
        public JordanElement basis(int i) { if(i<0||i>=n) throw MathFailure.undefined("Basis index out of range"); return new JordanElement(this,e(i)); }
        public RationalTensor tensor() { Rational[] v=new Rational[n*n*n]; for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) v[(k*n+i)*n+j]=c[k][i][j]; return new RationalTensor(new int[]{n,n,n},v); }
        /** Unit element if one exists (solves e o x = x for all basis x), else null. */
        public RationalVector unit() { int N=n*n; Rational[][] a=new Rational[N][n+1];
            for(int j=0;j<n;j++) for(int k=0;k<n;k++) { for(int i=0;i<n;i++) a[j*n+k][i]=c[k][i][j]; a[j*n+k][n]=(j==k?Rational.ONE:Rational.ZERO).negate(); }
            List<RationalVector> ker=ExactLinear.nullspace(a,n+1); for(RationalVector v:ker) if(v.get(n).signum()!=0) { Rational[] u=new Rational[n]; for(int i=0;i<n;i++) u[i]=v.get(i).divide(v.get(n)); RationalVector cand=new RationalVector(u); boolean ok=true; for(int j=0;j<n&&ok;j++) ok=mul(cand,e(j)).equals(e(j)); if(ok) return cand; }
            return null; }
        public RationalMatrix left(RationalVector x) { Rational[][] m=new Rational[n][n]; for(int j=0;j<n;j++) { RationalVector col=mul(x,e(j)); for(int i=0;i<n;i++) m[i][j]=col.get(i); } return new RationalMatrix(m); }
        /** Gram matrix of the trace form tr L_{e_i o e_j}. */
        public RationalMatrix traceForm() { Rational[][] g=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { RationalMatrix l=left(mul(e(i),e(j))); Rational t=Rational.ZERO; for(int k=0;k<n;k++) t=t.add(l.get(k,k)); g[i][j]=t; } return new RationalMatrix(g); }
        public boolean semisimple() { return traceForm().determinant().signum()!=0; }
        public int traceRadicalDimension() { return n-traceForm().rank(); }
        /** Dimension of Der(J) (exact kernel of D(xy)=D(x)y+xD(y)). */
        public int derivationDimension() { int N=n*n; List<Rational[]> rows=new ArrayList<>();
            for(int i=0;i<n;i++) for(int j=i;j<n;j++) for(int k=0;k<n;k++) { Rational[] r=ExactLinear.zeros(N); // unknown D[p][q] = coefficient of e_p in D(e_q), index p*n+q
                for(int m=0;m<n;m++) { if(c[m][i][j].signum()!=0) r[k*n+m]=r[k*n+m].add(c[m][i][j]); }
                for(int p=0;p<n;p++) { if(c[k][p][j].signum()!=0) r[p*n+i]=r[p*n+i].subtract(c[k][p][j]); if(c[k][i][p].signum()!=0) r[p*n+j]=r[p*n+j].subtract(c[k][i][p]); }
                rows.add(r); }
            return ExactLinear.nullspace(rows.toArray(new Rational[0][]),N).size(); }
        @Override public boolean equals(Object o) { return o instanceof Structure&&Arrays.deepEquals(c,((Structure)o).c); }
        @Override public int hashCode() { return Arrays.deepHashCode(c); }
    }
    private final Structure structure; private final RationalVector v;
    public JordanElement(Structure s,RationalVector v) { structure=Objects.requireNonNull(s); this.v=Objects.requireNonNull(v); if(v.dimension()!=s.n) throw MathFailure.invalid("Jordan coordinate dimension mismatch"); }
    public Structure structure() { return structure; }
    public RationalVector coordinates() { return v; }
    private void same(JordanElement b) { if(!structure.equals(b.structure)) throw MathFailure.undefined("Different Jordan algebras"); }
    public JordanElement add(JordanElement b) { same(b); return new JordanElement(structure,v.add(b.v)); }
    public JordanElement scale(Rational q) { return new JordanElement(structure,v.scale(q)); }
    public JordanElement multiply(JordanElement b) { same(b); return new JordanElement(structure,structure.mul(v,b.v)); }
    public JordanElement square() { return multiply(this); }
    /** U_x(y) = 2 x o (x o y) - x^2 o y. */
    public JordanElement quadratic(JordanElement y) { return multiply(multiply(y)).scale(Rational.of(2)).add(square().multiply(y).scale(Rational.of(-1))); }
    /** {x y z} = (x o y) o z + (z o y) o x - (x o z) o y, so {x y x} = U_x y. */
    public JordanElement triple(JordanElement y,JordanElement z) { return multiply(y).multiply(z).add(z.multiply(y).multiply(this)).add(multiply(z).multiply(y).scale(Rational.of(-1))); }
    /** Power x^k with x^0 the unit (if the algebra is unital). Jordan algebras are power-associative. */
    public JordanElement pow(int k) { if(k<0) throw MathFailure.undefined("Negative power"); if(k==0) { RationalVector u=structure.unit(); if(u==null) throw MathFailure.undefined("Algebra has no unit"); return new JordanElement(structure,u); } JordanElement r=this; for(int i=1;i<k;i++) r=r.multiply(this); return r; }
    /** Minimal polynomial of x via linear dependence of 1,x,x^2,... (unital algebras), exact. */
    public Polynomial minimalPolynomial() { RationalVector u=structure.unit(); if(u==null) throw MathFailure.undefined("Minimal polynomial needs a unital Jordan algebra");
        List<RationalVector> pw=new ArrayList<>(); pw.add(u); RationalVector cur=u;
        for(int d=1;d<=structure.n+1;d++) { cur=d==1?v:structure.mul(cur,v);
            if(ExactLinear.inSpan(pw,cur,structure.n)) { RationalVector co=ExactLinear.coordinates(pw,cur,structure.n); Rational[] p=new Rational[d+1]; for(int i=0;i<d;i++) p[i]=co.get(i).negate(); p[d]=Rational.ONE; return new Polynomial(p); }
            pw.add(cur); }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Minimal polynomial search exceeded dimension"); }
    public boolean isIdempotent() { return square().equals(this); }
    /** Peirce dimensions [dim J_0, dim J_1/2, dim J_1] of an idempotent; L_e is checked to satisfy t(t-1/2)(t-1)=0. */
    public List<Integer> peirce() { if(!isIdempotent()) throw MathFailure.undefined("Peirce decomposition needs an idempotent"); RationalMatrix l=structure.left(v); int n=structure.n; RationalMatrix id=RationalMatrix.identity(n);
        RationalMatrix p=l.multiply(l.subtract(id.scale(Rational.of(1,2)))).multiply(l.subtract(id)); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(p.get(i,j).signum()!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Peirce relation failed (not a Jordan idempotent)");
        return Arrays.asList(n-l.rank(),n-l.subtract(id.scale(Rational.of(1,2))).rank(),n-l.subtract(id).rank()); }
    @Override public boolean equals(Object o) { return o instanceof JordanElement&&structure.equals(((JordanElement)o).structure)&&v.equals(((JordanElement)o).v); }
    @Override public int hashCode() { return Objects.hash(structure,v); }
    @Override public String toString() { return "Jordan"+v; }

    /** Special Jordan algebra A^+ (x o y = (xy+yx)/2) of a finite associative algebra. */
    public static Structure special(FiniteAssociativeElement.Presentation a) { int n=a.dimension(); Rational[] t=new Rational[n*n*n]; for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) t[(k*n+i)*n+j]=a.c(k,i,j).add(a.c(k,j,i)).multiply(Rational.of(1,2)); return new Structure(new RationalTensor(new int[]{n,n,n},t)); }
    /** Spin factor J(V,B) = Q1 + V with v o w = B(v,w) 1 (B symmetric). */
    public static Structure spinFactor(RationalMatrix b) { int m=b.rows(); if(m!=b.columns()) throw MathFailure.undefined("Bilinear form must be square"); for(int i=0;i<m;i++) for(int j=0;j<m;j++) if(!b.get(i,j).equals(b.get(j,i))) throw MathFailure.undefined("Bilinear form must be symmetric");
        int n=m+1; Rational[] t=new Rational[n*n*n]; Arrays.fill(t,Rational.ZERO); for(int i=0;i<n;i++) { t[(i*n+0)*n+i]=Rational.ONE; t[(i*n+i)*n+0]=Rational.ONE; }
        for(int i=1;i<n;i++) for(int j=1;j<n;j++) t[(0*n+i)*n+j]=b.get(i-1,j-1); return new Structure(new RationalTensor(new int[]{n,n,n},t)); }
    /** H_m(Q): symmetric m x m rational matrices with A o B=(AB+BA)/2, basis E_ii and E_ij+E_ji (i<j). */
    public static Structure symmetricMatrices(int m) { if(m<1||m*(m+1)/2>MAX_DIMENSION) throw MathFailure.undefined("H_m(Q) supported for m(m+1)/2<=16");
        List<RationalMatrix> basis=new ArrayList<>(); for(int i=0;i<m;i++) for(int j=i;j<m;j++) { Rational[][] a=new Rational[m][m]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO); a[i][j]=Rational.ONE; a[j][i]=Rational.ONE; basis.add(new RationalMatrix(a)); }
        int n=basis.size(); List<RationalVector> flat=new ArrayList<>(); for(RationalMatrix b:basis) flat.add(flatten(b)); Rational[] t=new Rational[n*n*n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { RationalMatrix p=basis.get(i).multiply(basis.get(j)).add(basis.get(j).multiply(basis.get(i))).scale(Rational.of(1,2)); RationalVector co=ExactLinear.coordinates(flat,flatten(p),m*m); for(int k=0;k<n;k++) t[(k*n+i)*n+j]=co.get(k); }
        return new Structure(new RationalTensor(new int[]{n,n,n},t)); }
    static RationalVector flatten(RationalMatrix a) { Rational[] v=new Rational[a.rows()*a.columns()]; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) v[i*a.columns()+j]=a.get(i,j); return new RationalVector(v); }
}
