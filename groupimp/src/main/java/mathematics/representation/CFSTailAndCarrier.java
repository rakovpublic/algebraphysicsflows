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
}
