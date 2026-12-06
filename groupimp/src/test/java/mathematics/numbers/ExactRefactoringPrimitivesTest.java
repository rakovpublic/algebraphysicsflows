package mathematics.numbers;

import mathematics.linear.*;
import mathematics.topology.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class ExactRefactoringPrimitivesTest {
    @Test public void incrementalKernelAgreesWithDenseRowReductionIncludingDependentRows() {
        Rational[][] rows={{Rational.ONE,Rational.of(2),Rational.of(3)},{Rational.of(2),Rational.of(4),Rational.of(6)},{Rational.ZERO,Rational.ONE,Rational.ONE}};
        RationalHomogeneousSystem streamed=new RationalHomogeneousSystem(3);
        assertTrue(streamed.add(rows[0])); assertFalse(streamed.add(rows[1])); assertTrue(streamed.add(rows[2]));
        assertEquals(new RationalMatrix(rows).nullspace(),streamed.nullspace());
        assertTrue(streamed.annihilates(new Rational[]{Rational.of(-1),Rational.of(-1),Rational.ONE}));
        assertFalse(streamed.annihilates(new Rational[]{Rational.ONE,Rational.ZERO,Rational.ZERO}));
    }
    @Test public void affineMapFixedPointResidualAndJacobianAreExact() {
        RationalMatrix a=new RationalMatrix(new Rational[][]{{Rational.of(1,2),Rational.ZERO},{Rational.ZERO,Rational.of(2)}});
        CDTRenormalizationGroup rg=new CDTRenormalizationGroup(a,new RationalVector(Rational.ONE,Rational.of(3)),"supplied test couplings (g1,g2)","one explicitly supplied discrete step; not CDT-derived");
        RationalVector fixed=new RationalVector(Rational.of(2),Rational.of(-3));
        assertEquals(fixed,rg.fixedPoints().particular()); assertEquals(fixed,rg.step(fixed));
        assertEquals(a,rg.jacobian()); assertEquals(CDTRenormalizationGroup.Stability.SADDLE,rg.stability());
    }
    @Test public void nonemptyGeometryDoesNotProveRGOrContinuum() {
        List<RationalMatrix> geometry=Collections.singletonList(RationalMatrix.identity(2));
        CDTRenormalizationGroup rg=new CDTRenormalizationGroup(geometry);
        assertEquals(CDTRenormalizationGroup.Status.UNRESOLVED,rg.status());
        assertThrows(MathFailure.class,rg::findFixedPoint);
        assertThrows(MathFailure.class,()->new CDTContinuumPrerequisites(geometry).hasContinuumScalingLimit());
    }
    @Test public void finiteChiralityRequiresExplicitDiracAndGradingData() {
        assertThrows(MathFailure.class,()->new MatterChiralityAudit().isChiral());
        RationalMatrix gamma=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.of(-1)}});
        RationalMatrix dirac=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE},{Rational.ONE,Rational.ZERO}});
        MatterChiralityAudit paired=new MatterChiralityAudit(dirac,gamma);
        assertEquals(0,paired.finiteKernelIndex()); assertTrue(paired.verifyZeroModeChirality()); assertFalse(paired.isChiral());
        RationalMatrix zero=dirac.scale(Rational.ZERO);
        MatterChiralityAudit graded=new MatterChiralityAudit(zero,RationalMatrix.identity(2));
        assertEquals(2,graded.finiteKernelIndex()); assertEquals(2,graded.zeroModeDimension(1)); assertEquals(0,graded.zeroModeDimension(-1));
        assertTrue(graded.verifyZeroModeChirality());
        assertThrows(IllegalArgumentException.class,()->new MatterChiralityAudit(dirac,RationalMatrix.identity(2)));
        assertThrows(MathFailure.class,()->new CSTContinuumPrerequisites(Collections.singletonList(dirac)).hasContinuumScalingLimit());
        assertThrows(MathFailure.class,()->new CFSContinuumPrerequisites(Collections.singletonList(dirac)).hasContinuumScalingLimit());
    }
    @Test public void nativeOperatorDescentVerifiesIntertwiningAndRejectsKernelLeakage() {
        RationalMatrix f=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO}});
        RationalMatrix good=new RationalMatrix(new Rational[][]{{Rational.of(2),Rational.ZERO},{Rational.ONE,Rational.of(3)}});
        RationalMatrix bad=new RationalMatrix(new Rational[][]{{Rational.of(2),Rational.ONE},{Rational.ZERO,Rational.of(3)}});
        assertTrue(RationalOperatorDescent.descends(f,good));
        assertFalse(RationalOperatorDescent.descends(f,bad));
        assertThrows(MathFailure.class,()->RationalOperatorDescent.induced(f,bad));
        RationalMatrix induced=RationalOperatorDescent.induced(f,good);
        assertEquals(Rational.of(2),induced.get(0,0)); assertEquals(f.multiply(good),induced.multiply(f));
        algebra.concrete.ConcreteMathematics math=new algebra.concrete.ConcreteMathematics();
        RationalMatrix actual=math.flow(math.rectangularMatrices,Collections.singletonList(f)).performOperation("descend-operator",good)
                .<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(induced,actual);
        assertEquals(Boolean.FALSE,math.rectangularMatrices.algebra().buildAlgebraItem(f).<Boolean>performCustomResultOperation("operator-descends",bad).getResult());
        RationalMatrix injection=new RationalMatrix(new Rational[][]{{Rational.ONE},{Rational.ZERO}});
        RationalMatrix scalar=new RationalMatrix(new Rational[][]{{Rational.of(3)}});
        assertFalse(RationalOperatorDescent.unique(injection));
        assertEquals(injection.multiply(scalar),RationalOperatorDescent.induced(injection,scalar).multiply(injection));
    }
    @Test public void suppliedAffineRGOperationsAreRegisteredWithoutClaimingACdtDerivation() {
        algebra.concrete.ConcreteMathematics math=new algebra.concrete.ConcreteMathematics();
        RationalMatrix a=new RationalMatrix(new Rational[][]{{Rational.of(1,2)}});
        CDTRenormalizationGroup rg=new CDTRenormalizationGroup(a,new RationalVector(Rational.ONE),"g","explicit supplied coarse-graining step");
        algebra.IAlgebraItem<CDTRenormalizationGroup> item=math.ccdrFinitePaths.suppliedRGMaps.buildAlgebraItem(rg);
        assertEquals(new RationalVector(Rational.of(2)),item.<RationalAffineSpace>performAlgebraTransfer("CCDRFinitePath.rg-fixed-points").getResult().particular());
        assertEquals(a,item.<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.rg-jacobian").getResult());
        assertEquals(new RationalVector(Rational.of(3)),item.performLeftProjectionOperation("CCDRFinitePath.rg-step",new RationalVector(Rational.of(4))).getResult());
    }
    @Test public void affineMapsCanHaveNoFixedPointsOrAnEntireFixedSet() {
        CDTRenormalizationGroup translation=new CDTRenormalizationGroup(RationalMatrix.identity(1),new RationalVector(Rational.ONE),"g","one step");
        assertEquals(CDTRenormalizationGroup.Status.NO_FIXED_POINT,translation.status());
        CDTRenormalizationGroup identity=new CDTRenormalizationGroup(RationalMatrix.identity(1),new RationalVector(Rational.ZERO),"g","one step");
        assertEquals(1,identity.fixedPoints().dimension());
        assertEquals(CDTRenormalizationGroup.Stability.NONHYPERBOLIC,identity.stability());
    }
}
