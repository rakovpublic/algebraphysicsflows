package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 17 Task162/163: the outstanding JUnit coverage of the nine Session-16 public operations (Tasks123-145),
 * exercised through the registered typed flows and compared with the owner methods. Finite exact statements only. */
public class Task123To160CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static void row(RationalMatrix m,int r,long... values) { for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c)); }
    static RationalVector vec(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=q(x[i]); return new RationalVector(r); }
    static FiniteCausalTriangulation p(int... l) { return FiniteCausalTriangulation.fromPeriodicLayers(l); }

    @Test public void task123DoubledHodgeGradingIsAnInvolutionWithZeroIndex() {
        RationalMatrix c=FiniteAlgebraFieldAction.cdtDoubledHodgeKahlerDiracCertificate(p(3,3,3));
        row(c,0,9,21,12,0,42,-3); row(c,1,1,1,1,1,0,0); row(c,2,2,4,1,4,2,0);
        assertEquals(c,DAOModuleFlow.cdtDoubledHodgeKahlerDiracCertificate(new ConcreteMathematics(),vec(1,3,3,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(c,TwoTierFlow.cdtDoubledHodgeKahlerDiracCertificate(new ConcreteMathematics(),vec(1,3,3,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task124OverlapIndexWithFunctionOfDSquaredIsGaugeBlindAndChargeConjugationEven() {
        RationalMatrix q1=FiniteAlgebraFieldAction.cdtGaugedOverlapIndexCertificate(p(3,3,3),Rational.of(1,2),1,0);
        RationalMatrix q3=FiniteAlgebraFieldAction.cdtGaugedOverlapIndexCertificate(p(3,3,3),Rational.of(1,2),3,0);
        row(q1,3,1,1,1,1,1,0); row(q1,2,0,1,2,1,0,1);
        assertEquals("Z4 background q=3 is the complex conjugate of q=1: every index agrees (Task169 C-evenness)",q1.row(2),q3.row(2));
        RationalVector in=new RationalVector(new Rational[]{Rational.of(1,2),q(1),q(0),q(1),q(3),q(3),q(3)});
        assertEquals(q1,DAOModuleFlow.cdtGaugedOverlapIndexCertificate(new ConcreteMathematics(),in).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task125FoliatedTablesAgreeWithTheGeneratedMoveLaw() {
        RationalMatrix t3=FiniteAlgebraFieldAction.cdtFoliatedMoveIndexLaw(3); row(t3,3,7,2,1,1);
        RationalMatrix t2=FiniteAlgebraFieldAction.cdtFoliatedMoveIndexLaw(2); row(t2,2,4,2,1,1);
        assertEquals(q(7),FiniteAlgebraFieldAction.cdtFoliatedMoveLawGeneral(3).get(0,4));
        assertEquals(q(4),FiniteAlgebraFieldAction.cdtFoliatedMoveLawGeneral(2).get(0,4));
        RationalMatrix typed=FiniteAlgebraFieldAction.cdtTypedFibreIndex(p(3,3,3),vec(2,1,1,1,1));
        row(typed,0,9,9,12,6,6,3,3); row(typed,1,9,9,1,1,0);
        assertEquals(t3,DAOModuleFlow.cdtFoliatedMoveIndexLaw(new ConcreteMathematics(),vec(3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(typed,TwoTierFlow.cdtTypedFibreIndex(new ConcreteMathematics(),vec(2,1,1,1,1,1,3,3,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task126RangeOneChiralityIsTheNativeWordSpan() {
        RationalMatrix c=FiniteAlgebraFieldAction.cdtRangeChiralityCertificate(p(3,3,3),1);
        row(c,0,1,42,198,3,3,6); row(c,1,3,3,0,0,0,0);
        assertEquals(c,DAOModuleFlow.cdtRangeChiralityCertificate(new ConcreteMathematics(),vec(1,1,3,3,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task137FourthMomentIsTheWilsonPlaquetteAction() {
        RationalMatrix c=FiniteAlgebraFieldAction.cdtGaugedWilsonTraceCertificate(p(3,4,3),1,0);
        row(c,0,180,180,924,892,32,4); row(c,1,1,1,1,1,0,0);
        assertEquals(c,TwoTierFlow.cdtGaugedWilsonTraceCertificate(new ConcreteMathematics(),vec(1,0,1,3,4,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task129OctonionColourCentraliserIsAbelianForOneCopy() {
        RationalMatrix c=FiniteAlgebraFieldAction.octonionColourCentraliserCertificate(1);
        row(c,0,1,14,8,6,2,0,2,0);
        assertEquals(c,DAOModuleFlow.octonionColourCentraliserCertificate(new ConcreteMathematics(),vec(1)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task140PauliJordanPfaffianDistribution() {
        RationalMatrix c=FiniteCausalSet.pauliJordanPfaffianDistribution(6);
        row(c,3,4,7,1,16); assertEquals(Rational.of(1,4),c.get(3,4));
        row(c,5,6,135,45,540); assertEquals(Rational.of(1,8),c.get(5,4));
        // invertible fraction 2/(N+2): N=4 -> 8/24, N=6 -> 180/720
        assertEquals(Rational.of(1,3),Rational.of(7+1,24)); assertEquals(Rational.of(1,4),Rational.of(135+45,720));
        assertEquals(c,DAOModuleFlow.cstPauliJordanPfaffianDistribution(new ConcreteMathematics(),vec(6)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void task142MirrorMixtureIdentityAndCorrectedSign() {
        FiniteCausalFermionSystem m=FiniteCausalFermionSystem.hermitianRankOneMinimum(Rational.ONE,Rational.ONE);
        RationalMatrix g=m.hermitianMirrorEnergyGap();
        // S(mix) = S/2 + Sbar/2 - Q/4 with Q = 2S+2Sbar-4S(mix); a minimiser over a convex class containing the mixture needs Q <= 0
        assertEquals(g.get(0,2),g.get(0,0).add(g.get(0,1)).multiply(Rational.of(1,2)).subtract(g.get(0,3).multiply(Rational.of(1,4))));
        assertEquals(g,DAOModuleFlow.hermitianMirrorEnergyGap(new ConcreteMathematics(),m).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
}
