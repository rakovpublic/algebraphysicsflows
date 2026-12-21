package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;

import java.util.*;

/**
 * Session 100 (T8207-T8211): SST-100 arrows from typed, same-run, hash-consistent pipeline inputs. Verdict orchestration only: each arrow reads the status/provenance of one typed result.
 * STRICT closes only NATIVE/DERIVED closing statuses; SPLIT_ALL additionally accepts SOURCE_CONDITIONAL closing statuses; FIXTURE admits fixture inputs but a fixture input never closes an
 * arrow. Comparator results never close; fixture, manually assembled, stale-run, hash-mismatched and missing-producer inputs are rejected; the A3 selector theorem's descent evidence hash
 * must equal the run's own p7-descent result hash.
 */
public final class Session100Integration {
    private Session100Integration() {}
    /** arrow label, producing op, closing status prefix. */
    static final String[][] ARROWS = {
        {"event (first hit of the trigger surface on I3)", "fold-trigger-reached", "FIRST_HIT["},
        {"selection (E_min native)", "fold-selection-subspace", "E_MIN_NATIVE"},
        {"mode->fold (native reset)", "fold-metric-reset", "RESET_MAP_NATIVE"},
        {"fold->capacity drop (CD1)", "cascade-capacity-ratio", "CAPACITY_RATIO"},
        {"capacity->cascade (burst)", "cascade-burst", "BURST_DERIVED"},
        {"fold->Q (P7 descent)", "p7-descent", "Q_DESCENT_UNIQUE"},
        {"Q->A3 (selector theorem)", "a3-selector-theorem", "A3_SELECTED"},
        {"A3->finite (fermionic realisation)", "p7-fermionic-realization", "FERMIONIC_REALIZATION_DERIVED"},
        {"finite->SM objects (E8 Kac, native-induced)", "e8-kac-scan", "E8_SM_NATIVE_INDUCED"},
        {"index / chirality (KK action criterion)", "fold-kk-action-criterion", "CRITERION_MET"}};
    /** Producers every SST-100 run must contain (arrow producers plus the selector's upstream). */
    public static List<String> requiredProducers() { List<String> o = new ArrayList<>(); for (String[] a : ARROWS) o.add(a[1]); return o; }
    static boolean comparator(DerivationProvenance p) { return p == DerivationProvenance.EXTERNAL_COMPARATOR || p.name().equals("EXTERNAL_THEOREM"); }
    static boolean ok(DerivationProvenance p, SST100Result.Mode m) { return p.strict() || (m == SST100Result.Mode.SPLIT_ALL && p == DerivationProvenance.SOURCE_CONDITIONAL); }
    public static SST100Result arrows(SST100Inputs in, SST100Result.Mode mode) {
        if (!SST100Inputs.isValid(in)) throw MathFailure.invalid("SST-100 needs pipeline inputs");
        if (!in.pipelineBuilt) throw MathFailure.invalid("SST-100 rejects manually assembled inputs (T8041)");
        if (!in.sameRun()) throw MathFailure.invalid("SST-100 rejects stale-run inputs (run ids differ)");
        if (!in.hashConsistent()) throw MathFailure.invalid("SST-100 rejects hash-mismatched inputs");
        for (String p : requiredProducers()) if (!in.entries().containsKey(p)) throw MathFailure.invalid("SST-100 rejects inputs without a producing operation for " + p);
        if (mode != SST100Result.Mode.FIXTURE && in.containsFixture()) throw MathFailure.invalid("SST-100 " + mode + " rejects FIXTURE inputs (use sst100-fixture-gate)");
        selectorUpstream(in);
        List<String> a = new ArrayList<>(), ops = new ArrayList<>(), s = new ArrayList<>(); boolean[] c = new boolean[ARROWS.length], fx = new boolean[ARROWS.length];
        for (int i = 0; i < ARROWS.length; i++) { CertifiedResult r = in.result(ARROWS[i][1]); a.add(ARROWS[i][0]); ops.add(ARROWS[i][1]); fx[i] = r.provenance() == DerivationProvenance.FIXTURE;
            boolean cmp = comparator(r.provenance()); c[i] = !fx[i] && !cmp && r.valid() && r.status().startsWith(ARROWS[i][2]) && ok(r.provenance(), mode);
            s.add((cmp && mode == SST100Result.Mode.STRICT ? "COMPARATOR_REJECTED_IN_STRICT " : "") + r.provenance() + " " + r.status()); }
        int closed = 0; for (boolean b : c) if (b) closed++;
        boolean origin = c[5] && c[6] && c[8]; String common = origin ? "COMMON_ORIGIN_DERIVED" : "COMMON_ORIGIN_NOT_DERIVED[fold->Q " + c[5] + ", Q->A3 " + c[6] + ", E8 native-induced " + c[8] + "]";
        String terminal = closed == c.length ? "SM_DERIVED" : mode == SST100Result.Mode.FIXTURE ? "FIXTURE_ONLY[no verdict]" : "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]";
        String st = "SST100_" + mode + "[" + closed + "/" + c.length + " arrows closed; terminal " + terminal + "; " + common + "; AD-97 NOT YET; AD-85 pending]";
        return new SST100Result(st, mode, a, ops, s, c, fx, terminal, common, in); }
    /** The A3 selector theorem's descent candidate evidence hash must equal this run's p7-descent result hash. */
    static void selectorUpstream(SST100Inputs in) { CertifiedResult a3 = in.result("a3-selector-theorem"); java.util.List<java.util.Map<String, Object>> cs = a3.list("candidates"); String want = in.need("p7-descent").resultHash; boolean found = false;
        for (java.util.Map<String, Object> c : cs) if (String.valueOf(c.get("candidate")).startsWith("global Q descent")) { found = true; if (!want.equals(c.get("evidence_hash"))) throw MathFailure.invalid("SST-100 rejects an A3 theorem computed from a different descent result"); }
        if (!found) throw MathFailure.invalid("A3 theorem without a descent candidate"); }
    /** Gate: the certificate is admissible (valid, non-fixture mode) and a separate recomputation from the same inputs reproduces it. */
    public static boolean gate(SST100Result r) { if (!SST100Result.isValid(r) || r.mode == SST100Result.Mode.FIXTURE || r.inputs == null) return false; SST100Inputs in = r.inputs; if (!r.inputsHash.equals(in.hash())) return false; SST100Result again = arrows(in, r.mode); return again.terminal.equals(r.terminal) && Arrays.equals(again.closed, r.closed); }
}
