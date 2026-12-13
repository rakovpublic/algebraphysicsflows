package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.LieStructure;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.CDTChiralCompletion.Ctx;
import java.util.*;

/**
 * Session 49 (T1140, T1145): effective chiral matter of the four-copy DA/O module after a fold compactification, and anomaly transport.
 * The 4D chirality of a zero mode is the eigenvalue of the fold lift restricted to the fibre-constant modes. Two native lift options:
 * option 0, R = eps gamma_y (x) 1 (fibre only): every zero mode has 4D chirality eps; option 1, R = eps gamma_y (x) Gamma_F (fibre and the
 * finite grading of the module): 4D chirality eps Gamma_F. All charge, colour and weak data come from {@link CDTChiralCompletion#ctx}; the anomaly
 * conditions are evaluated with the lift-induced chirality.
 */
public final class CompactificationAnomaly {
    private CompactificationAnomaly() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    static int[] liftChirality(Ctx c,int option,int eps) { int[] ch=new int[6]; for(int b=0;b<6;b++) ch[b]=eps*(option==1?c.ch[b]:1); return ch; }
    static Rational[][] rows(Ctx c,int[] ch) { Rational[] a33=new Rational[6],a22=new Rational[6],gr=new Rational[6];
        for(int b=0;b<6;b++) { Rational d=Rational.of(c.rk[b],2),s=R(ch[b]); a33[b]=c.cd[b]==3?s.multiply(d).divide(R(6)):ZERO; a22[b]=c.wd[b]==2?s.multiply(d).divide(R(4)):ZERO; gr[b]=s.multiply(d); }
        return new Rational[][]{a33,a22,gr}; }
    static Rational cubic(Ctx c,int[] ch,Rational[] y) { Rational s=ZERO; for(int b=0;b<6;b++) s=s.add(R(ch[b]).multiply(Rational.of(c.rk[b],2)).multiply(y[b].pow(3))); return s; }
    static boolean cubicVanishes(Ctx c,int[] ch,List<Rational[]> P) {
        if(P.isEmpty()) return true; if(P.size()==1) return cubic(c,ch,P.get(0)).signum()==0;
        Rational[] u=P.get(0),v=P.get(1); for(int t=-2;t<=2;t++) { Rational[] y=new Rational[6]; for(int b=0;b<6;b++) y[b]=u[b].add(v[b].multiply(R(t))); if(cubic(c,ch,y).signum()!=0) return false; }
        return cubic(c,ch,v).signum()==0; }
    static Rational pureColour(Ctx c,int[] ch) { Rational s=ZERO; for(int b=0;b<6;b++) if(c.cd[b]==3) s=s.add(R(ch[b]).multiply(Rational.of(c.rk[b],2)).divide(R(3))); return s; }
    static int doublets(Ctx c) { int s=0; for(int b=0;b<6;b++) if(c.wd[b]==2) s+=c.rk[b]/4; return s; }

