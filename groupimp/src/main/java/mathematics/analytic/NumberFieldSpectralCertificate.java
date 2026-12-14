package mathematics.analytic;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.structures.NumberFieldElement;

import java.util.*;

/**
 * Session 58 (T1398-T1401): graded Clifford modules and finite real/complex spectral-triple compatibility over an exact number field K, extending the
 * rational {@code FiniteRealSpectralTriple} and the Gaussian {@code FiniteComplexRealStructure} (same KO sign convention) to matrices over K
 * ({@link NumberFieldMatrix}). No floating point is used.
 *
 * <p><b>Conventions.</b> The Hilbert form is a supplied invertible symmetric matrix h over K (h = 1 for the standard form). An optional involutive
 * automorphism sigma of K (given as the image of the generator; identity when null) is the "complex conjugation": X^dagger = h^-1 sigma(X)^T h. A real
 * structure is J = U o sigma (antilinear when sigma is nontrivial, LINEAR when sigma is the identity: then J is only a real-linear operator and no
 * antiunitary interpretation is made). KO signs (Connes, KO dimension mod 8): epsilon = (1,1,-1,-1,-1,-1,1,1), epsilon' = (1,-1,1,1,1,-1,1,1),
 * epsilon'' = +1 for KO = 0, 4 and -1 for KO = 2, 6 (even case only): J^2 = epsilon, J D = epsilon' D J, J Gamma = epsilon'' Gamma J. Opposite action
 * b^o = J b^dagger J^-1; order zero [a, b^o] = 0, first order [[D, a], b^o] = 0.</p>
 */
public final class NumberFieldSpectralCertificate {
    private NumberFieldSpectralCertificate() {}
    public static final int[] EPS={1,1,-1,-1,-1,-1,1,1}, EPS_D={1,-1,1,1,1,-1,1,1}, EPS_G={1,0,-1,0,1,0,-1,0};
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static NumberFieldMatrix sig(NumberFieldMatrix x,NumberFieldElement s) { return s==null?x:x.conjugate(s); }
    /** X^dagger = h^-1 sigma(X)^T h. */
    public static NumberFieldMatrix adjoint(NumberFieldMatrix x,NumberFieldMatrix h,NumberFieldMatrix hInv,NumberFieldElement s) { return hInv.multiply(sig(x,s).transpose()).multiply(h); }
    static void checkSigma(NumberFieldElement.Field k,NumberFieldElement s) {
        if(s==null) return; if(!s.field().equals(k)) throw MathFailure.invalid("Conjugation must be an automorphism of the same field");
        if(!NumberFieldElement.evaluate(k.modulus(),s).isZero()) throw MathFailure.invalid("Conjugation image is not a root of the modulus: not an automorphism");
        if(!NumberFieldElement.image(s,s).equals(k.generator())) throw MathFailure.invalid("Conjugation must be an involution (sigma^2 = id)");
    }
    static NumberFieldMatrix id(NumberFieldElement.Field k,int n) { return NumberFieldMatrix.identity(k,n); }

