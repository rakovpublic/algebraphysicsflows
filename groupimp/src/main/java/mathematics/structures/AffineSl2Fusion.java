package mathematics.structures;

import mathematics.calculus.Polynomial;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;

/**
 * G8/G9 x G4: affine sl2 at positive integer level k.  The modular S-matrix S_ab = sqrt(2/(k+2)) sin(pi(a+1)(b+1)/(k+2))
 * is represented exactly in the cyclotomic field Q(zeta), zeta = exp(i pi/(k+2)) a primitive 2(k+2)-th root of unity,
 * via sin(pi x/(k+2)) = (zeta^x - zeta^{-x})/(2i).  Verlinde's formula N_ab^c = sum_d S_ad S_bd conj(S_cd)/S_0d is
 * evaluated exactly in Q(zeta) (the i's and square roots cancel), and the result is certified to be a rational integer.
 */
public final class AffineSl2Fusion implements java.io.Serializable {
    private AffineSl2Fusion() {}
    /** Cyclotomic polynomial Phi_n by exact division of x^n - 1. */
    public static Polynomial cyclotomic(int n) { Rational[] c=new Rational[n+1]; Arrays.fill(c,Rational.ZERO); c[0]=Rational.of(-1); c[n]=Rational.ONE; Polynomial p=new Polynomial(c); for(int d=1;d<n;d++) if(n%d==0) p=p.divideExact(cyclotomic(d)); return p; }
    static int phi(int n) { int r=n; for(int p=2,m=n;p<=m;p++) if(m%p==0) { while(m%p==0) m/=p; r-=r/p; } return r; }
    /** Fusion coefficients N[a][b][c] for a,b,c in 0..k, computed with Verlinde's formula in Q(zeta_{2(k+2)}). */
    public static int[][][] verlinde(int k) {
        if(k<1) throw MathFailure.undefined("Level must be a positive integer"); int n=2*(k+2); if(phi(n)>NumberFieldElement.MAX_DEGREE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Cyclotomic degree exceeds 24");
        NumberFieldElement.Field K=new NumberFieldElement.Field(cyclotomic(n)); NumberFieldElement z=K.generator(),zi=z.inverse();
        NumberFieldElement[] zp=new NumberFieldElement[n]; zp[0]=K.constant(Rational.ONE); for(int i=1;i<n;i++) zp[i]=zp[i-1].multiply(z);
        int m=k+1; NumberFieldElement[][] A=new NumberFieldElement[m][m]; // A_ad = zeta^{x} - zeta^{-x}, x=(a+1)(d+1)
        for(int a=0;a<m;a++) for(int d=0;d<m;d++) { int x=((a+1)*(d+1))%n; A[a][d]=zp[x].subtract(zp[(n-x)%n]); }
        int[][][] N=new int[m][m][m]; Rational pref=Rational.of(2).divide(Rational.of(k+2)).multiply(Rational.of(-1,4));
        for(int a=0;a<m;a++) for(int b=0;b<m;b++) for(int c=0;c<m;c++) { NumberFieldElement s=K.constant(Rational.ZERO);
            for(int d=0;d<m;d++) s=s.add(A[a][d].multiply(A[b][d]).multiply(A[c][d]).divide(A[0][d])); s=s.scale(pref);
            if(!s.isRational()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Verlinde number is not rational"); Rational q=s.coordinates().get(0); if(!q.denominator().equals(java.math.BigInteger.ONE)||q.signum()<0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Verlinde number is not a nonnegative integer: "+q); N[a][b][c]=q.numerator().intValueExact(); }
        return N;
    }
    /** Independent oracle (Gepner-Witten / Kac-Walton): N_ab^c = 1 iff |a-b|<=c<=min(a+b, 2k-a-b) and a+b+c even. */
    public static int kacWalton(int k,int a,int b,int c) { return (Math.abs(a-b)<=c&&c<=Math.min(a+b,2*k-a-b)&&(a+b+c)%2==0)?1:0; }
}
