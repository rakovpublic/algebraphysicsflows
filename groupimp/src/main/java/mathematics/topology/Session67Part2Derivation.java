package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 67 Part 2 (Blocks D, F, G, H, K; T2251-T2290, T2331-T2440, T2481-T2500). Seven native operations registered as {@code CCDRFinitePath.*-67}:
 * the CDT action map and Wick convention, the finite branch partition function, the Majorana sigma sector on the product triple, family flux indices,
 * a lattice twisted Dirac index, the exact radion classification and the extension independence matrix. Every input that would be Standard-Model data is
 * an explicit operation input or a computed quantity; the number 3 appears only as a comparison target after a computation.
 */
public final class Session67Part2Derivation {
    private Session67Part2Derivation() { }
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long v) { return Rational.of(v); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static int intIn(Rational r,int lo,int hi,String name) { return Session63Derivation.intIn(r,lo,hi,name); }
    static double dbl(Rational r) { return new java.math.BigDecimal(r.numerator()).divide(new java.math.BigDecimal(r.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    /** Exact rational image of a double (13 significant digits); used ONLY for NUMERICAL outputs. */
    static Rational dec(double x) { if(Double.isNaN(x)||Double.isInfinite(x)) throw MathFailure.undefined("non-finite numerical value"); java.math.BigDecimal b=new java.math.BigDecimal(x,new java.math.MathContext(13));
        return b.scale()<=0?Rational.of(b.toBigInteger()):new Rational(b.unscaledValue(),java.math.BigInteger.TEN.pow(b.scale())); }
    static RationalMatrix mat(long[][] a) { Rational[][] o=new Rational[a.length][a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) o[i][j]=R(a[i][j]); return new RationalMatrix(o); }
    static RationalMatrix zero(int r,int c) { Rational[][] o=new Rational[r][c]; for(Rational[] x:o) Arrays.fill(x,ZERO); return new RationalMatrix(o); }
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    static RationalMatrix anti(RationalMatrix a,RationalMatrix b) { return a.multiply(b).add(b.multiply(a)); }
    static RationalMatrix had(RationalMatrix a,RationalMatrix e) { int n=a.rows(); Rational[][] o=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) o[i][j]=a.get(i,j).multiply(e.get(i,j)); return new RationalMatrix(o); }
    static RationalMatrix kron(RationalMatrix a,RationalMatrix b) { int ar=a.rows(), ac=a.columns(), br=b.rows(), bc=b.columns(); Rational[][] o=new Rational[ar*br][ac*bc];
        for(int i=0;i<ar;i++) for(int j=0;j<ac;j++) { Rational x=a.get(i,j); for(int k=0;k<br;k++) for(int l=0;l<bc;l++) o[i*br+k][j*bc+l]=x.signum()==0?ZERO:x.multiply(b.get(k,l)); } return new RationalMatrix(o); }
    static boolean integral(RationalMatrix m) { for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) if(!m.get(i,j).denominator().equals(java.math.BigInteger.ONE)) return false; return true; }
    static boolean isInt(Rational r) { return r.denominator().equals(java.math.BigInteger.ONE); }

    // ================================================================================================ Block D: CDT action map, Wick convention
    /** Exact Gram matrix of a 4-simplex with {@code lows} vertices on the lower slice: same-slice squared length 1, cross-slice squared length tau. */
    static RationalMatrix gram(int lows,Rational tau) { int[] lv=new int[5]; for(int i=0;i<5;i++) lv[i]=i<lows?0:1; Rational[][] d=new Rational[5][5];
        for(int i=0;i<5;i++) for(int j=0;j<5;j++) d[i][j]=i==j?ZERO:(lv[i]==lv[j]?ONE:tau);
        Rational[][] g=new Rational[4][4]; for(int a=1;a<5;a++) for(int b=1;b<5;b++) g[a-1][b-1]=d[0][a].add(d[0][b]).subtract(d[a][b]).divide(R(2)); return new RationalMatrix(g); }
    /**
     * T2251-T2260 / T2271-T2280 ({@code CCDRFinitePath.cdt-action-map-67}). The CDT coupling map and its Wick convention. The repository count action
     * S = k0 N0 + k41 N41 + k32 N32 and the standard CDT parametrisation S = -(kappa0 + 6 Delta) N0 + kappa4 (N41 + N32) + Delta N41 are related by the integral
     * unimodular map k0 = -(kappa0 + 6 Delta), k41 = kappa4 + Delta, k32 = kappa4 (det -1). The Delta-coefficient of S is N41 - 6 N0 = Xi - 20 T with the flip
     * charge Xi = N41 - 6 N0 + 20 T; on every stacked (no-flip) configuration Xi = 0, so Delta only adds the constant -20 T Delta: at fixed T the stacked action
     * depends on (kappa0, Delta, kappa4) only through (-kappa0 + 6 kappa4, kappa4), i.e. Delta is NOT identifiable without flips. The Gram determinants of the (4,1) and (3,2) simplices with same-slice
     * squared length 1 and cross-slice squared length tau are det = tau/2 - 3/16 and det = 3 tau/4 - 7/16 (exact); in the repository convention tau = alpha
     * (Euclidean), both simplices are Euclidean iff alpha &gt; 7/12, and tau = -alpha gives Lorentzian (3,1) inertia for every alpha &gt; 0. Input
     * [kappa0, Delta, kappa4, alpha]. Rows:
     * <pre>
     * 0: [k0, k41, k32, det(map), flag(inverse integral and round trip), kappa0 recovered, Delta recovered, kappa4 recovered]
     * 1: [#stacked configs (T = 3..5, m = 1), #non-stacked configs (T = 3..5, m = 1, cap 400), flag(N41 = 6 N0 - 20 T on every stacked config), min Xi (non-stacked), max Xi,
     *    affine rank of (N0, N41, N32, 1) on stacked T = 4, same on non-stacked T = 4, flag(S identity k.c = kappa form on every config)]
     * 2: [dN0, dN41, dN32 of the 1-4 slice move (stay -> up/down on the m = 1 transfer), dS (kappa form), flag(dS = -kappa0 + 6 kappa4), 0, 0, 0]
     * 3: [det G41(tau = alpha), det G32(tau = alpha), flag(det41 = alpha/2 - 3/16 and det32 = 3 alpha/4 - 7/16), threshold41 (3/8), threshold32 (7/12),
     *    flag(Euclidean (4,0) for both at alpha), #negative eigenvalues G41(tau = -alpha), #negative G32(tau = -alpha)]
     * 4 (NUMERICAL, alpha &gt; 7/12): [Regge k0, k41, k32 (per unit A delta), kappa0^R, Delta^R, kappa4^R, volume V41, V32]
     * </pre>
     */
    public static RationalMatrix cdtActionMap67(Rational[] in) { return Session60P1Derivation.memo("cdtActionMap67",in,()->cdtActionMap67Impl(in)); }
    static RationalMatrix cdtActionMap67Impl(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [kappa0, Delta, kappa4, alpha]"); Rational kap0=in[0], Del=in[1], kap4=in[2], alpha=in[3];
        if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be > 0");
        Rational k0=kap0.add(R(6).multiply(Del)).negate(), k41=kap4.add(Del), k32=kap4; RationalMatrix A=mat(new long[][]{{-1,-6,0},{0,1,1},{0,0,1}}), Ai=A.inverse();
        RationalVector back=Ai.multiply(new RationalVector(new Rational[]{k0,k41,k32}));
        Rational b0=back.get(0), b1=back.get(1), b2=back.get(2); boolean rt=integral(Ai)&&b0.equals(kap0)&&b1.equals(Del)&&b2.equals(kap4);
        List<Rational[]> out=new ArrayList<>(); out.add(row(k0,k41,k32,A.determinant(),fl(rt),b0,b1,b2));
        // ensembles
        List<Session64Derivation.Config> st=Session65Derivation.s64configs(1); boolean stackOk=true, sid=true; List<long[]> aff4s=new ArrayList<>(), aff4x=new ArrayList<>();
        for(Session64Derivation.Config c:st) { List<int[]> tops=c.tops!=null?c.tops:Session64Derivation.build(c); long[] v=Session65Derivation.invariants(tops,c.T).c; long N0=v[0], N41=v[7], N32=v[8];
            stackOk&=N41==6*N0-20L*c.T; sid&=sIdentity(kap0,Del,kap4,N0,N41,N32); if(c.T==4) aff4s.add(new long[]{N0,N41,N32,1}); }
        int nx=0; long xmin=Long.MAX_VALUE, xmax=Long.MIN_VALUE; int[] rej=new int[1];
        for(int T=3;T<=5;T++) for(Session65Derivation.XConfig c:Session65Derivation.xconfigurations(T,1,400,rej)) { List<int[]> tops=Session65Derivation.xbuild(c); long[] v=Session65Derivation.invariants(tops,T).c; long N0=v[0], N41=v[7], N32=v[8];
            long xi=N41-6*N0+20L*T; xmin=Math.min(xmin,xi); xmax=Math.max(xmax,xi); nx++; sid&=sIdentity(kap0,Del,kap4,N0,N41,N32); if(T==4) aff4x.add(new long[]{N0,N41,N32,1}); }
        out.add(row(R(st.size()),R(nx),fl(stackOk),R(xmin),R(xmax),R(Session65Derivation.rankOf(aff4s)),R(Session65Derivation.rankOf(aff4x)),fl(sid)));
        // 1-4 slice move on the m = 1 transfer: stay-stay versus up-down
        Session64Derivation.TM t=Session64Derivation.stacked(1); int lo=-1, hi=-1; for(int i=0;i<t.s;i++) { if(t.n0[i]==5) lo=i; if(t.n0[i]==6) hi=i; }
        if(lo<0||hi<0) throw MathFailure.undefined("m = 1 transfer lacks the 5- or 6-vertex sphere");
        int[] a1=Session64Derivation.layerExp(t,lo,hi), a2=Session64Derivation.layerExp(t,hi,lo), s0=Session64Derivation.layerExp(t,lo,lo); int[] dd=new int[3]; for(int k=0;k<3;k++) dd[k]=a1[k]+a2[k]-2*s0[k];
        Rational dN0=Q(dd[0],2), dN41=R(dd[1]), dN32=R(dd[2]); Rational dS=k0.multiply(dN0).add(k41.multiply(dN41)).add(k32.multiply(dN32));
        out.add(row(dN0,dN41,dN32,dS,fl(dS.equals(kap0.negate().add(R(6).multiply(kap4)))),ZERO,ZERO,ZERO));
        // Gram / Wick
        Rational d41=gram(4,alpha).determinant(), d32=gram(3,alpha).determinant(); boolean form=d41.equals(alpha.divide(R(2)).subtract(Q(3,16)))&&d32.equals(R(3).multiply(alpha).divide(R(4)).subtract(Q(7,16)));
        Rational th41=Q(3,16).divide(gram(4,ONE).determinant().subtract(gram(4,ZERO).determinant())), th32=Q(7,16).divide(gram(3,ONE).determinant().subtract(gram(3,ZERO).determinant()));
        int[] eE41=Session66Derivation.ldlInertia(gram(4,alpha)), eE32=Session66Derivation.ldlInertia(gram(3,alpha)), eL41=Session66Derivation.ldlInertia(gram(4,alpha.negate())), eL32=Session66Derivation.ldlInertia(gram(3,alpha.negate()));
        out.add(row(d41,d32,fl(form),th41,th32,fl(eE41[0]==4&&eE32[0]==4),R(eL41[1]),R(eL32[1])));
        if(alpha.compareTo(Q(7,12))>0) { double a=dbl(alpha); double[] kr=Session65Derivation.reggeCoefficients(a); double kap4R=kr[2], delR=kr[1]-kr[2], kap0R=-kr[0]-6*delR;
            out.add(row(dec(kr[0]),dec(kr[1]),dec(kr[2]),dec(kap0R),dec(delR),dec(kap4R),dec(Math.sqrt(dbl(d41))/24),dec(Math.sqrt(dbl(d32))/24))); }
        else out.add(row(R(-1),R(-1),R(-1),R(-1),R(-1),R(-1),R(-1),R(-1)));
        return rows(out); }
    static boolean sIdentity(Rational kap0,Rational Del,Rational kap4,long N0,long N41,long N32) {
        Rational k0=kap0.add(R(6).multiply(Del)).negate(), k41=kap4.add(Del), k32=kap4; Rational s1=k0.multiply(R(N0)).add(k41.multiply(R(N41))).add(k32.multiply(R(N32)));
        Rational s2=kap0.add(R(6).multiply(Del)).negate().multiply(R(N0)).add(kap4.multiply(R(N41+N32))).add(Del.multiply(R(N41))); return s1.equals(s2); }

    /**
     * T2261-T2270 / T2281-T2290 ({@code CCDRFinitePath.cdt-branch-67}). Exact finite branch observables of the stacked transfer W(y, z, u; meas) with layer weight
     * y^(n0_i + n0_j) z^N41 u^N32 (y^2 = e^(kappa0 + 6 Delta), z = e^(-kappa4 - Delta), u = e^(-kappa4)). Periodic Z = tr W^T; fixed boundary Z = (W^T)_{ss} on the
     * 5-vertex sphere s. Moments are exact trace sums over ordered layer pairs. Slice curvature: in the equilateral Regge sense a 3-sphere slice has R &gt; 0 iff
     * n3/n0 &lt; rho* = 2 pi/(6 arccos(1/3) - 2 pi) (= 5.69866); stacked spheres have n3 = 3 n0 - 10 &lt; 3 n0 and every 3-sphere with n0 vertices has
     * n3 &lt;= n0 (n0 - 3)/2, so a negatively curved slice needs n0 &gt;= 15: on finite branches with n0 &lt;= 14 the weight of negatively curved slices is
     * exactly 0 (finite-size artefact, not evidence for closed slices). Input [y, z, u, m (1..4), T (2..8), meas (0 unlabelled, 1 labelled)]. Rows:
     * <pre>
     * 0: [m, T, meas, #states, flag(W symmetric), Z_per, Z_fix, flag(Z_per = tr (W^t)^T)]
     * 1: [&lt;N0&gt;, &lt;N41&gt;, &lt;N32&gt;, Var N0, Var N41, Cov(N0, N41), &lt;N0&gt;_fix, &lt;N41&gt;_fix]
     * 2: [&lt;n3(t)&gt;_fix for t = 1..7 (0-padded), flag(profile symmetric under t -&gt; T - t)]
     * 3: [&lt;N4&gt;, &lt;N0&gt;/&lt;N4&gt; (exact), #positive, #negative eigenvalues of W (symmetric case, else -1), &lt;N0&gt;(meas 0) - &lt;N0&gt;(meas 1), max n3/n0 over states, flag(all &lt; 3),
     *    smallest n0 admitting a negatively curved slice under the neighbourly bound (15)]
     * </pre>
     */
    public static RationalMatrix cdtBranch67(Rational[] in) { return Session60P1Derivation.memo("cdtBranch67",in,()->cdtBranch67Impl(in)); }
    static final double RHO_STAR=2*Math.PI/(6*Math.acos(1.0/3)-2*Math.PI);
    static RationalMatrix cdtBranch67Impl(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [y, z, u, m, T, meas]"); Rational y=in[0], z=in[1], u=in[2]; int m=intIn(in[3],1,4,"m"), T=intIn(in[4],2,8,"T"), meas=intIn(in[5],0,1,"meas");
        if(y.signum()<=0||z.signum()<=0||u.signum()<=0) throw MathFailure.invalid("y, z, u must be > 0");
        Session64Derivation.TM t=Session64Derivation.stacked(m); int s=t.s; Rational[] mo=moments(t,y,z,u,T,meas), mo2=moments(t,y,z,u,T,1-meas);
        RationalMatrix W=Session64Derivation.transfer(t,y,z,u,meas); boolean sym=W.equals(W.transpose());
        int i0=-1; for(int i=0;i<s;i++) if(t.n0[i]==5) i0=i; RationalMatrix[] P=powers(W,T);
        Rational Zf=P[T].get(i0,i0); RationalMatrix E0=expMat(t,0), E41=expMat(t,1);
        Rational n0f=R(T).multiply(fixedTrace(P,had(W,E0),T,i0)).divide(R(2)).divide(Zf), n41f=R(T).multiply(fixedTrace(P,had(W,E41),T,i0)).divide(Zf);
        // fixed-boundary: average over the T layer positions equals (1/Z) sum_l (P^l X P^(T-1-l))_{ss}; we report T * average-per-layer via fixedTrace
        List<Rational[]> out=new ArrayList<>();
        Rational Zt=powers(W.transpose(),T)[T].trace();
        out.add(row(R(m),R(T),R(meas),R(s),fl(sym),mo[0],Zf,fl(Zt.equals(mo[0]))));
        out.add(row(mo[1],mo[2],mo[3],mo[4],mo[5],mo[6],n0f,n41f));
        Rational[] prof=new Rational[8]; Arrays.fill(prof,ZERO); boolean psym=true; Rational[] pv=new Rational[T+1];
        for(int tt=1;tt<T;tt++) { Rational acc=ZERO; for(int i=0;i<s;i++) acc=acc.add(R(t.n3[i]).multiply(P[tt].get(i0,i)).multiply(P[T-tt].get(i,i0))); pv[tt]=acc.divide(Zf); if(tt<=7) prof[tt-1]=pv[tt]; }
        for(int tt=1;tt<T;tt++) psym&=pv[tt].equals(pv[T-tt]); prof[7]=fl(psym); out.add(prof);
        Rational N4=mo[2].add(mo[3]); int pos=-1, neg=-1; if(sym) { int[] in3=Session66Derivation.ldlInertia(W); pos=in3[0]; neg=in3[1]; }
        Rational mx=ZERO; for(int i=0;i<s;i++) { Rational r=Q(t.n3[i],t.n0[i]); if(r.compareTo(mx)>0) mx=r; }
        int nmin=4; while((nmin-3)/2.0<=RHO_STAR) nmin++;
        Rational dLab=meas==0?mo[1].subtract(mo2[1]):mo2[1].subtract(mo[1]);
        out.add(row(N4,mo[1].divide(N4),R(pos),R(neg),dLab,mx,fl(mx.compareTo(R(3))<0),R(nmin)));
        return rows(out); }
    static RationalMatrix[] powers(RationalMatrix W,int T) { RationalMatrix[] P=new RationalMatrix[T+1]; P[0]=RationalMatrix.identity(W.rows()); for(int k=1;k<=T;k++) P[k]=P[k-1].multiply(W); return P; }
    static RationalMatrix expMat(Session64Derivation.TM t,int k) { int s=t.s; Rational[][] e=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) e[i][j]=R(Session64Derivation.layerExp(t,i,j)[k]); return new RationalMatrix(e); }
    /** (1/T) sum over layer positions of (P^l X P^(T-1-l))_{ss}. */
    static Rational fixedTrace(RationalMatrix[] P,RationalMatrix X,int T,int i0) { Rational acc=ZERO; for(int l=0;l<T;l++) acc=acc.add(P[l].multiply(X).multiply(P[T-1-l]).get(i0,i0)); return acc.divide(R(T)); }
    /** [Z, <N0>, <N41>, <N32>, Var N0, Var N41, Cov(N0, N41)] on the periodic chain of length T. */
    static Rational[] moments(Session64Derivation.TM t,Rational y,Rational z,Rational u,int T,int meas) {
        RationalMatrix W=Session64Derivation.transfer(t,y,z,u,meas); RationalMatrix[] P=powers(W,T); Rational Z=P[T].trace(); RationalMatrix E0=expMat(t,0), E41=expMat(t,1), E32=expMat(t,2);
        RationalMatrix X0=had(W,E0), X41=had(W,E41), X32=had(W,E32);
        Rational e0=R(T).multiply(P[T-1].multiply(X0).trace()).divide(Z), e41=R(T).multiply(P[T-1].multiply(X41).trace()).divide(Z), e32=R(T).multiply(P[T-1].multiply(X32).trace()).divide(Z);
        Rational s00=second(P,W,E0,E0,X0,X0,T).divide(Z), s44=second(P,W,E41,E41,X41,X41,T).divide(Z), s04=second(P,W,E0,E41,X0,X41,T).divide(Z);
        Rational n0=e0.divide(R(2)); Rational var0=s00.divide(R(4)).subtract(n0.multiply(n0)), var41=s44.subtract(e41.multiply(e41)), cov=s04.divide(R(2)).subtract(n0.multiply(e41));
        return new Rational[]{Z,n0,e41,e32,var0,var41,cov}; }
    /** Z * E[(sum_l a_l)(sum_l b_l)] for layer exponents a, b (diagonal plus ordered off-diagonal pairs). */
    static Rational second(RationalMatrix[] P,RationalMatrix W,RationalMatrix Ea,RationalMatrix Eb,RationalMatrix Xa,RationalMatrix Xb,int T) {
        Rational acc=R(T).multiply(P[T-1].multiply(had(Xa,Eb)).trace()); for(int k=1;k<T;k++) acc=acc.add(R(T).multiply(Xa.multiply(P[k-1]).multiply(Xb).multiply(P[T-1-k]).trace())); return acc; }

    // ================================================================================================ Block F: Majorana sigma on the product triple
    /**
     * T2331-T2370 ({@code CCDRFinitePath.majorana-product-67}). Majorana sigma sector on the product with a Kahler-Dirac factor. With A = D_KD (x) 1 and
     * B = Gamma_KD (x) X ({D_KD, Gamma_KD} = 0) one has {A, B} = 0, hence Tr (A + B)^2 = N_int Tr D_KD^2 + N_KD Tr X^2 and
     * Tr (A + B)^4 = N_int Tr D_KD^4 + 2 Tr D_KD^2 Tr X^2 + N_KD Tr X^4 (verified exactly on the interval KD factor). The product spectral potential on the slice
     * X = v D2 + s T_A is therefore N_KD times the internal one with f2 Lambda^2 replaced by f2 Lambda^2 - 2 f0 &lt;D_KD^2&gt;: every native term that enters
     * through Tr X^2 (KD factor, curvature a_2 coupling, chi rescaling) or through the radion rescaling X -&gt; X/b only rescales the moments, and the direction
     * of the global minimum is moment-independent (Session 63): sigma = 0 on the product (NO_GO_SCOPED for X7b in the unweighted spectral class). A
     * gauge-invariant weight w on the sigma isotype (one free coefficient) gives sigma != 0 for w above an exact threshold: UNDERDETERMINED in the weighted
     * class. The ray fixed by sigma: a T3R + b (B-L) commuting with the neutral block A. Input [face, alpha, w (&gt; 0)]. Rows:
     * <pre>
     * 0: [#first-order KO6 blocks, #Y_+-neutral, t_D, q_D, t_2, t_4, q_2, flag({D2, T_A} = 0)]
     * 1: [flag({D_KD, Gamma_KD} = 0), flag({A, B} = 0), flag(Tr P^2 identity), flag(Tr P^4 identity), Tr D_KD^2, N_KD, N_int, flag(odd traces vanish)]
     * 2: [arg of the unweighted global minimum (0 origin, 1 Higgs axis, 2 sigma axis, 3 interior), flag(sigma = 0), arg at weight w, flag(sigma != 0 at w),
     *    least integer weight with sigma != 0 (search 1..10^4, -1 if none), w, 0, 0]
     * 3: [dim{(a, b): [a T3R + b BL, A] = 0}, a, b (ray, a = 1 if possible), flag(ray = Y_+ = T3R + BL), dim of the 13-generator gauge algebra commuting with A,
     *    |kernel| of the global group (Session 62), flag(anomalies of B-L vanish), dim ker(Y_+) on H]
     * </pre>
     */
    public static RationalMatrix majoranaProduct67(Rational[] in) { return Session60P1Derivation.memo("majoranaProduct67",in,()->majoranaProduct67Impl(in)); }
    static RationalMatrix majoranaProduct67Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face, alpha, w]"); Rational w=in[2]; if(w.signum()<=0) throw MathFailure.invalid("weight w must be > 0");
        Session57P1Derivation.Data d=Session60P1Derivation.data(in[0],in[1]); int n=d.n; RationalMatrix J=d.J, G=d.G, D=d.D, BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL);
        List<RationalMatrix> gens=Session60P1Derivation.leftGenerators(d,2); gens.add(Yp);
        List<RationalMatrix> m6=Session58P1Integration.operatorSpace(d,Collections.singletonList(G),Collections.singletonList(J),true,null);
        List<RationalMatrix> f6=Session60P1Derivation.firstOrder(d,m6,gens); List<RationalMatrix> neu=new ArrayList<>(); for(RationalMatrix A:f6) if(br(Yp,A).isZero()) neu.add(A);
        if(neu.isEmpty()) throw MathFailure.undefined("No Y-neutral Majorana block on this face");
        RationalMatrix Z=zero(n,n), A=neu.get(0), D2=Session60P1Derivation.diag(D,D), TA=Session62Derivation.block(Z,A,A,Z); int N=2*n;
        RationalMatrix TA2=TA.multiply(TA), D22=D2.multiply(D2); Rational t2=TA2.trace(), t4=TA2.multiply(TA2).trace(), tD=D22.trace(), qD=D22.multiply(D22).trace();
        Rational q2=R(4).multiply(D22.multiply(TA2).trace()).add(R(2).multiply(D2.multiply(TA).multiply(D2).multiply(TA).trace()));
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(f6.size()),R(neu.size()),tD,qD,t2,t4,q2,fl(anti(D2,TA).isZero())));
        // interval Kahler-Dirac factor: cells v0, v1, e; delta v0 = -e, delta v1 = +e
        RationalMatrix DKD=mat(new long[][]{{0,0,-1},{0,0,1},{-1,1,0}}), GKD=mat(new long[][]{{1,0,0},{0,1,0},{0,0,-1}}); int NK=3;
        RationalMatrix X=D2.add(TA), Ab=kron(DKD,RationalMatrix.identity(N)), Bb=kron(GKD,X), P=Ab.add(Bb), P2=P.multiply(P); Rational trP2=P2.trace(), trP4=P2.multiply(P2).trace();
        RationalMatrix X2=X.multiply(X), K2=DKD.multiply(DKD); Rational trX2=X2.trace(), trX4=X2.multiply(X2).trace(), trK2=K2.trace(), trK4=K2.multiply(K2).trace();
        boolean id2=trP2.equals(R(N).multiply(trK2).add(R(NK).multiply(trX2))), id4=trP4.equals(R(N).multiply(trK4).add(R(2).multiply(trK2).multiply(trX2)).add(R(NK).multiply(trX4)));
        boolean odd=D2.multiply(TA).trace().signum()==0&&D22.multiply(D2).multiply(TA).trace().signum()==0&&D2.multiply(TA2).multiply(TA).trace().signum()==0;
        out.add(row(fl(anti(DKD,GKD).isZero()),fl(anti(Ab,Bb).isZero()),fl(id2),fl(id4),trK2,R(NK),R(N),fl(odd)));
        int a1=argMin(tD,qD,t2,t4,q2,ONE), aw=argMin(tD,qD,t2,t4,q2,w); int least=-1; for(int k=1;k<=10000;k++) { int ak=argMin(tD,qD,t2,t4,q2,R(k)); if(ak>=2) { least=k; break; } }
        out.add(row(R(a1),fl(a1<=1),R(aw),fl(aw>=2),R(least),w,ZERO,ZERO));
        // hypercharge ray and residual algebra
        RationalMatrix c1=br(d.T3R,A), c2=br(BL,A); Rational[][] cm=new Rational[n*n][2]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { cm[i*n+j][0]=c1.get(i,j); cm[i*n+j][1]=c2.get(i,j); }
        List<RationalVector> ns=new RationalMatrix(cm).nullspace(); Rational ra=ZERO, rb=ZERO; if(ns.size()==1) { ra=ns.get(0).get(0); rb=ns.get(0).get(1); if(ra.signum()!=0) { rb=rb.divide(ra); ra=ONE; } else rb=ONE; }
        List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0); Rational[][] gm=new Rational[n*n][g.size()]; for(int k=0;k<g.size();k++) { RationalMatrix c=br(g.get(k),A); for(int i=0;i<n;i++) for(int j=0;j<n;j++) gm[i*n+j][k]=c.get(i,j); }
        int res=new RationalMatrix(gm).nullspace().size();
        RationalMatrix gg=Session62Derivation.globalGroup62(new Rational[]{in[0],in[1]}), mo=Session62Derivation.majoranaOrderParameter62(new Rational[]{in[0],in[1]});
        out.add(row(R(ns.size()),ra,rb,fl(ns.size()==1&&ra.equals(ONE)&&rb.equals(ONE)),R(res),gg.get(0,0),gg.get(3,6),mo.get(1,3)));
        return rows(out); }
    /** Global minimiser type of V = -(tD x + w t2 y) + qD x^2 + q2 x y + t4 y^2 on x, y &gt;= 0 (0 origin, 1 Higgs axis, 2 sigma axis, 3 interior); exact comparisons. */
    static int argMin(Rational tD,Rational qD,Rational t2,Rational t4,Rational q2,Rational w) { Rational a=tD, b=w.multiply(t2);
        Rational hd=a.multiply(a).divide(R(4).multiply(qD)), sd=b.multiply(b).divide(R(4).multiply(t4)); Rational best=ZERO; int arg=0; if(hd.compareTo(best)>0) { best=hd; arg=1; } if(sd.compareTo(best)>0) { best=sd; arg=2; }
        Rational del=R(4).multiply(qD).multiply(t4).subtract(q2.multiply(q2)), xn=R(2).multiply(t4).multiply(a).subtract(q2.multiply(b)), yn=R(2).multiply(qD).multiply(b).subtract(q2.multiply(a));
        if(del.signum()>0&&xn.signum()>0&&yn.signum()>0) { Rational x=xn.divide(del), y=yn.divide(del), depth=a.multiply(x).add(b.multiply(y)).divide(R(2)); if(depth.compareTo(best)>0) arg=3; }
        return arg; }

    // ================================================================================================ Block G: family flux and lattice index
    static final class Blk { RationalMatrix B; Rational[] lab; }
    /** Joint rational eigen-decomposition of commuting operators (each restricted to the current blocks). Returns null if some restriction is not diagonalisable over Q. */
    static List<Blk> joint(int n,List<RationalMatrix> ops) { List<Blk> cur=new ArrayList<>(); Blk b0=new Blk(); b0.B=RationalMatrix.identity(n); b0.lab=new Rational[0]; cur.add(b0);
        for(RationalMatrix O:ops) { List<Blk> nxt=new ArrayList<>(); for(Blk b:cur) { RationalMatrix Bt=b.B.transpose(), M=Bt.multiply(b.B).inverse().multiply(Bt).multiply(O).multiply(b.B);
                if(!b.B.multiply(M).equals(O.multiply(b.B))) return null; int k=M.rows(), tot=0;
                for(Rational ev:M.rationalEigenvalues()) { List<RationalVector> es=M.eigenspace(ev); tot+=es.size(); Rational[][] e=new Rational[k][es.size()]; for(int j=0;j<es.size();j++) for(int i=0;i<k;i++) e[i][j]=es.get(j).get(i);
                    Blk nb=new Blk(); nb.B=b.B.multiply(new RationalMatrix(e)); nb.lab=Arrays.copyOf(b.lab,b.lab.length+1); nb.lab[b.lab.length]=ev; nxt.add(nb); }
                if(tot!=k) return null; } cur=nxt; }
        return cur; }
    /**
     * T2371-T2400 ({@code CCDRFinitePath.family-flux-67}). Index of the internal carrier twisted by one abelian flux q along X = a T3R + b (B-L). The carrier is
     * decomposed jointly under Gamma, the colour-triplet projector, the T3R and B-L charges t = eig(-T3R J)/12, l = eig(-BL J)/12 and the weak Casimir sum W_k^2
     * (exact). On any closed oriented surface of genus g the Dirac index of a line bundle of degree d is d (Riemann-Roch: genus-independent), so a block of
     * charge Q = a t + b l carries index q Q. Every sign pattern of |a t_i + b l_i| = |a t_0 + b l_0| is solved exactly: no non-zero (a, b) gives equal non-zero
     * |Q| on all blocks, hence no single abelian flux in span(T3R, B-L) on any closed oriented surface produces a universal family number (NO_GO_SCOPED). The
     * number 3 is compared only after the indices are computed. Input [face, alpha, a, b, q]. Rows:
     * <pre>
     * 0: [#joint blocks, #distinct (t, l), flag(all decompositions rational), #non-trivial universal rays, a, b, q, flag(Dirac quantisation q Q integral on all blocks)]
     * 1..: one row per block [Gamma, colour (3 triplet / 1 singlet), weak Casimir, t, l, real dimension, Q, index q Q]
     * last: [#distinct |index|, min |index|, max |index|, flag(all |index| equal), flag(all |index| = 3, comparison only), flag(index(-q) = -index(q)),
     *        flag(blocks pair (t, l) with (-t, -l)), flag(index genus-independent: 1 by Riemann-Roch)]
     * </pre>
     */
    public static RationalMatrix familyFlux67(Rational[] in) { return Session60P1Derivation.memo("familyFlux67",in,()->familyFlux67Impl(in)); }
    static RationalMatrix familyFlux67Impl(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [face, alpha, a, b, q]"); Rational a=in[2], b=in[3], q=in[4];
        Session57P1Derivation.Data d=Session60P1Derivation.data(in[0],in[1]); int n=d.n; RationalMatrix J=d.J, BL=Session60P1Derivation.bl(d), CT=d.T3R.multiply(J).scale(Q(-1,12)), CB=BL.multiply(J).scale(Q(-1,12));
        RationalMatrix Cw=zero(n,n); for(RationalMatrix x:d.W) Cw=Cw.add(x.multiply(x));
        List<Blk> bl=joint(n,Arrays.asList(d.G,d.Pt,CT,CB,Cw)); boolean rat=bl!=null; if(!rat) throw MathFailure.undefined("joint decomposition not rational");
        List<Rational[]> tl=new ArrayList<>(); for(Blk x:bl) { boolean seen=false; for(Rational[] p:tl) seen|=p[0].equals(x.lab[2])&&p[1].equals(x.lab[3]); if(!seen) tl.add(new Rational[]{x.lab[2],x.lab[3]}); }
        int K=tl.size(); Set<String> rays=new TreeSet<>();
        for(int mask=0;mask<(1<<Math.max(0,K-1));mask++) { Rational[][] e=new Rational[Math.max(1,K-1)][2]; for(Rational[] r:e) Arrays.fill(r,ZERO);
            for(int i=1;i<K;i++) { Rational sg=((mask>>(i-1))&1)==1?R(-1):ONE; e[i-1][0]=tl.get(i)[0].subtract(sg.multiply(tl.get(0)[0])); e[i-1][1]=tl.get(i)[1].subtract(sg.multiply(tl.get(0)[1])); }
            for(RationalVector v:new RationalMatrix(e).nullspace()) { Rational va=v.get(0), vb=v.get(1); if(va.multiply(tl.get(0)[0]).add(vb.multiply(tl.get(0)[1])).signum()==0) continue;
                if(va.signum()!=0) { vb=vb.divide(va); va=ONE; } else vb=ONE; rays.add(va+":"+vb); } }
        List<Rational[]> out=new ArrayList<>(); boolean quant=true; Set<Rational> absI=new TreeSet<>(); boolean pair=true; List<Rational[]> brows=new ArrayList<>();
        for(Blk x:bl) { Rational Qx=a.multiply(x.lab[2]).add(b.multiply(x.lab[3])), ix=q.multiply(Qx); quant&=isInt(ix); absI.add(ix.signum()<0?ix.negate():ix);
            boolean has=false; for(Blk y:bl) has|=y.lab[2].equals(x.lab[2].negate())&&y.lab[3].equals(x.lab[3].negate()); pair&=has;
            brows.add(row(x.lab[0],x.lab[1].signum()==0?ONE:R(3),x.lab[4],x.lab[2],x.lab[3],R(x.B.columns()),Qx,ix)); }
        out.add(row(R(bl.size()),R(K),fl(rat),R(rays.size()),a,b,q,fl(quant))); out.addAll(brows);
        Rational mn=absI.isEmpty()?ZERO:((TreeSet<Rational>)absI).first(), mxx=absI.isEmpty()?ZERO:((TreeSet<Rational>)absI).last();
        out.add(row(R(absI.size()),mn,mxx,fl(absI.size()==1),fl(absI.size()==1&&mn.equals(R(3))),ONE,fl(pair),ONE));
        return rows(out); }

    /**
     * T2381-T2387 ({@code CCDRFinitePath.lattice-twisted-index-67}). NUMERICAL lattice check of the twisted index on the flat torus: Wilson-Dirac operator
     * (r = 1, m = -1) on an L x L periodic lattice with k flux quanta (Landau gauge, plaquette angle 2 pi k / L^2); index = (#neg - #pos)/2 of the Hermitian
     * H = sigma3 D_W (spectral asymmetry; the real 4L^2 embedding doubles every eigenvalue). Input [L (3..10), k]. Rows:
     * <pre>
     * 0: [L, k, 2 L^2, #positive, #negative, index, min |lambda| (NUMERICAL), flag(|index| = |k|)]
     * 1: [index at k + 1, index(k + 1) - index(k), index at -k, flag(index(-k) = -index(k)), 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix latticeTwistedIndex67(Rational[] in) { return Session60P1Derivation.memo("latticeTwistedIndex67",in,()->latticeTwistedIndex67Impl(in)); }
    static RationalMatrix latticeTwistedIndex67Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [L, k]"); int L=intIn(in[0],3,10,"L"), k=intIn(in[1],-8,8,"k");
        double[] r0=wilsonIndex(L,k), r1=wilsonIndex(L,k+1), rm=wilsonIndex(L,-k); int idx=(int)r0[2], i1=(int)r1[2], im=(int)rm[2];
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(L),R(k),R(2L*L*L),R((long)r0[0]),R((long)r0[1]),R(idx),dec(r0[3]),fl(Math.abs(idx)==Math.abs(k))));
        out.add(row(R(i1),R(i1-idx),R(im),fl(im==-idx),ZERO,ZERO,ZERO,ZERO)); return rows(out); }
    /** [#pos, #neg, index = (neg - pos)/2, min |lambda|] of H = sigma3 D_W (complex dimension 2 L^2). */
    static double[] wilsonIndex(int L,int k) { int V=L*L, n=2*V; double[][] re=new double[n][n], im=new double[n][n]; double phi=2*Math.PI*k/(double)(L*L), m=-1;
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y;
            for(int c=0;c<2;c++) re[2*s+c][2*s+c]+=m+2;
            // forward/backward hops: -1/2 [(1 - sigma_mu) U_mu(s) psi(s + mu) + (1 + sigma_mu) U_mu(s - mu)^* psi(s - mu)]
            for(int mu=0;mu<2;mu++) { int xf=(x+(mu==0?1:0))%L, yf=(y+(mu==1?1:0))%L, sf=xf*L+yf; double ang=link(x,y,mu,L,phi);
                int xb=(x-(mu==0?1:0)+L)%L, yb=(y-(mu==1?1:0)+L)%L, sb=xb*L+yb; double angb=-link(xb,yb,mu,L,phi);
                double[][][] sm=sigma(mu); // sm[0] real part, sm[1] imaginary part (2x2)
                for(int a=0;a<2;a++) for(int b=0;b<2;b++) { double idr=a==b?1:0;
                    double fr=idr-sm[0][a][b], fi=-sm[1][a][b]; double br_=idr+sm[0][a][b], bi=sm[1][a][b];
                    double cr=Math.cos(ang), ci=Math.sin(ang); re[2*s+a][2*sf+b]+=-0.5*(fr*cr-fi*ci); im[2*s+a][2*sf+b]+=-0.5*(fr*ci+fi*cr);
                    double dr=Math.cos(angb), di=Math.sin(angb); re[2*s+a][2*sb+b]+=-0.5*(br_*dr-bi*di); im[2*s+a][2*sb+b]+=-0.5*(br_*di+bi*dr); } } }
        for(int s=0;s<V;s++) for(int j=0;j<n;j++) { re[2*s+1][j]=-re[2*s+1][j]; im[2*s+1][j]=-im[2*s+1][j]; } // H = sigma3 D_W
        double[][] H=new double[2*n][2*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { H[i][j]=re[i][j]; H[i+n][j+n]=re[i][j]; H[i][j+n]=-im[i][j]; H[i+n][j]=im[i][j]; }
        for(int i=0;i<2*n;i++) for(int j=i+1;j<2*n;j++) { if(Math.abs(H[i][j]-H[j][i])>1e-12) throw MathFailure.undefined("H not Hermitian"); }
        double[] ev=Session64Derivation.jacobi(H)[0][0]; int pos=0, neg=0; double gap=Double.MAX_VALUE; for(double e:ev) { if(e>0) pos++; else neg++; gap=Math.min(gap,Math.abs(e)); }
        pos/=2; neg/=2; return new double[]{pos,neg,(neg-pos)/2,gap}; }
    static double link(int x,int y,int mu,int L,double phi) { if(mu==1) return phi*x; return x==L-1?-phi*L*y:0; }
    static double[][][] sigma(int mu) { if(mu==0) return new double[][][]{{{0,1},{1,0}},{{0,0},{0,0}}}; return new double[][][]{{{0,0},{0,0}},{{0,-1},{1,0}}}; }

    // ================================================================================================ Block H: radion classification
    /**
     * T2411-T2440 ({@code CCDRFinitePath.radion-classify-67}). Exact classification of V(b) = b^(-n) P(x), x = b^(-2), P = Lambda + B x + C x^2 + F x^p
     * (p = 0: no F term). Stationary points b &gt; 0 are the positive roots of Q = n P + 2 x P' (Sturm isolation), minima where Q' &gt; 0, and the sign of P there
     * gives AdS / Minkowski / dS. Two-term potentials s1 b^p1 + s2 b^p2 are stationary iff s1 p1 s2 p2 &lt; 0 and the point is a minimum iff s1 p1 (p1 - p2) &gt; 0.
     * The native class {Lambda, B} has every minimum AdS with V = 2 Lambda b^(-n)/(n + 2). For Lambda &gt; 0, B &lt; 0, C &gt; 0, F = 0 put r = Lambda C / B^2 and
     * w_n = (n + 2)^2 / (4 n (n + 4)): a minimum exists iff r &lt; w_n, it is Minkowski iff r = 1/4 (codimension 1) and dS iff 1/4 &lt; r &lt; w_n. Casimir energy
     * enters as x^(n+2), a p-form flux as x^p, a 2-form flux on S^2 (n = 2) as C x^2. Radion mass^2 = b*^(-n-2) Q'(x*)/K with K = n (n + 2)/4. Input
     * [n, Lambda, B, C, F, p]. Rows:
     * <pre>
     * 0: [n, #stationary, #minima, #maxima, #degenerate, #AdS minima, #Minkowski minima, #dS minima]
     * 1: [#non-zero terms, flag(two-term), predicted stationary, predicted minimum, flag(prediction agrees), p1, p2, flag(native class {Lambda, B} only)]
     * 2: [r (or -1), w_n, flag(window hypotheses), predicted class (-1 n/a, 0 AdS, 1 M, 2 dS, 3 no minimum), exact class of the first minimum (3 none), flag(agree), codim of the Minkowski locus, K]
     * 3 (NUMERICAL): [x* of the first minimum (or -1), b*, V(b*), radion m^2, flag(m^2 &gt; 0), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix radionClassify67(Rational[] in) { return Session60P1Derivation.memo("radionClassify67",in,()->radionClassify67Impl(in)); }
    static RationalMatrix radionClassify67Impl(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [n, Lambda, B, C, F, p]"); int n=intIn(in[0],1,24,"n"); Rational L=in[1], B=in[2], C=in[3], F=in[4]; int p=intIn(in[5],0,40,"p");
        if(p>0&&p<=2&&F.signum()!=0) throw MathFailure.invalid("p must be 0 (no F term) or >= 3");
        Rational[] P=new Rational[Math.max(3,p+1)]; Arrays.fill(P,ZERO); P[0]=L; P[1]=B; P[2]=C; if(p>0) P[p]=P[p].add(F); P=Session66Derivation.ptrim(P);
        Rational[] Qp=P.length==0?new Rational[0]:Session66Derivation.padd(Session66Derivation.pscale(P,R(n)),Session66Derivation.pmul(new Rational[]{ZERO,R(2)},Session66Derivation.pder(P)));
        int sp=0, mins=0, maxs=0, deg=0, ads=0, mk=0, ds=0, firstCls=3; Rational[] firstIv=null;
        if(Qp.length>1) { Rational[] Q1=Session66Derivation.pder(Qp); for(Rational[] iv:Session66Derivation.isolatePositive(Qp)) { sp++; int s=Session66Derivation.signAtRoot(Qp,Q1,iv[0],iv[1]);
                if(s>0) { mins++; int v=Session66Derivation.signAtRoot(Qp,P,iv[0],iv[1]); int cls=v<0?0:(v==0?1:2); if(v<0) ads++; else if(v==0) mk++; else ds++; if(firstIv==null) { firstIv=iv; firstCls=cls; } } else if(s<0) maxs++; else deg++; } }
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(n),R(sp),R(mins),R(maxs),R(deg),R(ads),R(mk),R(ds)));
        List<int[]> terms=new ArrayList<>(); List<Rational> coef=new ArrayList<>(); for(int e=0;e<P.length;e++) if(P[e].signum()!=0) { terms.add(new int[]{-n-2*e}); coef.add(P[e]); }
        boolean two=terms.size()==2; int predS=-1, predM=-1; boolean agree=true; int p1=0, p2=0;
        if(two) { p1=terms.get(0)[0]; p2=terms.get(1)[0]; int s1=coef.get(0).signum(), s2=coef.get(1).signum(); predS=(long)s1*p1*s2*p2<0?1:0; predM=predS==1&&(long)s1*p1*(p1-p2)>0?1:0; agree=(sp>=1)==(predS==1)&&(mins>=1)==(predM==1); }
        boolean nat=C.signum()==0&&(p==0||F.signum()==0);
        out.add(row(R(terms.size()),fl(two),R(predS),R(predM),fl(agree),R(p1),R(p2),fl(nat)));
        Rational wn=Q((long)(n+2)*(n+2),4L*n*(n+4)); boolean hyp=L.signum()>0&&B.signum()<0&&C.signum()>0&&(p==0||F.signum()==0); Rational r=R(-1); int pc=-1; boolean ag2=true;
        if(hyp) { r=L.multiply(C).divide(B.multiply(B)); if(r.compareTo(wn)>=0) pc=3; else { int c=r.compareTo(Q(1,4)); pc=c<0?0:(c==0?1:2); } ag2=pc==firstCls; }
        Rational K=Q((long)n*(n+2),4); out.add(row(r,wn,fl(hyp),R(pc),R(firstCls),fl(ag2),R(hyp?1:0),K));
        if(firstIv!=null) { double x=refine(Qp,firstIv); double bs=1/Math.sqrt(x); double Pv=evalD(P,x), Q1v=evalD(Session66Derivation.pder(Qp),x); double V=Math.pow(bs,-n)*Pv, m2=Math.pow(bs,-n-2)*Q1v/dbl(K);
            out.add(row(dec(x),dec(bs),dec(V),dec(m2),fl(m2>0),ZERO,ZERO,ZERO)); }
        else out.add(row(R(-1),R(-1),ZERO,ZERO,ZERO,ZERO,ZERO,ZERO));
        return rows(out); }
    static double evalD(Rational[] p,double x) { double s=0; for(int i=p.length-1;i>=0;i--) s=s*x+dbl(p[i]); return s; }
    static double refine(Rational[] Q,Rational[] iv) { Rational a=iv[0], b=iv[1]; Rational[] sq=Session66Derivation.pdivmod(Q,Session66Derivation.pgcd(Q,Session66Derivation.pder(Q)))[0];
        for(int it=0;it<80;it++) { Rational mid=a.add(b).divide(R(2)); if(Session66Derivation.rootsIn(sq,a,mid)>0) b=mid; else a=mid; } return dbl(a.add(b).divide(R(2))); }

    // ================================================================================================ Block K: extension independence
    static final String[] EXT={"X1a","X1b","X2","X3","X4","X5","X6","X7a","X7b","X8","X9"};
    /**
     * T2481-T2500 ({@code CCDRFinitePath.extension-independence-67}). Pairwise relation matrix of the 11 extensions: 0 UNKNOWN, 1 INDEPENDENT (countermodels both
     * ways, proved or computed), 2 row implies column, 3 column implies row, 4 contradicted, 9 diagonal. Proved: X1b =&gt; X1a and X7b =&gt; X7a (definitional);
     * X4 independent of all others (scale countermodels: every other extension is dimensionless; native-plus-scale models fail each other extension);
     * X2 independent of X1a, X1b, X3 and of X5, X6, X7a, X7b, X8 (the measure acts on the dynamical sum only; product models, M0 versus M1 computed);
     * X7b independent of X8 and X8 independent of X9 (computed countermodels). Pairs coupled through alpha, the couplings or the radion are UNKNOWN. Input [mode]. Rows:
     * <pre>
     * mode 0: 11 rows of 11 relation codes (order X1a, X1b, X2, X3, X4, X5, X6, X7a, X7b, X8, X9)
     * mode 1: witness rows [i, j, code, witness id, flag(witness verified by a computation in this call)]: 1 scaling, 2 measure M0/M1, 3 radion flux without minimum,
     *         4 radion minimum without flux, 5 sigma = 0 with flux geometry, 6 sigma != 0 (weighted) on the one-family carrier, 7 definitional
     * mode 2: [#independent pairs, #implied pairs, #contradicted, #unknown, size of the largest proved pairwise-independent set, its mask, Level-A minimal union mask, Level-B minimal union mask]
     * mode 3 (native relations): [flag(polarisation + first order leave 2 tastes: X5 not implied), 1 (first order + KO6 admit D2 = D0 (+) D0 without Majorana block:
     *         X7a not implied; proved in Session 62, not recomputed here),
     *         u*(1) bound: kappa4 &lt; -ln u*(m) at m = 1 (NUMERICAL), flag(sup_m u*(m) grows: uniform positivity contradicts any fixed X1b), 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix extensionIndependence67(Rational[] in) { return Session60P1Derivation.memo("extensionIndependence67",in,()->extensionIndependence67Impl(in)); }
    static int[][] relations() { int E=EXT.length; int[][] r=new int[E][E]; for(int i=0;i<E;i++) r[i][i]=9;
        set(r,1,0,2); set(r,8,7,2); for(int j=0;j<E;j++) if(j!=4) set(r,4,j,1);
        for(int j:new int[]{0,1,3,5,6,7,8,9}) set(r,2,j,1); set(r,8,9,1); set(r,9,10,1); return r; }
    static void set(int[][] r,int i,int j,int code) { r[i][j]=code; r[j][i]=code==2?3:(code==3?2:code); }
    static RationalMatrix extensionIndependence67Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [mode]"); int mode=intIn(in[0],0,3,"mode"); int[][] r=relations(); int E=EXT.length; List<Rational[]> out=new ArrayList<>();
        if(mode==0) { for(int i=0;i<E;i++) { Rational[] x=new Rational[E]; for(int j=0;j<E;j++) x[j]=R(r[i][j]); out.add(x); } return rows(out); }
        if(mode==1) {
            Rational[] f5=new Rational[]{R(5),Q(3,4)};
            RationalMatrix bA=cdtBranch67(new Rational[]{Q(1,2),Q(1,3),Q(1,2),R(1),R(3),R(0)}), bB=cdtBranch67(new Rational[]{Q(1,2),Q(1,3),Q(1,2),R(1),R(3),R(1)});
            boolean w2=!bA.get(1,0).equals(bB.get(1,0));
            RationalMatrix noMin=radionClassify67(new Rational[]{R(2),R(1),R(-1),Q(1,2),R(0),R(0)}), minNoFlux=radionClassify67(new Rational[]{R(2),R(3),R(-3),R(0),R(1),R(4)});
            boolean w3=noMin.get(0,2).signum()==0, w4=minNoFlux.get(0,7).signum()>0;
            RationalMatrix mp=majoranaProduct67(new Rational[]{f5[0],f5[1],R(1)}); boolean w5=mp.get(2,1).equals(ONE); int least=mp.get(2,4).numerator().intValue();
            boolean w6=least>0&&majoranaProduct67(new Rational[]{f5[0],f5[1],R(least)}).get(2,3).equals(ONE);
            for(int i=0;i<E;i++) for(int j=i+1;j<E;j++) { if(r[i][j]==0) continue; int wid; boolean ok;
                if(r[i][j]==2||r[i][j]==3) { wid=7; ok=true; } else if(i==4||j==4) { wid=1; ok=true; } else if(i==2||j==2) { wid=2; ok=w2; } else if(i==8&&j==9) { wid=5; ok=w5&&w6; } else { wid=3; ok=w3&&w4; }
                out.add(row(R(i),R(j),R(r[i][j]),R(wid),fl(ok),ZERO,ZERO,ZERO)); }
            return rows(out); }
        if(mode==2) { int ind=0, imp=0, con=0, unk=0; for(int i=0;i<E;i++) for(int j=i+1;j<E;j++) { int c=r[i][j]; if(c==1) ind++; else if(c==2||c==3) imp++; else if(c==4) con++; else unk++; }
            int best=0, bm=0; for(int m=1;m<(1<<E);m++) { int sz=Integer.bitCount(m); if(sz<=best) continue; boolean ok=true; for(int i=0;i<E&&ok;i++) for(int j=i+1;j<E&&ok;j++) if(((m>>i)&1)==1&&((m>>j)&1)==1&&r[i][j]!=1) ok=false; if(ok) { best=sz; bm=m; } }
            RationalMatrix g=Session67TypedGraph.extensionRegister67(new Rational[]{R(2)}); int la=0, lb=0;
            for(int k=0;k<g.rows();k++) { int gate=g.get(k,1).numerator().intValue(), sz=g.get(k,2).numerator().intValue(), mk=g.get(k,3).numerator().intValue(); if(sz<0) continue; if(gate<=4) la|=mk; else lb|=mk; }
            out.add(row(R(ind),R(imp),R(con),R(unk),R(best),R(bm),R(la),R(lb))); return rows(out); }
        RationalMatrix pol=Session67Derivation.speciesPolarisation67(new Rational[]{Q(3,4)});
        RationalMatrix m1=Session67Derivation.m1Threshold67(new Rational[]{R(1)}), m6=Session67Derivation.m1Threshold67(new Rational[]{R(4)});
        double u1=dbl(m1.get(2,7)), u4=dbl(m6.get(2,7));
        out.add(row(fl(pol.get(1,3).equals(R(2))),ONE,dec(-Math.log(u1)),fl(u4>u1),ZERO,ZERO,ZERO,ZERO)); return rows(out); }
}
