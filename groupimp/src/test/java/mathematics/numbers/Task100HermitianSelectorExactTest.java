package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task100 exact controls for the native *-involution and the Hermitian selector.
 *
 * The central identity is <xy,z>=<y,x*z> for the declared coordinate inner
 * product.  With x*=x and x^2=0 it gives <x,x>=<1,x*x>=0, so no nonzero
 * self-adjoint (or anti-self-adjoint) nilpotent exists.  These tests check the
 * identity and the consequences exactly; the support/compactness argument that
 * turns pointwise exclusion into a positive fibre gap is recorded in the
 * mathematical results, not asserted as a finite computation.
 */
public class Task100HermitianSelectorExactTest {
    static final Rational HALF=Rational.of(1,2);
    static RationalMatrix mat(long[][] a){return Task084SpectralExtensionExactTest.mat(a);}

    static RationalDixonZ2 dixonBasis(int n) {
        Rational[] c=new Rational[128]; Arrays.fill(c,Rational.ZERO); c[2*n]=Rational.ONE;
        return RationalDixonZ2.fromVector(new RationalVector(c));
    }
    static RationalDixonZ2 task099Nilpotent() {
        Rational[] c=new Rational[128]; Arrays.fill(c,Rational.ZERO);
        c[16]=HALF; c[17]=HALF; c[32]=HALF; c[33]=HALF.negate();
        return RationalDixonZ2.fromVector(new RationalVector(c));
    }
    static RationalOctonion octonionBasis(int n) {
        Rational[] c=new Rational[8]; Arrays.fill(c,Rational.ZERO); c[n]=Rational.ONE;
        return new RationalOctonion(c);
    }
    static RationalMatrix zeroField(FiniteAlgebraFieldAction a) {
        Rational[][] f=new Rational[a.kernel().rows()][a.algebraDimension()];
        for(Rational[] row:f) Arrays.fill(row,Rational.ZERO);
        return new RationalMatrix(f);
    }

    @Test public void dixonInvolutionIsAntiMultiplicativeIsometricAndAdjointOnTheRealForm() {
        List<RationalDixonZ2> basis=new ArrayList<>();
        for(int n=0;n<64;n++) basis.add(dixonBasis(n));
        for(RationalDixonZ2 x:basis) {
            assertEquals(x,x.conjugate().conjugate());
            assertEquals(x.coordinateNormSquared(),x.conjugate().coordinateNormSquared());
            // L_x^T = L_{x*} is exactly <xy,z>=<y,x*z>
            assertEquals(x.leftMultiplicationMatrix().transpose(),x.conjugate().leftMultiplicationMatrix());
            for(RationalDixonZ2 y:basis) {
                assertEquals(x.multiply(y).conjugate(),y.conjugate().multiply(x.conjugate()));
            }
        }
    }

    @Test public void task099NullPlaneHasUnitNormSquareZeroAndExactHermitianDefects() {
        RationalDixonZ2 a=task099Nilpotent();
        assertTrue(a.multiply(a).isZero());
        assertEquals(Rational.ONE,a.coordinateNormSquared());
        assertEquals(Rational.of(2),a.hermitianDefectSquared());
        assertEquals(Rational.of(2),a.antiHermitianDefectSquared());
        assertFalse(a.isHermitian());
        assertFalse(a.isAntiHermitian());
        // the central imaginary multiple is also a unit nilpotent with the same defects
        RationalDixonZ2 ia=RationalDixonZ2.fromComplex(new RationalComplex(Rational.ZERO,Rational.ONE)).multiply(a);
        assertTrue(ia.multiply(ia).isZero());
        assertEquals(Rational.of(2),ia.hermitianDefectSquared());
        assertEquals(Rational.of(2),ia.antiHermitianDefectSquared());
        // the self-adjoint projection is nonzero and is NOT nilpotent
        RationalDixonZ2 h=a.hermitianPart();
        assertTrue(h.isHermitian());
        assertFalse(h.isZero());
        assertFalse(h.multiply(h).isZero());
    }

    @Test public void noSelfAdjointOrAntiSelfAdjointNilpotentOnTheSixtyFourDimensionalLocus() {
        // The self-adjoint locus is spanned by e_n or i_C e_n according to the sign
        // of the real involution.  Check both the basis and a rational grid.
        List<RationalDixonZ2> herm=new ArrayList<>(),anti=new ArrayList<>();
        for(int n=0;n<64;n++) {
            RationalDixonZ2 e=dixonBasis(n);
            herm.add(e.isHermitian()?e:e.hermitianPart());
            anti.add(e.isAntiHermitian()?e:e.antiHermitianPart());
        }
        for(RationalDixonZ2 e:herm) {
            if(e.multiply(e).isZero()) assertTrue(e.isZero());
        }
        for(RationalDixonZ2 e:anti) {
            if(e.multiply(e).isZero()) assertTrue(e.isZero());
        }
        // A deterministic rational grid in the first six self-adjoint directions.
        int[] coeff={-2,-1,0,1,2};
        for(int a:coeff) for(int b:coeff) for(int c:coeff) for(int d:coeff) {
            RationalDixonZ2 x=herm.get(0).scale(Rational.of(a)).add(herm.get(1).scale(Rational.of(b)))
                    .add(herm.get(2).scale(Rational.of(c))).add(herm.get(3).scale(Rational.of(d)));
            if(x.multiply(x).isZero()) assertTrue(x.isZero());
        }
    }

