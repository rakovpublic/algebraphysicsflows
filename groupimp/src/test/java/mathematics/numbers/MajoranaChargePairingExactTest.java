package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class MajoranaChargePairingExactTest {
 static RationalMatrix data(int[] charges,int[][] mass){Rational[][] rows=new Rational[charges.length][charges.length+1];for(int i=0;i<charges.length;i++){rows[i][0]=Rational.of(charges[i]);for(int j=0;j<charges.length;j++)rows[i][j+1]=Rational.of(mass[i][j]);}return new RationalMatrix(rows);}
 @Test public void chargedOppositePairHasInvertibleGaugeInvariantBareMass(){RationalMatrix d=data(new int[]{2,-2},new int[][]{{0,3},{3,0}});assertTrue(StandardModelYukawaSector.majoranaChargeResidual(d).isZero());RationalMatrix c=StandardModelYukawaSector.majoranaChargeCertificate(d);assertEquals(Rational.of(2),c.get(0,1));assertEquals(Rational.of(2),c.get(0,3));assertEquals(Rational.ZERO,c.get(0,4));assertEquals(Rational.ZERO,c.get(0,6));assertEquals(Rational.ZERO,c.get(0,7));}
 @Test public void oddNumberOfNonneutralStatesForcesAnInvariantZeroMode(){RationalMatrix d=data(new int[]{1,-1,1},new int[][]{{0,2,0},{2,0,3},{0,3,0}});RationalMatrix c=StandardModelYukawaSector.majoranaChargeCertificate(d);assertEquals(Rational.of(2),c.get(0,1));assertEquals(Rational.of(2),c.get(0,3));assertEquals(Rational.ONE,c.get(0,4));}
 @Test public void commonNonzeroChargeForbidsEveryBareMajoranaEntry(){RationalMatrix d=data(new int[]{3,3},new int[][]{{1,2},{2,5}});RationalMatrix c=StandardModelYukawaSector.majoranaChargeCertificate(d);assertEquals(Rational.ZERO,c.get(0,2));assertEquals(Rational.ZERO,c.get(0,3));assertEquals(Rational.of(2),c.get(0,4));assertTrue(c.get(0,5).signum()>0);}
 @Test public void neutralStatesAndBalancedPairsAttainTheGeneralRankBound(){RationalMatrix d=data(new int[]{0,2,-2,0,5,-5},new int[][]{{7,0,0,0,0,0},{0,0,3,0,0,0},{0,3,0,0,0,0},{0,0,0,11,0,0},{0,0,0,0,0,13},{0,0,0,0,13,0}});RationalMatrix c=StandardModelYukawaSector.majoranaChargeCertificate(d);assertEquals(Rational.of(6),c.get(0,1));assertEquals(Rational.of(6),c.get(0,3));assertEquals(Rational.ZERO,c.get(0,5));}
 @Test public void bothTypedFacadesUseNativeSameCarrierDispatch(){ConcreteMathematics m=new ConcreteMathematics();RationalMatrix d=data(new int[]{1,-1},new int[][]{{0,1},{1,0}}),c=StandardModelYukawaSector.majoranaChargeCertificate(d);assertEquals(c,DAOModuleFlow.conditionalMajorana(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(c,TwoTierFlow.conditionalMajorana(m,d).<RationalMatrix>collectAlgebraItems().get(0).getResult());}
 @Test(expected=mathematics.core.MathFailure.class) public void nonsymmetricBareMassIsRejected(){StandardModelYukawaSector.majoranaChargeResidual(data(new int[]{1,-1},new int[][]{{0,1},{2,0}}));}
}
