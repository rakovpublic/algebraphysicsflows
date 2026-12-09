package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Exact Voronoi (Wigner-Seitz) cell of a 3D lattice with rational metric M, in fractional coordinates of that lattice.
 * For the reciprocal lattice (M = G^-1, cycles convention) this is the first Brillouin zone. Facets come from Voronoi-relevant vectors,
 * determined exactly by Voronoi's criterion: v is relevant iff +-v are the only shortest vectors of the coset v + 2L.
 * Cell = { k : v^T M k <= v^T M v / 2 for all relevant v }; vertices are exact rational solutions of 3x3 systems.
 */
public final class VoronoiCell implements Serializable {
    private static final long serialVersionUID=1L;
    private final Lattice lattice; private final List<Rational[]> relevant; private final List<Rational[]> vertices; private final List<List<Integer>> faces;
    public VoronoiCell(Lattice lattice) {
        if(lattice==null) throw MathFailure.invalid("null lattice"); this.lattice=lattice; Rational[][] m=lattice.g();
        Rational[][] u=Lattice.reductionMatrix(m),gr=Cx.mul(Cx.mul(Cx.t(u),m),u);
        Rational bound=Rational.ZERO; List<Rational[]> cosets=new ArrayList<>();
        for(int a=0;a<2;a++) for(int b=0;b<2;b++) for(int c=0;c<2;c++) if(a+b+c>0) { Rational[] v=Cx.ints(a,b,c); cosets.add(v); Rational n=Cx.form(v,gr,v); if(n.compareTo(bound)>0) bound=n; }
        List<Rational[]> shortV=Cx.shortVectors(gr,bound,false); List<Rational[]> rel=new ArrayList<>();
        for(Rational[] c:cosets) { Rational best=null; List<Rational[]> mins=new ArrayList<>();
            for(Rational[] v:shortV) { boolean in=true; for(int i=0;i<3;i++) if(v[i].subtract(c[i]).numerator().testBit(0)) in=false; if(!in) continue;
                Rational n=Cx.form(v,gr,v); int cmp=best==null?-1:n.compareTo(best); if(cmp<0) { best=n; mins.clear(); mins.add(v); } else if(cmp==0) mins.add(v); }
            if(mins.size()==2) { rel.add(Cx.mul(u,mins.get(0))); rel.add(Cx.mul(u,mins.get(1))); } }
        this.relevant=rel;
        Map<String,Rational[]> vs=new LinkedHashMap<>(); int r=rel.size();
        for(int i=0;i<r;i++) for(int j=i+1;j<r;j++) for(int k=j+1;k<r;k++) {
            Rational[][] a={Cx.rowMul(rel.get(i),m),Cx.rowMul(rel.get(j),m),Cx.rowMul(rel.get(k),m)}; if(Cx.det(a).signum()==0) continue;
            Rational[] rhs={half(rel.get(i),m),half(rel.get(j),m),half(rel.get(k),m)}; Rational[] p=Cx.mul(Cx.inv(a),rhs);
            if(inside(p,rel,m)) vs.put(Cx.key(p),p); }
        this.vertices=new ArrayList<>(vs.values()); this.faces=new ArrayList<>();
        for(Rational[] v:rel) { List<Integer> f=new ArrayList<>(); for(int i=0;i<vertices.size();i++) if(Cx.dot(Cx.rowMul(v,m),vertices.get(i)).equals(half(v,m))) f.add(i);
            if(f.size()<3) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"relevant vector without a facet"); faces.add(f); }
    }
    private static Rational half(Rational[] v,Rational[][] m) { return Cx.form(v,m,v).divide(Rational.of(2)); }
    private static boolean inside(Rational[] p,List<Rational[]> rel,Rational[][] m) { for(Rational[] v:rel) if(Cx.dot(Cx.rowMul(v,m),p).compareTo(half(v,m))>0) return false; return true; }
    public Lattice lattice() { return lattice; }
    /** Voronoi-relevant lattice vectors (facet normals), in lattice coordinates. */
    public List<Rational[]> relevantVectors() { return relevant; }
    public List<Rational[]> vertices() { return vertices; }
    public int faceCount() { return faces.size(); }
    public int vertexCount() { return vertices.size(); }
    /** Edges = (sum over facets of facet vertex counts)/2 (each edge lies on exactly two facets of a 3-polytope). */
    public int edgeCount() { return edgeList().size(); }
    List<int[]> edgeList() { List<int[]> e=new ArrayList<>(); for(int a=0;a<vertices.size();a++) for(int b=a+1;b<vertices.size();b++) { int common=0; for(List<Integer> f:faces) if(f.contains(a) && f.contains(b)) common++; if(common>=2) e.add(new int[]{a,b}); } return e; }
    public boolean satisfiesEuler() { return vertexCount()-edgeCount()+faceCount()==2; }
    /** Exact volume in fractional coordinates by coning facets from the origin; equals 1 for a fundamental domain. */
    public Rational fractionalVolume() {
        Rational vol=Rational.ZERO; List<int[]> edges=edgeList();
        for(List<Integer> f:faces) { Rational[] c=Cx.ints(0,0,0); for(int i:f) c=Cx.add(c,vertices.get(i)); c=Cx.scale(c,Rational.of(1,f.size()));
            for(int[] e:edges) if(f.contains(e[0]) && f.contains(e[1])) vol=vol.add(Cx.abs(Cx.det(Cx.cols(c,vertices.get(e[0]),vertices.get(e[1]))))); }
        return vol.divide(Rational.of(6));
    }
    /** Physical volume squared = (fractional volume)^2 det M; for the Brillouin zone (M = G^-1) multiply by (2 pi)^6. */
    public Rational volumeSquared() { Rational f=fractionalVolume(); return f.multiply(f).multiply(Cx.det(lattice.g())); }
    public boolean contains(Rational[] k) { return inside(k,relevant,lattice.g()); }
    /** Little co-group order of k: |{W in holohedry : W k = k mod L}|. */
    public int littleGroupOrder(Rational[] k) { int n=0; for(Rational[][] w:lattice.holohedryArrays()) if(Cx.isInteger(Cx.sub(Cx.mul(w,k),k))) n++; return n; }
    /**
     * Candidate special points (origin, facet centres v/2, edge midpoints and vertices) with little co-group order, one representative per
     * holohedry orbit: rows [k1,k2,k3,|little group|]. These are exactly the cell-centred points of the standard high-symmetry set.
     */
    public RationalMatrix specialPoints() {
        List<Rational[]> cand=new ArrayList<>(); cand.add(Cx.ints(0,0,0)); for(Rational[] v:relevant) cand.add(Cx.scale(v,Rational.of(1,2)));
        for(int[] e:edgeList()) cand.add(Cx.scale(Cx.add(vertices.get(e[0]),vertices.get(e[1])),Rational.of(1,2))); cand.addAll(vertices);
        List<Rational[][]> h=lattice.holohedryArrays(); Set<String> seen=new HashSet<>(); List<Rational[]> rows=new ArrayList<>();
        for(Rational[] k:cand) { if(seen.contains(Cx.key(Cx.frac(k)))) continue; for(Rational[][] w:h) seen.add(Cx.key(Cx.frac(Cx.mul(w,k))));
            rows.add(new Rational[]{k[0],k[1],k[2],Rational.of(littleGroupOrder(k))}); }
        return Cx.mat(rows.toArray(new Rational[0][]));
    }
    @Override public boolean equals(Object o) { return o instanceof VoronoiCell && lattice.equals(((VoronoiCell)o).lattice); }
    @Override public int hashCode() { return lattice.hashCode()*7+1; }
    @Override public String toString() { return "VoronoiCell(F="+faceCount()+", V="+vertexCount()+", E="+edgeCount()+")"; }
}
