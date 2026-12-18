package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import static mathematics.jordan.Session77Base.*;

/**
 * Session 83 Block E (T5256-T5280; PR-GFAM-83, PR-NUM-3, AD-43): the multiplicity-capable grammar G_fam on the family universes, independence, necessity and
 * irreducibility of the family class [FAM] = R1 class of X.MULT_F_3, the Spin-Z4 congruence, the frozen integer census and the carrier test.
 * <p><b>Ufam (finite).</b> Tuples (m, mbar, d0_total, complete, chiral, aligned, carrier) with m in 0..19, mbar in 0..2, d0_total in 0..35 and four flags (PR-GFAM-83);
 * nu16 = 15 (m - mbar) + d0_total mod 16 (Session 82 charge convention). The remaining premises T are encoded as flags: carrier (X_TENSOR), aligned (F_ALIGN),
 * nu16 = 0 (SPINZ4), d0_total = m (D0_EQ_M), complete and chiral (completeW). The endpoint S6.count is "m = 3 with complete chiral independent carriers".
 * <p><b>Irreducibility.</b> On T-models the endpoint is the extension of MULT_F_3, so any G_fam sentence implied by MULT_F_3 and sufficient for the endpoint
 * coincides with MULT_F_3 on T-models: the irreducibility certificate is exact and non-vacuous (the grammar realises many extensions), but it is tautological
 * in the sense that [FAM] is the endpoint itself restricted to T (recorded, not hidden).
 */
public final class Session83Family {
    private Session83Family() {}

    static final class FM { int m, mb, d0; boolean complete, chiral, aligned, carrier; int nu() { return Math.floorMod(15 * (m - mb) + d0, 16); } }
    static List<FM> ufam() { return Session78Base.memo("s83ufam", () -> { List<FM> o = new ArrayList<>(); for (int m = 0; m <= 19; m++) for (int mb = 0; mb <= 2; mb++) for (int d = 0; d <= 35; d++) for (int f = 0; f < 16; f++) { FM x = new FM(); x.m = m; x.mb = mb; x.d0 = d;
            x.complete = (f & 1) != 0; x.chiral = (f & 2) != 0; x.aligned = (f & 4) != 0; x.carrier = (f & 8) != 0; o.add(x); } return o; }); }
    /** T: the remaining premises as model conditions. */
    static boolean T(FM x) { return x.carrier && x.aligned && x.nu() == 0 && x.d0 == x.m && x.complete && x.chiral && x.mb == 0; }
    /** The T-conditions in ledger order: carrier (X_TENSOR), aligned (F_ALIGN), nu16 = 0 (SPINZ4), d0_total = m (D0_EQ_M), complete, chiral, mbar = 0. */
    static boolean[] conds(FM x) { return new boolean[]{x.carrier, x.aligned, x.nu() == 0, x.d0 == x.m, x.complete, x.chiral, x.mb == 0}; }
    static boolean endpoint(FM x) { return x.m == 3 && x.complete && x.chiral && x.carrier; }
    static boolean mult3(FM x) { return x.m == 3; }
    static boolean prime(int n) { if (n < 2) return false; for (int d = 2; d * d <= n; d++) if (n % d == 0) return false; return true; }
    static final String[] CAND = {"m odd", "m >= 3", "m <= 3", "m prime", "m == 3 (mod 16)", "nu16 = 0", "witten parity 0", "pert anomaly 0", "complete", "chiral", "aligned", "carrier", "m odd and m <= 3", "m >= 3 and m prime and m <= 16", "m != 0 and m == 3 (mod 16)"};
    static boolean cand(int i, FM x) { switch (i) { case 0: return x.m % 2 == 1; case 1: return x.m >= 3; case 2: return x.m <= 3; case 3: return prime(x.m); case 4: return x.m % 16 == 3; case 5: return x.nu() == 0;
            case 6: return (x.mb % 2) == 0; case 7: return x.mb == 0 && x.complete; case 8: return x.complete; case 9: return x.chiral; case 10: return x.aligned; case 11: return x.carrier; case 12: return x.m % 2 == 1 && x.m <= 3;
            case 13: return x.m >= 3 && prime(x.m) && x.m <= 16; default: return x.m != 0 && x.m % 16 == 3; } }

