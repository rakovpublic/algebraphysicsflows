package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.EquivariantBifurcationTheory;
import mathematics.linear.EquivariantOperatorFamily;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.topology.StructuralResults.*;

import java.util.*;

/**
 * Concrete builder of EquivariantIndexAlgebra (Session 98, section 3.10, T7858-T7870). Exact chiral kernels and index of D+ = d on a declared finite spectral geometry; equivariant
 * characters only for a certified action with lift and operator equivariance; Lefschetz localisation only at actual fixed cells; the free-action regular-representation theorem; eta and the
 * APS-type boundary correction of a finite self-adjoint boundary operator; spectral-flow index via the bifurcation algebra; the CCDR fold applications (action / boundary / family) with
 * their NOT_DEFINED terminals; anomaly traces on derived torus weights only.
 */
public final class EquivariantIndexTheory {
    private EquivariantIndexTheory() {}
    static final Rational ZERO = Rational.ZERO;

    static Rational[][] block(Rational[][] D, int r0, int r1, int c0, int c1) { Rational[][] o = new Rational[r1 - r0][c1 - c0]; for (int i = r0; i < r1; i++) for (int j = c0; j < c1; j++) o[i - r0][j - c0] = D[i][j]; return o; }
    /** d : C^0 -> C^1 (the D+ block). */
    static Rational[][] dPlus(IndexProblem p) { Rational[][] D = p.dirac(); int nv = p.vertices, N = D.length; return block(D, nv, N, 0, nv); }
    /** trace of U restricted to the U-invariant subspace spanned by the columns of K (exact solve U K = K M). */
    static Rational traceOn(Rational[][] U, List<Rational[]> K) { if (K.isEmpty()) return ZERO; int n = U.length, k = K.size(); Rational[][] Km = new Rational[n][k]; for (int i = 0; i < n; i++) for (int j = 0; j < k; j++) Km[i][j] = K.get(j)[i]; Rational t = ZERO;
        for (int j = 0; j < k; j++) { Rational[] col = ExactMatrices.apply(U, K.get(j)); Rational[] m = ExactMatrices.solve(Km, col); if (m == null) throw MathFailure.invalid("kernel not invariant"); t = t.add(m[j]); } return t; }
    static List<Rational[]> pad(List<Rational[]> v, int off, int N) { List<Rational[]> o = new ArrayList<>(); for (Rational[] x : v) { Rational[] y = new Rational[N]; Arrays.fill(y, ZERO); for (int i = 0; i < x.length; i++) y[off + i] = x[i]; o.add(y); } return o; }

