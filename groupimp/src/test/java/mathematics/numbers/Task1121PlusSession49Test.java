package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 49 (T1121-T1150): recursive one-dimensional compactification (hierarchy, single transition, composition, asynchronous cascade), the
 * canonical RVM as a dynamical system (equations, branches, alpha ratio, compactification coupling, S-breaking, Higgs coupling), fibre Dirac spectra
 * and indices, dimension-independent Clifford reduction and chirality inheritance, fold orientation, non-local fold transport, compactification
 * matter and anomalies, and the independent paths P2-P6. All through the registered typed flows. No SM datum is an input; comparison values appear
 * only as checks of derived outputs. */
public class Task1121PlusSession49Test {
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

    @Test public void t1122t1131CanonicalDimensionAudits(){
        RationalMatrix c=get(DAOModuleFlow.ccdrCanonicalDimensionAudit(M,q(5)));
        rowS(c,0,"5","3","4","1","1","3","1","1");
        rowS(c,1,"0","10","35","35","1","1","1","0");
        RationalMatrix n=get(DAOModuleFlow.dimensionCountAudit(M,q(i(11),r(1,2))));
        rowS(n,0,"11","1/2","127/64","2","1/128","1","1","1");
        rowS(n,1,"1428259/1000000","127/64","3058819/1000000","1","1","1");
        rejects(() -> get(DAOModuleFlow.ccdrCanonicalDimensionAudit(M,q(4))));
        rejects(() -> get(DAOModuleFlow.dimensionCountAudit(M,q(i(11),i(1)))));
    }
    @Test public void t1123t1124HierarchyAndSingleTransition(){
        RationalMatrix h=get(DAOModuleFlow.compactificationHierarchyTruncation(M,q(4,4)));
        rowS(h,0,"4","4","1/20","1","4","4","1","10");
        rowS(h,1,"5","4","64/3003","1","5","4","1","35");
        rowS(h,4,"8","16","1/660","4","8","4","1","300");
        rowS(h,5,"1","1","1","4","4");
        RationalMatrix t=get(DAOModuleFlow.oneDimensionalTransition(M,q(4,1,0)));
        rowS(t,0,"5","4","15","10","0","1","1","1");
        rowS(t,1,"5","2","0","1","1","4","2","1");
        RationalMatrix c=get(DAOModuleFlow.oneDimensionalTransition(M,q(4,0,1)));
        rowS(c,0,"5","4","15","10","4","1","1","0");
        rowS(c,1,"5","2","2","1","1","4","0","1");      // antiperiodic circle: no spinor zero mode
        rejects(() -> get(DAOModuleFlow.oneDimensionalTransition(M,q(4,1,1))));
    }
    @Test public void t1125t1126CompositionAndAsynchronousCascade(){
        RationalMatrix c=get(DAOModuleFlow.transitionComposition(M,q(4,0,2)));
        rowS(c,0,"6","4","1","2","1","4","4","1");
        rowS(c,2,"36","17","0","0","0","28","1","0");   // composition commutative on every admissible pair
        RationalMatrix b=get(DAOModuleFlow.transitionComposition(M,q(3,4,2)));
        rowS(b,2,"36","9","0","0","0","20","1","0");
        RationalMatrix l=get(DAOModuleFlow.asynchronousCascadeConfluence(M,q(0,4,5,5,5,5,1,2,1,2)));
        rowS(l,0,"0","4","21","1","1","1","1","1");     // local trigger: unique terminal state
        RationalMatrix n=get(DAOModuleFlow.asynchronousCascadeConfluence(M,q(1,4,5,5,5,5,1,2,1,2)));
        rowS(n,0,"1","4","7","2","0","1","1","1");      // neighbour quench: order dependent
        rejects(() -> get(DAOModuleFlow.asynchronousCascadeConfluence(M,q(0,3,5,3,5,1,1,1))));
    }
    @Test public void t1127t1128RvmEquationsAndBranches(){
        RationalMatrix e=get(DAOModuleFlow.rvmCanonicalEquations(M,q(i(0),r(1,100),r(7,10),i(0))));
        rowS(e,0,"4","2","2","1","4","4","4","1");
        rowS(e,1,"21/20","-297/200","0","1","1","99/100","297/100","0");
        rowS(e,2,"297/100","100/99","1","3","303/100","1","1","591/100");
        RationalMatrix b=get(DAOModuleFlow.rvmVacuumBranches(M,q(i(0),i(0),r(3,16),i(1))));
        rowS(b,0,"1/4","2","1/4","3/4","1","1","-1","1");
        rowS(b,1,"1","1","1","3/16","1","1","1","3/16");
        RationalMatrix g=get(DAOModuleFlow.rvmVacuumBranches(M,q(i(0),r(1,100),r(1,10),r(1,100))));
        rowS(g,0,"9761/10000","2","0","0","0","1","-1","1");
        rejects(() -> get(DAOModuleFlow.rvmCanonicalEquations(M,q(i(0),i(1),i(0),i(0)))));
    }
    @Test public void t1129t1130t1139RvmAlphaCouplingHiggs(){
        RationalMatrix a=get(DAOModuleFlow.rvmAlphaRatio(M,q(i(1),r(1,100),r(7,10),i(0),i(1))));
        rowS(a,0,"1","4152612863/125000000","213/100","4152612863/266250000","1","1","1","0");
        RationalMatrix k=get(DAOModuleFlow.rvmCompactificationCoupling(M,q(4)));
        rowS(k,0,"5","1/12","-2","1/3","1","1","2","2");
        rowS(k,1,"1","1","1","1");
        RationalMatrix h=get(DAOModuleFlow.rvmHiggsCoupling(M,q(2,2,1,32,4)));
        rowS(h,0,"4","1","1","1","32/3","1","1","1");
        rejects(() -> get(DAOModuleFlow.rvmHiggsCoupling(M,q(2,2,0,32,4))));
    }
    @Test public void t1132t1134FibreClassificationAndIndex(){
        RationalMatrix c=get(DAOModuleFlow.fibreClassification(M,q(12)));
        rowS(c,0,"0","1","1","0","2","2","1","1");
        rowS(c,1,"1","1","0","1","1","2","0","1");
        rowS(c,2,"2","1","4","2","1","1","1","0");
        RationalMatrix a=get(DAOModuleFlow.fibreDiracIndex(M,q(1,10,0,0,0)));
        rowS(a,0,"11","10","1","0","1","1","1","0");
        rowS(a,2,"1","-1","0","0","0","1","1","1");
        RationalMatrix o=get(DAOModuleFlow.fibreDiracIndex(M,q(1,10,1,1,0)));
        rowS(o,0,"9","10","0","1","-1","1","1","0");
        RationalMatrix s=get(DAOModuleFlow.fibreDiracIndex(M,q(0,10,0,0,1)));
        rowS(s,0,"10","10","0","0","0","1","1","1");
        rowS(s,1,"1","3","5","7","0","0","1","0");
        rejects(() -> get(DAOModuleFlow.fibreDiracIndex(M,q(0,10,1,0,0))));
    }
    @Test public void t1133t1135t1141CliffordReductionAndChirality(){
        RationalMatrix c5=get(DAOModuleFlow.cliffordDimensionalReduction(M,q(5)));
        rowS(c5,0,"5","4","1","1","1","0","2","0");
        rowS(c5,1,"4","4","0","1","2","1","1","1");
        RationalMatrix c6=get(DAOModuleFlow.cliffordDimensionalReduction(M,q(6)));
        rowS(c6,0,"6","8","1","-1","0","1","1","4");
        rowS(c6,1,"5","4","1","0","0","0","0","0");
        RationalMatrix f=get(DAOModuleFlow.chiralityInheritance(M,q(5,1,0,1,1,2)));
        rowS(f,0,"5","4","4","2","1","1","-2","1");
        RationalMatrix p=get(DAOModuleFlow.chiralityInheritance(M,q(5,1,0,1,1,0)));
        rowS(p,0,"5","4","4","4","1","1","0","0");      // circle: vector-like
        RationalMatrix bb=get(DAOModuleFlow.chiralityInheritance(M,q(6,1,0,1,2,2,2)));
        rowS(bb,0,"6","4","8","0","0","1","0","0");     // two type-B folds anticommute: no zero mode
        RationalMatrix ab=get(DAOModuleFlow.chiralityInheritance(M,q(6,1,0,1,2,4,2)));
        rowS(ab,0,"6","4","8","2","1","1","2","1");
        RationalMatrix w=get(DAOModuleFlow.chiralityInheritance(M,q(6,1,1,1,2,4,2)));
        rowS(w,1,"1","6","4","0","1","0","0","0");      // Weyl parent cannot be folded
        RationalMatrix cb=get(DAOModuleFlow.chiralityInheritance(M,q(6,1,0,1,2,0,2)));
        rowS(cb,0,"6","4","8","4","1","1","0","0");     // circle then parent-frame fold: the two 5D irreps cancel
        RationalMatrix ef=get(DAOModuleFlow.chiralityInheritance(M,q(7,1,0,1,3,0,0,6)));
        rowS(ef,0,"7","4","8","4","1","1","4","1");     // two circles then effective-frame fold: chiral
        RationalMatrix sw=get(DAOModuleFlow.compactificationChiralitySweep(M,q(8)));
        rowS(sw,0,"5","6","5","4","2","8","6","2");
        rowS(sw,1,"6","108","19","8","2","192","30","4");
        rowS(sw,2,"7","216","13","0","0","512","34","4");
        rowS(sw,3,"8","3888","67","0","0","12288","190","8");
        rowS(sw,4,"1","1","1","1","1","1","8","13000");
        rejects(() -> get(DAOModuleFlow.chiralityInheritance(M,q(5,1,1,1,1,2))));
        rejects(() -> get(DAOModuleFlow.compactificationChiralitySweep(M,q(12))));
    }
    @Test public void t1136FoldOrientation(){
        RationalMatrix f=get(DAOModuleFlow.foldOrientationDerivation(M,q(5)));
        rowS(f,0,"16","1","-2","2","1","1","1","0");
        rowS(f,1,"-1","1","0","2","1","-2","1","0");
        RationalMatrix g=get(DAOModuleFlow.foldOrientationDerivation(M,q(7)));
        rowS(g,0,"16","1","*","4","1","1","1","0");
        rejects(() -> get(DAOModuleFlow.foldOrientationDerivation(M,q(6))));
    }
    @Test public void t1137NonlocalFoldTransport(){
        RationalMatrix t=get(DAOModuleFlow.foldNonlocalTransport(M,q(A34)));
        rowS(t,0,"0","40","9","6","1","1","45","0");
        rowS(t,1,"1","80","18","12","1","1","95","0");
        rowS(t,2,"2","60","14","11","1","1","72","0");
        rowS(t,3,"3","120","28","22","1","1","152","0");
        rowS(t,4,"13","13","13","1","1","1","9","1");
        rejects(() -> get(DAOModuleFlow.foldNonlocalTransport(M,q(i(0)))));
    }
    @Test public void t1138t1140t1145VacuumMatterAnomaly(){
        RationalMatrix s=get(DAOModuleFlow.rvmSBreakingTest(M,q(F5,A34)));
        rowS(s,0,"1","1","1","32","32","1","1","0");
        rowS(s,1,"10/3","10/3","2","1","1","1","1","0");
        RationalMatrix m1=get(DAOModuleFlow.compactificationChiralMatter(M,q(F5,A34,i(1),i(1))));
        rowS(m1,0,"1","1","0","4","3","2","1","1");
        rowS(m1,1,"1","1","-1","-1","-1","-1","1","1");
        rowS(m1,2,"1","1","2","4","1","0","0","0");
        RationalMatrix m0=get(DAOModuleFlow.compactificationChiralMatter(M,q(F5,A34,i(0),i(1))));
        rowS(m0,0,"0","1","4","4","3","1","1","0");     // fibre-only lift: pure colour anomaly
        rowS(m0,2,"1","0","6","0","1","0","0","0");
        RationalMatrix a=get(DAOModuleFlow.compactificationAnomalyInflow(M,q(F5,A34)));
        rowS(a,0,"13","9","1","1","0","0","1","91");
        rowS(a,1,"1/2","1","1","1","2","0","1","0");
        rejects(() -> get(DAOModuleFlow.compactificationChiralMatter(M,q(F5,A34,i(2),i(1)))));
    }
    @Test public void t1142t1143t1144FibreSpectralData(){
        RationalMatrix y=get(DAOModuleFlow.fibreYukawaOverlaps(M,q(10,2,1,1,1,1,1)));
        rowS(y,0,"10","2","1","1/11","1","1","1","0");
        RationalMatrix k=get(DAOModuleFlow.fibreYukawaOverlaps(M,q(i(10),i(2),r(1,2),r(3,2),r(1,2),r(3,2),i(1))));
        rowS(k,0,"10","2","0","1/11","0","0","16585265315609/30505766281","1");
        RationalMatrix d=get(DAOModuleFlow.fibreContinuumDiracScale(M,q(100)));
        rowS(d,0,"100","200","78150790775/78935480814","100/101","26048163175/130256569","1","1","0");
        rowS(d,1,"700","-1/4","1/4","1","1");
        RationalMatrix h=get(DAOModuleFlow.fibreHeatKernelCoefficients(M,q(F5,A34,i(0),r(1,10))));
        rowS(h,0,"2","2","10/3","0","2","-2","3/8","33/80");
        rowS(h,1,"1","0","1","-1/3","1","0","0","0");
        RationalMatrix t=get(DAOModuleFlow.fibreHeatKernelCoefficients(M,q(F5,A34,i(2),r(1,10))));
        rowS(t,0,"2","2","2","0","2","-2","1/2","11/20");
        rejects(() -> get(DAOModuleFlow.fibreYukawaOverlaps(M,q(10,2,1,1,1))));
    }
    @Test public void t1146t1147t1149IndependentCausalPaths(){
        RationalMatrix tt=get(DAOModuleFlow.twoTierCompactificationParity(M,q(1)));
        rowS(tt,0,"32","2","1","2","1","1","1","0");
        RationalMatrix b=get(DAOModuleFlow.cstBdSymbolicClosedForm(M,q(1,1,30)));
        rowS(b,0,"1","1","4","20","0","1/2","1/2","1");
        rowS(b,1,"1","1","1","1","340991286612143/1119127534925400","1","1","0");
        RationalMatrix c=get(DAOModuleFlow.cstBdSymbolicClosedForm(M,q(2,3,30)));
        rowS(c,0,"2","3","6","28","0","1/2","1/2","1");
        RationalMatrix z=get(DAOModuleFlow.cstBdSymbolicClosedForm(M,q(0,2,20)));
        rowS(z,0,"0","2","5","24","0","0","0","1");
        RationalMatrix ch=get(DAOModuleFlow.cstRadicalQuotient(M,q(0,1,2,3,4,5,6,7,8)));
        rowS(ch,0,"9","45","8","1","30","0","7/12","15");
        rowS(ch,1,"21","1","1","1");
        RationalMatrix x=get(DAOModuleFlow.cstRadicalQuotient(M,q(3,0,4,1,5,2,7,6)));
        rowS(x,0,"8","29","10","1","29","0","1","0");
        rejects(() -> get(DAOModuleFlow.cstBdSymbolicClosedForm(M,q(1,1,3))));
        rejects(() -> get(DAOModuleFlow.cstRadicalQuotient(M,q(0,0,1))));
    }
    @Test public void t1148t1150CfsTailAndCarrier(){
        RationalMatrix t=get(DAOModuleFlow.cfsGammaTailCover(M,q(3)));
        rowS(t,0,"4","1","999/1000","135","1","9607581/10000000","2586507/2500000","1");
        rowS(t,1,"99/100","725/729","54","64","*","35861/933120000","1","16");
        rowS(t,4,"9785/9801","999/1000","135","32","*","1679929/384238404000","1","729/40");
        for(int k=1;k<=4;k++) assertTrue(t.get(k,4).signum()<0);
        RationalMatrix c=get(DAOModuleFlow.cfsHierarchyCarrierConstraint(M,q(r(10346028,10000000),i(1),i(4),i(4))));
        rowS(c,4,"4","4","2586507/10000000","2586507/5000000","1/4","1","1","0");
        rowS(c,5,"1","1","1","1","1","4","0","0");
        rejects(() -> get(DAOModuleFlow.cfsGammaTailCover(M,q(5))));
        rejects(() -> get(DAOModuleFlow.cfsHierarchyCarrierConstraint(M,q(i(0),i(1),i(4),i(4)))));
    }
}
