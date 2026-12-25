package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.topology.*;

/** Exact reset differential/fibre comparison. Uses the existing rational matrix engine, not a second rank implementation. */
public final class NativeResetDifferentialAlgebra extends ConcreteAlgebra<ResetDifferentialCertificate> {
    private final Algebra<MetricCompletionComparison.Request> metricComparisonInputs;
    private final Algebra<MetricCompletionComparison.Result> metricComparisons;
    public Algebra<MetricCompletionComparison.Request> metricComparisonInputs(){return metricComparisonInputs;}
    public Algebra<MetricCompletionComparison.Result> metricComparisons(){return metricComparisons;}
    private final Algebra<CompositeSpatialRankCertificate.Request> compositeInputs;
    private final Algebra<CompositeSpatialRankCertificate> composites;
    public Algebra<CompositeSpatialRankCertificate.Request> compositeInputs(){return compositeInputs;}
    public Algebra<CompositeSpatialRankCertificate> composites(){return composites;}
    private final Algebra<ResetDifferentialInput> inputs;
    private final Algebra<ResetStateRequest> stateInputs;
    private final Algebra<ResetStateCertificate> states;
    private final Algebra<ResetRankRecord> rankRecords;
    private final Algebra<ResetFieldTransferCertificate> fieldTransfers;
    private final Algebra<ResetRankRequest> rankRequests;
    private final Algebra<ResetRankAdmission> rankAdmissions;
    public NativeResetDifferentialAlgebra(ConcreteMathematics math) {
        super(carrier("NativeResetDifferential",ResetDifferentialCertificate.class,"Distinct full/spatial reset ranks and nonlinear fibre dimensions",x->x!=null&&x.isValid()),math.unit);
        compositeInputs=carrier("CompositeSpatialRankInput",CompositeSpatialRankCertificate.Request.class,"Two actual linear reset parents and exact post-spatial-leaf compatibility;no target rank",x->x!=null&&x.isValid());
        composites=carrier("CompositeSpatialRankCertificate",CompositeSpatialRankCertificate.class,"Exact image intersection and q_eff versus q_net;not physical event admission",x->x!=null&&x.valid());
        unary("composite-spatial-rank",compositeInputs,composites,true,CompositeSpatialRankCertificate::compute);
        unary("source-reset-h1-audit",math.nativeLocalDynamics.mechanismInputs(),math.nativeLocalDynamics.mechanismResults(),true,SourceMechanismCertificate::reset);
        metricComparisonInputs=carrier("MetricCompletionComparisonInput",MetricCompletionComparison.Request.class,"AD-228 explicit metric,tensor,spatial leaf and optional actual supplied reset differential",x->x!=null&&x.isValid());
        metricComparisons=carrier("MetricCompletionComparisonResult",MetricCompletionComparison.Result.class,"Both exact metric candidates;no adoption or complete native reset inferred",x->x!=null&&x.valid());
        unary("metric-completion-comparison",metricComparisonInputs,metricComparisons,true,MetricCompletionComparison::compute);
        inputs=carrier("FullResetDifferentialInput",ResetDifferentialInput.class,"Explicit linear/nonlinear comparator map and spatial inclusion, or native-map absence",x->x!=null&&x.isValid());
        stateInputs=carrier("ResetStateInput",ResetStateRequest.class,"Actual reset producer, point and optional affine constraint module",x->x!=null&&x.isValid());
        states=carrier("ResetStateCertificate",ResetStateCertificate.class,"Declared-map post-state and separately certified constraint transport",x->x!=null&&x.isValid());
        rankRecords=carrier("ResetRankRecord",ResetRankRecord.class,"Separately named native/metric/full/spatial/fibre quantities and exact parent",x->x!=null&&x.valid());
        fieldTransfers=carrier("ResetFieldTransferCertificate",ResetFieldTransferCertificate.class,"Separate addressed component identities;never infer matter/Weyl/gauge/content from geometry",x->x!=null&&x.valid());
        rankRequests=carrier("ResetRankRequest",ResetRankRequest.class,"Requested rank role,evidence kind,claimed integer and actual exact parent",x->x!=null&&x.isValid());
        rankAdmissions=carrier("ResetRankAdmission",ResetRankAdmission.class,"Role-specific exact rank confirmation or explicit rejection;not native promotion",x->x!=null&&x.valid());
        unary("rank-claim",rankRequests,rankAdmissions,true,ResetRankAdmission::compute);
        unary("rank-claim-admitted",rankAdmissions,math.booleans.algebra(),false,ResetRankAdmission::admitted);
        unary("rank-record",algebra(),rankRecords,true,ResetRankRecord::compute);
        unary("field-transfer-audit",states,fieldTransfers,true,ResetFieldTransferCertificate::compute);
        unary("full-declared-field-identity",fieldTransfers,math.booleans.algebra(),false,ResetFieldTransferCertificate::fullDeclaredIdentity);
        unary("constraint-event-preserved",states,math.booleans.algebra(),false,ResetStateCertificate::eventConstraintTransportVerified);
        unary("apply-reset",stateInputs,states,true,x->ResetStateCertificate.compute("NativeResetDifferential.apply-reset",x));
        unary("constraint-transport",stateInputs,states,true,x->ResetStateCertificate.compute("NativeResetDifferential.constraint-transport",x));
        unary("validate-map",inputs,algebra(),true,x->ResetDifferentialCertificate.compute("NativeResetDifferential.validate-map",x));
        unary("rank-comparison",inputs,algebra(),true,x->ResetDifferentialCertificate.compute("NativeResetDifferential.rank-comparison",x));
        unary("differentiate",inputs,algebra(),true,x->ResetDifferentialCertificate.compute("NativeResetDifferential.differentiate",x));
        unary("spatial-kernel",inputs,algebra(),true,x->ResetDifferentialCertificate.compute("NativeResetDifferential.spatial-kernel",x));
        unary("full-nullity",inputs,algebra(),true,x->ResetDifferentialCertificate.compute("NativeResetDifferential.full-nullity",x));
        unary("fibre-analysis",inputs,algebra(),true,x->ResetDifferentialCertificate.compute("NativeResetDifferential.fibre-analysis",x));
        law("S102-BLOCK-SPATIAL: for J=[[P,A_aux],[B,C]],J(v,0)=(Pv,Bv),so the spatial kernel is kerP intersect kerB independently of A_aux. The full kernel has no such independence claim.");
        law("S102-COMPOSITE: nullity(KL)=nullity(L)+dim(kerK intersect imL);q_eff is a sum,not q_net unless the exact intersection proves additivity. Post-spatial-leaf compatibility is checked before composition. No target q or hard-core rank enters this evaluator.");
        law("AD-228 reports SINGLE and PROJECTOR metrics,kernels,ranks and explicit spatial restrictions side by side. Equality on one supplied input is not a general equivalence theorem;supplied differential kernel equality is not native complete-reset compatibility. Neither completion is adopted.");
        law("For an explicitly declared full linear reset J and injective spatial inclusion I, spatial nullity is dim(domain(I))-rank(JI), separately from full nullity dim(domain(J))-rank(J).");
        law("A linear map has constant rank and affine fibres; full and spatial-restricted fibre dimensions equal their corresponding nullities.");
        law("For x^2 at zero, differential nullity is one but the nonlinear fibre is zero-dimensional; constant rank near zero is false.");
        law("For |x| at zero, DIFFERENTIAL_NOT_DEFINED has no Jacobian/rank values and a zero-dimensional exact fibre. Missing native map produces no ranks.");
        law("Declared comparator matrices never become a source-native full reset and never populate q_event_native or q_metric.");
        law("Addressed polynomial maps carry an explicit injective affine leaf; derivatives are exact at its actual point. Full and restricted constant-rank conditions are separate; unproved nonlinear fibre dimensions remain absent.");
        law("For polynomial post-state constraints,supplied constant or polynomial multipliers are verified coefficient-by-coefficient as C R(x)-d=T(x)(Ax-b),not by agreement at a sampled point. Polynomial witnesses also carry the full product-rule differential identity modulo the pre-constraint ideal;the dT term is not dropped off that ideal. No witness search is performed.");
        law("constraint-event-preserved additionally needs an actual post-state,verified global module transport,and satisfied pre/post constraints. Abstract ideal preservation at an off-constraint point or a pre-fold check alone is not an event claim;all such declared-map predicates remain non-native.");
        law("rank-claim admits only an exact actual parent quantity with matching role and value. Numerical estimates,metric-only evidence and source prescriptions cannot certify a full/spatial/native rank;missing native reset and undefined derivatives do not acquire integers. Singular nonlinear fibre dimension remains distinct from differential nullity.");
        law("rank-record retains distinct q_metric,q_fullJac,q_event_native,q_fibre and comparator nullity,regularity,stratum,hypotheses and actual operation/run/hash parents. No source rank is substituted.");
        law("field-transfer-audit checks each addressed GEOMETRY,MATTER,WEYL,GAUGE,CONTENT,OTHER coordinate identity separately by exact polynomial coefficients. Pointwise equality is not global preservation;absent or relabelled components remain unsupplied. The Boolean full identity additionally requires all five named field inventories,not geometry alone.");
    }
    public Algebra<ResetRankRequest> rankRequests(){return rankRequests;}
    public Algebra<ResetRankAdmission> rankAdmissions(){return rankAdmissions;}
    public Algebra<ResetRankRecord> rankRecords(){return rankRecords;}
    public Algebra<ResetFieldTransferCertificate> fieldTransfers(){return fieldTransfers;}
    public Algebra<ResetStateRequest> stateInputs(){return stateInputs;}
    public Algebra<ResetStateCertificate> states(){return states;}
    public Algebra<ResetDifferentialInput> inputs() { return inputs; }
}
