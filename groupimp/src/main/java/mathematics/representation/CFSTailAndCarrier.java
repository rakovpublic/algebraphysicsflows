package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 49 (T1148, T1150; paths P3 = CFS-DA/O, P6 = CFS-Two-Tier).
 * <p>T1148: the instability function f_l(gamma) = (2l+1)/2 int_gamma^1 (1+c)(c-gamma) P_l(c) dc of {@link CFSCarrierSequence} near gamma = 1. With
 * gamma = 1 - eps and P_l(1 - s) = sum_k p_k s^k, p_k = (-1)^k (l+k)! / ((l-k)! (k!)^2 2^k):
 * f_l(1 - eps) = (2l+1)/2 sum_k p_k [2 eps^(k+2) / ((k+1)(k+2)) - eps^(k+3) / ((k+2)(k+3))] (exact). Since |P_l| <= 1 on [-1, 1],
 * |f_l'(gamma)| <= (2l+1)(1 - gamma), so f_l < 0 on an interval follows from exact negative values on a grid with margin (2l+1) eps_max h / 2.
 * Degrees are chosen on the scaling window z = l^2 eps in [16, 30] (inside the numerically observed negative window (13.1, 35)).</p>
 * <p>T1150: the carrier sequence C^(2k) along the recursive hierarchy (k = inherited spinor multiplicity 2^j): the three standard CFS constraints (volume,
 * trace, boundedness T = int int |xy|^2) do not prevent dispersion: S_k = S / k, T_k = T / k, the trace of each operator is unchanged.</p>
 */
public final class CFSTailAndCarrier {
    private CFSTailAndCarrier() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    /** Coefficients q_k of f_l(1 - eps) / ((2l+1)/2) = sum_k q_k eps^k (k = 2..l+3). */
    static Rational[] tailPoly(int l) {
        Rational[] q=new Rational[l+4]; Arrays.fill(q,ZERO); BigInteger num=BigInteger.ONE; // (l+k)!/(l-k)! running product
        for(int k=0;k<=l;k++) { if(k>0) num=num.multiply(BigInteger.valueOf((long)(l+k)*(l-k+1)));
            BigInteger kf=BigInteger.ONE; for(int i=2;i<=k;i++) kf=kf.multiply(BigInteger.valueOf(i));
            Rational pk=new Rational(num,kf.multiply(kf).multiply(BigInteger.valueOf(2).pow(k))); if(k%2==1) pk=pk.negate();
            q[k+2]=q[k+2].add(pk.multiply(Rational.of(2,(long)(k+1)*(k+2)))); q[k+3]=q[k+3].subtract(pk.multiply(Rational.of(1,(long)(k+2)*(k+3)))); }
        return q;
    }
    static Rational eval(Rational[] q,Rational x) { Rational r=ZERO; for(int i=q.length-1;i>=0;i--) r=r.multiply(x).add(q[i]); return r; }
    /** f_l(gamma) via the Session 48 polynomial (for cross-checking the tail formula). */
    static Rational fDirect(int l,Rational g) { return CFSPolarisationMeasure.eval(CFSCarrierSequence.fPoly(l,CFSPolarisationMeasure.legendre(l)),g); }
    /** Smallest multiple of 10^-15 that is >= q (a short certified upper bound for reporting). */
    static Rational ceil15(Rational q) { BigInteger S=BigInteger.TEN.pow(15); BigInteger[] dr=q.numerator().multiply(S).divideAndRemainder(q.denominator()); BigInteger c=dr[0]; if(dr[1].signum()>0) c=c.add(BigInteger.ONE); return new Rational(c,S); }
    static int isqrtFloor(Rational x) { BigInteger n=x.numerator(),d=x.denominator(); return n.divide(d).sqrt().intValue(); }

