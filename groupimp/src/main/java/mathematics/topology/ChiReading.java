package mathematics.topology;

/**
 * Session 97 (Block B): readings of the CCDR trigger chi_k. Exponents are length exponents (hbar = c = 1, mass = L^-1).
 * LITERAL_1_1: §1.1 as written (V a k-dimensional spatial region, boundary (k-1)-dimensional, measure d^k x, [G_k] = L^{k-2}).
 * LITERAL_3_1: §3.1 k = 5 display (measure d^4 x, A_4D of dimension L^4, [G_5] = L^3).
 * R_ENT: chi = 4 G_k S / A with the spacetime-k count of §3.7.1 (frame e_1..e_{k-1}: V spatial of dimension k-1, boundary k-2, measure d^{k-1} x), rho_matter an entropy density (source quote).
 * R_MASS: chi = C G_k M / R^{k-3} with M a mass (rho an energy density); a reading supplied by the programme, not stated in the source.
 */
public enum ChiReading {
    LITERAL_1_1, LITERAL_3_1, R_ENT, R_MASS;
    public static ChiReading of(int code) { if (code < 0 || code >= values().length) throw mathematics.core.MathFailure.invalid("chi reading code 0..3 (LITERAL_1_1, LITERAL_3_1, R_ENT, R_MASS)"); return values()[code]; }
}
