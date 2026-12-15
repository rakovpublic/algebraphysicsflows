package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 65 (T1745-T1820): the single focused test of the session. Every Session 65 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Exact assertions are invariants of the native construction; NUMERICAL entries are double results rounded to 1e-4 by the
 * operation. Fugacities and alpha are test inputs, not fixed couplings. Every result matrix is also printed for the evidence log.
 */
public class Session65CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { if(v[j]==null) continue; Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }
    static RationalMatrix show(String name,RationalMatrix a){ StringBuilder b=new StringBuilder("S65 ").append(name).append('\n'); for(int k=0;k<a.rows();k++) { b.append("  ").append(k).append(':'); for(int j=0;j<a.columns();j++) b.append(' ').append(a.get(k,j)); b.append('\n'); } System.out.print(b); return a; }

    /** T1752-T1758: count lattice rank 3 (f-relations + N41 = 6N0 - 20T); witness pair with equal counts and different timelike hinge histograms: local action NON-UNIQUE. */
    @Test public void t1755ActionIdentifiability(){
        RationalMatrix a=show("action [1]",get(DAOModuleFlow.actionIdentifiability65(M,q(i(1)))));
        row(a,0,1,192,3,3,1,1,1,20); row(a,1,11,9,9,1,2,1,1,-6); row(a,2,1954,1960,38,40,1,1,1,6);
        RationalMatrix b=show("action [2]",get(DAOModuleFlow.actionIdentifiability65(M,q(i(2)))));
        row(b,0,2,252,3,3,1,1,1,21); row(b,1,15,13,13,1,2,1,1,-6);
        rejects(()->get(DAOModuleFlow.actionIdentifiability65(M,q(i(3)))));
    }

    /** T1759-T1762: closed-form Regge coefficients reproduce the Session 64 fit; R3 separates the witness pair; (G, Lambda, alpha) Jacobian non-zero (open family). */
    @Test public void t1760ReggeExact(){
        RationalMatrix a=show("regge [3/4]",get(DAOModuleFlow.reggeExact65(M,q(r(3,4)))));
        row(a,0,r(3,4),r(44429,10000),r(-1263,10000),r(-212,625),r(9213,2500),r(-212,625),r(12629,5000),1);
        row(a,1,1,r(1111,1000),1,r(9,500),r(147,10000),r(49,500),1,192);
        rejects(()->get(DAOModuleFlow.reggeExact65(M,q(r(1,2)))));
    }

    /** T1763-T1770: a = 120 5^(n-5); four measures with distinct partition functions; G has negative eigenvalues; groupoid vs Aut measure not absorbable for m >= 2. */
    @Test public void t1766MeasureIdentifiability(){
        Rational[][] z3={{r(125,68719476736L),r(3125,3298534883328L),r(4282875,134217728),r(58957875,134217728)},
            {r(8061,4398046511104L),r(3127,3298534883328L),r(1055838375,8589934592L),r(15490038375L,8589934592L)},
            {r(516087,281474976710656L),r(1067443,1125899906842624L),r(229731859125L,549755813888L),r(3289262846625L,549755813888L)},
            {r(33030235,18014398509481984L),r(25618985,27021597764222976L),r(63185504999625L,35184372088832L),r(899718144449625L,35184372088832L)}};
        int[][] neg={{0,0,1,1},{1,0,1,1},{1,0,2,2},{4,1,4,4}}; int[][] cyc={{3,3,0,1,1},{5,3,2,0,0},{11,3,8,0,0},{29,3,26,0,0}};
        for(int m=1;m<=4;m++) { RationalMatrix a=show("measure [1/2,1,1,"+m+"]",get(DAOModuleFlow.measureIdentifiability65(M,q(r(1,2),i(1),i(1),i(m)))));
            row(a,0,m,null,1,4,24,1); row(a,1,z3[m-1][0],z3[m-1][1],z3[m-1][2],z3[m-1][3],1,1,1,1); row(a,2,neg[m-1][0],neg[m-1][1],neg[m-1][2],neg[m-1][3]);
            row(a,4,cyc[m-1][0],cyc[m-1][1],cyc[m-1][2],cyc[m-1][3],cyc[m-1][4]);
            if(m==3) { row(a,0,3,6,1,4,24,1,4,120); row(a,3,4,12,432000000,1296000000,1,4,16,1); } }
        rejects(()->get(DAOModuleFlow.measureIdentifiability65(M,q(r(1,2),i(1),i(1),i(5)))));
        rejects(()->get(DAOModuleFlow.measureIdentifiability65(M,q(i(0),i(1),i(1),i(1)))));
    }

    /** T1771-T1774: exact local layers; cone has four layers per side pattern (N32 = 2, 4, 6, 8); 18 of 96 total orders admit no 2-3 layer. */
    @Test public void t1772LocalMoveLayers(){
        Object[][] r0={{0,24,24,1,1,24,4,4},{1,96,24,4,4,0,7,13},{2,208,100,1,5,96,8,10},{3,250,84,1,5,0,9,11},{4,250,84,1,5,0,9,11}};
        Object[][] r1={{24,0,0,0,1,1,0,24},{24,24,24,24,1,1,0,24},{0,96,112,0,1,1,0,96},{0,86,164,0,1,1,18,96},{0,86,164,0,1,1,18,96}};
        for(int g=0;g<5;g++) { RationalMatrix a=show("layers ["+g+"]",get(DAOModuleFlow.localMoveLayers65(M,q(i(g))))); row(a,0,r0[g]); row(a,1,r1[g]); }
        rejects(()->get(DAOModuleFlow.localMoveLayers65(M,q(i(5)))));
    }

    /** T1775-T1782: non-stacked ensemble; all configurations closed, foliated, S^3 x S^1, vertex links certified; count rank rises to 4 with flips. */
    @Test public void t1778NonstackedEnsemble(){
        RationalMatrix a=show("nonstacked [4,1]",get(DAOModuleFlow.nonstackedEnsemble65(M,q(i(4),i(1)))));
        row(a,0,4,1,76,20,76,76,76,76); row(a,1,3,4,120,120,1,1,null,368);
        RationalMatrix b=show("nonstacked [3,1]",get(DAOModuleFlow.nonstackedEnsemble65(M,q(i(3),i(1))))); row(b,0,3,1,16,0,16,16,16,16);
        rejects(()->get(DAOModuleFlow.nonstackedEnsemble65(M,q(i(6),i(1)))));
    }

    /** T1783-T1790: extended transfer matrix on all slice classes; time-reversal consistent flip counts; negative eigenvalues (no positive transfer operator). */
    @Test public void t1786ExtendedTransfer(){
        RationalMatrix a=show("extended [1/2,1,1,1]",get(DAOModuleFlow.extendedTransfer65(M,q(r(1,2),i(1),i(1),i(1)))));
        row(a,0,1,3,2,1,1,1,1,2); row(a,1,r(538671331,134217728),r(58957875,134217728),r(21604,10000),null,null,null,1,1);
        row(a,2,5,5,120,120,1,0,0,5); row(a,3,6,9,72,824,0,0,6,0); row(a,4,6,8,48,600,1,4,0,0);
        RationalMatrix b=show("extended [1/2,1,1,2]",get(DAOModuleFlow.extendedTransfer65(M,q(r(1,2),i(1),i(1),i(2)))));
        row(b,0,2,8,3,6,1,1,1,5); row(b,1,r(53279511866055L,549755813888L),r(15490038375L,8589934592L),null,null,null,null,4,1);
        row(b,5,7,14,14,7798,0,0,7,0); row(b,9,7,11,12,3000,1,7,0,0);
    }

    /** T1791-T1796: refinement leaves the CDT length class in 4D; FEM eigenvalue converges O(h^2) on S^2, graph Laplacian has a different limit; no continuum limit. */
    @Test public void t1793RefinementMetric(){
        RationalMatrix a=show("refinement [3/4]",get(DAOModuleFlow.refinementMetric65(M,q(r(3,4)))));
        row(a,0,r(3,8),1,1,r(3,4),r(39,100),r(6,25),1,1); row(a,2,1,null,null,1,1,0,0,0);
    }

    /** T1801-T1804: two-term criterion; native single-term potential runs away; no native carrier. */
    @Test public void t1802RadionStability(){
        RationalMatrix a=show("radion min",get(DAOModuleFlow.radionStability65(M,q(i(2),i(-2),i(-4),i(-1),i(1)))));
        row(a,0,2,1,1,-2,-4,-1,1,1); row(a,1,1,2,null,1,0,0,0);
        RationalMatrix b=show("radion max",get(DAOModuleFlow.radionStability65(M,q(i(2),i(-2),i(-4),i(1),i(-1)))));
        row(b,0,2,1,1,-2,-4,1,-1,1); row(b,1,0,2,null,1,0,0,0);
        rejects(()->get(DAOModuleFlow.radionStability65(M,q(i(2),i(-2),i(-2),i(1),i(-1)))));
    }

    /** T1805-T1808: species obstruction at every base; global obstruction holds. */
    @Test public void t1806SpeciesGlobal(){
        RationalMatrix a=show("species [3/4]",get(DAOModuleFlow.speciesGlobal65(M,q(r(3,4)))));
        row(a,0,r(3,4),40,25); row(a,1,1,1,r(-9,16));
    }

    /** T1809-T1816: P1 graph with Session 65 nodes; SM node blocked; six-path ledger with no P1 imports. */
    @Test public void t1812P1Graph(){
        RationalMatrix g=show("p1 graph [5,3/4]",get(DAOModuleFlow.p1DerivationGraph65(M,q(i(5),r(3,4)))));
        row(g,2,2,0); row(g,3,3,3); row(g,4,4,3); row(g,12,12,3); row(g,14,14,3); row(g,21,21,0); row(g,22,22,4);
        row(g,23,23,36,1,null,null,null,null,1); row(g,20,20,4);
        for(int p=0;p<6;p++) { assertEquals(Rational.of(p+1),g.get(24+p,0)); assertEquals(Rational.ZERO,g.get(24+p,6)); }
    }
}
