package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7598, T7605, T7640, T7647): exact classification of the vacuum Kasner points sum p = sum p^2 = 1 in n spatial dimensions with rational witnesses. */
public final class KasnerClassificationResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int n;
    /** every sign pattern (n+, n-, n0) with n+ + n- + n0 = n: feasible iff n+ >= 2 and n- >= 1 (nontrivial points); patternWitness[i] is a rational Kasner point (null if infeasible). */
    public final int[][] patterns; public final Rational[][] patternWitness; public final boolean[] patternFeasible;
    /** max-exponent multiplicity m = 1..n: witness (null for m = n, impossible). */
    public final Rational[][] multiplicityWitness; public final boolean necessaryConditionsHold, everyFeasiblePatternWitnessed, everyMultiplicityBelowNWitnessed, multiplicityNImpossible;
    /** n = 3 only: the u-family p(u) = (-u, 1 + u, u(1 + u)) / (1 + u + u^2) at u = 1 is the degenerate point (-1/3, 2/3, 2/3); d(p_2 - p_3)/du at u = 1 (non-zero: transversal tie). */
    public final Rational tieDerivative; public final boolean tieTransversalAllWitnesses;
    KasnerClassificationResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int n, int[][] pat, Rational[][] pw, boolean[] pf, Rational[][] mw, boolean nec, boolean allPat, boolean allMul, boolean mN, Rational tieD, boolean tr) {
        super(op, p, st, a, q); this.n = n; this.patterns = pat; this.patternWitness = pw; this.patternFeasible = pf; this.multiplicityWitness = mw; this.necessaryConditionsHold = nec; this.everyFeasiblePatternWitnessed = allPat;
        this.everyMultiplicityBelowNWitnessed = allMul; this.multiplicityNImpossible = mN; this.tieDerivative = tieD; this.tieTransversalAllWitnesses = tr; }
    public static boolean isKasner(Rational[] p) { Rational s = Rational.ZERO, s2 = Rational.ZERO; for (Rational x : p) { s = s.add(x); s2 = s2.add(x.multiply(x)); } return s.equals(Rational.ONE) && s2.equals(Rational.ONE); }
    public static boolean isValid(KasnerClassificationResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || n < 3 || patterns.length != patternWitness.length) return false;
        for (int i = 0; i < patterns.length; i++) { if (patternFeasible[i] != (patterns[i][0] >= 2 && patterns[i][1] >= 1)) return false; if (patternWitness[i] != null && !isKasner(patternWitness[i])) return false; }
        for (Rational[] w : multiplicityWitness) if (w != null && !isKasner(w)) return false; return necessaryConditionsHold && everyFeasiblePatternWitnessed && everyMultiplicityBelowNWitnessed && multiplicityNImpossible; }
    @Override protected void body(TypedJson j) { j.i("n", n).im("patterns", patterns); Rational[][] pw = new Rational[patternWitness.length][]; for (int i = 0; i < pw.length; i++) pw[i] = patternWitness[i] == null ? new Rational[0] : patternWitness[i];
        Rational[][] mw = new Rational[multiplicityWitness.length][]; for (int i = 0; i < mw.length; i++) mw[i] = multiplicityWitness[i] == null ? new Rational[0] : multiplicityWitness[i];
        j.rm("pattern_witness", pw).rm("multiplicity_witness", mw).z("necessary_conditions_hold", necessaryConditionsHold).z("every_feasible_pattern_witnessed", everyFeasiblePatternWitnessed)
         .z("every_multiplicity_below_n_witnessed", everyMultiplicityBelowNWitnessed).z("multiplicity_n_impossible", multiplicityNImpossible).r("tie_derivative", tieDerivative).z("tie_transversal_all_witnesses", tieTransversalAllWitnesses); }
}
