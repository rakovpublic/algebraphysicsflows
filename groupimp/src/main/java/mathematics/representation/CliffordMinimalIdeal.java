package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalClifford;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Minimal left ideal S = Cl f of the rational Clifford algebra Cl(p,q) (e_i^2=+1 for p generators, -1 for q, n=p+q&lt;=7),
 * built from the native RationalClifford product.
 *
 * <p>f = prod_I (1+e_I)/2 over a set of mutually commuting basis blades with e_I^2=+1 whose generated sign group does not
 * contain -1, so f is a nonzero idempotent. f is certified primitive by computing End_Cl(S) exactly (the commutant of the
 * gamma matrices on S) and classifying it with {@link DivisionAlgebraType}: a division algebra commutant makes the
 * semisimple module S irreducible. The gamma matrices are the actual left multiplications by e_i on S in an exact
 * basis {e_J f}; their Clifford relations are rechecked. Coefficients are rational; the reported R/C/H type is that of
 * End_Cl(S) tensor R. Quadratic forms other than +-1 diagonal entries are rejected because the rational and real
 * classifications can then differ.</p>
 */
public final class CliffordMinimalIdeal implements Serializable {
    private static final long serialVersionUID=1L;
    public final int p,q,n;
    public final List<Integer> commutingBlades;
    public final Rational[] idempotent;
    public final List<Rational[]> idealBasis;
    public final List<RationalMatrix> gammas;
    public final List<RationalMatrix> commutant;
    public final DivisionAlgebraType endomorphismType;
    public final int centerDimension;
    /** True when the centre contains omega with omega^2 = +1, i.e. Cl = B + B is not simple. */
    public final boolean splitCenter;
    private CliffordMinimalIdeal(int p,int q,List<Integer> blades,Rational[] f,List<Rational[]> basis,List<RationalMatrix> gammas,List<RationalMatrix> commutant,DivisionAlgebraType t,int center,boolean split) {
        this.p=p; this.q=q; n=p+q; commutingBlades=Collections.unmodifiableList(blades); idempotent=f; idealBasis=Collections.unmodifiableList(basis); this.gammas=Collections.unmodifiableList(gammas); this.commutant=Collections.unmodifiableList(commutant); endomorphismType=t; centerDimension=center; splitCenter=split;
    }
    public int idealDimension() { return idealBasis.size(); }
    /** Multiplicity of S in the left-regular module: dim Cl / dim S when Cl is simple; for Cl = B+B each of the two inequivalent irreducibles occurs dim B/dim S times. */
    public int regularMultiplicity() { return (1<<n)/idealDimension()/(splitCenter?2:1); }
    @Override public String toString() { return "CliffordMinimalIdeal(Cl("+p+","+q+"), dim S="+idealDimension()+", End="+endomorphismType+", blades="+commutingBlades+")"; }

    public static SparseAlgebra cliffordAlgebra(int p,int q) {
        int n=p+q; if(p<0||q<0||n<1||n>7) throw MathFailure.invalid("Clifford signature requires 1<=p+q<=7");
        Rational[] diag=new Rational[n]; for(int i=0;i<n;i++) diag[i]=i<p?Rational.ONE:Rational.of(-1); RationalVector form=new RationalVector(diag);
        return SparseAlgebra.fromProduct("Cl("+p+","+q+")",1<<n,(a,b)->{ Rational[] r=Echelon.zeros(1<<n); for(Map.Entry<Integer,Rational> e:RationalClifford.basis(form,a).multiply(RationalClifford.basis(form,b)).coordinates().coefficients().entrySet()) r[e.getKey()]=e.getValue(); return r; });
    }

