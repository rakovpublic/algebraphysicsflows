package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Miller indices (hkl) of a lattice-plane family: a primitive (gcd 1) nonzero integral reciprocal row vector attached to its lattice.
 * The plane normal is the reciprocal vector h; d_hkl^2 = 1/(h G^-1 h^T). Sign is kept: (hkl) and (-h-k-l) are opposite orientations.
 */
public final class MillerIndex implements Serializable {
    private static final long serialVersionUID=1L;
    private final Lattice lattice; private final Rational[] h;
    public MillerIndex(Lattice lattice,RationalVector h) { this(lattice,Cx.arr(h)); }
    MillerIndex(Lattice lattice,Rational[] h) {
        if(lattice==null || h==null || h.length!=3) throw MathFailure.invalid("Miller index needs a lattice and three integers");
        if(!Cx.isInteger(h)) throw MathFailure.invalid("Miller indices must be integral");
        if(h[0].signum()==0 && h[1].signum()==0 && h[2].signum()==0) throw MathFailure.invalid("(000) is not a plane");
        if(!Arrays.equals(Cx.primitive(h),h)) throw MathFailure.invalid("Miller indices must be coprime (use normalize)");
        this.lattice=lattice; this.h=h.clone();
    }
    /** Divide by the gcd (exact normalization of any nonzero integral or rational triple). */
    public static MillerIndex normalize(Lattice l,Rational[] v) { return new MillerIndex(l,Cx.primitive(v)); }
    public Lattice lattice() { return lattice; }
    public RationalVector indices() { return Cx.vec(h); }
    Rational[] h() { return h.clone(); }
    public Rational dSpacingSquared() { return Diffraction.dSpacingSquared(lattice,h); }
    /** Zone axis [uvw] = h1 x h2 (Weiss zone law h.u = 0 for both); undefined for parallel planes. */
    public RationalVector zoneAxis(MillerIndex o) { same(o); Rational[] u=Cx.cross(h,o.h); if(u[0].signum()==0 && u[1].signum()==0 && u[2].signum()==0) throw MathFailure.undefined("parallel planes have no unique zone axis"); return Cx.vec(Cx.primitive(u)); }
    /** Plane containing two lattice directions: (hkl) = u1 x u2, normalized. */
    public static MillerIndex planeOfDirections(Lattice l,Rational[] u1,Rational[] u2) { Rational[] c=Cx.cross(u1,u2); if(c[0].signum()==0 && c[1].signum()==0 && c[2].signum()==0) throw MathFailure.undefined("parallel directions span no plane"); return normalize(l,c); }
    public boolean containsDirection(Rational[] u) { return Cx.dot(h,u).signum()==0; }
    /** cos^2 of the angle between plane normals with sign: (h1 G* h2)^2 / ((h1 G* h1)(h2 G* h2)). */
    public Rational[] normalCosineSquaredAndSign(MillerIndex o) { same(o); Rational[][] g=lattice.gStar(); Rational d=Cx.form(h,g,o.h);
        return new Rational[]{d.multiply(d).divide(Cx.form(h,g,h).multiply(Cx.form(o.h,g,o.h))),Rational.of(d.signum())}; }
    /** Direct-lattice direction parallel to the plane normal: u = G^-1 h^T made primitive integral. */
    public RationalVector normalDirection() { return Cx.vec(Cx.primitive(Cx.mul(lattice.gStar(),h))); }
    /** Symmetry-equivalent planes {hkl} under a point group in the same basis (row action h W^-1). */
    public List<MillerIndex> family(PointGroup g) { if(!g.preservesMetric(lattice)) throw MathFailure.undefined("point group does not preserve the lattice"); List<MillerIndex> r=new ArrayList<>(); for(Rational[] k:g.reciprocalOrbit(h)) r.add(new MillerIndex(lattice,k)); return r; }
    public boolean equivalentUnder(PointGroup g,MillerIndex o) { same(o); for(Rational[] k:g.reciprocalOrbit(h)) if(Arrays.equals(k,o.h)) return true; return false; }
    private void same(MillerIndex o) { if(!lattice.equals(o.lattice)) throw MathFailure.undefined("Miller indices refer to different lattices"); }
    @Override public boolean equals(Object o) { return o instanceof MillerIndex && lattice.equals(((MillerIndex)o).lattice) && Arrays.equals(h,((MillerIndex)o).h); }
    @Override public int hashCode() { return lattice.hashCode()*31+Arrays.hashCode(h); }
    @Override public String toString() { return "("+h[0]+" "+h[1]+" "+h[2]+")"; }
}
