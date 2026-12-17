package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 80 premise classes (T4756-T4775; PR-TS-1 criteria verbatim, PR-SELP-1, AD-22 anti-laundering, AD-25 NOT YET, AD-27 bounded).
 * <p>The Session 79 table ({@link Session79Premises}) is historical and is never edited: this class adds the Session 80 premises (SP-1 ... SP-9 and the
 * split family premises of AD-24) and delegates every other premise to the Session 79 table. Rule (unchanged): AUTHOR_DEFINITION / CONVENTION from the type
 * flag; otherwise GENERIC iff G1..G6 are all evidenced, else TARGET_SHAPED (default). New GENERIC classes are PROVISIONAL_CLASS until ratified (R5: ratification
 * can never turn TARGET_SHAPED into GENERIC). G6 is operationalised as in PR-SELP-1: the principle, as a constraint, is documented before Session 74 with a
 * quoted source line; R1 (relabelling) and R2 (joint portability) are applied by {@code Session80Selection} evidence recorded in the arguments.
 */
public final class Session80Premises {
    private Session80Premises() {}
    public static final String[] CLASSES = Session79Premises.CLASSES;

    static final class P { final String base, type, arg, primacy; final boolean[] g; final boolean provisional;
        P(String base, String type, String g, boolean provisional, String primacy, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.provisional = provisional; this.primacy = primacy; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, boolean prov, String primacy, String arg) { P x = new P(base, type, g, prov, primacy, arg); TABLE.add(x); BY.put(base, x); }
    static {
        // ---- selection panel (PR-SELP-1); evidence: selection-panel-80 modes 0-2, native-sources-80 mode 0
        p("SP_1", "PREMISE", "111110", false, "first stated as a selection rule as X-MAXISO in Session 78 (T4342), i.e. after Session 74",
          "maximal residual symmetry; uniform and portable (panel rows 14722), but G6 not evidenced (first formulated as a selection rule after the failed line derivation); on U80 it does not select the line (rows 14723 sp=1)");
        p("SP_2", "PREMISE", "111100", false, "first formulated in the Session 80 prompt",
          "minimal star rank; with N-DIST it selects exactly the line type and coincides with A3 on stars (row 4723: R1 relabelling of A3), G5/G6 fail");
        p("SP_3", "PREMISE", "111111", true, "SESSION16_REPORT_Tasks123-160.md: 'Locality on refinement: not established (P0).' (refinement behaviour required of constructions before Session 74)",
          "refinement stability of realised strata; uniform, no SM datum, portable; holds on both the line and the plane witnesses (rows 14725), non-selective");
        p("SP_4", "PREMISE", "111110", false, "no pre-Session-74 formulation as a constraint on configurations found (keyword hits concern unrelated rigid orders, Session 43)",
          "infinitesimal rigidity; every pure stratum is rigid (dstrat modes 0/1), non-selective; G6 not evidenced");
        p("SP_5", "PREMISE", "111110", false, "Session 21 'N_g-homogeneous' concerns polynomial homogeneity, not local uniformity of configurations",
          "homogeneity of local strata; holds on the line and the plane witnesses (rows 14725), non-selective; G6 not evidenced");
        p("SP_6", "PREMISE", "111110", false, "no pre-Session-74 formulation found",
          "generic face non-degeneracy (triangle labels of rank 3); excludes every line configuration (row 4725), G6 not evidenced");
        p("SP_7", "PREMISE", "100110", false, "Session 16 seeks chirality as an SM target property ('no native taste-singlet chirality')",
          "chirality of the stabiliser module; holds on all 34 torus-stable types (row 4698), non-selective; chirality is an SM comparator datum (G2) and was sought as a target (G3)");
        p("SP_8", "PREMISE", "100110", false, "Session 18 lists Higgs/Yukawa as an SM target ('228 Higgs/Yukawa | not derived')",
          "complete invariant (Yukawa) coupling; SM comparator datum (G2, G3); evaluated only where the normal carrier is defined (line stratum, Session 79 Yukawa space)");
        p("SP_9", "PREMISE", "111111", true, "SESSION19_REPORT_Tasks242-305.md: 'Dynkin-index anomaly checks' applied to candidate modules before Session 74",
          "gauge anomaly freedom on the stabiliser algebra; uniform consistency rule; panel returns each group's own data (SU(5) on C^5 and SU(3) on C^3 anomalous, rows 14722); holds on h0 for all 34 types (row 4698), non-selective");
        // ---- AD-24 family split (PR-FAM-80); evidence: family-schema-80
        p("X_TENSOR_SECT", "PREMISE", "111111", true, "Session 79 X-TENSOR (PR-XT-1) generalised sector-wise by AD-24",
          "sector-wise fermionic carrier (+)_lambda S_L (x) W_lambda (x) F_lambda with independent F_lambda; uniform schema, no SM datum (provisional, AD-25 NOT YET)");
        p("F_ALIGN", "PREMISE", "111110", false, "introduced in Session 80 to state the uniform schema X-TENSOR(F)",
          "cross-sector identification of the multiplicity spaces F_lambda (alignment maps); not native (no native map identifies them, family-schema-80), introduced to recover the uniform schema (G6 not evidenced)");
        p("MULT_F_3", "PREMISE", "100110", false, "Session 71 X16 (three-family input)",
          "MULT-F(3): charged multiplicity dimension 3; SM datum '3' (G2, G3)");
    }
    /** Session 80 erratum-free reclassification table for Session 79 premises (T4770): base -> [Session 79 class, Session 80 class, reason]. Empty differences are recorded explicitly. */
    public static final String[][] RECHECK79 = {
        {"A1", "unchanged", "GENERIC, provisional class (AD-25 NOT YET); not equivalent to A3 (plane countermodel re-run, rows 14725)"},
        {"A3", "unchanged", "TARGET_SHAPED; SP-2 + N-DIST coincides with A3 on stars (row 4723)"},
        {"N_DIST", "unchanged", "GENERIC; on the four Session 80 witnesses N-DIST survives barycentric refinement (row 4725 third flag 0); no general refinement theorem is claimed"},
        {"T_COLL", "unchanged", "TARGET_SHAPED (R1 relabelling of A3)"},
        {"X23a", "unchanged", "AUTHOR_DEFINITION on P7 (AD-2)"},
        {"X10", "unchanged", "CONVENTION (single line orbit; Sigma_SM line type is one Weyl / K orbit, row 4701)"},
        {"SEL_B", "unchanged", "GENERIC"},
        {"X_GAUGE", "unchanged", "GENERIC"},
        {"X_TENSOR", "unchanged", "GENERIC, provisional; now read as the uniform schema X-TENSOR(F) = X-TENSOR({F_lambda}) + F_ALIGN (AD-24); the uniform node is kept"},
        {"X16", "unchanged", "TARGET_SHAPED; X16 == MULT-F(3) only under the uniform aligned schema (row 4753)"},
        {"X14", "unchanged", "TARGET_SHAPED"},
        {"X_MAXISO", "unchanged", "TARGET_SHAPED; SP-1 over U80 is not equivalent to X-MAXISO (it does not select the line, rows 14723)"},
    };