    /**
     * Clifford relations gamma_i gamma_j + gamma_j gamma_i = 2 g_ij 1 over K for a supplied rational symmetric g. Row (8 columns): [#generators, represented
     * module dimension n, flag(all relations), #failing ordered pairs, flag(generators K-linearly independent), dimension 2^k of the regular representation,
     * flag(n != 2^k: a genuine represented module, not the regular one), flag(chirality element omega = gamma_1...gamma_k (k even) squares to a nonzero scalar and
     * anticommutes with every gamma_i)].
     */
    public static RationalMatrix clifford(List<NumberFieldMatrix> gam,RationalMatrix g) {
        int k=gam.size(); if(k==0) throw MathFailure.invalid("No Clifford generators"); if(g.rows()!=k||g.columns()!=k) throw MathFailure.invalid("Metric must be k x k");
        for(int i=0;i<k;i++) for(int j=0;j<k;j++) if(!g.get(i,j).equals(g.get(j,i))) throw MathFailure.invalid("Clifford metric must be symmetric");
        NumberFieldElement.Field K=gam.get(0).field(); int n=gam.get(0).rows(); NumberFieldMatrix I=id(K,n); int fails=0;
        for(NumberFieldMatrix x:gam) if(!x.field().equals(K)||x.rows()!=n||x.columns()!=n) throw MathFailure.invalid("Generators must share field and size");
        for(int i=0;i<k;i++) for(int j=0;j<k;j++) if(!gam.get(i).anticommutator(gam.get(j)).equals(I.scale(K.constant(g.get(i,j).multiply(Rational.of(2)))))) fails++;
        NumberFieldElement[][] flat=new NumberFieldElement[n*n][k]; for(int t=0;t<k;t++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) flat[i*n+j][t]=gam.get(t).get(i,j);
        boolean indep=new NumberFieldMatrix(K,flat).rank()==k;
        boolean chir=false; if(k%2==0) { NumberFieldMatrix w=I; for(NumberFieldMatrix x:gam) w=w.multiply(x); NumberFieldMatrix w2=w.multiply(w); NumberFieldElement c=w2.get(0,0);
            chir=!c.isZero()&&w2.equals(I.scale(c)); for(NumberFieldMatrix x:gam) chir&=w.anticommutator(x).isZero(); }
        long reg=1L<<Math.min(k,40);
        return new RationalMatrix(new Rational[][]{{Rational.of(k),Rational.of(n),fl(fails==0),Rational.of(fails),fl(indep),Rational.of(reg),fl(n!=reg),fl(chir)}});
    }