    public static CliffordMinimalIdeal compute(int p,int q) {
        SparseAlgebra cl=cliffordAlgebra(p,q); int n=p+q,N=1<<n;
        List<Integer> positive=new ArrayList<>(); for(int m=1;m<N;m++) if(Rational.ONE.equals(cl.coefficient(m,m,0))) positive.add(m);
        List<Rational[]> cb=cl.nucleus(SparseAlgebra.Nucleus.CENTER); int center=cb.size(); boolean split=false;
        for(Rational[] z:cb) { Rational[] zz=z.clone(); zz[0]=Rational.ZERO; if(SparseAlgebra.isZero(zz)) continue; Rational[] sq=cl.multiply(zz,zz); Rational[] rest=sq.clone(); rest[0]=Rational.ZERO; if(SparseAlgebra.isZero(rest)&&sq[0].signum()>0) split=true; }
        CliffordMinimalIdeal best=null;
        for(int start=0;start<=positive.size();start++) {
            List<Integer> chosen=new ArrayList<>(); if(start<positive.size()) chosen.add(positive.get(start));
            for(int m:positive) { if(chosen.contains(m)) continue; List<Integer> trial=new ArrayList<>(chosen); trial.add(m); if(admissible(cl,trial)) chosen=trial; }
            if(!admissible(cl,chosen)) continue;
            CliffordMinimalIdeal c=build(cl,p,q,chosen,center,split);
            if(c!=null&&c.endomorphismType.type!=DivisionAlgebraType.Type.NOT_DIVISION&&c.endomorphismType.type!=DivisionAlgebraType.Type.UNDETERMINED) return c;
            if(start==positive.size()) break;
        }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No primitive blade idempotent found by the deterministic greedy search");
    }
    private static boolean commute(SparseAlgebra cl,int a,int b) { return Arrays.equals(cl.dense(a,b),cl.dense(b,a)); }
    /** Pairwise commuting, square +1, and the idempotent product is nonzero. */
    private static boolean admissible(SparseAlgebra cl,List<Integer> blades) {
        for(int i=0;i<blades.size();i++) for(int j=0;j<i;j++) if(!commute(cl,blades.get(i),blades.get(j))) return false;
        Rational[] f=idempotent(cl,blades); return !SparseAlgebra.isZero(f);
    }
    static Rational[] idempotent(SparseAlgebra cl,List<Integer> blades) {
        int N=cl.dimension(); Rational[] f=Echelon.unit(N,0);
        for(int b:blades) { Rational[] h=Echelon.unit(N,0); h[0]=Rational.of(1,2); h[b]=Rational.of(1,2); f=cl.multiply(f,h); }
        return f;
    }
    private static CliffordMinimalIdeal build(SparseAlgebra cl,int p,int q,List<Integer> blades,int center,boolean split) {
        int n=p+q,N=1<<n; Rational[] f=idempotent(cl,blades);
        if(!Arrays.equals(cl.multiply(f,f),f)) throw new IllegalStateException("Blade product is not idempotent");
        Echelon s=new Echelon(N); for(int m=0;m<N;m++) s.add(cl.multiply(Echelon.unit(N,m),f));
        List<Rational[]> basis=s.basis(); int k=basis.size();
        List<RationalMatrix> gammas=new ArrayList<>();
        for(int i=0;i<n;i++) { Rational[][] g=new Rational[k][k]; for(int j=0;j<k;j++) { Rational[] c=s.coordinates(cl.multiply(Echelon.unit(N,1<<i),basis.get(j))); if(c==null) throw new IllegalStateException("Ideal not left invariant"); for(int r=0;r<k;r++) g[r][j]=c[r]; } gammas.add(new RationalMatrix(g)); }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { RationalMatrix ac=gammas.get(i).multiply(gammas.get(j)).add(gammas.get(j).multiply(gammas.get(i))); RationalMatrix ex=i==j?RationalMatrix.identity(k).scale(Rational.of(i<p?2:-2)):NonAssociativeBimodule.zero(k); if(!ac.equals(ex)) throw new IllegalStateException("Gamma matrices violate the Clifford relation"); }
        List<RationalMatrix> comm=NonAssociativeBimodule.commutantOf(gammas,k);
        return new CliffordMinimalIdeal(p,q,new ArrayList<>(blades),f,basis,gammas,comm,DivisionAlgebraType.classify(comm),center,split);
    }
    /** Independent check: S is irreducible iff its commutant is a division algebra; also recomputes the Clifford relations. */
    public boolean verify() {
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { int k=idealDimension(); RationalMatrix ac=gammas.get(i).multiply(gammas.get(j)).add(gammas.get(j).multiply(gammas.get(i))); RationalMatrix ex=i==j?RationalMatrix.identity(k).scale(Rational.of(i<p?2:-2)):NonAssociativeBimodule.zero(k); if(!ac.equals(ex)) return false; }
        DivisionAlgebraType.Type t=endomorphismType.type; return t==DivisionAlgebraType.Type.REAL||t==DivisionAlgebraType.Type.COMPLEX||t==DivisionAlgebraType.Type.QUATERNIONIC;
    }
}
