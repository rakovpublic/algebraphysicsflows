package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.ComplexRationalMatrix;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.io.Serializable;
import java.util.*;

/**
 * Complete space of admissible finite Dirac operators for finite real spectral data over Q(i).
 *
 * <p>Data: H = Q(i)^N with the standard Hermitian product; a real *-algebra A given by a real spanning set of complex
 * matrices pi(a_k) (closed under adjoint is checked); an antiunitary J = U K with U unitary (U U* = I checked), so that
 * J psi = U conj(psi); an optional grading gamma (gamma = gamma*, gamma^2 = I, [gamma, pi(a)] = 0 checked); and the
 * KO sign epsilon' for J D = epsilon' D J. The opposite action is pi°(b) = J pi(b)* J^{-1} = U pi(b)^T U*.</p>
 *
 * <p>The unknown D ranges over Hermitian N x N matrices, parametrized by N^2 real coordinates (D_kk real; for k&lt;l
 * D_kl = x + i y, D_lk = x - i y). All constraints are real-linear and imposed simultaneously: J D = epsilon' D J;
 * gamma D = -D gamma when a grading is given; and the first-order condition [[D, pi(a)], pi°(b)] = 0 for every pair of
 * spanning elements (which is the full condition by bilinearity, and covers adjoints because the span is *-closed).
 * The result is the exact basis of the real solution space, not a witness. Order zero [pi(a), pi°(b)] = 0, J^2 = epsilon
 * and J gamma = epsilon'' gamma J are computed and reported; they are not assumed. Existence of J and of admissible D
 * does not by itself make a complete real spectral triple (no orientability/Poincare-duality axiom is checked).</p>
 */
