package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.*;

/**
 * Supplied block-diagonal 16x16 consistency module for the DA/O gauge candidates.
 *
 * <p><b>This class does not derive a representation from the octonion algebra.</b>
 * It takes already-computed generators and places them in three disjoint blocks:
 * su(3) on indices 0..7, su(2) on indices 8..11, and u(1) on indices 12..15.
 * Because the blocks are disjoint, every cross-block commutator vanishes by
 * construction.  The vanishing is a consistency check of the supplied data, not
 * a derivation of a Standard Model gauge algebra and not a derivation of the
 * matter representation.</p>
 *
 * <p>The blocks act on a hand-chosen 16-dimensional space, not on the
 * 8-dimensional octonion module used by {@link OctonionDerivationAlgebra}.  No
 * embedding of this 16-dimensional module into the Two-Tier algebra is
 * constructed here, and none should be inferred.</p>
 */
public final class RationalOctonionRepresentationLift {
    private RationalOctonionRepresentationLift(){}

    /**
     * Places supplied 8x8 su(3) generators in the first block of a 16x16 matrix.
     * The remaining two blocks are zero.  No derivation is performed.
     */
    public static List<RationalMatrix> liftSu3(List<RationalMatrix> basis) {
        List<RationalMatrix> lifted = new ArrayList<>();
        for (RationalMatrix m : basis) {
            Rational[][] entries = new Rational[16][16];
            for (int r = 0; r < 16; r++) Arrays.fill(entries[r], Rational.ZERO);
            
            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    entries[r][c] = m.get(r, c);
                }
            }
            lifted.add(new RationalMatrix(entries));
        }
        return lifted;
    }

    /**
     * Places supplied 4x4 su(2) adjoint generators in the middle block of a
     * 16x16 matrix.  No derivation is performed.
     */
    public static List<RationalMatrix> liftSu2(List<RationalMatrix> gens) {
        List<RationalMatrix> lifted = new ArrayList<>();
        for (RationalMatrix m : gens) {
            Rational[][] entries = new Rational[16][16];
            for (int r = 0; r < 16; r++) Arrays.fill(entries[r], Rational.ZERO);
            
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    entries[r+8][c+8] = m.get(r, c);
                }
            }
            lifted.add(new RationalMatrix(entries));
        }
        return lifted;
    }

    /**
     * Places a supplied 2x2 u(1) phase generator in the last block of a 16x16
     * matrix.  No derivation is performed.
     */
    public static RationalMatrix liftU1(RationalMatrix m) {
        Rational[][] entries = new Rational[16][16];
        for (int r = 0; r < 16; r++) Arrays.fill(entries[r], Rational.ZERO);
        
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                entries[r+12][c+12] = m.get(r, c);
            }
        }
        return new RationalMatrix(entries);
    }
}