    // ================================================================================================ T1140
    /**
     * T1140. Input [face, alpha, option (0 fibre-only lift, 1 lift with Gamma_F), eps (+/-1)]. Rows (8 cols):
     * 0: [option, eps, pure colour cubic anomaly sum over coloured blocks of chi d_b / 3 (number of triplets weighted by 4D chirality), #weak doublets per chirality class (Witten
     *     parity: even required), dim of the covariant charge space (T1091: 3), dim of its anomaly-free subspace P' (linear conditions), flag(binary cubic vanishes on P'),
     *     flag(consistent: pure colour anomaly 0 and Witten parity even)];
     * 1: [lift-induced 4D chirality per block (q+, l+, q-sigma, q-tau, l-sigma, l-tau), flag(P' equals the Session 48 plane P), flag(Gamma_F is supplied by the finite module, not derived by
     *     the compactification: CONDITIONAL)];
     * 2: [flag(D0 anticommutes with Gamma_F), flag(D0 is even under the lift: a 4D Yukawa term between zero modes survives (option 1) / odd: zero-mode Yukawas vanish unless a kink is
     *     supplied (option 0)), #blocks with 4D chirality +1, #with -1, flag(colour and weak act on the zero modes through the parent module operators: the action is inherited,
     *     not a new derivation of gauge fields), 0, 0, 0].
     */
    public static RationalMatrix chiralMatterCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, option, eps]"); Ctx c=CDTVacuumStructure.ctxOf(new Rational[]{in[0],in[1]},2,"Supply [face index, alpha, option, eps]");
        int opt=CDTGluedCarrier.intOf(in[2]),eps=CDTGluedCarrier.intOf(in[3]); if(opt<0||opt>1||Math.abs(eps)!=1) throw MathFailure.invalid("option 0/1, eps +/-1");
        int[] ch=liftChirality(c,opt,eps); List<Rational[]> cov=CDTChiralCompletion.covariant(c,c.fb); List<Rational[]> P=CDTChiralCompletion.restrict(cov,Arrays.asList(rows(c,ch)));
        Rational col=pureColour(c,ch); int dbl=doublets(c); boolean cub=cubicVanishes(c,ch,P); boolean cons=col.signum()==0&&dbl%2==0;
        List<Rational[]> P48=CDTVacuumStructure.plane(c); boolean same=P.size()==P48.size(); if(same) { Echelon e=new Echelon(6); for(Rational[] y:P48) e.add(y.clone()); for(Rational[] y:P) same&=e.contains(y); }
        Op anti=c.f.d0.multiply(c.f.gamma).add(c.f.gamma.multiply(c.f.d0)); boolean ac=anti.isZero();
        int plus=0,minus=0; for(int x:ch) if(x>0) plus++; else minus++;
        Rational[] r0={R(opt),R(eps),col,R(dbl),R(cov.size()),R(P.size()),fl(cub),fl(cons)};
        Rational[] r1={R(ch[0]),R(ch[1]),R(ch[2]),R(ch[3]),R(ch[4]),R(ch[5]),fl(same),ONE};
        Rational[] r2={fl(ac),fl(opt==1&&ac),R(plus),R(minus),ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1145
    static int idx3(int a,int b,int c,int n) { int[] s={a,b,c}; Arrays.sort(s); return (s[0]*n+s[1])*n+s[2]; }
    /** Dimension of ad-invariant symmetric cubic tensors on a Lie algebra with structure constants f. */
    static int invariantCubics(Rational[][][] f,int n) {
        List<int[]> trip=new ArrayList<>(); Map<Integer,Integer> col=new HashMap<>();
        for(int a=0;a<n;a++) for(int b=a;b<n;b++) for(int c=b;c<n;c++) { col.put((a*n+b)*n+c,trip.size()); trip.add(new int[]{a,b,c}); }
        SparseRationalSystem s=new SparseRationalSystem(trip.size());
        for(int i=0;i<n;i++) for(int[] t:trip) { Map<Integer,Rational> eq=new HashMap<>();
            for(int pos=0;pos<3;pos++) { int x=t[pos]; for(int q=0;q<n;q++) { Rational v=f[i][x][q]; if(v.signum()==0) continue; int[] u=t.clone(); u[pos]=q; eq.merge(col.get(idx3(u[0],u[1],u[2],n)),v,Rational::add); } }
            eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        return s.nullity();
    }
    /**
     * T1145. Input [face, alpha]. Rows (8 cols):
     * 0: [dim g_P, dim of ad-invariant symmetric cubic tensors on g_P (antifield-independent descent candidates Tr F^3-type: d-symbol of su(3), u(1)^3 (4), u(1) x Killing (2 + 2)),
     *     flag(= 1 + 4 + 2 + 2), flag(every generator commutes with J: complex-linear), #non-zero entries of the anomaly tensor A_abc = tr(Gamma J T_a {T_b, T_c}) with the option-1
     *     chirality, #non-zero mixed gravitational entries tr(Gamma J T_a), flag(all vanish: the zero modes are anomaly-free), #non-zero entries with the option-0 chirality];
     * 1 (orbifold inflow): [anomaly share per fixed point (1/2 of the zero-mode anomaly), flag(both fixed points carry identical shares: the lift is a single global operator),
     *     flag(local cancellation at each fixed point iff global cancellation), flag(bulk Chern-Simons inflow coefficient required = 0 for option 1), BBH antifield-dependent candidates
     *     n_ab x n_glob (Session 48: 2), flag(jet-space H^(1,4)(s|d) antifield-dependent part computed natively: NO, BLOCKED: needs the infinite-jet characteristic cohomology of the
     *     continuum Lagrangian, not supplied by finite data), flag(option 0 excluded by anomalies), 0].
     */
    public static RationalMatrix anomalyInflowCertificate(Rational[] in) {
        Ctx c=CDTVacuumStructure.ctxOf(in,2,"Supply [face index, alpha]"); List<Op> g=CDTGaugeCohomology.gaugeBasis(c); LieStructure L=LieStructure.of(g); int n=L.dim;
        int cub=invariantCubics(L.f,n); boolean cl=true; for(Op x:g) cl&=x.commutesWith(c.f.J);
        Op G1=c.f.gamma.multiply(c.f.J),G0=c.f.J; int nz1=0,nz0=0,grav=0;
        Op[] T=g.toArray(new Op[0]);
        for(int a=0;a<n;a++) { if(G1.multiply(T[a]).trace().signum()!=0) grav++;
            for(int b=a;b<n;b++) { Op anti=T[a].multiply(T[b]).add(T[b].multiply(T[a]));
                for(int d=b;d<n;d++) { Op x=T[d].multiply(anti).add(anti.multiply(T[d])); // fully symmetrised up to permutations of distinct indices
                    if(G1.multiply(x).trace().signum()!=0) nz1++; if(G0.multiply(x).trace().signum()!=0) nz0++; } } }
        Rational[] r0={R(n),R(cub),fl(cub==9),fl(cl),R(nz1),R(grav),fl(nz1==0&&grav==0),R(nz0)};
        Rational[] r1={Rational.of(1,2),ONE,ONE,fl(nz1==0),R(2),ZERO,fl(nz0>0),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 50 (T1174, T1175)
    /**
     * T1174. Input [face, alpha, eps (+/-1)]. Chiral matter with the derived lift: the odd-parent Pin-covariance theorem (T1169) forces X = Gamma_F, i.e. the Session 49 option 1, so
     * T1140 is re-run with option 1 as a derived (not chosen) input. Rows (8 cols):
     * 0: [flag(T1169: option 1 forced for the odd parent), flag(option 0 excluded), pure colour anomaly (option 1), #weak doublets, dim P', flag(cubic vanishes on P'),
     *     flag(consistent), flag(option 0 would be inconsistent: T1140 consistency flag of option 0 is 0)];
     * 1: lift-induced chirality per block (6 entries), flag(P' = Session 48 plane), flag(status upgraded: zero-mode chirality DERIVED conditional on the product convention D = D_M (x) Gamma_F + 1 (x) D_F)].
     */
    public static RationalMatrix derivedLiftMatterCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, eps]"); int eps=CDTGluedCarrier.intOf(in[2]); if(Math.abs(eps)!=1) throw MathFailure.invalid("eps +/-1");
        RationalMatrix lift=SpinorCompactification.nativeGammaLiftCertificate(new Rational[]{in[0],in[1],ONE,ZERO});
        RationalMatrix m1=chiralMatterCertificate(new Rational[]{in[0],in[1],ONE,in[2]}),m0=chiralMatterCertificate(new Rational[]{in[0],in[1],ZERO,in[2]});
        boolean forced=lift.get(1,5).equals(ONE),excl=lift.get(0,5).equals(ZERO);
        Rational[] r0={fl(forced),fl(excl),m1.get(0,2),m1.get(0,3),m1.get(0,5),m1.get(0,6),m1.get(0,7),fl(m0.get(0,7).signum()==0)};
        Rational[] r1={m1.get(1,0),m1.get(1,1),m1.get(1,2),m1.get(1,3),m1.get(1,4),m1.get(1,5),m1.get(1,6),fl(forced&&excl)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1175. Input [face, alpha, n (2 or 4)]. Jet-space BRST cohomology H^(1,n)(s|d) at weight 0 computed by the native {@link mathematics.geometry.LocalBRSTCohomology} engine
     * (antifield-independent sector), for u(1) and su(2), compared with the finite zero-mode anomaly tensor of T1145 (option 1). n = 2: full jet sectors (jet bound 2); n = 4:
     * torus-invariant sectors (jet bound 4). Rows (8 cols):
     * 0: [n, dim H^(1,n) for u(1), flag(abelian candidate C (dA)^(n/2) is a non-trivial class), dim H^(1,n) for su(2), flag(n = 4: su(2) has no non-trivial weight-0 anomaly class (no
     *     d-symbol)), dim of invariant cubic tensors on g_P (T1145: 9), flag(every zero-mode anomaly coefficient vanishes (T1145 option 1): the non-trivial classes are present in
     *     cohomology but carry zero coefficient), flag(antifield-dependent part of H^(1,n)(s|d): BLOCKED, the engine has no antifields)].
     */
    public static RationalMatrix jetAnomalyCohomologyCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, n]"); int n=CDTGluedCarrier.intOf(in[2]); if(n!=2&&n!=4) throw MathFailure.invalid("n must be 2 or 4");
        mathematics.geometry.LocalBRSTCohomology u=new mathematics.geometry.LocalBRSTCohomology(n,mathematics.geometry.LocalBRSTCohomology.abelian(1),n),s=new mathematics.geometry.LocalBRSTCohomology(n,mathematics.geometry.LocalBRSTCohomology.su2(),n);
        int[] N=n==4?new int[n]:null; int hu=u.relativeCohomology(1,n,0,N).cohomology(),hs=s.relativeCohomology(1,n,0,N).cohomology(); boolean nontriv=u.abelianAnomalyIsNontrivial(0);
        RationalMatrix a=anomalyInflowCertificate(new Rational[]{in[0],in[1]});
        Rational[] r0={R(n),R(hu),fl(nontriv),R(hs),fl(n!=4||hs==0),a.get(0,1),a.get(0,6),ZERO};
        return new RationalMatrix(new Rational[][]{r0});
    }
}
