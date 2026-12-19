package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.nio.file.*;
import java.util.*;

/**
 * Session 91 evidence exporter (Java source of truth): writes the rows of every registered Session 91 operation, the computed T-verdicts (labels, classes, provenance, source operation),
 * the layer classes and the diagram arrows to docs/audit/evidence/session91/TASK6531_PLUS_OPS_ROWS.json. The Python writer, verifier and checker read this file; no verdict is typed by hand.
 */
public final class Session91Export {
    private Session91Export() {}
    static final long[][] NONE = {{}};
    static Session90Export.Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return Session90Export.op(f); }
    public static Object[][] ops() { return new Object[][]{
        {"cascade-state-91", op(Session91State::cascadeState91), NONE}, {"barycentric-91", op(Session91State::barycentric91), NONE}, {"countermodels-91", op(Session91State::countermodels91), NONE},
        {"update-class-91", op(Session91State::updateClass91), NONE}, {"selector-91", op(Session91State::selector91), NONE}, {"tensor-catalogue-91", op(Session91Selection::tensorCatalogue91), NONE},
        {"star-frame-91", op(Session91Selection::starFrame91), NONE}, {"matching-91", op(Session91Selection::matching91), NONE}, {"vertex-transport-91", op(Session91Transport::vertexTransport91), NONE},
        {"holonomy-91", op(Session91Transport::holonomy91), NONE}, {"fock-holonomy-91", op(Session91Transport::fockHolonomy91), NONE}, {"gauge-residual-91", op(Session91Transport::gaugeResidual91), NONE},
        {"orientation-91", op(Session91Orientation::orientation91), NONE}, {"family-frame-91", op(Session91Family::familyFrame91), NONE}, {"provenance-91", op(Session91Terminal::provenance91), NONE},
        {"gate-91", op(Session91Terminal::gate91), NONE}, {"diagram-91", op(Session91Terminal::diagram91), NONE}, {"export-session91", op(Session91Terminal::exportSession91), NONE}}; }
    static String esc(String s) { return s.replace("\\", "\\\\").replace("\"", "\\\""); }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session91"); long t0 = System.currentTimeMillis(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 91,\n \"source\": \"Session91Export (Java); rows of every registered Session 91 operation, computed T-verdicts, layers and diagram\",\n \"ops\": {\n");
        for (int k = 0; k < ops.length; k++) { Session90Export.Op f = (Session90Export.Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n"); }
        b.append(" },\n \"class_names\": ["); for (int i = 0; i < Session91Terminal.CLASS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session91Terminal.CLASS[i]).append('"');
        b.append("],\n \"provenance_names\": ["); for (int i = 0; i < Session91Terminal.PROV.length; i++) b.append(i > 0 ? ", " : "").append('"').append(Session91Terminal.PROV[i]).append('"');
        b.append("],\n \"verdicts\": [\n"); List<Session91Terminal.V> V = Session91Terminal.verdicts(); for (int i = 0; i < V.size(); i++) { Session91Terminal.V x = V.get(i);
            b.append("  {\"task\": \"T").append(x.task).append("\", \"star\": ").append(x.star).append(", \"class\": ").append(x.cls).append(", \"provenance\": ").append(x.prov).append(", \"label\": \"").append(esc(x.label)).append("\", \"source\": \"").append(x.source).append("\"}").append(i + 1 < V.size() ? ",\n" : "\n"); }
        b.append(" ],\n \"layers\": ["); int[] sl = Session91Terminal.strictLayers(), pl = Session91Terminal.splitLayers();
        for (int i = 0; i < sl.length; i++) { b.append(i > 0 ? ", " : "").append("{\"layer\": \"").append(Session91Terminal.LAYERS[i]).append("\", \"sources\": ").append(Arrays.toString(Session91Terminal.LAYER_SRC[i])).append(", \"strict\": ").append(sl[i]).append(", \"split_all\": ").append(pl[i]).append("}"); }
        b.append("],\n \"arrows\": ["); for (int i = 0; i < Session91Terminal.ARROWS.length; i++) b.append(i > 0 ? ", " : "").append("{\"arrow\": \"").append(esc(Session91Terminal.ARROWS[i])).append("\", \"sources\": ").append(Arrays.toString(Session91Terminal.ARROW_SRC[i])).append(", \"class\": ").append(Session91Terminal.worst(Session91Terminal.ARROW_SRC[i])).append("}");
        b.append("],\n \"nonclaims\": ["); for (int i = 0; i < Session91Terminal.NONCLAIMS.length; i++) b.append(i > 0 ? ", " : "").append('"').append(esc(Session91Terminal.NONCLAIMS[i])).append('"');
        b.append("],\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK6531_PLUS_OPS_ROWS.json"), b.toString()); }
}
