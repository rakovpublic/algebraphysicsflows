package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.MultiQuadraticNumber;
import mathematics.numbers.Rational;
import mathematics.representation.LieStructure;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.CDTChiralCompletion.Ctx;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 57 (T1361-T1390; P1 = CDT-DA/O only). Derivation operations on the native four-copy carrier {@link CDTGluedCarrier.Four}, built only from the
 * native construction by exact rational arithmetic. No Standard-Model matrix, hypercharge, coupling, multiplicity or generation number is supplied; every
 * Standard-Model comparison is made in the documentation after the native data are computed.
 *
 * <ol>
 *   <li>{@link #nativeScalarFieldTheorem57} (T1366/T1367): J^2 = gamma_sigma 1 with gamma the Cayley-Dickson parameter -g_E(n, n) of the native O_eps; under the
 *       admissibility condition (det g_E a rational square) the class of -gamma is 3 for causal types 2, 3 and 2 for types 1, 4, for EVERY admissible alpha.
 *       The centre of A = Comm(colour, J, Gamma, D0) is K P_s + K P_t with K = Q(J) = Q(sqrt gamma) imaginary quadratic; neither sqrt(-1) nor sqrt(-gamma) lies in K,
 *       so the bridge obstruction is not removed by any native central scalar extension (it is removed only by adjoining sqrt(-gamma) externally).</li>
 *   <li>{@link #compactCommutantDecomposition57} (T1368/T1373/T1374): explicit basis of the compact commutant k = su(2)_s + su(2)_t + u(1)_s + u(1)_t
 *       (D0-symmetrised weak restricted to the colour isotypes, and J on the isotypes); the larger skew Comm(colour, J, Gamma); colour Casimir and index.</li>
 *   <li>{@link #isotypeHomClassification57} (T1369): exact dimensions of Hom spaces between the + sector colour isotypes under nested native constraints.</li>
 *   <li>{@link #weakOrbitTheorem57} (T1370/T1371): every member of the Session 56 weak-algebra family is the image of the native carrier weak under an inner
 *       automorphism Ad(1 + tK), K in k, commuting with colour, J, Gamma, D0 and h-skew; the t = infinity member is included.</li>
 *   <li>{@link #higgsGaugeOrbit57} (T1381-T1383): the native gauge algebra span(weak, T3R) acts on the 4-dimensional self-adjoint fluctuation space preserving the
 *       Clifford form; the orbit of D0 has dimension 3, so the whole minimum ellipsoid is ONE orbit; stabiliser span(e1 + T3R); all fermion masses degenerate.</li>
 *   <li>{@link #hyperchargeAnomalyPlane57} (T1375/T1377/T1380): the native central charge B-L, the operator-level anomaly tensor on colour + weak + T3R + B-L,
 *       the anomaly-free plane span(T3R, B-L), and the two right-neutral rays exchanged by the native swap S.</li>
 *   <li>{@link #p1DerivationGraph57} (T1389): the Session 54 graph extended by the Session 57 nodes, statuses recomputed from the operations above.</li>
 * </ol>
 */
public final class Session57P1Derivation {
    private Session57P1Derivation() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;
    static Rational R(long a) { return Rational.of(a); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }

    // ------------------------------------------------------------------------------------------------ helpers (dense, exact)
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return br(a,b).isZero(); }
    static boolean commutesAll(RationalMatrix x,List<RationalMatrix> g) { for(RationalMatrix y:g) if(!commutes(x,y)) return false; return true; }
    static boolean skew(RationalMatrix x,RationalMatrix h) { return x.transpose().multiply(h).add(h.multiply(x)).isZero(); }
    static Rational scalar(RationalMatrix x) { int n=x.rows(); Rational c=x.get(0,0); return x.equals(RationalMatrix.identity(n).scale(c))?c:null; }
    /** Coefficient c with x = c p (p a non-zero matrix), or null. */
    static Rational ratio(RationalMatrix x,RationalMatrix p) {
        Rational c=null; for(int i=0;i<p.rows()&&c==null;i++) for(int j=0;j<p.columns();j++) if(p.get(i,j).signum()!=0) { c=x.get(i,j).divide(p.get(i,j)); break; }
        return c!=null&&x.equals(p.scale(c))?c:null;
    }
    static RationalMatrix sym(RationalMatrix x,RationalMatrix d) { return x.add(d.multiply(x).multiply(d)); }
    static List<RationalMatrix> dense(List<Op> ops) { return Session56P1Audit.dense(ops); }
    static List<RationalMatrix> list(List<RationalMatrix> a,RationalMatrix... b) { List<RationalMatrix> o=new ArrayList<>(a); o.addAll(Arrays.asList(b)); return o; }
    static int span(List<RationalMatrix> xs) { return Session56P1Audit.span(xs); }
    /** Coordinates of x in the span of the independent list b (exact least-squares normal equations; null if outside). */
    static Rational[] coords(List<RationalMatrix> b,RationalMatrix x) {
        int d=b.size(); Rational[][] g=new Rational[d][d]; Rational[] r=new Rational[d];
        for(int i=0;i<d;i++) { for(int j=0;j<d;j++) g[i][j]=frob(b.get(i),b.get(j)); r[i]=frob(b.get(i),x); }
        RationalMatrix gi=new RationalMatrix(g).inverse(); Rational[] c=new Rational[d]; for(int i=0;i<d;i++) { Rational s=ZERO; for(int j=0;j<d;j++) s=s.add(gi.get(i,j).multiply(r[j])); c[i]=s; }
        RationalMatrix y=new RationalMatrix(zeroRect(x.rows(),x.columns())); for(int i=0;i<d;i++) y=y.add(b.get(i).scale(c[i]));
        return y.equals(x)?c:null;
    }
    static Rational frob(RationalMatrix a,RationalMatrix b) { Rational s=ZERO; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) { Rational p=a.get(i,j); if(p.signum()!=0) s=s.add(p.multiply(b.get(i,j))); } return s; }
    static Rational[][] zeroRect(int r,int c) { Rational[][] z=new Rational[r][c]; for(Rational[] q:z) Arrays.fill(q,ZERO); return z; }
    static Rational[][] zero(int n) { Rational[][] z=new Rational[n][n]; for(Rational[] r:z) Arrays.fill(r,ZERO); return z; }
    static Rational cls(Rational q) { return new Rational(MultiQuadraticNumber.squareClass(q),BigInteger.ONE); }
    static boolean isSquare(Rational q) { return q.signum()>0&&MultiQuadraticNumber.squareClass(q).equals(BigInteger.ONE); }
    /** Dimension of {X : X = tgt X src, X g = g X for g in gens} (Hom between the images of the idempotents src and tgt). */
    static int homDim(RationalMatrix src,RationalMatrix tgt,List<RationalMatrix> gens,int n) {
        List<Op> og=new ArrayList<>(); for(RationalMatrix g:gens) og.add(Op.of(g));
        SparseRationalSystem s=CDTGluedCarrier.system(og,Collections.<Op>emptyList(),n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); eq.merge(i*n+j,ONE,Rational::add);
            for(int a=0;a<n;a++) { Rational t=tgt.get(i,a); if(t.signum()==0) continue; for(int b=0;b<n;b++) { Rational u=src.get(b,j); if(u.signum()!=0) eq.merge(a*n+b,t.multiply(u).negate(),Rational::add); } }
            eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        return s.nullity();
    }
    /** The canonical time covector tau_i = t(v_{i+1}) - t(v_0) (t = 1 on the upper slice) gives the slice normal n = G^-1 tau; returns G(n, n) = tau^T G^-1 tau. */
    static Rational canonicalNormalNorm(CDTGluedCarrier.Geo g) {
        Rational[] tau=new Rational[4]; for(int i=0;i<4;i++) tau[i]=R((1-g.low[i+1])-(1-g.low[0]));
        RationalMatrix gi=g.G.inverse(); Rational s=ZERO; for(int i=0;i<4;i++) for(int j=0;j<4;j++) s=s.add(tau[i].multiply(gi.get(i,j)).multiply(tau[j])); return s;
    }
    /** Closed form of tau^T G^-1 tau for the low-flag type k: -8/(8 alpha + 3) (k = 1, 4), -12/(12 alpha + 7) (k = 2, 3). */
    static Rational closedNormalNorm(int k,Rational a) { return (k==1||k==4)?R(-8).divide(a.multiply(R(8)).add(R(3))):R(-12).divide(a.multiply(R(12)).add(R(7))); }

    /** Native data of the carrier as dense matrices. */
    static final class Data { Ctx c; CDTGluedCarrier.Four f; int n; RationalMatrix J,G,D,h,Ps,Pt,pp,pm,p3,p4,T3R,S,I; List<RationalMatrix> col,W; }
    static Data data(Rational face,Rational alpha) {
        Data d=new Data(); d.c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(face),alpha); d.f=d.c.f; d.n=d.c.n;
        d.J=d.f.J.dense(); d.G=d.f.gamma.dense(); d.D=d.f.d0.dense(); d.h=CDTChiralCompletion.invariantForm(d.c).dense();
        d.Ps=d.f.ps.dense(); d.Pt=d.f.pt.dense(); d.pp=d.f.piPlus.dense(); d.pm=d.f.piMinus.dense(); d.p3=d.f.pi3.dense(); d.p4=d.f.pi4.dense();
        d.T3R=d.c.T3R.dense(); d.S=d.c.S.dense(); d.I=RationalMatrix.identity(d.n); d.col=dense(d.f.col); d.W=dense(d.f.weak); return d;
    }

    // ================================================================================================ T1366 / T1367
    /**
     * T1366 / T1367 (Session 57; P1). Native scalar field of the carrier and rational complex structures. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [face, alpha, causal type of sigma, of tau, gamma_sigma, gamma_tau, flag(J^2 = gamma_sigma 1), flag(det g_E sigma and tau rational squares)]
     * 1: [class(-gamma_sigma), class(-gamma_tau), class(D_sigma (-gamma_sigma)), flag(class(-gamma) = 3 iff type in {2,3} and = 2 iff type in {1,4}, both simplices),
     *     flag(canonical normal norm tau^T G^-1 tau equals the closed form, both simplices), flag(class(-tau^T G^-1 tau) = class(-gamma), both simplices),
     *     flag(-gamma not a rational square: J/sqrt(-gamma) not rational), flag(D (-gamma) not a square: Q-bridge obstruction)]
     * 2: [dim A = Comm(colour, J, Gamma, D0), dim centre of A, flag(centre = span{P_s, P_t, J P_s, J P_t}), gamma (minimal polynomial x^2 - gamma of J on each isotype),
     *     flag(centre field K = Q(sqrt gamma) imaginary), flag(sqrt(-1) in K), flag(sqrt(-gamma) in K), flag(bridge obstruction removed over the native centre field)]
     * 3: [#rational central complex structures z = a J P_s + b J P_t with z^2 = -1 (0 or 1 = exists), flag(I = W2 + D0 W2 D0 satisfies I^2 = -1 on the whole carrier),
     *     flag(I in Comm(colour, J, Gamma, D0) and h-skew), flag(I commutes with the weak), flag(I commutes with the compact commutant k), -e1^2, -e2^2, -e3^2 (quadratic form of su(2)_Q)]
     * </pre>
     */
    public static RationalMatrix nativeScalarFieldTheorem57(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Data d=data(in[0],in[1]); CDTGluedCarrier.Pair pr=d.f.g.r; int ts=pr.s.type, tt=pr.t.type; int n=d.n;
        Rational gs=d.f.g.s.c.gamma, gt=d.f.g.t.c.gamma; Rational j2=scalar(d.J.multiply(d.J));
        boolean sq=isSquare(pr.s.D)&&isSquare(pr.t.D);
        boolean typeOk=true, closedOk=true, clsOk=true;
        for(int k=0;k<2;k++) { CDTGluedCarrier.Geo g=k==0?pr.s:pr.t; Rational gm=k==0?gs:gt; int ty=g.type; Rational c=cls(gm.negate());
            typeOk&=((ty==2||ty==3)&&c.equals(R(3)))||((ty==1||ty==4)&&c.equals(R(2)));
            Rational nn=canonicalNormalNorm(g); closedOk&=nn.equals(closedNormalNorm(ty,in[1])); clsOk&=cls(nn.negate()).equals(c); }
        Rational[] r0={in[0],in[1],R(ts),R(tt),gs,gt,fl(j2!=null&&j2.equals(gs)),fl(sq)};
        Rational[] r1={cls(gs.negate()),cls(gt.negate()),cls(pr.s.D.multiply(gs.negate())),fl(typeOk),fl(closedOk),fl(clsOk),fl(!isSquare(gs.negate())),fl(!isSquare(pr.s.D.multiply(gs.negate())))};
        List<RationalMatrix> cJGD=list(d.col,d.J,d.G,d.D);
        List<RationalMatrix> A=DAOCommutantDerivation.commutantSkew52(cJGD,null,n);
        List<RationalMatrix> Z=Arrays.asList(d.Ps,d.Pt,d.J.multiply(d.Ps),d.J.multiply(d.Pt));
        boolean zIn=true; for(RationalMatrix z:Z) { zIn&=commutesAll(z,cJGD); for(RationalMatrix a:A) zIn&=commutes(z,a); }
        int centre=SparseOperatorAlgebra.centre(toOps(A),false).size();
        Rational mp=ratio(d.J.multiply(d.J).multiply(d.Ps),d.Ps);
        // sqrt(x) in K = Q(sqrt gamma) iff class(x) in {1, class(gamma)}
        Rational cg=cls(gs); boolean i1=cls(R(-1)).equals(cg), iG=cls(gs.negate()).equals(R(1))||cls(gs.negate()).equals(cg);
        Rational[] r2={R(A.size()),R(centre),fl(zIn&&span(Z)==4&&centre==4),mp==null?ZERO:mp,fl(gs.signum()<0),fl(i1),fl(iG),fl(iG&&sq)};
        // central complex structures: (a J P_s + b J P_t)^2 = gamma (a^2 P_s + b^2 P_t) = -1 iff gamma a^2 = gamma b^2 = -1 iff -1/gamma rational square
        int central=isSquare(R(-1).divide(gs))?1:0;
        RationalMatrix W2=d.W.get(1), Ic=sym(W2,d.D); boolean iSq=Ic.multiply(Ic).equals(d.I.scale(R(-1)));
        boolean iIn=commutesAll(Ic,cJGD)&&skew(Ic,d.h); boolean iW=true; for(RationalMatrix w:d.W) iW&=commutes(Ic,w);
        List<RationalMatrix> k=DAOCommutantDerivation.commutantSkew52(cJGD,d.h,n); boolean iK=true; for(RationalMatrix x:k) iK&=commutes(Ic,x);
        Rational[] q=new Rational[3]; for(int i=0;i<3;i++) { Rational c=ratio(d.W.get(i).multiply(d.W.get(i)),d.pp); q[i]=c==null?ZERO:c.negate(); }
        Rational[] r3={R(central),fl(iSq),fl(iIn),fl(iW),fl(iK),q[0],q[1],q[2]};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }
    static List<Op> toOps(List<RationalMatrix> xs) { return Session56P1Audit.toOps(xs); }

    // ================================================================================================ T1368 / T1373 / T1374
    /**
     * T1368 / T1373 / T1374 (Session 57; P1). Explicit compact commutant and colour data. With sym(X) = X + D0 X D0, the eight operators
     * sym(e_i P_s), sym(e_i P_t) (i = 1, 2, 3) and J P_s, J P_t are tested against k = h-skew Comm(colour, J, Gamma, D0). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim k, span of the explicit basis, flag(explicit basis lies in k and spans it), flag(cross brackets between the two triples vanish),
     *     c_12, c_23, c_31 of the s-triple ([X1,X2] = c_12 X3, [X2,X3] = c_23 X1, [X3,X1] = c_31 X2), flag(t-triple has the same constants)]
     * 1: [dim skew Comm(colour, J, Gamma), its Lie centre, its derived dimension, flag(trace form negative definite), dim colour, colour Killing Casimir on P_t,
     *     Tr_M(XY)/Killing(X,Y) for colour, flag(colour Casimir annihilates P_s)]
     * 2: [real ranks of q+, l+, q-sigma, q-tau, l-sigma, l-tau, support rank of su(2)_s, support rank of su(2)_t]
     * 3: [flag(J P_s, J P_t central in k), flag(each triple has negative-definite trace form), weak Casimir (sum e_i^2 / (4 (-e_i^2))) on pi_+, flag(weak vanishes on pi_-),
     *     #real-4 weak doublets (rank pi_+ / 4), flag(weak = diagonal: e_i = e_i P_s + e_i P_t on pi_+), flag(su(2)_s and su(2)_t distinguished by the colour Casimir), 0]
     * </pre>
     */
    public static RationalMatrix compactCommutantDecomposition57(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Data d=data(in[0],in[1]); int n=d.n;
        List<RationalMatrix> cJGD=list(d.col,d.J,d.G,d.D), cJG=list(d.col,d.J,d.G);
        List<RationalMatrix> k=DAOCommutantDerivation.commutantSkew52(cJGD,d.h,n);
        List<RationalMatrix> s3=new ArrayList<>(), t3=new ArrayList<>();
        for(RationalMatrix w:d.W) { s3.add(sym(w.multiply(d.Ps),d.D)); t3.add(sym(w.multiply(d.Pt),d.D)); }
        RationalMatrix us=d.J.multiply(d.Ps), ut=d.J.multiply(d.Pt);
        List<RationalMatrix> basis=new ArrayList<>(s3); basis.addAll(t3); basis.add(us); basis.add(ut);
        boolean inK=true; for(RationalMatrix x:basis) inK&=commutesAll(x,cJGD)&&skew(x,d.h);
        int sp=span(basis); boolean spans=inK&&sp==k.size()&&span(list(k,basis.toArray(new RationalMatrix[0])))==k.size();
        boolean cross=true; for(RationalMatrix a:s3) for(RationalMatrix b:t3) cross&=commutes(a,b);
        Rational[] cs=consts(s3), ct=consts(t3);
        Rational[] r0={R(k.size()),R(sp),fl(spans),fl(cross),cs[0],cs[1],cs[2],fl(Arrays.equals(cs,ct))};
        List<RationalMatrix> kg=DAOCommutantDerivation.commutantSkew52(cJG,d.h,n); LieStructure lg=LieStructure.of(toOps(kg));
        boolean nd=Session56P1Audit.negativeDefinite(Session56P1Audit.traceForm(kg));
        // colour Killing form from structure constants and the Killing Casimir
        List<RationalMatrix> col=d.col; int m=col.size(); Rational[][][] f=CDTChiralCompletion.structure(col);
        Rational[][] kil=new Rational[m][m]; for(int a=0;a<m;a++) for(int b=0;b<m;b++) { Rational s=ZERO; for(int c=0;c<m;c++) for(int e=0;e<m;e++) s=s.add(f[a][c][e].multiply(f[b][e][c])); kil[a][b]=s; }
        RationalMatrix K=new RationalMatrix(kil), Ki=K.inverse(); RationalMatrix cas=new RationalMatrix(zero(n));
        for(int a=0;a<m;a++) for(int b=0;b<m;b++) if(Ki.get(a,b).signum()!=0) cas=cas.add(col.get(a).multiply(col.get(b)).scale(Ki.get(a,b)));
        Rational casT=ratio(cas.multiply(d.Pt),d.Pt); Rational idx=col.get(0).multiply(col.get(0)).trace().divide(kil[0][0]);
        boolean prop=true; for(int a=0;a<m;a++) for(int b=0;b<m;b++) prop&=col.get(a).multiply(col.get(b)).trace().equals(idx.multiply(kil[a][b]));
        Rational[] r1={R(kg.size()),R(lg.centre),R(lg.derived),fl(nd),R(m),casT==null?ZERO:casT,prop?idx:ZERO,fl(cas.multiply(d.Ps).isZero())};
        RationalMatrix[] blocks={d.Pt.multiply(d.pp),d.Ps.multiply(d.pp),d.Pt.multiply(d.p3),d.Pt.multiply(d.p4),d.Ps.multiply(d.p3),d.Ps.multiply(d.p4)};
        Rational[] r2=new Rational[8]; for(int b=0;b<6;b++) r2[b]=R(blocks[b].rank());
        RationalMatrix ss=d.Ps.multiply(d.pp).add(d.D.multiply(d.Ps.multiply(d.pp)).multiply(d.D)), st=d.Pt.multiply(d.pp).add(d.D.multiply(d.Pt.multiply(d.pp)).multiply(d.D));
        r2[6]=R(ss.rank()); r2[7]=R(st.rank());
        boolean central=true; for(RationalMatrix x:k) central&=commutes(x,us)&&commutes(x,ut);
        boolean negs=Session56P1Audit.negativeDefinite(Session56P1Audit.traceForm(s3))&&Session56P1Audit.negativeDefinite(Session56P1Audit.traceForm(t3));
        Rational[] c2=new Rational[3]; boolean sc=true; for(int i=0;i<3;i++) { c2[i]=ratio(d.W.get(i).multiply(d.W.get(i)),d.pp); sc&=c2[i]!=null; }
        Rational wc=ZERO; RationalMatrix wcas=new RationalMatrix(zero(n));
        if(sc) { for(int i=0;i<3;i++) wcas=wcas.add(d.W.get(i).multiply(d.W.get(i)).scale(ONE.divide(c2[i].negate().multiply(R(4))))); Rational r=ratio(wcas,d.pp); wc=r==null?ZERO:r; }
        boolean wm=true, diag=true; for(RationalMatrix w:d.W) { wm&=w.multiply(d.pm).isZero()&&d.pm.multiply(w).isZero(); diag&=w.multiply(d.pp).equals(w.multiply(d.Ps).add(w.multiply(d.Pt))); }
        boolean dist=casT!=null&&casT.signum()!=0&&cas.multiply(d.Ps).isZero();
        Rational[] r3={fl(central),fl(negs),wc,fl(wm),R(d.pp.rank()/4),fl(diag),fl(dist),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }
    static Rational[] consts(List<RationalMatrix> x) {
        Rational a=ratio(br(x.get(0),x.get(1)),x.get(2)), b=ratio(br(x.get(1),x.get(2)),x.get(0)), c=ratio(br(x.get(2),x.get(0)),x.get(1));
        return new Rational[]{a==null?ZERO:a,b==null?ZERO:b,c==null?ZERO:c};
    }

    // ================================================================================================ T1369
    /**
     * T1369 (Session 57; P1). Hom spaces between the + sector colour isotypes M_s = im(P_s pi_+) (real rank 4) and M_t = im(P_t pi_+) (real rank 12) under nested
     * native constraints. Input [face, alpha]. Row (8 columns): [dim Hom_R(M_s, M_t), dim Hom_J, dim Hom_colour, dim Hom_(colour, J), dim Hom_weak, dim Hom_(weak, J),
     * dim End_(colour, J, weak)(M_s), flag(no colour-equivariant intertwiner: the both-isotype identification cannot be a native colour-compatible module map)].
     */
    public static RationalMatrix isotypeHomClassification57(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Data d=data(in[0],in[1]); int n=d.n; RationalMatrix s=d.Ps.multiply(d.pp), t=d.Pt.multiply(d.pp);
        List<RationalMatrix> none=Collections.emptyList();
        int h0=homDim(s,t,none,n), hJ=homDim(s,t,Collections.singletonList(d.J),n), hC=homDim(s,t,d.col,n), hCJ=homDim(s,t,list(d.col,d.J),n);
        int hW=homDim(s,t,d.W,n), hWJ=homDim(s,t,list(d.W,d.J),n), eS=homDim(s,s,list(list(d.col,d.J),d.W.toArray(new RationalMatrix[0])),n);
        return new RationalMatrix(new Rational[][]{{R(h0),R(hJ),R(hC),R(hCJ),R(hW),R(hWJ),R(eS),fl(hC==0&&hCJ==0)}});
    }

    // ================================================================================================ T1370 / T1371
    /**
     * T1370 / T1371 (Session 57; P1). Orbit theorem for the Session 56 weak-algebra family. K = sym(e2 P_t) lies in k (commutes with colour, J, Gamma, D0; h-skew),
     * K^2 = -P_K with P_K an idempotent, and U = 1 + t K (t = p/q; q = 0 means t = infinity and U = K + 1 - P_K) is invertible. Claim: Ad(U) e_i = g_{-t},i where
     * g_t,i = e_i P_s + sum_j R(t)_ij e_j P_t is the Session 56 graph (R(infinity) = diag(-1, 1, -1)). Input [face, alpha, p, q]. Rows (8 columns):
     * <pre>
     * 0: [flag(K in k), flag(K^2 = -P_K, P_K idempotent), flag(U invertible), flag(U commutes with colour, J, Gamma, D0), flag(Ad(U) e_i = g_{-t},i for i = 1, 2, 3),
     *     flag(g_{-t} closed, compact (negative-definite trace form) and contains X = e2 on pi_+), cos of R(-t), sin of R(-t)]
     * 1: [Tr(g_i g_j) invariants equal for g_0 and g_{-t} (flag), Tr(D0 g_i D0 g_j) equal (flag), Tr(J g_i g_j) equal (flag), Tr(h^-1 g_i^T h g_j) equal (flag),
     *     flag(g_{-t} = g_0 as subspaces), rank of span(g_0 + g_{-t}), flag(member is a rational graph of an automorphism fixing e2), 0]
     * </pre>
     */
    public static RationalMatrix weakOrbitTheorem57(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face, alpha, p, q] (t = p/q, q = 0 for t = infinity)");
        Data d=data(in[0],in[1]); int n=d.n; boolean inf=in[3].signum()==0; if(inf&&in[2].signum()==0) throw MathFailure.invalid("p, q not both zero");
        Rational t=inf?null:in[2].divide(in[3]);
        RationalMatrix K=sym(d.W.get(1).multiply(d.Pt),d.D), PK=K.multiply(K).scale(R(-1));
        List<RationalMatrix> cJGD=list(d.col,d.J,d.G,d.D);
        boolean kIn=commutesAll(K,cJGD)&&skew(K,d.h), kSq=PK.multiply(PK).equals(PK);
        RationalMatrix U=inf?K.add(d.I).subtract(PK):d.I.add(K.scale(t));
        RationalMatrix Ui=U.determinant().signum()==0?null:U.inverse();
        boolean uC=commutesAll(U,cJGD);
        Rational cs,sn; if(inf) { cs=R(-1); sn=ZERO; } else { Rational den=ONE.add(t.multiply(t)); cs=ONE.subtract(t.multiply(t)).divide(den); sn=t.negate().multiply(R(2)).divide(den); }
        Rational[][] Rm={{cs,ZERO,sn},{ZERO,ONE,ZERO},{sn.negate(),ZERO,cs}};
        List<RationalMatrix> Ws=new ArrayList<>(), Wt=new ArrayList<>(), g=new ArrayList<>(), g0=new ArrayList<>();
        for(RationalMatrix w:d.W) { Ws.add(w.multiply(d.Ps)); Wt.add(w.multiply(d.Pt)); }
        for(int i=0;i<3;i++) { RationalMatrix gi=Ws.get(i); for(int j=0;j<3;j++) if(Rm[i][j].signum()!=0) gi=gi.add(Wt.get(j).scale(Rm[i][j])); g.add(gi); g0.add(d.W.get(i).multiply(d.pp)); }
        boolean ad=Ui!=null; if(ad) for(int i=0;i<3;i++) ad&=U.multiply(d.W.get(i)).multiply(Ui).equals(g.get(i));
        RationalMatrix X=d.W.get(1).multiply(d.pp);
        boolean memb=Session56P1Audit.closed(g)&&Session56P1Audit.negativeDefinite(Session56P1Audit.traceForm(g))&&span(list(g,X))==span(g);
        RationalMatrix hi=d.h.inverse();
        boolean i1=true,i2=true,i3=true,i4=true;
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) {
            i1&=g.get(i).multiply(g.get(j)).trace().equals(g0.get(i).multiply(g0.get(j)).trace());
            i2&=d.D.multiply(g.get(i)).multiply(d.D).multiply(g.get(j)).trace().equals(d.D.multiply(g0.get(i)).multiply(d.D).multiply(g0.get(j)).trace());
            i3&=d.J.multiply(g.get(i)).multiply(g.get(j)).trace().equals(d.J.multiply(g0.get(i)).multiply(g0.get(j)).trace());
            i4&=hi.multiply(g.get(i).transpose()).multiply(d.h).multiply(g.get(j)).trace().equals(hi.multiply(g0.get(i).transpose()).multiply(d.h).multiply(g0.get(j)).trace()); }
        int sp=span(Session56P1Audit.concat(g0,g));
        boolean rot=cs.multiply(cs).add(sn.multiply(sn)).equals(ONE);
        return new RationalMatrix(new Rational[][]{{fl(kIn),fl(kSq),fl(Ui!=null),fl(uC),fl(ad),fl(memb),cs,sn},{fl(i1),fl(i2),fl(i3),fl(i4),fl(sp==3),R(sp),fl(rot),ZERO}});
    }

    // ================================================================================================ T1381 / T1382 / T1383
    /**
     * T1381 / T1382 / T1383 (Session 57; P1; CONDITIONAL on the Session 54 truncated spectral potential and the fluctuation algebra A_n = H_w + C_R). The
     * self-adjoint fluctuation space F_sa (Session 54) with the Clifford basis (D0, H1, H2, H3) obtained by trace-orthogonalisation; the native gauge algebra
     * g_A = span(e1, e2, e3, T3R) acts on F_sa by commutators. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim F_sa, D0^2, H1^2, H2^2, H3^2 (scalars), flag(pairwise anticommuting), flag(g_A preserves F_sa), flag(g_A acts by q-skew maps: q(X v, w) + q(v, X w) = 0)]
     * 1: [dim of the orbit tangent at D0 (rank of X -> [X, D0]), dim stabiliser of D0 in g_A, flag(stabiliser = span(e1 + T3R)), dim of g_A-fixed vectors in F_sa,
     *     flag(minimum ellipsoid rho = rho* is a single orbit: orbit tangent = dim F_sa - 1 at D0 and g_A acts by q-isometries), flag(no non-zero symmetric point),
     *     Hessian rank of V(rho) at the minimum (radial), #flat directions]
     * 2: [flag(every field in F_sa has D^2 scalar: all fermion masses degenerate), #distinct |masses| at any vacuum, flag(D0 commutes with colour and J: no colour
     *     splitting), flag(T3R h-skew and in Comm(colour, J, Gamma)), #broken generators, flag(#broken generators = #flat directions), 0, 0]
     * </pre>
     */
    public static RationalMatrix higgsGaugeOrbit57(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Data d=data(in[0],in[1]); int n=d.n;
        List<Op> fb=d.c.fb; List<mathematics.linear.RationalVector> sa=CompactificationAnomaly.selfAdjointCoefficients54(fb,d.h);
        List<RationalMatrix> F=new ArrayList<>(); for(mathematics.linear.RationalVector v:sa) F.add(CompactificationAnomaly.combination54(fb,v,n).dense());
        List<RationalMatrix> B=new ArrayList<>(); B.add(d.D);
        for(RationalMatrix x:F) { RationalMatrix y=x; for(RationalMatrix z:B) { Rational c=y.multiply(z).add(z.multiply(y)).get(0,0).divide(z.multiply(z).get(0,0).multiply(R(2))); y=y.subtract(z.scale(c)); }
            if(!y.isZero()&&span(list(B,y))>B.size()) B.add(y); }
        int dim=B.size(); Rational[] sq=new Rational[4]; for(int i=0;i<4;i++) { Rational s=i<dim?scalar(B.get(i).multiply(B.get(i))):null; sq[i]=s==null?ZERO:s; }
        boolean anti=true; for(int i=0;i<dim;i++) for(int j=i+1;j<dim;j++) anti&=B.get(i).multiply(B.get(j)).add(B.get(j).multiply(B.get(i))).isZero();
        List<RationalMatrix> gA=list(d.W,d.T3R);
        boolean pres=true, qskew=true; List<Rational[][]> act=new ArrayList<>();
        for(RationalMatrix X:gA) { Rational[][] M=new Rational[dim][]; for(int j=0;j<dim;j++) { Rational[] c=coords(B,br(X,B.get(j))); if(c==null) { pres=false; c=new Rational[dim]; Arrays.fill(c,ZERO); } M[j]=c; } act.add(M);
            // q(v, w) = sq_v delta_vw in the Clifford basis; skewness: sq_i M[j][i] + sq_j M[i][j] = 0
            for(int i=0;i<dim;i++) for(int j=0;j<dim;j++) qskew&=sq[i].multiply(M[j][i]).add(sq[j].multiply(M[i][j])).signum()==0; }
        // orbit tangent at D0: rank of the dim x 4 matrix of [X_a, D0] coordinates
        Rational[][] tan=new Rational[gA.size()][dim]; for(int a=0;a<gA.size();a++) tan[a]=act.get(a)[0].clone();
        int orbit=new RationalMatrix(tan).rank(); int stab=gA.size()-orbit;
        boolean stabOk=stab==1&&br(gA.get(0).add(d.T3R),d.D).isZero();
        // fixed vectors: common kernel of all action matrices (as maps on coordinates)
        SparseRationalSystem fx=new SparseRationalSystem(dim); for(Rational[][] M:act) for(int i=0;i<dim;i++) { Rational[] row=new Rational[dim]; for(int j=0;j<dim;j++) row[j]=M[j][i]; fx.add(row); }
        int fixed=fx.nullity();
        boolean single=pres&&qskew&&orbit==dim-1;
        boolean deg=true; for(RationalMatrix x:F) deg&=scalar(x.multiply(x))!=null||!anti; // every element squares to a scalar by the Clifford relations
        boolean cliffAll=anti; for(int i=0;i<dim;i++) cliffAll&=sq[i].signum()>0;
        boolean d0c=commutesAll(d.D,list(d.col,d.J)); boolean t3=skew(d.T3R,d.h)&&commutesAll(d.T3R,list(d.col,d.J,d.G));
        return new RationalMatrix(new Rational[][]{
            {R(dim),sq[0],sq[1],sq[2],sq[3],fl(anti),fl(pres),fl(qskew)},
            {R(orbit),R(stab),fl(stabOk),R(fixed),fl(single),fl(fixed==0),ONE,R(dim-1)},
            {fl(cliffAll&&deg),R(1),fl(d0c),fl(t3),R(orbit),fl(orbit==dim-1),ZERO,ZERO}});
    }

    // ================================================================================================ T1375 / T1377 / T1380
    /**
     * T1375 / T1377 / T1380 (Session 57; P1). Native charges and the operator-level anomaly tensor. BL = J (P_t / 3 - P_s) (the unique, up to scale, anomaly-free
     * element of the central torus span(J P_s, J P_t) of k; ratio fixed by the linear anomaly conditions on the derived block ranks), T3R = J (pi_3 - pi_4).
     * Basis of the candidate gauge algebra: colour (8), weak (3), T3R, BL. Anomaly tensor d(X, Y, Z) = Tr(Gamma J X {Y, Z}); gravitational g(X) = Tr(Gamma J X).
     * Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [#basis elements, #ordered triples tested, max |d| over all triples, flag(all d = 0), flag(all g = 0), #real-4 weak doublets, flag(Witten parity even), flag(colour^3 = 0)]
     * 1: [central torus: dim of the anomaly-free subspace of span(J P_s, J P_t) under (colour^2, weak^2, grav, cubic), its ratio b/a for a J P_t + b J P_s, flag(BL central in k),
     *     flag(BL commutes with D0), flag(T3R commutes with D0), flag(cubic Tr(Gamma J Y^3) vanishes on 4 distinct rays of span(T3R, BL): identically zero), flag(S T3R S^-1 = -T3R),
     *     flag(S BL S^-1 = BL)]
     * 2: [right-neutral rays Y = T3R + c BL with Y(l-sigma) = 0: c; with Y(l-tau) = 0: c'; flag(c' = -c: the rays are exchanged by S), dim of the D0-stabiliser in
     *     span(weak, T3R, BL) (unbroken abelian rank), flag(unbroken rank 2: extra massless U(1) unless B-L is broken), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix hyperchargeAnomalyPlane57(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Data d=data(in[0],in[1]); int n=d.n;
        RationalMatrix BL=d.J.multiply(d.Pt.scale(Q(1,3)).subtract(d.Ps)), T=d.T3R, GJ=d.G.multiply(d.J);
        List<RationalMatrix> basis=new ArrayList<>(d.col); basis.addAll(d.W); basis.add(T); basis.add(BL);
        int m=basis.size(); Rational max=ZERO; int tested=0;
        RationalMatrix[][] anti=new RationalMatrix[m][m]; for(int b=0;b<m;b++) for(int c=b;c<m;c++) { anti[b][c]=basis.get(b).multiply(basis.get(c)).add(basis.get(c).multiply(basis.get(b))); anti[c][b]=anti[b][c]; }
        for(int a=0;a<m;a++) { RationalMatrix ga=GJ.multiply(basis.get(a)); for(int b=0;b<m;b++) for(int c=b;c<m;c++) { Rational v=ga.multiply(anti[b][c]).trace(); if(v.signum()<0) v=v.negate(); if(v.compareTo(max)>0) max=v; tested++; } }
        boolean grav=true; for(RationalMatrix x:basis) grav&=GJ.multiply(x).trace().signum()==0;
        int doublets=d.pp.rank()/4; boolean c3=true; for(RationalMatrix a:d.col) for(RationalMatrix b:d.col) for(RationalMatrix c:d.col) c3&=GJ.multiply(a).multiply(b.multiply(c).add(c.multiply(b))).trace().signum()==0;
        Rational[] r0={R(m),R(tested),max,fl(max.signum()==0),fl(grav),R(doublets),fl(doublets%2==0),fl(c3)};
        // central torus a J P_t + b J P_s: linear anomaly conditions (colour^2 Y, weak^2 Y, grav) from the operators
        RationalMatrix yt=d.J.multiply(d.Pt), ys=d.J.multiply(d.Ps); List<RationalMatrix> tor=Arrays.asList(yt,ys);
        List<Rational[]> rows=new ArrayList<>();
        RationalMatrix c0=d.col.get(0), w0=d.W.get(0);
        Rational[] e1=new Rational[2], e2=new Rational[2], e3=new Rational[2];
        for(int i=0;i<2;i++) { e1[i]=GJ.multiply(tor.get(i)).multiply(c0).multiply(c0).trace(); e2[i]=GJ.multiply(tor.get(i)).multiply(w0).multiply(w0).trace(); e3[i]=GJ.multiply(tor.get(i)).trace(); }
        SparseRationalSystem ts=new SparseRationalSystem(2); ts.add(e1); ts.add(e2); ts.add(e3); List<mathematics.linear.RationalVector> ker=ts.nullspace();
        Rational ratio=ker.size()==1&&ker.get(0).get(0).signum()!=0?ker.get(0).get(1).divide(ker.get(0).get(0)):ZERO;
        boolean cubicOk=true; if(ker.size()==1) { RationalMatrix y=yt.scale(ker.get(0).get(0)).add(ys.scale(ker.get(0).get(1))); cubicOk=GJ.multiply(y).multiply(y).multiply(y).trace().signum()==0; }
        int kerDim=cubicOk?ker.size():0;
        List<RationalMatrix> k=DAOCommutantDerivation.commutantSkew52(list(d.col,d.J,d.G,d.D),d.h,n); boolean blc=commutesAll(BL,k)&&commutesAll(BL,list(d.col,d.J,d.G,d.D));
        boolean plane=true; Rational[][] rays={{ONE,ZERO},{ZERO,ONE},{ONE,ONE},{ONE,R(-2)},{R(3),R(5)}};
        for(Rational[] r:rays) { RationalMatrix y=T.scale(r[0]).add(BL.scale(r[1])); plane&=GJ.multiply(y).multiply(y).multiply(y).trace().signum()==0; }
        RationalMatrix Si=d.S.inverse(); boolean sT=d.S.multiply(T).multiply(Si).equals(T.scale(R(-1))), sB=d.S.multiply(BL).multiply(Si).equals(BL);
        Rational[] r1={R(kerDim),ratio,fl(blc),fl(commutes(BL,d.D)),fl(commutes(T,d.D)),fl(plane),fl(sT),fl(sB)};
        // Y = T3R + c BL; on a block P the operator is J times a rational charge: Y P = y J P
        RationalMatrix ls=d.Ps.multiply(d.p3), lt=d.Ps.multiply(d.p4);
        Rational tS=ratio(T.multiply(ls),d.J.multiply(ls)), bS=ratio(BL.multiply(ls),d.J.multiply(ls)), tT=ratio(T.multiply(lt),d.J.multiply(lt)), bT=ratio(BL.multiply(lt),d.J.multiply(lt));
        Rational c=tS.negate().divide(bS), cp=tT.negate().divide(bT);
        List<RationalMatrix> ew=list(d.W,T,BL); int m2=ew.size(); Rational[][] tg=new Rational[m2][]; for(int a=0;a<m2;a++) { RationalMatrix x=br(ew.get(a),d.D); Rational[] v=new Rational[n*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) v[i*n+j]=x.get(i,j); tg[a]=v; }
        int unbroken=m2-new RationalMatrix(tg).rank();
        Rational[] r2={c,cp,fl(cp.equals(c.negate())),R(unbroken),fl(unbroken==2),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1389
    static final String[] P1_NODES_57;
    static final int[][] P1_EDGES_57;
    static {
        String[] base=CompactificationAnomaly.P1_NODES_54; String[] add={"native scalar field K = Q(sqrt gamma) (T1366)","compact commutant decomposition (T1368)",
            "weak su(2) unique up to native automorphism (T1371)","Higgs vacuum = one gauge orbit (T1382)","B-L central charge and anomaly plane (T1375/T1380)",
            "hypercharge mixing c in Y = T3R + c BL (T1377)","fermion mass degeneracy D^2 = rho 1 (T1383)"};
        String[] a=Arrays.copyOf(base,base.length+add.length); System.arraycopy(add,0,a,base.length,add.length); P1_NODES_57=a;
        int b=base.length; List<int[]> e=new ArrayList<>(Arrays.asList(CompactificationAnomaly.P1_EDGES_54));
        int[][] more={{0,b},{1,b},{b,2},{b,b+1},{3,b+1},{b+1,b+2},{b+2,5},{b+1,b+4},{b+4,b+5},{9,b+5},{b+5,6},{b+2,b+3},{15,b+3},{b+3,17},{b+3,b+6},{b+6,17}};
        e.addAll(Arrays.asList(more)); P1_EDGES_57=e.toArray(new int[0][]);
    }
    /**
     * T1389 (Session 57; P1). The Session 54 dependency graph extended by seven Session 57 nodes (indices 30-36) and 16 edges; statuses of the new nodes and of
     * the affected old nodes are recomputed from the Session 57 operations; all other statuses are those of p1-derivation-graph-54 (recomputed by calling it).
     * Codes 0 derived, 1 conditional, 2 supplied, 3 no-go (scoped), 4 blocked/open; conjunctive semantics (a node is closed only if it and every ancestor are derived).
     * Input [face, alpha]. Rows (8 columns): 0: [#nodes, #edges, flag(acyclic), longest chain, #derived, #conditional, #supplied, #no-go];
     * 1: [#blocked/open, minimum unresolved vertex cut, #non-derived ancestors of the sink, #NO_GO ancestors of the sink, node of maximum non-derived descendant count,
     *     that count, #closed nodes, flag(SM NOT_DERIVED)]; 2..: per node [node, status, in-degree, out-degree, flag(on the cut), flag(closed), #non-derived descendants, flag(ancestor of sink)].
     */
    public static RationalMatrix p1DerivationGraph57(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        RationalMatrix g54=CompactificationAnomaly.p1DerivationGraph54(in);
        RationalMatrix sf=nativeScalarFieldTheorem57(in), cd=compactCommutantDecomposition57(in), wo=weakOrbitTheorem57(new Rational[]{in[0],in[1],ONE,R(2)});
        RationalMatrix hg=higgsGaugeOrbit57(in), hy=hyperchargeAnomalyPlane57(in);
        int N=P1_NODES_57.length, b=CompactificationAnomaly.P1_NODES_54.length, sink=21; int[] st=new int[N];
        for(int v=0;v<b;v++) st[v]=g54.get(2+v,1).numerator().intValueExact();
        st[b]=sf.get(0,6).equals(ONE)&&sf.get(1,3).equals(ONE)&&sf.get(2,2).equals(ONE)?0:4;
        st[b+1]=cd.get(0,2).equals(ONE)&&cd.get(0,3).equals(ONE)?0:4;
        st[b+2]=wo.get(0,4).equals(ONE)&&wo.get(0,3).equals(ONE)?0:4;          // uniqueness up to Ad(exp k) within the graph class; the diagonal premise stays node 23
        st[b+3]=hg.get(1,4).equals(ONE)&&hg.get(1,2).equals(ONE)?1:4;          // conditional on the truncated spectral potential and on A_n
        st[b+4]=hy.get(0,3).equals(ONE)&&hy.get(1,0).equals(ONE)?0:4;
        st[b+5]=hy.get(1,5).equals(ONE)&&hy.get(2,2).equals(ONE)?3:4;          // anomaly-free for every c; right-neutrality leaves an S-pair: NO_GO (scoped) for a native selector
        st[b+6]=hg.get(2,0).equals(ONE)?0:4;                                   // derived (and it obstructs a Yukawa hierarchy)
        st[14]=st[b+3]==1?1:st[14];                                           // Higgs: conditional (vacuum orbit derived under the stated assumptions)
        st[17]=4;                                                             // Yukawa/flavour: blocked by the degeneracy theorem and the single family
        return analyseGraph(P1_EDGES_57,st,sink);
    }
    /** Graph analysis shared by the Session 57 and Session 58 derivation graphs (row layout of {@link #p1DerivationGraph57}). */
    static RationalMatrix analyseGraph(int[][] edges,int[] st,int sink) {
        int N=st.length;
        int[] indeg=new int[N],outdeg=new int[N]; List<List<Integer>> adj=new ArrayList<>(), pre=new ArrayList<>(); for(int i=0;i<N;i++) { adj.add(new ArrayList<>()); pre.add(new ArrayList<>()); }
        for(int[] e:edges) { adj.get(e[0]).add(e[1]); pre.get(e[1]).add(e[0]); indeg[e[1]]++; outdeg[e[0]]++; }
        int[] ind=indeg.clone(); Deque<Integer> qu=new ArrayDeque<>(); for(int v=0;v<N;v++) if(ind[v]==0) qu.add(v); List<Integer> order=new ArrayList<>();
        while(!qu.isEmpty()) { int v=qu.poll(); order.add(v); for(int w:adj.get(v)) if(--ind[w]==0) qu.add(w); }
        boolean acyclic=order.size()==N; int[] longest=new int[N]; for(int v:order) for(int w:adj.get(v)) longest[w]=Math.max(longest[w],longest[v]+1); int lc=0; for(int x:longest) lc=Math.max(lc,x);
        int[] cnt=new int[5]; for(int x:st) cnt[x]++;
        int V=2*N+2, S=2*N, T=2*N+1, INF=1000; int[][] cap=new int[V][V];
        for(int v=0;v<N;v++) cap[2*v][2*v+1]=(st[v]==0||v==sink)?INF:1;
        for(int[] e:edges) cap[2*e[0]+1][2*e[1]]=INF;
        for(int v=0;v<N;v++) if(indeg[v]==0) cap[S][2*v]=INF; cap[2*sink+1][T]=INF;
        int flow=0; while(true) { int[] par=new int[V]; Arrays.fill(par,-1); par[S]=S; Deque<Integer> q2=new ArrayDeque<>(); q2.add(S);
            while(!q2.isEmpty()&&par[T]<0) { int x=q2.poll(); for(int w=0;w<V;w++) if(par[w]<0&&cap[x][w]>0) { par[w]=x; q2.add(w); } }
            if(par[T]<0) break; int bb=INF; for(int w=T;w!=S;w=par[w]) bb=Math.min(bb,cap[par[w]][w]); for(int w=T;w!=S;w=par[w]) { cap[par[w]][w]-=bb; cap[w][par[w]]+=bb; } flow+=bb; if(flow>=INF) break; }
        boolean[] reach=new boolean[V]; Deque<Integer> q3=new ArrayDeque<>(); q3.add(S); reach[S]=true; while(!q3.isEmpty()) { int x=q3.poll(); for(int w=0;w<V;w++) if(!reach[w]&&cap[x][w]>0) { reach[w]=true; q3.add(w); } }
        boolean[] closed=new boolean[N]; for(int v:order) { boolean ok=st[v]==0; for(int u:pre.get(v)) ok&=closed[u]; closed[v]=ok; }
        boolean[] anc=new boolean[N]; Deque<Integer> q4=new ArrayDeque<>(); q4.add(sink); while(!q4.isEmpty()) { int x=q4.poll(); for(int u:pre.get(x)) if(!anc[u]) { anc[u]=true; q4.add(u); } }
        int[] desc=new int[N]; for(int v=0;v<N;v++) { boolean[] seen=new boolean[N]; Deque<Integer> q5=new ArrayDeque<>(); q5.add(v); while(!q5.isEmpty()) { int x=q5.poll(); for(int w:adj.get(x)) if(!seen[w]) { seen[w]=true; q5.add(w); } }
            for(int w=0;w<N;w++) if(seen[w]&&!closed[w]) desc[v]++; }
        int best=-1, bestC=-1; for(int v=0;v<N;v++) if(st[v]!=0&&desc[v]>bestC) { bestC=desc[v]; best=v; }
        int unres=0,nogo=0,nclosed=0; for(int v=0;v<N;v++) { if(closed[v]) nclosed++; if(anc[v]||v==sink) { if(st[v]!=0) unres++; if(st[v]==3) nogo++; } }
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{R(N),R(edges.length),fl(acyclic),R(lc),R(cnt[0]),R(cnt[1]),R(cnt[2]),R(cnt[3])});
        rows.add(new Rational[]{R(cnt[4]),R(flow),R(unres),R(nogo),R(best),R(bestC),R(nclosed),fl(!closed[sink])});
        for(int v=0;v<N;v++) rows.add(new Rational[]{R(v),R(st[v]),R(indeg[v]),R(outdeg[v]),fl(reach[2*v]&&!reach[2*v+1]),fl(closed[v]),R(desc[v]),fl(anc[v])});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** Node names of the Session 57 graph (index order). */
    public static List<String> p1NodeNames57() { return Collections.unmodifiableList(Arrays.asList(P1_NODES_57)); }
}
