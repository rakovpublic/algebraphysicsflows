package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Exact structure of the derivation algebra of the octonion algebra over Q.
 *
 * <p>The raw commutator bracket {@code ab-ba} on the 64-coordinate Dixon algebra is
 * closed but violates Jacobi, so it is not a Lie algebra. The mathematically correct
 * Lie object attached to an algebra is its derivation algebra. For the octonions this
 * is the compact real form of g2, of dimension 14. This class derives that statement
 * from the multiplication table instead of asserting it.</p>
 *
 * <p>Inner derivations are the standard combinations</p>
 * <pre>
 *   D(a,b) = [L_a,L_b] + [L_a,R_b] + [R_a,R_b],
 * </pre>
 * <p>with {@code L} and {@code R} the left and right multiplication operators. Every
 * such matrix is checked to satisfy the Leibniz rule on all 8x8 basis products. The
 * span of the 21 matrices {@code D(e_a,e_b)}, 1 &lt;= a &lt; b &lt;= 7, is checked to be
 * 14-dimensional, closed under the commutator, and to carry a negative-definite trace
 * form (compactness).</p>
 *
 * <p>The stabilizer of the unit imaginary octonion {@code l = e_4} is a Lie subalgebra
 * of dimension 8. With the inverse-trace-form Casimir its module eigenvalues are
 * derived, not assumed: the trace of the Casimir on the 8-dimensional octonion module
 * equals the dimension of the algebra, which forces six non-zero eigenvalues to sum to
 * eight, i.e. 4/3.</p>
 */
