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
}
