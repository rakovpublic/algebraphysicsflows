package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 61 (T1501-T1550): the single focused test of the session. Every Session 61 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Assertions are exact invariants of the native construction (no hypercharge, flux, family count, root direction or colour basis is
 * supplied). Face 5 (types 2|2) at alpha = 3/4 unless stated.
 */
public class Session61CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final RationalVector F5=q(i(5),r(3,4));
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }

    /** T1505/T1519: D = -det G, class(-g(n,n)) = class(D det G_S), admissible faces have L = Q(sqrt 2) or Q(sqrt 3), never Q. */
    @Test public void t1505UnitNormalDomain(){
        RationalMatrix c=get(DAOModuleFlow.unitNormalDomain61(M,q(r(3,4)))); row(c,0,45,29,45,29,1,1,1,1); row(c,1,12,17,0,0,1,0);
        row(c,2,1,1,6,-18,-18,r(9,16),r(9,16),1); row(c,4,2,2,4,-12,-12,1,1,1); row(c,7,3,4,8,r(-16,3),r(-9,8),1,r(9,16),0);
        RationalMatrix d=get(DAOModuleFlow.unitNormalDomain61(M,q(r(3,2)))); row(d,0,45,29,17,17,1,1,1,1); row(d,1,0,17,0,0,1,0);
        RationalMatrix e=get(DAOModuleFlow.unitNormalDomain61(M,q(r(21,104)))); row(e,0,45,45,0,0,1,1,1,1); row(e,1,0,0,0,0,1,16);
        rejects(() -> get(DAOModuleFlow.unitNormalDomain61(M,q(i(-1)))));
    }

    /** T1506-T1512: Clifford root family, gauge-invariant modulus tau, spectral flatness, tau-dependent gauge masses, U(1)_em obstruction. */
    @Test public void t1506RootModuli(){
        RationalMatrix c=get(DAOModuleFlow.rootModuli61(M,F5));
        row(c,0,12,1,12,1,6,1,1,3); row(c,1,1,1,1,1,0,1,1); row(c,2,289,29,7,5,0,1);
        row(c,3,0,1,0,1,0,10,48,0); row(c,5,1,2,0,16,r(3,4),10,48,0); row(c,8,2,1,0,49,r(48,49),10,48,0); row(c,9,1,1,1,25,r(12,25),10,48,0);
        row(c,10,9,1,0,1,1,1);
    }

    /** T1513-T1516/T1518/T1520: rational split doubled model; B-L forces J; no rational complex structure commutes with g (L = Q(sqrt 3)). */
    @Test public void t1513ChiralDescent(){
        RationalMatrix c=get(DAOModuleFlow.chiralDescent61(M,F5));
        row(c,0,32,10,6,0,96,30,18,12); row(c,1,1,12,6,1,1,6,6,3); row(c,2,1,1,1,1,1,3,1,1); row(c,3,0,1,1,1,1,1,0,6);
    }

    /** T1517/T1521/T1524/T1525/T1542: Majorana-selected rays c = +-1, Y-neutral but B-L-breaking Majorana blocks, spectrum, anomalies vanish identically. */
    @Test public void t1517MajoranaHypercharge(){
        RationalMatrix c=get(DAOModuleFlow.majoranaHypercharge61(M,F5));
        row(c,0,4,-12,-12,2,1,-1,1,1); row(c,1,1,30,2,16,16,2,0,1); row(c,2,-1,30,2,16,16,2,0,1); row(c,3,r(1,2),32,0,0,0,0,0,0); row(c,4,0,32,0,0,0,0,0,0);
        row(c,5,5,r(4,9),r(1,4),r(1,9),r(1,36),2,1,1); row(c,6,0,0,0,0,0,1,16,0); row(c,7,0,30,16,12,4,1);
    }

    /** T1539-T1541/T1543: fluctuation space = 4 doublet units, single-orbit vacuum ellipsoid, stabiliser su(3) + u(1)_em with Q_em = W_0 + Y_+. */
    @Test public void t1539ElectroweakVacuum(){
        RationalMatrix c=get(DAOModuleFlow.electroweakVacuum61(M,F5));
        row(c,0,16,16,-12,r(1,4),r(3,16),4,1); row(c,1,4,1,1,1,12,1,12,1); row(c,2,1,3,9,1,0,0,1,1);
    }

    /** T1534-T1537/T1545: B-L charges 1/3 : 1, q_min = 3, n = 2 only, finite flux window, sign V_min = sign(A kappa q^2 - 1), index not family-universal. */
    @Test public void t1534FluxIndex(){
        RationalMatrix c=get(DAOModuleFlow.fluxIndex61(M,q(i(5),r(3,4),r(1,81))));
        row(c,0,r(1,3),3,1,2,1); row(c,1,r(1,81),9,3,1,0,2,1);
        row(c,2,3,r(1,9),r(11,3),-1,1,3,0,1); row(c,3,6,r(4,9),r(8,3),-1,2,6,0,1); row(c,4,9,1,1,0,3,9,0,1);
        rejects(() -> get(DAOModuleFlow.fluxIndex61(M,q(i(5),r(3,4),i(0)))));
    }

    /** T1529-T1532/T1548: P1 colour/J commutant degrees (4, 4) vs Dixon (2, 2); explicit equivariant embeddings; radical-index and idempotent obstructions. */
    @Test public void t1529IncidenceTargetDegree(){
        RationalMatrix c=get(DAOModuleFlow.incidenceTargetDegree61(M,q(i(2),i(5),r(3,4))));
        row(c,0,64,4,4,8,2,2); row(c,1,3,3,6,1,0,1,1,1); row(c,2,4,4,10,3,0,1,1,1); row(c,3,4,2,7,0,1,1,1,1);
        row(c,4,6,3,15,3,0,0,1,0); row(c,5,9,3,24,5,0,0,0,0); row(c,6,15,5,70,35,0,0,0,0); row(c,7,6,3,15,5,28,7,1,1);
    }

    /** T1527/T1528: P3 orbit on which every CFS spectral functional is constant; P6 fold non-unique (Hom(E+, E-) of dimension 512). */
    @Test public void t1527CfsOrbitSelection(){
        RationalMatrix c=get(DAOModuleFlow.cfsOrbitSelection61(M,q()));
        row(c,0,0,0,1,1,9,1,12,1); row(c,1,1,64,64,16,16,512,1,0);
    }

    /** T1504/T1549: Session 61 dependency graph (68 nodes, acyclic); statuses of the new nodes and the cut dependency of node 47. */
    @Test public void t1549Graph(){
        RationalMatrix c=get(DAOModuleFlow.p1DerivationGraph61(M,F5));
        assertEquals(i(68),c.get(0,0)); assertEquals(Rational.ONE,c.get(0,2));
        int[] want={0,3,3,0,1,1,3,1}; for(int k=0;k<8;k++) assertEquals("node "+(60+k),i(want[k]),c.get(2+60+k,1));
        int last=c.rows()-1; assertEquals(i(0),c.get(last,1)); assertEquals(i(1),c.get(last,4)); assertEquals(i(0),c.get(last,5)); assertEquals(i(3),c.get(last,6));
    }
}
