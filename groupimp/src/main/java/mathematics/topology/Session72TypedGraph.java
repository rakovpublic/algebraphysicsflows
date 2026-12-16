package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 72 (T3301-T3470) typed graph: the Session 71 graph (S68 base + S70 + S71, rebuilt fresh) plus the Session 72 nodes and a new STRUCT
 * tier {@code Pk.STRUCT72.S1..S11} / {@code Pk.STRUCT72.GATE} on the active paths P1, P7, P8, P9. No pre-existing node is rewired, so every
 * Session 68/70/71 status is unchanged (checked by {@link #typedGraph72} query 0). The frozen paths P2-P6 keep their Session 71 STRUCT nodes.
 * Register v7: X18.P1/P7/P8/P9 (sign data, adoption NONE) and X19 (spin-structure class; NATIVE_RESOLUTION because H^1(M; Z2) = 0 on the
 * slab carrier, {@code spin-topology-72}).
 */
public final class Session72TypedGraph {
    private Session72TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session71TypedGraph.build(); int before = g.nodes.size();
        g.currentSession = 72; session72(g); g.flush(); validate72(g, before); return g;
    }

    static void session72(Session71TypedGraph g) {
        // ---- register v7
        for (String k : ACTIVE) g.N("X.X18." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2,S4,S7,S9,S11").tasks("T3308, T3342")
            .scope("sign data of the effective potential on " + k + " (sign c / I3 coefficient, sign beta, sign mu^2, sign of the triplet-mass operator) when the path action does not fix them");
        g.N("X.X19").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").resolution("NATIVE_RESOLUTION").tasks("T3308, T3416")
            .scope("spin-lift / spin-structure class of the P1 face transport: not needed, H^1(M; Z2) = 0 and H^2(M; Z2) = 0 on the slab carrier (unique spin structure); kept for audit");
        // ---- SHARED: Block B (admissible potentials, selection)
        g.N("SHARED.invariant_basis72").reg("ALGEBRAIC").struct("S1,S2,S4").tasks("T3316").scope("admissible K0-invariant quartics on W restrict to the frame R e1 + R f as span(|x|^4, F): coefficients (36,72), (6,0) on (t1^4+t2^4, t1^2 t2^2); rank 2; Weyl swap e1 <-> f by an octonion sign automorphism (0 triple defects); centre of k acts by a phase");
        g.N("SHARED.orbit_values72").reg("ALGEBRAIC").all("SHARED.invariant_basis72").struct("S1,S2,S4").tasks("T3317").scope("F/|x|^4: 1/6 at e1 (rank 1), 1/12 at e1+f (rank 2); range [1/12, 1/6] attained only at |t1| = |t2| resp. t1 t2 = 0");
        g.N("SHARED.phase_diagram72").reg("ALGEBRAIC").all("SHARED.orbit_values72").struct("S1,S2,S4").tasks("T3318").scope("V = a|x|^2 + b|x|^4 + cF: bounded iff b + c/6 > 0 and b + c/12 > 0; c < 0 selects rank 1 (e1), c > 0 rank 2 (e1+f), c = 0 degenerate; witnesses (-1,1,+-3) both bounded");
        g.N("SHARED.single_field72").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2,S4").tasks("T3331").scope("no single-field orbit has stabiliser g'' (12): so(10) stabilisers e1 24, e1+f 21, 2e1+f 15; k: 25, 22, 16 (single W field, admissible quartic class)");
        g.N("SHARED.x14_sign72").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2,S4").tasks("T3318, T3337, T3332").scope("two-field invariant Re G({x,x,y},y) = 3 on the colinear pair (e1,e2) (stabiliser 12 = g'') and 0 on the orthogonal pair (e1,f) (16); its coefficient is free in the admissible class (both signs bounded): X14 orbit type set by a free sign");
        g.N("SHARED.ejp_spectral72").own("BLOCKED").reg("ALGEBRAIC").struct("S1,S2,S4,S9").tasks("T3327-T3328").scope("no native Dirac-type operator on W + A0 + W* with Jordan-pair Yukawa entries is implemented; PR-SH-1 signs not computable in Session 72");
        // ---- SHARED: Block C (Higgs real structure, doublet-triplet)
        g.N("SHARED.real_structure72").reg("ALGEBRAIC").all("SHARED.peirce0_higgs").struct("S7").tasks("T3358, T3352").scope("J0 = kappa o r_u (coordinate conjugation composed with the norm reflection in the A0 unit) is the so(10) intertwiner (unique up to phase), J0^2 = +1, preserves the hermitian and Jordan triple products, anti-preserves the Jordan product; Fix(J0) definite (compact form); one complex doublet + one complex triplet");
        g.N("SHARED.dt_operator72").reg("ALGEBRAIC").struct("S11").tasks("T3346-T3347").scope("(B-L)^2 on A0: 0 on doublets, 4 on triplets (B-L = (0,2,-2,0) on 6Y = -3,-2,2,3); g''-commutant on A0 4, so(10) 1, k 1");
        g.N("SHARED.dt_quartic72").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T3348-T3349").scope("on the J0-real (one-complex-doublet) carrier every so(10) moment-map portal mass term vanishes identically (0 nonzero entries, h definite): doublets and triplets stay degenerate at quartic order");
        g.N("SHARED.dt_complex72").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S11").tasks("T3348").scope("complex A0 carrier: portal mass differences T-D (0, 3/2), Tbar-D (-3/2, 0), Dbar-D (-3/2, 3/2) for x = e1, e2; on [-3,3]^2: 9 coefficient pairs give massive triplets, 33 tachyonic: triplet sign free");
        g.N("SHARED.triplet_fate72").reg("ALGEBRAIC").any("SHARED.dt_quartic72").any("SHARED.dt_complex72").struct("S11").tasks("T3348, T3365").scope("native doublet-triplet splitting");
        // ---- SHARED: Block D (families)
        g.N("SHARED.freudenthal_symbolic72").reg("ALGEBRAIC").struct("S6").tasks("T3366").scope("Freudenthal quartic derived symbolically: 26244 polynomial coefficient identities for the 54 generators, nullspace 1, q = m1 + 4 m2 + 4 m3 - 4 m4; generated algebra 133");
        g.N("SHARED.e7_irreducible72").reg("ALGEBRAIC").all("SHARED.freudenthal_symbolic72").struct("S6").tasks("T3385").scope("the 56 is irreducible (weights 1,27,27,1 linked by rank-27 maps): no e7-invariant chiral projector");
        g.N("SHARED.families_e7_72").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6,S11").tasks("T3385").scope("FTS/e7 route: 56 irreducible and 1 + 27 + 27bar + 1 vector-like under e6 (scoped to the FTS route without an extra grading)");
        g.N("SHARED.triality72").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T3373-T3374").scope("Der(O) 14; (D, D, D) triality triples (0 defects); under colour su(3) = stab(e1): O = 1 + 1 + 3 + 3bar, real (antisymmetric generators): 8v + 8s + 8c = three vector-like copies, zero chiral index");
        g.N("SHARED.e8_jacobi72").own("OPEN").reg("ALGEBRAIC").struct("S6").tasks("T3366-T3371").scope("5-graded e8 (248), its Jacobi identity and the Distler-Garibaldi test not computed in Session 72");
        // ---- Block E (S10)
        g.N("SHARED.bergman72").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S10").tasks("T3405, T3409").scope("Bergman-operator links B(x_i, x_j) from vertex data: invertible and non-flat (rank(H - I) = 14) but only globally covariant (8/8 sign automorphisms), locally 0/7: not a gauge connection");
        g.N("P9.L1.cfs_connection72").own("BLOCKED").struct("S10").tasks("T3402-T3403").scope("finite CFS kernel: closed-chain spectra and the Bargmann invariant B3 = -13 - 33i are locally S-unitary invariant (non-pure-gauge kernel transport), but the transport is fixed by Psi and no internal g'' factor is identified in the spin spaces");
        // ---- P1 (Block A / F)
        g.N("P1.L0.stack72").tasks("T3305").scope("P1 stack (S71 entries incl. combinedCarrier63 [5, 3/4], m = 6, 7, 8 certificates, spin topology) run standalone with an (op, input)-keyed cache and a reproduction check");
        g.N("P1.L0.m2_trajectory_m8_exact72").all("P1.L0.coupling_dictionary").tasks("T3306").scope("u*(8) in [1197623/500000, 2395249/1000000] (Collatz-Wielandt, s = 6121); m = 9 not feasible (OutOfMemoryError at 6 GB in the stacked enumeration)");
        g.N("P1.L2.spin_lift72").reg("ALGEBRAIC").tasks("T3416").scope("slab S^3 x [0,1] (V10/E35/T60/Tet55/S20): Z2 Betti (1,0,0,1,0), H^2 = 0 so w2 = 0 and every per-face sign choice extends to a cocycle-consistent lift; H^1 = 0 so it is unique; orientable");
        g.N("P1.L2.route_b72").own("BLOCKED").tasks("T3417-T3418").scope("the irreducible K-spinor face transport on S_K x H is not constructed (no operation); the topological obstruction is absent (H^1 = H^2 = 0), the remaining gap is the explicit spinor normalisation");
        g.N("P1.L4.spectral_sign72").own("UNDERDETERMINED").struct("S9").tasks("T3325-T3326, T3429").scope("m^2 = e f0 - 2 a f2 Lambda^2 changes sign at Lambda^2 = e f0 / (2 a f2) (a free magnitude ratio); quartic b f0 / 2 > 0 natively for f >= 0");
        g.N("P1.L4.vacuum72").any("P1.L4.spectral_sign72").any("X.X18.P1").struct("S9").tasks("T3326").scope("P1 Higgs vacuum existence (sign of mu^2)");
        g.N("P1.L3.relaxed72").own("OPEN").struct("S10").tasks("T3419").scope("relaxed first-order fluctuations on C(V) x A_F not computed in Session 72");
        g.N("P1.L3.twisted72").own("OPEN").struct("S10").tasks("T3420").scope("twisted spectral triple not constructed in Session 72");
        g.N("P1.L3.local_gauge72").any("P1.L3.local_gauge_fields").any("P1.L3.relaxed72").any("P1.L3.twisted72").any("P1.L3.link_gauge_fields", "X.X17").struct("S10").tasks("T3411").scope("native local gauge fields on P1");
        g.N("P1.L5.family_index72").own("NO_GO_SCOPED").struct("S6").tasks("T3426").scope("Dirac-Kaehler index on the slab = chi(M) = chi(M, dM) = 0 (also W-twisted): no index-forced family count");
        g.N("P1.L5.families72").any("P1.L5.three_families").any("P1.L5.family_index72").any("X.X16.P1").struct("S6").tasks("T3426").scope("three families on P1");
        g.N("P1.MAP.bridge72").own("OPEN").tasks("T3434-T3435").scope("P1 <-> EJP structure-preserving map not constructed in Session 72 (no MAP.SHARED->P1)");
        // ---- P7 / P8 / P9 path nodes
        g.N("P7.L5.kd_index72").own("NO_GO_SCOPED").struct("S6").tasks("T3379-T3380").scope("W-valued Kaehler-Dirac index on the slab = 16 chi = 0 for absolute and relative domains");
        for (String k : new String[]{"P7", "P8", "P9"}) {
            Session71TypedGraph.Node f = g.N(k + ".L5.families72").any("SHARED.families_e7_72").any("SHARED.triality72").any("X.X16." + k).struct("S6").tasks("T3391").scope("three chiral families on " + k);
            if (k.equals("P7")) f.any("P7.L5.kd_index72");
            if (k.equals("P9")) g.N(k + ".L1.local_gauge72").any("P9.L1.local_covariance71").any("P9.L1.cfs_connection72").any("X.X17").struct("S10").tasks("T3413").scope("local g'' gauge fields on P9");
            else g.N(k + ".L1.local_gauge72").any(k + ".L1.vertex_connection71").any("SHARED.bergman72").any("X.X17").struct("S10").tasks("T3413").scope("local g'' gauge fields on " + k);
            g.N(k + ".L4.triplet_fate72").any("SHARED.triplet_fate72").any("X.X18." + k).struct("S11").tasks("T3348, T3446, T3450").scope("colour-triplet fate on " + k + " (native splitting, or the triplet-mass sign as X18 data)");
            g.N(k + ".L4.vacuum72").any("SHARED.ewsb_vacuum71").any("X.X18." + k).struct("S9").tasks("T3343").scope("Higgs vacuum existence on " + k);
        }
        // ---- STRUCT72 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps72(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT72.S" + s).kind("STRUCT72").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks(k.equals("P1") ? "T3437" : k.equals("P7") ? "T3448" : k.equals("P8") ? "T3451" : "T3443").scope("STRUCT S" + s + " on " + k + " (Session 72)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT72.S" + s);
            g.N(k + ".STRUCT72.GATE").kind("STRUCT72_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T3456").scope("STRUCTURAL_SM gate on " + k + " (Session 72, unchanged definition)");
        }
    }
    static String[][] structDeps72(String k) {
        if (k.equals("P1")) return new String[][]{{"P1.L2.colour", "P1.L2.weak", "P1.L3.hypercharge_ray"}, {"P1.L2.gauge_group_global"}, {"P1.L3.chiral_rep"}, {"P1.L3.hypercharge_ray"},
            {"P1.L3.anomaly_free"}, {"P1.L5.families72", "P1.L3.chiral_rep"}, {"P1.L4.one_higgs_doublet_selected"}, {"P1.L6.yukawa"}, {"P1.L4.ewsb", "P1.L4.vacuum72"}, {"P1.L3.local_gauge72"}, {"P1.L4.exotics71"}};
        String m = "MAP.SHARED->" + k, c = "SHARED.selection_chain71";
        return new String[][]{{m, c, "SHARED.roots71"}, {m, c, "SHARED.z6_native", "SHARED.global_form"}, {m, c, "SHARED.chirality"}, {m, c, "SHARED.z6_native", "SHARED.charges71"},
            {m, c, "SHARED.anomaly_free"}, {m, k + ".L5.families72"}, {m, c, "SHARED.peirce0_higgs", "SHARED.real_structure72", "SHARED.colour_singlet71"},
            {m, c, "SHARED.yukawa_inventory71", "SHARED.bl71"}, {m, c, "SHARED.higgs_orbit71", k + ".L4.vacuum72"}, {k + ".L1.local_gauge72"},
            {m, "SHARED.exotics71", "SHARED.goldstone71", "SHARED.families_e7_72", "SHARED.proton_protection71", k + ".L4.triplet_fate72"}};
    }
    /** Validation of the Session 72 additions (same rules as Session 71: missing deps, cross-path without MAP, Michel feeding STRUCT72, SHARED without MAP, no rewiring, acyclic). */
    static void validate72(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 72) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 72 && m.session == 72) g.violations.add("old-node-depends-on-s72:" + n.id); }
            if (n.kind.equals("STRUCT72")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
        }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    static int count72(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 72) c++; return c; }

    /**
     * T3454, T3459 ({@code CCDRFinitePath.typed-graph-72}). Input [query, mode] (mode 0 author: X1a/X3 PROVISIONAL, X4 ADOPTED; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT72, #STRUCT72_GATE, #Session 72 nodes, flag(every pre-existing node has the same status as in Session71TypedGraph)]; [#status 0..7 (DERIVED .. OPEN)]
     * query 1: per active path (1, 7, 8, 9): [path, status S1 .. S11 of Pk.STRUCT72, status of Pk.STRUCT72.GATE]
     * query 2: [#STRUCT72 components with an X1a/X3/X4 tag in this mode, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired, #X18 nodes, flag(X19 NATIVE_RESOLUTION), 0]
     * </pre>
     */
    public static RationalMatrix typedGraph72(Rational[] in) { return Session60P1Derivation.memo("typedGraph72", in, () -> typedGraph72Impl(in)); }
    static RationalMatrix typedGraph72Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session71TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); boolean same = true; for (Session71TypedGraph.Node n : b.nodes) same &= be.status(n.id) == ev.status(n.id);
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT72"), g.count("STRUCT72_GATE"), count72(g), same ? 1 : 0));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT72.S" + s); r[12] = ev.status(k + ".STRUCT72.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int dyn = 0, mi = 0, sh = 0, cr = 0, rw = 0, x18 = 0; for (Session71TypedGraph.Node n : g.nodes) { if (n.kind.equals("STRUCT72")) for (String t : ev.tags(n.id)) if (t.startsWith("X1a:") || t.startsWith("X3:") || t.startsWith("X4:")) { dyn++; break; } if (n.id.startsWith("X.X18.")) x18++; }
            for (String v : g.violations) { if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; }
            out.add(Session71TypedGraph.row(dyn, mi, sh, cr, rw, x18, g.byId.containsKey("X.X19") && g.byId.get("X.X19").resolution.equals("NATIVE_RESOLUTION") ? 1 : 0, 0)); }
        return Session60P1Derivation.rows(out);
    }

    /** Writes the Session 72 typed graph JSON (nodes with statuses in the three modes + the Session 72 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 72,\n \"tasks\": \"T3301-T3470\",\n \"generator\": \"mathematics.topology.Session72TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"struct_table\": ").append(Session72StructGate.json(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(Session71TypedGraph.js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(Session71TypedGraph.js(n.path)).append(", \"layer\": ").append(Session71TypedGraph.js(n.layer)).append(", \"regime\": ").append(Session71TypedGraph.js(n.regime))
             .append(", \"kind\": ").append(Session71TypedGraph.js(n.kind)).append(", \"own_claim\": ").append(Session71TypedGraph.js(n.own)).append(", \"level\": ").append(Session71TypedGraph.js(n.level))
             .append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"continuum_required\": ").append(Session71TypedGraph.jl(n.creq)).append(", \"source\": ").append(Session71TypedGraph.js(n.source)).append(", \"scope\": ").append(Session71TypedGraph.js(n.scope)).append(", \"adoption\": ").append(Session71TypedGraph.js(n.adoption))
             .append(", \"resolution\": ").append(Session71TypedGraph.js(n.resolution)).append(", \"orbit\": ").append(n.orbit).append(", \"michel\": ").append(n.michel).append(", \"struct\": ").append(Session71TypedGraph.js(n.struct))
             .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"conditions_author\": ").append(Session71TypedGraph.jl(a.tags(n.id)))
             .append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(n.id)])).append(", \"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(n.id)))
             .append(", \"status_no_extension\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK3301_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
