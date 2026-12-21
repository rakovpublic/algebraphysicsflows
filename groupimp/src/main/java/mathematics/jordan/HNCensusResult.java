package mathematics.jordan;

import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.List;

/**
 * Session 97 (T7683-T7686, Rule 156): HN-type census over the 84 native stars and the label-plane selection audit. typeCodes/typeCounts: HN block sizes (digits, descending weight) and their
 * multiplicities; labelPlaneType23 = stars of HN type (2,3) whose 2-dimensional HN piece is a label plane; overlapOneLine = those that are one-line stars. A selector by declared type is not native.
 */
public final class HNCensusResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int stars, unstable, strictlySemistable, stable, s96Disagreements, oneLine, type23, labelPlaneType23, overlapOneLine, kempfOptimaCompared, kempfAgree; public final int[] typeCodes, typeCounts;
    HNCensusResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int stars, int un, int ss, int stb, int dis, int one, int t23, int lp, int ov, int kc, int ka, int[] tc, int[] tn) {
        super(op, p, st, a, q); this.stars = stars; unstable = un; strictlySemistable = ss; stable = stb; s96Disagreements = dis; oneLine = one; type23 = t23; labelPlaneType23 = lp; overlapOneLine = ov; kempfOptimaCompared = kc; kempfAgree = ka; typeCodes = tc; typeCounts = tn; }
    public static boolean isValid(HNCensusResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { int s = 0; for (int x : typeCounts) s += x; return baseValid() && unstable + strictlySemistable + stable == stars && s == unstable && labelPlaneType23 <= type23 && overlapOneLine <= Math.min(labelPlaneType23, oneLine) && kempfAgree <= kempfOptimaCompared; }
    @Override protected void body(TypedJson j) { j.i("stars", stars).i("unstable", unstable).i("strictly_semistable", strictlySemistable).i("stable", stable).i("s96_disagreements", s96Disagreements).i("one_line", oneLine).i("type23", type23)
            .i("label_plane_type23", labelPlaneType23).i("overlap_one_line", overlapOneLine).i("kempf_optima_compared", kempfOptimaCompared).i("kempf_agree", kempfAgree).ii("type_codes", typeCodes).ii("type_counts", typeCounts); }
}
