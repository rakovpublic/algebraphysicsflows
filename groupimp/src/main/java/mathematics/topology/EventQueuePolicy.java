package mathematics.topology;

import java.io.Serializable;
import java.util.Objects;
import mathematics.numbers.Rational;

/** Explicit local comparator policy. A finite supplied prefix does not prove fairness or physical queue closure. */
public final class EventQueuePolicy implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Boundary { STRICT_ABOVE, AT_OR_ABOVE, EXTERNAL_EVENT_REQUIRED }
    public enum Tie { RETURN_TIE_SET, DECLARED_WORD_ORDER }
    public enum Continuity { LEFT_LIMIT_INPUT, RIGHT_LIMIT_INPUT }
    public enum ZeroTime { ONE_EVENT_PER_ORDINAL, FINITE_DISTINCT_EVENT_WORD }
    public enum Reentrancy { REJECT_REPEATED_EVENT_ID }
    public enum Missing { BLOCK }
    public enum Fairness { NOT_ESTABLISHED_FINITE_PREFIX_ONLY }
    public enum Termination { STRICT_SPATIAL_DIMENSION_DECREASE }
    public final String id,version,region,definitionHash;
    public final Boundary boundary;
    public final Tie tie;
    public final Continuity continuity;
    public final ZeroTime zeroTime;
    public final Missing missing;
    public final Fairness fairness;
    public final Termination termination;
    public final int maxEvents;
    public final boolean rejectDuplicateEventIds=true;
    public final Reentrancy reentrancy=Reentrancy.REJECT_REPEATED_EVENT_ID;
    public EventQueuePolicy(String id,String version,String region,Boundary boundary,Tie tie,Continuity continuity,ZeroTime zeroTime,Missing missing,Fairness fairness,Termination termination,int maxEvents){
        this.id=DerivationIdentity.requireText(id);this.version=DerivationIdentity.requireText(version);this.region=DerivationIdentity.requireText(region);
        this.boundary=Objects.requireNonNull(boundary);this.tie=Objects.requireNonNull(tie);this.continuity=Objects.requireNonNull(continuity);this.zeroTime=Objects.requireNonNull(zeroTime);this.missing=Objects.requireNonNull(missing);this.fairness=Objects.requireNonNull(fairness);this.termination=Objects.requireNonNull(termination);
        if(maxEvents<1||maxEvents>10000)throw new IllegalArgumentException("explicit event cap1..10000 required");this.maxEvents=maxEvents;definitionHash=DerivationIdentity.digest(canonical());
    }
    public String canonical(){return id+";"+version+";region="+region+";order=NONDECREASING_ORDINAL;boundary="+boundary+";ties="+tie+";continuity="+continuity+";zero="+zeroTime+";missing="+missing+";fairness="+fairness+";termination="+termination+";reentrancy=REJECT_DUPLICATE_EVENT_IDS;cap="+maxEvents+";provenance=DECLARED_COMPARATOR_QUEUE";}
    public boolean enables(Rational chi){if(chi==null)throw new IllegalArgumentException("actual trigger value required");return boundary==Boundary.STRICT_ABOVE?chi.compareTo(Rational.ONE)>0:boundary==Boundary.AT_OR_ABOVE&&chi.compareTo(Rational.ONE)>=0;}
    /** AD-226: comparator eligibility, including AT_OR_ABOVE, never supplies a native trigger. */
    public String nativeTriggerStatus(Rational chi){if(chi==null)throw new IllegalArgumentException("actual trigger value required");return chi.equals(Rational.ONE)?"BOUNDARY_NATIVE_TRIGGER_UNRESOLVED":"NATIVE_TRIGGER_UPDATE_LAW_ABSENT";}
    public boolean nativeFiringEnabled(Rational chi){nativeTriggerStatus(chi);return false;}
    public boolean nativeOrderingAdopted(){return false;}
    public boolean nativePolicy(){return false;}
    public boolean isValid(){try{return definitionHash.equals(new EventQueuePolicy(id,version,region,boundary,tie,continuity,zeroTime,missing,fairness,termination,maxEvents).definitionHash);}catch(RuntimeException e){return false;}}
    public boolean compatible(EventQueuePolicy p){return p!=null&&region.equals(p.region)&&definitionHash.equals(p.definitionHash);}
}
