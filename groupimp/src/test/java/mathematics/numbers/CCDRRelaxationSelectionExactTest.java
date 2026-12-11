package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalVector;
import mathematics.topology.CCDRBoxFoldGeometry;
import org.junit.Test;
import static org.junit.Assert.*;
public class CCDRRelaxationSelectionExactTest {
 @Test public void fullIsotropicVolumePreservingRelaxationTiesEveryAxis(){
  for(int n=3;n<=7;n++){Rational[] v=new Rational[n];for(int i=0;i<n;i++)v[i]=Rational.of((i+1)*(i+1)+1);CCDRBoxFoldGeometry g=new CCDRBoxFoldGeometry(new RationalVector(v));RationalVector scores=g.isotropicRelaxationScores();for(int i=0;i<n;i++)assertEquals(Rational.of(2*(n-1)).pow(n-1),scores.get(i));}
 }
 @Test public void relaxedScoreRunsThroughExistingNativeGeometryCarrier(){
  ConcreteMathematics m=new ConcreteMathematics();CCDRBoxFoldGeometry g=new CCDRBoxFoldGeometry(new RationalVector(Rational.of(2),Rational.of(5),Rational.of(7),Rational.of(13)));
  assertEquals(g.isotropicRelaxationScores(),m.ccdrFinitePaths.boxFoldGeometries.buildAlgebraItem(g).<RationalVector>performAlgebraTransfer("CCDRFinitePath.box-fold-isotropic-relaxation-scores").getResult());
 }
}
