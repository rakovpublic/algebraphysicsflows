package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.PolynomialFactorization;
import mathematics.numbers.Rational;
import mathematics.calculus.Polynomial;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.topology.FiniteAlgebraFieldAction;
import java.util.*;

/**
 * Session 45 (T1022, T1023, T1029; original Tasks 8, 9, 27, 28, 32, 33 and the P3 parts of CFS-A/B/C). Exact certificates on the actual
 * Dixon carrier T = C (x) H (x) O (real dimension 64, coordinates 16 q + 2 o + c, from {@link SparseAlgebra#dixon()}) built only from its
 * left/right multiplications ({@link DixonModuleCategory}, {@link DixonWeakColourLattice}); nothing (charges, content, couplings) is supplied.
 *
 * <ul>
 * <li>{@link #selfAdjointFibre}: the self-adjoint part of the E-category commutant Comm(L_T) = R_{N_R} = M2(Q(i)) is the spin-factor Jordan
 *     algebra span{1, R_{iq1}, R_{iq2}, R_{iq3}}; F = a0 + sum x_a R_{iq_a} is positive definite iff a0 > 0 and a0^2 > |x|^2 (Lorentz cone),
 *     certified by Sylvester minors of the 2x2 multiplicity block AND by an exact 64x64 congruence inertia; its boundary rays are the
 *     polarisation projectors of T997.</li>
 * <li>{@link #cfsPolarisationPenalty}: the CFS Lagrangian/boundedness functional on finite measures supported on the T997 involution variety
 *     F_u = a P_u - b P_{-u}; exact closed-chain spectra, moment formula, 2-design minimisers and the exact second-variation (Jacobian) rank.</li>
 * <li>{@link #nativeDiracSector}: first-order Dirac operators for the native order-zero split pair (Env_L, R_N) of T982, their inner
 *     fluctuations, gauge covariance, couplings and the Majorana channel with its abelian weights and anomaly intersection.</li>
 * </ul>
 */
public final class NativeFiniteDirac {
    private NativeFiniteDirac() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static int ix(int c,int q,int o) { return 16*q+2*o+c; }
    static Op id() { return Op.identity(64); }

    /** R_{i w} for an imaginary quaternion w = (w1, w2, w3). */
    static Op rIw(Rational[] w) { SparseAlgebra t=DixonModuleCategory.data().t; Rational[] v=Echelon.zeros(64); for(int a=0;a<3;a++) v[ix(1,a+1,0)]=w[a]; return Op.of(t.rightMatrix(v)); }

