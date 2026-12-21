package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.List;

/**
 * Session 97 (T7651-T7660, Rule 152): exact Mumford numerical-criterion certificate for a configuration of k label planes N_i in C^5 under the diagonal SL5 action
 * (linearisation O(1, ..., 1)): unstable iff some proper U has 5 sum dim(N_i cap U) > 2 k dim U. maxIncidence[d - 1] = D(d) = max over d-dimensional U (d = 3: over U
 * containing some N_a; U containing none has sum <= k < 6k/5 and lies under the HN envelope).
 */
public final class MumfordCertificateResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public enum Verdict { UNSTABLE, STRICTLY_SEMISTABLE, STABLE }
    public final int star, k; public final int[] maxIncidence; public final Verdict verdict; public final int witnessDim, excess; public final boolean witnessRational, hilbertMumfordAgrees;
    /** S96 census class of this star: 1 unstable (Kempf / torus certificate), 0 semistable (non-zero degree-5 bracket), -1 unclassified. */
    public final int s96Class; public final boolean agreesWithS96;
    MumfordCertificateResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int star, int k, int[] D, Verdict v, int wd, int ex, boolean wr, boolean hm, int s96) {
        super(op, p, st, a, q); this.star = star; this.k = k; this.maxIncidence = D; this.verdict = v; this.witnessDim = wd; this.excess = ex; this.witnessRational = wr; this.hilbertMumfordAgrees = hm; this.s96Class = s96;
        this.agreesWithS96 = s96 < 0 || (s96 == 1) == (v == Verdict.UNSTABLE); }
    public static boolean isValid(MumfordCertificateResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || maxIncidence.length != 4) return false; int ex = Integer.MIN_VALUE; for (int d = 1; d <= 4; d++) ex = Math.max(ex, 5 * maxIncidence[d - 1] - 2 * k * d);
        Verdict v = ex > 0 ? Verdict.UNSTABLE : ex == 0 ? Verdict.STRICTLY_SEMISTABLE : Verdict.STABLE; return v == verdict && ex == excess && hilbertMumfordAgrees && (verdict != Verdict.UNSTABLE || witnessRational); }
    @Override protected void body(TypedJson j) { j.i("star", star).i("k", k).ii("max_incidence", maxIncidence).s("verdict", verdict.name()).i("witness_dim", witnessDim).i("excess", excess).z("witness_rational", witnessRational)
            .z("hilbert_mumford_agrees", hilbertMumfordAgrees).i("s96_class", s96Class).z("agrees_with_s96", agreesWithS96); }
}
