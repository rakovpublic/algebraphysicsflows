package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;

import java.util.*;

/**
 * Session 99 (T8045-T8050): SST-99 arrows from typed, same-run, hash-consistent pipeline inputs. Verdict orchestration only: each arrow reads the status/provenance of one typed result.
 * STRICT closes only NATIVE/DERIVED closing statuses; SPLIT_ALL additionally accepts SOURCE_CONDITIONAL closing statuses; FIXTURE admits fixture inputs but a fixture input never closes an
 * arrow. Comparator (EXTERNAL_COMPARATOR / EXTERNAL_THEOREM) results never close an arrow; in STRICT they are recorded as COMPARATOR_REJECTED_IN_STRICT. Fixture, manually assembled,
 * stale-run, hash-mismatched and missing-producer inputs are rejected; the selector's recorded upstream hashes must equal the run's own event-theorem, cascade and global-Q hashes.
 */
public final class Session99Integration {
    private Session99Integration() {}
    /** arrow label, producing op, closing status prefix. */
    static final String[][] ARROWS = {
        {"event (fold-event theorem E1-E6)", "fold-event-theorem", "FOLD_EVENT_THEOREM_DERIVED"},
        {"mode->fold (native reset map)", "fold-reset-map", "RESET_MAP_NATIVE"},
        {"fold->post-fold carrier (KK)", "fold-kk-reduce", "CARRIER_PRESERVED"},
        {"carrier->re-trigger", "fold-retrigger", "RETRIGGER_DERIVED"},
        {"re-trigger->cascade (dynamics)", "fold-cascade-dynamics", "CASCADE_DYNAMICS_DERIVED"},
        {"fold->Q (global descent)", "q-global-descent", "GLOBAL_Q_DESCENT_DERIVED"},
        {"Q->A3 (native fold/Q selector)", "a3-native-fold-q-selector", "A3_SELECTED"},
        {"A3->finite (spectral-triple constructor)", "a3-spectral-triple-constructor", "SPECTRAL_TRIPLE_CONSTRUCTED"},
        {"finite->SM objects (E8 chain)", "e8-sm-chain", "E8_SM_CHAIN_DERIVED"},
        {"index / chirality (native action)", "fold-kk-action", "EQUIVARIANT_INDEX_CHIRAL_DERIVED"}};
    /** Producers every SST-99 run must contain (arrow producers plus the selector's upstream). */
    public static List<String> requiredProducers() { List<String> o = new ArrayList<>(); for (String[] a : ARROWS) o.add(a[1]); return o; }
    static boolean comparator(DerivationProvenance p) { return p == DerivationProvenance.EXTERNAL_COMPARATOR || p.name().equals("EXTERNAL_THEOREM"); }
    static boolean ok(DerivationProvenance p, SST99Result.Mode m) { return p.strict() || (m == SST99Result.Mode.SPLIT_ALL && p == DerivationProvenance.SOURCE_CONDITIONAL); }
    public static SST99Result arrows(SST99Inputs in, SST99Result.Mode mode) {
        if (!SST99Inputs.isValid(in)) throw MathFailure.invalid("SST-99 needs pipeline inputs");
        if (!in.pipelineBuilt) throw MathFailure.invalid("SST-99 rejects manually assembled inputs (T8041)");
        if (!in.sameRun()) throw MathFailure.invalid("SST-99 rejects stale-run inputs (run ids differ)");
        if (!in.hashConsistent()) throw MathFailure.invalid("SST-99 rejects hash-mismatched inputs");
        for (String p : requiredProducers()) if (!in.entries().containsKey(p)) throw MathFailure.invalid("SST-99 rejects inputs without a producing operation for " + p);
        if (mode != SST99Result.Mode.FIXTURE && in.containsFixture()) throw MathFailure.invalid("SST-99 " + mode + " rejects FIXTURE inputs (use sst99-fixture-gate)");
        selectorUpstream(in);
        List<String> a = new ArrayList<>(), ops = new ArrayList<>(), s = new ArrayList<>(); boolean[] c = new boolean[ARROWS.length], fx = new boolean[ARROWS.length];
        for (int i = 0; i < ARROWS.length; i++) { CertifiedResult r = in.result(ARROWS[i][1]); a.add(ARROWS[i][0]); ops.add(ARROWS[i][1]); fx[i] = r.provenance() == DerivationProvenance.FIXTURE;
            boolean cmp = comparator(r.provenance()); c[i] = !fx[i] && !cmp && r.valid() && r.status().startsWith(ARROWS[i][2]) && ok(r.provenance(), mode);
            s.add((cmp && mode == SST99Result.Mode.STRICT ? "COMPARATOR_REJECTED_IN_STRICT " : "") + r.provenance() + " " + r.status()); }
        int closed = 0; for (boolean b : c) if (b) closed++;
        boolean origin = c[5] && c[6] && c[8]; String common = origin ? "COMMON_ORIGIN_DERIVED" : "COMMON_ORIGIN_NOT_DERIVED[fold->Q " + c[5] + ", Q->A3 " + c[6] + ", E8 chain " + c[8] + "]";
        String terminal = closed == c.length ? "SM_DERIVED" : mode == SST99Result.Mode.FIXTURE ? "FIXTURE_ONLY[no verdict]" : "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]";
        String st = "SST99_" + mode + "[" + closed + "/" + c.length + " arrows closed; terminal " + terminal + "; " + common + "; AD-97 NOT YET; AD-85 pending]";
        return new SST99Result(st, mode, a, ops, s, c, fx, terminal, common, in); }
    /** The selector's recorded upstream hashes (event theorem, cascade, global Q) must equal this run's entries. */
    static void selectorUpstream(SST99Inputs in) { CertifiedResult sel = in.result("a3-native-fold-q-selector"); List<String> up = sel.list("upstream_hashes");
        String[] ops = {"fold-event-theorem", "fold-cascade-dynamics", "q-global-descent"}; if (up.size() != ops.length) throw MathFailure.invalid("selector upstream hashes: three expected");
        for (int i = 0; i < ops.length; i++) if (!up.get(i).equals(in.need(ops[i]).resultHash)) throw MathFailure.invalid("SST-99 rejects a selector computed from different upstream results (" + ops[i] + ")"); }
    /** Gate: the certificate is admissible (valid, non-fixture mode) and a separate recomputation from the same inputs reproduces it. */
    public static boolean gate(SST99Result r) { if (!SST99Result.isValid(r) || r.mode == SST99Result.Mode.FIXTURE || r.inputs == null) return false; SST99Inputs in = r.inputs; if (!r.inputsHash.equals(in.hash())) return false; SST99Result again = arrows(in, r.mode); return again.terminal.equals(r.terminal) && Arrays.equals(again.closed, r.closed); }
}
