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
    @Override public boolean equals(Object o) { if(!(o instanceof NumberFieldMatrix)) return false; NumberFieldMatrix b=(NumberFieldMatrix)o; if(!k.equals(b.k)||r!=b.r||c!=b.c) return false; for(int i=0;i<r;i++) for(int j=0;j<c;j++) if(!a[i][j].equals(b.a[i][j])) return false; return true; }
    @Override public int hashCode() { return Objects.hash(k,r,c); }
    @Override public String toString() { StringBuilder s=new StringBuilder("M_"+r+"x"+c+"(K)["); for(int i=0;i<r;i++) { s.append(i==0?"":"; "); for(int j=0;j<c;j++) s.append(j==0?"":", ").append(a[i][j].polynomial()); } return s.append("]").toString(); }
}
