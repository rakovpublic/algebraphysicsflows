package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.List;

/**
 * Session 97 (T7661-T7670, Rule 152): the incidence polygon of a label configuration: upper concave envelope of (0, 0), (d, D(d)), (5, 2k); its vertices strictly above the
 * semistable line give the canonical destabilising flag (unique vertex realisers by supermodularity of U -> sum dim(N_i cap U)); Kempf weights a_j = slope_j - 2k/5 on the graded
 * pieces. Compared with the S96 torus Kempf optimum (EXTERNAL_COMPARATOR: equivalence with the quiver HN model is not proved).
 */
public final class HNFiltrationResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int star, k; public final int[] vertexDims; public final int[] vertexValues; public final Rational[] slopes, kempfWeights; public final boolean realisersRational, nested;
    public final int[] s96Blocks, blocks; public final boolean s96Optimal, blocksAgree, weightsProportional;
    HNFiltrationResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int star, int k, int[] vd, int[] vv, Rational[] sl, Rational[] kw, boolean rr, boolean nested, int[] s96b, int[] b, boolean s96o, boolean ba, boolean wp) {
        super(op, p, st, a, q); this.star = star; this.k = k; this.vertexDims = vd; this.vertexValues = vv; this.slopes = sl; this.kempfWeights = kw; this.realisersRational = rr; this.nested = nested; this.s96Blocks = s96b; this.blocks = b;
        this.s96Optimal = s96o; this.blocksAgree = ba; this.weightsProportional = wp; }
    public static boolean isValid(HNFiltrationResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || vertexDims.length != vertexValues.length) return false; for (int i = 1; i < slopes.length; i++) if (slopes[i].compareTo(slopes[i - 1]) >= 0) return false;
        Rational s = Rational.ZERO; for (Rational x : kempfWeights) s = s.add(x); return s.signum() == 0 && nested; }
    @Override protected void body(TypedJson j) { j.i("star", star).i("k", k).ii("vertex_dims", vertexDims).ii("vertex_values", vertexValues).rr("slopes", slopes).rr("kempf_weights", kempfWeights).z("realisers_rational", realisersRational)
            .z("nested", nested).ii("s96_blocks", s96Blocks == null ? new int[0] : s96Blocks).ii("blocks", blocks).z("s96_optimal", s96Optimal).z("blocks_agree", blocksAgree).z("weights_proportional", weightsProportional); }
}