public final class OctonionDerivationAlgebra implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int N = 8;
    private static final OctonionDerivationAlgebra MODEL = compute();

    private final List<RationalMatrix> innerGenerators;
    private final List<RationalMatrix> basis;
    private final boolean everyInnerGeneratorIsADerivation;
    private final int spanDimension;
    private final boolean closed;
    private final boolean jacobi;
    private final boolean compact;
    private final Rational[][][] structureConstants;
    private final RationalMatrix traceForm;

    private final List<RationalMatrix> colorGenerators;
    private final int colorDimension;
    private final boolean colorClosed;
    private final boolean colorJacobi;
    private final boolean colorCompact;
    private final boolean colorIsAnIdeal;
    private final RationalMatrix colorTraceForm;
    private final RationalMatrix colorCasimir;
    private final List<Rational> colorCasimirEigenvalues;
    private final int colorCasimirZeroMultiplicity;
    private final int colorCasimirFundamentalMultiplicity;

    private OctonionDerivationAlgebra(List<RationalMatrix> innerGenerators, List<RationalMatrix> basis,
            boolean everyInnerGeneratorIsADerivation, int spanDimension, boolean closed, boolean jacobi,
            boolean compact, Rational[][][] structureConstants, RationalMatrix traceForm,
            List<RationalMatrix> colorGenerators, int colorDimension, boolean colorClosed, boolean colorJacobi,
            boolean colorCompact, boolean colorIsAnIdeal, RationalMatrix colorTraceForm,
            RationalMatrix colorCasimir, List<Rational> colorCasimirEigenvalues,
            int colorCasimirZeroMultiplicity, int colorCasimirFundamentalMultiplicity) {
        this.innerGenerators = Collections.unmodifiableList(innerGenerators);
        this.basis = Collections.unmodifiableList(basis);
        this.everyInnerGeneratorIsADerivation = everyInnerGeneratorIsADerivation;
        this.spanDimension = spanDimension;
        this.closed = closed;
        this.jacobi = jacobi;
        this.compact = compact;
        this.structureConstants = structureConstants;
        this.traceForm = traceForm;
        this.colorGenerators = Collections.unmodifiableList(colorGenerators);
        this.colorDimension = colorDimension;
        this.colorClosed = colorClosed;
        this.colorJacobi = colorJacobi;
        this.colorCompact = colorCompact;
        this.colorIsAnIdeal = colorIsAnIdeal;
        this.colorTraceForm = colorTraceForm;
        this.colorCasimir = colorCasimir;
        this.colorCasimirEigenvalues = Collections.unmodifiableList(colorCasimirEigenvalues);
        this.colorCasimirZeroMultiplicity = colorCasimirZeroMultiplicity;
        this.colorCasimirFundamentalMultiplicity = colorCasimirFundamentalMultiplicity;
    }

    public static OctonionDerivationAlgebra model() { return MODEL; }

    /** All 21 inner derivations {@code D(e_a,e_b)} with 1 &lt;= a &lt; b &lt;= 7. */
    public List<RationalMatrix> innerGenerators() { return innerGenerators; }
    /** A greedy exact basis of the span of the inner derivations. */
    public List<RationalMatrix> generators() { return basis; }
    public int dimension() { return spanDimension; }
    public boolean everyInnerGeneratorIsADerivation() { return everyInnerGeneratorIsADerivation; }
    public boolean closed() { return closed; }
    public boolean jacobi() { return jacobi; }
    public boolean compact() { return compact; }
    public Rational[][][] structureConstants() { return structureConstants; }
    public RationalMatrix traceForm() { return traceForm; }

    /** The eight derivations fixing {@code l = e_4}; these span the su(3) stabilizer. */
    public List<RationalMatrix> colorGenerators() { return colorGenerators; }
    public int colorDimension() { return colorDimension; }
    public boolean colorClosed() { return colorClosed; }
    public boolean colorJacobi() { return colorJacobi; }
    public boolean colorCompact() { return colorCompact; }
    /** False: g2 is simple, so the su(3) stabilizer is a subalgebra but not an ideal. */
    public boolean colorIsAnIdeal() { return colorIsAnIdeal; }
    public RationalMatrix colorTraceForm() { return colorTraceForm; }
    /** Inverse-trace-form quadratic Casimir acting on the 8-dimensional octonion module. */
    public RationalMatrix colorCasimir() { return colorCasimir; }
    public List<Rational> colorCasimirEigenvalues() { return colorCasimirEigenvalues; }
    public int colorCasimirZeroMultiplicity() { return colorCasimirZeroMultiplicity; }
    /** Multiplicity of the non-zero (fundamental-like) Casimir eigenvalue, expected 6. */
    public int colorCasimirFundamentalMultiplicity() { return colorCasimirFundamentalMultiplicity; }
    /** The non-zero Casimir eigenvalue on the octonion module, derived from Tr(C)=dim. */
    public Rational colorCasimirValue() {
        for (Rational eigenvalue : colorCasimirEigenvalues) {
            if (eigenvalue.signum() != 0) return eigenvalue;
        }
        throw new IllegalStateException("Casimir has no non-zero eigenvalue");
    }

    // ------------------------------------------------------------------ construction

    private static OctonionDerivationAlgebra compute() {
        List<RationalMatrix> inner = new ArrayList<RationalMatrix>();
        for (int a = 1; a <= 7; a++) {
            for (int b = a + 1; b <= 7; b++) {
                inner.add(RationalOctonionDerivations.innerDerivation(a, b));
            }
        }
        boolean derivation = true;
        RationalOctonion[] units = new RationalOctonion[N];
        for (int k = 0; k < N; k++) units[k] = unit(k);
        for (RationalMatrix generator : inner) {
            for (int x = 0; x < N && derivation; x++) {
                for (int y = 0; y < N && derivation; y++) {
                    RationalOctonion left = apply(generator, units[x].multiply(units[y]));
                    RationalOctonion right = apply(generator, units[x]).multiply(units[y])
                            .add(units[x].multiply(apply(generator, units[y])));
                    if (!left.equals(right)) derivation = false;
                }
            }
        }
        List<RationalMatrix> basis = independentBasis(inner);
        int dimension = basis.size();

        boolean closed = true;
        for (int a = 0; a < dimension && closed; a++) {
            for (int b = a + 1; b < dimension && closed; b++) {
                if (!inSpan(basis, commutator(basis.get(a), basis.get(b)))) closed = false;
            }
        }

        Rational[][][] f = structureConstants(basis);
        boolean jacobi = true;
        for (int a = 0; a < dimension && jacobi; a++) {
            for (int b = 0; b < dimension && jacobi; b++) {
                for (int c = 0; c < dimension && jacobi; c++) {
                    for (int d = 0; d < dimension && jacobi; d++) {
                        Rational sum = Rational.ZERO;
                        for (int e = 0; e < dimension; e++) {
                            sum = sum.add(f[a][b][e].multiply(f[e][c][d]))
                                     .add(f[b][c][e].multiply(f[e][a][d]))
                                     .add(f[c][a][e].multiply(f[e][b][d]));
                        }
                        if (sum.signum() != 0) jacobi = false;
                    }
                }
            }
        }

        RationalMatrix trace = traceForm(basis);
        boolean compact = negativeDefinite(trace);

        // su(3) stabilizer of l = e_4.
        List<RationalMatrix> color = new ArrayList<RationalMatrix>(
                RationalOctonionDerivations.su3StabilizerCandidates());
        int colorDim = color.size();
        boolean colorClosed = true;
        for (int a = 0; a < colorDim && colorClosed; a++) {
            for (int b = a + 1; b < colorDim && colorClosed; b++) {
                if (!inSpan(color, commutator(color.get(a), color.get(b)))) colorClosed = false;
            }
        }
        Rational[][][] colorF = structureConstants(color);
        boolean colorJacobi = true;
        for (int a = 0; a < colorDim && colorJacobi; a++) {
            for (int b = 0; b < colorDim && colorJacobi; b++) {
                for (int c = 0; c < colorDim && colorJacobi; c++) {
                    for (int d = 0; d < colorDim && colorJacobi; d++) {
                        Rational sum = Rational.ZERO;
                        for (int e = 0; e < colorDim; e++) {
                            sum = sum.add(colorF[a][b][e].multiply(colorF[e][c][d]))
                                     .add(colorF[b][c][e].multiply(colorF[e][a][d]))
                                     .add(colorF[c][a][e].multiply(colorF[e][b][d]));
                        }
                        if (sum.signum() != 0) colorJacobi = false;
                    }
                }
            }
        }
        RationalMatrix colorTrace = traceForm(color);
        boolean colorCompact = negativeDefinite(colorTrace);

        boolean ideal = true;
        for (RationalMatrix generator : basis) {
            for (RationalMatrix colorGenerator : color) {
                if (!inSpan(color, commutator(generator, colorGenerator))) ideal = false;
            }
        }

        RationalMatrix colorCasimir = casimir(color, colorTrace);
        List<Rational> eigenvalues = colorCasimir.rationalEigenvalues();
        int zeros = 0, fundamentals = 0;
        for (Rational eigenvalue : eigenvalues) {
            int multiplicity = colorCasimir.eigenvalueMultiplicity(eigenvalue);
            if (eigenvalue.signum() == 0) zeros += multiplicity;
            else fundamentals += multiplicity;
        }

        return new OctonionDerivationAlgebra(inner, basis, derivation, dimension, closed, jacobi,
                compact, f, trace, color, colorDim, colorClosed, colorJacobi, colorCompact, ideal,
                colorTrace, colorCasimir, eigenvalues, zeros, fundamentals);
    }

    // ------------------------------------------------------------------ exact helpers

    private static RationalOctonion unit(int index) {
        Rational[] coordinates = new Rational[N];
        Arrays.fill(coordinates, Rational.ZERO);
        coordinates[index] = Rational.ONE;
        return new RationalOctonion(coordinates);
    }

    private static RationalOctonion apply(RationalMatrix matrix, RationalOctonion value) {
        RationalVector image = matrix.multiply(
                new RationalVector(value.components().toArray(new Rational[0])));
        Rational[] coordinates = new Rational[N];
        for (int i = 0; i < N; i++) coordinates[i] = image.get(i);
        return new RationalOctonion(coordinates);
    }

    private static RationalMatrix commutator(RationalMatrix a, RationalMatrix b) {
        return a.multiply(b).add(b.multiply(a).scale(Rational.of(-1)));
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        Rational[][] rows = new Rational[N * N][matrices.size()];
        for (int k = 0; k < matrices.size(); k++) {
            for (int r = 0; r < N; r++) {
                for (int c = 0; c < N; c++) {
                    rows[r * N + c][k] = matrices.get(k).get(r, c);
                }
            }
        }
        return new RationalMatrix(rows);
    }

    private static List<RationalMatrix> independentBasis(List<RationalMatrix> candidates) {
        List<RationalMatrix> selected = new ArrayList<RationalMatrix>();
        int previous = 0;
        for (RationalMatrix candidate : candidates) {
            List<RationalMatrix> trial = new ArrayList<RationalMatrix>(selected);
            trial.add(candidate);
            int rank = flatten(trial).rank();
            if (rank > previous) {
                selected.add(candidate);
                previous = rank;
            }
        }
        return selected;
    }

    private static boolean inSpan(List<RationalMatrix> spanning, RationalMatrix candidate) {
        int baseRank = flatten(spanning).rank();
        List<RationalMatrix> trial = new ArrayList<RationalMatrix>(spanning);
        trial.add(candidate);
        return flatten(trial).rank() == baseRank;
    }

    /** Solve [T_a,T_b] = sum_c f[a][b][c] T_c exactly by normal equations. */
    private static Rational[][][] structureConstants(List<RationalMatrix> generators) {
        int count = generators.size();
        RationalMatrix design = flatten(generators);
        RationalMatrix gram = design.transpose().multiply(design);
        RationalMatrix inverse = gram.inverse();
        Rational[][][] f = new Rational[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalMatrix bracket = commutator(generators.get(a), generators.get(b));
                Rational[] coefficients = new Rational[count];
                Rational[][] column = new Rational[N * N][1];
                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) column[r * N + c][0] = bracket.get(r, c);
                }
                RationalMatrix right = design.transpose().multiply(new RationalMatrix(column));
                RationalMatrix solved = inverse.multiply(right);
                for (int c = 0; c < count; c++) coefficients[c] = solved.get(c, 0);
                f[a][b] = coefficients;
            }
        }
        return f;
    }

    private static RationalMatrix traceForm(List<RationalMatrix> generators) {
        int count = generators.size();
        Rational[][] entries = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                entries[a][b] = generators.get(a).multiply(generators.get(b)).trace();
            }
        }
        return new RationalMatrix(entries);
    }

    /**
     * Exact negative-definiteness: all leading principal minors of {@code -traceForm}
     * must be strictly positive.
     */
    private static boolean negativeDefinite(RationalMatrix form) {
        RationalMatrix negated = form.scale(Rational.of(-1));
        int n = negated.rows();
        for (int k = 1; k <= n; k++) {
            Rational[][] minor = new Rational[k][k];
            for (int r = 0; r < k; r++) {
                for (int c = 0; c < k; c++) minor[r][c] = negated.get(r, c);
            }
            if (new RationalMatrix(minor).determinant().signum() <= 0) return false;
        }
        return true;
    }

    /**
     * Quadratic Casimir {@code C = sum_{a,b} (G^{-1})_{ab} T_a T_b} with
     * {@code G_ab = Tr(T_a T_b)}. Its trace over a module equals the algebra dimension.
     */
    private static RationalMatrix casimir(List<RationalMatrix> generators, RationalMatrix traceForm) {
        RationalMatrix inverse = traceForm.inverse();
        RationalMatrix casimir = zero();
        for (int a = 0; a < generators.size(); a++) {
            for (int b = 0; b < generators.size(); b++) {
                Rational coefficient = inverse.get(a, b);
                if (coefficient.signum() == 0) continue;
                casimir = casimir.add(generators.get(a).multiply(generators.get(b)).scale(coefficient));
            }
        }
        return casimir;
    }

    private static RationalMatrix zero() {
        Rational[][] entries = new Rational[N][N];
        for (int r = 0; r < N; r++) Arrays.fill(entries[r], Rational.ZERO);
        return new RationalMatrix(entries);
    }
}
