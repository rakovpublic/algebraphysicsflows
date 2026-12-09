package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 28 (T790 repair, T826, T836-T839, T842): registered operations through the typed flows. Expected values are the theorems/finite
 * results of docs/audit/TASK826_PLUS_MATHEMATICAL_RESULTS.md and are recomputed independently by tools/session28_controls.py (own Cayley-Dickson
 * octonions, own Dixon table, own fold operators and causal-set enumeration, Fractions); they are not inputs of the operations. */
public class Task826PlusSession28Test {
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void eq(long n,Rational x) { assertEquals(Rational.of(n),x); }
    static void row(RationalMatrix m,int r,long... v) { for(int c=0;c<v.length;c++) assertEquals("row "+r+" col "+c,Rational.of(v[c]),m.get(r,c)); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }

    /** T790 repair: every degree of the window is computed. Degreewise commutant = 64K; translation constraints are vacuous at K=1 and give
     * M8(R) (modes 0, 2) or M4(R)+M4(R) (mode 1, dim 32) for every K>=2, including the maximum K=64. */
    @Test public void task790WindowIsComputedForEveryDegree() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int mode=0;mode<3;mode++) for(int k:new int[]{1,2,3,4,8,16,64}) {
            RationalMatrix r=get(TwoTierFlow.dixonHahnCompletionCommutantCertificate(m,ints(7,mode,k)));
            assertEquals(3,r.rows());
            eq(64,r.get(0,0)); eq(1,r.get(0,1)); eq(64L*k,r.get(0,2)); eq(64,r.get(0,3));
            eq(k,r.get(2,0)); eq(1,r.get(2,1)); eq(mode==0?1:2,r.get(2,2)); eq(1,r.get(2,3)); eq(1,r.get(2,4)); eq(mode,r.get(2,5)); eq(1,r.get(2,6)); eq(k>=2?1:0,r.get(2,7));
            if(mode==1 && k>=2) { eq(32,r.get(0,4)); eq(4,r.get(0,5)); eq(4,r.get(0,6)); row(r,1,4,0,0,3); }
            else if(mode==1) { eq(64,r.get(0,4)); row(r,1,8,1,1,3); }
            else { eq(64,r.get(0,4)); row(r,1,8,1,1,8); }
        }
        RationalMatrix u4=get(TwoTierFlow.dixonHahnCompletionCommutantCertificate(m,ints(4,1,2))); eq(32,u4.get(0,4));
        try { get(TwoTierFlow.dixonHahnCompletionCommutantCertificate(m,ints(7,1,65))); fail(); } catch(RuntimeException expected) { }
        try { get(TwoTierFlow.dixonHahnCompletionCommutantCertificate(m,ints(7,1,0))); fail(); } catch(RuntimeException expected) { }
    }

    /** T836/T837/T839 (DA/O): an order-3 holonomy with 2-dim fixed space has centraliser exactly su3_u; its orientation fixes the sign of u;
     * two non-commuting such holonomies leave dim 3; no abelian factor appears at derivation level (max 8+3, centre 0). */
    @Test public void task836DefectHolonomyCentraliser() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.octonionDefectHolonomyCentraliserCertificate(m,ints(1,1,1,0,0,0,0, 0,0,0,1,1,1,0)));
        row(a,0,1,1,1,2,1,8,1,14); row(a,1,1,1,1,4,4,1,4,6); row(a,2,1,1,0,3,1,0,0,0); row(a,3,3,1,11,0,0,14);
        RationalMatrix b=get(DAOModuleFlow.octonionDefectHolonomyCentraliserCertificate(m,ints(1,1,1,0,0,0,0, -1,-1,-1,0,0,0,0)));
        row(b,2,1,1,1,8,2,1,0,0);
        RationalMatrix c=get(DAOModuleFlow.octonionDefectHolonomyCentraliserCertificate(m,ints(1,0,0,1,0,0,1, 0,0,0,0,0,0,0)));
        row(c,0,1,1,1,2,1,8,1,14);
        try { get(DAOModuleFlow.octonionDefectHolonomyCentraliserCertificate(m,ints(1,1,0,0,0,0,0, 0,0,0,0,0,0,0))); fail(); } catch(RuntimeException expected) { }
    }

    /** T837/T839 (Two-Tier): alpha-even u' commutes with alpha and lifts to a Dixon automorphism; alpha-odd u' satisfies alpha g alpha = g^-1 and
     * has no block-diagonal coefficientwise lift. */
    @Test public void task837DixonHolonomyAlphaObstruction() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix odd=get(TwoTierFlow.dixonDefectHolonomyAlphaCertificate(m,ints(0,0,0,1,1,1,0)));
        row(odd,0,-1,0,1,0,0,6,3,8); row(odd,1,32,32);
        RationalMatrix even=get(TwoTierFlow.dixonDefectHolonomyAlphaCertificate(m,ints(1,1,1,0,0,0,0)));
        row(even,0,1,1,0,1,1,6,4,8);
    }

    /** T842: the oriented fold has index eps independent of L and of the number of domain walls; two folds give eps1*eps2. */
    @Test public void task842OrientedFoldIndex() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int L:new int[]{1,2,5,17,48}) for(int e:new int[]{1,-1}) for(int k:new int[]{0,1,3}) if(k<=L) {
            RationalMatrix r=get(DAOModuleFlow.orientedFoldChiralIndexCertificate(m,ints(L,e,0,k,3)));
            eq(e,r.get(0,0)); eq(e,r.get(0,4)); eq(e,r.get(0,5)); eq(L==1?0:k,r.get(0,6)); /* walls actually placed (none fit when L=1) */ eq(e>0?1:0,r.get(0,1)); eq(e>0?0:1,r.get(0,2)); }
        row(get(DAOModuleFlow.orientedFoldChiralIndexCertificate(m,ints(6,1,-1,2,3))),0,1,1,0,-1,-1,-1,2,6);
        row(get(TwoTierFlow.orientedFoldChiralIndexCertificate(m,ints(10,-1,-1,3,5))),0,-1,0,1,-1,1,1,3,10);
        try { get(DAOModuleFlow.orientedFoldChiralIndexCertificate(m,ints(11,1,1,0,1))); fail(); } catch(RuntimeException expected) { }
    }

    /** T826: a link star with full S6 symmetry has natural (Stab-invariant) subspaces of dims 0,1,5,6 only, so no natural 4-dim fibre;
     * S4 and S5 stars and the 3+1 star admit one. */
    @Test public void task826CstLinkFibreNaturality() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix s6=get(DAOModuleFlow.cstLinkFibreNaturalityCertificate(m,ints(7,0, 0,1,0,2,0,3,0,4,0,5,0,6)));
        row(s6,0,7,6,0,720,1,2,1,0); row(s6,1,2,1,0,0,0,1,1,0);
        row(get(DAOModuleFlow.cstLinkFibreNaturalityCertificate(m,ints(6,0, 0,1,0,2,0,3,0,4,0,5))),0,6,5,0,120,1,2,1,1);
        row(get(TwoTierFlow.cstLinkFibreNaturalityCertificate(m,ints(5,0, 0,1,0,2,0,3,4,0))),0,5,3,1,6,2,5,1,1);
        row(get(DAOModuleFlow.cstLinkFibreNaturalityCertificate(m,ints(8,0, 0,1,0,2,0,3,0,4,0,5,0,6,0,7))),0,8,7,0,5040,1,2,1,0);
        try { get(DAOModuleFlow.cstLinkFibreNaturalityCertificate(m,ints(3,0, 0,1,1,2,2,0))); fail(); } catch(RuntimeException expected) { }
    }
}
