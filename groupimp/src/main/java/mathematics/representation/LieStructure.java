package mathematics.representation;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.PolynomialFactorization;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.topology.FiniteAlgebraFieldAction;
import java.util.*;

/**
 * Session 45 exact structure theory of a finite-dimensional matrix Lie algebra over Q given by an independent, bracket-closed basis of
 * sparse operators (T1027 / T986, T1028 / T1002, T1024 / T990). Computes structure constants, centre, derived algebra, the Killing form and
 * its exact inertia on the derived algebra, the centroid Cent(L') = Comm(ad L') of the derived algebra and from the factorisation of the
 * minimal polynomial of a generic centroid element the decomposition into ideals together with the degree of the field over which each
 * ideal is defined (an ideal with an irreducible factor of degree 2 is simple over Q but splits over the quadratic extension), and the
 * dimensions dim (Lambda^k s*)^s of invariant cochains (= H^k(s) for reductive s, Chevalley-Eilenberg) of each ideal.
 */
public final class LieStructure {
    public final int dim; public final Rational[][][] f; final List<Op> basis;
    public int centre,derived; public int[] killingInertiaDerived; public int centroid; public final List<int[]> ideals=new ArrayList<>(); // {dimension, field degree}
    public final List<List<Rational[]>> idealBases=new ArrayList<>();

