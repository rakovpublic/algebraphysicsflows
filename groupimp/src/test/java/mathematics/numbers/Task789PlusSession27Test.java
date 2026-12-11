package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 27 (T789 Two-Tier real structure, T790 Hahn completion commutant, T785.2 non-D-commuting Euler overlap index, T820 CDT local symmetry):
 * registered operations through the typed flows. Expected values are the theorems/finite results of docs/audit/TASK789_PLUS_MATHEMATICAL_RESULTS.md
 * and are recomputed independently by tools/session27_controls.py (own Cayley-Dickson Dixon product, own simplicial complexes, Fractions); they are
 * not inputs of the operations. */
public class Task789PlusSession27Test {
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static RationalVector vector(Rational... x) { return new RationalVector(x); }
    static void eq(long n,Rational x) { assertEquals(Rational.of(n),x); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }

    /** T789.1-T789.4 on the actual RationalDixonZ2 product. */
    @Test public void task789DixonRealStructureGradingOrderZeroAndChiralityProjectorLemma() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=get(TwoTierFlow.twoTierDixonRealStructureCertificate(m,ints(7)));
        // nucleus: left = middle = right = 16 = (C x H x 1) + (C x H x 1)U, centre C (real dim 2), U in the nucleus
        eq(16,r.get(0,0)); eq(16,r.get(0,1)); eq(16,r.get(0,2)); eq(16,r.get(0,3)); eq(2,r.get(0,4)); eq(1,r.get(0,5)); eq(1,r.get(0,6)); eq(5632,r.get(0,7));
        // kappa: automorphism, antilinear, colour-equivariant, commutes with R_U, no order zero
        eq(0,r.get(1,0)); eq(1,r.get(1,1)); eq(1,r.get(1,2)); eq(1,r.get(1,3)); eq(1,r.get(1,4)); eq(0,r.get(1,5));
        // native * (RationalDixonZ2.conjugate) and *_-: anti-automorphisms with order zero, but NOT colour-equivariant
        for(int row=2;row<=3;row++) { eq(1,r.get(row,0)); eq(0,r.get(row,1)); eq(1,r.get(row,2)); eq(0,r.get(row,3)); eq(1,r.get(row,5)); }
        // Y' = kappa o coefficientwise conjugation (no alpha): colour-equivariant, order zero, commutes with R_U; Y''' = Y' o theta anticommutes with R_U
        eq(0,r.get(4,0)); eq(1,r.get(4,3)); eq(1,r.get(4,4)); eq(1,r.get(4,5));
        eq(0,r.get(5,0)); eq(1,r.get(5,2)); eq(1,r.get(5,3)); eq(-1,r.get(5,4)); eq(1,r.get(5,5));
        // KO-6 signs on D for Gamma=R_U, J=Y''', chiral weak R(ImH P+), colour compatibility
        for(int c=0;c<8;c++) eq(1,r.get(6,c));
        // chirality-projector lemma: R(P+) in A and J R(P+) J^-1 = R(P-) force every odd first-order D to vanish
        eq(128,r.get(7,0)); eq(0,r.get(7,1)); eq(1,r.get(7,2)); eq(1,r.get(7,3));
        // Lambda factor: spacelike s gives J=r_s x Y''' with J^2>0 and J Gamma = -Gamma J for Gamma=(omega_R x i)(1 x R_U)
        eq(1,r.get(8,0)); eq(1,r.get(8,1)); eq(1,r.get(8,2)); eq(1,r.get(8,3)); eq(-1,r.get(8,4)); eq(1,r.get(8,5));
        try { get(TwoTierFlow.twoTierDixonRealStructureCertificate(m,ints(2))); fail(); } catch(RuntimeException expected) { }
    }

    /** T790: degreewise commutant grows with the window; translation equivariance restores M8(R); the alpha-parity twist leaves M4(R)+M4(R). */
    @Test public void task790HahnCompletionCommutant() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int mode=0;mode<3;mode++) {
            RationalMatrix r=get(TwoTierFlow.dixonHahnCompletionCommutantCertificate(m,ints(7,mode,3)));
            eq(64,r.get(0,0)); eq(1,r.get(0,1)); eq(192,r.get(0,2)); eq(64,r.get(0,3));
            if(mode==1) { eq(32,r.get(0,4)); eq(4,r.get(0,5)); eq(4,r.get(0,6)); eq(4,r.get(1,0)); eq(0,r.get(1,1)); eq(0,r.get(1,2)); eq(3,r.get(1,3)); }
            else { eq(64,r.get(0,4)); eq(8,r.get(1,0)); eq(1,r.get(1,1)); eq(1,r.get(1,2)); eq(8,r.get(1,3)); }
        }
        try { get(TwoTierFlow.dixonHahnCompletionCommutantCertificate(m,ints(7,3,3))); fail(); } catch(RuntimeException expected) { }
    }

    /** T785.2: exact Q(i) inertia. Smooth or trivial links give index chi(K) for both Wilson terms; rough links with the non-commuting Laplacian
     * Wilson term give an index different from chi (a lattice artefact outside the admissible regime), never a flux-proportional index. */
    @Test public void task785EulerGradedOverlapIndexIsEulerCharacteristicForSmoothFields() {
        ConcreteMathematics m=new ConcreteMathematics();
        Rational mass=Rational.of(3,2);
        RationalMatrix a=get(DAOModuleFlow.simplicialEulerOverlapIndexCertificate(m,vector(Rational.ZERO,Rational.of(3),Rational.of(7),mass,Rational.ONE)));
        eq(2,a.get(0,0)); eq(2,a.get(0,1)); eq(0,a.get(0,4)); eq(1,a.get(0,5)); eq(1,a.get(0,6)); eq(26,a.get(0,7));
        RationalMatrix b=get(TwoTierFlow.simplicialEulerOverlapIndexCertificate(m,vector(Rational.ZERO,Rational.of(3),Rational.ZERO,mass,Rational.ONE)));
        eq(0,b.get(0,0)); eq(2,b.get(0,1)); eq(1,b.get(0,5));
        RationalMatrix c=get(DAOModuleFlow.simplicialEulerOverlapIndexCertificate(m,vector(Rational.ZERO,Rational.of(3),Rational.ZERO,mass,Rational.ZERO)));
        eq(2,c.get(0,0)); eq(0,c.get(0,5));
        RationalMatrix t=get(DAOModuleFlow.simplicialEulerOverlapIndexCertificate(m,vector(Rational.ONE,Rational.ONE,Rational.of(8),mass,Rational.ONE)));
        eq(0,t.get(0,0)); eq(0,t.get(0,1)); eq(1,t.get(0,5)); eq(54,t.get(0,7));
        RationalMatrix u=get(DAOModuleFlow.simplicialEulerOverlapIndexCertificate(m,vector(Rational.ONE,Rational.ONE,Rational.ZERO,mass,Rational.ONE)));
        eq(-1,u.get(0,0)); eq(0,u.get(0,1));
        try { get(DAOModuleFlow.simplicialEulerOverlapIndexCertificate(m,vector(Rational.ONE,Rational.ONE,Rational.ONE,mass,Rational.ONE))); fail(); } catch(RuntimeException expected) { }
    }

    /** T820: the apex vertex of a (4,1) simplex has local group S4 whose unique invariant edge line is the timelike slice normal. */
    @Test public void task820CdtLocalSymmetryFixesTheSliceNormalOnlyAtApexVertices() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix apex=get(DAOModuleFlow.cdtSimplexLocalSymmetryCertificate(m,vector(Rational.of(41),Rational.of(4),Rational.of(-1))));
        eq(24,apex.get(0,0)); eq(1,apex.get(0,1)); eq(2,apex.get(0,2)); eq(1,apex.get(0,3)); eq(-22,apex.get(0,4)); eq(1,apex.get(0,5));
        eq(1,apex.get(1,0)); eq(1,apex.get(1,1)); eq(0,apex.get(1,2)); eq(0,apex.get(1,3)); eq(0,apex.get(1,4)); eq(2,apex.get(1,5));
        RationalMatrix base=get(TwoTierFlow.cdtSimplexLocalSymmetryCertificate(m,vector(Rational.of(41),Rational.ZERO,Rational.of(-1))));
        eq(6,base.get(0,0)); eq(2,base.get(0,1)); eq(4,base.get(0,2)); eq(0,base.get(0,3));
        RationalMatrix mid=get(DAOModuleFlow.cdtSimplexLocalSymmetryCertificate(m,vector(Rational.of(32),Rational.ZERO,Rational.of(-1))));
        eq(4,mid.get(0,0)); eq(2,mid.get(0,1)); eq(5,mid.get(0,2)); eq(0,mid.get(0,3));
    }
}
