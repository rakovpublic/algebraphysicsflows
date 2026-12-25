package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.S100Results.*;

import java.util.*;

/**
 * Session 100 Block C (T8106-T8130): capacity drop CD1, timing trichotomy CD2, burst CD3, endpoint CD4, compression-order lemma, direct-vs-burst carrier comparison and cascade
 * histories. Premises are explicit: product region (certified exactly by {@link OccupancySelectionTheory#productBox}), the KK relation G_{k-1} = G_k / l (SOURCE_CONDITIONAL, AD-221),
 * capacity C = A / 4G. The content-transfer fraction f_i (S_i^+ = (1 - f_i) S_i^-) is symbolic; the only admitted value is the typed hypothesis f = 0 (NO_TRANSFER) that reproduces the
 * S99 61/31 record (E31). The fixture content law never decides timing (Rule 186).
 */
public final class CompactificationCascadeTheory {
    private CompactificationCascadeTheory() {}
    static final Rational O = Rational.ONE, Z = Rational.ZERO;
    public static final String KK = "SOURCE_CONDITIONAL[KK relation G_{k-1} = G_k / l (AD-221)]";
    public static final List<String> CD_QUOTES = Arrays.asList("Q99-1.1a", "Q99-3.7.1b", "Q99-3.7.1c", "Q100-3.7.2b-6");
    public static final String[] F_CODES = {"SYMBOLIC", "NO_TRANSFER"};

    static Map<String, Object> premises() { Map<String, Object> m = new LinkedHashMap<>(); m.put("product_region", "certified exactly (constant fibre length)"); m.put("kk_relation", KK); m.put("capacity", "C = A / 4G (Q99-1.1a)"); m.put("f", "S^+ = (1 - f) S^- (symbolic)"); return m; }

    public static CapacityRatioResult capacityRatio(String op, Rational[] L, int axis, int fCode) { if (L == null || L.length < 2) throw MathFailure.invalid("capacity ratio requires at least two spatial box extents");
        if (fCode < 0 || fCode > 1) throw MathFailure.invalid("f code 0 SYMBOLIC / 1 NO_TRANSFER (numeric f is rejected, Rule 187)");
        ProductRegionResult pr = OccupancySelectionTheory.productBox("fold-product-region", L, axis); Rational ph = pr.q("phi"), one = O.subtract(ph);
        CertifiedResult.C c = CertifiedResult.c().put("L", L).put("axis", axis).put("D", L.length + 1).put("phi", ph).put("capacity_ratio", one).put("product_region_hash", pr.resultHash()).put("premises", premises())
                .put("author_decision","AD-225").put("native_kk_derived",false).put("kk_closes_missing_compactification",false)
                .put("f", fCode == 0 ? "SYMBOLIC f" : "0 (NO_TRANSFER hypothesis)").put("f_numeric_production", false)
                .put("chi_plus", fCode == 0 ? "(1 - f) / (1 - phi) = (1 - f) * " + O.divide(one) : O.divide(one).toString()).put("chi_plus_minus_one", "(phi - f) / (1 - phi)");
        if (fCode == 1) c.put("chi_plus_value", O.divide(one));
        String st = "CAPACITY_RATIO[C_post / C_pre = 1 - phi = " + one + "; chi+ = " + (fCode == 0 ? "(1 - f) * " + O.divide(one) : O.divide(one) + " (f = 0 NO_TRANSFER)") + "]";
        return new CapacityRatioResult(op, DerivationProvenance.SOURCE_CONDITIONAL, st, Arrays.asList("box region: orthogonal product with constant fibre length", KK, fCode == 1 ? "hypothesis f = 0 (no content transfer)" : "f symbolic"), CD_QUOTES, c.map(),
                CertifiedResult.h().put("product identity", pr.z("area_identity_holds")).nc("KK relation (source-conditional)").map()); }

    /** General declared trigger value; retain the legacy chi_minus=1 API/results unchanged. */
    public static CapacityRatioResult capacityRatio(String op,Rational[] L,int axis,int fCode,Rational chiMinus) {
        if(chiMinus==null||chiMinus.signum()<0)throw MathFailure.invalid("nonnegative exact declared pre-trigger required");
        CapacityRatioResult base=capacityRatio(op,L,axis,fCode);
        Map<String,Object> c=new LinkedHashMap<>(base.certificate());Rational ratio=base.q("capacity_ratio");
        c.put("chi_minus",chiMinus);
        c.put("chi_plus",fCode==0?chiMinus+" * (1 - f) / (1 - phi)":chiMinus.divide(ratio).toString());
        c.put("chi_plus_minus_one","(chi_minus * (1 - f) - (1 - phi)) / (1 - phi)");
        if(fCode==1)c.put("chi_plus_value",chiMinus.divide(ratio));
        List<String> a=new ArrayList<>(base.assumptions());a.add("declared chi_minus = "+chiMinus+"; no source queue or autonomous firing implied");
        return new CapacityRatioResult(op,base.provenance(),"CAPACITY_RATIO_AT_TRIGGER[chi_minus = "+chiMinus+"; C_post/C_pre = "+ratio+"]",a,base.sourceQuotes(),c,base.hypotheses());
    }

