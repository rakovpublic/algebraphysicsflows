package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.analytic.NumberFieldMatrix;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import org.junit.Test;

import java.util.Collections;

import static org.junit.Assert.*;

/**
 * Session 60 (T1451-T1500): the single focused test of the session. Every Session 60 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Assertions are exact invariants of the native construction (no Standard-Model table, charge or multiplicity is supplied).
 * Face 5 (types 2|2) at alpha = 3/4 unless stated; the equal-type domain theorem is checked on faces 4-6 (the full 29-face scan is recorded as evidence).
 */
public class Session60CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static RationalVector face(long f){ return q(i(f),r(3,4)); }
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }

    /** T1454: semilinear layer over a real and an imaginary quadratic field (sigma(g) = -g): u sigma(u) = -d, Galois descent dimension. */
    @Test public void t1454SemilinearFixtures(){
        for(long d:new long[]{5,-3}) {
            NumberFieldElement g=ExactScalarExtension.sqrt(i(d)); NumberFieldElement.Field k=g.field(); NumberFieldElement s=g.negate();
            NumberFieldMatrix u=NumberFieldMatrix.identity(k,1).scale(g);
            assertEquals(NumberFieldMatrix.identity(k,1).scale(k.constant(i(-d))),NumberFieldMatrix.semilinearSquare(u,s));
            assertEquals(1,NumberFieldMatrix.semilinearFixedDimension(NumberFieldMatrix.identity(k,1),s));
            RationalMatrix ru=NumberFieldMatrix.semilinearRestriction(u,s); assertEquals(RationalMatrix.identity(2).scale(i(-d)),ru.multiply(ru));
        }
    }

    /** T1456/T1457/T1460/T1461: doubled carrier Res_{L/Q}, sigma = 1 (x) Gal, J-type real structures with KO 0 / KO 6 on Gamma (+) Gamma / Gamma (+) -Gamma. */
    @Test public void t1456DoubledRealStructure(){
        RationalMatrix c=get(DAOModuleFlow.doubledRealStructure60(M,face(5)));
        row(c,0,64,32,16,3,1,1,1,1);
        row(c,1,1,1,1,1,1,32,0,1);
        row(c,2,1,13,1,1,1,1,1,0);
        row(c,3,1,1,1,0,1,1,-1,6);
        row(c,4,1,1,1,1,1,1,1,1);
        rejects(() -> get(DAOModuleFlow.doubledRealStructure60(M,q(i(5)))));
    }

    /** T1463-T1465/T1468: native origin of L (unit normal), root family K(n) = I(n) J, k* = 1 stabiliser = colour + W1 + B-L, residual commutant. */
    @Test public void t1463NativeRootStabilizer(){
        RationalMatrix c=get(DAOModuleFlow.nativeRootStabilizer60(M,face(5)));
        row(c,0,-12,-12,1,3,1,120,120,2);
        row(c,1,12,1,12,1,1,1,1,1);
        row(c,2,1,10,8,1,0,1,1,1);
        row(c,3,8,8,1,1,1,0,1,2);
    }

    /** T1458/T1459/T1471/T1472: Galois-diagonal order-zero failure; first order allowed for Majorana only if the left algebra excludes T3R and B-L. */
    @Test public void t1458DoubledOrderZero(){
        RationalMatrix c=get(DAOModuleFlow.doubledOrderZero60(M,face(5)));
        row(c,0,60,54,0,12,0,32,1036,1);
        row(c,1,24,6,16,15,1,0,0,0);
        row(c,2,1,24,8,144,128,60,56,0);
        row(c,3,2,28,4,144,128,30,32,0);
        row(c,4,3,32,0,144,128,0,0,0);
        row(c,5,4,32,0,144,128,0,0,0);
    }

    /** T1466/T1467: equal-type faces carry the S-automorphism theorem; mixed faces reverse T3R and are not h-isometries. */
    @Test public void t1466EqualTypeDomain(){
        RationalMatrix c=get(DAOModuleFlow.equalTypeDomain60(M,q(r(3,4),i(4),i(6))));
        row(c,0,4,2,3,0,1,0,4,1);
        row(c,1,5,2,2,1,1,1,8,4);
        row(c,2,6,2,3,0,1,0,4,1);
        row(c,3,3,1,1,2,0,2,0,0);
        rejects(() -> get(DAOModuleFlow.equalTypeDomain60(M,q(r(3,4),i(6),i(4)))));
    }

    /** T1469/T1470/T1473/T1474/T1478: spectral Higgs moments, multiplicity-free Yukawa commutant (one family), B-L flux quantisation ratio 1/3. */
    @Test public void t1469HiggsYukawaSpectral(){
        RationalMatrix c=get(DAOModuleFlow.higgsYukawaSpectral60(M,face(5)));
        row(c,0,16,32,2,1,1,3,16,1);
        row(c,1); assertEquals(r(1,32),c.get(1,4)); assertEquals(r(1,32),c.get(1,5)); assertEquals(r(1,32),c.get(1,6)); assertEquals(Rational.ONE,c.get(1,7));
        assertNotEquals(c.get(1,0),c.get(1,1));                       // quartic ratios on Y are not constant
        row(c,2,1,1,2,32,32,1,1,15);
        row(c,3,12,1,4,8,1,6,0,0);
        row(c,4,2,2,6,6,1,1,r(1,9),1);
        row(c,5,r(1,3),3,1,3,1,0,0,0);
    }

    /** T1475-T1477: RVM-KK radion potential on AdS_4 x S^n (n = 5): dS maximum without flux, Freund-Rubin AdS minimum, Minkowski tuning stable. */
    @Test public void t1475RvmKKRadion(){
        RationalMatrix c=get(DAOModuleFlow.rvmKKRadion60(M,q(i(5))));
        row(c,0,5,9,28,8,-280,1,1,0);
        row(c,1,r(28,3),r(-32,3),1120,1,1,0,0,0);
        row(c,2,16,4,320,1,1,0,0,0);
        row(c,3,5,20,r(5,2),4,1,0,0,1);
        rejects(() -> get(DAOModuleFlow.rvmKKRadion60(M,q(i(1)))));
    }

    /** T1484-T1497: six-path maps (P1 geometric coupling, P3 / P6 Pauli presentation maps) and the incidence-radical obstruction (P2, P4, P5). */
    @Test public void t1484CausalPaths(){
        RationalMatrix p1=get(DAOModuleFlow.cdtDaoCoupling60(M,face(5)));
        row(p1,0,5,r(3,4),2,2,-12,-12,3,3);
        row(p1,1,1,1,8,240,1,16,1,32);
        row(p1,2,0,32,1,1,1,2);
        RationalMatrix p3=get(DAOModuleFlow.cfsDaoRepresentation60(M,q()));
        row(p3,0,8,1,8,1,2);
        row(p3,1,16,4,8,8,1,1,1);
        row(p3,2,1,0,8,1,1,4,1);
        RationalMatrix p6=get(DAOModuleFlow.cfsTwoTierRepresentation60(M,q()));
        row(p6,0,1,0,8,0,1,1,16,1);
        row(p6,1,1,1,7,1);
        RationalMatrix ob=get(DAOModuleFlow.causalIncidenceObstruction60(M,q(i(2))));
        row(ob,0,2,15,70,55,35,5,1,35);
        row(ob,1,9,15,24,15,5,3,1,19);
        row(ob,2,16,4,8,8,1,16,1,1);
        row(ob,3,1,1,1);
        rejects(() -> get(DAOModuleFlow.cfsDaoRepresentation60(M,q(i(1)))));
        assertTrue(new CDTToDAO_Coupling(Collections.singletonList(RationalMatrix.identity(1))).constructMap().isEmpty());
    }

    /** T1462/T1498: the Session 60 dependency graph: acyclic, node 37 (L) no longer supplied. */
    @Test public void t1498Graph(){
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph60(M,face(5)));
        row(g,0,60,115,1,20,21,20,0,12);                             // acyclic, longest chain 20; derived 21, conditional 20, supplied 0, NO_GO 12
        row(g,1,7,6,35,9,47,38,7,1);                                 // blocked 7, min cut 6, 35 unresolved sink ancestors (9 NO_GO), sink not closed
        row(g,62,37,33,15,14,34);                                    // 37 nodes depend on L, 33 on psi; 34 non-derived ancestors of the 4D action
        row(g,2+37,37,1);                                            // L: conditional (native origin, no point selection)
    }
}
