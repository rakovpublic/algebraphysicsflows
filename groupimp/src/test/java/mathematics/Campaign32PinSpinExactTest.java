package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** A1/A2: reflection factorisation, spinor norm, Clifford/Pin/Spin recognition and Clifford Brauer classes vs Bott periodicity. */
public class Campaign32PinSpinExactTest {
    static RationalMatrix diag(long... d){ long[][] a=new long[d.length][d.length]; for(int i=0;i<d.length;i++) a[i][i]=d[i]; return matrix(a); }
    static RationalMatrix refl(RationalMatrix b,RationalVector r){ int n=b.rows(); Rational qq=r.dot(b.multiply(r)); RationalVector br=b.multiply(r); Rational[][] m=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=q(i==j?1:0).subtract(q(2).multiply(r.get(i)).multiply(br.get(j)).divide(qq)); return new RationalMatrix(m); }
    static boolean isSquare(Rational x){ if(x.signum()<=0) return false; BigInteger a=x.numerator().sqrt(),b=x.denominator().sqrt(); return a.multiply(a).equals(x.numerator())&&b.multiply(b).equals(x.denominator()); }
    @Test public void reflectionFactorisationAndSpinorNormOfRandomIsometries(){
        Random rnd=new Random(19);
        RationalMatrix[] grams={diag(1,2,-3,5),diag(1,1,1),matrix(new long[][]{{2,1,0},{1,2,1},{0,1,2}}),diag(1,-1,1,-1,2),diag(3,-7)};
        for(RationalMatrix b:grams){ QuadraticSpaceElement.Space s=new QuadraticSpaceElement.Space(b); int n=b.rows();
            for(int t=0;t<8;t++){ RationalMatrix a=RationalMatrix.identity(n); Rational prod=q(1); int k=1+rnd.nextInt(5);
                for(int i=0;i<k;i++){ Rational[] v=new Rational[n]; for(int j=0;j<n;j++) v[j]=q(rnd.nextInt(7)-3); RationalVector r=new RationalVector(v); Rational qq=r.dot(b.multiply(r)); if(qq.signum()==0){i--;continue;} a=a.multiply(refl(b,r)); prod=prod.multiply(qq); }
                assertTrue(OrthogonalGroupTools.isIsometry(s,a)); List<RationalVector> f=OrthogonalGroupTools.reflectionFactorization(s,a); assertTrue(f.size()<=2*n);
                assertEquals(a.determinant().signum()>0?0:1,f.size()%2); // determinant = (-1)^k
                BigInteger sn=OrthogonalGroupTools.spinorNorm(s,a); assertTrue(isSquare(prod.divide(new Rational(sn,BigInteger.ONE)))); // spinor norm well defined mod squares
                RationalClifford ver=OrthogonalGroupTools.versor(s,a); RationalMatrix p=s.diagonalizingBasis();
                assertEquals(p.inverse().multiply(a).multiply(p),OrthogonalGroupTools.twistedAdjoint(ver)); assertTrue(isSquare(OrthogonalGroupTools.cliffordNorm(ver).divide(new Rational(sn,BigInteger.ONE)))); } }
    }
    @Test public void cliffordGroupRecognition(){
        RationalVector q4=v(1,1,1,1); RationalClifford one=RationalClifford.basis(q4,0);
        assertFalse(OrthogonalGroupTools.inCliffordGroup(one.add(RationalClifford.basis(q4,15)))); // 1+e1e2e3e4 is even but twists vectors out of V
        assertTrue(OrthogonalGroupTools.inSpin(RationalClifford.basis(q4,3)));
        RationalClifford r=one.add(RationalClifford.basis(q4,3)); assertTrue(OrthogonalGroupTools.inCliffordGroup(r)); assertEquals(q(2),OrthogonalGroupTools.cliffordNorm(r)); assertFalse(OrthogonalGroupTools.inPin(r));
        assertTrue(OrthogonalGroupTools.inPin(RationalClifford.basis(q4,1))); assertFalse(OrthogonalGroupTools.inSpin(RationalClifford.basis(q4,1)));
        assertFalse(OrthogonalGroupTools.inCliffordGroup(one.add(RationalClifford.basis(q4,1)))); // mixed parity
    }
    @Test public void realCliffordInvariantFollowsBottPeriodicity(){
        for(int p=0;p<=5;p++) for(int qn=0;qn<=5;qn++){ int n=p+qn; if(n==0||n>8) continue; long[] d=new long[n]; for(int i=0;i<n;i++) d[i]=i<p?1:-1;
            int inv=OrthogonalGroupTools.cliffordBrauerInvariant(new QuadraticSpaceElement.Space(diag(d)),BigInteger.ZERO);
            int pp=p,qq=qn; if(n%2==1){ pp=qn; qq=p-1; if(qq<0){ pp=0; qq=qn-1; } } // Cl^0_{p,q} = Cl_{q,p-1} (or Cl_{0,q-1} when p=0)
            int r=Math.floorMod(pp-qq,8); boolean real=r==0||r==1||r==2; assertEquals("Cl("+p+","+qn+")",real?1:-1,inv); }
        assertEquals(-1,OrthogonalGroupTools.cliffordBrauerInvariant(new QuadraticSpaceElement.Space(diag(-1,-1)),BigInteger.TWO)); // Hamilton quaternions ramify at 2 and infinity
        assertTrue(OrthogonalGroupTools.cliffordSplit(new QuadraticSpaceElement.Space(diag(1,-1)))); assertFalse(OrthogonalGroupTools.cliffordSplit(new QuadraticSpaceElement.Space(diag(-1,-1))));
        assertFalse(OrthogonalGroupTools.cliffordSplit(new QuadraticSpaceElement.Space(diag(3,5))));  // (3,5) ramifies at 3 and 5
        assertEquals(4,OrthogonalGroupTools.minimalModuleDimension(new QuadraticSpaceElement.Space(diag(-1,-1)))); assertEquals(4,OrthogonalGroupTools.minimalModuleDimension(new QuadraticSpaceElement.Space(diag(1,1,-1,-1))));
    }
    @Test public void operationsRunThroughAlgebraFlow(){
        ConcreteMathematics m=new ConcreteMathematics(); QuadraticSpaceElement x=new QuadraticSpaceElement(new QuadraticSpaceElement.Space(diag(1,1,1)),v(1,0,0));
        RationalMatrix rot=matrix(new long[][]{{0,-1,0},{1,0,0},{0,0,1}});
        assertEquals(Boolean.TRUE,run(m,m.quadraticSpaces,"is-isometry",x,rot)); assertEquals(BigInteger.valueOf(2),run(m,m.quadraticSpaces,"spinor-norm",x,rot));
        assertEquals(2,((List<?>)run(m,m.quadraticSpaces,"reflection-factorization",x,rot)).size());
        assertEquals(BigInteger.valueOf(-1),run(m,m.quadraticSpaces,"clifford-brauer-invariant",x,BigInteger.ZERO));
    }
}