    public static TimingBranchResult timing(String op, Rational[] L, int axis) { Rational ph = OccupancySelectionTheory.productBox("fold-product-region", L, axis).q("phi"); List<Map<String, Object>> b = new ArrayList<>();
        b.add(OccupancySelectionTheory.mapOf("condition", "f < phi", "chi_plus", "> 1", "verdict", "ABOVE_THRESHOLD[not an event-firing instruction; complete queue/reset semantics required]"));
        b.add(OccupancySelectionTheory.mapOf("condition", "f = phi", "chi_plus", "= 1", "verdict", "UNDERDETERMINED[event-queue boundary convention absent]"));
        b.add(OccupancySelectionTheory.mapOf("condition", "f > phi", "chi_plus", "< 1", "verdict", "BELOW_THRESHOLD[no timing or permanent endpoint follows without native flow and queue]"));
        CertifiedResult.C c = CertifiedResult.c().put("phi", ph).put("branches", b).put("sign_rule", "sign(chi+ - 1) = sign(phi - f) since 1 - phi > 0").put("equality_semantics", "UNDERDETERMINED_NATIVE_TRIGGER_REQUIRED (AD-226)").put("fixture_decides_timing", false)
                .put("author_decision","AD-226").put("serialization_required",true).put("ordering_policy_adopted",false).put("equality_fires_native_event",false).put("simultaneous_collapse_adopted",false);
        return new TimingBranchResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "SCALAR_THRESHOLD_TRICHOTOMY[phi = " + ph + ": above/equal/below threshold only; event firing and timing UNDERDETERMINED]", Arrays.asList(KK, "f symbolic", "1 - phi > 0 required; not a queue policy"), CD_QUOTES, c.map(),
                CertifiedResult.h().put("1 - phi > 0", O.subtract(ph).signum() > 0).map()); }

    /** Declared uniform central-moment comparator only; not the general source selector. */
    static List<Integer> uniformBoxComparatorAxes(Rational[] L) { List<Integer> o = new ArrayList<>(); Rational m = null; for (int i = 0; i < L.length; i++) { if (m == null || L[i].compareTo(m) < 0) { m = L[i]; o.clear(); o.add(i); } else if (L[i].equals(m)) o.add(i); } return o; }

    /** S101: a uniform-box symbolic candidate word, never an executed queue/history. A boolean is not a complete policy. */
    public static BurstResult burst(String op, Rational[] L0, int endpoint, boolean queueDeclared) { int D0 = L0.length + 1; if (endpoint < 2 || endpoint >= D0) throw MathFailure.invalid("2 <= endpoint < D");
        for (Rational x : L0) if (x.signum() <= 0) throw MathFailure.invalid("positive box extents required");
        List<Map<String, Object>> candidates = new ArrayList<>(); Rational[] L = L0.clone(); List<Integer> labels = new ArrayList<>(); for (int i = 0; i < L.length; i++) labels.add(i);
        String tie = null;
        for (int d = D0; d > endpoint; d--) { List<Integer> sh = uniformBoxComparatorAxes(L);
            if (sh.size() > 1) { tie = "TIE at D = " + d + ": admissible comparator axes " + sh + "; no branch selected"; break; }
            int a = sh.get(0); OccupancySelectionTheory.Model m = OccupancySelectionTheory.uniformBox(L); Rational[][] u = OccupancySelectionTheory.tensor(m);
            MetricResetResult r = OccupancySelectionTheory.metricReset("fold-metric-reset", SymmetricTensorSelection.identity(L.length), u, 0); CapacityRatioResult cr = capacityRatio("cascade-capacity-ratio", L, a, 0);
            Map<String, Object> e = new LinkedHashMap<>(); e.put("stage", D0 - d + 1); e.put("from_D", d); e.put("to_D", d - 1); e.put("axis_original", labels.get(a)); e.put("fold_length", L[a]); e.put("phi", cr.q("phi"));
            e.put("hypothesis", "f_" + d + "->" + (d - 1) + " < phi = " + cr.q("phi") + " (symbolic; not a firing instruction)"); e.put("q_metric", r.i("q_metric")); e.put("reset_op", r.operation()); e.put("reset_hash", r.resultHash()); e.put("capacity_op", cr.operation()); e.put("capacity_hash", cr.resultHash());
            candidates.add(e); L = OccupancySelectionTheory.drop(L, a); labels.remove(a); }
        Map<String, Object> hyp = new LinkedHashMap<>(); hyp.put("event_queue_zero_time_semantics", "ABSENT[legacy boolean cannot specify a full policy]"); hyp.put("kk_premise", KK); hyp.put("ties", tie == null ? "NONE" : tie);
        CertifiedResult.C c = CertifiedResult.c().put("L", L0).put("endpoint", endpoint).put("events", Collections.emptyList()).put("q_burst", 0).put("stored_as_event_rank", false).put("hypotheses", hyp)
                .put("candidate_steps", candidates).put("candidate_word_length", candidates.size()).put("selector_kind", "UNIFORM_BOX_COMPARATOR").put("source_axis_derived", false)
                .put("queue_semantics_complete", false).put("legacy_queue_flag", queueDeclared).put("history_valid", false).put("q_eff_native", "NOT_COMPUTABLE[full reset and queue absent]");
        return new BurstResult(op, DerivationProvenance.EXTERNAL_COMPARATOR, "BURST_NOT_ESTABLISHED[UNIFORM_BOX_COMPARATOR; " + candidates.size() + " symbolic candidate steps, no executed events; " + (tie == null ? "complete queue policy/reset/transfer absent" : tie) + "]",
                Arrays.asList("uniform content and uniform central second-moment kernel declared", "symbolic transfer hypotheses", KK, "no queue policy introduced by a wrapper"), CD_QUOTES, c.map(), CertifiedResult.h().na("queue execution").map()); }
    /** The legacy vector input cannot carry the required policy/version/hash and state producers. */
    public static CascadeHistory burstHistory(Rational[] L0, int endpoint) {
        throw MathFailure.invalid("QUEUE_SEMANTICS_ABSENT[legacy cascade-history input has no complete policy, region/state/transfer/reset producers; symbolic candidates are not a history]"); }

    public static EndpointResult endpoint(String op, Rational[] L0, int endpoint) { BurstResult b = burst("cascade-burst", L0, endpoint, false); List<Map<String, Object>> ev = b.list("candidate_steps");
        if (ev.size() != L0.length + 1 - endpoint) throw MathFailure.invalid("SELECTION_UNDERDETERMINED[uniform-box candidate word stopped at a tie; no terminal axis selected]");
        Map<String, Object> last = ev.get(ev.size() - 1);
        Rational ph = (Rational) last.get("phi"); String step = last.get("from_D") + "->" + last.get("to_D");
        CertifiedResult.C c = CertifiedResult.c().put("endpoint", endpoint).put("terminal_step", step).put("phi_terminal", ph).put("stop_condition", "NO_NATIVE_FINALITY_THEOREM; scalar below-or-equal condition only: f_" + step + " >= phi_" + step + " = " + ph)
                .put("burst_hypothesis_at_terminal", "f_" + step + " < phi_" + step + " would leave chi+ > 1 at D = " + endpoint + "; another event requires a complete queue/reset policy").put("physical_identification", false)
                .put("source_endpoint", "Q99-311 (... -> 5 -> 4 (= 3+1)); Q99-1403 names 4 -> 3 as the observable (BH formation) step: no identification is made here (C48)");
        c.put("selector_kind", "UNIFORM_BOX_COMPARATOR").put("queue_semantics_complete", false).put("native_finality_derived", false);
        return new EndpointResult(op, DerivationProvenance.EXTERNAL_COMPARATOR, "BURST_ENDPOINT_TENSION[uniform-box scalar comparator; f_" + step + " >= phi_" + step + " = " + ph + " is not a finality theorem; queue and stopping law absent]",
                Arrays.asList("uniform content", KK), Arrays.asList("Q99-311", "Q99-1403", "Q99-3.7.2c"), c.map(), CertifiedResult.h().put("structural statement only", true).map()); }

    /** Compression-order lemma for a content model and fold axis; H-hom checked exactly. */
    public static CompressionResult compression(String op, OccupancySelectionTheory.Model m, int axis) { if (m.kernel == 1) throw MathFailure.invalid("SOURCE_FAITHFUL kernel: U not computable"); int n = m.n; if (axis < 0 || axis >= n || n < 2) throw MathFailure.invalid("axis, n >= 2");
        Rational[][] u = OccupancySelectionTheory.tensor(m); Rational[][] ur = new Rational[n - 1][n - 1]; for (int i = 0, a = 0; i < n; i++) { if (i == axis) continue; for (int j = 0, b = 0; j < n; j++) { if (j == axis) continue; ur[a][b++] = u[i][j]; } a++; }
        boolean eig = true; for (int j = 0; j < n; j++) if (j != axis && u[axis][j].signum() != 0) eig = false;
        Rational[] cpFull = SymmetricTensorSelection.charPoly(u), cpR = SymmetricTensorSelection.charPoly(ur); Rational[] lin = {u[axis][axis].negate(), O}; boolean factor = Arrays.equals(SymmetricTensorSelection.trim(cpFull), SymmetricTensorSelection.trim(SymmetricTensorSelection.pmul(lin, cpR)));
        List<OccupancySelectionTheory.Piece> post = new ArrayList<>(); for (OccupancySelectionTheory.Piece p : m.pieces) { if (p.zeroMeasure()) continue; Rational l = p.hi[axis].subtract(p.lo[axis]);
            post.add(new OccupancySelectionTheory.Piece(p.rho.multiply(l), OccupancySelectionTheory.drop(p.lo, axis), OccupancySelectionTheory.drop(p.hi, axis))); }
        OccupancySelectionTheory.Model pm = new OccupancySelectionTheory.Model(OccupancySelectionTheory.drop(m.L, axis), m.kernel, post); Rational[][] up = OccupancySelectionTheory.tensor(pm);
        Rational k = null; boolean prop = true; for (int i = 0; i < n - 1 && prop; i++) for (int j = 0; j < n - 1; j++) { if (ur[i][j].signum() == 0) { if (up[i][j].signum() != 0) prop = false; continue; } Rational r = up[i][j].divide(ur[i][j]); if (k == null) k = r; else if (!k.equals(r)) { prop = false; break; } }
        boolean hhom = prop && k != null && k.signum() > 0; CertifiedResult.C c = CertifiedResult.c().put("axis", axis).put("axis_eigenvector", eig).put("char_poly_factorises", factor).put("U_restricted", ur).put("U_post_fold", up).put("h_hom", hhom);
        if (!hhom) { Rational[] dr = new Rational[n - 1], dp = new Rational[n - 1]; for (int i = 0; i < n - 1; i++) { dr[i] = ur[i][i]; dp[i] = up[i][i]; } c.put("deviation", OccupancySelectionTheory.mapOf("restricted_diag", dr, "post_fold_diag", dp, "argmin_restricted", OccupancySelectionTheory.argmin(dr), "argmin_post_fold", OccupancySelectionTheory.argmin(dp))); }
        else c.put("scale", k);
        String st = hhom ? "COMPRESSION_EXACT[post-fold occupancy = " + k + " * restriction; ordering of the remaining axes preserved]" : "COMPRESSION_DEVIATION[H-hom fails: post-fold occupancy is not a positive multiple of the restriction (C47)]";
        return new CompressionResult(op, DerivationProvenance.CONDITIONAL, st, Arrays.asList("content model declared", "fibre integration of each piece along the folded axis"), Arrays.asList("Q99-3.7.2c", "Q99-3.7.2w"), c.map(),
                CertifiedResult.h().put("selected axis is an eigenvector", eig).put("characteristic polynomial factorises", factor).map()); }

    /** Field content under (a) one direct T^q reduction and (b) q sequential circle reductions of D-dimensional pure gravity. */
    public static DirectBurstResult directVsBurst(String op, int D, int q) { if (q < 1 || D - q < 3 || D > 11) throw MathFailure.invalid("1 <= q, D - q >= 3, D <= 11");
        int[] seq = {1, 0, 0}; // metrics, vectors, scalars
        for (int i = 0; i < q; i++) seq = new int[]{seq[0], seq[1] + seq[0], seq[2] + seq[1] + seq[0]};
        int[] dir = {1, q, q * (q + 1) / 2};
        boolean eq = Arrays.equals(seq, dir); CertifiedResult.C c = CertifiedResult.c().put("D", D).put("q", q).put("direct", OccupancySelectionTheory.mapOf("metric", dir[0], "vectors", dir[1], "scalars", dir[2]))
                .put("burst", OccupancySelectionTheory.mapOf("metric", seq[0], "vectors", seq[1], "scalars", seq[2])).put("field_content_equal", eq)
                .put("recursion", "circle reduction: metric -> metric + vector + scalar, vector -> vector + scalar, scalar -> scalar; torus: metric -> metric + q vectors + q(q+1)/2 scalars");
        return new DirectBurstResult(op, DerivationProvenance.CONDITIONAL, eq ? "FIELD_CONTENT_EQUAL[comparator: q = " + q + " sequential circles and one T^" + q + " give the same carrier field content (" + dir[1] + " vectors, " + dir[2] + " scalars); carrier level only]" : "DISTINGUISHABLE[field content differs]",
                Arrays.asList(KK, "consistent truncation to zero modes"), Arrays.asList("Q99-3.7.1a", "Q99-3.7.1c"), c.map(), CertifiedResult.h().put("computed recursion", true).map()); }
}
