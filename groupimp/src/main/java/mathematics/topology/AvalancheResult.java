package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7644-T7646): avalanche chain chi^(i+1) = chi^(i) (1 - f_i) gamma_i r_i of successive rank-one folds (least extent first, CCDR §3.7.2 ordering) with the terminal 5 -> 4 endpoint. */
public final class AvalancheResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int dStart; public final Rational[] extents; public final int[] foldOrder; public final Rational[] chi; public final int qEff, endpointBound; public final boolean boundHolds, fixtureSupplied;
    public final String timingBranch;
    AvalancheResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int d, Rational[] l, int[] ord, Rational[] chi, int qEff, boolean fix, String timing) {
        super(op, p, st, a, q); this.dStart = d; this.extents = l; this.foldOrder = ord; this.chi = chi; this.qEff = qEff; this.endpointBound = d - 4; this.boundHolds = qEff <= d - 4; this.fixtureSupplied = fix; this.timingBranch = timing; }
    public static boolean isValid(AvalancheResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && boundHolds && dStart >= 5 && extents.length == dStart - 1 && chi.length == qEff + 1; }
    @Override protected void body(TypedJson j) { j.i("D", dStart).rr("extents", extents).ii("fold_order", foldOrder).rr("chi", chi).i("q_eff", qEff).i("endpoint_bound", endpointBound).z("bound_holds", boundHolds).z("fixture_supplied", fixtureSupplied).s("timing_branch", timingBranch); }
}
