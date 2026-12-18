package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 86 Block F (T5786-T5795): Stream T consolidation under AD-58 (S-FRAME primary, S-EIG-M comparison, neither adopted) and AD-59 (no event grouping).
 * F2 (errata): the S85 TT-2 code 1 (TT_DERIVED) for S-FRAME is frame-dependent and is relabelled TT_CONDITIONAL[frame] (code 6); the S85 rows are preserved.
 * Nothing here edits HC, adds a transition edge into the structural graph, or uses U_ab, U_hat_ab, F_k or J_k as native.
 */
public final class Session86StreamT {
    private Session86StreamT() {}
    static final String[] READINGS = {"", "S-FRAME", "S-EIG-U", "S-EIG-M", "S-ISO", "S-AV", "S-BLOCK"};
    static final String[] FIELDS = {"n_enc", "n_geom", "n_large", "n_retrig", "N_events", "n_peaks"};
    /** S-FRAME selected direction (unit vector in the ambient frame) for the box M = diag(l^2/12) viewed in the frame R (columns = frame axes): argmin_a (R^T M R)_aa, first index on ties. */
    static Rational[] sframeDirection(long[] l, Rational[][] Rm) { int d = l.length; Rational[][] D = zeros(d, d); for (int i = 0; i < d; i++) D[i][i] = R(l[i] * l[i]).divide(R(12)); Rational[][] M = mul(mul(tr(Rm), D), Rm); int best = 0;
        for (int a = 1; a < d; a++) if (M[a][a].compareTo(M[best][best]) < 0) best = a; Rational[] v = new Rational[d]; for (int i = 0; i < d; i++) v[i] = Rm[i][best]; return v; }
    /**
     * stream-t-consolidate-86 (T5786-T5792). Per reading [5786, reading, S85 status, S85 TT-2 code, S86 TT-2 code (6 = TT_CONDITIONAL[frame]), single direction, n_geom min, n_geom max, AD-58 role (1 primary, 2 comparison, 0 historical), adopted (0)];
     * frame certificate [15786, box l = (1, 2, 3), S-FRAME direction in the standard frame equals that in the rotated frame (0 = frame-dependent), rotation (3/5, 4/5) in the (e1, e2) plane];
     * fields [5787, field index (n_enc, n_geom, n_large, n_retrig, N_events, n_peaks), kept separate (1), grouping maps (0, AD-59 NONE)];
     * TT-1 [5789, #G86 constructors with a Stream T codomain, #with a Stream T domain, native vertex -> region map exists (0)]; TT-5 [5790, status 3 BLOCKED (missing map: vertex -> region)];
     * FSB consistency [5791, FSB => NPU certified on all complexes, fold dictionary adopted (0), premise adopted (0)]; HC firewall [5792, HC edits (0), Stream T edges into the structural graph (0)];
     * overall [5795, Stream T code (S85 rule: 1 N_DERIVED, 2 N_READING_DEPENDENT, 3 N_PRESCRIBED_ONLY, 4 BLOCKED), unchanged from S85]. []
     */
    public static RationalMatrix streamTConsolidate86(RationalVector v) { noArg(ints(v, "stream-t-consolidate-86 takes []"), "stream-t-consolidate-86"); return Session77Base.cached("s86streamt", () -> { Session69Certificates.Table t = table();
        RationalMatrix s85 = Session85Transition.streamTTerminal85(new RationalVector(new Rational[0]));
        Rational c = R(3, 5), s = R(4, 5); Rational[][] Rot = {{c, s.negate(), R(0)}, {s, c, R(0)}, {R(0), R(0), R(1)}}; Rational[][] I = idm(3); long[] box = {1, 2, 3};
        Rational[] d0 = sframeDirection(box, I), d1 = sframeDirection(box, Rot); boolean same = Arrays.equals(d0, d1) || Arrays.equals(d0, neg(d1)); boolean frameDep = !same;
        for (int i = 0; i < s85.rows(); i++) { if (!s85.get(i, 0).equals(R(5540))) continue; int rd = s85.get(i, 1).numerator().intValue(); int tt2 = s85.get(i, 8).numerator().intValue(); int tt2new = (tt2 == 1 && frameDep) ? 6 : tt2;
            int role = rd == 1 ? 1 : (rd == 3 ? 2 : 0); t.row(5786, rd, s85.get(i, 2), tt2, tt2new, s85.get(i, 3), s85.get(i, 5), s85.get(i, 6), role, 0); }
        t.row(15786, 1, same, 3, 5);
        for (int f = 0; f < FIELDS.length; f++) t.row(5787, f, 1, 0);
        int cod = 0, dom = 0; for (String[] u : Session86Closure.UN) { if (u[1].equals("T_STREAM")) dom++; if (u.length > 2 && u[2].equals("T_STREAM")) cod++; } t.row(5789, cod, dom, 0); t.row(5790, 3);
        RationalMatrix fsb = Session86Selection.fsb86(new RationalVector(new Rational[0])); t.row(5791, Session86Selection.flag(fsb, 15699, 1) && Session86Selection.flag(fsb, 15699, 2), 0, 0);
        t.row(5792, 0, 0); t.row(5795, Session86Selection.row(s85, 15540, 1)); return t.matrix(); }); }
    static Rational[] neg(Rational[] v) { Rational[] o = new Rational[v.length]; for (int i = 0; i < v.length; i++) o[i] = v[i].negate(); return o; }
}
