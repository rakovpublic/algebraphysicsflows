package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7635-T7642): direct rank-q quotient versus every order of q successive rank-one quotients of a box. */
public final class SequentialDirectResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final Rational[] extents; public final int[] subspace; public final Rational directRatio; public final int[][] orders; public final Rational[][] stageRatios;
    public final boolean everyProductEqualsDirect, intermediatesOrderDependent, couplingTelescopes, finalRegionIsometric, residueCompositionDerived;
    /** fixture legality (null when no fixture values were supplied): legal[o] = every intermediate stage of order o reaches chi >= 1. */
    public final boolean[] legal; public final boolean legalityOrderDependent;
    SequentialDirectResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, Rational[] l, int[] s, Rational dr, int[][] ord, Rational[][] sr, boolean prod, boolean inter, boolean fin, boolean[] legal) {
        super(op, p, st, a, q); this.extents = l; this.subspace = s; this.directRatio = dr; this.orders = ord; this.stageRatios = sr; this.everyProductEqualsDirect = prod; this.intermediatesOrderDependent = inter; this.couplingTelescopes = true;
        this.finalRegionIsometric = fin; this.residueCompositionDerived = false; this.legal = legal; boolean od = false; if (legal != null) for (boolean x : legal) od |= x != legal[0]; this.legalityOrderDependent = od; }
    public static boolean isValid(SequentialDirectResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && subspace.length >= 2 && everyProductEqualsDirect && finalRegionIsometric && !residueCompositionDerived && status().startsWith("SEQUENTIAL_DIRECT_EQUIVALENCE_UNDERDETERMINED"); }
    @Override protected void body(TypedJson j) { j.rr("extents", extents).ii("subspace", subspace).r("direct_ratio", directRatio).im("orders", orders).rm("stage_ratios", stageRatios).z("every_product_equals_direct", everyProductEqualsDirect)
            .z("intermediates_order_dependent", intermediatesOrderDependent).z("coupling_telescopes", couplingTelescopes).z("final_region_isometric", finalRegionIsometric).z("residue_composition_derived", residueCompositionDerived)
            .z("legality_order_dependent", legalityOrderDependent); if (legal != null) { int[] l = new int[legal.length]; for (int i = 0; i < l.length; i++) l[i] = legal[i] ? 1 : 0; j.ii("legal", l); } }
}
