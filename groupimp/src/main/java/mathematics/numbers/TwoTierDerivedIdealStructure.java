package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact structure of a rational Lie algebra arising in the Two-Tier
 * decomposition, with a complete audit of its centroid.
 *
 * <p>For a semisimple Lie algebra over a field of characteristic zero the
 * centroid is a commutative algebra.  The algebra is simple exactly when the
 * centroid is a field.  A positive field certificate is constructed as
 * follows: exhibit a centroid element {@code z} whose minimal polynomial is
 * irreducible of degree equal to {@code dim centroid}.  Then
 * {@code Q[z]} is a field of full centroid dimension, hence equal to the
 * centroid.  The irreducibility test is the complete exact Kronecker
 * enumeration in {@link PolynomialIrreducibility}; a bounded search is never
 * used as a proof.</p>
 *
 * <p>Conversely, if any centroid element has a reducible minimal polynomial,
 * then {@code Q[z]} already has zero divisors (or nilpotents), so the centroid
 * is not a field.  Non-trivial idempotents are recorded separately because
 * they split the Lie algebra into a direct sum of ideals.</p>
 *
 * <p>A semisimple algebra with a degree-{@code m} field centroid and dimension
 * {@code 3m} is a form of {@code sl(2)} over its centroid; its
 * complexification is {@code sl(2)^m}.  Such an algebra contains no
 * eight-dimensional simple subalgebra, so it admits no non-zero
 * homomorphism from {@code sl(3)}.  This statement is scoped to the algebra
 * analysed here; it does not assert anything about a larger ambient algebra
 * unless that algebra is explicitly a direct sum of such pieces.</p>
 */
public final class TwoTierDerivedIdealStructure {
    private TwoTierDerivedIdealStructure() {}

    public static final class Report {
        public final int dimension;
        public final int centreDimension;
        public final int derivedDimension;
        public final int secondDerivedDimension;
        public final int killingRank;
        public final int[] killingInertia;
        public final int radicalDimension;
        public final int nilradicalDimension;
        public final int centroidDimension;
        public final int centroidMinimalDegree;
        public final boolean centroidIsAField;
        public final boolean semisimple;
        public final boolean simple;
        public final boolean formOfSl2;
        public final boolean blocksAbstractSu3;
        public final String centroidMinimalPolynomial;
        public final boolean centroidClosedUnderProduct;
        public final boolean centroidCommutative;
        public final boolean centroidContainsIdentity;
        public final boolean centroidGeneratorSpansCentroid;
        public final PolynomialIrreducibility.Status centroidIrreducibility;
        public final GaugeEmbeddingStatus centroidFieldStatus;
        public final boolean hasNontrivialIdempotent;
        public final int idempotentImageDimension;
        public final String reason;

        Report(int dimension, int centreDimension, int derivedDimension, int secondDerivedDimension,
                int killingRank, int[] killingInertia, int radicalDimension, int nilradicalDimension,
                int centroidDimension, int centroidMinimalDegree, boolean centroidIsAField,
                boolean semisimple, boolean simple, boolean formOfSl2, boolean blocksAbstractSu3,
                String centroidMinimalPolynomial,
                boolean centroidClosedUnderProduct, boolean centroidCommutative,
                boolean centroidContainsIdentity, boolean centroidGeneratorSpansCentroid,
                PolynomialIrreducibility.Status centroidIrreducibility,
                GaugeEmbeddingStatus centroidFieldStatus,
                boolean hasNontrivialIdempotent, int idempotentImageDimension, String reason) {
            this.dimension = dimension;
            this.centreDimension = centreDimension;
            this.derivedDimension = derivedDimension;
            this.secondDerivedDimension = secondDerivedDimension;
            this.killingRank = killingRank;
            this.killingInertia = killingInertia.clone();
            this.radicalDimension = radicalDimension;
            this.nilradicalDimension = nilradicalDimension;
            this.centroidDimension = centroidDimension;
            this.centroidMinimalDegree = centroidMinimalDegree;
            this.centroidIsAField = centroidIsAField;
            this.semisimple = semisimple;
            this.simple = simple;
            this.formOfSl2 = formOfSl2;
            this.blocksAbstractSu3 = blocksAbstractSu3;
            this.centroidMinimalPolynomial = centroidMinimalPolynomial;
            this.centroidClosedUnderProduct = centroidClosedUnderProduct;
            this.centroidCommutative = centroidCommutative;
            this.centroidContainsIdentity = centroidContainsIdentity;
            this.centroidGeneratorSpansCentroid = centroidGeneratorSpansCentroid;
            this.centroidIrreducibility = centroidIrreducibility;
            this.centroidFieldStatus = centroidFieldStatus;
            this.hasNontrivialIdempotent = hasNontrivialIdempotent;
            this.idempotentImageDimension = idempotentImageDimension;
            this.reason = reason;
        }
    }

