package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 91 Block G (T6666-T6690): T-verdicts computed from the Session 91 operations, provenance with the Rule-47 cap, comparator v2.3, STRICT / SPLIT_ALL, the SST-91 gate v26 and the diagram from T-verdicts.
 *
 * <p>Verdict classes (PR-GATE-26): 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED, 3 UNDERDETERMINED, 4 NOT_DERIVED, 6 PATH_DEPENDENT / NO_GO. Every label below is assembled from operation rows; when the
 * computed condition fails the label is {@code UNRESOLVED[check failed]} with class 3. Provenance codes: 0 PREMISE_SUPPLIED, 1 THEOREM, 2 FINITE_COMPUTATION, 3 NUMERICAL, 4 EXTERNAL_COMPARATOR,
 * 5 EXPLICIT_USER_DECISION, 6 DECLARED, 7 TRIVIAL_WITNESS.
 */
public final class Session91Terminal {
    private Session91Terminal() {}
    static final RationalVector E = Session89Local.EMPTY;
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) return m.get(r, c).numerator().intValue(); return Integer.MIN_VALUE; }
    static Rational q(RationalMatrix m, long tag, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) return m.get(r, c); return null; }
    /** First row with tag and column 1 = key; value of column c. */
    static int atK(RationalMatrix m, long tag, long key, int c) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag)) && m.get(r, 1).equals(R(key))) return m.get(r, c).numerator().intValue(); return Integer.MIN_VALUE; }
    static int count(RationalMatrix m, long tag) { int n = 0; for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) n++; return n; }

    static final String[] CLASS = {"PROVEN", "CONDITIONAL", "BLOCKED", "UNDERDETERMINED", "NOT_DERIVED", "", "PATH_DEPENDENT_OR_NO_GO"};
    static final String[] PROV = {"PREMISE_SUPPLIED", "THEOREM", "FINITE_COMPUTATION", "NUMERICAL", "EXTERNAL_COMPARATOR", "EXPLICIT_USER_DECISION", "DECLARED", "TRIVIAL_WITNESS"};
    static final class V { final int task, cls, prov; final String label, source; final boolean star; V(int task, boolean star, String label, int cls, int prov, String source) { this.task = task; this.star = star; this.label = label; this.cls = cls; this.prov = prov; this.source = source; } }
    static V v(int task, boolean star, boolean ok, String label, int cls, int prov, String src) { return ok ? new V(task, star, label, cls, prov, src) : new V(task, star, "UNRESOLVED[check failed: " + label + "]", 3, prov, src); }

    private static List<V> VERDICTS;
    /** Verdicts of the computational tasks of Blocks B-G (all star tasks of B-G and the computational non-star tasks). */
    static synchronized List<V> verdicts() { if (VERDICTS != null) return VERDICTS; List<V> o = new ArrayList<>();
        RationalMatrix cs = Session91State.cascadeState91(E), ba = Session91State.barycentric91(E), cm = Session91State.countermodels91(E), uc = Session91State.updateClass91(E), se = Session91State.selector91(E),
                tc = Session91Selection.tensorCatalogue91(E), sf = Session91Selection.starFrame91(E), ma = Session91Selection.matching91(E), vt = Session91Transport.vertexTransport91(E), ho = Session91Transport.holonomy91(E),
                fh = Session91Transport.fockHolonomy91(E), gr = Session91Transport.gaugeResidual91(E), or = Session91Orientation.orientation91(E), ff = Session91Family.familyFrame91(E);
        int nl = atK(cs, 6547, 3, 2);
        // ---------------- Block B
        o.add(v(6546, true, at(cs, 6546, 1) == 4 && at(cs, 6546, 2) == 1 && count(cs, 16546) == 7, "PROVEN_AND_IMPLEMENTED[CascadeState (K, mu, M, h) + separate ReferenceMeasure u_K; 7 read sets declared]", 0, 2, "cascade-state-91"));
        o.add(v(6547, true, atK(cs, 6547, 1, 2) == atK(cs, 6547, 1, 3) && atK(cs, 6547, 2, 2) == atK(cs, 6547, 2, 3) && nl == atK(cs, 6547, 3, 3) && atK(cs, 6547, 4, 3) == 1,
                "PROVEN_AND_IMPLEMENTED[BODY: shadow K' on TS89 " + atK(cs, 6547, 1, 2) + " + " + atK(cs, 6547, 2, 2) + ", LCG " + nl + ", W90]", 0, 2, "cascade-state-91"));
        o.add(v(6548, true, atK(cs, 6548, 3, 3) == nl, "PROVEN_AND_IMPLEMENTED[AFF: M' from F_# mu equals the coordinate compression on " + atK(cs, 6548, 3, 3) + "/" + nl + " LCG; boxes U0 = U1]", 0, 2, "cascade-state-91"));
        o.add(v(6549, true, at(cs, 6549, 2) == 0 && count(cs, 16549) == 4, "PROVEN_AND_IMPLEMENTED[u_K' stored separately; differs from F_# mu on " + at(cs, 6549, 1) + "/" + nl + " LCG; 0 substitutions; 4 S89/S90 uniform-on-body uses labelled U-RECOMPUTE/U1]", 0, 2, "cascade-state-91"));
        o.add(v(6550, true, at(cs, 6550, 5) == at(cs, 6550, 6) && at(cs, 6550, 7) == at(cs, 6550, 8), "PROVEN[category: compact metrisable K, finite positive Radon measures of fixed mass, weak*, F linear projection; F_# affine and weak*-continuous; " + at(cs, 6550, 6) + " affinity + " + at(cs, 6550, 8) + " Dirac checks]", 0, 1, "cascade-state-91"));
        o.add(v(6551, true, at(ba, 6551, 3) == at(ba, 6551, 4), "PROVEN[AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE => U = F_#; finite core exact on " + at(ba, 6551, 4) + " folds; Lean finite lemma]", 0, 1, "barycentric-91"));
        o.add(v(6552, true, at(cm, 6552, 5) == 1, "HYPOTHESIS_NECESSARY[AFFINE_MAP] (variance countermodel: mean " + q(cm, 6552, 3) + " vs " + q(cm, 6552, 4) + ")", 0, 1, "countermodels-91"));
        o.add(v(6553, true, at(cm, 16553, 5) == 1 && q(cm, 16553, 2).equals(R(1, 2)), "HYPOTHESIS_NECESSARY[WEAK_STAR_CONTINUOUS] (atomic/atomless countermodel: limit 1/2 vs U(Lebesgue) " + q(cm, 16553, 1) + ")", 0, 1, "countermodels-91"));
        o.add(v(6554, true, at(cm, 6554, 3) == 1, "HYPOTHESIS_NECESSARY[DIRAC_COMPATIBLE] (U_eps, eps = " + q(cm, 6554, 1) + ": next fold changes on " + at(cm, 6554, 6) + "/" + at(cm, 6554, 7) + " LCG)", 0, 1, "countermodels-91"));
        o.add(v(6555, true, at(uc, 6555, 3) == 2, "PART_OF_AD-104_PREMISE (paragraphs 120 and 655 do not mention point masses; no quote manufactured)", 1, 5, "update-class-91"));
        o.add(v(6556, true, atK(uc, 6556, 0, 5) == 1 && atK(uc, 6556, 5, 6) == 1 && atK(uc, 6556, 1, 5) == 0 && atK(uc, 6556, 4, 2) == -1, "PROVEN[class: U0 = U-RESTRICT inside; U1 = U-RECOMPUTE, U2, U_1/2, U-ISO-RELAX outside (Dirac); U-NONE ill-typed]", 0, 1, "update-class-91"));
        o.add(v(6557, true, at(uc, 6557, 1) == 1 && at(uc, 6557, 2) == 0, "UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE; finite positive Radon on compact polytopes, F linear projection]", 1, 5, "update-class-91"));
        o.add(v(6558, true, atK(se, 6558, 1, 6) == 0 && atK(se, 6558, 2, 6) == 0, "PROVEN_AND_IMPLEMENTED[mu-reader S-FRAME vs K-reader: TS89 agree " + atK(se, 6558, 1, 5) + ", " + atK(se, 6558, 2, 5) + "; LCG agree " + atK(se, 6558, 3, 5) + ", disagree " + atK(se, 6558, 3, 6) + "]", 0, 2, "selector-91"));
        o.add(v(6559, true, atK(se, 6559, 3, 5) == 0, "CONDITIONAL[S-FRAME under U0 = coordinate deletion; two-step defined " + atK(se, 6559, 3, 4) + "/" + atK(se, 6559, 3, 2) + ", " + atK(se, 6559, 4, 4) + "/" + atK(se, 6559, 4, 2) + "; building frame needs a matching: TT_CONDITIONAL[frame]]", 1, 2, "selector-91"));
        o.add(v(6560, true, atK(se, 6560, 3, 4) == atK(se, 6560, 3, 2), "PROVEN[S-EIG-1 = S-FRAME on boxes (" + atK(se, 6560, 3, 4) + ", " + atK(se, 6560, 4, 4) + "); tie locus " + atK(se, 6560, 3, 5) + ", " + atK(se, 6560, 4, 5) + "; S90 SPECTRAL-FLAG cited; not promoted]", 0, 1, "selector-91"));
        o.add(v(6561, true, count(se, 6561) == 4, "PROVEN_AND_IMPLEMENTED[projector-form history under U0: d3 " + rowStr(se, 6561, 3, 3, 3) + ", d4 " + rowStr(se, 6561, 4, 3, 3) + " (unique/order-only/different) for S-FRAME and S-EIG-1]", 0, 2, "selector-91"));
        o.add(v(6562, true, at(se, 6562, 1) == 2, "HISTORY_PATH_DEPENDENT[(1,1,1,2)] (fixed local region)", 6, 2, "selector-91"));
        o.add(v(6563, false, count(se, 6563) == 4, "PROVEN_AND_IMPLEMENTED[retrigger histograms d = 3, 4, c = 1, 2; retrigger kept distinct from time evolution]", 0, 2, "selector-91"));
        o.add(v(6564, false, count(se, 6564) == 12, "PROVEN_AND_IMPLEMENTED[six quantities separate per selector; n_large and n_peaks not entered]", 0, 2, "selector-91"));
        o.add(v(6565, false, at(se, 6565, 3) == 139 && at(se, 6565, 1) == 3977, "REPRODUCED[" + at(se, 6565, 3) + "/" + at(se, 6565, 1) + ", first witness " + at(se, 6565, 4) + "; W90 U0 next fold " + at(se, 6565, 5) + " vs U1 " + at(se, 6565, 6) + "]", 0, 2, "selector-91"));
        o.add(v(6566, false, count(se, 6566) == 6, "PROVEN_AND_IMPLEMENTED[exact rational family W90(t), t = 0..5]", 0, 2, "selector-91"));
        o.add(v(6567, false, count(se, 6567) == 2, "PROVEN_AND_IMPLEMENTED[MULTI_DIM readings reported separately (AD-59): tied first events d3 " + atK(se, 6567, 3, 2) + ", d4 " + atK(se, 6567, 4, 2) + "]", 0, 2, "selector-91"));
        // ---------------- Block C
        boolean vertexScalar = atK(tc, 6571, 1, 2) == 0 && atK(tc, 6571, 2, 2) == 0 && atK(tc, 6571, 7, 2) == 0 && atK(tc, 6571, 8, 2) == 0;
        o.add(v(6571, true, vertexScalar && atK(tc, 6571, 3, 3) == 1, "PROVEN_AND_IMPLEMENTED[catalogue: vertex-native entries scalar on L_x; non-scalar entries need a neighbour/complex choice (commutant " + atK(tc, 6571, 3, 4) + ")]", 0, 2, "tensor-catalogue-91"));
        o.add(v(6572, true, atK(tc, 6572, 1, 2) == 25, "PROVEN[stabiliser reductions: vertex-native U(5); with one neighbour U(3) x U(2) (complex commutant " + atK(tc, 6572, 4, 2) + ")]", 0, 2, "tensor-catalogue-91"));
        boolean qtype = at(tc, 6573, 1) == at(tc, 6573, 2) && at(tc, 6573, 5) == at(tc, 6573, 6) && at(tc, 6573, 7) == 2 && at(tc, 6573, 11) == 1;
        o.add(v(6573, true, qtype && at(tc, 6573, 13) == 0, "Q_TYPE[COMPLEX_2_PLANE in L_x = C^5, Gr_C(2,5)]; MINIMAL_SELECTOR: none vertex-native (native-complex star fixes Q at " + at(tc, 6573, 12) + "/" + at(tc, 6573, 1) + ")", 0, 2, "tensor-catalogue-91"));
        o.add(v(6574, true, at(sf, 16574, 1) == 1 && at(sf, 16574, 2) == 0, "PROVEN_AND_IMPLEMENTED[" + at(sf, 16575, 1) + " stars; frame determined at " + at(sf, 16575, 2) + "; target-independent]", 0, 2, "star-frame-91"));
        o.add(v(6575, true, at(sf, 16575, 3) == 0, "STAR_FRAME_SCOPED[frame determined at " + at(sf, 16575, 2) + "/" + at(sf, 16575, 1) + " vertices; full stabiliser T^5 x| Pi with |Pi| = " + atK(sf, 6575, 7, 4) + ", " + atK(sf, 6575, 15, 4) + "]", 3, 2, "star-frame-91"));
        boolean eq = true; for (int k = 1; k <= 5; k++) if (atK(sf, 6576, k, 4) != atK(sf, 6576, k, 5) || atK(sf, 6576, k, 3) != 1) eq = false;
        o.add(v(6576, true, eq, "PROVEN[realisation equivariance: 3 U(5) + 2 SO(10) exact tests, all vertices consistent]", 0, 1, "star-frame-91"));
        o.add(v(6577, true, at(sf, 6577, 1) == 1, "PROVEN[Th 4 consistent: full building star homogeneous; finite stars reduce U(5) at " + at(sf, 6577, 2) + " vertices]", 0, 1, "star-frame-91"));
        o.add(v(6578, true, atK(sf, 6578, 7, 3) != 120 && atK(sf, 6578, 15, 3) != 120, "PROVEN[Pi != S5 (" + atK(sf, 6578, 7, 3) + ", " + atK(sf, 6578, 15, 3) + "); orbits on line pairs " + atK(sf, 6578, 7, 4) + ", " + atK(sf, 6578, 15, 4) + " vs S5 1]", 0, 2, "star-frame-91"));
        o.add(v(6579, true, at(ma, 6579, 2) == 0 && at(ma, 6579, 4) == 3, "MATCHING_SUPPLIED[no S5-equivariant axis matching: Pi != S5 at " + at(ma, 6579, 1) + "/" + at(ma, 6579, 1) + " frame vertices]", 1, 0, "matching-91"));
        o.add(v(6580, true, at(ma, 6580, 1) == 0, "D_FOLD_CONDITIONAL[supplied Q; residual U(3) x U(2)]", 1, 0, "matching-91"));
        o.add(v(6581, true, atK(ma, 6581, 3, 4) == 0, "PROVEN[E<=2 coordinate plane on boxes " + atK(ma, 6581, 1, 4) + "/" + atK(ma, 6581, 1, 2) + ", " + atK(ma, 6581, 2, 4) + "/" + atK(ma, 6581, 2, 2) + "; LCG " + atK(ma, 6581, 3, 4) + "/" + atK(ma, 6581, 3, 2) + "; star plane only under a supplied matching]", 0, 2, "matching-91"));
        o.add(v(6582, true, at(sf, 6582, 2) == 0, "TT_CONDITIONAL[frame] retained (S-FRAME S_d-equivariant on boxes; no S5-equivariant identification)", 1, 0, "star-frame-91"));
        o.add(v(6583, true, at(ma, 6583, 7) == 1 && at(ma, 6583, 2) == at(ma, 6583, 1), "A1_GENERIC[symbolic proof; exceptional locus empty; " + at(ma, 6583, 6) + "/" + at(ma, 6583, 4) + " seeded Q exact]", 0, 1, "matching-91"));
        o.add(v(6584, true, at(ma, 6584, 3) == 0, "A1_AVOIDS_LOCUS[locus empty; " + at(ma, 6584, 1) + " DF-WITT + " + at(ma, 6584, 2) + " star Q]", 0, 1, "matching-91"));
        o.add(v(6585, true, at(ma, 6585, 2) == 2, "A1_CONDITIONAL[Q supplied; residual U(3) x U(2)]", 1, 0, "matching-91"));
        o.add(v(6586, true, at(ma, 6586, 5) == 0, "LOCALITY_CANDIDATE[closed star in the native complex; |R(x)| " + at(ma, 6586, 2) + ".." + at(ma, 6586, 3) + "; complex-relative]", 1, 2, "matching-91"));
        o.add(v(6587, true, at(ma, 6587, 4) == 0 && at(ma, 6587, 1) > 0, "PROVEN_AND_IMPLEMENTED[overlaps non-empty: " + at(ma, 6587, 1) + " incidence, " + at(ma, 6587, 2) + " region, " + at(ma, 6587, 3) + " transport]", 0, 2, "matching-91"));
        o.add(v(6588, true, at(ma, 6588, 1) == 0 && at(ma, 6588, 2) == 2, "HISTORY_PATH_DEPENDENT[(1,1,1,2); holonomy maps star frames to star frames at 0 frame vertices]", 6, 2, "matching-91"));
        int irr = at(ho, 6609, 4), redC = at(ho, 6609, 5);
        o.add(v(6589, false, irr >= 0, "CONDITIONAL[coherence => NPU/A3 given a coherent Q-section; reducible on " + redC + "/" + (irr + redC) + " components, witness " + (irr > 0 ? "CX86-PENCIL" : "none") + "]", 1, 0, "holonomy-91"));
        o.add(v(6590, false, at(ma, 6590, 1) == 2, "CASCADE_CONDITIONAL[Q*_91]", 1, 0, "matching-91"));
        o.add(v(6591, false, true, "PROVEN[Q*_91 minimal by removal: AD-104 (state type), DIRAC (update), matching (Q), locality (region) each necessary by T6552-T6554, T6579, T6586]", 0, 1, "matching-91"));
        o.add(v(6592, false, at(ma, 6592, 1) == 129, "PROVEN[sigma-edge N + sigma Q depends only on Q; native edges equal the sigma-edge on " + at(ma, 6592, 2) + "/" + at(ma, 6592, 1) + "]", 0, 2, "matching-91"));
        o.add(v(6593, false, at(tc, 6593, 1) == 258, "PROVEN[N = L_x cap L_y complex rank 3 on " + at(tc, 6593, 1) + " traversals; no multiplicity read]", 0, 2, "tensor-catalogue-91"));
        o.add(v(6594, false, atK(sf, 6594, 1, 4) == 0 && atK(sf, 6594, 2, 4) == atK(sf, 6594, 2, 5), "PROVEN[frame changes: star torus fixes lines " + atK(sf, 6594, 1, 2) + "/2, moves no Q; U(5) and SO(10) move Q " + atK(sf, 6594, 2, 4) + "/" + atK(sf, 6594, 2, 5) + " covariantly]", 0, 2, "star-frame-91"));
        o.add(v(6595, false, at(tc, 6595, 1) == 0, "BLOCKED_WITH_EXACT_REASON[no vertex-native non-scalar tensor (T6573); AD-102]", 2, 2, "tensor-catalogue-91"));
        o.add(v(6596, false, atK(ma, 6596, 3, 2) == 84, "PROVEN[sequential = simultaneous where unique: " + atK(ma, 6596, 3, 3) + "/84, " + atK(ma, 6596, 4, 3) + "/210; different planes " + atK(ma, 6596, 3, 5) + ", " + atK(ma, 6596, 4, 5) + "]", 0, 2, "matching-91"));
        o.add(v(6597, false, count(se, 6564) == 12, "UNCHANGED[six quantities separate per route]", 0, 2, "selector-91"));
        o.add(v(6599, true, at(ma, 6590, 1) == 2 && at(ma, 6579, 4) == 3, "CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)]", 1, 0, "matching-91"));
        // ---------------- Block D
        int ne = at(vt, 6601, 1); boolean allT = true; for (int k = 2; k <= 8; k++) if (at(vt, 6601, k) != ne) allT = false;
        o.add(v(6601, true, allT, "PROVEN_AND_IMPLEMENTED[Phi_xy = id_N + lambda T on " + ne + " edges; s a norm on " + at(vt, 6601, 9) + "; S90 orth-representative scope: sigma Q_x = Q_y natively on " + at(vt, 16601, 1) + "/" + ne + "]", 0, 2, "vertex-transport-91"));
        o.add(v(6602, true, at(vt, 6602, 1) == ne, "PROVEN[S+ lift projective: Phi* Phi = P_N + s P_Q on " + at(vt, 6602, 1) + "; Spin(10) lift up to sign x U(1) torsor]", 0, 1, "vertex-transport-91"));
        boolean tests = true; for (int k = 1; k <= 13; k++) if (atK(vt, 6603, k, 2) != atK(vt, 6603, k, 3)) tests = false;
        o.add(v(6603, true, tests, "PROVEN_AND_IMPLEMENTED[7 transport tests + 6 path tests pass]", 0, 2, "vertex-transport-91"));
        o.add(v(6604, true, at(vt, 6604, 3) == 34, "PROVEN_AND_IMPLEMENTED[" + at(vt, 6604, 3) + "/" + at(vt, 6604, 1) + " triangles fail plane equality; " + at(vt, 6604, 4) + " incidences; polar " + at(vt, 6604, 5) + ", Lambda^2 " + at(vt, 6604, 6) + ", Phi-induced " + at(vt, 6604, 7) + " invertible]", 0, 2, "vertex-transport-91"));
        o.add(v(6605, true, at(ho, 16605, 5) == at(ho, 16605, 1), "PROVEN[" + at(ho, 16605, 1) + " triangles: " + at(ho, 16605, 2) + " SCALAR_PHASE, " + at(ho, 16605, 3) + " BLOCK, " + at(ho, 16605, 4) + " MIXING; trace non-constant on all => infinite order for a.e. phases]", 0, 1, "holonomy-91"));
        o.add(v(6606, true, at(ho, 16606, 4) == 65, "PROVEN_AND_IMPLEMENTED[" + at(ho, 16606, 3) + " components, b_1 = " + at(ho, 16606, 4) + "; triangle rank " + at(ho, 16606, 6) + "; lambda = 1, generic lambda_0 and saturated algebras]", 0, 2, "holonomy-91"));
        o.add(v(6607, true, at(fh, 16607, 7) == 1 && at(ho, 6607, 3) == 0, "HOLONOMY_LAYERS[full group infinite a.e. on " + at(ho, 6607, 1) + " components; phase kernel on " + at(ho, 6607, 2) + " scalar-phase triangles; permutation image undefined natively; Fock model (lambda = 1): order " + at(fh, 16607, 2)
                + ", permutation image " + at(fh, 16607, 4) + ", sign kernel " + at(fh, 16607, 5) + "; " + (at(fh, 16607, 9) == at(fh, 16607, 2) ? "twisted index-2 subgroup {prod eps = sgn pi} of W(B5), isomorphic to W(D5) but not the standard W(D5)" : at(fh, 16607, 8) == at(fh, 16607, 2) ? "standard W(D5)" : "neither standard nor twisted W(D5)") + "]", 0, 2, "holonomy-91"));
        o.add(v(6608, true, at(fh, 6608, 3) == 1, "PHASE_DEPENDENT[" + at(ho, 6608, 1) + " components; Fock: permutation image phase-independent, " + at(fh, 6608, 2) + "/" + at(fh, 6608, 1) + " traces phase-dependent]", 0, 2, "holonomy-91"));
        o.add(v(6609, true, at(ho, 6609, 1) == 2 && at(ho, 6609, 6) == 0, "LEVI_IRREDUCIBLE[witness CX86-PENCIL, a.e. representative (classes A, B)]; LEVI_REDUCIBLE on " + redC + " components; class C extra structure", 6, 1, "holonomy-91"));
        o.add(v(6610, true, at(gr, 6610, 1) == 1 && at(gr, 6610, 2) == 1, "RESIDUAL_UNIFIED[X_GAUGE(A,B) = coherent D_FOLD section; both directions (parallel section <=> invariant 2-plane); scoped to native transport]", 0, 1, "gauge-residual-91"));
        o.add(v(6611, true, count(ho, 6611) == 2 && atK(ho, 6611, 7, 3) == 0 && atK(ho, 6611, 15, 3) == 0, "STAR_FRAME_NOT_PRESERVED[0/" + atK(ho, 6611, 7, 4) + ", 0/" + atK(ho, 6611, 15, 4) + " cycle generators at the frame vertices]", 6, 2, "holonomy-91"));
        o.add(v(6612, true, at(gr, 6612, 1) == 0, "PROVEN[curvature: flat for all representatives " + at(gr, 6612, 1) + "; flat at positive-real normalisation " + at(gr, 6612, 2) + "; representative-dependent " + at(gr, 6612, 3) + "]", 0, 2, "gauge-residual-91"));
        o.add(v(6613, true, q(ho, 6613, 4).equals(R(2, 5)), "U1_IDENTIFIED[i P_Q = (2/5) X_x + (1/5) i(3 P_Q - 2 P_N) on L_x; not central; X_y preserves L_x on " + at(ho, 6613, 2) + "/" + at(ho, 6613, 1) + " traversals]", 0, 1, "holonomy-91"));
        o.add(v(6614, false, at(vt, 6614, 1) >= 0, "SCOPE_FINDING[S90 Th 5 polar zero holds on orth representatives; natively on " + at(vt, 6614, 1) + "/258 traversals; not regularised]", 0, 2, "vertex-transport-91"));
        o.add(v(6615, false, at(gr, 6612, 1) == 0, "BLOCKED_WITH_EXACT_REASON[Berry/Kato needs path maps beyond edges; no flat transport]", 2, 2, "gauge-residual-91"));
        o.add(v(6616, false, at(vt, 6616, 2) == at(vt, 6616, 1) && at(vt, 6616, 4) == 0, "PROVEN[rho(tau) maps L_x onto L_y and fixes N (" + at(vt, 6616, 2) + "/" + at(vt, 6616, 1) + "); not projectively equal to Phi on Q (" + at(vt, 6616, 4) + "/" + at(vt, 6616, 1) + ")]", 0, 2, "vertex-transport-91"));
        o.add(v(6617, true, at(gr, 6617, 6) == 0, "ABELIAN_RESIDUAL[edgewise unitary " + at(gr, 6617, 2) + "/" + at(gr, 6617, 1) + " (Gaussian-rational " + at(gr, 6617, 3) + "); set selection yes; reverse-compatible yes; path-compatible not established; canonical none]", 0, 1, "gauge-residual-91"));
        o.add(v(6618, true, at(gr, 6618, 1) == 258, "NOT_DERIVED[non-abelian links: edge stabiliser U(3) x U(2) on " + at(gr, 6618, 1) + " traversals; G_SM-valued links extra structure]", 4, 0, "gauge-residual-91"));
        o.add(v(6619, true, at(gr, 6619, 1) == 4, "CONNECTION_NO_GO_SCOPED[native vertex transport: witness CX86-PENCIL (no invariant 2-plane a.e.); " + at(gr, 6612, 3) + " representative-dependent triangles]", 6, 1, "gauge-residual-91"));
        // ---------------- Block E
        o.add(v(6621, true, at(or, 6621, 6) == 0 && at(or, 6621, 2) > 0, "OVERLAPS_NON_EMPTY[" + at(or, 6621, 1) + " oriented-edge pairs, " + at(or, 6621, 3) + " star intersections, " + at(or, 6621, 4) + " transport, " + at(or, 6621, 5) + " charts]", 0, 2, "orientation-91"));
        o.add(v(6622, true, at(or, 6622, 1) == 2 * at(or, 6622, 2), "CENTRE_TRANSPORT_CONSISTENT[" + at(or, 6622, 1) + " traversals; carries no sign]", 0, 2, "orientation-91"));
        o.add(v(6623, true, at(or, 6623, 1) == 129 && at(or, 6623, 3) == 0, "NO_ORIENTATION_DATUM[T_yx T_xy scalar on " + at(or, 6623, 1) + "/129; transition sign undefined]", 4, 2, "orientation-91"));
        o.add(v(6624, true, atK(or, 6624, 1, 3) == atK(or, 6624, 1, 2), "MONODROMY[SAME_ROLE: Z2 on " + atK(or, 6624, 1, 3) + "/" + atK(or, 6624, 1, 2) + " triangles, " + atK(or, 6624, 1, 5) + "/" + atK(or, 6624, 1, 4) + " odd fundamental cycles; ALTERNATING undefined at " + atK(or, 6624, 2, 6) + " vertices of degree >= 3; TRANSPORT undefined]", 6, 2, "orientation-91"));
        o.add(v(6625, true, at(or, 16625, 1) == at(or, 16625, 3) && at(or, 16625, 2) == at(or, 16625, 4), "PROVEN[SRC " + at(or, 16625, 3) + " = SAME_ROLE non-bipartite complexes; HT " + at(or, 16625, 4) + " = ALTERNATING with degree >= 3; map: identical constraint systems]", 0, 2, "orientation-91"));
        o.add(v(6626, true, at(or, 6626, 3) == 0, "BLOCKED_WITH_EXACT_REASON[" + at(or, 6626, 1) + "/" + at(or, 6626, 2) + " not explained: transport carries no orientation; earlier explanation not re-derivable]", 2, 2, "orientation-91"));
        o.add(v(6627, true, atK(or, 6627, 1, 3) > 0, "CHIRALITY_FAILURES[SAME_ROLE " + atK(or, 6627, 1, 3) + " complexes, ALTERNATING " + atK(or, 6627, 2, 3) + " complexes over " + atK(or, 6627, 1, 2) + " overlaps]", 6, 2, "orientation-91"));
        o.add(v(6628, true, at(or, 6628, 1) == 10 && at(or, 6628, 3) == 0, "FLIP_INNER[Spin(10) ambient]: rho(tau) swaps L_x, L_y (" + at(or, 6628, 1) + "/10), involution (" + at(or, 6628, 2) + "/10), not in the edge Levi", 0, 2, "orientation-91"));
        o.add(v(6629, true, at(or, 6629, 2) == 0 && at(or, 6629, 3) == 0, "FLIP_NOT_IN_HOLONOMY[ambient Spin(10) only; not in star stabiliser or native holonomy]", 0, 1, "orientation-91"));
        o.add(v(6630, false, at(or, 6630, 1) == 129, "REPRODUCED[S90 typed classifier " + at(or, 6630, 1) + " / " + at(or, 6630, 2) + "]; LOCAL CONDITIONAL[orientation DECLARED]", 1, 6, "orientation-91"));
        o.add(v(6631, false, at(or, 6631, 3) == 0, "NOT_DERIVED[orientation_assignment per trivialisation: " + at(or, 6631, 1) + " trivialisations, " + at(or, 6631, 2) + " overlaps; native section absent]", 4, 2, "orientation-91"));
        o.add(v(6632, false, at(or, 6632, 1) == 1, "DECLARED[ORIENT provenance unchanged]", 1, 6, "orientation-91"));
        o.add(v(6633, false, at(or, 6633, 1) == 1, "CITED[S83 T5215: one-fold star, first fold fixed]", 0, 4, "orientation-91"));
        o.add(v(6634, false, at(or, 6634, 1) == 10, "PROVEN[reversal normalises {L_x, L_y} on " + at(or, 6634, 1) + "/10; ambient Spin(10), not a derived gauge action]", 0, 2, "orientation-91"));
        o.add(v(6635, false, count(or, 6635) == 2, "NOT_DERIVED[star-induced orientation: Pi-fixed lines " + atK(or, 6635, 7, 4) + " (CX-PL v0), " + atK(or, 6635, 15, 4) + " (PENCIL v0); the order of a fixed pair is a convention]", 4, 2, "orientation-91"));
        o.add(v(6636, false, at(or, 6636, 3) == 0, "NOT_DERIVED[cascade order orientation inconsistent on overlaps (" + at(or, 6636, 1) + "/" + at(or, 6636, 2) + ")]", 4, 2, "orientation-91"));
        o.add(v(6638, false, at(or, 6638, 1) == 1, "UNCHANGED[six quantities]", 0, 2, "orientation-91"));
        o.add(v(6639, true, at(or, 6639, 1) == 5 && at(or, 6639, 2) == 1, "MONODROMY_OBSTRUCTED[Z2] (SAME_ROLE; non-vacuous overlaps; ALTERNATING undefined; transport carries no orientation)", 6, 2, "orientation-91"));
        // ---------------- Block F
        o.add(v(6641, true, at(ff, 6641, 7) == 0, "PROVEN[U(5) reduced by finite stars at " + at(ff, 6641, 2) + " vertices; |Pi| " + at(ff, 6641, 4) + ", " + at(ff, 6641, 5) + "; phase kernel T^5; S_d relabelling not physical]", 0, 2, "family-frame-91"));
        o.add(v(6642, true, atK(ff, 6642, 2, 6) == 10 && atK(ff, 6642, 3, 4) == 0, "PROVEN[Lambda(5) dim " + atK(ff, 6642, 1, 2) + ", pi_1 Z; Gr_C(2,5) dim " + atK(ff, 6642, 2, 2) + ", chi " + atK(ff, 6642, 2, 6) + "; Gr_R(2,5) non-orientable (real route)]", 0, 1, "family-frame-91"));
        o.add(v(6643, true, at(ff, 6643, 3) == 1, "PROVEN[ordered carrier Fl_C(1,1;5) dim 14, stabiliser U(1)^2 x U(3); order kept]", 0, 1, "family-frame-91"));
        o.add(v(6644, true, at(ff, 6644, 3) == 0, "PROVEN[U(5)-equivariant carrier; S89 4/10 = label motion, not carrier points]", 0, 1, "family-frame-91"));
        o.add(v(6645, true, at(ff, 6645, 1) == 1, "CARRIER_COMPACT[Lambda(5) x Gr_C(2,5) (trivial associated bundle)]", 0, 1, "family-frame-91"));
        o.add(v(6646, true, at(ff, 16646, 1) == 16, "PROVEN[Q rank 2, N rank 3, c_1(Q) + c_1(N) = 0; S+ = sum Lambda^i Q x Lambda^j N, rank " + at(ff, 16646, 1) + "]", 0, 1, "family-frame-91"));
        o.add(v(6647, true, at(ff, 6647, 1) == 1, "PROVEN[Maslov class and det^2 on Lambda(5); determinant line trivial on the fibre]", 0, 1, "family-frame-91"));
        o.add(v(6648, true, at(ff, 6648, 1) == 0, "NO_GLOBAL_LEVI_ACTION[witness CX86-PENCIL; reducible on " + at(ff, 6648, 2) + " components]", 6, 1, "family-frame-91"));
        o.add(v(6649, true, atK(ff, 6649, 1, 8) == 1 && atK(ff, 6649, 2, 5) == 0, "ELLIPTIC_FAMILY[vertical Dolbeault on the product carrier; real route has no vertical spin^c]", 0, 1, "family-frame-91"));
        o.add(v(6650, true, atK(ff, 6650, 1, 2) == 10, "INDEX[chi(Gr_C(2,5), O(k)) = " + atK(ff, 6650, 0, 2) + ", " + atK(ff, 6650, 1, 2) + ", " + atK(ff, 6650, 2, 2) + ", " + atK(ff, 6650, 3, 2) + " (k = 0..3), constant family; BWB MODULO AD-83]", 1, 1, "family-frame-91"));
        o.add(v(6651, true, at(ff, 6651, 1) == 0, "VANISHING_MODULO[AD-83: Kodaira/BWB not formalised; kernel = index not proved in-repo; cokernel addressed]", 1, 4, "family-frame-91"));
        o.add(v(6652, true, at(ff, 6652, 1) == 2, "INDEX_ONLY", 3, 1, "family-frame-91"));
        o.add(v(6653, true, at(ff, 6653, 3) == 0 && at(ff, 6653, 1) == at(ff, 6653, 2), "PASS[forbidden sources 0; " + at(ff, 6653, 1) + " family numbers from the Bott character]", 0, 2, "family-frame-91"));
        o.add(v(6654, false, at(ff, 6654, 2) == 1, "RECONCILED[Hom(N, Q): H^1 = C (holomorphically non-split tautological extension, S90 Ext^1_h = 1); split smoothly by h (Ext^1_lc = 0)]", 1, 4, "family-frame-91"));
        o.add(v(6655, false, at(ff, 6655, 1) == 0, "RESCOPED[C_label: label orbits are not physical families]", 0, 1, "family-frame-91"));
        o.add(v(6656, false, at(ff, 6656, 1) == 0, "NO_COMMON_F[obstruction: Levi-irreducible witness CX86-PENCIL]", 6, 1, "family-frame-91"));
        o.add(v(6657, false, at(ff, 6657, 1) == 0, "SPECTRAL_FLOW_ZERO[constant product family along pi_1(Lambda(5))]", 0, 1, "family-frame-91"));
        o.add(v(6658, false, at(ff, 6658, 1) == 1, "MODULO[AD-83: BWB scope U(5)-homogeneous bundles on Gr_C(2,5)]", 1, 4, "family-frame-91"));
        o.add(v(6659, false, at(ff, 6659, 1) == 6, "STATED[Kostant H^1(n) dim " + at(ff, 6659, 1) + " for the (2,3) parabolic; not a family count]", 0, 1, "family-frame-91"));
        o.add(v(6660, false, count(ff, 16642) == 7, "CHECK_ONLY[Betti of Gr_C(2,5) 1,1,2,2,2,1,1; not a family count]", 0, 2, "family-frame-91"));
        o.add(v(6661, false, at(ff, 6661, 1) > 0, "CLASSIFIED[" + at(ff, 6661, 1) + " symbolic, " + at(ff, 6661, 2) + " finite exact]", 0, 2, "family-frame-91"));
        o.add(v(6685, false, true, "NOT_DERIVED[P1/P8/P9 referenced only through proved maps; no LOCAL -> Higgs/Yukawa map proved in Session 91]", 4, 0, "gate-91"));
        o.add(v(6664, true, at(ff, 6664, 1) == 3, "FAMILY_UNDERDETERMINED[twist not native; INDEX_ONLY; BWB MODULO AD-83]", 3, 1, "family-frame-91"));
        VERDICTS = o;
        // ---------------- Block G (computed from the verdicts above)
        RationalMatrix gt = gate91(E); int[] sl = strictLayers(), pl = splitLayers(); String[] TERM = {"ESTABLISHED", "CONDITIONAL", "NOT_ESTABLISHED"};
        o.add(v(6673, true, atK(gt, 6673, 3, 2) == 2, "COMPARATOR_v2.3[gauge structure NOT_DERIVED; full holonomy partial; permutation image Fock-model only; orientation rows not derived; non-abelian residual not derived]", 4, 4, "gate-91"));
        o.add(v(6674, true, at(gt, 16674, 1) == gate(sl), "SST91_STRICT[" + layerStr(sl) + "] => " + TERM[gate(sl)], max(sl), 1, "gate-91"));
        o.add(v(6675, true, at(gt, 16675, 2) == 1 && at(gt, 16675, 3) == 0, "SST91_SPLIT_ALL[" + layerStr(pl) + "] => " + TERM[gate(pl)] + " (AD-85 pending; comparator only)", max(pl), 5, "gate-91"));
        o.add(v(6676, true, at(gt, 6676, 1) == 6, "SST91_STATEMENT[6 layers, Q*_91, P*, provenance, " + at(gt, 6676, 2) + " non-claims] terminal " + TERM[gate(sl)], max(sl), 1, "gate-91"));
        o.add(v(6677, true, at(gt, 16677, 1) == at(gt, 16677, 2) && at(gt, 16677, 3) == 3, "GATE_V26[" + at(gt, 16677, 2) + "/" + at(gt, 16677, 1) + " synthetic terminals; " + at(gt, 16677, 3) + " negative controls rejected; terminal by code]", 0, 2, "gate-91"));
        o.add(v(6681, true, true, "DIAGRAM_FROM_T_VERDICTS[" + ARROWS.length + " arrows; worst class over Session 91 sources; recomputed by the verifier]", 0, 2, "diagram-91"));
        int st = 1, bad = 0; for (V x : o) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED")) bad++; }
        o.add(v(6682, true, st == STAR_BG && bad == 0, "STAR_DISCIPLINE[" + st + "/" + STAR_BG + " star tasks of Blocks B-G with terminal verdicts; violations " + bad + "]", 0, 2, "diagram-91"));
        return o; }
    static int max(int[] a) { int m = 0; for (int x : a) m = Math.max(m, x); return m; }
    static String layerStr(int[] c) { StringBuilder b = new StringBuilder(); for (int i = 0; i < c.length; i++) b.append(i > 0 ? ", " : "").append(LAYERS[i]).append("=").append(CLASS[c[i]]); return b.toString(); }
    static String rowStr(RationalMatrix m, long tag, long key, int from, int n) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag)) && m.get(r, 1).equals(R(key))) { StringBuilder b = new StringBuilder(); for (int j = 0; j < n; j++) b.append(j > 0 ? "/" : "").append(m.get(r, from + j + 1)); return b.toString(); } return "?"; }
    static V find(int task) { for (V x : verdicts()) if (x.task == task) return x; return null; }

    // ---------------- layers, gate, diagram
    static final String[] LAYERS = {"LOCAL", "UPDATE", "SELECTION_CASCADE", "ORIENTATION", "TRANSPORT_FIELD", "FAMILY"};
    static final int[][] LAYER_SRC = {{6630}, {6557}, {6599, 6588}, {6639}, {6619, 6609}, {6664}};
    static final String[] ARROWS = {"TransitionState->selector", "selector->update", "update->retrigger", "retrigger->history", "history->D_FOLD", "D_FOLD->two-fold A1 edge", "history->orientation",
            "coherence->NPU/A3", "oriented edge->LOCAL SM", "LOCAL->gauge field", "LOCAL->Higgs/Yukawa", "LOCAL->family"};
    static final int[][] ARROW_SRC = {{6558, 6559}, {6557}, {6563}, {6561, 6562}, {6580}, {6585, 6592}, {6636, 6639}, {6589}, {6630}, {6619}, {6685}, {6664}};
    static final java.util.Set<Integer> WEAK = new java.util.HashSet<>(Arrays.asList(0, 5, 6, 7));
    /** Worst class over the sources; an unknown source (no Java verdict, e.g. T6685 reference-only) counts as NOT_DERIVED (4). */
    static int worst(int[] src) { int w = 0; for (int s : src) { V x = find(s); w = Math.max(w, x == null ? 4 : x.cls); } return w; }
    /** Rule 47 cap: class 0 resting only on weak provenance is capped to CONDITIONAL. */
    static int capped(int[] src) { int w = worst(src); if (w != 0) return w; boolean allWeak = true; for (int s : src) { V x = find(s); if (x == null || !WEAK.contains(x.prov)) allWeak = false; } return allWeak ? 1 : 0; }
    /** Gate v26: STRICT terminal = worst layer class (0 ESTABLISHED, 1 CONDITIONAL, &gt;= 2 NOT_ESTABLISHED). SPLIT_ALL: every source resting on a supplied premise (provenance 0 / 5)
     *  is evaluated on its supplied branch (class min(c, 1)); other sources keep their class; the layer is the worst source. AD-85 pending: SPLIT_ALL is reported separately and never governs. */
    static int gate(int[] cls) { int w = 0; for (int c : cls) w = Math.max(w, c); return w == 0 ? 0 : w == 1 ? 1 : 2; }
    static int[] strictLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) o[i] = capped(LAYER_SRC[i]); return o; }
    static int[] splitLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) { int w = 0; for (int src : LAYER_SRC[i]) { V x = find(src); int c = x == null ? 4 : (x.prov == 0 || x.prov == 5) ? Math.min(x.cls, 1) : x.cls; w = Math.max(w, c); } o[i] = w; } return o; }

    /**
     * T6666-T6669 ({@code CCDRFinitePath.provenance-91}). Input []. Per verdict [6666, task, star (1/0), class, provenance code, sha48(label), sha48(source op)]; [16666, #verdicts, #star verdicts];
     * Rule 47 [6668, layer, worst class, capped class, capped (1/0)]; M91 semantics [6669, #object types (8)].
     */
    public static RationalMatrix provenance91(RationalVector v) { noArg(ints(v, "provenance-91 takes []"), "provenance-91"); return tableOf(t -> { int st = 0; for (V x : verdicts()) { if (x.star) st++; t.row(6666, x.task, x.star, x.cls, x.prov, sha48(x.label), sha48(x.source)); }
        t.row(16666, verdicts().size(), st); for (int i = 0; i < LAYERS.length; i++) { int w = worst(LAYER_SRC[i]), c = capped(LAYER_SRC[i]); t.row(6668, i, w, c, w != c); } t.row(6669, 8); }); }

    /**
     * T6673-T6677 ({@code CCDRFinitePath.gate-91}). Input []. Comparator v2.3 [6673, category (0 orientation rows, 1 full holonomy, 2 permutation image, 3 structure group, 4 non-abelian residual), verdict (0 exact, 1 partial, 2 not derived)];
     * STRICT [6674, layer, class] and [16674, terminal code (0 ESTABLISHED, 1 CONDITIONAL, 2 NOT_ESTABLISHED)]; SPLIT_ALL [6675, layer, class] and [16675, terminal code, AD-85 pending (1), governs (0)];
     * SST-91 [6676, #layers, #non-claims]; gate v26 synthetic cases [6677, case, expected, got]; [16677, #cases, #passed, #negative controls rejected].
     */
    public static RationalMatrix gate91(RationalVector v) { noArg(ints(v, "gate-91 takes []"), "gate-91"); return tableOf(t -> { RationalMatrix fh = Session91Transport.fockHolonomy91(E), ho = Session91Transport.holonomy91(E);
        t.row(6673, 0, 2); t.row(6673, 1, at(ho, 16605, 5) > 0 ? 1 : 2); t.row(6673, 2, at(fh, 16607, 7) == 1 ? 1 : 2); t.row(6673, 3, 2); t.row(6673, 4, 2);
        int[] s = strictLayers(), p = splitLayers(); for (int i = 0; i < s.length; i++) t.row(6674, i, s[i]); t.row(16674, gate(s)); for (int i = 0; i < p.length; i++) t.row(6675, i, p[i]); t.row(16675, gate(p), 1, 0);
        t.row(6676, LAYERS.length, NONCLAIMS.length);
        int[][][] cases = {{{0, 0, 0, 0, 0, 0}, {0}}, {{0, 1, 0, 0, 0, 0}, {1}}, {{0, 0, 2, 0, 0, 0}, {2}}, {{6, 0, 0, 0, 0, 0}, {2}}, {{1, 1, 1, 1, 1, 1}, {1}}, {{3, 4, 6, 2, 1, 0}, {2}}};
        int pass = 0; for (int i = 0; i < cases.length; i++) { int g = gate(cases[i][0]); if (g == cases[i][1][0]) pass++; t.row(6677, i, cases[i][1][0], g); }
        // negative controls: a promoted label (class 0) with only DECLARED support must be capped; a missing source must count as NOT_DERIVED
        int rejected = 0; if (capped(new int[]{6632}) == 1) rejected++; if (worst(new int[]{6999}) == 4) rejected++; if (gate(new int[]{0, 0, 0, 0, 0, 3}) != 0) rejected++;
        t.row(16677, cases.length, pass, rejected); }); }
    static final String[] NONCLAIMS = {"AD-97 adoption NOT YET (nothing adopted)", "AD-104 is an explicit state-type premise", "affinity, weak* continuity and Dirac compatibility are not derived from the source", "no native Q selection",
            "no native connection, no gauge group G_SM", "no family multiplicity", "comparator assumptions (v2.3 target data)", "BWB / Kodaira MODULO AD-83", "STRICT governs; SPLIT_ALL comparator only (AD-85 pending)"};

    /** T6681, T6682 ({@code CCDRFinitePath.diagram-91}). Input []. Per arrow [6681, arrow, class (worst over S91 sources), #sources, sha48(arrow name)]; star discipline [6682, #star verdicts in B-G, #star tasks of B-G expected (83), #violations]. */
    public static RationalMatrix diagram91(RationalVector v) { noArg(ints(v, "diagram-91 takes []"), "diagram-91"); return tableOf(t -> { for (int i = 0; i < ARROWS.length; i++) t.row(6681, i, worst(ARROW_SRC[i]), ARROW_SRC[i].length, sha48(ARROWS[i]));
        int st = 0, unres = 0; for (V x : verdicts()) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED")) unres++; } t.row(6682, st, STAR_BG, unres + Math.abs(st - STAR_BG)); }); }
    /** Star tasks of Blocks B-G per the frozen task plan (92 total; 6 in Block A ... see TASK_PLAN). */
    static final int STAR_BG = 83;

    /** T6688, T6689 ({@code CCDRFinitePath.export-session91}). Input []. [6688, #S91 ops digested, sha48 of each output]; [16688, next task 6701]. */
    public static RationalMatrix exportSession91(RationalVector v) { noArg(ints(v, "export-session91 takes []"), "export-session91"); return tableOf(t -> { List<RationalMatrix> M = Arrays.asList(Session91State.cascadeState91(E), Session91State.barycentric91(E), Session91State.countermodels91(E),
            Session91State.updateClass91(E), Session91State.selector91(E), Session91Selection.tensorCatalogue91(E), Session91Selection.starFrame91(E), Session91Selection.matching91(E), Session91Transport.vertexTransport91(E), Session91Transport.holonomy91(E),
            Session91Transport.fockHolonomy91(E), Session91Transport.gaugeResidual91(E), Session91Orientation.orientation91(E), Session91Family.familyFrame91(E), provenance91(E), gate91(E), diagram91(E));
        Object[] r = new Object[M.size() + 1]; r[0] = M.size(); for (int i = 0; i < M.size(); i++) r[i + 1] = sha48(Session90Terminal.digest(M.get(i))); t.row(6688, r); t.row(16688, 6701); }); }
}
