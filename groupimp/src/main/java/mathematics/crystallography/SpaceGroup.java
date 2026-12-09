package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Space group G given by its finite set of coset representatives modulo the integer lattice Z^3 of the (conventional) basis:
 * each representative (W,w) has w in [0,1)^3; centring translations appear as representatives with W = I.
 * The translation subgroup is T = Z^3 + centring vectors; G/T is isomorphic to the point group {W}.
 * Membership: closed modulo Z^3, contains the identity, finitely many (at most 192) representatives, point group crystallographic.
 */
public final class SpaceGroup implements Serializable {
    private static final long serialVersionUID=1L;
    private final List<SymmetryOperation> ops;
    public SpaceGroup(List<SymmetryOperation> representatives) { this(representatives,true); }
    private SpaceGroup(List<SymmetryOperation> reps,boolean validate) {
        if(reps==null || reps.isEmpty()) throw MathFailure.invalid("Space group needs representatives");
        Map<String,SymmetryOperation> m=new TreeMap<>(); for(SymmetryOperation o:reps) { if(o==null) throw MathFailure.invalid("null operation"); SymmetryOperation r=o.reduced(); m.put(key(r),r); }
        if(m.size()>192) throw MathFailure.invalid("At most 192 coset representatives modulo Z^3 are supported");
        if(validate) { if(!m.containsKey(key(SymmetryOperation.identity()))) throw MathFailure.invalid("Space group must contain the identity");
            for(SymmetryOperation a:m.values()) for(SymmetryOperation b:m.values()) if(!m.containsKey(key(a.compose(b).reduced()))) throw MathFailure.invalid("Representatives are not closed modulo lattice translations"); }
        ops=Collections.unmodifiableList(new ArrayList<>(m.values()));
        if(validate) pointGroup();
    }
    static String key(SymmetryOperation o) { return Cx.key(o.W())+Cx.key(o.wv()); }
    public static SpaceGroup generate(List<SymmetryOperation> generators) {
        Map<String,SymmetryOperation> m=new LinkedHashMap<>(); SymmetryOperation e=SymmetryOperation.identity(); m.put(key(e),e); Deque<SymmetryOperation> work=new ArrayDeque<>(); work.add(e);
        while(!work.isEmpty()) { SymmetryOperation a=work.poll(); for(SymmetryOperation g:generators) { SymmetryOperation p=a.compose(g).reduced(); if(!m.containsKey(key(p))) { m.put(key(p),p); work.add(p); if(m.size()>192) throw MathFailure.invalid("Generated group exceeds 192 representatives modulo Z^3 (not a space group in this basis)"); } } }
        return new SpaceGroup(new ArrayList<>(m.values()),true);
    }
    public List<SymmetryOperation> representatives() { return ops; }
    public int representativeCount() { return ops.size(); }
    public PointGroup pointGroup() { List<Rational[][]> w=new ArrayList<>(); for(SymmetryOperation o:ops) w.add(o.W()); return PointGroup.of(w); }
    /** Centring translations (representatives with W = I), including 0. */
    public List<Rational[]> centringVectors() { List<Rational[]> r=new ArrayList<>(); for(SymmetryOperation o:ops) if(Cx.eq(o.W(),Cx.id(3))) r.add(o.wv()); return r; }
    /** Basis (columns) of the full translation lattice T in the given basis. */
    public RationalMatrix translationLatticeBasis() { return Cx.mat(primitiveBasis()); }
    Rational[][] primitiveBasis() {
        List<Rational[]> gens=new ArrayList<>(); gens.add(Cx.ints(1,0,0)); gens.add(Cx.ints(0,1,0)); gens.add(Cx.ints(0,0,1)); gens.addAll(centringVectors());
        long d=1; for(Rational[] v:gens) d=Cx.lcm(d,Cx.denominatorLcm(v));
        Rational[][] m=new Rational[3][gens.size()]; for(int j=0;j<gens.size();j++) for(int i=0;i<3;i++) m[i][j]=gens.get(j)[i].multiply(Rational.of(d));
        List<IntegerVector> basis=Cx.toInt(m).imageBasis(); if(basis.size()!=3) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"translation lattice rank");
        Rational[][] b=Cx.scale(Cx.cols(Cx.fromInt(basis.get(0)),Cx.fromInt(basis.get(1)),Cx.fromInt(basis.get(2))),Rational.of(1,d));
        return BravaisType.oriented(b);
    }
    /** Point-group quotient check: (W,w) -> W is a homomorphism on representatives whose kernel is exactly the centring translations. */
    public boolean quotientIsPointGroup() {
        int kernel=0; for(SymmetryOperation o:ops) if(Cx.eq(o.W(),Cx.id(3))) kernel++;
        return pointGroup().order()*kernel==ops.size() && kernel==centringVectors().size();
    }
    public boolean isCompatibleWith(Lattice l) { return pointGroup().preservesMetric(l); }
    /** Representatives expressed in the primitive basis of T (W integral there, T = Z^3). */
    List<SymmetryOperation> primitiveOps() {
        Rational[][] p=primitiveBasis(),pi=Cx.inv(p); Map<String,SymmetryOperation> m=new LinkedHashMap<>();
        for(SymmetryOperation o:ops) { Rational[][] w=Cx.mul(Cx.mul(pi,o.W()),p); if(!Cx.isInteger(w)) throw MathFailure.invalid("point group does not preserve the translation lattice");
            SymmetryOperation q=new SymmetryOperation(w,Cx.frac(Cx.mul(pi,o.wv()))); m.put(key(q),q); }
        return new ArrayList<>(m.values());
    }
    /**
     * Symmorphy decided exactly: G is symmorphic iff some point p is fixed modulo T by every operation, i.e. (W-I)p = -w (mod T) is solvable.
     * With A the stacked (W_i - I) in the primitive basis and Smith form L A R = D, solvability is equivalent to integrality of (L b)_i
     * for every zero diagonal entry. Returns the fixed origin (original basis) or null when nonsymmorphic.
     */
    public RationalVector symmorphicOrigin() { Rational[] p=fixedPoint(primitiveOps()); return p==null?null:Cx.vec(Cx.mul(primitiveBasis(),p)); }
    public boolean isSymmorphic() { return symmorphicOrigin()!=null; }
    static Rational[] fixedPoint(List<SymmetryOperation> ops) {
        List<Rational[][]> blocks=new ArrayList<>(); List<Rational[]> rhs=new ArrayList<>(); Set<String> seen=new HashSet<>();
        for(SymmetryOperation o:ops) { if(!seen.add(Cx.key(o.W()))) continue; blocks.add(Cx.sub(o.W(),Cx.id(3))); rhs.add(Cx.scale(o.wv(),Rational.of(-1))); }
        Rational[][] a=new Rational[3*blocks.size()][]; Rational[] b=new Rational[3*blocks.size()];
        for(int k=0;k<blocks.size();k++) for(int i=0;i<3;i++) { a[3*k+i]=blocks.get(k)[i]; b[3*k+i]=rhs.get(k)[i]; }
        List<IntegerMatrix> s=Cx.toInt(a).smithDecomposition(); Rational[][] l=Cx.fromInt(s.get(0)),d=Cx.fromInt(s.get(1)),r=Cx.fromInt(s.get(2));
        if(!Cx.eq(Cx.mul(Cx.mul(l,a),r),d)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Smith convention check failed");
        Rational[] lb=Cx.mul(l,b); Rational[] qv=Cx.ints(0,0,0);
        for(int i=0;i<lb.length;i++) { Rational di=i<3?d[i][i]:Rational.ZERO; if(di.signum()==0) { if(!Cx.isInteger(lb[i])) return null; } else qv[i]=lb[i].divide(di); }
        Rational[] p=Cx.mul(r,qv);
        for(SymmetryOperation o:ops) if(!Cx.isInteger(Cx.sub(o.apply(p),p))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"fixed point verification failed");
        return p;
    }
    /** Operations whose intrinsic translation is not in T (screw axes and glide planes), in the primitive basis of T. */
    public List<SymmetryOperation> screwAndGlideOperations() {
        Rational[][] p=primitiveBasis(),pi=Cx.inv(p); List<SymmetryOperation> r=new ArrayList<>();
        for(SymmetryOperation o:ops) { if(!Cx.isInteger(Cx.mul(pi,o.intrinsic()))) r.add(o); } return r;
    }
    /** Factor system f(A,B) = w(A) + A w(B) - w(AB) for a fixed choice of representatives w(.), in the primitive basis; values lie in T = Z^3. */
    public Map<String,Rational[]> factorSystem() {
        List<SymmetryOperation> pops=primitiveOps(); Map<String,Rational[]> rep=new LinkedHashMap<>();
        for(SymmetryOperation o:pops) rep.putIfAbsent(Cx.key(o.W()),o.wv());
        Map<String,Rational[][]> mats=new LinkedHashMap<>(); for(SymmetryOperation o:pops) mats.putIfAbsent(Cx.key(o.W()),o.W());
        Map<String,Rational[]> f=new LinkedHashMap<>();
        for(Rational[][] a:mats.values()) for(Rational[][] b:mats.values()) { Rational[][] ab=Cx.mul(a,b);
            Rational[] v=Cx.sub(Cx.add(rep.get(Cx.key(a)),Cx.mul(a,rep.get(Cx.key(b)))),rep.get(Cx.key(ab)));
            if(!Cx.isInteger(v)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"factor system value not in T"); f.put(Cx.key(a)+"*"+Cx.key(b),v); }
        return f;
    }
    /** Verifies the 2-cocycle identity A f(B,C) - f(AB,C) + f(A,BC) - f(A,B) = 0 exactly on all triples. */
    public boolean factorSystemSatisfiesCocycleIdentity() {
        Map<String,Rational[]> f=factorSystem(); List<Rational[][]> g=pointGroupInPrimitiveBasis();
        for(Rational[][] a:g) for(Rational[][] b:g) for(Rational[][] c:g) {
            Rational[] lhs=Cx.add(Cx.mul(a,f.get(Cx.key(b)+"*"+Cx.key(c))),f.get(Cx.key(a)+"*"+Cx.key(Cx.mul(b,c))));
            Rational[] rhs=Cx.add(f.get(Cx.key(Cx.mul(a,b))+"*"+Cx.key(c)),f.get(Cx.key(a)+"*"+Cx.key(b)));
            if(!Arrays.equals(lhs,rhs)) return false; }
        return true;
    }
    List<Rational[][]> pointGroupInPrimitiveBasis() { Map<String,Rational[][]> m=new LinkedHashMap<>(); for(SymmetryOperation o:primitiveOps()) m.putIfAbsent(Cx.key(o.W()),o.W()); return new ArrayList<>(m.values()); }
    /** Orbit of a point modulo Z^3 (distinct positions in [0,1)^3). */
    public List<Rational[]> orbit(Rational[] x) { if(x==null || x.length!=3) throw MathFailure.invalid("point must have 3 coordinates"); Map<String,Rational[]> m=new TreeMap<>(); for(SymmetryOperation o:ops) { Rational[] y=Cx.frac(o.apply(x)); m.put(Cx.key(y),y); } return new ArrayList<>(m.values()); }
    /** Site-symmetry group: operations g with g x = x exactly (translations adjusted by lattice vectors). */
    public List<SymmetryOperation> siteSymmetry(Rational[] x) { List<SymmetryOperation> r=new ArrayList<>();
        for(SymmetryOperation o:ops) { Rational[] d=Cx.sub(o.apply(x),x); if(Cx.isInteger(d)) r.add(new SymmetryOperation(o.W(),Cx.sub(o.wv(),d))); } return r; }
    /** Multiplicity in the conventional cell = |orbit|; satisfies |reps| = |orbit| * |site symmetry| (orbit-stabilizer). */
    public int multiplicity(Rational[] x) { return orbit(x).size(); }
    /** Systematic absence: some (W,w) has h W = h and h.w not integral, hence F(h) = 0 for every G-invariant structure. */
    public boolean isSystematicallyAbsent(Rational[] h) { if(!Cx.isInteger(h) || h.length!=3) throw MathFailure.invalid("Reflection must be an integral triple");
        for(SymmetryOperation o:ops) if(Arrays.equals(Cx.rowMul(h,o.W()),h) && !Cx.isInteger(Cx.dot(h,o.wv()))) return true; return false; }
    /** Symmetry-equivalent reflections {h W} (Friedel pairs not added). */
    public List<Rational[]> equivalentReflections(Rational[] h) { Map<String,Rational[]> m=new TreeMap<>(); for(SymmetryOperation o:ops) { Rational[] k=Cx.rowMul(h,o.W()); m.put(Cx.key(k),k); } return new ArrayList<>(m.values()); }
    /**
     * H^1(P, R^3/Z^3) for the point group in the primitive basis (= H^2(P,Z^3)), the group classifying space groups with this
     * arithmetic class before normaliser action. Computed exactly: cocycles are determined by generator values via a spanning tree of
     * the Cayley graph; the non-tree edges give integer congruences A x = 0 (mod 1), so Z^1 = (+)_i Z/d_i (+) (Q/Z)^(n-r). B^1 is divisible and
     * H^1 is finite, hence B^1 is the maximal divisible subgroup and H^1 = (+)_i Z/d_i over the nonzero invariant factors of A.
     * Returns the invariant factors greater than one (empty list: trivial group).
     */
    public List<BigInteger> extensionCohomology() { return h1InvariantFactors(pointGroupInPrimitiveBasis()); }
    static List<BigInteger> h1InvariantFactors(List<Rational[][]> group) {
        List<Rational[][]> gens=minimalGenerators(group); int n=3*gens.size();
        Map<String,Rational[][]> coef=new LinkedHashMap<>(); Map<String,Rational[][]> el=new LinkedHashMap<>();
        coef.put(Cx.key(Cx.id(3)),Cx.zeros(3,n)); el.put(Cx.key(Cx.id(3)),Cx.id(3)); Deque<Rational[][]> work=new ArrayDeque<>(); work.add(Cx.id(3));
        List<Rational[]> rows=new ArrayList<>();
        while(!work.isEmpty()) { Rational[][] g=work.poll(); Rational[][] mg=coef.get(Cx.key(g));
            for(int s=0;s<gens.size();s++) { Rational[][] gs=Cx.mul(g,gens.get(s)); Rational[][] expr=Cx.copy(mg); // z(gs) = z(g) + g z(s)
                for(int i=0;i<3;i++) for(int j=0;j<3;j++) expr[i][3*s+j]=expr[i][3*s+j].add(g[i][j]);
                Rational[][] old=coef.get(Cx.key(gs));
                if(old==null) { coef.put(Cx.key(gs),expr); el.put(Cx.key(gs),gs); work.add(gs); }
                else { Rational[][] diff=Cx.sub(expr,old); for(Rational[] r:diff) rows.add(r); } } }
        if(rows.isEmpty()) return new ArrayList<>();
        Rational[][] basis=Cx.integerRowBasis(rows,n); if(basis.length==0) return new ArrayList<>();
        List<BigInteger> f=Cx.toInt(basis).smithInvariantFactors(); List<BigInteger> out=new ArrayList<>();
        for(BigInteger d:f) if(d.signum()!=0 && !d.equals(BigInteger.ONE)) out.add(d.abs());
        return out;
    }
    static List<Rational[][]> minimalGenerators(List<Rational[][]> group) {
        List<Rational[][]> gens=new ArrayList<>(); Set<String> span=new HashSet<>(); span.add(Cx.key(Cx.id(3)));
        List<Rational[][]> sorted=new ArrayList<>(group); sorted.sort((a,b)->Integer.compare(SymmetryOperation.rotationOrderOrZero(b),SymmetryOperation.rotationOrderOrZero(a)));
        for(Rational[][] g:sorted) if(!span.contains(Cx.key(g))) { gens.add(g); span.clear(); for(Rational[][] e:PointGroup.generateArrays(gens).els()) span.add(Cx.key(e)); }
        return gens;
    }
    @Override public boolean equals(Object o) { return o instanceof SpaceGroup && keys().equals(((SpaceGroup)o).keys()); }
    private List<String> keys() { List<String> k=new ArrayList<>(); for(SymmetryOperation o:ops) k.add(key(o)); return k; }
    @Override public int hashCode() { return keys().hashCode(); }
    @Override public String toString() { return "SpaceGroup("+ops.size()+" representatives mod Z^3)"; }
}
