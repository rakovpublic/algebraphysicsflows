package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Physical property tensor of a declared kind, with components in a frame with metric G (G = I for an orthonormal Cartesian frame,
 * or a lattice metric). The kind fixes rank, variance (u = contravariant, l = covariant), parity (polar/axial) and intrinsic index
 * symmetries; membership requires the components to satisfy them. Under x -> W x a contravariant index transforms with W, a covariant
 * one with W^-T, and axial tensors acquire det W. Time reversal is not modelled (magnetic tensors are treated as i-tensors).
 */
public final class MaterialTensor implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Kind {
        ELASTIC_STIFFNESS(4,"uuuu",false,true,true,true), ELASTIC_COMPLIANCE(4,"llll",false,true,true,true),
        DIELECTRIC(2,"uu",false,true,false,false), THERMAL_CONDUCTIVITY(2,"uu",false,true,false,false), MAGNETIC_SUSCEPTIBILITY(2,"uu",false,true,false,false),
        THERMAL_EXPANSION(2,"ll",false,true,false,false), OPTICAL_GYRATION(2,"uu",true,true,false,false),
        PIEZOELECTRIC(3,"uuu",false,false,true,false), SECOND_HARMONIC(3,"uuu",false,false,true,false), PYROELECTRIC(1,"u",false,false,false,false),
        STRESS(2,"uu",false,true,false,false), STRAIN(2,"ll",false,true,false,false);
        final int rank; final String variance; final boolean axial,sym01,symLast,major;
        Kind(int rank,String variance,boolean axial,boolean sym01,boolean symLast,boolean major) { this.rank=rank; this.variance=variance; this.axial=axial; this.sym01=sym01; this.symLast=symLast; this.major=major; }
        public int rank() { return rank; }
        public boolean axial() { return axial; }
    }
    private final Kind kind; private final Rational[][] metric; private final Rational[] c;
    public MaterialTensor(Kind kind,RationalMatrix frameMetric,RationalTensor components) { this(kind,Cx.arr(frameMetric),components==null?null:components.entries().toArray(new Rational[0]),components==null?null:components.shape()); }
    private MaterialTensor(Kind kind,Rational[][] g,Rational[] comps,List<Integer> shape) {
        if(kind==null || comps==null) throw MathFailure.invalid("kind and components required"); Cx.requireSquare(g,3,"frame metric"); if(!Cx.positiveDefinite(g)) throw MathFailure.invalid("frame metric must be positive definite");
        if(shape!=null) { if(shape.size()!=kind.rank) throw MathFailure.invalid(kind+" has rank "+kind.rank); for(int s:shape) if(s!=3) throw MathFailure.invalid("material tensors are 3-dimensional"); }
        if(comps.length!=pow3(kind.rank)) throw MathFailure.invalid("component count mismatch");
        this.kind=kind; this.metric=Cx.copy(g); this.c=comps.clone();
        if(!intrinsicSymmetric()) throw MathFailure.invalid(kind+" components violate the intrinsic index symmetries");
    }
    static MaterialTensor of(Kind k,Rational[][] g,Rational[] comps) { return new MaterialTensor(k,g,comps,null); }
    static int pow3(int r) { int n=1; for(int i=0;i<r;i++) n*=3; return n; }
    public Kind kind() { return kind; }
    public RationalMatrix frameMetric() { return Cx.mat(metric); }
    public RationalTensor components() { int[] s=new int[kind.rank]; Arrays.fill(s,3); return new RationalTensor(s,c.clone()); }
    public Rational get(int... idx) { return c[flat(idx)]; }
    static int flat(int[] idx) { int f=0; for(int i:idx) f=3*f+i; return f; }
    static int[] unflat(int f,int r) { int[] idx=new int[r]; for(int i=r-1;i>=0;i--) { idx[i]=f%3; f/=3; } return idx; }
    /** Permutations of index positions encoding the intrinsic symmetries of the kind. */
    List<int[]> symmetries() { List<int[]> p=new ArrayList<>(); int r=kind.rank;
        if(kind.sym01 && r>=2) { int[] s=id(r); s[0]=1; s[1]=0; p.add(s); }
        if(kind.symLast && r>=3) { int[] s=id(r); s[r-2]=r-1; s[r-1]=r-2; p.add(s); }
        if(kind.major) p.add(new int[]{2,3,0,1}); return p; }
    static int[] id(int r) { int[] s=new int[r]; for(int i=0;i<r;i++) s[i]=i; return s; }
    private boolean intrinsicSymmetric() { for(int[] perm:symmetries()) for(int f=0;f<c.length;f++) { int[] i=unflat(f,kind.rank),j=new int[kind.rank]; for(int k=0;k<kind.rank;k++) j[k]=i[perm[k]]; if(!c[f].equals(c[flat(j)])) return false; } return true; }
    /** Linear action on components (as a matrix acting on the flattened component vector). */
    Rational[][] actionMatrix(Rational[][] w) {
        Rational[][] wc=w,wl=Cx.t(Cx.inv(w)); Rational sign=kind.axial?Cx.det(w):Rational.ONE; int n=c.length; Rational[][] a=new Rational[n][n];
        for(int f=0;f<n;f++) { int[] i=unflat(f,kind.rank); for(int g=0;g<n;g++) { int[] j=unflat(g,kind.rank); Rational p=sign;
            for(int k=0;k<kind.rank && p.signum()!=0;k++) p=p.multiply(kind.variance.charAt(k)=='u'?wc[i[k]][j[k]]:wl[i[k]][j[k]]); a[f][g]=p; } }
        return a;
    }
    /** Tensor transformed by x -> W x (W invertible rational); the frame metric becomes W^-T G W^-1. */
    public MaterialTensor transform(RationalMatrix w) { Rational[][] m=Cx.arr(w); Cx.requireSquare(m,3,"transformation"); Rational[][] wi=Cx.inv(m);
        return new MaterialTensor(kind,Cx.mul(Cx.mul(Cx.t(wi),metric),wi),Cx.mul(actionMatrix(m),c),null); }
    /** True iff g preserves the frame metric and fixes the tensor. Session 27 (T818): a group that does not preserve the frame
     * metric is not a symmetry of the frame, consistent with symmetrize/invariantBasis (which reject it); the predicate stays total
     * and returns false instead of reporting a merely formal coordinate invariance. */
    public boolean isInvariantUnder(PointGroup g) { if(!g.preservesMetric(Lattice.of(metric))) return false; for(Rational[][] w:g.els()) if(!Arrays.equals(Cx.mul(actionMatrix(w),c),c)) return false; return true; }
    /** Reynolds projection (1/|G|) sum_g g.T onto the invariant subspace. */
    public MaterialTensor symmetrize(PointGroup g) { checkGroup(g); Rational[] s=new Rational[c.length]; Arrays.fill(s,Rational.ZERO); for(Rational[][] w:g.els()) s=Cx.add(s,Cx.mul(actionMatrix(w),c)); return new MaterialTensor(kind,metric,Cx.scale(s,Rational.of(1,g.order())),null); }
    private void checkGroup(PointGroup g) { if(!g.preservesMetric(Lattice.of(metric))) throw MathFailure.undefined("point group does not preserve the frame metric"); }
    /** Exact basis of tensors of this kind invariant under the point group (the number of independent constants is its size). */
    public static List<MaterialTensor> invariantBasis(Kind kind,RationalMatrix frameMetric,PointGroup g) {
        Rational[][] gm=Cx.arr(frameMetric); MaterialTensor zero=of(kind,gm,zeros(pow3(kind.rank))); zero.checkGroup(g); int n=pow3(kind.rank); List<Rational[]> rows=new ArrayList<>();
        for(Rational[][] w:SpaceGroup.minimalGenerators(g.els())) { Rational[][] a=zero.actionMatrix(w); for(int i=0;i<n;i++) { Rational[] r=a[i].clone(); r[i]=r[i].subtract(Rational.ONE); rows.add(r); } }
        for(int[] perm:zero.symmetries()) for(int f=0;f<n;f++) { int[] i=unflat(f,kind.rank),j=new int[kind.rank]; for(int k=0;k<kind.rank;k++) j[k]=i[perm[k]]; int t=flat(j); if(t==f) continue; Rational[] r=zeros(n); r[f]=Rational.ONE; r[t]=Rational.of(-1); rows.add(r); }
        List<MaterialTensor> out=new ArrayList<>(); if(rows.isEmpty()) rows.add(zeros(n));
        for(RationalVector v:new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) out.add(of(kind,gm,Cx.arr(v)));
        return out;
    }
    static Rational[] zeros(int n) { Rational[] z=new Rational[n]; Arrays.fill(z,Rational.ZERO); return z; }
    // ----- elasticity (orthonormal frame, G = I) -----
    static final int[][] VOIGT={{0,0},{1,1},{2,2},{1,2},{0,2},{0,1}};
    private void requireOrthonormal() { if(!Cx.eq(metric,Cx.id(3))) throw MathFailure.undefined("Voigt/modulus formulas require an orthonormal Cartesian frame (G = I)"); }
    private void requireElastic() { if(kind!=Kind.ELASTIC_STIFFNESS && kind!=Kind.ELASTIC_COMPLIANCE) throw MathFailure.undefined("operation requires an elastic tensor"); }
    /** Voigt 6x6 matrix: stiffness C_ab = C_ijkl; compliance S_ab = w_a w_b S_ijkl with w = 1 (normal) or 2 (shear) (engineering strain convention). */
    public RationalMatrix voigt() { requireOrthonormal(); requireElastic(); Rational[][] v=new Rational[6][6];
        for(int a=0;a<6;a++) for(int b=0;b<6;b++) { Rational x=get(VOIGT[a][0],VOIGT[a][1],VOIGT[b][0],VOIGT[b][1]); if(kind==Kind.ELASTIC_COMPLIANCE) x=x.multiply(Rational.of(a<3?1:2)).multiply(Rational.of(b<3?1:2)); v[a][b]=x; }
        return Cx.mat(v); }
    public static MaterialTensor fromVoigt(Kind kind,RationalMatrix voigt) {
        if(kind!=Kind.ELASTIC_STIFFNESS && kind!=Kind.ELASTIC_COMPLIANCE) throw MathFailure.invalid("Voigt construction is defined for elastic tensors");
        Rational[][] v=Cx.arr(voigt); Cx.requireSquare(v,6,"Voigt matrix"); if(!Cx.symmetric(v)) throw MathFailure.invalid("Voigt matrix must be symmetric"); Rational[] c=new Rational[81];
        for(int f=0;f<81;f++) { int[] i=unflat(f,4); int a=voigtIndex(i[0],i[1]),b=voigtIndex(i[2],i[3]); Rational x=v[a][b]; if(kind==Kind.ELASTIC_COMPLIANCE) x=x.divide(Rational.of(a<3?1:2)).divide(Rational.of(b<3?1:2)); c[f]=x; }
        return of(kind,Cx.id(3),c); }
    static int voigtIndex(int i,int j) { if(i==j) return i; int s=i+j; return s==3?3:s==2?4:5; }
    /** Stiffness <-> compliance inversion (defined iff the Voigt matrix is invertible). */
    public MaterialTensor invert() { RationalMatrix v=voigt(); if(v.determinant().signum()==0) throw MathFailure.undefined("elastic tensor is singular"); return fromVoigt(kind==Kind.ELASTIC_STIFFNESS?Kind.ELASTIC_COMPLIANCE:Kind.ELASTIC_STIFFNESS,v.inverse()); }
    /** Mechanical stability: positive definiteness of the elastic energy (exact Sylvester test on the Voigt matrix). */
    public boolean isPositiveDefinite() { return Cx.positiveDefinite(Cx.arr(voigt())); }
    /** sigma^ij = C^ijkl eps_kl. */
    public RationalMatrix stress(RationalMatrix strain) { if(kind!=Kind.ELASTIC_STIFFNESS) throw MathFailure.undefined("stress needs a stiffness tensor"); Rational[][] e=sym(strain); Rational[][] s=Cx.zeros(3,3);
        for(int f=0;f<81;f++) { int[] i=unflat(f,4); s[i[0]][i[1]]=s[i[0]][i[1]].add(c[f].multiply(e[i[2]][i[3]])); } return Cx.mat(s); }
    /** Elastic energy density (1/2) eps C eps. */
    public Rational energyDensity(RationalMatrix strain) { Rational[][] s=Cx.arr(stress(strain)),e=sym(strain); Rational w=Rational.ZERO; for(int i=0;i<3;i++) for(int j=0;j<3;j++) w=w.add(s[i][j].multiply(e[i][j])); return w.divide(Rational.of(2)); }
    private static Rational[][] sym(RationalMatrix m) { Rational[][] a=Cx.arr(m); Cx.requireSquare(a,3,"strain"); if(!Cx.symmetric(a)) throw MathFailure.invalid("strain/stress must be symmetric"); return a; }
    /** Directional Young's modulus E(n) = |n|^4 / S_ijkl n_i n_j n_k n_l for a nonzero rational direction n (orthonormal frame). */
    public Rational youngsModulus(RationalVector n) { requireOrthonormal(); MaterialTensor s=kind==Kind.ELASTIC_STIFFNESS?invert():this; requireElastic(); Rational[] d=Cx.arr(n); Rational n2=Cx.dot(d,d); if(n2.signum()==0) throw MathFailure.undefined("zero direction");
        Rational q=Rational.ZERO; for(int f=0;f<81;f++) { int[] i=unflat(f,4); q=q.add(s.c[f].multiply(d[i[0]]).multiply(d[i[1]]).multiply(d[i[2]]).multiply(d[i[3]])); }
        if(q.signum()==0) throw MathFailure.undefined("compliance vanishes in this direction"); return n2.multiply(n2).divide(q); }
    /** Rows [K_V, G_V, K_R, G_R, K_H, G_H] (Voigt, Reuss, Hill = arithmetic mean), exact for orthonormal frames. */
    public RationalVector bulkShearModuli() { requireOrthonormal(); Rational[][] cv=Cx.arr((kind==Kind.ELASTIC_STIFFNESS?this:invert()).voigt()),sv=Cx.arr((kind==Kind.ELASTIC_COMPLIANCE?this:invert()).voigt());
        Rational a=cv[0][0].add(cv[1][1]).add(cv[2][2]),b=cv[1][2].add(cv[0][2]).add(cv[0][1]),cc=cv[3][3].add(cv[4][4]).add(cv[5][5]);
        Rational kv=a.add(b.multiply(Rational.of(2))).divide(Rational.of(9)),gv=a.subtract(b).add(cc.multiply(Rational.of(3))).divide(Rational.of(15));
        Rational sa=sv[0][0].add(sv[1][1]).add(sv[2][2]),sb=sv[1][2].add(sv[0][2]).add(sv[0][1]),sc=sv[3][3].add(sv[4][4]).add(sv[5][5]);
        Rational kr=Rational.ONE.divide(sa.add(sb.multiply(Rational.of(2)))),gr=Rational.of(15).divide(sa.subtract(sb).multiply(Rational.of(4)).add(sc.multiply(Rational.of(3))));
        Rational h=Rational.of(1,2); return new RationalVector(kv,gv,kr,gr,kv.add(kr).multiply(h),gv.add(gr).multiply(h)); }
    /** Isotropic stiffness from Lame constants (lambda, mu). */
    public static MaterialTensor isotropicStiffness(Rational lambda,Rational mu) { Rational[] c=new Rational[81]; for(int f=0;f<81;f++) { int[] i=unflat(f,4); Rational x=Rational.ZERO;
        if(i[0]==i[1] && i[2]==i[3]) x=x.add(lambda); if(i[0]==i[2] && i[1]==i[3]) x=x.add(mu); if(i[0]==i[3] && i[1]==i[2]) x=x.add(mu); c[f]=x; } return of(Kind.ELASTIC_STIFFNESS,Cx.id(3),c); }
    @Override public boolean equals(Object o) { return o instanceof MaterialTensor && kind==((MaterialTensor)o).kind && Cx.eq(metric,((MaterialTensor)o).metric) && Arrays.equals(c,((MaterialTensor)o).c); }
    @Override public int hashCode() { return kind.hashCode()*31+Arrays.hashCode(c); }
    @Override public String toString() { return kind+"(rank "+kind.rank+")"; }

    /** Symmetric second-rank tensor helpers (stress/strain in an orthonormal frame) on plain rational matrices. */
    public static final class SecondRank {
        private SecondRank() { }
        public static RationalMatrix symmetricPart(RationalMatrix m) { return m.add(m.transpose()).scale(Rational.of(1,2)); }
        public static RationalMatrix antisymmetricPart(RationalMatrix m) { return m.subtract(m.transpose()).scale(Rational.of(1,2)); }
        public static RationalMatrix deviatoric(RationalMatrix m) { return m.subtract(RationalMatrix.identity(m.rows()).scale(m.trace().divide(Rational.of(m.rows())))); }
        /** (I1, I2, I3): trace, sum of principal 2x2 minors, determinant. */
        public static RationalVector invariants(RationalMatrix m) { Rational[][] a=Cx.arr(m); Cx.requireSquare(a,3,"tensor"); Rational i2=Rational.ZERO;
            for(int i=0;i<3;i++) for(int j=i+1;j<3;j++) i2=i2.add(a[i][i].multiply(a[j][j]).subtract(a[i][j].multiply(a[j][i])));
            return new RationalVector(m.trace(),i2,m.determinant()); }
        /** Certified principal values of a symmetric tensor (roots of its characteristic polynomial). */
        public static RealRoots principalValues(RationalMatrix m,Rational tolerance) { if(!Cx.symmetric(Cx.arr(m))) throw MathFailure.invalid("principal values require a symmetric tensor"); return new RealRoots(m.characteristicPolynomial(),tolerance); }
        /** R T R^T for a rational orthogonal R. */
        public static RationalMatrix rotate(RationalMatrix t,RationalMatrix r) { Rotations.requireOrthogonal(Cx.arr(r)); return r.multiply(t).multiply(r.transpose()); }
    }
}
