package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;

import java.util.*;
import java.util.function.BiFunction;

/**
 * Session 98 (T7872): MathTool pipeline runner. Executes the SST-98 upstream chain through the registered CCDRFinitePath operations in one run (the runner is bound by
 * {@code CCDRFinitePathSession98Operations.register} to the MathTool flow; no direct builder calls in the gate path) and records run id, input hash, result hash and upstream hashes
 * (prerequisites from the S98 typed graph). Orchestration only.
 */
public final class Session98Pipeline {
    private Session98Pipeline() {}
    private static volatile BiFunction<String, RationalVector, Object> RUN;
    public static synchronized void bind(BiFunction<String, RationalVector, Object> run) { if (RUN == null) RUN = run; }
    static Object run(String op, RationalVector v) { BiFunction<String, RationalVector, Object> f = RUN; if (f == null) throw MathFailure.undefined("SST-98 inputs are produced only through the registered CCDRFinitePath operations; no MathTool is bound (construct ConcreteMathematics)"); return f.apply(op, v); }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector v0() { return new RationalVector(); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    /** The standard SST-98 upstream steps (op id, input vector). The fixture variant replaces the symbolic cascade by the FIXTURE cascade. */
    public static List<Map.Entry<String, RationalVector>> steps(boolean fixture) { List<Map.Entry<String, RationalVector>> s = new ArrayList<>();
        s.add(e("fold-rank-theorem", v(3))); s.add(e("fold-bifurcation-adm", v0())); s.add(e("fold-bifurcation-cluster", v(3)));
        s.add(e("fold-bifurcation-occupancy", vr(Rational.ONE, r(3, 1), r(1, 1), r(2, 1), r(3, 1), r(1, 1), r(-5, 1), r(-6, 1), Rational.ZERO, Rational.ONE)));
        s.add(e("fold-kk-reduce", vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO))); s.add(e("fold-index-family", vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO))); s.add(e("fold-nu-bridge", v(4, 0)));
        s.add(e("fold-cascade-recurrence", fixture ? vr(r(7, 1), r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1), Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ONE, r(3, 1), r(1, 10), r(1, 10), r(1, 10), r(1, 2), r(1, 2), r(1, 2))
                : v(7, 1, 2, 3, 5, 7, 11, 4, 1, 0, 0, 0)));
        s.add(e("q-shared-vertex-morphism", v0())); s.add(e("q-groupoid-holonomy", v0())); s.add(e("q-extension-uniqueness", v0()));
        s.add(e("a3-star71-analysis", v0())); s.add(e("a3-native-selector", v0())); s.add(e("a3-finite-map", v0()));
        s.add(e("sm-deformation-comparator", v(4))); s.add(e("sm-deformation-native", v0()));
        s.add(e("e8-carrier-subalgebra", v(2))); s.add(e("e8-carrier-branching", v(2))); s.add(e("e8-g0-conjugacy", v(4000))); s.add(e("e8-sm-chain", v0()));
        s.add(e("fold-index-free-quotient", v0())); s.add(e("fold-index-boundary", v0())); s.add(e("sm-anomaly-derived", v(2))); return s; }
    /** Session 99 (E24): operations whose typed input is produced by an upstream operation run as a typed chain from that operation's vector. */
    static final Map<String, String> CHAINS = Collections.singletonMap("fold-index-family", "fold-kk-reduce>fold-index-family");
    static Map.Entry<String, RationalVector> e(String op, RationalVector x) { return new AbstractMap.SimpleImmutableEntry<>(op, x); }
    /** One pipeline run: every step through the bound MathTool, with hashes and upstream hashes. */
    public static SST98Inputs run(boolean fixture) { String runId = UUID.randomUUID().toString(); Map<String, SST98Inputs.Entry> m = new LinkedHashMap<>(); Map<String, String> hashes = new HashMap<>();
        for (Map.Entry<String, RationalVector> st : steps(fixture)) { String op = st.getKey(); Session98TypedGraph.Node n = Session98TypedGraph.node(op); Object o = run(CHAINS.getOrDefault(op, op), st.getValue());
            if (!(o instanceof CertifiedResult)) throw MathFailure.invalid(op + " did not produce a typed CertifiedResult"); CertifiedResult r = Session98TypedGraph.checkOutput(op, (CertifiedResult) o);
            List<String> up = new ArrayList<>(); for (String p : n.prerequisites) { String h = hashes.get(p); if (h == null) throw MathFailure.invalid("prerequisite " + p + " of " + op + " not run before it"); up.add(p + "=" + h); }
            m.put(op, new SST98Inputs.Entry(runId, op, CertifiedResult.sha256(st.getValue().toString()), r, up)); hashes.put(op, r.resultHash()); }
        return new SST98Inputs(runId, m, true); }
}
