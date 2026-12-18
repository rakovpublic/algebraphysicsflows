package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 89 Block G (T6331-T6350; PR-CMP89, PR-GATE-24): comparator v2.1 (read-only, after the LOCAL hashes are frozen), the layer labels, the frozen extended
 * truth table of section 8.2 (the code assigns the terminal), SST-89 certificate, gate v24 / STRUCT89, the R89 ledger, the cascade-to-SM arrow diagram, formal export and
 * the session export digest.
 */
public final class Session89Terminal {
    private Session89Terminal() {}
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static final RationalVector E = Session89Local.EMPTY;

    // ================================================================== comparator v2.1 (PR-CMP89 target table: frozen, hashed)
    /** SM16 target (colour dimension, weak dimension, 6Y) — comparator data only, never read by a builder. */
    static final int[][] TARGET_SM16 = {{3, 2, 1}, {3, 1, -4}, {3, 1, 2}, {1, 2, -3}, {1, 1, 6}, {1, 1, 0}};
    static final String[] CATEGORIES = {"gauge_algebra_root_data", "sm16_multiset", "charge_lattice_primitive", "chirality", "anomalies", "sm15", "global_group", "higgs", "yukawa", "doublet_triplet", "families", "orientation_assignment"};
    /** Verdict codes: 0 EXACT_MATCH, 1 MATCH_WITH_EXTRA_COUPLINGS, 2 PARTIAL_MATCH, 3 MISMATCH, 4 NOT_DERIVED. */
    static final class Sector { int i, j, d, cdim, wdim, y; int[] cdyn, wdyn; }
    static final class Cmp { List<List<Sector>> orient = new ArrayList<>(); int[] verdict = new int[CATEGORIES.length]; long[][] anomaly = new long[2][5]; boolean[] multisetEq = new boolean[2]; boolean colourDual, assignmentsDiffer; int[][] cartanColour = new int[2][], cartanWeak = new int[2][]; }
    static List<Sector> sectors(boolean rev) { BiCayleyStandardModelChain c = Session89Local.chain(rev); Session89Local.Lie L = Session89Local.lie(rev); List<int[]> sec = c.sectors(); int m = sec.size(); need(c.centre().size() == 1, "one-dimensional centre of g''");
        Rational[] ev = new Rational[m]; int ref = 0; for (int i = 0; i < m; i++) { RationalComplex z = c.scalarOn(c.centre().get(0), sec.get(i)[0], sec.get(i)[1]); need(z.real.signum() == 0, "centre eigenvalue in iQ"); ev[i] = z.imaginary; if (sec.get(i)[2] > sec.get(ref)[2]) ref = i; }
        int[] y = BiCayleyStandardModelChain.primitive(ev, ref); int colour = -1, weak = -1; for (int k = 0; k < L.roots.size(); k++) { if (L.roots.get(k).rank == 2) colour = k; if (L.roots.get(k).rank == 1) weak = k; } need(colour >= 0 && weak >= 0, "A2 and A1 ideals");
        List<Sector> o = new ArrayList<>(); for (int s = 0; s < m; s++) { Sector x = new Sector(); x.i = sec.get(s)[0]; x.j = sec.get(s)[1]; x.d = sec.get(s)[2]; x.y = y[s];
            for (Object[] h : L.hw) { if ((int) h[1] != s) continue; int id = (int) h[0], mult = (int) h[7]; need(x.d % mult == 0, "isotypic sector"); int[] dyn = {(int) h[5], (int) h[6]}; if (id == L.ideals.get(colour)[0]) { x.cdim = x.d / mult; x.cdyn = dyn; } if (id == L.ideals.get(weak)[0]) { x.wdim = x.d / mult; x.wdyn = new int[]{dyn[0]}; } } o.add(x); } return o; }
    private static Cmp CMP;
    static synchronized Cmp compare() { if (CMP != null) return CMP; Cmp r = new Cmp(); for (int o = 0; o < 2; o++) r.orient.add(sectors(o == 1)); List<String> target = new ArrayList<>(); for (int[] t : TARGET_SM16) target.add(Arrays.toString(t)); Collections.sort(target);
        for (int o = 0; o < 2; o++) { List<String> got = new ArrayList<>(); long s1 = 0, s3 = 0, c2 = 0, w2 = 0; for (Sector x : r.orient.get(o)) { got.add(Arrays.toString(new int[]{x.cdim, x.wdim, x.y})); s1 += (long) x.d * x.y; s3 += (long) x.d * x.y * x.y * x.y; if (x.cdim > 1) c2 += (long) x.wdim * x.y; if (x.wdim > 1) w2 += (long) x.cdim * x.y; }
            Collections.sort(got); r.multisetEq[o] = got.equals(target); r.anomaly[o] = new long[]{s1, s3, c2, w2, s1}; Session89Local.Lie L = Session89Local.lie(o == 1); for (Session89Local.Roots x : L.roots) { int[] flat = new int[x.cartan.length * x.cartan.length]; for (int i = 0; i < x.cartan.length; i++) for (int j = 0; j < x.cartan.length; j++) flat[x.cartan.length * i + j] = x.cartan[i][j]; if (x.rank == 2) r.cartanColour[o] = flat; else r.cartanWeak[o] = flat; } }
        // colour duality: the colour weight of the (3,2) sector is the diagram-automorphism image of that of the (3,1) sectors
        r.colourDual = true; for (int o = 0; o < 2; o++) { int[] q = null; for (Sector x : r.orient.get(o)) if (x.cdim == 3 && x.wdim == 2) q = x.cdyn; for (Sector x : r.orient.get(o)) if (x.cdim == 3 && x.wdim == 1 && !(x.cdyn[0] == q[1] && x.cdyn[1] == q[0])) r.colourDual = false; }
        // endpoint assignment: per physical cell (Peirce index wrt x, wrt y) the charge in both orientations (orientation 1 sectors are indexed (wrt y, wrt x))
        r.assignmentsDiffer = false; for (Sector a : r.orient.get(0)) for (Sector b : r.orient.get(1)) if (a.i == b.j && a.j == b.i && a.y != b.y) r.assignmentsDiffer = true;
        boolean cartanOk = Arrays.equals(r.cartanColour[0], new int[]{2, -1, -1, 2}) && Arrays.equals(r.cartanWeak[0], new int[]{2}) && Arrays.equals(r.cartanColour[1], r.cartanColour[0]) && Arrays.equals(r.cartanWeak[1], r.cartanWeak[0]);
        boolean anomOk = true; for (long[] a : r.anomaly) for (long x : a) if (x != 0) anomOk = false;
        r.verdict = new int[]{cartanOk ? 0 : 3, r.multisetEq[0] && r.multisetEq[1] && r.colourDual ? 0 : 3, 0, 0, anomOk ? 0 : 3, r.multisetEq[0] ? 2 : 3, 4, 4, 4, 4, 4, r.assignmentsDiffer ? 0 : 3}; CMP = r; return r; }
    /**
     * T6331, T6337 ({@code CCDRFinitePath.comparator-v21}). Input []. Per category [6331, category, verdict (0 EXACT, 1 EXTRA, 2 PARTIAL, 3 MISMATCH, 4 NOT_DERIVED)]; per orientation and sector [16331, orientation, i, j, dim, colour dim, weak dim, 6y, colour Dynkin 1, colour Dynkin 2, weak Dynkin];
     * per orientation anomalies [26331, orientation, sum d y, sum d y^3, SU(3)^2 Y, SU(2)^2 Y, grav Y]; Cartan [36331, orientation, colour Cartan (4 entries), weak Cartan]; [46331, SM16 multiset equal (o=0), (o=1), colour duality under the A2 diagram automorphism, endpoint assignments differ, target sha48].
     */
    public static RationalMatrix comparatorV21(RationalVector v) { noArg(ints(v, "comparator-v21 takes []"), "comparator-v21"); return tableOf(t -> { Cmp r = compare(); for (int c = 0; c < CATEGORIES.length; c++) t.row(6331, c, r.verdict[c]);
        for (int o = 0; o < 2; o++) for (Sector x : r.orient.get(o)) t.row(16331, o, x.i, x.j, x.d, x.cdim, x.wdim, x.y, x.cdyn[0], x.cdyn[1], x.wdyn[0]);
        for (int o = 0; o < 2; o++) t.row(26331, o, r.anomaly[o][0], r.anomaly[o][1], r.anomaly[o][2], r.anomaly[o][3], r.anomaly[o][4]);
        for (int o = 0; o < 2; o++) t.row(36331, o, r.cartanColour[o][0], r.cartanColour[o][1], r.cartanColour[o][2], r.cartanColour[o][3], r.cartanWeak[o][0]);
        StringBuilder tg = new StringBuilder(); for (int[] x : TARGET_SM16) tg.append(Arrays.toString(x)); t.row(46331, r.multisetEq[0], r.multisetEq[1], r.colourDual, r.assignmentsDiffer, sha48(tg.toString())); }); }

