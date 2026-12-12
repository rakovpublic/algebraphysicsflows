package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/** A specified 1+1 rooted causal-WORD strip ensemble, not inferred 3+1 CDT dynamics.
 * A strip is a word starting U, containing l U's and m D's. Length-one loops
 * and generalized cellulations are allowed; no identification with the existing
 * strict simplicial carrier is assumed. One factor g per triangle, counting
 * measure, and intermediate lengths 1..cutoff are explicit model INPUTS.
 * See docs/derivations/CDT_DAO/ROOTED_STRIP_TRANSFER.md for proofs and limitations.
 */
public final class CDTStripTransfer implements Serializable {
    private static final long serialVersionUID=1L;
    private final int cutoff;
    private final Rational fugacity;
    public CDTStripTransfer(int cutoff,Rational fugacity) {
        if(cutoff<1) throw MathFailure.invalid("A positive length cutoff is required");
        this.fugacity=Objects.requireNonNull(fugacity);
        if(fugacity.signum()<0 || fugacity.compareTo(Rational.ONE)>=0)
            throw MathFailure.invalid("Require 0 <= g < 1 for the infinite row sums");
        this.cutoff=cutoff;
    }
    public int cutoff() { return cutoff; }
    public Rational fugacity() { return fugacity; }
    private static void positive(int n) { if(n<1) throw MathFailure.invalid("Positive boundary length required"); }
    public static BigInteger count(int lower,int upper) {
        positive(lower); positive(upper);
        int n=Math.addExact(lower,upper)-1, k=Math.min(lower-1,upper);
        BigInteger result=BigInteger.ONE;
        for(int i=1;i<=k;i++) result=result.multiply(BigInteger.valueOf(n-k+i)).divide(BigInteger.valueOf(i));
        return result;
    }
    public Rational entry(int lower,int upper) {
        return Rational.of(count(lower,upper)).multiply(fugacity.pow(Math.addExact(lower,upper)));
    }
    public RationalMatrix transfer() {
        Rational[][] t=new Rational[cutoff][cutoff];
        for(int i=0;i<cutoff;i++) for(int j=0;j<cutoff;j++) t[i][j]=entry(i+1,j+1);
        return new RationalMatrix(t);
    }
    /** Exact time blocking within the retained state space, NOT a one-coupling RG. */
    public RationalMatrix blockedTransfer() { RationalMatrix t=transfer(); return t.multiply(t); }
    /** Detailed-balance metric H_ll=1/l: H T = T^t H. */
    public RationalMatrix balanceMetric() {
        Rational[][] h=new Rational[cutoff][cutoff];
        for(int i=0;i<cutoff;i++) for(int j=0;j<cutoff;j++) h[i][j]=i==j?Rational.of(1,i+1):Rational.ZERO;
        return new RationalMatrix(h);
    }
    /** Exact omitted one-step row mass; not a multi-step continuum error bound. */
    public Rational rowTail(int lower) {
        positive(lower);
        Rational total=fugacity.divide(Rational.ONE.subtract(fugacity)).pow(lower).subtract(fugacity.pow(lower));
        for(int m=1;m<=cutoff;m++) total=total.subtract(entry(lower,m));
        return total;
    }
    public RationalMatrix rowTails() {
        Rational[][] result=new Rational[cutoff][1];
        for(int l=1;l<=cutoff;l++) result[l-1][0]=rowTail(l);
        return new RationalMatrix(result);
    }
    /** Upper bound on sum_{m>cutoff} T(l,m)T(m,n), by a decreasing term ratio.
     * Partial: increase cutoff when the first omitted ratio is >=1.
     */
    public Rational twoStepTailBound(int lower,int upper) {
        positive(lower); positive(upper);
        int m=Math.addExact(cutoff,1);
        Rational ratio=fugacity.pow(2).multiply(Rational.of(Math.addExact(lower,m)))
                .multiply(Rational.of(Math.addExact(m,upper))).divide(Rational.of(m)).divide(Rational.of(Math.addExact(m,1)));
        if(ratio.compareTo(Rational.ONE)>=0)
            throw MathFailure.undefined("Increase cutoff: first omitted term ratio is not below one");
        return entry(lower,m).multiply(entry(m,upper)).divide(Rational.ONE.subtract(ratio));
    }
    public RationalMatrix twoStepTailBounds() {
        Rational[][] result=new Rational[cutoff][cutoff];
        for(int l=1;l<=cutoff;l++) for(int n=1;n<=cutoff;n++) result[l-1][n-1]=twoStepTailBound(l,n);
        return new RationalMatrix(result);
    }
    /** Necessary invariant for B=c*T(g'): 2 B11 B22 - 3 B12 B21 = 0.
     * Nonzero falsifies that ansatz. Zero is NOT a sufficient membership test.
     */
    public Rational oneCouplingResidual() {
        if(cutoff<2) throw MathFailure.undefined("At least two retained lengths are required");
        RationalMatrix b=blockedTransfer();
        return b.get(0,0).multiply(b.get(1,1)).multiply(Rational.of(2))
                .subtract(b.get(0,1).multiply(b.get(1,0)).multiply(Rational.of(3)));
    }

