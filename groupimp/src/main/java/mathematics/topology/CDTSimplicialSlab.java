package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 44 (T1009, T1011, T1012; original Tasks 40, 42, 43). Explicit causal (CDT) triangulations built from a spatial triangulation K by
 * the staircase prism rule, their exact simplicial homology, the finite Kahler-Dirac (d + d*) index and the fold-defect (Hopf) obstruction.
 *
 * <p>Construction. Spatial slice K: the boundary of the (d+1)-simplex (a triangulated S^d) or, for d = 1, a polygon. For L time slices
 * with vertices (v, t), every top simplex (v_0 < ... < v_d) of K and every layer t -> t+1 contributes the d+1 simplices
 * [(v_0,t) ... (v_i,t), (v_i,t+1) ... (v_d,t+1)], i = 0..d: a causal (d+1)-simplex of type (i+1, d+1-i) (vertices on the lower / upper slice).
 * Because the vertex order is global the prisms glue to a simplicial complex triangulating K x [0, L-1]; with periodic time (L >= 3) the
 * layer L-1 -> 0 closes it to K x S^1. Nothing about the topology is supplied: Betti numbers are computed from exact boundary ranks.</p>
 *
 * <p>Kahler-Dirac operator. On C = (+)_k C_k with any positive diagonal inner product W, D_W = del + del*_W is self-adjoint and odd for the
 * degree parity; ker D_W = (+)_k ker Delta_k ~ (+)_k H_k, so ind(D_W^+) = sum_k (-1)^k b_k = chi, for every W (finite Hodge theorem). This is
 * a FINITE index of a combinatorial operator, not the continuum spin-1/2 index: it is the Dirac-Kahler (spin-h, "staggered") carrier only.</p>
 */
public final class CDTSimplicialSlab {
    private final int d; private final List<int[]> top=new ArrayList<>(); private final List<List<int[]>> faces=new ArrayList<>(); private final List<Map<String,Integer>> index=new ArrayList<>();
    private final int[] timeOf; private final int vertices;

    private CDTSimplicialSlab(int dim,int nVertices,int[] timeOf,List<int[]> tops) {
        d=dim; vertices=nVertices; this.timeOf=timeOf; for(int[] s:tops) { int[] c=s.clone(); Arrays.sort(c); top.add(c); }
        for(int k=0;k<=d;k++) { faces.add(new ArrayList<>()); index.add(new HashMap<>()); }
        for(int[] s:top) addFaces(s);
    }
    private void addFaces(int[] s) { int m=s.length; for(int mask=1;mask<(1<<m);mask++) { int k=Integer.bitCount(mask)-1; int[] f=new int[k+1]; int p=0; for(int i=0;i<m;i++) if((mask>>i&1)!=0) f[p++]=s[i]; String key=Arrays.toString(f); if(!index.get(k).containsKey(key)) { index.get(k).put(key,faces.get(k).size()); faces.get(k).add(f); } } }

