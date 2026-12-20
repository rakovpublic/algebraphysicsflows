package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 96 terminal: computed T-verdicts for T7396-T7546 (all starred), STRICT and SPLIT_ALL layers, gate v31, the dependency diagram generated from the verdicts, the provenance table and the
 * export digest. Every table is read through the registered CCDRFinitePath operations executed by the bound MathTool flow (Rule 146); no verdict is typed by hand, and the Python writer completes
 * Block A (T7381-T7395) and T7547-T7550 from git and tool evidence.
 */
public final class Session96Terminal {
    private Session96Terminal() {}
    static final RationalVector E = Session89Local.EMPTY;
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { return Session94Terminal.at(m, tag, c); }
    static int atK(RationalMatrix m, long tag, long key, int c) { return Session94Terminal.atK(m, tag, key, c); }
    static int atRow(RationalMatrix m, int r, int c) { return m.get(r, c).numerator().intValue(); }
    static int count(RationalMatrix m, long tag) { return Session94Terminal.count(m, tag); }
    static boolean allRows(RationalMatrix m, long tag, java.util.function.Predicate<Rational[]> p) { return Session94Terminal.allRows(m, tag, p); }
    static long sum(RationalMatrix m, long tag, int c) { return Session94Terminal.sum(m, tag, c); }
    static long cnt(RationalMatrix m, long tag, java.util.function.Predicate<Rational[]> p) { return Session94Terminal.cnt(m, tag, p); }
    static int i(Rational r) { return r.numerator().intValue(); }
    static String q(RationalMatrix m, long tag, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) return m.get(r, c).toString(); return "?"; }
    static String fr(RationalMatrix m, long tag, int cn, int cd) { return q(m, tag, cn) + "/" + q(m, tag, cd); }
    static final String[] CLASS = Session91Terminal.CLASS, PROV = Session91Terminal.PROV;
    /** Class codes (Session91Terminal.CLASS) and provenance codes (Session91Terminal.PROV) used below. */
    static final int PROVEN = 0, CONDITIONAL = 1, BLOCKED = 2, UNDERDETERMINED = 3, NOT_DERIVED = 4, NO_GO = 6;
    static final int P_PREMISE = 0, P_THEOREM = 1, P_FINITE = 2, P_EXTERNAL = 4, P_USER = 5, P_DECLARED = 6;
    static Session94Terminal.V v(int task, boolean ok, String label, int cls, int prov, String src) { return Session94Terminal.v(task, true, ok, label, cls, prov, src); }

    private static volatile java.util.function.BiFunction<String, RationalVector, RationalMatrix> SOURCE;
    /** Called by {@code CCDRFinitePathSession96Operations.register}; the first bound MathTool is kept (tables are deterministic). */
    public static synchronized void bind(java.util.function.BiFunction<String, RationalVector, RationalMatrix> source) { if (SOURCE == null) SOURCE = source; }
    /** Runs the registered CCDRFinitePath operation {@code op} on {@code v} through the bound MathTool flow. */
    static RationalMatrix run(String op, RationalVector v) { java.util.function.BiFunction<String, RationalVector, RationalMatrix> f = SOURCE;
        if (f == null) throw mathematics.core.MathFailure.undefined("Session 96 tables are read only through the registered CCDRFinitePath operations; no MathTool is bound (construct ConcreteMathematics)"); return f.apply(op, v); }
    static RationalMatrix registered(String op) { return run(op, E); }

    private static List<Session94Terminal.V> VERDICTS;
    static synchronized List<Session94Terminal.V> verdicts() { if (VERDICTS != null) return VERDICTS; List<Session94Terminal.V> o = new ArrayList<>();
        RationalMatrix oc = registered("fold-occupancy-96"), pr = registered("fold-projection-96"), ra = registered("fold-rayleigh-96"), st = registered("fold-stability-96"), ca = registered("fold-cascade-96"),
                tr = registered("fold-transition-96"), qg = registered("q-generator-96"), ql = registered("q-gluing-96"), km = registered("a3-kempf-96"), c8 = registered("comparator-cc08-96"),
                c7 = registered("comparator-ccm07-96"), cn = registered("comparator-native-96"), ch = registered("fold-chirality-96"), ea = registered("e8-support-enumerate"), eb = registered("e8-support-independent"),
                ec = registered("e8-vinberg-carrier");
        // ================= Block B: occupancy, projection, Rayleigh, stability, cascade
        o.add(v(7396, at(oc, 7396, 1) == at(oc, 7396, 2) && at(oc, 7396, 3) == 1, "PROVEN[OccupancyTensor carrier: " + at(oc, 7396, 2) + "/" + at(oc, 7396, 1) + " invalid fixtures rejected by the builder; PSD decided exactly by principal minors]", PROVEN, P_FINITE, "fold-occupancy-96"));
        o.add(v(7397, at(oc, 7397, 7) == 0 && at(oc, 7397, 2) == 1, "SOURCE_SPECIFICATION_INCOMPLETE[integrand and kernel M_ab = <dx_a dx_b>_content named (section 3.7.2); averaging region, normalisation and origin NOT stated]", UNDERDETERMINED, P_DECLARED, "fold-occupancy-96"));
        o.add(v(7398, allRows(oc, 7398, r -> i(r[1]) == 1 && i(r[2]) == 1 && i(r[3]) == 1 && i(r[4]) == 1), "PROVEN[origin shift M_c = M_mu + w (mu - c)(mu - c)^T exact; centroid minimises the trace; normalised kernel scales as s^2 and is frame covariant]", PROVEN, P_THEOREM, "fold-occupancy-96"));
        o.add(v(7399, allRows(oc, 7399, r -> i(r[1]) == 1 && i(r[2]) == 1 && i(r[3]) == 1), "PROVEN[raw moments additive on disjoint supports; inclusion-exclusion on overlaps; naive sum wrong on the overlap]", PROVEN, P_THEOREM, "fold-occupancy-96"));
        o.add(v(7400, at(oc, 7400, 1) == 1 && at(oc, 7400, 2) == 1, "PROVEN[parallel-axis law exact; centred moments are not additive (correction trace " + fr(oc, 7400, 3, 4) + ")]", PROVEN, P_THEOREM, "fold-occupancy-96"));
        o.add(v(7401, at(oc, 7401, 6) == 1 && at(oc, 7401, 7) == 1, "PROVEN[dimensional audit: with [G_k] = L^(k-2) and [W_k] = L^-4 the curvature term needs [c_W] = L^" + at(oc, 7401, 4) + " but the source states c_W = O(1) (exponent " + at(oc, 7401, 5) + "): mismatch in both d^k x and d^(k-1) x readings]", PROVEN, P_THEOREM, "fold-occupancy-96"));
        o.add(v(7402, at(oc, 7402, 4) == 1 && at(oc, 7402, 5) == 1 && at(oc, 17402, 2) == 1, "PROVEN[positivity: Lorentzian Weyl-squared is signed (Kerr numerator P(2,1) = " + q(oc, 7402, 1) + ", 8(|E|^2 - |B|^2) = " + q(oc, 7402, 3) + "); a signed occupancy tensor is not PSD: status SIGNED]", PROVEN, P_FINITE, "fold-occupancy-96"));
        o.add(v(7403, at(oc, 7403, 1) == at(oc, 7403, 2) && at(oc, 7403, 1) == at(oc, 7403, 3), "PROVEN[frame covariance U -> R U R^T on " + at(oc, 7403, 1) + " exact rational rotations; characteristic polynomials invariant]", PROVEN, P_FINITE, "fold-occupancy-96"));
        o.add(v(7404, at(oc, 7404, 1) == 1 && at(oc, 7404, 3) == 1 && at(oc, 7404, 2) > 0, "PROVEN[regression: box moments V l^2/12 (CCDRBoxFoldGeometry.secondMoments); ball M/vol = r^2/(n+2) on " + at(oc, 7404, 2) + " dimensions; ellipsoid A/(n+2) by linear image]", PROVEN, P_FINITE, "fold-occupancy-96"));
        o.add(v(7405, at(pr, 7405, 1) == at(pr, 7405, 2) && at(pr, 7405, 1) == at(pr, 7405, 3) && at(pr, 7405, 4) == 1 && at(pr, 7405, 5) == 1, "PROVEN[ellipsoid projection: det(PAP | v-perp) = det A * v^T A^-1 v and tr = tr A - v^T A v on " + at(pr, 7405, 1) + " rational unit vectors; eigenvector and n = 2 edges]", PROVEN, P_THEOREM, "fold-projection-96"));
        o.add(v(7406, at(pr, 7406, 9) == 0, "PROVEN[the proposed projected shape matrix S differs from the compression PAP (traces " + fr(pr, 7406, 1, 2) + " vs " + fr(pr, 7406, 3, 4) + ")]", PROVEN, P_THEOREM, "fold-projection-96"));
        o.add(v(7407, at(pr, 7407, 11) == 1 && at(pr, 7407, 14) == 1 && at(pr, 7407, 6) == 1, "PROVEN[mandatory counterexample: equal projected areas (det A v^T A^-1 v equal) with unequal perimeters (exact bounds over Q(sqrt 2))]", PROVEN, P_THEOREM, "fold-projection-96"));
        o.add(v(7408, at(pr, 7408, 1) == 1, "NO_GO_PROVEN[a scalar Phi(det A, v^T A^-1 v) cannot detect boundary measure: refuted by the T7407 pair]", PROVEN, P_THEOREM, "fold-projection-96"));
        o.add(v(7409, at(pr, 7409, 1) == 0 && at(pr, 7409, 2) == 1, "SOURCE_SPECIFICATION_INCOMPLETE[the source defines no boundary functional Phi beyond chi_k; only the box score A^m / V^(m-1) of the carrier is available]", NOT_DERIVED, P_DECLARED, "fold-projection-96"));
        o.add(v(7410, at(ra, 7410, 3) == at(ra, 7410, 2) && at(ra, 7410, 4) > 0, "PROVEN[Rayleigh-Ritz: every diagonal entry >= lambda_min on " + at(ra, 7410, 2) + " frames of " + at(ra, 7410, 1) + " matrices; " + at(ra, 7410, 4) + " eigenframes attain it]", PROVEN, P_THEOREM, "fold-rayleigh-96"));
        o.add(v(7411, at(ra, 7411, 1) == 1 && at(ra, 7411, 2) == 1 && at(ra, 7411, 3) == 1, "PROVEN[simple lambda_min: the minimising line is unique and every minimising frame contains it]", PROVEN, P_THEOREM, "fold-rayleigh-96"));
        o.add(v(7412, at(ra, 7412, 1) > 1 && at(ra, 7412, 2) == 1 && at(ra, 7412, 3) > 1, "PROVEN[degenerate minimum (multiplicity " + at(ra, 7412, 1) + "): NO_SELECTION, " + at(ra, 7412, 3) + " distinct lines attain it]", PROVEN, P_THEOREM, "fold-rayleigh-96"));
        o.add(v(7413, at(ra, 7413, 1) == at(ra, 7413, 2), "PROVEN[FoldDirection is a line in P(R^n): P(g U g^T) = g P g^T on " + at(ra, 7413, 1) + " rotations]", PROVEN, P_FINITE, "fold-rayleigh-96"));
        o.add(v(7414, at(ra, 7414, 3) == 1, "PROVEN[line versus vector: the reflection I - 2P fixes U and negates the line vector, so no equivariant sign exists: ORIENTATION_NOT_DETERMINED]", PROVEN, P_THEOREM, "fold-rayleigh-96"));
        o.add(v(7415, at(ca, 7415, 1) == 0 && at(ca, 7415, 2) == 1, "UPDATE_LAW_ABSENT[the source states argmin_a U_a over a supplied frame (a diagnostic recomputation), no state update U_lambda]", NOT_DERIVED, P_DECLARED, "fold-cascade-96"));
        o.add(v(7416, at(ca, 7416, 1) == 0 && at(ca, 7416, 2) == 0, "MODE_DIRECTION_MAP_ABSENT[no derived map from the unstable mode to the fold direction; Rayleigh alone selects a line, not a dynamics]", NOT_DERIVED, P_DECLARED, "fold-cascade-96"));
        o.add(v(7417, count(ra, 7417) > 0, "PROVEN[eigenmode classification: " + count(ra, 7417) + " extent cases, smallest-eigenvalue multiplicity equals the stabiliser structure of the extents]", PROVEN, P_FINITE, "fold-rayleigh-96"));
        o.add(v(7418, at(ca, 7418, 4) == 1, "PROVEN[deformation families: volume-preserving log-extent family dim " + at(ca, 7418, 2) + " inside the general symmetric strain dim " + at(ca, 7418, 3) + "; the source family is the log-extent box family]", PROVEN, P_DECLARED, "fold-cascade-96"));
        o.add(v(7419, at(oc, 7419, 1) == 1, "UNDERDETERMINED[c_W symbolic (no fitted value, Rule 136); required exponent L^" + at(oc, 7419, 3) + "; Lorentzian sign fixed: " + (at(oc, 7419, 2) == 1) + "]", UNDERDETERMINED, P_DECLARED, "fold-occupancy-96"));
        o.add(v(7420, at(oc, 7420, 1) == -1, "PROVEN[[gamma_k] = [G_(k-1)/G_k] = L^" + at(oc, 7420, 1) + " (AD-162: G_5 ~ G_4/k_RS SOURCE_CONDITIONAL[5->4, RS]; no numerical gamma)]", PROVEN, P_THEOREM, "fold-occupancy-96"));
        o.add(v(7421, at(ra, 17421, 2) == 1, "PROVEN[shape Hessian at the ball is isotropic for every symmetric functional (S_n commutant on sum s = 0 has dim " + at(ra, 17421, 2) + ")]", PROVEN, P_THEOREM, "fold-rayleigh-96"));
        o.add(v(7422, at(ra, 7422, 1) == 1 && at(ra, 7422, 2) == 1, "MORSE_SCOPED[simple spectra nondegenerate, repeated spectra degenerate; a boundary-measure Phi proven Morse: " + (at(ra, 7422, 3) == 1) + " (Phi undefined)]", UNDERDETERMINED, P_FINITE, "fold-rayleigh-96"));
        o.add(v(7423, allRows(st, 7423, r -> i(r[6]) == 1), "PROVEN[multiplicity-r stratum has codimension r(r+1)/2 - 1 (tangent rank computed on " + count(st, 7423) + " cases)]", PROVEN, P_FINITE, "fold-stability-96"));
        o.add(v(7424, allRows(st, 7424, r -> i(r[4]) == 0 && i(r[5]) == 1), "PROVEN[pullback genericity FAILS: the diagonal box family is not transversal to the degeneracy stratum (span " + q(st, 7424, 2) + " < " + q(st, 7424, 3) + "); inside the box family degeneracy has codimension " + q(st, 7424, 5) + " (equal extents), not 2]", PROVEN, P_FINITE, "fold-stability-96"));
        o.add(v(7425, at(st, 17425, 2) == at(st, 17425, 1) && at(st, 17425, 3) > 0, "PROVEN[Davis-Kahan ||E||/(Delta - ||E||) holds on " + at(st, 17425, 2) + "/" + at(st, 17425, 1) + " exact examples; the naive ||E||/Delta fails on " + at(st, 17425, 3) + "]", PROVEN, P_THEOREM, "fold-stability-96"));
        o.add(v(7426, at(st, 7426, 1) > 0 && at(st, 7426, 2) == 1 && at(st, 7426, 3) == 1, "PROVEN_LOCAL[line stable for ||E|| <= Delta/2 on " + at(st, 7426, 1) + " examples; orientation not stabilised; dynamics link absent]", PROVEN, P_THEOREM, "fold-stability-96"));
        o.add(v(7427, at(ca, 7427, 1) == 1, "PROVEN[initial versus recursive flag: pushforward-compression flag equal " + (at(ca, 7427, 4) == 1) + ", recomputed post-fold flag equal " + (at(ca, 7427, 5) == 1) + "]", PROVEN, P_FINITE, "fold-cascade-96"));
        o.add(v(7428, count(ca, 7428) == 1, at(ca, 7428, 1) == 1 ? "PROVEN[cascade commutation: the recomputed tensor commutes with the initial frame]" : "NOT_DERIVED[cascade commutation fails for the recomputed post-fold tensor: no equality theorem]", at(ca, 7428, 1) == 1 ? PROVEN : NOT_DERIVED, P_FINITE, "fold-cascade-96"));
        o.add(v(7429, at(ca, 7429, 1) == 1, "PROVEN[rank and saturation separate: chi = 1 witness with rank(U) = n = " + at(ca, 7429, 2) + "]", PROVEN, P_FINITE, "fold-cascade-96"));
        o.add(v(7430, at(ca, 7430, 1) == 1 && at(ca, 7430, 2) == 0 && at(ca, 7430, 3) == 0, "FOLD_DIRECTION[LINE for simple spectra (Rayleigh-Ritz); ORIENTATION_NOT_DETERMINED; UPDATE_LAW_ABSENT: no dynamics link]", CONDITIONAL, P_FINITE, "fold-cascade-96"));
        // ================= Block C: transition chain
        o.add(v(7431, at(tr, 7431, 1) == 1, "PROVEN[chi_k = S_total / (A/(4 G_k)): the normalisation 4 cancels in every ratio]", PROVEN, P_THEOREM, "fold-transition-96"));
        o.add(v(7432, at(tr, 7432, 4) == -1, "PROVEN[[G_k] = L^" + at(tr, 7432, 2) + ", [G_(k-1)] = L^" + at(tr, 7432, 3) + ", [gamma_k] = L^" + at(tr, 7432, 4) + "; [chi] = L^" + at(tr, 7432, 5) + " (k-dim region), L^" + at(tr, 7432, 6) + " ((k-1)-dim region)]", PROVEN, P_THEOREM, "fold-transition-96"));
        o.add(v(7433, at(tr, 7433, 1) == mathematics.topology.CCDRBoxFoldGeometry.CONTENT_PRESERVED, "PROVEN[coarea convention: content preserved (source: information is not lost), ratio exponent " + at(tr, 7433, 2) + "; fixed-density alternative exponent " + at(tr, 7433, 3) + "]", PROVEN, P_DECLARED, "fold-transition-96"));
        o.add(v(7434, count(tr, 7434) == at(tr, 7438, 2), "PROVEN[pre-event A_pre on " + count(tr, 7434) + " box-axis cases (CCDRBoxFoldGeometry.coareaQuotient)]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7435, count(tr, 7435) == at(tr, 7438, 2), "PROVEN[post-event A_post on " + count(tr, 7435) + " box-axis cases]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7436, cnt(tr, 7436, r -> i(r[5]) == 1) > 0, "PROVEN[corrected quotient ratio (chi'/chi)/gamma = A_pre/A_post = l_a + 1/Sigma' (content preserved); the shortened Sigma/Sigma' differs on " + cnt(tr, 7436, r -> i(r[5]) == 1) + "/" + count(tr, 7436) + " box-axis cases]", PROVEN, P_THEOREM, "fold-transition-96"));
        o.add(v(7437, count(tr, 7437) == at(tr, 7438, 2), "PROVEN[fixed-density alternative computed separately on " + count(tr, 7437) + " cases (not the source convention)]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7438, at(tr, 7438, 3) == at(tr, 7438, 2) && at(tr, 7438, 4) == at(tr, 7438, 2), "PROVEN[exact box regression: " + at(tr, 7438, 3) + "/" + at(tr, 7438, 2) + " content and " + at(tr, 7438, 4) + " density closed forms over " + at(tr, 7438, 1) + " boxes]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7439, at(tr, 7439, 1) == 0 && at(tr, 7439, 2) == 1, "UPDATE_LAW_ABSENT[the quotient is deterministic given (box, axis) but no native update operator is typed]", NOT_DERIVED, P_DECLARED, "fold-transition-96"));
        o.add(v(7440, at(tr, 7440, 1) == at(tr, 7438, 2), "PROVEN[one dimension at a time: " + at(tr, 7440, 1) + " quotients lower the dimension by exactly one]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7441, at(tr, 7441, 1) == 1 && at(tr, 7441, 2) == 0, "PROVEN[local saturation chi_k(U) >= 1 is a regional predicate and does not imply rank one]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7442, at(tr, 7442, 1) == at(tr, 7442, 2) + 1, "PROVEN[regional event X_" + at(tr, 7442, 1) + " -> X_" + at(tr, 7442, 2) + "]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7443, count(tr, 7443) > 0, "CONDITIONAL[re-trigger requires (1 - f) gamma (chi'/chi) >= 1: " + cnt(tr, 7443, r -> i(r[7]) == 1) + "/" + count(tr, 7443) + " supplied (gamma, f) cases re-trigger; gamma not numeric in the source]", CONDITIONAL, P_FINITE, "fold-transition-96"));
        o.add(v(7444, at(tr, 7444, 1) == 1, "UNDERDETERMINED[residue fraction f symbolic in [0, 1)]", UNDERDETERMINED, P_DECLARED, "fold-transition-96"));
        o.add(v(7445, at(tr, 7445, 2) == at(tr, 7445, 1) && at(tr, 7445, 3) == 1, "CONDITIONAL[termination iff f > 1 - 1/rho on " + at(tr, 7445, 2) + "/" + at(tr, 7445, 1) + " grid points; conditional on gamma]", CONDITIONAL, P_FINITE, "fold-transition-96"));
        o.add(v(7446, at(tr, 7446, 2) == at(tr, 7446, 1) && at(tr, 7446, 3) > 0, "PROVEN[sequential versus direct: final chi order-independent on " + at(tr, 7446, 2) + "/" + at(tr, 7446, 1) + " pairs; legality order-dependent on " + at(tr, 7446, 3) + "]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7447, at(tr, 7447, 1) == 1 && at(tr, 7447, 2) == 0, "SCOPED_CONFLUENCE[final outcome confluent; event legality not confluent]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7448, at(tr, 7448, 1) == at(tr, 7438, 2) && at(tr, 7448, 2) == 0, "CONDITIONAL[transfer bounds l_a + min/(n-1) <= ratio/gamma <= l_a + max/(n-1) on " + at(tr, 7448, 1) + " cases; gamma not numeric; 3D CDT optional (AD-165)]", CONDITIONAL, P_FINITE, "fold-transition-96"));
        o.add(v(7449, count(tr, 7449) == 1, "PROVEN[perturbed event stability: threshold margin " + fr(tr, 7449, 1, 2) + ", admissible extent perturbation " + fr(tr, 7449, 3, 4) + "]", PROVEN, P_FINITE, "fold-transition-96"));
        o.add(v(7450, at(tr, 7450, 1) == 0 && at(tr, 7450, 3) == 1, "TRANSITION_S96[quotient derived on the box carrier; UPDATE_LAW_ABSENT; saturation regional; re-trigger and termination conditional on gamma; confluence scoped]", UNDERDETERMINED, P_FINITE, "fold-transition-96"));
        // ================= Block D: Q generator and gluing
        o.add(v(7451, at(qg, 7451, 2) == Session96Q.FIBRE_DIM && at(qg, 7451, 3) == 1, "PROVEN[Q input carrier: " + at(qg, 7451, 1) + " stars, fibre C^" + at(qg, 7451, 2) + ", standard Gram positive; native and supplied-iota branches typed apart]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7452, at(qg, 17452, 5) > 0, "PROVEN[local generator B_s = sum P_N: " + at(qg, 17452, 2) + "/" + at(qg, 17452, 1) + " Hermitian, " + at(qg, 17452, 3) + " with top multiplicity 2, " + at(qg, 17452, 5) + " exact rank-2 projectors]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7453, at(qg, 7453, 2) == at(qg, 7451, 1), "PROVEN[self-adjoint on the finite fibre C^" + at(qg, 7453, 1) + " (no boundary): " + at(qg, 7453, 2) + " stars]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7454, at(qg, 7454, 3) == at(qg, 7454, 1) * at(qg, 7454, 2), "PROVEN[U(5) equivariance B(gN) = g B g* on " + at(qg, 7454, 3) + " exact identities]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7455, at(qg, 7455, 2) == 1, "PROVEN[gap: discrete spectrum; " + at(qg, 7455, 3) + "/" + at(qg, 7455, 1) + " stars with an isolated rank-2 top cluster]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7456, count(qg, 7456) == 1, "PROVEN[isolated eigenspace: " + at(qg, 7456, 2) + " multiplicity-2 tops, " + at(qg, 7456, 1) + " degenerate tops]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7457, at(qg, 7457, 1) == at(qg, 7455, 3), "PROVEN[gap stability: admissible perturbation radius >= " + fr(qg, 7457, 2, 3) + " on " + at(qg, 7457, 1) + " gapped stars]", PROVEN, P_THEOREM, "q-generator-96"));
        o.add(v(7458, at(qg, 7458, 2) == at(qg, 7458, 1) && at(qg, 7458, 3) == at(qg, 7458, 1) && at(qg, 7458, 4) == at(qg, 7458, 1), "LOCAL_Q[" + at(qg, 7458, 1) + " exact local projectors (idempotent, rank 2, Hermitian, " + at(qg, 7458, 5) + " U(5)-equivariant); " + at(qg, 7458, 6) + " equal the label plane]", PROVEN, P_FINITE, "q-generator-96"));
        o.add(v(7459, count(ql, 7459) == 1, "PROVEN[overlap data: " + at(ql, 7459, 1) + " vertex fibres, " + at(ql, 7459, 2) + " distinct, " + at(ql, 7459, 3) + " shared; " + at(ql, 7459, 4) + " native inter-component transition maps]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7460, at(ql, 7460, 1) > 0, "PROVEN[cocycle: " + at(ql, 7460, 2) + "/" + at(ql, 7460, 1) + " intra-component triangles flat, " + (at(ql, 7460, 1) - at(ql, 7460, 2)) + " carry curvature; " + at(ql, 7460, 3) + " inter-component triples with native transitions]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7461, at(ql, 7461, 1) == 0 && at(ql, 7461, 2) == 0, "NOT_DERIVED[no descent data across components; clique closure is not native gluing (AD-161)]", NOT_DERIVED, P_USER, "q-gluing-96"));
        o.add(v(7462, at(ql, 7462, 1) == 0, "PROVEN[gluing obstruction: no native inter-component transport (" + at(ql, 7462, 2) + " components)]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7463, count(ql, 7463) == 1, "PROVEN[path independence: " + at(ql, 7463, 2) + "/" + at(ql, 7463, 1) + " fundamental cycles with identity holonomy; " + at(ql, 7463, 3) + " complexes path-independent]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7464, count(ql, 7464) == 1, "UNDERDETERMINED[Q versus holonomy plane (H-HOL-D): unique " + at(ql, 7464, 1) + ", family " + at(ql, 7464, 2) + ", none " + at(ql, 7464, 3) + "; graph-scoped]", UNDERDETERMINED, P_FINITE, "q-gluing-96"));
        o.add(v(7465, count(ql, 7465) == 1, "PROVEN[connection compatibility: " + at(ql, 7465, 1) + " components preserve a unique plane, " + at(ql, 7465, 2) + " fix no rank-2 projector]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7466, at(ql, 7466, 1) > 0, "PROVEN[Tannakian category of the holonomy representations: " + at(ql, 7466, 1) + " objects]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7467, at(ql, 7467, 1) == 1 && at(ql, 7467, 2) == 1, "NO_NATIVE_P_Q[End_T(L) = C (dim " + at(ql, 7467, 1) + "): no native rank-2 projector]", NOT_DERIVED, P_FINITE, "q-gluing-96"));
        o.add(v(7468, at(ql, 7468, 2) == 0, "CONDITIONAL[H-ISO branch (status code " + at(ql, 7468, 1) + ") needs a supplied iota; kept apart from the native branch]", CONDITIONAL, P_PREMISE, "q-gluing-96"));
        o.add(v(7469, count(ql, 7469) == 1 && at(ql, 7469, 2) == 0, "UNDERDETERMINED[Q_ISO versus Q_hol: " + at(ql, 7469, 1) + " post-hoc realisable planes, " + at(ql, 7469, 2) + " forced]", UNDERDETERMINED, P_FINITE, "q-gluing-96"));
        o.add(v(7470, at(ql, 7470, 3) == 1, "PROVEN[countermodel: the Kaehler-angle plane (omega = " + fr(ql, 7470, 1, 2) + ") satisfies every frozen native condition]", PROVEN, P_FINITE, "q-gluing-96"));
        o.add(v(7471, at(ql, 7471, 5) == 0, "NOT_DERIVED[common-plane criterion: native transitions " + (at(ql, 7471, 1) == 1) + ", local gapped generator " + (at(ql, 7471, 2) == 1) + ", cocycle " + (at(ql, 7471, 3) == 1) + ", unique invariant plane " + (at(ql, 7471, 4) == 1) + "]", NOT_DERIVED, P_FINITE, "q-gluing-96"));
        o.add(v(7472, allRows(qg, 7472, r -> i(r[2]) == 1) && count(qg, 7472) == 5, "PROVEN[Q-generator countermodels: no gap, degenerate, non-self-adjoint, non-equivariant update, failed cocycle each rejected by its check]", PROVEN, P_FINITE, "q-generator-96"));
        int qGlobal = at(ql, 7475, 1);
        o.add(v(7473, at(ql, 7473, 2) == 0, "Q_ARROW[LOCAL_ONLY: " + at(ql, 7473, 1) + " stars with a local exact Q; no global Q]", UNDERDETERMINED, P_FINITE, "q-gluing-96"));
        o.add(v(7474, count(ql, 7474) == 3, "Q_TERMINAL_MATRIX[" + matStr(ql) + "]", UNDERDETERMINED, P_FINITE, "q-gluing-96"));
        o.add(v(7475, qGlobal >= 0 && qGlobal < QCODES.length, "Q_CARRIER[" + QCODES[Math.max(0, Math.min(QCODES.length - 1, qGlobal))] + "]", qCls(qGlobal), P_FINITE, "q-gluing-96"));
        // ================= Block E: A3 / Kempf
        o.add(v(7476, at(km, 7476, 1) == at(km, 7476, 4), "PROVEN[84-star census: " + at(km, 7476, 1) + " stars, " + at(km, 7476, 2) + " one-line, " + at(km, 7476, 3) + " multi-line]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7477, count(km, 17477) == 1, "PROVEN[torus discrepancy: flag-torus unstable " + at(km, 17477, 1) + ", standard-torus unstable " + at(km, 17477, 2) + ", semistable in both " + at(km, 17477, 3) + ", standard-only " + at(km, 17477, 4) + "]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7478, at(km, 7478, 1) == Session96Kempf.PLUCKER_DIM, "DECLARED[SL(5) on P((Lambda^2 C^5)^(+k)), O(1), trace-form norm, rank " + at(km, 7478, 4) + "]", PROVEN, P_DECLARED, "a3-kempf-96"));
        boolean complete = at(km, 7479, 4) == 1;
        o.add(v(7479, at(km, 7479, 5) == 0, (complete ? "PROVEN" : "UNDERDETERMINED") + "[instability predicate: " + at(km, 7479, 1) + " certified unstable, " + at(km, 7479, 2) + " certified semistable, " + at(km, 7479, 3) + " unclassified]", complete ? PROVEN : UNDERDETERMINED, P_FINITE, "a3-kempf-96"));
        boolean kempfAll = at(km, 17480, 2) == at(km, 17480, 1);
        o.add(v(7480, count(km, 17480) == 1, (kempfAll ? "PROVEN" : "KEMPF_SCOPE_INCOMPLETE") + "[Kempf optimum certified on " + at(km, 17480, 2) + "/" + at(km, 17480, 1) + " unstable stars (Kempf 1978 Thm 3.4 single-weight criterion)]", kempfAll ? PROVEN : UNDERDETERMINED, P_THEOREM, "a3-kempf-96"));
        o.add(v(7481, allRows(km, 7481, r -> i(r[4]) == (i(r[3]) == 0 ? 1 : 0)), "PROVEN[optimal 1-PS unique only up to P(x)-conjugacy: " + count(km, 7481) + " parabolic types, family dim = dim U_P]", PROVEN, P_THEOREM, "a3-kempf-96"));
        o.add(v(7482, count(km, 7482) == 1, "PROVEN[Kempf filtrations: " + at(km, 7482, 1) + " certified, " + at(km, 7482, 2) + " equal to the label-plane flag, weights exact on " + at(km, 7482, 3) + "]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7483, count(km, 7483) == 1, "PROVEN[Hesselink strata: " + at(km, 7483, 1) + " semistable, " + at(km, 7483, 2) + " unstable with certified optimum, " + at(km, 7483, 3) + " uncertified]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7484, at(km, 7484, 2) == 0, "INITIAL_ONLY[" + at(km, 7484, 1) + " Kempf filtrations equal the initial spectral flag; no recursive cascade flag is defined]", UNDERDETERMINED, P_FINITE, "a3-kempf-96"));
        o.add(v(7485, count(km, 7485) == 1, "PROVEN[Pluecker-Gram restatement: stabiliser 18 / commutant 13 on " + at(km, 7485, 1) + " one-line stars; U5 characterisation = A3 on " + at(km, 7485, 2) + " stars (restatement, not a derivation)]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7486, count(km, 7486) == 1, "PROVEN[invariant blindness: " + at(km, 7486, 1) + " unstable stars with a nonzero bracket, " + at(km, 7486, 2) + " one-line stars with a nonzero bracket]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7487, at(km, 7487, 1) > 0, "PROVEN[incidence covariants: " + at(km, 7487, 1) + " patterns]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7488, count(km, 7488) == 1, "PROVEN[U(5)/Hermitian data: commutant 13 on " + at(km, 7488, 1) + " one-line and " + at(km, 7488, 2) + " multi-line stars]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7489, at(km, 7489, 2) == 0, "PROVEN[stabiliser theorem: " + at(km, 7489, 1) + " one-line stars with sl5 stabiliser 18, no exception]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7490, at(km, 7490, 3) == 1, "NOT_DERIVED[descent: " + at(km, 7490, 2) + "/" + at(km, 7490, 1) + " generators in the native ideal; an A3 generator is needed]", NOT_DERIVED, P_FINITE, "a3-kempf-96"));
        o.add(v(7491, at(km, 7491, 2) == 1, "CONDITIONAL[candidate selector 'certified Kempf type (2,3) with filtration = label plane' selects " + at(km, 7491, 1) + " stars = the one-line set; the type (2,3) is a declared target shape]", CONDITIONAL, P_PREMISE, "a3-kempf-96"));
        o.add(v(7492, allRows(km, 7492, r -> i(r[2]) == 1) && count(km, 7492) == 5, "PROVEN[falsification suite: 5/5 checks pass]", PROVEN, P_FINITE, "a3-kempf-96"));
        o.add(v(7493, count(km, 7493) == 4, "DECLARED[selector ingredient status: " + statusStr(km) + "]", PROVEN, P_DECLARED, "a3-kempf-96"));
        int a3 = at(km, 7494, 1);
        o.add(v(7494, a3 >= 0 && a3 < A3CODES.length, "A3_DECISION[" + A3CODES[Math.max(0, Math.min(A3CODES.length - 1, a3))] + "]", a3Cls(a3), a3 == Session96Kempf.A3_PREMISE ? P_PREMISE : P_FINITE, "a3-kempf-96"));
        o.add(v(7495, at(km, 7495, 4) == a3, "A3_KEMPF_TERMINAL[" + A3CODES[Math.max(0, Math.min(A3CODES.length - 1, a3))] + "; " + at(km, 7495, 1) + " classified, " + at(km, 7495, 2) + " optima certified, cascade equality " + (at(km, 7495, 3) == 1) + "]", a3Cls(a3), a3 == Session96Kempf.A3_PREMISE ? P_PREMISE : P_FINITE, "a3-kempf-96"));
        // ================= Block F: comparators (EXTERNAL_COMPARATOR, never STRICT)
        o.add(v(7496, at(c8, 7496, 3) == 1, "PROVEN[two typed branches CC08_WHY_SM and CCM07_ALR; a merged comparator object is rejected]", PROVEN, P_EXTERNAL, "comparator-cc08-96"));
        o.add(v(7497, at(c8, 7497, 4) == 1 && at(c8, 7497, 6) == 1, "COMPARATOR[CC08 initial A = M2(H) + M4(C): dim_R " + at(c8, 7497, 1) + "; commutant of (A, J) dim " + at(c8, 7497, 2) + " (F_p bound) = " + at(c8, 7497, 3) + " exact witnesses, a field => irreducible; separating rank " + at(c8, 7497, 5) + "]", PROVEN, P_EXTERNAL, "comparator-cc08-96"));
        o.add(v(7498, at(c8, 7498, 3) == 1 && at(c8, 7498, 2) == 1, "COMPARATOR[CC08 grading: A^ev = H_R + H_L + M4(C), dim_R " + at(c8, 7498, 1) + "]", PROVEN, P_EXTERNAL, "comparator-cc08-96"));
        o.add(v(7499, at(c8, 7499, 2) == 1 && at(c8, 7499, 3) == 1 && at(c8, 7499, 6) == 1, "COMPARATOR[CC08 order one: A_F = C + H + M3(C) (dim " + at(c8, 7499, 1) + ") satisfies order 0 and 1; A^ev fails; linear order-one closure dim " + at(c8, 7499, 4) + ", largest subalgebra inside it dim " + at(c8, 7499, 5) + "; the quadratic order-one form on the complement has no non-zero real zero => A_F maximal]", PROVEN, P_EXTERNAL, "comparator-cc08-96"));
        o.add(v(7500, at(c8, 7500, 6) == 1, "COMPARATOR[CC08 finite data: H_F = C^" + at(c8, 7500, 1) + " (" + at(c8, 7500, 2) + " + " + at(c8, 7500, 3) + "), J^2 = 1, JD = DJ, J Gamma = -Gamma J: KO-dimension 6]", PROVEN, P_EXTERNAL, "comparator-cc08-96"));
        o.add(v(7501, at(c7, 7501, 4) == 1, "COMPARATOR[CCM07 A_LR = C + H_L + H_R + M3(C) (dim " + at(c7, 7501, 1) + ") is reducible on M_F: P_R + J P_R J^-1 commutes with A_LR and J]", PROVEN, P_EXTERNAL, "comparator-ccm07-96"));
        o.add(v(7502, at(c7, 7502, 4) == 1, "COMPARATOR[CCM07 bimodule M_F = E + E^0, dim " + at(c7, 7502, 1) + " = " + at(c7, 7502, 2) + " + " + at(c7, 7502, 3) + "; faithful]", PROVEN, P_EXTERNAL, "comparator-ccm07-96"));
        o.add(v(7503, at(c7, 7503, 2) == 1 && at(c7, 7503, 3) == 1, "COMPARATOR[CCM07 off-diagonal T: " + at(c7, 7503, 1) + " entries, Majorana nu_R - nu_R-bar only, commutes with J]", PROVEN, P_EXTERNAL, "comparator-ccm07-96"));
        o.add(v(7504, at(c7, 7504, 2) == 1 && at(c7, 7504, 3) == 1, "COMPARATOR[CCM07 maximal A(T) = {a : [a, T] = 0}: dim " + at(c7, 7504, 1) + ", closed, equal to C + H + M3(C)]", PROVEN, P_EXTERNAL, "comparator-ccm07-96"));
        o.add(v(7505, at(c7, 7505, 1) == 1 && at(c7, 7505, 2) == 1, "PROVEN[generation count N = 3 is an INPUT of CCM07 (multiplicity space C^N); order one holds at N = 1 independently of N]", PROVEN, P_EXTERNAL, "comparator-ccm07-96"));
        o.add(v(7506, at(c7, 7506, 3) == 1, "PROVEN[comparator-stage separation: CC08 irreducibility holds at its initial stage and fails at the CCM07 A_LR stage; not transplanted]", PROVEN, P_EXTERNAL, "comparator-ccm07-96"));
        o.add(v(7507, at(cn, 7507, 3) == 0, "NOT_DERIVED[native finite algebra candidate unavailable: global Q " + QCODES[Math.max(0, Math.min(QCODES.length - 1, at(cn, 7507, 1)))] + ", A3 " + A3CODES[Math.max(0, Math.min(A3CODES.length - 1, at(cn, 7507, 2)))] + "]", NOT_DERIVED, P_FINITE, "comparator-native-96"));
        o.add(v(7508, count(cn, 7508) == 2, "COMPARATOR[representation: " + at(cn, 7508, 2) + " isotypes, max multiplicity " + at(cn, 7508, 3) + " (both branches)]", PROVEN, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7509, allRows(cn, 7509, r -> i(r[2]) == 1), "COMPARATOR[first-order condition holds on both branch final algebras]", PROVEN, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7510, allRows(cn, 7510, r -> i(r[2]) == 1), "COMPARATOR[real structure and grading: KO-6 signs on both branches]", PROVEN, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7511, at(cn, 7511, 2) == 1 && at(cn, 7511, 3) == 1 && at(cn, 7511, 5) == 1, "COMPARATOR[D_F: " + at(cn, 7511, 1) + " nonzero entries, odd, JD = DJ, " + at(cn, 7511, 4) + " Yukawa blocks, Majorana block present]", PROVEN, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7512, at(cn, 7512, 1) == 1, "COMPARATOR[Higgs/fluctuation module: " + at(cn, 7512, 1) + " physical doublet, " + at(cn, 7512, 2) + " triplets (AD-156 criterion, comparison only)]", PROVEN, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7513, at(cn, 7513, 3) == 1, "FAMILY_NOT_DERIVED[Yukawa values are generic fixtures; the family number N is an input of both comparators]", NOT_DERIVED, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7514, count(cn, 7514) == 2, "COMPARATOR[cross-branch: CC08 " + atK(cn, 7514, Session96Comparator.CC08_WHY_SM, 2) + " -> " + atK(cn, 7514, Session96Comparator.CC08_WHY_SM, 3) + ", CCM07 " + atK(cn, 7514, Session96Comparator.CCM07_ALR, 2) + " -> " + atK(cn, 7514, Session96Comparator.CCM07_ALR, 3) + "; irreducible at the initial stage only for CC08]", PROVEN, P_EXTERNAL, "comparator-native-96"));
        o.add(v(7515, at(cn, 7515, 1) == 1 && at(cn, 7515, 3) == 0, "SPECTRAL_COMPARATOR[both comparators reproduced as EXTERNAL_COMPARATOR; no native data fed; STRICT unchanged; spectral layer UNDERDETERMINED]", UNDERDETERMINED, P_EXTERNAL, "comparator-native-96"));
        // ================= Block G: orientation and chirality
        o.add(v(7516, at(ch, 7516, 1) == 1 && at(ch, 7516, 3) == 0, "ORIENTATION_FREE_Z2[eps o_y is a free Z_2 datum (fold-orientation-rule); locally orientable, no native global section]", UNDERDETERMINED, P_FINITE, "fold-chirality-96"));
        o.add(v(7517, at(ch, 7517, 1) == 1 && at(ch, 7517, 2) == 1 && at(ch, 7517, 5) == 1, "PROVEN[Clifford: gamma^1..4 exact over Q(i), gamma5 = gamma^1 gamma^2 gamma^3 gamma^4 anticommutes; omega_5 is a scalar (D = 5 omega central)]", PROVEN, P_FINITE, "fold-chirality-96"));
        o.add(v(7518, at(ch, 7518, 1) == 1 && at(ch, 7518, 3) == 0, "LIFT_SIGN_FREE[(Gamma^5)^2 = +1: Pin+ lift of the y-reflection exists with " + at(ch, 7518, 2) + " lifts +-Gamma^5; the sign is not fixed by native data]", UNDERDETERMINED, P_FINITE, "fold-chirality-96"));
        o.add(v(7519, at(ch, 7519, 1) == 0 && at(ch, 7519, 5) == 0, "PROVEN[fixed points: the native fold is a quotient (no involution, " + at(ch, 7519, 2) + " fixed points); box reflection " + at(ch, 7519, 3) + "; S^1/Z_2 " + at(ch, 7519, 4) + " (not native)]", PROVEN, P_FINITE, "fold-chirality-96"));
        o.add(v(7520, atK(ch, 7520, 1, 3) == 0, "NOT_DERIVED[parity at the first fixed point: " + atK(ch, 7520, 1, 2) + " allowed, not fixed natively]", NOT_DERIVED, P_PREMISE, "fold-chirality-96"));
        o.add(v(7521, atK(ch, 7520, 2, 3) == 0 && at(ch, 7521, 2) == 0, "NOT_DERIVED[parity at the second fixed point; " + at(ch, 7521, 1) + " (eps_1, eps_2) assignments, none native]", NOT_DERIVED, P_PREMISE, "fold-chirality-96"));
        o.add(v(7522, count(ch, 7522) == 4, "CONDITIONAL[zero modes of Gamma^5 d_y on S^1/Z_2 with (1 - eps_i gamma5) psi = 0: kernel dims " + kerStr(ch) + "]", CONDITIONAL, P_PREMISE, "fold-chirality-96"));
        o.add(v(7523, count(ch, 7523) == 4, "CONDITIONAL[chiral kernel: eps_1 = eps_2 = e gives a single gamma5 = e Weyl sector; eps_1 != eps_2 gives none]", CONDITIONAL, P_PREMISE, "fold-chirality-96"));
        o.add(v(7524, at(ch, 7524, 1) == 0 && at(ch, 7524, 2) == 1 && at(ch, 7524, 3) == 1, "NOT_DERIVED[single chiral mode not forced natively; permitted for eps_1 = eps_2, excluded for eps_1 != eps_2]", NOT_DERIVED, P_FINITE, "fold-chirality-96"));
        o.add(v(7525, at(ch, 7525, 1) == 1 && at(ch, 7525, 2) == 1, "PROVEN[orientation/holonomy: fold orientation free, lift sign free, S95 holonomy det = 1 " + (at(ch, 7525, 3) == 1) + " (trivial orientation character); spectral flow not computed]", PROVEN, P_FINITE, "fold-chirality-96"));
        o.add(v(7526, at(ch, 7526, 1) > 0, "PROVEN[" + at(ch, 7526, 1) + " hand-inserted parity countermodels rejected as native (provenance PREMISE_SUPPLIED)]", PROVEN, P_FINITE, "fold-chirality-96"));
        o.add(v(7527, at(ch, 7527, 1) == 1 && at(ch, 7527, 2) == 1, "PROVEN[5D/4D notation: Gamma^(5) is not an independent chirality (omega_5 scalar); gamma5_(4) is the 4D grading]", PROVEN, P_FINITE, "fold-chirality-96"));
        o.add(v(7528, at(ch, 7528, 2) == 0, "UNDERDETERMINED[local-to-global orientation: " + at(ch, 7528, 1) + " local orientations, no native transition data, obstruction not determined]", UNDERDETERMINED, P_FINITE, "fold-chirality-96"));
        o.add(v(7529, count(ch, 7529) == 4, "DECLARED[chirality provenance: fixed points " + PROV7529[atK(ch, 7529, 1, 2)] + ", parities " + PROV7529[atK(ch, 7529, 2, 2)] + ", lift sign " + PROV7529[atK(ch, 7529, 3, 2)] + ", orientation " + PROV7529[atK(ch, 7529, 4, 2)] + "]", PROVEN, P_DECLARED, "fold-chirality-96"));
        o.add(v(7530, at(ch, 7530, 1) == Session96Chirality.CHIRALITY_NOT_DERIVED && at(ch, 7530, 2) == Session96Chirality.CHIRALITY_CONDITIONAL, "CHIRALITY_NOT_DERIVED[native]; CONDITIONAL[S^1/Z_2 with supplied eps_1 = eps_2: " + at(ch, 7530, 3) + "-dim Weyl sector]", NOT_DERIVED, P_FINITE, "fold-chirality-96"));
        // ================= Block H: E8
        o.add(v(7531, at(ea, 7531, 1) == 0, "PROVEN[E8 inner Z5 grading input: Jacobi failures " + at(ea, 7531, 1) + "; g0 roots " + at(ea, 7531, 2) + ", g1 roots " + at(ea, 7531, 3) + "]", PROVEN, P_FINITE, "e8-support-enumerate"));
        o.add(v(7532, at(ea, 7532, 4) == 1, "PROVEN[bounded enumeration within " + at(ea, 7532, 3) + " supports per size, " + at(ea, 7532, 2) + " GiB, " + at(ea, 7532, 1) + " s (wall time in telemetry)]", PROVEN, P_FINITE, "e8-support-enumerate"));
        o.add(v(7533, count(ea, 7533) == Session96E8.MAX_SIZE, "CLASSIFICATION[algorithm A: " + supStr(ea, 7533) + "; total " + at(ea, 17533, 1) + " / " + at(ea, 17533, 2) + "]", PROVEN, P_FINITE, "e8-support-enumerate"));
        o.add(v(7534, count(eb, 17534) == Session96E8.MAX_SIZE && at(eb, 7534, 2) == 8, "CLASSIFICATION[algorithm B: " + supStr(eb, 17534) + "; total " + at(eb, 27534, 1) + " / " + at(eb, 27534, 2) + "; " + at(eb, 7534, 2) + " simple reflections]", PROVEN, P_FINITE, "e8-support-independent"));
        o.add(v(7535, at(ec, 17535, 1) == 1, "PROVEN[support counts reconciled on " + at(ec, 17535, 2) + " sizes (A = B)]", PROVEN, P_FINITE, "e8-vinberg-carrier"));
        o.add(v(7536, allRows(ec, 7535, r -> r[4].equals(r[5])), "PROVEN[W0 orbits: union-find over 40 reflections (A) = BFS over 8 simple reflections (B); largest support size " + at(ec, 7536, 1) + " (S95 frontier " + at(ec, 7536, 2) + ")]", PROVEN, P_FINITE, "e8-vinberg-carrier"));
        o.add(v(7537, count(ec, 7537) == at(ec, 7538, 1), "PROVEN[characteristic coweight h with C c = 2 solved on " + cnt(ec, 7537, r -> i(r[7]) == 1) + "/" + count(ec, 7537) + " orbit representatives; integral on 240 roots for " + at(ec, 7538, 3) + "]", PROVEN, P_FINITE, "e8-vinberg-carrier"));
        o.add(v(7538, count(ec, 7538) == 1, "PROVEN[generic nilpotent carrier data: " + at(ec, 7538, 2) + " pi-systems, " + at(ec, 7538, 4) + " positive, " + at(ec, 7538, 5) + " pass all three of " + at(ec, 7538, 1) + " representatives]", PROVEN, P_FINITE, "e8-vinberg-carrier"));
        o.add(v(7539, at(ec, 7539, 1) == 0 && at(ec, 7539, 2) == 0, "E8_CARRIER_UNDERDETERMINED[Vinberg completeness and local flatness not implemented]", UNDERDETERMINED, P_FINITE, "e8-vinberg-carrier"));
        o.add(v(7540, at(ec, 7540, 1) == Session96E8.SUPPORT_ENUMERATED && at(ec, 7540, 2) == Session96E8.E8_CARRIER_UNDERDETERMINED, "SUPPORT_ENUMERATED; E8_CARRIER_UNDERDETERMINED[supports 1..8 classified up to W0 by two implementations; carrier classification incomplete]", UNDERDETERMINED, P_FINITE, "e8-vinberg-carrier"));
        // ================= Integration (T7541-T7546): computed from the verdicts above
        VERDICTS = o;
        RationalMatrix dg = registered("diagram-96"); int arrowsOK = 0; for (int k = 0; k < ARROWS.length; k++) if (atK(dg, 7541, k, 1) >= 0) arrowsOK++;
        o.add(v(7541, arrowsOK == ARROWS.length, "INTEGRATION_GRAPH[" + arrowStr() + "]", PROVEN, P_FINITE, "diagram-96"));
        RationalMatrix pv = registered("provenance-96");
        o.add(v(7542, at(pv, 17542, 3) == 0, "PROVENANCE_CLOSURE[" + at(pv, 17542, 1) + " verdicts preceding T7542 (T7396-T7541); " + at(pv, 17542, 3) + " PREMISE_SUPPLIED objects entering an arrow claimed native/derived]", PROVEN, P_FINITE, "provenance-96"));
        RationalMatrix gt = registered("gate-96"); int[] sl = strictLayers(), sp = splitLayers();
        o.add(v(7543, at(gt, 17543, 1) == Session94Terminal.label(sl), "SST96_STRICT[" + layerStr(sl) + "] => " + LABELS[Session94Terminal.label(sl)], UNDERDETERMINED, P_THEOREM, "gate-96"));
        o.add(v(7544, at(gt, 17544, 2) == 1 && at(gt, 17544, 3) == 0, "SST96_SPLIT_ALL[" + layerStr(sp) + "] => " + LABELS[Session94Terminal.label(sp)] + " (AD-85 pending; separate, does not govern)", UNDERDETERMINED, P_USER, "gate-96"));
        boolean linked = true; for (int k : COMMON_ORIGIN_ARROWS) if (worst(ARROW_SRC[k]) != 0) linked = false;
        o.add(v(7545, !linked, linked ? "COMMON_ORIGIN[typed native arrows from the transition objects to the SM objects]" : "SEPARATE_PROGRAMMES[missing link: " + missingStr() + "]", linked ? PROVEN : NOT_DERIVED, P_FINITE, "diagram-96"));
        o.add(v(7546, at(gt, 17546, 1) == at(gt, 17546, 2) && at(gt, 17546, 3) == NEG_CONTROLS, "GATE_V31[" + at(gt, 17546, 2) + "/" + at(gt, 17546, 1) + " synthetic cases over " + LAYERS.length + " layers; " + at(gt, 17546, 3) + " negative controls rejected; diagram generated from T-verdicts (" + ARROWS.length + " arrows)]", PROVEN, P_FINITE, "gate-96"));
        return o; }

    static final String[] QCODES = {"Q_NATIVE", "LOCAL_ONLY", "Q_CONDITIONAL", "Q_NOT_DERIVED", "NO_GO_SCOPED"};
    static int qCls(int c) { return c == Session96Q.Q_NATIVE ? PROVEN : c == Session96Q.Q_LOCAL_ONLY ? UNDERDETERMINED : c == Session96Q.Q_CONDITIONAL ? CONDITIONAL : c == Session96Q.Q_NOT_DERIVED ? NOT_DERIVED : NO_GO; }
    static String matStr(RationalMatrix ql) { StringBuilder b = new StringBuilder(); for (int r = 0; r < ql.rows(); r++) if (ql.get(r, 0).equals(R(7474))) b.append(b.length() > 0 ? ", " : "").append(QCODES[i(ql.get(r, 1))]).append(" on ").append(ql.get(r, 2)).append(" component(s)"); return b.toString(); }
    static final String[] A3CODES = {"A3_DERIVED", "A3_CONDITIONAL", "A3_PREMISE", "A3_NOT_SELECTED", "A3_NO_GO_SCOPED"};
    static int a3Cls(int c) { return c == Session96Kempf.A3_DERIVED ? PROVEN : c == Session96Kempf.A3_CONDITIONAL || c == Session96Kempf.A3_PREMISE ? CONDITIONAL : c == Session96Kempf.A3_NOT_SELECTED ? NOT_DERIVED : NO_GO; }
    static final String[] STATUS = {"NATIVE", "DERIVED", "DECLARED", "PREMISE_SUPPLIED"};
    static String statusStr(RationalMatrix km) { StringBuilder b = new StringBuilder(); for (int r = 0; r < km.rows(); r++) if (km.get(r, 0).equals(R(7493))) b.append(b.length() > 0 ? ", " : "").append(km.get(r, 1)).append(" ").append(STATUS[i(km.get(r, 2))]); return b.toString(); }
    static final String[] PROV7529 = {"NATIVE", "", "SOURCE_CONDITIONAL", "PREMISE_SUPPLIED"};
    static String kerStr(RationalMatrix ch) { StringBuilder b = new StringBuilder(); for (int r = 0; r < ch.rows(); r++) if (ch.get(r, 0).equals(R(7522))) b.append(b.length() > 0 ? ", " : "").append("(").append(ch.get(r, 1)).append(", ").append(ch.get(r, 2)).append(") -> ").append(ch.get(r, 3)); return b.toString(); }
    static String supStr(RationalMatrix m, long tag) { StringBuilder b = new StringBuilder(); for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) b.append(b.length() > 0 ? ", " : "").append("|S| = ").append(m.get(r, 1)).append(": ").append(m.get(r, 2)).append("/").append(m.get(r, 3)); return b.toString(); }

    static Session94Terminal.V find(int task) { if (VERDICTS == null) return null; for (Session94Terminal.V x : VERDICTS) if (x.task == task) return x; return null; }
    /** S96 verdicts, then the S93 identifiability layers (T6905, T6925, T6945) carried unchanged; S95 tasks are not re-run (their S96 successors are the layer sources). */
    static Session94Terminal.V anyFind(int s) { Session94Terminal.V x = find(s); if (x != null) return x; if (s >= 7381) return null; for (Session93Terminal.V y : Session93Terminal.verdicts()) if (y.task == s) return new Session94Terminal.V(y.task, y.star, y.label, y.cls, y.prov, y.source); return null; }
    static final String[] LABELS = {"SM_STRUCT_DERIVED_OVER[I96]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"};
    static final String[] LAYERS = {"RANK_IDENTIFIABILITY", "LOCAL_MAP", "CAPACITY", "CONNECTION", "FOLD_DIRECTION", "Q_CARRIER", "A3", "CARRIER", "SPECTRAL", "ORIENTATION", "FAMILY", "TRANSITION", "COMMON_ORIGIN"};
    static final int[][] LAYER_SRC = {{6905}, {6925}, {6945}, {7463, 7464}, {7430}, {7475}, {7495}, {7467}, {7515}, {7530}, {7505, 7513}, {7450}, {7545}};
    static String layerStr(int[] c) { StringBuilder b = new StringBuilder(); for (int k = 0; k < c.length; k++) b.append(k > 0 ? ", " : "").append(LAYERS[k]).append("=").append(c[k]); return b.toString(); }
    /** T7541 arrows in the order occupancy -&gt; mode -&gt; direction -&gt; fold -&gt; Q -&gt; A3 -&gt; finite comparator -&gt; orientation/chirality; sources are T-verdicts. */
    static final String[] ARROWS = {"occupancy->mode", "mode->direction", "direction->fold", "fold->Q", "Q->A3", "A3->finite comparator", "finite comparator->spectral", "->orientation/chirality", "transition->SM objects"};
    static final int[][] ARROW_SRC = {{7397, 7402}, {7416, 7413}, {7430, 7428}, {7473, 7475}, {7491, 7494}, {7507}, {7515}, {7530}, {7450, 7473, 7507}};
    /** Arrows that must be native for a common origin (T7545): mode-&gt;direction, direction-&gt;fold, fold-&gt;Q, Q-&gt;A3, A3-&gt;comparator, transition-&gt;SM. */
    static final int[] COMMON_ORIGIN_ARROWS = {1, 2, 3, 4, 5, 8};
    static String arrowStr() { StringBuilder b = new StringBuilder(); for (int k = 0; k < ARROWS.length; k++) b.append(k > 0 ? "; " : "").append(ARROWS[k]).append(" ").append(new String[]{"NATIVE", "CONDITIONAL", "MISSING"}[worst(ARROW_SRC[k])]); return b.toString(); }
    static String missingStr() { StringBuilder b = new StringBuilder(); for (int k : COMMON_ORIGIN_ARROWS) if (worst(ARROW_SRC[k]) != 0) b.append(b.length() > 0 ? ", " : "").append(ARROWS[k]); return b.toString(); }
    static int code(int cls) { return Session94Terminal.code(cls); }
    static int worst(int[] src) { int w = 0; for (int s : src) { Session94Terminal.V x = anyFind(s); w = Math.max(w, x == null ? 2 : code(x.cls)); } return w; }
    static int capped(int[] src) { int w = worst(src); if (w != 0) return w; boolean allWeak = true; for (int s : src) { Session94Terminal.V x = anyFind(s); if (x == null || !Session94Terminal.WEAK.contains(x.prov)) allWeak = false; } return allWeak ? 1 : 0; }
    static int[] strictLayers() { int[] o = new int[LAYERS.length]; for (int k = 0; k < o.length; k++) o[k] = capped(LAYER_SRC[k]); return o; }
    static int[] splitLayers() { int[] o = new int[LAYERS.length]; for (int k = 0; k < o.length; k++) { int w = 0; for (int src : LAYER_SRC[k]) { Session94Terminal.V x = anyFind(src); int c = x == null ? 2 : (x.prov == P_PREMISE || x.prov == P_USER) ? Math.min(code(x.cls), 1) : code(x.cls); w = Math.max(w, c); } o[k] = w; } return o; }
    /** Declared (Rule 121 allow-list): AD-85 pending, SPLIT_ALL does not govern, number of negative gate controls. */
    static final int AD85_PENDING = 1, SPLIT_GOVERNS = 0, NEG_CONTROLS = 3, MISSING_TASK = 7999;

    /** T7543, T7544, T7546 ({@code CCDRFinitePath.gate-96}). Input []. STRICT [7543, layer, code], [17543, label]; SPLIT_ALL [7544, layer, code], [17544, label, AD-85 pending, governs]; gate v31 [7546, case, expected, got], [17546, #cases, #passed, #negative controls rejected]. */
    public static RationalMatrix gate96(RationalVector v) { noArg(ints(v, "gate-96 takes []"), "gate-96"); return tableOf(t -> { if (VERDICTS == null) verdicts();
        int[] s = strictLayers(), p = splitLayers(); for (int k = 0; k < s.length; k++) t.row(7543, k, s[k]); t.row(17543, Session94Terminal.label(s)); for (int k = 0; k < p.length; k++) t.row(7544, k, p[k]); t.row(17544, Session94Terminal.label(p), AD85_PENDING, SPLIT_GOVERNS);
        int n = LAYERS.length, last = n - 1; int[][] cases = {new int[n], Session94Terminal.ones(n, 1), Session94Terminal.ones(n, 2), Session94Terminal.with(new int[n], last / 2, 1), Session94Terminal.with(new int[n], last / 3, 2), Session94Terminal.with(Session94Terminal.ones(n, 1), last, 2), Session94Terminal.with(new int[n], 0, 3)};
        int[] exp = {0, 1, 2, 1, 2, 2, 3};
        int pass = 0; for (int k = 0; k < cases.length; k++) { int g = Session94Terminal.label(cases[k]); if (g == exp[k]) pass++; t.row(7546, k, exp[k], g); }
        int rej = 0; if (capped(new int[]{7478}) == 1) rej++; if (worst(new int[]{MISSING_TASK}) == 2) rej++; if (Session94Terminal.label(Session94Terminal.with(new int[n], last, 1)) != 0) rej++;
        t.row(17546, cases.length, pass, rej); }); }

    static final String[] NONCLAIMS = {"nothing adopted (AD-97 NOT YET)", "occupancy kernel: source specification incomplete (region, normalisation, origin); c_W dimensionally inconsistent as stated; Lorentzian W_k signed",
            "fold direction: a LINE for simple spectra only; ORIENTATION_NOT_DETERMINED; UPDATE_LAW_ABSENT; mode-direction map absent", "Q: local exact projectors only; no native gluing (AD-161); End_T(L) = C; H-ISO conditional on a supplied iota",
            "A3: Kempf types certified only where a tested torus fixes the point; the (2,3) selector is a declared target shape", "comparators CC08 and CCM07 are EXTERNAL_COMPARATOR, typed separately; N = 3 is an input",
            "chirality NOT_DERIVED natively; conditional on a supplied S^1/Z_2 with eps_1 = eps_2", "E8: supports enumerated (two implementations); carrier classification underdetermined",
            "STRICT governs; SPLIT_ALL separate (AD-85 pending)", "CI_NOT_RUN unless stated"};

    /** T7541 diagram and star discipline ({@code CCDRFinitePath.diagram-96}). Input []. [7541, arrow, class (worst code over sources), #sources, sha48(arrow)]; [27546, #star verdicts, violations]. */
    public static RationalMatrix diagram96(RationalVector v) { noArg(ints(v, "diagram-96 takes []"), "diagram-96"); return tableOf(t -> { verdicts(); for (int k = 0; k < ARROWS.length; k++) t.row(7541, k, worst(ARROW_SRC[k]), ARROW_SRC[k].length, sha48(ARROWS[k]));
        int st = 0, un = 0; for (Session94Terminal.V x : verdicts()) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED[")) un++; } t.row(27546, st, un); }); }

    /** T7542 ({@code CCDRFinitePath.provenance-96}). Input []. [7542, task, star, class, provenance, sha48(label), sha48(source)]; [17542, #verdicts, #star, #premise objects entering a native arrow]; Rule 47 [27542, layer, worst, capped, differs (1/0)]. */
    public static RationalMatrix provenance96(RationalVector v) { noArg(ints(v, "provenance-96 takes []"), "provenance-96"); return tableOf(t -> { int st = 0; for (Session94Terminal.V x : verdicts()) { if (x.star) st++; t.row(7542, x.task, x.star, x.cls, x.prov, sha48(x.label), sha48(x.source)); }
        int hidden = 0; for (int[] src : ARROW_SRC) if (worst(src) == 0) for (int s : src) { Session94Terminal.V x = anyFind(s); if (x != null && x.prov == P_PREMISE) hidden++; }
        t.row(17542, verdicts().size(), st, hidden); for (int k = 0; k < LAYERS.length; k++) { int w = worst(LAYER_SRC[k]), c = capped(LAYER_SRC[k]); t.row(27542, k, w, c, w != c); } }); }

    /** T7550 ({@code CCDRFinitePath.export-session96}). Input []. [7550, #S96 ops digested, sha48 of each]; [17550, next task]. */
    public static RationalMatrix exportSession96(RationalVector v) { noArg(ints(v, "export-session96 takes []"), "export-session96"); return tableOf(t -> { List<RationalMatrix> M = new ArrayList<>(); for (Object[] o : Session96Export.ops()) if (!"export-session96".equals(o[0])) M.add(((Session90Export.Op) o[1]).run(new long[0]));
        Object[] r = new Object[M.size() + 1]; r[0] = M.size(); for (int k = 0; k < M.size(); k++) r[k + 1] = sha48(Session90Terminal.digest(M.get(k))); t.row(7550, r); t.row(17550, NEXT_TASK); }); }
    static final int NEXT_TASK = 7551;
}
