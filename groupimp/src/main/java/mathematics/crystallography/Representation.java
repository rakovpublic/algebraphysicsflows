package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Rational matrix representation rho : G -> GL(d, Q) of a crystallographic point group G (elements in canonical order).
 * Membership: one d x d rational matrix per element, rho(identity) = I and rho(gh) = rho(g) rho(h) for all pairs (checked exactly).
 * Characters are rational. Absolute irreducibility is decided by <chi,chi> = 1; Q-irreducible but not absolutely irreducible
 * representations (e.g. the 2-dimensional rational form of 4) are detected via dim End_G(V) but not split over a field extension.
 */
public final class Representation implements Serializable {
    private static final long serialVersionUID=1L;
    private final PointGroup group; private final List<Rational[][]> images; private final int dim;
    public Representation(PointGroup group,List<RationalMatrix> matrices) { this(group,PointGroup.arrays(matrices),true); }
    Representation(PointGroup group,List<Rational[][]> mats,boolean check) {
        if(group==null || mats==null || mats.size()!=group.order()) throw MathFailure.invalid("one matrix per group element is required");
        int d=mats.get(0).length; if(d<1 || d>144) throw MathFailure.invalid("representation dimension must be 1..144"); for(Rational[][] m:mats) Cx.requireSquare(m,d,"representation matrix");
        this.group=group; this.images=new ArrayList<>(); for(Rational[][] m:mats) images.add(Cx.copy(m)); this.dim=d;
        if(check) { List<Rational[][]> g=group.els(); if(!Cx.eq(images.get(group.indexOf(Cx.id(3))),Cx.id(d))) throw MathFailure.invalid("rho(e) must be the identity");
            for(int i=0;i<g.size();i++) for(int j=0;j<g.size();j++) if(!Cx.eq(Cx.mul(images.get(i),images.get(j)),images.get(group.indexOf(Cx.mul(g.get(i),g.get(j)))))) throw MathFailure.invalid("matrices do not form a homomorphism"); }
    }
    public PointGroup group() { return group; }
    public int dimension() { return dim; }
    public RationalMatrix image(int element) { return Cx.mat(images.get(element)); }
    public static Representation trivial(PointGroup g) { List<Rational[][]> m=new ArrayList<>(); for(int i=0;i<g.order();i++) m.add(Cx.id(1)); return new Representation(g,m,false); }
    /** Polar-vector representation W (in the lattice basis of G). */
    public static Representation vector(PointGroup g) { return new Representation(g,new ArrayList<>(g.els()),false); }
    /** Axial-vector (pseudovector) representation det(W) W. */
    public static Representation axialVector(PointGroup g) { List<Rational[][]> m=new ArrayList<>(); for(Rational[][] w:g.els()) m.add(Cx.scale(w,Cx.det(w))); return new Representation(g,m,false); }
    /** One-dimensional determinant representation. */
    public static Representation determinant(PointGroup g) { List<Rational[][]> m=new ArrayList<>(); for(Rational[][] w:g.els()) m.add(new Rational[][]{{Cx.det(w)}}); return new Representation(g,m,false); }
    /**
     * Mechanical (displacement) representation at q = 0 for sites x_i permuted by the space-group operations with linear parts in G:
     * (rho(g) u)_{pi(i)} = W u_i. Every element of G must be the linear part of some representative of the space group.
     */
    public static Representation mechanical(SpaceGroup sg,List<Rational[]> sites) {
        PointGroup g=sg.pointGroup(); int n=sites.size(); List<Rational[][]> m=new ArrayList<>();
        for(Rational[][] w:g.els()) { SymmetryOperation op=null; for(SymmetryOperation o:sg.representatives()) if(Cx.eq(o.W(),w)) { op=o; break; }
            Rational[][] r=Cx.zeros(3*n,3*n); for(int i=0;i<n;i++) { Rational[] y=op.apply(sites.get(i)); int t=-1; for(int j=0;j<n;j++) if(Cx.isInteger(Cx.sub(y,sites.get(j)))) t=j;
                if(t<0) throw MathFailure.undefined("site set is not invariant under the space group"); for(int a=0;a<3;a++) for(int b=0;b<3;b++) r[3*t+a][3*i+b]=w[a][b]; }
            m.add(r); }
        return new Representation(g,m,true);
    }
    public RationalVector character() { Rational[] c=new Rational[images.size()]; for(int i=0;i<c.length;i++) { Rational s=Rational.ZERO; for(int k=0;k<dim;k++) s=s.add(images.get(i)[k][k]); c[i]=s; } return Cx.vec(c); }
    /** <chi_1, chi_2> = (1/|G|) sum_g chi_1(g) chi_2(g^-1) (rational characters). */
    public static Rational characterInnerProduct(PointGroup g,Rational[] a,Rational[] b) { if(a.length!=g.order() || b.length!=g.order()) throw MathFailure.invalid("character length must equal |G|");
        Rational s=Rational.ZERO; for(int i=0;i<g.order();i++) s=s.add(a[i].multiply(b[g.indexOf(Cx.inv(g.els().get(i)))])); return s.divide(Rational.of(g.order())); }
    public boolean isAbsolutelyIrreducible() { Rational[] c=Cx.arr(character()); return characterInnerProduct(group,c,c).equals(Rational.ONE); }
    public Representation directSum(Representation o) { same(o); List<Rational[][]> m=new ArrayList<>(); for(int i=0;i<images.size();i++) { Rational[][] r=Cx.zeros(dim+o.dim,dim+o.dim);
        for(int a=0;a<dim;a++) for(int b=0;b<dim;b++) r[a][b]=images.get(i)[a][b]; for(int a=0;a<o.dim;a++) for(int b=0;b<o.dim;b++) r[dim+a][dim+b]=o.images.get(i)[a][b]; m.add(r); } return new Representation(group,m,false); }
    public Representation tensorProduct(Representation o) { same(o); if(dim*o.dim>144) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"tensor product dimension exceeds 144"); List<Rational[][]> m=new ArrayList<>();
        for(int i=0;i<images.size();i++) { Rational[][] r=new Rational[dim*o.dim][dim*o.dim]; for(int a=0;a<dim;a++) for(int b=0;b<dim;b++) for(int c=0;c<o.dim;c++) for(int d=0;d<o.dim;d++) r[a*o.dim+c][b*o.dim+d]=images.get(i)[a][b].multiply(o.images.get(i)[c][d]); m.add(r); }
        return new Representation(group,m,false); }
    /** Restriction to a subgroup H of G (same basis). */
    public Representation restrict(PointGroup h) { if(!h.isSubgroupOf(group)) throw MathFailure.undefined("not a subgroup"); List<Rational[][]> m=new ArrayList<>(); for(Rational[][] e:h.els()) m.add(images.get(group.indexOf(e))); return new Representation(h,m,false); }
    /** Induced representation Ind_H^G of this representation of the subgroup H (this.group) to the supergroup G. */
    public Representation induce(PointGroup g) {
        if(!group.isSubgroupOf(g)) throw MathFailure.undefined("not a subgroup"); List<Rational[][]> reps=new ArrayList<>(); Set<String> covered=new HashSet<>();
        for(Rational[][] t:g.els()) if(!covered.contains(Cx.key(t))) { reps.add(t); for(Rational[][] h:group.els()) covered.add(Cx.key(Cx.mul(t,h))); }
        int k=reps.size(),n=k*dim; if(n>144) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"induced dimension exceeds 144"); List<Rational[][]> m=new ArrayList<>();
        for(Rational[][] x:g.els()) { Rational[][] r=Cx.zeros(n,n); for(int j=0;j<k;j++) { Rational[][] y=Cx.mul(x,reps.get(j)); for(int i=0;i<k;i++) { Rational[][] h=Cx.mul(Cx.inv(reps.get(i)),y);
                if(group.contains(h)) { Rational[][] b=images.get(group.indexOf(h)); for(int a=0;a<dim;a++) for(int c=0;c<dim;c++) r[i*dim+a][j*dim+c]=b[a][c]; } } } m.add(r); }
        return new Representation(g,m,true);
    }
    /** Basis of Hom_G(this, other): X with other(g) X = X this(g) for all g (exact). */
    public List<RationalMatrix> intertwiners(Representation o) { same(o); int p=o.dim,q=dim; List<Rational[]> rows=new ArrayList<>();
        for(Rational[][] gen:SpaceGroup.minimalGenerators(group.els())) { int i=group.indexOf(gen); Rational[][] a=o.images.get(i),b=images.get(i);
            for(int r=0;r<p;r++) for(int c=0;c<q;c++) { Rational[] row=new Rational[p*q]; Arrays.fill(row,Rational.ZERO);
                for(int k=0;k<p;k++) row[k*q+c]=row[k*q+c].add(a[r][k]); for(int k=0;k<q;k++) row[r*q+k]=row[r*q+k].subtract(b[k][c]); rows.add(row); } }
        List<RationalMatrix> out=new ArrayList<>(); if(rows.isEmpty()) { rows.add(new Rational[p*q]); Arrays.fill(rows.get(0),Rational.ZERO); }
        for(RationalVector v:new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) { Rational[][] x=new Rational[p][q]; for(int r=0;r<p;r++) for(int c=0;c<q;c++) x[r][c]=v.get(r*q+c); out.add(Cx.mat(x)); }
        return out; }
    /** Isotypic projector (chi(1)/|G|) sum_g chi(g^-1) rho(g) for a supplied absolutely irreducible rational character chi. */
    public RationalMatrix isotypicProjector(Rational[] chi) { if(!characterInnerProduct(group,chi,chi).equals(Rational.ONE)) throw MathFailure.undefined("supplied character is not absolutely irreducible");
        Rational[][] p=Cx.zeros(dim,dim); int e=group.indexOf(Cx.id(3)); for(int i=0;i<images.size();i++) p=Cx.add(p,Cx.scale(images.get(i),chi[group.indexOf(Cx.inv(group.els().get(i)))]));
        return Cx.mat(Cx.scale(p,chi[e].divide(Rational.of(group.order())))); }
    /** Multiplicity <chi_rho, chi> of a supplied irreducible character. */
    public Rational multiplicity(Rational[] chi) { return characterInnerProduct(group,Cx.arr(character()),chi); }
    /** Invariant (fixed) subspace basis. */
    public List<RationalVector> invariantSubspace() { List<Rational[]> rows=new ArrayList<>(); for(Rational[][] gen:SpaceGroup.minimalGenerators(group.els())) for(Rational[] r:Cx.sub(images.get(group.indexOf(gen)),Cx.id(dim))) rows.add(r);
        if(rows.isEmpty()) { List<RationalVector> all=new ArrayList<>(); for(int i=0;i<dim;i++) all.add(Cx.vec(Cx.col(Cx.id(dim),i))); return all; } return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace(); }
    /** Character of the restriction to an invariant subspace spanned by the given basis (exact; fails if not invariant). */
    public RationalVector characterOnSubspace(List<RationalVector> basis) { Rational[][] e=new Rational[dim][basis.size()]; for(int j=0;j<basis.size();j++) for(int i=0;i<dim;i++) e[i][j]=basis.get(j).get(i);
        RationalMatrix em=Cx.mat(e),left=em.transpose().multiply(em).inverse().multiply(em.transpose()); Rational[] c=new Rational[images.size()];
        for(int i=0;i<images.size();i++) { RationalMatrix img=Cx.mat(images.get(i)).multiply(em),coef=left.multiply(img); if(!Cx.eq(Cx.arr(em.multiply(coef)),Cx.arr(img))) throw MathFailure.undefined("subspace is not invariant"); c[i]=coef.trace(); }
        return Cx.vec(c); }
    /** Selection rule: <f| O |i> may be nonzero only if the trivial representation occurs in chi_f* chi_O chi_i (rational characters). */
    public static boolean allowedBySymmetry(PointGroup g,Rational[] chiFinal,Rational[] chiOperator,Rational[] chiInitial) { Rational[] p=new Rational[g.order()]; for(int i=0;i<p.length;i++) p[i]=chiFinal[g.indexOf(Cx.inv(g.els().get(i)))].multiply(chiOperator[i]).multiply(chiInitial[i]);
        Rational[] one=new Rational[g.order()]; Arrays.fill(one,Rational.ONE); return characterInnerProduct(g,p,one).signum()!=0; }
    /** Little co-group of a reciprocal (row) vector k: {W : k W^-1 - k integral}. */
    public static PointGroup littleCoGroup(PointGroup g,Rational[] k) { List<Rational[][]> r=new ArrayList<>(); for(Rational[][] w:g.els()) if(Cx.isInteger(Cx.sub(Cx.rowMul(k,Cx.inv(w)),k))) r.add(w); return PointGroup.of(r); }
    private void same(Representation o) { if(!group.equals(o.group)) throw MathFailure.undefined("representations of different groups"); }
    @Override public boolean equals(Object o) { if(!(o instanceof Representation) || !group.equals(((Representation)o).group) || dim!=((Representation)o).dim) return false; for(int i=0;i<images.size();i++) if(!Cx.eq(images.get(i),((Representation)o).images.get(i))) return false; return true; }
    @Override public int hashCode() { return group.hashCode()*31+dim; }
    @Override public String toString() { return "Representation(dim "+dim+", |G|="+group.order()+")"; }
}
