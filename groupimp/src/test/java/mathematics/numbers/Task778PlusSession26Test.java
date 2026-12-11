package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session26 (T778 full-carrier j audit, T779 general first-order bound, T783 Yukawa fluctuation rank): registered operations through the
 * DA/O typed flow only. Expected values are the theorems of docs/audit/TASK778_PLUS_MATHEMATICAL_RESULTS.md and are independently recomputed by
 * tools/session26_controls.py; they are not inputs of the operations. */
public class Task778PlusSession26Test {
    static RationalVector vector(Rational... x) { return new RationalVector(x); }
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void eq(long n,Rational x) { assertEquals(Rational.of(n),x); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static RationalMatrix sym(long[][] entries) {
        Rational[][] a=new Rational[16][16]; for(Rational[] r:a) java.util.Arrays.fill(r,Rational.ZERO);
        for(long[] e:entries) { a[(int)e[0]][(int)e[1]]=a[(int)e[0]][(int)e[1]].add(Rational.of(e[2])); if(e[0]!=e[1]) a[(int)e[1]][(int)e[0]]=a[(int)e[1]][(int)e[0]].add(Rational.of(e[2])); }
        return new RationalMatrix(a);
    }
    static RationalMatrix outer(long[] phi) { Rational[][] a=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) a[i][j]=Rational.of(phi[i]*phi[j]); return new RationalMatrix(a); }

