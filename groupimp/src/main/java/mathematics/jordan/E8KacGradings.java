package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.S100Results.KacGradingResult;

import java.util.*;

/**
 * Session 100 Block F (T8168-T8185, Rule 195 / E8 lock): finite-order inner gradings of E8 by Kac coordinates. Bourbaki numbering (chain 1-3-4-5-6-7-8, node 2 on node 4, affine node 0
 * on node 8); marks a = (1; 2, 3, 4, 6, 5, 4, 3, 2). The Kac coordinates of order m are the s in N^9 with s_0 + sum a_i s_i = m (gcd(s) = 1 for an automorphism of exact order m; the
 * extended E8 diagram has no symmetries, so these classify conjugacy classes). The degree of a positive root sum c_i alpha_i is sum c_i s_i mod m. g_0 = Cartan + degree-0 roots; its
 * simple roots are the indecomposable elements of Delta_0 cap Phi+, its type is read from their Dynkin graph and cross-checked against the extended diagram with the nodes s_i > 0
 * removed. g_1 is decomposed by highest weights (beta in g_1 with beta + pi not a root for every simple pi of g_0) and the Weyl dimension formula; the sum of the dimensions equals
 * the number of degree-1 roots. Self-conjugacy compares the Dynkin-label multisets of g_1 and g_{m-1} (= g_1^*); the cubic anomaly tensor T(u,v,w) = sum over g_1 weights of
 * (beta,u)(beta,v)(beta,w) is restricted to the factor and center subspaces of the Cartan, with the linear (mixed gravitational) term on the center.
 * Every grading here is a SCAN entry: no native datum induces Kac coordinates (NATIVE-INDUCED count 0); multiplicities are never read as a family number.
 */
