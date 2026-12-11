package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Crystallographic affine operation x -> W x + w in lattice (fractional) coordinates: W integral with det W = +-1, w rational.
 * Equality is exact (no reduction modulo lattice translations); {@link #reduced()} gives the representative with w in [0,1)^3.
 */
public final class SymmetryOperation implements Serializable {
    private static final long serialVersionUID=1L;
    private final Rational[][] w; private final Rational[] t;
    public SymmetryOperation(RationalMatrix linear,RationalVector translation) { this(Cx.arr(linear),Cx.arr(translation)); }
    SymmetryOperation(Rational[][] linear,Rational[] translation) {
        Cx.requireSquare(linear,3,"Rotation part"); if(translation==null || translation.length!=3) throw MathFailure.invalid("Translation part must have 3 components");
        for(Rational x:translation) if(x==null) throw MathFailure.invalid("null translation component");
        if(!Cx.isInteger(linear)) throw MathFailure.invalid("Rotation part must be integral in lattice coordinates");
        if(!Cx.abs(Cx.det(linear)).equals(Rational.ONE)) throw MathFailure.invalid("Rotation part must have determinant +-1");
        if(rotationOrderOrZero(linear)==0) throw MathFailure.invalid("Rotation part has infinite order (not crystallographic)");
        this.w=Cx.copy(linear); this.t=translation.clone();
    }
    static int rotationOrderOrZero(Rational[][] m) { Rational[][] p=m; for(int k=1;k<=6;k++) { if(Cx.eq(p,Cx.id(3))) return k; p=Cx.mul(p,m); } return 0; }
    public static SymmetryOperation identity() { return new SymmetryOperation(Cx.id(3),Cx.ints(0,0,0)); }
    public static SymmetryOperation translation(Rational[] v) { return new SymmetryOperation(Cx.id(3),v); }
    public RationalMatrix linear() { return Cx.mat(w); }
    public RationalVector translation() { return Cx.vec(t); }
    Rational[][] W() { return Cx.copy(w); }
    Rational[] wv() { return t.clone(); }
    /** (W1,w1)(W2,w2) = (W1W2, W1 w2 + w1). */
    public SymmetryOperation compose(SymmetryOperation o) { return new SymmetryOperation(Cx.mul(w,o.w),Cx.add(Cx.mul(w,o.t),t)); }
    public SymmetryOperation inverse() { Rational[][] wi=Cx.inv(w); return new SymmetryOperation(wi,Cx.scale(Cx.mul(wi,t),Rational.of(-1))); }
    public Rational[] apply(Rational[] x) { if(x.length!=3) throw MathFailure.invalid("point must have 3 coordinates"); return Cx.add(Cx.mul(w,x),t); }
    /** Action on reciprocal (row) vectors h -> h W^-1 (so that h.x is invariant up to the translation phase). */
    public Rational[] applyReciprocal(Rational[] h) { return Cx.rowMul(h,Cx.inv(w)); }
    public SymmetryOperation reduced() { return new SymmetryOperation(w,Cx.frac(t)); }
    public int determinant() { return Cx.det(w).signum(); }
    public Rational trace() { Rational s=Rational.ZERO; for(int i=0;i<3;i++) s=s.add(w[i][i]); return s; }
    /** Order of the linear part (1,2,3,4,6). */
    public int rotationOrder() { return rotationOrderOrZero(w); }
    /** Intrinsic (screw/glide) translation w_g = (1/k) sum_{j<k} W^j w with k the order of W; zero for pure rotations/reflections. */
    public RationalVector intrinsicTranslation() { return Cx.vec(intrinsic()); }
    Rational[] intrinsic() { int k=rotationOrder(); Rational[] s=Cx.ints(0,0,0); Rational[][] p=Cx.id(3); for(int j=0;j<k;j++) { s=Cx.add(s,Cx.mul(p,t)); p=Cx.mul(p,w); } return Cx.scale(s,Rational.of(1,k)); }
    /** True when the intrinsic translation is not a lattice vector (screw axis or glide plane). */
    public boolean isScrewOrGlide() { return !Cx.isInteger(intrinsic()); }
    /** Preserves the metric G: W^T G W = G. */
    public boolean isIsometryOf(Lattice l) { Rational[][] g=l.g(); return Cx.eq(Cx.mul(Cx.mul(Cx.t(w),g),w),g); }
    /** Geometric element type: e.g. "1", "-1", "2", "m", "3", "-3", "4", "-4", "6", "-6". */
    public String elementType() { int k=rotationOrder(); if(determinant()>0) return Integer.toString(k);
        int kp=rotationOrderOrZero(Cx.scale(w,Rational.of(-1))); return kp==2?"m":"-"+kp; }
    @Override public boolean equals(Object o) { return o instanceof SymmetryOperation && Cx.eq(w,((SymmetryOperation)o).w) && Arrays.equals(t,((SymmetryOperation)o).t); }
    @Override public int hashCode() { return Cx.hash(w)*31+Arrays.hashCode(t); }
    @Override public String toString() { return "{"+Cx.str(w)+"|"+Cx.str(t)+"}"; }
}
