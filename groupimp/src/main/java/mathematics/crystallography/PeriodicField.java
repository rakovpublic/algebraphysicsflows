package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import java.io.Serializable;
import java.util.*;

/**
 * A c-component field on the finite periodic grid Z^3 / diag(n1,n2,n3) Z^3 (a finite supercell sampling), with values in the
 * cyclotomic field Q(zeta_N), N = lcm(n1,n2,n3). Component count c = 1 (scalar), 3 (vector) or 9 (rank-2 tensor) etc.
 * DFT convention: F(k) = sum_x f(x) zeta^{-k.x}, inverse f(x) = (1/|grid|) sum_k F(k) zeta^{k.x}, with k.x = sum k_i x_i / n_i.
 * This is the finite Fourier transform on the quotient group, not the distributional transform of an infinite crystal.
 */
public final class PeriodicField implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_POINTS=4096;
    private final int[] n; private final int components; private final int order; private final RationalCyclotomic[][] values;
    public PeriodicField(int[] grid,int components,List<List<RationalCyclotomic>> values) {
        this(grid,components,toArray(grid,components,values));
    }
    PeriodicField(int[] grid,int components,RationalCyclotomic[][] v) {
        if(grid==null || grid.length!=3) throw MathFailure.invalid("grid must have three sizes");
        long size=1; for(int x:grid) { if(x<1) throw MathFailure.invalid("grid sizes must be positive"); size*=x; }
        if(size>MAX_POINTS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"grid larger than "+MAX_POINTS+" points");
        if(components<1 || components>27) throw MathFailure.invalid("component count must be 1..27");
        int ord=(int)Cx.lcm(Cx.lcm(grid[0],grid[1]),grid[2]); if(ord>4096) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"cyclotomic order exceeds 4096");
        if(v.length!=size) throw MathFailure.invalid("value count must equal grid size");
        RationalCyclotomic[][] c=new RationalCyclotomic[(int)size][components];
        for(int i=0;i<size;i++) { if(v[i]==null || v[i].length!=components) throw MathFailure.invalid("every grid point needs "+components+" components"); for(int j=0;j<components;j++) c[i][j]=embed(v[i][j],ord); }
        this.n=grid.clone(); this.components=components; this.order=ord; this.values=c;
    }
    private static RationalCyclotomic[][] toArray(int[] grid,int comp,List<List<RationalCyclotomic>> values) { if(values==null) throw MathFailure.invalid("null values"); RationalCyclotomic[][] r=new RationalCyclotomic[values.size()][]; for(int i=0;i<r.length;i++) { if(values.get(i)==null) throw MathFailure.invalid("null value row"); r[i]=values.get(i).toArray(new RationalCyclotomic[0]); } return r; }
    /** Embed x in Q(zeta_a) into Q(zeta_N) (requires a | N) via zeta_a -> zeta_N^{N/a}. */
    static RationalCyclotomic embed(RationalCyclotomic x,int target) {
        if(x==null) throw MathFailure.invalid("null value"); int a=x.order(); if(a==target) return x; if(target%a!=0) throw MathFailure.undefined("Q(zeta_"+a+") does not embed in Q(zeta_"+target+")");
        RationalCyclotomic z=RationalCyclotomic.zeta(target).pow(target/a),r=RationalCyclotomic.zero(target),p=RationalCyclotomic.one(target);
        mathematics.calculus.Polynomial rep=x.representative(); for(int i=0;i<=rep.degree();i++) { r=r.add(p.scale(rep.coefficient(i))); p=p.multiply(z); } return r;
    }
    public static PeriodicField scalar(int[] grid,Rational[] values) { RationalCyclotomic[][] v=new RationalCyclotomic[values.length][1]; for(int i=0;i<values.length;i++) v[i][0]=RationalCyclotomic.fromRational(1,values[i]); return new PeriodicField(grid,1,v); }
    public int[] grid() { return n.clone(); }
    public int components() { return components; }
    public int size() { return values.length; }
    public int cyclotomicOrder() { return order; }
    public RationalCyclotomic value(int point,int component) { return values[point][component]; }
    int index(int a,int b,int c) { return ((Math.floorMod(a,n[0])*n[1])+Math.floorMod(b,n[1]))*n[2]+Math.floorMod(c,n[2]); }
    int[] coords(int i) { return new int[]{i/(n[1]*n[2]),(i/n[2])%n[1],i%n[2]}; }
    private RationalCyclotomic phase(int[] k,int[] x,int sign) { long e=0; for(int i=0;i<3;i++) e+=(long)k[i]*x[i]*(order/n[i]); e=Math.floorMod(sign*e,(long)order); return RationalCyclotomic.zeta(order).pow(e); }
    public PeriodicField fourier() { return transform(-1,Rational.ONE); }
    public PeriodicField inverseFourier() { return transform(1,Rational.of(1,values.length)); }
    private PeriodicField transform(int sign,Rational factor) {
        RationalCyclotomic[][] out=new RationalCyclotomic[values.length][components];
        for(int k=0;k<values.length;k++) { int[] kc=coords(k); for(int c=0;c<components;c++) out[k][c]=RationalCyclotomic.zero(order);
            for(int x=0;x<values.length;x++) { RationalCyclotomic p=phase(kc,coords(x),sign); for(int c=0;c<components;c++) out[k][c]=out[k][c].add(p.multiply(values[x][c])); }
            for(int c=0;c<components;c++) out[k][c]=out[k][c].scale(factor); }
        return new PeriodicField(n,components,out);
    }
    /** sum_x sum_c |f_c(x)|^2 (exact element of Q(zeta_N); real). */
    public RationalCyclotomic normSquared() { RationalCyclotomic s=RationalCyclotomic.zero(order); for(RationalCyclotomic[] v:values) for(RationalCyclotomic x:v) s=s.add(x.multiply(x.conjugate())); return s; }
    public PeriodicField add(PeriodicField o) { compatible(o); RationalCyclotomic[][] r=new RationalCyclotomic[values.length][components]; for(int i=0;i<values.length;i++) for(int c=0;c<components;c++) r[i][c]=values[i][c].add(o.values[i][c]); return new PeriodicField(n,components,r); }
    /** Componentwise cyclic convolution (f*g)(x) = sum_y f(y) g(x-y). */
    public PeriodicField convolve(PeriodicField o) { return conv(o,false); }
    /** Cyclic cross-correlation (f star g)(x) = sum_y conj(f(y)) g(x+y). */
    public PeriodicField correlate(PeriodicField o) { return conv(o,true); }
    private PeriodicField conv(PeriodicField o,boolean corr) { compatible(o); RationalCyclotomic[][] r=new RationalCyclotomic[values.length][components];
        for(int x=0;x<values.length;x++) { int[] xc=coords(x); for(int c=0;c<components;c++) r[x][c]=RationalCyclotomic.zero(order);
            for(int y=0;y<values.length;y++) { int[] yc=coords(y); int j=corr?index(xc[0]+yc[0],xc[1]+yc[1],xc[2]+yc[2]):index(xc[0]-yc[0],xc[1]-yc[1],xc[2]-yc[2]);
                for(int c=0;c<components;c++) r[x][c]=r[x][c].add((corr?values[y][c].conjugate():values[y][c]).multiply(o.values[j][c])); } }
        return new PeriodicField(n,components,r); }
    /** Pointwise product (used to check the convolution theorem F(f*g) = F(f) F(g)). */
    public PeriodicField multiplyPointwise(PeriodicField o) { compatible(o); RationalCyclotomic[][] r=new RationalCyclotomic[values.length][components]; for(int i=0;i<values.length;i++) for(int c=0;c<components;c++) r[i][c]=values[i][c].multiply(o.values[i][c]); return new PeriodicField(n,components,r); }
    /** Translation (T_t f)(x) = f(x - t) by a grid vector t. */
    public PeriodicField translate(int[] t) { if(t==null || t.length!=3) throw MathFailure.invalid("translation needs 3 grid steps"); RationalCyclotomic[][] r=new RationalCyclotomic[values.length][]; for(int x=0;x<values.length;x++) { int[] c=coords(x); r[x]=values[index(c[0]-t[0],c[1]-t[1],c[2]-t[2])].clone(); } return new PeriodicField(n,components,r); }
    /**
     * Scalar-field action of an integral point operation W of the grid group (W must map the grid lattice diag(n) Z^3 into itself in
     * grid coordinates): (W f)(x) = f(W^-1 x). Reciprocal coefficients transform by F'(k) = F(W^T k).
     */
    public PeriodicField act(Rational[][] w) { if(components!=1) throw MathFailure.undefined("symmetry action implemented for scalar fields");
        if(!Cx.isInteger(Cx.mul(Cx.mul(Cx.inv(diag()),w),diag())) || !Cx.isInteger(w)) throw MathFailure.undefined("operation does not preserve the sampling grid");
        Rational[][] wi=Cx.inv(w); RationalCyclotomic[][] r=new RationalCyclotomic[values.length][];
        for(int x=0;x<values.length;x++) { int[] c=coords(x); Rational[] y=Cx.mul(wi,Cx.ints(c[0],c[1],c[2])); r[x]=values[index(y[0].numerator().intValue(),y[1].numerator().intValue(),y[2].numerator().intValue())].clone(); }
        return new PeriodicField(n,components,r); }
    private Rational[][] diag() { Rational[][] d=Cx.zeros(3,3); for(int i=0;i<3;i++) d[i][i]=Rational.of(n[i]); return d; }
    /** Reciprocal support: indices k with some nonzero Fourier coefficient. */
    public List<Integer> support() { List<Integer> s=new ArrayList<>(); for(int i=0;i<values.length;i++) for(RationalCyclotomic x:values[i]) if(!x.isZero()) { s.add(i); break; } return s; }
    private void compatible(PeriodicField o) { if(!Arrays.equals(n,o.n) || components!=o.components) throw MathFailure.undefined("fields live on different grids or component spaces"); }
    @Override public boolean equals(Object o) { if(!(o instanceof PeriodicField)) return false; PeriodicField p=(PeriodicField)o; if(!Arrays.equals(n,p.n) || components!=p.components) return false;
        for(int i=0;i<values.length;i++) for(int c=0;c<components;c++) if(!values[i][c].subtract(p.values[i][c]).isZero()) return false; return true; }
    @Override public int hashCode() { return Arrays.hashCode(n)*31+components; }
    @Override public String toString() { return "PeriodicField("+Arrays.toString(n)+", c="+components+")"; }
}
