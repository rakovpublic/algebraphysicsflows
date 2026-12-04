package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact real-form classification of a three-dimensional Lie algebra.
 *
 * <p>Over a field of characteristic zero, a three-dimensional Lie algebra is
 * simple if and only if its Killing form is non-degenerate. The two real forms
 * are then distinguished by Sylvester inertia:</p>
 *
 * <ul>
 *   <li>compact {@code su(2)}: {@code (n+, n-, n0) = (0, 3, 0)};</li>
 *   <li>split {@code sl(2,R)}: {@code (n+, n-, n0) = (2, 1, 0)}.</li>
 * </ul>
 *
 * <p>A split real form is not a compact {@code su(2)}. A degenerate Killing
 * form is not semisimple. The classifier checks skew-symmetry and the Jacobi
 * identity before reading the inertia, so a raw trilinear symbol with a
 * convenient signature is not accepted.</p>
 */
public final class ThreeDimensionalLieAlgebra {
    private ThreeDimensionalLieAlgebra() {}

    public enum RealForm {
        COMPACT_SU2,
        SPLIT_SL2R,
        NON_SEMISIMPLE,
        NOT_A_LIE_ALGEBRA,
        NOT_THREE_DIMENSIONAL
    }

    public static final class Classification {
        public final RealForm form;
        public final int[] killingInertia;

        Classification(RealForm form, int[] killingInertia) {
            this.form = form;
            this.killingInertia = killingInertia.clone();
        }
    }

    public static Classification inspect(Rational[][][] structure) {
        if (structure == null || structure.length != 3) {
            return new Classification(RealForm.NOT_THREE_DIMENSIONAL, new int[]{0, 0, 0});
        }
        for (int i = 0; i < 3; i++) {
            if (structure[i] == null || structure[i].length != 3) {
                return new Classification(RealForm.NOT_THREE_DIMENSIONAL, new int[]{0, 0, 0});
            }
            for (int j = 0; j < 3; j++) {
                if (structure[i][j] == null || structure[i][j].length != 3) {
                    return new Classification(RealForm.NOT_THREE_DIMENSIONAL, new int[]{0, 0, 0});
                }
            }
        }
        if (!skewSymmetric(structure) || !jacobi(structure)) {
            return new Classification(RealForm.NOT_A_LIE_ALGEBRA, new int[]{0, 0, 0});
        }
        int[] inertia = RationalSymmetricInertia.of(killingMatrix(structure));
        if (inertia[2] != 0) return new Classification(RealForm.NON_SEMISIMPLE, inertia);
        if (inertia[0] == 0 && inertia[1] == 3) return new Classification(RealForm.COMPACT_SU2, inertia);
        if (inertia[0] == 2 && inertia[1] == 1) return new Classification(RealForm.SPLIT_SL2R, inertia);
        return new Classification(RealForm.NON_SEMISIMPLE, inertia);
    }

