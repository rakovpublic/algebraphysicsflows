package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session71Lie.*;

/**
 * Session 71 Blocks B, C and the G2/F4 part of H (T3146-T3190): the structural Standard-Model chain on the bi-Cayley pair W (N = 16) and on
 * the Albert pair (27), computed natively. No Standard-Model comparator is read here: every row is an exact computation over Q or Q(i)
 * whose interpretation (status label, comparison with the external comparator) is made only by the STRUCT gate evaluator.
 * <ul>
 * <li>Vector stabilisers versus projective (line) stabilisers versus the S69 trace-conditioned subalgebras g', g'' (determinant phase).</li>
 * <li>Root identification inside the S70 D5 Cartan, complex parabolics and nilradicals, Albert isotropy and Michel isolation certificates.</li>
 * <li>Real forms (trace-form inertia), the cubic norm at a rank-one idempotent, the native quartic on W.</li>
 * <li>Antilinear g''-intertwiners on the Peirce-0 Higgs-type carrier A0 (real structure), colour singlets, Higgs stabiliser, B-L, T3R,
 * Goldstone counts and Majorana-type invariants.</li>
 * </ul>
 */
public final class Session71StructuralChain {
    private Session71StructuralChain() {}
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }
    static final int N = 16;

    /** The native subalgebras of k = inn(W) attached to the selected tripotents e1, e2. */
    static final class Chain {
        final BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get();
        final List<RationalComplex[][]> k = c.k, so10, V1, L1, G1, V2, L2, L2t, G2, Sub6, Sub6t;
        Chain() {
            so10 = traceless(k);
            V1 = vectorStabiliser(k, c.e1); L1 = lineStabiliser(k, c.e1); G1 = c.gPrime;
            V2 = vectorStabiliser(V1, c.e2); L2 = lineStabiliser(L1, c.e2); L2t = traceless(L2); G2 = c.gDoublePrime;
            List<int[]> sec = c.sectors(); int six = -1; for (int s = 0; s < sec.size(); s++) if (sec.get(s)[2] == 6) six = s;
            List<RationalComplex[]> S6 = c.sectorBasis(sec.get(six)[0], sec.get(six)[1]);
            Sub6 = subspaceStabiliser(L1, S6); Sub6t = traceless(Sub6);
        }
    }
    private static volatile Chain chain;
    static Chain chain() { Chain x = chain; if (x == null) { synchronized (Session71StructuralChain.class) { if (chain == null) chain = new Chain(); x = chain; } } return x; }

    /** Primitive integer charges (eigenvalues/i) of a central element on the W sectors, normalised to a positive first nonzero entry. */
    static int[] sectorCharges(BiCayleyStandardModelChain c, RationalComplex[][] z) {
        List<int[]> sec = c.sectors(); Rational[] q = new Rational[sec.size()];
        for (int s = 0; s < sec.size(); s++) { RationalComplex l = c.scalarOn(z, sec.get(s)[0], sec.get(s)[1]); if (l.real.signum() != 0) throw MathFailure.undefined("Non-imaginary charge"); q[s] = l.imaginary; }
        int ref = 0; while (ref < q.length && q[ref].signum() == 0) ref++; if (ref == q.length) return new int[q.length];
        return BiCayleyStandardModelChain.primitive(q, ref);
    }
    /** Element of the centre of the span (centre must be one-dimensional). */
    static RationalComplex[][] centreElement(List<RationalComplex[][]> basis) { Alg a = new Alg(basis); List<Rational[]> z = a.centre(); if (z.size() != 1) throw MathFailure.undefined("Centre is " + z.size() + "-dimensional"); return a.elem(z.get(0)); }

    // ------------------------------------------------------------------ roots inside the S70 Cartan
    /** [#roots of k whose root vectors lie in span_C(sub), real dim of (span h cap span sub)] and the root list. */
    static List<Rational[]> rootsIn(List<RationalComplex[][]> sub) {
        Session70ExceptionalAlgebra.Cartan ca = Session70ExceptionalAlgebra.cartan(); List<RationalComplex[][]> subw = new ArrayList<>();
        for (RationalComplex[][] x : sub) subw.add(Qi.mul(ca.Pinv, Qi.mul(x, ca.P)));
        int base = complexRankOps(subw); List<Rational[]> out = new ArrayList<>();
        for (Rational[] al : ca.roots) { RationalComplex[][] E = null;
            for (RationalComplex[][] x : ca.kw) { RationalComplex[][] m = Qi.zero(N, N); boolean nz = false; for (int p = 0; p < N; p++) for (int q = 0; q < N; q++) if (p != q && Arrays.equals(Session70ExceptionalAlgebra.sub(ca.w[p], ca.w[q]), al) && !Qi.isZero(x[p][q])) { m[p][q] = x[p][q]; nz = true; } if (nz) { E = m; break; } }
            if (E == null) throw MathFailure.undefined("Root vector not found");
            List<RationalComplex[][]> t = new ArrayList<>(subw); t.add(E); if (complexRankOps(t) == base) out.add(al); }
        return out;
    }
    static int cartanInside(List<RationalComplex[][]> sub) { Session70ExceptionalAlgebra.Cartan ca = Session70ExceptionalAlgebra.cartan(); List<RationalComplex[][]> h = new ArrayList<>(); for (RationalComplex[][] x : ca.h) h.add(Qi.mul(ca.P, Qi.mul(x, ca.Pinv))); return intersectionDim(h, sub); }
    /** Root subsystem type: [#simple, #components, flag(all components simply laced chains = type A), sizes of the two largest components]. */
    static int[] subsystemType(List<Rational[]> rs) {
        Session70ExceptionalAlgebra.Cartan ca = Session70ExceptionalAlgebra.cartan(); Set<String> pos = new HashSet<>(); List<Rational[]> p = new ArrayList<>();
        for (Rational[] a : rs) if (Session70ExceptionalAlgebra.dot(ca.functional, a).signum() > 0) { p.add(a); pos.add(Session70ExceptionalAlgebra.key(a)); }
        List<Rational[]> simple = new ArrayList<>(); for (Rational[] a : p) { boolean dec = false; for (Rational[] b : p) if (pos.contains(Session70ExceptionalAlgebra.key(Session70ExceptionalAlgebra.sub(a, b)))) { dec = true; break; } if (!dec) simple.add(a); }
        int l = simple.size(); int[][] cm = new int[l][l]; for (int i = 0; i < l; i++) for (int j = 0; j < l; j++) cm[i][j] = Session69Certificates.integer(ca.ip(simple.get(i), simple.get(j)).multiply(Rational.of(2)).divide(ca.ip(simple.get(j), simple.get(j))), "Cartan integer");
        int[] comp = new int[l]; Arrays.fill(comp, -1); int nc = 0; List<Integer> sizes = new ArrayList<>(); boolean typeA = true;
        for (int s = 0; s < l; s++) if (comp[s] < 0) { Deque<Integer> st = new ArrayDeque<>(); st.push(s); comp[s] = nc; int sz = 0, edges = 0;
            while (!st.isEmpty()) { int u = st.pop(); sz++; int deg = 0; for (int v = 0; v < l; v++) if (v != u && cm[u][v] != 0) { deg++; edges++; if (cm[u][v] != -1 || cm[v][u] != -1) typeA = false; if (comp[v] < 0) { comp[v] = nc; st.push(v); } } if (deg > 2) typeA = false; }
            if (edges / 2 != sz - 1) typeA = false; sizes.add(sz); nc++; }
        sizes.sort(Collections.reverseOrder()); while (sizes.size() < 2) sizes.add(0);
        return new int[]{l, nc, typeA ? 1 : 0, sizes.get(0), sizes.get(1)};
    }

    /** Complex parabolic data in the complexification of the span: [dim_C line stabiliser, dim_C vector stabiliser, dim_C nilradical, flag(nilradical nilpotent)]. */
    static int[] parabolic(List<RationalComplex[][]> K, RationalComplex[] x) {
        int n = x.length, d = K.size(); int p0 = 0; while (Qi.isZero(x[p0])) p0++;
        List<RationalComplex[]> rowsL = new ArrayList<>(), rowsV = new ArrayList<>();
        List<RationalComplex[]> kx = new ArrayList<>(); for (RationalComplex[][] a : K) kx.add(Qi.apply(a, x));
        for (int i = 0; i < n; i++) { RationalComplex[] rv = new RationalComplex[d], rl = new RationalComplex[d]; for (int m = 0; m < d; m++) { rv[m] = kx.get(m)[i]; rl[m] = kx.get(m)[i].multiply(x[p0]).subtract(kx.get(m)[p0].multiply(x[i])); } rowsV.add(rv); rowsL.add(rl); }
        List<RationalComplex[]> L = Qi.kernel(rowsL.toArray(new RationalComplex[0][])), V = Qi.kernel(rowsV.toArray(new RationalComplex[0][]));
        List<RationalComplex[][]> Lm = new ArrayList<>(); for (RationalComplex[] z : L) Lm.add(ccombo(K, z));
        RationalComplex[][] tr = Qi.zero(Lm.size(), Lm.size()); for (int a = 0; a < Lm.size(); a++) for (int b = 0; b < Lm.size(); b++) tr[a][b] = Qi.trace(Qi.mul(Lm.get(a), Lm.get(b)));
        List<RationalComplex[]> nil = Qi.kernel(tr); boolean nilp = true; for (RationalComplex[] z : nil) nilp &= nilpotent(ccombo(Lm, z));
        return new int[]{L.size(), V.size(), nil.size(), nilp ? 1 : 0};
    }
    static RationalComplex[][] ccombo(List<RationalComplex[][]> basis, RationalComplex[] z) { RationalComplex[][] s = Qi.zero(basis.get(0).length, basis.get(0).length); for (int m = 0; m < z.length; m++) if (!Qi.isZero(z[m])) s = Qi.add(s, Qi.scale(basis.get(m), z[m])); return s; }

    /**
     * T3146-T3152 ({@code ejp-stabiliser-chain-71}). Input [0]. Rows (first entry = task):
     * <pre>
     * 3146: [dim k, dim so(10) = traceless k, dim V1 (vector stabiliser of e1), dim L1 (line stabiliser), dim G1 = S69 g', flag(G1 = L1 cap so(10)), dim(V1 cap G1), flag(V1 = G1)]
     * 3147: [derived dim V1, derived dim G1, flag(same derived algebra), centre dim V1, centre dim G1, generic rank V1, generic rank G1]
     * 3148: [dim V2 (vector stabiliser of e1, e2), dim L2 (line stabiliser of both), dim L2 cap so(10), dim G2 = S69 g'', dim(V2 cap G2), flag(V2 = G2), derived dims V2, G2, flag(same derived), dim Sub6 (stabiliser of the 6-dim colinear sector in L1), dim Sub6 cap so(10)]
     * 3149: per W sector: [i, j, complex dim, primitive charge of the centre of G2 (S69 hypercharge), primitive charge of the centre of V2, primitive charge of the k-centre]
     * 3150: [flag(centre(G2) in centre(L2 cap so(10))), dim centre(L2 cap so(10)), flag(centre(V2) proportional to centre(G2)), #real trace conditions cutting L2 to G2 = dim L2 - dim G2, flag(G2 = L2 cap so(10) cap {tr P_1/2(e1) A = 0})]
     * 3151: [#roots of k, dim(h cap G1), #roots in G1, dim(h cap V1), #roots in V1, flag(same root set), type of G1 roots (#simple, #components, A-flag, largest, second)]
     * 3152: [dim(h cap G2), #roots in G2, dim(h cap V2), #roots in V2, flag(same root set), type of G2 roots (#simple, #components, A-flag, largest, second)]
     * 3153: [complex parabolic of e1 in k_C: dim line stabiliser, dim vector stabiliser, dim nilradical, nilpotent flag, Levi dim = line - nil]
     * </pre>
     */
    public static RationalMatrix stabiliserChain(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("chain", () -> {
            Chain h = chain(); BiCayleyStandardModelChain c = h.c; Session69Certificates.Table t = new Session69Certificates.Table();
            List<RationalComplex[][]> L1t = traceless(h.L1);
            t.row(3146, h.k.size(), h.so10.size(), h.V1.size(), h.L1.size(), h.G1.size(), sameSpan(h.G1, L1t), intersectionDim(h.V1, h.G1), sameSpan(h.V1, h.G1));
            Alg aV1 = new Alg(h.V1), aG1 = new Alg(h.G1); List<RationalComplex[][]> dV1 = aV1.elems(aV1.derived()), dG1 = aG1.elems(aG1.derived());
            t.row(3147, dV1.size(), dG1.size(), sameSpan(dV1, dG1), aV1.centre().size(), aG1.centre().size(), aV1.genericRank(), aG1.genericRank());
            Alg aV2 = new Alg(h.V2), aG2 = new Alg(h.G2); List<RationalComplex[][]> dV2 = aV2.elems(aV2.derived()), dG2 = aG2.elems(aG2.derived());
            t.row(3148, h.V2.size(), h.L2.size(), h.L2t.size(), h.G2.size(), intersectionDim(h.V2, h.G2), sameSpan(h.V2, h.G2), dV2.size(), dG2.size(), sameSpan(dV2, dG2), h.Sub6.size(), h.Sub6t.size());
            RationalComplex[][] zG2 = centreElement(h.G2), zV2 = centreElement(h.V2), zk = centreElement(h.k);
            int[] qG = sectorCharges(c, zG2), qV = sectorCharges(c, zV2), qk = sectorCharges(c, zk); List<int[]> sec = c.sectors();
            for (int s = 0; s < sec.size(); s++) t.row(3149, sec.get(s)[0], sec.get(s)[1], sec.get(s)[2], qG[s], qV[s], qk[s]);
            Alg aL2t = new Alg(h.L2t); List<RationalComplex[][]> zL2t = aL2t.elems(aL2t.centre()); List<RationalComplex[][]> one = Collections.singletonList(zG2);
            boolean inC = intersectionDim(zL2t, one) == 1; boolean prop = Session71Lie.intersectionDim(Collections.singletonList(zV2), one) == 1;
            List<RationalComplex[][]> cut = combine(h.L2t, realKernel(h.L2t, a -> new RationalComplex[]{Qi.trace(Qi.mul(c.peirce1.pHalf, a))}));
            t.row(3150, 0, inC, zL2t.size(), prop, h.L2.size() - h.G2.size(), sameSpan(cut, h.G2));
            // the native stabiliser lattice {vector, line}(e1) x {vector, line}(e2) inside so(10) (codes 1-4) and inside k (codes 5-8)
            int code = 1;
            for (List<RationalComplex[][]> base : Arrays.asList(h.so10, h.k)) for (int s1 = 0; s1 < 2; s1++) for (int s2 = 0; s2 < 2; s2++) {
                List<RationalComplex[][]> a1 = s1 == 0 ? vectorStabiliser(base, c.e1) : lineStabiliser(base, c.e1); List<RationalComplex[][]> x = s2 == 0 ? vectorStabiliser(a1, c.e2) : lineStabiliser(a1, c.e2);
                Alg ax = new Alg(x); List<Rational[]> z = ax.centre(); int[] q = new int[6]; boolean scalar = z.size() == 1;
                if (scalar) q = sectorCharges(c, ax.elem(z.get(0)));
                t.row(3150, code++, x.size(), sameSpan(x, h.G2), z.size(), q[0], q[1], q[2], q[3], q[4], q[5]); }
            // slot swap (x0, x1) -> (x1, x0): triple automorphism exchanging e1 and e2
            RationalComplex[][] S = Qi.zero(N, N); for (int a = 0; a < 8; a++) { S[a][8 + a] = Qi.ONE; S[8 + a][a] = Qi.ONE; }
            long bad = 0; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) for (int l = i; l < N; l++) { RationalComplex[] lhs = Qi.apply(S, c.pair.herm(Qi.unit(N, i), Qi.unit(N, j), Qi.unit(N, l))), rhs = c.pair.herm(Qi.column(S, i), Qi.column(S, j), Qi.column(S, l)); if (!Qi.equal(lhs, rhs)) bad++; }
            List<RationalComplex[][]> conj = new ArrayList<>(); for (RationalComplex[][] x : h.G2) conj.add(Qi.mul(S, Qi.mul(x, S)));
            List<RationalComplex[][]> flipped = vectorStabiliser(lineStabiliser(h.so10, c.e1), c.e2);
            t.row(3150, 9, bad, Qi.equal(Qi.apply(S, c.e1), c.e2), Qi.equal(Qi.apply(S, c.e2), c.e1), sameSpan(conj, flipped), sameSpan(flipped, h.G2));
            Session70ExceptionalAlgebra.Cartan ca = Session70ExceptionalAlgebra.cartan();
            List<Rational[]> rG1 = rootsIn(h.G1), rV1 = rootsIn(h.V1), rG2 = rootsIn(h.G2), rV2 = rootsIn(h.V2);
            int[] ty1 = subsystemType(rG1), ty2 = subsystemType(rG2);
            t.row(3151, ca.roots.size(), cartanInside(h.G1), rG1.size(), cartanInside(h.V1), rV1.size(), sameRoots(rG1, rV1), ty1[0], ty1[1], ty1[2], ty1[3], ty1[4]);
            t.row(3152, cartanInside(h.G2), rG2.size(), cartanInside(h.V2), rV2.size(), sameRoots(rG2, rV2), ty2[0], ty2[1], ty2[2], ty2[3], ty2[4]);
            int[] par = parabolic(h.k, c.e1);
            t.row(3153, par[0], par[1], par[2], par[3], par[0] - par[2]);
            return t.matrix();
        });
    }
    static boolean sameRoots(List<Rational[]> a, List<Rational[]> b) { Set<String> x = new HashSet<>(), y = new HashSet<>(); for (Rational[] r : a) x.add(Session70ExceptionalAlgebra.key(r)); for (Rational[] r : b) y.add(Session70ExceptionalAlgebra.key(r)); return x.equals(y); }

    // ------------------------------------------------------------------ Albert level
    static final class Albert {
        final JordanPairStructure A = ExceptionalJordanPairs.albertPair(); final RationalComplex[][] G = A.traceGram(); final Alg inn;
        Albert() {
            RationalEchelon e = new RationalEchelon(2 * 27 * 27); List<RationalComplex[][]> L = new ArrayList<>();
            for (int a = 0; a < 27; a++) for (int b = a; b < 27; b++) { RationalComplex[] x = Qi.unit(27, a), y = Qi.unit(27, b);
                RationalComplex[][] dab = A.hermD(x, y), dba = A.hermD(y, x), p = Qi.sub(dab, dba), q = Qi.scale(Qi.add(dab, dba), Qi.I);
                if (e.add(flat(p))) L.add(p); if (e.add(flat(q))) L.add(q); }
            inn = new Alg(L);
        }
    }
    private static volatile Albert albert;
    static Albert albert() { Albert x = albert; if (x == null) { synchronized (Session71StructuralChain.class) { if (albert == null) albert = new Albert(); x = albert; } } return x; }
    static RationalComplex[] albertVector(int... diag) { RationalComplex[] o = Qi.zeros(27); for (int i = 0; i < diag.length; i++) o[i] = Qi.of(Rational.of(diag[i])); return o; }
    static boolean skewHermitian(List<RationalComplex[][]> ops, RationalComplex[][] G) { for (RationalComplex[][] a : ops) if (!Qi.equal(Qi.mul(G, a), Qi.scale(Qi.mul(Qi.adjoint(a), G), Qi.of(Rational.of(-1))))) return false; return true; }

    /**
     * T3154-T3158 ({@code ejp-albert-isotropy-71}). Input [0]. Rows:
     * <pre>
     * 3154: [dim inn(Albert), skew-hermitian flag (trace gram), dim vector stabiliser of E22, flag(= S70 lift L of k), dim line stabiliser of E22, trace-form inertia (pos, neg, zero),
 *       flag(L inside the line stabiliser), flag(L and the vector stabiliser have the same derived algebra)]
     * 3155: per representative (code 1 = E00, 2 = E00 + E11, 3 = unit, 4 = diag(3,2,1)): [code, dim vector stabiliser, dim line stabiliser, real orbit tangent dim,
     *       Michel certificate: dim F, dim T, dim n(h), dim n(h)x, flag(isolated)]
     * 3156: [complex parabolic of E00 in inn_C: dim line stabiliser, dim vector stabiliser, dim nilradical, nilpotent flag, Levi dim]
     * 3157: real structure algebra str0(h3(O)) on the 27 real coordinates: [dim Der (span [L_a, L_b]), dim Der + L(traceless), trace-form inertia (pos, neg, zero)]
     * 3158: cubic norm at E00 on the unit sphere of real h3(O): [flag(E00^# = 0, so E00 is stationary for N), Hessian T(E00, y^#) on the 26-dim tangent: inertia (pos, neg, zero)]
     * </pre>
     */
    public static RationalMatrix albertIsotropy(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("albert", () -> {
            Albert al = albert(); Alg K = al.inn; Session69Certificates.Table t = new Session69Certificates.Table();
            RationalComplex[] e22 = albertVector(0, 0, 1);
            List<RationalComplex[][]> st = vectorStabiliser(K.b, e22), ln = lineStabiliser(K.b, e22);
            int[] in = inertia(K.traceForm());
            List<RationalComplex[][]> L = Session70ExceptionalAlgebra.albertLift().L; Alg aSt = new Alg(st), aL = new Alg(L);
            t.row(3154, K.dim(), skewHermitian(K.b, al.G), st.size(), sameSpan(st, L), ln.size(), in[0], in[1], in[2], intersectionDim(L, ln) == L.size(), sameSpan(aSt.elems(aSt.derived()), aL.elems(aL.derived())));
            int[][] reps = {{1}, {1, 1}, {1, 1, 1}, {3, 2, 1}};
            for (int r = 0; r < reps.length; r++) { RationalComplex[] x = albertVector(reps[r]); int[] m = michel(K, x, al.G);
                t.row(3155, r + 1, vectorStabiliser(K.b, x).size(), lineStabiliser(K.b, x).size(), orbitTangent(K.b, x), m[1], m[2], m[3], m[4], m[5]); }
            int[] par = parabolic(K.b, albertVector(1));
            t.row(3156, par[0], par[1], par[2], par[3], par[0] - par[2]);
            // real structure algebra
            List<RationalComplex[][]> Lm = new ArrayList<>(); for (int a = 0; a < 27; a++) Lm.add(realLeft(a));
            RationalEchelon de = new RationalEchelon(2 * 27 * 27); List<RationalComplex[][]> der = new ArrayList<>();
            for (int a = 0; a < 27; a++) for (int b = a + 1; b < 27; b++) { RationalComplex[][] x = Qi.commutator(Lm.get(a), Lm.get(b)); if (de.add(flat(x))) der.add(x); }
            List<RationalComplex[][]> str = new ArrayList<>(der); for (int a = 0; a < 27; a++) { RationalComplex[][] x = Lm.get(a); if (a < 3) x = Qi.sub(Lm.get(a), Lm.get((a + 1) % 3)); if (a == 2) continue; str.add(x); }
            Alg S = new Alg(str); int[] sin = inertia(S.traceForm());
            t.row(3157, der.size(), S.dim(), sin[0], sin[1], sin[2]);
            // cubic norm Hessian at E00
            Rational[] E = Session70ExceptionalAlgebra.zeros27(); E[0] = Rational.ONE; boolean stat = isZero(Session70ExceptionalAlgebra.sharp(E));
            Rational[][] H = new Rational[26][26];
            for (int a = 1; a < 27; a++) for (int b = a; b < 27; b++) { Rational[] y = unit27(a), z = unit27(b); Rational[] cr = Session70ExceptionalAlgebra.sub(Session70ExceptionalAlgebra.sub(Session70ExceptionalAlgebra.sharp(Session70ExceptionalAlgebra.addv(y, z)), Session70ExceptionalAlgebra.sharp(y)), Session70ExceptionalAlgebra.sharp(z));
                Rational val = Session70ExceptionalAlgebra.tform(E, cr); if (a == b) val = Session70ExceptionalAlgebra.tform(E, Session70ExceptionalAlgebra.sharp(y)).multiply(Rational.of(2)); H[a - 1][b - 1] = val; H[b - 1][a - 1] = val; }
            boolean tangent = true; for (int a = 1; a < 27; a++) tangent &= Session70ExceptionalAlgebra.tform(E, unit27(a)).signum() == 0;
            int[] hin = inertia(H);
            t.row(3158, stat && tangent, hin[0], hin[1], hin[2]);
            return t.matrix();
        });
    }
    static Rational[] unit27(int a) { Rational[] o = Session70ExceptionalAlgebra.zeros27(); o[a] = Rational.ONE; return o; }
    static boolean isZero(Rational[] x) { for (Rational r : x) if (r.signum() != 0) return false; return true; }
    /** Real 27 x 27 matrix of the Jordan multiplication L_a, as a complex matrix with real entries. */
    static RationalComplex[][] realLeft(int a) { RationalComplex[][] m = Qi.zero(27, 27); Rational[] e = unit27(a);
        for (int j = 0; j < 27; j++) { Rational[] p = ExceptionalJordanPairs.jordan(e, unit27(j)); for (int i = 0; i < 27; i++) m[i][j] = Qi.of(p[i]); } return m; }

    // ------------------------------------------------------------------ Block C: the Peirce-0 carrier A0 (10-dim) of E22
    static List<RationalComplex[][]> onA0(List<RationalComplex[][]> ops) { Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] x : al.liftAll(ops)) o.add(al.on0(x)); return o; }
    /** Complex basis of {M : M conj(X) = X M for all X} (antilinear intertwiners J v = M conj(v)). */
    static List<RationalComplex[][]> antilinearIntertwiners(List<RationalComplex[][]> ops) {
        int n = ops.get(0).length; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) { RationalComplex[][] Xc = Qi.conj(X);
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[] r = Qi.zeros(n * n); boolean any = false;
                for (int k = 0; k < n; k++) { if (!Qi.isZero(Xc[k][j])) { r[i * n + k] = r[i * n + k].add(Xc[k][j]); any = true; } if (!Qi.isZero(X[i][k])) { r[k * n + j] = r[k * n + j].subtract(X[i][k]); any = true; } }
                if (any) rows.add(r); } }
        List<RationalComplex[][]> out = new ArrayList<>(); for (RationalComplex[] z : Qi.kernel(rows.toArray(new RationalComplex[0][]))) { RationalComplex[][] m = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = z[i * n + j]; out.add(m); }
        return out;
    }
    static boolean intertwines(RationalComplex[][] M, List<RationalComplex[][]> ops) { for (RationalComplex[][] X : ops) if (!Qi.equal(Qi.mul(M, Qi.conj(X)), Qi.mul(X, M))) return false; return true; }
    /** Real 10 x 10 matrix on A0 of a real 27 x 27 Albert map. */
    static RationalComplex[][] toA0(Rational[][] m27) { int[] i0 = Session70ExceptionalAlgebra.albertLift().i0; RationalComplex[][] o = Qi.zero(10, 10); for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) o[a][b] = Qi.of(m27[i0[a]][i0[b]]); return o; }
    static boolean isRationalSquare(Rational r) { if (r.signum() < 0) return false; java.math.BigInteger n = r.numerator(), d = r.denominator(); return n.sqrt().pow(2).equals(n) && d.sqrt().pow(2).equals(d); }
    /** Complex-bilinear extension of the Albert Jordan product. */
    static RationalComplex[] jordanC(RationalComplex[] x, RationalComplex[] y) {
        Rational[] xr = new Rational[27], xi = new Rational[27], yr = new Rational[27], yi = new Rational[27]; for (int i = 0; i < 27; i++) { xr[i] = x[i].real; xi[i] = x[i].imaginary; yr[i] = y[i].real; yi[i] = y[i].imaginary; }
        Rational[] rr = ExceptionalJordanPairs.jordan(xr, yr), ii = ExceptionalJordanPairs.jordan(xi, yi), ri = ExceptionalJordanPairs.jordan(xr, yi), ir = ExceptionalJordanPairs.jordan(xi, yr);
        RationalComplex[] o = new RationalComplex[27]; for (int i = 0; i < 27; i++) o[i] = new RationalComplex(rr[i].subtract(ii[i]), ri[i].add(ir[i])); return o;
    }
    static RationalComplex[] embedA0(RationalComplex[] v10) { int[] i0 = Session70ExceptionalAlgebra.albertLift().i0; RationalComplex[] o = Qi.zeros(27); for (int a = 0; a < 10; a++) o[i0[a]] = v10[a]; return o; }
    static boolean inSpan(List<RationalComplex[]> span, RationalComplex[] v) { List<RationalComplex[]> t = new ArrayList<>(span); int r = Session70ExceptionalAlgebra.complexRank(span, v.length); t.add(v); return Session70ExceptionalAlgebra.complexRank(t, v.length) == r; }

    /**
     * T3161-T3166 ({@code ejp-real-structure-71}). Input [0]. A0 = Peirce-0 space of E22 (10-dim), with the lifted actions of g'', so(10), k. Rows:
     * <pre>
     * 3161: [complex dim of antilinear intertwiners J = M conj for g'', so(10), k]
     * 3162: [so(10) generator M0: flag(M0 conj(M0) = c I), sign(c), flag(c a rational square), flag(every g''-intertwiner M has M conj(M) scalar)]
     * 3163: [#native candidates L (coordinate conjugation kappa composed with the E00/E11 swap, the octonion sign automorphisms, the Peirce reflection of E00, the phase i),
     *        #g''-compatible, #so(10)-compatible, #k-compatible, flag(kappa itself g''-compatible), dim of the g'' subalgebra commuting with kappa]
     * 3164: [complex dim of the colour-singlet subspace of A0, flag(closed under the Jordan product), flag(closed under the hermitian triple), flag(contains E00 and E11),
     *        #Y-eigenvalues on it, flag(it equals the span of E00, E11 and the doublet-free part)]
     * 3165: per 6Y-eigenspace of A0: [6Y, complex dim, dim of its colour-singlet part, flag(J0 = M0 conj maps it onto the -6Y eigenspace)]
     * </pre>
     */
    public static RationalMatrix realStructure(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("real", () -> {
            Chain h = chain(); Session69Certificates.Table t = new Session69Certificates.Table();
            List<RationalComplex[][]> g = onA0(h.G2), so = onA0(h.so10), kk = onA0(h.k);
            List<RationalComplex[][]> Ig = antilinearIntertwiners(g), Is = antilinearIntertwiners(so), Ik = antilinearIntertwiners(kk);
            t.row(3161, Ig.size(), Is.size(), Ik.size());
            RationalComplex[][] M0 = Is.get(0); RationalComplex sc = Session70ExceptionalAlgebra.scalarOf(Qi.mul(M0, Qi.conj(M0)));
            boolean allScalar = true; for (RationalComplex[][] M : Ig) allScalar &= Session70ExceptionalAlgebra.scalarOf(Qi.mul(M, Qi.conj(M))) != null;
            t.row(3162, sc != null && sc.imaginary.signum() == 0, sc == null ? 0 : sc.real.signum(), sc != null && isRationalSquare(sc.real), allScalar);
            // native candidates
            List<RationalComplex[][]> base = new ArrayList<>();
            List<int[]> eps = Session70ExceptionalAlgebra.octonionSignAutomorphisms();
            Rational[][] swap = Session70ExceptionalAlgebra.albertPermutation(new int[]{1, 0, 2});
            int total = 0, cg = 0, cs = 0, ck = 0;
            for (int sw = 0; sw < 2; sw++) for (int[] e : eps) for (int rf = 0; rf < 2; rf++) for (int ph = 0; ph < 2; ph++) {
                RationalComplex[][] L = Qi.identity(10); for (int a = 0; a < 8; a++) L[2 + a][2 + a] = Qi.of(Rational.of(e[a] * (rf == 1 ? -1 : 1)));
                if (sw == 1) L = Qi.mul(toA0(swap), L); if (ph == 1) L = Qi.scale(L, Qi.I);
                total++; if (intertwines(L, g)) cg++; if (intertwines(L, so)) cs++; if (intertwines(L, kk)) ck++; }
            t.row(3163, total, cg, cs, ck, intertwines(Qi.identity(10), g), Session70ExceptionalAlgebra.kappaCommutingDim(g));
            // colour singlets
            List<RationalComplex[][]> su3 = onA0(Session70ExceptionalAlgebra.sm().su3);
            List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] X : su3) rows.addAll(Arrays.asList(X));
            List<RationalComplex[]> sing = Qi.kernel(rows.toArray(new RationalComplex[0][])); List<RationalComplex[]> sing27 = new ArrayList<>(); for (RationalComplex[] x : sing) sing27.add(embedA0(x));
            boolean jc = true, tc = true; JordanPairStructure A = ExceptionalJordanPairs.albertPair();
            for (RationalComplex[] x : sing27) for (RationalComplex[] y : sing27) { jc &= inSpan(sing27, jordanC(x, y)); for (RationalComplex[] z : sing27) tc &= inSpan(sing27, A.herm(x, y, z)); }
            boolean diag = inSpan(sing, Qi.unit(10, 0)) && inSpan(sing, Qi.unit(10, 1));
            RationalComplex[][] YA = Session70ExceptionalAlgebra.albertLift().on0(Session70ExceptionalAlgebra.albertLift().lift(Session70ExceptionalAlgebra.sm().Y));
            TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, Rational.of(6), 36);
            int ny = 0; for (List<RationalComplex[]> b : es.values()) { List<RationalComplex[]> u = new ArrayList<>(b); u.addAll(sing); if (Session70ExceptionalAlgebra.complexRank(u, 10) < b.size() + sing.size()) ny++; }
            t.row(3164, sing.size(), jc, tc, diag, ny, sing.size() == 4);
            for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) { List<RationalComplex[]> b = en.getValue(); List<RationalComplex[]> u = new ArrayList<>(b); u.addAll(sing); int cap = b.size() + sing.size() - Session70ExceptionalAlgebra.complexRank(u, 10);
                List<RationalComplex[]> img = new ArrayList<>(); for (RationalComplex[] x : b) img.add(Qi.apply(M0, Qi.conj(x))); List<RationalComplex[]> target = es.get(-en.getKey()); boolean maps = target != null; if (maps) for (RationalComplex[] y : img) maps &= inSpan(target, y);
                t.row(3165, en.getKey(), b.size(), cap, maps); }
            return t.matrix();
        });
    }

    /** Eigenvalues (times scale, divided by i) of an operator with multiplicities; null if not diagonalisable with integer values. */
    static TreeMap<Integer, Integer> spectrum(RationalComplex[][] z, Rational scale) { TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(z, scale, 60); if (es == null) return null; TreeMap<Integer, Integer> o = new TreeMap<>(); for (Map.Entry<Integer, List<RationalComplex[]>> e : es.entrySet()) o.put(e.getKey(), e.getValue().size()); return o; }
    /** Real dimension of invariants of a Lie algebra (matrices on the factors) in a tensor product of representations: unknown tensor T, condition sum_k X_k . T = 0. */
    static int tensorInvariants(List<List<RationalComplex[][]>> factorsPerGen) {
        int g = factorsPerGen.size(); int f = factorsPerGen.get(0).size(); int[] dims = new int[f]; int tot = 1; for (int a = 0; a < f; a++) { dims[a] = factorsPerGen.get(0).get(a).length; tot *= dims[a]; }
        List<RationalComplex[]> rows = new ArrayList<>();
        for (List<RationalComplex[][]> X : factorsPerGen) {
            RationalComplex[][] big = Qi.zero(tot, tot);
            for (int idx = 0; idx < tot; idx++) { int[] mi = multi(idx, dims); for (int a = 0; a < f; a++) { RationalComplex[][] Xa = X.get(a); for (int r = 0; r < dims[a]; r++) { if (Qi.isZero(Xa[r][mi[a]])) continue; int[] mj = mi.clone(); mj[a] = r; int jdx = flatIdx(mj, dims); big[jdx][idx] = big[jdx][idx].add(Xa[r][mi[a]]); } } }
            for (RationalComplex[] r : big) if (!Qi.isZero(r)) rows.add(r); }
        return rows.isEmpty() ? tot : tot - Qi.rank(rows.toArray(new RationalComplex[0][]));
    }
    static int[] multi(int idx, int[] dims) { int[] m = new int[dims.length]; for (int a = dims.length - 1; a >= 0; a--) { m[a] = idx % dims[a]; idx /= dims[a]; } return m; }
    static int flatIdx(int[] m, int[] dims) { int idx = 0; for (int a = 0; a < dims.length; a++) idx = idx * dims[a] + m[a]; return idx; }

    /**
     * T3171-T3177 ({@code ejp-higgs-sector-71}). Input [0]. Rows:
     * <pre>
     * 3171: [dim g'', 6Y of the chosen doublet D+ in A0, dim stabiliser of h in D+ (vector), its derived dim, its centre dim, real orbit tangent dim, real sphere dim of D+ (= 3), flag(transitive on the sphere)]
     * 3172: per eigenvalue of the unbroken generator Q on W (normalised so the charged singlet sector has |3Q| = 3): [3Q, multiplicity]
     * 3173: [dim k, dim G1 = g', dim G2 = g'', dim stabiliser H, k - G1, G1 - G2, G2 - H (Goldstone counts)]
     * 3174: [dim centraliser of g'' in so(10), dim of its subspace vanishing on the A0 doublets (B-L candidate), primitive B-L charges on the 6 W sectors, flag(Y - a(B-L) vanishes on both W doublet sectors for one a)]
     * 3175: [dim invariants in Sym^2(W) under g'', so(10), k (Majorana-type nu^c nu^c), dim of g''-invariants supported on the neutral singlet sector]
     * 3176: [dim g''-invariants in Q x Q x Q x L (W sectors of dims 6, 6, 6, 2), sum of primitive B-L charges of Q Q Q L]
     * </pre>
     */
    public static RationalMatrix higgsSector(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("higgs", () -> {
            Chain h = chain(); BiCayleyStandardModelChain c = h.c; Session69Certificates.Table t = new Session69Certificates.Table();
            Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm();
            List<RationalComplex[][]> g = onA0(h.G2);
            RationalComplex[][] YA = al.on0(al.lift(sm.Y)); TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, Rational.of(6), 36);
            int key = 0; for (Map.Entry<Integer, List<RationalComplex[]>> e : es.entrySet()) if (e.getValue().size() == 2 && e.getKey() > 0) key = e.getKey();
            List<RationalComplex[]> D = es.get(key); RationalComplex[] hv = D.get(0);
            List<Rational[]> sc = realKernel(g, a -> Qi.apply(a, hv)); List<RationalComplex[][]> H = combine(h.G2, sc);
            Alg aH = new Alg(H); int tan = orbitTangent(g, hv);
            t.row(3171, h.G2.size(), key, H.size(), aH.derived().size(), aH.centre().size(), tan, 2 * D.size() - 1, tan == 2 * D.size() - 1);
            RationalComplex[][] Q = aH.elem(aH.centre().get(0));
            // normalise on W: find the eigenvalue on the charged one-dimensional sector (1,2)
            RationalComplex lq = null; for (int[] s : c.sectors()) if (s[2] == 1) { RationalComplex[] x = c.sectorBasis(s[0], s[1]).get(0); RationalComplex[] qx = Qi.apply(Q, x); int p = 0; while (Qi.isZero(x[p])) p++; RationalComplex l = qx[p].divide(x[p]); if (!Qi.isZero(l)) lq = l; }
            RationalComplex[][] Qn = Qi.scale(Q, Qi.of(Rational.ONE.divide(lq.imaginary))); TreeMap<Integer, Integer> sp = spectrum(Qn, Rational.of(3));
            for (Map.Entry<Integer, Integer> e : sp.entrySet()) t.row(3172, e.getKey(), e.getValue());
            t.row(3173, h.k.size(), h.G1.size(), h.G2.size(), H.size(), h.k.size() - h.G1.size(), h.G1.size() - h.G2.size(), h.G2.size() - H.size());
            // B-L
            List<Rational[]> cent = realKernel(h.so10, a -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] x : h.G2) for (RationalComplex[] r : Qi.commutator(a, x)) o.addAll(Arrays.asList(r)); return o.toArray(new RationalComplex[0]); });
            List<RationalComplex[][]> C = combine(h.so10, cent); List<RationalComplex[][]> CA = onA0(C); List<RationalComplex[]> Dm = es.get(-key);
            List<Rational[]> bl = realKernel(CA, a -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] x : D) o.addAll(Arrays.asList(Qi.apply(a, x))); for (RationalComplex[] x : Dm) o.addAll(Arrays.asList(Qi.apply(a, x))); return o.toArray(new RationalComplex[0]); });
            int[] q = new int[6]; boolean t3r = false;
            if (bl.size() == 1) { RationalComplex[][] BL = Session70ExceptionalAlgebra.combo(C, bl.get(0)); q = sectorCharges(c, BL);
                List<int[]> sec = c.sectors(); Rational[] yv = sm.y; Rational[] b = new Rational[sec.size()]; for (int s = 0; s < sec.size(); s++) b[s] = c.scalarOn(BL, sec.get(s)[0], sec.get(s)[1]).imaginary;
                Rational a = null; boolean ok = true; for (int s = 0; s < sec.size(); s++) if (sec.get(s)[2] == 2 || sec.get(s)[2] == 6) { Rational r = yv[s].divide(b[s]); if (a == null) a = r; else ok &= a.equals(r); } t3r = ok; }
            t.row(3174, C.size(), bl.size(), q[0], q[1], q[2], q[3], q[4], q[5], t3r);
            int sg = sym2Invariants(h.G2), ss = sym2Invariants(h.so10), sk = sym2Invariants(h.k);
            t.row(3175, sg, ss, sk, neutralSym2(c, h.G2));
            // Q Q Q L
            List<int[]> sec = c.sectors(); int iq = -1, il = -1; for (int s = 0; s < sec.size(); s++) { if (sec.get(s)[2] == 6) iq = s; if (sec.get(s)[2] == 2) il = s; }
            List<RationalComplex[]> bq = c.sectorBasis(sec.get(iq)[0], sec.get(iq)[1]), bL = c.sectorBasis(sec.get(il)[0], sec.get(il)[1]);
            List<List<RationalComplex[][]>> gens = new ArrayList<>(); for (RationalComplex[][] x : h.G2) { RationalComplex[][] xq = BiCayleyStandardModelChain.restrict(x, bq), xl = BiCayleyStandardModelChain.restrict(x, bL); gens.add(Arrays.asList(xq, xq, xq, xl)); }
            t.row(3176, tensorInvariants(gens), 3 * q[iq] + q[il]);
            return t.matrix();
        });
    }
    /**
     * T3189-T3190 ({@code ejp-yukawa-inventory-71}). Input [0]. Decomposition of the g''-invariant symmetric trilinears W x W x A0 by blocks (W sector a, W sector b, A0 6Y-eigenspace),
     * with the primitive B-L charge of each block (B-L = the element of the so(10)-centraliser of g'' vanishing on the A0 doublets, T3174). Rows:
     * <pre>
     * 3189: per block with nonzero multiplicity: [sector a, sector b (a &lt;= b, S69 sector order L, d^c, u^c, Q, e^c, nu^c), 6Y on A0, multiplicity, primitive B-L sum, flag(A0 block is a doublet, |6Y| = 3)]
     * 3190: [dim invariants, #blocks, #doublet-type invariants, #triplet-type invariants, #blocks violating B-L, flag(both Q Q T-type and Q L Tbar-type blocks present: unprotected B-violating pair), flag(sum of multiplicities = dim)]
     * </pre>
     */
    public static RationalMatrix yukawaInventory(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("yukawaInventory", () -> {
            Chain h = chain(); BiCayleyStandardModelChain c = h.c; Session69Certificates.Table t = new Session69Certificates.Table();
            Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); Session70ExceptionalAlgebra.SM s = Session70ExceptionalAlgebra.sm();
            List<RationalComplex[]> wb = new ArrayList<>(); List<Integer> wn = new ArrayList<>(), wsec = new ArrayList<>();
            for (int sc = 0; sc < s.sec.size(); sc++) for (RationalComplex[] x : c.sectorBasis(s.sec.get(sc)[0], s.sec.get(sc)[1])) { wb.add(x); wn.add(Session69Certificates.integer(s.y[sc].multiply(Rational.of(6)), "6Y")); wsec.add(sc); }
            RationalComplex[][] YA = al.on0(al.lift(s.Y)); TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, Rational.of(6), 36);
            List<RationalComplex[]> ab = new ArrayList<>(); List<Integer> an = new ArrayList<>(); for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) for (RationalComplex[] x : en.getValue()) { ab.add(x); an.add(en.getKey()); }
            int nw = wb.size(), na = ab.size(); Map<Long, Integer> var = new LinkedHashMap<>();
            for (int i = 0; i < nw; i++) for (int j = i; j < nw; j++) for (int r = 0; r < na; r++) if (wn.get(i) + wn.get(j) + an.get(r) == 0) var.put(Session70ExceptionalAlgebra.code(i, j, r), var.size());
            int nv = var.size(); List<RationalComplex[]> eqs = new ArrayList<>();
            for (RationalComplex[][] g : c.gDoublePrime) { RationalComplex[][] X = BiCayleyStandardModelChain.restrict(g, wb), Xa = BiCayleyStandardModelChain.restrict(al.on0(al.lift(g)), ab);
                for (int i = 0; i < nw; i++) for (int j = i; j < nw; j++) for (int r = 0; r < na; r++) { if (wn.get(i) + wn.get(j) + an.get(r) != 0) continue; RationalComplex[] row = Qi.zeros(nv); boolean any = false;
                    for (int k = 0; k < nw; k++) { if (!Qi.isZero(X[k][i])) { Integer vi = var.get(Session70ExceptionalAlgebra.code(Math.min(k, j), Math.max(k, j), r)); if (vi != null) { row[vi] = row[vi].add(X[k][i]); any = true; } }
                        if (!Qi.isZero(X[k][j])) { Integer vi = var.get(Session70ExceptionalAlgebra.code(Math.min(i, k), Math.max(i, k), r)); if (vi != null) { row[vi] = row[vi].add(X[k][j]); any = true; } } }
                    for (int k = 0; k < na; k++) if (!Qi.isZero(Xa[k][r])) { Integer vi = var.get(Session70ExceptionalAlgebra.code(i, j, k)); if (vi != null) { row[vi] = row[vi].add(Xa[k][r]); any = true; } }
                    if (any) eqs.add(row); } }
            List<RationalComplex[]> sol = Qi.kernel(eqs.toArray(new RationalComplex[0][]));
            // block of each variable
            Map<String, List<Integer>> blocks = new TreeMap<>(); for (Map.Entry<Long, Integer> en : var.entrySet()) { long cd = en.getKey(); int i = (int) (cd / 1000000), j = (int) ((cd / 1000) % 1000), r = (int) (cd % 1000);
                int a = Math.min(wsec.get(i), wsec.get(j)), b = Math.max(wsec.get(i), wsec.get(j)); blocks.computeIfAbsent(a + "," + b + "," + an.get(r), z -> new ArrayList<>()).add(en.getValue()); }
            // B-L (T3174 construction)
            List<Rational[]> cent = realKernel(h.so10, x -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] y : h.G2) for (RationalComplex[] rr : Qi.commutator(x, y)) o.addAll(Arrays.asList(rr)); return o.toArray(new RationalComplex[0]); });
            List<RationalComplex[][]> C = combine(h.so10, cent); List<RationalComplex[][]> CA = onA0(C); List<RationalComplex[]> D = es.get(3), Dm = es.get(-3);
            List<Rational[]> bl = realKernel(CA, x -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] y : D) o.addAll(Arrays.asList(Qi.apply(x, y))); for (RationalComplex[] y : Dm) o.addAll(Arrays.asList(Qi.apply(x, y))); return o.toArray(new RationalComplex[0]); });
            if (bl.size() != 1) throw MathFailure.undefined("B-L candidate not unique");
            RationalComplex[][] BL = Session70ExceptionalAlgebra.combo(C, bl.get(0)), BLA = al.on0(al.lift(BL)); int[] qw = sectorCharges(c, BL);
            // normalisation used by sectorCharges: integer primitive charges; scale factor from one W sector
            List<int[]> sec = c.sectors(); Rational unit = null; for (int sc = 0; sc < sec.size(); sc++) { RationalComplex z = c.scalarOn(BL, sec.get(sc)[0], sec.get(sc)[1]); if (qw[sc] != 0) { unit = z.imaginary.divide(Rational.of(qw[sc])); break; } }
            Map<Integer, Rational> qa = new TreeMap<>(); for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) { RationalComplex[] x = en.getValue().get(0), y = Qi.apply(BLA, x); int p = 0; while (Qi.isZero(x[p])) p++; qa.put(en.getKey(), y[p].divide(x[p]).imaginary.divide(unit)); }
            int total = 0, nb = 0, dbl = 0, trp = 0, viol = 0; boolean qqt = false, qlt = false; int iq = -1, il = -1; for (int sc = 0; sc < sec.size(); sc++) { if (sec.get(sc)[2] == 6) iq = sc; if (sec.get(sc)[2] == 2) il = sc; }
            for (Map.Entry<String, List<Integer>> en : blocks.entrySet()) { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] f : sol) { RationalComplex[] r = new RationalComplex[en.getValue().size()]; for (int k = 0; k < r.length; k++) r[k] = f[en.getValue().get(k)]; rows.add(r); }
                int m = Qi.rank(rows.toArray(new RationalComplex[0][])); if (m == 0) continue; String[] p = en.getKey().split(","); int a = Integer.parseInt(p[0]), b = Integer.parseInt(p[1]), y6 = Integer.parseInt(p[2]);
                Rational blsum = Rational.of(qw[a] + qw[b]).add(qa.get(y6)); boolean doublet = Math.abs(y6) == 3; nb++; total += m; if (doublet) dbl += m; else trp += m; if (blsum.signum() != 0) viol++;
                if (a == iq && b == iq && !doublet) qqt = true; if (((a == iq && b == il) || (a == il && b == iq)) && !doublet) qlt = true;
                t.row(3189, a, b, y6, m, blsum, doublet); }
            t.row(3190, sol.size(), nb, dbl, trp, viol, qqt && qlt, total == sol.size());
            return t.matrix();
        });
    }
    static int sym2Invariants(List<RationalComplex[][]> ops) {
        int n = N; Map<Long, Integer> var = new HashMap<>(); for (int i = 0; i < n; i++) for (int j = i; j < n; j++) var.put((long) i * n + j, var.size()); int nv = var.size(); List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { RationalComplex[] r = Qi.zeros(nv); boolean any = false;
            // (X^T S + S X)_{ij} = sum_k X_{ki} S_{kj} + S_{ik} X_{kj}
            for (int k = 0; k < n; k++) { if (!Qi.isZero(X[k][i])) { r[var.get((long) Math.min(k, j) * n + Math.max(k, j))] = r[var.get((long) Math.min(k, j) * n + Math.max(k, j))].add(X[k][i]); any = true; } if (!Qi.isZero(X[k][j])) { r[var.get((long) Math.min(i, k) * n + Math.max(i, k))] = r[var.get((long) Math.min(i, k) * n + Math.max(i, k))].add(X[k][j]); any = true; } }
            if (any) rows.add(r); }
        return rows.isEmpty() ? nv : nv - Qi.rank(rows.toArray(new RationalComplex[0][]));
    }
    /** g''-invariance of x (x) x for the basis vector x of the neutral (zero-charge) one-dimensional W sector: 1 if invariant. */
    static int neutralSym2(BiCayleyStandardModelChain c, List<RationalComplex[][]> ops) {
        RationalComplex[] x = null; RationalComplex[][] Y = Session70ExceptionalAlgebra.sm().Y; for (int[] s : c.sectors()) if (s[2] == 1 && Qi.isZero(c.scalarOn(Y, s[0], s[1]))) x = c.sectorBasis(s[0], s[1]).get(0);
        if (x == null) return -1; for (RationalComplex[][] X : ops) { RationalComplex[] xx = Qi.apply(X, x); // invariance of x(x)x as a bilinear form on W*: X x = 0 suffices and is necessary up to the scalar case
            if (!Qi.isZero(xx)) return 0; } return 1;
    }

    /**
     * T3159-T3160 ({@code ejp-native-potential-71}). Input [0]. W = bi-Cayley pair with trace gram G, quartic F(x) = Re G({x,x,x}, x). Rows:
     * <pre>
     * 3159: [flag(f = (u*,0) is a tripotent orthogonal to e1), flag({x,x,x} = x for x = e1 and x = e1 + f (stationary for every V = a|x|^2 + b|x|^4 + c F)),
     *        F/|x|^4 at e1, F/|x|^4 at e1 + f, flag(the two ratios differ), Michel certificate for e1 under k (dim h, dim T, dim n(h)x, isolated), same for e1 + f]
     * 3160: competitors for the second tripotent (code 1 = colinear e2, 2 = orthogonal f): [code, dim V(e1) cap L(.) cap so(10), centre dim, derived dim, generic rank, flag(isomorphic dims to g'')]
     * </pre>
     */
    public static RationalMatrix nativePotential(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("potential", () -> {
            Chain h = chain(); BiCayleyStandardModelChain c = h.c; Session69Certificates.Table t = new Session69Certificates.Table();
            RationalComplex[] f = ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1, -1), mathematics.numbers.Bioctonion.ZERO);
            boolean orth = JordanTripleAnalysis.isTripotent(c.pair, f) && JordanTripleAnalysis.orthogonal(c.pair, c.e1, f);
            RationalComplex[] s2 = Qi.add(c.e1, f);
            boolean stat = Qi.equal(c.pair.herm(c.e1, c.e1, c.e1), c.e1) && Qi.equal(c.pair.herm(s2, s2, s2), s2);
            Rational r1 = quarticRatio(c, c.e1), r2 = quarticRatio(c, s2);
            Alg K = new Alg(c.k); int[] m1 = michel(K, c.e1, c.gram), m2 = michel(K, s2, c.gram);
            t.row(3159, orth, stat, r1, r2, !r1.equals(r2), m1[0], m1[2], m1[4], m1[5], m2[0], m2[2], m2[4], m2[5]);
            int code = 1;
            for (RationalComplex[] second : Arrays.asList(c.e2, f)) { List<RationalComplex[][]> x = lineStabiliser(vectorStabiliser(h.so10, c.e1), second); Alg ax = new Alg(x);
                t.row(3160, code++, x.size(), ax.centre().size(), ax.derived().size(), ax.genericRank(), x.size() == h.G2.size() && ax.derived().size() == 11 && ax.centre().size() == 1); }
            return t.matrix();
        });
    }
    static Rational quarticRatio(BiCayleyStandardModelChain c, RationalComplex[] x) { Rational F = JordanPairStructure.form(c.gram, c.pair.herm(x, x, x), x).real, n = JordanPairStructure.form(c.gram, x, x).real; return F.divide(n.multiply(n)); }
}