    /** Boundary of the standard (n+1)-simplex on vertices 0..n+1: top simplices are its n-faces (a triangulated S^n). */
    public static List<int[]> sphere(int n) { List<int[]> out=new ArrayList<>(); for(int skip=0;skip<=n+1;skip++) { int[] f=new int[n+1]; int p=0; for(int v=0;v<=n+1;v++) if(v!=skip) f[p++]=v; out.add(f); } return out; }
    /** Polygon with m >= 3 vertices (S^1). */
    public static List<int[]> polygon(int m) { if(m<3) throw MathFailure.invalid("Polygon needs >= 3 vertices"); List<int[]> out=new ArrayList<>(); for(int i=0;i<m;i++) out.add(new int[]{Math.min(i,(i+1)%m),Math.max(i,(i+1)%m)}); return out; }
    /** The CDT complex K x [0, L-1] (periodic = false) or K x S^1 (periodic = true, L >= 3) by the staircase rule. */
    public static CDTSimplicialSlab cdt(List<int[]> spatial,int spatialDim,int nSpatialVertices,int slices,boolean periodic) {
        if(slices<1||(periodic&&slices<3)) throw MathFailure.invalid("slices >= 1 (>= 3 when periodic)");
        if(slices==1) { int[] t=new int[nSpatialVertices]; return new CDTSimplicialSlab(spatialDim,nSpatialVertices,t,spatial); }
        int V=nSpatialVertices*slices; int[] t=new int[V]; for(int v=0;v<V;v++) t[v]=v/nSpatialVertices;
        List<int[]> tops=new ArrayList<>(); int layers=periodic?slices:slices-1;
        for(int l=0;l<layers;l++) { int lo=l,hi=(l+1)%slices; for(int[] s:spatial) { int[] c=s.clone(); Arrays.sort(c);
            for(int i=0;i<=spatialDim;i++) { int[] simp=new int[spatialDim+2]; int p=0; for(int a=0;a<=i;a++) simp[p++]=c[a]+lo*nSpatialVertices; for(int a=i;a<=spatialDim;a++) simp[p++]=c[a]+hi*nSpatialVertices; tops.add(simp); } } }
        // with periodic time the global vertex order differs on the closing layer; the staircase there uses the order (lower slice first) of
        // labels, so it is re-sorted per simplex and consistency is checked by the face census below
        return new CDTSimplicialSlab(spatialDim+1,V,t,tops);
    }
    public int dimension() { return d; }
    public int count(int k) { return faces.get(k).size(); }
    /** Exact boundary matrix del_k : C_k -> C_{k-1} with the alternating-sign orientation induced by the vertex order. */
    public RationalMatrix boundary(int k) {
        if(k<1||k>d) throw MathFailure.invalid("Boundary degree 1..d");
        Rational[][] b=new Rational[count(k-1)][count(k)]; for(Rational[] r:b) Arrays.fill(r,Rational.ZERO);
        for(int j=0;j<count(k);j++) { int[] s=faces.get(k).get(j); for(int i=0;i<s.length;i++) { int[] f=new int[s.length-1]; int p=0; for(int a=0;a<s.length;a++) if(a!=i) f[p++]=s[a]; b[index.get(k-1).get(Arrays.toString(f))][j]=Rational.of(i%2==0?1:-1); } }
        return new RationalMatrix(b);
    }
    public int[] betti() { int[] rk=new int[d+2]; for(int k=1;k<=d;k++) rk[k]=boundary(k).rank(); int[] b=new int[d+1]; for(int k=0;k<=d;k++) b[k]=count(k)-rk[k]-rk[k+1]; return b; }
    /** Causal type census of top simplices: entry i = number of top simplices with i+1 vertices on their earlier slice (time labels from the construction). */
    public int[] causalTypes() { int[] c=new int[d+1]; for(int[] s:top) { int mn=Integer.MAX_VALUE; for(int v:s) mn=Math.min(mn,timeOf[v]); int lowCount=0; boolean wrap=false; int mx=Integer.MIN_VALUE; for(int v:s) mx=Math.max(mx,timeOf[v]);
        if(mx-mn>1) { wrap=true; } int low=wrap?mx:mn; for(int v:s) if(timeOf[v]==low) lowCount++; if(lowCount>=1&&lowCount<=d) c[lowCount-1]++; else c[d]++; } return c; }
    /** Pseudomanifold test: every codimension-one face lies in at most two top simplices (exactly two when closed). */
    public int[] codimOneCensus() { Map<String,Integer> m=new HashMap<>(); for(int[] s:top) for(int i=0;i<s.length;i++) { int[] f=new int[s.length-1]; int p=0; for(int a=0;a<s.length;a++) if(a!=i) f[p++]=s[a]; m.merge(Arrays.toString(f),1,Integer::sum); }
        int one=0,two=0,more=0; for(int v:m.values()) { if(v==1) one++; else if(v==2) two++; else more++; } return new int[]{one,two,more}; }

