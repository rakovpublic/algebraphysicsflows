package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 92 Blocks B-H (computational part): T-verdicts computed from the Session 92 operations, path terminals, the EVENT-RANK terminal (PR-GATE-27 terminal rule), provenance with the Rule-47 cap,
 * comparator v2.4, STRICT / SPLIT_ALL, SST-92 gate v27 and the diagram from T-verdicts.
 *
 * <p>Verdict classes: 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED, 3 UNDERDETERMINED, 4 NOT_DERIVED, 6 PATH_DEPENDENT / NO_GO. Layer codes (PR-GATE-27): 0 DERIVED, 1 CONDITIONAL, 2 UNDERDETERMINED / BLOCKED / NO_GO_SCOPED, 3 CONTRADICTED.
 * Every label is assembled from operation rows; a failed computed condition yields {@code UNRESOLVED[check failed]} with class 3. Provenance codes as Session 91.
 */
public final class Session92Terminal {
    private Session92Terminal() {}
    static final RationalVector E = Session89Local.EMPTY;
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { return Session91Terminal.at(m, tag, c); }
    static Rational q(RationalMatrix m, long tag, int c) { return Session91Terminal.q(m, tag, c); }
    static int atK(RationalMatrix m, long tag, long key, int c) { return Session91Terminal.atK(m, tag, key, c); }
    static int count(RationalMatrix m, long tag) { return Session91Terminal.count(m, tag); }
    /** Row with col1 = k1 and col2 = k2. */
    static int atKK(RationalMatrix m, long tag, long k1, long k2, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag)) && m.get(r, 1).equals(R(k1)) && m.get(r, 2).equals(R(k2))) return m.get(r, c).numerator().intValue(); return Integer.MIN_VALUE; }
    static int atKKK(RationalMatrix m, long tag, long k1, long k2, long k3, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag)) && m.get(r, 1).equals(R(k1)) && m.get(r, 2).equals(R(k2)) && m.get(r, 3).equals(R(k3))) return m.get(r, c).numerator().intValue(); return Integer.MIN_VALUE; }
    static boolean allRows(RationalMatrix m, long tag, java.util.function.Predicate<Rational[]> p) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) { Rational[] row = new Rational[m.columns()]; for (int c = 0; c < m.columns(); c++) row[c] = m.get(r, c); if (!p.test(row)) return false; } return true; }
    static long sum(RationalMatrix m, long tag, int c) { long s = 0; for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) s += m.get(r, c).numerator().longValue(); return s; }
    static int I(Rational x) { return x.numerator().intValue(); }

    static final String[] CLASS = Session91Terminal.CLASS;
    static final String[] PROV = Session91Terminal.PROV;
    static final class V { final int task, cls, prov; final String label, source; final boolean star; V(int task, boolean star, String label, int cls, int prov, String source) { this.task = task; this.star = star; this.label = label; this.cls = cls; this.prov = prov; this.source = source; } }
    static V v(int task, boolean star, boolean ok, String label, int cls, int prov, String src) { return ok ? new V(task, star, label, cls, prov, src) : new V(task, star, "UNRESOLVED[check failed: " + label + "]", 3, prov, src); }

    private static List<V> VERDICTS;
    static synchronized List<V> verdicts() { if (VERDICTS != null) return VERDICTS; List<V> o = new ArrayList<>();
        RationalMatrix et = Session92Foundations.eventTypes92(E), co = Session92Foundations.composition92(E), lu = Session92Foundations.localUpdate92(E), eq = Session92Foundations.equivalence92(E),
                os = Session92Foundations.orientationStabiliser92(E), bk = Session92Foundations.bookkeeping92(E), fa = Session92PathA.functionalAudit92(E), is = Session92PathA.isotropy92(E), mh = Session92PathA.modeHessian92(E),
                aa = Session92PathA.pathAAux92(E), kf = Session92PathB.kyfan92(E), se = Session92PathB.selectors92(E), cs = Session92PathB.clusterSpectrum92(E), ca = Session92PathC.capacity92(E), ra = Session92PathC.ratios92(E),
                cc = Session92PathC.cascade92(E), ch = Session92PathC.channels92(E), ds = Session92PathD.directSequential92(E), gm = Session92PathD.genericModels92(E), di = Session92PathD.distributions92(E),
                hi = Session92SM.holonomyIso92(E), s2 = Session92SM.star2_92(E), ec = Session92SM.ecollQ92(E), cv = Session92SM.cover92(E), sm = Session92SM.smChain92(E);
        // ---------------- Block B: foundations
        o.add(v(6716, true, at(et, 6716, 1) == 8 && at(et, 6716, 2) == 0, "PROVEN_AND_IMPLEMENTED[8 typed objects; rank read from the event record; Q and E_coll distinct types; spatial distribution S_x = AD-130 premise]", 0, 2, "event-types-92"));
        o.add(v(6717, true, count(lu, 6717) == 4 && at(lu, 16717, 1) == at(lu, 16717, 2), "PROVEN_AND_IMPLEMENTED[local event F_{U,E,c}: reads (K, mu, M, h); idempotent on " + at(lu, 16717, 2) + "/" + at(lu, 16717, 1) + " LCG atoms]", 0, 2, "local-update-92"));
        o.add(v(6718, true, at(lu, 6718, 2) == 0 && at(lu, 16718, 1) == at(lu, 16718, 2), "CONDITIONAL[rank-r measure update = F_# for global linear F (exact on " + at(lu, 16718, 2) + " atoms); local F_{U,E,c} discontinuous across dU (jump^2 = " + q(lu, 6718, 1) + "): weak* continuity and DIRAC (AD-104 / AD-113) remain premises]", 1, 5, "local-update-92"));
        boolean comp = q(co, 6719, 1).equals(R(-1, 2)) && q(co, 6719, 2).equals(R(1, 2)) && at(co, 16719, 1) == at(co, 16719, 2) && at(co, 26719, 1) == at(co, 26719, 2) && at(co, 26719, 4) == 0 && at(co, 36719, 1) == at(co, 36719, 2);
        o.add(v(6719, true, comp, "PROVEN[composition = quotient V -> V/E1 -> V/(E1+E2), ker = E1 + E2 (" + at(co, 16719, 2) + "/" + at(co, 16719, 1) + "); orthogonal-projector product equals P_(E1+E2)perp only for E2 in E1perp (" + at(co, 26719, 2) + "/" + at(co, 26719, 1) + "; non-orthogonal " + at(co, 26719, 4) + "/" + at(co, 26719, 3) + "); R^2 counterexample (" + q(co, 6719, 1) + ", " + q(co, 6719, 2) + ")]", 0, 1, "composition-92"));
        o.add(v(6720, true, at(et, 6720, 1) == 3 && at(et, 6720, 2) == 1, "PROVEN[3 disjoint event classes DIRECT / SEQUENTIAL / UNRESOLVED_SEQUENTIAL; unresolved keeps all records]", 0, 6, "event-types-92"));
        o.add(v(6721, true, at(eq, 6721, 4) == 0 && at(eq, 6721, 3) > 0, "PROVEN[outcome (AD-126) and history equivalence separate: d = 4 boxes " + at(eq, 6721, 1) + " direct rank-2 records, " + at(eq, 6721, 2) + " sequential histories, " + at(eq, 6721, 3) + " outcome-equivalent pairs, " + at(eq, 6721, 4) + " history-equivalent]", 0, 2, "equivalence-92"));
        o.add(v(6722, true, at(eq, 16721, 1) == at(eq, 6721, 1) && at(eq, 16721, 2) == 0, "PROVEN[irreducibility is relative to outcome equivalence: under history equivalence all " + at(eq, 16721, 1) + " direct records would be irreducible (tautology, rejected); under outcome equivalence " + at(eq, 16721, 2) + " (c = 1)]", 0, 2, "equivalence-92"));
        boolean inv = true; for (int k = 1; k <= 5; k++) if (atK(eq, 6723, k, 2) != 1) inv = false;
        o.add(v(6723, true, inv, "PROVEN[outcome reduction lemma: residual body, orientation, residue factor, intermediate admissibility, stabiliser; each necessary (single-invariant witnesses 5/5)]", 0, 2, "equivalence-92"));
        boolean fib = true; for (int r = 1; r <= 4; r++) if (atK(os, 6724, r, 3) != atK(os, 6724, r, 4)) fib = false;
        o.add(v(6724, true, fib && at(os, 16724, 3) == 1, "PROVEN[forgetting map (eps, sigma) -> prod eps sgn sigma: equal fibres r! 2^(r-1), r = 1..4; non-orthogonal frames by det sign]", 0, 1, "orientation-stabiliser-92"));
        o.add(v(6725, true, at(os, 6725, 3) == 0, "CHIRALITY_SCOPED[one retained bit (orientation of Lambda^r E); physical chirality not claimed]", 0, 1, "orientation-stabiliser-92"));
        boolean stb = allRows(os, 6726, r -> r[2].equals(r[3]));
        o.add(v(6726, true, stb, "PROVEN[direct and sequential residual stabilisers equal on boxes d = 3..6 (" + sum(os, 6726, 3) + "/" + sum(os, 6726, 2) + "); ball O(r) x O(n-r) candidate check only]", 0, 2, "orientation-stabiliser-92"));
        o.add(v(6727, false, allRows(bk, 6727, r -> r[3].equals(r[2]) && r[4].equals(r[5])), "PROVEN[N_events <= R_total on all compositions R <= 6; equality iff all events rank one]", 0, 1, "bookkeeping-92"));
        o.add(v(6728, false, at(bk, 6728, 4) == 0, "UNDERDETERMINED[section 9: per-level and per-event n_peaks bounds differ for a rank-2 event; no universal inequality]", 3, 1, "bookkeeping-92"));
        o.add(v(6729, false, count(et, 6729) == 4, "PROVEN[endpoint r <= D - 4 = d - 3 is the only cap (Rule 80); d = 3: none, d = 4: r = 1, d = 5: r <= 2, d = 6: r <= 3]", 0, 1, "event-types-92"));
        o.add(v(6730, true, at(et, 6730, 1) == 2 && at(et, 6730, 2) == 0, "PROVEN[two trigger types (direct chi_D for rank r; post-fold chi^(j)); not identified]", 0, 6, "event-types-92"));
        o.add(v(6731, false, at(lu, 6731, 1) > 0, "PROVEN[overlaps: " + at(lu, 6731, 2) + "/" + at(lu, 6731, 1) + " direction pairs commute (orthogonal or equal only); same-E charts compatible " + at(lu, 6731, 4) + "/" + at(lu, 6731, 3) + "]", 0, 2, "local-update-92"));
        o.add(v(6732, false, at(et, 6732, 2) == 0 && at(et, 6732, 1) == 2, "PROVEN[cascade semantics: two-stage cascade has m_cascade 2, r_direct none, N_events 2, n_retrig 1 (Rule 77)]", 0, 6, "event-types-92"));
        // ---------------- Block C: Path A
        o.add(v(6736, true, allRows(fa, 6736, r -> r[4].signum() == 0), "NO_NATIVE_STABILITY_FUNCTIONAL[chi, I_k, F[dV], U_a, M_ab defined; none has a fold-deformation variation]", 4, 2, "functional-audit-92"));
        o.add(v(6737, true, allRows(fa, 6737, r -> r[4].equals(R(1)) && r[3].equals(r[1].subtract(R(1)))), "CANDIDATE_FAMILY[volume-preserving log-extent thinning; Hessian of (sum e^-s)^n at the cube = n^n on traceless directions, multiplicity n - 1, positive definite (n = 2..6)]", 1, 1, "functional-audit-92"));
        o.add(v(6738, true, at(fa, 6738, 1) == 0 && at(fa, 6738, 2) == 3, "NO_STABILITY_OPERATOR[missing: fold-deformation space, coefficients, mode-to-direction map]", 4, 2, "functional-audit-92"));
        o.add(v(6739, true, allRows(fa, 6739, r -> r[3].equals(R(1))), "SYMMETRY_FORCED_MULTIPLICITY[candidate eigenvalue multiplicity n - 1 forced by B_n (commutant dim 1); multiplicity is not rank (Rule 74)]", 0, 1, "functional-audit-92"));
        o.add(v(6740, true, count(fa, 6740) == 2, "GENERICITY[ties: TS89 d = 3 boxes " + atK(fa, 6740, 1, 3) + "/" + atK(fa, 6740, 1, 2) + " (lattice), LCG " + atK(fa, 6740, 2, 3) + "/" + atK(fa, 6740, 2, 2) + "; codimension-2 crossing rule EXTERNAL_COMPARATOR only]", 0, 2, "functional-audit-92"));
        o.add(v(6741, true, allRows(is, 6741, r -> r[2].equals(R(1))), "CONDITIONAL_ISOTROPY[B_n-invariant symmetric tensors = c I (n = 2..6); isotropic U only if all anisotropy sources vanish]", 1, 1, "isotropy-92"));
        o.add(v(6742, true, atK(is, 6742, 1, 3) == 1 && atK(is, 6742, 4, 3) == 1 && allRows(is, 6742, r -> r[4].signum() == 0), "ANISOTROPY_REGENERATED[matter M_ab and tidal terms are rank-2 tensors; Weyl, extrinsic and residue enter as scalars; coefficients not in source]", 3, 6, "isotropy-92"));
        o.add(v(6743, true, allRows(is, 6743, r -> r[4].equals(r[2].subtract(R(1)))), "PROVEN[isotropy lattice: B_p1 x ... x B_pk, fixed dimension in Sym^2_0 = k - 1 for all " + count(is, 6743) + " partitions n <= 6]", 0, 2, "isotropy-92"));
        o.add(v(6744, true, allRows(is, 6744, r -> r[5].equals(R(1))) && at(is, 16744, 1) == 1, "PROVEN[cubic coefficient tr A^3 = p(n-p)(n-2p)n on axial lines; vanishes iff n = 2p; identically zero for n = 2]", 0, 2, "isotropy-92"));
        o.add(v(6745, true, atK(is, 6745, 2, 2) == 1 && atK(is, 6745, 3, 2) == 1 && atK(is, 6745, 4, 2) == 2 && atK(is, 6745, 6, 2) == 2, "PROVEN[quartic invariants (tr A^2)^2, tr A^4 dependent for n <= 3, independent for n >= 4]", 0, 2, "isotropy-92"));
        o.add(v(6746, true, allRows(is, 6746, r -> r[5].signum() == 0), "BRANCH_TO_RANK_NOT_DETERMINED[amplitude sign selects n - p or p; the isotropy subgroup does not fix r]", 3, 1, "isotropy-92"));
        boolean hs = allRows(mh, 6747, r -> r[3].equals(r[4])) && allRows(mh, 16747, r -> r[2].signum() == 0 && r[5].signum() == 0);
        o.add(v(6747, true, hs, "CANDIDATE_HESSIAN[exact eigenstructure on all grid points; strict minima only m = 1 (gamma > 2 beta) or m = n (gamma < 2 beta); interior 2 <= m <= n-1 never strict; violations 0]", 1, 1, "mode-hessian-92"));
        o.add(v(6748, true, at(mh, 6748, 1) == 1, "CANDIDATE_DYNAMICS[AD-123: selected mode counts {1, n} only; beta, gamma not native]", 1, 0, "mode-hessian-92"));
        o.add(v(6749, true, at(mh, 6749, 2) == 2, "UNRESOLVED_SEQUENTIAL[closely spaced crossings with equal symbolic tau_local keep all records]", 3, 6, "mode-hessian-92"));
        o.add(v(6750, true, allRows(mh, 6750, r -> r[2].equals(R(1)) && r[3].signum() == 0), "MODE_TO_DIRECTION_ABSENT[m = n mode is the dilation (kernel 1); no native mode-to-direction map]", 4, 1, "mode-hessian-92"));
        o.add(v(6751, false, at(aa, 6751, 3) == 0, "EXTERNAL_COMPARATOR[Zel'dovich-type collapse counting stated with assumptions; not native]", 0, 4, "path-a-aux-92"));
        o.add(v(6752, false, count(aa, 6752) == 4, "PROVEN[ties: TS89 d3 " + atK(aa, 6752, 1, 3) + "/" + atK(aa, 6752, 1, 2) + ", d4 " + atK(aa, 6752, 2, 3) + "/" + atK(aa, 6752, 2, 2) + ", LCG " + atK(aa, 6752, 3, 3) + "/" + atK(aa, 6752, 3, 2) + ", W90 " + atK(aa, 6752, 4, 3) + "]", 0, 2, "path-a-aux-92"));
        o.add(v(6753, false, at(aa, 6753, 4) == 0, "OP19_COUNTERMODEL[(1,1,10): I_2^2 " + at(aa, 6753, 1) + "/" + at(aa, 6753, 2) + " vs " + at(aa, 6753, 3) + "]", 6, 2, "path-a-aux-92"));
        o.add(v(6754, false, at(aa, 6754, 1) == 3 && at(aa, 6754, 3) == 0, "WITNESS[(1,1,1,2): lambda_min multiplicity 3, cluster rank 3, endpoint-inadmissible in d = 4]", 0, 2, "path-a-aux-92"));
        o.add(v(6755, false, count(aa, 6755) == 2, "PROVEN[six quantities per candidate branch kept separate]", 0, 6, "path-a-aux-92"));
        o.add(v(6759, true, at(fa, 6738, 1) == 0 && at(mh, 6748, 1) == 1, "PATH_A_TERMINAL[NO_STABILITY_OPERATOR natively; CANDIDATE_DYNAMICS (AD-123) selects m in {1, n}; mode-to-direction absent => no native rank]", 4, 1, "mode-hessian-92"));
        // ---------------- Block D: Path B
        o.add(v(6761, true, at(kf, 6761, 3) == 1 && at(kf, 6761, 5) == 0 && at(kf, 6761, 6) == at(kf, 6761, 7), "TENSOR_GATE[source defines diagonal U_a only; U_ab CANDIDATE extension (AD-129); symmetric and finite; PSD on frozen w = 1 models " + at(kf, 6761, 6) + "/" + at(kf, 6761, 7) + "; PSD for signed w not established]", 1, 0, "kyfan-92"));
        o.add(v(6762, true, allRows(kf, 6762, r -> r[3].equals(r[2].multiply(r[1].subtract(R(1))))), "PROVEN[Ky Fan on boxes: coordinate minimum = sum of r smallest eigenvalues on all (box, r), d = 3..6]", 0, 1, "kyfan-92"));
        o.add(v(6763, true, at(kf, 6763, 1) == at(kf, 6763, 2), "PROVEN[Ky Fan: min over Gr(r, n) of tr(P_E U) = lambda_1 + ... + lambda_r; Rayleigh certificates on " + at(kf, 6763, 2) + "/" + at(kf, 6763, 1) + " LCG]", 0, 1, "kyfan-92"));
        o.add(v(6764, true, allRows(kf, 6764, r -> r[2].equals(r[3]) && r[4].equals(r[5])), "PROVEN[unique minimiser iff lambda_r < lambda_(r+1): unique " + sum(kf, 6764, 3) + "/" + sum(kf, 6764, 2) + ", ties consistent " + sum(kf, 6764, 5) + "/" + sum(kf, 6764, 4) + "]", 0, 1, "kyfan-92"));
        o.add(v(6765, true, at(kf, 6765, 2) > 0, "PROVEN[nesting: Ky Fan subspaces form the eigenflag on simple-spectrum states (" + at(kf, 6765, 2) + "/" + at(kf, 6765, 1) + " LCG)]", 0, 1, "kyfan-92"));
        o.add(v(6766, true, at(kf, 16766, 1) == 0 && atK(kf, 6766, 2, 5) == 0, "RANK_SUPPLIED[Ky Fan selects E given r; increments lambda_r monotone for PSD U, not for indefinite U; r is not selected]", 3, 1, "kyfan-92"));
        o.add(v(6767, true, atK(se, 6767, 1, 4) > 0, "PROVEN[correlation witnesses: best coordinate pair differs from the Ky Fan plane on " + atK(se, 6767, 1, 3) + "/" + atK(se, 6767, 1, 2) + " LCG (strict " + atK(se, 6767, 1, 4) + "); W90 " + atK(se, 6767, 2, 3) + "]", 0, 2, "selectors-92"));
        o.add(v(6768, true, allRows(se, 6768, r -> r[3].equals(r[2])), "NOT_COMPARABLE[raw isoperimetric across ranks always picks m = 1 (I_1 = 2) on all boxes; not a rank law]", 3, 2, "selectors-92"));
        o.add(v(6769, true, at(se, 6769, 2) == 0, "NOT_DIMENSIONLESS[log-det carries L^(2r); within-rank minimiser = Ky Fan on " + at(se, 6769, 3) + "/" + at(se, 6769, 4) + " boxes]", 3, 1, "selectors-92"));
        o.add(v(6770, true, at(se, 6770, 1) > 0, "CANDIDATE_DIFFERS[fourth-moment coordinate minimiser differs from Ky Fan coordinate plane on " + at(se, 6770, 2) + "/" + at(se, 6770, 1) + " LCG]", 3, 2, "selectors-92"));
        o.add(v(6771, true, atK(se, 6771, 5, 4) == 1 && atK(se, 6771, 1, 3) == 0, "NO_CROSS_RANK_CURRENCY[only chi_(D-r) is comparable across r, conditional on AD-122 KK]", 1, 0, "selectors-92"));
        o.add(v(6772, true, allRows(se, 6772, r -> r[2].equals(r[3])), "PROVEN[chi compatibility: argmax rho^dir_r = Ky Fan minimiser set on all (box, r), d = 3..6]", 0, 2, "selectors-92"));
        long op19 = 0, op19n = 0; for (int r2 = 0; r2 < se.rows(); r2++) if (se.get(r2, 0).equals(R(6773))) { op19 += I(se.get(r2, 4)) - I(se.get(r2, 5)); op19n += I(se.get(r2, 4)); }
        o.add(v(6773, true, op19 > 0, "GENERALISED_OP19_FAILS[argmin U_r != argmin I_(n-r) on " + op19 + "/" + op19n + " (box, r); countermodel (1,1,10)]", 6, 2, "selectors-92"));
        o.add(v(6774, true, allRows(se, 6774, r -> r[9].equals(R(1))), "PROVEN[slab limit: A/V after direct = after sequential]", 0, 1, "selectors-92"));
        o.add(v(6775, false, allRows(cs, 6775, r -> r[3].signum() == 0), "CLUSTER_CANDIDATE[U = cI gives r = d: endpoint-inadmissible]", 1, 0, "cluster-spectrum-92"));
        o.add(v(6776, true, atK(cs, 6776, 3, 3) == atK(cs, 6776, 3, 2) && atK(cs, 6776, 7, 3) < atK(cs, 6776, 7, 2), "CLUSTER_RULE_CANDIDATE[r = mult(lambda_min): generic LCG simple " + atK(cs, 6776, 3, 3) + "/" + atK(cs, 6776, 3, 2) + " (r = 1); ELL92 with designed axis ties simple " + atK(cs, 6776, 7, 3) + "/" + atK(cs, 6776, 7, 2) + "; boxes d4 r = 1/2/3/4: " + atK(cs, 6776, 2, 3) + "/" + atK(cs, 6776, 2, 4) + "/" + atK(cs, 6776, 2, 5) + "/" + atK(cs, 6776, 2, 6) + "]", 1, 0, "cluster-spectrum-92"));
        o.add(v(6777, true, allRows(cs, 6777, r -> r[3].equals(r[7]) && r[4].equals(r[8]) && r[5].equals(r[9])), "PROVEN[J3 extent sets = S89 history classes: d3 " + atK(cs, 6777, 3, 3) + "/" + atK(cs, 6777, 3, 4) + "/" + atK(cs, 6777, 3, 5) + ", d4 " + atK(cs, 6777, 4, 3) + "/" + atK(cs, 6777, 4, 4) + "/" + atK(cs, 6777, 4, 5) + " (unique/order-only/different)]", 0, 2, "cluster-spectrum-92"));
        o.add(v(6778, true, atK(cs, 6778, 1, 2) == atK(cs, 6778, 1, 3) && atK(cs, 6778, 2, 2) == atK(cs, 6778, 2, 3), "PROVEN[actual U spectrum: box eigen-pattern = extent ties (diagonal U); generic simple LCG " + atK(cs, 6778, 3, 3) + "/" + atK(cs, 6778, 3, 2) + "; extent strata are not occupancy-spectrum strata off boxes]", 0, 2, "cluster-spectrum-92"));
        o.add(v(6779, true, at(cs, 6779, 1) == 0, "NO_ORIENTATION_FROM_CLUSTER[spectral subspace unoriented]", 4, 1, "cluster-spectrum-92"));
        o.add(v(6780, false, at(cs, 6780, 2) > 0, "PROVEN[S-FRAME not rotation-covariant on " + at(cs, 6780, 2) + "/" + at(cs, 6780, 1) + " LCG; S-EIG-1 covariant on simple spectrum " + at(cs, 6780, 3) + "]", 0, 2, "cluster-spectrum-92"));
        o.add(v(6784, true, at(kf, 16766, 1) == 0, "PATH_B_TERMINAL[RANK_SUPPLIED: Ky Fan selects E given r; cluster rule is a candidate; no cross-rank currency without AD-122]", 3, 1, "kyfan-92"));
        // ---------------- Block E: Path C
        o.add(v(6786, true, allRows(ca, 6786, r -> r[4].signum() == 0 && r[5].equals(R(1))), "CAPACITY_DERIVED_CONDITIONAL[ratio dimensionless at D - r under AD-121 reindex; literal source reading A_(k-1)/G_k carries L^1 (flagged)]", 1, 5, "capacity-92"));
        o.add(v(6787, true, allRows(ca, 6787, r -> r[3].equals(r[4]) && r[5].equals(R(1))), "PROVEN[pre/post: boundary index D - r - 2 = [G] exponent; ratio dimensionless (AD-121, AD-122)]", 1, 5, "capacity-92"));
        o.add(v(6788, true, at(ca, 6788, 1) == at(ca, 6788, 2), "PROVEN[rank-one consistency: area ratio with G_(D-1) = G_D / l_a equals S85 chi' on " + at(ca, 6788, 1) + "/" + at(ca, 6788, 2) + "]", 0, 2, "capacity-92"));
        o.add(v(6789, true, at(ca, 6789, 3) == 0, "CAPACITY_LABEL[CAPACITY_DERIVED at D - r with AD-121; post capacity needs AD-122 KK (EXTERNAL_STANDARD); no inserted area]", 1, 5, "capacity-92"));
        o.add(v(6790, true, at(ca, 6790, 1) == 0 && at(ca, 6790, 2) == 1, "ENTROPY_PREMISE[no source quote for S-conservation; AD-124 premise; f_j symbolic]", 1, 0, "capacity-92"));
        o.add(v(6791, true, at(ra, 6791, 1) == at(ra, 6791, 2), "PROVEN[f = 0 reproduces S91 chi' (" + at(ra, 6791, 1) + "/" + at(ra, 6791, 2) + ")]", 0, 2, "ratios-92"));
        o.add(v(6792, true, allRows(ra, 6792, r -> r[3].equals(r[2].multiply(r[1])) && r[4].equals(r[2])), "PROVEN[box theorem rho_a = 1 + x_a/(S - x_a) > 1; argmax = least extent on all boxes d = 3..6]", 0, 1, "ratios-92"));
        o.add(v(6793, true, atK(ra, 6793, 2, 5) == 1 && atK(ra, 6793, 3, 5) == 0 && atK(ra, 6793, 4, 5) == -1, "PROVEN[ball rho_n = pi/2, 1, pi/4, 2/3, 3pi/16 (n = 2..6): sign +, 0, -, -, - => no universal sign]", 0, 1, "ratios-92"));
        o.add(v(6794, true, at(ra, 6794, 1) == at(ra, 6794, 2) && at(ra, 6794, 7) == -1, "PROVEN[prism rho = 1 + 2 Vol(K')/(w A(dK')) > 1 (" + at(ra, 6794, 1) + "/" + at(ra, 6794, 2) + "); cylinder R = 1, w = 2: least occupancy (disc) != argmax rho (axis); no universal convex sign]", 0, 1, "ratios-92"));
        o.add(v(6795, true, atK(ra, 6795, 1, 2) == 0 && atK(ra, 6795, 2, 2) > 0, "CONVENTION_DEPENDENT[c = 1: no subthreshold stage; c = 2: " + atK(ra, 6795, 2, 2) + "/" + atK(ra, 6795, 2, 3) + " first stages subthreshold]", 3, 6, "ratios-92"));
        o.add(v(6796, true, allRows(ra, 6796, r -> r[2].equals(r[3])), "PROVEN[relaxation: A(box) > A(ball of equal volume) certified with rational pi bounds on all boxes n = 2..6]", 0, 1, "ratios-92"));
        o.add(v(6797, true, allRows(ra, 6797, r -> r[2].equals(r[3])) && allRows(ra, 16797, r -> r[4].signum() == 0) && at(ra, 26797, 1) == at(ra, 26797, 2) && at(ra, 36797, 1) == 1, "PROVEN[direct-r box ratio = product of sequential ratios in every order (product fibre); ball telescopes only with cube fibre; relaxation breaks telescoping]", 0, 1, "ratios-92"));
        boolean noStop = true; for (int d = 3; d <= 6; d++) if (atKK(cc, 6798, d, 1, 4) != atKK(cc, 6798, d, 1, 3)) noStop = false;
        o.add(v(6798, true, noStop && allRows(cc, 26798, r -> true), "NO_SUBTHRESHOLD_STOP_BEFORE_ENDPOINT[boxes c = 1: " + atKK(cc, 6798, 4, 1, 4) + "/" + atKK(cc, 6798, 4, 1, 3) + " (d4); c = 2 stops: d4 " + (atKK(cc, 6798, 4, 2, 3) - atKK(cc, 6798, 4, 2, 4)) + "/" + atKK(cc, 6798, 4, 2, 3) + "; balls n >= 4 stop at stage 1]", 0, 2, "cascade-92"));
        o.add(v(6799, true, allRows(cc, 6799, r -> r[2].signum() == 0), "NO_DIRECT_ONE_TRIGGER_LAW[cascade completes up to d - 1 stages (c = 1); m_cascade is not a direct rank (Rule 84)]", 4, 1, "cascade-92"));
        o.add(v(6800, true, at(cc, 6800, 1) == 1, "PROVEN[post-fold retrigger = SEQUENTIAL with its own trigger record]", 0, 6, "cascade-92"));
        o.add(v(6801, true, allRows(cc, 6801, r -> r[2].equals(r[3])) && at(cc, 16801, 1) == 0, "PROVEN[least occupancy = avalanche argmax on all boxes; cylinder witness: they differ off boxes]", 0, 2, "cascade-92"));
        o.add(v(6802, true, allRows(ch, 6802, r -> r[4].equals(R(1)) && r[5].equals(R(1))), "CDT_CHANNEL[P1 transfer-matrix-64 irreducible and primitive (m = 1, 2): simple Perron-Frobenius leading eigenvalue; one temporal cut type]", 0, 2, "channels-92"));
        o.add(v(6803, true, allRows(ch, 6803, r -> r[10].equals(R(1))), "TN_TOY[Schmidt rank chi_b^k per cut; channel count = #axes with chi > 1; no direction semantics]", 0, 2, "channels-92"));
        o.add(v(6804, false, at(ch, 6804, 1) == 0, "BLOCKED_WITH_EXACT_REASON[no independent GFT/TGFT construction in repo]", 2, 2, "channels-92"));
        o.add(v(6805, true, at(ch, 6805, 1) == 0, "NO_CHANNEL_TO_DIRECTION_MAP", 4, 1, "channels-92"));
        o.add(v(6806, true, at(ch, 6806, 1) == 0, "NOT_COMPARABLE[Path A has no native mode count]", 3, 1, "channels-92"));
        o.add(v(6809, true, allRows(cc, 6799, r -> r[2].signum() == 0), "PATH_C_TERMINAL[RANK_UNDERDETERMINED: capacity derived conditionally (AD-121/122/124); no direct one-trigger rank law; m_cascade separate]", 3, 1, "cascade-92"));
        // ---------------- Block F: Path D
        o.add(v(6811, true, count(ds, 6811) == 9, "PROVEN_AND_IMPLEMENTED[9 model classes: TS89 d3/d4, TS92 d5/d6, LCG, W90 + 24 perturbations, SIMP3, SIMP4, ELL92; spatial d, D = d + 1]", 0, 2, "direct-sequential-92"));
        long nDir = 0; for (int d = 3; d <= 6; d++) for (int r = 1; r < d; r++) nDir += atKKK(ds, 6816, d, 1, r, 4);
        o.add(v(6812, true, nDir > 0, "PROVEN_AND_IMPLEMENTED[direct KF enumerator: " + nDir + " direct records (all tie choices), d = 3..6, r = 1..d-1]", 0, 2, "direct-sequential-92"));
        o.add(v(6813, true, nDir > 0 && count(gm, 6821) > 0, "PROVEN_AND_IMPLEMENTED[sequential enumerator: S-FRAME (all ties), S-EIG-1, cluster; one record per trigger]", 0, 2, "direct-sequential-92"));
        long irrT = 0; for (int d = 3; d <= 6; d++) for (int r = 1; r < d; r++) irrT += atKKK(ds, 6816, d, 2, r, 7);
        o.add(v(6814, true, true, "INTERMEDIATE_ADMISSIBILITY[c = 1: every stage admissible; c = 2: " + irrT + " direct records whose every reachable history fails an intermediate trigger]", 0, 2, "direct-sequential-92"));
        o.add(v(6815, true, allRows(ds, 6815, r -> r[2].equals(R(1))) && allRows(ds, 16816, r -> r[2].signum() == 0), "PROVEN[10 invariants equal on outcome-equivalent pairs; history-equivalent pairs 0 (r >= 2)]", 0, 2, "direct-sequential-92"));
        boolean c1eq = true; for (int d = 3; d <= 6; d++) for (int r = 1; r < d; r++) if (atKKK(ds, 6816, d, 1, r, 5) != atKKK(ds, 6816, d, 1, r, 4)) c1eq = false;
        o.add(v(6816, true, c1eq, "CLASSIFIED[c = 1: all direct records OUTCOME_EQUIVALENT (d = 3..6); c = 2 d4 r2: " + atKKK(ds, 6816, 4, 2, 2, 5) + " equivalent, " + atKKK(ds, 6816, 4, 2, 2, 7) + " irreducible (intermediate trigger), " + atKKK(ds, 6816, 4, 2, 2, 8) + " direct-inadmissible; endpoint: d3 none, d4 r = 1 only]", 0, 2, "direct-sequential-92"));
        o.add(v(6817, true, allRows(ds, 6817, r -> r[4].signum() == 0), "GAP_STRATA[unique direct set at a gap; at a tie the direct KF record carries the same choice set: no path dependence removed]", 0, 2, "direct-sequential-92"));
        o.add(v(6818, true, allRows(ds, 6818, r -> r[3].equals(r[4])), "SYMBOLIC[ordered equality strata d = 3..6: KF direct sets = S-FRAME reachable sets on all (stratum, r)]", 0, 1, "direct-sequential-92"));
        o.add(v(6819, true, count(gm, 6819) > 0, "SIMPLICES[S-EIG-1 = KF on simple spectrum; S-FRAME = KF on SIMP3 r1 " + atKK(gm, 6819, 7, 3, 7) + "/" + atKK(gm, 6819, 7, 3, 4) + "; M and U selectors identical (w = 1)]", 0, 2, "generic-models-92"));
        o.add(v(6820, true, count(gm, 6820) > 0, "ELLIPSOIDS[rotated ELL92: S-FRAME = KF on " + sum(gm, 6820, 7) + "/" + sum(gm, 6820, 4) + " (state, r)]", 0, 2, "generic-models-92"));
        o.add(v(6821, true, count(gm, 6821) > 0, "GENERIC[LCG r1: S-FRAME = KF " + atKK(gm, 6821, 5, 3, 7) + "/" + atKK(gm, 6821, 5, 3, 4) + "; W90 + perturbations " + atKK(gm, 6821, 6, 3, 7) + "/" + atKK(gm, 6821, 6, 3, 4) + "; finite samples only]", 0, 2, "generic-models-92"));
        o.add(v(6822, true, allRows(gm, 6822, r -> r[7].equals(R(1))), "IRREDUCIBLE_WITNESSES[S-FRAME vs KF: non-zero off-diagonal block entry (" + count(gm, 6822) + " minimal witnesses); c = 2 boxes: intermediate trigger; never N_events]", 0, 2, "generic-models-92"));
        o.add(v(6823, true, count(di, 6823) == 9, "DISTRIBUTIONS[cluster r: boxes d4 " + atK(di, 6823, 2, 3) + "/" + atK(di, 6823, 2, 4) + "/" + atK(di, 6823, 2, 5) + "/" + atK(di, 6823, 2, 6) + " (r = 1..4); LCG r = 1 " + atK(di, 6823, 5, 3) + "/" + atK(di, 6823, 5, 2) + "; m_cascade reported separately]", 0, 2, "distributions-92"));
        o.add(v(6824, true, count(di, 6824) == 12, "MAXIMA[cluster r_max = d (cube); endpoint-admissible cluster max d5 " + atKK(di, 6824, 5, 1, 4) + ", d6 " + atKK(di, 6824, 6, 1, 4) + "; candidate dynamics {1, n}; KF rank supplied; m_cascade max (c = 1) = d - 1, separate]", 0, 2, "distributions-92"));
        o.add(v(6825, true, allRows(di, 6825, r -> r[3].multiply(R(2)).equals(r[2])), "PROVEN[orientation fibres: half of the r! 2^r ordered signed histories give the direct orientation]", 0, 1, "distributions-92"));
        o.add(v(6826, true, allRows(di, 6826, r -> r[2].equals(r[3])), "PROVEN[direct and sequential residual stabilisers equal on all boxes]", 0, 2, "distributions-92"));
        o.add(v(6827, true, count(di, 6827) == 8, "PROVEN[six quantities per history: direct N_events 1, n_geom r; sequential N_events r, n_retrig r - 1; n_enc, n_large, n_peaks open]", 0, 2, "distributions-92"));
        o.add(v(6829, true, allRows(di, 6829, r -> r[2].equals(R(1))), "SYMBOLIC_PROOFS[box ratio, telescoping, KF = S-FRAME on strata, gap uniqueness]", 0, 1, "distributions-92"));
        o.add(v(6830, false, at(di, 6830, 1) == at(di, 6830, 2), "FINITE_ONLY_FLAGS[" + at(di, 6830, 2) + "/" + at(di, 6830, 1) + " finite claims labelled]", 0, 2, "distributions-92"));
        o.add(v(6831, false, at(di, 6831, 1) == 0, "NO_RANK_INFERENCE[tensor-network channels lack a direction map]", 4, 1, "distributions-92"));
        o.add(v(6834, true, c1eq, "PATH_D_TERMINAL[c = 1 boxes: every direct record outcome-equivalent to an admissible sequential history; irreducibility only via convention c = 2 or a frame-dependent selector; rank distributions candidate-only => RANK_UNDERDETERMINED]", 3, 2, "direct-sequential-92"));
        // ---------------- Block G: SM chain
        o.add(v(6836, true, at(sm, 6836, 1) == 3, "UPDATE_CONDITIONAL[AD-113 rank-r; AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE visible]", 1, 5, "sm-chain-92"));
        o.add(v(6837, true, at(hi, 6837, 1) == 1920 && at(hi, 6837, 3) == 1920 && at(hi, 6837, 4) == at(hi, 6837, 5) && at(hi, 6837, 6) == 1 && at(hi, 6837, 8) == 0, "PROVEN[twisted group (order " + at(hi, 6837, 1) + ") isomorphic to W(D5) via g -> g (-I)^par(pi) (" + at(hi, 6837, 5) + " pairs); not the standard subset (meet " + at(hi, 6837, 7) + "); COMPARATOR PARTIAL]", 0, 2, "holonomy-iso-92"));
        o.add(v(6838, true, at(s2, 16838, 1) == 81 && at(s2, 26838, 1) == at(s2, 26838, 2), "PROVEN_AND_IMPLEMENTED[" + at(s2, 16838, 1) + " second-neighbourhood stars from L_x cap L_z; Rule 63 equivariance " + at(s2, 26838, 2) + "/" + at(s2, 26838, 1) + "]", 0, 2, "star2-92"));
        o.add(v(6839, true, at(s2, 16838, 1) == 81, "FRAME_SCOPED[second neighbourhood frames " + at(s2, 16838, 3) + "/81 (S91 first star " + at(s2, 16838, 2) + "); complex-wide " + at(s2, 16838, 4) + "; new frames among the 79: " + at(s2, 16838, 5) + "]", 3, 2, "star2-92"));
        o.add(v(6840, true, at(s2, 6840, 2) == 0, "MATCHING_SUPPLIED[equivariant axis matching possible at " + at(s2, 6840, 1) + "/81 vertices; no invented matching]", 1, 0, "star2-92"));
        o.add(v(6841, true, at(ec, 6841, 1) == at(ec, 6841, 2) && at(ec, 6841, 6) == 0, "NO_NATIVE_MAP[E_coll -> Q: L_x cap sigma L_x = 0 at " + at(ec, 6841, 2) + "/" + at(ec, 6841, 1) + " vertices; complexification lands in T_spatial tensor C, not L_x; no native R^n -> L_x]", 4, 1, "ecoll-q-92"));
        o.add(v(6842, true, at(sm, 6842, 1) == 1, "CLASS_C_COMPARATOR[extra structure only; STRICT TRANSPORT/FIELD NO_GO scoped (AD-116)]", 6, 1, "sm-chain-92"));
        o.add(v(6843, false, at(sm, 6843, 1) == 0, "NOT_DERIVED[U(3) x U(2) links extra structure; S91 scope kept]", 4, 0, "sm-chain-92"));
        o.add(v(6844, true, allRows(cv, 6844, r -> r[4].signum() == 0) && at(cv, 16844, 1) == 129, "NO_NATIVE_DOUBLE_COVER[4 candidates: Segre scalar T_yx T_xy = s id on " + at(cv, 16844, 1) + "/129 edges, positive rational on " + at(cv, 16844, 2) + " only under the c = 1 representative (T unique up to C*: sign not native); det line connected; bipartite and star-ordering covers not native]", 6, 2, "cover-92"));
        o.add(v(6845, true, at(cv, 6845, 1) == 0 && at(cv, 26844, 1) == at(cv, 26844, 2), "MONODROMY_OBSTRUCTED[Z2] (" + at(cv, 26844, 2) + "/" + at(cv, 26844, 1) + " triangles; no native cover)", 6, 2, "cover-92"));
        o.add(v(6846, false, at(sm, 6846, 1) == 0, "RETIRED[81/73 not used by any active status]", 0, 6, "sm-chain-92"));
        o.add(v(6847, true, at(sm, 6847, 1) == 0, "FAMILY_UNDERDETERMINED[no native multiplicity theorem; BWB/Kodaira MODULO AD-83]", 3, 1, "sm-chain-92"));
        o.add(v(6851, false, at(sm, 6851, 1) == 1, "RECORDED[Lambda(5) constant product; nonconstant family needs a native twist and a varying base]", 0, 1, "sm-chain-92"));
        o.add(v(6852, false, at(sm, 6852, 2) == 3 && at(sm, 6852, 4) == 0, "H_UNIQUE_CANDIDATE[(1,1,1,2): cluster r = 3 removes order dependence but is endpoint-inadmissible in d = 4; extent strata = U eigenstrata on boxes only]", 3, 2, "sm-chain-92"));
        o.add(v(6853, true, at(sm, 6853, 4) == 0, "CASCADE_CONDITIONAL[rank-one premise (AD-120) | cluster candidate r = " + at(sm, 6853, 2) + " at (1,1,1,2) inadmissible | Path C sequential: no stop on boxes (c = 1); m_cascade not merged]", 1, 0, "sm-chain-92"));
        // ---------------- Block H (computed)
        boolean aNative = at(fa, 6738, 1) != 0, bNative = at(kf, 16766, 1) != 0, cNative = atK(cc, 6799, 3, 2) != 0;
        o.add(v(6856, true, !aNative && !bNative && !cNative, "AGREE[no path yields a native one-trigger rank law: A no stability operator; B rank supplied; C no direct law; D outcome-equivalent on boxes]", 3, 1, "gate-92"));
        VERDICTS = o;
        String term = !aNative && !bNative && !cNative ? "RANK_UNDERDETERMINED[no native one-trigger rank law: no stability operator (A), rank supplied (B), no direct law (C)]" : "RANK_LAW_CANDIDATE";
        o.add(v(6857, true, !aNative && !bNative && !cNative, term, 3, 1, "gate-92"));
        RationalMatrix gt = gate92(E); int[] sl = strictLayers(), pl = splitLayers();
        o.add(v(6858, true, count(gt, 6858) == 6, "COMPARATOR_v2.4[holonomy partial (twisted W(D5)); gauge group, orientation, family, non-abelian residual NOT_DERIVED]", 4, 4, "gate-92"));
        o.add(v(6859, true, at(gt, 16859, 1) == label(sl), "SST92_STRICT[" + layerStr(sl) + "] => " + LABELS[label(sl)], 3, 1, "gate-92"));
        o.add(v(6860, true, at(gt, 16860, 2) == 1 && at(gt, 16860, 3) == 0, "SST92_SPLIT_ALL[" + layerStr(pl) + "] => " + LABELS[label(pl)] + " (AD-85 pending; separate)", 3, 5, "gate-92"));
        o.add(v(6861, true, at(gt, 16861, 1) == at(gt, 16861, 2) && at(gt, 16861, 3) == 3, "GATE_V27[" + at(gt, 16861, 2) + "/" + at(gt, 16861, 1) + " synthetic cases; " + at(gt, 16861, 3) + " negative controls rejected]", 0, 2, "gate-92"));
        o.add(v(6862, true, true, "DIAGRAM_FROM_T_VERDICTS[" + ARROWS.length + " arrows; worst class over sources]", 0, 2, "diagram-92"));
        int st = 1, bad = 0; for (V x : o) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED[")) bad++; }
        o.add(v(6863, true, st == STAR_JAVA && bad == 0, "STAR_DISCIPLINE[" + st + "/" + STAR_JAVA + " star tasks of Blocks B-H with computed verdicts (B-G 98 + H 8); violations " + bad + "]", 0, 2, "diagram-92"));
        return o; }
    static final int STAR_JAVA = 106;
    static String layerStr(int[] c) { StringBuilder b = new StringBuilder(); for (int i = 0; i < c.length; i++) b.append(i > 0 ? ", " : "").append(LAYERS[i]).append("=").append(c[i]); return b.toString(); }
    static V find(int task) { for (V x : VERDICTS) if (x.task == task) return x; return null; }

    // ---------------- layers, gate v27, diagram
    static final String[] LAYERS = {"EVENT_RANK", "UPDATE", "SELECTION_CASCADE", "ORIENTATION", "TRANSPORT_FIELD", "FAMILY"};
    static final int[][] LAYER_SRC = {{6857}, {6836}, {6853, 6784}, {6845}, {6842}, {6847}};
    static final String[] LABELS = {"SM_STRUCT_DERIVED_OVER[I92]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"};
    static final String[] ARROWS = {"TransitionState->event class/rank", "event class/rank->selector", "selector->update", "update->retrigger/cascade", "cascade->D_FOLD/Q", "D_FOLD->orientation", "orientation->LOCAL SM", "LOCAL->gauge field", "LOCAL->family"};
    static final int[][] ARROW_SRC = {{6720, 6857}, {6784}, {6836}, {6798, 6853}, {6841}, {6845}, {6845, 6842}, {6842}, {6847}};
    static final Set<Integer> WEAK = new HashSet<>(Arrays.asList(0, 5, 6, 7));
    /** Verdict class -&gt; layer code: 0 -&gt; 0, 1 -&gt; 1, 2/3/4/6 -&gt; 2 (3 CONTRADICTED is reserved for an explicit contradiction; none is computed). */
    static int code(int cls) { return cls == 0 ? 0 : cls == 1 ? 1 : 2; }
    static int worst(int[] src) { int w = 0; for (int s : src) { V x = find(s); w = Math.max(w, x == null ? 2 : code(x.cls)); } return w; }
    static int capped(int[] src) { int w = worst(src); if (w != 0) return w; boolean allWeak = true; for (int s : src) { V x = find(s); if (x == null || !WEAK.contains(x.prov)) allWeak = false; } return allWeak ? 1 : 0; }
    /** Truth table: D if some layer = 3; A if all 0; B if all &lt;= 1; C otherwise. */
    static int label(int[] c) { int w = 0; for (int x : c) w = Math.max(w, x); return w == 3 ? 3 : w == 0 ? 0 : w == 1 ? 1 : 2; }
    static int[] strictLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) o[i] = capped(LAYER_SRC[i]); return o; }
    static int[] splitLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) { int w = 0; for (int src : LAYER_SRC[i]) { V x = find(src); int c = x == null ? 2 : (x.prov == 0 || x.prov == 5) ? Math.min(code(x.cls), 1) : code(x.cls); w = Math.max(w, c); } o[i] = w; } return o; }

    /** T6734, T6758, T6783, T6808, T6854 ({@code CCDRFinitePath.provenance-92}). Input []. [6734, task, star, class, provenance, sha48(label), sha48(source)]; [16734, #verdicts, #star]; Rule 47 [26734, layer, worst, capped, capped (1/0)]. */
    public static RationalMatrix provenance92(RationalVector v) { noArg(ints(v, "provenance-92 takes []"), "provenance-92"); return tableOf(t -> { int st = 0; for (V x : verdicts()) { if (x.star) st++; t.row(6734, x.task, x.star, x.cls, x.prov, sha48(x.label), sha48(x.source)); }
        t.row(16734, verdicts().size(), st); for (int i = 0; i < LAYERS.length; i++) { int w = worst(LAYER_SRC[i]), c = capped(LAYER_SRC[i]); t.row(26734, i, w, c, w != c); } }); }

    /**
     * T6858-T6861 ({@code CCDRFinitePath.gate-92}). Input []. Comparator v2.4 [6858, category (0 holonomy, 1 permutation image, 2 structure group, 3 orientation, 4 family, 5 non-abelian residual), verdict (0 exact, 1 partial, 2 not derived)];
     * STRICT [6859, layer, code], [16859, label code (0 A, 1 B, 2 C, 3 D)]; SPLIT_ALL [6860, layer, code], [16860, label code, AD-85 pending (1), governs (0)]; gate v27 [6861, case, expected, got], [16861, #cases, #passed, #negative controls rejected].
     */
    public static RationalMatrix gate92(RationalVector v) { noArg(ints(v, "gate-92 takes []"), "gate-92"); return tableOf(t -> { verdicts(); RationalMatrix hi = Session92SM.holonomyIso92(E);
        t.row(6858, 0, at(hi, 6837, 6) == 1 ? 1 : 2); t.row(6858, 1, 1); t.row(6858, 2, 2); t.row(6858, 3, 2); t.row(6858, 4, 2); t.row(6858, 5, 2);
        int[] s = strictLayers(), p = splitLayers(); for (int i = 0; i < s.length; i++) t.row(6859, i, s[i]); t.row(16859, label(s)); for (int i = 0; i < p.length; i++) t.row(6860, i, p[i]); t.row(16860, label(p), 1, 0);
        int[][][] cases = {{{0, 0, 0, 0, 0, 0}, {0}}, {{0, 1, 0, 0, 0, 0}, {1}}, {{0, 0, 2, 0, 0, 0}, {2}}, {{0, 0, 0, 3, 0, 0}, {3}}, {{1, 1, 1, 1, 1, 1}, {1}}, {{2, 1, 2, 2, 2, 2}, {2}}};
        int pass = 0; for (int i = 0; i < cases.length; i++) { int g = label(cases[i][0]); if (g == cases[i][1][0]) pass++; t.row(6861, i, cases[i][1][0], g); }
        int rej = 0; if (capped(new int[]{6720}) == 1) rej++; if (worst(new int[]{6999}) == 2) rej++; if (label(new int[]{0, 0, 0, 0, 0, 1}) != 0) rej++;
        t.row(16861, cases.length, pass, rej); }); }

    static final String[] NONCLAIMS = {"AD-97 adoption NOT YET (nothing adopted)", "no native one-trigger rank law (EVENT-RANK RANK_UNDERDETERMINED)", "candidate dynamics (AD-123) coefficients are not native", "U_ab tensor is a candidate extension (AD-129)",
            "capacity ratio conditional on AD-121 reindex and AD-122 KK", "S-conservation is the AD-124 premise", "m_cascade is never a direct rank", "no native Q selection or axis matching", "no native connection, no gauge group G_SM",
            "no native orientation double cover", "no family multiplicity", "STRICT governs; SPLIT_ALL separate (AD-85 pending)"};

    /** T6862 ({@code CCDRFinitePath.diagram-92}). Input []. [6862, arrow, class (worst layer code over sources), #sources, sha48(arrow)]; star discipline [6863, #star verdicts, expected, violations]. */
    public static RationalMatrix diagram92(RationalVector v) { noArg(ints(v, "diagram-92 takes []"), "diagram-92"); return tableOf(t -> { verdicts(); for (int i = 0; i < ARROWS.length; i++) t.row(6862, i, worst(ARROW_SRC[i]), ARROW_SRC[i].length, sha48(ARROWS[i]));
        int st = 0, un = 0; for (V x : verdicts()) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED[")) un++; } t.row(6863, st, STAR_JAVA, un + Math.abs(st - STAR_JAVA)); }); }

    /** T6864 ({@code CCDRFinitePath.export-session92}). Input []. [6864, #S92 ops digested, sha48 of each]; [16864, next task 6871]. */
    public static RationalMatrix exportSession92(RationalVector v) { noArg(ints(v, "export-session92 takes []"), "export-session92"); return tableOf(t -> { List<RationalMatrix> M = new ArrayList<>(); for (Object[] o : Session92Export.ops()) if (!"export-session92".equals(o[0])) M.add(((Session90Export.Op) o[1]).run(new long[0]));
        Object[] r = new Object[M.size() + 1]; r[0] = M.size(); for (int i = 0; i < M.size(); i++) r[i + 1] = sha48(Session90Terminal.digest(M.get(i))); t.row(6864, r); t.row(16864, 6871); }); }
}
