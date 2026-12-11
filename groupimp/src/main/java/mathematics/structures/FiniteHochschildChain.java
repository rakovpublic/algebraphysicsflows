package mathematics.structures;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Normalized Hochschild mixed complex of Q[G]; C_n=A tensor (A/Q1)^n, n<=4, |G|<=4. */
public final class FiniteHochschildChain implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteGroupHopf context;
    private final int degree;
    private final RationalVector coefficients;
    public FiniteHochschildChain(FiniteGroupHopf context,int degree,RationalVector coefficients) {
        this.context=Objects.requireNonNull(context).scale(Rational.ZERO);
        if(context.isFunctionAlgebra()) throw MathFailure.undefined("Normalized basis currently uses Q[G], not its function dual");
        if(context.dimension()>4||degree>4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hochschild bound |G|<=4, chain degree<=4");
        if(degree<0) throw MathFailure.invalid("Chain degree must be nonnegative"); this.degree=degree;
        this.coefficients=Objects.requireNonNull(coefficients);
        if(coefficients.dimension()!=size(degree)) throw MathFailure.invalid("Normalized Hochschild coordinate dimension mismatch");
    }
    public int degree() { return degree; }
    public RationalVector coefficients() { return coefficients; }
    private int size(int k) {
        if(k<0) return 0; int size=context.dimension(); for(int j=0;j<k;j++) size*=context.dimension()-1; return size;
    }
    private static Rational[] zeros(int size) { Rational[] a=new Rational[size]; Arrays.fill(a,Rational.ZERO); return a; }
    private int[] decode(int index,int k) {
        int[] a=new int[k+1]; int radix=context.dimension()-1;
        for(int j=k;j>0;j--) { a[j]=index%radix+1; index/=radix; } a[0]=index; return a;
    }
    private int encode(int[] a) {
        int index=a[0],radix=context.dimension()-1;
        for(int j=1;j<a.length;j++) { if(a[j]==0) return -1; index=index*radix+a[j]-1; } return index;
    }
    private int product(int i,int j) {
        RationalVector v=context.basis(i).multiply(context.basis(j)).coefficients();
        for(int k=0;k<v.dimension();k++) if(v.get(k).equals(Rational.ONE)) return k;
        throw new IllegalStateException("Validated group basis product missing");
    }
    private void put(Rational[] out,int[] basis,Rational value) { int index=encode(basis); if(index>=0) out[index]=out[index].add(value); }
    private RationalVector b(RationalVector input,int k) {
        if(k==0) return new RationalVector(new Rational[0]);
        Rational[] out=zeros(size(k-1));
        for(int index=0;index<input.dimension();index++) if(input.get(index).signum()!=0) {
            int[] a=decode(index,k);
            for(int j=0;j<k;j++) {
                int[] t=new int[k]; for(int z=0;z<j;z++) t[z]=a[z]; t[j]=product(a[j],a[j+1]); for(int z=j+1;z<k;z++) t[z]=a[z+1];
                put(out,t,input.get(index).multiply(Rational.of(j%2==0?1:-1)));
            }
            int[] t=new int[k]; t[0]=product(a[k],a[0]); for(int z=1;z<k;z++) t[z]=a[z];
            put(out,t,input.get(index).multiply(Rational.of(k%2==0?1:-1)));
        }
        return new RationalVector(out);
    }
    private RationalVector connes(RationalVector input,int k) {
        Rational[] out=zeros(size(k+1));
        for(int index=0;index<input.dimension();index++) if(input.get(index).signum()!=0) {
            int[] a=decode(index,k);
            for(int i=0;i<=k;i++) {
                int[] t=new int[k+2]; t[0]=0;
                for(int j=0;j<=k;j++) t[j+1]=a[(i+j)%(k+1)];
                put(out,t,input.get(index).multiply(Rational.of((k*i)%2==0?1:-1)));
            }
        }
        return new RationalVector(out);
    }
    public FiniteHochschildChain boundary() {
        if(degree==0) throw MathFailure.undefined("C_-1 is outside the nonnegative chain carrier; b_0 is the zero map");
        return new FiniteHochschildChain(context,degree-1,b(coefficients,degree));
    }
    public FiniteHochschildChain connes() {
        if(degree==4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Connes B output exceeds chain degree 4");
        return new FiniteHochschildChain(context,degree+1,connes(coefficients,degree));
    }
    public FiniteHochschildChain add(FiniteHochschildChain other) {
        if(degree!=other.degree||!context.equals(other.context)) throw MathFailure.undefined("Hochschild chain contexts differ");
        return new FiniteHochschildChain(context,degree,coefficients.add(other.coefficients));
    }
    /** Matrix for b:C_k->C_(k-1), using one zero sentinel row/column only for rank calculations. */
    private RationalMatrix boundaryMatrix(int k) {
        int cols=size(k),rows=size(k-1); Rational[][] a=new Rational[Math.max(1,rows)][Math.max(1,cols)];
        for(Rational[] row:a) Arrays.fill(row,Rational.ZERO);
        for(int j=0;j<cols;j++) { Rational[] e=zeros(cols); e[j]=Rational.ONE; RationalVector v=b(new RationalVector(e),k); for(int i=0;i<rows;i++) a[i][j]=v.get(i); }
        return new RationalMatrix(a);
    }
    public int hochschildDimension(int k) {
        if(k<0||k>3) throw MathFailure.undefined("HH dimensions supported in degrees 0..3");
        return size(k)-boundaryMatrix(k).rank()-boundaryMatrix(k+1).rank();
    }
    private int totalSize(int n) { int out=0; for(int p=0;n-2*p>=0;p++) out+=size(n-2*p); return out; }
    private RationalMatrix cyclicBoundary(int n) {
        int cols=totalSize(n),rows=n==0?0:totalSize(n-1); Rational[][] out=new Rational[Math.max(1,rows)][Math.max(1,cols)];
        for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        int sourceOffset=0;
        for(int p=0;n-2*p>=0;p++) {
            int k=n-2*p,dimension=size(k),targetOffset=0;
            for(int q=0;q<p;q++) targetOffset+=size(n-1-2*q);
            int previousOffset=targetOffset-(p>0?size(k+1):0);
            for(int j=0;j<dimension;j++) {
                Rational[] e=zeros(dimension); e[j]=Rational.ONE; RationalVector v=new RationalVector(e);
                if(k>0) { RationalVector image=b(v,k); for(int i=0;i<image.dimension();i++) out[targetOffset+i][sourceOffset+j]=image.get(i); }
                if(p>0) { RationalVector image=connes(v,k); for(int i=0;i<image.dimension();i++) out[previousOffset+i][sourceOffset+j]=image.get(i); }
            }
            sourceOffset+=dimension;
        }
        return new RationalMatrix(out);
    }
    public int cyclicDimension(int k) {
        if(k<0||k>3) throw MathFailure.undefined("HC dimensions supported in degrees 0..3");
        return totalSize(k)-cyclicBoundary(k).rank()-cyclicBoundary(k+1).rank();
    }
    @Override public boolean equals(Object o) { return o instanceof FiniteHochschildChain&&degree==((FiniteHochschildChain)o).degree&&context.equals(((FiniteHochschildChain)o).context)&&coefficients.equals(((FiniteHochschildChain)o).coefficients); }
    @Override public int hashCode() { return Objects.hash(context,degree,coefficients); }
    @Override public String toString() { return "NormalizedHochschild(degree="+degree+",G="+context+",c="+coefficients+")"; }
}
