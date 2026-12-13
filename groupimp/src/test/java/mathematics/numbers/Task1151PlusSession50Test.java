package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 50 (T1151-T1180): dimension-general covariant RVM dynamics, Bianchi conservation, bulk-to-slice projection, nonlinear stability,
 * radion and CDT scale tests, trigger coupling, general cascades, exact KK reduction and composition, Pin boundary structure, selection tensor,
 * OP19 isoperimetry, holonomy line-field action, orientation rule, the Pin-covariant Gamma_F lift, the arbitrary-dimension F_2 Clifford engine,
 * warped fibres, APS / flux indices, generation sources, derived-lift chiral matter, jet BRST anomaly cohomology, native Yukawa localisation,
 * warped heat kernel and the independent paths P2-P6. All through the registered typed flows. No SM datum is an input. */
public class Task1151PlusSession50Test {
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
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4), F5=i(5);

    @Test public void t1151t1152AuditAndTriggerDimensions(){
        RationalMatrix a=get(DAOModuleFlow.session50AuditDependencyGraph(M,q(5,4)));
        rowS(a,0,"5","1","1","1","1","30","67","6");
        rowS(a,1,"1","4","2","1","9/8","1","1","0");      // nu_d / nu_D: 2, 1 or 9/8 depending on the normalisation
        for(int d=3;d<=9;d++){ RationalMatrix b=get(DAOModuleFlow.session50AuditDependencyGraph(M,q(3,d))); assertEquals(r((long)(d)*(d-1),(long)(d-1)*(d-2)),b.get(1,2)); }
        RationalMatrix t=get(DAOModuleFlow.ccdrTriggerDimensions(M,q(4)));
        rowS(t,0,"4","3","3","2","2","0","1","1");
        rowS(t,1,"20","10","10","1","1","1/2","-4","1");
        for(int D=3;D<=12;D++){ RationalMatrix u=get(DAOModuleFlow.ccdrTriggerDimensions(M,q(D))); assertEquals(Rational.ONE,u.get(1,3)); assertEquals(Rational.ONE,u.get(1,4)); assertEquals(r(1,2),u.get(1,5)); }
        rejects(() -> get(DAOModuleFlow.session50AuditDependencyGraph(M,q(0,4))));
        rejects(() -> get(DAOModuleFlow.ccdrTriggerDimensions(M,q(2))));
    }
    @Test public void t1153t1154CovariantRvmAndBianchi(){
        RationalMatrix c=get(DAOModuleFlow.rvmCovariantDimensionGeneral(M,q(i(5),i(0),r(1,100),i(1),r(1,10))));
        rowS(c,0,"5","6","2","99/25","1","1","2","0");
        rowS(c,1,"5","1","1","5","0","0","1","1");
        for(int D=3;D<=12;D++){ RationalMatrix x=get(DAOModuleFlow.rvmCovariantDimensionGeneral(M,q(i(D),r(1,3),r(1,50),i(0),i(0)))); assertEquals(Rational.ONE,x.get(0,4)); assertEquals(r((long)(D-1)*(D-2),2),x.get(0,1)); }
        rejects(() -> get(DAOModuleFlow.rvmCovariantDimensionGeneral(M,q(i(5),i(0),i(1),i(1),i(0)))));
        for(int n=2;n<=5;n++){ RationalMatrix b=get(DAOModuleFlow.bianchiConservationSystem(M,q(n)));
            rowS(b,0,String.valueOf(n),String.valueOf(n+1),"*","1","1","1","1","1");
            int m=n-1; rowS(b,1,String.valueOf(m*(m-1)/2),String.valueOf(m*(m-1)/2),String.valueOf(m*(m+1)/2),"1",String.valueOf(m),"1"); }
        rejects(() -> get(DAOModuleFlow.bianchiConservationSystem(M,q(1))));
    }
    @Test public void t1155t1156ProjectionAndStability(){
        RationalMatrix p=get(DAOModuleFlow.rvmBulkSliceProjection(M,q(i(4),r(1,10),i(1),i(2),r(1,2))));
        rowS(p,0,"4","1/12","1","-1/4","2","2/5","0","1/10");
        rowS(p,1,"7/4","91/16","13/4","1","2","1","9/8","1");
        for(int d=4;d<=10;d++){ RationalMatrix x=get(DAOModuleFlow.rvmBulkSliceProjection(M,q(i(d),i(0),i(1)))); assertEquals(r(-1,4),x.get(0,3)); assertEquals(Rational.ONE,x.get(0,2)); assertEquals(Rational.ONE,x.get(1,2)); }
        rejects(() -> get(DAOModuleFlow.rvmBulkSliceProjection(M,q(i(4),i(2),i(1)))));
        rejects(() -> get(DAOModuleFlow.rvmBulkSliceProjection(M,q(i(4),i(0),i(-1)))));
        RationalMatrix s=get(DAOModuleFlow.rvmNonlinearStability(M,q(i(4),i(0),i(0),r(3,16),i(1),r(1,2))));
        rowS(s,0,"1/4","1/4","3/4","1","-3/2","3/2","1","1");
        rowS(s,1,"1","1","1","1","1","1","0","0");
        RationalMatrix n=get(DAOModuleFlow.rvmNonlinearStability(M,q(i(4),i(0),i(0),i(-1),i(1),r(1,2))));
        rowS(n,0,"5","0","0","0","0","0","0","-1");
        rejects(() -> get(DAOModuleFlow.rvmNonlinearStability(M,q(i(4),i(0),i(0),i(1),i(0),i(1)))));
    }
    @Test public void t1157t1160IdentifiabilityRadionScaleTrigger(){
        RationalMatrix p=get(DAOModuleFlow.rvmP1Identifiability(M,q(r(3,10),r(1,2),i(1),i(2))));
        rowS(p,0,"3","1","2","*","*","1","0","1");
        assertTrue(p.get(0,3).compareTo(i(57))>0);
        assertTrue(p.get(2,2).compareTo(r(693147,1000000))>0&&p.get(2,3).compareTo(r(693148,1000000))<0);
        rejects(() -> get(DAOModuleFlow.rvmP1Identifiability(M,q(r(3,10),i(1),i(1)))));
        RationalMatrix rad=get(DAOModuleFlow.radionNativeStabilisation(M,q(i(4),i(-1),i(3),i(1))));
        rowS(rad,0,"4","2","4","6","12","1","1","1");
        rowS(rad,1,"1","1","0","*","*","-1","1","1");
        RationalMatrix pos=get(DAOModuleFlow.radionNativeStabilisation(M,q(i(4),i(1),i(3),i(1))));
        rowS(pos,1,"0","0","0","0","0","0","1","1");   // native no-go: all coefficients non-negative
        rejects(() -> get(DAOModuleFlow.radionNativeStabilisation(M,q(i(4),i(1),i(1),i(-1)))));
        RationalMatrix sc=get(DAOModuleFlow.cdtAlphaScaleSelection(M,q(1)));
        rowS(sc,0,"1","-3/16","1/2","-7/16","3/4","4152612863/125000000","4152612863/375000000","1");
        rowS(sc,1,"*","*","*","*","1","1","1","0");
        assertTrue(sc.get(1,2).compareTo(i(9))>0&&sc.get(1,3).compareTo(i(10))<0);
        rejects(() -> get(DAOModuleFlow.cdtAlphaScaleSelection(M,q(r(1,2)))));
        RationalMatrix tr=get(DAOModuleFlow.triggerRvmCoupling(M,q(i(4),r(1,100))));
        rowS(tr,0,"4","1/2","1","-197/100","2/3","1","1","1");
        rowS(tr,1,"-2","1","1");
        rejects(() -> get(DAOModuleFlow.triggerRvmCoupling(M,q(i(4),i(1)))));
    }
    @Test public void t1161t1163CascadeKkComposition(){
        RationalMatrix c=get(DAOModuleFlow.generalCascadeConfluence(M,q(0,4,4, 0,1,1,2,2,3,3,0, 2,2,1,1, 2,2,1,1)));
        rowS(c,0,"0","4","4","21","1","1","1","1");
        rowS(c,1,"1","1","2","1","0");
        RationalMatrix k5=get(DAOModuleFlow.generalCascadeConfluence(M,q(0,5,10, 0,1,0,2,0,3,0,4,1,2,1,3,1,4,2,3,2,4,3,4, 2,2,1,2,1, 2,1,1,2,1)));
        rowS(k5,0,"0","5","10","23","1","1","1","1");
        RationalMatrix qn=get(DAOModuleFlow.generalCascadeConfluence(M,q(1,4,4, 0,1,1,2,2,3,3,0, 2,2,1,1, 2,2,1,1)));
        rowS(qn,0,"1","4","4","3","2","0","0","0");   // neighbour quench: not confluent
        rejects(() -> get(DAOModuleFlow.generalCascadeConfluence(M,q(0,3,1, 0,0, 1,1,1, 1,1,1))));
        rejects(() -> get(DAOModuleFlow.generalCascadeConfluence(M,q(0,2,1, 0,1, 3,1, 1,1))));
        RationalMatrix k=get(DAOModuleFlow.kkGeometricReduction(M,q(2,0)));
        rowS(k,0,"2","3","0","1","-136/75","-32/25","1","1");
        RationalMatrix k1=get(DAOModuleFlow.kkGeometricReduction(M,q(2,1)));
        rowS(k1,0,"2","3","1","1","-513502/589797","-4536/5041","1","1");
        RationalMatrix k3=get(DAOModuleFlow.kkGeometricReduction(M,q(3,0)));
        rowS(k3,0,"3","4","0","1","-31233/8000","-322/125","1","1");
        rowS(k3,1,"-2","2","1","4");
        rejects(() -> get(DAOModuleFlow.kkGeometricReduction(M,q(4,0))));
        RationalMatrix h=get(DAOModuleFlow.kkCompositionCommutation(M,q(3)));
        rowS(h,0,"3","1","3","1","1","1","1","3");
        rowS(h,1,"17","1","1");
        RationalMatrix z=get(DAOModuleFlow.kkCompositionCommutation(M,q(0)));
        rowS(z,0,"0","1","0","1","1","1","1","0");
    }
    @Test public void t1164t1167PinSelectionOccupancyHolonomy(){
        for(int D=2;D<=10;D++){ RationalMatrix b=get(DAOModuleFlow.fibrePinBoundaryStructure(M,q(D))); int n=1<<(D/2);
            rowS(b,0,String.valueOf(D),String.valueOf(n),"1","1","1",String.valueOf(n/2),"0","1");
            rowS(b,1,String.valueOf(n/2),"0","1","0","1","0","0","1"); }
        rejects(() -> get(DAOModuleFlow.fibrePinBoundaryStructure(M,q(1))));
        RationalMatrix s=get(DAOModuleFlow.compactificationSelectionTensor(M,q(i(3),i(1),i(2),i(3),i(0),i(-1),r(1,2))));
        rowS(s,0,"3","-5","3/2","13/2","13/2","1","1","1");
        rowS(s,1,"6","-27/2","0","2","1");
        RationalMatrix iso=get(DAOModuleFlow.compactificationSelectionTensor(M,q(3,1,1,1,0,0,0)));
        rowS(iso,0,"3","0","0","0","0","1","1","1");
        rowS(iso,1,"3","-3","1","-1");
        rejects(() -> get(DAOModuleFlow.compactificationSelectionTensor(M,q(3,1,1))));
        RationalMatrix o=get(DAOModuleFlow.op19OccupancyIsoperimetry(M,q(5,0,1,9)));
        rowS(o,0,"3","0","2","0","0","1","1","1");
        rowS(o,1,"5","-2/3","1","1");
        rejects(() -> get(DAOModuleFlow.op19OccupancyIsoperimetry(M,q(5,0,-1,9))));
        RationalMatrix h=get(DAOModuleFlow.foldHolonomyAction(M,q(3,4,5)));
        rowS(h,0,"3/5","4/5","0","1","16/25","1","1","1");
        rowS(h,1,"16/25","1","1");
        RationalMatrix h2=get(DAOModuleFlow.foldHolonomyAction(M,q(5,12,13)));
        rowS(h2,0,"5/13","12/13","0","1","144/169","1","1","1");
        rejects(() -> get(DAOModuleFlow.foldHolonomyAction(M,q(1,1,1))));
    }
    @Test public void t1168t1170OrientationGammaLiftClifford(){
        for(int D=5;D<=9;D+=2){ RationalMatrix o=get(DAOModuleFlow.foldOrientationRule(M,q(D))); rowS(o,0,"1","1","1","1","1","4","1","0"); }
        rejects(() -> get(DAOModuleFlow.foldOrientationRule(M,q(6))));
        RationalMatrix odd=get(DAOModuleFlow.nativeGammaFLift(M,q(F5,A34,i(1),i(0))));
        rowS(odd,0,"1","0","-1","0","-1","0","1","1");   // odd parent: X must anticommute with D_F: X = Gamma_F forced, X = 1 excluded
        rowS(odd,1,"4","4","1","1","1","1","1","0");
        RationalMatrix evB=get(DAOModuleFlow.nativeGammaFLift(M,q(F5,A34,i(0),i(0))));
        rowS(evB,0,"0","0","-1","-1","1","1","0","1");
        RationalMatrix evA=get(DAOModuleFlow.nativeGammaFLift(M,q(F5,A34,i(0),i(1))));
        rowS(evA,0,"0","1","1","-1","-1","0","1","1");
        rejects(() -> get(DAOModuleFlow.nativeGammaFLift(M,q(F5,A34,i(1),i(1)))));
        RationalMatrix c6=get(DAOModuleFlow.cliffordArbitraryDimension(M,q(6)));
        rowS(c6,0,"6","1","-1","1","1","3","1","6");
        rowS(c6,2,"2","2","2","1","1","2","1","0");
        RationalMatrix c9=get(DAOModuleFlow.cliffordArbitraryDimension(M,q(9)));
        rowS(c9,1,"1","1","1","1","1","1","37448","1");   // F_2 engine = monomial engine on 37448 histories
        rowS(c9,2,"5","1","1","1","0","0","1","0");
        RationalMatrix c100=get(DAOModuleFlow.cliffordArbitraryDimension(M,q(100)));
        rowS(c100,0,"100","1","1","1","1","50","1","4");
        rowS(c100,2,"96","2","2","1","0","0","1","0");
        rejects(() -> get(DAOModuleFlow.cliffordArbitraryDimension(M,q(121))));
    }
    @Test public void t1171t1173WarpedApsGenerations(){
        RationalMatrix w=get(DAOModuleFlow.warpedFibreDiracSpectrum(M,q(i(1),i(3), i(1),i(2),i(3),r(1,2), i(1),i(2),r(1,3), i(1),i(-1),i(2))));
        rowS(w,0,"1","3","1","0","1","1","1","1");
        rowS(w,1,"-2","1","523/9","1");
        RationalMatrix c=get(DAOModuleFlow.warpedFibreDiracSpectrum(M,q(i(0),i(3), i(1),i(2),i(3), i(1),i(2),r(1,3), i(2),r(1,2),i(1))));
        rowS(c,0,"0","3","1","1","0","1","1","1");
        RationalMatrix c2=get(DAOModuleFlow.warpedFibreDiracSpectrum(M,q(i(0),i(3), i(1),i(2),i(3), i(1),i(2),r(1,3), i(2),r(1,3),i(1))));
        rowS(c2,0,"0","3","0","0","0");   // holonomy product != 1: no zero mode
        rowS(c2,1,"2/3","1");
        rejects(() -> get(DAOModuleFlow.warpedFibreDiracSpectrum(M,q(i(1),i(1),i(0),i(1),i(1),i(1)))));
        RationalMatrix a=get(DAOModuleFlow.apsEtaFluxIndex(M,q(r(-3,2),r(7,3),i(3),i(2))));
        rowS(a,0,"-3/2","7/3","0","1/3","4","4","1","1");
        rowS(a,1,"3","3","1","0","6","6","2","1");
        rejects(() -> get(DAOModuleFlow.apsEtaFluxIndex(M,q(i(1),r(3,2),i(1),i(1)))));
        RationalMatrix g=get(DAOModuleFlow.generationMultiplicitySources(M,q(4)));
        rowS(g,0,"4","16","1","4","3","2","1","1");
        rowS(g,1,"3","8","1","1","1","1","0","0");
        rejects(() -> get(DAOModuleFlow.generationMultiplicitySources(M,q(9))));
    }
    @Test public void t1174t1175DerivedMatterAndJetCohomology(){
        RationalMatrix m=get(DAOModuleFlow.derivedLiftChiralMatter(M,q(F5,A34,i(1))));
        rowS(m,0,"1","1","0","4","2","1","1","1");
        rowS(m,1,"1","1","-1","-1","-1","-1","1","1");
        rejects(() -> get(DAOModuleFlow.derivedLiftChiralMatter(M,q(F5,A34,i(2)))));
        RationalMatrix j2=get(DAOModuleFlow.jetBrstAnomalyCohomology(M,q(F5,A34,i(2))));
        rowS(j2,0,"2","1","1","1","1","9","1","0");
        RationalMatrix j4=get(DAOModuleFlow.jetBrstAnomalyCohomology(M,q(F5,A34,i(4))));
        rowS(j4,0,"4","3","1","0","1","9","1","0");
        rejects(() -> get(DAOModuleFlow.jetBrstAnomalyCohomology(M,q(F5,A34,i(3)))));
    }
    @Test public void t1176t1177YukawaAndHeatKernel(){
        RationalMatrix y=get(DAOModuleFlow.nativeYukawaLocalisation(M,q(4,1,1,1,1,1)));
        rowS(y,0,"4","1/5","1","1","3","3","1","1");
        RationalMatrix yw=get(DAOModuleFlow.nativeYukawaLocalisation(M,q(i(3),i(1),i(2),r(1,2),i(3))));
        rowS(yw,0,"3","3916441/7189057","1","1","3","3","1","1");
        rejects(() -> get(DAOModuleFlow.nativeYukawaLocalisation(M,q(i(2),i(1),i(0),i(1)))));
        RationalMatrix h=get(DAOModuleFlow.warpedHeatKernelScale(M,q(F5,A34,i(0),i(4),r(1,10),i(1),i(1),i(2))));
        rowS(h,0,"4","1","1/10","3/8","33/80","1","1","0");
        rowS(h,1,"1","*","*","-1/4","1");
        assertTrue(h.get(1,1).compareTo(i(1129))>0&&h.get(1,2).compareTo(i(1131))<0);
        RationalMatrix h6=get(DAOModuleFlow.warpedHeatKernelScale(M,q(F5,A34,i(0),i(6),r(1,10),i(1),i(1),i(2))));
        rowS(h6,0,"6","5/2","1/25");
        rejects(() -> get(DAOModuleFlow.warpedHeatKernelScale(M,q(F5,A34,i(0),i(4),i(-1),i(1),i(1)))));
    }
    @Test public void t1178t1179IndependentPaths(){
        for(int k=1;k<=3;k++){ RationalMatrix c=get(DAOModuleFlow.twoTierCommutantGrading(M,q(k)));
            rowS(c,0,"32","2",String.valueOf(k),String.valueOf(2*(k*k+(4-k)*(4-k))),String.valueOf(4*k*(4-k)),"1","1","1"); rowS(c,1,"1","1","1"); }
        rejects(() -> get(DAOModuleFlow.twoTierCommutantGrading(M,q(4))));
        RationalMatrix b=get(DAOModuleFlow.cstBdNextOrder(M,q(1,1,40)));
        rowS(b,0,"1","1","1","1/2","-2","2","1","1");
        RationalMatrix b2=get(DAOModuleFlow.cstBdNextOrder(M,q(3,2,30)));
        rowS(b2,0,"3","2","13/24","1","-4","59/6","1","1");
        rowS(b2,1,"*","1","*","1");
        rejects(() -> get(DAOModuleFlow.cstBdNextOrder(M,q(1,1,5))));
        RationalMatrix p=get(DAOModuleFlow.cstPatchOverlapCompatibility(M,q(0,1,2,3,4,5,6)));
        rowS(p,0,"7","15","144","1","15","6","0","1");
        RationalMatrix p2=get(DAOModuleFlow.cstPatchOverlapCompatibility(M,q(2,0,3,1)));
        rowS(p2,0,"4","*","*","1","*","0","1","0");
        rejects(() -> get(DAOModuleFlow.cstPatchOverlapCompatibility(M,q(0,0,1))));
    }
    @Test public void t1180UniformTailAndRenormalisedCarrier(){
        RationalMatrix t=get(DAOModuleFlow.cfsUniformGammaTail(M,q(300)));
        rowS(t,0,"300","*","*","*","*","1","30/90601","1");
        rowS(t,1,"2","1","236","1","1","9607581/10000000","2586507/2500000","1");
        assertTrue(t.get(0,4).signum()<0);           // g + |h|/L0 + E* < 0: uniform negativity for every l >= 300
        assertTrue(t.get(0,1).compareTo(i(-10))<0);
        rejects(() -> get(DAOModuleFlow.cfsUniformGammaTail(M,q(200))));
        RationalMatrix c=get(DAOModuleFlow.cfsRenormalisedCarrier(M,q(r(3,2),i(1),i(4),i(4))));
        rowS(c,4,"4","4","3/8","3/2","1","1","1","0");
        rowS(c,5,"1","1","1","1","1","4","0","0");
        rejects(() -> get(DAOModuleFlow.cfsRenormalisedCarrier(M,q(i(-1),i(1),i(4),i(4)))));
    }
}
