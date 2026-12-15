package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Session 67 Part 1 (T2121-T2250, T2291-T2330): the single focused test of the part. Every Session-67 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}. Exact expectations are theorems stated in the operation Javadoc or values recomputed independently by tools/session67/verify_session67.py
 * (M1/M0/G1/G4 inertia via the Session-66 verifier construction, characteristic polynomials and brackets, path-stacked automorphisms, local layer polynomials,
 * extended transfer windows, typed-graph propagation). NUMERICAL entries are doubles rounded to 1e-6 and are only range-checked. The test also writes the native
 * internal-factor and species matrices to docs/audit/evidence/session67/ so that the Python verifier can re-check the algebraic identities on them independently.
 */
public class Session67CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { if(v[j]==null) continue; Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }
    static RationalMatrix show(String name,RationalMatrix a){ StringBuilder b=new StringBuilder("S67 ").append(name).append('\n'); for(int k=0;k<a.rows();k++) { b.append("  ").append(k).append(':'); for(int j=0;j<a.columns();j++) b.append(' ').append(a.get(k,j)); b.append('\n'); } System.out.print(b); return a; }
    static double d(Rational x){ return x.numerator().doubleValue()/x.denominator().doubleValue(); }
    static void near(Rational x,double v,double tol){ assertEquals(v,d(x),tol); }

    /** T2128-T2131, T2206-T2209: congruence M1 = D (I + u^-3 A) D, bipartite spectrum, principal submatrices, certified brackets, path-stacked lower bound. */
    @Test public void t2128M1Thresholds(){
        Rational[][] br={{r(208333,5000000),r(104167,2500000),r(8667,25000),r(173341,500000)},{r(42949,250000),r(858981,5000000),r(555909,1000000),r(555911,1000000)},
            {r(3033921,5000000),r(1516961,2500000),r(846599,1000000),r(846601,1000000)},{r(2315641,1250000),r(1852513,1000000),r(307039,250000),r(614079,500000)},
            {r(21494787,5000000),r(5373697,1250000),r(1626001,1000000),r(1626003,1000000)}};
        int[] states={2,3,6,13,43}; int[][] in1={{2,0,0},{3,0,0},{6,0,0},{12,1,0},{38,5,0}}; int[] aut={0,48,12,4,2};
        for(int m=1;m<=5;m++) { RationalMatrix a=show("m1-threshold ["+m+"]",get(DAOModuleFlow.m1Threshold67(M,q(i(m)))));
            row(a,0,m,states[m-1],1,1,1,1,24); row(a,1,br[m-1][0],br[m-1][1],br[m-1][2],br[m-1][3],in1[m-1][0],in1[m-1][1],in1[m-1][2]);
            row(a,2,4+m,aut[m-1]); if(m>=2) row(a,2,null,null,1,3*(4+m)-10,1,null,1); }
        rejects(()->get(DAOModuleFlow.m1Threshold67(M,q(i(7)))));
    }

    /** T2126-T2128, T2206, T2220-T2222: m = 4 table at (1/2,1,1), y,z-grid independence, M0 singular at m = 1, m = 5 inertia over u, comparator thresholds, G4 never positive. */
    @Test public void t2127MeasureComparison(){
        int[][] t4={{9,4,0},{12,1,0},{9,4,0},{9,4,0}};
        for(int k=0;k<4;k++) { RationalMatrix a=show("measure-comparison [1/2,1,1,4,"+k+"]",get(DAOModuleFlow.measureComparison67(M,q(r(1,2),i(1),i(1),i(4),i(k)))));
            row(a,0,k,4,13,1,t4[k][0],t4[k][1],t4[k][2],1); row(a,1,1,1); }
        Rational[] ys={r(1,8),r(1,2),i(2)}, zs={r(1,4),i(1),i(4)};
        for(Rational y:ys) for(Rational z:zs) { RationalMatrix a=get(DAOModuleFlow.measureComparison67(M,q(y,z,i(1),i(4),i(1)))); row(a,0,1,4,13,1,12,1,0,1); }
        RationalMatrix m0=show("measure-comparison M0 [1,1,1,1,0]",get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),i(1),i(1),i(0))))); row(m0,0,0,1,2,1,1,0,1,1); near(m0.get(1,2),1.0,1e-6);
        int[][] u2={{13,0,0},{13,0,0},{13,0,0},{9,4,0}};
        for(int k=0;k<4;k++) { RationalMatrix a=show("measure-comparison [1,1,2,4,"+k+"]",get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),i(2),i(4),i(k))))); row(a,0,k,4,13,1,u2[k][0],u2[k][1],u2[k][2],1); }
        RationalMatrix g0=show("measure-comparison M0 [1,1,1,4,0]",get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),i(1),i(4),i(0))))); near(g0.get(1,2),3.2530871,1e-5);
        RationalMatrix g1=show("measure-comparison G1 [1,1,1,4,2]",get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),i(1),i(4),i(2))))); near(g1.get(1,2),3.7579358,1e-5);
        for(int m=1;m<=4;m++) { RationalMatrix g4=show("measure-comparison G4 [1,1,1,"+m+",3]",get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),i(1),i(m),i(3))))); row(g4,1,1,1,null,-1,0,1); }
        int[][] m5={{38,5,0},{43,0,0},{43,0,0}}; Rational[] us={i(1),i(2),i(4)};
        for(int k=0;k<3;k++) { RationalMatrix a=get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),us[k],i(5),i(1)))); row(a,0,1,5,43,1,m5[k][0],m5[k][1],m5[k][2],1); }
        RationalMatrix h=show("measure-comparison M1 [1,1,3/2,5,1]",get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),r(3,2),i(5),i(1))))); assertTrue(h.get(0,5).signum()>0); assertEquals(i(0),h.get(0,6));
        rejects(()->get(DAOModuleFlow.measureComparison67(M,q(i(1),i(1),i(0),i(4),i(1)))));
    }

    /** T2201-T2205, T2219: all-layer move-local M1 with flips; local polynomials, windows, exact indefiniteness certificates. */
    @Test public void t2201AllLayerM1(){
        int[][] base={{1,0,2,2},{1,1,3,2},{2,0,3,3},{2,1,8,3},{3,0,6,6},{3,1,47,6}}; int[] cert={0,0,0,1,1,1};
        for(int k=0;k<6;k++) { int m=base[k][0], f=base[k][1]; RationalMatrix a=show("m1-all-layer ["+m+",1,"+f+"]",get(DAOModuleFlow.m1AllLayer67(M,q(i(m),i(1),i(f)))));
            row(a,0,m,f,base[k][2],base[k][3],1,1,1,1); row(a,1,null,null,null,1,1,1,1,24); row(a,2,0,1,0,r(3,2),0,0,0,r(9,10)); row(a,3,1,1,cert[k]);
            if(cert[k]==1) assertTrue(a.get(3,3).signum()<0); }
        RationalMatrix w=get(DAOModuleFlow.m1AllLayer67(M,q(i(1),i(1),i(0)))); near(w.get(3,4),0.36347,2e-3); near(w.get(3,5),2.75127,5e-3);
        RationalMatrix x=get(DAOModuleFlow.m1AllLayer67(M,q(i(2),i(1),i(1)))); row(x,1,6,2,0);
        rejects(()->get(DAOModuleFlow.m1AllLayer67(M,q(i(4),i(1),i(1)))));
    }

    /** T2212-T2228, T2246-T2248: site/link reflection positivity, Z_T exact, primitivity, spectral mirror, Perron profile (NUMERICAL). */
    @Test public void t2223ReflectionTransfer(){
        RationalMatrix a=show("reflection-transfer [4,1,4]",get(DAOModuleFlow.reflectionTransfer67(M,q(i(4),i(1),i(4))))); row(a,0,4,1,4,1,0,1,4,1); row(a,1,r(14469041,165888),r(335249,331776),1); row(a,1,null,null,null,null,null,null,null,1);
        RationalMatrix b=show("reflection-transfer [4,5/4,4]",get(DAOModuleFlow.reflectionTransfer67(M,q(i(4),r(5,4),i(4))))); row(b,0,4,r(5,4),4,1,1,1,4,0);
        RationalMatrix c=show("reflection-transfer [2,1,3]",get(DAOModuleFlow.reflectionTransfer67(M,q(i(2),i(1),i(3))))); row(c,0,2,1,3,1,1,1,2,0); row(c,1,r(305,96),r(193,192),1);
        rejects(()->get(DAOModuleFlow.reflectionTransfer67(M,q(i(5),i(1),i(3)))));
    }

    /** T2291-T2299: native D0 anticommutes with Gamma_int; product grading, KO 6 signs, internal order zero / first order, KD front/back first order, rank mismatch. */
    @Test public void t2291ProductTriple() throws Exception {
        RationalMatrix a=show("product-triple [5,3/4,3,1]",get(DAOModuleFlow.productTriple67(M,q(i(5),r(3,4),i(3),i(1)))));
        row(a,0,32,1,1,1,0,1,1,0); row(a,1,32,0,0,1,1,-12,1,1); row(a,2,0,1,1,1,6,0,1,1); row(a,3,3,1,450,1,1,15,165,0); row(a,4,14,1,1,870); row(a,5,1,1,1,-1,6,0,1,1);
        rejects(()->get(DAOModuleFlow.productTriple67(M,q(i(5),r(3,4),i(9),i(1)))));
        Session57P1Derivation.Data dd=Session57P1Derivation.data(i(5),r(3,4)); StringBuilder js=new StringBuilder("{\n \"source\": \"Session57P1Derivation.data(face=5, alpha=3/4) written by Session67CriticalDerivationTest\",\n");
        js.append(" \"D0\": ").append(json(dd.D)).append(",\n \"Gamma\": ").append(json(dd.G)).append(",\n \"J\": ").append(json(dd.J)).append(",\n \"h\": ").append(json(dd.h)).append(",\n \"colour\": [");
        List<RationalMatrix> col=Session58P1Integration.gaugeGenerators(dd,1); for(int k=0;k<col.size();k++) js.append(k>0?",":"").append(json(col.get(k))); js.append("],\n \"weak\": [");
        List<RationalMatrix> wk=Session58P1Integration.gaugeGenerators(dd,2); for(int k=0;k<wk.size();k++) js.append(k>0?",":"").append(json(wk.get(k))); js.append("]\n}\n");
        write("internal_factor_matrices.json",js.toString());
    }

    /** T2300-T2307: species polarisation sigma e+ sigma = 1 - e+, taste algebra on e+ H (L-dim 4, k = 2), holonomies reduce it to L, two admissible projectors, KO 0 symbol level. */
    @Test public void t2300SpeciesPolarisation() throws Exception {
        RationalMatrix a=show("species-polarisation [3/4]",get(DAOModuleFlow.speciesPolarisation67(M,q(r(3,4))))); row(a,0,r(3,4),16,r(-9,16),1,1,1,0,16); row(a,1,8,4,1,2,2,1,3,1); row(a,2,2,1,1,1,0,1,1);
        rejects(()->get(DAOModuleFlow.speciesPolarisation67(M,q(i(-1)))));
        Object[] car=Session67Derivation.speciesCarrier(r(3,4)); @SuppressWarnings("unchecked") List<RationalMatrix> cl=(List<RationalMatrix>)car[0]; @SuppressWarnings("unchecked") List<RationalMatrix> ga=(List<RationalMatrix>)car[1];
        StringBuilder js=new StringBuilder("{\n \"source\": \"Session67Derivation.speciesCarrier(alpha=3/4) written by Session67CriticalDerivationTest\",\n \"s\": \"").append(car[3]).append("\",\n \"omega\": ").append(json((RationalMatrix)car[2])).append(",\n \"clifford\": [");
        for(int k=0;k<cl.size();k++) js.append(k>0?",":"").append(json(cl.get(k))); js.append("],\n \"holonomies\": ["); for(int k=cl.size();k<ga.size();k++) js.append(k>cl.size()?",":"").append(json(ga.get(k))); js.append("]\n}\n");
        write("species_carrier_matrices.json",js.toString());
    }

    /** T2151-T2200: typed graph counts, invariants, rule probes, gate matrix, repair set / cuts; extension register load-bearing, synergy, minimal scenarios; S66 regression. */
    @Test public void t2151TypedGraph(){
        RationalMatrix a=show("typed-graph [0,0]",get(DAOModuleFlow.typedGraph67(M,q(i(0),i(0))))); row(a,0,158,209,15,28,11,0,1,36); row(a,1,26,39,1,0,8,3,43,38); row(a,2,0,0,0,0,26,0);
        RationalMatrix b=show("typed-graph [0,2047]",get(DAOModuleFlow.typedGraph67(M,q(i(0),i(2047))))); row(b,2,0,8,8,0,54,2047);
        RationalMatrix c=show("typed-graph [2,0]",get(DAOModuleFlow.typedGraph67(M,q(i(2),i(0))))); row(c,0,1,1,1,1,6,6,6,0); for(int p=1;p<6;p++) row(c,p,p+1,6,1,6,6,6,6,0);
        RationalMatrix c2=get(DAOModuleFlow.typedGraph67(M,q(i(2),i(2047)))); row(c2,0,1,null,null,null,null,null,null,3); for(int p=1;p<6;p++) row(c2,p,null,null,null,null,null,null,null,1);
        RationalMatrix pr=show("typed-graph [3,0]",get(DAOModuleFlow.typedGraph67(M,q(i(3),i(0))))); row(pr,0,6,1,2,0,1,1,6,1);
        RationalMatrix ct=show("typed-graph [4,0]",get(DAOModuleFlow.typedGraph67(M,q(i(4),i(0))))); row(ct,0,5,25,26,24,57,1,33,25);
        RationalMatrix nodes=get(DAOModuleFlow.typedGraph67(M,q(i(1),i(0)))); assertEquals(158,nodes.rows());
        RationalMatrix e0=show("extension-register [0]",get(DAOModuleFlow.extensionRegister67(M,q(i(0))))); int[] ch={0,0,3,1,1,1,1,1,0,1,1}; for(int k=0;k<11;k++) row(e0,k,k,ch[k],0,0,0,0);
        RationalMatrix e1=show("extension-register [1]",get(DAOModuleFlow.extensionRegister67(M,q(i(1))))); row(e1,0,0,1); row(e1,7,null,null,null,null,null,null,null,null,13); int nz=0; for(int x=0;x<11;x++) for(int y=0;y<11;y++) if(e1.get(x,y).signum()!=0) nz++; assertEquals(4,nz);
        RationalMatrix e2=show("extension-register [2]",get(DAOModuleFlow.extensionRegister67(M,q(i(2))))); row(e2,0,1,1,4,480,1,1); row(e2,1,1,2,2,384,1,1); row(e2,2,1,3,5,992,1,1); row(e2,3,1,4,-1,-1,0,6);
        RationalMatrix e3=show("extension-register [3]",get(DAOModuleFlow.extensionRegister67(M,q(i(3))))); row(e3,0,93,0,8,8,28);
        RationalMatrix s66=show("six-path-graph-66 regression [5,3/4]",get(DAOModuleFlow.sixPathGraph66(M,q(i(5),r(3,4))))); row(s66,35,35,9,3,2,14,7);
        rejects(()->get(DAOModuleFlow.typedGraph67(M,q(i(5),i(0))))); rejects(()->get(DAOModuleFlow.extensionRegister67(M,q(i(4)))));
    }

    static String json(RationalMatrix m){ StringBuilder b=new StringBuilder("["); for(int x=0;x<m.rows();x++) { b.append(x>0?",":"").append('['); for(int y=0;y<m.columns();y++) b.append(y>0?",":"").append('"').append(m.get(x,y)).append('"'); b.append(']'); } return b.append(']').toString(); }
    static void write(String name,String content) throws Exception { Path dir=Paths.get("..","docs","audit","evidence","session67"); Files.createDirectories(dir); Files.write(dir.resolve(name),content.getBytes(StandardCharsets.UTF_8)); }
}