public final class FiniteDiracModuli implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_N=48;
    public final int n;
    public final boolean starClosed, orderZero, unitary;
    public final Integer epsilon, epsilonDoublePrime; // null when J^2 (resp. J gamma) is not +-1 times identity (resp. +-gamma J)
    public final int epsilonPrime;
    public final boolean graded;
    public final List<ComplexRationalMatrix> solutionBasis;
    public final int equationRank;
    private FiniteDiracModuli(int n,boolean star,boolean oz,boolean unitary,Integer eps,Integer eps2,int epsP,boolean graded,List<ComplexRationalMatrix> basis,int rank) {
        this.n=n; starClosed=star; orderZero=oz; this.unitary=unitary; epsilon=eps; epsilonDoublePrime=eps2; epsilonPrime=epsP; this.graded=graded; solutionBasis=Collections.unmodifiableList(basis); equationRank=rank;
    }
    private List<ComplexRationalMatrix> algebra; private ComplexRationalMatrix u,grading;
    public int dimension() { return solutionBasis.size(); }
    public List<ComplexRationalMatrix> algebra() { return algebra; } public ComplexRationalMatrix realStructure() { return u; } public ComplexRationalMatrix grading() { return grading; }
    /** Independent re-verification of every basis element against the full axioms with the stored data. */
    public boolean recheckBasis() { for(ComplexRationalMatrix d:solutionBasis) if(!admissible(d,algebra,u,grading,epsilonPrime)) return false; return true; }
    /** KO dimensions mod 8 compatible with the computed signs (even dimensions need a grading). */
    public List<Integer> compatibleKODimensions() {
        int[] E={1,1,-1,-1,-1,-1,1,1},EP={1,-1,1,1,1,-1,1,1},EPP={1,0,-1,0,1,0,-1,0};
        List<Integer> out=new ArrayList<>(); if(epsilon==null) return out;
        for(int k=0;k<8;k++) { if(E[k]!=epsilon||EP[k]!=epsilonPrime) continue; boolean even=k%2==0; if(even!=graded) continue; if(even&&(epsilonDoublePrime==null||EPP[k]!=epsilonDoublePrime)) continue; out.add(k); }
        return out;
    }
    @Override public String toString() { return "FiniteDiracModuli(N="+n+", dim="+dimension()+", eps="+epsilon+", eps'="+epsilonPrime+", eps''="+epsilonDoublePrime+", orderZero="+orderZero+", KO="+compatibleKODimensions()+")"; }

    // --------------------------------------------------------------- sparse Gaussian-rational helpers
    static final class C { final Rational re,im; C(Rational re,Rational im) { this.re=re; this.im=im; } boolean zero() { return re.signum()==0&&im.signum()==0; }
        C mul(C b) { return new C(re.multiply(b.re).subtract(im.multiply(b.im)),re.multiply(b.im).add(im.multiply(b.re))); } C add(C b) { return new C(re.add(b.re),im.add(b.im)); } C neg() { return new C(re.negate(),im.negate()); } C conj() { return new C(re,im.negate()); } }
    static final C ZERO=new C(Rational.ZERO,Rational.ZERO);
    /** Sparse complex matrix: per-row and per-column nonzero lists. */
    static final class SM { final int n; final C[][] a; final List<List<Integer>> rowNz=new ArrayList<>(),colNz=new ArrayList<>();
        SM(C[][] a) { this.a=a; n=a.length; for(int i=0;i<n;i++) { rowNz.add(new ArrayList<>()); colNz.add(new ArrayList<>()); } for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!a[i][j].zero()) { rowNz.get(i).add(j); colNz.get(j).add(i); } }
        static SM of(ComplexRationalMatrix m) { int n=m.rows(); C[][] a=new C[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { RationalComplex z=m.get(i,j); a[i][j]=new C(z.real,z.imaginary); } return new SM(a); }
        SM mul(SM b) { C[][] r=new C[n][n]; for(C[] row:r) Arrays.fill(row,ZERO); for(int i=0;i<n;i++) for(int k:rowNz.get(i)) for(int j:b.rowNz.get(k)) r[i][j]=r[i][j].add(a[i][k].mul(b.a[k][j])); return new SM(r); }
        SM sub(SM b) { C[][] r=new C[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].add(b.a[i][j].neg()); return new SM(r); }
        SM conj() { C[][] r=new C[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].conj(); return new SM(r); }
        SM transpose() { C[][] r=new C[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[j][i]=a[i][j]; return new SM(r); }
        SM adjoint() { return conj().transpose(); }
        boolean isZero() { for(List<Integer> r:rowNz) if(!r.isEmpty()) return false; return true; }
        boolean isScalarMultipleOfIdentity(int s) { for(int i=0;i<n;i++) for(int j=0;j<n;j++) { C z=a[i][j]; boolean ok=i==j?z.im.signum()==0&&z.re.equals(Rational.of(s)):z.zero(); if(!ok) return false; } return true; }
        boolean equalsSM(SM b) { for(int i=0;i<n;i++) for(int j=0;j<n;j++) { if(!a[i][j].re.equals(b.a[i][j].re)||!a[i][j].im.equals(b.a[i][j].im)) return false; } return true; }
        SM scale(int s) { C[][] r=new C[n][n]; C f=new C(Rational.of(s),Rational.ZERO); for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].mul(f); return new SM(r); }
    }
    /** D_kl as a list of (real unknown index, complex coefficient). */
    private static List<Object[]> entry(int k,int l,int n) {
        List<Object[]> r=new ArrayList<>();
        if(k==l) r.add(new Object[]{k*n+k,new C(Rational.ONE,Rational.ZERO)});
        else if(k<l) { r.add(new Object[]{k*n+l,new C(Rational.ONE,Rational.ZERO)}); r.add(new Object[]{l*n+k,new C(Rational.ZERO,Rational.ONE)}); }
        else { r.add(new Object[]{l*n+k,new C(Rational.ONE,Rational.ZERO)}); r.add(new Object[]{k*n+l,new C(Rational.ZERO,Rational.of(-1))}); }
        return r;
    }
    private static void accumulate(Map<Integer,C> eq,int k,int l,C coef,boolean conjugateD,int n) {
        for(Object[] t:entry(k,l,n)) { C c=(C)t[1]; if(conjugateD) c=c.conj(); eq.merge((Integer)t[0],c.mul(coef),C::add); }
    }
    private static void emit(SparseRationalSystem s,Map<Integer,C> eq) {
        Map<Integer,Rational> re=new HashMap<>(),im=new HashMap<>(); for(Map.Entry<Integer,C> e:eq.entrySet()) { if(e.getValue().re.signum()!=0) re.put(e.getKey(),e.getValue().re); if(e.getValue().im.signum()!=0) im.put(e.getKey(),e.getValue().im); }
        if(!re.isEmpty()) s.add(re); if(!im.isEmpty()) s.add(im);
    }

    public static FiniteDiracModuli solve(List<ComplexRationalMatrix> algebra,ComplexRationalMatrix u,ComplexRationalMatrix grading,int epsilonPrime) {
        if(algebra.isEmpty()) throw MathFailure.invalid("At least one algebra element is required");
        int n=u.rows(); if(n<1||n>MAX_N||u.columns()!=n) throw MathFailure.invalid("Hilbert-space dimension must be 1.."+MAX_N);
        if(epsilonPrime!=1&&epsilonPrime!=-1) throw MathFailure.invalid("epsilon' must be +1 or -1");
        List<SM> pi=new ArrayList<>(); for(ComplexRationalMatrix a:algebra) { if(a.rows()!=n||a.columns()!=n) throw MathFailure.invalid("Algebra matrices must act on the Hilbert space"); pi.add(SM.of(a)); }
        SM U=SM.of(u); SM Ustar=U.adjoint();
        boolean unitary=U.mul(Ustar).isScalarMultipleOfIdentity(1); if(!unitary) throw MathFailure.invalid("J = U K requires a unitary U");
        SM g=grading==null?null:SM.of(grading);
        if(g!=null) { if(grading.rows()!=n) throw MathFailure.invalid("Grading size mismatch"); if(!g.adjoint().equalsSM(g)||!g.mul(g).isScalarMultipleOfIdentity(1)) throw MathFailure.invalid("Grading must be self-adjoint with square one"); for(SM a:pi) if(!a.mul(g).equalsSM(g.mul(a))) throw MathFailure.invalid("Grading must commute with the algebra"); }
        // *-closure of the real span
        Echelon span=new Echelon(2*n*n); for(SM a:pi) span.add(flat(a)); boolean star=true; for(SM a:pi) if(!span.contains(flat(a.adjoint()))) star=false;
        if(!star) throw MathFailure.invalid("The algebra spanning set must be closed under adjoints (real span)");
        List<SM> opp=new ArrayList<>(); for(SM b:pi) opp.add(U.mul(b.transpose()).mul(Ustar));
        boolean oz=true; for(SM a:pi) for(SM b:opp) if(!a.mul(b).equalsSM(b.mul(a))) oz=false;
        SM J2=U.mul(U.conj()); Integer eps=J2.isScalarMultipleOfIdentity(1)?Integer.valueOf(1):J2.isScalarMultipleOfIdentity(-1)?Integer.valueOf(-1):null;
        Integer eps2=null; if(g!=null) { SM l=U.mul(g.conj()),r=g.mul(U); eps2=l.equalsSM(r)?Integer.valueOf(1):l.equalsSM(r.scale(-1))?Integer.valueOf(-1):null; }
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        // J D = eps' D J  <=>  U conj(D) - eps' D U = 0
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,C> eq=new HashMap<>();
            for(int k:U.rowNz.get(i)) accumulate(eq,k,j,U.a[i][k],true,n);
            for(int k:U.colNz.get(j)) accumulate(eq,i,k,U.a[k][j].mul(new C(Rational.of(-epsilonPrime),Rational.ZERO)),false,n);
            emit(s,eq); }
        if(g!=null) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,C> eq=new HashMap<>();
            for(int k:g.rowNz.get(i)) accumulate(eq,k,j,g.a[i][k],false,n); for(int k:g.colNz.get(j)) accumulate(eq,i,k,g.a[k][j],false,n); emit(s,eq); }
        // first order: D a b - a D b - b D a + b a D, with b = pi°(b)
        for(SM a:pi) for(SM b:opp) { SM ab=a.mul(b),ba=b.mul(a);
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,C> eq=new HashMap<>();
                for(int k:ab.colNz.get(j)) accumulate(eq,i,k,ab.a[k][j],false,n);
                for(int k:a.rowNz.get(i)) for(int l:b.colNz.get(j)) accumulate(eq,k,l,a.a[i][k].mul(b.a[l][j]).neg(),false,n);
                for(int k:b.rowNz.get(i)) for(int l:a.colNz.get(j)) accumulate(eq,k,l,b.a[i][k].mul(a.a[l][j]).neg(),false,n);
                for(int k:ba.rowNz.get(i)) accumulate(eq,k,j,ba.a[i][k],false,n);
                eq.values().removeIf(C::zero); emit(s,eq); } }
        List<ComplexRationalMatrix> basis=new ArrayList<>();
        for(Map<Integer,Rational> v:s.sparseNullspace()) basis.add(hermitian(v,n));
        FiniteDiracModuli out=new FiniteDiracModuli(n,star,oz,unitary,eps,eps2,epsilonPrime,g!=null,basis,s.rank());
        out.algebra=Collections.unmodifiableList(new ArrayList<>(algebra)); out.u=u; out.grading=grading; return out;
    }
    private static Rational[] flat(SM a) { int n=a.n; Rational[] r=new Rational[2*n*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { r[2*(i*n+j)]=a.a[i][j].re; r[2*(i*n+j)+1]=a.a[i][j].im; } return r; }
    static ComplexRationalMatrix hermitian(Map<Integer,Rational> v,int n) {
        Rational[][] re=new Rational[n][n],im=new Rational[n][n]; for(int i=0;i<n;i++) { Arrays.fill(re[i],Rational.ZERO); Arrays.fill(im[i],Rational.ZERO); }
        for(Map.Entry<Integer,Rational> e:v.entrySet()) { int k=e.getKey()/n,l=e.getKey()%n; Rational x=e.getValue();
            if(k==l) re[k][k]=re[k][k].add(x); else if(k<l) { re[k][l]=re[k][l].add(x); re[l][k]=re[l][k].add(x); } else { im[l][k]=im[l][k].add(x); im[k][l]=im[k][l].subtract(x); } }
        return new ComplexRationalMatrix(new RationalMatrix(re),new RationalMatrix(im));
    }
    /** Direct recheck of every constraint on a candidate D (independent of the elimination). */
    public static boolean admissible(ComplexRationalMatrix d,List<ComplexRationalMatrix> algebra,ComplexRationalMatrix u,ComplexRationalMatrix grading,int epsilonPrime) {
        SM D=SM.of(d),U=SM.of(u); if(!D.adjoint().equalsSM(D)) return false;
        if(!U.mul(D.conj()).equalsSM(D.mul(U).scale(epsilonPrime))) return false;
        if(grading!=null) { SM g=SM.of(grading); if(!g.mul(D).equalsSM(D.mul(g).scale(-1))) return false; }
        SM Ustar=U.adjoint(); for(ComplexRationalMatrix x:algebra) for(ComplexRationalMatrix y:algebra) { SM a=SM.of(x),b=U.mul(SM.of(y).transpose()).mul(Ustar); SM c=D.mul(a).sub(a.mul(D)); if(!c.mul(b).sub(b.mul(c)).isZero()) return false; }
        return true;
    }

    // --------------------------------------------------------------- native Dixon nucleus data (P1)
    /**
     * Native finite data from the Dixon algebra T = Q(i) tensor H tensor O (the identity block of RationalDixonZ2, a
     * 32-dimensional Q(i)-space whose complex structure is the central Q(i)): A = left multiplications by the
     * associative nucleus Q(i) tensor H (real basis e_q, i e_q), and J = the native conjugation x -> x* (antilinear,
     * J = U K with U diagonal signs). Returns {algebra matrices, U}. Nothing here is a Standard-Model input.
     */
    public static Object[] dixonNucleusData() {
        SparseAlgebra dx=SparseAlgebra.dixon(); int n=32;
        List<ComplexRationalMatrix> alg=new ArrayList<>();
        for(int qi=0;qi<4;qi++) for(int part=0;part<2;part++) {
            Rational[] a=Echelon.zeros(64); a[2*(qi*8)+part]=Rational.ONE; RationalMatrix L=dx.leftMatrix(a);
            Rational[][] re=new Rational[n][n],im=new Rational[n][n];
            for(int r=0;r<n;r++) for(int c=0;c<n;c++) { re[r][c]=L.get(2*r,2*c); im[r][c]=L.get(2*r+1,2*c); if(!L.get(2*r+1,2*c+1).equals(re[r][c])||!L.get(2*r,2*c+1).equals(im[r][c].negate())) throw new IllegalStateException("Nucleus action is not Q(i)-linear"); }
            alg.add(new ComplexRationalMatrix(new RationalMatrix(re),new RationalMatrix(im)));
        }
        Rational[][] ure=new Rational[n][n],uim=new Rational[n][n]; for(int i=0;i<n;i++) { Arrays.fill(ure[i],Rational.ZERO); Arrays.fill(uim[i],Rational.ZERO); }
        for(int c=0;c<n;c++) { mathematics.numbers.RationalDixonZ2 x=mathematics.numbers.RationalDixonZ2.fromVector(new mathematics.linear.RationalVector(Echelon.unit(128,2*c))).conjugate(); for(int r=0;r<n;r++) { ure[r][c]=x.coordinate(r).real; uim[r][c]=x.coordinate(r).imaginary; } }
        return new Object[]{alg,new ComplexRationalMatrix(new RationalMatrix(ure),new RationalMatrix(uim))};
    }
}
