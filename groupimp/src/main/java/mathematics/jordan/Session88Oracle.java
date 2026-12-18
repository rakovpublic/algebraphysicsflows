package mathematics.jordan;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/**
 * Session 88 post-hash ORACLE (T6025, T6093, T6103). This is the only Session 88 class that calls BiCayleyStandardModelChain.get() (the Session 86 fixed coordinate pair):
 * it is used after the Session 88 flow hashes are written, as a regression that the general flow code reproduces the committed Session 86 flow hashes at the S86 pair.
 * It is not registered as an operation and never feeds the P*-driven flow or the comparator.
 */
public final class Session88Oracle {
    private Session88Oracle() {}
    /** sha256 of S86 tables 0..7 recomputed by Session88Flow.flowOf at the S86 fixed pair. */
    public static String[] s86Regression() { long fam86 = Session86Selection.row(Session86Family.famTerminal86(new RationalVector(new Rational[0])), 5735, 1); Session88Flow.Tables t = Session88Flow.flowOf(BiCayleyStandardModelChain.get(), fam86, -1, 0);
        String[] o = new String[8]; for (int i = 0; i < 8; i++) o[i] = Session88Flow.sha256(Session88Flow.str(t.t.get(i))); return o; }
    /** Session 86 committed flow hashes (Session86Flow.outputHashes, unchanged code). */
    public static String[] s86Committed() { return Session86Flow.outputHashes(); }
}
