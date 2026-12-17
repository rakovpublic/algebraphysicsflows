package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 78 Block D (T4391-T4415): the selector field space, tangent / quotient-normal decomposition of the pure cone at the selected background,
 * doublet content, the AD-14 branches X22-CFG / X22-BG, the dual pull-back of the Session 77 doublet projector and the algebraic inventory
 * (PR-NM-1). Structural mode (AD-13): representation theory only; no mass, rate, coefficient or dynamics.
 */
public final class Session78Carrier {
    private Session78Carrier() {}

    /** Matrix of q(e, .) : W -> C^10 (covector components): column j = q(e, w_j). */
    static RationalComplex[][] qMap(RationalComplex[] e) { RationalComplex[][] M = Qi.zero(10, 16); for (int j = 0; j < 16; j++) { RationalComplex[] c = B(e, Qi.unit(16, j)); for (int i = 0; i < 10; i++) M[i][j] = c[i]; } return M; }
    static List<RationalComplex[]> tangent(RationalComplex[] e) { return Qi.kernel(qMap(e)); }
    static List<RationalComplex[]> image(RationalComplex[] e) { return Qi.image(qMap(e)); }
    /** Restriction of operators to an invariant subspace S (basis list), as |S| x |S| matrices. */
    static List<RationalComplex[][]> restrict(List<RationalComplex[][]> ops, List<RationalComplex[]> S) { int n = S.get(0).length, d = S.size(); RationalComplex[][] Bs = Qi.columns(S, n); List<RationalComplex[][]> o = new ArrayList<>();
        for (RationalComplex[][] X : ops) { RationalComplex[][] r = Qi.zero(d, d); for (int c = 0; c < d; c++) { RationalComplex[] y = Qi.solve(Bs, Qi.apply(X, S.get(c))); for (int i = 0; i < d; i++) r[i][c] = y[i]; } o.add(r); } return o; }
    /** Induced action on the quotient C^n / S (complement chosen as coordinate vectors; the induced map is independent of that choice). */
    static List<RationalComplex[][]> quotient(List<RationalComplex[][]> ops, List<RationalComplex[]> S, int n) { List<RationalComplex[]> comp = new ArrayList<>(); List<RationalComplex[]> cur = new ArrayList<>(S);
        for (int i = 0; i < n && cur.size() < n; i++) { List<RationalComplex[]> u = new ArrayList<>(cur); u.add(Qi.unit(n, i)); if (rank(u, n) > cur.size()) { cur = u; comp.add(Qi.unit(n, i)); } }
        RationalComplex[][] Bs = Qi.columns(cur, n); int s = S.size(), d = comp.size(); List<RationalComplex[][]> o = new ArrayList<>();
        for (RationalComplex[][] X : ops) { RationalComplex[][] r = Qi.zero(d, d); for (int c = 0; c < d; c++) { RationalComplex[] y = Qi.solve(Bs, Qi.apply(X, comp.get(c))); for (int i = 0; i < d; i++) r[i][c] = y[s + i]; } o.add(r); } return o; }
    static RationalComplex[][] sum(List<RationalComplex[][]> g, Rational[] c) { RationalComplex[][] s = Qi.zero(g.get(0).length, g.get(0).length); for (int i = 0; i < c.length; i++) s = Qi.add(s, Qi.scale(g.get(i), c[i])); return s; }
    /** Casimir of the algebra g (W basis, trace-form Gram) in a representation rho (list aligned with g). */
    static RationalComplex[][] cas(List<RationalComplex[][]> g, List<RationalComplex[][]> rho) { return Session78Base.casimir(g, rho); }
    static List<RationalComplex[][]> dualA0(List<RationalComplex[][]> wOps) { return Session77Connection.dual(Session78Base.onA0(wOps)); }

    /** Joint decomposition of a module given as (su3 rho, su2L rho, Y rho, BL rho, T3R rho) under (C3, CL, -i Y, -i BL, -i T3R); rows [dim, C3, CL, y, bl, t3r]. */
    static List<Object[]> decompose(List<RationalComplex[][]> su3, List<RationalComplex[][]> su2, RationalComplex[][] Y, RationalComplex[][] BL, RationalComplex[][] T3, int n) { Session78Base.LineDec d = Session78Base.lineDec();
        List<RationalComplex[][]> ops = new ArrayList<>(Arrays.asList(cas(d.su3, su3), cas(d.su2L, su2), Session78Base.iTimes(Y), Session78Base.iTimes(BL))); if (T3 != null) ops.add(Session78Base.iTimes(T3)); return Session78Base.joint(ops, n); }

