package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 79 Block D (T4561-T4585): SEL-B and its strict relation to X22-BG / X20 (PR-SELB-1), the normal carrier N_e = W / T_e C under SEL-B,
 * S9-ALG (little group, orbit, coset directions, derived charge; PR-S9A-1), S11-ALG inventory, and the Yukawa invariant spaces
 * Hom_g''(W (x) W (x) N_e, C) and with the conjugate carrier, split into Sym / Lambda parts (PR-YUK-1). Structural mode: no coefficients, no masses.
 */
public final class Session79Carrier {
    private Session79Carrier() {}

    /** Sectors of a g''-module: joint eigenspaces of (C_su3, C_su2L, -iY) as [label(C3, CL, 6y), basis]. */
    @SuppressWarnings("unchecked")
    static List<Object[]> sectors(List<RationalComplex[][]> su3, List<RationalComplex[][]> su2, RationalComplex[][] Y, int n) { Session78Base.LineDec d = Session78Base.lineDec();
        List<RationalComplex[][]> ops = Arrays.asList(Session78Base.casimir(d.su3, su3), Session78Base.casimir(d.su2L, su2), Session78Base.iTimes(Y)); List<Object[]> o = new ArrayList<>();
        for (Object[] p : Session78Base.joint(ops, n)) { Rational[] e = (Rational[]) p[0]; o.add(new Object[]{new Rational[]{e[0], e[1], e[2].multiply(Rational.of(6))}, p[1]}); } return o; }
    static List<RationalComplex[][]> gW() { return F().c.gDoublePrime; }
    /** g'' action on N_e = W / T_e C (induced quotient action), 5 x 5. */
    static List<RationalComplex[][]> gN() { return Session78Base.memo("s79gN", () -> Session78Carrier.quotient(gW(), Session78Carrier.tangent(F().e1), 16)); }
    static List<RationalComplex[][]> gNbar() { return Session77Connection.dual(gN()); }
    /** Coordinates of g'' generators' named sub-blocks in the quotient: su3, su2L, Y via the same quotient construction. */
    static List<RationalComplex[][]> q(List<RationalComplex[][]> ops) { return Session78Carrier.quotient(ops, Session78Carrier.tangent(F().e1), 16); }

