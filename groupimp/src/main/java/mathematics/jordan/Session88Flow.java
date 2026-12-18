package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 88 Block C (T6075-T6094; PR-FLOW88): the P*-driven typed flow. The flow consumes frozen premise objects (Session88Semantics.ATOMS) and the L3 common model:
 * the selection-role atom of P* (NPU, or MAX_INSTABILITY through deg_theorem86) selects the complex of U86-BLD and the vertex x whose star has one neighbour plane, the
 * X23a domain supplies the edge (x, y), the edge is orthogonalised in its pencil and the chain is BiCayleyStandardModelChain.ofModel on S+ (Session88Clifford.chainAt).
 * Tables 0-7 have exactly the Session 86 schema (so the S86 hashes are reproducible by flowOf at the S86 fixed pair, a post-hash regression done in Session88Oracle);
 * table 8 = S11-ALG graded doublet / triplet (needs SEL_B), 9 = X_GAUGE link-field witness, 10 = colour / weak orientation Hom data, 11 = ideal Lie data (Killing form, rank bound).
 * No target value, sector count or group name is used; production code never calls BiCayleyStandardModelChain.get().
 */
public final class Session88Flow {
    private Session88Flow() {}
    static final String[] OUTPUTS = {"gpp_structure_constants", "hypercharge_generator_and_spectrum_on_W", "chirality_assignment", "sector_content_and_multiplicities", "family_structure", "yukawa_selection_pattern",
            "doublet_triplet_sector", "anomaly_sums", "s11_graded_doublet_triplet", "gauge_link_witness", "colour_weak_orientation", "ideal_lie_data"};
    static final int NOUT = OUTPUTS.length;

