package mathematics.topology;

import java.util.List;

/** Session 97 (T7622-T7635, T7650): event rank: q_mode from the typed update operator, q_fold (mode-to-fold map), q_eff bound, case classification and the q_max verdict. */
public final class EventRankResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public enum Case { CASE_1_RANK_ONE, CASE_2_SIMULTANEOUS, CASE_3_HIGHER_RANK_NO_MAP, UNDETERMINED }
    public final int n, qModeForward, qModeBackward, qEffBound; public final boolean modeToFoldMapPresent, tauDerived, sourceDefinesRankOneSteps; public final Case caseForward, caseBackward;
    EventRankResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int n, int qf, int qb, int qe, Case cf, Case cb) {
        super(op, p, st, a, q); this.n = n; this.qModeForward = qf; this.qModeBackward = qb; this.qEffBound = qe; this.modeToFoldMapPresent = false; this.tauDerived = false; this.sourceDefinesRankOneSteps = true; this.caseForward = cf; this.caseBackward = cb; }
    public static boolean isValid(EventRankResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && !modeToFoldMapPresent && !tauDerived && status().startsWith("Q_MAX_UNDERDETERMINED") && (qModeBackward <= 1 || caseBackward == Case.CASE_3_HIGHER_RANK_NO_MAP); }
    @Override protected void body(TypedJson j) { j.i("n", n).i("q_mode_forward", qModeForward).i("q_mode_backward", qModeBackward).i("q_eff_bound", qEffBound).z("mode_to_fold_map_present", modeToFoldMapPresent).z("tau_derived", tauDerived)
            .z("source_defines_rank_one_steps", sourceDefinesRankOneSteps).s("case_forward", caseForward.name()).s("case_backward", caseBackward.name()); }
}
