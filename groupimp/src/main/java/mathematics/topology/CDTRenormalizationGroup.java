package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalAffineSpace;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;

/** Exact fixed-point analysis for an EXPLICITLY SUPPLIED affine coarse-graining map
 * g' = A g + b, with Jacobian A. Does not infer a CDT RG map from nonempty geometry.
 * No continuum limit or spectral dimension follows from this calculation alone.
 */
public final class CDTRenormalizationGroup {
    public enum Status { UNRESOLVED, NO_FIXED_POINT, FIXED_SET_VERIFIED }
    public enum Stability { ATTRACTING, REPELLING, SADDLE, NONHYPERBOLIC, UNRESOLVED }
    private final List<RationalMatrix> geometry;
    private final RationalMatrix jacobian;
    private final RationalVector offset;
    private final String variables,scaleDefinition;
    public CDTRenormalizationGroup(List<RationalMatrix> geometryData) {
        if(geometryData==null) throw new IllegalArgumentException("Geometry list required");
        geometry=Collections.unmodifiableList(new ArrayList<>(geometryData));
        jacobian=null; offset=null; variables="unspecified"; scaleDefinition="unspecified";
    }
    public CDTRenormalizationGroup(RationalMatrix a,RationalVector b,String variables,String scaleDefinition) {
        if(a==null || b==null || a.rows()!=a.columns() || a.rows()!=b.dimension()) throw new IllegalArgumentException("Affine RG map dimensions differ");
        if(variables==null || variables.trim().isEmpty() || scaleDefinition==null || scaleDefinition.trim().isEmpty()) throw new IllegalArgumentException("Define couplings and the scale step explicitly");
        jacobian=a; offset=b; this.variables=variables; this.scaleDefinition=scaleDefinition; geometry=Collections.emptyList();
    }
    private void requireMap() { if(jacobian==null) throw MathFailure.undefined("UNRESOLVED: no coarse-graining map has been derived from the supplied CDT geometry"); }
    public RationalVector step(RationalVector g) { requireMap(); return jacobian.multiply(g).add(offset); }
    public RationalAffineSpace fixedPoints() {
        requireMap();
        RationalAffineSpace points=RationalMatrix.identity(jacobian.rows()).subtract(jacobian).solve(offset);
        if(!points.isEmpty()) {
            if(!step(points.particular()).equals(points.particular())) throw new IllegalStateException("Fixed-point residual is nonzero");
            for(RationalVector d:points.directions()) if(!jacobian.multiply(d).equals(d)) throw new IllegalStateException("Fixed-set direction residual is nonzero");
        }
        return points;
    }
    public Status status() { return jacobian==null?Status.UNRESOLVED:(fixedPoints().isEmpty()?Status.NO_FIXED_POINT:Status.FIXED_SET_VERIFIED); }
    public boolean findFixedPoint() { return !fixedPoints().isEmpty(); }
    public RationalMatrix jacobian() { requireMap(); return jacobian; }
    public Stability stability() {
        requireMap(); boolean below=false,above=false,unit=false; int multiplicity=0;
        for(Rational eigen:jacobian.rationalEigenvalues()) {
            multiplicity+=jacobian.eigenvalueMultiplicity(eigen);
            int comparison=eigen.multiply(eigen).compareTo(Rational.ONE);
            if(comparison<0) below=true; else if(comparison>0) above=true; else unit=true;
        }
        if(multiplicity!=jacobian.rows()) return Stability.UNRESOLVED; // do not silently omit nonrational eigenvalues
        if(unit) return Stability.NONHYPERBOLIC;
        return below && above?Stability.SADDLE:(below?Stability.ATTRACTING:Stability.REPELLING);
    }
    /** Scaling exponents require an explicitly specified scale ratio and convention. */
    public List<Double> getScalingDimensions() { throw MathFailure.undefined("UNRESOLVED: no scaling-exponent matching implemented"); }
    public RationalMatrix getGeometryData() { return geometry.isEmpty()?null:geometry.get(0); }
    public String variables() { return variables; }
    public String scaleDefinition() { return scaleDefinition; }
}
