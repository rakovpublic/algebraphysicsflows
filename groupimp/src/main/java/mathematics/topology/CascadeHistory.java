package mathematics.topology;

import java.io.Serializable;
import java.util.*;

/**
 * Session 100 (T8121-T8130, Rules 185, 192, lock C58): carrier of {@code CompactificationCascadeAlgebra}. A cascade history is a finite word of elementary events; every event names its
 * local region, its time ordinal (events of one region with equal ordinal form a zero-duration word), the dimensions before/after, the folded axis label, its rank and rank kind
 * (METRIC_ONLY from a metric-projection reset, COMPARATOR from an external reset), the producing reset operation id and result hash and the capacity-ratio operation id and result hash.
 * Validity requires an explicit policy and actual compatible transition/reset/constraint/transfer producers, certified spatial rank and geometric decrease, and state/time continuity.
 * Different local regions are not merged. The represented-word order is preserved; its same-ordinal segments do not prove complete physical queue closure or fairness.
 */
public final class CascadeHistory implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final class Event implements Serializable { private static final long serialVersionUID = 1L;
        public final String region, axis, rankKind, resetOp, resetHash, capacityOp, capacityHash, completion; public final int ordinal, fromD, toD, rank;
        public final CascadeState state;
        public final String transitionOp,transitionHash,spatialRankOp,spatialRankHash;
        public final Integer qSourcePrescribed;
        public final DerivationProvenance qSourceProvenance;
        public Event(String region, int ordinal, int fromD, String axis, int rank, String rankKind, String completion, String resetOp, String resetHash, String capacityOp, String capacityHash) {
            this.region = region; this.ordinal = ordinal; this.fromD = fromD; this.toD = fromD - rank; this.axis = axis; this.rank = rank; this.rankKind = rankKind; this.completion = completion;
            this.resetOp = resetOp; this.resetHash = resetHash; this.capacityOp = capacityOp; this.capacityHash = capacityHash; this.state=null;transitionOp=transitionHash=spatialRankOp=spatialRankHash=null;qSourcePrescribed=null;qSourceProvenance=null; }
        public Event(CascadeState s) {
            if(s==null||!s.isValid()||!s.currentEventEnabled)throw new IllegalArgumentException("validated enabled event with actual reset/policy producers required");
            state=s;region=s.input.region;ordinal=s.input.ordinal;fromD=s.input.reset.input.preState.dimension()+1;toD=s.input.reset.postState.dimension()+1;axis=Integer.toString(s.input.axis);rank=s.spatialRank;rankKind="COMPARATOR";completion="DECLARED_PRODUCT_KK_EVENT";
            if(fromD-toD!=rank)throw new IllegalArgumentException("certified spatial rank/geometric decrease mismatch");
            resetOp=s.input.reset.identity.operationId;resetHash=s.input.reset.identity.outputHash;capacityOp=s.capacityProducerOperation();capacityHash=s.capacity.resultHash();
            transitionOp=s.input.transition.identity.operationId;transitionHash=s.input.transition.identity.outputHash;
            spatialRankOp=s.input.reset.input.reset.identity.operationId;spatialRankHash=s.input.reset.input.reset.identity.outputHash;
            qSourcePrescribed=s.qSourcePrescribed;qSourceProvenance=s.qSourceProvenance;
        }
        boolean refsOk() { return nz(region) && nz(axis) && nz(resetOp) && nz(resetHash) && nz(capacityOp) && nz(capacityHash) && rank >= 1 && ("METRIC_ONLY".equals(rankKind) || "COMPARATOR".equals(rankKind)) && fromD >= 2; }
        static boolean nz(String s) { return s != null && !s.isEmpty(); }
        public String key() { return region + "#" + ordinal + "#" + fromD + "->" + toD + "#" + axis + "#" + rank + "#" + rankKind + "#" + completion + "#" + resetOp + ":" + resetHash + "#" + capacityOp + ":" + capacityHash + (state==null?"#LEGACY_NO_QUEUE":("#event="+state.input.eventId+"#policy="+state.input.policy.definitionHash+"#pre="+state.preStateHash+"#post="+state.postStateHash+"#state="+state.identity.outputHash+"#transition="+transitionOp+":"+transitionHash+"#spatial="+spatialRankOp+":"+spatialRankHash+"#qsource="+qSourcePrescribed+":"+qSourceProvenance)); }
        @Override public boolean equals(Object o) { return o instanceof Event && ((Event) o).key().equals(key()); }
        @Override public int hashCode() { return key().hashCode(); } }

    public final List<Event> events;
    public final EventQueuePolicy policy;
    public final DerivationIdentity identity;
    public CascadeHistory(List<Event> events) { this(null,events,"DECLARED_HISTORY_INPUT"); }
    public CascadeHistory(EventQueuePolicy policy,List<Event> events) { this(policy,events,"DECLARED_HISTORY_INPUT"); }
    private CascadeHistory(EventQueuePolicy policy,List<Event> events,String operation) {
        if(events==null)throw new IllegalArgumentException("explicit event word required");
        this.events=Collections.unmodifiableList(new ArrayList<>(events));this.policy=policy;
        identity=new DerivationIdentity(operation,canonicalKey(),"events="+events.size(),policy==null?"EMPTY_HISTORY":policy.region,DerivationProvenance.EXTERNAL_COMPARATOR);
    }
    public static CascadeHistory fromState(CascadeState state){return new CascadeHistory(state.input.policy,Collections.singletonList(new Event(state)),"CascadeHistory.event-history");}
    public static CascadeHistory empty() { return new CascadeHistory(Collections.emptyList()); }

    public boolean isValid() { return invalidReason() == null && identity!=null && identity.validFor(identity.operationId,canonicalKey(),"events="+events.size(),policy==null?"EMPTY_HISTORY":policy.region,DerivationProvenance.EXTERNAL_COMPARATOR); }
    public String invalidReason() { Map<String, Event> last = new HashMap<>();
        if(!events.isEmpty()&&(policy==null||!policy.isValid()))return "QUEUE_SEMANTICS_ABSENT: nonempty history needs a complete policy";
        if(policy!=null&&events.size()>policy.maxEvents)return "explicit queue event cap exceeded";
        Set<String> ids=new HashSet<>();
        for (Event e : events) {
            if(e==null||!e.refsOk())return "event references or rank missing (Rule 192)";
            if(e.state==null||!e.state.isValid()||!e.state.currentEventEnabled)return "actual event/reset/constraint producers required";
            if(!e.equals(new Event(e.state)))return "event fields do not match actual state/rank producers";
            if(!policy.region.equals(e.region)||!policy.compatible(e.state.input.policy))return "cross-region event or incompatible policy hash";
            if(!ids.add(e.state.input.eventId))return "duplicate event ID/re-entrancy";
            Event p = last.get(e.region);
            if(p!=null){
                if(!p.state.postStateHash.equals(e.state.preStateHash))return "post/pre state hash discontinuity";
                ResetStateRequest.ConstraintModule pc=p.state.input.reset.input.constraints,ec=e.state.input.reset.input.constraints;
                if(!pc.postGenerators.equals(ec.preGenerators)||!pc.postConstants.equals(ec.preConstants))return "constraint module codomain/domain mismatch";
                if(p.ordinal==e.ordinal&&policy.zeroTime==EventQueuePolicy.ZeroTime.ONE_EVENT_PER_ORDINAL)return "zero-time processing forbidden by policy";
                int elapsed=e.state.input.transition.request.parameter.signum();
                if(p.ordinal==e.ordinal&&elapsed!=0||p.ordinal<e.ordinal&&elapsed<=0)return "ordinal/actual local elapsed-time mismatch";
                if(p.ordinal==e.ordinal&&(p.state.input.tieSet().size()>1||e.state.input.tieSet().size()>1)&&(!p.state.input.tieSet().equals(e.state.input.tieSet())||p.state.input.tieSet().indexOf(p.state.input.eventId)>=e.state.input.tieSet().indexOf(e.state.input.eventId)))return "declared tie-word order mismatch";
            }
            if (p != null) { if (p.toD != e.fromD) return "region " + e.region + ": dimension discontinuity " + p.toD + " -> " + e.fromD; if (e.ordinal < p.ordinal) return "region " + e.region + ": ordinal decreases"; }
            last.put(e.region, e); } return null; }
    /** Concatenation (associative; the identity is the empty history). Throws if the result is invalid. */
    public CascadeHistory compose(CascadeHistory o) { return composeUnder("CascadeHistory.compose-event",o); }
    public CascadeHistory composeUnder(String operation,CascadeHistory o) {
        if(o==null||!isValid()||!o.isValid())throw mathematics.core.MathFailure.invalid("valid policy histories required");
        if(policy!=null&&o.policy!=null&&!policy.compatible(o.policy))throw mathematics.core.MathFailure.invalid("history policy hashes or local regions disagree");
        List<Event> l=new ArrayList<>(events);l.addAll(o.events);CascadeHistory h=new CascadeHistory(policy==null?o.policy:policy,l,operation);
        if(!h.isValid())throw mathematics.core.MathFailure.invalid("composition invalid: "+h.invalidReason());return h;
    }
    /** q_eff = sum of ranks, keyed by rank kind (METRIC_ONLY / COMPARATOR); a native value is never produced here. */
    public Map<String, Integer> qEff() { if(!isValid())throw mathematics.core.MathFailure.invalid(invalidReason());Map<String, Integer> m = new TreeMap<>(); for (Event e : events) m.merge(e.rankKind, e.rank, Integer::sum); return m; }
    public int nEvents() { return events.size(); }
    /** Unique maximal same-ordinal subwords of the represented word, not proof of complete physical bursts. */
    public List<List<Event>> bursts() { if(!isValid())throw mathematics.core.MathFailure.invalid(invalidReason());LinkedHashMap<String, List<Event>> m = new LinkedHashMap<>(); for (Event e : events) m.computeIfAbsent(e.region + "#" + e.ordinal, k -> new ArrayList<>()).add(e); return new ArrayList<>(m.values()); }
    public CascadeHistory normalForm() { if(!isValid())throw mathematics.core.MathFailure.invalid(invalidReason());return new CascadeHistory(policy,events,"CascadeHistory.history-normal-form"); }
    public String canonicalKey() { StringBuilder b = new StringBuilder(policy==null?"EMPTY_OR_LEGACY":policy.definitionHash); for (Event e : events) b.append(e==null?"NULL":e.key()).append(';'); return b.toString(); }
    /** AD-226 serialization is a hard-core condition,not an adopted ordering or trigger law.
     * Declared higher-rank comparators remain inspectable but cannot satisfy the sequential core. */
    public boolean sequentialCoreCompatible(){if(!isValid())return false;for(Event e:events)if(e.rank!=1)return false;return true;}
    public boolean simultaneousCollapseAdopted(){return false;}
    public Integer nativeQEff(){return null;}
    public boolean nativeHistory(){return false;}
    public boolean fairnessProven(){return false;}
    public boolean physicalQueueClosureProven(){return false;}
    @Override public boolean equals(Object o) { return o instanceof CascadeHistory && ((CascadeHistory) o).canonicalKey().equals(canonicalKey()); }
    @Override public int hashCode() { return canonicalKey().hashCode(); }
    @Override public String toString() { return isValid()?"CascadeHistory[" + events.size() + " events, bursts " + bursts().size() + ", q_eff " + qEff() + "]":"CascadeHistory[INVALID: "+invalidReason()+"]"; }
}
