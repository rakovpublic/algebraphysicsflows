package mathematics.linear;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Endomorphisms of Q^(p|q), ordered even basis then odd basis, with the graded commutator. */
public final class RationalSuperMatrix implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalMatrix matrix;
    private final int even;
    public RationalSuperMatrix(int even,RationalMatrix matrix) {
        this.matrix=Objects.requireNonNull(matrix); this.even=even;
        if(matrix.rows()!=matrix.columns()||even<0||even>matrix.rows()) throw MathFailure.invalid("Invalid supermatrix shape/grading");
        if(matrix.rows()>4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Supermatrix total dimension limit 4");
    }
    public RationalMatrix matrix() { return matrix; }
    public int evenDimension() { return even; }
    private int degree(int i) { return i<even?0:1; }
    private void compatible(RationalSuperMatrix b) { if(even!=b.even||matrix.rows()!=b.matrix.rows()) throw MathFailure.undefined("Super vector space gradings differ"); }
    public RationalSuperMatrix add(RationalSuperMatrix b) { compatible(b); return new RationalSuperMatrix(even,matrix.add(b.matrix)); }
    public RationalSuperMatrix multiply(RationalSuperMatrix b) { compatible(b); return new RationalSuperMatrix(even,matrix.multiply(b.matrix)); }
    public RationalSuperMatrix scale(Rational r) { return new RationalSuperMatrix(even,matrix.scale(r)); }
    public RationalSuperMatrix grade(int parity) {
        if(parity!=0&&parity!=1) throw MathFailure.undefined("Super parity must be zero or one");
        int n=matrix.rows(); Rational[][] out=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) out[i][j]=(degree(i)^degree(j))==parity?matrix.get(i,j):Rational.ZERO;
        return new RationalSuperMatrix(even,new RationalMatrix(out));
    }
    public int parity() {
        if(matrix.isZero()||grade(1).matrix.isZero()) return 0;
        if(grade(0).matrix.isZero()) return 1; throw MathFailure.undefined("Supermatrix is not homogeneous");
    }
    public RationalSuperMatrix bracket(RationalSuperMatrix b) {
        compatible(b); return multiply(b).add(b.multiply(this).scale(Rational.of(-1))).add(b.grade(1).multiply(grade(1)).scale(Rational.of(2)));
    }
    public Rational supertrace() {
        Rational t=Rational.ZERO; for(int i=0;i<matrix.rows();i++) t=t.add(matrix.get(i,i).multiply(Rational.of(degree(i)==0?1:-1))); return t;
    }
    /** Graded tensor action (A tensor B)(v tensor w)=(-1)^(|B||v|) Av tensor Bw, extended bilinearly. */
    public RationalSuperMatrix tensor(RationalSuperMatrix b) {
        int n=matrix.rows(),m=b.matrix.rows(),total=n*m;
        if(total>4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Super tensor total dimension limit 4");
        int countEven=even*b.even+(n-even)*(m-b.even),nextEven=0,nextOdd=countEven; int[] permutation=new int[total];
        for(int i=0;i<n;i++) for(int k=0;k<m;k++) permutation[i*m+k]=(degree(i)^b.degree(k))==0?nextEven++:nextOdd++;
        Rational[][] out=new Rational[total][total];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<m;k++) for(int l=0;l<m;l++)
            out[permutation[i*m+k]][permutation[j*m+l]]=matrix.get(i,j).multiply(b.matrix.get(k,l)).multiply(Rational.of(((b.degree(k)^b.degree(l))*degree(j))==0?1:-1));
        return new RationalSuperMatrix(countEven,new RationalMatrix(out));
    }
    @Override public boolean equals(Object o) { return o instanceof RationalSuperMatrix&&even==((RationalSuperMatrix)o).even&&matrix.equals(((RationalSuperMatrix)o).matrix); }
    @Override public int hashCode() { return Objects.hash(even,matrix); }
    @Override public String toString() { return "SuperMatrix("+even+"|"+(matrix.rows()-even)+")"+matrix; }
}
