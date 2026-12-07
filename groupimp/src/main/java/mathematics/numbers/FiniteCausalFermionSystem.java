package mathematics.numbers;

import mathematics.linear.RationalMatrix;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * A finite causal fermion system in the sense of Finster, restricted to the exactly
 * computable case of 2x2 real symmetric operators with spin dimension n = 1.
 *
 * <p>Definition used (Finster): a causal fermion system is a triple (H, F, rho) where F
 * consists of self-adjoint finite-rank operators with at most n positive and n negative
 * eigenvalues, rho is a positive measure, and the causal Lagrangian is</p>
 * <pre>
 *   L(x,y) = |(xy)^2| - (1/(2n)) |xy|^2
 *          = (1/(4n)) sum_{i,j} (|lambda_i| - |lambda_j|)^2,
 * </pre>
 * <p>with lambda_i the non-trivial eigenvalues of xy, and the causal action is the
 * double integral of L against rho.</p>
 *
 * <p><b>Why 2x2 is enough for exact arithmetic.</b> For 2x2 operators, xy has trace T
 * and determinant D, and its eigenvalues are (T +/- sqrt(T^2-4D))/2. If T^2-4D &lt; 0 the
 * eigenvalues are complex conjugates and have equal modulus; if D &gt;= 0 the two moduli
 * differ by sqrt(T^2-4D); if D &lt; 0 the eigenvalues have opposite signs and the moduli
 * differ by |T|. Therefore, for n = 1,</p>
 * <pre>
 *   L = 0                          if T^2 - 4D &lt; 0,
 *     = (T^2 - 4D)/2               if T^2 - 4D &gt;= 0 and D &gt;= 0,
 *     = T^2/2                      if D &lt; 0.
 * </pre>
 * <p>This is exact rational arithmetic. The causal classification is derived from the
 * same data: spacelike separation is exactly the vanishing of L; timelike separation is
 * L &gt; 0. With 2x2 operators lightlike separation cannot occur, because a complex
 * conjugate pair always has equal modulus. That limitation is recorded rather than
 * hidden.</p>
 */
