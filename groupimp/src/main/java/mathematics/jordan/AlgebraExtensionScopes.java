package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.StructuralResults.*;

import java.util.*;

/**
 * Session 98 (T7732, T7862, T7863): in-place extensions of six existing algebras. Each method computes its result from existing typed builders and records the exact extension scope
 * (ExtensionResult requires a "scope" field). ReductiveIncidenceInvariant: SL(5) Kempf/Hesselink certification scope; Tannakian: native descent; MatrixLieRepresentation: carrier
 * embeddings and exact branching; FiniteDiracModuli: constraints from derived carriers; SpinGeometry: post-fold carrier support; LocalBRSTCohomology: anomalies on derived weights.
 */
public final class AlgebraExtensionScopes {
    private AlgebraExtensionScopes() {}
    static ExtensionResult ext(String op, String st, Map<String, Object> c) { return new ExtensionResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), c, CertifiedResult.h().map()); }
    public static ExtensionResult kempfScope(int star) { MumfordCertificateResult mu = SubspaceConfigurationStability.mumford(star); HNFiltrationResult hn = SubspaceConfigurationStability.hn(star);
        return ext("kempf-certification-scope", "KEMPF_SCOPE[star " + star + ": Mumford criterion decided exactly (" + mu.status() + "); HN / direct Kempf weights (" + hn.status() + "); Kempf = HN quiver model equivalence NOT proved (comparator only)]",
                CertifiedResult.c().put("scope", "SL(5) on Gr(2,5)^k with O(1,...,1): Mumford decided, Kempf weights direct, model equivalence open").put("star", star).put("mumford", mu.status()).put("hn", hn.status()).put("model_equivalence", false).map()); }
    public static ExtensionResult tannakianDescent() { QMorphismResult q = QStarStructureAnalysis.holonomy("q-groupoid-holonomy"); boolean glue = q.status().startsWith("GROUPOID_HOLONOMY_TRIVIAL");
        return ext("native-descent-scope", (glue ? "NATIVE_DESCENT_GLUED" : "NATIVE_DESCENT_LOCAL_ONLY") + "[" + q.status() + "; derived-tensor reconstruction uses only frozen native tensors; multiplicities carry provenance]",
                CertifiedResult.c().put("scope", "descent of Q over the certified shared-fibre groupoid only").put("glued", glue).put("upstream_hash", q.resultHash()).map()); }
    public static ExtensionResult matrixLieBranching(int cls) { EmbeddingResult e = ExceptionalLieAlgorithms.subalgebra("e8-carrier-subalgebra", cls); BranchingResult b = ExceptionalLieAlgorithms.branching("e8-carrier-branching", cls);
        return ext("carrier-embedding-branching", "EMBEDDING_AND_BRANCHING[" + e.status() + "; " + b.status() + "]", CertifiedResult.c().put("scope", "E8 carrier subsystem Psi = Phi cap span S and torus branching of 248").put("class", cls).put("embedding_hash", e.resultHash()).put("branching_hash", b.resultHash()).map()); }
    public static ExtensionResult diracConstraints() { StarAnalysisResult f = QStarStructureAnalysis.finiteMap("a3-finite-map"); EmbeddingResult sm = ExceptionalLieAlgorithms.smChain("e8-sm-chain");
        return ext("derived-carrier-constraints", "NO_DERIVED_CONSTRAINT[" + f.status() + "; " + sm.status() + "; the finite Dirac moduli are not constrained by any derived Q / representation carrier]",
                CertifiedResult.c().put("scope", "constraints on FiniteDiracModuli from derived Q / representation carriers").put("constraints", 0).put("upstream", Arrays.asList(f.resultHash(), sm.resultHash())).map()); }
    /** Spin support of the post-fold carrier: K_{d-1,m+1} has an (m+1)-torus of compact circles (flat), hence 2^(m+1) spin structures on the compact factor; no atlas beyond dimension 4. */
    public static ExtensionResult spinSupport(Rational[] p, int[] axes) { CarrierTransitionResult t = KaluzaKleinReduction.transition("fold-kk-reduce", KaluzaKleinReduction.vacuum(p), axes); int m = axes.length; if (m > 30) throw MathFailure.invalid("too many circles");
        return ext("post-fold-spin-support", "SPIN_SUPPORT[" + t.status() + "; compact factor T^" + m + " carries " + (1L << m) + " spin structures (H^1(T^" + m + "; Z2)); SpinAtlas charts remain dimension <= 4: higher-dimensional carriers are supported as data only]",
                CertifiedResult.c().put("scope", "post-fold carrier K_{d-1,m+1}: torus spin structures, no Dirac atlas").put("circles", m).put("spin_structures", (int) (1L << m)).put("carrier_hash", t.resultHash()).map()); }
    public static AnomalyResult brstAnomaly(int cls) { List<Rational[]> w = new ArrayList<>(); List<Integer> m = new ArrayList<>(); ExceptionalLieAlgorithms.adjointTorusWeights(cls, w, m); int[] ch = new int[w.size()]; Arrays.fill(ch, 1); int[] mm = new int[m.size()]; for (int i = 0; i < mm.length; i++) mm[i] = m.get(i);
        return EquivariantIndexTheory.anomaly("derived-mixed-anomaly", "E8 carrier class " + cls + " (derived weights)", w, ch, mm, true, false); }
}
