package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 47 (T1082-T1085, T1087, T1088; CFS-A/E/F; paths P3 and P6). Global structure of the CFS polarisation functional
 * S(mu) = int int L(x.y) dmu dmu of {@link CFSPolarisationMeasure} (L(c) = 16 max(0, t^2 - 4a^2b^2), t = ((a-b)^2 + (a+b)^2 c)/2).
 *
 * <p>Exact scaling theorem (T1082): t + 2ab = (a+b)^2 (1+c)/2 and t - 2ab = (a+b)^2 (c - gamma)/2 with gamma = c* = (-a^2+6ab-b^2)/(a+b)^2, so
 * L_{a,b}(c) = 4 (a+b)^4 K_gamma(c), K_gamma(c) = (1+c)(c-gamma)_+. The whole admissible family 0 < b < a is the one-parameter family of kernels
 * K_gamma, gamma in (-1, 1), min S_{a,b} = 4 (a+b)^4 m(gamma), and the Lipschitz constant 16 (a^2+b^2)(a+b)^2 = 4 (a+b)^4 (3 - gamma).</p>
 *
 * <p>T1083: the uniform measure is unstable whenever some Legendre coefficient f_l of K_gamma (l >= 1) is negative (second variation along
 * Y_l); the certificate returns the smallest such l. T1084: on S^2 x S^2 with the actual 128-dimensional chains, S_TT = S_+ + S_- + C with C >= 0
 * and S_+- = S_P3 of the marginals, hence min S_TT = 2 min S_P3 EXACTLY, attained iff both marginals are P3 minimisers and C = 0 (c+_ij = c-_ij on
 * every pair interacting in either sector). T1087/T1088: a measure with k support points has S >= L(1)/k (sum w_i^2 >= 1/k), so every minimiser
 * has at least ceil(L(1)/S_upper) support points: CFS selection never picks one polarisation.</p>
 */
public final class CFSGlobalClosure {
    private CFSGlobalClosure() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static void ab(Rational a,Rational b) { if(!(b.signum()>0&&a.compareTo(b)>0)) throw MathFailure.invalid("Need 0 < b < a"); }

