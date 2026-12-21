package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.EventResults.EventTheoremResult;
import mathematics.topology.EventResults.CascadeDynamicsResult;
import mathematics.topology.EventResults.SelectorResult;
import mathematics.topology.EventResults.SpectralTripleConstructionResult;
import mathematics.topology.EventResults.QDescentResult;
import mathematics.topology.StructuralResults;

import java.util.*;

/**
 * Session 99 Block E (T7986-T8005): native A3 selector and A3 -> (A, H, D, J, Gamma) constructor. The selector is a map from the typed event history (EventTheoremResult /
 * CascadeDynamicsResult) and the Q descent (QDescentResult) to incidence configurations; it is fail-closed and never consults any configuration index or invariant table. The HM / Kempf /
 * orbit-uniqueness certificates are applied to the selector image only. The constructor consumes a SelectorResult; comparator rigidity is rejected as a construction. The spectral-triple
 * axiom checker is exact on real rational matrices (J antilinear = complex conjugation composed with a real matrix).
 */
public final class A3SpectralBridge {
    private A3SpectralBridge() {}
    static List<String> L(String... s) { return Arrays.asList(s); }
    static CertifiedResult.C sel() { return CertifiedResult.c().put("preselected_star", false).put("invariant_used_as_selector", false).put("kempf_equals_hn", false).put("model_equivalence", false); }

    /** T7987/T7992: missing inputs, in the order the selector needs them. */
    public static List<String> missing(EventTheoremResult ev, CascadeDynamicsResult cd, QDescentResult qd) { List<String> m = new ArrayList<>();
        if (ev == null) m.add("EventTheoremResult ABSENT"); else { for (Map<String, Object> p : ev.<Map<String, Object>>list("parts")) if ("E3".equals(p.get("part")) && String.valueOf(p.get("verdict")).startsWith("NOT_DERIVED")) m.add("native fold direction (E3 " + p.get("native") + ")"); }
        if (cd == null) m.add("CascadeDynamicsResult ABSENT"); else if (!"ENDPOINT[d = 4]".equals(cd.s("stop_reason"))) m.add("cascade history incomplete (" + cd.s("stop_reason") + ")"); else if (!cd.provenance().strict()) m.add("cascade history CONDITIONAL only (declared selection " + cd.s("selection_rule_status") + ", timing " + cd.s("timing_branch") + ")");
        if (qd == null) m.add("QDescentResult ABSENT"); else if (!qd.status().startsWith("GLOBAL_Q_DESCENT_DERIVED")) m.add("global Q (" + qd.status().substring(0, qd.status().indexOf(']') + 1) + ")");
        m.add("native map (event history, global Q) -> incidence configuration: not supplied by the source"); return m; }
    public static SelectorResult selector(String op, EventTheoremResult ev, CascadeDynamicsResult cd, QDescentResult qd) { List<String> m = missing(ev, cd, qd); List<String> up = new ArrayList<>(); for (CertifiedResult r : new CertifiedResult[]{ev, cd, qd}) up.add(r == null ? "ABSENT" : r.resultHash());
        return new SelectorResult(op, DerivationProvenance.NATIVE, "A3_NOT_SELECTED[" + String.join("; ", m) + "]", L("fail-closed: every missing input is listed"), L("Q99-519", "Q99-729"),
                sel().put("selected", false).put("missing", m).put("upstream_hashes", up).put("image", Collections.emptyList()).map(), CertifiedResult.h().put("no configuration index consulted", true).map()); }
    static SelectorResult downstream(String op, SelectorResult s, String what) { if (s == null || !s.valid()) throw MathFailure.invalid("typed SelectorResult required");
        boolean sel = s.z("selected"); if (sel) throw MathFailure.undefined("selector image certificates need a selected configuration: none is produced in this build");
        return new SelectorResult(op, DerivationProvenance.NATIVE, what + "_NOT_APPLICABLE[selector image empty: " + s.status() + "]", L(), L(), sel().put("selected", false).put("upstream_hash", s.resultHash()).put("image", Collections.emptyList()).map(), CertifiedResult.h().map()); }
    public static SelectorResult equivariance(String op, SelectorResult s) { return downstream(op, s, "EQUIVARIANCE"); }
    public static SelectorResult orbitUniqueness(String op, SelectorResult s) { return downstream(op, s, "STABLE_ORBIT_UNIQUENESS"); }
    public static SelectorResult hilbertMumford(String op, SelectorResult s) { return downstream(op, s, "HILBERT_MUMFORD"); }
    public static SelectorResult kempf(String op, SelectorResult s) { return downstream(op, s, "KEMPF_OPTIMALITY"); }
    /** T7993: an invariant (or any star analysis) is not a selector. */
    public static SelectorResult fromInvariant(String op, StructuralResults.StarAnalysisResult invariant) { throw MathFailure.invalid("INVARIANT_IS_NOT_A_SELECTOR: an invariant separating configurations does not define a native map from the event history and Q to configurations"); }

