package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;

import java.util.*;
import algebra.concrete.ConcreteMathematics;

/**
 * Session 100 (T8206): MathTool pipeline runner for SST-100. Executes the upstream chain through the registered CCDRFinitePath operations in one run (bound by
 * {@code CCDRFinitePathSession100Operations.register}; no builder is called here) and records run id, input hash, result hash and upstream hashes (prerequisites from the S100 typed graph).
 * Orchestration only: this class holds standard input vectors,never domain mathematics. Actual certificate and atlas outputs are retained in the typed trace. Legacy certificate entries remain a separate view.
 */
public final class Session100Pipeline {
    private Session100Pipeline() {}
    /** Capability tied to one actual MathTool owner;no first-instance global binding or caller callback. */
    public static final class Executor implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        private final ConcreteMathematics math;
        private Executor(ConcreteMathematics math){this.math=Objects.requireNonNull(math);}
        private Object execute(String op,RationalVector v){Session100TypedGraph.node(op);return math.flow(math.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath."+op).collectAlgebraItems().get(0).getResult();}
    }
    public static Executor executor(ConcreteMathematics math){return new Executor(math);}
    @Deprecated public static SST100Inputs run(boolean fixture){throw MathFailure.undefined("an explicit actual MathTool executor is required;use the registered sst100-inputs operation");}
    @Deprecated public static SST100Inputs runBranch(Branch branch){throw MathFailure.undefined("an explicit actual MathTool executor is required;use the registered sst101 branch operation");}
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
        s.add(e("cascade-direct-vs-burst", v(10, 6)));
        // S101: legacy cascade-history has no complete queue policy/state producers and now rejects.
        // It was never a CertifiedResult or an SST input entry; do not fabricate a history for orchestration.
        s.add(e("p7-local-atlas", v())); s.add(e("q-invariant-plane-variety", v(0))); s.add(e("q-extension", v())); s.add(e("q-fibre-product", v())); s.add(e("q-descent-determined", v())); s.add(e("p7-path-independence", v())); s.add(e("p7-descent", v()));
        s.add(e("a3-selector-theorem", cat(Session99Pipeline.theoremInput(), v(Session99Pipeline.SELECTION, Session99Pipeline.TIMING))));
        s.add(e("e8-kac-scan", v(2, 16, 4000))); s.add(e("e8-graded-constituents", v(0, 0, 0, 0, 0, 1, 0, 0, 0))); s.add(e("e8-graded-anomaly", v(0, 0, 0, 0, 0, 1, 0, 0, 0)));
        s.add(e("fold-kk-action-criterion", v())); s.add(e("fold-fibre-spin-lift", v(1))); s.add(e("fold-burst-index", v(6))); s.add(e("p7-fermionic-realization", v())); s.add(e("p7-lorentz-compatibility", v()));
        if (fixture) s.add(e("fold-first-hit", i1off()));
        if (fixture) s.add(e("fold-cascade-recurrence", vr(r(7, 1), r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1), Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ONE, r(3, 1), r(1, 10), r(1, 10), r(1, 10), r(1, 2), r(1, 2), r(1, 2))));
        return s; }
    static Map.Entry<String, RationalVector> e(String op, RationalVector x) { return new AbstractMap.SimpleImmutableEntry<>(op, x); }
    public enum Branch { COMPACTIFICATION, P7 }
    private static boolean compactificationFamily(String family){return Arrays.asList("occupancy","cascade","reset","event").contains(family);}
    private static void dependencyClosure(String op,Set<String> done,Set<String> active){if(done.contains(op))return;if(!active.add(op))throw MathFailure.invalid("cycle in branch prerequisites: "+op);for(String p:Session100TypedGraph.node(op).prerequisites)dependencyClosure(p,done,active);active.remove(op);done.add(op);}
    /** Existing standard argument templates contain no operation results. Only the chosen closed branch is executed. */
    public static List<Map.Entry<String,RationalVector>> branchSteps(Branch branch){Objects.requireNonNull(branch);List<Map.Entry<String,RationalVector>> standard=steps(false),out=new ArrayList<>();Set<String> closure=new LinkedHashSet<>(),seen=new HashSet<>();for(Map.Entry<String,RationalVector> step:standard){Session100TypedGraph.Node n=Session100TypedGraph.node(step.getKey());if(branch==Branch.P7?n.family.equals("p7"):compactificationFamily(n.family))dependencyClosure(n.id,closure,new HashSet<>());}for(Map.Entry<String,RationalVector> step:standard)if(closure.contains(step.getKey())){Session100TypedGraph.Node n=Session100TypedGraph.node(step.getKey());if(branch==Branch.P7?!n.family.equals("p7"):!compactificationFamily(n.family))throw MathFailure.invalid("uncertified cross-branch prerequisite: "+n.id);if(!seen.containsAll(n.prerequisites))throw MathFailure.invalid("branch prerequisites not ordered before "+n.id);seen.add(n.id);out.add(step);}if(!seen.equals(closure)||out.isEmpty())throw MathFailure.invalid("branch lacks an actual standard producer");return Collections.unmodifiableList(out);}
    /** Partial same-run inputs:read their actual branch statuses;the full ten-arrow gate still rejects missing producers. */
    public static SST100Inputs runBranch(Branch branch,Executor executor){return runSteps(branchSteps(branch),executor);}
    /** One pipeline run: every step through the bound MathTool, with hashes and upstream hashes. */
    public static SST100Inputs run(boolean fixture,Executor executor) { return runSteps(steps(fixture),executor); }
    private static SST100Inputs runSteps(List<Map.Entry<String,RationalVector>> plan,Executor executor) { Objects.requireNonNull(executor);String runId = UUID.randomUUID().toString(); Map<String, SST100Inputs.Entry> m = new LinkedHashMap<>(); Map<String, String> hashes = new HashMap<>();Map<String,SST100Inputs.Trace> trace=new LinkedHashMap<>();
        for (Map.Entry<String, RationalVector> st : plan) { String op = st.getKey(); Session100TypedGraph.Node n = Session100TypedGraph.node(op); Object o = Session100TypedGraph.checkOutput(op, executor.execute(op, st.getValue()));
            String h=SST100Inputs.Trace.digest(o);CertifiedResult r=o instanceof CertifiedResult?(CertifiedResult)o:null;
            List<String> up = new ArrayList<>(); for (String p : n.prerequisites) { String ph = hashes.get(p); if (ph == null) throw MathFailure.invalid("prerequisite " + p + " of " + op + " not run before it"); up.add(p + "=" + ph); }
            SST100Inputs.Trace actual=new SST100Inputs.Trace(runId,op,st.getValue(),o,up);if(!actual.valid())throw MathFailure.invalid("invalid actual pipeline producer "+op);trace.put(op,actual);
            if (r != null) m.put(op, new SST100Inputs.Entry(runId, op, CertifiedResult.sha256(st.getValue().toString()), r, up)); hashes.put(op, h); }
        return new SST100Inputs(runId, m, true,trace); }
}
