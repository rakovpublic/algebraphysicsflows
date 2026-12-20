package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 96 Block E (T7476-T7495): full SL(5) instability over all 84 stars and the Kempf scope. Preregistered action (T7478): x_s = [p_1 + ... + p_k] in P((Lambda^2 C^5)^(+k)) with the diagonal SL(5)
 * action, the linearisation O(1), and the trace-form norm |lambda|^2 = sum lambda_a^2 on sum-zero diagonal coweights (the setting of S95 nullcone-95). Instability is certified by any tested maximal torus
 * whose weight polytope misses 0 (Hilbert-Mumford, sufficient for every torus); semistability is certified by a nonzero degree-5 bracket invariant (an SL(5) invariant not vanishing at x). A star is
 * classified only when one of the two certificates exists. Kempf optimality (Kempf 1978, Thm 3.4: Stab(x) is contained in P(x) and every maximal torus of P(x) carries the optimal class) is certified
 * when a tested torus fixes x projectively (all labels are weight vectors of one common weight); otherwise the best tested 1-PS is a destabiliser, not a certified optimum (KEMPF_SCOPE_INCOMPLETE).
 * The optimal object is the parabolic P(x); the optimal 1-PS is unique only up to P(x)-conjugacy (a family of dimension dim U_P). Rows begin with the task number.
 */
public final class Session96Kempf {
    private Session96Kempf() {}
    static Session69Certificates.Table table() { return Session85Base.table(); }
    /** Declared preregistration (Rule 121 allow-list): dim Lambda^2 C^5, linearisation code (1 = O(1) on the projectivised direct sum), norm code (1 = trace form). */
    static final int PLUCKER_DIM = 10, LINEARISATION_O1 = 1, NORM_TRACE_FORM = 1, GROUP_RANK = 4;
    /** Status codes for selector ingredients (T7493): 0 NATIVE, 1 DERIVED, 2 DECLARED, 3 PREMISE_SUPPLIED. */
    static final int NATIVE = 0, DERIVED = 1, DECLARED = 2, PREMISE_SUPPLIED = 3;
    /** A3 decision codes (T7494): 0 A3_DERIVED, 1 A3_CONDITIONAL, 2 A3_PREMISE, 3 A3_NOT_SELECTED, 4 A3_NO_GO_SCOPED. */
    static final int A3_DERIVED = 0, A3_CONDITIONAL = 1, A3_PREMISE = 2, A3_NOT_SELECTED = 3, A3_NO_GO_SCOPED = 4;
    /** The source supplies no dynamics that prefers nullcone (unstable) configurations over semistable ones (S95 T7336 MODE_DIRECTION_MAP_ABSENT; S96 UPDATE_LAW_ABSENT). */
    static final boolean SRC_NULLCONE_PREFERENCE = false;

    static final class K { Session84Base.Star s; int idx, labels; boolean oneLine, stdU, flagU, labelU, semi, optimal; Rational[] beta; RationalComplex[][] basis; int nzb; int[] blocks; String torus = "none"; }

    static boolean unstable(Rational[] b) { return !Session95Invariants.allZeroBeta(b); }
    static Rational norm2(Rational[] b) { Rational s = Rational.ZERO; for (Rational x : b) s = s.add(x.multiply(x)); return s; }
    static boolean singleWeight(List<RationalComplex[]> P, RationalComplex[][] g) { return Session95Invariants.support(P, g).size() == 1; }
    /** Block sizes of the parabolic of beta (distinct values, descending). */
    static int[] blocks(Rational[] b) { TreeMap<Rational, Integer> m = new TreeMap<>(Comparator.reverseOrder()); for (Rational x : b) m.merge(x, 1, Integer::sum); int[] o = new int[m.size()]; int i = 0; for (int c : m.values()) o[i++] = c; return o; }
    static int code(int[] bl) { int c = 0; for (int x : bl) c = 10 * c + x; return c; }
    /** dim of the parabolic in sl5 and of its Levi: dim U_P = sum_{i<j} n_i n_j (the P-conjugacy family of optimal 1-PS in a fixed class). */
    static int unipotent(int[] bl) { int s = 0; for (int i = 0; i < bl.length; i++) for (int j = i + 1; j < bl.length; j++) s += bl[i] * bl[j]; return s; }
    static int parabolicDim(int[] bl) { int s = 0; for (int i = 0; i < bl.length; i++) for (int j = i; j < bl.length; j++) s += bl[i] * bl[j]; return s - 1; }