    /**
     * T4561-T4569, T4573 ({@code CCDRFinitePath.selb-normal-79}; PR-SELB-1, PR-S9A-1). Input [mode].
     * <pre>
     * mode 0 (T4561-T4565): exhaustive feature-model check of the schema clauses (internal module W/A0/k, statistics, Lorentz type scalar/spinor/vector, background A1/pure/impure, normal fluctuations, matter none/X-TENSOR):
     *         [4561, #feature models, flag(SEL-B => X22-BG), flag(SEL-B and X-TENSOR => X20), flag(SEL-B => X20) (0), #models of X22-BG and X20 and A1 and not SEL-B (> 0: strict), flag(every such model violates only the Lorentz-scalar clause),
     *          dim Hom_Lorentz((1/2,0), (0,0)) (0), dim Hom_Lorentz((1/2,0), (1/2,1/2)) (0), flag(SEL-B selector and X-TENSOR matter non-isomorphic as Lorentz x g'' modules)]
     * mode 1 (T4562, T4567-T4569): [4562, dim T_e1 C (11), dim N_e (5), #g'' sectors of N_e, dim End_g''(N_e) (2), #rank-2 g''-equivariant idempotents (1), flag(N_e has the same g'' character as the L + d^c sectors of W)]
     *         14562 + 10000 j: sectors of N_e [C3, CL, 6y, dim]
     * mode 2 (T4564, T4573): [4564, dim Stab_g''(v) for v in the doublet (9), flag(su3 inside), dim centre of the stabiliser (1), dim [stab, stab] (8), dim Stab_g''([v]) (10), real orbit dim (3), flag(single orbit on the unit sphere S^3: orbit dim = 3 and G'' compact connected),
     *         #coset directions (3), #charged coset directions (2: ad Q eigenvalues +-1), #neutral coset directions (1), flag(Q in span(su2L, Y))]
     *         14573 + 10000 j: Q spectrum on W [3 Q, multiplicity] (Q normalised to 1 on the colour-singlet su2 singlet with 6y = 6)
     * mode 3 (T4565): S11-ALG inventory [4565, #sectors of N_e + q(e1, W), flag(native g''-equivariant doublet / triplet separation: unique doublet projector), flag(companions inventoried: triplet with 6y = 2), flag(no mass ordering claimed) (1), flag(S11-ALG satisfied under SEL-B on P7)]
     * </pre>
     */
    public static RationalMatrix selbNormal79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s79sb" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); Session78Base.LineDec d = Session78Base.lineDec(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm();
            if (a[0] == 0) { int n = 0, strict = 0; boolean i1 = true, i2 = true, i3 = true, only = true;
                for (int mod = 0; mod < 3; mod++) for (int stat = 0; stat < 2; stat++) for (int lor = 0; lor < 3; lor++) for (int bg = 0; bg < 3; bg++) for (int nf = 0; nf < 2; nf++) for (int mat = 0; mat < 2; mat++) { n++;
                    boolean selb = mod == 0 && stat == 0 && lor == 0 && bg == 0 && nf == 1, x22 = mod == 0 && stat == 0 && bg <= 1 && nf == 1, xt = mat == 1, x20 = stat == 0 && mat == 1, a1 = bg == 0;
                    if (selb && !x22) i1 = false; if (selb && xt && !x20) i2 = false; if (selb && !x20) i3 = false;
                    if (x22 && x20 && a1 && !selb) { strict++; if (lor == 0) only = false; } }
                int h1 = Session79Fermion.homDim(Session79Fermion.lorentz(1, 0), Session79Fermion.lorentz(0, 0)), h2 = Session79Fermion.homDim(Session79Fermion.lorentz(1, 0), Session79Fermion.lorentz(1, 1));
                t.row(4561, n, i1, i2, i3, strict, only, h1, h2, h1 == 0); }
            else if (a[0] == 1) { List<RationalComplex[]> T = Session78Carrier.tangent(f.e1); List<Object[]> sec = sectors(q(d.su3), q(d.su2L), q(Collections.singletonList(sm.Y)).get(0), 16 - T.size());
                int com = Session77Spine.commutantDim(gN(), 16 - T.size()); List<Object[]> ws = sectors(d.su3, d.su2L, sm.Y, 16); Map<String, Integer> nC = new TreeMap<>(), wC = new TreeMap<>();
                for (Object[] p : sec) nC.merge(Arrays.toString((Rational[]) p[0]), ((List<?>) p[1]).size(), Integer::sum);
                for (Object[] p : ws) { Rational[] e = (Rational[]) p[0]; if (e[2].equals(Rational.of(-3)) || e[2].equals(Rational.of(2))) wC.merge(Arrays.toString(e), ((List<?>) p[1]).size(), Integer::sum); }
                t.row(4562, T.size(), 16 - T.size(), sec.size(), com, com == 2 ? 1 : 0, nC.equals(wC));
                int j = 0; for (Object[] p : sec) { Rational[] e = (Rational[]) p[0]; t.row(14562 + 10000 * j++, e[0], e[1], e[2], ((List<?>) p[1]).size()); } }
            else if (a[0] == 2) { List<RationalComplex[][]> g = gW(); List<Object[]> ws = sectors(d.su3, d.su2L, sm.Y, 16); RationalComplex[] vv = null, ec = null;
                for (Object[] p : ws) { Rational[] e = (Rational[]) p[0]; @SuppressWarnings("unchecked") List<RationalComplex[]> S = (List<RationalComplex[]>) p[1]; if (e[0].signum() == 0 && e[1].signum() != 0) vv = S.get(0); if (e[0].signum() == 0 && e[1].signum() == 0 && e[2].equals(Rational.of(6))) ec = S.get(0); }
                need(vv != null && ec != null, "doublet and e^c sectors");
                List<RationalComplex[][]> st = Session71Lie.vectorStabiliser(g, vv), ray = Session71Lie.lineStabiliser(g, vv); List<RationalComplex[][]> z = Session78Base.centraliser(st, st), der = Session78Base.basisOf(Session78Base.brackets(st, st));
                RationalComplex[][] Qg = z.get(0); Rational qe = Session78Reduction.evOf(Qg, ec); Qg = Qi.scale(Qg, Rational.ONE.divide(qe));
                // ad Q on g'' (complexified): spectrum of -i ad Q
                int n = g.size(); RationalComplex[][] A = Qi.zero(n, n); for (int c = 0; c < n; c++) { Rational[] co = Session78Base.coords(g, Qi.commutator(Qg, g.get(c))); for (int i = 0; i < n; i++) A[i][c] = Qi.of(co[i]); }
                TreeMap<Rational, List<RationalComplex[]>> es = Session78Base.eigen(Session78Base.iTimes(A)); int charged = 0, neutral = 0; for (Map.Entry<Rational, List<RationalComplex[]>> e : es.entrySet()) if (e.getKey().signum() != 0) charged += e.getValue().size(); else neutral += e.getValue().size();
                int coset = dim(g) - dim(st); int neutralCoset = coset - charged;
                t.row(4564, dim(st), Session77Connection.inside(d.su3, st), dim(z), dim(der), dim(ray), Session71Lie.orbitTangent(g, vv), Session71Lie.orbitTangent(g, vv) == 3, coset, charged, neutralCoset, Session78Base.inSpan(Session78Base.union(d.su2L, Collections.singletonList(sm.Y)), Qg));
                TreeMap<Rational, List<RationalComplex[]>> qs = Session78Base.eigen(Session78Base.iTimes(Qg)); int j = 0; for (Map.Entry<Rational, List<RationalComplex[]>> e : qs.entrySet()) t.row(14573 + 10000 * j++, e.getKey().multiply(Rational.of(3)), e.getValue().size()); }
            else { List<RationalComplex[]> T = Session78Carrier.tangent(f.e1); List<Object[]> sec = sectors(q(d.su3), q(d.su2L), q(Collections.singletonList(sm.Y)).get(0), 16 - T.size()); int com = Session77Spine.commutantDim(gN(), 16 - T.size());
                boolean trip = false, db = false; for (Object[] p : sec) { Rational[] e = (Rational[]) p[0]; if (e[0].signum() != 0 && e[1].signum() == 0 && e[2].equals(Rational.of(2))) trip = true; if (e[0].signum() == 0 && e[1].signum() != 0) db = true; }
                t.row(4565, sec.size() + 1, com == 2 && db, trip, true, com == 2 && db && trip); }
            return t.matrix(); });
    }

    // ---------- Yukawa invariants ----------
    static RationalComplex[][] kron(RationalComplex[][] A, RationalComplex[][] B) { int a = A.length, b = B.length; RationalComplex[][] o = Qi.zero(a * b, a * b);
        for (int i = 0; i < a; i++) for (int j = 0; j < a; j++) if (!Qi.isZero(A[i][j])) for (int k = 0; k < b; k++) for (int l = 0; l < b; l++) if (!Qi.isZero(B[k][l])) o[i * b + k][j * b + l] = A[i][j].multiply(B[k][l]); return o; }
    /** Invariants of g'' in S1 (x) S2 (x) N given restricted generator lists; optionally restricted to the swap-symmetric (+1) or antisymmetric (-1) part when S1 = S2. */
    static int invariants(List<RationalComplex[][]> r1, List<RationalComplex[][]> r2, List<RationalComplex[][]> rN, int sym) { int d1 = r1.get(0).length, d2 = r2.get(0).length, dn = rN.get(0).length, D = d1 * d2 * dn; List<RationalComplex[]> rows = new ArrayList<>();
        for (int g = 0; g < r1.size(); g++) { RationalComplex[][] X = Qi.add(Qi.add(kron(kron(r1.get(g), Qi.identity(d2)), Qi.identity(dn)), kron(kron(Qi.identity(d1), r2.get(g)), Qi.identity(dn))), kron(Qi.identity(d1 * d2), rN.get(g))); rows.addAll(Arrays.asList(X)); }
        if (sym != 0) for (int i = 0; i < d1; i++) for (int j = 0; j < d2; j++) for (int k = 0; k < dn; k++) { RationalComplex[] row = Qi.zeros(D); int p = (i * d2 + j) * dn + k, q = (j * d2 + i) * dn + k; if (p == q) { if (sym < 0) { row[p] = Qi.ONE; rows.add(row); } continue; } row[p] = Qi.ONE; row[q] = sym > 0 ? Qi.of(-1, 0) : Qi.ONE; rows.add(row); }
        return D - Qi.rank(rows.toArray(new RationalComplex[0][])); }

    /**
     * T4563, T4570-T4572 ({@code CCDRFinitePath.yukawa-space-79}; PR-YUK-1). Input [mode].
     * <pre>
     * mode 0: [4563, dim Hom_g''(W W N_e, C), Sym part, Lambda part, dim Hom_g''(W W Nbar_e, C), Sym part, Lambda part, flag(q symmetric: the so10 map W W -> A0 lies in Sym), flag(Lorentz Weyl Yukawas use the Sym part: Sym dims nonzero for both carriers)]
     *         14563 + 10000 j: contributing sector pairs [carrier (0 = N, 1 = Nbar), 6y_i, 6y_j, dim C3_i, dim CL_i... encoded as (C3_i, CL_i, 6y_i, C3_j, CL_j, 6y_j, dim invariants in S_i S_j carrier)] for i <= j
     * </pre>
     */
    public static RationalMatrix yukawaSpace79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s79yk", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session78Base.LineDec d = Session78Base.lineDec(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); List<RationalComplex[][]> g = gW();
            List<Object[]> ws = sectors(d.su3, d.su2L, sm.Y, 16); int ns = ws.size(); List<List<RationalComplex[][]>> rs = new ArrayList<>(); List<Rational[]> lab = new ArrayList<>();
            for (Object[] p : ws) { @SuppressWarnings("unchecked") List<RationalComplex[]> S = (List<RationalComplex[]>) p[1]; rs.add(Session78Carrier.restrict(g, S)); lab.add((Rational[]) p[0]); }
            Session79Group.Data D = Session79Group.data(); int[] tot = new int[6]; List<Object[]> rowsOut = new ArrayList<>();
            for (int car = 0; car < 2; car++) { List<RationalComplex[][]> rN = car == 0 ? gN() : gNbar();
                for (int i = 0; i < ns; i++) for (int j = i; j < ns; j++) { // hypercharge pre-filter: Y_i + Y_j + Y(carrier piece) = 0 possible
                    int dij = invariants(rs.get(i), rs.get(j), rN, 0); if (dij == 0) continue;
                    if (i == j) { int s = invariants(rs.get(i), rs.get(i), rN, 1), l = invariants(rs.get(i), rs.get(i), rN, -1); tot[3 * car] += dij; tot[3 * car + 1] += s; tot[3 * car + 2] += l; }
                    else { tot[3 * car] += 2 * dij; tot[3 * car + 1] += dij; tot[3 * car + 2] += dij; }
                    Rational[] li = lab.get(i), lj = lab.get(j); rowsOut.add(new Object[]{car, li[0], li[1], li[2], lj[0], lj[1], lj[2], dij}); } }
            boolean qs = true; List<RationalComplex[]> w = Session79Selection.W(); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) if (!Qi.equal(B(w.get(i), w.get(j)), B(w.get(j), w.get(i)))) qs = false;
            t.row(4563, tot[0], tot[1], tot[2], tot[3], tot[4], tot[5], qs, tot[1] > 0 && tot[4] > 0);
            int j = 0; for (Object[] r : rowsOut) t.row(14563 + 10000 * j++, r);
            return t.matrix(); });
    }
}
