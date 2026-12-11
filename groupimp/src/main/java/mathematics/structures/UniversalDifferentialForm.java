package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Normalized universal forms Omega^n(A)=A tensor (A/Q1)^n of a validated finite Q-algebra. */
public final class UniversalDifferentialForm implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteAssociativeElement.Presentation algebra;
    private final int degree;
    private final RationalVector coefficients;
    private static final class Work { int count; void spend() { if(++count>1000000) throw limit("Universal-form product work budget exceeded"); } }
    private static MathFailure limit(String s) { return new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,s); }
    public UniversalDifferentialForm(FiniteAssociativeElement.Presentation algebra,int degree,RationalVector coefficients) {
        this.algebra=Objects.requireNonNull(algebra); this.degree=degree;
        if(degree<0) throw MathFailure.invalid("Universal-form degree must be nonnegative");
        if(degree>4) throw limit("Universal-form degree bound is four");
        this.coefficients=Objects.requireNonNull(coefficients);
        if(coefficients.dimension()!=size(degree)) throw MathFailure.invalid("Universal-form coordinate count mismatch");
    }
    public FiniteAssociativeElement.Presentation presentation() { return algebra; }
    public int degree() { return degree; }
    public RationalVector coefficients() { return coefficients; }
    private int size(int n) { if(n<0)return 0; long v=algebra.dimension(); for(int i=0;i<n;i++) v*=algebra.dimension()-1; if(v>4096) throw limit("Universal-form basis bound is 4096"); return (int)v; }
    private int[] decode(int index,int n) { int[] a=new int[n+1]; for(int i=n;i>0;i--) { a[i]=index%(algebra.dimension()-1)+1; index/=algebra.dimension()-1; } a[0]=index; return a; }
    private int encode(int[] a) { int v=a[0]; for(int i=1;i<a.length;i++) { if(a[i]==0)return -1; v=v*(algebra.dimension()-1)+a[i]-1; } return v; }
    private void put(Rational[] out,int[] a,Rational value) { int i=encode(a); if(i>=0)out[i]=out[i].add(value); }
    public static UniversalDifferentialForm fromElement(FiniteAssociativeElement a) { return new UniversalDifferentialForm(a.presentation(),0,a.coefficients()); }
    public FiniteAssociativeElement toElement() { if(degree!=0)throw MathFailure.undefined("Only degree-zero universal forms are algebra elements"); return new FiniteAssociativeElement(algebra,coefficients); }
    private void same(UniversalDifferentialForm b) { if(!algebra.equals(b.algebra)) throw MathFailure.undefined("Universal-form algebra presentations differ"); }
    public UniversalDifferentialForm add(UniversalDifferentialForm b) { same(b); if(degree!=b.degree)throw MathFailure.undefined("Homogeneous universal-form degrees differ"); return new UniversalDifferentialForm(algebra,degree,coefficients.add(b.coefficients)); }
    public UniversalDifferentialForm scale(Rational c) { return new UniversalDifferentialForm(algebra,degree,coefficients.scale(c)); }
    private static void merge(Map<List<Integer>,Rational> m,int[] tuple,Rational c) {
        if(c.signum()==0)return; List<Integer> key=new ArrayList<>(); for(int a:tuple)key.add(a);
        Rational value=m.getOrDefault(key,Rational.ZERO).add(c); if(value.signum()==0)m.remove(key); else m.put(key,value);
    }
    /** Move a right coefficient through da using (da)b=d(ab)-a db, without commuting a and b. */
    private Map<List<Integer>,Rational> rightCoefficient(int[] a,int b,Work work) {
        Map<List<Integer>,Rational> out=new HashMap<>(); int p=a.length-1;
        if(p==0) { for(int o=0;o<algebra.dimension();o++) { work.spend(); merge(out,new int[]{o},algebra.c(o,a[0],b)); } return out; }
        for(int o=1;o<algebra.dimension();o++) { work.spend(); int[] t=a.clone(); t[p]=o; merge(out,t,algebra.c(o,a[p],b)); }
        if(b!=0) for(Map.Entry<List<Integer>,Rational> entry:rightCoefficient(Arrays.copyOf(a,p),a[p],work).entrySet()) {
            int[] t=new int[p+1]; for(int i=0;i<p;i++)t[i]=entry.getKey().get(i); t[p]=b; merge(out,t,entry.getValue().negate());
        }
        return out;
    }
    public UniversalDifferentialForm multiply(UniversalDifferentialForm b) {
        same(b); int n=degree+b.degree; if(n>4)throw limit("Universal product output exceeds degree four"); Rational[] out=FiniteAssociativeElement.zeros(size(n)); Work work=new Work();
        for(int i=0;i<coefficients.dimension();i++) if(coefficients.get(i).signum()!=0) for(int j=0;j<b.coefficients.dimension();j++) if(b.coefficients.get(j).signum()!=0) {
            int[] x=decode(i,degree),y=decode(j,b.degree); Rational c=coefficients.get(i).multiply(b.coefficients.get(j));
            for(Map.Entry<List<Integer>,Rational> entry:rightCoefficient(x,y[0],work).entrySet()) {
                int[] word=new int[n+1]; for(int k=0;k<=degree;k++)word[k]=entry.getKey().get(k); for(int k=1;k<=b.degree;k++)word[degree+k]=y[k]; put(out,word,c.multiply(entry.getValue()));
            }
        }
        return new UniversalDifferentialForm(algebra,n,new RationalVector(out));
    }
    public UniversalDifferentialForm differential() {
        if(degree==4)throw limit("Universal differential output exceeds degree four"); Rational[] out=FiniteAssociativeElement.zeros(size(degree+1));
        for(int i=0;i<coefficients.dimension();i++) if(coefficients.get(i).signum()!=0) { int[] a=decode(i,degree),word=new int[degree+2]; System.arraycopy(a,0,word,1,a.length); put(out,word,coefficients.get(i)); }
        return new UniversalDifferentialForm(algebra,degree+1,new RationalVector(out));
    }
    private RationalVector b(RationalVector v,int n) {
        Rational[] out=FiniteAssociativeElement.zeros(size(n-1)); if(n==0)return new RationalVector(out);
        for(int i=0;i<v.dimension();i++) if(v.get(i).signum()!=0) {
            int[] a=decode(i,n);
            for(int j=0;j<=n;j++) for(int o=0;o<algebra.dimension();o++) {
                int[] t=new int[n]; Rational c;
                if(j<n) { for(int k=0;k<j;k++)t[k]=a[k]; t[j]=o; for(int k=j+1;k<n;k++)t[k]=a[k+1]; c=algebra.c(o,a[j],a[j+1]); }
                else { t[0]=o; for(int k=1;k<n;k++)t[k]=a[k]; c=algebra.c(o,a[n],a[0]); }
                put(out,t,v.get(i).multiply(c).multiply(Rational.of((j&1)==0?1:-1)));
            }
        }
        return new RationalVector(out);
    }
    private RationalVector B(RationalVector v,int n) {
        Rational[] out=FiniteAssociativeElement.zeros(size(n+1));
        for(int i=0;i<v.dimension();i++) if(v.get(i).signum()!=0) { int[] a=decode(i,n); for(int j=0;j<=n;j++) { int[] t=new int[n+2]; for(int k=0;k<=n;k++)t[k+1]=a[(j+k)%(n+1)]; put(out,t,v.get(i).multiply(Rational.of(((n*j)&1)==0?1:-1))); } }
        return new RationalVector(out);
    }
    public UniversalDifferentialForm boundary() { if(degree==0)throw MathFailure.undefined("b_0 has target the zero space outside this nonnegative carrier"); return new UniversalDifferentialForm(algebra,degree-1,b(coefficients,degree)); }
    public UniversalDifferentialForm connes() { if(degree==4)throw limit("Connes output exceeds degree four"); return new UniversalDifferentialForm(algebra,degree+1,B(coefficients,degree)); }
    private RationalMatrix boundaryMatrix(int n) {
        int cols=size(n),rows=size(n-1); if(cols>512||rows>512)throw limit("Dense homology matrix bound is 512"); Rational[][] a=new Rational[Math.max(1,rows)][Math.max(1,cols)]; for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);
        for(int j=0;j<cols;j++) { Rational[] e=FiniteAssociativeElement.zeros(cols);e[j]=Rational.ONE;RationalVector image=b(new RationalVector(e),n);for(int i=0;i<rows;i++)a[i][j]=image.get(i); } return new RationalMatrix(a);
    }
    public int hochschildDimension(int n) { if(n<0||n>3)throw MathFailure.undefined("HH supported through degree three"); return size(n)-boundaryMatrix(n).rank()-boundaryMatrix(n+1).rank(); }
    private int totalSize(int n) { int size=0; for(int p=0;n-2*p>=0;p++)size+=size(n-2*p); return size; }
    private RationalMatrix cyclicBoundary(int n) {
        int cols=totalSize(n),rows=n==0?0:totalSize(n-1); if(cols>512||rows>512)throw limit("Dense cyclic matrix bound is 512"); Rational[][] out=new Rational[Math.max(1,rows)][Math.max(1,cols)]; for(Rational[] row:out)Arrays.fill(row,Rational.ZERO);
        int sourceOffset=0;
        for(int p=0;n-2*p>=0;p++) { int k=n-2*p,dim=size(k),offset=0; for(int q=0;q<p;q++)offset+=size(n-1-2*q); int previous=offset-(p>0?size(k+1):0);
            for(int j=0;j<dim;j++) { Rational[] e=FiniteAssociativeElement.zeros(dim);e[j]=Rational.ONE;RationalVector v=new RationalVector(e);
                if(k>0) { RationalVector image=b(v,k);for(int i=0;i<image.dimension();i++)out[offset+i][sourceOffset+j]=image.get(i); }
                if(p>0) { RationalVector image=B(v,k);for(int i=0;i<image.dimension();i++)out[previous+i][sourceOffset+j]=image.get(i); }
            } sourceOffset+=dim;
        }
        return new RationalMatrix(out);
    }
    public int cyclicDimension(int n) { if(n<0||n>3)throw MathFailure.undefined("HC supported through degree three"); return totalSize(n)-cyclicBoundary(n).rank()-cyclicBoundary(n+1).rank(); }
    @Override public boolean equals(Object o) { return o instanceof UniversalDifferentialForm&&degree==((UniversalDifferentialForm)o).degree&&algebra.equals(((UniversalDifferentialForm)o).algebra)&&coefficients.equals(((UniversalDifferentialForm)o).coefficients); }
    @Override public int hashCode() { return Objects.hash(algebra,degree,coefficients); }
    @Override public String toString() { return "UniversalOmega(degree="+degree+",A="+algebra+",coefficients="+coefficients+")"; }
}
