package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;

import java.util.*;
import java.util.function.BiFunction;

/**
 * Session 100 (T8206): MathTool pipeline runner for SST-100. Executes the upstream chain through the registered CCDRFinitePath operations in one run (bound by
 * {@code CCDRFinitePathSession100Operations.register}; no builder is called here) and records run id, input hash, result hash and upstream hashes (prerequisites from the S100 typed graph).
 * Orchestration only: this class holds the standard input vectors, never domain mathematics. Non-certified outputs (CascadeHistory, LocalCarrierAtlas) are type-checked and hashed but
 * not stored as entries.
 */
public final class Session100Pipeline {
    private Session100Pipeline() {}
    private static volatile BiFunction<String, RationalVector, Object> RUN;
    public static synchronized void bind(BiFunction<String, RationalVector, Object> run) { if (RUN == null) RUN = run; }
    static Object run(String op, RationalVector v) { BiFunction<String, RationalVector, Object> f = RUN; if (f == null) throw MathFailure.undefined("SST-100 inputs are produced only through the registered CCDRFinitePath operations; no MathTool is bound (construct ConcreteMathematics)"); return f.apply(op, v); }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static RationalVector cat(RationalVector... xs) { List<Rational> o = new ArrayList<>(); for (RationalVector x : xs) for (int i = 0; i < x.dimension(); i++) o.add(x.get(i)); return new RationalVector(o.toArray(new Rational[0])); }
    /** Standard inputs: the I3 box (1, 2, 3, 5) as a uniform content model (kernel UNIFORM_PIECE_MOMENT), the S99 systems I3 / I1 and the burst box (1, 2, 3, 5, 7, 11, 13) with endpoint 4. */
    public static RationalVector box() { return v(4, 1, 2, 3, 5); }
    public static RationalVector model() { return v(4, 0, 1, 2, 3, 5, 0); }
    public static RationalVector burstBox() { return v(7, 1, 2, 3, 5, 7, 11, 13); }
    public static final int ENDPOINT = 4;
    /** GR control I1 with content 61 (off the trigger surface; FIXTURE content): first-hit comparator, fixture runs only. */
    public static RationalVector i1off() { return cat(v(1, 5, 0), vr(r(-1, 2), r(1, 2), r(1, 2), r(1, 2)), v(1, 2, 3, 5, 61, 0)); }
    public static List<Map.Entry<String, RationalVector>> steps(boolean fixture) { List<Map.Entry<String, RationalVector>> s = new ArrayList<>();
        s.add(e("fold-occupancy-tensor-v2", model())); s.add(e("fold-selection-subspace", model())); s.add(e("fold-source-frame-selection", cat(model(), v(0)))); s.add(e("fold-selection-codimension", v(2, 6)));
        s.add(e("fold-selection-rules", cat(v(0), model()))); s.add(e("fold-hard-core-test", model())); s.add(e("fold-compactification-amount-v2", v(5, 11, ENDPOINT))); s.add(e("fold-product-region", cat(box(), v(0))));
        s.add(e("fold-metric-reset", cat(model(), v(0)))); s.add(e("fold-trigger-reached", Session99Pipeline.i3()));
        s.add(e("cascade-capacity-ratio", cat(box(), v(0, 0)))); s.add(e("cascade-timing-branch", cat(box(), v(0)))); s.add(e("cascade-burst", cat(burstBox(), v(ENDPOINT, 0)))); s.add(e("cascade-endpoint", cat(burstBox(), v(ENDPOINT))));
        s.add(e("cascade-direct-vs-burst", v(10, 6))); s.add(e("cascade-history", cat(burstBox(), v(ENDPOINT))));
        s.add(e("p7-local-atlas", v())); s.add(e("q-invariant-plane-variety", v(0))); s.add(e("q-extension", v())); s.add(e("q-fibre-product", v())); s.add(e("q-descent-determined", v())); s.add(e("p7-path-independence", v())); s.add(e("p7-descent", v()));
        s.add(e("a3-selector-theorem", cat(Session99Pipeline.theoremInput(), v(Session99Pipeline.SELECTION, Session99Pipeline.TIMING))));
        s.add(e("e8-kac-scan", v(2, 16, 4000))); s.add(e("e8-graded-constituents", v(0, 0, 0, 0, 0, 1, 0, 0, 0))); s.add(e("e8-graded-anomaly", v(0, 0, 0, 0, 0, 1, 0, 0, 0)));
        s.add(e("fold-kk-action-criterion", v())); s.add(e("fold-fibre-spin-lift", v(1))); s.add(e("fold-burst-index", v(6))); s.add(e("p7-fermionic-realization", v())); s.add(e("p7-lorentz-compatibility", v()));
        if (fixture) s.add(e("fold-first-hit", i1off()));
        if (fixture) s.add(e("fold-cascade-recurrence", vr(r(7, 1), r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1), Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ONE, r(3, 1), r(1, 10), r(1, 10), r(1, 10), r(1, 2), r(1, 2), r(1, 2))));
        return s; }
    static Map.Entry<String, RationalVector> e(String op, RationalVector x) { return new AbstractMap.SimpleImmutableEntry<>(op, x); }
    /** One pipeline run: every step through the bound MathTool, with hashes and upstream hashes. */
    public static SST100Inputs run(boolean fixture) { String runId = UUID.randomUUID().toString(); Map<String, SST100Inputs.Entry> m = new LinkedHashMap<>(); Map<String, String> hashes = new HashMap<>();
        for (Map.Entry<String, RationalVector> st : steps(fixture)) { String op = st.getKey(); Session100TypedGraph.Node n = Session100TypedGraph.node(op); Object o = Session100TypedGraph.checkOutput(op, run(op, st.getValue()));
            String h; CertifiedResult r = null; if (o instanceof CertifiedResult) { r = (CertifiedResult) o; h = r.resultHash(); } else h = CertifiedResult.sha256(op + "|" + st.getValue() + "|" + o);
            List<String> up = new ArrayList<>(); for (String p : n.prerequisites) { String ph = hashes.get(p); if (ph == null) throw MathFailure.invalid("prerequisite " + p + " of " + op + " not run before it"); up.add(p + "=" + ph); }
            if (r != null) m.put(op, new SST100Inputs.Entry(runId, op, CertifiedResult.sha256(st.getValue().toString()), r, up)); hashes.put(op, h); }
        return new SST100Inputs(runId, m, true); }
}
