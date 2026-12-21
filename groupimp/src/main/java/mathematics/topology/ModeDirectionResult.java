package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/**
 * Session 97 (T7613-T7617, Rules 149/150): mode space -&gt; fold direction. The native mode-to-fold map is absent in the source; a supplied map is a DECLARED comparator whose rank gives q_fold.
 * SELECTION and DYNAMICS verdicts are separate fields; a selection never upgrades the dynamics verdict.
 */
public final class ModeDirectionResult extends TypedDerivationResult {
    public enum Selection { SELECTION_THEOREM_TIME_ORIENTATION_DEPENDENT, SELECTION_THEOREM }
    public enum Dynamics { DYNAMICS_NOT_DERIVED, DYNAMICS_CONDITIONAL_ON_DECLARED_MAP }
    private static final long serialVersionUID = 1L;
    public final int qMode, qFold, mapRank, mapKernel; public final boolean nativeMapPresent, declaredMapSupplied; public final int[] selection; public final Selection selectionVerdict; public final Dynamics dynamicsVerdict; public final boolean orientationDetermined;
    ModeDirectionResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int qm, int qf, int rk, int ker, boolean nat, boolean decl, int[] sel, Selection sv, Dynamics dv, boolean od) {
        super(op, p, st, a, q); qMode = qm; qFold = qf; mapRank = rk; mapKernel = ker; nativeMapPresent = nat; declaredMapSupplied = decl; selection = sel; selectionVerdict = sv; dynamicsVerdict = dv; orientationDetermined = od; }
    public static boolean isValid(ModeDirectionResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid()) return false; if (!declaredMapSupplied && !nativeMapPresent) return qFold < 0 && dynamicsVerdict == Dynamics.DYNAMICS_NOT_DERIVED; return qFold == mapRank && mapRank + mapKernel == qMode; }
    @Override protected void body(TypedJson j) { j.i("q_mode", qMode).i("q_fold", qFold).i("map_rank", mapRank).i("map_kernel", mapKernel).z("native_map_present", nativeMapPresent).z("declared_map_supplied", declaredMapSupplied).ii("selection", selection)
            .s("selection_verdict", selectionVerdict.name()).s("dynamics_verdict", dynamicsVerdict.name()).z("orientation_determined", orientationDetermined); }
}
