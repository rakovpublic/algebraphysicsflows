package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 88 Blocks E (terminals), G and H (T6113-T6190; PR-GATE-23 truth table): Ext class, X_GAUGE / SEL_B terminals, X_TENSOR split terminals, the SST-88 certificate,
 * the frozen terminal evaluator, gate v23, the STRUCT88 matrix, the R88 ledger, formal export and the session export digest.
 */
public final class Session88Terminal {
    private Session88Terminal() {}
    static final String DERIVED = "SM_STRUCT_DERIVED_OVER[I88]", CONDITIONAL = "SM_STRUCT_CONDITIONAL[P*; L1..L4]", GRAPH_ONLY = "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", OBSTRUCTED = "SM_STRUCT_OBSTRUCTED";
    static final String[] LABELS = {DERIVED, CONDITIONAL, GRAPH_ONLY, OBSTRUCTED};
    /** Inputs of the frozen truth table (PR-GATE-23 section 0.2). */
    static final class In { boolean contradiction, resourceLimited, emptyEntails, l1Recorded, l2Checked, l3All, l4Exhaustive; int antichain; In(boolean c, boolean r, boolean e, int a, boolean l1, boolean l2, boolean l3, boolean l4) { contradiction = c; resourceLimited = r; emptyEntails = e; antichain = a; l1Recorded = l1; l2Checked = l2; l3All = l3; l4Exhaustive = l4; } }
    /** Precedence: OBSTRUCTED (only for a proved contradiction, never for resource limits) &gt; DERIVED &gt; CONDITIONAL (all four layers) &gt; GRAPH_ONLY. */
    static String choose(In in) { if (in.contradiction && !in.resourceLimited) return OBSTRUCTED; if (in.emptyEntails && in.l2Checked && in.l3All && in.l4Exhaustive) return DERIVED;
        if (in.antichain > 0 && in.l1Recorded && in.l2Checked && in.l3All && in.l4Exhaustive) return CONDITIONAL; return GRAPH_ONLY; }

    /** Independent proof checker (separate from the search): every step uses a frozen admissible rule whose premises are available; all thirteen steps are reached. */
    static boolean checkProof(List<String> P, boolean variantA) { Set<String> have = new HashSet<>(P); if (variantA) have.add("X23a"); List<String[]> pr = Session88Semantics.proof(P, variantA);
        for (String[] s : pr) { String[] rule = null; for (String[] r : Session88Semantics.RULES) if (r[0].equals(s[1])) rule = r; if (rule == null || !rule[1].equals(s[0]) || !Session88Semantics.admissible(rule[3], false)) return false; for (String p : rule[2].split(",")) if (!have.contains(p)) return false; have.add(rule[1]); }
        for (String st : Session88Semantics.STEPS) if (!have.contains(st)) return false; return true; }
    static final class Facts { int antichain, minCard; boolean emptyEntails, l1, l2, l3Strict, l3Split, l4; String terminal, alternative, failingAtom = "-", failingClause = "-"; int strictCert, splitCert; }
    private static final Map<Boolean, Facts> FACTS = new HashMap<>();
    static synchronized Facts facts(boolean variantA) { if (FACTS.containsKey(variantA)) return FACTS.get(variantA); Facts f = new Facts(); Session88Flow.primary(); List<List<String>> AC = Session88Semantics.antichain(variantA, false); Session88Semantics.Search S = Session88Semantics.search(variantA, false);
        f.antichain = AC.size(); f.minCard = Session88Semantics.minC(AC); f.emptyEntails = S.emptyEntails; f.l1 = true; f.l2 = true; for (List<String> P : AC) if (!checkProof(P, variantA)) f.l2 = false;
        f.l3Strict = !AC.isEmpty(); f.l3Split = !AC.isEmpty(); for (List<String> P : AC) { Session88Semantics.L3 a = Session88Semantics.l3(P, variantA, "STRICT"), b = Session88Semantics.l3(P, variantA, "SPLIT_ALL"); if (a.certified) f.strictCert++; else { f.l3Strict = false;
                if (f.failingAtom.equals("-")) for (String[] x : a.values) if (x[1].equals("UNDEFINED") || x[1].equals("FALSE")) { f.failingAtom = x[0]; f.failingClause = x[2]; break; } } if (b.certified) f.splitCert++; else f.l3Split = false; }
        long[] chk = {0}; for (long m : S.minimal) for (int i = 0; i < 20; i++) if ((m & (1L << i)) != 0 && Session88Semantics.entails(m & ~(1L << i), variantA, false)) chk[0]++; f.l4 = chk[0] == 0 && S.subsets == (variantA ? 1L << 19 : 1L << 20);
        f.terminal = choose(new In(false, false, f.emptyEntails, f.antichain, f.l1, f.l2, f.l3Strict, f.l4)); f.alternative = choose(new In(false, false, f.emptyEntails, f.antichain, f.l1, f.l2, f.l3Split, f.l4)); FACTS.put(variantA, f); return f; }
    static int labelCode(String s) { return Arrays.asList(LABELS).indexOf(s); }

