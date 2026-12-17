package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 81 premise classes v81 (T4951, T4955, T4964; PR-TS-1 rules unchanged, AD-22 anti-laundering, AD-28 NOT YET, AD-29 candidate only, AD-30/31 FAM-GEN adoption NONE).
 * <p>The Session 79 and Session 80 tables are historical and never edited: this class adds the Session 81 premises and delegates every other premise to
 * {@link Session80Premises}. Rule (unchanged): AUTHOR_DEFINITION / CONVENTION from the type flag; otherwise GENERIC iff G1..G6 are all evidenced, else TARGET_SHAPED
 * (default). A principle first formulated in Session 81 fails G6. SP-3, SP-9 and X_TENSOR_SECT stay PROVISIONAL_CLASS (AD-28 NOT YET); no adoption changes.
 */
public final class Session81Premises {
    private Session81Premises() {}
    public static final String[] CLASSES = Session79Premises.CLASSES;

    static final class P { final String base, type, arg, primacy; final boolean[] g; final boolean provisional;
        P(String base, String type, String g, boolean provisional, String primacy, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.provisional = provisional; this.primacy = primacy; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, boolean prov, String primacy, String arg) { P x = new P(base, type, g, prov, primacy, arg); TABLE.add(x); BY.put(base, x); }
    static {
        // ---- Block B (PR-CLF-1, PR-DESC-1, PR-NATSRC-2)
        p("CLIFFOLD", "PREMISE", "110100", false, "candidate first stated in the Session 81 prompt (AD-29); v7.10 sections 1.1-1.2 describe fold events but contain no Clifford reflection or A0 normal",
          "X-CLIFFOLD: each edge of a star is realised by a non-isotropic two-reflection lift whose fold plane determines N = L_x cap Pi^perp; realisation exists for every A1 edge but the plane is not unique (clifford-fold-81 mode 0) and with descent it is equivalent to A3 (ca-a3-81 mode 0): R1 relabelling (G5), formulated to recover the 3|2 split (G3), no predating source (G6)");
        p("FOLDNORMAL", "PREMISE", "110100", false, "first formulated in Session 81 (map from fold normals to A0 vectors)",
          "fold-normal-to-A0 map: no native K- or Stab([p])-equivariant source of a vector or a 3-plane in A0 (native-map-81 mode 0); a map must be inserted (G3, G5, G6)");
        p("DESCENT", "PREMISE", "111100", false, "first formulated in Session 81 (PR-DESC-1)",
          "descent / constancy of the edge annihilator N over a star or connected link; with A1 equivalent to A3 on stars (CA-A3), hence a relabelling of A3 (R1, fails G5 and G6)");
        // ---- Block D (PR-IDX-1, PR-NUM-1; AD-30/31)
        p("INT_T2FLUX", "PREMISE", "110110", false, "magnetised torus is an external pilot (Session 81)",
          "flat T^2 with line-bundle flux M as internal space: index M for every integer M (family-index-81 mode 0, lattice-index-81); no native X_F; the integer is the chosen flux (G2 fails only if M = 3 is chosen; G3)");
        p("INT_CP1", "PREMISE", "111100", false, "first formulated in Session 81 (CP^1 = P(l))",
          "CP^1 = P(l) as internal space with O(k): chi = k + 1 for all k; H^0(O(2)) is one irreducible 3-dim module of the line stabiliser, not three copies of W (family-index-81 mode 1); degree is a choice (G5, G6)");
        p("INT_GR35", "PREMISE", "111100", false, "first formulated in Session 81",
          "Gr(3, L_p) as internal space: c1 = 5 (not spin, Spin^c via the complex structure); chi(O(k)) never equals 3 (family-index-81 mode 2); not derived from the hard core (G6)");
        p("INT_OG510", "PREMISE", "111100", false, "first formulated in Session 81",
          "OG(5,10) (the pure-spinor variety) as internal space: c1 = 8, spin; chi(O(k)) never equals 3 (family-index-81 mode 2); not derived from the hard core (G6)");
        p("INT_FLUX_SELECT", "PREMISE", "100100", false, "Session 71 X16 (three families) restated as a flux / degree choice",
          "choice of flux / degree / bundle so that the index equals 3: SM datum (G2), formulated against the target (G3), selects by outcome (G5)");
        p("SCALAR_U1_FLUX", "PREMISE", "111100", false, "first formulated in the Session 81 prompt (T4900)",
          "flux of the scalar u(1) in h acting uniformly on W: commutes with g'' (family-index-81 mode 4); index = M copies of W for any M; not native (no native bundle), the integer is the flux");
        // ---- Block E (external candidates; adoption NONE)
        p("EXT_SEDS3", "PREMISE", "100100", false, "Gresnigt, Phys. Lett. B 880 (2026) 140782 (external, 2026)",
          "sedenion-induced Cl(10) S3 (psi_3 = Ad(v) o sigma): reproduced exactly (sedenion-s3-81); three linearly independent 32-dim sectors, each W (+) W* as g''-module; the order 3 is the order of the imported automorphism (G2, G3), external (G6)");
        p("EXT_TRIALITY", "PREMISE", "100100", false, "standard Spin(8) triality (external label)",
          "standard triality: 8v, 8s, 8c are equivalent only on a rank-2 (g2-type) Cartan subspace; rank g'' = 4, so no common subgroup contains g'' (family-screens-81 mode 0): NO-GO; the 3 is the order of the outer automorphism (G2)");
        p("D0_EQ_M", "PREMISE", "111110", false, "first formulated in Session 81 (AD-32 split S6.count / S6.completeW)",
          "neutral singlet multiplicity d_0 equals the charged multiplicity m; not forced by anomalies (S80 anomaly lattice: singlet free); uniform statement, no SM datum, but introduced to complete W (G6)");
    }