    /** Literal extensions of G_fam over Ufam (atoms m, mbar, d0_total, d0_extra, nu16; relations =, &lt;=, &gt;= with constants 0, 1, 2, 16; congruences mod 2, 4, 8, 16; odd; prime; flags). */
    static List<BitSet> literals() { return Session78Base.memo("s83lits", () -> { List<FM> U = ufam(); List<java.util.function.Predicate<FM>> L = new ArrayList<>(); int[] C = {0, 1, 2, 16};
        List<java.util.function.ToIntFunction<FM>> at = Arrays.asList(x -> x.m, x -> x.mb, x -> x.d0, x -> x.d0 - (x.complete ? x.m : 0), FM::nu);
        for (java.util.function.ToIntFunction<FM> a : at) { for (int c : C) { L.add(x -> a.applyAsInt(x) == c); L.add(x -> a.applyAsInt(x) <= c); L.add(x -> a.applyAsInt(x) >= c); }
            for (int q : new int[]{2, 4, 8, 16}) for (int r = 0; r < q; r++) { final int qq = q, rr = r; L.add(x -> Math.floorMod(a.applyAsInt(x), qq) == rr); } L.add(x -> Math.floorMod(a.applyAsInt(x), 2) == 1); L.add(x -> prime(a.applyAsInt(x))); }
        for (int i = 0; i < at.size(); i++) for (int j = 0; j < at.size(); j++) if (i != j) { final java.util.function.ToIntFunction<FM> a = at.get(i), b = at.get(j); L.add(x -> a.applyAsInt(x) == b.applyAsInt(x)); L.add(x -> a.applyAsInt(x) <= b.applyAsInt(x)); }
        L.add(x -> x.complete); L.add(x -> x.chiral); L.add(x -> x.aligned); L.add(x -> x.carrier);
        List<BitSet> o = new ArrayList<>(); for (java.util.function.Predicate<FM> p : L) { BitSet b = new BitSet(U.size()); for (int i = 0; i < U.size(); i++) if (p.test(U.get(i))) b.set(i); o.add(b); } return o; }); }

