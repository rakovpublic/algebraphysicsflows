package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Finite group of integral 3x3 matrices (a crystallographic point group represented in a lattice basis).
 * Membership: nonempty, closed under multiplication, every element of finite order (1,2,3,4,6) with det +-1; order at most 48.
 * Elements are kept in a canonical (lexicographic) order so that equality is set equality.
 */
public final class PointGroup implements Serializable {
    private static final long serialVersionUID=1L;
    private final List<Rational[][]> elements;
    public PointGroup(List<RationalMatrix> elements) { this(arrays(elements),true); }
    private PointGroup(List<Rational[][]> els,boolean validate) {
        if(els==null || els.isEmpty()) throw MathFailure.invalid("Point group must be nonempty");
        Map<String,Rational[][]> m=new TreeMap<>();
        for(Rational[][] e:els) { Cx.requireSquare(e,3,"Point-group element"); if(!Cx.isInteger(e) || !Cx.abs(Cx.det(e)).equals(Rational.ONE) || SymmetryOperation.rotationOrderOrZero(e)==0) throw MathFailure.invalid("Point-group element must be integral, unimodular and of finite order"); m.put(Cx.key(e),Cx.copy(e)); }
        if(m.size()>48) throw MathFailure.invalid("Crystallographic point groups have order at most 48");
        if(validate) for(Rational[][] a:m.values()) for(Rational[][] b:m.values()) if(!m.containsKey(Cx.key(Cx.mul(a,b)))) throw MathFailure.invalid("Point group is not closed under multiplication");
        this.elements=Collections.unmodifiableList(new ArrayList<>(m.values()));
    }
    static List<Rational[][]> arrays(List<RationalMatrix> l) { List<Rational[][]> r=new ArrayList<>(); if(l==null) throw MathFailure.invalid("null element list"); for(RationalMatrix x:l) r.add(Cx.arr(x)); return r; }
    static PointGroup of(List<Rational[][]> els) { return new PointGroup(els,true); }
    /** Closure of the generators (bounded by 48 elements). */
    public static PointGroup generate(List<RationalMatrix> generators) { return generateArrays(arrays(generators)); }
    static PointGroup generateArrays(List<Rational[][]> gens) {
        Map<String,Rational[][]> m=new LinkedHashMap<>(); m.put(Cx.key(Cx.id(3)),Cx.id(3)); Deque<Rational[][]> work=new ArrayDeque<>(); work.add(Cx.id(3));
        while(!work.isEmpty()) { Rational[][] a=work.poll(); for(Rational[][] g:gens) { Rational[][] p=Cx.mul(a,g); if(m.put(Cx.key(p),p)==null) { work.add(p); if(m.size()>48) throw MathFailure.invalid("Generators do not generate a crystallographic point group (order > 48)"); } } }
        return new PointGroup(new ArrayList<>(m.values()),true);
    }
    public int order() { return elements.size(); }
    public List<RationalMatrix> elements() { List<RationalMatrix> r=new ArrayList<>(); for(Rational[][] e:elements) r.add(Cx.mat(e)); return r; }
    List<Rational[][]> els() { return elements; }
    public boolean contains(Rational[][] m) { for(Rational[][] e:elements) if(Cx.eq(e,m)) return true; return false; }
    public boolean isCentrosymmetric() { return contains(Cx.scale(Cx.id(3),Rational.of(-1))); }
    /** Explicit group-axiom check: identity, inverses and closure. */
    public boolean satisfiesGroupAxioms() { if(!contains(Cx.id(3))) return false; for(Rational[][] a:elements) { if(!contains(Cx.inv(a))) return false; for(Rational[][] b:elements) if(!contains(Cx.mul(a,b))) return false; } return true; }
    public boolean preservesMetric(Lattice l) { Rational[][] g=l.g(); for(Rational[][] e:elements) if(!Cx.eq(Cx.mul(Cx.mul(Cx.t(e),g),e),g)) return false; return true; }
    public boolean isSubgroupOf(PointGroup o) { for(Rational[][] e:elements) if(!o.contains(e)) return false; return true; }
    /** Laue group: G together with -I. */
    public PointGroup laueGroup() { List<Rational[][]> g=new ArrayList<>(elements); g.add(Cx.scale(Cx.id(3),Rational.of(-1))); return generateArrays(g); }
    public PointGroup properSubgroup() { List<Rational[][]> r=new ArrayList<>(); for(Rational[][] e:elements) if(Cx.det(e).signum()>0) r.add(e); return of(r); }
    /** Orbit of a (column) vector. */
    public List<Rational[]> orbit(Rational[] v) { Map<String,Rational[]> m=new LinkedHashMap<>(); for(Rational[][] e:elements) { Rational[] x=Cx.mul(e,v); m.put(Cx.key(x),x); } return new ArrayList<>(m.values()); }
    /** Orbit of a reciprocal (row) vector under h -> h W^-1. */
    public List<Rational[]> reciprocalOrbit(Rational[] h) { Map<String,Rational[]> m=new LinkedHashMap<>(); for(Rational[][] e:elements) { Rational[] x=Cx.rowMul(h,Cx.inv(e)); m.put(Cx.key(x),x); } return new ArrayList<>(m.values()); }
    public PointGroup stabilizer(Rational[] v) { List<Rational[][]> r=new ArrayList<>(); for(Rational[][] e:elements) if(Arrays.equals(Cx.mul(e,v),v)) r.add(e); return of(r); }
    /** Basis of the space of symmetric metrics G with W^T G W = G for all W (dimension = number of free metric parameters). */
    public List<RationalMatrix> invariantMetricBasis() {
        List<int[]> idx=new ArrayList<>(); for(int i=0;i<3;i++) for(int j=i;j<3;j++) idx.add(new int[]{i,j});
        List<Rational[]> rows=new ArrayList<>();
        for(Rational[][] e:elements) for(int a=0;a<3;a++) for(int b=a;b<3;b++) { Rational[] row=new Rational[6];
            for(int p=0;p<6;p++) { int i=idx.get(p)[0],j=idx.get(p)[1]; Rational s=e[i][a].multiply(e[j][b]); if(i!=j) s=s.add(e[j][a].multiply(e[i][b])); if(i==a && j==b) s=s.subtract(Rational.ONE); row[p]=s; } rows.add(row); }
        List<RationalVector> ns=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace(); List<RationalMatrix> out=new ArrayList<>();
        for(RationalVector v:ns) { Rational[][] g=Cx.zeros(3,3); for(int p=0;p<6;p++) { int i=idx.get(p)[0],j=idx.get(p)[1]; g[i][j]=v.get(p); g[j][i]=v.get(p); } out.add(Cx.mat(g)); }
        return out;
    }
    /** Element-type census, e.g. {"1":1,"2":3,"-1":1,"m":3}; a conjugation-invariant used to identify geometric crystal classes. */
    public SortedMap<String,Integer> typeCensus() { SortedMap<String,Integer> c=new TreeMap<>(); for(Rational[][] e:elements) { String k=new SymmetryOperation(e,Cx.ints(0,0,0)).elementType(); c.put(k,c.getOrDefault(k,0)+1); } return c; }
    /** Conjugacy classes (as lists of element indices in canonical order). */
    public List<List<Integer>> conjugacyClasses() {
        List<List<Integer>> out=new ArrayList<>(); boolean[] used=new boolean[elements.size()];
        for(int i=0;i<elements.size();i++) { if(used[i]) continue; List<Integer> cls=new ArrayList<>();
            for(Rational[][] g:elements) { Rational[][] c=Cx.mul(Cx.mul(g,elements.get(i)),Cx.inv(g)); int k=indexOf(c); if(!used[k]) { used[k]=true; cls.add(k); } }
            Collections.sort(cls); out.add(cls); }
        return out;
    }
    public int indexOf(Rational[][] m) { for(int i=0;i<elements.size();i++) if(Cx.eq(elements.get(i),m)) return i; throw MathFailure.invalid("matrix is not a group element"); }
    /** Hermann-Mauguin symbol of the geometric crystal class, identified by element-type census against the generated catalogue. */
    public String geometricClass() { SortedMap<String,Integer> c=typeCensus(); for(Map.Entry<String,PointGroup> e:CrystalClasses.ALL.entrySet()) if(e.getValue().typeCensus().equals(c)) return e.getKey(); throw MathFailure.undefined("not a crystallographic point group"); }
    /** Conjugate by an invertible rational basis change P: P^-1 W P (must stay integral). */
    public PointGroup conjugate(RationalMatrix p) { Rational[][] m=Cx.arr(p),mi=Cx.inv(m); List<Rational[][]> r=new ArrayList<>(); for(Rational[][] e:elements) { Rational[][] c=Cx.mul(Cx.mul(mi,e),m); if(!Cx.isInteger(c)) throw MathFailure.undefined("conjugated element is not integral in the new basis"); r.add(c); } return of(r); }
    @Override public boolean equals(Object o) { if(!(o instanceof PointGroup) || ((PointGroup)o).order()!=order()) return false; for(int i=0;i<order();i++) if(!Cx.eq(elements.get(i),((PointGroup)o).elements.get(i))) return false; return true; }
    @Override public int hashCode() { int h=order(); for(Rational[][] e:elements) h=31*h+Cx.hash(e); return h; }
    @Override public String toString() { return "PointGroup(order "+order()+")"; }

