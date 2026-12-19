package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.nio.file.*;
import java.util.*;

/**
 * Session 93 evidence exporter (Java source of truth): rows of every registered Session 93 operation, the computed T-verdicts, layers (STRICT and SPLIT_ALL), diagram arrows and non-claims,
 * written to docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json. The Python writer, verifier and checker read this file; no verdict is typed by hand.
 */
public final class Session93Export {
    private Session93Export() {}
    static final long[][] NONE = {{}};
    static Session90Export.Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return Session90Export.op(f); }
    public static Object[][] ops() { return new Object[][]{
        {"rank-premises-93", op(Session93Rank::rankPremises93), NONE},
        {"telescoping-93", op(Session93Rank::telescoping93), NONE},
        {"rank-routes-93", op(Session93Rank::rankRoutes93), NONE},
        {"collar-93", op(Session93Local::collar93), NONE},
        {"overlap-93", op(Session93Local::overlap93), NONE},
        {"local-curved-93", op(Session93Local::localCurved93), NONE},
        {"capacity-triad-93", op(Session93Capacity::capacityTriad93), NONE},
        {"tensor-93", op(Session93Capacity::tensor93), NONE},
        {"op19-93", op(Session93Capacity::op19_93), NONE},
        {"a3-git-93", op(Session93A3::a3Git93), NONE},
        {"a3-orbit-93", op(Session93A3::a3Orbit93), NONE},
        {"carrier-93", op(Session93Carrier::carrier93), NONE},
        {"orientation-93", op(Session93Carrier::orientation93), NONE},
        {"bundle-93", op(Session93Bundle::bundle93), NONE},
        {"spectral-93", op(Session93Bundle::spectral93), NONE},
        {"family-93", op(Session93Bundle::family93), NONE},
        {"strat-93", op(Session93Bundle::strat93), NONE},
        {"provenance-93", op(Session93Terminal::provenance93), NONE},
        {"gate-93", op(Session93Terminal::gate93), NONE},
        {"diagram-93", op(Session93Terminal::diagram93), NONE},
        {"export-session93", op(Session93Terminal::exportSession93), NONE}
    }; }
    static String esc(String s) { return s.replace("\\", "\\\\").replace("\"", "\\\""); }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session93"); long t0 = System.currentTimeMillis(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 93,\n \"source\": \"Session93Export (Java); rows of every registered Session 93 operation, computed T-verdicts, layers and diagram\",\n \"ops\": {\n");
        StringBuilder timing = new StringBuilder();
        for (int k = 0; k < ops.length; k++) { long t1 = System.currentTimeMillis(); Session90Export.Op f = (Session90Export.Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n");
            timing.append(k > 0 ? ", " : "").append("\"").append(ops[k][0]).append("\": ").append(System.currentTimeMillis() - t1); System.err.println(ops[k][0] + " " + (System.currentTimeMillis() - t1) + " ms"); }
        b.append(" },\n \"class_names\": ["); for (int i = 0; i < Session93Terminal.CLASS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session93Terminal.CLASS[i]).append('"');
        b.append("],\n \"provenance_names\": ["); for (int i = 0; i < Session93Terminal.PROV.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session93Terminal.PROV[i]).append('"');
        b.append("],\n \"verdicts\": [\n"); List<Session93Terminal.V> V = Session93Terminal.verdicts(); for (int i = 0; i < V.size(); i++) { Session93Terminal.V x = V.get(i);
            b.append("  {\"task\": \"T").append(x.task).append("\", \"star\": ").append(x.star).append(", \"class\": ").append(x.cls).append(", \"provenance\": ").append(x.prov).append(", \"label\": \"").append(esc(x.label)).append("\", \"source\": \"").append(x.source).append("\"}").append(i + 1 < V.size() ? ",\n" : "\n"); }
        b.append(" ],\n \"layers\": ["); int[] sl = Session93Terminal.strictLayers(), pl = Session93Terminal.splitLayers();
        for (int i = 0; i < sl.length; i++) b.append(i > 0 ? ", " : "").append("{\"layer\": \"").append(Session93Terminal.LAYERS[i]).append("\", \"sources\": ").append(Arrays.toString(Session93Terminal.LAYER_SRC[i])).append(", \"strict\": ").append(sl[i]).append(", \"split_all\": ").append(pl[i]).append("}");
        b.append("],\n \"label_strict\": \"").append(Session93Terminal.LABELS[Session93Terminal.label(sl)]).append("\", \"label_split_all\": \"").append(Session93Terminal.LABELS[Session93Terminal.label(pl)]).append("\",\n \"arrows\": [");
        for (int i = 0; i < Session93Terminal.ARROWS.length; i++) b.append(i > 0 ? ", " : "").append("{\"arrow\": \"").append(esc(Session93Terminal.ARROWS[i])).append("\", \"sources\": ").append(Arrays.toString(Session93Terminal.ARROW_SRC[i])).append(", \"code\": ").append(Session93Terminal.worst(Session93Terminal.ARROW_SRC[i])).append("}");
        b.append("],\n \"nonclaims\": ["); for (int i = 0; i < Session93Terminal.NONCLAIMS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(esc(Session93Terminal.NONCLAIMS[i])).append('"');
        b.append("],\n \"timing_ms\": {").append(timing).append("},\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK6871_PLUS_OPS_ROWS.json"), b.toString()); }
}
