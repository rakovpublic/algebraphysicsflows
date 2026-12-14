package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 44 (T1007, T1008; original Tasks 36, 38). Z_n-equivariant finite Dirac index on V = O^n and generation-selection criteria.
 *
 * <p>Construction (nothing inserted beyond the stated choices): the octonion slot O = O(Q) with left multiplications L_e from the actual table;
 * a grading gamma on O (type 0: the native Two-Tier grading automorphism alpha = +1 on H_O = <1,e1,e2,e3>, -1 on H_O e4; type 1: the
 * colour-invariant involution gamma_u = -1 on e_u, +1 elsewhere, for the colour direction u); tau = cyclic shift of the n copies; D = 1 (x) D0
 * + s (tau (x) A + tau^-1 (x) A) with D0 = odd symmetric part of L_{e_k0} gamma, A = odd symmetric part of L_{e_k1} gamma (for gamma = alpha and k >= 4, L_{e_k} alpha is
 * already symmetric and odd) (odd part: (X - gamma X gamma)/2;
 * symmetric part (X + X^T)/2). D is self-adjoint, odd and tau-equivariant by construction (checked).</p>
 *
 * <p>Theorem (finite McKean-Singer, proved in the Session 44 results): for every such D and every j,
 * tr(tau^j | ker D cap V+) - tr(tau^j | ker D cap V-) = Str(tau^j) = tr(gamma tau^j); for j != 0 mod n the right side is 0 (tau^j has no
 * diagonal blocks), for j = 0 it is n Str_O(gamma). Hence the equivariant index character is Str_O(gamma) times the regular character of Z_n
 * for every n: it is independent of D and cannot single out n = 3.</p>
 */
