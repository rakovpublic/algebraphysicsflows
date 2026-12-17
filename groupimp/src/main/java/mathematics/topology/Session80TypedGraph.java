package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 80 (T4661-T4830, structural mode) typed graph v15 (PR-GATE-15): the Session 79 graph v14 rebuilt fresh (every pre-Session-80 node unchanged)
 * plus the Session 80 nodes - D-STRAT (pure strata, torus-stable star types, non-pure moduli), Sigma_SM (multiple), selection panel premises SP-1..SP-9,
 * native-source inventory, selection irreducibility, the AD-24 family split (X-TENSOR({F_lambda}), F_ALIGN, MULT-F(m), MULT-F(3)), mass bilinears,
 * projector / hard-core audit - and the STRUCT80 tier {@code Pk.STRUCT80.S1..S11 / GATE}. Premise classes come from {@link Session80Premises}.
 */
public final class Session80TypedGraph {
    private Session80TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static int before;

    static Session71TypedGraph build() { Session71TypedGraph g = Session79TypedGraph.build(); before = g.nodes.size(); g.currentSession = 80; session80(g); g.flush(); validate80(g); return g; }
    /** Build with the Session 80 nodes inserted in reverse order (history-independence test, T4776 / PR-PROJ-80). */
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session79TypedGraph.build(); g.currentSession = 80; session80(g); Collections.reverse(g.pending); g.flush(); validate80(g); return g; }

    static void session80(Session71TypedGraph g) {
        // ---- v15 premises (adoption NONE; AD-25 NOT YET, AD-27 bounded)
        String[] sp = {"maximal residual symmetry among admissible strata", "minimal star rank among admissible strata", "realised strata closed under barycentric refinement (X23a labels)",
            "every realised stratum infinitesimally rigid (orbit dim = tangent dim)", "all vertices of a connected configuration in one stratum", "every triangle carries labels of rank 3",
            "stabiliser module chiral (Hom_h(W, W*) = 0)", "every h-sector enters a non-zero invariant cubic coupling", "Tr_W X = Tr_W X^3 = 0 on the stabiliser algebra"};
        for (int i = 1; i <= 9; i++) g.N("X.SP_" + i + ".P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4723-T4729, T4771").scope("SP-" + i + " (PR-SELP-1): " + sp[i - 1]);
        g.N("X.X_TENSOR_SECT.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S3,S6").tasks("T4708, T4732").scope("X-TENSOR({F_lambda}): sector-wise fermionic carrier (+)_lambda S_L (x) W_lambda (x) F_lambda (AD-24)");
        g.N("X.F_ALIGN.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T4709, T4746").scope("F_ALIGN: identification of the six multiplicity spaces F_lambda (uniform schema S_L (x) W (x) F)");
        g.N("X.MULT_F_3.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T4752, T4753").scope("MULT-F(3): charged multiplicity dimension 3 (target instantiation)");
        // ---- Block B: D-STRAT
        g.N("SHARED.dstrat_pure80").reg("ALGEBRAIC").struct("S1,S2").tasks("T4681-T4684, T4689").scope("pure k-subspaces (k = 1..5) and marked pairs: complex orbit dim = Zariski tangent dim at every torus-fixed point; F_k = finite union of closed orbits: 1, 1, 1, 2, 1 orbits (k = 1..5); 6 marked-pair orbit types (point, line, plane, P^3 maximal, P^3 in P^4, P^4)");
        g.N("SHARED.ts_strata80").reg("ALGEBRAIC").struct("S1,S2").tasks("T4677, T4685-T4688").scope("torus-stable star spans (p, J subset of the 10 B-orthogonal neighbours): 34 orbit types (graphs on 5 vertices), 6 pure, 28 non-pure; max star rank min(n + 1, 11) for link size n (cycles, paths, pinched links)");
        g.N("SHARED.nonpure_moduli80").reg("ALGEBRAIC").struct("S1,S2").tasks("T4678, T4679").scope("non-pure, non-torus-stable spans S (dim r, e1 in S, S in ker B(e1, .)): ambient family dim 10 + (r-1)(11-r); generic moduli dimension 0 for r != 6 (open orbit at a witness) and exactly 1 for r = 6 (lower bound: Stab([e1]) acts on Gr(5, 10) through a 24-dim image in pgl; upper bound: witness codim 1)");
        g.N("SHARED.nonpure_special80").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T4679, T4680").scope("orbit classification of the non-generic, non-torus-stable non-pure spans (lower-dimensional orbits inside the generic families) - not closed (scoped endpoint 3)");
        g.N("P7.DSTRAT80").all("SHARED.dstrat_pure80", "SHARED.ts_strata80", "SHARED.nonpure_moduli80").struct("S1,S2").tasks("T4803").scope("D-STRAT (scoped): finite orbit-type classification of pure strata and of the torus-stable class; generic moduli dimension of the non-pure remainder for every rank");
        g.N("P7.DSTRAT80_FULL").all("P7.DSTRAT80", "SHARED.nonpure_special80").struct("S1,S2").tasks("T4803").scope("D-STRAT (complete): every orbit type over U80, including the special non-pure remainder");
        g.N("SHARED.sigma_sm80").reg("ALGEBRAIC").struct("S1,S2").tasks("T4698-T4702").scope("Sigma_SM (joint stabiliser package P1-P7 equal to the line package): 6 orbit types (ranks 2, 4 (maximal pure P^3), 5, 7, 8, 10), determined over all of U80 by h(e1,l)-invariance");
        g.N("SHARED.sigma_unique80").own("FALSIFIED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4702").scope("claim: the comparator package alone singles out one stratum - refuted (6 types share the stabiliser h(e1,l))");
        g.N("SHARED.shared_props80").reg("ALGEBRAIC").struct("S3,S4,S5").tasks("T4699, T4714").scope("shared by all 34 torus-stable types: chirality (Hom_h0(W,W*) = 0), h0 anomaly freedom, scalar u(1) in h; line-specific only jointly with rank 2");
        g.N("SHARED.natsrc80").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4703").scope("PR-NATSRC-1: of 12 native K-invariant stratum functions only star rank isolates the line; using it is SP-2 (= A3 under N-DIST); no non-circular native selector");
        g.N("SHARED.sel_irreducible80").reg("ALGEBRAIC").struct("S1,S2").tasks("T4705, T4719, T4720").scope("selection irreducibility (scoped to U80, PR-NATSRC-1, PR-SELP-1, PR-TS-1): the moment-curve plane model satisfies A1, N-DIST, X23a, X10 and SP-3..SP-7, SP-9 but not A3; every line-selecting route contains A3 or a relabelling");
        g.N("SHARED.sp_generic_excl80").own("FALSIFIED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4721").scope("claim: the GENERIC panel premises (SP-3, SP-9) select Sigma_SM - refuted (both hold on the plane model)");
        g.N("P7.L4.sp2_route80").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.SP_2.P7", "SHARED.sigma_sm80", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T4724").scope("selection by minimal star rank + N-DIST (relabelling of A3)");
        g.N("P7.L4.sp_generic_route80").all("SHARED.sp_generic_excl80", "X.SP_3.P7", "X.SP_9.P7", "P7.L4.a1_77").struct("S1,S2").tasks("T4721").scope("selection by the GENERIC panel premises (never holds)");
        g.N("P7.L4.selection_chain80").any("P7.L4.selection_chain79").any("P7.L4.sp2_route80").any("P7.L4.sp_generic_route80").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T4730").scope("P7 selection chain (Session 80)");
        // ---- Blocks C-D: family
        g.N("SHARED.family_schema80").reg("ALGEBRAIC").struct("S3,S6").tasks("T4707-T4713, T4733").scope("W = 6 pairwise inequivalent g''-irreducible sectors; End_g''(W) = 6; Comm of (+) S_L W_lambda F_lambda = (+) End(F_lambda) (brute-force check 9 = 5 + 4); diagonal End(F) proper (n^2 < 6 n^2)");
        g.N("SHARED.anomaly_lattice80").reg("ALGEBRAIC").struct("S6").tasks("T4744-T4746, T4752").scope("anomaly lattice over d_lambda: rank 4, kernel = span(charged all equal, singlet); Witten parity even; anomaly freedom forces equal charged dimensions m (m free), singlet free; no identification maps forced");
        g.N("SHARED.multf_free80").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4740-T4743, T4754").scope("bounded native grammar (degree <= 3 over 10, 16, 16bar, 45): multiplicity of 16 ranges over 0..3 with no distinguished value; no native operation fixes m");
        g.N("SHARED.mass80").reg("ALGEBRAIC").struct("S3,S8").tasks("T4735-T4738").scope("invariant mass bilinears: only the Y = 0 singlet self-pairing (Majorana, Sym^2 F_nu: n(n+1)/2); radical >= 15 m charged components");
        g.N("P7.L5.families80").any("P7.L5.families79").any("SHARED.family_schema80", "SHARED.anomaly_lattice80", "X.X_TENSOR_SECT.P7", "X.SP_9.P7", "X.MULT_F_3.P7", "X.F_ALIGN.P7").struct("S6").tasks("T4754, T4801").scope("three chiral families on P7 (Session 80: sector-wise schema + anomaly + MULT-F(3) + alignment)");
        g.N("P7.L5.one_family80").all("SHARED.family_schema80", "X.X_TENSOR.P7", "P7.L4.selection_chain80").struct("S3,S6").tasks("T4802, T4805").scope("D-AX-1F: one chiral family on the selected line (X-TENSOR, selection premises)");
        // ---- Block F
        g.N("SHARED.projector80").reg("ALGEBRAIC").struct("-").tasks("T4777-T4781").scope("P_fold = sum P_i (orthogonal), P_res = prod (I - P_i) = I - sum P_i, P_1 P_2 P_3 = 0; Gram projector for non-orthogonal directions; residual product needs commutation");
        g.N("SHARED.one_at_a_time80").own("FALSIFIED").reg("ALGEBRAIC").struct("-").tasks("T4782, T4783").scope("claim: the projector algebra forces one-direction-at-a-time collapse - refuted (simultaneous orthogonal collapse equals both sequential orders); the hard core keeps it as an axiom (AD-26)");
        g.N("SHARED.hrank1_80").own("OPEN").reg("ALGEBRAIC").struct("-").tasks("T4704, T4786, T4787").scope("H-RANK1 candidate: vertex states rank one, barycentric interior states rank = dim span of the labels (2 on a line edge, 3 on a plane triangle); interior purity not entailed");
        // ---- STRUCT80 tier
        for (String k : ACTIVE) { String[][] deps = structDeps80(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT80.S" + s).kind("STRUCT80").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T4796, T4806").scope("STRUCT component S" + s + " on " + k + " (Session 80, gate v15)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT80.S" + s);
            g.N(k + ".STRUCT80.GATE").kind("STRUCT80_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T4796, T4806").scope("STRUCTURAL_SM gate on " + k + " (Session 80)"); }
    }
    static String[][] structDeps80(String k) {
        String[][] o = Session79TypedGraph.structDeps79(k); if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session79TypedGraph.rep(o[s], "P7.L4.selection_chain79", "P7.L4.selection_chain80");
        o[5] = Session79TypedGraph.rep(o[5], "P7.L5.families79", "P7.L5.families80");
        return o;
    }

    static void validate80(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 80) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 80 && m.session == 80) g.violations.add("old-node-depends-on-s80:" + n.id); }
            if (n.kind.equals("STRUCT80")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 80 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT80")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct80:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session80Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        // MULT-F(3) may reach a family node only explicitly (no hidden dependency through X-TENSOR(F))
        for (Session71TypedGraph.Node n : g.nodes) if (n.session == 80 && n.id.startsWith("P7.L5.families")) { boolean explicit = false; for (List<String> alt : n.any) if (alt.contains("X.MULT_F_3.P7")) explicit = true; if (!explicit) g.violations.add("mult-f3-implicit:" + n.id); }
    }

    // -------------------------------------------------------------------------------------------------------------------------------- antichains with Session 80 classes
    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    public static List<TreeSet<String>> nts(String id) { List<TreeSet<String>> o = new ArrayList<>(); for (TreeSet<String> x : antichains().of(id)) { boolean ok = true; for (String p : x) if ("TARGET_SHAPED".equals(Session80Premises.classOf(p))) ok = false; if (ok) o.add(x); } return o; }
    public static int ntsStatus(String id) { Session71TypedGraph g = spec(); int s = g.eval(g.enabled(1)).status(id); if (s > 1) return s; List<TreeSet<String>> m = nts(id); if (m.isEmpty()) return 5; return m.get(0).isEmpty() ? 0 : 1; }
    static int count80(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 80) c++; return c; }

    /**
     * T4674, T4797-T4800, T4814 ({@code CCDRFinitePath.typed-graph-80}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT80, #STRUCT80_GATE, #Session 80 nodes, #pre-80 nodes whose status changed vs v14]; [#status 0..7]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT80, GATE]
     * query 2: regression: [#pre-80 nodes changed over the three modes (0), #STRUCT80 components whose status differs from STRUCT79 (all modes), #STRUCT80 antichain members failing re-evaluation (0),
     *           #non-minimal members (0), #EXT unclassified (0), #nodes whose status differs in the permuted build (0), flag(edge count equal in the permuted build)]
     * </pre>
     */
    public static RationalMatrix typedGraph80(Rational[] in) { return Session60P1Derivation.memo("typedGraph80", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session79TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT80"), g.count("STRUCT80_GATE"), count80(g), changed));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT80.S" + s); r[12] = ev.status(k + ".STRUCT80.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session79TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT80." + t) != e1.status(k + ".STRUCT79." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT80")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session80Premises.classOf(e) == null) uncl++;
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0}; }
}
