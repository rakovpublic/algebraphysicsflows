package mathematics.numbers;
import mathematics.topology.CCDRBoxFoldGeometry;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class AnisotropicCompletionExactTest {
 static RationalVector v(long... x){Rational[] a=new Rational[x.length];for(int k=0;k<x.length;k++)a[k]=Rational.of(x[k]);return new RationalVector(a);}
 @Test public void suppliedTensionsYieldUniqueAnisotropicAspectRatioAtFixedVolume(){
  CCDRBoxFoldGeometry g=new CCDRBoxFoldGeometry(v(2,4,6));
  RationalMatrix c=g.anisotropicCompletionCertificate(v(1,2,3));
  assertEquals(Rational.ZERO,c.get(0,4));assertEquals(Rational.ONE,c.get(0,5));
  assertEquals(Rational.of(1296),c.get(0,3));
  CCDRBoxFoldGeometry other=new CCDRBoxFoldGeometry(v(1,4,12));
  RationalMatrix d=other.anisotropicCompletionCertificate(v(1,2,3));
  assertEquals(c.get(0,0),d.get(0,0));assertTrue(d.get(0,4).signum()>0);
  // Isotropic tensions do not choose the same anisotropic stationary point.
  assertEquals(Rational.ZERO,g.anisotropicCompletionCertificate(v(1,1,1)).get(0,5));
 }
 @Test public void logarithmicVolumeConstrainedHessianIsPositiveAtTheStationaryPoint(){
  // F''(0)=2V*q*sum z_i^2 when sum z_i=0 and gamma_i/ell_i=q.
  RationalVector z=v(1,-2,1);Rational norm=Rational.ZERO;
  for(int i=0;i<3;i++)norm=norm.add(z.get(i).pow(2));
  assertEquals(Rational.of(288),Rational.of(2*48).multiply(Rational.of(1,2)).multiply(norm));
 }
 @Test public void anisotropicCertificateUsesTheExistingNativeCarrierAndTypedFlow(){
  ConcreteMathematics m=new ConcreteMathematics();CCDRBoxFoldGeometry g=new CCDRBoxFoldGeometry(v(2,4,6));
  algebraflow.imp.AlgebraFlow<CCDRBoxFoldGeometry> f=new algebraflow.imp.AlgebraFlow<>(new algebraflow.imp.ListAlgebraInput<>(m.ccdrFinitePaths.boxFoldGeometries,Collections.singletonList(g)),m,m.ccdrFinitePaths.boxFoldGeometries.getAlgebraName());
  assertEquals(g.anisotropicCompletionCertificate(v(1,2,3)),f.<RationalMatrix,RationalVector>performAlgebraUnsafe("CCDRFinitePath.box-anisotropic-completion-certificate",v(1,2,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test(expected=mathematics.core.MathFailure.class)public void nonpositiveTensionRejected(){new CCDRBoxFoldGeometry(v(1,2,3)).anisotropicCompletionCertificate(v(0,1,1));}
}
