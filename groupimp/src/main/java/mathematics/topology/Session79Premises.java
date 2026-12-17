package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 79 premise classification under PR-TS-1 (author decision AD-22, anti-relabelling default TARGET_SHAPED).
 * <p>Every EXT premise carries a type flag (AUTHOR_DEFINITION / CONVENTION / PREMISE) and the six GENERIC tests of the preregistration PR-TS-1:
 * G1 uniform formulation for every compact (G, V); G2 no SM datum (no group dimension, charge, multiplicity, the number 3, or orbit / relation chosen by its stabiliser type);
 * G3 formulated before the comparator was read; G4 counterfactual panel ((SU(5), C^5), (SO(10), R^10), (E6, 27), (Spin(8), 8_s), (SU(3), C^3)) well defined and yielding that group's own data;
 * G5 uniform choice rules (no stabiliser-type-dependent clause); G6 primacy and anti-relabelling (not introduced because of a failed derivation of the target, not a proved
 * relabelling of a TARGET_SHAPED premise, R1). Rule: AUTHOR_DEFINITION and CONVENTION come from the type flag (a CONVENTION needs a proved single orbit with equivariant
 * outputs, C1-C3). Otherwise the class is GENERIC iff G1..G6 all hold, else TARGET_SHAPED (default, AD-22). A premise without an entry is unclassified (a violation).
 * Unratified classes of new premises are flagged PROVISIONAL_CLASS (R5).
 */
public final class Session79Premises {
    private Session79Premises() {}
    public static final String[] CLASSES = {"GENERIC", "TARGET_SHAPED", "CONVENTION", "AUTHOR_DEFINITION"};

