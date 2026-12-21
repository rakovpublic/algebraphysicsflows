package mathematics.jordan;

import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.Collections;
import java.util.List;

/** Session 97 (T7703-T7712): SST-97 arrow certificate / gate. Orchestration of typed verdicts only (no domain mathematics). */
public final class SST97Result extends TypedDerivationResult {
    public enum Mode { STRICT, SPLIT_ALL }
    private static final long serialVersionUID = 1L;
    public final Mode mode; public final List<String> arrows, arrowStatus; public final boolean[] closed; public final int closedCount; public final String terminal;
    SST97Result(String op, DerivationProvenance p, String st, List<String> a, List<String> q, Mode mode, List<String> arrows, List<String> status, boolean[] closed, String terminal) {
        super(op, p, st, a, q); this.mode = mode; this.arrows = Collections.unmodifiableList(arrows); this.arrowStatus = Collections.unmodifiableList(status); this.closed = closed.clone(); int c = 0; for (boolean b : closed) if (b) c++; closedCount = c; this.terminal = terminal; }
    public static boolean isValid(SST97Result r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && arrows.size() == arrowStatus.size() && arrows.size() == closed.length && (closedCount == closed.length) == terminal.startsWith("SM_DERIVED"); }
    @Override protected void body(TypedJson j) { boolean[] c = closed; int[] ci = new int[c.length]; for (int i = 0; i < c.length; i++) ci[i] = c[i] ? 1 : 0;
        j.s("mode", mode.name()).ss("arrows", arrows).ss("arrow_status", arrowStatus).ii("closed", ci).i("closed_count", closedCount).s("terminal", terminal); }
}
