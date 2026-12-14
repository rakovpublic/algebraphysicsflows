package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 58 (T1391-T1420; P1): integration of the Session 58 exact capabilities with the native CDT-DA/O carrier, called through the registered typed flows
 * of {@link DAOModuleFlow}. Assertions are exact structural invariants of the native construction; no Standard-Model table, charge or multiplicity is
 * supplied. Face 5 (types 2|2) and face 4 (types 2|3, the mixed rank-jump family) at alpha = 3/4.
 */
public class Task1391PlusSession58Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static final Rational ONE=Rational.ONE, ZERO=Rational.ZERO;
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static RationalVector base(){ return q(i(5),r(3,4)); }
    static RationalVector mixed(){ return q(i(4),r(3,4)); }
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }

    @Test public void t1394BridgeExtensionIsTypeDependentAndConditional(){
        RationalMatrix c=get(DAOModuleFlow.nativeBridgeExtension58(M,base()));
        row(c,0,2,2,-12,3,1,2,1,1);                 // L = Q(sqrt 12) = Q(sqrt 3) from the actual J^2 = -12
        row(c,1,1,1,1,1,1,1,1,1);                   // Jhat^2 = -1, commutes with colour, Gamma, D0, weak, k; h-skew; irrational
        row(c,2,0,128,80,0,1,0,1,0);                // rational NO_GO; L-bridge with Casimirs: 80-dim, invertible witness; psi still needed
        row(c,3,2,-12,0,2,-12,0,1,1);               // sqrt(-1) not in L; L differs from K = Q(sqrt(-3))
        rejects(() -> get(DAOModuleFlow.nativeBridgeExtension58(M,q(i(5)))));
    }

    @Test public void t1402GradedRealSpectralChecks(){
        RationalMatrix c=get(DAOModuleFlow.gradedRealSpectralP1(M,base()));
        row(c,0,4,32,1,0,1,16,1,1);                 // Clifford module of (D0, H1, H2, H3), not the regular one
        row(c,1,32,5,1,1,1,1,1,1);                  // even triple over L
        row(c,2,-1,1,0,1,0,6,9,0);                  // Jhat: no KO dimension (order zero fails with the weak in the algebra)
        row(c,3,-1,0,1,1,0,6,9,0);
        row(c,4,16,16,1,4,12,4,1,0);                // internal chirality only; 4D chirality not established
    }

    @Test public void t1403CommutantChainAndRankJumpCause(){
        RationalMatrix c=get(DAOModuleFlow.commutantChain58(M,base()));
        row(c,0,5,r(3,4),2,2,96,64,32,16); row(c,1,8,2,6,1,4,1,1,0);
        RationalMatrix j=get(DAOModuleFlow.rankJumpClassification58(M,base()));
        row(j,0,2,2,1,1,1,1,1,1); row(j,1,3,7,8,8,1,6,1,1);
        RationalMatrix s=get(DAOModuleFlow.carrierScan58(M,base()));
        for(int x=0;x<2;x++) for(int y=0;y<8;y++) { assertEquals(c.get(x,y),s.get(x,y)); assertEquals(j.get(x,y),s.get(2+x,y)); }
    }

    @Test public void t1406WeakDomainAudit(){
        RationalMatrix c=get(DAOModuleFlow.weakDomainAudit58(M,q(i(5),r(3,4),ONE,i(2))));
        row(c,0,3,1,1,2,320,1,1,0); row(c,1,1,1,1,1,1,1,1,1);
        assertEquals(4,c.rows()); row(c,2,16,1,256,256,1); row(c,3,16,1,64,64,1);
        rejects(() -> get(DAOModuleFlow.weakDomainAudit58(M,base())));
    }

    @Test public void t1407GaugeAlgebraChargeLatticeAndGlobalQuotient(){
        RationalMatrix c=get(DAOModuleFlow.gaugeGroupChargeLattice58(M,base()));
        row(c,0,13,1,1,2,11,2,8,3); row(c,1,12,1,1,6,6,6,6,1);   // kernel of order 6 for the torus and for both right-neutral rays
        row(c,2,4,0,1,1,0,-1); row(c,3,2,0,0,-1,1,-1); row(c,4,2,0,0,-1,-1,-1);
        row(c,5,12,1,1,1,0,r(1,3)); row(c,6,6,1,0,-1,1,r(1,3)); row(c,7,6,1,0,-1,-1,r(1,3));
    }

    @Test public void t1410AnomaliesFromCharactersAgreeWithOperatorTensor(){
        RationalMatrix c=get(DAOModuleFlow.anomalyCharacterAudit58(M,base()));
        row(c,0,6,1,1,1,1,1183,0,1); row(c,1,1,-1,1,4,1,0,1,0);
    }

    @Test public void t1413HiggsOrbitByInvariantTheory(){
        RationalMatrix c=get(DAOModuleFlow.higgsOrbitInvariants58(M,base()));
        row(c,0,4,1,12,1,12,1,1,1); row(c,1,1,0,1,0,1,1,3,1); row(c,2,1,1,1,1,4);
    }

    @Test public void t1414BMinusLAndMajorana(){
        RationalMatrix c=get(DAOModuleFlow.bMinusLMajoranaAudit58(M,base()));
        row(c,0,16,10,6,0,6,6,0,1); row(c,1,4,0,1,1,1,1,0,0);
    }

    @Test public void t1415YukawaFlavour(){
        RationalMatrix c=get(DAOModuleFlow.yukawaFlavourAudit58(M,base()));
        row(c,0,16,0,32,4,1,1,0,0);
    }

    @Test public void t1417BVSectorOfTheAbelianPlane(){
        RationalMatrix c=get(DAOModuleFlow.bvP1Sector58(M,q(i(5),r(3,4),i(2),ZERO,i(3))));
        row(c,0,2,0,2,182,56,0,12,0); row(c,1,26,17,14,3,3,0,1,1); row(c,2,1,2,1,0,0,0,0,0);
        rejects(() -> get(DAOModuleFlow.bvP1Sector58(M,q(i(5),r(3,4),i(5),ZERO,i(3)))));
        rejects(() -> get(DAOModuleFlow.bvP1Sector58(M,q(i(5),r(3,4),i(2),ZERO,i(9)))));
    }

    @Test public void t1419NativeIndexHasNoOrderThreeDatum(){
        RationalMatrix c=get(DAOModuleFlow.equivariantIndexP158(M,base()));
        row(c,0,16,16,0,0,0,1,1,4); row(c,1,4,2,0,1,1,0,1,0);
    }

    @Test public void t1404MixedFamilyRankJumpAndRaySeparation(){
        RationalMatrix c=get(DAOModuleFlow.commutantChain58(M,mixed()));
        row(c,0,4,r(3,4),2,3,96,64,32,16); row(c,1,4,4,0,1,4,0,0,1);           // k = 4, abelian
        RationalMatrix j=get(DAOModuleFlow.rankJumpClassification58(M,mixed()));
        row(j,0,2,3,r(9,4),1,3,0,1,1); row(j,1,1,1,4,4,1,0,1,1);               // rho = 9/4, cubic M, only e1 commutes with M
        RationalMatrix s=get(DAOModuleFlow.carrierScan58(M,mixed()));
        row(s,4,r(9,4),1,1,0,0,0,1,0);                                          // M separates Ps pi_3 / Ps pi_4; S is not an h-isometry; no weak su(2) in k
        RationalMatrix e=get(DAOModuleFlow.carrierScan58(M,base()));
        row(e,4,1,1,0,1,1,0,4,0);                                               // equal types: M = 1, S an h-isometry commuting with M (weak never in k: [W,D0] != 0)
        RationalMatrix o=get(DAOModuleFlow.sOddSelectorSearch58(M,base()));
        row(o,0,9,9,0,0,1,1,1,1); row(o,1,2,2,2,2,1,0,0,1);
    }

    @Test public void t1394TypeOneFaceUsesQsqrt2(){
        RationalMatrix c=get(DAOModuleFlow.nativeBridgeExtension58(M,q(i(16),r(3,4))));
        row(c,0,1,1,-18,2,1,2,1,1); row(c,2,0,128,80,0,1,0,1,0);
        RationalMatrix h=get(DAOModuleFlow.higgsOrbitInvariants58(M,q(i(16),r(3,4))));
        row(h,0,4,1,18,1,18,1,1,1); row(h,1,1,0,1,0,1,1,3,1);
    }

    @Test public void t1420DerivationGraph58(){
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph58(M,base()));
        row(g,0,45,82,1,16,14,15,2,8); row(g,1,6,6,29,7,37,27,5,1);             // SM NOT_DERIVED
        assertEquals(ONE,g.get(2+2,1));                                          // bridge: NO_GO over Q -> CONDITIONAL over L_sigma (given psi)
        assertEquals(i(2),g.get(2+37,1)); assertEquals(i(2),g.get(2+38,1));
        assertEquals(ZERO,g.get(2+39,1)); assertEquals(ONE,g.get(2+40,1)); assertEquals(i(3),g.get(2+41,1)); assertEquals(i(3),g.get(2+42,1)); assertEquals(ZERO,g.get(2+43,1)); assertEquals(i(4),g.get(2+44,1));
        assertEquals(45,mathematics.topology.Session58P1Integration.p1NodeNames58().size());
    }
}