    /** Entry: base id, type flag, G1..G6, provisional flag, argument. */
    static final class P { final String base, type, arg; final boolean[] g; final boolean provisional;
        P(String base, String type, String g, boolean provisional, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.provisional = provisional; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, boolean prov, String arg) { P x = new P(base, type, g, prov, arg); TABLE.add(x); BY.put(base, x); }
    static {
        // ---- selection block (P7)
        p("A1", "PREMISE", "111111", true, "rank-one (minimal-orbit) labels; uniform, no SM datum; G6 holds because A1 is not equivalent to A3 (plane countermodel T4506/T4507)");
        p("A3", "PREMISE", "111100", false, "single-line stars: selects the star orbit type whose stabiliser yields the SM (fails G5); equivalent to T-COLL under N-DIST (G6)");
        p("N_DIST", "PREMISE", "111111", false, "adjacent labels projectively distinct; uniform non-degeneracy condition (PR-NDIST-1), admits plane stars (T4506)");
        p("T_COLL", "PREMISE", "111110", false, "triangle collinearity; proved equivalent to A3 under N-DIST on connected links (T4508, T4520), hence a relabelling of A3 (R1, fails G6)");
        p("X14", "PREMISE", "110100", false, "content selection of the line orbit (Session 77); reverse-engineered from the SM comparator (fails G3) and selects by stabiliser (G5)");
        p("X_MAXISO", "PREMISE", "111100", false, "maximal-isotropy selection; selects the orbit by stabiliser type (G5) and relabels the A3 route (AD-15 NO)");
        p("X27_FOLD", "PREMISE", "110100", false, "fold correspondence premise; formulated against the SM table (G3) and stabiliser-selective (G5)");
        p("X22", "PREMISE", "111111", false, "rank-one labels as a configuration space (Session 76); component of A1, uniform");
        p("X22_BG", "PREMISE", "111111", false, "background labels in the minimal orbit; uniform, no SM datum (implied by SEL-B, T4561)");
        p("X22_CFG", "PREMISE", "111111", false, "configuration-level rank-one condition; uniform");
        p("X23a", "PREMISE", "111111", false, "interpolation / polarisation premise on P8, P9; uniform (on P7 it is the author definition)");
        p("X23b", "PREMISE", "111111", false, "cone admissibility; uniform");
        p("X10-SEL", "PREMISE", "110100", false, "X10 read as a selection principle: picks the representative frame by the SM target (G3, G5)");
        p("X10", "CONVENTION", "111111", false, "choice of frame inside one Aut-orbit: native symmetry acts transitively on the choices (single line orbit, S78 T4336; representative-independent outputs, row 44509, T4509/T4521)");
        // ---- carriers and S7-S11
        p("X20", "PREMISE", "111111", false, "bosonic W-valued field exists; uniform carrier statement, no SM datum");
        p("SEL_B", "PREMISE", "111111", false, "bosonic Lorentz-scalar W-valued selector (PR-SELB-1); uniform, admits non-SM backgrounds on the panel, strict over X22-BG + X20 + A1");
        p("X_GAUGE", "PREMISE", "111111", false, "independent G''-valued link field with the standard lattice law (PR-S10A-1); G'' is computed, not named");
        p("X_TENSOR", "PREMISE", "111111", true, "one fermionic S_L (x) W carrier (PR-XT-1); odd Peirce-graded native module, provisional class");
        p("X17", "PREMISE", "111111", false, "Whitney gauge schema; uniform (subsumed by X-GAUGE)");
        p("X25", "PREMISE", "111111", true, "carrier extension premise (Session 77); uniform");
        p("X21", "PREMISE", "110100", false, "orientation / sign selection of the doublet (Session 76); chosen to reproduce the SM sign (G3, G5)");
        p("X16", "PREMISE", "100110", false, "three families as an input multiplicity (SM datum '3', fails G2, G3)");
        p("X18", "PREMISE", "110100", false, "vacuum sign premise chosen for the target vacuum (G3, G5)");
        p("H1", "PREMISE", "100100", false, "restriction to weak + T3R selecting one doublet: the extension is the SM answer (G2, G3, G5)");
        p("H2", "PREMISE", "100100", false, "mass-spectrum selection (G2, G3, G5)");
        p("Y1", "PREMISE", "100110", false, "taste-splitting premise chosen to split degenerate masses toward the SM spectrum (G2, G3)");
        p("S11_DYN", "PREMISE", "110100", false, "dynamical doublet-triplet splitting with protected light doublet (scenario A), formulated against the SM spectrum (G3, G5)");
        p("S11_ALG", "AUTHOR_DEFINITION", "111111", false, "operative S11 definition fixed by the author (AD-11)");
        // ---- P-specific and legacy register
        p("X12", "PREMISE", "111111", false, "spatial-carrier to Jordan-rank bridge; no SM datum (spatial dimension is not an SM datum)");
        p("X13", "CONVENTION", "111111", false, "embedding unit; orbit-invariant (claims recorded ORBIT_INVARIANT)");
        p("X11", "CONVENTION", "111111", false, "natively resolved (NATIVE_RESOLUTION); residual choice exchanged by a native symmetry");
        p("X15", "CONVENTION", "111111", false, "natively resolved (NATIVE_RESOLUTION)");
        p("X19", "CONVENTION", "111111", false, "natively resolved (NATIVE_RESOLUTION)");
        p("X24", "CONVENTION", "111111", false, "scalar extension of the coefficient field; Galois-invariant choice");
        p("X26", "PREMISE", "111111", false, "kinetic positivity of scenario coefficients; uniform, no SM datum");
        p("X1a", "PREMISE", "111111", false, "count / Regge locality (dynamics, author PROVISIONAL); uniform");
        p("X1b", "PREMISE", "111111", false, "symbolic couplings; uniform");
        p("X2", "PREMISE", "111111", false, "measure M1; uniform");
        p("X3", "PREMISE", "111111", false, "Euclidean Gram positivity alpha > 7/12 (author PROVISIONAL); fixed by positive-definiteness, not by an SM datum");
        p("X4", "CONVENTION", "111111", false, "symbolic lattice scale (author ADOPTED)");
        p("X5", "PREMISE", "110100", false, "one taste selected out of 16 to obtain one family (G3, G5)");
        p("X6", "PREMISE", "111111", false, "product fluctuation base; base-independent (B3 theorem)");
        p("X7a", "PREMISE", "100100", false, "hypercharge ray selected to match SM hypercharge (G2, G3, G5)");
        p("X7b", "CONVENTION", "111111", false, "sigma sign: the two signs are exchanged by a native symmetry");
        p("X8", "PREMISE", "100110", false, "family number '3' as an input (G2, G3)");
        p("X9", "PREMISE", "111111", false, "Casimir sign fixed by the spin structure; uniform");
    }

