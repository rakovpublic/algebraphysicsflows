package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.topology.*;

/** Typed local-law/transition operations. No native source law is supplied by this algebra's existence. */
public final class NativeLocalDynamicsAlgebra extends ConcreteAlgebra<TransitionState> {
    private final Algebra<UpdateLaw> laws;
    private final Algebra<LocalTransitionRequest> requests;
    private final Algebra<SpectralFlagRequest> spectralInputs;
    private final Algebra<SourceFrameSelectionRequest> sourceFrameInputs;
    private final Algebra<SpectralRestrictionRequest> restrictionInputs;
    private final Algebra<SpectralFlag> spectralFlags;
    private final Algebra<SpectralRestrictionCertificate> restrictions;
    public NativeLocalDynamicsAlgebra(ConcreteMathematics math) {
        super(carrier("NativeLocalDynamics",TransitionState.class,"Local transition or explicit missing-law certificate",x->x!=null&&x.isValid()),math.unit);
        laws=carrier("LocalUpdateLawInput",UpdateLaw.class,"Source-law evidence or declared comparator translation",x->x!=null&&x.isValid());
        requests=carrier("LocalTransitionInput",LocalTransitionRequest.class,"Local pre-state, law, parameter and linear constraints",x->x!=null&&x.isValid());
        spectralInputs=carrier("SpatialSpectralInput",SpectralFlagRequest.class,"Explicit spatial metric, covariant tensor and cut",x->x!=null&&x.isValid());
        restrictionInputs=carrier("SpatialRestrictionInput",SpectralRestrictionRequest.class,"Explicit g-orthogonal line restriction and optional post-tensor",x->x!=null&&x.isValid());
        spectralFlags=carrier("SpatialSpectralFlag",SpectralFlag.class,"Exact spectral gap/tie or missing field-extension certificate",x->x!=null&&x.isValid());
        restrictions=carrier("SpatialRestrictionCertificate",SpectralRestrictionCertificate.class,"AD-93 conditional eigenline/compression result",x->x!=null&&x.isValid());
        sourceFrameInputs=carrier("SourceFrameSelectionInput",SourceFrameSelectionRequest.class,"Explicit positive spatial metric,optional tensor and optional source axes;no saturation coercion",x->x!=null&&x.isValid());
        unary("source-frame-selection",sourceFrameInputs,math.ccdrFinitePaths.session100.frame,true,x->x.evaluate("NativeLocalDynamics.source-frame-selection"));
        unary("spectral-flag",spectralInputs,spectralFlags,true,x->SpectralFlag.compute("NativeLocalDynamics.spectral-flag",x));
        unary("spectral-restriction",restrictionInputs,restrictions,true,x->SpectralRestrictionCertificate.compute("NativeLocalDynamics.spectral-restriction",x));
        unary("update-law-inspect",laws,algebra(),true,x->TransitionState.inspect("NativeLocalDynamics.update-law-inspect",x));
        unary("transition-apply",requests,algebra(),true,x->TransitionState.apply("NativeLocalDynamics.transition-apply",x));
        binary("transition-compose",algebra(),algebra(),algebra(),true,(a,b)->TransitionState.compose("NativeLocalDynamics.transition-compose",a,b));
        unary("locality-check",requests,algebra(),true,x->TransitionState.apply("NativeLocalDynamics.locality-check",x));
        unary("well-posedness-check",laws,algebra(),true,x->TransitionState.inspect("NativeLocalDynamics.well-posedness-check",x));
        unary("constraint-action",requests,algebra(),true,x->TransitionState.apply("NativeLocalDynamics.constraint-action",x));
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
