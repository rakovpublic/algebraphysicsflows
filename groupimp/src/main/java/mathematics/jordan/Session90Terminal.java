package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 90 Workstreams G and H (T6496-T6530): corrected comparator evidence, STRICT / SPLIT_ALL selection, typed outputs, strata, the dependency DAG and the SST-90 certificate.
 *
 * <p>Status vocabulary codes (prompt section 0.5): 0 PROVEN_AND_IMPLEMENTED, 1 PROVEN_COMPUTER_ASSISTED, 2 PARTIALLY_PROVEN, 3 CONDITIONAL, 4 NUMERICAL, 5 FALSIFIED, 6 NO_GO, 7 NO_GO_SCOPED,
 * 8 UNDERDETERMINED, 9 BLOCKED_WITH_EXACT_REASON, 10 OPEN. Result types: 0 THEOREM, 1 CONDITIONAL_THEOREM, 2 FINITE_EXACT, 3 NUMERICAL_OBSERVATION, 4 COUNTEREXAMPLE, 5 UNDERDETERMINATION, 6 SCOPED_NO_GO,
 * 7 MISSING_INPUT, 8 BLOCKED_VERIFICATION. Provenance: 0 PREMISE, 1 THEOREM, 2 FINITE_COMPUTATION, 3 NUMERICAL_EXPERIMENT, 4 EXTERNAL_COMPARATOR.
 */
public final class Session90Terminal {
    private Session90Terminal() {}
    static final RationalVector E = Session89Local.EMPTY;
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { return Session89Cascade.last(m, tag, c); }
    static final String[] STATUS = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON", "OPEN"};

    /** Named columns of the S89 ablation row (tag 6276): the verdict is column VERDICT of the raw row (column 0 = tag). */
    static final int RUN = 1, ATOM = 2, OUTPUT = 3, VERDICT = 4;
    /**
     * T6496-T6502 ({@code CCDRFinitePath.ablation-recount-90}). Input []. Recount from the raw rows of ablation-89 with named columns: [6499, #rows, #UNCHANGED, #CHANGED, #UNDEFINED, #STATUS, sum = #rows (1/0), equals the in-op totals of row 16276 (1/0)];
     * the S89 writer bug reproduced (counting the OUTPUT column as if it were the verdict) [16499, #output = 0, #output = 1, #output = 2, #output = 3]; per output [26499, output, #UNCHANGED, #CHANGED, #UNDEFINED, #STATUS].
     */
    public static RationalMatrix ablationRecount90(RationalVector v) { noArg(ints(v, "ablation-recount-90 takes []"), "ablation-recount-90"); return tableOf(t -> { RationalMatrix a = Session89Selection.ablation89(E); int n = 0; int[] c = new int[4], bug = new int[4]; Map<Integer, int[]> per = new TreeMap<>();
        for (int r = 0; r < a.rows(); r++) { if (!a.get(r, 0).equals(R(6276))) continue; n++; int vd = a.get(r, VERDICT).numerator().intValue(), out = a.get(r, OUTPUT).numerator().intValue(); c[vd]++; if (out < 4) bug[out]++; per.computeIfAbsent(out, k -> new int[4])[vd]++; }
        boolean sum = c[0] + c[1] + c[2] + c[3] == n; boolean inOp = at(a, 16276, 4) == c[0] && at(a, 16276, 5) == c[1] && at(a, 16276, 6) == c[2] && at(a, 16276, 7) == c[3];
        t.row(6499, n, c[0], c[1], c[2], c[3], sum, inOp); t.row(16499, bug[0], bug[1], bug[2], bug[3]); for (Map.Entry<Integer, int[]> e : per.entrySet()) t.row(26499, e.getKey(), e.getValue()[0], e.getValue()[1], e.getValue()[2], e.getValue()[3]); }); }

