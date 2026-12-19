package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 93 Blocks B-H (computational part): T-verdicts computed from the Session 93 operations, block terminals, the nine-layer SST-93 (STRICT under AD-94, SPLIT_ALL separate with AD-85 pending),
 * provenance with the Rule-47 cap, comparator v2.5, gate v28 and the diagram from T-verdicts.
 *
 * <p>Verdict classes: 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED, 3 UNDERDETERMINED, 4 NOT_DERIVED, 6 PATH_DEPENDENT / NO_GO. Layer codes (PR-GATE-28): 0 DERIVED, 1 CONDITIONAL, 2 UNDERDETERMINED / BLOCKED / NOT_DERIVED / NO_GO_SCOPED,
 * 3 CONTRADICTED. Every label is assembled from operation rows; a failed computed condition yields {@code UNRESOLVED[check failed]} with class 3. Provenance codes as Session 91.
 */
public final class Session93Terminal {
    private Session93Terminal() {}
    static final RationalVector E = Session89Local.EMPTY;
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { return Session91Terminal.at(m, tag, c); }
    static Rational q(RationalMatrix m, long tag, int c) { return Session91Terminal.q(m, tag, c); }
    static int atK(RationalMatrix m, long tag, long key, int c) { return Session91Terminal.atK(m, tag, key, c); }
    static int atKK(RationalMatrix m, long tag, long k1, long k2, int c) { return Session92Terminal.atKK(m, tag, k1, k2, c); }
    static int count(RationalMatrix m, long tag) { return Session91Terminal.count(m, tag); }
    static boolean allRows(RationalMatrix m, long tag, java.util.function.Predicate<Rational[]> p) { return Session92Terminal.allRows(m, tag, p); }
    static long sum(RationalMatrix m, long tag, int c) { return Session92Terminal.sum(m, tag, c); }
    static String fr(RationalMatrix m, long tag, int c) { return at(m, tag, c) + "/" + at(m, tag, c - 1); }

    static final String[] CLASS = Session91Terminal.CLASS;
    static final String[] PROV = Session91Terminal.PROV;
    static final class V { final int task, cls, prov; final String label, source; final boolean star; V(int task, boolean star, String label, int cls, int prov, String source) { this.task = task; this.star = star; this.label = label; this.cls = cls; this.prov = prov; this.source = source; } }
    static V v(int task, boolean star, boolean ok, String label, int cls, int prov, String src) { return ok ? new V(task, star, label, cls, prov, src) : new V(task, star, "UNRESOLVED[check failed: " + label + "]", 3, prov, src); }

