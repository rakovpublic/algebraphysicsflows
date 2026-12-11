package mathematics.analytic;

import mathematics.calculus.Polynomial;
import mathematics.crystallography.RealRoots;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * G5: matrix-valued Laurent-polynomial loops u(z) = sum_k A_k z^k on the unit circle with entries in Q(i).
 * Unitarity is an exact Laurent identity (z^* = z^{-1} on |z|=1).  The K_1(C(S^1)) class is the winding number of
 * det u, computed exactly: with the rational parametrisation z = z0 (1+it)/(1-it) the loop p(z(t)) has real and
 * imaginary parts R(t), I(t) (positive common denominator) and wind = -Ind_{-inf}^{inf}(I/R)/2 by a Sturm-sequence
 * Cauchy index; nonvanishing on the circle is certified by gcd(R,I) having no real root.  Homotopies are certified by
 * the Rouche inequality |f - g| < |f| on the circle, proved as positivity of a real polynomial (no real roots + sign).
 */
public final class LaurentLoop implements Serializable {
    private static final long serialVersionUID=1L;
    static final RationalComplex ZERO=new RationalComplex(Rational.ZERO,Rational.ZERO),ONE=new RationalComplex(Rational.ONE,Rational.ZERO);
    final int n; final TreeMap<Integer,RationalComplex[][]> coeff=new TreeMap<>();
    public LaurentLoop(int size,Map<Integer,RationalComplex[][]> coefficients) { if(size<1||size>4) throw MathFailure.undefined("Loop size 1..4"); n=size; for(Map.Entry<Integer,RationalComplex[][]> e:coefficients.entrySet()) { if(e.getValue().length!=n) throw MathFailure.invalid("Coefficient size mismatch"); if(Math.abs(e.getKey())>40) throw MathFailure.undefined("|degree|<=40"); if(!isZero(e.getValue())) coeff.put(e.getKey(),e.getValue()); } }
    public static LaurentLoop scalar(Map<Integer,RationalComplex> c) { Map<Integer,RationalComplex[][]> m=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex> e:c.entrySet()) m.put(e.getKey(),new RationalComplex[][]{{e.getValue()}}); return new LaurentLoop(1,m); }
    public static LaurentLoop monomial(int k,RationalComplex c) { return scalar(Collections.singletonMap(k,c)); }
    public int size() { return n; }
    public Map<Integer,RationalComplex[][]> coefficients() { return Collections.unmodifiableMap(coeff); }
    static boolean isZero(RationalComplex[][] a) { for(RationalComplex[] r:a) for(RationalComplex x:r) if(!x.equals(ZERO)) return false; return true; }
    static RationalComplex[][] zero(int n) { RationalComplex[][] a=new RationalComplex[n][n]; for(RationalComplex[] r:a) Arrays.fill(r,ZERO); return a; }
    static RationalComplex[][] mul(RationalComplex[][] a,RationalComplex[][] b) { int n=a.length; RationalComplex[][] r=zero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) r[i][j]=r[i][j].add(a[i][k].multiply(b[k][j])); return r; }
    static RationalComplex[][] add(RationalComplex[][] a,RationalComplex[][] b) { int n=a.length; RationalComplex[][] r=zero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].add(b[i][j]); return r; }
    public LaurentLoop multiply(LaurentLoop o) { Map<Integer,RationalComplex[][]> m=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex[][]> a:coeff.entrySet()) for(Map.Entry<Integer,RationalComplex[][]> b:o.coeff.entrySet()) { int k=a.getKey()+b.getKey(); RationalComplex[][] p=mul(a.getValue(),b.getValue()); m.put(k,m.containsKey(k)?add(m.get(k),p):p); } return new LaurentLoop(n,m); }
    public LaurentLoop add(LaurentLoop o) { Map<Integer,RationalComplex[][]> m=new TreeMap<>(coeff); for(Map.Entry<Integer,RationalComplex[][]> b:o.coeff.entrySet()) m.put(b.getKey(),m.containsKey(b.getKey())?add(m.get(b.getKey()),b.getValue()):b.getValue()); return new LaurentLoop(n,m); }
    public LaurentLoop scale(RationalComplex q) { Map<Integer,RationalComplex[][]> m=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex[][]> e:coeff.entrySet()) { RationalComplex[][] a=zero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=e.getValue()[i][j].multiply(q); m.put(e.getKey(),a); } return new LaurentLoop(n,m); }
    /** u^*(z) = sum A_k^dagger z^{-k} (adjoint on the circle). */
    public LaurentLoop adjoint() { Map<Integer,RationalComplex[][]> m=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex[][]> e:coeff.entrySet()) { RationalComplex[][] a=zero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=e.getValue()[j][i].conjugate(); m.put(-e.getKey(),a); } return new LaurentLoop(n,m); }
    public boolean isIdentity() { if(coeff.size()!=1||!coeff.containsKey(0)) return false; RationalComplex[][] a=coeff.get(0); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!a[i][j].equals(i==j?ONE:ZERO)) return false; return true; }
    /** Exact unitarity u^* u = u u^* = 1 on the circle. */
    public boolean isUnitary() { return adjoint().multiply(this).isIdentity()&&multiply(adjoint()).isIdentity(); }
    /** det u as a scalar Laurent polynomial (exponent -> coefficient). */
    public SortedMap<Integer,RationalComplex> determinant() { return det(this); }
    static SortedMap<Integer,RationalComplex> det(LaurentLoop u) { if(u.n==1) { TreeMap<Integer,RationalComplex> m=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex[][]> e:u.coeff.entrySet()) m.put(e.getKey(),e.getValue()[0][0]); return m; }
        // Laplace expansion along row 0 with scalar loops
        TreeMap<Integer,RationalComplex> s=new TreeMap<>(); for(int j=0;j<u.n;j++) { Map<Integer,RationalComplex> entry=new TreeMap<>(); Map<Integer,RationalComplex[][]> minor=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex[][]> e:u.coeff.entrySet()) { if(!e.getValue()[0][j].equals(ZERO)) entry.put(e.getKey(),e.getValue()[0][j]); RationalComplex[][] mm=new RationalComplex[u.n-1][u.n-1]; for(int r=1;r<u.n;r++) for(int c=0,cc=0;c<u.n;c++) if(c!=j) mm[r-1][cc++]=e.getValue()[r][c]; minor.put(e.getKey(),mm); }
            if(entry.isEmpty()) continue; LaurentLoop prod=scalar(entry).multiply(scalar(det(new LaurentLoop(u.n-1,minor)))); for(Map.Entry<Integer,RationalComplex[][]> e:prod.coeff.entrySet()) { RationalComplex v=e.getValue()[0][0]; if(j%2==1) v=v.negate(); RationalComplex t=s.getOrDefault(e.getKey(),ZERO).add(v); if(t.equals(ZERO)) s.remove(e.getKey()); else s.put(e.getKey(),t); } }
        return s; }
    // ------------------------------------------------------------------ winding numbers
    static final RationalComplex[] ROTATIONS={ONE,new RationalComplex(Rational.ZERO,Rational.ONE),new RationalComplex(Rational.of(3,5),Rational.of(4,5)),new RationalComplex(Rational.of(5,13),Rational.of(12,13)),new RationalComplex(Rational.of(8,17),Rational.of(15,17)),new RationalComplex(Rational.of(-7,25),Rational.of(24,25))};
    /** Complex polynomial in t as (re[], im[]) coefficient lists. */
    static Polynomial[] parametrise(SortedMap<Integer,RationalComplex> f,RationalComplex z0) {
        int lo=f.firstKey(),hi=f.lastKey(),D=hi-lo; // f = z^lo p(z), deg p = D; p(z(t)) (1-it)^D (1+it)^D / (1+t^2)^D
        RationalComplex[] acc=new RationalComplex[2*D+1]; Arrays.fill(acc,ZERO); RationalComplex zp=ONE; RationalComplex[] onePlus={ONE,new RationalComplex(Rational.ZERO,Rational.ONE)},oneMinus={ONE,new RationalComplex(Rational.ZERO,Rational.ONE.negate())};
        for(int k=0;k<=D;k++) { RationalComplex c=f.getOrDefault(lo+k,ZERO).multiply(zp); zp=zp.multiply(z0); if(c.equals(ZERO)) continue; RationalComplex[] p=new RationalComplex[]{c}; for(int i=0;i<k+D;i++) p=cmul(p,onePlus); for(int i=0;i<D-k;i++) p=cmul(p,oneMinus); for(int i=0;i<p.length;i++) acc[i]=acc[i].add(p[i]); }
        Rational[] re=new Rational[acc.length],im=new Rational[acc.length]; for(int i=0;i<acc.length;i++) { re[i]=acc[i].real; im[i]=acc[i].imaginary; } return new Polynomial[]{new Polynomial(re),new Polynomial(im)}; }
    /** Parametrisation including the z^lo factor: f(z(t)) = P(t)/(1+t^2)^(D+|lo|), returned as (Re P, Im P, total half-degree). */
    static Object[] parametriseFull(SortedMap<Integer,RationalComplex> f,RationalComplex z0) { Polynomial[] p=parametrise(f,z0); int lo=f.firstKey(),D=f.lastKey()-lo;
        RationalComplex[] acc=new RationalComplex[Math.max(p[0].degree(),p[1].degree())+1]; for(int i=0;i<acc.length;i++) acc[i]=new RationalComplex(p[0].coefficient(i),p[1].coefficient(i));
        RationalComplex zl=ONE; RationalComplex z0i=ONE.divide(z0); for(int i=0;i<Math.abs(lo);i++) zl=zl.multiply(lo<0?z0i:z0); acc=cmul(acc,new RationalComplex[]{zl});
        RationalComplex[] f1=lo<0?new RationalComplex[]{ONE,new RationalComplex(Rational.ZERO,Rational.ONE.negate())}:new RationalComplex[]{ONE,new RationalComplex(Rational.ZERO,Rational.ONE)}; for(int i=0;i<2*Math.abs(lo);i++) acc=cmul(acc,f1);
        Rational[] re=new Rational[acc.length],im=new Rational[acc.length]; for(int i=0;i<acc.length;i++) { re[i]=acc[i].real; im[i]=acc[i].imaginary; } return new Object[]{new Polynomial(re),new Polynomial(im),D+Math.abs(lo)}; }
    static RationalComplex[] cmul(RationalComplex[] a,RationalComplex[] b) { RationalComplex[] r=new RationalComplex[a.length+b.length-1]; Arrays.fill(r,ZERO); for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) r[i+j]=r[i+j].add(a[i].multiply(b[j])); return r; }
    /** Cauchy index of g/f over the real line from the Sturm sequence f, g, -rem, ...: V(-inf) - V(+inf). */
    public static int cauchyIndex(Polynomial g,Polynomial f) { List<Polynomial> seq=new ArrayList<>(); seq.add(f); seq.add(g); while(true) { Polynomial a=seq.get(seq.size()-2),b=seq.get(seq.size()-1); if(b.degree()<0) { seq.remove(seq.size()-1); break; } Polynomial r=a.remainder(b); if(r.degree()<0) break; seq.add(r.negate()); }
        return variations(seq,-1)-variations(seq,1); }
    static int variations(List<Polynomial> seq,int end) { int v=0,last=0; for(Polynomial p:seq) { if(p.degree()<0) continue; int s=p.coefficient(p.degree()).signum(); if(end<0&&p.degree()%2==1) s=-s; if(s==0) continue; if(last!=0&&s!=last) v++; last=s; } return v; }
    /** Exact winding number of a scalar Laurent polynomial around 0 on |z|=1; fails if it vanishes on the circle. */
    public static int winding(SortedMap<Integer,RationalComplex> f) {
        if(f.isEmpty()) throw MathFailure.undefined("Zero loop has no winding number"); if(f.size()==1) return f.firstKey();
        for(RationalComplex z0:ROTATIONS) { Polynomial[] ri=parametrise(f,z0); Polynomial R=ri[0],I=ri[1];
            Polynomial g=R.gcd(I); if(g.degree()>0&&new RealRoots(g,Rational.of(1,1000)).realRootCount()>0) throw MathFailure.undefined("Loop vanishes on the unit circle");
            // the point t=infinity (z=-z0) must not vanish either
            int D=f.lastKey()-f.firstKey(); if(R.degree()<2*D&&I.degree()<2*D) throw MathFailure.undefined("Loop vanishes on the unit circle at z=-z0");
            if(R.degree()<I.degree()) continue; return f.firstKey()-cauchyIndex(I,R)/2; }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No admissible base point for the rational parametrisation");
    }
    public int windingOfDeterminant() { return winding(determinant()); }
    /**
     * Rouche certificate: |f - g| < |f| or |f - g| < |g| on the whole circle (so f + s(g-f) never vanishes, s in [0,1]).  Proved by
     * showing that the real Laurent polynomial h = f^*f - (f-g)^*(f-g) has positive parametrised numerator.
     */
    public static boolean roucheCertificate(SortedMap<Integer,RationalComplex> f,SortedMap<Integer,RationalComplex> g) { return dominates(f,g)||dominates(g,f); }
    /** |f - g| < |f| on the circle. */
    static boolean dominates(SortedMap<Integer,RationalComplex> f,SortedMap<Integer,RationalComplex> g) {
        LaurentLoop F=scalar(f),G=scalar(g),Dd=F.add(G.scale(ONE.negate())); LaurentLoop h=F.adjoint().multiply(F).add(Dd.adjoint().multiply(Dd).scale(ONE.negate())); SortedMap<Integer,RationalComplex> hs=det(h);
        if(hs.isEmpty()) return false; Object[] pr=parametriseFull(hs,ONE); Polynomial R=(Polynomial)pr[0],I=(Polynomial)pr[1]; int half=(Integer)pr[2];
        if(I.degree()>=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"|f|^2-|f-g|^2 is not real on the circle");
        if(R.degree()<0||new RealRoots(R,Rational.of(1,1000)).realRootCount()>0) return false; return R.evaluate(Rational.ZERO).signum()>0&&R.degree()==2*half&&R.coefficient(R.degree()).signum()>0; }
    /**
     * Index of the Toeplitz operator T_u: if a Rouche certificate connects u to c z^w (w = winding) the index equals
     * index(T_{z^w}) = -w computed exactly in the Fock representation; status CERTIFIED_WITH_HYPOTHESES (homotopy
     * invariance of the Fredholm index).  Otherwise the Gohberg-Krein theorem is recorded as the hypothesis.
     */
    public static Object[] toeplitzIndex(SortedMap<Integer,RationalComplex> u) { int w=winding(u); int[] mono=w>=0?ToeplitzAlgebra.monomialIndex(w,0):ToeplitzAlgebra.monomialIndex(0,-w);
        List<RationalComplex> cands=new ArrayList<>(); if(u.containsKey(w)) cands.add(u.get(w)); cands.add(u.get(u.firstKey())); cands.add(u.get(u.lastKey()));
        for(RationalComplex c:cands) if(roucheCertificate(u,new TreeMap<>(Collections.singletonMap(w,c)))) return new Object[]{mono[2],Evidence.of(MathStatus.CERTIFIED_WITH_HYPOTHESES,"Toeplitz index").certificate("Rouche homotopy u ~ "+c+" z^"+w+" within invertible loops").certificate("exact Fock index of T_{z^"+w+"} = "+mono[2]).hypothesis("homotopy invariance of the Fredholm index")};
        return new Object[]{-w,Evidence.of(MathStatus.CERTIFIED_WITH_HYPOTHESES,"Toeplitz index").certificate("exact winding number "+w).hypothesis("Gohberg-Krein: index T_u = -wind(u)")}; }
}
