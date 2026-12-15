package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.AfterClass;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.TreeMap;

import static org.junit.Assert.*;

/**
 * Session 68 (T2621-T2790): the single focused test of the session. Every Session-68 operation is called through its registered typed flow in {@link DAOModuleFlow}
 * (Algebra -&gt; CCDRFinitePath.*-68 -&gt; DAOModuleFlow). Exact expectations are theorems stated in the operation code comments or values recomputed independently by
 * tools/session68/verify_session68.py; NUMERICAL entries (rounded doubles) are only range-checked. Every output matrix is written to
 * docs/audit/evidence/session68/session68_runs.json.
 */
public class Session68CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Map<String,String> RUNS=new TreeMap<>();
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { if(v[j]==null) continue; Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }
    static synchronized RationalMatrix show(String name,RationalMatrix a){ StringBuilder b=new StringBuilder("["); for(int k=0;k<a.rows();k++) { b.append(k==0?"[":",["); for(int j=0;j<a.columns();j++) b.append(j==0?"":",").append('"').append(a.get(k,j)).append('"'); b.append(']'); } b.append(']'); RUNS.put(name,b.toString()); return a; }
    static double d(Rational x){ return x.numerator().doubleValue()/x.denominator().doubleValue(); }
    static void near(Rational x,double v,double tol){ assertEquals(v,d(x),tol); }
    static final Rational A=r(3,4), F=i(5);

    /** T2631-T2635: single-simplex Whitney mass matrices (PD for every k at alpha = 3/4), X3 boundary det G32 = 0 at 7/12, Euclidean rejection at alpha <= 7/12. */
    @Test public void t2631WhitneyLocal(){
        RationalMatrix a=show("whitney-forms-68 [0,3/4,0]",get(DAOModuleFlow.whitneyForms68(M,q(i(0),A,i(0)))));
        row(a,0,A,0,r(-9,16),-1,0,0,0); row(a,1,5,9,4,1,0,0,41); row(a,4,5,9,7,2,0,0,32); row(a,3,r(1,15),r(1,30));
        rejects(()->get(DAOModuleFlow.whitneyForms68(M,q(i(0),r(1,2),i(1)))));
        rejects(()->get(DAOModuleFlow.whitneyForms68(M,q(i(0),r(7,12),i(1)))));
        RationalMatrix b=show("whitney-forms-68 [1,7/12]",get(DAOModuleFlow.whitneyForms68(M,q(i(1),r(7,12))))); row(b,0,r(7,12),r(5,48),0,4,3,3,0,1); row(b,1,4,0,0,0,1);
    }
    /** T2636-T2640: Kuhn T^4 complex (f-vector 81 (1,15,50,60,24), d d = 0, Betti (1,4,6,4,1)), exact P1 lambda_1 symbols and second-order convergence to 4 pi^2. */
    @Test public void t2636KuhnTorus(){
        RationalMatrix a=show("whitney-forms-68 [2,3]",get(DAOModuleFlow.whitneyForms68(M,q(i(2),i(3))))); row(a,0,3,81,1215,4050,4860,1944,1,0); row(a,1,1,4,6,4,1,1);
        RationalMatrix b=show("whitney-forms-68 [3]",get(DAOModuleFlow.whitneyForms68(M,q(i(3)))));
        row(b,0,3,54,8,27,8); row(b,1,4,48,8,32,8); row(b,2,6,r(216,5),8,36,8); near(b.get(3,4),2.0,0.05); near(b.get(3,5),4*Math.PI*Math.PI,1e-3); near(b.get(4,4),2.0,0.05);
        RationalMatrix c=show("whitney-forms-68 [4,6]",get(DAOModuleFlow.whitneyForms68(M,q(i(4),i(6))))); row(c,0,6,4,null,8); assertTrue(d(c.get(0,4))>0.9&&d(c.get(0,4))<1.0);
        RationalMatrix k=show("whitney-forms-68 [6,4]",get(DAOModuleFlow.whitneyForms68(M,q(i(6),i(4))))); row(k,0,4,16,null,48,null,null,16);
        rejects(()->get(DAOModuleFlow.whitneyForms68(M,q(i(2),i(2)))));
    }
    /** T2656: Whitney data on CDT configurations (S^1 x S^3 Betti (1,1,0,1,1), exact PD certificates det G41 = 3/16, det G32 = 1/8, one harmonic 1-form). */
    @Test public void t2656CdtWhitney(){
        for(int T=3;T<=4;T++) { RationalMatrix a=show("whitney-forms-68 [5,"+T+",0,3/4]",get(DAOModuleFlow.whitneyForms68(M,q(i(5),i(T),i(0),A))));
            row(a,0,T,0,5*T,25*T,50*T,50*T,20*T,1); row(a,1,1,1,0,1,1,10*T,10*T,A); row(a,2,1,1,1,r(3,16),r(1,8)); row(a,3,null,null,null,1); assertTrue(a.get(3,0).signum()>0); }
        rejects(()->get(DAOModuleFlow.whitneyForms68(M,q(i(5),i(3),i(0),r(1,2)))));
    }
    /** T2641-T2645: Bey refinement of the boundary of the 4-simplex (sphere-projected lambda_1 V^(2/3) -&gt; 3 (2 pi^2)^(2/3)); Freudenthal refinement of CDT simplices leaves the equilateral class. */
    @Test public void t2641Refinement(){
        RationalMatrix a=show("refinement-68 [0,3]",get(DAOModuleFlow.refinement68(M,q(i(0),i(3))))); row(a,3,0,3,2560,460); row(a,8,1,3,2560,460); near(a.get(9,4),21.9116,1e-3);
        for(int lev=1;lev<=3;lev++) { RationalMatrix b=show("refinement-68 [1,3/4,"+lev+"]",get(DAOModuleFlow.refinement68(M,q(i(1),A,i(lev))))); long ch=1; for(int t=0;t<lev;t++) ch*=16;
            row(b,0,41,lev,ch,8,1,0,null,4); row(b,1,32,lev,ch,8,1,0,null,4); }
        rejects(()->get(DAOModuleFlow.refinement68(M,q(i(1),r(1,2),i(1)))));
    }
    /** T2646-T2655: stacked-sphere counts per n0 (1,1,1,3,7,30,131,795), slot-tree bound, certified Z sandwich, link-RP brackets. */
    @Test public void t2646Trajectory(){
        RationalMatrix a=show("trajectory-68 [0,7]",get(DAOModuleFlow.trajectory68(M,q(i(0),i(7))))); int[] cnt={1,1,1,3,7,30,131,795}; int[] tr5={1,1,1,2,3,6,10,21};
        for(int k=0;k<8;k++) { row(a,k,5+k,cnt[k],null,1,tr5[k],1); } row(a,8,7,969); near(a.get(8,4),256.0/27,1e-6);
        RationalMatrix b=show("trajectory-68 [1,2,2,1/2,3]",get(DAOModuleFlow.trajectory68(M,q(i(1),i(2),i(2),r(1,2),i(3))))); row(b,0,2,2,r(1,2),3,null,1,null,1);
        RationalMatrix c=show("trajectory-68 [2,5]",get(DAOModuleFlow.trajectory68(M,q(i(2),i(5))))); row(c,0,5,r(1626001,1000000),null,1,1,1,43);
        RationalMatrix e=show("trajectory-68 [3,6,2,1/2]",get(DAOModuleFlow.trajectory68(M,q(i(3),i(6),i(2),r(1,2))))); row(e,0,6,2,r(1,2));
        rejects(()->get(DAOModuleFlow.trajectory68(M,q(i(0),i(8)))));
    }
    /** T2626-T2627: scenario matrix (M0 at m = 1, T = 4: Z = 16, N0 = 22 as in Session 67) and exact responses at m &gt;= 2. */
    @Test public void t2626ScenarioMatrix(){
        RationalMatrix a=show("scenario-matrix-68 [1,4,0,0]",get(DAOModuleFlow.scenarioMatrix68(M,q(i(1),i(4),i(0),i(0))))); row(a,0,1,4,0,0,16,22,52,46); row(a,1,26,0,0,0,0,1);
        RationalMatrix b=show("scenario-matrix-68 [1,4,1,0]",get(DAOModuleFlow.scenarioMatrix68(M,q(i(1),i(4),i(1),i(0))))); row(b,0,1,4,1,0,r(335233,165888),22,52);
        show("scenario-matrix-68 [1,4,2,0]",get(DAOModuleFlow.scenarioMatrix68(M,q(i(1),i(4),i(2),i(0)))));
        RationalMatrix c=show("scenario-matrix-68 [2,3,1,1]",get(DAOModuleFlow.scenarioMatrix68(M,q(i(2),i(3),i(1),i(1))))); row(c,0,2,3,1,1,r(305,96)); assertTrue(c.get(1,1).signum()<0);
        show("scenario-matrix-68 [3,4,1,2]",get(DAOModuleFlow.scenarioMatrix68(M,q(i(3),i(4),i(1),i(2)))));
        rejects(()->get(DAOModuleFlow.scenarioMatrix68(M,q(i(4),i(4),i(1),i(0)))));
    }
    /** T2661-T2690: Higgs selection. Y = 16 (four doublets), one-doublet subspace 4 ad-invariant, order-zero failures 96/576, minimum-set orbit dimension 8 = tangent 8, witness non-uniqueness. */
    @Test public void t2661HiggsSelection(){
        RationalMatrix a=show("higgs-selection-68 [5,3/4,0]",get(DAOModuleFlow.higgsSelection68(M,q(F,A,i(0)))));
        row(a,0,24,32,16,1,6,8,4,1); row(a,1,1,12,8,1,1,96,576,1); row(a,2,0,0,-384,0,1,8,24); row(a,3,4,4,4,4,16,1);
        RationalMatrix b=show("higgs-selection-68 [5,3/4,1]",get(DAOModuleFlow.higgsSelection68(M,q(F,A,i(1)))));
        row(b,0,16,1,8,8,3,6,1,6); row(b,1,1,1,1,0,0,216,0,104); row(b,2,1,576,1,1,136,135,32,16);
        rejects(()->get(DAOModuleFlow.higgsSelection68(M,q(F,A,i(2)))));
    }
    /** T2691-T2720: family commutant (12 / 6 skew / 2 D0-compatible), anomalies of F (SU(2)^2 F = 4, Y^2 F = -8), T^2/Z2 counts. */
    @Test public void t2691FamilyCommutant(){
        RationalMatrix a=show("family-commutant-68 [5,3/4,0]",get(DAOModuleFlow.familyCommutant68(M,q(F,A,i(0))))); row(a,0,12,1,6,2,1,1,1,1);
        int[] dims={6,2,3,3,1,1}; for(int k=0;k<6;k++) row(a,1+k,k,dims[k]);
        RationalMatrix b=show("family-commutant-68 [5,3/4,1,1,-1,1,1,-1,-1]",get(DAOModuleFlow.familyCommutant68(M,q(F,A,i(1),i(1),i(-1),i(1),i(1),i(-1),i(-1)))));
        row(b,0,64,4,2,2,-384); row(b,1,0,0,4,0,-8,0,0,1); row(b,2,0,0,2,0,-4,0,0,1); row(b,3,0,0,2,0,-4,0,0,1);
        RationalMatrix c=show("family-commutant-68 [5,3/4,2,3,1]",get(DAOModuleFlow.familyCommutant68(M,q(F,A,i(2),i(3),i(1))))); for(int k=0;k<6;k++) row(c,k,k,3,3,null,1,3,1);
        RationalMatrix e=show("family-commutant-68 [5,3/4,3,6]",get(DAOModuleFlow.familyCommutant68(M,q(F,A,i(3),i(6))))); row(e,0,6,2,4,2,1);
        rejects(()->get(DAOModuleFlow.familyCommutant68(M,q(F,A,i(4)))));
    }
    /** T2721-T2740: B3 base-independence of native product fluctuations, Leibniz defects, exact covariant link coboundary. */
    @Test public void t2721LocalGauge(){
        RationalMatrix a=show("local-gauge-68 [0,5,3/4]",get(DAOModuleFlow.localGauge68(M,q(i(0),F,A)))); row(a,0,1,1,36,24,160);
        RationalMatrix b=show("local-gauge-68 [1,4]",get(DAOModuleFlow.localGauge68(M,q(i(1),i(4))))); row(b,0,4,r(1,4),null,null,null,null,38400,138240); assertTrue(b.get(0,2).signum()>0);
        for(int Lt:new int[]{3,5,6}) { RationalMatrix x=show("local-gauge-68 [1,"+Lt+"]",get(DAOModuleFlow.localGauge68(M,q(i(1),i(Lt))))); row(x,0,Lt); near(x.get(0,1),1.0/Lt,1e-9); assertTrue(x.get(0,2).signum()>0); }
        RationalMatrix c=show("local-gauge-68 [2,4]",get(DAOModuleFlow.localGauge68(M,q(i(2),i(4))))); row(c,0,4,256,3840,1,1,3840,1,0);
        rejects(()->get(DAOModuleFlow.localGauge68(M,q(i(2),i(5)))));
    }
    /** T2741-T2760: vacuum underdetermination (bump moments, sigma threshold, S^1 Casimir coefficients for nB = 16, nF = 32). */
    @Test public void t2741Vacuum(){
        show("vacuum-68 [0,3,0]",get(DAOModuleFlow.vacuum68(M,q(i(0),i(3),i(0)))));
        RationalMatrix b=show("vacuum-68 [1,4,1]",get(DAOModuleFlow.vacuum68(M,q(i(1),i(4),i(1))))); row(b,0,4,1);
        RationalMatrix c=show("vacuum-68 [2,5,16,32]",get(DAOModuleFlow.vacuum68(M,q(i(2),i(5),i(16),i(32))))); row(c,0,5,16,32,16,-46,1);
        rejects(()->get(DAOModuleFlow.vacuum68(M,q(i(2),i(2),i(16),i(32)))));
    }
    /** T2761-T2780: Z2 structural theorems (Two-Tier trace differences vanish, P3 exists iff 8 | n, P6 Hom 512/128/none/32, diamond eigenspaces 21/15). */
    @Test public void t2761Z2Structural(){
        RationalMatrix a=show("z2-structural-68 [0]",get(DAOModuleFlow.z2Structural68(M,q(i(0))))); row(a,0,1,1); for(int k=1;k<=4;k++) for(int j=0;j<8;j++) assertEquals(i(0),a.get(k,j));
        RationalMatrix b=show("z2-structural-68 [1]",get(DAOModuleFlow.z2Structural68(M,q(i(1))))); row(b,0,1,1,1); for(int n=1;n<=16;n++) row(b,n,n,4*n,null,null,null,null,null,n%8==0?1:0); row(b,17,8,1,16,16,1);
        RationalMatrix c=show("z2-structural-68 [2]",get(DAOModuleFlow.z2Structural68(M,q(i(2))))); row(c,0,1,4,1,512); row(c,1,2,8,1,128); row(c,2,3,12,0,-1); row(c,3,4,16,1,32);
        RationalMatrix e=show("z2-structural-68 [3,2]",get(DAOModuleFlow.z2Structural68(M,q(i(3),i(2))))); row(e,0,2,9,36,6,21,15,1);
    }
    /** T2621-T2630: adoption-aware typed graph (203 nodes, author state vs all-extension counterfactual), monotonicity over 2^14 masks, single-extension deltas, register. */
    @Test public void t2626TypedGraph(){
        RationalMatrix a=show("typed-graph-68 [0,0]",get(DAOModuleFlow.typedGraph68(M,q(i(0),i(0))))); row(a,0,203,259,14,0,1,36,1,2); row(a,1,37,6,6,0,22,7,75,50); row(a,2,0,0,36,0,0,3);
        RationalMatrix b=show("typed-graph-68 [0,1]",get(DAOModuleFlow.typedGraph68(M,q(i(0),i(1))))); row(b,1,37,51,6,0,22,7,41,39); row(b,2,0,9,27,0,1,14);
        RationalMatrix c=show("typed-graph-68 [0,2]",get(DAOModuleFlow.typedGraph68(M,q(i(0),i(2))))); row(c,1,37,0,6,0,22,7,78,53);
        RationalMatrix g=show("typed-graph-68 [2,1]",get(DAOModuleFlow.typedGraph68(M,q(i(2),i(1))))); row(g,0,1,1,1,1,6,1,6,6); for(int p=1;p<6;p++) row(g,p,p+1,6,1,6,6,6,6,6);
        show("typed-graph-68 [2,0]",get(DAOModuleFlow.typedGraph68(M,q(i(2),i(0))))); show("typed-graph-68 [1,0]",get(DAOModuleFlow.typedGraph68(M,q(i(1),i(0))))); show("typed-graph-68 [1,1]",get(DAOModuleFlow.typedGraph68(M,q(i(1),i(1)))));
        RationalMatrix m=show("typed-graph-68 [3,0]",get(DAOModuleFlow.typedGraph68(M,q(i(3),i(0))))); row(m,0,16384,114688,0,0,1,14);
        RationalMatrix s=show("typed-graph-68 [4,0]",get(DAOModuleFlow.typedGraph68(M,q(i(4),i(0))))); row(s,0,0,0,4,2,1,1,2,1); row(s,1,0,1,1,1,1,1); row(s,2,2,91,14,25);
        RationalMatrix e=show("extension-register-68 [0]",get(DAOModuleFlow.extensionRegister68(M,q(i(0))))); for(int k=0;k<14;k++) { row(e,k,k,null,null,null,null,1,1); }
        row(e,0,0,2,1,null,1); row(e,3,3,2,1,null,1); row(e,4,4,3,1,null,1); row(e,1,1,1,0,null,7);
        RationalMatrix f=show("extension-register-68 [1]",get(DAOModuleFlow.extensionRegister68(M,q(i(1))))); row(f,0,14,1,2,11,1,25);
        rejects(()->get(DAOModuleFlow.typedGraph68(M,q(i(5),i(0)))));
    }

    @AfterClass public static void writeEvidence() throws Exception { StringBuilder b=new StringBuilder("{\n  \"session\": 68,\n  \"generator\": \"Session68CriticalDerivationTest\",\n  \"runs\": {\n"); int k=0;
        for(Map.Entry<String,String> e:RUNS.entrySet()) b.append(k++==0?"":",\n").append("    \"").append(e.getKey()).append("\": ").append(e.getValue()); b.append("\n  }\n}\n");
        Path dir=Paths.get("..","docs","audit","evidence","session68"); Files.createDirectories(dir); Files.write(dir.resolve("session68_runs.json"),b.toString().getBytes(StandardCharsets.UTF_8)); }
}
