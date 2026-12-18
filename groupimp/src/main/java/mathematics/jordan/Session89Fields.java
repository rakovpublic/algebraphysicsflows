package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 89 Blocks E and F (T6291-T6330): field terminals computed from the fold-reflection transport certificates (Session89Local) and the graded edge data
 * (Session88Clifford.graded), and the family layer: C_ext (Ext^1 of the graded edge modules), C_label (Session 88 classification, regression) and the cascade-history
 * carrier (ordered DF-WITT histories at a label, their equivalence by target edge and their frame dependence). No family count is used or produced by declaration.
 */
public final class Session89Fields {
    private Session89Fields() {}
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { return Session89Cascade.last(m, tag, c); }
    private static Session88Clifford.Graded G;
    static synchronized Session88Clifford.Graded graded() { if (G != null) return G; Session89Local.Edge e = Session89Local.ref(false); G = Session88Clifford.graded(e.px, e.py); return G; }

    /** X_GAUGE label codes: 0 CONNECTION_DERIVED[scope], 1 CONNECTION_NO_GO_SCOPED[label-edge fold transport], 2 TRANSPORT_MAP_ONLY. */
    static int gaugeCode() { RationalMatrix ft = Session89Local.foldTransport89(Session89Local.EMPTY), sl = Session89Local.spinLift89(Session89Local.EMPTY), hol = Session89Local.holonomy89(Session89Local.EMPTY);
        boolean choiceDep = at(ft, 36291, 2) == at(ft, 36291, 1) && at(ft, 36291, 2) > 0 && at(ft, 36291, 3) > 0, projective = at(sl, 6293, 7) == 1, blocked = at(hol, 6299, 4) == 2;
        return (choiceDep || blocked) ? 1 : projective ? 2 : 0; }
    /**
     * T6294, T6299 ({@code CCDRFinitePath.gauge-terminal-89}). Input []. [6294, X_GAUGE label (0 CONNECTION_DERIVED, 1 CONNECTION_NO_GO_SCOPED, 2 TRANSPORT_MAP_ONLY), transport choice dependent on the edge (twisted pair, all oriented edges),
     * Spin lift projective (Z2), holonomy on S88 triangles blocked, trivial identity witness exists (1), non-trivial holonomy certified on a cycle (0)].
     */
    public static RationalMatrix gaugeTerminal89(RationalVector v) { noArg(ints(v, "gauge-terminal-89 takes []"), "gauge-terminal-89"); return tableOf(t -> { RationalMatrix ft = Session89Local.foldTransport89(Session89Local.EMPTY), sl = Session89Local.spinLift89(Session89Local.EMPTY), hol = Session89Local.holonomy89(Session89Local.EMPTY);
        t.row(6294, gaugeCode(), at(ft, 36291, 2) == at(ft, 36291, 1), at(sl, 6293, 7) == 1, at(hol, 6299, 4) == 2, 1, 0); }); }
    /**
     * T6295, T6302 ({@code CCDRFinitePath.selb-terminal-89}). Input []. Reference edge graded data [6295, dim N, dim Q = L_x/N, dim of the ideal acting on N, dim of the ideal acting on Q, 6y(N), 6y(Q), extension non-split over h,
     * SEL_B^alg label (1 CONDITIONAL[SEL_B field content; graded pieces native]), SEL_B^Lorentz label (2 BLOCKED_WITH_EXACT_REASON: no Lorentz structure in B89)].
     */
    public static RationalMatrix selbTerminal89(RationalVector v) { noArg(ints(v, "selb-terminal-89 takes []"), "selb-terminal-89"); return Session77Base.cached("s89selb", () -> { Session69Certificates.Table t = table(); Session88Clifford.Graded g = graded();
        int dn = g.idealOnN >= 0 ? g.idealDims[g.idealOnN] : 0, dq = g.idealOnQ >= 0 ? g.idealDims[g.idealOnQ] : 0; t.row(6295, g.n, g.qd, dn, dq, g.y6N, g.y6Q, !g.splitH, 1, 2); return t.matrix(); }); }
    /**
     * T6296, T6300, T6301, T6302 ({@code CCDRFinitePath.higgs-terminal-89}). Input []. [6296, dim Q, Q carries the rank-one ideal (doublet candidate, 1/0), scalar field carrier constructed (0), Lorentz transformation law (0),
     * Higgs label (4 NOT_DERIVED)]; [16300, X_TENSOR^Lorentz label (2 BLOCKED_WITH_EXACT_REASON)]; [26301, Yukawa label (4 NOT_DERIVED, AD-77)]; [36302, N carries the rank-two ideal (1/0), doublet-triplet field statement (4 NOT_DERIVED)].
     */
    public static RationalMatrix higgsTerminal89(RationalVector v) { noArg(ints(v, "higgs-terminal-89 takes []"), "higgs-terminal-89"); return Session77Base.cached("s89higgs", () -> { Session69Certificates.Table t = table(); Session88Clifford.Graded g = graded();
        int dq = g.idealOnQ >= 0 ? g.idealDims[g.idealOnQ] : 0, dn = g.idealOnN >= 0 ? g.idealDims[g.idealOnN] : 0; t.row(6296, g.qd, dq == 3, 0, 0, 4); t.row(16300, 2); t.row(26301, 4); t.row(36302, dn == 8, 4); return t.matrix(); }); }
    /**
     * T6297, T6298, T6303 ({@code CCDRFinitePath.graded-transport-89}). Input []. Reference oriented edge, fold transport tau: [6297, tau|N = id, tau(L_x) = L_y, induced Q_x -&gt; Q_y has rank dim Q];
     * Ext data [16298, dim Ext^1_h(Q, N), dim Ext^1_lc(Q, N), hermitian complement l_c-invariant]; S+ Peirce filtration at x [26303, rank P1, rank P1/2, rank P0].
     */
    public static RationalMatrix gradedTransport89(RationalVector v) { noArg(ints(v, "graded-transport-89 takes []"), "graded-transport-89"); return Session77Base.cached("s89gt", () -> { Session69Certificates.Table t = table(); RationalMatrix ft = Session89Local.foldTransport89(Session89Local.EMPTY);
        Session88Clifford.Graded g = graded(); t.row(6297, at(ft, 6291, 4), at(ft, 6291, 2), at(ft, 6291, 5) == 1 ? g.qd : 0); t.row(16298, g.ext1, g.ext1c, g.hermComplementLcInvariant);
        Session89Local.Edge e = Session89Local.ref(false); t.row(26303, Qi.rank(e.a.peirce.p1), Qi.rank(e.a.peirce.pHalf), Qi.rank(e.a.peirce.p0)); return t.matrix(); }); }

