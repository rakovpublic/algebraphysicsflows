package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.*;

import java.util.*;

/**
 * Session 97 integration (T7703-T7712): assembles the SST-97 chain occupancy -&gt; mode -&gt; direction -&gt; fold -&gt; Q -&gt; A3 -&gt; finite comparator -&gt; spectral -&gt; orientation/chirality -&gt; SM objects (the nine S96 arrows) from typed results produced by
 * the builders. Verdict orchestration only: every arrow status is read from fields of typed results; no domain computation happens here. STRICT counts only NATIVE/DERIVED closures;
 * SPLIT_ALL additionally accepts SOURCE_CONDITIONAL closures but never a comparator, declared selector or fixture.
 */
public final class Session97Integration {
    private Session97Integration() {}
    /** Typed inputs of the chain (all produced upstream through registered operations). */
    public static final class Inputs { public OccupancyTensorResult occupancy; public ModeDirectionResult direction; public EventRankResult eventRank; public QDescentResult descent; public HNCensusResult a3; public VinbergCarrierResult e8; }
    static boolean ok(DerivationProvenance p, SST97Result.Mode m) { return p.strict() || (m == SST97Result.Mode.SPLIT_ALL && p == DerivationProvenance.SOURCE_CONDITIONAL); }
    public static SST97Result arrows(Inputs in, SST97Result.Mode mode) {
        if (in == null || !OccupancyTensorResult.isValid(in.occupancy) || !ModeDirectionResult.isValid(in.direction) || !EventRankResult.isValid(in.eventRank) || !QDescentResult.isValid(in.descent) || !HNCensusResult.isValid(in.a3) || !VinbergCarrierResult.isValid(in.e8))
            throw MathFailure.invalid("SST-97 needs valid typed results for every arrow");
        if (in.descent.complex != -1 || in.e8.representative != -1) throw MathFailure.invalid("SST-97 needs the census forms of the Q-descent and E8 results (local Q is not global)");
        List<String> a = Arrays.asList("occupancy->mode", "mode->direction", "direction->fold", "fold->Q", "Q->A3", "A3->finite comparator", "finite comparator->spectral", "->orientation/chirality", "transition->SM objects"); List<String> s = new ArrayList<>(); boolean[] c = new boolean[9];
        c[0] = in.occupancy.psd && ok(in.occupancy.provenance(), mode); s.add(in.occupancy.status());
        c[1] = in.direction.dynamicsVerdict != ModeDirectionResult.Dynamics.DYNAMICS_NOT_DERIVED && in.direction.nativeMapPresent && ok(in.direction.provenance(), mode); s.add(in.direction.status());
        c[2] = in.eventRank.modeToFoldMapPresent && in.eventRank.tauDerived && ok(in.eventRank.provenance(), mode); s.add(in.eventRank.status());
        c[3] = in.descent.transitions > 0 && in.descent.descentObjects == in.descent.components && ok(in.descent.provenance(), mode); s.add(in.descent.status());
        boolean nativeSelector = false; /* no typed result carries a native A3 selector (Rule 156: a declared-type selector is not native) */ c[4] = nativeSelector && ok(in.a3.provenance(), mode); s.add(in.a3.status() + " -> A3 selection DECLARED (label type), not native");
        c[5] = ok(DerivationProvenance.EXTERNAL_COMPARATOR, mode); s.add("EXTERNAL_COMPARATOR (finite comparator CC08/CCM07: no native map from the A3 filtration)");
        c[6] = ok(DerivationProvenance.EXTERNAL_COMPARATOR, mode); s.add("EXTERNAL_COMPARATOR (spectral-triple comparators never enter a verdict)");
        c[7] = in.direction.orientationDetermined && ok(in.direction.provenance(), mode); s.add(in.direction.orientationDetermined ? "orientation determined by " + in.direction.operation() : "ORIENTATION_NOT_DETERMINED (selection is time-orientation dependent; native fold is a fixed-point-free quotient, chirality not derived)");
        c[8] = in.e8.distinctCarriers > 0 && !in.e8.status().contains("PARTIAL") && ok(in.e8.provenance(), mode); s.add(in.e8.status());
        int closed = 0; for (boolean b : c) if (b) closed++;
        String terminal = closed == c.length ? "SM_DERIVED" : "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]";
        String st = "SST97_" + mode + "[" + closed + "/" + c.length + " arrows closed; terminal " + terminal + "; AD-97 NOT YET; AD-85 pending]";
        return new SST97Result("sst97-gate", DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.singletonList("Q-3.7.2c"), mode, a, s, c, terminal); }
    /** The standard SST-97 inputs: the computations of record for each arrow (fixtures of the occupancy branch are FIXTURE provenance and cannot close an arrow). */
    public static Inputs standardInputs() { Inputs in = new Inputs(); Rational[] p = {Rational.of(-2, 7), Rational.of(3, 7), Rational.of(6, 7)};
        in.occupancy = OccupancyBranchAnalysis.analyse(OccupancyBranch.SIGNED, ChiReading.R_ENT, new Rational[]{Rational.of(1), Rational.of(2), Rational.of(3)}, new Rational[]{Rational.of(4), Rational.of(-3), Rational.of(0)});
        UpdateOperatorResult u = KasnerBianchiModel.update(p); InstabilityEigenspaceResult ie = ModeDirectionAnalysis.instability(u, false); in.direction = ModeDirectionAnalysis.direction(ie, KasnerBianchiModel.tidal(p), null);
        in.eventRank = FoldEventRankAnalysis.eventRank(u); in.descent = ProjectorTransportDescent.descent(-1); in.a3 = SubspaceConfigurationStability.audit(); in.e8 = VinbergCarrierBuilder.carrier(-1); return in; }
}
