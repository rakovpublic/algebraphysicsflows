package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.nio.file.*;
import java.util.*;

/**
 * Session 94 evidence exporter (Java source of truth): rows of every registered Session 94 operation, the computed T-verdicts, layers (STRICT and SPLIT_ALL), diagram arrows and non-claims,
 * written to docs/audit/evidence/session94/TASK7041_PLUS_OPS_ROWS.json. The Python writer, verifier and checker read this file; no verdict is typed by hand.
 */
public final class Session94Export {
    private Session94Export() {}
    static final long[][] NONE = {{}};
    static Session90Export.Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return Session90Export.op(f); }
    public static Object[][] ops() { return new Object[][]{
        {"projectors-94", op(Session94Connection::projectors94), NONE},
        {"kato-94", op(Session94Connection::kato94), NONE},
        {"holonomy-94", op(Session94Connection::holonomy94), NONE},
        {"labels-94", op(Session94Connection::labels94), NONE},
        {"two-patch-94", op(Session94Connection::twoPatch94), NONE},
        {"continuum-94", op(Session94Connection::continuum94), NONE},
        {"spin-lift-94", op(Session94Connection::spinLift94), NONE},
        {"a3-cert-94", op(Session94A3::a3Cert94), NONE},
        {"a3-stab-94", op(Session94A3::a3Stab94), NONE},
        {"a3-gram-94", op(Session94A3::a3Gram94), NONE},
        {"spin-classes-94", op(Session94Carrier::spinClasses94), NONE},
        {"carrier-94", op(Session94Carrier::carrier94), NONE},
        {"spectral-setup-94", op(Session94Spectral::spectralSetup94), NONE},
        {"spectral-census-94", op(Session94Spectral::spectralCensus94), NONE},
        {"spectral-gauge-94", op(Session94Spectral::spectralGauge94), NONE},
        {"family-94", op(Session94Family::family94), NONE},
        {"chi-shape-94", op(Session94Transition::chiShape94), NONE},
        {"transition-94", op(Session94Transition::transition94), NONE},
        {"e8-grading-94", op(Session94Strat::e8Grading94), NONE},
        {"provenance-94", op(Session94Terminal::provenance94), NONE},
        {"gate-94", op(Session94Terminal::gate94), NONE},
        {"diagram-94", op(Session94Terminal::diagram94), NONE},
        {"export-session94", op(Session94Terminal::exportSession94), NONE}
    }; }
    static String esc(String s) { return s.replace("\\", "\\\\").replace("\"", "\\\""); }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session94"); long t0 = System.currentTimeMillis(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 94,\n \"source\": \"Session94Export (Java); rows of every registered Session 94 operation, computed T-verdicts, layers and diagram\",\n \"ops\": {\n");
        StringBuilder timing = new StringBuilder();
        for (int k = 0; k < ops.length; k++) { long t1 = System.currentTimeMillis(); Session90Export.Op f = (Session90Export.Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n");
            timing.append(k > 0 ? ", " : "").append("\"").append(ops[k][0]).append("\": ").append(System.currentTimeMillis() - t1); System.err.println(ops[k][0] + " " + (System.currentTimeMillis() - t1) + " ms"); }
        b.append(" },\n \"class_names\": ["); for (int i = 0; i < Session94Terminal.CLASS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session94Terminal.CLASS[i]).append('"');
        b.append("],\n \"provenance_names\": ["); for (int i = 0; i < Session94Terminal.PROV.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session94Terminal.PROV[i]).append('"');
        b.append("],\n \"verdicts\": [\n"); List<Session94Terminal.V> V = Session94Terminal.verdicts(); for (int i = 0; i < V.size(); i++) { Session94Terminal.V x = V.get(i);
            b.append("  {\"task\": \"T").append(x.task).append("\", \"star\": ").append(x.star).append(", \"class\": ").append(x.cls).append(", \"provenance\": ").append(x.prov).append(", \"label\": \"").append(esc(x.label)).append("\", \"source\": \"").append(x.source).append("\"}").append(i + 1 < V.size() ? ",\n" : "\n"); }
        b.append(" ],\n \"layers\": ["); int[] sl = Session94Terminal.strictLayers(), pl = Session94Terminal.splitLayers();
        for (int i = 0; i < sl.length; i++) b.append(i > 0 ? ", " : "").append("{\"layer\": \"").append(Session94Terminal.LAYERS[i]).append("\", \"sources\": ").append(Arrays.toString(Session94Terminal.LAYER_SRC[i])).append(", \"strict\": ").append(sl[i]).append(", \"split_all\": ").append(pl[i]).append("}");
        b.append("],\n \"label_strict\": \"").append(Session94Terminal.LABELS[Session94Terminal.label(sl)]).append("\", \"label_split_all\": \"").append(Session94Terminal.LABELS[Session94Terminal.label(pl)]).append("\",\n \"arrows\": [");
        for (int i = 0; i < Session94Terminal.ARROWS.length; i++) b.append(i > 0 ? ", " : "").append("{\"arrow\": \"").append(esc(Session94Terminal.ARROWS[i])).append("\", \"sources\": ").append(Arrays.toString(Session94Terminal.ARROW_SRC[i])).append(", \"code\": ").append(Session94Terminal.worst(Session94Terminal.ARROW_SRC[i])).append("}");
        b.append("],\n \"nonclaims\": ["); for (int i = 0; i < Session94Terminal.NONCLAIMS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(esc(Session94Terminal.NONCLAIMS[i])).append('"');
        b.append("],\n \"timing_ms\": {").append(timing).append("},\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK7041_PLUS_OPS_ROWS.json"), b.toString()); }
}