    /**
     * Classify the Lie subalgebra spanned by three ambient generators, or report
     * that they do not span a closed three-dimensional Lie algebra.
     */
    public static Classification fromAmbient(Rational[][][] structure, List<RationalVector> generators) {
        if (generators == null || generators.size() != 3) {
            return new Classification(RealForm.NOT_THREE_DIMENSIONAL, new int[]{0, 0, 0});
        }
        int ambient = structure.length;
        for (RationalVector generator : generators) {
            if (generator.dimension() != ambient) {
                return new Classification(RealForm.NOT_THREE_DIMENSIONAL, new int[]{0, 0, 0});
            }
        }
        if (rank(generators) < 3) {
            return new Classification(RealForm.NOT_THREE_DIMENSIONAL, new int[]{0, 0, 0});
        }
        Rational[][][] local = new Rational[3][3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                RationalVector bracket = bracket(structure, generators.get(i), generators.get(j));
                if (rank(append(generators, bracket)) != 3) {
                    return new Classification(RealForm.NOT_A_LIE_ALGEBRA, new int[]{0, 0, 0});
                }
                RationalVector coordinates = coordinates(generators, bracket);
                for (int e = 0; e < 3; e++) local[i][j][e] = coordinates.get(e);
            }
        }
        return inspect(local);
    }

    public static RationalMatrix killingMatrix(Rational[][][] structure) {
        int d = structure.length;
        Rational[][] values = new Rational[d][d];
        for (int a = 0; a < d; a++) {
            for (int b = 0; b < d; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < d; c++) {
                    for (int e = 0; e < d; e++) {
                        if (structure[a][c][e].signum() != 0 && structure[b][e][c].signum() != 0) {
                            sum = sum.add(structure[a][c][e].multiply(structure[b][e][c]));
                        }
                    }
                }
                values[a][b] = sum;
            }
        }
        return new RationalMatrix(values);
    }

    private static boolean skewSymmetric(Rational[][][] structure) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    if (structure[i][j][k].add(structure[j][i][k]).signum() != 0) return false;
                }
            }
        }
        return true;
    }

    private static boolean jacobi(Rational[][][] structure) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    Rational[] sum = nested(structure, i, j, k);
                    addScaled(sum, nested(structure, j, k, i), Rational.ONE);
                    addScaled(sum, nested(structure, k, i, j), Rational.ONE);
                    for (Rational value : sum) if (value.signum() != 0) return false;
                }
            }
        }
        return true;
    }

    /** Coordinates of {@code [e_i, [e_j, e_k]]}. */
    private static Rational[] nested(Rational[][][] structure, int i, int j, int k) {
        Rational[] inner = structure[j][k];
        Rational[] result = new Rational[]{Rational.ZERO, Rational.ZERO, Rational.ZERO};
        for (int t = 0; t < 3; t++) {
            if (inner[t].signum() == 0) continue;
            for (int e = 0; e < 3; e++) {
                result[e] = result[e].add(inner[t].multiply(structure[i][t][e]));
            }
        }
        return result;
    }

    private static void addScaled(Rational[] target, Rational[] extra, Rational scale) {
        for (int i = 0; i < target.length; i++) target[i] = target[i].add(scale.multiply(extra[i]));
    }

    private static RationalVector bracket(Rational[][][] structure, RationalVector x, RationalVector y) {
        int n = structure.length;
        Rational[] result = new Rational[n];
        Arrays.fill(result, Rational.ZERO);
        for (int a = 0; a < n; a++) {
            if (x.get(a).signum() == 0) continue;
            for (int b = 0; b < n; b++) {
                if (y.get(b).signum() == 0) continue;
                Rational coeff = x.get(a).multiply(y.get(b));
                for (int e = 0; e < n; e++) {
                    if (structure[a][b][e].signum() != 0) {
                        result[e] = result[e].add(coeff.multiply(structure[a][b][e]));
                    }
                }
            }
        }
        return new RationalVector(result);
    }

    private static RationalVector coordinates(List<RationalVector> basis, RationalVector vector) {
        int d = basis.size();
        int n = vector.dimension();
        Rational[][] gram = new Rational[d][d];
        Rational[] rhs = new Rational[d];
        for (int i = 0; i < d; i++) {
            RationalVector left = basis.get(i);
            for (int j = 0; j < d; j++) {
                Rational sum = Rational.ZERO;
                RationalVector right = basis.get(j);
                for (int r = 0; r < n; r++) sum = sum.add(left.get(r).multiply(right.get(r)));
                gram[i][j] = sum;
            }
            Rational sum = Rational.ZERO;
            for (int r = 0; r < n; r++) sum = sum.add(left.get(r).multiply(vector.get(r)));
            rhs[i] = sum;
        }
        return new RationalMatrix(gram).inverse().multiply(new RationalVector(rhs));
    }

    private static int rank(List<RationalVector> vectors) {
        Rational[][] rows = new Rational[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) {
            RationalVector vector = vectors.get(i);
            Rational[] row = new Rational[vector.dimension()];
            for (int j = 0; j < row.length; j++) row[j] = vector.get(j);
            rows[i] = row;
        }
        return new RationalMatrix(rows).rank();
    }

    private static List<RationalVector> append(List<RationalVector> span, RationalVector extra) {
        List<RationalVector> all = new ArrayList<RationalVector>(span);
        all.add(extra);
        return all;
    }
}
