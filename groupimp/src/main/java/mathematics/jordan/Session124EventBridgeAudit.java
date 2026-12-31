package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.topology.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Inspects the actual producer chain without treating chart arrows as event maps. */
public final class Session124EventBridgeAudit {
 private Session124EventBridgeAudit(){}
 public enum Gap {
  TRANSITION_POST_STATE_ABSENT, TRANSITION_NOT_NATIVE, RESET_POST_STATE_ABSENT, RESET_NOT_NATIVE,
  TRANSFER_NOT_NATIVE, LOCAL_POLICY_NOT_NATIVE, EVENT_NOT_ENABLED, EVENT_NOT_NATIVE,
  ACTUAL_ONE_DIMENSION_DROP_NOT_VERIFIED, NATIVE_SPATIAL_RANK_NOT_VERIFIED,
  EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT, EVENT_AFFINE_LIFT_NOT_DERIVED
 }
 /** Point contact is strictly weaker than an authenticated event-to-marking arrow. */
 public enum ResetContact { ABSENT, DISTINCT_COORDINATES, EQUAL_COORDINATES_ONLY, SHARED_REPRESENTED_POINT }
 public static final class Request implements Serializable {
  public final CascadeState event;
  public final CascadeHistory word;
  public final int wordIndex;
  public final Session124ConfigurationJets.Arrow chartComparison;
  public Request(CascadeState event,Session124ConfigurationJets.Arrow arrow){this(event,null,-1,arrow);}
  public Request(CascadeState event,CascadeHistory word,int index,Session124ConfigurationJets.Arrow arrow){
   this.event=event;this.word=word;wordIndex=index;chartComparison=arrow;
   need(valid(),"valid cascade producer and identical actual word member if a word is supplied");
  }
  public boolean valid(){
   if(event==null||!event.isValid()||chartComparison!=null&&!chartComparison.valid())return false;
   return word==null?wordIndex==-1:word.isValid()&&wordIndex>=0&&wordIndex<word.events.size()&&word.events.get(wordIndex).state==event;
  }
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final Set<Gap> gaps;
  public final boolean representedComparatorStep,chartSourceChanges,actualQueueTransitionToResetPoint;
  public final String scope="CURRENT_CASCADE_PRODUCERS_ONLY; NO_EVENT_TO_LABEL_FUNCTOR";
  private Result(Request p){
   parents=p;gaps=Collections.unmodifiableSet(inspect(p.event));
   representedComparatorStep=declared(p.event);chartSourceChanges=sourceChanges(p);
   actualQueueTransitionToResetPoint=sameResetPoint(p.event);
  }
  public boolean valid(){return parents.valid()&&gaps.equals(inspect(parents.event))&&representedComparatorStep==declared(parents.event)
    &&chartSourceChanges==sourceChanges(parents)&&actualQueueTransitionToResetPoint==sameResetPoint(parents.event);}
  /** Distinguishes value equality from reuse of the actual represented input point.
   * Even reuse of that object attests neither native state identity nor a marking fibre. */
  public ResetContact resetContact(){return contact(parents.event);}
  public boolean nativeEventLiftDerived(){return false;}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"valid actual event audit request");return new Result(p);}
 /** A consumer-side cut, not a constructor of an S89 edge or a marking. */
 public static final class TraceBoundary implements Serializable {
  private static final long serialVersionUID=1L;
  public enum Status { SOURCE_ADMISSION_BLOCKED, NO_EXECUTED_DECLARED_EVENT, DECLARED_EVENT_HAS_NO_MARKING_PROJECTION }
  public final TriggerCascadeAdmission.Trace trace;
  public final Status status;
  public final Result eventAudit;
  public final String s112Input="actual Session89Local.LocalAction and explicit Session112SourceFlag.Marking";
  public final String s111Input="actual admitted Session111SourceInteraction.Result for a source reduction";
  private TraceBoundary(TriggerCascadeAdmission.Trace t){
   trace=t;
   var p=t.parents();
   status=status(p);
   eventAudit=p.history==null?null:construct(new Request(p.queue,p.history,0,null));
  }
  private static Status status(TriggerCascadeAdmission.TraceInput p){
   if(TriggerCascadeAdmission.SOURCE.equals(p.admission.operation()))return Status.SOURCE_ADMISSION_BLOCKED;
   return p.history==null?Status.NO_EXECUTED_DECLARED_EVENT:Status.DECLARED_EVENT_HAS_NO_MARKING_PROJECTION;
  }
  public boolean valid(){
   if(trace==null||!trace.valid()||status!=status(trace.parents()))return false;
   var p=trace.parents();
   if(p.history==null)return eventAudit==null;
   return eventAudit!=null&&eventAudit.valid()&&eventAudit.parents.event==p.queue&&eventAudit.parents.word==p.history
     &&eventAudit.parents.wordIndex==0&&eventAudit.gaps.contains(Gap.EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT);
  }
 }
 public static TraceBoundary inspectTrace(TriggerCascadeAdmission.Trace trace){
  need(trace!=null&&trace.valid(),"actual validated cascade trace required, not a receipt reconstruction");
  return new TraceBoundary(trace);
 }
 private static boolean declared(CascadeState s){return s.currentEventEnabled&&s.status==CascadeState.Status.DECLARED_COMPARATOR_EVENT;}
 private static boolean sourceChanges(Request p){return p.chartComparison!=null&&p.chartComparison.parents.from!=p.chartComparison.parents.to;}
 private static boolean sameResetPoint(CascadeState s){
  var contact=contact(s);
  return contact==ResetContact.SHARED_REPRESENTED_POINT||contact==ResetContact.EQUAL_COORDINATES_ONLY;
 }
 private static ResetContact contact(CascadeState s){
  TransitionState t=s.input.transition;ResetStateCertificate r=s.input.reset;
  if(t==null||t.postState==null||r==null||r.input.preState==null)return ResetContact.ABSENT;
  if(t.postState==r.input.preState)return ResetContact.SHARED_REPRESENTED_POINT;
  return t.postState.equals(r.input.preState)?ResetContact.EQUAL_COORDINATES_ONLY:ResetContact.DISTINCT_COORDINATES;
 }
 private static EnumSet<Gap> inspect(CascadeState s){
  TransitionState t=s.input.transition;ResetStateCertificate r=s.input.reset;
  EnumSet<Gap> g=EnumSet.of(Gap.EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT,Gap.EVENT_AFFINE_LIFT_NOT_DERIVED);
  if(t==null||t.postState==null)g.add(Gap.TRANSITION_POST_STATE_ABSENT);
  if(t==null||!t.nativeTransition())g.add(Gap.TRANSITION_NOT_NATIVE);
  if(r==null||r.postState==null)g.add(Gap.RESET_POST_STATE_ABSENT);
  if(r==null||!r.nativeReset()||!r.input.reset.nativeMap())g.add(Gap.RESET_NOT_NATIVE);
  if(s.input.transfer==null||!s.input.transfer.nativeTransfer())g.add(Gap.TRANSFER_NOT_NATIVE);
  if(s.input.policy==null||!s.input.policy.nativePolicy())g.add(Gap.LOCAL_POLICY_NOT_NATIVE);
  if(!s.currentEventEnabled)g.add(Gap.EVENT_NOT_ENABLED);
  if(!s.nativeState())g.add(Gap.EVENT_NOT_NATIVE);
  if(!Integer.valueOf(1).equals(s.geometricDimensionDrop)||!Integer.valueOf(1).equals(s.spatialRank))g.add(Gap.ACTUAL_ONE_DIMENSION_DROP_NOT_VERIFIED);
  if(!Integer.valueOf(1).equals(s.nativeEventRank()))g.add(Gap.NATIVE_SPATIAL_RANK_NOT_VERIFIED);
  return g;
 }
}
