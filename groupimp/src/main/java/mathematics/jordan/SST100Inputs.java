package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;

import java.io.Serializable;
import java.util.*;

/**
 * Session 100 (T8206): typed inputs of SST-100, built only by {@link Session100Pipeline} from registered MathTool operation results of one run. Every entry stores run id, operation id, input hash,
 * result hash, upstream result hashes, provenance and terminal status. Validity re-hashes each result; a manually assembled object is marked and rejected by the gate.
 */
public final class SST100Inputs implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final class Entry implements Serializable { private static final long serialVersionUID = 1L;
        public final String runId, op, inputHash, resultHash, status; public final List<String> upstream; public final DerivationProvenance provenance; public final CertifiedResult result;
        Entry(String runId, String op, String inputHash, CertifiedResult r, List<String> upstream) { this(runId, op, inputHash, r, upstream, r.resultHash(), r.status(), r.provenance()); }
        private Entry(String runId, String op, String inputHash, CertifiedResult r, List<String> upstream, String hash, String status, DerivationProvenance p) { this.runId = runId; this.op = op; this.inputHash = inputHash; this.result = r; this.resultHash = hash; this.status = status; this.provenance = p; this.upstream = Collections.unmodifiableList(new ArrayList<>(upstream)); }
        public boolean hashConsistent() { return result != null && resultHash.equals(result.resultHash()) && status.equals(result.status()) && provenance == result.provenance(); } }
    public final String runId; public final boolean pipelineBuilt; private final Map<String, Entry> entries;
    SST100Inputs(String runId, Map<String, Entry> entries, boolean pipelineBuilt) { this.runId = runId; this.entries = Collections.unmodifiableMap(new LinkedHashMap<>(entries)); this.pipelineBuilt = pipelineBuilt; }
    /** Manually assembled inputs (tests only): always rejected by the SST-100 gate (Rule: inputs come from the same MathTool run). */
    public static SST100Inputs manual(String runId, Map<String, CertifiedResult> results) { Map<String, Entry> m = new LinkedHashMap<>(); for (Map.Entry<String, CertifiedResult> e : results.entrySet()) m.put(e.getKey(), new Entry(runId, e.getKey(), "MANUAL", e.getValue(), Collections.emptyList())); return new SST100Inputs(runId, m, false); }
    /** Copy with one entry's run id replaced (stale-run mutant for tests). */
    public SST100Inputs withStaleEntry(String op) { Map<String, Entry> m = new LinkedHashMap<>(entries); Entry e = need(op); m.put(op, new Entry("STALE-" + e.runId, e.op, e.inputHash, e.result, e.upstream)); return new SST100Inputs(runId, m, pipelineBuilt); }
    /** Copy with one entry's result swapped for another result while the recorded hash/status stay (hash-mismatch mutant for tests). */
    public SST100Inputs withSwappedResult(String op, CertifiedResult other) { Map<String, Entry> m = new LinkedHashMap<>(entries); Entry e = need(op); m.put(op, new Entry(e.runId, e.op, e.inputHash, other, e.upstream, e.resultHash, e.status, e.provenance)); return new SST100Inputs(runId, m, pipelineBuilt); }
    public Entry need(String op) { Entry e = entries.get(op); if (e == null) throw MathFailure.invalid("SST-100 input missing: " + op); return e; }
    public CertifiedResult result(String op) { return need(op).result; }
    public Map<String, Entry> entries() { return entries; }
    public boolean hashConsistent() { for (Entry e : entries.values()) if (!e.hashConsistent()) return false; return true; }
    public boolean sameRun() { for (Entry e : entries.values()) if (!e.runId.equals(runId)) return false; return true; }
    /** Session 100: entries whose provenance is an external comparator / external theorem (may be present, never close in STRICT). */
    public boolean isComparator(String op) { DerivationProvenance p = need(op).provenance; return p == DerivationProvenance.EXTERNAL_COMPARATOR || p.name().equals("EXTERNAL_THEOREM"); }
    /** Copy with one entry dropped (missing-producer mutant for tests). */
    public SST100Inputs without(String op) { Map<String, Entry> m = new LinkedHashMap<>(entries); need(op); m.remove(op); return new SST100Inputs(runId, m, pipelineBuilt); }
    public boolean containsFixture() { for (Entry e : entries.values()) if (e.provenance == DerivationProvenance.FIXTURE) return true; return false; }
    public static boolean isValid(SST100Inputs x) { return x != null && !x.entries.isEmpty() && x.runId != null; }
    public String hash() { StringBuilder b = new StringBuilder(runId); for (Entry e : entries.values()) b.append('|').append(e.op).append(':').append(e.inputHash).append(':').append(e.resultHash).append(':').append(e.upstream); return CertifiedResult.sha256(b.toString()); }
}
