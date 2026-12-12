package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.LieStructure;
import mathematics.representation.SparseAlgebra;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 45 (T1024 = T990; T1025 = T992-T994; T1026 = T995 CDT row, T991, T996/T998). The native soldered carrier rebuilt from an ACTUAL
 * top simplex of a CDT slab ({@link CDTSimplicialSlab#cdt}, S^3 x I, staircase rule) of causal type k (k vertices on the lower slice):
 * spacelike edges have squared length 1, timelike edges -alpha. Nothing quaternionic or octonionic is supplied: the only inputs are the
 * Lorentzian edge Gram matrix G (edge basis from the first vertex), the slice (which gives the spatial subspace W and its normal n), and the
 * orientation of the vertex order (which gives the label epsilon).
 *
 * <p>Construction. g_E = G - 2 (G n)(G n)^T / g(n,n) is the foliation-normal Wick rotation (positive definite for every alpha > 0, unlike the
 * analytic continuation alpha -> -alpha). The Lie algebra so(V, g_E) is computed exactly; its centroid is 2-dimensional and it splits over Q
 * into two 3-dimensional ideals I_+ (+) I_- iff D = det g_E is a rational square (otherwise both ideals are defined over Q(sqrt D) and
 * conjugate under its Galois group, which swaps epsilon). The label of an ideal is the sign of the Pfaffian of g_E X (self-dual / anti-self-dual
 * for the vertex-order orientation). Q_eps = Q 1 (+) I_eps is a quaternion algebra inside End(V); O_eps = Q_eps (+) Q_eps l is its Cayley-Dickson
 * double with l^2 = gamma = -g_E(n,n), identified natively with Q_eps (+) V through b l -> b n.</p>
 */
public final class CDTSolderedCarrier {
    private CDTSolderedCarrier() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;

    /** The actual top simplex of causal type k in the 4D slab S^3 x [0,1]; returns {vertex list, lower-slice flags}. */
    static int[][] simplex(int k) {
        CDTSimplicialSlab c=CDTSimplicialSlab.cdt(CDTSimplicialSlab.sphere(3),3,5,2,false);
        for(int[] s:c.topSimplices()) { int lo=0; for(int v:s) if(c.timeOf(v)==0) lo++; if(lo==k) { int[] low=new int[s.length]; for(int i=0;i<s.length;i++) low[i]=c.timeOf(s[i])==0?1:0; return new int[][]{s,low}; } }
        throw MathFailure.undefined("No top simplex of causal type "+k);
    }
    /** Lorentzian Gram matrix in the edge basis from vertex order[0]: l^2 = 1 (same slice), -alpha (adjacent slices). */
    static RationalMatrix gram(int[] low,int[] order,Rational alpha) {
        Rational[][] g=new Rational[4][4];
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) { int a=order[i+1],b=order[j+1],o=order[0]; g[i][j]=sq(low,o,a,alpha).add(sq(low,o,b,alpha)).subtract(a==b?ZERO:sq(low,a,b,alpha)).multiply(Rational.of(1,2)); }
        return new RationalMatrix(g);
    }
    static Rational sq(int[] low,int a,int b,Rational alpha) { if(a==b) return ZERO; return low[a]==low[b]?ONE:alpha.negate(); }

    static final class Carrier {
        RationalMatrix G,gE,P; Rational[] n; List<Rational[]> W=new ArrayList<>(); int[] inG,inE; Rational D; boolean square; LieStructure so; List<Op> soBasis=new ArrayList<>();
        List<RationalMatrix> ideal1=new ArrayList<>(),ideal2=new ArrayList<>(); int eps1,eps2; Rational gamma,centroidRatio;
        List<RationalMatrix> plus=new ArrayList<>(),minus=new ArrayList<>(); // I_+ and I_- (by Pfaffian sign)
    }
    /** Builds the carrier from the simplex with vertex order 'order' (positions into the simplex) and an optional prescribed normal. */
    static Carrier build(int[] low,int[] order,Rational alpha,Rational[] normal) {
        Carrier c=new Carrier(); c.G=gram(low,order,alpha); c.inG=FiniteAlgebraFieldAction.exactInertia(c.G);
        // spatial edges: differences of position vectors of same-slice vertices (position of order[i] = e_i, order[0] = 0)
        Echelon w=new Echelon(4); for(int i=0;i<5;i++) for(int j=i+1;j<5;j++) if(low[order[i]]==low[order[j]]) { Rational[] v=Echelon.zeros(4); if(i>0) v[i-1]=v[i-1].subtract(ONE); v[j-1]=v[j-1].add(ONE); w.add(v); }
        c.W=w.basis();
        if(normal==null) { SparseRationalSystem s=new SparseRationalSystem(4); for(Rational[] v:c.W) s.add(apply(c.G,v)); List<RationalVector> ns=s.nullspace(); if(ns.size()!=1) throw MathFailure.undefined("Normal not unique"); c.n=arr(ns.get(0)); }
        else c.n=normal.clone();
        Rational gnn=dot(c.n,apply(c.G,c.n)); Rational[] gn=apply(c.G,c.n);
        Rational[][] e=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) e[i][j]=c.G.get(i,j).subtract(gn[i].multiply(gn[j]).multiply(Rational.of(2)).divide(gnn));
        c.gE=new RationalMatrix(e); c.inE=FiniteAlgebraFieldAction.exactInertia(c.gE); c.D=c.gE.determinant(); c.square=isSquare(c.D);
        c.gamma=dot(c.n,apply(c.gE,c.n)).negate();
        // so(V, g_E): X = g_E^{-1} S with S skew
        RationalMatrix gi=c.gE.inverse();
        for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { Rational[][] s=zeros(4); s[i][j]=ONE; s[j][i]=ONE.negate(); c.soBasis.add(Op.of(gi.multiply(new RationalMatrix(s)))); }
        c.so=LieStructure.of(c.soBasis);
        // centroid generator ratio: for the non-split case the ideals are defined over Q(sqrt r) with r/D a square
        c.centroidRatio=centroidSquare(c);
        if(c.so.ideals.size()==2) {
            for(int t=0;t<2;t++) { List<RationalMatrix> id=t==0?c.ideal1:c.ideal2; for(Rational[] x:c.so.idealBases.get(t)) { Op o=new Op(4); for(int k=0;k<6;k++) if(x[k].signum()!=0) o=o.combine(c.soBasis.get(k),x[k]); id.add(o.dense()); } }
            c.eps1=pfSign(c.gE.multiply(c.ideal1.get(0))); c.eps2=pfSign(c.gE.multiply(c.ideal2.get(0)));
            if(c.eps1>0) { c.plus=c.ideal1; c.minus=c.ideal2; } else { c.plus=c.ideal2; c.minus=c.ideal1; }
        }
        return c;
    }
    /** r with h^2 = r for a non-scalar centroid element h of so(V, g_E) acting on the 6-dim algebra (h chosen trace-free). */
    static Rational centroidSquare(Carrier c) {
        // centroid = Comm(ad so) on the 6-dim coordinate space; take a trace-free element
        int m=6; Op[] ad=new Op[m]; for(int a=0;a<m;a++) { Rational[] x=Echelon.unit(6,a); ad[a]=Op.of(c.so.ad(x)); }
        List<Op> cent=SparseOperatorAlgebra.commutant(Arrays.asList(ad),m);
        for(Op h:cent) { Rational tr=h.trace(); Op h0=h.subtract(Op.identity(m).scale(tr.divide(Rational.of(m)))); if(h0.isZero()) continue; Op h2=h0.multiply(h0); Rational r=h2.get(0,0); if(!h2.equals(Op.identity(m).scale(r))) return null; return r; }
        return null;
    }
    static int pfSign(RationalMatrix w) { Rational pf=w.get(0,1).multiply(w.get(2,3)).subtract(w.get(0,2).multiply(w.get(1,3))).add(w.get(0,3).multiply(w.get(1,2))); return pf.signum(); }

    // --------------------------------------------------------------------------------------------- the Cayley-Dickson double on 4x4 matrices
    static RationalMatrix bar(RationalMatrix a) { return RationalMatrix.identity(4).scale(a.trace().multiply(Rational.of(1,2))).subtract(a); }
    static RationalMatrix[] cdMul(RationalMatrix[] x,RationalMatrix[] y,Rational gamma) {
        RationalMatrix a=x[0],b=x[1],c=y[0],d=y[1];
        return new RationalMatrix[]{a.multiply(c).add(bar(d).multiply(b).scale(gamma)),d.multiply(a).add(b.multiply(bar(c)))}; }
    static Rational norm(RationalMatrix[] x,Rational gamma) { return x[0].multiply(bar(x[0])).trace().divide(Rational.of(4)).subtract(gamma.multiply(x[1].multiply(bar(x[1])).trace().divide(Rational.of(4)))); }

    /**
     * Certificate. Input [k, alpha, eps] with k in 1..4 (causal type), alpha > 0 rational, eps = +1 or -1. Rows (8 columns):
     * 0: [k, alpha, n+ of G, n- of G, flag(G Lorentzian (3,1)), rank W, flag(g(n,n) < 0: W spacelike, n timelike), flag(g_E positive definite)];
     * 1: [D = det g_E, flag(D a rational square), det of the AJL continuation alpha -> -alpha, flag(AJL Gram positive definite at this alpha),
     *     dim centroid of so(V, g_E), #Q-ideals of so(V, g_E), field degree of the first ideal, flag(centroid generator squares to D q^2)];
     * 2 (D square; else zeros): [Pfaffian label of ideal 1, of ideal 2, flag(Q_eps = Q 1 + I_eps closed under composition), flag(X^2 negative scalar on a
     *     basis of I_eps), flag(V = Q_eps n: rank 4), gamma = -g_E(n,n), flag(g_E(X n, X n) = N(X) g_E(n,n) on I_eps), flag(O_eps alternative)];
     * 3: [dim Der(O_eps), dim stab_Der(l) (colour), flag(colour Killing form negative definite), flag(norm multiplicative on 64 basis pairs and 3 mixed
     *     test pairs), flag(-gamma a rational square: the native complex unit L_l / sqrt(-gamma) is rational), dim Comm(colour) in End(O),
     *     dim of its N-skew part, flag(native weak I_{-eps} on V commutes with colour)];
     * 4 (T992-T994): [dim Lie closure of the weak I_{-eps} on O, flag(weak Killing negative definite), flag(weak N-skew), dim of colour commuting
     *     with all weak, dim span(Q_+) cap span(Q_-) in End(V), dim Comm_{End V}(Q_eps), flag(Comm(Q_eps) = Q_{-eps}), dim span(Q_eps Q_{-eps})];
     * 5 (T998 soldering, labelling): [rank of s: W -> I_eps, w -> pi_eps(n ^ w), flag(s(w)^2 = -kappa g_E(w,w) 1 with one constant), kappa,
     *     flag(stab(n)-equivariance [Y, s(w)] = s(Y w) for Y in so(V,g_E) with Y n = 0), flag(even relabelling: P^-1 I_eps P = I'_eps),
     *     flag(odd relabelling: P^-1 I_eps P = I'_{-eps}), flag(s_+ and s_- land in the two different ideals), dim stab(n) in so(V,g_E)].
     */
    public static RationalMatrix certificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [k, alpha, eps]");
        if(!in[0].denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("k must be an integer"); int k=in[0].numerator().intValueExact(); if(k<1||k>4) throw MathFailure.invalid("Causal type k in 1..4");
        Rational alpha=in[1]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        if(!(in[2].equals(ONE)||in[2].equals(ONE.negate()))) throw MathFailure.invalid("eps must be +1 or -1"); int eps=in[2].signum();
        int[][] sx=simplex(k); int[] low=sx[1]; int[] order={0,1,2,3,4};
        Carrier c=build(low,order,alpha,null);
        RationalMatrix ajl=gram(low,order,alpha.negate()); int[] inA=FiniteAlgebraFieldAction.exactInertia(ajl);
        Rational[] r0={Rational.of(k),alpha,Rational.of(c.inG[0]),Rational.of(c.inG[1]),fl(c.inG[0]==3&&c.inG[1]==1),Rational.of(c.W.size()),fl(dot(c.n,apply(c.G,c.n)).signum()<0),fl(c.inE[0]==4)};
        boolean ratio=c.centroidRatio!=null&&isSquare(c.centroidRatio.divide(c.D));
        Rational[] r1={c.D,fl(c.square),ajl.determinant(),fl(inA[0]==4),Rational.of(c.so.centroid),Rational.of(c.so.ideals.size()),Rational.of(c.so.ideals.get(0)[1]),fl(ratio)};
        Rational[] r2=Echelon.zeros(8),r3=Echelon.zeros(8),r4=Echelon.zeros(8),r5=Echelon.zeros(8);
        if(c.square&&c.so.ideals.size()==2) {
            List<RationalMatrix> Ie=eps>0?c.plus:c.minus,Io=eps>0?c.minus:c.plus;
            List<RationalMatrix> q=new ArrayList<>(); q.add(RationalMatrix.identity(4)); q.addAll(Ie);
            Echelon qe=new Echelon(16); for(RationalMatrix x:q) qe.add(Echelon.flatten(x)); boolean closed=qe.dimension()==4; for(RationalMatrix x:q) for(RationalMatrix y:q) closed&=qe.contains(Echelon.flatten(x.multiply(y)));
            boolean negsq=true; for(RationalMatrix x:Ie) { RationalMatrix x2=x.multiply(x); Rational s=x2.get(0,0); negsq&=x2.equals(RationalMatrix.identity(4).scale(s))&&s.signum()<0; }
            Echelon vn=new Echelon(4); for(RationalMatrix x:q) vn.add(apply(x,c.n)); boolean free=vn.dimension()==4;
            Rational gnn=c.gamma.negate(); boolean normOk=true; for(RationalMatrix x:Ie) { Rational[] xn=apply(x,c.n); Rational nx=x.multiply(bar(x)).trace().divide(Rational.of(4)); normOk&=dot(xn,apply(c.gE,xn)).equals(nx.multiply(gnn)); }
            // octonion basis: (q_k, 0), (0, q_k)
            RationalMatrix Z=new RationalMatrix(zeros(4)); List<RationalMatrix[]> ob=new ArrayList<>(); for(RationalMatrix x:q) ob.add(new RationalMatrix[]{x,Z}); for(RationalMatrix x:q) ob.add(new RationalMatrix[]{Z,x});
            final Rational gm=c.gamma; final List<RationalMatrix[]> fob=ob;
            SparseAlgebra o=SparseAlgebra.fromProduct("O_eps_CDT",8,(i,j)->coords(qe,cdMul(fob.get(i),fob.get(j),gm)));
            boolean alt=alternative(o);
            r2=new Rational[]{Rational.of(c.eps1),Rational.of(c.eps2),fl(closed),fl(negsq),fl(free),c.gamma,fl(normOk),fl(alt)};
            List<RationalMatrix> der=o.derivations();
            SparseRationalSystem st=new SparseRationalSystem(der.size()); for(int row=0;row<8;row++) { Rational[] r=new Rational[der.size()]; for(int t=0;t<der.size();t++) r[t]=der.get(t).get(row,4); st.add(r); }
            List<Op> colour=new ArrayList<>(); for(RationalVector y:st.nullspace()) { Op x=new Op(8); for(int t=0;t<der.size();t++) if(y.get(t).signum()!=0) x=x.combine(Op.of(der.get(t)),y.get(t)); colour.add(x); }
            LieStructure cl=LieStructure.of(colour);
            boolean mult=true; Rational[][] nb=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) { RationalMatrix[] s=new RationalMatrix[]{ob.get(i)[0].add(ob.get(j)[0]),ob.get(i)[1].add(ob.get(j)[1])}; nb[i][j]=norm(s,gm).subtract(norm(ob.get(i),gm)).subtract(norm(ob.get(j),gm)).multiply(Rational.of(1,2)); }
            Rational[] nd=new Rational[8]; for(int i=0;i<8;i++) nd[i]=nb[i][i];
            for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] p=o.dense(i,j); mult&=quadNorm(p,nb).equals(nd[i].multiply(nd[j])); }
            Rational[][] tests={{ONE,ONE,ZERO,Rational.of(2),ZERO,ONE,ZERO,ZERO},{ZERO,Rational.of(1,2),ONE,ZERO,Rational.of(-1),ZERO,Rational.of(3),ONE},{Rational.of(2),ZERO,ZERO,ONE,ONE,ONE,ZERO,Rational.of(-1)}};
            for(int i=0;i<3;i++) { Rational[] x=tests[i],y=tests[(i+1)%3]; mult&=quadNorm(o.multiply(x,y),nb).equals(quadNorm(x,nb).multiply(quadNorm(y,nb))); }
            List<Op> commC=SparseOperatorAlgebra.commutant(colour,8);
            Op Nform=Op.of(new RationalMatrix(nb));
            int skewC=0; { SparseRationalSystem s=new SparseRationalSystem(commC.size()); Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int t=0;t<commC.size();t++) { Op a=Nform.multiply(commC.get(t)); for(Map.Entry<Integer,Rational> en:a.add(a.transpose()).flat().entrySet()) eq.computeIfAbsent(en.getKey(),z->new HashMap<>()).put(t,en.getValue()); } for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(z->z.signum()==0); if(!r.isEmpty()) s.add(r); } skewC=s.nullity(); }
            // weak: Y in I_{-eps} acting on V = Q_eps n, transported to the (0, b) coordinates: b -> b' with b' n = Y b n; trivial on Q_eps
            Echelon vnE=new Echelon(4); for(RationalMatrix x:q) vnE.add(apply(x,c.n));
            List<Op> weak=new ArrayList<>(); for(RationalMatrix y:Io) { Op wo=new Op(8); for(int t=0;t<4;t++) { Rational[] img=apply(y,apply(q.get(t),c.n)); Rational[] co=vnE.coordinates(img); for(int s=0;s<4;s++) wo.put(4+s,4+t,co[s]); } weak.add(wo); }
            boolean weakColour=true; for(Op wo:weak) for(Op x:colour) weakColour&=wo.commutesWith(x);
            r3=new Rational[]{Rational.of(der.size()),Rational.of(colour.size()),fl(cl.killingInertiaDerived[1]==cl.derived&&cl.centre==0),fl(mult),fl(isSquare(c.gamma.negate())),Rational.of(commC.size()),Rational.of(skewC),fl(weakColour)};
            LieStructure wl=LieStructure.of(weak); boolean wSkew=true; for(Op wo:weak) { Op a=Nform.multiply(wo); wSkew&=a.add(a.transpose()).isZero(); }
            int colourWithWeak=0; { SparseRationalSystem s=new SparseRationalSystem(colour.size()); Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int t=0;t<colour.size();t++) for(Op wo:weak) for(Map.Entry<Integer,Rational> en:colour.get(t).bracket(wo).flat().entrySet()) eq.computeIfAbsent(en.getKey()*8+weak.indexOf(wo),z->new HashMap<>()).put(t,en.getValue()); for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(z->z.signum()==0); if(!r.isEmpty()) s.add(r); } colourWithWeak=s.nullity(); }
            List<RationalMatrix> qp=new ArrayList<>(),qm=new ArrayList<>(); qp.add(RationalMatrix.identity(4)); qp.addAll(Ie); qm.add(RationalMatrix.identity(4)); qm.addAll(Io);
            Echelon ep=new Echelon(16); for(RationalMatrix x:qp) ep.add(Echelon.flatten(x)); Echelon both=new Echelon(16); for(RationalMatrix x:qp) both.add(Echelon.flatten(x)); for(RationalMatrix x:qm) both.add(Echelon.flatten(x)); int cap=4+4-both.dimension();
            List<Op> qpo=new ArrayList<>(); for(RationalMatrix x:qp) qpo.add(Op.of(x)); List<Op> cq=SparseOperatorAlgebra.commutant(qpo,4);
            Echelon cqe=new Echelon(16); for(Op x:cq) cqe.add(Echelon.flatten(x.dense())); boolean commIs=cq.size()==4; for(RationalMatrix x:qm) commIs&=cqe.contains(Echelon.flatten(x));
            Echelon prod=new Echelon(16); for(RationalMatrix x:qp) for(RationalMatrix y:qm) prod.add(Echelon.flatten(x.multiply(y)));
            r4=new Rational[]{Rational.of(wl.dim),fl(wl.killingInertiaDerived[1]==wl.derived&&wl.derived==3),fl(wSkew),Rational.of(colourWithWeak),Rational.of(cap),Rational.of(cq.size()),fl(commIs),Rational.of(prod.dimension())};
            // soldering s(w) = pi_eps(n ^ w), n ^ w as the g_E-skew endomorphism v -> n g_E(w,v) - w g_E(n,v)
            Echelon all=new Echelon(16); for(RationalMatrix x:Ie) all.add(Echelon.flatten(x)); for(RationalMatrix x:Io) all.add(Echelon.flatten(x));
            List<RationalMatrix> sw=new ArrayList<>(),swo=new ArrayList<>(); Rational kappa=null; boolean quad=true;
            for(Rational[] wv:c.W) { RationalMatrix X=wedge(c.n,wv,c.gE); Rational[] co=all.coordinates(Echelon.flatten(X)); if(co==null) throw MathFailure.undefined("n ^ w not in so(V)");
                RationalMatrix pe=new RationalMatrix(zeros(4)),po=new RationalMatrix(zeros(4)); for(int t=0;t<3;t++) { pe=pe.add(Ie.get(t).scale(co[t])); po=po.add(Io.get(t).scale(co[3+t])); } sw.add(pe); swo.add(po); }
            Echelon se=new Echelon(16); for(RationalMatrix x:sw) se.add(Echelon.flatten(x));
            List<Rational[]> tw=new ArrayList<>(c.W); Rational[] sum=Echelon.zeros(4); for(Rational[] wv:c.W) for(int t=0;t<4;t++) sum[t]=sum[t].add(wv[t]); tw.add(sum);
            for(Rational[] wv:tw) { RationalMatrix s=proj(wedge(c.n,wv,c.gE),all,Ie,true); RationalMatrix s2=s.multiply(s); Rational sc=s2.get(0,0); Rational gw=dot(wv,apply(c.gE,wv)); quad&=s2.equals(RationalMatrix.identity(4).scale(sc)); Rational kk=sc.negate().divide(gw); if(kappa==null) kappa=kk; else quad&=kappa.equals(kk); }
            // stab(n) in so(V, g_E) and equivariance
            SparseRationalSystem stn=new SparseRationalSystem(6); for(int row=0;row<4;row++) { Rational[] r=new Rational[6]; for(int t=0;t<6;t++) r[t]=apply(c.soBasis.get(t).dense(),c.n)[row]; stn.add(r); }
            List<RationalMatrix> stab=new ArrayList<>(); for(RationalVector y:stn.nullspace()) { RationalMatrix Y=new RationalMatrix(zeros(4)); for(int t=0;t<6;t++) if(y.get(t).signum()!=0) Y=Y.add(c.soBasis.get(t).dense().scale(y.get(t))); stab.add(Y); }
            boolean equi=true; for(RationalMatrix Y:stab) for(Rational[] wv:c.W) { RationalMatrix lhs=Y.multiply(proj(wedge(c.n,wv,c.gE),all,Ie,true)).subtract(proj(wedge(c.n,wv,c.gE),all,Ie,true).multiply(Y)); RationalMatrix rhs=proj(wedge(c.n,apply(Y,wv),c.gE),all,Ie,true); equi&=lhs.equals(rhs); }
            boolean sepIdeals=se.dimension()==3; Echelon so2=new Echelon(16); for(RationalMatrix x:swo) so2.add(Echelon.flatten(x)); Echelon ieE=new Echelon(16); for(RationalMatrix x:Io) ieE.add(Echelon.flatten(x)); for(RationalMatrix x:swo) sepIdeals&=ieE.contains(Echelon.flatten(x)); sepIdeals&=so2.dimension()==3;
            // relabellings: even = 3-cycle or double swap inside the slices; odd = one swap inside a slice (k >= 2 or 5 - k >= 2 always holds)
            boolean evenOk=relabel(low,alpha,c,Ie,eps,true),oddOk=relabel(low,alpha,c,Ie,eps,false);
            r5=new Rational[]{Rational.of(se.dimension()),fl(quad),kappa,fl(equi),fl(evenOk),fl(oddOk),fl(sepIdeals),Rational.of(stab.size())};
        }
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3,r4,r5});
    }
    /** Relabels the vertices by a slice-preserving permutation (even or odd), rebuilds the carrier with the transported normal and tests P^-1 I_eps P. */
    static boolean relabel(int[] low,Rational alpha,Carrier c,List<RationalMatrix> Ie,int eps,boolean even) {
        List<Integer> lowV=new ArrayList<>(),upV=new ArrayList<>(); for(int i=0;i<5;i++) (low[i]==1?lowV:upV).add(i);
        List<Integer> big=upV.size()>=lowV.size()?upV:lowV; int[] perm={0,1,2,3,4};
        if(big.size()<3) throw MathFailure.undefined("A slice of a 4-simplex always holds >= 3 vertices");
        if(even) { int a=big.get(0),b=big.get(1),d=big.get(2); perm[a]=b; perm[b]=d; perm[d]=a; }
        else { int a=big.get(0),b=big.get(1); perm[a]=b; perm[b]=a; }
        int[] order=perm; // new vertex i is old vertex perm[i]
        // P: columns = old coordinates of new edge vectors p_{perm[i]} - p_{perm[0]}
        Rational[][] pm=zeros(4); for(int i=1;i<5;i++) { if(perm[i]>0) pm[perm[i]-1][i-1]=pm[perm[i]-1][i-1].add(ONE); if(perm[0]>0) pm[perm[0]-1][i-1]=pm[perm[0]-1][i-1].subtract(ONE); }
        RationalMatrix P=new RationalMatrix(pm),Pi=P.inverse(); Rational[] n2=apply(Pi,c.n);
        Carrier c2=build(low,order,alpha,n2);
        if(!c2.G.equals(P.transpose().multiply(c.G).multiply(P))) return false;
        int sgn=P.determinant().signum(); List<RationalMatrix> target=(eps*sgn>0)?c2.plus:c2.minus;
        Echelon te=new Echelon(16); for(RationalMatrix x:target) te.add(Echelon.flatten(x)); boolean ok=true; for(RationalMatrix x:Ie) ok&=te.contains(Echelon.flatten(Pi.multiply(x).multiply(P)));
        return ok&&(even?sgn>0:sgn<0);
    }
    static RationalMatrix wedge(Rational[] n,Rational[] w,RationalMatrix g) { Rational[] gw=apply(g,w),gn=apply(g,n); Rational[][] a=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) a[i][j]=n[i].multiply(gw[j]).subtract(w[i].multiply(gn[j])); return new RationalMatrix(a); }
    static RationalMatrix proj(RationalMatrix X,Echelon all,List<RationalMatrix> Ie,boolean first) { Rational[] co=all.coordinates(Echelon.flatten(X)); RationalMatrix r=new RationalMatrix(zeros(4)); for(int t=0;t<3;t++) r=r.add(Ie.get(t).scale(co[first?t:3+t])); return r; }
    static Rational quadNorm(Rational[] x,Rational[][] nb) { Rational s=ZERO; for(int i=0;i<8;i++) if(x[i].signum()!=0) for(int j=0;j<8;j++) if(x[j].signum()!=0) s=s.add(nb[i][j].multiply(x[i]).multiply(x[j])); return s; }
    static Rational[] coords(Echelon qe,RationalMatrix[] x) { Rational[] a=qe.coordinates(Echelon.flatten(x[0])),b=qe.coordinates(Echelon.flatten(x[1])); if(a==null||b==null) throw MathFailure.undefined("Cayley-Dickson product left Q_eps"); Rational[] r=new Rational[8]; System.arraycopy(a,0,r,0,4); System.arraycopy(b,0,r,4,4); return r; }
    static boolean alternative(SparseAlgebra o) { int n=o.dimension();
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) { Rational[] a=assoc(o,i,j,k),b=assoc(o,j,i,k),c=assoc(o,i,k,j); for(int t=0;t<n;t++) { if(!a[t].equals(b[t].negate())) return false; if(!a[t].equals(c[t].negate())) return false; } }
        return true; }
    static Rational[] assoc(SparseAlgebra o,int i,int j,int k) { int n=o.dimension(); Rational[] ei=Echelon.unit(n,i),ej=Echelon.unit(n,j),ek=Echelon.unit(n,k); return SparseAlgebra.add(o.multiply(o.multiply(ei,ej),ek),SparseAlgebra.scale(o.multiply(ei,o.multiply(ej,ek)),Rational.of(-1))); }
    static boolean isSquare(Rational q) { if(q.signum()<0) return false; if(q.signum()==0) return true; BigInteger a=q.numerator(),b=q.denominator(); BigInteger sa=a.sqrt(),sb=b.sqrt(); return sa.multiply(sa).equals(a)&&sb.multiply(sb).equals(b); }
    static Rational[][] zeros(int n) { Rational[][] z=new Rational[n][n]; for(Rational[] r:z) Arrays.fill(r,ZERO); return z; }
    static Rational[] apply(RationalMatrix a,Rational[] v) { return Echelon.apply(a,v); }
    static Rational dot(Rational[] a,Rational[] b) { Rational s=ZERO; for(int i=0;i<a.length;i++) s=s.add(a[i].multiply(b[i])); return s; }
    static Rational[] arr(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
}