    // ===================== Session 44 (T1021, CFS/CDT task G): exact multi-coupling blocking as a Riordan-group law =====================
    /*
     * Column m of T has generating function sum_l T(l,m) s^l = P(s) R(s)^m with P(s) = g s/(1 - g s), R(s) = g/(1 - g s) (from
     * sum_l C(l+m-1, l-1) x^l = x (1-x)^-(m+1)). Hence for kernels of this "Riordan" form the exact infinite-length product obeys
     * (P1, R1) * (P2, R2) = (P1 * (P2 o R1), R2 o R1), valid where |R1| stays inside the convergence disc of P2, R2 (here |g| < 1/2 suffices
     * near s = 0). Blocking by T acts on kernels K(lambda; A, B) := (lambda s/(A B), g A/B), A, B linear polynomials, by the LINEAR map
     * (lambda, A, B) -> (g^2 lambda, B, B - g^2 A): with R_k = N_k/D_k one has
     * N_{k+1} = g D_k, D_{k+1} = D_k - g N_k, so N_k = g D_{k-1} and P_k = g^(2k-1) s/(D_{k-1} D_k), D_{k+1} = D_k - g^2 D_{k-1}, D_0 = 1,
     * D_1 = 1 - g s (proof by induction, Session 44 T1021). Hence the exactly blocked kernels close in the five-parameter family (lambda, A, B)
     * with a linear blocking map whose 2x2 coefficient matrix [[0, 1], [-g^2, 1]] has eigenvalues (1 +- sqrt(1 - 4 g^2))/2 (projective fixed
     * points for 0 < g < 1/2), while the one-coupling family remains non-closed (previous counterexample preserved).
     */
    static Rational[] pmul(Rational[] a,Rational[] b) { Rational[] r=new Rational[a.length+b.length-1]; java.util.Arrays.fill(r,Rational.ZERO); for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) r[i+j]=r[i+j].add(a[i].multiply(b[j])); return ptrim(r); }
    static Rational[] ptrim(Rational[] a) { int n=a.length; while(n>1&&a[n-1].signum()==0) n--; return java.util.Arrays.copyOf(a,n); }
    static int pdeg(Rational[] a) { a=ptrim(a); return a.length==1&&a[0].signum()==0?-1:a.length-1; }
    static Rational[] pmod(Rational[] a,Rational[] b) { Rational[] r=ptrim(a.clone()); int db=pdeg(b); while(pdeg(r)>=db&&pdeg(r)>=0) { int dr=pdeg(r); Rational f=r[dr].divide(b[db]); for(int i=0;i<=db;i++) r[dr-db+i]=r[dr-db+i].subtract(f.multiply(b[i])); r=ptrim(r); if(dr==0) break; } return r; }
    static Rational[] pgcd(Rational[] a,Rational[] b) { a=ptrim(a); b=ptrim(b); while(pdeg(b)>=0) { Rational[] t=pmod(a,b); a=b; b=t; } return a; }
    static Rational[] pdiv(Rational[] a,Rational[] b) { a=ptrim(a.clone()); int db=pdeg(b),da=pdeg(a); if(da<db) return new Rational[]{Rational.ZERO}; Rational[] q=new Rational[da-db+1]; java.util.Arrays.fill(q,Rational.ZERO);
        for(int k=da-db;k>=0;k--) { Rational f=a[k+db].divide(b[db]); q[k]=f; for(int i=0;i<=db;i++) a[k+i]=a[k+i].subtract(f.multiply(b[i])); } return ptrim(q); }
    /** Power-series coefficients 0..order of num/den (den(0) != 0). */
    static Rational[] series(Rational[] num,Rational[] den,int order) { Rational[] r=new Rational[order+1]; for(int n=0;n<=order;n++) { Rational v=n<num.length?num[n]:Rational.ZERO; for(int k=1;k<=n&&k<den.length;k++) v=v.subtract(den[k].multiply(r[n-k])); r[n]=v.divide(den[0]); } return r; }
    static Rational[] smul(Rational[] a,Rational[] b) { Rational[] r=new Rational[a.length]; java.util.Arrays.fill(r,Rational.ZERO); for(int i=0;i<a.length;i++) for(int j=0;i+j<a.length;j++) r[i+j]=r[i+j].add(a[i].multiply(b[j])); return r; }
    /**
     * Rows 0..k-1 (8 columns): [j = blocking power, Moebius matrix of R_j = R o ... o R normalised to (b, a, d, c) with R_j(s) = (b s + a)/(d s + c)
     * and c = 1, reduced degree of the numerator of P_j, reduced degree of the denominator of P_j, flag(P_j = g^(2j-1) s/(D_{j-1} D_j) exactly,
     * with D_j the denominator of R_j and D_{j+1} = D_j - g^2 D_{j-1})];
     * row k: [check size n, max |(T^2)_trunc(l,m) - [s^l] P_2 R_2^m| over l, m <= n, flag(0 <= exact - truncated <= two-step tail bound for all entries),
     *         one-coupling residual 2B11B22 - 3B12B21 (previous exact counterexample), flag(residual != 0), flag(Moebius product rule M_{R_2} = M_R^2), 0, 0].
     */
    public RationalMatrix riordanBlockingCertificate(int k,int check) {
        if(k<1||k>6) throw MathFailure.invalid("Blocking power 1..6"); if(check<1||check>cutoff) throw MathFailure.invalid("Check size 1..cutoff");
        Rational g=fugacity; Rational[][] m={{Rational.ZERO,g},{g.negate(),Rational.ONE}}; // R(s) = (0 s + g)/(-g s + 1)
        Rational[][] mj={{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.ONE}}; Rational[] num={Rational.ONE},den={Rational.ONE};
        java.util.List<Rational[]> rows=new java.util.ArrayList<>(); Rational[][] m2=null; Rational[] dPrev2=null; Rational[] num2=null,den2=null;
        for(int j=1;j<=k;j++) { // P_j = P_{j-1} * (P o R_{j-1}); P(x) = g x/(1 - g x); R_{j-1}(s) = (b s + a)/(d s + c)
            Rational b=mj[0][0],a=mj[0][1],d=mj[1][0],c=mj[1][1];
            Rational[] fn={g.multiply(a),g.multiply(b)},fd={c.subtract(g.multiply(a)),d.subtract(g.multiply(b))};
            num=pmul(num,fn); den=pmul(den,fd); Rational[] gc=pgcd(num,den); if(pdeg(gc)>0) { num=pdiv(num,gc); den=pdiv(den,gc); }
            Rational[] dPrev={c,d}; mj=mat(m,mj); Rational cc=mj[1][1]; Rational[] dCur={mj[1][1],mj[1][0]};
            // closed form: num * D_{j-1} D_j == g^(2j-1) s * den
            Rational[] lhs=pmul(num,pmul(dPrev,dCur)),rhs=pmul(new Rational[]{Rational.ZERO,g.pow(2*j-1)},den); boolean closed=java.util.Arrays.equals(ptrim(lhs),ptrim(rhs));
            if(j>=2) closed&=dCur[0].equals(dPrev[0].subtract(g.multiply(g).multiply(dPrev2[0])))&&dCur[1].equals(dPrev[1].subtract(g.multiply(g).multiply(dPrev2[1]))); dPrev2=dPrev; Rational[][] nm={{mj[0][0].divide(cc),mj[0][1].divide(cc)},{mj[1][0].divide(cc),Rational.ONE}};
            int dn=pdeg(den); rows.add(new Rational[]{Rational.of(j),nm[0][0],nm[0][1],nm[1][0],nm[1][1],Rational.of(pdeg(num)),Rational.of(dn),Rational.of(closed?1:0)});
            if(j==2) { m2=mj; num2=num.clone(); den2=den.clone(); } }
        if(m2==null) { Rational[][] t=mat(m,m); m2=t; Rational[] fn={g.multiply(g)},fd={Rational.ONE.subtract(g.multiply(g)),g.negate()}; num2=pmul(new Rational[]{Rational.ZERO,g},fn); den2=pmul(new Rational[]{Rational.ONE,g.negate()},fd); }
        // column m of the exact T^2: [s^l] P_2 R_2^m
        Rational[] p2=series(num2,den2,check),r2=series(new Rational[]{m2[0][1],m2[0][0]},new Rational[]{m2[1][1],m2[1][0]},check);
        RationalMatrix bt=blockedTransfer(); Rational maxDiff=Rational.ZERO; boolean bounded=true; Rational[] col=p2.clone();
        for(int mm=1;mm<=check;mm++) { col=smul(col,r2); for(int l=1;l<=check;l++) { Rational diff=col[l].subtract(bt.get(l-1,mm-1)); if(diff.compareTo(maxDiff)>0) maxDiff=diff; if(diff.signum()<0||diff.compareTo(twoStepTailBound(l,mm))>0) bounded=false; } }
        Rational res=cutoff>=2?oneCouplingResidual():Rational.ZERO; Rational[][] sq=mat(m,m); boolean moeb=sq[0][0].multiply(m2[1][1]).equals(m2[0][0].multiply(sq[1][1]))&&sq[0][1].multiply(m2[1][1]).equals(m2[0][1].multiply(sq[1][1]))&&sq[1][0].multiply(m2[1][1]).equals(m2[1][0].multiply(sq[1][1]));
        rows.add(new Rational[]{Rational.of(check),maxDiff,Rational.of(bounded?1:0),res,Rational.of(res.signum()!=0?1:0),Rational.of(moeb?1:0),Rational.ZERO,Rational.ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    static Rational[][] mat(Rational[][] x,Rational[][] y) { Rational[][] r=new Rational[2][2]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) r[i][j]=x[i][0].multiply(y[0][j]).add(x[i][1].multiply(y[1][j])); return r; }
}
