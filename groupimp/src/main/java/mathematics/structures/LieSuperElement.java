package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of a finite-dimensional Lie superalgebra over Q given by homogeneous structure constants
 * [e_i,e_j]=sum_k f[k][i][j] e_k with basis parities p_i.  Construction checks parity homogeneity,
 * super skew-symmetry f^k_ij=-(-1)^{p_i p_j} f^k_ji and the super-Jacobi identity
 * [x,[y,z]]=[[x,y],z]+(-1)^{|x||y|}[y,[x,z]] on every basis triple (exhaustive, so a theorem for the presentation).
 * Dimension 1..16.  Purely even presentations are ordinary Lie algebras.
 */
public final class LieSuperElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=16;
    public static final class Structure implements Serializable {
        private static final long serialVersionUID=1L;
        private final int[] parity;
        private final RationalTensor constants;
        private final int n;
        public Structure(int[] parity,RationalTensor constants) {
            n=parity.length; if(n<1||n>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Lie superalgebra dimension must be 1..16");
            List<Integer> s=constants.shape(); if(s.size()!=3||s.get(0)!=n||s.get(1)!=n||s.get(2)!=n) throw MathFailure.invalid("Structure constants have shape [n,n,n] = [output,left,right]");
            for(int p:parity) if(p!=0&&p!=1) throw MathFailure.invalid("Parities are 0 or 1");
            this.parity=parity.clone(); this.constants=constants;
            for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
                Rational c=f(k,i,j); if(c.signum()!=0&&parity[k]!=((parity[i]+parity[j])&1)) throw MathFailure.invalid("Bracket is not parity homogeneous at ["+i+","+j+"]");
                Rational t=f(k,j,i); if(!c.add((parity[i]*parity[j]==1)?t.negate():t).equals(Rational.ZERO)) throw MathFailure.invalid("Bracket is not super skew-symmetric at ["+i+","+j+"]");
            }
            for(int x=0;x<n;x++) for(int y=0;y<n;y++) for(int z=0;z<n;z++) {
                RationalVector l=bracket(unit(x),bracket(unit(y),unit(z))),r=bracket(bracket(unit(x),unit(y)),unit(z)),t=bracket(unit(y),bracket(unit(x),unit(z)));
                if(!l.equals(r.add(parity[x]*parity[y]==1?t.scale(Rational.of(-1)):t))) throw MathFailure.invalid("Super-Jacobi identity fails on basis triple ("+x+","+y+","+z+")");
            }
        }
        public int dimension() { return n; }
        public int parity(int i) { return parity[i]; }
        public int[] parities() { return parity.clone(); }
        public RationalTensor constants() { return constants; }
        public Rational f(int k,int i,int j) { return constants.get(k,i,j); }
        RationalVector unit(int i) { return ExactLinear.unit(n,i); }
        public RationalVector bracket(RationalVector u,RationalVector v) {
            Rational[] out=ExactLinear.zeros(n);
            for(int i=0;i<n;i++) if(u.get(i).signum()!=0) for(int j=0;j<n;j++) if(v.get(j).signum()!=0) { Rational c=u.get(i).multiply(v.get(j)); for(int k=0;k<n;k++) out[k]=out[k].add(c.multiply(f(k,i,j))); }
            return new RationalVector(out);
        }
        public LieSuperElement basis(int i) { if(i<0||i>=n) throw MathFailure.undefined("Basis index out of range"); return new LieSuperElement(this,unit(i)); }
        public boolean isEven() { for(int p:parity) if(p==1) return false; return true; }
        /** Parity of a nonzero vector if homogeneous, else -1. */
        public int vectorParity(RationalVector v) { int p=-2; for(int i=0;i<n;i++) if(v.get(i).signum()!=0) { if(p==-2) p=parity[i]; else if(p!=parity[i]) return -1; } return p==-2?0:p; }
        /** Homogeneous components of the given vectors (graded closure of their span). */
        public List<RationalVector> homogeneousComponents(List<RationalVector> vs) {
            List<RationalVector> out=new ArrayList<>(); for(RationalVector v:vs) for(int q=0;q<2;q++) { Rational[] c=ExactLinear.zeros(n); boolean any=false; for(int i=0;i<n;i++) if(parity[i]==q&&v.get(i).signum()!=0) { c[i]=v.get(i); any=true; } if(any) out.add(new RationalVector(c)); }
            return ExactLinear.basis(out,n);
        }
        public List<RationalVector> bracketSpan(List<RationalVector> a,List<RationalVector> b) {
            List<RationalVector> out=new ArrayList<>(); for(RationalVector x:a) for(RationalVector y:b) out.add(bracket(x,y)); return ExactLinear.basis(out,n);
        }
        public List<RationalVector> all() { List<RationalVector> out=new ArrayList<>(); for(int i=0;i<n;i++) out.add(unit(i)); return out; }
        public List<RationalVector> derived() { return bracketSpan(all(),all()); }
        /** Dimensions of the lower central series g, [g,g], [g,[g,g]], ... until it stabilizes. */
        public List<Integer> lowerCentralDimensions() { List<Integer> out=new ArrayList<>(); List<RationalVector> cur=all(); out.add(n); while(true) { List<RationalVector> nx=bracketSpan(all(),cur); out.add(nx.size()); if(nx.size()==cur.size()||nx.isEmpty()) return out; cur=nx; } }
        public List<Integer> derivedDimensions() { List<Integer> out=new ArrayList<>(); List<RationalVector> cur=all(); out.add(n); while(true) { List<RationalVector> nx=bracketSpan(cur,cur); out.add(nx.size()); if(nx.size()==cur.size()||nx.isEmpty()) return out; cur=nx; } }
        public boolean nilpotent() { List<Integer> d=lowerCentralDimensions(); return d.get(d.size()-1)==0; }
        public boolean solvable() { List<Integer> d=derivedDimensions(); return d.get(d.size()-1)==0; }
        /** Graded basis of the center (computed separately in each parity, so it is a graded subspace). */
        public List<RationalVector> center() {
            List<RationalVector> out=new ArrayList<>();
            for(int q=0;q<2;q++) { List<Integer> idx=new ArrayList<>(); for(int i=0;i<n;i++) if(parity[i]==q) idx.add(i); if(idx.isEmpty()) continue;
                Rational[][] a=new Rational[n*n][idx.size()];
                for(int j=0;j<n;j++) for(int k=0;k<n;k++) for(int c=0;c<idx.size();c++) a[j*n+k][c]=f(k,idx.get(c),j);
                for(RationalVector s:ExactLinear.nullspace(a,idx.size())) { Rational[] v=ExactLinear.zeros(n); for(int c=0;c<idx.size();c++) v[idx.get(c)]=s.get(c); out.add(new RationalVector(v)); } }
            return out;
        }
        public RationalMatrix adjoint(RationalVector x) { Rational[][] a=new Rational[n][n]; for(int j=0;j<n;j++) { RationalVector c=bracket(x,unit(j)); for(int i=0;i<n;i++) a[i][j]=c.get(i); } return new RationalMatrix(a); }
        public Rational supertrace(RationalMatrix m) { Rational t=Rational.ZERO; for(int i=0;i<m.rows();i++) t=parity[i]==0?t.add(m.get(i,i)):t.subtract(m.get(i,i)); return t; }
        /** Killing superform K(e_i,e_j)=str(ad e_i ad e_j). */
        public RationalMatrix killing() { Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=supertrace(adjoint(unit(i)).multiply(adjoint(unit(j)))); return new RationalMatrix(a); }
        public boolean isIdeal(List<RationalVector> basis) {
            for(RationalVector v:basis) if(vectorParity(v)<0) return false;
            for(RationalVector v:basis) for(int i=0;i<n;i++) if(!ExactLinear.inSpan(basis,bracket(unit(i),v),n)) return false; return true;
        }
        public boolean isSubalgebra(List<RationalVector> basis) { for(RationalVector v:basis) if(vectorParity(v)<0) return false; for(RationalVector v:basis) for(RationalVector w:basis) if(!ExactLinear.inSpan(basis,bracket(v,w),n)) return false; return true; }
        /** Smallest graded subalgebra containing the homogeneous components of the given vectors. */
        public List<RationalVector> generatedSubalgebra(List<RationalVector> gens) {
            List<RationalVector> cur=homogeneousComponents(gens);
            while(true) { List<RationalVector> nx=new ArrayList<>(cur); for(RationalVector a:cur) for(RationalVector b:cur) nx.add(bracket(a,b)); nx=ExactLinear.basis(nx,n); if(nx.size()==cur.size()) return cur; cur=nx; }
        }
        /** Smallest graded ideal containing the given vectors. */
        public List<RationalVector> generatedIdeal(List<RationalVector> gens) {
            List<RationalVector> cur=homogeneousComponents(gens);
            while(true) { List<RationalVector> nx=new ArrayList<>(cur); for(RationalVector a:cur) for(int i=0;i<n;i++) nx.add(bracket(unit(i),a)); nx=ExactLinear.basis(nx,n); if(nx.size()==cur.size()) return cur; cur=nx; }
        }
        /** Complement basis (standard vectors) and the quotient structure g/I, for a checked graded ideal. */
        public List<Integer> complement(List<RationalVector> ideal) {
            List<RationalVector> span=new ArrayList<>(ideal); List<Integer> out=new ArrayList<>();
            for(int i=0;i<n;i++) if(!ExactLinear.inSpan(span,unit(i),n)) { span.add(unit(i)); out.add(i); }
            return out;
        }
        public Structure quotient(List<RationalVector> ideal) {
            if(!isIdeal(ideal)) throw MathFailure.undefined("Subspace is not a graded ideal");
            List<Integer> comp=complement(ideal); int q=comp.size(); if(q==0) throw MathFailure.undefined("Quotient by the whole algebra is zero-dimensional");
            List<RationalVector> basis=new ArrayList<>(ExactLinear.basis(ideal,n)); for(int i:comp) basis.add(unit(i));
            Rational[] t=ExactLinear.zeros(q*q*q); int[] par=new int[q]; int k0=basis.size()-q;
            for(int a=0;a<q;a++) par[a]=parity[comp.get(a)];
            for(int a=0;a<q;a++) for(int b=0;b<q;b++) { RationalVector c=ExactLinear.coordinates(basis,bracket(unit(comp.get(a)),unit(comp.get(b))),n); for(int o=0;o<q;o++) t[(o*q+a)*q+b]=c.get(k0+o); }
            return new Structure(par,new RationalTensor(new int[]{q,q,q},t));
        }
        public RationalVector projectToQuotient(List<RationalVector> ideal,RationalVector v) {
            List<Integer> comp=complement(ideal); List<RationalVector> basis=new ArrayList<>(ExactLinear.basis(ideal,n)); for(int i:comp) basis.add(unit(i));
            RationalVector c=ExactLinear.coordinates(basis,v,n); int k0=basis.size()-comp.size(); Rational[] out=new Rational[comp.size()]; for(int o=0;o<comp.size();o++) out[o]=c.get(k0+o); return new RationalVector(out);
        }
        /** Structure constants of the subalgebra spanned by an independent homogeneous closed basis. */
        public Structure restrict(List<RationalVector> basis) {
            if(!isSubalgebra(basis)||ExactLinear.rank(basis,n)!=basis.size()) throw MathFailure.undefined("Vectors do not form an independent graded subalgebra basis");
            int q=basis.size(); Rational[] t=ExactLinear.zeros(q*q*q); int[] par=new int[q];
            for(int a=0;a<q;a++) par[a]=vectorParity(basis.get(a));
            for(int a=0;a<q;a++) for(int b=0;b<q;b++) { RationalVector c=ExactLinear.coordinates(basis,bracket(basis.get(a),basis.get(b)),n); for(int o=0;o<q;o++) t[(o*q+a)*q+b]=c.get(o); }
            return new Structure(par,new RationalTensor(new int[]{q,q,q},t));
        }
        /** gl(p|q) in the elementary basis E_ab (index a*N+b), parity p_a+p_b, even indices first. */
        public static Structure gl(int p,int q) {
            int N=p+q; if(p<0||q<0||N<1||N*N>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"gl(p|q) requires 1<=(p+q)^2<=16");
            int n=N*N; int[] par=new int[n]; Rational[] t=ExactLinear.zeros(n*n*n);
            for(int a=0;a<N;a++) for(int b=0;b<N;b++) par[a*N+b]=((a<p?0:1)+(b<p?0:1))&1;
            for(int a=0;a<N;a++) for(int b=0;b<N;b++) for(int c=0;c<N;c++) for(int d=0;d<N;d++) {
                int i=a*N+b,j=c*N+d; int sign=par[i]*par[j]==1?1:-1; // [X,Y]=XY-(-1)^{|X||Y|}YX
                if(b==c) { int k=a*N+d; t[(k*n+i)*n+j]=t[(k*n+i)*n+j].add(Rational.ONE); }
                if(d==a) { int k=c*N+b; t[(k*n+i)*n+j]=t[(k*n+i)*n+j].add(Rational.of(sign)); }
            }
            return new Structure(par,new RationalTensor(new int[]{n,n,n},t));
        }
        /** Structure constants of the span of independent homogeneous supermatrices closed under the super bracket. */
        public static Structure fromSuperMatrices(List<RationalSuperMatrix> basis) {
            int k=basis.size(); if(k<1||k>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"1..16 supermatrices required");
            int size=basis.get(0).matrix().rows(),even=basis.get(0).evenDimension(); List<RationalVector> flat=new ArrayList<>(); int[] par=new int[k];
            for(int i=0;i<k;i++) { RationalSuperMatrix m=basis.get(i); if(m.matrix().rows()!=size||m.evenDimension()!=even) throw MathFailure.invalid("Supermatrices must share the same graded space"); par[i]=m.parity(); flat.add(flatten(m.matrix())); }
            if(ExactLinear.rank(flat,size*size)!=k) throw MathFailure.invalid("Supermatrices must be linearly independent");
            Rational[] t=ExactLinear.zeros(k*k*k);
            for(int i=0;i<k;i++) for(int j=0;j<k;j++) { RationalVector c=ExactLinear.coordinates(flat,flatten(basis.get(i).bracket(basis.get(j)).matrix()),size*size); if(c==null) throw MathFailure.undefined("Span is not closed under the super bracket"); for(int o=0;o<k;o++) t[(o*k+i)*k+j]=c.get(o); }
            return new Structure(par,new RationalTensor(new int[]{k,k,k},t));
        }
        /** Lie super-subalgebra of gl generated by homogeneous supermatrices (bracket closure, at most 16 dimensions). */
        public static Structure generatedBySuperMatrices(List<RationalSuperMatrix> gens) {
            List<RationalSuperMatrix> basis=new ArrayList<>(); List<RationalVector> flat=new ArrayList<>(); int size=gens.get(0).matrix().rows();
            Deque<RationalSuperMatrix> queue=new ArrayDeque<>(gens);
            while(!queue.isEmpty()) { RationalSuperMatrix x=queue.poll(); for(int q=0;q<2;q++) { RationalSuperMatrix h=x.grade(q); RationalVector f=flatten(h.matrix());
                    if(ExactLinear.isZero(f)||ExactLinear.inSpan(flat,f,size*size)) continue;
                    if(basis.size()==MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Generated Lie superalgebra exceeds dimension 16");
                    basis.add(h); flat.add(f); for(RationalSuperMatrix b:new ArrayList<>(basis)) queue.add(h.bracket(b)); } }
            if(basis.isEmpty()) throw MathFailure.undefined("Generators span the zero subalgebra");
            return fromSuperMatrices(basis);
        }
        static RationalVector flatten(RationalMatrix m) { Rational[] v=new Rational[m.rows()*m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) v[i*m.columns()+j]=m.get(i,j); return new RationalVector(v); }
        /** Chevalley-Eilenberg DGA: generators c^i of degree 1 and intrinsic parity p_i (total parity 1+p_i),
         *  d c^k = -(1/2) sum_{i,j} (-1)^{p_i(p_j+1)} f^k_ij c^i c^j  (sign convention fixed and d^2=0 re-verified by SemiFreeDGA). */
        public SemiFreeDGA chevalleyEilenberg() {
            int[] deg=new int[n],w=new int[n],c=new int[n]; Arrays.fill(deg,1); Arrays.fill(w,1); Arrays.fill(c,-1);
            SuperPolynomial.Signature s=new SuperPolynomial.Signature(deg,parity,w,c); List<SuperPolynomial> d=new ArrayList<>();
            for(int k=0;k<n;k++) { SuperPolynomial t=SuperPolynomial.zero(s);
                for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational x=f(k,i,j); if(x.signum()==0) continue; int sg=ceSign(i,j);
                    t=t.add(SuperPolynomial.generator(s,i).multiply(SuperPolynomial.generator(s,j)).scale(x.multiply(Rational.of(-sg,2)))); }
                d.add(t); }
            return new SemiFreeDGA(new SemiFreeDGA.Presentation(s,d),SuperPolynomial.one(s));
        }
        int ceSign(int i,int j) { return (parity[i]*(parity[j]+1))%2==0?1:-1; }
        @Override public boolean equals(Object o) { return o instanceof Structure&&Arrays.equals(parity,((Structure)o).parity)&&constants.equals(((Structure)o).constants); }
        @Override public int hashCode() { return Objects.hash(Arrays.hashCode(parity),constants); }
        @Override public String toString() { return "LieSuper(par="+Arrays.toString(parity)+")"; }
    }
    private final Structure structure;
    private final RationalVector coordinates;
    public LieSuperElement(Structure structure,RationalVector coordinates) {
        this.structure=Objects.requireNonNull(structure); this.coordinates=Objects.requireNonNull(coordinates);
        if(coordinates.dimension()!=structure.dimension()) throw MathFailure.invalid("Lie superalgebra coordinate dimension mismatch");
    }
    public Structure structure() { return structure; }
    public RationalVector coordinates() { return coordinates; }
    private void same(LieSuperElement b) { if(!structure.equals(b.structure)) throw MathFailure.undefined("Elements belong to different Lie superalgebras"); }
    public LieSuperElement add(LieSuperElement b) { same(b); return new LieSuperElement(structure,coordinates.add(b.coordinates)); }
    public LieSuperElement scale(Rational r) { return new LieSuperElement(structure,coordinates.scale(r)); }
    public LieSuperElement bracket(LieSuperElement b) { same(b); return new LieSuperElement(structure,structure.bracket(coordinates,b.coordinates)); }
    public LieSuperElement grade(int p) { Rational[] c=ExactLinear.zeros(structure.dimension()); for(int i=0;i<c.length;i++) if(structure.parity(i)==p) c[i]=coordinates.get(i); return new LieSuperElement(structure,new RationalVector(c)); }
    public int parity() { int p=structure.vectorParity(coordinates); if(p<0) throw MathFailure.undefined("Element is not homogeneous"); return p; }
    public RationalMatrix adjointMatrix() { return structure.adjoint(coordinates); }
    @Override public boolean equals(Object o) { return o instanceof LieSuperElement&&structure.equals(((LieSuperElement)o).structure)&&coordinates.equals(((LieSuperElement)o).coordinates); }
    @Override public int hashCode() { return Objects.hash(structure,coordinates); }
    @Override public String toString() { return "LieSuperElement("+structure+","+coordinates+")"; }
}
