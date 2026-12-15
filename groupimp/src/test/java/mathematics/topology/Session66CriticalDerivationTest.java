package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 66 (T1821-T2120): the single focused test of the session. Every Session 66 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Exact expectations are either theorems (stated in the operation Javadoc) or values recomputed independently by
 * tools/session66/verify_session66.py (layer orbits, ranks, inertia, eta invariants, sprinkling means, CFS bounds, octonion commutants, D4 data).
 * NUMERICAL entries are double results rounded to 1e-4 by the operation. All parameters are test inputs. Every result matrix is printed for the evidence log.
 */
public class Session66CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { if(v[j]==null) continue; Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }
    static RationalMatrix show(String name,RationalMatrix a){ StringBuilder b=new StringBuilder("S66 ").append(name).append('\n'); for(int k=0;k<a.rows();k++) { b.append("  ").append(k).append(':'); for(int j=0;j<a.columns();j++) b.append(' ').append(a.get(k,j)); b.append('\n'); } System.out.print(b); return a; }
    static double d(Rational x){ return x.numerator().doubleValue()/x.denominator().doubleValue(); }

    /** T1838-T1848: combined stacked + non-stacked ensemble; count rank 4, histogram ranks, witnesses inside the non-stacked part; relabelling / time reversal exact. */
    @Test public void t1840ActionRankExtended(){
        RationalMatrix a=show("action-rank-extended [1]",get(DAOModuleFlow.actionRankExtended66(M,q(i(1)))));
        row(a,0,1,192,368,560,4,4,23,21); row(a,1,4,22,27,5002,null,null,1,1); row(a,2,1,1,null,null,null,19);
        rejects(()->get(DAOModuleFlow.actionRankExtended66(M,q(i(3)))));
    }

    /** T1831/T1841/T1842: exact squared volumes; Schlaefli identity; exact Theta derivative agrees with finite differences; Jacobian non-zero. */
    @Test public void t1842ReggeSchlaefli(){
        RationalMatrix a=show("regge-schlaefli [3/4]",get(DAOModuleFlow.reggeSchlaefli66(M,q(r(3,4)))));
        row(a,0,r(3,4),r(1,3072),r(1,4608),null,null,1); row(a,1,0,0,null,null,null,null,null,1); row(a,2,null,null,1,1);
        rejects(()->get(DAOModuleFlow.reggeSchlaefli66(M,q(r(1,2)))));
    }

    /** T1866-T1878 / T1828 / T1874: layer orbits (verified in Python), time-reversal bijection, intrinsic empty-order set, layers discarded by the representative rule. */
    @Test public void t1872LayerOrbits(){
        Object[][] r0={{0,24,24,1,1,1,1,2},{1,24,96,4,1,1,1,8},{2,12,208,20,1,1,3,36},{3,12,250,26,1,1,6,45},{4,12,250,26,1,1,6,45},{5,24,96,4,1,1,1,8}};
        int[] pats={24,24,100,84,84,24}, empty={0,0,0,18,18,0};
        for(int g=0;g<6;g++) { RationalMatrix a=show("layer-orbits ["+g+"]",get(DAOModuleFlow.layerOrbits66(M,q(i(g))))); row(a,0,r0[g]);
            row(a,1,1,pats[g],empty[g],1,null,null,((Number)r0[g][2]).intValue()-pats[g],1); }
        rejects(()->get(DAOModuleFlow.layerOrbits66(M,q(i(6)))));
    }

    /** T1879-T1886: closed, orientable, chi 0, Betti (1,1,0,1,1) over F2 and F_p, rational Betti certified, PL vertex links; slice catalogue connected. */
    @Test public void t1884NonstackedTopology(){
        RationalMatrix a=show("nonstacked-topology [4,1]",get(DAOModuleFlow.nonstackedTopology66(M,q(i(4),i(1)))));
        row(a,0,4,1,76,76,76,76,76,76); row(a,1,76,76,20,1,8,1,null,0);
        RationalMatrix b=show("nonstacked-topology [3,1]",get(DAOModuleFlow.nonstackedTopology66(M,q(i(3),i(1))))); row(b,0,3,1,16,16,16,16,16,16); row(b,1,16,16,0,1);
        rejects(()->get(DAOModuleFlow.nonstackedTopology66(M,q(i(6),i(1)))));
    }

    /** T1827/T1859-T1862/T1889-T1893: exact LDL inertia = Descartes; M1 link-reflection positive on the stacked sector, G1/G4/M0 not; extended transfer indefinite. */
    @Test public void t1892TransferInertia(){
        int[][][] inr={{{1,0,1},{2,0,0},{1,1,0},{1,1,0}},{{2,1,0},{3,0,0},{2,1,0},{2,1,0}},{{5,1,0},{6,0,0},{4,2,0},{4,2,0}}}; int[] st={2,3,6};
        for(int m=1;m<=3;m++) for(int k=0;k<4;k++) { RationalMatrix a=show("transfer-inertia [1/2,1,1,"+m+","+k+"]",get(DAOModuleFlow.transferInertia66(M,q(r(1,2),i(1),i(1),i(m),i(k)))));
            int[] e=inr[m-1][k]; row(a,0,k,m,st[m-1],1,e[0],e[1],e[2],1); row(a,1,null,e[1]==0?1:0,1,e[2]==0?1:0); }
        RationalMatrix x=show("transfer-inertia extended [1/2,1,1,1,4]",get(DAOModuleFlow.transferInertia66(M,q(r(1,2),i(1),i(1),i(1),i(4)))));
        row(x,0,4,1,3,1,null,1,null,1); row(x,1,null,0,1);
        rejects(()->get(DAOModuleFlow.transferInertia66(M,q(r(1,2),i(1),i(1),i(3),i(4)))));
        rejects(()->get(DAOModuleFlow.transferInertia66(M,q(i(0),i(1),i(1),i(1),i(0)))));
    }

    /** T1880/T1910-T1912: all small slices positively curved; the neighbourly cyclic 3-sphere C(4,15) is negatively curved: S^3 does not force R > 0. */
    @Test public void t1911SliceCurvatureSign(){
        RationalMatrix a=show("slice-curvature-sign [2]",get(DAOModuleFlow.sliceCurvatureSign66(M,q(i(2)))));
        row(a,0,2,8,8,0,2,1,1,0); row(a,1,15,90,1,1,1,r(56986,10000),r(56987,10000),1);
        rejects(()->get(DAOModuleFlow.sliceCurvatureSign66(M,q(i(4)))));
    }

    /** T1926/T1927/T1930/T1944/T1945: det Gram linear in t with roots 3/8 and 7/12; (4,1) not well-centred; Chebyshev obstruction; midpoint leaves the class. */
    @Test public void t1927SimplexMetricRefinement(){
        RationalMatrix a=show("simplex-metric-refinement [3/4]",get(DAOModuleFlow.simplexMetricRefinement66(M,q(r(3,4)))));
        row(a,0,r(3,4),r(-3,16),r(1,2),0,0,0,1,r(3,8)); row(a,1,r(3,4),r(-7,16),r(3,4),0,0,0,1,r(7,12));
        row(a,2,0,0,1,1,0,1,0,r(1,8)); row(a,3,1,1,2,2,1,r(7,16),r(1,2),0);
        rejects(()->get(DAOModuleFlow.simplexMetricRefinement66(M,q(r(1,2)))));
    }

    /** T1928-T1942/T1954: d d = 0; Betti (1,1,0,1,1); index chi = 0; one FEM zero mode; Clifford commutant 16 -> exactly 4 tastes. */
    @Test public void t1934KahlerDirac(){
        RationalMatrix a=show("kahler-dirac [4,1,3/4]",get(DAOModuleFlow.kahlerDirac66(M,q(i(4),i(1),r(3,4)))));
        row(a,0,4,1); row(a,1,1,1,1,0,1,1,0,0); row(a,2,1,1,null,null,1,null,null,1); row(a,3,16,4,16,1,2,2);
        assertTrue(d(a.get(2,2))>0); assertTrue(d(a.get(2,3))>0);
        rejects(()->get(DAOModuleFlow.kahlerDirac66(M,q(i(4),i(1),r(1,2)))));
    }

    /** T1896-T1924: stationary points from exact Sturm isolation (matching sympy); minima only with extra inputs; native single term runs away; nu_eff identity. */
    @Test public void t1917CcdrRvmKkRadion(){
        RationalMatrix a=show("radion [2,-1,-1,0,0,1/2,1]",get(DAOModuleFlow.ccdrRvmKkRadion66(M,q(i(2),i(-1),i(-1),i(0),i(0),r(1,2),i(1)))));
        row(a,0,2,-1,-1,0,0,1,1,0); row(a,1,1,0,0,1,2,1,0,1); row(a,2,r(1,2),1,r(73,60),r(8,15),r(-3,4),0);
        Object[][] cs={{6,-1,-1,r(1,10),0,2,1,1,1},{6,1,1,r(1,10),0,1,0,1,0},{3,1,1,0,2,2,1,1,1},{1,1,0,0,0,0,0,0,0},{4,0,1,r(-1,4),1,1,1,0,1},{5,-1,1,0,1,1,1,0,1},{2,1,1,0,1,0,0,0,0}};
        for(Object[] c:cs) { Rational[] in=new Rational[7]; for(int k=0;k<5;k++) in[k]=c[k] instanceof Rational?(Rational)c[k]:i(((Number)c[k]).longValue()); in[5]=i(0); in[6]=i(0);
            RationalMatrix b=show("radion "+java.util.Arrays.toString(in),get(DAOModuleFlow.ccdrRvmKkRadion66(M,q(in)))); row(b,0,null,null,null,null,null,c[5],c[6],c[7]); row(b,1,c[8]); }
        rejects(()->get(DAOModuleFlow.ccdrRvmKkRadion66(M,q(i(2),i(1),i(2),i(0),i(0),i(0),i(0)))));
    }

    /** T2006-T2012: eta invariants equal the independent generating-function values; no zero modes (|lambda| >= 3/2; for L(4,1), eps = -1 the k = 0 level is projected out entirely). */
    @Test public void t2011LensDirac(){
        RationalMatrix a=show("lens [3,1,1]",get(DAOModuleFlow.lensDirac66(M,q(i(3),i(1),i(1)))));
        row(a,0,3,1,1,1,r(-4,9),1,r(3,2),0); row(a,1,1,0,2,2,0,6,4,1);
        Object[][] cs={{1,1,1,0},{2,1,1,r(-1,4)},{2,1,-1,r(1,4)},{4,1,1,r(-5,8)},{4,1,-1,r(3,8)},{5,1,1,r(-4,5)},{5,2,1,0},{7,3,1,r(-4,7)},{6,1,1,r(-35,36)},{6,1,-1,r(19,36)}};
        for(Object[] c:cs) { RationalMatrix b=show("lens "+c[0]+","+c[1]+","+c[2],get(DAOModuleFlow.lensDirac66(M,q(i((Integer)c[0]),i((Integer)c[1]),i((Integer)c[2])))));
            row(b,0,null,null,null,null,c[3],1,null,0); row(b,1,1); assertTrue(b.get(0,6).compareTo(r(3,2))>=0); }
        row(get(DAOModuleFlow.lensDirac66(M,q(i(4),i(1),i(-1)))),0,null,null,null,null,null,null,r(5,2));
        rejects(()->get(DAOModuleFlow.lensDirac66(M,q(i(3),i(1),i(-1))))); rejects(()->get(DAOModuleFlow.lensDirac66(M,q(i(4),i(2),i(1)))));
    }

    /** T2013/T2017-T2020/T2027: zero modes = |g| (input); character multiplicities for arbitrary N. */
    @Test public void t2017MonopoleFamilyIndex(){
        RationalMatrix a=show("monopole [3,1]",get(DAOModuleFlow.monopoleFamilyIndex66(M,q(i(3),i(1))))); row(a,0,3,1,3,3,1,3,3,1); row(a,1,1,1,3);
        RationalMatrix b=show("monopole [4,3]",get(DAOModuleFlow.monopoleFamilyIndex66(M,q(i(4),i(3))))); row(b,0,4,3,4,4,3,2,1,0); row(b,1,1,1,0);
        RationalMatrix c=show("monopole [-2,5]",get(DAOModuleFlow.monopoleFamilyIndex66(M,q(i(-2),i(5))))); row(c,0,-2,5,2,-2,2,1,1,0);
        rejects(()->get(DAOModuleFlow.monopoleFamilyIndex66(M,q(i(3),i(0)))));
    }

    /** T1956-T1965/T1975: species projectors exist over L; J exchanges them; J'^2 < 0; only 0, 1 are J-invariant; no covariant Majorana channel. */
    @Test public void t1964DoubledSpecies(){
        RationalMatrix a=show("doubled-species [3/4]",get(DAOModuleFlow.doubledSpecies66(M,q(r(3,4)))));
        row(a,0,r(3,4),null,null,1,1,1); row(a,1,1,1,-1,1,2,1,1); assertTrue(a.get(0,2).signum()<0);
        assertEquals(a.get(0,1),a.get(0,6));
    }

    /** T2057-T2066: identical LCG sprinklings reproduced by the Python verifier (means of integer data, exact to the 1e-4 rounding). */
    @Test public void t2058CstSprinkling(){
        RationalMatrix a=show("cst [200,1,5]",get(DAOModuleFlow.cstSprinkling66(M,q(i(200),i(1),i(5)))));
        row(a,0,200,1,5,r(-54,5),null,787,r(2942,5),r(2476,5)); row(a,1,r(2697,10000),null,-2,null,4);
        assertEquals(1.8981,d(a.get(1,1)),2e-3); assertEquals(19.9359,d(a.get(0,4)),2e-4);
        RationalMatrix b=show("cst [200,0,5]",get(DAOModuleFlow.cstSprinkling66(M,q(i(200),i(0),i(5))))); row(b,0,200,0,5,r(416,5),null,r(3881,5),r(3026,5),r(2463,5)); row(b,1,null,null,1,null,0);
        rejects(()->get(DAOModuleFlow.cstSprinkling66(M,q(i(5),i(0),i(1)))));
    }

    /** T2036-T2050: exact lower bound, attained iff N <= 4; witnesses 67/25 (N = 5) and 8/3 (N = 6); Pauli triple S = 4 not stationary. */
    @Test public void t2040CfsRankOne(){
        Rational[] lb={i(4),i(3),r(8,3),r(5,2),r(12,5)}, sw={i(4),i(3),r(8,3),r(67,25),r(8,3)};
        for(int N=2;N<=6;N++) { RationalMatrix a=show("cfs-rank-one ["+N+"]",get(DAOModuleFlow.cfsRankOne66(M,q(i(N)))));
            row(a,0,N,lb[N-2],N<=4?1:0,sw[N-2],1,N==3?4:0,1,N<=4?1:0); row(a,1,null,1,1,sw[N-2].subtract(lb[N-2])); }
        rejects(()->get(DAOModuleFlow.cfsRankOne66(M,q(i(7)))));
    }

    /** T2081-T2097: Der(O) = 14, colour stabiliser 8, non-derivation u(4) = 16, envelope End(R^8); commutants; selector swapped by the declared Z2. */
    @Test public void t2087TwoTierOperatorAlgebra(){
        for(int k:new int[]{1,7}) { RationalMatrix a=show("two-tier ["+k+"]",get(DAOModuleFlow.twoTierOperatorAlgebra66(M,q(i(k))))); row(a,0,k,14,8,16,64,1,1,2); row(a,1,4,1,8,2,1,1,1,1); }
        rejects(()->get(DAOModuleFlow.twoTierOperatorAlgebra66(M,q(i(8)))));
    }

    /** T2107-T2115: D4 triality is an integral outer automorphism of order 3; A4 (det 5) is not the D4 lattice; crystallographic orders. */
    @Test public void t2109CrystalTriality(){
        RationalMatrix a=show("crystal [4]",get(DAOModuleFlow.crystalTriality66(M,q(i(4))))); row(a,0,24,4,1,3,1,1,1,1); row(a,1,20,5,1,1,4,9,12,1);
        RationalMatrix b=show("crystal [2]",get(DAOModuleFlow.crystalTriality66(M,q(i(2))))); row(b,1,null,null,null,null,2,5,6,1);
        RationalMatrix c=show("crystal [1]",get(DAOModuleFlow.crystalTriality66(M,q(i(1))))); row(c,1,null,null,null,null,1,2,2,0);
        rejects(()->get(DAOModuleFlow.crystalTriality66(M,q(i(9)))));
    }

    /** T2101-T2104: both derived carriers are vector-like (species exchanged by the real structure / Z2): anomaly traces cancel automatically. */
    @Test public void t2103AnomalyLedger(){
        RationalMatrix a=show("anomaly [3/4]",get(DAOModuleFlow.anomalyLedger66(M,q(r(3,4)))));
        row(a,0,r(3,4),null,null,0,null,null,0,1); row(a,1,4,-4,0,4,-4,0,1,1);
    }

    /** T2116-T2118: six-path graph with 35 nodes; SM gates 0/36; SM NOT_DERIVED. */
    @Test public void t2118SixPathGraph(){
        RationalMatrix g=show("six-path-graph [5,3/4]",get(DAOModuleFlow.sixPathGraph66(M,q(i(5),r(3,4)))));
        row(g,22,22,4,65); row(g,23,23,3,66); row(g,24,24,0,66); row(g,25,25,3,66); row(g,26,26,1,66); row(g,27,27,3,66); row(g,28,28,3,66); row(g,29,29,3,66);
        row(g,31,31,0,66); row(g,32,32,0,66); row(g,33,33,3,66); row(g,34,34,4,66); row(g,35,35,null,null,null,null,null,0,1);
    }
}
