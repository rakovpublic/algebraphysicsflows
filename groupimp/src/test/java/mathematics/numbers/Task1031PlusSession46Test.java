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

/** Session 46 (T1031-T1060): glued native CDT carriers (Tasks 4, 16, 20, 22, 24, 26-34, 38, 40-42), the central Two-Tier chirality (Tasks 11-14,
 * 30, 31, 34), the certified global CFS polarisation bracket and the P6 S^2 x S^2 action (CFS-A/B/E/F), Eilenberg degree-3 identities (Task 23)
 * and discrete P/T on causal sets (Tasks 44, 45, 47). All through the registered typed flows. Nothing here is a physical identification. */
public class Task1031PlusSession46Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static Rational r(long a,long b){return Rational.of(a,b);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational p(String s){ String[] t=s.split("/"); return t.length==1?new Rational(new java.math.BigInteger(t[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(t[0]),new java.math.BigInteger(t[1])); }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(p(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(i,j)).append(' ');} return b.toString();}
    static void rejects(Runnable r){ try { r.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4);

    @Test public void t1033GluedTransportFieldAndCensus(){
        RationalMatrix t0=get(DAOModuleFlow.cdtGluedCarrierTransport(M,q(Rational.of(0),A34)));
        rowS(t0,0,"0","45","1","2","1","9/16","1","1");
        rowS(t0,1,"1","1","1","0","3/2","6","0","1");          // type-changing face: lambda^2 = 3/2, field needs sqrt 6
        rowS(t0,2,"1","1","1","2","0","0","6","1");
        rowS(t0,3,"1","0","20","9","16","29","0","16");        // census: 20 same-type, 9 mirror, 16 type-changing; 29 rational T_E
        RationalMatrix t5=get(DAOModuleFlow.cdtGluedCarrierTransport(M,q(Rational.of(5),A34)));
        rowS(t5,0,"5","45","2","2","1","1","1","1");
        rowS(t5,1,"1","1","1","0","1","1","1","1");            // pair (1,5): everything rational, lambda^2 = 1
        RationalMatrix th=get(DAOModuleFlow.cdtGluedCarrierTransport(M,q(Rational.of(0),r(1,2))));
        rowS(th,3,"1","0","20","9","16","29","16","16");       // alpha = 1/2: irrational heights appear as well
        rejects(() -> get(DAOModuleFlow.cdtGluedCarrierTransport(M,q(Rational.of(45),A34))));
        rejects(() -> get(DAOModuleFlow.cdtGluedCarrierTransport(M,q(Rational.of(0)))));
    }
    @Test public void t1037HingeHolonomy(){
        RationalMatrix h=get(DAOModuleFlow.cdtHingeHolonomy(M,q(A34)));
        rowS(h,0,"3/4","40","1","1","1","1","10","1");
        rowS(h,1,"0","1","0","1","1","0","2","6");
    }
    @Test public void t1031TwoCarrierColourWeak(){
        RationalMatrix c=get(DAOModuleFlow.cdtTwoCarrierColourWeak(M,q(Rational.of(5),A34,Rational.ONE)));
        rowS(c,0,"-1","1","-12","-12","8","1","24","16");      // Phi algebra iso; colour su(3) compact; Comm(colour) 24, Comm(colour, J) 16
        rowS(c,1,"-12","-1","-12","1","1","3","0","4");        // carrier-index weak closes to su(2), commutes with colour and J, no singlets
        rowS(c,2,"6","6","4","1","12","4","1","1");            // single carrier: Comm(colour, J) = 4 commutative (no su(2) on one carrier)
        rowS(c,3,"16","1","2","4","1","6","1","0");            // T1032 alternatives: unglued = extra factor; O (x) O has non-(1,3) irreps
        RationalMatrix m=get(DAOModuleFlow.cdtTwoCarrierColourWeak(M,q(Rational.of(5),A34,Rational.ONE.negate())));
        rowS(m,1,"-12","-1","-12","1","1","3","0","4");
        rejects(() -> get(DAOModuleFlow.cdtTwoCarrierColourWeak(M,q(Rational.of(0),A34,Rational.ONE))));   // type-changing face needs sqrt 6
        rejects(() -> get(DAOModuleFlow.cdtTwoCarrierColourWeak(M,q(Rational.of(5),r(1,2),Rational.ONE)))); // det gE not a square
        rejects(() -> get(DAOModuleFlow.cdtTwoCarrierColourWeak(M,q(Rational.of(5),A34,Rational.of(2)))));
    }
    @Test public void t1041FourCopyChiralModuleHyperchargeYukawaRealStructure(){
        RationalMatrix f=get(DAOModuleFlow.cdtFourCopyChiralModule(M,q(Rational.of(5),A34)));
        rowS(f,0,"1","1","1","12","4","6","6","2");
        rowS(f,1,"12","12","1","3","3","1","-18","4");         // cubic on the linear kernel = -18 a (x^2 - y^2): three planes
        rowS(f,2,"3","2","-3","4","-2","0","-6","0");          // Majorana d1 = 0: SM ratio (q, u, d, nu, e) = (1, 4, -2, 0, -6)/... up to the c1<->c2 swap
        rowS(f,3,"-3","-2","4","0","-6","1","1","1");
        rowS(f,4,"1","1","8","1","1","1","1","0");             // D0 chiral, fluctuations = one weak doublet (8 real), D0^2 = 1 (no hierarchy)
        rowS(f,5,"32","8","1","20","8","0","1","1");           // no real structure on M; colour^3 and Witten anomalies vanish
        rejects(() -> get(DAOModuleFlow.cdtFourCopyChiralModule(M,q(Rational.of(0),A34))));
    }
    @Test public void t1034NativeFoldFrame(){
        RationalMatrix k1=get(DAOModuleFlow.cdtNativeFoldFrame(M,q(Rational.ONE,A34)));
        rowS(k1,0,"1","3","1","24","12","12","1","1");         // three orthogonal axes permuted transitively by A4: no axis selected
        rowS(k1,1,"1","1","1","0","1","0","4","1");
        rowS(k1,2,"17","8","6","0","0","0","0","0");           // (2|3) axes not coherent across faces
        RationalMatrix k2=get(DAOModuleFlow.cdtNativeFoldFrame(M,q(Rational.of(2),A34)));
        rowS(k2,0,"2","1","1","12","6","6","1","1");           // one axis (edge = triangle normal), selected up to sign only
        rowS(k2,1,"1","1","1","0","1","1","6","1");
        rejects(() -> get(DAOModuleFlow.cdtNativeFoldFrame(M,q(Rational.of(5),A34))));
    }
    @Test public void t1036SpinorDiracTransport(){
        RationalMatrix s=get(DAOModuleFlow.cdtSpinorDiracTransport(M,q(A34)));
        rowS(s,0,"3/4","45","45","45","45","1","9","2");       // covariance everywhere; geometric Dirac blocks only on the 9 mirror faces
        rowS(s,1,"160","0","1","9","9","1","0","0");
        rejects(() -> get(DAOModuleFlow.cdtSpinorDiracTransport(M,q(Rational.ONE.negate()))));
    }
    @Test public void t1044TwoTierNativeChirality(){
        RationalMatrix t=get(DAOModuleFlow.twoTierNativeChirality(M,v(3)));
        rowS(t,0,"16","4","2","1","1","64","1","1");           // central symmetric involution z = +-R_u (tier swap)
        rowS(t,1,"0","1","4","1","16","48","16","48");         // C(D) breaks it; D (+) D, W = L_H e+ respect it
        rowS(t,2,"17","6","69","1","1","3","16","1");
        rowS(t,3,"3","3","1","2","1","1","0","1");             // Majorana slice: 2-dim lepton-neutral family, cubic identically 0: no hypercharge
        rowS(t,4,"24","24","16","24","24","16","1","12");
        rejects(() -> get(DAOModuleFlow.twoTierNativeChirality(M,v(8))));
    }
    static List<Rational> witness() {
        List<Rational> in=new ArrayList<>(); in.add(Rational.ONE); in.add(r(1,3)); List<String> rows=new ArrayList<>();
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1031PlusSession46Test.class.getResourceAsStream("/mathematics/session46_cfs_upper_witness.txt"),StandardCharsets.UTF_8))) { String l; while((l=b.readLine())!=null) if(!l.startsWith("#")&&!l.trim().isEmpty()) rows.add(l.trim()); } catch(Exception e) { throw new RuntimeException(e); }
        in.add(Rational.of(rows.size())); for(String l:rows) for(String t:l.split(" ")) in.add(p(t));
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1031PlusSession46Test.class.getResourceAsStream("/mathematics/session46_cfs_lp_witness.txt"),StandardCharsets.UTF_8))) { b.readLine(); String[] g=b.readLine().trim().split(" "); in.add(Rational.of(g.length-1)); for(String t:g) in.add(p(t)); } catch(Exception e) { throw new RuntimeException(e); }
        return in;
    }
    @Test public void t1047CfsGlobalBracket(){
        List<Rational> in=witness();
        RationalMatrix g=get(DAOModuleFlow.cfsPolarisationGlobalBracket(M,q(in.toArray(new Rational[0]))));
        assertTrue(g.get(0,0).compareTo(r(10376,10000))>0&&g.get(0,0).compareTo(r(10378,10000))<0);
        rowS(g,0,g.get(0,0).toString(),"1/2","1024/81","256/243","1","352/243","1","30");
        rowS(g,1,"36230548571/37714290000","1","1");           // certified lower bound for EVERY probability measure
        assertEquals(g.get(1,3),g.get(0,0).subtract(g.get(1,0)));
        rowS(g,2,"352/243","296/81","1022/243","28/9","5/4","-77/288","-923/1152","-179/384");
        rowS(g,3,"512/243","2560/2187","1","0","512/27","2560/81");
        List<Rational> bad=new ArrayList<>(in); bad.set(bad.size()-1,Rational.of(5)); // g_10 = 5 breaks g <= L
        RationalMatrix gb=get(DAOModuleFlow.cfsPolarisationGlobalBracket(M,q(bad.toArray(new Rational[0]))));
        assertEquals(Rational.ZERO,gb.get(1,2));
        List<Rational> w=new ArrayList<>(in); w.set(5,w.get(5).add(r(1,1000)));         // weights no longer sum to 1
        rejects(() -> get(DAOModuleFlow.cfsPolarisationGlobalBracket(M,q(w.toArray(new Rational[0])))));
    }
    static RationalVector octPair(Rational b,int[] map){
        Rational O=Rational.ZERO,I=Rational.ONE,N=I.negate(); Rational[][] o={{I,O,O},{N,O,O},{O,I,O},{O,N,O},{O,O,I},{O,O,N}};
        List<Rational> x=new ArrayList<>(); x.add(I); x.add(b); x.add(Rational.of(6)); for(int i=0;i<6;i++){ for(Rational t:o[i]) x.add(t); for(Rational t:o[map[i]]) x.add(t); x.add(r(1,6)); } return q(x.toArray(new Rational[0]));
    }
    @Test public void t1049TwoTierPolarisationAction(){
        int[] cyc={2,3,4,5,0,1},sh={0,2,1,3,4,5};
        RationalMatrix c=get(DAOModuleFlow.cfsTwoTierPolarisationAction(M,octPair(Rational.ZERO,cyc)));
        rowS(c,0,"32/3","16/3","16/3","0","1","1","1","6");    // b = 0, correlated 2-designs: global minimum 32 a^4/3
        rowS(c,1,"1","0","1","1","1","32/3","1","1");
        RationalMatrix s=get(DAOModuleFlow.cfsTwoTierPolarisationAction(M,octPair(Rational.ZERO,sh)));
        rowS(s,0,"100/9","16/3","16/3","4/9","1","1","1","6"); // uncorrelated: coupling 2 a^4 sum w w (c+ - c-)^2 > 0
        RationalMatrix d=get(DAOModuleFlow.cfsTwoTierPolarisationAction(M,octPair(r(1,3),sh)));
        rowS(d,0,"1024/243","512/243","512/243","0","1","1","1","6"); // 0 < b < a, separated: sectors decouple
        rejects(() -> get(DAOModuleFlow.cfsTwoTierPolarisationAction(M,v(1,2,1,1,0,0,1,0,0,1))));
    }
    @Test public void t1039EilenbergIdentities(){
        rowS(get(DAOModuleFlow.eilenbergIdentitySingletCriterion(M,v(1))),0,"4","12","6","6","1","1","1","1");
        RationalMatrix o=get(DAOModuleFlow.eilenbergIdentitySingletCriterion(M,v(2)));
        rowS(o,0,"8","12","7","5","0","1","1","1"); rowS(o,1,"1","1","1","5");
        RationalMatrix t=get(DAOModuleFlow.eilenbergIdentitySingletCriterion(M,v(3)));
        rowS(t,0,"64","12","12","0","0","0","0","0"); rowS(t,1,"1","1","1","0");   // T has no degree-3 multilinear identity
        rejects(() -> get(DAOModuleFlow.eilenbergIdentitySingletCriterion(M,v(4))));
    }
    @Test public void t1053CausalSetParityAndTimeReversal(){
        rowS(get(DAOModuleFlow.cstPfaffianParityLabel(M,v(2,0,4,1,5,3))),0,"6","1","-1","1","1","1","-1","1");
        rowS(get(DAOModuleFlow.cstPfaffianParityLabel(M,v(1,0,3,2))),0,"4","0","0","1","1","1","0","0");
        rowS(get(DAOModuleFlow.cstTimeReversalIncidence(M,v(2,0,3,1,4))),0,"5","12","1","1","0","0","1","0");
        RationalMatrix c=get(DAOModuleFlow.cstTwoDimensionalOrderCensus(M,v(6)));
        rowS(c,5,"6","720","315","49","1","1","49","2");
        rowS(c,4,"5","120","63","15","1","1","15","2");
        rejects(() -> get(DAOModuleFlow.cstPfaffianParityLabel(M,v(0,1,2))));
        rejects(() -> get(DAOModuleFlow.cstTwoDimensionalOrderCensus(M,v(8))));
    }
}
