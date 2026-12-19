package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.nio.file.*;
import java.util.*;

/**
 * Session 92 evidence exporter (Java source of truth): rows of every registered Session 92 operation, the computed T-verdicts, layers (STRICT and SPLIT_ALL), diagram arrows and non-claims,
 * written to docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json. The Python writer, verifier and checker read this file; no verdict is typed by hand.
 */
public final class Session92Export {
    private Session92Export() {}
    static final long[][] NONE = {{}};
    static Session90Export.Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return Session90Export.op(f); }
    public static Object[][] ops() { return new Object[][]{
        {"event-types-92", op(Session92Foundations::eventTypes92), NONE}, {"composition-92", op(Session92Foundations::composition92), NONE}, {"local-update-92", op(Session92Foundations::localUpdate92), NONE},
        {"equivalence-92", op(Session92Foundations::equivalence92), NONE}, {"orientation-stabiliser-92", op(Session92Foundations::orientationStabiliser92), NONE}, {"bookkeeping-92", op(Session92Foundations::bookkeeping92), NONE},
        {"functional-audit-92", op(Session92PathA::functionalAudit92), NONE}, {"isotropy-92", op(Session92PathA::isotropy92), NONE}, {"mode-hessian-92", op(Session92PathA::modeHessian92), NONE}, {"path-a-aux-92", op(Session92PathA::pathAAux92), NONE},
        {"kyfan-92", op(Session92PathB::kyfan92), NONE}, {"selectors-92", op(Session92PathB::selectors92), NONE}, {"cluster-spectrum-92", op(Session92PathB::clusterSpectrum92), NONE},
        {"capacity-92", op(Session92PathC::capacity92), NONE}, {"ratios-92", op(Session92PathC::ratios92), NONE}, {"cascade-92", op(Session92PathC::cascade92), NONE}, {"channels-92", op(Session92PathC::channels92), NONE},
        {"direct-sequential-92", op(Session92PathD::directSequential92), NONE}, {"generic-models-92", op(Session92PathD::genericModels92), NONE}, {"distributions-92", op(Session92PathD::distributions92), NONE},
        {"holonomy-iso-92", op(Session92SM::holonomyIso92), NONE}, {"star2-92", op(Session92SM::star2_92), NONE}, {"ecoll-q-92", op(Session92SM::ecollQ92), NONE}, {"cover-92", op(Session92SM::cover92), NONE}, {"sm-chain-92", op(Session92SM::smChain92), NONE},
        {"provenance-92", op(Session92Terminal::provenance92), NONE}, {"gate-92", op(Session92Terminal::gate92), NONE}, {"diagram-92", op(Session92Terminal::diagram92), NONE}, {"export-session92", op(Session92Terminal::exportSession92), NONE}}; }
    static String esc(String s) { return s.replace("\\", "\\\\").replace("\"", "\\\""); }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session92"); long t0 = System.currentTimeMillis(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 92,\n \"source\": \"Session92Export (Java); rows of every registered Session 92 operation, computed T-verdicts, layers and diagram\",\n \"ops\": {\n");
        StringBuilder timing = new StringBuilder();
        for (int k = 0; k < ops.length; k++) { long t1 = System.currentTimeMillis(); Session90Export.Op f = (Session90Export.Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n");
            timing.append(k > 0 ? ", " : "").append("\"").append(ops[k][0]).append("\": ").append(System.currentTimeMillis() - t1); System.err.println(ops[k][0] + " " + (System.currentTimeMillis() - t1) + " ms"); }
        b.append(" },\n \"class_names\": ["); for (int i = 0; i < Session92Terminal.CLASS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session92Terminal.CLASS[i]).append('"');
        b.append("],\n \"provenance_names\": ["); for (int i = 0; i < Session92Terminal.PROV.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session92Terminal.PROV[i]).append('"');
        b.append("],\n \"verdicts\": [\n"); List<Session92Terminal.V> V = Session92Terminal.verdicts(); for (int i = 0; i < V.size(); i++) { Session92Terminal.V x = V.get(i);
            b.append("  {\"task\": \"T").append(x.task).append("\", \"star\": ").append(x.star).append(", \"class\": ").append(x.cls).append(", \"provenance\": ").append(x.prov).append(", \"label\": \"").append(esc(x.label)).append("\", \"source\": \"").append(x.source).append("\"}").append(i + 1 < V.size() ? ",\n" : "\n"); }
        b.append(" ],\n \"layers\": ["); int[] sl = Session92Terminal.strictLayers(), pl = Session92Terminal.splitLayers();
        for (int i = 0; i < sl.length; i++) b.append(i > 0 ? ", " : "").append("{\"layer\": \"").append(Session92Terminal.LAYERS[i]).append("\", \"sources\": ").append(Arrays.toString(Session92Terminal.LAYER_SRC[i])).append(", \"strict\": ").append(sl[i]).append(", \"split_all\": ").append(pl[i]).append("}");
        b.append("],\n \"label_strict\": \"").append(Session92Terminal.LABELS[Session92Terminal.label(sl)]).append("\", \"label_split_all\": \"").append(Session92Terminal.LABELS[Session92Terminal.label(pl)]).append("\",\n \"arrows\": [");
        for (int i = 0; i < Session92Terminal.ARROWS.length; i++) b.append(i > 0 ? ", " : "").append("{\"arrow\": \"").append(esc(Session92Terminal.ARROWS[i])).append("\", \"sources\": ").append(Arrays.toString(Session92Terminal.ARROW_SRC[i])).append(", \"code\": ").append(Session92Terminal.worst(Session92Terminal.ARROW_SRC[i])).append("}");
        b.append("],\n \"nonclaims\": ["); for (int i = 0; i < Session92Terminal.NONCLAIMS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(esc(Session92Terminal.NONCLAIMS[i])).append('"');
        b.append("],\n \"timing_ms\": {").append(timing).append("},\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK6701_PLUS_OPS_ROWS.json"), b.toString()); }
}
