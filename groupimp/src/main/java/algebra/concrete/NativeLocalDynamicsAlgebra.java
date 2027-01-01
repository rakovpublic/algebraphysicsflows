package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.topology.*;

/** Typed local-law/transition operations. No native source law is supplied by this algebra's existence. */
public final class NativeLocalDynamicsAlgebra extends ConcreteAlgebra<TransitionState> {
    public final Algebra<DeclaredWindowMomentBalance.Request> windowMomentInputs;
    public final Algebra<DeclaredWindowMomentBalance> windowMomentBalances;
    public final Algebra<DeclaredWindowMomentBalance.ClockRequest> windowClockInputs;
    public final Algebra<DeclaredWindowMomentBalance.ClockComparison> windowClockComparisons;
    public final Algebra<DeclaredWindowMomentBalance.WindowStepRequest> windowStepInputs;
    public final Algebra<DeclaredWindowMomentBalance.WindowStep> windowSteps;
    public final Algebra<DeclaredWindowMomentBalance.AffineClockStepRequest> affineClockStepInputs;
    public final Algebra<DeclaredWindowMomentBalance.AffineClockStep> affineClockSteps;
    public final Algebra<DeclaredWindowMomentBalance.WeightedRequest> weightedWindowInputs;
    public final Algebra<DeclaredWindowMomentBalance.Weighted> weightedWindows;
    public final Algebra<DeclaredWindowMomentBalance.WeightedClockRequest> weightedClockInputs;
    public final Algebra<DeclaredWindowMomentBalance.WeightedClockSquare> weightedClockSquares;
    public final Algebra<DeclaredWindowMomentBalance.SpatialAffineRequest> spatialAffineInputs;
    public final Algebra<DeclaredWindowMomentBalance.SpatialAffineSquare> spatialAffineSquares;
    public final Algebra<DeclaredWindowMomentBalance.UniformMarginalRequest> uniformMarginalInputs;
    public final Algebra<DeclaredWindowMomentBalance.UniformMarginalComparison> uniformMarginals;
    public final Algebra<DeclaredOccupancyTransverseSplitting.Request> transverseSplittingInputs;
    public final Algebra<DeclaredOccupancyTransverseSplitting.Result> transverseSplittings;
    private final Algebra<ObservableIdentifiabilityCertificate.BalanceInput> balanceInputs;
    private final Algebra<ObservableIdentifiabilityCertificate.Balance> balances;
    private final Algebra<ObservableIdentifiabilityCertificate.Request> observableInputs;
    private final Algebra<ObservableIdentifiabilityCertificate> observables;
    private final Algebra<SourceMechanismCertificate.Request> mechanismInputs;
    private final Algebra<SourceMechanismCertificate> mechanismResults;
    private final Algebra<SourceMechanismCertificate.HitRequest> hitInputs;
    private final Algebra<SourceMechanismCertificate.FirstHit> hitResults;
    public Algebra<ObservableIdentifiabilityCertificate.BalanceInput> balanceInputs(){return balanceInputs;}
    public Algebra<ObservableIdentifiabilityCertificate.Balance> balances(){return balances;}
    public Algebra<ObservableIdentifiabilityCertificate.Request> observableInputs(){return observableInputs;}
    public Algebra<ObservableIdentifiabilityCertificate> observables(){return observables;}
    public Algebra<SourceMechanismCertificate.Request> mechanismInputs(){return mechanismInputs;}
    public Algebra<SourceMechanismCertificate> mechanismResults(){return mechanismResults;}
    public Algebra<SourceMechanismCertificate.HitRequest> hitInputs(){return hitInputs;}
    public Algebra<SourceMechanismCertificate.FirstHit> hitResults(){return hitResults;}
    public final Algebra<SourceMechanismCertificate.BoxClockReparamRequest> boxClockInputs;
    public final Algebra<SourceMechanismCertificate.BoxClockReparamComparison> boxClockComparisons;
    public final Algebra<SourceMechanismCertificate.JointBoxIndependenceRequest> jointBoxInputs;
    public final Algebra<SourceMechanismCertificate.JointBoxIndependence> jointBoxIndependences;
    public final Algebra<SourceMechanismCertificate.BoxDensityRequest> boxDensityInputs;
    public final Algebra<SourceMechanismCertificate.BoxDensityOrientationObstruction> boxDensityOrientations;
    public final Algebra<SourceMechanismCertificate.BoxDensityOccupancyIndependence> boxDensityIndependences;
    public final Algebra<SourceMechanismCertificate.BoxHitRequest> boxHitInputs;
    public final Algebra<SourceMechanismCertificate.BoxHitIndependence> boxHitIndependences;
    public final Algebra<SourceMechanismCertificate.RegularityComparison.Request> regularityInputs;
    public final Algebra<SourceMechanismCertificate.RegularityComparison> regularityComparisons;
    private final Algebra<UpdateLaw> laws;
    private final Algebra<LocalTransitionRequest> requests;
    private final Algebra<SpectralFlagRequest> spectralInputs;
    private final Algebra<SourceFrameSelectionRequest> sourceFrameInputs;
    private final Algebra<SpectralRestrictionRequest> restrictionInputs;
    private final Algebra<SpectralFlag> spectralFlags;
    public final Algebra<SpectralFlag.GapDerivativeRequest> spectralGapDerivativeInputs;
    public final Algebra<SpectralFlag.GapDerivative> spectralGapDerivatives;
    private final Algebra<SpectralRestrictionCertificate> restrictions;
    public NativeLocalDynamicsAlgebra(ConcreteMathematics math) {
        super(carrier("NativeLocalDynamics",TransitionState.class,"Local transition or explicit missing-law certificate",x->x!=null&&x.isValid()),math.unit);
        balanceInputs=carrier("AffineBalanceSystemInput",ObservableIdentifiabilityCertificate.BalanceInput.class,"Exact source-labelled or supplied finite balance projection;never a native state chart",x->x!=null&&x.isValid());
        balances=carrier("AffineBalanceSystemCertificate",ObservableIdentifiabilityCertificate.Balance.class,"Consistency first;exact particular or left inconsistency witness",x->x!=null&&x.valid());
        observableInputs=carrier("ObservableIdentifiabilityInput",ObservableIdentifiabilityCertificate.Request.class,"Actual balance parent and exact covector over Q",x->x!=null&&x.isValid());
        observables=carrier("ObservableIdentifiabilityCertificate",ObservableIdentifiabilityCertificate.class,"Multiplier or kernel witness only on a nonempty affine domain",x->x!=null&&x.valid());
        mechanismInputs=carrier("SourceMechanismInput",SourceMechanismCertificate.Request.class,"Existing constrained-state and separately traced optional parents",x->x!=null&&x.isValid());
        mechanismResults=carrier("SourceMechanismCertificate",SourceMechanismCertificate.class,"Source-native missing producer cut,not physical completion",x->x!=null&&x.valid());
        hitInputs=carrier("ConditionalFirstHitInput",SourceMechanismCertificate.HitRequest.class,"Explicit trajectory assumptions,not native existence proofs",x->x!=null&&x.isValid());
        hitResults=carrier("ConditionalFirstHitBound",SourceMechanismCertificate.FirstHit.class,"Conditional forward bound or exact missing hypotheses",x->x!=null&&x.valid());
        unary("balance-system",balanceInputs,balances,true,ObservableIdentifiabilityCertificate.Balance::compute);
        unary("observable-identifiability",observableInputs,observables,true,ObservableIdentifiabilityCertificate::compute);
        unary("conditional-first-hit-bound",hitInputs,hitResults,true,SourceMechanismCertificate.FirstHit::compute);
        regularityInputs=carrier("FirstHitRegularityInputS131",SourceMechanismCertificate.RegularityComparison.Request.class,"Identical conditional first-hit parent and declared invariant-boundary upper derivative envelope",x->x!=null&&x.valid());
        regularityComparisons=carrier("FirstHitRegularityComparisonS131",SourceMechanismCertificate.RegularityComparison.class,"Exact contradiction interval or missing lower-bound premises; no native event",x->x!=null&&x.valid());
        unary("conditional-first-hit-regularity-s131",regularityInputs,regularityComparisons,true,SourceMechanismCertificate.RegularityComparison::compute);
        unary("source-trigger-selection-audit",mechanismInputs,mechanismResults,true,SourceMechanismCertificate::trigger);
        boxDensityInputs=carrier("SourceBoxDensityIndependenceInputS134",SourceMechanismCertificate.BoxDensityRequest.class,
                "Actual constant-content I3 source trigger and pair of minimal equal extents; declared density amplitude",x->x!=null&&x.valid());
        boxDensityIndependences=carrier("SourceBoxDensityIndependenceS134",SourceMechanismCertificate.BoxDensityOccupancyIndependence.class,
                "Two positive supplied densities with identical scalar saturation and opposite coordinate occupancy minima; not native measure",x->x!=null&&x.valid());
        unary("source-box-density-independence-s134",boxDensityInputs,boxDensityIndependences,true,SourceMechanismCertificate.BoxDensityOccupancyIndependence::compute);
        boxDensityOrientations=carrier("SourceBoxDensityOrientationObstructionS134",SourceMechanismCertificate.BoxDensityOrientationObstruction.class,
                "Unique supplied occupancy axis remains sign-ambiguous under oriented-box/density preserving spatial double-reflection",x->x!=null&&x.valid());
        unary("source-box-density-orientation-obstruction-s134",boxDensityIndependences,boxDensityOrientations,true,SourceMechanismCertificate.BoxDensityOrientationObstruction::compute);
        boxHitInputs=carrier("SourceBoxHitIndependenceInputS134",SourceMechanismCertificate.BoxHitRequest.class,
                "Actual source trigger on constant-content I3 box and a declared single shrinking axis",x->x!=null&&x.valid());
        boxHitIndependences=carrier("SourceBoxHitIndependenceS134",SourceMechanismCertificate.BoxHitIndependence.class,
                "Stationary versus one-axis shrinking declared continuations with different first-hit status; no native law",x->x!=null&&x.valid());
        unary("source-box-hit-independence-s134",boxHitInputs,boxHitIndependences,true,SourceMechanismCertificate.BoxHitIndependence::compute);
        boxClockInputs=carrier("SourceBoxClockReparamInputS134",SourceMechanismCertificate.BoxClockReparamRequest.class,
                "Actual same source first-hit geometric orbit with two distinct positive supplied clock rates",x->x!=null&&x.valid());
        boxClockComparisons=carrier("SourceBoxClockReparamComparisonS134",SourceMechanismCertificate.BoxClockReparamComparison.class,
                "Identical declared first-hit point and different numerical times under positive clock reparametrization; no native clock",x->x!=null&&x.valid());
        unary("source-box-clock-reparam-s134",boxClockInputs,boxClockComparisons,true,SourceMechanismCertificate.BoxClockReparamComparison::compute);
        jointBoxInputs=carrier("SourceJointBoxIndependenceInputS134",SourceMechanismCertificate.JointBoxIndependenceRequest.class,
                "Actual same source-trigger identity on registered hit and density comparison parents",x->x!=null&&x.valid());
        jointBoxIndependences=carrier("SourceJointBoxIndependenceS134",SourceMechanismCertificate.JointBoxIndependence.class,
                "Four declared independent first-hit/initial-axis completions on same source parent; no native selection",x->x!=null&&x.valid());
        unary("source-joint-box-independence-s134",jointBoxInputs,jointBoxIndependences,true,SourceMechanismCertificate.JointBoxIndependence::compute);
        windowMomentInputs=carrier("DeclaredWindowMomentInputS132",DeclaredWindowMomentBalance.Request.class,
                "Same-state trigger audit and separately declared moving-window polynomial snapshot",x->x!=null&&x.valid());
        windowMomentBalances=carrier("DeclaredWindowMomentBalanceS132",DeclaredWindowMomentBalance.class,
                "Exact moving-window moment identities and local residual witness, not source evolution",x->x!=null&&x.valid());
        unary("declared-window-moment-balance-s132",windowMomentInputs,windowMomentBalances,true,DeclaredWindowMomentBalance::compute);
        windowClockInputs=carrier("DeclaredWindowClockInputS132",DeclaredWindowMomentBalance.ClockRequest.class,
                "Actual declared moment snapshot and separately supplied positive clock rate",x->x!=null&&x.valid());
        windowClockComparisons=carrier("DeclaredWindowClockComparisonS132",DeclaredWindowMomentBalance.ClockComparison.class,
                "Pointwise reparametrization of every supplied rate, preserving local admission",x->x!=null&&x.valid());
        unary("declared-window-clock-comparison-s132",windowClockInputs,windowClockComparisons,true,DeclaredWindowMomentBalance::compareClock);
        windowStepInputs=carrier("DeclaredWindowStepInputS132",DeclaredWindowMomentBalance.WindowStepRequest.class,
                "Actual declared clock snapshot and independently evaluated two-coordinate endpoint translations",x->x!=null&&x.valid());
        windowSteps=carrier("DeclaredWindowStepS132",DeclaredWindowMomentBalance.WindowStep.class,
                "Exact affine endpoint step comparison with explicit finite-step clock premise",x->x!=null&&x.valid());
        unary("declared-window-step-s132",windowStepInputs,windowSteps,true,DeclaredWindowMomentBalance::compareWindowStep);
        affineClockStepInputs=carrier("DeclaredAffineClockStepInputS132",DeclaredWindowMomentBalance.AffineClockStepRequest.class,
                "Actual declared pointwise clock result and supplied affine rate profile over an interval",x->x!=null&&x.valid());
        affineClockSteps=carrier("DeclaredAffineClockStepS132",DeclaredWindowMomentBalance.AffineClockStep.class,
                "Exact integrated clock comparison and frozen-rate endpoint defect",x->x!=null&&x.valid());
        unary("declared-affine-clock-step-s132",affineClockStepInputs,affineClockSteps,true,DeclaredWindowMomentBalance::affineClockStep);
        weightedWindowInputs=carrier("DeclaredWeightedWindowInputS132",DeclaredWindowMomentBalance.WeightedRequest.class,
                "Declared scalar snapshot and separate measure weight/tangent",x->x!=null&&x.valid());
        weightedWindows=carrier("DeclaredWeightedWindowS132",DeclaredWindowMomentBalance.Weighted.class,
                "Positive supplied weight and exact measure-tangent effect on local balance",x->x!=null&&x.valid());
        unary("declared-weighted-window-moments-s132",weightedWindowInputs,weightedWindows,true,DeclaredWindowMomentBalance::computeWeighted);
        weightedClockInputs=carrier("DeclaredWeightedClockInputS132",DeclaredWindowMomentBalance.WeightedClockRequest.class,
                "Actual positive weighted snapshot and independently supplied positive clock rate",x->x!=null&&x.valid());
        weightedClockSquares=carrier("DeclaredWeightedClockSquareS132",DeclaredWindowMomentBalance.WeightedClockSquare.class,
                "Exact weighted-moment clock square and unscaled-measure-tangent control",x->x!=null&&x.valid());
        unary("declared-weighted-clock-square-s132",weightedClockInputs,weightedClockSquares,true,DeclaredWindowMomentBalance::compareWeightedClock);
        spatialAffineInputs=carrier("DeclaredWindowSpatialAffineInputS132",DeclaredWindowMomentBalance.SpatialAffineRequest.class,
                "Actual declared weighted snapshot and explicit orientation-preserving affine chart",x->x!=null&&x.valid());
        spatialAffineSquares=carrier("DeclaredWindowSpatialAffineS132",DeclaredWindowMomentBalance.SpatialAffineSquare.class,
                "Exact measure, flux, moving endpoints and moment covariance under the supplied chart",x->x!=null&&x.valid());
        unary("declared-window-spatial-affine-s132",spatialAffineInputs,spatialAffineSquares,true,DeclaredWindowMomentBalance::compareSpatialAffine);
        uniformMarginalInputs=carrier("DeclaredUniformMarginalInputS132",DeclaredWindowMomentBalance.UniformMarginalRequest.class,
                "Independent declared weighted window and box refinement with explicit axis chart",x->x!=null&&x.valid());
        uniformMarginals=carrier("DeclaredUniformMarginalS132",DeclaredWindowMomentBalance.UniformMarginalComparison.class,
                "Static extent, raw moment and polynomial density comparisons; no provenance transfer",x->x!=null&&x.valid());
        unary("declared-uniform-marginal-s132",uniformMarginalInputs,uniformMarginals,true,DeclaredWindowMomentBalance::compareUniformMarginal);
        transverseSplittingInputs=carrier("OccupancyTransverseSplittingInputS133",DeclaredOccupancyTransverseSplitting.Request.class,
                "Base degenerate box extents, axis pair and positive directional perturbation",x->x!=null&&x.valid());
        transverseSplittings=carrier("OccupancyTransverseSplittingS133",DeclaredOccupancyTransverseSplitting.Result.class,
                "Exact rational transverse crossing, anti-symmetric splitting and admission tie obstruction",x->x!=null&&x.valid());
        unary("declared-occupancy-transverse-splitting-s133",transverseSplittingInputs,transverseSplittings,true,DeclaredOccupancyTransverseSplitting::compute);
        laws=carrier("LocalUpdateLawInput",UpdateLaw.class,"Source-law evidence or declared comparator translation",x->x!=null&&x.isValid());
        requests=carrier("LocalTransitionInput",LocalTransitionRequest.class,"Local pre-state, law, parameter and linear constraints",x->x!=null&&x.isValid());
        spectralInputs=carrier("SpatialSpectralInput",SpectralFlagRequest.class,"Explicit spatial metric, covariant tensor and cut",x->x!=null&&x.isValid());
        restrictionInputs=carrier("SpatialRestrictionInput",SpectralRestrictionRequest.class,"Explicit g-orthogonal line restriction and optional post-tensor",x->x!=null&&x.isValid());
        spectralFlags=carrier("SpatialSpectralFlag",SpectralFlag.class,"Exact spectral gap/tie or missing field-extension certificate",x->x!=null&&x.isValid());
        restrictions=carrier("SpatialRestrictionCertificate",SpectralRestrictionCertificate.class,"AD-93 conditional eigenline/compression result",x->x!=null&&x.isValid());
        sourceFrameInputs=carrier("SourceFrameSelectionInput",SourceFrameSelectionRequest.class,"Explicit positive spatial metric,optional tensor and optional source axes;no saturation coercion",x->x!=null&&x.isValid());
        unary("source-frame-selection",sourceFrameInputs,math.ccdrFinitePaths.session100.frame,true,x->x.evaluate("NativeLocalDynamics.source-frame-selection"));
        unary("spectral-flag",spectralInputs,spectralFlags,true,x->SpectralFlag.compute("NativeLocalDynamics.spectral-flag",x));
        spectralGapDerivativeInputs=carrier("SpectralGapDerivativeInputS132",SpectralFlag.GapDerivativeRequest.class,"Actual comparator gap flag and supplied metric/tensor tangent",x->x!=null&&x.valid());
        spectralGapDerivatives=carrier("SpectralGapDerivativeS132",SpectralFlag.GapDerivative.class,"Exact derivative of declared gap projector, with explicit tie or field obstruction",x->x!=null&&x.valid());
        unary("spectral-gap-derivative-s132",spectralGapDerivativeInputs,spectralGapDerivatives,true,SpectralFlag::differentiateGap);
        unary("spectral-restriction",restrictionInputs,restrictions,true,x->SpectralRestrictionCertificate.compute("NativeLocalDynamics.spectral-restriction",x));
        unary("update-law-inspect",laws,algebra(),true,x->TransitionState.inspect("NativeLocalDynamics.update-law-inspect",x));
        unary("transition-apply",requests,algebra(),true,x->TransitionState.apply("NativeLocalDynamics.transition-apply",x));
        binary("transition-compose",algebra(),algebra(),algebra(),true,(a,b)->TransitionState.compose("NativeLocalDynamics.transition-compose",a,b));
        unary("locality-check",requests,algebra(),true,x->TransitionState.apply("NativeLocalDynamics.locality-check",x));
        unary("well-posedness-check",laws,algebra(),true,x->TransitionState.inspect("NativeLocalDynamics.well-posedness-check",x));
        unary("constraint-action",requests,algebra(),true,x->TransitionState.apply("NativeLocalDynamics.constraint-action",x));
        law("S102-AFFINE-NONEMPTY: compare rank A and rank[A|b] before the row-space iff. Unknown inequality/nonlinear directions do not enter that theorem. Source energy exchange never identifies entropy production or moving area. All new finite projections remain conditional,not native laws.");
        law("S102-FIRST-HIT: pointwise derivative is not a uniform future bound;explicit existence through the bound horizon,domain invariance,forward absolute continuity and attainment are separate hypotheses. Inspection-based well-posedness-check certifies only the declared translation or an absence,never a native PDE.");
        law("Declared translation U_t(x)=x+t*b is a total, single-valued rational semigroup for t>=0; never a source-native law.");
        law("U_s(U_t(x))=U_(s+t)(x); composition requires identical local region, law and constraints and equal intermediate states.");
        law("For declared linear constraints A*x=c, invariance under every translation parameter is exactly A*b=0; pre/post residuals are checked separately.");
        law("Missing source law, monotone ordering and queue-only evidence produce UPDATE_LAW_ABSENT without a post-state. Locality is only the explicitly typed local-region scope.");
    }
    public Algebra<SourceFrameSelectionRequest> sourceFrameInputs(){return sourceFrameInputs;}
    public Algebra<SpectralFlagRequest> spectralInputs(){return spectralInputs;}
    public Algebra<SpectralRestrictionRequest> restrictionInputs(){return restrictionInputs;}
    public Algebra<SpectralFlag> spectralFlags(){return spectralFlags;}
    public Algebra<SpectralRestrictionCertificate> restrictions(){return restrictions;}
    public Algebra<UpdateLaw> updateLaws() { return laws; }
    public Algebra<LocalTransitionRequest> requests() { return requests; }
}
