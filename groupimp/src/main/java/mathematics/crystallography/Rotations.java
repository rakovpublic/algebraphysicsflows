package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Orientations, misorientations, coincidence-site lattices and dislocations with exact rational arithmetic.
 * Orientations are rational proper orthogonal matrices (R^T R = I, det R = 1) acting on an orthonormal Cartesian frame; every such
 * matrix arises from an integral quaternion (Cayley/Euler-Rodrigues), and every rational rotation of a lattice with a rational
 * Cartesian basis is commensurate (finite CSL). Irrational rotations are outside the exact scope and cannot be represented here.
 */
public final class Rotations {
    private Rotations() { }
    static void requireOrthogonal(Rational[][] r) { Cx.requireSquare(r,3,"rotation"); if(!Cx.eq(Cx.mul(Cx.t(r),r),Cx.id(3))) throw MathFailure.invalid("matrix is not orthogonal"); }
    static void requireRotation(Rational[][] r) { requireOrthogonal(r); if(Cx.det(r).signum()<=0) throw MathFailure.invalid("orientation must be a proper rotation (det +1)"); }
    /** Rotation from an integral quaternion (a,b,c,d) != 0: R = (1/N) [[a2+b2-c2-d2, 2(bc-ad), 2(bd+ac)], ...], N = a2+b2+c2+d2. */
    public static RationalMatrix fromQuaternion(long a,long b,long c,long d) {
        long n=a*a+b*b+c*c+d*d; if(n==0) throw MathFailure.invalid("zero quaternion"); Rational[][] r=Cx.intMat(new long[][]{
            {a*a+b*b-c*c-d*d,2*(b*c-a*d),2*(b*d+a*c)},{2*(b*c+a*d),a*a-b*b+c*c-d*d,2*(c*d-a*b)},{2*(b*d-a*c),2*(c*d+a*b),a*a-b*b-c*c+d*d}});
        return Cx.mat(Cx.scale(r,Rational.of(1,n))); }
    /** cos(theta) = (tr R - 1)/2, exact. */
    public static Rational cosAngle(RationalMatrix r) { Rational[][] m=Cx.arr(r); requireRotation(m); return r.trace().subtract(Rational.ONE).divide(Rational.of(2)); }
    /** Primitive integral rotation axis (undefined for the identity). */
    public static RationalVector axis(RationalMatrix r) { Rational[][] m=Cx.arr(r); requireRotation(m); if(Cx.eq(m,Cx.id(3))) throw MathFailure.undefined("identity has no axis");
        List<RationalVector> ns=Cx.mat(Cx.sub(m,Cx.id(3))).nullspace(); return Cx.vec(Cx.primitive(Cx.arr(ns.get(0)))); }
    /** Misorientation g_B g_A^-1 between two grain orientations. */
    public static RationalMatrix misorientation(RationalMatrix ga,RationalMatrix gb) { requireRotation(Cx.arr(ga)); requireRotation(Cx.arr(gb)); return gb.multiply(ga.transpose()); }
    /**
     * Disorientation under a proper symmetry group S (orthonormal frame, e.g. 432 for cubic): the representative S1 M S2 of maximal
     * trace (minimal rotation angle), ties broken lexicographically; exact and canonical over the double coset.
     */
    public static RationalMatrix disorientation(RationalMatrix m,PointGroup symmetry) {
        Rational[][] x=Cx.arr(m); requireRotation(x); Rational[][] best=null; for(Rational[][] s:symmetry.els()) requireOrthogonal(s);
        for(Rational[][] s1:symmetry.els()) for(Rational[][] s2:symmetry.els()) { if(Cx.det(s1).signum()<0 || Cx.det(s2).signum()<0) continue; Rational[][] y=Cx.mul(Cx.mul(s1,x),s2);
            if(best==null) { best=y; continue; } int c=trace(y).compareTo(trace(best)); if(c>0 || (c==0 && Cx.key(y).compareTo(Cx.key(best))<0)) best=y; }
        return Cx.mat(best);
    }
    static Rational trace(Rational[][] a) { return a[0][0].add(a[1][1]).add(a[2][2]); }
    /** A lattice (rational Cartesian basis) with a rotation R: the bicrystal input of CSL operations. */
    public static final class Bicrystal implements Serializable {
        private static final long serialVersionUID=1L; final Lattice lattice; final Rational[][] r;
        public Bicrystal(Lattice lattice,RationalMatrix rotation) { if(lattice==null || !lattice.hasCartesianBasis()) throw MathFailure.invalid("CSL computations need a lattice with a rational Cartesian basis"); Rational[][] m=Cx.arr(rotation); requireRotation(m); this.lattice=lattice; this.r=m; }
        public Lattice lattice() { return lattice; }
        public RationalMatrix rotation() { return Cx.mat(r); }
        /** M = B^-1 R B: the rotation in lattice coordinates (rational iff the rotated lattice is commensurate). */
        Rational[][] latticeRotation() { Rational[][] b=lattice.b(); return Cx.mul(Cx.mul(Cx.inv(b),r),b); }
        /** CSL = L cap R L as a basis matrix (columns) in coordinates of L: {a in Z^3 : M^-1 a in Z^3}. */
        public RationalMatrix cslBasis() { Rational[][] mi=Cx.inv(latticeRotation()); long d=1; for(Rational[] row:mi) d=Cx.lcm(d,Cx.denominatorLcm(row));
            Rational[][] k=Cx.scale(mi,Rational.of(d)); Rational[][] sys=new Rational[3][6]; for(int i=0;i<3;i++) { for(int j=0;j<3;j++) sys[i][j]=k[i][j]; for(int j=0;j<3;j++) sys[i][3+j]=Rational.of(i==j?-d:0); }
            List<IntegerVector> ker=Cx.toInt(sys).kernelBasis(); if(ker.size()!=3) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"CSL kernel rank "+ker.size());
            Rational[][] gens=new Rational[3][ker.size()]; for(int j=0;j<ker.size();j++) for(int i=0;i<3;i++) gens[i][j]=Rational.of(ker.get(j).get(i));
            return Cx.mat(basisOf(gens)); }
        /** Sigma = [L : CSL] = |det CSL basis|. */
        public BigInteger sigma() { return Cx.abs(cslBasis().determinant()).numerator(); }
        /** DSC = L + R L (coarsest common refinement), basis in coordinates of L; [DSC : L] = Sigma for coincidence rotations. */
        public RationalMatrix dscBasis() { Rational[][] m=latticeRotation(); long d=1; for(Rational[] row:m) d=Cx.lcm(d,Cx.denominatorLcm(row)); Rational[][] gens=new Rational[3][6];
            for(int i=0;i<3;i++) for(int j=0;j<3;j++) { gens[i][j]=Rational.of(i==j?d:0); gens[i][3+j]=m[i][j].multiply(Rational.of(d)); }
            return Cx.mat(Cx.scale(basisOf(gens),Rational.of(1,d))); }
        /** Planar coincidence lattice: basis (3x2, coordinates of L) of CSL vectors in the boundary plane with Miller normal h. */
        public RationalMatrix boundaryPlaneCsl(Rational[] h) { if(!Cx.isInteger(h)) throw MathFailure.invalid("plane normal must be integral Miller indices"); Rational[][] c=Cx.arr(cslBasis());
            Rational[] row=Cx.rowMul(h,c); if(row[0].signum()==0 && row[1].signum()==0 && row[2].signum()==0) throw MathFailure.undefined("zero plane normal");
            List<IntegerVector> k=Cx.toInt(new Rational[][]{row}).kernelBasis(); return Cx.mat(Cx.cols(Cx.mul(c,Cx.fromInt(k.get(0))),Cx.mul(c,Cx.fromInt(k.get(1))))); }
        /** Planar Sigma: index of the planar CSL in the plane lattice L cap P. */
        public BigInteger planarSigma(Rational[] h) { Rational[][] pc=Cx.arr(boundaryPlaneCsl(h)); List<IntegerVector> k=Cx.toInt(new Rational[][]{h}).kernelBasis();
            Rational[][] pl=Cx.cols(Cx.fromInt(k.get(0)),Cx.fromInt(k.get(1))); Rational[][] g=Cx.mul(Cx.t(pl),pl),gc=Cx.mul(Cx.t(pc),pc);
            Rational ratio=Cx.det(gc).divide(Cx.det(g)); Rational s=Cx.exactSqrt(ratio); if(s==null || !Cx.isInteger(s)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"planar index not integral"); return s.numerator(); }
        /** Frank-Bilby net Burgers vector content B = (I - R^-1) p crossing a probe vector p of the boundary (Cartesian, exact). */
        public RationalVector frankBilby(RationalVector p) { Rational[] v=Cx.arr(p); if(v.length!=3) throw MathFailure.invalid("probe vector needs 3 components"); return Cx.vec(Cx.sub(v,Cx.mul(Cx.t(r),v))); }
        /** Number of rigid-body translation states [DSC : CSL] = Sigma^2 (exact index). */
        public BigInteger translationStateCount() { Rational[][] dsc=Cx.arr(dscBasis()),csl=Cx.arr(cslBasis()); return Cx.abs(Cx.det(csl).divide(Cx.det(dsc))).numerator(); }
        @Override public boolean equals(Object o) { return o instanceof Bicrystal && lattice.equals(((Bicrystal)o).lattice) && Cx.eq(r,((Bicrystal)o).r); }
        @Override public int hashCode() { return lattice.hashCode()*31+Cx.hash(r); }
        @Override public String toString() { return "Bicrystal(R="+Cx.str(r)+")"; }
    }
    /** Basis of the Z-module generated by integral columns (via the integral image basis), oriented positively. */
    static Rational[][] basisOf(Rational[][] gens) { List<IntegerVector> b=Cx.toInt(gens).imageBasis(); if(b.size()!=3) throw MathFailure.undefined("generated module has rank "+b.size()+" (incommensurate)");
        return BravaisType.oriented(Cx.cols(Cx.fromInt(b.get(0)),Cx.fromInt(b.get(1)),Cx.fromInt(b.get(2)))); }
    /** Dislocation: Burgers vector b and line direction xi in lattice coordinates (b rational to allow partials, xi nonzero). */
    public static final class Dislocation implements Serializable {
        private static final long serialVersionUID=1L; final Lattice lattice; final Rational[] b,xi;
        public Dislocation(Lattice lattice,RationalVector burgers,RationalVector line) { if(lattice==null || burgers==null || line==null || burgers.dimension()!=3 || line.dimension()!=3) throw MathFailure.invalid("lattice, Burgers vector and line direction required");
            this.lattice=lattice; this.b=Cx.arr(burgers); this.xi=Cx.arr(line); if(lattice.lengthSquared(b).signum()==0) throw MathFailure.invalid("Burgers vector must be nonzero"); if(lattice.lengthSquared(xi).signum()==0) throw MathFailure.invalid("line direction must be nonzero"); }
        public RationalVector burgers() { return Cx.vec(b); }
        public RationalVector line() { return Cx.vec(xi); }
        /** Perfect dislocation: b is a lattice translation. */
        public boolean isPerfect() { return Cx.isInteger(b); }
        /** "screw" (b parallel xi), "edge" (b . xi = 0) or "mixed", via exact metric products. */
        public String character() { Rational d=lattice.dot(b,xi); if(d.signum()==0) return "edge"; if(d.multiply(d).equals(lattice.lengthSquared(b).multiply(lattice.lengthSquared(xi)))) return "screw"; return "mixed"; }
        /** Frank's energy measure |b|^2 (elastic energy per length is proportional to it in isotropic theory). */
        public Rational energyMeasure() { return lattice.lengthSquared(b); }
        /** Glide-plane normal (reciprocal Miller indices) b x xi for non-screw dislocations. */
        public RationalVector glidePlane() { Rational[] n=Cx.cross(b,xi); if(n[0].signum()==0 && n[1].signum()==0 && n[2].signum()==0) throw MathFailure.undefined("screw dislocation has no unique glide plane"); return Cx.vec(Cx.primitive(n)); }
        @Override public boolean equals(Object o) { return o instanceof Dislocation && lattice.equals(((Dislocation)o).lattice) && Arrays.equals(b,((Dislocation)o).b) && Arrays.equals(xi,((Dislocation)o).xi); }
        @Override public int hashCode() { return Arrays.hashCode(b)*31+Arrays.hashCode(xi); }
        @Override public String toString() { return "Dislocation(b="+Cx.str(b)+", xi="+Cx.str(xi)+")"; }
    }
    /** Dislocation reaction b1 -> b2 + b3: Burgers conservation and Frank's criterion |b1|^2 > |b2|^2 + |b3|^2 (rows: conserved?, favourable?). */
    public static boolean[] reaction(Lattice l,Rational[] b1,Rational[] b2,Rational[] b3) { boolean cons=Arrays.equals(b1,Cx.add(b2,b3)); return new boolean[]{cons,cons && l.lengthSquared(b1).compareTo(l.lengthSquared(b2).add(l.lengthSquared(b3)))>0}; }
}