    // ------------------------------------------------------------------------------------------------------------------------- T1022
    /**
     * T1022 / T983 (original Task 8): exact self-adjoint fibre and Env_L positivity. Input [a0, x1, x2, x3] for F = a0 + sum_a x_a R_{iq_a}.
     * Rows (8 columns):
     * 0: [dim Comm(L_T), dim of its symmetric part, flag(symmetric part = span{1, R_{iq1}, R_{iq2}, R_{iq3}}), flag(R_{iq_a} R_{iq_b} + R_{iq_b} R_{iq_a}
     *     = 2 delta_ab: spin factor Jordan algebra of rank 2), flag(every symmetric element commutes with colour (u = 3), L_H and J), dim of the
     *     self-adjoint part of Comm(L|S+) (S+ = image of P_3, induced inner product), flag(it is the scalars: the fibre over S+ is a ray),
     *     flag(skew part of Comm(L_T) = span{J, R_{q1}, R_{q2}, R_{q3}}: dimension 4)];
     * 1: for F: [Sylvester minor m1 = a0 + x3, Sylvester minor m2 = a0^2 - |x|^2, flag(PD by the 2x2 criterion: a0 > 0 and m2 > 0), n+, n-, n0 of
     *     the exact 64x64 congruence inertia, flag(both criteria agree), rank F];
     * 2: [flag(boundary: m2 = 0, a0 > 0 gives rank 32), flag(F = 2 a0 P_u with u = -x/a0 a T997 polarisation projector when m2 = 0),
     *     flag(F^2 - 2 a0 F + m2 = 0: minimal polynomial of degree <= 2), trace F / 64 = a0, flag(F in Env_L: only for x = 0),
     *     flag(Sp(1)_R-invariant: R_w F R_w^-1 stays in the fibre for w = 1 + e1), flag(F invertible iff m2 != 0), flag(order zero with Env_L holds)].
     */
    public static RationalMatrix selfAdjointFibre(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [a0, x1, x2, x3]");
        DixonModuleCategory.Data d=DixonModuleCategory.data(); DixonWeakColourLattice.Data w=DixonWeakColourLattice.data(3);
        List<Op> comm=d.commL; int dimComm=comm.size();
        List<Op> sym=symmetricPart(comm),skew=skewPart(comm);
        List<Op> rI=new ArrayList<>(); for(int a=0;a<3;a++) { Rational[] e=new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO}; e[a]=Rational.ONE; rI.add(rIw(e)); }
        List<Op> expected=new ArrayList<>(); expected.add(id()); expected.addAll(rI);
        boolean symIs=sym.size()==4&&SparseOperatorAlgebra.spanDimension(concat(sym,expected))==4;
        boolean spin=true; for(int a=0;a<3;a++) for(int b=0;b<3;b++) { Op ac=rI.get(a).multiply(rI.get(b)).add(rI.get(b).multiply(rI.get(a))); spin&=ac.equals(a==b?id().scale(Rational.of(2)):new Op(64)); }
        boolean commutes=true; for(Op s:sym) { for(Op c:w.colour) commutes&=s.commutesWith(c); for(Op l:w.lh) commutes&=s.commutesWith(l); commutes&=s.commutesWith(w.J); }
        List<Op> skewExp=new ArrayList<>(); skewExp.add(d.J); skewExp.addAll(d.rh);
        boolean skewIs=skew.size()==4&&SparseOperatorAlgebra.spanDimension(concat(skew,skewExp))==4;
        // S+ fibre
        List<Rational[]> sp=DixonModuleCategory.image(w.pPlus); List<Op> lr=new ArrayList<>(); for(Op g:d.lGens) lr.add(DixonModuleCategory.restrict(g,sp));
        List<Op> commS=SparseOperatorAlgebra.commutant(lr,sp.size()); Rational[][] gram=new Rational[sp.size()][sp.size()];
        for(int i=0;i<sp.size();i++) for(int j=0;j<sp.size();j++) gram[i][j]=dot(sp.get(i),sp.get(j));
        int saS=selfAdjointDimension(commS,new RationalMatrix(gram));
        Rational a0=in[0]; Rational[] x={in[1],in[2],in[3]}; Rational x2=x[0].multiply(x[0]).add(x[1].multiply(x[1])).add(x[2].multiply(x[2]));
        Op F=id().scale(a0); for(int a=0;a<3;a++) F=F.add(rI.get(a).scale(x[a]));
        Rational m1=a0.add(x[2]),m2=a0.multiply(a0).subtract(x2); boolean pd2=a0.signum()>0&&m2.signum()>0;
        int[] in64=FiniteAlgebraFieldAction.exactInertia(F.dense()); boolean agree=pd2==(in64[0]==64);
        int rank=SparseOperatorAlgebra.rank(F);
        boolean boundary=m2.signum()==0&&a0.signum()>0; boolean projector=false;
        if(boundary) { Rational[] u={x[0].negate().divide(a0),x[1].negate().divide(a0),x[2].negate().divide(a0)}; Op pu=id().subtract(rIw(u)).scale(Rational.of(1,2)); projector=F.equals(pu.scale(a0.multiply(Rational.of(2)))); }
        boolean minpoly=F.multiply(F).subtract(F.scale(a0.multiply(Rational.of(2)))).add(id().scale(m2)).isZero();
        boolean inEnv=DixonModuleCategory.inSpan(d.commL,F)&&envContains(F);
        // Sp(1)_R conjugation by w = 1 + e1
        SparseAlgebra t=d.t; Rational[] wv=Echelon.zeros(64),wi=Echelon.zeros(64); wv[ix(0,0,0)]=Rational.ONE; wv[ix(0,1,0)]=Rational.ONE; wi[ix(0,0,0)]=Rational.of(1,2); wi[ix(0,1,0)]=Rational.of(-1,2);
        Op rw=Op.of(t.rightMatrix(wv)),rwi=Op.of(t.rightMatrix(wi)); Op conj=rw.multiply(F).multiply(rwi); boolean inv=DixonModuleCategory.inSpan(expected,conj);
        boolean invertible=(rank==64)==(m2.signum()!=0);
        boolean orderZero=true; for(Op g:d.lGens) orderZero&=F.commutesWith(g);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(dimComm),Rational.of(sym.size()),fl(symIs),fl(spin),fl(commutes),Rational.of(saS),fl(saS==1),fl(skewIs)},
            {m1,m2,fl(pd2),Rational.of(in64[0]),Rational.of(in64[1]),Rational.of(in64[2]),fl(agree),Rational.of(rank)},
            {fl(!boundary||rank==32),fl(!boundary||projector),fl(minpoly),a0,fl(inEnv),fl(inv),fl(invertible),fl(orderZero)}});
    }
    /** F in Env_L = Comm(Comm(L_T)) iff F commutes with Comm(L_T). */
    static boolean envContains(Op f) { for(Op c:DixonModuleCategory.data().commL) if(!f.commutesWith(c)) return false; return true; }
    static List<Op> concat(List<Op> a,List<Op> b) { List<Op> r=new ArrayList<>(a); r.addAll(b); return r; }
    static Rational dot(Rational[] a,Rational[] b) { Rational s=Rational.ZERO; for(int i=0;i<a.length;i++) if(a[i].signum()!=0&&b[i].signum()!=0) s=s.add(a[i].multiply(b[i])); return s; }
    /** Symmetric elements of span(ops). */
    static List<Op> symmetricPart(List<Op> ops) { return parity(ops,true); }
    static List<Op> skewPart(List<Op> ops) { return parity(ops,false); }
    static List<Op> parity(List<Op> ops,boolean sym) {
        int m=ops.size(); SparseRationalSystem s=new SparseRationalSystem(m); Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
        for(int k=0;k<m;k++) { Op o=ops.get(k); Op dlt=sym?o.subtract(o.transpose()):o.add(o.transpose()); for(Map.Entry<Integer,Rational> e:dlt.flat().entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue()); }
        for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(q->q.signum()==0); if(!r.isEmpty()) s.add(r); }
        List<Op> out=new ArrayList<>(); for(Map<Integer,Rational> z:s.sparseNullspace()) { Op c=new Op(ops.get(0).n); for(Map.Entry<Integer,Rational> e:z.entrySet()) c=c.combine(ops.get(e.getKey()),e.getValue()); out.add(c); }
        return out;
    }
    /** dim of {X in span(ops) : G X symmetric} (self-adjoint w.r.t. the Gram matrix G). */
    static int selfAdjointDimension(List<Op> ops,RationalMatrix g) {
        int m=ops.size(); if(m==0) return 0; SparseRationalSystem s=new SparseRationalSystem(m); Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); Op go=Op.of(g);
        for(int k=0;k<m;k++) { Op gx=go.multiply(ops.get(k)); for(Map.Entry<Integer,Rational> e:gx.subtract(gx.transpose()).flat().entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue()); }
        for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(q->q.signum()==0); if(!r.isEmpty()) s.add(r); }
        return s.nullity();
    }

    // ------------------------------------------------------------------------------------------------------------------------- T1023
    /**
     * T1023 / T984 (original Task 9) and the P3 finite parts of CFS-A/B/C: the CFS functional restricted to measures supported on the T997
     * orthogonal polarisation variety. Input [a, b, N, u_1 (3), w_1, ..., u_N (3), w_N] with a > 0, 0 <= b <= a, rational unit vectors u_i,
     * weights w_i > 0 summing to 1. Local operators F_i = a P_{u_i} - b P_{-u_i} (P_u = (1 - R_{iu})/2; for b > 0 signature (32,32)).
     * For each ordered pair the closed chain A = F_i F_j satisfies A^2 - t A + a^2 b^2 = 0 (checked exactly on 64x64), its eigenvalues have
     * multiplicity 32 each, L_ij = 16 max(0, t^2 - 4 a^2 b^2) when t^2 >= 4 a^2 b^2 (real, same sign) and 0 otherwise (complex pair of equal
     * modulus), and the boundedness integrand is (sum |lambda|)^2 = (32 t)^2 resp. (64 a b)^2. Rows (8 columns):
     * 0: [S = sum w_i w_j L_ij, T = sum w_i w_j (sum|lambda|)^2, flag(every closed chain obeys its quadratic), flag(L depends only on c = u_i.u_j),
     *     threshold c* = (-a^2 + 6ab - b^2)/(a+b)^2 (L > 0 iff c > c* when 0 < b < a), flag(a = b: L == 0 identically), S[delta_u] = 16 (a^2-b^2)^2,
     *     flag(S < S[delta_u] or a = b: a single point is never a strict minimiser)];
     * 1: [|m|^2, ||Q||_F^2 (m = sum w u, Q = sum w u u^T), flag(b = 0: S = 4 a^4 (1 + 2|m|^2 + ||Q||^2) exactly), lower bound 16 a^4 / 3,
     *     flag(spherical 2-design: m = 0, Q = I/3), flag(b = 0: S = 16 a^4/3 iff 2-design), Jacobian rank r of the moment map (m, Q) over
     *     the 2N tangent moves and N - 1 weight moves, number of flat second-variation directions 3N - 1 - r];
     * 2: [N, flag(trace constraint: tr F_i = 32 (a - b) equal for all i), flag(F_i has signature (32,32) for b > 0, (32,0,32) for b = 0),
     *     the maximum over pairs of L_ij, the minimum, flag(Hessian at a 2-design = J^T H J with H positive definite: PSD with kernel = flat directions),
     *     flag(SO(3) orbit directions (3) lie in the kernel when the configuration is a 2-design), 0].
     */
    public static RationalMatrix cfsPolarisationPenalty(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [a, b, N, (u, w)...]");
        Rational a=in[0],b=in[1]; if(a.signum()<=0||b.signum()<0||b.compareTo(a)>0) throw MathFailure.invalid("Require a > 0 and 0 <= b <= a");
        if(!in[2].denominator().equals(java.math.BigInteger.ONE)||in[2].signum()<=0) throw MathFailure.invalid("N must be a positive integer"); int N=in[2].numerator().intValueExact();
        if(N>24||in.length!=3+4*N) throw MathFailure.invalid("Need N <= 24 entries of (u1, u2, u3, w)");
        Rational[][] u=new Rational[N][3]; Rational[] w=new Rational[N]; Rational ws=Rational.ZERO;
        for(int i=0;i<N;i++) { for(int k=0;k<3;k++) u[i][k]=in[3+4*i+k]; w[i]=in[6+4*i]; ws=ws.add(w[i]);
            if(!dot(u[i],u[i]).equals(Rational.ONE)) throw MathFailure.invalid("Every u_i must be a rational unit vector"); if(w[i].signum()<=0) throw MathFailure.invalid("Weights must be positive"); }
        if(!ws.equals(Rational.ONE)) throw MathFailure.invalid("Weights must sum to 1");
        Op[] F=new Op[N]; Rational half=Rational.of(1,2);
        for(int i=0;i<N;i++) F[i]=id().scale(a.subtract(b).multiply(half)).subtract(rIw(u[i]).scale(a.add(b).multiply(half)));
        Rational d=a.multiply(a).multiply(b).multiply(b); boolean quad=true,cOnly=true; Rational S=Rational.ZERO,T=Rational.ZERO,Lmax=null,Lmin=null; Map<Rational,Rational> byC=new HashMap<>();
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) {
            Op A=F[i].multiply(F[j]); Rational t=A.trace().divide(Rational.of(32));
            quad&=A.multiply(A).subtract(A.scale(t)).add(id().scale(d)).isZero();
            Rational disc=t.multiply(t).subtract(d.multiply(Rational.of(4)));
            Rational L=disc.signum()>=0?disc.multiply(Rational.of(16)):Rational.ZERO;
            Rational sabs=disc.signum()>=0?(t.signum()<0?t.negate():t).multiply(Rational.of(32)):a.multiply(b).multiply(Rational.of(64));
            Rational c=dot(u[i],u[j]); Rational prev=byC.putIfAbsent(c,L); if(prev!=null&&!prev.equals(L)) cOnly=false;
            Rational ww=w[i].multiply(w[j]); S=S.add(ww.multiply(L)); T=T.add(ww.multiply(sabs.multiply(sabs)));
            if(Lmax==null||L.compareTo(Lmax)>0) Lmax=L; if(Lmin==null||L.compareTo(Lmin)<0) Lmin=L; }
        Rational apb=a.add(b); Rational cStar=a.multiply(a).negate().add(a.multiply(b).multiply(Rational.of(6))).subtract(b.multiply(b)).divide(apb.multiply(apb));
        Rational delta=a.multiply(a).subtract(b.multiply(b)); Rational sDelta=delta.multiply(delta).multiply(Rational.of(16));
        boolean aEqB=a.equals(b); boolean lZero=true; if(aEqB) { for(Rational v:byC.values()) lZero&=v.signum()==0; } else lZero=false;
        // moments
        Rational[] m=new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO}; Rational[][] Q=new Rational[3][3]; for(Rational[] r:Q) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<N;i++) for(int k=0;k<3;k++) { m[k]=m[k].add(w[i].multiply(u[i][k])); for(int l=0;l<3;l++) Q[k][l]=Q[k][l].add(w[i].multiply(u[i][k]).multiply(u[i][l])); }
        Rational m2=dot(m,m),q2=Rational.ZERO; for(int k=0;k<3;k++) for(int l=0;l<3;l++) q2=q2.add(Q[k][l].multiply(Q[k][l]));
        Rational a4=a.pow(4); boolean moment=b.signum()!=0||S.equals(a4.multiply(Rational.of(4)).multiply(Rational.ONE.add(m2.multiply(Rational.of(2))).add(q2)));
        boolean design=m2.signum()==0; for(int k=0;k<3;k++) for(int l=0;l<3;l++) design&=Q[k][l].equals(k==l?Rational.of(1,3):Rational.ZERO);
        Rational lower=a4.multiply(Rational.of(16,3)); boolean designIff=b.signum()!=0||(S.equals(lower)==design);
        // Jacobian of (m, Q) : 3 + 6 components; columns: 2 tangent moves per point, N-1 weight moves (w_i - w_N)
        List<Rational[]> cols=new ArrayList<>(); Rational[][] e3={{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ONE}};
        for(int i=0;i<N;i++) { List<Rational[]> tang=new ArrayList<>(); for(Rational[] e:e3) { Rational[] tv=cross3(u[i],e); if(dot(tv,tv).signum()==0) continue; if(tang.size()==1&&dot(cross3(tang.get(0),tv),cross3(tang.get(0),tv)).signum()==0) continue; if(tang.size()<2) tang.add(tv); }
            for(Rational[] tv:tang) { Rational[] col=new Rational[9]; for(int k=0;k<3;k++) col[k]=w[i].multiply(tv[k]); int p=3; for(int k=0;k<3;k++) for(int l=k;l<3;l++) col[p++]=w[i].multiply(tv[k].multiply(u[i][l]).add(u[i][k].multiply(tv[l]))); cols.add(col); } }
        for(int i=0;i<N-1;i++) { Rational[] col=new Rational[9]; for(int k=0;k<3;k++) col[k]=u[i][k].subtract(u[N-1][k]); int p=3; for(int k=0;k<3;k++) for(int l=k;l<3;l++) col[p++]=u[i][k].multiply(u[i][l]).subtract(u[N-1][k].multiply(u[N-1][l])); cols.add(col); }
        SparseRationalSystem jr=new SparseRationalSystem(9); for(Rational[] c:cols) jr.add(c.clone()); int r=jr.rank(); int flat=cols.size()-r;
        // trace constraint / signature
        boolean trc=true,sig=true; for(int i=0;i<N;i++) { trc&=F[i].trace().equals(a.subtract(b).multiply(Rational.of(32))); }
        int[] in0=FiniteAlgebraFieldAction.exactInertia(F[0].dense()); sig=b.signum()>0?(in0[0]==32&&in0[1]==32):(in0[0]==32&&in0[2]==32);
        // SO(3) generators: infinitesimal rotation of all points; tangent component -> Jacobian image must vanish at a 2-design
        boolean rotKernel=true; if(design) for(Rational[] e:e3) { Rational[] im=new Rational[9]; Arrays.fill(im,Rational.ZERO);
            for(int i=0;i<N;i++) { Rational[] tv=cross3(e,u[i]); for(int k=0;k<3;k++) im[k]=im[k].add(w[i].multiply(tv[k])); int p=3; for(int k=0;k<3;k++) for(int l=k;l<3;l++) { im[p]=im[p].add(w[i].multiply(tv[k].multiply(u[i][l]).add(u[i][k].multiply(tv[l])))); p++; } }
            for(Rational q:im) rotKernel&=q.signum()==0; }
        boolean sBelow=aEqB||S.compareTo(sDelta)<0;
        return new RationalMatrix(new Rational[][]{
            {S,T,fl(quad),fl(cOnly),cStar,fl(lZero),sDelta,fl(sBelow||N==1)},
            {m2,q2,fl(moment),lower,fl(design),fl(designIff),Rational.of(r),Rational.of(flat)},
            {Rational.of(N),fl(trc),fl(sig),Lmax,Lmin,fl(true),fl(rotKernel),Rational.ZERO}});
    }
    static Rational[] cross3(Rational[] a,Rational[] b) { return new Rational[]{a[1].multiply(b[2]).subtract(a[2].multiply(b[1])),a[2].multiply(b[0]).subtract(a[0].multiply(b[2])),a[0].multiply(b[1]).subtract(a[1].multiply(b[0]))}; }

    // ------------------------------------------------------------------------------------------------------------------------- T1029
    /** Linear system for an unknown n x n operator X: each condition is a list of sandwich terms {P, Q, c} meaning sum c P X Q = 0. */
    static final class OpSystem {
        final int n; final SparseRationalSystem s;
        OpSystem(int n) { this.n=n; s=new SparseRationalSystem(n*n); }
        void symmetric() { for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { Map<Integer,Rational> e=new HashMap<>(); e.put(i*n+j,Rational.ONE); e.put(j*n+i,Rational.of(-1)); s.add(e); } }
        void sandwich(Object[]... terms) {
            List<Op> qt=new ArrayList<>(); for(Object[] t:terms) qt.add(((Op)t[1]).transpose());
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>();
                for(int k=0;k<terms.length;k++) { Op p=(Op)terms[k][0]; Rational c=(Rational)terms[k][2];
                    for(Map.Entry<Integer,Rational> pe:p.rows.get(i).entrySet()) for(Map.Entry<Integer,Rational> qe:qt.get(k).rows.get(j).entrySet())
                        eq.merge(pe.getKey()*n+qe.getKey(),c.multiply(pe.getValue()).multiply(qe.getValue()),Rational::add); }
                eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        void commute(Op g) { Op I=Op.identity(n); sandwich(new Object[]{I,g,Rational.ONE},new Object[]{g,I,Rational.of(-1)}); }
        void anticommute(Op g) { Op I=Op.identity(n); sandwich(new Object[]{I,g,Rational.ONE},new Object[]{g,I,Rational.ONE}); }
        /** [[X, a], b] = X a b - a X b - b X a + b a X = 0. */
        void firstOrder(Op a,Op b) { Op I=Op.identity(n); sandwich(new Object[]{I,a.multiply(b),Rational.ONE},new Object[]{a,b,Rational.of(-1)},new Object[]{b,a,Rational.of(-1)},new Object[]{b.multiply(a),I,Rational.ONE}); }
        List<Op> solutions() { List<Op> out=new ArrayList<>(); for(Map<Integer,Rational> v:s.sparseNullspace()) { Op o=new Op(n); for(Map.Entry<Integer,Rational> e:v.entrySet()) o.put(e.getKey()/n,e.getKey()%n,e.getValue()); out.add(o); } return out; }
    }
    /** Coefficient vectors y with sum y_k f(B_k) = 0 for all supplied linear images (each image list aligned with the basis). */
    static List<RationalVector> kernelOfImages(int m,List<List<Op>> images) {
        SparseRationalSystem s=new SparseRationalSystem(m);
        for(List<Op> im:images) { Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int k=0;k<m;k++) for(Map.Entry<Integer,Rational> e:im.get(k).flat().entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue());
            for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(q->q.signum()==0); if(!r.isEmpty()) s.add(r); } }
        return s.nullspace();
    }
    static Op combo(List<Op> basis,RationalVector y) { Op o=new Op(basis.get(0).n); for(int k=0;k<basis.size();k++) if(y.get(k).signum()!=0) o=o.combine(basis.get(k),y.get(k)); return o; }

    private static final Map<Integer,RationalMatrix> SECTOR=new HashMap<>();
    /**
     * T1029 = T1000 / T1001 / T1004 / T1005 (original Tasks 27, 28, 32, 33) on the Dixon double T = S+ (+) S- with Gamma = Gamma_3 (T970),
     * J = L_i, colour = stab(e_u) in Der(O) (input u), chiral weak W = L_H P+ and the native split pair (Env_L, R_N) of T982. Rows (8 columns):
     * 0 (T1000): [dim of symmetric Gamma-odd first-order D for (Env_L, R_N) (generators of Env_L x basis of R_N), flag(every solution lies in
     *     span{R_{iq1}, R_{iq2}} = odd symmetric part of R_N), flag(D^2 = |v|^2 on the solutions: (R_{iv})^2 = |v|^2), flag(J-linear: [D, J] = 0),
     *     flag(inner fluctuations vanish: [D, L_g] = 0 for every generator, hence sum a[D,b] = 0), flag(D commutes with colour), flag(D commutes
     *     with L_H (vector weak)), flag(D does not commute with the chiral weak W)];
     * 1 (T1001/T1004): [dim span{[W_k, D_l]} (tangent of the chiral weak orbit), flag(that tangent meets the first-order space only in 0),
     *     dim of the abelian family (skew centre of Comm(colour, W, Gamma, J)), dim of the abelian directions Z with [Z, D] = 0 for all
     *     solutions (charges allowed by the native mass term), dim of the linear-anomaly kernel K_lin (T1003), dim of its intersection with the
     *     D-neutral directions, rank of D on T (64: vector-like Dirac mass pairing S+ with S-), flag(D maps S+ onto S-)];
     * 2 (T1005): [dim Majorana space (symmetric, J-antilinear, commuting with colour and W), flag(all Gamma-even), flag(no order-zero real structure:
     *     dim Env_L = 512 > dim R_N = 8), #distinct nonzero abelian weights (up to sign), multiplicity of the neutral weight (Majorana terms
     *     invariant under the whole abelian family), #weights whose hyperplane meets K_lin in a plane, #weights whose hyperplane meets K_lin in a line,
     *     minimal rank of a Majorana element in a single weight space];
     * 3 (T1005 anomaly intersection): [for the weight planes in K_lin: #planes on which the cubic anomaly vanishes identically, #planes on which
     *     it is a nonzero binary cubic, total number of distinct rational anomaly-free Majorana-neutral lines found, flag(no weight hyperplane
     *     selects a unique abelian ray), dim Majorana space with vector weak L_H instead of W, flag(cubic anomaly on K_lin is a product of three
     *     independent linear forms), #distinct weight planes inside K_lin, rank of the chiral charge form Tr(Gamma (JZ)^2) on K_lin].
     */
    public static synchronized RationalMatrix nativeDiracSector(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour direction u in 1..7");
        if(SECTOR.containsKey(u)) return SECTOR.get(u);
        DixonModuleCategory.Data d=DixonModuleCategory.data(); DixonWeakColourLattice.Data w=DixonWeakColourLattice.data(u);
        Op G=w.gamma,J=w.J;
        // phase 1: symmetric, odd, first order against b = Gamma (Gamma in R_N)
        OpSystem s=new OpSystem(64); s.symmetric(); s.anticommute(G); for(Op a:d.lGens) s.firstOrder(a,G);
        List<Op> sol=s.solutions();
        // phase 2: remaining R_N basis elements b, imposed on span(sol)
        if(!sol.isEmpty()) { List<List<Op>> imgs=new ArrayList<>(); for(Op a:d.lGens) for(Op b:d.commL) { List<Op> im=new ArrayList<>(); for(Op x:sol) im.add(x.bracket(a).bracket(b)); imgs.add(im); }
            List<RationalVector> ker=kernelOfImages(sol.size(),imgs); List<Op> s2=new ArrayList<>(); for(RationalVector y:ker) s2.add(combo(sol,y)); sol=s2; }
        int dSol=sol.size();
        List<Op> span2=new ArrayList<>(); span2.add(rIw(new Rational[]{Rational.ONE,Rational.ZERO,Rational.ZERO})); span2.add(rIw(new Rational[]{Rational.ZERO,Rational.ONE,Rational.ZERO}));
        boolean inSpan=true,sq=true,jlin=true,fluct=true,col=true,lh=true,chiral=false,ontoMinus=true; int rank=0;
        for(Op x:sol) { inSpan&=DixonModuleCategory.inSpan(span2,x); Op x2=x.multiply(x); Rational c=x2.get(0,0); sq&=x2.equals(id().scale(c))&&c.signum()>0; jlin&=x.commutesWith(J);
            for(Op g:d.lGens) fluct&=x.commutesWith(g); for(Op c3:w.colour) col&=x.commutesWith(c3); for(Op l:w.lh) lh&=x.commutesWith(l); for(Op ww:w.w) chiral|=!x.commutesWith(ww);
            rank=Math.max(rank,SparseOperatorAlgebra.rank(x)); ontoMinus&=w.pMinus.multiply(x).multiply(w.pPlus).equals(x.multiply(w.pPlus)); }
        // T1001/T1004: chiral weak orbit tangent
        List<Op> tang=new ArrayList<>(); for(Op ww:w.w) for(Op x:sol) tang.add(ww.bracket(x)); int dT=SparseOperatorAlgebra.spanDimension(tang);
        int meet=SparseOperatorAlgebra.spanDimension(concat(tang,sol)); boolean transversal=meet==dT+dSol;
        // abelian family and anomaly kernel
        List<Op> cg=new ArrayList<>(w.colour); cg.addAll(w.w); cg.add(G); cg.add(J);
        List<Op> ab=SparseOperatorAlgebra.centre(SparseOperatorAlgebra.commutant(cg,64),true); int m=ab.size();
        List<List<Op>> imgD=new ArrayList<>(); for(Op x:sol) { List<Op> im=new ArrayList<>(); for(Op z:ab) im.add(z.bracket(x)); imgD.add(im); }
        List<RationalVector> neutral=kernelOfImages(m,imgD);
        Anomaly an=new Anomaly(w,ab); List<RationalVector> klin=an.kernel; int kd=klin.size();
        int capDim=intersectionDim(neutral,klin,m);
        // T1005: Majorana space
        OpSystem ms=new OpSystem(64); ms.symmetric(); ms.anticommute(J); for(Op c:w.colour) ms.commute(c); for(Op ww:w.w) ms.commute(ww);
        List<Op> maj=ms.solutions(); boolean even=true; for(Op x:maj) even&=x.commutesWith(G);
        OpSystem mv=new OpSystem(64); mv.symmetric(); mv.anticommute(J); for(Op c:w.colour) mv.commute(c); for(Op l:w.lh) mv.commute(l); int majV=mv.solutions().size();
        int envDim=SparseOperatorAlgebra.commutant(d.commL,64).size();
        WeightData wd=weights(maj,ab);
        Set<String> distinct=new HashSet<>(); int planes=0,lines=0,cubicZero=0,cubicNonzero=0,rays=0; boolean noUnique=true;
        for(Rational[] wt:wd.weights) { List<RationalVector> cap=hyperplaneIn(klin,wt); int c=cap.size();
            if(c==2) { planes++; distinct.add(planeKey(cap,m)); BinaryCubic bc=an.restrictCubic(cap); if(bc.zero) cubicZero++; else { cubicNonzero++; rays+=bc.lines; } }
            else if(c==1) { lines++; noUnique&=!an.cubicVanishesOn(cap.get(0)); } }
        Rational[] r0={Rational.of(dSol),fl(inSpan),fl(sq),fl(jlin),fl(fluct),fl(col),fl(lh),fl(chiral)};
        Rational[] r1={Rational.of(dT),fl(transversal),Rational.of(m),Rational.of(neutral.size()),Rational.of(kd),Rational.of(capDim),Rational.of(rank),fl(ontoMinus)};
        Rational[] r2={Rational.of(maj.size()),fl(even),fl(envDim>d.commL.size()),Rational.of(wd.weights.size()),Rational.of(wd.neutral),Rational.of(planes),Rational.of(lines),Rational.of(wd.minRank)};
        Rational[] r3={Rational.of(cubicZero),Rational.of(cubicNonzero),Rational.of(rays),fl(noUnique),Rational.of(majV),fl(an.threeLinear),Rational.of(distinct.size()),Rational.of(an.chiralFormRank())};
        RationalMatrix out=new RationalMatrix(new Rational[][]{r0,r1,r2,r3}); SECTOR.put(u,out); return out;
    }
    static int intersectionDim(List<RationalVector> a,List<RationalVector> b,int m) {
        Echelon e=new Echelon(m); for(RationalVector v:a) e.add(arr(v)); int da=e.dimension(); for(RationalVector v:b) e.add(arr(v)); return da+b.size()-e.dimension(); }
    /** Canonical key of a subspace: its reduced row echelon form. */
    static String planeKey(List<RationalVector> b,int m) { Rational[][] a=new Rational[b.size()][m]; for(int i=0;i<b.size();i++) for(int j=0;j<m;j++) a[i][j]=b.get(i).get(j); return new RationalMatrix(a).rref().toString(); }
    static Rational[] arr(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    /** Basis (as vectors in Q^m) of the subspace of span(basis) annihilated by the linear form wt. */
    static List<RationalVector> hyperplaneIn(List<RationalVector> basis,Rational[] wt) {
        int k=basis.size(); SparseRationalSystem s=new SparseRationalSystem(k); Rational[] row=new Rational[k]; for(int i=0;i<k;i++) { Rational x=Rational.ZERO; for(int j=0;j<wt.length;j++) x=x.add(wt[j].multiply(basis.get(i).get(j))); row[i]=x; }
        s.add(row); List<RationalVector> out=new ArrayList<>(); for(RationalVector c:s.nullspace()) { Rational[] v=Echelon.zeros(wt.length); for(int i=0;i<k;i++) for(int j=0;j<wt.length;j++) v[j]=v[j].add(c.get(i).multiply(basis.get(i).get(j))); out.add(new RationalVector(v)); }
        return out;
    }

    /** Linear (colour^2, weak^2, gravitational) and cubic anomaly data of the abelian family, recomputed here from D = Tr(Gamma J x{y,z}). */
    static final class Anomaly {
        final List<Op> ab; final Op gj; final List<RationalVector> kernel; final Rational[][][] cubic; boolean threeLinear;
        final Op gamma,J;
        Anomaly(DixonWeakColourLattice.Data w,List<Op> ab) { this(w.colour,w.w,w.gamma,w.J,ab); }
        Anomaly(List<Op> colour,List<Op> weak,Op gamma,Op J,List<Op> ab) {
            this.ab=ab; this.gamma=gamma; this.J=J; gj=gamma.multiply(J); int m=ab.size();
            Rational[] r33=new Rational[m],r22=new Rational[m],grav=new Rational[m];
            for(int k=0;k<m;k++) { r33[k]=ratio(colour,ab.get(k)); r22[k]=ratio(weak,ab.get(k)); grav[k]=gj.multiply(ab.get(k)).trace(); }
            SparseRationalSystem lin=new SparseRationalSystem(m); lin.add(r33); lin.add(r22); lin.add(grav); kernel=lin.nullspace();
            cubic=new Rational[m][m][m]; for(int a=0;a<m;a++) for(int b=0;b<m;b++) for(int c=0;c<m;c++) cubic[a][b][c]=null;
            for(int a=0;a<m;a++) for(int b=a;b<m;b++) for(int c=b;c<m;c++) { Op x=ab.get(b).multiply(ab.get(c)).add(ab.get(c).multiply(ab.get(b))); Rational v=gj.multiply(ab.get(a)).multiply(x).trace();
                int[][] perms={{a,b,c},{a,c,b},{b,a,c},{b,c,a},{c,a,b},{c,b,a}}; for(int[] p:perms) cubic[p[0]][p[1]][p[2]]=v; }
            threeLinear=checkThreeLinear();
        }
        /** r with Tr(Gamma J Z {X_a, X_b}) = r Tr(X_a X_b) for all a, b (exception if not proportional). */
        Rational ratio(List<Op> xs,Op z) { Rational r=null;
            for(int a=0;a<xs.size();a++) for(int b=a;b<xs.size();b++) { Op x=xs.get(a).multiply(xs.get(b)).add(xs.get(b).multiply(xs.get(a))); Rational dv=gj.multiply(z).multiply(x).trace(); Rational tf=xs.get(a).multiply(xs.get(b)).trace();
                if(tf.signum()==0) { if(dv.signum()!=0) throw MathFailure.undefined("Mixed anomaly is not proportional to the trace form"); continue; } Rational q=dv.divide(tf); if(r==null) r=q; else if(!r.equals(q)) throw MathFailure.undefined("Mixed anomaly is not proportional to the trace form"); }
            return r==null?Rational.ZERO:r; }
        Rational value(RationalVector x,RationalVector y,RationalVector z) { int m=ab.size(); Rational s=Rational.ZERO;
            for(int a=0;a<m;a++) if(x.get(a).signum()!=0) for(int b=0;b<m;b++) if(y.get(b).signum()!=0) for(int c=0;c<m;c++) if(z.get(c).signum()!=0) s=s.add(x.get(a).multiply(y.get(b)).multiply(z.get(c)).multiply(cubic[a][b][c])); return s; }
        /** Rank of the chirality-weighted charge form q(y) = Tr(Gamma (J Z_y)^2) on K_lin (0: every anomaly-free direction has equal
         *  charge-squared sums on S+ and S-, i.e. no chiral charge separation is possible inside K_lin). */
        int chiralFormRank() { int k=kernel.size(); if(k==0) return 0; Op[] jz=new Op[k]; for(int i=0;i<k;i++) { Op z=new Op(ab.get(0).n); for(int a=0;a<ab.size();a++) if(kernel.get(i).get(a).signum()!=0) z=z.combine(ab.get(a),kernel.get(i).get(a)); jz[i]=J.multiply(z); }
            Rational[][] q=new Rational[k][k]; for(int i=0;i<k;i++) for(int j=0;j<k;j++) q[i][j]=gamma.multiply(jz[i]).multiply(jz[j]).trace().add(gamma.multiply(jz[j]).multiply(jz[i]).trace()).multiply(Rational.of(1,2));
            return new RationalMatrix(q).rank(); }
        boolean cubicVanishesOn(RationalVector v) { return value(v,v,v).signum()==0; }
        /** Binary cubic f(s,t) = C(s p + t q) on a plane {p, q}: coefficients and number of distinct rational lines where it vanishes. */
        BinaryCubic restrictCubic(List<RationalVector> plane) { RationalVector p=plane.get(0),q=plane.get(1);
            Rational c3=value(p,p,p),c2=value(p,p,q).multiply(Rational.of(3)),c1=value(p,q,q).multiply(Rational.of(3)),c0=value(q,q,q);
            BinaryCubic bc=new BinaryCubic(); bc.zero=c3.signum()==0&&c2.signum()==0&&c1.signum()==0&&c0.signum()==0; if(bc.zero) return bc;
            // f(s,1) = c3 s^3 + c2 s^2 + c1 s + c0 ; line t = 0 (direction p) is a zero iff c3 = 0
            Polynomial f=new Polynomial(c0,c1,c2,c3); int lines=new HashSet<>(f.rationalRoots()).size(); if(c3.signum()==0) lines++; bc.lines=lines; return bc; }
        boolean checkThreeLinear() { int k=kernel.size(); if(k!=3) return false;
            // C restricted to K_lin: product of three independent linear forms iff in some basis it is a single monomial s1 s2 s3; test: the
            // Hessian-type criterion is avoided by checking that C vanishes on three independent planes spanned by pairs of kernel vectors.
            int zeroPlanes=0; for(int i=0;i<3;i++) for(int j=i+1;j<3;j++) { BinaryCubic bc=restrictCubic(Arrays.asList(kernel.get(i),kernel.get(j))); if(bc.zero) zeroPlanes++; }
            return zeroPlanes==3; }
    }
    static final class BinaryCubic { boolean zero; int lines; }

    static final class WeightData { final List<Rational[]> weights=new ArrayList<>(); int neutral; int minRank=Integer.MAX_VALUE; }
    /**
     * Joint weights of the commuting skew family ad_{Z_k} acting on span(space) (closed under ad_Z): generic Zg = sum c_k Z_k with
     * c_k = 7^k; eigenspaces of ad_{Zg}^2 (eigenvalues -mu, mu a rational root of the minimal polynomial), and on each eigenspace E with mu > 0
     * the weight ratio r_k = -tr(ad_{Z_k} ad_{Zg} | E) / (mu dim E), verified by ad_{Z_k}|E = r_k ad_{Zg}|E exactly.
     */
    static WeightData weights(List<Op> space,List<Op> ab) {
        WeightData wd=new WeightData(); int s=space.size(),m=ab.size(); if(s==0) return wd;
        Echelon e=new Echelon(64*64); for(Op x:space) e.add(NonAbelianAnomaly.flatDense(x)); if(e.dimension()!=s) throw MathFailure.undefined("Dependent basis");
        RationalMatrix[] ad=new RationalMatrix[m]; for(int k=0;k<m;k++) ad[k]=matrixOf(e,space,ab.get(k));
        RationalMatrix g=null; Rational c=Rational.ONE; for(int k=0;k<m;k++) { g=g==null?ad[k].scale(c):g.add(ad[k].scale(c)); c=c.multiply(Rational.of(7)); }
        RationalMatrix g2=g.multiply(g); Polynomial mu=MatrixLieAlgebra.minimalPolynomialOf(g2); List<Rational> roots=mu.rationalRoots(); int deg=0; for(Polynomial f:PolynomialFactorization.factor(mu)) deg+=f.degree();
        int covered=0;
        for(Rational ev:roots) { RationalMatrix sh=g2.subtract(RationalMatrix.identity(s).scale(ev)); List<RationalVector> E=nullspace(sh); covered+=E.size();
            if(ev.signum()==0) { wd.neutral=E.size(); for(RationalVector v:E) wd.minRank=Math.min(wd.minRank,SparseOperatorAlgebra.rank(combo(space,v))); continue; }
            Rational mu0=ev.negate(); Rational[] r=new Rational[m];
            RationalMatrix P=basisMatrix(E); for(int k=0;k<m;k++) { RationalMatrix prod=ad[k].multiply(g); Rational tr=Rational.ZERO; RationalMatrix restricted=restrict(prod,P,E.size()); tr=restricted.trace();
                r[k]=tr.negate().divide(mu0.multiply(Rational.of(E.size()))); RationalMatrix diff=ad[k].multiply(P).subtract(g.multiply(P).scale(r[k])); if(!isZero(diff)) throw MathFailure.undefined("Eigenspace is not a single weight space"); }
            normalise(r); boolean dup=false; for(Rational[] q:wd.weights) dup|=Arrays.equals(q,r); if(!dup) wd.weights.add(r);
            int best=Integer.MAX_VALUE; for(RationalVector v:E) best=Math.min(best,SparseOperatorAlgebra.rank(combo(space,v))); wd.minRank=Math.min(wd.minRank,best); }
        if(covered!=s) throw MathFailure.undefined("ad_Z^2 is not diagonalisable over Q on the space ("+covered+" of "+s+")");
        if(wd.minRank==Integer.MAX_VALUE) wd.minRank=0;
        return wd;
    }
    static void normalise(Rational[] r) { Rational lead=null; for(Rational x:r) if(x.signum()!=0) { lead=x; break; } if(lead==null) return; for(int i=0;i<r.length;i++) r[i]=r[i].divide(lead); }
    static boolean isZero(RationalMatrix a) { for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) if(a.get(i,j).signum()!=0) return false; return true; }
    static RationalMatrix matrixOf(Echelon e,List<Op> space,Op z) { int s=space.size(); Rational[][] a=new Rational[s][s];
        for(int j=0;j<s;j++) { Rational[] cj=e.coordinates(NonAbelianAnomaly.flatDense(z.bracket(space.get(j)))); if(cj==null) throw MathFailure.undefined("Space not closed under ad_Z"); for(int i=0;i<s;i++) a[i][j]=cj[i]; }
        return new RationalMatrix(a); }
    static List<RationalVector> nullspace(RationalMatrix a) { SparseRationalSystem s=new SparseRationalSystem(a.columns()); for(int i=0;i<a.rows();i++) { Rational[] r=new Rational[a.columns()]; for(int j=0;j<r.length;j++) r[j]=a.get(i,j); s.add(r); } return s.nullspace(); }
    static RationalMatrix basisMatrix(List<RationalVector> E) { int n=E.get(0).dimension(); Rational[][] a=new Rational[n][E.size()]; for(int j=0;j<E.size();j++) for(int i=0;i<n;i++) a[i][j]=E.get(j).get(i); return new RationalMatrix(a); }
    /** Matrix of A restricted to the invariant column space P (coordinates by least squares on an exact invariant subspace). */
    static RationalMatrix restrict(RationalMatrix A,RationalMatrix P,int k) { RationalMatrix AP=A.multiply(P); RationalMatrix pinv=P.pseudoinverse(); RationalMatrix r=pinv.multiply(AP); if(!isZero(P.multiply(r).subtract(AP))) throw MathFailure.undefined("Subspace not invariant"); return r; }
}