    // ================================================================== family (T6311-T6330)
    /**
     * T6311-T6313, T6320 ({@code CCDRFinitePath.fam-cext-89}). Input []. C_ext = extensions 0 -&gt; N -&gt; E -&gt; Q -&gt; 0 of the graded edge modules over h (edge stabiliser) and over l_c (compact Levi):
     * [6311, dim N, dim Q, dim Ext^1_h(Q, N), split over h, dim Ext^1_lc(Q, N), split over l_c]; [16313, #non-split classes over l_c up to scale (0 if Ext^1_lc = 0, else -1 = projective space), Kostant/BWB dependence (1 = MODULO)].
     */
    public static RationalMatrix famCext89(RationalVector v) { noArg(ints(v, "fam-cext-89 takes []"), "fam-cext-89"); return Session77Base.cached("s89cext", () -> { Session69Certificates.Table t = table(); Session88Clifford.Graded g = graded();
        t.row(6311, g.n, g.qd, g.ext1, g.splitH, g.ext1c, g.splitLc); t.row(16313, g.ext1c == 0 ? 0 : -1, 1); return t.matrix(); }); }
    /** T6314, T6319, T6321, T6322 ({@code CCDRFinitePath.fam-label-89}). Input []. Session 88 classification regression [6314, S+ orbit size, #labels, #labels containing S+, max label multiplicity, irreducible bound, Ext underdetermined]; Betti [16322, degree, count]. */
    public static RationalMatrix famLabel89(RationalVector v) { noArg(ints(v, "fam-label-89 takes []"), "fam-label-89"); return tableOf(t -> { Session88Family.Cls c = Session88Family.classify(); t.row(6314, c.orbit, c.labels, c.labelsWithSplus, c.maxLabelMult, c.irrBound, c.extUnderdetermined);
        for (int i = 0; i < c.betti.length; i++) if (c.betti[i] > 0) t.row(16322, i, c.betti[i]); }); }
    /**
     * T6315-T6317 ({@code CCDRFinitePath.fam-history-89}). Input []. Ordered DF-WITT two-fold histories at the reference label x: [6315, #ordered histories (a != b), #distinct target labels, #histories per target (order only), all targets A1];
     * frame dependence (f_0, f_1 replaced by f_0 + f_1, h(f_1,f_1) f_0 - h(f_0,f_0) f_1: another h-orthogonal frame of L_x) [16316, #target labels of the twisted frame, #shared with the untwisted frame];
     * common F [26317, W = S+ (x) F constructed (0), common F across sectors (0), history count used as dim F (0)].
     */
    public static RationalMatrix famHistory89(RationalVector v) { noArg(ints(v, "fam-history-89 takes []"), "fam-history-89"); return Session77Base.cached("s89fh", () -> { Session69Certificates.Table t = table(); RationalComplex[] px = Session89Cascade.refVertex(); Sp Lx = Session88Clifford.Lof(px);
        List<RationalComplex[]> f = Session89Cascade.wittFrame(px), ft = new ArrayList<>(f); RationalComplex na = Session88Clifford.hq(f.get(0), f.get(0)), nb = Session88Clifford.hq(f.get(1), f.get(1)); ft.set(0, Qi.add(f.get(0), f.get(1))); ft.set(1, Qi.sub(Qi.scale(f.get(0), nb), Qi.scale(f.get(1), na)));
        need(Qi.isZero(Session88Clifford.hq(ft.get(0), ft.get(1))), "rotated frame h-orthogonal"); List<Sp> T = labels(px, f, Lx), Tt = labels(px, ft, Lx); int hist = 0; boolean a1 = true; for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) if (a != b) hist++;
        for (Sp y : T) if (cap(Lx, y).dim() != 3) a1 = false; int shared = 0; for (Sp y : Tt) for (Sp z : T) if (Session89Local.sameSp(y, z)) shared++;
        t.row(6315, hist, T.size(), hist / Math.max(1, T.size()), a1); t.row(16316, Tt.size(), shared); t.row(26317, 0, 0, 0); return t.matrix(); }); }
    static RationalComplex RC(long p, long q) { return new RationalComplex(mathematics.numbers.Rational.of(p).divide(mathematics.numbers.Rational.of(q)), mathematics.numbers.Rational.ZERO); }
    static List<Sp> labels(RationalComplex[] px, List<RationalComplex[]> f, Sp Lx) { List<Sp> o = new ArrayList<>(); for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) { if (a == b) continue; RationalComplex[] m = Session89Cascade.dfWitt(f, a), n = Session89Cascade.dfWitt(f, b);
            RationalComplex[] py = Qi.apply(Qi.mul(Session89Local.gamma32(m), Session89Local.gamma32(n)), px); Sp y = Session88Clifford.Lof(py); boolean nw = true; for (Sp z : o) if (Session89Local.sameSp(z, y)) nw = false; if (nw) o.add(y); } return o; }
    /** [FAM] code: 2 = UNDERDETERMINED[C_ext u C_label] (history carrier NO_GO_SCOPED: frame dependent, no finite native multiplicity), 1 = NO_GO_SCOPED, 0 = DERIVED. */
    static int famCode() { RationalMatrix h = famHistory89(Session89Local.EMPTY); boolean frameDep = at(h, 16316, 2) < at(h, 16316, 1); boolean commonF = at(h, 26317, 1) == 1; if (commonF) return 0; return Session88Family.terminalCode() == 2 ? 2 : frameDep ? 1 : 2; }
    /** T6318, T6323 ({@code CCDRFinitePath.fam-terminal-89}). Input []. [6318, [FAM] code, history carrier frame dependent (1/0), common F constructed (0), declared counts used (0)]. */
    public static RationalMatrix famTerminal89(RationalVector v) { noArg(ints(v, "fam-terminal-89 takes []"), "fam-terminal-89"); return tableOf(t -> { RationalMatrix h = famHistory89(Session89Local.EMPTY); t.row(6318, famCode(), at(h, 16316, 2) < at(h, 16316, 1), 0, 0); }); }
}
