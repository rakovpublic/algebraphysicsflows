package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 64 (T1679-T1744): the single focused test of the session. Every Session 64 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Exact assertions are invariants of the native construction; NUMERICAL entries are double results rounded to 1e-4 by the operation
 * (stated in each operation's javadoc). No CDT coupling, phase label, cosmological value, flux, internal dimension, mass, charge or threshold is supplied.
 */
public class Session64CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }

    /** T1680/T1681: independent spectral re-audit of cdt-ensemble-63 (agreement 0), d_s max 1.98 < 4 on the finite graph, d_s -> 0 at long times; connected d_s diverges (gap). */
    @Test public void t1681SpectralAudit(){
        RationalMatrix a=get(DAOModuleFlow.spectralAudit64(M,q(i(3))));
        row(a,0,3,60,1,1,1,r(569,10000),1,1);
        row(a,1,r(2401,1250),r(17901,10000),r(168,125),r(1323,1250),r(4529,5000),r(437,1250),0,1);
        row(a,2,r(9881,5000),r(1777,1000),r(6699,5000),r(10597,10000),r(4499,5000),r(3533,10000),r(9881,5000),r(39811,10000));
        row(a,3,r(4431,2000),r(20883,10000),r(9463,2500),r(425703,10000),7,20,1,1);
        rejects(()->get(DAOModuleFlow.spectralAudit64(M,q(i(2)))));
    }

    /** T1684/T1685/T1689: triangulated 2-spheres 1,1,2,5,14 and 3-spheres 1,2,5 from the minimal slice; inverse law; the stellar sector is the stacked (LBT) sector. */
    @Test public void t1685SliceCatalogue(){
        RationalMatrix a=get(DAOModuleFlow.sliceCatalogue64(M,q(i(2),i(8))));
        row(a,0,4,1,1,1,r(1,24),1,4,4); row(a,2,6,2,1,2,r(13,48),195,8,8); row(a,4,8,14,7,14,r(133,24),223440,12,12); row(a,5,2,8,23,59,1,1,1,1);
        RationalMatrix b=get(DAOModuleFlow.sliceCatalogue64(M,q(i(3),i(7))));
        row(b,0,5,1,1,1,r(1,120),1,5,5); row(b,1,6,2,1,1,r(5,144),25,8,9); row(b,2,7,5,1,1,r(143,336),2145,11,14); row(b,3,3,7,8,9,1,1,1,1);
    }

    /** T1684-T1688/T1714: 16 closed foliated S^3 x S^1 configurations (T = 3, m = 1); N41 = 6 N0 - 20 T; Regge R linear in counts (residual 0), R3 not. */
    @Test public void t1687LayeredEnsemble(){
        RationalMatrix a=get(DAOModuleFlow.layeredEnsemble64(M,q(i(3),i(1),r(3,4))));
        row(a,0,3,1,r(3,4),16,16,16,16,4); row(a,1,3,3,1,15,17,60,78,3);
        row(a,2,r(9213,2500),r(-212,625),r(12629,5000),0,1,r(907,10000),1,192);
        rejects(()->get(DAOModuleFlow.layeredEnsemble64(M,q(i(3),i(1),r(1,2)))));
    }

    /** T1689-T1692: symmetric transfer matrices for both measures; orbit measure m = 2 has a negative eigenvalue (no H = -ln T), the Aut measure m = 3 is positive definite; gluing law. */
    @Test public void t1690TransferMatrix(){
        RationalMatrix a=get(DAOModuleFlow.transferMatrix64(M,q(r(1,2),i(1),i(1),i(2),i(0))));
        row(a,0,2,3,1,1,1,1,1,2); row(a,1,2,1,0,0,1,r(3,2500),r(581,5000),r(171,2500));
        row(a,2,r(8061,4398046511104L),r(161393,72057594037927936L)); row(a,2,a.get(2,0),a.get(2,1),a.get(2,2),1,1,1); row(a,3,1,1,1,0,0,40,1);
        RationalMatrix b=get(DAOModuleFlow.transferMatrix64(M,q(r(1,2),i(1),i(1),i(3),i(1))));
        row(b,0,3,6,1,1,1,1,1,3); row(b,1,6,0,0,1,1); row(b,3,1,1,1,3,0,440,1);
    }

    /** T1696/T1698-T1700: Z_T > 0 polynomial (no finite-volume transition); chi_max(T) saturates at chi_inf(m); Lee-Yang zeros stay away from the real axis. */
    @Test public void t1699PhaseDiagnostics(){
        RationalMatrix a=get(DAOModuleFlow.phaseDiagnostics64(M,q(i(1),i(1),i(2),i(0))));
        row(a,0,3,6,1,0,r(10667,10000),r(4271,10000),r(4931,5000),r(9467,10000));
        row(a,5,8,16,1,0,r(3013,2500),r(2281,10000),r(869,1250),r(6813,10000));
        row(a,7,2,0,r(12071,10000),r(5673,5000),1,r(1,2)); row(a,8,1,1,r(12071,2500),1,0);
    }

    /** T1710-T1714: primitive transfer, exponentially decaying slice-volume correlations, exact reflection symmetry G(dt) = G(T - dt): no temporal order. */
    @Test public void t1712TemporalOrder(){
        RationalMatrix a=get(DAOModuleFlow.temporalOrder64(M,q(r(1,2),i(1),i(1),i(2))));
        row(a,0,2,1,r(581,5000),r(171,2500),r(2323,5000),1,0,1); row(a,1,r(381,10000),r(49,5000),r(1,1250),r(1,10000),0);
        row(a,2,r(484748141271219200L,1).divide(Rational.of(new java.math.BigInteger("75325430010640252921")))); row(a,2,a.get(2,0),a.get(2,1),a.get(2,2),a.get(2,3),1,1,1);
    }

    /** T1696/T1701/T1702: MM order of the slab is chain(L) x chain(5) (fraction 9/19, estimate 2.07); random stacked slices have d_H ~ 2 (tree-like). */
    @Test public void t1701DimensionObservables(){
        RationalMatrix a=get(DAOModuleFlow.dimensionObservables64(M,q(i(4))));
        row(a,0,4,20,90,r(9,19),r(10359,5000),1,1,4); row(a,1,6,17,39,r(601,400),r(11979,10000),13);
        row(a,2,105,21,605,22,r(19381,500),r(395409,2500),r(20287,10000),1);
    }

    /** T1697/T1703: local asynchronous one-step reduction: rule A confluent (abelian, 3125/3125 C5 loads), rule B non-confluent (2393 loads); non-uniform saturation. */
    @Test public void t1697ReductionLaw(){
        RationalMatrix a=get(DAOModuleFlow.reductionLaw64(M,q(i(4),i(3))));
        row(a,0,4,60,166,1,1,1,1,1); row(a,1,48,24,0,3125,0,2393,1,1); row(a,2,1,r(37,30),1,2,46,1);
    }

    /** T1704-T1709: exact Noether/Bianchi identity in D = 4 and D = 7; GB H^4 absent in D = 4; radion runaway; Minkowski tuning untouched; nu and radion potential not derived. */
    @Test public void t1704RvmChiRadion(){
        RationalMatrix a=get(DAOModuleFlow.rvmChiRadion64(M,q(i(4),i(2))));
        row(a,0,4,3,3,3,1,1,r(-2,15),1); row(a,1,2,4,4,0,0,0,1,1); row(a,2,2,-2,0,2,1,1,0,0);
        RationalMatrix b=get(DAOModuleFlow.rvmChiRadion64(M,q(i(7),i(3))));
        row(b,0,7,6,15,3,1,1); row(b,1,5,7,7,0,3,360,1,1); row(b,2,3,-3,0,3,1,1,0,0);
    }

    /** T1715-T1717/T1722: degree 8 compositum; holonomy commutant Q[omega_R] with omega_R^2 = -9/16 (a field): no invariant species projector; Lambda(g_E) positive, Lambda(G) (8, 8). */
    @Test public void t1716SpeciesProjector(){
        RationalMatrix a=get(DAOModuleFlow.speciesProjector64(M,q(r(3,4))));
        row(a,0,r(3,4),8,1,1,40,3,25,0); row(a,1,16,8,2,1,r(-9,16),1,0,1); row(a,2,0,0,4,1,29,16,0,1); row(a,3,8,8,16,0,1,-18,1,1);
    }

    /** T1686/T1688/T1694/T1720/T1721: unit-edge refinement is not flat (cos 1/3, R^2 = 3/8, volume x4); AJL and reflection Wick rotations differ. */
    @Test public void t1720RefinementControl(){
        RationalMatrix a=get(DAOModuleFlow.refinementControl64(M,q(r(3,4))));
        row(a,0,r(1,3),r(25903,10000),r(3,8),4,1,1); row(a,1,5,4,r(17929,5000),r(9243,2500),5,6,7,8);
        row(a,2,r(3,4),r(3,16),r(1,8),r(-9,16),-1,r(9,16),1,1); row(a,3,2,3,r(1,25),r(1,10),0,r(1,5),1,1);
    }

    /** T1725-T1732: all 16 first-order Majorana directions have positive curvature at the spectral vacuum (sigma = 0 strict minimum); B-L unbroken; 13 physical Higgs directions. */
    @Test public void t1727MatterVacuum(){
        RationalMatrix a=get(DAOModuleFlow.matterVacuum64(M,q(i(5),r(3,4))));
        row(a,0,16,1,16,0,0,1,1,r(1,2)); row(a,1,0,1,0,0,0,0,0,0); row(a,2,16,3,13,1,13,9,1);
    }

    /** T1733-T1738 / T1682/T1695/T1724/T1744: six-path ledger without transfers; P1 graph acyclic with 5 blocked nodes and the SM node blocked. */
    @Test public void t1738SixPathAndGraph(){
        RationalMatrix a=get(DAOModuleFlow.sixPath64(M,q(i(4))));
        row(a,0,1,12,0,1,0,0,1); row(a,1,2,1,0,1,r(5,11),r(10631,5000),2); row(a,4,5,1,0,0,1,0,0); for(int p=0;p<6;p++) assertEquals(Rational.ZERO,a.get(p,2));
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph64(M,q(i(5),r(3,4))));
        row(g,21,21,30,1,4,2,10,5,1); row(g,3,3,3,1,3,0,0,3); row(g,6,6,3,1,6,0,0,5); row(g,14,14,3,0,0,0,0,10); row(g,20,20,4,7,20,4,0,13);
    }
}
