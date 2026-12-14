package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

/** Session 53 (T1241-T1270): P1 CDT-DA/O derivation campaign. Native graded Dixon carrier, repaired joint-commutant intersection, bridge arithmetic over every
 * causal type and alpha, diagonal weak graph and covariance, chiral spectrum tensors, hypercharge-ray selector, orientation eta invariant, recursive KK Dirac operator,
 * radion and fibre freezing, cascade entropy, centroid holonomy, equivariant family index, flavour, 2D CDT slice ensemble, causal torus continuum, non-Abelian BV
 * data, Higgs spectral potential, gauge coupling flow and the recomputed P1 dependency graph. All through the registered typed flows; SM values appear only as
 * comparison assertions on computed outputs. */
public class Task1241PlusSession53Test {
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
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4), F5=i(5);
    static RationalMatrix m(long[][] a){ Rational[][] x=new Rational[a.length][]; for(int k=0;k<a.length;k++){ x[k]=new Rational[a[k].length]; for(int j=0;j<a[k].length;j++) x[k][j]=Rational.of(a[k][j]); } return new RationalMatrix(x); }

    @Test public void t1243NativeGradedCarrier(){
        RationalMatrix c=get(DAOModuleFlow.nativeGradedCarrier(M,q(0)));
        rowS(c,0,"32","56","64","48","32","1","2","1");
        rowS(c,1,"1","16","16","1","6","1","0","1");      // W_+ is 16-dimensional and native; the historical 16-span meets W_+ in 0
        rowS(c,2,"4","24","16","4","4","12","1","1");
        rowS(c,3,"4","24","16","1","2","0","0","0");      // W_+ is not a left ideal; left H acts on both isotypes
        rejects(() -> get(DAOModuleFlow.nativeGradedCarrier(M,q(1))));
        rejects(() -> get(DAOModuleFlow.nativeGradedCarrier(M,q(0,0))));
    }
    @Test public void t1244JointCommutantIntersectionRepaired(){
        for(int k=0;k<=1;k++) { RationalMatrix c=get(DAOModuleFlow.jointCommutantIntersection(M,q(k)));
            rowS(c,0,""+k,"24","148","12","12","1","1","172"); rowS(c,1,"1","1","12","0"); }
        RationalMatrix c2=get(DAOModuleFlow.jointCommutantIntersection(M,q(2)));
        rowS(c2,0,"2","24","52","18","18","1","1","76"); rowS(c2,1,"1","1","18","0");
        rejects(() -> get(DAOModuleFlow.jointCommutantIntersection(M,q(3))));
    }
    /** Regression for the intersection repair: B1 x = B2 y over Q, independent of basis order (the old code indexed the stacked kernel by the wrong dimension). */
    @Test public void t1244IntersectionRegression(){
        List<RationalMatrix> e=new ArrayList<>(); for(int k=0;k<4;k++){ long[][] a=new long[2][2]; a[k/2][k%2]=1; e.add(m(a)); }
        List<RationalMatrix> s1=Arrays.asList(e.get(0),e.get(1),e.get(2)), s2=Arrays.asList(e.get(1).add(e.get(3)),e.get(2),e.get(0).add(e.get(3)));
        List<RationalMatrix> x=DAOIntrinsicChargeSpace.intersect(s1,s2); assertEquals(2,x.size());                 // span{e0,e1,e2} cap span{e1+e3,e2,e0+e3} = span{e2, e1-e0}
        List<RationalMatrix> u=new ArrayList<>(s1); u.addAll(x); assertEquals(3,DAOIntrinsicChargeSpace.spanRank(u));
        List<RationalMatrix> v=new ArrayList<>(s2); v.addAll(x); assertEquals(3,DAOIntrinsicChargeSpace.spanRank(v));
        assertEquals(0,DAOIntrinsicChargeSpace.intersect(Arrays.asList(e.get(0),e.get(1)),Arrays.asList(e.get(2),e.get(3))).size());     // zero intersection
        assertEquals(2,DAOIntrinsicChargeSpace.intersect(Arrays.asList(e.get(0),e.get(1),e.get(2)),Arrays.asList(e.get(3),e.get(1),e.get(2))).size()); // multidimensional
        List<RationalMatrix> r1=new ArrayList<>(s1); Collections.reverse(r1); List<RationalMatrix> r2=new ArrayList<>(s2); Collections.reverse(r2);
        List<RationalMatrix> y=DAOIntrinsicChargeSpace.intersect(r2,r1); List<RationalMatrix> w=new ArrayList<>(x); w.addAll(y);
        assertEquals(x.size(),y.size()); assertEquals(x.size(),DAOIntrinsicChargeSpace.spanRank(w));                // basis-order independence
        // 16 x 16 identity-pair: commutant of a diagonal operator with distinct eigenvalues is the diagonal (16-dimensional)
        long[][] dg=new long[16][16]; for(int k=0;k<16;k++) dg[k][k]=k+1; RationalMatrix D=m(dg);
        assertEquals(16,DAOIntrinsicChargeSpace.jointCommutant(16,Collections.singletonList(D),Collections.singletonList(D)).size());
    }
    @Test public void t1245t1246BridgeArithmetic(){
        RationalMatrix k1=get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(1),A34)));
        rowS(k1,0,"1","3/4","9/16","-18","1","1","1","2"); rowS(k1,1,"2","1","1","0","1","1","1","1"); rowS(k1,2,"5/8","1/2","2","1","1","1","2","0");
        RationalMatrix k2=get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(2),A34)));
        rowS(k2,0,"2","3/4","1","-12","1","1","1","3"); rowS(k2,1,"3","1","1","0","1","1","1","1"); rowS(k2,2,"5/12","3/4","3","1","1","1","2","0");
        RationalMatrix k3=get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(3),A34))); assertEquals(r(-16,3),k3.get(0,3));
        RationalMatrix k4=get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(4),A34))); assertEquals(r(9,16),k4.get(0,2)); assertEquals(r(-9,8),k4.get(0,3));
        RationalMatrix k58=get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(1),r(5,8))));
        rowS(k58,0,"1","5/8","1/2","-16","1","1","2","1"); rowS(k58,1,"2","1","0","1","1","2","1","1");
        RationalMatrix k21=get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(2),i(1)))); assertEquals(r(19,16),k21.get(0,2)); assertEquals(r(-57,4),k21.get(0,3));
        rejects(() -> get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(5),A34))));
        rejects(() -> get(DAOModuleFlow.bridgeArithmeticClassification(M,q(i(1)))));
    }
    @Test public void t1247t1248DiagonalWeakGraphAndCovariance(){
        RationalMatrix g=get(DAOModuleFlow.diagonalWeakGraph(M,q(F5,A34)));
        rowS(g,0,"3","1","1","1","1","1","1","1"); rowS(g,1,"3/8","3/8","1","64","32","4","1","1"); rowS(g,2,"3","3","1","1","1","3","0","0");
        RationalMatrix c=get(DAOModuleFlow.nativeWeakCovariance(M,q(F5,A34)));
        rowS(c,0,"0","1","14","6","6","1","0","0");       // Schur: no mixing; six-dimensional allowed space
        rowS(c,1,"6","4","1","1","1","1","1","0");        // one O-linear direction (gluing generator), in the diagonal, both isotypes: premise stays conditional
        rejects(() -> get(DAOModuleFlow.nativeWeakCovariance(M,q(i(3),A34))));   // transport across face 3 needs Q(sqrt 6)
        rejects(() -> get(DAOModuleFlow.nativeWeakCovariance(M,q(F5))));
    }
    @Test public void t1249t1250t1251SpectrumRayOrientation(){
        RationalMatrix t=get(DAOModuleFlow.p1ChiralSpectrumTensors(M,q(F5,A34,i(3),i(1))));
        rowS(t,0,"0","12","3","2","1","6","1","1"); rowS(t,1,"1","4","1","2","1","2","-3","1"); rowS(t,2,"2","6","3","1","-1","3","4","1");
        rowS(t,3,"3","6","3","1","-1","3","-2","1"); rowS(t,4,"4","2","1","1","-1","1","0","1"); rowS(t,5,"5","2","1","1","-1","1","-6","1");
        rowS(t,6,"0","0","0","0","0","0","0","0"); rowS(t,7,"4","1","1","455","6","20","1","0");
        RationalMatrix h=get(DAOModuleFlow.hyperchargeRaySelector(M,q(F5,A34)));
        rowS(h,0,"-1","0","0","1","1","1","1","1"); rowS(h,1,"0","0","0","0","3","1","-3","1"); rowS(h,2,"6","6","1","5","0","1","0","0"); rowS(h,3,"1","0","0","0","0","0","0","0");
        RationalMatrix o=get(DAOModuleFlow.orientationEtaInvariant(M,q(r(1,3),F5,A34)));
        rowS(o,0,"1/3","1/3","-1/3","1","0","0","1","1"); rowS(o,1,"0","1","0","0","155","0","1","1");
        rejects(() -> get(DAOModuleFlow.p1ChiralSpectrumTensors(M,q(F5,A34,i(3)))));
    }
    static long[] kk(long k1,long k2,long e1,long e2,long C,long[]... six){ long[] o=new long[41]; o[0]=k1; o[1]=k2; o[2]=e1; o[3]=e2; o[4]=C; for(int b=0;b<6;b++) System.arraycopy(six[b],0,o,5+6*b,6); return o; }
    @Test public void t1252t1253RecursiveKKDirac(){
        long[] z={0,0,0,0,0,0};
        RationalMatrix g=get(DAOModuleFlow.recursiveKkDirac(M,q(kk(2,1,1,-1,3,new long[]{1,2,-1,1,0,3},new long[]{2,0,1,0,1,0},new long[]{0,1,0,0,2,0},new long[]{1,0,3,0,0,1},new long[]{0,1,0,1,0,0},new long[]{0,0,2,1,0,0}))));
        rowS(g,0,"-1","1","1","1","1","1","1","1"); rowS(g,1,"0","0","1","0","0","0","1","1");
        RationalMatrix h=get(DAOModuleFlow.recursiveKkDirac(M,q(kk(2,1,1,1,0,new long[]{5,0,0,0,0,0},new long[]{3,0,0,0,0,0},new long[]{0,0,1,0,0,0},new long[]{0,1,0,0,0,0},z,z))));
        rowS(h,0,"2","1","1","1","1","1","1","1"); rowS(h,1,"1","1","1","0","1","1","1","1");
        RationalMatrix w=get(DAOModuleFlow.recursiveKkDirac(M,q(kk(1,1,1,1,1,new long[]{5,0,0,0,0,0},new long[]{3,0,0,0,0,0},z,new long[]{0,1,0,0,0,0},z,new long[]{0,1,0,0,0,0}))));
        rowS(w,0,"0","1","1","1","1","1","1","1"); rowS(w,1,"1","1","1","1","0","0","1","1");
        rejects(() -> get(DAOModuleFlow.recursiveKkDirac(M,q(kk(2,1,2,1,0,z,z,z,z,z,z)))));
        rejects(() -> get(DAOModuleFlow.recursiveKkDirac(M,q(1,2,3))));
    }
    @Test public void t1254t1255RadionAndFreezing(){
        RationalMatrix a=get(DAOModuleFlow.radionPotentialClassification(M,q(F5,A34,i(4),i(-1),i(1))));
        rowS(a,0,"4","45","64","19","-105","12","1","1"); rowS(a,1,"1","1/114","1","1","-1","*","*","1"); rowS(a,3,"1","1","3/2","0","1","1","1","0");
        assertTrue(a.get(1,5).compareTo(a.get(1,6))<0);
        RationalMatrix b=get(DAOModuleFlow.radionPotentialClassification(M,q(F5,A34,i(4),i(1),i(1))));
        rowS(b,1,"0","0","0","0","0","0","0","0"); rowS(b,2,"1","1/630","-1","0","1","*","*","1");     // Lambda > 0: the only stationary point is a maximum
        RationalMatrix f=get(DAOModuleFlow.fibreFreezingCondition(M,q(3,1,-6,1)));
        rowS(f,0,"3","-6","1","-5","-5/3","-1","1","1"); rowS(f,1,"0","1","0","1","1","0","0","0");
        RationalMatrix g=get(DAOModuleFlow.fibreFreezingCondition(M,q(3,1,1,-1)));
        rowS(g,0,"3","6","0","5","5/3","1","1","1"); rowS(g,1,"-5","1","0","1","1","0","0","0");
        rejects(() -> get(DAOModuleFlow.fibreFreezingCondition(M,q(1,1,1,1))));
        rejects(() -> get(DAOModuleFlow.fibreFreezingCondition(M,q(3,0,1,1))));
    }
    @Test public void t1257t1258t1259CascadeHolonomyIndex(){
        RationalMatrix c=get(DAOModuleFlow.cascadeEntropyRelease(M,q(i(3),i(1),r(1,2),i(1),i(2))));
        rowS(c,0,"3","1","3","1/15","1","6","1","3"); rowS(c,1,"1","1","3","1/5","1","0","1","0");
        RationalMatrix c2=get(DAOModuleFlow.cascadeEntropyRelease(M,q(i(10),i(1),i(1),i(3),r(1,2))));
        rowS(c2,0,"10","1","3","1/21","1","6","2","3"); rowS(c2,1,"1","1","2","10/21","1","0","1","0");
        rejects(() -> get(DAOModuleFlow.cascadeEntropyRelease(M,q(3,1))));
        RationalMatrix h=get(DAOModuleFlow.centroidUnitHolonomy(M,q(F5,A34)));
        rowS(h,0,"-12","3","6","1","1","1","1","2"); rowS(h,1,"0","1","1","2","6","6","2","1");
        int[] fixed={0,0,4,3,2,0,1};
        for(int n:new int[]{2,3,4,6}) for(int mm=0;mm<n;mm++) { RationalMatrix e=get(DAOModuleFlow.equivariantFamilyIndex(M,q(n,mm,0)));
            long expect=mm==0?1:(mm==n-1?-1:0);
            rowS(e,0,""+n,""+mm,""+expect,""+expect,"1",""+fixed[n],"1","1"); rowS(e,1,"0","0","1","2","0","1","0","0"); }
        rejects(() -> get(DAOModuleFlow.equivariantFamilyIndex(M,q(5,0,0))));
        rejects(() -> get(DAOModuleFlow.equivariantFamilyIndex(M,q(3,3,0))));
    }
    @Test public void t1260t1261Flavour(){
        RationalMatrix f=get(DAOModuleFlow.p1FlavourStructure(M,q(F5,A34)));
        rowS(f,0,"1","1","4","1","0","0","0","1"); rowS(f,1,"1","1","0","0","0","0","0","0");
        rejects(() -> get(DAOModuleFlow.p1FlavourStructure(M,q(F5))));
    }
    @Test public void t1262Cdt2dSliceEnsemble(){
        RationalMatrix s=get(DAOModuleFlow.cdt2dSliceEnsemble(M,q(r(1,16),i(600))));
        assertEquals(2.0656,d(s.get(0,1)),1e-3); assertEquals(4.0316,d(s.get(1,1)),1e-3); assertEquals(8.0157,d(s.get(2,1)),1e-3);
        assertEquals(0.5,d(s.get(2,2)),0.01);                        // <l> sqrt(delta) -> 1/2
        rowS(s,3,"*","*","1","1","1","0","0","0");
        rejects(() -> get(DAOModuleFlow.cdt2dSliceEnsemble(M,q(r(1,2),i(600)))));
        rejects(() -> get(DAOModuleFlow.cdt2dSliceEnsemble(M,q(r(1,16),i(10)))));
    }
    @Test public void t1263t1264CausalTorusContinuum(){
        RationalMatrix t=get(DAOModuleFlow.causalTorusContinuum(M,q(8,8,3)));
        rowS(t,0,"8","8","64","192","128","0","1","2"); rowS(t,1,"1","1","*","*","1","*","*","1"); rowS(t,2,"*","1","6","*","*","*","12","3");
        assertEquals(4*(1-Math.cos(2*Math.PI/8)),d(t.get(1,2)),1e-9);              // lambda_1 = 4 (1 - cos(2 pi / 8)) = 4 - 2 sqrt 2
        assertTrue(d(t.get(1,5))<8*Math.PI*Math.PI&&d(t.get(1,5))>70);
        assertEquals(41.3,d(t.get(2,3)),0.5);                        // random causal words: a different constant (ensemble dependence)
        rejects(() -> get(DAOModuleFlow.causalTorusContinuum(M,q(2,8,0))));
    }
    @Test public void t1266BVAntifieldNonAbelian(){
        RationalMatrix a=get(DAOModuleFlow.p1BvAntifieldNonAbelian(M,q(F5,A34,i(0),i(0))));
        rowS(a,0,"13","2","11","2","1","1","1","9"); rowS(a,1,"2","4","1","3","6","0","1","1"); rowS(a,2,"3","3","3","1","2","0","0","1");
        RationalMatrix b=get(DAOModuleFlow.p1BvAntifieldNonAbelian(M,q(F5,A34,i(3),i(1))));
        rowS(b,0,"12","1","11","2","1","1","1","4"); rowS(b,1,"1","4","0","4","4","0","1","1"); rowS(b,2,"1","1","1","1","1","0","0","1");
    }
    @Test public void t1268t1269HiggsAndCouplings(){
        RationalMatrix h=get(DAOModuleFlow.p1HiggsSpectralPotential(M,q(F5,A34,i(1),i(1))));
        rowS(h,0,"1","1","8","32","0","768","1","1"); rowS(h,1,"32","0","1536","0","15232","1","0","1");
        rejects(() -> get(DAOModuleFlow.p1HiggsSpectralPotential(M,q(F5,A34,i(-1),i(1)))));
        RationalMatrix g=get(DAOModuleFlow.p1GaugeCouplingFlow(M,q(F5,A34)));
        rowS(g,0,"3","2","2","2","1","-29/3","-35/6","9");       // one-family b_3, b_2 (SM three-family values -7, -19/6 are not reproduced)
        rowS(g,1,"8","0","48","6","0","32","1","1");
    }
    @Test public void t1242t1270DerivationGraph(){
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph53(M,q(F5,A34)));
        rowS(g,0,"29","48","1","10","7","11","0","6"); rowS(g,1,"5","6","0","1","0","0","0","0");
        int[] st={0,0,3,0,0,1,4,1,0,4,1,1,0,1,1,1,3,3,1,4,1,1,0,1,3,3,4,3,4}; int[] cut={6,13,14,16,19,20};
        for(int v=0;v<29;v++) { final int vv=v; assertEquals(i(st[v]),g.get(2+v,1)); boolean oc=Arrays.stream(cut).anyMatch(x->x==vv); assertEquals(i(oc?1:0),g.get(2+v,4)); }
        rejects(() -> get(DAOModuleFlow.p1DerivationGraph53(M,q(F5))));
    }
}
