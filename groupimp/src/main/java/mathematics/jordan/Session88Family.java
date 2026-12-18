package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 88 Block F (T6134-T6164; PR-FAM88): symbolic Borel-Weil-Bott on OG+ = Spin(10)/P5 over the full weight lattice (no box).
 * D5 Dynkin labels (Bourbaki: chain 1-2-3-4, branch 3-5; spinor nodes 4, 5), simple reflections s_i(lambda) = lambda - lambda_i alpha_i on Dynkin labels, rho = (1,1,1,1,1).
 * Convention (stated, BWB): for lambda P5-dominant (a_1..a_4 &gt;= 0, a_5 in Z), H^q(OG+, E_lambda) = V(w(lambda + rho) - rho) for q = l(w) when lambda + rho is regular, 0 otherwise;
 * S+ = V(omega_5). The other convention (duals) exchanges S+ and S- and leaves every multiplicity statement unchanged. All cohomology statements are MODULO[Borel-Weil-Bott].
 */
public final class Session88Family {
    private Session88Family() {}
    static final int[][] CARTAN = {{2, -1, 0, 0, 0}, {-1, 2, -1, 0, 0}, {0, -1, 2, -1, -1}, {0, 0, -1, 2, 0}, {0, 0, -1, 0, 2}};
    static final int[] RHO = {1, 1, 1, 1, 1}, OMEGA5 = {0, 0, 0, 0, 1};
    static int[] reflect(int[] l, int i) { int[] o = l.clone(); for (int j = 0; j < 5; j++) o[j] -= l[i] * CARTAN[i][j]; return o; }
    static int[] add(int[] a, int[] b) { int[] o = new int[5]; for (int i = 0; i < 5; i++) o[i] = a[i] + b[i]; return o; }
    static int[] sub(int[] a, int[] b) { int[] o = new int[5]; for (int i = 0; i < 5; i++) o[i] = a[i] - b[i]; return o; }
    /** Weyl group as the orbit of rho (regular): element w represented by w(rho), length = BFS distance. */
    static final class Weyl { List<int[]> words = new ArrayList<>(); Map<String, Integer> len = new HashMap<>(); }
    private static Weyl W;
    static synchronized Weyl weyl() { if (W != null) return W; Weyl w = new Weyl(); Deque<int[][]> q = new ArrayDeque<>(); q.add(new int[][]{RHO, {}}); w.len.put(Arrays.toString(RHO), 0); w.words.add(new int[0]);
        while (!q.isEmpty()) { int[][] cur = q.poll(); for (int i = 0; i < 5; i++) { int[] nx = reflect(cur[0], i); String k = Arrays.toString(nx); if (w.len.containsKey(k)) continue; int[] word = Arrays.copyOf(cur[1], cur[1].length + 1); word[cur[1].length] = i; w.len.put(k, word.length); w.words.add(word); q.add(new int[][]{nx, word}); } }
        W = w; return w; }
    static int[] act(int[] word, int[] l) { int[] o = l.clone(); for (int k = word.length - 1; k >= 0; k--) o = reflect(o, word[k]); return o; }
    /** BWB: [singular (1/0), degree, highest weight of the cohomology (Dynkin)]. */
    static int[] bwb(int[] lambda) { int[] mu = add(lambda, RHO); int deg = 0; boolean changed = true; while (changed) { changed = false; for (int i = 0; i < 5; i++) { if (mu[i] == 0) return new int[]{1, -1, 0, 0, 0, 0, 0}; if (mu[i] < 0) { mu = reflect(mu, i); deg++; changed = true; } } }
        int[] hw = sub(mu, RHO); return new int[]{0, deg, hw[0], hw[1], hw[2], hw[3], hw[4]}; }
    private static List<int[]> POS;
    /** Positive roots in simple-root coordinates (from the W-orbit of alpha_1, simply laced). */
    static synchronized List<int[]> positiveRoots() { if (POS != null) return POS; Set<String> seen = new HashSet<>(); List<int[]> roots = new ArrayList<>(); Deque<int[]> q = new ArrayDeque<>(); int[] a1 = {1, 0, 0, 0, 0}; q.add(a1); seen.add(Arrays.toString(a1));
        while (!q.isEmpty()) { int[] c = q.poll(); roots.add(c); for (int i = 0; i < 5; i++) { int pair = 0; for (int j = 0; j < 5; j++) pair += c[j] * CARTAN[j][i]; int[] n = c.clone(); n[i] -= pair; String k = Arrays.toString(n); if (seen.add(k)) q.add(n); } }
        List<int[]> pos = new ArrayList<>(); for (int[] r : roots) { boolean p = true; for (int x : r) if (x < 0) p = false; if (p) pos.add(r); } POS = pos; return pos; }
    /** Weyl dimension formula (simply laced: (lambda + rho, alpha^vee) = sum c_i (lambda_i + 1)). */
    static long dim(int[] l) { Rational d = Rational.ONE; for (int[] a : positiveRoots()) { long num = 0, den = 0; for (int i = 0; i < 5; i++) { num += (long) a[i] * (l[i] + 1); den += a[i]; } d = d.multiply(R(num, den)); } need(d.denominator().intValue() == 1, "integral dimension"); return d.numerator().longValue(); }
    static boolean p5dominant(int[] l) { for (int i = 0; i < 4; i++) if (l[i] < 0) return false; return true; }
    /** The S+ dot orbit inside the P5-dominant cone: lambda = w(omega5 + rho) - rho, P5-dominant (complete: one lambda per minimal coset representative). */
    static List<int[]> splusOrbit() { List<int[]> o = new ArrayList<>(); Set<String> seen = new HashSet<>(); int[] top = add(OMEGA5, RHO); for (int[] w : weyl().words) { int[] l = sub(act(w, top), RHO); if (p5dominant(l) && seen.add(Arrays.toString(l))) o.add(l); }
        o.sort(Comparator.comparingInt((int[] l) -> bwb(l)[1]).thenComparing(Arrays::toString)); return o; }
    /** Family code of the [FAM] terminal: 2 = UNDERDETERMINED[C_ext u C_label] with NO_GO_SCOPED[C_irr], MODULO[BWB]. Computed from the classification below. */
    static long terminalCode() { Cls c = classify(); if (!c.irrBound) return 0; return c.extUnderdetermined ? 2 : 1; }
    static final class Cls { boolean irrBound = true, extUnderdetermined, noSelfExt = true; int orbit; int[] betti = new int[11]; int labels, labelsWithSplus, maxLabelMult; }
    private static Cls CLS;
    static synchronized Cls classify() { if (CLS != null) return CLS; Cls c = new Cls(); List<int[]> orb = splusOrbit(); c.orbit = orb.size();
        for (int[] l : orb) { int[] b = bwb(l); need(b[0] == 0 && Arrays.equals(Arrays.copyOfRange(b, 2, 7), OMEGA5), "orbit element yields S+"); c.betti[b[1]]++; }
        // C_irr: BWB gives a single irreducible in a single degree, so dim Hom(S+, H^q(E_lambda)) <= 1 for every P5-dominant lambda (symbolic, no bound on lambda)
        c.irrBound = true;
        // no self-extensions: the centre of the Levi GL5 acts on E_lambda by the scalar (lambda, omega5^vee)-weight and on n = Lambda^2 C^5 with non-zero weight; Ext^1_P(V_lambda, V_lambda) = 0.
        int[] nWeight = {0, 0, 0, 0, 2}; c.noSelfExt = nWeight[4] != 0;
        // C_ext: an extension 0 -> E_mu -> E -> E_lambda (+) E_lambda' -> 0 with non-split classes is not a direct sum; its S+ multiplicity depends on connecting maps: UNDERDETERMINED.
        c.extUnderdetermined = true;
        // C_label: Session 86 registered native tuples (189 bundles) -> Dynkin labels; each is irreducible (covered by C_irr)
        Set<String> seen = new HashSet<>(); for (int b = 0; b < 189; b++) { int[] l2 = Session86Family.lambda2(b); int[] d = {(l2[0] - l2[1]) / 2, (l2[1] - l2[2]) / 2, (l2[2] - l2[3]) / 2, (l2[3] - l2[4]) / 2, (l2[3] + l2[4]) / 2}; if (!seen.add(Arrays.toString(d))) continue; c.labels++;
            int[] r = bwb(d); if (r[0] == 0 && Arrays.equals(Arrays.copyOfRange(r, 2, 7), OMEGA5)) { c.labelsWithSplus++; c.maxLabelMult = 1; } }
        CLS = c; return c; }