    public static IndexResult diracIndex(String op, IndexProblem p) { req(p); Rational[][] d = dPlus(p); int nv = p.vertices, ne = p.edgeCount(); List<Rational[]> k0 = ExactMatrices.nullspace(d, nv), k1 = ExactMatrices.nullspace(ExactMatrices.tr(d), ne); int idx = k0.size() - k1.size();
        String st = "DIRAC_INDEX[" + p.name + ": dim ker D+ = " + k0.size() + ", dim ker D- = " + k1.size() + ", index " + idx + " = Euler characteristic V - E = " + (nv - ne) + " (combinatorial Gauss-Bonnet cross-check)]";
        return new IndexResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("geometry", p.name).put("geometry_provenance", p.provenance).put("kernel_even", k0.size()).put("kernel_odd", k1.size()).put("index", idx).put("euler_characteristic", nv - ne).put("cross_check", idx == nv - ne).map(),
                CertifiedResult.h().put("D symmetric and odd", true).map()); }

    /** Equivariant index: characters chi(g) = tr(g | ker D+) - tr(g | ker D-) only for a certified action + lift + equivariance. */
    public static IndexResult equivariantIndex(String op, IndexProblem p) { req(p); if (p.group == null) return notDefined(op, p, "no group action declared on the geometry");
        if (!p.actionOnGeometry) return notDefined(op, p, "the declared group does not act on the cells"); if (!p.liftCertified) return notDefined(op, p, "declared lift is not the cochain lift of the geometry action"); if (!p.operatorEquivariant) return notDefined(op, p, "operator not equivariant");
        Rational[][] d = dPlus(p); int nv = p.vertices, ne = p.edgeCount(), N = nv + ne; List<Rational[]> k0 = pad(ExactMatrices.nullspace(d, nv), 0, N), k1 = pad(ExactMatrices.nullspace(ExactMatrices.tr(d), ne), nv, N); int G = p.group.order;
        int[] chi = new int[G]; boolean offZero = true, localisation = true; int[] lef = new int[G]; for (int g = 0; g < G; g++) { Rational c = traceOn(p.lift(g), k0).subtract(traceOn(p.lift(g), k1)); if (!c.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("non-integral character"); chi[g] = c.numerator().intValueExact();
            lef[g] = p.fixedVertices(g) - p.fixedEdgesSigned(g); if (lef[g] != chi[g]) localisation = false; if (g != p.group.identity && chi[g] != 0) offZero = false; }
        int idx = chi[p.group.identity]; boolean regular = p.freeAction && offZero && idx % G == 0;
        String st = regular ? "EQUIVARIANT_INDEX_REGULAR_REPRESENTATION[" + p.name + ": |Gamma| = " + G + ", ordinary index " + idx + ", virtual index = " + (idx / G) + " x Reg; characters vanish off identity (free action, no fixed cells); this does not imply zero ordinary index or absent chirality]"
                : "EQUIVARIANT_INDEX[" + p.name + ": characters " + Arrays.toString(chi) + "; Lefschetz localisation at actual fixed cells " + (localisation ? "verified" : "FAILS") + "; action " + (p.freeAction ? "free" : "with fixed cells") + "]";
        return new IndexResult(op, DerivationProvenance.NATIVE, st, Collections.singletonList(p.freeAction ? "free-action theorem: chi(g) = Lefschetz number = 0 for g != e (no fixed cells)" : "Lefschetz fixed-point formula on cells"), Collections.emptyList(),
                CertifiedResult.c().put("geometry", p.name).put("action_source", p.actionSource).put("group_order", G).put("characters", chi).put("lefschetz", lef).put("localisation_verified", localisation).put("free_action", p.freeAction).put("lift_certified", p.liftCertified).put("operator_equivariant", p.operatorEquivariant)
                        .put("ordinary_index", idx).put("regular_coefficient", regular ? idx / G : 0).put("ordinary_index_zero_implied", false).put("chirality_absence_implied", false).map(), CertifiedResult.h().put("free-action theorem hypotheses", regular).map()); }
    static IndexResult notDefined(String op, IndexProblem p, String why) { return new IndexResult(op, DerivationProvenance.NATIVE, "INDEX_ACTION_NOT_DEFINED[" + p.name + ": " + why + "]", Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("geometry", p.name).put("free_action", false).put("lift_certified", p.liftCertified).put("operator_equivariant", p.operatorEquivariant).map(), CertifiedResult.h().map()); }

    /** eta(A) = #positive - #negative eigenvalues of a symmetric finite boundary operator, h = dim ker A, APS-type correction -(eta + h)/2; on a graph with declared boundary only. */
    public static IndexResult etaBoundary(String op, IndexProblem p, Rational[][] boundaryOperator) { req(p); if (p.boundaryVertices().isEmpty()) return new IndexResult(op, DerivationProvenance.NATIVE, "BOUNDARY_INDEX_NOT_DEFINED[" + p.name + ": no boundary declared by the geometry source]", Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("geometry", p.name).map(), CertifiedResult.h().map());
        if (boundaryOperator == null || !ExactMatrices.symmetric(boundaryOperator) || boundaryOperator.length != p.boundaryVertices().size()) throw MathFailure.invalid("boundary operator must be symmetric on the declared boundary");
        int[] in = ExactMatrices.inertia(boundaryOperator); int eta = in[0] - in[1], h = in[2]; Rational corr = Rational.of(-(eta + h), 2); IndexResult bulk = diracIndex(op, p);
        String st = "ETA_BOUNDARY[" + p.name + ": eta = " + eta + " (signature, exact), h = " + h + ", correction -(eta + h)/2 = " + corr + "; bulk index " + bulk.certificate().get("index") + "]";
        return new IndexResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("geometry", p.name).put("eta", eta).put("h", h).put("correction", corr.toString()).put("eta_enclosure", new int[]{eta, eta}).put("bulk_index", bulk.certificate().get("index")).map(), CertifiedResult.h().put("finite exact spectrum", true).map()); }

    /** Index change along a native symmetric family via the bifurcation algebra's spectral flow. */
    public static IndexResult spectralFlowIndex(String op, EquivariantOperatorFamily f, Rational a, Rational b) { SpectralFlowResult sf = EquivariantBifurcationTheory.spectralFlow(op, f, a, b); Object flow = sf.certificate().get("spectral_flow");
        return new IndexResult(op, DerivationProvenance.NATIVE, "SPECTRAL_FLOW_INDEX[" + f.name + " on [" + a + ", " + b + "]: spectral flow " + flow + " (" + sf.status() + ")]", Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("family", f.name).put("spectral_flow", flow).put("upstream", sf.status()).map(), CertifiedResult.h().map()); }

    // ------------------------------------------------------------------------------------------------ CCDR fold applications (T7866-T7868)
    public static IndexResult foldFreeQuotient(String op) { return new IndexResult(op, DerivationProvenance.NATIVE, "INDEX_ACTION_NOT_DEFINED[fold: S96/S97 supply a fixed-point-free fold description and a Z2 orientation datum, but no finite group action on the fold geometry, no spinor-bundle lift and no equivariant Dirac operator; the free-action theorem is not applied]",
            Collections.emptyList(), Collections.singletonList("Q98-1403"), CertifiedResult.c().put("native_action", false).put("free_action", false).put("lift_certified", false).put("operator_equivariant", false).put("orientation_label_is_action", false).map(), CertifiedResult.h().put("no action inferred from a Z2 label", true).map()); }
    public static IndexResult foldBoundary(String op) { return new IndexResult(op, DerivationProvenance.NATIVE, "BOUNDARY_INDEX_NOT_DEFINED[dV: the source supplies no compact manifold-with-boundary with an elliptic operator and an admissible boundary condition; no APS condition, orbifold or fixed point inserted (AD-179 NO)]",
            Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("boundary_manifold", false).put("boundary_condition", false).put("inserted_orbifold", false).map(), CertifiedResult.h().map()); }
    public static IndexResult foldFamily(String op, String carrierStatus) { return new IndexResult(op, DerivationProvenance.NATIVE, "INDEX_FAMILY_NOT_DEFINED[K_{d,0} -> K_{d-1,1}: the carrier map exists (" + carrierStatus + ") but no Dirac family on the transition and no spinor-bundle identification across it are defined]",
            Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("carrier_transition", carrierStatus).put("dirac_family", false).put("bundle_identification", false).map(), CertifiedResult.h().map()); }

    // ------------------------------------------------------------------------------------------------ anomalies on derived representations (T7869)
    /** weights: torus weights (rows, rational) with chirality +1/-1 and multiplicity; derived = produced by a registered derivation (else COMPARATOR). */
    public static AnomalyResult anomaly(String op, String source, List<Rational[]> weights, int[] chirality, int[] mult, boolean derived, boolean chiralityDerived) { int n = weights.size(); if (n == 0 || chirality.length != n || mult.length != n) throw MathFailure.invalid("weights, chirality, multiplicity of equal length"); int r = weights.get(0).length;
        Rational[] lin = new Rational[r]; Arrays.fill(lin, ZERO); Map<String, Rational> cubic = new TreeMap<>(); for (int w = 0; w < n; w++) { Rational s = Rational.of((long) chirality[w] * mult[w]); Rational[] q = weights.get(w); for (int a = 0; a < r; a++) lin[a] = lin[a].add(s.multiply(q[a]));
            for (int a = 0; a < r; a++) for (int b = a; b < r; b++) for (int c = b; c < r; c++) cubic.merge(a + "," + b + "," + c, s.multiply(q[a]).multiply(q[b]).multiply(q[c]), Rational::add); }
        boolean allZero = true; for (Rational x : lin) if (x.signum() != 0) allZero = false; int nonzeroCubic = 0; for (Rational x : cubic.values()) if (x.signum() != 0) nonzeroCubic++; if (nonzeroCubic > 0) allZero = false;
        String head = !derived ? "COMPARATOR_ANOMALY" : !chiralityDerived ? "ANOMALY_TRACES_VECTOR_LIKE" : allZero ? "ANOMALY_FREE_DERIVED" : "ANOMALY_DERIVED_NONZERO";
        String st = head + "[" + source + ": " + n + " weights of a rank-" + r + " torus; mixed-gravitational traces " + Arrays.toString(lin) + ", nonzero cubic traces " + nonzeroCubic + "/" + cubic.size() + (chiralityDerived ? "" : "; CHIRALITY_NOT_DERIVED: chirality assignment not derived, traces evaluated with the declared assignment") + "]";
        return new AnomalyResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("source", source).put("derived_representation", derived).put("chirality_derived", chiralityDerived).put("weights", n).put("torus_rank", r).put("nonzero_cubic", nonzeroCubic).put("all_traces_zero", allZero).put("comparator", !derived).map(), CertifiedResult.h().put("traces on derived weights only", derived).map()); }
    static void req(IndexProblem p) { if (!IndexProblem.isValid(p)) throw MathFailure.invalid(p == null ? "null index problem" : p.invalidReason()); }
}