    /**
     * The 32 geometric crystal classes generated from standard Hermann-Mauguin generators (International Tables Vol. A conventions):
     * cubic/tetragonal/orthorhombic/monoclinic(b-unique)/triclinic in an orthogonal basis, trigonal/hexagonal in the hexagonal basis
     * (a,b at 120 degrees). Data provenance: generators transcribed from ITA Table 10.1.2; validated by closure, orders and distinct censuses.
     */
    public static final class CrystalClasses {
        private CrystalClasses() { }
        static final Rational[][] I=Cx.id(3),INV=Cx.scale(Cx.id(3),Rational.of(-1));
        static final Rational[][] TWO_Z=Cx.intMat(new long[][]{{-1,0,0},{0,-1,0},{0,0,1}}),TWO_Y=Cx.intMat(new long[][]{{-1,0,0},{0,1,0},{0,0,-1}}),TWO_X=Cx.intMat(new long[][]{{1,0,0},{0,-1,0},{0,0,-1}});
        static final Rational[][] FOUR_Z=Cx.intMat(new long[][]{{0,-1,0},{1,0,0},{0,0,1}}),THREE_111=Cx.intMat(new long[][]{{0,0,1},{1,0,0},{0,1,0}});
        static final Rational[][] SIX_H=Cx.intMat(new long[][]{{1,-1,0},{1,0,0},{0,0,1}}),THREE_H=Cx.intMat(new long[][]{{0,-1,0},{1,-1,0},{0,0,1}}),TWO_100H=Cx.intMat(new long[][]{{1,-1,0},{0,-1,0},{0,0,-1}});
        static Rational[][] neg(Rational[][] m) { return Cx.scale(m,Rational.of(-1)); }
        static final Map<String,PointGroup> ALL;
        static {
            Map<String,PointGroup> m=new LinkedHashMap<>();
            put(m,"1"); put(m,"-1",INV);
            put(m,"2",TWO_Y); put(m,"m",neg(TWO_Y)); put(m,"2/m",TWO_Y,INV);
            put(m,"222",TWO_Z,TWO_Y); put(m,"mm2",neg(TWO_X),neg(TWO_Y)); put(m,"mmm",TWO_Z,TWO_Y,INV);
            put(m,"4",FOUR_Z); put(m,"-4",neg(FOUR_Z)); put(m,"4/m",FOUR_Z,INV); put(m,"422",FOUR_Z,TWO_X); put(m,"4mm",FOUR_Z,neg(TWO_X)); put(m,"-42m",neg(FOUR_Z),TWO_X); put(m,"4/mmm",FOUR_Z,TWO_X,INV);
            put(m,"3",THREE_H); put(m,"-3",THREE_H,INV); put(m,"32",THREE_H,TWO_100H); put(m,"3m",THREE_H,neg(TWO_100H)); put(m,"-3m",THREE_H,TWO_100H,INV);
            put(m,"6",SIX_H); put(m,"-6",neg(SIX_H)); put(m,"6/m",SIX_H,INV); put(m,"622",SIX_H,TWO_100H); put(m,"6mm",SIX_H,neg(TWO_100H)); put(m,"-6m2",neg(SIX_H),neg(TWO_100H)); put(m,"6/mmm",SIX_H,TWO_100H,INV);
            put(m,"23",TWO_Z,TWO_Y,THREE_111); put(m,"m-3",TWO_Z,TWO_Y,THREE_111,INV); put(m,"432",FOUR_Z,THREE_111); put(m,"-43m",neg(FOUR_Z),THREE_111); put(m,"m-3m",FOUR_Z,THREE_111,INV);
            ALL=Collections.unmodifiableMap(m);
        }
        private static void put(Map<String,PointGroup> m,String name,Rational[][]... gens) { m.put(name,generateArrays(Arrays.asList(gens))); }
        public static List<String> symbols() { return new ArrayList<>(ALL.keySet()); }
        public static PointGroup get(String symbol) { PointGroup p=ALL.get(symbol); if(p==null) throw MathFailure.invalid("Unknown crystal class "+symbol); return p; }
        /** True when the class is given in the hexagonal basis. */
        public static boolean hexagonalBasis(String symbol) { return symbol.startsWith("3") || symbol.startsWith("-3") || symbol.startsWith("6") || symbol.startsWith("-6"); }
    }
}
