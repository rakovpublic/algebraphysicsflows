package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 17 (Tasks161-196). Exact finite statements on actual native carriers; none is a Standard Model derivation. */
public class Task161To196CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static void row(RationalMatrix m,int r,long... values) { for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c)); }
    static RationalVector vec(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=q(x[i]); return new RationalVector(r); }

    @Test public void task166And167GeneratedFoliatedMoveLawRankAndParity() {
        long[] inv={0,0,4,7,10,14,18,23,28};
        for(int d=2;d<=8;d++) {
            RationalMatrix c=FiniteAlgebraFieldAction.cdtFoliatedMoveLawGeneral(d);
            assertEquals(q(d*d/4),c.get(0,3)); assertEquals(q(inv[d]),c.get(0,4));
            row(c,1,1,1,1);
            if(d%2==0) { assertEquals(q(0),c.get(1,4)); assertEquals(q(0),c.get(1,5)); } else assertEquals(q(2),c.get(1,3));
        }
        RationalMatrix d4=FiniteAlgebraFieldAction.cdtFoliatedMoveLawGeneral(4);
        row(d4,0,4,14,14,4,10,4);
        assertEquals(d4,DAOModuleFlow.cdtFoliatedMoveLawGeneral(new ConcreteMathematics(),vec(4)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(d4,TwoTierFlow.cdtFoliatedMoveLawGeneral(new ConcreteMathematics(),vec(4)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task170WilsonIdentityHoldsOnSpheresWithOrderDependentMultiplicity() {
        long[] maxMu={0,0,1,3,7};
        for(int d=2;d<=4;d++) for(int s=0;s<2;s++) {
            RationalMatrix c=FiniteAlgebraFieldAction.simplicialWilsonTraceCertificate(d,s);
            row(c,1,1,1,1,maxMu[d],1,s);
            assertTrue(c.get(0,5).signum()>0);
        }
        RationalMatrix c=FiniteAlgebraFieldAction.simplicialWilsonTraceCertificate(3,1);
        assertEquals(c,TwoTierFlow.simplicialWilsonTraceCertificate(new ConcreteMathematics(),vec(3,1)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task164IndexOfEveryGradingIsItsTrace() {
        RationalMatrix cyl=FiniteAlgebraFieldAction.cdtDoubledGradingTraceCertificate(FiniteCausalTriangulation.fromPeriodicLayers(new int[]{3,3,3}));
        row(cyl,0,0,0,1,1,1,0); row(cyl,1,0,0,1,1,1,1); row(cyl,2,0,0,1,1,1,0); row(cyl,3,0,0,1,1,1,0); row(cyl,4,9,21,12,0,2,4);
        RationalMatrix disk=FiniteAlgebraFieldAction.cdtDoubledGradingTraceCertificate(FiniteCausalTriangulation.fromLayers(new int[]{2,3,2}));
        row(disk,0,1,1,1,1,1,0); row(disk,1,0,0,1,1,1,1); row(disk,2,2,2,1,1,1,0); row(disk,3,0,0,1,1,1,0);
        assertEquals(disk,DAOModuleFlow.cdtDoubledGradingTraceCertificate(new ConcreteMathematics(),vec(0,2,3,2)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task173CanonicalColourCommutingSu2OnTheTransportComplement() {
        RationalMatrix o=FiniteAlgebraFieldAction.octonionColourCommutantModuleCertificate(0);
        row(o,0,0,8,2,6,2,0,1,0);
        RationalMatrix t=FiniteAlgebraFieldAction.octonionColourCommutantModuleCertificate(1);
        row(t,0,1,14,2,12,5,3,1,1);
        assertEquals(t,DAOModuleFlow.octonionColourCommutantModuleCertificate(new ConcreteMathematics(),vec(1)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task180TripleTraceOfOctonionLeftMultiplicationsCarriesTheG2ThreeForm() {
        Random rng=new Random(17);
        for(int k=0;k<5;k++) { Rational[] x=new Rational[24]; for(int i=0;i<24;i++) x[i]=Rational.of(rng.nextInt(9)-4,1+rng.nextInt(3));
            RationalMatrix c=FiniteAlgebraFieldAction.octonionLeftMultiplicationTraceLaw(new RationalVector(x));
            assertEquals(q(1),c.get(0,5)); assertEquals(q(1),c.get(0,6)); }
        // imaginary units e1,e2 and their product: the 3-form term is nonzero, so the naive octonionic plaquette fails
        long[] a=new long[24]; a[1]=1; a[8+2]=1;
        RationalMatrix probe=FiniteAlgebraFieldAction.octonionLeftMultiplicationTraceLaw(vec(a));
        Rational[] e12=new Rational[24]; Arrays.fill(e12,Rational.ZERO); e12[1]=Rational.ONE; e12[10]=Rational.ONE;
        RationalOctonion p=RationalOctonion.I.multiply(RationalOctonion.J);
        for(int i=0;i<8;i++) e12[16+i]=p.coordinate(i).negate();
        RationalMatrix c=FiniteAlgebraFieldAction.octonionLeftMultiplicationTraceLaw(new RationalVector(e12));
        assertEquals(q(1),c.get(0,6)); assertTrue(c.get(0,4).signum()!=0); assertFalse(c.get(0,2).equals(c.get(0,3)));
        assertEquals(c,DAOModuleFlow.octonionLeftMultiplicationTraceLaw(new ConcreteMathematics(),new RationalVector(e12)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(c,TwoTierFlow.octonionLeftMultiplicationTraceLaw(new ConcreteMathematics(),new RationalVector(e12)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertNotNull(probe);
    }
}