    @Test public void selfAdjointAndAntiSelfAdjointSubspacesOfDixonHaveDimensionSixtyFour() {
        Rational[][] plus=new Rational[128][128],minus=new Rational[128][128];
        for(int n=0;n<128;n++) {
            Rational[] c=new Rational[128]; Arrays.fill(c,Rational.ZERO); c[n]=Rational.ONE;
            RationalDixonZ2 e=RationalDixonZ2.fromVector(new RationalVector(c));
            RationalVector h=e.hermitianPart().toVector(),a=e.antiHermitianPart().toVector();
            for(int r=0;r<128;r++) { plus[r][n]=h.get(r); minus[r][n]=a.get(r); }
        }
        assertEquals(64,new RationalMatrix(plus).rank());
        assertEquals(64,new RationalMatrix(minus).rank());
        // the two loci meet only at zero, so their direct sum is the whole 128-dimensional carrier
        assertEquals(0,new RationalMatrix(plus).multiply(new RationalMatrix(minus).transpose()).rank());
    }

    @Test public void octonionSelfAdjointLocusIsTheRealLineAndTheImaginaryFibreHasEnergyFourSevenths() {
        for(int n=0;n<8;n++) {
            RationalOctonion e=octonionBasis(n);
            if(n==0) assertTrue(e.conjugate().equals(e));
            else assertFalse(e.conjugate().equals(e));
        }
        Rational[][] plus=new Rational[8][8],minus=new Rational[8][8];
        for(int n=0;n<8;n++) {
            Rational[] c=new Rational[8]; Arrays.fill(c,Rational.ZERO); c[n]=Rational.ONE;
            RationalOctonion e=new RationalOctonion(c);
            RationalOctonion h=e.add(e.conjugate()).scale(HALF),a=e.subtract(e.conjugate()).scale(HALF);
            for(int r=0;r<8;r++) { plus[r][n]=h.coordinate(r); minus[r][n]=a.coordinate(r); }
        }
        assertEquals(1,new RationalMatrix(plus).rank());
        assertEquals(7,new RationalMatrix(minus).rank());
        Rational total=Rational.ZERO;
        for(int i=1;i<8;i++) for(int si=-1;si<=1;si+=2) for(int j=1;j<8;j++) for(int sj=-1;sj<=1;sj+=2) {
            RationalOctonion x=octonionBasis(i).scale(Rational.of(si));
            RationalOctonion y=octonionBasis(j).scale(Rational.of(sj));
            RationalOctonion ac=x.multiply(y).add(y.multiply(x));
            total=total.add(ac.normSquared());
        }
        assertEquals(Rational.of(4,7),total.multiply(Rational.of(1,196)));
    }

    @Test public void orderThreeAutomorphismCommutesWithTheNativeInvolution() {
        int[] p={0,2,3,1,4,6,7,5};
        java.util.function.Function<RationalDixonZ2,RationalDixonZ2> phi=x->{
            RationalVector v=x.toVector(); Rational[] out=new Rational[128];
            for(int k=0;k<128;k++){int complex=k/2;out[2*((complex/8)*8+p[complex%8])+k%2]=v.get(k);}
            return RationalDixonZ2.fromVector(new RationalVector(out));
        };
        for(int n=0;n<64;n++) {
            RationalDixonZ2 e=dixonBasis(n);
            assertEquals(phi.apply(e.conjugate()),phi.apply(e).conjugate());
            assertTrue(phi.apply(e).isHermitian()==e.isHermitian());
        }
    }

    @Test public void embeddedBlochMeasureOnTheHermitianLocusHasExactEnergyFourThirds() {
        RationalDixonZ2 imaginaryUnit=RationalDixonZ2.fromComplex(new RationalComplex(Rational.ZERO,Rational.ONE));
        RationalDixonZ2[] points={
                imaginaryUnit.multiply(RationalDixonZ2.basis(1,0)),imaginaryUnit.multiply(RationalDixonZ2.basis(1,0)).negate(),
                imaginaryUnit.multiply(RationalDixonZ2.basis(2,0)),imaginaryUnit.multiply(RationalDixonZ2.basis(2,0)).negate(),
                imaginaryUnit.multiply(RationalDixonZ2.basis(3,0)),imaginaryUnit.multiply(RationalDixonZ2.basis(3,0)).negate()};
        Rational total=Rational.ZERO;
        for(RationalDixonZ2 x:points) for(RationalDixonZ2 y:points) {
            RationalDixonZ2 ac=x.multiply(y).add(y.multiply(x));
            total=total.add(ac.coordinateNormSquared());
        }
        assertEquals(Rational.of(4,3),total.multiply(Rational.of(1,36)));
        for(RationalDixonZ2 x:points) assertTrue(x.isHermitian());
    }

