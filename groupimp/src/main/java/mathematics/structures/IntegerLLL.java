package mathematics.structures;

import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;

/**
 * Exact integral LLL reduction (Cohen, A Course in Computational Algebraic Number Theory, Alg. 2.6.7, delta=3/4)
 * on linearly independent integer row vectors.  All Gram-Schmidt data are kept as exact integers d_i and lambda_ij,
 * so no rounding error is possible; the output basis generates the same lattice.
 */
public final class IntegerLLL implements java.io.Serializable {
    private IntegerLLL() {}
    public static BigInteger[][] reduce(BigInteger[][] input) {
        int n=input.length; if(n==0) return new BigInteger[0][]; int m=input[0].length;
        BigInteger[][] b=new BigInteger[n+1][]; for(int i=0;i<n;i++) { if(input[i].length!=m) throw MathFailure.invalid("Ragged lattice basis"); b[i+1]=input[i].clone(); }
        BigInteger[] d=new BigInteger[n+1]; BigInteger[][] lam=new BigInteger[n+1][n+1]; for(BigInteger[] r:lam) Arrays.fill(r,BigInteger.ZERO);
        d[0]=BigInteger.ONE; d[1]=dot(b[1],b[1]); if(d[1].signum()==0) throw MathFailure.invalid("Zero lattice vector");
        int k=2,kmax=1; long guard=0;
        while(k<=n) {
            if(++guard>5_000_000L) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"LLL iteration budget exceeded");
            if(k>kmax) { kmax=k; for(int j=1;j<=k;j++) { BigInteger u=dot(b[k],b[j]); for(int i=1;i<=j-1;i++) u=d[i].multiply(u).subtract(lam[k][i].multiply(lam[j][i])).divide(d[i-1]); if(j<k) lam[k][j]=u; else { d[k]=u; if(u.signum()==0) throw MathFailure.invalid("Lattice vectors are linearly dependent"); } } }
            red(b,lam,d,k,k-1);
            BigInteger lhs=BigInteger.valueOf(4).multiply(d[k]).multiply(d[k-2]), rhs=BigInteger.valueOf(3).multiply(d[k-1]).multiply(d[k-1]).subtract(BigInteger.valueOf(4).multiply(lam[k][k-1]).multiply(lam[k][k-1]));
            if(lhs.compareTo(rhs)<0) {
                BigInteger[] t=b[k]; b[k]=b[k-1]; b[k-1]=t; for(int j=1;j<=k-2;j++) { BigInteger x=lam[k][j]; lam[k][j]=lam[k-1][j]; lam[k-1][j]=x; }
                BigInteger l=lam[k][k-1]; BigInteger B=d[k-2].multiply(d[k]).add(l.multiply(l)).divide(d[k-1]);
                for(int i=k+1;i<=kmax;i++) { BigInteger tt=lam[i][k]; lam[i][k]=d[k].multiply(lam[i][k-1]).subtract(l.multiply(tt)).divide(d[k-1]); lam[i][k-1]=B.multiply(tt).add(l.multiply(lam[i][k])).divide(d[k]); }
                d[k-1]=B; k=Math.max(2,k-1);
            } else { for(int l=k-2;l>=1;l--) red(b,lam,d,k,l); k++; }
        }
        BigInteger[][] out=new BigInteger[n][]; for(int i=0;i<n;i++) out[i]=b[i+1]; return out;
    }
    private static void red(BigInteger[][] b,BigInteger[][] lam,BigInteger[] d,int k,int l) {
        if(lam[k][l].abs().shiftLeft(1).compareTo(d[l])<=0) return;
        BigInteger q=roundDiv(lam[k][l],d[l]); for(int i=0;i<b[k].length;i++) b[k][i]=b[k][i].subtract(q.multiply(b[l][i]));
        lam[k][l]=lam[k][l].subtract(q.multiply(d[l])); for(int i=1;i<=l-1;i++) lam[k][i]=lam[k][i].subtract(q.multiply(lam[l][i]));
    }
    static BigInteger roundDiv(BigInteger a,BigInteger b) { BigInteger two=BigInteger.valueOf(2); BigInteger num=a.multiply(two).add(b); BigInteger den=b.multiply(two); BigInteger[] qr=num.divideAndRemainder(den); BigInteger q=qr[0]; if(qr[1].signum()<0) q=q.subtract(BigInteger.ONE); return q; }
    static BigInteger dot(BigInteger[] a,BigInteger[] b) { BigInteger s=BigInteger.ZERO; for(int i=0;i<a.length;i++) s=s.add(a[i].multiply(b[i])); return s; }
}
