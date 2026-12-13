package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/** Session 48 (T1091-T1120): CDT vacuum structure (covariance rank, vacuum charges, Majorana naturality, Higgs potential, Yukawa moduli,
 * matter integration, native bimodules), CDT refinement dynamics (curvature fold selector, alpha dynamics, local face classification),
 * continuum obstructions (uniform Dirac bound, index obstruction, generation multiplicity), gauge cohomology and spectral coefficients, the
 * Two-Tier representation package, causal-set asymptotics, the CFS carrier sequence and the spatial-slice point groups. All through the
 * registered typed flows. SM data appear only as comparison controls after the derivation; nothing here is a physical identification. */
public class Task1091PlusSession48Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalVector q(List<Rational> a){return new RationalVector(a.toArray(new Rational[0]));}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational p(String s){ String[] t=s.split("/"); return t.length==1?new Rational(new java.math.BigInteger(t[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(t[0]),new java.math.BigInteger(t[1])); }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(p(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int a=0;a<c.rows();a++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(a,j)).append(' ');} return b.toString();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4), F5=i(5);

    @Test public void t1091CovarianceRankAndChargePlane(){
        for(Rational a:new Rational[]{A34,r(83,4)}) {
            RationalMatrix c=get(DAOModuleFlow.cdtCovarianceRankCertificate(M,q(F5,a)));
            rowS(c,0,"8","320","14","11","3","3","2","1");
            rowS(c,4,"1","-3","0","2","-4","-2","0","0");
            rowS(c,5,"0","0","1","-1","1","-1","2","0");
            rowS(c,6,"12","4","6","6","2","2","1","1");
            rowS(c,7,"1","0","-1/2","-1/2","0","0","3","2");
        }
        rejects(() -> get(DAOModuleFlow.cdtCovarianceRankCertificate(M,q(F5))));
    }
    @Test public void t1092t1093VacuumChargesAndMajoranaNaturality(){
        RationalMatrix v=get(DAOModuleFlow.cdtVacuumChargeSelection(M,q(F5,A34)));
        rowS(v,0,"2","1","1","1","3","2","3","1");
        rowS(v,1,"1","-3","4","-2","0","-6","1/3","1");
        rowS(v,2,"1","-3","-2","4","-6","0","-1/3","1");
        rowS(v,3,"0","0","1","-1","1","-1","1","2");     // T3R line is vacuum compatible (S47 exclusion was a normalisation artefact)
        rowS(v,4,"1","0","1","1","1","1","1","1");
        RationalMatrix k=get(DAOModuleFlow.cdtMajoranaNaturality(M,q(F5,A34)));
        rowS(k,0,"1","16","0","0","16","64","1","20");
        rowS(k,5,"3","0","0","0","0","0","0","0");
        rowS(k,6,"3","1","1","1","1","0","0","0");
        rejects(() -> get(DAOModuleFlow.cdtVacuumChargeSelection(M,q(F5,A34,i(0)))));
    }
    @Test public void t1094t1096CurvatureSelectorAlphaAndLocalFaces(){
        RationalMatrix c=get(DAOModuleFlow.cdtCurvatureFoldSelector(M,q(i(0),A34)));
        rowS(c,0,"0","20","150","20","20","0","0","0");
        rowS(c,1,"1","1","45","0","1","1","2","1");
        RationalMatrix c3=get(DAOModuleFlow.cdtCurvatureFoldSelector(M,q(i(3),A34)));
        rowS(c3,1,"1","1","152","8","1","1","2","1");
        RationalMatrix a=get(DAOModuleFlow.cdtAlphaDynamics(M,q(A34)));
        rowS(a,0,"3/4","-3/16","1/2","-7/16","3/4","1","2","0");
        rowS(a,1,"30","30","120","30","48","48","180","48");
        assertEquals(i(-1),a.get(2,2));                 // no stationary alpha of the pure Regge action on the scanned range (NUMERICAL row)
        RationalMatrix l=get(DAOModuleFlow.cdtLocalFaceClassification(M,q(A34)));
        rowS(l,0,"13","13","13","9","1","2","1","0");
        rowS(l,1,"1","36","81","81","81","2","66","1");
        rowS(l,3,"32","72","72","72","2","60","1","1");
        rejects(() -> get(DAOModuleFlow.cdtAlphaDynamics(M,q(r(1,2)))));
        rejects(() -> get(DAOModuleFlow.cdtCurvatureFoldSelector(M,q(i(4),A34))));
    }
    @Test public void t1097t1099ContinuumObstructions(){
        RationalMatrix d=get(DAOModuleFlow.cdtDiracUniformBound(M,q(A34)));
        rowS(d,0,"45","45","9","28","0","1","0","1");
        rowS(d,1,"13","5","700","0","1","1","1","0");
        RationalMatrix x=get(DAOModuleFlow.cdtChiralIndexObstruction(M,q(i(0))));
        rowS(x,0,"15","60","1","1","0","1","1","0");
        rowS(x,1,"0","1","0","0","0","0","1","0");
        rowS(x,2,"5","8","9","-12","-16","-4","1","0");
        RationalMatrix g=get(DAOModuleFlow.cdtGenerationMultiplicity(M,q(F5,A34)));
        rowS(g,0,"20","4","2","1","1","1","4","1");
        rowS(g,1,"5","15","15","15","5","1","0","1");
        rowS(g,4,"8","48","48","48","16","1","3","1");
        rejects(() -> get(DAOModuleFlow.cdtChiralIndexObstruction(M,q(i(3)))));
    }
    @Test public void t1100t1101HiggsPotentialAndYukawaModuli(){
        RationalMatrix h=get(DAOModuleFlow.cdtHiggsPotential(M,q(F5,A34)));
        rowS(h,0,"4","4","1","1","1","3","2","1");
        rowS(h,1,"3","1","1","1","1","32","1","0");
        RationalMatrix y=get(DAOModuleFlow.cdtYukawaModuli(M,q(F5,A34,i(1),i(0),i(2),i(1),i(3),i(0),i(0),i(5))));
        rowS(y,0,"16","8","8","8","1","1","1","8");
        rowS(y,1,"1","16","9","300","4","1","1","0");
        rejects(() -> get(DAOModuleFlow.cdtYukawaModuli(M,q(F5,A34))));
    }
    @Test public void t1102t1103CohomologyAndSpectralCoefficients(){
        RationalMatrix b=get(DAOModuleFlow.cdtBvCohomology(M,q(F5,A34)));
        rowS(b,0,"13","2","11","1","2","1","2","4");
        rowS(b,1,"1","1","2","1","1","2","2","1");
        RationalMatrix s0=get(DAOModuleFlow.cdtSpectralActionCoefficients(M,q(F5,A34,i(0))));
        rowS(s0,0,"-1/3","-1/6","1/2","1/3","-2/3","1","0","1");
        rowS(s0,1,"2","2","10/3","3/8","1","1","1","1/24");
        RationalMatrix s2=get(DAOModuleFlow.cdtSpectralActionCoefficients(M,q(F5,A34,i(2))));
        rowS(s2,0,"1","0","0","1/2","-1/2","1/2","-1/2","1");
        rowS(s2,1,"2","2","2","1/2","1","1","5/3","1/24");
        rejects(() -> get(DAOModuleFlow.cdtSpectralActionCoefficients(M,q(F5,A34,i(3)))));
    }
    @Test public void t1104t1105MatterIntegrationAndNativeBimodules(){
        RationalMatrix m=get(DAOModuleFlow.cdtMatterIntegration(M,q(F5,A34,i(0))));
        rowS(m,0,"6","1","2","1","1","4","-2","1");
        rowS(m,5,"1","0","1","-1","-6","-6","-6","1");
        rowS(m,6,"1","1","6","1","2","4","8","1");
        rowS(m,7,"4","1","6","1","0","0","0","0");
        RationalMatrix m2=get(DAOModuleFlow.cdtMatterIntegration(M,q(F5,A34,i(2))));
        rowS(m2,6,"1","1","1","1","2","4","8","0");
        String[][] exp={{"20","4","1","1","4","20","8","1"},{"12","4","1","1","4","12","12","1"},{"8","4","1","1","4","8","8","1"}};
        String[][] exp1={{"16","4","2","2","1","1","0","4"},{"8","8","4","1","2","2","1","6"},{"4","4","2","1","1","1","0","4"}};
        for(int v=0;v<3;v++) { RationalMatrix n=get(DAOModuleFlow.cdtNativeBimodule(M,q(F5,A34,i(v)))); rowS(n,0,exp[v]); rowS(n,1,exp1[v]); }
        rejects(() -> get(DAOModuleFlow.cdtNativeBimodule(M,q(F5,A34,i(3)))));
    }
    @Test public void t1106t1109TwoTierRepresentationPackage(){
        RationalMatrix c=get(DAOModuleFlow.twoTierOperatorColour(M,q(i(1))));
        rowS(c,0,"8","8","8","1","1","4","1","1");
        rowS(c,1,"96","48","48","240","1","0","0","0");
        RationalMatrix f=get(DAOModuleFlow.twoTierChargeFamily(M,q(i(1),i(2))));
        rowS(f,0,"24","24","16","24","24","16","3","3");
        rowS(f,1,"15","7","1","1","1","2","0","0");
        rowS(f,2,"7","-3","-6","7","-3","-6","0","0");   // vector-like rays exist; no unique chiral hypercharge
        RationalMatrix s=get(DAOModuleFlow.twoTierSplitIdempotent(M,q(i(1))));
        rowS(s,0,"1","1","32","1","1","2","1","1");
        RationalMatrix d=get(DAOModuleFlow.twoTierNoncentralDirac(M,q(i(1))));
        rowS(d,0,"1","1","1","8","1","1","0","1");
        rejects(() -> get(DAOModuleFlow.twoTierChargeFamily(M,q(i(1),i(7)))));
        rejects(() -> get(DAOModuleFlow.twoTierOperatorColour(M,q(i(1),i(1)))));
    }
    @Test public void t1110t1112CausalSetAsymptotics(){
        RationalMatrix b=get(DAOModuleFlow.cstBdAsymptotics(M,q(i(40),i(1),i(1))));
        rowS(b,0,"40","1","1","138347795744993467/408248535423783600","138347795744993467/408248535423783600","1","1/2","-65776471966898333/408248535423783600");
        rowS(b,1,"-55991/152460","-13684885/54318264","-65776471966898333/408248535423783600","1","1","1");
        RationalMatrix z=get(DAOModuleFlow.cstBdAsymptotics(M,q(i(20),i(1),i(0))));
        assertEquals(i(0),z.get(0,3));
        RationalMatrix t=get(DAOModuleFlow.cstBoostConnection(M,q(i(3),i(1),i(1),i(1),i(2),i(0),i(5),i(0),i(3),i(-2))));
        rowS(t,0,"1","-1","-1","1","1","1","1","-1");
        RationalMatrix k=get(DAOModuleFlow.cstIntervalCompression(M,q(i(0),i(1),i(2),i(3),i(4),i(5),i(6),i(7))));
        rowS(k,0,"8","36","8","10","26","1","32","0");
        rowS(k,1,"32","1","2","32","1","1","0","0");
        rejects(() -> get(DAOModuleFlow.cstIntervalCompression(M,q(i(0),i(0)))));
        rejects(() -> get(DAOModuleFlow.cstBdAsymptotics(M,q(i(40),i(4),i(1)))));
    }
    static List<Rational> witness(String res) {
        List<String> rows=new ArrayList<>();
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1091PlusSession48Test.class.getResourceAsStream(res),StandardCharsets.UTF_8))) { String l; while((l=b.readLine())!=null) if(!l.startsWith("#")&&!l.trim().isEmpty()) rows.add(l.trim()); } catch(Exception e) { throw new RuntimeException(e); }
        List<Rational> in=new ArrayList<>(); in.add(i(1)); in.add(r(1,3)); in.add(i(rows.size()));
        for(String l:rows) for(String t:l.split("\\s+")) in.add(p(t));
        return in;
    }
    @Test public void t1113t1117CfsCarrierSequence(){
        List<Rational> w=witness("/mathematics/session48_cfs_upper_witness.txt");
        RationalMatrix u=get(DAOModuleFlow.cfsImprovedUpperWitness(M,q(w)));
        assertEquals(i(60),u.get(0,0));
        Rational S=u.get(0,1);
        assertTrue(S.compareTo(r(129431,125000))<0);    // strictly below the Session 47 upper bound
        assertTrue(S.compareTo(r(10347,10000))<0);
        assertTrue(S.compareTo(r(9607581,10000000))>0); // above the Session 47 lower bound
        assertEquals(r(129431,125000),u.get(0,2));
        assertEquals(i(1),u.get(0,3));
        assertEquals(i(13),u.get(0,6));
        RationalMatrix c=get(DAOModuleFlow.cfsP6MinimiserClassification(M,q(w)));
        assertEquals(S,c.get(0,1));
        assertEquals(i(55),c.get(1,1));
        List<Rational> wk=new ArrayList<>(w); wk.add(i(3));
        RationalMatrix d=get(DAOModuleFlow.cfsDispersionSequence(M,q(wk)));
        rowS(d,1,"1/3","1","1");
        assertEquals(S.divide(i(3)),d.get(0,2));
        List<Rational> w4=new ArrayList<>(w); w4.add(i(4));
        RationalMatrix e=get(DAOModuleFlow.cfsP6Dispersion(M,q(w4)));
        assertEquals(S.multiply(i(2)),e.get(0,1));
        assertEquals(S.multiply(i(2)).divide(i(4)),e.get(0,2));
        assertEquals(r(2048,81),e.get(0,4));
        assertEquals(i(13),e.get(0,5));
        RationalMatrix cov=get(DAOModuleFlow.cfsInstabilityCover(M,q(i(20),i(9),i(12))));
        rowS(cov,0,"3","1","5","3","9/20","20","12","1");
        rowS(cov,1,"-1","-11/20","3");
        rowS(cov,2,"-11/20","1/4","4");
        rowS(cov,3,"1/4","9/20","5");
        for(int a=1;a<=3;a++) assertTrue(cov.get(a,3).signum()<0);
        rejects(() -> get(DAOModuleFlow.cfsInstabilityCover(M,q(i(20),i(25),i(12)))));
        rejects(() -> get(DAOModuleFlow.cfsImprovedUpperWitness(M,q(i(1),r(1,3),i(2),i(0)))));
    }
    @Test public void t1119CrystallographicSliceSymmetry(){
        RationalMatrix s=get(DAOModuleFlow.crystallographicSliceSymmetry(M,q(i(0))));
        rowS(s,0,"0","5","5","120","60","6","1","2");
        rowS(s,1,"0","0","1","1","10","0","0","0");    // S5 irreducible 6, A5: 3 (+) 3'
        RationalMatrix s1=get(DAOModuleFlow.crystallographicSliceSymmetry(M,q(i(1))));
        rowS(s1,0,"1","6","8","48","24","9","3","5");
        rowS(s1,1,"0","0","0","0","14","1","0","0");   // refinement destroys the icosahedral symmetry
        rejects(() -> get(DAOModuleFlow.crystallographicSliceSymmetry(M,q(i(3)))));
    }
}
