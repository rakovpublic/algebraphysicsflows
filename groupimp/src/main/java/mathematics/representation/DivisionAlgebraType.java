package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Exact classification of a finite-dimensional associative algebra D of rational matrices containing the identity
 * (typically an endomorphism algebra End(M) of a module) as one of the real-type division algebras.
 *
 * <p>Rules (all exact): dim 1 gives REAL. Dim 2: D=Q[u] with (u-t)^2=c for t=alpha/2 from u^2=alpha u+beta;
 * c&lt;0 gives COMPLEX (D tensor R = C), c a nonzero rational square means D has zero divisors (NOT_DIVISION), c&gt;0
 * non-square gives a real quadratic field (REAL_SPLIT: a Q-division algebra splitting over R). Dim 4 noncommutative:
 * a pure element u (u^2=a scalar) and v anticommuting with u (v^2=b scalar) present D as the quaternion algebra (a,b);
 * a&lt;0 and b&lt;0 gives QUATERNIONIC (D tensor R = H); otherwise D tensor R = M2(R) (REAL_SPLIT), and if a or b is a
 * rational square D has zero divisors (NOT_DIVISION). Other dimensions are reported as UNDETERMINED.</p>
 */
public final class DivisionAlgebraType implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Type { REAL, COMPLEX, QUATERNIONIC, REAL_SPLIT, NOT_DIVISION, UNDETERMINED }
    public final Type type; public final int dimension; public final Rational a,b;
    private DivisionAlgebraType(Type t,int d,Rational a,Rational b) { type=t; dimension=d; this.a=a; this.b=b; }
    @Override public String toString() { return type+"(dim "+dimension+(a==null?"":", a="+a)+(b==null?"":", b="+b)+")"; }

    public static DivisionAlgebraType classify(List<RationalMatrix> basis) {
        if(basis.isEmpty()) throw MathFailure.invalid("Empty algebra");
        int k=basis.get(0).rows(); RationalMatrix id=RationalMatrix.identity(k); int d=basis.size();
        Echelon e=new Echelon(k*k); for(RationalMatrix x:basis) e.add(Echelon.flatten(x));
        if(e.dimension()!=d) throw MathFailure.invalid("Basis is linearly dependent");
        if(!e.contains(Echelon.flatten(id))) throw MathFailure.invalid("Algebra must contain the identity");
        if(d==1) return new DivisionAlgebraType(Type.REAL,1,null,null);
        RationalMatrix u=null; for(RationalMatrix x:basis) if(!isScalar(x)) { u=x; break; }
        if(d==2) {
            Rational[] c=quadratic(u,id); if(c==null) return new DivisionAlgebraType(Type.UNDETERMINED,2,null,null);
            Rational t=c[0].divide(Rational.of(2)); Rational disc=c[1].add(t.multiply(t));
            if(disc.signum()<0) return new DivisionAlgebraType(Type.COMPLEX,2,disc,null);
            if(disc.signum()==0||isSquare(disc)) return new DivisionAlgebraType(Type.NOT_DIVISION,2,disc,null);
            return new DivisionAlgebraType(Type.REAL_SPLIT,2,disc,null);
        }
        if(d==4) {
            boolean commutative=true; for(RationalMatrix x:basis) for(RationalMatrix y:basis) if(!x.multiply(y).equals(y.multiply(x))) commutative=false;
            if(commutative) return new DivisionAlgebraType(Type.UNDETERMINED,4,null,null);
            RationalMatrix pu=null; Rational aa=null;
            for(RationalMatrix x:basis) { if(isScalar(x)) continue; Rational[] c=quadratic(x,id); if(c==null) continue; Rational t=c[0].divide(Rational.of(2)); pu=x.subtract(id.scale(t)); aa=c[1].add(t.multiply(t)); break; }
            if(pu==null) return new DivisionAlgebraType(Type.UNDETERMINED,4,null,null);
            // v in D with v u + u v = 0
            SparseRationalSystem s=new SparseRationalSystem(d); List<RationalMatrix> anti=new ArrayList<>(); for(RationalMatrix x:basis) anti.add(x.multiply(pu).add(pu.multiply(x)));
            for(int i=0;i<k;i++) for(int j=0;j<k;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int t=0;t<d;t++) if(anti.get(t).get(i,j).signum()!=0) eq.put(t,anti.get(t).get(i,j)); if(!eq.isEmpty()) s.add(eq); }
            List<RationalVector> sol=s.nullspace(); if(sol.isEmpty()) return new DivisionAlgebraType(Type.UNDETERMINED,4,aa,null);
            RationalMatrix v=NonAssociativeBimodule.zero(k); for(int t=0;t<d;t++) v=v.add(basis.get(t).scale(sol.get(0).get(t)));
            RationalMatrix v2=v.multiply(v); if(!isScalar(v2)) return new DivisionAlgebraType(Type.UNDETERMINED,4,aa,null);
            Rational bb=v2.get(0,0);
            if(aa.signum()==0||bb.signum()==0||isSquare(aa)||isSquare(bb)) return new DivisionAlgebraType(Type.NOT_DIVISION,4,aa,bb);
            if(aa.signum()<0&&bb.signum()<0) return new DivisionAlgebraType(Type.QUATERNIONIC,4,aa,bb);
            return new DivisionAlgebraType(Type.REAL_SPLIT,4,aa,bb);
        }
        return new DivisionAlgebraType(Type.UNDETERMINED,d,null,null);
    }
    static boolean isScalar(RationalMatrix x) { int k=x.rows(); for(int i=0;i<k;i++) for(int j=0;j<k;j++) if(i!=j&&x.get(i,j).signum()!=0||x.get(i,i).compareTo(x.get(0,0))!=0) return false; return true; }
    /** {alpha,beta} with x^2 = alpha x + beta I, or null if x has no quadratic relation. */
    static Rational[] quadratic(RationalMatrix x,RationalMatrix id) {
        RationalMatrix x2=x.multiply(x); int k=x.rows(); int p=-1,q=-1;
        // choose an off-scalar entry of x to solve for alpha
        for(int i=0;i<k&&p<0;i++) for(int j=0;j<k;j++) { Rational v=i==j?x.get(i,i).subtract(x.get(0,0)):x.get(i,j); if(v.signum()!=0) { p=i; q=j; break; } }
        if(p<0) return null;
        Rational alpha=p==q?x2.get(p,p).subtract(x2.get(0,0)).divide(x.get(p,p).subtract(x.get(0,0))):x2.get(p,q).divide(x.get(p,q));
        Rational beta=x2.get(0,0).subtract(alpha.multiply(x.get(0,0)));
        if(!x2.equals(x.scale(alpha).add(id.scale(beta)))) return null;
        return new Rational[]{alpha,beta};
    }
    static boolean isSquare(Rational r) { if(r.signum()<0) return false; java.math.BigInteger n=r.numerator(),d=r.denominator(); java.math.BigInteger sn=n.sqrt(),sd=d.sqrt(); return sn.multiply(sn).equals(n)&&sd.multiply(sd).equals(d); }
}
