package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.foundations.Unit;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** No conventional weak or hypercharge matrix is an input. */
public class DAOAmbientExtensionExactTest {
 @Test public void fullCompactInputIsActuallyMetricSkewColourAndJCommuting() {
  HistoricalIdealInvariance h=HistoricalIdealInvariance.model();RationalMatrix b=h.basis(),g=b.transpose().multiply(b),j=h.complexStructureCoordinates();
  List<RationalMatrix> xs=DAOModuleDecomposition.occupationCompactComplexActions();assertEquals(8,xs.size());
  Rational[][] flat=new Rational[256][xs.size()];
  for(int k=0;k<xs.size();k++) {RationalMatrix x=xs.get(k);assertTrue(x.transpose().multiply(g).add(g.multiply(x)).isZero());assertEquals(x.multiply(j),j.multiply(x));
   for(RationalMatrix t:RestrictedColorStabilizer.model().generators())assertEquals(x.multiply(t),t.multiply(x));
   for(int r=0;r<16;r++)for(int c=0;c<16;c++)flat[16*r+c][k]=x.get(r,c);
  }
  assertEquals(8,new RationalMatrix(flat).rank());assertEquals(5,DAOModuleDecomposition.occupationCompactVacuumStabilizer().size());
 }
 @Test public void necessaryWordRelationsExcludeAllNonzeroCompactCombinations() {
  RationalMatrix c=DAOModuleDecomposition.occupationCompactExtensionCertificate();
  assertEquals(2,c.rows());assertEquals(4,c.columns());
  int[][] expected={{16,8,28,6},{28,8,32,8}};
  for(int r=0;r<2;r++)for(int k=0;k<4;k++)assertEquals(Rational.of(expected[r][k]),c.get(r,k));
  RationalMatrix records=DAOModuleDecomposition.occupationCompactExtensionRelations();assertEquals(8,records.rows());assertEquals(11,records.columns());
  Rational[][] coefficients=new Rational[8][8];int first=0;
  for(int r=0;r<8;r++){if(records.get(r,0).signum()==0)first++;for(int k=0;k<8;k++)coefficients[r][k]=records.get(r,k+3);}
  assertEquals(6,first);assertEquals(8,new RationalMatrix(coefficients).rank());assertTrue(new RationalMatrix(coefficients).nullspace().isEmpty());
 }
 @Test public void nativeItemAndTypedFlowsExecuteBothCertificates() {
  ConcreteMathematics m=new ConcreteMathematics();
  for(String name:Arrays.asList("occupation-compact-extension-certificate","occupation-compact-extension-relations")) {
   RationalMatrix item=m.unit.buildAlgebraItem(Unit.INSTANCE).<RationalMatrix>performAlgebraTransfer("DAOJointModule."+name).getResult();
   RationalMatrix flow=new algebraflow.imp.AlgebraFlow<>(new algebraflow.imp.ListAlgebraInput<>(m.unit,Collections.singletonList(Unit.INSTANCE)),m,m.unit.getAlgebraName())
     .performAlgebraTransfer("DAOJointModule."+name).<RationalMatrix>collectAlgebraItems().get(0).getResult();assertEquals(item,flow);
  }
 }
}