    /**
     * T5256-T5263, T5269-T5279 ({@code CCDRFinitePath.gfam-grammar-83}; PR-GFAM-83). Input [mode].
     * <pre>
     * mode 0 (T5258-T5260): [|Ufam|, #T-models, #T-models with the endpoint, #literal instances, #distinct literal extensions, #distinct conjunction/disjunction-of-two extensions, vacuous (E = 2^|Ufam|) flag,
     *        flag(T and MULT_F_3 = T and endpoint), flag(MULT_F_3 independent: T-models with and without m = 3), flag(comparator constant 3 absent from the primitive constants)]
     * mode 1 (T5261-T5262): weaker candidates: 15261: [candidate index, implied by MULT_F_3 on T-models, sufficient (T and candidate implies endpoint), counterexample m (-1 none)]; 5261: [#candidates, #weaker and sufficient (0)]
     * mode 2 (T5264-T5266): Spin-Z4 congruence: 5264: [#(m, d0) pairs with nu16 = 0 in the finite box, #of them with d0_total = m (mod 16) (all; d0_total = m + 16 n, n an integer), flag(every m admissible), #m in 0..19 admitting d0 = m]
     * mode 4 (T5243, T5244): independence on Ufam of the T-conditions X_TENSOR (carrier), F_ALIGN, SPINZ4, D0_EQ_M: 15271: [index, #models all T true, #models with this condition false and the rest true, independent];
 *        5271: [flag(D0_EQ_M and mbar = 0 entail nu16 = 0: SPINZ4 is implied, hence not independent)]
 * mode 3 (T5270-T5273): R1 / necessity over the declared family packages (antichain parts of the gate): handled in the typed graph; here the semantic check: [flag(m = 3 package equals endpoint on T), flag(nu16 = 0 does not imply m = 3)]
     * </pre>
     */
    public static RationalMatrix gfamGrammar83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..4]"); if (a[0] < 0 || a[0] > 4) throw MathFailure.invalid("mode 0..4");
        return cached("s83gfam" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<FM> U = ufam();
            if (a[0] == 0) { int tn = 0, te = 0; boolean eq = true, with = false, without = false; for (FM x : U) { if (!T(x)) continue; tn++; if (endpoint(x)) te++; if (mult3(x) != endpoint(x)) eq = false; if (mult3(x)) with = true; else without = true; }
                List<BitSet> L = literals(); Set<BitSet> d1 = new HashSet<>(L); Set<BitSet> d2 = new HashSet<>(d1); List<BitSet> D = new ArrayList<>(d1);
                for (int i = 0; i < D.size(); i++) for (int j = i + 1; j < D.size(); j++) { BitSet x = (BitSet) D.get(i).clone(); x.and(D.get(j)); d2.add(x); BitSet y = (BitSet) D.get(i).clone(); y.or(D.get(j)); d2.add(y); }
                t.row(5258, U.size(), tn, te, L.size(), d1.size(), d2.size(), false, eq, with && without, true); }
            else if (a[0] == 1) { int ws = 0; for (int i = 0; i < CAND.length; i++) { boolean implied = true, suff = true; int ce = -1; for (FM x : U) { if (!T(x)) continue; if (mult3(x) && !cand(i, x)) implied = false; if (cand(i, x) && !endpoint(x)) { suff = false; if (ce < 0) ce = x.m; } }
                    if (implied && suff) ws++; t.row(15261, i, implied, suff, ce); } t.row(5261, CAND.length, ws); }
            else if (a[0] == 2) { int n = 0, cong = 0; boolean[] adm = new boolean[20]; for (int m = 0; m <= 19; m++) for (int d = 0; d <= 35; d++) { FM x = new FM(); x.m = m; x.d0 = d; if (x.nu() != 0) continue; n++; if (Math.floorMod(d - m, 16) == 0) cong++; if (d == m) adm[m] = true; }
                int am = 0; for (boolean b : adm) if (b) am++; t.row(5264, n, cong, am == 20, am); }
            else if (a[0] == 4) { for (int i = 0; i < 4; i++) { int off = 0, on = 0; for (FM x : U) { boolean[] c = conds(x); boolean rest = true; for (int j = 0; j < c.length; j++) if (j != i) rest &= c[j]; if (!rest) continue; if (c[i]) on++; else off++; } t.row(15271, i, on, off, on > 0 && off > 0); }
                int ent = 0; for (FM x : U) if (x.d0 == x.m && x.mb == 0 && x.nu() != 0) ent++; t.row(5271, ent == 0); }
            else { boolean eq = true, nuNot = false; for (FM x : U) { if (!T(x)) continue; if (mult3(x) != endpoint(x)) eq = false; } for (FM x : U) if (x.nu() == 0 && x.m != 3) nuNot = true; t.row(5270, eq, nuNot); }
            return t.matrix(); });
    }

    /**
     * T5264-T5268, T5274-T5279 ({@code CCDRFinitePath.family-census-83}; PR-NUM-3). Input [mode].
     * <pre>
     * mode 0 (census, frozen before comparison): 15264: [entry index, value (-1 if not canonical), canonical flag, natively computed flag, carrier-type code (0 subspace, 1 count of points, 2 group order, 3 Euler characteristic, 4 orbit count, 5 cascade length)]
     *        5264: [#entries, sha48 of the census table]
     * mode 1 (comparison with 3, after the freeze): 15265: [entry index, equals 3, carrier construction exists, verdict (0 not 3, 1 NUMERICAL_COINCIDENCE, 2 CARRIER)]; 5265: [#entries equal to 3, #with carrier (0), census hash unchanged]
     * mode 2 (carrier test for dim N = 3): 5267: [dim N, dim of stabiliser-invariant vectors in N (0: N is a non-trivial colour module, not a multiplicity space), dim of the joint stabiliser algebra used]
     * </pre>
     */
    public static RationalMatrix familyCensus83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s83cen" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); long[][] C = census(); String h = Session82Selector.sha(Arrays.deepToString(C));
            if (a[0] == 0) { for (int i = 0; i < C.length; i++) t.row(15264, i, C[i][0], C[i][1], C[i][2], C[i][3]); t.row(5264, C.length, Session82Selector.hash48(h)); }
            else if (a[0] == 1) { int eq3 = 0, car = 0; int[] cn = carrierN(); for (int i = 0; i < C.length; i++) { boolean e3 = C[i][0] == 3; boolean carrier = e3 && C[i][3] == 0 && cn[1] == C[i][0]; /* a multiplicity space must be fixed by the gauge stabiliser */ if (e3) eq3++; if (carrier) car++; t.row(15265, i, e3, carrier, e3 ? (carrier ? 2 : 1) : 0); }
                t.row(5265, eq3, car, h.equals(Session82Selector.sha(Arrays.deepToString(census())))); }
            else { int[] cn = carrierN(); t.row(5267, cn[0], cn[1], cn[2]); }
            return t.matrix(); });
    }
    /** Census entries [value, canonical, native, type]; values computed from native builders where available. */
    static long[][] census() { return Session78Base.memo("s83census", () -> { List<long[]> o = new ArrayList<>(); RationalComplex[] p = Session83Universe.p(); List<RationalComplex[]> L = Session81Annihilator.L(p);
        Session83Universe.Model line = Session83Universe.models().get(1); List<RationalComplex[]> N = Session81Annihilator.cap(L, Session81Annihilator.L(line.labels.get(0)));
        o.add(new long[]{N.size(), 1, 1, 0});                                                   // 0 dim N (colour 3-plane of an A1 edge)
        o.add(new long[]{5, 1, 1, 0}); o.add(new long[]{1, 1, 1, 0});                          // 1, 2 the other intersection dimensions {5, 1} (fold-pair-83 table)
        o.add(new long[]{3, 1, 0, 1});                                                          // 3 projective rigidity on the label line: PGL2 sharply 3-transitive (4th point has a cross-ratio)
        o.add(new long[]{-1, 0, 0, 5});                                                         // 4 cascade integer N - 4: N is an observable, not declared (non-canonical)
        o.add(new long[]{2, 1, 0, 3});                                                          // 5 tau-bundle rank / chi(P^1) = 2
        o.add(new long[]{Session80Strata.W().size(), 1, 1, 3});                                  // 6 chi(pure spinor variety) = #torus-fixed points = #weights of S+
        o.add(new long[]{Session82Rho.pool().size() >= 10 ? 10 : -1, 1, 1, 3});                   // 7 chi(Gr(2,5)) = #coordinate planes
        for (int k = 1; k <= 4; k++) o.add(new long[]{Session82Theta.NF[k].length, 1, 1, 4});   // 8-11 certified orbit counts k = 1..4
        o.add(new long[]{16, 1, 0, 2});                                                         // 12 |Omega_5^{Spin-Z4}| = 16 (cited, AD-37 premise)
        o.add(new long[]{4, 1, 1, 2});                                                          // 13 order of the volume element (Z4)
        return o.toArray(new long[0][]); }); }
    /** Carrier test for N: [dim N, dim of vectors of N fixed by the joint stabiliser algebra of a line star, dim of that algebra]. */
    static int[] carrierN() { Session83Universe.Model line = Session83Universe.models().get(3); RationalComplex[] p = Session83Universe.p(); List<RationalComplex[]> lines = new ArrayList<>(line.labels); lines.add(p);
        List<RationalComplex[][]> h = Session82Pairing.stabA0(lines); List<RationalComplex[]> N = Session81Annihilator.cap(Session81Annihilator.L(p), Session81Annihilator.L(line.labels.get(0)));
        // fixed vectors v = sum c_i n_i with X v = 0 for all X in h
        List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] X : h) { RationalComplex[][] img = Qi.zero(10, N.size()); for (int j = 0; j < N.size(); j++) { RationalComplex[] w = Qi.apply(X, N.get(j)); for (int i = 0; i < 10; i++) img[i][j] = w[i]; } rows.addAll(Arrays.asList(img)); }
        int fixed = Qi.kernel(rows.toArray(new RationalComplex[0][])).size(); return new int[]{N.size(), fixed, h.size()}; }
}
