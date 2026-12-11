package mathematics.numbers;

import java.io.Serializable;

/**
 * Exact tree-level relation between a supplied Yukawa coupling and a fermion mass after
 * electroweak symmetry breaking.
 *
 * <p>With the Higgs doublet written as {@code (0, (v + h)/sqrt 2)}, a Yukawa term
 * {@code y fbar_L phi f_R} produces {@code m_f = y_f v / sqrt 2}, hence</p>
 * <pre>
 *   m_f^2 = y_f^2 v^2 / 2,        y_f^2 = 2 m_f^2 / v^2.
 * </pre>
 *
 * <p>The Yukawa couplings themselves are supplied (they are the fitted fermion masses in
 * disguise); only the conversion and its exact inverse are claimed here. Generation
 * mixing requires the separate CKM audit, and the physical values are not derived from
 * CCDR.</p>
 */
public final class StandardModelYukawaSector implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Rational vSquared;

    private StandardModelYukawaSector(Rational vSquared) {
        this.vSquared = vSquared;
    }

    public static StandardModelYukawaSector of(Rational vacuumExpectationValueSquared) {
        if (vacuumExpectationValueSquared.signum() <= 0) {
            throw new IllegalArgumentException("v^2 must be positive");
        }
        return new StandardModelYukawaSector(vacuumExpectationValueSquared);
    }

    public Rational vSquared() { return vSquared; }

    /** {@code m_f^2 = y_f^2 v^2 / 2}. */
    public Rational massSquared(Rational yukawa) {
        return yukawa.multiply(yukawa).multiply(vSquared).divide(Rational.of(2));
    }

    /** The inverse relation {@code y_f^2 = 2 m_f^2 / v^2}. */
    public Rational yukawaSquared(Rational massSquared) {
        if (massSquared.signum() < 0) throw new IllegalArgumentException("m^2 must be non-negative");
        return Rational.of(2).multiply(massSquared).divide(vSquared);
    }

    /** Exact squared mass ratio {@code m_1^2 / m_2^2 = y_1^2 / y_2^2}, independent of v. */
    public Rational massSquaredRatio(Rational firstYukawa, Rational secondYukawa) {
        if (secondYukawa.signum() == 0) throw new IllegalArgumentException("the second Yukawa is zero");
        return firstYukawa.multiply(firstYukawa)
                .divide(secondYukawa.multiply(secondYukawa));
    }

    public boolean isMassless(Rational yukawa) { return yukawa.signum() == 0; }

    /** Round trip: applying both exact relations returns the original Yukawa square. */
    public boolean roundTrips(Rational yukawa) {
        return yukawaSquared(massSquared(yukawa)).equals(yukawa.multiply(yukawa));
    }

    /** Supplied Weyl-singlet charges and symmetric bare Majorana matrix.
     * Row i is [y_i,M_i0,...,M_i(n-1)]. Continuous U(1) invariance is exactly
     * (y_i+y_j) M_ij=0. This tests a supplied sector; it derives no states. */
    public static mathematics.linear.RationalMatrix majoranaChargeResidual(mathematics.linear.RationalMatrix data) {
        int n=data.rows();
        if(data.columns()!=n+1) throw mathematics.core.MathFailure.invalid("Rows [charge,Majorana row] required");
        Rational[][] residual=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            if(!data.get(i,j+1).equals(data.get(j,i+1))) throw mathematics.core.MathFailure.invalid("Symmetric Majorana matrix required");
            residual[i][j]=data.get(i,0).add(data.get(j,0)).multiply(data.get(i,j+1));
        }
        return new mathematics.linear.RationalMatrix(residual);
    }
    /** [n,rank M,rank allowed-part M,max invariant rank,forced nullity,
     * residual norm squared,sum charges,sum charge cubes]. The rank bound is
     * m_0+2 sum_(q>0) min(m_q,m_-q). It is attainable over Q for supplied
     * rational charges. An invertible invariant M requires opposite-charge
     * multiplicities to match, NOT that every singlet is neutral. */
    public static mathematics.linear.RationalMatrix majoranaChargeCertificate(mathematics.linear.RationalMatrix data) {
        mathematics.linear.RationalMatrix residual=majoranaChargeResidual(data);int n=data.rows(),max=0;
        java.util.Map<Rational,Integer> multiplicities=new java.util.HashMap<>();
        Rational sum=Rational.ZERO,cubic=Rational.ZERO,norm=Rational.ZERO;
        Rational[][] m=new Rational[n][n],allowed=new Rational[n][n];
        for(int i=0;i<n;i++) {
            Rational y=data.get(i,0);multiplicities.put(y,multiplicities.getOrDefault(y,0)+1);
            sum=sum.add(y);cubic=cubic.add(y.pow(3));
            for(int j=0;j<n;j++) {
                m[i][j]=data.get(i,j+1);allowed[i][j]=y.add(data.get(j,0)).signum()==0?m[i][j]:Rational.ZERO;
                norm=norm.add(residual.get(i,j).pow(2));
            }
        }
        max=multiplicities.getOrDefault(Rational.ZERO,0);
        for(Rational y:multiplicities.keySet()) if(y.signum()>0)
            max+=2*Math.min(multiplicities.get(y),multiplicities.getOrDefault(y.negate(),0));
        return new mathematics.linear.RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(new mathematics.linear.RationalMatrix(m).rank()),
                Rational.of(new mathematics.linear.RationalMatrix(allowed).rank()),Rational.of(max),Rational.of(n-max),norm,sum,cubic}});
    }

    /** Exact zero-momentum Schur complement -D M_R^-1 D^t. Both blocks are
     * supplied rational slices; M_R must be symmetric and invertible. This is
     * not an exact light-pole spectrum without a controlled heavy-gap expansion. */
    public static mathematics.linear.RationalMatrix seesawSchurComplement(mathematics.linear.RationalMatrix dirac,mathematics.linear.RationalMatrix heavy) {
        if(heavy.rows()!=heavy.columns()||dirac.columns()!=heavy.rows())throw mathematics.core.MathFailure.invalid("Aligned Dirac and square heavy blocks required");
        if(!heavy.equals(heavy.transpose()))throw mathematics.core.MathFailure.invalid("Symmetric heavy Majorana block required");
        return dirac.multiply(heavy.inverse()).multiply(dirac.transpose()).scale(Rational.of(-1));
    }

    public double mass(Rational yukawa) {
        Rational squared = massSquared(yukawa);
        return Math.sqrt(squared.numerator().doubleValue() / squared.denominator().doubleValue());
    }
}