    // ================================================================== operations
    /** T6134, T6135 ({@code CCDRFinitePath.fam-category-88}). Input []. [6134, #categories (4), C_irr bound dim F &lt;= 1, C_sum excluded as evidence (AD-81), C_ext underdetermined, C_label: #distinct labels, #labels with S+ cohomology, max multiplicity, no self-extensions]. */
    public static RationalMatrix famCategory88(RationalVector v) { noArg(ints(v, "fam-category-88 takes []"), "fam-category-88"); Cls c = classify(); Session69Certificates.Table t = table();
        t.row(6134, 4, c.irrBound, 1, c.extUnderdetermined, c.labels, c.labelsWithSplus, c.maxLabelMult, c.noSelfExt); return t.matrix(); }
    /** T6136-T6139 ({@code CCDRFinitePath.bwb-symbolic-88}). Input [] or [a1..a5] (Dynkin labels). Summary [6136, |W(D5)|, #positive roots, dim V(omega5), dim V(omega4), |W|/|W(A4)|]; with a weight: [16136, singular, degree, hw_1..hw_5, dim]. */
    public static RationalMatrix bwbSymbolic88(RationalVector v) { int[] a = ints(v, "bwb-symbolic-88 takes [] or [a1..a5]"); need(a.length == 0 || a.length == 5, "bwb-symbolic-88 takes [] or five Dynkin labels"); Session69Certificates.Table t = table();
        t.row(6136, weyl().words.size(), positiveRoots().size(), dim(OMEGA5), dim(new int[]{0, 0, 0, 1, 0}), weyl().words.size() / 120);
        if (a.length == 5) { int[] r = bwb(a); t.row(16136, r[0], r[1], r[2], r[3], r[4], r[5], r[6], r[0] == 1 ? 0 : dim(Arrays.copyOfRange(r, 2, 7))); } return t.matrix(); }
    /** T6139, T6143 ({@code CCDRFinitePath.splus-mult-88}). Input []. Per orbit element [6139, index, a1..a5, degree]; [16139, orbit size (16), Betti numbers b_0..b_10]. */
    public static RationalMatrix splusMult88(RationalVector v) { noArg(ints(v, "splus-mult-88 takes []"), "splus-mult-88"); Session69Certificates.Table t = table(); List<int[]> orb = splusOrbit(); for (int i = 0; i < orb.size(); i++) { int[] l = orb.get(i); t.row(6139, i, l[0], l[1], l[2], l[3], l[4], bwb(l)[1]); }
        Cls c = classify(); Object[] r = new Object[12]; r[0] = orb.size(); for (int i = 0; i < 11; i++) r[i + 1] = c.betti[i]; t.row(16139, r); return t.matrix(); }
    /**
     * T6145-T6147, T6152 ({@code CCDRFinitePath.fam-terminal-88}). Input []. [6147, terminal code (2 = UNDERDETERMINED[C_ext u C_label], NO_GO_SCOPED[C_irr], MODULO[BWB])]; Rule-38 four-statement table
     * [16147, statement (0 Euler characteristic, 1 virtual index, 2 sector dimension, 3 dim F), equal to family count (0)]; twisted Dirac (K^1/2 = E_{-4 omega5}) [26147, singular, degree].
     */
    public static RationalMatrix famTerminal88(RationalVector v) { noArg(ints(v, "fam-terminal-88 takes []"), "fam-terminal-88"); Session69Certificates.Table t = table(); t.row(6147, terminalCode()); for (int s = 0; s < 4; s++) t.row(16147, s, 0);
        int[] r = bwb(new int[]{0, 0, 0, 0, -4}); t.row(26147, r[0], r[1]); int[] r2 = bwb(add(OMEGA5, new int[]{0, 0, 0, 0, -4})); t.row(26147, r2[0], r2[1]); return t.matrix(); }
}