    /** Kernel dimensions of the Kahler-Dirac operator on even / odd cochains for the diagonal weight w(sigma) = 1 + k * weightScale (k = degree). */
    public int[] kahlerDiracKernel(Rational weightScale) {
        int total=0; int[] off=new int[d+2]; for(int k=0;k<=d;k++) { off[k]=total; total+=count(k); } off[d+1]=total;
        Rational[][] dm=new Rational[total][total]; for(Rational[] r:dm) Arrays.fill(r,Rational.ZERO);
        for(int k=1;k<=d;k++) { RationalMatrix b=boundary(k); Rational wk=Rational.ONE.add(weightScale.multiply(Rational.of(k))),wk1=Rational.ONE.add(weightScale.multiply(Rational.of(k-1)));
            for(int i=0;i<b.rows();i++) for(int j=0;j<b.columns();j++) if(b.get(i,j).signum()!=0) { dm[off[k-1]+i][off[k]+j]=b.get(i,j); dm[off[k]+j][off[k-1]+i]=b.get(i,j).multiply(wk1).divide(wk); } }
        RationalMatrix D=new RationalMatrix(dm);
        // even / odd blocks: D maps even <-> odd; ker D = ker(D|even) (+) ker(D|odd)
        List<Integer> ev=new ArrayList<>(),od=new ArrayList<>(); for(int k=0;k<=d;k++) for(int i=0;i<count(k);i++) (k%2==0?ev:od).add(off[k]+i);
        return new int[]{ev.size()-columnRank(D,ev),od.size()-columnRank(D,od)};
    }
    static int columnRank(RationalMatrix m,List<Integer> cols) { if(cols.isEmpty()) return 0; Rational[][] a=new Rational[m.rows()][cols.size()]; for(int i=0;i<m.rows();i++) for(int j=0;j<cols.size();j++) a[i][j]=m.get(i,cols.get(j)); return new RationalMatrix(a).rank(); }

