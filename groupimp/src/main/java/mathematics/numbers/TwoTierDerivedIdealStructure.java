package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact structure of one rational ideal of the Two-Tier derived algebra.
 *
 * <p>The point of this class is the 12-dimensional summand. A square-free
 * characteristic polynomial does not classify it. Here the bracket, the Killing
 * form and the centroid are computed directly. A semisimple Lie algebra whose
 * centroid is a field is simple. If that centroid has degree 4 and the ideal has
 * dimension 12, the ideal is 3-dimensional over its centroid, hence a form of
 * {@code sl(2)}. Its complexification is then {@code sl(2)^4}, which admits no
 * homomorphism from {@code sl(3)} and therefore no real form {@code su(3)}.</p>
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
        public final boolean blocksAbstractSu3;
        public final String centroidMinimalPolynomial;
        public final String reason;

        Report(int dimension, int centreDimension, int derivedDimension, int secondDerivedDimension,
                int killingRank, int[] killingInertia, int radicalDimension, int nilradicalDimension,
                int centroidDimension, int centroidMinimalDegree, boolean centroidIsAField,
                boolean semisimple, boolean simple, boolean blocksAbstractSu3,
                String centroidMinimalPolynomial, String reason) {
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
            this.blocksAbstractSu3 = blocksAbstractSu3;
            this.centroidMinimalPolynomial = centroidMinimalPolynomial;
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
        int centroidDimension = centroid.size();
        Polynomial centroidPolynomial = genericCentroidPolynomial(centroid);
        int centroidDegree = centroidPolynomial == null ? 0 : centroidPolynomial.degree();
        boolean field = centroidDimension > 0 && centroidDegree == centroidDimension
                && squareFree(centroidPolynomial) && irreducible(centroidPolynomial);
        boolean simple = semisimple && field;
        boolean blocks = false;
        String reason;
        if (simple && centroidDimension > 0 && dimension / centroidDimension == 3
                && dimension % centroidDimension == 0 && derived == dimension) {
            blocks = true;
            reason = "semisimple of dimension " + dimension + " with centroid a degree-"
                    + centroidDimension + " field, so it is 3-dimensional and nonabelian over that "
                    + "centroid and therefore a form of sl(2). Complexification is sl(2) to the power "
                    + centroidDimension + ". Hom(sl(3), sl(2)^n)=0, so su(3) does not embed.";
        } else if (semisimple && !field) {
            reason = "semisimple but the centroid is not a field (dimension " + centroidDimension
                    + ", generic degree " + centroidDegree + "); the ideal was not split further.";
        } else if (!semisimple) {
            reason = "Killing rank " + killingRank + " is less than " + dimension
                    + "; radical dimension " + radical + ". No Levi factor was identified, so su(3) stays open.";
        } else {
            reason = "semisimple of dimension " + dimension + " with centroid degree " + centroidDegree
                    + "; the sl(2)-form criterion does not apply.";
        }
        return new Report(dimension, centre, derived, secondDerived, killingRank, inertia, radical, nilradical,
                centroidDimension, centroidDegree, field, semisimple, simple, blocks,
                centroidPolynomial == null ? "" : centroidPolynomial.toString(), reason);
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
        if (derived == 0 || derived == structure.length) return derived == 0 ? 0 : derivedDimension(structure);
        List<RationalVector> basis = derivedBasis(structure);
        return derivedDimension(structureOnBracket(structure, basis));
    }

    private static Rational[][][] structureOnBracket(Rational[][][] structure, List<RationalVector> basis) {
        return structureOn(structure, basis);
    }

    /** {@code {x | κ(x,[g,g])=0}}, the solvable radical in characteristic zero. */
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

    /**
     * If the radical is nilpotent it equals the nilradical. Otherwise the lower
     * central series of the radical stops at the nilradical only when that series
     * reaches zero; a nonzero terminal term is reported as not yet identified.
     */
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

    private static Polynomial genericCentroidPolynomial(List<RationalMatrix> centroid) {
        if (centroid.isEmpty()) return null;
        int d = centroid.get(0).rows();
        Rational[][] sum = new Rational[d][d];
        for (int i = 0; i < d; i++) Arrays.fill(sum[i], Rational.ZERO);
        for (int k = 0; k < centroid.size(); k++) {
            Rational scale = Rational.of(2L * k + 1L);
            RationalMatrix operator = centroid.get(k);
            for (int i = 0; i < d; i++) {
                for (int j = 0; j < d; j++) {
                    if (operator.get(i, j).signum() != 0) {
                        sum[i][j] = sum[i][j].add(scale.multiply(operator.get(i, j)));
                    }
                }
            }
        }
        try {
            return new RationalMatrix(sum).minimalPolynomial().monic();
        } catch (MathFailure failure) {
            return null;
        }
    }

    private static boolean squareFree(Polynomial polynomial) {
        if (polynomial == null || polynomial.degree() < 0) return false;
        return polynomial.gcd(polynomial.derivative()).degree() < 0;
    }

    static boolean irreducible(Polynomial polynomial) {
        if (polynomial == null || polynomial.degree() <= 0) return false;
        Polynomial monic = polynomial.monic();
        if (monic.degree() == 1) return true;
        try {
            if (!monic.rationalRoots().isEmpty()) return false;
        } catch (MathFailure failure) {
            return false;
        }
        return quadraticFactor(monic) == null && monic.degree() <= 4;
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

    private static Polynomial quadraticFactor(Polynomial polynomial) {
        Polynomial monic = polynomial.monic();
        int degree = monic.degree();
        if (degree < 4) return degree > 2 ? null : null;
        BigInteger lcm = BigInteger.ONE;
        for (int i = 0; i <= degree; i++) lcm = lcm(lcm, monic.coefficient(i).denominator());
        BigInteger[] coeff = new BigInteger[degree + 1];
        BigInteger content = BigInteger.ZERO;
        for (int i = 0; i <= degree; i++) {
            coeff[i] = monic.coefficient(i).numerator().multiply(lcm.divide(monic.coefficient(i).denominator()));
            content = content.gcd(coeff[i]);
        }
        if (content.signum() == 0 || !coeff[degree].divide(content).abs().equals(BigInteger.ONE)) return null;
        for (int i = 0; i <= degree; i++) coeff[i] = coeff[i].divide(content);
        if (coeff[degree].signum() < 0) {
            for (int i = 0; i <= degree; i++) coeff[i] = coeff[i].negate();
        }
        List<BigInteger> divisors = new ArrayList<BigInteger>();
        divisors.add(BigInteger.ONE);
        BigInteger remaining = coeff[0].abs();
        for (long prime = 2; remaining.compareTo(BigInteger.ONE) > 0 && prime < 200; prime++) {
            BigInteger p = BigInteger.valueOf(prime);
            int exponent = 0;
            while (remaining.mod(p).signum() == 0) {
                remaining = remaining.divide(p);
                exponent++;
            }
            if (exponent > 0) appendPowers(divisors, p, exponent);
        }
        if (remaining.compareTo(BigInteger.ONE) > 0) divisors.add(remaining);
        for (BigInteger divisor : divisors) {
            if (divisor.bitLength() > 20) continue;
            long magnitude = divisor.longValue();
            for (int sign = -1; sign <= 1; sign += 2) {
                long constant = magnitude * sign;
                for (int linear = -40; linear <= 40; linear++) {
                    if (dividesQuadratic(coeff, linear, constant)) {
                        return new Polynomial(Rational.of(constant), Rational.of(linear), Rational.ONE);
                    }
                }
            }
        }
        return null;
    }

    private static void appendPowers(List<BigInteger> values, BigInteger prime, int exponent) {
        int original = values.size();
        BigInteger power = BigInteger.ONE;
        for (int e = 1; e <= exponent; e++) {
            power = power.multiply(prime);
            for (int i = 0; i < original; i++) values.add(values.get(i).multiply(power));
        }
    }

    private static boolean dividesQuadratic(BigInteger[] coeff, int linearCoefficient, long constant) {
        BigInteger[] remainder = coeff.clone();
        BigInteger linear = BigInteger.valueOf(linearCoefficient);
        BigInteger constantTerm = BigInteger.valueOf(constant);
        for (int k = remainder.length - 1; k >= 2; k--) {
            remainder[k - 1] = remainder[k - 1].subtract(remainder[k].multiply(linear));
            remainder[k - 2] = remainder[k - 2].subtract(remainder[k].multiply(constantTerm));
            remainder[k] = BigInteger.ZERO;
        }
        return remainder[0].signum() == 0 && remainder[1].signum() == 0;
    }

    private static BigInteger lcm(BigInteger left, BigInteger right) {
        if (left.signum() == 0 || right.signum() == 0) return BigInteger.ZERO;
        return left.divide(left.gcd(right)).multiply(right).abs();
    }
}
