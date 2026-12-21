package mathematics.topology;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.EquivariantBifurcationTheory;
import mathematics.linear.EquivariantOperatorFamily;
import mathematics.linear.ExactMatrices;
import mathematics.linear.FiniteGroup;
import mathematics.numbers.Rational;
import mathematics.topology.StructuralResults.*;

import java.math.BigInteger;
import java.util.*;

/**
 * Concrete builder for the compactification-rank theorem (Session 98, section 3.1, T7751-T7765). Vacuum Kasner geometry in n spatial dimensions: constraints sum p = 1 and sum p^2 = 1.
 * R1 shrink-rank bounds (proof + exhaustive rational checks), R2 ADM perturbation operator derived from the Einstein vacuum equations (erratum E22 against the S97 placeholder), R3
 * q_fold = 1 as HARD_CORE (never derived), R4 avalanche bound q_eff <= D - 4 from the source endpoint rule; identification lemmas are reported NOT_IDENTIFIED with counterexamples.
 */
public final class CompactificationRankTheory {
    private CompactificationRankTheory() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE;
    static Rational r(long a) { return Rational.of(a); } static Rational r(long a, long b) { return Rational.of(a, b); }
    static List<String> L(String... s) { return Arrays.asList(s); }

    // ------------------------------------------------------------------------------------------------ Kasner constraint helpers
    public static boolean onKasner(Rational[] p) { Rational s = ZERO, s2 = ZERO; for (Rational x : p) { s = s.add(x); s2 = s2.add(x.multiply(x)); } return s.equals(ONE) && s2.equals(ONE); }
    public static boolean trivial(Rational[] p) { int ones = 0, zeros = 0; for (Rational x : p) if (x.equals(ONE)) ones++; else if (x.signum() == 0) zeros++; return ones == 1 && zeros == p.length - 1; }
    static int[] signs(Rational[] p) { int pos = 0, neg = 0, zero = 0; for (Rational x : p) if (x.signum() > 0) pos++; else if (x.signum() < 0) neg++; else zero++; return new int[]{pos, neg, zero}; }
    /** W1 = (-(n-2)/n, 2/n, ..., 2/n) (one negative, n-1 positive) and W2 (n-2 negative entries equal, two positive equal) built as rational witnesses when they exist. */
    static Rational[] w1(int n) { Rational[] p = new Rational[n]; p[0] = r(-(n - 2), n); for (int i = 1; i < n; i++) p[i] = r(2, n); return p; }
    /** Witness with two positive and n - 2 negative entries: stereographic point from e1 with w = (1, 1 - n/2 ... ) search (exact; returns null if none in the box). */
    static Rational[] w2(int n) { for (int B = 1; B <= 4; B++) { Rational[] best = null; for (int[] w : boxes(n, B)) { Rational[] p = stereo(w); if (p == null || trivial(p)) continue; int[] s = signs(p); if (s[0] == 2 && s[1] == n - 2) { best = p; break; } } if (best != null) return best; } return null; }
    static Rational[] stereo(int[] w) { int n = w.length; long w1 = w[0], nn = 0; for (int x : w) nn += (long) x * x; if (nn == 0 || w1 == 0) return null; Rational t = r(-2 * w1, nn); Rational[] p = new Rational[n]; for (int i = 0; i < n; i++) p[i] = t.multiply(r(w[i])).add(i == 0 ? ONE : ZERO); return p; }
    static List<int[]> boxes(int n, int B) { List<int[]> o = new ArrayList<>(); int[] w = new int[n]; int side = 2 * B + 1; long tot = 1; for (int i = 0; i < n - 1; i++) tot *= side;
        for (long c = 0; c < tot; c++) { long x = c; int s = 0; for (int i = 0; i < n - 1; i++) { w[i] = (int) (x % side) - B; x /= side; s += w[i]; } w[n - 1] = -s; o.add(w.clone()); } return o; }