    private LieStructure(List<Op> basis) {
        this.basis=basis; dim=basis.size(); int n=basis.get(0).n;
        Echelon span=new Echelon(n*n); for(Op x:basis) if(!span.add(NonAbelianAnomaly.flatDense(x))) throw MathFailure.invalid("Lie algebra basis is dependent");
        f=new Rational[dim][dim][];
        for(int i=0;i<dim;i++) for(int j=0;j<dim;j++) { Rational[] c=span.coordinates(NonAbelianAnomaly.flatDense(basis.get(i).bracket(basis.get(j)))); if(c==null) throw MathFailure.invalid("Basis is not closed under the bracket"); f[i][j]=c; }
    }
    public static LieStructure of(List<Op> basis) { if(basis.isEmpty()) throw MathFailure.invalid("Empty Lie algebra"); LieStructure l=new LieStructure(basis); l.analyse(); return l; }
    /** ad(x_i) as a dim x dim matrix: column j = coordinates of [x_i, x_j]. */
    public RationalMatrix ad(Rational[] x) { Rational[][] a=new Rational[dim][dim]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<dim;i++) if(x[i].signum()!=0) for(int j=0;j<dim;j++) for(int k=0;k<dim;k++) if(f[i][j][k].signum()!=0) a[k][j]=a[k][j].add(x[i].multiply(f[i][j][k])); return new RationalMatrix(a); }
    void analyse() {
        // centre
        SparseRationalSystem cz=new SparseRationalSystem(dim); for(int j=0;j<dim;j++) for(int k=0;k<dim;k++) { Rational[] row=new Rational[dim]; for(int i=0;i<dim;i++) row[i]=f[i][j][k]; cz.add(row); } centre=cz.nullity();
        // derived algebra
        Echelon der=new Echelon(dim); for(int i=0;i<dim;i++) for(int j=i+1;j<dim;j++) der.add(f[i][j].clone()); derived=der.dimension();
        List<Rational[]> db=der.basis();
        // Killing form on the derived algebra
        RationalMatrix[] adb=new RationalMatrix[db.size()]; for(int a=0;a<db.size();a++) adb[a]=ad(db.get(a));
        Rational[][] k=new Rational[db.size()][db.size()]; for(int a=0;a<db.size();a++) for(int b=0;b<db.size();b++) k[a][b]=adb[a].multiply(adb[b]).trace();
        killingInertiaDerived=db.isEmpty()?new int[]{0,0,0}:FiniteAlgebraFieldAction.exactInertia(new RationalMatrix(k));
        if(db.isEmpty()) return;
        // derived algebra as its own Lie algebra: ad restricted, coordinates in db
        int m=db.size(); Echelon de=new Echelon(dim); for(Rational[] v:db) de.add(v.clone());
        Op[] adD=new Op[m]; for(int a=0;a<m;a++) { Rational[][] r=new Rational[m][m]; for(int b=0;b<m;b++) { Rational[] br=Echelon.apply(adb[a],db.get(b)); Rational[] c=de.coordinates(br); if(c==null) throw MathFailure.undefined("Derived algebra not closed"); for(int i=0;i<m;i++) r[i][b]=c[i]; } adD[a]=Op.of(new RationalMatrix(r)); }
        List<Op> cent=SparseOperatorAlgebra.commutant(Arrays.asList(adD),m); centroid=cent.size();
        // generic centroid element, minimal polynomial, factorisation -> ideals
        Op g=new Op(m); Rational c=Rational.ONE; for(Op x:cent) { g=g.combine(x,c); c=c.multiply(Rational.of(5)).add(Rational.ONE); }
        RationalMatrix gd=g.dense(); Polynomial mu=MatrixLieAlgebra.minimalPolynomialOf(gd); List<Polynomial> fac=PolynomialFactorization.factor(mu);
        Set<String> seen=new HashSet<>(); int covered=0;
        for(Polynomial p:fac) { if(!seen.add(p.toString())) continue; RationalMatrix pg=MatrixLieAlgebra.evaluate(gd,p); List<RationalVector> ker=NativeFiniteDirac.nullspace(pg);
            List<Rational[]> ib=new ArrayList<>(); for(RationalVector v:ker) { Rational[] x=Echelon.zeros(dim); for(int i=0;i<m;i++) for(int j=0;j<dim;j++) x[j]=x[j].add(v.get(i).multiply(db.get(i)[j])); ib.add(x); }
            ideals.add(new int[]{ker.size(),p.degree()}); idealBases.add(ib); covered+=ker.size(); }
        if(covered!=m) throw MathFailure.undefined("Centroid element is not semisimple: ideals do not span the derived algebra");
        ideals.sort((x,y)->y[0]!=x[0]?y[0]-x[0]:x[1]-y[1]);
    }
    /** The sub-Lie-algebra spanned by coordinate vectors (in this basis), as operators. */
    public List<Op> subalgebra(List<Rational[]> coords) { List<Op> out=new ArrayList<>(); for(Rational[] x:coords) { Op o=new Op(basis.get(0).n); for(int i=0;i<dim;i++) if(x[i].signum()!=0) o=o.combine(basis.get(i),x[i]); out.add(o); } return out; }

    /** dim (Lambda^k L*)^L for k = 0..dim (invariant cochains; equal to H^k(L) for reductive L). Limited to dim <= 12. */
    public int[] invariantCochains() {
        if(dim>12) throw MathFailure.invalid("Invariant cochain enumeration limited to dimension 12");
        int[] out=new int[dim+1]; for(int k=0;k<=dim;k++) out[k]=invariantCochains(k); return out;
    }
    /** dim (Lambda^k L*)^L for one degree k (at most 7000 monomials). */
    public int invariantCochains(int k) {
        if(k<0||k>dim) throw MathFailure.invalid("Degree out of range");
        List<int[]> mon=new ArrayList<>(); combos(dim,k,0,new int[k],0,mon); if(mon.size()>7000) throw MathFailure.invalid("Too many cochain monomials");
        Map<Long,Integer> mi=new HashMap<>(); for(int t=0;t<mon.size();t++) mi.put(key(mon.get(t)),t);
        SparseRationalSystem s=new SparseRationalSystem(mon.size());
        for(int a=0;a<dim;a++) for(int[] t:mon) { Map<Integer,Rational> eq=new HashMap<>();
            // (a . c)(e_t) = - sum_s c(e_t1, ..., [a, e_ts], ..., e_tk); unknown c on sorted monomials with sign
            for(int sl=0;sl<k;sl++) { Rational[] br=f[a][t[sl]]; for(int q=0;q<dim;q++) if(br[q].signum()!=0) { int[] r=t.clone(); r[sl]=q; int sign=sortSign(r); if(sign==0) continue; eq.merge(mi.get(key(r)),br[q].multiply(Rational.of(sign)),Rational::add); } }
            eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        return s.nullity();
    }
    static void combos(int n,int k,int start,int[] cur,int pos,List<int[]> out) { if(pos==k) { out.add(cur.clone()); return; } for(int i=start;i<n;i++) { cur[pos]=i; combos(n,k,i+1,cur,pos+1,out); } }
    static long key(int[] t) { long x=0; for(int v:t) x=x*64+v+1; return x; }
    /** Sorts in place; returns the permutation sign, or 0 when an index repeats. */
    static int sortSign(int[] r) { int sign=1; for(int i=0;i<r.length;i++) for(int j=0;j<r.length-1-i;j++) { if(r[j]==r[j+1]) return 0; if(r[j]>r[j+1]) { int t=r[j]; r[j]=r[j+1]; r[j+1]=t; sign=-sign; } } for(int j=0;j+1<r.length;j++) if(r[j]==r[j+1]) return 0; return sign; }
}
