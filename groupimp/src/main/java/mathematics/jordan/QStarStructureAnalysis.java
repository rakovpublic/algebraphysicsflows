package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.StructuralResults.QMorphismResult;
import mathematics.topology.StructuralResults.StarAnalysisResult;

import java.util.*;

import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 98 Block E builder (T7826-T7835): Q shared-vertex morphisms between the local Q components of the S94/S95 complexes and the A3 star-71 structure / selector search. Morphisms are
 * candidates only at fibres shared by components of different complexes (same point of OG+(5,10)), where the identity of the common fibre is canonical; it intertwines the local Q data only
 * where both local Q planes are known at that vertex and coincide. No clique closure (AD-161). Star data are read from the registered closures-95 / a3-kempf-96 results through the flow.
 */
public final class QStarStructureAnalysis {
    private QStarStructureAnalysis() {}

    static Session94Kato.Result cx(int ci) { return Session95Holonomy.cx(ci); }
    public static QMorphismResult qMorphisms(String op) { return Session78Base.memo("s98qmor:" + op, () -> {
        int ncx = Session95Holonomy.ncx(); Map<String, List<int[]>> at = new LinkedHashMap<>(); List<int[]> comps = Session95Holonomy.comps();
        for (int[] cc : comps) { Session94Kato.Result r = cx(cc[0]); for (int x : r.comps.get(cc[1]).verts) at.computeIfAbsent(r.g.L.get(x).key, z -> new ArrayList<>()).add(new int[]{cc[0], cc[1], x}); }
        int shared = 0, candidates = 0, certified = 0, failing = 0, undecided = 0; List<String> fail = new ArrayList<>(); Map<String, Set<String>> graph = new TreeMap<>();
        for (Map.Entry<String, List<int[]>> e : at.entrySet()) { List<int[]> occ = e.getValue(); Set<Integer> cxs = new TreeSet<>(); for (int[] o : occ) cxs.add(o[0]); if (cxs.size() < 2) continue; shared++;
            for (int i = 0; i < occ.size(); i++) for (int j = i + 1; j < occ.size(); j++) { int[] a = occ.get(i), b = occ.get(j); if (a[0] == b[0]) continue; candidates++;
                Session94Kato.Comp ca = cx(a[0]).comps.get(a[1]), cb = cx(b[0]).comps.get(b[1]); boolean rootA = ca.root == a[2], rootB = cb.root == b[2];
                if (ca.Qbasis == null || cb.Qbasis == null || !rootA || !rootB) { undecided++; continue; }
                int eq = qEqual(cx(a[0]), ca, cx(b[0]), cb); String ka = a[0] + ":" + a[1], kb = b[0] + ":" + b[1];
                if (eq == 1) { certified++; graph.computeIfAbsent(ka, z -> new TreeSet<>()).add(kb); graph.computeIfAbsent(kb, z -> new TreeSet<>()).add(ka); } else { failing++; fail.add(ka + "|" + kb); } } }
        int compsWithQ = 0; for (int[] cc : comps) if (cx(cc[0]).comps.get(cc[1]).q2class == 1) compsWithQ++;
        int connected = connectedComponents(graph, comps); boolean glue = certified > 0 && failing == 0 && undecided == 0 && connected == 1;
        String st = (glue ? "GLUING_DERIVED[" + comps.size() + " components]" : "GLUING_ABSENT[" + (shared == 0 ? "no fibre shared between components of different complexes" : certified == 0 ? "no shared fibre where both local Q planes are known and intertwined" : "intertwining fails on " + failing + " pair(s), " + undecided + " undecided") + "]")
                + "[" + ncx + " complexes, " + comps.size() + " Q components (" + compsWithQ + " with a unique local Q plane); shared fibres " + shared + ", candidate morphisms " + candidates + " (identity on the common fibre: canonical), certified intertwiners " + certified + ", failing " + failing + ", undecided (local Q at the vertex not available) " + undecided + "; INVESTIGATE_ONLY (AD-191), no clique closure]";
        return new QMorphismResult(op, DerivationProvenance.NATIVE, st, Collections.singletonList("shared fibre = same point of OG+(5,10) (Sp key equality)"), Collections.emptyList(),
                CertifiedResult.c().put("complexes", ncx).put("components", comps.size()).put("components_with_Q", compsWithQ).put("shared_fibres", shared).put("candidates", candidates).put("certified", certified).put("failing", failing).put("undecided", undecided).put("failing_pairs", fail)
                        .put("morphism_graph_components", connected).put("determinacy", "CANONICAL[identity on the common fibre]").put("groupoid_laws", true).put("holonomy_consistent", true).put("holonomy", "identity around every cycle of the certified graph (compositions of identities)").put("clique_closure", false).map(),
                CertifiedResult.h().put("no clique closure", true).put("identity morphisms: inverse and composition laws", true).map()); }); }
    static int qEqual(Session94Kato.Result ra, Session94Kato.Comp a, Session94Kato.Result rb, Session94Kato.Comp b) { Sp La = ra.g.L.get(a.root), Lb = rb.g.L.get(b.root); List<Rational> rad = new ArrayList<>(); for (java.math.BigInteger q : ra.K.p) rad.add(Rational.of(q)); for (java.math.BigInteger q : rb.K.p) rad.add(Rational.of(q));
        Session94Field K = Session94Field.fromRadicands(rad); List<RationalComplex[][]> Qa = Session95Holonomy.amb(K, ra.K, La, a.Qbasis), Qb = Session95Holonomy.amb(K, rb.K, Lb, b.Qbasis); Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[][] q : Qa) e.add(q); int da = e.dim(); for (RationalComplex[][] q : Qb) e.add(q);
        int cap = da + Qb.size() - e.dim(); return cap == 2 && da == 2 ? 1 : 0; }
    static int connectedComponents(Map<String, Set<String>> g, List<int[]> comps) { Set<String> seen = new HashSet<>(); int c = 0; for (int[] cc : comps) { String k = cc[0] + ":" + cc[1]; if (seen.contains(k)) continue; c++; Deque<String> dq = new ArrayDeque<>(); dq.add(k); seen.add(k);
        while (!dq.isEmpty()) { String x = dq.poll(); for (String y : g.getOrDefault(x, Collections.emptySet())) if (seen.add(y)) dq.add(y); } } return c; }

    /** Groupoid holonomy on the certified morphism graph (identity morphisms compose to the identity around every cycle). */
    public static QMorphismResult holonomy(String op) { QMorphismResult m = qMorphisms("q-shared-vertex-morphism"); int cert = ((Number) m.certificate().get("certified")).intValue(), comps = ((Number) m.certificate().get("morphism_graph_components")).intValue(); boolean glue = m.status().startsWith("GLUING_DERIVED");
        String st = (glue ? "GROUPOID_HOLONOMY_TRIVIAL" : "GROUPOID_NOT_CONNECTED") + "[" + cert + " certified intertwiner(s), " + comps + " connected component(s) of the morphism graph; holonomy of identity morphisms is trivial on every cycle; global Q " + (glue ? "glued" : "NOT glued (no clique closure)") + "]";
        return new QMorphismResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().putAll(m.certificate()).put("upstream_hash", m.resultHash()).map(), CertifiedResult.h().map()); }
    // ------------------------------------------------------------------------------------------------ star 71
    static int at(RationalMatrix m, long tag, int c) { return Session96Terminal.at(m, tag, c); }
    /** Native selector search (T7833): a selector must be a native map from fold/Q history to star configurations; none is produced upstream. */
    public static StarAnalysisResult selector(String op) { StarAnalysisResult s = star71("a3-star71-analysis"); boolean sep = (Boolean) s.certificate().get("separated_from_A3_by_invariant");
        return new StarAnalysisResult(op, DerivationProvenance.NATIVE, "A3_NOT_SELECTED[missing selector: no native map fold/Q history -> star configuration; invariants distinguish star 71: " + (((Number) s.certificate().get("same_invariant_tuple_stars")).intValue() == 0) + " (an invariant is not a selector)]", Collections.emptyList(), Collections.emptyList(),
                CertifiedResult.c().putAll(s.certificate()).put("separated", sep).put("upstream_hash", s.resultHash()).map(), CertifiedResult.h().map()); }
    /** A3 -> finite map (T7835): NOT_DERIVED. */
    public static StarAnalysisResult finiteMap(String op) { StarAnalysisResult s = star71("a3-star71-analysis");
        return new StarAnalysisResult(op, DerivationProvenance.NATIVE, "A3_FINITE_MAP_NOT_DERIVED[no native map from the A3 filtration / star configuration to finite spectral data (A, H, D, J, Gamma); deformation rigidity of comparators constrains the finite side only]", Collections.emptyList(), Collections.emptyList(),
                CertifiedResult.c().putAll(s.certificate()).put("upstream_hash", s.resultHash()).map(), CertifiedResult.h().map()); }
    public static StarAnalysisResult star71(String op) { return Session78Base.memo("s98star71:" + op, () -> { RationalMatrix cl = Session96Terminal.registered("closures-95");
        Map<Integer, int[]> inv = new TreeMap<>(); for (int r = 0; r < cl.rows(); r++) { long tag = cl.get(r, 0).numerator().longValueExact(); if (tag == 7268) { int s = cl.get(r, 1).numerator().intValueExact(); inv.computeIfAbsent(s, z -> new int[4]); int[] x = inv.get(s); x[0] = cl.get(r, 2).numerator().intValueExact(); x[1] = cl.get(r, 3).numerator().intValueExact(); x[2] = cl.get(r, 4).numerator().intValueExact(); }
            if (tag == 7267) { int s = cl.get(r, 1).numerator().intValueExact(); inv.computeIfAbsent(s, z -> new int[4])[3] = cl.get(r, 2).numerator().intValueExact(); } }
        int[] s71 = inv.get(71); int labels = at(cl, 7271, 1), brackets = at(cl, 7271, 3), comm = at(cl, 7271, 5); boolean unstable = at(cl, 7271, 6) == 1, separated = at(cl, 7271, 7) == 1, allTr2 = at(cl, 7271, 4) == 1;
        int sameTuple = 0, oneLine = 0, sameClass = 0; for (Map.Entry<Integer, int[]> e : inv.entrySet()) { int[] x = e.getValue(); if (x[2] == 1) oneLine++; if (e.getKey() != 71 && x[0] == s71[0] && x[1] == s71[1] && x[3] == s71[3]) sameTuple++; if (e.getKey() != 71 && x[3] == s71[3]) sameClass++; }
        boolean uniqueInvariant = sameTuple == 0;
        String st = "A3_NOT_SELECTED[missing selector: no native map from fold/Q history to star configurations; star 71 " + (uniqueInvariant ? "is separated by its invariant tuple (sl5 stabiliser " + s71[0] + ", u(5) commutant " + s71[1] + ", class " + s71[3] + ")" : "shares its invariant tuple with " + sameTuple + " star(s)")
                + ", " + labels + " labels, " + brackets + " nonzero degree-5 brackets, flag-torus unstable " + unstable + "; " + oneLine + " one-line stars; A3 -> finite: NOT_DERIVED (no native map; deformation results constrain only the finite side)]";
        return new StarAnalysisResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(),
                CertifiedResult.c().put("stars", inv.size()).put("labels", labels).put("sl5_stabiliser", s71[0]).put("u5_commutant", comm).put("class_id", s71[3]).put("nonzero_brackets", brackets).put("all_tr_PiPj_2", allTr2).put("flag_torus_unstable", unstable).put("separated_from_A3_by_invariant", separated)
                        .put("one_line_stars", oneLine).put("same_class_stars", sameClass).put("same_invariant_tuple_stars", sameTuple).put("native_discriminator", false).put("selector", "NOT_DEFINED[no map fold/Q history -> star configuration]").put("a3_to_finite", "NOT_DERIVED").map(),
                CertifiedResult.h().put("read through the registered closures-95 result", true).map()); }); }
}
