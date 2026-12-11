package mathematics.linear;
import mathematics.numbers.*;
import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Exact Gaussian-rational matrices inside M_n(C), n<=8; not a complete C*-algebra over Q(i). */
public final class ComplexOperator implements Serializable {
    private static final long serialVersionUID=1L;
    private final ComplexRationalMatrix matrix;
    public ComplexOperator(ComplexRationalMatrix matrix){this.matrix=Objects.requireNonNull(matrix);if(matrix.rows()!=matrix.columns()||matrix.rows()<1)throw MathFailure.invalid("Complex operators need a positive square dimension");if(matrix.rows()>8)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Complex operator dimension limit 8");}
    public static ComplexOperator real(RationalMatrix matrix){return new ComplexOperator(ComplexRationalMatrix.real(matrix));}
    public static ComplexRationalMatrix conjugate(ComplexRationalMatrix a){return new ComplexRationalMatrix(a.realPart(),a.imaginaryPart().scale(Rational.of(-1)));}
    public ComplexRationalMatrix matrix(){return matrix;}
    public ComplexOperator add(ComplexOperator b){compatible(b);return new ComplexOperator(matrix.add(b.matrix));}
    public ComplexOperator multiply(ComplexOperator b){compatible(b);return new ComplexOperator(matrix.multiply(b.matrix));}
    private void compatible(ComplexOperator b){if(matrix.rows()!=b.matrix.rows())throw MathFailure.undefined("Complex operator dimensions differ");}
    public ComplexOperator scale(RationalComplex c){return new ComplexOperator(matrix.scale(c));}
    public ComplexOperator adjoint(){return new ComplexOperator(matrix.conjugateTranspose());}
    public ComplexOperator conjugate(){return new ComplexOperator(conjugate(matrix));}
    public ComplexOperator commutator(ComplexOperator b){return multiply(b).add(b.multiply(this).scale(new RationalComplex(Rational.of(-1),Rational.ZERO)));}
    public boolean selfAdjoint(){return matrix.isHermitian();}
    public boolean unitary(){return multiply(adjoint()).matrix.equals(ComplexRationalMatrix.identity(matrix.rows()));}
    public boolean projection(){return selfAdjoint()&&multiply(this).equals(this);}
    /** Exact Hermitian Schur-complement test; zero-diagonal off-diagonal pivots are not silently accepted. */
    public boolean positive(){if(!selfAdjoint())return false;int n=matrix.rows();RationalComplex[][] h=new RationalComplex[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)h[i][j]=matrix.get(i,j);
        for(int k=0;k<n;k++){int pivot=-1;for(int i=k;i<n;i++){if(h[i][i].real.signum()<0)return false;if(h[i][i].real.signum()>0&&pivot<0)pivot=i;}if(pivot<0){for(int i=k;i<n;i++)for(int j=k;j<n;j++)if(!h[i][j].equals(new RationalComplex(Rational.ZERO,Rational.ZERO)))return false;return true;}if(pivot!=k){RationalComplex[] row=h[k];h[k]=h[pivot];h[pivot]=row;for(int i=0;i<n;i++){RationalComplex c=h[i][k];h[i][k]=h[i][pivot];h[i][pivot]=c;}}for(int i=k+1;i<n;i++)for(int j=k+1;j<n;j++)h[i][j]=h[i][j].subtract(h[i][k].multiply(h[k][j]).divide(h[k][k]));}return true;}
    public boolean density(){return positive()&&matrix.trace().equals(new RationalComplex(Rational.ONE,Rational.ZERO));}
    public Rational expectation(ComplexOperator observable){compatible(observable);if(!density()||!observable.selfAdjoint())throw MathFailure.undefined("Expectation needs a positive normalized density and Hermitian observable");RationalComplex t=matrix.multiply(observable.matrix).trace();if(t.imaginary.signum()!=0)throw new IllegalStateException("Hermitian expectation lost reality");return t.real;}
    public ComplexOperator functionalCalculus(Polynomial p){ComplexOperator out=real(RationalMatrix.identity(matrix.rows()).scale(Rational.ZERO)),unit=real(RationalMatrix.identity(matrix.rows()));for(int k=p.degree();k>=0;k--)out=out.multiply(this).add(unit.scale(new RationalComplex(p.coefficient(k),Rational.ZERO)));return out;}
    public RationalMatrix realification(){int n=matrix.rows();Rational[][] a=new Rational[2*n][2*n];for(int i=0;i<n;i++)for(int j=0;j<n;j++){a[i][j]=matrix.realPart().get(i,j);a[i+n][j+n]=a[i][j];a[i+n][j]=matrix.imaginaryPart().get(i,j);a[i][j+n]=a[i+n][j].negate();}return new RationalMatrix(a);}
    public static ComplexOperator fromRealification(RationalMatrix a){if(a.rows()!=a.columns()||(a.rows()&1)!=0)throw MathFailure.undefined("Realification is square of even dimension");int n=a.rows()/2;if(n<1||n>8)throw MathFailure.undefined("Realification dimension outside complex bound");Rational[][] re=new Rational[n][n],im=new Rational[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++){if(!a.get(i,j).equals(a.get(i+n,j+n))||!a.get(i,j+n).equals(a.get(i+n,j).negate()))throw MathFailure.undefined("Real matrix does not commute with canonical complex structure");re[i][j]=a.get(i,j);im[i][j]=a.get(i+n,j);}return new ComplexOperator(new ComplexRationalMatrix(new RationalMatrix(re),new RationalMatrix(im)));}
    public ComplexOperator inverse(){return fromRealification(realification().inverse());}
    public Rational normSquared(){RationalMatrix gram=adjoint().multiply(this).realification();List<Rational> roots=gram.rationalEigenvalues();int count=0;Rational max=Rational.ZERO;for(Rational root:roots){count+=gram.eigenvalueMultiplicity(root);if(root.compareTo(max)>0)max=root;}if(count!=gram.rows())throw MathFailure.undefined("Complex norm-squared needs rational Gram spectrum; no numerical fallback");return max;}
    public List<ComplexOperator> commutantBasisQ(){if(matrix.rows()>4)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Complex commutant dense solver dimension limit 4");List<ComplexOperator> out=new ArrayList<>();ComplexOperator i=real(RationalMatrix.identity(matrix.rows())).scale(new RationalComplex(Rational.ZERO,Rational.ONE));for(RationalMatrix b:DAOJointModuleDecomposition.commutant(Arrays.asList(realification(),i.realification())))out.add(fromRealification(b));return out;}
    public static ComplexOperator tensor(ComplexOperator a,ComplexOperator b){int n=a.matrix.rows(),m=b.matrix.rows();if(n*m>8)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Tensor operator dimension limit 8");Rational[][] re=new Rational[n*m][n*m],im=new Rational[n*m][n*m];for(int i=0;i<n;i++)for(int j=0;j<n;j++)for(int k=0;k<m;k++)for(int l=0;l<m;l++){RationalComplex c=a.matrix.get(i,j).multiply(b.matrix.get(k,l));re[i*m+k][j*m+l]=c.real;im[i*m+k][j*m+l]=c.imaginary;}return new ComplexOperator(new ComplexRationalMatrix(new RationalMatrix(re),new RationalMatrix(im)));}
    @Override public boolean equals(Object o){return o instanceof ComplexOperator&&matrix.equals(((ComplexOperator)o).matrix);}
    @Override public int hashCode(){return matrix.hashCode();}
    @Override public String toString(){return "ComplexOperator("+matrix+")";}
}