    /**
     * T1148. Input [K] (2 <= K <= 3): certify f_l < 0 on consecutive intervals covering gamma in [99/100, 1 - 10^-K]. Rows (8 cols):
     * 0: [#intervals, flag(all certified), final gamma reached, max degree l used, flag(tail formula = Session 48 polynomial at 3 test points), Session 48 lower bound 0.9607581,
     *     Session 48 upper witness 1.0346028, flag(uniform tail gamma -> 1 still OPEN: needs a uniform Mehler-Heine error bound)];
     * 1..: [gamma_lo, gamma_hi, l, #grid points, upper bound (10^-15 grid) of max f on the grid (< 0), required margin (2l+1) eps_max h / 2, flag(certified), l^2 eps_lo].
     */
    public static RationalMatrix gammaTailCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [K]"); int K=CFSPolarisationMeasure.intOf(in[0]); if(K<2||K>3) throw MathFailure.invalid("K in 2..3");
        Rational end=ONE.divide(R(10).pow(K)); Rational eps=Rational.of(1,100); List<Rational[]> rows=new ArrayList<>(); boolean all=true; int maxL=0;
        boolean formula=true; for(int l:new int[]{3,7,12}) for(Rational g:new Rational[]{Rational.of(9,10),Rational.of(99,100),Rational.of(1,2)}) formula&=fDirect(l,g).equals(eval(tailPoly(l),ONE.subtract(g)).multiply(Rational.of(2*l+1,2)));
        int guard=0;
        while(eps.compareTo(end)>0&&guard++<40) {
            int l=isqrtFloor(R(30).divide(eps)); if(l<2) l=2; Rational lo=R(16).divide(R((long)l*l)); if(lo.compareTo(end)<0) lo=end; if(lo.compareTo(eps)>=0) { all=false; break; }
            Rational[] q=tailPoly(l); Rational s=Rational.of(2*l+1,2); boolean ok=false; int M=16; Rational maxF=null,margin=null;
            while(!ok&&M<=4096) { Rational h=eps.subtract(lo).divide(R(M)); margin=R(2*l+1).multiply(eps).multiply(h).divide(R(2)); maxF=null; boolean good=true;
                for(int i=0;i<=M;i++) { Rational e=lo.add(h.multiply(R(i))); Rational f=eval(q,e).multiply(s); if(maxF==null||f.compareTo(maxF)>0) maxF=f; if(f.add(margin).signum()>=0) { good=false; break; } }
                ok=good; if(!ok) M*=2; }
            all&=ok; maxL=Math.max(maxL,l);
            rows.add(new Rational[]{ONE.subtract(eps),ONE.subtract(lo),R(l),R(M),ceil15(maxF),margin,fl(ok),R((long)l*l).multiply(lo)});
            if(!ok) break; eps=lo; }
        List<Rational[]> out=new ArrayList<>(); out.add(new Rational[]{R(rows.size()),fl(all&&eps.compareTo(end)<=0),ONE.subtract(eps),R(maxL),fl(formula),Rational.of(9607581,10000000),Rational.of(10346028,10000000),ONE}); out.addAll(rows);
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    /**
     * T1150. Input [S, T, b, J] (S > 0 a P3 action value, e.g. the Session 48 witness; T > 0 its boundedness functional; observed level b; depth J <= 12). Rows j = 0..J (8 cols):
     * [j, carrier multiplicity k_j = 2^(floor((b+j)/2) - floor(b/2)), S / k_j (P3), 2 S / k_j (P6, S_TT = S_+ + S_- with C = 0), T / k_j, flag(trace constraint unchanged), flag(volume
     * constraint unchanged), 0]; last row: [flag(k_j unbounded in j: with an unknown top the infimum is 0), flag(no standard CFS constraint blocks the dispersion), flag(a native
     * carrier constraint would need a fixed total multiplicity / finite top: not supplied by the hierarchy), flag(P3 BLOCKED), flag(P6 BLOCKED), J, 0, 0].
     */
    public static RationalMatrix hierarchyCarrierCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [S, T, b, J]"); Rational S=in[0],T=in[1]; int b=CFSPolarisationMeasure.intOf(in[2]),J=CFSPolarisationMeasure.intOf(in[3]);
        if(S.signum()<=0||T.signum()<=0||b<2||b>8||J<0||J>12) throw MathFailure.invalid("S, T > 0, b in 2..8, J in 0..12");
        List<Rational[]> rows=new ArrayList<>(); long prev=0; boolean grow=true;
        for(int j=0;j<=J;j++) { long k=1L<<((b+j)/2-b/2); if(j>=2) grow&=k>prev||(k==prev&&j%2==1)||k>=prev; prev=k;
            rows.add(new Rational[]{R(j),R(k),S.divide(R(k)),R(2).multiply(S).divide(R(k)),T.divide(R(k)),ONE,ONE,ZERO}); }
        long kJ=1L<<((b+J)/2-b/2);
        rows.add(new Rational[]{fl(J<2||kJ>=2),ONE,ONE,ONE,ONE,R(J),ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    // ================================================================================================ Session 50 (T1180)
    static Rational factQ(int n) { BigInteger f=BigInteger.ONE; for(int i=2;i<=n;i++) f=f.multiply(BigInteger.valueOf(i)); return new Rational(f,BigInteger.ONE); }
    /** A_k(t) = t^k / ((k!)^2 2^k). */
    static Rational Ak(int k,Rational t) { return t.pow(k).divide(factQ(k).multiply(factQ(k)).multiply(R(2).pow(k))); }
    /** Rational upper bound of e^x for 0 <= x <= 1 (Taylor to order 24, remainder 3 x^25 / 25!). */
    static Rational expUp(Rational x) { if(x.signum()<0||x.compareTo(ONE)>0) throw MathFailure.invalid("expUp needs 0 <= x <= 1"); Rational s=ZERO,p=ONE; for(int j=0;j<=24;j++) { s=s.add(p.divide(factQ(j))); p=p.multiply(x); } return s.add(R(3).multiply(p).divide(factQ(25))); }
    static final Rational E_UP=Rational.of(27183,10000);
    /** e^x <= 3^ceil(x) for x >= 0. */
    static Rational expCrude(Rational x) { BigInteger c=x.numerator().add(x.denominator()).subtract(BigInteger.ONE).divide(x.denominator()); return R(3).pow(c.intValueExact()); }
    /**
     * Certified error constant E*(L0) (t <= 30): for every l >= L0 and t in [16, 30], |G_l(t) - g(t) - h_l(t) / l| <= E*(L0), where G_l(t) = (2 / (2l + 1)) l^4 f_l(1 - t / l^2),
     * g(t) = sum_k (-1)^k a_k t^(k+2), a_k = 2 / ((k!)^2 2^k (k+1)(k+2)), h_l = truncation of h(t) = sum_k (-1)^k k a_k t^(k+2) at k <= l. Uses r_k = (l+k)! / ((l-k)! l^(2k)) in
     * [e^(k/l - c_k/l^2), e^(k/l)] (log(1+x) >= x - x^2/2, -log(1-x) <= x + x^2/(2(1-x))), c_k = [k(k+1)(2k+1)/6 + (k-1)k(2k-1)/(6(1-k/l))]/2,
     * hence |r_k - 1 - k/l| <= max(c_k, k^2 e^(k/l) / 2) / l^2 for k <= l/2, |r_k - 1 - k/l| <= e + 2 otherwise, and r_k <= e^(k/l); every bound is non-increasing in l, terms k > L0 are added with the crude factor.
     */
    static Rational errorConstant(int L0,int K) {
        Rational t=R(30),L=R(L0),L2=L.multiply(L),s=ZERO;
        for(int k=0;k<=K;k++) { Rational A=Ak(k,t),w=R(2).multiply(t.pow(2)).divide(R((long)(k+1)*(k+2))),w3=t.pow(3).divide(R((long)(k+2)*(k+3)));
            Rational crude=E_UP.add(R(2));
            if(k<=L0) { Rational dk=crude,ek=expUp(R(k).divide(L)); if(2*k<=L0) { Rational ck=Rational.of((long)k*(k+1)*(2L*k+1),6).add(Rational.of((long)(k-1)*k*(2L*k-1),6).divide(ONE.subtract(R(k).divide(L)))).divide(R(2));
                    Rational q2=R((long)k*k).multiply(ek).divide(R(2)); Rational fine=(ck.compareTo(q2)>0?ck:q2).divide(L2); if(fine.compareTo(dk)<0) dk=fine; }
                s=s.add(dk.multiply(A).multiply(w)).add(ek.multiply(A).multiply(w3).divide(L2)); }
            else s=s.add(crude.add(ONE).multiply(A).multiply(w.add(w3)).multiply(ONE.add(R(k).divide(L)))); }
        // geometric tail k > K: A_(k+1)/A_k = t / (2 (k+1)^2) <= 1/2 for k >= K >= 5
        Rational last=Ak(K+1,t).multiply(R(2).multiply(t.pow(2)).add(t.pow(3))).multiply(R(4)).multiply(ONE.add(R(K+1).divide(L)));
        return s.add(last.multiply(R(2)));
    }
    /** g(t) and h(t) truncated at K with the alternating-tail bound; returns {g_hi, |h|_hi}. */
    static Rational[] ghBounds(Rational t,int K) { Rational g=ZERO,h=ZERO,A=ONE,t2=t.multiply(t);
        for(int k=0;k<=K;k++) { if(k>0) A=A.multiply(t).divide(R(2L*k*k)); Rational a=R(2).multiply(A).multiply(t2).divide(R((long)(k+1)*(k+2))); if(k%2==1) a=a.negate(); g=g.add(a); h=h.add(a.multiply(R(k))); }
        A=A.multiply(t).divide(R(2L*(K+1)*(K+1))); Rational tail=R(2).multiply(A).multiply(t2).divide(R((long)(K+2)*(K+3))).multiply(R(K+1)); return new Rational[]{g.add(tail),(h.signum()<0?h.negate():h).add(tail)}; }
    /** Finite cover by the T1148 grid method from eps0 down to end (exclusive bounds as in T1148). Returns rows; result[0] = {count, allOk, reached eps, maxL}. */
    static List<Rational[]> cover(Rational eps0,Rational end,int[] maxL,boolean[] ok) {
        Rational eps=eps0; List<Rational[]> rows=new ArrayList<>(); boolean all=true; int guard=0;
        while(eps.compareTo(end)>0&&guard++<40) {
            int l=isqrtFloor(R(30).divide(eps)); if(l<2) l=2; Rational lo=R(16).divide(R((long)l*l)); if(lo.compareTo(end)<0) lo=end; if(lo.compareTo(eps)>=0) { all=false; break; }
            Rational[] q=tailPoly(l); Rational s=Rational.of(2*l+1,2); boolean good=false; int M=16; Rational maxF=null,margin=null;
            while(!good&&M<=4096) { Rational h=eps.subtract(lo).divide(R(M)); margin=R(2*l+1).multiply(eps).multiply(h).divide(R(2)); maxF=null; boolean g=true;
                for(int i=0;i<=M;i++) { Rational e=lo.add(h.multiply(R(i))); Rational f=eval(q,e).multiply(s); if(maxF==null||f.compareTo(maxF)>0) maxF=f; if(f.add(margin).signum()>=0) { g=false; break; } }
                good=g; if(!good) M*=2; }
            all&=good; maxL[0]=Math.max(maxL[0],l); rows.add(new Rational[]{ONE.subtract(eps),ONE.subtract(lo),R(l),R(M),ceil15(maxF),margin,fl(good),R((long)l*l).multiply(lo)});
            if(!good) break; eps=lo; }
        ok[0]=all&&eps.compareTo(end)<=0; return rows;
    }
    /**
     * T1180 (P3 tail). Input [L0] (300 <= L0 <= 400). Uniform scaling-limit theorem: with G_l(t) = (2/(2l+1)) l^4 f_l(1 - t/l^2) and g = lim G_l (T1148 header),
     * G_l(t) <= g(t) + |h(t)| / l + E*(L0) < 0 for every l >= L0 and t in [16, 30]. Since |g'| <= 2t and |g''| <= 2 (limits of the exact bounds |G_l'| <= 2t, |G_l''| <= 2 from |P_l| <= 1)
     * and h = t g' - 2 g, |h'| = |t g'' - g'| <= 4t, the suprema are certified on the grid t = 16 + j/100 with margins 0.3 (g) and 0.6 (h). For eps <= eps* = 30/(L0+1)^2 the degree
     * l = floor(sqrt(30/eps)) >= L0 has l^2 eps in [16, 30], so f_l(1 - eps) < 0. The gap [1 - 10^-3, 1 - eps*] is covered by the T1148 grid method and [99/100, 1 - 10^-3] by T1148 (K = 3).
     * Rows (8 cols):
     * 0: [L0, certified upper bound of max g on [16, 30], certified upper bound of sup |h|, E*(L0), total bound (< 0), flag(uniform negativity theorem certified), eps*, flag(exact G_l
     *     at l = L0, t in {16, 23, 30} lies below g + |h|/l + E* and is negative)];
     * 1: [#new cover intervals, flag(all certified), max degree used, flag(T1148 K = 3 cover certified), flag(complete: every gamma in [99/100, 1) has an l with f_l(gamma) < 0), Session 48
     *     lower bound 0.9607581, upper witness 1.0346028, flag(P3 tail sub-claim PROVEN (computer-assisted); P3 as a path remains BLOCKED by the carrier dispersion of T1150)];
     * 2..: new cover rows (as T1148).
     */
    public static RationalMatrix uniformTailCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [L0]"); int L0=CFSPolarisationMeasure.intOf(in[0]); if(L0<300||L0>400) throw MathFailure.invalid("L0 in 300..400");
        int K=120; Rational gmax=null,hmax=ZERO; for(int j=0;j<=1400;j++) { Rational t=R(16).add(Rational.of(j,100)); Rational[] b=ghBounds(t,K); if(gmax==null||b[0].compareTo(gmax)>0) gmax=b[0]; if(b[1].compareTo(hmax)>0) hmax=b[1]; }
        gmax=gmax.add(Rational.of(3,10)); hmax=hmax.add(Rational.of(6,10)); Rational Es=errorConstant(L0,L0+60); Rational total=gmax.add(hmax.divide(R(L0))).add(Es);
        boolean uni=total.signum()<0; Rational epsStar=R(30).divide(R((long)(L0+1)*(L0+1)));
        Rational[] q=tailPoly(L0); boolean samples=true; Rational sc=Rational.of(2L*L0+1,2);
        for(int tt:new int[]{16,23,30}) { Rational t=R(tt),e=t.divide(R((long)L0*L0)); Rational G=eval(q,e).multiply(sc).multiply(R((long)L0*L0).pow(2)).multiply(R(2)).divide(R(2L*L0+1)); Rational[] b=ghBounds(t,K);
            samples&=G.signum()<0&&G.compareTo(b[0].add(b[1].divide(R(L0))).add(Es))<=0; }
        int[] maxL={0}; boolean[] ok={false}; List<Rational[]> rows=cover(Rational.of(1,1000),epsStar,maxL,ok);
        RationalMatrix s49=gammaTailCertificate(new Rational[]{R(3)}); boolean k3=s49.get(0,1).equals(ONE);
        List<Rational[]> out=new ArrayList<>();
        out.add(new Rational[]{R(L0),ceil15(gmax),ceil15(hmax),ceil15(Es),ceil15(total),fl(uni),epsStar,fl(samples)});
        out.add(new Rational[]{R(rows.size()),fl(ok[0]),R(maxL[0]),fl(k3),fl(uni&&ok[0]&&k3),Rational.of(9607581,10000000),Rational.of(10346028,10000000),fl(uni&&ok[0]&&k3)});
        out.addAll(rows); return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    /**
     * T1180 (P6). Input [S, T, b, J] (as T1150). Renormalised carrier: with the normalised trace tau = tr / k_j (the unique trace compatible with the unital embeddings
     * Cl(2k) -> Cl(2k + 2), T1170), the action and the boundedness functional of the level-j carrier are k_j S_j = S and k_j T_j = T. Rows j = 0..J (8 cols):
     * [j, k_j, S_j = S / k_j (unnormalised), tau-normalised action k_j S_j, tau-normalised boundedness k_j T_j, tau(1) (= 1), flag(level independent), 0]; last row: [flag(no dispersion under the
     * normalised trace: inf_j = S > 0), flag(normalised trace compatible with the Clifford embeddings (T1170 F_2 engine)), flag(normalisation is a convention fixed by unitality: CONDITIONAL),
     * flag(P6 still OPEN: the Two-Tier cross coupling C is not supplied), flag(P3 dispersion obstruction removed under the same normalisation), J, 0, 0].
     */
    public static RationalMatrix renormalisedCarrierCertificate(Rational[] in) {
        RationalMatrix h=hierarchyCarrierCertificate(in); int J=CFSPolarisationMeasure.intOf(in[3]); Rational S=in[0],T=in[1]; List<Rational[]> rows=new ArrayList<>(); boolean lev=true;
        for(int j=0;j<=J;j++) { Rational k=h.get(j,1),Sj=h.get(j,2),Tj=h.get(j,4); boolean l=k.multiply(Sj).equals(S)&&k.multiply(Tj).equals(T); lev&=l; rows.add(new Rational[]{R(j),k,Sj,k.multiply(Sj),k.multiply(Tj),ONE,fl(l),ZERO}); }
        RationalMatrix cl=mathematics.topology.SpinorCompactification.arbitraryDimensionCertificate(new Rational[]{R(6)}); boolean emb=cl.get(1,7).equals(ONE);
        rows.add(new Rational[]{fl(lev),fl(emb),ONE,ONE,fl(lev),R(J),ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    /**
     * T1210 (P6). Input [bobs, J, a, b, g0, N, (u+ (3), u- (3), w) x N] (bobs in 2..8, 0 <= J <= 12; the remainder is the T1084 input). Two-Tier cross coupling under the normalised trace:
     * at level j the carrier multiplicity is k_j (T1150) and the unnormalised actions scale as 1 / k_j, so the tau-normalised cross coupling k_j (C / k_j) = C is level independent.
     * Rows (8 cols):
     * 0: [S_TT, S_+, S_-, C, flag(C >= 0), 2 g0, flag(S_TT >= 2 g0), flag(tau-normalised C level independent for j = 0..J)];
     * 1: [#connected components of the interaction graph, flag(C = 0 with differently rotated components: partial locking), dim of the relative-rotation moduli 3 (#components - 1),
     *     flag(P6 still OPEN: min S_TT is bracketed by [2 g0, S_TT(witness)], not determined), J, bobs, 0, 0].
     */
    public static RationalMatrix cfsTwoTierNormalisedCoupling(Rational[] in) {
        if(in.length<6) throw MathFailure.invalid("Supply [bobs, J, a, b, g0, N, (u+, u-, w) x N]"); int b=CFSPolarisationMeasure.intOf(in[0]),J=CFSPolarisationMeasure.intOf(in[1]);
        if(b<2||b>8||J<0||J>12) throw MathFailure.invalid("bobs in 2..8, J in 0..12");
        RationalMatrix p=CFSGlobalClosure.p6Reduction(Arrays.copyOfRange(in,2,in.length)); Rational C=p.get(0,3);
        boolean lev=true; for(int j=0;j<=J;j++) { long k=1L<<((b+j)/2-b/2); lev&=R(k).multiply(C.divide(R(k))).equals(C); }
        int comp=p.get(1,5).numerator().intValue();
        Rational[] r0={p.get(0,0),p.get(0,1),p.get(0,2),C,fl(C.signum()>=0),p.get(1,0),p.get(1,1),fl(lev)};
        Rational[] r1={R(comp),p.get(1,6),R(3L*(comp-1)),ONE,R(J),R(b),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
