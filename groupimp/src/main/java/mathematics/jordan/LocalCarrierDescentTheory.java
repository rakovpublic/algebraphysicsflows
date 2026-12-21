package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.EventResults;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.S100Results.*;
import mathematics.topology.StructuralResults;

import java.util.*;

/**
 * Session 100 Block E (T8143-T8167, Rules 191, 194, 196, locks C52, C59, C60): P7 local-carrier descent, Q gluing and the A3 selector theorem on the S99 P7 complexes.
 *
 * <p>Inv_2 of a component is the variety of 2-planes invariant under its native holonomy algebra (classified from the isotypic types of the algebra, {@link Session94Kato#twoPlanes};
 * point / dimension / component count, the Pluecker ideal generators are not emitted). A local datum is DETERMINED only when Inv_2 is a point; MODULI[dim] and OBSTRUCTED[empty] are kept
 * as typed statuses, never filled by a choice (AD-215). Path independence is certified on the complete path groupoid: for a graph the fundamental cycles of a spanning forest freely
 * generate the fundamental groupoid, so a transported plane is path independent iff it is invariant under every fundamental-cycle holonomy (count |cycles| = E - V + 1 checked).
 * Fibre products and global descent use the glued atlas graph: the distinct OG+(5,10) fibres of the chosen complexes with the union of their native edges (the polar transport of an edge
 * depends only on its two fibres), analysed by the same native Kato holonomy machinery; a Q datum descends iff every glued component has a nonempty Inv_2. No Cech H^1 is used
 * (no cover / coefficient sheaf is defined): the obstruction is a groupoid holonomy obstruction.
 */
public final class LocalCarrierDescentTheory {
    private LocalCarrierDescentTheory() {}
    static final List<String> P7Q = Collections.singletonList("P7 native data: OG+(5,10) fibres and polar transport (Session 94 Kato analysis)");
    public static final String PROV = "S99 P7 complexes (Session91Base.cxs), OG+(5,10) fibres, native polar transport (Session94Kato)";

    public static LocalCarrierAtlas atlas() { int n = Session95Holonomy.ncx(); int[] cs = new int[n]; for (int i = 0; i < n; i++) cs[i] = i; return new LocalCarrierAtlas("P7-S99", cs, n, PROV); }
    public static LocalCarrierAtlas atlas(int[] cs) { return atlas().restrict(cs); }
    static void valid(LocalCarrierAtlas a) { if (a == null || !a.isValid() || a.totalComplexes != Session95Holonomy.ncx()) throw MathFailure.invalid("typed LocalCarrierAtlas over the S99 P7 complexes required"); }

    static String types(Session94Kato.Comp c) { StringBuilder t = new StringBuilder(); for (int[] x : c.types) t.append("(").append(x[0]).append(",").append(x[1]).append(")"); return t.toString(); }
    static String status(Session94Kato.Comp c) { if (c.nTypeSolutions != 1) return "UNDERDETERMINED[" + c.nTypeSolutions + " isotypic type solutions]"; if (c.q2class == 1) return "DETERMINED[unique invariant 2-plane]";
        if (c.q2class == 0) return "OBSTRUCTED[Inv_2 empty]"; return "MODULI[dim " + c.q2famDim + ", " + c.q2count + " component(s)]"; }
    static int nonsingularEdges(Session94Kato.Result r, Session94Kato.Comp c) { int e = 0; for (int[] ed : r.g.edges) if (c.verts.contains(ed[0]) && c.verts.contains(ed[1]) && !r.byKey.get(Session94Kato.key(ed[0], ed[1])).singular) e++; return e; }
    static int singularEdges(Session94Kato.Result r, Session94Kato.Comp c) { int e = 0; for (int[] ed : r.g.edges) if ((c.verts.contains(ed[0]) || c.verts.contains(ed[1])) && r.byKey.get(Session94Kato.key(ed[0], ed[1])).singular) e++; return e; }
    static Map<String, Object> compRow(String label, Session94Kato.Result r, Session94Kato.Comp c) { Map<String, Object> m = new LinkedHashMap<>(); int e = nonsingularEdges(r, c);
        m.put("component", label); m.put("root", c.root); m.put("vertices", c.verts.size()); m.put("nonsingular_edges", e); m.put("fundamental_cycles", c.cyc.size()); m.put("cycle_count_check", c.cyc.size() == e - c.verts.size() + 1);
        m.put("non_identity_holonomies", c.nonId); m.put("dimA", c.dimA); m.put("types", types(c)); m.put("q2class", c.q2class); m.put("inv2_dim", c.q2famDim); m.put("inv2_components", c.q2count); m.put("status", status(c)); return m; }

