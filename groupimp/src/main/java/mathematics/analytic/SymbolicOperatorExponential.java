package mathematics.analytic;

import mathematics.calculus.Polynomial;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * F4: exact symbolic operator exponential U(t)=exp(-itH) of a rational matrix H (n<=12).  With the exact
 * Jordan-Chevalley decomposition H=S+N and, for every rational irreducible factor p of the minimal polynomial of S,
 * the spectral idempotent E_theta in M_n(Q[theta]/(p)) of a root theta, the closed form is the finite conjugate sum
 * <pre>U(t) = sum_p sum_{sigma:K_p->C} sigma( exp(-i t theta) E_theta sum_{k<m} (-i t)^k N^k / k! )</pre>
 * Nothing is evaluated numerically: exp(-i t theta) stays a symbolic factor with algebraic frequency theta.  The defining
 * identities are verified exactly in M_n(K_p) (idempotent, eigen-relation, completeness, commutation, nilpotency), from
 * which U(0)=I, U(t)U(s)=U(t+s) and i dU/dt = HU follow; unitarity is decided exactly (H symmetric).  A certified
 * numerical evaluation (Taylor partial sum plus rigorous remainder) is available as a separately labelled operation.
 */
public final class SymbolicOperatorExponential implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class SpectralTerm implements Serializable {
        private static final long serialVersionUID=1L;
        public final Polynomial factor; public final NumberFieldElement.Field field; public final NumberFieldMatrix idempotent; public final RationalMatrix primaryProjection;
        SpectralTerm(Polynomial f,NumberFieldElement.Field k,NumberFieldMatrix e,RationalMatrix p) { factor=f; field=k; idempotent=e; primaryProjection=p; }
        public NumberFieldElement frequency() { return field.generator(); }
    }
    private final RationalMatrix h,s,nil; private final int nilpotency; private final List<SpectralTerm> terms; private final Evidence evidence;
    private SymbolicOperatorExponential(RationalMatrix h,RationalMatrix s,RationalMatrix nil,int m,List<SpectralTerm> terms,Evidence e) { this.h=h; this.s=s; this.nil=nil; nilpotency=m; this.terms=Collections.unmodifiableList(terms); evidence=e; }

    public static SymbolicOperatorExponential of(RationalMatrix h) {
        int n=h.rows(); if(n!=h.columns()) throw MathFailure.undefined("Hamiltonian must be square"); if(n>MatrixAlgebraStructure.MAX_SIZE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Symbolic exponentials support n<=12");
        RationalMatrix[] jc=MatrixAlgebraStructure.jordanChevalley(h); RationalMatrix s=jc[0],nil=jc[1];
        int m=1; RationalMatrix p=nil; while(!p.isZero()) { p=p.multiply(nil); m++; if(m>n+1) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Nilpotent part is not nilpotent"); }
        Polynomial q=s.minimalPolynomial().monic(); List<SpectralTerm> terms=new ArrayList<>(); Evidence ev=Evidence.of(MathStatus.EXACT_SYMBOLIC,"M_"+n+"(Q) with algebraic frequencies in number fields K_p");
        for(Polynomial f:PolynomialFactorization.factor(q)) {
            f=f.monic(); if(f.degree()>NumberFieldElement.MAX_DEGREE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Spectral factor degree exceeds 24");
            NumberFieldElement.Field k=new NumberFieldElement.Field(f); NumberFieldElement theta=k.generator();
            // h_theta(x) = q(x)/(x - theta) over K by synthetic division; E = h_theta(S)/q'(theta)
            int d=q.degree(); NumberFieldElement[] c=new NumberFieldElement[d]; NumberFieldElement carry=k.constant(Rational.ZERO);
            for(int i=d;i>=1;i--) { carry=carry.multiply(theta).add(k.constant(q.coefficient(i))); c[i-1]=carry; }
            NumberFieldElement rem=carry.multiply(theta).add(k.constant(q.coefficient(0))); if(!rem.isZero()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"theta is not a root of the minimal polynomial");
            NumberFieldElement denom=NumberFieldElement.evaluate(q.derivative(),theta); if(denom.isZero()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Minimal polynomial of S is not squarefree");
            NumberFieldMatrix e=NumberFieldMatrix.evaluate(Arrays.asList(c),s).scale(denom.inverse());
            terms.add(new SpectralTerm(f,k,e,e.traceToRationals()));
        }
        // exact certificates
        NumberFieldMatrix.class.getName();
        RationalMatrix total=ExactLinear.zeroMatrix(n,n); for(SpectralTerm t:terms) total=total.add(t.primaryProjection);
        if(!total.equals(RationalMatrix.identity(n))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Completeness sum_p Tr E_p = I failed");
        ev=ev.certificate("completeness: sum_p Tr_{K_p/Q} E_theta = I");
        for(SpectralTerm t:terms) {
            NumberFieldMatrix e=t.idempotent,sk=NumberFieldMatrix.of(t.field,s),nk=NumberFieldMatrix.of(t.field,nil);
            if(!e.multiply(e).equals(e)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"E^2=E failed");
            if(!sk.multiply(e).equals(e.scale(t.frequency()))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"S E = theta E failed");
            if(!nk.multiply(e).equals(e.multiply(nk))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"N E = E N failed");
            if(!e.multiply(NumberFieldMatrix.of(t.field,t.primaryProjection)).equals(e)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"E Pi_p = E failed");
        }
        for(SpectralTerm a:terms) for(SpectralTerm b:terms) { RationalMatrix pr=a.primaryProjection.multiply(b.primaryProjection); if(!pr.equals(a==b?a.primaryProjection:ExactLinear.zeroMatrix(n,n))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Primary projections are not orthogonal idempotents"); }
        ev=ev.certificate("E_theta^2=E_theta, S E_theta=theta E_theta, [N,E_theta]=0, E_theta Pi_p = E_theta, Pi_p Pi_q = delta_pq Pi_p (all exact in M_n(K_p) / M_n(Q))");
        if(!s.add(nil).equals(h)||!s.multiply(nil).equals(nil.multiply(s))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Jordan-Chevalley certificate failed");
        ev=ev.certificate("H=S+N, [S,N]=0, N^"+m+"=0 (exact)").hypothesis("Galois conjugates of E_theta are orthogonal: (theta-theta')E E'=0 follows from S E=theta E and E a polynomial in S");
        return new SymbolicOperatorExponential(h,s,nil,m,terms,ev);
    }
    public RationalMatrix hamiltonian() { return h; }
    public RationalMatrix semisimplePart() { return s; }
    public RationalMatrix nilpotentPart() { return nil; }
    public int nilpotencyIndex() { return nilpotency; }
    public List<SpectralTerm> terms() { return terms; }
    public Evidence evidence() { return evidence; }
    /** Number of distinct exponential frequencies e^{-i t theta} (sum of the factor degrees). */
    public int frequencyCount() { int c=0; for(SpectralTerm t:terms) c+=t.field.degree(); return c; }
    /** Exact value U(0) = sum_p Tr E_p (must be the identity). */
    public RationalMatrix atZero() { RationalMatrix r=ExactLinear.zeroMatrix(h.rows(),h.rows()); for(SpectralTerm t:terms) r=r.add(t.primaryProjection); return r; }
    /** Coefficient of t^k in the matrix polynomial P_theta(t) = E sum_{k<m} (-i t)^k N^k/k!, as (real,imag) K-matrices. */
    NumberFieldMatrix[] coefficient(SpectralTerm t,int k) {
        int n=h.rows(); NumberFieldMatrix z=NumberFieldMatrix.zero(t.field,n,n); if(k>=nilpotency) return new NumberFieldMatrix[]{z,z};
        BigInteger f=BigInteger.ONE; for(int i=2;i<=k;i++) f=f.multiply(BigInteger.valueOf(i));
        NumberFieldMatrix base=t.idempotent.multiply(NumberFieldMatrix.of(t.field,nil.pow(BigInteger.valueOf(k)))).scale(t.field.constant(new Rational(BigInteger.ONE,f)));
        switch(k%4) { case 0: return new NumberFieldMatrix[]{base,z}; case 1: return new NumberFieldMatrix[]{z,base.scale(t.field.constant(Rational.of(-1)))}; case 2: return new NumberFieldMatrix[]{base.scale(t.field.constant(Rational.of(-1))),z}; default: return new NumberFieldMatrix[]{z,base}; }
    }
    /** Exact symbolic check of i dU/dt = H U, coefficientwise in t for every frequency theta. */
    public TruthValue verifySchrodinger() {
        for(SpectralTerm t:terms) { NumberFieldMatrix hk=NumberFieldMatrix.of(t.field,h); NumberFieldElement th=t.frequency();
            for(int k=0;k<=nilpotency;k++) { NumberFieldMatrix[] pk=coefficient(t,k),pk1=coefficient(t,k+1);
                // i d/dt[e^{-i t th} P] = e^{-i t th}( th P + i P' ): coefficient th*P_k + i*(k+1)*P_{k+1}
                NumberFieldElement kk=t.field.constant(Rational.of(k+1));
                NumberFieldMatrix re=pk[0].scale(th).subtract(pk1[1].scale(kk)), im=pk[1].scale(th).add(pk1[0].scale(kk));
                if(!re.equals(hk.multiply(pk[0]))||!im.equals(hk.multiply(pk[1]))) return TruthValue.FALSE; } }
        return TruthValue.TRUE;
    }
    /** Exact check of U(t)U(s)=U(t+s): same-frequency bivariate identity P(t)P(s)=P(t+s) plus orthogonality certificates. */
    public TruthValue verifyGroupLaw() {
        for(SpectralTerm t:terms) for(int a=0;a<2*nilpotency;a++) for(int b=0;a+b<2*nilpotency;b++) {
            // coefficient of t^a s^b: left = P_a P_b ; right = binom(a+b,a) P_{a+b}
            NumberFieldMatrix[] x=coefficient(t,a),y=coefficient(t,b),z=coefficient(t,a+b);
            NumberFieldMatrix lr=x[0].multiply(y[0]).subtract(x[1].multiply(y[1])), li=x[0].multiply(y[1]).add(x[1].multiply(y[0]));
            NumberFieldElement bin=t.field.constant(Rational.of(binomial(a+b,a)));
            if(!lr.equals(z[0].scale(bin))||!li.equals(z[1].scale(bin))) return TruthValue.FALSE; }
        return TruthValue.TRUE;
    }
    static long binomial(int n,int k) { long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    /** Unitarity of U(t) for all real t holds iff H is Hermitian (here: symmetric, as H is real); decided exactly. */
    public TruthValue unitary() { return TruthValue.of(h.equals(h.transpose())); }
    /** Eigenvectors of S over K_p for the root theta of the given term (secondary item: eigenvectors over number fields). */
    public List<NumberFieldElement[]> eigenvectors(int term) { SpectralTerm t=terms.get(term); NumberFieldMatrix a=NumberFieldMatrix.of(t.field,s).subtract(NumberFieldMatrix.identity(t.field,h.rows()).scale(t.frequency())); return a.kernel(); }
    /** Formal series coefficients (-iH)^k/k!, k<=order, as complex rational matrices (status FORMAL unless H is nilpotent). */
    public static List<ComplexRationalMatrix> formalSeries(RationalMatrix h,int order) {
        if(order<0||order>64) throw MathFailure.undefined("Formal order 0..64"); List<ComplexRationalMatrix> out=new ArrayList<>(); RationalMatrix p=RationalMatrix.identity(h.rows()); BigInteger f=BigInteger.ONE; int n=h.rows();
        for(int k=0;k<=order;k++) { if(k>0) { p=p.multiply(h); f=f.multiply(BigInteger.valueOf(k)); } RationalMatrix c=p.scale(new Rational(BigInteger.ONE,f)); RationalMatrix z=ExactLinear.zeroMatrix(n,n);
            switch(k%4) { case 0: out.add(new ComplexRationalMatrix(c,z)); break; case 1: out.add(new ComplexRationalMatrix(z,c.scale(Rational.of(-1)))); break; case 2: out.add(new ComplexRationalMatrix(c.scale(Rational.of(-1)),z)); break; default: out.add(new ComplexRationalMatrix(z,c)); } }
        return out;
    }
    public static Evidence formalSeriesEvidence(RationalMatrix h,int order) { int n=h.rows(); RationalMatrix p=h.pow(BigInteger.valueOf(n)); boolean nilp=p.isZero();
        if(nilp&&order>=n-1) return Evidence.of(MathStatus.EXACT_SYMBOLIC,"M_n(Q(i))").certificate("H^"+n+"=0: the exponential series terminates").truncation(order);
        return Evidence.of(MathStatus.FORMAL,"M_n(Q(i))[[t]]").truncation(order).obligation("Formal power series in t truncated at order "+order+"; no convergence or numerical claim"); }
    /** Infinity-norm (max absolute row sum), a submultiplicative norm bounding every entry. */
    public static Rational infinityNorm(RationalMatrix a) { Rational best=Rational.ZERO; for(int i=0;i<a.rows();i++) { Rational s=Rational.ZERO; for(int j=0;j<a.columns();j++) s=s.add(abs(a.get(i,j))); if(s.compareTo(best)>0) best=s; } return best; }
    static Rational abs(Rational q) { return q.signum()<0?q.negate():q; }
    /** Certified evaluation at rational t: Taylor partial sum of order K and an entrywise rigorous remainder bound. */
    public static Object[] certifiedEvaluation(RationalMatrix h,Rational t,int order) {
        List<ComplexRationalMatrix> c=formalSeries(h,order); ComplexRationalMatrix sum=ComplexRationalMatrix.zero(h.rows(),h.rows()); Rational tp=Rational.ONE;
        for(int k=0;k<=order;k++) { sum=sum.add(c.get(k).scale(tp)); tp=tp.multiply(t); }
        Rational x=infinityNorm(h).multiply(abs(t)); Rational term=Rational.ONE; for(int k=1;k<=order+1;k++) term=term.multiply(x).divide(Rational.of(k));
        Rational bound=term.multiply(RationalInterval.exp(x,30).hi);
        return new Object[]{sum,Evidence.approximation("Q(i)-rational enclosure",bound).truncation(order).certificate("|entry error| <= ||tH||^{K+1}/(K+1)! exp(||tH||) in the induced infinity norm")};
    }
}