    /**
     * T1082. Input [a, b]. Rows (8 columns):
     * 0: [gamma = c*, scale 4 (a+b)^4, flag(L = scale * (1+c)(c-gamma)_+ at 41 rational c in [-1, 1]), Lipschitz 16 (a^2+b^2)(a+b)^2, flag(Lip = scale (3 - gamma)),
     *     L(1) = scale * 2 (1 - gamma), uniform value f_0 = scale * (1 - gamma)^2 (gamma + 5)/12, flag(f_0 equals the exact Legendre f_0 of L)].
     */
    public static RationalMatrix scalingCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [a, b]"); Rational a=in[0],b=in[1]; ab(a,b);
        Rational g=CFSPolarisationMeasure.cStar(a,b),ap=a.add(b),sc=R(4).multiply(ap.pow(4));
        boolean ok=true; for(int k=-20;k<=20;k++) { Rational c=Rational.of(k,20); Rational K=c.compareTo(g)>0?ONE.add(c).multiply(c.subtract(g)):ZERO; ok&=CFSPolarisationMeasure.lagrangian(a,b,c).equals(sc.multiply(K)); }
        Rational lip=R(16).multiply(a.multiply(a).add(b.multiply(b))).multiply(ap.multiply(ap));
        Rational f0=sc.multiply(ONE.subtract(g).pow(2)).multiply(g.add(R(5))).divide(R(12));
        Rational f0e=CFSPolarisationMeasure.integrate(CFSPolarisationMeasure.lagPoly(a,b),g,ONE).divide(R(2));
        Rational[] r0={g,sc,fl(ok),lip,fl(lip.equals(sc.multiply(R(3).subtract(g)))),sc.multiply(R(2)).multiply(ONE.subtract(g)),f0,fl(f0.equals(f0e))};
        return new RationalMatrix(new Rational[][]{r0});
    }
    /** Legendre coefficient f_l = (2l+1)/2 int_gamma^1 (1+c)(c-gamma) P_l(c) dc of K_gamma. */
    static Rational kernelCoefficient(Rational g,int l,List<Rational[]> leg) { Rational[] K={g.negate(),ONE.subtract(g),ONE}; return CFSPolarisationMeasure.integrate(CFSPolarisationMeasure.pmul(K,leg.get(l)),g,ONE).multiply(Rational.of(2*l+1,2)); }
    /**
     * T1083. Input [gamma, lmax] with -1 < gamma < 1, lmax <= 80. Rows (8 columns):
     * 0: [gamma, smallest l in 1..lmax with f_l(gamma) < 0 (0 if none), that f_l, #negative coefficients up to lmax, f_1, f_2, flag(uniform measure is not a local
     *     minimiser: some f_l < 0), lmax].
     */
    public static RationalMatrix uniformInstability(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [gamma, lmax]"); Rational g=in[0]; int L=CFSPolarisationMeasure.intOf(in[1]);
        if(g.compareTo(ONE.negate())<=0||g.compareTo(ONE)>=0) throw MathFailure.invalid("Need -1 < gamma < 1"); if(L<2||L>80) throw MathFailure.invalid("lmax in 2..80");
        List<Rational[]> leg=CFSPolarisationMeasure.legendre(L); int first=0,neg=0; Rational fneg=ZERO;
        for(int l=1;l<=L;l++) { Rational f=kernelCoefficient(g,l,leg); if(f.signum()<0) { neg++; if(first==0) { first=l; fneg=f; } } }
        Rational[] r0={g,R(first),fneg,R(neg),kernelCoefficient(g,1,leg),kernelCoefficient(g,2,leg),fl(first>0),R(L)};
        return new RationalMatrix(new Rational[][]{r0});
    }
    /**
     * T1084 (P6). Input [a, b, g0, N, (u+ (3), u- (3), w) x N] (g0 a certified P3 lower bound for these (a, b)). Rows (8 columns):
     * 0: [S_TT (actual 128 x 128 chains), S_+, S_-, C, S_P3(mu+), S_P3(mu-), flag(S_+ = S_P3(mu+) and S_- = S_P3(mu-)), flag(S_TT = S_+ + S_- + C and C >= 0)];
     * 1: [2 g0 (certified lower bound for min S_TT), flag(S_TT >= 2 g0), #pairs interacting in some sector, #such pairs with c+ = c-, flag(C = 0),
     *     #connected components of the interaction graph (both sectors), flag(C = 0 with marginals related by different rotations on different components), N].
     */
    public static RationalMatrix p6Reduction(Rational[] in) {
        if(in.length<4) throw MathFailure.invalid("Supply [a, b, g0, N, (u+, u-, w) x N]"); Rational a=in[0],b=in[1],g0=in[2]; ab(a,b);
        Rational[] rest=new Rational[in.length-1]; rest[0]=a; rest[1]=b; System.arraycopy(in,3,rest,2,in.length-3);
        RationalMatrix tt=CFSPolarisationMeasure.twoTierAction(rest);
        int N=CFSPolarisationMeasure.intOf(in[3]); List<Rational[]> up=new ArrayList<>(),um=new ArrayList<>(); Rational[] w=new Rational[N];
        for(int i=0;i<N;i++) { int o=4+7*i; up.add(Arrays.copyOfRange(in,o,o+3)); um.add(Arrays.copyOfRange(in,o+3,o+6)); w[i]=in[o+6]; }
        Rational sp=ZERO,sm=ZERO; Rational cs=CFSPolarisationMeasure.cStar(a,b); int inter=0,locked=0; int[] comp=new int[N]; for(int i=0;i<N;i++) comp[i]=i;
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Rational cp=CFSPolarisationMeasure.dot(up.get(i),up.get(j)),cm=CFSPolarisationMeasure.dot(um.get(i),um.get(j));
            sp=sp.add(w[i].multiply(w[j]).multiply(CFSPolarisationMeasure.lagrangian(a,b,cp))); sm=sm.add(w[i].multiply(w[j]).multiply(CFSPolarisationMeasure.lagrangian(a,b,cm)));
            if(i<j&&(cp.compareTo(cs)>0||cm.compareTo(cs)>0)) { inter++; if(cp.equals(cm)) locked++; union(comp,i,j); } }
        Set<Integer> roots=new HashSet<>(); for(int i=0;i<N;i++) roots.add(find(comp,i));
        Rational S=tt.get(0,0),Sp=tt.get(0,1),Sm=tt.get(0,2),C=tt.get(0,3);
        boolean dec=S.equals(Sp.add(Sm).add(C))&&C.signum()>=0; boolean zeroC=C.signum()==0;
        // different rotations on different components: the + and - Gram matrices agree on interacting pairs but the marginal Gram matrices differ somewhere
        boolean diff=false; for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(!CFSPolarisationMeasure.dot(up.get(i),up.get(j)).equals(CFSPolarisationMeasure.dot(um.get(i),um.get(j)))) diff=true;
        Rational[] r0={S,Sp,Sm,C,sp,sm,fl(Sp.equals(sp)&&Sm.equals(sm)),fl(dec)};
        Rational[] r1={g0.multiply(R(2)),fl(S.compareTo(g0.multiply(R(2)))>=0),R(inter),R(locked),fl(zeroC),R(roots.size()),fl(zeroC&&diff),R(N)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static int find(int[] p,int i) { while(p[i]!=i) i=p[i]=p[p[i]]; return i; }
    static void union(int[] p,int i,int j) { p[find(p,i)]=find(p,j); }
    /**
     * T1087 / T1088. Input [a, b, S_upper] (S_upper an exact upper bound for min S_P3). Rows (8 columns):
     * 0: [L(1), S_upper, k_min = ceil(L(1)/S_upper) (minimum support size of every P3 minimiser), flag(k_min >= 2: no single polarisation is selected),
     *     P6: Dirac value 2 L(1) on S^2 x S^2, 2 S_upper, k_min for P6 (= ceil(2 L(1)/(2 S_upper))), flag(P6 minimisers also have >= 2 distinct polarisation pairs)].
     */
    public static RationalMatrix supportBound(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [a, b, S_upper]"); Rational a=in[0],b=in[1],su=in[2]; ab(a,b); if(su.signum()<=0) throw MathFailure.invalid("S_upper must be positive");
        Rational L1=CFSPolarisationMeasure.lagrangian(a,b,ONE); Rational q=L1.divide(su); java.math.BigInteger k=q.numerator().add(q.denominator()).subtract(java.math.BigInteger.ONE).divide(q.denominator());
        Rational[] r0={L1,su,Rational.of(k),fl(k.compareTo(java.math.BigInteger.ONE)>0),L1.multiply(R(2)),su.multiply(R(2)),Rational.of(k),fl(k.compareTo(java.math.BigInteger.ONE)>0)};
        return new RationalMatrix(new Rational[][]{r0});
    }
    /**
     * T1085 (CFS-F). Input [a, b, N, (x (3), x' (3), w) x N]: two N-point measures with equal weights on rational unit vectors. Rows (8 columns):
     * 0: [S(mu), S(mu'), |S - S'|, Lip, delta^2 = max_i |x_i - x'_i|^2, flag((S - S')^2 <= (2 Lip)^2 delta^2: the Lipschitz/weak-* stability estimate that
     *     gives Gamma-convergence of finite-support approximations), flag(S, S' >= 0), N].
     */
    public static RationalMatrix stabilityCertificate(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [a, b, N, (x, x', w) x N]"); Rational a=in[0],b=in[1]; ab(a,b); int N=CFSPolarisationMeasure.intOf(in[2]); if(N<1||in.length!=3+7*N) throw MathFailure.invalid("Configuration length mismatch");
        List<Rational[]> X=new ArrayList<>(),Y=new ArrayList<>(); Rational[] w=new Rational[N]; Rational ws=ZERO; Rational d2=ZERO;
        for(int i=0;i<N;i++) { int o=3+7*i; Rational[] x=Arrays.copyOfRange(in,o,o+3),y=Arrays.copyOfRange(in,o+3,o+6); if(!CFSPolarisationMeasure.dot(x,x).equals(ONE)||!CFSPolarisationMeasure.dot(y,y).equals(ONE)) throw MathFailure.invalid("Rational unit vectors required"); X.add(x); Y.add(y); w[i]=in[o+6]; if(w[i].signum()<=0) throw MathFailure.invalid("Weights must be positive"); ws=ws.add(w[i]);
            Rational dd=ZERO; for(int k=0;k<3;k++) dd=dd.add(x[k].subtract(y[k]).pow(2)); if(dd.compareTo(d2)>0) d2=dd; }
        if(!ws.equals(ONE)) throw MathFailure.invalid("Weights must sum to 1");
        Rational S=ZERO,S2=ZERO; for(int i=0;i<N;i++) for(int j=0;j<N;j++) { S=S.add(w[i].multiply(w[j]).multiply(CFSPolarisationMeasure.lagrangian(a,b,CFSPolarisationMeasure.dot(X.get(i),X.get(j))))); S2=S2.add(w[i].multiply(w[j]).multiply(CFSPolarisationMeasure.lagrangian(a,b,CFSPolarisationMeasure.dot(Y.get(i),Y.get(j))))); }
        Rational ap=a.add(b),lip=R(16).multiply(a.multiply(a).add(b.multiply(b))).multiply(ap.multiply(ap)); Rational diff=S.subtract(S2); if(diff.signum()<0) diff=diff.negate();
        Rational[] r0={S,S2,diff,lip,d2,fl(diff.pow(2).compareTo(R(4).multiply(lip.pow(2)).multiply(d2))<=0),fl(S.signum()>=0&&S2.signum()>=0),R(N)};
        return new RationalMatrix(new Rational[][]{r0});
    }
}