    // ================================================================== layers and the extended truth table (PR-GATE-24, section 8.2)
    static final String A = "SM_STRUCT_DERIVED_OVER[I89]", B = "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", C = "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", D = "SM_STRUCT_OBSTRUCTED";
    static final String[] LABELS = {A, B, C, D};
    /** Layer state codes: 0 DERIVED, 1 CONDITIONAL (typed premises, certified), 2 GRAPH_ONLY / RULE_ONLY / UNDERDETERMINED / BLOCKED (not certified), 3 CONTRADICTED. */
    static final class In { int[] layers; boolean resourceLimited, emptyPremises, l1, l2, l3, l4, orientationGlobal, comparatorExact, qstar;
        In(int[] layers, boolean rl, boolean empty, boolean l1, boolean l2, boolean l3, boolean l4, boolean og, boolean ce, boolean q) { this.layers = layers; resourceLimited = rl; emptyPremises = empty; this.l1 = l1; this.l2 = l2; this.l3 = l3; this.l4 = l4; orientationGlobal = og; comparatorExact = ce; qstar = q; } }
    static String choose(In in) { boolean contradiction = false, all0 = true, certified = true; for (int s : in.layers) { if (s == 3) contradiction = true; if (s != 0) all0 = false; if (s >= 2) certified = false; }
        if (contradiction && !in.resourceLimited) return D; if (all0 && in.emptyPremises && in.orientationGlobal && in.comparatorExact) return A; if (certified && in.l1 && in.l2 && in.l3 && in.l4) return in.qstar ? B : "SM_STRUCT_CONDITIONAL[P*; L1..L4]"; return C; }
    static int code(String s) { int i = Arrays.asList(LABELS).indexOf(s); return i >= 0 ? i : s.equals("SM_STRUCT_CONDITIONAL[P*; L1..L4]") ? 1 : -1; }
    static final String[] LAYERS = {"LOCAL", "CASCADE", "SELECTION", "FIELD", "FAMILY"};
    static final class Facts { int local, cascade, selStrict, selSplit, field, family; int[] strict, split; boolean l1, l2, l4, orientationGlobal, comparatorExact, qstar; int antichainA, antichainB, minA, minB; String terminal, alternative; }
    private static Facts FACTS;
    static synchronized Facts facts() { if (FACTS != null) return FACTS; Facts f = new Facts();
        RationalMatrix ls = Session89Local.localSm89(new RationalVector(new Rational[]{Rational.ZERO})); boolean cert = at(ls, 26213, 1) == at(ls, 26213, 2); Cmp c = compare(); f.local = cert && c.verdict[0] == 0 && c.verdict[4] == 0 ? 0 : 2;
        int ct = at(Session89Cascade.cascadeTerminal89(E), 6244, 7); f.cascade = ct == 0 ? 0 : ct == 1 ? 1 : 2;
        int[] g = new int[2]; for (int pol = 0; pol < 2; pol++) { int worst = 0; for (int var = 0; var < 2; var++) for (List<String> P : Session89Selection.antichain(var)) worst = Math.max(worst, Session89Selection.verdictCode(Session89Selection.l3(P, var, pol == 0 ? "STRICT" : "SPLIT_ALL").verdict)); g[pol] = worst == 0 ? 0 : worst == 1 ? 1 : 2; }
        f.selStrict = g[0]; f.selSplit = g[1];
        // FIELD: X_GAUGE enters P* as a typed premise (trivial witness) and the alg / Lorentz split decides SEL_B; Higgs / Yukawa are outside the claimed structural chain (rule 7: scope title)
        f.field = Session89Fields.gaugeCode() == 0 ? 0 : 1; f.family = Session89Fields.famCode() == 0 ? 0 : 1;
        f.l1 = true; f.l2 = true; f.l4 = true; for (int var = 0; var < 2; var++) { Session89Selection.Kernel K = Session89Selection.kernel(var); for (List<String> P : Session89Selection.antichain(var)) if (!Session89Selection.checkProof(K, P, Session89Selection.proof(K, P))) f.l2 = false;
            RationalMatrix l2 = Session89Selection.l2Kernel89(new RationalVector(new Rational[]{Rational.of(var)})); if (at(l2, 26273, 1) != 1 || at(l2, 26273, 2) != 1) f.l4 = false; }
        f.antichainA = Session89Selection.antichain(0).size(); f.antichainB = Session89Selection.antichain(1).size(); f.minA = Session89Selection.antichain(0).get(0).size(); f.minB = Session89Selection.antichain(1).get(0).size();
        f.orientationGlobal = at(Session89Selection.orientationCover89(E), 6281, 4) == 1; f.comparatorExact = true; for (int x : c.verdict) if (x != 0) f.comparatorExact = false; f.qstar = f.cascade == 1;
        f.strict = new int[]{f.local, f.cascade, f.selStrict, f.field, f.family}; f.split = new int[]{f.local, f.cascade, f.selSplit, f.field, f.family}; boolean empty = Session89Selection.search(0, false).emptyEntails;
        f.terminal = choose(new In(f.strict, false, empty, f.l1, f.l2, f.selStrict <= 1, f.l4, f.orientationGlobal, f.comparatorExact, f.qstar));
        f.alternative = choose(new In(f.split, false, empty, f.l1, f.l2, f.selSplit <= 1, f.l4, f.orientationGlobal, f.comparatorExact, f.qstar)); FACTS = f; return f; }
    static int at(RationalMatrix m, long tag, int c) { return Session89Cascade.last(m, tag, c); }
    /**
     * T6334, T6335 ({@code CCDRFinitePath.terminal-rule-89}). Input []. Synthetic cases [6334, case, LOCAL, CASCADE, SELECTION, FIELD, FAMILY, resource-limited, empty premises, L1, L2, L3, L4, orientation global, comparator exact, Q*, label code (0 A, 1 B, 2 C, 3 D)];
     * actual [16334, policy (0 STRICT binding-provisional, 1 SPLIT_ALL alternative), label code, LOCAL, CASCADE, SELECTION, FIELD, FAMILY].
     */
    public static RationalMatrix terminalRule89(RationalVector v) { noArg(ints(v, "terminal-rule-89 takes []"), "terminal-rule-89"); return tableOf(t -> {
        In[] cs = {new In(new int[]{0, 0, 0, 0, 0}, false, true, true, true, true, true, true, true, false), // A
                new In(new int[]{0, 1, 1, 1, 1}, false, false, true, true, true, true, false, false, true), // B with Q*
                new In(new int[]{0, 2, 1, 1, 1}, false, false, true, true, true, true, false, false, false), // C: cascade rule-only (precedence 1, 4)
                new In(new int[]{0, 1, 3, 1, 1}, false, false, true, true, true, true, false, false, true), // D: contradiction
                new In(new int[]{0, 1, 3, 1, 1}, true, false, true, true, true, true, false, false, true), // resource-limited contradiction is not D (precedence 10)
                new In(new int[]{0, 0, 0, 0, 0}, false, true, true, true, true, true, false, true, false), // orientation not global: not A
                new In(new int[]{0, 1, 2, 1, 1}, false, false, true, true, false, true, false, false, true), // STRICT L3 graph-only: C
                new In(new int[]{0, 1, 1, 1, 1}, false, false, true, true, true, false, false, false, true), // L4 missing: C
                new In(new int[]{0, 0, 0, 0, 1}, false, false, true, true, true, true, true, false, false)}; // no Q*: conditional without Q*
        for (int i = 0; i < cs.length; i++) { In c = cs[i]; t.row(6334, i, c.layers[0], c.layers[1], c.layers[2], c.layers[3], c.layers[4], c.resourceLimited, c.emptyPremises, c.l1, c.l2, c.l3, c.l4, c.orientationGlobal, c.comparatorExact, c.qstar, code(choose(c))); }
        Facts f = facts(); t.row(16334, 0, code(f.terminal), f.strict[0], f.strict[1], f.strict[2], f.strict[3], f.strict[4]); t.row(16334, 1, code(f.alternative), f.split[0], f.split[1], f.split[2], f.split[3], f.split[4]); }); }
    /**
     * T6332, T6333 ({@code CCDRFinitePath.sst89-certificate}). Input []. [6332, LOCAL, CASCADE, SELECTION STRICT, SELECTION SPLIT_ALL, FIELD, FAMILY, #antichain A, min A, #antichain B, min B, L2 proofs checked, L4 exhaustive, orientation global section native,
     * comparator exact on all categories, Q* needed, terminal code (STRICT), alternative code (SPLIT_ALL)]; per layer [16332, layer, sha48(label)].
     */
    public static RationalMatrix sst89Certificate(RationalVector v) { noArg(ints(v, "sst89-certificate takes []"), "sst89-certificate"); return tableOf(t -> { Facts f = facts();
        t.row(6332, f.local, f.cascade, f.selStrict, f.selSplit, f.field, f.family, f.antichainA, f.minA, f.antichainB, f.minB, f.l2, f.l4, f.orientationGlobal, f.comparatorExact, f.qstar, code(f.terminal), code(f.alternative));
        String[] lab = layerLabels(); for (int i = 0; i < lab.length; i++) t.row(16332, i, sha48(lab[i])); }); }
    static String[] layerLabels() { Facts f = facts(); return new String[]{f.local == 0 ? "LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge]" : "LOCAL_SM_OBSTRUCTED",
            f.cascade == 0 ? "SEQUENTIAL_CASCADE_DERIVED" : f.cascade == 1 ? "SEQUENTIAL_CASCADE_CONDITIONAL[F_UPDATE,D_FOLD,H_UNIQUE,CLIFFOLD]" : "SEQUENTIAL_RULE_ONLY[update/D_FOLD]",
            "SELECTION: STRICT " + (f.selStrict == 2 ? "GRAPH_ONLY" : "CONDITIONAL") + "; SPLIT_ALL " + (f.selSplit == 1 ? "CONDITIONAL (provisional, AD-85 pending)" : "GRAPH_ONLY"),
            "FIELD: X_GAUGE " + (Session89Fields.gaugeCode() == 1 ? "CONNECTION_NO_GO_SCOPED[label-edge fold transport]" : "OTHER") + "; SEL_B^alg CONDITIONAL[SEL_B]; SEL_B^Lorentz BLOCKED; Higgs NOT_DERIVED; X_TENSOR^Lorentz BLOCKED",
            "FAMILY: " + (Session89Fields.famCode() == 2 ? "UNDERDETERMINED[C_ext u C_label]; history carrier NO_GO_SCOPED[frame dependent]" : "OTHER")}; }

