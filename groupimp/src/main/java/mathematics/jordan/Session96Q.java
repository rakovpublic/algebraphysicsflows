package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session96Base.*;
import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 96 Block D (T7451-T7475): the candidate Q-generator B_s = sum_N P_N (h-orthogonal label projectors on the vertex fibre L = C^5 of each 84-catalogue star), its self-adjointness, U(5)
 * equivariance, exact spectrum (Faddeev-LeVerrier characteristic polynomial over Q(i), real coefficients, Sturm isolation), the rank-2 extremal cluster and its certified gap, the local projector built only
 * from an exact eigenspace, and the gluing chain read from the registered S95 operations (groupoid-95, gluing-95, hhold-95, tannaka-95, hiso-95) through the MathTool flow. AD-161: the clique closure is not
 * native gluing; AD-170: missing any of carrier / self-adjointness / equivariance / gap / cocycle leaves Q local or not derived. Rows begin with the task number.
 */
public final class Session96Q {
    private Session96Q() {}
    static Session69Certificates.Table table() { return Session85Base.table(); }
    /** Fibre dimension of L (Rule 121 allow-list: the 5-dimensional vertex fibre of S94 T7056). */
    static final int FIBRE_DIM = 5;
    /** Rank of the target Q plane (AD-170: Q is a 2-plane). */
    static final int Q_RANK = 2;
    /** Provenance codes: 0 NATIVE, 1 SUPPLIED_IOTA (H-ISO branch, conditional), kept apart. */
    static final int BRANCH_NATIVE = 0, BRANCH_SUPPLIED_IOTA = 1;
    /** AD-161: clique closure of shared fibres is not native gluing (author decision, carried). */
    static final boolean AD161_CLIQUE_IS_NATIVE = false;
    /** Q terminal codes. */
    static final int Q_NATIVE = 0, Q_LOCAL_ONLY = 1, Q_CONDITIONAL = 2, Q_NOT_DERIVED = 3, Q_NO_GO_SCOPED = 4;

