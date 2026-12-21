package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;

import java.util.*;
import java.util.function.BiFunction;

/**
 * Session 99 (T8041-T8044): MathTool pipeline runner for SST-99. Executes the upstream chain through the registered CCDRFinitePath operations in one run (bound by
 * {@code CCDRFinitePathSession99Operations.register}; no builder is called here) and records run id, input hash, result hash and upstream hashes (prerequisites from the S99 typed graph).
 * Typed chains (op ids joined by ">") feed one operation's typed output into the next. Orchestration only: this class holds the standard input vectors, never domain mathematics.
 */
public final class Session99Pipeline {
    private Session99Pipeline() {}
    private static volatile BiFunction<String, RationalVector, Object> RUN;
    public static synchronized void bind(BiFunction<String, RationalVector, Object> run) { if (RUN == null) RUN = run; }
    static Object run(String op, RationalVector v) { BiFunction<String, RationalVector, Object> f = RUN; if (f == null) throw MathFailure.undefined("SST-99 inputs are produced only through the registered CCDRFinitePath operations; no MathTool is bound (construct ConcreteMathematics)"); return f.apply(op, v); }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static RationalVector cat(RationalVector... xs) { List<Rational> o = new ArrayList<>(); for (RationalVector x : xs) for (int i = 0; i < x.dimension(); i++) o.add(x.get(i)); return new RationalVector(o.toArray(new Rational[0])); }
    /** Standard inputs: CCDR I3 (D = 5, L = (1, 2, 3, 5), content 1) and the GR control I1 (D = 5, W1 exponents, a = (1, 2, 3, 5), content = box area 122, no transport). */
    public static RationalVector i3() { return v(2, 5, 1, 2, 3, 5, 1); }
    public static RationalVector i1() { return cat(v(1, 5, 0), vr(r(-1, 2), r(1, 2), r(1, 2), r(1, 2)), v(1, 2, 3, 5, 122, 0)); }
    /** Theorem encoding [D, L, c3, p, a, c1] for (I3, I1). */
    public static RationalVector theoremInput() { return cat(v(5, 1, 2, 3, 5, 1), vr(r(-1, 2), r(1, 2), r(1, 2), r(1, 2)), v(1, 2, 3, 5, 122)); }
    /** Cascade selection SHORTEST_AT_TRIGGER (code 3), timing RETRIGGER_BEFORE_RELAX (code 0). */
    public static final int SELECTION = 3, TIMING = 0;
    static final RationalVector KK = vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO);
    public static List<Map.Entry<String, RationalVector>> steps(boolean fixture) { List<Map.Entry<String, RationalVector>> s = new ArrayList<>();
        s.add(e("fold-event-system", i3())); s.add(e("fold-spatial-fibration", i3())); s.add(e("fold-directional-saturation", i3())); s.add(e("fold-event-theorem", theoremInput()));
        s.add(e("fold-reset-map", i3())); s.add(e("fold-kk-reduce", KK)); s.add(e("fold-retrigger", i1())); s.add(e("fold-cascade-dynamics", cat(v(SELECTION, TIMING, 0), i1())));
        s.add(e("fold-compactification-amount", v())); s.add(e("fold-no-map", vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), r(0, 1), r(1, 1))));
        s.add(e("q-plane-transport", v())); s.add(e("q-overlap-intertwiner", v())); s.add(e("q-cocycle", v())); s.add(e("q-global-descent", v()));
        s.add(e("a3-native-fold-q-selector", cat(theoremInput(), v(SELECTION, TIMING)))); s.add(e("a3-spectral-triple-constructor", cat(theoremInput(), v(SELECTION, TIMING))));
        s.add(e("e8-subsystem-parametrisation", v())); s.add(e("e8-vinberg-closure", v())); s.add(e("e8-graded-chirality", v())); s.add(e("e8-sm-chain", v())); s.add(e("sm-anomaly-derived", v(1, 1)));
        s.add(e("fold-kk-action", i3())); s.add(e("fold-torus-gauge-index", v(5, 1)));
        if (fixture) s.add(e("fold-cascade-recurrence", vr(r(7, 1), r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1), Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ONE, r(3, 1), r(1, 10), r(1, 10), r(1, 10), r(1, 2), r(1, 2), r(1, 2))));
        return s; }
    /** Operations whose typed input is produced by an upstream operation: run as a typed chain from that operation's vector. */
    static final Map<String, String> CHAINS = Collections.singletonMap("a3-spectral-triple-constructor", "a3-native-fold-q-selector>a3-spectral-triple-constructor");
    static Map.Entry<String, RationalVector> e(String op, RationalVector x) { return new AbstractMap.SimpleImmutableEntry<>(op, x); }
    /** One pipeline run: every step through the bound MathTool, with hashes and upstream hashes. ConstrainedEvolutionSystem outputs are checked against the graph but not stored as entries. */
    public static SST99Inputs run(boolean fixture) { String runId = UUID.randomUUID().toString(); Map<String, SST99Inputs.Entry> m = new LinkedHashMap<>(); Map<String, String> hashes = new HashMap<>();
        for (Map.Entry<String, RationalVector> st : steps(fixture)) { String op = st.getKey(); Session99TypedGraph.Node n = Session99TypedGraph.node(op); Object o = Session99TypedGraph.checkOutput(op, run(CHAINS.getOrDefault(op, op), st.getValue()));
            String h; CertifiedResult r = null; if (o instanceof CertifiedResult) { r = (CertifiedResult) o; h = r.resultHash(); } else h = CertifiedResult.sha256(op + "|" + st.getValue());
            List<String> up = new ArrayList<>(); for (String p : n.prerequisites) { String ph = hashes.get(p); if (ph == null) throw MathFailure.invalid("prerequisite " + p + " of " + op + " not run before it"); up.add(p + "=" + ph); }
            if (r != null) m.put(op, new SST99Inputs.Entry(runId, op, CertifiedResult.sha256(st.getValue().toString()), r, up)); hashes.put(op, h); }
        return new SST99Inputs(runId, m, true); }
}