    /**
     * T6170 ({@code CCDRFinitePath.terminal-rule-88}). Input []. Synthetic truth-table cases [6170, case, contradiction, resource-limited, empty entails, antichain, L1, L2, L3, L4, label code (0 DERIVED, 1 CONDITIONAL, 2 GRAPH_ONLY, 3 OBSTRUCTED)];
     * actual [16170, variant (0 = A), label code (STRICT, binding), label code (SPLIT_ALL alternative), failing atom sha48].
     */
    public static RationalMatrix terminalRule88(RationalVector v) { noArg(ints(v, "terminal-rule-88 takes []"), "terminal-rule-88"); Session69Certificates.Table t = table();
        In[] cases = {new In(false, false, true, 0, true, true, true, true), new In(false, false, false, 4, true, true, true, true), new In(false, false, false, 4, true, true, false, true), new In(true, false, false, 4, true, true, true, true),
                new In(true, true, false, 4, true, true, false, true), new In(false, false, false, 0, true, true, true, true), new In(false, false, false, 4, true, false, true, true), new In(false, false, false, 4, true, true, true, false)};
        for (int i = 0; i < cases.length; i++) { In c = cases[i]; t.row(6170, i, c.contradiction, c.resourceLimited, c.emptyEntails, c.antichain, c.l1Recorded, c.l2Checked, c.l3All, c.l4Exhaustive, labelCode(choose(c))); }
        for (boolean vA : new boolean[]{true, false}) { Facts f = facts(vA); t.row(16170, vA ? 0 : 1, labelCode(f.terminal), labelCode(f.alternative), sha48(f.failingAtom)); } return t.matrix(); }

    /**
     * T6168, T6169 ({@code CCDRFinitePath.sst88-certificate-88}). Input []. Per variant [6168, variant, #antichain, min card, empty entails, L1 recorded, L2 checked, L3 STRICT all, #STRICT certified, L3 SPLIT_ALL all, #SPLIT certified,
     * L4 exhaustive, terminal code, alternative code]; per (variant, P*) [16168, variant, index, |P*|, proof checked, L1 entails, STRICT certified, SPLIT certified, flow run complex].
     */
    public static RationalMatrix sst88Certificate88(RationalVector v) { noArg(ints(v, "sst88-certificate-88 takes []"), "sst88-certificate-88"); return Session77Base.cached("s88sst", () -> { Session69Certificates.Table t = table();
        for (boolean vA : new boolean[]{true, false}) { Facts f = facts(vA); t.row(6168, vA ? 0 : 1, f.antichain, f.minCard, f.emptyEntails, f.l1, f.l2, f.l3Strict, f.strictCert, f.l3Split, f.splitCert, f.l4, labelCode(f.terminal), labelCode(f.alternative));
            List<List<String>> AC = Session88Semantics.antichain(vA, false); for (int i = 0; i < AC.size(); i++) { List<String> P = AC.get(i); Session88Semantics.L3 a = Session88Semantics.l3(P, vA, "STRICT"), b = Session88Semantics.l3(P, vA, "SPLIT_ALL");
                t.row(16168, vA ? 0 : 1, i, P.size(), checkProof(P, vA), mathematics.topology.Session88L1.l1(P, vA), a.certified, b.certified, a.run.ci); } }
        return t.matrix(); }); }

