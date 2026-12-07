package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Conditional spectral data, not native selection or physical gamma5. */
public class Task084SpectralExtensionExactTest {
    static RationalMatrix mat(long[][] a) {
        Rational[][] r=new Rational[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)r[i][j]=Rational.of(a[i][j]);return new RationalMatrix(r);
    }
    static RationalMatrix potentials(){return mat(new long[][]{{0},{1},{-2},{4}});}
    static RationalMatrix plain(RationalMatrix d){return SemisimpleChiralAnomalyExactTest.plain(d);}
    static RationalMatrix graph(int a,int e,boolean doubled) {
        int[] k={a,-a,-a,a+e,e,a};int[][] pairs={{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};List<int[]> edges=new ArrayList<>();
        for(int i=0;i<6;i++)if(k[i]!=0) {
            int l=k[i]>0?pairs[i][0]:pairs[i][1],r=k[i]>0?pairs[i][1]:pairs[i][0];
            edges.add(new int[]{l,r,Math.abs(k[i]),1});if(doubled)edges.add(new int[]{r,l,Math.abs(k[i]),-1});
        }
        return SemisimpleChiralAnomalyExactTest.descriptor(new int[]{3,2,1,1},edges.toArray(new int[0][]));
    }
    static RationalMatrix dirac(int... scalars) {
        RationalMatrix d=SemisimpleChiralAnomalyExactTest.candidate(true);int n=d.rows();Rational[][] j=new Rational[n][n],x=new Rational[n][n];
        for(Rational[] row:j)Arrays.fill(row,Rational.ZERO);for(Rational[] row:x)Arrays.fill(row,Rational.ZERO);
        for(int r=0;r<n;r++)for(int s=0;s<n;s++) {
            if(d.get(r,0).equals(d.get(s,2))&&d.get(r,1).equals(d.get(s,3))&&d.get(r,2).equals(d.get(s,0))&&d.get(r,3).equals(d.get(s,1)))j[r][s]=Rational.ONE;
            for(int scalar:scalars)if(d.get(r,0).equals(Rational.ZERO)&&d.get(r,2).equals(Rational.ONE)&&d.get(r,3).equals(Rational.ZERO)&&d.get(s,0).equals(Rational.ZERO)&&d.get(s,2).equals(Rational.of(scalar))&&d.get(r,1).equals(d.get(s,1))) {x[r][s]=Rational.ONE;x[s][r]=Rational.ONE;}
        }
        RationalMatrix xx=new RationalMatrix(x),jj=new RationalMatrix(j);return xx.add(jj.multiply(xx).multiply(jj));
    }
    @Test public void allNonminimalFixedLineControlsAreAnomalyFreeButRankTwo() {
        for(int a=1;a<=2;a++)for(int e=-1;e<=1;e++) {
            RationalMatrix anomaly=FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(graph(a,e,false),potentials());
            for(int r=0;r<anomaly.rows();r++)assertEquals(Rational.ZERO,anomaly.get(r,4));
            assertEquals(2,FiniteDiracSpectralAction.semisimpleChiralIntersection(graph(a,e,true)).rank());
        }
    }
    @Test public void identityCentralPullbackReproducesEveryCoefficient() {
        RationalMatrix d=SemisimpleChiralAnomalyExactTest.candidate(false);
        RationalMatrix a=FiniteDiracSpectralAction.semisimpleChiralAnomalyCoefficients(d),b=FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(d,RationalMatrix.identity(4));
        assertEquals(a.rows(),b.rows());for(int r=0;r<a.rows();r++)assertEquals(a.get(r,4),SemisimpleChiralAnomalyExactTest.coef(b,SemisimpleChiralAnomalyExactTest.v(a,r,0),SemisimpleChiralAnomalyExactTest.v(a,r,1),SemisimpleChiralAnomalyExactTest.v(a,r,2),SemisimpleChiralAnomalyExactTest.v(a,r,3)));
    }
    @Test public void mixedAbelianAnomaliesAreNotLostByTestingOnlyPureCubics() {
        // Charges (x,y,-x-y): pure cubics cancel separately but -3x^2y-3xy^2 remains.
        RationalMatrix d=SemisimpleChiralAnomalyExactTest.descriptor(new int[]{1,1,1,1},new int[][]{{0,3,1,1},{1,3,1,1},{2,3,1,1}});
        RationalMatrix b=mat(new long[][]{{1,0},{0,1},{-1,-1},{0,0}}),a=FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(d,b);
        assertEquals(Rational.ZERO,SemisimpleChiralAnomalyExactTest.coef(a,1,0,0,0));assertEquals(Rational.ZERO,SemisimpleChiralAnomalyExactTest.coef(a,1,1,1,1));
        assertEquals(Rational.of(-3),SemisimpleChiralAnomalyExactTest.coef(a,1,0,0,1));assertEquals(Rational.of(-3),SemisimpleChiralAnomalyExactTest.coef(a,1,0,1,1));
    }
    @Test public void actualThirtyCoordinateOneFormsHaveZeroFourAndEightDimensions() {
        RationalMatrix descriptor=SemisimpleChiralAnomalyExactTest.candidate(true),p=plain(descriptor);
        for(int count=0;count<=2;count++) {
            RationalMatrix op=count==0?dirac():count==1?dirac(2):dirac(2,3);
            assertEquals(op,op.transpose());assertEquals(op,FiniteDiracSpectralAction.semisimpleGradedFirstOrderProjection(op,descriptor));
            RationalMatrix forms=FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(op,p);
            assertEquals(900,forms.rows());assertEquals(4*count,forms.rank());
            if(count==0){assertEquals(1,forms.columns());assertTrue(forms.isZero());}
        }
    }
    @Test public void oneFormsScaleInvariantForNonzeroDAndVanishForCommutingD() {
        RationalMatrix descriptor=mat(new long[][]{{0,0,0,0,0},{1,0,1,0,0}}),op=mat(new long[][]{{0,2},{2,0}});
        RationalMatrix a=FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(op,descriptor),b=FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(op.scale(Rational.of(3,7)),descriptor);
        assertEquals(2,a.rank());assertEquals(a.columnProjector(),b.columnProjector());
        assertTrue(FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(RationalMatrix.identity(2),descriptor).isZero());
    }
    @Test public void exactSeesawSchurAndDeterminantIdentity() {
        RationalMatrix d=mat(new long[][]{{1,2},{0,1}}),m=mat(new long[][]{{3,0},{0,2}}),s=StandardModelYukawaSector.seesawSchurComplement(d,m);
        assertEquals(s,s.transpose());assertEquals(Rational.of(-7,3),s.get(0,0));assertEquals(Rational.of(-1),s.get(0,1));
        RationalMatrix full=mat(new long[][]{{0,0,1,2},{0,0,0,1},{1,0,3,0},{2,1,0,2}});
        assertEquals(full.determinant(),m.determinant().multiply(s.determinant()));
    }
    @Test public void unbrokenC3SeesawRetainsTwofoldDegeneracy() {
        RationalMatrix d=mat(new long[][]{{2,1,1},{1,2,1},{1,1,2}}),m=mat(new long[][]{{5,1,1},{1,5,1},{1,1,5}}),s=StandardModelYukawaSector.seesawSchurComplement(d,m);
        assertEquals(Rational.of(-16,7),s.get(0,0).add(s.get(0,1)).add(s.get(0,2)));
        assertEquals(Rational.of(-1,4),s.get(0,0).subtract(s.get(0,1)));
        for(int i=0;i<3;i++)for(int j=0;j<3;j++)assertEquals(s.get(i,j),s.get((i+1)%3,(j+1)%3));
    }
    @Test public void bothTypedFacadesExecuteAnomalyOneFormAndSchurOperations() {
        ConcreteMathematics m=new ConcreteMathematics();RationalMatrix d=SemisimpleChiralAnomalyExactTest.candidate(false),op=mat(new long[][]{{0,1},{1,0}}),desc=mat(new long[][]{{0,0,0,0,0},{1,0,1,0,0}});
        RationalMatrix expected=FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(d,potentials());
        assertEquals(expected,DAOModuleFlow.restrictedAnomalies(m,d,potentials()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(expected,TwoTierFlow.restrictedAnomalies(m,d,potentials()).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        expected=FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(op,desc);
        assertEquals(expected,DAOModuleFlow.innerOneForms(m,op,desc).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(expected,TwoTierFlow.innerOneForms(m,op,desc).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        expected=StandardModelYukawaSector.seesawSchurComplement(op,RationalMatrix.identity(2));
        assertEquals(expected,DAOModuleFlow.seesawSchur(m,op,RationalMatrix.identity(2)).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(expected,TwoTierFlow.seesawSchur(m,op,RationalMatrix.identity(2)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test(expected=MathFailure.class) public void wrongCentralShapeRejected(){FiniteDiracSpectralAction.semisimpleRestrictedAnomalyCoefficients(graph(1,0,false),RationalMatrix.identity(3));}
    @Test(expected=MathFailure.class) public void wrongOneFormShapeRejected(){FiniteDiracSpectralAction.semisimpleInnerOneFormBasis(RationalMatrix.identity(2),plain(graph(1,0,false)));}
    @Test(expected=MathFailure.class) public void singularHeavyBlockRejected(){StandardModelYukawaSector.seesawSchurComplement(RationalMatrix.identity(2),mat(new long[][]{{1,1},{1,1}}));}
    @Test(expected=MathFailure.class) public void asymmetricHeavyBlockRejected(){StandardModelYukawaSector.seesawSchurComplement(RationalMatrix.identity(2),mat(new long[][]{{1,1},{0,1}}));}
}
