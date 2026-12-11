package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task103: ||x-x*||^2 = 2(||x||^2 - tau(x^2)) and ||x+x*||^2 = 2(||x||^2 + tau(x^2)),
 * tau(y)=<1,y>, on both native carriers; the involution penalty is the native trace
 * potential; exact octonion moment formula and the penalised phase boundary lambda*=6/7. */
public class Task103TraceFormPenaltyExactTest {
    static RationalMatrix rows(Rational[][] r) { return new RationalMatrix(r); }
    static Rational[] oct(long... v) { Rational[] r=new Rational[8]; for(int i=0;i<8;i++) r[i]=Rational.of(v[i]); return r; }

    @Test public void traceFormIdentityHoldsOnSixNativeFieldsThroughBothFacades() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(FiniteAlgebraFieldAction a:Task086NativeLayersExactTest.six()) {
            int n=a.kernel().rows(),d=a.algebraDimension(); Rational[][] f=new Rational[n][d];
            for(int i=0;i<n;i++) for(int k=0;k<d;k++) f[i][k]=Rational.of(((i+2)*(k+3))%7-3,1+(i+k)%3);
            RationalMatrix field=rows(f),c=a.nativeTraceFormCertificate(field);
            for(int i=0;i<n;i++) { assertEquals(Rational.ZERO,c.get(i,4)); assertEquals(Rational.ZERO,c.get(i,5)); }
            assertEquals(c,DAOModuleFlow.nativeTraceFormCertificate(m,a,field).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(c,TwoTierFlow.nativeTraceFormCertificate(m,a,field).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
    }
    @Test public void traceFormIdentityOnEveryDixonBasisVectorAndUnitNilpotentsHaveDefectExactlyTwo() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(128),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        RationalMatrix c=a.nativeTraceFormCertificate(RationalMatrix.identity(128));
        int plus=0,minus=0;
        for(int i=0;i<128;i++) {
            assertEquals(Rational.ZERO,c.get(i,4)); assertEquals(Rational.ZERO,c.get(i,5));
            if(c.get(i,1).equals(Rational.ONE)) plus++; else if(c.get(i,1).equals(Rational.of(-1))) minus++; else fail("basis unit with tau(x^2) not +-1");
        }
        assertEquals(64,plus); assertEquals(64,minus);   // trace form signature (64,64)
        FiniteAlgebraFieldAction b=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(1),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        RationalVector nil=Task100HermitianSelectorExactTest.task099Nilpotent().toVector();
        Rational[][] f=new Rational[1][128]; for(int k=0;k<128;k++) f[0][k]=nil.get(k);
        RationalMatrix cn=b.nativeTraceFormCertificate(rows(f));
        assertEquals(Arrays.asList(Rational.ONE,Rational.ZERO,Rational.of(2),Rational.of(2)),Arrays.asList(cn.get(0,0),cn.get(0,1),cn.get(0,2),cn.get(0,3)));
    }
    @Test public void octonionTraceFormHasLorentzianSignatureOneSeven() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(8),CCDRFinitePath.AlgebraicRoute.DAO);
        RationalMatrix c=a.nativeTraceFormCertificate(RationalMatrix.identity(8));
        assertEquals(Rational.ONE,c.get(0,1));
        for(int i=1;i<8;i++) assertEquals(Rational.of(-1),c.get(i,1));
    }
    @Test public void octonionMomentFormulaAndPenalisedPhaseBoundarySixSevenths() {
        // E = 4[a^2 + tr(N^2) + 2 a tr N], a=E[x0^2], N=E[v v^T]: checked on an asymmetric, uncentred design
        Rational[][] design={oct(1,2,0,-1,0,0,3,0),oct(0,1,1,0,0,-2,0,1),oct(2,0,0,0,1,0,0,-1)};
        FiniteAlgebraFieldAction a3=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(3),CCDRFinitePath.AlgebraicRoute.DAO);
        Rational e=a3.nativeUniformMeasureEnergies(rows(design)).get(0,0);
        Rational a=Rational.ZERO,trN=Rational.ZERO,trN2=Rational.ZERO,third=Rational.of(1,3);
        for(Rational[] x:design) { a=a.add(x[0].multiply(x[0]).multiply(third)); for(int i=1;i<8;i++) trN=trN.add(x[i].multiply(x[i]).multiply(third)); }
        for(int i=1;i<8;i++) for(int j=1;j<8;j++) { Rational nij=Rational.ZERO; for(Rational[] x:design) nij=nij.add(x[i].multiply(x[j]).multiply(third)); trN2=trN2.add(nij.multiply(nij)); }
        assertEquals(Rational.of(4).multiply(a.multiply(a).add(trN2).add(Rational.of(2).multiply(a).multiply(trN))),e);
        // endpoints of the concave reduced problem: scalar pair (E=4,D=0) and isotropic imaginary (E=4/7,D=4)
        FiniteAlgebraFieldAction a2=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),CCDRFinitePath.AlgebraicRoute.DAO);
        RationalMatrix s=a2.nativeUniformMeasureEnergies(rows(new Rational[][]{oct(1,0,0,0,0,0,0,0),oct(-1,0,0,0,0,0,0,0)}));
        assertEquals(Rational.of(4),s.get(0,0)); assertEquals(Rational.ZERO,s.get(0,1));
        Rational[][] imag=new Rational[14][];
        for(int i=0;i<7;i++) { long[] p=new long[8],q=new long[8]; p[i+1]=1; q[i+1]=-1; imag[2*i]=oct(p); imag[2*i+1]=oct(q); }
        FiniteAlgebraFieldAction a14=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(14),CCDRFinitePath.AlgebraicRoute.DAO);
        RationalMatrix im=a14.nativeUniformMeasureEnergies(rows(imag));
        assertEquals(Rational.of(4,7),im.get(0,0)); assertEquals(Rational.of(4),im.get(0,1)); assertEquals(Rational.of(-1),im.get(0,2));
        // crossing: 4/7 + 4 lambda = 4  <=>  lambda = 6/7
        Rational lam=Rational.of(6,7);
        assertEquals(s.get(0,0).add(lam.multiply(s.get(0,1))),im.get(0,0).add(lam.multiply(im.get(0,1))));
    }
}
