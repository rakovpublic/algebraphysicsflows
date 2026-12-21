package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;

import java.util.*;

/**
 * Session 98 (T7874-T7879): SST-98 arrows from typed, same-run, hash-consistent pipeline inputs. Verdict orchestration only: each arrow reads the status/provenance of one typed result.
 * STRICT closes only NATIVE/DERIVED closing statuses; SPLIT_ALL additionally accepts SOURCE_CONDITIONAL closing statuses; FIXTURE admits fixture inputs but a fixture input never closes an
 * arrow (Rule 164). Fixture, manually assembled, stale-run and hash-mismatched inputs are rejected outside FIXTURE mode.
 */
public final class Session98Integration {
    private Session98Integration() {}
    /** arrow label, producing op, closing status prefix. */
    static final String[][] ARROWS = {
        {"mode->fold (rank R1-R5, identification)", "fold-rank-theorem", "RANK_THEOREM_IDENTIFIED"},
        {"fold->post-fold carrier (KK)", "fold-kk-reduce", "CARRIER_PRESERVED"},
        {"carrier->re-trigger (nu bridge)", "fold-nu-bridge", "NU_TRIGGER_DERIVED"},
        {"re-trigger->cascade (q_eff)", "fold-cascade-recurrence", "CASCADE_NATIVE_SELECTION"},
        {"fold->Q (shared-vertex gluing)", "q-shared-vertex-morphism", "GLUING_DERIVED"},
        {"Q->A3 (native selector)", "a3-native-selector", "A3_SELECTED"},
        {"A3->finite spectral data", "a3-finite-map", "A3_FINITE_MAP_DERIVED"},
        {"finite->SM objects (E8 chain)", "e8-sm-chain", "E8_SM_CHAIN_DERIVED"},
        {"index / chirality", "fold-index-free-quotient", "EQUIVARIANT_INDEX_REGULAR_REPRESENTATION"}};
    static boolean ok(DerivationProvenance p, SST98Result.Mode m) { return p.strict() || (m == SST98Result.Mode.SPLIT_ALL && p == DerivationProvenance.SOURCE_CONDITIONAL); }
    public static SST98Result arrows(SST98Inputs in, SST98Result.Mode mode) {
        if (!SST98Inputs.isValid(in)) throw MathFailure.invalid("SST-98 needs pipeline inputs");
        if (!in.pipelineBuilt) throw MathFailure.invalid("SST-98 rejects manually assembled inputs (T7871)");
        if (!in.sameRun()) throw MathFailure.invalid("SST-98 rejects stale-run inputs (run ids differ)");
        if (!in.hashConsistent()) throw MathFailure.invalid("SST-98 rejects hash-mismatched inputs");
        if (mode != SST98Result.Mode.FIXTURE && in.containsFixture()) throw MathFailure.invalid("SST-98 " + mode + " rejects FIXTURE inputs (Rule 164; use sst98-fixture-gate)");
        List<String> a = new ArrayList<>(), ops = new ArrayList<>(), s = new ArrayList<>(); boolean[] c = new boolean[ARROWS.length], fx = new boolean[ARROWS.length];
        for (int i = 0; i < ARROWS.length; i++) { CertifiedResult r = in.result(ARROWS[i][1]); a.add(ARROWS[i][0]); ops.add(ARROWS[i][1]); fx[i] = r.provenance() == DerivationProvenance.FIXTURE;
            c[i] = !fx[i] && r.valid() && r.status().startsWith(ARROWS[i][2]) && ok(r.provenance(), mode); s.add(r.provenance() + " " + r.status()); }
        int closed = 0; for (boolean b : c) if (b) closed++;
        boolean origin = c[4] && c[5] && c[7]; String common = origin ? "COMMON_ORIGIN_DERIVED" : "COMMON_ORIGIN_NOT_DERIVED[fold->Q " + c[4] + ", Q->A3 " + c[5] + ", E8 chain " + c[7] + "]";
        String terminal = closed == c.length ? "SM_DERIVED" : mode == SST98Result.Mode.FIXTURE ? "FIXTURE_ONLY[no verdict]" : "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]";
        String st = "SST98_" + mode + "[" + closed + "/" + c.length + " arrows closed; terminal " + terminal + "; " + common + "; AD-97 NOT YET; AD-85 pending]";
        return new SST98Result(st, mode, a, ops, s, c, fx, terminal, common, in); }
    /** Gate: the certificate is admissible (valid, non-fixture mode) and a separate recomputation from the same inputs reproduces it. */
    public static boolean gate(SST98Result r) { if (!SST98Result.isValid(r) || r.mode == SST98Result.Mode.FIXTURE || r.inputs == null) return false; SST98Inputs in = r.inputs; if (!r.inputsHash.equals(in.hash())) return false; SST98Result again = arrows(in, r.mode); return again.terminal.equals(r.terminal) && Arrays.equals(again.closed, r.closed); }
}
