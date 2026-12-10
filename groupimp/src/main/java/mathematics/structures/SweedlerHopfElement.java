package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** The Taft/Sweedler quantum Hopf algebra H4 at q=-1, basis (1,g,x,gx). */
public final class SweedlerHopfElement implements Serializable {
    private static final long serialVersionUID=1L;
    private static final FiniteAssociativeElement.Presentation PRESENTATION=createPresentation();
    private final RationalVector coefficients;
    private static FiniteAssociativeElement.Presentation createPresentation() {
        Rational[] t=FiniteAssociativeElement.zeros(64);
        for(int a=0;a<4;a++) for(int b=0;b<4;b++) if(a/2+b/2<2) t[(productIndex(a,b)*4+a)*4+b]=Rational.of(productSign(a,b));
        return new FiniteAssociativeElement.Presentation(new RationalTensor(new int[]{4,4,4},t));
    }
    private static int productIndex(int a,int b) { return ((a&1)^(b&1))+2*(a/2+b/2); }
    private static int productSign(int a,int b) { return ((a/2)*(b&1)&1)==0?1:-1; }
    public SweedlerHopfElement(RationalVector coefficients) { this.coefficients=Objects.requireNonNull(coefficients); if(coefficients.dimension()!=4)throw MathFailure.invalid("H4 needs coordinates (1,g,x,gx)"); }
    public static SweedlerHopfElement basis(int i) { return new SweedlerHopfElement(PRESENTATION.basis(i).coefficients()); }
    public RationalVector coefficients() { return coefficients; }
    public FiniteAssociativeElement associative() { return new FiniteAssociativeElement(PRESENTATION,coefficients); }
    public SweedlerHopfElement add(SweedlerHopfElement b) { return new SweedlerHopfElement(coefficients.add(b.coefficients)); }
    public SweedlerHopfElement scale(Rational q) { return new SweedlerHopfElement(coefficients.scale(q)); }
    public SweedlerHopfElement multiply(SweedlerHopfElement b) { return new SweedlerHopfElement(associative().multiply(b.associative()).coefficients()); }
    public Rational counit() { return coefficients.get(0).add(coefficients.get(1)); }
    public SweedlerHopfElement antipode() { return new SweedlerHopfElement(new RationalVector(coefficients.get(0),coefficients.get(1),coefficients.get(3).negate(),coefficients.get(2))); }
    public RationalTensor coproduct() {
        Rational[] a=FiniteAssociativeElement.zeros(16); a[0]=coefficients.get(0); a[5]=coefficients.get(1);
        a[2]=coefficients.get(2); a[9]=coefficients.get(2); a[7]=coefficients.get(3); a[12]=coefficients.get(3);
        return new RationalTensor(new int[]{4,4},a);
    }
    public static RationalTensor universalR() { Rational[] a=FiniteAssociativeElement.zeros(16); Rational h=Rational.ONE.divide(Rational.of(2)); a[0]=h;a[1]=h;a[4]=h;a[5]=h.negate();return new RationalTensor(new int[]{4,4},a); }
    private static int pow4(int n) { return 1<<(2*n); }
    private static int[] digits(int a,int n) { int[] d=new int[n]; for(int i=n-1;i>=0;i--) { d[i]=a&3;a>>=2; }return d; }
    private static Rational[] data(RationalTensor t) { int n=1;for(int s:t.shape())n*=s;Rational[] a=FiniteAssociativeElement.zeros(n);int order=t.order();for(int i=0;i<n;i++)a[i]=t.get(digits(i,order));return a; }
    private static Rational[] multiplyTensor(Rational[] a,Rational[] b,int n) {
        Rational[] out=FiniteAssociativeElement.zeros(pow4(n));
        for(int i=0;i<a.length;i++) if(a[i].signum()!=0) for(int j=0;j<b.length;j++) if(b[j].signum()!=0) {
            int[] x=digits(i,n),y=digits(j,n); int index=0,sign=1;boolean zero=false;
            for(int k=0;k<n;k++) { if(x[k]/2+y[k]/2>=2) {zero=true;break;} index=index*4+productIndex(x[k],y[k]); sign*=productSign(x[k],y[k]); }
            if(!zero)out[index]=out[index].add(a[i].multiply(b[j]).multiply(Rational.of(sign)));
        }return out;
    }
    private static Rational[] deltaLeg(Rational[] a,int first) {
        Rational[] out=FiniteAssociativeElement.zeros(64);
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) if(a[i*4+j].signum()!=0) {
            RationalTensor d=basis(first==0?i:j).coproduct(); for(int k=0;k<4;k++) for(int l=0;l<4;l++) {
                int index=first==0?(k*4+l)*4+j:(i*4+k)*4+l;
                out[index]=out[index].add(a[i*4+j].multiply(d.get(k,l)));
            }
        }return out;
    }
    private static Rational[] placeR(int a,int b) {
        Rational[] out=FiniteAssociativeElement.zeros(64);RationalTensor r=universalR();for(int i=0;i<4;i++)for(int j=0;j<4;j++) {int[] d=new int[3];d[a]=i;d[b]=j;out[(d[0]*4+d[1])*4+d[2]]=r.get(i,j);}return out;
    }
    public boolean verifyHopf() {
        for(int i=0;i<4;i++) {
            SweedlerHopfElement a=basis(i);Rational[] d=data(a.coproduct());
            if(!Arrays.equals(deltaLeg(d,0),deltaLeg(d,1)))return false;
            SweedlerHopfElement left=basis(0).scale(Rational.ZERO),right=left,cl=left,cr=left;
            for(int j=0;j<4;j++)for(int k=0;k<4;k++) {Rational c=d[4*j+k];left=left.add(basis(j).antipode().multiply(basis(k)).scale(c));right=right.add(basis(j).multiply(basis(k).antipode()).scale(c));cl=cl.add(basis(k).scale(c.multiply(basis(j).counit())));cr=cr.add(basis(j).scale(c.multiply(basis(k).counit())));}
            if(!left.equals(basis(0).scale(a.counit()))||!right.equals(left)||!cl.equals(a)||!cr.equals(a))return false;
            for(int j=0;j<4;j++)if(!Arrays.equals(data(a.multiply(basis(j)).coproduct()),multiplyTensor(d,data(basis(j).coproduct()),2))||!a.multiply(basis(j)).counit().equals(a.counit().multiply(basis(j).counit())))return false;
        }return true;
    }
    public boolean verifyQuasitriangular() {
        Rational[] r=data(universalR()),one=FiniteAssociativeElement.zeros(16);one[0]=Rational.ONE;
        Rational[] flipped=FiniteAssociativeElement.zeros(16);for(int i=0;i<4;i++)for(int j=0;j<4;j++)flipped[4*j+i]=r[4*i+j];
        if(!Arrays.equals(multiplyTensor(flipped,r,2),one))return false;
        for(int a=0;a<4;a++) {Rational[] d=data(basis(a).coproduct()),op=FiniteAssociativeElement.zeros(16);for(int i=0;i<4;i++)for(int j=0;j<4;j++)op[4*j+i]=d[4*i+j];if(!Arrays.equals(multiplyTensor(r,d,2),multiplyTensor(op,r,2)))return false;}
        Rational[] r12=placeR(0,1),r13=placeR(0,2),r23=placeR(1,2);
        return Arrays.equals(deltaLeg(r,0),multiplyTensor(r13,r23,3))&&Arrays.equals(deltaLeg(r,1),multiplyTensor(r13,r12,3))&&Arrays.equals(multiplyTensor(multiplyTensor(r12,r13,3),r23,3),multiplyTensor(multiplyTensor(r23,r13,3),r12,3));
    }
    public RationalMatrix fundamentalAction() {
        Rational a=coefficients.get(0),g=coefficients.get(1),x=coefficients.get(2).add(coefficients.get(3));return new RationalMatrix(new Rational[][]{{a.add(g),x},{Rational.ZERO,a.subtract(g)}});
    }
    private static RationalMatrix kron(RationalMatrix a,RationalMatrix b) {Rational[][] m=new Rational[a.rows()*b.rows()][a.columns()*b.columns()];for(int i=0;i<a.rows();i++)for(int j=0;j<a.columns();j++)for(int k=0;k<b.rows();k++)for(int l=0;l<b.columns();l++)m[i*b.rows()+k][j*b.columns()+l]=a.get(i,j).multiply(b.get(k,l));return new RationalMatrix(m);}
    public RationalMatrix tensorAction() {
        RationalMatrix out=RationalMatrix.identity(4).scale(Rational.ZERO);RationalTensor d=coproduct();for(int i=0;i<4;i++)for(int j=0;j<4;j++)if(d.get(i,j).signum()!=0)out=out.add(kron(basis(i).fundamentalAction(),basis(j).fundamentalAction()).scale(d.get(i,j)));return out;
    }
    public RationalMatrix fundamentalBraiding() {
        RationalMatrix r=RationalMatrix.identity(4).scale(Rational.ZERO);RationalTensor t=universalR();for(int i=0;i<4;i++)for(int j=0;j<4;j++)if(t.get(i,j).signum()!=0)r=r.add(kron(basis(i).fundamentalAction(),basis(j).fundamentalAction()).scale(t.get(i,j)));
        Rational[][] p=new Rational[4][4];for(Rational[] row:p)Arrays.fill(row,Rational.ZERO);for(int i=0;i<2;i++)for(int j=0;j<2;j++)p[2*j+i][2*i+j]=Rational.ONE;return new RationalMatrix(p).multiply(r);
    }
    public static Rational qInteger(Rational q,int n) {if(q.signum()==0||n<0||n>32)throw MathFailure.undefined("Gaussian q-polynomials require nonzero q and 0<=n<=32");Rational sum=Rational.ZERO,p=Rational.ONE;for(int i=0;i<n;i++){sum=sum.add(p);p=p.multiply(q);}return sum;}
    public static Rational qFactorial(Rational q,int n) {qInteger(q,n);Rational p=Rational.ONE;for(int i=1;i<=n;i++)p=p.multiply(qInteger(q,i));return p;}
    public static Rational qBinomial(Rational q,int n,int k) {qInteger(q,n);if(k<0||k>n)throw MathFailure.undefined("Gaussian binomial needs 0<=k<=n");Rational[] c=FiniteAssociativeElement.zeros(n+1);c[0]=Rational.ONE;for(int i=1;i<=n;i++)for(int j=i;j>=1;j--) {Rational power=Rational.ONE;for(int p=0;p<i-j;p++)power=power.multiply(q);c[j]=c[j].add(power.multiply(c[j-1]));}return c[k];}
    @Override public boolean equals(Object o) {return o instanceof SweedlerHopfElement&&coefficients.equals(((SweedlerHopfElement)o).coefficients);}
    @Override public int hashCode() {return coefficients.hashCode();}
    @Override public String toString() {return "TaftH4(q=-1,"+coefficients+")";}
}
