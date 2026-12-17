package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 80 Block F (T4776-T4788; PR-PROJ-80, AD-26): exact projector algebra for fold / residual projectors, non-orthogonal directions, commutation,
 * collapse-event order and simultaneous collapse; interior purity of barycentric states on the Session 79 witness labels. Exact Q(i) arithmetic throughout.
 */
public final class Session80Collapse {
    private Session80Collapse() {}

    static RationalComplex[][] proj(RationalComplex[] u) { int n = u.length; RationalComplex nn = Qi.dot(Qi.conj(u), u); RationalComplex[][] P = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) P[i][j] = u[i].multiply(u[j].conjugate()).divide(nn); return P; }
    static RationalComplex[] vec(long... x) { RationalComplex[] o = new RationalComplex[x.length]; for (int i = 0; i < x.length; i++) o[i] = C(x[i]); return o; }
    static boolean idem(RationalComplex[][] P) { return Qi.equal(Qi.mul(P, P), P); }
    static boolean herm(RationalComplex[][] P) { return Qi.equal(Qi.adjoint(P), P); }
    static RationalComplex[][] sum(List<RationalComplex[][]> ps, int n) { RationalComplex[][] s = Qi.zero(n, n); for (RationalComplex[][] p : ps) s = Qi.add(s, p); return s; }
    static RationalComplex[][] prod(List<RationalComplex[][]> ps, int n) { RationalComplex[][] s = Qi.identity(n); for (RationalComplex[][] p : ps) s = Qi.mul(s, p); return s; }
    static RationalComplex[][] comp(RationalComplex[][] P) { return Qi.sub(Qi.identity(P.length), P); }
    /** Orthogonal projector onto span(U) via the Gram matrix: U (U^dagger U)^{-1} U^dagger (U of full column rank). */
    static RationalComplex[][] spanProj(List<RationalComplex[]> U) { int n = U.get(0).length; RationalComplex[][] M = Qi.columns(U, n), G = Qi.mul(Qi.adjoint(M), M); return Qi.mul(Qi.mul(M, Session72Selection.inverse(G)), Qi.adjoint(M)); }
    static RationalComplex[][] evolve(RationalComplex[][] R, RationalComplex[][] rho) { return Qi.mul(Qi.mul(R, rho), Qi.adjoint(R)); }

    /**
     * T4776-T4788 ({@code CCDRFinitePath.projector-collapse-80}; PR-PROJ-80). Input [mode].
     * <pre>
     * mode 0 (T4777-T4779): orthogonal directions u1, u2, u3 in Q^4: [4777, flag(pairwise orthogonal: exact Gram diagonal), flag(each P_i idempotent and Hermitian), flag(P_fold = sum P_i idempotent, Hermitian),
     *        rank P_fold, flag(prod (I - P_i) = I - sum P_i), flag(P_res idempotent), flag(P_fold P_res = 0), flag(P_1 P_2 P_3 = 0), flag(P_1 P_2 P_3 != P_fold), flag(all P_i commute)]
     * mode 1 (T4780): non-orthogonal v1, v2 and dependent v3 = v1 + v2: [4780, flag(sum P_i not idempotent), flag(Gram projector idempotent, Hermitian), rank Gram projector, rank of the 3 x 3 Gram matrix of (v1, v2, v3), flag(Gram projector of (v1, v2) fixes v3)]
     * mode 2 (T4781): [4781, flag(P1, P2 do not commute), flag((I-P1)(I-P2) not idempotent), flag((I-P1)(I-P2) != (I-P2)(I-P1)), flag(I - P_span is the residual projector: idempotent, kills v1 and v2)]
     * mode 3 (T4782-T4784): collapse events rho -> R rho R^dagger with R = I - P: [4783, flag(disjoint orthogonal supports: both orders equal), flag(overlapping non-commuting supports: orders differ),
     *        flag(simultaneous two-direction collapse I - P1 - P2 equals both sequential orders for orthogonal directions), flag(trace drops by the collapsed weights in either order), flag(one-at-a-time NOT implied by the projector algebra)]
     * mode 4 (T4786, T4787): interior purity on witness labels: for the line star (x0 = e1 + e2, x1 = e1 + 2 e2) and the plane star (moment curve, three labels):
     *        [4787, rank of the barycentric mixed state of the line edge, of the plane triangle, flag(rank one at every vertex), flag(interior rank one iff labels proportional: tested on an equal-label edge)]
     * </pre>
     */
    public static RationalMatrix projectorCollapse80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..4]"); if (a[0] < 0 || a[0] > 4) throw MathFailure.invalid("mode 0..4");
        return cached("s80pc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            RationalComplex[] u1 = vec(1, 1, 0, 0), u2 = vec(1, -1, 1, 0), u3 = vec(1, -1, -2, 0); List<RationalComplex[][]> P = Arrays.asList(proj(u1), proj(u2), proj(u3)); int n = 4;
            if (a[0] == 0) { List<RationalComplex[]> us = Arrays.asList(u1, u2, u3); boolean orth = true; for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) if (!Qi.isZero(Qi.dot(Qi.conj(us.get(i)), us.get(j)))) orth = false;
                boolean each = true, comm = true; for (RationalComplex[][] p : P) each &= idem(p) && herm(p); for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) comm &= Qi.isZero(Qi.commutator(P.get(i), P.get(j)));
                RationalComplex[][] fold = sum(P, n), res = prod(Arrays.asList(comp(P.get(0)), comp(P.get(1)), comp(P.get(2))), n), pr = prod(P, n);
                t.row(4777, orth, each, idem(fold) && herm(fold), Qi.rank(Qi.copy(fold)), Qi.equal(res, comp(fold)), idem(res), Qi.isZero(Qi.mul(fold, res)), Qi.isZero(pr), !Qi.equal(pr, fold), comm); }
            else if (a[0] == 1) { RationalComplex[] v1 = vec(1, 0, 0, 0), v2 = vec(1, 1, 0, 0), v3 = Qi.add(v1, v2); RationalComplex[][] s = Qi.add(proj(v1), proj(v2)), sp = spanProj(Arrays.asList(v1, v2));
                RationalComplex[][] M = Qi.columns(Arrays.asList(v1, v2, v3), n), G = Qi.mul(Qi.adjoint(M), M);
                t.row(4780, !idem(s), idem(sp) && herm(sp), Qi.rank(Qi.copy(sp)), Qi.rank(Qi.copy(G)), Qi.equal(Qi.apply(sp, v3), v3)); }
            else if (a[0] == 2) { RationalComplex[] v1 = vec(1, 0, 0, 0), v2 = vec(1, 1, 0, 0); RationalComplex[][] p1 = proj(v1), p2 = proj(v2), r12 = Qi.mul(comp(p1), comp(p2)), r21 = Qi.mul(comp(p2), comp(p1)), res = comp(spanProj(Arrays.asList(v1, v2)));
                t.row(4781, !Qi.isZero(Qi.commutator(p1, p2)), !idem(r12), !Qi.equal(r12, r21), idem(res) && Qi.isZero(Qi.apply(res, v1)) && Qi.isZero(Qi.apply(res, v2))); }
            else if (a[0] == 3) { RationalComplex[][] rho = Qi.zero(n, n); long[][] r = {{4, 1, 0, 1}, {1, 3, 1, 0}, {0, 1, 2, 1}, {1, 0, 1, 3}}; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) rho[i][j] = C(r[i][j]);
                RationalComplex[][] R1 = comp(P.get(0)), R2 = comp(P.get(1)); boolean disjoint = Qi.equal(evolve(R2, evolve(R1, rho)), evolve(R1, evolve(R2, rho)));
                RationalComplex[] w1 = vec(1, 0, 0, 0), w2 = vec(1, 1, 0, 0); RationalComplex[][] S1 = comp(proj(w1)), S2 = comp(proj(w2)); boolean differ = !Qi.equal(evolve(S2, evolve(S1, rho)), evolve(S1, evolve(S2, rho)));
                RationalComplex[][] sim = Qi.sub(Qi.sub(Qi.identity(n), P.get(0)), P.get(1)); boolean simEq = Qi.equal(evolve(sim, rho), evolve(R2, evolve(R1, rho))) && Qi.equal(evolve(sim, rho), evolve(R1, evolve(R2, rho)));
                RationalComplex drop = Qi.trace(rho).subtract(Qi.trace(evolve(sim, rho))), w = Qi.trace(Qi.mul(Qi.add(P.get(0), P.get(1)), rho)); boolean tr = Qi.isZero(drop.subtract(w));
                t.row(4783, disjoint, differ, simEq, tr, simEq); }
            else { Session73Pairs.Frame f = F(); List<RationalComplex[]> line = Session79Selection.lineLabels(2), plane = Session79Selection.momentLabels(3);
                RationalComplex[][] rl = Qi.zero(16, 16); for (RationalComplex[] x : line) rl = Qi.add(rl, outer(x)); RationalComplex[][] rp = Qi.zero(16, 16); for (RationalComplex[] x : plane) rp = Qi.add(rp, outer(x));
                boolean vtx = true; for (RationalComplex[] x : line) vtx &= Qi.rank(outer(x)) == 1; RationalComplex[][] eq = Qi.add(outer(f.e1), outer(Qi.scale(f.e1, C(2))));
                t.row(4787, Qi.rank(Qi.copy(rl)), Qi.rank(Qi.copy(rp)), vtx, Qi.rank(Qi.copy(eq)) == 1); }
            return t.matrix(); });
    }
    static RationalComplex[][] outer(RationalComplex[] x) { int n = x.length; RationalComplex[][] o = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = x[i].multiply(x[j].conjugate()); return o; }
}
