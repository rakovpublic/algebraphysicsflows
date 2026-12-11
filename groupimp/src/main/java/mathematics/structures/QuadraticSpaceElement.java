package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Vector in a rational quadratic space (Q^n, B) with B an arbitrary symmetric (possibly non-diagonal, possibly degenerate)
 * Gram matrix, Q(v)=B(v,v).  Exact congruence diagonalisation P^T B P = D, reflections, rank/signature/discriminant,
 * Hilbert symbols and Hasse invariants at every place, the Hasse-Minkowski isometry classification and isotropy test
 * over Q, and the bridge v -> Cl(D) (existing diagonal Clifford carrier) through the diagonalising basis.
 */
public final class QuadraticSpaceElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=12;
    public static final class Space implements Serializable {
        private static final long serialVersionUID=1L;
        final RationalMatrix gram; final int n; final RationalMatrix p; final Rational[] diag;
        public Space(RationalMatrix b) {
            n=b.rows(); if(n<1||n!=b.columns()) throw MathFailure.invalid("Gram matrix must be square"); if(n>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Quadratic spaces support dimension<=12");
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!b.get(i,j).equals(b.get(j,i))) throw MathFailure.invalid("Gram matrix must be symmetric");
            gram=b; Rational[][] a=arr(b),pp=arr(RationalMatrix.identity(n));
            for(int k=0;k<n;k++) {
                int piv=-1; for(int i=k;i<n;i++) if(a[i][i].signum()!=0) { piv=i; break; }
                if(piv<0) { int ii=-1,jj=-1; search: for(int i=k;i<n;i++) for(int j=i+1;j<n;j++) if(a[i][j].signum()!=0) { ii=i; jj=j; break search; }
                    if(ii<0) break; addTo(a,pp,ii,jj,Rational.ONE); piv=ii; }
                swap(a,pp,k,piv);
                for(int i=k+1;i<n;i++) if(a[i][k].signum()!=0) addTo(a,pp,i,k,a[i][k].divide(a[k][k]).negate());
            }
            p=new RationalMatrix(pp); diag=new Rational[n]; for(int i=0;i<n;i++) diag[i]=a[i][i];
            RationalMatrix check=p.transpose().multiply(b).multiply(p); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!check.get(i,j).equals(i==j?diag[i]:Rational.ZERO)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Diagonalisation certificate failed");
        }
        static Rational[][] arr(RationalMatrix m) { Rational[][] a=new Rational[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) a[i][j]=m.get(i,j); return a; }
        /** e_i <- e_i + c e_j (congruence on a, column operation on P). */
        static void addTo(Rational[][] a,Rational[][] p,int i,int j,Rational c) { int n=a.length; for(int r=0;r<n;r++) a[r][i]=a[r][i].add(c.multiply(a[r][j])); for(int r=0;r<n;r++) a[i][r]=a[i][r].add(c.multiply(a[j][r])); for(int r=0;r<n;r++) p[r][i]=p[r][i].add(c.multiply(p[r][j])); }
        static void swap(Rational[][] a,Rational[][] p,int i,int j) { if(i==j) return; Rational[] t=a[i]; a[i]=a[j]; a[j]=t; for(Rational[] r:a) { Rational x=r[i]; r[i]=r[j]; r[j]=x; } for(Rational[] r:p) { Rational x=r[i]; r[i]=r[j]; r[j]=x; } }
        public int dimension() { return n; }
        public RationalMatrix gram() { return gram; }
        public RationalMatrix diagonalizingBasis() { return p; }
        public RationalVector diagonal() { return new RationalVector(diag.clone()); }
        public Rational bilinear(RationalVector u,RationalVector v) { return u.dot(gram.multiply(v)); }
        List<Rational> nondegenerate() { List<Rational> o=new ArrayList<>(); for(Rational d:diag) if(d.signum()!=0) o.add(d); return o; }
        public int rank() { return nondegenerate().size(); }
        public int[] signature() { int pos=0,neg=0; for(Rational d:diag) { if(d.signum()>0) pos++; if(d.signum()<0) neg++; } return new int[]{pos,neg,n-pos-neg}; }
        /** Squarefree representative of the discriminant of the nondegenerate part (1 for rank 0). */
        public BigInteger discriminant() { Rational d=Rational.ONE; for(Rational x:nondegenerate()) d=d.multiply(x); return squarefree(d); }
        /** Hasse invariant prod_{i<j} (a_i,a_j)_p of the nondegenerate part; p=0 denotes the real place. */
        public int hasse(BigInteger p) { List<Rational> a=nondegenerate(); int e=1; for(int i=0;i<a.size();i++) for(int j=i+1;j<a.size();j++) e*=hilbert(a.get(i),a.get(j),p); return e; }
        Set<BigInteger> relevantPrimes() { Set<BigInteger> s=new TreeSet<>(); s.add(BigInteger.valueOf(2)); for(Rational x:nondegenerate()) { s.addAll(primeFactors(x.numerator().abs())); s.addAll(primeFactors(x.denominator())); } return s; }
        /** Hasse-Minkowski: isometric iff equal dimension, radical dimension, rank, signature, discriminant class and Hasse invariants at all places. */
        public boolean isometric(Space o) { if(n!=o.n||rank()!=o.rank()) return false; if(!Arrays.equals(signature(),o.signature())) return false; if(!discriminant().equals(o.discriminant())) return false;
            Set<BigInteger> ps=new TreeSet<>(relevantPrimes()); ps.addAll(o.relevantPrimes()); for(BigInteger q:ps) if(hasse(q)!=o.hasse(q)) return false; return true; }
        /** Isotropy over Q by the local criteria (Serre, Course in Arithmetic IV.2) and Hasse-Minkowski. */
        public boolean isotropic() { if(rank()<n) return true; int r=n; int[] sg=signature(); boolean indefinite=sg[0]>0&&sg[1]>0; if(!indefinite) return false;
            if(r==1) return false; Rational d=Rational.ONE; for(Rational x:diag) d=d.multiply(x);
            if(r==2) return isRationalSquare(d.negate());
            Set<BigInteger> ps=relevantPrimes();
            if(r==3) { for(BigInteger q:ps) if(hasse(q)!=hilbert(Rational.of(-1),d.negate(),q)) return false; return true; }
            if(r==4) { for(BigInteger q:ps) if(isLocalSquare(d,q)&&hasse(q)!=hilbert(Rational.of(-1),Rational.of(-1),q)) return false; return true; }
            return true; }
        @Override public boolean equals(Object o) { return o instanceof Space&&gram.equals(((Space)o).gram); }
        @Override public int hashCode() { return gram.hashCode(); }
    }
    // ---------- local arithmetic ----------
    static BigInteger squarefree(Rational d) { if(d.signum()==0) return BigInteger.ZERO; BigInteger x=d.numerator().multiply(d.denominator()); int sg=x.signum(); x=x.abs(); BigInteger out=BigInteger.ONE; for(BigInteger p:primeFactors(x)) { int v=0; while(x.mod(p).signum()==0) { x=x.divide(p); v++; } if(v%2==1) out=out.multiply(p); } return sg<0?out.negate():out; }
    static List<BigInteger> primeFactors(BigInteger x) { List<BigInteger> o=new ArrayList<>(); if(x.bitLength()>62) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Factorisation of large entries is not supported"); long v=x.longValueExact(); for(long p=2;p*p<=v;p++) if(v%p==0) { o.add(BigInteger.valueOf(p)); while(v%p==0) v/=p; } if(v>1) o.add(BigInteger.valueOf(v)); return o; }
    static int valuation(BigInteger x,BigInteger p) { int v=0; while(x.mod(p).signum()==0) { x=x.divide(p); v++; } return v; }
    /** Hilbert symbol (a,b)_p for nonzero rationals; p=0 is the real place. */
    public static int hilbert(Rational a,Rational b,BigInteger p) {
        if(a.signum()==0||b.signum()==0) throw MathFailure.undefined("Hilbert symbol needs nonzero arguments");
        if(p.signum()==0) return a.signum()<0&&b.signum()<0?-1:1;
        BigInteger A=a.numerator().multiply(a.denominator()),B=b.numerator().multiply(b.denominator()); // same square classes
        int al=valuation(A.abs(),p),be=valuation(B.abs(),p); BigInteger u=A.divide(p.pow(al)),v=B.divide(p.pow(be));
        if(p.equals(BigInteger.valueOf(2))) { int eu=eps(u),ev=eps(v),wu=omega(u),wv=omega(v); return ((eu*ev+al*wv+be*wu)%2==0)?1:-1; }
        int e=(al*be*((p.intValueExact()-1)/2))%2==0?1:-1; return e*pow(legendre(u,p),be)*pow(legendre(v,p),al);
    }
    static int pow(int s,int k) { return (k%2==0)?1:s; }
    static int eps(BigInteger u) { return u.subtract(BigInteger.ONE).shiftRight(1).mod(BigInteger.valueOf(2)).intValue(); }
    static int omega(BigInteger u) { return u.multiply(u).subtract(BigInteger.ONE).shiftRight(3).mod(BigInteger.valueOf(2)).intValue(); }
    static int legendre(BigInteger u,BigInteger p) { BigInteger r=u.mod(p).modPow(p.subtract(BigInteger.ONE).shiftRight(1),p); return r.equals(BigInteger.ONE)?1:-1; }
    static boolean isRationalSquare(Rational q) { return NumberFieldElement.isSquare(q); }
    static boolean isLocalSquare(Rational d,BigInteger p) { if(p.signum()==0) return d.signum()>0; BigInteger D=d.numerator().multiply(d.denominator()); int v=valuation(D.abs(),p); if(v%2!=0) return false; BigInteger u=D.divide(p.pow(v));
        if(p.equals(BigInteger.valueOf(2))) return u.mod(BigInteger.valueOf(8)).equals(BigInteger.ONE); return legendre(u,p)==1; }

    private final Space space; private final RationalVector v;
    public QuadraticSpaceElement(Space s,RationalVector v) { space=Objects.requireNonNull(s); this.v=Objects.requireNonNull(v); if(v.dimension()!=s.n) throw MathFailure.invalid("Vector dimension must match the quadratic space"); }
    public Space space() { return space; }
    public RationalVector vector() { return v; }
    private void same(QuadraticSpaceElement b) { if(!space.equals(b.space)) throw MathFailure.undefined("Different quadratic spaces"); }
    public QuadraticSpaceElement add(QuadraticSpaceElement b) { same(b); return new QuadraticSpaceElement(space,v.add(b.v)); }
    public QuadraticSpaceElement scale(Rational q) { return new QuadraticSpaceElement(space,v.scale(q)); }
    public Rational norm() { return space.bilinear(v,v); }
    public Rational bilinear(QuadraticSpaceElement b) { same(b); return space.bilinear(v,b.v); }
    /** Reflection s_u(x) = x - 2 B(u,x)/B(u,u) u (u anisotropic). */
    public QuadraticSpaceElement reflect(QuadraticSpaceElement x) { same(x); Rational q=norm(); if(q.signum()==0) throw MathFailure.undefined("Reflection needs an anisotropic vector"); return new QuadraticSpaceElement(space,x.v.add(v.scale(Rational.of(-2).multiply(space.bilinear(v,x.v)).divide(q)))); }
    /** Image in Cl(D): coordinates w = P^{-1} v in the diagonalising basis, so (image)^2 = Q(v). */
    public RationalClifford cliffordImage() { RationalVector w=space.p.inverse().multiply(v); RationalVector q=space.diagonal(); RationalClifford s=RationalClifford.basis(q,0).scale(Rational.ZERO); for(int i=0;i<space.n;i++) if(w.get(i).signum()!=0) s=s.add(RationalClifford.basis(q,1<<i).scale(w.get(i))); return s; }
    @Override public boolean equals(Object o) { return o instanceof QuadraticSpaceElement&&space.equals(((QuadraticSpaceElement)o).space)&&v.equals(((QuadraticSpaceElement)o).v); }
    @Override public int hashCode() { return Objects.hash(space,v); }
    @Override public String toString() { return "Quadratic"+v; }
}
