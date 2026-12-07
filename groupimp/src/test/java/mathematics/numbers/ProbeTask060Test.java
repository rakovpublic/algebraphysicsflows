package mathematics.numbers;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

/** Temporary probe: prints exact Task060 certificates. Never committed as a test of record. */
public class ProbeTask060Test {
 @Test public void print() {
  TwoTierAlgebra a=new TwoTierAlgebra();
  System.out.println("leftNucleus="+TwoTierAlgebra.leftNucleusDimension());
  System.out.println("rightNucleus="+TwoTierAlgebra.rightNucleusDimension());
  System.out.println("twoSided="+TwoTierAlgebra.twoSidedNucleusDimension());
  System.out.println("centre="+a.getCenterDimension());
  TwoTierAssociatorOperatorAlgebra m=new TwoTierAssociatorOperatorAlgebra();
  System.out.println("moduleCert="+m.moduleEndomorphismCertificate());
  System.out.println("lieCert="+m.leftModuleLieCertificate());
  System.out.println("compactCert="+m.leftModuleCompactCertificate());
  System.out.println("compactLieCert="+m.leftModuleCompactLieCertificate());
  long t=System.currentTimeMillis();
  System.out.println("derivActionCert="+m.derivationModuleActionCertificate());
  System.out.println("derivActionMillis="+(System.currentTimeMillis()-t));
  System.out.println("octCliffResidualsRank="+OctonionSpinorModule.cliffordResiduals().rank());
  System.out.println("octChiralityCert="+OctonionSpinorModule.chiralityCertificate());
  System.out.println("octGenerated="+OctonionSpinorModule.generatedAlgebraDimension());
  System.out.println("octCommutant="+OctonionSpinorModule.cliffordCommutantDimension());
  System.out.println("octLeftNucleus="+OctonionSpinorModule.octonionLeftNucleusDimension());
 }
}
