package mathematics.topology;
import java.io.Serializable;
import java.util.Arrays;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/** Policy evaluation of a declared product-box event candidate, not a native physical state or completed queue. */
public final class CascadeState implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Status { NONPRODUCT_CAPACITY_NOT_DERIVED, QUEUE_SEMANTICS_ABSENT, LOCAL_TRANSITION_NOT_DERIVED, TRANSFER_LAW_ABSENT, POST_CONTENT_UNDETERMINED, TRIGGER_CONTENT_NORMALIZATION_INCONSISTENT, RESET_TRANSPORT_NOT_DERIVED, CONSTRAINT_TRANSPORT_NOT_VERIFIED, RESET_NOT_ELEMENTARY_COMPARATOR, RESET_SPATIAL_RANK_GEOMETRY_MISMATCH, RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED, POINT_OUTSIDE_DECLARED_BOX, EVENT_TIE_UNDERDETERMINED, EXTERNAL_EVENT_CERTIFICATE_REQUIRED, EVENT_NOT_ENABLED_NO_FINALITY, DECLARED_COMPARATOR_EVENT }
    public enum Comparison { BELOW, EQUAL, ABOVE, UNDETERMINED }
    public final CascadeStepRequest input;
    public final DerivationIdentity identity;
    public final S100Results.CapacityRatioResult capacity;
    public final Status status;
    public final Rational phi,chiAfter,decisionTrigger;
    public final Comparison preComparison,postComparison;
    public final boolean currentEventEnabled;
    public final Boolean postBoundaryPredicate;
    public final Integer spatialRank,geometricDimensionDrop;
    /** Prescribed source context, not an output rank and never used to fill or select one. */
    public final int qSourcePrescribed=1;
    public final DerivationProvenance qSourceProvenance=DerivationProvenance.HARD_CORE;
    public final String preStateHash,postStateHash;
    private static Comparison compare(Rational q){return q==null?Comparison.UNDETERMINED:q.compareTo(Rational.ONE)<0?Comparison.BELOW:q.equals(Rational.ONE)?Comparison.EQUAL:Comparison.ABOVE;}
    private static RationalMatrix deletion(int n,int axis){Rational[][] a=new Rational[n-1][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);for(int i=0,j=0;i<n;i++)if(i!=axis)a[j++][i]=Rational.ONE;return new RationalMatrix(a);}
    private static boolean inside(RationalVector p,Rational[] l){if(p==null||p.dimension()!=l.length)return false;for(int i=0;i<l.length;i++)if(p.get(i).signum()<0||p.get(i).compareTo(l[i])>0)return false;return true;}
    /** Global coordinate/field intertwining, not equality of one Jacobian or one value. */
    private static boolean coordinateDeletion(ResetDifferentialCertificate d,int n,int axis){
        RationalMatrix projection=deletion(n,axis);
        if(d.input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP)return projection.equals(new RationalMatrix(d.input.jacobian()));
        if(d.input.kind!=ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP)return false;
        ResetMapDefinition m=d.input.mapDefinition;
        if(m.domainDimension()!=n||m.codomainDimension()!=n-1)return false;
        for(ResetMapDefinition.Component c:m.domain())if(c.field!=ResetMapDefinition.Field.GEOMETRY)return false;
        for(int i=0,j=0;i<n;i++)if(i!=axis){
            if(m.codomain().get(j).field!=ResetMapDefinition.Field.GEOMETRY||!m.codomain().get(j).address.equals(m.domain().get(i).address))return false;
            Rational[] row=new Rational[n];Arrays.fill(row,Rational.ZERO);row[i]=Rational.ONE;
            if(!m.outputs().get(j).add(ResetMapDefinition.Polynomial.affine(row,Rational.ZERO).scale(Rational.of(-1))).isZero())return false;
            j++;
        }
        return true;
    }
    private CascadeState(String op,CascadeStepRequest r){
        input=r;int n=r.extents().length;boolean product=r.geometry==CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT;
        capacity=product?CompactificationCascadeTheory.capacityRatio(op,r.extents(),r.axis,0,r.chiBefore):null;
        if(capacity!=null&&!capacity.valid())throw new IllegalArgumentException("exact product/KK premises did not pass");phi=capacity==null?null:capacity.q("phi");
        if(phi!=null&&(phi.signum()<=0||phi.compareTo(Rational.ONE)>=0))throw new IllegalArgumentException("0<phi<1 required");
        ContentTransferRequest c=r.transfer==null?null:r.transfer.input;
        boolean contentKnown=c!=null&&c.before!=null;
        boolean normalization=contentKnown&&(c.before.signum()==0?r.chiBefore.signum()==0:r.chiBefore.signum()>0);
        chiAfter=phi==null||!contentKnown||!normalization?null:c.before.signum()==0?Rational.ZERO:r.chiBefore.multiply(c.after.divide(c.before)).divide(Rational.ONE.subtract(phi));
        preComparison=compare(r.chiBefore);postComparison=compare(chiAfter);
        decisionTrigger=r.policy==null?null:r.policy.continuity==EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT?r.chiBefore:chiAfter;
        postBoundaryPredicate=r.policy==null||chiAfter==null||r.policy.boundary==EventQueuePolicy.Boundary.EXTERNAL_EVENT_REQUIRED?null:r.policy.enables(chiAfter);
        ResetDifferentialCertificate d=r.reset==null?null:r.reset.input.reset;
        spatialRank=d==null?null:d.spatialNullity;
        geometricDimensionDrop=r.reset==null||r.reset.input.preState==null||r.reset.postState==null?null:r.reset.input.preState.dimension()-r.reset.postState.dimension();
        boolean shape=d!=null&&(d.input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||d.input.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP)&&r.reset.input.preState!=null&&r.reset.postState!=null&&r.reset.input.preState.dimension()==n&&r.reset.postState.dimension()==n-1;
        boolean rankMatches=shape&&spatialRank!=null&&spatialRank.equals(geometricDimensionDrop)&&new RationalMatrix(d.input.spatialInclusion()).equals(RationalMatrix.identity(n));
        boolean intertwines=rankMatches&&coordinateDeletion(d,n,r.axis);
        boolean pointsInside=intertwines&&r.transition!=null&&inside(r.transition.request.preState,r.extents())&&inside(r.reset.input.preState,r.extents());
        preStateHash=r.transition==null||r.transition.postState==null||!contentKnown?null:snapshot(r.transition.request.preState,r.extents(),c.before,r.chiBefore);
        Rational[] postExtents=new Rational[n-1];for(int i=0,j=0;i<n;i++)if(i!=r.axis)postExtents[j++]=r.extents()[i];
        postStateHash=!pointsInside||chiAfter==null?null:snapshot(r.reset.postState,postExtents,c.after,chiAfter);
        Status s;
        if(!product)s=Status.NONPRODUCT_CAPACITY_NOT_DERIVED;
        else if(r.policy==null)s=Status.QUEUE_SEMANTICS_ABSENT;
        else if(r.transition==null||r.transition.postState==null)s=Status.LOCAL_TRANSITION_NOT_DERIVED;
        else if(c==null||c.equationId==null)s=Status.TRANSFER_LAW_ABSENT;
        else if(!contentKnown)s=Status.POST_CONTENT_UNDETERMINED;
        else if(!normalization)s=Status.TRIGGER_CONTENT_NORMALIZATION_INCONSISTENT;
        else if(r.reset==null||r.reset.postState==null)s=Status.RESET_TRANSPORT_NOT_DERIVED;
        else if(!r.reset.moduleMapVerified||!r.reset.preSatisfiesConstraints()||!r.reset.postSatisfiesConstraints()||!r.transition.linearConstraintInvariant||!r.transition.preSatisfiesConstraints||!r.transition.postSatisfiesConstraints)s=Status.CONSTRAINT_TRANSPORT_NOT_VERIFIED;
        else if(!shape)s=Status.RESET_NOT_ELEMENTARY_COMPARATOR;
        else if(!rankMatches)s=Status.RESET_SPATIAL_RANK_GEOMETRY_MISMATCH;
        else if(!intertwines)s=Status.RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED;
        else if(!pointsInside)s=Status.POINT_OUTSIDE_DECLARED_BOX;
        else if(r.tieSet().size()>1&&r.policy.tie==EventQueuePolicy.Tie.RETURN_TIE_SET)s=Status.EVENT_TIE_UNDERDETERMINED;
        else if(r.policy.boundary==EventQueuePolicy.Boundary.EXTERNAL_EVENT_REQUIRED)s=Status.EXTERNAL_EVENT_CERTIFICATE_REQUIRED;
        else if(!r.policy.enables(decisionTrigger))s=Status.EVENT_NOT_ENABLED_NO_FINALITY;
        else s=Status.DECLARED_COMPARATOR_EVENT;
        status=s;currentEventEnabled=s==Status.DECLARED_COMPARATOR_EVENT;
        identity=new DerivationIdentity(op,r.canonical(),certificatePayload(),r.region,DerivationProvenance.EXTERNAL_COMPARATOR);
    }
    public static CascadeState compute(String op,CascadeStepRequest r){if(r==null||!r.isValid())throw new IllegalArgumentException("valid explicit event request required");return new CascadeState(op,r);}
    private static String snapshot(RationalVector v,Rational[] l,Rational content,Rational chi){return DerivationIdentity.digest(v+";L="+Arrays.toString(l)+";S="+content+";chi="+chi);}
    public boolean nativeState(){return false;}
    public Integer nativeEventRank(){return null;}
    public boolean fairnessProven(){return false;}
    public boolean physicalQueueClosureProven(){return false;}
    public String nativeBlocker(){return "Declared product/KK, local translation, coordinate-reset, transfer and queue hypotheses only; complete source-native physical fields/laws/queue absent. Post predicate is not a future event or finality theorem.";}
    public String capacityProducerOperation(){return identity.operationId;}
    public String capacityProducerRun(){return identity.runId;}
    public String certificatePayload(){return status+";phi="+phi+";chi+="+chiAfter+";decision="+decisionTrigger+";preComparison="+preComparison+";postComparison="+postComparison+";current="+currentEventEnabled+";postPredicate="+postBoundaryPredicate+";spatialRank="+spatialRank+";geometryDrop="+geometricDimensionDrop+";q_source="+qSourcePrescribed+":"+qSourceProvenance+";pre="+preStateHash+";post="+postStateHash+";capacity="+(capacity==null?"ABSENT":capacity.resultHash());}
    public boolean isValid(){return input!=null&&input.isValid()&&(capacity==null||capacity.valid())&&identity.validFor(identity.operationId,input.canonical(),certificatePayload(),input.region,DerivationProvenance.EXTERNAL_COMPARATOR);}
}
