package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/** Package-internal exact helpers for crystallography (Rational/BigInteger only; no floating point). */
final class Cx {
    private Cx() { }
    static final int MAX_ENUMERATION=2_000_000;
    static Rational abs(Rational x) { return x.signum()<0?x.negate():x; }
    static Rational q(long v) { return Rational.of(v); }
    static Rational q(long n,long d) { return Rational.of(n,d); }
    static Rational[][] zeros(int r,int c) { Rational[][] m=new Rational[r][c]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO); return m; }
    static Rational[][] id(int n) { Rational[][] m=zeros(n,n); for(int i=0;i<n;i++) m[i][i]=Rational.ONE; return m; }
    static Rational[][] copy(Rational[][] a) { Rational[][] m=new Rational[a.length][]; for(int i=0;i<a.length;i++) m[i]=a[i].clone(); return m; }
    static Rational[][] mul(Rational[][] a,Rational[][] b) {
        if(a.length==0 || a[0].length!=b.length) throw MathFailure.invalid("matrix shape mismatch");
        Rational[][] m=zeros(a.length,b[0].length);
        for(int i=0;i<a.length;i++) for(int k=0;k<b.length;k++) { Rational x=a[i][k]; if(x.signum()==0) continue; for(int j=0;j<b[0].length;j++) m[i][j]=m[i][j].add(x.multiply(b[k][j])); }
        return m;
    }
    static Rational[] mul(Rational[][] a,Rational[] v) { if(a[0].length!=v.length) throw MathFailure.invalid("matrix/vector shape mismatch");
        Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) { Rational s=Rational.ZERO; for(int j=0;j<v.length;j++) s=s.add(a[i][j].multiply(v[j])); r[i]=s; } return r; }
    static Rational[] rowMul(Rational[] v,Rational[][] a) { Rational[] r=new Rational[a[0].length]; for(int j=0;j<r.length;j++) { Rational s=Rational.ZERO; for(int i=0;i<v.length;i++) s=s.add(v[i].multiply(a[i][j])); r[j]=s; } return r; }
    static Rational[][] t(Rational[][] a) { Rational[][] m=new Rational[a[0].length][a.length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) m[j][i]=a[i][j]; return m; }
    static Rational[][] add(Rational[][] a,Rational[][] b) { Rational[][] m=new Rational[a.length][a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) m[i][j]=a[i][j].add(b[i][j]); return m; }
    static Rational[][] sub(Rational[][] a,Rational[][] b) { Rational[][] m=new Rational[a.length][a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) m[i][j]=a[i][j].subtract(b[i][j]); return m; }
    static Rational[][] scale(Rational[][] a,Rational s) { Rational[][] m=new Rational[a.length][a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) m[i][j]=a[i][j].multiply(s); return m; }
    static Rational[] add(Rational[] a,Rational[] b) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=a[i].add(b[i]); return r; }
    static Rational[] sub(Rational[] a,Rational[] b) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=a[i].subtract(b[i]); return r; }
    static Rational[] scale(Rational[] a,Rational s) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=a[i].multiply(s); return r; }
    static Rational dot(Rational[] a,Rational[] b) { Rational s=Rational.ZERO; for(int i=0;i<a.length;i++) s=s.add(a[i].multiply(b[i])); return s; }
    static Rational form(Rational[] a,Rational[][] g,Rational[] b) { return dot(a,mul(g,b)); }
    static Rational det(Rational[][] a) { return new RationalMatrix(a).determinant(); }
    static Rational[][] inv(Rational[][] a) { if(det(a).signum()==0) throw MathFailure.undefined("singular matrix"); return arr(new RationalMatrix(a).inverse()); }
    static Rational[][] arr(RationalMatrix m) { Rational[][] r=new Rational[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) r[i][j]=m.get(i,j); return r; }
    static Rational[] arr(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    static RationalMatrix mat(Rational[][] a) { return new RationalMatrix(copy(a)); }
    static RationalVector vec(Rational[] a) { return new RationalVector(a.clone()); }
    static boolean eq(Rational[][] a,Rational[][] b) { if(a.length!=b.length) return false; for(int i=0;i<a.length;i++) if(!Arrays.equals(a[i],b[i])) return false; return true; }
    static boolean isInteger(Rational x) { return x.denominator().equals(BigInteger.ONE); }
    static boolean isInteger(Rational[] v) { for(Rational x:v) if(!isInteger(x)) return false; return true; }
    static boolean isInteger(Rational[][] m) { for(Rational[] r:m) if(!isInteger(r)) return false; return true; }
    static BigInteger floor(Rational x) { BigInteger[] qr=x.numerator().divideAndRemainder(x.denominator()); return qr[1].signum()<0?qr[0].subtract(BigInteger.ONE):qr[0]; }
    static Rational frac(Rational x) { return x.subtract(Rational.of(floor(x))); }
    static Rational[] frac(Rational[] v) { Rational[] r=new Rational[v.length]; for(int i=0;i<v.length;i++) r[i]=frac(v[i]); return r; }
    static Rational round(Rational x) { return Rational.of(floor(x.add(Rational.of(1,2)))); }
    static BigInteger isqrt(BigInteger n) {
        if(n.signum()<0) throw MathFailure.undefined("negative square root");
        if(n.signum()==0) return n; BigInteger x=BigInteger.ONE.shiftLeft(n.bitLength()/2+1);
        while(true) { BigInteger y=x.add(n.divide(x)).shiftRight(1); if(y.compareTo(x)>=0) return x; x=y; }
    }
    /** floor(sqrt(x)) for rational x >= 0. */
    static BigInteger floorSqrt(Rational x) { return isqrt(floor(x)); }
    /** Exact rational square root when x is the square of a rational, else null. */
    static Rational exactSqrt(Rational x) {
        if(x.signum()<0) return null; BigInteger n=isqrt(x.numerator()),d=isqrt(x.denominator());
        return n.multiply(n).equals(x.numerator()) && d.multiply(d).equals(x.denominator())?new Rational(n,d):null;
    }
    static long lcm(long a,long b) { return a/BigInteger.valueOf(a).gcd(BigInteger.valueOf(b)).longValue()*b; }
    static long denominatorLcm(Rational... xs) { long l=1; for(Rational x:xs) { if(x.denominator().bitLength()>30) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"denominator exceeds supported cyclotomic order"); l=lcm(l,x.denominator().longValue()); } return l; }
    static Rational[] ints(long... v) { Rational[] r=new Rational[v.length]; for(int i=0;i<v.length;i++) r[i]=Rational.of(v[i]); return r; }
    static Rational[][] intMat(long[][] v) { Rational[][] r=new Rational[v.length][]; for(int i=0;i<v.length;i++) r[i]=ints(v[i]); return r; }
    static Rational[] col(Rational[][] m,int j) { Rational[] r=new Rational[m.length]; for(int i=0;i<m.length;i++) r[i]=m[i][j]; return r; }
    static Rational[][] cols(Rational[]... c) { Rational[][] m=new Rational[c[0].length][c.length]; for(int j=0;j<c.length;j++) for(int i=0;i<c[0].length;i++) m[i][j]=c[j][i]; return m; }
    static Rational[] cross(Rational[] a,Rational[] b) { return new Rational[]{a[1].multiply(b[2]).subtract(a[2].multiply(b[1])),a[2].multiply(b[0]).subtract(a[0].multiply(b[2])),a[0].multiply(b[1]).subtract(a[1].multiply(b[0]))}; }
    static Rational[] primitive(Rational[] v) {
        BigInteger l=BigInteger.ONE; for(Rational x:v) l=l.divide(l.gcd(x.denominator())).multiply(x.denominator());
        BigInteger g=BigInteger.ZERO; BigInteger[] n=new BigInteger[v.length];
        for(int i=0;i<v.length;i++) { n[i]=v[i].multiply(Rational.of(l)).numerator(); g=g.gcd(n[i]); }
        if(g.signum()==0) throw MathFailure.undefined("zero vector has no primitive direction");
        Rational[] r=new Rational[v.length]; for(int i=0;i<v.length;i++) r[i]=Rational.of(n[i].divide(g)); return r;
    }
    static IntegerMatrix toInt(Rational[][] m) { BigInteger[][] r=new BigInteger[m.length][m[0].length];
        for(int i=0;i<m.length;i++) for(int j=0;j<m[0].length;j++) { if(!isInteger(m[i][j])) throw MathFailure.invalid("matrix is not integral"); r[i][j]=m[i][j].numerator(); }
        return new IntegerMatrix(r); }
    static Rational[][] fromInt(IntegerMatrix m) { Rational[][] r=new Rational[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) r[i][j]=Rational.of(m.get(i,j)); return r; }
    static Rational[] fromInt(IntegerVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=Rational.of(v.get(i)); return r; }
    static IntegerVector toIntVec(Rational[] v) { BigInteger[] r=new BigInteger[v.length]; for(int i=0;i<v.length;i++) { if(!isInteger(v[i])) throw MathFailure.invalid("vector is not integral"); r[i]=v[i].numerator(); } return new IntegerVector(r); }
    static void requireSquare(Rational[][] m,int n,String what) { if(m==null || m.length!=n) throw MathFailure.invalid(what+" must be "+n+"x"+n); for(Rational[] r:m) if(r==null || r.length!=n) throw MathFailure.invalid(what+" must be "+n+"x"+n); for(Rational[] r:m) for(Rational x:r) if(x==null) throw MathFailure.invalid(what+" has null entry"); }
    static boolean symmetric(Rational[][] m) { for(int i=0;i<m.length;i++) for(int j=0;j<i;j++) if(!m[i][j].equals(m[j][i])) return false; return true; }
    /** Sylvester criterion on leading principal minors (exact) for symmetric matrices. */
    static boolean positiveDefinite(Rational[][] m) { if(!symmetric(m)) return false; for(int k=1;k<=m.length;k++) { Rational[][] s=new Rational[k][k]; for(int i=0;i<k;i++) for(int j=0;j<k;j++) s[i][j]=m[i][j]; if(det(s).signum()<=0) return false; } return true; }
    /** Exact positive semidefiniteness of a symmetric rational matrix via symmetric Gaussian elimination (LDL^T with pivoting on the diagonal). */
    static boolean positiveSemidefinite(Rational[][] input) {
        if(!symmetric(input)) return false; Rational[][] a=copy(input); int n=a.length; boolean[] done=new boolean[n];
        for(int step=0;step<n;step++) {
            int p=-1; for(int i=0;i<n;i++) if(!done[i] && a[i][i].signum()>0) { p=i; break; }
            if(p<0) { for(int i=0;i<n;i++) if(!done[i]) { if(a[i][i].signum()<0) return false; for(int j=0;j<n;j++) if(!done[j] && a[i][j].signum()!=0) return false; } return true; }
            done[p]=true; for(int i=0;i<n;i++) if(!done[i]) { Rational f=a[i][p].divide(a[p][p]); for(int j=0;j<n;j++) if(!done[j]) a[i][j]=a[i][j].subtract(f.multiply(a[p][j])); }
        }
        return true;
    }
    /** All integer x with x^T G x <= bound, using |x_i|^2 <= (G^-1)_ii * bound (Cauchy-Schwarz); deterministic, capped. */
    static List<Rational[]> shortVectors(Rational[][] g,Rational bound,boolean includeZero) {
        Rational[][] gi=inv(g); int n=g.length; BigInteger[] lim=new BigInteger[n]; BigInteger count=BigInteger.ONE;
        for(int i=0;i<n;i++) { lim[i]=floorSqrt(gi[i][i].multiply(bound)); count=count.multiply(lim[i].shiftLeft(1).add(BigInteger.ONE)); }
        if(count.compareTo(BigInteger.valueOf(MAX_ENUMERATION))>0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"short-vector enumeration box exceeds "+MAX_ENUMERATION+"; reduce the basis or the bound");
        List<Rational[]> out=new ArrayList<>(); long[] x=new long[n]; for(int i=0;i<n;i++) x[i]=-lim[i].longValue();
        while(true) {
            Rational[] v=new Rational[n]; boolean zero=true; for(int i=0;i<n;i++) { v[i]=Rational.of(x[i]); zero&=x[i]==0; }
            if((includeZero || !zero) && form(v,g,v).compareTo(bound)<=0) out.add(v);
            int k=0; while(k<n && x[k]==lim[k].longValue()) { x[k]=-lim[k].longValue(); k++; } if(k==n) break; x[k]++;
        }
        return out;
    }
    /** Integral row-echelon basis of the Z-span of integral rows (unimodular row operations; preserves Smith invariants). */
    static Rational[][] integerRowBasis(List<Rational[]> rows,int n) {
        List<BigInteger[]> basis=new ArrayList<>(); // basis.get(k) has leading column pivot[k]
        List<Integer> piv=new ArrayList<>();
        for(Rational[] r0:rows) { BigInteger[] r=new BigInteger[n]; for(int j=0;j<n;j++) { if(!isInteger(r0[j])) throw MathFailure.invalid("row is not integral"); r[j]=r0[j].numerator(); }
            for(int c=0;c<n;c++) { if(r[c].signum()==0) continue; int k=piv.indexOf(c);
                if(k<0) { int pos=0; while(pos<piv.size() && piv.get(pos)<c) pos++; basis.add(pos,r); piv.add(pos,c); r=null; break; }
                BigInteger[] b=basis.get(k); BigInteger[] eg=egcd(b[c],r[c]); BigInteger g=eg[0];
                BigInteger[] nb=new BigInteger[n],nr=new BigInteger[n]; BigInteger bc=b[c].divide(g),rc=r[c].divide(g);
                for(int j=0;j<n;j++) { nb[j]=eg[1].multiply(b[j]).add(eg[2].multiply(r[j])); nr[j]=rc.multiply(b[j]).subtract(bc.multiply(r[j])); }
                basis.set(k,nb); r=nr; }
        }
        Rational[][] out=new Rational[basis.size()][n]; for(int i=0;i<basis.size();i++) for(int j=0;j<n;j++) out[i][j]=Rational.of(basis.get(i)[j]); return out;
    }
    /** [g,x,y] with g = x a + y b = gcd(a,b) > 0. */
    static BigInteger[] egcd(BigInteger a,BigInteger b) {
        BigInteger x0=BigInteger.ONE,y0=BigInteger.ZERO,x1=BigInteger.ZERO,y1=BigInteger.ONE,r0=a,r1=b;
        while(r1.signum()!=0) { BigInteger q=r0.divide(r1),t=r0.subtract(q.multiply(r1)); r0=r1; r1=t; t=x0.subtract(q.multiply(x1)); x0=x1; x1=t; t=y0.subtract(q.multiply(y1)); y0=y1; y1=t; }
        if(r0.signum()<0) { r0=r0.negate(); x0=x0.negate(); y0=y0.negate(); } return new BigInteger[]{r0,x0,y0};
    }
    static String str(Rational[] v) { StringBuilder b=new StringBuilder("["); for(int i=0;i<v.length;i++) { if(i>0) b.append(", "); b.append(v[i]); } return b.append(']').toString(); }
    static String str(Rational[][] m) { StringBuilder b=new StringBuilder("["); for(int i=0;i<m.length;i++) { if(i>0) b.append(", "); b.append(str(m[i])); } return b.append(']').toString(); }
    static int hash(Rational[][] m) { int h=1; for(Rational[] r:m) h=31*h+Arrays.hashCode(r); return h; }
    static String key(Rational[] v) { return Arrays.toString(v); }
    static String key(Rational[][] m) { return Arrays.deepToString(m); }
}
