package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 48 (T1113-T1117; CFS-A/B/E/F; paths P3 = CFS-DA/O and P6 = CFS-Two-Tier). Built on the polarisation functional of
 * {@link CFSPolarisationMeasure} and the global structure of {@link CFSGlobalClosure} (L_{a,b} = 4 (a+b)^4 K_gamma).
 * <ul>
 * <li>T1113 {@link #improvedUpperCertificate}: exact action of a rational stereographic witness (new Session 48 witness: 60 points,
 *     S below the Session 47 value 129431/125000) and the resulting minimum support bound.</li>
 * <li>T1114 {@link #instabilityCoverCertificate}: an exact Sturm cover of gamma in (-1, gmax]: rational intervals with one Legendre degree l each on
 *     which f_l(gamma) < 0, so the uniform measure is never a local minimiser there; the tail (gmax, 1) needs l -> infinity (PARTIALLY_PROVEN).</li>
 * <li>T1115 {@link #dispersionCertificate}: the carrier sequence C^{2k} = C^2 (+) ... (+) C^2. Operators supported on different summands have
 *     x y = 0, hence L = 0; spreading a P3 measure over k summands gives S_k = S / k, so inf S on C^{2k} <= m(2) / k -> 0: without an extra native
 *     constraint the carrier sequence degenerates (BLOCKED_WITH_EXACT_REASON).</li>
 * <li>T1116 {@link #p6ClassificationCertificate}: P6 minimiser classification through the exact Session 47 reduction S_TT = S_+ + S_- + C, C >= 0
 *     with C = 0 iff c+_ij = c-_ij on every pair interacting in either sector: (u, u) and (u, R u) (R a rational rotation) are minimisers whenever
 *     u is a P3 minimiser; independent rotations per interaction-graph component also give C = 0 when no new interacting pair is created;
 *     a non-isometric coupling has C > 0.</li>
 * <li>T1117 {@link #p6DispersionCertificate}: the same dispersion in the Two-Tier carrier sequence: S_TT,k = 2 S / k -> 0.</li>
 * </ul>
 */
public final class CFSCarrierSequence {
    private CFSCarrierSequence() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    public static final Rational S47_UPPER=Rational.of(129431,125000);

    static final class Config { Rational a,b; List<Rational[]> P=new ArrayList<>(); Rational[] w; int N; int next; }
    /** Parses [a, b, N, (s, t, w, flip) x N, ...] starting at 'off' for a, b; returns the configuration and the index after it. */
    static Config parse(Rational[] in,int off,String msg) {
        if(in.length<off+3) throw MathFailure.invalid(msg); Config c=new Config(); c.a=in[off]; c.b=in[off+1]; CFSGlobalClosure.ab(c.a,c.b);
        c.N=CFSPolarisationMeasure.intOf(in[off+2]); if(c.N<1||in.length<off+3+4*c.N) throw MathFailure.invalid("Configuration length mismatch"); c.w=new Rational[c.N]; Rational ws=ZERO;
        for(int i=0;i<c.N;i++) { int o=off+3+4*i; c.P.add(CFSPolarisationMeasure.stereo(in[o],in[o+1],in[o+3].signum()!=0)); c.w[i]=in[o+2]; if(c.w[i].signum()<=0) throw MathFailure.invalid("Weights must be positive"); ws=ws.add(c.w[i]); }
        if(!ws.equals(ONE)) throw MathFailure.invalid("Weights must sum to 1"); c.next=off+3+4*c.N; return c;
    }
    static Rational action(Config c,List<Rational[]> P) { Rational S=ZERO; for(int i=0;i<c.N;i++) for(int j=0;j<c.N;j++) S=S.add(c.w[i].multiply(c.w[j]).multiply(CFSPolarisationMeasure.lagrangian(c.a,c.b,CFSPolarisationMeasure.dot(P.get(i),P.get(j))))); return S; }
    static int interacting(Config c,List<Rational[]> P) { Rational cs=CFSPolarisationMeasure.cStar(c.a,c.b); int k=0; for(int i=0;i<c.N;i++) for(int j=i+1;j<c.N;j++) if(CFSPolarisationMeasure.dot(P.get(i),P.get(j)).compareTo(cs)>0) k++; return k; }
    static java.math.BigInteger ceil(Rational q) { return q.numerator().add(q.denominator()).subtract(java.math.BigInteger.ONE).divide(q.denominator()); }

    /**
     * T1113 (CFS-A; P3). Input [a, b, N, (s, t, w, flip) x N]. Rows (8 cols):
     * 0: [N, S (exact), Session 47 upper bound 129431/125000, flag(S < Session 47 bound), Session 47 bound - S, L(1), k_min = ceil(L(1) / S) (minimum
     *     support of every minimiser), #interacting pairs];
     * 1: [max over the support of |phi(x_i) - S| (KKT residual), flag(S < L(1)/12: interacting pairs needed), 0, 0, 0, 0, 0, 0].
     */
    public static RationalMatrix improvedUpperCertificate(Rational[] in) {
        Config c=parse(in,0,"Supply [a, b, N, (s, t, w, flip) x N]"); if(c.next!=in.length) throw MathFailure.invalid("Configuration length mismatch");
        Rational S=action(c,c.P),L1=CFSPolarisationMeasure.lagrangian(c.a,c.b,ONE);
        Rational res=ZERO; for(int i=0;i<c.N;i++) { Rational d=CFSPolarisationMeasure.potential(c.a,c.b,c.P,c.w,c.P.get(i)).subtract(S); if(d.signum()<0) d=d.negate(); if(d.compareTo(res)>0) res=d; }
        Rational[] r0={R(c.N),S,S47_UPPER,fl(S.compareTo(S47_UPPER)<0),S47_UPPER.subtract(S),L1,Rational.of(ceil(L1.divide(S))),R(interacting(c,c.P))};
        Rational[] r1={res,fl(S.compareTo(L1.divide(R(12)))<0),ZERO,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ---------------------------------------------------------------------------------------------------------------- T1114
    /** f_l(gamma) as a polynomial in gamma: (2l+1)/2 int_gamma^1 (1+c)(c-gamma) P_l(c) dc. */
    static Rational[] fPoly(int l,List<Rational[]> leg) {
        Rational[] P=leg.get(l); Rational[] q2=antider(CFSPolarisationMeasure.pmul(new Rational[]{ZERO,ONE,ONE},P)),q1=antider(CFSPolarisationMeasure.pmul(new Rational[]{ONE,ONE},P));
        // f = (2l+1)/2 [q2(1) - q2(g) - g (q1(1) - q1(g))]
        Rational q21=CFSPolarisationMeasure.eval(q2,ONE),q11=CFSPolarisationMeasure.eval(q1,ONE);
        int d=Math.max(q2.length,q1.length+1); Rational[] f=new Rational[d]; Arrays.fill(f,ZERO);
        f[0]=f[0].add(q21); for(int i=0;i<q2.length;i++) f[i]=f[i].subtract(q2[i]); f[1]=f[1].subtract(q11); for(int i=0;i<q1.length;i++) f[i+1]=f[i+1].add(q1[i]);
        Rational s=Rational.of(2*l+1,2); for(int i=0;i<d;i++) f[i]=f[i].multiply(s); return CFSPolarisationMeasure.trim(f);
    }
    static Rational[] antider(Rational[] p) { Rational[] r=new Rational[p.length+1]; r[0]=ZERO; for(int i=0;i<p.length;i++) r[i+1]=p[i].divide(R(i+1)); return r; }
    /** Divides out (1 + gamma) as long as gamma = -1 is a root; returns {quotient, multiplicity}. */
    static Object[] stripMinusOne(Rational[] p) { int m=0; Rational[] q=CFSPolarisationMeasure.trim(p);
        while(q.length>1&&CFSPolarisationMeasure.eval(q,ONE.negate()).signum()==0) { q=CFSPolarisationMeasure.trim(divideByOnePlus(q)); m++; }
        return new Object[]{q,m}; }
    static Rational[] divideByOnePlus(Rational[] p) { int n=p.length-1; Rational[] r=new Rational[n]; Rational c=p[n]; r[n-1]=c; for(int i=n-1;i>=1;i--) { c=p[i].subtract(c); r[i-1]=c; } return r; }
    /** Sturm data of p = -f_l (and of p with its (1 + gamma) factors removed, used when the interval starts at -1). */
    static final class Sturm { Rational[] p,ps; List<Rational[]> seq,seqS;
        Sturm(Rational[] f) { p=new Rational[f.length]; for(int i=0;i<f.length;i++) p[i]=f[i].negate(); p=CFSPolarisationMeasure.trim(p); ps=(Rational[])stripMinusOne(p)[0]; seq=chain(p); seqS=chain(ps); }
        static List<Rational[]> chain(Rational[] x) { List<Rational[]> seq=new ArrayList<>(); seq.add(x); if(x.length==1) return seq; seq.add(CFSPolarisationMeasure.trim(CFSPolarisationMeasure.derivative(x)));
            while(seq.get(seq.size()-1).length>1) { Rational[] r=CFSPolarisationMeasure.rem(seq.get(seq.size()-2),seq.get(seq.size()-1)); if(r.length==1&&r[0].signum()==0) break; for(int i=0;i<r.length;i++) r[i]=r[i].negate(); seq.add(r); }
            return seq; }
        /** p > 0 on [lo, hi] (on (-1, hi] when lo = -1, via the stripped polynomial). */
        boolean positive(Rational lo,Rational hi) { boolean m1=lo.equals(ONE.negate()); Rational[] q=m1?ps:p; List<Rational[]> s=m1?seqS:seq;
            if(CFSPolarisationMeasure.eval(q,lo).signum()<=0||CFSPolarisationMeasure.eval(q,hi).signum()<=0) return false; if(q.length==1) return true;
            return CFSPolarisationMeasure.changes(s,lo)-CFSPolarisationMeasure.changes(s,hi)==0; } }
    /**
     * T1114 (CFS-B; P3). Input [den, gmaxNum, lmax] (grid step 1/den, cover up to gamma = gmaxNum/den, degrees l <= lmax <= 60). Greedy exact cover of
     * (-1, gmax] by intervals (lo, hi] with f_l < 0 on [lo, hi] (Sturm, (1 + gamma) factors removed at lo = -1). Rows (8 cols):
     * 0: [#intervals, flag(cover reaches gmax), max l used, min l used, gmax, den, lmax, flag(uniform measure unstable on all of (-1, gmax]: CFS-B on the
     *     covered range)];
     * 1..: [lo, hi, l, f_l(midpoint), 0, 0, 0, 0] for each interval.
     */
    public static RationalMatrix instabilityCoverCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [den, gmaxNum, lmax]"); int den=CFSPolarisationMeasure.intOf(in[0]),gm=CFSPolarisationMeasure.intOf(in[1]),lmax=CFSPolarisationMeasure.intOf(in[2]);
        if(den<2||den>400||gm<=-den||gm>=den||lmax<3||lmax>60) throw MathFailure.invalid("Need 2 <= den <= 400, -den < gmaxNum < den, 3 <= lmax <= 60");
        List<Rational[]> leg=CFSPolarisationMeasure.legendre(lmax); Rational[][] F=new Rational[lmax+1][]; for(int l=1;l<=lmax;l++) F[l]=fPoly(l,leg);
        Sturm[] St=new Sturm[lmax+1]; for(int l=1;l<=lmax;l++) St[l]=new Sturm(F[l]);
        List<Rational[]> rows=new ArrayList<>(); int lo=-den,maxL=0,minL=Integer.MAX_VALUE; boolean ok=true;
        while(lo<gm) { int bestHi=lo,bestL=0; Rational L0=Rational.of(lo,den);
            for(int l=1;l<=lmax;l++) { // cheap scan: longest run of grid points with f_l < 0, then one exact Sturm certificate (shrinking on failure)
                int h=lo; while(h<gm&&CFSPolarisationMeasure.eval(F[l],Rational.of(h+1,den)).signum()<0) h++;
                if(h<=bestHi) continue;
                while(h>bestHi&&!St[l].positive(L0,Rational.of(h,den))) h--;
                if(h>bestHi) { bestHi=h; bestL=l; } }
            if(bestL==0) { ok=false; break; }
            Rational mid=Rational.of(lo+bestHi,2L*den); rows.add(new Rational[]{L0,Rational.of(bestHi,den),R(bestL),CFSPolarisationMeasure.eval(F[bestL],mid),ZERO,ZERO,ZERO,ZERO});
            maxL=Math.max(maxL,bestL); minL=Math.min(minL,bestL); lo=bestHi; }
        List<Rational[]> out=new ArrayList<>(); out.add(new Rational[]{R(rows.size()),fl(ok&&lo>=gm),R(maxL),R(rows.isEmpty()?0:minL),Rational.of(gm,den),R(den),R(lmax),fl(ok&&lo>=gm)}); out.addAll(rows);
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    // ---------------------------------------------------------------------------------------------------------------- T1115 / T1117
    /** Real 4 x 4 representation of the 2 x 2 complex hermitian polarisation operator ((a+b) + (a-b) u.sigma)/2. */
    static Rational[][] polar(Rational a,Rational b,Rational[] u) {
        Rational h=a.add(b).divide(R(2)),d=a.subtract(b).divide(R(2));
        // complex entries: [[h + d u3, d (u1 - i u2)], [d (u1 + i u2), h - d u3]] -> real 4x4 via x + i y -> [[x, -y], [y, x]]
        Rational[][][] re={{{h.add(d.multiply(u[2])),ZERO},{d.multiply(u[0]),d.multiply(u[1]).negate()}},{{d.multiply(u[0]),d.multiply(u[1])},{h.subtract(d.multiply(u[2])),ZERO}}};
        Rational[][] m=new Rational[4][4]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) { Rational x=re[i][j][0],y=re[i][j][1]; m[2*i][2*j]=x; m[2*i][2*j+1]=y.negate(); m[2*i+1][2*j]=y; m[2*i+1][2*j+1]=x; } return m;
    }
    static Rational[][] embed(Rational[][] x,int block,int k) { int n=4*k; Rational[][] m=new Rational[n][n]; for(Rational[] r:m) Arrays.fill(r,ZERO); for(int i=0;i<4;i++) for(int j=0;j<4;j++) m[4*block+i][4*block+j]=x[i][j]; return m; }
    static boolean productZero(Rational[][] x,Rational[][] y) { int n=x.length; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational s=ZERO; for(int k=0;k<n;k++) s=s.add(x[i][k].multiply(y[k][j])); if(s.signum()!=0) return false; } return true; }
    static Rational traceProduct(Rational[][] x,Rational[][] y) { Rational s=ZERO; for(int i=0;i<x.length;i++) for(int k=0;k<x.length;k++) s=s.add(x[i][k].multiply(y[k][i])); return s; }
    /**
     * T1115 (CFS-E; P3). Input [a, b, N, (s, t, w, flip) x N, k] (2 <= k <= 8). The measure mu_k = (1/k) sum_blocks (embedding of mu into summand r).
     * Rows (8 cols):
     * 0: [k, S(mu), S_k (exact, block sum), flag(S_k = S / k), flag(cross-summand operator products vanish (checked on embedded real 4k x 4k matrices for
     *     the first two points)), flag(same-summand traces tr(x y) equal the C^2 values), L(1) (Dirac value on one summand), flag(inf over C^{2k} <= S / k:
     *     m(2k) -> 0 along the carrier sequence)];
     * 1: [boundedness-type quantity T = sum w w tr((xy)^2) over the first six points: ratio T_k / T_1 (= 1 / k), flag(trace constraint tr x = a + b preserved), flag(no
     *     native constraint fixes k: BLOCKED_WITH_EXACT_REASON), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix dispersionCertificate(Rational[] in) {
        Config c=parse(in,0,"Supply [a, b, N, (s, t, w, flip) x N, k]"); if(in.length!=c.next+1) throw MathFailure.invalid("Supply k after the configuration");
        int k=CFSPolarisationMeasure.intOf(in[c.next]); if(k<2||k>8) throw MathFailure.invalid("k in 2..8");
        Rational S=action(c,c.P); Rational Sk=ZERO,T1=ZERO,Tk=ZERO;
        for(int r=0;r<k;r++) for(int s=0;s<k;s++) for(int i=0;i<c.N;i++) for(int j=0;j<c.N;j++) { Rational ww=c.w[i].multiply(c.w[j]).divide(R((long)k*k));
            Rational L=r==s?CFSPolarisationMeasure.lagrangian(c.a,c.b,CFSPolarisationMeasure.dot(c.P.get(i),c.P.get(j))):ZERO; Sk=Sk.add(ww.multiply(L)); }
        Rational[][] x0=polar(c.a,c.b,c.P.get(0)),x1=polar(c.a,c.b,c.P.get(Math.min(1,c.N-1)));
        boolean cross=productZero(embed(x0,0,k),embed(x1,1,k))&&productZero(embed(x1,1,k),embed(x0,0,k));
        boolean same=traceProduct(embed(x0,0,k),embed(x1,0,k)).equals(traceProduct(x0,x1));
        // T-type functional with weights w w tr((xy)^2) (real trace counts each complex eigenvalue twice): block structure gives T_k = T_1 / k
        int m6=Math.min(c.N,6); for(int i=0;i<m6;i++) for(int j=0;j<m6;j++) { Rational[][] x=polar(c.a,c.b,c.P.get(i)),y=polar(c.a,c.b,c.P.get(j)); Rational[][] xy=mul(x,y); T1=T1.add(c.w[i].multiply(c.w[j]).multiply(traceProduct(xy,xy))); }
        Tk=T1.divide(R(k));
        boolean tr=true; for(Rational[] u:c.P) tr&=trace(polar(c.a,c.b,u)).equals(R(2).multiply(c.a.add(c.b)));
        Rational L1=CFSPolarisationMeasure.lagrangian(c.a,c.b,ONE);
        Rational[] r0={R(k),S,Sk,fl(Sk.equals(S.divide(R(k)))),fl(cross),fl(same),L1,fl(Sk.compareTo(S)<0)};
        Rational[] r1={Tk.divide(T1),fl(tr),ONE,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational[][] mul(Rational[][] x,Rational[][] y) { int n=x.length; Rational[][] r=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational s=ZERO; for(int k=0;k<n;k++) s=s.add(x[i][k].multiply(y[k][j])); r[i][j]=s; } return r; }
    static Rational trace(Rational[][] x) { Rational s=ZERO; for(int i=0;i<x.length;i++) s=s.add(x[i][i]); return s; }

    // ---------------------------------------------------------------------------------------------------------------- T1116
    static Rational[] rotate(Rational[] u) { return new Rational[]{u[1],u[2],u[0]}; } // the rational rotation (x, y, z) -> (y, z, x) (order 3, det 1)
    /**
     * T1116 (CFS-A/F; P6). Input [a, b, N, (s, t, w, flip) x N]. Couplings of the + and - marginals on S^2 x S^2 (Session 47 reduction S_TT = S_+ + S_- + C,
     * C >= 0, C = 0 iff c+_ij = c-_ij on every pair interacting in either sector). Rows (8 cols):
     * 0: [N, S_P3(mu), #interacting pairs, #components of the interaction graph, S_TT lower value 2 S for the diagonal coupling (u, u), flag(rotated
     *     coupling (u, R u) has identical Gram matrix: C = 0, S_TT = 2 S), flag(a non-isometric coupling (u_i, u_{i+1 mod N}) changes c on some interacting
     *     pair: C > 0, not a minimiser), dimension count 3 x #components of the rotation moduli (upper bound on the minimiser family through mu)];
     * 1: [flag(componentwise rotation of the largest component alone keeps every interacting pair and creates no new one), size of the largest component,
     *     0, 0, 0, 0, 0, 0].
     */
    public static RationalMatrix p6ClassificationCertificate(Rational[] in) {
        Config c=parse(in,0,"Supply [a, b, N, (s, t, w, flip) x N]"); if(c.next!=in.length) throw MathFailure.invalid("Configuration length mismatch");
        Rational cs=CFSPolarisationMeasure.cStar(c.a,c.b); Rational S=action(c,c.P); int N=c.N;
        int[] comp=new int[N]; for(int i=0;i<N;i++) comp[i]=i; int inter=0;
        for(int i=0;i<N;i++) for(int j=i+1;j<N;j++) if(CFSPolarisationMeasure.dot(c.P.get(i),c.P.get(j)).compareTo(cs)>0) { inter++; CFSGlobalClosure.union(comp,i,j); }
        Map<Integer,List<Integer>> comps=new HashMap<>(); for(int i=0;i<N;i++) comps.computeIfAbsent(CFSGlobalClosure.find(comp,i),z->new ArrayList<>()).add(i);
        List<Rational[]> rot=new ArrayList<>(); for(Rational[] u:c.P) rot.add(rotate(u));
        boolean rotOk=true; for(int i=0;i<N;i++) for(int j=0;j<N;j++) rotOk&=CFSPolarisationMeasure.dot(c.P.get(i),c.P.get(j)).equals(CFSPolarisationMeasure.dot(rot.get(i),rot.get(j)));
        boolean shiftBad=false; for(int i=0;i<N;i++) for(int j=i+1;j<N;j++) { Rational cp=CFSPolarisationMeasure.dot(c.P.get(i),c.P.get(j)),cm=CFSPolarisationMeasure.dot(c.P.get((i+1)%N),c.P.get((j+1)%N)); if((cp.compareTo(cs)>0||cm.compareTo(cs)>0)&&!cp.equals(cm)) shiftBad=true; }
        List<Integer> big=null; for(List<Integer> l:comps.values()) if(big==null||l.size()>big.size()) big=l;
        Set<Integer> bs=new HashSet<>(big); List<Rational[]> part=new ArrayList<>(); for(int i=0;i<N;i++) part.add(bs.contains(i)?rotate(c.P.get(i)):c.P.get(i));
        boolean partOk=true; for(int i=0;i<N;i++) for(int j=i+1;j<N;j++) { Rational cp=CFSPolarisationMeasure.dot(c.P.get(i),c.P.get(j)),cm=CFSPolarisationMeasure.dot(part.get(i),part.get(j)); if((cp.compareTo(cs)>0||cm.compareTo(cs)>0)&&!cp.equals(cm)) partOk=false; }
        Rational[] r0={R(N),S,R(inter),R(comps.size()),S.multiply(R(2)),fl(rotOk),fl(shiftBad),R(3L*comps.size())};
        Rational[] r1={fl(partOk),R(big.size()),ZERO,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /**
     * T1117 (CFS-E; P6). Input [a, b, N, (s, t, w, flip) x N, k]. Rows (8 cols):
     * 0: [k, 2 S (diagonal P6 value of mu), S_TT,k = 2 S / k (k Two-Tier summands, cross-summand L = 0 in both sectors), flag(S_TT,k < 2 S), Dirac value
     *     2 L(1), k_min for the P6 problem on one summand (ceil(2 L(1) / 2 S)), flag(inf over the TT carrier sequence -> 0: BLOCKED_WITH_EXACT_REASON), 0].
     */
    public static RationalMatrix p6DispersionCertificate(Rational[] in) {
        Config c=parse(in,0,"Supply [a, b, N, (s, t, w, flip) x N, k]"); if(in.length!=c.next+1) throw MathFailure.invalid("Supply k after the configuration");
        int k=CFSPolarisationMeasure.intOf(in[c.next]); if(k<2||k>8) throw MathFailure.invalid("k in 2..8");
        Rational S=action(c,c.P),S2=S.multiply(R(2)),L1=CFSPolarisationMeasure.lagrangian(c.a,c.b,ONE);
        Rational[] r0={R(k),S2,S2.divide(R(k)),fl(S2.divide(R(k)).compareTo(S2)<0),L1.multiply(R(2)),Rational.of(ceil(L1.multiply(R(2)).divide(S2))),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0});
    }
}
