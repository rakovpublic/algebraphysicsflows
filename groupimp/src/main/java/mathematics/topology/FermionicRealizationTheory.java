package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.S100Results.*;

import java.util.*;

/**
 * Session 100 Block G (T8186-T8205, Rule 195, KA1, locks C53-C57): the KK-action quote criterion, the five-component fermionic realisation record, the exact real Cl(3,1)
 * product lemma, spin lifts of the fold fibre and the burst index. A gauge representation never certifies fermions and a dimension match never certifies a carrier; chirality is never
 * claimed native; adoption of the KK action reading stays NOT YET (AD-222 default).
 */
public final class FermionicRealizationTheory {
    private FermionicRealizationTheory() {}
    static final Rational O = Rational.ONE, Z = Rational.ZERO;

    /** KA1: the Q99-3.7.1c quote evaluated against the criteria a KK action reading needs. */
    public static QuoteCriterionResult ka1(String op) { List<Map<String, Object>> cr = new ArrayList<>();
        cr.add(row("KK tower m_n ~ n / r(n_k) stated", "SOURCE_QUOTED", "Q99-3.7.1c"));
        cr.add(row("compactification radius r(n_k) of the folded direction named", "SOURCE_QUOTED", "Q99-3.7.1c"));
        cr.add(row("isometry along n_k 'spent'", "SOURCE_ASSERTED", "Q99-3.7.1c (no Killing field given)"));
        cr.add(row("Killing vector field / U(1) isometry on the post-fold carrier", "ABSENT", "no native metric isometry datum"));
        cr.add(row("native action functional on the fold carrier", "ABSENT", "S99 fold-kk-action NATIVE_ACTION_ABSENT"));
        cr.add(row("consistent truncation to the zero-mode sector", "ABSENT", "not stated"));
        int met = 0; for (Map<String, Object> m : cr) if (String.valueOf(m.get("status")).startsWith("SOURCE_QUOTED")) met++;
        CertifiedResult.C c = CertifiedResult.c().put("criteria", cr).put("met", met).put("adoption", "NOT YET").put("adoption_changed", false).put("decision", "AD-222 DEFAULT_PENDING_AUTHOR");
        return new QuoteCriterionResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "CRITERION_PARTIAL[" + met + " of " + cr.size() + " criteria source-quoted; Killing field, action and truncation ABSENT; adoption NOT YET]",
                Collections.singletonList("quote read literally"), Arrays.asList("Q99-3.7.1c"), c.map(), CertifiedResult.h().put("criteria evaluated separately", true).map()); }
    static Map<String, Object> row(String crit, String st, String src) { Map<String, Object> m = new LinkedHashMap<>(); m.put("criterion", crit); m.put("status", st); m.put("source", src); return m; }

    static Rational[][] m(int[][] a) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = Rational.of(a[i][j]); return o; }
    static Rational[][] kron(Rational[][] a, Rational[][] b) { int p = a.length, q = b.length; Rational[][] o = new Rational[p * q][p * q]; for (int i = 0; i < p; i++) for (int j = 0; j < p; j++) for (int k = 0; k < q; k++) for (int l = 0; l < q; l++) o[i * q + k][j * q + l] = a[i][j].multiply(b[k][l]); return o; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational s = Z; for (int k = 0; k < n; k++) if (a[i][k].signum() != 0 && b[k][j].signum() != 0) s = s.add(a[i][k].multiply(b[k][j])); o[i][j] = s; } return o; }
    static Rational[][] id(int n) { Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = i == j ? O : Z; return o; }
    static boolean isScalar(Rational[][] a, Rational s) { for (int i = 0; i < a.length; i++) for (int j = 0; j < a.length; j++) if (!a[i][j].equals(i == j ? s : Z)) return false; return true; }
    static Rational[][] addM(Rational[][] a, Rational[][] b) { int n = a.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][j].add(b[i][j]); return o; }
    static boolean zero(Rational[][] a) { return isScalar(a, Z); }
    /** Exact real Cl(3,1) generators e1 = s1(x)s1, e2 = s1(x)s3, e3 = s3(x)I, e4 = eps(x)I. */
    public static List<Rational[][]> clifford31() { Rational[][] s1 = m(new int[][]{{0, 1}, {1, 0}}), s3 = m(new int[][]{{1, 0}, {0, -1}}), ep = m(new int[][]{{0, 1}, {-1, 0}}), I = id(2);
        return Arrays.asList(kron(s1, s1), kron(s1, s3), kron(s3, I), kron(ep, I)); }
    /** Product lemma: Cl(3,1) relations hold exactly and e_mu (x) 1 commutes with 1 (x) T for the internal generator T. */
    public static Map<String, Object> productLemma(Rational[][] T) { List<Rational[][]> e = clifford31(); int[] sig = {1, 1, 1, -1}; boolean rel = true;
        for (int a = 0; a < 4; a++) for (int b = 0; b < 4; b++) { Rational[][] ac = addM(mul(e.get(a), e.get(b)), mul(e.get(b), e.get(a))); if (!isScalar(ac, a == b ? Rational.of(2L * sig[a]) : Z)) rel = false; }
        int k = T.length; boolean comm = true; Rational[][] IT = kron(id(4), T); for (Rational[][] g : e) { Rational[][] G = kron(g, id(k)); Rational[][] c1 = mul(G, IT), c2 = mul(IT, G); for (int i = 0; i < c1.length; i++) for (int j = 0; j < c1.length; j++) if (!c1[i][j].equals(c2[i][j])) comm = false; }
        Rational[][] v = mul(mul(e.get(0), e.get(1)), mul(e.get(2), e.get(3))); boolean volSqMinus = isScalar(mul(v, v), O.negate());
        Map<String, Object> m = new LinkedHashMap<>(); m.put("clifford_relations", rel); m.put("signature", "(3,1) real, 4x4"); m.put("commutes_with_internal", comm); m.put("internal_dim", k); m.put("volume_element_square", volSqMinus ? "-1" : "+1");
        m.put("chirality_over_R", volSqMinus ? "NOT_DIAGONALISABLE_OVER_R (needs a complex structure)" : "REAL_SPLIT"); return m; }

    /** Five-component fermionic realisation record. */
    public static FermionicRealizationResult realization(String op) { List<Map<String, Object>> cs = new ArrayList<>(); Rational[][] T = m(new int[][]{{0, 1}, {-1, 0}}); Map<String, Object> lemma = productLemma(T);
        cs.add(comp("gauge_representation", "CONDITIONAL", "S93 terminal H_F = W + W-bar, dim 32 (conditional on the S93 premises); a gauge representation does not certify fermions"));
        cs.add(comp("fermionic_state_carrier", "BOSONIC_DIMENSION_MATCH_ONLY", "complex dimension 32 = 2 x 16 matches one generation; no Grassmann / spin-statistics structure on the carrier"));
        cs.add(comp("lorentz_compatibility", "LORENTZ_BLOCKED", "no native Lorentz / spin^c datum (Session85Gauge, AD-49); conditional product lemma S (x) H_F: Cl(3,1) relations " + lemma.get("clifford_relations") + ", commutes with internal " + lemma.get("commutes_with_internal")));
        cs.add(comp("chirality", "NOT_DERIVED", "no native grading gamma; volume element squares to " + lemma.get("volume_element_square") + " over R; orbifold chirality steps source-asserted (Q100-3.7.3)"));
        cs.add(comp("real_structure_grading_dirac", "NOT_APPLICABLE", "no finite spectral triple constructed (A3_FINITE_MAP_NOT_DERIVED)"));
        CertifiedResult.C c = CertifiedResult.c().put("components", cs).put("product_lemma", lemma).put("gauge_rep_certifies_fermions", false).put("dimension_match_certifies_carrier", false).put("chirality_claimed_native", false);
        return new FermionicRealizationResult(op, DerivationProvenance.CONDITIONAL, "FERMIONIC_REALIZATION_NOT_DERIVED[gauge rep CONDITIONAL; carrier BOSONIC_DIMENSION_MATCH_ONLY; Lorentz BLOCKED (product lemma exact, conditional); chirality NOT_DERIVED; J/gamma/D NOT_APPLICABLE]",
                Collections.singletonList("five components certified separately (Rule 195)"), Arrays.asList("Q100-3.7.3-3"), c.map(), CertifiedResult.h().put("Cl(3,1) relations exact", (Boolean) lemma.get("clifford_relations")).put("commutation exact", (Boolean) lemma.get("commutes_with_internal")).map()); }
    static Map<String, Object> comp(String n, String st, String why) { Map<String, Object> m = new LinkedHashMap<>(); m.put("component", n); m.put("status", st); m.put("evidence", why); return m; }

    /** Lorentz compatibility record alone. */
    public static FermionicRealizationResult lorentz(String op) { FermionicRealizationResult r = realization("p7-fermionic-realization"); Map<String, Object> c = new LinkedHashMap<>(r.certificate()); c.put("upstream_hash", r.resultHash());
        return new FermionicRealizationResult(op, DerivationProvenance.CONDITIONAL, "LORENTZ_BLOCKED[no native Lorentz datum; exact real Cl(3,1) product lemma holds conditionally on an external spinor factor]", r.assumptions(), r.sourceQuotes(), c, CertifiedResult.h().put("same record", true).map()); }

    /** Spin structures on the fold fibre T^q: H^1(T^q; Z/2), all retained. */
    public static SpinIndexResult spinLift(String op, int q) { if (q < 1 || q > 8) throw MathFailure.invalid("1 <= q <= 8"); List<String> ss = new ArrayList<>(); for (int b = 0; b < (1 << q); b++) { StringBuilder s = new StringBuilder(); for (int i = 0; i < q; i++) s.append(((b >> i) & 1) == 1 ? "A" : "P"); ss.add(s.toString()); }
        Map<String, Object> rec = new LinkedHashMap<>(); rec.put("q", q); rec.put("spin_structures", ss.size()); rec.put("list", ss); rec.put("selection", "NONE (no native datum selects periodic / antiperiodic)"); rec.put("zero_modes", "periodic structure P^q: constant spinors (KK zero modes); any A factor: no zero mode");
        CertifiedResult.C c = CertifiedResult.c().put("record", rec).put("chirality_claimed_native", false);
        return new SpinIndexResult(op, DerivationProvenance.EXTERNAL_THEOREM, "SPIN_LIFTS[T^" + q + ": " + ss.size() + " spin structures (H^1(T^" + q + "; Z/2)), all retained; no native selection]", Collections.singletonList("flat torus, product metric"), Collections.emptyList(), c.map(), CertifiedResult.h().put("count 2^q", ss.size() == (1 << q)).map()); }
    /** Burst index: Dirac index on the fold fibre of a q-event burst. */
    public static SpinIndexResult burstIndex(String op, int q) { if (q < 1 || q > 8) throw MathFailure.invalid("1 <= q <= 8"); Map<String, Object> rec = new LinkedHashMap<>(); rec.put("q", q); rec.put("fibre", "T^" + q);
        rec.put("index", q % 2 == 1 ? "UNDEFINED (odd dimension: no chirality grading)" : "0 (flat torus, no flux: A-hat genus vanishes)"); rec.put("per_event", "each circle event: odd fibre, no chirality"); rec.put("burst_vs_direct", "same fibre T^" + q + " up to the flat metric: same index");
        CertifiedResult.C c = CertifiedResult.c().put("record", rec).put("chirality_claimed_native", false);
        return new SpinIndexResult(op, DerivationProvenance.EXTERNAL_THEOREM, "BURST_INDEX[T^" + q + ": " + rec.get("index") + "; no chirality from the burst]", Collections.singletonList("Atiyah-Singer on a flat torus (external theorem)"), Collections.emptyList(), c.map(), CertifiedResult.h().put("external theorem", true).map()); }
    /** FiniteDiracModuli: constructor input for J / gamma / D. */
    public static SpinIndexResult jgdConstructorInput(String op) { Map<String, Object> rec = new LinkedHashMap<>(); rec.put("input", "typed SpectralTripleConstructionResult from a native A3 finite map"); rec.put("available", false); rec.put("reason", "A3_FINITE_MAP_NOT_DERIVED (S99/S100)");
        CertifiedResult.C c = CertifiedResult.c().put("record", rec).put("chirality_claimed_native", false);
        return new SpinIndexResult(op, DerivationProvenance.NATIVE, "NOT_APPLICABLE[J / gamma / D constructor input absent: A3_FINITE_MAP_NOT_DERIVED]", Collections.emptyList(), Collections.emptyList(), c.map(), CertifiedResult.h().na("constructor input").map()); }
}
