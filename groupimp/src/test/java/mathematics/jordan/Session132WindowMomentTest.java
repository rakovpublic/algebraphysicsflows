package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.ConstrainedEvolutionSystem;
import mathematics.topology.DeclaredWindowMomentBalance;
import mathematics.topology.SourceMechanismCertificate;
import mathematics.topology.S100Results.OccupancyTensorResult;
import mathematics.topology.TriggerCascadeAdmission;
import mathematics.topology.CertifiedResult;
import mathematics.topology.LocalTransitionRequest;
import mathematics.topology.TransitionState;
import mathematics.topology.UpdateLaw;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class Session132WindowMomentTest {
    private static Rational[] q(long... a){return Arrays.stream(a).mapToObj(Rational::of).toArray(Rational[]::new);}
    private final ConcreteMathematics math=new ConcreteMathematics();
    private final String op=Session107TypedGraph.NODES.get("declared-window-moment-balance-s132").algebra;

    private ConstrainedEvolutionSystem state(){
        return Session105TypedGraph.transfer(math,math.finiteVectors.algebra(),new RationalVector(q(2,5,1,1,1,1,14)),
            "CCDRFinitePath.fold-event-system",ConstrainedEvolutionSystem.class);
    }
    private DeclaredWindowMomentBalance.Request input(ConstrainedEvolutionSystem state,SourceMechanismCertificate audit,long... partial){
        return new DeclaredWindowMomentBalance.Request(state,audit,Rational.ZERO,Rational.ONE,Rational.ONE,Rational.of(2),
            q(1,1),q(partial),q(1,3,1),q(5,3));
    }
    private DeclaredWindowMomentBalance run(DeclaredWindowMomentBalance.Request in){
        return Session105TypedGraph.transfer(math,math.nativeLocalDynamics.windowMomentInputs,in,op,DeclaredWindowMomentBalance.class);
    }

    @Test public void movingMomentBudgetDoesNotConfuseIntegratedAgreementWithLocalLaw(){
        var alg=math.nativeLocalDynamics;
        var state=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(state,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var out=run(input(state,audit,2,1));
        assertSame(state,out.parents.state);
        assertSame(audit,out.parents.audit);
        assertFalse(audit.nativeEvent());
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY,out.status);
        var values=new Rational[]{Rational.of(3,2),Rational.of(5,6),Rational.of(7,12)};
        var rates=new Rational[]{Rational.of(11,2),Rational.of(16,3),Rational.of(59,12)};
        for(int k=0;k<3;k++)assertEquals(new DeclaredWindowMomentBalance.Moment(values[k],rates[k],rates[k]),out.moment(k));
        var mismatch=run(input(state,audit,1,13,-30,20));
        for(int k=0;k<3;k++)assertEquals(out.moment(k),mismatch.moment(k));
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY_FAILS,mismatch.status);
        assertEquals(0,mismatch.residualDegree);
        assertEquals(Rational.of(-1),mismatch.residualCoefficient);
        var lookalike=state();
        assertNotSame(state,lookalike);
        assertEquals(state.name,lookalike.name);
        assertThrows(IllegalArgumentException.class,()->input(lookalike,audit,2,1));
        assertEquals(DeclaredWindowMomentBalance.CenteredStatus.LOCAL_IDENTITY_REQUIRED,mismatch.centered.status());
        assertNull(mismatch.centered.centeredSecondRate());
        assertEquals(Rational.of(40,243),out.centered.centeredSecondRate());
    }

    @Test public void centeredTangentRejectsZeroTotalAndIsInvariantUnderTranslationAndScaling(){
        var alg=math.nativeLocalDynamics;
        var state=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(state,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var z=Rational.ZERO;var one=Rational.ONE;var velocity=Rational.of(2);
        var shift=run(new DeclaredWindowMomentBalance.Request(state,audit,z,one,velocity,velocity,q(1,1),q(-2),q(2,2),q(0)));
        var scale=run(new DeclaredWindowMomentBalance.Request(state,audit,z,one,z,z,q(1,1),q(3,3),q(0),q(3,3)));
        var empty=run(new DeclaredWindowMomentBalance.Request(state,audit,z,one,z,z,q(-1,2),q(0),q(0),q(0)));
        var status=DeclaredWindowMomentBalance.CenteredStatus.DECLARED_CENTERED_TANGENT;
        assertEquals(new DeclaredWindowMomentBalance.Centered(status,Rational.of(5,9),velocity,Rational.of(13,162),z),shift.centered);
        assertEquals(new DeclaredWindowMomentBalance.Centered(status,Rational.of(5,9),z,Rational.of(13,162),z),scale.centered);
        assertEquals(DeclaredWindowMomentBalance.CenteredStatus.POSITIVE_TOTAL_REQUIRED,empty.centered.status());
        assertNull(empty.centered.mean());
    }

    @Test public void declaredClockPreservesSnapshotLocalDefectAndSameParent(){
        var alg=math.nativeLocalDynamics;
        var state=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(state,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var key=Session107TypedGraph.NODES.get("declared-window-clock-comparison-s132").algebra;
        var f=Rational.of(3,2);
        var baseline=run(input(state,audit,2,1));
        var in=new DeclaredWindowMomentBalance.ClockRequest(baseline,f);
        var out=Session105TypedGraph.transfer(math,alg.windowClockInputs,in,key,DeclaredWindowMomentBalance.ClockComparison.class);
        assertSame(baseline,out.parents.baseline());
        assertSame(state,out.transformed.parents.state);
        assertSame(audit,out.transformed.parents.audit);
        assertEquals(Rational.of(20,81),out.transformed.centered.centeredSecondRate());
        assertEquals(Rational.of(33,4),out.transformed.moment(0).budgetRate());
        var bad=run(input(state,audit,1,13,-30,20));
        var transformed=Session105TypedGraph.transfer(math,alg.windowClockInputs,new DeclaredWindowMomentBalance.ClockRequest(bad,f),
            key,DeclaredWindowMomentBalance.ClockComparison.class).transformed;
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY_FAILS,transformed.status);
        assertEquals(Rational.of(-3,2),transformed.residualCoefficient);
        assertThrows(IllegalArgumentException.class,()->new DeclaredWindowMomentBalance.ClockRequest(baseline,Rational.ZERO));
    }

    private TransitionState endpointStep(UpdateLaw law,Rational left,Rational right,Rational step){
        return Session105TypedGraph.transfer(math,math.nativeLocalDynamics.requests(),LocalTransitionRequest.unconstrained(law,
            new RationalVector(left,right),step),"NativeLocalDynamics.transition-apply",TransitionState.class);
    }
    private DeclaredWindowMomentBalance.WindowStep compareStep(DeclaredWindowMomentBalance.ClockComparison clock,
                                                               TransitionState a,TransitionState b,boolean constant){
        var key=Session107TypedGraph.NODES.get("declared-window-step-s132").algebra;
        return Session105TypedGraph.transfer(math,math.nativeLocalDynamics.windowStepInputs,
            new DeclaredWindowMomentBalance.WindowStepRequest(clock,a,b,constant),key,DeclaredWindowMomentBalance.WindowStep.class);
    }
    @Test public void pointwiseClockAndOrderingCannotEstablishTheFiniteEndpointStep(){
        var alg=math.nativeLocalDynamics;
        var s=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var moment=run(input(s,audit,2,1));
        var f=Rational.of(3,2);var z=Rational.ZERO;var o=Rational.ONE;
        var clock=Session105TypedGraph.transfer(math,alg.windowClockInputs,new DeclaredWindowMomentBalance.ClockRequest(moment,f),
            Session107TypedGraph.NODES.get("declared-window-clock-comparison-s132").algebra,DeclaredWindowMomentBalance.ClockComparison.class);
        var oldLaw=UpdateLaw.translation(s.name,new RationalVector(o,Rational.of(2)));
        var newLaw=UpdateLaw.translation(s.name,new RationalVector(f,Rational.of(3)));
        var a=endpointStep(oldLaw,z,o,Rational.of(3));
        var b=endpointStep(newLaw,z,o,Rational.of(2));
        var agree=compareStep(clock,a,b,true);
        assertEquals(DeclaredWindowMomentBalance.WindowStep.Status.DECLARED_ENDPOINT_STEPS_AGREE,agree.status);
        assertSame(a,agree.parents.oldClock());
        assertSame(moment,agree.parents.clock().parents.baseline());
        assertEquals(new RationalVector(Rational.of(3),Rational.of(7)),b.postState);
        assertFalse(a.nativeTransition());
        assertEquals(DeclaredWindowMomentBalance.WindowStep.Status.POINTWISE_RATE_ONLY,compareStep(clock,a,b,false).status);
        assertEquals(DeclaredWindowMomentBalance.WindowStep.Status.STEP_PARAMETER_MISMATCH,compareStep(clock,a,endpointStep(newLaw,z,o,o),true).status);
        assertEquals(DeclaredWindowMomentBalance.WindowStep.Status.ENDPOINT_VELOCITIES_MISMATCH,compareStep(clock,a,endpointStep(oldLaw,z,o,o),true).status);
        var missing=UpdateLaw.missing(UpdateLaw.Evidence.MONOTONE_ORDER_ONLY,s.name,2,CertifiedResult.sha256("ordering-only test control"),java.util.List.of());
        assertEquals(DeclaredWindowMomentBalance.WindowStep.Status.ENDPOINT_UPDATE_ABSENT,compareStep(clock,a,endpointStep(missing,z,o,o),true).status);
        var closing=run(new DeclaredWindowMomentBalance.Request(s,audit,z,o,o,z,q(1,1),q(2,1),q(1,3,1),q(5,3)));
        var closeClock=DeclaredWindowMomentBalance.compareClock(new DeclaredWindowMomentBalance.ClockRequest(closing,f));
        var cl1=endpointStep(UpdateLaw.translation(s.name,new RationalVector(o,z)),z,o,o);
        var cl2=endpointStep(UpdateLaw.translation(s.name,new RationalVector(f,z)),z,o,Rational.of(2,3));
        assertEquals(DeclaredWindowMomentBalance.WindowStep.Status.WINDOW_COLLAPSES,compareStep(closeClock,cl1,cl2,true).status);
    }

    @Test public void samePointwiseClockRateCanGiveDifferentPositiveIntervalMaps(){
        var alg=math.nativeLocalDynamics;
        var s=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var baseline=run(input(s,audit,2,1));
        var f=Rational.of(3,2);
        var clock=DeclaredWindowMomentBalance.compareClock(new DeclaredWindowMomentBalance.ClockRequest(baseline,f));
        var key=Session107TypedGraph.NODES.get("declared-affine-clock-step-s132").algebra;
        for(int sign:new int[]{-1,0,1}){
            var req=new DeclaredWindowMomentBalance.AffineClockStepRequest(clock,Rational.of(sign,2),Rational.of(2));
            var step=Session105TypedGraph.transfer(math,alg.affineClockStepInputs,req,key,DeclaredWindowMomentBalance.AffineClockStep.class);
            assertSame(clock,step.parents.clock());
            assertEquals(DeclaredWindowMomentBalance.AffineClockStep.Status.DECLARED_AFFINE_CLOCK_STEP,step.status);
            assertEquals(Rational.of(3+sign),step.integratedOldDuration);
            assertEquals(Rational.of(3),step.frozenOldDuration);
            assertEquals(Rational.of(sign),step.defectLeft);
            assertEquals(Rational.of(2*sign),step.defectRight);
            var actual=endpointStep(UpdateLaw.translation(s.name,new RationalVector(Rational.ONE,Rational.of(2))),
                Rational.ZERO,Rational.ONE,step.integratedOldDuration);
            assertEquals(actual.postState,new RationalVector(step.newLeft,step.newRight));
        }
        var bad=new DeclaredWindowMomentBalance.AffineClockStepRequest(clock,Rational.of(-3,4),Rational.of(2));
        var blocked=Session105TypedGraph.transfer(math,alg.affineClockStepInputs,bad,key,DeclaredWindowMomentBalance.AffineClockStep.class);
        assertEquals(DeclaredWindowMomentBalance.AffineClockStep.Status.NONPOSITIVE_RATE,blocked.status);
        assertNull(blocked.integratedOldDuration);
        assertFalse(audit.nativeEvent());
    }

    @Test public void changingMeasureCannotBeFrozenInTheLocalBudget(){
        var alg=math.nativeLocalDynamics;
        var s=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var z=Rational.ZERO;
        var scalar=new DeclaredWindowMomentBalance.Request(s,audit,z,Rational.ONE,z,z,q(1),q(0),q(0),q(1));
        var key=Session107TypedGraph.NODES.get("declared-weighted-window-moments-s132").algebra;
        var req=new DeclaredWindowMomentBalance.WeightedRequest(scalar,q(1,1),q(1,1));
        var weighted=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,req,key,DeclaredWindowMomentBalance.Weighted.class);
        assertSame(scalar,weighted.parents.scalar);
        assertSame(audit,weighted.weighted.parents.audit);
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY,weighted.weighted.status);
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY_FAILS,weighted.frozenWeightTangent.status);
        var exact=new Rational[]{Rational.of(3,2),Rational.of(5,6),Rational.of(7,12)};
        for(int k=0;k<3;k++){
            assertEquals(new DeclaredWindowMomentBalance.Moment(exact[k],exact[k],exact[k]),weighted.weighted.moment(k));
            assertEquals(new DeclaredWindowMomentBalance.Moment(exact[k],z,exact[k]),weighted.frozenWeightTangent.moment(k));
        }
        assertEquals(z,weighted.weighted.centered.centeredSecondRate());
        var touch=new DeclaredWindowMomentBalance.WeightedRequest(scalar,q(1,-4,4),q(0));
        var refused=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,touch,key,DeclaredWindowMomentBalance.Weighted.class);
        assertEquals(DeclaredWindowMomentBalance.Weighted.Status.NONPOSITIVE_MEASURE_WEIGHT,refused.status);
        assertNull(refused.weighted);
    }

    @Test public void measureAndClockSquareRequiresScalingTheMeasureTangent(){
        var alg=math.nativeLocalDynamics;
        var s=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var z=Rational.ZERO;
        var scalar=new DeclaredWindowMomentBalance.Request(s,audit,z,Rational.ONE,z,z,q(1),q(0),q(0),q(1));
        var weighted=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,new DeclaredWindowMomentBalance.WeightedRequest(scalar,q(1,1),q(1,1)),
            Session107TypedGraph.NODES.get("declared-weighted-window-moments-s132").algebra,DeclaredWindowMomentBalance.Weighted.class);
        var sq=Session105TypedGraph.transfer(math,alg.weightedClockInputs,new DeclaredWindowMomentBalance.WeightedClockRequest(weighted,Rational.of(3,2)),
            Session107TypedGraph.NODES.get("declared-weighted-clock-square-s132").algebra,DeclaredWindowMomentBalance.WeightedClockSquare.class);
        assertSame(weighted,sq.parents.baseline());
        assertSame(audit,sq.clockThenWeight.weighted.parents.audit);
        for(int k=0;k<3;k++)assertEquals(sq.clockThenWeight.weighted.moment(k),sq.weightThenClock.transformed.moment(k));
        assertEquals(Rational.of(9,4),sq.clockThenWeight.weighted.moment(0).directRate());
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY_FAILS,sq.clockWithUnscaledMeasureRate.weighted.status);
        assertEquals(Rational.of(-1,2),sq.clockWithUnscaledMeasureRate.weighted.residualCoefficient);
    }

    @Test public void affineChartMovesTheFluxWithItsJacobianAndChangesCenteredMomentUnits(){
        var alg=math.nativeLocalDynamics;
        var s=state();
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var scalar=new DeclaredWindowMomentBalance.Request(s,audit,Rational.ZERO,Rational.ONE,Rational.ONE,Rational.of(2),q(1),q(0),q(1,1),q(3));
        var baseline=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,new DeclaredWindowMomentBalance.WeightedRequest(scalar,q(1,1),q(1,1)),
            Session107TypedGraph.NODES.get("declared-weighted-window-moments-s132").algebra,DeclaredWindowMomentBalance.Weighted.class);
        var a=Rational.of(3,2);var b=Rational.of(-2);
        var square=Session105TypedGraph.transfer(math,alg.spatialAffineInputs,new DeclaredWindowMomentBalance.SpatialAffineRequest(baseline,a,b),
            Session107TypedGraph.NODES.get("declared-window-spatial-affine-s132").algebra,DeclaredWindowMomentBalance.SpatialAffineSquare.class);
        assertSame(baseline,square.parents.baseline());
        assertSame(s,square.transformed.parents.scalar.state);
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY,square.transformed.weighted.status);
        assertEquals(Rational.of(-7,6),square.transformed.weighted.centered.mean());
        assertEquals(Rational.of(13,72),square.transformed.weighted.centered.centeredSecond());
        var c=baseline.weighted.centered.centeredSecondRate();
        assertNotEquals(Rational.ZERO,c);
        assertEquals(Rational.of(9,4).multiply(c),square.transformed.weighted.centered.centeredSecondRate());
        assertEquals(Rational.of(-2),square.transformed.parents.scalar.left);
        assertEquals(Rational.of(-1,2),square.transformed.parents.scalar.right);
        assertThrows(IllegalArgumentException.class,()->new DeclaredWindowMomentBalance.SpatialAffineRequest(baseline,a.negate(),b));
    }

    @Test public void identicalRawMomentsDoNotIdentifyTheUniformMarginal(){
        var alg=math.nativeLocalDynamics;
        var s=state();var z=Rational.ZERO;var o=Rational.ONE;
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var box=Session105TypedGraph.transfer(math,math.finiteVectors.algebra(),
            new mathematics.linear.RationalVector(q(2,1,2,1,2,1)),Session107TypedGraph.NODES.get("fold-uniform-occupancy-refinement-s132").algebra,
            mathematics.topology.OccupancySelectionTheory.UniformRefinement.class);
        var uniform=new DeclaredWindowMomentBalance.Request(s,audit,z,o,z,z,q(2),q(0),q(0),q(0));
        // 2+P3(2x-1), positive throughout [0,1] and orthogonal perturbation to 1,x,x².
        var perturbed=new DeclaredWindowMomentBalance.Request(s,audit,z,o,z,z,q(1,12,-30,20),q(0),q(0),q(0));
        var key=Session107TypedGraph.NODES.get("declared-uniform-marginal-s132").algebra;
        var expected=new Rational[]{Rational.of(2),o,Rational.of(2,3)};
        for(var input:java.util.List.of(uniform,perturbed)){
            var w=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,new DeclaredWindowMomentBalance.WeightedRequest(input,q(1),q(0)),
                Session107TypedGraph.NODES.get("declared-weighted-window-moments-s132").algebra,DeclaredWindowMomentBalance.Weighted.class);
            var cmp=Session105TypedGraph.transfer(math,alg.uniformMarginalInputs,new DeclaredWindowMomentBalance.UniformMarginalRequest(w,box,0,z),
                key,DeclaredWindowMomentBalance.UniformMarginalComparison.class);
            assertSame(w,cmp.parents.window());assertSame(box,cmp.parents.refinement());assertSame(audit,w.parents.scalar.audit);
            for(int k=0;k<3;k++){assertEquals(expected[k],cmp.boxMoment(k));assertEquals(expected[k],w.weighted.moment(k).value());}
            assertEquals(input==uniform?"STATIC_MARGINAL_MATCH":"MOMENTS_MATCH_DENSITY_DIFFERS",cmp.status.name());
            var shifted=Session105TypedGraph.transfer(math,alg.uniformMarginalInputs,new DeclaredWindowMomentBalance.UniformMarginalRequest(w,box,0,o),
                key,DeclaredWindowMomentBalance.UniformMarginalComparison.class);
            assertEquals("WINDOW_MISMATCH",shifted.status.name());
        }
    }

    @Test public void exactStaticMarginalDoesNotIdentifyTheLocalTangent(){
        var alg=math.nativeLocalDynamics;
        var s=state();var z=Rational.ZERO;var o=Rational.ONE;
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,null),
            SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var box=Session105TypedGraph.transfer(math,math.finiteVectors.algebra(),
            new mathematics.linear.RationalVector(q(2,1,2,1,2,1)),Session107TypedGraph.NODES.get("fold-uniform-occupancy-refinement-s132").algebra,
            mathematics.topology.OccupancySelectionTheory.UniformRefinement.class);
        var tangents=java.util.List.of(q(0),q(0,0,1));
        for(int i=0;i<tangents.size();i++){
            var t=tangents.get(i);
            var input=new DeclaredWindowMomentBalance.Request(s,audit,z,o,z,z,q(2),t,q(0),t);
            var w=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,new DeclaredWindowMomentBalance.WeightedRequest(input,q(1),q(0)),
                Session107TypedGraph.NODES.get("declared-weighted-window-moments-s132").algebra,DeclaredWindowMomentBalance.Weighted.class);
            var cmp=Session105TypedGraph.transfer(math,alg.uniformMarginalInputs,new DeclaredWindowMomentBalance.UniformMarginalRequest(w,box,0,z),
                Session107TypedGraph.NODES.get("declared-uniform-marginal-s132").algebra,DeclaredWindowMomentBalance.UniformMarginalComparison.class);
            assertSame(box,cmp.parents.refinement());assertSame(audit,cmp.parents.window().parents.scalar.audit);
            assertEquals("STATIC_MARGINAL_MATCH",cmp.status.name());
            assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY,w.weighted.status);
            assertEquals(i==0?z:Rational.of(1,3),w.weighted.moment(0).directRate());
            assertEquals(i==0?z:Rational.of(1,360),w.weighted.centered.centeredSecondRate());
        }
    }

    private DeclaredWindowMomentBalance.WeightedClockSquare clockSquare(DeclaredWindowMomentBalance.Weighted baseline,Rational rate){
        return Session105TypedGraph.transfer(math,math.nativeLocalDynamics.weightedClockInputs,new DeclaredWindowMomentBalance.WeightedClockRequest(baseline,rate),
            Session107TypedGraph.NODES.get("declared-weighted-clock-square-s132").algebra,DeclaredWindowMomentBalance.WeightedClockSquare.class);
    }
    private DeclaredWindowMomentBalance.SpatialAffineSquare spatialSquare(DeclaredWindowMomentBalance.Weighted baseline,Rational a,Rational b){
        return Session105TypedGraph.transfer(math,math.nativeLocalDynamics.spatialAffineInputs,new DeclaredWindowMomentBalance.SpatialAffineRequest(baseline,a,b),
            Session107TypedGraph.NODES.get("declared-window-spatial-affine-s132").algebra,DeclaredWindowMomentBalance.SpatialAffineSquare.class);
    }
    @Test public void declaredSpatialAndClockComparisonsCommuteWithoutChangingSourceAdmission(){
        var alg=math.nativeLocalDynamics;
        var s=state();
        var req=new SourceMechanismCertificate.Request(s,null,null);
        var audit=Session105TypedGraph.transfer(math,alg.mechanismInputs(),req,SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var reset=Session105TypedGraph.transfer(math,alg.mechanismInputs(),req,SourceMechanismCertificate.RESET,SourceMechanismCertificate.class);
        var scalar=new DeclaredWindowMomentBalance.Request(s,audit,Rational.ZERO,Rational.ONE,Rational.ONE,Rational.of(2),q(1),q(0),q(1,1),q(3));
        var m=Session105TypedGraph.transfer(math,alg.weightedWindowInputs,new DeclaredWindowMomentBalance.WeightedRequest(scalar,q(1,1),q(1,1)),
            Session107TypedGraph.NODES.get("declared-weighted-window-moments-s132").algebra,DeclaredWindowMomentBalance.Weighted.class);
        var f=Rational.of(3,2);var a=Rational.of(2);var b=Rational.ONE;
        var clockThenSpace=spatialSquare(clockSquare(m,f).clockThenWeight,a,b).transformed.weighted;
        var spaceThenClock=clockSquare(spatialSquare(m,a,b).transformed,f).clockThenWeight.weighted;
        assertSame(audit,clockThenSpace.parents.audit);
        assertSame(audit,spaceThenClock.parents.audit);
        assertEquals(clockThenSpace.centered,spaceThenClock.centered);
        assertEquals(m.weighted.centered.centeredSecondRate().multiply(Rational.of(6)),spaceThenClock.centered.centeredSecondRate());
        for(int k=0;k<3;k++)assertEquals(clockThenSpace.moment(k),spaceThenClock.moment(k));
        var admission=Session105TypedGraph.transfer(math,math.compactificationCascades.admissionInputs(),
            new TriggerCascadeAdmission.Request(s,audit,reset,null,null),TriggerCascadeAdmission.SOURCE,TriggerCascadeAdmission.class);
        assertEquals("SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS",admission.status());
    }

    @Test public void exactSaturationAndSameStateComparatorsDoNotProduceSourceEvent(){
        var s=Session105TypedGraph.transfer(math,math.finiteVectors.algebra(),new RationalVector(q(2,5,1,2,3,4,100)),
            "CCDRFinitePath.fold-event-system",ConstrainedEvolutionSystem.class);
        var alg=math.nativeLocalDynamics;
        var cut=new SourceMechanismCertificate.Request(s,null,null);
        var trigger=Session105TypedGraph.transfer(math,alg.mechanismInputs(),cut,SourceMechanismCertificate.OP,SourceMechanismCertificate.class);
        var reset=Session105TypedGraph.transfer(math,alg.mechanismInputs(),cut,SourceMechanismCertificate.RESET,SourceMechanismCertificate.class);
        var box=Session105TypedGraph.transfer(math,math.constrainedEvolutionEvents.algebra(),s,
            "ConstrainedEvolutionSystem.occupancy-tensor",OccupancyTensorResult.class);
        assertTrue(box.valid());
        assertEquals(DeclaredWindowMomentBalance.Status.DECLARED_LOCAL_IDENTITY,run(input(s,trigger,2,1)).status);
        var req=new TriggerCascadeAdmission.Request(s,trigger,reset,null,null);
        var admission=Session105TypedGraph.transfer(math,math.compactificationCascades.admissionInputs(),req,
            TriggerCascadeAdmission.SOURCE,TriggerCascadeAdmission.class);
        assertEquals(Rational.ONE,admission.q("chi_before"));
        assertEquals("SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS",admission.status());
        assertFalse(admission.ready());
        assertFalse(admission.z("native_event"));
        assertThrows(IllegalArgumentException.class,admission::requireDeclaredStep);
    }
}
