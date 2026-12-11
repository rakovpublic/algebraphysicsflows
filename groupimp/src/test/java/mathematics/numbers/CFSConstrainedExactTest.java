package mathematics.numbers;

import algebra.IAlgebraItem;
import algebra.imp.Algebra;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.AlgebraFlow;
import algebraflow.imp.ListAlgebraInput;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.topology.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class CFSConstrainedExactTest {
    private static RationalMatrix m(long a,long b,long d) {
        return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.of(b)},{Rational.of(b),Rational.of(d)}});
    }
    private static FiniteCausalFermionSystem system(boolean spacelike) {
        return FiniteCausalFermionSystem.of(Arrays.asList(m(2,0,-1),spacelike?m(1,2,-2):m(3,1,-1)),
                Arrays.asList(Rational.of(1,3),Rational.of(2,3)));
    }
    private static RationalVector v(long... values) {
        Rational[] result=new Rational[values.length]; for(int i=0;i<values.length;i++) result[i]=Rational.of(values[i]);
        return new RationalVector(result);
    }
    private static FiniteCausalFermionSystem shift(FiniteCausalFermionSystem s,RationalVector d,Rational t) {
        List<RationalMatrix> xs=new ArrayList<>(); List<Rational> ws=new ArrayList<>();
        for(int i=0;i<s.size();i++) {
            int k=4*i;
            RationalMatrix u=new RationalMatrix(new Rational[][]{{d.get(k+1),d.get(k+2)},{d.get(k+2),d.get(k+3)}});
            xs.add(s.operator(i).add(u.scale(t))); ws.add(s.weight(i).add(d.get(k).multiply(t)));
        }
        return FiniteCausalFermionSystem.of(xs,ws);
    }
    private static Rational value(FiniteCausalFermionSystem s,int which) {
        return which==0?s.action():which==1?s.boundednessFunctional():s.traceConstraintValue();
    }
    // Independent degree-six interpolation stencil. No jet implementation is used.
    private static Rational derivative(FiniteCausalFermionSystem s,RationalVector d,int which,int order) {
        Rational h=Rational.of(1,10000),sum=Rational.ZERO;
        int[] c=order==1?new int[]{-1,9,-45,0,45,-9,1}:new int[]{2,-27,270,-490,270,-27,2};
        for(int j=-3;j<=3;j++) sum=sum.add(value(shift(s,d,h.multiply(Rational.of(j))),which).multiply(Rational.of(c[j+3])));
        return sum.divide(h.pow(order).multiply(Rational.of(order==1?60:180)));
    }
    @Test public void simultaneousWeightOperatorJetsMatchIndependentDegreeSixInterpolation() {
        for(boolean spacelike:new boolean[]{false,true}) {
            FiniteCausalFermionSystem s=system(spacelike);
            CFSConstraintAnalysis a=new CFSConstraintAnalysis(s,s.boundednessFunctional());
            RationalVector d=v(1,1,1,0,-1,0,1,-1);
            CFSCausalActionVariation j=a.variation(d);
            assertEquals(derivative(s,d,0,1),j.firstDerivative());
            assertEquals(derivative(s,d,0,2),j.secondDerivative());
            assertEquals(derivative(s,d,1,1),j.boundednessFirstDerivative());
            assertEquals(derivative(s,d,1,2),j.boundednessSecondDerivative());
            assertEquals(derivative(s,d,2,1),j.traceFirstDerivative());
            assertEquals(derivative(s,d,2,2),j.traceSecondDerivative());
            assertEquals(Rational.ZERO,j.volumeFirstDerivative());
            assertEquals(j.firstDerivative(),a.gradients().row(0).dot(d));
        }
    }
    @Test public void projectorAndDescentHaveExactConstraintAndNormCertificates() {
        FiniteCausalFermionSystem s=system(false);
        for(Rational bound:Arrays.asList(s.boundednessFunctional(),s.boundednessFunctional().add(Rational.ONE))) {
            CFSConstraintAnalysis a=new CFSConstraintAnalysis(s,bound);
            RationalMatrix c=a.constraintJacobian(),p=a.tangentProjector();
            assertTrue(a.regular()); assertEquals(bound.equals(s.boundednessFunctional())?3:2,c.rows());
            assertEquals(p,p.transpose()); assertEquals(p,p.multiply(p)); assertTrue(c.multiply(p).isZero());
            assertEquals(a.dimension()-c.rank(),a.tangentBasis().size());
            for(RationalVector d:a.tangentBasis()) assertEquals(Rational.ZERO,c.multiply(d).dot(c.multiply(d)));
            RationalVector d=a.descentDirection();
            assertEquals(Rational.ZERO,c.multiply(d).dot(c.multiply(d)));
            assertEquals(d.dot(d).negate(),a.gradients().row(0).dot(d));
            assertTrue(d.dot(d).signum()>0);
            assertTrue(a.stationaryMultipliers().isEmpty());
        }
    }
    @Test public void equalityStationarityIsNotKktAndActiveTangentIsNotStraightFeasibility() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Collections.singletonList(m(2,0,-1)),Collections.singletonList(Rational.ONE));
        CFSConstraintAnalysis a=new CFSConstraintAnalysis(s,Rational.of(25));
        assertTrue(a.regular()); assertTrue(a.stationaryMultipliers().isUnique());
        RationalVector lambda=a.stationaryMultipliers().particular();
        assertEquals(Rational.of(-1,10),lambda.get(2));
        assertFalse(a.kktMultiplier(lambda)); // upper-bound multiplier has the wrong sign
        assertEquals(Rational.ZERO,a.descentDirection().dot(a.descentDirection()));
        RationalVector rotation=v(0,0,1,0);
        assertEquals(Rational.ZERO,a.constraintJacobian().multiply(rotation).dot(a.constraintJacobian().multiply(rotation)));
        assertNotEquals(s.boundednessFunctional(),shift(s,rotation,Rational.of(1,100)).boundednessFunctional());
        // Rotation is feasible via orthogonal conjugation, NOT via its straight tangent line.
        RationalMatrix q=new RationalMatrix(new Rational[][]{{Rational.of(99,101),Rational.of(-20,101)},
                {Rational.of(20,101),Rational.of(99,101)}});
        FiniteCausalFermionSystem rotated=FiniteCausalFermionSystem.of(Collections.singletonList(q.multiply(s.operator(0)).multiply(q.transpose())),s.weights());
        assertEquals(s.boundednessFunctional(),rotated.boundednessFunctional());
        assertEquals(s.traceConstraintValue(),rotated.traceConstraintValue()); assertEquals(s.action(),rotated.action());
    }
    @Test public void polarizedHessianIncludesMixedWeightTraceAndBoundednessTerms() {
        FiniteCausalFermionSystem s=system(true); CFSConstraintAnalysis a=new CFSConstraintAnalysis(s,s.boundednessFunctional());
        RationalVector lambda=v(7,2,3),d=v(1,1,1,0,-1,0,1,-1);
        RationalMatrix h=a.lagrangianHessian(lambda);
        assertEquals(h,h.transpose());
        Rational expected=derivative(s,d,0,2).add(derivative(s,d,2,2).multiply(Rational.of(2)))
                .add(derivative(s,d,1,2).multiply(Rational.of(3)));
        assertEquals(expected,d.dot(h.multiply(d)));
        assertEquals(h,a.lagrangianHessian(v(0,2,3))); // volume is linear
    }
    @Test public void invalidBoundaryAndDimensionCasesFailWithoutVacuumClaims() {
        FiniteCausalFermionSystem s=system(false);
        assertThrows(MathFailure.class,()->new CFSConstraintAnalysis(s,Rational.ZERO));
        assertThrows(MathFailure.class,()->new CFSConstraintAnalysis(FiniteCausalFermionSystem.model(),Rational.of(100)));
        FiniteCausalFermionSystem zeroWeight=FiniteCausalFermionSystem.of(s.operators(),Arrays.asList(Rational.ZERO,Rational.ONE));
        assertThrows(MathFailure.class,()->new CFSConstraintAnalysis(zeroWeight,Rational.of(1000)));
        CFSConstraintAnalysis a=new CFSConstraintAnalysis(s,s.boundednessFunctional());
        assertThrows(MathFailure.class,()->a.variation(v(1)));
        assertThrows(MathFailure.class,()->a.kktMultiplier(v(1)));
        assertThrows(MathFailure.class,()->a.lagrangianHessian(v(1)));
        assertFalse(a.kktMultiplier(v(0,0,0)));
    }
    private static <T> AlgebraFlow<T> flow(ConcreteMathematics math,Algebra<T> carrier,T x) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(carrier,Collections.singletonList(x)),math,carrier.getAlgebraName());
    }
    @Test public void everyConstrainedOperationUsesOriginalMathToolItemsAndTypedFlows() {
        ConcreteMathematics math=new ConcreteMathematics(); FiniteCausalFermionSystem s=system(false);
        CFSConstraintAnalysis a=new CFSConstraintAnalysis(s,s.boundednessFunctional());
        Algebra<CFSConstraintAnalysis> carrier=math.ccdrFinitePaths.cfsConstraints;
        assertSame(carrier,math.mathTool.getAlgebra("CFSConstraintAnalysis"));
        String[] names={"cfs-constraint-gradients","cfs-constraint-jacobian","cfs-tangent-projector"};
        RationalMatrix[] expected={a.gradients(),a.constraintJacobian(),a.tangentProjector()};
        for(int i=0;i<names.length;i++) {
            String id="CCDRFinitePath."+names[i];
            assertEquals(expected[i],flow(math,carrier,a).<RationalMatrix>performAlgebraTransfer(id).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            assertEquals(expected[i],carrier.buildAlgebraItem(a).<RationalMatrix>performAlgebraTransfer(id).perform().getResult());
        }
        assertEquals(a.descentDirection(),flow(math,carrier,a).<RationalVector>performAlgebraTransfer("CCDRFinitePath.cfs-descent-direction").<RationalVector>collectAlgebraItems().get(0).getResult());
        assertEquals(a.stationaryMultipliers(),flow(math,carrier,a).<RationalAffineSpace>performAlgebraTransfer("CCDRFinitePath.cfs-stationary-multipliers").<RationalAffineSpace>collectAlgebraItems().get(0).getResult());
        assertEquals(a.regular(),flow(math,carrier,a).<Boolean>performAlgebraTransfer("CCDRFinitePath.cfs-constraint-regular").<Boolean>collectAlgebraItems().get(0).getResult());
        List<IAlgebraItem<RationalVector>> basis=flow(math,carrier,a).<RationalVector>performFlatAlgebraTransfer("CCDRFinitePath.cfs-tangent-basis").collectAlgebraItems();
        assertEquals(a.tangentBasis().size(),basis.size()); for(int i=0;i<basis.size();i++) assertEquals(a.tangentBasis().get(i),basis.get(i).getResult());
        RationalVector lambda=v(0,0,0);
        assertEquals(a.kktMultiplier(lambda),flow(math,carrier,a).<Boolean,RationalVector>performAlgebraUnsafe("CCDRFinitePath.cfs-kkt-multiplier",lambda).<Boolean>collectAlgebraItems().get(0).getResult());
        assertEquals(a.lagrangianHessian(lambda),flow(math,carrier,a).<RationalMatrix,RationalVector>performAlgebraUnsafe("CCDRFinitePath.cfs-lagrangian-hessian",lambda).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        CFSCausalActionVariation j=a.variation(v(1,1,1,0,-1,0,1,-1));
        String[] jets={"cfs-boundedness-first-variation","cfs-boundedness-second-variation","cfs-volume-first-variation","cfs-trace-first-variation","cfs-trace-second-variation"};
        Rational[] values={j.boundednessFirstDerivative(),j.boundednessSecondDerivative(),j.volumeFirstDerivative(),j.traceFirstDerivative(),j.traceSecondDerivative()};
        for(int i=0;i<jets.length;i++) assertEquals(values[i],flow(math,math.ccdrFinitePaths.cfsOperatorVariations,j).<Rational>performAlgebraTransfer("CCDRFinitePath."+jets[i]).<Rational>collectAlgebraItems().get(0).getResult());
    }
}
