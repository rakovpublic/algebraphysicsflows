package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.nio.file.*;
import java.util.*;

/**
 * Session 90 evidence exporter (Java source of truth): writes the rows of every registered Session 90 operation to docs/audit/evidence/session90/TASK6361_PLUS_OPS_ROWS.json.
 * The Python writer and the independent checker read this file; no Session 90 number is typed into a report by hand.
 */
public final class Session90Export {
    private Session90Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector vec(long[] a) { Rational[] r = new Rational[a.length]; for (int i = 0; i < a.length; i++) r[i] = Rational.of(a[i]); return new RationalVector(r); }
    static Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return a -> f.apply(vec(a)); }
    static final long[][] NONE = {{}};
    public static Object[][] ops() { return new Object[][]{
        {"cascade-state-90", op(Session90Update::cascadeState90), NONE}, {"update-candidates-90", op(Session90Update::updateCandidates90), NONE}, {"update-axioms-90", op(Session90Update::updateAxioms90), NONE},
        {"update-theorem-90", op(Session90Update::updateTheorem90), NONE}, {"spectral-flag-90", op(Session90Spectral::spectralFlag90), NONE}, {"a1-bridge-90", op(Session90Spectral::a1Bridge90), NONE},
        {"orientation-90", op(Session90Orientation::orientation90), NONE}, {"polar-transport-90", op(Session90Transport::polarTransport90), NONE}, {"edge-intertwiner-90", op(Session90Transport::edgeIntertwiner90), NONE},
        {"family-carrier-90", op(Session90Family::familyCarrier90), NONE}, {"ablation-recount-90", op(Session90Terminal::ablationRecount90), NONE}, {"topology-90", op(Session90Terminal::topology90), NONE},
        {"selection-90", op(Session90Terminal::selection90), NONE}, {"typed-output-90", op(Session90Terminal::typedOutput90), NONE}, {"cascade-diagram-90", op(Session90Terminal::cascadeDiagram90), NONE},
        {"sst90-certificate", op(Session90Terminal::sst90Certificate), NONE}, {"export-session90", op(Session90Terminal::exportSession90), NONE}}; }
    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session90"); long t0 = System.currentTimeMillis(); Object[][] ops = ops();
        StringBuilder b = new StringBuilder("{\n \"session\": 90,\n \"source\": \"Session90Export (Java); rows of every registered Session 90 operation\",\n \"ops\": {\n");
        for (int k = 0; k < ops.length; k++) { Op f = (Op) ops[k][1]; b.append(Session86Export.json((String) ops[k][0], f::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n"); }
        b.append(" },\n \"elapsed_ms\": ").append(System.currentTimeMillis() - t0).append("\n}\n"); Session88Export.write(dir.resolve("TASK6361_PLUS_OPS_ROWS.json"), b.toString()); }
}
