package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7577-T7580): typed result of the frame decomposition of a Weyl tensor in an e_0-adapted Lorentzian orthonormal frame (eta = diag(-1, +1, ...)). */
public final class WeylDecompositionResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int k, fixture; public final Rational e2, h2, d2, b2, c2, c2Boosted, e2Boosted, superEnergy0000, superEnergyBoosted;
    public final boolean traceFree, bianchi, identityHolds, eTraceless, c2Invariant, frameDependentSplit, superEnergyNonNegative;
    /** exact coefficients of T_0000 in the frame invariants: k = 4: (alpha, beta) for |E|^2, |B|^2; k >= 5: (alpha, beta, gamma) for |E|^2, |H|^2, |D|^2; verified on every fixture. */
    public final Rational[] superEnergyCoefficients; public final boolean superEnergyFitVerified;
    WeylDecompositionResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int k, int fixture, Rational e2, Rational h2, Rational d2, Rational b2, Rational c2,
                            Rational c2b, Rational e2b, Rational t, Rational tb, boolean traceFree, boolean bianchi, Rational[] coeff, boolean fitOk) {
        super(op, p, st, a, q); this.k = k; this.fixture = fixture; this.e2 = e2; this.h2 = h2; this.d2 = d2; this.b2 = b2; this.c2 = c2; this.c2Boosted = c2b; this.e2Boosted = e2b; this.superEnergy0000 = t; this.superEnergyBoosted = tb;
        this.traceFree = traceFree; this.bianchi = bianchi; this.identityHolds = c2.equals(Rational.of(4).multiply(e2).subtract(Rational.of(4).multiply(h2)).add(d2));
        this.eTraceless = true; this.c2Invariant = c2.equals(c2b); this.frameDependentSplit = !e2.equals(e2b); this.superEnergyNonNegative = t.signum() >= 0 && tb.signum() >= 0;
        this.superEnergyCoefficients = coeff.clone(); this.superEnergyFitVerified = fitOk; }
    public static boolean isValid(WeylDecompositionResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && (k == 4 || k == 5) && traceFree && bianchi && identityHolds && c2Invariant && superEnergyNonNegative && superEnergyFitVerified
            && (k != 4 || c2.equals(Rational.of(8).multiply(e2.subtract(b2)))); }
    @Override protected void body(TypedJson j) { j.i("k", k).i("fixture", fixture).r("E2", e2).r("H2", h2).r("D2", d2).r("B2", b2).r("C2", c2).r("C2_boosted", c2Boosted).r("E2_boosted", e2Boosted)
            .r("T0000", superEnergy0000).r("T0000_boosted", superEnergyBoosted).z("trace_free", traceFree).z("bianchi", bianchi).z("identity_holds", identityHolds).z("C2_invariant", c2Invariant)
            .z("frame_dependent_split", frameDependentSplit).z("super_energy_nonnegative", superEnergyNonNegative).rr("super_energy_coefficients", superEnergyCoefficients).z("super_energy_fit_verified", superEnergyFitVerified); }
}
