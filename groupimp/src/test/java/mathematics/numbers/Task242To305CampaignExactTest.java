package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 19 (Tasks242-305). Exact finite statements and corrections; none is a Standard Model derivation. */
public class Task242To305CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static void row(RationalMatrix m,int r,long... values) { for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c)); }
    static RationalVector vec(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=q(x[i]); return new RationalVector(r); }
    static RationalMatrix viaDao(String m,RationalVector v) { return viaFlow(true,m,v); }
    static RationalMatrix viaTwoTier(String m,RationalVector v) { return viaFlow(false,m,v); }
    @SuppressWarnings("unchecked")
    static RationalMatrix viaFlow(boolean dao,String m,RationalVector v) {
        try { Class<?> c=dao?DAOModuleFlow.class:TwoTierFlow.class;
            algebraflow.IAlgebraFlow<RationalMatrix> f=(algebraflow.IAlgebraFlow<RationalMatrix>)c.getMethod(m,ConcreteMathematics.class,RationalVector.class).invoke(null,new ConcreteMathematics(),v);
            return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
        catch(ReflectiveOperationException e) { throw new AssertionError(e); }
    }
    static Rational[] g(long a,long b,long c,long d) { return new Rational[]{Rational.of(a,b),Rational.of(c,d)}; }

    /** Task243: exact principal-argument arithmetic (no floating point) and exact winding. */
    @Test public void task243ExactArgumentArithmetic() {
        assertEquals(-1,FiniteAlgebraFieldAction.compareArg(g(1,1,0,1),g(0,1,1,1)));      // Arg 1 < Arg i
        assertEquals(1,FiniteAlgebraFieldAction.compareArg(g(-1,1,0,1),g(-1,1,-1,100)));  // pi > just above -pi
        assertEquals(0,FiniteAlgebraFieldAction.compareArg(g(2,1,2,1),g(1,3,1,3)));
        assertEquals(1,FiniteAlgebraFieldAction.argCarry(g(-1,1,1,10),g(-1,1,1,10)));      // two angles near pi wrap once
        assertEquals(-1,FiniteAlgebraFieldAction.argCarry(g(-1,1,-1,10),g(-1,1,-1,10)));
        assertEquals(0,FiniteAlgebraFieldAction.argCarry(g(0,1,1,1),g(0,1,1,1)));
        // four quarter turns: winding exactly 1; quarter turns back: -1
        assertEquals(1,FiniteAlgebraFieldAction.exactWinding(Arrays.asList(g(0,1,1,1),g(0,1,1,1),g(0,1,1,1),g(0,1,1,1))));
        assertEquals(-1,FiniteAlgebraFieldAction.exactWinding(Arrays.asList(g(0,1,-1,1),g(0,1,-1,1),g(0,1,-1,1),g(0,1,-1,1))));
        assertEquals(0,FiniteAlgebraFieldAction.exactWinding(Arrays.asList(g(0,1,1,1),g(0,1,-1,1))));
        // the rational unit point is exactly unimodular
        Rational[] u=FiniteAlgebraFieldAction.rationalUnitApprox(3,16,64);
        assertEquals(Rational.ONE,u[0].multiply(u[0]).add(u[1].multiply(u[1])));
        try { FiniteAlgebraFieldAction.exactWinding(Collections.singletonList(g(0,1,1,1))); fail("non-closed product accepted"); } catch(RuntimeException expected) {}
    }
    /** Task243/246/248/253: exact overlap index = -(exactly certified charge), doubler windows, gauge/C/reflection, four spin sectors. */
    @Test public void task246ExactOverlapChargeCertificate() {
        for(int Q=-1;Q<=1;Q++) {
            RationalMatrix c=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(3,Q,1,0,7+Q);
            assertEquals(q(Q),c.get(0,3)); assertTrue(c.get(0,5).signum()>0);
            row(c,1,-Q,0,1,Q,0,1); row(c,2,-Q,1,-Q,Q,1,1); row(c,3,-Q,-Q,-Q,-Q,1,1);
        }
        RationalMatrix c2=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(3,1,2,0,3);   // charge-2 representation: exact charge 2
        assertEquals(q(2),c2.get(0,3)); row(c2,1,-2,0,1,2,0,1);
        // Task253 exact counterexample: on the 2x2 torus the charge-2 field has every plaquette EXACTLY -1 (on the branch cut, defect 2):
        // principal winding 2, but Ind = 0 and the C law fails. Non-admissible fields are not covered by Ind = -Q.
        RationalMatrix bad=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(2,1,2,0,3);
        assertEquals(q(2),bad.get(0,3)); assertEquals(q(2),bad.get(0,4)); row(bad,1,0,0,0); assertEquals(q(0),bad.get(2,4));
        RationalMatrix c=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(2,1,1,0,7);
        assertEquals(c,viaDao("cdtOverlapExactChargeCertificate",vec(2,1,1,0,7)));
        assertEquals(c,viaTwoTier("cdtOverlapExactChargeCertificate",vec(2,1,1,0,7)));
    }
    /** Task244/252: genuinely non-abelian exact U(2) and U(3) links; the charge is certified from det(plaquette). */
    @Test public void task252NonAbelianExactLinks() {
        RationalMatrix u2=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(3,1,1,1,7);
        assertEquals(q(2),u2.get(0,1)); assertEquals(q(1),u2.get(0,3)); row(u2,1,-1,0,1,1,0,1); row(u2,2,-1,1,-1,1,1,1);
        RationalMatrix u3=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(3,1,1,2,7);
        assertEquals(q(3),u3.get(0,1)); assertEquals(q(1),u3.get(0,3)); row(u3,1,-1,0,1,1,0,1); row(u3,2,-1,1,-1,1,1,1); row(u3,3,-1,-1,-1,-1,1,1);
        // L=2 non-abelian fields with defect 1 lie outside the admissible class: the index law fails there (exact)
        RationalMatrix u3s=FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate(2,1,1,2,7);
        assertEquals(q(1),u3s.get(0,3)); assertEquals(q(0),u3s.get(1,0)); assertEquals(q(0),u3s.get(1,2));
    }
    /** Task245/254: certified enclosure of sign(H), exact candidate GW identity, exact index from tr X, non-ultralocality. */
    @Test public void task245CertifiedSignEnclosure() {
        RationalMatrix s=viaDao("cdtOverlapSignEnclosureCertificate",vec(3,1,0,5));
        assertEquals(s,viaTwoTier("cdtOverlapSignEnclosureCertificate",vec(3,1,0,5)));
        assertEquals(q(1),s.get(0,5));                                    // C = (XH+HX)/2 > 0
        assertTrue(s.get(0,4).compareTo(Rational.of(1,1000000))<0);       // eps
        assertEquals(q(2),s.get(1,0)); assertEquals(q(1),s.get(1,2)); assertEquals(q(-1),s.get(1,3)); assertEquals(q(1),s.get(1,4)); assertEquals(q(1),s.get(1,5));
        assertEquals(q(1),s.get(4,0)); assertEquals(q(1),s.get(4,4));    // locality bound consistent; sign H is not ultralocal
    }
    /** Task250/251: exact 4D overlap index; 2^4 is a finite-size exception (Ind 0 although Q = 1). */
    @Test public void task250Exact4dIndexSmallTorus() {
        RationalMatrix c=viaDao("cdtOverlap4dExactIndexCertificate",vec(2,2,2,2,1,1,3));
        assertEquals(c,viaTwoTier("cdtOverlap4dExactIndexCertificate",vec(2,2,2,2,1,1,3)));
        row(c,0,64,1,1,1,1); row(c,1,0,0,0,0,1,1); assertEquals(q(1),c.get(2,1));
    }
    @Test public void task250Exact4dIndexEqualsMinusCharge() {
        RationalMatrix c=FiniteAlgebraFieldAction.cdtOverlap4dExactIndexCertificate(3,3,2,2,1,-1,3);
        row(c,0,144,1,-1,-1,1); assertTrue(c.get(0,5).signum()>0);
        row(c,1,1,0,1,1,1,1); row(c,2,1,1,3,3,2,2);
    }
    /** Task247: cubical vs triangulated Kaehler-Dirac carriers: cochain map and cohomology iso, but no isometric Dirac intertwiner. */
    @Test public void task247CubicalSimplicialObstruction() {
        for(int L=2;L<=3;L++) { RationalMatrix k=FiniteAlgebraFieldAction.cubicalSimplicialKahlerDiracCertificate(L);
            row(k,0,L,4*L*L,6*L*L,1,1,4); assertEquals(q(1),k.get(1,3)); assertEquals(q(1),k.get(1,4)); assertEquals(q(1),k.get(1,5));
            assertTrue(k.get(1,1).compareTo(k.get(1,2))>0); }
        assertEquals(FiniteAlgebraFieldAction.cubicalSimplicialKahlerDiracCertificate(2),viaTwoTier("cubicalSimplicialKahlerDiracCertificate",vec(2)));
        assertEquals(FiniteAlgebraFieldAction.cubicalSimplicialKahlerDiracCertificate(2),viaDao("cubicalSimplicialKahlerDiracCertificate",vec(2)));
    }
    /** Task261-270 (DA/O only): commutants, anomaly factorisation, Z6, Hom spaces, stabiliser, spectral moments. */
    @Test public void task261OctonionChiralModuleWithRightNeutrino() {
        RationalMatrix m=viaDao("octonionChiralModuleCertificate",vec(0));
        row(m,0,16,8,6,24,10,1); row(m,1,8,8,1,1,1,4); row(m,2,3,1,18,1,1,1); row(m,3,6,3,0,2,2,2);
        assertEquals(q(1),m.get(4,0)); assertEquals(q(1),m.get(4,1)); assertEquals(q(1),m.get(4,3)); assertEquals(q(1),m.get(4,5));
        try { TwoTierFlow.class.getMethod("octonionChiralModuleCertificate",ConcreteMathematics.class,RationalVector.class); fail("DA/O-only operation exposed on Two-Tier"); }
        catch(NoSuchMethodException expected) {}
    }
    @Test public void task263OctonionChiralModuleWithoutRightNeutrino() {
        RationalMatrix m=FiniteAlgebraFieldAction.octonionChiralModuleCertificate(1);
        row(m,1,8,7,1,1,1,4); row(m,2,2,1,18,1,0,1); row(m,3,6,3,0,1,2,2);
    }
    /** Task242 (prompt 2.4): the cycle-rank claim is false; perfect 2-matching support theorem. */
    @Test public void task242GaugedPauliJordanSupportTheorem() {
        RationalMatrix c=viaTwoTier("cstGaugedPauliJordanSupportTheorem",vec(11,3,0,1,2));
        assertEquals(c,viaDao("cstGaugedPauliJordanSupportTheorem",vec(11,3,0,1,2)));
        row(c,0,4,3,1,0,0,0); row(c,1,0,1,1,0,1,1); row(c,2,0,0,1,1,40,1);   // triangle + isolated vertex: det(iK_U) = 0 identically
        RationalMatrix old=FiniteCausalSet.u1GaugedPauliJordanCertificate(new int[]{3,0,1,2},4,4);
        assertEquals(q(1),old.get(2,1)); assertEquals(q(0),old.get(0,3));   // cycle rank 1, yet det = 0
        RationalMatrix t=FiniteCausalSet.gaugedPauliJordanSupportTheorem(new int[]{0,1,2},11);   // odd N: forced sign change
        row(t,0,3,3,1,1,0,0); assertEquals(q(2),t.get(1,0)); assertTrue(t.get(2,0).signum()>0 && t.get(2,1).signum()>0);
        RationalMatrix b=FiniteCausalSet.gaugedPauliJordanSupportTheorem(new int[]{1,0,3,2},5);    // bipartite 4-cycle: nonconstant, no sign change
        assertEquals(q(1),b.get(0,5)); assertEquals(q(1),b.get(2,3));
        RationalMatrix ch=FiniteCausalSet.gaugedPauliJordanSupportTheorem(new int[]{0,1,2,3},11);  // even N, #PM>0: sign change still occurs
        assertEquals(q(3),ch.get(0,4)); assertTrue(ch.get(2,0).signum()>0 && ch.get(2,1).signum()>0);
    }
    /** Task242 (prompt 2.5): certified modular Pfaffian lift range N <= 25 with a runtime guard. */
    @Test public void task242PfaffianLiftBound() {
        BigInteger p4=BigInteger.valueOf(2147483629L).pow(4);
        assertTrue(BigInteger.valueOf(16).multiply(BigInteger.valueOf(23).pow(24)).compareTo(p4)<0);   // N=24: (N-1)^{N/4} < p/2
        assertTrue(BigInteger.valueOf(16).multiply(BigInteger.valueOf(25).pow(26)).compareTo(p4)>0);   // N=26 fails
        assertEquals(25,FiniteCausalSet.PF_MAX_N);
        int[] chain=new int[24]; for(int i=0;i<24;i++) chain[i]=i;
        assertEquals(1,FiniteCausalSet.modularTwoOrderPfaffian(chain));
        int[] big=new int[26]; for(int i=0;i<26;i++) big[i]=i;
        try { FiniteCausalSet.modularTwoOrderPfaffian(big); fail("unsupported N accepted"); } catch(IllegalArgumentException expected) {}
    }
    /** Task242 (prompt 2.6): Var(mu_f) = 9/20 on the closed 3-manifold carrier (boundary of the 4-simplex). */
    @Test public void task242WilsonVarianceNineTwentieths() {
        RationalMatrix w=FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate(1);
        assertEquals(Rational.of(3,2),w.get(1,1)); assertEquals(Rational.of(3,2),w.get(1,2));
        assertEquals(Rational.of(9,20),w.get(1,3)); assertEquals(Rational.of(9,20),w.get(1,4));
    }
}
