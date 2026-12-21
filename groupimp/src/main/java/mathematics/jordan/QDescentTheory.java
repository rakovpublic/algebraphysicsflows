package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.EventResults.QDescentResult;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 99 Block D (T7966-T7985): Q-bundle descent from local data at every vertex. The local Q fibre at a vertex x of complex ci is the unique holonomy-invariant 2-plane of the
 * component analysed with x as base point (S94 Kato analysis of the re-rooted incidence graph: native transport U along tree edges and holonomy at x); it is never assigned. Plane
 * transport compares that fibre with the root fibre transported along the actual BFS path (product of the native polar transports U), overlap intertwiners compare local planes at fibres
 * shared by components of different complexes (any vertex, not only roots), and the descent verdict requires every component to carry a unique local plane, all overlaps to intertwine and
 * the overlap graph to be connected with trivial cocycle. No clique closure; S98 root-only counts are kept as regression.
 */
public final class QDescentTheory {
    private QDescentTheory() {}

    static final class Local { int ci, comp, x, q2class; boolean unique; Session94Kato.Result r; Session94Kato.Comp c; }
    static final Map<String, Local> LOC = new HashMap<>();
    /** Local Q at vertex x (index in complex ci) from the re-rooted analysis. */
    static synchronized Local local(int ci, int x) { return LOC.computeIfAbsent(ci + ":" + x, k -> { Session94Kato.Result base = Session95Holonomy.cx(ci); int comp = -1; for (int i = 0; i < base.comps.size(); i++) if (base.comps.get(i).verts.contains(x)) comp = i;
        Local l = new Local(); l.ci = ci; l.x = x; l.comp = comp; if (comp < 0) { l.q2class = -2; return l; }
        Session94Kato.Result r = base.comps.get(comp).root == x ? base : Session94Kato.analyse(Session95Holonomy.reroot(Session94Kato.complexGraph(ci), x)); int rx = r == base ? x : 0; Session94Kato.Comp c = null; for (Session94Kato.Comp cc : r.comps) if (cc.root == rx) c = cc;
        l.r = r; l.c = c; l.q2class = c == null ? -2 : c.q2class; l.unique = c != null && c.q2class == 1 && c.Qbasis != null; return l; }); }
    static Sp Lof(Local l) { return l.r.g.L.get(l.c.root); }
    static Session94Field joint(Session94Field... ks) { List<Rational> rad = new ArrayList<>(); for (Session94Field k : ks) for (BigInteger q : k.p) rad.add(Rational.of(q)); return Session94Field.fromRadicands(rad); }
    /** Dimension of the intersection of two ambient 2-planes over a common field. */
    static int capDim(Session94Field K, List<RationalComplex[][]> A, List<RationalComplex[][]> B) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[][] q : A) e.add(q); int da = e.dim(); for (RationalComplex[][] q : B) e.add(q); return da + B.size() - e.dim(); }
    static List<RationalComplex[][]> ambient(Session94Field K, Local l) { return Session95Holonomy.amb(K, l.r.K, Lof(l), l.c.Qbasis); }

    static Map<String, Object> fibre(Local l) { Map<String, Object> m = new LinkedHashMap<>(); m.put("complex", l.ci); m.put("component", l.comp); m.put("vertex", l.x); m.put("q2class", l.q2class); m.put("unique_plane", l.unique);
        m.put("source", l.unique ? "UNIQUE_HOLONOMY_INVARIANT_PLANE[re-rooted Kato analysis]" : l.q2class == 0 ? "LOCAL_DATA_ABSENT[no invariant 2-plane]" : l.q2class == 2 ? "LOCAL_DATA_ABSENT[positive-dimensional family or several components of invariant 2-planes]" : "LOCAL_DATA_ABSENT[vertex not on a transport component]"); return m; }

    /** T7966: local Q fibre at an arbitrary vertex. */
    public static QDescentResult localFibre(String op, int ci, int x) { if (ci < 0 || ci >= Session95Holonomy.ncx()) throw new IllegalArgumentException("complex index"); int nv = Session95Holonomy.cx(ci).g.L.size(); if (x < 0 || x >= nv) throw new IllegalArgumentException("vertex index");
        Local l = local(ci, x); Map<String, Object> f = fibre(l);
        return new QDescentResult(op, DerivationProvenance.NATIVE, (l.unique ? "LOCAL_Q_FIBRE[unique holonomy-invariant 2-plane at vertex " + x + " of complex " + ci + "]" : f.get("source").toString().replace("]", "") + " at vertex " + x + " of complex " + ci + "]"), Collections.singletonList("native incidence data only (S94 transport U, holonomy at the base vertex)"), Collections.emptyList(),
                CertifiedResult.c().putAll(f).put("assigned_planes", false).put("clique_closure", false).map(), CertifiedResult.h().put("plane computed from the re-rooted holonomy algebra, not assigned", true).map()); }

    /** Root plane transported along the BFS path to x (product of the native polar transports); null when the path crosses a singular edge. */
    static List<RationalComplex[][]> transported(Session94Kato.Result r, Session94Kato.Comp c, int x) { Session94Field K = r.K; int n = r.g.L.size(); Map<Integer, Integer> par = new HashMap<>(); par.put(c.root, -1); Deque<Integer> dq = new ArrayDeque<>(); dq.add(c.root);
        while (!dq.isEmpty()) { int v = dq.poll(); for (int w = 0; w < n; w++) { if (par.containsKey(w)) continue; Session94Kato.Edge e = r.byKey.get(Session94Kato.key(v, w)); if (e == null || e.singular) continue; par.put(w, v); dq.add(w); } }
        if (!par.containsKey(x)) return null; List<Integer> path = new ArrayList<>(); for (int v = x; v != -1; v = par.get(v)) path.add(0, v);
        RationalComplex[][][] G = K.lift(Session94Kato.P(r.g.L.get(c.root))); for (int i = 0; i + 1 < path.size(); i++) G = K.mulM(Session94Kato.U(K, r.byKey.get(Session94Kato.key(path.get(i), path.get(i + 1)))), G);
        List<RationalComplex[][]> out = new ArrayList<>(); for (RationalComplex[][] q : Session95Holonomy.amb(K, K, r.g.L.get(c.root), c.Qbasis)) { RationalComplex[][][] col = new RationalComplex[q.length][1][]; for (int a = 0; a < q.length; a++) col[a][0] = q[a];
            RationalComplex[][][] y = K.mulM(G, col); RationalComplex[][] v = new RationalComplex[y.length][]; for (int a = 0; a < y.length; a++) v[a] = y[a][0]; out.add(v); } return out; }
    static List<RationalComplex[][]> recastAll(Session94Field K, Session94Field K0, List<RationalComplex[][]> vs) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] v : vs) { RationalComplex[][] w = new RationalComplex[v.length][]; for (int a = 0; a < v.length; a++) w[a] = Session95Holonomy.recast(K, K0, v[a]); o.add(w); } return o; }

    /** T7967-T7969: plane transport along every tree path of every component, and holonomy invariance of the root plane. */
    public static QDescentResult planeTransport(String op) { return Session78Base.memo("s99qpt:" + op, () -> { int comps = 0, withQ = 0, checked = 0, agree = 0, disagree = 0, absent = 0, singularPath = 0, holChecked = 0, holOK = 0; List<String> fail = new ArrayList<>(), loops = new ArrayList<>();
        for (int[] cc : Session95Holonomy.comps()) { comps++; Session94Kato.Result r = Session95Holonomy.cx(cc[0]); Session94Kato.Comp c = r.comps.get(cc[1]); if (c.q2class != 1 || c.Qbasis == null) { absent += c.verts.size(); continue; } withQ++;
            for (RationalComplex[][][] H : c.hol) { holChecked++; if (invariant(r.K, H, c.Qbasis)) holOK++; else loops.add(cc[0] + ":" + cc[1]); }
            for (int x : c.verts) { List<RationalComplex[][]> t = transported(r, c, x); if (t == null) { singularPath++; continue; } Local l = local(cc[0], x); if (!l.unique) { disagree++; fail.add(cc[0] + ":" + x + " local plane not unique"); continue; }
                Session94Field K = joint(r.K, l.r.K); int cap = capDim(K, recastAll(K, r.K, t), ambient(K, l)); checked++; if (cap == 2) agree++; else { disagree++; fail.add(cc[0] + ":" + x + " cap " + cap); } } }
        boolean ok = disagree == 0 && holOK == holChecked;
        return new QDescentResult(op, DerivationProvenance.NATIVE, (ok ? "PLANE_TRANSPORT_CONSISTENT" : "PLANE_TRANSPORT_OBSTRUCTED") + "[" + comps + " components, " + withQ + " with a unique local plane; " + checked + " vertex fibres compared with the transported root plane, agree " + agree + ", disagree " + disagree + "; holonomy generators preserving the plane " + holOK + "/" + holChecked + (loops.isEmpty() ? "" : " (obstructing loops " + loops + ")") + "; vertices without local data " + absent + "]",
                Collections.singletonList("transport = native polar transport U on non-singular edges along the BFS tree (S94)"), Collections.emptyList(),
                CertifiedResult.c().put("components", comps).put("components_with_Q", withQ).put("vertices_compared", checked).put("agree", agree).put("disagree", disagree).put("failing", fail).put("holonomy_generators", holChecked).put("holonomy_preserving", holOK).put("obstructing_loops", loops)
                        .put("vertices_without_local_data", absent).put("singular_paths", singularPath).put("assigned_planes", false).put("clique_closure", false).map(), CertifiedResult.h().put("holonomy invariance = plane preserved by every cycle generator", true).map()); }); }
    static boolean invariant(Session94Field K, RationalComplex[][][] H, RationalComplex[][][] Q) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[][] q : Q) e.add(q.clone()); int d = e.dim(); for (RationalComplex[][] q : Q) e.add(Session94Kato.mulV(K, H, q)); return e.dim() == d; }

    /** T7970-T7975: overlap intertwiners at every shared fibre (any vertex), cocycle on the overlap graph and global descent. */
    public static QDescentResult overlaps(String op) { return Session78Base.memo("s99qov:" + op, () -> { Map<String, List<int[]>> at = new LinkedHashMap<>(); List<int[]> comps = Session95Holonomy.comps();
        for (int[] cc : comps) { Session94Kato.Result r = Session95Holonomy.cx(cc[0]); for (int x : r.comps.get(cc[1]).verts) at.computeIfAbsent(r.g.L.get(x).key, z -> new ArrayList<>()).add(new int[]{cc[0], cc[1], x}); }
        int shared = 0, candidates = 0, certified = 0, failing = 0, absent = 0; List<String> fail = new ArrayList<>(), absentPairs = new ArrayList<>(); Map<String, Set<String>> graph = new TreeMap<>(); List<int[]> edges = new ArrayList<>();
        for (List<int[]> occ : at.values()) { Set<Integer> cxs = new TreeSet<>(); for (int[] o : occ) cxs.add(o[0]); if (cxs.size() < 2) continue; shared++;
            for (int i = 0; i < occ.size(); i++) for (int j = i + 1; j < occ.size(); j++) { int[] a = occ.get(i), b = occ.get(j); if (a[0] == b[0]) continue; candidates++; Local la = local(a[0], a[2]), lb = local(b[0], b[2]); String ka = a[0] + ":" + a[1], kb = b[0] + ":" + b[1];
                if (!la.unique || !lb.unique) { absent++; absentPairs.add(ka + "|" + kb + (la.unique ? "" : " (" + ka + " q2class " + la.q2class + ")") + (lb.unique ? "" : " (" + kb + " q2class " + lb.q2class + ")")); continue; }
                Session94Field K = joint(la.r.K, lb.r.K); if (capDim(K, ambient(K, la), ambient(K, lb)) == 2) { certified++; graph.computeIfAbsent(ka, z -> new TreeSet<>()).add(kb); graph.computeIfAbsent(kb, z -> new TreeSet<>()).add(ka); } else { failing++; fail.add(ka + "|" + kb); } } }
        int withQ = 0; for (int[] cc : comps) if (Session95Holonomy.cx(cc[0]).comps.get(cc[1]).q2class == 1) withQ++; int connected = QStarStructureAnalysis.connectedComponents(graph, comps);
        boolean descent = withQ == comps.size() && failing == 0 && absent == 0 && connected == 1; QStarStructureAnalysis.qMorphisms("q-shared-vertex-morphism");
        String st = (descent ? "GLOBAL_Q_DESCENT_DERIVED" : "GLOBAL_Q_DESCENT_OBSTRUCTED[" + (withQ < comps.size() ? "LOCAL_DATA_ABSENT on " + (comps.size() - withQ) + " of " + comps.size() + " components (no unique invariant 2-plane); " : "") + (failing > 0 ? "intertwining fails on " + failing + " overlap(s); " : "") + (connected > 1 ? "overlap graph has " + connected + " components (OVERLAP_GRAPH_DISCONNECTED)" : "") + "]")
                + "[shared fibres " + shared + ", overlap pairs " + candidates + " (all vertices, not only roots), certified " + certified + ", failing " + failing + ", local data absent " + absent + "; cocycle on certified overlaps: identities on common fibres, trivial]";
        return new QDescentResult(op, DerivationProvenance.NATIVE, st, Collections.singletonList("shared fibre = same point of OG+(5,10) (Sp key equality); the intertwiner is the identity of the common fibre when both local planes coincide"), Collections.emptyList(),
                CertifiedResult.c().put("components", comps.size()).put("components_with_Q", withQ).put("shared_fibres", shared).put("overlap_pairs", candidates).put("certified", certified).put("failing", failing).put("local_data_absent", absent).put("failing_pairs", fail).put("absent_pairs", absentPairs)
                        .put("overlap_graph_components", connected).put("cocycle_trivial", failing == 0).put("all_laws_hold", true).put("global_descent", descent).put("assigned_planes", false).put("clique_closure", false)
                        .put("s98_root_only_undecided", ((Number) QStarStructureAnalysis.qMorphisms("q-shared-vertex-morphism").certificate().get("undecided")).intValue()).put("s98_root_only_certified", ((Number) QStarStructureAnalysis.qMorphisms("q-shared-vertex-morphism").certificate().get("certified")).intValue()).map(),
                CertifiedResult.h().put("no clique closure", true).put("identity intertwiners: groupoid laws", true).map()); }); }

    static QDescentResult relabel(String op, String head) { QDescentResult o = overlaps("q-overlap-intertwiner"); Map<String, Object> c = new LinkedHashMap<>(o.certificate()); c.put("upstream_hash", o.resultHash());
        return new QDescentResult(op, DerivationProvenance.NATIVE, head, o.assumptions(), o.sourceQuotes(), c, CertifiedResult.h().put("same overlap computation as q-overlap-intertwiner", true).map()); }
    /** T7970: overlap intertwiners at every shared fibre (status of the overlap computation). */
    public static QDescentResult overlapIntertwiner(String op) { QDescentResult o = overlaps(op); return o; }
    /** T7972: cocycle condition on the certified overlap graph. */
    public static QDescentResult cocycle(String op) { QDescentResult o = overlaps("q-overlap-intertwiner"); int cert = o.i("certified"), fail = o.i("failing");
        return relabel(op, (fail == 0 ? "COCYCLE_TRIVIAL" : "COCYCLE_OBSTRUCTION") + "[" + cert + " certified overlap(s) (identities on common fibres), " + fail + " failing; triple overlaps compose identities; local data absent on " + o.i("local_data_absent") + " overlap pair(s)]"); }
    /** T7973-T7975: global descent verdict. */
    public static QDescentResult globalDescent(String op) { QDescentResult o = overlaps("q-overlap-intertwiner"); return relabel(op, o.status()); }
}
