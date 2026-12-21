package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 97 Block D builder (T7622-T7650): event rank and multi-fold composition. Couplings gamma_(k,q) = G_{k-q} / G_k and residues f are SYMBOLIC: the builder never
 * supplies a value; legality / avalanche tables are evaluated only on caller-supplied FIXTURE values. Source: "The k → k−1 reduction removes one spatial direction" (Q-3.7.1b);
 * "Applied at every stage, the rule orders the folds from least- to most-occupied ... the terminal 5 → 4 step" (Q-3.7.2c).
 */
public final class FoldEventRankAnalysis {
    private FoldEventRankAnalysis() {}
    static Rational q(long a) { return Rational.of(a); }
    static void perms(int[] a, int k, List<int[]> out) { if (k == a.length) { out.add(a.clone()); return; } for (int i = k; i < a.length; i++) { int t = a[k]; a[k] = a[i]; a[i] = t; perms(a, k + 1, out); t = a[k]; a[k] = a[i]; a[i] = t; } }
    /** stage ratios of folding the original axes in the given order (indices refer to the original box). */
    static Rational[] stages(Rational[] l, int[] order) { List<Integer> alive = new ArrayList<>(); for (int i = 0; i < l.length; i++) alive.add(i); Rational[] r = new Rational[order.length];
        for (int s = 0; s < order.length; s++) { Rational[] cur = new Rational[alive.size()]; for (int i = 0; i < cur.length; i++) cur[i] = l[alive.get(i)]; int pos = alive.indexOf(order[s]);
            r[s] = CCDRBoxFoldGeometry.rankQQuotient(cur, new int[]{pos})[2]; alive.remove(pos); } return r; }
    /**
     * @param fixture null, or {chi0, f_1..f_q, gamma_1..gamma_q} FIXTURE values (gamma_i the rank-one coupling of stage i, f_i its residue) used only for the legality table.
     */
    public static SequentialDirectResult sequentialVersusDirect(Rational[] l, int[] s, Rational[] fixture) {
        int q = s.length; if (q < 2 || q > 4 || q > l.length - 1) throw MathFailure.invalid("sequential/direct: 2 <= q <= min(4, n - 1)");
        Rational dr = CCDRBoxFoldGeometry.rankQQuotient(l, s)[2]; List<int[]> ord = new ArrayList<>(); perms(s.clone(), 0, ord); Rational[][] sr = new Rational[ord.size()][]; boolean prod = true; Set<String> firsts = new HashSet<>();
        boolean[] legal = fixture == null ? null : new boolean[ord.size()];
        if (fixture != null && fixture.length != 1 + 2 * q) throw MathFailure.invalid("fixture {chi0, f_1..f_q, gamma_1..gamma_q}");
        for (int o = 0; o < ord.size(); o++) { sr[o] = stages(l, ord.get(o)); Rational p = Rational.ONE; for (Rational x : sr[o]) p = p.multiply(x); prod &= p.equals(dr); firsts.add(sr[o][0].toString());
            if (legal != null) { Rational chi = fixture[0]; boolean ok = chi.compareTo(Rational.ONE) >= 0; for (int i = 0; i < q - 1; i++) { chi = chi.multiply(Rational.ONE.subtract(fixture[1 + i])).multiply(fixture[1 + q + i]).multiply(sr[o][i]); ok &= chi.compareTo(Rational.ONE) >= 0; } legal[o] = ok; } }
        boolean fin = true; // every order removes the same axis set, so the final regions are the same box (isometric)
        List<String> as = new ArrayList<>(); as.add("couplings gamma and residues f symbolic; residue composition law absent in the source"); if (fixture != null) as.add("legality evaluated on FIXTURE values " + Arrays.toString(fixture));
        boolean inter = firsts.size() > 1;
        String st = "SEQUENTIAL_DIRECT_EQUIVALENCE_UNDERDETERMINED[area ratios telescope exactly (" + prod + ", direct " + dr + "); prod gamma_(k-i,1) = gamma_(k,q) by definition; residue composition (1 - f_(k,q)) vs prod (1 - f_i) UNDERDETERMINED;"
                + " intermediate ratios order-dependent " + inter + (legal != null ? "; fixture legality " + Arrays.toString(legal) : "") + "]";
        return new SequentialDirectResult("fold-direct-vs-sequential", fixture == null ? DerivationProvenance.DERIVED : DerivationProvenance.FIXTURE, st, as, Arrays.asList("Q-3.7.1b", "Q-3.7.2c"), l.clone(), s.clone(), dr, ord.toArray(new int[0][]), sr, prod, inter, fin, legal); }
    /** @param fixture {chi0, f, gamma} per stage applied uniformly (FIXTURE). Folds least extent first; stops when chi < 1 or the dimension reaches the terminal endpoint D = 4. */
    public static AvalancheResult avalanche(int d, Rational[] l, Rational[] fixture) {
        if (d < 5 || d > 11 || l.length != d - 1) throw MathFailure.invalid("avalanche: 5 <= D <= 11 with D - 1 spatial extents"); if (fixture == null || fixture.length != 3) throw MathFailure.invalid("fixture {chi0, f, gamma}");
        List<Integer> alive = new ArrayList<>(); for (int i = 0; i < l.length; i++) alive.add(i); List<Rational> chi = new ArrayList<>(); List<Integer> ord = new ArrayList<>(); Rational c = fixture[0]; chi.add(c); int dim = d;
        while (c.compareTo(Rational.ONE) >= 0 && dim > 4) { int best = 0; for (int i = 1; i < alive.size(); i++) if (l[alive.get(i)].compareTo(l[alive.get(best)]) < 0) best = i;
            Rational[] cur = new Rational[alive.size()]; for (int i = 0; i < cur.length; i++) cur[i] = l[alive.get(i)]; Rational r = CCDRBoxFoldGeometry.rankQQuotient(cur, new int[]{best})[2];
            ord.add(alive.remove(best)); dim--; c = c.multiply(Rational.ONE.subtract(fixture[1])).multiply(fixture[2]).multiply(r); chi.add(c); }
        int qe = ord.size(); List<String> as = new ArrayList<>(); as.add("FIXTURE values chi0, f, gamma = " + Arrays.toString(fixture)); as.add("immediate re-trigger branch tau_retrigger < tau_relax assumed for the chain (timing order UNDERDETERMINED)");
        String st = "AVALANCHE_CONDITIONAL[q_eff = " + qe + " <= D - 4 = " + (d - 4) + " by the source endpoint rule (terminal 5 -> 4, Q-3.7.2c); timing order TIMING_ORDER_UNDERDETERMINED; couplings/residues fixture-only]";
        return new AvalancheResult("fold-avalanche", DerivationProvenance.FIXTURE, st, as, Arrays.asList("Q-3.7.2c"), d, l.clone(), ord.stream().mapToInt(Integer::intValue).toArray(), chi.toArray(new Rational[0]), qe, true, "TIMING_ORDER_UNDERDETERMINED"); }
    /**
     * Session 99 (E28 repair, AD-205): adapter from a fold-cascade-recurrence result (SHORTEST_EXTENT, RETRIGGER_BEFORE_RELAX, constant FIXTURE couplings) to the S97 AvalancheResult type.
     * The cascade is computed by the registered fold-cascade-recurrence operation; this adapter only re-indexes the per-stage axes (indices into the shrinking extent list) to the original
     * axes and copies chi and the event count. The S97 status/assumption text is kept so the JSON (and its hash) is unchanged.
     */
    public static AvalancheResult fromCascade(int d, Rational[] l, Rational[] fixture, StructuralResults.CascadeResult cr) {
        if (cr == null || !cr.valid()) throw MathFailure.invalid("fold-avalanche adapter: a valid typed CascadeResult is required");
        if (!"SHORTEST_EXTENT".equals(cr.s("selection_rule")) || !"RETRIGGER_BEFORE_RELAX".equals(cr.s("timing_branch")) || cr.i("D") != d) throw MathFailure.invalid("fold-avalanche adapter: cascade must use SHORTEST_EXTENT, RETRIGGER_BEFORE_RELAX and the same D");
        List<Integer> alive = new ArrayList<>(); for (int i = 0; i < l.length; i++) alive.add(i); List<Integer> ord = new ArrayList<>(); for (Map<String, Object> st : cr.<Map<String, Object>>list("stages")) ord.add(alive.remove((int) (Integer) st.get("axis")));
        Rational[] chi = cr.rats("chi"); int qe = cr.i("events"); if (ord.size() != qe || chi.length != qe + 1) throw MathFailure.invalid("fold-avalanche adapter: stage/chi mismatch");
        List<String> as = new ArrayList<>(); as.add("FIXTURE values chi0, f, gamma = " + Arrays.toString(fixture)); as.add("immediate re-trigger branch tau_retrigger < tau_relax assumed for the chain (timing order UNDERDETERMINED)");
        String st = "AVALANCHE_CONDITIONAL[q_eff = " + qe + " <= D - 4 = " + (d - 4) + " by the source endpoint rule (terminal 5 -> 4, Q-3.7.2c); timing order TIMING_ORDER_UNDERDETERMINED; couplings/residues fixture-only]";
        return new AvalancheResult("fold-avalanche", DerivationProvenance.FIXTURE, st, as, Arrays.asList("Q-3.7.2c"), d, l.clone(), ord.stream().mapToInt(Integer::intValue).toArray(), chi, qe, true, "TIMING_ORDER_UNDERDETERMINED"); }
    /** Event rank from the typed update operator (typed flow input). */
    public static EventRankResult eventRank(UpdateOperatorResult u) {
        if (!UpdateOperatorResult.isValid(u)) throw MathFailure.invalid("event rank: a valid typed update-operator result is required");
        int n = u.p.length; EventRankResult.Case cf = u.qModeForward == 0 ? EventRankResult.Case.UNDETERMINED : u.qModeForward == 1 ? EventRankResult.Case.CASE_1_RANK_ONE : EventRankResult.Case.CASE_3_HIGHER_RANK_NO_MAP;
        EventRankResult.Case cb = u.qModeBackward == 0 ? EventRankResult.Case.UNDETERMINED : u.qModeBackward == 1 ? EventRankResult.Case.CASE_1_RANK_ONE : EventRankResult.Case.CASE_3_HIGHER_RANK_NO_MAP;
        List<String> as = new ArrayList<>(u.assumptions()); as.add("q_mode counted on the constraint surface of the homogeneous linearisation only");
        String st = "Q_MAX_UNDERDETERMINED[q_mode forward " + u.qModeForward + " / backward " + u.qModeBackward + " (time orientation not fixed); mode-to-fold map absent (spectrum direction-blind); tau TAU_UNDERDETERMINED;"
                + " q_eff <= D - 4 by the source endpoint rule; the source defines each k -> k-1 step as removing one direction (Q-3.7.1b: declaration, not dynamics); Case 2 non-generic (transversal ties)]";
        return new EventRankResult("fold-event-rank", DerivationProvenance.SOURCE_CONDITIONAL, st, as, Arrays.asList("Q-3.7.1b", "Q-3.7.2c"), n, u.qModeForward, u.qModeBackward, n + 1 - 4, cf, cb); }
}
