package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task105: the nine self-adjoint involutions are a genuine Cl(9,0) system for the
 * native left AND right regular actions on the 128-dimensional carrier; the volume
 * element is a central scalar, so the carrier is isotypic (8 copies of the 16-dim
 * irreducible module); and the span is a maximal spin factor in the self-adjoint locus. */
public class Task105CliffordNineExactTest {
    @Test public void leftAndRightRegularActionsAreCliffordRepresentations() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix nine=Task104DixonHermitianGapExactTest.nineClique();
        RationalMatrix cert=FiniteAlgebraFieldAction.cliffordSystemCertificate(nine);
        assertEquals(Task084SpectralExtensionExactTest.mat(new long[][]{{0,0,0}}),cert);
        assertEquals(cert,DAOModuleFlow.cliffordSystemCertificate(m,nine).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(cert,TwoTierFlow.cliffordSystemCertificate(m,nine).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        // a rotated rational unit combination inside the span also squares to 1 (spin factor)
        RationalDixonZ2 x=RationalDixonZ2.fromVector(nine.row(0)).scale(Rational.of(3,5)).add(RationalDixonZ2.fromVector(nine.row(6)).scale(Rational.of(4,5)));
        assertEquals(RationalDixonZ2.ONE,x.multiply(x));
    }
    @Test public void volumeElementIsCentralScalarSoTheCarrierIsIsotypic() {
        RationalMatrix nine=Task104DixonHermitianGapExactTest.nineClique();
        RationalMatrix w=RationalMatrix.identity(128);
        for(int i=0;i<9;i++) w=w.multiply(RationalDixonZ2.fromVector(nine.row(i)).leftMultiplicationMatrix());
        Rational s=w.get(0,0);
        assertTrue(s.equals(Rational.ONE) || s.equals(Rational.of(-1)));
        assertEquals(RationalMatrix.identity(128).scale(s),w);
    }
    @Test public void theNineDimensionalSpinFactorIsMaximalInTheSelfAdjointLocus() {
        // no nonzero self-adjoint x anticommutes with all nine generators
        RationalMatrix basis=FiniteAlgebraFieldAction.dixonHermitianBasis();
        RationalMatrix nine=Task104DixonHermitianGapExactTest.nineClique();
        Rational[][] a=new Rational[9*128][64];
        for(int col=0;col<64;col++) {
            RationalDixonZ2 x=RationalDixonZ2.fromVector(basis.row(col));
            for(int g=0;g<9;g++) {
                RationalDixonZ2 c=RationalDixonZ2.fromVector(nine.row(g));
                RationalVector v=x.multiply(c).add(c.multiply(x)).toVector();
                for(int k=0;k<128;k++) a[g*128+k][col]=v.get(k);
            }
        }
        assertEquals(64,new RationalMatrix(a).rank());
    }
    @Test public void octonionImaginaryUnitsAreTheSevenGeneratorAnalogue() {
        Rational[][] r=new Rational[7][8];
        for(int i=0;i<7;i++) { Arrays.fill(r[i],Rational.ZERO); r[i][i+1]=Rational.ONE; }
        RationalMatrix g=FiniteAlgebraFieldAction.anticommutationGraph(new RationalMatrix(r));
        for(int i=0;i<7;i++) for(int j=0;j<7;j++) assertEquals(i==j?Rational.ZERO:Rational.ONE,g.get(i,j));
        // e_i^2=-1, so the native certificate (which tests the +2<x,y> spin-factor relation) is nonzero on O
        assertTrue(FiniteAlgebraFieldAction.cliffordSystemCertificate(new RationalMatrix(r)).get(0,2).signum()>0);
    }
}