    /** T7995/T7996: constructor A3 -> (A, H, D, J, Gamma), fail-closed. */
    public static SpectralTripleConstructionResult constructor(String op, SelectorResult s) { if (s == null || !s.valid()) throw MathFailure.invalid("typed SelectorResult required");
        List<String> miss = new ArrayList<>(); if (!s.z("selected")) miss.add("selected A3 configuration (" + s.status().substring(0, Math.min(s.status().length(), 15)) + ")"); miss.addAll(L("native finite algebra A from the A3 filtration", "native Hilbert space H", "native Dirac operator D", "native real structure J", "native grading Gamma"));
        return new SpectralTripleConstructionResult(op, DerivationProvenance.NATIVE, "A3_FINITE_MAP_NOT_DERIVED[missing: " + String.join("; ", miss) + "]", L(), L("Q99-729"),
                CertifiedResult.c().put("constructed", false).put("axioms_checked", false).put("missing", miss).put("comparator_as_construction", false).put("upstream_hash", s.resultHash()).map(), CertifiedResult.h().map()); }
    /** T7999: comparator rigidity is never a construction. */
    public static SpectralTripleConstructionResult fromComparator(String op, StructuralResults.DeformationResult rigidity) { throw MathFailure.invalid("COMPARATOR_IS_NOT_A_CONSTRUCTION: deformation rigidity of a comparator triple does not construct (A, H, D, J, Gamma) from A3"); }

