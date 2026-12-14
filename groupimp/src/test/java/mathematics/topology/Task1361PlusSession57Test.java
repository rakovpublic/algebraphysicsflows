package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 57 (T1361-T1390; P1): derivation operations on the native CDT-DA/O carrier, called through the registered typed flows of {@link DAOModuleFlow}.
 * The assertions are structural identities and exact invariants of the native construction (dimensions, square classes, closure, conjugacy, vanishing anomaly
 * tensors); no Standard-Model table is used. Faces 5 (types 2|2) and 16 (types 1|1) at alpha = 3/4, face 10 at alpha = 1/6. */
public class Task1361PlusSession57Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static final Rational ONE=Rational.ONE, ZERO=Rational.ZERO;
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static RationalVector base(){ return q(i(5),r(3,4)); }
    static void flags(RationalMatrix c,int row,int... cols){ for(int j:cols) assertEquals("row "+row+" col "+j,ONE,c.get(row,j)); }

    @Test public void t1366ScalarFieldIsTheCayleyDicksonClassOfTheCausalType(){
        RationalMatrix c=get(DAOModuleFlow.nativeScalarFieldTheorem(M,base()));
        assertEquals(i(2),c.get(0,2)); assertEquals(i(2),c.get(0,3));
        assertEquals(i(-12),c.get(0,4)); flags(c,0,6,7);                   // J^2 = gamma_sigma 1, admissible
        assertEquals(i(3),c.get(1,0)); assertEquals(i(3),c.get(1,1));       // class(-gamma) = 3 for type 2
        flags(c,1,3,4,5,6,7);
        assertEquals(i(16),c.get(2,0)); assertEquals(i(4),c.get(2,1)); flags(c,2,2,4);
        assertEquals(i(-12),c.get(2,3));
        assertEquals(ZERO,c.get(2,5)); assertEquals(ZERO,c.get(2,6)); assertEquals(ZERO,c.get(2,7)); // neither sqrt(-1) nor sqrt(-gamma) in K
        assertEquals(ZERO,c.get(3,0));                                      // no rational central complex structure
        flags(c,3,1,2); assertEquals(ZERO,c.get(3,3)); assertEquals(ZERO,c.get(3,4)); // I = W2 + D0 W2 D0 is one, but breaks the weak and k
        assertEquals(i(12),c.get(3,5)); assertEquals(i(1),c.get(3,6)); assertEquals(i(12),c.get(3,7));
        // causal types 1|1: class 2 (alpha = 3/4 admits both families); another alpha: class 3 again for types 2/3
        RationalMatrix d=get(DAOModuleFlow.nativeScalarFieldTheorem(M,q(i(16),r(3,4))));
        assertEquals(i(1),d.get(0,2)); assertEquals(i(2),d.get(1,0)); flags(d,0,6,7); flags(d,1,3,4,5,6,7);
        RationalMatrix e=get(DAOModuleFlow.nativeScalarFieldTheorem(M,q(i(10),r(1,6))));
        assertEquals(i(3),e.get(1,0)); flags(e,0,6,7); flags(e,1,3,4,5); assertEquals(i(4),e.get(2,1));
        rejects(() -> get(DAOModuleFlow.nativeScalarFieldTheorem(M,q(i(5)))));
    }

    @Test public void t1368CompactCommutantHasAnExplicitIsotypeBasis(){
        RationalMatrix c=get(DAOModuleFlow.compactCommutantDecomposition(M,base()));
        assertEquals(i(8),c.get(0,0)); assertEquals(i(8),c.get(0,1)); flags(c,0,2,3,7);
        assertEquals(i(2),c.get(0,4)); assertEquals(i(2),c.get(0,5)); assertEquals(i(24),c.get(0,6));
        assertEquals(i(16),c.get(1,0)); assertEquals(i(4),c.get(1,1)); assertEquals(i(12),c.get(1,2)); flags(c,1,3,7);
        assertEquals(i(8),c.get(1,4)); assertEquals(r(4,9),c.get(1,5)); assertEquals(r(4,3),c.get(1,6));
        int[] rk={12,4,6,6,2,2,8,24}; for(int j=0;j<8;j++) assertEquals(i(rk[j]),c.get(2,j));
        flags(c,3,0,1,3,5,6); assertEquals(r(-3,4),c.get(3,2)); assertEquals(i(4),c.get(3,4));
        rejects(() -> get(DAOModuleFlow.compactCommutantDecomposition(M,q(i(5),r(3,4),i(1)))));
    }

    @Test public void t1369NoColourCompatibleIsotypeIdentification(){
        RationalMatrix c=get(DAOModuleFlow.isotypeHomClassification(M,base()));
        int[] v={48,24,0,0,12,6,2}; for(int j=0;j<7;j++) assertEquals(i(v[j]),c.get(0,j)); flags(c,0,7);
    }

    @Test public void t1370WeakFamilyIsOneInnerOrbitIncludingInfinity(){
        for(long[] t:new long[][]{{1,2},{-3,1},{2,3},{0,1},{1,0}}) {
            RationalMatrix c=get(DAOModuleFlow.weakOrbitTheorem(M,q(i(5),r(3,4),i(t[0]),i(t[1]))));
            flags(c,0,0,1,2,3,4,5); flags(c,1,0,1,2,3,6);
            Rational cs=c.get(0,6), sn=c.get(0,7); assertEquals(ONE,cs.multiply(cs).add(sn.multiply(sn)));
            assertEquals(t[0]==0?ONE:ZERO,c.get(1,4));                    // distinct from g_0 unless t = 0
        }
        RationalMatrix inf=get(DAOModuleFlow.weakOrbitTheorem(M,q(i(5),r(3,4),i(1),i(0))));
        assertEquals(i(-1),inf.get(0,6)); assertEquals(ZERO,inf.get(0,7)); // the t = infinity member (missing from the Session 56 parametrisation)
        rejects(() -> get(DAOModuleFlow.weakOrbitTheorem(M,q(i(5),r(3,4),i(0),i(0)))));
    }

    @Test public void t1382HiggsMinimumIsOneGaugeOrbitWithU1Stabiliser(){
        RationalMatrix c=get(DAOModuleFlow.higgsGaugeOrbit(M,base()));
        assertEquals(i(4),c.get(0,0)); assertEquals(ONE,c.get(0,1)); assertEquals(i(12),c.get(0,2)); assertEquals(ONE,c.get(0,3)); assertEquals(i(12),c.get(0,4));
        flags(c,0,5,6,7);
        assertEquals(i(3),c.get(1,0)); assertEquals(i(1),c.get(1,1)); flags(c,1,2,4,5); assertEquals(ZERO,c.get(1,3));
        assertEquals(ONE,c.get(1,6)); assertEquals(i(3),c.get(1,7));
        flags(c,2,0,2,3,5); assertEquals(i(1),c.get(2,1)); assertEquals(i(3),c.get(2,4));
    }

    @Test public void t1380AnomalyPlaneAndRightNeutralRays(){
        RationalMatrix c=get(DAOModuleFlow.hyperchargeAnomalyPlane(M,base()));
        assertEquals(i(13),c.get(0,0)); assertEquals(i(13*91),c.get(0,1)); assertEquals(ZERO,c.get(0,2)); flags(c,0,3,4,6,7); assertEquals(i(4),c.get(0,5));
        assertEquals(i(1),c.get(1,0)); assertEquals(i(-3),c.get(1,1)); flags(c,1,2,3,5,6,7); assertEquals(ZERO,c.get(1,4));
        assertEquals(ONE,c.get(2,0)); assertEquals(i(-1),c.get(2,1)); flags(c,2,2,4); assertEquals(i(2),c.get(2,3));
    }

    @Test public void t1389ExtendedGraphIsAcyclicAndSmNotDerived(){
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph57(M,base()));
        assertEquals(i(37),g.get(0,0)); assertEquals(i(66),g.get(0,1)); assertEquals(ONE,g.get(0,2)); assertEquals(ONE,g.get(1,7));
        int derived=0; for(int v=30;v<37;v++) if(g.get(2+v,1).signum()==0) derived++;
        assertEquals(5,derived);                                          // 30,31,32,34,36 derived; 33 conditional; 35 scoped NO_GO
        assertEquals(i(1),g.get(2+33,1)); assertEquals(i(3),g.get(2+35,1));
        assertEquals(ZERO,g.get(2+21,5));                                  // the 4D effective action node is not closed
        assertEquals(i(2),g.get(1,4)); assertEquals(i(7),g.get(1,3));       // bottleneck = bridge (node 2); seven NO_GO ancestors of the sink
    }
}
