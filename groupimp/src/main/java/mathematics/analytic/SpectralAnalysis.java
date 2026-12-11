package mathematics.analytic;

import mathematics.calculus.Polynomial;
import mathematics.crystallography.RealRoots;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * E3/E4 analytic operator contract for explicit spectra.  A {@link DiagonalSpec} is the unbounded diagonal operator
 * A e_{m,i} = (m + a) e_{m,i} (m>=0, 1<=i<=Q(m+a)) on l^2 with a>0 rational and an integer-valued multiplicity
 * polynomial Q(lambda) = sum_j q_j lambda^j; its analytic properties are certified from checked data plus the standard
 * theorems recorded in the evidence.  Heat expansions use the Hurwitz zeta function zeta_H(-n,a) = -B_{n+1}(a)/(n+1):
 * Tr exp(-t A^2) ~ sum_j q_j [ Gamma((j+1)/2)/2 t^{-(j+1)/2} + sum_k (-t)^k/k! zeta_H(-j-2k,a) ], an exact asymptotic
 * series with coefficients in Q + Q sqrt(pi); a certified enclosure of the trace itself is computed separately.
 */
public final class SpectralAnalysis implements java.io.Serializable {
    private SpectralAnalysis() {}
    // ------------------------------------------------------------------ Bernoulli / Hurwitz
    static final Map<Integer,Rational> BN=new HashMap<>();
    /** Bernoulli numbers with B_1 = -1/2. */
    public static synchronized Rational bernoulli(int n) { if(n<0) throw MathFailure.invalid("n>=0"); Rational c=BN.get(n); if(c!=null) return c; if(n==0) c=Rational.ONE; else { Rational s=Rational.ZERO; for(int k=0;k<n;k++) s=s.add(binom(n+1,k).multiply(bernoulli(k))); c=s.negate().divide(Rational.of(n+1)); } BN.put(n,c); return c; }
    static Rational binom(int n,int k) { BigInteger r=BigInteger.ONE; for(int i=1;i<=k;i++) r=r.multiply(BigInteger.valueOf(n-k+i)).divide(BigInteger.valueOf(i)); return new Rational(r,BigInteger.ONE); }
    /** Bernoulli polynomial B_n(x) = sum_k C(n,k) B_k x^{n-k}. */
    public static Rational bernoulliPolynomial(int n,Rational x) { Rational s=Rational.ZERO; for(int k=0;k<=n;k++) s=s.add(binom(n,k).multiply(bernoulli(k)).multiply(pow(x,n-k))); return s; }
    static Rational pow(Rational x,int n) { Rational r=Rational.ONE; for(int i=0;i<n;i++) r=r.multiply(x); return r; }
    /** zeta_H(-n, a) = -B_{n+1}(a)/(n+1), n>=0. */
    public static Rational hurwitzAtNonPositive(int n,Rational a) { return bernoulliPolynomial(n+1,a).negate().divide(Rational.of(n+1)); }
    static Rational factorial(int n) { BigInteger f=BigInteger.ONE; for(int i=2;i<=n;i++) f=f.multiply(BigInteger.valueOf(i)); return new Rational(f,BigInteger.ONE); }
    /** Gamma((j+1)/2) as r * sqrt(pi)^{e}: returns {r, e} with e in {0,1}. */
    static Rational[] gammaHalf(int j) { if(j%2==1) return new Rational[]{factorial((j-1)/2),Rational.ZERO}; int n=j/2; return new Rational[]{factorial(2*n).divide(Rational.of(4).pow(n).multiply(factorial(n))),Rational.ONE}; }
    /** Term (rational + sqrtPi * sqrt(pi)) t^exponent. */
    public static final class HeatTerm implements Serializable {
        private static final long serialVersionUID=1L;
        public final Rational exponent,rational,sqrtPi;
        HeatTerm(Rational e,Rational r,Rational s) { exponent=e; rational=r; sqrtPi=s; }
        @Override public boolean equals(Object o) { if(!(o instanceof HeatTerm)) return false; HeatTerm h=(HeatTerm)o; return exponent.equals(h.exponent)&&rational.equals(h.rational)&&sqrtPi.equals(h.sqrtPi); }
        @Override public int hashCode() { return Objects.hash(exponent,rational,sqrtPi); }
        @Override public String toString() { return "("+rational+(sqrtPi.signum()!=0?" + "+sqrtPi+" sqrt(pi)":"")+") t^"+exponent; }
    }
    // ------------------------------------------------------------------ diagonal operators
    public static final class DiagonalSpec implements Serializable {
        private static final long serialVersionUID=1L;
        final Rational shift; final Polynomial mult; final String name;
        public DiagonalSpec(String name,Rational shift,Polynomial multiplicityInLambda) {
            this.name=name; this.shift=shift; mult=multiplicityInLambda; if(shift.signum()<=0) throw MathFailure.invalid("Shift a must be positive (A is invertible)"); if(mult.degree()<0) throw MathFailure.invalid("Multiplicity polynomial must be nonzero");
            for(int j=0;j<=mult.degree();j++) if(mult.coefficient(j).signum()<0) throw MathFailure.undefined("Multiplicity polynomials with negative coefficients are not supported by the tail certificate");
            for(int m=0;m<=mult.degree()+1;m++) { Rational v=mult.evaluate(shift.add(Rational.of(m))); if(!v.denominator().equals(BigInteger.ONE)||v.signum()<0) throw MathFailure.invalid("Multiplicity Q(m+a) must be a nonnegative integer; fails at m="+m); }
            // integer-valued on all m: finite differences of Q(m+a) at m=0..deg are integers
            Rational[] v=new Rational[mult.degree()+1]; for(int m=0;m<v.length;m++) v[m]=mult.evaluate(shift.add(Rational.of(m))); for(int r=0;r<v.length;r++) { if(!v[0].denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Multiplicity is not integer-valued"); for(int i=0;i<v.length-1-r;i++) v[i]=v[i+1].subtract(v[i]); v[v.length-1-r]=v[v.length-1-r]; }
        }
        public String name() { return name; }
        public Rational shift() { return shift; }
        public Polynomial multiplicity() { return mult; }
        public Rational eigenvalue(int m) { return shift.add(Rational.of(m)); }
        public int multiplicity(int m) { return mult.evaluate(eigenvalue(m)).numerator().intValueExact(); }
        /** Domain/self-adjointness/compact resolvent/heat trace-class certificate. */
        public Evidence certificate() { return Evidence.of(MathStatus.CERTIFIED_WITH_HYPOTHESES,"diagonal operator "+name+" on l^2")
            .certificate("eigenvalues m+"+shift+" real and positive (checked: a>0)").certificate("multiplicity polynomial integer-valued and nonnegative (checked by finite differences)")
            .hypothesis("theorem: a real diagonal operator on its maximal domain is self-adjoint and essentially self-adjoint on finitely supported vectors (dense)")
            .hypothesis("theorem: eigenvalues -> infinity with finite multiplicities implies compact resolvent")
            .hypothesis("theorem: polynomial multiplicity growth implies exp(-tA^2) trace class for every t>0"); }
        /** Exact asymptotic expansion of Tr exp(-t A^2) through t^maxK. */
        public List<HeatTerm> heatExpansion(int maxK) { TreeMap<Rational,Rational[]> acc=new TreeMap<>();
            for(int j=0;j<=mult.degree();j++) { Rational q=mult.coefficient(j); if(q.signum()==0) continue; Rational[] g=gammaHalf(j); Rational e=Rational.of(-(j+1),2); add(acc,e,g[1].signum()==0?g[0].multiply(q).divide(Rational.of(2)):Rational.ZERO,g[1].signum()==0?Rational.ZERO:g[0].multiply(q).divide(Rational.of(2)));
                for(int k=0;k<=maxK;k++) { Rational c=q.multiply(Rational.of(k%2==0?1:-1)).divide(factorial(k)).multiply(hurwitzAtNonPositive(j+2*k,shift)); add(acc,Rational.of(k),c,Rational.ZERO); } }
            List<HeatTerm> out=new ArrayList<>(); for(Map.Entry<Rational,Rational[]> e:acc.entrySet()) if(e.getValue()[0].signum()!=0||e.getValue()[1].signum()!=0) out.add(new HeatTerm(e.getKey(),e.getValue()[0],e.getValue()[1])); return out; }
        static void add(Map<Rational,Rational[]> m,Rational e,Rational r,Rational s) { Rational[] v=m.get(e); if(v==null) { v=new Rational[]{Rational.ZERO,Rational.ZERO}; m.put(e,v); } v[0]=v[0].add(r); v[1]=v[1].add(s); }
        /** Spectral zeta values zeta_A(-n) = sum_j q_j zeta_H(-n-j, a) (exact, n>=0). */
        public Rational zetaAtNonPositive(int n) { Rational s=Rational.ZERO; for(int j=0;j<=mult.degree();j++) s=s.add(mult.coefficient(j).multiply(hurwitzAtNonPositive(n+j,shift))); return s; }
        /** Simple poles of zeta_A at s = j+1 with residue q_j (dimension spectrum). */
        public SortedMap<Integer,Rational> zetaPoles() { SortedMap<Integer,Rational> m=new TreeMap<>(); for(int j=0;j<=mult.degree();j++) if(mult.coefficient(j).signum()!=0) m.put(j+1,mult.coefficient(j)); return m; }
        public int spectralDimension() { return zetaPoles().lastKey(); }
        /** Consistency: heat coefficient of t^{-(j+1)/2} equals Gamma((j+1)/2)/2 * Res_{s=j+1} zeta_A. */
        public boolean heatZetaConsistent() { List<HeatTerm> h=heatExpansion(0); for(Map.Entry<Integer,Rational> p:zetaPoles().entrySet()) { int j=p.getKey()-1; Rational[] g=gammaHalf(j); Rational e=Rational.of(-(j+1),2); boolean found=false; for(HeatTerm t:h) if(t.exponent.equals(e)) { Rational want=g[0].multiply(p.getValue()).divide(Rational.of(2)); found=g[1].signum()==0?t.rational.equals(want)&&t.sqrtPi.signum()==0:t.sqrtPi.equals(want)&&t.rational.signum()==0; } if(!found) return false; } return true; }
        /** Certified enclosure of Tr exp(-t A^2) by an explicit partial sum and a geometric tail bound. */
        public RationalInterval heatTraceEnclosure(Rational t,int terms) {
            if(t.signum()<=0) throw MathFailure.undefined("t>0 required"); RationalInterval s=RationalInterval.point(0); int M=terms; int J=mult.degree();
            for(int m=0;m<=M;m++) { Rational l=eigenvalue(m); s=s.add(RationalInterval.exp(t.multiply(l).multiply(l).negate(),30).scale(mult.evaluate(l))).rounded(160); }
            Rational l=eigenvalue(M+1); RationalInterval first=RationalInterval.exp(t.multiply(l).multiply(l).negate(),30).scale(mult.evaluate(l));
            RationalInterval rho=RationalInterval.point(l.add(Rational.ONE).divide(l)).pow(J).multiply(RationalInterval.exp(t.multiply(l.multiply(Rational.of(2)).add(Rational.ONE)).negate(),30));
            if(rho.hi.compareTo(Rational.ONE)>=0) throw MathFailure.undefined("Tail ratio not below 1; increase the number of terms");
            RationalInterval tail=new RationalInterval(Rational.ZERO,first.hi.divide(Rational.ONE.subtract(rho.hi))); return s.add(tail);
        }
        /** Enclosure of the truncated asymptotic series at t (sqrt(pi) enclosed via pi). */
        public RationalInterval heatExpansionValue(Rational t,int maxK) { RationalInterval s=RationalInterval.point(0); RationalInterval sp=new RationalInterval(RationalInterval.sqrt(RationalInterval.PI.lo,30).lo,RationalInterval.sqrt(RationalInterval.PI.hi,30).hi);
            for(HeatTerm h:heatExpansion(maxK)) { RationalInterval c=RationalInterval.point(h.rational).add(sp.scale(h.sqrtPi)); RationalInterval tp; if(h.exponent.denominator().equals(BigInteger.ONE)) tp=RationalInterval.point(pow(t,h.exponent.numerator().intValue()>=0?h.exponent.numerator().intValue():0)); else tp=null;
                if(h.exponent.signum()<0) { Rational e2=h.exponent.multiply(Rational.of(-2)); int n2=e2.numerator().intValueExact(); RationalInterval root=RationalInterval.sqrt(t,40).pow(n2); tp=root.inverse(); }
                s=s.add(c.multiply(tp)); } return s; }
    }
    /** |D| for the Dirac operator of the round S^2: eigenvalues m+1, multiplicity 4(m+1). */
    public static DiagonalSpec sphereDirac() { return new DiagonalSpec("|D| on round S^2",Rational.ONE,new Polynomial(new Rational[]{Rational.ZERO,Rational.of(4)})); }
    // ------------------------------------------------------------------ flat torus
    /**
     * Tr exp(-t D^2) on the flat torus R^d/Z^d with spin character shifts delta_i in {0, 1/2}: rank * prod_i theta_i(t),
     * theta_i = sum_k exp(-4 pi^2 t (k+delta_i)^2).  Returns {direct spectral enclosure, Poisson-summation enclosure
     * rank (4 pi t)^{-d/2} prod(1 + 2 sum_n (+/-1)^n e^{-n^2/4t})}: two independent certified intervals.
     */
    public static RationalInterval[] torusHeat(int d,Rational[] delta,Rational t,int terms) {
        int rank=1<<(d/2); RationalInterval pi2=RationalInterval.PI.multiply(RationalInterval.PI).rounded(160); RationalInterval direct=RationalInterval.point(rank),poisson=RationalInterval.point(rank);
        for(int i=0;i<d;i++) { if(!(delta[i].signum()==0||delta[i].equals(Rational.of(1,2)))) throw MathFailure.invalid("delta_i must be 0 or 1/2");
            RationalInterval th=RationalInterval.point(0); for(int k=-terms;k<=terms;k++) { Rational x=delta[i].add(Rational.of(k)); RationalInterval arg=pi2.scale(t.multiply(x).multiply(x).multiply(Rational.of(4))).negate(); th=th.add(arg.rounded(160).exp(40)).rounded(160); }
            // tail |k|>terms: each term <= exp(-4 pi^2 t (terms+1/2)^2 r) geometric; bound 2 * e^{-c}/(1-e^{-c'})
            Rational m0=Rational.of(terms).add(Rational.of(1,2)); RationalInterval c=pi2.scale(t.multiply(m0).multiply(m0).multiply(Rational.of(4))).negate().exp(40); RationalInterval r=pi2.scale(t.multiply(Rational.of(4))).negate().exp(40);
            if(r.hi.compareTo(Rational.ONE)>=0) throw MathFailure.undefined("t too small for the tail bound");
            th=th.add(new RationalInterval(Rational.ZERO,c.hi.multiply(Rational.of(2)).divide(Rational.ONE.subtract(r.hi)))); direct=direct.multiply(th);
            // Poisson side
            RationalInterval q=RationalInterval.exp(Rational.ONE.divide(t.multiply(Rational.of(4))).negate(),40); RationalInterval sum=RationalInterval.point(1); int sign=delta[i].signum()==0?1:-1;
            RationalInterval qn=RationalInterval.point(1); for(int n=1;n<=terms;n++) { RationalInterval tn=RationalInterval.exp(Rational.of((long)n*n).divide(t.multiply(Rational.of(4))).negate(),40); sum=sum.add(tn.scale(Rational.of(n%2==0?2:2*sign))).rounded(160); }
            Rational nn=Rational.of((long)(terms+1)*(terms+1)); RationalInterval last=RationalInterval.exp(nn.divide(t.multiply(Rational.of(4))).negate(),40); RationalInterval ratio=RationalInterval.exp(Rational.of(2*terms+3).divide(t.multiply(Rational.of(4))).negate(),40);
            Rational tb=last.hi.multiply(Rational.of(2)).divide(Rational.ONE.subtract(ratio.hi)); sum=sum.add(new RationalInterval(tb.negate(),tb));
            RationalInterval pref=RationalInterval.PI.scale(t.multiply(Rational.of(4))).sqrt(40).inverse(); poisson=poisson.multiply(pref.multiply(sum)); }
        return new RationalInterval[]{direct,poisson};
    }
    // ------------------------------------------------------------------ Connes distance
    /**
     * Two-point space C^2 with D = [[d1, z],[conj z, d2]], z = zr + i zi: ||[D, diag(a1,a2)]|| = |a1-a2| |z|, so the
     * Connes distance is 1/|z|.  Returns {|z|^2 as exact rational, enclosure of 1/|z|}; exact when |z|^2 is a square.
     */
    public static Object[] twoPointDistance(Rational zr,Rational zi) { Rational n2=zr.multiply(zr).add(zi.multiply(zi)); if(n2.signum()==0) throw MathFailure.undefined("z=0: the distance is infinite"); RationalInterval root=RationalInterval.sqrt(n2,48); Rational exact=exactSqrt(n2); RationalInterval d=exact!=null?RationalInterval.point(Rational.ONE.divide(exact)):root.inverse(); return new Object[]{n2,d,exact!=null}; }
    static Rational exactSqrt(Rational q) { BigInteger a=RationalInterval.isqrt(q.numerator()),b=RationalInterval.isqrt(q.denominator()); return a.multiply(a).equals(q.numerator())&&b.multiply(b).equals(q.denominator())?new Rational(a,b):null; }
    /** Commutator norm identity checked exactly for given (a1,a2): ([D,a]^* [D,a]) = |a1-a2|^2 |z|^2 * I. */
    public static boolean commutatorIdentity(Rational zr,Rational zi,Rational a1,Rational a2) { Rational da=a2.subtract(a1); // [D,a] = [[0, z(a2-a1)],[conj z (a1-a2), 0]]
        Rational n=zr.multiply(zr).add(zi.multiply(zi)).multiply(da).multiply(da); Rational c01r=zr.multiply(da),c01i=zi.multiply(da),c10r=zr.multiply(da).negate(),c10i=zi.multiply(da); Rational p00=c10r.multiply(c10r).add(c10i.multiply(c10i)),p11=c01r.multiply(c01r).add(c01i.multiply(c01i)); return p00.equals(n)&&p11.equals(n); }
    // ------------------------------------------------------------------ certified optimisation
    /** Result of a certified univariate optimisation. */
    public static final class Optimum implements Serializable { private static final long serialVersionUID=1L; public final RationalInterval value,argument; public final boolean exact; public final Evidence evidence; Optimum(RationalInterval v,RationalInterval a,boolean e,Evidence ev) { value=v; argument=a; exact=e; evidence=ev; } @Override public String toString() { return "min "+value+" at "+argument+(exact?" (exact)":""); } }
    /** Global minimum of p/q on [lo,hi] (q without roots there, checked by real-root isolation). */
    public static Optimum minimize(Polynomial p,Polynomial q,Rational lo,Rational hi,Rational tol) {
        for(RealRoots.Root r:new RealRoots(q,tol).roots()) if(r.upper().compareTo(lo)>=0&&r.lower().compareTo(hi)<=0) throw MathFailure.undefined("Denominator may vanish on the interval");
        Polynomial crit=p.derivative().multiply(q).subtract(p.multiply(q.derivative())); List<Object[]> cands=new ArrayList<>(); cands.add(new Object[]{RationalInterval.point(lo),true}); cands.add(new Object[]{RationalInterval.point(hi),true});
        if(crit.degree()>0) for(RealRoots.Root r:new RealRoots(crit,tol).roots()) { if(r.upper().compareTo(lo)<0||r.lower().compareTo(hi)>0) continue; Rational a=r.lower().compareTo(lo)<0?lo:r.lower(),b=r.upper().compareTo(hi)>0?hi:r.upper(); cands.add(new Object[]{r.isExactRational()?RationalInterval.point(r.value()):new RationalInterval(a,b),r.isExactRational()}); }
        RationalInterval best=null,arg=null; boolean exact=false; for(Object[] c:cands) { RationalInterval x=(RationalInterval)c[0]; RationalInterval v=eval(p,x).divide(eval(q,x)); if(best==null||v.hi.compareTo(best.hi)<0) { best=v; arg=x; exact=(Boolean)c[1]; } }
        // certified: the true minimum lies in [min lo of candidates, best.hi]
        Rational low=best.lo; for(Object[] c:cands) { RationalInterval v=eval(p,(RationalInterval)c[0]).divide(eval(q,(RationalInterval)c[0])); if(v.lo.compareTo(low)<0) low=v.lo; }
        RationalInterval val=new RationalInterval(low,best.hi); boolean ex=exact&&val.width().signum()==0;
        return new Optimum(val,arg,ex,ex?Evidence.of(MathStatus.EXACT_EVALUATED,"univariate rational minimisation").certificate("critical points isolated exactly"):Evidence.approximation("univariate rational minimisation",val.width()).certificate("critical points isolated by Sturm sequences"));
    }
    /** Global maximum of p/q on [lo,hi] via minimisation of -p/q. */
    public static Optimum maximize(Polynomial p,Polynomial q,Rational lo,Rational hi,Rational tol) { Optimum o=minimize(p.scale(Rational.of(-1)),q,lo,hi,tol); return new Optimum(o.value.negate(),o.argument,o.exact,o.evidence); }
    static RationalInterval eval(Polynomial p,RationalInterval x) { RationalInterval s=RationalInterval.point(0); for(int j=p.degree();j>=0;j--) s=s.multiply(x).add(RationalInterval.point(p.coefficient(j))); return s; }
}