    static Rational[] flat(RationalComplex[][] a) { return Qi.flattenRealified(a); }
    static int realRank(List<RationalComplex[][]> ops) { return BiCayleyStandardModelChain.realRank(ops); }
    static Rational[] coords(List<RationalComplex[][]> basis, RationalComplex[][] x) { int n = basis.size(); List<Rational[]> F = new ArrayList<>(); for (RationalComplex[][] b : basis) F.add(flat(b)); Rational[] v = flat(x); List<Rational[]> eq = new ArrayList<>();
        for (int i = 0; i < v.length; i++) { Rational[] r = new Rational[n + 1]; boolean any = v[i].signum() != 0; for (int k = 0; k < n; k++) { r[k] = F.get(k)[i]; any |= r[k].signum() != 0; } r[n] = v[i].negate(); if (any) eq.add(r); }
        List<Rational[]> ns = RationalEchelon.nullspace(eq, n + 1); need(ns.size() == 1 && ns.get(0)[n].signum() != 0, "element lies in the span"); Rational[] c = new Rational[n]; for (int k = 0; k < n; k++) c[k] = ns.get(0)[k].divide(ns.get(0)[n]); return c; }
    static boolean contained(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { List<RationalComplex[][]> u = new ArrayList<>(b); u.addAll(a); return realRank(u) == realRank(b); }
    static RationalComplex[][] kron(RationalComplex[][] A, RationalComplex[][] B) { int a = A.length, b = B.length; RationalComplex[][] o = Qi.zero(a * b, a * b);
        for (int i = 0; i < a; i++) for (int j = 0; j < a; j++) for (int k = 0; k < b; k++) for (int l = 0; l < b; l++) o[i * b + k][j * b + l] = A[i][j].multiply(B[k][l]); return o; }
    static RationalComplex[][] eye(int n) { return Qi.identity(n); }
    static List<RationalComplex[][]> tensor(List<RationalComplex[][]> A, List<RationalComplex[][]> B) { List<RationalComplex[][]> o = new ArrayList<>(); int a = A.get(0).length, b = B.get(0).length; for (int g = 0; g < A.size(); g++) o.add(Qi.add(kron(A.get(g), eye(b)), kron(eye(a), B.get(g)))); return o; }
    static Rational re(RationalComplex z) { need(z.imaginary.signum() == 0, "real trace"); return z.real; }
    static List<RationalComplex[][]> res(List<RationalComplex[][]> ops, List<RationalComplex[]> b) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] a : ops) o.add(BiCayleyStandardModelChain.restrict(a, b)); return o; }
    static RationalComplex[][] test(List<RationalComplex[][]> I, List<RationalComplex[]> b) { RationalComplex[][] T = null; for (int j = 0; j < I.size(); j++) { RationalComplex[][] x = Qi.scale(BiCayleyStandardModelChain.restrict(I.get(j), b), Qi.I); x = Qi.scale(x, Rational.of(j + 1)); T = T == null ? x : Qi.add(T, x); } return T; }
    static String sha256(String s) { try { byte[] h = java.security.MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)); StringBuilder b = new StringBuilder(); for (byte x : h) b.append(String.format("%02x", x)); return b.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }
    static String str(List<Object[]> rows) { StringBuilder b = new StringBuilder(); for (Object[] r : rows) { for (int i = 0; i < r.length; i++) b.append(i > 0 ? "," : "").append(r[i]); b.append(";"); } return b.toString(); }

    /** Minimal ideals of the derived algebra of g'' (minimal non-zero kernels of D on unions of sectors), sorted by decreasing dimension (Session 86 algorithm). */
    static List<List<RationalComplex[][]>> ideals(BiCayleyStandardModelChain c) { List<RationalComplex[][]> D = c.derived(); List<int[]> sec = c.sectors(); int m = sec.size(); List<List<RationalComplex[][]>> kers = new ArrayList<>(), out = new ArrayList<>();
        for (int S = 1; S < (1 << m); S++) { List<RationalComplex[][]> K = D; for (int i = 0; i < m && !K.isEmpty(); i++) if ((S & (1 << i)) != 0) K = c.kernelOnSector(K, sec.get(i)[0], sec.get(i)[1]); if (!K.isEmpty() && realRank(K) > 0) kers.add(K); }
        for (List<RationalComplex[][]> K : kers) { boolean minimal = true; for (List<RationalComplex[][]> L : kers) if (realRank(L) < realRank(K) && contained(L, K)) { minimal = false; break; } if (!minimal) continue; boolean dup = false; for (List<RationalComplex[][]> I : out) if (realRank(I) == realRank(K) && contained(I, K)) dup = true; if (!dup) out.add(K); }
        out.sort(Comparator.comparingInt((List<RationalComplex[][]> I) -> -realRank(I))); return out; }

    /** Flow data of one chain. famCode / declaredF / famSource enter table 4 only. */
    static final class Tables { List<List<Object[]>> t = new ArrayList<>(); String[] sha = new String[NOUT]; String[] status = new String[NOUT]; int[] y; List<int[]> sec; }

    /** Tables 0-7 (Session 86 schema; famCode / declared multiplicity enter table 4). */
    static Tables flowOf(BiCayleyStandardModelChain c, long famCode, int declaredF, int famSource) { Tables f = new Tables(); List<RationalComplex[][]> g = c.gDoublePrime, D = c.derived(), centre = c.centre(); List<int[]> sec = c.sectors(); f.sec = sec; List<List<RationalComplex[]>> basis = new ArrayList<>();
        for (int[] s : sec) basis.add(c.sectorBasis(s[0], s[1])); List<List<RationalComplex[][]>> ideals = ideals(c); int m = sec.size();
        int ref = 0; for (int i = 0; i < m; i++) if (sec.get(i)[2] > sec.get(ref)[2]) ref = i; int[] y = null;
        if (centre.size() == 1) { Rational[] ev = new Rational[m]; for (int i = 0; i < m; i++) { RationalComplex z = c.scalarOn(centre.get(0), sec.get(i)[0], sec.get(i)[1]); need(z.real.signum() == 0, "centre eigenvalue in iQ"); ev[i] = z.imaginary; } y = BiCayleyStandardModelChain.primitive(ev, ref); } f.y = y;
        List<Object[]> t0 = new ArrayList<>(); int n = g.size(); t0.add(new Object[]{5806, n, realRank(D), centre.size(), ideals.size()}); for (List<RationalComplex[][]> I : ideals) t0.add(new Object[]{15806, realRank(I)});
        boolean directSum; { List<RationalComplex[][]> u = new ArrayList<>(); int sum = 0; for (List<RationalComplex[][]> I : ideals) { u.addAll(I); sum += realRank(I); } directSum = realRank(u) == sum && sum == realRank(D); } t0.add(new Object[]{25806, directSum ? 1 : 0});
        for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++) { Rational[] cc = coords(g, Qi.commutator(g.get(a), g.get(b))); for (int k = 0; k < n; k++) if (cc[k].signum() != 0) t0.add(new Object[]{35806, a, b, k, cc[k]}); }
        f.t.add(t0);
        List<Object[]> t1 = new ArrayList<>(); t1.add(new Object[]{5807, centre.size(), y == null ? 0 : 1, ref}); if (y != null) for (int i = 0; i < m; i++) t1.add(new Object[]{15807, i, sec.get(i)[0], sec.get(i)[1], sec.get(i)[2], y[i]}); f.t.add(t1);
        List<Object[]> t2 = new ArrayList<>(); List<List<RationalComplex[][]>> rep = new ArrayList<>(), dual = new ArrayList<>(); for (List<RationalComplex[]> b : basis) { List<RationalComplex[][]> r = res(g, b); rep.add(r); dual.add(BiCayleyStandardModelChain.dual(r)); }
        int unpaired = 0, pairs = 0; for (int i = 0; i < m; i++) { int partner = -1; for (int j = 0; j < m; j++) if (sec.get(i)[2] == sec.get(j)[2] && BiCayleyStandardModelChain.homDimension(rep.get(j), dual.get(i)) > 0) partner = j; if (partner < 0) unpaired += sec.get(i)[2]; else pairs++; t2.add(new Object[]{15808, i, partner}); }
        t2.add(0, new Object[]{5808, 16, 16, pairs, unpaired, unpaired > 0 ? 1 : 0, 0}); f.t.add(t2);
        List<Object[]> t3 = new ArrayList<>(); int[][] H = c.sectorHomMatrix(); boolean irr = true; for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) if (H[i][j] != (i == j ? 1 : 0)) irr = false;
        t3.add(new Object[]{5809, m, irr ? 1 : 0}); for (int i = 0; i < m; i++) t3.add(new Object[]{15809, i, sec.get(i)[2], 1}); f.t.add(t3);
        List<Object[]> t4 = new ArrayList<>(); int endW = 0; for (int i = 0; i < m; i++) endW += Session77Spine.commutantDim(rep.get(i), sec.get(i)[2]);
        if (declaredF < 0) t4.add(new Object[]{5810, endW, famCode, 0}); else t4.add(new Object[]{5810, endW, famCode, 0, declaredF, famSource}); f.t.add(t4);
        List<Object[]> t5 = new ArrayList<>(); int allowed = 0, pairsN = 0; for (int s = 0; s < m; s++) for (int t = s; t < m; t++) { pairsN++; List<RationalComplex[][]> T = null;
            for (int u = 0; u < m; u++) for (int conj = 0; conj < 2; conj++) { if (y == null) continue; int sum = y[s] + y[t] + (conj == 0 ? y[u] : -y[u]); if (sum != 0) continue; if (T == null) T = tensor(rep.get(s), rep.get(t));
                int h = BiCayleyStandardModelChain.homDimension(T, conj == 0 ? dual.get(u) : rep.get(u)); if (h > 0) { allowed++; t5.add(new Object[]{15811, s, t, u, conj, h}); } } }
        t5.add(0, new Object[]{5811, pairsN, allowed, 0}); f.t.add(t5);
        List<Object[]> t6 = new ArrayList<>(); t6.add(new Object[]{5812, ideals.size()}); for (int i = 0; i < m; i++) for (int k = 0; k < ideals.size(); k++) { int d = sec.get(i)[2]; int e = Session77Spine.commutantDim(res(ideals.get(k), basis.get(i)), d); int mult = (int) Math.round(Math.sqrt(e)); need(mult * mult == e && d % mult == 0, "isotypic sector"); t6.add(new Object[]{15812, i, k, d / mult, mult}); }
        f.t.add(t6);
        List<Object[]> t7 = new ArrayList<>(); if (y != null) { long trY = 0, trY3 = 0; for (int i = 0; i < m; i++) { long d = sec.get(i)[2], yy = y[i]; trY += d * yy; trY3 += d * yy * yy * yy; } t7.add(new Object[]{5813, trY, trY3});
            for (int k = 0; k < ideals.size(); k++) { Rational t2y = Rational.ZERO, t3v = Rational.ZERO; for (int i = 0; i < m; i++) { RationalComplex[][] T = test(ideals.get(k), basis.get(i)); t2y = t2y.add(re(Qi.trace(Qi.mul(T, T))).multiply(Rational.of(y[i]))); t3v = t3v.add(re(Qi.trace(Qi.mul(Qi.mul(T, T), T)))); } t7.add(new Object[]{15813, k, t2y, t3v}); } }
        f.t.add(t7);
        // ---- table 10 (built here, appended later in order): colour / weak orientation: per ideal k and sector pair (i, j): dim Hom_I(V_i, V_j), dim Hom_I(V_i, V_j*)
        List<Object[]> t10 = new ArrayList<>(); for (int k = 0; k < ideals.size(); k++) for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) { List<RationalComplex[][]> Ri = res(ideals.get(k), basis.get(i)), Rj = res(ideals.get(k), basis.get(j));
            int same = BiCayleyStandardModelChain.homDimension(Ri, Rj), du = BiCayleyStandardModelChain.homDimension(Ri, BiCayleyStandardModelChain.dual(Rj)); t10.add(new Object[]{16089, k, i, j, same, du}); }
        // ---- table 11: ideal Lie data: Killing form of g'' restricted to each ideal (negative definite = compact), centraliser dims of three integer elements (rank upper bound)
        List<Object[]> t11 = new ArrayList<>(); Rational[][][] adj = new Rational[n][][]; for (int a = 0; a < n; a++) { adj[a] = new Rational[n][n]; for (int b = 0; b < n; b++) { Rational[] cc = coords(g, Qi.commutator(g.get(a), g.get(b))); for (int k = 0; k < n; k++) adj[a][k][b] = cc[k]; } }
        for (int k = 0; k < ideals.size(); k++) { List<RationalComplex[][]> I = ideals.get(k); List<Rational[]> ic = new ArrayList<>(); for (RationalComplex[][] x : I) ic.add(coords(g, x)); List<Rational[]> basisI = new ArrayList<>(); RationalEchelon ech = new RationalEchelon(n); for (Rational[] v : ic) if (ech.add(v)) basisI.add(v);
            int d = basisI.size(); Rational[][] K = new Rational[d][d]; for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) K[a][b] = trace(mul(ad(adj, basisI.get(a), n), ad(adj, basisI.get(b), n)));
            int neg = negDef(K) ? 1 : 0; int best = d; long[][] co = {{1, 2, 3, 5, 7, 11, 13, 17}, {3, -1, 4, 1, -5, 9, 2, 6}, {2, 7, 1, 8, 2, 8, 1, 8}};
            for (long[] cc : co) { Rational[] x = new Rational[n]; Arrays.fill(x, Rational.ZERO); for (int a = 0; a < d; a++) for (int j = 0; j < n; j++) x[j] = x[j].add(basisI.get(a)[j].multiply(R(cc[a % cc.length] + a))); Rational[][] A = ad(adj, x, n);
                List<Rational[]> rows = new ArrayList<>(); for (int r = 0; r < n; r++) { Rational[] row = new Rational[d]; for (int a = 0; a < d; a++) { Rational s = Rational.ZERO; for (int j = 0; j < n; j++) s = s.add(A[r][j].multiply(basisI.get(a)[j])); row[a] = s; } rows.add(row); }
                best = Math.min(best, d - rankRows(rows, d)); }
            t11.add(new Object[]{16090, k, d, neg, best}); }
        f.t.add(new ArrayList<>()); f.t.add(new ArrayList<>()); f.t.add(t10); f.t.add(t11); return f; }
    static Rational[][] ad(Rational[][][] adj, Rational[] x, int n) { Rational[][] o = zeros(n, n); for (int a = 0; a < n; a++) { if (x[a].signum() == 0) continue; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (adj[a][i][j].signum() != 0) o[i][j] = o[i][j].add(x[a].multiply(adj[a][i][j])); } return o; }
    /** Negative definiteness of a rational symmetric matrix by exact symmetric elimination (all pivots negative). */
    static boolean negDef(Rational[][] K) { int d = K.length; Rational[][] m = copy(K); for (int i = 0; i < d; i++) { if (m[i][i].signum() >= 0) return false; for (int r = i + 1; r < d; r++) { Rational f = m[r][i].divide(m[i][i]); for (int c = i; c < d; c++) m[r][c] = m[r][c].subtract(f.multiply(m[i][c])); } } return true; }
    static void hashAll(Tables f) { for (int o = 0; o < NOUT; o++) f.sha[o] = sha256(str(f.t.get(o))); }

    // ================================================================== P*-driven runs (T6075)
    static final class Run { String pstar; boolean variantA; int ci = -1, x = -1, y = -1; String selRoute = "NONE"; Tables tab; String[] status = new String[NOUT]; String[] sha = new String[NOUT]; String model = ""; boolean edge; }
    static final String UNDEF = "UNDEFINED", COND = "CONDITIONAL", OK = "DEFINED";
    /** Family code entering table 4: the [FAM] terminal of Session88Family (computed natively). */
    static long famCode() { return Session88Family.terminalCode(); }
    static Run run(Collection<String> pstar, boolean variantA) { Run r = new Run(); Set<String> P = new TreeSet<>(pstar); r.pstar = String.join(",", P); r.variantA = variantA;
        boolean x23a = variantA || P.contains("X23a"); if (P.contains("NPU")) r.selRoute = "NPU"; else if (P.contains("MAX_INSTABILITY")) r.selRoute = "MAX_INSTABILITY->NPU[deg_theorem86]";
        if (!x23a || r.selRoute.equals("NONE")) { Arrays.fill(r.status, UNDEF); Arrays.fill(r.sha, "-"); r.model = !x23a ? "no X23a domain: selector undefined on edges" : "no selection-role atom with an L2-admissible rule: S1 undefined"; return r; }
        // L3 constructor: first complex of U86-BLD with NPU at every vertex and an edge; x = first vertex with a neighbour, y = its first neighbour
        List<Session85Complex.Cx> A = Session86Selection.allCx(); for (int ci = 0; ci < A.size() && r.ci < 0; ci++) { Session85Complex.Cx c = A.get(ci); if (c.edges.isEmpty()) continue; boolean all = true; for (int v = 0; v < c.V.size() && all; v++) all = Session86Selection.npuAt(c, v); if (!all) continue;
            for (int v = 0; v < c.V.size() && r.ci < 0; v++) { List<Integer> nb = Session85Complex.nbrs(c, v); if (!nb.isEmpty()) { r.ci = ci; r.x = v; r.y = nb.get(0); } } }
        need(r.ci >= 0, "no NPU model in U86-BLD"); Session85Complex.Cx c = A.get(r.ci); r.model = c.id + ":" + c.V.get(r.x).name + "-" + c.V.get(r.y).name; r.edge = true;
        BiCayleyStandardModelChain ch = Session88Clifford.chainAt(c.V.get(r.x).p, c.V.get(r.y).p);
        int declared = P.contains("EXT_SEDS3") ? 3 : (P.contains("X_TENSOR_SECT") && P.contains("MULT_F_3") ? 3 : 0), src = P.contains("EXT_SEDS3") ? 1 : (declared == 3 ? 2 : 0);
        Tables t = flowOf(ch, famCode(), declared, src);
        // table 8: S11-ALG graded doublet / triplet of the selector fluctuation carrier (SEL_B field content)
        if (P.contains("SEL_B")) { Session88Clifford.Graded g = Session88Clifford.graded(c.V.get(r.x).p, c.V.get(r.y).p); List<Object[]> t8 = new ArrayList<>(); t8.add(new Object[]{16126, g.n, g.qd, g.idealOnN, g.idealOnQ, g.y6N, g.y6Q, g.splitLc ? 1 : 0, g.splitH ? 1 : 0, g.ext1}); t.t.set(8, t8); }
        // table 9: X_GAUGE link field: identity on every edge of the model (values in G''); trivial witness, counted as such
        if (P.contains("X_GAUGE")) { List<Object[]> t9 = new ArrayList<>(); for (int[] e : c.edges) t9.add(new Object[]{16119, e[0], e[1], 1}); t.t.set(9, t9); }
        hashAll(t); r.tab = t;
        for (int o = 0; o < NOUT; o++) { r.sha[o] = t.sha[o]; r.status[o] = OK; }
        if (!P.contains("SEL_B")) { r.status[8] = UNDEF; r.sha[8] = "-"; }
        if (!P.contains("X_GAUGE")) { r.status[9] = UNDEF; r.sha[9] = "-"; }
        if (!P.contains("X_TENSOR")) for (int o : new int[]{1, 2, 3, 5, 6, 7, 10}) r.status[o] = COND;
        if (declared == 0) r.status[4] = COND;
        return r; }

    // ================================================================== operations
    static List<Run> RUNS; static Map<String, Run> RUNMAP = new LinkedHashMap<>();
    static synchronized List<Run> primary() { if (RUNS != null) return RUNS; List<Run> o = new ArrayList<>(); for (boolean vA : new boolean[]{true, false}) for (List<String> P : Session88Semantics.antichain(vA, false)) { Run r = run(P, vA); o.add(r); RUNMAP.put((vA ? "A:" : "B:") + r.pstar, r); } RUNS = o; return o; }
    static Run reference() { return primary().get(0); }
    public static String[] referenceHashes() { return reference().sha.clone(); }
    static List<Object[]> out(int o) { return Collections.unmodifiableList(reference().tab.t.get(o)); }

    /**
     * T6075, T6077, T6087 ({@code CCDRFinitePath.sm-flow-88}). Input [] or [output 0..11]. Per primary run (both AD-76 variants, every L2-minimal P*):
     * [6075, run, variant (1 = A), P* sha48, complex, x, y, selection route sha48]; [26075, run, output, status (0 undefined, 1 defined, 2 conditional), sha48]; then the rows of the
     * requested table(s) of the reference run (run 0). Header [16075, #runs, #outputs, #outputs identical across all runs].
     */
    public static RationalMatrix smFlow88(RationalVector v) { int[] a = ints(v, "sm-flow-88 takes [] or [output]"); need(a.length <= 1, "sm-flow-88 takes [] or [output]"); if (a.length == 1) need(a[0] >= 0 && a[0] < NOUT, "output 0..11");
        Session69Certificates.Table t = table(); List<Run> R = primary(); int same = 0; for (int o = 0; o < NOUT; o++) { boolean s = true; for (Run r : R) if (!r.sha[o].equals(R.get(0).sha[o]) || !r.status[o].equals(R.get(0).status[o])) s = false; if (s) same++; }
        t.row(16075, R.size(), NOUT, same);
        for (int i = 0; i < R.size(); i++) { Run r = R.get(i); t.row(6075, i, r.variantA, sha48(r.pstar), r.ci, r.x, r.y, sha48(r.selRoute)); for (int o = 0; o < NOUT; o++) t.row(26075, i, o, code(r.status[o]), r.sha[o].equals("-") ? 0 : sha48(r.sha[o])); }
        for (int o = 0; o < NOUT; o++) if (a.length == 0 || a[0] == o) for (Object[] row : reference().tab.t.get(o)) t.row(((Number) row[0]).longValue(), Arrays.copyOfRange(row, 1, row.length)); return t.matrix(); }
    static int code(String s) { return UNDEF.equals(s) ? 0 : OK.equals(s) ? 1 : 2; }

    /**
     * T6076 ({@code CCDRFinitePath.ablation-88}). Input []. For every primary run and every atom of its P*: per output [6076, run, atom sha48, output, verdict]
     * (0 UNCHANGED, 1 CHANGED, 2 UNDEFINED, 3 CONDITIONAL); summary [16076, #runs, #(run, atom) pairs, #cells].
     */
    public static RationalMatrix ablation88(RationalVector v) { noArg(ints(v, "ablation-88 takes []"), "ablation-88"); return Session77Base.cached("s88abl", () -> { Session69Certificates.Table t = table(); List<Run> R = primary(); int pairs = 0, cells = 0;
        for (int i = 0; i < R.size(); i++) { Run r = R.get(i); for (String atom : r.pstar.split(",")) { Set<String> P = new TreeSet<>(Arrays.asList(r.pstar.split(","))); P.remove(atom); Run s = run(P, r.variantA); pairs++;
            for (int o = 0; o < NOUT; o++) { int verdict = ablationVerdict(r, s, o); t.row(6076, i, sha48(atom), o, verdict); cells++; } } }
        t.row(16076, R.size(), pairs, cells); return t.matrix(); }); }
    static int ablationVerdict(Run full, Run abl, int o) { if (UNDEF.equals(abl.status[o]) && !UNDEF.equals(full.status[o])) return 2; if (COND.equals(abl.status[o]) && !COND.equals(full.status[o])) return 3; return abl.sha[o].equals(full.sha[o]) ? 0 : 1; }
    /** Output class (T6077, T6078): 0 DRIVEN_BY_PSTAR (value differs across P* or is created by a P* atom beyond S1 / S2), 1 LOCAL_INVARIANT_OF_A1_ORBIT. */
    static int outputClass(int o) { List<Run> R = primary(); for (Run r : R) if (!r.sha[o].equals(R.get(0).sha[o]) || !r.status[o].equals(R.get(0).status[o])) return 0; return (o == 4 || o == 8 || o == 9) ? 0 : 1; }
}
