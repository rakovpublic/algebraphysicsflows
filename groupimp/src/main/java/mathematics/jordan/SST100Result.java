package mathematics.jordan;

import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

/** Session 100 (T8207-T8211): SST-100 arrow certificate. Verdict orchestration of typed results only; STRICT, SPLIT_ALL and FIXTURE are separate computations and never merged. */
public final class SST100Result extends TypedDerivationResult {
    public enum Mode { STRICT, SPLIT_ALL, FIXTURE }
    private static final long serialVersionUID = 1L;
    public final Mode mode; public final List<String> arrows, arrowStatus, arrowOps; public final boolean[] closed, fixtureInput; public final int closedCount; public final String terminal, commonOrigin, runId, inputsHash; public final SST100Inputs inputs;
    SST100Result(String st, Mode mode, List<String> arrows, List<String> ops, List<String> status, boolean[] closed, boolean[] fixtureInput, String terminal, String commonOrigin, SST100Inputs inputs) {
        super("sst100-arrow-certificate", DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.singletonList("Q99-3.7.2c")); this.mode = mode; this.arrows = Collections.unmodifiableList(new ArrayList<>(arrows)); this.arrowOps = Collections.unmodifiableList(new ArrayList<>(ops)); this.arrowStatus = Collections.unmodifiableList(new ArrayList<>(status));
        this.closed = closed.clone(); this.fixtureInput = fixtureInput.clone(); int c = 0; for (boolean b : closed) if (b) c++; closedCount = c; this.terminal = terminal; this.commonOrigin = commonOrigin; this.inputs = inputs; this.runId = inputs.runId; this.inputsHash = inputs.hash(); }
    public static boolean isValid(SST100Result r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || mode == null || terminal == null || commonOrigin == null || arrows.size() != 10 || arrows.size() != arrowStatus.size() || arrows.size() != closed.length || arrows.size() != arrowOps.size() || fixtureInput.length != closed.length || !arrowOps.equals(Session100Integration.requiredProducers())) return false;
        int actualClosed = 0;
        for (int i = 0; i < closed.length; i++) { if (closed[i] && fixtureInput[i]) return false; if (closed[i]) actualClosed++; } /* Rule 164: a fixture input never closes an arrow */
        if (actualClosed != closedCount || commonOrigin.startsWith("COMMON_ORIGIN_DERIVED") != Session100Integration.commonOriginClosed(closed)) return false;
        if (mode != Mode.FIXTURE) for (boolean f : fixtureInput) if (f) return false;
        if ((closedCount == closed.length) != terminal.startsWith("SM_DERIVED") || inputs == null || !runId.equals(inputs.runId) || !inputsHash.equals(inputs.hash())) return false;
        // Pure recomputation from actual typed parents also rejects count-preserving flag/label/status forgeries.
        // arrows() constructs no execution identity and does not call this validity predicate recursively.
        try { return json().equals(Session100Integration.arrows(inputs, mode).json()); }
        catch (RuntimeException malformedParent) { return false; } }
    @Override protected void body(TypedJson j) { int[] ci = new int[closed.length], fi = new int[closed.length]; for (int i = 0; i < closed.length; i++) { ci[i] = closed[i] ? 1 : 0; fi[i] = fixtureInput[i] ? 1 : 0; }
        j.s("mode", mode.name()).ss("arrows", arrows).ss("arrow_ops", arrowOps).ss("arrow_status", arrowStatus).ii("closed", ci).ii("fixture_input", fi).i("closed_count", closedCount).s("terminal", terminal).s("common_origin", commonOrigin).s("run_id", runId).s("inputs_hash", inputsHash); }
}
