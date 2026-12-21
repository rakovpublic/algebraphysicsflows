package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Session 97 typed graph (resource {@code /mathematics/session97-typed-graph.tsv}): operation nodes with real input/output types and prerequisites, and downstream consumers with the
 * admission rules R1-R8 of prompt section 6.1 layer 4. Admission reads typed result fields only (verdict orchestration; no domain mathematics).
 */
public final class Session97TypedGraph {
    private Session97TypedGraph() {}
    public static final class Node { public final String id, kind, family, algebra, input, output, rule; public final List<String> prerequisites;
        Node(String[] c) { id = c[0]; kind = c[1]; family = c[2]; algebra = c[3]; input = c[4]; output = c[5]; prerequisites = c[6].equals("-") ? Collections.emptyList() : Arrays.asList(c[6].split(",")); rule = c[7]; } }
    public static final class Admission { public final String consumer, rule; public final boolean accepted; public final String reason;
        Admission(String consumer, String rule, boolean accepted, String reason) { this.consumer = consumer; this.rule = rule; this.accepted = accepted; this.reason = reason; }
        @Override public String toString() { return (accepted ? "ADMITTED" : "REJECTED") + "[" + consumer + " " + rule + ": " + reason + "]"; } }
    private static Map<String, Node> NODES;
    public static synchronized Map<String, Node> nodes() { if (NODES != null) return NODES; Map<String, Node> m = new LinkedHashMap<>();
        try (InputStream in = Session97TypedGraph.class.getResourceAsStream("/mathematics/session97-typed-graph.tsv")) { if (in == null) throw MathFailure.undefined("session97-typed-graph.tsv missing");
            BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)); String line; while ((line = r.readLine()) != null) { if (line.startsWith("#") || line.trim().isEmpty()) continue; String[] c = line.split("\t"); if (c.length != 8) throw MathFailure.invalid("typed graph row: " + line); m.put(c[0], new Node(c)); } }
        catch (IOException e) { throw MathFailure.undefined("typed graph unreadable: " + e.getMessage()); }
        for (Node n : m.values()) for (String p : n.prerequisites) if (!m.containsKey(p)) throw MathFailure.invalid("dangling prerequisite " + p + " of " + n.id);
        NODES = Collections.unmodifiableMap(m); return NODES; }
    public static Node node(String id) { Node n = nodes().get(id); if (n == null) throw MathFailure.invalid("operation not in the S97 typed graph: " + id); return n; }
    /** Checks that a result produced by registered operation {@code op} has the declared output type. */
    public static <T> T checkOutput(String op, T result) { Node n = node(op); String t = result == null ? "null" : result instanceof Boolean ? "Boolean" : result.getClass().getSimpleName();
        if (!n.output.equals(t)) throw MathFailure.invalid("typed graph: " + op + " declared " + n.output + " but produced " + t); return result; }
    /** Admission of a typed result into a downstream consumer. */
    public static Admission admit(String consumer, Object r) { Node n = node(consumer); if (!n.kind.equals("CONSUMER")) throw MathFailure.invalid(consumer + " is not a consumer"); String rule = n.rule.split(" ")[0];
        String t = r == null ? "null" : r.getClass().getSimpleName(); if (!t.equals(n.input)) return new Admission(consumer, rule, false, "type " + t + " offered where " + n.input + " is required" + (rule.equals("R2") && r instanceof TidalOperatorResult ? " (selection result is not a dynamics result)" : ""));
        switch (rule) {
            case "R1": { OccupancyTensorResult o = (OccupancyTensorResult) r; boolean ok = o.branch != null && o.reading != null && o.valid(); return new Admission(consumer, rule, ok, ok ? "branch " + o.branch + ", reading " + o.reading : "branch/reading missing"); }
            case "R2": { ModeDirectionResult d = (ModeDirectionResult) r; boolean ok = d.dynamicsVerdict != ModeDirectionResult.Dynamics.DYNAMICS_NOT_DERIVED && d.nativeMapPresent; return new Admission(consumer, rule, ok, ok ? "dynamics derived" : "dynamics verdict " + d.dynamicsVerdict + " (native map present " + d.nativeMapPresent + "); a selection verdict is not dynamics"); }
            case "R3": { UpdateOperatorResult u = (UpdateOperatorResult) r; boolean ok = (u.provenance() == DerivationProvenance.SOURCE_CONDITIONAL || u.provenance().strict()) && !u.assumptions().isEmpty(); return new Admission(consumer, rule, ok, ok ? "provenance " + u.provenance() + " with branch " + u.assumptions().get(0) : "no source/branch provenance"); }
            case "R4": { EventRankResult e = (EventRankResult) r; boolean ok = e.modeToFoldMapPresent; return new Admission(consumer, rule, ok, ok ? "q computed" : "q_fold not computed (mode-to-fold map absent; q_mode " + e.qModeForward + "/" + e.qModeBackward + ")"); }
            case "R5": { SequentialDirectResult s = (SequentialDirectResult) r; boolean ok = s.residueCompositionDerived && s.legal != null; return new Admission(consumer, rule, ok, ok ? "residues and legality recorded" : "residue composition derived " + s.residueCompositionDerived + ", legality record " + (s.legal != null)); }
            case "R6": { QDescentResult q = (QDescentResult) r; boolean ok = q.complex == -1 && q.transitions > 0 && q.descentObjects == q.components; return new Admission(consumer, rule, ok, ok ? "glued global descent" : (q.complex >= 0 ? "local Q of complex " + q.complex : "census") + ": transitions " + q.transitions + ", descent objects " + q.descentObjects + "/" + q.components); }
            case "R7": { HNFiltrationResult h = (HNFiltrationResult) r; boolean modelEquivalence = false; /* T7679: equivalence with the King-theta quiver model is not proved */ return new Admission(consumer, rule, modelEquivalence, "Kempf = HN needs model equivalence (not proved); use the direct Kempf weights of star " + h.star); }
            case "R8": { VinbergCarrierResult v = (VinbergCarrierResult) r; boolean ok = v.representative >= 0 && v.carrier(); return new Admission(consumer, rule, ok, ok ? "carrier criteria hold" : v.representative < 0 ? "census record (no element e_S) is not a carrier" : "support is not a carrier (semisimple " + v.semisimple + ", locally flat " + v.locallyFlat + ", regular " + v.regular + ")"); }
            default: throw MathFailure.invalid("unknown rule " + rule); } }
}