    /**
     * Even/odd finite spectral-triple compatibility over K. Inputs: D, grading Gamma (null: odd), Hilbert form h, conjugation sigma (null: identity), algebra
     * generators a_i. Rows (8 columns):
     * <pre>
     * 0: [n, #generators, flag(h symmetric and invertible), flag(D^dagger = D), flag(Gamma^2 = 1, Gamma^dagger = Gamma) (1 if odd), flag({Gamma, D} = 0) (1 if odd),
     *     flag([Gamma, a] = 0 for all a) (1 if odd), flag(generators closed under dagger up to span of generators and their products of length 2)]
     * </pre>
     */
    public static RationalMatrix triple(NumberFieldMatrix D,NumberFieldMatrix G,NumberFieldMatrix h,NumberFieldElement s,List<NumberFieldMatrix> alg) {
        NumberFieldElement.Field K=D.field(); int n=D.rows(); checkSigma(K,s); NumberFieldMatrix I=id(K,n);
        for(NumberFieldMatrix x:alg) if(!x.field().equals(K)||x.rows()!=n) throw MathFailure.invalid("Algebra generators must share field and size with D");
        if(!h.field().equals(K)||(G!=null&&!G.field().equals(K))) throw MathFailure.invalid("All data must be over the same field");
        boolean hs=h.equals(sig(h,s).transpose())&&!h.determinant().isZero(); NumberFieldMatrix hi=h.inverse();
        boolean dsa=adjoint(D,h,hi,s).equals(D);
        boolean gOk=true, gd=true, ga=true; if(G!=null) { gOk=G.multiply(G).equals(I)&&adjoint(G,h,hi,s).equals(G); gd=G.anticommutator(D).isZero(); for(NumberFieldMatrix a:alg) ga&=G.commutator(a).isZero(); }
        List<NumberFieldMatrix> span=new ArrayList<>(alg); for(NumberFieldMatrix a:alg) for(NumberFieldMatrix b:alg) span.add(a.multiply(b)); span.add(I);
        boolean star=true; int base=rankOf(span,K,n); for(NumberFieldMatrix a:alg) { List<NumberFieldMatrix> t=new ArrayList<>(span); t.add(adjoint(a,h,hi,s)); star&=rankOf(t,K,n)==base; }
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(alg.size()),fl(hs),fl(dsa),fl(gOk),fl(gd),fl(ga),fl(star)}});
    }
    static int rankOf(List<NumberFieldMatrix> xs,NumberFieldElement.Field K,int n) {
        NumberFieldElement[][] flat=new NumberFieldElement[xs.size()][n*n]; for(int t=0;t<xs.size();t++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) flat[t][i*n+j]=xs.get(t).get(i,j);
        return new NumberFieldMatrix(K,flat).transpose().rank();
    }

    /**
     * Real structure J = U o sigma with the KO-sign table. Row 0 (8 columns): [KO, flag(antilinear: sigma nontrivial), flag(U unitary: U^dagger U = 1),
     * flag(J^2 = epsilon), flag(J D = epsilon' D J), flag(J Gamma = epsilon'' Gamma J) (1 if odd), flag(order zero), flag(first order)];
     * row 1: [J^2 scalar c (U sigma(U) = c 1; 0 if not scalar; as rational if c in Q, else its trace), flag(J D = +D J), flag(J D = -D J), flag(J Gamma = +Gamma J),
     * flag(J Gamma = -Gamma J), #failing order-zero pairs, #failing first-order pairs, flag(all KO conditions for the supplied KO dimension)].
     */
    public static RationalMatrix realStructure(int ko,NumberFieldMatrix U,NumberFieldElement s,NumberFieldMatrix D,NumberFieldMatrix G,NumberFieldMatrix h,List<NumberFieldMatrix> alg) {
        if(ko<0||ko>7) throw MathFailure.invalid("KO dimension must be 0..7"); NumberFieldElement.Field K=U.field(); int n=U.rows(); checkSigma(K,s);
        if((ko%2==0)!=(G!=null)) throw MathFailure.invalid("Even KO dimension requires a grading and odd KO dimension forbids one");
        NumberFieldMatrix I=id(K,n), hi=h.inverse(); boolean anti=s!=null&&!s.equals(K.generator());
        boolean unitary=adjoint(U,h,hi,s).multiply(U).equals(I);
        NumberFieldMatrix J2=U.multiply(sig(U,s)); NumberFieldElement c=J2.get(0,0); boolean scal=J2.equals(I.scale(c));
        boolean j2=J2.equals(I.scale(K.constant(Rational.of(EPS[ko]))));
        NumberFieldMatrix JD=U.multiply(sig(D,s)), DJ=D.multiply(U); boolean jdp=JD.equals(DJ), jdm=JD.add(DJ).isZero(); boolean jd=EPS_D[ko]==1?jdp:jdm;
        boolean jgp=false,jgm=false,jg=true; if(G!=null) { NumberFieldMatrix JG=U.multiply(sig(G,s)), GJ=G.multiply(U); jgp=JG.equals(GJ); jgm=JG.add(GJ).isZero(); jg=EPS_G[ko]==1?jgp:jgm; }
        NumberFieldMatrix Ui=U.inverse(); int f0=0,f1=0;
        for(NumberFieldMatrix a:alg) for(NumberFieldMatrix b:alg) { NumberFieldMatrix bo=U.multiply(sig(adjoint(b,h,hi,s),s)).multiply(Ui); if(!a.commutator(bo).isZero()) f0++; if(!D.commutator(a).commutator(bo).isZero()) f1++; }
        Rational cv=!scal?Rational.ZERO:(c.isRational()?c.coordinates().get(0):c.trace());
        boolean all=unitary&&j2&&jd&&jg&&f0==0&&f1==0;
        return new RationalMatrix(new Rational[][]{{Rational.of(ko),fl(anti),fl(unitary),fl(j2),fl(jd),fl(jg),fl(f0==0),fl(f1==0)},{cv,fl(jdp),fl(jdm),fl(jgp),fl(jgm),Rational.of(f0),Rational.of(f1),fl(all)}});
    }
    /** For J = U o sigma (sigma involutive), J X J^-1 = U sigma(X) U^-1 (used for the opposite action b^o = J b^dagger J^-1). */
    public static NumberFieldMatrix conjugateByJ(NumberFieldMatrix U,NumberFieldElement s,NumberFieldMatrix x) { return U.multiply(sig(x,s)).multiply(U.inverse()); }
}
