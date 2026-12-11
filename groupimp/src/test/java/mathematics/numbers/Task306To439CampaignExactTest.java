package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 20 (Tasks306-439). Exact finite statements, restricted theorems and no-go certificates; none is a Standard Model derivation. */
public class Task306To439CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static Rational q(long n,long d) { return Rational.of(n,d); }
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
    static void notExposed(Class<?> flow,String method) {
        try { flow.getMethod(method,ConcreteMathematics.class,RationalVector.class); fail(method+" exposed on "+flow.getSimpleName()); } catch(NoSuchMethodException expected) {}
    }

    /** Task314-324/328: native simplicial CDT torus. Ind = -Q_exact in every genuine spin sector, both Wick shapes; refinement by a layer
     * (3 -> 4 layers) preserves the law; Hermiticity, anti-Hermitian naive part, PSD Wilson part, frame and gauge covariance exact. */
    @Test public void task314SimplicialFrameOverlapIndex() {
        RationalMatrix free=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(0,0,0,1,new int[]{3,3,3});
        row(free,0,9,18,0,0,6,6,0); row(free,1,0,0,1,1,1,1,1,1); row(free,2,0,1,2,1,1,0,0,1);
        assertEquals(q(1,4),free.get(0,7));
        RationalMatrix a=viaDao("cdtSimplicialFrameOverlapCertificate",vec(0,1,1,2,3,3,3));
        row(a,0,9,18,1,-1,6,6,0); row(a,1,1,0,1,1,1,1,1,1); row(a,2,0,1,2,1,1,1,-1,1);
        assertEquals(a,viaTwoTier("cdtSimplicialFrameOverlapCertificate",vec(0,1,1,2,3,3,3)));
        RationalMatrix b=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(1,-1,2,3,new int[]{3,3,3});
        row(b,0,9,18,-1,1,6,6,0); row(b,1,-1,0,1,1,1,1,1,1); row(b,2,0,1,2,1,1,-1,1,1);
        RationalMatrix c=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(0,3,3,4,new int[]{3,3,3,3});
        row(c,0,12,24,3,-3,6,6,0); row(c,1,3,0,1,1,1,1,1,1); row(c,2,0,1,2,1,1,3,-3,1);
    }
    /** Task327: circumcentric DEC Hodge star on the Wick-rotated simplices: nondegenerate iff alpha != 1/2, positive iff alpha > 1/2. */
    @Test public void task327HodgeStarAndWickShape() {
        RationalMatrix acute=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(0,0,0,1,new int[]{3,3,3});
        assertEquals(Arrays.asList(q(6),q(5),q(4),q(25,36),q(7,4),q(15,4),q(1),q(1)),Arrays.asList(acute.get(3,0),acute.get(3,1),acute.get(3,2),acute.get(3,3),acute.get(3,4),acute.get(3,5),acute.get(3,6),acute.get(3,7)));
        RationalMatrix obtuse=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(1,-1,2,3,new int[]{3,3,3});
        assertEquals(Arrays.asList(q(8),q(5),q(3),q(25,64),q(-7,3),q(20,3),q(1),q(0)),Arrays.asList(obtuse.get(3,0),obtuse.get(3,1),obtuse.get(3,2),obtuse.get(3,3),obtuse.get(3,4),obtuse.get(3,5),obtuse.get(3,6),obtuse.get(3,7)));
    }
    /** Task317/328: a single-edge sign flip is NOT a spin structure (2 vertex defects) and the index law fails there; curved carrier (deg 5..7). */
    @Test public void task317NonGenuineSectorAndCurvedCarrier() {
        RationalMatrix bad=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(0,1,4,6,new int[]{3,3,3,3});
        row(bad,0,12,24,1,-1,6,6,0); row(bad,1,0,0,0); assertEquals(q(2),bad.get(2,0));
        RationalMatrix curved=FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(0,1,2,7,new int[]{3,4,3,4});
        row(curved,0,14,28,1,-1,5,7,0); row(curved,1,1,0,1,1,1,1,1,1); row(curved,2,0,1,2,1,1,1,-1,1);
        try { FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate(2,0,0,1,new int[]{3,3,3}); fail("unknown shape accepted"); } catch(RuntimeException expected) {}
    }
    /** Task345-364 (DA/O only): no native selector of J = L_{e7}; chirality = left/right multiplication choice; su(2) census with Witten anomaly;
     * native hypercharge family span(Y_SM, B-L) with y_nu free; branch-dependent global kernel; KO table only on V + conj V. */
    @Test public void task348SelectionChiralityCertificate() {
        RationalMatrix c=viaDao("octonionSelectionChiralityCertificate",vec(0));
        row(c,0,1344,14,1,8,8,14,1,-1);
        row(c,1,1,-1,1,1,1,-1,1,0);
        row(c,2,15,1,7,6,2,4,1,8);
        row(c,3,5,1,2,1,1,1,6,3);
        row(c,4,1,2,6,6,6,3,3,3);
        row(c,5,4,1,1,15,0,16,32,0);
        notExposed(TwoTierFlow.class,"octonionSelectionChiralityCertificate");
        try { FiniteAlgebraFieldAction.octonionSelectionChiralityCertificate(1); fail("variant 1 accepted"); } catch(RuntimeException expected) {}
    }
    /** Task334/335 theorem T335: exact identity H^2 = 1 + {a1,a2} + ...; admissible (eps < 1/7) fields have an exactly certified gap. */
    @Test public void task335AdmissibilityBound() {
        RationalMatrix adm=viaDao("cdtOverlapAdmissibilityBoundCertificate",vec(3,0,1,120,2));
        row(adm,0,3,2,0); assertEquals(q(1),adm.get(0,4)); assertEquals(q(23,32),adm.get(0,5)); assertEquals(q(1),adm.get(0,6)); assertEquals(q(1),adm.get(0,7));
        assertTrue(adm.get(0,3).multiply(q(7)).compareTo(Rational.ONE)<0);
        row(adm,1,0,0,1,1,1,7);
        assertEquals(adm,viaTwoTier("cdtOverlapAdmissibilityBoundCertificate",vec(3,0,1,120,2)));
        RationalMatrix free=FiniteAlgebraFieldAction.cdtOverlapAdmissibilityBoundCertificate(3,0,0,0,1);
        row(free,0,3,1,0,0,1,1,1,1); row(free,1,0,0,1,1,1,7);
        // not admissible: the theorem is silent, the identity still holds, the index is still -Q where certified separately
        RationalMatrix flux=FiniteAlgebraFieldAction.cdtOverlapAdmissibilityBoundCertificate(4,1,0,0,1);
        assertEquals(q(1),flux.get(0,2)); assertEquals(q(0),flux.get(0,4)); assertEquals(q(1),flux.get(0,7)); row(flux,1,-1,0,1,1,1);
        RationalMatrix rough=FiniteAlgebraFieldAction.cdtOverlapAdmissibilityBoundCertificate(3,0,1,40,2);
        assertEquals(q(0),rough.get(0,4)); assertEquals(q(1),rough.get(0,7));
    }
    /** Task369/370 theorem T369: SU(3) torus reduction det = D1(u)^2 D1(conj u^2); SU(3) walls where U(1) walls exist; SU(2) pairing exact. */
    @Test public void task369SunFibreParityWalls() {
        RationalMatrix c=viaDao("cstSunFibreParityWallCertificate",vec(1,0,1,2));
        row(c,0,3,3,0,12,4,12,4,1); row(c,1,6,0,0,1,1,1,1,6); row(c,2,0,6,1,1,1,1,1,0);
        assertEquals(c,viaTwoTier("cstSunFibreParityWallCertificate",vec(1,0,1,2)));
        RationalMatrix d=FiniteAlgebraFieldAction.cstSunFibreParityWallCertificate(new int[]{1,3,4,0,2},4);
        row(d,0,5,5,0,7,9,8,8,1); row(d,1,2,4,0,1,2,1,1,6); row(d,2,0,6,1,1,1,1,1,0);
        RationalMatrix e=FiniteAlgebraFieldAction.cstSunFibreParityWallCertificate(new int[]{0,2,1,3},3);   // U(1) constant sign: SU(3) torus too
        row(e,0,4,5,2,16,0,16,0,1);
    }
    /** Task373-377 theorem T374: split n = 2 CFS, Q_B = (4/3)(Q_S + Q_C); Q_B = 2 Q_S fails; Q_B/Q_S not constant. */
    @Test public void task374SplitSpinTwoMirror() {
        RationalMatrix c=viaDao("cfsSplitSpinTwoMirrorCertificate",vec(20,200));
        row(c,0,800,418,37,1,382,1,412,0); row(c,1,9,1,0,8,1,1,1,0);
        assertEquals(c,viaTwoTier("cfsSplitSpinTwoMirrorCertificate",vec(20,200)));
        RationalMatrix d=FiniteCausalFermionSystem.splitSpinTwoMirrorCertificate(7,400);
        assertEquals(q(1),d.get(0,3)); assertEquals(q(1),d.get(1,4)); assertEquals(q(1),d.get(1,5));
    }
    /** Task382/384 theorem T382 (Two-Tier only): octonion-factor derivations of the actual crossed product = Cent_g2(alpha) = so(4); no su(3). */
    @Test public void task382TwoTierCrossedDerivations() {
        RationalMatrix c=viaTwoTier("twoTierCrossedDerivationCertificate",vec(0));
        row(c,0,14,6,6,1,3,4,1,1);
        notExposed(DAOModuleFlow.class,"twoTierCrossedDerivationCertificate");
    }
    /** Task403 theorem T403: the native CFS timelike relation can be an induced 5-cycle: no orientation is a causal order (CFS -> CST not relation-preserving). */
    @Test public void task403CfsTimelikeRelationNotAComparabilityGraph() {
        RationalMatrix c=viaDao("cfsTimelikeComparabilityCertificate",vec(-1,-1,1, 1,1,1, -2,1,0, 1,-1,-1, 1,-2,3));
        row(c,0,5,5,0,0,5,1,1,32);
        assertEquals(c,viaTwoTier("cfsTimelikeComparabilityCertificate",vec(-1,-1,1, 1,1,1, -2,1,0, 1,-1,-1, 1,-2,3)));
        row(viaDao("cfsTimelikeComparabilityCertificate",vec(-1,-1,1, 1,1,1, -2,1,0)),0,3,1,1,1,0,0,0,2);
    }
}