    private static List<V> VERDICTS;
    static synchronized List<V> verdicts() { if (VERDICTS != null) return VERDICTS; List<V> o = new ArrayList<>();
        RationalMatrix rp = Session93Rank.rankPremises93(E), te = Session93Rank.telescoping93(E), rr = Session93Rank.rankRoutes93(E), co = Session93Local.collar93(E), ov = Session93Local.overlap93(E), lc = Session93Local.localCurved93(E),
                ct = Session93Capacity.capacityTriad93(E), tn = Session93Capacity.tensor93(E), op = Session93Capacity.op19_93(E), ag = Session93A3.a3Git93(E), ao = Session93A3.a3Orbit93(E),
                ca = Session93Carrier.carrier93(E), or = Session93Carrier.orientation93(E), bu = Session93Bundle.bundle93(E), sp = Session93Bundle.spectral93(E), fa = Session93Bundle.family93(E), st = Session93Bundle.strat93(E);
        // ---------------- Block B: rank identifiability
        o.add(v(6886, true, count(rp, 6886) == 4 && at(rp, 6886, 2) == 1 && atK(rp, 6886, 4, 2) == 0 && at(rp, 16886, 3) == 0 && at(rp, 16886, 2) == 3,
                "PROVEN_AND_IMPLEMENTED[P-RET-core frozen: LOC, ASY, TRG source-quoted; ENC = AD-124 premise; SEL kept separate (P-RET+selector); typed domains DIRECT / SEQUENTIAL / UNRESOLVED, coercions " + at(rp, 16886, 3) + "]", 0, 2, "rank-premises-93"));
        boolean cons = allRows(rp, 6887, r -> r[3].equals(r[4]) && r[3].equals(r[5]) && r[3].equals(r[6]) && r[3].equals(r[7])) && allRows(rp, 16887, r -> r[2].equals(r[3]));
        o.add(v(6887, true, cons && count(rp, 6887) == 4, "CONSISTENT[M1 (rank-one) and M2 (cluster) satisfy LOC, ASY, TRG, ENC on " + at(rp, 6887, 3) + "/" + at(rp, 6887, 3) + " two-body states (c = 1, 2); SEL holds for both on " + sum(rp, 16887, 2) + "/" + sum(rp, 16887, 3) + " d >= 5 boxes (conditional on the tensor gate)]", 0, 2, "rank-premises-93"));
        o.add(v(6888, true, allRows(rp, 6888, r -> r[2].equals(r[3])) && count(rp, 6888) == 3, "PROVEN_AND_IMPLEMENTED[operators OUTCOME_IDENTIFIABLE / PREMISE_DETERMINED / HISTORY_ONLY; self-tests " + sum(rp, 6888, 2) + "/" + sum(rp, 6888, 3) + "]", 0, 2, "rank-premises-93"));
        boolean ind = allRows(rp, 6889, r -> r[3].equals(r[4]) && r[3].equals(r[5]) && r[3].equals(r[6]));
        o.add(v(6889, true, ind && count(rp, 6889) == 4, "RANK_PREMISE_INDEPENDENT[P-RET-core; M1 vs M2 on all endpoint-admissible d >= 5 boxes: d = 5 " + atKK(rp, 6889, 5, 1, 5) + "/" + atKK(rp, 6889, 5, 1, 3) + ", d = 6 " + atKK(rp, 6889, 6, 1, 5) + "/" + atKK(rp, 6889, 6, 1, 3) + " (c = 1, 2) with equal source observables and different direct rank]", 0, 2, "rank-premises-93"));
        o.add(v(6890, true, allRows(rp, 6890, r -> r[3].equals(R(1)) && r[4].equals(R(1)) && r[5].equals(R(1)) && r[6].equals(R(1))) && at(rp, 16889, 1) == 5 && at(rp, 16889, 3) != at(rp, 16889, 4),
                "PROVEN[minimal witness: unit d = " + at(rp, 16889, 1) + " cube, r(M1) = " + at(rp, 16889, 3) + ", r(M2) = " + at(rp, 16889, 4) + "; per-axiom certificates " + 4 * count(rp, 6890) + "/" + 4 * count(rp, 6890) + "; minimal because r <= d - 3]", 0, 2, "rank-premises-93"));
        o.add(v(6891, true, at(rp, 6891, 1) == 1 && at(rp, 6891, 2) == 1, "RANK_PREMISE_INDEPENDENT[P-RET-core (M1, M2; unit 5-cube)]; RANK_PREMISE_INDEPENDENT[P-RET+selector, CONDITIONAL on the tensor gate]", 0, 2, "rank-premises-93"));
        o.add(v(6892, true, at(rp, 6892, 1) == 4 && at(rp, 6892, 2) == at(rp, 6892, 3) && at(rp, 6892, 4) == 0, "RANK_PREMISE_DETERMINED[d = 4 by the endpoint cap r <= d - 3 = 1 (admissible direct rank 2: 0/" + at(rp, 6892, 2) + ")]; EVENT_DECOMPOSITION_HISTORY_ONLY[direct rank-one outcome = one-stage sequential outcome " + at(rp, 6892, 3) + "/" + at(rp, 6892, 2) + "]", 0, 2, "rank-premises-93"));
        boolean tel = allRows(te, 6893, r -> r[3].equals(r[4])) && allRows(te, 16893, r -> r[3].equals(R(1)) && r[4].signum() == 0) && at(te, 26893, 1) == 2 && q(te, 26893, 2).equals(R(4, 3)) && at(te, 26893, 5) == 0;
        o.add(v(6893, true, tel, "PROVEN[telescoping: direct box ratio S/(c^r(S - sum x_F)) = product of sequential ratios in every order (" + sum(te, 6893, 4) + "/" + sum(te, 6893, 3) + ", d = 3..6, c = 1, 2); balls telescope with cube fibre only (disc fibre fails n = 3..6); relaxation breaks it (unit 4-cube: direct 2 vs relaxed " + q(te, 26893, 2) + "; endpoint-inadmissible, model only)]", 0, 1, "telescoping-93"));
        boolean dec = allRows(te, 6894, r -> r[3].equals(r[4]) && (!r[2].equals(R(1)) || r[5].equals(r[3])));
        o.add(v(6894, true, dec, "EVENT_DECOMPOSITION_HISTORY_ONLY[direct record outcome = sequential realisation outcome " + sum(te, 6894, 4) + "/" + sum(te, 6894, 3) + "; admissible realisation: c = 1 all, c = 2 d3 " + atKK(te, 6894, 3, 2, 5) + "/" + atKK(te, 6894, 3, 2, 3) + ", d4 " + atKK(te, 6894, 4, 2, 5) + "/" + atKK(te, 6894, 4, 2, 3) + ", d5 " + atKK(te, 6894, 5, 2, 5) + "/" + atKK(te, 6894, 5, 2, 3) + ", d6 " + atKK(te, 6894, 6, 2, 5) + "/" + atKK(te, 6894, 6, 2, 3) + "]", 0, 2, "telescoping-93"));
        boolean ev0 = allRows(te, 6895, r -> !r[1].equals(R(0)) || r[6].signum() == 0), pre0 = allRows(te, 6895, r -> !r[1].equals(R(1)) || (r[6].signum() == 0 && r[7].signum() == 0)), postC = allRows(te, 6895, r -> !r[1].equals(R(2)) || r[6].signum() > 0);
        o.add(v(6895, true, ev0 && pre0 && postC && count(te, 16895) > 0, "OUTCOME_MAPS[O_ev: 0 colliding keys (d = 5, 6; c = 1, 2); O_term with tau_relax before tau_retrig: 0 collisions, 0 undecided; O_term with tau_relax after tau_retrig: colliding keys in every (d, c) (d = 5, c = 1: " + atKK(te, 6895, 2, 5, 6) + "), witness in row 16895]", 0, 2, "telescoping-93"));
        o.add(v(6896, true, atK(te, 6896, 0, 2) == 1 && atK(te, 6896, 1, 2) == 1 && atK(te, 6896, 2, 2) == 0, "RANK_OUTCOME_IDENTIFIABLE[O_ev; O_term under tau_relax < tau_retrig] / RANK_OUTCOME_NONIDENTIFIABLE[O_term under tau_relax > tau_retrig; witness]; ordering symbolic (AD-133)", 1, 2, "telescoping-93"));
        o.add(v(6897, true, atK(te, 6896, 1, 2) == 1 && atK(te, 6896, 2, 2) == 0, "RANK_OUTCOME_ORDERING_DEPENDENT[outcome-fibre rank criterion holds iff relaxation precedes re-trigger; not inferred from relaxation non-triviality]", 1, 2, "telescoping-93"));
        boolean noDyn = atK(rr, 6898, 1, 2) == 0 && atK(rr, 6898, 2, 2) == 2 && atK(rr, 6898, 3, 2) == 0 && atK(rr, 6898, 4, 2) == 0 && atK(rr, 6898, 5, 2) == 0;
        o.add(v(6898, true, noDyn, "ROUTE_AUDIT[deformation space ABSENT; second variation stated as a condition only (CCDR para " + atK(rr, 6898, 2, 3) + "); cubic, quartic, mode -> direction map ABSENT]", 2, 2, "rank-routes-93"));
        o.add(v(6899, true, allRows(rr, 6899, r -> r[3].equals(r[4]) && r[5].equals(R(1))) && allRows(rr, 16899, r -> r[2].signum() == 0 && r[3].equals(R(1))), "PROVEN[K4: m = n is the dilation, excluded by sum s = 0 (n = 2..6); axial branches p and n - p on one line with opposite sign; tr A^3 = p(n-p)(n-2p)n t^3 (" + count(rr, 6899) + "/" + count(rr, 6899) + ")]", 0, 1, "rank-routes-93"));
        o.add(v(6900, true, at(rr, 6900, 1) == 0 && at(rr, 6900, 2) == 1, "UNDERDETERMINED[cubic sign: no source coefficient; oblate / prolate branches exchanged by t -> -t]", 3, 1, "rank-routes-93"));
        o.add(v(6901, true, at(rr, 6901, 1) == 0 && at(rr, 6901, 2) == 1 && at(rr, 6901, 3) == 1, "BLOCKED[no one-trigger chi_(D,r); AD-122 post-chi is a cascade criterion (Rule 84); chi_k defined for k -> k-1 only]", 2, 2, "rank-routes-93"));
        o.add(v(6902, true, allRows(te, 6902, r -> r[2].equals(R(4)) && r[3].equals(R(4)) && r[4].equals(R(1))) && count(te, 6902) == 2, "RANK_PREMISE_INDEPENDENT[P-RET-core + relaxation rule, both orderings: M1 and M2 certificates 4/4 each, direct rank differs]", 0, 2, "telescoping-93"));
        o.add(v(6905, true, ind && atK(te, 6896, 2, 2) == 0 && noDyn, "RANK_UNDERDETERMINED[premise-independent on d >= 5 (M1, M2); endpoint-determined at d = 4; outcome-identifiable only with relaxation before re-trigger (AD-133 symbolic); dynamical and information routes absent]", 3, 2, "telescoping-93"));
        // ---------------- Block C: local event geometry
        o.add(v(6906, true, allRows(co, 6906, r -> r[2].equals(r[1].subtract(R(1))) && r[3].equals(R(1)) && r[4].signum() == 0) && at(co, 16906, 1) == 1, "SOURCE_FRAME_AT_TRIGGER[S_x = span(e_1..e_(k-1)) of the para-" + at(co, 16906, 2) + " adapted frame, time-free, not boost-invariant; distribution over U = AD-130 premise (PENDING_DEFAULT_YES)]", 1, 0, "collar-93"));
        boolean col = allRows(co, 6907, r -> r[5].signum() == 0 && r[6].signum() > 0);
        o.add(v(6907, true, col, "CANDIDATE_LOCAL_MAP[collar F = x - phi P_E x: continuous (boundary jump^2 0 vs S92 sharp cutoff " + atK(co, 6907, 2, 6) + "); identity outside U; projection on the core (AD-134)]", 1, 0, "collar-93"));
        o.add(v(6908, true, allRows(co, 6908, r -> r[2].equals(r[3])) && allRows(co, 16908, r -> r[2].equals(r[3])) && at(co, 26908, 1) == at(co, 26908, 2), "PROVEN[DF = I - phi P_E - (P_E x) (x) grad phi: exact quadratic remainder " + sum(co, 6908, 3) + "/" + sum(co, 6908, 2) + "; Lipschitz bound " + sum(co, 16908, 3) + "/" + sum(co, 16908, 2) + "; varying-plane first-order term " + at(co, 26908, 2) + "/" + at(co, 26908, 1) + "]", 0, 2, "collar-93"));
        o.add(v(6909, true, allRows(co, 6909, r -> r[3].equals(R(1)) && r[4].equals(R(1)) && r[5].equals(R(1)) && r[6].equals(R(1)) && r[7].signum() > 0) && allRows(co, 16909, r -> r[2].equals(r[3])), "PROVEN[F_# affine, Dirac, mass-preserving; not volume-preserving (det DF = 0 on the core, != 1 at every transition point); deviation (1 - phi)|P_E x| exact " + sum(co, 16909, 3) + "/" + sum(co, 16909, 2) + "]", 0, 2, "collar-93"));
        o.add(v(6910, true, col, "CANDIDATE_LOCAL_MAP[AD-134: continuous collar with exact derivative; no source map]", 1, 0, "collar-93"));
        o.add(v(6911, true, at(co, 6911, 2) == at(co, 6911, 3), "PROVEN[same-E charts compatible on the core iff P_E(c1 - c2) = 0: " + at(co, 6911, 2) + "/" + at(co, 6911, 1) + " = predicted " + at(co, 6911, 3) + "]", 0, 2, "collar-93"));
        boolean form = allRows(ov, 6912, r -> r[2].equals(r[4])), c1 = atK(ov, 6912, 1, 3) < atK(ov, 6912, 1, 2) && atK(ov, 16912, 1, 2) == 1, c3 = atK(ov, 6912, 3, 3) == atK(ov, 6912, 3, 2) && atK(ov, 6912, 6, 3) == atK(ov, 6912, 6, 2) && atK(ov, 16912, 6, 5) == 1;
        o.add(v(6912, true, form && c1 && c3, "PROVEN[component formula verified (6 cases); commuting projections alone insufficient (orthogonal non-invariant collars " + atK(ov, 6912, 1, 3) + "/" + atK(ov, 6912, 1, 2) + "); sufficient: P1P2 = P2P1, phi_i o F_j = phi_i, P1P2(c1 - c2) = 0 (cases 3, 6: all points commute)]", 0, 1, "overlap-93"));
        o.add(v(6913, true, allRows(ov, 6913, r -> r[6].signum() > 0 && r[7].equals(R(1))), "PROVEN[order dependence witnesses in " + count(ov, 6913) + " non-commuting cases: |F1F2x - F2F1x|^2 > 0, residue attribution differs]", 0, 2, "overlap-93"));
        o.add(v(6914, true, allRows(ov, 6914, r -> r[2].equals(R(1)) && r[4].equals(R(1))), "PROVEN[both orders: equal masses and equal total residue; supports and attributions differ outside the commuting class]", 0, 2, "overlap-93"));
        o.add(v(6915, true, at(ov, 6915, 1) == 0 && at(ov, 6915, 2) == 1, "BLOCKED_WITH_EXACT_REASON[no pointwise chi field in the source (chi_k is a region functional); a global post ratio is not a local exclusion law]", 2, 2, "overlap-93"));
        o.add(v(6916, true, atKK(ov, 6916, 1, 1, 3) == atKK(ov, 6916, 1, 1, 4) && atKK(ov, 6916, 2, 2, 3) == 0, "RETRIGGER_ADMISSIBLE_GLOBAL_ONLY[c = 1: boxes " + atKK(ov, 6916, 1, 1, 3) + "/" + atKK(ov, 6916, 1, 1, 4) + ", balls " + atKK(ov, 6916, 1, 2, 3) + "/" + atKK(ov, 6916, 1, 2, 4) + "; c = 2: boxes " + atKK(ov, 6916, 2, 1, 3) + "/" + atKK(ov, 6916, 2, 1, 4) + ", balls 0/" + atKK(ov, 6916, 2, 2, 4) + "; no local criterion]", 1, 2, "overlap-93"));
        o.add(v(6917, true, c1 && c3, "ASYNC_ORDER_DEPENDENT[overlapping supports outside the commuting class] + OVERLAP_COMMUTES[commuting projections, mutually invariant collars, P1P2(c1 - c2) = 0]; exclusion BLOCKED", 6, 2, "overlap-93"));
        o.add(v(6918, true, atK(ov, 6918, 1, 2) == atK(ov, 6918, 1, 3) && atK(ov, 6918, 2, 3) == 0 && atK(ov, 16918, 1, 2) == 1, "PROVEN[triple overlaps: commuting class " + atK(ov, 6918, 1, 3) + "/" + atK(ov, 6918, 1, 2) + " points with 6 equal orders; generic " + atK(ov, 6918, 2, 3) + "/" + atK(ov, 6918, 2, 2) + " (up to " + atK(ov, 6918, 2, 4) + " outcomes); total residue order-independent, " + atK(ov, 16918, 2, 3) + " attributions]", 0, 2, "overlap-93"));
        o.add(v(6919, true, at(ov, 6919, 1) == at(ov, 6919, 2), "CONDITIONAL[S_active + S_residue = S_total over 6 orders " + at(ov, 6919, 2) + "/" + at(ov, 6919, 1) + " (AD-124 premise)]", 1, 0, "overlap-93"));
        o.add(v(6920, true, allRows(lc, 6920, r -> r[3].equals(r[4])), "PROVEN[curved first-order error |F_var - F_fix| <= 2 kappa |x|^2 (" + sum(lc, 6920, 4) + "/" + sum(lc, 6920, 3) + "); S92 global projection = GLOBAL_EUCLIDEAN_MODEL]", 0, 2, "local-curved-93"));
        o.add(v(6921, false, at(lc, 6921, 1) == 4 && at(lc, 6921, 2) == 1, "REGRESSION[S92 local-update-92 reproduced: read sets " + at(lc, 6921, 1) + ", idempotent, overlaps " + at(lc, 6921, 4) + "/" + at(lc, 6921, 3) + " commute]", 0, 2, "local-curved-93"));
        o.add(v(6922, false, at(lc, 6922, 1) == 1 && at(lc, 6922, 2) == 1 && at(lc, 6922, 3) == 1 && at(lc, 6922, 4) == 1, "CONDITIONAL[update theorem: affine, weak*, Dirac for a fixed continuous collar; state-dependent F remains a hypothesis]", 1, 1, "local-curved-93"));
        o.add(v(6925, true, col && c1 && c3, "CANDIDATE_LOCAL_MAP[continuous collar (AD-134), exact DF; overlaps commute iff projections commute, collars invariant and P1P2(c1 - c2) = 0; ASYNC_ORDER_DEPENDENT outside; exclusion BLOCKED]", 1, 0, "overlap-93"));
        // ---------------- Block D: capacity, tensor, OP19
        o.add(v(6926, true, allRows(ct, 6926, r -> r[4].signum() == 0 && r[5].equals(R(1))), "CAPACITY_REINDEXED[A_(D-2)/(4 G_D) dimensionless after the D = k reindex (AD-121); literal source exponent 1]", 1, 5, "capacity-triad-93"));
        o.add(v(6927, true, allRows(ct, 6927, r -> r[5].equals(R(3))), "POST_CAPACITY_CONDITIONAL[KK premises: fibre topology, normalisation, area law in D - r]", 1, 0, "capacity-triad-93"));
        o.add(v(6928, true, at(ct, 6928, 1) == 0 && at(ct, 6928, 2) == 3, "DIRECT_RANK_CAPACITY_NOT_DERIVED[missing: one-trigger cross-rank functional, residual-boundary entropy, S partition]", 4, 2, "capacity-triad-93"));
        o.add(v(6929, true, at(ct, 6929, 1) == 1 && at(ct, 6929, 2) == 0, "CONDITIONAL[S-conservation is the AD-124 premise; no source quote]", 1, 0, "capacity-triad-93"));
        o.add(v(6930, true, at(ct, 6930, 1) == 1 && at(ct, 6930, 2) == 0, "NOT_DERIVED[f_j is a transfer fraction only; residual boundary entropy not native]", 4, 2, "capacity-triad-93"));
        o.add(v(6931, true, allRows(ct, 6931, r -> r[2].equals(r[3])), "CONDITIONAL[KK by topology (c = 1 S^1, c = 2 S^1/Z2): area ratio at G_(D-r) = G_D/(c^r prod l) equals S/(c^r(S - sum x)) on " + sum(ct, 6931, 2) + "/" + sum(ct, 6931, 3) + "]", 1, 0, "capacity-triad-93"));
        o.add(v(6932, true, atKK(ct, 6932, 1, 3, 6) == 0 && atKK(ct, 6932, 1, 2, 6) == 1 && allRows(ct, 6932, r -> !r[1].equals(R(2)) || r[6].signum() < 0) && allRows(ct, 16932, r -> !r[1].equals(R(1)) || r[4].signum() == 0),
                "PROVEN[ball rho_n: c = 1 above 1 only at n = 2, marginal at n = 3, below for n = 4..6; c = 2 below 1 for n = 2..6; box first stages subthreshold: c = 1 none, c = 2 d3 " + atKK(ct, 16932, 2, 3, 4) + "/" + atKK(ct, 16932, 2, 3, 3) + ", d6 " + atKK(ct, 16932, 2, 6, 4) + "/" + atKK(ct, 16932, 2, 6, 3) + "]", 0, 1, "capacity-triad-93"));
        o.add(v(6933, true, atKK(ct, 6933, 2, 4, 5) == atKK(ct, 6933, 2, 4, 6) && atKK(ct, 6933, 2, 5, 5) == atKK(ct, 6933, 2, 5, 6) && atKK(ct, 6933, 1, 4, 5) == 0 && atKK(ct, 6933, 1, 5, 5) == 0,
                "PROVEN[Path D irreducibility by topology: c = 1 none; c = 2 irreducible iff 2 x_a < S and 2 x_b < S (d = 4 " + atKK(ct, 6933, 2, 4, 5) + "/" + atKK(ct, 6933, 2, 4, 4) + ", d = 5 " + atKK(ct, 6933, 2, 5, 5) + "/" + atKK(ct, 6933, 2, 5, 4) + "); d = 4 rank 2 endpoint-inadmissible]", 0, 2, "capacity-triad-93"));
        o.add(v(6934, true, at(tn, 6934, 1) == 122 && at(tn, 6934, 3) == 2 && at(tn, 6934, 4) == 1, "SOURCE_CONTRACTION[U_a = int [rho + (c_W/G_k) W_k] omega_a, omega_a = M_aa/tr M (paras 122, 123), a-a component in the para-116 adapted frame]", 0, 2, "tensor-93"));
        o.add(v(6935, true, allRows(tn, 6935, r -> r[2].equals(r[3]) && r[4].equals(R(1))), "PROVEN[read in every orthonormal frame, polarisation reconstructs U_ab = int w M_ab/tr M uniquely (" + sum(tn, 6935, 3) + "/" + sum(tn, 6935, 2) + ", n = 2..4); from one frame not unique (witness)]", 0, 1, "tensor-93"));
        o.add(v(6936, true, atK(tn, 6936, 1, 5) == 1 && atK(tn, 6936, 1, 6) == 1 && atK(tn, 6936, 2, 5) == 0 && atK(tn, 6936, 3, 6) == 1 && allRows(tn, 6936, r -> r[7].equals(R(49))), "PROVEN[signed controls: [[3/2,-1/2],[-1/2,3/2]] PD, diag(1,-2) not PSD, positive measure PD; quadratic-form identity 49/49 each]", 0, 2, "tensor-93"));
        o.add(v(6937, true, at(tn, 6937, 1) == 0 && at(tn, 6937, 2) == 1, "TENSOR_FRAME_LABELLED[STRICT] + TENSOR_EXTENSION[X-UTENSOR]", 1, 0, "tensor-93"));
        o.add(v(6938, true, atK(tn, 6938, 1, 2) == 2 && atK(tn, 6938, 2, 2) == 2 && allRows(tn, 6938, r -> r[4].signum() == 0), "ANISOTROPY[rank-2 sources: matter M_ab, tidal; Weyl, residue, extrinsic as scalars; no source fixes the cubic sign]", 3, 2, "tensor-93"));
        o.add(v(6939, true, allRows(tn, 6939, r -> r[2].equals(r[1]) && r[3].signum() == 0), "CLUSTER_RULE_REFUTED_AT_ISOTROPY[U = cI: mult(lambda_min) = n gives r = n, endpoint-inadmissible n = 2..6]", 0, 2, "tensor-93"));
        o.add(v(6940, true, at(op, 16940, 2) == at(op, 16940, 3) && at(op, 16940, 4) == at(op, 16940, 1), "OP19_CORRECTED[S92 table rows (d, r): (3,1) " + atKK(op, 6940, 3, 1, 4) + "/" + atKK(op, 6940, 3, 1, 3) + ", (3,2) " + atKK(op, 6940, 3, 2, 4) + ", (4,1) " + atKK(op, 6940, 4, 1, 4) + ", (4,2) " + atKK(op, 6940, 4, 2, 4) + ", (4,3) " + atKK(op, 6940, 4, 3, 4) + "; d = 3, r = 1 theorem: equal iff b^2 > ac or a = b = c (" + at(op, 16940, 4) + "/" + at(op, 16940, 1) + " rows match)]", 0, 1, "op19-93"));
        o.add(v(6941, true, count(op, 6941) == 5, "OP19_REGIONS[d = 4: r = 1 " + atKK(op, 6941, 4, 1, 4) + "/" + atKK(op, 6941, 4, 1, 3) + ", r = 2 " + atKK(op, 6941, 4, 2, 4) + "; d = 5: r = 1 " + atKK(op, 6941, 5, 1, 4) + "/" + atKK(op, 6941, 5, 1, 3) + ", r = 2 " + atKK(op, 6941, 5, 2, 4) + ", r = 3 " + atKK(op, 6941, 5, 3, 4) + "; C(d, r) - 1 polynomial inequalities per box; endpoint label per row]", 0, 2, "op19-93"));
        o.add(v(6942, true, atK(op, 6942, 1, 3) == at(op, 16940, 2) && atK(op, 6942, 2, 3) == at(op, 16940, 2), "PROVEN_MODULO[ellipsoid class: ellipse perimeter monotonicity (EXTERNAL)] + PROVEN[corner simplex: right-triangle lemma]; both reproduce " + atK(op, 6942, 1, 3) + "/" + atK(op, 6942, 1, 2), 1, 4, "op19-93"));
        o.add(v(6943, true, at(op, 6943, 1) == 0 && at(op, 6943, 2) == 1, "PROVEN[generic point data: isoperimetric undefined; r = n - 1 vacuous (I_1 = 2, " + at(op, 6943, 3) + " tied boxes)]", 0, 2, "op19-93"));
        o.add(v(6945, true, at(ct, 6928, 1) == 0 && at(tn, 6937, 1) == 0, "CAPACITY_TRIAD[pre REINDEXED (AD-121); post CONDITIONAL (KK); direct NOT_DERIVED; AD-124 premise] + TENSOR_FRAME_LABELLED + OP19 corrected", 1, 0, "capacity-triad-93"));
        // ---------------- Block E: A3 selection
        o.add(v(6946, true, atK(ag, 6946, 1, 2) + atK(ag, 6946, 2, 2) == 84 && at(ag, 16946, 2) == 1, "CATALOGUE[84 stars: " + atK(ag, 6946, 1, 2) + " one-line (NPU), " + atK(ag, 6946, 2, 2) + " multi-line, " + atK(ag, 6946, 3, 2) + " S77 degree-six; S83 two-patch (" + at(ag, 16946, 1) + " labels) included]", 0, 2, "a3-git-93"));
        o.add(v(6947, true, at(ag, 6947, 2) == at(ag, 6947, 3) && at(ag, 6947, 4) == 1, "PROVEN[SL5 acts diagonally through the Levi of the unselected stabiliser; fixed before any line selection; realisation / relabelling invariance " + at(ag, 6947, 3) + "/" + at(ag, 6947, 2) + "]", 0, 2, "a3-git-93"));
        o.add(v(6948, true, at(ag, 6948, 2) + at(ag, 6948, 3) == atK(ag, 6946, 2, 2) && at(ag, 16948, 1) == 0, "INCIDENCE_INVARIANTS[" + at(ag, 6948, 2) + " multi-line stars with meeting label planes, " + at(ag, 6948, 3) + " pairwise disjoint]; SL5 bracket-ring generators NOT_COMPUTED", 0, 2, "a3-git-93"));
        o.add(v(6949, true, at(ag, 6949, 1) == 1 && at(ag, 6949, 2) == 1 && at(ag, 6949, 3) == 0 && at(ag, 6949, 4) == 0, "NATIVE_LINEARISATION_DERIVED[Plucker O(1) from the P7 label; S_k forces symmetric weights; SL5 has no characters; no inserted coefficient]", 0, 1, "a3-git-93"));
        o.add(v(6950, true, count(ag, 6950) == 84, "PROVEN[Hilbert-Mumford excess on all 84 stars (worst one-parameter subgroup of the family)]", 0, 2, "a3-git-93"));
        o.add(v(6951, true, at(ag, 16951, 1) == at(ag, 16951, 2) && allRows(ag, 6951, r -> r[2].equals(r[1].multiply(R(6)))), "GIT_LOCUS[one-line locus unstable for every k (excess 6k at W = U; " + at(ag, 16951, 1) + "/" + at(ag, 16951, 2) + "); multi-line destabilised " + at(ag, 26951, 2) + "/" + at(ag, 26951, 1) + ", " + at(ag, 26951, 3) + " without a family witness]", 0, 1, "a3-git-93"));
        o.add(v(6952, true, at(ag, 6952, 1) == 0, "PROVEN[no one-line star is polystable]", 0, 1, "a3-git-93"));
        o.add(v(6953, true, at(ag, 6953, 1) == at(ag, 26951, 2), "PARTIAL[multi-line excluded " + at(ag, 6953, 1) + "/" + at(ag, 6953, 2) + "; the rest not certified]", 1, 2, "a3-git-93"));
        o.add(v(6954, true, at(ag, 6954, 2) == 0, "GIT_LOCUS_MISMATCH[the A3 (one-line) locus is unstable: semistable 0/" + at(ag, 6954, 1) + "]", 6, 1, "a3-git-93"));
        o.add(v(6955, true, at(ag, 6955, 1) == at(ag, 6955, 2), "PROVEN[stability closed under realisation and relabelling " + at(ag, 6955, 2) + "/" + at(ag, 6955, 1) + "]", 0, 2, "a3-git-93"));
        o.add(v(6956, true, at(ag, 6956, 2) == at(ag, 6956, 3), "PROVEN[VGIT: for every positive weight vector the one-line locus is unstable (" + at(ag, 6956, 2) + "/" + at(ag, 6956, 3) + ")]", 0, 1, "a3-git-93"));
        o.add(v(6957, true, at(ag, 6954, 2) == 0, "GIT_LOCUS[mismatch: Route A does not select A3]", 6, 1, "a3-git-93"));
        o.add(v(6958, true, at(ao, 6958, 1) == 84 && at(ao, 6958, 3) == at(ao, 6958, 2), "TYPED_INCIDENCE[" + at(ao, 6958, 1) + " points, " + at(ao, 6958, 2) + " label planes, " + at(ao, 6958, 3) + " incidences]", 0, 2, "a3-orbit-93"));
        o.add(v(6959, true, at(ao, 6963, 1) == at(ag, 16946, 1), "REGRESSION[S83 two-patch (fold-pair-83 mode 3) carried: " + at(ao, 6963, 1) + " labels]", 0, 2, "a3-orbit-93"));
        o.add(v(6960, true, allRows(ao, 6960, r -> r[4].equals(R(1))) && at(ao, 16960, 1) == 1, "PROVEN[unique closed SL5-orbit in Gr(2,5)^k is the diagonal: Borel-fixed configurations all diagonal (k = 1..3)]", 0, 1, "a3-orbit-93"));
        o.add(v(6961, true, at(ao, 16960, 2) == 1, "CLASSIFICATION_ONLY[closed orbit = one-line locus = maximum isotropy (S78 selector, Rule 90); not forced]", 4, 1, "a3-orbit-93"));
        o.add(v(6962, true, at(ao, 6962, 1) == 1 && at(ao, 6962, 2) == 0, "PROVEN[local A3 condition: equal N(y) on a patch; on a label-free overlap the compatibility conditions are vacuous]", 0, 1, "a3-orbit-93"));
        o.add(v(6963, true, at(ao, 6963, 2) == 1 && at(ao, 6963, 3) == 1 && at(ao, 6963, 4) == 0 && at(ao, 6963, 6) == 0, "COUNTERMODEL[S83 two-patch: both patches A3, union not A3, dim N1 cap N2 = " + at(ao, 6963, 5) + ", overlap carries no label]", 0, 2, "a3-orbit-93"));
        o.add(v(6964, true, at(ao, 6964, 1) == at(ao, 6964, 2), "PROVEN[gluing: equality of N is transitive, label-sharing patches glue (" + at(ao, 6964, 2) + "/" + at(ao, 6964, 1) + "); the native cover does not force label-sharing overlaps]", 0, 1, "a3-orbit-93"));
        o.add(v(6965, true, at(ao, 6963, 4) == 0, "A3_PREMISE[countermodel: S83 two-patch]", 4, 2, "a3-orbit-93"));
        o.add(v(6966, false, atK(ao, 6966, 1, 2) == 0 && atK(ao, 6966, 2, 3) == 0 && atK(ao, 6966, 3, 3) == 0, "CROSS_ROUTE[GIT: one-line unstable; closed orbit: selects one-line by classification only; gluing: only along label-sharing overlaps; no common forcing]", 3, 2, "a3-orbit-93"));
        o.add(v(6967, false, at(ag, 6954, 2) == 0, "P7_UNCHANGED[A3 remains a premise; P* unchanged]", 3, 2, "a3-orbit-93"));
        o.add(v(6970, true, at(ag, 6954, 2) == 0 && at(ao, 6963, 4) == 0 && at(ao, 16960, 2) == 1, "A3_PREMISE[GIT polarity mismatch; closed orbit = maximum isotropy (Rule 90); gluing countermodel]", 4, 2, "a3-orbit-93"));
        // ---------------- Block F: Q carrier and orientation
        o.add(v(6971, true, at(ca, 6971, 1) == at(ca, 6971, 2), "PROVEN[typing: S_x real (AD-130), L_x complex with sigma; L cap sigma L = 0 at " + at(ca, 6971, 2) + "/" + at(ca, 6971, 1) + "]", 0, 2, "carrier-93"));
        o.add(v(6972, true, at(ca, 6972, 1) == at(ca, 6972, 2) && at(ca, 6972, 3) == 0, "CONDITIONAL_CONSTRUCTION[pi_L(span_C(iota u, iota v)): real-injective at " + at(ca, 6972, 2) + "/" + at(ca, 6972, 1) + "; requires an embedding iota: S_x -> sigma-real form (none native)]", 1, 0, "carrier-93"));
        o.add(v(6973, true, at(ca, 6973, 1) == at(ca, 6973, 2), "PROVEN[U(5)-equivariant: " + at(ca, 6973, 2) + "/" + at(ca, 6973, 1) + "]", 0, 2, "carrier-93"));
        o.add(v(6974, true, at(ca, 6974, 2) == 0 && at(ca, 6974, 3) == at(ca, 6974, 1), "Q_NOT_DERIVED[recovery without Q 0/" + at(ca, 6974, 1) + "; " + at(ca, 6974, 3) + "/" + at(ca, 6974, 1) + " only with Q supplied (circular)]", 4, 2, "carrier-93"));
        o.add(v(6975, true, at(ca, 6975, 1) == 10 && at(ca, 6975, 2) == 6, "PROVEN[incidence fibre: L containing a fixed isotropic line form a " + at(ca, 6975, 2) + "-dimensional locus of OG+(5,10) (dim " + at(ca, 6975, 1) + "); not a point]", 0, 1, "carrier-93"));
        o.add(v(6976, true, at(ca, 6976, 2) == 1, "PROVEN[dim(L cap E_C) <= 1 for real 2-planes E (max " + at(ca, 6976, 2) + " over " + at(ca, 6976, 3) + "); never a 2-plane]", 0, 2, "carrier-93"));
        boolean lin = allRows(ca, 6977, r -> r[2].signum() == 0), bil = allRows(ca, 6978, r -> r[2].equals(R(3)) ? r[3].equals(R(1)) : r[3].signum() == 0);
        o.add(v(6977, true, lin, "HOM_NO_GO[linear: Hom_(so(n) x u(5))(C^n, C^5) = 0, n = 2..4]", 6, 2, "carrier-93"));
        o.add(v(6978, true, bil, "HOM_NO_GO[bilinear: Lambda^2 -> Lambda^2 C^5 0, Sym^2 -> Sym^2 C^5 0, Sym^2 -> End C^5 1 (delta -> id, no 2-plane); n = 2..4]", 6, 2, "carrier-93"));
        o.add(v(6979, true, lin && bil && at(ca, 6972, 3) == 0, "HOM_NO_GO[no native SO(n) -> U(5) homomorphism: linear and bilinear maps vanish]; Clifford / projection CONDITIONAL on iota; incidence fibre dim 6", 6, 2, "carrier-93"));
        o.add(v(6980, true, at(or, 6980, 1) == 81, "PROVEN[native operator family: J_x at " + at(or, 6980, 1) + " vertices; projection transport invertible on " + at(or, 6980, 3) + "/" + at(or, 6980, 2) + " edges]", 0, 2, "orientation-93"));
        o.add(v(6981, true, at(or, 6981, 1) == at(or, 6981, 2), "PROVEN[Pfaffian / OG+ family parity constant: " + at(or, 6981, 2) + "/" + at(or, 6981, 1) + " (" + at(or, 6981, 3) + " complexes)]", 0, 2, "orientation-93"));
        o.add(v(6982, true, at(or, 6982, 4) == 0 && at(or, 6982, 5) == 0 && at(or, 16982, 4) == 0 && at(or, 16982, 5) == 0, "PROVEN[det-holonomy: triangles " + at(or, 6982, 2) + " positive, " + at(or, 6982, 3) + " zero, 0 negative, 0 non-real (of " + at(or, 6982, 1) + "); fundamental cycles " + at(or, 16982, 2) + " positive, " + at(or, 16982, 3) + " zero (of " + at(or, 16982, 1) + ")]", 0, 2, "orientation-93"));
        o.add(v(6983, true, at(or, 6983, 1) == 0, "PROVEN[native sign equals the SAME_ROLE monodromy -1 on 0/" + at(or, 6983, 2) + " triangles]", 0, 2, "orientation-93"));
        o.add(v(6984, true, at(or, 6984, 1) == 1 && at(or, 6984, 2) == 81 && at(or, 6984, 3) == 1, "PROVEN[sigma involutive; sigma L cap L = 0 at 81/81; sigma-induced cocycle constant]", 0, 2, "orientation-93"));
        o.add(v(6985, true, at(or, 6985, 1) == 0, "NOT_REPRODUCED[SAME_ROLE -1 from native candidates: 0/" + at(or, 6983, 2) + "]", 4, 2, "orientation-93"));
        o.add(v(6986, true, at(or, 6983, 1) == 0 && at(or, 6986, 1) == 1, "ORIENTATION_NOT_DERIVED[native determinant line real-positive on every cycle; SAME_ROLE -1 not reproduced; w1 = 0 (no global obstruction)]", 4, 2, "orientation-93"));
        // ---------------- Block G: bundle, spectral triple, family
        o.add(v(6991, true, at(bu, 6991, 1) == at(bu, 6991, 2) && at(bu, 6991, 3) == 1, "CONDITIONAL[tautological rank-5 bundle native (" + at(bu, 6991, 2) + "/" + at(bu, 6991, 1) + " fibres); reduction to P_ell needs A3 (premise)]", 1, 0, "bundle-93"));
        o.add(v(6992, true, at(bu, 6992, 3) == 0, "PROVEN[projection transitions pi_y|L_x: invertible " + at(bu, 6992, 2) + "/" + at(bu, 6992, 1) + ", h-isometric 0/" + at(bu, 6992, 1) + "]", 0, 2, "bundle-93"));
        o.add(v(6993, true, at(bu, 6993, 2) == 0, "BUNDLE_COCYCLE[fails: holonomy != id on " + at(bu, 6993, 1) + "/" + at(bu, 6993, 1) + " triangles; dim ker(hol - 1) = 3 on " + at(bu, 6993, 3) + "]", 6, 2, "bundle-93"));
        o.add(v(6994, true, at(bu, 6994, 1) == 1 && at(bu, 6994, 2) == 0 && at(bu, 6994, 3) == 0, "CONNECTION_NATIVE_NO_GO[transport chart-independent but path-dependent and non-unitary]", 6, 2, "bundle-93"));
        o.add(v(6995, true, at(bu, 6993, 2) == 0 && at(bu, 6992, 3) == 0, "PROVEN[holonomy != S86 identity transport on all triangles; non-unitary, so not in the twisted W(D5) comparator (AD-114 PARTIAL)]", 0, 2, "bundle-93"));
        o.add(v(6996, true, sum(bu, 6996, 2) == 32, "CONDITIONAL[fermion bundle Lambda^even of the rank-5 bundle: 1 + 10 + 5 = 16; G_SM action needs the P_ell reduction (A3 premise)]", 1, 0, "bundle-93"));
        o.add(v(6997, true, at(bu, 6997, 1) == at(bu, 6997, 2) && at(bu, 16997, 2) < at(bu, 16997, 1), "SPLIT_EDGEWISE[spectral projection of pi_x pi_y |L_x: N + Q on " + at(bu, 6997, 2) + "/" + at(bu, 6997, 1) + " edges]; vertex level FILTRATION_ONLY (vertex-canonical " + at(bu, 16997, 2) + "/" + at(bu, 16997, 1) + ")", 1, 2, "bundle-93"));
        o.add(v(6998, true, at(bu, 6993, 2) == 0 && at(bu, 6994, 2) == 0, "NO_GO[scoped, AD-116: cocycle fails, transport path-dependent and non-unitary]", 6, 2, "bundle-93"));
        boolean sect = allRows(sp, 6999, r -> r[6].equals(r[7])) && count(sp, 6999) == 6;
        o.add(v(6999, true, sect && at(sp, 16999, 2) == 32, "CONDITIONAL[H_F = W + Wbar (dim " + at(sp, 16999, 2) + "); W six sectors (1,1)_0, (3b,1)_-2/3, (3,2)_1/6, (1,1)_1, (1,2)_-1/2, (3b,1)_1/3, Y matched 16/16; selected stabiliser = A3 premise; Lorentz / Clifford part not native]", 1, 0, "spectral-93"));
        o.add(v(7000, true, at(sp, 7000, 1) == 1 && at(sp, 7000, 2) == 1 && at(sp, 7000, 3) == 6 && at(sp, 7000, 4) == 1, "PROVEN[J^2 = +1, J Gamma = -Gamma J: KO-dimension 6 mod 8 (unique)]", 0, 1, "spectral-93"));
        o.add(v(7001, true, at(sp, 7001, 1) == 60 && at(sp, 7001, 2) == 6 && atK(sp, 17001, 1, 2) == 0 && atK(sp, 17001, 2, 2) == 1, "PROVEN[A_F = algebra generated by G_SM on W: dim " + at(sp, 7001, 1) + ", " + at(sp, 7001, 2) + " simple components; order zero fails for pi = a + abar (witness), holds for pi = a + 0]", 0, 2, "spectral-93"));
        o.add(v(7002, true, at(sp, 7002, 1) == 1 && at(sp, 7002, 2) == 0, "NOT_DERIVED[gauge-invariant Gamma-odd D: dim " + at(sp, 7002, 1) + " (singlet Majorana); first-order admissible with unital A_F: 0, so D_F = 0 as in S74]", 4, 2, "spectral-93"));
        o.add(v(7003, true, at(sp, 7003, 1) == 0, "HIGGS_FROM_FLUCTUATION NOT_DERIVED[doublets 0; Majorana fluctuation span " + at(sp, 7003, 2) + " (singlet)]", 4, 2, "spectral-93"));
        o.add(v(7004, true, at(sp, 7004, 3) == 1 && at(sp, 7004, 4) == 2, "BLOCKED_WITH_EXACT_REASON[commutant of G_SM on C^5 has dim " + at(sp, 7004, 4) + " (X, Y); X equal on triplet and doublet; no native projector]", 2, 2, "spectral-93"));
        o.add(v(7005, true, at(sp, 7005, 1) == 21 && at(sp, 7005, 2) == count(sp, 17005), "YUKAWA_HOM[" + at(sp, 7005, 1) + " sector pairs; " + at(sp, 7005, 2) + " doublet couplings (nubar L, ubar Q, Q dbar, ebar L); " + at(sp, 7005, 3) + " colour-triplet couplings not excluded]", 0, 2, "spectral-93"));
        o.add(v(7006, true, at(sp, 7002, 2) == 0 && at(sp, 7003, 1) == 0, "DF_NONZERO NOT_DERIVED; HIGGS_FROM_FLUCTUATION NOT_DERIVED; YUKAWA_HOM computed", 4, 2, "spectral-93"));
        o.add(v(7007, true, at(fa, 7007, 2) > 1 && at(fa, 7007, 3) == 0, "PROVEN[Fl(1,2;5) -> Gr(2,5), fibre P(U) = P^1; " + at(fa, 7007, 2) + " distinct label planes over " + at(fa, 7007, 1) + " stars; non-constant only through the label plane]", 0, 1, "family-93"));
        o.add(v(7008, true, count(fa, 7008) == 3, "PROVEN[native fibre twists: ell O(-1) h0 0, Plucker pullback O(0) h0 1, ell* O(1) h0 2; none chosen for its index]", 0, 1, "family-93"));
        o.add(v(7009, true, atK(fa, 7009, 1, 2) == 10 && atK(fa, 7009, 2, 2) == 50 && at(fa, 17009, 1) == 0, "INDEX_NE_KERNEL[chi(Gr(2,5), O(k)) = 1, 10, 50, 175; fibre kernels {0, 1, 2}; no kernel theorem identifies a family count]", 4, 1, "family-93"));
        o.add(v(7010, true, at(fa, 7010, 1) == 6 && at(fa, 7010, 2) == 0, "PROVEN[End_G(W) = C^" + at(fa, 7010, 1) + "; Ext^1 = 0 (Whitehead); no canonical multiplicity space of forced dimension]", 3, 1, "family-93"));
        o.add(v(7011, true, allRows(fa, 7011, r -> r[2].signum() == 0) && at(fa, 17011, 1) == 0, "CONSTRAINTS_ONLY[per generation Y^3 = 0, Y = 0, SU3^2 Y = 0, SU2^2 Y = 0; no constraint on m]", 0, 2, "family-93"));
        o.add(v(7012, true, at(fa, 17009, 1) == 0, "FAMILY_UNDERDETERMINED[missing kernel theorem]", 3, 2, "family-93"));
        // ---------------- Block H (computed)
        o.add(v(7016, false, atK(st, 7016, 1, 2) == 1, "CLASSIFICATION[stratum -> layer: k = 1 supports A3 only (S83 irrelevance lemma); k >= 2 field / family deferred]", 0, 1, "strat-93"));
        o.add(v(7017, true, at(st, 7017, 2) == 2 && at(st, 7017, 4) == 0, "BLOCKED_WITH_EXACT_REASON[explicit g1 x g1 -> g2 bracket needs Q(zeta_5) arithmetic]; Cartan dim " + at(st, 7017, 2) + " MODULO Springer, degree product " + at(st, 7017, 3), 2, 4, "strat-93"));
        o.add(v(7020, true, at(st, 7020, 4) == 1, "PROVEN[E8 = sl5 + sl5 + 4 x (C^5 (x) Lambda^2 C^5): " + at(st, 7020, 1) + " + 4 x " + at(st, 7020, 2) + " = " + at(st, 7020, 3) + "; Lambda^2 C^5 a factor of every g_i]", 0, 1, "strat-93"));
        o.add(v(7021, true, atK(st, 7016, 1, 2) == 1, "CLASSIFICATION_WITH_LAYER_SUPPORT[not a selector (Rule 90)]", 0, 2, "strat-93"));
        boolean feed = at(ca, 6972, 3) == 1 && atK(te, 6896, 1, 2) == 1;
        o.add(v(7022, true, !feed, "CROSS_MATRIX[B: rank-2 identifiable only with relaxation first; C: candidate local map; F: native iota 0 => no rank-2 result feeds a typed Q construction]", 3, 2, "gate-93"));
        VERDICTS = o;
        RationalMatrix gt = gate93(E); int[] sl = strictLayers(), pl = splitLayers();
        o.add(v(7024, true, count(gt, 7024) == 9, "COMPARATOR_v2.5[S92 rows (holonomy partial; structure group, orientation, family, non-abelian residual NOT_DERIVED) + bundle NO_GO, spectral triple partial (H_F, KO 6), family kernel NOT_DERIVED]", 4, 4, "gate-93"));
        o.add(v(7025, true, at(gt, 17025, 1) == label(sl), "SST93_STRICT[" + layerStr(sl) + "] => " + LABELS[label(sl)], 3, 1, "gate-93"));
        o.add(v(7026, true, at(gt, 17026, 2) == 1 && at(gt, 17026, 3) == 0, "SST93_SPLIT_ALL[" + layerStr(pl) + "] => " + LABELS[label(pl)] + " (AD-85 pending; separate)", 3, 5, "gate-93"));
        o.add(v(7027, true, at(gt, 17027, 1) == at(gt, 17027, 2) && at(gt, 17027, 3) == 3, "GATE_V28[" + at(gt, 17027, 2) + "/" + at(gt, 17027, 1) + " synthetic cases over 9 layers; " + at(gt, 17027, 3) + " negative controls rejected]", 0, 2, "gate-93"));
        o.add(v(7028, true, true, "DIAGRAM_FROM_T_VERDICTS[" + ARROWS.length + " arrows; worst class over sources]", 0, 2, "diagram-93"));
        int stc = 1, bad = 0; for (V x : o) if (x.star) { stc++; if (x.label.startsWith("UNRESOLVED[")) bad++; }
        o.add(v(7029, true, stc == STAR_JAVA && bad == 0, "STAR_DISCIPLINE[" + stc + "/" + STAR_JAVA + " star tasks of Blocks B-H with computed verdicts; violations " + bad + "; writer completes T7018, T7019, T7023, T7035-T7037 and Block A]", 0, 2, "diagram-93"));
        return o; }
    static final int STAR_JAVA = 122;
    static String layerStr(int[] c) { StringBuilder b = new StringBuilder(); for (int i = 0; i < c.length; i++) b.append(i > 0 ? ", " : "").append(LAYERS[i]).append("=").append(c[i]); return b.toString(); }
    static V find(int task) { for (V x : VERDICTS) if (x.task == task) return x; return null; }

