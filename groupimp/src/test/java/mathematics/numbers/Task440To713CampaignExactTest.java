package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 21 (Tasks440-713). Exact finite statements, restricted theorems and no-go certificates, all through the native typed flows;
 * none of them is a Standard Model derivation (every selection result is PROVED UNDER the listed hypotheses). */
public class Task440To713CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static Rational q(long n,long d) { return Rational.of(n,d); }
    static void row(RationalMatrix m,int r,long... values) { for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c)); }
    static RationalVector vec(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=q(x[i]); return new RationalVector(r); }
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

    /** T441-T443: so(8) = L + R + g2, Casimir 2 on L,R and 4 on g2; argmin of F(J) = <J,Cas J> over orthogonal complex structures is
     * {+-L_u, +-R_u} (28 lattice points, F = 16); the e1<->e2 conjugate of L_7 has F = 80/3 and stabiliser 4; C commutes with g2, maps L_u to -R_u. */
    @Test public void task441ComplexStructureSelection() {
        RationalMatrix c=viaFlow(true,"octonionComplexStructureSelectionCertificate",vec(0));
        row(c,0,28,1,2,4,1,28,1,14);
        row(c,1,16); assertEquals(q(80,3),c.get(1,1)); assertEquals(q(1),c.get(1,2)); assertEquals(q(8),c.get(1,3)); assertEquals(q(8),c.get(1,4)); assertEquals(q(4),c.get(1,5)); assertEquals(q(8),c.get(1,6)); assertEquals(q(8),c.get(1,7));
        row(c,2,1,1,1,6,1,1,1,0);
        notExposed(TwoTierFlow.class,"octonionComplexStructureSelectionCertificate");
        try { FiniteAlgebraFieldAction.octonionComplexStructureSelectionCertificate(1); fail("variant 1 accepted"); } catch(RuntimeException expected) {}
    }
    /** T460/T507/T509/T476/T478/T525: protection census (4 protected, all Witten-safe, all flip-equivalent to (1,1,0,0)), the three-plane anomaly
     * variety 18 Q (b^2 - a^2), Majorana-channel selection of Y_SM (KO 6 only) up to the R-label swap, order zero / first order, N_g homogeneity. */
    @Test public void task460ChiralProtectionHyperchargeSelection() {
        RationalMatrix c=viaFlow(true,"octonionChiralProtectionHyperchargeCertificate",vec(0));
        row(c,0,15,7,4,4,(1<<3)|(1<<6)|(1<<9)|(1<<12),1,1,2);
        row(c,1,6,3,1,1,1,1,1,3);
        row(c,2,0,0,0,1,0,0,0,1);
        row(c,3,0,2,0,1,0,0,0,0);
        assertEquals(q(4),c.get(4,0)); long[] r4={3,2,1,1,1,0}; for(int k=0;k<6;k++) assertEquals(q(r4[k]),c.get(4,k+2));
        assertEquals(q((1L<<(6*1+1))|(1L<<(6*4+4))|(1L<<(6*4+5))|(1L<<(6*5+5))),c.get(4,1));
        row(c,5,1,1,1,8,8,64,1,2);
        row(c,6,15,15,10,1,9,1,0,0);
        notExposed(TwoTierFlow.class,"octonionChiralProtectionHyperchargeCertificate");
    }
    /** T491: exact pairwise identity H^2 = 1 + sum P_{mu nu} in 2D (U(1) and SU(2)) and 4D; 2D instances of P >= -5 eps, H^2 >= 1 - 5 eps,
     * and of the sharper Neuberger constant, with a certified gap; shared by both flows. */
    @Test public void task491PairwiseAdmissibilityIdentity() {
        RationalMatrix a=viaFlow(true,"cdtOverlapPairwiseAdmissibilityCertificate",vec(2,3,1,200,1));
        row(a,0,2,3,1,18,1,1,1,1); assertTrue(a.get(1,2).signum()>0); assertEquals(q(1,2),a.get(1,3)); assertEquals(q(0),a.get(1,4)); assertEquals(q(5),a.get(1,6));
        assertEquals(a,viaFlow(false,"cdtOverlapPairwiseAdmissibilityCertificate",vec(2,3,1,200,1)));
        RationalMatrix b=FiniteAlgebraFieldAction.cdtOverlapPairwiseAdmissibilityCertificate(2,2,2,200,2);
        row(b,0,2,2,2,16,1,1,1,1);
        RationalMatrix d=FiniteAlgebraFieldAction.cdtOverlapPairwiseAdmissibilityCertificate(4,2,1,800,3);
        row(d,0,4,2,1,64,1); assertEquals(q(30),d.get(1,6)); assertTrue(d.get(1,2).signum()>0);
        try { FiniteAlgebraFieldAction.cdtOverlapPairwiseAdmissibilityCertificate(3,2,1,10,1); fail("d=3 accepted"); } catch(RuntimeException expected) {}
    }
    /** T590-T592: complete derivation algebra of (Q(i) H O) x| Z2: dim 26 on 20 weights = A_O(12) + B_H(12) + Z(2), Killing (6,6) on each ideal,
     * derived algebra 24: no compact su(3). Two-Tier only. */
    @Test public void task590FullCrossedProductDerivations() {
        RationalMatrix c=viaFlow(false,"twoTierFullDerivationCertificate",vec(0));
        row(c,0,128,1,20,26,26,12,12,2);
        row(c,1,1,1,1,6,6,0,6,6);
        row(c,2,0,24,1,26,0,1,0,0);
        notExposed(DAOModuleFlow.class,"twoTierFullDerivationCertificate");
    }
    /** T551-T553: CST grading exists iff height <= 2 (U(1)); sigma_1 fibres lift the 3-chain obstruction, flat fibres do not; shared. */
    @Test public void task551CstChiralityGrading() {
        RationalMatrix chain=viaFlow(true,"cstChiralityGradingCertificate",vec(1,0,1,2));
        row(chain,0,3,3,0,1,0,1,0,1); row(chain,1,2,1,0,1,0,0,0,0);
        assertEquals(chain,viaFlow(false,"cstChiralityGradingCertificate",vec(1,0,1,2)));
        RationalMatrix bip=FiniteAlgebraFieldAction.cstChiralityGradingCertificate(new int[]{2,3,0,1},3);
        row(bip,0,4,2,1,1,2,2,2,1); row(bip,1,8,1,8,1,0,0,0,0);
    }
    /** T571: the CFS action is conjugation invariant, the conjugate configuration is not unitarily equivalent (Im tr xyz != 0); shared. */
    @Test public void task571CfsConjugationOrientation() {
        RationalMatrix c=viaFlow(false,"cfsConjugationOrientationCertificate",vec(5,6));
        row(c,0,6,1,1,1,4,0,0,0);
        assertEquals(c,viaFlow(true,"cfsConjugationOrientationCertificate",vec(5,6)));
    }
}