    /**
     * Certificate. Input [d, kind, slices]: kind 0 = spatial S^d (boundary of a (d+1)-simplex) as a single slice; kind 1 = CDT slab S^d x [0, L-1];
     * kind 2 = CDT K x S^1 (periodic, L >= 3); kind 3 = polygon S^1 with m = slices vertices (d must be 1) single slice; kind 4 = CDT polygon slab
     * (m = 4 vertices) x [0, L-1]. Rows (8 columns):
     * 0: [dim, #vertices, #edges, #top simplices, #codim-1 faces in 1 top, in 2 tops, in > 2 tops, flag(pseudomanifold)];
     * 1: [b_0 .. b_d (padded)] ; 2: [chi, ker D+ (even), ker D- (odd), index, flag(index = chi), index with a second weight, flag(weight independent), 0];
     * 3: [causal type census of top simplices (i+1 lower vertices), padded];
     * 4: [fold data for the spatial slice: chi(slice), flag(global nonvanishing fold field allowed: chi = 0), total defect index (= chi),
     *     minimal number of isolated fold defects (0 if chi = 0 else 1), flag(time foliation gives a global time fold), b_d of the slice (orientable closed iff 1), 0, 0].
     */
    public static RationalMatrix certificate(int dim,int kind,int slices) {
        if(dim<1||dim>3) throw MathFailure.invalid("Spatial dimension 1..3");
        List<int[]> spatial; int nv;
        if(kind==3||kind==4) { if(dim!=1) throw MathFailure.invalid("Polygon kinds need d = 1"); int m=kind==3?slices:4; spatial=polygon(m); nv=m; } else { spatial=sphere(dim); nv=dim+2; }
        CDTSimplicialSlab c; CDTSimplicialSlab slice=new CDTSimplicialSlab(dim,nv,new int[nv],spatial);
        switch(kind) { case 0: case 3: c=slice; break; case 1: case 4: c=cdt(spatial,dim,nv,slices,false); break; case 2: c=cdt(spatial,dim,nv,slices,true); break; default: throw MathFailure.invalid("kind 0..4"); }
        int[] b=c.betti(); int chi=0; for(int k=0;k<b.length;k++) chi+=(k%2==0?1:-1)*b[k];
        int[] ker=c.kahlerDiracKernel(Rational.ZERO),ker2=c.kahlerDiracKernel(Rational.of(1,3)); int ind=ker[0]-ker[1],ind2=ker2[0]-ker2[1];
        int[] cod=c.codimOneCensus(); int[] types=c.causalTypes();
        int[] bs=slice.betti(); int chiS=0; for(int k=0;k<bs.length;k++) chiS+=(k%2==0?1:-1)*bs[k];
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{Rational.of(c.d),Rational.of(c.count(0)),Rational.of(c.count(1)),Rational.of(c.top.size()),Rational.of(cod[0]),Rational.of(cod[1]),Rational.of(cod[2]),Rational.of(cod[2]==0?1:0)});
        Rational[] r1=pad(new Rational[0]); for(int k=0;k<b.length&&k<8;k++) r1[k]=Rational.of(b[k]); rows.add(r1);
        rows.add(new Rational[]{Rational.of(chi),Rational.of(ker[0]),Rational.of(ker[1]),Rational.of(ind),Rational.of(ind==chi?1:0),Rational.of(ind2),Rational.of(ind2==ind?1:0),Rational.ZERO});
        Rational[] r3=pad(new Rational[0]); for(int k=0;k<types.length&&k<8;k++) r3[k]=Rational.of(types[k]); rows.add(r3);
        rows.add(new Rational[]{Rational.of(chiS),Rational.of(chiS==0?1:0),Rational.of(chiS),Rational.of(chiS==0?0:1),Rational.of(kind==1||kind==2||kind==4?1:0),Rational.of(bs[bs.length-1]),Rational.ZERO,Rational.ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    static Rational[] pad(Rational[] a) { Rational[] r=new Rational[8]; Arrays.fill(r,Rational.ZERO); System.arraycopy(a,0,r,0,Math.min(8,a.length)); return r; }

    /**
     * T1011 (Task 42, 2D scope). Spin transport around the interior vertices of an equilateral Euclideanised 2D triangulation: the Levi-Civita
     * holonomy around a vertex of valence k is the rotation by the deficit (6 - k) pi / 3, an element of the cyclic group generated by pi/3; its
     * spin lift is exp(i (6-k) pi / 6) in Spin(2) = U(1), an element of Z_12. Input: the polygon size m (spatial S^1) and slices L >= 3; the
     * surface is the CDT torus S^1 x S^1 (periodic). Row: [#vertices, sum of deficits in units of pi/3 (Gauss-Bonnet: 6 chi), chi,
     * flag(sum = 6 chi), product of spin lifts as an exponent mod 12, flag(product trivial = spin structure compatible with the flat torus),
     * #vertices with valence != 6 (curvature defects), max |deficit| in units of pi/3].
     */
    public static RationalMatrix spinTransport2D(int m,int slices) {
        CDTSimplicialSlab c=cdt(polygon(m),1,m,slices,true);
        int V=c.count(0); int[] valence=new int[V]; for(int[] t:c.faces.get(2)) for(int v:t) valence[v]++;
        int sum=0,lift=0,defects=0,maxDef=0; for(int v=0;v<V;v++) { int def=6-valence[v]; sum+=def; lift=((lift+def)%12+12)%12; if(def!=0) defects++; maxDef=Math.max(maxDef,Math.abs(def)); }
        int[] b=c.betti(); int chi=b[0]-b[1]+b[2];
        return new RationalMatrix(new Rational[][]{{Rational.of(V),Rational.of(sum),Rational.of(chi),Rational.of(sum==6*chi?1:0),Rational.of(lift),Rational.of(lift==0?1:0),Rational.of(defects),Rational.of(maxDef)}});
    }
}