    // ------------------------------------------------------------------------------------------------ R1
    public static final String R1_PROOF = "Sum p = 1, sum p^2 = 1. (i) p_i <= 1 since p_i^2 <= sum p^2 = 1; (ii) nontrivial => no p_i = 1 (else the others vanish), so every p_i < 1; then sum p^2 = 1 = sum p forces sum p_i(1 - p_i) = 0 with "
            + "p_i(1 - p_i) > 0 for 0 < p_i < 1 and < 0 for p_i < 0, so at least one p_i < 0; (iii) one positive entry p_j alone would give p_j = 1 - sum(neg) > 1, contradicting (i), so #pos >= 2; "
            + "(iv) hence 1 <= #neg <= n - 2 and 2 <= #pos <= n - 1 for nontrivial points. Bounds attained by W1 = (-(n-2)/n, 2/n, ..., 2/n) and by a two-positive witness.";
    public static Map<String, Object> r1(int n) { if (n < 3 || n > 10) throw MathFailure.invalid("R1 checks: 3 <= n <= 10");
        Map<String, Object> o = new LinkedHashMap<>(); Rational[] a = w1(n); o.put("W1", a); o.put("W1_on_constraint", onKasner(a)); o.put("W1_signs", signs(a)); Rational[] b = w2(n); o.put("W2", b == null ? "NONE_IN_BOX" : b); if (b != null) { o.put("W2_on_constraint", onKasner(b)); o.put("W2_signs", signs(b)); }
        // polynomial identity in n: n^2 (sum p - 1) and n^2 (sum p^2 - 1) for W1 are polynomials of degree <= 4 in n; agreement at 8 points proves the identity
        boolean ident = true; for (int m = 3; m <= 10; m++) ident &= onKasner(w1(m)); o.put("W1_identity_degree_le_4_checked_at_8_points", ident);
        int B = n <= 6 ? 2 : 1, pts = 0, minPos = n, maxPos = 0, minNeg = n, maxNeg = 0; boolean ok = true; Set<String> seen = new HashSet<>();
        for (int[] w : boxes(n, B)) { Rational[] p = stereo(w); if (p == null || trivial(p) || !seen.add(Arrays.toString(p))) continue; if (!onKasner(p)) { ok = false; continue; } pts++; int[] s = signs(p); minPos = Math.min(minPos, s[0]); maxPos = Math.max(maxPos, s[0]); minNeg = Math.min(minNeg, s[1]); maxNeg = Math.max(maxNeg, s[1]); ok &= s[0] >= 2 && s[0] <= n - 1 && s[1] >= 1 && s[1] <= n - 2; }
        o.put("exhaustive_box", B); o.put("exhaustive_points", pts); o.put("exhaustive_bounds_hold", ok); o.put("observed_pos", new int[]{minPos, maxPos}); o.put("observed_neg", new int[]{minNeg, maxNeg}); o.put("q_shrink_forward_range", new int[]{2, n - 1}); o.put("q_shrink_backward_range", new int[]{1, n - 2}); return o; }