    public static Report analyze(Rational[][][] structure) {
        int dimension = structure.length;
        int centre = centreDimension(structure);
        int derived = derivedDimension(structure);
        int secondDerived = secondDerivedDimension(structure);
        RationalMatrix killing = ThreeDimensionalLieAlgebra.killingMatrix(structure);
        int killingRank = killing.rank();
        int[] inertia = RationalSymmetricInertia.of(killing);
        int radical = radicalDimension(structure, killing);
        boolean semisimple = killingRank == dimension;
        int nilradical = semisimple ? 0 : nilradicalDimension(structure, radical);
        List<RationalMatrix> centroid = centroidBasis(structure);
        CentroidAudit audit = auditCentroid(structure, centroid);

        boolean simple = semisimple && audit.field;
        boolean formOfSl2 = simple && audit.dimension > 0
                && dimension > 0 && dimension % audit.dimension == 0
                && dimension / audit.dimension == 3;
        boolean blocks = formOfSl2;

        String reason;
        if (formOfSl2) {
            reason = "semisimple of dimension " + dimension + " with centroid a degree-"
                    + audit.dimension + " field. It is three-dimensional over that field, hence a "
                    + "form of sl(2). Its complexification is sl(2)^" + audit.dimension
                    + ", so no eight-dimensional simple sl(3) embeds.";
        } else if (semisimple && audit.fieldStatus == GaugeEmbeddingStatus.FALSIFIED) {
            reason = "semisimple but the centroid is not a field: a centroid element has a reducible "
                    + "minimal polynomial, so the centroid has zero divisors or nilpotents. "
                    + (audit.hasIdempotent
                        ? "A non-trivial idempotent gives an ideal of dimension "
                          + audit.idempotentDimension + " and a complementary ideal."
                        : "The ideal was not split further here.");
        } else if (semisimple && audit.field) {
            reason = "semisimple but the dimension is not three times the centroid degree; "
                    + "the sl(2)-form criterion does not apply.";
        } else if (!semisimple) {
            reason = "Killing rank " + killingRank + " is less than " + dimension
                    + "; radical dimension " + radical + ". No Levi factor was identified.";
        } else {
            reason = "semisimple; the centroid field question is unresolved "
                    + "(centroid dimension " + audit.dimension + ", generator degree "
                    + audit.generatorDegree + ").";
        }

        return new Report(dimension, centre, derived, secondDerived, killingRank, inertia, radical, nilradical,
                audit.dimension, audit.generatorDegree, audit.field, semisimple, simple, formOfSl2, blocks,
                audit.generatorPolynomial == null ? "" : audit.generatorPolynomial.toString(),
                audit.closed, audit.commutative, audit.identity, audit.generatorSpans,
                audit.irreducibility, audit.fieldStatus, audit.hasIdempotent, audit.idempotentDimension,
                reason);
    }

