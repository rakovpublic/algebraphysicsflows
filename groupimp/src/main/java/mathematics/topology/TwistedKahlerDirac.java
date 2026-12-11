package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Global finite Kähler-Dirac operator D = delta_rho + delta_rho^* on all simplicial cochains of a finite ordered simplicial
 * complex with coefficients in the flat rational line bundle Q_rho of a Z/2 edge cocycle rho.
 *
 * <p><b>Assembly.</b> The complex is given by facets; all faces are generated once and shared, so incidence and orientation
 * (increasing vertex order) are global. The twisted coboundary is (delta c)(v0..vk) = rho(v0v1) c(v1..vk) +
 * sum_{i&gt;=1} (-1)^i c(v0..^vi..vk) (values of a cochain on a simplex live at its first vertex); delta^2 = 0 holds iff
 * rho is a cocycle, which is checked. The inner product is diagonal with supplied positive rational weights per simplex
 * (default 1); the weights are geometric input, not derived from CCDR. delta^* = W^-1 delta^T W, D = delta + delta^*,
 * and D^2 = delta delta^* + delta^* delta is checked to be block diagonal (the twisted Hodge Laplacian).</p>
 *
 * <p><b>Proved finite facts used as checks.</b> ker D = ker Delta = harmonic cochains, so dim ker D = sum_k b_k^rho
 * (twisted Betti numbers over Q), and the even-to-odd index equals the Euler characteristic. Barycentric refinement uses the
 * order-preserving last-vertex map lambda: sd K -&gt; K and the pulled-back cocycle lambda^*rho; the pullback of cochains
 * commutes with the twisted coboundaries (checked) and induces the twisted cohomology isomorphism (checked via ranks).
 * Spin structures are NOT constructed here: on a surface they form a torsor over H^1(K;Z/2), and rho is only the
 * difference class acting on that torsor; see {@link #quadraticRefinementArfCounts}.</p>
 */
public final class TwistedKahlerDirac implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_SIMPLICES=1200;
    private final List<List<int[]>> simplices=new ArrayList<>(); // by dimension
    private final List<Map<List<Integer>,Integer>> index=new ArrayList<>();
    private final Map<List<Integer>,Integer> rho; // edge -> +-1
    private final List<Rational[]> weights;
    private final int top;
    private final int[][] facets;

    public TwistedKahlerDirac(int[][] facets,Map<List<Integer>,Integer> edgeSigns,List<Rational[]> weights) {
        if(facets.length==0) throw MathFailure.invalid("At least one facet is required");
        this.facets=new int[facets.length][]; for(int i=0;i<facets.length;i++) this.facets[i]=facets[i].clone();
        Set<List<Integer>> all=new HashSet<>(); int t=0;
        for(int[] f:facets) { int[] s=f.clone(); Arrays.sort(s); for(int i=1;i<s.length;i++) if(s[i]==s[i-1]) throw MathFailure.invalid("Facet with repeated vertex"); t=Math.max(t,s.length-1); faces(s,all); }
        top=t; for(int k=0;k<=top;k++) { simplices.add(new ArrayList<>()); index.add(new HashMap<>()); }
        List<List<Integer>> sorted=new ArrayList<>(all); sorted.sort((a,b)->{ if(a.size()!=b.size()) return a.size()-b.size(); for(int i=0;i<a.size();i++) if(!a.get(i).equals(b.get(i))) return a.get(i)-b.get(i); return 0; });
        int total=0; for(List<Integer> s:sorted) { int k=s.size()-1; index.get(k).put(s,simplices.get(k).size()); int[] a=new int[s.size()]; for(int i=0;i<a.length;i++) a[i]=s.get(i); simplices.get(k).add(a); total++; }
        if(total>MAX_SIMPLICES) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Complex has more than "+MAX_SIMPLICES+" simplices");
        rho=new HashMap<>(); if(top>=1) for(int[] e:simplices.get(1)) { List<Integer> key=Arrays.asList(e[0],e[1]); Integer v=edgeSigns==null?null:edgeSigns.get(key); if(v==null) v=1; if(v!=1&&v!=-1) throw MathFailure.invalid("Edge signs must be +1 or -1"); rho.put(key,v); }
        if(edgeSigns!=null) for(List<Integer> k:edgeSigns.keySet()) if(!rho.containsKey(k)) throw MathFailure.invalid("Edge sign given for a non-edge "+k+" (edges are increasing vertex pairs)");
        if(top>=2) for(int[] f:simplices.get(2)) if(rho.get(Arrays.asList(f[0],f[1]))*rho.get(Arrays.asList(f[1],f[2]))!=rho.get(Arrays.asList(f[0],f[2]))) throw MathFailure.undefined("Edge signs are not a Z/2 cocycle on triangle "+Arrays.toString(f)+"; the twisted coboundary would not square to zero");
        this.weights=new ArrayList<>();
        for(int k=0;k<=top;k++) { Rational[] w=new Rational[simplices.get(k).size()]; Arrays.fill(w,Rational.ONE);
            if(weights!=null&&k<weights.size()&&weights.get(k)!=null) { if(weights.get(k).length!=w.length) throw MathFailure.invalid("Weight count mismatch in degree "+k); for(int i=0;i<w.length;i++) { if(weights.get(k)[i].signum()<=0) throw MathFailure.invalid("Weights must be positive"); w[i]=weights.get(k)[i]; } }
            this.weights.add(w); }
    }
    private static void faces(int[] s,Set<List<Integer>> out) { int m=s.length; for(int mask=1;mask<(1<<m);mask++) { List<Integer> f=new ArrayList<>(); for(int i=0;i<m;i++) if((mask>>i&1)==1) f.add(s[i]); out.add(f); } }
    public int topDimension() { return top; }
    public int[][] facets() { int[][] r=new int[facets.length][]; for(int i=0;i<r.length;i++) r[i]=facets[i].clone(); return r; }
    /** The same complex and weights with new edge signs. */
    public TwistedKahlerDirac withEdgeSigns(Map<List<Integer>,Integer> signs) { return new TwistedKahlerDirac(facets,signs,weights); }
    /** Twist by the i-th representative of the computed F2 basis of H^1(K;Z/2). */
    public TwistedKahlerDirac twistedByH1Basis(int i) { List<Map<List<Integer>,Integer>> b=z2CohomologyBasis(); if(i<0||i>=b.size()) throw MathFailure.undefined("H^1(K;Z/2) has dimension "+b.size()); return withEdgeSigns(b.get(i)); }
    public int count(int k) { return k<0||k>top?0:simplices.get(k).size(); }
    public List<int[]> simplices(int k) { return Collections.unmodifiableList(simplices.get(k)); }
    public int edgeSign(int a,int b) { return rho.get(a<b?Arrays.asList(a,b):Arrays.asList(b,a)); }
    public boolean twisted() { for(int v:rho.values()) if(v!=1) return true; return false; }
    /** Twisted coboundary C^k -&gt; C^{k+1}. */
    public RationalMatrix coboundary(int k) {
        int r=count(k+1),c=count(k); if(r==0||c==0) throw MathFailure.undefined("Coboundary between empty cochain spaces");
        Rational[][] m=new Rational[r][c]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int j=0;j<r;j++) { int[] s=simplices.get(k+1).get(j); for(int i=0;i<s.length;i++) { List<Integer> f=new ArrayList<>(); for(int t=0;t<s.length;t++) if(t!=i) f.add(s[t]); int col=index.get(k).get(f); int sign=(i%2==0)?1:-1; if(i==0) sign*=rho.get(Arrays.asList(s[0],s[1])); m[j][col]=m[j][col].add(Rational.of(sign)); } }
        return new RationalMatrix(m);
    }
    public boolean coboundarySquaresToZero() { for(int k=0;k+2<=top;k++) if(!coboundary(k+1).multiply(coboundary(k)).isZero()) return false; return true; }
    /** Twisted Betti numbers over Q. */
    public int[] bettiNumbers() { int[] b=new int[top+1]; for(int k=0;k<=top;k++) { int rk=k<top?coboundary(k).rank():0,rprev=k>0?coboundary(k-1).rank():0; b[k]=count(k)-rk-rprev; } return b; }
    public int eulerCharacteristic() { int x=0; for(int k=0;k<=top;k++) x+=(k%2==0?1:-1)*count(k); return x; }
    private int offset(int k) { int o=0; for(int i=0;i<k;i++) o+=count(i); return o; }
    public int totalDimension() { return offset(top+1); }
    /** The global Kähler-Dirac matrix on the direct sum of all cochain spaces. */
    public RationalMatrix dirac() {
        int N=totalDimension(); Rational[][] d=new Rational[N][N]; for(Rational[] r:d) Arrays.fill(r,Rational.ZERO);
        for(int k=0;k<top;k++) { RationalMatrix b=coboundary(k); int ok=offset(k),ok1=offset(k+1); Rational[] wk=weights.get(k),wk1=weights.get(k+1);
            for(int i=0;i<b.rows();i++) for(int j=0;j<b.columns();j++) { Rational v=b.get(i,j); if(v.signum()==0) continue; d[ok1+i][ok+j]=d[ok1+i][ok+j].add(v); d[ok+j][ok1+i]=d[ok+j][ok1+i].add(v.multiply(wk1[i]).divide(wk[j])); } }
        return new RationalMatrix(d);
    }
    /** D is self-adjoint for the weighted inner product: W D = (W D)^T. */
    public boolean selfAdjoint() { RationalMatrix d=dirac(); int N=d.rows(); Rational[][] w=new Rational[N][N]; for(Rational[] r:w) Arrays.fill(r,Rational.ZERO); int t=0; for(int k=0;k<=top;k++) for(Rational x:weights.get(k)) { w[t][t]=x; t++; } RationalMatrix wd=new RationalMatrix(w).multiply(d); return wd.equals(wd.transpose()); }
    /** D^2 preserves form degree (no off-diagonal degree blocks). */
    public boolean squareIsLaplacian() { RationalMatrix d2=dirac().multiply(dirac()); for(int k=0;k<=top;k++) for(int l=0;l<=top;l++) { if(k==l) continue; for(int i=0;i<count(k);i++) for(int j=0;j<count(l);j++) if(d2.get(offset(k)+i,offset(l)+j).signum()!=0) return false; } return true; }
    public int kernelDimension() { return dirac().nullspace().size(); }
    /** Index of D from even to odd cochains, computed as sum_k (-1)^k b_k^rho (valid because ker D = harmonic cochains, graded by degree). */
    public int index() { int[] b=bettiNumbers(); int x=0; for(int k=0;k<=top;k++) x+=(k%2==0?1:-1)*b[k]; return x; }

    /** Representatives (as edge-sign maps) of a basis of H^1(K;Z/2), by exact F2 elimination. */
    public List<Map<List<Integer>,Integer>> z2CohomologyBasis() {
        if(top<1) return Collections.emptyList(); int E=count(1),V=count(0);
        List<BitSet> cocycleEqs=new ArrayList<>(); if(top>=2) for(int[] f:simplices.get(2)) { BitSet b=new BitSet(E); b.flip(index.get(1).get(Arrays.asList(f[0],f[1]))); b.flip(index.get(1).get(Arrays.asList(f[1],f[2]))); b.flip(index.get(1).get(Arrays.asList(f[0],f[2]))); cocycleEqs.add(b); }
        List<BitSet> cocycles=f2Nullspace(cocycleEqs,E);
        List<BitSet> coboundaries=new ArrayList<>(); for(int v=0;v<V;v++) { BitSet b=new BitSet(E); int vertex=simplices.get(0).get(v)[0]; for(int e=0;e<E;e++) { int[] ed=simplices.get(1).get(e); if(ed[0]==vertex||ed[1]==vertex) b.set(e); } coboundaries.add(b); }
        List<BitSet> span=new ArrayList<>(); for(BitSet b:coboundaries) f2Insert(span,b);
        List<Map<List<Integer>,Integer>> out=new ArrayList<>();
        for(BitSet z:cocycles) if(f2Insert(span,z)) { Map<List<Integer>,Integer> m=new HashMap<>(); for(int e=0;e<E;e++) { int[] ed=simplices.get(1).get(e); m.put(Arrays.asList(ed[0],ed[1]),z.get(e)?-1:1); } out.add(m); }
        return out;
    }
    private static boolean f2Insert(List<BitSet> echelon,BitSet v) { BitSet r=(BitSet)v.clone(); for(BitSet b:echelon) { int p=b.nextSetBit(0); if(r.get(p)) r.xor(b); } if(r.isEmpty()) return false; int p=r.nextSetBit(0); for(BitSet b:echelon) if(b.get(p)) b.xor(r); echelon.add(r); return true; }
    private static List<BitSet> f2Nullspace(List<BitSet> rows,int n) {
        List<BitSet> ech=new ArrayList<>(); for(BitSet r:rows) f2Insert(ech,r);
        Map<Integer,BitSet> piv=new HashMap<>(); for(BitSet b:ech) piv.put(b.nextSetBit(0),b);
        List<BitSet> out=new ArrayList<>(); for(int free=0;free<n;free++) { if(piv.containsKey(free)) continue; BitSet x=new BitSet(n); x.set(free); for(Map.Entry<Integer,BitSet> e:piv.entrySet()) if(e.getValue().get(free)) x.set(e.getKey()); out.add(x); }
        return out;
    }

    // ------------------------------------------------------------------ barycentric refinement
    /** Barycentric subdivision with vertices numbered by the sorted faces of K, the pulled-back cocycle lambda^*rho and unit weights. */
    public TwistedKahlerDirac barycentric() {
        List<int[]> faces=new ArrayList<>(); for(int k=0;k<=top;k++) faces.addAll(simplices.get(k));
        Map<List<Integer>,Integer> id=new HashMap<>(); for(int i=0;i<faces.size();i++) id.put(toList(faces.get(i)),i);
        List<int[]> facets=new ArrayList<>(); for(int[] f:faces) if(isFacet(f)) chains(f,new ArrayList<>(),facets,id);
        // vertices of sd are face ids; order them so that the last-vertex map is order preserving: sort by (last vertex, dimension, id)
        int[] last=new int[faces.size()]; for(int i=0;i<faces.size();i++) { int[] f=faces.get(i); last[i]=f[f.length-1]; }
        Integer[] order=new Integer[faces.size()]; for(int i=0;i<order.length;i++) order[i]=i; Arrays.sort(order,(a,b)->last[a]!=last[b]?last[a]-last[b]:faces.get(a).length!=faces.get(b).length?faces.get(a).length-faces.get(b).length:a-b);
        int[] rank=new int[faces.size()]; for(int i=0;i<order.length;i++) rank[order[i]]=i;
        int[][] sdFacets=new int[facets.size()][]; for(int i=0;i<facets.size();i++) { int[] c=facets.get(i); int[] r=new int[c.length]; for(int j=0;j<c.length;j++) r[j]=rank[c[j]]; Arrays.sort(r); sdFacets[i]=r; }
        int[] lambda=new int[faces.size()]; for(int i=0;i<faces.size();i++) lambda[rank[i]]=last[i];
        Map<List<Integer>,Integer> signs=new HashMap<>();
        for(int[] f:sdFacets) for(int a=0;a<f.length;a++) for(int b=a+1;b<f.length;b++) { int u=lambda[f[a]],v=lambda[f[b]]; signs.put(Arrays.asList(f[a],f[b]),u==v?1:edgeSign(u,v)); }
        TwistedKahlerDirac sd=new TwistedKahlerDirac(sdFacets,signs,null); sd.lastVertex=lambda; return sd;
    }
    private int[] lastVertex; // for a refinement: vertex -> vertex of the parent
    private boolean isFacet(int[] f) { if(f.length-1==top) return true; for(int[] g:simplices.get(f.length)) if(contains(g,f)) return false; return true; }
    private static boolean contains(int[] big,int[] small) { int j=0; for(int x:big) if(j<small.length&&x==small[j]) j++; return j==small.length; }
    private void chains(int[] f,List<Integer> chain,List<int[]> out,Map<List<Integer>,Integer> id) {
        List<Integer> c=new ArrayList<>(chain); c.add(id.get(toList(f)));
        if(f.length==1) { int[] r=new int[c.size()]; for(int i=0;i<r.length;i++) r[i]=c.get(i); out.add(r); return; }
        for(int i=0;i<f.length;i++) { int[] g=new int[f.length-1]; for(int t=0,u=0;t<f.length;t++) if(t!=i) g[u++]=f[t]; chains(g,c,out,id); }
    }
    private static List<Integer> toList(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
    /** Matrix of the last-vertex pullback C^k(K;rho) -&gt; C^k(sd K;lambda^*rho); requires sd = this.barycentric(). */
    public RationalMatrix pullbackMatrix(TwistedKahlerDirac sd,int k) {
        if(sd.lastVertex==null) throw MathFailure.undefined("Pullback requires a refinement produced by barycentric()");
        Rational[][] m=new Rational[sd.count(k)][count(k)]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<sd.count(k);i++) { int[] s=sd.simplices.get(k).get(i); int[] img=new int[s.length]; for(int t=0;t<s.length;t++) img[t]=sd.lastVertex[s[t]]; boolean deg=false; for(int t=1;t<img.length;t++) { if(img[t]==img[t-1]) deg=true; if(img[t]<img[t-1]) throw new IllegalStateException("Last-vertex map not order preserving"); } if(deg) continue; Integer j=index.get(k).get(toList(img)); if(j==null) throw new IllegalStateException("Image is not a simplex"); m[i][j]=Rational.ONE; }
        return new RationalMatrix(m);
    }
    /** Exact chain-map check delta_sd P_k = P_{k+1} delta_K for all degrees. */
    public boolean pullbackCommutes(TwistedKahlerDirac sd) { for(int k=0;k<top;k++) if(!sd.coboundary(k).multiply(pullbackMatrix(sd,k)).equals(pullbackMatrix(sd,k+1).multiply(coboundary(k)))) return false; return true; }
    /** The pullback induces an isomorphism on twisted cohomology: rank of P_k on cocycles modulo coboundaries equals b_k (checked by ranks). */
    public boolean pullbackIsCohomologyIsomorphism(TwistedKahlerDirac sd) {
        int[] b=bettiNumbers(),bs=sd.bettiNumbers(); if(!Arrays.equals(b,bs)) return false;
        for(int k=0;k<=top;k++) { if(b[k]==0) continue;
            RationalMatrix z=k<top?coboundary(k):null; List<RationalVector> cocycles=z==null?identityColumns(count(k)):z.nullspace();
            // image of cocycles in sd cohomology: rank([P Z | B_sd]) - rank(B_sd) must equal b_k
            RationalMatrix P=pullbackMatrix(sd,k); List<RationalVector> cols=new ArrayList<>(); for(RationalVector v:cocycles) cols.add(P.multiply(v));
            if(k>0) { RationalMatrix bsd=sd.coboundary(k-1); for(int j=0;j<bsd.columns();j++) cols.add(bsd.column(j)); }
            int rankAll=rankOf(cols,sd.count(k)),rankB=k>0?sd.coboundary(k-1).rank():0; if(rankAll-rankB!=b[k]) return false; }
        return true;
    }
    private static List<RationalVector> identityColumns(int n) { List<RationalVector> l=new ArrayList<>(); RationalMatrix id=RationalMatrix.identity(n); for(int j=0;j<n;j++) l.add(id.column(j)); return l; }
    private static int rankOf(List<RationalVector> cols,int rows) { if(cols.isEmpty()) return 0; Rational[][] m=new Rational[rows][cols.size()]; for(int j=0;j<cols.size();j++) for(int i=0;i<rows;i++) m[i][j]=cols.get(j).get(i); return new RationalMatrix(m).rank(); }

    // ------------------------------------------------------------------ Z/2 algebra of spin structures on surfaces
    /**
     * Counts of quadratic refinements q of a nondegenerate symplectic form on F2^{2g} (q(x+y)=q(x)+q(y)+x.y) by Arf invariant,
     * by exhaustive enumeration over all 2^{2g} refinements (g&lt;=4). By Johnson's theorem these are the spin structures of a
     * closed oriented genus-g surface; that identification is a cited theorem, not computed from a triangulation here.
     */
    public static int[] quadraticRefinementArfCounts(int g) {
        if(g<1||g>4) throw MathFailure.invalid("Genus 1..4");
        int n=2*g,N=1<<n; int[] counts=new int[2];
        for(int vals=0;vals<N;vals++) { // values of q on the standard basis a1,b1,...
            int zeros=0; for(int x=0;x<N;x++) { if(q(x,vals,g)==0) zeros++; }
            counts[zeros>N/2?0:1]++; }
        return counts;
    }
    private static int dot(int x,int y,int g) { int s=0; for(int i=0;i<g;i++) { int a1=x>>(2*i)&1,b1=x>>(2*i+1)&1,a2=y>>(2*i)&1,b2=y>>(2*i+1)&1; s^=(a1&b2)^(b1&a2); } return s; }
    private static int q(int x,int vals,int g) { int r=0,acc=0; for(int i=0;i<2*g;i++) if((x>>i&1)==1) { int e=1<<i; r^=(vals>>i&1)^dot(acc,e,g); acc^=e; } return r; }

    // ------------------------------------------------------------------ standard examples
    public static int[][] circle() { return new int[][]{{0,1},{1,2},{0,2}}; }
    /** 3x3 periodic grid torus: 9 vertices, 27 edges, 18 triangles. */
    public static int[][] torus() { List<int[]> t=new ArrayList<>(); for(int i=0;i<3;i++) for(int j=0;j<3;j++) { int a=3*i+j,b=3*i+(j+1)%3,c=3*((i+1)%3)+j,d=3*((i+1)%3)+(j+1)%3; t.add(new int[]{a,b,d}); t.add(new int[]{a,c,d}); } return t.toArray(new int[0][]); }
    /** Six-vertex real projective plane (10 triangles). */
    public static int[][] projectivePlane() { return new int[][]{{0,1,2},{0,2,3},{0,3,4},{0,4,5},{0,1,5},{1,2,4},{2,3,5},{1,3,4},{1,3,5},{2,4,5}}; }
}
