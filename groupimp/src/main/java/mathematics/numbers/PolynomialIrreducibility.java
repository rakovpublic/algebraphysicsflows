package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact irreducibility of a polynomial over {@code Q}.
 *
 * <p>The algorithm is Kronecker's method, which is complete: if a primitive
 * integer polynomial {@code F} of degree {@code n} has a factor of degree
 * {@code d}, then at {@code d + 1} distinct integer points the factor's values
 * divide the corresponding values of {@code F}.  Enumerating those divisors and
 * interpolating recovers every possible factor, so exhausting the enumeration
 * <em>proves</em> irreducibility.  No bounded coefficient search is used.</p>
 *
 * <p>The implementation reports {@link Status#UNRESOLVED} when an exact
 * enumeration would require more work than the configured safety guards allow
 * (huge values, too many divisor tuples, or a high degree).  An
 * {@code UNRESOLVED} answer is never treated as a proof of either
 * irreducibility or reducibility.</p>
 */
public final class PolynomialIrreducibility {
    private PolynomialIrreducibility() {}

    public enum Status {
        /** Proven irreducible over Q by the completed enumeration. */
        IRREDUCIBLE,
        /** A proper factor of positive degree was exhibited exactly. */
        REDUCIBLE,
        /** The exact enumeration was not completed; no conclusion is claimed. */
        UNRESOLVED
    }

    private enum FactorSearch { NONE, FOUND, UNRESOLVED }

    /** Largest degree for which the enumeration is attempted at all. */
    private static final int MAX_DEGREE = 12;
    /** Refuse divisor enumeration when a sampled integer has more bits than this. */
    private static final int MAX_VALUE_BITS = 64;
    /** Refuse an enumeration with more than this many divisor tuples. */
    private static final long MAX_COMBINATIONS = 2_000_000L;

    public static Status classify(Polynomial polynomial) {
        if (polynomial == null) return Status.UNRESOLVED;
        Polynomial monic;
        try {
            monic = polynomial.monic();
        } catch (MathFailure failure) {
            return Status.UNRESOLVED;
        }
        int degree = monic.degree();
        // A unit (zero or nonzero constant) yields no factor information and is
        // not evidence of reducibility.
        if (degree <= 0) return Status.UNRESOLVED;
        if (degree == 1) return Status.IRREDUCIBLE;
        if (degree > MAX_DEGREE) return Status.UNRESOLVED;

        BigInteger[] f = primitiveIntegerCoefficients(monic);
        if (f == null) return Status.UNRESOLVED;

        for (int d = 1; d <= degree / 2; d++) {
            FactorSearch search = hasFactorOfDegree(f, d);
            if (search == FactorSearch.UNRESOLVED) return Status.UNRESOLVED;
            if (search == FactorSearch.FOUND) return Status.REDUCIBLE;
        }
        return Status.IRREDUCIBLE;
    }

    public static boolean isIrreducible(Polynomial polynomial) {
        return classify(polynomial) == Status.IRREDUCIBLE;
    }

    /**
     * Clears denominators and removes the integer content.  The leading
     * coefficient is made positive.  Returns {@code null} if the coefficient
     * sizes exceed the safety guard.
     */
    private static BigInteger[] primitiveIntegerCoefficients(Polynomial monic) {
        int n = monic.degree();
        BigInteger lcm = BigInteger.ONE;
        Rational[] coefficients = new Rational[n + 1];
        for (int i = 0; i <= n; i++) {
            coefficients[i] = monic.coefficient(i);
            BigInteger denominator = coefficients[i].denominator();
            lcm = lcm(lcm, denominator);
        }
        BigInteger[] values = new BigInteger[n + 1];
        BigInteger content = BigInteger.ZERO;
        for (int i = 0; i <= n; i++) {
            values[i] = coefficients[i].numerator().multiply(lcm.divide(coefficients[i].denominator()));
            content = content.gcd(values[i]);
        }
        if (content.signum() == 0) return null;
        for (int i = 0; i <= n; i++) {
            values[i] = values[i].divide(content);
            if (values[i].bitLength() > 4 * MAX_VALUE_BITS) return null;
        }
        if (values[n].signum() < 0) {
            for (int i = 0; i <= n; i++) values[i] = values[i].negate();
        }
        return values;
    }

    private static FactorSearch hasFactorOfDegree(BigInteger[] f, int degree) {
        Object result = searchFactor(f, degree);
        return result instanceof Polynomial ? FactorSearch.FOUND : (FactorSearch) result;
    }

    /** Returns an exact factor of the given degree, or FactorSearch.NONE / UNRESOLVED. */
    private static Object searchFactor(BigInteger[] f, int degree) {
        int points = degree + 1;
        Rational[][] vandermondeInverse = vandermondeInverse(points);
        if (vandermondeInverse == null) return FactorSearch.UNRESOLVED;

        BigInteger[] values = new BigInteger[points];
        List<List<BigInteger>> divisors = new ArrayList<List<BigInteger>>();
        long combinations = 1L;
        for (int i = 0; i < points; i++) {
            BigInteger value = evaluate(f, i);
            if (value.signum() == 0) return new Polynomial(Rational.of(-i), Rational.ONE); // integer root
            if (value.abs().bitLength() > MAX_VALUE_BITS) return FactorSearch.UNRESOLVED;
            values[i] = value;
            List<BigInteger> signed = signedDivisors(value.abs());
            if (signed.isEmpty()) return FactorSearch.UNRESOLVED;
            divisors.add(signed);
            combinations *= signed.size();
            if (combinations > MAX_COMBINATIONS) return FactorSearch.UNRESOLVED;
        }

        int[] choice = new int[points];
        while (true) {
            Rational[] sampled = new Rational[points];
            for (int i = 0; i < points; i++) sampled[i] = Rational.of(divisors.get(i).get(choice[i]));
            Object result = interpolantFactor(f, degree, vandermondeInverse, sampled);
            if (result != FactorSearch.NONE) return result;
            int position = points - 1;
            while (position >= 0) {
                choice[position]++;
                if (choice[position] < divisors.get(position).size()) break;
                choice[position] = 0;
                position--;
            }
            if (position < 0) return FactorSearch.NONE;
        }
    }

    /**
     * Complete factorization over Q into monic irreducible factors (with repetition), using the same exact
     * Kronecker enumeration.  Throws an IMPLEMENTATION_FAILURE when any enumeration would be UNRESOLVED,
     * so a returned list is always a proved factorization.
     */
    public static List<Polynomial> factor(Polynomial polynomial) {
        Polynomial monic = polynomial.monic();
        List<Polynomial> out = new ArrayList<Polynomial>();
        if (monic.degree() <= 0) return out;
        if (monic.degree() == 1) { out.add(monic); return out; }
        if (monic.degree() > MAX_DEGREE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE, "Exact factorization is limited to degree " + MAX_DEGREE);
        BigInteger[] f = primitiveIntegerCoefficients(monic);
        if (f == null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE, "Coefficients exceed the factorization guard");
        for (int d = 1; d <= monic.degree() / 2; d++) {
            Object result = searchFactor(f, d);
            if (result == FactorSearch.UNRESOLVED) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE, "Kronecker enumeration exceeded its guard; factorization unresolved");
            if (result instanceof Polynomial) {
                Polynomial g = ((Polynomial) result).monic();
                out.addAll(factor(g));
                out.addAll(factor(monic.divideExact(g)));
                return out;
            }
        }
        out.add(monic);
        return out;
    }

    private static Object interpolantFactor(BigInteger[] f, int degree,
            Rational[][] inverse, Rational[] sampled) {
        int points = degree + 1;
        Rational[] coefficients = new Rational[points];
        for (int j = 0; j < points; j++) {
            Rational sum = Rational.ZERO;
            for (int i = 0; i < points; i++) {
                Rational entry = inverse[j][i];
                if (entry.signum() != 0 && sampled[i].signum() != 0) {
                    sum = sum.add(entry.multiply(sampled[i]));
                }
            }
            if (!sum.denominator().equals(BigInteger.ONE)) return FactorSearch.NONE;
            coefficients[j] = sum;
        }
        if (coefficients[degree].signum() == 0) return FactorSearch.NONE;

        Polynomial candidate = new Polynomial(coefficients);
        if (candidate.degree() != degree) return FactorSearch.NONE;
        Polynomial remainder = new Polynomial(integerCoefficients(f)).remainder(candidate);
        return remainder.degree() < 0 ? candidate : FactorSearch.NONE;
    }

    private static Rational[] integerCoefficients(BigInteger[] f) {
        Rational[] values = new Rational[f.length];
        for (int i = 0; i < f.length; i++) values[i] = Rational.of(f[i]);
        return values;
    }

    private static Rational[][] vandermondeInverse(int size) {
        Rational[][] values = new Rational[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                values[row][column] = Rational.of(power(row, column));
            }
        }
        try {
            RationalMatrix inverse = new RationalMatrix(values).inverse();
            Rational[][] result = new Rational[size][size];
            for (int row = 0; row < size; row++) {
                for (int column = 0; column < size; column++) {
                    result[row][column] = inverse.get(row, column);
                }
            }
            return result;
        } catch (MathFailure failure) {
            return null;
        }
    }

    private static long power(long base, int exponent) {
        long result = 1L;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }

    private static BigInteger evaluate(BigInteger[] f, long x) {
        BigInteger value = BigInteger.ZERO;
        for (int i = f.length - 1; i >= 0; i--) {
            value = value.multiply(BigInteger.valueOf(x)).add(f[i]);
        }
        return value;
    }

    private static List<BigInteger> signedDivisors(BigInteger value) {
        List<BigInteger> result = new ArrayList<BigInteger>();
        if (value.signum() == 0) return result;
        BigInteger factor = BigInteger.ONE;
        BigInteger root = integerSquareRoot(value);
        while (factor.compareTo(root) <= 0) {
            if (value.mod(factor).signum() == 0) {
                result.add(factor);
                result.add(factor.negate());
                BigInteger pair = value.divide(factor);
                if (!pair.equals(factor)) {
                    result.add(pair);
                    result.add(pair.negate());
                }
            }
            factor = factor.add(BigInteger.ONE);
        }
        return result;
    }

    private static BigInteger integerSquareRoot(BigInteger value) {
        if (value.signum() <= 0) return BigInteger.ZERO;
        BigInteger x = BigInteger.ONE.shiftLeft((value.bitLength() + 1) / 2);
        while (true) {
            BigInteger next = x.add(value.divide(x)).shiftRight(1);
            if (next.compareTo(x) >= 0) return x;
            x = next;
        }
    }

    private static BigInteger lcm(BigInteger left, BigInteger right) {
        if (left.signum() == 0 || right.signum() == 0) return BigInteger.ZERO;
        return left.divide(left.gcd(right)).multiply(right).abs();
    }
}