    public static String base(String ext) { return Session79Premises.base(ext); }
    public static boolean isNew(String ext) { return BY.containsKey(base(ext)); }
    public static String classOf(String ext) { P x = BY.get(base(ext)); return x == null ? Session79Premises.classOf(ext) : Session79Premises.classify(x.type, x.g); }
    public static boolean provisional(String ext) { P x = BY.get(base(ext)); return x == null ? Session79Premises.provisional(ext) : x.provisional; }
    public static String argument(String ext) { P x = BY.get(base(ext)); return x == null ? Session79Premises.argument(ext) : x.arg; }
    public static String primacy(String ext) { P x = BY.get(base(ext)); return x == null ? "-" : x.primacy; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return Session79Premises.features(ext); StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }
    public static int classIndex(String c) { return Session79Premises.classIndex(c); }

    /**
     * T4758, T4771, T4772, T4775 ({@code CCDRFinitePath.premise-classes-80}). Input [mode].
     * <pre>
     * mode 0: [#EXT (v15), #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified (0), #provisional-class, #author-enabled TARGET_SHAPED (0),
     *          #Session 80 premises, #Session 80 GENERIC, #Session 79 classes changed (0), SP-2 TARGET_SHAPED (1), SP-9 GENERIC (1), MULT_F_3 TARGET_SHAPED (1)]
     * mode 1: per Session 80 premise in table order: [index, class index, G1..G6, provisional]
     * </pre>
     */
    public static RationalMatrix premiseClasses80(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session80TypedGraph.spec(); List<String> ext = new ArrayList<>(new TreeSet<>(g.ext)); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, prov = 0, authTs = 0, nNew = 0, nNewGen = 0, changed = 0; Set<String> au = g.author();
            for (String e : ext) { String k = classOf(e); if (k == null) { un++; continue; } c[classIndex(k)]++; if (provisional(e)) prov++; if (au.contains(e) && k.equals("TARGET_SHAPED")) authTs++;
                if (isNew(e)) { nNew++; if (k.equals("GENERIC")) nNewGen++; } else if (!Objects.equals(k, Session79Premises.classOf(e))) changed++; }
            out.add(Session71TypedGraph.row(ext.size(), c[0], c[1], c[2], c[3], un, prov, authTs, nNew, nNewGen, changed, "TARGET_SHAPED".equals(classOf("X.SP_2.P7")) ? 1 : 0, "GENERIC".equals(classOf("X.SP_9.P7")) ? 1 : 0, "TARGET_SHAPED".equals(classOf("X.MULT_F_3.P7")) ? 1 : 0)); }
        else for (int i = 0; i < TABLE.size(); i++) { P x = TABLE.get(i); long[] r = new long[9]; r[0] = i; r[1] = classIndex(Session79Premises.classify(x.type, x.g)); for (int j = 0; j < 6; j++) r[2 + j] = x.g[j] ? 1 : 0; r[8] = x.provisional ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
