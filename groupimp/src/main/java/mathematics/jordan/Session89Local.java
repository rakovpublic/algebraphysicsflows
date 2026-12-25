package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 89 Block B (T6206-T6230; PR-B89, PR-LOCAL89): the LOCAL-SM theorem over B89_scoped + an oriented A1 edge.
 * For an oriented edge x -&gt; y (y orthogonalised in its pencil against x, as in S88) the compact edge-Levi algebra l_c (inside compact so(10) acting on S+),
 * its two-dimensional centre z = span(X_x, X_y) (X_p = i spin(H_p), H_p the grading of the pure-spinor line p), the joint Peirce sectors, the frozen PR-LOCAL89
 * distinguished central functionals (endpoint Peirce traces, Killing orthogonality, pure-spinor eigenvalue functionals), the projective line of cuts, the
 * reversal element T = gamma(w4) gamma(w5) (w_i = f_i - sigma f_i from the compact Witt data of the edge) and its action, and the root / Cartan data of the cut
 * algebra computed from an explicit Cartan subalgebra (no dimension-only identification). No target value, sector count, orientation or SM label is used.
 */
public final class Session89Local {
    private Session89Local() {}
    static final int NP = 16;
    static final RationalVector EMPTY = new RationalVector(new Rational[0]);

    // ================================================================== Clifford helpers (vector representation V = C^10, spinors C^32 / S+ = C^16)
    static RationalComplex[][] gamma32(RationalComplex[] w) { RationalComplex[][] o = Qi.zero(32, 32); for (int a = 0; a < 10; a++) { if (Qi.isZero(w[a])) continue; long[][] c = Session86Gauge.cop(a);
            for (int i = 0; i < 32; i++) for (int j = 0; j < 32; j++) if (c[i][j] != 0) o[i][j] = o[i][j].add(w[a].multiply(cq(c[i][j]))); } return o; }
    static RationalComplex[][] even(RationalComplex[][] M) { RationalComplex[][] o = Qi.zero(NP, NP); for (int i = 0; i < NP; i++) for (int j = 0; j < NP; j++) o[i][j] = M[Session84Base.EVEN[i]][Session84Base.EVEN[j]]; return o; }
    static RationalComplex q(RationalComplex[] u, RationalComplex[] v) { return Session88Clifford.q(u, v); }
    static RationalComplex[] sigma(RationalComplex[] v) { return Session88Clifford.sigma(v); }
    static RationalComplex herm(RationalComplex[] a, RationalComplex[] b) { return Session88Clifford.herm(a, b); }
    /** Reflection r_w(v) = v - 2 q(w, v) / q(w, w) w as a 10 x 10 matrix. */
    static RationalComplex[][] refl(RationalComplex[] w) { RationalComplex qq = q(w, w); need(!Qi.isZero(qq), "non-isotropic fold vector"); RationalComplex[][] R = Qi.zero(10, 10);
        for (int b = 0; b < 10; b++) { RationalComplex[] e = Qi.unit(10, b), r = Qi.sub(e, Qi.scale(w, cq(2).multiply(q(w, e)).divide(qq))); for (int a = 0; a < 10; a++) R[a][b] = r[a]; } return R; }
    static Sp image(RationalComplex[][] T, Sp L) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] v : L.b) o.add(Qi.apply(T, v)); return span(10, o); }
    static boolean sameSp(Sp a, Sp b) { return a.dim() == b.dim() && cap(a, b).dim() == a.dim(); }
    /** sigma-compatibility of a 10 x 10 matrix (T sigma = sigma T, sigma antilinear): T commutes with complex conjugation composed with the swap a &lt;-&gt; a+5. */
    static boolean compact(RationalComplex[][] T) { for (int b = 0; b < 10; b++) { RationalComplex[] e = Qi.unit(10, b); if (!Qi.equal(Qi.apply(T, sigma(e)), sigma(Qi.apply(T, e)))) return false; } return true; }
    static Rational re(RationalComplex z) { need(z.imaginary.signum() == 0, "real value"); return z.real; }
    static Rational im(RationalComplex z) { need(z.real.signum() == 0, "imaginary value"); return z.imaginary; }

    // ================================================================== compact edge-Levi algebra and its centre
    /** l_c = {A in compact so(10) on S+ : A p_x in C p_x, A p_y in C p_y} as a real basis of 16 x 16 skew-hermitian operators. */
    static List<RationalComplex[][]> lcOf(RationalComplex[] p16x, RationalComplex[] p16y) { List<RationalComplex[][]> K = Session88Clifford.kS(); int n = 45; List<Rational[]> eq = new ArrayList<>();
        for (RationalComplex[] p : new RationalComplex[][]{p16x, p16y}) { RationalComplex pp = herm(p, p); RationalComplex[][] w = new RationalComplex[n][];
            for (int k = 0; k < n; k++) { RationalComplex[] v = Qi.apply(K.get(k), p); w[k] = Qi.sub(v, Qi.scale(p, herm(p, v).divide(pp))); }
            for (int j = 0; j < NP; j++) { Rational[] r = new Rational[n], s = new Rational[n]; boolean any = false; for (int k = 0; k < n; k++) { r[k] = w[k][j].real; s[k] = w[k][j].imaginary; any |= r[k].signum() != 0 || s[k].signum() != 0; } if (any) { eq.add(r); eq.add(s); } } }
        List<Rational[]> ns = RationalEchelon.nullspace(eq, n); List<RationalComplex[][]> o = new ArrayList<>();
        for (Rational[] t : ns) { RationalComplex[][] s = Qi.zero(NP, NP); for (int k = 0; k < n; k++) if (t[k].signum() != 0) s = Qi.add(s, Qi.scale(K.get(k), t[k])); o.add(s); } return o; }
    static int realRank(List<RationalComplex[][]> ops) { return BiCayleyStandardModelChain.realRank(ops); }
    static List<RationalComplex[][]> brackets(List<RationalComplex[][]> B) { List<RationalComplex[][]> o = new ArrayList<>(); for (int i = 0; i < B.size(); i++) for (int j = i + 1; j < B.size(); j++) o.add(Qi.commutator(B.get(i), B.get(j))); return o; }
    static boolean commutesWithAll(RationalComplex[][] X, List<RationalComplex[][]> B) { for (RationalComplex[][] b : B) if (!Qi.isZero(Qi.commutator(X, b))) return false; return true; }
    static boolean inRealSpan(List<RationalComplex[][]> B, RationalComplex[][] x) { List<RationalComplex[][]> u = new ArrayList<>(B); u.add(x); return realRank(u) == realRank(B); }

    /** Oriented-edge LOCAL data (T6207-T6212, T6214, T6222). */
    static final class Edge { int ci, x, y; boolean reversed; RationalComplex[] px, py; Session88Clifford.PS a, b; int lcDim, derivedDim, zDim; boolean xIn, yIn, xCentral, yCentral, xyBasis;
        Rational[] lamX = new Rational[3], lamY = new Rational[3]; int[][] jointDim = new int[3][3]; int[][] cuts = new int[6][]; boolean candidatesX, candidatesY, endpointCutsDistinct; int[] yPrim; int[] yPrimRev;
        // reversal element
        boolean tauCompact, tauSwapsL, tauInvolution, spinSquare, adSwapsX, adSwapsHalf, adNormalisesLc, tMapsPx, twistMapsL, twistDiffers, twistAdSwapsX, orderSign, signFlip; Rational h4h5;
        /** Capture the actual existing reversal computation; callers must retain its orthogonal-representative carrier. */
        RationalComplex[][] reversalSpin, reversalSpinInverse, reversalVector, centreX, centreY; }

    static Rational[] lam(Session88Clifford.PS s) { RationalComplex l2 = s.l2, d = s.delta; RationalComplex l1 = l2.add(d), l0 = l1.add(d); return new Rational[]{re(l2), re(l1), re(l0)}; }
    static RationalComplex[][][] proj(Session88Clifford.PS s) { return new RationalComplex[][][]{s.peirce.p1, s.peirce.pHalf, s.peirce.p0}; }
    /** Line [alpha : beta] in z = span(X_x, X_y) killed by a functional f with values fX = f(X_x), fY = f(X_y): alpha fX + beta fY = 0. */
    static int[] cutOf(RationalComplex fX, RationalComplex fY) { RationalComplex al = fY, be = fX.negate(); if (Qi.isZero(al) && Qi.isZero(be)) return new int[]{0, 0};
        if (Qi.isZero(be)) return new int[]{1, 0}; RationalComplex r = al.divide(be); need(r.imaginary.signum() == 0, "real cut ratio"); Rational t = r.real; long n = t.numerator().longValueExact(), dd = t.denominator().longValueExact();
        if (n == 0) return new int[]{0, 1}; if (n < 0) return new int[]{(int) -n, (int) -dd}; return new int[]{(int) n, (int) dd}; }
    static int[] prim(Rational[] v) { java.math.BigInteger l = java.math.BigInteger.ONE; for (Rational r : v) l = l.multiply(r.denominator()).divide(l.gcd(r.denominator())); long[] w = new long[v.length]; long g = 0;
        for (int i = 0; i < v.length; i++) { w[i] = v[i].multiply(Rational.of(l)).numerator().longValueExact(); g = gcd(g, Math.abs(w[i])); } int[] o = new int[v.length]; for (int i = 0; i < v.length; i++) o[i] = g == 0 ? 0 : (int) (w[i] / g); return o; }
    static long gcd(long a, long b) { return b == 0 ? a : gcd(b, a % b); }

    static Edge edge(int ci, int x, int y, boolean reversed) { Session85Complex.Cx c = Session88Clifford.cx(ci); RationalComplex[] p0 = c.V.get(x).p, p1 = Session88Clifford.orth(p0, c.V.get(y).p);
        return edgeOf(ci, x, y, reversed ? p1 : p0, reversed ? p0 : p1, reversed); }
    /** The LOCAL computation for the oriented pair (source p, target q) of pure spinors with h(p, q) = 0. */
    static Edge edgeOf(int ci, int x, int y, RationalComplex[] p, RationalComplex[] qy, boolean reversed) { Edge e = new Edge(); e.ci = ci; e.x = x; e.y = y; e.reversed = reversed; e.px = p; e.py = qy;
        need(Qi.isZero(herm(p, qy)), "orthogonal representatives in the pencil"); e.a = Session88Clifford.peirce(p); e.b = Session88Clifford.peirce(qy);
        List<RationalComplex[][]> lc = lcOf(e.a.p16, e.b.p16); e.lcDim = realRank(lc); List<RationalComplex[][]> D = brackets(lc); e.derivedDim = realRank(D); e.zDim = e.lcDim - e.derivedDim;
        RationalComplex[][] Xx = Qi.scale(e.a.S, Qi.I), Xy = Qi.scale(e.b.S, Qi.I); e.xIn = inRealSpan(lc, Xx); e.yIn = inRealSpan(lc, Xy); e.xCentral = commutesWithAll(Xx, lc); e.yCentral = commutesWithAll(Xy, lc);
        List<RationalComplex[][]> xy = new ArrayList<>(); xy.add(Xx); xy.add(Xy); e.xyBasis = realRank(xy) == 2; List<RationalComplex[][]> zD = new ArrayList<>(D); zD.addAll(xy); e.xyBasis &= realRank(zD) == e.lcDim;
        e.lamX = lam(e.a); e.lamY = lam(e.b); RationalComplex[][][] PX = proj(e.a), PY = proj(e.b);
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) e.jointDim[i][j] = Qi.rank(Qi.mul(PX[i], PY[j]));
        // frozen PR-LOCAL89 candidates: 0 Peirce trace (x), 1 Peirce trace (y), 2 Killing-orthogonal to X_x, 3 Killing-orthogonal to X_y, 4 pure-spinor functional (x), 5 pure-spinor functional (y)
        e.cuts[0] = cutOf(Qi.trace(Qi.mul(e.a.peirce.pHalf, Xx)), Qi.trace(Qi.mul(e.a.peirce.pHalf, Xy))); e.cuts[1] = cutOf(Qi.trace(Qi.mul(e.b.peirce.pHalf, Xx)), Qi.trace(Qi.mul(e.b.peirce.pHalf, Xy)));
        e.cuts[2] = cutOf(Qi.trace(Qi.mul(Xx, Xx)), Qi.trace(Qi.mul(Xy, Xx))); e.cuts[3] = cutOf(Qi.trace(Qi.mul(Xx, Xy)), Qi.trace(Qi.mul(Xy, Xy)));
        e.cuts[4] = cutOf(herm(e.a.p16, Qi.apply(Xx, e.a.p16)), herm(e.a.p16, Qi.apply(Xy, e.a.p16))); e.cuts[5] = cutOf(herm(e.b.p16, Qi.apply(Xx, e.b.p16)), herm(e.b.p16, Qi.apply(Xy, e.b.p16)));
        e.candidatesX = Arrays.equals(e.cuts[0], e.cuts[2]) && Arrays.equals(e.cuts[0], e.cuts[4]); e.candidatesY = Arrays.equals(e.cuts[1], e.cuts[3]) && Arrays.equals(e.cuts[1], e.cuts[5]); e.endpointCutsDistinct = !Arrays.equals(e.cuts[0], e.cuts[1]);
        e.yPrim = charges(e, e.cuts[0]); e.yPrimRev = charges(e, e.cuts[1]);
        reversal(e, lc, Xx, Xy); return e; }
    /** Primitive charge vector over the nine joint Peirce cells (cells of dimension 0 get 0) for the cut [alpha : beta]; normalised so the largest cell is positive (native lattice, AD-82). */
    static int[] charges(Edge e, int[] cut) { Rational[] v = new Rational[9]; int ref = 0, best = -1; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { int k = 3 * i + j; v[k] = e.jointDim[i][j] == 0 ? Rational.ZERO : e.lamX[i].multiply(R(cut[0])).add(e.lamY[j].multiply(R(cut[1]))); if (e.jointDim[i][j] > best) { best = e.jointDim[i][j]; ref = k; } }
        int[] p = prim(v); if (p[ref] < 0) for (int k = 0; k < 9; k++) p[k] = -p[k]; return p; }

    /** Compact Witt data (f4, f5) of the oriented edge: h-orthogonal complement of N = L_x cap L_y inside L_x (Session 88 Gram-Schmidt convention). */
    static RationalComplex[][] witt(RationalComplex[] p, RationalComplex[] qy) { Sp Lx = Session88Clifford.Lof(p), Ly = Session88Clifford.Lof(qy), N = cap(Lx, Ly); need(N.dim() == 3, "A1 edge (dim L_x cap L_y = 3)");
        List<RationalComplex[]> ext = new ArrayList<>(Session88Clifford.gs(N.vecs())); for (RationalComplex[] v : Lx.b) ext.add(v); List<RationalComplex[]> fx = Session88Clifford.gs(ext); need(fx.size() == 5, "basis of L_x");
        return new RationalComplex[][]{fx.get(3), fx.get(4)}; }
    static void reversal(Edge e, List<RationalComplex[][]> lc, RationalComplex[][] Xx, RationalComplex[][] Xy) { RationalComplex[][] f = witt(e.px, e.py); RationalComplex[] f4 = f[0], f5 = f[1];
        RationalComplex[] w4 = Qi.sub(f4, sigma(f4)), w5 = Qi.sub(f5, sigma(f5)); RationalComplex[][] tau = Qi.mul(refl(w4), refl(w5)); Sp Lx = Session88Clifford.Lof(e.px), Ly = Session88Clifford.Lof(e.py);
        e.tauCompact = compact(tau); e.tauSwapsL = sameSp(image(tau, Lx), Ly) && sameSp(image(tau, Ly), Lx); e.tauInvolution = Qi.equal(Qi.mul(tau, tau), Qi.identity(10));
        RationalComplex[][] T = even(Qi.mul(gamma32(w4), gamma32(w5))); RationalComplex h4 = Session88Clifford.hq(f4, f4), h5 = Session88Clifford.hq(f5, f5); e.h4h5 = re(h4.multiply(h5));
        e.spinSquare = Qi.equal(Qi.mul(T, T), Qi.scale(Qi.identity(NP), cq(e.h4h5.negate()))); RationalComplex[][] Ti = Qi.scale(T, Qi.ONE.divide(cq(e.h4h5.negate())));
        e.reversalSpin=T; e.reversalSpinInverse=Ti; e.reversalVector=tau; e.centreX=Xx; e.centreY=Xy;
        e.adSwapsX = Qi.equal(Qi.mul(Qi.mul(T, Xx), Ti), Xy) && Qi.equal(Qi.mul(Qi.mul(T, Xy), Ti), Xx); e.adSwapsHalf = Qi.equal(Qi.mul(Qi.mul(T, e.a.peirce.pHalf), Ti), e.b.peirce.pHalf);
        List<RationalComplex[][]> img = new ArrayList<>(); for (RationalComplex[][] A : lc) img.add(Qi.mul(Qi.mul(T, A), Ti)); List<RationalComplex[][]> u = new ArrayList<>(lc); u.addAll(img); e.adNormalisesLc = realRank(u) == lc.size();
        RationalComplex[] tp = Qi.apply(T, e.a.p16); e.tMapsPx = Qi.rank(Qi.columns(Arrays.asList(tp, e.b.p16), NP)) == 1;
        // twisted Witt choice u = diag(i, 1): w4' = f4 + sigma f4 (same edge, different two-fold pair)
        RationalComplex[] w4t = Qi.add(f4, sigma(f4)); RationalComplex[][] taut = Qi.mul(refl(w4t), refl(w5)); e.twistMapsL = sameSp(image(taut, Lx), Ly) && compact(taut); e.twistDiffers = !Qi.equal(taut, tau);
        RationalComplex[][] Tt = even(Qi.mul(gamma32(w4t), gamma32(w5))); RationalComplex[][] Tt2 = Qi.mul(Tt, Tt); RationalComplex s = Tt2[0][0]; need(Qi.equal(Tt2, Qi.scale(Qi.identity(NP), s)), "twisted lift squares to a scalar");
        RationalComplex[][] Tti = Qi.scale(Tt, Qi.ONE.divide(s)); e.twistAdSwapsX = Qi.equal(Qi.mul(Qi.mul(Tt, Xx), Tti), Xy);
        // Spin-lift sign: reversed order and m -&gt; -m both give -T (rule 47)
        RationalComplex[][] Trev = even(Qi.mul(gamma32(w5), gamma32(w4))), Tneg = even(Qi.mul(gamma32(Qi.scale(w4, Qi.ONE.negate())), gamma32(w5)));
        e.orderSign = Qi.equal(Trev, Qi.scale(T, Qi.ONE.negate())); e.signFlip = Qi.equal(Tneg, Qi.scale(T, Qi.ONE.negate())); }

    /** Immutable current reconstruction of ONE actual native edge. No global A1/P7
     * identification is inferred, and no orientation is selected by this producer. */
    public static final class LocalAction implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final int complex,x,y,orientation,intersectionDimension,leviDimension,centreDimension;
        public final mathematics.topology.DerivationProvenance provenance=mathematics.topology.DerivationProvenance.CONDITIONAL;
        public final String premiseOrigin="SOURCE_STATED + retained imported/formal B89 premises",logicalResult="CONDITIONAL_THEOREM",physicalIdentification="NOT_IDENTIFIED",verification="IMPLEMENTED_UNVERIFIED";
        public final String context="B89_scoped: X10;X22[I86];X23b[I86];X23a[AD76 definition Variant A];X_TENSOR_alg[I88,AD90];HC_P7[AD54]";
        public final String scope="CONDITIONAL_THEOREM; recovered oriented A1 local module; NOT_IDENTIFIED with physical P7 or spacetime Weyl spectrum";
        public final TannakianCategoryObject.ActualAction action;
        public final List<Integer> idealDimensions,rootCounts;
        public final List<List<Integer>> cartanMatrices;
        public final Rational gravityTrace,cubicTrace;
        private final int[][] sectors;
        private final RationalComplex[] source,target;
        private final RationalComplex[][] charge;
        private LocalAction(Edge e,BiCayleyStandardModelChain c,List<Integer> ds,List<Integer> roots,List<List<Integer>> cartans,RationalComplex[][] Y){
            complex=e.ci;x=e.x;y=e.y;orientation=e.reversed?1:0;intersectionDimension=cap(Session88Clifford.Lof(e.px),Session88Clifford.Lof(e.py)).dim();leviDimension=e.lcDim;centreDimension=e.zDim;
            source=e.a.p16.clone();target=e.b.p16.clone();charge=copyMatrix(Y);idealDimensions=Collections.unmodifiableList(ds);rootCounts=Collections.unmodifiableList(roots);cartanMatrices=Collections.unmodifiableList(cartans);
            List<RationalComplex[][]> gs=new ArrayList<>(c.gDoublePrime);List<String> names=new ArrayList<>();for(int i=0;i<gs.size();i++)names.add("cut-generator:"+i);gs.add(Qi.scale(Y,Qi.I));names.add("primitive-central-character");
            action=TannakianCategoryObject.ActualAction.gaussian("native-S88-edge:"+e.ci+":"+e.x+":"+e.y+":orientation:"+orientation+":"+context,"recovered-oriented-A1-cut:"+e.ci+":"+e.x+":"+e.y+":"+orientation,"S+ even-subset Clifford basis; recovered native parents",names,gs,NP);
            List<int[]> ss=new ArrayList<>();for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(e.jointDim[i][j]>0)ss.add(new int[]{i,j,e.jointDim[i][j],e.yPrim[3*i+j]});sectors=ss.toArray(new int[0][]);gravityTrace=re(Qi.trace(Y));cubicTrace=re(Qi.trace(Qi.mul(Qi.mul(Y,Y),Y)));
        }
        public boolean valid(){return action.valid()&&intersectionDimension==3&&source.length==NP&&target.length==NP;}
        public int[][] sectors(){int[][] a=new int[sectors.length][];for(int i=0;i<a.length;i++)a[i]=sectors[i].clone();return a;}
        public RationalComplex[][] chargeOperator(){return copyMatrix(charge);}
        public RationalComplex[] sourceSpinor(){return source.clone();} public RationalComplex[] targetSpinor(){return target.clone();}
        private static RationalComplex[][] copyMatrix(RationalComplex[][] a){RationalComplex[][] b=new RationalComplex[a.length][];for(int i=0;i<a.length;i++)b[i]=a[i].clone();return b;}
    }
    /** Chevalley top-wedge pairing, with the existing binary exterior masks.
     * This is complex bilinear S+ x S-, not a same-chirality Hermitian pairing. */
    static int s105PairSign(int a){int degree=Integer.bitCount(a),inversions=degree*(degree-1)/2;int b=31^a;for(int i=0;i<5;i++)if((a&(1<<i))!=0)inversions+=Integer.bitCount(b&((1<<i)-1));return (inversions&1)==0?1:-1;}
    static RationalComplex s105Pair(RationalComplex[] a,RationalComplex[] b){RationalComplex z=Qi.ZERO;for(int i=0;i<32;i++)z=z.add(a[i].multiply(b[31^i]).multiply(cq(s105PairSign(i))));return z;}
    static RationalComplex[] s105Reality(RationalComplex[] a){RationalComplex[] b=Qi.zeros(32);for(int i=0;i<32;i++)b[31^i]=a[i].conjugate().multiply(cq(s105PairSign(31^i)));return b;}
    static RationalComplex[] s105Full(RationalComplex[] p){RationalComplex[] a=Qi.zeros(32);for(int i=0;i<NP;i++)a[Session84Base.EVEN[i]]=p[i];return a;}
    /** Authenticated actual A1/division comparison parent. The integrated-group
     * conclusion uses the adapted Fock isometry plus Krasnov Theorem A, not
     * matching a 12-dimensional Lie algebra to a label. */
    public static final class KrasnovPair implements java.io.Serializable {
        private static final long serialVersionUID=1L;public final ModuleComparison parent;
        public final int firstAnnihilatorDimension,secondAnnihilatorDimension,commonAnnihilatorDimension,orderedStabilizerDimension;
        public final RationalComplex orthogonality;public final boolean pencilPure,cutEqualsOrderedStabilizer,reversalExchangesVectorCut;
        public final String integratedGroup="S(U(3) x U(2)) = (SU(3) x SU(2) x U(1))/Z6; embedded via vector-fixed vacuum and projective decomposable 2-form; Krasnov Theorem A";
        public final String scope="REALIZATION_OF_EXISTING_KRASNOV_CHARACTERIZATION_OVER_B89_SCOPED_AND_SUPPLIED_ORIENTED_A1; vector-fixed subgroup is an explicit restriction, not phase selection by a source ray";
        private final List<RationalComplex[][]> ordered;private final RationalComplex[][] pencilCoefficients;
        private KrasnovPair(ModuleComparison p,int d1,int d2,int dc,RationalComplex h,List<RationalComplex[][]> b,RationalComplex[][] coefficients,boolean rev){parent=p;firstAnnihilatorDimension=d1;secondAnnihilatorDimension=d2;commonAnnihilatorDimension=dc;orthogonality=h;orderedStabilizerDimension=b.size();ordered=b;pencilCoefficients=coefficients;pencilPure=true;cutEqualsOrderedStabilizer=true;reversalExchangesVectorCut=rev;}
        public boolean valid(){return parent!=null&&parent.valid()&&pencilPure&&Qi.isZero(orthogonality)&&orderedStabilizerDimension==12;}
        public List<RationalComplex[][]> orderedStabilizer(){List<RationalComplex[][]> o=new ArrayList<>();for(RationalComplex[][] a:ordered)o.add(LocalAction.copyMatrix(a));return o;}
        public RationalComplex[][] pencilCoefficients(){return LocalAction.copyMatrix(pencilCoefficients);}
    }
    public static KrasnovPair krasnovPair(ModuleComparison p){
        need(p!=null&&p.valid(),"actual completed A1/division comparison required");LocalAction a=p.parents.edge;RationalComplex[] x=s105Full(a.sourceSpinor()),y=s105Full(a.targetSpinor());Sp lx=Session88Clifford.Lof(x),ly=Session88Clifford.Lof(y);int dc=cap(lx,ly).dim();need(lx.dim()==5&&ly.dim()==5&&dc==3,"actual pure A1 endpoint annihilators required");
        RationalComplex h=s105Pair(s105Reality(x),y);need(h.equals(herm(x,y))&&Qi.isZero(h),"Krasnov B0(Rx,y) equals the exact compact Hermitian pairing");
        RationalComplex[][] coeff=Qi.zero(10,3);for(int v=0;v<10;v++){RationalComplex[] e=Qi.unit(10,v);RationalComplex[] gx=Qi.apply(gamma32(e),x),gy=Qi.apply(gamma32(e),y);coeff[v][0]=s105Pair(x,gx);coeff[v][1]=s105Pair(x,gy).add(s105Pair(y,gx));coeff[v][2]=s105Pair(y,gy);for(RationalComplex z:coeff[v])need(Qi.isZero(z),"Cartan B1 pencil coefficient must vanish identically, not at a finite sample");}
        List<RationalComplex[][]> levi=lcOf(a.sourceSpinor(),a.targetSpinor());List<Rational[]> rows=new ArrayList<>();for(int j=0;j<NP;j++){Rational[] r=new Rational[levi.size()],s=new Rational[levi.size()];for(int k=0;k<levi.size();k++){RationalComplex z=Qi.apply(levi.get(k),a.sourceSpinor())[j];r[k]=z.real;s[k]=z.imaginary;}rows.add(r);rows.add(s);}
        List<RationalComplex[][]> ordered=new ArrayList<>();for(Rational[] t:RationalEchelon.nullspace(rows,levi.size())){RationalComplex[][] z=Qi.zero(NP,NP);for(int k=0;k<t.length;k++)z=Qi.add(z,Qi.scale(levi.get(k),t[k]));ordered.add(z);}
        List<RationalComplex[][]> actual=new ArrayList<>();Session94Field K=Session94Field.fromRadicands(a.action.radicands());for(RationalComplex[][][] m:a.action.matrices()){RationalComplex[][] z=Qi.zero(NP,NP);for(int i=0;i<NP;i++)for(int j=0;j<NP;j++){need(K.inQi(m[i][j]),"native spin action is in Q(i)");z[i][j]=m[i][j][0];}actual.add(z);}
        List<RationalComplex[][]> both=new ArrayList<>(ordered);both.addAll(actual);need(realRank(ordered)==12&&realRank(actual)==12&&realRank(both)==12,"actual endpoint vector/line stabilizer must EQUAL the produced cut; not just its dimension");
        // Completed parent supplies actual Spin(10) Fock matrices. Relative to
        // its adapted five-space, x is vacuum and y is the weak-plane wedge.
        Session94Field F=Session94Field.fromRadicands(p.source.radicands());RationalComplex[][][] T=p.intertwiner();RationalComplex[][][] Ti=Session95Wedderburn.inv(F,T);RationalComplex[][][] xx=F.zeroM(NP,1),yy=F.zeroM(NP,1);for(int i=0;i<NP;i++){xx[i][0]=F.of(a.sourceSpinor()[i]);yy[i][0]=F.of(a.targetSpinor()[i]);}xx=F.mulM(Ti,xx);yy=F.mulM(Ti,yy);
        int weakIndex=-1,index=0;for(int degree=0;degree<=5;degree+=2)for(int[] set:Session95Holonomy.subsets(5,degree)){if(Arrays.equals(set,new int[]{3,4}))weakIndex=index;index++;}need(weakIndex>=0,"adapted weak wedge index");for(int i=0;i<NP;i++){if(i!=0)need(F.isZero(xx[i][0]),"first endpoint is the actual Fock vacuum line");if(i!=weakIndex)need(F.isZero(yy[i][0]),"second endpoint is the actual decomposable weak-plane line");}need(!F.isZero(xx[0][0])&&!F.isZero(yy[weakIndex][0]),"nonzero endpoint vectors");
        Edge e=edge(a.complex,a.x,a.y,a.orientation==1);need(e.adSwapsX&&e.tMapsPx&&e.orderSign&&e.spinSquare,"actual reversal swaps endpoint functionals with retained Spin sign");
        return new KrasnovPair(p,lx.dim(),ly.dim(),dc,h,ordered,coeff,true);
    }
    /** Existing source addresses, NOT a new selector. Each row is [complex,x,y]. */
    public static int[][] nativeEdgeAddresses(){List<int[]> edges=Session88Clifford.edges();int[][] a=new int[edges.size()][];for(int i=0;i<a.length;i++)a[i]=edges.get(i).clone();return a;}
    public static LocalAction reconstructAction(RationalVector v){
        int[] a=ints(v,"a1-edge-action takes [complex,x,y,orientation0/1]");need(a.length==4&&(a[3]==0||a[3]==1),"actual A1 edge address and explicit orientation0/1 required");
        boolean found=false;for(int[] e:Session88Clifford.edges())if(e[0]==a[0]&&e[1]==a[1]&&e[2]==a[2])found=true;need(found,"address must be an actual native S88 A1 edge, not a dimension match");
        Edge e=edge(a[0],a[1],a[2],a[3]==1);BiCayleyStandardModelChain c=BiCayleyStandardModelChain.ofModel(Session88Clifford.kS(),e.a.p16,e.b.p16,e.a.peirce,e.b.peirce,Qi.identity(NP));
        List<Integer> ds=new ArrayList<>(),counts=new ArrayList<>();List<List<Integer>> cartans=new ArrayList<>();
        for(List<RationalComplex[][]> I:Session88Flow.ideals(c)){
            Roots r=null;for(int[] s:c.sectors()){if(s[2]*s[2]-1!=realRank(I))continue;Roots z=roots(I,c.sectorBasis(s[0],s[1]));if(z.fullSu&&z.negDef&&z.simple){r=z;break;}}
            need(r!=null,"root/compactness certificate on the actual local ideal");ds.add(realRank(I));counts.add(r.nRoots);List<Integer> cc=new ArrayList<>();for(int[] row:r.cartan)for(int z:row)cc.add(z);cartans.add(Collections.unmodifiableList(cc));
        }
        RationalComplex[][] Y=Qi.zero(NP,NP);RationalComplex[][][] px=proj(e.a),py=proj(e.b);
        for(int i=0;i<3;i++)for(int j=0;j<3;j++)Y=Qi.add(Y,Qi.scale(Qi.mul(px[i],py[j]),cq(e.yPrim[3*i+j])));
        need(inRealSpan(c.gDoublePrime,Qi.scale(Y,Qi.I)),"primitive charge must belong to the SAME computed cut action");need(c.sectorsInvariant(),"actual joint sectors must be invariant");
        return new LocalAction(e,c,ds,counts,cartans,Y);
    }
    /** An explicit, choice-dependent comparison, not a source-selected physical map.
     * The native pure-spinor vacuum and its intersection-adapted Witt frame define
     * a Fock isomorphism. Actual metric Gram-Schmidt identifies the produced colour
     * and quaternion fundamentals with that frame; every transported generator
     * must then belong to the recovered native cut algebra. */
    public static final class ComparisonRequest implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final LocalAction edge; public final ExteriorModuleFamily family;
        public ComparisonRequest(LocalAction e,ExteriorModuleFamily f){edge=e;family=f;}
        public boolean valid(){return edge!=null&&edge.valid()&&family!=null&&family.valid()&&family.characterLatticeParent!=null&&family.parents.characters.vacuum==ExteriorModuleFamily.Vacuum.ORDINARY_UNIT&&family.parents.characters.a().size()==1;}
    }
    public static final class ModuleComparison implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final ComparisonRequest parents;
        public final TannakianCategoryObject.ActualAction source,alignedNative;
        public final List<Integer> nativeBasisIndices;
        public final int imageDimension,characterSign;
        public final String scope="EXPLICIT_CHOICE_DEPENDENT_MODULE_ISOMORPHISM; adapted Witt/metric frames; not a native fold-to-module functor or a physical identification";
        private final RationalComplex[][][] intertwiner,coefficients,fock,frame;
        private ModuleComparison(ComparisonRequest p,TannakianCategoryObject.ActualAction a,TannakianCategoryObject.ActualAction b,List<Integer> ids,RationalComplex[][][] t,RationalComplex[][][] co,RationalComplex[][][] s,RationalComplex[][][] g,int sign){parents=p;source=a;alignedNative=b;nativeBasisIndices=Collections.unmodifiableList(ids);imageDimension=ids.size();intertwiner=t;coefficients=co;fock=s;frame=g;characterSign=sign;}
        public boolean valid(){return parents.valid()&&source.valid()&&alignedNative.valid()&&imageDimension>0;}
        private RationalComplex[][][] copy(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++){b[i]=new RationalComplex[a[i].length][];for(int j=0;j<a[i].length;j++)b[i][j]=a[i][j].clone();}return b;}
        public RationalComplex[][][] intertwiner(){return copy(intertwiner);} public RationalComplex[][][] nativeCoefficients(){return copy(coefficients);}
        public RationalComplex[][][] nativeFockMap(){return copy(fock);} public RationalComplex[][][] fundamentalFrame(){return copy(frame);}
    }
    private static final class MetricFrame {RationalComplex[][][] basis;List<Rational> norms=new ArrayList<>();}
    private static MetricFrame metricFrame(Session94Field K,RationalComplex[][][] h){
        int n=h.length;MetricFrame f=new MetricFrame();f.basis=K.zeroM(n,n);
        for(int j=0;j<n;j++){RationalComplex[][][] v=K.zeroM(n,1);v[j][0]=K.one();
            for(int k=0;k<j;k++){RationalComplex[][][] u=K.zeroM(n,1);for(int i=0;i<n;i++)u[i][0]=f.basis[i][k];RationalComplex[] z=K.mulM(K.adj(u),K.mulM(h,v))[0][0];v=K.subM(v,K.scaleM(u,K.div(z,K.of(Qi.of(f.norms.get(k))))));}
            RationalComplex[] z=K.mulM(K.adj(v),K.mulM(h,v))[0][0];need(K.inQi(z)&&z[0].imaginary.signum()==0&&z[0].real.signum()>0,"positive rational Gram-Schmidt norm required in this exact comparison domain");f.norms.add(z[0].real);for(int i=0;i<n;i++)f.basis[i][j]=v[i][0];
        }return f;
    }
    public static ModuleComparison compareModules(ComparisonRequest q){
        need(q!=null&&q.valid(),"actual recovered A1 and lattice-derived ordinary exterior parents required");
        LocalAction a=q.edge;ExteriorModuleFamily f=q.family;RationalComplex[] vacuum=Qi.zeros(32),second=Qi.zeros(32);RationalComplex[] sp=a.sourceSpinor(),tp=a.targetSpinor();for(int i=0;i<NP;i++){vacuum[Session84Base.EVEN[i]]=sp[i];second[Session84Base.EVEN[i]]=tp[i];}Sp L=Session88Clifford.Lof(vacuum),N=cap(L,Session88Clifford.Lof(second));
        List<RationalComplex[]> fs=new ArrayList<>(Session88Clifford.gs(N.vecs()));for(RationalComplex[] v:L.b)fs.add(v);fs=Session88Clifford.gs(fs);int n=fs.size(),nc=N.dim();
        need(n==f.fundamental.dimension&&nc==f.parents.colour.action.dimension&&n-nc==f.parents.weak.action.dimension,"actual intersection/factor dimensions must agree before comparison");
        Rational vacuumNorm=re(herm(vacuum,vacuum));
        List<RationalComplex[][]> creators=new ArrayList<>();List<Rational> d=new ArrayList<>();for(RationalComplex[] v:fs){RationalComplex[][] C=gamma32(sigma(v));creators.add(C);RationalComplex[] w=Qi.apply(C,vacuum);d.add(re(herm(w,w)).divide(vacuumNorm));}
        List<RationalComplex[]> columns=new ArrayList<>();for(int k=0;k<=n;k+=2)for(int[] subset:Session95Holonomy.subsets(n,k)){RationalComplex[] w=vacuum.clone();for(int j=subset.length-1;j>=0;j--)w=Qi.apply(creators.get(subset[j]),w);RationalComplex[] ev=Qi.zeros(NP);for(int i=0;i<NP;i++)ev[i]=w[Session84Base.EVEN[i]];columns.add(ev);}
        RationalComplex[][] raw=Qi.columns(columns,NP);need(Qi.rank(raw)==NP,"native adapted Fock columns must give a full isomorphism");
        List<Rational> rs=new ArrayList<>(f.even.radicands());Session94Field old=Session94Field.fromRadicands(rs);
        TannakianCategoryObject.DivisionModule[] factors={f.parents.colour,f.parents.weak};List<MetricFrame> frames=new ArrayList<>();int off=0;
        for(TannakianCategoryObject.DivisionModule p:factors){Session94Field pk=Session94Field.fromRadicands(p.action.radicands());MetricFrame mf=metricFrame(old,ExteriorModuleFamily.extendField(pk,old,p.hermitianGram()));frames.add(mf);for(int j=0;j<mf.norms.size();j++)rs.add(mf.norms.get(j).divide(d.get(off+j)));off+=mf.norms.size();}
        Session94Field K=Session94Field.fromRadicands(rs);need(K.k<=6,"comparison coefficient extension bound six independent radicals");List<Rational> field=new ArrayList<>();for(java.math.BigInteger p:K.p)field.add(Rational.of(p));RationalComplex[][][] P=K.zeroM(n,n),H=K.zeroM(n,n);off=0;
        for(int z=0;z<factors.length;z++){MetricFrame mf=frames.get(z);RationalComplex[][][] inv=Session95Wedderburn.inv(K,ExteriorModuleFamily.extendField(old,K,mf.basis));TannakianCategoryObject.DivisionModule dm=factors[z];Session94Field pk=Session94Field.fromRadicands(dm.action.radicands());RationalComplex[][][] h=ExteriorModuleFamily.extendField(pk,K,dm.hermitianGram());
            for(int i=0;i<mf.norms.size();i++)for(int j=0;j<mf.norms.size();j++){P[off+i][off+j]=K.mul(K.sqrt(mf.norms.get(i).divide(d.get(off+i))),inv[i][j]);H[off+i][off+j]=h[i][j];}off+=mf.norms.size();}
        List<RationalComplex[][][]> wedges=new ArrayList<>(),metrics=new ArrayList<>();for(int k=0;k<=n;k+=2){wedges.add(Session95Holonomy.wedge(K,P,k));metrics.add(Session95Holonomy.wedge(K,H,k));}
        RationalComplex[][][] S=K.lift(raw),T=K.mulM(S,Session95Holonomy.blockDiag(K,wedges)),Ti=Session95Wedderburn.inv(K,T),hEven=Session95Holonomy.blockDiag(K,metrics);
        need(K.eqM(K.mulM(K.adj(T),T),K.scaleM(hEven,K.of(Qi.of(vacuumNorm)))),"native Fock comparison must preserve the actual Hermitian structure up to vacuum norm");
        List<RationalComplex[][][]> nativeAll=ExteriorModuleFamily.rebase(a.action,K),basis=new ArrayList<>();List<Integer> ids=new ArrayList<>();
        for(int i=0;i<nativeAll.size();i++){List<RationalComplex[][]> rows=new ArrayList<>();for(RationalComplex[][][] X:basis)rows.add(K.flat(X));rows.add(K.flat(nativeAll.get(i)));if(K.rank(rows)>basis.size()){basis.add(nativeAll.get(i));ids.add(i);}}
        RationalComplex[][][] B=K.zeroM(NP*NP,basis.size());for(int j=0;j<basis.size();j++){RationalComplex[][] v=K.flat(basis.get(j));for(int i=0;i<v.length;i++)B[i][j]=v[i];}
        RationalComplex[][][] left=K.mulM(Session95Wedderburn.inv(K,K.mulM(K.adj(B),B)),K.adj(B));List<RationalComplex[][][]> src=ExteriorModuleFamily.rebase(f.even,K),dst=new ArrayList<>();RationalComplex[][][] coeff=K.zeroM(basis.size(),src.size());
        List<RationalComplex[][]> independent=new ArrayList<>();for(int g=0;g<src.size();g++){RationalComplex[][][] Y=K.mulM(T,K.mulM(src.get(g),Ti)),v=K.zeroM(NP*NP,1);RationalComplex[][] flat=K.flat(Y);for(int i=0;i<flat.length;i++)v[i][0]=flat[i];RationalComplex[][][] co=K.mulM(left,v);need(K.eqM(K.mulM(B,co),v),"transported division generator must be in the ACTUAL recovered native cut action");for(int i=0;i<co.length;i++){need(K.eq(co[i][0],K.conj(co[i][0])),"native compact Lie coordinates must be real");coeff[i][g]=co[i][0];}dst.add(Y);independent.add(K.flat(Y));}
        need(K.rank(independent)==basis.size(),"comparison must exhaust the whole recovered native cut algebra, not only embed a dimension-matched subspace");RationalComplex[][][] charge=K.lift(Qi.scale(a.chargeOperator(),Qi.I)),central=dst.get(dst.size()-1);int sign=K.eqM(central,charge)?1:K.eqM(central,K.scaleM(charge,K.of(Qi.ONE.negate())))?-1:0;need(sign!=0,"actual primitive central character must agree up to overall sign");
        TannakianCategoryObject.ActualAction source=new TannakianCategoryObject.ActualAction(f.even.identity,f.even.algebraId,"actual exterior module extended to comparison field",field,f.even.labels(),src,NP),target=new TannakianCategoryObject.ActualAction(a.action.identity,f.even.algebraId,"native A1 cut, explicitly relabelled by computed real Lie isomorphism",field,f.even.labels(),dst,NP);
        return new ModuleComparison(q,source,target,ids,T,coeff,S,P,sign);
    }
    private static List<Edge> EDGES;
    /** Both orientations of all 129 S88 A1 edges (T6214). */
    static synchronized List<Edge> edges() { if (EDGES != null) return EDGES; List<Edge> o = new ArrayList<>(); for (int[] e : Session88Clifford.edges()) { o.add(edge(e[0], e[1], e[2], false)); o.add(edge(e[0], e[1], e[2], true)); } EDGES = o; return o; }
    static Edge ref(boolean reversed) { return edges().get(reversed ? 1 : 0); }

    // ================================================================== root / Cartan data of the cut algebra (T6208, T6331)
    static final class Roots { int dimIdeal, d, rank; boolean fullSu, negDef, simple; int[][] cartan; List<int[]> simpleRoots = new ArrayList<>(); int nRoots; }
    /** Root data of a compact ideal I acting irreducibly and faithfully on a sector of dimension d with dim I = d^2 - 1 (so rho(I) = su(d, h)); Cartan subalgebra from the h-orthogonal frame of that sector. */
    static Roots roots(List<RationalComplex[][]> I, List<RationalComplex[]> sector) { Roots r = new Roots(); r.dimIdeal = realRank(I); List<RationalComplex[]> U = hgs(sector); int d = U.size(); r.d = d;
        List<RationalComplex[][]> rho = new ArrayList<>(); for (RationalComplex[][] A : I) rho.add(coordsOp(A, U)); r.fullSu = realRank(rho) == r.dimIdeal && r.dimIdeal == d * d - 1; if (!r.fullSu) return r;
        int rank = d - 1; r.rank = rank; // H_k = i (E_kk - Id/d), k < d-1; root alpha_ab (a != b) has value delta_ka - delta_kb on H_k
        // membership of every E_ab in rho(I) (x) C
        Sp cs = span(d * d, flatList(rho)); for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) if (a != b) { RationalComplex[][] E = Qi.zero(d, d); E[a][b] = Qi.ONE; need(Session88Clifford.inSpan(cs, flat(E)), "root vector in rho(I) (x) C"); }
        List<int[]> roots = new ArrayList<>(); for (int a = 0; a < d; a++) for (int b = 0; b < d; b++) if (a != b) { int[] al = new int[rank]; for (int k = 0; k < rank; k++) al[k] = (k == a ? 1 : 0) - (k == b ? 1 : 0); roots.add(al); } r.nRoots = roots.size();
        Rational[][] G = zeros(rank, rank); for (int[] al : roots) for (int k = 0; k < rank; k++) for (int l = 0; l < rank; l++) G[k][l] = G[k][l].add(R((long) al[k] * al[l]));
        Rational[][] Gi = inv(G); long[] phi = new long[rank]; for (int k = 0; k < rank; k++) phi[k] = (long) Math.pow(3, rank - 1 - k);
        List<int[]> pos = new ArrayList<>(); for (int[] al : roots) { long s = 0; for (int k = 0; k < rank; k++) s += phi[k] * al[k]; if (s > 0) pos.add(al); }
        for (int[] al : pos) { boolean dec = false; for (int[] b1 : pos) for (int[] b2 : pos) { boolean eq = true; for (int k = 0; k < rank; k++) if (b1[k] + b2[k] != al[k]) eq = false; if (eq) dec = true; } if (!dec) r.simpleRoots.add(al); }
        int s = r.simpleRoots.size(); r.cartan = new int[s][s]; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) { Rational c = R(2).multiply(ip(r.simpleRoots.get(i), r.simpleRoots.get(j), Gi)).divide(ip(r.simpleRoots.get(j), r.simpleRoots.get(j), Gi)); need(c.denominator().intValue() == 1, "integral Cartan entry"); r.cartan[i][j] = c.numerator().intValue(); }
        Rational[][] B = new Rational[I.size()][I.size()]; for (int i = 0; i < I.size(); i++) for (int j = 0; j < I.size(); j++) B[i][j] = re(Qi.trace(Qi.mul(I.get(i), I.get(j)))); r.negDef = Session88Flow.negDef(B);
        r.simple = s == rank && connected(r.cartan); return r; }
    static Rational ip(int[] a, int[] b, Rational[][] Gi) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) s = s.add(Gi[i][j].multiply(R((long) a[i] * b[j]))); return s; }
    static Rational ipR(Rational[] l, int[] b, Rational[][] Gi) { Rational s = Rational.ZERO; for (int i = 0; i < b.length; i++) for (int j = 0; j < b.length; j++) s = s.add(Gi[i][j].multiply(l[i]).multiply(R(b[j]))); return s; }
    static boolean connected(int[][] C) { int n = C.length; if (n == 0) return false; boolean[] seen = new boolean[n]; Deque<Integer> st = new ArrayDeque<>(); st.push(0); seen[0] = true; while (!st.isEmpty()) { int i = st.pop(); for (int j = 0; j < n; j++) if (!seen[j] && C[i][j] != 0) { seen[j] = true; st.push(j); } } for (boolean b : seen) if (!b) return false; return true; }
    static Rational[][] inv(Rational[][] G) { int n = G.length; Rational[][] o = zeros(n, n); for (int j = 0; j < n; j++) { Rational[][] m = new Rational[n][n + 1]; for (int i = 0; i < n; i++) { for (int k = 0; k < n; k++) m[i][k] = G[i][k]; m[i][n] = i == j ? Rational.ONE : Rational.ZERO; }
            List<Rational[]> rows = new ArrayList<>(); for (Rational[] row : m) rows.add(row); List<Rational[]> ns = RationalEchelon.nullspace(negLast(rows, n), n + 1); need(ns.size() == 1, "invertible Gram"); Rational sc = ns.get(0)[n]; for (int i = 0; i < n; i++) o[i][j] = ns.get(0)[i].divide(sc); } return o; }
    static List<Rational[]> negLast(List<Rational[]> rows, int n) { List<Rational[]> o = new ArrayList<>(); for (Rational[] r : rows) { Rational[] c = r.clone(); c[n] = c[n].negate(); o.add(c); } return o; }
    static List<RationalComplex[]> hgs(List<RationalComplex[]> vs) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] v : vs) { RationalComplex[] w = v.clone(); for (RationalComplex[] u : o) w = Qi.sub(w, Qi.scale(u, herm(u, w).divide(herm(u, u)))); if (!Qi.isZero(w)) o.add(w); } return o; }
    static RationalComplex[][] coordsOp(RationalComplex[][] A, List<RationalComplex[]> U) { int d = U.size(); RationalComplex[][] M = Qi.zero(d, d); for (int l = 0; l < d; l++) { RationalComplex[] Au = Qi.apply(A, U.get(l)); for (int k = 0; k < d; k++) M[k][l] = herm(U.get(k), Au).divide(herm(U.get(k), U.get(k))); } return M; }
    static RationalComplex[] flat(RationalComplex[][] M) { int d = M.length; RationalComplex[] o = new RationalComplex[d * d]; for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) o[d * i + j] = M[i][j]; return o; }
    static List<RationalComplex[]> flatList(List<RationalComplex[][]> L) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[][] M : L) o.add(flat(M)); return o; }
    /** Lift of H_k = i (E_kk - Id/d) (coordinates of the sector frame U) to the ideal I. */
    static RationalComplex[][] liftH(List<RationalComplex[][]> I, List<RationalComplex[]> U, int k) { int d = U.size(); List<RationalComplex[][]> rho = new ArrayList<>(); for (RationalComplex[][] A : I) rho.add(coordsOp(A, U));
        RationalComplex[][] H = Qi.zero(d, d); for (int a = 0; a < d; a++) H[a][a] = new RationalComplex(Rational.ZERO, (a == k ? Rational.ONE : Rational.ZERO).subtract(R(1, d))); List<RationalComplex[][]> basis = new ArrayList<>(); for (RationalComplex[][] x : rho) basis.add(x);
        List<RationalComplex[][]> ind = new ArrayList<>(); List<RationalComplex[][]> indI = new ArrayList<>(); for (int j = 0; j < rho.size(); j++) { List<RationalComplex[][]> t = new ArrayList<>(ind); t.add(rho.get(j)); if (realRank(t) > ind.size()) { ind.add(rho.get(j)); indI.add(I.get(j)); } }
        Rational[] c = Session88Flow.coords(ind, H); RationalComplex[][] o = Qi.zero(NP, NP); for (int j = 0; j < c.length; j++) if (c[j].signum() != 0) o = Qi.add(o, Qi.scale(indI.get(j), c[j])); return o; }
    /** Joint weights (as d-denominator rationals) of lifted Cartan elements on a sector: list of {weight..., multiplicity}; complete (multiplicities sum to dim). */
    static List<Rational[]> weights(List<RationalComplex[][]> Hs, List<RationalComplex[]> sector, int d) { List<RationalComplex[]> U = hgs(sector); int n = U.size(); List<RationalComplex[][]> M = new ArrayList<>(); for (RationalComplex[][] H : Hs) M.add(Qi.scale(coordsOp(H, U), Qi.I.negate()));
        List<Rational[]> out = new ArrayList<>(); int tot = 0; List<Rational> cand = new ArrayList<>(); for (int m = -4 * d; m <= 4 * d; m++) cand.add(R(m, d));
        rec(M, 0, new Rational[M.size()], n, cand, out); for (Rational[] w : out) tot += w[w.length - 1].numerator().intValue(); need(tot == n, "weights complete on the sector"); return out; }
    private static void rec(List<RationalComplex[][]> M, int k, Rational[] cur, int n, List<Rational> cand, List<Rational[]> out) { if (k == M.size()) { List<RationalComplex[]> rows = new ArrayList<>(); for (int i = 0; i < M.size(); i++) { RationalComplex[][] A = Qi.sub(M.get(i), Qi.scale(Qi.identity(n), cq(cur[i]))); rows.addAll(Arrays.asList(A)); }
            int dim = n - Qi.rank(rows.toArray(new RationalComplex[0][])); if (dim > 0) { Rational[] w = Arrays.copyOf(cur, cur.length + 1); w[cur.length] = R(dim); out.add(w); } return; }
        for (Rational c : cand) { RationalComplex[][] A = Qi.sub(M.get(k), Qi.scale(Qi.identity(n), cq(c))); if (Qi.rank(A) == n) continue; cur[k] = c; rec(M, k + 1, cur, n, cand, out); } }

    // ================================================================== operations
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static final String[] B89_OBJECTS = {"X10", "X22[I86]", "X23b[I86]", "X23a[AD-76 definition, Variant A]", "X_TENSOR_alg[DERIVED_OVER I88, AD-90]", "HC_P7[AD-54 formal premise]"};
    /** Provenance codes: 0 predating native, 1 imported theorem with retained scope, 2 definition (AD-76), 3 derived-over-import (I88), 4 formal premise. */
    static final int[] B89_PROV = {0, 1, 1, 2, 3, 4};
    /**
     * T6206 ({@code CCDRFinitePath.b89-base}). Input []. Per base object [6206, index, provenance code, name sha48]; [16206, #objects, S3 statements following from the base
     * (carrier C^0(K; S+) and its l_c sector decomposition: 1 = yes), X_TENSOR in primary pool (0), X_TENSOR_LORENTZ in primary pool (1)].
     */
    public static RationalMatrix b89Base(RationalVector v) { noArg(ints(v, "b89-base takes []"), "b89-base"); return tableOf(t -> { for (int i = 0; i < B89_OBJECTS.length; i++) t.row(6206, i, B89_PROV[i], sha48(B89_OBJECTS[i]));
        t.row(16206, B89_OBJECTS.length, 1, Session89Selection.POOL.contains("X_TENSOR") ? 1 : 0, Session89Selection.POOL.contains("X_TENSOR_LORENTZ") ? 1 : 0); }); }
    /**
     * T6207, T6222 ({@code CCDRFinitePath.levi-centre-89}). Input [] (summary) or [oriented edge index 0..257]. Summary [16207, #oriented edges, #lc 13, #derived 11, #centre 2, #X_x,X_y in l_c and central, #span(X_x, X_y) = z];
     * per edge [6207, index, complex, x, y, reversed, dim l_c, dim derived, dim z, X_x in l_c, X_y in l_c, X_x central, X_y central, (X_x, X_y) basis of z, lambda_x(2,1/2,0), lambda_y(2,1/2,0)];
     * joint Peirce cells [26207, index, i, j, dim].
     */
    public static RationalMatrix leviCentre89(RationalVector v) { int[] a = ints(v, "levi-centre-89 takes [] or [oriented edge]"); need(a.length <= 1, "levi-centre-89 takes [] or [edge]"); List<Edge> E = edges(); if (a.length == 1) need(a[0] >= 0 && a[0] < E.size(), "oriented edge index");
        return tableOf(t -> { int lc = 0, dd = 0, zz = 0, cen = 0, bas = 0; for (Edge e : E) { if (e.lcDim == 13) lc++; if (e.derivedDim == 11) dd++; if (e.zDim == 2) zz++; if (e.xIn && e.yIn && e.xCentral && e.yCentral) cen++; if (e.xyBasis) bas++; }
            t.row(16207, E.size(), lc, dd, zz, cen, bas); int lo = a.length == 0 ? 0 : a[0], hi = a.length == 0 ? 2 : a[0] + 1;
            for (int i = lo; i < hi; i++) { Edge e = E.get(i); t.row(6207, i, e.ci, e.x, e.y, e.reversed, e.lcDim, e.derivedDim, e.zDim, e.xIn, e.yIn, e.xCentral, e.yCentral, e.xyBasis, e.lamX[0], e.lamX[1], e.lamX[2], e.lamY[0], e.lamY[1], e.lamY[2]);
                for (int p = 0; p < 3; p++) for (int q = 0; q < 3; q++) t.row(26207, i, p, q, e.jointDim[p][q]); } }); }
    /** Charges of the cut [alpha:beta] on the nine joint cells (unnormalised, in units of the grading eigenvalues). */
    static Rational[] cellCharges(Edge e, long al, long be) { Rational[] o = new Rational[9]; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) o[3 * i + j] = e.jointDim[i][j] == 0 ? Rational.ZERO : e.lamX[i].multiply(R(al)).add(e.lamY[j].multiply(R(be))); return o; }
    /**
     * T6208, T6234-T6236 (PR-LOCAL89) ({@code CCDRFinitePath.central-cut-89}). Input []. Reference oriented edge: per frozen candidate [6208, candidate (0..5), alpha, beta] (cut alpha X_x + beta X_y);
     * [16208, #oriented edges with candidates 0,2,4 equal, #with 1,3,5 equal, #with endpoint cuts distinct, #with cut 0 = [1:-5] in (source, target) coordinates relative to cut 1 = [-5:1]];
     * projective classification of special points of P^1 (cell-charge walls): per non-empty cell c [26208, c, alpha, beta] = zero locus of the cell charge, and per pair of cells with equal-charge point [36208, c1, c2, alpha, beta];
     * reversal-invariant cuts [46208, alpha, beta, #distinct cell charges]; every cut is derived(l_c) + R Y: [56208, dim derived, ideal for every [alpha:beta] (1)].
     */
    public static RationalMatrix centralCut89(RationalVector v) { noArg(ints(v, "central-cut-89 takes []"), "central-cut-89"); List<Edge> E = edges(); Edge r = E.get(0);
        return tableOf(t -> { for (int c = 0; c < 6; c++) t.row(6208, c, r.cuts[c][0], r.cuts[c][1]); int cx = 0, cy = 0, dist = 0, same = 0;
            for (Edge e : E) { if (e.candidatesX) cx++; if (e.candidatesY) cy++; if (e.endpointCutsDistinct) dist++; if (e.cuts[0][0] == r.cuts[0][0] && e.cuts[0][1] == r.cuts[0][1] && e.cuts[1][0] == r.cuts[1][0] && e.cuts[1][1] == r.cuts[1][1]) same++; }
            t.row(16208, cx, cy, dist, same);
            List<Integer> cells = new ArrayList<>(); for (int k = 0; k < 9; k++) if (r.jointDim[k / 3][k % 3] > 0) cells.add(k);
            for (int k : cells) { int[] c = cutOf(cq(r.lamX[k / 3]), cq(r.lamY[k % 3])); t.row(26208, k, c[0], c[1]); }
            for (int i = 0; i < cells.size(); i++) for (int j = i + 1; j < cells.size(); j++) { int k = cells.get(i), l = cells.get(j); int[] c = cutOf(cq(r.lamX[k / 3].subtract(r.lamX[l / 3])), cq(r.lamY[k % 3].subtract(r.lamY[l % 3]))); if (c[0] != 0 || c[1] != 0) t.row(36208, k, l, c[0], c[1]); }
            for (long[] c : new long[][]{{1, 1}, {1, -1}}) { Set<Rational> s = new TreeSet<>(); Rational[] ch = cellCharges(r, c[0], c[1]); for (int k : cells) s.add(ch[k]); t.row(46208, c[0], c[1], s.size()); }
            t.row(56208, r.derivedDim, 1); }); }
    /**
     * T6209, T6210, T6237-T6241 ({@code CCDRFinitePath.edge-orient-89}). Input []. Reversal element T = gamma(f4 - sigma f4) gamma(f5 - sigma f5) per oriented edge, summary
     * [16210, #oriented edges, #tau compact, #tau swaps L_x, L_y, #tau involution, #T^2 = -h4 h5, #Ad T swaps X_x, X_y, #Ad T maps P_1/2(x) to P_1/2(y), #Ad T normalises l_c, #T p_x in C p_y];
     * twisted pair [26210, #twist maps L_x to L_y and compact, #twist differs from tau, #twist also swaps X_x, X_y]; spin sign [36210, #reversed order gives -T, #m -&gt; -m gives -T];
     * orientation torsor: [46210, #unordered edges, #edges whose two orientations give different cut lines (cut_{x-&gt;y} != cut_{y-&gt;x} as subspaces of z)].
     */
    public static RationalMatrix edgeOrient89(RationalVector v) { noArg(ints(v, "edge-orient-89 takes []"), "edge-orient-89"); List<Edge> E = edges();
        return tableOf(t -> { int[] c = new int[9]; int[] tw = new int[3], sg = new int[2]; int diff = 0;
            for (Edge e : E) { boolean[] f = {e.tauCompact, e.tauSwapsL, e.tauInvolution, e.spinSquare, e.adSwapsX, e.adSwapsHalf, e.adNormalisesLc, e.tMapsPx}; for (int i = 0; i < f.length; i++) if (f[i]) c[i]++;
                if (e.twistMapsL) tw[0]++; if (e.twistDiffers) tw[1]++; if (e.twistAdSwapsX) tw[2]++; if (e.orderSign) sg[0]++; if (e.signFlip) sg[1]++; }
            for (int i = 0; i < E.size(); i += 2) { Edge f = E.get(i), g = E.get(i + 1); // cut of x->y in (X_x, X_y) coordinates vs cut of y->x in (X_y, X_x) coordinates, compared in the common basis (X_x, X_y)
                int[] a = f.cuts[0], b = new int[]{g.cuts[0][1], g.cuts[0][0]}; if ((long) a[0] * b[1] != (long) a[1] * b[0]) diff++; }
            t.row(16210, E.size(), c[0], c[1], c[2], c[3], c[4], c[5], c[6], c[7]); t.row(26210, tw[0], tw[1], tw[2]); t.row(36210, sg[0], sg[1]); t.row(46210, E.size() / 2, diff); }); }
    /**
     * T6209, T6211, T6212, T6215-T6218 ({@code CCDRFinitePath.edge-reverse-89}). Input []. Reference edge, both orientations computed independently (BiCayleyStandardModelChain.ofModel on (x, y') and (y', x)):
     * [6209, orientation, dim g'', dim derived, dim centre, #sectors]; [16209, dim(g''_{x-&gt;y} cap g''_{y-&gt;x}), intersection = derived of both (1/0), g'' distinct (1/0)];
     * per orientation and joint cell [26209, orientation, i (Peirce index wrt x), j (wrt y), dim, primitive charge]; per orientation anomaly sums [36209, orientation, sum d y, sum d y^3];
     * cell exchange [46209, #cells with equal charge in both orientations, #cells whose charges are exchanged pairwise].
     */
    public static RationalMatrix edgeReverse89(RationalVector v) { noArg(ints(v, "edge-reverse-89 takes []"), "edge-reverse-89"); return Session77Base.cached("s89rev", () -> { Session69Certificates.Table t = table(); Edge f = ref(false), g = ref(true);
        BiCayleyStandardModelChain A = chain(false), B = chain(true); for (int o = 0; o < 2; o++) { BiCayleyStandardModelChain c = o == 0 ? A : B; t.row(6209, o, c.gDoublePrime.size(), realRank(c.derived()), c.centre().size(), c.sectors().size()); }
        List<RationalComplex[][]> u = new ArrayList<>(A.gDoublePrime); u.addAll(B.gDoublePrime); int inter = A.gDoublePrime.size() + B.gDoublePrime.size() - realRank(u);
        List<RationalComplex[][]> dd = new ArrayList<>(A.derived()); dd.addAll(B.derived()); boolean sameDerived = realRank(dd) == realRank(A.derived()) && realRank(A.derived()) == inter;
        t.row(16209, inter, sameDerived, realRank(u) > A.gDoublePrime.size());
        int[] yf = f.yPrim, yg = new int[9]; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) yg[3 * i + j] = g.yPrim[3 * j + i]; // g has (source, target) = (y, x): transpose cells into (x, y) indexing
        for (int o = 0; o < 2; o++) { int[] y = o == 0 ? yf : yg; long s1 = 0, s3 = 0; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { int d = f.jointDim[i][j]; if (d == 0) continue; t.row(26209, o, i, j, d, y[3 * i + j]); s1 += (long) d * y[3 * i + j]; s3 += (long) d * y[3 * i + j] * y[3 * i + j] * y[3 * i + j]; } t.row(36209, o, s1, s3); }
        int eq = 0, ex = 0; for (int k = 0; k < 9; k++) { if (f.jointDim[k / 3][k % 3] == 0) continue; if (yf[k] == yg[k]) eq++; else { for (int l = 0; l < 9; l++) if (l != k && f.jointDim[l / 3][l % 3] == f.jointDim[k / 3][k % 3] && yf[k] == yg[l] && yf[l] == yg[k]) { ex++; break; } } }
        t.row(46209, eq, ex); return t.matrix(); }); }
    private static final BiCayleyStandardModelChain[] CH = new BiCayleyStandardModelChain[2];
    static synchronized BiCayleyStandardModelChain chain(boolean reversed) { int k = reversed ? 1 : 0; if (CH[k] == null) { Edge e = ref(reversed); CH[k] = BiCayleyStandardModelChain.ofModel(Session88Clifford.kS(), e.a.p16, e.b.p16, e.a.peirce, e.b.peirce, Qi.identity(NP)); } return CH[k]; }
    static final class Lie { List<Roots> roots = new ArrayList<>(); List<int[]> ideals = new ArrayList<>(); List<Object[]> hw = new ArrayList<>(); }
    private static final Lie[] LIE = new Lie[2];
    /** Root data of each ideal of derived(g'') and highest weights (Dynkin labels) of every sector (T6208, T6331). */
    static synchronized Lie lie(boolean reversed) { int k = reversed ? 1 : 0; if (LIE[k] != null) return LIE[k]; Lie L = new Lie(); BiCayleyStandardModelChain c = chain(reversed); List<List<RationalComplex[][]>> ideals = Session88Flow.ideals(c); List<int[]> sec = c.sectors();
        for (int id = 0; id < ideals.size(); id++) { List<RationalComplex[][]> I = ideals.get(id); int dI = realRank(I); Roots best = null; int bestSec = -1;
            for (int s = 0; s < sec.size(); s++) { int d = sec.get(s)[2]; if (d * d - 1 != dI) continue; List<RationalComplex[]> b = c.sectorBasis(sec.get(s)[0], sec.get(s)[1]); Roots r = roots(I, b); if (r.fullSu) { best = r; bestSec = s; break; } }
            need(best != null, "ideal acts as su(d) on some sector"); L.roots.add(best); L.ideals.add(new int[]{id, dI, bestSec});
            List<RationalComplex[]> U = hgs(c.sectorBasis(sec.get(bestSec)[0], sec.get(bestSec)[1])); List<RationalComplex[][]> Hs = new ArrayList<>(); for (int h = 0; h < best.rank; h++) Hs.add(liftH(I, U, h));
            Rational[][] G = zeros(best.rank, best.rank); for (int a = 0; a < best.d; a++) for (int b = 0; b < best.d; b++) if (a != b) for (int x = 0; x < best.rank; x++) for (int y = 0; y < best.rank; y++) G[x][y] = G[x][y].add(R((long) ((x == a ? 1 : 0) - (x == b ? 1 : 0)) * ((y == a ? 1 : 0) - (y == b ? 1 : 0))));
            Rational[][] Gi = inv(G); for (int s = 0; s < sec.size(); s++) { List<Rational[]> W = weights(Hs, c.sectorBasis(sec.get(s)[0], sec.get(s)[1]), best.d); // highest weight w.r.t. phi; Dynkin labels 2(l, a_i)/(a_i, a_i) using the root-coordinate pairing
                Rational[] top = null; Rational topv = null; for (Rational[] w : W) { Rational val = Rational.ZERO; for (int x = 0; x < best.rank; x++) val = val.add(w[x].multiply(R((long) Math.pow(3, best.rank - 1 - x)))); if (topv == null || val.compareTo(topv) > 0) { topv = val; top = w; } }
                int[] dyn = new int[best.simpleRoots.size()]; for (int i = 0; i < dyn.length; i++) { int[] al = best.simpleRoots.get(i); Rational num = R(2).multiply(ipR(top, al, Gi)).divide(ip(al, al, Gi)); need(num.denominator().intValue() == 1, "integral Dynkin label"); dyn[i] = num.numerator().intValue(); }
                int dimTot = 0, dimHw = 0; for (Rational[] w : W) dimTot += w[w.length - 1].numerator().intValue(); dimHw = top[top.length - 1].numerator().intValue();
                L.hw.add(new Object[]{id, s, sec.get(s)[0], sec.get(s)[1], sec.get(s)[2], dyn.length > 0 ? dyn[0] : 0, dyn.length > 1 ? dyn[1] : 0, dimHw, W.size()}); } }
        LIE[k] = L; return L; }
    /**
     * T6208, T6211, T6331 ({@code CCDRFinitePath.local-sm-89}). Input [orientation 0/1]. Per ideal [6213, orientation, ideal, dim, sector used, rank, d, rho(I) = su(d,h), trace form negative definite, simple (irreducible Cartan), #roots, Cartan entries...];
     * per (ideal, sector) highest weight [16213, orientation, ideal, sector, i, j, dim, Dynkin label 1, Dynkin label 2, multiplicity of the highest weight, #distinct weights];
     * LOCAL certificate summary [26213, #oriented edges certified (lc 13, z 2, candidates agree, endpoint cuts distinct, reversal checks all pass), #oriented edges].
     */
    public static RationalMatrix localSm89(RationalVector v) { int[] a = ints(v, "local-sm-89 takes [orientation 0/1]"); need(a.length == 1 && (a[0] == 0 || a[0] == 1), "local-sm-89 takes [orientation 0/1]"); boolean rev = a[0] == 1;
        return tableOf(t -> { Lie L = lie(rev); for (int i = 0; i < L.roots.size(); i++) { Roots r = L.roots.get(i); int[] id = L.ideals.get(i); List<Object> row = new ArrayList<>(Arrays.asList(a[0], id[0], id[1], id[2], r.rank, r.d, r.fullSu, r.negDef, r.simple, r.nRoots)); for (int[] cc : r.cartan) for (int x : cc) row.add(x); t.row(6213, row.toArray()); }
            for (Object[] h : L.hw) { Object[] row = new Object[h.length + 1]; row[0] = a[0]; System.arraycopy(h, 0, row, 1, h.length); t.row(16213, row); }
            t.row(26213, certified(), edges().size()); }); }
    static int certified() { int n = 0; for (Edge e : edges()) if (e.lcDim == 13 && e.zDim == 2 && e.xyBasis && e.xIn && e.yIn && e.xCentral && e.yCentral && e.candidatesX && e.candidatesY && e.endpointCutsDistinct && e.tauCompact && e.tauSwapsL && e.spinSquare && e.adSwapsX && e.adSwapsHalf && e.adNormalisesLc && e.tMapsPx) n++; return n; }

    // ================================================================== Block E: fold-reflection transport, spin lift, holonomy (T6291-T6299)
    /**
     * T6291, T6292, T6297 ({@code CCDRFinitePath.fold-transport-89}). Input []. Reference oriented edge, history pair (w4, w5): [6291, tau compact, tau L_x = L_y, tau = -1 on Pi and +1 on Pi^perp, induced map on N = identity,
     * induced map L_x/N -&gt; L_y/N well defined (rank 2)]; pair choices inside the same plane Pi: per rotation angle (cos, sin) = (3/5, 4/5), (0, 1), (5/13, 12/13) of the orthogonal pair [16291, c, s, product equals tau];
     * non-orthogonal pairs spanning Pi: [26291, q(m, n) != 0, product differs from tau, dim(L_x cap tau' L_x)]; twisted Witt choice over all oriented edges [36291, #edges, #twist differs, #twist maps L_x to L_y].
     */
    public static RationalMatrix foldTransport89(RationalVector v) { noArg(ints(v, "fold-transport-89 takes []"), "fold-transport-89"); return Session77Base.cached("s89ft", () -> { Session69Certificates.Table t = table(); Edge e = ref(false); RationalComplex[][] f = witt(e.px, e.py);
        RationalComplex[] m = Qi.sub(f[0], sigma(f[0])), n = Qi.sub(f[1], sigma(f[1])); RationalComplex[][] tau = Qi.mul(refl(m), refl(n)); Sp Lx = Session88Clifford.Lof(e.px), Ly = Session88Clifford.Lof(e.py), N = cap(Lx, Ly);
        boolean pm = Qi.equal(Qi.apply(tau, m), Qi.scale(m, Qi.ONE.negate())) && Qi.equal(Qi.apply(tau, n), Qi.scale(n, Qi.ONE.negate())); List<RationalComplex[]> perp = new ArrayList<>(); for (int b = 0; b < 10; b++) { RationalComplex[] x = Qi.unit(10, b); x = Qi.sub(x, Qi.scale(m, q(m, x).divide(q(m, m)))); x = Qi.sub(x, Qi.scale(n, q(n, x).divide(q(n, n)))); perp.add(x); }
        for (RationalComplex[] x : perp) if (!Qi.equal(Qi.apply(tau, x), x)) pm = false; boolean nId = true; for (RationalComplex[] x : N.b) if (!Qi.equal(Qi.apply(tau, x), x)) nId = false;
        List<RationalComplex[]> qimg = new ArrayList<>(N.vecs()); for (RationalComplex[] x : Lx.b) qimg.add(Qi.apply(tau, x)); t.row(6291, compact(tau), sameSp(image(tau, Lx), Ly), pm, nId, span(10, qimg).dim() == 5 && cap(Ly, span(10, qimg)).dim() == 5);
        long[][] rot = {{3, 4, 5}, {0, 1, 1}, {5, 12, 13}}; RationalComplex qm = q(m, m), qn = q(n, n); for (long[] r : rot) { RationalComplex c = cq(R(r[0], r[2])), s = cq(R(r[1], r[2])); RationalComplex[] m2 = Qi.add(Qi.scale(m, c), Qi.scale(n, s)), n2 = Qi.sub(Qi.scale(m, s.multiply(qn)), Qi.scale(n, c.multiply(qm))); t.row(16291, R(r[0], r[2]), R(r[1], r[2]), Qi.equal(Qi.mul(refl(m2), refl(n2)), tau)); }
        RationalComplex[] n3 = Qi.add(n, m); RationalComplex[][] tau3 = Qi.mul(refl(m), refl(n3)); t.row(26291, !Qi.isZero(q(m, n3)), !Qi.equal(tau3, tau), cap(Lx, image(tau3, Lx)).dim());
        int tw = 0, tm = 0; for (Edge x : edges()) { if (x.twistDiffers) tw++; if (x.twistMapsL) tm++; } t.row(36291, edges().size(), tw, tm); return t.matrix(); }); }
    /**
     * T6293 ({@code CCDRFinitePath.spin-lift-89}). Input []. Reference edge: [6293, T^2 = -h4 h5 Id, h4 h5, reversed order gives -T, m -&gt; -m gives -T, T^-1 proportional to reversed-history lift, T gamma(v) T^-1 = gamma(tau v) for all 10 basis v,
     * lift status code (1 = PROJECTIVE_SPIN_LIFT[Z2]: fold lines are sign-free, rule 44)]; counts over all oriented edges [16293, #T^2 scalar, #order sign, #m-sign].
     */
    public static RationalMatrix spinLift89(RationalVector v) { noArg(ints(v, "spin-lift-89 takes []"), "spin-lift-89"); return Session77Base.cached("s89sl", () -> { Session69Certificates.Table t = table(); Edge e = ref(false); RationalComplex[][] f = witt(e.px, e.py);
        RationalComplex[] m = Qi.sub(f[0], sigma(f[0])), n = Qi.sub(f[1], sigma(f[1])); RationalComplex[][] G = Qi.mul(gamma32(m), gamma32(n)), Gr = Qi.mul(gamma32(n), gamma32(m)), tau = Qi.mul(refl(m), refl(n));
        RationalComplex[][] GG = Qi.mul(G, G); RationalComplex s = GG[0][0]; boolean scal = Qi.equal(GG, Qi.scale(Qi.identity(32), s)); RationalComplex[][] Gi = Qi.scale(G, Qi.ONE.divide(s));
        boolean inv = Qi.equal(Qi.mul(G, Gr), Qi.scale(Qi.identity(32), Qi.mul(G, Gr)[0][0])); boolean intertw = true; for (int b = 0; b < 10; b++) { RationalComplex[] x = Qi.unit(10, b); if (!Qi.equal(Qi.mul(Qi.mul(G, gamma32(x)), Gi), gamma32(Qi.apply(tau, x)))) intertw = false; }
        t.row(6293, e.spinSquare, e.h4h5, e.orderSign, e.signFlip, inv, intertw, 1); int a1 = 0, a2 = 0, a3 = 0; for (Edge x : edges()) { if (x.spinSquare) a1++; if (x.orderSign) a2++; if (x.signFlip) a3++; } t.row(16293, a1, a2, a3); return t.matrix(); }); }
    /**
     * T6293, T6299 ({@code CCDRFinitePath.holonomy-89}). Input []. [6299, #S88 triangles, #oriented edges whose orthogonalised target label differs from the raw label (S88 representatives not composable around triangles),
     * ambiguity element tau'^-1 tau non-trivial in Stab(L_x) cap Stab(L_y) on the reference edge, holonomy status (2 = BLOCKED_WITH_EXACT_REASON: label-edge transport is choice dependent, U(2)/O(2) fibre)].
     */
    public static RationalMatrix holonomy89(RationalVector v) { noArg(ints(v, "holonomy-89 takes []"), "holonomy-89"); return Session77Base.cached("s89hol", () -> { Session69Certificates.Table t = table(); int tri = 0; for (Session85Complex.Cx c : Session86Selection.allCx()) tri += c.tri.size();
        int moved = 0; for (int[] e : Session88Clifford.edges()) { Session85Complex.Cx c = Session88Clifford.cx(e[0]); if (!sameSp(Session88Clifford.Lof(c.V.get(e[2]).p), Session88Clifford.Lof(Session88Clifford.orth(c.V.get(e[1]).p, c.V.get(e[2]).p)))) moved++; }
        Edge e = ref(false); RationalComplex[][] f = witt(e.px, e.py); RationalComplex[] w4 = Qi.sub(f[0], sigma(f[0])), w4t = Qi.add(f[0], sigma(f[0])), w5 = Qi.sub(f[1], sigma(f[1]));
        RationalComplex[][] tau = Qi.mul(refl(w4), refl(w5)), taut = Qi.mul(refl(w4t), refl(w5)), amb = Qi.mul(taut, tau); // taut^-1 = taut (orthogonal pair)
        Sp Lx = Session88Clifford.Lof(e.px), Ly = Session88Clifford.Lof(e.py); boolean stab = sameSp(image(amb, Lx), Lx) && sameSp(image(amb, Ly), Ly); t.row(6299, tri, moved, stab && !Qi.equal(amb, Qi.identity(10)), 2); return t.matrix(); }); }

    // ================================================================== two-fold A1 criterion and genericity (T6241, T6246, T6248)
    /** Real (sigma-fixed) basis of V_R: c_j + c_{j+5}, i (c_j - c_{j+5}). */
    static RationalComplex[] realBasis(int k) { RationalComplex[] o = Qi.zeros(10); int j = k % 5; if (k < 5) { o[j] = Qi.ONE; o[j + 5] = Qi.ONE; } else { o[j] = Qi.I; o[j + 5] = Qi.I.negate(); } return o; }
    static RationalComplex[] realVec(long[] c) { RationalComplex[] o = Qi.zeros(10); for (int k = 0; k < 10; k++) if (c[k] != 0) o = Qi.add(o, Qi.scale(realBasis(k), cq(c[k]))); return o; }
    /** Complex structure J_L on V_R with L = +i eigenspace (J = i on L, -i on sigma L). */
    static RationalComplex[][] J(Sp L) { List<RationalComplex[]> cols = new ArrayList<>(); for (RationalComplex[] x : L.b) cols.add(x); for (RationalComplex[] x : L.b) cols.add(sigma(x)); RationalComplex[][] B = Session88Clifford.fromCols(cols), Bi = Session88Clifford.inverse(B);
        RationalComplex[][] D = Qi.zero(10, 10); for (int i = 0; i < 10; i++) D[i][i] = i < 5 ? Qi.I : Qi.I.negate(); return Qi.mul(Qi.mul(B, D), Bi); }
    static long lcg(long s) { return (s * 6364136223846793005L + 1442695040888963407L); }
    /**
     * T6241, T6246, T6248 ({@code CCDRFinitePath.two-fold-edge-89}). Input []. With x = reference source label and the frozen PR-CAS89 sample of real planes (seeded integer vectors, |c| &lt;= 2):
     * [6241, #sample planes, #Pi cap L_x = 0, #those with dim(L cap tau L) = 3, #those with L cap tau L = N_Pi = L cap Pi^perp, #complex lines (v, Jv) tested, #complex lines with Pi cap L != 0, #with dim(L cap tau L) = 5];
     * non-orthogonal pairs [16241, #pairs, histogram dim(L cap r_m r_n L) = 3, 4, 5]; J checks [26241, J real, J^2 = -1, J in so(q)]; bad-locus dimension [36241, dim Gr_2(R^10), dim CP^4 (complex lines), codimension].
     */
    public static RationalMatrix twoFoldEdge89(RationalVector v) { noArg(ints(v, "two-fold-edge-89 takes []"), "two-fold-edge-89"); return Session77Base.cached("s89tf", () -> { Session69Certificates.Table t = table(); Edge e = ref(false); Sp L = Session88Clifford.Lof(e.px); RationalComplex[][] Jm = J(L);
        boolean real = compact(Jm), sq = Qi.equal(Qi.mul(Jm, Jm), Qi.scale(Qi.identity(10), Qi.ONE.negate())); boolean so = true; for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) if (!Qi.equal(new RationalComplex[]{q(Qi.apply(Jm, Qi.unit(10, a)), Qi.unit(10, b)).add(q(Qi.unit(10, a), Qi.apply(Jm, Qi.unit(10, b))))}, new RationalComplex[]{Qi.ZERO})) so = false;
        long seed = 89; int planes = 0, avoid = 0, a1 = 0, nOk = 0; int[] hist = new int[6]; int pairs = 0;
        for (int s = 0; s < 40; s++) { long[] c1 = new long[10], c2 = new long[10]; for (int k = 0; k < 10; k++) { seed = lcg(seed); c1[k] = Math.floorMod(seed >>> 33, 5) - 2; seed = lcg(seed); c2[k] = Math.floorMod(seed >>> 33, 5) - 2; }
            RationalComplex[] m = realVec(c1), n0 = realVec(c2); if (Qi.isZero(q(m, m))) continue; RationalComplex[] n = Qi.sub(n0, Qi.scale(m, q(m, n0).divide(q(m, m)))); if (Qi.isZero(n) || Qi.isZero(q(n, n))) continue; planes++;
            Sp Pi = span(10, Arrays.asList(m, n)); boolean av = cap(Pi, L).dim() == 0; RationalComplex[][] tau = Qi.mul(refl(m), refl(n)); Sp img = image(tau, L); int d = cap(L, img).dim();
            List<RationalComplex[]> rows = new ArrayList<>(); rows.add(Qi.apply(Session88Clifford.Q(), m)); rows.add(Qi.apply(Session88Clifford.Q(), n)); Sp perp = ker(10, rows); Sp NPi = cap(L, perp);
            if (av) { avoid++; if (d == 3) a1++; if (d == 3 && sameSp(NPi, cap(L, img))) nOk++; }
            if (!Qi.isZero(q(m, n0)) && !Qi.isZero(q(n0, n0))) { pairs++; hist[cap(L, image(Qi.mul(refl(m), refl(n0)), L)).dim()]++; } }
        int lines = 0, lineHit = 0, line5 = 0; for (int k = 0; k < 10; k++) { RationalComplex[] u = realBasis(k), Ju = Qi.apply(Jm, u); lines++; Sp Pi = span(10, Arrays.asList(u, Ju)); if (cap(Pi, L).dim() > 0) lineHit++; if (cap(L, image(Qi.mul(refl(u), refl(Ju)), L)).dim() == 5) line5++; }
        t.row(6241, planes, avoid, a1, nOk, lines, lineHit, line5); t.row(16241, pairs, hist[3], hist[4], hist[5]); t.row(26241, real, sq, so); t.row(36241, 16, 8, 8); return t.matrix(); }); }
}
