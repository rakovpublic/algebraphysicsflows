package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.io.Serializable;

/**
 * Session 96 typed result (AD-167, Rules 141/143): the candidate fold direction extracted from an {@link OccupancyTensor}. Line, orientation and dynamics are three separate claims:
 * line = LINE when the minimum eigenvalue is simple (unoriented, an element of RP^(n-1)), NO_SELECTION otherwise (no tie-breaking); orientation = NOT_DETERMINED (the reflection I - 2P fixes U and
 * reverses every representative, so no O(n)-equivariant sign exists); dynamics = UPDATE_LAW_ABSENT (the source supplies no state update U_lambda linking the eigenline to the fold event).
 */
public final class FoldDirection implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int LINE = 1, NO_SELECTION = 0;
    public static final int ORIENTATION_NOT_DETERMINED = 0;
    public static final int UPDATE_LAW_ABSENT = 0;
    final int n, multiplicity, selection, orientation = ORIENTATION_NOT_DETERMINED, dynamics = UPDATE_LAW_ABSENT, psd;
    final Rational[] interval, line; final Rational gapLo;
    FoldDirection(int n, int multiplicity, Rational[] interval, Rational gapLo, Rational[] line, int psd) { this.n = n; this.multiplicity = multiplicity; this.interval = interval; this.gapLo = gapLo; this.line = line; this.psd = psd; this.selection = multiplicity == 1 ? LINE : NO_SELECTION; }
    /** Session 97 predicate (replaces the S96 x -&gt; true carrier rule): multiplicity in 1..n, LINE iff simple minimum, a line has n non-trivial coordinates, orientation and dynamics stay undetermined. */
    public static boolean valid(FoldDirection d) { if (d == null || d.n < 2 || d.multiplicity < 1 || d.multiplicity > d.n || d.interval == null || d.gapLo == null || d.gapLo.signum() < 0) return false;
        if ((d.selection == LINE) != (d.multiplicity == 1)) return false; if (d.selection == LINE) { if (d.line == null || d.line.length != d.n) return false; boolean nz = false; for (Rational x : d.line) nz |= x.signum() != 0; if (!nz) return false; }
        return d.orientation == ORIENTATION_NOT_DETERMINED && d.dynamics == UPDATE_LAW_ABSENT; }
    public int selection() { return selection; }
    /** Davis-Kahan admissible perturbation radius: ||E|| &lt;= gap / 2 gives sin(theta) &lt;= 2 ||E|| / gap (0 when NO_SELECTION). */
    public Rational admissibleRadius() { return selection == LINE ? gapLo.divide(Rational.of(2)) : Rational.ZERO; }
    /**
     * Certificate rows: [0, n, selection (1 LINE / 0 NO_SELECTION), multiplicity, lambda lo, lambda hi, gap lower bound, admissible radius, orientation status (0), dynamics status (0), PSD status];
     * [1, rational line vector components (n entries; zeros when the eigenvalue is irrational or degenerate)].
     */
    public RationalMatrix certificate() { int w = Math.max(11, n + 1); Rational[][] o = new Rational[2][w]; for (Rational[] r : o) java.util.Arrays.fill(r, Rational.ZERO);
        Rational[] r0 = {Rational.ZERO, Rational.of(n), Rational.of(selection), Rational.of(multiplicity), interval[0], interval[1], gapLo, admissibleRadius(), Rational.of(orientation), Rational.of(dynamics), Rational.of(psd)};
        System.arraycopy(r0, 0, o[0], 0, r0.length); o[1][0] = Rational.ONE; if (line != null) for (int i = 0; i < n; i++) o[1][1 + i] = line[i]; return new RationalMatrix(o); }
}
