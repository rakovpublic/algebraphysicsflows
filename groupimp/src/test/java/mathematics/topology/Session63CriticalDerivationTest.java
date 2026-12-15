package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 63 (T1601-T1678): the single focused test of the session. Every Session 63 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Assertions are exact invariants of the native construction; no hypercharge, charge, coupling, family count, flux value, mass, threshold
 * or experimental number is supplied. Face 5 (types 2|2) at alpha = 3/4 unless stated; alpha = 1 is the non-admissible control.
 */
public class Session63CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final RationalVector F5=q(i(5),r(3,4));
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }

    /** T1605/T1606/T1621/T1663: the slab S^3 x I is orientable with H^2(F_2) = 0 (spin, unique structure); S^3 x S^1 has two; a stellar refinement preserves both. */
    @Test public void t1605SpinStructure(){
        RationalMatrix a=get(DAOModuleFlow.spinStructure63(M,q(i(0),i(2),i(0))));
        row(a,0,0,2,0,20,5,10,45,0); row(a,1,1,0,0,1,0,0,1,1); row(a,2,1,0,0,1,0,1,1,1);
        RationalMatrix b=get(DAOModuleFlow.spinStructure63(M,q(i(0),i(3),i(1))));
        row(b,0,0,3,1,60,5,0,150,0); row(b,1,1,1,0,1,1,0,1,1); row(b,2,1,1,0,1,1,1,1,2);
        RationalMatrix c=get(DAOModuleFlow.spinStructure63(M,q(i(1),i(2),i(0))));
        row(c,0,1,2,0,32,8,16,72,0); row(c,2,1,0,0,1,0,1,1,1);
    }

    /** T1606/T1607/T1613/T1614/T1617: Clifford relations on Lambda(V); Cl(V, G) split over Q for c^2 = +g, ramified at two places for c^2 = -g;
     *  four DK species; Gamma over L = Q(sqrt 3) on all 20 simplices at alpha = 3/4 and on none at alpha = 1. */
    @Test public void t1607CliffordFibre(){
        RationalMatrix c=get(DAOModuleFlow.cliffordFibre63(M,q(r(3,4))));
        row(c,0,1,r(-9,16),1,1,0,2,1,1); row(c,1,2,-1,1,1,0,2,1,1); row(c,2,3,-1,1,1,0,2,1,1); row(c,3,4,r(-9,16),1,1,0,2,1,1);
        row(c,4,20,20,20,20,4,20,20,1); row(c,5,4,0,4,4,1);
        RationalMatrix d=get(DAOModuleFlow.cliffordFibre63(M,q(i(1))));
        row(d,0,1,r(-11,16),11,1,0,2,1,1); row(d,1,2,r(-19,16),19,1,0,2,1,0); row(d,4,20,20,20,20,4,0,0,1);
    }

    /** T1608/T1609/T1611: Lambda(T) intertwines Clifford actions on all 45 faces (rational); 40 rational hinge holonomies, spinor norms in 4 classes, 36 non-square. */
    @Test public void t1608SpinTransport(){
        RationalMatrix c=get(DAOModuleFlow.spinTransport63(M,q(r(3,4))));
        row(c,0,r(3,4),45,45,45,1); row(c,1,40,40,40,10,4,36,4,1);
        row(c,2,r(-117,125),5,r(-2035,2197),13,r(-5,13),13,r(-123,845),5);
        row(c,3,r(2793,10985),65,r(33,65),65,r(119,169),1,r(9417,10985),65); row(c,4,r(2035,2197),13,r(837,845),5,0,0,0,0);
    }

    /** T1610/T1612/T1617/T1618: four endpoint domains; on S^3 x I every DK index vanishes; on S^2 x I the index depends on the endpoint condition (2, -2, 0, 0). */
    @Test public void t1610DiracKahlerBoundary(){
        RationalMatrix a=get(DAOModuleFlow.diracKahlerBoundary63(M,q(i(3),i(2))));
        row(a,0,0,1,0,0,1,0,0,2); row(a,1,1,0,1,0,0,1,0,2); row(a,2,2,0,0,0,0,0,0,0); row(a,4,1,1,0,0,1,0,1,0);
        RationalMatrix b=get(DAOModuleFlow.diracKahlerBoundary63(M,q(i(2),i(3))));
        row(b,0,0,1,0,1,0,0,2,2); row(b,1,1,0,1,0,1,0,-2,2); row(b,4,1,1,2,2,1,1,0,0);
    }

    /** T1613/T1615/T1616/T1623-T1626/T1634/T1635: chiral weak action on H, vector-like species algebra, product-graded anomaly traces vanish, spin-charge through B-L only. */
    @Test public void t1623CombinedCarrier(){
        RationalMatrix c=get(DAOModuleFlow.combinedCarrier63(M,F5));
        row(c,0,16,0,1,0,16,1,1,1); row(c,1,16,1,0,1,1,8,1,0); row(c,2,0,0,0,0,0,1,32,1); row(c,3,6,0,18,0,1,36,36,0);
    }

    /** T1629-T1631/T1636/T1646: on the slice span(D_2, T_A) the spectral potential's global minimum has s = 0 for every positive moments (A_M fails at the vacuum). */
    @Test public void t1629MajoranaVacuum(){
        RationalMatrix c=get(DAOModuleFlow.majoranaVacuum63(M,F5));
        row(c,0,2,0,0,64,4,48,576,1); row(c,1,64,64,192,1,110592,64512,-6144,0); row(c,2,48,1,16,1,0,1,48,2304); row(c,3,9,9,13,1);
    }

    /** T1638-T1645/T1647: 16 invariant quadratic forms on the Higgs space (spectral selects 1); 6 isotypes separated by native Casimirs. */
    @Test public void t1639HiggsInvariants(){
        RationalMatrix c=get(DAOModuleFlow.higgsInvariants63(M,F5));
        row(c,0,16,16,16,1,15,12,1,6); row(c,1,6,1,5,1,8,1);
    }

    /** T1649-T1656: commutative 12-dimensional commutant, multiplicity one on all 6 isotypes, 64 universal sign patterns none in g, instantons non-universal. */
    @Test public void t1649FamilyMultiplicity(){
        RationalMatrix c=get(DAOModuleFlow.familyMultiplicity63(M,F5));
        row(c,0,12,1,6,2,64,0,1,0); row(c,1,3,3,4,2,1,1,1);
    }

    /** T1657-T1659: the slope parametrisation produces only admissible alpha and recovers every admissible alpha with p, q <= 200; alpha non-redundant. */
    @Test public void t1657AlphaConic(){
        RationalMatrix c=get(DAOModuleFlow.alphaConic63(M,q(i(6))));
        row(c,0,6,47,21,21,1,1); row(c,1,200,2,2,1); row(c,2,r(9,16),r(169,256),1,r(5,64),1);
    }

    /** T1660-T1664: one configuration class over the minimal slice; NUMERICAL spectral dimension below 4 at every probed scale. */
    @Test public void t1660CdtEnsemble(){
        RationalMatrix c=get(DAOModuleFlow.cdtEnsemble63(M,q(i(6))));
        row(c,0,6,120,1,120,1,10,10,1); assertEquals(Rational.ONE,c.get(1,7));
        assertTrue(c.get(1,6).compareTo(i(2))<0);
    }

    /** T1671/T1672: sigma is Y_+-neutral, colour/weak singlet; no kinetic mixing at Lambda; B independent of the native B-L scale (max 65/106). */
    @Test public void t1671RgThreshold(){
        RationalMatrix c=get(DAOModuleFlow.rgThreshold63(M,F5));
        row(c,0,-192,-128,0,-320,1,1); row(c,1,-48,-48,0,1,1,1,1); row(c,2,r(115,218),r(5,9),r(125,214),r(65,106),r(65,106));
    }

    /** T1669/T1670/T1673: gE positive on all simplices, g reductive with negative-definite trace form, U(1)_J anomalous only with SU(2)^2. */
    @Test public void t1673HilbertBrst(){
        RationalMatrix c=get(DAOModuleFlow.hilbertBrst63(M,F5));
        row(c,0,20,20,20,1,1); row(c,1,13,11,2,1,1,1); row(c,2,-192,0,1,1,1,1);
    }

    /** T1604/T1622/T1637/T1648/T1656/T1667/T1678: 16-node acyclic chain, statuses recomputed from the Session 63 operations. */
    @Test public void t1678Graph(){
        RationalMatrix c=get(DAOModuleFlow.p1DerivationGraph63(M,F5));
        int[] st={0,0,0,0,1,1,3,3,3,0,3,3,1,4,4,4}; for(int k=0;k<16;k++) assertEquals("node "+k,i(st[k]),c.get(k,1));
        row(c,16,16,20,1,5,3,5,3);
    }

    @Test public void invalidInputsRejected(){
        rejects(()->get(DAOModuleFlow.spinStructure63(M,q(i(9),i(2),i(0)))));
        rejects(()->get(DAOModuleFlow.cliffordFibre63(M,q(i(-1)))));
        rejects(()->get(DAOModuleFlow.diracKahlerBoundary63(M,q(i(5),i(2)))));
        rejects(()->get(DAOModuleFlow.alphaConic63(M,q(i(1)))));
        rejects(()->get(DAOModuleFlow.cdtEnsemble63(M,q(i(2)))));
    }
}