    public static String base(String ext) { return Session79Premises.base(ext); }
    public static boolean isNew(String ext) { return BY.containsKey(base(ext)); }
    public static String classOf(String ext) { P x = BY.get(base(ext)); return x == null ? Session80Premises.classOf(ext) : Session79Premises.classify(x.type, x.g); }
    public static boolean provisional(String ext) { P x = BY.get(base(ext)); return x == null ? Session80Premises.provisional(ext) : x.provisional; }
    public static String argument(String ext) { P x = BY.get(base(ext)); return x == null ? Session80Premises.argument(ext) : x.arg; }
    public static String primacy(String ext) { P x = BY.get(base(ext)); return x == null ? Session80Premises.primacy(ext) : x.primacy; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return Session80Premises.features(ext); StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }
    public static int classIndex(String c) { return Session79Premises.classIndex(c); }

    /**
     * T4951, T4955, T4964 ({@code CCDRFinitePath.premise-classes-81}). Input [mode].
     * <pre>
     * mode 0: [#EXT (v16), #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified (0), #provisional-class, #author-enabled TARGET_SHAPED (0),
     *          #Session 81 premises, #Session 81 GENERIC (0), #Session 80 classes changed (0), CLIFFOLD TARGET_SHAPED (1), SP_3 provisional (1), SP_9 provisional (1), X_TENSOR_SECT provisional (1), #adopted Session 81 premises (0)]
     * mode 1: per Session 81 premise in table order: [index, class index, G1..G6, provisional]
     * </pre>
     */
    public static RationalMatrix premiseClasses81(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session81TypedGraph.spec(); List<String> ext = new ArrayList<>(new TreeSet<>(g.ext)); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, prov = 0, authTs = 0, nNew = 0, nNewGen = 0, changed = 0, adopted = 0; Set<String> au = g.author();
            for (String e : ext) { String k = classOf(e); if (k == null) { un++; continue; } c[classIndex(k)]++; if (provisional(e)) prov++; if (au.contains(e) && k.equals("TARGET_SHAPED")) authTs++;
                if (isNew(e)) { nNew++; if (k.equals("GENERIC")) nNewGen++; if (au.contains(e)) adopted++; } else if (!Objects.equals(k, Session80Premises.classOf(e))) changed++; }
            out.add(Session71TypedGraph.row(ext.size(), c[0], c[1], c[2], c[3], un, prov, authTs, nNew, nNewGen, changed, "TARGET_SHAPED".equals(classOf("X.CLIFFOLD.P7")) ? 1 : 0,
                provisional("X.SP_3.P7") ? 1 : 0, provisional("X.SP_9.P7") ? 1 : 0, provisional("X.X_TENSOR_SECT.P7") ? 1 : 0, adopted)); }
        else for (int i = 0; i < TABLE.size(); i++) { P x = TABLE.get(i); long[] r = new long[9]; r[0] = i; r[1] = classIndex(Session79Premises.classify(x.type, x.g)); for (int j = 0; j < 6; j++) r[2 + j] = x.g[j] ? 1 : 0; r[8] = x.provisional ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
