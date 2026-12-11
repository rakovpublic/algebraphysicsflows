package mathematics.linear;

import mathematics.numbers.*;
import mathematics.structures.FiniteAssociativeElement;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Minimal split-signature Cl(n,n) spinors over Q(i), n=1..3, via Lambda Q^n; real components give Majorana spinors. */
public final class SplitSpinorState implements Serializable {
    private static final long serialVersionUID=1L;
    private final int half;
    private final RationalVector real,imaginary;
    public SplitSpinorState(int half,RationalVector real,RationalVector imaginary){if(half<1||half>3)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Minimal split spinors support Cl(n,n), n=1..3");this.half=half;this.real=Objects.requireNonNull(real);this.imaginary=Objects.requireNonNull(imaginary);if(real.dimension()!=(1<<half)||imaginary.dimension()!=(1<<half))throw MathFailure.invalid("Split spinor coordinate dimension must be 2^n");}
    public int half(){return half;}
    public int dimension(){return 1<<half;}
    public RationalVector real(){return real;}
    public RationalVector imaginary(){return imaginary;}
    public RationalVector quadratic(){Rational[] q=new Rational[2*half];for(int i=0;i<q.length;i++)q[i]=Rational.of(i<half?1:-1);return new RationalVector(q);}
    public static SplitSpinorState vacuum(int n){if(n<1||n>3)throw MathFailure.undefined("Split vacuum n must be 1..3");Rational[] a=FiniteAssociativeElement.zeros(1<<n);a[0]=Rational.ONE;return new SplitSpinorState(n,new RationalVector(a),new RationalVector(FiniteAssociativeElement.zeros(1<<n)));}
    private RationalExterior exterior(RationalVector v){Map<Integer,Rational> a=new TreeMap<>();for(int i=0;i<dimension();i++)if(v.get(i).signum()!=0)a.put(i,v.get(i));return new RationalExterior(half,a);}
    private RationalVector coordinates(RationalExterior e){Rational[] v=FiniteAssociativeElement.zeros(dimension());for(Map.Entry<Integer,Rational> t:e.coefficients().entrySet())v[t.getKey()]=t.getValue();return new RationalVector(v);}
    private RationalVector gammaVector(RationalVector v,int axis){if(axis<0||axis>=2*half)throw MathFailure.undefined("Split gamma index out of range");Rational[] e=FiniteAssociativeElement.zeros(half);e[axis%half]=Rational.ONE;RationalVector unit=new RationalVector(e);RationalExterior w=exterior(v);return coordinates(RationalExterior.fromVector(unit).wedge(w).add(w.interior(unit).scale(Rational.of(axis<half?1:-1))));}
    public SplitSpinorState gamma(int axis){return new SplitSpinorState(half,gammaVector(real,axis),gammaVector(imaginary,axis));}
    public SplitSpinorState add(SplitSpinorState b){if(half!=b.half)throw MathFailure.undefined("Split spinor signatures differ");return new SplitSpinorState(half,real.add(b.real),imaginary.add(b.imaginary));}
    public SplitSpinorState scale(RationalComplex z){return new SplitSpinorState(half,real.scale(z.real).add(imaginary.scale(z.imaginary.negate())),real.scale(z.imaginary).add(imaginary.scale(z.real)));}
    public SplitSpinorState conjugate(){return new SplitSpinorState(half,real,imaginary.scale(Rational.of(-1)));}
    public boolean majorana(){return imaginary.equals(new RationalVector(FiniteAssociativeElement.zeros(dimension())));}
    public SplitSpinorState chirality(){return new SplitSpinorState(half,coordinates(exterior(real).gradeInvolution()),coordinates(exterior(imaginary).gradeInvolution()));}
    public SplitSpinorState weyl(boolean positive){return add(chirality().scale(new RationalComplex(Rational.of(positive?1:-1),Rational.ZERO))).scale(new RationalComplex(Rational.of(1,2),Rational.ZERO));}
    public boolean isWeyl(boolean positive){return equals(weyl(positive));}
    public RationalComplex innerProduct(SplitSpinorState b){if(half!=b.half)throw MathFailure.undefined("Spinor inner-product signatures differ");return new RationalComplex(real.dot(b.real).add(imaginary.dot(b.imaginary)),real.dot(b.imaginary).subtract(imaginary.dot(b.real)));}
    public SplitSpinorState cliffordAction(RationalClifford a){
        if(!quadratic().equals(a.quadratic()))throw MathFailure.undefined("Only the canonical split-signature Clifford presentation acts on this spinor");SplitSpinorState out=scale(new RationalComplex(Rational.ZERO,Rational.ZERO));
        for(Map.Entry<Integer,Rational> t:a.coordinates().coefficients().entrySet()){SplitSpinorState v=this;for(int i=2*half-1;i>=0;i--)if((t.getKey()&(1<<i))!=0)v=v.gamma(i);out=out.add(v.scale(new RationalComplex(t.getValue(),Rational.ZERO)));}return out;
    }
    public SplitSpinorState pinAction(RationalPinVersor p){return cliffordAction(p.value());}
    public RationalMatrix representation(RationalClifford a){int n=dimension();Rational[][] matrix=new Rational[n][n];for(int j=0;j<n;j++){Rational[] e=FiniteAssociativeElement.zeros(n);e[j]=Rational.ONE;SplitSpinorState v=new SplitSpinorState(half,new RationalVector(e),new RationalVector(FiniteAssociativeElement.zeros(n))).cliffordAction(a);for(int i=0;i<n;i++)matrix[i][j]=v.real.get(i);}return new RationalMatrix(matrix);}
    public RationalMatrix gammaMatrix(int axis){if(axis<0||axis>=2*half)throw MathFailure.undefined("Gamma index out of range");return representation(RationalClifford.basis(quadratic(),1<<axis));}
    public RationalMatrix chiralityMatrix(){int n=dimension();Rational[][] a=new Rational[n][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);for(int i=0;i<n;i++)a[i][i]=Rational.of((Integer.bitCount(i)&1)==0?1:-1);return new RationalMatrix(a);}
    /** Supplied constant spin-connection coefficient d(rho)(omega), for omega^T Q+Q omega=0. Not a manifold connection. */
    public RationalMatrix spinConnection(RationalMatrix omega){
        int n=2*half;if(omega.rows()!=n||omega.columns()!=n)throw MathFailure.undefined("Orthogonal Lie-generator shape mismatch");RationalVector q=quadratic();
        for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(q.get(i).multiply(omega.get(i,j)).add(q.get(j).multiply(omega.get(j,i))).signum()!=0)throw MathFailure.undefined("Connection coefficient is not in so(Q)");
        RationalMatrix out=RationalMatrix.identity(dimension()).scale(Rational.ZERO);for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(omega.get(i,j).signum()!=0)out=out.add(gammaMatrix(i).multiply(gammaMatrix(j)).scale(omega.get(i,j).multiply(q.get(j)).multiply(Rational.of(1,4))));return out;
    }
    public boolean verifyMinimalRepresentation(){int n=dimension(),aDim=1<<(2*half);Rational[][] span=new Rational[n*n][aDim];for(int mask=0;mask<aDim;mask++){RationalMatrix image=representation(RationalClifford.basis(quadratic(),mask));for(int i=0;i<n;i++)for(int j=0;j<n;j++)span[i*n+j][mask]=image.get(i,j);}return new RationalMatrix(span).rank()==n*n;}
    @Override public boolean equals(Object o){return o instanceof SplitSpinorState&&half==((SplitSpinorState)o).half&&real.equals(((SplitSpinorState)o).real)&&imaginary.equals(((SplitSpinorState)o).imaginary);}
    @Override public int hashCode(){return Objects.hash(half,real,imaginary);}
    @Override public String toString(){return "SplitSpinor(Cl("+half+","+half+"),real="+real+",imag="+imaginary+")";}
}
