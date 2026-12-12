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
    // --------------------------------------------------------------- Session 41 (T936): multi-factor unordered double
    /**
     * T936. The unordered regular double of A = M_{n_1}(C) (+) ... (+) M_{n_r}(C): H = A (+) A (N = 2 sum n_i^2), A acting by left
     * multiplication on both copies, J(x,y) = (-y*, x*) (J^2 = -1), swap grading S(x,y) = (y,x) (J S = -S J), eps' = +1 (KO-2 signs).
     * The full system is solved by {@link #solve} (every first-order equation). Theorem (proved in the Session 41 report): the solution
     * space is the direct sum over factors of the n_i-blocks D_{H_i,K_i} = [[ad H_i, ad K_i], [-ad K_i, -ad H_i]] (H_i Hermitian, K_i
     * anti-Hermitian, both traceless), dimension 2 sum (n_i^2 - 1); no cross-factor component survives (first order forces D to map the
     * (i,i)-isotypic bimodule component into itself). Output 2 x 8:
     * Row 0: [r, N, exact solution dimension, 2 sum(n_i^2-1), flag(equal), flag(every basis element is factor-block-diagonal),
     *   flag(order zero), flag(every basis element re-verified)].
     * Row 1: [eps, eps'', real dim of the skew-symmetric commutant of (pi, J pi J^-1, i) = u(2)^r (4r), with J added (sp(1)^r, 3r),
     *   with J and S added (u(1)^r, r), rank of the Gram matrix Re tr(D_k D_l) (= dimension: Tr D^2 is a positive form, so a spectral
     *   action is NOT constant on the moduli but is constant on every residual-symmetry orbit), sum over n_i >= 2 of (n_i^2 - 2)
     *   (dimension of the moduli modulo inner U(n_i) and the residual U(1)^r, generic orbits), flag(Gram rank = dimension)].
     * The swap grading, the copy structure and J are supplied; this classifies supplied data and does not select a representative.
     */
    public static RationalMatrix unorderedDoubleMultiFactor(int[] dims) {
        int r=dims.length; if(r<1||r>4) throw MathFailure.invalid("1..4 factors");
        int h=0; int[] off=new int[r]; for(int i=0;i<r;i++) { if(dims[i]<1||dims[i]>4) throw MathFailure.invalid("Factor sizes 1..4"); off[i]=h; h+=dims[i]*dims[i]; }
        int n=2*h; if(n>MAX_N) throw MathFailure.invalid("2 sum n_i^2 must be <= "+MAX_N);
        int[] factor=new int[n]; for(int c=0;c<2;c++) for(int i=0;i<r;i++) for(int k=0;k<dims[i]*dims[i];k++) factor[c*h+off[i]+k]=i;
        List<ComplexRationalMatrix> gens=new ArrayList<>();
        for(int i=0;i<r;i++) { int d=dims[i]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int im=0;im<2;im++) {
            Rational[][] re=zeros(n),imz=zeros(n); Rational[][] t=im==0?re:imz;
            for(int c=0;c<2;c++) for(int col=0;col<d;col++) t[c*h+off[i]+a*d+col][c*h+off[i]+b*d+col]=Rational.ONE;
            gens.add(new ComplexRationalMatrix(new RationalMatrix(re),new RationalMatrix(imz))); } }
        Rational[][] ure=zeros(n),uim=zeros(n),sre=zeros(n);
        for(int i=0;i<r;i++) { int d=dims[i]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) { int x0=off[i]+a*d+b,x1=h+off[i]+a*d+b,y0=off[i]+b*d+a,y1=h+off[i]+b*d+a;
            ure[x0][y1]=Rational.of(-1); ure[x1][y0]=Rational.ONE; sre[x0][x1]=Rational.ONE; sre[x1][x0]=Rational.ONE; } }
        ComplexRationalMatrix u=new ComplexRationalMatrix(new RationalMatrix(ure),new RationalMatrix(uim)),swap=ComplexRationalMatrix.real(new RationalMatrix(sre));
        FiniteDiracModuli sol=solve(gens,u,swap,1);
        int formula=0,theory=0; for(int d:dims) { formula+=2*(d*d-1); if(d>=2) theory+=d*d-2; }
        boolean blockDiag=true; for(ComplexRationalMatrix d:sol.solutionBasis) for(int p=0;p<n;p++) for(int q=0;q<n;q++) if(factor[p]!=factor[q]&&!(d.realPart().get(p,q).signum()==0&&d.imaginaryPart().get(p,q).signum()==0)) blockDiag=false;
        // residual symmetries: skew real commutants of the realified data
        List<RationalMatrix> base=new ArrayList<>(); ComplexRationalMatrix ustar=u.conjugateTranspose();
        for(ComplexRationalMatrix g:gens) { base.add(realify(g)); ComplexRationalMatrix gt=new ComplexRationalMatrix(g.realPart().transpose(),g.imaginaryPart().transpose()); base.add(realify(u.multiply(gt).multiply(ustar))); }
        Rational[][] ii=zeros(2*n); for(int k=0;k<n;k++) { ii[n+k][k]=Rational.ONE; ii[k][n+k]=Rational.of(-1); } base.add(new RationalMatrix(ii));
        Rational[][] jr=zeros(2*n); for(int p=0;p<n;p++) for(int q=0;q<n;q++) { Rational a=u.realPart().get(p,q),b=u.imaginaryPart().get(p,q); jr[p][q]=a; jr[p][n+q]=b; jr[n+p][q]=b; jr[n+p][n+q]=a.negate(); }
        RationalMatrix jReal=new RationalMatrix(jr),sReal=realify(swap);
        int c1=skewCommutantDimension(base); List<RationalMatrix> withJ=new ArrayList<>(base); withJ.add(jReal); int c2=skewCommutantDimension(withJ);
        List<RationalMatrix> withJS=new ArrayList<>(withJ); withJS.add(sReal); int c3=skewCommutantDimension(withJS);
        int m=sol.dimension(); Rational[][] gram=new Rational[Math.max(1,m)][Math.max(1,m)]; for(Rational[] row:gram) Arrays.fill(row,Rational.ZERO);
        for(int k=0;k<m;k++) for(int l=0;l<m;l++) gram[k][l]=sol.solutionBasis.get(k).multiply(sol.solutionBasis.get(l)).trace().real;
        int gramRank=m==0?0:new RationalMatrix(gram).rank();
        Rational one=Rational.ONE,zero=Rational.ZERO;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(r),Rational.of(n),Rational.of(m),Rational.of(formula),m==formula?one:zero,blockDiag?one:zero,sol.orderZero?one:zero,sol.recheckBasis()?one:zero},
            {Rational.of(sol.epsilon==null?0:sol.epsilon),Rational.of(sol.epsilonDoublePrime==null?0:sol.epsilonDoublePrime),Rational.of(c1),Rational.of(c2),Rational.of(c3),Rational.of(gramRank),Rational.of(theory),gramRank==m?one:zero}});
    }
    private static Rational[][] zeros(int n) { Rational[][] z=new Rational[n][n]; for(Rational[] row:z) Arrays.fill(row,Rational.ZERO); return z; }
    /** Complex a = A + iB as the real matrix [[A,-B],[B,A]]. */
    static RationalMatrix realify(ComplexRationalMatrix a) { int n=a.rows(); Rational[][] r=zeros(2*n);
        for(int p=0;p<n;p++) for(int q=0;q<n;q++) { Rational x=a.realPart().get(p,q),y=a.imaginaryPart().get(p,q); r[p][q]=x; r[n+p][n+q]=x; r[p][n+q]=y.negate(); r[n+p][q]=y; }
        return new RationalMatrix(r); }
    /** Exact real dimension of {X skew-symmetric : [X,g]=0 for all g}. */
    static int skewCommutantDimension(List<RationalMatrix> ops) {
        int n=ops.get(0).rows(); SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(int p=0;p<n;p++) for(int q=p;q<n;q++) { Map<Integer,Rational> e=new HashMap<>(); e.merge(p*n+q,Rational.ONE,Rational::add); e.merge(q*n+p,Rational.ONE,Rational::add); s.add(e); }
        for(RationalMatrix g:ops) { List<List<Integer>> rowNz=new ArrayList<>(),colNz=new ArrayList<>();
            for(int i=0;i<n;i++) { List<Integer> a=new ArrayList<>(),b=new ArrayList<>(); for(int j=0;j<n;j++) { if(g.get(i,j).signum()!=0) a.add(j); if(g.get(j,i).signum()!=0) b.add(j); } rowNz.add(a); colNz.add(b); }
            // (Xg - gX)_{pq} = sum_k X_pk g_kq - g_pk X_kq
            for(int p=0;p<n;p++) for(int q=0;q<n;q++) { Map<Integer,Rational> e=new HashMap<>();
                for(int k:colNz.get(q)) e.merge(p*n+k,g.get(k,q),Rational::add); for(int k:rowNz.get(p)) e.merge(k*n+q,g.get(p,k).negate(),Rational::add);
                e.values().removeIf(x->x.signum()==0); if(!e.isEmpty()) s.add(e); } }
        return s.nullity();
    }
}
