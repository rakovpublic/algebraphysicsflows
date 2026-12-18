package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 85 Block E (T5606-T5625): principal-bundle data, chart transport, holonomy on multi-chart complexes and the derived deformation complex on U85-CX.
 * <p>so(10) acts on the 32-dim model through gamma_a gamma_b (a &lt; b). The vertex stabiliser of [p] is the kernel of [X_1 p .. X_45 p | p]; the chart transporters
 * are those of Session85Complex. A connection would be a native rule choosing one transporter per edge: on edges lying in both charts the two native
 * transporters differ by a non-trivial element of the vertex stabiliser (chart dependence), so no chart-independent rule exists in I85 (NO_GO_SCOPED[U85-CX]).
 */
public final class Session85Gauge {
    private Session85Gauge() {}
    static final int N = 32;
    static List<RationalComplex[][]> so10() { return Session78Base.memo("s85so10", () -> { List<RationalComplex[][]> o = new ArrayList<>(); for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) o.add(Qi.mul(Session85Complex.gamma(a), Session85Complex.gamma(b))); return o; }); }
    static RationalComplex[][] colsOf(List<RationalComplex[]> cols, int n) { return Qi.columns(cols, n); }
    /** dim of the stabiliser of the lines [p_1], ..., [p_k] in so(10). */
    static int stabDim(List<RationalComplex[]> ps) { List<RationalComplex[][]> X = so10(); int k = ps.size(); int nv = X.size() + k; RationalComplex[][] M = Qi.zero(N * k, nv);
        for (int s = 0; s < k; s++) { RationalComplex[] p = ps.get(s); for (int c = 0; c < X.size(); c++) { RationalComplex[] xp = Qi.apply(X.get(c), p); for (int i = 0; i < N; i++) M[s * N + i][c] = xp[i]; } for (int i = 0; i < N; i++) M[s * N + i][X.size() + s] = p[i].negate(); }
        return nv - Qi.rank(M); }
    static boolean isId(RationalComplex[][] H) { return Qi.equal(H, Qi.identity(N)); }
    static boolean scalarMultiple(RationalComplex[][] H) { RationalComplex c = H[0][0]; return Qi.equal(H, Qi.scale(Qi.identity(N), c)); }

    // ================================================================== bundle-85 (T5606, T5613)
    /** Rows: per vertex [5606, complex, vertex, chart of definition, in chart 0, in chart beta, stabiliser dim]; per edge [15606, complex, x, y, joint stabiliser dim, #charts containing both, chart-0 transporter maps p_x to [p_y], chart-beta ditto];
     *  per complex [25606, complex, #triangles, #triangle cocycles = identity (single chart, per chart available)]; gauge law [5613, complex, #edge pairs checked, #conjugation-invariance failures]. [] */
    public static RationalMatrix bundle85(RationalVector v) { int[] a = ints(v, "bundle-85 needs []"); noArg(a, "bundle-85");
        return Session77Base.cached("s85bun", () -> { Session69Certificates.Table t = table(); int ci = 0;
            for (Session85Complex.Cx c : Session85Complex.all()) { int n = c.V.size();
                for (int x = 0; x < n; x++) { Session85Complex.Vertex vx = c.V.get(x); t.row(5606, ci, x, vx.chart, Session85Complex.inChart(vx, 0), Session85Complex.inChart(vx, 1), stabDim(Collections.singletonList(vx.p))); }
                for (int[] e : c.edges) { Session85Complex.Vertex x = c.V.get(e[0]), y = c.V.get(e[1]); int charts = 0; int[] maps = {-1, -1};
                    for (int ch = 0; ch < 2; ch++) if (Session85Complex.inChart(x, ch) && Session85Complex.inChart(y, ch)) { charts++; maps[ch] = Session85Complex.proportional(Qi.apply(Session85Complex.transporter(x, y, ch), x.p), y.p) ? 1 : 0; }
                    t.row(15606, ci, e[0], e[1], stabDim(Arrays.asList(x.p, y.p)), charts, maps[0], maps[1]); }
                long cyc = 0, ok = 0; for (int[] tr : c.tri) for (int ch = 0; ch < 2; ch++) { Session85Complex.Vertex A = c.V.get(tr[0]), B = c.V.get(tr[1]), C = c.V.get(tr[2]); if (!(Session85Complex.inChart(A, ch) && Session85Complex.inChart(B, ch) && Session85Complex.inChart(C, ch))) continue; cyc++;
                        RationalComplex[][] H = Qi.mul(Session85Complex.transporter(C, A, ch), Qi.mul(Session85Complex.transporter(B, C, ch), Session85Complex.transporter(A, B, ch))); if (isId(H)) ok++; }
                t.row(25606, ci, cyc, ok);
                // gauge law: h in Stab[p_x] (the chart-change element of an edge) conjugates holonomy; trace and identity status are invariant
                long pairs = 0, fails = 0; for (Hol h : holonomies(c)) { for (RationalComplex[][] D : chartChanges(c)) { pairs++; RationalComplex[][] Hc = Qi.mul(Qi.mul(D, h.H), inv(D)); if (!Qi.trace(Hc).equals(Qi.trace(h.H)) || isId(Hc) != isId(h.H)) fails++; } }
                t.row(5613, ci, pairs, fails); ci++; }
            return t.matrix(); }); }
    static RationalComplex[][] inv(RationalComplex[][] A) { RationalComplex[][] I = Qi.identity(N); List<RationalComplex[]> cols = new ArrayList<>(); for (int j = 0; j < N; j++) { RationalComplex[] e = new RationalComplex[N]; for (int i = 0; i < N; i++) e[i] = I[i][j]; RationalComplex[] x = Qi.solve(A, e); need(x != null, "invertible"); cols.add(x); } return Qi.columns(cols, N); }
    /** D_e = (T^0_xy)^-1 T^beta_xy for edges lying in both charts. */
    static List<RationalComplex[][]> chartChanges(Session85Complex.Cx c) { List<RationalComplex[][]> o = new ArrayList<>(); for (int[] e : c.edges) { Session85Complex.Vertex x = c.V.get(e[0]), y = c.V.get(e[1]);
            if (Session85Complex.inChart(x, 0) && Session85Complex.inChart(y, 0) && Session85Complex.inChart(x, 1) && Session85Complex.inChart(y, 1)) o.add(Qi.mul(inv(Session85Complex.transporter(x, y, 0)), Session85Complex.transporter(x, y, 1))); } return o; }

    // ================================================================== holonomy (T5607, T5608, T5612)
    static final class Hol { int assignment, cycle; RationalComplex[][] H; boolean defined; }
    /** Fundamental cycles (spanning tree from vertex 0) as vertex sequences. */
    static List<List<Integer>> cycles(Session85Complex.Cx c) { int n = c.V.size(); int[] par = new int[n]; Arrays.fill(par, -2); List<List<Integer>> out = new ArrayList<>();
        for (int s = 0; s < n; s++) { if (par[s] != -2) continue; par[s] = -1; Deque<Integer> q = new ArrayDeque<>(); q.add(s); while (!q.isEmpty()) { int x = q.poll(); for (int y : Session85Complex.nbrs(c, x)) if (par[y] == -2) { par[y] = x; q.add(y); } } }
        for (int[] e : c.edges) { if (par[e[1]] == e[0] || par[e[0]] == e[1]) continue; List<Integer> pu = path(par, e[0]), pv = path(par, e[1]); // root..u, root..v
            int lca = 0; while (lca + 1 < pu.size() && lca + 1 < pv.size() && pu.get(lca + 1).equals(pv.get(lca + 1))) lca++;
            List<Integer> cyc = new ArrayList<>(); for (int i = lca; i < pu.size(); i++) cyc.add(pu.get(i)); for (int i = pv.size() - 1; i >= lca; i--) cyc.add(pv.get(i)); out.add(cyc); }
        return out; }
    static List<Integer> path(int[] par, int x) { LinkedList<Integer> p = new LinkedList<>(); while (x >= 0) { p.addFirst(x); x = par[x]; } return p; }
    /** Assignments: 0 all chart 0, 1 all chart beta, 2 mixed (alternating where both charts contain the edge). */
    static List<Hol> holonomies(Session85Complex.Cx c) { List<Hol> o = new ArrayList<>(); List<List<Integer>> cy = cycles(c);
        for (int asg = 0; asg < 3; asg++) for (int k = 0; k < cy.size(); k++) { List<Integer> cyc = cy.get(k); Hol h = new Hol(); h.assignment = asg; h.cycle = k; h.defined = true; RationalComplex[][] H = Qi.identity(N);
                for (int i = 0; i + 1 < cyc.size(); i++) { Session85Complex.Vertex x = c.V.get(cyc.get(i)), y = c.V.get(cyc.get(i + 1)); boolean in0 = Session85Complex.inChart(x, 0) && Session85Complex.inChart(y, 0), in1 = Session85Complex.inChart(x, 1) && Session85Complex.inChart(y, 1);
                    int ch; if (asg == 0) ch = in0 ? 0 : -1; else if (asg == 1) ch = in1 ? 1 : -1; else ch = (in0 && in1) ? i % 2 : (in0 ? 0 : (in1 ? 1 : -1));
                    if (ch < 0) { h.defined = false; break; } H = Qi.mul(Session85Complex.transporter(x, y, ch), H); }
                h.H = h.defined ? H : null; if (h.defined) o.add(h); }
        return o; }
    static RationalComplex[][] logUnipotent(RationalComplex[][] H) { RationalComplex[][] X = Qi.sub(H, Qi.identity(N)); RationalComplex[][] P = X, L = Qi.zero(N, N); for (int k = 1; k <= N; k++) { if (Qi.isZero(P)) break; L = Qi.add(L, Qi.scale(P, cq(R(k % 2 == 1 ? 1 : -1, k)))); P = Qi.mul(P, X); } return L; }
    static boolean unipotent(RationalComplex[][] H) { RationalComplex[][] X = Qi.sub(H, Qi.identity(N)), P = X; for (int k = 1; k <= N; k++) { if (Qi.isZero(P)) return true; P = Qi.mul(P, X); } return Qi.isZero(P); }
    static RationalComplex[] flat(RationalComplex[][] A) { RationalComplex[] o = new RationalComplex[N * N]; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) o[i * N + j] = A[i][j]; return o; }
    static int lieDim(List<RationalComplex[][]> gens) { List<RationalComplex[][]> basis = new ArrayList<>(); List<RationalComplex[]> flats = new ArrayList<>();
        Deque<RationalComplex[][]> todo = new ArrayDeque<>(gens); while (!todo.isEmpty() && basis.size() < 120) { RationalComplex[][] X = todo.poll(); List<RationalComplex[]> f = new ArrayList<>(flats); f.add(flat(X)); if (Qi.rank(Qi.columns(f, N * N)) == flats.size()) continue; flats.add(flat(X));
            for (RationalComplex[][] Y : new ArrayList<>(basis)) todo.add(Qi.sub(Qi.mul(X, Y), Qi.mul(Y, X))); basis.add(X); }
        return basis.size(); }
    /** Rows per holonomy [5608, complex, assignment, cycle, length, identity, unipotent, scalar, fixes [p_base]]; per complex and assignment [15608, complex, assignment, #cycles defined, #non-identity, dim generated Lie algebra (unipotent logs), commuting flag];
     *  chart dependence [5607, complex, #edges in both charts, #edges with D_e != 1, #D_e fixing [p_x]]; refinement [5612, coarse, fine, #non-identity holonomies (assignment 0) coarse, fine]. [] */
    public static RationalMatrix holonomy85(RationalVector v) { int[] a = ints(v, "holonomy-cx-85 needs []"); noArg(a, "holonomy-cx-85");
        return Session77Base.cached("s85hol", () -> { Session69Certificates.Table t = table(); int ci = 0; Map<String, Integer> nonId0 = new HashMap<>();
            for (Session85Complex.Cx c : Session85Complex.all()) { List<List<Integer>> cy = cycles(c); List<Hol> hs = holonomies(c); int[] cnt = new int[3], non = new int[3]; List<List<RationalComplex[][]>> logs = new ArrayList<>(); List<List<RationalComplex[][]>> Hs = new ArrayList<>(); for (int i = 0; i < 3; i++) { logs.add(new ArrayList<>()); Hs.add(new ArrayList<>()); }
                for (Hol h : hs) { List<Integer> cyc = cy.get(h.cycle); RationalComplex[] p0 = c.V.get(cyc.get(0)).p; boolean id = isId(h.H), uni = unipotent(h.H); cnt[h.assignment]++; if (!id) non[h.assignment]++; if (uni && !id) logs.get(h.assignment).add(logUnipotent(h.H)); Hs.get(h.assignment).add(h.H);
                    t.row(5608, ci, h.assignment, h.cycle, cyc.size() - 1, id, uni, scalarMultiple(h.H), Session85Complex.proportional(Qi.apply(h.H, p0), p0)); }
                for (int asg = 0; asg < 3; asg++) { boolean comm = true; List<RationalComplex[][]> L = Hs.get(asg); for (int i = 0; i < L.size(); i++) for (int j = i + 1; j < L.size(); j++) if (!Qi.equal(Qi.mul(L.get(i), L.get(j)), Qi.mul(L.get(j), L.get(i)))) comm = false;
                    t.row(15608, ci, asg, cnt[asg], non[asg], lieDim(logs.get(asg)), comm); }
                nonId0.put(c.id, non[0]);
                int both = 0, nontriv = 0, fix = 0; for (int[] e : c.edges) { Session85Complex.Vertex x = c.V.get(e[0]), y = c.V.get(e[1]); if (!(Session85Complex.inChart(x, 0) && Session85Complex.inChart(y, 0) && Session85Complex.inChart(x, 1) && Session85Complex.inChart(y, 1))) continue; both++;
                    RationalComplex[][] D = Qi.mul(inv(Session85Complex.transporter(x, y, 0)), Session85Complex.transporter(x, y, 1)); if (!scalarMultiple(D)) nontriv++; if (Session85Complex.proportional(Qi.apply(D, x.p), x.p)) fix++; }
                t.row(5607, ci, both, nontriv, fix); ci++; }
            t.row(5612, 3, 5, nonId0.get("CX-C4"), nonId0.get("CX-C4-REF")); t.row(5612, 0, 6, nonId0.get("CX-LINE4"), nonId0.get("CX-LINE4-REF"));
            return t.matrix(); }); }

    // ================================================================== chern-weil-85 / bordism-85 (T5609, T5610, T5617): BLOCKED with exact reasons
    /** [5609, BLOCKED 1, reason code 1 (no canonical connection: holonomy-cx-85 5607)]; [5610, BLOCKED 1, reason 2 (no native Lorentz / spin^c bordism data; AD-49)]; [5617, #Block D candidates, #with anomaly data (0)]. [] */
    public static RationalMatrix chernWeil85(RationalVector v) { int[] a = ints(v, "chern-weil-85 needs []"); noArg(a, "chern-weil-85"); Session69Certificates.Table t = table(); t.row(5609, 1, 1); t.row(5610, 1, 2); t.row(5617, 2, 0); return t.matrix(); }

    // ================================================================== selb-derived-85 (T5611)
    /** Per complex with all vertices in chart 0: [5611, complex, #vertices, #edges, dim Def (linearised A1 on every edge), dim trivial (translations + gl5), dim H1 = Def - trivial, rank-2 edge differences]; [15611, N_e field defined in I85 (0), selector output (0)]. [] */
    public static RationalMatrix selbDerived85(RationalVector v) { int[] a = ints(v, "selb-derived-85 needs []"); noArg(a, "selb-derived-85");
        return Session77Base.cached("s85selb", () -> { Session69Certificates.Table t = table(); int ci = -1;
            for (Session85Complex.Cx c : Session85Complex.all()) { ci++; boolean allZero = true; for (Session85Complex.Vertex x : c.V) if (x.chart != 0) allZero = false; if (!allZero || c.edges.isEmpty()) continue; int n = c.V.size(), nv = 10 * n;
                List<RationalComplex[]> rows = new ArrayList<>(); int rank2 = 0;
                for (int[] e : c.edges) { RationalComplex[] d = vec(Session85Complex.diff(c.V.get(e[1]).omega, c.V.get(e[0]).omega)); if (isDecomposable(d)) rank2++;
                    for (int k = 0; k < 5; k++) { RationalComplex[] r = Qi.zeros(nv); for (int s = 0; s < 10; s++) { RationalComplex w = (RationalComplex) Session84Base.w22(d, Qi.unit(10, s))[k]; r[10 * e[1] + s] = r[10 * e[1] + s].add(w); r[10 * e[0] + s] = r[10 * e[0] + s].subtract(w); } rows.add(r); } }
                int def = nv - Qi.rank(rows.toArray(new RationalComplex[0][]));
                List<RationalComplex[]> triv = new ArrayList<>(); for (int s = 0; s < 10; s++) { RationalComplex[] r = Qi.zeros(nv); for (int x = 0; x < n; x++) r[10 * x + s] = Qi.ONE; triv.add(r); }
                for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { RationalComplex[] r = Qi.zeros(nv); for (int x = 0; x < n; x++) { RationalComplex[] w = glAct(i, j, vec(c.V.get(x).omega)); for (int s = 0; s < 10; s++) r[10 * x + s] = w[s]; } triv.add(r); }
                int tr = Qi.rank(Qi.columns(triv, nv)); t.row(5611, ci, n, c.edges.size(), def, tr, def - tr, rank2); }
            t.row(15611, 0, 0); return t.matrix(); }); }
    static RationalComplex[] vec(RationalComplex[][] om) { RationalComplex[] o = Qi.zeros(10); for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) o[Session82Rho.IDX[i][j]] = om[i][j]; return o; }
    static boolean isDecomposable(RationalComplex[] u) { for (Object x : Session84Base.w22(u, u)) if (!Qi.isZero((RationalComplex) x)) return false; return true; }
    /** E_ij acting on Lambda^2 C^5 as a derivation. */
    static RationalComplex[] glAct(int i, int j, RationalComplex[] u) { RationalComplex[] o = Qi.zeros(10); for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { RationalComplex c = u[Session82Rho.IDX[a][b]]; if (Qi.isZero(c)) continue;
            if (a == j) addPair(o, i, b, c); if (b == j) addPair(o, a, i, c); } return o; }
    static void addPair(RationalComplex[] o, int x, int y, RationalComplex c) { if (x == y) return; if (x < y) o[Session82Rho.IDX[x][y]] = o[Session82Rho.IDX[x][y]].add(c); else o[Session82Rho.IDX[y][x]] = o[Session82Rho.IDX[y][x]].subtract(c); }

    // ================================================================== gauge-terminal-85 (T5614-T5616)
    /** [5614, X_GAUGE code (1 NO_GO_SCOPED[U85-CX] connection, 2 BLOCKED)], [5615, algebraic part of X_TENSOR derived (iso-carrier-85), Lorentz factor BLOCKED 1], [5616, #edges, #edges whose transported label is proportional to the target]. [] */
    public static RationalMatrix gaugeTerminal85(RationalVector v) { int[] a = ints(v, "gauge-terminal-85 needs []"); noArg(a, "gauge-terminal-85");
        return Session77Base.cached("s85gterm", () -> { Session69Certificates.Table t = table(); RationalMatrix h = holonomy85(new RationalVector()); long nontriv = 0; for (int i = 0; i < h.rows(); i++) if (h.get(i, 0).equals(R(5607))) nontriv += h.get(i, 3).numerator().longValue();
            t.row(5614, nontriv > 0 ? 1 : 2, nontriv); t.row(5615, 1, 1); long edges = 0, prop = 0; RationalMatrix b = bundle85(new RationalVector()); for (int i = 0; i < b.rows(); i++) if (b.get(i, 0).equals(R(15606))) { edges++; if (b.get(i, 6).equals(Rational.ONE) || b.get(i, 7).equals(Rational.ONE)) prop++; }
            t.row(5616, edges, prop); return t.matrix(); }); }
}