    static RationalComplex[][] gen(List<Sp> L) { RationalComplex[][] B = Qi.zero(FIBRE_DIM, FIBRE_DIM); for (Sp N : L) B = Qi.add(B, Session94A3.proj(N)); return B; }
    static Sp move(RationalComplex[][] g, Sp N) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] x : N.vecs()) v.add(mvC(g, x)); return Session86Base.span(N.n, v); }
    static RationalComplex[] mvC(RationalComplex[][] g, RationalComplex[] x) { RationalComplex[] y = Qi.zeros(g.length); for (int i = 0; i < g.length; i++) for (int j = 0; j < x.length; j++) y[i] = y[i].add(g[i][j].multiply(x[j])); return y; }
    static List<RationalComplex[][]> unitaries() { List<RationalComplex[][]> o = new ArrayList<>(); long[][] seeds = {{1, 0, 2, 1}, {0, 1, 1, 3}, {2, 1, 0, 1}};
        for (long[] s : seeds) { RationalComplex[][] A = Qi.zero(FIBRE_DIM, FIBRE_DIM); for (int i = 0; i < FIBRE_DIM; i++) for (int j = 0; j < FIBRE_DIM; j++) A[i][j] = Qi.of((s[0] * i + s[1] * j + s[2]) % 3 - 1, (s[3] * i * j + s[1]) % 3 - 1);
            o.add(ucayley(Qi.sub(A, Qi.adjoint(A)))); } return o; }

    /** Per-star spectral data of B_s. */
    static final class Gen { Session84Base.Star s; int star, labels; boolean oneLine, herm, ratTop; int topMult; Rational gapLo, top; RationalComplex[][] B, Q; }
    static Gen analyse(Session84Base.Star s) { Gen g = new Gen(); g.s = s; g.star = s.idx; List<Sp> L = Session94A3.labels(s); g.labels = L.size(); g.oneLine = Session86Base.npu(s); g.B = gen(L); g.herm = hermitian(g.B);
        Spec sp = new Spec(hcharpoly(g.B), R(1, 1 << 24)); int k = sp.distinct() - 1; g.topMult = sp.mult[k]; g.gapLo = k > 0 ? sp.gapLo(k - 1) : ZERO; g.top = sp.exact[k]; g.ratTop = g.top != null;
        if (g.ratTop && g.topMult == Q_RANK) { List<RationalComplex[]> ker = Qi.kernel(Qi.sub(g.B, Qi.scale(Qi.identity(FIBRE_DIM), g.top))); if (ker.size() == Q_RANK) g.Q = projector(ker, FIBRE_DIM); }
        return g; }
    static List<Gen> all() { return Session78Base.memo("s96qgen", () -> { List<Gen> o = new ArrayList<>(); for (Session84Base.Star s : Session95Invariants.stars()) o.add(analyse(s)); return o; }); }

    /**
     * {@code CCDRFinitePath.q-generator-96}. Input []. Carrier [7451, #stars, fibre dimension, standard Gram positive (1/0), native branch code, supplied-iota branch code];
     * per star [7452, star, #labels, one-line (1/0), B Hermitian (1/0), multiplicity of the top eigenvalue, certified gap lower bound to the next eigenvalue (num, den), top eigenvalue rational (1/0),
     * exact rank-2 projector constructed (1/0)]; summary [17452, #stars, #Hermitian, #top multiplicity 2, #with isolated rank-2 top cluster, #exact projectors, #one-line among the exact projectors];
     * self-adjointness [7453, domain dimension (finite, no boundary), #stars with B = B*]; equivariance [7454, #unitaries, #stars tested, #exact identities B(gN) = g B g*];
     * gap [7455, #stars, spectrum discrete (finite dimension: essential spectrum empty) (1/0), #stars with an isolated rank-2 top cluster]; isolation [7456, #degenerate tops (multiplicity != 2), #multiplicity-2 tops];
     * stability [7457, #gapped stars, min admissible perturbation radius gap/2 (num, den)]; projector [7458, #projectors, #idempotent, #rank 2, #Hermitian, #U(5)-equivariant, #equal to the label plane (one-line)];
     * countermodels [7472, case (1 no gap, 2 degenerate, 3 non-self-adjoint, 4 non-equivariant update, 5 failed cocycle), rejected by the corresponding check (1/0)].
     */
    public static RationalMatrix qGenerator96(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "q-generator-96 takes []"), "q-generator-96"); return Session77Base.cached("s96qg", () -> { Session69Certificates.Table t = table();
        List<Gen> G = all(); boolean gramPos = Session94Kato.herm(Qi.unit(FIBRE_DIM, 0), Qi.unit(FIBRE_DIM, 0)).real.signum() > 0; t.row(7451, G.size(), FIBRE_DIM, gramPos, BRANCH_NATIVE, BRANCH_SUPPLIED_IOTA);
        int herm = 0, m2 = 0, gapped = 0, exact = 0, exactOne = 0, deg = 0; Rational minGap = null;
        for (Gen g : G) { boolean gp = g.topMult == Q_RANK && g.gapLo.signum() > 0; t.row(7452, g.star, g.labels, g.oneLine, g.herm, g.topMult, g.gapLo.numerator(), g.gapLo.denominator(), g.ratTop, g.Q != null);
            if (g.herm) herm++; if (g.topMult == Q_RANK) m2++; else deg++; if (gp) { gapped++; minGap = minGap == null ? g.gapLo : min(minGap, g.gapLo); } if (g.Q != null) { exact++; if (g.oneLine) exactOne++; } }
        t.row(17452, G.size(), herm, m2, gapped, exact, exactOne); t.row(7453, FIBRE_DIM, herm);
        int nu = 0, ns = 0, okE = 0; List<RationalComplex[][]> U = unitaries(); for (RationalComplex[][] g : U) { nu++; ns = 0; for (Session84Base.Star s : Session95Invariants.stars()) { if (ns >= 12) break; ns++; List<Sp> L = Session94A3.labels(s), gL = new ArrayList<>(); for (Sp N : L) gL.add(move(g, N));
                if (Qi.equal(gen(gL), Qi.mul(Qi.mul(g, gen(L)), Qi.adjoint(g)))) okE++; } }
        t.row(7454, nu, ns, okE); boolean discrete = G.get(0).B.length == FIBRE_DIM; t.row(7455, G.size(), discrete, gapped); t.row(7456, deg, m2);
        Rational half = minGap == null ? ZERO : minGap.divide(R(2)); t.row(7457, gapped, half.numerator(), half.denominator());
        int np = 0, idem = 0, rk2 = 0, hp = 0, eqv = 0, label = 0; RationalComplex[][] g0 = U.get(0);
        for (Gen g : G) if (g.Q != null) { np++; if (Qi.equal(Qi.mul(g.Q, g.Q), g.Q)) idem++; if (Qi.rank(g.Q) == Q_RANK) rk2++; if (hermitian(g.Q)) hp++;
            Session84Base.Star s = g.s; List<Sp> gL = new ArrayList<>(); for (Sp N : Session94A3.labels(s)) gL.add(move(g0, N)); RationalComplex[][] Bg = gen(gL);
            List<RationalComplex[]> ker = Qi.kernel(Qi.sub(Bg, Qi.scale(Qi.identity(FIBRE_DIM), g.top))); if (ker.size() == Q_RANK && Qi.equal(projector(ker, FIBRE_DIM), Qi.mul(Qi.mul(g0, g.Q), Qi.adjoint(g0)))) eqv++;
            if (g.oneLine && Qi.equal(g.Q, Session94A3.proj(Session94A3.labels(s).get(0)))) label++; }
        t.row(7458, np, idem, rk2, hp, eqv, label);
        // countermodels
        RationalComplex[][] P1 = Qi.zero(FIBRE_DIM, FIBRE_DIM), P2 = Qi.zero(FIBRE_DIM, FIBRE_DIM); P1[0][0] = Qi.ONE; P1[1][1] = Qi.ONE; P2[2][2] = Qi.ONE; P2[3][3] = Qi.ONE;
        Spec s1 = new Spec(hcharpoly(Qi.add(P1, P2)), R(1, 1 << 20)); int c1 = 1, c2 = 2, c3 = 3, c4 = 4, c5 = 5; t.row(7472, c1, s1.mult[s1.distinct() - 1] != Q_RANK);
        RationalComplex[][] P3 = Qi.zero(FIBRE_DIM, FIBRE_DIM); P3[0][0] = Qi.ONE; P3[2][2] = Qi.ONE; Spec s2 = new Spec(hcharpoly(Qi.add(Qi.add(P1, P3), Qi.zero(FIBRE_DIM, FIBRE_DIM))), R(1, 1 << 20));
        t.row(7472, c2, s2.mult[s2.distinct() - 1] != Q_RANK); RationalComplex[][] W = Qi.zero(FIBRE_DIM, FIBRE_DIM); W[0][1] = Qi.ONE; W[1][0] = Qi.ONE; RationalComplex[][] Eu = Qi.zero(FIBRE_DIM, FIBRE_DIM); Eu[0][2] = Qi.ONE; RationalComplex[][] NS = Qi.add(Qi.mul(P1, Qi.add(W, P3)), Eu);
        t.row(7472, c3, !hermitian(NS)); RationalComplex[][] D = Qi.zero(FIBRE_DIM, FIBRE_DIM); D[0][0] = Qi.ONE; RationalComplex[][] Bb = Qi.add(P1, D);
        t.row(7472, c4, !Qi.equal(Qi.add(Qi.mul(Qi.mul(g0, P1), Qi.adjoint(g0)), D), Qi.mul(Qi.mul(g0, Bb), Qi.adjoint(g0))));
        RationalComplex[][] U12 = U.get(0), U23 = U.get(1), U13 = U.get(2); t.row(7472, c5, !Qi.equal(Qi.mul(U23, U12), U13));
        return t.matrix(); }); }

    /**
     * {@code CCDRFinitePath.q-gluing-96}. Input []. Reads groupoid-95, gluing-95, hhold-95, tannaka-95, hiso-95 and q-generator-96 through the MathTool flow. Overlaps [7459, #vertex fibres, #distinct fibres,
     * #fibres shared by several complexes, #non-singular inter-component edges (native transition maps)]; cocycle [7460, #intra-component triangles defined, #flat (cocycle holds), #inter-component triples with
     * native transitions]; gluing [7461, descent data present (1/0), clique closure native (AD-161) (1/0)]; obstruction [7462, missing datum code (0 = no native inter-component transport), #components];
     * holonomy [7463, #fundamental cycles, #identity holonomy, #path-independent complexes]; Q versus holonomy plane [7464, unique, family, none (H-HOL-D)]; connection [7465, #components whose holonomy
     * preserves a unique plane, #components where it fixes no rank-2 projector]; Tannakian [7466, #objects]; [7467, dim End_T(L), NO_NATIVE_P_Q (1/0)]; H-ISO [7468, H-ISO status code (S95), iota native (1/0)];
     * [7469, #post-hoc realisable planes, #forced]; countermodel [7470, Kaehler omega num, den, satisfies every frozen native condition (1/0)]; criterion [7471, (i) native transitions present, (ii) local
     * gapped generator present, (iii) cocycle holds, (iv) unique invariant plane, all satisfied (1/0)]; arrow [7473, #stars with a local exact Q, global Q (1/0)]; terminal matrix [7474, code, #components];
     * global [7475, global code].
     */
    public static RationalMatrix qGluing96(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "q-gluing-96 takes []"), "q-gluing-96"); return Session77Base.cached("s96qgl", () -> { Session69Certificates.Table t = table();
        RationalMatrix gr = Session96Terminal.registered("groupoid-95"), gl = Session96Terminal.registered("gluing-95"), hh = Session96Terminal.registered("hhold-95"), ta = Session96Terminal.registered("tannaka-95"),
                hi = Session96Terminal.registered("hiso-95"), qg = Session96Terminal.registered("q-generator-96");
        int fibres = Session96Terminal.at(gl, 7241, 1), distinct = Session96Terminal.at(gl, 7241, 2), shared = Session96Terminal.at(gl, 7241, 3), inter = Session96Terminal.at(gl, 7241, 5); t.row(7459, fibres, distinct, shared, inter);
        long tri = Session96Terminal.sum(gr, 7229, 2), flat = Session96Terminal.sum(gr, 7229, 3); int interTriples = inter > 0 ? inter : 0; t.row(7460, tri, flat, interTriples);
        boolean descent = inter > 0; t.row(7461, descent, AD161_CLIQUE_IS_NATIVE); int comps = Session96Terminal.at(gr, 17230, 1); t.row(7462, inter, comps);
        t.row(7463, Session96Terminal.sum(gr, 7229, 4), Session96Terminal.sum(gr, 7229, 5), Session96Terminal.sum(gr, 7229, 6));
        int uq = Session96Terminal.at(hh, 17236, 3), fam = Session96Terminal.at(hh, 17236, 4), none = Session96Terminal.at(hh, 17236, 5); t.row(7464, uq, fam, none); t.row(7465, uq, none);
        t.row(7466, Session96Terminal.at(ta, 7276, 1)); int endDim = Session96Terminal.at(ta, 7281, 1); t.row(7467, endDim, Session96Terminal.at(ta, 7281, 2) == 1);
        int hisoCode = Session96Terminal.at(hi, 7287, 5); t.row(7468, hisoCode, hisoCode == Session95Tannakian.H_ISO_NATIVE);
        t.row(7469, Session96Terminal.cnt(hi, 7288, r -> r[3].signum() != 0), Session96Terminal.cnt(hi, 7288, r -> r[4].signum() != 0));
        t.row(7470, Session96Terminal.at(hi, 7287, 2), Session96Terminal.at(hi, 7287, 3), Session96Terminal.at(hi, 7287, 4) == 1);
        int gapped = Session96Terminal.at(qg, 17452, 4), exact = Session96Terminal.at(qg, 17452, 5); boolean crit = descent && gapped > 0 && interTriples > 0 && uq > 0; t.row(7471, descent, gapped > 0, interTriples > 0, uq > 0, crit);
        t.row(7473, exact, crit);
        t.row(7474, Q_LOCAL_ONLY, uq); t.row(7474, Q_NOT_DERIVED, fam); t.row(7474, Q_NO_GO_SCOPED, none);
        int global = crit ? Q_NATIVE : (exact > 0 ? Q_LOCAL_ONLY : Q_NOT_DERIVED); t.row(7475, global);
        return t.matrix(); }); }
}