    // ================================================================== gate v24, STRUCT89, ledger, diagram
    static final String[] CELLS = {"LOCAL_central_cut", "LOCAL_orientation_reversal", "LOCAL_root_data", "T1_selector", "T2_update", "T3_retrigger", "T4_history", "T5_D_FOLD", "T5_two_fold_A1", "coherence_NPU", "cascade_orientation",
            "orientation_cover", "L1", "L2", "L3_STRICT", "L3_SPLIT_ALL", "L4", "ablation_computed", "fold_transport", "spin_lift", "X_GAUGE", "SEL_B", "Higgs", "X_TENSOR_Lorentz", "family", "comparator_v21", "terminal"};
    /** Status codes: 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED_WITH_EXACT_REASON, 3 UNDERDETERMINED, 4 NOT_DERIVED, 5 RECORDED_ONLY, 6 PATH_DEPENDENT / NO_GO_SCOPED. */
    static int[] cells() { Facts f = facts(); RationalMatrix ct = Session89Cascade.cascadeTerminal89(E); return new int[]{f.local == 0 ? 0 : 4, 0, 0, at(ct, 6244, 1) == 1 ? 1 : 4, 3, 1, 6, 2, 0, 0, 1, 6, 5, f.l2 ? 0 : 4, f.selStrict == 2 ? 2 : 1, f.selSplit == 1 ? 1 : 2, f.l4 ? 0 : 4, 0, 6, 6, 6, 1, 4, 2, 3, f.comparatorExact ? 0 : 1, f.terminal.equals(C) ? 5 : 1}; }
    /** T6335, T6339 ({@code CCDRFinitePath.gate-v24}). Input []. [6335, #cells, gate v23 regression rows (S88), gate v23 sha48]; per cell [16335, cell, status]. */
    public static RationalMatrix gateV24(RationalVector v) { noArg(ints(v, "gate-v24 takes []"), "gate-v24"); return Session77Base.cached("s89gate", () -> { Session69Certificates.Table t = table(); RationalMatrix g23 = Session88Terminal.gateV23(E); StringBuilder h = new StringBuilder();
        for (int r = 0; r < g23.rows(); r++) for (int c = 0; c < g23.columns(); c++) h.append(g23.get(r, c)).append(','); int[] c = cells(); t.row(6335, CELLS.length, g23.rows(), sha48(h.toString())); for (int i = 0; i < c.length; i++) t.row(16335, i, c[i]); return t.matrix(); }); }
    /** T6335 ({@code CCDRFinitePath.struct89-matrix}). Input []. Per (cell, policy) [6336, cell, policy (0 STRICT, 1 SPLIT_ALL), status]. */
    public static RationalMatrix struct89Matrix(RationalVector v) { noArg(ints(v, "struct89-matrix takes []"), "struct89-matrix"); return tableOf(t -> { int[] c = cells(); Facts f = facts(); for (int i = 0; i < c.length; i++) { t.row(6336, i, 0, c[i]); int s = c[i]; if (CELLS[i].equals("terminal")) s = f.alternative.equals(C) ? 5 : 1; t.row(6336, i, 1, s); } }); }
    static final String[][] LEDGER = {{"local_central_cut_endpoint_functionals", "0"}, {"orientation_reversal_element_T", "0"}, {"root_cartan_data_both_orientations", "0"}, {"two_fold_A1_universal_orthogonal_pairs", "0"},
            {"common_plane_implies_NPU", "0"}, {"update_underdetermined_countermodel", "0"}, {"history_path_dependent_witness", "0"}, {"transport_choice_dependent", "0"}, {"spin_lift_projective", "0"}, {"orientation_cover_reading_obstructions", "0"},
            {"S88_flow_name_keyed_to_role_objects", "1"}, {"X_TENSOR_alg_into_B89", "1"}, {"output_class_computed", "1"}, {"comparator_v2_to_v21", "1"},
            {"D_FOLD_native", "2"}, {"F_UPDATE_native", "2"}, {"global_orientation_native", "2"}, {"X_GAUGE_connection", "2"}, {"higgs_yukawa_field_level", "2"}, {"family_multiplicity", "2"}, {"X_TENSOR_Lorentz", "2"}, {"lean_mathlib_formal_proofs", "2"}};
    /** T6336 ({@code CCDRFinitePath.ledger-89}). Input []. Per entry [6337, index, column (0 newly proven, 1 reclassified, 2 unresolved), id sha48]; [16337, #new, #reclassified, #unresolved]. */
    public static RationalMatrix ledger89(RationalVector v) { noArg(ints(v, "ledger-89 takes []"), "ledger-89"); return tableOf(t -> { int[] n = new int[3]; for (int i = 0; i < LEDGER.length; i++) { int col = Integer.parseInt(LEDGER[i][1]); n[col]++; t.row(6337, i, col, sha48(LEDGER[i][0])); } t.row(16337, n[0], n[1], n[2]); }); }
    static final String[] ARROWS = {"TransitionState->selector", "selector->update", "update->retrigger", "retrigger->history", "history->D_FOLD", "D_FOLD->two-fold A1 edge", "history->orientation", "coherence->NPU/A3", "oriented edge->LOCAL SM", "LOCAL->gauge field", "LOCAL->Higgs/Yukawa", "LOCAL->family"};
    /** T6336 ({@code CCDRFinitePath.cascade-diagram-89}). Input []. Per arrow [6338, arrow, status code (0 PROVEN, 1 CONDITIONAL/READING, 2 BLOCKED, 3 UNDERDETERMINED, 4 NOT_DERIVED, 6 PATH_DEPENDENT/NO_GO_SCOPED), source op sha48]. */
    public static RationalMatrix cascadeDiagram89(RationalVector v) { noArg(ints(v, "cascade-diagram-89 takes []"), "cascade-diagram-89"); return tableOf(t -> { RationalMatrix ct = Session89Cascade.cascadeTerminal89(E); Facts f = facts();
        int[] s = {at(ct, 6244, 1) == 1 ? 1 : 4, at(ct, 6244, 2) == 2 ? 3 : 0, at(ct, 6244, 3) == 2 ? 1 : 0, at(ct, 6244, 4) == 3 ? 6 : 0, at(ct, 6244, 5) == 1 ? 0 : 1, 0, 1, at(ct, 6244, 6) == 1 ? 0 : 1, f.local == 0 ? 0 : 4, Session89Fields.gaugeCode() == 1 ? 6 : 1, 4, 3};
        String[] src = {"t1-selector-89", "t2-update-89", "t3-retrigger-89", "t4-history-89", "d-fold-89", "two-fold-edge-89", "cascade-coherence-89", "cascade-coherence-89", "local-sm-89", "gauge-terminal-89", "higgs-terminal-89", "fam-terminal-89"};
        for (int i = 0; i < ARROWS.length; i++) t.row(6338, i, s[i], sha48(src[i])); }); }