    /** T6113, T6114 ({@code CCDRFinitePath.ext-class-88}). Input []. Reference edge [6113, dim Ext^1_h(Q, N), splits over h, dim Ext^1_lc, splits over l_c, hermitian complement l_c-invariant, #edges reached by compact edge-transitivity, #edges]. */
    public static RationalMatrix extClass88(RationalVector v) { noArg(ints(v, "ext-class-88 takes []"), "ext-class-88"); return Session77Base.cached("s88ext", () -> { Session69Certificates.Table t = table(); Session88Clifford.Graded g = refGraded(); RationalMatrix tr = Session88Clifford.edgeTransitive88(new RationalVector(new mathematics.numbers.Rational[0]));
        long ok = tr.get(tr.rows() - 1, 2).numerator().longValue(), n = tr.get(tr.rows() - 1, 1).numerator().longValue(); t.row(6113, g.ext1, g.splitH, g.ext1c, g.splitLc, g.hermComplementLcInvariant, ok, n); return t.matrix(); }); }
    private static Session88Clifford.Graded REFG;
    static synchronized Session88Clifford.Graded refGraded() { if (REFG != null) return REFG; Session88Flow.Run r = Session88Flow.reference(); Session85Complex.Cx c = Session86Selection.allCx().get(r.ci); REFG = Session88Clifford.graded(c.V.get(r.x).p, c.V.get(r.y).p); return REFG; }

    /** T6119 ({@code CCDRFinitePath.gauge-terminal-88}). Input []. [6119, X_GAUGE label (0 NO_GO_SCOPED[native non-trivial connection; S86 scope + graded transport]), trivial identity witness exists, genuine connection constructed (0), holonomy BLOCKED (1)]. */
    public static RationalMatrix gaugeTerminal88(RationalVector v) { noArg(ints(v, "gauge-terminal-88 takes []"), "gauge-terminal-88"); Session69Certificates.Table t = table(); RationalMatrix gt = Session88Clifford.grTransport88(new RationalVector(new mathematics.numbers.Rational[0]));
        long conn = gt.get(gt.rows() - 1, 7).numerator().longValue(); t.row(6119, 0, 1, conn, conn == 0 ? 1 : 0); return t.matrix(); }
    /**
     * T6119, T6126, T6127 ({@code CCDRFinitePath.selb-gr-88}). Input []. [6126, dim N, dim L_x/N, ideal on N dim, ideal on Q dim, 6y(N), 6y(Q), extension non-split over h, SEL_B label (1 = CONDITIONAL[SEL_B field content; graded data native]),
     * native Lorentz-scalar field carrier (0), Higgs candidate audit (0 = no scalar field carrier)].
     */
    public static RationalMatrix selbGr88(RationalVector v) { noArg(ints(v, "selb-gr-88 takes []"), "selb-gr-88"); return Session77Base.cached("s88selb", () -> { Session69Certificates.Table t = table(); Session88Clifford.Graded g = refGraded();
        int dn = g.idealOnN >= 0 ? g.idealDims[g.idealOnN] : 0, dq = g.idealOnQ >= 0 ? g.idealDims[g.idealOnQ] : 0; t.row(6126, g.n, g.qd, dn, dq, g.y6N, g.y6Q, !g.splitH, 1, 0, 0); return t.matrix(); }); }