    static List<K> census() { return Session78Base.memo("s96kempf", () -> { List<K> out = new ArrayList<>();
        for (Session84Base.Star s : Session95Invariants.stars()) { K k = new K(); k.s = s; k.idx = s.idx; List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = Session95Invariants.pl(s); k.labels = L.size(); k.oneLine = Session86Base.npu(s);
            List<RationalComplex[][]> tori = new ArrayList<>(); List<String> names = new ArrayList<>(); tori.add(Qi.identity(5)); names.add("std"); tori.add(Session95Invariants.adapted(Session95Invariants.flag(L))); names.add("flag");
            for (int i = 0; i < L.size(); i++) { tori.add(Session95Invariants.adapted(Collections.singletonList(L.get(i)))); names.add("label" + i); }
            Rational[] best = null; Rational bn = null; for (int i = 0; i < tori.size(); i++) { Rational[] b = Session95Invariants.minNorm(Session95Invariants.support(P, tori.get(i))); boolean u = unstable(b);
                if (i == 0) k.stdU = u; else if (i == 1) k.flagU = u; else if (u) k.labelU = true;
                if (u) { if (singleWeight(P, tori.get(i)) && !k.optimal) { k.optimal = true; best = b; bn = norm2(b); k.basis = tori.get(i); k.torus = names.get(i); }
                    else if (!k.optimal && (bn == null || norm2(b).compareTo(bn) > 0)) { best = b; bn = norm2(b); k.basis = tori.get(i); k.torus = names.get(i); } } }
            k.beta = best; k.nzb = Session95Invariants.nonzeroBrackets(P); k.semi = k.nzb > 0; if (best != null) k.blocks = blocks(best); out.add(k); }
        return out; }); }