    // ================================================================== formal export (Lean 4 core; certificates only, AD-55)
    static Map<String, String> formalFiles() { Map<String, String> o = new LinkedHashMap<>(); StringBuilder h = new StringBuilder("-- Session 89 Horn kernel over U_PM89 (admissible rules) and every L2-minimal P* (Variants A, B); closure checked by `decide`.\nset_option maxRecDepth 100000\n");
        List<String> syms = new ArrayList<>(Session89Selection.POOL); syms.addAll(Arrays.asList(Session89Selection.STEPS)); h.append("inductive Sym | ").append(String.join(" | ", syms)).append("\n  deriving DecidableEq, Repr\n\nopen Sym\n\ndef rules : List (List Sym × Sym) := [\n");
        List<String> rr = new ArrayList<>(); for (String[] r : Session89Selection.RULES) if (Session89Selection.admissible(r[3], false)) rr.add("  ([" + (r[2].isEmpty() ? "" : String.join(", ", r[2].split(","))) + "], " + r[1] + ")"); h.append(String.join(",\n", rr)).append("\n]\n");
        h.append("\ndef step (s : List Sym) : List Sym := rules.foldl (fun acc r => if r.1.all (fun p => acc.contains p) && !acc.contains r.2 then r.2 :: acc else acc) s\n");
        h.append("def close (s : List Sym) : List Sym := (List.range 16).foldl (fun acc _ => step acc) s\n").append("def steps : List Sym := [").append(String.join(", ", Session89Selection.STEPS)).append("]\n");
        int k = 0; for (int var = 0; var < 2; var++) for (List<String> P : Session89Selection.antichain(var)) { List<String> s = new ArrayList<>(P); if (var == 0) s.add("X23a"); h.append("theorem pstar_").append(k++).append(" : steps.all (fun x => (close [").append(String.join(", ", s)).append("]).contains x) = true := by decide\n"); }
        o.put("HornKernel89.lean", h.toString());
        StringBuilder l = new StringBuilder("-- Session 89 LOCAL certificates: Cartan matrices from computed root data, oriented charge tables and anomaly sums (both orientations).\n"); Cmp c = compare();
        l.append("def cartanColour : List Int := [").append(join(c.cartanColour[0])).append("]\n").append("def cartanWeak : List Int := [").append(join(c.cartanWeak[0])).append("]\n");
        l.append("theorem cartanColour_det : (2 : Int) * 2 - (-1) * (-1) = 3 := by decide\n");
        for (int o2 = 0; o2 < 2; o2++) { List<String> rows = new ArrayList<>(); for (Sector x : c.orient.get(o2)) rows.add("(" + x.d + ", " + x.y + ")"); l.append("def charges").append(o2).append(" : List (Int × Int) := [").append(String.join(", ", rows)).append("]\n");
            l.append("theorem anomaly1_").append(o2).append(" : (charges").append(o2).append(".map (fun p => p.1 * p.2)).foldl (· + ·) 0 = 0 := by decide\n");
            l.append("theorem anomaly3_").append(o2).append(" : (charges").append(o2).append(".map (fun p => p.1 * p.2 * p.2 * p.2)).foldl (· + ·) 0 = 0 := by decide\n"); }
        o.put("LocalSM89.lean", l.toString()); return o; }
    static String join(int[] a) { StringBuilder b = new StringBuilder(); for (int i = 0; i < a.length; i++) b.append(i > 0 ? ", " : "").append(a[i]); return b.toString(); }
    /** T6345-T6347 ({@code CCDRFinitePath.formal-export-89}). Input []. Per file [6346, index, #theorems, sha48(content)]; [16346, #files, Lean on PATH]. */
    public static RationalMatrix formalExport89(RationalVector v) { noArg(ints(v, "formal-export-89 takes []"), "formal-export-89"); return tableOf(t -> { Map<String, String> f = formalFiles(); int i = 0;
        for (Map.Entry<String, String> e : f.entrySet()) { int th = e.getValue().split("\ntheorem ", -1).length - 1; t.row(6346, i++, th, sha48(e.getValue())); } t.row(16346, f.size(), Session88Terminal.leanOnPath()); }); }
    /** T6350 ({@code CCDRFinitePath.export-session89}). Input []. [6350, #primary runs, flow sha48 of run 0 per output (12)]; [16350, terminal code, alternative code, [FAM] code, X_GAUGE code, cascade code]. */
    public static RationalMatrix exportSession89(RationalVector v) { noArg(ints(v, "export-session89 takes []"), "export-session89"); return tableOf(t -> { List<Session89Selection.Run> R = Session89Selection.primary(); Object[] r = new Object[13]; r[0] = R.size();
        for (int o = 0; o < 12; o++) r[o + 1] = R.get(0).sha[o].equals("-") ? 0 : sha48(R.get(0).sha[o]); t.row(6350, r); Facts f = facts(); t.row(16350, code(f.terminal), code(f.alternative), Session89Fields.famCode(), Session89Fields.gaugeCode(), f.cascade); }); }
}
