package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.List;

/**
 * Session 69 (T2862, T2894): exact rank of a rational matrix reduced modulo the prime p = 1000000007. For an integral (or p-integral)
 * matrix A, rank_Fp(A mod p) <= rank_Q(A); hence nullity_Q(A) <= nullity_Fp(A). This gives exact UPPER bounds on kernel dimensions
 * (e.g. on the full derivation algebra) that are combined with exact LOWER bounds from explicit elements. Random row combinations
 * R A with R mod p are allowed: rank(RA) <= rank(A), so the bound remains valid whatever R is.
 */
public final class ModPrimeRank {
    private ModPrimeRank() {}
    public static final long P = 1_000_000_007L;
    private static final BigInteger BP = BigInteger.valueOf(P);
    public static long reduce(Rational r) {
        BigInteger d = r.denominator().mod(BP); if (d.signum() == 0) throw MathFailure.undefined("Denominator divisible by the certificate prime");
        return r.numerator().mod(BP).multiply(d.modInverse(BP)).mod(BP).longValue();
    }
    /** Rank mod p of the given rows (each of length n), by Gaussian elimination on reduced copies. */
    public static int rank(List<long[]> rows, int n) {
        long[][] piv = new long[n][]; int rank = 0;
        for (long[] r0 : rows) {
            long[] r = r0.clone();
            for (int c = 0; c < n; c++) {
                if (r[c] == 0) continue;
                if (piv[c] == null) { long inv = BigInteger.valueOf(r[c]).modInverse(BP).longValue(); for (int j = c; j < n; j++) r[j] = r[j] * inv % P; piv[c] = r; rank++; break; }
                long f = r[c]; long[] p = piv[c];
                for (int j = c; j < n; j++) if (p[j] != 0) { r[j] = (r[j] - f * p[j]) % P; if (r[j] < 0) r[j] += P; }
            }
            if (rank == n) break;
        }
        return rank;
    }
    /** Deterministic pseudo-random residues for row combinations. */
    public static long[] randomCoefficients(int n, long seed) { long[] o = new long[n]; long s = seed ^ 0x9E3779B97F4A7C15L; for (int i = 0; i < n; i++) { s = s * 6364136223846793005L + 1442695040888963407L; o[i] = Math.floorMod(s >>> 17, P); } return o; }
}
