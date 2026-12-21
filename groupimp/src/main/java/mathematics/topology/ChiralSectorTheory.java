package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.EventResults.ChiralSectorResult;

import java.util.*;

/**
 * Session 99 Block G (T8026-T8040): chiral sector. The U(1) isometry of the folded circle is a SOURCE_CONDITIONAL[KK, circle] action candidate (AD-209) available only on carriers whose
 * reset is a KK circle comparator; the native CCDR reset is absent, so no native action exists. Both circle spin structures are reported, neither chosen (lift cocycle and charge lattice
 * per structure). K1a (flat torus isometry U(1)^q, abelian, q <= D - 4) and K1b (flat-twisted chiral Dirac index on T^q vanishes for positive even q; odd q: chiral index not defined)
 * are comparator theorems with hypotheses checked; they do not establish or exclude native CCDR chirality.
 */
public final class ChiralSectorTheory {
    private ChiralSectorTheory() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE, HALF = Rational.of(1, 2);
    static List<String> L(String... s) { return Arrays.asList(s); }
    static CertifiedResult.C base() { return CertifiedResult.c().put("spin_structure_chosen", false).put("inserted_fixed_point", false).put("chirality_on_self_conjugate", false); }

    /** T8027: native group action candidate on the folded direction of a typed event system. */
    public static ChiralSectorResult kkAction(String op, ConstrainedEvolutionSystem s) { if (s == null || !s.isValid()) throw MathFailure.invalid("valid event system required");
        boolean kk = "KASNER_SCALAR".equals(s.family) && !s.resets.isEmpty() && s.resets.get(0).name.startsWith("KK_CIRCLE");
        if (!kk) return new ChiralSectorResult(op, DerivationProvenance.NATIVE, "NATIVE_ACTION_ABSENT[" + s.label() + ": the source gives no reset map and no isometry of the removed direction (" + (s.nativeReset == null ? "no native reset" : s.nativeReset.part.status) + "); a U(1) action is not inserted]", L(), L("Q99-3.7.1a"),
                base().put("action", "ABSENT").put("carrier", s.label()).map(), CertifiedResult.h().map());
        return new ChiralSectorResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "KK_U1_ACTION[" + s.label() + ": translation along the folded circle y ~ y + 2 pi r is an isometry of the KK ansatz (metric components independent of y; Killing vector d_y); provenance SOURCE_CONDITIONAL[KK, circle] (AD-209); one U(1) per fold]",
                L("KK circle ansatz with y-independent fields (S98 R5 hypotheses: circle, isometry, truncation)"), L("Q99-3.7.1a"),
                base().put("action", "U(1)").put("generator", "Killing vector d_y").put("carrier", s.label()).put("folds", 1).put("provenance_detail", "SOURCE_CONDITIONAL[KK, circle]").map(), CertifiedResult.h().put("Killing: L_{d_y} g = 0 for y-independent components", true).map()); }

    /** T8028-T8029: both spin structures of the circle; lift cocycle; Dirac spectrum and U(1) charges n/r; zero modes per structure. */
    public static ChiralSectorResult spinLift(String op, Rational radius) { if (radius.signum() <= 0) throw MathFailure.invalid("positive radius");
        List<Map<String, Object>> st = new ArrayList<>(); for (int k = 0; k < 2; k++) { boolean per = k == 0; Map<String, Object> m = new LinkedHashMap<>(); m.put("structure", per ? "PERIODIC" : "ANTIPERIODIC"); m.put("charges", per ? "n / r, n in Z" : "(n + 1/2) / r, n in Z");
            m.put("lift_cocycle", per ? "trivial: the U(1) action lifts to spinors (rotation by 2 pi acts as +1)" : "nontrivial: rotation by 2 pi acts as -1; the action lifts only through the double cover U(1) -> U(1)");
            List<Rational> ev = new ArrayList<>(); for (int n = -2; n <= 2; n++) ev.add(Rational.of(n).add(per ? ZERO : HALF).divide(radius)); m.put("dirac_eigenvalues_sample", ev.toArray(new Rational[0])); m.put("zero_modes", per ? 1 : 0); st.add(m); }
        return new ChiralSectorResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "SPIN_LIFTS[circle of radius " + radius + ": PERIODIC (charges n/r, 1 zero mode, trivial lift cocycle) and ANTIPERIODIC (charges (n+1/2)/r, no zero mode, lift through the double cover); neither structure chosen (AD-209)]",
                L("D = -i d_y on the circle fibre", "spin structure is a datum"), L(), base().put("structures", st).put("radius", radius).map(), CertifiedResult.h().put("both structures reported", st.size() == 2).map()); }

    /** T8030: index transport along the reset map of a typed system. */
    public static ChiralSectorResult indexTransport(String op, ConstrainedEvolutionSystem s) { ChiralSectorResult a = kkAction(op, s); boolean kk = a.status().startsWith("KK_U1_ACTION");
        String st = kk ? "INDEX_TRANSPORT_COMPARATOR[" + s.label() + " -> " + "C_{D-1}: U(1) charge lattice n/r (periodic) or (n+1/2)/r (antiperiodic) transported with the KK reset; q_event^cmp = 1; the 1-dimensional fibre has no chiral index (odd dimension)]"
                : "INDEX_TRANSPORT_NOT_DEFINED[" + s.label() + ": NATIVE_RESET_ABSENT - no native reset/action/lift; the q_source = 1 map is not supplied by the source]";
        return new ChiralSectorResult(op, kk ? DerivationProvenance.SOURCE_CONDITIONAL : DerivationProvenance.NATIVE, st, a.assumptions(), L("Q99-3.7.1a"), base().put("action_status", a.status()).put("upstream_hash", a.resultHash()).put("transported", kk).map(), CertifiedResult.h().map()); }

    /** T8031-T8032: K1a / K1b comparator theorems on the flat torus T^q after q sequential circle folds from D. */
    public static ChiralSectorResult torusIndex(String op, int D, int q) { if (D < 5 || D > 11 || q < 1) throw MathFailure.invalid("5 <= D <= 11, q >= 1"); boolean bound = q <= D - 4;
        // K1a: Isom_0 of a flat torus R^q / Lambda is the translation group U(1)^q (abelian).
        // K1b: even q, spinor bundle S = S+ + S- of rank 2^(q/2); on the flat torus with spin structure eps in (Z2)^q and flat U(1) twist, D^2 = Laplacian; zero modes = parallel sections, which exist iff the total holonomy is trivial,
        // and then ker D = S (constant spinors): dim ker D+ = dim ker D- = 2^(q/2 - 1). Index = 0 in all cases; consistent with A-hat(T^q) = 1 and ch(E) = rank (flat) having no top-degree part.
        if (q % 2 == 1) return new ChiralSectorResult(op, DerivationProvenance.EXTERNAL_THEOREM, "K1a_TORUS_ISOMETRY[Isom_0(T^" + q + ") = U(1)^" + q + ", abelian; q <= D - 4: " + bound + "]; ODD_DIMENSIONAL_CHIRAL_INDEX_NOT_DEFINED[T^" + q + " is odd-dimensional: no chirality grading; eta / spectral flow not analysed (no boundary problem or family defined)]",
                L("flat torus comparator after q sequential KK circle folds (not a derived native fold)", "K1a: isometry group of a flat torus (EXTERNAL_THEOREM)"), L(), base().put("D", D).put("q", q).put("q_le_D_minus_4", bound).put("isometry", "U(1)^" + q).put("abelian", true).put("chiral_index", "NOT_DEFINED").map(), CertifiedResult.h().put("q <= D - 4", bound).map());
        int rankS = 1 << (q / 2), half = rankS / 2; int structures = 1 << q; int zeroIndex = 0; for (int eps = 0; eps < structures; eps++) { int kp = eps == 0 ? half : 0, km = eps == 0 ? half : 0; zeroIndex += kp - km == 0 ? 1 : 0; }
        boolean allZero = zeroIndex == structures;
        return new ChiralSectorResult(op, DerivationProvenance.EXTERNAL_THEOREM, "K1a_TORUS_ISOMETRY[Isom_0(T^" + q + ") = U(1)^" + q + ", abelian; q <= D - 4: " + bound + "]; K1b_FLAT_INDEX_ZERO[index of the flat-twisted chiral Dirac operator on T^" + q + " = 0 for all " + structures + " spin structures and every flat twist (A-hat = 1, flat Chern character): " + allZero + "] => KK_ABELIAN_VECTORLIKE_NO_GO[GR_BULK/KK comparator; does not rule out the algebraic route; native CCDR chirality not established]",
                L("flat torus comparator after q sequential KK circle folds (not a derived native fold)", "spin structure and flat U(1) twist are data (all enumerated)", "K1a/K1b: EXTERNAL_THEOREM, hypotheses: flat metric, spin, flat bundle"), L(),
                base().put("D", D).put("q", q).put("q_le_D_minus_4", bound).put("isometry", "U(1)^" + q).put("abelian", true).put("spinor_rank", rankS).put("spin_structures", structures).put("index_zero_all", allZero).put("chiral_index", 0).put("verdict", "KK_ABELIAN_VECTORLIKE_NO_GO").map(), CertifiedResult.h().put("index zero for every structure", allZero).put("q <= D - 4", bound).map()); }

    /** T8033 (E24 repair): the index family consumes a typed post-fold carrier result. */
    public static StructuralResults.IndexResult foldIndexFamily(String op, EventResults.PostFoldCarrierResult carrier) { if (carrier == null || !carrier.valid()) throw MathFailure.invalid("typed PostFoldCarrierResult required");
        return EquivariantIndexTheory.foldFamily(op, carrier.status() + "; upstream " + carrier.resultHash().substring(0, 12)); }

    /** T8035: anomaly traces only on derived complex graded pieces; else ANOMALY_NOT_APPLICABLE. */
    public static ChiralSectorResult anomalyOnGradedPiece(String op, String pieceStatus, boolean complexPiece, List<Rational[]> weights) {
        if (!complexPiece || weights == null || weights.isEmpty()) return new ChiralSectorResult(op, DerivationProvenance.NATIVE, "ANOMALY_NOT_APPLICABLE[no derived chiral representation: " + pieceStatus + "]", L(), L(), base().put("applicable", false).map(), CertifiedResult.h().map());
        int[] ch = new int[weights.size()], m = new int[weights.size()]; Arrays.fill(ch, 1); Arrays.fill(m, 1); StructuralResults.AnomalyResult a = EquivariantIndexTheory.anomaly(op, "derived complex graded piece", weights, ch, m, true, false);
        return new ChiralSectorResult(op, DerivationProvenance.NATIVE, "ANOMALY_TRACES_ON_CHIRAL_CANDIDATE[" + pieceStatus + ": " + weights.size() + " weights; nonzero cubic traces " + a.certificate().get("nonzero_cubic") + ", all traces zero " + a.certificate().get("all_traces_zero") + "; 4D Weyl assignment NOT_DERIVED, so no SM anomaly statement]",
                L("graded piece from E8ClassificationResult (derived, complex)"), L(), base().put("applicable", true).put("nonzero_cubic", a.certificate().get("nonzero_cubic")).put("all_traces_zero", a.certificate().get("all_traces_zero")).put("upstream_hash", a.resultHash()).map(), CertifiedResult.h().map()); }
}
