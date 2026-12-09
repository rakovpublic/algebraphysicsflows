package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 22 (Tasks714+). Exact finite structure theorems sharpening the DA/O and shared overlap results:
 * order-zero bimodule and Majorana channel (T714), anomaly/global form/neutral singlet (T715), sharp 2D overlap
 * constant (T716, identity exact and c = 1 a conjecture), generation no-go and conditional triality (T717),
 * complexified octonion Clifford module and the H1 no-go (T718). None is a Standard Model derivation. */
public class Task714PlusSession22Test {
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

    /** T714: the transpose intertwining EQUATIONS have zero solution (not a well-typed left-module Hom); the SM module has commutant
     * C^6, one invariant bilinear form supported exactly on nu (nonzero Majorana coefficient not forced), diagonal order zero
     * fails and the split rho/sigma bimodule holds. */
    @Test public void task714OrderZeroBimodule() {
        RationalMatrix c=viaFlow(true,"octonionBimoduleOrderZeroCertificate",vec(0));
        row(c,0,1,0,40,1,1,0,168,1);
        row(c,1,6,1,1,1,1,1,6,1);
        notExposed(TwoTierFlow.class,"octonionBimoduleOrderZeroCertificate");
        try { FiniteAlgebraFieldAction.octonionBimoduleOrderZeroCertificate(1); fail("variant 1 accepted"); } catch(RuntimeException expected) {}
    }

    /** T715: linear anomaly vanishes identically, cubic is 18 Q (b^2-a^2), three anomaly planes, neutral singlet
     * selects a=3Q (Y_SM) up to scale/R-swap, and the global form is Z6, unchanged by removing nu or e. */
    @Test public void task715AnomalyGlobalForm() {
        RationalMatrix c=viaFlow(true,"anomalyGlobalFormNeutralSingletCertificate",vec(0));
        row(c,0,6,3,3,1,1,1,1,1);
        row(c,1,1,-3,4,-2,0,-6,1,0);
        row(c,2,6,6,1,1,1,1,6,6);
        row(c,3,1,1,1,1,1,1,0,0);
        notExposed(TwoTierFlow.class,"anomalyGlobalFormNeutralSingletCertificate");
        try { FiniteAlgebraFieldAction.anomalyGlobalFormNeutralSingletCertificate(1); fail("variant 1 accepted"); } catch(RuntimeException expected) {}
    }

    /** T716: exact T491 identity on the uniform-flux family, exact inertia P + eps I PSD and H^2 >= (1-eps) I.
     * The sharp constant c = 1 is a CONJECTURE with a certified ratio upper bound; L=4 is allowed but slow. */
    @Test public void task716SharpOverlapConstant() {
        RationalMatrix c=viaFlow(true,"cdtOverlapSharpConstantCertificate",vec(3,1,64,1));
        row(c,0,3,1,18,1,1,1,1);
        assertTrue(c.get(0,7).signum()>0 && c.get(0,7).compareTo(q(1))<0);
        assertEquals(q(9),c.get(1,1)); assertEquals(q(8),c.get(1,2)); assertEquals(q(5),c.get(1,5)); assertEquals(q(6),c.get(1,6));
        assertTrue(c.get(1,0).signum()>0);
        assertTrue(c.get(1,7).signum()>0 && c.get(1,7).compareTo(q(1))<=0);
        assertTrue(c.get(1,4).compareTo(c.get(0,7))<=0);
        RationalMatrix r=viaFlow(true,"cdtOverlapSharpConstantCertificate",vec(3,0,64,1));
        row(r,0,3,0,18,1,1,1,1);
        assertEquals(c,viaFlow(false,"cdtOverlapSharpConstantCertificate",vec(3,1,64,1)));
        try { FiniteAlgebraFieldAction.cdtOverlapSharpConstantCertificate(2,1,16,1); fail("L=2 accepted"); } catch(RuntimeException expected) {}
        try { FiniteAlgebraFieldAction.cdtOverlapSharpConstantCertificate(3,3,16,1); fail("Q=3 accepted"); } catch(RuntimeException expected) {}
    }

    /** T717: every selection functional is N_g-homogeneous (no-go), while the order-3 automorphism of J3(O)
     * has 9 signed basis orbits and gives the CONDITIONAL N_g = 3 under the slot-permutation hypothesis. */
    @Test public void task717GenerationNoGoTriality() {
        RationalMatrix c=viaFlow(true,"generationTrialityNoGoCertificate",vec(0));
        row(c,0,27,9,9,1,1,1,1,3);
        row(c,1,96,16,-32,-2108,1,1,1,0);
        notExposed(TwoTierFlow.class,"generationTrialityNoGoCertificate");
        try { FiniteAlgebraFieldAction.generationTrialityNoGoCertificate(1); fail("variant 1 accepted"); } catch(RuntimeException expected) {}
    }

    /** T718: C(x)O is the irreducible Cl(0,7) module (commutant C, omega=-I), su(3) content 1+1+3+3bar, and
     * no Clifford-equivariant non-scalar H1 channel exists (H1 is NOT derived from the octonion Clifford sector). */
    @Test public void task718ComplexOctonionClifford() {
        RationalMatrix c=viaFlow(true,"complexOctonionCliffordH1Certificate",vec(0));
        row(c,0,8,1,0,1,1,64,1,8);
        row(c,1,8,6,2,6,1,1,1,0);
        notExposed(TwoTierFlow.class,"complexOctonionCliffordH1Certificate");
        try { FiniteAlgebraFieldAction.complexOctonionCliffordH1Certificate(1); fail("variant 1 accepted"); } catch(RuntimeException expected) {}
    }
}
