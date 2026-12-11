package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.*;
import java.io.Serializable;
import java.util.*;

/**
 * A finite-dimensional, not necessarily associative, algebra over Q given by exact sparse structure constants
 * e_i e_j = sum_k c_ij^k e_k in a declared basis.
 *
 * <p>The product is retained verbatim; no associative surrogate is formed. Associators (x,y,z)=(xy)z-x(yz) are
 * computed from the actual table. Algebra-level identities are checked on all basis tuples, which is equivalent to
 * checking them on all elements because every identity used here is multilinear. Constructors from the native carriers
 * evaluate the registered native products (RationalOctonion, RationalQuaternion, RationalDixonZ2) on basis vectors.</p>
 */
public final class SparseAlgebra implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=160;
    private final String name;
    private final int n;
    private final int[][][] idx;
    private final Rational[][][] val;

    public enum Identity {
        ASSOCIATIVE(3), ALTERNATIVE_LEFT(3), ALTERNATIVE_RIGHT(3), FLEXIBLE(3), COMMUTATIVE(2), ANTICOMMUTATIVE(2), JACOBI(3), JORDAN(4);
        public final int arity; Identity(int arity) { this.arity=arity; }
    }
    public enum Variety {
        ASSOCIATIVE(Identity.ASSOCIATIVE), ALTERNATIVE(Identity.ALTERNATIVE_LEFT,Identity.ALTERNATIVE_RIGHT), FLEXIBLE(Identity.FLEXIBLE),
        COMMUTATIVE(Identity.COMMUTATIVE), LIE(Identity.ANTICOMMUTATIVE,Identity.JACOBI), JORDAN(Identity.COMMUTATIVE,Identity.JORDAN);
        public final List<Identity> identities; Variety(Identity... ids) { identities=Collections.unmodifiableList(Arrays.asList(ids)); }
    }

    public SparseAlgebra(String name,Rational[][][] constants) {
        this.name=Objects.requireNonNull(name); n=constants.length;
        if(n<1||n>MAX_DIMENSION) throw MathFailure.invalid("Algebra dimension must be 1.."+MAX_DIMENSION);
        idx=new int[n][n][]; val=new Rational[n][n][];
        for(int i=0;i<n;i++) { if(constants[i]==null||constants[i].length!=n) throw MathFailure.invalid("Structure constants must be an n x n x n cube");
            for(int j=0;j<n;j++) { if(constants[i][j]==null||constants[i][j].length!=n) throw MathFailure.invalid("Structure constants must be an n x n x n cube"); store(i,j,constants[i][j]); } }
    }
    private SparseAlgebra(String name,int n) { this.name=name; this.n=n; idx=new int[n][n][]; val=new Rational[n][n][]; }
    private void store(int i,int j,Rational[] v) {
        int c=0; for(Rational q:v) { if(q==null) throw MathFailure.invalid("Undefined structure constant"); if(q.signum()!=0) c++; }
        int[] a=new int[c]; Rational[] b=new Rational[c]; int t=0; for(int k=0;k<v.length;k++) if(v[k].signum()!=0) { a[t]=k; b[t++]=v[k]; }
        idx[i][j]=a; val[i][j]=b;
    }
    public String name() { return name; }
    public int dimension() { return n; }
    public Rational coefficient(int i,int j,int k) { int[] a=idx[i][j]; for(int t=0;t<a.length;t++) if(a[t]==k) return val[i][j][t]; return Rational.ZERO; }
    public Rational[][][] structureConstants() { Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { c[i][j]=Echelon.zeros(n); for(int t=0;t<idx[i][j].length;t++) c[i][j][idx[i][j][t]]=val[i][j][t]; } return c; }

    // ------------------------------------------------------------------ constructors from native carriers
    public interface Product { Rational[] multiply(int i,int j); }
    public static SparseAlgebra fromProduct(String name,int n,Product p) {
        if(n<1||n>MAX_DIMENSION) throw MathFailure.invalid("Algebra dimension must be 1.."+MAX_DIMENSION);
        SparseAlgebra a=new SparseAlgebra(name,n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] v=p.multiply(i,j); if(v.length!=n) throw MathFailure.invalid("Product vector length mismatch"); a.store(i,j,v); }
        return a;
    }
    /** The native rational octonions O(Q) (Cayley-Dickson basis 1,i,j,k,l,il,jl,kl). */
    public static SparseAlgebra octonions() {
        return fromProduct("O(Q)",8,(i,j)->{ RationalOctonion x=new RationalOctonion(Echelon.unit(8,i)),y=new RationalOctonion(Echelon.unit(8,j)); return x.multiply(y).components().toArray(new Rational[0]); });
    }
    /** The native rational quaternions H(Q) (basis 1,i,j,k). */
    public static SparseAlgebra quaternions() {
        return fromProduct("H(Q)",4,(i,j)->{ Rational[] a=Echelon.unit(4,i),b=Echelon.unit(4,j); RationalQuaternion p=new RationalQuaternion(a[0],a[1],a[2],a[3]).multiply(new RationalQuaternion(b[0],b[1],b[2],b[3])); return new Rational[]{p.real,p.i,p.j,p.k}; });
    }
    /** Q(i) as a two-dimensional commutative associative algebra (basis 1,i). */
    public static SparseAlgebra gaussian() {
        return fromProduct("Q(i)",2,(i,j)->{ Rational[] r=Echelon.zeros(2); if(i==0) r[j]=Rational.ONE; else if(j==0) r[1]=Rational.ONE; else r[0]=Rational.of(-1); return r; });
    }
    /** The Dixon algebra Q(i) tensor H(Q) tensor O(Q): the identity-group block of the native RationalDixonZ2 carrier (64 rational coordinates). */
    public static SparseAlgebra dixon() {
        return fromProduct("Dixon(Q)=Q(i)xHxO",64,(i,j)->{ RationalDixonZ2 x=RationalDixonZ2.fromVector(new RationalVector(Echelon.unit(128,i))),y=RationalDixonZ2.fromVector(new RationalVector(Echelon.unit(128,j)));
            RationalVector p=x.multiply(y).toVector(); Rational[] r=new Rational[64]; for(int k=0;k<128;k++) { if(k<64) r[k]=p.get(k); else if(p.get(k).signum()!=0) throw MathFailure.invalid("Identity block is not closed"); } return r; });
    }
    /** The Two-Tier crossed product (Q(i) tensor H tensor O) semidirect C2: the full native RationalDixonZ2 carrier (128 rational coordinates). */
    public static SparseAlgebra twoTier() {
        return fromProduct("TwoTier(Q)=DixonZ2",128,(i,j)->{ RationalDixonZ2 x=RationalDixonZ2.fromVector(new RationalVector(Echelon.unit(128,i))),y=RationalDixonZ2.fromVector(new RationalVector(Echelon.unit(128,j)));
            RationalVector p=x.multiply(y).toVector(); Rational[] r=new Rational[128]; for(int k=0;k<128;k++) r[k]=p.get(k); return r; });
    }
    /** Jordan algebra M^+ of a matrix algebra basis given by n x n matrix units: x o y = (xy+yx)/2 on symmetric matrices of size s. */
    public static SparseAlgebra symmetricMatrixJordan(int s) {
        if(s<1||s>5) throw MathFailure.invalid("Symmetric Jordan size 1..5");
        List<int[]> b=new ArrayList<>(); for(int i=0;i<s;i++) for(int j=i;j<s;j++) b.add(new int[]{i,j}); int n=b.size();
        List<RationalMatrix> mats=new ArrayList<>(); for(int[] p:b) { Rational[][] m=new Rational[s][s]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[p[0]][p[1]]=Rational.ONE; m[p[1]][p[0]]=Rational.ONE; mats.add(new RationalMatrix(m)); }
        return fromProduct("Sym"+s+"(Q)^+",n,(i,j)->{ RationalMatrix x=mats.get(i),y=mats.get(j); RationalMatrix z=x.multiply(y).add(y.multiply(x)).scale(Rational.of(1,2)); Rational[] r=new Rational[n]; for(int t=0;t<n;t++) { int[] p=b.get(t); r[t]=z.get(p[0],p[1]); } return r; });
    }
    /** Tensor product A tensor B with (a tensor b)(c tensor d) = ac tensor bd and basis e_i tensor f_j at index i*dim(B)+j. */
    public SparseAlgebra tensor(SparseAlgebra b) {
        int m=b.n; if((long)n*m>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Tensor dimension exceeds "+MAX_DIMENSION);
        return fromProduct(name+"x"+b.name,n*m,(p,q)->{ int i=p/m,j=p%m,k=q/m,l=q%m; Rational[] r=Echelon.zeros(n*m);
            for(int s=0;s<idx[i][k].length;s++) for(int t=0;t<b.idx[j][l].length;t++) r[idx[i][k][s]*m+b.idx[j][l][t]]=r[idx[i][k][s]*m+b.idx[j][l][t]].add(val[i][k][s].multiply(b.val[j][l][t])); return r; });
    }
    /** Opposite algebra x*y = yx. */
    public SparseAlgebra opposite() { return fromProduct(name+"^op",n,(i,j)->dense(j,i)); }
    /** Commutator algebra [x,y]=xy-yx (a Lie algebra iff the Jacobi identity holds, e.g. when A is associative or alternative-Malcev fails). */
    public SparseAlgebra commutatorAlgebra() { return fromProduct(name+"^-",n,(i,j)->sub(dense(i,j),dense(j,i))); }
    /** Symmetrized algebra x o y = (xy+yx)/2. */
    public SparseAlgebra jordanSymmetrization() { return fromProduct(name+"^+",n,(i,j)->scale(add(dense(i,j),dense(j,i)),Rational.of(1,2))); }

    // ------------------------------------------------------------------ arithmetic
    public Rational[] dense(int i,int j) { Rational[] r=Echelon.zeros(n); for(int t=0;t<idx[i][j].length;t++) r[idx[i][j][t]]=val[i][j][t]; return r; }
    public Rational[] multiply(Rational[] x,Rational[] y) {
        if(x.length!=n||y.length!=n) throw MathFailure.invalid("Vector dimension mismatch");
        Rational[] r=Echelon.zeros(n);
        for(int i=0;i<n;i++) { if(x[i].signum()==0) continue; for(int j=0;j<n;j++) { if(y[j].signum()==0) continue; Rational s=x[i].multiply(y[j]); for(int t=0;t<idx[i][j].length;t++) r[idx[i][j][t]]=r[idx[i][j][t]].add(s.multiply(val[i][j][t])); } }
        return r;
    }
    /** Sparse product of a sparse vector with a basis vector on the right. */
    Map<Integer,Rational> times(Map<Integer,Rational> x,int j,boolean basisOnLeft) {
        Map<Integer,Rational> r=new HashMap<>();
        for(Map.Entry<Integer,Rational> e:x.entrySet()) { int i=e.getKey(); int a=basisOnLeft?j:i,b=basisOnLeft?i:j; for(int t=0;t<idx[a][b].length;t++) r.merge(idx[a][b][t],e.getValue().multiply(val[a][b][t]),Rational::add); }
        r.values().removeIf(q->q.signum()==0); return r;
    }
    Map<Integer,Rational> basisProduct(int i,int j) { Map<Integer,Rational> r=new HashMap<>(); for(int t=0;t<idx[i][j].length;t++) r.put(idx[i][j][t],val[i][j][t]); return r; }
    Map<Integer,Rational> productOfSparse(Map<Integer,Rational> x,Map<Integer,Rational> y) {
        Map<Integer,Rational> r=new HashMap<>();
        for(Map.Entry<Integer,Rational> a:x.entrySet()) for(Map.Entry<Integer,Rational> b:y.entrySet()) { int i=a.getKey(),j=b.getKey(); Rational s=a.getValue().multiply(b.getValue()); for(int t=0;t<idx[i][j].length;t++) r.merge(idx[i][j][t],s.multiply(val[i][j][t]),Rational::add); }
        r.values().removeIf(q->q.signum()==0); return r;
    }
    public static Rational[] add(Rational[] a,Rational[] b) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=a[i].add(b[i]); return r; }
    static Rational[] sub(Rational[] a,Rational[] b) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=a[i].subtract(b[i]); return r; }
    public static Rational[] scale(Rational[] a,Rational q) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=a[i].multiply(q); return r; }
    public static boolean isZero(Rational[] a) { for(Rational q:a) if(q.signum()!=0) return false; return true; }
    public Rational[] associator(Rational[] x,Rational[] y,Rational[] z) { return sub(multiply(multiply(x,y),z),multiply(x,multiply(y,z))); }
    /** Sparse associator of basis elements. */
    public Map<Integer,Rational> basisAssociator(int i,int j,int k) {
        Map<Integer,Rational> left=times(basisProduct(i,j),k,false),right=times(basisProduct(j,k),i,true);
        for(Map.Entry<Integer,Rational> e:right.entrySet()) left.merge(e.getKey(),e.getValue().negate(),Rational::add);
        left.values().removeIf(q->q.signum()==0); return left;
    }
    public RationalMatrix leftMatrix(Rational[] x) { Rational[][] m=new Rational[n][n]; for(int j=0;j<n;j++) { Rational[] c=multiply(x,Echelon.unit(n,j)); for(int i=0;i<n;i++) m[i][j]=c[i]; } return new RationalMatrix(m); }
    public RationalMatrix rightMatrix(Rational[] x) { Rational[][] m=new Rational[n][n]; for(int j=0;j<n;j++) { Rational[] c=multiply(Echelon.unit(n,j),x); for(int i=0;i<n;i++) m[i][j]=c[i]; } return new RationalMatrix(m); }
    public boolean hasIdentityElementZero() { for(int i=0;i<n;i++) { Map<Integer,Rational> a=basisProduct(0,i),b=basisProduct(i,0); if(a.size()!=1||!Rational.ONE.equals(a.get(i))||b.size()!=1||!Rational.ONE.equals(b.get(i))) return false; } return true; }

    // ------------------------------------------------------------------ identities and varieties
    /** Value of a multilinear identity at basis indices (sparse); identities assume nothing about the algebra. */
    public Map<Integer,Rational> identityValue(Identity id,int[] t) {
        switch(id) {
            case ASSOCIATIVE: return basisAssociator(t[0],t[1],t[2]);
            case ALTERNATIVE_LEFT: return plus(basisAssociator(t[0],t[1],t[2]),basisAssociator(t[1],t[0],t[2]),Rational.ONE);
            case ALTERNATIVE_RIGHT: return plus(basisAssociator(t[0],t[1],t[2]),basisAssociator(t[0],t[2],t[1]),Rational.ONE);
            case FLEXIBLE: return plus(basisAssociator(t[0],t[1],t[2]),basisAssociator(t[2],t[1],t[0]),Rational.ONE);
            case COMMUTATIVE: return plus(basisProduct(t[0],t[1]),basisProduct(t[1],t[0]),Rational.of(-1));
            case ANTICOMMUTATIVE: return plus(basisProduct(t[0],t[1]),basisProduct(t[1],t[0]),Rational.ONE);
            case JACOBI: return plus(plus(times(basisProduct(t[0],t[1]),t[2],false),times(basisProduct(t[1],t[2]),t[0],false),Rational.ONE),times(basisProduct(t[2],t[0]),t[1],false),Rational.ONE);
            case JORDAN: { int x=t[0],y=t[1],z=t[2],u=t[3];
                Map<Integer,Rational> l=plus(plus(times(times(basisProduct(x,y),u,false),z,false),times(times(basisProduct(y,z),u,false),x,false),Rational.ONE),times(times(basisProduct(z,x),u,false),y,false),Rational.ONE);
                Map<Integer,Rational> r=plus(plus(productOfSparse(basisProduct(x,y),basisProduct(u,z)),productOfSparse(basisProduct(y,z),basisProduct(u,x)),Rational.ONE),productOfSparse(basisProduct(z,x),basisProduct(u,y)),Rational.ONE);
                return plus(l,r,Rational.of(-1)); }
            default: throw new IllegalStateException();
        }
    }
    static Map<Integer,Rational> plus(Map<Integer,Rational> a,Map<Integer,Rational> b,Rational f) { Map<Integer,Rational> r=new HashMap<>(a); for(Map.Entry<Integer,Rational> e:b.entrySet()) r.merge(e.getKey(),e.getValue().multiply(f),Rational::add); r.values().removeIf(q->q.signum()==0); return r; }
    public interface TupleFilter { boolean accept(int[] tuple); }
    /** First basis tuple violating the identity (subject to the filter), or null. Arity-4 checks are limited to dimension 40. */
    public int[] firstViolation(Identity id,TupleFilter filter) {
        if(id.arity==4&&n>40) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Quartic identity checks limited to dimension 40");
        int[] t=new int[id.arity]; long total=1; for(int i=0;i<id.arity;i++) total*=n;
        for(long c=0;c<total;c++) { long r=c; for(int i=id.arity-1;i>=0;i--) { t[i]=(int)(r%n); r/=n; } if(filter!=null&&!filter.accept(t)) continue; if(!identityValue(id,t).isEmpty()) return t.clone(); }
        return null;
    }
    public boolean satisfies(Identity id) { return firstViolation(id,null)==null; }
    public boolean belongsTo(Variety v) { for(Identity id:v.identities) if(!satisfies(id)) return false; return true; }
    /** Number of basis triples with a nonzero associator. */
    public long nonzeroAssociatorCount() { long c=0; for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) if(!basisAssociator(i,j,k).isEmpty()) c++; return c; }
    /** Dimension of the span of all associators (the associator subspace). */
    public int associatorSpanDimension() { SparseRationalSystem s=new SparseRationalSystem(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) { Map<Integer,Rational> a=basisAssociator(i,j,k); if(!a.isEmpty()) { s.add(a); if(s.rank()==n) return n; } } return s.rank(); }

    // ------------------------------------------------------------------ nuclei, centres, derivations
    public enum Nucleus { LEFT, MIDDLE, RIGHT, NUCLEUS, COMMUTATIVE_CENTER, CENTER }
    /** Exact basis of a nucleus or centre: LEFT {a:(a,x,y)=0}, MIDDLE {a:(x,a,y)=0}, RIGHT {a:(x,y,a)=0}, COMMUTATIVE_CENTER {a: ax=xa}. */
    public List<Rational[]> nucleus(Nucleus kind) {
        SparseRationalSystem s=new SparseRationalSystem(n);
        boolean l=kind==Nucleus.LEFT||kind==Nucleus.NUCLEUS||kind==Nucleus.CENTER,m=kind==Nucleus.MIDDLE||kind==Nucleus.NUCLEUS||kind==Nucleus.CENTER,r=kind==Nucleus.RIGHT||kind==Nucleus.NUCLEUS||kind==Nucleus.CENTER;
        boolean c=kind==Nucleus.COMMUTATIVE_CENTER||kind==Nucleus.CENTER;
        for(int x0=0;x0<n;x0++) for(int y0=0;y0<n;y0++) { final int x=x0,y=y0;
            if(l) addLinear(s,a->basisAssociator(a,x,y)); if(m) addLinear(s,a->basisAssociator(x,a,y)); if(r) addLinear(s,a->basisAssociator(x,y,a));
            if(s.rank()==n) return Collections.emptyList();
        }
        if(c) for(int x0=0;x0<n;x0++) { final int x=x0; addLinear(s,a->plus(basisProduct(a,x),basisProduct(x,a),Rational.of(-1))); }
        List<Rational[]> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) out.add(toArray(v)); return out;
    }
    interface LinearImage { Map<Integer,Rational> image(int basisIndex); }
    /** Adds the n output-coordinate equations sum_a x_a image(a)_k = 0. */
    private void addLinear(SparseRationalSystem s,LinearImage f) {
        Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
        for(int a=0;a<n;a++) for(Map.Entry<Integer,Rational> e:f.image(a).entrySet()) eq.computeIfAbsent(e.getKey(),k->new HashMap<>()).put(a,e.getValue());
        for(Map<Integer,Rational> row:eq.values()) s.add(row);
    }
    public static Rational[] toArray(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    /** Exact basis of the derivation algebra Der(A) as n x n matrices D with D(xy)=D(x)y+xD(y); unknown D_ij at i*n+j. */
    public List<RationalMatrix> derivations() {
        if(n>64) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Derivation solver limited to dimension 64 (n^2 unknowns)");
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(int j=0;j<n;j++) for(int k=0;k<n;k++) {
            Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
            // D(e_j e_k): sum_p c_jk^p D(e_p) -> coefficient of D_{l p} in output l
            for(int t=0;t<idx[j][k].length;t++) { int p=idx[j][k][t]; for(int l=0;l<n;l++) eq.computeIfAbsent(l,z->new HashMap<>()).merge(l*n+p,val[j][k][t],Rational::add); }
            // - D(e_j) e_k = - sum_i D_ij e_i e_k
            for(int i=0;i<n;i++) for(int t=0;t<idx[i][k].length;t++) eq.computeIfAbsent(idx[i][k][t],z->new HashMap<>()).merge(i*n+j,val[i][k][t].negate(),Rational::add);
            // - e_j D(e_k) = - sum_i D_ik e_j e_i
            for(int i=0;i<n;i++) for(int t=0;t<idx[j][i].length;t++) eq.computeIfAbsent(idx[j][i][t],z->new HashMap<>()).merge(i*n+k,val[j][i][t].negate(),Rational::add);
            for(Map<Integer,Rational> row:eq.values()) { row.values().removeIf(q->q.signum()==0); if(!row.isEmpty()) s.add(row); }
        }
        List<RationalMatrix> out=new ArrayList<>(); for(Map<Integer,Rational> v:s.sparseNullspace()) { Rational[] d=Echelon.zeros(n*n); for(Map.Entry<Integer,Rational> e:v.entrySet()) d[e.getKey()]=e.getValue(); out.add(Echelon.unflatten(d,n,n)); }
        return out;
    }
    public boolean isDerivation(RationalMatrix d) {
        if(d.rows()!=n||d.columns()!=n) throw MathFailure.invalid("Derivation matrix size mismatch");
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] ei=Echelon.unit(n,i),ej=Echelon.unit(n,j); Rational[] lhs=Echelon.apply(d,multiply(ei,ej)),rhs=add(multiply(Echelon.apply(d,ei),ej),multiply(ei,Echelon.apply(d,ej))); if(!Arrays.equals(lhs,rhs)) return false; }
        return true;
    }
    public boolean isAutomorphism(RationalMatrix g) {
        if(g.rows()!=n||g.columns()!=n||g.determinant().signum()==0) return false;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] ei=Echelon.unit(n,i),ej=Echelon.unit(n,j); if(!Arrays.equals(Echelon.apply(g,multiply(ei,ej)),multiply(Echelon.apply(g,ei),Echelon.apply(g,ej)))) return false; }
        return true;
    }
    /** Two-sided ideal generated by the given vectors: closure under all L_{e_i} and R_{e_i}. */
    public Echelon idealGenerated(List<Rational[]> seeds) { return Echelon.invariantClosure(multiplicationOperators(),seeds,n); }
    /** Subalgebra generated by the vectors (closure under products, unit not added). */
    public Echelon subalgebraGenerated(List<Rational[]> seeds) {
        Echelon e=new Echelon(n); List<Rational[]> found=new ArrayList<>(); for(Rational[] s:seeds) if(e.add(s)) found.add(s);
        boolean grew=true; while(grew) { grew=false; List<Rational[]> snapshot=new ArrayList<>(found); for(Rational[] a:snapshot) for(Rational[] b:snapshot) { Rational[] p=multiply(a,b); if(e.add(p)) { found.add(p); grew=true; } } }
        return e;
    }
    public List<RationalMatrix> multiplicationOperators() { List<RationalMatrix> ops=new ArrayList<>(); for(int i=0;i<n;i++) { ops.add(leftMatrix(Echelon.unit(n,i))); ops.add(rightMatrix(Echelon.unit(n,i))); } return ops; }
    /** True when the span of the basis is a two-sided ideal. */
    public boolean isIdeal(List<Rational[]> basis) { Echelon e=new Echelon(n); for(Rational[] b:basis) e.add(b); for(Rational[] b:e.basis()) for(int i=0;i<n;i++) { if(!e.contains(multiply(Echelon.unit(n,i),b))||!e.contains(multiply(b,Echelon.unit(n,i)))) return false; } return true; }
    /** Quotient algebra A/I on the standard complement coordinates of I; requires I to be a two-sided ideal. */
    public SparseAlgebra quotient(List<Rational[]> idealBasis) {
        if(!isIdeal(idealBasis)) throw MathFailure.undefined("Quotient requires a two-sided ideal");
        Echelon e=new Echelon(n); for(Rational[] b:idealBasis) e.add(b); int k=e.dimension(); if(k==n) throw MathFailure.undefined("Quotient by the whole algebra is the zero algebra, which has no positive-dimensional carrier");
        List<Integer> comp=new ArrayList<>(); Echelon full=new Echelon(n); for(Rational[] b:e.basis()) full.add(b); for(int i=0;i<n;i++) if(full.add(Echelon.unit(n,i))) comp.add(i);
        List<Rational[]> all=new ArrayList<>(e.basis()); for(int c:comp) all.add(Echelon.unit(n,c)); Echelon coords=new Echelon(n); for(Rational[] b:all) coords.add(b);
        int q=comp.size();
        return fromProduct(name+"/I",q,(a,b)->{ Rational[] p=multiply(Echelon.unit(n,comp.get(a)),Echelon.unit(n,comp.get(b))); Rational[] c=coords.coordinates(p); Rational[] r=new Rational[q]; for(int t=0;t<q;t++) r[t]=c[k+t]; return r; });
    }
    /** Dimension of the associative algebra generated by the identity and all L_{e_i}, R_{e_i} (the multiplication algebra). */
    public int multiplicationAlgebraDimension(int cap) { return NonAssociativeBimodule.generatedAssociativeDimension(multiplicationOperators(),n,cap); }
    /** Rank of the span of the defects L_{e_i e_j} - L_{e_i} L_{e_j} (zero iff the regular left action is multiplicative, i.e. iff A is associative). */
    public int leftMultiplicativityDefectRank() {
        List<RationalMatrix> left=new ArrayList<>(); for(int i=0;i<n;i++) left.add(leftMatrix(Echelon.unit(n,i)));
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { RationalMatrix d=leftMatrix(dense(i,j)).subtract(left.get(i).multiply(left.get(j))); Map<Integer,Rational> row=new HashMap<>(); for(int a=0;a<n;a++) for(int b=0;b<n;b++) if(d.get(a,b).signum()!=0) row.put(a*n+b,d.get(a,b)); if(!row.isEmpty()) s.add(row); }
        return s.rank();
    }
    @Override public boolean equals(Object o) { if(!(o instanceof SparseAlgebra)) return false; SparseAlgebra b=(SparseAlgebra)o; if(b.n!=n) return false; for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!basisProduct(i,j).equals(b.basisProduct(i,j))) return false; return true; }
    @Override public int hashCode() { int h=n; for(int i=0;i<n;i++) for(int j=0;j<n;j++) h=31*h+basisProduct(i,j).hashCode(); return h; }
    @Override public String toString() { return "SparseAlgebra("+name+", dim "+n+")"; }
}
