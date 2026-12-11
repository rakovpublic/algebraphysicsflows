package mathematics.representation;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.PolynomialFactorization;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * The real Lie algebra L spanned over Q by the bracket closure of supplied n x n rational matrices acting on V = Q^n,
 * optionally with a supplied symmetric metric G on V.
 *
 * <p>Nothing about the generators is assumed. The basis is the exact commutator closure. Compactness is certified only
 * by the exact sufficient criterion: G positive definite (Sylvester minors) and every basis element G-skew, which makes
 * the closure of exp(L) a compact subgroup of SO(V,G) and the trace form negative definite (also checked). For a compact
 * L, L = Z(L) (+) [L,L] with [L,L] semisimple. The Q-simple ideals of [L,L] are the kernels ker p_i(gamma) for a
 * primitive element gamma of the centroid (the commutant of ad L on [L,L]), and an ideal is absolutely simple iff its
 * centroid has degree 1. For a compact absolutely simple ideal, the complexification is simple and its dimension
 * determines the type only for dimensions 3 (su2), 8 (su3), 10 (so5=sp2), 14 (g2) and 15 (su4); other dimensions are
 * reported without a name. A compact Lie algebra found this way is a mathematical candidate, not a selected gauge algebra.</p>
 */
public final class MatrixLieAlgebra implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=80;
    private final int n;
    private final List<RationalMatrix> basis;
    private final RationalMatrix metric;
    private final String label;

    private MatrixLieAlgebra(String label,int n,List<RationalMatrix> basis,RationalMatrix metric) { this.label=label; this.n=n; this.basis=Collections.unmodifiableList(basis); this.metric=metric; }
    /** Commutator closure of the generators (cap on the Lie dimension); the metric may be null. */
    public static MatrixLieAlgebra closure(String label,List<RationalMatrix> generators,RationalMatrix metric) {
        if(generators.isEmpty()) throw MathFailure.invalid("At least one generator is required");
        int n=generators.get(0).rows(); if(n<1||n>64) throw MathFailure.invalid("Representation dimension must be 1..64");
        for(RationalMatrix g:generators) if(g.rows()!=n||g.columns()!=n) throw MathFailure.invalid("Generators must be square of a common size");
        if(metric!=null) { if(metric.rows()!=n||metric.columns()!=n||!metric.equals(metric.transpose())) throw MathFailure.invalid("Metric must be a symmetric matrix of the representation size"); }
        Echelon e=new Echelon(n*n); List<RationalMatrix> b=new ArrayList<>();
        for(RationalMatrix g:generators) if(e.add(Echelon.flatten(g))) b.add(g);
        for(int i=0;i<b.size();i++) for(int j=0;j<i;j++) { RationalMatrix c=b.get(i).multiply(b.get(j)).subtract(b.get(j).multiply(b.get(i))); if(e.add(Echelon.flatten(c))) { b.add(c); if(b.size()>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Lie closure exceeds dimension "+MAX_DIMENSION); } }
        if(b.isEmpty()) throw MathFailure.undefined("The generators span the zero Lie algebra");
        return new MatrixLieAlgebra(label==null?"L":label,n,b,metric);
    }
    public int dimension() { return basis.size(); }
    public int representationDimension() { return n; }
    public List<RationalMatrix> basis() { return basis; }
    public RationalMatrix metric() { if(metric==null) throw MathFailure.undefined("No metric supplied"); return metric; }
    public boolean hasMetric() { return metric!=null; }
    public String label() { return label; }
    private Echelon span() { Echelon e=new Echelon(n*n); for(RationalMatrix b:basis) e.add(Echelon.flatten(b)); return e; }
    static RationalMatrix bracket(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    /** Structure constants f[a][b][c] with [X_a,X_b] = sum_c f_ab^c X_c. */
    public Rational[][][] structureConstants() {
        int d=dimension(); Echelon e=span(); Rational[][][] f=new Rational[d][d][];
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Rational[] c=e.coordinates(Echelon.flatten(bracket(basis.get(a),basis.get(b)))); if(c==null) throw new IllegalStateException("Closure lost a bracket"); f[a][b]=c; }
        return f;
    }
    /** L as an anticommutative algebra (its Lie bracket), usable by the non-associative framework. */
    public SparseAlgebra asAlgebra() { Rational[][][] f=structureConstants(); return new SparseAlgebra(label+"(bracket)",f); }
    /** V as a Lie module (right action = minus left action) over asAlgebra(). */
    public NonAssociativeBimodule asModule() { return NonAssociativeBimodule.lieModule(asAlgebra(),basis); }
    public RationalMatrix adjoint(int a) { Rational[][][] f=structureConstants(); return adjoint(f,a); }
    static RationalMatrix adjoint(Rational[][][] f,int a) { int d=f.length; Rational[][] m=new Rational[d][d]; for(int b=0;b<d;b++) for(int c=0;c<d;c++) m[c][b]=f[a][b][c]; return new RationalMatrix(m); }
    public RationalMatrix killingForm() { Rational[][][] f=structureConstants(); int d=f.length; List<RationalMatrix> ad=new ArrayList<>(); for(int a=0;a<d;a++) ad.add(adjoint(f,a)); Rational[][] k=new Rational[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) k[a][b]=ad.get(a).multiply(ad.get(b)).trace(); return new RationalMatrix(k); }
    public RationalMatrix traceForm() { int d=dimension(); Rational[][] k=new Rational[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) k[a][b]=basis.get(a).multiply(basis.get(b)).trace(); return new RationalMatrix(k); }
    /** Exact positive definiteness of a symmetric rational matrix by leading principal minors. */
    public static boolean positiveDefinite(RationalMatrix g) {
        if(!g.equals(g.transpose())) return false; int k=g.rows(); Rational[][] a=new Rational[k][k]; for(int i=0;i<k;i++) for(int j=0;j<k;j++) a[i][j]=g.get(i,j);
        for(int p=0;p<k;p++) { if(a[p][p].signum()<=0) return false; for(int i=p+1;i<k;i++) { if(a[i][p].signum()==0) continue; Rational f=a[i][p].divide(a[p][p]); for(int j=p;j<k;j++) if(a[p][j].signum()!=0) a[i][j]=a[i][j].subtract(f.multiply(a[p][j])); } }
        return true; // symmetric Gaussian elimination without pivoting: all pivots positive iff positive definite
    }
    public boolean metricSkew() { if(metric==null) return false; for(RationalMatrix x:basis) if(!x.transpose().multiply(metric).add(metric.multiply(x)).isZero()) return false; return true; }
    /** Exact compactness certificate: positive-definite metric, G-skew basis and negative-definite trace form. */
    public boolean compactCertificate() { return metric!=null&&positiveDefinite(metric)&&metricSkew()&&positiveDefinite(traceForm().scale(Rational.of(-1))); }
    public List<RationalMatrix> center() {
        int d=dimension(); Rational[][][] f=structureConstants(); SparseRationalSystem s=new SparseRationalSystem(d);
        for(int b=0;b<d;b++) for(int c=0;c<d;c++) { Map<Integer,Rational> eq=new HashMap<>(); for(int a=0;a<d;a++) if(f[a][b][c].signum()!=0) eq.put(a,f[a][b][c]); if(!eq.isEmpty()) s.add(eq); }
        return combinations(s.nullspace());
    }
    private List<RationalMatrix> combinations(List<RationalVector> coefficients) { List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:coefficients) out.add(combination(SparseAlgebra.toArray(v))); return out; }
    private RationalMatrix combination(Rational[] c) { RationalMatrix s=NonAssociativeBimodule.zero(n); for(int a=0;a<c.length;a++) if(c[a].signum()!=0) s=s.add(basis.get(a).scale(c[a])); return s; }
    public List<RationalMatrix> derivedAlgebra() { Echelon e=new Echelon(n*n); List<RationalMatrix> out=new ArrayList<>(); for(int a=0;a<dimension();a++) for(int b=0;b<a;b++) { RationalMatrix c=bracket(basis.get(a),basis.get(b)); if(e.add(Echelon.flatten(c))) out.add(c); } return out; }
    /** Operators on V commuting with all of L. */
    public List<RationalMatrix> moduleCommutant() {
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(RationalMatrix x:basis) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<n;k++) { if(x.get(k,j).signum()!=0) eq.merge(i*n+k,x.get(k,j),Rational::add); if(x.get(i,k).signum()!=0) eq.merge(k*n+j,x.get(i,k).negate(),Rational::add); } eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) out.add(Echelon.unflatten(SparseAlgebra.toArray(v),n,n)); return out;
    }

    /** A Q-simple ideal of [L,L] with its exact data. */
    public static final class SimpleIdeal implements Serializable {
        private static final long serialVersionUID=1L;
        public final List<RationalMatrix> basis; public final int centroidDegree; public final String compactType; public final RationalMatrix casimir; public final SortedMap<Rational,Integer> casimirSpectrum;
        SimpleIdeal(List<RationalMatrix> basis,int centroidDegree,String compactType,RationalMatrix casimir,SortedMap<Rational,Integer> spectrum) { this.basis=Collections.unmodifiableList(basis); this.centroidDegree=centroidDegree; this.compactType=compactType; this.casimir=casimir; this.casimirSpectrum=Collections.unmodifiableSortedMap(spectrum); }
        public int dimension() { return basis.size(); }
        @Override public String toString() { return "SimpleIdeal(dim "+basis.size()+", centroid degree "+centroidDegree+", type "+compactType+", Casimir spectrum "+casimirSpectrum+")"; }
    }
    /** Q-simple ideals of [L,L]; requires the Killing form of [L,L] to be nondegenerate (semisimple). */
    public List<SimpleIdeal> simpleIdeals() {
        List<RationalMatrix> s=derivedAlgebra(); int k=s.size(); if(k==0) return Collections.emptyList();
        Echelon se=new Echelon(n*n); for(RationalMatrix x:s) se.add(Echelon.flatten(x));
        List<RationalMatrix> ad=new ArrayList<>(); // ad of L-basis on S coordinates
        for(RationalMatrix x:basis) { Rational[][] a=new Rational[k][k]; for(int j=0;j<k;j++) { Rational[] c=se.coordinates(Echelon.flatten(bracket(x,s.get(j)))); if(c==null) throw new IllegalStateException("[L,S] not in S"); for(int i=0;i<k;i++) a[i][j]=c[i]; } ad.add(new RationalMatrix(a)); }
        List<RationalMatrix> adS=new ArrayList<>(); for(RationalMatrix x:s) { Rational[][] a=new Rational[k][k]; for(int j=0;j<k;j++) { Rational[] c=se.coordinates(Echelon.flatten(bracket(x,s.get(j)))); for(int i=0;i<k;i++) a[i][j]=c[i]; } adS.add(new RationalMatrix(a)); }
        Rational[][] kill=new Rational[k][k]; for(int a=0;a<k;a++) for(int b=0;b<k;b++) kill[a][b]=adS.get(a).multiply(adS.get(b)).trace();
        if(new RationalMatrix(kill).determinant().signum()==0) throw MathFailure.undefined("[L,L] has a degenerate Killing form; simple-ideal decomposition requires semisimplicity");
        // centroid: T in M_k(Q) commuting with every ad(x)
        SparseRationalSystem cs=new SparseRationalSystem(k*k);
        for(RationalMatrix x:ad) for(int i=0;i<k;i++) for(int j=0;j<k;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int t=0;t<k;t++) { if(x.get(t,j).signum()!=0) eq.merge(i*k+t,x.get(t,j),Rational::add); if(x.get(i,t).signum()!=0) eq.merge(t*k+j,x.get(i,t).negate(),Rational::add); } eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) cs.add(eq); }
        List<RationalMatrix> centroid=new ArrayList<>(); for(RationalVector v:cs.nullspace()) centroid.add(Echelon.unflatten(SparseAlgebra.toArray(v),k,k));
        int cdim=centroid.size();
        for(int trial=0;trial<40;trial++) {
            RationalMatrix gamma=NonAssociativeBimodule.zero(k); for(int t=0;t<cdim;t++) gamma=gamma.add(centroid.get(t).scale(Rational.of((long)(t+1)*(trial+1)+((long)t*t*(trial+2))%5)));
            Polynomial mu=minimalPolynomialOf(gamma); List<Polynomial> factors=PolynomialFactorization.factor(mu);
            Set<Polynomial> distinct=new LinkedHashSet<>(factors); if(distinct.size()!=factors.size()||mu.degree()!=cdim) continue; // need squarefree mu generating the centroid
            List<SimpleIdeal> out=new ArrayList<>(); int total=0;
            for(Polynomial p:distinct) {
                List<RationalVector> ker=evaluate(gamma,p).nullspace(); total+=ker.size();
                List<RationalMatrix> ib=new ArrayList<>(); for(RationalVector v:ker) { RationalMatrix x=NonAssociativeBimodule.zero(n); for(int j=0;j<k;j++) if(v.get(j).signum()!=0) x=x.add(s.get(j).scale(v.get(j))); ib.add(x); }
                int deg=p.degree(); String type=deg==1&&compactCertificate()?compactName(ib.size()):(deg==1?"uncertified (no compactness certificate)":"not absolutely simple (centroid degree "+deg+")");
                RationalMatrix cas=casimir(ib); out.add(new SimpleIdeal(ib,deg,type,cas,rationalSpectrum(cas)));
            }
            if(total!=k) throw new IllegalStateException("Centroid primary decomposition does not cover [L,L]");
            return out;
        }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No primitive centroid element found in the deterministic search");
    }
    static String compactName(int d) { switch(d) { case 3: return "su(2)"; case 8: return "su(3)"; case 10: return "so(5)=sp(2)"; case 14: return "g2"; case 15: return "su(4)=so(6)"; default: return "compact simple, dimension "+d+" (type not determined by dimension)"; } }
    /** Casimir sum_ab (K^-1)^{ab} X_a X_b of an ideal, using the Killing form of L restricted to the ideal (adjoint eigenvalue 1). */
    public RationalMatrix casimir(List<RationalMatrix> ideal) {
        int d=ideal.size(); Echelon e=span(); Rational[][][] f=structureConstants(); int D=dimension();
        List<RationalMatrix> ad=new ArrayList<>(); for(RationalMatrix x:ideal) { Rational[] c=e.coordinates(Echelon.flatten(x)); if(c==null) throw MathFailure.invalid("Ideal element outside L"); RationalMatrix a=NonAssociativeBimodule.zero(D); for(int t=0;t<D;t++) if(c[t].signum()!=0) a=a.add(adjoint(f,t).scale(c[t])); ad.add(a); }
        Rational[][] k=new Rational[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) k[a][b]=ad.get(a).multiply(ad.get(b)).trace();
        RationalMatrix ki=new RationalMatrix(k).inverse(); RationalMatrix c=NonAssociativeBimodule.zero(n);
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) if(ki.get(a,b).signum()!=0) c=c.add(ideal.get(a).multiply(ideal.get(b)).scale(ki.get(a,b)));
        return c;
    }
    /** Minimal polynomial by the first linear dependency among I, C, C^2, ... (exact; any size, degree cap 40). */
    public static Polynomial minimalPolynomialOf(RationalMatrix c) {
        int k=c.rows(); Echelon e=new Echelon(k*k); RationalMatrix power=RationalMatrix.identity(k); List<RationalMatrix> powers=new ArrayList<>();
        for(int d=0;d<=Math.min(k,40);d++) {
            Rational[] f=Echelon.flatten(power); Rational[] coords=e.coordinates(f);
            if(coords!=null) { Rational[] poly=new Rational[d+1]; for(int i=0;i<d;i++) poly[i]=coords[i].negate(); poly[d]=Rational.ONE; return new Polynomial(poly); }
            e.add(f); powers.add(power); power=power.multiply(c);
        }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Minimal polynomial degree exceeds 40");
    }
    /** Exact Horner evaluation p(C) for any matrix size. */
    public static RationalMatrix evaluate(RationalMatrix c,Polynomial p) {
        int k=c.rows(); RationalMatrix r=NonAssociativeBimodule.zero(k); for(int d=p.degree();d>=0;d--) r=r.multiply(c).add(RationalMatrix.identity(k).scale(p.coefficient(d))); return r;
    }
    /** Rational eigenvalues with eigenspace dimensions; requires a minimal polynomial that splits into distinct rational linear factors. */
    public static SortedMap<Rational,Integer> rationalSpectrum(RationalMatrix c) {
        Polynomial mu=minimalPolynomialOf(c); List<Polynomial> f=PolynomialFactorization.factor(mu);
        if(new HashSet<>(f).size()!=f.size()) throw MathFailure.undefined("Operator is not diagonalizable (repeated minimal-polynomial factor)");
        SortedMap<Rational,Integer> out=new TreeMap<>(); int total=0;
        for(Polynomial p:f) { if(p.degree()!=1) throw MathFailure.undefined("Operator has an irrational eigenvalue (minimal-polynomial factor of degree "+p.degree()+")"); Rational r=p.coefficient(0).negate(); int dim=c.subtract(RationalMatrix.identity(c.rows()).scale(r)).nullspace().size(); out.put(r,dim); total+=dim; }
        if(total!=c.rows()) throw new IllegalStateException("Eigenspace dimensions do not add up");
        return out;
    }
    /** Basis of {X in span(candidates) : X^T G + G X = 0}; the candidates need not be closed under brackets. */
    public static List<RationalMatrix> metricSkewSubspace(List<RationalMatrix> candidates,RationalMatrix g) {
        if(candidates.isEmpty()) return Collections.emptyList(); int d=candidates.size(),k=g.rows();
        SparseRationalSystem s=new SparseRationalSystem(d); List<RationalMatrix> sk=new ArrayList<>(); for(RationalMatrix x:candidates) { if(x.rows()!=k) throw MathFailure.invalid("Metric size mismatch"); sk.add(x.transpose().multiply(g).add(g.multiply(x))); }
        for(int i=0;i<k;i++) for(int j=0;j<k;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int a=0;a<d;a++) if(sk.get(a).get(i,j).signum()!=0) eq.put(a,sk.get(a).get(i,j)); if(!eq.isEmpty()) s.add(eq); }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { RationalMatrix x=NonAssociativeBimodule.zero(k); for(int a=0;a<d;a++) if(v.get(a).signum()!=0) x=x.add(candidates.get(a).scale(v.get(a))); out.add(x); } return out;
    }
    /** Lie subalgebra of elements annihilating the given vectors (stabilizer of a set of vectors in V). */
    public MatrixLieAlgebra stabilizer(List<Rational[]> vectors) {
        int d=dimension(); SparseRationalSystem s=new SparseRationalSystem(d);
        for(Rational[] v:vectors) { if(v.length!=n) throw MathFailure.invalid("Vector length mismatch"); for(int i=0;i<n;i++) { Map<Integer,Rational> eq=new HashMap<>(); for(int a=0;a<d;a++) { Rational q=Echelon.apply(basis.get(a),v)[i]; if(q.signum()!=0) eq.put(a,q); } if(!eq.isEmpty()) s.add(eq); } }
        List<RationalMatrix> gens=combinations(s.nullspace()); if(gens.isEmpty()) throw MathFailure.undefined("The stabilizer is zero");
        return closure(label+"_stab",gens,metric);
    }
    @Override public String toString() { return "MatrixLie("+label+", dim "+dimension()+" on Q^"+n+")"; }
    @Override public boolean equals(Object o) { return o instanceof MatrixLieAlgebra&&((MatrixLieAlgebra)o).basis.equals(basis)&&Objects.equals(((MatrixLieAlgebra)o).metric,metric); }
    @Override public int hashCode() { return basis.hashCode(); }
}
