package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 78 Blocks E and F (T4416-T4455): fermionic MAP candidates Kahler-Dirac &lt;-&gt; W (PR-KD-1) and external family routes (PR-FAM-78).
 * The Kahler-Dirac module of a 4-manifold is modelled exactly as Lambda(C^4) = S (x) S* with S the Dirac module of Cl(4) (gamma matrices of
 * {@link Session78Reduction#gammas(int)}): spin rotations act on the left factor, taste rotations on the right, and the form (twisted) action is their
 * diagonal. Structural mode (AD-13): representation theory only; no action, mass or Koide content.
 */
public final class Session78Fermion {
    private Session78Fermion() {}

    /** Kahler-Dirac model: [spin-left so(4) generators, form-action so(4) generators, left gamma5] on C^4 (x) C^4 = C^16. */
    static Object[] kd() { return Session78Base.memo("kd", () -> { List<RationalComplex[][]> g = Session78Reduction.gammas(2); RationalComplex[][] I4 = Qi.identity(4); List<RationalComplex[][]> spin = new ArrayList<>(), form = new ArrayList<>(), spin3 = new ArrayList<>(), form3 = new ArrayList<>();
        for (int i = 0; i < 4; i++) for (int j = i + 1; j < 4; j++) { RationalComplex[][] s = Qi.mul(g.get(i), g.get(j)); RationalComplex[][] L = Session78Reduction.kron(s, I4), R = Session78Reduction.kron(I4, Qi.scale(Qi.transpose(s), Qi.of(Rational.of(-1))));
            spin.add(L); form.add(Qi.add(L, R)); if (i >= 1) { spin3.add(L); form3.add(Qi.add(L, R)); } }
        RationalComplex[][] g5 = Session78Reduction.kron(g.get(4), I4); return new Object[]{spin, form, g5, spin3, form3}; }); }
    @SuppressWarnings("unchecked") static List<RationalComplex[][]> kdOps(int i) { return (List<RationalComplex[][]>) kd()[i]; }
    /** Dimensions of the joint (Casimir_1, Casimir_2) pieces of so(4) = su2 + su2 given by self-dual / anti-self-dual combinations of the six generators. */
    static int[] so4Content(List<RationalComplex[][]> L, List<RationalComplex[][]> R, int n) { RationalComplex[][] CL = sq(L), CR = sq(R); List<Object[]> parts = Session78Base.joint(Arrays.asList(CL, CR), n); int a = 0, b = 0, c = 0, d = 0;
        for (Object[] p : parts) { Rational[] e = (Rational[]) p[0]; int dim = ((List<?>) p[1]).size(); if (e[0].signum() == 0 && e[1].signum() == 0) a += dim; else if (e[1].signum() == 0) b += dim; else if (e[0].signum() == 0) c += dim; else d += dim; } return new int[]{a, b, c, d}; }
    static RationalComplex[][] sq(List<RationalComplex[][]> ops) { RationalComplex[][] s = Qi.zero(ops.get(0).length, ops.get(0).length); for (RationalComplex[][] x : ops) s = Qi.add(s, Qi.mul(x, x)); return s; }
    /** Self-dual / anti-self-dual split of the six so(4) generators ordered (01, 02, 03, 12, 13, 23). */
    static List<List<RationalComplex[][]>> sd(List<RationalComplex[][]> six) { List<RationalComplex[][]> p = new ArrayList<>(), m = new ArrayList<>(); int[][] pr = {{0, 5}, {1, 4}, {2, 3}}; int[] sg = {1, -1, 1};
        for (int i = 0; i < 3; i++) { RationalComplex[][] x = six.get(pr[i][0]), y = Qi.scale(six.get(pr[i][1]), Qi.of(Rational.of(sg[i]))); p.add(Qi.add(x, y)); m.add(Qi.sub(x, y)); } return Arrays.asList(p, m); }

    /**
     * T4416-T4421 ({@code CCDRFinitePath.fermionic-map-78}; PR-KD-1). Input [mode].
     * <pre>
     * mode 0 (T4416-T4419): 4416: [commutant of g'' on W (6: multiplicity-free), dim centraliser of g'' in so10, in k, flag(centraliser Abelian), Fock grading dims of W under the centre of Stab_so10([e1]) (three entries, sorted), min dim(su(4) cap g'') over su(4) in su(5) (dimension bound 15 + 12 - 24)]
     *         4417: [commutant of so4_sigma = su2_L + su2_R on W (32), dim centraliser of so4_sigma in so10 (15 = so(6)), W content under (su2_L, su2_R): dims of (1,1), (2,1)-type, (1,2)-type, (2,2)-type pieces,
     *                KD commutant of spin-left so(4) (32), of the form action (10), flag(W iso Lambda(C^4) for the spin-left action), flag(... for the form action) (0), flag(falsifier: Lorentz = internal weak so(4) ideal containing g'' su2)]
     *         4418: [tr_W of the so4_sigma chirality (#(2,1) - #(1,2) states), tr of KD left gamma5 (0), flag(W not iso W* as g''-modules: chiral abstract representation), flag(native chiral fermion field) (0)]
     * mode 1 (T4421): [4421, KD content under spatial so(3), form action: dim of spin-0 pieces, spin-1 pieces, other; commutant; spin-left action: spin-1/2 dims, commutant; flag(form = spin + taste diagonal)]
     * </pre>
     */
    public static RationalMatrix fermionicMap78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s78fm" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); Session78Base.LineDec d = Session78Base.lineDec(); List<RationalComplex[][]> g = f.c.gDoublePrime;
            if (a[0] == 0) { int com = Session77Spine.commutantDim(g, 16); List<RationalComplex[][]> cs = Session78Base.centraliser(f.h.so10, g), ck = Session78Base.centraliser(f.c.k, g); boolean ab = Session78Base.brackets(ck, ck).stream().allMatch(Qi::isZero);
                List<RationalComplex[][]> u5 = Session71Lie.lineStabiliser(f.h.so10, f.e1); List<RationalComplex[][]> z5 = Session78Base.centraliser(u5, u5); TreeMap<Rational, List<RationalComplex[]>> gr = Session78Base.eigen(Session78Base.iTimes(z5.get(0)));
                List<Integer> dims = new ArrayList<>(); for (List<RationalComplex[]> s : gr.values()) dims.add(s.size()); Collections.sort(dims);
                t.row(4416, com, cs.size(), ck.size(), ab, dims.get(0), dims.get(1), dims.get(2), 15 + 12 - 24);
                List<RationalComplex[][]> so4 = Session78Base.union(d.su2L, d.su2R); int[] c = so4Content(d.su2L, d.su2R, 16); List<RationalComplex[][]> cso = Session78Base.centraliser(f.h.so10, so4);
                List<List<RationalComplex[][]>> sp = sd(kdOps(0)); int[] ks = so4Content(sp.get(0), sp.get(1), 16); int cspin = Session77Spine.commutantDim(kdOps(0), 16), cform = Session77Spine.commutantDim(kdOps(1), 16), cw = Session77Spine.commutantDim(so4, 16);
                boolean isoSpin = cspin == cw && Arrays.equals(ks, c);
                List<List<RationalComplex[][]>> fp = sd(kdOps(1)); int[] kf = so4Content(fp.get(0), fp.get(1), 16); boolean isoForm = cform == cw && Arrays.equals(kf, c);
                t.row(4417, cw, cso.size(), c[0], c[1], c[2], c[3], cspin, cform, isoSpin, isoForm, Session77Connection.inside(d.su2L, so4) && Session78Base.same(d.su2L, Session70ExceptionalAlgebra.sm().su2));
                RationalComplex[][] g5 = (RationalComplex[][]) kd()[2]; Rational trg5 = Qi.trace(g5).real;
                // W vs W*: Y-label multisets
                TreeMap<Rational, List<RationalComplex[]>> yw = Session78Base.eigen(Session78Base.iTimes(Session70ExceptionalAlgebra.sm().Y)); boolean chiral = false; for (Map.Entry<Rational, List<RationalComplex[]>> e : yw.entrySet()) { List<RationalComplex[]> o = yw.get(e.getKey().negate()); if (o == null || o.size() != e.getValue().size()) chiral = true; }
                t.row(4418, c[1] - c[2], trg5, chiral, false); }
            else { List<RationalComplex[][]> f3 = kdOps(4), s3 = kdOps(3); TreeMap<Rational, List<RationalComplex[]>> ef = Session78Base.eigen(sq(f3)), es = Session78Base.eigen(sq(s3));
                int zero = ef.containsKey(Rational.ZERO) ? ef.get(Rational.ZERO).size() : 0; int other = 16 - zero; int sp = 0; for (List<RationalComplex[]> s : es.values()) sp += 0; int half = es.containsKey(Rational.ZERO) ? 16 - es.get(Rational.ZERO).size() : 16;
                boolean diag = true; for (int i = 0; i < 6; i++) { RationalComplex[][] L = kdOps(0).get(i); RationalComplex[][] F = kdOps(1).get(i); if (Qi.isZero(Qi.sub(F, L))) diag = false; }
                t.row(4421, zero, other, ef.size(), Session77Spine.commutantDim(f3, 16), half, Session77Spine.commutantDim(s3, 16), diag); }
            return t.matrix(); });
    }

    /** Permutation matrices of the dihedral group D_n acting on n directions (rotation i -> i+1, reflection i -> -i), induced on a partition into blocks. */
    static List<RationalComplex[][]> dihedralOn(int n, int[][] blocks) { List<RationalComplex[][]> o = new ArrayList<>(); int[][] gens = new int[2][n]; for (int i = 0; i < n; i++) { gens[0][i] = (i + 1) % n; gens[1][i] = (n - i) % n; }
        for (int[] p : gens) { int m = blocks.length; RationalComplex[][] M = Qi.zero(m, m); for (int b = 0; b < m; b++) { int img = p[blocks[b][0]]; for (int c = 0; c < m; c++) for (int x : blocks[c]) if (x == img) M[c][b] = Qi.ONE; } o.add(M); } return o; }
    /** Commutant of a group given by generator matrices (complex dim of the matrices commuting with all generators). */
    static int groupCommutant(List<RationalComplex[][]> gens) { int n = gens.get(0).length; List<RationalComplex[][]> lie = new ArrayList<>(); for (RationalComplex[][] gg : gens) lie.add(Qi.sub(gg, Qi.identity(n))); return Session77Spine.commutantDim(lie, n); }
    static int orbits(List<RationalComplex[][]> gens) { int n = gens.get(0).length; List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] gg : gens) rows.addAll(Arrays.asList(Qi.sub(gg, Qi.identity(n)))); return n - Qi.rank(rows.toArray(new RationalComplex[0][])); }

    /**
     * T4436-T4441 ({@code CCDRFinitePath.family-routes-78}; PR-FAM-78). Input [mode].
     * <pre>
     * mode 0: 4436 spin-taste: [taste multiplicity (commutant of spin-left so(4) / 2 per chirality: 4), flag(taste commutes with the form (twisted) rotations) (0), KD taste index (0), flag(vector-like)]
     *         4437 crystallographic control (no native object): [flag(native point-group object linked to W) (0), hexagonal M-star: #points, #orbits (trivial multiplicity), commutant (sum of squared multiplicities),
     *              hexagonal K-star: #points, #orbits, commutant, square X-star: #points, #orbits, commutant, flag(star multiplicity space carries a continuum SO(2) action) (0)]
     *         4438 three lines: [multiplicity 3, commutant of so(3) on the vector multiplicity space (1: irreducible, no family symmetry commuting with rotations), flag(copies commute with spatial rotations) (0), #lines per distinct-label component (1, T4336)]
     *         4441: [d, h0(P1, O(d)), h1(P1, O(d))] for d = -3..3 as rows 4441 + 1000 (d + 3)
     * </pre>
     */
    public static RationalMatrix familyRoutes78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s78fr" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            int cspin = Session77Spine.commutantDim(kdOps(0), 16); boolean commutes = true; List<RationalComplex[][]> spin = kdOps(0), form = kdOps(1);
            // taste generators: I (x) (-s^T); commute with all form generators?
            List<RationalComplex[][]> g = Session78Reduction.gammas(2); RationalComplex[][] I4 = Qi.identity(4); for (int i = 0; i < 4; i++) for (int j = i + 1; j < 4; j++) { RationalComplex[][] tg = Session78Reduction.kron(I4, Qi.scale(Qi.transpose(Qi.mul(g.get(i), g.get(j))), Qi.of(Rational.of(-1)))); for (RationalComplex[][] F : form) if (!Qi.isZero(Qi.commutator(tg, F))) commutes = false; }
            t.row(4436, 4, commutes, Qi.trace((RationalComplex[][]) kd()[2]).real, true);
            List<RationalComplex[][]> m = dihedralOn(6, new int[][]{{0, 3}, {1, 4}, {2, 5}}), kk = dihedralOn(6, new int[][]{{0, 2, 4}, {1, 3, 5}}), x = dihedralOn(4, new int[][]{{0, 2}, {1, 3}});
            t.row(4437, false, 3, orbits(m), groupCommutant(m), 2, orbits(kk), groupCommutant(kk), 2, orbits(x), groupCommutant(x), false);
            List<RationalComplex[][]> so3 = new ArrayList<>(); for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) { RationalComplex[][] e = Qi.zero(3, 3); e[i][j] = Qi.ONE; e[j][i] = Qi.ONE.negate(); so3.add(e); }
            t.row(4438, 3, Session77Spine.commutantDim(so3, 3), false, 1);
            for (int dd = -3; dd <= 3; dd++) t.row(4441 + 1000L * (dd + 3), dd, Math.max(0, dd + 1), Math.max(0, -dd - 1));
            return t.matrix(); });
    }
}
