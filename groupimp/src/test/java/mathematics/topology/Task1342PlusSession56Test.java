package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 56 (T1342-T1360): exact audit of the native CDT-DA/O carrier through the registered typed flows of {@link DAOModuleFlow}. The tests assert
 * structural identities (J^2 = -12*1, Gamma^2 = 1, h-skewness, closure, faithfulness, D^2 = rho 1 on a rational grid), not fitted numbers. */
public class Task1342PlusSession56Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static RationalVector base(){ return q(i(5),r(3,4)); }

    @Test public void t1342NativeCommutantIsSkewClosedAndFaithful(){
        RationalMatrix c=get(DAOModuleFlow.nativeCommutantAudit(M,base()));
        assertEquals(4,c.rows()); assertEquals(8,c.columns());
        // exact nested commutant dimensions on the native 32-dimensional carrier
        assertEquals(i(96),c.get(0,0)); assertEquals(i(64),c.get(0,1));
        assertEquals(i(32),c.get(0,2)); assertEquals(i(16),c.get(0,3));
        assertEquals(i(8),c.get(0,4));  assertEquals(i(2),c.get(0,5));   // compact h-skew commutant dim and its Lie centre
        assertEquals(i(2),c.get(0,6));  assertEquals(i(2),c.get(0,7));   // two simple ideals, both 3-dimensional
        assertEquals(i(320),c.get(1,0)); assertEquals(i(20),c.get(1,1)); assertEquals(i(4),c.get(1,2));
        assertEquals(i(3),c.get(1,3)); assertEquals(i(3),c.get(1,4));
        assertEquals(i(32),c.get(2,0)); assertEquals(i(4),c.get(2,1)); assertEquals(i(12),c.get(2,2));
        for(int j=3;j<=5;j++) assertEquals("flag column "+j,Rational.ONE,c.get(2,j));
        assertEquals(r(-12,1),c.get(2,6));                // J^2 = -12 1 (Session 52: square class 3, not -1)
        assertEquals(Rational.ONE,c.get(2,7));
        // exact dimension monotonicity of the nested commutants
        for(int j=1;j<=4;j++) assertTrue("Comm chain at "+j,c.get(0,j-1).compareTo(c.get(0,j))>=0);
        assertEquals(c.get(0,6),c.get(3,2));            // #simple ideals agrees between the two rows
        assertTrue(c.get(0,7).compareTo(c.get(0,6))<=0);
        assertEquals(Rational.ONE,c.get(1,7));           // the weak algebra is faithful: span = Lie dimension = 3
        assertEquals(i(3),c.get(1,5)); assertEquals(i(3),c.get(1,6));
        assertEquals(i(148),c.get(3,0));                   // dim Comm(weak P_s) on the 16-dimensional + isotype
        assertEquals(i(3),c.get(3,1));
        assertEquals(i(2),c.get(3,2)); assertEquals(i(6),c.get(3,3)); assertEquals(i(8),c.get(3,4)); assertEquals(i(6),c.get(3,5));
        assertEquals(Rational.ONE,c.get(3,6));           // weak preserves both isotypes
        assertTrue(c.get(0,4).signum()>0);               // the h-skew compact commutant is non-trivial
        assertTrue(c.get(3,3).compareTo(c.get(0,4))<=0); // Killing rank at most the algebra dimension
        assertTrue(c.get(3,5).compareTo(c.get(0,4))<=0); // derived dimension at most the algebra dimension
        rejects(() -> get(DAOModuleFlow.nativeCommutantAudit(M,q(i(5)))));
        rejects(() -> get(DAOModuleFlow.nativeCommutantAudit(M,q(i(5),r(3,4),i(1)))));
    }

    @Test public void t1348FullSelfAdjointHiggsSpaceIsACliffordModule(){
        RationalMatrix c=get(DAOModuleFlow.higgsFullFieldAudit(M,q(i(5),r(3,4),i(2),i(1),i(1))));
        assertEquals(4,c.rows()); assertEquals(10,c.columns());
        assertEquals(i(8),c.get(0,0));                   // span of the eight inner fluctuations
        assertEquals(i(4),c.get(0,1));                   // complete self-adjoint fluctuation space
        assertEquals(i(3),c.get(0,2));                   // trace-orthogonal H-basis
        assertEquals(i(135),c.get(0,3));                 // 5 x 3 x 3 x 3 rational grid points
        assertEquals(c.get(0,3),c.get(0,4));             // every grid field satisfies D^2 = rho 1
        assertEquals(Rational.ONE,c.get(0,5));
        for(int j=6;j<10;j++) assertTrue("Clifford square c"+(j-6)+" positive",c.get(0,j).signum()>0);
        assertEquals(Rational.ONE,c.get(0,6));            // D0^2 = 1
        assertEquals(Rational.of(12),c.get(0,7));         // H_1^2 = 12 (native normalisation, not 1)
        assertEquals(Rational.ONE,c.get(1,9));           // Clifford certificate
        assertEquals(i(3),c.get(1,3));                   // minimum set has dimension dim F_sa - 1
        assertEquals(i(1),c.get(1,2));                   // only the rho direction is massive
        assertEquals(r(2,1),c.get(1,0));                 // rho* = f2 / f0
        assertEquals(i(-64),c.get(1,1));                 // V_min = -n f2^2 / (2 f0), n = 32
        assertEquals(Rational.ONE,c.get(3,4));           // bounded below
        assertEquals(i(0),c.get(3,1));                   // no negative H square
        for(int j=6;j<10;j++) assertEquals("generic comparison "+j,Rational.ONE,c.get(2,j));
        // an equal-rho field pair has equal spectral traces (D^2 is scalar)
        assertEquals(Rational.ONE,c.get(1,7));
        rejects(() -> get(DAOModuleFlow.higgsFullFieldAudit(M,q(i(5),r(3,4),i(0),i(1),i(1)))));
        rejects(() -> get(DAOModuleFlow.higgsFullFieldAudit(M,q(i(5),r(3,4),i(2),i(1)))));
    }

    @Test public void t1343WeakAlgebraIsAFamilyNotAPoint(){
        RationalMatrix c=get(DAOModuleFlow.weakAlgebraFamilyAudit(M,q(i(5),r(3,4),i(5))));
        assertEquals(6,c.rows()); assertEquals(8,c.columns());
        assertEquals(i(16),c.get(0,0));
        assertEquals(i(3),c.get(0,1)); assertEquals(i(3),c.get(0,2));
        for(int j=3;j<6;j++) assertEquals("family flag "+j,Rational.ONE,c.get(0,j));
        assertEquals(i(5),c.get(0,6));
        assertEquals(i(5),c.get(0,7));                   // all five parameter values give distinct algebras
        for(int row=1;row<=5;row++) {
            assertEquals(i(3),c.get(row,3));
            for(int j=4;j<8;j++) assertEquals("row "+row+" column "+j,Rational.ONE,c.get(row,j));
        }
        rejects(() -> get(DAOModuleFlow.weakAlgebraFamilyAudit(M,q(i(5),r(3,4),i(2)))));
        rejects(() -> get(DAOModuleFlow.weakAlgebraFamilyAudit(M,q(i(5),r(3,4),i(13)))));
    }
}