public final class FiniteCausalFermionSystem implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final FiniteCausalFermionSystem MODEL = example();

    private final int spinDimension;
    private final List<RationalMatrix> operators;
    private final List<Rational> weights;

    private FiniteCausalFermionSystem(int spinDimension, List<RationalMatrix> operators,
            List<Rational> weights) {
        this.spinDimension = spinDimension;
        this.operators = Collections.unmodifiableList(operators);
        this.weights = Collections.unmodifiableList(weights);
    }

    public static FiniteCausalFermionSystem model() { return MODEL; }

    public static FiniteCausalFermionSystem of(List<RationalMatrix> operators, List<Rational> weights) {
        if (operators.isEmpty()) throw new IllegalArgumentException("at least one operator is required");
        if (operators.size() != weights.size()) {
            throw new IllegalArgumentException("one weight per operator is required");
        }
        List<RationalMatrix> copy = new ArrayList<RationalMatrix>(operators);
        List<Rational> weightCopy = new ArrayList<Rational>(weights);
        Rational total = Rational.ZERO;
        for (Rational weight : weightCopy) {
            if (weight.signum() < 0) throw new IllegalArgumentException("weights must be non-negative");
            total = total.add(weight);
        }
        if (total.signum() == 0) throw new IllegalArgumentException("total weight must be positive");
        int spin = 1;
        for (RationalMatrix operator : copy) {
            if (operator.rows() != 2 || operator.columns() != 2) {
                throw new IllegalArgumentException("the exact implementation is restricted to 2x2 operators");
            }
            if (!operator.equals(operator.transpose())) {
                throw new IllegalArgumentException("causal fermion operators must be self-adjoint");
            }
            Rational trace = operator.trace();
            Rational determinant = operator.determinant();
            // At most one positive and one negative eigenvalue. For a symmetric 2x2
            // matrix with det <= 0 this holds; det > 0 would require two eigenvalues
            // of the same sign unless the matrix is zero.
            if (determinant.signum() > 0) {
                throw new IllegalArgumentException("operator violates spin dimension n = 1: det > 0");
            }
            if (trace.signum() != 0 && determinant.signum() > 0) {
                throw new IllegalArgumentException("operator violates spin dimension n = 1");
            }
        }
        return new FiniteCausalFermionSystem(spin, copy, weightCopy);
    }

    public int spinDimension() { return spinDimension; }
    public List<RationalMatrix> operators() { return operators; }
    public List<Rational> weights() { return weights; }
    public int size() { return operators.size(); }

    public RationalMatrix operator(int index) { return operators.get(index); }
    public Rational weight(int index) { return weights.get(index); }

    /** Exact causal Lagrangian L(x_i,x_j) for n = 1. */
    public Rational lagrangian(int i, int j) {
        RationalMatrix product = operators.get(i).multiply(operators.get(j));
        Rational trace = product.trace();
        Rational determinant = product.determinant();
        Rational discriminant = trace.multiply(trace)
                .add(determinant.multiply(Rational.of(4)).negate());
        if (discriminant.signum() < 0) return Rational.ZERO;
        if (determinant.signum() >= 0) {
            return discriminant.divide(Rational.of(2));
        }
        return trace.multiply(trace).divide(Rational.of(2));
    }

    /**
     * Sum of |lambda|^2 over the two eigenvalues of xy, i.e. Tr(|(xy)^2|).
     *
     * <p>For a 2x2 matrix with trace T and determinant D the eigenvalues are real when
     * T^2 - 4D &gt;= 0, and then the sum of squared moduli is T^2 - 2D. When
     * T^2 - 4D &lt; 0 the eigenvalues are a complex conjugate pair lambda, conj(lambda)
     * with |lambda|^2 = D, so the sum is 2D. Using T^2 - 2D in that branch would give
     * a negative and therefore meaningless value.</p>
     */
    public Rational spectralWeightSquared(int i, int j) {
        RationalMatrix product = operators.get(i).multiply(operators.get(j));
        Rational trace = product.trace();
        Rational determinant = product.determinant();
        Rational discriminant = trace.multiply(trace)
                .add(determinant.multiply(Rational.of(4)).negate());
        if (discriminant.signum() < 0) return determinant.multiply(Rational.of(2));
        return trace.multiply(trace).add(determinant.multiply(Rational.of(2)).negate());
    }

    /** Square of the spectral weight |xy|: (sum_a |lambda_a|)^2.
     * Distinct from spectralWeightSquared(), which retains the legacy sum of
     * squared moduli |(xy)^2|. For valid n=1 support det(xy)>=0.
     */
    public Rational spectralWeightSumSquared(int i, int j) {
        RationalMatrix product = operators.get(i).multiply(operators.get(j));
        Rational traceSquared = product.trace().pow(2);
        Rational determinant = product.determinant();
        Rational discriminant = traceSquared.subtract(determinant.multiply(Rational.of(4)));
        if (discriminant.signum() < 0) return determinant.multiply(Rational.of(4));
        if (determinant.signum() < 0) return discriminant;
        return traceSquared;
    }

    /** The causal action for the discrete measure rho = sum_i w_i delta_{x_i}. */
    public Rational action() {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                sum = sum.add(weights.get(i).multiply(weights.get(j)).multiply(lagrangian(i, j)));
            }
        }
        return sum;
    }

    /** The boundedness functional T(rho) = sum_ij w_i w_j |x_i x_j|^2. */
    public Rational boundednessFunctional() {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                sum = sum.add(weights.get(i).multiply(weights.get(j)).multiply(spectralWeightSumSquared(i, j)));
            }
        }
        return sum;
    }

    /** The trace constraint integrand sum_i w_i tr(x_i). */
    public Rational traceConstraintValue() {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < size(); i++) sum = sum.add(weights.get(i).multiply(operators.get(i).trace()));
        return sum;
    }

    /** Exact PSD rank<=1 moment lower bound; see RANK_ONE_MINIMUM_AND_EL_055.md.
     * Columns: V,T,M,S,lower,traceVarianceGap,firstMomentGap,isotropyGap,residual.
     * Zero-mass atoms do not restrict the measure's support subclass.
     */
    public RationalMatrix rankOneMomentCertificate() {
        Rational v=Rational.ZERO,t=Rational.ZERO,mass2=Rational.ZERO;
        Rational m1=Rational.ZERO,m2=Rational.ZERO,q11=Rational.ZERO,q12=Rational.ZERO,q22=Rational.ZERO;
        for(int i=0;i<size();i++) {
            Rational w=weight(i); if(w.signum()==0) continue;
            RationalMatrix x=operator(i); Rational ti=x.trace();
            if(x.determinant().signum()!=0 || ti.signum()<0)
                throw mathematics.core.MathFailure.invalid("Certificate requires PSD rank<=1 positive-weight support");
            Rational a=x.get(0,0).subtract(x.get(1,1)),b=x.get(0,1).multiply(Rational.of(2));
            v=v.add(w); t=t.add(w.multiply(ti)); mass2=mass2.add(w.multiply(ti.pow(2)));
            m1=m1.add(w.multiply(ti).multiply(a)); m2=m2.add(w.multiply(ti).multiply(b));
            q11=q11.add(w.multiply(a.pow(2))); q12=q12.add(w.multiply(a).multiply(b)); q22=q22.add(w.multiply(b.pow(2)));
        }
        Rational lower=t.pow(4).divide(v.pow(2)).multiply(Rational.of(3,16));
        Rational variance=mass2.pow(2).subtract(t.pow(4).divide(v.pow(2))).multiply(Rational.of(3,16));
        Rational mean=m1.pow(2).add(m2.pow(2)).divide(Rational.of(4));
        Rational half=mass2.divide(Rational.of(2));
        Rational iso=q11.subtract(half).pow(2).add(q22.subtract(half).pow(2)).add(q12.pow(2).multiply(Rational.of(2))).divide(Rational.of(8));
        Rational s=action(),residual=s.subtract(lower).subtract(variance).subtract(mean).subtract(iso);
        if(residual.signum()!=0 || variance.signum()<0 || mean.signum()<0 || iso.signum()<0)
            throw new IllegalStateException("Rank-one moment identity failed");
        return new RationalMatrix(new Rational[][]{{v,t,mass2,s,lower,variance,mean,iso,residual}});
    }

    /** Four rational noncommuting projectors attain the real rank-one bound.
     * V>0,T>=0; this does NOT assert a full indefinite/complex CFS minimum.
     */
    public static FiniteCausalFermionSystem rankOneMinimum(Rational volume,Rational trace) {
        if(volume.signum()<=0 || trace.signum()<0)
            throw mathematics.core.MathFailure.invalid("Require V>0,T>=0");
        Rational scale=trace.divide(volume),h=scale.divide(Rational.of(2)),z=Rational.ZERO;
        List<RationalMatrix> xs=Arrays.asList(
            new RationalMatrix(new Rational[][]{{scale,z},{z,z}}),
            new RationalMatrix(new Rational[][]{{z,z},{z,scale}}),
            new RationalMatrix(new Rational[][]{{h,h},{h,h}}),
            new RationalMatrix(new Rational[][]{{h,h.negate()},{h.negate(),h}}));
        return of(xs,Arrays.asList(volume.divide(Rational.of(4)),volume.divide(Rational.of(4)),volume.divide(Rational.of(4)),volume.divide(Rational.of(4))));
    }

    /** For a normalized rank-one minimum (V=T=1), evaluate [U(x),ell(x),SOS residual]
     * on ANY real-symmetric admissible n=1 insertion. First variation, not full stability.
     */
    public RationalMatrix rankOneSupportingPotential(RationalMatrix x) {
        RationalMatrix cert=rankOneMomentCertificate();
        if(!cert.get(0,0).equals(Rational.ONE) || !cert.get(0,1).equals(Rational.ONE)
                || !cert.get(0,3).equals(cert.get(0,4)))
            throw mathematics.core.MathFailure.invalid("Supporting potential requires normalized attaining rank-one measure");
        List<RationalMatrix> xs=new ArrayList<>(operators); xs.add(x);
        List<Rational> ws=new ArrayList<>(weights); ws.add(Rational.ZERO);
        FiniteCausalFermionSystem extended=of(xs,ws); Rational u=Rational.ZERO;
        for(int i=0;i<size();i++) u=u.add(weight(i).multiply(extended.lagrangian(i,size())));
        Rational ell=u.subtract(x.trace().multiply(Rational.of(3,8))).add(Rational.of(3,16));
        Rational sos=x.trace().subtract(Rational.ONE).pow(2).multiply(Rational.of(3,16)).subtract(x.determinant().divide(Rational.of(4)));
        Rational residual=ell.subtract(sos);
        if(residual.signum()!=0 || ell.signum()<0) throw new IllegalStateException("Supporting EL identity failed");
        return new RationalMatrix(new Rational[][]{{u,ell,residual}});
    }

    public boolean everyTermIsNonNegative() {
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                if (lagrangian(i, j).signum() < 0) return false;
            }
        }
        return true;
    }

    public enum CausalType { SPACELIKE, TIMELIKE, LIGHTLIKE }

    /**
     * Causal relation in the spectral sense. For 2x2 operators lightlike separation
     * cannot occur: a non-real conjugate pair has equal modulus, hence is spacelike.
     */
    public CausalType causalType(int i, int j) {
        Rational value = lagrangian(i, j);
        return value.signum() == 0 ? CausalType.SPACELIKE : CausalType.TIMELIKE;
    }

    public int spacelikePairCount() {
        int count = 0;
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                if (lagrangian(i, j).signum() == 0) count++;
            }
        }
        return count;
    }

    /**
     * A small model with non-commuting operators and both spacelike and timelike pairs.
     * All data are exact rationals; no measured quantity enters.
     */
    public static FiniteCausalFermionSystem example() {
        List<RationalMatrix> operators = new ArrayList<RationalMatrix>();
        operators.add(matrix(2, 0, 0, -1));                    // diag(2,-1)
        operators.add(matrix(1, 0, 0, -1));                    // diag(1,-1)
        operators.add(matrix(1, Rational.of(1, 10), Rational.of(1, 10), -1)); // indefinite, non-commuting
        operators.add(matrix(0, 1, 1, 0));                     // sigma_x
        operators.add(matrix(3, 0, 0, -1));                    // diag(3,-1)
        List<Rational> weights = new ArrayList<Rational>();
        Rational fifth = Rational.of(1, 5);
        for (int i = 0; i < operators.size(); i++) weights.add(fifth);
        return of(operators, weights);
    }

    private static RationalMatrix matrix(long a, long b, long c, long d) {
        return new RationalMatrix(new Rational[][]{
                {Rational.of(a), Rational.of(b)},
                {Rational.of(c), Rational.of(d)}
        });
    }

    private static RationalMatrix matrix(long a, Rational b, Rational c, long d) {
        return new RationalMatrix(new Rational[][]{
                {Rational.of(a), b},
                {c, Rational.of(d)}
        });
    }

    /** Exposed for diagnostics. */
    public List<String> descriptions() {
        List<String> result = new ArrayList<String>();
        for (RationalMatrix operator : operators) {
            result.add("tr=" + operator.trace() + ", det=" + operator.determinant());
        }
        return Collections.unmodifiableList(result);
    }

    static List<RationalMatrix> unmodifiable(List<RationalMatrix> values) {
        return Collections.unmodifiableList(new ArrayList<RationalMatrix>(values));
    }

    static List<Rational> weightsOf(Rational... values) {
        return Collections.unmodifiableList(Arrays.asList(values));
    }
}
