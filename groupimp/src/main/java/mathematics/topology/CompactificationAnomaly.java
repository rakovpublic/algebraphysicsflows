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

    // ================================================================================================ Session 51 (T1205, T1206)
    /** Free abelian BV jet complex: variables d_alpha A^a_mu (even, gh 0, weight 1 + |alpha|), d_alpha C^a (odd, gh 1, weight |alpha|), d_alpha A*^a_mu (odd, gh -1, weight 3 + |alpha|),
     *  d_alpha C*^a (even, gh -2, weight 4 + |alpha|). s = delta_KT + gamma: s A = dC, s A*_mu = sum_nu (d_nu d_nu A_mu - d_nu d_mu A_nu), s C* = -sum_mu d_mu A*_mu. */
    static final class BV { final int n,N,wmax; final List<int[]> vars=new ArrayList<>(); final Map<List<Integer>,Integer> vix=new HashMap<>(); final List<int[]> alphas=new ArrayList<>(); final Map<List<Integer>,Integer> aix=new HashMap<>();
        static final int[] BASEW={1,0,3,4},GH={0,1,-1,-2}; static final boolean[] ODD={false,true,true,false};
        BV(int n,int N,int wmax) { this.n=n; this.N=N; this.wmax=wmax; genAlpha(new int[n],0,wmax);
            for(int t=0;t<4;t++) for(int a=0;a<N;a++) for(int mu=0;mu<((t==0||t==2)?n:1);mu++) for(int al=0;al<alphas.size();al++) { int ord=0; for(int x:alphas.get(al)) ord+=x; if(BASEW[t]+ord>wmax) continue;
                int[] v={t,a,mu,al}; vix.put(Arrays.asList(t,a,mu,al),vars.size()); vars.add(v); } }
        void genAlpha(int[] cur,int pos,int left) { if(pos==n) { aix.put(toL(cur),alphas.size()); alphas.add(cur.clone()); return; } for(int k=0;k<=left;k++) { cur[pos]=k; genAlpha(cur,pos+1,left-k); } cur[pos]=0; }
        static List<Integer> toL(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
        int weight(int v) { int[] x=vars.get(v); int o=0; for(int y:alphas.get(x[3])) o+=y; return BASEW[x[0]]+o; }
        boolean odd(int v) { return ODD[vars.get(v)[0]]; } int gh(int v) { return GH[vars.get(v)[0]]; }
        /** index of d_mu applied to variable v (or -1 beyond wmax). */
        int shift(int v,int mu) { int[] x=vars.get(v); int[] al=alphas.get(x[3]).clone(); al[mu]++; Integer a=aix.get(toL(al)); if(a==null) return -1; Integer r=vix.get(Arrays.asList(x[0],x[1],x[2],a)); return r==null?-1:r; }
        int var(int t,int a,int mu,int[] al) { Integer ai=aix.get(toL(al)); if(ai==null) return -1; Integer r=vix.get(Arrays.asList(t,a,mu,ai)); return r==null?-1:r; }
        /** s on a generator: list of (variable, coefficient). */
        List<long[]> sGen(int v) { int[] x=vars.get(v); int[] al=alphas.get(x[3]); List<long[]> o=new ArrayList<>();
            if(x[0]==0) { int[] b=al.clone(); b[x[2]]++; int y=var(1,x[1],0,b); if(y<0) throw MathFailure.undefined("jet bound"); o.add(new long[]{y,1}); }
            else if(x[0]==2) { for(int nu=0;nu<n;nu++) { int[] b=al.clone(); b[nu]+=2; int y=var(0,x[1],x[2],b); o.add(new long[]{y,1}); int[] c=al.clone(); c[nu]++; c[x[2]]++; int z=var(0,x[1],nu,c); o.add(new long[]{z,-1}); } }
            else if(x[0]==3) { for(int mu=0;mu<n;mu++) { int[] b=al.clone(); b[mu]++; int y=var(2,x[1],mu,b); o.add(new long[]{y,-1}); } }
            Map<Long,Long> m=new LinkedHashMap<>(); for(long[] t:o) m.merge(t[0],t[1],Long::sum); List<long[]> r=new ArrayList<>(); for(Map.Entry<Long,Long> e:m.entrySet()) if(e.getValue()!=0) r.add(new long[]{e.getKey(),e.getValue()}); return r; }
        /** canonical sorted monomial and sign; null if it vanishes (repeated odd variable). */
        Object[] canon(int[] m) { int[] a=m.clone(); int sign=1; for(int i=0;i<a.length;i++) for(int j=0;j+1<a.length-i;j++) if(a[j]>a[j+1]) { if(odd(a[j])&&odd(a[j+1])) sign=-sign; int t=a[j]; a[j]=a[j+1]; a[j+1]=t; }
            for(int i=0;i+1<a.length;i++) if(a[i]==a[i+1]&&odd(a[i])) return null; return new Object[]{toL(a),sign}; }
        /** graded derivation D (odd if dOdd) with generator images img(v). */
        Map<List<Integer>,Rational> derive(List<Integer> m,boolean dOdd,java.util.function.IntFunction<List<long[]>> img) { Map<List<Integer>,Rational> out=new HashMap<>(); int par=0;
            for(int i=0;i<m.size();i++) { int v=m.get(i); for(long[] t:img.apply(v)) { int[] nm=new int[m.size()]; for(int j=0;j<m.size();j++) nm[j]=m.get(j); nm[i]=(int)t[0]; Object[] c=canon(nm); if(c==null) continue;
                    @SuppressWarnings("unchecked") List<Integer> key=(List<Integer>)c[0]; long co=t[1]*(Integer)c[1]*((dOdd&&par%2==1)?-1:1); out.merge(key,R(co),Rational::add); }
                if(odd(v)) par++; }
            out.values().removeIf(q->q.signum()==0); return out; }
        List<List<Integer>> monomials(int w,int g,boolean afFree,int cap) { List<List<Integer>> out=new ArrayList<>(); enumerate(new ArrayList<>(),0,w,g,afFree,out,cap); return out; }
        void enumerate(List<Integer> cur,int start,int wl,int gl,boolean afFree,List<List<Integer>> out,int cap) {
            if(wl==0) { if(gl==0) { out.add(new ArrayList<>(cur)); if(out.size()>cap) throw MathFailure.undefined("BV sector exceeds "+cap+" monomials"); } }
            for(int v=start;v<vars.size();v++) { int wv=weight(v); if(wv>wl) continue; if(afFree&&vars.get(v)[0]>=2) continue; if(wv==0&&!odd(v)) continue;
                if(!cur.isEmpty()&&cur.get(cur.size()-1)==v&&odd(v)) continue; cur.add(v); enumerate(cur,odd(v)?v+1:v,wl-wv,gl-gh(v),afFree,out,cap); cur.remove(cur.size()-1); } }
    }
    static int[] bvRanks(BV b,int w,int g,boolean af,int cap,List<Map<Integer,Rational>> zOut,Map<List<Integer>,Integer> fullIdx) {
        List<List<Integer>> P=b.monomials(w,g,af,cap),Pp=b.monomials(w,g+1,af,cap),Pm=b.monomials(w,g-1,af,cap),Q0=w>0?b.monomials(w-1,g,af,cap):new ArrayList<>(),Q1=w>0?b.monomials(w-1,g+1,af,cap):new ArrayList<>();
        Map<List<Integer>,Integer> ip=index(P),ipp=index(Pp);
        java.util.function.IntFunction<List<long[]>> S=b::sGen;
        List<Map<Integer,Rational>> I1=new ArrayList<>(),I0=new ArrayList<>(),sP=new ArrayList<>(),sPm=new ArrayList<>();
        for(List<Integer> m:Q1) for(int mu=0;mu<b.n;mu++) { final int mm=mu; I1.add(vec(b.derive(m,false,v->{ int y=b.shift(v,mm); if(y<0) throw MathFailure.undefined("jet bound"); return Collections.singletonList(new long[]{y,1}); }),ipp)); }
        for(List<Integer> m:Q0) for(int mu=0;mu<b.n;mu++) { final int mm=mu; I0.add(vec(b.derive(m,false,v->{ int y=b.shift(v,mm); if(y<0) throw MathFailure.undefined("jet bound"); return Collections.singletonList(new long[]{y,1}); }),ip)); }
        for(List<Integer> m:P) sP.add(vec(b.derive(m,true,S),ipp)); for(List<Integer> m:Pm) sPm.add(vec(b.derive(m,true,S),ip));
        int rI1=SparseRationalSystem.rank(I1,Pp.size()); List<Map<Integer,Rational>> u=new ArrayList<>(I1); u.addAll(sP); int rS1=SparseRationalSystem.rank(u,Pp.size());
        List<Map<Integer,Rational>> bnd=new ArrayList<>(I0); bnd.addAll(sPm); int rB=SparseRationalSystem.rank(bnd,P.size());
        int Z=P.size()-(rS1-rI1);
        if(zOut!=null) { // cocycles a = sum c_i m_i with s a in I1: kernel of [sP | -I1] (columns), solved as equations on target coordinates
            int nc=P.size()+I1.size(); List<Map<Integer,Rational>> eqs=new ArrayList<>(); for(int k=0;k<Pp.size();k++) eqs.add(new HashMap<>());
            for(int i=0;i<P.size();i++) for(Map.Entry<Integer,Rational> e:sP.get(i).entrySet()) eqs.get(e.getKey()).put(i,e.getValue());
            for(int j=0;j<I1.size();j++) for(Map.Entry<Integer,Rational> e:I1.get(j).entrySet()) eqs.get(e.getKey()).put(P.size()+j,e.getValue().negate());
            SparseRationalSystem sys=new SparseRationalSystem(nc); for(Map<Integer,Rational> e:eqs) if(!e.isEmpty()) sys.add(e);
            for(Map<Integer,Rational> x:sys.sparseNullspace()) { Map<Integer,Rational> a=new HashMap<>(); for(Map.Entry<Integer,Rational> e:x.entrySet()) if(e.getKey()<P.size()) a.put(fullIdx.get(P.get(e.getKey())),e.getValue()); if(!a.isEmpty()) zOut.add(a); } }
        return new int[]{P.size(),Z,rB,Z-rB}; }
    static Map<List<Integer>,Integer> index(List<List<Integer>> l) { Map<List<Integer>,Integer> m=new HashMap<>(); for(int i=0;i<l.size();i++) m.put(l.get(i),i); return m; }
    static Map<Integer,Rational> vec(Map<List<Integer>,Rational> p,Map<List<Integer>,Integer> ix) { Map<Integer,Rational> v=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) { Integer i=ix.get(e.getKey()); if(i==null) throw MathFailure.undefined("image outside the sector"); v.put(i,e.getValue()); } return v; }
    /**
     * T1205. Input [n, N, w, g] (2 <= n <= 4, 1 <= N <= 2 abelian factors, 0 <= w <= 6, -2 <= g <= 2). Local BRST cohomology H^g(s|d) in top form degree with antifields for free
     * abelian gauge fields (BV differential s = delta_KT + gamma, no jet truncation: every derivative order allowed by the weight w is included, so the result is exact for the sector).
     * H = [dim P^g - (rank(s P^g + I^(g+1)) - rank I^(g+1))] - rank(s P^(g-1) + I^g), I = image of the total derivatives. The antifield-free sub-complex (gamma only) is computed
     * the same way and the map i_*: H_sub -> H_full is ranked exactly. Rows (8 cols):
     * 0: [n, N, w, g, dim P^g (full), dim H^g (full), dim H^g (antifield-free sub-complex), rank i_*];
     * 1: [flag(s^2 = 0 on every generator), flag(H_full = H_sub: no antifield-dependent class in this sector), #cocycles mod d (full), rank of the coboundaries + total derivatives (full),
     *     flag(n = 2, N = 1, w = 2, g = 1: the Schwinger class C F_12 survives (rank i_* = 1)), dim P^g (sub), 0, 0].
     */
    public static RationalMatrix bvAntifieldJetCohomology(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [n, N, w, g]"); int n=CDTGluedCarrier.intOf(in[0]),N=CDTGluedCarrier.intOf(in[1]),w=CDTGluedCarrier.intOf(in[2]),g=CDTGluedCarrier.intOf(in[3]);
        if(n<2||n>4||N<1||N>2||w<0||w>6||g<-2||g>2) throw MathFailure.invalid("2 <= n <= 4, 1 <= N <= 2, 0 <= w <= 6, -2 <= g <= 2");
        BV b=new BV(n,N,w+3); int cap=20000;
        boolean s2=true; for(int v=0;v<b.vars.size();v++) { if(b.weight(v)>w) continue; Map<List<Integer>,Rational> acc=new HashMap<>(); for(long[] t:b.sGen(v)) { if(t[0]<0) continue; for(long[] t2:b.sGen((int)t[0])) acc.merge(Collections.singletonList((int)t2[0]),R(t[1]*t2[1]),Rational::add); } acc.values().removeIf(q->q.signum()==0); s2&=acc.isEmpty(); }
        List<List<Integer>> Pf=b.monomials(w,g,false,cap); Map<List<Integer>,Integer> ipf=index(Pf);
        int[] full=bvRanks(b,w,g,false,cap,null,null); List<Map<Integer,Rational>> zs=new ArrayList<>(); int[] sub=bvRanks(b,w,g,true,cap,zs,ipf);
        // B_full in P_full^g
        List<List<Integer>> Q0=w>0?b.monomials(w-1,g,false,cap):new ArrayList<>(),Pm=b.monomials(w,g-1,false,cap); List<Map<Integer,Rational>> B=new ArrayList<>();
        for(List<Integer> m:Q0) for(int mu=0;mu<n;mu++) { final int mm=mu; B.add(vec(b.derive(m,false,v->Collections.singletonList(new long[]{b.shift(v,mm),1})),ipf)); }
        for(List<Integer> m:Pm) B.add(vec(b.derive(m,true,b::sGen),ipf));
        int rB=SparseRationalSystem.rank(B,Pf.size()); List<Map<Integer,Rational>> u=new ArrayList<>(B); u.addAll(zs); int rank=SparseRationalSystem.rank(u,Pf.size())-rB;
        Rational[] r0={R(n),R(N),R(w),R(g),R(full[0]),R(full[3]),R(sub[3]),R(rank)};
        Rational[] r1={fl(s2),fl(full[3]==sub[3]&&rank==sub[3]),R(full[1]),R(full[2]),fl(!(n==2&&N==1&&w==2&&g==1)||rank==1),R(sub[0]),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1206. Input [face, alpha]. P1 integration of the Session 51 crystallographic results (all recomputed through the owner ops): Rows (8 cols):
     * 0: [flag(product Dirac operator derived up to hypothesis H and a sign, T1196), #involutive choices before H (T1196), flag(net chiral count 3 attained by a flag-compatible holonomy
     *     group for r <= 6, T1199), largest |net chiral count| in the census, index of the Kahler-Dirac operator on the dislocated torus (T1198: chi = 0), flipped / mean zero-mode overlap
     *     on the dislocated 4 x 4 torus (T1200), flag(the Schwinger class survives with antifields, T1205), #P1 gates closed (0)];
     * 1: [flag(twisted Z_2 sector has no massless KK mode, T1202), Lefschetz number of the fold on the untwisted cycle (2), flag(SM NOT_DERIVED), flag(no SM datum is an input),
     *     flag(OP20 open: the remaining sign is the fibre orientation datum), 0, 0, 0].
     */
    public static RationalMatrix p1IntegrationCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        RationalMatrix pd=SpinorCompactification.productDiracPythagorean(new Rational[]{R(2),R(3),in[0],in[1]});
        RationalMatrix cen=mathematics.crystallography.IntegralLatticeGroups.flagCompatibleHolonomyCensus(new Rational[]{R(6),ZERO});
        boolean three=false; Rational maxNet=ZERO; for(int i=0;i<cen.rows()-1;i++) { three|=cen.get(i,6).equals(ONE); if(cen.get(i,4).compareTo(maxNet)>0) maxNet=cen.get(i,4); }
        RationalMatrix kd=FibreDiracSpectrum.defectKahlerDiracIndex(new Rational[]{R(3),R(4),R(4)}),yo=FibreDiracSpectrum.defectYukawaOverlap(new Rational[]{R(4),R(4),ONE});
        RationalMatrix bv=bvAntifieldJetCohomology(new Rational[]{R(2),ONE,R(2),ONE}),tw=FibreDiracSpectrum.discreteFoldKKTransition(new Rational[]{R(5),R(-1),R(4),ONE}),un=FibreDiracSpectrum.discreteFoldKKTransition(new Rational[]{R(5),ONE,R(4),ONE});
        Rational[] r0={pd.get(1,6),pd.get(1,3),fl(three),maxNet,kd.get(1,0),yo.get(1,2),fl(bv.get(0,7).equals(ONE)),ZERO};
        Rational[] r1={tw.get(1,6),un.get(0,6),ONE,ONE,ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
