package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * A finite group of invertible rational n x n matrices, given by generators and closed exactly under multiplication
 * (order cap {@link #MAX_ORDER}). Supplies exact invariant theory for tensor representations:
 * <ul>
 * <li>induced matrices on the tensor power V^{(x)k}, the symmetric power Sym^k V (monomial basis) and the exterior power
 * Lambda^k V (increasing-index basis), and on Sym^2 of any representation (e.g. elasticity tensors Sym^2(Sym^2 V));</li>
 * <li>invariant subspaces as exact null spaces of (rho(g) - 1) over the generators (equivalent to invariance under the
 * whole group);</li>
 * <li>an independent Molien-type count (1/|G|) sum_g chi(g), with chi of Sym^k and Lambda^k from Newton's identities in the
 * power sums tr(g^j); the two counts are compared exactly.</li>
 * </ul>
 * Symmetric matrices are rank-two symmetric tensors (Sym^2), not rank-three; rank three is Sym^3. A point group sharing an
 * invariant tensor with a gauge-theoretic structure is not thereby a gauge group.
 */
public final class FiniteMatrixGroup implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_ORDER=5000;
    private final int n; private final List<RationalMatrix> generators; private final List<RationalMatrix> elements;
    public FiniteMatrixGroup(List<RationalMatrix> generators) {
        if(generators.isEmpty()) throw MathFailure.invalid("At least one generator"); n=generators.get(0).rows();
        if(n<1||n>8) throw MathFailure.invalid("Matrix size 1..8");
        for(RationalMatrix g:generators) { if(g.rows()!=n||g.columns()!=n) throw MathFailure.invalid("Generators must be square of one size"); if(g.determinant().signum()==0) throw MathFailure.invalid("Generators must be invertible"); }
        this.generators=Collections.unmodifiableList(new ArrayList<>(generators));
        LinkedHashSet<RationalMatrix> set=new LinkedHashSet<>(); Deque<RationalMatrix> q=new ArrayDeque<>(); RationalMatrix id=RationalMatrix.identity(n); set.add(id); q.add(id);
        while(!q.isEmpty()) { RationalMatrix x=q.poll(); for(RationalMatrix g:generators) { RationalMatrix y=g.multiply(x); if(set.add(y)) { q.add(y); if(set.size()>MAX_ORDER) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Group closure exceeds "+MAX_ORDER+" elements (infinite or too large)"); } } }
        elements=Collections.unmodifiableList(new ArrayList<>(set));
    }
    public int degree() { return n; } public int order() { return elements.size(); }
    public List<RationalMatrix> elements() { return elements; } public List<RationalMatrix> generators() { return generators; }

    public enum Power { TENSOR, SYMMETRIC, EXTERIOR }
    /** Basis labels of the induced space: index tuples (tensor), nondecreasing tuples (symmetric), increasing tuples (exterior). */
    public static List<int[]> basis(int n,int k,Power p) {
        List<int[]> out=new ArrayList<>(); rec(n,k,p,new int[k],0,0,out); return out;
    }
    private static void rec(int n,int k,Power p,int[] cur,int pos,int min,List<int[]> out) {
        if(pos==k) { out.add(cur.clone()); return; }
        for(int i=(p==Power.TENSOR?0:min);i<n;i++) { cur[pos]=i; rec(n,k,p,cur,pos+1,p==Power.EXTERIOR?i+1:i,out); }
    }
    /** Matrix of g on the k-th tensor/symmetric/exterior power (k&lt;=4, induced dimension &lt;=4096). */
    public static RationalMatrix induced(RationalMatrix g,int k,Power p) {
        int n=g.rows(); List<int[]> b=basis(n,k,p); int d=b.size(); if(d>4096) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Induced dimension exceeds 4096");
        Map<List<Integer>,Integer> idx=new HashMap<>(); for(int i=0;i<d;i++) idx.put(toList(b.get(i)),i);
        Rational[][] m=new Rational[d][d]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int col=0;col<d;col++) { int[] src=b.get(col);
            // image of e_{src_1} (x) ... (x) e_{src_k} = sum over (i_1..i_k) prod g[i_t][src_t] e_{i_1}...e_{i_k}, then projected to the chosen basis
            int[] tgt=new int[k]; expand(g,src,tgt,0,Rational.ONE,p,idx,m,col,n); }
        return new RationalMatrix(m);
    }
    private static void expand(RationalMatrix g,int[] src,int[] tgt,int pos,Rational coef,Power p,Map<List<Integer>,Integer> idx,Rational[][] m,int col,int n) {
        if(coef.signum()==0) return;
        if(pos==src.length) {
            int[] t=tgt.clone(); int sign=1;
            if(p!=Power.TENSOR) { for(int i=1;i<t.length;i++) for(int j=i;j>0&&t[j-1]>t[j];j--) { int x=t[j]; t[j]=t[j-1]; t[j-1]=x; sign=-sign; } if(p==Power.EXTERIOR) { for(int i=1;i<t.length;i++) if(t[i]==t[i-1]) return; } else sign=1; }
            int row=idx.get(toList(t)); m[row][col]=m[row][col].add(sign>0?coef:coef.negate()); return; }
        for(int i=0;i<n;i++) { Rational x=g.get(i,src[pos]); if(x.signum()==0) continue; tgt[pos]=i; expand(g,src,tgt,pos+1,coef.multiply(x),p,idx,m,col,n); }
    }
    private static List<Integer> toList(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
    /**
     * Symmetric power matrices are written in the monomial basis x^alpha with the product of basis vectors as basis element,
     * i.e. the image of e_{i1}...e_{ik} (commuting). For TENSOR and EXTERIOR the standard bases are used.
     * Invariant subspace of the representation given by matrices of the generators.
     */
    public static List<RationalVector> invariants(List<RationalMatrix> rep) {
        int d=rep.get(0).rows(); SparseRationalSystem s=new SparseRationalSystem(d);
        for(RationalMatrix r:rep) for(int i=0;i<d;i++) { Map<Integer,Rational> eq=new HashMap<>(); for(int j=0;j<d;j++) { Rational v=r.get(i,j); if(i==j) v=v.subtract(Rational.ONE); if(v.signum()!=0) eq.put(j,v); } if(!eq.isEmpty()) s.add(eq); }
        return s.nullspace();
    }
    public List<RationalVector> invariants(int k,Power p) { List<RationalMatrix> rep=new ArrayList<>(); for(RationalMatrix g:generators) rep.add(induced(g,k,p)); return invariants(rep); }
    /** Invariants of Sym^2 of the k-th symmetric power (k=2: elasticity-type tensors). */
    public List<RationalVector> symmetricSquareOfSymmetricPowerInvariants(int k) { List<RationalMatrix> rep=new ArrayList<>(); for(RationalMatrix g:generators) rep.add(induced(induced(g,k,Power.SYMMETRIC),2,Power.SYMMETRIC)); return invariants(rep); }
    /** Independent Molien-type count (1/|G|) sum_g chi(g) using power sums p_j = tr(g^j). */
    public Rational characterCount(int k,Power p) { Rational s=Rational.ZERO; for(RationalMatrix g:elements) s=s.add(character(g,k,p)); return s.divide(Rational.of(order())); }
    public Rational characterCountSymmetricSquareOfSymmetricPower(int k) { Rational s=Rational.ZERO; for(RationalMatrix g:elements) s=s.add(character(induced(g,k,Power.SYMMETRIC),2,Power.SYMMETRIC)); return s.divide(Rational.of(order())); }
    public static Rational character(RationalMatrix g,int k,Power p) {
        Rational[] ps=new Rational[k+1]; RationalMatrix x=g; for(int j=1;j<=k;j++) { ps[j]=x.trace(); x=x.multiply(g); }
        if(p==Power.TENSOR) { Rational r=Rational.ONE; for(int j=0;j<k;j++) r=r.multiply(ps[1]); return r; }
        Rational[] e=new Rational[k+1]; e[0]=Rational.ONE;
        for(int m=1;m<=k;m++) { Rational s=Rational.ZERO; for(int j=1;j<=m;j++) { Rational t=ps[j].multiply(e[m-j]); s=(p==Power.SYMMETRIC||j%2==1)?s.add(t):s.subtract(t); } e[m]=s.divide(Rational.of(m)); }
        return e[k];
    }
    /** Elements fixing every given vector (isotropy subgroup), as a list. */
    public List<RationalMatrix> stabilizer(List<Rational[]> vectors) {
        List<RationalMatrix> out=new ArrayList<>(); outer: for(RationalMatrix g:elements) { for(Rational[] v:vectors) if(!Arrays.equals(Echelon.apply(g,v),v)) continue outer; out.add(g); } return out;
    }
    /** Reynolds average (1/|G|) sum_g rho(g) v on the k-th power. */
    public Rational[] reynolds(Rational[] v,int k,Power p) { Rational[] r=Echelon.zeros(v.length); for(RationalMatrix g:elements) r=SparseAlgebra.add(r,Echelon.apply(induced(g,k,p),v)); return SparseAlgebra.scale(r,Rational.of(1,order())); }

    // ---------------------------------------------------------------- standard and native groups
    /** The full cubic group O_h of 3 x 3 signed permutation matrices (order 48). */
    public static FiniteMatrixGroup cubicOh() { return new FiniteMatrixGroup(Arrays.asList(signedPerm(new int[]{1,2,0},new int[]{1,1,1}),signedPerm(new int[]{1,0,2},new int[]{1,1,1}),signedPerm(new int[]{0,1,2},new int[]{-1,1,1}))); }
    /** The tetragonal group D_4h (order 16). */
    public static FiniteMatrixGroup tetragonalD4h() { return new FiniteMatrixGroup(Arrays.asList(signedPerm(new int[]{1,0,2},new int[]{-1,1,1}),signedPerm(new int[]{0,1,2},new int[]{-1,1,1}),signedPerm(new int[]{0,1,2},new int[]{1,1,-1}))); }
    /** Orthorhombic D_2h (order 8). */
    public static FiniteMatrixGroup orthorhombicD2h() { return new FiniteMatrixGroup(Arrays.asList(signedPerm(new int[]{0,1,2},new int[]{-1,1,1}),signedPerm(new int[]{0,1,2},new int[]{1,-1,1}),signedPerm(new int[]{0,1,2},new int[]{1,1,-1}))); }
    public static RationalMatrix signedPerm(int[] perm,int[] signs) { int n=perm.length; Rational[][] m=new Rational[n][n]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); for(int j=0;j<n;j++) m[perm[j]][j]=Rational.of(signs[j]); return new RationalMatrix(m); }
    /**
     * The group of signed permutations of the seven imaginary octonion units that are algebra automorphisms of the native
     * O(Q) table, derived by exhaustive exact search (every signed permutation is tested against the full table), acting on
     * Im O = Q^7. Its order is computed, not assumed.
     */
    public static FiniteMatrixGroup octonionSignedPermutationAutomorphisms() {
        SparseAlgebra o=SparseAlgebra.octonions(); List<RationalMatrix> autos=new ArrayList<>();
        int[] perm=new int[7]; boolean[] used=new boolean[7]; searchPerm(o,perm,used,0,autos);
        // restrict to Im O
        List<RationalMatrix> gens=new ArrayList<>(); for(RationalMatrix a:autos) { Rational[][] m=new Rational[7][7]; for(int i=0;i<7;i++) for(int j=0;j<7;j++) m[i][j]=a.get(i+1,j+1); gens.add(new RationalMatrix(m)); }
        List<RationalMatrix> chosen=new ArrayList<>(); FiniteMatrixGroup g=null; Set<RationalMatrix> current=new HashSet<>(); current.add(RationalMatrix.identity(7));
        for(RationalMatrix a:gens) if(!current.contains(a)) { chosen.add(a); g=new FiniteMatrixGroup(chosen); current=new HashSet<>(g.elements()); }
        if(g==null||g.order()!=gens.size()||!current.containsAll(gens)) throw new IllegalStateException("Automorphism set is not a group"); return g;
    }
    private static void searchPerm(SparseAlgebra o,int[] perm,boolean[] used,int pos,List<RationalMatrix> out) {
        if(pos==7) { for(int s=0;s<128;s++) { int[] full=new int[8],sg=new int[8]; full[0]=0; sg[0]=1; for(int i=0;i<7;i++) { full[i+1]=perm[i]+1; sg[i+1]=((s>>i)&1)==1?-1:1; } RationalMatrix m=signedPerm(full,sg); if(o.isAutomorphism(m)) out.add(m); } return; }
        for(int i=0;i<7;i++) if(!used[i]) { used[i]=true; perm[pos]=i; if(partialOk(o,perm,pos)) searchPerm(o,perm,used,pos+1,out); used[i]=false; }
    }
    /** Necessary condition on unsigned images: e_a e_b = +-e_c must map to e_pa e_pb = +-e_pc. */
    private static boolean partialOk(SparseAlgebra o,int[] perm,int pos) {
        for(int a=0;a<=pos;a++) for(int b=0;b<=pos;b++) { if(a==b) continue; int c=-1; for(int k=1;k<8;k++) if(o.coefficient(a+1,b+1,k).signum()!=0) c=k-1; if(c<0||c>pos) continue; int img=-1; for(int k=1;k<8;k++) if(o.coefficient(perm[a]+1,perm[b]+1,k).signum()!=0) img=k-1; if(img!=perm[c]) return false; }
        return true;
    }
    /** The octonion 3-form phi_ijk = &lt;e_i e_j, e_k&gt; on Im O as a vector in the exterior-power basis. */
    public static Rational[] octonionThreeForm() { SparseAlgebra o=SparseAlgebra.octonions(); List<int[]> b=basis(7,3,Power.EXTERIOR); Rational[] r=new Rational[b.size()]; for(int t=0;t<b.size();t++) { int[] x=b.get(t); r[t]=o.coefficient(x[0]+1,x[1]+1,x[2]+1); } return r; }
}