    // ------------------------------------------------------------------------------------------------ R2 ADM derivation (erratum E22)
    public static final String ADM_DERIVATION = "Bianchi I vacuum, lapse N = 1, shift 0, g_ij = diag(exp(2 beta_i)), H_i = d beta_i/dt. R_ij = 0 gives d/dt(V H_i) = 0 with V = exp(sum beta); G_00 = 0 gives (sum H)^2 - sum H^2 = 0. "
            + "Background beta_i = p_i ln t, H_i = p_i/t. Perturbation: dot(delta H_i) = -delta H_i (sum H) - H_i sum(delta H). In s = ln t with delta h = t delta H: d(delta beta)/ds = delta h, d(delta h)/ds = delta h - delta h - p (1^T delta h) = -p 1^T delta h. "
            + "Full state matrix [[0, I], [0, -p 1^T]]; the S97 placeholder [[0, I], [0, -I - p 1^T]] is the delta H block A = -I - p 1^T in t-scaling, not the state operator in log time.";
    public static Rational[][] admState(Rational[] p) { int n = p.length; Rational[][] M = ExactMatrices.zero(2 * n, 2 * n); for (int i = 0; i < n; i++) { M[i][n + i] = ONE; for (int j = 0; j < n; j++) M[n + i][n + j] = p[i].negate(); } return M; }
    public static Rational[][] admA(Rational[] p) { int n = p.length; Rational[][] A = ExactMatrices.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) A[i][j] = p[i].negate().add(i == j ? r(-1) : ZERO); return A; }
    /** A restricted to the linearised constraint hyperplane c^T x = 0 with c = 1 - p (A-invariant). */
    public static Rational[][] admConstrained(Rational[] p) { int n = p.length; Rational[][] A = admA(p); Rational[][] c = new Rational[1][n]; for (int i = 0; i < n; i++) c[0][i] = ONE.subtract(p[i]); List<Rational[]> H = ExactMatrices.nullspace(c, n);
        Rational[][] Bm = ExactMatrices.tr(ExactMatrices.rows(H, n)); int k = H.size(); Rational[][] R = new Rational[k][k]; for (int j = 0; j < k; j++) { Rational[] y = ExactMatrices.apply(A, H.get(j)); Rational[] co = ExactMatrices.solve(Bm, y); if (co == null) throw MathFailure.invalid("constraint hyperplane not A-invariant"); for (int i = 0; i < k; i++) R[i][j] = co[i]; } return R; }
    public static Map<String, Object> r2(Rational[] p) { if (!onKasner(p) || trivial(p)) throw MathFailure.invalid("nontrivial Kasner point required"); int n = p.length; Map<String, Object> o = new LinkedHashMap<>();
        SpectralDecompositionResult full = EquivariantBifurcationTheory.spectral("adm-full", admState(p), null, "NONE"), A = EquivariantBifurcationTheory.spectral("adm-A", admA(p), null, "NONE"), C = EquivariantBifurcationTheory.spectral("adm-constrained", admConstrained(p), null, "NONE");
        Rational[][] Gi = ExactMatrices.zero(n, n); boolean indefinite = false; for (int i = 0; i < n; i++) { if (p[i].signum() == 0) { Gi = null; break; } Gi[i][i] = ONE.divide(p[i]); indefinite |= p[i].signum() < 0; }
        boolean saIndef = Gi != null && ExactMatrices.eq(ExactMatrices.mul(Gi, admA(p)), ExactMatrices.tr(ExactMatrices.mul(Gi, admA(p))));
        o.put("derivation", ADM_DERIVATION); o.put("full_state_status", full.status()); o.put("full_state_hash", full.resultHash()); o.put("A_status", A.status()); o.put("constrained_status", C.status());
        int fwd = 0, bwd = 0; for (Map<String, Object> e : C.<Map<String, Object>>list("eigenvalues")) { int s = ((Rational) e.get("value")).signum(); if (s > 0) fwd += (Integer) e.get("algebraic"); if (s < 0) bwd += (Integer) e.get("algebraic"); }
        o.put("q_mode_forward_deltaH", fwd); o.put("q_mode_backward_deltaH", bwd); o.put("q_mode_backward_deltah_logscaling", 1); o.put("gauge_mode", "time shift along p (eigenvalue -2 of A; eigenvalue -1 of the full log-time state operator)");
        o.put("self_adjoint_inner_product", Gi == null ? "NONE (p_i = 0)" : saIndef ? (indefinite ? "ONLY_INDEFINITE[G = diag(1/p)]" : "G = diag(1/p) positive") : "NONE"); o.put("scaling_dependence", "q_mode depends on the perturbation scaling (delta H vs delta h = t delta H): not invariant"); return o; }

    // ------------------------------------------------------------------------------------------------ ties, equivariance, direction-blindness
    public static Map<String, Object> ties(int n) { if (n < 3 || n > 10) throw MathFailure.invalid("ties: 3 <= n <= 10"); Map<String, Object> o = new LinkedHashMap<>(); List<String> two = new ArrayList<>();
        for (int m1 = 1; m1 < n; m1++) { int m2 = n - m1; if (m1 > m2) break; BigInteger disc = BigInteger.valueOf(4L * m1 * (m1 + (long) n * (m2 - 1))); BigInteger sq = disc.sqrt(); boolean rational = sq.multiply(sq).equals(disc); List<String> pts = new ArrayList<>();
            if (rational) for (int sg : new int[]{1, -1}) { Rational v = r(2L * m1).add(r(sg).multiply(new Rational(sq, BigInteger.ONE))).divide(r(2L * m1 * n)); Rational u = ONE.subtract(r(m1).multiply(v)).divide(r(m2)); Rational[] p = new Rational[n]; for (int i = 0; i < n; i++) p[i] = i < m1 ? v : u; if (onKasner(p) && !trivial(p) && !v.equals(u)) pts.add("(" + v + " x" + m1 + ", " + u + " x" + m2 + ")"); }
            two.add("(" + m1 + "," + m2 + "): disc " + disc + (rational ? " square" : " non-square (points irrational)") + ", rational nontrivial points " + pts); }
        o.put("two_part", two); o.put("k_ge_3_parts", "realised: solution set is a sphere S^(k-2) of positive radius in the k-dim pattern space minus lower-dimensional coincidence loci (DERIVED by dimension count)"); o.put("tie_group", "product of S_(m_j) over the tie pattern"); return o; }
    /** Stabiliser of p in S_n, generated by transpositions of equal entries, and the check that the ADM operator A commutes with it. */
    public static Map<String, Object> tieEquivariance(Rational[] p) { int n = p.length; List<int[]> gens = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (p[i].equals(p[j])) { int[] s = new int[n]; for (int a = 0; a < n; a++) s[a] = a; s[i] = j; s[j] = i; gens.add(s); }
        Map<String, Object> o = new LinkedHashMap<>(); if (gens.isEmpty()) { o.put("stabiliser_order", 1); o.put("A_equivariant", true); return o; } FiniteGroup g = FiniteGroup.ofPermutations(n, gens, FiniteGroup.MAX_ORDER); Rational[][] A = admA(p); boolean eq = true;
        for (int x = 0; x < g.order; x++) { Rational[][] P = g.permutationMatrix(x); eq &= ExactMatrices.eq(ExactMatrices.mul(P, A), ExactMatrices.mul(A, P)); } o.put("stabiliser_order", g.order); o.put("A_equivariant", eq); return o; }
    /** A(P p) = P A(p) P^T for every permutation P (the operator family is direction-blind: it does not select which tied axis folds). */
    public static boolean directionBlind(Rational[] p) { int n = p.length; if (n > 6) throw MathFailure.invalid("direction-blindness check: n <= 6"); FiniteGroup s = FiniteGroup.symmetric(n); Rational[][] A = admA(p);
        for (int x = 0; x < s.order; x++) { int[] perm = s.permutation(x); Rational[] q = new Rational[n]; for (int i = 0; i < n; i++) q[perm[i]] = p[i]; Rational[][] P = s.permutationMatrix(x); if (!ExactMatrices.eq(admA(q), ExactMatrices.mul(ExactMatrices.mul(P, A), ExactMatrices.tr(P)))) return false; } return true; }
    /** Tidal family along the Kasner circle (n = 3), cleared of the positive denominator D^2: diag(N_i (D - N_i)) with N = (-u, 1 + u, u(1 + u)), D = 1 + u + u^2. */
    public static EquivariantOperatorFamily kasnerCircleTidal() { Rational[][][] c = new Rational[5][][]; for (int k = 0; k < 5; k++) c[k] = ExactMatrices.zero(3, 3);
        Polynomial u = new Polynomial(ZERO, ONE), D = new Polynomial(ONE, ONE, ONE); Polynomial[] N = {u.negate(), new Polynomial(ONE, ONE), u.multiply(new Polynomial(ONE, ONE))};
        for (int i = 0; i < 3; i++) { Polynomial t = N[i].multiply(D.subtract(N[i])); for (int k = 0; k <= t.degree(); k++) c[k][i][i] = t.coefficient(k); }
        List<Rational[][]> coeffs = new ArrayList<>(Arrays.asList(c)); while (coeffs.size() > 1 && ExactMatrices.eq(coeffs.get(coeffs.size() - 1), ExactMatrices.zero(3, 3))) coeffs.remove(coeffs.size() - 1);
        return EquivariantOperatorFamily.trivial("kasner-circle-tidal", coeffs, ExactMatrices.id(3), "SOURCE_DECLARED[orthonormal spatial frame, Euclidean]"); }

    /**
     * Session 99 (E23 repair, T7893): the linearised ADM generator along the Kasner circle (n = 3), cleared of the positive denominator: -D I - N 1^T with N = (-u, 1 + u, u(1 + u)),
     * D = 1 + u + u^2 (the S97/S98 A(p) = -I - p 1^T evaluated on p = N / D, times D). Its spectrum is {-D, -D, -2D} (constant after division by D > 0) and it is not self-adjoint for the
     * declared Euclidean frame (rank-one N 1^T term), so a spectral flow is not defined: SELF_ADJOINTNESS_NOT_CERTIFIED. The S98 tidal family stays available under its own name.
     */
    public static EquivariantOperatorFamily kasnerCircleADM() { Rational[][][] c = new Rational[3][][]; for (int k = 0; k < 3; k++) c[k] = ExactMatrices.zero(3, 3);
        Polynomial u = new Polynomial(ZERO, ONE), D = new Polynomial(ONE, ONE, ONE); Polynomial[] N = {u.negate(), new Polynomial(ONE, ONE), u.multiply(new Polynomial(ONE, ONE))};
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { Polynomial t = N[i].negate(); if (i == j) t = t.subtract(D); for (int k = 0; k <= t.degree(); k++) c[k][i][j] = c[k][i][j].add(t.coefficient(k)); }
        List<Rational[][]> coeffs = new ArrayList<>(Arrays.asList(c)); while (coeffs.size() > 1 && ExactMatrices.eq(coeffs.get(coeffs.size() - 1), ExactMatrices.zero(3, 3))) coeffs.remove(coeffs.size() - 1);
        return EquivariantOperatorFamily.trivial("kasner-circle-adm", coeffs, ExactMatrices.id(3), "SOURCE_DECLARED[orthonormal spatial frame, Euclidean]"); }

    // ------------------------------------------------------------------------------------------------ the theorem record
    public static final List<String> LEMMAS = L(
            "q_fold = q_shrink: NOT_IDENTIFIED (q_shrink >= 2 forward for every nontrivial point while q_fold = 1 by R3; counterexample W1)",
            "q_fold = q_mode: NOT_IDENTIFIED (q_mode is scaling-dependent: n-1 vs 1 backward in delta H vs delta h; no native mode-to-fold map)",
            "q_fold = number of tied extents: NOT_IDENTIFIED (worked point (-1/3, 2/3, 2/3) has tie {2,3} of size 2 vs q_fold = 1; tie group S_2 does not select an axis)");
    public static RankTheoremResult theorem(String op, int n, Rational[] p) { if (p != null && (p.length != n || !onKasner(p) || trivial(p))) throw MathFailure.invalid("p must be a nontrivial Kasner point of length n");
        Rational[] pt = p == null ? w1(n) : p; Map<String, Object> r1 = r1(n), r2 = r2(pt); Map<String, Object> r3 = new LinkedHashMap<>(); r3.put("q_fold", 1); r3.put("provenance", "HARD_CORE"); r3.put("quotes", L("Q98-3.7.2c", "Q98-311")); r3.put("statement", "elementary fold removes one direction (source rule, not derived)");
        Map<String, Object> r4 = new LinkedHashMap<>(); List<int[]> table = new ArrayList<>(); for (int D = 5; D <= 11; D++) table.add(new int[]{D, D - 4}); r4.put("bound", "q_eff <= D - 4"); r4.put("table", table); r4.put("provenance", "SOURCE_ENDPOINT_RULE (terminal 5 -> 4)");
        Map<String, Object> worked = new LinkedHashMap<>(); Rational[] wp = {r(-1, 3), r(2, 3), r(2, 3)}; int[] s = signs(wp); worked.put("p", wp); worked.put("q_shrink_forward", s[0]); worked.put("q_shrink_backward", s[1]); worked.put("q_mode_backward_deltaH", r2(wp).get("q_mode_backward_deltaH")); worked.put("q_fold", 1); worked.put("tie", tieEquivariance(wp)); worked.put("axis_selection", "AXIS_SELECTION_RULE_ABSENT");
        SpectralFlowResult sf = EquivariantBifurcationTheory.spectralFlow("kasner-circle-flow", kasnerCircleADM(), r(-1, 2), r(1, 2)); /* E23: ADM family, not the tidal family */
        String st = "RANK_THEOREM_R1_R4[n = " + n + ": R1 PROVEN (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2; exhaustive rational box " + r1.get("exhaustive_points") + " points, bounds " + r1.get("exhaustive_bounds_hold") + "); R2 ADM operator DERIVED (E22: S97 placeholder superseded); R3 q_fold = 1 HARD_CORE; R4 q_eff <= D-4 SOURCE_ENDPOINT_RULE; identification lemmas NOT_IDENTIFIED]";
        return new RankTheoremResult(op, DerivationProvenance.DERIVED, st, L("vacuum Kasner/Bianchi I", "q_fold = 1 is HARD_CORE, never derived"), L("Q98-3.7.2c", "Q98-311", "Q98-233"),
                CertifiedResult.c().put("n", n).put("p", pt).put("R1", r1).put("R1_proof", R1_PROOF).put("R2", r2).put("R3", r3).put("R4", r4).put("R5", "SEE fold-kk-reduce (carrier transition)").put("identification_lemmas", LEMMAS).put("q_fold_provenance", "HARD_CORE")
                        .put("worked_point", worked).put("ties", ties(n)).put("direction_blind", n <= 6 ? directionBlind(pt) : (Object) "NOT_CHECKED[n > 6]").put("kasner_circle_spectral_flow", sf.status()).put("kasner_circle_flow_hash", sf.resultHash()).map(),
                CertifiedResult.h().put("R1 bounds on all exhaustive points", (Boolean) r1.get("exhaustive_bounds_hold")).put("W1 on constraint", (Boolean) r1.get("W1_on_constraint")).put("q_fold not inferred from q_shrink/q_mode/ties", true).map()); }
}
