package mathematics.topology;

import java.io.Serializable;
import java.util.*;

/**
 * Session 100 (T8121-T8130, Rules 185, 192, lock C58): carrier of {@code CompactificationCascadeAlgebra}. A cascade history is a finite word of elementary events; every event names its
 * local region, its time ordinal (events of one region with equal ordinal form a zero-duration word), the dimensions before/after, the folded axis label, its rank and rank kind
 * (METRIC_ONLY from a metric-projection reset, COMPARATOR from an external reset), the producing reset operation id and result hash and the capacity-ratio operation id and result hash.
 * Validity: references present, rank >= 1, toD = fromD - rank, and per region the events are dimension-continuous with non-decreasing ordinals. Histories of distinct regions commute
 * (asynchronous locality); the normal form orders events by (region, ordinal, fromD descending). A burst is a maximal same-region, same-ordinal subword; q_burst counts its events and is
 * never stored as an event rank.
 */
public final class CascadeHistory implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final class Event implements Serializable { private static final long serialVersionUID = 1L;
        public final String region, axis, rankKind, resetOp, resetHash, capacityOp, capacityHash, completion; public final int ordinal, fromD, toD, rank;
        public Event(String region, int ordinal, int fromD, String axis, int rank, String rankKind, String completion, String resetOp, String resetHash, String capacityOp, String capacityHash) {
            this.region = region; this.ordinal = ordinal; this.fromD = fromD; this.toD = fromD - rank; this.axis = axis; this.rank = rank; this.rankKind = rankKind; this.completion = completion;
            this.resetOp = resetOp; this.resetHash = resetHash; this.capacityOp = capacityOp; this.capacityHash = capacityHash; }
        boolean refsOk() { return nz(region) && nz(axis) && nz(resetOp) && nz(resetHash) && nz(capacityOp) && nz(capacityHash) && rank >= 1 && (rankKind.equals("METRIC_ONLY") || rankKind.equals("COMPARATOR")) && fromD >= 2; }
        static boolean nz(String s) { return s != null && !s.isEmpty(); }
        public String key() { return region + "#" + ordinal + "#" + fromD + "->" + toD + "#" + axis + "#" + rank + "#" + rankKind + "#" + completion + "#" + resetOp + ":" + resetHash + "#" + capacityOp + ":" + capacityHash; }
        @Override public boolean equals(Object o) { return o instanceof Event && ((Event) o).key().equals(key()); }
        @Override public int hashCode() { return key().hashCode(); } }

    public final List<Event> events;
    public CascadeHistory(List<Event> events) { this.events = Collections.unmodifiableList(new ArrayList<>(events)); }
    public static CascadeHistory empty() { return new CascadeHistory(Collections.emptyList()); }

    public boolean isValid() { return invalidReason() == null; }
    public String invalidReason() { Map<String, Event> last = new HashMap<>();
        for (Event e : events) { if (!e.refsOk()) return "event references or rank missing (Rule 192)"; Event p = last.get(e.region);
            if (p != null) { if (p.toD != e.fromD) return "region " + e.region + ": dimension discontinuity " + p.toD + " -> " + e.fromD; if (e.ordinal < p.ordinal) return "region " + e.region + ": ordinal decreases"; }
            last.put(e.region, e); } return null; }
    /** Concatenation (associative; the identity is the empty history). Throws if the result is invalid. */
    public CascadeHistory compose(CascadeHistory o) { List<Event> l = new ArrayList<>(events); l.addAll(o.events); CascadeHistory h = new CascadeHistory(l); if (!h.isValid()) throw mathematics.core.MathFailure.invalid("composition invalid: " + h.invalidReason()); return h; }
    /** q_eff = sum of ranks, keyed by rank kind (METRIC_ONLY / COMPARATOR); a native value is never produced here. */
    public Map<String, Integer> qEff() { Map<String, Integer> m = new TreeMap<>(); for (Event e : events) m.merge(e.rankKind, e.rank, Integer::sum); return m; }
    public int nEvents() { return events.size(); }
    /** Unique maximal decomposition into bursts (same region, same ordinal); order of first occurrence. */
    public List<List<Event>> bursts() { LinkedHashMap<String, List<Event>> m = new LinkedHashMap<>(); for (Event e : events) m.computeIfAbsent(e.region + "#" + e.ordinal, k -> new ArrayList<>()).add(e); return new ArrayList<>(m.values()); }
    public CascadeHistory normalForm() { List<Event> l = new ArrayList<>(events); l.sort(Comparator.comparing((Event e) -> e.region).thenComparingInt(e -> e.ordinal).thenComparing(e -> -e.fromD)); return new CascadeHistory(l); }
    public String canonicalKey() { StringBuilder b = new StringBuilder(); for (Event e : normalForm().events) b.append(e.key()).append(';'); return b.toString(); }
    @Override public boolean equals(Object o) { return o instanceof CascadeHistory && ((CascadeHistory) o).events.equals(events); }
    @Override public int hashCode() { return events.hashCode(); }
    @Override public String toString() { return "CascadeHistory[" + events.size() + " events, bursts " + bursts().size() + ", q_eff " + qEff() + "]"; }
}
