package mathematics.analytic;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.ExactLinear;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * F4: time-ordered evolution for a polynomial Hamiltonian H(t)=sum_k H_k t^k (rational matrices).  Dyson terms
 * R_n(t)=int_0^t H(s) R_{n-1}(s) ds (so U = sum_n (-i)^n R_n) and the first three Magnus terms are computed exactly as
 * matrix polynomials in t (iterated integrals of polynomials).  exp(Omega) is compared with the Dyson series through
 * third order in the coupling (an independent algebraic identity).  Truncations carry explicit rigorous remainder
 * bounds on [0,T]; the Magnus convergence hypothesis int||H||<pi is checked with rational bounds.
 */
public final class TimeDependentEvolution implements Serializable {
    private static final long serialVersionUID=1L;
    /** Matrix polynomial in several commuting variables: exponent tuple -> coefficient. */
    static final class MPoly implements java.io.Serializable {
        final int vars,n; final Map<List<Integer>,RationalMatrix> c=new HashMap<>();
        MPoly(int vars,int n) { this.vars=vars; this.n=n; }
        void add(List<Integer> e,RationalMatrix m) { RationalMatrix o=c.get(e); RationalMatrix s=o==null?m:o.add(m); if(s.isZero()) c.remove(e); else c.put(e,s); }
        MPoly plus(MPoly b) { MPoly o=copy(); for(Map.Entry<List<Integer>,RationalMatrix> e:b.c.entrySet()) o.add(e.getKey(),e.getValue()); return o; }
        MPoly scale(Rational q) { MPoly o=new MPoly(vars,n); for(Map.Entry<List<Integer>,RationalMatrix> e:c.entrySet()) o.add(e.getKey(),e.getValue().scale(q)); return o; }
        MPoly times(MPoly b) { MPoly o=new MPoly(vars,n); for(Map.Entry<List<Integer>,RationalMatrix> x:c.entrySet()) for(Map.Entry<List<Integer>,RationalMatrix> y:b.c.entrySet()) { List<Integer> e=new ArrayList<>(); for(int i=0;i<vars;i++) e.add(x.getKey().get(i)+y.getKey().get(i)); o.add(e,x.getValue().multiply(y.getValue())); } return o; }
        MPoly copy() { MPoly o=new MPoly(vars,n); o.c.putAll(c); return o; }
        /** Replace variable v by the integral int_0^{x_u} dx_v (antiderivative in v evaluated at x_v = x_u). */
        MPoly integrate(int v,int u) { MPoly o=new MPoly(vars,n); for(Map.Entry<List<Integer>,RationalMatrix> e:c.entrySet()) { List<Integer> k=new ArrayList<>(e.getKey()); int p=k.get(v)+1; k.set(v,0); k.set(u,k.get(u)+p); o.add(k,e.getValue().scale(Rational.of(1,p))); } return o; }
        /** Variable v renamed to u. */
        MPoly rename(int v,int u) { MPoly o=new MPoly(vars,n); for(Map.Entry<List<Integer>,RationalMatrix> e:c.entrySet()) { List<Integer> k=new ArrayList<>(e.getKey()); int p=k.get(v); k.set(v,0); k.set(u,k.get(u)+p); o.add(k,e.getValue()); } return o; }
        RationalMatrix coefficient(int power) { List<Integer> k=new ArrayList<>(Collections.nCopies(vars,0)); k.set(0,power); RationalMatrix m=c.get(k); return m==null?ExactLinear.zeroMatrix(n,n):m; }
        boolean isZero() { return c.isEmpty(); }
        RationalMatrix evaluate(Rational t) { RationalMatrix s=ExactLinear.zeroMatrix(n,n); for(Map.Entry<List<Integer>,RationalMatrix> e:c.entrySet()) { int d=0; for(int i=1;i<vars;i++) if(e.getKey().get(i)!=0) throw MathFailure.undefined("Not univariate"); d=e.getKey().get(0); s=s.add(e.getValue().scale(t.pow(d))); } return s; }
    }
    private final List<RationalMatrix> coeffs; private final int n;
    public TimeDependentEvolution(List<RationalMatrix> hk) { if(hk.isEmpty()) throw MathFailure.invalid("Empty Hamiltonian"); n=hk.get(0).rows(); for(RationalMatrix m:hk) if(m.rows()!=n||m.columns()!=n) throw MathFailure.invalid("Hamiltonian coefficients must be n x n"); if(n>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Time-dependent evolution supports n<=8"); coeffs=new ArrayList<>(hk); }
    MPoly hamiltonian(int vars,int var) { MPoly p=new MPoly(vars,n); for(int k=0;k<coeffs.size();k++) { List<Integer> e=new ArrayList<>(Collections.nCopies(vars,0)); e.set(var,k); p.add(e,coeffs.get(k)); } return p; }
    /** Real Dyson matrices R_1..R_order (U = sum (-i)^n R_n), each a univariate matrix polynomial in t. */
    List<MPoly> dysonReal(int order) { if(order<0||order>8) throw MathFailure.undefined("Dyson order 0..8"); List<MPoly> out=new ArrayList<>(); MPoly r=new MPoly(2,n); r.add(Arrays.asList(0,0),RationalMatrix.identity(n)); out.add(r);
        for(int k=1;k<=order;k++) { MPoly prev=out.get(k-1).rename(0,1); MPoly integrand=hamiltonian(2,1).times(prev); out.add(integrand.integrate(1,0)); } return out; }
    /** Coefficients (in t) of the real Dyson term R_k, lowest power first, up to its degree. */
    public List<RationalMatrix> dysonTerm(int k) { MPoly p=dysonReal(k).get(k); int deg=0; for(List<Integer> e:p.c.keySet()) deg=Math.max(deg,e.get(0)); List<RationalMatrix> o=new ArrayList<>(); for(int d=0;d<=deg;d++) o.add(p.coefficient(d)); return o; }
    /** Magnus terms as real matrix polynomials M_k with Omega_k = (-i)^k M_k (k=1,2,3). */
    List<MPoly> magnusReal() {
        MPoly m1=hamiltonian(4,1).integrate(1,0);
        MPoly h1=hamiltonian(4,1),h2=hamiltonian(4,2),h3=hamiltonian(4,3);
        MPoly c12=h1.times(h2).plus(h2.times(h1).scale(Rational.of(-1)));
        MPoly m2=c12.integrate(2,1).integrate(1,0).scale(Rational.of(1,2));
        // Omega_3 = 1/6 int_0^t ds1 int_0^s1 ds2 int_0^s2 ds3 ([A1,[A2,A3]] + [A3,[A2,A1]]) with A=-iH: (-i)^3 times the real bracket sum
        MPoly a23=h2.times(h3).plus(h3.times(h2).scale(Rational.of(-1))), a21=h2.times(h1).plus(h1.times(h2).scale(Rational.of(-1)));
        MPoly t1=h1.times(a23).plus(a23.times(h1).scale(Rational.of(-1))), t2=h3.times(a21).plus(a21.times(h3).scale(Rational.of(-1)));
        MPoly m3=t1.plus(t2).integrate(3,2).integrate(2,1).integrate(1,0).scale(Rational.of(1,6));
        return Arrays.asList(m1,m2,m3);
    }
    public List<RationalMatrix> magnusTerm(int k) { if(k<1||k>3) throw MathFailure.undefined("Magnus terms 1..3"); MPoly p=magnusReal().get(k-1); int deg=0; for(List<Integer> e:p.c.keySet()) deg=Math.max(deg,e.get(0)); List<RationalMatrix> o=new ArrayList<>(); for(int d=0;d<=deg;d++) o.add(p.coefficient(d)); return o; }
    /**
     * Independent identity: exp(Omega_1+Omega_2+Omega_3) equals the Dyson series through third order in the coupling.
     * With Omega_k=(-i)^k M_k and D_k=(-i)^k R_k the phases cancel order by order: R_1=M_1, R_2=M_2+M_1^2/2,
     * R_3=M_3+(M_1M_2+M_2M_1)/2+M_1^3/6.
     */
    public TruthValue verifyMagnusAgainstDyson() {
        List<MPoly> r=dysonReal(3),m=magnusReal(); MPoly m1=embed(m.get(0)),m2=embed(m.get(1)),m3=embed(m.get(2));
        if(!r.get(1).plus(m1.scale(Rational.of(-1))).isZero()) return TruthValue.FALSE;
        if(!r.get(2).plus(m2.plus(m1.times(m1).scale(Rational.of(1,2))).scale(Rational.of(-1))).isZero()) return TruthValue.FALSE;
        MPoly rhs=m3.plus(m1.times(m2).plus(m2.times(m1)).scale(Rational.of(1,2))).plus(m1.times(m1).times(m1).scale(Rational.of(1,6)));
        return TruthValue.of(r.get(3).plus(rhs.scale(Rational.of(-1))).isZero());
    }
    MPoly embed(MPoly p) { MPoly o=new MPoly(2,n); for(Map.Entry<List<Integer>,RationalMatrix> e:p.c.entrySet()) { for(int i=1;i<p.vars;i++) if(e.getKey().get(i)!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Non-univariate Magnus term"); o.add(Arrays.asList(e.getKey().get(0),0),e.getValue()); } return o; }
    /** Rational bound M >= sup_{[0,T]} ||H(s)||_inf. */
    public Rational normBound(Rational T) { Rational s=Rational.ZERO; for(int k=0;k<coeffs.size();k++) s=s.add(SymbolicOperatorExponential.infinityNorm(coeffs.get(k)).multiply(T.pow(k))); return s; }
    /** Certified evaluation at t in [0,T]: Dyson partial sum (complex rational matrix) with rigorous entrywise remainder bound. */
    public Object[] certifiedDyson(Rational t,int order) {
        if(t.signum()<0) throw MathFailure.undefined("t must be nonnegative"); List<MPoly> r=dysonReal(order); RationalMatrix re=ExactLinear.zeroMatrix(n,n),im=ExactLinear.zeroMatrix(n,n);
        for(int k=0;k<=order;k++) { RationalMatrix v=r.get(k).evaluate(t); switch(k%4){ case 0: re=re.add(v); break; case 1: im=im.subtract(v); break; case 2: re=re.subtract(v); break; default: im=im.add(v); } }
        Rational x=normBound(t).multiply(t),term=Rational.ONE; for(int k=1;k<=order+1;k++) term=term.multiply(x).divide(Rational.of(k));
        Rational bound=term.multiply(RationalInterval.exp(x,30).hi);
        return new Object[]{new ComplexRationalMatrix(re,im),Evidence.approximation("time-ordered exponential on [0,t]",bound).truncation(order).certificate("remainder <= (Mt)^{K+1}/(K+1)! exp(Mt), M=sup||H||_inf")};
    }
    /** Magnus convergence hypothesis int_0^T ||H||_2 < pi, checked with ||.||_2 <= sqrt(||.||_1 ||.||_inf) and pi > 333/106. */
    public Evidence magnusConvergence(Rational T) {
        Rational s=Rational.ZERO; for(int k=0;k<coeffs.size();k++) { Rational n1=SymbolicOperatorExponential.infinityNorm(coeffs.get(k).transpose()),ni=SymbolicOperatorExponential.infinityNorm(coeffs.get(k)); s=s.add(RationalInterval.sqrt(n1.multiply(ni),40).hi.multiply(T.pow(k+1)).divide(Rational.of(k+1))); }
        Evidence e=Evidence.of(MathStatus.FORMAL,"Magnus series on [0,"+T+"]").truncation(3);
        if(s.compareTo(RationalInterval.PI.lo)<0) return e.status(MathStatus.CERTIFIED_WITH_HYPOTHESES).certificate("int_0^T ||H||_2 <= "+s+" < pi").hypothesis("Moan-Niesen: Magnus series converges when int||H||_2 < pi");
        return e.status(MathStatus.UNKNOWN).obligation("Convergence criterion int||H||_2<pi not established (bound "+s+")");
    }
}
