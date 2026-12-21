package mathematics.jordan;

import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.Collections;
import java.util.List;

/** Session 100 (T8207-T8211): SST-100 arrow certificate. Verdict orchestration of typed results only; STRICT, SPLIT_ALL and FIXTURE are separate computations and never merged. */
public final class SST100Result extends TypedDerivationResult {
    public enum Mode { STRICT, SPLIT_ALL, FIXTURE }
    private static final long serialVersionUID = 1L;
    public final Mode mode; public final List<String> arrows, arrowStatus, arrowOps; public final boolean[] closed, fixtureInput; public final int closedCount; public final String terminal, commonOrigin, runId, inputsHash; public final SST100Inputs inputs;
    SST100Result(String st, Mode mode, List<String> arrows, List<String> ops, List<String> status, boolean[] closed, boolean[] fixtureInput, String terminal, String commonOrigin, SST100Inputs inputs) {
        super("sst100-arrow-certificate", DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.singletonList("Q99-3.7.2c")); this.mode = mode; this.arrows = Collections.unmodifiableList(arrows); this.arrowOps = Collections.unmodifiableList(ops); this.arrowStatus = Collections.unmodifiableList(status);
        this.closed = closed.clone(); this.fixtureInput = fixtureInput.clone(); int c = 0; for (boolean b : closed) if (b) c++; closedCount = c; this.terminal = terminal; this.commonOrigin = commonOrigin; this.inputs = inputs; this.runId = inputs.runId; this.inputsHash = inputs.hash(); }
    public static boolean isValid(SST100Result r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || arrows.size() != arrowStatus.size() || arrows.size() != closed.length || arrows.size() != arrowOps.size() || fixtureInput.length != closed.length) return false;
        for (int i = 0; i < closed.length; i++) if (closed[i] && fixtureInput[i]) return false; /* Rule 164: a fixture input never closes an arrow */
        if (mode != Mode.FIXTURE) for (boolean f : fixtureInput) if (f) return false;
        return (closedCount == closed.length) == terminal.startsWith("SM_DERIVED"); }
    @Override protected void body(TypedJson j) { int[] ci = new int[closed.length], fi = new int[closed.length]; for (int i = 0; i < closed.length; i++) { ci[i] = closed[i] ? 1 : 0; fi[i] = fixtureInput[i] ? 1 : 0; }
        j.s("mode", mode.name()).ss("arrows", arrows).ss("arrow_ops", arrowOps).ss("arrow_status", arrowStatus).ii("closed", ci).ii("fixture_input", fi).i("closed_count", closedCount).s("terminal", terminal).s("common_origin", commonOrigin).s("run_id", runId).s("inputs_hash", inputsHash); }
}