public final class E8KacGradings {
    private E8KacGradings() {}
    public static final int[] MARKS = {2, 3, 4, 6, 5, 4, 3, 2};
    static final int[][] EDGES = {{1, 3}, {3, 4}, {2, 4}, {4, 5}, {5, 6}, {6, 7}, {7, 8}, {0, 8}};
    static final int[][] A = new int[8][8]; static final List<int[]> POS; static final Set<String> ROOTSET = new HashSet<>();
    static { for (int i = 0; i < 8; i++) A[i][i] = 2; for (int[] e : EDGES) if (e[0] > 0) { A[e[0] - 1][e[1] - 1] = -1; A[e[1] - 1][e[0] - 1] = -1; }
        POS = ExceptionalLieData.positiveRoots(A); for (int[] r : POS) { ROOTSET.add(Arrays.toString(r)); ROOTSET.add(Arrays.toString(neg(r))); } }
    static int[] neg(int[] r) { int[] o = new int[r.length]; for (int i = 0; i < r.length; i++) o[i] = -r[i]; return o; }
    static int[] add(int[] a, int[] b) { int[] o = new int[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i] + b[i]; return o; }
    static boolean isRoot(int[] r) { return ROOTSET.contains(Arrays.toString(r)); }
    static int ip(int[] x, int[] y) { int s = 0; for (int i = 0; i < 8; i++) if (x[i] != 0) for (int j = 0; j < 8; j++) s += x[i] * A[i][j] * y[j]; return s; }
    static int[] ell(int[] c) { int[] l = new int[8]; for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) l[i] += c[j] * A[j][i]; return l; }
    public static boolean highestRootCheck() { int[] h = POS.get(POS.size() - 1); return POS.size() == 120 && Arrays.equals(h, MARKS); }

    /** All Kac coordinates (s_0, ..., s_8) with s_0 + sum a_i s_i = m. */
    public static List<int[]> coordinates(int m) { if (m < 1 || m > 40) throw MathFailure.invalid("1 <= m <= 40"); List<int[]> out = new ArrayList<>(); rec(m, 0, new int[9], out); return out; }
    static void rec(int rem, int i, int[] s, List<int[]> out) { if (i == 8) { s[0] = rem; out.add(s.clone()); return; } for (int k = 0; k * MARKS[i] <= rem; k++) { s[i + 1] = k; rec(rem - k * MARKS[i], i + 1, s, out); } s[i + 1] = 0; }
    public static int order(int[] s) { int m = s[0]; for (int i = 0; i < 8; i++) m += MARKS[i] * s[i + 1]; return m; }
    static int gcd(int a, int b) { return b == 0 ? Math.abs(a) : gcd(b, a % b); }
    public static boolean primitive(int[] s) { int g = 0; for (int x : s) g = gcd(g, x); return g == 1; }

    /** Analysed grading. */
    public static final class Grading { public int[] s; public int m; public boolean primitive; public List<int[]> d0 = new ArrayList<>(), pi0 = new ArrayList<>(), g1 = new ArrayList<>(), gm1 = new ArrayList<>();
        public String type, typeAffine; public int center, dimG0; public List<Map<String, Object>> constituents = new ArrayList<>(); public long sumDims; public boolean ssSelfConjugate, fullTorusSelfConjugate;
        public boolean factorCubicZero, mixedZero, centerCubicZero, gravZero; public List<String> labelsG1 = new ArrayList<>(), labelsGm1 = new ArrayList<>(); }
    static final Map<String, Grading> CACHE = new HashMap<>();

    public static synchronized Grading analyse(int[] s0) { if (s0 == null || s0.length != 9) throw MathFailure.invalid("9 Kac coordinates"); for (int x : s0) if (x < 0) throw MathFailure.invalid("Kac coordinates are nonnegative");
        String key = Arrays.toString(s0); Grading c = CACHE.get(key); if (c != null) return c; Grading g = new Grading(); g.s = s0.clone(); g.m = order(s0); if (g.m < 2) throw MathFailure.invalid("order >= 2"); g.primitive = primitive(s0); int m = g.m;
        for (int[] r : POS) { int d = 0; for (int i = 0; i < 8; i++) d += r[i] * s0[i + 1]; int dm = ((d % m) + m) % m; if (dm == 0) g.d0.add(r); if (dm == 1) g.g1.add(r); if (((-d % m) + m) % m == 1) g.g1.add(neg(r)); }
        for (int[] b : g.g1) g.gm1.add(neg(b)); // g_{m-1} = -g_1 as weight sets
        Set<String> d0 = new HashSet<>(); for (int[] r : g.d0) d0.add(Arrays.toString(r));
        for (int[] r : g.d0) { boolean dec = false; for (int[] p : g.d0) { if (p == r) continue; int[] q = new int[8]; boolean ok = true; for (int i = 0; i < 8; i++) { q[i] = r[i] - p[i]; } if (d0.contains(Arrays.toString(q))) { dec = true; break; } } if (!dec) g.pi0.add(r); }
        g.center = 8 - g.pi0.size(); g.dimG0 = 8 + 2 * g.d0.size(); g.type = typeOf(g.pi0); g.typeAffine = affineType(s0);
        // constituents
        int[] twoRho = new int[8]; for (int[] r : g.d0) for (int i = 0; i < 8; i++) twoRho[i] += r[i];
        List<String> lab1 = new ArrayList<>(); for (int[] b : g.g1) { boolean hw = true; for (int[] p : g.pi0) if (isRoot(add(b, p))) { hw = false; break; } if (!hw) continue;
            Rational dim = Rational.ONE; for (int[] a : g.d0) { int den = ip(twoRho, a); dim = dim.multiply(Rational.of(2L * ip(b, a) + den, den)); }
            int[] lab = new int[g.pi0.size()]; for (int k = 0; k < lab.length; k++) lab[k] = ip(b, g.pi0.get(k)); Map<String, Object> cm = new LinkedHashMap<>(); cm.put("highest_weight", b.clone()); cm.put("dynkin_labels", lab); cm.put("dimension", dim.toString());
            g.constituents.add(cm); g.sumDims += dim.numerator().longValueExact(); lab1.add(Arrays.toString(lab)); }
        List<String> labm = new ArrayList<>(); for (int[] b : g.gm1) { boolean hw = true; for (int[] p : g.pi0) if (isRoot(add(b, p))) { hw = false; break; } if (!hw) continue; int[] lab = new int[g.pi0.size()]; for (int k = 0; k < lab.length; k++) lab[k] = ip(b, g.pi0.get(k)); labm.add(Arrays.toString(lab)); }
        Collections.sort(lab1); Collections.sort(labm); g.labelsG1 = lab1; g.labelsGm1 = labm; g.ssSelfConjugate = lab1.equals(labm); g.fullTorusSelfConjugate = m == 2;
        anomaly(g); CACHE.put(key, g); return g; }

    static void anomaly(Grading g) { long[][][] T = new long[8][8][8]; long[] L = new long[8];
        for (int[] b : g.g1) { int[] l = ell(b); for (int i = 0; i < 8; i++) { L[i] += l[i]; if (l[i] == 0) continue; for (int j = 0; j < 8; j++) { if (l[j] == 0) continue; for (int k = 0; k < 8; k++) T[i][j][k] += (long) l[i] * l[j] * l[k]; } } }
        // subspaces: factor bases (simple roots grouped by connected component), center basis (kernel of (pi, .))
        List<List<int[]>> factors = components(g.pi0); Rational[][] M = new Rational[Math.max(1, g.pi0.size())][8]; if (g.pi0.isEmpty()) Arrays.fill(M[0], Rational.ZERO);
        for (int k = 0; k < g.pi0.size(); k++) { int[] l = ell(g.pi0.get(k)); for (int i = 0; i < 8; i++) M[k][i] = Rational.of(l[i]); }
        List<Rational[]> Z = SymmetricTensorSelection.kernel(M);
        boolean fz = true; for (List<int[]> f : factors) for (int[] a : f) for (int[] b : f) for (int[] c : f) if (T3(T, q(a), q(b), q(c)).signum() != 0) fz = false;
        boolean mz = true; for (List<int[]> f : factors) for (int[] a : f) for (int[] b : f) for (Rational[] z : Z) if (T3(T, q(a), q(b), z).signum() != 0) mz = false;
        boolean cz = true; for (Rational[] a : Z) for (Rational[] b : Z) for (Rational[] c : Z) if (T3(T, a, b, c).signum() != 0) cz = false;
        boolean gz = true; for (Rational[] z : Z) { Rational s = Rational.ZERO; for (int i = 0; i < 8; i++) s = s.add(Rational.of(L[i]).multiply(z[i])); if (s.signum() != 0) gz = false; }
        g.factorCubicZero = fz; g.mixedZero = mz; g.centerCubicZero = cz; g.gravZero = gz; }
    static Rational[] q(int[] a) { Rational[] o = new Rational[8]; for (int i = 0; i < 8; i++) o[i] = Rational.of(a[i]); return o; }
    static Rational T3(long[][][] T, Rational[] a, Rational[] b, Rational[] c) { Rational s = Rational.ZERO; for (int i = 0; i < 8; i++) if (a[i].signum() != 0) for (int j = 0; j < 8; j++) if (b[j].signum() != 0) for (int k = 0; k < 8; k++) if (c[k].signum() != 0 && T[i][j][k] != 0) s = s.add(a[i].multiply(b[j]).multiply(c[k]).multiply(Rational.of(T[i][j][k]))); return s; }
    static List<List<int[]>> components(List<int[]> pi) { int n = pi.size(); int[] comp = new int[n]; Arrays.fill(comp, -1); List<List<int[]>> out = new ArrayList<>();
        for (int s = 0; s < n; s++) { if (comp[s] >= 0) continue; List<int[]> c = new ArrayList<>(); Deque<Integer> dq = new ArrayDeque<>(); dq.add(s); comp[s] = out.size(); while (!dq.isEmpty()) { int x = dq.poll(); c.add(pi.get(x)); for (int y = 0; y < n; y++) if (comp[y] < 0 && ip(pi.get(x), pi.get(y)) != 0) { comp[y] = out.size(); dq.add(y); } } out.add(c); } return out; }
    static String typeOf(List<int[]> pi) { List<String> t = new ArrayList<>(); for (List<int[]> c : components(pi)) { int n = c.size(); int[][] adj = new int[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (i != j && ip(c.get(i), c.get(j)) != 0) adj[i][j] = 1; t.add(shape(adj)); } Collections.sort(t); return t.isEmpty() ? "0" : String.join("+", t); }
    static String affineType(int[] s) { List<Integer> nodes = new ArrayList<>(); for (int i = 0; i < 9; i++) if (s[i] == 0) nodes.add(i); int n = nodes.size(); int[][] adj = new int[n][n];
        for (int[] e : EDGES) { int a = nodes.indexOf(e[0]), b = nodes.indexOf(e[1]); if (a >= 0 && b >= 0) { adj[a][b] = 1; adj[b][a] = 1; } }
        boolean[] seen = new boolean[n]; List<String> t = new ArrayList<>(); for (int s0 = 0; s0 < n; s0++) { if (seen[s0]) continue; List<Integer> c = new ArrayList<>(); Deque<Integer> dq = new ArrayDeque<>(); dq.add(s0); seen[s0] = true; while (!dq.isEmpty()) { int x = dq.poll(); c.add(x); for (int y = 0; y < n; y++) if (adj[x][y] == 1 && !seen[y]) { seen[y] = true; dq.add(y); } }
            int k = c.size(); int[][] a2 = new int[k][k]; for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) a2[i][j] = adj[c.get(i)][c.get(j)]; t.add(shape(a2)); }
        Collections.sort(t); return t.isEmpty() ? "0" : String.join("+", t); }
    /** Simply-laced Dynkin type of a tree adjacency matrix. */
    static String shape(int[][] adj) { int n = adj.length; int branch = -1; for (int i = 0; i < n; i++) { int d = 0; for (int j = 0; j < n; j++) d += adj[i][j]; if (d >= 3) { if (d > 3 || branch >= 0) return "?"; branch = i; } }
        if (branch < 0) return "A" + n; List<Integer> arms = new ArrayList<>(); for (int j = 0; j < n; j++) if (adj[branch][j] == 1) { int len = 0, prev = branch, cur = j; while (true) { len++; int nx = -1; for (int y = 0; y < n; y++) if (adj[cur][y] == 1 && y != prev) nx = y; if (nx < 0) break; prev = cur; cur = nx; } arms.add(len); }
        Collections.sort(arms); int a = arms.get(0), b = arms.get(1), c = arms.get(2); if (a == 1 && b == 1) return "D" + (c + 3); if (a == 1 && b == 2 && c >= 2 && c <= 4) return "E" + (c + 4); return "?"; }

    static Map<String, Object> record(Grading g) { Map<String, Object> m = new LinkedHashMap<>(); m.put("kac", g.s); m.put("m", g.m); m.put("primitive", g.primitive); m.put("g0_type", g.type); m.put("g0_type_affine", g.typeAffine); m.put("center_rank", g.center); m.put("dim_g0", g.dimG0);
        m.put("dim_g1", g.g1.size()); m.put("constituents", g.constituents.size()); m.put("sum_constituent_dims", g.sumDims); m.put("ss_self_conjugate", g.ssSelfConjugate); m.put("full_torus_self_conjugate", g.fullTorusSelfConjugate);
        m.put("factor_cubic_zero", g.factorCubicZero); m.put("mixed_factor2_center_zero", g.mixedZero); m.put("center_cubic_zero", g.centerCubicZero); m.put("grav_zero", g.gravZero); m.put("label", "SCAN"); return m; }
    static boolean consistent(Grading g) { return g.type.equals(g.typeAffine) && g.sumDims == g.g1.size() && g.dimG0 == 8 + 2 * g.d0.size() && g.center + g.pi0.size() == 8; }
    static CertifiedResult.C base() { return CertifiedResult.c().put("author_decision","AD-229").put("label", "SCAN").put("native_induced", 0).put("multiplicity_read_as_family_number", false).put("e8_to_sm_recompute", "NOT_APPLICABLE[no native-induced grading]")
            .put("native_induction_proved",false).put("native_induction_obligations",mapOf("base_case","MISSING","successor_construction","MISSING","closure","MISSING","CCDR_flow_compatibility","MISSING")).put("general_induction_from_scan",false).put("scan_exhaustive",false); }
    /** Independent weighted-partition count: DP,not the recursive tuple enumerator. */
    public static int coordinateCount(int m){if(m<1||m>40)throw MathFailure.invalid("1<=m<=40");int[] dp=new int[m+1];dp[0]=1;int[] weights={1,2,3,4,6,5,4,3,2};for(int w:weights)for(int t=w;t<=m;t++)dp[t]+=dp[t-w];return dp[m];}
    public static boolean validScanScope(KacGradingResult r){try{
        if(r.provenance()!=DerivationProvenance.CONDITIONAL||!"AD-229".equals(r.s("author_decision"))||!"SCAN".equals(r.s("label"))||r.i("native_induced")!=0||r.z("native_induction_proved")||r.z("general_induction_from_scan")||r.z("multiplicity_read_as_family_number"))return false;
        Map<?,?> proof=(Map<?,?>)r.certificate().get("native_induction_obligations");for(String k:Arrays.asList("base_case","successor_construction","closure","CCDR_flow_compatibility"))if(!"MISSING".equals(proof.get(k)))return false;
        if(!r.has("m_range"))return !r.z("scan_exhaustive");
        int[] range=r.ints("m_range");if(range.length!=2||range[0]<2||range[1]<range[0]||range[1]>24)return false;int raw=0;for(int m=range[0];m<=range[1];m++)raw+=coordinateCount(m);
        boolean exhaustive=!r.z("cap_hit")&&r.i("analysed_raw")==raw&&r.i("inconsistent")==0&&r.z("highest_root_marks");
        return raw==r.i("raw")&&raw==r.i("raw_count_independent_dp")&&r.z("cap_hit")== (raw>r.i("cap"))&&r.i("analysed_raw")==Math.min(raw,r.i("cap"))&&r.z("scan_exhaustive")==exhaustive&&"EXACT_WEIGHTED_COMPOSITIONS_IN_FINITE_ORDER_RANGE_ONLY".equals(r.s("exhaustiveness_scope"));
    }catch(RuntimeException malformed){return false;}}

    static final List<String> Q = Collections.singletonList("Q100-OP19");

    /** T8174-T8175: complete scan over orders mMin..mMax with a raw-count cap. */
    public static KacGradingResult scan(String op, int mMin, int mMax, int cap) { if (mMin < 2 || mMax < mMin || mMax > 24 || cap < 1) throw MathFailure.invalid("2 <= mMin <= mMax <= 24, cap >= 1");
        return Session78Base.memo("s100kac:" + op + ":" + mMin + ":" + mMax + ":" + cap, () -> { int raw = 0; for (int m = mMin; m <= mMax; m++) raw += coordinates(m).size(); boolean hit = raw > cap;
            List<Map<String, Object>> per = new ArrayList<>(); int prim = 0, done = 0, inconsistent = 0, ssSelf = 0, anomalyFree = 0, cubicFree = 0, empty = 0; Map<String, Integer> types = new TreeMap<>(); List<Map<String, Object>> afExamples = new ArrayList<>();
            outer: for (int m = mMin; m <= mMax; m++) { int cm = 0, pm = 0, sm = 0, am = 0, em = 0; for (int[] s : coordinates(m)) { if (done >= cap) break outer; done++; cm++; if (!primitive(s)) continue; pm++; prim++; Grading g = analyse(s); if (!consistent(g)) inconsistent++; types.merge(g.type + (g.center > 0 ? "+u" + g.center : ""), 1, Integer::sum); if (g.g1.isEmpty()) { em++; empty++; continue; }
                    if (g.ssSelfConjugate) { sm++; ssSelf++; } boolean cub = g.factorCubicZero && g.mixedZero && g.centerCubicZero; if (cub) cubicFree++; if (cub && g.gravZero) { am++; anomalyFree++; if (m > 2 && afExamples.size() < 12) afExamples.add(record(g)); } }
                per.add(mapOf("m", m, "kac_coordinates", cm, "primitive", pm, "g1_empty", em, "ss_self_conjugate_g1", sm, "anomaly_free_scan", am)); }
            int dpCount=0;for(int m=mMin;m<=mMax;m++)dpCount+=coordinateCount(m);
            CertifiedResult.C c = base().put("raw_count_independent_dp",dpCount).put("scan_exhaustive",!hit&&done==dpCount&&inconsistent==0&&highestRootCheck()).put("exhaustiveness_scope","EXACT_WEIGHTED_COMPOSITIONS_IN_FINITE_ORDER_RANGE_ONLY").put("m_range", new int[]{mMin, mMax}).put("cap", cap).put("raw", raw).put("analysed_raw", done).put("primitive", prim).put("cap_hit", hit).put("per_order", per).put("inconsistent", inconsistent)
                    .put("g1_empty", empty).put("ss_self_conjugate", ssSelf).put("cubic_anomaly_free", cubicFree).put("anomaly_free", anomalyFree).put("anomaly_free_examples_m_gt_2", afExamples).put("distinct_g0_types", types.size()).put("highest_root_marks", highestRootCheck())
                    .put("note", "anomaly tensors treat g_1 weights as one set of Weyl fermions: a SCAN diagnostic, not a matter assignment");
            String st = (hit ? "SEARCH_INCOMPLETE[cap " + cap + " < raw " + raw + "; " : "KAC_SCAN_COMPLETE[") + "orders " + mMin + ".." + mMax + ": " + raw + " Kac coordinates, " + prim + " primitive classes analysed; " + types.size() + " g0 types; "
                    + empty + " with g1 = 0; among nonempty g1: " + ssSelf + " self-conjugate (semisimple part), " + anomalyFree + " anomaly-free (cubic + mixed gravitational); consistency failures " + inconsistent + "; all SCAN, NATIVE-INDUCED 0]";
            return new KacGradingResult(op, DerivationProvenance.CONDITIONAL, st, Collections.singletonList("SCAN: Kac coordinates enumerated, not induced by native data"), Q, c.map(),
                    CertifiedResult.h().put("type from simple roots = type from extended diagram", inconsistent == 0).put("sum of constituent dimensions = dim g1", inconsistent == 0).map()); }); }
    /** Single grading: graded constituents and anomaly blocks. */
    public static KacGradingResult single(String op, int[] s) { Grading g = analyse(s); CertifiedResult.C c = base().putAll(record(g)).put("cap_hit", false).put("constituent_list", g.constituents).put("labels_g1", g.labelsG1).put("labels_gm1", g.labelsGm1).put("consistent", consistent(g));
        return new KacGradingResult(op, DerivationProvenance.CONDITIONAL, "KAC_GRADING[m = " + g.m + (g.primitive ? "" : " (non-primitive)") + ", g0 = " + g.type + (g.center > 0 ? " + u(1)^" + g.center : "") + ", g1 = " + g.constituents.size() + " constituent(s) of total dim " + g.g1.size()
                + (g.ssSelfConjugate ? ", self-conjugate on the semisimple part" : ", complex") + "; SCAN]", Collections.singletonList("SCAN grading"), Q, c.map(), CertifiedResult.h().put("consistency", consistent(g)).map()); }
    /** Anomaly blocks (LocalBRST anomaly descent on a graded piece). */
    public static KacGradingResult anomalyBlocks(String op, int[] s) { Grading g = analyse(s); CertifiedResult.C c = base().putAll(record(g)).put("cap_hit", false)
            .put("descent", "I_6 = tr F^3 on g_1 -> Chern-Simons I_5 -> consistent anomaly I_4 (Wess-Zumino descent, structural); coefficients = cubic tensor blocks");
        boolean free = g.factorCubicZero && g.mixedZero && g.centerCubicZero && g.gravZero;
        return new KacGradingResult(op, DerivationProvenance.CONDITIONAL, (free ? "ANOMALY_FREE_SCAN" : "ANOMALOUS_SCAN") + "[m = " + g.m + ", g0 = " + g.type + "; factor^3 " + g.factorCubicZero + ", factor^2-center " + g.mixedZero + ", center^3 " + g.centerCubicZero + ", grav " + g.gravZero + "; SCAN]",
                Collections.singletonList("g_1 weights read as one set of Weyl fermions (diagnostic)"), Q, c.map(), CertifiedResult.h().put("exact integer tensor", true).map()); }
    public static KacGradingResult kacCoordinates(String op, int m) { List<int[]> cs = coordinates(m); int p = 0; for (int[] s : cs) if (primitive(s)) p++;
        CertifiedResult.C c = base().put("m", m).put("coordinates", cs).put("raw", cs.size()).put("primitive", p).put("cap_hit", false).put("marks", MARKS);
        return new KacGradingResult(op, DerivationProvenance.CONDITIONAL, "KAC_COORDINATES[m = " + m + ": " + cs.size() + " solutions of s0 + sum a_i s_i = m, " + p + " primitive; SCAN]", Collections.singletonList("enumeration"), Q, c.map(), CertifiedResult.h().put("highest root marks", highestRootCheck()).map()); }
    static Map<String, Object> mapOf(Object... kv) { Map<String, Object> m = new LinkedHashMap<>(); for (int i = 0; i < kv.length; i += 2) m.put((String) kv[i], kv[i + 1]); return m; }
}