    @Test public void facadesExecuteTheSelectorOperationsOnTheSixNativeFields() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(FiniteAlgebraFieldAction a:Task086NativeLayersExactTest.six()) {
            RationalMatrix f=Task086NativeLayersExactTest.field(a,false);
            RationalMatrix defects=a.nativeInvolutionDefects(f);
            RationalMatrix projection=a.nativeHermitianProjection(f);
            RationalMatrix nullCertificate=a.nativeNullProductCertificate(f);
            RationalMatrix involutionCertificate=a.nativeInvolutionCertificate(f);
            RationalMatrix adjointCertificate=a.nativeAdjointCertificate(f);
            assertEquals(f.rows(),defects.rows());
            assertEquals(f.rows(),projection.rows());
            assertEquals(Rational.ZERO,involutionCertificate.get(0,0));
            assertEquals(Rational.ZERO,involutionCertificate.get(0,1));
            assertEquals(Rational.ZERO,involutionCertificate.get(0,2));
            assertEquals(Rational.ZERO,adjointCertificate.get(0,0));
            for(int r=0;r<f.rows();r++) {
                if(a.algebraDimension()==128) {
                    RationalDixonZ2 h=RationalDixonZ2.fromVector(projection.row(r));
                    assertTrue(h.isHermitian());
                }
                assertTrue(nullCertificate.get(r,0).signum()>=0);
                assertTrue(defects.get(r,0).signum()>=0);
                assertTrue(defects.get(r,1).signum()>=0);
            }
            assertEquals(defects,DAOModuleFlow.nativeInvolutionDefects(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(defects,TwoTierFlow.nativeInvolutionDefects(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(projection,DAOModuleFlow.nativeHermitianProjection(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(projection,TwoTierFlow.nativeHermitianProjection(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(nullCertificate,DAOModuleFlow.nativeNullProductCertificate(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(nullCertificate,TwoTierFlow.nativeNullProductCertificate(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(adjointCertificate,DAOModuleFlow.nativeAdjointCertificate(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(adjointCertificate,TwoTierFlow.nativeAdjointCertificate(m,a,f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
    }

    @Test public void selectorExcludesTheNullCircleAndKeepsTheProjectedHermitianEnergyPositive() {
        // Two-site contexts make the +/- null pair explicit.
        FiniteAlgebraFieldAction twoTier=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        Rational[][] values=new Rational[2][128];
        for(Rational[] row:values) Arrays.fill(row,Rational.ZERO);
        RationalDixonZ2 a=task099Nilpotent();
        for(int k=0;k<128;k++){values[0][k]=a.toVector().get(k);values[1][k]=a.negate().toVector().get(k);}
        RationalMatrix field=new RationalMatrix(values);
        RationalMatrix defects=twoTier.nativeInvolutionDefects(field);
        assertEquals(Rational.of(2),defects.get(0,0));
        assertEquals(Rational.of(2),defects.get(0,1));
        assertEquals(Rational.of(2),defects.get(1,0));
        assertEquals(Rational.of(2),defects.get(1,1));
        // the unrestricted anticommutator energy of the +/- null pair is zero
        assertTrue(twoTier.nativeAnticommutatorPotential(field).isZero());
        // the self-adjoint projection is nonzero and its +/- pair has positive energy
        RationalMatrix h=twoTier.nativeHermitianProjection(field);
        assertFalse(RationalDixonZ2.fromVector(h.row(0)).isZero());
        RationalMatrix selected=twoTier.nativeHermitianAnticommutatorPotential(field);
        assertTrue(selected.get(0,0).signum()>0);
        assertFalse(selected.isZero());
        // the DA/O self-adjoint locus is the real line; the centred +/-1 pair has energy 4
        FiniteAlgebraFieldAction dao=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),CCDRFinitePath.AlgebraicRoute.DAO);
        Rational[][] scalar=new Rational[2][8];
        for(Rational[] row:scalar) Arrays.fill(row,Rational.ZERO);
        scalar[0][0]=Rational.ONE; scalar[1][0]=Rational.ONE.negate();
        RationalMatrix scalarField=new RationalMatrix(scalar);
        RationalMatrix scalarPotential=dao.nativeHermitianAnticommutatorPotential(scalarField);
        Rational sum=Rational.ZERO;
        for(int i=0;i<2;i++) for(int j=0;j<2;j++) sum=sum.add(scalarPotential.get(i,j));
        assertEquals(Rational.of(4),sum.multiply(Rational.of(1,4)));
    }
}