    /** T7997: exact axiom checks on a declared finite real triple (generators a_i, D, J, Gamma as real rational matrices; J antilinear = conj o J). */
    public static SpectralTripleConstructionResult axioms(String op, String name, List<Rational[][]> gens, Rational[][] D, Rational[][] J, Rational[][] G, boolean comparator) { int n = D.length; Rational[][] Jinv = ExactMatrices.inverse(J); Rational[][] I = ExactMatrices.id(n);
        boolean zero = true, first = true; for (Rational[][] a : gens) for (Rational[][] b : gens) { Rational[][] bo = ExactMatrices.mul(J, ExactMatrices.mul(ExactMatrices.tr(b), Jinv)); if (!isZero(comm(a, bo))) zero = false; if (!isZero(comm(comm(D, a), bo))) first = false; }
        Rational[][] J2 = ExactMatrices.mul(J, J); Integer eps = ExactMatrices.eq(J2, I) ? 1 : ExactMatrices.eq(J2, neg(I)) ? -1 : null; Rational[][] JD = ExactMatrices.mul(J, D), DJ = ExactMatrices.mul(D, J); Integer ep = ExactMatrices.eq(JD, DJ) ? 1 : ExactMatrices.eq(JD, neg(DJ)) ? -1 : null;
        Integer epp = null; boolean grading = false; if (G != null) { Rational[][] JG = ExactMatrices.mul(J, G), GJ = ExactMatrices.mul(G, J); epp = ExactMatrices.eq(JG, GJ) ? 1 : ExactMatrices.eq(JG, neg(GJ)) ? -1 : null;
            grading = ExactMatrices.eq(ExactMatrices.mul(G, G), I) && isZero(add(ExactMatrices.mul(G, D), ExactMatrices.mul(D, G))); for (Rational[][] a : gens) if (!isZero(comm(G, a))) grading = false; }
        boolean all = zero && first && eps != null && ep != null && (G == null || epp != null && grading);
        return new SpectralTripleConstructionResult(op, comparator ? DerivationProvenance.EXTERNAL_COMPARATOR : DerivationProvenance.NATIVE, (all ? "SPECTRAL_TRIPLE_AXIOMS_HOLD" : "SPECTRAL_TRIPLE_AXIOMS_FAIL") + "[" + name + (comparator ? " (comparator, not a construction)" : "") + ": order zero " + zero + ", first order " + first + ", J^2 = " + eps + ", JD = " + ep + " DJ, J Gamma = " + epp + " Gamma J, Gamma grading " + grading + "]",
                L(comparator ? "declared comparator triple" : "constructed triple"), L(), CertifiedResult.c().put("constructed", false).put("axioms_checked", true).put("order_zero", zero).put("first_order", first).put("epsilon", eps).put("epsilon_prime", ep).put("epsilon_double_prime", epp).put("grading", grading).put("comparator_as_construction", false).put("dimension", n).map(), CertifiedResult.h().put("exact rational arithmetic", true).map()); }
    static Rational[][] comm(Rational[][] a, Rational[][] b) { return add(ExactMatrices.mul(a, b), neg(ExactMatrices.mul(b, a))); }
    static Rational[][] add(Rational[][] a, Rational[][] b) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].add(b[i][j]); return o; }
    static Rational[][] neg(Rational[][] a) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].negate(); return o; }
    static boolean isZero(Rational[][] a) { for (Rational[] r : a) for (Rational x : r) if (x.signum() != 0) return false; return true; }

    /** T7998 / T8000 / T8001 typed negatives. */
    public static SpectralTripleConstructionResult deformationOfConstructed(String op, SpectralTripleConstructionResult c) { if (c == null || !c.valid()) throw MathFailure.invalid("typed constructor result required");
        return new SpectralTripleConstructionResult(op, DerivationProvenance.NATIVE, c.z("constructed") ? "DEFORMATION_COMPLEX_PENDING" : "DEFORMATION_NOT_APPLICABLE[no constructed triple: " + c.status().substring(0, Math.min(60, c.status().length())) + "]", L(), L(), CertifiedResult.c().put("constructed", false).put("axioms_checked", false).put("comparator_as_construction", false).put("upstream_hash", c.resultHash()).map(), CertifiedResult.h().map()); }
    public static SpectralTripleConstructionResult nativeDeformationDefinition(String op) { return new SpectralTripleConstructionResult(op, DerivationProvenance.NATIVE, "NATIVE_DEFORMATION_NOT_DEFINED[no quoted source passage defines a deformation of a finite spectral triple or of the A3 filtration (preregistered quote set Q99-*)]", L(), L("Q99-729", "Q99-1403"),
            CertifiedResult.c().put("constructed", false).put("axioms_checked", false).put("comparator_as_construction", false).map(), CertifiedResult.h().map()); }
    public static QDescentResult qExtensionWithDescent(String op, QDescentResult qd) { if (qd == null || !qd.valid()) throw MathFailure.invalid("typed QDescentResult required"); boolean d = qd.status().startsWith("GLOBAL_Q_DESCENT_DERIVED");
        return new QDescentResult(op, DerivationProvenance.NATIVE, d ? "Q_EXTENSION_UNIQUENESS_PENDING[descended Q available]" : "Q_EXTENSION_UNIQUENESS_NOT_APPLICABLE[no descended global Q: " + qd.status().substring(0, qd.status().indexOf(']') + 1) + "]", L(), L(),
                CertifiedResult.c().put("assigned_planes", false).put("clique_closure", false).put("upstream_hash", qd.resultHash()).put("descended", d).map(), CertifiedResult.h().map()); }
}