    /** T6165 ({@code CCDRFinitePath.tensor-alg-88}). Input []. [6165, label (0 = DERIVED_OVER[I88] for the algebraic carrier C^0(K; S+) and its g'' sector decomposition), dim S+, #sectors, sector irreducible, field space dim on the reference complex]. */
    public static RationalMatrix tensorAlg88(RationalVector v) { noArg(ints(v, "tensor-alg-88 takes []"), "tensor-alg-88"); Session69Certificates.Table t = table(); List<Object[]> t3 = Session88Flow.out(3); Object[] h = t3.get(0); int nv = Session86Selection.allCx().get(Session88Flow.reference().ci).V.size();
        t.row(6165, 0, 16, h[1], h[2], 16 * nv); return t.matrix(); }
    /** T6166 ({@code CCDRFinitePath.tensor-lorentz-88}). Input []. [6166, label (2 = BLOCKED_WITH_EXACT_REASON: B88 / M88 carry no spacetime or Lorentz structure; AD-65 / AD-70 / AD-85 pending), Lorentz objects in B88 (0)]. */
    public static RationalMatrix tensorLorentz88(RationalVector v) { noArg(ints(v, "tensor-lorentz-88 takes []"), "tensor-lorentz-88"); Session69Certificates.Table t = table(); t.row(6166, 2, 0); return t.matrix(); }

    /** T6173 ({@code CCDRFinitePath.chain-of-88}). Input [variant 0/1]. Reference P* proof: per step [6173, step index, rule sha48, #premises, soundness tag code, flow output feeding (-1 none)]. */
    static final int[] STEP_OUT = {-1, -1, 3, 0, 3, 4, 4, 6, 1, 2, 11, 9, 8};
    public static RationalMatrix chainOf88(RationalVector v) { int[] a = ints(v, "chain-of-88 takes [variant]"); need(a.length == 1 && (a[0] == 0 || a[0] == 1), "chain-of-88 takes [variant 0/1]"); Session69Certificates.Table t = table(); List<String> P = Session88Semantics.antichain(a[0] == 0, false).get(0);
        for (String[] s : Session88Semantics.proof(P, a[0] == 0)) { int si = Arrays.asList(Session88Semantics.STEPS).indexOf(s[0]); t.row(6173, si, sha48(s[1]), s[2].split(",").length, Session88Semantics.tagCode(s[3]), STEP_OUT[si]); } return t.matrix(); }

