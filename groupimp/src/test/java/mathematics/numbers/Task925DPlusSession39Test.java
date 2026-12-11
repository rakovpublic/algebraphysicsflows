package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 39 exact controls. Supplied doubles, plaquettes and simplex metrics are not native selections. */
public class Task925DPlusSession39Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void expect(RationalMatrix c,int row,int col,long value){
        if(!c.get(row,col).equals(Rational.of(value))) fail("cell "+row+","+col+" expected "+value+" got "+c.get(row,col)+" matrix "+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(i,j)).append(' ');} return b.toString();}

    @Test public void iLinearCommutantInvolutionsAreCentral(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.nativeNoncentralGradingCertificate(m,v(eps,s)));
            expect(c,0,0,3); expect(c,0,1,6); expect(c,0,6,1); expect(c,0,7,1);
            // Session 40: the central-only flag no longer requires skew dim 0 of the I-linear commutant (L_n P_s, L_n P_k are skew).
            expect(c,1,0,1); expect(c,1,1,0); expect(c,1,2,64);
            expect(c,2,1,1);
            assertEquals(Rational.ZERO,c.get(1,5));
            assertEquals(Rational.ONE,c.get(1,6));
            assertEquals(Rational.ONE,c.get(2,0));
        }
    }

    @Test public void suppliedUnorderedDoubleHasRealStructureSigns(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int n:new int[]{1,2}){
            RationalMatrix c=get(DAOModuleFlow.unorderedDoubleSwapDirac(m,v(n)));
            expect(c,0,0,n); expect(c,0,4,1); expect(c,0,5,1); expect(c,0,7,1);
            if(n==1) expect(c,0,3,0);
        }
    }

    @Test public void centralGradingStillKillsTheRegularFamily(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix D=get(DAOModuleFlow.regularKO6Dirac(m,new RationalMatrix(new Rational[][]{
                {Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}})));
        assertTrue(D.rank()>0);
        int q=4,h=8,N=16; Rational[][] ga=new Rational[N][N];
        for(Rational[] row:ga) java.util.Arrays.fill(row,Rational.ZERO);
        for(int b=0;b<2;b++) for(int k=0;k<q;k++) for(int part=0;part<2;part++) ga[part*h+b*q+k][part*h+b*q+k]=Rational.of(b==0?1:-1);
        RationalMatrix G=new RationalMatrix(ga),minus=G.scale(Rational.of(-1));
        RationalMatrix bracket=D.multiply(G).subtract(G.multiply(D));
        assertEquals(D.scale(Rational.of(-4)),bracket.multiply(minus).subtract(minus.multiply(bracket)));
    }

    @Test public void invariantSymmetricTensorsDoNotSelectAnAxis(){
        RationalMatrix c=get(DAOModuleFlow.gf3InvariantTensorCertificate(new ConcreteMathematics(),v()));
        expect(c,0,0,6); expect(c,0,1,1); expect(c,0,2,0); expect(c,0,3,24); expect(c,0,4,1);
        expect(c,0,5,1); expect(c,0,6,1); expect(c,0,7,1); expect(c,1,0,1); expect(c,1,1,3);
    }

    @Test public void abelianDescentAndCasimirMinimizers(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.abelianDescentCasimirCertificate(m,v(eps,1)));
            // Session 40: column 1 now means "colour REAL-trace d-tensor vanishes" (true: real skew generators); Session 39 meant "nonzero"
            // and produced 0. The nonzero complex cubic trace is row 4 (Task925DPlusSession40Test).
            expect(c,0,0,1); expect(c,0,1,1); expect(c,0,2,1); expect(c,0,3,1);
            assertTrue(c.get(0,4).numerator().intValue()>1);
            assertTrue(c.get(0,5).numerator().intValue()>1);
        }
    }

    @Test public void spinLiftOfTrivialPlaquetteIsNontrivialAndIndicesDiffer(){
        RationalMatrix c=get(DAOModuleFlow.spinLiftPlaquetteCertificate(new ConcreteMathematics(),v()));
        for(int j=0;j<3;j++) expect(c,0,j,1);
        assertEquals(Rational.of(-2),c.get(0,3)); assertEquals(Rational.of(-1),c.get(0,4)); expect(c,0,5,1);
    }

    @Test public void thetaTimesQuaternionUnitIsAntilinearFoldPreservingAndSquaresToMinusOne(){
        RationalMatrix c=get(TwoTierFlow.dixonNativeKo6CandidateCertificate(new ConcreteMathematics(),v(1)));
        expect(c,0,1,1); expect(c,0,4,1); expect(c,0,5,0); expect(c,0,6,1); expect(c,0,7,1);
        for(int q=1;q<=3;q++){ expect(c,q,2,1); expect(c,q,3,1); expect(c,q,5,1); expect(c,q,6,1); expect(c,q,7,1); }
    }

    @Test public void twoSimplexAssemblyIsSymmetricPositiveAndDoublesTheSharedVertex(){
        RationalMatrix mass=get(DAOModuleFlow.whitneyTwoSimplexVertexMass(new ConcreteMathematics(),RationalMatrix.identity(4)));
        assertEquals(mass,mass.transpose());
        assertEquals(Rational.of(2,15),mass.get(0,0));
        assertEquals(Rational.of(1,15),mass.get(4,4));
        assertEquals(Rational.of(1,15),mass.get(5,5));
        for(int k=1;k<=6;k++){
            Rational[][] minor=new Rational[k][k];
            for(int i=0;i<k;i++) for(int j=0;j<k;j++) minor[i][j]=mass.get(i,j);
            assertTrue(new RationalMatrix(minor).determinant().signum()>0);
        }
    }

    @Test public void invalidSession39InputsFail(){
        ConcreteMathematics m=new ConcreteMathematics();
        try{get(DAOModuleFlow.unorderedDoubleSwapDirac(m,v(3)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.gf3InvariantTensorCertificate(m,v(1)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.whitneyTwoSimplexVertexMass(m,RationalMatrix.identity(3)));fail();}catch(RuntimeException expected){}
    }
}
