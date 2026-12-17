package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 81 (T4831-T5000, structural mode) typed graph v16 (PR-GATE-16): the Session 80 graph v15 rebuilt fresh (every pre-Session-81 node unchanged) plus
 * the Session 81 nodes - annihilator geometry (Clifford action, pair theorem, CA-A3, CA-Sigma), Clifford-fold bridge and X-CLIFFOLD, descent, native-map
 * inventory, D-STRAT remainder, FAM-GEN index nodes (finite limitation, lattice pilot, geometric evaluations, scalar flux), external candidates (sedenion
 * Cl(10)-S3, triality, CP^1 / O(2)), the S6 split S6.count / S6.completeW / S6.align (AD-32) and the STRUCT81 tier. Premise classes from {@link Session81Premises}.
 * No Session 81 node feeds an N-gate.
 */
public final class Session81TypedGraph {
    private Session81TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static int before;

    static Session71TypedGraph build() { Session71TypedGraph g = Session80TypedGraph.build(); before = g.nodes.size(); g.currentSession = 81; session81(g); g.flush(); validate81(g); return g; }
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session80TypedGraph.build(); g.currentSession = 81; session81(g); Collections.reverse(g.pending); g.flush(); validate81(g); return g; }

    static void session81(Session71TypedGraph g) {
        // ---- v16 premises (adoption NONE)
        g.N("X.CLIFFOLD.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4838, T4852, T4863").scope("X-CLIFFOLD (AD-29 candidate): A1 edges realised by non-isotropic two-reflection lifts; fold plane Pi with N = L_x cap Pi^perp");
        g.N("X.FOLDNORMAL.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4854, T4858").scope("map from CCDR fold normals / addresses to A0 vectors (no native source)");
        g.N("X.DESCENT.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4857, T4858, T4864").scope("descent: the edge annihilator N is constant on stars / connected links");
        g.N("X.D0_EQ_M.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T4840, T4967").scope("neutral singlet multiplicity d_0 = charged multiplicity m");
        String[][] fam = {{"INT_T2FLUX", "flat T^2 with U(1) flux M as internal space (pilot)"}, {"INT_CP1", "CP^1 = P(l) with O(k) as internal space"}, {"INT_GR35", "Gr(3, L_p) as internal space"},
            {"INT_OG510", "OG(5,10) (pure-spinor variety) as internal space"}, {"INT_FLUX_SELECT", "choice of flux / degree giving index 3"}, {"SCALAR_U1_FLUX", "flux of the scalar u(1) acting uniformly on W"},
            {"EXT_SEDS3", "sedenion-induced Cl(10)-S3 construction (Gresnigt 2026, external)"}, {"EXT_TRIALITY", "standard Spin(8) triality as family symmetry (external)"}};
        for (String[] f : fam) g.N("X." + f[0] + ".P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T4839, T4897-T4913, T4931-T4941").scope(f[1]);
        // ---- Block B: annihilator geometry and Clifford folds
        g.N("SHARED.clifford_action81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4846").scope("A0 acts on S+ (+) S- by M(a) = Phi(., ., a) and N(a) (built on a g-orthogonal basis); Clifford relations exact (0 defects); dim L_x = 5 and Ann(L_x) = [x] for pure x; dim L_x = 1 (isotropic line) for the tested non-pure x");
        g.N("SHARED.pair_theorem81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4847, T4870").scope("pure x, y: dim(L_x cap L_y) in {5, 3, 1}; 5 iff [x] = [y]; B(x,y) = 0 iff dim >= 3 (Weyl-transitivity certificate: Stab_W(p) orbits of sizes 1, 5, 10 with dims 5, 1, 3; 15 random spin-conjugated pairs, 0 violations)");
        g.N("SHARED.ca_a3_81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4848, T4851").scope("CA-A3: on a star satisfying A1, A3 (labels on one projective line through x) iff all non-degenerate edge annihilators N_vu coincide; equal-label edges are 5-planes, B != 0 edges 1-dim; plane countermodel: pairwise N meet in 2, common 2-plane, the N form a pencil");
        g.N("SHARED.ann_profile81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4849, T4859").scope("annihilator profile of the 34 torus-stable types: common N of dim 5 - |vertex support| (3: 1 type, 2: 2 types, 1: 7, 0: 23); generic labels: 3, 1, 0 for 1, 2, >= 3 labels; centre-label refinement makes the centre star vacuous");
        g.N("SHARED.ca_sigma81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4850, T4878").scope("CA-Sigma: compact stabilisers of the six Sigma_SM types equal G_N = G_M = G_NM (dim 14); complex stabilisers encode N (ranks 2, 8), M (ranks 4, 10) or the split N + M (ranks 5, 7); the e1-fixing part of G_NM has trace-free part g''");
        g.N("SHARED.ca_sigma_single81").own("FALSIFIED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4850").scope("claim: every Sigma_SM type encodes the same N + M splitting at the complex level - refuted (N for ranks 2, 8; M for ranks 4, 10; split for 5, 7)");
        g.N("SHARED.fold_bridge81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4852, T4853, T4856").scope("every A1 edge has a valid non-isotropic two-reflection realisation with N = L_x cap Pi^perp; the fold plane is not unique (lambda family), B != 0 pairs have none; isotropic normals give nilpotent M(n) (no Pin reflection); stars carry several fold planes");
        g.N("SHARED.native_map81").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4854, T4858, T4866").scope("PR-NATSRC-2: no so(10)- or Stab([p])-invariant vector or 3-plane in A0 (End = 1, 2; fixed vectors 0); N, M are invariant only under h(e1,l); no registered operation outputs an A0-typed fold normal");
        g.N("SHARED.descent81").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T4857, T4862").scope("no native transport of N between vertices exists in the registered inventory; holonomy undefined natively (BLOCKED_WITH_EXACT_REASON: missing connection object)");
        g.N("P7.L4.cliffold_route81").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.CLIFFOLD.P7", "X.DESCENT.P7", "SHARED.ca_a3_81", "SHARED.fold_bridge81", "SHARED.sigma_sm80", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T4855, T4868").scope("selection by X-CLIFFOLD + descent (equivalent to A3 via CA-A3)");
        g.N("P7.L4.selection_chain81").any("P7.L4.selection_chain80").any("P7.L4.cliffold_route81").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T4855, T4968").scope("P7 selection chain (Session 81)");
        // ---- Block C: D-STRAT remainder
        g.N("SHARED.dstrat_remainder81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4876, T4877, T4879").scope("remainder = Stab([p])-orbits on Gr(k, K_p/p), image gl(5) (dim 25, kernel 10 unipotent), K_p/p irreducible (Lambda^2 type); k = 0, 10: one orbit; k = 1, 9: two orbits (dims 6, 9); generic moduli 0 except k = 5 (1), dual symmetric; k = 5 curve P(U) cap {B(u,u) = 0} has Hilbert function 5d (degree 5, genus 1)");
        g.N("SHARED.dstrat_special81").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T4876, T4883").scope("special (non-generic) Stab([p])-orbits on Gr(k, K_p/p) for 2 <= k <= 8 not enumerated (k = 2, 8: finite by the Kronecker classification of skew pencils, cited, not implemented): BLOCKED_WITH_EXACT_REASON");
        g.N("P7.DSTRAT81").all("P7.DSTRAT80", "SHARED.dstrat_remainder81").struct("S1,S2").tasks("T4883").scope("D-STRAT (scoped, Session 81): S80 scoped classification + remainder reduction, k in {0, 1, 9, 10} closed, generic strata and moduli for all k");
        g.N("P7.DSTRAT81_FULL").all("P7.DSTRAT81", "SHARED.dstrat_special81").struct("S1,S2").tasks("T4883").scope("D-STRAT (complete): includes the special orbits for 2 <= k <= 8");
        g.N("SHARED.sigma_remainder81").reg("ALGEBRAIC").struct("S1,S2").tasks("T4878").scope("Sigma_SM over the remainder: every h(e1,l)-invariant span is torus-stable (End_h(K/p) = 3, 8 invariant spans, 6 with stabiliser h): the remainder adds no Sigma_SM type; non-uniqueness (6 types) intact");
        // ---- Block D: FAM-GEN index
        g.N("SHARED.finite_index81").reg("ALGEBRAIC").struct("S6").tasks("T4896").scope("finite-dimensional graded index = dim H+ - dim H- for every odd D (rank-nullity, 13 cases); equivariantly (a - b)[W]: the integer is the input multiplicity");
        g.N("SHARED.lattice_index81").reg("ALGEBRAIC").struct("S6").tasks("T4902, T4904, T4905").scope("Wilson / overlap index on L x L tori (L = 4, 6), U(1) charge Q = -3..3: ind = -sig H_W(1)/2 = -Q, nullity 0 (exact), spectral flow from m = -1/2 equals the index; attained set = all tested integers");
        g.N("SHARED.geo_index81").reg("ALGEBRAIC").struct("S6").tasks("T4901, T4911, T4912, T4938").scope("T^2: index M (all M); CP^1: chi(O(k)) = k + 1, H^0(O(2)) one irreducible 3-dim module of the line stabiliser; Gr(3,5): c1 = 5, OG(5,10): c1 = 8, chi(O(k)) never 3");
        g.N("SHARED.int_space81").own("OPEN").reg("ALGEBRAIC").struct("S6").tasks("T4897, T4898, T4903, T4913").scope("no compact even-dimensional internal space X_F or native bundle derived from CCDR data (BLOCKED_WITH_EXACT_REASON: missing native transport / fibre object)");
        g.N("SHARED.scalar_flux81").reg("ALGEBRAIC").struct("S6").tasks("T4900, T4909").scope("scalar u(1) commutes with g''; flux M gives M copies of W for every M; per copy all perturbative g'' anomalies cancel and 4 doublets (Witten parity even)");
        g.N("SHARED.index_three81").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4906, T4910").scope("index-three search: every evaluated candidate attains all integers in range (or never 3); no native constraint singles out 3");
        // ---- Block E: external candidates
        g.N("SHARED.seds3_81").reg("ALGEBRAIC").struct("S6").tasks("T4931-T4936").scope("sedenion-induced Cl(10)-S3 reproduced over Q(i, sqrt3): psi_3 = Ad(v) o sigma, psi^3 = id, sectors of rank 32 / 96 (independent), gauge generators invariant, each sector W (+) W* as g''-module (printed Q1 sign gives no match; Q1 -> -Q1 matches); [Q1, psi Q1] != 0; sectors not Frobenius-orthogonal");
        g.N("SHARED.triality_nogo81").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4937, T4941").scope("standard triality: 8v, 8s, 8c agree only on a rank-2 Cartan subspace; rank g'' = 4: no common subgroup contains g''");
        g.N("SHARED.cp1_three_copies81").own("FALSIFIED").reg("ALGEBRAIC").struct("S6").tasks("T4938").scope("claim: H^0(CP^1, O(2)) gives three equivalent copies of W - refuted (one irreducible 3-dim module of the line stabiliser)");
        g.N("SHARED.e8_vectorlike81").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4939, T4940").scope("E8 > E6 x SU(3): 248 = (78,1) + (1,8) + (27,3) + (27bar,3bar) is vector-like; J3(O) Peirce slots carry 8v, 8s, 8c (inequivalent)");
        // ---- S6 split (AD-32)
        g.N("P7.L5.s6_count81").any("SHARED.anomaly_lattice80", "X.X_TENSOR_SECT.P7", "X.MULT_F_3.P7").any("SHARED.lattice_index81", "SHARED.geo_index81", "X.INT_T2FLUX.P7", "X.INT_FLUX_SELECT.P7").any("SHARED.scalar_flux81", "X.SCALAR_U1_FLUX.P7", "X.INT_FLUX_SELECT.P7")
            .any("SHARED.seds3_81", "X.EXT_SEDS3.P7").struct("S6").tasks("T4967").scope("S6.count: common charged multiplicity m = 3");
        g.N("P7.L5.s6_completew81").any("P7.L5.s6_count81", "X.X_TENSOR.P7").any("P7.L5.s6_count81", "X.D0_EQ_M.P7", "X.X_TENSOR_SECT.P7").struct("S6").tasks("T4967").scope("S6.completeW: three full copies of W (d_0 = m and module alignment); the external Cl(10)-S3 route feeds S6.count only, its sectors are W (+) W* as g''-modules (T4933)");
        g.N("P7.L5.s6_align81").any("P7.L5.s6_completew81", "X.F_ALIGN.P7").struct("S6").tasks("T4967").scope("S6.align: diagonal family symmetry (identification of multiplicity spaces)");
        g.N("P7.L5.families81").all("P7.L5.s6_count81", "P7.L5.s6_completew81").struct("S6").tasks("T4969").scope("three chiral families on P7 (Session 81: S6.count and S6.completeW)");
        g.N("P1.L4.kd_index81").reg("ALGEBRAIC").struct("S6").tasks("T4979").scope("P1: Kaehler-Dirac index on the Session 74 strips = Euler characteristic 0 (taste index), distinct from the internal FAM-GEN index; no P7 inheritance");
        // ---- STRUCT81 tier
        for (String k : ACTIVE) { String[][] deps = structDeps81(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT81.S" + s).kind("STRUCT81").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T4966, T4974").scope("STRUCT component S" + s + " on " + k + " (Session 81, gate v16)");
            String[][] split = s6Split(k, deps[5]); String[] nm = {"S6_count", "S6_completeW", "S6_align"};
            for (int j = 0; j < 3; j++) g.N(k + ".STRUCT81." + nm[j]).kind("STRUCT81_S6").reg("ALGEBRAIC").level("STRUCT").struct("S6").all(split[j]).tasks("T4967").scope(nm[j] + " on " + k + " (Session 81, gate v16)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT81.S" + s);
            g.N(k + ".STRUCT81.GATE").kind("STRUCT81_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T4966, T4974").scope("STRUCTURAL_SM gate on " + k + " (Session 81)"); }
    }
    static String[][] structDeps81(String k) {
        String[][] o = Session80TypedGraph.structDeps80(k); if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session79TypedGraph.rep(o[s], "P7.L4.selection_chain80", "P7.L4.selection_chain81");
        o[5] = Session79TypedGraph.rep(o[5], "P7.L5.families80", "P7.L5.families81");
        return o;
    }
    static String[][] s6Split(String k, String[] s6) { if (!k.equals("P7")) return new String[][]{s6, s6, s6};
        return new String[][]{Session79TypedGraph.rep(s6, "P7.L5.families81", "P7.L5.s6_count81"), Session79TypedGraph.rep(s6, "P7.L5.families81", "P7.L5.s6_completew81"), Session79TypedGraph.rep(s6, "P7.L5.families81", "P7.L5.s6_align81")}; }

    static void validate81(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 81) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); if (m.id.startsWith("N")) g.violations.add("depends-on-physical-gate:" + n.id); }
                if (n.session < 81 && m.session == 81) g.violations.add("old-node-depends-on-s81:" + n.id); }
            if (n.kind.equals("STRUCT81") || n.kind.equals("STRUCT81_S6")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 81 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT81")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct81:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); if (x.startsWith("N")) g.violations.add("physical-gate-in-struct-closure:" + n.id); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session81Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        for (String x : g.ext) if (g.byId.get(x).session == 81 && !g.byId.get(x).adoption.equals("NONE")) g.violations.add("session81-premise-adopted:" + x);
    }

    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    public static List<TreeSet<String>> nts(String id) { List<TreeSet<String>> o = new ArrayList<>(); for (TreeSet<String> x : antichains().of(id)) { boolean ok = true; for (String p : x) if ("TARGET_SHAPED".equals(Session81Premises.classOf(p))) ok = false; if (ok) o.add(x); } return o; }
    public static int ntsStatus(String id) { Session71TypedGraph g = spec(); int s = g.eval(g.enabled(1)).status(id); if (s > 1) return s; List<TreeSet<String>> m = nts(id); if (m.isEmpty()) return 5; return m.get(0).isEmpty() ? 0 : 1; }
    static int count81(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 81) c++; return c; }

    /**
     * T4842, T4843, T4869, T4885, T4921, T4944, T4960, T4984 ({@code CCDRFinitePath.typed-graph-81}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT81, #STRUCT81_GATE, #Session 81 nodes, #pre-81 nodes whose status changed vs v15, #STRUCT81_S6]; [#status 0..7, #nodes]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT81, GATE, S6_count, S6_completeW, S6_align]
     * query 2: regression: [#pre-81 nodes changed over the three modes (0), #STRUCT81 components whose status differs from STRUCT80 (all modes), #STRUCT81 antichain members failing re-evaluation (0),
     *           #non-minimal members (0), #EXT unclassified (0), #nodes whose status differs in the permuted build (0), flag(edge count equal in the permuted build), #Session 81 nodes with an N-gate in their closure (0)]
     * </pre>
     */
    public static RationalMatrix typedGraph81(Rational[] in) { return Session60P1Derivation.memo("typedGraph81", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session80TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT81"), g.count("STRUCT81_GATE"), count81(g), changed, g.count("STRUCT81_S6")));
            long[] c = new long[9]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; c[8] = g.nodes.size(); out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT81.S" + s); r[12] = ev.status(k + ".STRUCT81.GATE");
                r[13] = ev.status(k + ".STRUCT81.S6_count"); r[14] = ev.status(k + ".STRUCT81.S6_completeW"); r[15] = ev.status(k + ".STRUCT81.S6_align"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session80TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0, ngate = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT81." + t) != e1.status(k + ".STRUCT80." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT81")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session81Premises.classOf(e) == null) uncl++;
        for (Session71TypedGraph.Node n : g.nodes) if (n.session == 81) for (String x : Session74TypedGraph.closure(g, n.id)) if (x.startsWith("N")) { ngate++; break; }
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0, ngate}; }
}
