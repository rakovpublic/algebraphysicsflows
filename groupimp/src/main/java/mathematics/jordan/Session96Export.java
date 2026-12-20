package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.nio.file.*;
import java.util.*;

/**
 * Session 96 evidence exporter (Java source of truth): rows of every registered Session 96 operation, the computed T-verdicts, layers (STRICT and SPLIT_ALL), diagram arrows and non-claims,
 * written to docs/audit/evidence/session96/TASK7381_PLUS_OPS_ROWS.json. main constructs a ConcreteMathematics (which registers the operations and binds the flow resolver) and reads every
 * table through the registered operations. The Python writer, verifier and checker read this file; no verdict is typed by hand.
 */
public final class Session96Export {
    private Session96Export() {}
    static final long[][] NONE = {{}};
    /** Every table is obtained from the registered CCDRFinitePath operation through the MathTool flow (the same path as the DAOModuleFlow typed entry points); no static operation is called. */
    static Session90Export.Op registered(String name) { return Session90Export.op(v -> Session96Terminal.run(name, v)); }
    public static Object[][] ops() { return new Object[][]{
        {"fold-occupancy-96", registered("fold-occupancy-96"), NONE},
        {"fold-projection-96", registered("fold-projection-96"), NONE},
        {"fold-rayleigh-96", registered("fold-rayleigh-96"), NONE},
        {"fold-stability-96", registered("fold-stability-96"), NONE},
        {"fold-cascade-96", registered("fold-cascade-96"), NONE},
        {"fold-transition-96", registered("fold-transition-96"), NONE},
        {"q-generator-96", registered("q-generator-96"), NONE},
        {"q-gluing-96", registered("q-gluing-96"), NONE},
        {"a3-kempf-96", registered("a3-kempf-96"), NONE},
        {"comparator-cc08-96", registered("comparator-cc08-96"), NONE},
        {"comparator-ccm07-96", registered("comparator-ccm07-96"), NONE},
        {"comparator-native-96", registered("comparator-native-96"), NONE},
        {"fold-chirality-96", registered("fold-chirality-96"), NONE},
        {"e8-support-enumerate", registered("e8-support-enumerate"), NONE},
        {"e8-support-independent", registered("e8-support-independent"), NONE},
        {"e8-vinberg-carrier", registered("e8-vinberg-carrier"), NONE},
        {"provenance-96", registered("provenance-96"), NONE},
        {"gate-96", registered("gate-96"), NONE},
        {"diagram-96", registered("diagram-96"), NONE},
        {"export-session96", registered("export-session96"), NONE}
    }; }
    static String esc(String s) { return s.replace("\\", "\\\\").replace("\"", "\\\""); }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session96"); long t0 = System.currentTimeMillis(); new algebra.concrete.ConcreteMathematics(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 96,\n \"source\": \"Session96Export (Java); rows of every registered Session 96 operation, computed T-verdicts, layers and diagram\",\n \"ops\": {\n");
        StringBuilder timing = new StringBuilder();
        for (int k = 0; k < ops.length; k++) { long t1 = System.currentTimeMillis(); Session90Export.Op f = (Session90Export.Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n");
            timing.append(k > 0 ? ", " : "").append("\"").append(ops[k][0]).append("\": ").append(System.currentTimeMillis() - t1); System.err.println(ops[k][0] + " " + (System.currentTimeMillis() - t1) + " ms"); }
        b.append(" },\n \"class_names\": ["); for (int i = 0; i < Session96Terminal.CLASS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session96Terminal.CLASS[i]).append('"');
        b.append("],\n \"provenance_names\": ["); for (int i = 0; i < Session96Terminal.PROV.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session96Terminal.PROV[i]).append('"');
        b.append("],\n \"verdicts\": [\n"); List<Session94Terminal.V> V = Session96Terminal.verdicts(); for (int i = 0; i < V.size(); i++) { Session94Terminal.V x = V.get(i);
            b.append("  {\"task\": \"T").append(x.task).append("\", \"star\": ").append(x.star).append(", \"class\": ").append(x.cls).append(", \"provenance\": ").append(x.prov).append(", \"label\": \"").append(esc(x.label)).append("\", \"source\": \"").append(x.source).append("\"}").append(i + 1 < V.size() ? ",\n" : "\n"); }
        b.append(" ],\n \"layers\": ["); int[] sl = Session96Terminal.strictLayers(), pl = Session96Terminal.splitLayers();
        for (int i = 0; i < sl.length; i++) b.append(i > 0 ? ", " : "").append("{\"layer\": \"").append(Session96Terminal.LAYERS[i]).append("\", \"sources\": ").append(Arrays.toString(Session96Terminal.LAYER_SRC[i])).append(", \"strict\": ").append(sl[i]).append(", \"split_all\": ").append(pl[i]).append("}");
        b.append("],\n \"label_strict\": \"").append(Session96Terminal.LABELS[Session94Terminal.label(sl)]).append("\", \"label_split_all\": \"").append(Session96Terminal.LABELS[Session94Terminal.label(pl)]).append("\",\n \"arrows\": [");
        for (int i = 0; i < Session96Terminal.ARROWS.length; i++) b.append(i > 0 ? ", " : "").append("{\"arrow\": \"").append(esc(Session96Terminal.ARROWS[i])).append("\", \"sources\": ").append(Arrays.toString(Session96Terminal.ARROW_SRC[i])).append(", \"code\": ").append(Session96Terminal.worst(Session96Terminal.ARROW_SRC[i])).append("}");
        b.append("],\n \"nonclaims\": ["); for (int i = 0; i < Session96Terminal.NONCLAIMS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(esc(Session96Terminal.NONCLAIMS[i])).append('"');
        b.append("],\n \"timing_ms\": {").append(timing).append("},\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK7381_PLUS_OPS_ROWS.json"), b.toString()); }
}
