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

/** Session 52 (T1211-T1240): P1 CDT-DA/O Standard Model convergence. Dixon input-origin audit, colour representation, independent commutant, the CDT-to-DA/O
 * bridge (Q-rational no-go), weak-factor selection, the charge plane and its rays, Higgs/Yukawa/gauge data, the KK product Dirac operator, orientation index tower,
 * flag-preserving holonomy, fibre algebra flags, area-law entropy, evolving-fibre RVM, slice scaling, native Casimir, BRST data, the P1 dependency graph and the
 * effective action. All through the registered typed flows; SM values appear only as comparison assertions on computed outputs. */
public class Task1211PlusSession52Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalVector q(long... a){Rational[] x=new Rational[a.length]; for(int k=0;k<a.length;k++) x[k]=Rational.of(a[k]); return new RationalVector(x);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational p(String s){ String[] t=s.split("/"); return t.length==1?new Rational(new java.math.BigInteger(t[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(t[0]),new java.math.BigInteger(t[1])); }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) if(!values[j].equals("*")&&!c.get(r,j).equals(p(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int a=0;a<c.rows();a++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(a,j)).append(' ');} return b.toString();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static double d(Rational x){ return new java.math.BigDecimal(x.numerator()).divide(new java.math.BigDecimal(x.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    static Rational dec(double x){ java.math.BigDecimal b=new java.math.BigDecimal(x).setScale(15,java.math.RoundingMode.HALF_EVEN); return new Rational(b.unscaledValue(),java.math.BigInteger.TEN.pow(15)); }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4), F5=i(5);


    @Test public void t1214DixonInputOriginAudit(){
        for(int qq=1;qq<=3;qq++) { RationalMatrix a=get(DAOModuleFlow.dixonInputOriginAudit(M,q(qq)));
            rowS(a,0,"8","8","32","64","16","1","8","0");   // O e, (C x O) e, principal ideal 32, A e 64; the 16-span is i_C-closed, Q(i)-rank 8, not a left ideal
            rowS(a,1,"16","16","8","8","4","0","0","4");    // all 8 J-pairs join different supplied Y; supplied Y, T3 do not commute with J; 4 colour labels contradict derived colour
            rowS(a,2,"8","2","4","8","1","8","24","0"); }   // su(3) re-derived (8); left-H acts on both isotypes of the 32-dim principal ideal; the 16-span is not H-invariant
        rejects(() -> get(DAOModuleFlow.dixonInputOriginAudit(M,q(4))));
        rejects(() -> get(DAOModuleFlow.dixonInputOriginAudit(M,q(1,2))));
    }
    @Test public void t1215t1216ColourAndCommutant(){
        RationalMatrix c=get(DAOModuleFlow.colourRepresentationCertificate(M,q(0)));
        rowS(c,0,"8","1","1","1","0","2","1","1");
        rowS(c,1,"4","12","24","16","8","1","1","2");      // singlets 4, triplets 12 = 3 (+) 3 of one J-type; independent derivations = historical span
        rowS(c,2,"2/3","4/3","1/2","2","1","1");            // Casimir 2/3 on the ideal vs 4/3 on O: a trace-form normalisation (ratio 2), not a new representation
        RationalMatrix k=get(DAOModuleFlow.independentColourCommutant(M,q(0)));
        rowS(k,0,"24","10","3","2","1","9","3","1");
        rowS(k,1,"4","12","16","8","2","1","1","0");
        rowS(k,2,"3","1","3","0","0","1","0","1");          // su(2)_a: singlet-only, contains J_s, not J-commuting
        rowS(k,3,"3","1","3","0","1","1","0","0");          // su(2)_b: singlet-only
        rowS(k,4,"3","1","0","3","1","1","0","0");          // su(2)_c: triplet-only
        rowS(k,5,"0","2","0","1","1","0","0","0");          // no ideal acts on both isotypes; supplied weak and Y are not in the commutant
        rejects(() -> get(DAOModuleFlow.independentColourCommutant(M,q(1))));
        rejects(() -> get(DAOModuleFlow.colourRepresentationCertificate(M,q(0,0))));
    }
    @Test public void t1213t1217BridgeAndWeak(){
        RationalMatrix b=get(DAOModuleFlow.cdtDaoModuleBridge(M,q(F5,A34)));
        rowS(b,0,"2","2","-12","-12","3","-1","0","1");    // J^2 = -12 on the CDT + sector vs -1 on the Dixon ideal: square classes 3 vs 1, Q-rational bridge excluded
        rowS(b,1,"24","24","16","16","4","4","1","1");     // every real invariant agrees
        rowS(b,2,"32","16","1","16","1","2","3","3");
        rowS(b,3,"2","1","1");                              // causal types 1, 4 -> class 2; types 2, 3 -> class 3; never 1
        RationalMatrix w=get(DAOModuleFlow.weakFactorSelection(M,q(F5,A34)));
        rowS(w,0,"8","2","3","3","1","3","3","1");
        rowS(w,1,"0","1","1","1","3","3","1","1");          // the carrier weak is the diagonal of su(2)_s (+) su(2)_t, unique up to inner conjugation, not an ideal
        rejects(() -> get(DAOModuleFlow.cdtDaoModuleBridge(M,q(F5))));
    }
    @Test public void t1218t1223ChargeRays(){
        String[][] exp={{"3","1","1","-3","4","-2","0","-6","6","1","-3","1","0","1","1","1"},{"1","0","0","0","1","-1","1","-1","1","0","-1","0","1","0","0","1"},
            {"0","1","1","-3","1","1","-3","-3","3","0","0","1","1","0","0","1"},{"-3","1","1","-3","-2","4","-6","0","6","1","3","1","0","1","1","1"},{"1","1","1","-3","2","0","-2","-4","2","0","-1","1","0","0","0","1"}};
        for(String[] e:exp) { RationalMatrix c=get(DAOModuleFlow.p1ChargeRayCertificate(M,q(F5,A34,p(e[0]),p(e[1]))));
            rowS(c,0,"1","1","2","0","0","0","0","1");      // every ray of P is anomaly free
            rowS(c,1,"0","0","0","0","1","4","1","20");     // the binary cubic on P vanishes identically; four doublets (Witten even)
            rowS(c,2,e[2],e[3],e[4],e[5],e[6],e[7],e[8],e[9]);
            rowS(c,3,e[10],e[11],e[12],e[13],e[14],e[15]); }
        rejects(() -> get(DAOModuleFlow.p1ChargeRayCertificate(M,q(F5,A34,i(0),i(0)))));
    }
    @Test public void t1225t1230HiggsYukawaGauge(){
        RationalMatrix s=get(DAOModuleFlow.p1HiggsYukawaGauge(M,q(F5,A34,i(3),i(1))));
        rowS(s,0,"4","1","3","1","1","8","1","1/6");
        rowS(s,1,"32","32","1","1","1","1","0","0");        // D0^2 scalar: one Yukawa singular value; N = 1; Jarlskog 0; no CP phase
        rowS(s,2,"2","10/3","3/8","2","2","1","-29/3","-35/6");
        rowS(s,3,"43/18","1","1","1/32","1","9","1");
        RationalMatrix t=get(DAOModuleFlow.p1HiggsYukawaGauge(M,q(F5,A34,i(1),i(1))));
        rowS(t,2,"2","14","1/8","2","2","1");               // the weak angle at the cutoff depends on the unselected ray
        rejects(() -> get(DAOModuleFlow.p1HiggsYukawaGauge(M,q(F5,A34,i(0)))));
    }
    @Test public void t1220t1221t1238ProductDiracAndIndex(){
        rowS(get(DAOModuleFlow.productDiracKKDerivation(M,q(2,1, 3,0,0,0,0,0, 0,0,1,0,0,0, 0,1,0,0,0,0))),1,"1","1","1","1","1");
        RationalMatrix g=get(DAOModuleFlow.productDiracKKDerivation(M,q(1,1, 3,1,0,0,0,0, 0,0,0,0,0,0, 0,0,0,0,0,0)));
        rowS(g,0,"1","1","1","1","0","0","1","0");          // a radion gradient produces the cross term eps k Jc gamma_mu gamma3 d_mu m
        RationalMatrix f=get(DAOModuleFlow.productDiracKKDerivation(M,q(1,-1, 3,0,0,0,0,0, 0,0,0,0,0,0, 0,1,0,0,0,0)));
        rowS(f,0,"1","-1","1","1","1","1","1","1"); rowS(f,1,"0","0","1","1","1"); // flux: no cross term but not a product (F != 0)
        rowS(get(DAOModuleFlow.foldOrientationIndexTower(M,q(2,2,1,1,-1))),0,"2","-1","-1","1","-1","1","-1","1");
        rowS(get(DAOModuleFlow.foldOrientationIndexTower(M,q(3,1,2,1,1,1,-1))),1,"1","1","1","3","22","23");
        rejects(() -> get(DAOModuleFlow.foldOrientationIndexTower(M,q(2,2,1,1,0))));
        rejects(() -> get(DAOModuleFlow.productDiracKKDerivation(M,q(0,1, 3,0,0,0,0,0, 0,0,0,0,0,0, 0,0,0,0,0,0))));
    }
    @Test public void t1227t1235t1236HolonomyFibreTrigger(){
        rowS(get(DAOModuleFlow.flagHolonomyExponent(M,q(3,1))),0,"3","1","216","48","48","1","0","40");
        rowS(get(DAOModuleFlow.flagHolonomyExponent(M,q(4,1))),1,"1","1","1");
        RationalMatrix fb=get(DAOModuleFlow.p1FibreAlgebraFlags(M,q(F5,A34,i(3))));
        rowS(fb,0,"13","11","11","0","2","0","6","1"); rowS(fb,1,"1","2","8","3","1");
        RationalMatrix ar=get(DAOModuleFlow.areaLawEntropyRelease(M,q(11,2,7,3,5,13,3)));
        rowS(ar,0,"11","3","7/8","1","1","1","1","1"); rowS(ar,3,"3","8","2/27","7/27","7/8","65","0");
        rejects(() -> get(DAOModuleFlow.flagHolonomyExponent(M,q(5,1))));
        rejects(() -> get(DAOModuleFlow.areaLawEntropyRelease(M,q(11,2,7,3,5,13,8))));
    }
    @Test public void t1231t1234t1237RvmSliceCasimir(){
        RationalMatrix e=get(DAOModuleFlow.evolvingFibreDynamics(M,q(3,1,2,1,-1,0, 17,1,1,0)));
        rowS(e,0,"3","1","-18","*","*","*","6","1");
        RationalMatrix fr=get(DAOModuleFlow.evolvingFibreDynamics(M,q(i(3),i(2),i(1),i(0),i(-1),i(0),i(1),i(0),r(1,2),i(0))));
        rowS(fr,2,"-3/2","1","-2","1","1","1");             // frozen fibre needs p_f = (n p - rho)/(n - 1); pure vacuum cannot freeze it
        RationalMatrix sl=get(DAOModuleFlow.sliceSpectralScaling(M,q(3)));
        rowS(sl,0,"0","5","5"); rowS(sl,3,"3","320","110","*","*","56"); rowS(sl,4,"1","1","1","1");
        RationalMatrix cz=get(DAOModuleFlow.nativeCasimirRadion(M,q(F5,A34,i(4),i(1),i(0),i(0))));
        rowS(cz,0,"4","12","45","64","1","-1","1","1"); rowS(cz,1,"0","0","1","1","1","1","1","1");
        rejects(() -> get(DAOModuleFlow.sliceSpectralScaling(M,q(4))));
    }
    @Test public void t1224t1212t1239BrstGraphAction(){
        RationalMatrix b=get(DAOModuleFlow.p1BrstCohomology(M,q(F5,A34,i(3),i(1))));
        rowS(b,0,"12","1","11","2","1","1","1","4"); rowS(b,1,"1","1","0","2","2","1","2","1"); rowS(b,2,"0","1","1","4","1","0");
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph(M,q(F5,A34)));
        rowS(g,0,"22","38","1","9","5","11","0","3"); rowS(g,1,"3","4","0","1","12","1");
        int cut=0; for(int v=0;v<22;v++) if(g.get(2+v,4).equals(Rational.ONE)) cut++; assertEquals(4,cut);
        for(int v:new int[]{2,8,16,19}) assertEquals(Rational.ONE,g.get(2+v,4)); // bridge, product Dirac H, generations, physical slice size
        RationalMatrix a=get(DAOModuleFlow.p1EffectiveAction(M,q(F5,A34,i(3),i(1),i(3),i(1),i(-1),i(2))));
        rowS(a,0,"1","1","1","4","1","1","1/2","1"); rowS(a,1,"9","1","3/8");
        rejects(() -> get(DAOModuleFlow.p1EffectiveAction(M,q(F5,A34,i(3),i(1),i(3),i(1),i(-1),i(0)))));
    }
}
