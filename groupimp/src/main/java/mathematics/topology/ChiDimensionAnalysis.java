package mathematics.topology;

import mathematics.core.MathFailure;

import java.util.ArrayList;
import java.util.List;

/**
 * Session 97 Block B builder (T7566-T7573): length-dimension bookkeeping of chi_k = S_total / [A / (4 G_k)] with
 * S_total = Int [rho_matter + (c_W / G_k) W_k] for each {@link ChiReading}. Source quotations (CCDR v7.10, pandoc plain text of CCDR_v7_10_EN.docx):
 * Q-1.1a (line 39-41: "V is a k-dimensional spatial region ... ∂V its (k−1)-dimensional boundary ... [G_k] = L^{k−2} so that S = A/(4G_k) is dimensionless"),
 * Q-1.1b (line 45: "S_total(V, t) = ∫_V [ ρ_matter + (c_W / G_k) × W_k ] d^{k}x"), Q-1.1c (line 47: "ρ_matter is the local matter-entropy density (in entropic units)"; "c_W is an O(1)
 * holographic-anomaly factor"), Q-3.1 (lines 115-117: chi_5 with d^4x, "G_5 of dimension L³ and A_4D of dimension L⁴, so the ratio is dimensionless"),
 * Q-3.7.1 (line 235: frame "{e_0 (time), e_1, …, e_{k−1}}"; "removes one spatial direction"), Q-3.7.2 (line 249: slab "L^{k−2} × ε").
 */
public final class ChiDimensionAnalysis {
    private ChiDimensionAnalysis() {}
    public static final String OP = "fold-chi-dimension";
    public static ChiDimensionResult analyse(ChiReading reading, int k) {
        if (k < 4 || k > 11) throw MathFailure.invalid("chi dimension analysis: 4 <= k <= 11");
        int expG = k - 2, expWeyl = -4; List<String> a = new ArrayList<>(), q = new ArrayList<>();
        switch (reading) {
            case LITERAL_1_1: { int sp = k, bd = k - 1, ms = k; int s = -ms; int content = s + ms; int expA = bd; int chi = content - (expA - expG); int cw = s + expG - expWeyl;
                q.add("Q-1.1a"); q.add("Q-1.1b"); q.add("Q-1.1c"); a.add("§1.1 dimension counts taken literally (spatial region of dimension k, boundary k-1, measure d^k x, [G_k] = L^{k-2})");
                return new ChiDimensionResult(OP, DerivationProvenance.DERIVED, "SOURCE_INCONSISTENT[[A/(4G_k)] = L^1 although §1.1 states it is dimensionless; [chi] = L^" + chi + "]", a, q,
                        reading, k, sp, bd, ms, expG, expA, content, chi, s, expWeyl, cw, true, true); }
            case LITERAL_3_1: { if (k != 5) throw MathFailure.invalid("LITERAL_3_1 is the k = 5 display of §3.1"); int sp = 4, ms = 4, expA = 4, bd = 3; int s = -ms, content = 0, chi = content - (expA - expG), cw = s + expG - expWeyl;
                q.add("Q-3.1"); q.add("Q-1.1c"); a.add("§3.1 display taken literally (d^4 x, A_4D of dimension L^4, [G_5] = L^3)");
                return new ChiDimensionResult(OP, DerivationProvenance.DERIVED, "SOURCE_INCONSISTENT[A_4D of dimension L^4 bounds a 4-dimensional integration region (boundary dimension 3); [A_4D/(4G_5)] = L^1; [chi_5] = L^" + chi + "]", a, q,
                        reading, k, sp, bd, ms, expG, expA, content, chi, s, expWeyl, cw, true, true); }
            case R_ENT: { int sp = k - 1, bd = k - 2, ms = k - 1; int s = -ms, content = 0, expA = bd, chi = content - (expA - expG), cw = s + expG - expWeyl;
                q.add("Q-1.1b"); q.add("Q-1.1c"); q.add("Q-3.7.1"); q.add("Q-3.7.2");
                a.add("spacetime-k count of §3.7.1/§3.7.2 (spatial dimension k-1, boundary k-2, measure d^{k-1} x) replaces the §1.1 count");
                String st = chi == 0 ? "DIMENSION_CONSISTENT[R-ENT; matter summand is an entropy density by quote Q-1.1c; [c_W] = L^" + cw + " (not an O(1) number; dimensionless only in l_k units)]" : "DIMENSION_OPEN";
                return new ChiDimensionResult(OP, DerivationProvenance.SOURCE_CONDITIONAL, st, a, q, reading, k, sp, bd, ms, expG, expA, content, chi, s, expWeyl, cw, true, true); }
            case R_MASS: { int sp = k - 1, bd = k - 2, ms = k - 1; int rho = -k; int content = rho + ms; int chi = expG + content - (k - 3); int cw = rho + expG - expWeyl;
                q.add("Q-1.1c"); a.add("R-MASS reading chi = C G_k M / R^{k-3} with rho_matter an energy density (programme reading, not in the source)");
                a.add("box scale R undefined for an anisotropic box");
                return new ChiDimensionResult(OP, DerivationProvenance.PREMISE_SUPPLIED, "SOURCE_CONFLICT[Q-1.1c defines rho_matter as an entropy density; R-MASS needs an energy density; [chi] = L^" + chi + ", [c_W] = L^" + cw + "; R undefined for the box: UNDERDETERMINED]", a, q,
                        reading, k, sp, bd, ms, expG, k - 3, content, chi, rho, expWeyl, cw, false, false); }
            default: throw MathFailure.invalid("unknown reading"); }
    }
}
