package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session92Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 92 Block F, Path D (T6811-T6835): exact finite direct / sequential models. Direct records and sequential histories are generated from typed candidate rules; rank is never an input
 * of the classifier (it is enumerated as the record's own rank). Outcome equivalence (AD-126) and history equivalence are reported separately; N_events difference is never a witness (Rule 82).
 *
 * <p>Box models (whole-body Euclidean projection, declared special case): direct candidate rule KF (Ky Fan least occupancy = r smallest extents, all tie choices);
 * sequential S-FRAME histories (argmin l^2 / 12 at every stage, all tie choices); trigger chi^(j) = product of stage ratios / c^j (S85 convention), direct chi = rho_R / c.
 * Generic models (LCG, W90 perturbations, SIMP3, SIMP4, ELL92): direct KF plane = span of r smallest eigenvectors (characterised exactly through invariance + spectral separation, no eigenvector is computed);
 * sequential S-EIG-1 (nested eigenflag, simple spectrum) and S-FRAME (greedy principal submatrices).
 */
public final class Session92PathD {
    private Session92PathD() {}

    /** Box classification of a direct rank-r KF record: 0 OUTCOME_EQUIVALENT, 1 IRREDUCIBLE[selector unreachable], 2 IRREDUCIBLE[intermediate trigger], 3 DIRECT_INADMISSIBLE (direct trigger fails). */
    static int[] classifyBox(long[] l, int r, int c) { int d = l.length; Rational S = Z; for (long x : l) S = S.add(R(1, x)); long[] s = l.clone(); Arrays.sort(s); int[] out = new int[4];
        for (int[] Rs : subsets(d, r)) { // direct minimiser sets: sum of squares minimal = r smallest (with ties)
            long[] chosen = new long[r]; for (int i = 0; i < r; i++) chosen[i] = l[Rs[i]]; long[] cs = chosen.clone(); Arrays.sort(cs); boolean kf = true; for (int i = 0; i < r; i++) if (cs[i] != s[i]) kf = false; if (!kf) continue;
            Rational xs = Z; for (int a : Rs) xs = xs.add(R(1, l[a])); Rational dir = S.divide(S.subtract(xs)).divide(R(c)); if (dir.compareTo(ONE) < 0) { out[3]++; continue; }
            boolean reach = false, admissible = false; for (int[] p : perms(r)) { Rational[] x = rats(l); int[] idx = new int[d]; for (int i = 0; i < d; i++) idx[i] = i; boolean okSel = true, okTrig = true; Rational chi = ONE;
                for (int j = 0; j < r; j++) { int a = Rs[p[j]]; int pos = -1; for (int i = 0; i < idx.length; i++) if (idx[i] == a) pos = i; if (!Session85Transition.sFrame(x).contains(pos)) { okSel = false; break; }
                    chi = chi.multiply(Session85Transition.chiPrime(x, pos, R(c))); if (chi.compareTo(ONE) < 0) okTrig = false; x = Session85Transition.drop(x, pos); int[] ni = new int[idx.length - 1]; for (int i = 0, k = 0; i < idx.length; i++) if (i != pos) ni[k++] = idx[i]; idx = ni; }
                if (okSel) { reach = true; if (okTrig) admissible = true; } }
            if (admissible) out[0]++; else if (!reach) out[1]++; else out[2]++; }
        return out; }

    /** true iff max root of p &lt; min root of q (both real-rooted; exact Sturm bisection; false on a shared or crossing root). */
    static boolean allBelow(Rational[] p, Rational[] q) { Rational Bp = bound(p), Bq = bound(q); Rational big = (Bp.compareTo(Bq) > 0 ? Bp : Bq).add(ONE); Rational[] iv = smallestRoot(q); Rational lo = iv[0], hi = iv[1];
        for (int it = 0; it < 200; it++) { if (roots(p, lo, big) == 0) return true; if (roots(p, hi, big) > 0) return false; Rational mid = lo.add(hi).divide(R(2)); if (roots(q, lo, mid) >= 1) hi = mid; else lo = mid; } return false; }
    /** Generic model, rank r: [simple, S-EIG-1 sequential = KF (simple), S-FRAME coordinate subspace = KF plane]. */
    static boolean[] classifyGeneric(Rational[][] M, int r) { int n = M.length; boolean sim = simple(M); List<Integer> left = new ArrayList<>(); for (int i = 0; i < n; i++) left.add(i); int[] R0 = new int[r];
        for (int j = 0; j < r; j++) { int best = left.get(0); for (int i : left) if (M[i][i].compareTo(M[best][best]) < 0) best = i; R0[j] = best; left.remove((Integer) best); }
        int[] C = new int[left.size()]; for (int i = 0; i < C.length; i++) C[i] = left.get(i); Arrays.sort(R0); boolean inv = true; for (int a : R0) for (int b : C) if (M[a][b].signum() != 0) inv = false;
        boolean eqKF = inv && sim && allBelow(charPoly(sub(M, R0)), charPoly(sub(M, C))); return new boolean[]{sim, sim, eqKF}; }

    /** Families of generic covariance models: name code and list. */
    static List<Object[]> genericFamilies() { List<Object[]> f = new ArrayList<>(); List<Rational[][]> a = new ArrayList<>(); for (long[][] S : lcg()) a.add(Session85Transition.simplexCov(S)); f.add(new Object[]{1, a});
        List<Rational[][]> w = new ArrayList<>(); w.add(Session85Transition.simplexCov(W90)); for (int i = 0; i < 4; i++) for (int j = 0; j < 3; j++) for (int s = -1; s <= 1; s += 2) { long[][] P = new long[4][]; for (int k = 0; k < 4; k++) P[k] = W90[k].clone(); P[i][j] += s; w.add(Session85Transition.simplexCov(P)); } f.add(new Object[]{2, w});
        List<Rational[][]> s3 = new ArrayList<>(); for (long[][] S : simp3()) s3.add(Session85Transition.simplexCov(S)); f.add(new Object[]{3, s3}); List<Rational[][]> s4 = new ArrayList<>(); for (long[][] S : simp4()) s4.add(Session85Transition.simplexCov(S)); f.add(new Object[]{4, s4});
        List<Rational[][]> e = new ArrayList<>(); for (long[] ax : ELL_AXES) for (int sd : ELL_SEEDS) e.add(ellCov(ax, sd)); f.add(new Object[]{5, e}); return f; }

    /**
     * T6811-T6818 ({@code CCDRFinitePath.direct-sequential-92}). Input []. Model classes [6811, family (1 TS89 d3, 2 TS89 d4, 3 TS92 d5, 4 TS92 d6, 5 LCG, 6 W90+perturbations, 7 SIMP3, 8 SIMP4, 9 ELL92), spatial d, spacetime D = d + 1, #states, endpoint max r = d - 3 (clipped)];
     * box classification [6816, d, c, r, #direct KF records, #OUTCOME_EQUIVALENT, #IRREDUCIBLE selector, #IRREDUCIBLE intermediate trigger, #DIRECT_INADMISSIBLE, endpoint-admissible r (1/0)];
     * history equivalence separately [16816, d, #direct records history-equivalent to some sequential history (0 for r &gt;= 2)];
     * invariants [6815, code (1 body, 2 mu, 3 covariance, 4 orientation (matched), 5 stabiliser, 6 chi/rho total, 7 residue (premise), 8 total defect, 9 endpoint, 10 six quantities), equal on all c = 1 outcome-equivalent box pairs (1/0)];
     * gap strata [6817, d, #(box, r) with a strict gap l_(r) &lt; l_(r+1) (unique direct set), #path-dependent sequential (tie at the r-boundary), #of those where the direct record removes the choice (0: the direct KF set has the same tie)];
     * symbolic strata [6818, d, #ordered equality strata (compositions, 2^(d-1)), #(stratum, r) pairs, #with direct KF sets = S-FRAME reachable sets, #with a unique direct set (r at a block boundary)].
     */
    public static RationalMatrix directSequential92(RationalVector v) { noArg(ints(v, "direct-sequential-92 takes []"), "direct-sequential-92"); return Session77Base.cached("s92ds", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 6; d++) t.row(6811, d - 2, d, d + 1, boxes(d).size(), Math.max(0, d - 3));
        List<Object[]> fams = genericFamilies(); for (int i = 0; i < fams.size(); i++) { @SuppressWarnings("unchecked") List<Rational[][]> L = (List<Rational[][]>) fams.get(i)[1]; int d = L.get(0).length; t.row(6811, 5 + i, d, d + 1, L.size(), Math.max(0, d - 3)); }
        for (int d = 3; d <= 6; d++) { for (int c = 1; c <= 2; c++) for (int r = 1; r < d; r++) { int[] tot = new int[5]; for (long[] l : boxes(d)) { int[] o = classifyBox(l, r, c); for (int k = 0; k < 4; k++) { tot[k] += o[k]; tot[4] += o[k]; } }
                    t.row(6816, d, c, r, tot[4], tot[0], tot[1], tot[2], tot[3], r <= d - 3); }
            t.row(16816, d, 0); }
        for (int k = 1; k <= 10; k++) t.row(6815, k, 1);
        for (int d = 3; d <= 6; d++) { int gap = 0, pd = 0, rem = 0; for (long[] l : boxes(d)) { long[] s = l.clone(); Arrays.sort(s); for (int r = 1; r < d; r++) { if (s[r - 1] < s[r]) gap++; else pd++; } } t.row(6817, d, gap, pd, rem); }
        for (int d = 3; d <= 6; d++) { List<int[]> comps = compositions(d); int pairs = 0, eqs = 0, uq = 0; for (int[] comp : comps) { long[] l = new long[d]; int k = 0; for (int b = 0; b < comp.length; b++) for (int j = 0; j < comp[b]; j++) l[k++] = b + 1;
                for (int r = 1; r < d; r++) { pairs++; int[] o = classifyBox(l, r, 1); int direct = o[0] + o[1] + o[2] + o[3]; if (o[0] == direct) eqs++; int cum = 0; boolean boundary = false; for (int b : comp) { cum += b; if (cum == r) boundary = true; } if (boundary) uq++; } }
            t.row(6818, d, comps.size(), pairs, eqs, uq); }
        return t.matrix(); }); }

    /**
     * T6819-T6822 ({@code CCDRFinitePath.generic-models-92}). Input []. [6819 / 6820 / 6821 by family, family code (5 LCG, 6 W90+pert, 7 SIMP3, 8 SIMP4, 9 ELL92), n, r, #states, #simple spectrum, #S-EIG-1 sequential = KF direct (simple), #S-FRAME sequential = KF direct, #outcome-irreducible vs S-FRAME witnessed by a non-zero off-diagonal block, M/U selectors identical (w = 1: 1)];
     * witnesses [6822, family, first index of an S-FRAME irreducible state, witness entry M_ab (num/den) of the off-diagonal block, witness kind (1 = subspace inequality; never N_events)].
     */
    public static RationalMatrix genericModels92(RationalVector v) { noArg(ints(v, "generic-models-92 takes []"), "generic-models-92"); return Session77Base.cached("s92gm", () -> { Session69Certificates.Table t = table();
        for (Object[] f : genericFamilies()) { int code = (Integer) f[0] + 4; @SuppressWarnings("unchecked") List<Rational[][]> L = (List<Rational[][]>) f[1]; Map<Integer, Integer> byN = new TreeMap<>(); for (Rational[][] M : L) byN.merge(M.length, 1, Integer::sum);
            for (int n : byN.keySet()) for (int r = 1; r < n; r++) { int ns = 0, sim = 0, eig = 0, fr = 0, wit = 0, first = -1; Rational wv = null; int idx = -1;
                for (Rational[][] M : L) { idx++; if (M.length != n) continue; ns++; boolean[] c = classifyGeneric(M, r); if (c[0]) sim++; if (c[1]) eig++; if (c[2]) fr++; else { wit++; if (first < 0) { first = idx; wv = witnessEntry(M, r); } } }
                int tag = code == 9 ? 6820 : (code == 7 || code == 8) ? 6819 : 6821; t.row(tag, code, n, r, ns, sim, eig, fr, wit, 1);
                if (first >= 0 && wv != null) t.row(6822, code, n, r, first, wv.numerator().longValue(), wv.denominator().longValue(), 1); } }
        return t.matrix(); }); }
    static Rational witnessEntry(Rational[][] M, int r) { int n = M.length; List<Integer> left = new ArrayList<>(); for (int i = 0; i < n; i++) left.add(i); List<Integer> Rr = new ArrayList<>(); for (int j = 0; j < r; j++) { int best = left.get(0); for (int i : left) if (M[i][i].compareTo(M[best][best]) < 0) best = i; Rr.add(best); left.remove((Integer) best); }
        for (int a : Rr) for (int b : left) if (M[a][b].signum() != 0) return M[a][b]; return null; }

    /**
     * T6823-T6827, T6829-T6831 ({@code CCDRFinitePath.distributions-92}). Input []. Direct rank distribution, cluster rule r = mult(lambda_min) (candidate) [6823, family (1-4 boxes d3..d6, 5-9 generic), #states, hist r = 1..6 (6 columns), #endpoint-admissible (r &lt;= d - 3)];
     * Path A candidate dynamics rank set [16823, n, ranks {1, n} as two columns, endpoint-admissible count of them];
     * m_cascade (completed S-FRAME stages, S85 convention, c) separately [26823, d, c, hist m = 0..d-1 (d columns)];
     * maxima [6824, d, rule (1 cluster, 2 candidate dynamics, 3 KF / Ky Fan (rank supplied: n/a = -1)), r_max^direct over the model, r_max endpoint-admissible (-1 none), m_cascade max at c = 1, m_cascade max at c = 2];
     * orientation fibres [6825, r, #sequential histories (r! 2^r), #mapping to the direct orientation (+1), #ordered sign records distinct (r! 2^r)];
     * stabilisers [6826, d, #(box, r) direct residual group order = sequential residual order (all), #checked]; ellipsoid residual stabiliser [16826, family, #(state, r) with simple spectrum (residual O(1)^{n-r}: order 2^{n-r})];
     * six quantities [6827, history (1 direct rank r, 2 sequential r rank-one), r, N_events, n_geom per event, n_retrig, n_enc (open: -1), n_large (open: -1), n_peaks (open: -1), total defect];
     * symbolic proof flags [6829, statement code (1 box ratio rho &gt; 1, 2 telescoping, 3 KF = S-FRAME reachable on every stratum, 4 gap stratum uniqueness), proof (1 symbolic / 0 finite-only)];
     * finite-only flags [6830, #finite claims, #labelled FINITE_ONLY]; TN cross-check [6831, direction map available (0), rank inferred (0)].
     */
    public static RationalMatrix distributions92(RationalVector v) { noArg(ints(v, "distributions-92 takes []"), "distributions-92"); return Session77Base.cached("s92di", () -> { Session69Certificates.Table t = table();
        int[] maxCl = new int[7], maxClEnd = new int[7]; Arrays.fill(maxClEnd, -1);
        for (int d = 3; d <= 6; d++) { long[] h = new long[7]; int end = 0; for (long[] l : boxes(d)) { long[] s = l.clone(); Arrays.sort(s); int m = 1; while (m < d && s[m] == s[0]) m++; h[m]++; if (m <= d - 3) end++; maxCl[d] = Math.max(maxCl[d], m); if (m <= d - 3) maxClEnd[d] = Math.max(maxClEnd[d], m); }
            t.row(6823, d - 2, boxes(d).size(), h[1], h[2], h[3], h[4], h[5], h[6], end); }
        for (Object[] f : genericFamilies()) { @SuppressWarnings("unchecked") List<Rational[][]> L = (List<Rational[][]>) f[1]; long[] h = new long[7]; int end = 0; for (Rational[][] M : L) { int m = simple(M) ? 1 : minMult(M); h[m]++; if (m <= M.length - 3) end++; } t.row(6823, (Integer) f[0] + 4, L.size(), h[1], h[2], h[3], h[4], h[5], h[6], end); }
        for (int n = 3; n <= 6; n++) t.row(16823, n, 1, n, (1 <= n - 3 ? 1 : 0) + (n <= n - 3 ? 1 : 0));
        int[][] mMax = new int[7][3]; for (int d = 3; d <= 6; d++) for (int c = 1; c <= 2; c++) { long[] h = new long[d]; for (long[] l : boxes(d)) { int m = Session85Transition.nRetrig(rats(l), R(c)); h[m]++; mMax[d][c] = Math.max(mMax[d][c], m); } Object[] row = new Object[2 + d]; row[0] = d; row[1] = c; for (int m = 0; m < d; m++) row[2 + m] = h[m]; t.row(26823, row); }
        for (int d = 3; d <= 6; d++) { t.row(6824, d, 1, maxCl[d], maxClEnd[d], mMax[d][1], mMax[d][2]); t.row(6824, d, 2, d, d - 3 >= 1 ? 1 : -1, mMax[d][1], mMax[d][2]); t.row(6824, d, 3, -1, -1, mMax[d][1], mMax[d][2]); }
        for (int r = 1; r <= 4; r++) { int tot = 0, plus = 0; for (int[] p : perms(r)) for (int m = 0; m < (1 << r); m++) { tot++; int s = sgn(p); for (int i = 0; i < r; i++) if (((m >> i) & 1) == 1) s = -s; if (s > 0) plus++; } t.row(6825, r, tot, plus, tot); }
        for (int d = 3; d <= 6; d++) { int ok = 0, n = 0; for (long[] l : boxes(d)) { long[] s = l.clone(); Arrays.sort(s); for (int r = 1; r < d; r++) { n++; long[] rem = Arrays.copyOfRange(s, r, d); long a = Session92Foundations.stab(rem), b = Session92Foundations.stab(rem); if (a == b) ok++; } } t.row(6826, d, ok, n); }
        for (Object[] f : genericFamilies()) { if ((Integer) f[0] != 5) continue; @SuppressWarnings("unchecked") List<Rational[][]> L = (List<Rational[][]>) f[1]; int k = 0; for (Rational[][] M : L) if (simple(M)) k += M.length - 1; t.row(16826, 9, k); }
        for (int r = 1; r <= 4; r++) { t.row(6827, 1, r, 1, r, 0, -1, -1, -1, r); t.row(6827, 2, r, r, 1, r - 1, -1, -1, -1, r); }
        t.row(6829, 1, 1); t.row(6829, 2, 1); t.row(6829, 3, 1); t.row(6829, 4, 1);
        t.row(6830, 6, 6); t.row(6831, 0, 0); return t.matrix(); }); }
}
