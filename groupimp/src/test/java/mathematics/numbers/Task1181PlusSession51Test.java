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

/** Session 51 (T1181-T1210): crystallography x RVM x recursive one-dimension-at-a-time compactification. Slice automorphisms, equivariant refinement and
 * order parameters, the crystallographic restriction, integral point / space / Pin groups, crystal equivariant indices, defect fibres, the KK chain of radions,
 * the trigger under KK reduction, crystal-modified cascades, Casimir shapes, BV antifield cohomology and the independent paths P2-P6.
 * All through the registered typed flows. No SM datum is an input. */
public class Task1181PlusSession51Test {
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

    @Test public void t1181t1183AuditTransitionsTrigger(){
        RationalMatrix a=get(DAOModuleFlow.session51AuditDependencyGraph(M,q(5,4)));
        rowS(a,0,"30","43","6","1","1","1","1","1");          // acyclic graph; Session 50 constant flag confirmed; Session 48 "even subgroup" finding
        rowS(a,1,"4","2","1");
        RationalMatrix ab=get(DAOModuleFlow.oneDimensionalTransitionFlags(M,q(7,3, 0,0,0, 0,0,0, 0,0,0)));
        rowS(ab,0,"7","3","6","6","1","1","6","1");
        RationalMatrix he=get(DAOModuleFlow.oneDimensionalTransitionFlags(M,q(7,3, 0,0,1, 0,0,0, 0,0,0)));
        rowS(he,0,"7","3","2","6","1","1","2","0");           // Heisenberg: the central direction must go first
        rowS(he,1,"1","3","7","6","5","1","6","1");
        RationalMatrix so=get(DAOModuleFlow.oneDimensionalTransitionFlags(M,q(7,3, 0,0,1, 0,-1,0, 1,0,0)));
        rowS(so,0,"7","3","0","6","1","0","0","0");           // so(3): no one-dimension-at-a-time order compatible with the symmetry
        rejects(() -> get(DAOModuleFlow.oneDimensionalTransitionFlags(M,q(5,3, 0,0,0, 0,0,0, 0,0,0))));
        rejects(() -> get(DAOModuleFlow.oneDimensionalTransitionFlags(M,q(7,3, 1,0,0, 0,0,1, 0,1,0))));
        RationalMatrix t=get(DAOModuleFlow.triggerKKInvariance(M,q(6,1,1,4,2,3, 0,0,0)));
        rowS(t,0,"6","1","1","1","1","3","1","1");            // saturated parent, dS = 0: every child saturated (immediate cascade)
        for(int j=1;j<=3;j++) assertEquals(Rational.ONE,t.get(j,6));
        RationalMatrix u=get(DAOModuleFlow.triggerKKInvariance(M,q(i(6),i(1),i(1),i(4),i(2),i(2),r(1,10),i(0))));
        rowS(u,0,"6","1","1","1","1","2","9/10","1");
        rowS(u,1,"1","5","1/2","2","9/10","9/10","0","0");
        rejects(() -> get(DAOModuleFlow.triggerKKInvariance(M,q(6,1,1,4,2,4, 0,0,0,0))));
    }
    @Test public void t1184t1188RvmTransitions(){
        RationalMatrix a=get(DAOModuleFlow.rvmTransitionVariableMap(M,q(i(5),i(1),r(1,10),r(1,100),i(2),i(1),i(0),i(3),i(0))));
        rowS(a,0,"5","3","1/2","1/5","1","3","3","0");
        rowS(a,1,"1/100","1","1/50","0","1","1","1","0");
        RationalMatrix b=get(DAOModuleFlow.rvmTransitionVariableMap(M,q(i(5),i(1),r(1,10),r(1,100),i(2),i(1),r(1,2),i(3),i(0))));
        rowS(b,0,"5","3","1/2","1/5","1","9/2","3","3/2"); // an evolving fibre leaves the constraint mismatch n H Hf and the exchange J = Hf (1 + w) rho
        rowS(b,1,"1/100","1","1/50","3/2","1","1","1","0");
        rejects(() -> get(DAOModuleFlow.rvmTransitionVariableMap(M,q(i(3),i(1),i(0),i(0),i(1),i(1),i(0),i(1),i(0)))));
        rowS(get(DAOModuleFlow.rvmKKChainMatching(M,q(5,1))),0,"5","1","4","1","1","3/2","1","-1");
        RationalMatrix k=get(DAOModuleFlow.rvmKKChainMatching(M,q(10,6)));
        rowS(k,0,"10","6","4","1","1","4","1","-1");
        rowS(k,2,"1","10","8/7","1/7","3/2","1");
        for(int D=4;D<=16;D++) for(int kk=1;kk<=D-3;kk++){ RationalMatrix x=get(DAOModuleFlow.rvmKKChainMatching(M,q(D,kk))); assertEquals(Rational.ONE,x.get(0,3)); assertEquals(Rational.ONE,x.get(0,6)); assertEquals(r(-2,D-kk-2),x.get(0,7)); }
        rejects(() -> get(DAOModuleFlow.rvmKKChainMatching(M,q(5,3))));
        // OP11 interface on synthetic data generated at (Om, nu) = (0.3, 0.01)
        int n=12; List<Rational> in=new ArrayList<>(); in.add(r(28,100)); in.add(i(0)); in.add(i(n));
        for(int j=0;j<n;j++){ double z=0.1+0.2*j, X=Math.pow(1+z,3), E=Math.sqrt(1-0.3/0.99+0.3/0.99*Math.pow(X,0.99)); in.add(r(Math.round(z*1000),1000)); in.add(dec(E)); }
        for(int x=0;x<n;x++) for(int y=0;y<n;y++) in.add(x==y?r(1,10000):(Math.abs(x-y)==1?r(1,50000):i(0)));
        in.add(i(50));
        RationalMatrix f=get(DAOModuleFlow.op11RefitInterface(M,q(in.toArray(new Rational[0]))));
        assertEquals(0.3,d(f.get(0,1)),1e-9); assertEquals(0.01,d(f.get(0,2)),1e-9); rowS(f,0,"12","*","*","*","10","1","*","1"); rowS(f,1,"*","*","*","*","*","*","0","1");
        List<Rational> bad=new ArrayList<>(in); bad.set(3+2*n,i(-1)); rejects(() -> get(DAOModuleFlow.op11RefitInterface(M,q(bad.toArray(new Rational[0])))));
        RationalMatrix s=get(DAOModuleFlow.cdtIntrinsicScale(M,q(3,5,5)));
        rowS(s,0,"3","5","*","*","*","*","0","168");          // a S^3 slice needs N >= 168 tetrahedra before a < R
        assertTrue(d(s.get(1,0))>10.39&&d(s.get(1,1))<10.40);
        assertTrue(d(s.get(1,4))>0.437&&d(s.get(1,5))<0.438&&d(s.get(1,2))>0.310&&d(s.get(1,3))<0.311);
        rowS(s,1,"*","*","*","*","*","*","0","1");
        RationalMatrix s2=get(DAOModuleFlow.cdtIntrinsicScale(M,q(3,600,120)));
        rowS(s2,0,"3","600","*","*","*","*","1","168"); rowS(s2,1,"*","*","*","*","*","*","1","1");
        assertEquals(i(1130),get(DAOModuleFlow.cdtIntrinsicScale(M,q(4,6,0))).get(0,7));
        assertEquals(i(30),get(DAOModuleFlow.cdtIntrinsicScale(M,q(2,20,0))).get(0,7));
        rejects(() -> get(DAOModuleFlow.cdtIntrinsicScale(M,q(1,5,5))));
        for(int dd=4;dd<=12;dd++){ RationalMatrix c=get(DAOModuleFlow.radionQuantumClassification(M,q(4,2,1,dd,1,2*(dd-1),1,(long)dd*(dd-1),-1)));
            rowS(c,0,"4","1","1","1","-1","1","1","1"); }        // classical + negative Casimir: a single critical point, a maximum (NO_GO)
        rowS(get(DAOModuleFlow.radionQuantumClassification(M,q(4,2,1,5,1,8,1,20,1))),0,"4","0","0","1","1","0","1","1");
        RationalMatrix two=get(DAOModuleFlow.radionQuantumClassification(M,q(2,2,1,20,-1)));
        rowS(two,1,"1/10","18","-1","1");
        rowS(get(DAOModuleFlow.radionQuantumClassification(M,q(2,2,-1,20,1))),0,"2","1","1","-1","1","2","0","1");  // a minimum needs a negative classical term
        rejects(() -> get(DAOModuleFlow.radionQuantumClassification(M,q(2,2,1,2,1))));
    }
    @Test public void t1189t1193SliceSymmetry(){
        RationalMatrix a=get(DAOModuleFlow.sliceSymmetryAudit(M,q(0)));
        rowS(a,0,"0","5","5","120","120","60","60","1");
        rowS(a,1,"6","1","2","0","1","326","120","1");
        rowS(get(DAOModuleFlow.sliceSymmetryAudit(M,q(1))),0,"1","6","8","48","48","24","24","1");
        rowS(get(DAOModuleFlow.sliceSymmetryAudit(M,q(2))),0,"2","6","9","72","72","36","36","0");   // orientation subgroup != parity subgroup (Session 48 audit finding)
        rejects(() -> get(DAOModuleFlow.sliceSymmetryAudit(M,q(3))));
        RationalMatrix c=get(DAOModuleFlow.crystallographicRestriction(M,q(3,12)));
        rowS(c,0,"3","12","5","6","1","1","0","1");            // orders 1, 2, 3, 4, 6 in rank 3
        RationalMatrix c4=get(DAOModuleFlow.crystallographicRestriction(M,q(4,30)));
        rowS(c4,0,"4","30","9","12","1","1","4","1");
        rowS(c4,4,"5","4","1","4","1","4");
        rejects(() -> get(DAOModuleFlow.crystallographicRestriction(M,q(0,12))));
        rowS(get(DAOModuleFlow.integralPointGroupAdmissibility(M,q(2,1, 1,-1,1,0, 2,-1,-1,2))),0,"2","1","6","1","1","6","6","1");
        RationalMatrix fl=get(DAOModuleFlow.integralPointGroupAdmissibility(M,q(3,2, -1,0,0,0,1,0,0,0,1, 1,0,0,0,-1,0,0,0,1, 1,0,0,0,1,0,0,0,1)));
        rowS(fl,0,"3","2","4","1","1","2","2","1"); rowS(fl,1,"1","1","1");
        Rational O=i(0),I=i(1),N=i(-1),H=r(1,2);
        RationalMatrix hw=get(DAOModuleFlow.bieberbachTorsionFree(M,q(i(3),i(2), I,O,O,O,N,O,O,O,N, H,H,O, N,O,O,O,I,O,O,O,N, O,H,H)));
        rowS(hw,0,"3","2","4","4","1","1","0","1");            // Hantzsche-Wendt: torsion-free, holonomy Z_2^2
        rowS(hw,1,"2","1","1");
        rowS(get(DAOModuleFlow.bieberbachTorsionFree(M,q(i(2),i(1), N,O,O,N, O,O))),0,"2","1","2","2","1","0");   // a rotation with a fixed point: torsion
        RationalMatrix cs=get(DAOModuleFlow.sliceAutomorphismCensus(M,q(3,0,0)));
        rowS(cs,0,"3","8","24","16","384","192","17","2169");
        rowS(get(DAOModuleFlow.sliceAutomorphismCensus(M,q(5,0,0))),0,"5","10","30","20","120","60","21","926");
        rowS(get(DAOModuleFlow.sliceAutomorphismCensus(M,q(4,0,0))),0,"4","9","28","19","24","12");
        rowS(get(DAOModuleFlow.sliceAutomorphismCensus(M,q(7,3,4))),0,"7","7","19","12","48","24");
        rowS(get(DAOModuleFlow.sliceAutomorphismCensus(M,q(7,5,5))),0,"7","10","35","25","200","100");
        RationalMatrix r00=get(DAOModuleFlow.refinementEquivariantRepresentation(M,q(0,0)));
        rowS(r00,0,"0","0","120","24","48","1","1","3");       // a single stellar move breaks S_5 to S_4
        RationalMatrix r01=get(DAOModuleFlow.refinementEquivariantRepresentation(M,q(0,1)));
        rowS(r01,0,"0","1","120","120","120","1","1","0");     // the symmetric (all-stellar) refinement preserves the group
        rowS(r01,2,"2","2","4","2","4","1","1","0");
        rowS(get(DAOModuleFlow.refinementEquivariantRepresentation(M,q(8,3))),0,"8","3","12","4","8","0","0","4");
        rejects(() -> get(DAOModuleFlow.refinementEquivariantRepresentation(M,q(7,0))));
        RationalMatrix o=get(DAOModuleFlow.sliceOrderParameterInvariants(M,q(0,0,0)));
        rowS(o,0,"0","120","21","1","20","10","1","9");        // every symmetry-breaking quadratic component is forced to zero
        rowS(o,1,"1","2","1","1","1","60","0","0");
        RationalMatrix o3=get(DAOModuleFlow.sliceOrderParameterInvariants(M,q(3,0,0)));
        assertEquals(Rational.ZERO,o3.get(1,0));
    }
    @Test public void t1194t1197FoldCouplingDiracPinIndex(){
        RationalMatrix f=get(DAOModuleFlow.orderParameterFoldCoupling(M,q(i(1),i(1),i(1),i(-2),i(0),i(0))));
        rowS(f,0,"-1","3","1/2","-1/4","1","-2","4","0");      // the crystal shifts the transition but leaves +/- phi degenerate
        rowS(f,1,"0","120","60","1","1","1");
        rejects(() -> get(DAOModuleFlow.orderParameterFoldCoupling(M,q(i(1),i(1),i(1),i(-2),i(1),i(0)))));
        rejects(() -> get(DAOModuleFlow.orderParameterFoldCoupling(M,q(i(1),i(0),i(1),i(-2),i(0),i(0)))));
        RationalMatrix c=get(DAOModuleFlow.rvmCrystalCovariantCoupling(M,q(i(3),i(-1),i(1),i(1),r(1,6))));
        rowS(c,0,"3","1","0","-2/3","2/9","4/9","268/27","1");
        rowS(c,1,"1","-4/3","1","2","1","1","1","0");
        rowS(get(DAOModuleFlow.rvmCrystalCovariantCoupling(M,q(i(2),i(-1),i(1),i(1),i(0)))),0,"2","1","1","-1/2","0","1/4","4","0");
        rowS(get(DAOModuleFlow.rvmCrystalCovariantCoupling(M,q(i(4),i(-1),i(1),i(1),i(0)))),0,"4","2","0");
        RationalMatrix pd=get(DAOModuleFlow.productDiracPythagorean(M,q(i(2),i(3),F5,A34)));
        rowS(pd,0,"2","3","1","1","1","1","1","2");
        rowS(pd,1,"4","1","2","4","4","2","1","1");            // Z = Q(sqrt -3) + Q(sqrt -3): 4 involutions, 2 under hypothesis H
        rowS(pd,2,"2","-48","1","1");
        rejects(() -> get(DAOModuleFlow.productDiracPythagorean(M,q(i(0),i(3),F5,A34))));
        rowS(get(DAOModuleFlow.pinLiftClassification(M,q(3,0,2,1,2))),0,"3","0","2","1","0","0","2","0");
        rowS(get(DAOModuleFlow.pinLiftClassification(M,q(4,0,1,15))),0,"4","0","1","1","1","2","0","1");
        rejects(() -> get(DAOModuleFlow.pinLiftClassification(M,q(3,0,2,1,1))));
        RationalMatrix e=get(DAOModuleFlow.crystalEquivariantIndex(M,q(4,15,1,1,1,1)));
        rowS(e,0,"4","4","1","-4","0","-4","0","1");           // zero-mode trace = fixed-point formula
        rowS(e,1,"4","0","-2","1","1","1","16","1");
        rowS(get(DAOModuleFlow.crystalEquivariantIndex(M,q(4,15,1,1,1,-1))),1,"0","0","0","0","1","1","16","1");
        rowS(get(DAOModuleFlow.crystalEquivariantIndex(M,q(2,3,1,1))),0,"2","2","-1");
        rejects(() -> get(DAOModuleFlow.crystalEquivariantIndex(M,q(3,7,1,1,1))));
    }
    @Test public void t1198t1202DefectFibres(){
        rowS(get(DAOModuleFlow.defectKahlerDiracIndex(M,q(0,0,0))),1,"2","12","1","6","0","0","1","1");
        rowS(get(DAOModuleFlow.defectKahlerDiracIndex(M,q(1,0,0))),1,"2","12","1","12","12","0","1","1");
        RationalMatrix t=get(DAOModuleFlow.defectKahlerDiracIndex(M,q(3,4,4)));
        rowS(t,0,"3","16","48","32","1","2","1","0");
        rowS(t,1,"0","0","1","4","2","2","1","1");            // a dislocation dipole: four disclinations, index unchanged
        rejects(() -> get(DAOModuleFlow.defectKahlerDiracIndex(M,q(2,2,4))));
        RationalMatrix c=get(DAOModuleFlow.flagCompatibleHolonomyCensus(M,q(6,0)));
        rowS(c,3,"4","67","6","1","2","5","0","0");
        rowS(c,5,"6","2825","73","0","0","1","0","0");
        rowS(c,6,"1","1","6","0");                              // no flag-compatible group yields a net chiral count 3
        rejects(() -> get(DAOModuleFlow.flagCompatibleHolonomyCensus(M,q(7,0))));
        RationalMatrix y0=get(DAOModuleFlow.defectYukawaOverlap(M,q(3,3,0)));
        rowS(y0,0,"3","3","0","2","*","*","1","0");
        RationalMatrix y1=get(DAOModuleFlow.defectYukawaOverlap(M,q(4,4,1)));
        rowS(y1,0,"4","4","1","2","*","*","0","1");
        rowS(y1,1,"*","1/24","*","1","15");
        assertTrue(d(y1.get(1,2))>1.45&&d(y1.get(1,2))<1.46);
        RationalMatrix sp=get(DAOModuleFlow.sliceSpectralGeometry(M,q(3,0,0)));
        rowS(sp,0,"3","8","24","*","*","*","*","*"); assertTrue(d(sp.get(0,3))<6&&d(sp.get(0,4))>6&&d(sp.get(0,5))<4&&d(sp.get(0,6))>4);
        RationalMatrix sj=get(DAOModuleFlow.sliceSpectralGeometry(M,q(7,4,4)));
        for(int j=3;j<8;j++) assertEquals(sp.get(0,j),sj.get(0,j));          // C_4 * C_4 is the 16-cell
        RationalMatrix k=get(DAOModuleFlow.discreteFoldKKTransition(M,q(5,1,4,1)));
        rowS(k,0,"5","1","1","1","1","-1","2","1");
        rowS(k,1,"4","1","1","2","1","1","1","1");
        rowS(get(DAOModuleFlow.discreteFoldKKTransition(M,q(6,-1,4,1))),0,"6","-1","0","0","0","0","0","0");
        rejects(() -> get(DAOModuleFlow.discreteFoldKKTransition(M,q(5,2,4,1))));
    }
    @Test public void t1203t1206CascadeCasimirBvIntegration(){
        RationalMatrix l0=get(DAOModuleFlow.crystalTriggerCascade(M,q(0,0,6,4,1)));
        rowS(l0,0,"0","0","5","0","39","1","1","1");          // local rule: confluent
        rowS(get(DAOModuleFlow.crystalTriggerCascade(M,q(0,1,6,4,1))),0,"0","1","5","0","6","5","0","0");   // quench: not confluent
        rowS(get(DAOModuleFlow.crystalTriggerCascade(M,q(2,2,6,4,1))),0,"2","2","9","0","713","1","1","1");
        RationalMatrix o3=get(DAOModuleFlow.crystalTriggerCascade(M,q(2,3,6,4,1)));
        rowS(o3,0,"2","3","9","0","832","33","0","0");         // order propagation breaks confluence
        rowS(get(DAOModuleFlow.crystalTriggerCascade(M,q(1,2,6,4,1))),0,"1","2","8","8","32","1","1","1");
        rejects(() -> get(DAOModuleFlow.crystalTriggerCascade(M,q(3,0,6,4,1))));
        RationalMatrix cz=get(DAOModuleFlow.crystalFibreCasimir(M,q(5)));
        rowS(cz,0,"5","*","*","*","*","1","1","1"); rowS(cz,1,"1","1");
        assertTrue(d(cz.get(0,2))<d(cz.get(0,1))&&d(cz.get(0,1))<d(cz.get(0,3)));
        rejects(() -> get(DAOModuleFlow.crystalFibreCasimir(M,q(2))));
        RationalMatrix bv=get(DAOModuleFlow.bvAntifieldJetCohomology(M,q(2,1,2,1)));
        rowS(bv,0,"2","1","2","1","14","1","1","1");          // Schwinger class C F_12 survives with antifields
        rowS(bv,1,"1","1","11","10","1","14");
        RationalMatrix l=get(DAOModuleFlow.bvAntifieldJetCohomology(M,q(2,1,4,0)));
        rowS(l,0,"2","1","4","0","59","0","1","0");           // the free Lagrangian class dies once antifields are included
        rowS(get(DAOModuleFlow.bvAntifieldJetCohomology(M,q(2,2,2,1))),0,"2","2","2","1","58","3","3","3");
        rejects(() -> get(DAOModuleFlow.bvAntifieldJetCohomology(M,q(5,1,2,1))));
        RationalMatrix p=get(DAOModuleFlow.p1IntegrationCertificate(M,q(F5,A34)));
        rowS(p,0,"1","4","0","2","0","*","1","0");             // 0 P1 gates closed
        rowS(p,1,"1","2","1","1","1");
    }
    static List<Rational> bracketInput(String lp) {
        List<Rational> in=new ArrayList<>(); in.add(Rational.ONE); in.add(r(1,3)); List<String> rows=new ArrayList<>();
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1181PlusSession51Test.class.getResourceAsStream("/mathematics/session46_cfs_upper_witness.txt"),StandardCharsets.UTF_8))) { String l; while((l=b.readLine())!=null) if(!l.startsWith("#")&&!l.trim().isEmpty()) rows.add(l.trim()); } catch(java.io.IOException e) { throw new RuntimeException(e); }
        in.add(Rational.of(rows.size())); for(String l:rows) for(String t:l.split(" ")) in.add(p(t));
        try(BufferedReader b=new BufferedReader(new InputStreamReader(Task1181PlusSession51Test.class.getResourceAsStream(lp),StandardCharsets.UTF_8))) { b.readLine(); String[] g=b.readLine().trim().split(" "); in.add(Rational.of(g.length-1)); for(String t:g) in.add(p(t)); } catch(java.io.IOException e) { throw new RuntimeException(e); }
        return in;
    }
    @Test public void t1207t1210IndependentPaths(){
        rowS(get(DAOModuleFlow.bdLayerCoefficients(M,q(2))),1,"1","-2","1","0");
        rowS(get(DAOModuleFlow.bdLayerCoefficients(M,q(4))),1,"1","-9","16","-8","0");
        RationalMatrix b6=get(DAOModuleFlow.bdLayerCoefficients(M,q(6)));
        rowS(b6,0,"6","5","1","1","1","1","1","0"); rowS(b6,1,"1","-34","141","-189","81");
        rejects(() -> get(DAOModuleFlow.bdLayerCoefficients(M,q(5))));
        rowS(get(DAOModuleFlow.cstSprinklingAutomorphisms(M,q(3,0,4,1,6,2,5,7))),0,"8","21","10","1","1","5","1","0");
        rowS(get(DAOModuleFlow.cstSprinklingAutomorphisms(M,q(1,0,3,2))),0,"4","4","4","4","0","2","0","0");
        for(int k=1;k<=3;k++){ RationalMatrix g=get(DAOModuleFlow.twoTierRelativeGrading(M,q(k))); rowS(g,0,String.valueOf(k),String.valueOf(2*(k*k+(4-k)*(4-k))),"4","1","4","1","1",String.valueOf(4*k*(4-k))); }
        rejects(() -> get(DAOModuleFlow.twoTierRelativeGrading(M,q(4))));
        rowS(get(DAOModuleFlow.cstIncidencePatchCapacity(M,q(0,1,2,3,4))),0,"5","10","5","5","1","30","14","1");   // chain of 5: no faithful M_4(C) patch (NO_GO)
        rowS(get(DAOModuleFlow.cstIncidencePatchCapacity(M,q(0,1,2,3))),0,"4","6","4","4","0","15","10","1");
        RationalMatrix O=null;
        Rational Z=Rational.ZERO,I=Rational.ONE; List<Rational> in=new ArrayList<>(java.util.Arrays.asList(i(4),i(3),I,r(1,3),r(9607581,10000000),i(4)));
        Rational[][] ap={{I,Z,Z},{r(3,5),r(4,5),Z}}, bp={{Z,Z,I},{Z,r(3,5),r(4,5)}};
        for(Rational[] v:ap){ in.addAll(java.util.Arrays.asList(v)); in.addAll(java.util.Arrays.asList(v[1],v[0].negate(),v[2])); in.add(r(1,4)); }
        for(Rational[] v:bp){ in.addAll(java.util.Arrays.asList(v)); in.addAll(java.util.Arrays.asList(v)); in.add(r(1,4)); }
        RationalMatrix c=get(DAOModuleFlow.cfsTwoTierNormalisedCoupling(M,q(in.toArray(new Rational[0]))));
        rowS(c,0,"128/15","64/15","64/15","0","1","9607581/5000000","1","1");
        rowS(c,1,"2","1","3","1","3","4","0","0");
        rejects(() -> get(DAOModuleFlow.cfsTwoTierNormalisedCoupling(M,q(i(1),i(3),I,r(1,3)))));
    }
    @Test public void t1208CfsLowerBoundImproved(){
        // Delsarte-Yudin LP at degree 30 (saturating near 0.9607660): certified exactly by the Session 46 bracket op
        RationalMatrix g=get(DAOModuleFlow.cfsPolarisationGlobalBracket(M,q(bracketInput("/mathematics/session51_cfs_lp_witness_d30.txt").toArray(new Rational[0]))));
        rowS(g,1,"759347354/790356377","1","1");
        assertTrue(g.get(1,0).compareTo(r(9607581,10000000))>0);   // improves the Session 46-50 lower bound 0.9607581
        assertTrue(g.get(1,0).compareTo(r(10346028,10000000))<0);  // bracket not closed
        assertEquals(i(30),g.get(0,7));
    }
}