    /**
     * {@code CCDRFinitePath.a3-kempf-96}. Input []. Census [7476, #stars, #one-line, #multi-line, #stars with complete label data]; per star [7477, star, one-line, standard-torus unstable, flag-torus unstable,
     * some label-adapted torus unstable, #nonzero degree-5 brackets]; discrepancy [17477, #flag-torus unstable, #standard-torus unstable, #semistable in both tori, #standard-only stars, the standard-only star];
     * preregistration [7478, dim Lambda^2 C^5, linearisation code, norm code, rank of SL5]; predicate [7479, #certified unstable, #certified semistable, #unclassified, complete (1/0), #both certificates (contradiction)];
     * Kempf [7480, star, Kempf optimum certified (1/0), parabolic type (block sizes as digits), |beta|^2 num, den] for every certified unstable star; [17480, #unstable, #optimum certified, the standard-only star certified (1/0)];
     * 1-PS classes [7481, parabolic type, dim P, dim U_P (= dimension of the P-conjugacy family of optimal 1-PS), unique 1-PS (1/0), #stars]; filtration [7482, #certified filtrations, #equal to the label plane flag 0 &lt; L &lt; C^5,
     * #weights exact rationals]; strata [7483, #semistable, #unstable with certified optimum, #unstable with uncertified optimum]; flags [7484, #certified Kempf filtrations equal to the initial spectral flag,
     * recursive cascade flag defined (1/0)]; Pluecker-Gram [7485, #one-line stars with sl5 stabiliser 18 and u(5) commutant 13 (closures-95), #U5 characterisations equal to A3 on 84/84 (traces-95)];
     * blindness [7486, #unstable stars with a nonzero bracket, #one-line stars with a nonzero bracket (nullcone-95)]; covariants [7487, #incidence patterns (incidence-95)]; Hermitian [7488, #one-line with u(5) commutant 13,
     * #multi-line with u(5) commutant 13]; stabilisers [7489, #one-line stars with stabiliser 18, #exceptional (one-line with another stabiliser)]; descent [7490, #descent generators, #in the native ideal, A3 generator needed (1/0)];
     * candidate [7491, #stars selected by "certified Kempf type (2,3) with filtration = label plane", equals the one-line set (1/0)]; falsification [7492, case, passes (1/0)] for (1) multi-line stars not selected,
     * (2) the standard-only star not selected, (3) semistable stars not selected, (4) nullcone invariants vanish on the selection, (5) unitary frame change preserves |beta|^2; status [7493, ingredient, status code];
     * decision [7494, A3 code]; terminal [7495, #classified, #optimum certified, cascade equality proved (1/0), A3 code].
     */
    public static RationalMatrix a3Kempf96(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "a3-kempf-96 takes []"), "a3-kempf-96"); return Session77Base.cached("s96kmp", () -> { Session69Certificates.Table t = table();
        List<K> C = census(); int one = 0, complete = 0; for (K k : C) { if (k.oneLine) one++; if (k.labels > 0) complete++; } int multi = C.size() - one; t.row(7476, C.size(), one, multi, complete);
        int fU = 0, sU = 0, semiBoth = 0, stdOnly = 0, stdOnlyStar = -1;
        for (K k : C) { t.row(7477, k.idx, k.oneLine, k.stdU, k.flagU, k.labelU, k.nzb); if (k.flagU) fU++; if (k.stdU) sU++; if (!k.stdU && !k.flagU) semiBoth++; if (k.stdU && !k.flagU) { stdOnly++; stdOnlyStar = k.idx; } }
        t.row(17477, fU, sU, semiBoth, stdOnly, stdOnlyStar); t.row(7478, PLUCKER_DIM, LINEARISATION_O1, NORM_TRACE_FORM, GROUP_RANK);
        int cu = 0, cs = 0, both = 0; for (K k : C) { boolean u = k.beta != null; if (u) cu++; if (k.semi) cs++; if (u && k.semi) both++; } int uncl = C.size() - cu - cs + both; t.row(7479, cu, cs, uncl, uncl == 0 && both == 0, both);
        int opt = 0; boolean stdOnlyOpt = false; Map<Integer, Integer> types = new TreeMap<>(); Map<Integer, int[]> typeBlocks = new HashMap<>();
        for (K k : C) if (k.beta != null) { Rational n2 = norm2(k.beta); t.row(7480, k.idx, k.optimal, code(k.blocks), n2.numerator(), n2.denominator()); if (k.optimal) { opt++; types.merge(code(k.blocks), 1, Integer::sum); typeBlocks.put(code(k.blocks), k.blocks); } if (k.idx == stdOnlyStar) stdOnlyOpt = k.optimal; }
        t.row(17480, cu, opt, stdOnlyOpt);
        for (Map.Entry<Integer, Integer> e : types.entrySet()) { int[] bl = typeBlocks.get(e.getKey()); int up = unipotent(bl); t.row(7481, e.getKey(), parabolicDim(bl), up, up == 0, e.getValue()); }
        int filt = 0, filtL = 0, exactW = 0, selected = 0; boolean selIsOne = true;
        for (K k : C) if (k.optimal) { filt++; Sp top = topBlock(k); List<Sp> L = Session94A3.labels(k.s); if (top.equals(L.get(0)) || top.equals(Session86Base.span(5, L.get(0).vecs()))) filtL++; exactW++;
            boolean sel = code(k.blocks) == codeOf(Q_TYPE) && top.equals(L.get(0)); if (sel) selected++; if (sel != k.oneLine) selIsOne = false; }
        for (K k : C) if (!k.optimal && k.oneLine) selIsOne = false;
        t.row(7482, filt, filtL, exactW); t.row(7483, cs - both, opt, cu - opt);
        boolean recursiveDefined = Session96Terminal.at(Session96Terminal.registered("fold-cascade-96"), 7428, 1) == 1; t.row(7484, filtL, recursiveDefined);
        RationalMatrix cl = Session96Terminal.registered("closures-95"), tr = Session96Terminal.registered("traces-95"), nu = Session96Terminal.registered("nullcone-95"), in = Session96Terminal.registered("incidence-95");
        t.row(7485, Session96Terminal.at(cl, 17268, 1), Session96Terminal.cnt(tr, 7264, r -> r[3].signum() != 0)); t.row(7486, Session96Terminal.at(nu, 7261, 1), Session96Terminal.at(nu, 7261, 2));
        t.row(7487, Session96Terminal.at(in, 27255, 2));
        int c13one = 0, c13multi = 0, st18 = 0, exc = 0; for (K k : C) { List<Sp> L = Session94A3.labels(k.s); int cd = Session94A3.commDim(L); int sd = Session95Invariants.stabDim(Session95Invariants.pl(k.s)); if (cd == UNITARY_COMMUTANT_ONE_LINE) { if (k.oneLine) c13one++; else c13multi++; }
            if (k.oneLine) { if (sd == parabolicDim(Q_TYPE)) st18++; else exc++; } }
        t.row(7488, c13one, c13multi); t.row(7489, st18, exc);
        t.row(7490, Session96Terminal.at(cl, 7269, 1), Session96Terminal.at(cl, 7269, 2), Session96Terminal.at(cl, 7270, 1) == 1);
        t.row(7491, selected, selIsOne);
        int f1 = 1, f2 = 2, f3 = 3, f4 = 4, f5 = 5; boolean multiNot = true, stdNot = true, semiNot = true; for (K k : C) { boolean sel = k.optimal && code(k.blocks) == codeOf(Q_TYPE) && topBlock(k).equals(Session94A3.labels(k.s).get(0));
            if (sel && !k.oneLine) multiNot = false; if (sel && k.idx == stdOnlyStar) stdNot = false; if (sel && k.semi) semiNot = false; }
        t.row(7492, f1, multiNot); t.row(7492, f2, stdNot); t.row(7492, f3, semiNot); t.row(7492, f4, Session96Terminal.at(nu, 7261, 2) == 0);
        K k0 = null; for (K k : C) if (k.optimal) { k0 = k; break; } boolean frame = false; if (k0 != null) { RationalComplex[][] g = Session96Q.unitaries().get(0); List<RationalComplex[]> P = Session95Invariants.pl(k0.s), gP = new ArrayList<>(); for (RationalComplex[] p : P) gP.add(Session95Invariants.act2(g, p));
            RationalComplex[][] gb = Qi.mul(g, k0.basis); frame = norm2(Session95Invariants.minNorm(Session95Invariants.support(gP, gb))).equals(norm2(k0.beta)); }
        t.row(7492, f5, frame);
        int i1 = 1, i2 = 2, i3 = 3, i4 = 4; t.row(7493, i1, DERIVED); t.row(7493, i2, DERIVED); t.row(7493, i3, NATIVE); t.row(7493, i4, SRC_NULLCONE_PREFERENCE ? NATIVE : PREMISE_SUPPLIED);
        int a3 = !selIsOne ? A3_NO_GO_SCOPED : (SRC_NULLCONE_PREFERENCE && opt == one && uncl == 0 ? A3_DERIVED : A3_NOT_SELECTED); t.row(7494, a3);
        t.row(7495, C.size() - uncl, opt, recursiveDefined, a3);
        return t.matrix(); }); }
    /** Parabolic type of the A3 plane stabiliser (2, 3): the Q-plane rank and its complement (declared target shape, not a count). */
    static final int[] Q_TYPE = {Session96Q.Q_RANK, 5 - Session96Q.Q_RANK};
    static final int UNITARY_COMMUTANT_ONE_LINE = Session96Q.Q_RANK * Session96Q.Q_RANK + (5 - Session96Q.Q_RANK) * (5 - Session96Q.Q_RANK);
    static int codeOf(int[] bl) { return code(bl); }
    /** Top filtration step V_{&gt;= max beta} in the certified basis. */
    static Sp topBlock(K k) { Rational mx = null; for (Rational x : k.beta) if (mx == null || x.compareTo(mx) > 0) mx = x; List<RationalComplex[]> cols = new ArrayList<>(); for (int a = 0; a < 5; a++) if (k.beta[a].equals(mx)) cols.add(Qi.column(k.basis, a)); return Session86Base.span(5, cols); }
}