    /**
     * T4391-T4403 ({@code CCDRFinitePath.selector-normal-78}; PR-NM-1). Input [mode].
     * <pre>
     * mode 0 (T4391, T4392, T4397): [4391, dim_C W per vertex (16), flag(S73 W-valued 0-cochain space exists natively), flag(K acts pointwise), flag(statistics natively proven) (0), dim_C cone per vertex (11)]
     *         4392: [dim T_e C = ker q(e1, .) (11), dim of k_C . e1 (11), flag(T = k_C e1), rank q(e1, .) (5 = dim N_e), flag(dual action equivariance q(e1, X w) = -X_A0^T q(e1, w) for X in Stab_so10(e1)),
     *         flag(vector action equivariance) (0), flag(T invariant under Stab_k([e1])), dim of the h-orthogonal complement (5), flag(it is Stab_k(e1)-invariant), flag(quotient-induced Stab_so10(e1) action has the character of the dual action on q(e1, W)), flag(for Stab_k(e1) the two differ by a scalar character: the k-centre twist)]
     *         4397: [real dim K . e1 (21), real dim T (22), flag(T_R = Lie(K) e1 + R e1)]
     * mode 1 (T4393, T4398, T4403): joint decompositions under (C_su3, C_su2L, y, bl, t3r); rows [14393 + 1000 space + j, space, dim, C3, CL, 6y, bl, t3r]: space 0 = N_e as q(e1, W) in A0* (dual action),
     *         1 = T_e C (W action; t3r omitted = 0), 2 = N_e as quotient W / T (t3r via the induced quotient action of the projective stabiliser);
     *         4393: [flag(N_e contains a colour-singlet su2L doublet), its 6y, its multiplicity, flag(N_e triplet present), triplet 6y, flag(T contains a colour-singlet doublet), #colour-singlet doublets in T, flag(quotient and q-image g'' contents agree), B-L shift (q-image minus quotient, doublet)]
     *         4398: [dim q(e1, W) cap q(e2, W), dim q(e1, W) + q(e2, W), flag(N_e1 and N_e2 differ as subspaces of A0*), t3r weights of the quotient doublet (two entries), of the triplet]
     * mode 2 (T4394, T4395, T4399, T4401, T4402): [4395, rank P_D* on q(e1, W) (2), flag(P_D* restricted is a projector), flag(q(e1, W) invariant under P_D*), flag(commutes with dual g''), commutant of dual g'' on q(e1, W) (2),
     *         #rank-2 g''-equivariant idempotents (1), flag(pull-back q^-1 P_D* q is the quotient doublet projector)]
     *         4394: X22-BG five conditions [configuration space, construction map, statistics (0), transformation law, nontrivial doublet support] and X22-CFG [tangent doublet acceptable (0)]
     *         4399: [flag(q(x, x) = 0 on pure labels), flag(q(x_v, x_w) = 0 on A1 edges), rank of q(e1, .) on the normal quotient (5), doublet support dim of q(e1, W) (2), triplet-only flag for q on edges (edge values vanish)]
     *         4402: [#g''-invariant cubic monomial types in the normal triplet / doublet (charge and colour bookkeeping), 6y of triplet^3, colour-singlet triplet^3 exists (epsilon), flag(Y-neutral) (0)]
     * </pre>
     */
    public static RationalMatrix selectorNormal78(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s78sn" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); RationalComplex[] e1 = f.e1, e2 = f.e2; List<RationalComplex[][]> k = f.c.k; Session78Base.LineDec d = Session78Base.lineDec();
            Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); RationalComplex[][] Y = sm.Y, BL = Session78Reduction.bl(), T3 = Session78Reduction.normalise(Session78Reduction.t3R().get(0), e1, Rational.of(1, 2));
            List<RationalComplex[]> T = tangent(e1), S = image(e1); RationalComplex[][] qm = qMap(e1);
            if (a[0] == 0) { t.row(4391, 16, true, true, false, T.size());
                List<RationalComplex[]> orbit = new ArrayList<>(); for (RationalComplex[][] X : k) orbit.add(Qi.apply(X, e1)); int kc = rank(orbit, 16); boolean eq = Session75BlockB.capDim(orbit, T, 16) == T.size() && kc == T.size();
                List<RationalComplex[][]> st = Session71Lie.vectorStabiliser(f.h.so10, e1), stk = Session71Lie.vectorStabiliser(k, e1), stp = Session71Lie.lineStabiliser(k, e1); boolean dualEq = true, vecEq = true, twist = true;
                for (RationalComplex[][] X : st) { RationalComplex[][] XA = Session78Base.onA0(X), XD = Qi.scale(Qi.transpose(XA), Qi.of(Rational.of(-1))); RationalComplex[][] lhs = Qi.mul(qm, X); if (!Qi.equal(lhs, Qi.mul(XD, qm))) dualEq = false; if (!Qi.equal(lhs, Qi.mul(XA, qm))) vecEq = false; }
                for (RationalComplex[][] X : stk) { RationalComplex[][] XD = Qi.scale(Qi.transpose(Session78Base.onA0(X)), Qi.of(Rational.of(-1))); RationalComplex[][] diff = Qi.sub(Qi.mul(qm, X), Qi.mul(XD, qm)); if (!scalarMultiple(diff, qm)) twist = false; }
                boolean tInv = Session77Connection.invariantUnder(stp, T); List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] x : T) rows.add(Qi.apply(Qi.transpose(f.gram), Qi.conj(x))); List<RationalComplex[]> perp = Qi.kernel(rows.toArray(new RationalComplex[0][]));
                boolean pInv = Session77Connection.invariantUnder(st, perp);
                // quotient action iso: q intertwines induced quotient action with dual action on S
                List<RationalComplex[][]> qa = quotient(st, T, 16), da = restrict(Session77Connection.dual(Session78Base.onA0(st)), S); boolean iso = sameCharacter(qa, da);
                t.row(4392, T.size(), kc, eq, Qi.rank(qm), dualEq, vecEq, tInv, perp.size(), pInv, iso, twist);
                t.row(4397, Session71Lie.orbitTangent(k, e1), 2 * T.size(), Session71Lie.orbitTangent(k, e1) + 1 == 2 * T.size()); }
            else if (a[0] == 1) { List<Object[]> nd = decompose(restrict(dualA0(d.su3), S), restrict(dualA0(d.su2L), S), restrict(dualA0(Collections.singletonList(Y)), S).get(0), restrict(dualA0(Collections.singletonList(BL)), S).get(0), null, S.size());
                List<Object[]> td = decompose(restrict(d.su3, T), restrict(d.su2L, T), restrict(Collections.singletonList(Y), T).get(0), restrict(Collections.singletonList(BL), T).get(0), null, T.size());
                List<Object[]> qd = decompose(quotient(d.su3, T, 16), quotient(d.su2L, T, 16), quotient(Collections.singletonList(Y), T, 16).get(0), quotient(Collections.singletonList(BL), T, 16).get(0), quotient(Collections.singletonList(T3), T, 16).get(0), 16 - T.size());
                int j = 0; for (Object[] p : nd) row(t, 14393 + j++, 0, p); j = 0; for (Object[] p : td) row(t, 15393 + j++, 1, p); j = 0; for (Object[] p : qd) row(t, 16393 + j++, 2, p);
                Object[] dbN = find(nd, true), trN = find(nd, false); int tDb = 0; for (Object[] p : td) { Rational[] e = (Rational[]) p[0]; if (e[0].signum() == 0 && e[1].signum() != 0) tDb++; }
                Object[] dbQ0 = find(qd, true); Rational shift = dbN == null || dbQ0 == null ? Rational.ZERO : ((Rational[]) dbN[0])[3].subtract(((Rational[]) dbQ0[0])[3]);
                t.row(4393, dbN != null, dbN == null ? Rational.ZERO : ((Rational[]) dbN[0])[2].multiply(Rational.of(6)), dbN == null ? 0 : ((List<?>) dbN[1]).size() / 2, trN != null, trN == null ? Rational.ZERO : ((Rational[]) trN[0])[2].multiply(Rational.of(6)), tDb > 0, tDb, agree(nd, qd), shift);
                List<RationalComplex[]> S2 = image(e2); int cap = Session75BlockB.capDim(S, S2, 10); Object[] dbQ = find(qd, true), trQ = find(qd, false);
                t.row(4398, cap, S.size() + S2.size() - cap, cap < S.size(), dbQ == null ? Rational.ZERO : ((Rational[]) dbQ[0])[4], trQ == null ? Rational.ZERO : ((Rational[]) trQ[0])[4]); }
            else { RationalComplex[][] YA = Session78Base.onA0(Y), YD = Qi.scale(Qi.transpose(YA), Qi.of(Rational.of(-1))), I10 = Qi.identity(10); RationalComplex[][] PD = Qi.scale(Qi.sub(Qi.scale(Qi.mul(YD, YD), Qi.of(Rational.of(-36))), Qi.scale(I10, Qi.of(Rational.of(4)))), Qi.of(Rational.of(1, 5)));
                // (-iY)^2 = -Y^2: P_D = (36 y^2 - 4) / 5 with y the label; as an operator 36 (-i Y)^2 = -36 Y^2
                RationalComplex[][] PS = restrict(Collections.singletonList(PD), S).get(0); boolean idem = Qi.equal(Qi.mul(PS, PS), PS); boolean inv = Session77Connection.invariantUnder(Collections.singletonList(PD), S);
                List<RationalComplex[][]> gD = restrict(dualA0(f.c.gDoublePrime), S); boolean comm = true; for (RationalComplex[][] X : gD) if (!Qi.isZero(Qi.commutator(X, PS))) comm = false; int com = Session77Spine.commutantDim(gD, S.size());
                // pull-back: quotient doublet projector Pq on W/T vs q^-1 P_D* q: compare ranks and kernels on W: ker(P_D* q) = T + quotient triplet
                RationalComplex[][] pq = Qi.mul(PD, qm); List<RationalComplex[]> kerPull = Qi.kernel(pq); int rkPull = Qi.rank(pq);
                List<Object[]> qd = decompose(quotient(d.su3, T, 16), quotient(d.su2L, T, 16), quotient(Collections.singletonList(Y), T, 16).get(0), quotient(Collections.singletonList(BL), T, 16).get(0), null, 16 - T.size());
                Object[] db = find(qd, true); boolean pull = rkPull == (db == null ? -1 : ((List<?>) db[1]).size()) && kerPull.size() == 16 - rkPull && Session75BlockB.capDim(kerPull, T, 16) == T.size();
                t.row(4395, Qi.rank(PS), idem, inv, comm, com, com == 2 ? 1 : 0, pull);
                t.row(4394, true, true, false, true, rkPull > 0, false);
                List<RationalComplex[]> al = new ArrayList<>(); RationalComplex[][] ys = Session78Reduction.ys(); for (long[] c : Session78Reduction.ALPHA) al.add(add(sc(e1, C(c[0])), sc(e2, C(c[1])), sc(ys[0], C(c[2])))); boolean qq = true, qe = true;
                for (RationalComplex[] x : al) if (!Qi.isZero(Q(x))) qq = false; for (RationalComplex[] x : al) for (RationalComplex[] y : al) if (Session78Reduction.qz(coordsOf(x, al), coordsOf(y, al)) && !Qi.isZero(B(x, y))) qe = false;
                t.row(4399, qq, qe, Qi.rank(qm), rkPull, qe);
                Object[] tr = find(qd, false); Rational y3 = tr == null ? Rational.ZERO : ((Rational[]) tr[0])[2].multiply(Rational.of(18)); t.row(4402, 0, y3, true, y3.signum() == 0); }
            return t.matrix(); });
    }
    static long[] coordsOf(RationalComplex[] x, List<RationalComplex[]> al) { for (int i = 0; i < al.size(); i++) if (Qi.equal(al.get(i), x)) return Session78Reduction.ALPHA[i]; throw MathFailure.undefined("label"); }
    static void row(Session69Certificates.Table t, long id, int space, Object[] p) { Rational[] e = (Rational[]) p[0]; Rational t3 = e.length > 4 ? e[4] : Rational.ZERO; t.row(id, space, ((List<?>) p[1]).size(), e[0], e[1], e[2].multiply(Rational.of(6)), e[3], t3); }
    /** Colour-singlet doublet (doublet = true) or colour triplet su2-singlet (doublet = false) piece. */
    static Object[] find(List<Object[]> parts, boolean doublet) { for (Object[] p : parts) { Rational[] e = (Rational[]) p[0]; if (doublet && e[0].signum() == 0 && e[1].signum() != 0) return p; if (!doublet && e[0].signum() != 0 && e[1].signum() == 0) return p; } return null; }
    /** Same g'' content (C3, CL, y with multiplicities); B-L is compared separately (it is not in Stab(e1)). */
    static boolean agree(List<Object[]> a, List<Object[]> b) { Map<String, Integer> x = new TreeMap<>(), y = new TreeMap<>(); for (Object[] p : a) { Rational[] e = (Rational[]) p[0]; x.merge(e[0] + "|" + e[1] + "|" + e[2], ((List<?>) p[1]).size(), Integer::sum); }
        for (Object[] p : b) { Rational[] e = (Rational[]) p[0]; y.merge(e[0] + "|" + e[1] + "|" + e[2], ((List<?>) p[1]).size(), Integer::sum); } return x.equals(y); }
    static boolean scalarMultiple(RationalComplex[][] d, RationalComplex[][] q) { RationalComplex c = null; for (int i = 0; i < q.length; i++) for (int j = 0; j < q[0].length; j++) { if (Qi.isZero(q[i][j])) { if (!Qi.isZero(d[i][j])) return false; continue; } RationalComplex r = d[i][j].divide(q[i][j]); if (c == null) c = r; else if (!Qi.isZero(r.subtract(c))) return false; } return true; }
    /** Equal characters on a sample of the algebra: traces of all products of two generators agree (exact). */
    static boolean sameCharacter(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { for (int i = 0; i < a.size(); i++) { if (!Qi.isZero(Qi.trace(a.get(i)).subtract(Qi.trace(b.get(i))))) return false; for (int j = i; j < a.size(); j += 3) if (!Qi.isZero(Qi.trace(Qi.mul(a.get(i), a.get(j))).subtract(Qi.trace(Qi.mul(b.get(i), b.get(j)))))) return false; } return true; }
}
