package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.nio.file.*;
import java.util.*;

/**
 * Session 95 evidence exporter (Java source of truth): rows of every registered Session 95 operation, the computed T-verdicts, layers (STRICT and SPLIT_ALL), diagram arrows and non-claims,
 * written to docs/audit/evidence/session95/TASK7211_PLUS_OPS_ROWS.json. main constructs a ConcreteMathematics (which registers the operations and binds the flow resolver) and reads every
 * table through the registered operations. The Python writer, verifier and checker read this file; no verdict is typed by hand.
 */
public final class Session95Export {
    private Session95Export() {}
    static final long[][] NONE = {{}};
    /** Every table is obtained from the registered CCDRFinitePath operation through the MathTool flow (the same path as the DAOModuleFlow typed entry points); no static operation is called. */
    static Session90Export.Op registered(String name) { return Session90Export.op(v -> Session95Terminal.run(name, v)); }
    public static Object[][] ops() { return new Object[][]{
        {"groupoid-95", registered("groupoid-95"), NONE},
        {"wedderburn-95", registered("wedderburn-95"), NONE},
        {"hhold-95", registered("hhold-95"), NONE},
        {"gluing-95", registered("gluing-95"), NONE},
        {"dirichlet-95", registered("dirichlet-95"), NONE},
        {"plucker-95", registered("plucker-95"), NONE},
        {"incidence-95", registered("incidence-95"), NONE},
        {"characters-95", registered("characters-95"), NONE},
        {"nullcone-95", registered("nullcone-95"), NONE},
        {"traces-95", registered("traces-95"), NONE},
        {"peirce-95", registered("peirce-95"), NONE},
        {"closures-95", registered("closures-95"), NONE},
        {"tannaka-95", registered("tannaka-95"), NONE},
        {"hiso-95", registered("hiso-95"), NONE},
        {"fluct-95", registered("fluct-95"), NONE},
        {"joint-95", registered("joint-95"), NONE},
        {"orientation-95", registered("orientation-95"), NONE},
        {"dirac-95", registered("dirac-95"), NONE},
        {"quiver-95", registered("quiver-95"), NONE},
        {"homog-95", registered("homog-95"), NONE},
        {"modes-95", registered("modes-95"), NONE},
        {"postevent-95", registered("postevent-95"), NONE},
        {"transfer-95", registered("transfer-95"), NONE},
        {"quotient-95", registered("quotient-95"), NONE},
        {"e8-supports-95", registered("e8-supports-95"), NONE},
        {"provenance-95", registered("provenance-95"), NONE},
        {"gate-95", registered("gate-95"), NONE},
        {"diagram-95", registered("diagram-95"), NONE},
        {"export-session95", registered("export-session95"), NONE}
    }; }
    static String esc(String s) { return s.replace("\\", "\\\\").replace("\"", "\\\""); }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session95"); long t0 = System.currentTimeMillis(); new algebra.concrete.ConcreteMathematics(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 95,\n \"source\": \"Session95Export (Java); rows of every registered Session 95 operation, computed T-verdicts, layers and diagram\",\n \"ops\": {\n");
        StringBuilder timing = new StringBuilder();
        for (int k = 0; k < ops.length; k++) { long t1 = System.currentTimeMillis(); Session90Export.Op f = (Session90Export.Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n");
            timing.append(k > 0 ? ", " : "").append("\"").append(ops[k][0]).append("\": ").append(System.currentTimeMillis() - t1); System.err.println(ops[k][0] + " " + (System.currentTimeMillis() - t1) + " ms"); }
        b.append(" },\n \"class_names\": ["); for (int i = 0; i < Session95Terminal.CLASS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session95Terminal.CLASS[i]).append('"');
        b.append("],\n \"provenance_names\": ["); for (int i = 0; i < Session95Terminal.PROV.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session95Terminal.PROV[i]).append('"');
        b.append("],\n \"verdicts\": [\n"); List<Session94Terminal.V> V = Session95Terminal.verdicts(); for (int i = 0; i < V.size(); i++) { Session94Terminal.V x = V.get(i);
            b.append("  {\"task\": \"T").append(x.task).append("\", \"star\": ").append(x.star).append(", \"class\": ").append(x.cls).append(", \"provenance\": ").append(x.prov).append(", \"label\": \"").append(esc(x.label)).append("\", \"source\": \"").append(x.source).append("\"}").append(i + 1 < V.size() ? ",\n" : "\n"); }
        b.append(" ],\n \"layers\": ["); int[] sl = Session95Terminal.strictLayers(), pl = Session95Terminal.splitLayers();
        for (int i = 0; i < sl.length; i++) b.append(i > 0 ? ", " : "").append("{\"layer\": \"").append(Session95Terminal.LAYERS[i]).append("\", \"sources\": ").append(Arrays.toString(Session95Terminal.LAYER_SRC[i])).append(", \"strict\": ").append(sl[i]).append(", \"split_all\": ").append(pl[i]).append("}");
        b.append("],\n \"label_strict\": \"").append(Session95Terminal.LABELS[Session94Terminal.label(sl)]).append("\", \"label_split_all\": \"").append(Session95Terminal.LABELS[Session94Terminal.label(pl)]).append("\",\n \"arrows\": [");
        for (int i = 0; i < Session95Terminal.ARROWS.length; i++) b.append(i > 0 ? ", " : "").append("{\"arrow\": \"").append(esc(Session95Terminal.ARROWS[i])).append("\", \"sources\": ").append(Arrays.toString(Session95Terminal.ARROW_SRC[i])).append(", \"code\": ").append(Session95Terminal.worst(Session95Terminal.ARROW_SRC[i])).append("}");
        b.append("],\n \"nonclaims\": ["); for (int i = 0; i < Session95Terminal.NONCLAIMS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(esc(Session95Terminal.NONCLAIMS[i])).append('"');
        b.append("],\n \"timing_ms\": {").append(timing).append("},\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK7211_PLUS_OPS_ROWS.json"), b.toString()); }
}