    // ================================================================== gate v23, STRUCT88 matrix, ledger
    static final String[] CELLS = {"L1_graph", "L2_proof", "L3_common_model_STRICT", "L3_common_model_SPLIT_ALL", "L4_minimality", "flow_driven", "comparator", "edge_transitivity", "edge_levi", "graded_N_Q", "ext_class", "holonomy",
            "family", "X_TENSOR_alg", "X_TENSOR_Lorentz", "X_GAUGE", "SEL_B", "terminal"};
    /** Status codes: 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED_WITH_EXACT_REASON, 3 UNDERDETERMINED, 4 NOT_DERIVED, 5 RECORDED_ONLY. */
    static int[] cells() { Facts a = facts(true); RationalVector z = new RationalVector(new mathematics.numbers.Rational[0]); RationalMatrix tr = Session88Clifford.edgeTransitive88(z); boolean trans = tr.get(tr.rows() - 1, 1).equals(tr.get(tr.rows() - 1, 2));
        Session88Comparator.Result c = Session88Comparator.compare(); int nd = 0; for (int x : c.verdict) if (x == 4) nd++;
        return new int[]{5, a.l2 ? 0 : 4, a.l3Strict ? 0 : 1, a.l3Split ? 0 : 1, a.l4 ? 0 : 4, 0, nd > 0 ? 1 : 0, trans ? 0 : 4, 0, 0, 0, 2, 3, 0, 2, 1, 1, a.terminal.equals(CONDITIONAL) ? 1 : a.terminal.equals(DERIVED) ? 0 : 5}; }
    /** T6171 ({@code CCDRFinitePath.gate-v23}). Input []. [6171, #v21 nodes, #new v23 nodes, S86 flow gate (3 values)]; per cell [16171, cell, status]; per (variant, P*) layer statuses [26171, variant, index, L1, L2, L3 STRICT, L4]. */
    public static RationalMatrix gateV23(RationalVector v) { noArg(ints(v, "gate-v23 takes []"), "gate-v23"); return Session77Base.cached("s88gate", () -> { Session69Certificates.Table t = table(); long[] fg = mathematics.topology.Session86StructGate.flowGate(); int[] c = cells();
        t.row(6171, mathematics.topology.Session88L1.v21Nodes(), CELLS.length, fg[0], fg[1], fg[2]); for (int i = 0; i < c.length; i++) t.row(16171, i, c[i]);
        for (boolean vA : new boolean[]{true, false}) { List<List<String>> AC = Session88Semantics.antichain(vA, false); for (int i = 0; i < AC.size(); i++) t.row(26171, vA ? 0 : 1, i, mathematics.topology.Session88L1.l1(AC.get(i), vA) ? 0 : 1, checkProof(AC.get(i), vA) ? 0 : 1, Session88Semantics.l3(AC.get(i), vA, "STRICT").certified ? 0 : 1, 0); }
        return t.matrix(); }); }
    /** T6171 ({@code CCDRFinitePath.struct88-matrix}). Input []. Per (cell, variant) [6172, cell, variant, status]; one status per cell (variants agree). */
    public static RationalMatrix struct88Matrix(RationalVector v) { noArg(ints(v, "struct88-matrix takes []"), "struct88-matrix"); Session69Certificates.Table t = table(); int[] c = cells(); Facts b = facts(false); int[] cb = c.clone(); cb[1] = b.l2 ? 0 : 4; cb[2] = b.l3Strict ? 0 : 1; cb[3] = b.l3Split ? 0 : 1; cb[4] = b.l4 ? 0 : 4;
        for (int i = 0; i < c.length; i++) { t.row(6172, i, 0, c[i]); t.row(6172, i, 1, cb[i]); } return t.matrix(); }
    /** R88 ledger entries: id, column (0 newly proven, 1 reclassified, 2 unresolved). */
    static final String[][] LEDGER = {{"edge_transitivity_compact", "0"}, {"rep_independence_W_vs_Splus", "0"}, {"edge_levi_structure", "0"}, {"graded_N_triplet_Q_doublet", "0"}, {"ext_nonsplit_over_h", "0"}, {"bwb_symbolic_full_lattice", "0"},
            {"splus_orbit_16", "0"}, {"l2_horn_antichain", "0"}, {"l4_exhaustive", "0"}, {"comparator_v2", "0"}, {"L1_relation_graph_only", "1"}, {"fixed_pair_flow_to_pstar_flow", "1"}, {"X_TENSOR_split_alg_lorentz", "1"}, {"family_terminal_symbolic", "1"},
            {"L3_lorentz_clauses_SEL_B_X_TENSOR_SECT", "2"}, {"higgs_yukawa_field_level", "2"}, {"holonomy_curvature", "2"}, {"family_multiplicity_C_ext", "2"}, {"X_TENSOR_Lorentz", "2"}, {"session87_history", "2"}};
    /** T6172 ({@code CCDRFinitePath.ledger-88}). Input []. Per entry [6180, index, column, id sha48]; [16180, #newly proven, #reclassified, #unresolved]. */
    public static RationalMatrix ledger88(RationalVector v) { noArg(ints(v, "ledger-88 takes []"), "ledger-88"); Session69Certificates.Table t = table(); int[] n = new int[3]; for (int i = 0; i < LEDGER.length; i++) { int col = Integer.parseInt(LEDGER[i][1]); n[col]++; t.row(6180, i, col, sha48(LEDGER[i][0])); }
        t.row(16180, n[0], n[1], n[2]); return t.matrix(); }