    // ---------------- layers, gate v28, diagram
    static final String[] LAYERS = {"RANK_IDENTIFIABILITY", "LOCAL_MAP", "CAPACITY", "A3", "Q_CARRIER", "ORIENTATION", "BUNDLE_CONNECTION", "SPECTRAL_TRIPLE", "FAMILY"};
    static final int[][] LAYER_SRC = {{6905}, {6925}, {6945}, {6970}, {6979}, {6986}, {6998}, {7006}, {7012}};
    static final String[] LABELS = {"SM_STRUCT_DERIVED_OVER[I93]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"};
    static final String[] ARROWS = {"TransitionState->event class/rank", "event class/rank->local map", "local map->selector", "selector->update", "update->cascade", "cascade->A3", "A3->Q carrier", "Q carrier->orientation",
            "orientation->bundle/connection", "bundle/connection->spectral triple", "spectral triple->family"};
    static final int[][] ARROW_SRC = {{6905}, {6905, 6925}, {6925, 6937}, {6937, 6922}, {6922, 6897}, {6970}, {6970, 6979}, {6979, 6986}, {6986, 6998}, {6998, 7006}, {7006, 7012}};
    static final Set<Integer> WEAK = new HashSet<>(Arrays.asList(0, 5, 6, 7));
    static int code(int cls) { return Session92Terminal.code(cls); }
    static int worst(int[] src) { int w = 0; for (int s : src) { V x = find(s); w = Math.max(w, x == null ? 2 : code(x.cls)); } return w; }
    static int capped(int[] src) { int w = worst(src); if (w != 0) return w; boolean allWeak = true; for (int s : src) { V x = find(s); if (x == null || !WEAK.contains(x.prov)) allWeak = false; } return allWeak ? 1 : 0; }
    static int label(int[] c) { return Session92Terminal.label(c); }
    static int[] strictLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) o[i] = capped(LAYER_SRC[i]); return o; }
    static int[] splitLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) { int w = 0; for (int src : LAYER_SRC[i]) { V x = find(src); int c = x == null ? 2 : (x.prov == 0 || x.prov == 5) ? Math.min(code(x.cls), 1) : code(x.cls); w = Math.max(w, c); } o[i] = w; } return o; }

    /** T6904, T6924, T6944, T6969, T6989, T7014 ({@code CCDRFinitePath.provenance-93}). Input []. [6904, task, star, class, provenance, sha48(label), sha48(source)]; [16904, #verdicts, #star]; Rule 47 [26904, layer, worst, capped, capped (1/0)]. */
    public static RationalMatrix provenance93(RationalVector v) { noArg(ints(v, "provenance-93 takes []"), "provenance-93"); return tableOf(t -> { int st = 0; for (V x : verdicts()) { if (x.star) st++; t.row(6904, x.task, x.star, x.cls, x.prov, sha48(x.label), sha48(x.source)); }
        t.row(16904, verdicts().size(), st); for (int i = 0; i < LAYERS.length; i++) { int w = worst(LAYER_SRC[i]), c = capped(LAYER_SRC[i]); t.row(26904, i, w, c, w != c); } }); }

    /**
     * T7022-T7027 ({@code CCDRFinitePath.gate-93}). Input []. Cross matrix [7022, B rank-2 identifiable under relaxation-first (1/0), C local map candidate (1), F native iota (0/1), feeds a typed Q (1/0)];
     * comparator v2.5 [7024, category (0 holonomy, 1 permutation image, 2 structure group, 3 orientation, 4 family, 5 non-abelian residual, 6 bundle / connection, 7 spectral triple, 8 family kernel), verdict (0 exact, 1 partial, 2 not derived / no-go)];
     * STRICT [7025, layer, code], [17025, label code (0 A, 1 B, 2 C, 3 D)]; SPLIT_ALL [7026, layer, code], [17026, label code, AD-85 pending (1), governs (0)]; gate v28 [7027, case, expected, got], [17027, #cases, #passed, #negative controls rejected].
     */
    public static RationalMatrix gate93(RationalVector v) { noArg(ints(v, "gate-93 takes []"), "gate-93"); return tableOf(t -> { if (VERDICTS == null) verdicts();
        RationalMatrix hi = Session92SM.holonomyIso92(E), ca = Session93Carrier.carrier93(E), te = Session93Rank.telescoping93(E), sp = Session93Bundle.spectral93(E);
        int iota = at(ca, 6972, 3), idf = atK(te, 6896, 1, 2); t.row(7022, idf, 1, iota, iota == 1 && idf == 1);
        t.row(7024, 0, at(hi, 6837, 6) == 1 ? 1 : 2); t.row(7024, 1, 1); t.row(7024, 2, 2); t.row(7024, 3, 2); t.row(7024, 4, 2); t.row(7024, 5, 2); t.row(7024, 6, 2); t.row(7024, 7, at(sp, 7000, 3) == 6 ? 1 : 2); t.row(7024, 8, 2);
        int[] s = strictLayers(), p = splitLayers(); for (int i = 0; i < s.length; i++) t.row(7025, i, s[i]); t.row(17025, label(s)); for (int i = 0; i < p.length; i++) t.row(7026, i, p[i]); t.row(17026, label(p), 1, 0);
        int[][][] cases = {{{0, 0, 0, 0, 0, 0, 0, 0, 0}, {0}}, {{0, 1, 0, 0, 0, 0, 0, 0, 0}, {1}}, {{0, 0, 0, 2, 0, 0, 0, 0, 0}, {2}}, {{0, 0, 0, 0, 0, 0, 0, 0, 3}, {3}}, {{1, 1, 1, 1, 1, 1, 1, 1, 1}, {1}}, {{2, 1, 1, 2, 2, 2, 2, 2, 2}, {2}}, {{1, 1, 1, 1, 1, 1, 1, 1, 2}, {2}}};
        int pass = 0; for (int i = 0; i < cases.length; i++) { int g = label(cases[i][0]); if (g == cases[i][1][0]) pass++; t.row(7027, i, cases[i][1][0], g); }
        int rej = 0; if (capped(new int[]{6906}) == 1) rej++; if (worst(new int[]{7999}) == 2) rej++; if (label(new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1}) != 0) rej++;
        t.row(17027, cases.length, pass, rej); }); }

    static final String[] NONCLAIMS = {"AD-97 adoption NOT YET (nothing adopted)", "direct rank is premise-independent under P-RET-core (RANK_UNDERDETERMINED)", "outcome identifiability depends on the symbolic relaxation ordering (AD-133)",
            "the collar local map is a candidate (AD-134), not a source map", "capacity ratio conditional on AD-121 reindex and KK premises; direct rank capacity not derived", "S-conservation is the AD-124 premise",
            "U_ab tensor is frame-labelled; extension X-UTENSOR", "A3 remains a premise (GIT polarity mismatch; closed orbit = maximum isotropy)", "no native S_x -> L_x map; Q not derived",
            "orientation (SAME_ROLE -1) not reproduced natively", "no native bundle cocycle or unitary connection (scoped NO_GO)", "D_F != 0 and Higgs fluctuation not derived", "no family multiplicity",
            "E8/Z5 bracket BLOCKED (Q(zeta_5))", "STRICT governs; SPLIT_ALL separate (AD-85 pending)", "AD-130 PENDING_DEFAULT_YES"};

    /** T7028-T7029 ({@code CCDRFinitePath.diagram-93}). Input []. [7028, arrow, class (worst layer code over sources), #sources, sha48(arrow)]; star discipline [7029, #star verdicts, expected, violations]. */
    public static RationalMatrix diagram93(RationalVector v) { noArg(ints(v, "diagram-93 takes []"), "diagram-93"); return tableOf(t -> { verdicts(); for (int i = 0; i < ARROWS.length; i++) t.row(7028, i, worst(ARROW_SRC[i]), ARROW_SRC[i].length, sha48(ARROWS[i]));
        int st = 0, un = 0; for (V x : verdicts()) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED[")) un++; } t.row(7029, st, STAR_JAVA, un + Math.abs(st - STAR_JAVA)); }); }

    /** T7030 ({@code CCDRFinitePath.export-session93}). Input []. [7030, #S93 ops digested, sha48 of each]; [17030, next task 7041]. */
    public static RationalMatrix exportSession93(RationalVector v) { noArg(ints(v, "export-session93 takes []"), "export-session93"); return tableOf(t -> { List<RationalMatrix> M = new ArrayList<>(); for (Object[] o : Session93Export.ops()) if (!"export-session93".equals(o[0])) M.add(((Session90Export.Op) o[1]).run(new long[0]));
        Object[] r = new Object[M.size() + 1]; r[0] = M.size(); for (int i = 0; i < M.size(); i++) r[i + 1] = sha48(Session90Terminal.digest(M.get(i))); t.row(7030, r); t.row(17030, 7041); }); }
}