    /** Structure constants of the subalgebra spanned by {@code basis} inside {@code fs}. */
    public static Rational[][][] structureOn(Rational[][][] fs, List<RationalVector> basis) {
        int n = basis.size();
        int d = fs.length;
        Rational[][] vectors = new Rational[n][d];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < d; j++) vectors[i][j] = basis.get(i).get(j);
        }
        Rational[][][] local = new Rational[n][n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                RationalVector coordinates = coordinatesIn(basis, bracket(fs, vectors[i], vectors[j]));
                for (int e = 0; e < n; e++) local[i][j][e] = coordinates.get(e);
            }
        }
        return local;
    }

    static int centreDimension(Rational[][][] structure) {
        int d = structure.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int b = 0; b < d; b++) {
            for (int e = 0; e < d; e++) {
                Rational[] row = new Rational[d];
                for (int a = 0; a < d; a++) row[a] = structure[a][b][e];
                rows.add(row);
            }
        }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
    }

    static int derivedDimension(Rational[][][] structure) {
        int d = structure.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int a = 0; a < d; a++) {
            for (int b = a + 1; b < d; b++) {
                boolean zero = true;
                for (int e = 0; e < d; e++) if (structure[a][b][e].signum() != 0) zero = false;
                if (!zero) rows.add(structure[a][b].clone());
            }
        }
        if (rows.isEmpty()) return 0;
        return new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }

    private static int secondDerivedDimension(Rational[][][] structure) {
        int derived = derivedDimension(structure);
        if (derived == 0 || derived == structure.length) {
            return derived == 0 ? 0 : derivedDimension(structure);
        }
        List<RationalVector> basis = derivedBasis(structure);
        return derivedDimension(structureOn(structure, basis));
    }

    /** {@code {x | kappa(x,[g,g])=0}}, the solvable radical in characteristic zero. */
    static int radicalDimension(Rational[][][] structure, RationalMatrix killing) {
        List<RationalVector> derived = derivedBasis(structure);
        if (derived.isEmpty()) return structure.length;
        int d = structure.length;
        Rational[][] rows = new Rational[derived.size()][d];
        for (int i = 0; i < derived.size(); i++) {
            RationalVector image = killing.multiply(derived.get(i));
            for (int j = 0; j < d; j++) rows[i][j] = image.get(j);
        }
        return new RationalMatrix(rows).nullspace().size();
    }

    private static int nilradicalDimension(Rational[][][] structure, int radicalDimension) {
        if (radicalDimension == 0) return 0;
        List<RationalVector> radical = radicalBasis(structure);
        if (radical.isEmpty()) return 0;
        List<RationalVector> current = radical;
        for (int step = 0; step < structure.length; step++) {
            List<RationalVector> next = bracketsBetween(structure, radical, current);
            if (next.isEmpty()) return 0;
            if (next.size() == current.size() && sameSpan(next, current)) {
                return next.size() == radical.size() ? -1 : next.size();
            }
            current = next;
        }
        return -1;
    }

    /**
     * A basis of the centroid as a rational subspace of {@code End(L)}.  Every
     * returned matrix {@code c} satisfies {@code c([a,b]) = [c(a),b]}.
     */
    static List<RationalMatrix> centroidBasis(Rational[][][] structure) {
        int d = structure.length;
        int unknowns = d * d;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int a = 0; a < d; a++) {
            for (int c = 0; c < d; c++) {
                for (int b = 0; b < d; b++) {
                    Rational[] row = new Rational[unknowns];
                    Arrays.fill(row, Rational.ZERO);
                    for (int k = 0; k < d; k++) {
                        if (structure[a][c][k].signum() != 0) {
                            row[k * d + b] = row[k * d + b].add(structure[a][c][k]);
                        }
                    }
                    for (int m = 0; m < d; m++) {
                        if (structure[m][c][b].signum() != 0) {
                            row[a * d + m] = row[a * d + m].subtract(structure[m][c][b]);
                        }
                    }
                    rows.add(row);
                }
            }
        }
        List<RationalVector> kernel = new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
        List<RationalMatrix> operators = new ArrayList<RationalMatrix>();
        for (RationalVector vector : kernel) {
            Rational[][] values = new Rational[d][d];
            for (int i = 0; i < d; i++) {
                for (int j = 0; j < d; j++) values[i][j] = vector.get(i * d + j);
            }
            operators.add(new RationalMatrix(values));
        }
        return operators;
    }

    private static final class CentroidAudit {
        int dimension;
        boolean commutative;
        boolean closed;
        boolean identity;
        int generatorDegree;
        boolean generatorSpans;
        Polynomial generatorPolynomial;
        PolynomialIrreducibility.Status irreducibility = PolynomialIrreducibility.Status.UNRESOLVED;
        GaugeEmbeddingStatus fieldStatus = GaugeEmbeddingStatus.NOT_CLASSIFIED;
        boolean field;
        boolean hasIdempotent;
        int idempotentDimension;
    }

    private static CentroidAudit auditCentroid(Rational[][][] structure, List<RationalMatrix> centroid) {
        CentroidAudit audit = new CentroidAudit();
        audit.dimension = centroid.size();
        if (centroid.isEmpty()) {
            audit.fieldStatus = GaugeEmbeddingStatus.NOT_ESTABLISHED;
            return audit;
        }
        int d = centroid.get(0).rows();

        audit.commutative = true;
        for (int i = 0; i < centroid.size(); i++) {
            for (int j = i + 1; j < centroid.size(); j++) {
                if (!centroid.get(i).multiply(centroid.get(j))
                        .equals(centroid.get(j).multiply(centroid.get(i)))) {
                    audit.commutative = false;
                }
            }
        }

        audit.closed = true;
        for (int i = 0; i < centroid.size(); i++) {
            for (int j = 0; j < centroid.size(); j++) {
                if (!inMatrixSpan(centroid, centroid.get(i).multiply(centroid.get(j)))) {
                    audit.closed = false;
                }
            }
        }

        audit.identity = inMatrixSpan(centroid, RationalMatrix.identity(d));

        // A non-trivial idempotent splits the centroid as a product of two
        // non-zero algebras, so the centroid cannot be a field. Detect this
        // before relying on a minimal polynomial.
        for (RationalMatrix operator : centroid) {
            if (operator.multiply(operator).equals(operator)) {
                int rank = operator.rank();
                if (rank > 0 && rank < d) {
                    audit.hasIdempotent = true;
                    audit.idempotentDimension = rank;
                    break;
                }
            }
        }

        // Try several rational centroid elements. A reducible minimal polynomial
        // already proves that the centroid is not a field; an irreducible one of
        // full degree proves that it is.
        for (int seed = 0; seed < 8; seed++) {
            RationalMatrix generator = centroidCombination(centroid, seed);
            Polynomial minimal;
            try {
                minimal = generator.minimalPolynomial().monic();
            } catch (RuntimeException failure) {
                continue;
            }
            PolynomialIrreducibility.Status status = PolynomialIrreducibility.classify(minimal);
            if (status == PolynomialIrreducibility.Status.REDUCIBLE) {
                audit.irreducibility = status;
                audit.generatorPolynomial = minimal;
                audit.generatorDegree = minimal.degree();
                audit.fieldStatus = GaugeEmbeddingStatus.FALSIFIED;
                audit.field = false;
                break;
            }
            if (status == PolynomialIrreducibility.Status.IRREDUCIBLE
                    && minimal.degree() == audit.dimension
                    && !audit.hasIdempotent
                    && audit.commutative && audit.closed && audit.identity) {
                audit.irreducibility = status;
                audit.generatorPolynomial = minimal;
                audit.generatorDegree = minimal.degree();
                audit.generatorSpans = true;
                audit.fieldStatus = GaugeEmbeddingStatus.PROVED_EXACT;
                audit.field = true;
                break;
            }
            if (audit.generatorPolynomial == null) {
                audit.generatorPolynomial = minimal;
                audit.generatorDegree = minimal.degree();
                audit.irreducibility = status;
            }
        }

        if (audit.hasIdempotent && audit.fieldStatus != GaugeEmbeddingStatus.FALSIFIED) {
            // The idempotent is a direct exact certificate that the centroid is
            // not a field, whatever a generic element's minimal polynomial is.
            audit.fieldStatus = GaugeEmbeddingStatus.FALSIFIED;
            audit.field = false;
        }
        return audit;
    }

    private static RationalMatrix centroidCombination(List<RationalMatrix> centroid, int seed) {
        RationalMatrix sum = null;
        for (int k = 0; k < centroid.size(); k++) {
            long coefficient = seed == 0 ? 2L * k + 1L : seed * 7L + 3L * k + 1L;
            RationalMatrix term = centroid.get(k).scale(Rational.of(coefficient));
            sum = sum == null ? term : sum.add(term);
        }
        return sum == null ? RationalMatrix.identity(0) : sum;
    }

    private static boolean inMatrixSpan(List<RationalMatrix> basis, RationalMatrix target) {
        int n = basis.size();
        int d = target.rows();
        Rational[][] gram = new Rational[n][n];
        Rational[] rhs = new Rational[n];
        for (int i = 0; i < n; i++) {
            RationalMatrix left = basis.get(i);
            for (int j = 0; j < n; j++) {
                RationalMatrix right = basis.get(j);
                Rational sum = Rational.ZERO;
                for (int r = 0; r < d; r++)
                    for (int c = 0; c < d; c++)
                        sum = sum.add(left.get(r, c).multiply(right.get(r, c)));
                gram[i][j] = sum;
            }
            Rational sum = Rational.ZERO;
            for (int r = 0; r < d; r++)
                for (int c = 0; c < d; c++)
                    sum = sum.add(left.get(r, c).multiply(target.get(r, c)));
            rhs[i] = sum;
        }
        try {
            RationalVector coordinates = new RationalMatrix(gram).inverse().multiply(new RationalVector(rhs));
            Rational[][] reconstruction = new Rational[d][d];
            for (int r = 0; r < d; r++) {
                for (int c = 0; c < d; c++) {
                    Rational value = Rational.ZERO;
                    for (int i = 0; i < n; i++) {
                        if (coordinates.get(i).signum() != 0 && basis.get(i).get(r, c).signum() != 0) {
                            value = value.add(coordinates.get(i).multiply(basis.get(i).get(r, c)));
                        }
                    }
                    reconstruction[r][c] = value;
                }
            }
            return new RationalMatrix(reconstruction).equals(target);
        } catch (RuntimeException failure) {
            return false;
        }
    }

    private static List<RationalVector> derivedBasis(Rational[][][] structure) {
        int d = structure.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int a = 0; a < d; a++) {
            for (int b = a + 1; b < d; b++) rows.add(structure[a][b].clone());
        }
        if (rows.isEmpty()) return new ArrayList<RationalVector>();
        return new RationalMatrix(rows.toArray(new Rational[0][])).rowSpace();
    }

    private static List<RationalVector> radicalBasis(Rational[][][] structure) {
        RationalMatrix killing = ThreeDimensionalLieAlgebra.killingMatrix(structure);
        List<RationalVector> derived = derivedBasis(structure);
        if (derived.isEmpty()) {
            List<RationalVector> all = new ArrayList<RationalVector>();
            for (int i = 0; i < structure.length; i++) {
                Rational[] values = new Rational[structure.length];
                Arrays.fill(values, Rational.ZERO);
                values[i] = Rational.ONE;
                all.add(new RationalVector(values));
            }
            return all;
        }
        int d = structure.length;
        Rational[][] rows = new Rational[derived.size()][d];
        for (int i = 0; i < derived.size(); i++) {
            RationalVector image = killing.multiply(derived.get(i));
            for (int j = 0; j < d; j++) rows[i][j] = image.get(j);
        }
        return new RationalMatrix(rows).nullspace();
    }

    private static List<RationalVector> bracketsBetween(Rational[][][] structure,
            List<RationalVector> left, List<RationalVector> right) {
        int d = structure.length;
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (RationalVector x : left) {
            for (RationalVector y : right) {
                rows.add(bracket(structure, coordinates(x), coordinates(y)));
            }
        }
        if (rows.isEmpty()) return new ArrayList<RationalVector>();
        return new RationalMatrix(rows.toArray(new Rational[0][])).rowSpace();
    }

    private static Rational[] coordinates(RationalVector vector) {
        Rational[] values = new Rational[vector.dimension()];
        for (int i = 0; i < values.length; i++) values[i] = vector.get(i);
        return values;
    }

    private static boolean sameSpan(List<RationalVector> left, List<RationalVector> right) {
        List<RationalVector> union = new ArrayList<RationalVector>(left);
        union.addAll(right);
        return rank(union) == rank(left) && rank(left) == rank(right);
    }

    private static int rank(List<RationalVector> vectors) {
        if (vectors.isEmpty()) return 0;
        Rational[][] rows = new Rational[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) rows[i] = coordinates(vectors.get(i));
        return new RationalMatrix(rows).rank();
    }

    private static Rational[] bracket(Rational[][][] structure, Rational[] x, Rational[] y) {
        int d = structure.length;
        Rational[] result = new Rational[d];
        Arrays.fill(result, Rational.ZERO);
        for (int a = 0; a < d; a++) {
            if (x[a].signum() == 0) continue;
            for (int b = 0; b < d; b++) {
                if (y[b].signum() == 0) continue;
                Rational coeff = x[a].multiply(y[b]);
                for (int e = 0; e < d; e++) {
                    if (structure[a][b][e].signum() != 0) {
                        result[e] = result[e].add(coeff.multiply(structure[a][b][e]));
                    }
                }
            }
        }
        return result;
    }

    private static RationalVector coordinatesIn(List<RationalVector> basis, Rational[] vector) {
        int n = basis.size();
        int d = vector.length;
        Rational[][] gram = new Rational[n][n];
        Rational[] rhs = new Rational[n];
        for (int i = 0; i < n; i++) {
            RationalVector left = basis.get(i);
            for (int j = 0; j < n; j++) {
                Rational sum = Rational.ZERO;
                RationalVector right = basis.get(j);
                for (int r = 0; r < d; r++) sum = sum.add(left.get(r).multiply(right.get(r)));
                gram[i][j] = sum;
            }
            Rational sum = Rational.ZERO;
            for (int r = 0; r < d; r++) sum = sum.add(left.get(r).multiply(vector[r]));
            rhs[i] = sum;
        }
        return new RationalMatrix(gram).inverse().multiply(new RationalVector(rhs));
    }
}
