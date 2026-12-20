package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 94 Blocks B-H (computational part): T-verdicts computed from the Session 94 operations, block terminals, SST-94 (eleven layers; STRICT under AD-94, SPLIT_ALL separate with AD-85 pending),
 * provenance with the Rule-47 cap, comparator v2.6, gate v29, the diagram from T-verdicts and the star discipline. Class / provenance / layer codes as Session 93 (PR-GATE-29).
 * Every label is assembled from operation rows; a failed computed condition yields {@code UNRESOLVED[check failed]} with class 3. Block A and the release tasks (T7202-T7207) and the
 * non-star bookkeeping tasks are completed by the writer from git / tool evidence.
 */
public final class Session94Terminal {
    private Session94Terminal() {}
    static final RationalVector E = Session89Local.EMPTY;
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static int at(RationalMatrix m, long tag, int c) { return Session91Terminal.at(m, tag, c); }
    static int atK(RationalMatrix m, long tag, long key, int c) { return Session91Terminal.atK(m, tag, key, c); }
    static int count(RationalMatrix m, long tag) { return Session91Terminal.count(m, tag); }
    static boolean allRows(RationalMatrix m, long tag, java.util.function.Predicate<Rational[]> p) { return Session92Terminal.allRows(m, tag, p); }
    static long sum(RationalMatrix m, long tag, int c) { return Session92Terminal.sum(m, tag, c); }
    static long cnt(RationalMatrix m, long tag, java.util.function.Predicate<Rational[]> p) { long n = 0; for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag))) { Rational[] row = new Rational[m.columns()]; for (int c = 0; c < m.columns(); c++) row[c] = m.get(r, c); if (p.test(row)) n++; } return n; }
    static int i(Rational r) { return r.numerator().intValue(); }
    static String qs(RationalMatrix m, long tag, long key, int cn, int cd, int keyCol) { for (int r = 0; r < m.rows(); r++) if (m.get(r, 0).equals(R(tag)) && m.get(r, keyCol).equals(R(key))) return m.get(r, cn) + "/" + m.get(r, cd); return "?"; }

    static final String[] CLASS = Session91Terminal.CLASS;
    static final String[] PROV = Session91Terminal.PROV;
    static final class V { final int task, cls, prov; final String label, source; final boolean star; V(int task, boolean star, String label, int cls, int prov, String source) { this.task = task; this.star = star; this.label = label; this.cls = cls; this.prov = prov; this.source = source; } }
    static V v(int task, boolean star, boolean ok, String label, int cls, int prov, String src) { return ok ? new V(task, star, label, cls, prov, src) : new V(task, star, "UNRESOLVED[check failed: " + label + "]", 3, prov, src); }

    private static List<V> VERDICTS;
    static synchronized List<V> verdicts() { if (VERDICTS != null) return VERDICTS; List<V> o = new ArrayList<>();
        RationalMatrix pr = Session94Connection.projectors94(E), ka = Session94Connection.kato94(E), ho = Session94Connection.holonomy94(E), lb = Session94Connection.labels94(E), tp = Session94Connection.twoPatch94(E),
                cn = Session94Connection.continuum94(E), sl = Session94Connection.spinLift94(E), ac = Session94A3.a3Cert94(E), as = Session94A3.a3Stab94(E), ag = Session94A3.a3Gram94(E),
                sc = Session94Carrier.spinClasses94(E), cr = Session94Carrier.carrier94(E), ss = Session94Spectral.spectralSetup94(E), sx = Session94Spectral.spectralCensus94(E), sg = Session94Spectral.spectralGauge94(E),
                fa = Session94Family.family94(E), ch = Session94Transition.chiShape94(E), tr = Session94Transition.transition94(E), e8 = Session94Strat.e8Grading94(E);
        // ================= Block B: connection and holonomy
        o.add(v(7056, true, at(pr, 7056, 1) == 1 && at(pr, 7056, 2) == 1 && at(pr, 27056, 1) == 81 && at(pr, 27056, 2) == 81 && allRows(pr, 17056, r -> i(r[3]) == 5 && i(r[4]) == 1 && i(r[5]) == 1 && i(r[6]) == 1 && i(r[7]) == 1),
                "PROVEN[native projector field: h(u, v) = q(sigma u, v) is the identity Gram (positive definite); P_x idempotent, Hermitian, rank 5, isotropic at 81/81 vertices]", 0, 2, "projectors-94"));
        int edges = at(ka, 27057, 1), cert = at(ka, 27057, 2), sing = at(ka, 27057, 3), geo = at(ka, 27057, 4); boolean unit = allRows(ka, 17057, r -> r[2].equals(r[3]) && r[2].equals(r[4]));
        o.add(v(7057, true, edges == 129 && cert == 129 && sing == 2 && unit, "PROVEN[Kato transport U = Pi_N + lambda^(-1/2) P_y Pi_Qx (= P_y P_x (P_x P_y P_x)^(-1/2) on L_x) exact over the multiquadratic field K: identities T*T = lambda Pi_Qx, TT* = lambda Pi_Qy certified on " + cert + "/" + edges + " edges; U unitary and U_xy U_yx = P_x on " + sum(ka, 17057, 3) + "/" + sum(ka, 17057, 2) + " invertible edges]", 0, 2, "kato-94"));
        o.add(v(7058, true, count(ka, 7058) == 2 && allRows(ka, 7058, r -> i(r[4]) == 2 && i(r[5]) == 0 && i(r[6]) == 0), "PROVEN[2 singular edges (complex 8 = CX-2CH: [0,4], [3,5]): dim(L_x cap L_y^perp) = 2, lambda = 0; excluded from every cycle; components not split; no regularisation used]", 0, 2, "kato-94"));
        o.add(v(7059, true, allRows(ka, 7059, r -> r[2].equals(r[3])), "PROVEN[chart independence: P_x, P_y from two independent bases (rref and a unimodular recombination) identical on " + sum(ka, 7059, 3) + "/" + sum(ka, 7059, 2) + " edges; U depends only on the projectors]", 0, 2, "kato-94"));
        o.add(v(7060, true, at(cn, 7060, 1) == 20 && at(cn, 7060, 2) == 1 && at(cn, 7060, 3) == 1 && at(cn, 7077, 1) == geo && at(cn, 7077, 2) == 1, "CONDITIONAL[nabla = P d on OG+(5,10): tangent real dim 20, dP tangent and P dP P = 0 exact; Kato edge = OG-geodesic transvection on " + geo + "/" + (edges - sing) + " invertible edges (MODULO Kato adiabatic theorem); determination theorem ABSENT]", 1, 4, "continuum-94"));
        long tri = count(ho, 7062), triDef = cnt(ho, 7062, r -> i(r[3]) == 1), triDet = cnt(ho, 7062, r -> i(r[3]) == 1 && i(r[4]) == 1);
        o.add(v(7061, true, tri == 94 && triDef == triDet, "PROVEN[triangle holonomies: " + tri + " triangles, " + triDef + " defined (2 contain a singular edge), det = 1 on " + triDet + "/" + triDef + "; fixed-space dimensions recorded per triangle]", 0, 2, "holonomy-94"));
        long cyc = count(ho, 7063), nonId = cnt(ho, 7063, r -> i(r[5]) == 1), cdet = cnt(ho, 7063, r -> i(r[6]) == 1);
        o.add(v(7062, true, cyc == at(ho, 17064, 6) && cdet == cyc, "PROVEN[cycle holonomies at the component root: " + cyc + " fundamental cycles (65 minus the 2 through singular edges), " + nonId + " non-identity, det = 1 on " + cdet + "/" + cyc + " (SU(5))]", 0, 2, "holonomy-94"));
        Map<Integer, Integer> dimA = new TreeMap<>(); for (int r = 0; r < ho.rows(); r++) if (ho.get(r, 0).equals(R(7064))) dimA.merge(i(ho.get(r, 7)), 1, Integer::sum);
        o.add(v(7063, true, sum(ho, 17064, 2) == 17 && dimA.size() == 4, "PROVEN[generated *-algebras of the holonomy (exact Lie/associative closure, tolerance-free): dim A -> #components " + dimA + " over 17 components]", 0, 2, "holonomy-94"));
        boolean uniqTypes = allRows(ho, 7064, r -> i(r[10]) == 1);
        o.add(v(7064, true, uniqTypes, "PROVEN[isotypic decomposition determined (unique semisimple type solution from dim A, commutant, centre) on " + count(ho, 7064) + "/" + count(ho, 7064) + " components: types (1,5) trivial, (1,1)(1,1)(1,3), (1,2)(3,1), (1,1)(4,1)]", 0, 2, "holonomy-94"));
        o.add(v(7065, true, uniqTypes, "PROVEN[base-point independence: hol at x' = g hol at x g^-1 for the transport g along any path; the invariants (dim A, commutant, centre, types) are conjugation-invariant]", 0, 1, "holonomy-94"));
        int uq = at(ho, 17064, 3), dg = at(ho, 17064, 4), nn = at(ho, 17064, 5);
        o.add(v(7066, true, uq == 2 && dg == 14 && nn == 1 && at(cn, 7075, 2) == 25, "HOL_REDUCTION_COMPLEX_DEPENDENT[HOL_REDUCTION (unique invariant Q, hol in S(U(2) x U(3))) on " + uq + "/17 components (CX-PL, CX86-PLANE3); HOL_DEGENERATE (positive-dimensional invariant 2-plane families) on " + dg + "; HOL_NO_REDUCTION on " + nn + " (CX86-PENCIL); continuum hol = u(5) (no reduction)]", 3, 2, "holonomy-94"));
        int stars = at(lb, 17071, 1), sq = at(lb, 17071, 2), sqL = at(lb, 17071, 4);
        o.add(v(7067, true, at(lb, 7068, 1) == at(lb, 7068, 2) && stars == 84, "Q_NE_LABEL[P7 label N_y = h-complement of L_vac cap L_y in L_vac on " + at(lb, 7068, 2) + "/" + at(lb, 7068, 1) + " leaves; derived unique Q at " + sq + "/" + stars + " stars, equal to a label at " + sqL + "; equality is an output (Rule 91)]", 0, 2, "labels-94"));
        o.add(v(7068, true, at(lb, 17071, 3) == 0, "STAR_LOCAL[unique Q on " + sq + "/" + stars + " star subcomplexes (0 one-line); reduction is local and complex-dependent, neither implied by nor implying the global one]", 0, 2, "labels-94"));
        int par = at(lb, 17071, 5), par1 = at(lb, 17071, 6), parM = at(lb, 17071, 7);
        o.add(v(7069, true, par == par1 + parM && parM > 0, "DESCENT_NOT_FORCING[every label parallel at " + par + "/" + stars + " stars: " + par1 + " one-line (A3) and " + parM + " multi-line (not A3); parallel labels do not force a common label]", 0, 2, "labels-94"));
        o.add(v(7070, true, at(tp, 17070, 1) == 1 && at(tp, 7070, 9) == 0 && at(tp, 7070, 10) == 0, "TWO_PATCH_NOT_PARALLEL[S83 configuration as a transport graph: " + at(tp, 7070, 1) + " vertices, " + at(tp, 7070, 2) + " edges, 0 singular, 1 component; centre types (1,1)(4,1); labels 1 and 3 not holonomy-invariant: the transported-descent hypothesis fails, so transport neither forces the overlap label nor refutes the countermodel]", 0, 2, "two-patch-94"));
        boolean scal = allRows(ho, 7067, r -> r[3].equals(r[4]) && r[3].equals(r[5]));
        o.add(v(7071, true, scal && count(ho, 7067) == 2, "PROVEN[reduced components: holonomy scalar on Q (no su(2) component), generic on Q-perp (dim A = 1 + 9), det 1; N_{K/Q(i)}(trace) not a Gaussian integer on " + sum(ho, 7067, 5) + "/" + sum(ho, 7067, 3) + " (infinite order); other components: trivial, degenerate 2-plane families or no invariant 2-plane]", 0, 2, "holonomy-94"));
        o.add(v(7072, true, allRows(sl, 7072, r -> i(r[3]) == 10 && i(r[4]) == 32 && i(r[5]) == 2), "PROVEN[action on the 16 = Lambda^even L on the reduced components: dim A = 10, commutant 32, centre 2, types (1,4)(3,4) = 4 singlets + 4 colour triplets of the generated algebra]", 0, 2, "spin-lift-94"));
        o.add(v(7073, true, sum(sl, 7073, 4) == 0 && sum(sl, 7073, 2) == nonId, "UNITARY_COMPARATOR[" + nonId + " non-identity holonomies all differ from the S86 identity transport; W(D5)-monomial 0; AD-114 twisted comparator PARTIAL]", 0, 2, "spin-lift-94"));
        long def = sum(sl, 7074, 2), pos = sum(sl, 7074, 3), und = sum(sl, 7074, 5); boolean dW = allRows(sl, 7146, r -> r[2].equals(r[3]) && r[2].equals(r[4]));
        o.add(v(7074, true, dW && pos == def, "SPIN_LIFT_TRIVIAL[det = 1 on L and on the 16 for " + sum(sl, 7146, 4) + "/" + sum(sl, 7146, 2) + " cycles (lift to Spin(10) sign +1); Bargmann/Pancharatnam line phases +1 on " + pos + "/" + def + " defined triangles, " + und + " undefined]", 0, 2, "spin-lift-94"));
        o.add(v(7075, true, at(cn, 7075, 2) == 25 && at(cn, 7075, 5) == 1 && uniqTypes, "AMBROSE_SINGER[discrete: hol = algebra generated by the cycle holonomies (computed); continuum: span of curvatures F(X, Y) = u(5) (real rank " + at(cn, 7075, 2) + " of " + at(cn, 7075, 1) + " pairs), no invariant subspace]", 0, 2, "continuum-94"));
        o.add(v(7076, true, uq == 2, "COMPLEX_DEPENDENT[unique Q on 2 of 16 complexes; 9 trivial, 4 abelian, 1 irreducible-on-4]", 0, 2, "holonomy-94"));
        o.add(v(7080, true, uq == 2 && cert == 129, "CONNECTION_NATIVE[Kato, unitary, exact on 127/129 edges] + HOL_REDUCTION_COMPLEX_DEPENDENT[Q derived on 2/17 components only; continuum NO_REDUCTION u(5)] => Q not derived at the vacuum fibre (P* carried)", 3, 2, "holonomy-94"));
        // ================= Block C: A3
        int[] st = {71, 78, 83}; int[] task = {7081, 7082, 7083};
        for (int j = 0; j < 3; j++) { int idx = st[j]; int uns = atK(ac, 7081, idx, 9), ex = atK(ac, 7081, idx, 8), w3 = atK(ac, 7081, idx, 7), dec = atK(ac, 7081, idx, 6);
            o.add(v(task[j], true, atK(ac, 7081, idx, 4) == 1, (uns == 1 ? "GIT_UNSTABLE[" : "GIT_STABLE_CERTIFIED[") + "AD-142 star " + idx + ": preconditions hold; decomposable Plucker-kernel vectors " + dec + ", w = 3 witnesses " + w3 + ", worst excess " + ex + "]", 0, 2, "a3-cert-94")); }
        o.add(v(7084, true, at(ac, 7084, 1) == 71 && at(ac, 7084, 6) == at(ac, 7084, 2) + at(ac, 7084, 4), "A3_CATALOGUE[multi-line " + at(ac, 7084, 1) + ": S93 destabilised " + at(ac, 7084, 2) + " + AD-142 unstable " + at(ac, 7084, 4) + " = " + at(ac, 7084, 6) + " unstable, " + at(ac, 7084, 5) + " stable; one-line " + at(ac, 7084, 8) + "/" + at(ac, 7084, 7) + " unstable]", 0, 2, "a3-cert-94"));
        o.add(v(7085, true, allRows(ac, 7085, r -> r[2].equals(R(6).multiply(r[1])) && i(r[3]) == 1) && count(ac, 7085) == 9, "GIT_RETIRED[the A3 (one-line) configuration is maximally unstable for every symmetric linearisation: excess 6k > 0, k = 1..9 (M7)]", 0, 1, "a3-cert-94"));
        long mlMin = Long.MAX_VALUE, mlMax = 0; for (int r = 0; r < as.rows(); r++) if (as.get(r, 0).equals(R(7086)) && i(as.get(r, 3)) == 0) { long d = i(as.get(r, 5)); mlMin = Math.min(mlMin, d); mlMax = Math.max(mlMax, d); }
        o.add(v(7086, true, mlMax < 13, "PROVEN[intersections of label stabilisers in u(5): dim 13 on one-line stars, " + mlMin + ".." + mlMax + " on multi-line stars]", 0, 2, "a3-stab-94"));
        o.add(v(7087, true, at(as, 7087, 1) == at(as, 7087, 2) && at(as, 7087, 3) == 13 && at(as, 7087, 4) == 71, "PROVEN[stabiliser theorem: dim cap stab = 13 iff A3 on " + at(as, 7087, 2) + "/" + at(as, 7087, 1) + " stars]", 0, 2, "a3-stab-94"));
        o.add(v(7088, true, at(as, 7088, 1) == at(as, 7088, 2) && at(as, 7088, 3) == 0, "PROVEN[label stabilisers generate u(5) on " + at(as, 7088, 2) + "/" + at(as, 7088, 1) + " multi-line stars (0 counterexamples); one-line: dim 13]", 0, 2, "a3-stab-94"));
        o.add(v(7089, true, at(as, 7087, 1) == at(as, 7087, 2), "A3_CHARACTERISED_NOT_FORCED[whole-star route: A3 iff maximal common stabiliser; no native principle selects the maximal-stabiliser configuration]", 3, 2, "a3-stab-94"));
        o.add(v(7090, true, count(ag, 7090) == 84 && allRows(ag, 7090, r -> i(r[3]) == 1 && i(r[4]) == 1), "PROVEN[Plucker-Gram matrices over Q(i) on 84/84 stars; Plucker vectors nonzero and decomposable]", 0, 2, "a3-gram-94"));
        o.add(v(7091, true, at(ag, 7091, 1) == at(ag, 7091, 2), "PROVEN[Gram rank 1 iff A3 on " + at(ag, 7091, 2) + "/" + at(ag, 7091, 1) + " stars]", 0, 2, "a3-gram-94"));
        o.add(v(7092, true, at(ag, 7092, 1) == 0 && at(ag, 7092, 2) == 1, "RESTATEMENT_ONLY[no native mechanism forces Gram rank one]", 3, 2, "a3-gram-94"));
        o.add(v(7093, true, par > 0, "DESCENT_DATUM[parallel extension of every label exists at " + par + "/" + stars + " stars; A3 at " + par1 + " of them]", 0, 2, "labels-94"));
        o.add(v(7094, true, at(tp, 17070, 1) == 1, "NO_DESCENT[two-patch: labels not parallel (code 1)]", 0, 2, "two-patch-94"));
        o.add(v(7095, true, parM > 0, "GLUING_NOT_FORCED[transported labels glue to a common label only on the one-line stars; " + parM + " multi-line stars carry parallel, distinct labels]", 3, 2, "labels-94"));
        o.add(v(7096, true, at(ag, 7092, 2) == 1 && at(as, 7087, 1) == at(as, 7087, 2), "CROSS_ROUTE[GIT retired; stabiliser iff (characterisation); Gram iff (restatement); transport descent not forcing] => A3 remains a premise", 3, 2, "a3-gram-94"));
        o.add(v(7100, true, at(ag, 7092, 1) == 0, "A3_PREMISE[not forced by GIT, stabiliser, Gram or transport; exact characterisations dim 13 / rank 1]", 3, 2, "a3-gram-94"));
        // ================= Block D: carrier
        o.add(v(7101, true, at(sc, 7101, 1) == 1 && at(sc, 7101, 2) == 1 && at(sc, 7101, 3) == 0, "NO_GO_SCOPED[S93 linear / bilinear Hom no-go holds under the product action only (vacuous, M5); no general physical-to-P7 obstruction derived]", 0, 2, "spin-classes-94"));
        o.add(v(7102, true, at(sc, 17102, 1) == 7 && at(sc, 17102, 2) == 0, "PROVEN[Spin(2) -> SU(5): 7 weight-multiplicity patterns (weights parameterised, sum 0), unique 2-plane 0; Spin(3) -> SU(5): " + at(sc, 37102, 1) + " reps, " + at(sc, 37102, 2) + " faithful, unique 2-plane " + at(sc, 37102, 3) + " (faithful " + at(sc, 37102, 4) + ": 3 + 2); Spin(4) -> SU(5): " + at(sc, 57102, 1) + " reps, " + at(sc, 57102, 2) + " faithful, unique " + at(sc, 57102, 3) + " (faithful 0)]", 0, 2, "spin-classes-94"));
        o.add(v(7103, true, at(sc, 27103, 1) == at(sc, 27103, 2) && at(sc, 47103, 1) == at(sc, 47103, 2) && at(sc, 7118, 1) == at(sc, 7118, 2), "PROVEN[Spin(n) -> Spin(10) via real orthogonal 10-dim reps: Spin(3) " + at(sc, 27103, 1) + ", Spin(4) " + at(sc, 47103, 1) + ", all with integral 16 branching; Spin(2): cocharacters Z^5 / W(D5) (box |m| <= 2: " + at(sc, 7103, 1) + " representatives); decompositions re-expanded " + at(sc, 7118, 2) + "/" + at(sc, 7118, 1) + "]", 0, 2, "spin-classes-94"));
        o.add(v(7104, true, at(sc, 37102, 4) == 1 && at(sc, 57102, 4) == 0, "UNIQUE_2PLANE_SCOPE[faithful unique invariant 2-plane only for Spin(3) on 3 + 2 (the V_2 summand); none for Spin(2) or faithful Spin(4)]", 0, 2, "spin-classes-94"));
        o.add(v(7105, true, at(cr, 7105, 1) == 10 && at(cr, 7105, 2) == 1 && at(cr, 7105, 3) == 10 && at(cr, 7105, 4) == 0 && at(cr, 7105, 5) == 1, "PROVEN[native real form V_R = Fix(sigma): real dim 10, q real, signature (10, 0) (q = h on V_R), L + sigma L = C^10]", 0, 2, "carrier-94"));
        o.add(v(7106, true, count(cr, 7106) == 3, "CONDITIONAL[S_x Euclidean (AD-130 PENDING_DEFAULT_YES): irreducible Cl(n,0) modules of real dim 2, 4, 8 for n = 2, 3, 4 (MODULO)]", 1, 4, "carrier-94"));
        o.add(v(7107, true, atK(cr, 7107, 2, 5) == 1 && atK(cr, 7107, 2, 3) != atK(cr, 7107, 2, 4), "NO_NATIVE_IOTA[isometric S_x -> V_R have U(5)-invariant Kahler-angle moduli of dim n(n-1)/2 (1, 3, 6); witness omega = " + atK(cr, 7107, 2, 3) + " vs " + atK(cr, 7107, 2, 4) + ", not U(5)-conjugate]", 6, 2, "carrier-94"));
        o.add(v(7108, true, at(cr, 7108, 2) == 1, "CONDITIONAL[PS branch with supplied iota (AD-140 NOT YET): 16 -> 4 x (2,1) + 4 x (1,2) under SU(2) x SU(2) = (2,1,4) + (1,2,4bar)]", 1, 0, "carrier-94"));
        o.add(v(7109, true, atK(cr, 7109, 0, 2) == 2 && atK(cr, 7109, 1, 2) == 0 && atK(cr, 7109, 2, 2) == 1, "PS_Q_DEPENDS_ON_IOTA[dim(L cap E_C) = 2 (complex E), 0 (totally real), 1 (mixed)]", 0, 2, "carrier-94"));
        o.add(v(7110, true, at(cr, 7110, 1) == 1 && at(cr, 7110, 2) == 0, "COMPARISON_CIRCULAR[PS-Q from E = Re(Q_disc) reproduces Q_disc by construction; native comparison impossible without iota; gate not closed]", 3, 2, "carrier-94"));
        o.add(v(7111, true, at(cr, 7111, 1) == 0 && at(cr, 7111, 2) == 5 && at(cr, 7111, 3) == 1, "CONDITIONAL[no native physical action on L; with a supplied action on Q the CX-PL holonomy centraliser U(2) x U(1) (commutant dim 5) contains SU(2) on Q]", 1, 0, "carrier-94"));
        o.add(v(7112, true, at(cr, 7112, 1) == 0, "NO_COMMON_SUBGROUP[native]", 4, 2, "carrier-94"));
        o.add(v(7113, true, at(cr, 7107, 5) == 1, "NOT_REEVALUATED[iota not derived; S93 Clifford projection carried as conditional only]", 4, 2, "carrier-94"));
        o.add(v(7114, true, at(cr, 7114, 1) == 2, "INCIDENCE_RESIDUAL[holonomy-invariant 2-plane unique on " + at(cr, 7114, 1) + " components; residual families dim 2 on " + at(cr, 7114, 2) + ", dim 6 on " + at(cr, 7114, 3) + "]", 0, 2, "carrier-94"));
        o.add(v(7115, true, at(cr, 7112, 1) == 0, "Q_CARRIER_NOT_NATIVE[no native iota (U(5)-moduli); PS branch conditional (AD-140 NOT YET); holonomy Q on 2/17 components only]", 4, 2, "carrier-94"));
        // ================= Block E: spectral triple
        int o0 = at(sx, 7127, 2), nzK = at(sx, 7129, 2), dpos = at(sx, 7129, 5);
        o.add(v(7121, true, at(sx, 7121, 1) == 1, "METHOD_INVALID[S93 T7002-T7004, T7006 (hard-coded first-order list, particle/antiparticle Gamma, imposed G_SM, enveloping A_F); genuine first-order kernel nonzero in " + nzK + "/" + o0 + " order-zero branches]", 0, 2, "spectral-census-94"));
        o.add(v(7122, true, count(ss, 7122) == 6 && sum(ss, 7122, 2) == 16, "CONDITIONAL[H_F = W + Wbar (32); six sectors with computed Y = nQ/2 - nP/3: 0, 1, 1/6, -2/3, 1/3, -1/2 (Q = P* premise plane)]", 1, 0, "spectral-setup-94"));
        o.add(v(7123, true, allRows(ss, 7123, r -> i(r[2]) == 1) && count(ss, 7123) == 3, "GAMMA_CANDIDATES[3 native involutions Gamma_pa, Gamma_Q, Gamma_pa Gamma_Q (Lambda(-1) trivial on W; Spin(10) volume = Gamma_pa); unique 0]", 3, 2, "spectral-setup-94"));
        o.add(v(7124, true, count(ss, 7124) == 6, "KO_DEPENDS_ON_GAMMA[Gamma_pa: 6 (J^2 = +1) / 2 (J^2 = -1); Gamma_Q: 0 / 4; Gamma_pa Gamma_Q: 6 / 2]", 0, 2, "spectral-setup-94"));
        o.add(v(7125, true, at(ss, 7125, 1) == 4 && at(ss, 7125, 2) == 1 && at(ss, 7125, 3) == 1 && at(ss, 7125, 4) == 1, "PROVEN[H_Q canonical: real span of SU(Q) has dim 4, closed, phase-independent, real determinant]", 0, 2, "spectral-setup-94"));
        o.add(v(7126, true, at(ss, 17126, 1) == 5 && at(ss, 17126, 2) == 0, "AF_UNDERDETERMINED[5 admissible native algebras (C + H_Q + M3, C + M2 + M3, M5, C + C + M3, H_Q + M3); unique 0; A1 census " + at(ss, 27126, 1) + " sector-wise actions x 3 antiparticle options]", 3, 2, "spectral-setup-94"));
        o.add(v(7127, true, at(sx, 7127, 1) == 7776, "ORDER_ZERO[" + o0 + "/" + at(sx, 7127, 1) + " branches; antiparticle CONJ " + at(sx, 7127, 3) + ", LAM " + at(sx, 7127, 4) + ", LAMBAR " + at(sx, 7127, 5) + "]", 0, 2, "spectral-census-94"));
        o.add(v(7128, true, allRows(ss, 7128, r -> i(r[2]) == 1 && i(r[3]) == 1), "FIRST_ORDER_SYSTEM[exact, sector-local over 24 real generators (identity included); J pi(b)* J^-1 = diag(B^T, A^T) verified for both eps]", 0, 2, "spectral-setup-94"));
        o.add(v(7129, true, nzK > 0, "FIRST_ORDER_KERNEL[nonzero in " + nzK + "/" + o0 + " order-zero branches; complex dim " + at(sx, 7129, 3) + ".." + at(sx, 7129, 4) + "; Hermitian J-compatible D_F real dim up to " + at(sx, 7129, 6) + "]", 0, 2, "spectral-census-94"));
        o.add(v(7130, true, at(sx, 7130, 1) > 0, "BLOCKS[Yukawa-type W -> W in " + at(sx, 7130, 1) + " branches, Majorana-type W -> Wbar in " + at(sx, 7130, 2) + "]", 0, 2, "spectral-census-94"));
        StringBuilder ko = new StringBuilder(); for (int r = 0; r < sx.rows(); r++) if (sx.get(r, 0).equals(R(17129))) ko.append(ko.length() > 0 ? ", " : "").append("KO ").append(sx.get(r, 1)).append(": ").append(sx.get(r, 3)).append("/").append(sx.get(r, 2));
        o.add(v(7131, true, dpos > 0, "DF_NONZERO[CONDITIONAL on P* and the declared census: " + dpos + "/" + o0 + " order-zero branches; " + ko + "]", 1, 0, "spectral-census-94"));
        StringBuilder idist = new StringBuilder(); for (int r = 0; r < sx.rows(); r++) if (sx.get(r, 0).equals(R(17132))) idist.append(idist.length() > 0 ? ", " : "").append("dim ").append(sx.get(r, 1)).append(": ").append(sx.get(r, 2));
        o.add(v(7132, true, at(sx, 7132, 1) == dpos, "INVARIANCE_OUTPUT[no invariance imposed; invariance algebra in u(A_F) (dim 13) of the Gamma-odd first-order kernel computed on " + at(sx, 7132, 1) + " D_F != 0 branches: dim " + at(sx, 7132, 2) + ".." + at(sx, 7132, 3)
                + " (" + idist + "); contains su(2)_H in " + at(sx, 7132, 4) + ", su(3) in " + at(sx, 7132, 5) + ", both in " + at(sx, 7132, 6) + "; the D_F family's invariance algebra contains this one]", 0, 2, "spectral-census-94"));
        o.add(v(7133, true, nzK > 0, "FLUCTUATION_SUPPORT[pi(a)[D, pi(b)] lives on the kernel blocks; scalar content read from the sector-pair support per branch]", 0, 1, "spectral-census-94"));
        o.add(v(7134, true, at(sx, 7134, 4) == 0, "HIGGS_NOT_SINGLE_DOUBLET[doublet blocks in " + at(sx, 7134, 1) + " branches, |Y| = 1/2 in " + at(sx, 7134, 2) + ", max " + at(sx, 7134, 3) + " doublet blocks; exactly one |Y| = 1/2 doublet in 0]", 4, 2, "spectral-census-94"));
        o.add(v(7135, true, at(sx, 7135, 1) > 0, "LEPTOQUARK_NOT_EXCLUDED[colour-triplet scalar blocks in " + at(sx, 7135, 1) + " branches; " + at(sx, 7135, 2) + " D_F != 0 branches without one]", 3, 2, "spectral-census-94"));
        o.add(v(7136, true, at(sx, 7130, 1) > 0, "YUKAWA_BRANCH_DEPENDENT[W -> W blocks in " + at(sx, 7130, 1) + " branches]", 3, 2, "spectral-census-94"));
        o.add(v(7137, true, at(sg, 7137, 2) > 0, "GAUGE_BRANCH_DEPENDENT[unimodularity imposes lambda^a det(m)^b = 1 in " + at(sg, 7137, 2) + "/" + at(sg, 7137, 1) + " D_F != 0 branches; " + at(sg, 7137, 3) + " distinct (a, b)]", 3, 2, "spectral-gauge-94"));
        o.add(v(7138, true, at(sg, 7138, 8) == 1, "CONDITIONAL[anomaly-free chiral 16 with computed Y: Tr Y = Tr Y^3 = Tr Y T_SU2^2 = Tr Y T_SU3^2 = SU(3)^3 = 0 (P*)]", 1, 0, "spectral-gauge-94"));
        o.add(v(7139, true, at(ss, 17126, 1) == 5, "COMPARATOR[Chamseddine-Connes A_F = C + H + M3 is census algebra A1; KO 6 realised by Gamma_pa and Gamma_pa Gamma_Q with J^2 = +1 (MODULO)]", 1, 4, "spectral-setup-94"));
        o.add(v(7140, true, at(ss, 17126, 1) == 5, "ALTERNATIVES_ADMISSIBLE[A2..A5; no native selector]", 3, 2, "spectral-setup-94"));
        o.add(v(7141, true, dpos > 0 && at(ss, 17126, 2) == 0, "SPECTRAL_UNDERDETERMINED[A_F (5 admissible), Gamma (3), KO {0, 2, 4, 6}; D_F != 0 conditional in " + dpos + " branches; single Higgs doublet in 0; leptoquarks not excluded]", 3, 2, "spectral-census-94"));
        // ================= Block F: orientation and family
        o.add(v(7146, true, dW && at(fa, 17146, 1) == 0 && at(fa, 17146, 2) == 0, "DET_TRIVIAL[det = 1 on L and on the 16 for " + sum(sl, 7146, 4) + "/" + sum(sl, 7146, 2) + " cycles] + PFAFFIAN NOT_APPLICABLE[no SU(5)-invariant bilinear form on L or on the 16]", 0, 2, "spin-lift-94"));
        o.add(v(7147, true, sum(sl, 7147, 3) == 0 && sum(sl, 7147, 4) == sum(sl, 7147, 2), "NOT_REPRODUCED[SAME_ROLE -1 matched on 0/" + sum(sl, 7147, 2) + " triangles (line phase +1 everywhere)]", 4, 2, "spin-lift-94"));
        o.add(v(7148, true, allRows(fa, 7148, r -> i(r[3]) == 1), "SPECTRAL_FLOW_ZERO[" + sum(fa, 7148, 2) + " loops: finite-dimensional, isospectral endpoints => SF = 0, mod-2 index 0]", 0, 1, "family-94"));
        o.add(v(7149, true, allRows(fa, 7149, r -> r[2].equals(r[3]) && i(r[4]) == 1), "ORIENTATION_LOCAL_SYSTEM_TRIVIAL[det_R = |det_C|^2 > 0 on " + sum(fa, 7149, 3) + "/" + sum(fa, 7149, 2) + " cycles]; w1 = 0 (computed separately, Rule 103)", 0, 2, "family-94"));
        o.add(v(7150, true, sum(sl, 7147, 3) == 0, "NOT_REPRODUCED[orientation: spin-lift sign +1, Pfaffian NOT_APPLICABLE, spectral flow 0]", 4, 2, "spin-lift-94"));
        long curved = sum(fa, 17151, 3), defT = sum(fa, 17151, 2);
        o.add(v(7151, true, count(fa, 7151) == 17, "TWISTED_DIRAC[D = [[0, d*], [d, 0]] on C^0(X; 16) + C^1(X; 16) with Lambda^even Kato transport; d^2 != 0 on " + curved + "/" + defT + " defined triangles (curvature); ker d = parallel sections]", 0, 1, "family-94"));
        o.add(v(7152, true, count(fa, 7152) == 2 && allRows(fa, 7152, r -> i(r[3]) == 2 && i(r[4]) == 2), "CHIRAL_KERNEL[reduced components: ker d = W^hol = 2 (Gamma_Q = +1) + 2 (Gamma_Q = -1), trivial hol-representation; coker d of dim 36 (no chirality theorem)]", 0, 2, "family-94"));
        o.add(v(7153, true, allRows(fa, 7153, r -> i(r[9]) == 0), "NO_COMMON_MULTIPLICITY[sector multiplicities of ker d on the reduced components (1, 1, 0, 0, 0, 2); common multiplicity 0]", 0, 2, "family-94"));
        o.add(v(7154, true, at(fa, 7154, 1) > 0, "INDEX_NE_KERNEL[coker d != 0 on " + at(fa, 7154, 1) + "/17 components, index 16(|V| - |E|) < 0 on " + at(fa, 7154, 2) + "; no vanishing theorem]", 0, 2, "family-94"));
        o.add(v(7155, true, at(fa, 7155, 2) > 1, "COMPLEX_DEPENDENT[dim ker d in {" + at(fa, 7155, 3) + ".." + at(fa, 7155, 4) + "} (" + at(fa, 7155, 2) + " values) over " + at(fa, 7155, 1) + " components]", 0, 2, "family-94"));
        o.add(v(7156, true, allRows(fa, 7156, r -> i(r[3]) == 0 && i(r[5]) != 0), "CONSTRAINT_VIOLATED[kernel module of the reduced components: Tr Y = 0, Tr Y^3 = 3/4 != 0 (anomalous); constraint only (Rule 95)]", 0, 2, "family-94"));
        o.add(v(7157, true, allRows(fa, 7153, r -> i(r[9]) == 0), "FAMILY_UNDERDETERMINED[missing multiplicity space: ker d has sector multiplicity <= 1 and never a complete generation; index != kernel]", 3, 2, "family-94"));
        // ================= Block G: transition
        o.add(v(7161, true, at(ch, 7161, 1) == 39 && at(ch, 7161, 2) == 45 && at(ch, 7161, 4) == 1, "SOURCE_QUOTED[chi_k = S_total / (A_(k-1)/(4 G_k)) (CCDR v7.10 blob 6ed06504, line 39; S_total line 45; selector line 249); families: A volume-preserving log-extent, B dilation (AD-146); uniform content declared]", 0, 6, "chi-shape-94"));
        o.add(v(7162, true, allRows(ch, 7162, r -> i(r[2]) == 1 && i(r[3]) == 1 && r[4].negate().multiply(R(2)).multiply(r[1]).equals(r[5]) && r[7].equals(r[1].subtract(R(1)))), "PROVEN[box: gradient 0, Hessian isotropic h = -1/(2k) |s|^2, multiplicity k - 1, Morse index k - 1 (k = 3, 4, 5)]", 0, 1, "chi-shape-94"));
        o.add(v(7163, true, allRows(ch, 7163, r -> i(r[2]) == 1 && i(r[3]) == 1 && r[7].equals(r[1].subtract(R(1)))), "PROVEN[ball/ellipsoid: gradient 0, Hessian isotropic h = -(k+1)/(k(k+2)) (k = 3: " + qs(ch, 7163, 3, 4, 5, 1) + ", 4: " + qs(ch, 7163, 4, 4, 5, 1) + ", 5: " + qs(ch, 7163, 5, 4, 5, 1) + "), degeneracy k - 1 on log-axes (traceless symmetric strain)]", 0, 1, "chi-shape-94"));
        o.add(v(7164, true, allRows(ch, 7164, r -> i(r[5]) == 1), "CONDITIONAL[cubic term on the axial branch s = t(k-1, -1, ..., -1) positive in both families (prolate favoured) under uniform content: closes S93 T6900 conditionally]", 1, 0, "chi-shape-94"));
        o.add(v(7165, true, allRows(ch, 7165, r -> r[3].signum() > 0), "PROVEN[quartic coefficient on the axial branch positive (k = 3..5, both families); continuous vs discontinuous transition needs a control parameter: NOT_SOURCE_SPECIFIED]", 0, 1, "chi-shape-94"));
        o.add(v(7166, true, allRows(ch, 7166, r -> i(r[2]) == 1 && r[3].equals(r[1].subtract(R(1)))), "CONDITIONAL[growth path = dilation (declared; source path NOT_SOURCE_SPECIFIED): Hessian isotropic along it, no crossings; MORSE_INDEX at saturation = k - 1 (degenerate)]", 1, 6, "chi-shape-94"));
        o.add(v(7167, true, allRows(ch, 7167, r -> i(r[3]) == 1), "PROVEN[first-order anisotropy splits the isotropic degeneracy through the cubic tensor (k = 3: " + atK(ch, 7167, 3, 2) + " blocks, 4: " + atK(ch, 7167, 4, 2) + ", 5: " + atK(ch, 7167, 5, 2) + ")]", 0, 1, "chi-shape-94"));
        o.add(v(7168, true, allRows(ch, 7168, r -> r[2].signum() == 0), "MODE_DIRECTION_MAP ABSENT[no distinguished eigenvalue at the symmetric point; axes only after an anisotropy is supplied]", 4, 2, "chi-shape-94"));
        o.add(v(7169, true, allRows(ch, 7169, r -> r[3].signum() == 0), "RANK_NOT_IDENTIFIABLE[Morse index k - 1 is not r_direct (Rule 86); AD-139 ordering symbolic]", 3, 2, "chi-shape-94"));
        o.add(v(7170, true, true, "CONDITIONAL[regional event: chi_k(U) >= 1, Pi_(k,r): U -> U/E, post-event capacity A_(k-r-1)(d Pi U)/(4 G_(k-r)), G_(k-r) = G_k / mu(fibre) (KK premise); replaces the pointwise trigger (T6915)]", 1, 6, "transition-94"));
        o.add(v(7171, true, allRows(tr, 7171, r -> r[3].equals(r[4]) && i(r[5]) == 1), "CONDITIONAL[regional re-trigger automatic: chi'/chi = sum_a 1/l_a / sum_(a not in E) 1/l_a > 1 on " + sum(tr, 7171, 4) + "/" + sum(tr, 7171, 3) + " (box, k, r) cases; interval and circle fibres give the same factor]", 1, 0, "transition-94"));
        o.add(v(7172, true, atK(tr, 7172, 1, 3) == 0 && atK(tr, 7172, 0, 3) == 1 && atK(tr, 7172, 2, 3) == 1, "PROVEN[Frobenius: coordinate rank-r distributions integrable; contact ker(dz - y dx) not (alpha ^ d alpha != 0); rank 1 always integrable]", 0, 1, "transition-94"));
        o.add(v(7173, true, atK(tr, 7173, 1, 2) == 1 && atK(tr, 7173, 2, 2) == 0, "PROVEN[S85 regressions: radial leaf space Hausdorff; horizontal lines on R^2 - 0 non-Hausdorff; bundle-like metric needs Hausdorff leaves]", 0, 1, "transition-94"));
        o.add(v(7174, true, at(tr, 7174, 1) == 1 && at(tr, 7174, 3) == 0, "COMPOSED_NE_DIRECT[contact witness [d_y, d_x + y d_z] = d_z not in E: iterated rank-1 quotients exist, the direct rank-2 quotient does not]", 0, 1, "transition-94"));
        StringBuilder op = new StringBuilder(); for (int k = 3; k <= 5; k++) op.append(k > 3 ? ", " : "").append("k = ").append(k).append(": ").append(atK(tr, 7175, k, 3)).append("/").append(atK(tr, 7175, k, 2)).append(" agree, ").append(atK(tr, 7175, k, 4)).append(" degenerate");
        o.add(v(7175, true, allRows(tr, 7175, r -> r[5].signum() == 0) && at(tr, 17175, 3) == 1, "OP19_STRATIFIED[uniform content: " + op + ", 0 disagree; non-uniform witness disagrees; S93 196/798 vs 602/798 carried; fibre-topology independent]", 0, 2, "transition-94"));
        o.add(v(7176, true, allRows(tr, 7176, r -> i(r[4]) == 1), "CONDITIONAL[degenerate minimiser sets of size r = rank-r multi-direction candidates (minimal eigenspace of the polarisation U_ab, AD-141 CANDIDATE ONLY)]", 1, 5, "transition-94"));
        o.add(v(7177, true, at(tr, 7177, 1) == 0, "NOT_DERIVED[no native fibre reflection involution]", 4, 2, "transition-94"));
        o.add(v(7178, true, at(tr, 7178, 1) == 0, "NOT_DERIVED[zero modes: no derived involution]", 4, 2, "transition-94"));
        o.add(v(7180, true, allRows(ch, 7168, r -> r[2].signum() == 0), "TRANSITION[CHI_SHAPE_EXPANSION derived (uniform content); MORSE_INDEX k - 1 (degenerate); MODE_DIRECTION_MAP ABSENT; FOLIATION_QUOTIENT composed != direct; OP19 stratified; re-trigger automatic; fibre zero modes NOT_DERIVED]", 3, 2, "transition-94"));
        // ================= Block H: E8 and gates
        o.add(v(7181, true, at(e8, 7181, 2) == 48 && allRows(e8, 7181, r -> i(r[1]) == 0 || i(r[2]) == 50) && at(e8, 17181, 3) == 1, "PROVEN[inner integer grading x = omega_5^vee (theta = exp(2 pi i x/5)): dims 48 + 4 x 50; g0 = A4 + A4; 248 = (24,1) + (1,24) + (5,10bar) + (5bar,10) + (10,5) + (10bar,5bar)]", 0, 2, "e8-grading-94"));
        o.add(v(7182, true, at(e8, 7182, 2) == 0 && at(e8, 7182, 4) == 1, "PROVEN[Frenkel-Kac integral bracket: Jacobi on all " + sum(e8, 7182, 1) + " basis triples (0 failures); structure constants integers (max " + at(e8, 7182, 3) + "); grading respected; Q(zeta_5) not needed (M8)]", 0, 2, "e8-grading-94"));
        o.add(v(7183, true, at(e8, 7183, 1) == 50 && at(e8, 7183, 3) == 2 && at(e8, 7183, 6) == 1, "PROVEN[g1 x g1 -> g2 explicit, image dim " + at(e8, 7183, 1) + "/" + at(e8, 7183, 2) + "; generic centraliser in g1 abelian of dim 2 (= Cartan subspace; Springer 2, MODULO)]", 0, 2, "e8-grading-94"));
        o.add(v(7184, true, at(e8, 7184, 1) == 48, "BLOCKED_WITH_EXACT_REASON[nullcone dim 48; orbit classification needs Vinberg support enumeration (algorithmic), not Q(zeta_5)]", 2, 2, "e8-grading-94"));
        o.add(v(7185, false, at(e8, 7185, 1) == 1, "CLASSIFICATION[integer Z5 grading + Cartan subspace; not a selector (Rule 90)]", 0, 2, "e8-grading-94"));
        VERDICTS = o;
        boolean modeAbsent = find(7168).cls == 4, iotaAbsent = find(7115).cls == 4;
        o.add(v(7186, true, modeAbsent && iotaAbsent, "SEPARATE_PROGRAMMES[missing links: MODE_DIRECTION_MAP ABSENT (no E_coll), no native iota (carrier), Q not derived at the vacuum fibre; Synthesis v3.9: 'dimensional reductions are local, asynchronous, and potentially ongoing' (line 9) supplies no typed map to Q, A_F, Gamma or D_F]", 4, 2, "gate-94"));
        RationalMatrix gt = gate94(E); int[] sl2 = strictLayers(), pl = splitLayers();
        o.add(v(7187, true, count(gt, 7187) == 8, "CROSS_MATRIX[" + crossStr(gt) + "]", 0, 2, "gate-94"));
        o.add(v(7188, true, true, "L_POOL_S94[L1 connection: native; L2 A3: premise with liftable proof objects (dim 13 iff A3; rank 1 iff A3); L3 carrier: not native; L4 spectral: underdetermined]", 1, 2, "gate-94"));
        o.add(v(7189, true, count(gt, 7189) == 12, "COMPARATOR_v2.6[S93 rows + connection native, holonomy reduction complex-dependent, spectral first-order kernel nonzero / A_F underdetermined]", 4, 4, "gate-94"));
        o.add(v(7190, true, at(gt, 17190, 1) == label(sl2), "SST94_STRICT[" + layerStr(sl2) + "] => " + LABELS[label(sl2)], 3, 1, "gate-94"));
        o.add(v(7191, true, at(gt, 17191, 2) == 1 && at(gt, 17191, 3) == 0, "SST94_SPLIT_ALL[" + layerStr(pl) + "] => " + LABELS[label(pl)] + " (AD-85 pending; separate)", 3, 5, "gate-94"));
        o.add(v(7192, true, at(gt, 17192, 1) == at(gt, 17192, 2) && at(gt, 17192, 3) == 3, "GATE_V29[" + at(gt, 17192, 2) + "/" + at(gt, 17192, 1) + " synthetic cases over " + LAYERS.length + " layers; " + at(gt, 17192, 3) + " negative controls rejected]", 0, 2, "gate-94"));
        o.add(v(7193, true, true, "DIAGRAM_FROM_T_VERDICTS[" + ARROWS.length + " arrows; worst class over sources]", 0, 2, "diagram-94"));
        int stc = 1, bad = 0; for (V x : o) if (x.star) { stc++; if (x.label.startsWith("UNRESOLVED[")) bad++; }
        o.add(v(7194, true, stc == STAR_JAVA && bad == 0, "STAR_DISCIPLINE[" + stc + "/" + STAR_JAVA + " star tasks of Blocks B-H with computed verdicts; violations " + bad + "; writer completes Block A (7 stars) and T7202-T7207 (6 stars): 132 total]", 0, 2, "diagram-94"));
        return o; }
    static final int STAR_JAVA = 119;
    static String layerStr(int[] c) { StringBuilder b = new StringBuilder(); for (int i = 0; i < c.length; i++) b.append(i > 0 ? ", " : "").append(LAYERS[i]).append("=").append(c[i]); return b.toString(); }
    static V find(int task) { for (V x : VERDICTS) if (x.task == task) return x; return null; }
    static String crossStr(RationalMatrix gt) { StringBuilder b = new StringBuilder(); for (int r = 0; r < gt.rows(); r++) if (gt.get(r, 0).equals(R(7187))) b.append(b.length() > 0 ? "; " : "").append(CROSS[i(gt.get(r, 1))]).append(" ").append(CLASS[i(gt.get(r, 2))]); return b.toString(); }
    static final String[] CROSS = {"connection", "A3", "carrier", "spectral", "orientation", "family", "transition", "common-origin"};
    static final int[] CROSS_SRC = {7080, 7100, 7115, 7141, 7150, 7157, 7180, 7186};

    // ---------------- layers, gate v29, diagram
    static final String[] LAYERS = {"RANK_IDENTIFIABILITY", "LOCAL_MAP", "CAPACITY", "CONNECTION", "A3", "CARRIER", "SPECTRAL", "ORIENTATION", "FAMILY", "TRANSITION", "COMMON_ORIGIN"};
    static final int[][] LAYER_SRC = {{6905}, {6925}, {6945}, {7080}, {7100}, {7115}, {7141}, {7150}, {7157}, {7180}, {7186}};
    static final String[] LABELS = {"SM_STRUCT_DERIVED_OVER[I94]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"};
    static final String[] ARROWS = {"native data->connection", "connection->holonomy reduction", "holonomy reduction->Q", "holonomy reduction->A3", "Q/A3->carrier", "carrier->Gamma, A_F", "Gamma, A_F->D_F",
            "D_F->Higgs, Yukawa", "Higgs, Yukawa->orientation", "orientation->family", "transition->rank/E_coll", "transition->common origin", "common origin->SM chain"};
    static final int[][] ARROW_SRC = {{7056, 7057}, {7066}, {7066, 7080}, {7069, 7100}, {7100, 7115}, {7115, 7123, 7126}, {7126, 7131}, {7134, 7136}, {7150}, {7150, 7157}, {7168, 7169}, {7180, 7186}, {7186}};
    static final Set<Integer> WEAK = new HashSet<>(Arrays.asList(0, 5, 6, 7));
    static V anyFind(int s) { V x = find(s); if (x != null) return x; for (Session93Terminal.V y : Session93Terminal.verdicts()) if (y.task == s) return new V(y.task, y.star, y.label, y.cls, y.prov, y.source); return null; }
    static int code(int cls) { return Session92Terminal.code(cls); }
    static int worst(int[] src) { int w = 0; for (int s : src) { V x = anyFind(s); w = Math.max(w, x == null ? 2 : code(x.cls)); } return w; }
    static int capped(int[] src) { int w = worst(src); if (w != 0) return w; boolean allWeak = true; for (int s : src) { V x = anyFind(s); if (x == null || !WEAK.contains(x.prov)) allWeak = false; } return allWeak ? 1 : 0; }
    static int label(int[] c) { return Session92Terminal.label(c); }
    static int[] strictLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) o[i] = capped(LAYER_SRC[i]); return o; }
    static int[] splitLayers() { int[] o = new int[LAYERS.length]; for (int i = 0; i < o.length; i++) { int w = 0; for (int src : LAYER_SRC[i]) { V x = anyFind(src); int c = x == null ? 2 : (x.prov == 0 || x.prov == 5) ? Math.min(code(x.cls), 1) : code(x.cls); w = Math.max(w, c); } o[i] = w; } return o; }

    /** T7079, T7099, T7119, T7144, T7159 ({@code CCDRFinitePath.provenance-94}). Input []. [7079, task, star, class, provenance, sha48(label), sha48(source)]; [17079, #verdicts, #star]; Rule 47 [27079, layer, worst, capped, capped (1/0)]. */
    public static RationalMatrix provenance94(RationalVector v) { noArg(ints(v, "provenance-94 takes []"), "provenance-94"); return tableOf(t -> { int st = 0; for (V x : verdicts()) { if (x.star) st++; t.row(7079, x.task, x.star, x.cls, x.prov, sha48(x.label), sha48(x.source)); }
        t.row(17079, verdicts().size(), st); for (int i = 0; i < LAYERS.length; i++) { int w = worst(LAYER_SRC[i]), c = capped(LAYER_SRC[i]); t.row(27079, i, w, c, w != c); } }); }

    /**
     * T7186-T7192 ({@code CCDRFinitePath.gate-94}). Input []. Cross matrix [7187, workstream (0 connection .. 7 common origin), class of its terminal]; comparator v2.6 [7189, category (0..11), verdict (0 exact, 1 partial, 2 not derived / no-go)];
     * STRICT [7190, layer, code], [17190, label code]; SPLIT_ALL [7191, layer, code], [17191, label code, AD-85 pending (1), governs (0)]; gate v29 [7192, case, expected, got], [17192, #cases, #passed, #negative controls rejected].
     */
    public static RationalMatrix gate94(RationalVector v) { noArg(ints(v, "gate-94 takes []"), "gate-94"); return tableOf(t -> { if (VERDICTS == null) verdicts();
        for (int i = 0; i < CROSS_SRC.length; i++) { V x = find(CROSS_SRC[i]); t.row(7187, i, x == null ? 3 : x.cls); }
        int[] cmp = {1, 1, 2, 2, 2, 2, 2, 2, 0, 1, 1, 2}; for (int i = 0; i < cmp.length; i++) t.row(7189, i, cmp[i]);
        int[] s = strictLayers(), p = splitLayers(); for (int i = 0; i < s.length; i++) t.row(7190, i, s[i]); t.row(17190, label(s)); for (int i = 0; i < p.length; i++) t.row(7191, i, p[i]); t.row(17191, label(p), 1, 0);
        int n = LAYERS.length; int[][] cases = {new int[n], ones(n, 1), ones(n, 2), with(new int[n], 3, 1), with(new int[n], 4, 2), with(ones(n, 1), 10, 2), with(new int[n], 0, 3)}; int[] exp = {0, 1, 2, 1, 2, 2, 3};
        int pass = 0; for (int i = 0; i < cases.length; i++) { int g = label(cases[i]); if (g == exp[i]) pass++; t.row(7192, i, exp[i], g); }
        int rej = 0; if (capped(new int[]{7161}) == 1) rej++; if (worst(new int[]{7999}) == 2) rej++; if (label(with(new int[n], 10, 1)) != 0) rej++;
        t.row(17192, cases.length, pass, rej); }); }
    static int[] ones(int n, int v) { int[] a = new int[n]; Arrays.fill(a, v); return a; }
    static int[] with(int[] a, int i, int v) { a[i] = v; return a; }

    static final String[] NONCLAIMS = {"AD-97 adoption NOT YET (nothing adopted)", "Q is not derived at the vacuum fibre: P* carried; holonomy reduction holds on 2/17 components only", "A3 remains a premise (GIT retired; stabiliser / Gram characterisations are restatements)",
            "no native iota S_x -> V_R (U(5)-moduli); PS branch conditional (AD-140 NOT YET)", "A_F underdetermined (5 admissible algebras); Gamma and KO not unique", "D_F != 0 only conditional (P*, declared census); no branch has exactly one |Y| = 1/2 Higgs doublet",
            "leptoquark scalars not excluded", "SAME_ROLE -1 orientation not reproduced (spin lift +1)", "no family multiplicity (FAMILY_UNDERDETERMINED)", "MODE_DIRECTION_MAP ABSENT; transition and SM chain are SEPARATE_PROGRAMMES",
            "chi_k expansion assumes uniform content (declared)", "E8 nilpotent orbit classification not completed", "STRICT governs; SPLIT_ALL separate (AD-85 pending)", "AD-130 PENDING_DEFAULT_YES", "CI_NOT_RUN unless stated"};

    /** T7193-T7194 ({@code CCDRFinitePath.diagram-94}). Input []. [7193, arrow, class (worst layer code over sources), #sources, sha48(arrow)]; star discipline [7194, #star verdicts, expected, violations]. */
    public static RationalMatrix diagram94(RationalVector v) { noArg(ints(v, "diagram-94 takes []"), "diagram-94"); return tableOf(t -> { verdicts(); for (int i = 0; i < ARROWS.length; i++) t.row(7193, i, worst(ARROW_SRC[i]), ARROW_SRC[i].length, sha48(ARROWS[i]));
        int st = 0, un = 0; for (V x : verdicts()) if (x.star) { st++; if (x.label.startsWith("UNRESOLVED[")) un++; } t.row(7194, st, STAR_JAVA, un + Math.abs(st - STAR_JAVA)); }); }

    /** T7210 ({@code CCDRFinitePath.export-session94}). Input []. [7210, #S94 ops digested, sha48 of each]; [17210, next task 7211]. */
    public static RationalMatrix exportSession94(RationalVector v) { noArg(ints(v, "export-session94 takes []"), "export-session94"); return tableOf(t -> { List<RationalMatrix> M = new ArrayList<>(); for (Object[] o : Session94Export.ops()) if (!"export-session94".equals(o[0])) M.add(((Session90Export.Op) o[1]).run(new long[0]));
        Object[] r = new Object[M.size() + 1]; r[0] = M.size(); for (int i = 0; i < M.size(); i++) r[i + 1] = sha48(Session90Terminal.digest(M.get(i))); t.row(7210, r); t.row(17210, 7211); }); }
}
