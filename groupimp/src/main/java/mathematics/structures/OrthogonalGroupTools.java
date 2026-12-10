package mathematics.structures;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * A1/A2: constructive orthogonal-group and Clifford-group algorithms over Q.
 * Reflection factorisation of rational isometries (Cartan-Dieudonne style induction on an orthogonal basis, at most 2n reflections),
 * spinor norms, Clifford/Lipschitz group recognition for arbitrary Clifford elements, and the Brauer class of Clifford algebras
 * via the exact isomorphism Cl(<a,b> + q') = (a,b) tensor Cl(-ab q').
 */
public final class OrthogonalGroupTools {
    private OrthogonalGroupTools() {}

    static void requireNondegenerate(QuadraticSpaceElement.Space s) { if(s.rank()!=s.dimension()) throw MathFailure.undefined("A nondegenerate quadratic space is required"); }
    public static boolean isIsometry(QuadraticSpaceElement.Space s,RationalMatrix a) {
        if(a.rows()!=s.dimension()||a.columns()!=s.dimension()) return false;
        return a.transpose().multiply(s.gram()).multiply(a).equals(s.gram());
    }
    static RationalMatrix reflection(QuadraticSpaceElement.Space s,RationalVector r) {
        int n=s.dimension(); Rational q=s.bilinear(r,r); if(q.signum()==0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Isotropic reflection vector");
        RationalVector br=s.gram().multiply(r); Rational[][] m=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=(i==j?Rational.ONE:Rational.ZERO).subtract(Rational.of(2).multiply(r.get(i)).multiply(br.get(j)).divide(q));
        return new RationalMatrix(m);
    }
    /** Anisotropic vectors r_1..r_k (k<=2n) with a = s_{r_1} ... s_{r_k}; the product is re-multiplied and checked. */
    public static List<RationalVector> reflectionFactorization(QuadraticSpaceElement.Space s,RationalMatrix a) {
        requireNondegenerate(s); if(!isIsometry(s,a)) throw MathFailure.undefined("Matrix is not an isometry of the quadratic space");
        int n=s.dimension(); RationalMatrix p=s.diagonalizingBasis(); RationalMatrix cur=a; List<RationalVector> applied=new ArrayList<>();
        for(int k=0;k<n;k++) {
            RationalVector x=p.column(k),ax=cur.multiply(x); if(ax.equals(x)) continue;
            RationalVector diff=ax.add(x.scale(Rational.of(-1)));
            if(s.bilinear(diff,diff).signum()!=0) { cur=reflection(s,diff).multiply(cur); applied.add(diff); }
            else { RationalVector sum=ax.add(x); cur=reflection(s,sum).multiply(cur); applied.add(sum); cur=reflection(s,x).multiply(cur); applied.add(x); }
            if(!cur.multiply(x).equals(x)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Reflection step failed to fix the basis vector");
        }
        if(!cur.equals(RationalMatrix.identity(n))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Residual isometry is not the identity");
        // s_{r_m}...s_{r_1} a = 1  =>  a = s_{r_1} ... s_{r_m}
        RationalMatrix check=RationalMatrix.identity(n); for(RationalVector r:applied) check=check.multiply(reflection(s,r));
        if(!check.equals(a)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Reflection factorisation certificate failed");
        return applied;
    }
    /** Spinor norm of an isometry: product of Q(r_i) over a reflection factorisation, as a squarefree integer (well defined in Q^x/(Q^x)^2). */
    public static BigInteger spinorNorm(QuadraticSpaceElement.Space s,RationalMatrix a) {
        Rational t=Rational.ONE; for(RationalVector r:reflectionFactorization(s,a)) t=t.multiply(s.bilinear(r,r)); return QuadraticSpaceElement.squarefree(t);
    }
    /** Versor in the diagonal Clifford model Clifford(Q,D) for D = P^T B P whose twisted adjoint acts as a (in diagonal coordinates). */
    public static RationalClifford versor(QuadraticSpaceElement.Space s,RationalMatrix a) {
        RationalVector d=s.diagonal(); RationalMatrix pinv=s.diagonalizingBasis().inverse();
        RationalClifford out=RationalClifford.basis(d,0);
        for(RationalVector r:reflectionFactorization(s,a)) { RationalVector w=pinv.multiply(r); RationalClifford v=RationalClifford.basis(d,0).scale(Rational.ZERO);
            for(int i=0;i<w.dimension();i++) if(w.get(i).signum()!=0) v=v.add(RationalClifford.basis(d,1<<i).scale(w.get(i))); out=out.multiply(v); }
        return out;
    }
    /** Inverse of an arbitrary Clifford element through its faithful left-regular matrix (n<=8), or null if not invertible. */
    public static RationalClifford inverse(RationalClifford x) {
        RationalMatrix l=x.leftMatrix(); if(l.determinant().signum()==0) return null;
        int size=l.rows(); RationalVector e0=ExactLinear.unit(size,0); RationalVector col=l.inverse().multiply(e0);
        RationalClifford out=RationalClifford.basis(x.quadratic(),0).scale(Rational.ZERO);
        for(int i=0;i<size;i++) if(col.get(i).signum()!=0) out=out.add(RationalClifford.basis(x.quadratic(),i).scale(col.get(i)));
        return out;
    }
    /** Twisted adjoint matrix v -> alpha(x) v x^{-1} on the generating vectors, or null if x is not in the Clifford (Lipschitz) group. */
    public static RationalMatrix twistedAdjoint(RationalClifford x) {
        RationalVector q=x.quadratic(); for(int i=0;i<q.dimension();i++) if(q.get(i).signum()==0) throw MathFailure.undefined("Clifford group recognition needs a nondegenerate form");
        boolean even=x.odd().coordinates().isZero(),odd=x.even().coordinates().isZero(); if(!even&&!odd) return null;
        RationalClifford inv=inverse(x); if(inv==null) return null; RationalClifford ax=x.involution(); int n=q.dimension(); Rational[][] m=new Rational[n][n];
        for(int j=0;j<n;j++) { RationalClifford y=ax.multiply(RationalClifford.basis(q,1<<j)).multiply(inv); Map<Integer,Rational> c=y.coordinates().coefficients();
            for(Integer mask:c.keySet()) if(Integer.bitCount(mask)!=1&&c.get(mask).signum()!=0) return null;
            for(int i=0;i<n;i++) m[i][j]=c.getOrDefault(1<<i,Rational.ZERO); }
        return new RationalMatrix(m);
    }
    public static boolean inCliffordGroup(RationalClifford x) { return twistedAdjoint(x)!=null; }
    /** Clifford norm N(x)=reverse(x) x for x in the Clifford group (a nonzero scalar). */
    public static Rational cliffordNorm(RationalClifford x) {
        if(!inCliffordGroup(x)) throw MathFailure.undefined("Element is not in the Clifford group");
        RationalClifford n=x.reverse().multiply(x); if(!n.equals(RationalClifford.basis(x.quadratic(),0).scale(n.scalar()))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Clifford norm is not scalar");
        return n.scalar();
    }
    /** Pin(Q): Clifford-group elements with N(x)=+/-1; Spin additionally even. */
    public static boolean inPin(RationalClifford x) { if(!inCliffordGroup(x)) return false; Rational n=cliffordNorm(x); return n.equals(Rational.ONE)||n.equals(Rational.ONE.negate()); }
    public static boolean inSpin(RationalClifford x) { return inPin(x)&&x.odd().coordinates().isZero(); }

    /**
     * Local Brauer invariant (+1 split, -1 nonsplit) at place p (0 = real) of the central simple algebra attached to Cl(q):
     * Cl(q) itself for even rank, the even subalgebra Cl_0(q) for odd rank. Uses Cl(<a,b> + q') = (a,b) tensor Cl(-ab q') and
     * Cl_0(<a> + q') = Cl(-a q').
     */
    public static int cliffordBrauerInvariant(QuadraticSpaceElement.Space s,BigInteger p) {
        requireNondegenerate(s); List<Rational> a=new ArrayList<>(); for(int i=0;i<s.dimension();i++) a.add(s.diagonal().get(i));
        if(a.size()%2==1) { Rational a0=a.remove(0); List<Rational> b=new ArrayList<>(); for(Rational x:a) b.add(x.multiply(a0).negate()); a=b; }
        int inv=1;
        while(!a.isEmpty()) { Rational x=a.get(0),y=a.get(1); inv*=QuadraticSpaceElement.hilbert(x,y,p); Rational f=x.multiply(y).negate(); List<Rational> rest=new ArrayList<>(); for(int i=2;i<a.size();i++) rest.add(a.get(i).multiply(f)); a=rest; }
        return inv;
    }
    public static boolean cliffordSplit(QuadraticSpaceElement.Space s) {
        if(cliffordBrauerInvariant(s,BigInteger.ZERO)!=1) return false;
        for(BigInteger p:s.relevantPrimes()) if(cliffordBrauerInvariant(s,p)!=1) return false; return true;
    }
    /** Q-dimension of a simple module of the central simple algebra (Cl or Cl_0): 2^{m} if split, 2^{m+1} otherwise, where the algebra has dimension 2^{2m}. */
    public static int minimalModuleDimension(QuadraticSpaceElement.Space s) { int n=s.dimension(); int m=(n%2==0?n:n-1)/2; return cliffordSplit(s)?(1<<m):(1<<(m+1)); }
}