    /** T778: on the full carrier j preserves T(+-) x 1 but swaps T+ x W and T- x W; the full j-commutant is the vectorial su(2)_n. */
    @Test public void task778SessionTwentyFiveJIsNotAGlobalQuaternionicStructure() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(long[] kv:new long[][]{{41,4},{32,0}}) {
            RationalMatrix r=get(DAOModuleFlow.cdtQuaternionicStructureFullCarrierAudit(m,vector(Rational.of(kv[0]),Rational.of(kv[1]),Rational.of(-1))));
            assertTrue(r.get(0,0).signum()>0);
            eq(1,r.get(0,1));               // j^2 = -q on all of Lambda x O
            eq(1,r.get(0,2));               // j anticommutes with omega_R x 1 (grade-one generator against the volume)
            eq(1,r.get(0,3));               // ... but commutes with the grading omega_R x L_u on the colour-singlet line
            eq(1,r.get(0,4));               // and ANTIcommutes with it on Lambda x W: T+ x W <-> T- x W
            eq(0,r.get(0,5));               // so j does not preserve the T733 taste chirality on the full carrier
            eq(1,r.get(0,6)); eq(1,r.get(0,7)); // antilinear on the line, complex linear on W
            eq(8,r.get(1,0));               // compact taste algebra u(2)+u(2) on the full carrier
            eq(6,r.get(1,1)); eq(6,r.get(1,2)); // line: sp(1)+sp(1) (the Session 25 line result is correct on the line)
            eq(4,r.get(1,3)); eq(3,r.get(1,4)); // W: su(2)_n + u(1)
            eq(3,r.get(1,5)); eq(3,r.get(1,6)); eq(1,r.get(1,7)); // full carrier: only the vectorial su(2) of rotations about n
            eq(8,r.get(2,0)); eq(2,r.get(2,1)); eq(1,r.get(2,2)); eq(1,r.get(2,3)); // no colour-equivariant antilinear map is nonzero on W
        }
        try { get(DAOModuleFlow.cdtQuaternionicStructureFullCarrierAudit(m,vector(Rational.of(41),Rational.of(4),Rational.ONE))); fail(); } catch(RuntimeException expected) { }
    }

    /** T779: Goursat identities, closed-form N_A/N_B and the general bound on every rank-one channel e_i e_i^T and (e_i+e_j)(e_i+e_j)^T. */
    @Test public void task779GoursatBoundHoldsOnAllCoordinateRankOneChannels() {
        ConcreteMathematics m=new ConcreteMathematics(); int segre=0,total=0;
        for(int i=0;i<16;i++) for(int j=i;j<16;j++) {
            long[] phi=new long[16]; phi[i]=1; if(j!=i) phi[j]=1;
            RationalMatrix r=get(DAOModuleFlow.majoranaFirstOrderGoursatCertificate(m,outer(phi)));
            for(int mode=0;mode<2;mode++) { eq(1,r.get(mode,5)); eq(1,r.get(mode,6)); eq(1,r.get(mode,7)); }
            eq(1,r.get(2,5)); eq(1,r.get(2,6)); total++;
            boolean predicted=(i%4==0) && (j%4==0) && ((i<8)==(j<8));
            assertEquals(predicted,r.get(2,4).equals(Rational.ONE));
            if(predicted) { segre++; eq(32,r.get(0,0)); eq(24,r.get(1,0)); } else { assertTrue(r.get(0,0).compareTo(Rational.of(28))<=0); assertTrue(r.get(1,0).compareTo(Rational.of(23))<=0); }
        }
        assertEquals(136,total); assertEquals(6,segre);
    }

    /** T779: higher-rank and mixed channels, including the rank-two tie of the old stabiliser criterion; the extremal non-Segre values 28 and 23 are attained. */
    @Test public void task779HigherRankChannelsStaySharplyBelowTheSegreValue() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r2=get(DAOModuleFlow.majoranaFirstOrderGoursatCertificate(m,sym(new long[][]{{8,8,1},{12,12,1}})));
        eq(28,r2.get(0,0)); eq(23,r2.get(1,0)); eq(0,r2.get(2,4)); eq(1,r2.get(2,5)); eq(1,r2.get(2,6)); eq(2,r2.get(2,7));
        RationalMatrix col=get(DAOModuleFlow.majoranaFirstOrderGoursatCertificate(m,sym(new long[][]{{9,9,1}})));
        eq(28,col.get(0,0)); eq(0,col.get(2,0)); eq(1,col.get(2,1));   // coloured Segre: Im M in T x w
        RationalMatrix full=get(DAOModuleFlow.majoranaFirstOrderGoursatCertificate(m,RationalMatrix.identity(16)));
        eq(1,full.get(2,5)); eq(1,full.get(2,6)); eq(16,full.get(2,7));
        RationalMatrix gen=get(DAOModuleFlow.majoranaFirstOrderGoursatCertificate(m,sym(new long[][]{{0,5,2},{3,8,1},{8,8,3},{13,14,-1},{12,12,1},{1,1,1}})));
        for(int mode=0;mode<2;mode++) { eq(1,gen.get(mode,5)); eq(1,gen.get(mode,6)); eq(1,gen.get(mode,7)); }
        eq(1,gen.get(2,5)); eq(1,gen.get(2,6));
        RationalMatrix seg=get(DAOModuleFlow.majoranaFirstOrderGoursatCertificate(m,sym(new long[][]{{8,8,1},{8,12,1},{12,12,1}})));
        eq(1,seg.get(2,4)); eq(32,seg.get(0,0)); eq(24,seg.get(1,0)); eq(14,seg.get(0,1)); eq(18,seg.get(0,4)); eq(12,seg.get(0,2)); // non-basis t- direction
    }

    /** T783: closed-form fluctuation ranks, including the gauge-rotated Cartan locus (Y_C is an orbit condition) and the W_U value 12. */
    @Test public void task783FluctuationRankLaw() {
        ConcreteMathematics m=new ConcreteMathematics();
        long[][] cases={
            {1,2,3,5, 0,0,0,0, 2,-1,1,4, 0,0,0,0},   // Session 25 generic blocks
            {1,0,0,2, 0,0,0,0, 3,0,0,5, 0,0,0,0},    // Cartan-aligned
            {1,2,3,5, 0,0,0,0, 2,4,1,4, 0,0,0,0},    // row 1 proportional, row 2 not: W_U 12
            {1,2,3,5, 1,0,0,-1, 0,0,0,0, 0,0,0,0},   // quark block zero, complex lepton block
            {0,0,0,0, 1,0,0,1, 0,0,0,0, 2,0,0,3}};   // purely imaginary diagonal
        long[][] expect={{16,8},{8,4},{12,8},{8,8},{8,4}};
        for(int t=0;t<cases.length;t++) { RationalMatrix r=get(DAOModuleFlow.higgsYukawaFluctuationRankCertificate(m,ints(cases[t])));
            assertEquals(r.get(0,0),r.get(0,1)); assertEquals(r.get(0,2),r.get(0,3)); eq(expect[t][0],r.get(0,0)); eq(expect[t][1],r.get(0,2)); }
        // diagonal Yukawas rotated by u = [[3/5,4/5],[-4/5,3/5]] in SU(2)_{T+}: not Cartan-commuting, still one doublet in W_Q
        Rational a=Rational.of(3,5),b=Rational.of(4,5),z=Rational.ZERO;
        RationalVector rot=vector(a,b,b.multiply(Rational.of(-2)),a.multiply(Rational.of(2)), z,z,z,z, a.multiply(Rational.of(3)),b.multiply(Rational.of(3)),b.multiply(Rational.of(-5)),a.multiply(Rational.of(5)), z,z,z,z);
        RationalMatrix r=get(DAOModuleFlow.higgsYukawaFluctuationRankCertificate(m,rot));
        eq(4,r.get(0,2)); eq(4,r.get(0,3)); eq(1,r.get(0,6)); eq(8,r.get(0,0));
        try { get(DAOModuleFlow.higgsYukawaFluctuationRankCertificate(m,ints(new long[16]))); fail(); } catch(RuntimeException expected) { }
    }

    /** T788: the Session 25 module axiom admits exactly the 64-dimensional simple algebra C = M8(R) of linear actions; coefficientwise colour is the
     * real type 2.1 + [3] inside it, with 3 derivation generators (alpha-odd u). */
    @Test public void task788ModuleAxiomCommutantIsM8R() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=get(TwoTierFlow.dixonModuleAxiomCommutantCertificate(m,ints(7)));
        eq(64,r.get(0,0)); eq(1,r.get(0,1)); eq(1,r.get(0,2)); eq(64,r.get(0,3)); eq(1,r.get(0,4)); eq(32,r.get(0,5)); eq(1,r.get(0,6)); eq(4,r.get(0,7));
        eq(1,r.get(1,0)); eq(1,r.get(1,1)); eq(1,r.get(1,2)); eq(4,r.get(1,3)); eq(6,r.get(1,4)); eq(3,r.get(1,5));
        try { get(TwoTierFlow.dixonModuleAxiomCommutantCertificate(m,ints(3))); fail(); } catch(RuntimeException expected) { }
    }
}