    /** Base id of an EXT node id: strips "X." and a trailing ".Pk". */
    public static String base(String ext) { String s = ext.startsWith("X.") ? ext.substring(2) : ext; return s.matches(".*\\.P[0-9]+$") ? s.substring(0, s.lastIndexOf('.')) : s; }
    /** Class of an EXT premise, or null when unclassified (a violation). */
    public static String classOf(String ext) { if (ext.equals("X.X23a.P7")) return "AUTHOR_DEFINITION"; P x = BY.get(base(ext)); if (x == null) return null; return classify(x.type, x.g); }
    public static String classify(String type, boolean[] g) { if (type.equals("AUTHOR_DEFINITION") || type.equals("CONVENTION")) return type; for (boolean b : g) if (!b) return "TARGET_SHAPED"; return "GENERIC"; }
    public static boolean provisional(String ext) { P x = BY.get(base(ext)); return x != null && x.provisional; }
    public static String argument(String ext) { if (ext.equals("X.X23a.P7")) return "author definition AD-1 (interpolation on P7)"; P x = BY.get(base(ext)); return x == null ? "UNCLASSIFIED" : x.arg; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return "------"; StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }
    public static int classIndex(String c) { return c == null ? -1 : Arrays.asList(CLASSES).indexOf(c); }

    /**
     * T4503, T4510, T4630 ({@code CCDRFinitePath.premise-classes-79}). Input [mode] (0 counts, 1 per-premise rows). Rows:
     * <pre>
     * mode 0: [#EXT, #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified (0), #provisional-class, #author-enabled with class TARGET_SHAPED (0),
     *          #classes that change if G1..G6 were ignored for non-PREMISE flags (0), T-COLL is TARGET_SHAPED (1), A3 TARGET_SHAPED (1), A1 GENERIC (1)]
     * mode 1: per EXT in sorted order: [index, class index, G1..G6, provisional]
     * </pre>
     */
    public static RationalMatrix premiseClasses79(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session79TypedGraph.spec(); List<String> ext = new ArrayList<>(new TreeSet<>(g.ext)); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, prov = 0, authTs = 0, flip = 0; Set<String> au = g.author();
            for (String e : ext) { String k = classOf(e); if (k == null) { un++; continue; } c[classIndex(k)]++; if (provisional(e)) prov++; if (au.contains(e) && k.equals("TARGET_SHAPED")) authTs++;
                P x = BY.get(base(e)); if (x != null && !x.type.equals("PREMISE")) { boolean[] all = new boolean[6]; Arrays.fill(all, true); if (!classify(x.type, all).equals(classify(x.type, x.g))) flip++; } }
            out.add(Session71TypedGraph.row(ext.size(), c[0], c[1], c[2], c[3], un, prov, authTs, flip, "TARGET_SHAPED".equals(classOf("X.T_COLL.P7")) ? 1 : 0, "TARGET_SHAPED".equals(classOf("X.A3.P7")) ? 1 : 0, "GENERIC".equals(classOf("X.A1.P7")) ? 1 : 0)); }
        else for (int i = 0; i < ext.size(); i++) { String e = ext.get(i); long[] r = new long[9]; r[0] = i; r[1] = classIndex(classOf(e)); String f = features(e); for (int j = 0; j < 6; j++) r[2 + j] = f.charAt(j) == '1' ? 1 : 0; r[8] = provisional(e) ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