public final class EquivariantFiniteIndex {
    private EquivariantFiniteIndex() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }

    static Op oddSym(Op x,Op g) { Op s=x.add(x.transpose()).scale(Rational.of(1,2)); return s.subtract(g.multiply(s).multiply(g)).scale(Rational.of(1,2)); }
    static Op kronShift(int n,int shift,Op a) { int m=a.n; Op r=new Op(n*m); for(int k=0;k<n;k++) { int l=((k+shift)%n+n)%n; for(int i=0;i<m;i++) for(Map.Entry<Integer,Rational> e:a.rows.get(i).entrySet()) r.put(l*m+i,k*m+e.getKey(),e.getValue()); } return r; }

    /**
     * Input [n, gradingType, s, k0, k1, u] (n = 1..6 copies; gradingType 0 alpha, 1 gamma_u; k0, k1 in 0..7 with 0 meaning the zero operator).
     * Rows (8 columns): 0: [n, dim V, Str_O(gamma), flag(D symmetric), flag(D odd), flag(D tau-equivariant), dim ker D cap V+, dim ker D cap V-];
     * a further row n+1: [rank D, flag(D0 != 0), flag(A != 0), 0, 0, 0, 0, 0];
     * 1..n: [j, tr(tau^j | ker+), tr(tau^j | ker-), equivariant index character, Str(tau^j), flag(character = supertrace), flag(colour stab(e_u)
     * commutes with gamma on O), flag(colour commutes with D0)].
     */
    public static RationalMatrix z3DiracIndex(int n,int gradingType,Rational s,int k0,int k1,int u) {
        if(n<1||n>6) throw MathFailure.invalid("n in 1..6"); if(gradingType<0||gradingType>1) throw MathFailure.invalid("grading type 0 or 1");
        if(k0<0||k0>7||k1<0||k1>7||u<1||u>7) throw MathFailure.invalid("k0, k1 in 0..7, u in 1..7");
        SparseAlgebra o=SparseAlgebra.octonions(); Op g=new Op(8);
        for(int k=0;k<8;k++) g.put(k,k,gradingType==0?(k>=4?Rational.of(-1):Rational.ONE):(k==u?Rational.of(-1):Rational.ONE));
        Op d0=k0==0?new Op(8):oddSym(Op.of(o.leftMatrix(Echelon.unit(8,k0))).multiply(g),g),a=k1==0?new Op(8):oddSym(Op.of(o.leftMatrix(Echelon.unit(8,k1))).multiply(g),g);
        Op D=kronShift(n,0,d0).add(kronShift(n,1,a).add(kronShift(n,-1,a)).scale(s)); Op G=kronShift(n,0,g),tau=kronShift(n,1,Op.identity(8));
        int N=8*n; Op id=Op.identity(N); Op pp=id.add(G).scale(Rational.of(1,2)),pm=id.subtract(G).scale(Rational.of(1,2));
        boolean sym=D.transpose().equals(D),odd=D.multiply(G).add(G.multiply(D)).isZero(),eq=D.commutesWith(tau);
        List<Rational[]> kp=kernelIn(D,pp),km=kernelIn(D,pm);
        List<Op> colour=DixonWeakColourLattice.data(u).colour; boolean cg=true,cd=true; for(Op x:colour) { Op x8=DixonModuleCategory.octonionBlock(x); cg&=x8.commutesWith(g); cd&=x8.commutesWith(d0); }
        Rational strO=g.trace();
        List<Rational[]> rows=new ArrayList<>(); rows.add(new Rational[]{Rational.of(n),Rational.of(N),strO,fl(sym),fl(odd),fl(eq),Rational.of(kp.size()),Rational.of(km.size())});
        Op tj=Op.identity(N);
        for(int j=0;j<n;j++) { Rational a1=traceOn(tj,kp),a2=traceOn(tj,km),str=G.multiply(tj).trace(); Rational ch=a1.subtract(a2);
            rows.add(new Rational[]{Rational.of(j),a1,a2,ch,str,fl(ch.equals(str)),fl(cg),fl(cd)}); tj=tj.multiply(tau); }
        rows.add(new Rational[]{Rational.of(N-kp.size()-km.size()),fl(!d0.isZero()),fl(!a.isZero()),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** Basis of ker D intersected with the image of the projector p (p commutes with D^2 and D is odd, so ker D = ker D+ (+) ker D-). */
    static List<Rational[]> kernelIn(Op D,Op p) {
        int N=D.n; List<Rational[]> img=DixonModuleCategory.image(p); if(img.isEmpty()) return img;
        SparseRationalSystem s=new SparseRationalSystem(img.size()); Map<Integer,Map<Integer,Rational>> eqs=new HashMap<>();
        for(int j=0;j<img.size();j++) { Rational[] w=DixonModuleCategory.apply(D,img.get(j)); for(int i=0;i<N;i++) if(w[i].signum()!=0) eqs.computeIfAbsent(i,z->new HashMap<>()).put(j,w[i]); }
        for(Map<Integer,Rational> r:eqs.values()) s.add(r);
        List<Rational[]> out=new ArrayList<>(); for(mathematics.linear.RationalVector v:s.nullspace()) { Rational[] x=Echelon.zeros(N); for(int j=0;j<img.size();j++) if(v.get(j).signum()!=0) x=SparseAlgebra.add(x,SparseAlgebra.scale(img.get(j),v.get(j))); out.add(x); }
        return out;
    }
    /** Trace of an operator preserving span(basis), restricted to that span. */
    static Rational traceOn(Op t,List<Rational[]> basis) {
        if(basis.isEmpty()) return Rational.ZERO; Echelon e=new Echelon(t.n); for(Rational[] b:basis) e.add(b); List<Rational[]> eb=e.basis(); Rational tr=Rational.ZERO;
        for(int j=0;j<eb.size();j++) { Rational[] c=e.coordinates(DixonModuleCategory.apply(t,eb.get(j))); if(c==null) throw MathFailure.undefined("Kernel not invariant under tau"); tr=tr.add(c[j]); }
        return tr;
    }

    /**
     * T1008 (Task 38). Generation-selection criteria for n = 1..nmax copies of the operator-derived Dixon content (colour direction u = 3).
     * Row 0: [nmax, chiral doublets per copy, flag(colour content vectorlike in each chirality), #subgroups of S3, sizes of faithful transitive
     * S3-sets found (count), smallest such size, 0, 0]. Rows n: [n, flag(Witten: n * doublets even), flag(colour cubic anomaly 0), flag(Z_n index
     * character vanishes off the identity for both grading types, computed for n <= 6), flag(faithful transitive S3-set of size n exists), flag(faithful S3-set of size n
     * exists), flag(free Z3 action on n copies), flag(n is the minimal faithful transitive triality orbit)].
     */
    public static RationalMatrix generationSelection(int nmax) {
        if(nmax<1||nmax>8) throw MathFailure.invalid("nmax in 1..8");
        DixonWeakColourLattice.Data d=DixonWeakColourLattice.data(3); List<int[]> cont=DixonWeakColourLattice.content(d);
        int doublets=d.pPlus.trace().numerator().intValueExact()/4; boolean vectorlike=true;
        for(int chi:new int[]{1,-1}) { int m3=0,m3b=0; for(int[] c:cont) if(c[3]==chi&&c[0]==3) { if(c[1]==1) m3+=c[4]*c[2]; else m3b+=c[4]*c[2]; } vectorlike&=m3==m3b; }
        // subgroups of S3 acting on {0,1,2}: enumerate subsets closed under composition
        List<int[]> s3=new ArrayList<>(); int[] p={0,1,2}; do s3.add(p.clone()); while(nextPerm(p));
        List<List<Integer>> subs=new ArrayList<>();
        for(int mask=1;mask<(1<<6);mask++) { List<Integer> h=new ArrayList<>(); for(int i=0;i<6;i++) if((mask>>i&1)!=0) h.add(i); if(!h.contains(indexOf(s3,new int[]{0,1,2}))) continue; boolean closed=true;
            for(int a:h) for(int b:h) closed&=h.contains(indexOf(s3,compose(s3.get(a),s3.get(b)))); if(closed) subs.add(h); }
        SortedSet<Integer> transitiveFaithful=new TreeSet<>(); List<Object[]> orbitTypes=new ArrayList<>();
        for(List<Integer> h:subs) { // core = intersection of conjugates; faithful iff core trivial; size = index
            Set<Integer> core=new HashSet<>(h); for(int[] gg:s3) { Set<Integer> conj=new HashSet<>(); for(int x:h) conj.add(indexOf(s3,compose(compose(gg,s3.get(x)),inverse(gg)))); core.retainAll(conj); }
            orbitTypes.add(new Object[]{6/h.size(),core}); if(core.size()==1) transitiveFaithful.add(6/h.size()); }
        int minSize=transitiveFaithful.isEmpty()?0:transitiveFaithful.first();
        List<Rational[]> rows=new ArrayList<>(); rows.add(new Rational[]{Rational.of(nmax),Rational.of(doublets),fl(vectorlike),Rational.of(subs.size()),Rational.of(transitiveFaithful.size()),Rational.of(minSize),Rational.ZERO,Rational.ZERO});
        for(int n=1;n<=nmax;n++) { boolean tf=false; for(int sz:transitiveFaithful) tf|=sz==n;
            Set<Integer> all=new HashSet<>(); for(int i=0;i<6;i++) all.add(i); boolean faithful=faithfulUnion(orbitTypes,n,all,0);
            boolean indexZero=true; if(n<=6) for(int type=0;type<2;type++) { RationalMatrix c=z3DiracIndex(n,type,Rational.ONE,4,5,3); for(int j=2;j<c.rows()-1;j++) indexZero&=c.get(j,3).signum()==0&&c.get(j,5).equals(Rational.ONE); }
            rows.add(new Rational[]{Rational.of(n),fl((n*doublets)%2==0),fl(vectorlike),fl(indexZero),fl(tf),fl(faithful),fl(n%3==0),fl(n==minSize)}); }
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** Exists a disjoint union of transitive S3-sets (orbit types) of total size n whose cores intersect to the identity only. */
    @SuppressWarnings("unchecked") static boolean faithfulUnion(List<Object[]> types,int n,Set<Integer> core,int from) {
        if(n==0) return core.size()==1; for(int t=from;t<types.size();t++) { int sz=(Integer)types.get(t)[0]; if(sz>n) continue; Set<Integer> c=new HashSet<>(core); c.retainAll((Set<Integer>)types.get(t)[1]); if(faithfulUnion(types,n-sz,c,t)) return true; }
        return false;
    }
    static int indexOf(List<int[]> l,int[] x) { for(int i=0;i<l.size();i++) if(Arrays.equals(l.get(i),x)) return i; return -1; }
    static int[] compose(int[] a,int[] b) { int[] r=new int[a.length]; for(int i=0;i<a.length;i++) r[i]=a[b[i]]; return r; }
    static int[] inverse(int[] a) { int[] r=new int[a.length]; for(int i=0;i<a.length;i++) r[a[i]]=i; return r; }
    static boolean nextPerm(int[] a) { int i=a.length-2; while(i>=0&&a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--) { t=a[l]; a[l]=a[r]; a[r]=t; } return true; }

    // ------------------------------------------------------------------ Session 58 (T1419): general equivariant chiral index certificate
    /**
     * For a grading Gamma (Gamma^2 = 1), an odd operator D ({Gamma, D} = 0; not necessarily self-adjoint) and group elements g_i commuting with Gamma and D,
     * computes D+ = D|V+ : V+ -> V- and the virtual character ker D+ - coker D+ at every g_i. Row 0: [dim V+, dim V-, dim ker D+, dim coker D+,
     * index D+, flag(index = dim V+ - dim V-), flag(all hypotheses), #group elements]; row i (i >= 1): [i, tr(g|ker D+) - tr(g|coker D+), Str(g) = tr(Gamma g),
     * flag(equal: finite McKean-Singer), tr(g|V+), tr(g|V-), 0, 0]. The equality is a theorem in finite dimension (exactness of
     * 0 -> ker -> V+ -> V- -> coker -> 0 as G-modules), so a finite index character is ALWAYS the supertrace of the supplied data and is independent of D:
     * no generation number can come from it unless the graded G-module itself is supplied.
     */
    public static RationalMatrix chiralIndexCertificate(RationalMatrix D,RationalMatrix G,List<RationalMatrix> group) {
        int n=D.rows(); if(D.columns()!=n||G.rows()!=n||G.columns()!=n) throw MathFailure.invalid("D and Gamma must be square of equal size");
        RationalMatrix I=RationalMatrix.identity(n); boolean hyp=G.multiply(G).equals(I)&&G.multiply(D).add(D.multiply(G)).isZero();
        for(RationalMatrix g:group) { if(g.rows()!=n||g.columns()!=n) throw MathFailure.invalid("Group elements must be n x n"); hyp&=g.multiply(G).equals(G.multiply(g))&&g.multiply(D).equals(D.multiply(g))&&g.determinant().signum()!=0; }
        if(!hyp) throw MathFailure.invalid("Hypotheses fail: need Gamma^2 = 1, {Gamma, D} = 0 and invertible g commuting with Gamma and D");
        RationalMatrix Pp=I.add(G).scale(Rational.of(1,2)), Pm=I.subtract(G).scale(Rational.of(1,2));
        RationalMatrix Vp=cols(Pp.columnSpace(),n), Vm=cols(Pm.columnSpace(),n);
        int dp=dimOf(Vp), dm=dimOf(Vm);
        // ker D+ = ker(D) cap V+ ; compute from D restricted to V+
        List<RationalVector> kp=new ArrayList<>(); if(Vp!=null) for(RationalVector c:D.multiply(Vp).nullspace()) kp.add(Vp.multiply(c));
        RationalMatrix K=cols(kp,n); RationalMatrix im=Vp==null?null:cols(D.multiply(Vp).columnSpace(),n);
        int dk=dimOf(K), di=dimOf(im), dc=dm-di; Rational[][] rows=new Rational[1+group.size()][8];
        rows[0]=new Rational[]{Rational.of(dp),Rational.of(dm),Rational.of(dk),Rational.of(dc),Rational.of(dk-dc),fl(dk-dc==dp-dm),Rational.ONE,Rational.of(group.size())};
        for(int t=0;t<group.size();t++) { RationalMatrix g=group.get(t); Rational tk=trace(g,K), ti=trace(g,im), tp=trace(g,Vp), tm=trace(g,Vm); Rational chi=tk.subtract(tm.subtract(ti)); Rational str=G.multiply(g).trace();
            rows[1+t]=new Rational[]{Rational.of(t+1),chi,str,fl(chi.equals(str)),tp,tm,Rational.ZERO,Rational.ZERO}; }
        return new RationalMatrix(rows);
    }
    static int dimOf(RationalMatrix b) { return b==null?0:b.columns(); }
    /** Columns from vectors; null for the zero space. */
    static RationalMatrix cols(List<RationalVector> vs,int n) { if(vs.isEmpty()) return null; Rational[][] a=new Rational[n][vs.size()]; for(int j=0;j<vs.size();j++) for(int i=0;i<n;i++) a[i][j]=vs.get(j).get(i); return new RationalMatrix(a); }
    /** Trace of g restricted to the g-invariant column span of b (null = zero space). */
    static Rational trace(RationalMatrix g,RationalMatrix b) { if(b==null) return Rational.ZERO; RationalMatrix bt=b.transpose(); RationalMatrix y=bt.multiply(b).inverse().multiply(bt).multiply(g).multiply(b); if(!b.multiply(y).equals(g.multiply(b))) throw MathFailure.undefined("Subspace is not invariant under the group element"); return y.trace(); }
}
