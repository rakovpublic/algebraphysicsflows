package mathematics.numbers;

import mathematics.linear.RationalMatrix;

/**
 * Exact inertia of a symmetric rational matrix, by congruence diagonalization.
 *
 * <p>A one-by-one pivot is used when a remaining diagonal entry is nonzero.
 * A remaining block whose diagonal vanishes but which still has a nonzero
 * off-diagonal entry is a hyperbolic plane and contributes one positive and
 * one negative direction. Sylvester's law says the resulting triple
 * {@code (n+, n-, n0)} is independent of the pivot order.</p>
 *
 * <p>This is not the same algorithm as symmetric elimination that treats an
 * off-diagonal entry as a one-by-one pivot. That procedure divides by zero on
 * the Killing matrix of {@code sl(2,R)} in the standard basis
 * {@code [[8,0,0],[0,0,4],[0,4,0]]}.</p>
 */
public final class RationalSymmetricInertia {
    private RationalSymmetricInertia() {}

    /** @return {@code {n+, n-, n0}} */
    public static int[] of(RationalMatrix matrix) {
        if (matrix.rows() != matrix.columns()) {
            throw new IllegalArgumentException("Inertia requires a square matrix");
        }
        int n = matrix.rows();
        Rational[][] a = new Rational[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!matrix.get(i, j).equals(matrix.get(j, i))) {
                    throw new IllegalArgumentException("Inertia requires a symmetric matrix");
                }
                a[i][j] = matrix.get(i, j);
            }
        }
        boolean[] gone = new boolean[n];
        int positive = 0;
        int negative = 0;
        int left = n;
        while (left > 0) {
            int pivot = -1;
            for (int i = 0; i < n; i++) {
                if (!gone[i] && a[i][i].signum() != 0) {
                    pivot = i;
                    break;
                }
            }
            if (pivot >= 0) {
                if (a[pivot][pivot].signum() > 0) positive++;
                else negative++;
                Rational piv = a[pivot][pivot];
                for (int k = 0; k < n; k++) {
                    if (gone[k] || k == pivot || a[k][pivot].signum() == 0) continue;
                    Rational factor = a[k][pivot].divide(piv);
                    for (int l = 0; l < n; l++) {
                        if (gone[l]) continue;
                        a[k][l] = a[k][l].subtract(factor.multiply(a[pivot][l]));
                    }
                }
                for (int l = 0; l < n; l++) {
                    a[pivot][l] = Rational.ZERO;
                    a[l][pivot] = Rational.ZERO;
                }
                gone[pivot] = true;
                left--;
                continue;
            }
            int i = -1;
            int j = -1;
            for (int r = 0; r < n && i < 0; r++) {
                if (gone[r]) continue;
                for (int c = r + 1; c < n; c++) {
                    if (gone[c]) continue;
                    if (a[r][c].signum() != 0) {
                        i = r;
                        j = c;
                        break;
                    }
                }
            }
            if (i < 0) break;
            positive++;
            negative++;
            Rational alpha = a[i][j];
            Rational[] rowI = a[i].clone();
            Rational[] rowJ = a[j].clone();
            for (int k = 0; k < n; k++) {
                if (gone[k] || k == i || k == j) continue;
                Rational bi = rowI[k];
                Rational bj = rowJ[k];
                if (bi.signum() == 0 && bj.signum() == 0) continue;
                Rational biOver = bi.divide(alpha);
                Rational bjOver = bj.divide(alpha);
                for (int l = 0; l < n; l++) {
                    if (gone[l] || l == i || l == j) continue;
                    a[k][l] = a[k][l].subtract(bjOver.multiply(rowI[l])).subtract(biOver.multiply(rowJ[l]));
                }
            }
            for (int l = 0; l < n; l++) {
                a[i][l] = Rational.ZERO;
                a[l][i] = Rational.ZERO;
                a[j][l] = Rational.ZERO;
                a[l][j] = Rational.ZERO;
            }
            gone[i] = true;
            gone[j] = true;
            left -= 2;
        }
        return new int[]{positive, negative, left};
    }
}
