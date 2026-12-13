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
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/** Session 47 (T1061-T1090): CDT chiral completion (hypercharge plane, Majorana rays, one generation, real structure, scalar sector,
 * minimality), the CDT transport field (alpha family, refinement, fold patching, Dirac), anomaly descent and spectral couplings, triality versus
 * colour, Two-Tier chiral completion no-gos, curved causal-set ensembles and the CFS global closure (P3/P6). All through the registered typed
 * flows. SM data appear only as comparison controls after the derivation; nothing here is a physical identification. */
public class Task1061PlusSession47Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational p(String s){ String[] t=s.split("/"); return t.length==1?new Rational(new java.math.BigInteger(t[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(t[0]),new java.math.BigInteger(t[1])); }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(p(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int a=0;a<c.rows();a++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(a,j)).append(' ');} return b.toString();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4), F5=i(5);

    @Test public void t1061to1063HyperchargePlaneAndMajoranaRays(){
        RationalMatrix h=get(DAOModuleFlow.cdtHyperchargeSelection(M,q(F5,A34)));
        rowS(h,0,"8","3","3","3","1","2","1","1");
        rowS(h,1,"10","4","0","2","2","2","2","1");
        rowS(h,2,"3","2","-3","4","-2","0","-6","1");     // d1 = 0 ray (1, -3, 4, -2, 0, -6) up to the leading entry
        rowS(h,3,"-3","-2","4","-6","0","1","1","1");     // d2 = 0 ray and the swap S
        rowS(h,4,"1","1","1","1","1","1","1","1");
        rowS(h,5,"1","1","2","12","4","6","6","2");
        rowS(h,6,"2","3","2","4","0","0","0","0");
        rejects(() -> get(DAOModuleFlow.cdtHyperchargeSelection(M,q(F5))));
    }
    @Test public void t1064OneGenerationOnDerivedRays(){
        RationalMatrix g=get(DAOModuleFlow.cdtOneGenerationRepresentation(M,q(F5,A34,i(0))));
        rowS(g,0,"6","1","2","1","1","4","-2","1");
        rowS(g,1,"2","0","2","1","-3","0","-6","1");
        rowS(g,2,"3","1","1","-1","4","4","4","1");
        rowS(g,3,"3","1","1","-1","-2","-2","-2","1");
        rowS(g,4,"1","0","1","-1","0","0","0","1");
        rowS(g,5,"1","0","1","-1","-6","-6","-6","1");
        rowS(g,6,"3","6","1","1","1","1","3","1");        // Higgs Y6 = 3, Z6 kernel, anomaly free, Witten even, SM+nu_R comparison
        RationalMatrix g1=get(DAOModuleFlow.cdtOneGenerationRepresentation(M,q(F5,A34,i(1))));
        rowS(g1,6,"-3","6","1","1","1","1","3","1");
        RationalMatrix g2=get(DAOModuleFlow.cdtOneGenerationRepresentation(M,q(F5,A34,i(2))));
        rowS(g2,6,"1","1","1","1","0","0","0","0");       // T3R ray: anomaly free but not SM content, Higgs not neutral
        rejects(() -> get(DAOModuleFlow.cdtOneGenerationRepresentation(M,q(F5,A34,i(3)))));
    }
    @Test public void t1065RealStructureObstruction(){
        RationalMatrix c=get(DAOModuleFlow.cdtRealStructureObstruction(M,q(F5,A34)));
        rowS(c,0,"8","8","0","64","56","1","32","64");
        rowS(c,1,"1","1","0","0","0","0","0","1");
        rowS(c,2,"-1","1","4","0","0","0","0","1");
        rowS(c,3,"-1","-1","2","10","4","0","4","1");
        rowS(c,4,"1","-1","6","10","6","2","2","1");
    }
    @Test public void t1072ScalarSector(){
        RationalMatrix c=get(DAOModuleFlow.cdtScalarSectorSpectrum(M,q(F5,A34,i(1),i(0),i(0),i(0),i(0),i(0),i(0),i(0))));
        rowS(c,0,"1","1","1","1","0","0","1","8");
        rowS(c,1,"32","-64","32","32","-128","192","-128","32");
        rowS(c,2,"1","1","4","0","-2","0","1","12");
        rejects(() -> get(DAOModuleFlow.cdtScalarSectorSpectrum(M,q(F5,A34))));
    }
    @Test public void t1073t1074SingletMinimality(){
        RationalMatrix c=get(DAOModuleFlow.cdtSingletMinimality(M,q(F5,A34)));
        rowS(c,0,"64","32","3","20","8","1","1","1/3");
        rowS(c,1,"0","0","0","1","0","2","1","12");
    }
    @Test public void t1086AnomalyDescent(){
        RationalMatrix c=get(DAOModuleFlow.cdtAnomalyDescent(M,q(F5,A34)));
        rowS(c,0,"14","8","3","3","17","1","1","12");     // dim Inv_3 = 17, anomaly tensor invariant
        rowS(c,1,"1","1","2","1","1","1","1","2");        // vanishing Abelian family = P (dim 2)
        rowS(c,2,"12","12","1","3","0","1","5","0");
    }
    @Test public void t1089SpectralCouplings(){
        RationalMatrix c=get(DAOModuleFlow.cdtSpectralCoupling(M,q(F5,A34,i(0))));
        rowS(c,0,"4","2","2","10/3","1","1","1","3/8");
        rowS(c,1,"3/5","1","1","16/3","1","0","5","1");
        RationalMatrix t=get(DAOModuleFlow.cdtSpectralCoupling(M,q(F5,A34,i(2))));
        rowS(t,0,"4","2","2","2/9","1","1","1","9/10");
        rowS(t,1,"9","15","0","20/9","0","2","5","1");
    }
    @Test public void t1067AlphaFamily(){
        RationalMatrix a=get(DAOModuleFlow.cdtTransportAlphaFamily(M,q(A34)));
        rowS(a,0,"3/4","1","1","1","1","6","1","1"); rowS(a,1,"29","16","2","1","3","4","1","0");
        RationalMatrix m=get(DAOModuleFlow.cdtTransportAlphaFamily(M,q(i(0),i(-1))));
        rowS(m,0,"479/4","1","1","1","1","6","1","1"); rowS(m,1,"29","16","2","1","31","38","0","0");
        RationalMatrix h=get(DAOModuleFlow.cdtTransportAlphaFamily(M,q(r(1,2))));
        rowS(h,0,"1/2","7","13","0","0","546","1","0"); rowS(h,1,"29","16","4","1","0","0","0","0");
    }
    @Test public void t1068RefinementAndT1066FoldPatching(){
        String[][] ref={{"0","20","45","20","9","16","0","2"},{"1","40","95","40","18","32","5","2"},{"2","32","72","40","12","20","0","2"},{"3","64","152","80","24","40","8","2"}};
        String[][] ref1={{"1","1","29","6","1","40","2","1"},{"1","1","63","6","1","80","2","1"},{"1","1","52","6","1","60","2","1"},{"1","1","112","6","1","120","2","1"}};
        String[][] fold={{"0","40","1","0","40","2","0","9"},{"1","80","1","0","80","4","0","18"},{"2","60","1","0","60","2","4","14"},{"3","120","1","0","120","4","8","28"}};
        String[][] fold1={{"3","6","1","1","2","0","0","0"},{"6","12","1","1","2","0","0","0"},{"2","11","1","1","2","0","0","0"},{"4","22","1","1","2","0","0","0"}};
        for(int k=0;k<4;k++) { RationalMatrix x=get(DAOModuleFlow.cdtTransportRefinement(M,q(i(k),A34))); rowS(x,0,ref[k]); rowS(x,1,ref1[k]);
            RationalMatrix f=get(DAOModuleFlow.cdtFoldPatching(M,q(i(k),A34))); rowS(f,0,fold[k]); rowS(f,1,fold1[k]); }
        rejects(() -> get(DAOModuleFlow.cdtTransportRefinement(M,q(i(4),A34))));
    }
    @Test public void t1069t1070TransportDirac(){
        RationalMatrix d=get(DAOModuleFlow.cdtTransportDirac(M,q(i(0),A34)));
        rowS(d,0,"45","45","9","9","36","1","1","0");
        rowS(d,1,"0","160","0","5","5","0","0","1");       // finite index 0; continuum limit not defined natively
    }
    @Test public void t1071TrialityColour(){
        for(int e:new int[]{1,4,7}) { RationalMatrix t=get(DAOModuleFlow.trialityColourCompatibility(M,q(i(e))));
            rowS(t,0,"28","3","14","8","1","2","1","1"); rowS(t,1,"3","0","1","1","1","1","-1","1"); }
        rejects(() -> get(DAOModuleFlow.trialityColourCompatibility(M,q(i(8)))));
    }
    @Test public void t1075TwoTierColourDerivation(){
        RationalMatrix c=get(DAOModuleFlow.twoTierColourDerivation(M,q(i(4))));
        rowS(c,0,"13","26","1","12","4","3","1","1");
        rowS(c,1,"3","0","1","8","1","1","0","0");
    }
    @Test public void t1076t1078TwoTierChargesBimoduleDirac(){
        RationalMatrix n=get(DAOModuleFlow.twoTierNoncentralCharges(M,q(i(4))));
        rowS(n,0,"24","24","16","24","24","16","240","12"); rowS(n,1,"2","2","4","4","4","8","24","1"); rowS(n,2,"6","12","1","3","21","1","228","0");
        RationalMatrix b=get(DAOModuleFlow.twoTierChiralBimodule(M,q(i(4))));
        rowS(b,0,"16","4","1","1","8","8","2","1"); rowS(b,1,"0","0","1","1","1","1","16","1");
        RationalMatrix d=get(DAOModuleFlow.twoTierDiracNoGo(M,q(i(4))));
        rowS(d,0,"1","1","0","1","0","1","1","0"); rowS(d,1,"0","8","0","64","64","4","0","0");
        rejects(() -> get(DAOModuleFlow.twoTierDiracNoGo(M,q(i(0)))));
    }
    @Test public void t1079t1081CausalSets(){
        RationalMatrix c=get(DAOModuleFlow.cstCurvedBdEnsemble(M,q(i(7),i(1),i(1),i(1),i(1))));
        rowS(c,0,"7","1","79/1120","1","1","1","0","1");
        rowS(c,1,"-1/18","-1/75","11/245","1409/16800","0","0","0","0");
        RationalMatrix z=get(DAOModuleFlow.cstCurvedBdEnsemble(M,q(i(20),i(2),i(1),i(1),i(1),i(2),i(1),i(-1))));
        rowS(z,0,"20","1","0","0","1","1","0","1");          // w = uv - u^2 v: first-order coefficient vanishes
        RationalMatrix s=get(DAOModuleFlow.cstCurvedSpinStructure(M,q(i(2),i(0),i(3),i(1),i(4))));
        rowS(s,0,"5","7","5","1","1","1","1","1"); rowS(s,1,"1","1","1","1","1","0","0","0");
        RationalMatrix inc=get(DAOModuleFlow.cstIncidenceTwoTierObstruction(M,q(i(2),i(0),i(3),i(1),i(4))));
        rowS(inc,0,"5","12","3","1","128","1","16","1");
        rejects(() -> get(DAOModuleFlow.cstCurvedBdEnsemble(M,q(i(1),i(1),i(1),i(1),i(1)))));
        rejects(() -> get(DAOModuleFlow.cstCurvedSpinStructure(M,q(i(0),i(0)))));
    }
    static List<Rational> witness() {
        List<Rational> in=new ArrayList<>(Arrays.asList(i(1),r(1,3))); List<String> rows=new ArrayList<>();
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1061PlusSession47Test.class.getResourceAsStream("/mathematics/session47_cfs_upper_witness.txt"),StandardCharsets.UTF_8))) { String l; while((l=b.readLine())!=null) if(!l.startsWith("#")&&!l.trim().isEmpty()) rows.add(l.trim()); } catch(Exception e) { throw new RuntimeException(e); }
        in.add(i(rows.size())); for(String l:rows) for(String t:l.split(" ")) in.add(p(t));
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1061PlusSession47Test.class.getResourceAsStream("/mathematics/session47_cfs_lp_witness.txt"),StandardCharsets.UTF_8))) { b.readLine(); String[] g=b.readLine().trim().split(" "); in.add(i(g.length-1)); for(String t:g) in.add(p(t)); } catch(Exception e) { throw new RuntimeException(e); }
        return in;
    }
    @Test public void t1082CfsBracketAndScaling(){
        RationalMatrix c=get(DAOModuleFlow.cfsPolarisationGlobalBracket(M,q(witness().toArray(new Rational[0]))));
        assertEquals(p("9607581/10000000"),c.get(1,0)); assertEquals(Rational.ONE,c.get(1,1)); assertEquals(Rational.ONE,c.get(1,2)); assertEquals(Rational.ONE,c.get(1,5));
        assertTrue(c.get(0,0).compareTo(r(10355,10000))<0&&c.get(0,0).compareTo(r(10354,10000))>0);   // exact upper bound ~ 1.0354479
        assertTrue(c.get(0,0).compareTo(r(10377,10000))<0);                                              // improves Session 46
        assertEquals(i(60),c.get(0,7));
        rowS(get(DAOModuleFlow.cfsKernelScaling(M,q(i(1),r(1,3)))),0,"1/2","1024/81","1","2560/81","1","1024/81","352/243","1");
        rowS(get(DAOModuleFlow.cfsKernelScaling(M,q(i(2),i(1)))),0,"7/9","324","1","720","1","144","208/27","1");
        rejects(() -> get(DAOModuleFlow.cfsKernelScaling(M,q(i(1),i(1)))));
    }
    @Test public void t1083UniformInstability(){
        rowS(get(DAOModuleFlow.cfsUniformInstability(M,q(r(1,2),i(80)))),0,"1/2","5","-693/32768","39","37/128","511/1536","1","80");
        rowS(get(DAOModuleFlow.cfsUniformInstability(M,q(r(-9,10),i(80)))),0,"-9/10","3","-2527/6000000","37","151981/80000","3201709/4800000","1","80");
        rowS(get(DAOModuleFlow.cfsUniformInstability(M,q(r(9,10),i(80)))),0,"9/10","12");
        rejects(() -> get(DAOModuleFlow.cfsUniformInstability(M,q(i(1),i(80)))));
    }
    @Test public void t1084TwoTierReduction(){
        Rational O=Rational.ZERO,I=Rational.ONE; List<Rational> in=new ArrayList<>(Arrays.asList(I,r(1,3),r(9607581,10000000),i(4)));
        Rational[][] ap={{I,O,O},{r(3,5),r(4,5),O}}, bp={{O,O,I},{O,r(3,5),r(4,5)}};
        for(Rational[] v:ap){ in.addAll(Arrays.asList(v)); in.addAll(Arrays.asList(v[1],v[0].negate(),v[2])); in.add(r(1,4)); }
        for(Rational[] v:bp){ in.addAll(Arrays.asList(v)); in.addAll(Arrays.asList(v)); in.add(r(1,4)); }
        RationalMatrix c=get(DAOModuleFlow.cfsTwoTierReduction(M,q(in.toArray(new Rational[0]))));
        rowS(c,0,"128/15","64/15","64/15","0","64/15","64/15","1","1");
        rowS(c,1,"9607581/5000000","1","2","2","1","2","1","4");   // two components rotated differently, C = 0: partial locking
    }
    @Test public void t1085StabilityAndT1087SupportBound(){
        Rational O=Rational.ZERO,I=Rational.ONE;
        RationalMatrix s=get(DAOModuleFlow.cfsMeasureStability(M,q(I,r(1,3),i(2),I,O,O,r(3,5),r(4,5),O,r(1,2),O,O,I,O,r(4,5),r(3,5),r(1,2))));
        rowS(s,0,"512/81","393472/50625","73472/50625","2560/81","4/5","1","1","2");
        rowS(get(DAOModuleFlow.cfsSupportBound(M,q(I,r(1,3),r(129431,125000)))),0,"1024/81","129431/125000","13","1","2048/81","129431/62500","13","1");
        rejects(() -> get(DAOModuleFlow.cfsSupportBound(M,q(I,r(1,3),O))));
    }
}
