package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Exact framework/MathTool tests. Supplied regular parameters and simplex metrics are not native selections. */
public class Task925PlusSession38Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational[][] z(int n,int m){Rational[][] r=new Rational[n][m];for(Rational[] row:r)java.util.Arrays.fill(row,Rational.ZERO);return r;}
    static RationalMatrix mat(long[][] a){Rational[][] r=z(a.length,a[0].length);for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)r[i][j]=Rational.of(a[i][j]);return new RationalMatrix(r);}
    static void zero(RationalMatrix a){for(int i=0;i<a.rows();i++)for(int j=0;j<a.columns();j++)assertEquals(Rational.ZERO,a.get(i,j));}
    static RationalMatrix comm(RationalMatrix a,RationalMatrix b){return a.multiply(b).subtract(b.multiply(a));}
    @Test public void nativeFactorDecompositionAndMultiplicityTwoFails(){
        ConcreteMathematics m=new ConcreteMathematics();for(int eps:new int[]{-1,1})for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.nativeSpectralBimoduleCertificate(m,v(eps,s,2)));
            assertEquals(Rational.of(494),c.get(1,0));assertEquals(Rational.of(72),c.get(1,1));assertEquals(Rational.ZERO,c.get(1,2));
            assertEquals(Rational.ONE,c.get(0,4));assertEquals(Rational.ONE,c.get(0,5));
            int dim=0,alg=0;for(int i=3;i<12;i++){dim+=c.get(i,0).numerator().intValue()*c.get(i,1).numerator().intValue();alg+=c.get(i,3).numerator().intValue();}
            assertEquals(64,dim);assertEquals(494,alg);assertEquals(Rational.of(970),c.get(2,2));assertEquals(Rational.of(12),c.get(12,0));assertEquals(Rational.ONE,c.get(12,1));assertEquals(Rational.ZERO,c.get(12,2));
        }
    }
    @Test public void sixIsOnlyNecessaryNotClaimedSufficient(){
        ConcreteMathematics m=new ConcreteMathematics();assertEquals(Rational.ZERO,get(DAOModuleFlow.nativeSpectralBimoduleCertificate(m,v(1,1,5))).get(1,2));
        assertEquals(Rational.ONE,get(DAOModuleFlow.nativeSpectralBimoduleCertificate(m,v(1,1,6))).get(1,2));
    }
    @Test public void projectivisationNonconstantEquivariantAndEven(){
        ConcreteMathematics m=new ConcreteMathematics();RationalMatrix p=get(DAOModuleFlow.gf3ProjectiveLine(m,v(1,2,3)));
        RationalMatrix g=mat(new long[][]{{0,-1,0},{1,0,0},{0,0,1}});
        assertEquals(get(DAOModuleFlow.gf3ProjectiveLine(m,v(-2,1,3))),g.multiply(p).multiply(g.transpose()));
        assertEquals(p,get(DAOModuleFlow.gf3ProjectiveLine(m,v(-1,-2,-3))));assertEquals(p,p.multiply(p));
        assertNotEquals(get(DAOModuleFlow.gf3ProjectiveLine(m,v(1,0,0))),get(DAOModuleFlow.gf3ProjectiveLine(m,v(0,1,0))));
    }
    @Test public void octahedralNoFixedProjectiveAxis(){
        // A common invariant line must be an eigenline of the quarter turn about z (only z over R),
        // but the quarter turn about x moves z. This excludes a projective fixed point, not an equivariant map.
        RationalMatrix rz=mat(new long[][]{{0,-1,0},{1,0,0},{0,0,1}}),rx=mat(new long[][]{{1,0,0},{0,0,-1},{0,1,0}});
        RationalMatrix p=get(DAOModuleFlow.gf3ProjectiveLine(new ConcreteMathematics(),v(0,0,1)));
        assertEquals(p,rz.multiply(p).multiply(rz.transpose()));assertNotEquals(p,rx.multiply(p).multiply(rx.transpose()));
    }
    @Test public void regularKO6AllEquationsComplexParameters(){
        ConcreteMathematics m=new ConcreteMathematics();int n=2,q=4,h=8,N=16;
        RationalMatrix D=get(DAOModuleFlow.regularKO6Dirac(m,mat(new long[][]{{1,2,2,-1},{0,-1,3,0}})));
        Rational[][] ja=z(N,N),ga=z(N,N);for(int part=0;part<2;part++)for(int b=0;b<2;b++)for(int i=0;i<n;i++)for(int j=0;j<n;j++){
            int row=part*h+b*q+i*n+j,col=part*h+(1-b)*q+j*n+i;
            ja[row][col]=Rational.of((b==0?-1:1)*(part==0?1:-1));ga[row][row]=Rational.of(b==0?1:-1);
        }
        RationalMatrix J=new RationalMatrix(ja),G=new RationalMatrix(ga);assertEquals(D,D.transpose());assertEquals(RationalMatrix.identity(N).scale(Rational.of(-1)),J.multiply(J));zero(comm(J,D));zero(J.multiply(G).add(G.multiply(J)));zero(D.multiply(G).add(G.multiply(D)));assertTrue(D.rank()>0);
        // Universal central-grading obstruction: if Gamma were represented in A, first order would force this to zero.
        assertEquals(D.scale(Rational.of(-4)),comm(comm(D,G),G.scale(Rational.of(-1))));
        // Real AND imaginary matrix units span M_2(C); test order zero and first order for all pairs.
        java.util.List<RationalMatrix> left=new java.util.ArrayList<>();
        for(int im=0;im<2;im++)for(int a=0;a<n;a++)for(int b=0;b<n;b++){
            Rational[][] la=z(N,N);for(int copy=0;copy<2;copy++)for(int j=0;j<n;j++){
                int r=copy*q+a*n+j,c=copy*q+b*n+j;if(im==0){la[r][c]=Rational.ONE;la[h+r][h+c]=Rational.ONE;}else{la[r][h+c]=Rational.of(-1);la[h+r][c]=Rational.ONE;}
            }left.add(new RationalMatrix(la));
        }
        for(RationalMatrix a:left)for(RationalMatrix b:left){RationalMatrix right=J.multiply(b).multiply(J.scale(Rational.of(-1)));zero(comm(a,right));zero(comm(comm(D,a),right));}
    }
    @Test public void scalarParametersGiveZeroAndCentralShiftDoesNotChangeD(){
        ConcreteMathematics m=new ConcreteMathematics();zero(get(DAOModuleFlow.regularKO6Dirac(m,mat(new long[][]{{2,0,3,0},{0,2,0,3}}))));
        assertEquals(get(DAOModuleFlow.regularKO6Dirac(m,mat(new long[][]{{0,1,0,0},{0,0,0,0}}))),get(DAOModuleFlow.regularKO6Dirac(m,mat(new long[][]{{2,1,3,0},{0,2,0,3}}))));
    }
    @Test public void exactNativeCEThroughExistingSemiFreeOwner(){
        ConcreteMathematics m=new ConcreteMathematics();for(int eps:new int[]{-1,1})for(int mode=0;mode<3;mode++){
            RationalMatrix c=get(DAOModuleFlow.sixBlockCECertificate(m,v(eps,mode)));assertEquals(Rational.of(6),c.get(0,3));
            assertEquals(Rational.of(mode==2?36:6),c.get(0,4));assertEquals(Rational.of(mode==2?90:0),c.get(0,5));assertEquals(Rational.ZERO,c.get(0,6));
        }
    }
    @Test public void actualDixonThetaAutomorphismAndStrictFoldNoGo(){
        ConcreteMathematics m=new ConcreteMathematics();for(int s:new int[]{-1,1}){
            RationalMatrix c=get(TwoTierFlow.dixonThetaFoldModuleCertificate(m,v(s)));
            for(int j:new int[]{0,2,3,4,5,6})assertEquals(Rational.ONE,c.get(0,j));assertEquals(Rational.ZERO,c.get(0,1));
            assertEquals(Rational.of(64),c.get(1,0));for(int j:new int[]{1,2,3,4})assertEquals(Rational.ZERO,c.get(1,j));assertEquals(Rational.ONE,c.get(1,5));
        }
    }
    @Test public void whitneyPositiveMetricScalingAndExactIntegrals(){
        ConcreteMathematics m=new ConcreteMathematics();for(int k=0;k<=4;k++){
            RationalMatrix a=get(DAOModuleFlow.whitneyNormalizedMass(m,RationalMatrix.identity(4),Rational.of(k)));
            assertEquals(a,a.transpose());for(int j=1;j<=a.rows();j++){Rational[][] b=z(j,j);for(int r=0;r<j;r++)for(int c=0;c<j;c++)b[r][c]=a.get(r,c);assertTrue(new RationalMatrix(b).determinant().signum()>0);}
            assertEquals(a.scale(Rational.of(1,4).pow(k)),get(DAOModuleFlow.whitneyNormalizedMass(m,RationalMatrix.identity(4).scale(Rational.of(4)),Rational.of(k))));
            if(k==0){assertEquals(Rational.of(1,15),a.get(0,0));assertEquals(Rational.of(1,30),a.get(0,1));}
            if(k==4)assertEquals(Rational.of(576),a.get(0,0));
        }
    }
    @Test public void invalidInputsFailExplicitly(){
        ConcreteMathematics m=new ConcreteMathematics();for(RationalVector x:new RationalVector[]{v(),v(1,1,0),v(1,1,-1),v(0,1,2),v(1,1,10001)})try{get(DAOModuleFlow.nativeSpectralBimoduleCertificate(m,x));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.gf3ProjectiveLine(m,v(0,0,0)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.regularKO6Dirac(m,RationalMatrix.identity(2)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.whitneyNormalizedMass(m,RationalMatrix.identity(4).scale(Rational.of(-1)),Rational.ONE));fail();}catch(RuntimeException expected){}
    }
}
