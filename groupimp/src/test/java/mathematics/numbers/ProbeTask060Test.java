package mathematics.numbers;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Retained historical filename; now exact assertions, not a print-only probe. */
public class ProbeTask060Test {
 private static final TwoTierAssociatorOperatorAlgebra MODEL=new TwoTierAssociatorOperatorAlgebra();
 @Test public void fullClosureAndIndependentDoubleCentralizer() throws Exception {
  List<RationalMatrix> actions=MODEL.compactActionMatrices();
  AssociativeClosureExactTest.check(actions,18,24,19,0);
  assertEquals(18,MODEL.compactActionGeneratedAlgebraDimension());
  StringBuilder json=new StringBuilder("[");
  for(int k=0;k<actions.size();k++) {
   if(k>0)json.append(',');json.append('[');RationalMatrix a=actions.get(k);
   for(int r=0;r<a.rows();r++) {if(r>0)json.append(',');json.append('[');
    for(int c=0;c<a.columns();c++){if(c>0)json.append(',');json.append('"').append(a.get(r,c).toString()).append('"');}
    json.append(']');
   }json.append(']');
  }json.append(']');
  java.nio.file.Files.write(java.nio.file.Paths.get("target/task060-compact-actions.json"),json.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
 }
 @Test public void adjoiningIdentityRepairsTheNonunitalDoubleCentralizerGap() {
  List<RationalMatrix> unital=new ArrayList<>(MODEL.compactActionMatrices());
  unital.add(RationalMatrix.identity(16));
  assertEquals(AssociativeClosureExactTest.m(new long[][]{{19,24,19,1}}),
    TwoTierAssociatorOperatorAlgebra.bicommutantCertificate(unital));
 }
 @Test public void fixedProjectorIsFourDimensionalAndIndependentOfActiveSector() {
  RationalMatrix p=MODEL.compactActionFixedProjector();
  assertEquals(4,p.rank());assertEquals(p,p.transpose());assertEquals(p,p.multiply(p));
  for(RationalMatrix a:MODEL.compactActionMatrices()) {
   assertTrue(a.multiply(p).isZero());assertTrue(p.multiply(a).isZero());
  }
  List<RationalMatrix> closure=TwoTierAssociatorOperatorAlgebra.generatedAssociativeAlgebraBasis(MODEL.compactActionMatrices());
  List<RationalMatrix> augmented=new ArrayList<>(closure);augmented.add(p);
  assertEquals(19,AssociativeClosureExactTest.rank(augmented));
  for(RationalMatrix b:TwoTierAssociatorOperatorAlgebra.commutantBasis(
    TwoTierAssociatorOperatorAlgebra.commutantBasis(MODEL.compactActionMatrices())) )
   AssociativeClosureExactTest.inSpan(augmented,b);
 }
}
