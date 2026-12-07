package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.Arrays;

/** Exact coordinate-quotient box model testing a proposed geometric implication.
 * Not an Einstein solution, a CDT ensemble, a physical compactification or a
 * modification of chi->1. Normalized and plain area/volume are not conflated.
 */
public final class CCDRBoxFoldGeometry implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalVector extents;
    public CCDRBoxFoldGeometry(RationalVector extents) {
        if(extents.dimension()<3) throw MathFailure.invalid("At least three positive spatial extents required");
        Rational[] copy=new Rational[extents.dimension()];
        for(int i=0;i<copy.length;i++) {
            if(extents.get(i).signum()<=0) throw MathFailure.invalid("Every extent must be positive");
            copy[i]=extents.get(i);
        }
        this.extents=new RationalVector(copy);
    }
    /** Vec [ell0,cg,U0,U_0,...,U_(n-1)], ell0,cg,U0>0 and occupancies>=0. */
    public static CCDRBoxFoldGeometry fromSelfExtent(RationalVector data) {
        if(data.dimension()<6) throw MathFailure.invalid("Supply three positive parameters and at least three occupancies");
        for(int i=0;i<3;i++) if(data.get(i).signum()<=0) throw MathFailure.invalid("ell0,cg,U0 must be positive");
        Rational[] ell=new Rational[data.dimension()-3];
        for(int i=0;i<ell.length;i++) {
            if(data.get(i+3).signum()<0) throw MathFailure.invalid("Occupancies must be nonnegative");
            ell[i]=data.get(0).multiply(Rational.ONE.add(data.get(1).multiply(data.get(i+3)).divide(data.get(2))));
        }
        return new CCDRBoxFoldGeometry(new RationalVector(ell));
    }
    public RationalVector extents() { return extents; }
    /** Row a: residual volume V, boundary area A, root-free normalized score I^m.
     * m=n-1 and I=A/V^((m-1)/m), hence I^m=A^m/V^(m-1).
     */
    public RationalMatrix scores() {
        int n=extents.dimension(), m=n-1; Rational[][] out=new Rational[n][3];
        for(int a=0;a<n;a++) {
            Rational volume=Rational.ONE, reciprocal=Rational.ZERO;
            for(int b=0;b<n;b++) if(b!=a) {
                volume=volume.multiply(extents.get(b)); reciprocal=reciprocal.add(Rational.ONE.divide(extents.get(b)));
            }
            Rational area=Rational.of(2).multiply(volume).multiply(reciprocal);
            out[a][0]=volume; out[a][1]=area;
            out[a][2]=area.pow(m).divide(volume.pow(m-1));
        }
        return new RationalMatrix(out);
    }
    /** Limit of volume-preserving isotropisation of each residual box.
     * For log-lengths x_j(s)=mean(x)+s(x_j-mean(x)), s decreasing 1->0,
     * the normalized ratio decreases to 2m independently of the removed axis.
     * Returns I^m=(2m)^m for every axis. Thus unrestricted shape relaxation
     * erases axis selection; it does not restore least-occupancy uniqueness.
     */
    public RationalVector isotropicRelaxationScores() {
        int n=extents.dimension(),m=n-1;Rational[] out=new Rational[n];
        Arrays.fill(out,Rational.of(2*m).pow(m));return new RationalVector(out);
    }
    /** Supplied positive orientation tensions gamma_i, fixed-volume box family.
     * F=2V sum_i gamma_i/ell_i; AM-GM proves F^n/V^(n-1)>=(2n)^n prod gamma.
     * Equality and the log-volume Euler-Lagrange equation hold exactly when
     * gamma_i/ell_i is constant. This selects aspect ratios, not a fold axis,
     * and does not derive the supplied tensions from CCDR.
     * Row [V,F,rootFreeScore,sharpLowerBound,gap,stationary]. */
    public RationalMatrix anisotropicCompletionCertificate(RationalVector tensions) {
        int n=extents.dimension();
        if(tensions.dimension()!=n)throw MathFailure.invalid("One positive tension per extent required");
        Rational volume=Rational.ONE,sum=Rational.ZERO,product=Rational.ONE,ratio=null;boolean stationary=true;
        for(int i=0;i<n;i++) {
            Rational g=tensions.get(i);if(g.signum()<=0)throw MathFailure.invalid("Strictly positive tensions required");
            Rational q=g.divide(extents.get(i));
            if(ratio==null)ratio=q;else if(!ratio.equals(q))stationary=false;
            volume=volume.multiply(extents.get(i));sum=sum.add(q);product=product.multiply(g);
        }
        Rational area=volume.multiply(sum).multiply(Rational.of(2));
        Rational score=area.pow(n).divide(volume.pow(n-1)),lower=Rational.of(2*n).pow(n).multiply(product),gap=score.subtract(lower);
        if(gap.signum()<0 || (gap.signum()==0)!=stationary)throw new IllegalStateException("Anisotropic AM-GM certificate failed");
        return new RationalMatrix(new Rational[][]{{volume,area,score,lower,gap,stationary?Rational.ONE:Rational.ZERO}});
    }
    /** All exact minimizers, including ties, encoded by 0/1 indicators. */
    public RationalVector minimizers() {
        RationalMatrix s=scores(); Rational best=s.get(0,2);
        for(int a=1;a<s.rows();a++) if(s.get(a,2).compareTo(best)<0) best=s.get(a,2);
        Rational[] out=new Rational[s.rows()];
        for(int a=0;a<out.length;a++) out[a]=s.get(a,2).equals(best)?Rational.ONE:Rational.ZERO;
        return new RationalVector(out);
    }
    /** Columns: least-occupancy indicator, normalized-score minimizer indicator.
     * Equal columns are a test result, not an assumed selection theorem.
     */
    public RationalMatrix occupancyComparison(RationalVector occupancy) {
        int n=extents.dimension();
        if(occupancy.dimension()!=n) throw MathFailure.invalid("One nonnegative occupancy per extent required");
        Rational min=occupancy.get(0);
        for(int a=0;a<n;a++) {
            if(occupancy.get(a).signum()<0) throw MathFailure.invalid("Occupancies must be nonnegative");
            if(occupancy.get(a).compareTo(min)<0) min=occupancy.get(a);
        }
        RationalVector geometric=minimizers(); Rational[][] out=new Rational[n][2];
        for(int a=0;a<n;a++) { out[a][0]=occupancy.get(a).equals(min)?Rational.ONE:Rational.ZERO; out[a][1]=geometric.get(a); }
        return new RationalMatrix(out);
    }
}
