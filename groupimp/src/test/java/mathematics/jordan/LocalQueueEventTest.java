package mathematics.jordan;
import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Actual registered comparator executions; no fixture establishes native physics. */
public class LocalQueueEventTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static Rational q(long a){return Rational.of(a);}
    private static Rational f(long a,long b){return Rational.of(a,b);}
    private static Rational[] lengths(long... x){Rational[] a=new Rational[x.length];for(int i=0;i<a.length;i++)a[i]=q(x[i]);return a;}
    private static RationalVector point(int n){Rational[] a=new Rational[n];Arrays.fill(a,f(1,2));return new RationalVector(a);}
    private static Rational[][] zeros(int m,int n){Rational[][] a=new Rational[m][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);return a;}
    private static Rational[][] drop(int n,int axis){Rational[][] a=zeros(n-1,n);for(int i=0,j=0;i<n;i++)if(i!=axis)a[j++][i]=Rational.ONE;return a;}
    private static Rational[][] array(RationalMatrix x){Rational[][] a=new Rational[x.rows()][x.columns()];for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)a[i][j]=x.get(i,j);return a;}
    @SuppressWarnings("unchecked") private static <I,O> O run(Algebra<I> a,I x,String op){return (O)M.flow(a,Collections.singletonList(x)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static EventQueuePolicy policy(String region,EventQueuePolicy.Boundary b,EventQueuePolicy.Continuity c,EventQueuePolicy.Tie t,EventQueuePolicy.ZeroTime z,int cap){return new EventQueuePolicy("explicit-box-policy","1",region,b,t,c,z,EventQueuePolicy.Missing.BLOCK,EventQueuePolicy.Fairness.NOT_ESTABLISHED_FINITE_PREFIX_ONLY,EventQueuePolicy.Termination.STRICT_SPATIAL_DIMENSION_DECREASE,cap);}
    private static EventQueuePolicy policy(){return policy("r",EventQueuePolicy.Boundary.AT_OR_ABOVE,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,100);}
    private static ContentTransferCertificate transfer(String region,String id,Rational before,Rational after){return run(M.compactificationCascades.transferInputs(),new ContentTransferRequest(region,id,before,after),"CascadeHistory.content-transfer");}
    private static CascadeStepRequest request(String region,String id,int ordinal,int axis,Rational[] l,Rational chi,Rational before,Rational after,EventQueuePolicy p,CascadeStepRequest.Geometry geometry,Rational[][] j,Rational elapsed,List<String> ties){
        int n=l.length;RationalVector x=point(n);Rational[][] a=zeros(1,n),c=zeros(1,j.length),t={{Rational.ONE}};RationalVector zero=new RationalVector(Rational.ZERO);
        ResetDifferentialCertificate d=run(M.nativeResetDifferentials.inputs(),ResetDifferentialInput.linear(region,j,array(RationalMatrix.identity(n))),"NativeResetDifferential.differentiate");
        ResetStateRequest.ConstraintModule module=new ResetStateRequest.ConstraintModule(new RationalMatrix(a),zero,new RationalMatrix(c),zero,new RationalMatrix(t));
        ResetStateCertificate reset=run(M.nativeResetDifferentials.stateInputs(),new ResetStateRequest(d,x,module),"NativeResetDifferential.constraint-transport");
        Rational[] gen=new Rational[n];Arrays.fill(gen,Rational.ZERO);
        TransitionState transition=run(M.nativeLocalDynamics.requests(),new LocalTransitionRequest(UpdateLaw.translation(region,new RationalVector(gen)),region,x,elapsed,a,new Rational[]{Rational.ZERO}),"NativeLocalDynamics.transition-apply");
        ContentTransferCertificate loss=transfer(region,"explicit-content-ratio",before,after);
        return new CascadeStepRequest(region,id,ordinal,axis,geometry,p,transition,reset,loss,chi,l,ties);
    }
    private static CascadeStepRequest request(String id,int ordinal,Rational[] l,Rational chi,EventQueuePolicy p){return request(p==null?"r":p.region,id,ordinal,l.length-1,l,chi,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(l.length,l.length-1),Rational.ZERO,Collections.singletonList(id));}
    private static CascadeStepRequest copy(CascadeStepRequest r,EventQueuePolicy p,TransitionState t,ResetStateCertificate reset,ContentTransferCertificate loss){return new CascadeStepRequest(r.region,r.eventId,r.ordinal,r.axis,r.geometry,p,t,reset,loss,r.chiBefore,r.extents(),r.tieSet());}
    private static CascadeState step(CascadeStepRequest r){return run(M.compactificationCascades.stepInputs(),r,"CascadeHistory.queue-step");}
    private static CascadeHistory history(CascadeState s){return run(M.compactificationCascades.states(),s,"CascadeHistory.event-history");}
    private static CascadeHistory compose(CascadeHistory a,CascadeHistory b){return (CascadeHistory)M.flow(M.compactificationCascades,Collections.singletonList(a)).performCustomResultOperation("policy-compose",b).collectAlgebraItems().get(0).getResult();}
    private static void reject(Runnable r){try{r.run();fail("must reject");}catch(RuntimeException expected){}}
    @Test public void realProducersRankAndHardCoreContextRemainSeparate(){
        CascadeState s=step(request("a",0,lengths(2,3,4),Rational.ONE,policy()));assertTrue(s.isValid());assertTrue(s.currentEventEnabled);assertEquals(s.input.reset.input.reset.spatialNullity,s.spatialRank);assertEquals(s.geometricDimensionDrop,s.spatialRank);assertNull(s.nativeEventRank());assertFalse(s.nativeState());
        CascadeHistory h=history(s);assertTrue(h.isValid());CascadeHistory.Event e=h.events.get(0);assertEquals(s.spatialRank.intValue(),e.rank);assertEquals(e.fromD-e.toD,e.rank);assertEquals(s.input.transition.identity.outputHash,e.transitionHash);assertEquals(s.input.reset.input.reset.identity.outputHash,e.spatialRankHash);assertEquals(Integer.valueOf(1),e.qSourcePrescribed);assertEquals(DerivationProvenance.HARD_CORE,e.qSourceProvenance);assertNull(h.nativeQEff());
    }
    static CascadeState session124ComparatorEvent(){return step(request("a",0,lengths(2,3,4),Rational.ONE,policy()));}
    static ResetStateCertificate session125SyntheticReset(Rational[][] j,Rational[][] a,Rational[][] b,Rational[][] multiplier,RationalVector x){
        RationalMatrix A=new RationalMatrix(a),B=new RationalMatrix(b),J=new RationalMatrix(j);
        ResetDifferentialCertificate d=run(M.nativeResetDifferentials.inputs(),ResetDifferentialInput.linear("r",j,array(RationalMatrix.identity(x.dimension()))),"NativeResetDifferential.differentiate");
        ResetStateRequest.ConstraintModule module=new ResetStateRequest.ConstraintModule(A,A.multiply(x),B,B.multiply(J.multiply(x)),new RationalMatrix(multiplier));
        return run(M.nativeResetDifferentials.stateInputs(),new ResetStateRequest(d,x,module),"NativeResetDifferential.constraint-transport");
    }
    static CascadeState session125SyntheticControl(Rational[][] a,Rational[][] b,Rational[][] multiplier){
        CascadeStepRequest base=request("a",0,lengths(2,3,4),Rational.ONE,policy());
        RationalVector x=point(3);
        ResetStateCertificate reset=session125SyntheticReset(drop(3,2),a,b,multiplier,x);
        Rational[] constants=new Rational[a.length];for(int i=0;i<a.length;i++)constants[i]=reset.input.constraints.preConstants.get(i);
        TransitionState t=run(M.nativeLocalDynamics.requests(),new LocalTransitionRequest(UpdateLaw.translation("r",new RationalVector(lengths(0,0,0))),"r",x,Rational.ZERO,a,constants),"NativeLocalDynamics.transition-apply");
        return step(copy(base,base.policy,t,reset,base.transfer));
    }
    @Test public void session124BridgeInspectsActualQueueParentsWithoutPromotingThem(){
        CascadeStepRequest request=request("a",0,lengths(2,3,4),Rational.ONE,policy());
        CascadeState s=step(request);CascadeHistory h=history(s);
        var o=M.localCarrierDescent.session115.session116.session117.session118.session119.session120;
        String op=Session107TypedGraph.NODES.get("event-bridge-audit-s124-c6").algebra;
        var r=Session105TypedGraph.transfer(M,o.eventBridgeAuditInputs,new Session124EventBridgeAudit.Request(s,h,0,null),op,Session124EventBridgeAudit.Result.class);
        assertTrue(r.valid());assertTrue(r.representedComparatorStep);assertTrue(r.actualQueueTransitionToResetPoint);
        assertEquals(Session124EventBridgeAudit.ResetContact.EQUAL_COORDINATES_ONLY,r.resetContact());
        ResetStateCertificate reset=run(M.nativeResetDifferentials.stateInputs(),new ResetStateRequest(request.reset.input.reset,request.transition.postState,request.reset.input.constraints),"NativeResetDifferential.constraint-transport");
        var shared=step(copy(request,request.policy,request.transition,reset,request.transfer));
        var joined=Session105TypedGraph.transfer(M,o.eventBridgeAuditInputs,new Session124EventBridgeAudit.Request(shared,null),op,Session124EventBridgeAudit.Result.class);
        assertEquals(Session124EventBridgeAudit.ResetContact.SHARED_REPRESENTED_POINT,joined.resetContact());
        assertEquals(r.gaps,joined.gaps);
        assertFalse(joined.nativeEventLiftDerived());
        assertFalse(r.nativeEventLiftDerived());assertFalse(r.chartSourceChanges);
        assertFalse(r.gaps.contains(Session124EventBridgeAudit.Gap.ACTUAL_ONE_DIMENSION_DROP_NOT_VERIFIED));
        assertTrue(r.gaps.contains(Session124EventBridgeAudit.Gap.NATIVE_SPATIAL_RANK_NOT_VERIFIED));
        assertTrue(r.gaps.contains(Session124EventBridgeAudit.Gap.EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT));
        CascadeState duplicate=step(request);assertEquals(s.identity.outputHash,duplicate.identity.outputHash);assertNotSame(s,duplicate);
        reject(()->new Session124EventBridgeAudit.Request(duplicate,h,0,null));
        reject(()->new Session124EventBridgeAudit.Request(s,h,1,null));
        Session124EventBridgeAudit.Result absent=Session124EventBridgeAudit.construct(new Session124EventBridgeAudit.Request(step(copy(request,null,null,null,null)),null));
        assertFalse(absent.representedComparatorStep);assertFalse(absent.actualQueueTransitionToResetPoint);
        assertEquals(Session124EventBridgeAudit.ResetContact.ABSENT,absent.resetContact());
        assertTrue(absent.gaps.contains(Session124EventBridgeAudit.Gap.TRANSITION_POST_STATE_ABSENT));
        assertTrue(absent.gaps.contains(Session124EventBridgeAudit.Gap.RESET_POST_STATE_ABSENT));
    }
    @Test public void absentPolicyOrProducerCannotMakeAnEvent(){
        CascadeStepRequest r=request("a",0,lengths(2,3),Rational.ONE,policy());
        CascadeState none=step(copy(r,null,r.transition,r.reset,r.transfer));assertEquals(CascadeState.Status.QUEUE_SEMANTICS_ABSENT,none.status);reject(()->history(none));
        assertEquals(CascadeState.Status.LOCAL_TRANSITION_NOT_DERIVED,step(copy(r,r.policy,null,r.reset,r.transfer)).status);
        assertEquals(CascadeState.Status.RESET_TRANSPORT_NOT_DERIVED,step(copy(r,r.policy,r.transition,null,r.transfer)).status);
        assertEquals(CascadeState.Status.TRANSFER_LAW_ABSENT,step(copy(r,r.policy,r.transition,r.reset,null)).status);
    }
    @Test public void actualResetCertificateWithoutPostStateCannotMakeACascadeEvent(){
        CascadeStepRequest r=request("a",0,lengths(2,3),Rational.ONE,policy());
        ResetStateCertificate noPost=run(M.nativeResetDifferentials.stateInputs(),new ResetStateRequest(r.reset.input.reset,null,r.reset.input.constraints),"NativeResetDifferential.constraint-transport");
        assertTrue(noPost.isValid());assertNull(noPost.postState);
        CascadeState blocked=step(copy(r,r.policy,r.transition,noPost,r.transfer));assertEquals(CascadeState.Status.RESET_TRANSPORT_NOT_DERIVED,blocked.status);assertNull(blocked.postStateHash);assertFalse(blocked.currentEventEnabled);reject(()->history(blocked));
    }
    @Test public void exactBoundaryTrichotomyUnderEveryExplicitBoundaryRule(){
        for(EventQueuePolicy.Boundary b:EventQueuePolicy.Boundary.values())for(Rational chi:new Rational[]{f(1,2),Rational.ONE,f(3,2)}){
            EventQueuePolicy p=policy("r",b,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,100);
            CascadeState s=step(request("a",0,lengths(2,3),chi,p));boolean enabled=b==EventQueuePolicy.Boundary.STRICT_ABOVE?chi.compareTo(Rational.ONE)>0:b==EventQueuePolicy.Boundary.AT_OR_ABOVE&&chi.compareTo(Rational.ONE)>=0;assertEquals(enabled,s.currentEventEnabled);if(b==EventQueuePolicy.Boundary.EXTERNAL_EVENT_REQUIRED)assertEquals(CascadeState.Status.EXTERNAL_EVENT_CERTIFICATE_REQUIRED,s.status);
        }
    }
    @Test public void rightLimitCandidateConventionIsExplicitNotDefault(){
        for(EventQueuePolicy.Continuity side:EventQueuePolicy.Continuity.values()){
            EventQueuePolicy p=policy("r",EventQueuePolicy.Boundary.STRICT_ABOVE,side,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,100);
            CascadeState s=step(request("r","a",0,0,lengths(2,3),f(1,2),q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,0),Rational.ZERO,Collections.singletonList("a")));assertEquals(f(5,4),s.chiAfter);assertEquals(side==EventQueuePolicy.Continuity.RIGHT_LIMIT_INPUT,s.currentEventEnabled);
        }
    }
    @Test public void postPredicateIsNeitherFutureExecutionNorFinality(){
        EventQueuePolicy p=policy("r",EventQueuePolicy.Boundary.STRICT_ABOVE,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,100);CascadeState s=step(request("a",0,lengths(2,3),Rational.ONE,p));assertFalse(s.currentEventEnabled);assertEquals(Boolean.TRUE,s.postBoundaryPredicate);assertFalse(s.physicalQueueClosureProven());assertFalse(s.fairnessProven());reject(()->history(s));
    }
    @Test public void tiesStayUnresolvedUnlessComparatorWordIsExplicit(){
        List<String> ties=Arrays.asList("a","b");EventQueuePolicy p=policy();CascadeStepRequest r=request("r","a",0,1,lengths(2,3),Rational.ONE,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,1),Rational.ZERO,ties);assertEquals(CascadeState.Status.EVENT_TIE_UNDERDETERMINED,step(r).status);
        EventQueuePolicy ordered=policy("r",p.boundary,p.continuity,EventQueuePolicy.Tie.DECLARED_WORD_ORDER,p.zeroTime,100);CascadeState s=step(copy(r,ordered,r.transition,r.reset,r.transfer));assertTrue(s.currentEventEnabled);assertFalse(s.input.policy.nativePolicy());assertFalse(s.fairnessProven());
    }
    @Test public void transferSymbolRequiresItsOwnEquation(){
        ContentTransferCertificate absent=transfer("r",null,null,null),symbol=transfer("r","ratio-equation",null,null);assertEquals(ContentTransferCertificate.Status.TRANSFER_LAW_ABSENT,absent.status);assertNull(absent.fraction);assertNull(absent.fractionSymbol);assertEquals(ContentTransferCertificate.Status.SYMBOLIC_RATIO_EQUATION,symbol.status);assertNull(symbol.fraction);assertNotNull(symbol.fractionSymbol);assertFalse(symbol.nativeTransfer());
        CascadeStepRequest r=request("a",0,lengths(2,3),Rational.ONE,policy());assertEquals(CascadeState.Status.POST_CONTENT_UNDETERMINED,step(copy(r,r.policy,r.transition,r.reset,symbol)).status);reject(()->new ContentTransferRequest("r",null,q(5),q(4)));
    }
    @Test public void exactDeclaredLossIsComputedNotFitted(){
        ContentTransferCertificate t=transfer("r","actual-ratio",q(5),q(4));assertEquals(f(1,5),t.fraction);assertTrue(t.isValid());assertFalse(t.nativeTransfer());reject(()->new ContentTransferRequest("r","not-a-loss",q(4),q(5)));
    }
    @Test public void zeroContentDoesNotDefineAZeroOverZeroFraction(){
        ContentTransferCertificate t=transfer("r","zero",Rational.ZERO,Rational.ZERO);assertEquals(ContentTransferCertificate.Status.TRANSFER_RATIO_UNDEFINED,t.status);assertNull(t.fraction);
        CascadeStepRequest r=request("a",0,lengths(2,3),Rational.ZERO,policy());CascadeState zero=step(copy(r,r.policy,r.transition,r.reset,t));assertEquals(Rational.ZERO,zero.chiAfter);assertFalse(zero.currentEventEnabled);
        CascadeStepRequest positive=request("a",0,lengths(2,3),Rational.ONE,policy());assertEquals(CascadeState.Status.TRIGGER_CONTENT_NORMALIZATION_INCONSISTENT,step(copy(positive,positive.policy,positive.transition,positive.reset,t)).status);
    }
    @Test public void actualSpatialRankCannotBeReplacedByPrescribedOne(){
        Rational[][] bad={{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ONE,Rational.ZERO,Rational.ZERO}};CascadeState s=step(request("r","a",0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),policy(),CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,bad,Rational.ZERO,Collections.singletonList("a")));assertEquals(Integer.valueOf(2),s.spatialRank);assertEquals(Integer.valueOf(1),s.geometricDimensionDrop);assertEquals(CascadeState.Status.RESET_SPATIAL_RANK_GEOMETRY_MISMATCH,s.status);assertNull(s.postStateHash);reject(()->history(s));
    }
    @Test public void coordinateGeometryNeedsMoreThanRankEquality(){
        Rational[][] j={{q(2),Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ONE,Rational.ZERO}};CascadeState s=step(request("r","a",0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),policy(),CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,j,Rational.ZERO,Collections.singletonList("a")));assertEquals(s.spatialRank,s.geometricDimensionDrop);assertEquals(CascadeState.Status.RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED,s.status);assertNull(s.postStateHash);
    }
    @Test public void warpedInputDoesNotUseTheFlatBoxCapacityFormula(){
        CascadeState s=step(request("r","a",0,1,lengths(2,3),Rational.ONE,q(10),q(10),policy(),CascadeStepRequest.Geometry.NONPRODUCT_OR_WARPED,drop(2,1),Rational.ZERO,Collections.singletonList("a")));assertEquals(CascadeState.Status.NONPRODUCT_CAPACITY_NOT_DERIVED,s.status);assertNull(s.capacity);assertNull(s.phi);assertNull(s.chiAfter);assertFalse(s.currentEventEnabled);
    }
    @Test public void sourcePointsRegionsAndInstanceOwnershipAreChecked(){
        CascadeStepRequest r=request("a",0,lengths(2,3),Rational.ONE,policy());EventQueuePolicy other=policy("other",r.policy.boundary,r.policy.continuity,r.policy.tie,r.policy.zeroTime,100);reject(()->copy(r,other,r.transition,r.reset,r.transfer));
        TransitionState wrong=run(M.nativeLocalDynamics.requests(),new LocalTransitionRequest(UpdateLaw.translation("r",new RationalVector(Rational.ZERO,Rational.ZERO)),"r",new RationalVector(f(1,4),f(1,4)),Rational.ZERO,zeros(1,2),new Rational[]{Rational.ZERO}),"NativeLocalDynamics.transition-apply");reject(()->copy(r,r.policy,wrong,r.reset,r.transfer));
        ConcreteMathematics second=new ConcreteMathematics();reject(()->M.flow(second.compactificationCascades.stepInputs(),Collections.singletonList(r)));
    }
    @Test public void explicitAxisIsNotAShortestAxisSubstitution(){CascadeState s=step(request("a",0,lengths(1,2,3),Rational.ONE,policy()));assertEquals(2,s.input.axis);assertEquals(f(2,11),s.phi);assertTrue(s.currentEventEnabled);}
    @Test public void historyCompositionIsAssociativeOnlyOnCompatibleActualWords(){
        EventQueuePolicy p=policy();CascadeState a=step(request("a",0,lengths(2,3,4,5),Rational.ONE,p)),b=step(request("b",0,lengths(2,3,4),a.chiAfter,p)),c=step(request("c",0,lengths(2,3),b.chiAfter,p));CascadeHistory ha=history(a),hb=history(b),hc=history(c);CascadeHistory left=compose(compose(ha,hb),hc),right=compose(ha,compose(hb,hc));assertEquals(left,right);assertEquals(3,left.nEvents());assertEquals(1,left.bursts().size());assertEquals(Integer.valueOf(3),left.qEff().get("COMPARATOR"));assertNull(left.nativeQEff());assertFalse(left.physicalQueueClosureProven());
        CascadeHistory normalized=(CascadeHistory)M.flow(M.compactificationCascades,Collections.singletonList(left)).performOneOperandOperation("history-normal-form").collectAlgebraItems().get(0).getResult();assertEquals(left,normalized);RationalVector counts=run(M.compactificationCascades.algebra(),left,"burst-decomposition");assertEquals(new RationalVector(q(3)),counts);
        CascadeState discontinuous=step(request("b",0,lengths(2,3,4),Rational.ONE,p));reject(()->compose(ha,history(discontinuous)));
        CascadeStepRequest later=request("r","b",1,2,lengths(2,3,4),a.chiAfter,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(3,2),Rational.ZERO,Collections.singletonList("b"));reject(()->compose(ha,history(step(later))));
        EventQueuePolicy capped=policy("r",p.boundary,p.continuity,p.tie,p.zeroTime,1);CascadeState ca=step(request("a",0,lengths(2,3,4),Rational.ONE,capped)),cb=step(request("b",0,lengths(2,3),ca.chiAfter,capped));reject(()->compose(history(ca),history(cb)));reject(()->compose(ha,history(ca)));
    }
    @Test public void alteredActualEventCannotPassItsValidityPredicate() throws Exception {
        CascadeState s=step(request("a",0,lengths(2,3),Rational.ONE,policy()));assertTrue(s.isValid());java.lang.reflect.Field f=CascadeState.class.getDeclaredField("currentEventEnabled");f.setAccessible(true);f.set(s,false);assertFalse(s.isValid());
    }
    @Test public void sameOrdinalTieWordGuardRejectsReverseOrderRatherThanMerelyExportingIt(){
        EventQueuePolicy old=policy(),p=policy("r",old.boundary,old.continuity,EventQueuePolicy.Tie.DECLARED_WORD_ORDER,old.zeroTime,100);List<String> ties=Arrays.asList("a","b");
        for(boolean reverse:new boolean[]{false,true}){String first=reverse?"b":"a",second=reverse?"a":"b";CascadeState a=step(request("r",first,0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(3,2),Rational.ZERO,ties)),b=step(request("r",second,0,1,lengths(2,3),a.chiAfter,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,1),Rational.ZERO,ties));
            CascadeHistory direct=new CascadeHistory(p,Arrays.asList(new CascadeHistory.Event(a),new CascadeHistory.Event(b)));if(reverse){assertFalse(direct.isValid());assertTrue(direct.invalidReason().contains("tie-word"));reject(()->compose(history(a),history(b)));}else{assertTrue(direct.isValid());assertEquals(2,compose(history(a),history(b)).nEvents());}
        }
    }
    @Test public void emptyWordsAreBothIdentitiesAndDoNotInventNativeStatus(){
        CascadeHistory h=history(step(request("a",0,lengths(2,3),Rational.ONE,policy()))),empty=CascadeHistory.empty();assertEquals(h,compose(empty,h));assertEquals(h,compose(h,empty));assertEquals(empty,compose(empty,empty));assertFalse(h.nativeHistory());assertFalse(empty.nativeHistory());assertEquals(h.canonicalKey().hashCode(),h.hashCode());assertFalse(h.fairnessProven());assertFalse(h.physicalQueueClosureProven());
    }
    @Test public void positiveElapsedTimeAndZeroTimeSegmentsRemainDistinct(){
        EventQueuePolicy p=policy();CascadeState a=step(request("a",0,lengths(2,3,4,5),Rational.ONE,p));CascadeState b=step(request("r","b",1,2,lengths(2,3,4),a.chiAfter,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(3,2),Rational.ONE,Collections.singletonList("b")));CascadeState c=step(request("c",1,lengths(2,3),b.chiAfter,p));CascadeHistory h=compose(history(a),compose(history(b),history(c)));assertEquals(2,h.bursts().size());assertEquals(1,h.bursts().get(0).size());assertEquals(2,h.bursts().get(1).size());assertEquals(Integer.valueOf(3),h.qEff().get("COMPARATOR"));
    }
    @Test public void decreasingOrdinalsAndRepeatedIdsFailAtTheActualWordBoundary(){
        EventQueuePolicy p=policy();CascadeState a=step(request("a",1,lengths(2,3,4),Rational.ONE,p)),earlier=step(request("b",0,lengths(2,3),a.chiAfter,p)),duplicate=step(request("a",1,lengths(2,3),a.chiAfter,p));reject(()->compose(history(a),history(earlier)));reject(()->compose(history(a),history(duplicate)));CascadeHistory absent=new CascadeHistory(Collections.singletonList(new CascadeHistory.Event(a)));assertFalse(absent.isValid());assertNotNull(absent.invalidReason());
    }
    @Test public void oneEventPerOrdinalIsNotTheFiniteZeroTimeWordPolicy(){
        EventQueuePolicy p=policy("r",EventQueuePolicy.Boundary.AT_OR_ABOVE,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.ONE_EVENT_PER_ORDINAL,100);CascadeState a=step(request("a",0,lengths(2,3,4),Rational.ONE,p)),b=step(request("b",0,lengths(2,3),a.chiAfter,p));reject(()->compose(history(a),history(b)));
    }
    @Test public void completeDeclaredPolicyCapIncludesBothEndpoints(){
        for(int cap:new int[]{1,10000})assertTrue(policy("r",EventQueuePolicy.Boundary.AT_OR_ABOVE,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,cap).isValid());for(int cap:new int[]{0,10001})reject(()->policy("r",EventQueuePolicy.Boundary.AT_OR_ABOVE,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,cap));
    }
    @Test public void publicProducerPayloadsContainActualMathematicalData(){
        CascadeState s=step(request("a",0,lengths(2,3),Rational.ONE,policy()));assertTrue(s.input.transfer.certificatePayload().contains("DECLARED_LOSS_RATIO"));assertTrue(s.input.transition.certificatePayload().contains("TRANSITION_COMPARATOR"));assertTrue(s.input.reset.input.reset.certificatePayload().length()>10);assertTrue(s.input.reset.isValid());assertTrue(s.input.reset.input.reset.isValid());assertNotNull(s.input.reset.input.reset.spatialKernel());assertEquals(1,s.input.reset.input.reset.spatialKernel().length);
    }
    private static CascadeHistory timedHistory(String region,String id,int ordinal,Rational[] l,Rational chi,EventQueuePolicy p,Rational elapsed){return history(step(request(region,id,ordinal,l.length-1,l,chi,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(l.length,l.length-1),elapsed,Collections.singletonList(id))));}
    private static String wordObservation(String label,CascadeHistory h){
        List<String> keys=new ArrayList<>(),events=new ArrayList<>();for(int k=0;k<h.events.size();k++){CascadeHistory.Event e=h.events.get(k);keys.add(e.key());events.add(observation(label+"-"+k,e.state));}List<Integer> segments=new ArrayList<>();for(List<CascadeHistory.Event> segment:h.bursts())segments.add(segment.size());return new TypedJson().raw("burst_lengths",segments.toString()).raw("identity",id(h.identity,h.canonicalKey(),"events="+h.nEvents())).s("canonical",h.canonicalKey()).raw("policy",h.policy==null?"null":new TypedJson().s("canonical",h.policy.canonical()).s("sha256",h.policy.definitionHash).s("region",h.policy.region).s("zero_time",h.policy.zeroTime.name()).i("max_events",h.policy.maxEvents).close()).ss("event_keys",keys).raw("event_records","["+String.join(",",events)+"]").i("events",h.nEvents()).i("comparator_rank",h.qEff().getOrDefault("COMPARATOR",0)).raw("native_q_eff","null").z("native",h.nativeHistory()).z("fairness",h.fairnessProven()).z("physical_queue_closure",h.physicalQueueClosureProven()).close();
    }
    private static String compositionObservation(String label,CascadeHistory a,CascadeHistory b){
        String output="null",error=null;try{output=wordObservation(label+"-out",compose(a,b));}catch(RuntimeException x){error=x.getClass().getName()+":"+x.getMessage();}return new TypedJson().s("label",label).s("attempt_operation","CascadeHistory.policy-compose").raw("left",wordObservation(label+"-left",a)).raw("right",wordObservation(label+"-right",b)).raw("output",output).s("error",error).close();
    }
    @Test public void exportActualMultiEventCompositionTraces() throws Exception {
        EventQueuePolicy p=policy();CascadeHistory a=timedHistory("r","a",0,lengths(2,3,4,5),Rational.ONE,p,Rational.ZERO);Rational ac=a.events.get(0).state.chiAfter;CascadeHistory b=timedHistory("r","b",0,lengths(2,3,4),ac,p,Rational.ZERO);Rational bc=b.events.get(0).state.chiAfter;CascadeHistory c=timedHistory("r","c",0,lengths(2,3),bc,p,Rational.ZERO);List<String> rows=new ArrayList<>();CascadeHistory ab=compose(a,b),bcw=compose(b,c);rows.add(compositionObservation("left-associated",ab,c));rows.add(compositionObservation("right-associated",a,bcw));rows.add(compositionObservation("empty-left",CascadeHistory.empty(),ab));rows.add(compositionObservation("empty-right",ab,CascadeHistory.empty()));
        CascadeHistory later=timedHistory("r","b",1,lengths(2,3,4),ac,p,Rational.ONE),last=timedHistory("r","c",1,lengths(2,3),later.events.get(0).state.chiAfter,p,Rational.ZERO);rows.add(compositionObservation("mixed-ordinals",a,compose(later,last)));
        rows.add(compositionObservation("state-discontinuity",a,timedHistory("r","b",0,lengths(2,3,4),Rational.ONE,p,Rational.ZERO)));rows.add(compositionObservation("duplicate-id",a,timedHistory("r","a",0,lengths(2,3,4),ac,p,Rational.ZERO)));rows.add(compositionObservation("time-ordinal-disagreement",a,timedHistory("r","b",1,lengths(2,3,4),ac,p,Rational.ZERO)));rows.add(compositionObservation("decreasing-ordinal",timedHistory("r","a",1,lengths(2,3,4,5),Rational.ONE,p,Rational.ZERO),b));
        EventQueuePolicy other=policy("other",p.boundary,p.continuity,p.tie,p.zeroTime,100);rows.add(compositionObservation("cross-region",a,timedHistory("other","b",0,lengths(2,3,4),ac,other,Rational.ZERO)));EventQueuePolicy strict=policy("r",EventQueuePolicy.Boundary.STRICT_ABOVE,p.continuity,p.tie,p.zeroTime,100);rows.add(compositionObservation("mixed-policy",a,timedHistory("r","b",0,lengths(2,3,4),ac,strict,Rational.ZERO)));
        EventQueuePolicy one=policy("r",p.boundary,p.continuity,p.tie,EventQueuePolicy.ZeroTime.ONE_EVENT_PER_ORDINAL,100);CascadeHistory oa=timedHistory("r","a",0,lengths(2,3,4),Rational.ONE,one,Rational.ZERO);rows.add(compositionObservation("zero-time-forbidden",oa,timedHistory("r","b",0,lengths(2,3),oa.events.get(0).state.chiAfter,one,Rational.ZERO)));rows.add(compositionObservation("positive-time-allowed",oa,timedHistory("r","b",1,lengths(2,3),oa.events.get(0).state.chiAfter,one,Rational.ONE)));
        EventQueuePolicy ordered=policy("r",p.boundary,p.continuity,EventQueuePolicy.Tie.DECLARED_WORD_ORDER,p.zeroTime,100);List<String> ties=Arrays.asList("a","b");CascadeHistory ta=history(step(request("r","a",0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),ordered,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(3,2),Rational.ZERO,ties))),tb=history(step(request("r","b",0,1,lengths(2,3),ta.events.get(0).state.chiAfter,q(10),q(10),ordered,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,1),Rational.ZERO,ties)));rows.add(compositionObservation("declared-tie-word",ta,tb));CascadeHistory reverseFirst=history(step(request("r","b",0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),ordered,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(3,2),Rational.ZERO,ties))),reverseLast=history(step(request("r","a",0,1,lengths(2,3),reverseFirst.events.get(0).state.chiAfter,q(10),q(10),ordered,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,1),Rational.ZERO,ties)));rows.add(compositionObservation("reversed-declared-tie",reverseFirst,reverseLast));
        java.nio.file.Path out=java.nio.file.Paths.get("target/session101-history-observations.jsonl");java.nio.file.Files.write(out,rows,java.nio.charset.StandardCharsets.UTF_8);assertEquals(15,rows.size());
    }
    @Test public void serializationPreservesPolicyAndActualParents() throws Exception {
        CascadeHistory h=history(step(request("a",0,lengths(2,3),Rational.ONE,policy())));java.io.ByteArrayOutputStream b=new java.io.ByteArrayOutputStream();try(java.io.ObjectOutputStream out=new java.io.ObjectOutputStream(b)){out.writeObject(h);}CascadeHistory copy;try(java.io.ObjectInputStream in=new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(b.toByteArray()))){copy=(CascadeHistory)in.readObject();}assertTrue(copy.isValid());assertEquals(h,copy);assertNotNull(M.compactificationCascades.admissionInputs().getTransferOperation(TriggerCascadeAdmission.SOURCE));assertNotNull(M.compactificationCascades.admissions().getTransferOperation(TriggerCascadeAdmission.STEP));
    }
    private static String id(DerivationIdentity d,String input,String payload){return new TypedJson().s("operation",d.operationId).s("run_id",d.runId).s("region",d.region).s("provenance",d.provenance.name()).s("input_canonical",input).s("payload_canonical",payload).s("input_sha256",d.inputHash).s("output_sha256",d.outputHash).close();}
    private static TypedJson vector(TypedJson j,String name,RationalVector x){if(x==null)return j.raw(name,"null");Rational[] a=new Rational[x.dimension()];for(int i=0;i<a.length;i++)a[i]=x.get(i);return j.rr(name,a);}
    private static String observation(String label,CascadeState s){
        CascadeStepRequest r=s.input;EventQueuePolicy p=r.policy;TypedJson j=new TypedJson().s("label",label).raw("identity",id(s.identity,r.canonical(),s.certificatePayload())).s("status",s.status.name()).s("event_id",r.eventId).ss("tie_set",r.tieSet()).s("geometry",r.geometry.name()).i("axis",r.axis).i("ordinal",r.ordinal).rr("extents",r.extents()).s("chi_before",r.chiBefore.toString()).r("phi",s.phi).r("chi_after",s.chiAfter).r("decision_trigger",s.decisionTrigger).s("pre_comparison",s.preComparison.name()).s("post_comparison",s.postComparison.name()).z("enabled",s.currentEventEnabled).raw("post_predicate",String.valueOf(s.postBoundaryPredicate)).raw("spatial_rank",String.valueOf(s.spatialRank)).raw("geometry_drop",String.valueOf(s.geometricDimensionDrop)).z("native_state",s.nativeState()).raw("native_event_rank","null").z("fairness_proven",s.fairnessProven()).z("physical_queue_closure",s.physicalQueueClosureProven()).s("pre_state_hash",s.preStateHash).s("post_state_hash",s.postStateHash);
        if(p==null)j.raw("policy","null");else j.raw("policy",new TypedJson().s("canonical",p.canonical()).s("sha256",p.definitionHash).s("boundary",p.boundary.name()).s("side",p.continuity.name()).s("ties",p.tie.name()).s("zero_time",p.zeroTime.name()).i("max_events",p.maxEvents).z("native",p.nativePolicy()).close());
        if(r.transition==null)j.raw("transition","null");else{j.raw("transition",id(r.transition.identity,r.transition.certificateInput(),r.transition.certificatePayload()));vector(j,"flow_pre",r.transition.request.preState);vector(j,"flow_post",r.transition.postState);j.s("law_canonical",r.transition.request.law.canonical()).s("law_sha256",r.transition.request.law.hash());}
        if(r.transfer==null)j.raw("transfer","null");else j.raw("transfer",new TypedJson().raw("identity",id(r.transfer.identity,r.transfer.input.canonical(),r.transfer.certificatePayload())).s("status",r.transfer.status.name()).r("before",r.transfer.input.before).r("after",r.transfer.input.after).r("fraction",r.transfer.fraction).s("symbol",r.transfer.fractionSymbol).z("native",r.transfer.nativeTransfer()).close());
        if(r.reset==null)j.raw("reset","null");else{ResetDifferentialCertificate d=r.reset.input.reset;j.raw("reset",id(r.reset.identity,r.reset.input.canonical(),r.reset.certificatePayload()));j.raw("differential",id(d.identity,d.input.canonical(),d.certificatePayload())).rm("J",d.input.jacobian()).rm("inclusion",d.input.spatialInclusion()).raw("full_nullity",String.valueOf(d.fullNullity)).raw("spatial_nullity",String.valueOf(d.spatialNullity)).z("module_verified",r.reset.moduleMapVerified);vector(j,"reset_pre",r.reset.input.preState);vector(j,"reset_post",r.reset.postState);}
        j.raw("capacity",s.capacity==null?"null":s.capacity.json());
        if(!s.currentEventEnabled)j.raw("history","null");else{CascadeHistory h=history(s);CascadeHistory.Event e=h.events.get(0);j.raw("history",new TypedJson().raw("identity",id(h.identity,h.canonicalKey(),"events="+h.nEvents())).s("event_key",e.key()).i("from_D",e.fromD).i("to_D",e.toD).i("rank",e.rank).s("rank_kind",e.rankKind).s("transition_hash",e.transitionHash).s("spatial_certificate_hash",e.spatialRankHash).i("q_source_prescribed",e.qSourcePrescribed).s("q_source_provenance",e.qSourceProvenance.name()).raw("native_q_eff","null").close());}return j.close();
    }
    @Test public void exportActualPolicyBoundaryAndProducerRecords() throws Exception {
        List<String> rows=new ArrayList<>();int i=0;
        for(EventQueuePolicy.Boundary b:EventQueuePolicy.Boundary.values())for(EventQueuePolicy.Continuity side:EventQueuePolicy.Continuity.values())for(Rational chi:new Rational[]{f(1,2),Rational.ONE,f(3,2)}){
            EventQueuePolicy p=policy("r",b,side,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,100);CascadeStepRequest r=request("r","boundary-"+i,0,0,lengths(2,3),chi,q(10),q(10),p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,0),Rational.ZERO,Collections.singletonList("boundary-"+i));CascadeState s=run(M.compactificationCascades.stepInputs(),r,"CascadeHistory.queue-boundary");rows.add(observation("boundary-"+(i++),s));
        }
        CascadeStepRequest r=request("a",0,lengths(2,3),Rational.ONE,policy());rows.add(observation("missing-policy",step(copy(r,null,r.transition,r.reset,r.transfer))));rows.add(observation("missing-transition",step(copy(r,r.policy,null,r.reset,r.transfer))));rows.add(observation("missing-reset",step(copy(r,r.policy,r.transition,null,r.transfer))));rows.add(observation("missing-transfer",step(copy(r,r.policy,r.transition,r.reset,null))));rows.add(observation("symbolic-transfer",step(copy(r,r.policy,r.transition,r.reset,transfer("r","symbolic",null,null)))));
        rows.add(observation("numeric-loss",step(copy(r,r.policy,r.transition,r.reset,transfer("r","declared-loss",q(10),q(7))))));
        rows.add(observation("nonproduct",step(request("r","a",0,1,lengths(2,3),Rational.ONE,q(10),q(10),policy(),CascadeStepRequest.Geometry.NONPRODUCT_OR_WARPED,drop(2,1),Rational.ZERO,Collections.singletonList("a")))));
        Rational[][] bad={{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ONE,Rational.ZERO,Rational.ZERO}};rows.add(observation("rank-mismatch",step(request("r","a",0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),policy(),CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,bad,Rational.ZERO,Collections.singletonList("a")))));
        Rational[][] scaled={{q(2),Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ONE,Rational.ZERO}};rows.add(observation("geometry-mismatch",step(request("r","a",0,2,lengths(2,3,4),Rational.ONE,q(10),q(10),policy(),CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,scaled,Rational.ZERO,Collections.singletonList("a")))));
        rows.add(observation("zero-content",step(request("r","a",0,1,lengths(2,3),Rational.ZERO,Rational.ZERO,Rational.ZERO,policy(),CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,1),Rational.ZERO,Collections.singletonList("a")))));
        List<String> tieNames=Arrays.asList("a","b");
        for(EventQueuePolicy.Tie tie:EventQueuePolicy.Tie.values()){
            EventQueuePolicy tp=policy("r",EventQueuePolicy.Boundary.AT_OR_ABOVE,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,tie,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,100);
            rows.add(observation("tie-"+tie,step(request("r","a",0,1,lengths(2,3),Rational.ONE,q(10),q(10),tp,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,drop(2,1),Rational.ZERO,tieNames))));
        }
        java.nio.file.Path p=java.nio.file.Paths.get("target/session101-queue-observations.jsonl");java.nio.file.Files.createDirectories(p.getParent());java.nio.file.Files.write(p,rows,java.nio.charset.StandardCharsets.UTF_8);assertEquals(30,rows.size());
    }
}
