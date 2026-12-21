package mathematics.linear;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.*;

/**
 * Exact finite-dimensional linear family L(lambda) = sum_k lambda^k L_k : V -> W with a finite group Gamma (multiplication table) acting on V and W by exact rational matrices,
 * and an optional inner product on V with its provenance. Supports spectral, kernel, crossing and isotypic operations only; nonlinear branching needs an
 * {@link EquivariantEquationFamily}. Validity (domain predicate): consistent dimensions; rho_V, rho_W homomorphisms (checked on all products g * s with s in a generating set, which
 * proves the homomorphism property by induction on word length); equivariance rho_W(s) L_k = L_k rho_V(s) on generators; a declared inner product is symmetric, positive definite
 * and Gamma-invariant.
 */
public final class EquivariantOperatorFamily implements Serializable {
    private static final long serialVersionUID = 1L;
    public final String name; public final FiniteGroup group; final List<Rational[][]> repV, repW, coeffs; final Rational[][] gram; public final String gramProvenance; public final int dimV, dimW; final int[] gens;
    private final boolean valid; private final String invalidReason;
    public EquivariantOperatorFamily(String name, FiniteGroup group, List<Rational[][]> repV, List<Rational[][]> repW, List<Rational[][]> coeffs, Rational[][] gram, String gramProvenance) {
        this.name = Objects.requireNonNull(name); this.group = Objects.requireNonNull(group); this.repV = copyAll(repV); this.repW = copyAll(repW); this.coeffs = copyAll(coeffs);
        this.gram = gram == null ? null : ExactMatrices.copy(gram); this.gramProvenance = gram == null ? "NONE" : Objects.requireNonNull(gramProvenance);
        if (coeffs.isEmpty()) throw MathFailure.invalid("operator family needs at least one coefficient L_0"); dimW = coeffs.get(0).length; dimV = dimW == 0 ? 0 : coeffs.get(0)[0].length; gens = generators(group);
        String why = check(); valid = why == null; invalidReason = why; }
    static List<Rational[][]> copyAll(List<Rational[][]> l) { List<Rational[][]> o = new ArrayList<>(); for (Rational[][] m : l) o.add(ExactMatrices.copy(m)); return Collections.unmodifiableList(o); }
    /** Greedy generating set (elements added while they enlarge the generated subgroup). */
    static int[] generators(FiniteGroup g) { BitSet h = new BitSet(); h.set(g.identity); List<Integer> o = new ArrayList<>(); BitSet gen = new BitSet(); for (int x = 0; x < g.order; x++) if (!h.get(x)) { gen.set(x); o.add(x); h = g.closure(gen, -1); } return o.stream().mapToInt(Integer::intValue).toArray(); }
    private String check() { int n = group.order; if (repV.size() != n || repW.size() != n) return "one representation matrix per group element required";
        for (int g = 0; g < n; g++) { if (repV.get(g).length != dimV || repV.get(g)[0].length != dimV) return "rho_V dimension"; if (repW.get(g).length != dimW || repW.get(g)[0].length != dimW) return "rho_W dimension"; }
        for (Rational[][] L : coeffs) if (L.length != dimW || (dimW > 0 && L[0].length != dimV)) return "coefficient dimension";
        if (!ExactMatrices.eq(repV.get(group.identity), ExactMatrices.id(dimV)) || !ExactMatrices.eq(repW.get(group.identity), ExactMatrices.id(dimW))) return "identity must act trivially";
        for (int g = 0; g < n; g++) for (int s : gens) { int gs = group.mul(g, s); if (!ExactMatrices.eq(ExactMatrices.mul(repV.get(g), repV.get(s)), repV.get(gs))) return "rho_V is not a homomorphism"; if (!ExactMatrices.eq(ExactMatrices.mul(repW.get(g), repW.get(s)), repW.get(gs))) return "rho_W is not a homomorphism"; }
        for (int s : gens) for (Rational[][] L : coeffs) if (!ExactMatrices.eq(ExactMatrices.mul(repW.get(s), L), ExactMatrices.mul(L, repV.get(s)))) return "NOT_EQUIVARIANT: rho_W(g) L != L rho_V(g)";
        if (gram != null) { if (gram.length != dimV || !ExactMatrices.positiveDefinite(gram)) return "inner product must be symmetric positive definite"; for (int s : gens) { Rational[][] r = repV.get(s); if (!ExactMatrices.eq(ExactMatrices.mul(ExactMatrices.mul(ExactMatrices.tr(r), gram), r), gram)) return "inner product not Gamma-invariant"; } }
        return null; }
    public static boolean isValid(EquivariantOperatorFamily f) { return f != null && f.valid; }
    public String invalidReason() { return invalidReason; }
    /** Strict constructor for builders: fails with the typed reason. */
    public static EquivariantOperatorFamily require(EquivariantOperatorFamily f) { if (!f.valid) throw MathFailure.invalid(f.invalidReason); return f; }
    public Rational[][] at(Rational lambda) { Rational[][] o = ExactMatrices.zero(dimW, dimV); Rational p = Rational.ONE; for (Rational[][] L : coeffs) { o = ExactMatrices.add(o, ExactMatrices.scale(p, L)); p = p.multiply(lambda); } return o; }
    public Rational[][] derivativeAt(Rational lambda) { Rational[][] o = ExactMatrices.zero(dimW, dimV); for (int k = 1; k < coeffs.size(); k++) o = ExactMatrices.add(o, ExactMatrices.scale(Rational.of(k).multiply(lambda.pow(k - 1)), coeffs.get(k))); return o; }
    public Rational[][] coefficient(int k) { return ExactMatrices.copy(coeffs.get(k)); }
    public int degree() { return coeffs.size() - 1; }
    public Rational[][] rhoV(int g) { return ExactMatrices.copy(repV.get(g)); }
    public Rational[][] rhoW(int g) { return ExactMatrices.copy(repW.get(g)); }
    public Rational[][] gram() { return gram == null ? null : ExactMatrices.copy(gram); }
    public boolean endomorphism() { return dimV == dimW && repV.equals(repW) || (dimV == dimW && sameReps()); }
    private boolean sameReps() { for (int g = 0; g < group.order; g++) if (!ExactMatrices.eq(repV.get(g), repW.get(g))) return false; return true; }
    /** Self-adjoint with respect to the declared inner product at lambda: G L = L^T G (requires an inner product; never assumed). */
    public boolean selfAdjointAt(Rational lambda) { if (gram == null || !endomorphism()) return false; Rational[][] L = at(lambda); return ExactMatrices.eq(ExactMatrices.mul(gram, L), ExactMatrices.mul(ExactMatrices.tr(L), gram)); }
    /** Permutation family: Gamma a permutation group of degree dim V acting by permutation matrices on V = W. */
    public static EquivariantOperatorFamily permutation(String name, FiniteGroup g, List<Rational[][]> coeffs, Rational[][] gram, String gramProvenance) { List<Rational[][]> r = new ArrayList<>(); for (int x = 0; x < g.order; x++) r.add(g.permutationMatrix(x)); return new EquivariantOperatorFamily(name, g, r, r, coeffs, gram, gramProvenance); }
    /** Trivial group acting trivially. */
    public static EquivariantOperatorFamily trivial(String name, List<Rational[][]> coeffs, Rational[][] gram, String gramProvenance) { FiniteGroup g = FiniteGroup.ofPermutations(1, Collections.emptyList(), 1); int n = coeffs.get(0)[0].length, m = coeffs.get(0).length;
        return new EquivariantOperatorFamily(name, g, Collections.singletonList(ExactMatrices.id(n)), Collections.singletonList(ExactMatrices.id(m)), coeffs, gram, gramProvenance); }
    public String hash() { StringBuilder b = new StringBuilder(name).append('|').append(group.tableHash()); for (Rational[][] L : coeffs) b.append('|').append(Arrays.deepToString(L)); for (Rational[][] r : repV) b.append('|').append(Arrays.deepToString(r)); return sha(b.toString()); }
    static String sha(String s) { try { byte[] d = java.security.MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)); StringBuilder o = new StringBuilder(); for (byte x : d) o.append(String.format("%02x", x)); return o.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }
}
