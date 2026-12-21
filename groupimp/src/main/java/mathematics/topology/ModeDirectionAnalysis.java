package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.util.*;

/** Session 97 Block C builder (T7607-T7616): instability eigenspace and mode-to-direction analysis from the typed ADM update and tidal results (no new physics; exact linear algebra only). */
public final class ModeDirectionAnalysis {
    private ModeDirectionAnalysis() {}
    public static InstabilityEigenspaceResult instability(UpdateOperatorResult u, boolean forward) { if (!UpdateOperatorResult.isValid(u)) throw MathFailure.invalid("instability needs a valid update operator result");
        List<Rational> ue = new ArrayList<>(); List<Rational> stable = new ArrayList<>(); int qm = 0; int[] jd = new int[u.eigenvalues.length];
        for (int k = 0; k < u.eigenvalues.length; k++) { Rational lam = forward ? u.eigenvalues[k] : u.eigenvalues[k].negate(); jd[k] = u.algebraicMult[k] - u.geometricMult[k]; if (lam.signum() > 0 && u.constraintMult[k] > 0) { ue.add(lam); qm += u.constraintMult[k]; } else stable.add(lam); }
        Rational gap = null; for (Rational a : ue) for (Rational b : stable) { Rational d = a.subtract(b); if (d.signum() < 0) d = d.negate(); if (gap == null || d.compareTo(gap) < 0) gap = d; }
        int defect = 0; for (int d : jd) defect += d;
        String st = (qm == 0 ? "NO_UNSTABLE_MODE" : "UNSTABLE_EIGENSPACE") + "[" + (forward ? "forward" : "backward") + " orientation: t*lambda unstable " + ue + ", q_mode = " + qm + ", Jordan defects " + Arrays.toString(jd) + " (total " + defect + "), gap " + gap
                + ", permutation-equivariant (direction-blind) " + u.directionBlind + "; non-autonomous 1/t generator: eigenvalue signs are a DECLARED instability convention]";
        List<String> as = new ArrayList<>(u.assumptions()); as.add("time orientation " + (forward ? "t increasing" : "t decreasing") + " (declared)");
        return new InstabilityEigenspaceResult("fold-instability-eigenspace", DerivationProvenance.SOURCE_CONDITIONAL, st, as, u.sourceQuotes(), forward, ue.toArray(new Rational[0]), qm, jd, gap, u.directionBlind, !u.normal); }
    /** declaredMap: optional q_mode-column matrix (rows = spatial directions) supplied as a comparator; null when none. */
    public static ModeDirectionResult direction(InstabilityEigenspaceResult ie, TidalOperatorResult t, Rational[][] declaredMap) {
        if (!InstabilityEigenspaceResult.isValid(ie) || !TidalOperatorResult.isValid(t)) throw MathFailure.invalid("mode-direction needs valid instability and tidal results");
        boolean decl = declaredMap != null; int rank = 0, ker = 0, qf = -1;
        if (decl) { if (declaredMap.length == 0 || declaredMap[0].length != ie.qMode) throw MathFailure.invalid("declared mode-to-fold map must have q_mode = " + ie.qMode + " columns"); rank = ExactAlgebra.rank(declaredMap); ker = ie.qMode - rank; qf = rank; }
        ModeDirectionResult.Selection sv = t.extremaDisagree ? ModeDirectionResult.Selection.SELECTION_THEOREM_TIME_ORIENTATION_DEPENDENT : ModeDirectionResult.Selection.SELECTION_THEOREM;
        ModeDirectionResult.Dynamics dv = decl ? ModeDirectionResult.Dynamics.DYNAMICS_CONDITIONAL_ON_DECLARED_MAP : ModeDirectionResult.Dynamics.DYNAMICS_NOT_DERIVED; boolean od = !t.orientationFlipInvariant;
        String st = sv + " / " + dv + "[q_mode " + ie.qMode + ", native mode-to-fold map ABSENT" + (decl ? ", declared map rank " + rank + " -> q_fold " + qf : ", q_fold UNDERDETERMINED") + "; S50 selection " + Arrays.toString(t.s50Selection)
                + "; orientation " + (od ? "determined" : "NOT_DETERMINED") + "; selection does not upgrade dynamics]";
        List<String> as = new ArrayList<>(ie.assumptions()); if (decl) as.add("declared mode-to-fold map (comparator, not native)");
        return new ModeDirectionResult("fold-dynamics-theorem", decl ? DerivationProvenance.PREMISE_SUPPLIED : DerivationProvenance.SOURCE_CONDITIONAL, st, as, ie.sourceQuotes(), ie.qMode, qf, rank, ker, false, decl, t.s50Selection, sv, dv, od); }
}