    /**
     * T6503-T6505 ({@code CCDRFinitePath.topology-90}). Input []. Betti numbers of the S88 label complex (fam-label-89 row 16322, count column) [6504, degree, b_degree]; [16504, sum, palindromic (1/0), alternating sum];
     * A1 edge graph over F_2 (from orientation-90) [26504, V, E, C, b_1]; S89 diagram arrows re-keyed by the Java ARROWS order [6503, arrow index, sha48(arrow name)].
     */
    public static RationalMatrix topology90(RationalVector v) { noArg(ints(v, "topology-90 takes []"), "topology-90"); return tableOf(t -> { RationalMatrix fl = Session89Fields.famLabel89(E); List<Integer> b = new ArrayList<>();
        for (int r = 0; r < fl.rows(); r++) if (fl.get(r, 0).equals(R(16322))) { int deg = fl.get(r, 1).numerator().intValue(), cnt = fl.get(r, 2).numerator().intValue(); while (b.size() <= deg) b.add(0); b.set(deg, cnt); }
        int sum = 0, alt = 0; boolean pal = true; for (int i = 0; i < b.size(); i++) { t.row(6504, i, b.get(i)); sum += b.get(i); alt += (i % 2 == 0 ? 1 : -1) * b.get(i); if (!b.get(i).equals(b.get(b.size() - 1 - i))) pal = false; } t.row(16504, sum, pal, alt);
        RationalMatrix o = Session90Orientation.orientation90(E); t.row(26504, at(o, 16442, 1), at(o, 16442, 2), at(o, 16442, 3), at(o, 16442, 4)); for (int i = 0; i < Session89Terminal.ARROWS.length; i++) t.row(6503, i, sha48(Session89Terminal.ARROWS[i])); }); }

    /**
     * T6506-T6512 ({@code CCDRFinitePath.selection-90}). Input []. Per policy [6506, policy (0 STRICT governing, 1 SPLIT_ALL comparator), terminal label code, LOCAL, CASCADE, SELECTION, FIELD, FAMILY];
     * sensitivity [6508, layer, differs between the policies (1/0)]; [6509, principal policy is STRICT (1), SPLIT_ALL used in the principal result (0)];
     * comparator v2.1 per category [6511, category, verdict (0 exact, 1 partial, 2 not derived)]; [6512, SM16 exact (1/0), SM15 exact (1/0), global group derived (1/0)].
     */
    public static RationalMatrix selection90(RationalVector v) { noArg(ints(v, "selection-90 takes []"), "selection-90"); return tableOf(t -> { Session89Terminal.Facts f = Session89Terminal.facts();
        t.row(6506, 0, Session89Terminal.code(f.terminal), f.strict[0], f.strict[1], f.strict[2], f.strict[3], f.strict[4]); t.row(6506, 1, Session89Terminal.code(f.alternative), f.split[0], f.split[1], f.split[2], f.split[3], f.split[4]);
        for (int l = 0; l < 5; l++) t.row(6508, l, f.strict[l] != f.split[l]); t.row(6509, 1, 0); Session89Terminal.Cmp c = Session89Terminal.compare(); for (int i = 0; i < c.verdict.length; i++) t.row(6511, i, c.verdict[i]);
        List<String> cat = Arrays.asList(Session89Terminal.CATEGORIES); t.row(6512, c.verdict[cat.indexOf("sm16_multiset")] == 0, c.verdict[cat.indexOf("sm15")] == 0, c.verdict[cat.indexOf("global_group")] == 0); }); }

