package mathematics.structures;

import mathematics.calculus.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Element f of a polynomial Poisson algebra (Q[x_1..x_n], pi) where pi^{ij} are arbitrary polynomials.  Antisymmetry is
 * structural and the Jacobi identity [pi,pi]=0 is verified symbolically on construction.  Provides Hamiltonian vector
 * fields, bounded-degree Casimir and Poisson-vector-field spaces (exact linear algebra), Lie-Poisson structures from Lie
 * algebra constants, the exact Moyal product for constant pi (finite on polynomials) and Kontsevich's universal star
 * product to order hbar^2 for arbitrary pi, with an executable associativity check.
 */
public final class PoissonElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_VARIABLES=8, MAX_SPACE_DEGREE=6;
    public static final class Structure implements Serializable {
        private static final long serialVersionUID=1L;
        final int n; final MultivariatePolynomial[][] pi;
        /** Upper-triangular components pi^{ij}, i<j, in row order. */
        public Structure(PolynomialMap upper) {
            List<MultivariatePolynomial> c=upper.components(); int m=c.size(),nn=0; while(nn*(nn-1)/2<m) nn++; if(nn*(nn-1)/2!=m||nn<1) throw MathFailure.invalid("Need n(n-1)/2 components pi^{ij}, i<j");
            if(nn==1&&m==0) nn=1; n=nn; if(n>MAX_VARIABLES) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Poisson structures support <=8 variables");
            pi=new MultivariatePolynomial[n][n]; int t=0; for(int i=0;i<n;i++) pi[i][i]=zero(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { MultivariatePolynomial p=c.get(t++); if(p.variableCount()!=n) throw MathFailure.invalid("Components must be polynomials in n variables"); pi[i][j]=p; pi[j][i]=p.negate(); }
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) if(!jacobiator(i,j,k).isZero()) throw MathFailure.invalid("Jacobi identity fails for (x"+i+",x"+j+",x"+k+")");
        }
        MultivariatePolynomial zero() { return MultivariatePolynomial.constant(n,Rational.ZERO); }
        public int variables() { return n; }
        public MultivariatePolynomial pi(int i,int j) { return pi[i][j]; }
        MultivariatePolynomial jacobiator(int i,int j,int k) { MultivariatePolynomial s=zero(); for(int l=0;l<n;l++) s=s.add(pi[i][l].multiply(pi[j][k].partial(l))).add(pi[j][l].multiply(pi[k][i].partial(l))).add(pi[k][l].multiply(pi[i][j].partial(l))); return s; }
        public MultivariatePolynomial bracket(MultivariatePolynomial f,MultivariatePolynomial g) { MultivariatePolynomial s=zero(); for(int i=0;i<n;i++) { MultivariatePolynomial fi=f.partial(i); if(fi.isZero()) continue; for(int j=0;j<n;j++) if(!pi[i][j].isZero()) s=s.add(pi[i][j].multiply(fi).multiply(g.partial(j))); } return s; }
        public boolean isConstant() { for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(pi[i][j].degree()>0) return false; return true; }
        public PoissonElement element(MultivariatePolynomial f) { return new PoissonElement(this,f); }
        public PolynomialMap upper() { List<MultivariatePolynomial> c=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) c.add(pi[i][j]); return new PolynomialMap(c.toArray(new MultivariatePolynomial[0])); }
        /** Monomials of total degree <= d (public test basis). */
        public List<MultivariatePolynomial> monomialBasis(int d) { return monomials(d); }
        /** Monomials of total degree <= d. */
        List<MultivariatePolynomial> monomials(int d) { if(d<0||d>MAX_SPACE_DEGREE) throw MathFailure.undefined("Degree bound 0.."+MAX_SPACE_DEGREE); List<MultivariatePolynomial> out=new ArrayList<>(); exps(0,d,new int[n],out); return out; }
        void exps(int at,int left,int[] e,List<MultivariatePolynomial> out) { if(at==n) { out.add(MultivariatePolynomial.monomial(Rational.ONE,e.clone())); return; } for(int k=0;k<=left;k++) { e[at]=k; exps(at+1,left-k,e,out); } e[at]=0; }
        /** Basis of Casimirs {C,x_i}=0 among polynomials of degree <= d (exact kernel). */
        public List<MultivariatePolynomial> casimirs(int d) { List<MultivariatePolynomial> mons=monomials(d); List<MultivariatePolynomial> images=new ArrayList<>(); for(MultivariatePolynomial m:mons) { List<MultivariatePolynomial> parts=new ArrayList<>(); for(int i=0;i<n;i++) parts.add(bracket(m,MultivariatePolynomial.variable(n,i))); images.add(concat(parts)); } return combine(mons,kernel(images)); }
        /** Dimension of {Poisson vector fields of degree<=d}/{Hamiltonian fields X_h, deg h<=d+1}: a bounded slice of H^1_pi. */
        public int poissonFirstCohomologySlice(int d) {
            List<MultivariatePolynomial> mons=monomials(d); int m=mons.size(); List<MultivariatePolynomial> cols=new ArrayList<>();
            // vector field V = sum_a c_a e_{k(a)} mons(a); Poisson iff L_V pi = 0: V(pi^{ij}) - pi^{il} d_l V^j - pi^{lj} d_l V^i... use [V,pi]^{ij} = V^l d_l pi^{ij} - pi^{lj} d_l V^i - pi^{il} d_l V^j
            List<MultivariatePolynomial[]> fields=new ArrayList<>(); for(int k=0;k<n;k++) for(MultivariatePolynomial mon:mons) { MultivariatePolynomial[] v=new MultivariatePolynomial[n]; for(int i=0;i<n;i++) v[i]=i==k?mon:zero(); fields.add(v); }
            for(MultivariatePolynomial[] v:fields) cols.add(concat(lie(v)));
            List<RationalVector> ker=kernel(cols); int poissonDim=ker.size();
            // Hamiltonian fields X_h^i = pi^{ij} d_j h... (sign convention irrelevant for span) with deg(X_h) <= d
            List<MultivariatePolynomial> hs=monomials(Math.min(d+1,MAX_SPACE_DEGREE)); List<RationalVector> ham=new ArrayList<>(); Map<List<Object>,Integer> index=new HashMap<>();
            List<MultivariatePolynomial> monsFull=mons; int dim=n*m;
            for(MultivariatePolynomial h:hs) { MultivariatePolynomial[] x=new MultivariatePolynomial[n]; boolean fits=true; for(int i=0;i<n;i++) { x[i]=zero(); for(int j=0;j<n;j++) x[i]=x[i].add(pi[i][j].multiply(h.partial(j))); if(x[i].degree()>d) fits=false; } if(!fits) continue; ham.add(fieldCoordinates(x,monsFull)); }
            int hamRank=ExactLinear.rank(ham,dim); return poissonDim-hamRank;
        }
        MultivariatePolynomial[] lie(MultivariatePolynomial[] v) { List<MultivariatePolynomial> out=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { MultivariatePolynomial s=zero(); for(int l=0;l<n;l++) s=s.add(v[l].multiply(pi[i][j].partial(l))).subtract(pi[l][j].multiply(v[i].partial(l))).subtract(pi[i][l].multiply(v[j].partial(l))); out.add(s); } return out.toArray(new MultivariatePolynomial[0]); }
        RationalVector fieldCoordinates(MultivariatePolynomial[] x,List<MultivariatePolynomial> mons) { Rational[] c=ExactLinear.zeros(n*mons.size()); Map<List<Integer>,Integer> pos=new HashMap<>(); for(int a=0;a<mons.size();a++) pos.put(mons.get(a).coefficients().firstKey(),a);
            for(int i=0;i<n;i++) for(Map.Entry<List<Integer>,Rational> e:x[i].coefficients().entrySet()) { Integer a=pos.get(e.getKey()); if(a==null) throw MathFailure.undefined("Field outside the degree slice"); c[i*mons.size()+a]=e.getValue(); } return new RationalVector(c); }
        static MultivariatePolynomial concat(MultivariatePolynomial... parts) { return concat(Arrays.asList(parts)); }
        /** Encode a list of polynomials in n variables as one polynomial in n+1 variables (last exponent = slot). */
        static MultivariatePolynomial concat(List<MultivariatePolynomial> parts) { int nv=parts.get(0).variableCount(); Map<List<Integer>,Rational> m=new HashMap<>(); for(int s=0;s<parts.size();s++) for(Map.Entry<List<Integer>,Rational> e:parts.get(s).coefficients().entrySet()) { List<Integer> k=new ArrayList<>(e.getKey()); k.add(s); m.put(k,e.getValue()); } return new MultivariatePolynomial(nv+1,m); }
        /** Exact kernel of the linear map sending basis vector a to images(a) (polynomials, coordinates = coefficients). */
        static List<RationalVector> kernel(List<MultivariatePolynomial> images) { Map<List<Integer>,Integer> rows=new LinkedHashMap<>(); for(MultivariatePolynomial p:images) for(List<Integer> k:p.coefficients().keySet()) rows.putIfAbsent(k,rows.size());
            int r=Math.max(rows.size(),1),c=images.size(); Rational[][] a=new Rational[r][c]; for(Rational[] row:a) Arrays.fill(row,Rational.ZERO);
            for(int j=0;j<c;j++) for(Map.Entry<List<Integer>,Rational> e:images.get(j).coefficients().entrySet()) a[rows.get(e.getKey())][j]=e.getValue(); return ExactLinear.nullspace(a,c); }
        List<MultivariatePolynomial> combine(List<MultivariatePolynomial> basis,List<RationalVector> ker) { List<MultivariatePolynomial> out=new ArrayList<>(); for(RationalVector v:ker) { MultivariatePolynomial s=zero(); for(int i=0;i<basis.size();i++) if(v.get(i).signum()!=0) s=s.add(basis.get(i).scale(v.get(i))); out.add(s); } return out; }
        /** Kontsevich star product coefficients B_0,B_1,B_2 (hbar expansion, [f,g]_* = 2 hbar {f,g} + O(hbar^3)). */
        public List<MultivariatePolynomial> starOrder2(MultivariatePolynomial f,MultivariatePolynomial g) {
            MultivariatePolynomial b0=f.multiply(g),b1=bracket(f,g),b2=zero(); Rational half=Rational.of(1,2),third=Rational.of(1,3),sixth=Rational.of(-1,6);
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { if(pi[i][j].isZero()) continue; for(int k=0;k<n;k++) for(int l=0;l<n;l++) { if(pi[k][l].isZero()) continue; MultivariatePolynomial t=f.partial(i).partial(k).multiply(g.partial(j).partial(l)); if(!t.isZero()) b2=b2.add(pi[i][j].multiply(pi[k][l]).multiply(t).scale(half)); } }
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { if(pi[i][j].isZero()) continue; for(int k=0;k<n;k++) for(int l=0;l<n;l++) { MultivariatePolynomial dp=pi[k][l].partial(j); if(dp.isZero()) continue;
                MultivariatePolynomial t=f.partial(i).partial(k).multiply(g.partial(l)).subtract(f.partial(k).multiply(g.partial(i).partial(l))); if(!t.isZero()) b2=b2.add(pi[i][j].multiply(dp).multiply(t).scale(third)); } }
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) for(int l=0;l<n;l++) { MultivariatePolynomial a=pi[i][j].partial(l),b=pi[k][l].partial(j); if(a.isZero()||b.isZero()) continue; b2=b2.add(a.multiply(b).multiply(f.partial(i)).multiply(g.partial(k)).scale(sixth)); }
            return Arrays.asList(b0,b1,b2);
        }
        /** Coefficients of (f*g)*h - f*(g*h) through hbar^2 for the order-2 Kontsevich product. */
        public List<MultivariatePolynomial> associatorOrder2(MultivariatePolynomial f,MultivariatePolynomial g,MultivariatePolynomial h) {
            List<MultivariatePolynomial> fg=starOrder2(f,g),gh=starOrder2(g,h),out=new ArrayList<>(); for(int k=0;k<=2;k++) out.add(zero());
            for(int a=0;a<=2;a++) for(int b=0;a+b<=2;b++) { List<MultivariatePolynomial> l=starOrder2(fg.get(a),h),r=starOrder2(f,gh.get(a)); out.set(a+b,out.get(a+b).add(l.get(b)).subtract(r.get(b))); }
            return out;
        }
        /** Exact Moyal product for constant pi: sum_k hbar^k/k! pi^{i1j1}..pi^{ikjk} d_I f d_J g (finite on polynomials). */
        public List<MultivariatePolynomial> moyal(MultivariatePolynomial f,MultivariatePolynomial g) {
            if(!isConstant()) throw MathFailure.undefined("The Moyal formula requires a constant Poisson tensor");
            List<MultivariatePolynomial> out=new ArrayList<>(); List<MultivariatePolynomial[]> layer=new ArrayList<>(); layer.add(new MultivariatePolynomial[]{f,g,MultivariatePolynomial.constant(n,Rational.ONE)});
            BigInteger fact=BigInteger.ONE; int k=0;
            while(true) { MultivariatePolynomial s=zero(); for(MultivariatePolynomial[] t:layer) s=s.add(t[0].multiply(t[1]).multiply(t[2])); out.add(s.scale(new Rational(BigInteger.ONE,fact)));
                List<MultivariatePolynomial[]> next=new ArrayList<>(); for(MultivariatePolynomial[] t:layer) for(int i=0;i<n;i++) { MultivariatePolynomial fi=t[0].partial(i); if(fi.isZero()) continue; for(int j=0;j<n;j++) { if(pi[i][j].isZero()) continue; MultivariatePolynomial gj=t[1].partial(j); if(gj.isZero()) continue; next.add(new MultivariatePolynomial[]{fi,gj,t[2].multiply(pi[i][j])}); } }
                if(next.isEmpty()) break; if(next.size()>200000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Moyal expansion budget exceeded"); layer=next; k++; fact=fact.multiply(BigInteger.valueOf(k)); }
            return out;
        }
        /** Lie-Poisson structure on g*: pi^{ij} = sum_k c^k_{ij} x_k from constants c[k][i][j]. */
        public static Structure liePoisson(RationalTensor c) { List<Integer> s=c.shape(); if(s.size()!=3||!s.get(0).equals(s.get(1))||!s.get(1).equals(s.get(2))) throw MathFailure.invalid("Lie constants need shape [n,n,n] (out,left,right)"); int n=s.get(0);
            List<MultivariatePolynomial> comps=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { MultivariatePolynomial p=MultivariatePolynomial.constant(n,Rational.ZERO); for(int k=0;k<n;k++) p=p.add(MultivariatePolynomial.variable(n,k).scale(c.get(k,i,j))); comps.add(p); }
            return new Structure(new PolynomialMap(comps.toArray(new MultivariatePolynomial[0]))); }
        @Override public boolean equals(Object o) { return o instanceof Structure&&upper().equals(((Structure)o).upper())&&n==((Structure)o).n; }
        @Override public int hashCode() { return upper().hashCode(); }
    }
    private final Structure structure; private final MultivariatePolynomial f;
    public PoissonElement(Structure s,MultivariatePolynomial f) { structure=Objects.requireNonNull(s); this.f=Objects.requireNonNull(f); if(f.variableCount()!=s.n) throw MathFailure.invalid("Polynomial variable count must match the Poisson structure"); }
    public Structure structure() { return structure; }
    public MultivariatePolynomial polynomial() { return f; }
    private void same(PoissonElement b) { if(!structure.equals(b.structure)) throw MathFailure.undefined("Different Poisson structures"); }
    public PoissonElement add(PoissonElement b) { same(b); return new PoissonElement(structure,f.add(b.f)); }
    public PoissonElement multiply(PoissonElement b) { same(b); return new PoissonElement(structure,f.multiply(b.f)); }
    public PoissonElement bracket(PoissonElement b) { same(b); return new PoissonElement(structure,structure.bracket(f,b.f)); }
    public PolynomialMap hamiltonianField() { MultivariatePolynomial[] x=new MultivariatePolynomial[structure.n]; for(int i=0;i<structure.n;i++) x[i]=structure.bracket(MultivariatePolynomial.variable(structure.n,i),f); return new PolynomialMap(x); }
    public boolean isCasimir() { for(int i=0;i<structure.n;i++) if(!structure.bracket(f,MultivariatePolynomial.variable(structure.n,i)).isZero()) return false; return true; }
    public List<PoissonElement> star(PoissonElement b) { same(b); List<PoissonElement> o=new ArrayList<>(); for(MultivariatePolynomial p:structure.starOrder2(f,b.f)) o.add(new PoissonElement(structure,p)); return o; }
    public List<PoissonElement> moyal(PoissonElement b) { same(b); List<PoissonElement> o=new ArrayList<>(); for(MultivariatePolynomial p:structure.moyal(f,b.f)) o.add(new PoissonElement(structure,p)); return o; }
    @Override public boolean equals(Object o) { return o instanceof PoissonElement&&structure.equals(((PoissonElement)o).structure)&&f.equals(((PoissonElement)o).f); }
    @Override public int hashCode() { return Objects.hash(structure,f); }
    @Override public String toString() { return "Poisson("+f+")"; }
}