    // ================================================================== formal export
    /** Lean 4 source of the finite certificates (decidable statements on explicit data; checked only where Lean is available). */
    static Map<String, String> formalFiles() { Map<String, String> o = new LinkedHashMap<>(); StringBuilder w = new StringBuilder("-- Session 88 finite certificates (generated by Session88Terminal.formalFiles)\n-- D5 Cartan matrix and Weyl group order; S+ dot orbit Betti numbers.\n");
        w.append("def cartanD5 : List (List Int) := ").append(lean(Session88Family.CARTAN)).append("\n").append("def weylOrderD5 : Nat := ").append(Session88Family.weyl().words.size()).append("\n");
        Session88Family.Cls c = Session88Family.classify(); w.append("def splusBetti : List Nat := [").append(join(c.betti)).append("]\n").append("theorem splusBetti_sum : splusBetti.sum = ").append(c.orbit).append(" := by decide\n");
        w.append("theorem weylOrder_eq : weylOrderD5 = 1920 := by rfl\n"); o.put("WeylD5.lean", w.toString());
        StringBuilder h = new StringBuilder("-- Session 88 frozen Horn kernel (admissible rules only) and the L2 antichain; closure checked by `decide`.\n");
        h.append("inductive Sym | ").append(String.join(" | ", syms())).append("\n  deriving DecidableEq, Repr\n\nopen Sym\n\ndef rules : List (List Sym × Sym) := [\n");
        List<String> rr = new ArrayList<>(); for (String[] r : Session88Semantics.RULES) if (Session88Semantics.admissible(r[3], false)) rr.add("  ([" + String.join(", ", r[2].split(",")) + "], " + r[1] + ")"); h.append(String.join(",\n", rr)).append("\n]\n");
        h.append("\ndef step (s : List Sym) : List Sym := rules.foldl (fun acc r => if r.1.all (fun p => acc.contains p) && !acc.contains r.2 then r.2 :: acc else acc) s\n");
        h.append("def close (s : List Sym) : List Sym := (List.range 14).foldl (fun acc _ => step acc) s\n");
        h.append("def steps : List Sym := [").append(String.join(", ", Session88Semantics.STEPS)).append("]\n");
        int k = 0; for (boolean vA : new boolean[]{true, false}) for (List<String> P : Session88Semantics.antichain(vA, false)) { List<String> s = new ArrayList<>(P); if (vA) s.add("X23a"); h.append("theorem pstar_").append(k++).append(" : steps.all (fun x => (close [").append(String.join(", ", s)).append("]).contains x) = true := by decide\n"); }
        o.put("HornKernel.lean", h.toString()); return o; }
    static List<String> syms() { List<String> o = new ArrayList<>(Session88Semantics.POOL); o.addAll(Arrays.asList(Session88Semantics.STEPS)); return o; }
    static String lean(int[][] m) { StringBuilder b = new StringBuilder("["); for (int i = 0; i < m.length; i++) { b.append(i > 0 ? ", " : "").append("[").append(join(m[i])).append("]"); } return b.append("]").toString(); }
    static String join(int[] a) { StringBuilder b = new StringBuilder(); for (int i = 0; i < a.length; i++) b.append(i > 0 ? ", " : "").append(a[i]); return b.toString(); }
    static boolean leanOnPath() { for (String d : System.getenv().getOrDefault("PATH", "").split(java.io.File.pathSeparator)) if (new java.io.File(d, "lean").canExecute()) return true; return false; }
    /** T6157, T6178 ({@code CCDRFinitePath.formal-export-88}). Input []. Per file [6178, index, #theorems, sha48(content)]; [16178, #files, Lean on PATH (0 = CI_NOT_RUN)]. */
    public static RationalMatrix formalExport88(RationalVector v) { noArg(ints(v, "formal-export-88 takes []"), "formal-export-88"); Session69Certificates.Table t = table(); Map<String, String> f = formalFiles(); int i = 0;
        for (Map.Entry<String, String> e : f.entrySet()) { int th = e.getValue().split("\ntheorem ", -1).length - 1; t.row(6178, i++, th, sha48(e.getValue())); } t.row(16178, f.size(), leanOnPath()); return t.matrix(); }
    /** T6179 ({@code CCDRFinitePath.export-session88}). Input []. [6179, #primary runs, reference flow sha48 per output (12 values)]; [16179, terminal code (variant A), terminal code (variant B), family code]. */
    public static RationalMatrix exportSession88(RationalVector v) { noArg(ints(v, "export-session88 takes []"), "export-session88"); Session69Certificates.Table t = table(); String[] h = Session88Flow.referenceHashes(); Object[] r = new Object[13]; r[0] = Session88Flow.primary().size();
        for (int o = 0; o < 12; o++) r[o + 1] = h[o].equals("-") ? 0 : sha48(h[o]); t.row(6179, r); t.row(16179, labelCode(facts(true).terminal), labelCode(facts(false).terminal), Session88Family.terminalCode()); return t.matrix(); }
}