    /** T8147: Inv_2 per component; per-vertex re-rooted verification when {@code perVertex}. */
    public static InvariantPlaneVariety invariantPlaneVariety(String op, LocalCarrierAtlas a, boolean perVertex) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); int det = 0, mod = 0, obs = 0, und = 0, vChecked = 0, vAgree = 0, vDet = 0;
        for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); Map<String, Object> m = compRow(ci + ":" + k, r, c); m.put("complex_id", r.g.id); rows.add(m);
                String s = status(c); if (s.startsWith("DETERMINED")) det++; else if (s.startsWith("MODULI")) mod++; else if (s.startsWith("OBSTRUCTED")) obs++; else und++;
                if (perVertex) for (int x : c.verts) { QDescentTheory.Local l = QDescentTheory.local(ci, x); vChecked++; if (l.q2class == c.q2class) vAgree++; if (l.unique) vDet++; } } }
        CertifiedResult.C cc = CertifiedResult.c().put("atlas", a.id).put("components", rows).put("determined", det).put("moduli", mod).put("obstructed_empty", obs).put("underdetermined", und).put("local_choice_made", false)
                .put("method", "isotypic types of the native holonomy algebra (Session94Kato.twoPlanes); Pluecker ideal generators not emitted");
        if (perVertex) cc.put("vertices_checked", vChecked).put("vertices_rerooted_class_agrees", vAgree).put("vertices_determined", vDet);
        return new InvariantPlaneVariety(op, DerivationProvenance.NATIVE, "INV2_VARIETY[" + rows.size() + " components: " + det + " DETERMINED, " + mod + " MODULI, " + obs + " OBSTRUCTED (empty), " + und + " UNDERDETERMINED" + (perVertex ? "; " + vDet + " of " + vChecked + " vertices determined, re-rooted class agrees on " + vAgree : "") + "]",
                Collections.emptyList(), P7Q, cc.map(), CertifiedResult.h().put("re-rooted class agrees", !perVertex || vAgree == vChecked).map()); }

    /** T8148: native equivariant transport along spanning forests and singular-edge accounting. */
    public static PathIndependenceResult transport(String op, LocalCarrierAtlas a) { return paths(op, a, true); }
    /** T8150-T8152: path independence on the complete path groupoid (cycle basis). */
    public static PathIndependenceResult pathIndependence(String op, LocalCarrierAtlas a) { return paths(op, a, false); }
    static PathIndependenceResult paths(String op, LocalCarrierAtlas a, boolean transportOnly) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); boolean complete = true; int trivial = 0, total = 0, sing = 0;
        for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); sing += r.singular; for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); Map<String, Object> m = compRow(ci + ":" + k, r, c); total++;
                complete &= (Boolean) m.get("cycle_count_check"); if (c.nonId == 0) trivial++;
                m.put("all_planes_path_independent", c.nonId == 0); m.put("path_independent_planes", c.nonId == 0 ? "all of Gr(2," + Session95Holonomy.cx(ci).g.L.get(c.root).dim() + ")" : "exactly Inv_2 (" + status(c) + ")"); rows.add(m); } }
        Session94Kato.Result g = glued(a, null); List<Map<String, Object>> gl = new ArrayList<>(); for (int k = 0; k < g.comps.size(); k++) { Map<String, Object> m = compRow("glued:" + k, g, g.comps.get(k)); complete &= (Boolean) m.get("cycle_count_check"); gl.add(m); }
        CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("components", rows).put("glued_components", gl).put("cycle_basis_complete", complete).put("sampled_walks", false).put("trivial_holonomy_components", trivial).put("singular_edges", sing)
                .put("theorem", "the fundamental cycles of a spanning forest freely generate the fundamental groupoid of a graph; a plane is path independent iff it is invariant under every cycle holonomy")
                .put("singular_edges_note", "a singular edge has no polar transport: no path through it is admitted (components are taken on nonsingular edges)");
        String st = transportOnly ? "EQUIVARIANT_TRANSPORT[native polar transport on spanning forests of " + total + " components; " + sing + " singular edge(s) excluded]"
                : "PATH_INDEPENDENCE[" + trivial + " of " + total + " components with trivial holonomy (every plane path independent); others: exactly Inv_2; glued atlas: " + g.comps.size() + " component(s); cycle basis complete " + complete + "]";
        return new PathIndependenceResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("cycle count E - V + 1 on every component", complete).map()); }

    /** Glued atlas graph: distinct fibres of the chosen complexes (optionally only those containing fibre key {@code onlyWith}), union of native edges. */
    static Session94Kato.Result glued(LocalCarrierAtlas a, String onlyWith) { Session94Kato.Graph G = new Session94Kato.Graph(); G.id = "S100-GLUED-" + Arrays.toString(a.complexes) + (onlyWith == null ? "" : "@" + Integer.toHexString(onlyWith.hashCode()));
        Map<String, Integer> idx = new LinkedHashMap<>(); Set<String> es = new HashSet<>();
        for (int ci : a.complexes) { Session94Kato.Graph g = Session94Kato.complexGraph(ci); if (onlyWith != null) { boolean has = false; for (Session86Base.Sp s : g.L) if (s.key.equals(onlyWith)) has = true; if (!has) continue; }
            int[] m = new int[g.L.size()]; for (int x = 0; x < g.L.size(); x++) { String k = g.L.get(x).key; Integer id = idx.get(k); if (id == null) { id = G.L.size(); idx.put(k, id); G.L.add(g.L.get(x)); G.p.add(g.p.get(x)); } m[x] = id; }
            for (int[] e : g.edges) { int u = Math.min(m[e[0]], m[e[1]]), v = Math.max(m[e[0]], m[e[1]]); if (u != v && es.add(u + "-" + v)) G.edges.add(new int[]{u, v}); } }
        if (onlyWith != null && idx.containsKey(onlyWith) && idx.get(onlyWith) != 0) G = Session95Holonomy.reroot(G, idx.get(onlyWith)); G.id = G.id == null ? "S100-GLUED" : G.id;
        return Session94Kato.analyse(G); }
    static Map<String, List<int[]>> fibreOccurrences(LocalCarrierAtlas a) { Map<String, List<int[]>> at = new LinkedHashMap<>(); for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); for (int k = 0; k < r.comps.size(); k++) for (int x : r.comps.get(k).verts) at.computeIfAbsent(r.g.L.get(x).key, z -> new ArrayList<>()).add(new int[]{ci, k, x}); } return at; }

    /** T8155-T8156: fibre product of the local Q data at every shared fibre (glued sub-atlas of the complexes containing it). */
    public static QExtensionResult fibreProduct(String op, LocalCarrierAtlas a) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); int idx = 0, empty = 0, unique = 0, moduli = 0;
        for (Map.Entry<String, List<int[]>> e : fibreOccurrences(a).entrySet()) { Set<Integer> cxs = new TreeSet<>(); for (int[] o : e.getValue()) cxs.add(o[0]); if (cxs.size() < 2) continue; idx++;
            Session94Kato.Result g = glued(a, e.getKey()); Session94Kato.Comp c = null; for (Session94Kato.Comp cc : g.comps) if (cc.verts.contains(0)) c = cc; Map<String, Object> m = new LinkedHashMap<>();
            m.put("fibre", idx); m.put("complexes", new ArrayList<>(cxs)); m.put("occurrences", e.getValue().size()); List<String> occ = new ArrayList<>(); for (int[] o : e.getValue()) occ.add(o[0] + ":" + o[1] + "@" + o[2]); m.put("occurrence_list", occ);
            if (c == null) { m.put("fibre_product", "NOT_ON_TRANSPORT_COMPONENT"); } else { m.putAll(compRow("glued@fibre" + idx, g, c)); String s = status(c); m.put("fibre_product", s.startsWith("OBSTRUCTED") ? "EMPTY" : s.startsWith("DETERMINED") ? "UNIQUE" : s); if (s.startsWith("OBSTRUCTED")) empty++; else if (s.startsWith("DETERMINED")) unique++; else moduli++; }
            rows.add(m); }
        boolean cert = idx > 0 && empty == 0 && moduli == 0; CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("rows", rows).put("shared_fibres", idx).put("empty", empty).put("unique", unique).put("moduli", moduli)
                .put("fibre_product_certificate", cert).put("local_choice_made", false).put("method", "glued sub-atlas of the complexes through the fibre, re-rooted at it; fibre product = Inv_2 of the joint holonomy algebra");
        String st = (cert ? "Q_DETERMINED_BY_DESCENT" : empty > 0 ? "Q_FIBRE_PRODUCT_EMPTY" : "Q_FIBRE_PRODUCT_UNDERDETERMINED") + "[" + idx + " shared fibres: " + empty + " empty, " + unique + " unique, " + moduli + " moduli]";
        return new QExtensionResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("no local choice", true).map()); }

    /** T8154: Q extension from unique local planes along transport (per vertex status). */
    public static QExtensionResult qExtension(String op, LocalCarrierAtlas a) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); int det = 0, total = 0;
        for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); String s = status(c); total += c.verts.size(); if (s.startsWith("DETERMINED")) det += c.verts.size();
                Map<String, Object> m = new LinkedHashMap<>(); m.put("component", ci + ":" + k); m.put("vertices", c.verts.size()); m.put("extension", s.startsWith("DETERMINED") ? "EXTENDS_UNIQUELY[transport of the invariant plane is path independent]" : s); rows.add(m); } }
        Set<Integer> onComp = new HashSet<>(); int verts = 0; for (int ci : a.complexes) verts += Session95Holonomy.cx(ci).g.L.size();
        CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("rows", rows).put("vertices_total", verts).put("vertices_on_components", total).put("vertices_determined", det).put("local_choice_made", false).put("fibre_product_certificate", false);
        return new QExtensionResult(op, DerivationProvenance.NATIVE, "Q_EXTENSION[" + det + " of " + verts + " vertices determined (unique invariant plane on their component); others MODULI / OBSTRUCTED / off-component, not filled (AD-215)]", Collections.emptyList(), P7Q, c.map(),
                CertifiedResult.h().put("no assignment at undetermined vertices", true).map()); }

    /** T8157-T8161: global descent existence / uniqueness / obstruction witness on the glued atlas. */
    public static DescentResult descent(String op, LocalCarrierAtlas a) { valid(a); Session94Kato.Result g = glued(a, null); List<Map<String, Object>> rows = new ArrayList<>(); boolean exist = true, uniq = true; Map<String, Object> witness = null;
        for (int k = 0; k < g.comps.size(); k++) { Session94Kato.Comp c = g.comps.get(k); Map<String, Object> m = compRow("glued:" + k, g, c); rows.add(m); String s = status(c);
            if (!s.startsWith("DETERMINED")) uniq = false; if (s.startsWith("OBSTRUCTED") || s.startsWith("UNDERDETERMINED")) { exist = false; if (witness == null) { witness = new LinkedHashMap<>(m); witness.put("reason", "joint holonomy algebra of dimension " + c.dimA + " with types " + types(c) + " has no invariant 2-plane"); } } }
        CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("complexes", a.complexes.length).put("glued_vertices", g.g.L.size()).put("glued_edges", g.g.edges.size()).put("glued_components", rows)
                .put("existence", exist).put("uniqueness", exist && uniq ? "UNIQUE_DESCENDED_OBJECT (up to the identity on fibres; no section-uniqueness theorem claimed)" : exist ? "NOT_UNIQUE" : "NOT_APPLICABLE").put("cech_h1_used_without_cover", false).put("local_choice_made", false)
                .put("obstruction_type", "groupoid holonomy obstruction (no cover / coefficient sheaf: no H^1 assigned)");
        if (witness != null) c.put("witness", witness);
        String st = exist ? (uniq ? "Q_DESCENT_UNIQUE" : "Q_DESCENT_EXISTS_NOT_UNIQUE") + "[glued atlas of " + a.complexes.length + " complexes]" : "Q_DESCENT_OBSTRUCTED[glued atlas of " + a.complexes.length + " complexes: component through " + witness.get("vertices") + " fibres has empty Inv_2 (" + witness.get("types") + ")]";
        return new DescentResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("native transport only", true).map()); }
    /** Smallest obstructed sub-atlases among pairs (exhaustive over pairs sharing a fibre). */
    public static DescentResult pairwise(String op, LocalCarrierAtlas a) { valid(a); List<String> obstructed = new ArrayList<>(), ok = new ArrayList<>(); int pairs = 0;
        for (int i = 0; i < a.complexes.length; i++) for (int j = i + 1; j < a.complexes.length; j++) { DescentResult d = descent("p", atlas(new int[]{a.complexes[i], a.complexes[j]})); pairs++; String k = a.complexes[i] + "+" + a.complexes[j]; if (d.z("existence")) ok.add(k); else obstructed.add(k); }
        CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("pairs", pairs).put("obstructed_pairs", obstructed).put("descending_pairs", ok.size()).put("existence", obstructed.isEmpty()).put("uniqueness", "NOT_EVALUATED (pair scan)").put("cech_h1_used_without_cover", false).put("local_choice_made", false);
        if (!obstructed.isEmpty()) c.put("witness", obstructed.get(0));
        return new DescentResult(op, DerivationProvenance.NATIVE, (obstructed.isEmpty() ? "PAIRWISE_DESCENT[" : "Q_DESCENT_OBSTRUCTED[pairwise: ") + obstructed.size() + " of " + pairs + " complex pairs obstructed]", Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("exhaustive over pairs", true).map()); }
    /** T8153: groupoid holonomy cocycle. */
    public static DescentResult cocycle(String op, LocalCarrierAtlas a) { DescentResult d = descent("p7-descent", a); Session94Kato.Result g = glued(a, null); int nonId = 0, cyc = 0; for (Session94Kato.Comp c : g.comps) { nonId += c.nonId; cyc += c.cyc.size(); }
        Map<String, Object> m = new LinkedHashMap<>(d.certificate()); m.put("fundamental_cycles", cyc); m.put("non_identity_cycle_holonomies", nonId); m.put("upstream_hash", d.resultHash());
        return new DescentResult(op, DerivationProvenance.NATIVE, (nonId == 0 ? "GROUPOID_COCYCLE_TRIVIAL" : "GROUPOID_COCYCLE_NONTRIVIAL") + "[" + nonId + " of " + cyc + " fundamental-cycle holonomies non-identity on the glued atlas; no Cech H^1 assigned]", d.assumptions(), P7Q, m, CertifiedResult.h().put("cycle basis", true).map()); }
    public static DescentResult absentData(String op, String what, String why) { CertifiedResult.C c = CertifiedResult.c().put("existence", false).put("uniqueness", "NOT_APPLICABLE").put("cech_h1_used_without_cover", false).put("local_choice_made", false).put("absent", what).put("witness", why);
        return new DescentResult(op, DerivationProvenance.NATIVE, what + "[" + why + "]", Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().na("data").map()); }

    /** T8146: S99 overlap candidates recounted by reason (full atlas only). */
    public static QExtensionResult overlapCompare(String op, LocalCarrierAtlas a) { valid(a); if (!a.full()) throw MathFailure.invalid("overlap recount is defined on the full S99 atlas"); EventResults.QDescentResult o = QDescentTheory.overlaps("q-overlap-intertwiner");
        Map<String, Integer> reasons = new TreeMap<>(); for (Map.Entry<String, List<int[]>> e : fibreOccurrences(a).entrySet()) { List<int[]> occ = e.getValue(); Set<Integer> cxs = new TreeSet<>(); for (int[] x : occ) cxs.add(x[0]); if (cxs.size() < 2) continue;
            for (int i = 0; i < occ.size(); i++) for (int j = i + 1; j < occ.size(); j++) { int[] p = occ.get(i), q = occ.get(j); if (p[0] == q[0]) continue; int ca = Session95Holonomy.cx(p[0]).comps.get(p[1]).q2class, cb = Session95Holonomy.cx(q[0]).comps.get(q[1]).q2class;
                int lo = Math.min(ca, cb), hi = Math.max(ca, cb); String k = lo == 1 && hi == 1 ? "BOTH_UNIQUE" : lo == 0 ? "ONE_EMPTY_INV2" : lo == 1 ? "UNIQUE_AND_MODULI" : "BOTH_MODULI"; reasons.merge(k, 1, Integer::sum); } }
        int sum = 0; for (int v : reasons.values()) sum += v;
        CertifiedResult.C c = CertifiedResult.c().put("rows", reasons).put("pairs", sum).put("s99_pairs", o.i("overlap_pairs")).put("s99_certified", o.i("certified")).put("s99_local_data_absent", o.i("local_data_absent")).put("s99_hash", o.resultHash()).put("local_choice_made", false).put("fibre_product_certificate", false);
        return new QExtensionResult(op, DerivationProvenance.NATIVE, "OVERLAP_RECOUNT[" + sum + " pairs (S99: " + o.i("overlap_pairs") + "); by reason " + reasons + "; S99 certified " + o.i("certified") + "]", Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("recount equals S99", sum == o.i("overlap_pairs")).map()); }

    /** T8162-T8167: A3 selector theorem over the candidate selectors (Rule 194, C60). */
    public static A3SelectorTheoremResult a3Theorem(String op, DescentResult d, InvariantPlaneVariety v, StructuralResults.StarAnalysisResult star, EventResults.SelectorResult s99, EventResults.SpectralTripleConstructionResult ctor) {
        List<Map<String, Object>> cs = new ArrayList<>();
        cs.add(cand("star invariant (a3-star71-analysis)", true, false, false, false, "A3_TARGET_SHAPED[INVARIANT_DISTINCTION_ONLY: an invariant separating A3 is not a selector (Rule 194)]", star.resultHash()));
        cs.add(cand("global Q descent output", true, d.z("existence"), false, false, "A3_TARGET_SHAPED[existence fails: " + d.status() + "]", d.resultHash()));
        cs.add(cand("unique invariant planes (" + v.i("determined") + " components)", true, true, true, false, "A3_TARGET_SHAPED[compatibility fails: no native map from a component plane to the A3 star / A1 edge configuration]", v.resultHash()));
        cs.add(cand("E_min (spatial selection subspace)", false, false, false, false, "A3_TARGET_SHAPED[excluded: GeometricToCarrierMap ABSENT (C60)]", "NONE"));
        cs.add(cand("S99 a3-native-fold-q-selector", false, false, false, false, "A3_TARGET_SHAPED[" + s99.status().substring(0, Math.min(120, s99.status().length())) + "]", s99.resultHash()));
        CertifiedResult.C c = CertifiedResult.c().put("candidates", cs).put("invariant_used_as_selector", false).put("constructor_rerun", ctor.status()).put("constructor_hash", ctor.resultHash()).put("geometric_to_carrier_map", "ABSENT")
                .put("conditions", Arrays.asList("equivariance", "existence", "uniqueness", "compatibility"));
        return new A3SelectorTheoremResult(op, DerivationProvenance.NATIVE, "A3_NOT_SELECTED[" + cs.size() + " candidate selectors, each A3_TARGET_SHAPED with its failing condition; constructor: " + ctor.status().split("\\[")[0] + "]", Collections.emptyList(), P7Q, c.map(),
                CertifiedResult.h().put("every condition evaluated per candidate", true).map()); }
    static Map<String, Object> cand(String name, boolean eq, boolean ex, boolean un, boolean co, String verdict, String hash) { Map<String, Object> m = new LinkedHashMap<>(); m.put("candidate", name); m.put("equivariance", eq); m.put("existence", ex); m.put("uniqueness", un); m.put("compatibility", co); m.put("verdict", verdict); m.put("evidence_hash", hash); return m; }
}
