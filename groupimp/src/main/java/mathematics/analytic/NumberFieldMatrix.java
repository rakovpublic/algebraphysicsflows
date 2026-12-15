package mathematics.analytic;

import mathematics.calculus.Polynomial;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.NumberFieldElement;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Exact matrices over a number field K = Q[x]/(p); used for spectral idempotents and eigenvectors over K. */
public final class NumberFieldMatrix implements Serializable {
    private static final long serialVersionUID=1L;
    final NumberFieldElement.Field k; final NumberFieldElement[][] a; final int r,c;
    public NumberFieldMatrix(NumberFieldElement.Field k,NumberFieldElement[][] a) { this.k=k; this.r=a.length; this.c=r==0?0:a[0].length; this.a=new NumberFieldElement[r][]; for(int i=0;i<r;i++) { if(a[i].length!=c) throw MathFailure.invalid("Ragged matrix"); this.a[i]=a[i].clone(); for(NumberFieldElement x:a[i]) if(!x.field().equals(k)) throw MathFailure.invalid("Entry outside the field"); } }
    public static NumberFieldMatrix of(NumberFieldElement.Field k,RationalMatrix m) { NumberFieldElement[][] a=new NumberFieldElement[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) a[i][j]=k.constant(m.get(i,j)); return new NumberFieldMatrix(k,a); }
    public static NumberFieldMatrix zero(NumberFieldElement.Field k,int r,int c) { NumberFieldElement[][] a=new NumberFieldElement[r][c]; for(NumberFieldElement[] row:a) Arrays.fill(row,k.constant(Rational.ZERO)); return new NumberFieldMatrix(k,a); }
    public static NumberFieldMatrix identity(NumberFieldElement.Field k,int n) { NumberFieldMatrix z=zero(k,n,n); for(int i=0;i<n;i++) z.a[i][i]=k.constant(Rational.ONE); return z; }
    public NumberFieldElement.Field field() { return k; }
    public int rows() { return r; } public int columns() { return c; }
    public NumberFieldElement get(int i,int j) { return a[i][j]; }
    public NumberFieldMatrix add(NumberFieldMatrix b) { NumberFieldElement[][] o=new NumberFieldElement[r][c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) o[i][j]=a[i][j].add(b.a[i][j]); return new NumberFieldMatrix(k,o); }
    public NumberFieldMatrix subtract(NumberFieldMatrix b) { return add(b.scale(k.constant(Rational.of(-1)))); }
    public NumberFieldMatrix scale(NumberFieldElement s) { NumberFieldElement[][] o=new NumberFieldElement[r][c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) o[i][j]=a[i][j].multiply(s); return new NumberFieldMatrix(k,o); }
    public NumberFieldMatrix multiply(NumberFieldMatrix b) { if(c!=b.r) throw MathFailure.undefined("Shape mismatch"); NumberFieldElement[][] o=new NumberFieldElement[r][b.c]; for(int i=0;i<r;i++) for(int j=0;j<b.c;j++) { NumberFieldElement s=k.constant(Rational.ZERO); for(int l=0;l<c;l++) if(!a[i][l].isZero()&&!b.a[l][j].isZero()) s=s.add(a[i][l].multiply(b.a[l][j])); o[i][j]=s; } return new NumberFieldMatrix(k,o); }
    public NumberFieldMatrix transpose() { NumberFieldElement[][] o=new NumberFieldElement[c][r]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) o[j][i]=a[i][j]; return new NumberFieldMatrix(k,o); }
    public boolean isZero() { for(NumberFieldElement[] row:a) for(NumberFieldElement x:row) if(!x.isZero()) return false; return true; }
    /** Entrywise trace Tr_{K/Q}: the sum of all conjugates of the matrix. */
    public RationalMatrix traceToRationals() { Rational[][] o=new Rational[r][c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) o[i][j]=a[i][j].trace(); return new RationalMatrix(o); }
    /** Evaluate a rational-coefficient polynomial whose coefficients lie in K at a rational matrix. */
    public static NumberFieldMatrix evaluate(List<NumberFieldElement> coeffs,RationalMatrix m) { NumberFieldElement.Field k=coeffs.get(0).field(); int n=m.rows(); NumberFieldMatrix out=zero(k,n,n); RationalMatrix p=RationalMatrix.identity(n); for(NumberFieldElement x:coeffs) { out=out.add(of(k,p).scale(x)); p=p.multiply(m); } return out; }
    /** Rank and kernel by Gaussian elimination over K. */
    public List<NumberFieldElement[]> kernel() {
        NumberFieldElement[][] m=new NumberFieldElement[r][]; for(int i=0;i<r;i++) m[i]=a[i].clone(); int[] piv=new int[r]; Arrays.fill(piv,-1); int row=0; boolean[] isPiv=new boolean[c];
        for(int col=0;col<c&&row<r;col++) { int p=-1; for(int i=row;i<r;i++) if(!m[i][col].isZero()) { p=i; break; } if(p<0) continue; NumberFieldElement[] t=m[p]; m[p]=m[row]; m[row]=t; NumberFieldElement inv=m[row][col].inverse(); for(int j=0;j<c;j++) m[row][j]=m[row][j].multiply(inv);
            for(int i=0;i<r;i++) if(i!=row&&!m[i][col].isZero()) { NumberFieldElement f=m[i][col]; for(int j=0;j<c;j++) m[i][j]=m[i][j].subtract(f.multiply(m[row][j])); } piv[row]=col; isPiv[col]=true; row++; }
        List<NumberFieldElement[]> out=new ArrayList<>(); for(int f=0;f<c;f++) if(!isPiv[f]) { NumberFieldElement[] v=new NumberFieldElement[c]; Arrays.fill(v,k.constant(Rational.ZERO)); v[f]=k.constant(Rational.ONE); for(int i=0;i<row;i++) v[piv[i]]=m[i][f].negate(); out.add(v); }
        return out;
    }
    public int rank() { return c-kernel().size(); }

    // ------------------------------------------------------------------ Session 58 (T1393 / T1395): exact matrix algebra over K
    private void sameField(NumberFieldMatrix b) { if(!k.equals(b.k)) throw MathFailure.invalid("Matrices over different fields "+k+" and "+b.k+" (embed one first)"); }
    private void square() { if(r!=c) throw MathFailure.undefined("Square matrix required"); }
    private NumberFieldElement zeroK() { return k.constant(Rational.ZERO); }
    /** Field-checked sum (the inherited add assumes equal fields). */
    public NumberFieldMatrix plus(NumberFieldMatrix b) { sameField(b); if(r!=b.r||c!=b.c) throw MathFailure.undefined("Shape mismatch"); return add(b); }
    /** Field-checked product. */
    public NumberFieldMatrix times(NumberFieldMatrix b) { sameField(b); return multiply(b); }
    public NumberFieldMatrix commutator(NumberFieldMatrix b) { return times(b).subtract(b.multiply(this)); }
    public NumberFieldMatrix anticommutator(NumberFieldMatrix b) { return times(b).add(b.multiply(this)); }
    public NumberFieldMatrix power(int e) { square(); if(e<0) return inverse().power(-e); NumberFieldMatrix p=identity(k,r),b=this; while(e>0) { if((e&1)==1) p=p.multiply(b); b=b.multiply(b); e>>=1; } return p; }
    public NumberFieldElement trace() { square(); NumberFieldElement s=zeroK(); for(int i=0;i<r;i++) s=s.add(a[i][i]); return s; }
    /** Exact determinant by fraction-free-free Gaussian elimination over K. */
    public NumberFieldElement determinant() {
        square(); NumberFieldElement[][] m=new NumberFieldElement[r][]; for(int i=0;i<r;i++) m[i]=a[i].clone(); NumberFieldElement det=k.constant(Rational.ONE);
        for(int col=0;col<r;col++) { int p=-1; for(int i=col;i<r;i++) if(!m[i][col].isZero()) { p=i; break; } if(p<0) return zeroK();
            if(p!=col) { NumberFieldElement[] t=m[p]; m[p]=m[col]; m[col]=t; det=det.negate(); }
            det=det.multiply(m[col][col]); NumberFieldElement inv=m[col][col].inverse();
            for(int i=col+1;i<r;i++) if(!m[i][col].isZero()) { NumberFieldElement f=m[i][col].multiply(inv); for(int j=col;j<r;j++) if(!m[col][j].isZero()) m[i][j]=m[i][j].subtract(f.multiply(m[col][j])); } }
        return det;
    }
    /** Exact inverse by Gauss-Jordan over K; MathFailure.undefined when singular. */
    public NumberFieldMatrix inverse() {
        square(); NumberFieldElement[][] m=new NumberFieldElement[r][2*r];
        for(int i=0;i<r;i++) for(int j=0;j<2*r;j++) m[i][j]=j<r?a[i][j]:k.constant(i==j-r?Rational.ONE:Rational.ZERO);
        for(int col=0;col<r;col++) { int p=-1; for(int i=col;i<r;i++) if(!m[i][col].isZero()) { p=i; break; } if(p<0) throw MathFailure.undefined("Singular matrix over "+k+": no inverse");
            NumberFieldElement[] t=m[p]; m[p]=m[col]; m[col]=t; NumberFieldElement inv=m[col][col].inverse(); for(int j=0;j<2*r;j++) m[col][j]=m[col][j].multiply(inv);
            for(int i=0;i<r;i++) if(i!=col&&!m[i][col].isZero()) { NumberFieldElement f=m[i][col]; for(int j=0;j<2*r;j++) if(!m[col][j].isZero()) m[i][j]=m[i][j].subtract(f.multiply(m[col][j])); } }
        NumberFieldElement[][] o=new NumberFieldElement[r][r]; for(int i=0;i<r;i++) for(int j=0;j<r;j++) o[i][j]=m[i][j+r]; return new NumberFieldMatrix(k,o);
    }
    /** Columns form a K-basis of the right kernel (an r x 0 matrix when the kernel is zero is represented by a c x 1 zero column flagged by kernelDimension()). */
    public NumberFieldMatrix kernelMatrix() { List<NumberFieldElement[]> ker=kernel(); if(ker.isEmpty()) return zero(k,c,1); NumberFieldElement[][] o=new NumberFieldElement[c][ker.size()]; for(int j=0;j<ker.size();j++) for(int i=0;i<c;i++) o[i][j]=ker.get(j)[i]; return new NumberFieldMatrix(k,o); }
    public int kernelDimension() { return kernel().size(); }
    /** A particular solution X of this * X = rhs (free variables set to zero); MathFailure.undefined when inconsistent. */
    public NumberFieldMatrix solve(NumberFieldMatrix rhs) {
        sameField(rhs); if(rhs.r!=r) throw MathFailure.undefined("Right-hand side row count must equal "+r);
        int w=c+rhs.c; NumberFieldElement[][] m=new NumberFieldElement[r][w]; for(int i=0;i<r;i++) for(int j=0;j<w;j++) m[i][j]=j<c?a[i][j]:rhs.a[i][j-c];
        int row=0; int[] piv=new int[r]; for(int col=0;col<c&&row<r;col++) { int p=-1; for(int i=row;i<r;i++) if(!m[i][col].isZero()) { p=i; break; } if(p<0) continue;
            NumberFieldElement[] t=m[p]; m[p]=m[row]; m[row]=t; NumberFieldElement inv=m[row][col].inverse(); for(int j=0;j<w;j++) m[row][j]=m[row][j].multiply(inv);
            for(int i=0;i<r;i++) if(i!=row&&!m[i][col].isZero()) { NumberFieldElement f=m[i][col]; for(int j=0;j<w;j++) if(!m[row][j].isZero()) m[i][j]=m[i][j].subtract(f.multiply(m[row][j])); } piv[row]=col; row++; }
        for(int i=row;i<r;i++) for(int j=c;j<w;j++) if(!m[i][j].isZero()) throw MathFailure.undefined("Inconsistent linear system over "+k);
        NumberFieldMatrix x=zero(k,c,rhs.c); for(int i=0;i<row;i++) for(int j=0;j<rhs.c;j++) x.a[piv[i]][j]=m[i][c+j]; return x;
    }
    /** P^-1 this P. */
    public NumberFieldMatrix changeBasis(NumberFieldMatrix p) { square(); sameField(p); return p.inverse().multiply(this).multiply(p); }
    /** Entrywise image under the field homomorphism K -> L determined by the image g of the generator (g must be a root of the modulus of K in L). */
    public NumberFieldMatrix mapField(NumberFieldElement g) {
        if(!NumberFieldElement.evaluate(k.modulus(),g).isZero()) throw MathFailure.undefined("Image of the generator is not a root of "+k.modulus()+": not a field homomorphism");
        NumberFieldElement[][] o=new NumberFieldElement[r][c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) o[i][j]=NumberFieldElement.image(a[i][j],g); return new NumberFieldMatrix(g.field(),o);
    }
    /** Galois conjugate by an automorphism of K (given as the image of the generator in K). */
    public NumberFieldMatrix conjugate(NumberFieldElement g) { if(!g.field().equals(k)) throw MathFailure.invalid("An automorphism of the same field is required"); return mapField(g); }
    // ------------------------------------------------------------------ Session 59 (T1424): Galois-semilinear maps v -> U sigma(v)
    /** Checks that s (image of the generator, in the same field) defines an involutive automorphism sigma of K. */
    public static void requireInvolution(NumberFieldElement.Field k,NumberFieldElement s) {
        if(!s.field().equals(k)) throw MathFailure.invalid("The automorphism must be given in the same field");
        if(!NumberFieldElement.evaluate(k.modulus(),s).isZero()) throw MathFailure.invalid("Image of the generator is not a root of the modulus: not an automorphism");
        if(!NumberFieldElement.image(s,s).equals(k.generator())) throw MathFailure.invalid("sigma must be an involution (sigma^2 = id)");
    }
    /** Composition (U1 o sigma)(U2 o sigma) = U1 sigma(U2) (a K-linear matrix: two semilinear maps compose to a linear one). */
    public static NumberFieldMatrix semilinearCompose(NumberFieldMatrix u1,NumberFieldMatrix u2,NumberFieldElement s) { u1.sameField(u2); requireInvolution(u1.k,s); return u1.multiply(u2.conjugate(s)); }
    /** Square of the semilinear map U o sigma: U sigma(U). */
    public static NumberFieldMatrix semilinearSquare(NumberFieldMatrix u,NumberFieldElement s) { return semilinearCompose(u,u,s); }
    /** The matrix part of (U o sigma)^-1 = sigma(U^-1) o sigma. */
    public static NumberFieldMatrix semilinearInverse(NumberFieldMatrix u,NumberFieldElement s) { requireInvolution(u.k,s); return u.inverse().conjugate(s); }
    /** Q-matrix (d x d, d = [K:Q]) of sigma on K in the power basis 1, g, ..., g^(d-1): column q = coordinates of s^q. */
    public static RationalMatrix galoisMatrix(NumberFieldElement.Field k,NumberFieldElement s) {
        requireInvolution(k,s); int d=k.degree(); Rational[][] o=new Rational[d][d]; NumberFieldElement p=k.constant(Rational.ONE);
        for(int q=0;q<d;q++) { RationalVector v=p.coordinates(); for(int i=0;i<d;i++) o[i][q]=v.get(i); p=p.multiply(s); } return new RationalMatrix(o);
    }
    /** Q-linear (Weil restriction) matrix of v -> U sigma(v) on K^c = Q^{c d}; coordinates of entry j occupy positions j d .. j d + d - 1. */
    public static RationalMatrix semilinearRestriction(NumberFieldMatrix u,NumberFieldElement s) {
        RationalMatrix g=galoisMatrix(u.k,s); int d=u.k.degree(), n=u.c; Rational[][] b=new Rational[n*d][n*d]; for(Rational[] row:b) Arrays.fill(row,Rational.ZERO);
        for(int j=0;j<n;j++) for(int p=0;p<d;p++) for(int q=0;q<d;q++) b[j*d+p][j*d+q]=g.get(p,q); return u.restrictionOfScalars().multiply(new RationalMatrix(b));
    }
    /** dim_Q of the fixed space { v in K^n : U sigma(v) = v } (U square). For U sigma(U) = 1 this is n (Galois descent: Hilbert 90). */
    public static int semilinearFixedDimension(NumberFieldMatrix u,NumberFieldElement s) { u.square(); RationalMatrix m=semilinearRestriction(u,s); return m.subtract(RationalMatrix.identity(m.rows())).nullspace().size(); }
    /** dim_K { U : U sigma(A_i) = B_i U } (semilinear intertwiners; a K-subspace since the equations are K-linear in U). */
    public static int semilinearIntertwinerDimension(List<NumberFieldMatrix> A,List<NumberFieldMatrix> B,NumberFieldElement s) { return intertwinerDimension(conjugateAll(A,s),B); }
    /** Q-basis (K-spanning set) of the semilinear intertwiner space of {@link #semilinearIntertwinerDimension}. */
    public static List<NumberFieldMatrix> semilinearIntertwiners(List<NumberFieldMatrix> A,List<NumberFieldMatrix> B,NumberFieldElement s) { return intertwinerSpanningSet(conjugateAll(A,s),B); }
    static List<NumberFieldMatrix> conjugateAll(List<NumberFieldMatrix> A,NumberFieldElement s) { if(A.isEmpty()) throw MathFailure.invalid("Equal non-empty generator lists required"); requireInvolution(A.get(0).k,s); List<NumberFieldMatrix> o=new ArrayList<>(); for(NumberFieldMatrix x:A) o.add(x.conjugate(s)); return o; }
    public boolean isRational() { for(NumberFieldElement[] row:a) for(NumberFieldElement x:row) if(!x.isRational()) return false; return true; }
    /** Restriction to Q: defined only when every entry is rational. */
    public RationalMatrix toRational() { if(!isRational()) throw MathFailure.undefined("Matrix has irrational entries; it is not defined over Q"); Rational[][] o=new Rational[r][c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) o[i][j]=a[i][j].coordinates().get(0); return new RationalMatrix(o); }
    public static NumberFieldMatrix scalar(NumberFieldElement s,int n) { return identity(s.field(),n).scale(s); }
    /** Q-linear (Weil restriction) matrix of this K-linear map on K^c = Q^{c d} (d = [K:Q]); block (i, j) is the multiplication matrix of a_ij. */
    public RationalMatrix restrictionOfScalars() {
        int d=k.degree(); Rational[][] o=new Rational[r*d][c*d]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) { RationalMatrix m=a[i][j].multiplicationMatrix(); for(int p=0;p<d;p++) for(int q=0;q<d;q++) o[i*d+p][j*d+q]=m.get(p,q); } return new RationalMatrix(o);
    }
    /**
     * dim_K { X in M_{m x n}(K) : X A_i = B_i X for all i } for A_i n x n and B_i m x m over K, computed exactly by restriction of scalars to a sparse rational
     * system (the solution set is a K-subspace, so its Q-dimension is divisible by d = [K:Q]; this is checked).
     */
    public static int intertwinerDimension(List<NumberFieldMatrix> A,List<NumberFieldMatrix> B) {
        int d=A.isEmpty()?1:A.get(0).k.degree(); int qd=intertwinerSystem(A,B).nullity(); if(qd%d!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Q-dimension "+qd+" not divisible by [K:Q] = "+d);
        return qd/d;
    }
    /** A Q-basis (hence a K-spanning set) of the intertwiner space of {@link #intertwinerDimension}, as m x n matrices over K. */
    public static List<NumberFieldMatrix> intertwinerSpanningSet(List<NumberFieldMatrix> A,List<NumberFieldMatrix> B) {
        NumberFieldElement.Field k=A.get(0).k; int n=A.get(0).r, m=B.get(0).r, d=k.degree(); List<NumberFieldMatrix> out=new ArrayList<>();
        for(RationalVector v:intertwinerSystem(A,B).nullspace()) { NumberFieldElement[][] o=new NumberFieldElement[m][n]; for(int i=0;i<m;i++) for(int j=0;j<n;j++) { Rational[] c=new Rational[d]; for(int q=0;q<d;q++) c[q]=v.get((i*n+j)*d+q); o[i][j]=new NumberFieldElement(k,new RationalVector(c)); } out.add(new NumberFieldMatrix(k,o)); }
        return out;
    }
    static mathematics.representation.SparseRationalSystem intertwinerSystem(List<NumberFieldMatrix> A,List<NumberFieldMatrix> B) {
        if(A.size()!=B.size()||A.isEmpty()) throw MathFailure.invalid("Equal non-empty generator lists required");
        NumberFieldElement.Field k=A.get(0).k; int n=A.get(0).r, m=B.get(0).r, d=k.degree();
        for(int t=0;t<A.size();t++) { NumberFieldMatrix x=A.get(t), y=B.get(t); if(!x.k.equals(k)||!y.k.equals(k)) throw MathFailure.invalid("All generators must be over the same field"); if(x.r!=n||x.c!=n||y.r!=m||y.c!=m) throw MathFailure.invalid("Generator shapes must be n x n and m x m"); }
        mathematics.representation.SparseRationalSystem s=new mathematics.representation.SparseRationalSystem(m*n*d);
        for(int t=0;t<A.size();t++) { NumberFieldMatrix x=A.get(t), y=B.get(t);
            RationalMatrix[][] MA=new RationalMatrix[n][n], MB=new RationalMatrix[m][m];
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) MA[i][j]=x.a[i][j].isZero()?null:x.a[i][j].multiplicationMatrix();
            for(int i=0;i<m;i++) for(int j=0;j<m;j++) MB[i][j]=y.a[i][j].isZero()?null:y.a[i][j].multiplicationMatrix();
            for(int i=0;i<m;i++) for(int j=0;j<n;j++) for(int p=0;p<d;p++) { java.util.Map<Integer,Rational> eq=new java.util.HashMap<>();
                for(int l=0;l<n;l++) if(MA[l][j]!=null) for(int q=0;q<d;q++) { Rational v=MA[l][j].get(p,q); if(v.signum()!=0) eq.merge((i*n+l)*d+q,v,Rational::add); }
                for(int l=0;l<m;l++) if(MB[i][l]!=null) for(int q=0;q<d;q++) { Rational v=MB[i][l].get(p,q); if(v.signum()!=0) eq.merge((l*n+j)*d+q,v.negate(),Rational::add); }
                eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        return s;
    }
    /** Vertically stacked k blocks of size n x n -> list of blocks. */
    public static List<NumberFieldMatrix> blocks(NumberFieldMatrix stacked) { int n=stacked.c; if(n==0||stacked.r%n!=0) throw MathFailure.invalid("Stacked input must have a multiple of its column count as row count"); List<NumberFieldMatrix> out=new ArrayList<>(); for(int b=0;b<stacked.r/n;b++) { NumberFieldElement[][] o=new NumberFieldElement[n][]; for(int i=0;i<n;i++) o[i]=stacked.a[b*n+i].clone(); out.add(new NumberFieldMatrix(stacked.k,o)); } return out; }
    public static NumberFieldMatrix stack(List<NumberFieldMatrix> bl) { if(bl.isEmpty()) throw MathFailure.invalid("Nothing to stack"); NumberFieldElement.Field k=bl.get(0).k; int n=bl.get(0).c; List<NumberFieldElement[]> rows=new ArrayList<>(); for(NumberFieldMatrix b:bl) { if(!b.k.equals(k)||b.c!=n) throw MathFailure.invalid("Blocks must share field and column count"); for(NumberFieldElement[] row:b.a) rows.add(row.clone()); } return new NumberFieldMatrix(k,rows.toArray(new NumberFieldElement[0][])); }
    @Override public boolean equals(Object o) { if(!(o instanceof NumberFieldMatrix)) return false; NumberFieldMatrix b=(NumberFieldMatrix)o; if(!k.equals(b.k)||r!=b.r||c!=b.c) return false; for(int i=0;i<r;i++) for(int j=0;j<c;j++) if(!a[i][j].equals(b.a[i][j])) return false; return true; }
    @Override public int hashCode() { return Objects.hash(k,r,c); }
    @Override public String toString() { StringBuilder s=new StringBuilder("M_"+r+"x"+c+"(K)["); for(int i=0;i<r;i++) { s.append(i==0?"":"; "); for(int j=0;j<c;j++) s.append(j==0?"":", ").append(a[i][j].polynomial()); } return s.append("]").toString(); }
}
