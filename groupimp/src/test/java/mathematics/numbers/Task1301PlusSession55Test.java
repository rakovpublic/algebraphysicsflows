package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 55 (T1301-T1330): Hyperspherical Space Postulate. Exact regression tests for the hypersphere embedding, induced metric, extrinsic curvature, Gauss-Codazzi
 * identities and normal reversal (T1304/T1305), the nearly-flat limit (T1306), weak deformations (T1307), topology and bundles (T1308/T1320), closed FLRW and the
 * Lorentzian/Euclidean constraint distinction (T1309), RVM on a closed hypersurface (T1311), S^3 isometries and harmonics (T1315/T1318), curved internal-fibre KK reduction
 * (T1314/T1317), flux radion (T1312/T1328), the S^3 Dirac spectrum (T1319), the Hopf reduction / twisted index (T1313/T1321), the diagonal-isotropy weak premises (T1325),
 * the geometric OP20 extension (T1323/T1326) and the Higgs potential on the curved product (T1327). All operations are reached through registered typed flows of
 * {@link DAOModuleFlow}; invalid inputs are rejected. */
public class Task1301PlusSession55Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational p(String s){ String[] t=s.split("/"); return t.length==1?new Rational(new java.math.BigInteger(t[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(t[0]),new java.math.BigInteger(t[1])); }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) if(!values[j].equals("*")&&!c.get(r,j).equals(p(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int a=0;a<c.rows();a++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(a,j)).append(' ');} return b.toString();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();

    @Test public void t1304EmbeddingCurvatureGaussCodazziAndNormalReversal(){
        // S^3(5/2): Scal = 6 / R^2 = 24/25, H = 3 / R = 6/5, Gauss and Codazzi residuals exactly zero, chart-free projector cross-check
        RationalMatrix c=get(DAOModuleFlow.hypersphereEmbeddingCurvature(M,q(i(3),r(5,2),r(1,3),r(-1,2),r(2,5))));
        rowS(c,0,"3","5/2","1","*","1","6/5","1","1");
        rowS(c,1,"24/25","24/25","1","1","1","0","0","1");
        rowS(c,2,"-6/5","1","1","0","0","12/25","36/25","1");
        rowS(c,3,"3","1","6/5","1","1","1","1","0");
        rowS(c,4,"1","1","1","1","24/25","0","0","0");
        // general D: Scal = D (D - 1) / R^2 at several chart points
        for(int D=2;D<=4;D++) for(long a=1;a<=3;a++) { Rational[] in=new Rational[2+D]; in[0]=i(D); in[1]=r(a+1,a); for(int k=0;k<D;k++) in[2+k]=r(k-1,a+2);
            RationalMatrix e=get(DAOModuleFlow.hypersphereEmbeddingCurvature(M,q(in))); Rational R=r(a+1,a);
            assertEquals(i(D*(D-1)).divide(R.multiply(R)),e.get(1,0)); rowS(e,1,"*","*","1","1","1","0","0","1"); rowS(e,2,"*","1","1","0","0"); assertEquals(i(D).divide(R),e.get(3,2)); }
        rejects(() -> get(DAOModuleFlow.hypersphereEmbeddingCurvature(M,q(i(3),i(0),i(0),i(0),i(0)))));
        rejects(() -> get(DAOModuleFlow.hypersphereEmbeddingCurvature(M,q(i(5),i(1),i(0),i(0),i(0),i(0),i(0)))));
        rejects(() -> get(DAOModuleFlow.hypersphereEmbeddingCurvature(M,q(i(3),i(1),i(0),i(0)))));
    }
    @Test public void t1306FlatLimit(){
        RationalMatrix c=get(DAOModuleFlow.hypersphereFlatLimit(M,q(i(3),i(4))));
        rowS(c,0,"1","-1/3","2/45","-1/315","2/14175");
        rowS(c,1,"1","-1/5","2/105","-1/945","2/51975");
        rowS(c,2,"1","-1/6","1/120","-1/5040","1/362880");
        rowS(c,3,"-1/5","-1/5","1","-1/3","1","1","1","0");
        rowS(c,4,"0","3","8","15","24"); rowS(c,5,"1","4","9","16","25"); rowS(c,7,"3/2","5/2","7/2","9/2","11/2");
        for(int D=2;D<=7;D++) { RationalMatrix e=get(DAOModuleFlow.hypersphereFlatLimit(M,q(i(D),i(3)))); assertEquals(Rational.ONE,e.get(3,2)); assertEquals(Rational.ONE,e.get(3,4)); assertEquals(i(1),e.get(3,5)); }
        rejects(() -> get(DAOModuleFlow.hypersphereFlatLimit(M,q(i(3),i(9)))));
        rejects(() -> get(DAOModuleFlow.hypersphereFlatLimit(M,q(i(3)))));
    }
    @Test public void t1307WeakDeformations(){
        Rational[] u={r(1,3),r(-1,2),r(1,5)};
        RationalMatrix c0=get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(3),i(2),i(0),u[0],u[1],u[2])));
        rowS(c0,0,"3/2","-3","9/2","1","-3","1","0","0"); rowS(c0,1,"0","*","6","6","1","3/2","1","0"); rowS(c0,2,"-3","0","5","12","21","1","1","1");
        RationalMatrix c1=get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(3),i(2),i(1),u[0],u[1],u[2])));
        rowS(c1,0,"3/2","0","*","*","0","1","1","0"); rowS(c1,1,"0","*","*","*","1","9/2","1","1");
        RationalMatrix c2=get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(3),i(2),i(2),u[0],u[1],u[2])));
        rowS(c2,0,"3/2","*","*","*","*","1","0","0"); rowS(c2,1,"0","*","*","*","1","19/2","1","2"); assertEquals(c2.get(0,1),c2.get(0,4));
        RationalMatrix c3=get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(3),i(2),i(3),u[0],u[1],u[2])));
        rowS(c3,0,"3/2","0","0","0","0","1","1","1"); rowS(c3,1,"0","*","0","0","1","0","1","-1");
        RationalMatrix d2=get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(2),i(2),i(2),r(1,3),r(-1,2))));
        rowS(d2,0,"1/2","*","*","*","*","1"); rowS(d2,1,"0","*","*","*","1","3","1","2"); rowS(d2,2,"-2","0","4","10","18","1","1","1");
        rejects(() -> get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(3),i(2),i(4),u[0],u[1],u[2]))));
        rejects(() -> get(DAOModuleFlow.hypersphereNormalDeformation(M,q(i(4),i(2),i(0),u[0],u[1],u[2],u[0]))));
    }
    @Test public void t1308TopologyAndBundles(){
        RationalMatrix c=get(DAOModuleFlow.sphereCellularTopology(M,q(i(3),i(2))));
        rowS(c,0,"3","1","0","0","1","0","1","0");
        rowS(c,1,"0","0","0","1","1","1","1","1");
        rowS(c,2,"2","2","0","1","2","1","2","0");
        rowS(c,3,"1","1","1","1","0","1","1","1");
        RationalMatrix c3=get(DAOModuleFlow.sphereCellularTopology(M,q(i(3),i(3)))); rowS(c3,2,"3","3","0","1","3","0","1","0");
        RationalMatrix s2=get(DAOModuleFlow.sphereCellularTopology(M,q(i(2),i(1)))); rowS(s2,0,"2","1","0","1","0","0","1","2"); rowS(s2,1,"1","0","0","1","0","1","1","0");
        RationalMatrix s4=get(DAOModuleFlow.sphereCellularTopology(M,q(i(4),i(1)))); rowS(s4,0,"4","1","0","0","0","1","1","2");
        rejects(() -> get(DAOModuleFlow.sphereCellularTopology(M,q(i(5),i(1)))));
        rejects(() -> get(DAOModuleFlow.sphereCellularTopology(M,q(i(3),i(0)))));
    }
    @Test public void t1309ClosedFlrwAndConstraints(){
        RationalMatrix c=get(DAOModuleFlow.closedFlrwGaussCodazzi(M,q(i(2),r(1,3),r(-1,5),r(1,2))));
        rowS(c,0,"5/6","5/6","1","*","*","1","1","3/2");
        rowS(c,1,"1/6","1","5/3","5/3","1","0","1","1");
        rowS(c,2,"0","1","1/4","1/2","1/4","1","1","0");
        rowS(c,3,"3/4","1/3","1/3","1/3","1","8","5/3","1");
        assertEquals(c.get(0,3),c.get(0,4));
        RationalMatrix s=get(DAOModuleFlow.closedFlrwGaussCodazzi(M,q(i(3),i(0),i(0),i(0)))); rowS(s,0,"1/3","1/3","1","-1/9","-1/9","1","1","2/3"); rowS(s,2,"0","1","1/9","2/9","1/9","1","1");
        rejects(() -> get(DAOModuleFlow.closedFlrwGaussCodazzi(M,q(i(0),i(0),i(0),i(0)))));
        rejects(() -> get(DAOModuleFlow.closedFlrwGaussCodazzi(M,q(i(1),i(0),i(0),i(1)))));
    }
    @Test public void t1311RvmOnClosedHypersurface(){
        RationalMatrix c=get(DAOModuleFlow.rvmClosedCurvature(M,q(i(0),r(1,100),r(1,10),i(1))));
        rowS(c,0,"297/100","-100/97","10/99","0","0","0","1","100/97");
        rowS(c,1,"297/100","-1","10/99","0","0","0","1","0");
        rowS(c,2,"-2/97","1","1","-2","100/97","50/49","1","0");
        RationalMatrix z=get(DAOModuleFlow.rvmClosedCurvature(M,q(i(0),i(0),r(1,10),i(1)))); rowS(z,0,"3","-1","1/10","0","0","0","1","1"); rowS(z,2,"0","1","1");
        RationalMatrix rad=get(DAOModuleFlow.rvmClosedCurvature(M,q(r(1,3),r(1,50),i(0),i(-1)))); rowS(rad,0,"*","*","0","0","0","0","1","25/24");
        rejects(() -> get(DAOModuleFlow.rvmClosedCurvature(M,q(i(-1),i(0),i(0),i(1)))));
        rejects(() -> get(DAOModuleFlow.rvmClosedCurvature(M,q(r(-1,3),i(0),i(0),i(1)))));   // resonant 3(1+w)(1-nu) = 2
        rejects(() -> get(DAOModuleFlow.rvmClosedCurvature(M,q(i(0),i(0),i(0),i(2)))));
    }
    @Test public void t1315S3IsometriesAndHarmonics(){
        Rational[] u={r(1,3),r(-1,2),r(1,5)};
        RationalMatrix c=get(DAOModuleFlow.s3IsometryAlgebra(M,q(i(1),i(1),i(1),u[0],u[1],u[2])));
        rowS(c,0,"3","3","6","1","1","1","1","6"); rowS(c,1,"6","6","1"); rowS(c,2,"1","1","1","3","6","1","0","0");
        rowS(c,3,"1","0","4","3","9","8","16","15"); rowS(c,4,"6","16","30","1","2","6","12","1");
        rowS(get(DAOModuleFlow.s3IsometryAlgebra(M,q(i(1),i(1),i(2),u[0],u[1],u[2]))),2,"1","1","2","1","4","0","1","0");
        rowS(get(DAOModuleFlow.s3IsometryAlgebra(M,q(i(1),i(3),i(2),u[0],u[1],u[2]))),2,"1","3","2","0","3","0","0","1");
        rejects(() -> get(DAOModuleFlow.s3IsometryAlgebra(M,q(i(0),i(1),i(1),u[0],u[1],u[2]))));
    }
    @Test public void t1317SphereFibreKK(){
        RationalMatrix c=get(DAOModuleFlow.sphereFibreKkReduction(M,q(i(3),i(2),i(4))));
        rowS(c,0,"3","6","6","0","1","1","1","2"); rowS(c,1,"1/4","0","1/8","1","1","4","6","1");
        rowS(c,2,"0","3","8","15","24"); rowS(c,3,"1","4","9","16","25"); rowS(c,4,"0","5","12","21"); rowS(c,5,"6","16","30","48"); rowS(c,6,"1","3","1","1");
        RationalMatrix s2=get(DAOModuleFlow.sphereFibreKkReduction(M,q(i(2),i(1),i(3))));
        rowS(s2,0,"2","3","3","0","1","0","1","1"); rowS(s2,1,"1/3","0","1/5","2/3","1","3","3","1"); rowS(s2,5,"3","5","7");
        for(int n=2;n<=7;n++) { RationalMatrix e=get(DAOModuleFlow.sphereFibreKkReduction(M,q(i(n),i(1),i(2)))); assertEquals(i(n*(n+1)/2),e.get(0,1)); assertEquals(Rational.ONE,e.get(1,4)); assertEquals(Rational.ONE,e.get(6,0)); assertEquals(i(n+1),e.get(1,5)); }
        rejects(() -> get(DAOModuleFlow.sphereFibreKkReduction(M,q(i(1),i(1),i(2)))));
        rejects(() -> get(DAOModuleFlow.sphereFibreKkReduction(M,q(i(3),i(0),i(2)))));
    }
    @Test public void t1328FluxRadion(){
        rowS(get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(2),i(1),r(1,8),i(1)))),0,"2","1","1/8","1","0","4","4","1");
        rowS(get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(2),i(1),r(1,8),i(1)))),1,"1/4","1","-1","-1","0","0","1","1");
        rowS(get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(2),i(1),r(1,8),i(3)))),1,"1/4","1","1","1","0","1","1","1");
        rowS(get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(3),i(3),r(1,4),i(0)))),1,"3","1","-4","-1","1","0","1","1");
        RationalMatrix nf=get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(3),i(3),i(0),i(5)))); rowS(nf,0,"3","3","0","5","1","0","0","0"); rowS(nf,1,"0","0","0","0","0","0","1","1");
        rejects(() -> get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(3),i(0),i(1),i(0)))));
        rejects(() -> get(DAOModuleFlow.sphereFluxRadionPotential(M,q(i(3),i(1),i(-1),i(0)))));
    }
    @Test public void t1319S3DiracSpectrum(){
        RationalMatrix c=get(DAOModuleFlow.s3DiracSpectrum(M,q(i(2),i(3))));
        rowS(c,0,"0","3/4","2","-3/4","2","2","1","0"); rowS(c,1,"1","5/4","6","-5/4","6","6","1","0"); rowS(c,3,"3","9/4","20","-9/4","20","20","1","0");
        rowS(c,4,"0","1","9/16","3/8","3/16","1","9/16","1");
        RationalMatrix d=get(DAOModuleFlow.s3DiracSpectrum(M,q(i(1),i(8)))); for(int k=0;k<=8;k++) assertEquals(Rational.ONE,d.get(k,6)); rowS(d,9,"0","1");
        rejects(() -> get(DAOModuleFlow.s3DiracSpectrum(M,q(i(1),i(9)))));
        rejects(() -> get(DAOModuleFlow.s3DiracSpectrum(M,q(i(-1),i(2)))));
    }
    @Test public void t1321HopfReductionAndIndex(){
        Rational[] u={r(1,3),r(-1,2),r(1,5)};
        RationalMatrix c=get(DAOModuleFlow.hopfReductionFluxIndex(M,q(r(3,2),i(1),u[0],u[1],u[2])));
        rowS(c,0,"1","1","1","64/81","1","8/9","16/9","9/16"); rowS(c,1,"2","1","1","1","1","0","2","1"); rowS(c,2,"*","*","*","1","1","1","1","0");
        RationalMatrix c3=get(DAOModuleFlow.hopfReductionFluxIndex(M,q(r(3,2),i(3),u[0],u[1],u[2]))); rowS(c3,1,"2","1","3","3","3","2","4","1");
        RationalMatrix eq=get(DAOModuleFlow.hopfReductionFluxIndex(M,q(i(1),i(1),r(3,5),r(4,5),i(0)))); rowS(eq,2,"0","1","0","1","1","1","1","0");
        rejects(() -> get(DAOModuleFlow.hopfReductionFluxIndex(M,q(i(1),i(0),u[0],u[1],u[2]))));
    }
    @Test public void t1325DiagonalIsotropyPremises(){
        RationalMatrix c=get(DAOModuleFlow.hypersphereDiagonalIsotropy(M,q(i(1),i(0),i(0),i(0),i(1),i(0),i(0),i(0),i(1),i(0))));
        rowS(c,0,"3","3","3","1","3","1","1","1"); rowS(c,1,"1","1","2","1","1","1","1","0");
        RationalMatrix g=get(DAOModuleFlow.hypersphereDiagonalIsotropy(M,q(r(1,2),r(1,3),i(-1),i(2),i(1),i(2),i(2),i(3),i(0),i(0))));
        rowS(g,0,"3","3","3","1","3","1","1","1"); rowS(g,1,"9","9","2","1","1","1","1","0");
        RationalMatrix f=get(DAOModuleFlow.hypersphereDiagonalIsotropy(M,q(r(1,2),r(1,3),i(-1),i(2),i(1),i(0),i(0),i(2),i(0),i(0))));
        rowS(f,1,"1","4","0","0","0","1","1","0");
        rejects(() -> get(DAOModuleFlow.hypersphereDiagonalIsotropy(M,q(i(0),i(0),i(0),i(0),i(1),i(0),i(0),i(0),i(1),i(0)))));
    }
    @Test public void t1323GeometricOp20Extension(){
        RationalMatrix c=get(DAOModuleFlow.hypersurfaceOrientationOp20(M,q(i(5),r(3,4),i(2))));
        rowS(c,0,"1","1","1","1","1","1","330","0");
        rowS(c,1,"-1","-1","-1","-1","-1","-1","1","1");
        rowS(c,2,"1","1","1","1","1","1","0","0");
        rejects(() -> get(DAOModuleFlow.hypersurfaceOrientationOp20(M,q(i(5),r(3,4),i(0)))));
        rejects(() -> get(DAOModuleFlow.hypersurfaceOrientationOp20(M,q(i(5),r(3,4)))));
    }
    @Test public void t1327HiggsOnCurvedProduct(){
        RationalMatrix c=get(DAOModuleFlow.hypersphereHiggsProduct(M,q(i(5),r(3,4),i(2),i(1),i(3),i(5))));
        rowS(c,0,"4","2953/36","1","61916192/2025","61916192/2025","1","1","1/4");
        rowS(c,1,"2/3","1/18","2","35/18","-1/18","1","1/4","1");
        rowS(c,2,"1","3","1","0","1","1","-4900/81","32");
        RationalMatrix s=get(DAOModuleFlow.hypersphereHiggsProduct(M,q(i(5),r(3,4),r(1,10),i(1),i(1),i(5))));
        rowS(s,1,"6","1/2","1/10","0","-1/2","0","5","1"); rowS(s,2,"1","0","1","0","1","1","0","32");
        rejects(() -> get(DAOModuleFlow.hypersphereHiggsProduct(M,q(i(5),r(3,4),i(2),i(1),i(0),i(5)))));
        rejects(() -> get(DAOModuleFlow.hypersphereHiggsProduct(M,q(i(5),r(3,4),i(2),i(1),i(3)))));
    }
}
