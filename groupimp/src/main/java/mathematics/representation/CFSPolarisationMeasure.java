package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 46 (T1047, T1048, T1049, T1050; residual CFS-A/B/E/F; paths P3 and P6). Global problem for the CFS functional on measures supported
 * on the polarisation variety, using the exact pair Lagrangian of {@link NativeFiniteDirac#cfsPolarisationPenalty} (S45, T1023):
 * L(c) = 16 max(0, t^2 - 4 a^2 b^2), t = ((a - b)^2 + (a + b)^2 c)/2, c = u.v.
 *
 * <ul>
 * <li>{@link #globalBracket}: certified two-sided bracket for min_mu S(mu) over all Borel probability measures on S^2: an explicit rational
 *     configuration (stereographic rational points, rational weights) gives an exact upper bound; a Delsarte-Yudin witness g = sum g_l P_l with
 *     g_l >= 0 (l >= 1) and g <= L on [-1, 1] (checked by exact Sturm root isolation) gives the lower bound S(mu) >= g_0 for every mu, because
 *     S(mu) = sum_l f_l ||mu_l||^2 >= sum_l g_l ||mu_l||^2 >= g_0 (addition theorem: ||mu_l||^2 >= 0, ||mu_0||^2 = 1).</li>
 * <li>{@link #twoTierAction}: the same functional on the actual Two-Tier carrier (P6): Comm(L_TT) contains the central tier swap z = R_u and the
 *     three anticommuting symmetric involutions R_{i q_a}; local operators F = a (P^+_{u+} + P^-_{u-}) - b (P^+_{-u+} + P^-_{-u-}) with
 *     P^pm_v = e_pm (1 - sum v_a R_{i q_a})/2 on the 128-dimensional carrier, so the polarisation variety is S^2 x S^2.</li>
 * </ul>
 */
public final class CFSPolarisationMeasure {
    private CFSPolarisationMeasure() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational abs(Rational x) { return x.signum()<0?x.negate():x; }
    static int intOf(Rational x) { if(!x.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("Expected an integer, got "+x); return x.numerator().intValueExact(); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational q(long p,long r) { return Rational.of(p,r); }

    static Rational tOf(Rational a,Rational b,Rational c) { Rational am=a.subtract(b),ap=a.add(b); return am.multiply(am).add(ap.multiply(ap).multiply(c)).divide(Rational.of(2)); }
    /** Pair Lagrangian L(c) (S45 T1023 closed form, verified there on the 64x64 chain). */
    public static Rational lagrangian(Rational a,Rational b,Rational c) { Rational t=tOf(a,b,c); Rational v=t.multiply(t).subtract(Rational.of(4).multiply(a).multiply(a).multiply(b).multiply(b)); return v.signum()>0?Rational.of(16).multiply(v):ZERO; }
    static Rational cStar(Rational a,Rational b) { Rational ap=a.add(b); return a.multiply(a).negate().add(Rational.of(6).multiply(a).multiply(b)).subtract(b.multiply(b)).divide(ap.multiply(ap)); }
    static Rational[] stereo(Rational s,Rational t,boolean flip) { Rational d=s.multiply(s).add(t.multiply(t)).add(ONE); Rational[] p={Rational.of(2).multiply(s).divide(d),Rational.of(2).multiply(t).divide(d),s.multiply(s).add(t.multiply(t)).subtract(ONE).divide(d)}; if(flip) for(int k=0;k<3;k++) p[k]=p[k].negate(); return p; }
    static Rational dot(Rational[] x,Rational[] y) { Rational s=ZERO; for(int k=0;k<x.length;k++) s=s.add(x[k].multiply(y[k])); return s; }

    // ---------------------------------------------------------------------------------------------- polynomials (ascending coefficients)
    static Rational[] pmul(Rational[] x,Rational[] y) { Rational[] r=new Rational[x.length+y.length-1]; Arrays.fill(r,ZERO); for(int i=0;i<x.length;i++) for(int j=0;j<y.length;j++) r[i+j]=r[i+j].add(x[i].multiply(y[j])); return r; }
    static Rational[] padd(Rational[] x,Rational[] y,Rational sy) { Rational[] r=new Rational[Math.max(x.length,y.length)]; for(int i=0;i<r.length;i++) r[i]=(i<x.length?x[i]:ZERO).add(i<y.length?y[i].multiply(sy):ZERO); return r; }
    static List<Rational[]> legendre(int D) { List<Rational[]> p=new ArrayList<>(); p.add(new Rational[]{ONE}); if(D>=1) p.add(new Rational[]{ZERO,ONE});
        for(int l=1;l<D;l++) { Rational[] x=pmul(new Rational[]{ZERO,ONE},p.get(l)); Rational[] r=padd(x,new Rational[]{ZERO},ONE); for(int i=0;i<r.length;i++) r[i]=r[i].multiply(Rational.of(2*l+1,l+1)); p.add(padd(r,p.get(l-1),Rational.of(-l,l+1))); } return p; }
    static Rational integrate(Rational[] p,Rational lo,Rational hi) { Rational s=ZERO; for(int i=0;i<p.length;i++) s=s.add(p[i].multiply(hi.pow(i+1).subtract(lo.pow(i+1))).divide(Rational.of(i+1))); return s; }
    /** L(c) on [c*, 1] as a quadratic polynomial in c. */
    static Rational[] lagPoly(Rational a,Rational b) { Rational am=a.subtract(b),ap=a.add(b); Rational[] t={am.multiply(am).divide(Rational.of(2)),ap.multiply(ap).divide(Rational.of(2))}; Rational[] t2=pmul(t,t); t2[0]=t2[0].subtract(Rational.of(4).multiply(a).multiply(a).multiply(b).multiply(b)); for(int i=0;i<t2.length;i++) t2[i]=t2[i].multiply(Rational.of(16)); return t2; }
    /** p > 0 on the closed interval [lo, hi], certified exactly: p(lo) > 0 and the Sturm sequence shows no real root in (lo, hi]. */
    static boolean positiveOn(Rational[] p,Rational lo,Rational hi) {
        Rational[] x=trim(p); if(x.length==1) return x[0].signum()>0;
        if(eval(x,lo).signum()<=0||eval(x,hi).signum()<=0) return false;
        List<Rational[]> seq=new ArrayList<>(); seq.add(x); seq.add(trim(derivative(x)));
        while(seq.get(seq.size()-1).length>1||seq.get(seq.size()-1)[0].signum()!=0) { Rational[] r=rem(seq.get(seq.size()-2),seq.get(seq.size()-1)); if(r.length==1&&r[0].signum()==0) break; for(int i=0;i<r.length;i++) r[i]=r[i].negate(); seq.add(r); }
        return changes(seq,lo)-changes(seq,hi)==0;
    }
    static Rational[] trim(Rational[] p) { int d=p.length-1; while(d>0&&p[d].signum()==0) d--; return Arrays.copyOf(p,d+1); }
    static Rational eval(Rational[] p,Rational x) { Rational r=ZERO; for(int i=p.length-1;i>=0;i--) r=r.multiply(x).add(p[i]); return r; }
    static Rational[] derivative(Rational[] p) { if(p.length==1) return new Rational[]{ZERO}; Rational[] d=new Rational[p.length-1]; for(int i=1;i<p.length;i++) d[i-1]=p[i].multiply(Rational.of(i)); return d; }
    static Rational[] rem(Rational[] a,Rational[] b) { Rational[] r=a.clone(); int db=b.length-1; for(int k=r.length-1;k>=db;k--) { if(r[k].signum()==0) continue; Rational c=r[k].divide(b[db]); for(int j=0;j<=db;j++) r[k-db+j]=r[k-db+j].subtract(c.multiply(b[j])); } return trim(db==0?new Rational[]{ZERO}:Arrays.copyOf(r,Math.max(1,db))); }
    static int changes(List<Rational[]> seq,Rational x) { int c=0,last=0; for(Rational[] p:seq) { int s=eval(p,x).signum(); if(s==0) continue; if(last!=0&&s!=last) c++; last=s; } return c; }

    /**
     * T1047 / T1048 / T1050 (residual CFS-A, CFS-B, CFS-F; P3). Input [a, b, N, (s_i, t_i, w_i, flip_i) x N, D, g_0, ..., g_D] with 0 < b < a,
     * rational stereographic parameters (point = image of (s, t) from the north pole, negated when flip = 1), weights w_i > 0 summing to 1, and a
     * Legendre witness g. Rows (8 columns):
     * 0: [S(config) (exact upper bound for the global minimum), c*, L(1) (= S of a Dirac measure), L(1)/12 (value of the best measure whose
     *     support pairs are all non-interacting when c* = 1/2: 12 equal masses, Tammes bound), flag(S < L(1)/12: the global minimiser has interacting
     *     pairs), S(uniform) = f_0, flag(S < f_0: uniform measure not minimal), N];
     * 1: [g_0 (certified lower bound for every probability measure), flag(g_l >= 0 for l >= 1), flag(g <= L on [-1, 1]: -g > 0 on [-1, c*] and
     *     L - g > 0 on [c*, 1], exact Sturm), S - g_0 (certified gap), D, flag(g_0 <= S), #i<j interacting pairs (c_ij > c*), #non-interacting pairs];
     * 2: Legendre coefficients f_0, ..., f_7 of L (exact: L is piecewise polynomial with rational break point c*);
     * 3: [S(octahedron), potential phi_oct(2/3, 2/3, 1/3), flag(phi_oct < S_oct: the octahedron violates the first-order (KKT) condition),
     *     left slope of L at c* (0), right slope 32 a b (a + b)^2, global Lipschitz constant 16 (a^2 + b^2)(a + b)^2, max over the support of
     *     |phi(x_i) - S| (KKT residual of the witness), min over 26 rational test directions of phi - S].
     */
    public static RationalMatrix globalBracket(Rational[] in) {
        if(in.length<4) throw MathFailure.invalid("Supply [a, b, N, (s, t, w, flip) x N, D, g_0..g_D]");
        Rational a=in[0],b=in[1]; if(!(b.signum()>0&&a.compareTo(b)>0)) throw MathFailure.invalid("Need 0 < b < a");
        int N=intOf(in[2]); if(N<1||in.length<3+4*N+1) throw MathFailure.invalid("Configuration length mismatch");
        List<Rational[]> P=new ArrayList<>(); Rational[] w=new Rational[N]; Rational ws=ZERO;
        for(int i=0;i<N;i++) { int o=3+4*i; P.add(stereo(in[o],in[o+1],in[o+3].signum()!=0)); w[i]=in[o+2]; if(w[i].signum()<=0) throw MathFailure.invalid("Weights must be positive"); ws=ws.add(w[i]); }
        if(!ws.equals(ONE)) throw MathFailure.invalid("Weights must sum to 1");
        int D=intOf(in[3+4*N]); if(in.length!=4+4*N+D+1) throw MathFailure.invalid("Witness length mismatch: expected D + 1 Legendre coefficients");
        Rational[] g=Arrays.copyOfRange(in,4+4*N,5+4*N+D);
        Rational cs=cStar(a,b); Rational S=ZERO; int inter=0,non=0;
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Rational c=dot(P.get(i),P.get(j)); S=S.add(w[i].multiply(w[j]).multiply(lagrangian(a,b,c))); if(i<j) { if(c.compareTo(cs)>0) inter++; else non++; } }
        Rational L1=lagrangian(a,b,ONE);
        List<Rational[]> leg=legendre(Math.max(D,7)); Rational[] lp=lagPoly(a,b);
        Rational[] fcoef=new Rational[8]; for(int l=0;l<8;l++) fcoef[l]=integrate(pmul(lp,leg.get(l)),cs,ONE).multiply(Rational.of(2*l+1,2));
        Rational[] r0={S,cs,L1,L1.divide(Rational.of(12)),fl(S.compareTo(L1.divide(Rational.of(12)))<0),fcoef[0],fl(S.compareTo(fcoef[0])<0),Rational.of(N)};
        boolean gpos=true; for(int l=1;l<=D;l++) gpos&=g[l].signum()>=0;
        Rational[] gp={ZERO}; for(int l=0;l<=D;l++) gp=padd(gp,leg.get(l),g[l]);
        Rational[] neg=padd(new Rational[]{ZERO},gp,ONE.negate()); boolean below=positiveOn(neg,ONE.negate(),cs)&&positiveOn(padd(lp,gp,ONE.negate()),cs,ONE);
        Rational[] r1={g[0],fl(gpos),fl(below),S.subtract(g[0]),Rational.of(D),fl(g[0].compareTo(S)<=0),Rational.of(inter),Rational.of(non)};
        // octahedron and KKT
        Rational[][] oct={{ONE,ZERO,ZERO},{ONE.negate(),ZERO,ZERO},{ZERO,ONE,ZERO},{ZERO,ONE.negate(),ZERO},{ZERO,ZERO,ONE},{ZERO,ZERO,ONE.negate()}};
        Rational so=ZERO; for(Rational[] x:oct) for(Rational[] y:oct) so=so.add(lagrangian(a,b,dot(x,y)).divide(Rational.of(36)));
        Rational[] tp={q(2,3),q(2,3),q(1,3)}; Rational phi=ZERO; for(Rational[] y:oct) phi=phi.add(lagrangian(a,b,dot(tp,y)).divide(Rational.of(6)));
        Rational ap=a.add(b); Rational right=Rational.of(32).multiply(a).multiply(b).multiply(ap).multiply(ap),lip=Rational.of(16).multiply(a.multiply(a).add(b.multiply(b))).multiply(ap).multiply(ap);
        Rational res=ZERO; for(int i=0;i<N;i++) { Rational ph=potential(a,b,P,w,P.get(i)); Rational d=abs(ph.subtract(S)); if(d.compareTo(res)>0) res=d; }
        Rational minPhi=null; for(Rational[] x:testDirections()) { Rational d=potential(a,b,P,w,x).subtract(S); if(minPhi==null||d.compareTo(minPhi)<0) minPhi=d; }
        Rational[] r3={so,phi,fl(phi.compareTo(so)<0),ZERO,right,lip,res,minPhi};
        return new RationalMatrix(new Rational[][]{r0,r1,fcoef,r3});
    }
    static Rational potential(Rational a,Rational b,List<Rational[]> P,Rational[] w,Rational[] x) { Rational s=ZERO; for(int j=0;j<P.size();j++) s=s.add(w[j].multiply(lagrangian(a,b,dot(x,P.get(j))))); return s; }
    /** 26 rational unit directions: +-e_i, (+-2, +-2, +-1)/3-type permutations restricted to 20 representatives. */
    static List<Rational[]> testDirections() { List<Rational[]> d=new ArrayList<>(); for(int k=0;k<3;k++) for(int s=-1;s<=1;s+=2) { Rational[] v={ZERO,ZERO,ZERO}; v[k]=Rational.of(s); d.add(v); }
        int[][] pat={{2,2,1},{2,1,2},{1,2,2}}; for(int[] p:pat) for(int sx=-1;sx<=1;sx+=2) for(int sy=-1;sy<=1;sy+=2) for(int sz=-1;sz<=1;sz+=2) { if(d.size()>=26) break; d.add(new Rational[]{q(sx*p[0],3),q(sy*p[1],3),q(sz*p[2],3)}); } return d; }

    // ================================================================================================ T1049: P6 two-tier action
    /**
     * T1049 (residual CFS-E; P6). Input [a, b, N, (u+_i (3), u-_i (3), w_i) x N]: rational unit vectors, positive weights summing to 1, 0 <= b <= a.
     * Builds the actual 128 x 128 local operators F_i on TT and every closed chain A_ij = F_i F_j; on each sector e_pm the chain obeys
     * A^2 - t A + a^2 b^2 = 0 (checked exactly), so the spectrum is known in closed form and the CFS Lagrangian on the full carrier is
     * L_TT = sum|lambda|^2 - (1/128)(sum|lambda|)^2 = L_+ + L_- + (s_+ - s_-)^2/128 with s = 32|t| (real pair) or 64 a b (complex pair). Rows:
     * 0: [S_TT, S_+, S_- (sector actions), coupling C = sum w_i w_j (s_+ - s_-)^2/128, flag(all chain quadratics hold on both sectors), flag(every
     *     F_i commutes with the left multiplications of TT), flag(tr F_i = 64 (a - b) for all i), N];
     * 1: [flag(b = 0), sum w_i w_j (c+_ij - c-_ij)^2, flag(b = 0 implies C = 2 a^4 sum w w (c+ - c-)^2), flag(Gram matrices of the two sectors equal:
     *     correlated configuration), flag(0 < b < a and every off-diagonal pair non-interacting in both sectors implies C = 0), 32 a^4/3 (b = 0 lower
     *     bound 2 x 16 a^4/3), flag(S_TT = 32 a^4/3), flag(S_TT >= S_+ + S_-)].
     */
    public static RationalMatrix twoTierAction(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [a, b, N, (u+ (3), u- (3), w) x N]");
        Rational a=in[0],b=in[1]; if(b.signum()<0||a.compareTo(b)<0||a.signum()<=0) throw MathFailure.invalid("Need 0 <= b <= a, a > 0");
        int N=intOf(in[2]); if(N<1||in.length!=3+7*N) throw MathFailure.invalid("Configuration length mismatch");
        List<Rational[]> up=new ArrayList<>(),um=new ArrayList<>(); Rational[] w=new Rational[N]; Rational ws=ZERO;
        for(int i=0;i<N;i++) { int o=3+7*i; Rational[] x=Arrays.copyOfRange(in,o,o+3),y=Arrays.copyOfRange(in,o+3,o+6); if(!dot(x,x).equals(ONE)||!dot(y,y).equals(ONE)) throw MathFailure.invalid("Polarisation directions must be rational unit vectors"); up.add(x); um.add(y); w[i]=in[o+6]; if(w[i].signum()<=0) throw MathFailure.invalid("Weights must be positive"); ws=ws.add(w[i]); }
        if(!ws.equals(ONE)) throw MathFailure.invalid("Weights must sum to 1");
        SparseAlgebra tt=SparseAlgebra.twoTier(); int n=128; Op id=Op.identity(n); Op z=Op.of(tt.rightMatrix(Echelon.unit(n,64)));
        Op ep=id.add(z).scale(q(1,2)),em=id.subtract(z).scale(q(1,2)); Op[] R=new Op[3]; for(int k=0;k<3;k++) R[k]=Op.of(tt.rightMatrix(Echelon.unit(n,16*(k+1)+1)));
        List<Op> lg=TwoTierGaugeLattice.leftGenerators(tt);
        List<Op> F=new ArrayList<>(); boolean comm=true,trace=true;
        for(int i=0;i<N;i++) { Op gp=new Op(n),gm=new Op(n); for(int k=0;k<3;k++) { gp=gp.add(R[k].scale(up.get(i)[k])); gm=gm.add(R[k].scale(um.get(i)[k])); }
            Op Pp=ep.multiply(id.subtract(gp)).scale(q(1,2)),Pp2=ep.multiply(id.add(gp)).scale(q(1,2)),Pm=em.multiply(id.subtract(gm)).scale(q(1,2)),Pm2=em.multiply(id.add(gm)).scale(q(1,2));
            Op f=Pp.add(Pm).scale(a).subtract(Pp2.add(Pm2).scale(b)); F.add(f); for(Op l:lg) comm&=f.commutesWith(l); trace&=f.trace().equals(Rational.of(64).multiply(a.subtract(b))); }
        Rational ab2=a.multiply(a).multiply(b).multiply(b),cs=b.signum()>0&&a.compareTo(b)>0?cStar(a,b):null;
        Rational S=ZERO,Sp=ZERO,Sm=ZERO,C=ZERO,dc=ZERO; boolean quad=true,sepOk=true,allSep=true;
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Op A=F.get(i).multiply(F.get(j)); Rational ww=w[i].multiply(w[j]); Rational[] Lk=new Rational[2],sk=new Rational[2]; Rational[] sq=new Rational[2];
            for(int s=0;s<2;s++) { Op e=s==0?ep:em; Op Ak=A.multiply(e); Rational t=Ak.trace().divide(Rational.of(32)); quad&=Ak.multiply(Ak).subtract(Ak.scale(t)).add(e.scale(ab2)).isZero();
                Rational disc=t.multiply(t).subtract(Rational.of(4).multiply(ab2)); if(disc.signum()>=0) { sk[s]=Rational.of(32).multiply(abs(t)); sq[s]=Rational.of(32).multiply(t.multiply(t).subtract(Rational.of(2).multiply(ab2))); } else { sk[s]=Rational.of(64).multiply(a).multiply(b); sq[s]=Rational.of(64).multiply(ab2); }
                Lk[s]=sq[s].subtract(sk[s].multiply(sk[s]).divide(Rational.of(64))); }
            Rational direct=sq[0].add(sq[1]).subtract(sk[0].add(sk[1]).pow(2).divide(Rational.of(128)));
            Rational cpl=sk[0].subtract(sk[1]).pow(2).divide(Rational.of(128)); if(!direct.equals(Lk[0].add(Lk[1]).add(cpl))) quad=false;
            S=S.add(ww.multiply(direct)); Sp=Sp.add(ww.multiply(Lk[0])); Sm=Sm.add(ww.multiply(Lk[1])); C=C.add(ww.multiply(cpl));
            Rational cp=dot(up.get(i),up.get(j)),cm=dot(um.get(i),um.get(j)); dc=dc.add(ww.multiply(cp.subtract(cm).pow(2)));
            if(i!=j&&cs!=null) { boolean sep=cp.compareTo(cs)<=0&&cm.compareTo(cs)<=0; allSep&=sep; } }
        boolean b0=b.signum()==0; boolean cFormula=!b0||C.equals(Rational.of(2).multiply(a.pow(4)).multiply(dc)); boolean gram=dc.signum()==0;
        if(cs!=null&&allSep) sepOk=C.signum()==0;
        Rational lb=Rational.of(32).multiply(a.pow(4)).divide(Rational.of(3));
        Rational[] r0={S,Sp,Sm,C,fl(quad),fl(comm),fl(trace),Rational.of(N)};
        Rational[] r1={fl(b0),dc,fl(cFormula),fl(gram),fl(sepOk),lb,fl(S.equals(lb)),fl(S.compareTo(Sp.add(Sm))>=0)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
