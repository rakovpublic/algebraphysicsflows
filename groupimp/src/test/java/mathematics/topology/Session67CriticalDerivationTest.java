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
 * Session 67 Part 1 (T2121-T2250, T2291-T2330), Part 2 (T2251-T2290, T2331-T2440, T2481-T2500) and Part 3 (T2441-T2480, T2501-T2620): the single focused test of the session. Part 2
 * extended the typed graph by 12 nodes (158 -> 170) and Part 3 (T2441-T2480, T2501-T2620) by 21 nodes (170 -> 191); the graph expectations below were updated accordingly
 * (graph extension, not a defect). Every Session-67 operation is called through its registered typed flow in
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
        RationalMatrix a=show("typed-graph [0,0]",get(DAOModuleFlow.typedGraph67(M,q(i(0),i(0))))); row(a,0,191,245,18,28,11,0,1,36); row(a,1,36,41,5,0,20,7,43,39); row(a,2,0,0,0,0,36,0);
        RationalMatrix b=show("typed-graph [0,2047]",get(DAOModuleFlow.typedGraph67(M,q(i(0),i(2047))))); row(b,2,0,8,8,0,66,2047);
        RationalMatrix c=show("typed-graph [2,0]",get(DAOModuleFlow.typedGraph67(M,q(i(2),i(0))))); row(c,0,1,1,1,1,6,6,6,0); for(int p=1;p<6;p++) row(c,p,p+1,6,1,6,6,6,6,0);
        RationalMatrix c2=get(DAOModuleFlow.typedGraph67(M,q(i(2),i(2047)))); row(c2,0,1,null,null,null,null,null,null,3); for(int p=1;p<6;p++) row(c2,p,null,null,null,null,null,null,null,1);
        RationalMatrix pr=show("typed-graph [3,0]",get(DAOModuleFlow.typedGraph67(M,q(i(3),i(0))))); row(pr,0,6,1,2,0,1,1,6,1);
        RationalMatrix ct=show("typed-graph [4,0]",get(DAOModuleFlow.typedGraph67(M,q(i(4),i(0))))); row(ct,0,6,25,26,24,57,1,36,25);
        RationalMatrix nodes=get(DAOModuleFlow.typedGraph67(M,q(i(1),i(0)))); assertEquals(191,nodes.rows());
        RationalMatrix e0=show("extension-register [0]",get(DAOModuleFlow.extensionRegister67(M,q(i(0))))); int[] ch={0,0,3,1,1,1,2,1,0,1,1}; for(int k=0;k<11;k++) row(e0,k,k,ch[k],0,0,0,0);
        RationalMatrix e1=show("extension-register [1]",get(DAOModuleFlow.extensionRegister67(M,q(i(1))))); row(e1,0,0,1); row(e1,7,null,null,null,null,null,null,null,null,13); int nz=0; for(int x=0;x<11;x++) for(int y=0;y<11;y++) if(e1.get(x,y).signum()!=0) nz++; assertEquals(4,nz);
        RationalMatrix e2=show("extension-register [2]",get(DAOModuleFlow.extensionRegister67(M,q(i(2))))); row(e2,0,1,1,4,480,1,1); row(e2,1,1,2,2,384,1,1); row(e2,2,1,3,5,992,1,1); row(e2,3,1,4,-1,-1,0,6);
        RationalMatrix e3=show("extension-register [3]",get(DAOModuleFlow.extensionRegister67(M,q(i(3))))); row(e3,0,114,0,8,8,30);
        RationalMatrix s66=show("six-path-graph-66 regression [5,3/4]",get(DAOModuleFlow.sixPathGraph66(M,q(i(5),r(3,4))))); row(s66,35,35,9,3,2,14,7);
        rejects(()->get(DAOModuleFlow.typedGraph67(M,q(i(5),i(0))))); rejects(()->get(DAOModuleFlow.extensionRegister67(M,q(i(4)))));
    }

    // ============================================================================================ Session 67 Part 2
    /** T2251-T2260, T2271-T2277: unimodular coupling map, Delta unidentifiable on stacked configurations, 1-4 move, Gram determinants and Wick convention. */
    @Test public void t2251ActionMapWick(){
        RationalMatrix a=show("cdt-action-map [3/2,1/5,7/4,1]",get(DAOModuleFlow.cdtActionMap67(M,q(r(3,2),r(1,5),r(7,4),i(1)))));
        row(a,0,r(-27,10),r(39,20),r(7,4),-1,1,r(3,2),r(1,5),r(7,4)); row(a,1,192,368,1,0,4,3,4,1); row(a,2,1,6,0,9,1); row(a,3,r(5,16),r(5,16),1,r(3,8),r(7,12),1,1,1);
        near(a.get(4,0),5.441399,1e-5); near(a.get(4,1),-0.266212,1e-5); near(a.get(4,2),-0.266212,1e-5); near(a.get(4,6),0.0232924,1e-6);
        RationalMatrix b=get(DAOModuleFlow.cdtActionMap67(M,q(i(0),i(0),i(0),r(3,4)))); row(b,3,r(3,16),r(1,8),1,r(3,8),r(7,12),1,1,1);
        RationalMatrix c=show("cdt-action-map [0,0,0,1/2]",get(DAOModuleFlow.cdtActionMap67(M,q(i(0),i(0),i(0),r(1,2))))); row(c,3,r(1,16),r(-1,16),1,r(3,8),r(7,12),0,1,1); row(c,4,-1,-1,-1,-1,-1,-1,-1,-1);
        rejects(()->get(DAOModuleFlow.cdtActionMap67(M,q(i(0),i(0),i(0),i(0))))); rejects(()->get(DAOModuleFlow.cdtActionMap67(M,q(i(0),i(0),i(0)))));
    }

    /** T2261-T2270, T2278-T2290: exact finite branch Z, moments, fixed-boundary profile, M1 inertia on the branch, labelled vs unlabelled, slice-curvature bound. */
    @Test public void t2261Branch(){
        RationalMatrix a=show("cdt-branch [1,1,1,1,4,0]",get(DAOModuleFlow.cdtBranch67(M,q(i(1),i(1),i(1),i(1),i(4),i(0)))));
        row(a,0,1,4,0,2,1,16,8,1); row(a,1,22,52,46,1,36,6,r(43,2),49); row(a,2,r(13,2),r(13,2),r(13,2),0,0,0,0,1); row(a,3,98,r(11,49),1,0,0,r(4,3),1,15);
        RationalMatrix b=show("cdt-branch [1,1,1,1,4,1]",get(DAOModuleFlow.cdtBranch67(M,q(i(1),i(1),i(1),i(1),i(4),i(1)))));
        row(b,0,1,4,1,2,1,r(335233,165888),r(335233,331776),1); row(b,1,22,52,r(17411368,335233));
        RationalMatrix c=show("cdt-branch [1,1,1,2,3,1]",get(DAOModuleFlow.cdtBranch67(M,q(i(1),i(1),i(1),i(2),i(3),i(1)))));
        row(c,0,2,3,1,3,1,r(305,96),r(193,192),1); row(c,3,r(29448,305),r(1225,6544),3,0,r(-9,122),r(11,7),1,15);
        RationalMatrix d=show("cdt-branch [1/2,1/3,1/2,2,6,1]",get(DAOModuleFlow.cdtBranch67(M,q(r(1,2),r(1,3),r(1,2),i(2),i(6),i(1)))));
        row(d,0,2,6,1,3,1); row(d,2,null,null,null,null,null,0,0,1); row(d,3,null,null,2,1,null,r(11,7),1,15);
        RationalMatrix e=get(DAOModuleFlow.cdtBranch67(M,q(r(1,2),r(1,3),r(1,2),i(1),i(4),i(1)))); row(e,3,null,null,2,0);
        rejects(()->get(DAOModuleFlow.cdtBranch67(M,q(i(1),i(1),i(1),i(5),i(4),i(1))))); rejects(()->get(DAOModuleFlow.cdtBranch67(M,q(i(1),i(0),i(1),i(1),i(4),i(1)))));
    }

    /** T2331-T2370: product trace identity, sigma = 0 in the unweighted class (moment independence), weighted witness w = 3, hypercharge ray Y+, residual algebra 12. */
    @Test public void t2331MajoranaProduct() throws Exception {
        RationalMatrix a=show("majorana-product [5,3/4,1]",get(DAOModuleFlow.majoranaProduct67(M,q(i(5),r(3,4),i(1)))));
        row(a,0,16,2,64,64,48,576,192,0); row(a,1,1,1,1,1,4,3,64,1); row(a,2,1,1,1,0,3,1,0,0); row(a,3,1,1,1,1,12,6,1,2);
        RationalMatrix b=get(DAOModuleFlow.majoranaProduct67(M,q(i(5),r(3,4),i(3)))); row(b,2,1,1,3,1,3,3); RationalMatrix c=get(DAOModuleFlow.majoranaProduct67(M,q(i(5),r(3,4),i(2)))); row(c,2,1,1,1,0,3,2);
        rejects(()->get(DAOModuleFlow.majoranaProduct67(M,q(i(5),r(3,4),i(0)))));
        Session57P1Derivation.Data d=Session60P1Derivation.data(i(5),r(3,4)); RationalMatrix BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL);
        List<RationalMatrix> gens=Session60P1Derivation.leftGenerators(d,2); gens.add(Yp);
        List<RationalMatrix> m6=Session58P1Integration.operatorSpace(d,java.util.Collections.singletonList(d.G),java.util.Collections.singletonList(d.J),true,null);
        RationalMatrix A=null; for(RationalMatrix x:Session60P1Derivation.firstOrder(d,m6,gens)) if(Yp.multiply(x).equals(x.multiply(Yp))) { A=x; break; } assertNotNull(A);
        StringBuilder js=new StringBuilder("{\n \"source\": \"Session57P1Derivation.data(face=5, alpha=3/4) + first Y+-neutral first-order KO6 block, written by Session67CriticalDerivationTest (Part 2)\",\n");
        js.append(" \"T3R\": ").append(json(d.T3R)).append(",\n \"BL\": ").append(json(BL)).append(",\n \"Pt\": ").append(json(d.Pt)).append(",\n \"A\": ").append(json(A)).append("\n}\n");
        write("part2_internal_matrices.json",js.toString());
    }

    /** T2371-T2387: six chiral blocks, no universal flux ray in span(T3R, B-L) (NO_GO_SCOPED), indices q Q, lattice twisted index -k with spectral flow. */
    @Test public void t2371FamilyFluxLattice(){
        RationalMatrix a=show("family-flux [5,3/4,1,1,6]",get(DAOModuleFlow.familyFlux67(M,q(i(5),r(3,4),i(1),i(1),i(6)))));
        row(a,0,6,6,1,0,1,1,6,1); row(a,1,-1,1,0,-1,-1,2,-2,-12); row(a,2,-1,1,0,1,-1,2,0,0); row(a,3,-1,3,0,-1,r(1,3),6,r(-2,3),-4); row(a,4,-1,3,0,1,r(1,3),6,r(4,3),8);
        row(a,5,1,1,-25,0,-1,4,-1,-6); row(a,6,1,3,-25,0,r(1,3),12,r(1,3),2); row(a,7,6,0,12,0,0,1,0,1);
        RationalMatrix b=show("family-flux [5,3/4,0,1,3]",get(DAOModuleFlow.familyFlux67(M,q(i(5),r(3,4),i(0),i(1),i(3))))); row(b,0,6,6,1,0,0,1,3,1); row(b,7,2,1,3,0,0,1,0,1);
        RationalMatrix c=get(DAOModuleFlow.familyFlux67(M,q(i(5),r(3,4),i(0),i(1),i(1)))); row(c,0,null,null,null,null,null,null,null,0);
        int[][] pn={{17,15},{37,35},{65,63}};
        for(int L=4;L<=8;L+=2) { RationalMatrix l=show("lattice-twisted-index ["+L+",1]",get(DAOModuleFlow.latticeTwistedIndex67(M,q(i(L),i(1)))));
            row(l,0,L,1,2*L*L,pn[L/2-2][0],pn[L/2-2][1],-1,null,1); row(l,1,-2,-1,1,1); assertTrue(d(l.get(0,6))>0.5); }
        rejects(()->get(DAOModuleFlow.latticeTwistedIndex67(M,q(i(2),i(1)))));
    }

    /** T2411-T2440: native {Lambda, B} class AdS-only, two-term criterion, exact window r < w_n with Minkowski at 1/4, S^2 flux window 1/3, Casimir dS witness. */
    @Test public void t2411Radion(){
        for(int n=1;n<=8;n++) { RationalMatrix a=get(DAOModuleFlow.radionClassify67(M,q(i(n),i(-1),i(2),i(0),i(0),i(0)))); row(a,0,n,1,1,0,0,1,0,0); row(a,1,2,1,1,1,1,-n,-n-2,1);
            RationalMatrix b=get(DAOModuleFlow.radionClassify67(M,q(i(n),i(1),i(-1),i(0),i(0),i(0)))); row(b,0,n,1,0,1,0,0,0,0); row(b,1,2,1,1,0,1); }
        RationalMatrix ds=show("radion [2,1,-1,3/10,0,0]",get(DAOModuleFlow.radionClassify67(M,q(i(2),i(1),i(-1),r(3,10),i(0),i(0))))); row(ds,0,2,2,1,1,0,0,0,1); row(ds,2,r(3,10),r(1,3),1,2,2,1,1,2); assertEquals(1,ds.get(3,4).signum());
        RationalMatrix mk=get(DAOModuleFlow.radionClassify67(M,q(i(2),i(1),i(-1),r(1,4),i(0),i(0)))); row(mk,0,2,2,1,1,0,0,1,0); row(mk,2,r(1,4),r(1,3),1,1,1,1,1,2); row(mk,3,2,null,0,4,1);
        RationalMatrix no=get(DAOModuleFlow.radionClassify67(M,q(i(2),i(1),i(-1),r(1,2),i(0),i(0)))); row(no,0,2,0,0,0,0,0,0,0); row(no,2,r(1,2),r(1,3),1,3,3,1);
        RationalMatrix ads=get(DAOModuleFlow.radionClassify67(M,q(i(6),i(1),i(-1),r(1,8),i(0),i(0)))); row(ads,2,r(1,8),r(4,15),1,0,0,1,1,12);
        RationalMatrix cas=show("radion [2,3,-3,0,1,4]",get(DAOModuleFlow.radionClassify67(M,q(i(2),i(3),i(-3),i(0),i(1),i(4))))); row(cas,0,2,2,1,1,0,0,0,1); row(cas,1,3,0);
        rejects(()->get(DAOModuleFlow.radionClassify67(M,q(i(2),i(1),i(-1),i(0),i(1),i(2))))); rejects(()->get(DAOModuleFlow.radionClassify67(M,q(i(0),i(1),i(-1),i(0),i(0),i(0)))));
    }

    /** T2481-T2500: relation matrix (20 independent, 2 implied, 33 unknown), witnesses verified, largest proved clique {X2, X4, X7b, X8}, Level-A union X5..X8, native relations. */
    @Test public void t2481ExtensionIndependence(){
        RationalMatrix a=show("extension-independence [0]",get(DAOModuleFlow.extensionIndependence67(M,q(i(0)))));
        row(a,0,9,3,1,0,1,0,0,0,0,0,0); row(a,4,1,1,1,1,9,1,1,1,1,1,1); row(a,7,0,0,1,0,1,0,0,9,3,0,0); row(a,9,0,0,1,0,1,0,0,0,1,9,1);
        for(int x=0;x<11;x++) for(int y=0;y<11;y++) { int u=a.get(x,y).numerator().intValue(), v=a.get(y,x).numerator().intValue(); assertEquals(u==2?3:(u==3?2:u),v); }
        RationalMatrix b=show("extension-independence [1]",get(DAOModuleFlow.extensionIndependence67(M,q(i(1))))); assertEquals(22,b.rows()); for(int k=0;k<22;k++) assertEquals(Rational.ONE,b.get(k,4));
        RationalMatrix c=show("extension-independence [2]",get(DAOModuleFlow.extensionIndependence67(M,q(i(2))))); row(c,0,20,2,0,33,4,788,992,0);
        RationalMatrix e=show("extension-independence [3]",get(DAOModuleFlow.extensionIndependence67(M,q(i(3))))); row(e,0,1,1,null,1); near(e.get(0,2),1.05935,1e-4);
        rejects(()->get(DAOModuleFlow.extensionIndependence67(M,q(i(4)))));
    }

    // ============================================================================================ Session 67 Part 3
    /** T2441-T2460: product one-form identity, Y = 4 complex weak doublets (End_g(Y) = M_4(C)), B-L trivial, bounded-below potential with degenerate minima, Hessian (8, 0, 8),
     *  invariant ring 16 / 136, universal native Yukawa, Level-B trace ratio 1/32. Writes the Higgs module matrices for the independent verifier. */
    @Test public void t2441HiggsYukawa() throws Exception {
        RationalMatrix a=show("higgs-product [5,3/4]",get(DAOModuleFlow.higgsProduct67(M,q(i(5),r(3,4)))));
        row(a,0,16,1,1,0,0,1,32,2); row(a,1,2,-25,1,-25,1,16,0,4); row(a,2,1,-12,1,1,-12,r(4,3),9,6); row(a,3,1,32,32,r(1,32),1,8,3,1);
        row(a,4,16,136,1,135,15,1,0,0); row(a,5,16,0,32,4,1,1,0,0); row(a,6,r(1,32),r(1,32),r(1,32),1,13,3,1,0); row(a,7,8,0,8,1,5,1,1,1);
        rejects(()->get(DAOModuleFlow.higgsProduct67(M,q(i(5)))));
        Session57P1Derivation.Data d=Session60P1Derivation.data(i(5),r(3,4));
        List<RationalMatrix> Y=Session58P1Integration.operatorSpace(d,Session60P1Derivation.L(d.col,d.J),java.util.Collections.singletonList(d.G),true,null);
        List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0);
        StringBuilder js=new StringBuilder("{\n \"source\": \"Session57P1Derivation.data(face=5, alpha=3/4): Higgs module Y, gauge generators (colour 8, weak 3, T3R, B-L), D0, h; written by Session67CriticalDerivationTest (Part 3)\",\n");
        js.append(" \"D0\": ").append(json(d.D)).append(",\n \"h\": ").append(json(d.h)).append(",\n \"ncol\": ").append(d.col.size()).append(",\n \"nweak\": ").append(d.W.size()).append(",\n \"Y\": [");
        for(int k=0;k<Y.size();k++) js.append(k>0?",":"").append(json(Y.get(k))); js.append("],\n \"g\": ["); for(int k=0;k<g.size();k++) js.append(k>0?",":"").append(json(g.get(k))); js.append("]\n}\n");
        write("part3_higgs_module.json",js.toString());
    }

    /** T2461-T2480: Kuhn T^3 FEM (exact symbols at L = 3, 4, 6; order 2; Richardson), heat-kernel window diagnostics, equilateral stacked S^3 (boundary of the 4-simplex exact values). */
    @Test public void t2461FemRefinement(){
        RationalMatrix a4=show("fem-refinement [0,4]",get(DAOModuleFlow.femRefinement67(M,q(i(0),i(4))))); row(a4,0,4,64,1,48,32); row(a4,1,null,null,null,null,null,null,1,1);
        RationalMatrix a3=get(DAOModuleFlow.femRefinement67(M,q(i(0),i(3)))); row(a3,0,3,27,1,54,27); RationalMatrix a6=get(DAOModuleFlow.femRefinement67(M,q(i(0),i(6)))); row(a6,0,6,216,1,r(216,5),36);
        RationalMatrix a=show("fem-refinement [0,32]",get(DAOModuleFlow.femRefinement67(M,q(i(0),i(32))))); row(a,0,32,32768,0); near(a.get(0,3),39.6054,1e-3); near(a.get(0,5),39.4784176,1e-6);
        row(a,1,null,null,null,null,null,null,1,1); near(a.get(1,3),2.0,0.01); near(a.get(1,4),39.4784176,1e-4); near(a.get(1,5),2.56e-7,1e-8); near(a.get(2,1),0.91,0.01); near(a.get(2,3),2.92,0.02); near(a.get(2,4),0.95,0.01); row(a,2,null,null,null,null,null,null,null,0);
        RationalMatrix s0=show("fem-refinement [1,0]",get(DAOModuleFlow.femRefinement67(M,q(i(1),i(0))))); row(s0,0,0,5,5); near(s0.get(0,3),30,1e-9); near(s0.get(0,4),7.5,1e-9); near(s0.get(0,5),5,1e-9); row(s0,1,5,null,null,1);
        near(s0.get(0,7),21.91161636,1e-6);
        RationalMatrix s30=show("fem-refinement [1,30]",get(DAOModuleFlow.femRefinement67(M,q(i(1),i(30))))); row(s30,0,30,35,95); near(s30.get(0,6),7.29295,1e-4);
        rejects(()->get(DAOModuleFlow.femRefinement67(M,q(i(2),i(4))))); rejects(()->get(DAOModuleFlow.femRefinement67(M,q(i(0),i(1)))));
    }

    /** T2501-T2520: BD sample (2D, 4D; N = 1600) with bulk/boundary split and the T2146 protocol, order dimensions, exact symmetry/spectral data, exact measure comparison n <= 5. */
    @Test public void t2501CstOrder(){
        RationalMatrix a=show("cst-order [0,1600,2,200]",get(DAOModuleFlow.cstOrder67(M,q(i(0),i(1600),i(2),i(200))))); near(a.get(1,0),2.0,0.02); near(a.get(1,4),0.5,0.005); row(a,2,null,1);
        RationalMatrix b=show("cst-order [0,1600,4,200]",get(DAOModuleFlow.cstOrder67(M,q(i(0),i(1600),i(4),i(200))))); near(b.get(1,0),4.0,0.05); near(b.get(1,4),0.1,0.003); row(b,2,null,1);
        RationalMatrix c=show("cst-order [1,12,2,3]",get(DAOModuleFlow.cstOrder67(M,q(i(1),i(12),i(2),i(3))))); row(c,0,12,2,0,1,10,8,4,1); row(c,1,1,1,29);
        RationalMatrix p3=get(DAOModuleFlow.cstOrder67(M,q(i(2),i(3),i(2),i(0)))); row(p3,0,3,19,r(12,19),r(78,127),r(21,19),r(-51,127),1);
        RationalMatrix p4=get(DAOModuleFlow.cstOrder67(M,q(i(2),i(4),i(2),i(0)))); row(p4,0,4,219,r(44,73),r(4219,5581),r(100,73),r(-27752,5581),1);
        RationalMatrix p5=show("cst-order [2,5,2,0]",get(DAOModuleFlow.cstOrder67(M,q(i(2),i(5),i(2),i(0))))); row(p5,0,5,4231,r(2448,4231),r(477383532,633153743),r(6435,4231),r(-6292587645L,633153743),1);
        rejects(()->get(DAOModuleFlow.cstOrder67(M,q(i(0),i(100),i(3),i(4))))); rejects(()->get(DAOModuleFlow.cstOrder67(M,q(i(1),i(20),i(2),i(1)))));
    }

    /** T2521-T2545: spin-dimension-2 bound attained iff N <= 6, witnesses N = 7..9, exact isoclinic certificate, octonionic fibre (commutant R, definite form), P6 fold counts 512 / 128. */
    @Test public void t2521CfsSpin2(){
        Rational[] lb={i(8),i(6),r(16,3),i(5),r(24,5),r(14,3),r(32,7),r(9,2)}; Rational[] wit={null,null,null,null,null,r(176,35),i(5),r(400,81)};
        for(int N=2;N<=9;N++) { RationalMatrix a=get(DAOModuleFlow.cfsSpin267(M,q(i(0),i(N)))); boolean re=N<=6; row(a,0,N,lb[N-2],N-1,re?1:0,re?lb[N-2]:Rational.ZERO,re?1:0,r(N-2,2L*(N-1)),re?lb[N-2]:wit[N-2]);
            if(N==6) { show("cfs-spin2 [0,6]",a); row(a,1,3,3,r(9,25),r(3,4),r(67,100),1,1,0); } }
        RationalMatrix o=show("cfs-spin2 [1,0]",get(DAOModuleFlow.cfsSpin267(M,q(i(1),i(0))))); row(o,0,1,0,1,0,1,8,-1,2);
        RationalMatrix f=show("cfs-spin2 [2,0]",get(DAOModuleFlow.cfsSpin267(M,q(i(2),i(0))))); row(f,0,64,64,16,512,8,8,128,1);
        rejects(()->get(DAOModuleFlow.cfsSpin267(M,q(i(0),i(1))))); rejects(()->get(DAOModuleFlow.cfsSpin267(M,q(i(3),i(2)))));
    }

    /** T2546-T2575: O as alternative bimodule (168 non-zero associators, identities hold), commuting right action C (x) H only, vector-like colour halves, Z2 automorphism, P5 diamonds. */
    @Test public void t2546TwoTierModule(){
        int[][] dia={{1,4,9,5},{2,9,36,27},{3,16,100,84}};
        for(int r=1;r<=3;r++) { RationalMatrix a=show("two-tier-module ["+r+"]",get(DAOModuleFlow.twoTierModule67(M,q(i(r)))));
            row(a,0,168,0,0,1,42,1,8,1); row(a,1,14,8,1,32,32,8,8,1); row(a,2,16,2,16,1,1,1,1,0); row(a,3,8,1,1,0,32,32,0,0); row(a,4,dia[r-1][0],dia[r-1][1],dia[r-1][2],dia[r-1][3],2,2,1,1); }
        rejects(()->get(DAOModuleFlow.twoTierModule67(M,q(i(4)))));
    }

    static String json(RationalMatrix m){ StringBuilder b=new StringBuilder("["); for(int x=0;x<m.rows();x++) { b.append(x>0?",":"").append('['); for(int y=0;y<m.columns();y++) b.append(y>0?",":"").append('"').append(m.get(x,y)).append('"'); b.append(']'); } return b.append(']').toString(); }
    static void write(String name,String content) throws Exception { Path dir=Paths.get("..","docs","audit","evidence","session67"); Files.createDirectories(dir); Files.write(dir.resolve(name),content.getBytes(StandardCharsets.UTF_8)); }
}