    // ------------------------------------------------------------------ typed results (T6513-T6519)
    static final class Res { final String id; final int type, prov, status; final String support; Res(String id, int type, int prov, int status, String support) { this.id = id; this.type = type; this.prov = prov; this.status = status; this.support = support; } }
    /** S90 results with statuses computed from the operations (no literal verdicts for computed items). */
    static List<Res> results() { List<Res> o = new ArrayList<>(); RationalMatrix ut = Session90Update.updateTheorem90(E), sf = Session90Spectral.spectralFlag90(E), ab = Session90Spectral.a1Bridge90(E), or = Session90Orientation.orientation90(E),
            pt = Session90Transport.polarTransport90(E), ei = Session90Transport.edgeIntertwiner90(E), fc = Session90Family.familyCarrier90(E), ar = ablationRecount90(E);
        boolean multiple = at(ut, 6404, 1) == 3; o.add(new Res("B.update_law_nonunique", 4, 2, multiple ? 8 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("B.uniqueness_under_AFF", 1, 1, at(ut, 6404, 3) == 1 ? 3 : 10, "EXTRA_MATHEMATICAL_STRUCTURE"));
        o.add(new Res("B.uniqueness_under_BODY", 1, 1, at(ut, 6404, 4) == 1 ? 3 : 10, "EXTRA_MATHEMATICAL_STRUCTURE"));
        o.add(new Res("C.spectral_flag_simple", 0, 1, at(sf, 6408, 1) == at(sf, 6408, 3) && at(sf, 6410, 1) == at(sf, 6410, 2) ? 0 : 2, "NATIVE_DEFINITION"));
        o.add(new Res("C.SFRAME_vs_SEIG1_domain", 2, 2, 1, "EXPLICIT_USER_DECISION"));
        o.add(new Res("C.no_native_bridge", 6, 1, at(ab, 6418, 7) == 0 && at(ab, 6418, 6) == 1 ? 7 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("C.bridge_conditional_on_frame", 1, 1, at(ab, 6429, 1) == 2 ? 3 : 10, "EXTRA_MATHEMATICAL_STRUCTURE"));
        o.add(new Res("D.orientation_torsor", 0, 2, at(or, 6449, 1) == 3 ? 1 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("D.no_equivariant_global_orientation", 6, 1, at(or, 6437, 4) == 0 ? 7 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("E.polar_zero_on_native_edges", 0, 1, at(pt, 6464, 2) == 1 ? 0 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("E.intertwiner_U1_torsor", 2, 2, at(ei, 6473, 1) == 3 ? 1 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("E.native_connection", 7, 1, 9, "MISSING: U(1) torsor section and triangle composition"));
        o.add(new Res("F.family_multiplicity", 5, 1, at(fc, 6494, 1) == 2 ? 8 : 10, "NATIVE_DEFINITION"));
        o.add(new Res("G.ablation_recount", 2, 2, at(ar, 6499, 6) == 1 ? 1 : 9, "NATIVE_DEFINITION"));
        o.add(new Res("H.terminal_STRICT", 1, 1, 3, "EXPLICIT_USER_DECISION")); return o; }
    /** Allowed (type, status) pairs: status 0 needs THEOREM; status 1 needs THEOREM or FINITE_EXACT; status 4 needs NUMERICAL_OBSERVATION; NUMERICAL_OBSERVATION never above 4. */
    static boolean consistent(Res r) { if (r.status == 0) return r.type == 0 && r.prov == 1; if (r.status == 1) return r.type == 0 || r.type == 2; if (r.type == 3) return r.status == 4; return true; }
    /**
     * T6513-T6519 ({@code CCDRFinitePath.typed-output-90}). Input []. Per result [6513, index, id sha48, type, provenance, status, consistent (1/0)]; [16515, #results, #inconsistent, #status 0, #status 3, #status 7, #status 8, #status 9];
     * strata [6516, stratum, count] (0 SIMP3, 1 simple lowest eigenvalue, 2 m = 2, 3 m = 3, 4 S-FRAME = S-EIG-1, 5 unique first fold, 6 U0 next-fold tie, 7 U1 next-fold tie, 8 oriented edges, 9 singular polar edges, 10 |Aut| of a 2-history);
     * transitions [6517, from, to, kind (0 continuous, 1 discontinuous, 2 singular, 3 undefined)]; dependency DAG [6518, from, to, kind (0 proven, 1 conditional, 2 assumed)].
     */
    public static RationalMatrix typedOutput90(RationalVector v) { noArg(ints(v, "typed-output-90 takes []"), "typed-output-90"); return tableOf(t -> { List<Res> R = results(); int bad = 0; int[] st = new int[11];
        for (int i = 0; i < R.size(); i++) { Res r = R.get(i); boolean ok = consistent(r); if (!ok) bad++; st[r.status]++; t.row(6513, i, sha48(r.id), r.type, r.prov, r.status, ok); } t.row(16515, R.size(), bad, st[0], st[3], st[7], st[8], st[9]);
        RationalMatrix sf = Session90Spectral.spectralFlag90(E), uc = Session90Update.updateCandidates90(E), or = Session90Orientation.orientation90(E), pt = Session90Transport.polarTransport90(E), fc = Session90Family.familyCarrier90(E);
        int aut = 0; for (int r = 0; r < fc.rows(); r++) if (fc.get(r, 0).equals(R(6480)) && fc.get(r, 1).equals(R(5)) && fc.get(r, 2).equals(R(2)) && fc.get(r, 3).equals(R(1))) aut = fc.get(r, 6).numerator().intValue();
        int[] strata = {at(sf, 16414, 1), at(sf, 16414, 3), at(sf, 16414, 4), at(sf, 16414, 5), at(sf, 16414, 2), at(uc, 6383, 1), at(uc, 16384, 1), at(uc, 16384, 2), at(pt, 6451, 1), at(pt, 6451, 4), aut};
        for (int i = 0; i < strata.length; i++) t.row(6516, i, strata[i]);
        int[][] tr = {{1, 2, 2}, {2, 3, 2}, {5, 6, 1}, {6, 5, 1}, {8, 9, 3}}; for (int[] x : tr) t.row(6517, x[0], x[1], x[2]);
        for (int[] e : DAG) t.row(6518, e[0], e[1], e[2]); }); }
    static final String[] NODES = {"B update law", "C spectral flag", "C A1 bridge", "D orientation", "E transport", "F family carrier", "G selection", "H terminal"};
    static final int[][] DAG = {{0, 1, 1}, {1, 2, 2}, {2, 3, 0}, {2, 4, 0}, {3, 4, 1}, {2, 5, 0}, {0, 5, 1}, {6, 7, 1}, {3, 7, 1}, {4, 7, 1}, {5, 7, 1}};

    /** T6503, T6522 ({@code CCDRFinitePath.cascade-diagram-90}). Input []. Per S89 arrow (Java ARROWS order) [6522, arrow, S90 status code, source op sha48]; every status is computed from an operation, none is a literal. */
    public static RationalMatrix cascadeDiagram90(RationalVector v) { noArg(ints(v, "cascade-diagram-90 takes []"), "cascade-diagram-90"); return tableOf(t -> { RationalMatrix ct = Session89Cascade.cascadeTerminal89(E), sf = Session90Spectral.spectralFlag90(E), ut = Session90Update.updateTheorem90(E),
            ab = Session90Spectral.a1Bridge90(E), or = Session90Orientation.orientation90(E), ei = Session90Transport.edgeIntertwiner90(E), fc = Session90Family.familyCarrier90(E), hg = Session89Fields.higgsTerminal89(E); Session89Terminal.Facts f = Session89Terminal.facts();
        int[] s = {at(sf, 16414, 2) == at(sf, 16414, 1) ? 0 : 3, at(ut, 6404, 2) == 2 ? 8 : 0, at(ct, 6244, 3) == 2 ? 3 : 0, at(ut, 6403, 3) > 0 ? 7 : 0, at(ab, 6429, 1) == 2 ? 3 : 0, at(ab, 6425, 2) == at(ab, 6425, 1) ? 0 : 3,
                at(or, 6449, 1) == 3 ? 7 : 0, at(ct, 6244, 6) == 1 ? 0 : 3, f.local == 0 ? 3 : 10, at(ei, 6473, 1) == 3 ? 9 : 0, at(hg, 6296, 5) == 4 ? 10 : 3, at(fc, 6494, 1) == 2 ? 8 : 0};
        String[] src = {"spectral-flag-90", "update-theorem-90", "cascade-terminal-89", "update-theorem-90", "a1-bridge-90", "a1-bridge-90", "orientation-90", "cascade-terminal-89", "local-sm-89", "edge-intertwiner-90", "higgs-terminal-89", "family-carrier-90"};
        for (int i = 0; i < Session89Terminal.ARROWS.length; i++) t.row(6522, i, s[i], sha48(src[i])); }); }

    /**
     * T6521-T6528 ({@code CCDRFinitePath.sst90-certificate}). Input []. Layer codes (status vocabulary) [6528, B update, C spectral flag, C bridge, D orientation (native section), E transport (connection), F family, STRICT terminal code, SPLIT_ALL terminal code];
     * residual premises [16528, index, origin code, sha48(name)]; [26528, #residual premises, #adopted (0), terminal promoted relative to S89 (0)].
     */
    public static RationalMatrix sst90Certificate(RationalVector v) { noArg(ints(v, "sst90-certificate takes []"), "sst90-certificate"); return tableOf(t -> { List<Res> R = results(); Map<String, Integer> s = new HashMap<>(); for (Res r : R) s.put(r.id, r.status); Session89Terminal.Facts f = Session89Terminal.facts();
        t.row(6528, s.get("B.update_law_nonunique"), s.get("C.spectral_flag_simple"), s.get("C.bridge_conditional_on_frame"), s.get("D.no_equivariant_global_orientation"), s.get("E.native_connection"), s.get("F.family_multiplicity"), Session89Terminal.code(f.terminal), Session89Terminal.code(f.alternative));
        for (int i = 0; i < RESIDUAL.length; i++) t.row(16528, i, Integer.parseInt(RESIDUAL[i][1]), sha48(RESIDUAL[i][0])); t.row(26528, RESIDUAL.length, 0, 0); }); }
    /** Residual premises of the S90 chain with origin codes (0 CCDR_HARD_CORE, 1 NATIVE_DEFINITION, 2 DERIVED, 3 EXPLICIT_USER_DECISION, 4 COMPARATOR_ASSUMPTION, 5 EXTRA_MATHEMATICAL_STRUCTURE, 6 NUMERICAL_CONJECTURE). */
    static final String[][] RESIDUAL = {{"STATE_TYPE[mu_k independent transported component (AFF) vs body-determined (BODY)]", "5"}, {"S-FRAME selector (AD-58)", "3"}, {"S-EIG-1 simple lowest eigenvalue on the cell", "5"},
            {"D_FOLD = Lagrangian real structure / frame iota in U(5)/O(5)", "5"}, {"ORIENTATION section of Or(Lambda^2 z_e) (AD-100)", "3"}, {"X_GAUGE section of the U(1) intertwiner torsor (AD-101)", "3"}, {"triangle plane coherence Q_y^(yx) = Q_y^(yz)", "5"},
            {"family multiplicity", "5"}, {"comparator v2.1 target data", "4"}, {"one dimension per fold, local asynchronous chi -> 1", "0"}};

    /** T6529, T6530 ({@code CCDRFinitePath.export-session90}). Input []. [6530, #S90 ops digested, sha48 of each S90 op output (16)]; [16530, next task 6531]. */
    public static RationalMatrix exportSession90(RationalVector v) { noArg(ints(v, "export-session90 takes []"), "export-session90"); return tableOf(t -> { List<RationalMatrix> M = Arrays.asList(Session90Update.cascadeState90(E), Session90Update.updateCandidates90(E), Session90Update.updateAxioms90(E), Session90Update.updateTheorem90(E),
            Session90Spectral.spectralFlag90(E), Session90Spectral.a1Bridge90(E), Session90Orientation.orientation90(E), Session90Transport.polarTransport90(E), Session90Transport.edgeIntertwiner90(E), Session90Family.familyCarrier90(E), ablationRecount90(E), topology90(E), selection90(E), typedOutput90(E), cascadeDiagram90(E), sst90Certificate(E));
        Object[] r = new Object[M.size() + 1]; r[0] = M.size(); for (int i = 0; i < M.size(); i++) r[i + 1] = sha48(digest(M.get(i))); t.row(6530, r); t.row(16530, 6531); }); }
    static String digest(RationalMatrix m) { StringBuilder b = new StringBuilder(); for (int i = 0; i < m.rows(); i++) { for (int j = 0; j < m.columns(); j++) b.append(m.get(i, j)).append(','); b.append(';'); } return b.toString(); }
}
